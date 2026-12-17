package kargotakip.arayuz;

import kargotakip.model.kisi.Kisi;

/** Görevli görünümü: kişilerin tam bilgisi (kimlik, telefon, açık adres) gösterilir. */
public class GorevliGonderiGorunumu extends GonderiGorunumu {

    @Override
    protected String kisiBilgisi(Kisi kisi) {
        return kisi.toString();          // toString() de alt sınıflarda ezilmiştir (çok biçimlilik)
    }
}
