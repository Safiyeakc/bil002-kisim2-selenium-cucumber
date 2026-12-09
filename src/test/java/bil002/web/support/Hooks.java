package bil002.web.support;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;

/**
 * Cucumber kancaları (hooks): her senaryodan önce/sonra kendiliğinden çalışır.
 */
public class Hooks {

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

    /** Her senaryodan sonra: tarayıcıyı kapat. (İleride: başarısızsa ekran görüntüsü buraya eklenecek.) */
    @After
    public void tarayiciyiKapat() {
        DriverManager.kapat();
    }

    /** Tüm testler bitince bir kez: test hesabını sil. */
    @AfterAll
    public static void testHesabiniSil() {
        TestKullanicisi.sil();
    }
}
