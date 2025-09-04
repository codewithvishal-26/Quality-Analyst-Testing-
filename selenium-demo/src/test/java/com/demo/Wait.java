package com.demo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Wait {
    public static void main(String[] args) throws InterruptedException { // Add 'throws InterruptedException'
        
        WebDriver driver = new ChromeDriver();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000)); // Pause for 5 seconds

        driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Hello Vishal");
        driver.close();
    }
}
