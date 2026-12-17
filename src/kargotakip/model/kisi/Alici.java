package kargotakip.model.kisi;

/**
 * Kargoyu teslim alacak müşteri.
 * KALITIM: Musteri sınıfından türetilmiştir.
 */
public class Alici extends Musteri {

    public Alici(String id, String ad, String soyad, String telefon, Adres adres) {
        super(id, ad, soyad, telefon, adres);
    }

    /** ÇOK BİÇİMLİLİK: Soyut metodun alıcı için gerçekleştirimi. */
    @Override
    public Rol getRol() {
        return Rol.ALICI;
    }
}
