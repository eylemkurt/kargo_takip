package kargotakip.servis;

import kargotakip.istisna.GecersizVeriException;

/**
 * Girdi doğrulama yardımcı sınıfı.
 * Tek sorumluluğu: değerlerin geçerliliğini kontrol edip hatalıysa istisna fırlatmak.
 * Nesnesi oluşturulamaz (private kurucu), yalnızca statik metotlar içerir.
 */
public final class Dogrulayici {

    private Dogrulayici() {
        // Yardımcı sınıf: örneklenmesi engellenir.
    }

    /** Metnin null veya boş olmadığını kontrol eder, kırpılmış hâlini döndürür. */
    public static String bosOlamaz(String deger, String alanAdi) {
        if (deger == null || deger.trim().isEmpty()) {
            throw new GecersizVeriException(alanAdi + " boş bırakılamaz.");
        }
        return deger.trim();
    }

    /** Sayının sıfırdan büyük olduğunu kontrol eder. */
    public static double pozitifOlmali(double deger, String alanAdi) {
        if (deger <= 0) {
            throw new GecersizVeriException(alanAdi + " sıfırdan büyük olmalıdır.");
        }
        return deger;
    }

    /** Telefon numarasının 10-11 haneli ve yalnızca rakamlardan oluştuğunu kontrol eder. */
    public static String telefonGecerli(String telefon) {
        String temiz = bosOlamaz(telefon, "Telefon").replaceAll("[\\s-]", "");
        if (!temiz.matches("\\d{10,11}")) {
            throw new GecersizVeriException("Telefon numarası 10-11 haneli ve yalnızca rakam olmalıdır.");
        }
        return temiz;
    }

    /** Nesnenin null olmadığını kontrol eder. */
    public static <T> T nullOlamaz(T nesne, String alanAdi) {
        if (nesne == null) {
            throw new GecersizVeriException(alanAdi + " belirtilmelidir.");
        }
        return nesne;
    }
}
