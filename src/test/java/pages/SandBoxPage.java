package pages;

import java.util.List;

public class SandBoxPage extends BasePage{

    public SandBoxPage(){
        super(driver);
    }
    private String dropdown = "//select[@id='formBasicSelect']";
    private String planDropdown = "//select[@id='formBasicSelect']";
    public void navigateToSandbox() {
        navigateTo("https://thefreerangetester.github.io/sandbox-automation-testing/");  
    }

     public List<String> returnPlanDropdownValues() {
        return getDropdownValues(planDropdown);
    }

    public void clickOnElegirPlanButton(){
        waitUntilElementIsVisible(dropdown);
        waitUntilElementIsClickable(dropdown);
        clickElement(dropdown);
        pause(5);

    }

}
