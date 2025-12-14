package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;

public class MouseOverPage extends BasePage {
    final private SelenideElement clickMeButton = $x("//div/a[text()='Click me']");
    final private SelenideElement clickMeButtonCounter = $x("//span[@id = 'clickCount']");

    public void hoverClickMeButton() {
        clickMeButton.hover();
    }

    public String getClickCount() {
        return clickMeButtonCounter.getText();//вернет то, что между тегом

    }

    public void doubleClick(int clickCount) {
        for (int i = 0; i < clickCount; i++) {
            clickMeButton.doubleClick();
        }
    }

    public String getClickMeAttribute(String attributeName) {
        return clickMeButton.getAttribute(attributeName);

    }

}
