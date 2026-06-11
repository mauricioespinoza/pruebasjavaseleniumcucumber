package pages;

public class PaginaIntroTesting extends BasePage{
    private String introComprar = "//a['Compra ahora' and @href]";
    public PaginaIntroTesting(){
        //llamada al constructor padre
        super(driver);
    }

     public void clickComprar(){
        waitUntilElementIsVisible(introComprar);
        waitUntilElementIsClickable(introComprar);
        clickElement(introComprar);
        pause(5);
    }
}
