package pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import java.io.File;
import java.util.List;

import static com.codeborne.selenide.Selenide.$x;

public class FileUploadPage extends BasePage {

    SelenideElement uploadFileInput = $x("//input[@id='browse']");


    //загрузить 2+ файла
    @Step("Загрузить файлы из classpath: {resourcePaths}")
    public void uploadFiles(String... resourcePaths) {
        uploadFileInput.uploadFromClasspath(resourcePaths);
    }

    // 2) Загрузка с диска (любые File / абсолютные пути)
    @Step("Загрузить файлы с диска: {files}")
    public void uploadFiles(File... files) {
        uploadFileInput.uploadFile(files);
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


