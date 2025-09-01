package LinkExtraction;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class extractingLinks {
    WebDriver driver;

    By usernameField = By.cssSelector("input.p-inputtext[autocomplete='email']");
    By passwordField = By.cssSelector("input.p-inputtext[type='password']");
    By loginButton   = By.cssSelector("button[type='submit']");

    By tenantButton = By.xpath("/html/body/app-root/app-layout-tenant/section/div[2]/app-tenant-listing/div/div[2]/div[2]/div/div[2]/hb-button/button/span");

    @BeforeClass
    public void setUp() {
        // Set path to chromedriver
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void extractAllLinks() throws InterruptedException {
        // Open the target website
        driver.get("https://pay360.hostbooks.in");

        driver.findElement(usernameField).sendKeys("karan.sharma@hostbooks.com");
        driver.findElement(passwordField).sendKeys("Abc@12345");
        driver.findElement(loginButton).click();

        Thread.sleep(2000);

        WebElement tenantBtn = driver.findElement(tenantButton);
        tenantBtn.click();

        // Wait for tenant module page to load
        Thread.sleep(3000);


        // Find all <a> tags
        List<WebElement> links = driver.findElements(By.tagName("a"));

        // To avoid duplicates, use a Set
        Set<String> uniqueLinks = new HashSet<>();

        for (WebElement link : links) {
            String url = link.getAttribute("href");
            if (url != null && !url.trim().isEmpty()) {
                uniqueLinks.add(url);
            }
        }

        // Print all unique links
        System.out.println("----- All Links Found -----");
        for (String url : uniqueLinks) {
            System.out.println(url);
        }

    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
