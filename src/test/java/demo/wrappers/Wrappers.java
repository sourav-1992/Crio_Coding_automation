package demo.wrappers;

import java.time.Instant;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.LocalDate;
public class Wrappers {

    public static void sendKeys(WebDriver driver, By locator, String input) {
        WebElement element = driver.findElement(locator);
        element.clear();
        element.sendKeys(input);
    }

    public static void click(WebDriver driver, By locator) {
        WebElement element = driver.findElement(locator);
        element.click();
    }

    public static void selectRadioButton(WebDriver driver, By locator) {
        WebElement element = driver.findElement(locator);
        if (!element.isSelected()) {
            element.click();
        }
    }

    public static void selectCheckbox(WebDriver driver, By locator) {
        WebElement element = driver.findElement(locator);
        if (!element.isSelected()) {
            element.click();
        }
    }

    public static void selectDropdownByVisibleText(WebDriver driver, By locator, String visibleText) {
        WebElement dropdown = driver.findElement(locator);
        Select select = new Select(dropdown);
        select.selectByVisibleText(visibleText);
    }

    public static String getCurrentEpochTime() {
        return String.valueOf(System.currentTimeMillis() / 1000);
    }

    public static String getCurrentDateMinusDays(int days) {
        LocalDate date = LocalDate.now().minusDays(days);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return date.format(formatter);
    }
}

