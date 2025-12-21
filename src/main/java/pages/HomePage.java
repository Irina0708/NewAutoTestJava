package pages;

import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.WebDriverRunner.url;

public class HomePage extends BasePage {
    private static final String LINK_LOCATOR_PATTERN = "//h3/a[text()='%s']";

    @Step ("Переход на страницу {sectionName}")
    public void redirectToSection(String sectionName) {
        //driver.findElement(By.xpath(String.format(LINK_LOCATOR_PATTERN, sectionName)));
        // если мы не на главной, вернёмся на неё
        if (!url().equals("http://uitestingplayground.com/")) {
            open("http://uitestingplayground.com/");
        }

        $x(LINK_LOCATOR_PATTERN.formatted(sectionName)).click();
    }

}
