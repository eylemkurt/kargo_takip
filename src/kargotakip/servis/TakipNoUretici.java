package kargotakip.servis;

/**
 * Takip numarası üretme sözleşmesi.
 * SOYUTLAMA: Servis, numaranın hangi algoritmayla üretildiğini bilmez.
 * Farklı bir biçim istenirse yalnızca yeni bir gerçekleştirim yazmak yeterlidir.
 */
public interface TakipNoUretici {

    /** Yeni bir takip numarası üretir. */
    String uret();

    /** Verilen metnin bu üreticinin biçimine uygun bir takip numarası olup olmadığını söyler. */
    boolean gecerliMi(String takipNo);
}
