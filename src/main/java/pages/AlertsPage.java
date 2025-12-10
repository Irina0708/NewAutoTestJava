package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class AlertsPage extends BasePage {
    By promptButton = By.xpath("//button[@id = 'promptButton']");//объявление локатора


    public void clickPromptButton(){
        driver.findElement(promptButton).click();

    }
 // WebElements button = driver.findElement(promptButton)- тут вернули веб элемент
 // button.click()   - клик по веб элементу
 // то, что в комменте - тоже, что выше  driver.findElement(promptButton).click()


    public void confirmAlert(){
        driver.switchTo().alert().accept();
        //switchTo  отвечает за переключение между алертами, фреймами

    }

    public void dismissAlert(){
        driver.switchTo().alert().dismiss();
    }

    public String getTextFromAlert(){
        return  driver.switchTo().alert().getText();
    }

    public void setTextToAlert(String text){
        driver.switchTo().alert().sendKeys(text);
    }

   public AlertsPage(WebDriver driver, Actions actions){
        super(driver, actions);
    }
}
