package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class testp {

    system.setproperty ("webdriver.chrome.driver",
            "C:\\Drivers\\chromedriver.exe")

    WebDriver driver = new ChromeDriver();

    driver.get ("www.google .com ")


    WebElement username = driver .findElement(By.id(" username")
            username .sendKeys(" my username ");

    WebElement username = driver .findElement(By.id(" username")
            username .sendKeys(" my username ");


    WebElement username = driver .findElement(By.id(" username")
            username .sendKeys(" my username ");


    System.out.println("Login test executed");
thread .sleep (30)

        driver.switchto().frame("mainpanel")
    // Close browser
            driver.quit();
