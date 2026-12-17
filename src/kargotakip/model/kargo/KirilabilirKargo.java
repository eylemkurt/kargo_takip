package kargotakip.model.kargo;

import kargotakip.servis.Dogrulayici;

/**
 * Cam, elektronik vb. kırılabilir eşya kargosu.
 * Beyan edilen değer üzerinden sigorta bedeli ve özel ambalaj ücreti eklenir.
 */
public class KirilabilirKargo extends Kargo {

    private static final double SIGORTA_ORANI = 0.02;   // Beyan değerinin %2'si
    private static final double AMBALAJ_UCRETI = 30.0;

    private final double beyanDegeri;

    public KirilabilirKargo(double agirlikKg, double enCm, double boyCm, double yukseklikCm,
                            String icerik, double beyanDegeri) {
        super(agirlikKg, enCm, boyCm, yukseklikCm, icerik);
        this.beyanDegeri = Dogrulayici.pozitifOlmali(beyanDegeri, "Beyan değeri");
    }

    public double getBeyanDegeri() {
        return beyanDegeri;
    }

    @Override
    public String getTurAdi() {
        return "Kırılabilir Eşya Kargosu";
    }

    @Override
    public int tahminiTeslimGunu() {
        return 4;
    }

    @Override
    public double ucretHesapla() {
        return yuvarla(temelUcret() + beyanDegeri * SIGORTA_ORANI + AMBALAJ_UCRETI);
    }

    /** Kancalı metodu ezerek beyan değerini çıktıya ekler. */
    @Override
    protected String ekBilgi() {
        return String.format(" | Beyan değeri: %.2f TL (sigortalı)", beyanDegeri);
    }
}
