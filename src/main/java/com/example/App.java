package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

// ✅ ADD THIS
import io.github.bonigarcia.wdm.WebDriverManager;

public class App 
{
    public static void main(String[] args) throws InterruptedException
    {
        // ✅ Automatically handles ChromeDriver
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();

        // ✅ REQUIRED for Jenkins/Linux
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        WebDriver driver = new ChromeDriver(options);

        driver.get("https://automationexercise.com/products");

        driver.findElement(By.id("search_product")).sendKeys("blue top");
        driver.findElement(By.id("submit_search")).click();

        Thread.sleep(2000);

        // ✅ Helps verify execution in logs
        System.out.println("Page Title: " + driver.getTitle());

        driver.quit();
    }
}
