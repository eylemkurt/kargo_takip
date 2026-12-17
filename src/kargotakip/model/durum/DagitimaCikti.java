package kargotakip.model.durum;

import java.util.Arrays;
import java.util.List;

/**
 * Kargo durumu: "Dağıtıma Çıktı".
 * Bu durumdan geçilebilecek durumlar: TeslimEdildi, TeslimEdilemedi.
 */
public class DagitimaCikti extends KargoDurumu {

    @Override
    public String getAd() {
        return "Dağıtıma Çıktı";
    }

    @Override
    public String getAciklama() {
        return "Kargonuz kurye ile dağıtıma çıkarıldı.";
    }

    @Override
    protected List<Class<? extends KargoDurumu>> izinVerilenGecisler() {
        return Arrays.<Class<? extends KargoDurumu>>asList(TeslimEdildi.class, TeslimEdilemedi.class);
    }
}
