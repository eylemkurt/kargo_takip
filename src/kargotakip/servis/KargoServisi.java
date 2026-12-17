package kargotakip.servis;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import kargotakip.depo.GonderiDeposu;
import kargotakip.depo.KisiDeposu;
import kargotakip.istisna.GecersizVeriException;
import kargotakip.istisna.GonderiBulunamadiException;
import kargotakip.istisna.KayitBulunamadiException;
import kargotakip.model.durum.DurumKatalogu;
import kargotakip.model.durum.KargoDurumu;
import kargotakip.model.gonderi.Gonderi;
import kargotakip.model.gonderi.GonderiBilgisi;
import kargotakip.model.hareket.HareketKaydi;
import kargotakip.model.kargo.Kargo;
import kargotakip.model.kisi.Adres;
import kargotakip.model.kisi.Alici;
import kargotakip.model.kisi.Gonderici;
import kargotakip.model.kisi.KargoGorevlisi;
import kargotakip.model.kisi.Kisi;
import kargotakip.model.kisi.Rol;

/**
 * Kargo iş kurallarını yürüten ana servis.
 * Hem KargoYonetimServisi'ni hem de (kalıtım yoluyla) KargoSorguServisi'ni uygular.
 *
 * Bağımlılıkların TAMAMI arayüzlerdir (GonderiDeposu, KisiDeposu, TakipNoUretici);
 * somut sınıflar Uygulama sınıfında oluşturulup kurucu ile verilir.
 * Bu sayede servis, verinin nerede tutulduğundan ve takip numarasının nasıl
 * üretildiğinden bağımsızdır (gevşek bağlılık / loose coupling).
 */
public class KargoServisi implements KargoYonetimServisi {

    /** Benzersiz numara bulunamazsa sonsuz döngüye girmemek için üst sınır. */
    private static final int AZAMI_DENEME = 100;

    private final GonderiDeposu gonderiDeposu;
    private final KisiDeposu kisiDeposu;
    private final TakipNoUretici takipNoUretici;
    private final KimlikUretici kimlikUretici;

    public KargoServisi(GonderiDeposu gonderiDeposu, KisiDeposu kisiDeposu,
                        TakipNoUretici takipNoUretici, KimlikUretici kimlikUretici) {
        this.gonderiDeposu = gonderiDeposu;
        this.kisiDeposu = kisiDeposu;
        this.takipNoUretici = takipNoUretici;
        this.kimlikUretici = kimlikUretici;
    }

    // ======================= Sorgu işlemleri (tüm roller) =======================

    @Override
    public GonderiBilgisi sorgula(String takipNo) {
        return gonderiGetir(takipNo);   // Gonderi, GonderiBilgisi olarak (salt okunur) döner
    }

    @Override
    public List<HareketKaydi> hareketGecmisi(String takipNo) {
        return gonderiGetir(takipNo).getHareketKayitlari();
    }

    // ======================= Müşteri işlemleri (görevli) =======================

    @Override
    public Gonderici gondericiEkle(String ad, String soyad, String telefon, Adres adres) {
        String temizTelefon = Dogrulayici.telefonGecerli(telefon);
        mukerrerKontrol(temizTelefon, Rol.GONDERICI);
        Gonderici gonderici = new Gonderici(kimlikUretici.sonraki("G"), ad, soyad, temizTelefon, adres);
        kisiDeposu.kaydet(gonderici);
        return gonderici;
    }

    @Override
    public Alici aliciEkle(String ad, String soyad, String telefon, Adres adres) {
        String temizTelefon = Dogrulayici.telefonGecerli(telefon);
        mukerrerKontrol(temizTelefon, Rol.ALICI);
        Alici alici = new Alici(kimlikUretici.sonraki("A"), ad, soyad, temizTelefon, adres);
        kisiDeposu.kaydet(alici);
        return alici;
    }

    @Override
    public List<Gonderici> gondericileriListele() {
        List<Gonderici> liste = new ArrayList<>();
        for (Kisi k : kisiDeposu.roleGoreBul(Rol.GONDERICI)) {
            liste.add((Gonderici) k);
        }
        return liste;
    }

