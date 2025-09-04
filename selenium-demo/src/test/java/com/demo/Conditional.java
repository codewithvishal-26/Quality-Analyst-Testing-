package com.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Conditional {
   
    @Test


public class ElementStatusCheck {

    @Test
    public void checkElementStatus() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.nopcommerce.com/register"); // Page with radio buttons
        driver.manage().window().maximize();

        // 1. isDisplayed() - check if logo is visible
        WebElement logo = driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
        System.out.println("Is logo displayed? " + logo.isDisplayed());

        // 2. isEnabled() - check if register button is enabled
        WebElement registerButton = driver.findElement(By.id("register-button"));
        System.out.println("Is Register button enabled? " + registerButton.isEnabled());

        // 3. isSelected() - check radio buttons
        WebElement male_rd = driver.findElement(By.id("gender-male"));
        WebElement female_rd = driver.findElement(By.id("gender-female"));

        System.out.println("Is male selected? " + male_rd.isSelected());
        System.out.println("Is female selected? " + female_rd.isSelected());

        // Click male radio button and check again
        male_rd.click();
        System.out.println("After clicking Male: ");
        System.out.println("Is male selected? " + male_rd.isSelected());
        System.out.println("Is female selected? " + female_rd.isSelected());

        driver.close();
    }
}
}

