package test;

import com.codeborne.selenide.ElementsCollection;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;


public class DynamicTabletest extends BaseTest {

    @Test
    public void tableTest() {
        homePage.redirectToSection("Dynamic Table");

        String expectedValue = dynamicTable.getCpuValue();

        ElementsCollection actualHeaders = dynamicTable.getHeader();

        int cupIndex = 0;
        for (int i = 0; i < actualHeaders.size(); i++) {
            String header = actualHeaders.get(i).getText();
            if (header.equals("CPU")) {
                cupIndex = i;
                break;
            }
        }
        Assert.assertTrue(cupIndex >= 0, "Колонка CPU не найдена");

        String tableValue = dynamicTable.getChromeRow().
                findElements(By.xpath("./span"))
                .get(cupIndex).getText();

        Assert.assertTrue(expectedValue.contains(tableValue));

        System.out.println("все успешно");
    }

}

