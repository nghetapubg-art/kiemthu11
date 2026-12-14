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
            System.out.println("Đang đăng ký. Giữ Chrome mở và hoàn tất xác minh nếu có.");
            driver.get(SITE + "register?cu=1");
            wait.until(visibilityOfElementLocated(By.id("last_name"))).sendKeys("Nguyen");
            driver.findElement(By.id("first_name")).sendKeys("An");
            driver.findElement(By.id("email")).sendKeys(email);
            driver.findElement(By.id("password")).sendKeys(password);
            guiForm(wait, "#create_customer");
            if (choKetQua(wait, true)) {
                driver.get(SITE + "logout");
                wait.until(d -> d.findElements(LOGOUT).isEmpty());
            }
            System.out.println("Đang đăng nhập lại...");
            driver.get(SITE + "login?cu=1");
            wait.until(visibilityOfElementLocated(By.id("customer_email"))).sendKeys(email);
            driver.findElement(By.id("customer_password")).sendKeys(password);
            guiForm(wait, "#customer_login");
            choKetQua(wait, false);
            System.out.println("Đăng nhập thành công.");
        } catch (NoSuchSessionException | NoSuchWindowException e) {
            throw new AssertionError("Chrome đã đóng hoặc mất kết nối. Kiểm tra tài khoản trước khi đăng ký lại.", e);
        } finally {
            driver.quit();
        }
    }

    private static final By LOGOUT = By.cssSelector("a[href*='/account/logout'], form[action*='/account/logout']");

    static boolean choKetQua(WebDriverWait wait, boolean dangKy) {
        String buoc = dangKy ? "Đăng ký" : "Đăng nhập";
        String thongBao = buoc + " chưa được xác nhận. Kiểm tra email kích hoạt và xác minh trên trang.";
        try {
            return wait.until(d -> {
                for (WebElement loi : d.findElements(By.cssSelector(".errors, .alert-danger, .field-error"))) {
                    if (loi.isDisplayed() && !loi.getText().isBlank())
                        throw new AssertionError(buoc + " thất bại. Vitimex báo " + loi.getText());
                }
                if (!d.findElements(LOGOUT).isEmpty()) return "daDangNhap";
                if (dangKy && d.getCurrentUrl().contains("/account/login")
                        && !d.findElements(By.id("customer_login")).isEmpty()) return "canDangNhap";
                return null;
            }).equals("daDangNhap");
        } catch (TimeoutException e) {
            throw new AssertionError(thongBao, e);
        }
    }

    private void guiForm(WebDriverWait wait, String form) {
        By token = By.cssSelector(form + " input[name='g-recaptcha-response']");
        wait.until(d -> d.findElements(token).isEmpty()
                || !d.findElement(token).getDomProperty("value").isBlank());
        wait.until(elementToBeClickable(By.cssSelector(form + " [type=submit]"))).click();
    }
}
