import org.aranoua.data.DatabaseManager;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.extension.TestWatcher;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static org.junit.jupiter.api.Assertions.*;

class SamsungQualityTests extends BaseWebTest {

    private static final String SAMSUNG_URL = "https://www.samsung.com/br/";
    private long inicioTeste;

    // Inicializa o banco antes de tudo
    @BeforeAll
    static void setupGlobal() {
        DatabaseManager.inicializarBanco();
    }

    // Marca o tempo de início
    @BeforeEach
    void setupTimer() {
        inicioTeste = System.currentTimeMillis();
    }

    @RegisterExtension
    TestWatcher watcher = new TestWatcher() {
        @Override
        public void testSuccessful(ExtensionContext context) {
            long duracao = System.currentTimeMillis() - inicioTeste;
            DatabaseManager.salvarResultado(context.getDisplayName(), "PASSOU", "", duracao);
        }

        @Override
        public void testFailed(ExtensionContext context, Throwable cause) {
            long duracao = System.currentTimeMillis() - inicioTeste;
            String erro = cause.getMessage() != null ? cause.getMessage() : "Erro desconhecido";
            DatabaseManager.salvarResultado(context.getDisplayName(), "FALHOU", erro, duracao);
        }
    };


    @Test
    @DisplayName("Carregamento Homepage")
    void homePageDeveCarregarComTituloEsperado() {
        driver.get(SAMSUNG_URL);
        String title = driver.getTitle();

        assertTrue(title.contains("Samsung"), "Título não contém 'Samsung'");
    }

    @Test
    @DisplayName("Busca Visível")
    void deveTerCampoDeBuscaVisivel() {
        driver.get(SAMSUNG_URL);
        WebElement searchBox = driver.findElement(By.cssSelector("button[aria-label*='Pesquisar'], input[type='search']"));
        assertNotNull(searchBox);
    }

    @Test
    @DisplayName("Verificar Erros 404")
    void paginaNaoDeveTerErroObvio() {
        driver.get(SAMSUNG_URL);
        assertFalse(driver.getTitle().contains("404"));
        assertFalse(driver.getPageSource().contains("Página não encontrada"));
    }
}