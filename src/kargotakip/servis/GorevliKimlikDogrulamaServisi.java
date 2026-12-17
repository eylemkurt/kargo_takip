package kargotakip.servis;

import kargotakip.depo.KisiDeposu;
import kargotakip.istisna.KimlikDogrulamaException;
import kargotakip.model.kisi.KargoGorevlisi;
import kargotakip.model.kisi.Kisi;
import kargotakip.model.kisi.Rol;

/**
 * Görevlileri kişi deposunda arayarak sicil no + şifre doğrulaması yapar.
 * Depoya somut sınıf üzerinden değil, KisiDeposu ARAYÜZÜ üzerinden bağımlıdır.
 */
public class GorevliKimlikDogrulamaServisi implements KimlikDogrulamaServisi {

    private final KisiDeposu kisiDeposu;

    /** Bağımlılık dışarıdan kurucu ile verilir (Dependency Injection). */
    public GorevliKimlikDogrulamaServisi(KisiDeposu kisiDeposu) {
        this.kisiDeposu = kisiDeposu;
    }

    @Override
    public KargoGorevlisi girisYap(String sicilNo, String sifre) {
        for (Kisi kisi : kisiDeposu.roleGoreBul(Rol.KARGO_GOREVLISI)) {
            KargoGorevlisi gorevli = (KargoGorevlisi) kisi;   // Rol kontrolünden sonra güvenli tür dönüşümü
            if (gorevli.getSicilNo().equals(sicilNo) && gorevli.sifreDogrula(sifre)) {
                return gorevli;
            }
        }
        // Güvenlik gereği hangi bilginin hatalı olduğu söylenmez.
        throw new KimlikDogrulamaException();
    }
}
