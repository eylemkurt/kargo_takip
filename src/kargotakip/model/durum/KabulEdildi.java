package kargotakip.model.durum;

import java.util.Arrays;
import java.util.List;

/**
 * Kargo durumu: "Kabul Edildi".
 * Bu durumdan geçilebilecek durumlar: TransferMerkezinde.
 */
public class KabulEdildi extends KargoDurumu {

    @Override
    public String getAd() {
        return "Kabul Edildi";
    }

    @Override
    public String getAciklama() {
        return "Kargonuz şubemiz tarafından teslim alındı.";
    }

    @Override
    protected List<Class<? extends KargoDurumu>> izinVerilenGecisler() {
        return Arrays.<Class<? extends KargoDurumu>>asList(TransferMerkezinde.class);
    }
}
