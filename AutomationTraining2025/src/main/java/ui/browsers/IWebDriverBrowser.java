package ui.browsers;

import org.openqa.selenium.WebDriver;

import java.util.Map;
import java.util.Properties;

public interface IWebDriverBrowser {
    abstract WebDriver browserTrigger(Map<String,String> propMap, Properties propi, String os);

}
