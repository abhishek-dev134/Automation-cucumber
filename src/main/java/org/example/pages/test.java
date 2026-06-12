package org.example.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

    public class LoginTest {

        public static void main(String[] args) {

            // Set ChromeDriver path
            System.setProperty("webdriver.chrome.driver",
                    "C:\\Drivers\\chromedriver.exe");

            // Launch browser
            WebDriver driver = new ChromeDriver();

            // Open website
            driver.get("https://example.com/login");

            // Maximize window
            driver.manage().window().maximize();

            // Find username field and enter username
            WebElement username =
                    driver.findElement(By.id("username"));
            username.sendKeys("myUsername");

            // Find password field and enter password
            WebElement password =
                    driver.findElement(By.id("password"));
            password.sendKeys("myPassword");

            // Click login button
            WebElement loginBtn =
                    driver.findElement(By.id("loginButton"));
            loginBtn.click();

            // Print success message
            System.out.println("Login test executed");

            // Close browser
            driver.quit();
        }
    }
}
