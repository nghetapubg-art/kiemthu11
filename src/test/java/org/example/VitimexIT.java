package org.example;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static org.openqa.selenium.support.ui.ExpectedConditions.*;

class VitimexIT {
    private static final String SITE = "https://vitimex.com.vn/account/";

    @Test
    void dangKyVaDangNhapLai() {
        String email = System.getenv("VITIMEX_EMAIL");
        String password = System.getenv("VITIMEX_PASSWORD");
        if (email == null || email.isBlank() || password == null || password.isBlank())
            throw new IllegalArgumentException("Thiếu VITIMEX_EMAIL hoặc VITIMEX_PASSWORD");

        WebDriver driver = new ChromeDriver();
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(120));
            By logout = By.cssSelector("a[href*='/account/logout']");
            driver.get(SITE + "register?cu=1");
            wait.until(visibilityOfElementLocated(By.id("last_name"))).sendKeys("Nguyen");
            driver.findElement(By.id("first_name")).sendKeys("An");
            driver.findElement(By.id("email")).sendKeys(email);
            driver.findElement(By.id("password")).sendKeys(password);
            guiForm(wait, "#create_customer");
            wait.until(presenceOfElementLocated(logout));

            driver.get(SITE + "logout");
            wait.until(invisibilityOfElementLocated(logout));
            driver.get(SITE + "login?cu=1");
            wait.until(visibilityOfElementLocated(By.id("customer_email"))).sendKeys(email);
            driver.findElement(By.id("customer_password")).sendKeys(password);
            guiForm(wait, "#customer_login");
            wait.until(presenceOfElementLocated(logout));
        } finally {
            driver.quit();
        }
    }

    private void guiForm(WebDriverWait wait, String form) {
        By token = By.cssSelector(form + " input[name='g-recaptcha-response']");
        wait.until(d -> d.findElements(token).isEmpty()
                || !d.findElement(token).getDomProperty("value").isBlank());
        wait.until(elementToBeClickable(By.cssSelector(form + " [type=submit]"))).click();
    }
}
