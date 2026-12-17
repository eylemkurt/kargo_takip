package kargotakip.model.hareket;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import kargotakip.model.durum.KargoDurumu;

/**
 * Bir gönderiye ait tüm hareket (log) kayıtlarını tutan sınıf.
 * Tek sorumluluğu: log kayıtlarını sırayla eklemek ve okunmalarını sağlamak.
 *
 * KAPSÜLLEME: İç liste dışarıya asla doğrudan verilmez; yalnızca
 * değiştirilemez (unmodifiable) bir görünümü döndürülür. Böylece kimse
 * geçmiş kayıtları silemez ya da değiştiremez; sadece ekleme yapılabilir.
 */
public class HareketGecmisi {

    private final List<HareketKaydi> kayitlar = new ArrayList<>();

    /** Yeni bir hareket kaydı oluşturup geçmişe ekler ve eklenen kaydı döndürür. */
    public HareketKaydi kayitEkle(KargoDurumu durum, String konum, String aciklama, String islemYapan) {
        HareketKaydi kayit = new HareketKaydi(kayitlar.size() + 1, LocalDateTime.now(),
                durum, konum, aciklama, islemYapan);
        kayitlar.add(kayit);
        return kayit;
    }

    /** Kayıtların salt okunur listesi (eskiden yeniye). */
    public List<HareketKaydi> getKayitlar() {
        return Collections.unmodifiableList(kayitlar);
    }

    /** En son eklenen kayıt; kayıt yoksa null. */
    public HareketKaydi sonKayit() {
        return kayitlar.isEmpty() ? null : kayitlar.get(kayitlar.size() - 1);
    }

    public int kayitSayisi() {
        return kayitlar.size();
    }
}
