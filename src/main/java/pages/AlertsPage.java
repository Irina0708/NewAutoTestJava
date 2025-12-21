package pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$x;

public class AlertsPage extends BasePage {
    SelenideElement promptButton = $x("//button[@id = 'promptButton']");//объявление локатора

    @Step("Нажать на кнопку Prompt")
    public void clickPromptButton() {
        promptButton.click();

    }

    @Step("Нажать поддержать алерт")
    public void confirmAlert() {
        Selenide.switchTo().alert().accept();
        //switchTo  отвечает за переключение между алертами, фреймами

    }

    public void dismissAlert() {
        Selenide.switchTo().alert().dismiss();
    }

    @Step("Получить текст алерта")
    public String getTextFromAlert() {
        return Selenide.switchTo().alert().getText();
    }

    @Step("Ввести поле ввода алерт")
    public void setTextToAlert(String text) {
        Selenide.switchTo().alert().sendKeys(text);
    }


}
