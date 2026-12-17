package kargotakip.model.gonderi;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import kargotakip.model.durum.KargoDurumu;
import kargotakip.model.hareket.HareketKaydi;
import kargotakip.model.kargo.Kargo;
import kargotakip.model.kisi.Alici;
import kargotakip.model.kisi.Gonderici;

/**
 * Bir gönderinin SALT OKUNUR görünümü.
 *
 * Gönderici ve alıcı rolleri gönderiye yalnızca bu arayüz üzerinden erişir.
 * Arayüzde durum değiştiren hiçbir metot bulunmadığı için müşteriler kargo
 * durumunu değiştiremez; bu yetki yalnızca Gonderi sınıfını doğrudan
 * kullanan kargo yönetim servisine aittir. (Arayüz ayrımı ilkesi)
 */
public interface GonderiBilgisi {

    String getTakipNo();

    Gonderici getGonderici();

    Alici getAlici();

    Kargo getKargo();

    KargoDurumu getMevcutDurum();

    LocalDateTime getOlusturmaZamani();

    LocalDate getTahminiTeslimTarihi();

    /** Hareket (log) kayıtlarının değiştirilemez listesi. */
    List<HareketKaydi> getHareketKayitlari();

    /** Kargo süreci tamamlandı mı? (Teslim edildi / iade edildi) */
    boolean isTamamlandi();
}
