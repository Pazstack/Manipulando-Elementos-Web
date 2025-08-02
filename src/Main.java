import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;

public class Main {
    public static void main(String[] args) {
        ExtentHtmlReporter htmlReporter = new ExtentHtmlReporter("extent.html");
        ExtentReports extent = new ExtentReports();
        extent.attachReporter(htmlReporter);
        ExtentTest test = extent.createTest("Formulario Selenium", "Prueba de envío de texto y validación de mensaje");

        WebDriver driver = null;

        try {
            System.setProperty("webdriver.chrome.driver", "drivers\\chromedriver.exe");
            driver = new ChromeDriver();
            test.info("ChromeDriver configurado");

            driver.get("https://www.selenium.dev/selenium/web/web-form.html");
            test.info("Página cargada");

            WebElement inputField = driver.findElement(By.id("my-text-id"));
            inputField.sendKeys("Hola Mundo");
            test.pass("Texto ingresado correctamente");

            WebElement submitButton = driver.findElement(By.cssSelector("button"));
            submitButton.click();
            test.pass("Botón clickeado");

            WebElement message = driver.findElement(By.id("message"));
            if (message.isDisplayed()) {
                System.out.println("Test exitoso: mensaje visible");
                test.pass("Mensaje visible: Test exitoso");
            } else {
                System.out.println("Test fallido: mensaje no encontrado");
                test.fail("Mensaje no encontrado: Test fallido");
            }

        } catch (Exception e) {
            test.fail("Error: " + e.getMessage());
        } finally {
            if (driver != null) {
                driver.quit();
                test.info("Driver cerrado");
            }
            extent.flush();
        }
    }
}