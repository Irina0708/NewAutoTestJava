package test;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Selenide.switchTo;

public class MultipleWindowsTest extends BaseTest {



    @Test
    public void multipleWindowsTest() {
        WebDriver driver = WebDriverRunner.getWebDriver();
        String playGrHandle = driver.getWindowHandle();
        switchTo().newWindow(WindowType.TAB);

        Selenide.open("https://google.com/");

        String googleHandle = driver.getWindowHandle();

// Переключаемся на окно по handle
        switchTo().window(playGrHandle);
        homePage.redirectToSection("File Upload");


        //  getWebDriver().switchTo().window("File Upload"); - ненадежно
        System.out.println("yeses");
    }
}
