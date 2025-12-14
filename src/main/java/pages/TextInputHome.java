package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$x;

//Тут живут локаторы + действия + ожидания.
public class TextInputHome extends BasePage {

    // Локатор инпута, куда вводим текст
    private final SelenideElement inputForText = $x("//input[@id='newButtonName']");
    // Локатор кнопки, текст которой должен измениться на введённый текст
    private final SelenideElement button = $x("//button[@id = 'updatingButton']");


    // Ввод текста в инпут
    public TextInputHome typeText(String text) {
        inputForText.clear(); // очищаем инпут
        inputForText.setValue(text); // вводим текст
        System.out.println("[STEP] Typed into input:'" + readInputValue() + "'");
        return this;
    }

    // Чтение значения из инпута
    public String readInputValue() {
        return inputForText.getValue().trim(); // Считываем текущее значение инпута
    }

    // Нажатие на кнопку
    public TextInputHome clickConfirm() {
        button.click();
        System.out.println("[STEP] Clicked confirm button");
        return this;
    }

    public String getButtonTextInput() {
        return button.getText().trim();
    }

    // Ожидание изменения текста на кнопке
    public TextInputHome waitButtonText(String expected) {
        button.shouldHave(text(expected)); // Ожидаем, пока текст кнопки не станет равным ожидаемому
        System.out.println("[ASSERT] Button text became: " + getButtonTextInput());
        return this;
    }

    // Ввод текста, подтверждение и проверка изменения текста кнопки
    public TextInputHome updateButtonTextAndAssert(String newText) {
        typeText(newText); // Вводим новый текст
        String actualInput = readInputValue(); // Проверяем, что ввели
        clickConfirm(); // Нажимаем кнопку
        waitButtonText(newText); // Ожидаем, что текст кнопки изменится
        return this;
    }
}
