package kargotakip.model.durum;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Sistemdeki tüm kargo durumlarını bilen tek sınıf.
 * Tek sorumluluğu: durum nesnelerini sağlamak ve bir durumdan
 * geçilebilecek durumları listelemek.
 */
public final class DurumKatalogu {

    /** Tüm durumların süreç sırasına göre değiştirilemez listesi. */
    private static final List<KargoDurumu> TUM_DURUMLAR = Collections.unmodifiableList(Arrays.asList(
            new KabulEdildi(),
            new TransferMerkezinde(),
            new Yolda(),
            new DagitimSubesinde(),
            new DagitimaCikti(),
            new TeslimEdildi(),
            new TeslimEdilemedi(),
            new IadeSurecinde(),
            new IadeEdildi()
    ));

    private DurumKatalogu() {
    }

    /** Yeni oluşturulan her gönderinin başlangıç durumu. */
    public static KargoDurumu baslangicDurumu() {
        return TUM_DURUMLAR.get(0);
    }

    public static List<KargoDurumu> tumDurumlar() {
        return TUM_DURUMLAR;
    }

    /** Verilen durumdan kurallara uygun olarak geçilebilecek durumları döndürür. */
    public static List<KargoDurumu> sonrakiDurumlar(KargoDurumu mevcut) {
        List<KargoDurumu> sonuc = new ArrayList<>();
        for (KargoDurumu aday : TUM_DURUMLAR) {
            if (mevcut.gecisYapilabilirMi(aday)) {   // Çok biçimli çağrı
                sonuc.add(aday);
            }
        }
        return sonuc;
    }
}
