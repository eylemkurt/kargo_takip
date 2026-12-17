package kargotakip.depo;

import java.util.List;

import kargotakip.model.kisi.Kisi;
import kargotakip.model.kisi.Rol;

/** Kişilere (gönderici, alıcı, görevli) özel depo işlemleri. Anahtar: kişi kimliği. */
public interface KisiDeposu extends Depo<Kisi, String> {

    /** Belirli bir roldeki tüm kişiler. */
    List<Kisi> roleGoreBul(Rol rol);

    /** Telefon numarasına göre arama (aynı müşterinin tekrar kaydını önlemek için). */
    List<Kisi> telefonaGoreBul(String telefon);
}
