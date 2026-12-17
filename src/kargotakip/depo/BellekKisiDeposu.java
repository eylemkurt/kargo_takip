package kargotakip.depo;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import kargotakip.model.kisi.Kisi;
import kargotakip.model.kisi.Rol;

/**
 * KisiDeposu arayüzünün bellek üzerinde çalışan gerçekleştirimi.
 * Gönderici, alıcı ve görevliler Kisi tipinde ortak bir haritada tutulur
 * (ÇOK BİÇİMLİLİK: farklı alt tipler tek bir üst tip referansıyla saklanır).
 */
public class BellekKisiDeposu implements KisiDeposu {

    private final Map<String, Kisi> kisiler = new LinkedHashMap<>();

    @Override
    public void kaydet(Kisi kisi) {
        kisiler.put(kisi.getId(), kisi);
    }

    @Override
    public Optional<Kisi> bul(String id) {
        return Optional.ofNullable(kisiler.get(id));
    }

    @Override
    public List<Kisi> tumunuGetir() {
        return new ArrayList<>(kisiler.values());
    }

    @Override
    public boolean varMi(String id) {
        return kisiler.containsKey(id);
    }

    @Override
    public List<Kisi> roleGoreBul(Rol rol) {
        List<Kisi> sonuc = new ArrayList<>();
        for (Kisi k : kisiler.values()) {
            if (k.getRol() == rol) {      // getRol() çok biçimli çağrı
                sonuc.add(k);
            }
        }
        return sonuc;
    }

    @Override
    public List<Kisi> telefonaGoreBul(String telefon) {
        List<Kisi> sonuc = new ArrayList<>();
        for (Kisi k : kisiler.values()) {
            if (k.getTelefon().equals(telefon)) {
                sonuc.add(k);
            }
        }
        return sonuc;
    }
}
