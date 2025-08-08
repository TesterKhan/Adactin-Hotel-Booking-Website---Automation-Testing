
package Adactin_Pages;

import Adactin_Base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.time.Duration;

public class LoginPage extends BaseClass {
    /// *
   static By txtbox_loginname = By.name("username");
   static By txtbox_password = By.name("password");
   static By button_login = By.name("login");
   static String title = "Adactin - Hotel Reservation System";
   static By link = By.linkText("Forgot Password?");
   static By user = By.linkText("New User Register Here");
   static By Build_link = By.linkText("Go to Build 2");


    public static void login(String username, String password) {
      //  driver.findElement(txtbox_loginname).sendKeys(username);
        driver.findElement(txtbox_loginname).sendKeys(username);
        driver.findElement(txtbox_password).sendKeys(password);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
        driver.findElement(button_login).click();

    }

    public static void Verify(){
        if(driver.getTitle().equals(title)) {
            System.out.println("Title matched");
        }
        else {
            System.out.println("Title not matched");
            System.out.println(driver.getTitle());
        }
    }
/*
    public static void masked(){
        driver.findElement(txtbox_password);

        String fieldType = txtbox_password.getAttribute("type");

        // Check if field type is password
        Assert.assertEquals(fieldType, "password", "Password field is not masked!");
        System.out.println("Password field is correctly masked.");
    }

 */
    public static void Link(){
        WebElement Forgot_link = driver.findElement(link);
        Forgot_link.click();
    }

    public static void NewUserRegister(){
        WebElement User = driver.findElement(user);
        User.click();
    }

    public static void BuildSelection(){
    WebElement Build = driver.findElement(Build_link);
    Build.click();
    }
}
      //  Reporter.log("Login Completed");


//
        /*
package Adactin_Pages;

import Adactin.utility.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

    public class LoginPage extends BaseClass {


        // Locators
        By usernameField = By.id("username");
        By passwordField = By.id("password");
        By loginButton = By.id("login");
        By errorMessage = By.xpath("//span[contains(text(),'Invalid Login')]");

        // Actions
        public void enterUsername(String username) {
            driver.findElement(usernameField).sendKeys(username);
        }

        public void enterPassword(String password) {
            driver.findElement(passwordField).sendKeys(password);
        }

        public void clickLogin() {
            driver.findElement(loginButton).click();
        }

        public String getErrorMessage() {
            return driver.findElement(errorMessage).getText();
        }

        // Combined action
        public void login(String username, String password) {
            enterUsername(username);
            enterPassword(password);
            clickLogin();
        }
    }


*/

