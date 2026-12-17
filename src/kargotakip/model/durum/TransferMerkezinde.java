package kargotakip.model.durum;

import java.util.Arrays;
import java.util.List;

/**
 * Kargo durumu: "Transfer Merkezinde".
 * Bu durumdan geçilebilecek durumlar: Yolda.
 */
public class TransferMerkezinde extends KargoDurumu {

    @Override
    public String getAd() {
        return "Transfer Merkezinde";
    }

    @Override
    public String getAciklama() {
        return "Kargonuz transfer merkezinde işlem görüyor.";
    }

    @Override
    protected List<Class<? extends KargoDurumu>> izinVerilenGecisler() {
        return Arrays.<Class<? extends KargoDurumu>>asList(Yolda.class);
    }
}
