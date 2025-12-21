package test;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FileUploadPage;

import java.io.File;
import java.util.List;

import static com.codeborne.selenide.Selenide.switchTo;

public class FileUploadTest extends BaseTest {

    @Test
    public void uploadTest() {
        homePage.redirectToSection("File Upload");
        switchTo().frame(0);


        File file = new File("src/main/resources/FileToUpload.txt");
        File fileNew = new File("src/main/resources/MyFileUpload.txt");

        fileUploadPage.uploadFiles("FileToUpload.txt", "MyFileUpload.txt");

        System.out.println("я загрузился");

        //fileUploadPage—объект страницы FileUploadPage
        //.getSelectedFileNames() — метод, который читает из input список выбранных файлов и возвращает их имена как List<String>.
        //List<String> uploadedNames = ... — мы берём то, что вернул метод, и кладём в переменную uploadedNames
        List<String> uploadedNames = fileUploadPage.getSelectedFileNames();

// Проверяем, что оба файла реально выбраны
        Assert.assertTrue(uploadedNames.contains(file.getName()),
                "Не найден файл 1 в выбранных: " + uploadedNames);
        Assert.assertTrue(uploadedNames.contains(fileNew.getName()),
                "Не найден файл 2 в выбранных: " + uploadedNames);

        System.out.println("Выбраны файлы: " + uploadedNames);

        switchTo().defaultContent();


        System.out.println("я загрузился");

//        FileUploadPage page = new FileUploadPage();
//        page.uploadFiles(
//                "files/file1.png",
//                "files/file2.pdf"
//        );

    }

}
