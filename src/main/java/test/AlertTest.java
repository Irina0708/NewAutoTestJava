package test;

import com.codeborne.selenide.Selenide;
import lombok.extern.log4j.Log4j2;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
//@Log4j2

public class AlertTest extends BaseTest {


    private static final org.slf4j.Logger log = LoggerFactory.getLogger(AlertTest.class);

    Logger loggerAlert = LogManager.getLogger(AlertTest.class);
    @Test
    public void touchAlerts() {
        homePage.redirectToSection("Alerts");

       // getScreenshot();
        alertsPage.clickPromptButton();

        final String inputText = "TestAlert";

       loggerAlert.info("test words is {}", inputText);
        //log.info("test");
        String expectedText = "User value^ %s".formatted(inputText);
        //String.format(expectedText, inputText) -тоже самое, что выше

        alertsPage.setTextToAlert(inputText);
        alertsPage.confirmAlert();

        Selenide.sleep(6000);
        Selenide.Wait().until(ExpectedConditions.alertIsPresent());

        String actualText = alertsPage.getTextFromAlert();
        alertsPage.confirmAlert();
        Assert.assertNotEquals(actualText, "test");
    }

}
