package kargotakip.model.durum;

import java.util.List;

/**
 * Bir kargonun bulunabileceği durumların soyut atası (State tasarım kalıbı).
 *
 * Kargo durumları basit bir String/enum yerine NESNELER ile modellenmiştir.
 * Böylece her durum, kendisinden hangi durumlara geçilebileceğini KENDİSİ bilir.
 *
 * SOYUTLAMA     : getAd(), getAciklama() ve izinVerilenGecisler() soyuttur.
 * ÇOK BİÇİMLİLİK: gecisYapilabilirMi() her durum nesnesinde farklı sonuç verir;
 *                 çağıran kod (Gonderi) durumun gerçek tipini bilmez.
 * KALITIM       : Tüm somut durumlar bu sınıftan; son durumlar ise SonDurum'dan türer.
 *
 * Durum nesneleri içlerinde değişken veri tutmadığı için her durumdan tek bir
 * örnek yeterlidir; bu örnekler DurumKatalogu sınıfında tutulur.
 */
public abstract class KargoDurumu {

    /** Durumun ekranda görünen kısa adı (ör. "Dağıtıma Çıktı"). */
    public abstract String getAd();

    /** Müşteriye gösterilecek açıklama cümlesi. */
    public abstract String getAciklama();

    /** Bu durumdan geçilebilecek durumların sınıfları. */
    protected abstract List<Class<? extends KargoDurumu>> izinVerilenGecisler();

    /**
     * Bu durumdan verilen hedef duruma geçişin kurallara uygun olup olmadığını söyler.
     * @param hedef geçilmek istenen durum
     */
    public boolean gecisYapilabilirMi(KargoDurumu hedef) {
        return hedef != null && izinVerilenGecisler().contains(hedef.getClass());
    }

    /** Kargo süreci bu durumda sona eriyorsa true. Varsayılan: false. */
    public boolean isSonDurum() {
        return false;
    }

    /** Aynı sınıftan iki durum nesnesi eşit kabul edilir. */
    @Override
    public boolean equals(Object o) {
        return o != null && o.getClass() == getClass();
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return getAd();
    }
}
