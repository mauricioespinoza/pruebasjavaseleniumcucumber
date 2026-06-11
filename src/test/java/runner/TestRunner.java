package runner;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import pages.BasePage;


@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/resources", //Directorio de features 
glue = "steps", //Paquete donde estan clases definiendo steps escritos en feature
plugin = { "pretty", "html:target/cucumber-reports" }, //donde genera el reporte
tags = "not @skip") //Excluyo escenarios
public class TestRunner {
    public TestRunner() {
    }

    @AfterClass //Uso el de testng
    public static void cleandrive(){
        BasePage.closeBrowser();
    }
}
