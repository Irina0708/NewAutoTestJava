package test;

import com.codeborne.selenide.Configuration;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Step;
import org.example.listeners.TestListener;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.SampleAppPage;



@Epic("UI Testing Playground")
public class SampleAppTest extends BaseTest {

    @BeforeMethod(alwaysRun = true)
        public void sampleApp() {
        homePage.redirectToSection("Sample App");
        System.out.println("Sample App открыта");
    }

    @Test (priority = 1)
    @Description("Нажать Log In без заполнения username/password и проверить, что отображается Invalid.")
    public void loginWithoutFields() {
       sampleAppPage.clickLogIn()
                .statusShouldContain("Invalid");
        System.out.println("Нажали Log In без заполнения username/password и проверили, что отображается Invalid.");

}

    @Test (priority = 2)
    @Description("Ввести username, не вводить password, нажать Log In и проверить, что отображается Invalid.")
    public void loginWithoutPassword_shouldShowInvalid() {
        sampleAppPage.typeUsername("Irina")
                .clickLogIn()
                .statusShouldContain("Invalid");
        System.out.println("Ввели username, не вводили password, нажали Log In и проверили, что отображается Invalid.");
    }

    @Test (priority = 3)
    @Description("Ввести username и password=pwd, нажать Log In и проверить, что статус зелёный и содержит Welcome.")
    public void loginWithPwd_shouldBeGreenAndValid() {
        sampleAppPage.typeUsername("Irina")
                .typePassword("pwd")
                .clickLogIn()
                .statusShouldContain("Welcome")
                .statusShouldBeGreen();
        System.out.println("Ввели username и password=pwd, нажали Log In и проверили, что статус зелёный и содержит Welcome.");
    }

}
