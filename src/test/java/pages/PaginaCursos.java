package pages;

public class PaginaCursos extends BasePage{
    private String introTesting = "//a[@href='/introduccion-al-testing-de-software']";

    public PaginaCursos(){
        //llamada al constructor padre
        super(driver);
    }

    public void introTestingSoftware() {
        scrollToElement(introTesting);
        waitUntilElementIsVisible(introTesting);
        waitUntilElementIsClickable(introTesting);
        clickElement(introTesting);
    }

}
