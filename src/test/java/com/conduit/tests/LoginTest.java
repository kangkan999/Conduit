package com.conduit.tests;

import com.conduit.base.BaseTest;
import com.conduit.pages.HomePage;
import com.conduit.pages.LoginPage;
import com.conduit.utils.ConfigReader;
import org.testng.annotations.*;
import static org.testng.Assert.assertTrue;

public class LoginTest extends BaseTest {

    @Test
    public void loginValidTest() {
        HomePage home = new HomePage(driver);
        home.clickSignIn();

        LoginPage login = new LoginPage(driver);
        // Provide valid credentials in config or Excel. For demo, read from Excel login sheet
        String path = ConfigReader.get("testdata.path");
        com.conduit.utils.ExcelUtils excel = new com.conduit.utils.ExcelUtils(path);
        java.util.List<java.util.Map<String,String>> rows = excel.getData("Login");
        String email = rows.get(0).get("email");
        String password = rows.get(0).get("password");

        login.login(email, password);

        assertTrue(home.isUserLoggedIn(), "User should be logged in with valid credentials");
    }
}

