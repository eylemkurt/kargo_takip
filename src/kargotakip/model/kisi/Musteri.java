package kargotakip.model.kisi;

import kargotakip.servis.Dogrulayici;

/**
 * Gönderici ve alıcının ortak atası olan soyut müşteri sınıfı.
 *
 * KALITIM   : Kisi -> Musteri -> (Gonderici, Alici) şeklinde çok seviyeli kalıtım.
 * SOYUTLAMA : Musteri de abstract'tır; getRol() hâlâ alt sınıflara bırakılmıştır.
 * Gönderici ve alıcının ortak özelliği bir adrese sahip olmalarıdır;
 * kargo görevlisinin ise müşteri adresi yoktur. Bu yüzden adres bu ara sınıfta tutulur.
 */
public abstract class Musteri extends Kisi {

    private Adres adres;

    protected Musteri(String id, String ad, String soyad, String telefon, Adres adres) {
        super(id, ad, soyad, telefon);  // Üst sınıfın kurucusunu çağırır
        this.adres = Dogrulayici.nullOlamaz(adres, "Adres");
    }

    public Adres getAdres() {
        return adres;
    }

    public void setAdres(Adres adres) {
        this.adres = Dogrulayici.nullOlamaz(adres, "Adres");
    }

    /**
     * ÇOK BİÇİMLİLİK (override): Müşterinin maskeli bilgisine il/ilçe eklenir.
     * super ile üst sınıftaki davranış yeniden kullanılır.
     */
    @Override
    public String maskeliBilgi() {
        return super.maskeliBilgi() + " - " + adres.kisaAdres();
    }

    @Override
    public String toString() {
        return super.toString() + " - Adres: " + adres;
    }
}
