# Java ile Kargo Takip ve Yönetim Sistemi

Nesneye Yönelik Programlama Laboratuvarı dönem projesi. Konsol tabanlıdır, yalnızca Java standart kütüphanesi kullanılmıştır (framework yok). Java 8 ve üzeri sürümlerle derlenir.

## Çalıştırma

Gereksinim: JDK 8 veya üzeri.

```bash
git clone https://github.com/KULLANICI_ADI/kargo-takip.git
cd kargo-takip
```

**Kısayol:** Linux/macOS'ta `./calistir.sh`, Windows'ta `calistir.bat` dosyasını çalıştırın. Bu betikler projeyi derleyip başlatır.

**Elle derleme:**
```bash
javac -encoding UTF-8 -d out -sourcepath src src/kargotakip/Uygulama.java
java -Dfile.encoding=UTF-8 -cp out kargotakip.Uygulama
```

Windows'ta Türkçe karakterler bozuk görünürse önce `chcp 65001` çalıştırın. IntelliJ IDEA / Eclipse'te projeyi açıp `src` klasörünü kaynak klasör olarak işaretlemeniz ve `kargotakip.Uygulama` sınıfını çalıştırmanız yeterlidir.

Program açılışta örnek veri yükler:
- Görevli girişi: sicil **1001** / şifre **1234** (Kadıköy), sicil **1002** / şifre **1234** (Çankaya)
- 3 örnek takip numarası ekrana yazdırılır (her çalıştırmada farklıdır).

## Paket yapısı

| Paket | Sorumluluk |
|---|---|
| `model.kisi` | Kisi (soyut) → Musteri (soyut) → Gonderici, Alici; Kisi → KargoGorevlisi; Adres, Rol |
| `model.kargo` | Ucretlendirilebilir (arayüz), Kargo (soyut) → Standart, Hızlı, Kırılabilir, Dosya |
| `model.durum` | KargoDurumu (soyut) ve 9 durum sınıfı, SonDurum, DurumKatalogu (State kalıbı) |
| `model.hareket` | HareketKaydi (değişmez log kaydı), HareketGecmisi |
| `model.gonderi` | GonderiBilgisi (salt okunur arayüz), Gonderi |
| `depo` | Depo<T,K> (generic arayüz), GonderiDeposu, KisiDeposu ve bellek gerçekleştirimleri |
| `servis` | KargoSorguServisi, KargoYonetimServisi, KargoServisi, takip no üretimi, kimlik doğrulama, Dogrulayici |
| `istisna` | KargoException (soyut) ve özel hata sınıfları |
| `arayuz` | Menu (soyut, şablon metot), AnaMenu, GorevliMenusu, MusteriMenusu, KonsolGirdi, GonderiGorunumu |
| `kargotakip` | `Uygulama` – main, nesnelerin oluşturulup birbirine bağlandığı tek yer |

## Klasör yapısı

```
kargo-takip/
├── src/kargotakip/      Java kaynak kodları (paketler yukarıdaki tabloda)
├── uml/                 UML sınıf diyagramı (.puml, .png, .svg)
├── calistir.sh          Linux/macOS derle-çalıştır betiği
├── calistir.bat         Windows derle-çalıştır betiği
└── README.md
```

## UML sınıf diyagramı

[![UML sınıf diyagramı](uml/sinif-diyagrami.png)](uml/sinif-diyagrami.svg)

Büyütmek için görsele tıklayın (`.svg`). Kaynak dosya: [`uml/sinif-diyagrami.puml`](uml/sinif-diyagrami.puml) (PlantUML).

## İsterlerin karşılanması

| İster | Nerede |
|---|---|
| Gönderici ve alıcı ekleme | `KargoYonetimServisi.gondericiEkle / aliciEkle`, görevli menüsü 1-2 |
| Benzersiz takip no ile gönderi oluşturma | `KargoServisi.gonderiOlustur` + `KontrolHaneliTakipNoUretici` (KT + tarih + rastgele + Luhn kontrol hanesi, depoda varsa yeniden üretilir) |
| Takip no ile bilgi ve durum sorgulama | `KargoSorguServisi.sorgula` |
| Görevlinin durum güncellemesi | `KargoYonetimServisi.durumGuncelle` → `Gonderi.durumGuncelle` |
| Hareketlerin loglanması ve görüntülenmesi | Her durum değişikliği `HareketGecmisi`'ne `HareketKaydi` olarak eklenir; `hareketGecmisi(takipNo)` |
| Roller | Görevli sicil/şifre ile girer ve tam yetkilidir. Gönderici/alıcı yalnızca takip numarasıyla, salt okunur arayüz üzerinden sorgu yapar; kişisel bilgiler maskelenir. |

## OOP prensipleri (sunumda anlatmak için)

