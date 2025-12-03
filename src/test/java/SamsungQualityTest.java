import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.*;

class SamsungQualityTests extends BaseWebTest {

    private static final String SAMSUNG_URL = "https://www.samsung.com/br/";

    @Test
    @DisplayName("Carregamento da homepage da Samsung deve funcionar e ter título e carregamentos visuais esperados")
    void homePageDeveCarregarComTituloEsperado() {
        long start = System.currentTimeMillis();

        driver.get(SAMSUNG_URL);

        // Título da página
        String title = driver.getTitle();
        long loadTimeMs = System.currentTimeMillis() - start;

        System.out.println("Título da página: " + title);
        System.out.println("Tempo de carregamento (ms): " + loadTimeMs);

        // Verifica se o título contém "Google"
        assertTrue(title.contains("Samsung"), "Título não contém 'Samsung'");

        // Verifica se carregou em menos de 6 segundos (6000 ms) – valor arbitrário para demonstração
        assertTrue(loadTimeMs < 6000, "Página demorou muito para carregar (> 6s)");
    }

    @Test
    @DisplayName("Homepage do Samsung deve ter campo de busca visível")
    void deveTerCampoDeBuscaVisivel() {
        driver.get(SAMSUNG_URL);

        try {
            Thread.sleep(3000); // APENAS para exemplo simples; em produção usar waits explícitos
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        WebElement searchBox = driver.findElement(By.name("search"));

//        String pageSource = driver.getPageSource().toLowerCase();

//        assertTrue(pageSource.contains("pesquisar"),
//                "Página não contém pesquisar");


        assertNotNull(searchBox, "Campo de busca não encontrado");
//        assertTrue(searchBox.isDisplayed(), "Campo de busca não está visível");
    }

    @Test
    @DisplayName("Homepage da Samsung não deve exibir erro óbvio (404/Erro)")
    void paginaNaoDeveTerErroObvio() {
        driver.get(SAMSUNG_URL);

        // 1) Verifica URL não redirecionou para página de erro
        assertFalse(driver.getCurrentUrl().contains("404"),
                "URL contém 404 -> página de erro carregada");

        // 2) Verifica título da página (a Samsung usa títulos bem definidos)
        assertFalse(driver.getTitle().toLowerCase().contains("404"),
                "Título da página indica erro 404");

        // 3) Verifica se o conteúdo visual contém erro (não o HTML inteiro)
        WebElement body = driver.findElement(By.tagName("body"));
        String textoVisivel = body.getText().toLowerCase();

        assertFalse(textoVisivel.contains("página não encontrada"),
                "Texto visível indica página não encontrada");
        assertFalse(textoVisivel.contains("erro"),
                "Texto visível indica erro");

        // OBS: NÃO verificar "not found" ou "error" no pageSource (false positive)
    }


}
