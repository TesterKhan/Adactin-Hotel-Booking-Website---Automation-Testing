package Adactin_Test_Cases;

import Adactin_Base.BaseClass;
import Adactin_Pages.LoginPage;
import Adactin_Pages.Search_Hotel_Page;
import org.testng.annotations.Test;

public class SearchHotelTest extends BaseClass {



    @Test(priority = 1)
    public void SearchWith_Valid() {

    BaseClass.openApplication();
    LoginPage.login("Arsh8072","arsh8072");
    Search_Hotel_Page.selectlocation(1);
    Search_Hotel_Page.selectHotel(2);
    Search_Hotel_Page.selectNumberOfRooms(1);
    Search_Hotel_Page.enterCheckInDate("21/7/25");
    Search_Hotel_Page.enterCheckOutDate("22/7/25");
    Search_Hotel_Page.clickSearch();
    BaseClass.closeApplication();

    }

    @Test(priority = 2)
    public void SearchWithEmptyLocation(){

        BaseClass.openApplication();
        LoginPage.login("Arsh8072","arsh8072");
       // Search_Hotel_Page.selectlocation(1);
        Search_Hotel_Page.selectHotel(2);
        Search_Hotel_Page.selectNumberOfRooms(1);
        Search_Hotel_Page.enterCheckInDate("21/7/25");
        Search_Hotel_Page.enterCheckOutDate("22/7/25");
        Search_Hotel_Page.clickSearch();
        BaseClass.closeApplication();

    }

    @Test(priority = 3)
    public void SearchWithInvalidDate(){

        BaseClass.openApplication();
        LoginPage.login("Arsh8072","arsh8072");
         Search_Hotel_Page.selectlocation(1);
        Search_Hotel_Page.selectHotel(2);
        Search_Hotel_Page.selectNumberOfRooms(1);
        Search_Hotel_Page.enterCheckInDate("22/7/25");
        Search_Hotel_Page.enterCheckOutDate("21/7/25");
        Search_Hotel_Page.clickSearch();
        BaseClass.closeApplication();

    }

@Test(priority = 4)
    public void SearchWithSameDate(){

        BaseClass.openApplication();
        LoginPage.login("Arsh8072","arsh8072");
        Search_Hotel_Page.selectlocation(1);
        Search_Hotel_Page.selectHotel(2);
        Search_Hotel_Page.selectNumberOfRooms(1);
        Search_Hotel_Page.enterCheckInDate("22/7/25");
        Search_Hotel_Page.enterCheckOutDate("22/7/25");
        Search_Hotel_Page.clickSearch();
        BaseClass.closeApplication();

    }

@Test(priority = 5)
    public void SearchWithPastDate(){

        BaseClass.openApplication();
        LoginPage.login("Arsh8072","arsh8072");
        Search_Hotel_Page.selectlocation(1);
        Search_Hotel_Page.selectHotel(2);
        Search_Hotel_Page.selectNumberOfRooms(1);
        Search_Hotel_Page.enterCheckInDate("20/7/25");
        Search_Hotel_Page.enterCheckOutDate("22/7/25");
        Search_Hotel_Page.clickSearch();
        BaseClass.closeApplication();

    }
/*
    @Test(priority = 6)
    public void SearchWith_Valid() {

        BaseClass.openApplication();
        LoginPage.login("Arsh8072","arsh8072");
        Search_Hotel_Page.selectlocation(1);
        Search_Hotel_Page.selectHotel(2);
        Search_Hotel_Page.selectNumberOfRooms(1);
        Search_Hotel_Page.enterCheckInDate("21/7/25");
        Search_Hotel_Page.enterCheckOutDate("22/7/25");
        Search_Hotel_Page.setResetButton();
        BaseClass.closeApplication();

    }

 */

@Test(priority = 7)
    public static void SearchHotelLink(){

        BaseClass.openApplication();
        LoginPage.login("Arsh8072","arsh8072");
        Search_Hotel_Page.SearchHtl();
        BaseClass.closeApplication();

    }

    @Test(priority = 8)
    public static void BookedItinearylLink(){

        BaseClass.openApplication();
        LoginPage.login("Arsh8072","arsh8072");
        Search_Hotel_Page.BookedItn();
        BaseClass.closeApplication();

    }

    @Test(priority = 9)
    public static void ChangePasswordlLink(){

        BaseClass.openApplication();
        LoginPage.login("Arsh8072","arsh8072");
        Search_Hotel_Page.ChangePassword();
        BaseClass.closeApplication();

    }

    @Test(priority = 10)
    public static void LogOutlLink(){

        BaseClass.openApplication();
        LoginPage.login("Arsh8072","arsh8072");
        Search_Hotel_Page.Logout();
        BaseClass.closeApplication();

    }


}

