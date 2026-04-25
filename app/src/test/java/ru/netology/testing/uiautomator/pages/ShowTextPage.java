package ru.netology.testing.uiautomator.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ShowTextPage {

    private final WebDriverWait wait;

    private final String packageName = "ru.netology.testing.uiautomator";
    private final String textView = "text";

    public ShowTextPage(AndroidDriver driver, WebDriverWait wait) {
        this.wait = wait;
    }

    public String getTextFromScreen() {
        return findElement(textView).getText();
    }

    private WebElement findElement(String id) {
        return wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        AppiumBy.id(fullId(id))
                )
        );
    }

    private String fullId(String id) {
        return packageName + ":id/" + id;
    }
}