**Kapsülleme**
- Tüm alanlar `private`; değişmesi gerekmeyenler `final` (Adres, HareketKaydi tamamen değişmez).
- Setter'lar doğrulama yapar (`Kisi.setTelefon`, `Musteri.setAdres`).
- Görevli şifresi hiç saklanmaz, yalnızca özeti tutulur; dışarıya getter yoktur, sadece `sifreDogrula()` vardır.
- `Gonderi.mevcutDurum` yalnızca `durumGuncelle()` ile değişir ve bu metot her seferinde log yazar. Böylece durum ile log hiçbir zaman tutarsız olamaz.
- `HareketGecmisi.getKayitlar()` değiştirilemez liste döndürür, depolar listelerin kopyasını verir.

**Kalıtım**
- `Kisi → Musteri → Gonderici / Alici` (çok seviyeli) ve `Kisi → KargoGorevlisi`
- `Kargo → StandartKargo / HizliKargo / KirilabilirKargo / DosyaKargo`
- `KargoDurumu → 7 ara durum` ve `KargoDurumu → SonDurum → TeslimEdildi / IadeEdildi`
- `Menu → AnaMenu / GorevliMenusu / MusteriMenusu`, `KargoException → 5 özel istisna`
- Arayüz kalıtımı: `KargoYonetimServisi extends KargoSorguServisi`, `GonderiDeposu extends Depo<Gonderi,String>`

**Çok biçimlilik**
- `kargo.ucretHesapla()` ve `tahminiTeslimGunu()`: aynı çağrı, kargo türüne göre farklı sonuç verir (dosya sabit ücretli, hızlı 1.5 kat, kırılabilir sigortalı).
- `mevcutDurum.gecisYapilabilirMi(hedef)`: geçiş kuralını her durum nesnesi kendisi belirler.
- `kisi.getRol()` ve `maskeliBilgi()` her alt sınıfta ezilmiştir (`super` ile üst sınıf davranışı yeniden kullanılır).
- `Menu altMenu = ...; altMenu.calistir();` ile hangi menünün çalışacağı çalışma zamanında belli olur.
- `GonderiGorunumu`: görevli tam bilgiyi, müşteri maskeli bilgiyi görür.
- Aynı `KargoServisi` nesnesi görevli menüsüne `KargoYonetimServisi`, müşteri menüsüne `KargoSorguServisi` tipiyle verilir.

**Soyutlama**
- Soyut sınıflar: `Kisi`, `Musteri`, `Kargo`, `KargoDurumu`, `SonDurum`, `Menu`, `GonderiGorunumu`, `KargoException`
- Arayüzler: `Ucretlendirilebilir`, `GonderiBilgisi`, `Depo`, `GonderiDeposu`, `KisiDeposu`, `KargoSorguServisi`, `KargoYonetimServisi`, `TakipNoUretici`, `KimlikDogrulamaServisi`

## Tasarım kararları

- **Durumlar nesne olarak (State kalıbı):** Durumlar String/enum yerine sınıflarla modellendi. Geçersiz bir geçiş (ör. "Teslim Edildi"den "Yolda"ya) `GecersizDurumGecisiException` fırlatır. Görevli menüsü sadece geçerli sonraki durumları listeler. Süreç: Kabul Edildi → Transfer Merkezinde → Yolda (↔ Transfer Merkezinde) → Dağıtım Şubesinde → Dağıtıma Çıktı → Teslim Edildi, ya da Teslim Edilemedi → (tekrar Dağıtıma Çıktı) veya İade Sürecinde → İade Edildi.
- **Hareketler nesne olarak:** Her hareket; zaman, durum, konum, açıklama ve işlemi yapan görevli bilgisini içeren değişmez bir `HareketKaydi` nesnesidir.
- **Yetki derleme zamanında:** Müşteri menüsü yalnızca `KargoSorguServisi` arayüzünü tanır ve sorgu sonucu `GonderiBilgisi` (salt okunur) olarak döner. Durum değiştirme metodu müşterinin eriştiği hiçbir tipte bulunmaz.
- **Gevşek bağlılık:** Servisler depolara ve takip no üreticisine arayüz üzerinden bağımlıdır, bağımlılıklar kurucu ile verilir (Dependency Injection). Somut sınıfların adı sadece `Uygulama` içinde geçer. İleride dosyaya kaydeden bir depo yazmak için tek bir sınıf eklemek yeterlidir.
- **Tek sorumluluk:** Girdi okuma (`KonsolGirdi`), doğrulama (`Dogrulayici`), ekrana yazdırma (`GonderiGorunumu`), iş kuralları (`KargoServisi`) ve veri saklama (depolar) ayrı sınıflardadır.
- **Kullanılan tasarım kalıpları:** State, Template Method (`Menu.calistir`), Repository, Dependency Injection.
- **Ücret:** Ağırlık ile desiden (en×boy×yükseklik/3000) büyük olanı esas alınır. Tahmini teslim tarihi hafta sonlarını atlar.
