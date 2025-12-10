package test;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import pages.TextInputHome;

import java.time.Duration;

public class TextInputTestHome extends BaseTest {

    //Тест — это сценарий пользователя, но написанный “по-автоматизационному”
    /**
     * Тест сценария:
     * 1) Перейти в секцию "Text Input"
     * 2) Ввести текст1 -> подтвердить -> проверить, что текст кнопки = текст1
     * 3) Очистить/ввести текст2 -> подтвердить -> проверить, что текст кнопки = текст2
     */


    @Test
   public void buttonTextShouldChangeAfterConfirmTwice() {

        // Шаг навигации: перейти в раздел, где есть нужные элементы
        homePage.redirectToSection("Text Input");

        //Что делает: создаёт PageObject “страницу Text Input”.
        //PageObject — это “обёртка” над элементами страницы, чтобы в тесте не писать findElement миллион раз.
        TextInputHome textPage = new TextInputHome(getWebDriver(), getActions());

        // ===== Цикл 1 =====
        String first = "First";
        textPage.updateButtonTextAndAssert(first); //ввели текст в инпут-нажали confirm-дождались, что текст кнопки стал этим текстом-залогировали шаги
        // Финальная проверка (assert): кнопка действительно стала "First"
        Assert.assertEquals(textPage.getButtonTextInput(),first, "Button text didn't change to first value");

        // ===== Цикл 2 =====
        String second = "Second";
        textPage.updateButtonTextAndAssert(second);
        // Финальная проверка (assert): кнопка действительно стала "Second"
        Assert.assertEquals(textPage.getButtonTextInput(),second, "Button text didn't change to first value");
        System.out.println("[TEST] All checks completed");
    }


    /**
     * Печатаем итог теста в консоль:
     * - PASSED если всё ок
     * - FAILED + stacktrace если упали на ассёрте или исключении
     */
    @AfterMethod
    public void printResult(ITestResult result) {
        if (result.isSuccess()) {
            System.out.println("[RESULT] ✅ PASSED: " + result.getMethod().getMethodName());
        } else {
            System.out.println("[RESULT] ❌ FAILED: " + result.getMethod().getMethodName());
            if (result.getThrowable() != null) {
                System.out.println("[ERROR] " + result.getThrowable().getMessage());
            }
        }
    }

    }

/**
 *Мини-подсказка “как это читать”
  * Всё, что [STEP] — действия (ввод/клик)
  * Всё, что [ASSERT] — подтверждение факта через ожидание (кнопка изменилась)
 * Assert.assertEquals(...) — то, что делает тест красным, если не совпало
 * [RESULT] — итог testng после выполнения
 */