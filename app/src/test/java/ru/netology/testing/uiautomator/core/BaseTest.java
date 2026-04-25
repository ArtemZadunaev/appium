package ru.netology.testing.uiautomator.core;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.netology.testing.uiautomator.pages.MainPage;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class BaseTest {

    protected AndroidDriver driver;
    protected WebDriverWait wait;
    protected MainPage mainPage;

    // вынес в константы, чтобы не писать одно и то же в каждом тесте
    protected final String appPackage = "ru.netology.testing.uiautomator";
    private final String appiumUrl = "http://127.0.0.1:4723/";

    @Before
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setDeviceName("Android")
                .setAppPackage(appPackage)
                .setAppActivity(".MainActivity")
                .setAppWaitActivity("*")
                .setNoReset(false);

        driver = new AndroidDriver(new URL(appiumUrl), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        mainPage = new MainPage(driver, wait);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
