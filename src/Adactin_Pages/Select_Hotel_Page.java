package Adactin_Pages;
import Adactin_Base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

//import org.openqa.selenium.By;

import static Adactin_Base.BaseClass.driver;

public class Select_Hotel_Page {
    static By searchLink = By.linkText("Search Hotel");
    static By BookItinary = By.linkText("Booked Itinerary");
    static By ChangePassword = By.linkText("Change Password");
    static By Logout = By.linkText("Logout");
    static By Radio = By.id("radiobutton_1");
    static By ContinueBtn = By.name("continue");
    static By CancelBtn = By.name("cancel");
    static By Username = By.linkText("Hello Username!");

    public static void BookedItn(){
        WebElement Booked = driver.findElement(BookItinary);
        Booked.click();

    }

    public static void ChangePassword(){
        WebElement ChngPassword = driver.findElement(ChangePassword);
        ChngPassword.click();

    }

    public static void Logout(){
        WebElement Log = driver.findElement(Logout);
        Log.click();
    }
    public static void selectHotel(){
        WebElement RadioBtn = driver.findElement(Radio);
        RadioBtn.click();

        WebElement Continuebtn = driver.findElement(ContinueBtn);
        Continuebtn.click();

    }
    public static void Cancel(){
        WebElement Cancelbtn = driver.findElement(CancelBtn);
        Cancelbtn.click();
    }

    public static void Username(){
        String expectedUsername = "Welcome Arsh";
        WebElement username = driver.findElement(Username);

        String actualUsername = username.getText();

        if(actualUsername.equals(expectedUsername)){
            System.out.println("Username is correct " +actualUsername);
        }
        else{
            System.out.println("Username is incorrect. Expected" +expectedUsername);
        }
    }
}

