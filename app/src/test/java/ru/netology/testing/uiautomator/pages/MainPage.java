package ru.netology.testing.uiautomator.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MainPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private final String packageName = "ru.netology.testing.uiautomator";

    private final String userInput = "userInput";
    private final String changeButton = "buttonChange";
    private final String activityButton = "buttonActivity";
    private final String changedText = "textToBeChanged";

    public MainPage(AndroidDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public MainPage setText(String text) {
        WebElement input = findElement(userInput);
        input.click();
        input.clear();

        if (text != null && !text.isEmpty()) {
            input.sendKeys(text);
        }

        return this;
    }

    public MainPage clickChangeButton() {
        clickElement(changeButton);
        return this;
    }

    public ShowTextPage clickOpenActivityButton() {
        clickElement(activityButton);
        return new ShowTextPage(driver, wait);
    }

    public String getChangedText() {
        return findElement(changedText).getText();
    }

    private WebElement findElement(String id) {
        return wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        AppiumBy.id(fullId(id))
                )
        );
    }

    private void clickElement(String id) {
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.id(fullId(id))
                )
        ).click();
    }

    private String fullId(String id) {
        return packageName + ":id/" + id;
    }
}
