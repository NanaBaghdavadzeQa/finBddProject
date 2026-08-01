package org.example.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.example.driver.DriverManager;
import org.openqa.selenium.WebDriver;



public class Hooks {
    WebDriver driver;

    @Before("not @api")
    public void setup() {
        driver = DriverManager.getDriver();
        driver.manage().window().maximize();
    }


    @After("not @api")
    public void tearDown() {
       DriverManager.quitDriver();
    }
}
