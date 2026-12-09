package bil002.web.support;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;

/**
 * Cucumber kancaları (hooks): her senaryodan önce/sonra kendiliğinden çalışır.
 */
public class Hooks {

    private static final Path EKRAN_GORUNTUSU_KLASORU = Paths.get("target", "screenshots");

    /** Tüm testlerden önce bir kez: sahte test hesabını aç. */
    @BeforeAll
    public static void testHesabiniOlustur() {
        TestKullanicisi.olustur();
    }

    /** Her senaryodan önce: temiz bir tarayıcı aç (sepet/oturum senaryolar arasında taşınmaz). */
    @Before
    public void tarayiciyiAc() {
        DriverManager.baslat();
    }

    /**
     * Her senaryodan sonra: senaryo başarısızsa ekran görüntüsü al, sonra tarayıcıyı kapat.
     * Görüntü hem target/screenshots/ altına PNG olarak kaydedilir
     * hem de Cucumber HTML raporuna (target/cucumber.html) ilgili senaryonun altına eklenir.
     */
    @After
    public void tarayiciyiKapat(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                ekranGoruntusuAl(scenario);
            }
        } finally {
            DriverManager.kapat();
        }
    }

    /** Tüm testler bitince bir kez: test hesabını sil. */
    @AfterAll
    public static void testHesabiniSil() {
        TestKullanicisi.sil();
    }

    private void ekranGoruntusuAl(Scenario scenario) {
        byte[] png = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);

        // 1) HTML rapora ekle
        scenario.attach(png, "image/png", "Hata anındaki ekran");

        // 2) Dosya olarak kaydet: target/screenshots/2026-12-09_16-05-12_Senaryo_adi.png
        String zaman = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
        String ad = scenario.getName().replaceAll("[^a-zA-Z0-9çğıöşüÇĞİÖŞÜ]+", "_");
        Path dosya = EKRAN_GORUNTUSU_KLASORU.resolve(zaman + "_" + ad + ".png");
        try {
            Files.createDirectories(EKRAN_GORUNTUSU_KLASORU);
            Files.write(dosya, png);
            System.out.println("Ekran görüntüsü kaydedildi: " + dosya.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("Ekran görüntüsü kaydedilemedi: " + e.getMessage());
        }
    }
}
