package ui.browsers;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.CapabilityType;

import java.util.Properties;
import java.util.Map;


public class ChromeBrowserImpl implements IWebDriverBrowser{
    String projectPath = System.getProperty("user.dir");

    @Override
    public WebDriver browserTrigger(Map<String,String> propMap,Properties propi, String os) {
        ChromeOptions op = new ChromeOptions();;

        if(os.indexOf("win")>=0) {
            System.setProperty("webdriver.chrome.driver", projectPath + "\\drivers\\chromedriver\\chromedriver.exe");
            if(propi.getProperty("webapp.headlessExecution").equals("true")){
                op.addArguments("--headless");
            }

            if(propi.getProperty("webapp.incognito").equals("true")) {
                op.addArguments("--incognito");
            }

            op.setExperimentalOption("useAutomationExtension",false);
            op.setCapability(CapabilityType.ACCEPT_INSECURE_CERTS, true);

            op.setPageLoadStrategy(PageLoadStrategy.NONE);
            op.addArguments("start-maximized");
            op.addArguments("enable-automation");
            op.addArguments("--disable-gpu");
            op.addArguments("--disable-extensions");
            op.addArguments("--no-sandbox");
            op.addArguments("--disable-dev-shm-usage");
        }
        else if((os.indexOf("nux")>=0) || (os.indexOf("nix")>=0)) {

            if(propi.getProperty("webapp.headlessExecution").equals("true")){
                op.addArguments("--headless");
            }

            if(propi.getProperty("webapp.incognito").equals("true")) {
                op.addArguments("--incognito");
            }
            op.setExperimentalOption("useAutomationExtension",false);
            op.setCapability(CapabilityType.ACCEPT_INSECURE_CERTS, true);

            op.setPageLoadStrategy(PageLoadStrategy.NONE);
            op.addArguments("start-maximized");
            op.addArguments("enable-automation");
            op.addArguments("--disable-gpu");
            op.addArguments("--disable-extensions");
            op.addArguments("--no-sandbox");
            op.addArguments("--disable-dev-shm-usage");
        }
        else if((os.indexOf("mac")>=0) || (os.indexOf("darwin")>=0)) {
            if(propi.getProperty("webapp.headlessExecution").equals("true")){
                op.addArguments("--headless");
            }

            if(propi.getProperty("webapp.incognito").equals("true")) {
                op.addArguments("--incognito");
            }

            op.setCapability(CapabilityType.ACCEPT_INSECURE_CERTS, true);

            op.setPageLoadStrategy(PageLoadStrategy.NONE);
            op.addArguments("start-maximized");
            op.addArguments("enable-automation");
            op.addArguments("--disable-gpu");
            op.addArguments("--disable-extensions");
            op.addArguments("--no-sandbox");
            op.addArguments("--disable-dev-shm-usage");
        }
        else {
            throw new IllegalArgumentException("OS out of scope ...");
        }

        return new ChromeDriver(op);
    }
}
