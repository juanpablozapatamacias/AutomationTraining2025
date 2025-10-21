package ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import ui.base.BasePage;
import ui.utilities.CommonUtilities;

public class HeroKuappMainPage extends BasePage {
    private final By checkboxesLink = By.xpath("//a[contains(text(),'Checkboxes')]");
    private final By addRemoveElementsLink = By.xpath("//a[contains(text(),'Add/Remove Elements')]");

    public HeroKuappMainPage(WebDriver driver){
        super(driver);
    }


    public CheckboxesPage clickCheckboxesLink(){
        ele = getElement(checkboxesLink,3);
        ele.click();
        CommonUtilities.sleepByNSeconds(3);
        return new CheckboxesPage(driver);
    }

    public AddRemoveElementsPage clickAddRemoveElementsLink(){
        ele = getElement(addRemoveElementsLink,3);
        ele.click();
        CommonUtilities.sleepByNSeconds(3);
        return new AddRemoveElementsPage(driver);
    }




}
