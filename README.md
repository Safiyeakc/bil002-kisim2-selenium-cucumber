# BIL 002 Dönem Projesi — Kısım 2: Selenium + Cucumber ile Web Otomasyonu

Bu repo, **https://automationexercise.com** e-ticaret deneme sitesinin web arayüzünü gerçek bir
tarayıcı (Chrome) üzerinden uçtan uca test eder. Senaryolar Türkçe Gherkin ile yazılmıştır,
tarayıcı Selenium WebDriver ile sürülür ve kod Page Object Model (POM) ile düzenlenmiştir.

## Seçilen site ve neden

- **Site:** https://automationexercise.com
- **Neden:** Otomasyon pratiği için hazırlanmış, ücretsiz ve herkese açık bir site. Giriş/kayıt,
  ürün listeleme, arama, ürün detayı ve sepet gibi birbirinden farklı sayfaları olduğu için gerçekçi
  bir alışveriş akışı test edilebiliyor. CAPTCHA, SMS doğrulaması ya da gerçek ödeme gerektirmiyor.
- **Hesap:** Gerçek bir kişisel hesap kullanılmaz. Testler başlarken sitenin kendi API'siyle
  (`/api/createAccount`) sahte bir test hesabı açılır (`bil002.ui.<zaman>@example.com`), testler
  bitince (`/api/deleteAccount`) silinir.

## Test edilen akışlar

| Sayfa / işlev | Feature dosyası | Ne test ediliyor |
|---|---|---|
| Giriş / kayıt sayfası (`/login`) | `giris.feature` | Başarılı giriş, yanlış şifre, sistemde olmayan kullanıcı (Scenario Outline), çıkış, kayıtlı e-postayla yeniden kayıt |
| Ürünler sayfası (`/products`) ve ürün detayı (`/product_details/{id}`) | `urun_arama.feature` | Ürün arama (Scenario Outline), sonuçsuz arama, ürün adı/fiyatı |
| Sepet (`/view_cart`) | `sepet.feature` | Seçilen adette sepete ekleme ve tutar hesabı (Scenario Outline), sepetten silme |

Toplam: 3 feature, 10 senaryo (3'ü Scenario Outline), Examples satırlarıyla birlikte 16 çalıştırma.

## Gereksinimler

- Java 17 (veya üstü)
- Maven 3.8+
- Google Chrome (güncel). Chrome sürücüsü **Selenium Manager** tarafından kendiliğinden indirilir.

## Çalıştırma

```bash
mvn test
```

Testler bir Chrome penceresi açıp senaryoları sırayla çalıştırır. Sonuç konsolda senaryo senaryo
listelenir ve en sonda `Tests run: 16, Failures: 0` gibi bir özet görünür.

## Proje yapısı

```
├── pom.xml
├── README.md
└── src/test/
    ├── java/bil002/web/
    │   ├── pages/          ← Page Object sınıfları
    │   │   ├── BasePage.java           (ortak bekleme yardımcıları + üst menü)
    │   │   ├── LoginPage.java          (giriş ve kayıt formları)
    │   │   ├── ProductsPage.java       (ürün listesi + arama)
    │   │   ├── ProductDetailPage.java  (ürün detayı + sepete ekleme)
    │   │   ├── CartPage.java           (sepet tablosu)
    │   │   └── Fiyat.java              ("Rs. 500" → 500 dönüşümü)
    │   ├── stepdefs/       ← Gherkin adım tanımları (locator içermez)
    │   │   ├── GirisSteps.java
    │   │   ├── UrunSteps.java
    │   │   └── SepetSteps.java
    │   ├── support/        ← Tarayıcı, kancalar (hooks), test hesabı
    │   │   ├── DriverManager.java
    │   │   ├── Hooks.java
    │   │   └── TestKullanicisi.java
    │   └── runner/
    │       └── CucumberTestRunner.java
    └── resources/features/
        ├── giris.feature
        ├── urun_arama.feature
        └── sepet.feature
```

## Tasarım notları

- **POM:** Her sayfanın locator'ları ve eylemleri kendi sınıfında. Adım tanımları yalnızca page
  metotlarını çağırır, içlerinde `driver.findElement` / `By` yoktur.
- **Bekleme:** Tüm beklemeler `WebDriverWait` + `ExpectedConditions` ile yapılır (10 sn üst sınır).
  `Thread.sleep` kullanılmaz.
- **Reklamlar:** Site Google reklamları ve çerez penceresi gösteriyor; bunlar tıklamaları engelleyebildiği
  için Chrome'da reklam sunucularının adresleri `--host-resolver-rules` ile engellenir.
- **Saygılı otomasyon:** Her senaryo birkaç sayfa açar; döngüyle istek atılmaz, yük bindirilmez.
