package kargotakip.model.durum;

/** Son durum: kargo alıcıya teslim edildi. Bu durumdan başka duruma geçilemez. */
public class TeslimEdildi extends SonDurum {

    @Override
    public String getAd() {
        return "Teslim Edildi";
    }

    @Override
    public String getAciklama() {
        return "Kargonuz alıcıya teslim edildi.";
    }
}
