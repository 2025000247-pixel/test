import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

/**
 * Classe base para testes web.
 * Configura o WebDriver antes de cada teste e fecha depois.
 */
public abstract class BaseWebTest {

    protected WebDriver driver;

    @BeforeEach
    void setUp() {
        // Configura automaticamente o driver do Chrome
        WebDriverManager.chromedriver().setup();

        // Inicia o navegador
        driver = new ChromeDriver();

        // Configura timeout padrão para carregar páginas e achar elementos
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit(); // Fecha o navegador ao final de cada teste
        }
    }
}
