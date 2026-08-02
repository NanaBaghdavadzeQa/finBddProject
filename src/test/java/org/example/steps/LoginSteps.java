package org.example.steps;


import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.driver.DriverManager;
import org.example.utils.ConfigReader;
import org.example.utils.Utils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;


public class LoginSteps {
    WebDriver driver;
    Utils utils;

    public LoginSteps() {
        driver = DriverManager.getDriver();
        utils = new Utils(driver);
    }


    @Given("the homepage is opened")
    public void theHomepageIsOpened() {
        driver.get(ConfigReader.get("base.url"));
        closeCookiePopupIfPresent();
        closeNewsletterPopupIfPresent();
        //closeNewPromoPopupIfPresent();

    }


    @When("the user clicks on the Login button in the top right corner")
    public void theUserClicksOnTheLoginButtonInTheTopRightCorner() {
        WebElement loginButtonElement = driver.findElement(By.cssSelector("div[data-cy='open_sign_in']"));
        loginButtonElement.click();

    }

    @And("the user enters valid phone number {string} and password {string}")
    public void theUserEntersValidPhoneNumberAndPassword(String phoneNumber, String password) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getLong("wait")));
        WebElement phoneField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("app-new-input[formcontrolname='email'] input"))
        );
        WebElement passwordField = driver.findElement(By.cssSelector("app-new-input[formcontrolname='password'] input"));
        utils.clearAndSendKeys(phoneField, phoneNumber);
        utils.clearAndSendKeys(passwordField, password);
    }


    @And("the user clicks the login button")
    public void theUserClicksTheLoginButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getLong("wait")));
        WebElement loginButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[.//span[normalize-space(text())='შესვლა']]")));
        loginButton.click();
    }



    @Then("the user should be redirected to the homepage")
    public void theUserShouldBeRedirectedToTheHomepage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getLong("wait")));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//h3[normalize-space(text())='ავტორიზაცია']")));
        boolean isLoginFormClosed = driver.findElements(By.xpath("//h3[normalize-space(text())='ავტორიზაცია']")).isEmpty();
        Assert.assertTrue(isLoginFormClosed);
    }



    /**
     * Closes the newsletter subscription popup if it appears on the page.
     * If the popup does not appear within the configured wait time,
     * the exception is silently ignored since the popup is optional.
     */
    private void closeNewsletterPopupIfPresent() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getLong("wait")));
            WebElement closeButton = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.cssSelector("button.klaviyo-close-form"))
            );
            closeButton.click();
        } catch (Exception e) {


        }
    }


    /**
     * Closes the cookie consent popup if it appears on the page.
     * If the popup does not appear within the configured wait time,
     * the exception is silently ignored since the popup is optional.
     */
    private void closeCookiePopupIfPresent() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getLong("cookiePopupWait")));
            WebElement cookieButton = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space(text())='დადასტურება']"))
            );
            cookieButton.click();
        } catch (Exception e) {

        }
    }


    /*
    private void closeNewPromoPopupIfPresent() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getLong("promoPopupWait")));
            WebElement closeButton = wait.until(
                    ExpectedConditions.elementToBeClickable(By.cssSelector("app-notification-popup i._x_icon-remove")));
            closeButton.click();
        } catch (Exception e) {

        }
    }

     */


    @Then("the user should see an error message")
    public void theUserShouldSeeAnErrorMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getLong("wait")));
        WebElement errorMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("app-sign-in-page div._x_bg-red span")));
        Assert.assertTrue(errorMessage.isDisplayed());
    }

    @And("the user enters valid credentials")
    public void theUserEntersValidCredentials() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getLong("wait")));
        WebElement phoneField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("app-new-input[formcontrolname='email'] input"))
        );
        WebElement passwordField = driver.findElement(By.cssSelector("app-new-input[formcontrolname='password'] input"));
        utils.clearAndSendKeys(phoneField, ConfigReader.get("user.phone"));
        utils.clearAndSendKeys(passwordField, ConfigReader.get("user.pass"));

    }
}
