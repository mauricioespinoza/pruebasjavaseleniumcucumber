package steps;

import java.util.Arrays;
import java.util.List;

import org.junit.Assert;
import org.testng.asserts.SoftAssert;

import io.cucumber.java.en.*;
import pages.PaginaCursos;
import pages.PaginaIntroTesting;
import pages.PaginaPrincipal;
import pages.SandBoxPage;

public class FreeRangeSteps {
    PaginaPrincipal landingPage = new PaginaPrincipal();
    PaginaCursos cursosPage = new PaginaCursos();
    PaginaIntroTesting introTesting = new PaginaIntroTesting();
    SandBoxPage sandbox = new SandBoxPage();

    //Instancia para usar soft assertions
    SoftAssert soft = new SoftAssert();
 
    @Given("I navigate to www.freerangetesters.com")
    public void iNavigateToFRT() {
        landingPage.navigateToFreeRangeTesters();
    }

    @Given("I navigate to thefreerangetester.github.io")
    public void iNavigateToSandbox() {
        sandbox.navigateToSandbox();
    }

    @When("I go to {word} using the navigation bar")
    public void navigationBarUse(String section) {
        landingPage.clickOnSectionNavigationBar(section);
    }
    //Ejemplo para variar una palabra en la sentencia de steps en feature
    @When("^(?:I|The user|The client) selects? Elegir Plan$")
    public void selectElegirPlan() {
        sandbox.clickOnElegirPlanButton();
    }
    //Ejemplo para buscar solo coincidencia : *.-aun debo investigar bieb como se usa
    @And("selecciono Introduccion al Testing")
    public void navigateToIntro() {
        cursosPage.introTestingSoftware();
    }

    @Then("I can validate the options in the checkout page")
    public void validateCheckoutPlans() {
        List<String> lista = sandbox.returnPlanDropdownValues();
        List<String> listaEsperada = Arrays.asList("Seleccioná un deporte","Fútbol","Tennis", "Basketball");
        //aca comparo listas con aserción
        Assert.assertEquals(listaEsperada, lista);
    }

    @Then("Compro curso")
    public void compra(){
        introTesting.clickComprar();
    }

    //Ejemplos soft assertion
    public void Ejemplulis() {
        String palabraEsperada = "Pepe";
        String palabraEncontrada = "Papa";
 
        // Soft Assertions: No detienen la ejecución al fallar. Ideal para verificar
        // muchas cosas pequeñas a la vez.
        soft.assertEquals(palabraEsperada, palabraEncontrada);
        soft.assertTrue(palabraEncontrada.contains(palabraEsperada));
        soft.assertNotEquals(palabraEncontrada,palabraEsperada);
 
        soft.assertAll();
 
    }
}
