package test;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class AjaxTest extends BaseTest{

@Test
@Description("Проверка отработки ajax запросов")
@Epic("AUTOTEST")
public void ajaxTest(){

    homePage.redirectToSection("AJAX Data");
    System.out.println("Test");

    //1) запускаеь ajax
    ajaxPage.startAjaxJob();

// *****// 2) опционально: ждём что спиннер появился (не падаем, если не появился) обработку TimeoutException в случае, если спиннер не появляется
//    try {
//        Selenide
//                .Wait()
//                .until(ExpectedConditions.visibilityOf(ajaxPage.getSpinner()));
//    }catch (org.openqa.selenium.TimeoutException ignored){//
//    }
//
//    3) ждём, что спиннер исчез (это стабильнее)
//    Selenide
//            .Wait()
//            .until(ExpectedConditions.invisibilityOf(ajaxPage.getSpinner()));
//******можно, как выше закомментирован код



//**** 2) ждём, что спиннер появился (не падаем, если не появился)
   // ajaxPage.getSpinner().shouldBe(Condition.visible); //Condition.visible — это условие, которое проверяет, что элемент видим (не скрыт и не имеет display: none).
// 3) ждём, что спиннер исчез (это стабильнее)
   // ajaxPage.getSpinner().should(Condition.disappear);//Condition.disappear — это условие, которое проверяет, что элемент исчез (включая скрытие по display: none или если элемент удалён).

    //ElementsCollection actualData = ajaxPage.getDataLoader();
   // Assert.assertEquals(actualData.size(), 1);

   // ajaxPage.startAjaxJob();
  //  ajaxPage.getSpinner().shouldBe(Condition.visible);
   // ajaxPage.getSpinner().should(Condition.disappear);

   // Assert.assertFalse(actualData.isEmpty());
  //**  Assert.assertEquals(actualData.size(), 2);




    // и еще один вариант
    Selenide
            .Wait()
            .withTimeout(Duration.ofSeconds(20))
            .until(ExpectedConditions.invisibilityOf(ajaxPage.getSpinner()));
    ElementsCollection actualData = ajaxPage.getDataLoader();
    Assert.assertEquals(actualData.size(), 1);
    ajaxPage.startAjaxJob();
    Selenide
            .Wait()
            .withTimeout(Duration.ofSeconds(20))
            .until(ExpectedConditions.invisibilityOf(ajaxPage.getSpinner()));
    ElementsCollection actualData1 = ajaxPage.getDataLoader();
    Assert.assertEquals(actualData1.size(), 2);

}


}
