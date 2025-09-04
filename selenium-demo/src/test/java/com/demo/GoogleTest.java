package com.demo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class GoogleTest {

    @Test
    public void openGoogle() {
        // Setup Chrome automatically
        WebDriverManager.chromedriver().setup();
        
        // Launch Chrome
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.flipkart.com");
        
        driver.manage().window().maximize();
        // driver.findElement(By.name("q")).sendKeys("Iphone");
        // driver.findElement(By.partialLinkText("Mobiles")).click();
        List<WebElement> links=driver.findElements(By.tagName("a"));
        System.out.println("total links" + links.size());

        for (WebElement link : links) {
            String linkText = link.getText();
            String linkHref = link.getAttribute("href");
            System.out.println("Text: " + linkText + " | URL: " + linkHref);
        }

        // Close browser
        // driver.quit();
    }
}
