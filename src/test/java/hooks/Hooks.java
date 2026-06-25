package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;

public class Hooks {

    public static WebDriver driver;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1440,1000");
        // iframes/srcdoc + drag-and-drop behave more predictably without these,
        // especially in CI/headless containers.
        options.addArguments("--disable-gpu", "--no-sandbox", "--disable-dev-shm-usage");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        driver.get(resolvePageUrl());
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Resolves the page to test, in priority order:
     *   1. -Dpage.url=https://your-host/qa-playground.html  (point at a hosted copy)
     *   2. the bundled copy at src/test/resources/site/qa-playground.html
     * Bundling a copy of the page means the suite runs out of the box with
     * no extra setup beyond `mvn test`.
     */
    private String resolvePageUrl() {
        String configured = System.getProperty("page.url");
        if (configured != null && !configured.isBlank()) {
            return configured;
        }
        File bundledPage = new File("src/test/resources/site/qa-playground.html");
        return "file://" + bundledPage.getAbsolutePath();
    }
}
