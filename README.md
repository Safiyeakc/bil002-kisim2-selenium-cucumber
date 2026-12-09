# BIL 002 Dönem Projesi — Kısım 2: Selenium + Cucumber ile Web Otomasyonu

![UI Testleri](https://github.com/Safiyeakc/bil002-kisim2-selenium-cucumber/actions/workflows/ui-tests.yml/badge.svg)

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

### Headless (penceresiz) çalıştırma

```bash
mvn test -Pheadless          # profil ile
mvn test -Dheadless=true     # ya da parametre ile
```
Varsayılan `mvn test` Chrome penceresini görünür açar; headless modda tarayıcı arka planda çalışır
(GitHub Actions bu modu kullanır).

## Raporlar ve ekran görüntüleri

- **Cucumber HTML raporu:** Her çalıştırmadan sonra `target/cucumber.html` oluşur; tarayıcıda açılır.
  Son başarılı çalıştırmanın raporu repoda [`docs/cucumber.html`](docs/cucumber.html) olarak saklanır.
- **Hata ekran görüntüsü:** Bir senaryo kırmızı olursa `@After` kancası o anki ekranın görüntüsünü
  `target/screenshots/` altına PNG olarak kaydeder ve HTML rapora da ekler.

## Sürekli entegrasyon (GitHub Actions)

`.github/workflows/ui-tests.yml` her `main` push'unda ve pull request'te testleri Ubuntu üzerinde
headless Chrome ile çalıştırır. Sonuç Actions sekmesinde görünür; Cucumber raporu (ve varsa hata
ekran görüntüleri) çalıştırmanın **Artifacts** bölümünden indirilebilir. Actions sekmesindeki
**Run workflow** düğmesiyle elle de başlatılabilir.

## Proje yapısı

```
├── pom.xml
├── README.md
├── .github/workflows/ui-tests.yml   ← GitHub Actions (headless Chrome)
├── docs/cucumber.html               ← örnek Cucumber HTML raporu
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
    │   │   ├── DriverManager.java      (Chrome ayarları, headless)
    │   │   ├── Hooks.java              (tarayıcı aç/kapat, hata ekran görüntüsü)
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