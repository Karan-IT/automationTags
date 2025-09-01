package handlingDropdowns;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.List;

public class dropdownElements {
    WebDriver driver;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();

        // Initialize the ChromeDriver
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void testDropdownElements() {
        driver.get("https://payroll.hostbooks.com/");

        driver.findElement(By.cssSelector("input.p-inputtext[autocomplete='email']")).sendKeys("gafayej852@konetas.com");

        // Enter password
        driver.findElement(By.cssSelector("input.p-inputtext[type='password']")).sendKeys("Abc@12345");

        // Click login button
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        // Wait for the page to load properly (you can replace this with WebDriverWait for better handling)
        try {
            Thread.sleep(2000); // You can replace this with WebDriverWait for better handling
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        WebElement tenantButton = driver.findElement(By.xpath("/html/body/app-root/app-layout-tenant/section/div[2]/app-tenant-listing/div/div[2]/div[1]/div/div[2]/hb-button/button/span"));
        tenantButton.click();

        try {
            Thread.sleep(2000); // Wait for the page to load (replace with WebDriverWait)
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        driver.get("https://payroll.hostbooks.com/payroll/employee/edit-personal-detail/02f4e5e0-bef1-430a-8125-61d88e6137d0?editFlag=true");


        try {
            Thread.sleep(1000); // Wait for 3 seconds
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        WebElement dropdownElement = driver.findElement(By.xpath("/html/body/app-root/app-layout-payroll/section/app-personal-detail/section/div[1]/div/div[1]/div/div[17]/hb-auto-complete/div/span/p-autocomplete/div/input"));

        // Interact with the dropdown element
        dropdownElement.click();  // This clicks the dropdown to reveal the options (if needed)

        // Locate the first element in the dropdown by its XPath
        WebElement firstDropdownOption = driver.findElement(By.xpath("/html/body/div[3]/div/div/ul/li[1]"));
        List<WebElement> dropdownOptions = driver.findElements(By.xpath("/html/body/div[3]/div/div/ul/li"));

        // Iterate through each dropdown option and print the name
        for (WebElement option : dropdownOptions) {
            System.out.println("Dropdown Option: " + option.getText());
        }

    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
