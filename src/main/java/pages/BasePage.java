package pages;

import org.openqa.selenium.Alert;

import static com.codeborne.selenide.Selenide.switchTo;

/**
 * все общее, что есть на странице
 */
public class BasePage {


    protected Alert waitForAlert() {
        return switchTo().alert();
    }
//   protected WebDriver driver;
//   protected Actions actions;

//   BasePage (WebDriver driver, Actions actions){
//       this.driver = driver;
//       this.actions = actions;
//   }

//   protected Alert waitForAlert(){ //Возвращает объект Alert — это Selenium-обёртка над всплывающим браузерным окном
//       WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5)); //Создаёт явное ожидание (explicit wait) на максимум 5 секунд
//       wait.until(ExpectedConditions.alertIsPresent()); //Говорим Selenium: жди, пока alert появится
//       return driver.switchTo().alert(); //После того как мы убедились, что alert существует, переключаем контекст WebDriver на alert:
//   }
//    Без ожидания код часто делает switchTo().alert() раньше, чем alert  успеет появиться → получаешь NoAlertPresentException.
//    Этот метод гарантирует порядок: сначала подождали → потом переключились → потом нажали OK/Cancel.

}
