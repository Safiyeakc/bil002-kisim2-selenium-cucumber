package bil002.web.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import bil002.web.pages.CartPage;
import bil002.web.pages.ProductDetailPage;
import bil002.web.support.DriverManager;
import io.cucumber.java.tr.Eğerki;
import io.cucumber.java.tr.Ozaman;
import io.cucumber.java.tr.Ve;

/**
 * sepet.feature adımları.
 */
public class SepetSteps {

    /** Eklenen ürünün birim fiyatı; tutar kontrolünde kullanılır (aynı senaryo içinde taşınır). */
    private int birimFiyat;

    private ProductDetailPage detayPage() {
        return new ProductDetailPage(DriverManager.getDriver());
    }

    private CartPage cartPage() {
        return new CartPage(DriverManager.getDriver());
    }

    @Eğerki("ürünü {int} adet sepete eklersem")
    public void urunuSepeteEklersem(int adet) {
        birimFiyat = detayPage().fiyat();
        detayPage().sepeteEkle(adet);
    }

    @Ve("sepete gidersem")
    public void sepeteGidersem() {
        detayPage().sepeteGit();
        cartPage().acikOlanaKadarBekle();
    }

    @Ozaman("sepette {string} ürünü görünmeli")
    public void sepetteUrunGorunmeli(String urun) {
        assertEquals(1, cartPage().satirSayisi());
        assertEquals(urun, cartPage().ilkUrunAdi());
    }

    @Ve("sepetteki adet {int} olmalı")
    public void sepettekiAdetOlmali(int adet) {
        assertEquals(adet, cartPage().ilkUrunAdedi());
    }

    @Ve("sepetteki toplam, ürün fiyatı ile adedin çarpımı olmalı")
    public void toplamDogruOlmali() {
        int adet = cartPage().ilkUrunAdedi();
        assertEquals(birimFiyat * adet, cartPage().ilkSatirToplami());
    }

    @Eğerki("sepetteki ürünü silersem")
    public void sepettekiUrunuSilersem() {
        cartPage().ilkUrunuSil();
    }

    @Ozaman("sepette hiç ürün kalmamalı")
    public void sepetteUrunKalmamali() {
        assertEquals(0, cartPage().satirSayisi());
    }

    @Ve("{string} mesajını görmeliyim")
    public void mesajiniGormeliyim(String beklenen) {
        assertTrue(cartPage().bosSepetMesaji().contains(beklenen),
                "Beklenen mesaj: " + beklenen + " / Görünen: " + cartPage().bosSepetMesaji());
    }
}
