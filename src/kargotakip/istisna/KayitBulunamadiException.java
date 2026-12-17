package kargotakip.istisna;

/** Aranan kişi (gönderici / alıcı) kaydı bulunamadığında fırlatılır. */
public class KayitBulunamadiException extends KargoException {

    private static final long serialVersionUID = 1L;

    public KayitBulunamadiException(String mesaj) {
        super(mesaj);
    }
}
