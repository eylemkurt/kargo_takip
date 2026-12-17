package kargotakip.model.durum;

import java.util.Arrays;
import java.util.List;

/**
 * Kargo durumu: "Yolda".
 * Bu durumdan geçilebilecek durumlar: TransferMerkezinde, DagitimSubesinde.
 */
public class Yolda extends KargoDurumu {

    @Override
    public String getAd() {
        return "Yolda";
    }

    @Override
    public String getAciklama() {
        return "Kargonuz varış bölgesine doğru yola çıktı.";
    }

    @Override
    protected List<Class<? extends KargoDurumu>> izinVerilenGecisler() {
        return Arrays.<Class<? extends KargoDurumu>>asList(TransferMerkezinde.class, DagitimSubesinde.class);
    }
}
