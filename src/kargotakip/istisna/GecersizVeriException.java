package kargotakip.istisna;

/** Boş, negatif veya biçimi hatalı veri girildiğinde fırlatılır. */
public class GecersizVeriException extends KargoException {

    private static final long serialVersionUID = 1L;

    public GecersizVeriException(String mesaj) {
        super(mesaj);
    }
}
