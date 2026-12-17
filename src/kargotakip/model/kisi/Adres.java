package kargotakip.model.kisi;

import kargotakip.servis.Dogrulayici;

/**
 * Bir kişinin adres bilgisini tutan değişmez (immutable) sınıf.
 * KAPSÜLLEME: Alanlar private final'dır; oluşturulduktan sonra değiştirilemez,
 * yalnızca getter metotlarıyla okunabilir.
 */
public final class Adres {

    private final String il;
    private final String ilce;
    private final String acikAdres;

    /**
     * Kurucu metot: tüm alanları doğrulayarak adres nesnesi oluşturur.
     */
    public Adres(String il, String ilce, String acikAdres) {
        this.il = Dogrulayici.bosOlamaz(il, "İl");
        this.ilce = Dogrulayici.bosOlamaz(ilce, "İlçe");
        this.acikAdres = Dogrulayici.bosOlamaz(acikAdres, "Açık adres");
    }

    public String getIl() {
        return il;
    }

    public String getIlce() {
        return ilce;
    }

    public String getAcikAdres() {
        return acikAdres;
    }

    /** Gizlilik için yalnızca il/ilçe bilgisini döndürür. */
    public String kisaAdres() {
        return ilce + " / " + il;
    }

    @Override
    public String toString() {
        return acikAdres + ", " + ilce + " / " + il;
    }
}
