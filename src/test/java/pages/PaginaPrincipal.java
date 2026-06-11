package pages;


public class PaginaPrincipal extends BasePage {
 
    public PaginaPrincipal() {
        //llamada al constructor padre
        super(driver);
    }

    //Me genero una variable privada con mi xpath objetivo, donde %s es el string que viene desde feature examples
    private String sectionLink = "//a[normalize-space()='%s' and @href]";
 
    // Método para navegar a www.freerangetesters.com
    public void navigateToFreeRangeTesters() {
        navigateTo("https://www.freerangetesters.com");  
    }

    //Metodo que navega en menú head
    public void clickOnSectionNavigationBar(String section) {
        // Reemplaza el marcador de posición en sectionLink con el nombre
        String xpathSection = String.format(sectionLink, section);
        clickElement(xpathSection);
    }
 
}