package kargotakip.depo;

import java.util.List;
import java.util.Optional;

/**
 * Genel amaçlı veri deposu arayüzü (Repository kalıbı).
 * GENERIC yapı sayesinde aynı sözleşme farklı nesne türleri için kullanılabilir.
 *
 * SOYUTLAMA: Servisler verinin bellekte mi, dosyada mı, veritabanında mı
 * tutulduğunu bilmez; yalnızca bu arayüzü kullanır. İleride dosya tabanlı
 * bir depo yazılırsa servis kodunda hiçbir değişiklik gerekmez.
 *
 * @param <T>  saklanan nesne türü
 * @param <K>  anahtar (kimlik) türü
 */
public interface Depo<T, K> {

    void kaydet(T nesne);

    Optional<T> bul(K anahtar);

    List<T> tumunuGetir();

    boolean varMi(K anahtar);
}
