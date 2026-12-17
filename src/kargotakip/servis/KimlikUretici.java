package kargotakip.servis;

import java.util.HashMap;
import java.util.Map;

/**
 * Kişiler için sıralı, önekli kimlik üretir (ör. G0001, A0001, P0001).
 * Tek sorumluluğu: her önek için ayrı bir sayaç tutmak.
 */
public class KimlikUretici {

    private final Map<String, Integer> sayaclar = new HashMap<>();

    /** Verilen önek için sıradaki kimliği üretir. */
    public String sonraki(String onEk) {
        int yeni = sayaclar.getOrDefault(onEk, 0) + 1;
        sayaclar.put(onEk, yeni);
        return String.format("%s%04d", onEk, yeni);
    }
}
