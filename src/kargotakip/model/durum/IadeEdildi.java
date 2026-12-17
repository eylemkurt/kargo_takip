package kargotakip.model.durum;

/** Son durum: kargo göndericiye iade edildi. Bu durumdan başka duruma geçilemez. */
public class IadeEdildi extends SonDurum {

    @Override
    public String getAd() {
        return "İade Edildi";
    }

    @Override
    public String getAciklama() {
        return "Kargo göndericiye iade edildi.";
    }
}
