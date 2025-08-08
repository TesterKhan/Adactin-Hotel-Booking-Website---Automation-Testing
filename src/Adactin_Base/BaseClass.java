/*
package Adactin_Base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

public class BaseClass {
    public WebDriver driver;

    @BeforeClass
    public void setup() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("http://adactinhotelapp.com/");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
*/

package Adactin_Base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
public class BaseClass {
    //driver;
    public static WebDriver driver;
    //openApp;
    public static void openApplication() {
        driver = new FirefoxDriver();
        driver.navigate().to("https://adactinhotelapp.com/");
        Reporter.log("Application opened ");
    }

    public static void closeApplication() {
        driver.quit();
        Reporter.log("Application closed ");
    }
}