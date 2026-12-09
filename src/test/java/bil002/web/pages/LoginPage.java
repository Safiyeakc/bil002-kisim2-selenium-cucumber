package bil002.web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * "Signup / Login" sayfası (https://automationexercise.com/login).
 * Bu sayfada iki form var: soldaki giriş (login) formu ve sağdaki yeni kayıt (signup) formu.
 */
public class LoginPage extends BasePage {

    // Giriş formu
    private final By girisEposta = By.cssSelector("input[data-qa='login-email']");
    private final By girisSifre = By.cssSelector("input[data-qa='login-password']");
    private final By girisButonu = By.cssSelector("button[data-qa='login-button']");
    private final By girisHataMesaji = By.xpath("//form[@action='/login']//p");

    // Kayıt formu
    private final By kayitAd = By.cssSelector("input[data-qa='signup-name']");
    private final By kayitEposta = By.cssSelector("input[data-qa='signup-email']");
    private final By kayitButonu = By.cssSelector("button[data-qa='signup-button']");
    private final By kayitHataMesaji = By.xpath("//form[@action='/signup']//p");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage ac() {
        driver.get(SITE + "/login");
        gorunurOlana(girisButonu);
        return this;
    }

    public void girisYap(String eposta, String sifre) {
        yaz(girisEposta, eposta);
        yaz(girisSifre, sifre);
        tikla(girisButonu);
    }

    public String girisHataMesaji() {
        return metniAl(girisHataMesaji);
    }

    public void kayitOl(String ad, String eposta) {
        yaz(kayitAd, ad);
        yaz(kayitEposta, eposta);
        tikla(kayitButonu);
    }

    public String kayitHataMesaji() {
        return metniAl(kayitHataMesaji);
    }

    public boolean girisFormuGorunuyorMu() {
        return gorunurOlana(girisButonu).isDisplayed();
    }
}
