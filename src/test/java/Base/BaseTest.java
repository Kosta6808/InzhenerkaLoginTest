package Base;

import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;

public class BaseTest {
    @BeforeAll
    public static void setUp() {
        System.setProperty("selenide.properties", "src/test/resources/selenide.properties");
        if (com.codeborne.selenide.WebDriverRunner.hasWebDriverStarted()) {
            Selenide.clearBrowserCookies();
        }
    }

    @AfterAll
    public static void teardown() {
        Selenide.closeWebDriver();
    }

    public void logError(String message) {
        String blackItalicOnRed = "\u001B[3;30;41m"; // \u001B[3;30;41m : 3-курсив, 30-черный текст, 41-красный фон
        String reset = "\u001B[0m"; // выключение blackItalicOnRed: если не выключить, то весь фон дальше будет красный
        System.out.println(blackItalicOnRed + " ВНИМАНИЕ: " + message + " " + reset);
    }
}
