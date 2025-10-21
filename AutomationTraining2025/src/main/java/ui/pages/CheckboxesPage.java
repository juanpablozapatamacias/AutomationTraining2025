package ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import ui.base.BasePage;
import ui.utilities.CommonUtilities;

public class CheckboxesPage extends BasePage {

    private final By listCheckBoxes = By.xpath("//div//input[contains(@type,'check')]");
    private final By checkboxTitle = By.xpath("//h3[contains(text(),'Checkboxes')]");

    protected CheckboxesPage(WebDriver driver){
        super(driver);
    }

    public void clickCheckboxes() {
        listEle = getListElements(listCheckBoxes, 3);

        for(WebElement e : listEle) {
            if(!e.isSelected()) e.click();
            else e.click();

            CommonUtilities.sleepByNSeconds(1);
        }
    }

    public String getCheckboxesTitle() {
        ele = super.getElement(checkboxTitle, 3);
        return ele.getText();
    }

}
