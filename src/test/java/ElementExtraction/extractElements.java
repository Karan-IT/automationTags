package ElementExtraction;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

public class extractElements {
    WebDriver driver;

    // Xpath for tenant listing button
    By tenantButton = By.xpath("/html/body/app-root/app-layout-tenant/section/div[2]/app-tenant-listing/div/div[2]/div[2]/div/div[2]/hb-button/button/span");

    // All Payroll module URLs
    String[] urls = {
            "https://pay360.hostbooks.in/payroll/settings/"
//            "https://pay360.hostbooks.in/payroll/employee/edit-personal-detail/aaa94c1f-327a-46d9-a483-d8f851d0de19?editFlag=true"
//            "https://pay360.hostbooks.in/payroll/employee/view-employee/928631e1-7f46-44a2-8c92-669e686cf3fb?activeTab=Personal%20Details",
//            "https://pay360.hostbooks.in/payroll/employee/view-employee/928631e1-7f46-44a2-8c92-669e686cf3fb?activeTab=Company%20Details",
//            "https://pay360.hostbooks.in/payroll/employee/view-employee/928631e1-7f46-44a2-8c92-669e686cf3fb?activeTab=Financial%20Details",
//            "https://pay360.hostbooks.in/payroll/employee/view-employee/928631e1-7f46-44a2-8c92-669e686cf3fb?activeTab=Documents",
//            "https://pay360.hostbooks.in/payroll/employee/view-employee/928631e1-7f46-44a2-8c92-669e686cf3fb?activeTab=Work%20Experiences"
//            "https://pay360.hostbooks.in/payroll/organization/reports",
//            "https://pay360.hostbooks.in/payroll/final-settlement",
//            "https://pay360.hostbooks.in/payroll/loan",
//            "https://pay360.hostbooks.in/payroll/hb-apps",
//            "https://pay360.hostbooks.in/payroll/leave/leave-management?tabHeader=BALANCE",
//            "https://pay360.hostbooks.in/payroll/my-team",
//            "https://pay360.hostbooks.in/payroll/organization/offboarding",
//            "https://pay360.hostbooks.in/payroll/pay-run/pay-run-list",
//            "https://pay360.hostbooks.in/payroll/leave/leave-management",
//            "https://pay360.hostbooks.in/payroll/organization/organization-tree",
//            "https://pay360.hostbooks.in/payroll/home",
//            "https://pay360.hostbooks.in/payroll/organization/employee-directory",
//            "https://pay360.hostbooks.in/payroll/attendance-management",
//            "https://pay360.hostbooks.in/payroll/employee/employee-listing",
//            "https://pay360.hostbooks.in/payroll/attendance-management/attendance-review-list",
//            "https://pay360.hostbooks.in/payroll/salary/reimburisement-claim-list",
//            "https://pay360.hostbooks.in/payroll/salary/salary-detail"
    };

    @BeforeClass
    public void setUp() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Step 1: Login
        driver.get("https://pay360.hostbooks.in/login");
        driver.findElement(By.cssSelector("input.p-inputtext[autocomplete='email']")).sendKeys("karan.sharma@hostbooks.com");
        driver.findElement(By.cssSelector("input.p-inputtext[type='password']")).sendKeys("Abc@12345");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Thread.sleep(4000);

//        Step 2: Click Tenant Listing button
        driver.findElement(tenantButton).click();
        Thread.sleep(3000);
    }

    @Test
    public void extractElementsFromPages() throws InterruptedException {
        // Step 3: Now loop through all payroll module links
        for (String url : urls) {
            driver.get(url);
            Thread.sleep(3000);

            System.out.println("======== Extracting elements from: " + url + " ========");

            // Labels
            List<WebElement> labels = driver.findElements(By.tagName("label"));
            for (WebElement label : labels) {
                System.out.println("Label: " + label.getText());
            }

            // Inputs
            List<WebElement> inputs = driver.findElements(By.xpath("//input | //textarea"));
            for (WebElement input : inputs) {
                System.out.println("Input -> name: " + input.getAttribute("name")
                        + ", type: " + input.getAttribute("type")
                        + ", placeholder: " + input.getAttribute("placeholder"));
            }

            // Buttons
            List<WebElement> buttons = driver.findElements(By.tagName("button"));
            for (WebElement button : buttons) {
                System.out.println("Button: " + button.getText());
            }

            // Dropdowns
            List<WebElement> dropdowns = driver.findElements(By.tagName("select"));
            for (WebElement dropdown : dropdowns) {
                System.out.println("Dropdown -> name: " + dropdown.getAttribute("name")
                        + ", id: " + dropdown.getAttribute("id"));
            }

            System.out.println("============================================");
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
