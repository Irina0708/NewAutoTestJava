package test;


import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.listeners.TestListener;
import org.openqa.selenium.OutputType;
import org.testng.annotations.*;
import pages.*;

import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * логика
 * все конфигурационные методы
 * и методы, которые могут быть общими для всех страниц
 */


@Listeners(TestListener.class)
public abstract class BaseTest {
    protected static Properties runProperties;
    protected HomePage homePage = new HomePage();
    protected MouseOverPage mouseOverPage = new MouseOverPage();
    protected AlertsPage alertsPage = new AlertsPage();
    protected AlertsHomeTaskPage alertsHomeTaskPage = new AlertsHomeTaskPage();
    protected TextInputHome textInputHome = new TextInputHome();
    protected FileUploadPage fileUploadPage = new FileUploadPage();
    protected DynamicTablePage dynamicTable = new DynamicTablePage();
    protected DynamicIdPage dynamicIdPage = new DynamicIdPage();
    protected AjaxPage ajaxPage = new AjaxPage();
    protected SampleAppPage sampleAppPage = new SampleAppPage();




    public static Properties getRunProperties() {
        return runProperties;
    }


//    private static WebDriver driver;
//    private static Actions actions;


    //перед каждым тестовым классом открывать базовую страницу
    @BeforeClass(alwaysRun = true)
    public void openBasePage() {
        open(runProperties.getProperty("baseUrl"));


    Selenide.open(runProperties.getProperty("baseUrl"));
        WebDriverRunner.getWebDriver().manage().window().maximize();
    }





    public static void getScreenshot() {
        byte[] bytes = Selenide.screenshot(OutputType.BYTES);
        if (bytes != null) {
            Allure.addAttachment("Screen", "image/png", new ByteArrayInputStream(bytes), ".png");
        } else {
            System.out.println("не удалось сделать скрин");
        }
    }


//
//    //Зачем: закрыть браузер после каждого теста.
//    //ВАЖНО: если у тебя будет больше 1 теста,
//    // то лучше после quit() сделать driver = null; actions = null;,
//    // иначе следующий тест может получить “мертвый” driver.
/// /   @AfterMethod
/// /    public void closeBrowser(){
/// /        if (driver!=null){
/// /            driver.quit();
/// /            driver = null;
/// /            actions = null;
/// /        }
/// /    }
//
//    //это добавили, чтобы работало вне зависимости от результата
//    @AfterSuite(alwaysRun = true)
//    public void closeBrowser(){
//        driver.quit();
//    }
//

    /// /Зачем: создать ChromeDriver один раз, если его ещё нет.
    /// /Результат: любой тест может получить драйвер и работать в браузере.
//         public static WebDriver getWebDriver(){
//        if (driver == null) {
//            WebDriverManager.chromedriver().setup();
//            driver = new ChromeDriver();
//            driver.manage().window().fullscreen();
//            return driver;
//        }else {
//            return driver;
//        }
//    }
//
//    public static Actions getActions(){
//        if (actions == null) {
//            return new Actions(getWebDriver());
//        }else {
//            return actions;
//        }
//    }
//
//один раз перед запуском всей “сьюты” тестов мы читаем конфиг (например baseUrl).
//Результат: runProperties.getProperty("baseUrl") начинает работать.
    @BeforeSuite(alwaysRun = true)
    public void setProperties() throws IOException {
        runProperties = new Properties();
        try (FileInputStream fis = new FileInputStream("src/main/resources/run.properties")) {
            runProperties.load(fis);
            fis.close();
        }

        // ✅ тут задаём таймаут Selenide (в мс)
        Configuration.timeout = 16000; // 15 секунд

//
//            public void switchToLastOpenTab(){
//                 List<String> handles = driver.getWindowHandles().stream().toList();
//                driver.switchTo().window(handles.get(handles.size() - 1));
//            }
    }


   @AfterMethod(alwaysRun = true)
public void pauseAfterEachTest() {
    sleep(2000); // 2 секунды
}


}

