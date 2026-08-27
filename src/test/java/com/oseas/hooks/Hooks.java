package com.oseas.hooks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

        private static WebDriver driver;

        @Before
        public void iniciaNavegador() {
                ChromeOptions options = new ChromeOptions();
                if ("true".equalsIgnoreCase(System.getenv("CI"))) {
                        options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage",
                                        "--window-size=1920,1080");
                }
                driver = new ChromeDriver(options);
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
