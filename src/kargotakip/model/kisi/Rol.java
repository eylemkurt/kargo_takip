package kargotakip.model.kisi;

/**
 * Sistemdeki kullanıcı rolleri.
 * Her rolün ekranda gösterilecek bir adı vardır.
 */
public enum Rol {
    GONDERICI("Gönderici"),
    ALICI("Alıcı"),
    KARGO_GOREVLISI("Kargo Görevlisi");

    private final String gorunenAd;

    Rol(String gorunenAd) {
        this.gorunenAd = gorunenAd;
    }

    public String getGorunenAd() {
        return gorunenAd;
    }
}
