package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import io.qameta.allure.internal.shadowed.jackson.databind.JsonSerializable;
import test.BaseTest;

import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;

public class AjaxPage extends BasePage {

    private final SelenideElement triggerButton = $x("//button[@id='ajaxButton']");
    private final SelenideElement spinner = $x("//i[@class='fa fa-spinner fa-spin']");
    private final ElementsCollection dataLoader = $$x("//div[@id = 'content']/p[@class='bg-success']");


    @Step("Нажать на кнопку Button Triggering AJAX Request")
    public void startAjaxJob(){
        triggerButton.click();
    }

    @Step("Получить элемент спиннера")
    public SelenideElement getSpinner(){
        return spinner;
    }

    @Step("Получить список загруженных данных")
    public ElementsCollection getDataLoader(){
        return dataLoader;
    }
}
