package bil002.web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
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
        sayfayiAc(SITE + "/product_details/" + urunId, urunAdi);
        return this;
    }

    public String urunAdi() {
        return metniAl(urunAdi);
    }

    /** "Rs. 500" gibi metinden sayıyı (500) çıkarır. */
    public int fiyat() {
        return Fiyat.sayiyaCevir(metniAl(fiyat));
    }

    /**
     * Adedi yazar ve "Add to cart"a basar; "Added!" penceresinin açılmasını bekler.
     * Site yoğunken sepete ekleme isteği (arka planda AJAX) cevapsız kalabiliyor ve pencere
     * hiç açılmıyor. Bu durumda sayfayı yenileyip en fazla 3 kez yeniden deneriz.
     */
    public void sepeteEkle(int adet) {
        for (int deneme = 1; ; deneme++) {
            yaz(adetKutusu, String.valueOf(adet));
            tikla(sepeteEkleButonu);
            try {
                gorunurOlana(eklendiPenceresi);
                return;
            } catch (TimeoutException e) {
                if (deneme == 3) {
                    throw e;
                }
                driver.navigate().refresh();
                yogunlukGecenekadarBekle(adetKutusu);
            }
        }
    }

    public void sepeteGit() {
        tikla(sepetiGorLinki);
    }
}