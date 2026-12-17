package kargotakip.model.durum;

import java.util.Arrays;
import java.util.List;

/**
 * Kargo durumu: "Teslim Edilemedi".
 * Bu durumdan geçilebilecek durumlar: DagitimaCikti, IadeSurecinde.
 */
public class TeslimEdilemedi extends KargoDurumu {

    @Override
    public String getAd() {
        return "Teslim Edilemedi";
    }

    @Override
    public String getAciklama() {
        return "Alıcıya ulaşılamadığı için kargo teslim edilemedi.";
    }

    @Override
    protected List<Class<? extends KargoDurumu>> izinVerilenGecisler() {
        return Arrays.<Class<? extends KargoDurumu>>asList(DagitimaCikti.class, IadeSurecinde.class);
    }
}
