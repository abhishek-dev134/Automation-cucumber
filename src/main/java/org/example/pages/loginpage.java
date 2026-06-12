package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class loginpage {

    private WebDriver driver;

    // Locators (made final for immutability)
    private final By emailInput = By.name("email");
    private final By passwordInput = By.name("password");
    private final By loginButton = By.xpath("//input[@type='submit']");
    private final By forgotPasswordLink = By.linkText("Forgotten Password");
    private final By logoutLink = By.linkText("Logout");

    // Constructor
    public loginpage(WebDriver driver) {
        this.driver = driver;
    }

    // Generic reusable method (reduces code duplication)
    private WebElement getElement(By locator) {
        return driver.findElement(locator);
    }

    // Actions
    public loginpage enterEmail(String email) {
        getElement(emailInput).clear();
        getElement(emailInput).sendKeys(email);
        return this;
    }

    public loginpage enterPassword(String password) {
        getElement(passwordInput).clear();
        getElement(passwordInput).sendKeys(password);
        return this;
    }

    public void clickLoginButton() {
        getElement(loginButton).click();
    }

    public void clickForgotPasswordLink() {
        getElement(forgotPasswordLink).click();
    }

    public boolean isForgotPasswordLinkDisplayed() {
        return getElement(forgotPasswordLink).isDisplayed();
    }

    public boolean isLogoutLinkDisplayed() {
        return getElement(logoutLink).isDisplayed();
    }

    // Business Method (best practice)
    public void login(String email, String password) {
        enterEmail(email)
                .enterPassword(password);
        clickLoginButton();
    }

    public String getCurrentPageUrl() {
        return driver.getCurrentUrl();
    }
}}