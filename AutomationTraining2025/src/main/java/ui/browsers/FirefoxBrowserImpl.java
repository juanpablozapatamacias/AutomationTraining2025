package ui.browsers;

import org.openqa.selenium.WebDriver;

import java.io.File;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.firefox.FirefoxBinary;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;

public class FirefoxBrowserImpl implements IWebDriverBrowser{
    String projectPath = System.getProperty("user.dir");

    @Override
    public WebDriver browserTrigger(Map<String, String> propMap, Properties propi, String os) {
        FirefoxOptions op = new FirefoxOptions();
        FirefoxProfile profile = new FirefoxProfile();

        if(os.indexOf("win")>=0) {
            System.setProperty("webdriver.gecko.driver",projectPath + "\\drivers\\firefox\\geckodriver.exe");
        }
        else if((os.indexOf("nux")>=0) || (os.indexOf("nix")>=0)) {
            System.setProperty("webdriver.gecko.driver",projectPath + "/drivers/firefox/geckodriver");
        }
        else if((os.indexOf("mac")>=0) || (os.indexOf("darwin")>=0)) {
            //System.setProperty("webdriver.gecko.driver",projectPath + "/drivers/firefox/geckodriver");
            System.setProperty("webdriver.firefox.bin","/Applications/Firefox.app/Contents/MacOS/firefox");

        }
        else {
            throw new IllegalArgumentException("OS out of scope ...");
        }

        if(propi.getProperty("webapp.headlessExecution").equals("true")){
            op.setHeadless(true);
        }

        profile.setAcceptUntrustedCertificates(true);
        profile.setAssumeUntrustedCertificateIssuer(false);

        profile.setPreference("app.update.enabled", false);
        profile.setPreference("browser.download.folderList", 2);
        profile.setPreference("browser.helperApps.alwaysAsk.force", false);

        if(propi.getProperty("webapp.incognito").equals("true")) {
            profile.setPreference("browser.private.browsing.autostart", true);
        }

        op.setCapability(FirefoxDriver.PROFILE, profile);
        op.setCapability("marionette", true);

        return new FirefoxDriver(op);
    }
}
