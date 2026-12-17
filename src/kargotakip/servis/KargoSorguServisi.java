package kargotakip.servis;

import java.util.List;

import kargotakip.model.gonderi.GonderiBilgisi;
import kargotakip.model.hareket.HareketKaydi;

/**
 * Gönderici ve alıcının kullanabileceği SALT OKUNUR servis arayüzü.
 *
 * Müşteri menüsü yalnızca bu arayüzü tanır; bu sayede derleme zamanında
 * bile müşterinin durum güncelleme gibi yetkisiz bir işlemi çağırması
 * imkânsızdır. (Arayüz Ayrımı İlkesi - Interface Segregation)
 */
public interface KargoSorguServisi {

    /** Takip numarasına ait gönderinin bilgilerini ve güncel durumunu getirir. */
    GonderiBilgisi sorgula(String takipNo);

    /** Takip numarasına ait gönderinin tüm hareket (log) kayıtlarını getirir. */
    List<HareketKaydi> hareketGecmisi(String takipNo);
}
