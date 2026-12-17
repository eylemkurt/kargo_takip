package kargotakip.model.kargo;

/**
 * Standart (normal) kargo. Ücret = temel ücret.
 * KALITIM: Kargo'dan türetilmiştir.
 */
public class StandartKargo extends Kargo {

    public StandartKargo(double agirlikKg, double enCm, double boyCm, double yukseklikCm, String icerik) {
        super(agirlikKg, enCm, boyCm, yukseklikCm, icerik);
    }

    @Override
    public String getTurAdi() {
        return "Standart Kargo";
    }

    @Override
    public int tahminiTeslimGunu() {
        return 3;
    }

    @Override
    public double ucretHesapla() {
        return yuvarla(temelUcret());
    }
}
