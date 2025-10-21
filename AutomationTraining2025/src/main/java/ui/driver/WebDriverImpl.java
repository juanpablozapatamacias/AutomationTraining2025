package ui.driver;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.remote.CapabilityType;

import ui.utilities.CommonUtilities;
import ui.browsers.ChromeBrowserImpl;
import ui.browsers.FirefoxBrowserImpl;
import ui.browsers.IWebDriverBrowser;

import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class WebDriverImpl implements IWebDriver{

    public WebDriver driver=null;

    @Override
    public WebDriver connectDriver(){
        String http_proxy = System.getProperty("http_proxy", "");
        String https_proxy = System.getProperty("https_proxy", "");
        String projectPath = System.getProperty("user.dir");
        String propBrowser;
        String os;

        Enumeration e;

        Map<String,String> propMap = new HashMap<String, String>();

        Properties propi = CommonUtilities.loadProperties(projectPath + "/src/main/resources/sample.properties");
        Properties propSystem = System.getProperties();

        propBrowser = propi.getProperty("webapp.browser").toLowerCase();

        e = propSystem.propertyNames();

        propMap = CommonUtilities.putSysProps(e, propSystem);
        projectPath = propMap.get("user.dir");
        os = propMap.get("os.name").trim().toLowerCase();

        if (propBrowser.isEmpty() || propBrowser == null){
            throw new IllegalArgumentException("Missing parameter value for browser");
        }
        else if (propBrowser.contentEquals("chrome")) {
            IWebDriverBrowser webDriverBrowser = new ChromeBrowserImpl();
            driver = webDriverBrowser.browserTrigger(propMap,propi,os);
        }
        else if(propBrowser.contentEquals("ff") || propBrowser.contentEquals("firefox")) {
            IWebDriverBrowser webDriverBrowser = new FirefoxBrowserImpl();
            driver = webDriverBrowser.browserTrigger(propMap,propi,os);
        }
        else {
            throw new IllegalArgumentException("Browser name is not correct or is not valid...");
        }

        return driver;
    }
}
