package pages;

import com.codeborne.selenide.SelenideElement;

import java.time.DayOfWeek;
import java.time.LocalDate;

import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.switchTo;

public class AlertsHomeTaskPage extends BasePage {

    SelenideElement confirmButton = $x("//button[@id = 'confirmButton']");

    //Нажать на кнопку Confirm
    public void clickConfirmButton() {
        confirmButton.click();
    }

    // Принять первый alert (OK)
    public void confirmOkAlertForButtonConfirm() {
        switchTo().alert().accept();
    }


    // Отклонить первый alert (Cancel)
    public void dismissDeclineAlertForConfirmButton() {
        switchTo().alert().dismiss(); // Отклонить alert
    }


    /**
     * Закрыть второй алерт с OK
     */
    public void closeSecondAlert() {
        waitForAlert().accept();
    }

    /**
     * Ветвление по реальному дню недели
     */
    public void handleConfirmDependingOnToday() {
        clickConfirmButton(); // Жмём кнопку Confirm — она вызывает первый confirm-alert (с OK/Cancel)

        boolean isFriday = LocalDate.now().getDayOfWeek() == DayOfWeek.FRIDAY;
        if (isFriday) {
            confirmOkAlertForButtonConfirm(); // OK в первом confirm-alert
        } else {
            dismissDeclineAlertForConfirmButton(); // Cancel в первом confirm-alert
        }
        // После этого всегда появляется второй alert с кнопкой OK
        closeSecondAlert();
    }

    // Метод для получения текста алерта
    public String getAlertText() {
        return switchTo().alert().getText(); // Получаем текст из алерта
    }

}
