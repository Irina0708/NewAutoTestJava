package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.BasePage;

import java.util.List;

public class DynamicTabletest extends BaseTest {

@Test
    public void tableTest(){
    homePage.redirectToSection("Dynamic Table");

    String expectedValue = dynamicTable.getCpuValue();

    List<WebElement> actualHeaders = dynamicTable.getHeader();

    int cupIndex=0;
    for (int i = 0; i < actualHeaders.size(); i++) {
        String header = actualHeaders.get(i).getText();
        if(header.equals("CPU")){
            cupIndex=i;
            break;
        }
    }
    Assert.assertTrue(cupIndex>=0, "Колонка CPU не найдена");

    String tableValue = dynamicTable.getChromeRow().
            findElements(By.xpath("./span"))
            .get(cupIndex).getText();

    Assert.assertTrue(expectedValue.contains(tableValue));

    System.out.println("все успешно");
 }

    }

