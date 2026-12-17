package kargotakip.model.kargo;

/**
 * Ertesi gün teslim edilen hızlı kargo.
 * ÇOK BİÇİMLİLİK: Ücreti temel ücretin 1.5 katı + sabit hızlı teslimat bedelidir.
 */
public class HizliKargo extends Kargo {

    private static final double HIZ_KATSAYISI = 1.5;
    private static final double HIZLI_TESLIMAT_BEDELI = 25.0;

    public HizliKargo(double agirlikKg, double enCm, double boyCm, double yukseklikCm, String icerik) {
        super(agirlikKg, enCm, boyCm, yukseklikCm, icerik);
    }

    @Override
    public String getTurAdi() {
        return "Hızlı Kargo";
    }

    @Override
    public int tahminiTeslimGunu() {
        return 1;
    }

    @Override
    public double ucretHesapla() {
        return yuvarla(temelUcret() * HIZ_KATSAYISI + HIZLI_TESLIMAT_BEDELI);
    }
}
