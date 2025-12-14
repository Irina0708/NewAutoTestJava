package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.DayOfWeek;
import java.time.LocalDate;

public class AlertsHomeTaskTest extends BaseTest {


    @Test
    public void touchHomeTaskAlerts() {
        homePage.redirectToSection("Alerts"); //Открываем нужный раздел сайта, где есть кнопки с алертами

        alertsHomeTaskPage.clickConfirmButton(); //клик по Confirm, иначе alert не появится

        String firstAlertText = alertsHomeTaskPage.getAlertText();
        Assert.assertTrue(firstAlertText.toLowerCase().contains("friday"),
                "First alert should ask about Friday, but was: " + firstAlertText);
//Проверяем текст первого alert

        boolean isFriday = LocalDate.now().getDayOfWeek() == DayOfWeek.FRIDAY;
        if (isFriday) {
            alertsHomeTaskPage.confirmOkAlertForButtonConfirm(); //OK
        } else {
            alertsHomeTaskPage.dismissDeclineAlertForConfirmButton(); //CANCEL
        }

        // alertsHomeTaskPage.handleConfirmDependingOnToday(); //без ассерта можно  один этот метод вызвать

//Проверяем текст второго alert
        String secondAlertText = alertsHomeTaskPage.getAlertText();
        Assert.assertNotNull(secondAlertText, "Second alert text should not be null");
        Assert.assertFalse(secondAlertText.trim().isEmpty(), "Second alert text should not be empty");

        alertsHomeTaskPage.closeSecondAlert(); //Закрываем второй alert (OK)

        System.out.println("Second alert text: " + secondAlertText);
    }

}




