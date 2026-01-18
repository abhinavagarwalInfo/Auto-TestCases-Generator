package com.example.autotc.util;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.WebDriver;

public class SeleniumUtil {

    /**
     * Get WebDriver based on headless flag. Uses WebDriverManager to manage chromedriver.
     */
    public static WebDriver getDriver(boolean headless) {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();

        String os = System.getProperty("os.name", "").toLowerCase();
        if (os.contains("mac")) {
            // mac-specific flags (if any)
            options.addArguments("--disable-gpu");
        } else if (os.contains("win")) {
            options.addArguments("--disable-gpu");
        } else {
            // linux flags
            options.addArguments("--no-sandbox", "--disable-dev-shm-usage");
        }

        if (headless) {
            // new headless mode is recommended
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
        } else {
            options.addArguments("--start-maximized");
        }

        // allow origin for modern browser-driver combos
        options.addArguments("--remote-allow-origins=*");
        return new ChromeDriver(options);
    }

    /**
     * Convenience for visible driver (non-headless).
     */
    public static WebDriver createDriverVisible() {
        return getDriver(false);
    }
}
