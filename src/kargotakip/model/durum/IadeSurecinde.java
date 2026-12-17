package kargotakip.model.durum;

import java.util.Arrays;
import java.util.List;

/**
 * Kargo durumu: "İade Sürecinde".
 * Bu durumdan geçilebilecek durumlar: IadeEdildi.
 */
public class IadeSurecinde extends KargoDurumu {

    @Override
    public String getAd() {
        return "İade Sürecinde";
    }

    @Override
    public String getAciklama() {
        return "Kargo göndericiye iade edilmek üzere yola çıkarıldı.";
    }

    @Override
    protected List<Class<? extends KargoDurumu>> izinVerilenGecisler() {
        return Arrays.<Class<? extends KargoDurumu>>asList(IadeEdildi.class);
    }
}
