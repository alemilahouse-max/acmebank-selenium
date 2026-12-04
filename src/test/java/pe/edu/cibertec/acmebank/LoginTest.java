package pe.edu.cibertec.acmebank;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LoginTest {

    private WebDriver driver;

    @BeforeEach
    void configurar() {

        // Inicializar Google Chrome
        driver = new ChromeDriver();

        // Maximizar ventana
        driver.manage().window().maximize();

        // Eliminar cookies
        driver.manage().deleteAllCookies();

        // Configurar espera implícita
        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));

        // Obtener ruta del archivo HTML
        String url = Path.of(
                "src/test/resources/login_acmebank.html"
        ).toAbsolutePath().toUri().toString();

        // Abrir página
        driver.get(url);
    }

    @Test
    void verificarConfiguracion() {

        assertEquals(
                "ACME Bank - Login",
                driver.getTitle()
        );
    }

    @AfterEach
    void cerrarSesion() {

        if (driver != null) {
            driver.quit();
        }
    }
}