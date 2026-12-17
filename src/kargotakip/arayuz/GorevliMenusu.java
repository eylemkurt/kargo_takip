package kargotakip.arayuz;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

import kargotakip.istisna.GecersizVeriException;
import kargotakip.model.durum.KargoDurumu;
import kargotakip.model.gonderi.GonderiBilgisi;
import kargotakip.model.hareket.HareketKaydi;
import kargotakip.model.kargo.DosyaKargo;
import kargotakip.model.kargo.HizliKargo;
import kargotakip.model.kargo.Kargo;
import kargotakip.model.kargo.KirilabilirKargo;
import kargotakip.model.kargo.StandartKargo;
import kargotakip.model.kisi.Adres;
import kargotakip.model.kisi.Alici;
import kargotakip.model.kisi.Gonderici;
import kargotakip.model.kisi.KargoGorevlisi;
import kargotakip.model.kisi.Kisi;
import kargotakip.servis.KargoYonetimServisi;

/**
 * Kargo görevlisinin işlem menüsü: müşteri ekleme, gönderi oluşturma,
 * durum güncelleme ve tüm sorgular.
 * Yalnızca KargoYonetimServisi arayüzüne bağımlıdır.
 */
public class GorevliMenusu extends Menu {

    private final KargoYonetimServisi servis;
    private final KargoGorevlisi gorevli;     // Oturum açmış görevli
    private final GonderiGorunumu gorunum;

    public GorevliMenusu(KonsolGirdi girdi, KargoYonetimServisi servis,
                         KargoGorevlisi gorevli, GonderiGorunumu gorunum) {
        super(girdi);
        this.servis = servis;
        this.gorevli = gorevli;
        this.gorunum = gorunum;
    }

    @Override
    protected String baslik() {
        return "KARGO GÖREVLİSİ PANELİ - " + gorevli.getAdSoyad() + " (" + gorevli.getSube() + ")";
    }

    @Override
    protected List<String> secenekler() {
        return Arrays.asList(
                "Gönderici ekle",
                "Alıcı ekle",
                "Kayıtlı gönderici / alıcıları listele",
                "Yeni kargo gönderisi oluştur",
                "Kargo durumunu güncelle",
                "Kargo sorgula (takip no)",
                "Kargo hareket geçmişini görüntüle",
                "Tüm gönderileri listele");
    }

    @Override
    protected String cikisMetni() {
        return "Oturumu kapat";
    }

    @Override
    protected void secimiIsle(int secim) {
        switch (secim) {
            case 1: gondericiEkle(); break;
            case 2: aliciEkle(); break;
            case 3: kisileriListele(); break;
            case 4: gonderiOlustur(); break;
            case 5: durumGuncelle(); break;
            case 6: gorunum.detayYazdir(servis.sorgula(girdi.metinOku("Takip numarası: "))); break;
            case 7: hareketGecmisi(); break;
            case 8: tumGonderiler(); break;
            default: break;
        }
    }

    // ---------------------- İşlemler ----------------------

    private Gonderici gondericiEkle() {
        System.out.println("\n  -- Yeni Gönderici --");
        Gonderici g = servis.gondericiEkle(girdi.metinOku("Ad: "), girdi.metinOku("Soyad: "),
                girdi.metinOku("Telefon (05xxxxxxxxx): "), adresOku());
        bilgi("Gönderici kaydedildi. Kimlik: " + g.getId());
        return g;
    }

    private Alici aliciEkle() {
        System.out.println("\n  -- Yeni Alıcı --");
        Alici a = servis.aliciEkle(girdi.metinOku("Ad: "), girdi.metinOku("Soyad: "),
                girdi.metinOku("Telefon (05xxxxxxxxx): "), adresOku());
        bilgi("Alıcı kaydedildi. Kimlik: " + a.getId());
        return a;
    }

    private Adres adresOku() {
        return new Adres(girdi.metinOku("İl: "), girdi.metinOku("İlçe: "), girdi.metinOku("Açık adres: "));
    }

    private void kisileriListele() {
        System.out.println("\n  -- Göndericiler --");
        listeYazdir(servis.gondericileriListele());
        System.out.println("  -- Alıcılar --");
        listeYazdir(servis.alicilariListele());
    }

    /** Generic metot: Gonderici veya Alici listesini aynı kodla yazdırır. */
    private void listeYazdir(List<? extends Kisi> kisiler) {
        if (kisiler.isEmpty()) {
            System.out.println("  (kayıt yok)");
        }
        for (Kisi k : kisiler) {
            System.out.println("  " + k);
        }
    }

