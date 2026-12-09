package bil002.web.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import bil002.web.pages.LoginPage;
import bil002.web.support.DriverManager;
import bil002.web.support.TestKullanicisi;
import io.cucumber.java.tr.Diyelimki;
import io.cucumber.java.tr.Eğerki;
import io.cucumber.java.tr.Ozaman;
import io.cucumber.java.tr.Ve;

/**
 * giris.feature adımları. Burada hiç locator (By...) yok; tüm işi LoginPage yapar.
 */
public class GirisSteps {

    private LoginPage loginPage() {
        return new LoginPage(DriverManager.getDriver());
    }

    @Diyelimki("giriş sayfasındayım")
    public void girisSayfasindayim() {
        loginPage().ac();
    }

    @Diyelimki("test kullanıcısıyla giriş yapmışım")
    public void testKullanicisiylaGirisYapmisim() {
        loginPage().ac().girisYap(TestKullanicisi.EPOSTA, TestKullanicisi.SIFRE);
        assertTrue(loginPage().girisYapanKullaniciYazisi().contains(TestKullanicisi.AD));
    }

    @Eğerki("test kullanıcısının bilgileriyle giriş yaparsam")
    public void testKullanicisininBilgileriyleGirisYaparsam() {
        loginPage().girisYap(TestKullanicisi.EPOSTA, TestKullanicisi.SIFRE);
    }

    @Eğerki("test kullanıcısının e-postası ve {string} şifresiyle giriş yaparsam")
    public void testEpostasiVeSifresiyleGirisYaparsam(String sifre) {
        loginPage().girisYap(TestKullanicisi.EPOSTA, sifre);
    }

    @Eğerki("{string} e-postası ve {string} şifresiyle giriş yaparsam")
    public void epostaVeSifreyleGirisYaparsam(String eposta, String sifre) {
        loginPage().girisYap(eposta, sifre);
    }

    @Eğerki("çıkış yaparsam")
    public void cikisYaparsam() {
        loginPage().cikisYap();
    }

    @Eğerki("{string} adı ve test kullanıcısının e-postasıyla kayıt olmaya çalışırsam")
    public void kayitOlmayaCalisirsam(String ad) {
        loginPage().kayitOl(ad, TestKullanicisi.EPOSTA);
    }

    @Ozaman("üst menüde test kullanıcısının adıyla giriş yapıldığını görmeliyim")
    public void girisYapildiginiGormeliyim() {
        assertEquals("Logged in as " + TestKullanicisi.AD, loginPage().girisYapanKullaniciYazisi());
    }

    @Ozaman("{string} giriş hata mesajını görmeliyim")
    public void girisHataMesajiniGormeliyim(String beklenen) {
        assertEquals(beklenen, loginPage().girisHataMesaji());
    }

    @Ozaman("{string} kayıt hata mesajını görmeliyim")
    public void kayitHataMesajiniGormeliyim(String beklenen) {
        assertEquals(beklenen, loginPage().kayitHataMesaji());
    }

    @Ve("giriş yapılmamış olmalı")
    public void girisYapilmamisOlmali() {
        assertFalse(loginPage().girisYapilmisMi(), "Üst menüde 'Logged in as' görünmemeliydi");
    }

    @Ozaman("giriş sayfasına geri dönmeliyim")
    public void girisSayfasinaDonmeliyim() {
        assertTrue(loginPage().mevcutUrl().endsWith("/login"), "Adres /login olmalıydı");
        assertTrue(loginPage().girisFormuGorunuyorMu());
    }
}