    @Override
    public List<Alici> alicilariListele() {
        List<Alici> liste = new ArrayList<>();
        for (Kisi k : kisiDeposu.roleGoreBul(Rol.ALICI)) {
            liste.add((Alici) k);
        }
        return liste;
    }

    // ======================= Gönderi işlemleri (görevli) =======================

    @Override
    public GonderiBilgisi gonderiOlustur(String gondericiId, String aliciId, Kargo kargo, KargoGorevlisi gorevli) {
        Gonderici gonderici = kisiGetir(gondericiId, Rol.GONDERICI, Gonderici.class);
        Alici alici = kisiGetir(aliciId, Rol.ALICI, Alici.class);
        Gonderi gonderi = new Gonderi(benzersizTakipNo(), gonderici, alici, kargo, gorevli);
        gonderiDeposu.kaydet(gonderi);
        return gonderi;
    }

    @Override
    public List<KargoDurumu> gecilebilecekDurumlar(String takipNo) {
        return DurumKatalogu.sonrakiDurumlar(gonderiGetir(takipNo).getMevcutDurum());
    }

    @Override
    public HareketKaydi durumGuncelle(String takipNo, KargoDurumu yeniDurum, String konum,
                                      String aciklama, KargoGorevlisi gorevli) {
        // Kural kontrolü Gonderi ve durum nesnelerinin içindedir; servis yalnızca yönlendirir.
        return gonderiGetir(takipNo).durumGuncelle(yeniDurum, konum, aciklama, gorevli);
    }

    @Override
    public List<GonderiBilgisi> tumGonderiler() {
        return new ArrayList<GonderiBilgisi>(gonderiDeposu.tumunuGetir());
    }

    // ======================= Yardımcı (private) metotlar =======================

    /** Takip numarasını doğrular ve gönderiyi bulur; bulunamazsa istisna fırlatır. */
    private Gonderi gonderiGetir(String takipNo) {
        String no = Dogrulayici.bosOlamaz(takipNo, "Takip numarası").toUpperCase(Locale.ROOT);
        if (!takipNoUretici.gecerliMi(no)) {
            throw new GecersizVeriException("Takip numarası biçimi hatalı (KT + 12 rakam, ör. KT261215482173).");
        }
        return gonderiDeposu.bul(no).orElseThrow(() -> new GonderiBulunamadiException(no));
    }

    /** Depoda var olmayan bir takip numarası bulana kadar üretir. */
    private String benzersizTakipNo() {
        for (int i = 0; i < AZAMI_DENEME; i++) {
            String aday = takipNoUretici.uret();
            if (!gonderiDeposu.varMi(aday)) {
                return aday;
            }
        }
        throw new IllegalStateException("Benzersiz takip numarası üretilemedi.");
    }

    /** Kimliğe göre kişiyi bulur ve beklenen rolde olduğunu doğrular. */
    private <T extends Kisi> T kisiGetir(String id, Rol beklenenRol, Class<T> tip) {
        String temizId = Dogrulayici.bosOlamaz(id, "Kişi kimliği").toUpperCase(Locale.ROOT);
        Kisi kisi = kisiDeposu.bul(temizId)
                .orElseThrow(() -> new KayitBulunamadiException("'" + temizId + "' kimlikli kişi bulunamadı."));
        if (kisi.getRol() != beklenenRol) {
            throw new GecersizVeriException("'" + temizId + "' bir " + beklenenRol.getGorunenAd() + " değil.");
        }
        return tip.cast(kisi);
    }

    /** Aynı telefonla aynı rolde ikinci kayıt açılmasını engeller. */
    private void mukerrerKontrol(String telefon, Rol rol) {
        for (Kisi k : kisiDeposu.telefonaGoreBul(telefon)) {
            if (k.getRol() == rol) {
                throw new GecersizVeriException("Bu telefonla kayıtlı bir " + rol.getGorunenAd()
                        + " zaten var: " + k.getId());
            }
        }
    }
}
