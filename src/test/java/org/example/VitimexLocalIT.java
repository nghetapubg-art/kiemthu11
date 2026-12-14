package org.example;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.*;

class VitimexLocalIT {
    @Test
    void kiemTraPhanHoiGiaLap() {
        var driver = new ChromeDriver(new ChromeOptions().addArguments("--headless=new"));
        try {
            var wait = new WebDriverWait(driver, Duration.ofSeconds(3));
            driver.get("data:text/html,<div class='errors'>Email da ton tai</div>");
            AssertionError loi = assertThrows(AssertionError.class, () -> VitimexIT.choKetQua(wait, true));
            assertTrue(loi.getMessage().contains("Email da ton tai"));
            driver.get("data:text/html,<form id='customer_login'></form>#/account/login");
            assertFalse(VitimexIT.choKetQua(wait, true));
            driver.get("data:text/html,<a href='/account/logout'>Logout</a>");
            assertTrue(VitimexIT.choKetQua(wait, true));
            assertTrue(VitimexIT.choKetQua(wait, false));
        } finally {
            driver.quit();
        }
    }
}
