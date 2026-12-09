package bil002.web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Sepet sayfası (https://automationexercise.com/view_cart):
 * sepetteki ürün satırları, adet, toplam fiyat ve silme (X) butonu.
 */
public class CartPage extends BasePage {

    private final By urunSatirlari = By.cssSelector("#cart_info_table tbody tr");
    private final By urunAdi = By.cssSelector("#cart_info_table td.cart_description h4 a");
    private final By adet = By.cssSelector("#cart_info_table td.cart_quantity button");
    private final By satirToplami = By.cssSelector("#cart_info_table td.cart_total p.cart_total_price");
    private final By silButonu = By.cssSelector("#cart_info_table a.cart_quantity_delete");
    private final By bosSepetMesaji = By.id("empty_cart");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public CartPage acikOlanaKadarBekle() {
        wait.until(ExpectedConditions.urlContains("/view_cart"));
        yogunlukGecenekadarBekle(urunAdi);
        return this;
    }

    public int satirSayisi() {
        return hepsi(urunSatirlari).size();
    }

    public String ilkUrunAdi() {
        return metniAl(urunAdi);
    }

    public int ilkUrunAdedi() {
        return Integer.parseInt(metniAl(adet));
    }

    public int ilkSatirToplami() {
        return Fiyat.sayiyaCevir(metniAl(satirToplami));
    }

    public void ilkUrunuSil() {
        tikla(silButonu);
        // Satır sayfa yenilenmeden (AJAX) kaldırılır; kaybolmasını bekliyoruz
        wait.until(ExpectedConditions.invisibilityOfElementLocated(urunAdi));
        // Silmenin sunucuda da kalıcı olduğunu görmek için sayfayı yeniliyoruz
        driver.navigate().refresh();
        yogunlukGecenekadarBekle(bosSepetMesaji);
    }

    public String bosSepetMesaji() {
        return metniAl(bosSepetMesaji);
    }
}