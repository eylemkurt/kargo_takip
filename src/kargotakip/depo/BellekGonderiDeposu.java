package kargotakip.depo;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import kargotakip.model.gonderi.Gonderi;

/**
 * GonderiDeposu arayüzünün bellek (RAM) üzerinde çalışan gerçekleştirimi.
 * LinkedHashMap kullanıldığı için gönderiler eklenme sırasıyla listelenir
 * ve takip numarasıyla arama O(1) sürede yapılır.
 */
public class BellekGonderiDeposu implements GonderiDeposu {

    private final Map<String, Gonderi> gonderiler = new LinkedHashMap<>();

    @Override
    public void kaydet(Gonderi gonderi) {
        gonderiler.put(gonderi.getTakipNo(), gonderi);
    }

    @Override
    public Optional<Gonderi> bul(String takipNo) {
        return Optional.ofNullable(gonderiler.get(takipNo));
    }

    @Override
    public List<Gonderi> tumunuGetir() {
        return new ArrayList<>(gonderiler.values());   // Kopya döndürülür (kapsülleme)
    }

    @Override
    public boolean varMi(String takipNo) {
        return gonderiler.containsKey(takipNo);
    }

    @Override
    public List<Gonderi> kisiyeGoreBul(String kisiId) {
        List<Gonderi> sonuc = new ArrayList<>();
        for (Gonderi g : gonderiler.values()) {
            if (g.getGonderici().getId().equals(kisiId) || g.getAlici().getId().equals(kisiId)) {
                sonuc.add(g);
            }
        }
        return sonuc;
    }
}
