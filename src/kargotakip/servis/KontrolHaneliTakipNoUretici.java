package kargotakip.servis;

import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * "KT" + yyMMdd + 5 rastgele rakam + 1 kontrol hanesi biçiminde takip numarası üretir.
 * Örnek: KT261215482173
 *
 * Son hane, önceki rakamlardan hesaplanan bir kontrol hanesidir (Luhn algoritması).
 * Böylece kullanıcı numarayı yanlış yazarsa (ör. bir rakamı değiştirirse)
 * depoya hiç gidilmeden hata tespit edilebilir.
 */
public class KontrolHaneliTakipNoUretici implements TakipNoUretici {

    private static final String ON_EK = "KT";
    private static final DateTimeFormatter TARIH = DateTimeFormatter.ofPattern("yyMMdd");
    private static final int RASTGELE_HANE = 5;

    private final SecureRandom rastgele = new SecureRandom();

    @Override
    public String uret() {
        StringBuilder rakamlar = new StringBuilder(LocalDate.now().format(TARIH));
        for (int i = 0; i < RASTGELE_HANE; i++) {
            rakamlar.append(rastgele.nextInt(10));
        }
        rakamlar.append(kontrolHanesi(rakamlar.toString()));
        return ON_EK + rakamlar;
    }

    @Override
    public boolean gecerliMi(String takipNo) {
        if (takipNo == null) {
            return false;
        }
        String no = takipNo.trim().toUpperCase(Locale.ROOT);
        if (!no.matches(ON_EK + "\\d{12}")) {
            return false;
        }
        String govde = no.substring(ON_EK.length(), no.length() - 1);
        int beklenen = Character.getNumericValue(no.charAt(no.length() - 1));
        return kontrolHanesi(govde) == beklenen;
    }

    /** Luhn algoritmasıyla kontrol hanesi hesaplar. */
    private int kontrolHanesi(String rakamlar) {
        int toplam = 0;
        boolean ikiyleCarp = true;   // Sağdan başlayarak her ikinci rakam iki ile çarpılır
        for (int i = rakamlar.length() - 1; i >= 0; i--) {
            int r = rakamlar.charAt(i) - '0';
            if (ikiyleCarp) {
                r *= 2;
                if (r > 9) {
                    r -= 9;
                }
            }
            toplam += r;
            ikiyleCarp = !ikiyleCarp;
        }
        return (10 - (toplam % 10)) % 10;
    }
}
