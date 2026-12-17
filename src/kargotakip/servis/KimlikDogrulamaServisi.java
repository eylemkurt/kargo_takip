package kargotakip.servis;

import kargotakip.model.kisi.KargoGorevlisi;

/** Kargo görevlisi girişini doğrulayan servis sözleşmesi. */
public interface KimlikDogrulamaServisi {

    /**
     * @return doğrulanan görevli
     * @throws kargotakip.istisna.KimlikDogrulamaException bilgiler hatalıysa
     */
    KargoGorevlisi girisYap(String sicilNo, String sifre);
}
