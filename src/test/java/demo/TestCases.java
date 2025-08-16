package demo;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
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
    public void testCase01() throws InterruptedException{

        Wrappers wrapper = new Wrappers(driver);
        wrapper.openURL("https://forms.gle/wjPkzeSEk1CM7KgGA");
        String currentURL = driver.getCurrentUrl();
        System.out.println("Opened URL: " + currentURL);
        WebElement name = wrapper.waitForElementToBeClickable(By.xpath("//div[text()='Your answer']/preceding-sibling::input[1]"));
        wrapper.enterText(name, "Crio Learner");
        WebElement whyPracticeAutomation = wrapper.waitForElementToBeClickable(By.xpath("//div[contains(text(), 'Your answer')]/following::textarea[1]"));
        long epoch = System.currentTimeMillis()/1000;
        wrapper.enterText(whyPracticeAutomation, "I want to be the best QA Engineer! " + epoch);
        WebElement experienceBtn = wrapper.waitForElementToBeClickable(By.id("i25"));
        wrapper.clickElement(experienceBtn);
        List<WebElement> testingConcepts = driver.findElements(By.xpath("(//div[@role='list'])[2]/child::div"));
        for(WebElement learnings : testingConcepts){
            String text = learnings.getText().trim();
            if(text.equals("Java") || text.equals("Selenium") || text.equals("TestNG")){
                learnings.click();       
            }  
        }

        //input[@type='text' and @aria-labelledby='i1 i4']
        //input[@type='text' and @aria-labelledby='i1 i4']/following-sibling::div[contains(text(),'Your answer')]
        
        
        //e2CuFe eU809d

        WebElement dropdown = wrapper.waitForElementToBeClickable(By.xpath("//div[@role='listbox']"));
        wrapper.clickElement(dropdown);
        WebElement option = wrapper.waitForElementToBeClickable(By.xpath("//span[text() = 'Mr']/parent::div[@role='option']"));
        wrapper.clickElement(option);

        WebElement calendarDate = wrapper.waitForElementToBeClickable(By.xpath("//input[@type='date']"));
        LocalDate today = LocalDate.now();
        LocalDate sevenDaysAgo = today.minusDays(7);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd-yyyy");
        String formattedDate = sevenDaysAgo.format(formatter);
        wrapper.enterText(calendarDate,formattedDate);
        WebElement hourElement = wrapper.waitForElementToBeClickable(By.xpath("//input[@type='text' and @aria-label='Hour']"));
        WebElement minuteElement = wrapper.waitForElementToBeClickable(By.xpath("//input[@type='text' and @aria-label='Minute']"));

        wrapper.enterText(hourElement, "7");
        wrapper.enterText(minuteElement, "30");

        WebElement submitBtn = wrapper.waitForElementToBeClickable(By.xpath("//span[contains(text(), 'Submit')]/parent::span"));
        wrapper.clickElement(submitBtn);
        wrapper.waitForElementInvisibility(submitBtn);

        WebElement responseMsg = driver.findElement(By.xpath("//div[contains(text(), 'Thanks for your response, Automation Wizard!')]"));
        String text = responseMsg.getText();
        System.out.println(text);
        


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