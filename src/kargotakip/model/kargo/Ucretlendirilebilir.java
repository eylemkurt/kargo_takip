package kargotakip.model.kargo;

/**
 * Ücreti hesaplanabilen nesneler için arayüz.
 * SOYUTLAMA: "Ücret nasıl hesaplanır?" sorusunun cevabı, bu arayüzü
 * uygulayan her sınıfa bırakılmıştır. Arayüzü kullanan kod hangi
 * kargo türüyle çalıştığını bilmek zorunda değildir.
 */
public interface Ucretlendirilebilir {

    /** @return TL cinsinden gönderim ücreti */
    double ucretHesapla();
}
