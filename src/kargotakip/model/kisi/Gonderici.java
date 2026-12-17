package kargotakip.model.kisi;

/**
 * Kargoyu gönderen müşteri.
 * KALITIM: Musteri sınıfından türetilmiştir.
 */
public class Gonderici extends Musteri {

    public Gonderici(String id, String ad, String soyad, String telefon, Adres adres) {
        super(id, ad, soyad, telefon, adres);
    }

    /** ÇOK BİÇİMLİLİK: Soyut metodun gönderici için gerçekleştirimi. */
    @Override
    public Rol getRol() {
        return Rol.GONDERICI;
    }
}
