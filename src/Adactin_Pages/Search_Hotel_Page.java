package Adactin_Pages;

import Adactin_Base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Search_Hotel_Page extends BaseClass {

    static By location = By.id("location");
    static By hotels = By.id("hotels");
    static By roomType = By.id("room_type");
    static By numberOfRooms = By.id("room_nos");
    static By checkInDate = By.id("datepick_in");
    static By checkOutDate = By.id("datepick_out");
    static  By adults = By.id("adult_room");
    static By children = By.id("child_room");
    static By searchButton = By.id("Submit");
    static By resetButton = By.id("Reset");
    static By searchLink = By.linkText("Search Hotel");
    static By BookItinary = By.linkText("Booked Itinerary");
    static By ChangePassword = By.linkText("Change Password");
    static By Logout = By.linkText("Logout");


    public static void selectlocation(int loc){
        WebElement LocationDropdown = driver.findElement(location);
        Select st = new Select(LocationDropdown);
        st.selectByIndex(loc);

    }

    public static void selectHotel(int option){
        WebElement HotelsDropdown = driver.findElement(location);
        Select st = new Select(driver.findElement(hotels));
        st.selectByIndex(option);

    }

    public static void selectNumberOfRooms(int option){
        WebElement NumberOfRoomsDropdown = driver.findElement(numberOfRooms);
        Select st = new Select(NumberOfRoomsDropdown);
        st.selectByIndex(option);

    }

    public static void selectRoomType(int room){
        WebElement RoomTypeDropdown = driver.findElement(roomType);
        Select st = new Select(RoomTypeDropdown);
        st.selectByIndex(room);

    }

    public static void enterCheckInDate(String date){
        WebElement CheckInDate = driver.findElement(checkInDate);

        CheckInDate.clear();
        CheckInDate.sendKeys(date);

    }
    public static void enterCheckOutDate(String date){
        WebElement CheckOutDate = driver.findElement(checkOutDate);
        CheckOutDate.clear();
        CheckOutDate.sendKeys(date);

    }

    public static void clickSearch(){
        WebElement SearchBtn = driver.findElement(searchButton);
        SearchBtn.click();

    }

    public static void setResetButton(){
        WebElement ResetBtn = driver.findElement(resetButton);
        ResetBtn.click();

    }

    public static void SearchHtl(){
        WebElement SearHtl = driver.findElement(searchLink);
        SearHtl.click();

    }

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


}

