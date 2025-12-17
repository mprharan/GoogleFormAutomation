package demo.wrappers;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */

    public static void logStatus(String testStep, String testMessage) {
        System.out.println(String.format("%s | %s | %s",
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")), testStep, testMessage));
    }

    public static void customSendKeys(WebDriver driver, By selector, String text) {
        logStatus("sendKeys", text);
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(selector));
            WebElement element = driver.findElement(selector);
            element.clear();
            element.sendKeys(text);
            logStatus("sendKeys: SUCCESS", text);
        } catch (Exception e) {
            logStatus("sendKeys: FAILURE", text + "\n" + e.getMessage());
        }
    }

    public static long getEpochTime() {
        long epoch = System.currentTimeMillis() / 1000;
        return epoch;
    }

    public static void selectOptionRadioButton(WebDriver driver, String experience) {
        logStatus("selectOptionRadioButton", experience);
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("(//span[contains(text(), '" + experience + "')]/../../../div)[1]")));
            WebElement element = driver
                    .findElement(By.xpath("(//span[contains(text(), '" + experience + "')]/../../../div)[1]"));
            element.click();
            logStatus("selectOptionRadioButton: SUCCESS", experience);
        } catch (Exception e) {
            logStatus("selectOptionRadioButton: FAILURE", experience + "\n" + e.getMessage());
        }
    }

    public static void selectOptionsCheckBox(WebDriver driver, List<String> optionsToSelect) {
        logStatus("selectOptionsCheckBox", optionsToSelect.toString());
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            for (String option : optionsToSelect) {
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("(//span[contains(text(), 'learned in Crio.Do')]/../../../..//span[contains(text(), '"
                                + option + "')]/../../../div)[1]")));
                driver.findElement(
                        By.xpath("(//span[contains(text(), 'learned in Crio.Do')]/../../../..//span[contains(text(), '"
                                + option + "')]/../../../div)[1]"))
                        .click();
            }
            logStatus("selectOptionsCheckBox: SUCCESS", optionsToSelect.toString());
        } catch (Exception e) {
            logStatus("selectOptionsCheckBox: FAILURE", optionsToSelect.toString() + "\n" + e.getMessage());
        }
    }

    public static void selectOptionDropdown(WebDriver driver, String title) {
        logStatus("selectOptionDropdown", title);
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(), 'Choose')]")));
            driver.findElement(By.xpath("//span[contains(text(), 'Choose')]")).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='option']//span[text()='"+ title +"']/..")));
            driver.findElement(By.xpath("//div[@role='option']//span[text()='"+ title +"']/..")).click();
            logStatus("selectOptionDropdown: SUCCESS", title);
        } catch (Exception e) {
            logStatus("selectOptionDropdown: FAILURE", title +"\n"+ e.getMessage());
        }
    }

    public static String getDateTime(String formatPattern, String option, long offSetNumber) {
        LocalDateTime now = LocalDateTime.now();
        switch (option) {
            case "minusDays":
                return now.minusDays(offSetNumber).format(DateTimeFormatter.ofPattern(formatPattern));
            default:
                return now.format(DateTimeFormatter.ofPattern(formatPattern));
        }
    }

    public static void clickOnButton(WebDriver driver, By selector, String type) {
        logStatus("clickOnButton", type);
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(selector));
            driver.findElement(selector).click();
            logStatus("clickOnButton: SUCCESS", type);
        } catch (Exception e) {
            logStatus("clickOnButton: FAILURE", type +"\n"+ e.getMessage());
        }
    }

    public static void getTextMessage(WebDriver driver, By selector, String message) {
        logStatus("getTextMessage", message);
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(selector));
            WebElement successMessage = driver.findElement(selector);
            logStatus("getTextMessage: SUCCESS", message +": "+ successMessage.getText());
        } catch (Exception e) {
            logStatus("getTextMessage: FAILURE", message +"\n"+ e.getMessage());
        }
    }

}
