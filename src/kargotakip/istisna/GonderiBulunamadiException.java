package kargotakip.istisna;

/** Verilen takip numarasına ait bir gönderi bulunamadığında fırlatılır. */
public class GonderiBulunamadiException extends KargoException {

    private static final long serialVersionUID = 1L;

    public GonderiBulunamadiException(String takipNo) {
        super("'" + takipNo + "' takip numarasına ait gönderi bulunamadı.");
    }
}
