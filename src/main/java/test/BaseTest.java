package test;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.bonigarcia.wdm.managers.ChromeDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import pages.*;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Properties;
import java.util.Set;

/**
 * логика
 * все конфигурационные методы
 * и методы, которые могут быть общими для всех страниц
 */

public abstract class BaseTest {
     protected Properties runProperties;
     protected HomePage homePage = new HomePage(getWebDriver(), getActions());
     protected MouseOverPage mouseOverPage = new MouseOverPage(getWebDriver(), getActions());
     protected AlertsPage alertsPage = new AlertsPage(getWebDriver(), getActions());
     protected AlertsHomeTaskPage alertsHomeTaskPage = new AlertsHomeTaskPage(getWebDriver(), getActions());
     protected TextInputHome textInputHome = new TextInputHome(getWebDriver(), getActions());
     protected FileUploadPage fileUploadPage = new FileUploadPage(getWebDriver(), getActions());
     protected DynamicTablePage dynamicTable = new DynamicTablePage(getWebDriver(), getActions());



    private static WebDriver driver;
    private static Actions actions;

    @BeforeClass  //перед каждым тестовым классом открывать базовую страницу
    public void openBasePage(){
        driver.get(runProperties.getProperty("baseUrl"));
    }


    //Зачем: закрыть браузер после каждого теста.
    //ВАЖНО: если у тебя будет больше 1 теста,
    // то лучше после quit() сделать driver = null; actions = null;,
    // иначе следующий тест может получить “мертвый” driver.
//   @AfterMethod
//    public void closeBrowser(){
//        if (driver!=null){
//            driver.quit();
//            driver = null;
//            actions = null;
//        }
//    }

    //это добавили, чтобы работало вне зависимости от результата
    @AfterSuite(alwaysRun = true)
    public void closeBrowser(){
        driver.quit();
    }

//Зачем: создать ChromeDriver один раз, если его ещё нет.
//Результат: любой тест может получить драйвер и работать в браузере.
         public static WebDriver getWebDriver(){
        if (driver == null) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            driver.manage().window().fullscreen();
            return driver;
        }else {
            return driver;
        }
    }

    public static Actions getActions(){
        if (actions == null) {
            return new Actions(getWebDriver());
        }else {
            return actions;
        }
    }

//один раз перед запуском всей “сьюты” тестов мы читаем конфиг (например baseUrl).
//Результат: runProperties.getProperty("baseUrl") начинает работать.
    @BeforeSuite
    public void setProperties() throws IOException {
        runProperties = new Properties();
        FileInputStream fis = new FileInputStream("src/main/resources/properties.properties");
        runProperties.load(fis);
        fis.close();
            }


            public void switchToLastOpenTab(){
                 List<String> handles = driver.getWindowHandles().stream().toList();
                driver.switchTo().window(handles.get(handles.size() - 1));
            }
}
