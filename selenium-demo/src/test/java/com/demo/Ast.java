package com.demo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Ast {

    @Test
    public void openGoogle() {
        // Setup Chrome automatically
        WebDriverManager.chromedriver().setup();

        // Launch Chrome
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.demoblaze.com/index.html");

        driver.manage().window().maximize();

        List<WebElement> images = driver.findElements(By.tagName("img"));
        System.out.println("Total images: " + images.size());

        for (WebElement img : images) {
            System.out.println(img.getAttribute("src"));
        }

        // driver.close();

    }
}
