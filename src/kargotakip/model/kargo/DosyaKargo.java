package kargotakip.model.kargo;

import kargotakip.istisna.GecersizVeriException;

/**
 * Evrak / doküman gönderimi.
 * ÇOK BİÇİMLİLİK: Diğer türlerden farklı olarak ağırlıktan bağımsız sabit ücretlidir.
 * Sabit ölçüleri olduğu için kurucusu yalnızca ağırlık ve içerik alır.
 */
public class DosyaKargo extends Kargo {

    private static final double SABIT_UCRET = 55.0;
    private static final double AZAMI_AGIRLIK = 1.0;

    public DosyaKargo(double agirlikKg, String icerik) {
        // Dosya zarfı için standart ölçüler kullanılır (A4 zarf).
        super(agirlikKontrol(agirlikKg), 35, 25, 2, icerik);
    }

    /** Dosya gönderimi en fazla 1 kg olabilir; kurucu super() çağrısından önce kontrol edilir. */
    private static double agirlikKontrol(double agirlikKg) {
        if (agirlikKg > AZAMI_AGIRLIK) {
            throw new GecersizVeriException("Dosya gönderimi en fazla " + AZAMI_AGIRLIK + " kg olabilir.");
        }
        return agirlikKg;
    }

    @Override
    public String getTurAdi() {
        return "Dosya / Evrak";
    }

    @Override
    public int tahminiTeslimGunu() {
        return 2;
    }

    @Override
    public double ucretHesapla() {
        return SABIT_UCRET;
    }
}
