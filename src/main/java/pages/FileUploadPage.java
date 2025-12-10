package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;

import java.util.ArrayList;
import java.util.List;

public class FileUploadPage extends BasePage{

    By uploadFileInput = By.xpath("//input[@id='browse']");


    //Загрузить сразу 2 файла (или больше) одним sendKeys (важно: "\n")
    public void uploadFiles(String path1, String path2){
        driver.findElement(uploadFileInput).sendKeys(path1 + "\n" + path2);
    }


// Загрузить сразу 2 файла (или больше) одним sendKeys (важно: "\n")
    public List<String> getSelectedFileNames(){
        WebElement input = driver.findElement(uploadFileInput);

        Object result = ((JavascriptExecutor) driver).executeScript(
                "return Array.from(arguments[0].files).map(f => f.name);",
                input
        );

        List<String> names = new ArrayList<>();
        List<?> list = (List<?>) result;
        for (Object item : list) {
            names.add(item.toString());
        }
        return names;
    }

    public FileUploadPage(WebDriver driver, Actions actions){
        super(driver, actions);
    }


}
