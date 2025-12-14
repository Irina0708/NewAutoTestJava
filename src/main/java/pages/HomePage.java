package pages;

import static com.codeborne.selenide.Selenide.$x;

public class HomePage extends BasePage {
    private static final String LINK_LOCATOR_PATTERN = "//h3/a[text()='%s']";

    public void redirectToSection(String sectionName) {
        //driver.findElement(By.xpath(String.format(LINK_LOCATOR_PATTERN, sectionName)));
        $x(LINK_LOCATOR_PATTERN.formatted(sectionName)).click();
    }

}
