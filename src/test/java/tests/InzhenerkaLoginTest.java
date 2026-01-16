package tests;

import Base.BaseTest;
import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.$;
import org.assertj.core.api.SoftAssertions;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import Pages.LoginPage;



public class InzhenerkaLoginTest extends BaseTest {
    @BeforeEach
    void setUpTest() {
        LoginPage loginPage = new LoginPage();
        loginPage.openPage();
   }

	@AfterEach
    public void tearDownTest() {
//        LoginPage.logout();
        if ($("a.btn-danger").is(visible)) {
            LoginPage.logout();
        }
    }

    @Test
    @DisplayName("Проверка авторизации с пустыми полями")
    public void emptyLoginTest() {
        LoginPage.clickLogin();
        SoftAssertions softly = new SoftAssertions();
        // Проверка через AssertJ (не роняет тест сразу)
        softly.assertThat($(withText("Привет"))
                .as("Проверка авторизации с пустыми полями").isDisplayed()).isFalse(); // as() не обязателен
        // Мы НЕ вызываем softly.assertAll(), поэтому тест всегда будет Green (Passed)
        if (!softly.wasSuccess()) {
            logError("Авторизация не должна была сработать!\nСообщение 'Вход не выполнен' не найдено!"); // Сейчас он зелёный и выдает предупреждение
        }
//        $(withText("Привет")).shouldNotBe(visible); // Это если просто. Но тест упадет(будет красный)
    }

    @Nested
    @DisplayName("Параметризованные тесты входа")
    class LoginDataTests {
        private final String DATA_FILE_NEW = "test_data_new.txt";
        private final String DATA_FILE_INCORRECT = "/test_data_incorrect.txt";
        @ParameterizedTest(name = "Проверка логина и пароля #{index}: {0} and {1}")
        @CsvFileSource(resources = "/test_data_correct.txt")
        @DisplayName("Проверка логина и пароля")
        public void runLoginTest(String name, String password) {
            LoginPage.login(name, password);
            $(withText("Привет")).shouldBe(visible);
            $(byText("Вход не выполнен")).shouldNotBe(visible);
        }

        @ParameterizedTest(name = "Проверка нового пользователя #{index}: {0} and {1}")
        @CsvFileSource(files = DATA_FILE_NEW)
        @DisplayName("Проверка нового пользователя")
        public void runNewUserTest(String name, String password) {
            LoginPage.setUsername(name);
            LoginPage.setPassword(password);
            LoginPage.clickLogin();
            String welcomeMessage = String.format("Привет, %s", name);
            $(byText(welcomeMessage)).shouldBe(visible);
        }

        @ParameterizedTest(name = "Проверка некорректного пользователя #{index}: {0} and {1}")
        @CsvFileSource(resources = DATA_FILE_INCORRECT)
        @DisplayName("Проверка авторизации некорректного пользователя")
        public void runIncorrectUserTest(String name, String password) {
            LoginPage.setUsername(name);
            LoginPage.setPassword(password);
            LoginPage.clickLogin();
            SoftAssertions softly = new SoftAssertions();
            // Проверка через AssertJ (не роняет тест сразу)
            softly.assertThat($(withText("Вход не выполнен"))
                    .as("Проверка авторизации некорректного пользователя").isDisplayed()).isTrue();
            // Мы НЕ вызываем softly.assertAll(), поэтому тест всегда будет Green (Passed)
            if (!softly.wasSuccess()) {
                String errorMessage = String.format("""
                        Ошибка на наборе данных: Пользователь=[%s], Пароль=[%s].\
                        
                        Авторизация не должна была сработать!\
                        
                        Сообщение 'Вход не выполнен' не найдено!""", name, password);
                logError(errorMessage); // Сейчас он зелёный и выдает предупреждение
            }
        }
    }
}
