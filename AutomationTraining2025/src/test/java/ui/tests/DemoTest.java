package ui.tests;

import ui.base.BaseTest;

import org.testng.annotations.Test;

import ui.pages.AddRemoveElementsPage;
import ui.pages.CheckboxesPage;
import ui.pages.HeroKuappMainPage;
import ui.utilities.Log;


public class DemoTest extends BaseTest {
    protected HeroKuappMainPage heroKuappMainPage= new HeroKuappMainPage(driver);

    @Test
    public void checkboxTest() {
        Log.info("Access to \"Checkboxes\" page");
        CheckboxesPage checkboxesPage = heroKuappMainPage.clickCheckboxesLink();
        Log.info("Get Page title as: " + checkboxesPage.getCheckboxesTitle() + " page");
        Log.info("Check on different checkboxes");
        checkboxesPage.clickCheckboxes();
        Log.info("Navigate to Main Page");
        heroKuappMainPage = checkboxesPage.getHeroKuappMainPage();
    }

    @Test(dependsOnMethods = "checkboxTest")
    public void addRemoveElementsTest(){
        Log.info("Access to \"Add/Remove Elements\" page ");
        AddRemoveElementsPage addRemoveElementsPage = heroKuappMainPage.clickAddRemoveElementsLink();
        Log.info("Get Page title as: " + addRemoveElementsPage.getAddRemoveElementsTitle() + " page");
        Log.info("Click on Add Element");
        addRemoveElementsPage.clickAddElement();
        Log.info("Click on Delete Element");
        addRemoveElementsPage.clickDeleteElement();
        Log.info("Navigate to Main Page");
        heroKuappMainPage = addRemoveElementsPage.getHeroKuappMainPage();
    }


}
