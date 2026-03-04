package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SampleTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    // Test Case 1
    @Test
    public void openGoogle() {
        driver.get("https://www.google.com");
        Assert.assertTrue(driver.getTitle().contains("Google"));
        System.out.println("Google Test Passed");
    }

    // Test Case 2
    @Test
    public void openBing() {
        driver.get("https://www.bing.com");
        String title = driver.getTitle();
        System.out.println("Bing Page Title: " + title);
        Assert.assertTrue(title.toLowerCase().contains("bing"));
        System.out.println("Bing Test Passed");
    }

    // Test Case 3
    @Test
    public void openWikipedia() {
        driver.get("https://www.wikipedia.org");
        Assert.assertTrue(driver.getTitle().contains("Wikipedia"));
        System.out.println("Wikipedia Test Passed");
    }

    // Test Case 4
    @Test
    public void openFacebook() {
        driver.get("https://www.facebook.com");
        Assert.assertTrue(driver.getTitle().contains("Facebook"));
        System.out.println("Facebook Test Passed");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}