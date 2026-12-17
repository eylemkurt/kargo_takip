package kargotakip.model.kisi;

import kargotakip.servis.Dogrulayici;

/**
 * Kargo kaydı oluşturabilen ve durum güncelleyebilen personel.
 *
 * KALITIM   : Kisi sınıfından türetilir (adresi olmadığı için Musteri'den değil).
 * KAPSÜLLEME: Şifre düz metin olarak tutulmaz ve hiçbir getter ile dışarı verilmez;
 *             yalnızca sifreDogrula() metoduyla kontrol edilebilir.
 */
public class KargoGorevlisi extends Kisi {

    private final String sicilNo;
    private String sube;
    private final int sifreOzeti;   // Şifrenin kendisi değil, özeti (hash) saklanır

    public KargoGorevlisi(String id, String ad, String soyad, String telefon,
                          String sicilNo, String sube, String sifre) {
        super(id, ad, soyad, telefon);
        this.sicilNo = Dogrulayici.bosOlamaz(sicilNo, "Sicil no");
        this.sube = Dogrulayici.bosOlamaz(sube, "Şube");
        this.sifreOzeti = ozetAl(Dogrulayici.bosOlamaz(sifre, "Şifre"));
    }

    /** Basit bir özetleme. (Gerçek sistemde SHA-256 + tuz kullanılmalıdır.) */
    private int ozetAl(String sifre) {
        return (sicilNo + ":" + sifre).hashCode();
    }

    /** Verilen şifrenin doğru olup olmadığını kontrol eder; şifrenin kendisini asla açığa çıkarmaz. */
    public boolean sifreDogrula(String sifre) {
        return sifre != null && ozetAl(sifre) == sifreOzeti;
    }

    @Override
    public Rol getRol() {
        return Rol.KARGO_GOREVLISI;
    }

    public String getSicilNo() {
        return sicilNo;
    }

    public String getSube() {
        return sube;
    }

    public void setSube(String sube) {
        this.sube = Dogrulayici.bosOlamaz(sube, "Şube");
    }

    /** ÇOK BİÇİMLİLİK: Görevli için maskeli bilgi şube adını da içerir. */
    @Override
    public String maskeliBilgi() {
        return super.maskeliBilgi() + " - " + sube + " Şubesi";
    }

    @Override
    public String toString() {
        return super.toString() + " - Sicil: " + sicilNo + " - Şube: " + sube;
    }
}
