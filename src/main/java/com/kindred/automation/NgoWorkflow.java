
package com.kindred.automation;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class NgoWorkflow {

    public void run(WebDriver driver) throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        
        
        // NGO Login
        driver.get("http://localhost:5173/login?role=ngo");
        Thread.sleep(2000);

        driver.findElement(By.cssSelector("input[placeholder='you@example.com']"))
              .sendKeys("payalofficial882@gmail.com");

        driver.findElement(By.cssSelector("input[type='password']"))
              .sendKeys("Moksh@123");

        driver.findElement(By.cssSelector(".auth-btn")).click();

        wait.until(ExpectedConditions.urlContains("/ngo"));
        Thread.sleep(2000);

        // Visit every NGO section
        visitSection(driver, "Overview");
        visitSection(driver, "Demands");
        visitSection(driver, "Matches");
        visitSection(driver, "Donations");
        visitSection(driver, "Operations");
        visitSection(driver, "Staff");
        visitSection(driver, "Profile");

        // Logout
     // NGO Logout
        Thread.sleep(2000);

        WebElement logoutButton = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//*[self::button or self::a][contains(normalize-space(), 'Log out')]")
            )
        );

        logoutButton.click();

        Thread.sleep(3000);

        System.out.println("NGO Logout Successful");
    }

    

    public void visitSection(WebDriver driver, String section)
            throws InterruptedException {

        driver.findElement(By.linkText(section)).click();
        Thread.sleep(2000);

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
        Thread.sleep(1500);

        js.executeScript("window.scrollTo(0, 0);");
        Thread.sleep(1500);
    }
}
