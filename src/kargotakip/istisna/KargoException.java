package kargotakip.istisna;

/**
 * Sistemdeki tüm özel hataların atası olan soyut istisna sınıfı.
 * (Kalıtım: diğer tüm özel istisnalar bu sınıftan türetilir.)
 * RuntimeException'dan türediği için çağıranı try-catch yazmaya zorlamaz,
 * ancak arayüz katmanı bu tipi yakalayarak kullanıcıya anlamlı mesaj gösterir.
 */
public abstract class KargoException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /** @param mesaj kullanıcıya gösterilecek hata mesajı */
    protected KargoException(String mesaj) {
        super(mesaj);
    }
}
