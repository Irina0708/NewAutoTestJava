import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.awt.*;
import java.time.Duration;
import java.util.List;

//import java.sql.Driver;

public class GoogleTest {
    WebDriver driver;

    @BeforeClass
    public WebDriver prepare() {
        System.setProperty("webdriver.chrome.driver", "D:\\tech\\driverchrome\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().fullscreen();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
        return driver;
    }
   @AfterClass
  public void shutDown(){
   driver.quit();
  }

    @Test
    public void googleSearchTest() {
        String expectedHeader = "Резиновая уточка";
        driver.get("https://www.google.com/");
       //System.out.println("Я открылся");


       By searchInput = By.xpath("//div[@class = 'a4bIc']/textarea");
       By searchButtonLoc = By.xpath("//div[@class = 'FPdoLc lJ9FBc']/center/input[@value = 'Поиск в Google']");

       WebElement search = driver.findElement(searchInput);

        search.sendKeys("уточки");

       driver.findElement(searchButtonLoc).click();

        System.out.println();


        By resultSet = By.xpath("//a/h3");
        List<WebElement> searchList = driver.findElements(resultSet);
//        System.out.println("Найдено результатов: " + searchList.size());
//        for (WebElement el : searchList) {
//            System.out.println("→ [" + el.getText() + "]");
//        }


        WebElement target = searchList.stream().filter(el->el.getText().equals(expectedHeader)).findAny().orElseThrow();





        Assert.assertEquals(target.getText(), expectedHeader);
        target.findElement(By.xpath("./..")).click();
        System.out.println("");
    }
}



