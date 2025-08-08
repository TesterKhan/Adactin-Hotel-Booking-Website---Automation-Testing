package Adactin_Test_Cases;

import Adactin_Base.BaseClass;
import Adactin_Pages.LoginPage;
import org.testng.annotations.Test;

public class LoginPage_Test extends LoginPage {

    @Test(priority = 1)
    public static void valid() {
        BaseClass.openApplication();
        LoginPage.login("Arsh8072", "arsh8072");
        BaseClass.closeApplication();

    }

    @Test(priority = 2)
    public static void Invalid(){
        BaseClass.openApplication();
        LoginPage.login("aws741","wse7845");
        BaseClass.closeApplication();
    }


    @Test(priority = 3)
    public static void invalid_Username() {
        BaseClass.openApplication();
        LoginPage.login("ars8072", "arsh8072");

        /*
        Alert a = driver.switchTo().alert();
        String aText = a.getText();
        System.out.println("Alert says" +aText);
        */

        BaseClass.closeApplication();

    }

    @Test(priority = 4)
    public static void invalid_Password() {
        BaseClass.openApplication();
        LoginPage.login("ars8072", "arsh8072");

        /*
        Alert a = driver.switchTo().alert();
        String aText = a.getText();
        System.out.println("Alert says" +aText);
         */

        BaseClass.closeApplication();

    }

    @Test(priority = 5)
    public static void emptyfield() {
        BaseClass.openApplication();
        LoginPage.login("Arsh8072", "");

        /*
        Alert a = driver.switchTo().alert();
        String aText = a.getText();
        System.out.println("Alert says" +aText);
        */

        BaseClass.closeApplication();


    }

@Test(priority = 6)
    public static void emptyfield2() {
        BaseClass.openApplication();
        LoginPage.login("Arsh8072", "");

        /*
        Alert a = driver.switchTo().alert();
        String aText = a.getText();
        System.out.println("Alert says" +aText);
        */
        BaseClass.closeApplication();

    }

@Test(priority = 7)

    public static void verify(){
        BaseClass.openApplication();
        LoginPage.Verify();
        BaseClass.closeApplication();

    }


    @Test(priority = 8)
    public void verifyPasswordIsMasked() {
        // Adjust locator if needed
        BaseClass.openApplication();

//        LoginPage.masked();
//
//        String fieldType = passwordField.getAttribute("type");
//
//        // Check if field type is password
//        Assert.assertEquals(fieldType, "password", "Password field is not masked!");
//        System.out.println("Password field is correctly masked.");

        }



   @Test (priority = 9)
    public static void ForgotPassword(){
        BaseClass.openApplication();
        LoginPage.Link();
        BaseClass.closeApplication();
    }


    @Test (priority = 10)
    public static void NewUserRegiater(){
       BaseClass.openApplication();
       LoginPage.NewUserRegister();

       BaseClass.closeApplication();
    }

    @Test(priority = 11)

    public static void BuildSelection(){
       BaseClass.openApplication();
       LoginPage.BuildSelection();
       BaseClass.closeApplication();
    }

}