    private void gonderiOlustur() {
        System.out.println("\n  -- Yeni Gönderi --");
        String gondericiId = kisiSecVeyaEkle(true);
        String aliciId = kisiSecVeyaEkle(false);
        Kargo kargo = kargoOku();
        GonderiBilgisi g = servis.gonderiOlustur(gondericiId, aliciId, kargo, gorevli);
        bilgi("Gönderi oluşturuldu. TAKİP NUMARASI: " + g.getTakipNo()
                + String.format("  (Ücret: %.2f TL)", g.getKargo().ucretHesapla()));
    }

    /** Var olan kişinin kimliğini sorar veya yeni kişi ekletir. */
    private String kisiSecVeyaEkle(boolean gonderici) {
        String rolAdi = gonderici ? "Gönderici" : "Alıcı";
        if (girdi.evetMi(rolAdi + " sistemde kayıtlı mı?")) {
            listeYazdir(gonderici ? servis.gondericileriListele() : servis.alicilariListele());
            return girdi.metinOku(rolAdi + " kimliği (ör. " + (gonderici ? "G0001" : "A0001") + "): ");
        }
        return gonderici ? gondericiEkle().getId() : aliciEkle().getId();
    }

    /**
     * Kargo türünü sorar ve ilgili alt sınıftan nesne oluşturur.
     * Dönüş tipi soyut Kargo'dur; çağıran kod gerçek türü bilmez (çok biçimlilik).
     */
    private Kargo kargoOku() {
        System.out.println("  Kargo türü: 1-Standart  2-Hızlı  3-Kırılabilir  4-Dosya/Evrak");
        int tur = girdi.tamSayiOku("Seçiminiz: ", 1, 4);
        String icerik = girdi.metinOku("İçerik: ");
        double agirlik = girdi.pozitifSayiOku("Ağırlık (kg): ");
        if (tur == 4) {
            return new DosyaKargo(agirlik, icerik);
        }
        double en = girdi.pozitifSayiOku("En (cm): ");
        double boy = girdi.pozitifSayiOku("Boy (cm): ");
        double yukseklik = girdi.pozitifSayiOku("Yükseklik (cm): ");
        switch (tur) {
            case 1: return new StandartKargo(agirlik, en, boy, yukseklik, icerik);
            case 2: return new HizliKargo(agirlik, en, boy, yukseklik, icerik);
            case 3: return new KirilabilirKargo(agirlik, en, boy, yukseklik, icerik,
                    girdi.pozitifSayiOku("Beyan değeri (TL): "));
            default: throw new GecersizVeriException("Geçersiz kargo türü.");
        }
    }

    private void durumGuncelle() {
        String takipNo = girdi.metinOku("Takip numarası: ");
        GonderiBilgisi g = servis.sorgula(takipNo);
        System.out.println("  Mevcut durum: " + g.getMevcutDurum().getAd());

        List<KargoDurumu> secenekler = servis.gecilebilecekDurumlar(takipNo);
        if (secenekler.isEmpty()) {
            System.out.println("  Bu gönderinin süreci tamamlanmış, durum güncellenemez.");
            return;
        }
        System.out.println("  Geçilebilecek durumlar:");
        for (int i = 0; i < secenekler.size(); i++) {
            System.out.println("    " + (i + 1) + " - " + secenekler.get(i).getAd());
        }
        int secim = girdi.tamSayiOku("Yeni durum: ", 1, secenekler.size());
        String konum = girdi.metinOku("Konum (ör. İstanbul Transfer Merkezi): ");
        String aciklama = girdi.satirOku("Açıklama (boş bırakılırsa varsayılan): ");

        HareketKaydi kayit = servis.durumGuncelle(takipNo, secenekler.get(secim - 1), konum, aciklama, gorevli);
        bilgi("Durum güncellendi ve log kaydı oluşturuldu:\n  " + kayit);
    }

    private void hareketGecmisi() {
        String takipNo = girdi.metinOku("Takip numarası: ");
        gorunum.hareketleriYazdir(takipNo.toUpperCase(Locale.ROOT), servis.hareketGecmisi(takipNo));
    }

    private void tumGonderiler() {
        List<GonderiBilgisi> liste = servis.tumGonderiler();
        System.out.println("\n  -- Tüm Gönderiler (" + liste.size() + ") --");
        for (GonderiBilgisi g : liste) {
            System.out.println("  " + g);
        }
    }
}
