package com.conduit.tests;

import com.conduit.base.BaseTest;
import com.conduit.pages.HomePage;
import com.conduit.pages.RegisterPage;
import com.conduit.utils.ExcelUtils;
import com.conduit.utils.ConfigReader;
import org.testng.annotations.*;

import java.util.List;
import java.util.Map;

import static org.testng.Assert.assertTrue;

public class SignupTest extends BaseTest {

    @Test(dataProvider = "signupData")
    public void signupTest(Map<String, String> row) {
        HomePage home = new HomePage(driver);
        home.clickSignUp();

        RegisterPage register = new RegisterPage(driver);
        register.enterUsername(row.get("username"));
        register.enterEmail(row.get("email"));
        register.enterPassword(row.get("password"));
        register.clickSignUp();

        // Expect to be logged in and username visible in nav
        assertTrue(home.isUserLoggedIn(), "User should be logged in after signup");
    }

    @DataProvider(name = "signupData")
    public Object[][] signupData() {
        String path = ConfigReader.get("testdata.path");
        ExcelUtils excel = new ExcelUtils(path);
        List<Map<String,String>> data = excel.getData("Signup");
        Object[][] out = new Object[data.size()][1];
        for (int i = 0; i < data.size(); i++) out[i][0] = data.get(i);
        return out;
    }
}

