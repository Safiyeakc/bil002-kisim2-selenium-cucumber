package bil002.web.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Locale;

import bil002.web.pages.ProductDetailPage;
import bil002.web.pages.ProductsPage;
import bil002.web.support.DriverManager;
import io.cucumber.java.tr.Diyelimki;
import io.cucumber.java.tr.Eğerki;
import io.cucumber.java.tr.Ozaman;
import io.cucumber.java.tr.Ve;

/**
 * urun_arama.feature adımları + ürün detay sayfasını açan ortak adım (sepet.feature da kullanır).
 */
public class UrunSteps {

    private ProductsPage productsPage() {
        return new ProductsPage(DriverManager.getDriver());
    }

    private ProductDetailPage detayPage() {
        return new ProductDetailPage(DriverManager.getDriver());
    }

    @Diyelimki("ürünler sayfasındayım")
    public void urunlerSayfasindayim() {
        productsPage().ac();
    }

    @Eğerki("{string} kelimesini ararsam")
    public void kelimesiniArarsam(String kelime) {
        productsPage().ara(kelime);
    }

    @Ozaman("{string} başlığını görmeliyim")
    public void basligiGormeliyim(String beklenen) {
        assertEquals(beklenen, productsPage().baslik().toUpperCase(Locale.ROOT));
    }

    @Ve("en az bir ürün listelenmeli")
    public void enAzBirUrunListelenmeli() {
        assertFalse(productsPage().listelenenUrunAdlari().isEmpty(), "Arama sonucu boş geldi");
    }

    @Ve("listelenen ürünlerden en az birinin adında {string} geçmeli")
    public void urunAdindaGecmeli(String kelime) {
        List<String> adlar = productsPage().listelenenUrunAdlari();
        boolean varMi = adlar.stream()
                .anyMatch(ad -> ad.toLowerCase(Locale.ROOT).contains(kelime.toLowerCase(Locale.ROOT)));
        assertTrue(varMi, "Hiçbir ürün adında '" + kelime + "' yok. Listelenenler: " + adlar);
    }

    @Ve("hiçbir ürün listelenmemeli")
    public void hicbirUrunListelenmemeli() {
        List<String> adlar = productsPage().listelenenUrunAdlari();
        assertTrue(adlar.isEmpty(), "Ürün listelenmemeliydi ama listelendi: " + adlar);
    }

    @Diyelimki("{int} numaralı ürünün detay sayfasındayım")
    public void detaySayfasindayim(int id) {
        detayPage().ac(id);
    }

    @Eğerki("{int} numaralı ürünün detay sayfasını açarsam")
    public void detaySayfasiniAcarsam(int id) {
        detayPage().ac(id);
    }

    @Ozaman("ürün adı {string} olmalı")
    public void urunAdiOlmali(String beklenen) {
        assertEquals(beklenen, detayPage().urunAdi());
    }

    @Ve("ürün fiyatı {int} olmalı")
    public void urunFiyatiOlmali(int beklenen) {
        assertEquals(beklenen, detayPage().fiyat());
    }
}
