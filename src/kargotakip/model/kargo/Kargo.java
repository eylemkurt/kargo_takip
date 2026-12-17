package kargotakip.model.kargo;

import kargotakip.servis.Dogrulayici;

/**
 * Gönderilen paketin fiziksel bilgilerini tutan soyut sınıf.
 *
 * SOYUTLAMA     : Kargo abstract'tır; ücret hesabı, tür adı ve teslim süresi
 *                 her kargo türünde farklı olduğu için soyut bırakılmıştır.
 * KAPSÜLLEME    : Ölçüler private'tır, kurucuda doğrulanır ve değiştirilemez.
 * ÇOK BİÇİMLİLİK: Kargo referansı üzerinden çağrılan ucretHesapla(),
 *                 nesnenin gerçek türüne göre farklı sonuç üretir.
 */
public abstract class Kargo implements Ucretlendirilebilir {

    /** Desi hesabında kullanılan sabit (en x boy x yükseklik / 3000). */
    private static final double DESI_BOLENI = 3000.0;
    /** Tüm kargolar için sabit taban ücret (TL). */
    protected static final double TABAN_UCRET = 40.0;
    /** Kilogram / desi başına ücret (TL). */
    protected static final double KG_BASINA_UCRET = 12.5;

    private final double agirlikKg;
    private final double enCm;
    private final double boyCm;
    private final double yukseklikCm;
    private final String icerik;

    protected Kargo(double agirlikKg, double enCm, double boyCm, double yukseklikCm, String icerik) {
        this.agirlikKg = Dogrulayici.pozitifOlmali(agirlikKg, "Ağırlık");
        this.enCm = Dogrulayici.pozitifOlmali(enCm, "En");
        this.boyCm = Dogrulayici.pozitifOlmali(boyCm, "Boy");
        this.yukseklikCm = Dogrulayici.pozitifOlmali(yukseklikCm, "Yükseklik");
        this.icerik = Dogrulayici.bosOlamaz(icerik, "İçerik");
    }

    // ---------------------- Soyut metotlar ----------------------

    /** Kargo türünün ekranda görünen adı. */
    public abstract String getTurAdi();

    /** Tahmini teslimat süresi (iş günü). */
    public abstract int tahminiTeslimGunu();

    // ---------------------- Ortak hesaplamalar ----------------------

    /** Hacimsel ağırlık (desi) hesabı. */
    public double getDesi() {
        return (enCm * boyCm * yukseklikCm) / DESI_BOLENI;
    }

    /**
     * Ücretlendirmede ağırlık ile desiden büyük olanı esas alınır
     * (kargo firmalarındaki gerçek uygulama).
     */
    public double getUcretlendirilecekAgirlik() {
        return Math.max(agirlikKg, getDesi());
    }

    /** Alt sınıfların kendi ücretlerini hesaplarken kullandığı temel ücret. */
    protected double temelUcret() {
        return TABAN_UCRET + getUcretlendirilecekAgirlik() * KG_BASINA_UCRET;
    }

    /** Ücreti iki basamağa yuvarlar. */
    protected static double yuvarla(double deger) {
        return Math.round(deger * 100.0) / 100.0;
    }

    // ---------------------- Getter'lar ----------------------

    public double getAgirlikKg() {
        return agirlikKg;
    }

    public String getIcerik() {
        return icerik;
    }

    public String getOlculer() {
        return String.format("%.0fx%.0fx%.0f cm", enCm, boyCm, yukseklikCm);
    }

    /** Alt sınıfların ek bilgi eklemesi için kancalı (hook) metot. Varsayılan: boş. */
    protected String ekBilgi() {
        return "";
    }

    @Override
    public String toString() {
        return String.format("%s | %s | %.2f kg | %s | Desi: %.2f | Ücret: %.2f TL | Tahmini teslim: %d iş günü%s",
                getTurAdi(), icerik, agirlikKg, getOlculer(), getDesi(),
                ucretHesapla(), tahminiTeslimGunu(), ekBilgi());
    }
}
