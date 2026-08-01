package org.example.steps;




import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.driver.DriverManager;
import org.example.utils.ConfigReader;
import org.example.utils.Utils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;


public class ProductSteps {
    WebDriver driver;
    Utils utils;

    public ProductSteps() {
        driver = DriverManager.getDriver();
        utils = new Utils(driver);
    }


    @When("the user searches for the product")
    public void theUserSearchesForTheProduct() {
        WebElement searchInput = driver.findElement(By.cssSelector("input[data-cy='search_input']"));
        searchInput.click();
        searchInput.sendKeys(ConfigReader.get("search.product"));
        searchInput.sendKeys(Keys.ENTER);
    }


    @Then("the search results should be displayed below")
    public void theSearchResultsShouldBeDisplayedBelow() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getLong("wait")));
        List<WebElement> productCards = wait.until(
                ExpectedConditions.numberOfElementsToBeMoreThan(By.tagName("app-product-card"), 0));
        Assert.assertTrue(productCards.size() > 0);
    }



    @And("the user adds the first product to the cart")
    public void theUserAddsTheFirstProductToTheCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getLong("wait")));

        WebElement addToCartButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("app-product-card button[data-cy='add_to_basket']")));

        addToCartButton.click();
    }


    @Then("the product should be added to the cart with correct quantity")
    public void theProductShouldBeAddedToTheCartWithCorrectQuantity() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getLong("wait")));

        WebElement cartIcon = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector("a[data-cy='visit_basket_page']")));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", cartIcon);

        wait.until(ExpectedConditions.urlContains("basket"));

        List<WebElement> productLinks = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.cssSelector("app-wishlist-basket-product-card a[aria-label='visit to product page']"))
        );
        Assert.assertTrue(productLinks.size() > 0, "No product found in cart");

        String expectedProduct = ConfigReader.get("search.product");
        boolean found = productLinks.stream()
                .anyMatch(el -> el.getText().contains(expectedProduct));
        Assert.assertTrue(found, "Expected product not found in cart: " + expectedProduct);

        List<WebElement> quantityInputs = driver.findElements(By.cssSelector("input[data-cy='count_input']"));
        Assert.assertTrue(quantityInputs.size() > 0, "Quantity input not found");
        Assert.assertEquals(quantityInputs.get(0).getAttribute("value"), ConfigReader.get("expected.quantity"));
    }



    @When("the user selects a category from the menu")
    public void theUserSelectsACategoryFromTheMenu() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getLong("wait")));

        WebElement categoriesButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-cy='open_categories']")));
        categoriesButton.click();

        WebElement specificCategory = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@href, '/catalog/teqnika')]//span")));
        specificCategory.click();
    }


    @Then("the products of the category should be displayed")
    public void theProductsOfTheCategoryShouldBeDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getLong("wait")));

        boolean isUrlCorrect = wait.until(ExpectedConditions.urlContains("teqnika"));

        Assert.assertTrue(isUrlCorrect);
    }
}
