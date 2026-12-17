package kargotakip.istisna;

/** Kargo görevlisi girişinde sicil numarası veya şifre hatalı olduğunda fırlatılır. */
public class KimlikDogrulamaException extends KargoException {

    private static final long serialVersionUID = 1L;

    public KimlikDogrulamaException() {
        super("Sicil numarası veya şifre hatalı.");
    }
}
