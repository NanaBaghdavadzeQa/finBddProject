package org.example.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.example.driver.DriverManager;
import org.example.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class RegistrationSteps {
    WebDriver driver;

    public RegistrationSteps() {
        driver = DriverManager.getDriver();
    }

    @And("the user clicks on the registration tab")
    public void theUserClicksOnTheRegistrationTab() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getLong("wait")));
        WebElement registrationLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space(text())='დარეგისტრირდი']")));
        registrationLink.click();

    }

    @And("the user clicks the continue button without entering any data")
    public void theUserClicksTheContinueButtonWithoutEnteringAnyData() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getLong("wait")));
        WebElement continueButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[.//span[normalize-space(text())='გაგრძელება']]")));
        continueButton.click();

    }

    @Then("the user should see a mandatory field validation message")
    public void theUserShouldSeeAMandatoryFieldValidationMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getLong("wait")));
        WebElement validationMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[normalize-space(text())='სავალდებულო ველი']")));
        String expectedMessage = "სავალდებულო ველი";
        String actualMessage = validationMessage.getText();
        Assert.assertEquals(actualMessage, expectedMessage);

    }
}
