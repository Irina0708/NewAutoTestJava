package test;

import org.openqa.selenium.WindowType;
import org.testng.annotations.Test;

import java.util.Set;

public class MultipleWindowsTest extends BaseTest{

    @Test
    public void multipleWindowsTest(){

        String playGrHandle = getWebDriver().getWindowHandle();
        getWebDriver().switchTo().newWindow(WindowType.TAB);

        getWebDriver().get("https://google.com/");

        String googleHandle = getWebDriver().getWindowHandles().toString();

getWebDriver().switchTo().window(playGrHandle);
homePage.redirectToSection("File Upload");


      //  getWebDriver().switchTo().window("File Upload"); - ненадежно
        System.out.println("yeses");
    }
}
