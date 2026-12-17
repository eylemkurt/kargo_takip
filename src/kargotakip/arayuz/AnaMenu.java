package kargotakip.arayuz;

import java.util.Arrays;
import java.util.List;

import kargotakip.model.kisi.KargoGorevlisi;
import kargotakip.model.kisi.Rol;
import kargotakip.servis.KargoYonetimServisi;
import kargotakip.servis.KimlikDogrulamaServisi;

/**
 * Programın giriş menüsü: kullanıcı rolünü seçtirir ve ilgili alt menüyü açar.
 *
 * Alt menülere servisin YALNIZCA ihtiyaç duydukları arayüzü verilir:
 *  - Görevli menüsü  -> KargoYonetimServisi (tam yetki)
 *  - Müşteri menüsü  -> KargoSorguServisi   (salt okunur)
 * Aynı servis nesnesi, farklı arayüz tipleriyle aktarılır (çok biçimlilik).
 */
public class AnaMenu extends Menu {

    private final KargoYonetimServisi kargoServisi;
    private final KimlikDogrulamaServisi kimlikServisi;

    public AnaMenu(KonsolGirdi girdi, KargoYonetimServisi kargoServisi, KimlikDogrulamaServisi kimlikServisi) {
        super(girdi);
        this.kargoServisi = kargoServisi;
        this.kimlikServisi = kimlikServisi;
    }

    @Override
    protected String baslik() {
        return "KARGO TAKİP VE YÖNETİM SİSTEMİ";
    }

    @Override
    protected List<String> secenekler() {
        return Arrays.asList(
                "Kargo Görevlisi Girişi",
                "Gönderici - Kargomu Takip Et",
                "Alıcı - Kargomu Takip Et");
    }

    @Override
    protected String cikisMetni() {
        return "Çıkış";
    }

    @Override
    protected void secimiIsle(int secim) {
        Menu altMenu;   // Üst tip referansı: hangi alt menünün çalışacağı çalışma zamanında belli olur
        switch (secim) {
            case 1:
                KargoGorevlisi gorevli = kimlikServisi.girisYap(
                        girdi.metinOku("Sicil no: "), girdi.metinOku("Şifre: "));
                bilgi("Hoş geldiniz, " + gorevli.getAdSoyad());
                altMenu = new GorevliMenusu(girdi, kargoServisi, gorevli, new GorevliGonderiGorunumu());
                break;
            case 2:
                altMenu = new MusteriMenusu(girdi, kargoServisi, new MusteriGonderiGorunumu(), Rol.GONDERICI);
                break;
            default:
                altMenu = new MusteriMenusu(girdi, kargoServisi, new MusteriGonderiGorunumu(), Rol.ALICI);
                break;
        }
        altMenu.calistir();   // ÇOK BİÇİMLİ ÇAĞRI
    }
}
