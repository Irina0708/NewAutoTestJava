package test;

import com.codeborne.selenide.Selenide;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlertTest extends BaseTest {

    @Test
    public void touchAlerts() {
        homePage.redirectToSection("Alerts");

        alertsPage.clickPromptButton();

        final String inputText = "TestAlert";
        String expectedText = "User value^ %s".formatted(inputText);
        //String.format(expectedText, inputText) -тоже самое, что выше

        alertsPage.setTextToAlert(inputText);
        alertsPage.confirmAlert();

        Selenide.sleep(6000);
        Selenide.Wait().until(ExpectedConditions.alertIsPresent());

        String actualText = alertsPage.getTextFromAlert();
        alertsPage.confirmAlert();
        Assert.assertNotEquals(actualText, expectedText);
    }

}
