package bil002.web.support;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Tarayıcıyı (Chrome) açıp kapatan tek yer.
 * Sürücü (chromedriver) Selenium Manager tarafından kendiliğinden indirilir.
 */
public final class DriverManager {

    private static WebDriver driver;

    private DriverManager() {
    }

    public static void baslat() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1400,1000");
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");

        // Headless (penceresiz) mod: "mvn test -Pheadless" veya "-Dheadless=true" ile açılır
        if (headlessMi()) {
            options.addArguments("--headless=new");
            options.addArguments("--disable-dev-shm-usage");
        }

        // automationexercise.com reklam ve çerez (consent) pencereleri açıyor; bunlar tıklamaları
        // engelleyip testleri kırılgan yapıyor. Reklam sunucularının adreslerini "hiçbir yere"
        // yönlendirerek bu pencerelerin hiç yüklenmemesini sağlıyoruz.
        options.addArguments("--host-resolver-rules="
                + "MAP *.googlesyndication.com 127.0.0.1, "
                + "MAP *.doubleclick.net 127.0.0.1, "
                + "MAP *.googleadservices.com 127.0.0.1, "
                + "MAP *.adtrafficquality.google 127.0.0.1, "
                + "MAP fundingchoicesmessages.google.com 127.0.0.1");

        // Chrome'un "şifre kaydedilsin mi / şifreniz sızdırıldı" pencerelerini kapat
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);

        // Sayfa DOM'u hazır olunca devam et; reklam/görsel yüklenmesini bekleme
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);

        driver = new ChromeDriver(options);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
    }

    public static boolean headlessMi() {
        return Boolean.parseBoolean(System.getProperty("headless", "false"));
    }

    public static WebDriver getDriver() {
        if (driver == null) {
            throw new IllegalStateException("Tarayıcı açılmamış. Hooks.tarayiciyiAc() çalıştı mı?");
        }
        return driver;
    }

    public static void kapat() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
