package pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;

public class AlertsPage extends BasePage {
    SelenideElement promptButton = $x("//button[@id = 'promptButton']");//объявление локатора

    public void clickPromptButton() {
        promptButton.click();

    }

    public void confirmAlert() {
        Selenide.switchTo().alert().accept();
        //switchTo  отвечает за переключение между алертами, фреймами

    }

    public void dismissAlert() {
        Selenide.switchTo().alert().dismiss();
    }

    public String getTextFromAlert() {
        return Selenide.switchTo().alert().getText();
    }

    public void setTextToAlert(String text) {
        Selenide.switchTo().alert().sendKeys(text);
    }


}
