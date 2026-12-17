package kargotakip.depo;

import java.util.List;

import kargotakip.model.gonderi.Gonderi;

/** Gönderilere özel depo işlemleri. Anahtar: takip numarası. */
public interface GonderiDeposu extends Depo<Gonderi, String> {

    /** Verilen kişinin (gönderici veya alıcı) dahil olduğu gönderiler. */
    List<Gonderi> kisiyeGoreBul(String kisiId);
}
