package ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import ui.base.BasePage;
import ui.utilities.CommonUtilities;

public class AddRemoveElementsPage extends BasePage {

    private final By buttonAddElement = By.xpath("//button[contains(text(),'Add Element')]");
    private final By buttonDelete=By.xpath("//button[contains(text(),'Delete')]");
    private final By addRemoveElementsTitle = By.xpath("//h3[contains(text(),'Add/Remove Elements')]");

    public AddRemoveElementsPage(WebDriver driver){
        super(driver);
    }

    public void clickAddElement(){
        ele = getElement(buttonAddElement,3);
        ele.click();
        CommonUtilities.sleepByNSeconds(1);
    }

    public void clickDeleteElement(){
        ele = getElement(buttonDelete,3);
        ele.click();
        CommonUtilities.sleepByNSeconds(1);
    }

    public String getAddRemoveElementsTitle(){
        ele = super.getElement(addRemoveElementsTitle, 3);
        return ele.getText();
    }

}
