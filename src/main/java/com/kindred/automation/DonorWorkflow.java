
package com.kindred.automation;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.Alert;

public class DonorWorkflow {

    public static void main(String[] args) throws InterruptedException {

        // 1. Launch Chrome browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Wait for elements
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(20)
        );

        // 2. Open Google
        driver.get("https://www.google.com");
        Thread.sleep(2000);

        // 3. Open Kindred website
        driver.get("http://localhost:5173/");
        Thread.sleep(2000);

        System.out.println("Kindred website opened.");

        // 4. Scroll down using JavaScriptExecutor
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollBy(0,500)");
        Thread.sleep(1500);

        js.executeScript("window.scrollBy(0,500)");
        Thread.sleep(1500);

        js.executeScript("window.scrollTo(0,0)");
        Thread.sleep(1500);

        
        Thread.sleep(1000);

        
     // 5. Language Dropdown Selection

        WebElement languageDropdown = driver.findElement(
            By.className("lang")
        );

        // Click dropdown
        languageDropdown.click();
        Thread.sleep(1500);

        // Select Hindi
        driver.findElement(
            By.xpath("//option[normalize-space()='हिन्दी']")
        ).click();

        System.out.println("Hindi selected.");
        Thread.sleep(2000);

        // Open dropdown again
        languageDropdown.click();
        Thread.sleep(1000);

        // Select Bengali
        driver.findElement(
            By.xpath("//option[normalize-space()='বাংলা']")
        ).click();

        System.out.println("Bengali selected.");
        Thread.sleep(2000);

        // Open dropdown again
        languageDropdown.click();
        Thread.sleep(1000);

        // Select English
        driver.findElement(
            By.xpath("//option[normalize-space()='English']")
        ).click();

        System.out.println("English selected.");
        Thread.sleep(2000);
        
    
        
        // 6. Go to Dashboard
        driver.findElement(
            By.xpath("//*[self::a or self::button][normalize-space()='Go to Dashboard']")
        ).click();

        Thread.sleep(3000);
        
     // 7. Select Donor role
        driver.findElement(By.className("donor")).click();

        Thread.sleep(1000);
        
     
       
        // 8. Donor Login
        driver.findElement(
            By.cssSelector("input[placeholder='you@example.com']")
        ).sendKeys("Dolly15@gmail.com");

        driver.findElement(
            By.cssSelector("input[type='password']")
        ).sendKeys("Dolly@123");

        Thread.sleep(1500);

        driver.findElement(By.className("auth-btn")).click();

        wait.until(ExpectedConditions.urlContains("/donor"));

        Thread.sleep(3000);

        System.out.println("Donor login successful.");

        // 9. Visit donor dashboard pages
        driver.findElement(By.linkText("Overview")).click();
        Thread.sleep(2000);

        driver.findElement(By.linkText("Scan Items")).click();
        Thread.sleep(2000);

        driver.findElement(By.linkText("Matches")).click();
        Thread.sleep(2000);

        driver.findElement(By.linkText("Donations")).click();
        Thread.sleep(1500);

        driver.findElement(By.linkText("Pickup")).click();
        Thread.sleep(2000);

        driver.findElement(By.linkText("Profile")).click();
        Thread.sleep(2000);

        // 10. Update donor profile city
        WebElement city = driver.findElement(
            By.xpath("//label[text()='City']/following-sibling::input")
        );

        city.clear();
        Thread.sleep(1000);
        city.sendKeys("Bhopal");

        Thread.sleep(1500);

        driver.findElement(
            By.xpath("//button[normalize-space()='Save changes']")
        ).click();

        Thread.sleep(2000);

        System.out.println("Donor profile updated.");

        // 11. Open Scan Items page
        driver.findElement(By.linkText("Scan Items")).click();

        Thread.sleep(2000);

        // Replace this with the actual image path on your computer
        System.out.println("Please select your donation image manually.");

        Thread.sleep(15000);

        System.out.println("Image selection completed.");

        Thread.sleep(3000);

        System.out.println("Donation image uploaded.");

        // 13. Detect donation items
        driver.findElement(
            By.xpath("//button[normalize-space()='Detect items']")
        ).click();

        Thread.sleep(4000);

        // Display detected items
        WebElement detectedItems = driver.findElement(
            By.className("cart")
        );

        System.out.println("Detected Items:");
        System.out.println(detectedItems.getText());

        // 14. Remove Long Skirt if detected
        List<WebElement> removeButton = driver.findElements(
            By.xpath(
                "//div[contains(@class,'cart-row')]"
                + "[.//strong[normalize-space()='Long Skirt']]"
                + "//button[normalize-space()='Remove']"
            )
        );

        if (removeButton.size() > 0) {
            removeButton.get(0).click();
            System.out.println("Long Skirt removed.");
            Thread.sleep(1500);
        }

     // 15. Submit Donation

        

        WebElement submitButton = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(normalize-space(), 'Submit donation')]")
            )
        );

        submitButton.click();

        Thread.sleep(2000);

       
        // 16. Handle JavaScript alert
        Alert alert = wait.until(
            ExpectedConditions.alertIsPresent()
        );

        System.out.println("Donation Confirmation:");
        System.out.println(alert.getText());

        alert.accept();
        Thread.sleep(2000);

        System.out.println("Donation submitted successfully.");

        // 17. Logout
        driver.findElement(
            By.xpath(
                "//*[self::button or self::a][normalize-space()='Log out']"
            )
        ).click();

        Thread.sleep(2000);

        System.out.println("Donor workflow completed.");
        

     // Start NGO workflow
     NgoWorkflow ngo = new NgoWorkflow();
     ngo.run(driver);

     // Start Admin workflow
     AdminWorkflow admin = new AdminWorkflow();
     admin.run(driver);

     // Close browser after all workflows
     driver.quit();


        // Browser will remain open for observation.
        // We will close it after connecting all three classes.
    }
}
