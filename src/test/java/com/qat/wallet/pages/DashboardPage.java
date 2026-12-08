package com.qat.wallet.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DashboardPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By welcome = By.cssSelector("[data-testid='welcome']");
    private final By balance = By.cssSelector("[data-testid='balance']");
    private final By recipient = By.cssSelector("[data-testid='recipient']");
    private final By amount = By.cssSelector("[data-testid='amount']");
    private final By transferButton = By.cssSelector("[data-testid='transfer-button']");
    private final By transferMsg = By.cssSelector("[data-testid='transfer-msg']");
    private final By logoutButton = By.cssSelector("[data-testid='logout-button']");
    private final By historyRows = By.cssSelector("[data-testid='history-row']");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String welcomeText() {
        wait.until(d -> !d.findElement(welcome).getText().isEmpty());
        return driver.findElement(welcome).getText();
    }

    public String balanceText(String expected) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(balance, expected));
        return driver.findElement(balance).getText();
    }

    public void transfer(String to, String amt) {
        driver.findElement(recipient).sendKeys(to);
        driver.findElement(amount).sendKeys(amt);
        driver.findElement(transferButton).click();
    }

    public String transferMessage() {
        wait.until(d -> !d.findElement(transferMsg).getText().isEmpty());
        return driver.findElement(transferMsg).getText();
    }

    public void logout() { driver.findElement(logoutButton).click(); }

    public int historyCount(int expected) {
        wait.until(d -> d.findElements(historyRows).size() == expected);
        return driver.findElements(historyRows).size();
    }

    public String firstHistoryRowText() { return driver.findElements(historyRows).get(0).getText(); }
}
