
package com.kindred.automation;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebElement;

public class AdminWorkflow {

    public void run(WebDriver driver) throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Admin Login
        driver.get("http://localhost:5173/admin-login");
        Thread.sleep(2000);

        driver.findElement(By.cssSelector("input[type='email']"))
              .sendKeys("payalsuryawanshi76@gmail.com");

        // Enter your actual admin password here
        driver.findElement(By.cssSelector("input[type='password']"))
              .sendKeys("Payal@231075");

        driver.findElement(By.cssSelector(".auth-btn")).click();

        wait.until(ExpectedConditions.urlContains("/admin"));
        Thread.sleep(2000);

        // Visit every Admin section
        visitSection(driver, "Overview");
        visitSection(driver, "NGOs");
        visitSection(driver, "Donors");
        visitSection(driver, "Donations");
        visitSection(driver, "Demands");
        visitSection(driver, "Matches");

     // Admin Logout
        WebElement logoutButton = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//*[self::button or self::a][contains(normalize-space(), 'Log out')]")
            )
        );

        logoutButton.click();
        Thread.sleep(3000);

        System.out.println("Admin Logout Successful");
        
    }

    public void visitSection(WebDriver driver, String section)
            throws InterruptedException {

        driver.findElement(By.linkText(section)).click();
        Thread.sleep(2000);

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
        Thread.sleep(2000);

        js.executeScript("window.scrollTo(0, 0);");
        Thread.sleep(2000);
    }
}
