package bil002.web.runner;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

/**
 * Koşucu sınıfı: "mvn test" bu sınıfı çalıştırır.
 * src/test/resources/features altındaki tüm .feature dosyalarını bulur
 * ve adımları bil002.web paketindeki (stepdefs + support) sınıflarla eşleştirir.
 * Çalışma bitince Cucumber HTML raporu target/cucumber.html dosyasına yazılır.
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "bil002.web.stepdefs,bil002.web.support")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, summary, html:target/cucumber.html")
public class CucumberTestRunner {
}
