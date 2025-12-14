package pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import java.util.List;

import static com.codeborne.selenide.Selenide.$x;

public class FileUploadPage extends BasePage {

    SelenideElement uploadFileInput = $x("//input[@id='browse']");


    //загрузить 2+ файла
    public void uploadFiles(String... resourcePaths) {
        uploadFileInput.uploadFromClasspath(resourcePaths);
    }


    // Получить имена выбранных файлов

    public List<String> getSelectedFileNames() {
        Object res = Selenide.executeJavaScript(
                "return Array.from(arguments[0].files).map(f => f.name);",
                uploadFileInput
        );
        return (List<String>) res; // может подсветить warning, но это ок
    }

}


