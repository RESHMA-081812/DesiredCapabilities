package Demo;

import java.io.File;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.HasCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class Desiredcapabilities {

    @Test
    public void localcapabilities() {
        ChromeOptions options = new ChromeOptions();

        // Correct maximize flag
        options.addArguments("--start-maximized");

        // Accept self-signed/insecure certs (useful in QA/UAT)
        options.setAcceptInsecureCerts(true);

        // Load a packaged Chrome extension (.crx). Make sure the file exists:
 

        WebDriver driver = new ChromeDriver(options);
        try {
            driver.get("https://the-internet.herokuapp.com/");

            Capabilities caps = ((HasCapabilities) driver).getCapabilities();

            System.out.println("Browser Name     : " + caps.getBrowserName());
            System.out.println("Browser Version  : " + caps.getBrowserVersion());
            System.out.println("Platform Name    : " + caps.getPlatformName());
            System.out.println("AcceptInsecure   : " + caps.asMap().get("acceptInsecureCerts"));
            System.out.println("All Capabilities : " + caps.asMap());

        } finally {
            if (driver != null) driver.quit();
        }
    }
}