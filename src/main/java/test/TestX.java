package test;

import com.codeborne.selenide.Selenide;
import org.testng.annotations.Test;

public class TestX {

    @Test
    public void eksTest() {
        Selenide.open();
        System.out.println("test");
    }
}
