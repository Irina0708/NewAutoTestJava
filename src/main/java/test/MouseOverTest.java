package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Selenide.open;

public class MouseOverTest extends BaseTest {

    @Test
    public void mouseTest() {
        open(runProperties.getProperty("baseUrl"));
        homePage.redirectToSection("Mouse Over");

        String titleBefore = mouseOverPage.getClickMeAttribute("title");
        // WebElement clickmeB= getWebDriver().findElement(By.xpath("//div/a[text()= 'Click me']"));
        mouseOverPage.hoverClickMeButton();
        //String titleBeforeTEST = clickmeB.getAttribute("title");
        String titleAfter = mouseOverPage.getClickMeAttribute("title");
        // int actualClickCount = Integer.valueOf(mouseOverPage.getClickCount());

        Assert.assertNotEquals(titleBefore, titleAfter);

        final int clickCount = 1;

        mouseOverPage.doubleClick(clickCount);
        int actualClickCount = Integer.valueOf(mouseOverPage.getClickCount());

        Assert.assertTrue(actualClickCount == clickCount * 2);
        System.out.println(titleBefore + " " + " " + titleAfter);
    }
}
