package com.qat.wallet.tests;

import com.qat.wallet.base.BaseTest;
import com.qat.wallet.pages.DashboardPage;
import com.qat.wallet.pages.LoginPage;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

/** Selenium (Java/TestNG) suite - the SOURCE framework for the Selenium-to-Playwright migration harness. TCnn maps to JIRA test cases. */
public class WalletTests extends BaseTest {

    @Test(groups = "smoke", description = "TC01 valid login shows dashboard and balance")
    public void tc01_validLogin() {
        new LoginPage(driver).open(BASE_URL).login("alice", "Password1!");
        DashboardPage dash = new DashboardPage(driver);
        Assert.assertEquals(dash.welcomeText(), "Alice Adams");
        Assert.assertEquals(dash.balanceText("$1000.00"), "$1000.00");
    }

    @Test(groups = "smoke", description = "TC02 invalid password shows error")
    public void tc02_invalidPassword() {
        LoginPage login = new LoginPage(driver).open(BASE_URL);
        login.login("alice", "wrong");
        Assert.assertEquals(login.errorText(), "Invalid username or password");
        Assert.assertTrue(driver.getCurrentUrl().contains("index.html"));
    }

    @Test(description = "TC03 transfer money updates balance")
    public void tc03_transfer() {
        new LoginPage(driver).open(BASE_URL).login("alice", "Password1!");
        DashboardPage dash = new DashboardPage(driver);
        dash.transfer("bob", "100");
        Assert.assertEquals(dash.transferMessage(), "Transfer successful");
        Assert.assertEquals(dash.balanceText("$900.00"), "$900.00");
    }

    @Test(description = "TC04 negative transfer amount is rejected")
    public void tc04_negativeTransfer() {
        new LoginPage(driver).open(BASE_URL).login("alice", "Password1!");
        DashboardPage dash = new DashboardPage(driver);
        dash.transfer("bob", "-50");
        Assert.assertEquals(dash.transferMessage(), "Amount must be greater than zero");
        Assert.assertEquals(dash.balanceText("$1000.00"), "$1000.00");
    }

    @Test(description = "TC05 history lists a completed transfer")
    public void tc05_history() {
        new LoginPage(driver).open(BASE_URL).login("bob", "Password2!");
        DashboardPage dash = new DashboardPage(driver);
        dash.transfer("carol", "25");
        Assert.assertEquals(dash.transferMessage(), "Transfer successful");
        Assert.assertEquals(dash.historyCount(1), 1);
        Assert.assertTrue(dash.firstHistoryRowText().contains("$25.00"));
    }

    @Test(description = "TC06 logout returns to login page")
    public void tc06_logout() {
        new LoginPage(driver).open(BASE_URL).login("alice", "Password1!");
        DashboardPage dash = new DashboardPage(driver);
        dash.welcomeText();
        dash.logout();
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(d -> d.getCurrentUrl().contains("index.html"));
        Assert.assertTrue(driver.getCurrentUrl().contains("index.html"));
    }

    @Test(description = "TC07 transfer above balance is rejected")
    public void tc07_insufficientFunds() {
        new LoginPage(driver).open(BASE_URL).login("carol", "Password3!");
        DashboardPage dash = new DashboardPage(driver);
        dash.transfer("alice", "300");
        Assert.assertEquals(dash.transferMessage(), "Insufficient funds");
        Assert.assertEquals(dash.balanceText("$250.00"), "$250.00");
    }

    @Test(description = "TC10 account locks after 3 failed logins")
    public void tc10_lockout() {
        LoginPage login = new LoginPage(driver).open(BASE_URL);
        for (int i = 0; i < 3; i++) {
            login.login("bob", "bad");
            login.errorText();
            driver.navigate().refresh();
        }
        login.login("bob", "Password2!");
        Assert.assertEquals(login.errorText(), "Account locked after 3 failed attempts");
    }
}
