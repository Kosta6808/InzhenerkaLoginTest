package Pages;

import Base.BaseTest;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage extends BaseTest {
    private static final SelenideElement usernameField = $("input#username");
    private static final SelenideElement passwordField = $("input[type='password']");
    private static final SelenideElement loginButton = $("button[type='submit']");
    private static final SelenideElement logoutButton = $("a.btn.btn-danger");

    public void openPage() {
        String URL = "http://qa-stand-login.inzhenerka.tech/login";
        Selenide.open(URL);
        // Очистка куки в 2026 году через WebDriverRunner актуальна
        if (WebDriverRunner.hasWebDriverStarted()) {
            WebDriverRunner.getWebDriver().manage().deleteAllCookies();
        }
    }

    public static void setUsername(String username) {
        usernameField.clear();
        usernameField.setValue(username); // setValue — стандартный метод Selenide
    }

    public static void setPassword(String password) {
        passwordField.clear();
        passwordField.setValue(password);
    }

    public static void clickLogin() {
        loginButton.click();
    }


    public static void login(String username, String password) {
        setUsername(username);
        setPassword(password);
        clickLogin();
    }

    public static void logout() {
        logoutButton.click();
    }
}
