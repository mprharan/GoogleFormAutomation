package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
// import static demo.wrappers.Wrappers.customSendKeys;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation.
     * Follow `testCase01` `testCase02`... format or what is provided in
     * instructions
     */

    @Test
    public void testCase01() throws InterruptedException {

        // Navigate to google form link
        String googleFormLink = "https://forms.gle/wjPkzeSEk1CM7KgGA";
        driver.get(googleFormLink);

        // Fill in your name in the first text box
        Wrappers.customSendKeys(driver,
                By.xpath("//span[contains(text(), 'Name')]/ancestor::div[contains(@role, 'listitem')]//input"),
                "Hari haran");

        // Write down 'I want to be the best QA Engineer! <epochTime>'
        Wrappers.customSendKeys(driver, By.xpath(
                "//span[contains(text(), 'practicing Automation')]/ancestor::div[contains(@role, 'listitem')]//textarea"),
                "I want to be the best QA Engineer! " + Wrappers.getEpochTime());

        // Enter your Automation Testing experience in the next radio button
        String experience = "0 - 2"; // 0 - 2, 3 - 5, 6 - 10, > 10
        Wrappers.selectOptionRadioButton(driver, experience);

        // Select Java, Selenium and TestNG from the next check-box
        List<String> optionsToSelect = Arrays.asList("Java", "Selenium", "TestNG");
        Wrappers.selectOptionsCheckBox(driver, optionsToSelect);

        // Provide how you would like to be addressed in the next dropdown
        String title = "Mr";
        Wrappers.selectOptionDropdown(driver, title);

        // Provided the current date minus 7 days in the next date field, it should be dynamically calculated and not hardcoded.
        Wrappers.customSendKeys(driver, By.xpath("//input[contains(@type, 'date')]"), Wrappers.getDateTime("dd-MM-yyy", "minusDays", 7));

        // Provide the current time (Keeping in mind AM/PM) in the next field
        Wrappers.customSendKeys(driver, By.xpath("//input[contains(@aria-label, 'Hour')]"), Wrappers.getDateTime("HH", "present", 0));
        Wrappers.customSendKeys(driver, By.xpath("//input[contains(@aria-label, 'Minute')]"), Wrappers.getDateTime("mm", "present", 0));

         // Submit the form
        Wrappers.clickOnButton(driver, By.xpath("//span[contains(text(), 'Submit')]"), "Submit");

        // You will see a success message on the website. Print the same message on the console upon successful completion
        Wrappers.getTextMessage(driver, By.xpath("(//div[contains(@role, 'heading')]/following-sibling::div)[1]"), "Success message");

        System.out.println("TestCase01: END");
    }

    /*
     * Do not change the provided methods unless necessary, they will help in
     * automation and assessment
     */
    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest() {
        driver.close();
        driver.quit();

    }
}