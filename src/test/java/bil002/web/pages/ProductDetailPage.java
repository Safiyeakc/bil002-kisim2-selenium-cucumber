package bil002.web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Ürün detay sayfası (https://automationexercise.com/product_details/{id}):
 * ürün adı, fiyatı, adet kutusu ve "Add to cart" butonu.
 */
public class ProductDetailPage extends BasePage {

    private final By urunAdi = By.cssSelector(".product-information h2");
    private final By fiyat = By.cssSelector(".product-information span span");
    private final By adetKutusu = By.id("quantity");
    private final By sepeteEkleButonu = By.cssSelector("button.cart");
    // Sepete ekleyince açılan "Added!" penceresi ve içindeki "View Cart" linki
    private final By eklendiPenceresi = By.id("cartModal");
    private final By sepetiGorLinki = By.cssSelector("#cartModal a[href='/view_cart']");

    public ProductDetailPage(WebDriver driver) {
        super(driver);
    }

    public ProductDetailPage ac(int urunId) {
        driver.get(SITE + "/product_details/" + urunId);
        gorunurOlana(urunAdi);
        return this;
    }

    public String urunAdi() {
        return metniAl(urunAdi);
    }

    /** "Rs. 500" gibi metinden sayıyı (500) çıkarır. */
    public int fiyat() {
        return Fiyat.sayiyaCevir(metniAl(fiyat));
    }

    public void sepeteEkle(int adet) {
        yaz(adetKutusu, String.valueOf(adet));
        tikla(sepeteEkleButonu);
        gorunurOlana(eklendiPenceresi);
    }

    public void sepeteGit() {
        tikla(sepetiGorLinki);
    }
}
