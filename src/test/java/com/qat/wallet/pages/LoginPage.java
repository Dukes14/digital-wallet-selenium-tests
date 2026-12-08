package com.qat.wallet.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By username = By.cssSelector("[data-testid='username']");
    private final By password = By.cssSelector("[data-testid='password']");
    private final By loginButton = By.cssSelector("[data-testid='login-button']");
    private final By error = By.cssSelector("[data-testid='login-error']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public LoginPage open(String baseUrl) { driver.get(baseUrl + "/index.html"); return this; }

    public void login(String user, String pass) {
        driver.findElement(username).clear();
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginButton).click();
    }

    public String errorText() {
        wait.until(d -> !d.findElement(error).getText().isEmpty());
        return driver.findElement(error).getText();
    }
}
