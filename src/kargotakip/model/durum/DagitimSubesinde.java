package kargotakip.model.durum;

import java.util.Arrays;
import java.util.List;

/**
 * Kargo durumu: "Dağıtım Şubesinde".
 * Bu durumdan geçilebilecek durumlar: DagitimaCikti.
 */
public class DagitimSubesinde extends KargoDurumu {

    @Override
    public String getAd() {
        return "Dağıtım Şubesinde";
    }

    @Override
    public String getAciklama() {
        return "Kargonuz teslimat yapacak şubeye ulaştı.";
    }

    @Override
    protected List<Class<? extends KargoDurumu>> izinVerilenGecisler() {
        return Arrays.<Class<? extends KargoDurumu>>asList(DagitimaCikti.class);
    }
}
