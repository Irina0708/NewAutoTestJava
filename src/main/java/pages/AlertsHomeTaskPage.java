package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.time.DayOfWeek;
import java.time.LocalDate;

public class AlertsHomeTaskPage extends BasePage {

    By confirmButton = By.xpath("//button[@id = 'confirmButton']");

    public void clickConfirmButton() {
        driver.findElement(confirmButton).click();
    }


    public void confirmOkAlertForButtonConfirm() {
        waitForAlert().accept();
    }

    public void dismissDeclineAlertForConfirmButton() {
        waitForAlert().dismiss();
    }


    /** Закрыть второй алерт с OK */
    public void closeSecondAlert(){
        waitForAlert().accept();
    }

    /**Ветвление по реальному дню недели */
    public void handleConfirmDependingOnToday(){
        clickConfirmButton(); //Жмём кнопку Confirm — она вызывает первый confirm-alert (с OK/Cancel)

               boolean isFriday = LocalDate.now().getDayOfWeek() == DayOfWeek.FRIDAY;
        if (isFriday){
            confirmOkAlertForButtonConfirm(); //OK в первом confirm-alert
            }else {
            dismissDeclineAlertForConfirmButton(); //Cancel в первом confirm-alert

        }
        //после этого всегда появляется второй alert с кнопкой OK
        closeSecondAlert();

    }


    public String getAlertText() { //метод для получения текста алерта
        return waitForAlert().getText();
    }


   public AlertsHomeTaskPage(WebDriver driver, Actions actions){
        super(driver, actions);
    }
}
