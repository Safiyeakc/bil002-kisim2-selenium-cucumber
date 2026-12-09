package bil002.web.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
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
    }

    public boolean girisLinkiGorunuyorMu() {
        return gorunurOlana(girisLinki).isDisplayed();
    }
}
