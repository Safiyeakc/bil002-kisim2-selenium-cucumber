package bil002.web.pages;

/** Sitedeki "Rs. 1500" biçimindeki fiyat metinlerini sayıya çevirir. */
final class Fiyat {

    private Fiyat() {
    }

    static int sayiyaCevir(String metin) {
        return Integer.parseInt(metin.replaceAll("[^0-9]", ""));
    }
}
