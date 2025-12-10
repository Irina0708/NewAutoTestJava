package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class AlertTest extends BaseTest{

    @Test
    public void touchAlerts(){
        homePage.redirectToSection("Alerts");

        alertsPage.clickPromptButton();

       final String inputText = "TestAlert";
       String expectedText = "User value^ %s".formatted(inputText);
       //String.format(expectedText, inputText) -тоже самое, что выше

       alertsPage.setTextToAlert(inputText);
       alertsPage.confirmAlert();

        WebDriverWait wait = new WebDriverWait(getWebDriver(), Duration.ofSeconds(6));
        wait.until(ExpectedConditions.alertIsPresent());

       String actualText = alertsPage.getTextFromAlert();
       alertsPage.confirmAlert();
        Assert.assertNotEquals(actualText, expectedText);
    }

}
