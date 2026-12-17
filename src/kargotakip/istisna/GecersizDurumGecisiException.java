package kargotakip.istisna;

/**
 * Kargo, mevcut durumundan izin verilmeyen bir duruma geçirilmek
 * istendiğinde fırlatılır (ör. "Teslim Edildi" -> "Yolda").
 */
public class GecersizDurumGecisiException extends KargoException {

    private static final long serialVersionUID = 1L;

    public GecersizDurumGecisiException(String mevcut, String hedef) {
        super("Geçersiz durum geçişi: '" + mevcut + "' durumundan '" + hedef + "' durumuna geçilemez.");
    }
}
