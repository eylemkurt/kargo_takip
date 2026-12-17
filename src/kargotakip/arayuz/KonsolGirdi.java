package kargotakip.arayuz;

import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Konsoldan güvenli veri okuma işlemlerini toplayan sınıf.
 * Tek sorumluluğu: kullanıcıdan girdi almak ve hatalı girdide tekrar sormak.
 * Böylece menü sınıflarında Scanner ve hata yakalama kodu tekrarlanmaz.
 */
public class KonsolGirdi {

    private final Scanner tarayici;

    public KonsolGirdi(Scanner tarayici) {
        this.tarayici = tarayici;
    }

    /** Bir satır metin okur (boş olabilir). Girdi akışı biterse GirdiBittiException fırlatır. */
    public String satirOku(String istem) {
        System.out.print(istem);
        try {
            return tarayici.nextLine().trim();
        } catch (NoSuchElementException e) {
            throw new GirdiBittiException();
        }
    }

    /** Boş olmayan bir metin okuyana kadar sorar. */
    public String metinOku(String istem) {
        while (true) {
            String deger = satirOku(istem);
            if (!deger.isEmpty()) {
                return deger;
            }
            System.out.println("  ! Bu alan boş bırakılamaz.");
        }
    }

    /** Verilen aralıkta bir tam sayı okuyana kadar sorar. */
    public int tamSayiOku(String istem, int min, int maks) {
        while (true) {
            String deger = satirOku(istem);
            try {
                int sayi = Integer.parseInt(deger);
                if (sayi >= min && sayi <= maks) {
                    return sayi;
                }
            } catch (NumberFormatException e) {
                // Aşağıdaki uyarı mesajı gösterilir.
            }
            System.out.println("  ! Lütfen " + min + " ile " + maks + " arasında bir sayı giriniz.");
        }
    }

    /** Pozitif ondalıklı bir sayı okuyana kadar sorar. Virgül de ondalık ayırıcı kabul edilir. */
    public double pozitifSayiOku(String istem) {
        while (true) {
            String deger = satirOku(istem).replace(',', '.');
            try {
                double sayi = Double.parseDouble(deger);
                if (sayi > 0) {
                    return sayi;
                }
            } catch (NumberFormatException e) {
                // Aşağıdaki uyarı mesajı gösterilir.
            }
            System.out.println("  ! Lütfen sıfırdan büyük bir sayı giriniz.");
        }
    }

    /** E/H sorusu sorar. */
    public boolean evetMi(String istem) {
        while (true) {
            String deger = satirOku(istem + " (E/H): ").toUpperCase(Locale.ROOT);
            if (deger.equals("E")) {
                return true;
            }
            if (deger.equals("H")) {
                return false;
            }
            System.out.println("  ! Lütfen E veya H giriniz.");
        }
    }

    /** Girdi akışı sona erdiğinde (ör. Ctrl+D) programın düzgün kapanması için kullanılır. */
    public static class GirdiBittiException extends RuntimeException {
        private static final long serialVersionUID = 1L;

        public GirdiBittiException() {
            super("Girdi akışı sona erdi.");
        }
    }
}
