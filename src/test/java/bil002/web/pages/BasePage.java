package bil002.web.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Tüm sayfaların ortak atası.
 * - Açık bekleme (WebDriverWait) yardımcıları burada; Thread.sleep hiç kullanılmaz.
 * - Her sayfada bulunan üst menü (header) eylemleri de burada.
 */
public abstract class BasePage {

    public static final String SITE = "https://automationexercise.com";

    /** Site aşırı yüklendiğinde gösterdiği sayfadaki yazı. */
    private static final String YOGUNLUK_YAZISI = "under heavy load";
    /** Yoğunluk sayfası çıkarsa en fazla bu kadar süre yenileyerek bekleriz. */
    private static final Duration YOGUNLUK_BEKLEME = Duration.ofSeconds(45);

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    // Üst menü (her sayfada aynı)
    private final By girisYapildiYazisi = By.xpath("//a[contains(normalize-space(.),'Logged in as')]");
    private final By cikisLinki = By.cssSelector("a[href='/logout']");
    private final By girisLinki = By.cssSelector("a[href='/login']");

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ---- Açık bekleme yardımcıları ----

    protected WebElement gorunurOlana(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void tikla(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void yaz(By locator, String metin) {
        WebElement alan = gorunurOlana(locator);
        alan.clear();
        alan.sendKeys(metin);
    }

    protected String metniAl(By locator) {
        return gorunurOlana(locator).getText().trim();
    }

    /**
     * Sayfa açıldıktan sonra "hazır" işaretinin görünmesini bekler.
     * Site bazen "This website is under heavy load (queue full)" sayfası döndürüyor
     * (özellikle GitHub Actions sunucularından). Bu sayfa gelirse sayfayı yenileyip
     * tekrar bakar; 3 saniyede bir, en fazla 45 saniye. Thread.sleep yerine
     * WebDriverWait'in kendi yoklama (polling) mekanizması kullanılır.
     */
    protected WebElement yogunlukGecenekadarBekle(By hazirIsareti) {
        try {
            return new WebDriverWait(driver, YOGUNLUK_BEKLEME)
                    .pollingEvery(Duration.ofSeconds(3))
                    .until(d -> {
                        if (d.getPageSource().contains(YOGUNLUK_YAZISI)) {
                            d.navigate().refresh();
                            return null;
                        }
                        List<WebElement> bulunan = d.findElements(hazirIsareti);
                        return !bulunan.isEmpty() && bulunan.get(0).isDisplayed() ? bulunan.get(0) : null;
                    });
        } catch (TimeoutException e) {
            throw new TimeoutException("Sayfa 45 sn içinde hazır olmadı (site yoğun olabilir): " + hazirIsareti, e);
        }
    }

    /** Adresi açar ve sayfa hazır olana kadar (yoğunluk sayfasına karşı yenileyerek) bekler. */
    protected void sayfayiAc(String adres, By hazirIsareti) {
        driver.get(adres);
        yogunlukGecenekadarBekle(hazirIsareti);
    }

    protected List<WebElement> hepsi(By locator) {
        return driver.findElements(locator);
    }

    public String mevcutUrl() {
        return driver.getCurrentUrl();
    }

    // ---- Üst menü eylemleri ----

    public boolean girisYapilmisMi() {
        return !hepsi(girisYapildiYazisi).isEmpty() && hepsi(girisYapildiYazisi).get(0).isDisplayed();
    }

    public String girisYapanKullaniciYazisi() {
        return metniAl(girisYapildiYazisi);
    }

    public void cikisYap() {
        tikla(cikisLinki);
        wait.until(ExpectedConditions.urlContains("/login"));
        yogunlukGecenekadarBekle(girisLinki);
    }

    public boolean girisLinkiGorunuyorMu() {
        return gorunurOlana(girisLinki).isDisplayed();
    }
}