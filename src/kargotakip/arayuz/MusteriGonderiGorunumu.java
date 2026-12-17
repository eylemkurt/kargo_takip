package kargotakip.arayuz;

import kargotakip.model.kisi.Kisi;

/** Müşteri görünümü: kişisel veriler maskelenerek gösterilir (KVKK). */
public class MusteriGonderiGorunumu extends GonderiGorunumu {

    @Override
    protected String kisiBilgisi(Kisi kisi) {
        return kisi.maskeliBilgi() + " - Tel: " + kisi.maskeliTelefon();
    }
}
