package ru.netology.testing.uiautomator.tests;

import org.junit.Test;
import ru.netology.testing.uiautomator.core.BaseTest;
import ru.netology.testing.uiautomator.pages.ShowTextPage;

import static org.junit.Assert.assertEquals;

public class ChangeTextAppiumTest extends BaseTest {

    private final String textToSet = "Netology";
    private final String emptyText = "";

    @Test
    public void shouldChangeText() {
        mainPage
                .setText(textToSet)
                .clickChangeButton();

        assertEquals(textToSet, mainPage.getChangedText());
    }

    @Test
    public void shouldNotChangeTextAfterEmptyInput() {
        mainPage
                .setText(textToSet)
                .clickChangeButton()
                .setText(emptyText)
                .clickChangeButton();

        assertEquals(textToSet, mainPage.getChangedText());
    }

    @Test
    public void shouldOpenActivityAndShowText() {
        ShowTextPage showTextPage = mainPage
                .setText(textToSet)
                .clickOpenActivityButton();

        assertEquals(textToSet, showTextPage.getTextFromScreen());
    }
}
