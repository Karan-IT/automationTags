package tagName;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

public class tagNames {
//    WebDriver driver;
//
//    private static By usernameField = By.cssSelector("input.p-inputtext[autocomplete='email']");
//    private static By passwordField = By.cssSelector("input.p-inputtext[type='password']");
//    private static By loginButton   = By.cssSelector("button[type='submit']");
//
//    @BeforeClass
//    public void setUp() {
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
////        driver.get(url);
//    }
//
//    @Test(priority = 0)
//    public void loginTest() {
//        // Update the locators as per your page
////        driver.findElement(By.id("email")).sendKeys(username);
////        driver.findElement(By.id("password")).sendKeys(password);
//        driver.findElement(By.id("loginBtn")).click(); // Change to correct login button locator
//        System.out.println("Login attempted with given credentials.");
//    }
//
//    @Test(priority = 1)
//    public void extractLabels() {
//        List<WebElement> labels = driver.findElements(By.tagName("label"));
//        for (WebElement label : labels) {
//            System.out.println("Label: " + label.getText());
//        }
//    }
//
//    @Test(priority = 2)
//    public void extractInputs() {
//        List<WebElement> inputs = driver.findElements(By.xpath("//input | //select | //textarea"));
//        for (WebElement input : inputs) {
//            System.out.println("Input: tag=" + input.getTagName() +
//                    " name=" + input.getAttribute("name") +
//                    " id=" + input.getAttribute("id") +
//                    " placeholder=" + input.getAttribute("placeholder"));
//        }
//    }
//
//    @Test(priority = 3)
//    public void extractButtons() {
//        List<WebElement> buttons = driver.findElements(By.xpath("//button | //input[@type='submit'] | //input[@type='button']"));
//        for (WebElement button : buttons) {
//            System.out.println("Button: text=" + button.getText() +
//                    " value=" + button.getAttribute("value"));
//        }
//    }
//
//    @AfterClass
//    public void tearDown() {
//        if (driver != null) {
//            driver.quit();
//        }
//    }
}
