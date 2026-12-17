package kargotakip.model.kisi;

import kargotakip.servis.Dogrulayici;

/**
 * Sistemdeki tüm kişilerin (gönderici, alıcı, kargo görevlisi) ortak atası.
 *
 * SOYUTLAMA : Sınıf abstract'tır; doğrudan "Kisi" nesnesi oluşturulamaz.
 *             Her alt sınıf kendi rolünü getRol() ile tanımlamak zorundadır.
 * KAPSÜLLEME: Tüm alanlar private'tır; dışarıdan yalnızca getter / kontrollü
 *             setter metotlarıyla erişilir ve setter'larda doğrulama yapılır.
 * KALITIM   : Gonderici, Alici ve KargoGorevlisi bu sınıftan türetilir.
 */
public abstract class Kisi {

    private final String id;     // Sistem tarafından verilen benzersiz kimlik (değiştirilemez)
    private final String ad;
    private final String soyad;
    private String telefon;      // Değiştirilebilir, ama yalnızca doğrulanarak

    /**
     * Alt sınıfların çağırdığı kurucu metot (protected: yalnızca alt sınıflar kullanır).
     */
    protected Kisi(String id, String ad, String soyad, String telefon) {
        this.id = Dogrulayici.bosOlamaz(id, "Kimlik");
        this.ad = Dogrulayici.bosOlamaz(ad, "Ad");
        this.soyad = Dogrulayici.bosOlamaz(soyad, "Soyad");
        this.telefon = Dogrulayici.telefonGecerli(telefon);
    }

    // ---------------------- Soyut metotlar ----------------------

    /** Kişinin sistemdeki rolünü döndürür. Her alt sınıf farklı cevap verir (çok biçimlilik). */
    public abstract Rol getRol();

    // ---------------------- Getter / Setter ----------------------

    public String getId() {
        return id;
    }

    public String getAd() {
        return ad;
    }

    public String getSoyad() {
        return soyad;
    }

    public String getAdSoyad() {
        return ad + " " + soyad;
    }

    public String getTelefon() {
        return telefon;
    }

    /** Telefon numarasını doğrulama yaparak günceller. */
    public void setTelefon(String telefon) {
        this.telefon = Dogrulayici.telefonGecerli(telefon);
    }

    // ---------------------- Ortak davranışlar ----------------------

    /**
     * Kişiyi gizlilik kurallarına uygun, maskelenmiş biçimde tanıtır.
     * Örn: "Ahmet Y***** (Gönderici)". Takip numarasını bilen herkes sorgu
     * yapabildiği için kişisel veriler bu metotla kısmen gizlenir.
     * Alt sınıflar bu metodu ezerek (override) ek bilgi verebilir.
     */
    public String maskeliBilgi() {
        return ad + " " + maskele(soyad) + " (" + getRol().getGorunenAd() + ")";
    }

    /** Telefonu "05** *** ** 67" biçiminde maskeler. */
    public String maskeliTelefon() {
        return telefon.substring(0, 2) + "** *** ** " + telefon.substring(telefon.length() - 2);
    }

    /** Bir metnin ilk harfi hariç tamamını yıldızlar. Alt sınıfların da kullanabilmesi için protected. */
    protected static String maskele(String metin) {
        if (metin.length() <= 1) {
            return metin;
        }
        StringBuilder sb = new StringBuilder().append(metin.charAt(0));
        for (int i = 1; i < metin.length(); i++) {
            sb.append('*');
        }
        return sb.toString();
    }

    /** Görevlinin gördüğü tam bilgi. */
    @Override
    public String toString() {
        return "[" + id + "] " + getAdSoyad() + " - " + getRol().getGorunenAd() + " - Tel: " + telefon;
    }
}
