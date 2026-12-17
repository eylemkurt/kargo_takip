package kargotakip.servis;

import java.util.List;

import kargotakip.model.durum.KargoDurumu;
import kargotakip.model.gonderi.GonderiBilgisi;
import kargotakip.model.hareket.HareketKaydi;
import kargotakip.model.kargo.Kargo;
import kargotakip.model.kisi.Adres;
import kargotakip.model.kisi.Alici;
import kargotakip.model.kisi.Gonderici;
import kargotakip.model.kisi.KargoGorevlisi;

/**
 * Kargo görevlisinin kullandığı servis arayüzü.
 * Sorgu işlemlerini KargoSorguServisi'nden KALITIM yoluyla alır,
 * üzerine kayıt oluşturma ve durum güncelleme işlemlerini ekler.
 */
public interface KargoYonetimServisi extends KargoSorguServisi {

    Gonderici gondericiEkle(String ad, String soyad, String telefon, Adres adres);

    Alici aliciEkle(String ad, String soyad, String telefon, Adres adres);

    List<Gonderici> gondericileriListele();

    List<Alici> alicilariListele();

    /**
     * Benzersiz takip numarasıyla yeni bir gönderi oluşturur.
     * @return oluşturulan gönderinin salt okunur görünümü
     */
    GonderiBilgisi gonderiOlustur(String gondericiId, String aliciId, Kargo kargo, KargoGorevlisi gorevli);

    /** Gönderinin mevcut durumundan geçilebilecek durumları listeler. */
    List<KargoDurumu> gecilebilecekDurumlar(String takipNo);

    /** Kargo durumunu günceller ve hareket kaydı oluşturur. */
    HareketKaydi durumGuncelle(String takipNo, KargoDurumu yeniDurum, String konum,
                               String aciklama, KargoGorevlisi gorevli);

    List<GonderiBilgisi> tumGonderiler();
}
