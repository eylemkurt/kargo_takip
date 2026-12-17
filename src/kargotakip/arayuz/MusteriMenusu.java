package kargotakip.arayuz;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

import kargotakip.model.kisi.Rol;
import kargotakip.servis.KargoSorguServisi;

/**
 * Gönderici ve alıcının kullandığı menü.
 *
 * DİKKAT: Bu sınıf yalnızca KargoSorguServisi ARAYÜZÜNÜ tanır. Bu arayüzde
 * durum güncelleme veya kayıt oluşturma metodu olmadığından, müşterilerin bu
 * işlemleri yapması tasarım gereği imkânsızdır.
 */
public class MusteriMenusu extends Menu {

    /** Türkçe büyük harf dönüşümü için (i -> İ). */
    private static final Locale TURKCE = Locale.forLanguageTag("tr-TR");

    private final KargoSorguServisi sorguServisi;
    private final GonderiGorunumu gorunum;
    private final Rol rol;

    public MusteriMenusu(KonsolGirdi girdi, KargoSorguServisi sorguServisi,
                         GonderiGorunumu gorunum, Rol rol) {
        super(girdi);
        this.sorguServisi = sorguServisi;
        this.gorunum = gorunum;
        this.rol = rol;
    }

    @Override
    protected String baslik() {
        return rol.getGorunenAd().toUpperCase(TURKCE) + " - KARGO SORGULAMA";
    }

    @Override
    protected List<String> secenekler() {
        return Arrays.asList(
                "Kargo bilgisi ve güncel durum sorgula",
                "Kargo hareket geçmişini görüntüle");
    }

    @Override
    protected void secimiIsle(int secim) {
        String takipNo = girdi.metinOku("Takip numarası: ");
        if (secim == 1) {
            gorunum.detayYazdir(sorguServisi.sorgula(takipNo));
        } else {
            gorunum.hareketleriYazdir(takipNo.toUpperCase(Locale.ROOT), sorguServisi.hareketGecmisi(takipNo));
        }
    }
}
