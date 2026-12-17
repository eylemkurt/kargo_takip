package kargotakip.model.gonderi;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import kargotakip.istisna.GecersizDurumGecisiException;
import kargotakip.istisna.GecersizVeriException;
import kargotakip.model.durum.DurumKatalogu;
import kargotakip.model.durum.KargoDurumu;
import kargotakip.model.hareket.HareketGecmisi;
import kargotakip.model.hareket.HareketKaydi;
import kargotakip.model.kargo.Kargo;
import kargotakip.model.kisi.Alici;
import kargotakip.model.kisi.Gonderici;
import kargotakip.model.kisi.KargoGorevlisi;
import kargotakip.servis.Dogrulayici;

/**
 * Bir kargo gönderisini temsil eder: takip numarası + gönderici + alıcı + kargo
 * + güncel durum + hareket geçmişi.
 *
 * KAPSÜLLEME: Durum alanı private'tır ve yalnızca durumGuncelle() metoduyla,
 * geçiş kuralları kontrol edilerek değiştirilebilir. Her değişiklik otomatik
 * olarak hareket geçmişine (log) yazılır; böylece log ile durum asla tutarsız olmaz.
 */
public class Gonderi implements GonderiBilgisi {

    private final String takipNo;
    private final Gonderici gonderici;
    private final Alici alici;
    private final Kargo kargo;
    private final LocalDateTime olusturmaZamani;
    private final HareketGecmisi hareketGecmisi = new HareketGecmisi();
    private KargoDurumu mevcutDurum;

    /**
     * Yeni bir gönderi oluşturur ve ilk hareket kaydını ("Kabul Edildi") ekler.
     *
     * @param takipNo   benzersiz takip numarası
     * @param olusturan kaydı oluşturan kargo görevlisi
     */
    public Gonderi(String takipNo, Gonderici gonderici, Alici alici, Kargo kargo, KargoGorevlisi olusturan) {
        this.takipNo = Dogrulayici.bosOlamaz(takipNo, "Takip numarası");
        this.gonderici = Dogrulayici.nullOlamaz(gonderici, "Gönderici");
        this.alici = Dogrulayici.nullOlamaz(alici, "Alıcı");
        this.kargo = Dogrulayici.nullOlamaz(kargo, "Kargo bilgisi");
        Dogrulayici.nullOlamaz(olusturan, "Kargo görevlisi");
        if (gonderici.getId().equals(alici.getId())) {
            throw new GecersizVeriException("Gönderici ve alıcı aynı kişi olamaz.");
        }
        this.olusturmaZamani = LocalDateTime.now();
        this.mevcutDurum = DurumKatalogu.baslangicDurumu();
        hareketGecmisi.kayitEkle(mevcutDurum, olusturan.getSube() + " Şubesi",
                null, olusturan.maskeliBilgi());
    }

    /**
     * Kargonun durumunu günceller ve hareket kaydı oluşturur.
     * Bu metot GonderiBilgisi arayüzünde YOKTUR; yalnızca görevli işlemlerini
     * yürüten servis tarafından çağrılabilir.
     *
     * @throws GecersizDurumGecisiException mevcut durumdan hedefe geçiş kurallara aykırıysa
     */
    public HareketKaydi durumGuncelle(KargoDurumu yeniDurum, String konum, String aciklama,
                                      KargoGorevlisi gorevli) {
        Dogrulayici.nullOlamaz(yeniDurum, "Yeni durum");
        Dogrulayici.nullOlamaz(gorevli, "Kargo görevlisi");
        // Geçiş kuralını mevcut durum nesnesinin kendisi belirler (çok biçimlilik).
        if (!mevcutDurum.gecisYapilabilirMi(yeniDurum)) {
            throw new GecersizDurumGecisiException(mevcutDurum.getAd(), yeniDurum.getAd());
        }
        HareketKaydi kayit = hareketGecmisi.kayitEkle(yeniDurum, konum, aciklama, gorevli.maskeliBilgi());
        this.mevcutDurum = yeniDurum;
        return kayit;
    }

    // ---------------------- GonderiBilgisi gerçekleştirimi ----------------------

    @Override
    public String getTakipNo() {
        return takipNo;
    }

    @Override
    public Gonderici getGonderici() {
        return gonderici;
    }

    @Override
    public Alici getAlici() {
        return alici;
    }

    @Override
    public Kargo getKargo() {
        return kargo;
    }

    @Override
    public KargoDurumu getMevcutDurum() {
        return mevcutDurum;
    }

    @Override
    public LocalDateTime getOlusturmaZamani() {
        return olusturmaZamani;
    }

    /**
     * Tahmini teslim tarihi: oluşturma tarihine kargo türünün teslim süresi kadar
     * İŞ GÜNÜ eklenir (Cumartesi-Pazar atlanır). Teslim süresi, kargonun gerçek
     * türüne göre çok biçimli olarak belirlenir.
     */
    @Override
    public LocalDate getTahminiTeslimTarihi() {
        LocalDate tarih = olusturmaZamani.toLocalDate();
        int kalan = kargo.tahminiTeslimGunu();
        while (kalan > 0) {
            tarih = tarih.plusDays(1);
            if (tarih.getDayOfWeek() != DayOfWeek.SATURDAY && tarih.getDayOfWeek() != DayOfWeek.SUNDAY) {
                kalan--;
            }
        }
        return tarih;
    }

    @Override
    public List<HareketKaydi> getHareketKayitlari() {
        return hareketGecmisi.getKayitlar();
    }

    @Override
    public boolean isTamamlandi() {
        return mevcutDurum.isSonDurum();
    }

    @Override
    public String toString() {
        return takipNo + " | " + gonderici.getAdSoyad() + " -> " + alici.getAdSoyad()
                + " | " + kargo.getTurAdi() + " | " + mevcutDurum.getAd();
    }
}
