package Adactin_Test_Cases;

import Adactin_Base.BaseClass;
import Adactin_Pages.Book_Hotel_Page;
import Adactin_Pages.LoginPage;
import Adactin_Pages.Search_Hotel_Page;
import Adactin_Pages.Select_Hotel_Page;
import org.testng.annotations.Test;

public class Book_Hotel_Test {
    @Test(priority = 1)
    public static void Username(){
        BaseClass.openApplication();
        LoginPage.login("Arsh8072","arsh8072");
        Search_Hotel_Page.selectlocation(1);
        Search_Hotel_Page.selectHotel(2);
        Search_Hotel_Page.selectNumberOfRooms(1);
        Search_Hotel_Page.enterCheckInDate("21/7/25");
        Search_Hotel_Page.enterCheckOutDate("22/7/25");
        Search_Hotel_Page.clickSearch();
        Select_Hotel_Page.selectHotel();
        Book_Hotel_Page.BkItinary();
        BaseClass.closeApplication();

    }
}
