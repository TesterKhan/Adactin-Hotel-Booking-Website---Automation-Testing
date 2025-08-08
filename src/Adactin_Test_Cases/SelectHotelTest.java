package Adactin_Test_Cases;

import Adactin_Base.BaseClass;
import Adactin_Pages.LoginPage;
import Adactin_Pages.Search_Hotel_Page;
import Adactin_Pages.Select_Hotel_Page;
import org.testng.annotations.Test;

public class SelectHotelTest {
    /*
    @Test(priority = 1)
    public static void BookedItinearylLink(){

        BaseClass.openApplication();
        LoginPage.login("Arsh8072","arsh8072");
        Search_Hotel_Page.BookedItn();
        BaseClass.closeApplication();
    }

    @Test(priority = 2)
    public static void ChangePasswordlLink(){

        BaseClass.openApplication();
        LoginPage.login("Arsh8072","arsh8072");
        Search_Hotel_Page.ChangePassword();
        BaseClass.closeApplication();
    }
    @Test(priority = 3)
    public static void LogOutlLink(){

        BaseClass.openApplication();
        LoginPage.login("Arsh8072","arsh8072");
        Search_Hotel_Page.Logout();
        BaseClass.closeApplication();
    }

     */

   /*
    @Test(priority = 4)
    public static void SelectHotel(){
        BaseClass.openApplication();
        LoginPage.login("Arsh8072","arsh8072");
        Search_Hotel_Page.selectlocation(1);
        Search_Hotel_Page.selectHotel(2);
        Search_Hotel_Page.selectNumberOfRooms(1);
        Search_Hotel_Page.enterCheckInDate("21/7/25");
        Search_Hotel_Page.enterCheckOutDate("22/7/25");
        Search_Hotel_Page.clickSearch();
        Select_Hotel_Page.selectHotel();



    }

    */

    /*
    @Test(priority = 5)
    public static void CancelBtn(){
        BaseClass.openApplication();
        LoginPage.login("Arsh8072","arsh8072");
        Search_Hotel_Page.selectlocation(1);
        Search_Hotel_Page.selectHotel(2);
        Search_Hotel_Page.selectNumberOfRooms(1);
        Search_Hotel_Page.enterCheckInDate("21/7/25");
        Search_Hotel_Page.enterCheckOutDate("22/7/25");
        Search_Hotel_Page.clickSearch();
        Select_Hotel_Page.Cancel();

    }

     */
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
        Select_Hotel_Page.Username();
    }


}
