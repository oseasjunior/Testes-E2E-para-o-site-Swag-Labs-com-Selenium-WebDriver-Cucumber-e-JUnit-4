package com.oseas.hooks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

        private static WebDriver driver;

        @Before
        public void iniciaNavegador() {
                driver = new ChromeDriver();
                driver.manage().window().maximize();
        }

        @After
        public void fechaNavegador() {
                if (driver != null) {
                        driver.quit();
                }
        }

        public static WebDriver getDriver() {
                return driver;
        }

}
