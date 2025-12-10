package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

//Тут живут локаторы + действия + ожидания.
public class TextInputHome extends BasePage{

//    By inputText = By.xpath("//input[@id='newButtonName']");
//    By buttonText = By.xpath("//button[@id = 'updatingButton']");

   public TextInputHome(WebDriver driver, Actions action){
       super(driver, action);
   }
    // Локатор инпута, куда вводим текст
   private final By inputForText = By.xpath("//input[@id='newButtonName']");
    // Локатор кнопки, текст которой должен измениться на введённый текст
   private final By button = By.xpath("//button[@id = 'updatingButton']");




//нашли элемент инпута-очистили (clear()) — чтобы не оставалось старого значения
//ввели новый текст (sendKeys(text))-прочитали значение из инпута (через readInputValue()) и вывели в консоль
//Зачем readInputValue(): у <input> нет “внутреннего текста”, значение хранится в атрибуте value. Поэтому для проверки/лога надо читать именно value.
   public TextInputHome typeText(String text){
       WebElement el = driver.findElement(inputForText);
       el.clear();
       el.sendKeys(text);
// лог в консоль: что ввели
       System.out.println("[STEP] Typed into input:'" + readInputValue() + "'");
       return this;
   }

//читаем текущее значение input через attribute value/Что делает: возвращает то, что реально сейчас находится в инпуте.
      public String readInputValue(){
        return driver.findElement(inputForText).getAttribute("value").trim();
   }

   //Что делает: жмёт кнопку, которая применяет введённый текст.
   public TextInputHome clickConfirm (){
       driver.findElement(button).click();
       System.out.println("[STEP] Clicked confirm button");
       return this;
   }

    public String getButtonTextInput() {
        return driver.findElement(button).getText().trim();
    }

    //Это ключевой момент.
     //Зачем ждать: после клика текст кнопки может обновляться не мгновенно (DOM/JS/рендер).
    //Если ты сразу сделаешь getText() — иногда поймаешь старое значение.
    //ExpectedConditions.textToBe(button, expected) говорит Selenium:
    //“жди до 5 секунд, пока текст кнопки не станет ровно таким”.
   public TextInputHome waitButtonText(String expected){
       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
       wait.until(ExpectedConditions.textToBe(button, expected)); //ждёт именно смену текста кнопки, это то, что надо проверить.
       System.out.println("[ASSERT] Button text became: " + getButtonTextInput());
       return this;
   }

   //ввели текст-подтвердили-дождались результата и убедились ожиданием, что текст кнопки изменился
   public TextInputHome updateButtonTextAndAssert(String newText) {
        // Вводим, подтверждаем, ждём смену текста
        typeText(newText);
        // доп.проверка: реально ли в инпуте то, что вводили
        String actualInput = readInputValue();
        clickConfirm();
        waitButtonText(newText);
        return this;
    }


}
