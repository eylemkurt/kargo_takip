package kargotakip.arayuz;

import java.time.format.DateTimeFormatter;
import java.util.List;

import kargotakip.model.gonderi.GonderiBilgisi;
import kargotakip.model.hareket.HareketKaydi;
import kargotakip.model.kisi.Kisi;

/**
 * Gönderi bilgilerini ekrana yazdıran soyut sınıf.
 *
 * Kargo görevlisi kişilerin tüm bilgilerini görürken, takip numarasıyla sorgu
 * yapan müşteri yalnızca maskelenmiş bilgileri görmelidir. Bu fark
 * kisiBilgisi() soyut metoduyla alt sınıflara bırakılmıştır (ÇOK BİÇİMLİLİK).
 */
public abstract class GonderiGorunumu {

    private static final DateTimeFormatter TARIH = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
    private static final DateTimeFormatter GUN = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    /** Kişinin bu görünümde nasıl gösterileceğini belirler. */
    protected abstract String kisiBilgisi(Kisi kisi);

    /** Gönderinin detaylı bilgilerini ve güncel durumunu yazdırır. */
    public void detayYazdir(GonderiBilgisi g) {
        System.out.println("\n  ---------------- GÖNDERİ BİLGİLERİ ----------------");
        System.out.println("  Takip No        : " + g.getTakipNo());
        System.out.println("  Gönderici       : " + kisiBilgisi(g.getGonderici()));
        System.out.println("  Alıcı           : " + kisiBilgisi(g.getAlici()));
        System.out.println("  Kargo           : " + g.getKargo());
        System.out.println("  Oluşturma       : " + g.getOlusturmaZamani().format(TARIH));
        System.out.println("  Güncel Durum    : " + g.getMevcutDurum().getAd()
                + " - " + g.getMevcutDurum().getAciklama());
        HareketKaydi son = g.getHareketKayitlari().get(g.getHareketKayitlari().size() - 1);
        System.out.println("  Son Konum       : " + son.getKonum() + " (" + son.getZaman().format(TARIH) + ")");
        if (g.isTamamlandi()) {
            System.out.println("  Süreç           : TAMAMLANDI");
        } else {
            System.out.println("  Tahmini Teslim  : " + g.getTahminiTeslimTarihi().format(GUN));
        }
        System.out.println("  ---------------------------------------------------");
    }

    /** Hareket (log) geçmişini tablo hâlinde yazdırır. */
    public void hareketleriYazdir(String takipNo, List<HareketKaydi> kayitlar) {
        System.out.println("\n  ----- HAREKET GEÇMİŞİ: " + takipNo + " (" + kayitlar.size() + " kayıt) -----");
        for (HareketKaydi kayit : kayitlar) {
            System.out.println("  " + kayit);
        }
    }
}
