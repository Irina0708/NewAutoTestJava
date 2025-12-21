package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.Color;

import static com.codeborne.selenide.Selenide.$x;

public class SampleAppPage extends BasePage {

    private final SelenideElement buttonLogIn = $x("//button[@id='login']");
    private final SelenideElement inputUsername = $x("//input[@name = 'UserName']");
    private final SelenideElement inputPassword = $x("//input[@name = 'Password']");
    private final SelenideElement textStatus = $x("//label[@id='loginstatus']");


    @Step("Нажать кнопку Log In")
    public SampleAppPage clickLogIn(){
        buttonLogIn.click();
        return this;
    }


    @Step("Ввести username: {username}")
    public SampleAppPage typeUsername(String username) {
        inputUsername.setValue(username);
        return this;
    }

    @Step("Ввести password: {pwd}")
    public SampleAppPage typePassword(String password) {
        inputPassword.setValue(password);
        return this;
    }

    @Step("Проверить, что статус содержит текст: {Valid/Invalid username/password}")
    public SampleAppPage statusShouldContain(String text) {
        textStatus.shouldBe(Condition.visible)
                .shouldHave(Condition.text(text));
        return this;
    }

    @Step("Проверить, что статус зелёного цвета")
    public void statusShouldBeGreen() {
        String cssColor = textStatus.shouldBe(Condition.visible).getCssValue("color");
        String hex = Color.fromString(cssColor).asHex();

        //  green (#28a745)
        if (!"#28a745".equalsIgnoreCase(hex)) {
            throw new AssertionError("Ожидали зелёный цвет #28a745, но получили: "
                    + cssColor + " (hex=" + hex + ")");
        }
    }
}






