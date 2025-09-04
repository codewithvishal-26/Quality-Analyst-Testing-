package com.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class XpathTest {

    @Test
    public void searchTShirtOnFlipkart() {
        // Setup ChromeDriver automatically
        WebDriverManager.chromedriver().setup();

        // Launch Chrome
        WebDriver driver = new ChromeDriver();

        // Open Flipkart
        driver.get("https://www.flipkart.com/");
        driver.manage().window().maximize();

        // Close login popup if it appears
        try {
            driver.findElement(By.xpath("//button[contains(text(),'✕')]")).click();
        } catch (Exception e) {
            System.out.println("No login popup appeared");
        }

        // Search for t-shirt
        driver.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More']"))
              .sendKeys("Puma Shoes");
    }
}
