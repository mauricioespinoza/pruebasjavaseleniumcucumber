package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;

public class FreeRangerTest {
    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        //Start driver for chrome, carga la instancia desde la Lib de Boni garcia
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        //Maxima ventana en ejecucion
        driver.manage().window().maximize();
        // implicit wait global
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
    }

    @Test
    public void navegamosAFreeRangerTester() {
        driver.get("https://www.google.com");
        //Pausa forzada por thread sleep
        try {
            Thread.sleep(5000);
        } 
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            //Cierro Navegador tras prueba
            driver.quit();
        }
    }


}
