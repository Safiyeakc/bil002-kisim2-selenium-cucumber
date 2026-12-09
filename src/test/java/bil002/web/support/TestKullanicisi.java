package bil002.web.support;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Giriş senaryoları için sahte (gerçek kişiye ait olmayan) bir test hesabı.
 * Testler başlarken sitenin kendi API'siyle (API 11) hesap açılır,
 * testler bitince (API 12) silinir. Böylece kimsenin gerçek hesabı kullanılmaz
 * ve her çalıştırma temiz bir hesapla başlar.
 */
public final class TestKullanicisi {

    private static final String API = "https://automationexercise.com/api/";

    public static final String AD = "BIL002 Test";
    public static final String SIFRE = "Bil002-Test!";
    /** Her çalıştırmada benzersiz e-posta (example.com gerçek e-posta almayan ayrılmış bir alan adıdır). */
    public static final String EPOSTA = "bil002.ui." + System.currentTimeMillis() + "@example.com";

    private TestKullanicisi() {
    }

    public static void olustur() {
        Map<String, String> form = new LinkedHashMap<>();
        form.put("name", AD);
        form.put("email", EPOSTA);
        form.put("password", SIFRE);
        form.put("title", "Mr");
        form.put("birth_date", "1");
        form.put("birth_month", "1");
        form.put("birth_year", "2000");
        form.put("firstname", "Test");
        form.put("lastname", "Kullanici");
        form.put("company", "BIL002");
        form.put("address1", "Test Sokak 1");
        form.put("address2", "");
        form.put("country", "India");
        form.put("zipcode", "00000");
        form.put("state", "Test");
        form.put("city", "Test");
        form.put("mobile_number", "0000000000");

        String cevap = gonder("POST", "createAccount", form);
        if (!cevap.contains("201")) {
            throw new IllegalStateException("Test hesabı oluşturulamadı. Sunucu cevabı: " + cevap);
        }
    }

    public static void sil() {
        Map<String, String> form = new LinkedHashMap<>();
        form.put("email", EPOSTA);
        form.put("password", SIFRE);
        gonder("DELETE", "deleteAccount", form);
    }

    private static String gonder(String metot, String yol, Map<String, String> form) {
        String govde = form.entrySet().stream()
                .map(e -> e.getKey() + "=" + URLEncoder.encode(e.getValue(), StandardCharsets.UTF_8))
                .collect(Collectors.joining("&"));
        HttpRequest istek = HttpRequest.newBuilder(URI.create(API + yol))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .header("User-Agent", "Mozilla/5.0")
                .method(metot, HttpRequest.BodyPublishers.ofString(govde))
                .build();
        try {
            return HttpClient.newHttpClient().send(istek, HttpResponse.BodyHandlers.ofString()).body();
        } catch (Exception e) {
            throw new IllegalStateException("automationexercise API'sine ulaşılamadı: " + e.getMessage(), e);
        }
    }
}
