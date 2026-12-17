package kargotakip.model.hareket;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import kargotakip.model.durum.KargoDurumu;
import kargotakip.servis.Dogrulayici;

/**
 * Kargonun tek bir hareketini (durum değişikliğini) temsil eden LOG kaydı.
 *
 * KAPSÜLLEME: Tüm alanlar private final'dır. Log kayıtları sonradan
 * değiştirilemez (immutable); bu, geçmişin güvenilirliğini sağlar.
 */
public final class HareketKaydi {

    private static final DateTimeFormatter BICIM = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    private final int siraNo;
    private final LocalDateTime zaman;
    private final KargoDurumu durum;
    private final String konum;
    private final String aciklama;
    private final String islemYapan;   // Görevlinin maskeli bilgisi (kişisel veri sızmaması için)

    public HareketKaydi(int siraNo, LocalDateTime zaman, KargoDurumu durum,
                        String konum, String aciklama, String islemYapan) {
        this.siraNo = siraNo;
        this.zaman = Dogrulayici.nullOlamaz(zaman, "Zaman");
        this.durum = Dogrulayici.nullOlamaz(durum, "Durum");
        this.konum = Dogrulayici.bosOlamaz(konum, "Konum");
        // Açıklama girilmezse durumun kendi varsayılan açıklaması kullanılır.
        this.aciklama = (aciklama == null || aciklama.trim().isEmpty()) ? durum.getAciklama() : aciklama.trim();
        this.islemYapan = Dogrulayici.bosOlamaz(islemYapan, "İşlemi yapan");
    }

    public int getSiraNo() {
        return siraNo;
    }

    public LocalDateTime getZaman() {
        return zaman;
    }

    public KargoDurumu getDurum() {
        return durum;
    }

    public String getKonum() {
        return konum;
    }

    public String getAciklama() {
        return aciklama;
    }

    public String getIslemYapan() {
        return islemYapan;
    }

    @Override
    public String toString() {
        return String.format("%2d. %s | %-20s | %-22s | %s | İşlem: %s",
                siraNo, zaman.format(BICIM), durum.getAd(), konum, aciklama, islemYapan);
    }
}
