
package pe.edu.cibertec.acmebank;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;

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

    @Test
    void verificarInicioSesionExitoso() {

        // Arrange: ingresar las credenciales
        driver.findElement(By.id("username"))
                .sendKeys("admin");

        driver.findElement(By.id("password"))
                .sendKeys("12345");

        // Act: presionar el botón de inicio de sesión
        driver.findElement(By.id("loginBtn"))
                .click();

        // Obtener el mensaje mostrado en pantalla
        String mensaje = driver.findElement(By.id("mensaje"))
                .getText();

        // Assert: comprobar el resultado esperado
        assertEquals("Bienvenido, admin", mensaje);
    }

    @Test
    void verificarCredencialesInvalidas() {

        // Arrange: ingresar credenciales incorrectas
        driver.findElement(By.id("username"))
                .sendKeys("usuarioIncorrecto");

        driver.findElement(By.id("password"))
                .sendKeys("00000");

        // Act: presionar el botón de inicio de sesión
        driver.findElement(By.id("loginBtn"))
                .click();

        // Obtener el mensaje mostrado en pantalla
        String mensaje = driver.findElement(By.id("mensaje"))
                .getText();

        // Assert: comprobar el resultado esperado
        assertEquals("Credenciales inválidas", mensaje);
    }

    @Test
    void verificarCamposObligatorios() {

        // Arrange: mantener los campos vacíos
        driver.findElement(By.id("username")).clear();
        driver.findElement(By.id("password")).clear();

        // Act: presionar el botón de inicio de sesión
        driver.findElement(By.id("loginBtn"))
                .click();

        // Obtener el mensaje mostrado en pantalla
        String mensaje = driver.findElement(By.id("mensaje"))
                .getText();

        // Assert: comprobar el resultado esperado
        assertEquals("Todos los campos son obligatorios", mensaje);
    }

    @AfterEach
    void cerrarSesion() {

        if (driver != null) {
            driver.quit();
        }
    }
}