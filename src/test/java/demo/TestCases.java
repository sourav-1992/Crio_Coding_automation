package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */
    @Test
    public void testCase01() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Navigate to the form
        driver.get("https://forms.gle/wjPkzeSEk1CM7KgGA");
        Thread.sleep(3000);
        
        // Fill in "Crio Learner"
        WebElement name = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@jsname='YPqjbf']")));
        Wrappers.sendKeys(driver, By.xpath("//input[@jsname='YPqjbf']"), "Crio Learner");
        Thread.sleep(3000);
        
        // Fill in "I want to be the best QA Engineer! {epoch time}"
        String epochTime = Wrappers.getCurrentEpochTime();
        WebElement textArea = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea")));
        Wrappers.sendKeys(driver, By.xpath("//textarea"), "I want to be the best QA Engineer! " + epochTime);
        Thread.sleep(3000);
        
        // Select Automation Testing experience
        Wrappers.selectRadioButton(driver, By.id("i16"));
        Thread.sleep(3000);
        System.out.println("Selected 'Automation Testing Experience' radio button");
        
        // Select Java, Selenium, and TestNG
        Wrappers.selectCheckbox(driver, By.id("i34"));
        Wrappers.selectCheckbox(driver, By.id("i37"));
        Wrappers.selectCheckbox(driver, By.id("i43"));
        Thread.sleep(3000);
        System.out.println("Selected 'Java', 'Selenium', and 'TestNG' checkboxes");
        
        // Select preferred address type
        // Locate the dropdown based on the question text
        WebElement dropdown = driver.findElement(By.xpath("//div[contains(@class,'MocG8c')]"));
        System.out.println("Selected preferred address type");

        // Click to open the dropdown
        dropdown.click();

        Thread.sleep(3000);

        // Wait and select the desired option
        // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement option = driver.findElement(By.xpath("//*[@id='mG61Hd']/div[2]/div/div[2]/div[5]/div/div/div[2]/div/div[2]/div[3]/span"));
        option.click();
        
        // Provide the current date minus 7 days
        String dateMinus7Days = Wrappers.getCurrentDateMinusDays(7);
        Wrappers.sendKeys(driver, By.xpath("//input[@type='date']"), dateMinus7Days);
        Thread.sleep(3000);
        
        // Provide time as 07:30
        Wrappers.sendKeys(driver, By.xpath("//*[@id='mG61Hd']/div[2]/div/div[2]/div[7]/div/div/div[2]/div/div[1]/div[2]/div[1]/div/div[1]/input"), "07");
        Wrappers.sendKeys(driver, By.xpath("//*[@id='mG61Hd']/div[2]/div/div[2]/div[7]/div/div/div[2]/div/div[3]/div/div[1]/div/div[1]/input"), "30");
        Thread.sleep(3000);
        
        // Submit the form
        Wrappers.click(driver, By.xpath("//span[text()='Submit']"));
        Thread.sleep(3000);
        
        // Print success message
        String successMessage = driver.findElement(By.xpath("/html/body/div[1]/div[2]/div[1]/div/div[3]")).getText();
        System.out.println("Form Submitted Successfully: " + successMessage);
    }

     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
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
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}