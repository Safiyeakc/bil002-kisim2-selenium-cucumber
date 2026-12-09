package bil002.web.pages;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Ürünler sayfası (https://automationexercise.com/products): ürün listesi ve arama kutusu.
 */
public class ProductsPage extends BasePage {

    private final By aramaKutusu = By.id("search_product");
    private final By aramaButonu = By.id("submit_search");
    private final By sayfaBasligi = By.cssSelector(".features_items h2.title");
    private final By urunAdlari = By.cssSelector(".features_items .productinfo p");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public ProductsPage ac() {
        sayfayiAc(SITE + "/products", aramaKutusu);
        return this;
    }

    public void ara(String kelime) {
        yaz(aramaKutusu, kelime);
        tikla(aramaButonu);
        // Arama sonrası adres "?search=..." olur ve başlık "Searched Products"a döner
        wait.until(ExpectedConditions.urlContains("search="));
        yogunlukGecenekadarBekle(sayfaBasligi);
        wait.until(ExpectedConditions.textToBePresentInElementLocated(sayfaBasligi, "SEARCHED"));
    }

    public String baslik() {
        return metniAl(sayfaBasligi);
    }

    public List<String> listelenenUrunAdlari() {
        return hepsi(urunAdlari).stream()
                .map(e -> e.getText().trim())
                .collect(Collectors.toList());
    }
}