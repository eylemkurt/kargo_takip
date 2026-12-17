package kargotakip;

import java.util.Scanner;

import kargotakip.arayuz.AnaMenu;
import kargotakip.arayuz.KonsolGirdi;
import kargotakip.depo.BellekGonderiDeposu;
import kargotakip.depo.BellekKisiDeposu;
import kargotakip.depo.GonderiDeposu;
import kargotakip.depo.KisiDeposu;
import kargotakip.model.durum.DagitimSubesinde;
import kargotakip.model.durum.TransferMerkezinde;
import kargotakip.model.durum.Yolda;
import kargotakip.model.gonderi.GonderiBilgisi;
import kargotakip.model.kargo.HizliKargo;
import kargotakip.model.kargo.KirilabilirKargo;
import kargotakip.model.kargo.StandartKargo;
import kargotakip.model.kisi.Adres;
import kargotakip.model.kisi.Alici;
import kargotakip.model.kisi.Gonderici;
import kargotakip.model.kisi.KargoGorevlisi;
import kargotakip.servis.GorevliKimlikDogrulamaServisi;
import kargotakip.servis.KargoServisi;
import kargotakip.servis.KargoYonetimServisi;
import kargotakip.servis.KimlikDogrulamaServisi;
import kargotakip.servis.KimlikUretici;
import kargotakip.servis.KontrolHaneliTakipNoUretici;

/**
 * Programın başlangıç noktası (main).
 *
 * Tek sorumluluğu: nesneleri oluşturup birbirine bağlamak (composition root)
 * ve ana menüyü başlatmak. Somut sınıfların (BellekGonderiDeposu vb.) adı
 * YALNIZCA burada geçer; diğer tüm sınıflar arayüzlerle çalışır.
 */
public class Uygulama {

    public static void main(String[] args) {
        // 1) Altyapı nesneleri (arayüz tipindeki değişkenlere atanır)
        GonderiDeposu gonderiDeposu = new BellekGonderiDeposu();
        KisiDeposu kisiDeposu = new BellekKisiDeposu();
        KimlikUretici kimlikUretici = new KimlikUretici();

        // 2) Servisler (bağımlılıklar kurucu ile enjekte edilir)
        KargoYonetimServisi kargoServisi = new KargoServisi(
                gonderiDeposu, kisiDeposu, new KontrolHaneliTakipNoUretici(), kimlikUretici);
        KimlikDogrulamaServisi kimlikServisi = new GorevliKimlikDogrulamaServisi(kisiDeposu);

        // 3) Deneme amaçlı örnek veriler
        ornekVerileriYukle(kisiDeposu, kimlikUretici, kargoServisi);

        // 4) Konsol arayüzünü başlat
        try (Scanner tarayici = new Scanner(System.in, "UTF-8")) {
            new AnaMenu(new KonsolGirdi(tarayici), kargoServisi, kimlikServisi).calistir();
        } catch (KonsolGirdi.GirdiBittiException e) {
            System.out.println();
        }
        System.out.println("Kargo Takip Sistemi kapatıldı. İyi günler!");
    }

    /**
     * Programı ilk açışta deneyebilmek için görevli, müşteri ve gönderi kayıtları oluşturur.
     */
    private static void ornekVerileriYukle(KisiDeposu kisiDeposu, KimlikUretici kimlikUretici,
                                           KargoYonetimServisi servis) {
        KargoGorevlisi ayse = new KargoGorevlisi(kimlikUretici.sonraki("P"), "Ayşe", "Kaya",
                "05321112233", "1001", "Kadıköy", "1234");
        KargoGorevlisi mehmet = new KargoGorevlisi(kimlikUretici.sonraki("P"), "Mehmet", "Demir",
                "05334445566", "1002", "Çankaya", "1234");
        kisiDeposu.kaydet(ayse);
        kisiDeposu.kaydet(mehmet);

        Gonderici ali = servis.gondericiEkle("Ali", "Yılmaz", "05551234567",
                new Adres("İstanbul", "Kadıköy", "Caferağa Mah. Moda Cad. No:10"));
        Alici zeynep = servis.aliciEkle("Zeynep", "Arslan", "05447654321",
                new Adres("Ankara", "Çankaya", "Kızılay Mah. Atatürk Bulv. No:25"));
        Alici can = servis.aliciEkle("Can", "Öztürk", "05069876543",
                new Adres("İzmir", "Karşıyaka", "Bostanlı Mah. 1800 Sok. No:3"));

        GonderiBilgisi g1 = servis.gonderiOlustur(ali.getId(), zeynep.getId(),
                new StandartKargo(2.5, 30, 20, 15, "Kitap"), ayse);
        servis.durumGuncelle(g1.getTakipNo(), new TransferMerkezinde(), "İstanbul Anadolu Transfer Merkezi", null, ayse);
        servis.durumGuncelle(g1.getTakipNo(), new Yolda(), "İstanbul -> Ankara", null, ayse);
        servis.durumGuncelle(g1.getTakipNo(), new DagitimSubesinde(), "Çankaya Şubesi", null, mehmet);

        GonderiBilgisi g2 = servis.gonderiOlustur(ali.getId(), can.getId(),
                new KirilabilirKargo(4, 40, 40, 30, "Porselen takım", 2500), ayse);
        GonderiBilgisi g3 = servis.gonderiOlustur(ali.getId(), zeynep.getId(),
                new HizliKargo(1, 20, 15, 10, "Telefon kılıfı"), ayse);

        System.out.println("==================================================");
        System.out.println(" Örnek veriler yüklendi:");
        System.out.println("  Görevli girişi  : sicil 1001 / şifre 1234  (Kadıköy)");
        System.out.println("                    sicil 1002 / şifre 1234  (Çankaya)");
        System.out.println("  Örnek takip no  : " + g1.getTakipNo() + " (Dağıtım şubesinde)");
        System.out.println("                    " + g2.getTakipNo() + " (Kabul edildi)");
        System.out.println("                    " + g3.getTakipNo() + " (Kabul edildi)");
        System.out.println("==================================================");
    }
}
