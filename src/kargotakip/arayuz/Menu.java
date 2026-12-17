package kargotakip.arayuz;

import java.util.List;

import kargotakip.istisna.KargoException;

/**
 * Tüm konsol menülerinin soyut atası (Template Method tasarım kalıbı).
 *
 * SOYUTLAMA     : baslik(), secenekler() ve secimiIsle() soyuttur; her menü
 *                 kendi içeriğini tanımlar.
 * ÇOK BİÇİMLİLİK: calistir() metodu tüm menülerde aynıdır, ama içinde çağrılan
 *                 soyut metotlar nesnenin gerçek tipine göre farklı çalışır.
 * KALITIM       : AnaMenu, GorevliMenusu ve MusteriMenusu bu sınıftan türer.
 */
public abstract class Menu {

    /** Alt sınıfların kullanabilmesi için protected. */
    protected final KonsolGirdi girdi;

    protected Menu(KonsolGirdi girdi) {
        this.girdi = girdi;
    }

    /** Menünün üst başlığı. */
    protected abstract String baslik();

    /** Ekranda 1'den başlayarak numaralandırılacak seçenekler. */
    protected abstract List<String> secenekler();

    /** Seçilen işlemi yürütür. */
    protected abstract void secimiIsle(int secim);

    /** "0" seçeneğinin metni. Alt sınıflar ezebilir (ana menüde "Çıkış", diğerlerinde "Geri"). */
    protected String cikisMetni() {
        return "Geri dön";
    }

    /**
     * ŞABLON METOT: Menü döngüsü. final olduğu için alt sınıflar bu akışı
     * değiştiremez, yalnızca soyut adımları doldurur.
     */
    public final void calistir() {
        while (true) {
            System.out.println();
            System.out.println("==================================================");
            System.out.println("  " + baslik());
            System.out.println("==================================================");
            List<String> liste = secenekler();
            for (int i = 0; i < liste.size(); i++) {
                System.out.println("  " + (i + 1) + " - " + liste.get(i));
            }
            System.out.println("  0 - " + cikisMetni());
            int secim = girdi.tamSayiOku("Seçiminiz: ", 0, liste.size());
            if (secim == 0) {
                return;
            }
            try {
                secimiIsle(secim);
            } catch (KargoException e) {
                // İş kuralı hataları programı durdurmaz; kullanıcıya bildirilir.
                System.out.println("\n  [HATA] " + e.getMessage());
            }
        }
    }

    /** Alt menülerde ortak kullanılan bilgi mesajı. */
    protected void bilgi(String mesaj) {
        System.out.println("\n  [OK] " + mesaj);
    }
}
