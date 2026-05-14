package apTests;

import java.util.concurrent.TimeUnit;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;


import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.JavascriptExecutor;


public class TestCases {
    WebDriver driver;

    public TestCases() {
        System.out.println("Constructor: TestCases");

        // Setup ChromeDriver automatically
        WebDriverManager.chromedriver().setup();

        // Configure Chrome options if needed
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");

        // Initialize driver
        driver = new ChromeDriver(options);

        // Maximize and set waits
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.quit(); // full cleanup
    }

    public void testCase01() {
        System.out.println("Start Test case: testCase01");
        driver.get("https://smartpad-customer-feedback.vercel.app");
        System.out.println("End Test case: testCase01");
    }

    public void testCase02(){
       System.out.println("Start Test case: testCase02"); 
       driver.get("https://smartpad-customer-feedback.vercel.app");

       String currentUrl = driver.getCurrentUrl();
       if(currentUrl.contains("feedback")){
            System.out.println("Test Case Pass: feedback text is present in the url");

        }else{
            System.out.println("Test Case Fail: feedback text is not present in the url");
        }
        System.out.println("End Test case: testCase02");
    }

    public void testCase03(){

        System.out.println("Start Test case: testCase03"); 
       driver.get("https://smartpad-customer-feedback.vercel.app");

       WebElement getStarted = driver.findElement(By.xpath("//div[text()='Get started']"));
       getStarted.click();

       System.out.println("End Test case: testCase03");

    }

    public void testCase04(){
        System.out.println("Start Test case: testCase04");
        driver.get("https://smartpad-customer-feedback.vercel.app");

        WebElement getStarted = driver.findElement(By.xpath("//div[text()='Get started']"));
       getStarted.click();

       WebElement whiskyOption = driver.findElement(By.xpath("//div[text()='Whisky']"));
       whiskyOption.click();
        System.out.println("End Test case: testCase04");

    }

    public void testCase05(){
        System.out.println("Start Test case: testCase05");
        driver.get("https://smartpad-customer-feedback.vercel.app");

        WebElement getStarted = driver.findElement(By.xpath("//div[text()='Get started']"));
       getStarted.click();

       WebElement whiskyOption = driver.findElement(By.xpath("//div[text()='Whisky']"));
       whiskyOption.click();

       // Click "Don't have an account"

       WebElement createAccount = driver.findElement(By.xpath("//div[@class='text-[13px]']"));
       createAccount.click();

        System.out.println("End Test case: testCase05");

    }
    public void testCase06(){
        System.out.println("Start Test case: testCase06");
        driver.get("https://smartpad-customer-feedback.vercel.app");

        WebElement getStarted = driver.findElement(By.xpath("//div[text()='Get started']"));
       getStarted.click();

       WebElement whiskyOption = driver.findElement(By.xpath("//div[text()='Whisky']"));
       whiskyOption.click();

       // Click "Don't have an account"

       WebElement createAccount = driver.findElement(By.xpath("//div[@class='text-[13px]']"));
       createAccount.click();

       // Handling popup message
       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    WebElement yesButton = wait.until(ExpectedConditions.elementToBeClickable(
        By.xpath("//button[normalize-space()='Yes']")
    ));
    yesButton.click();

       // Zoom out to reveal hidden elements
       JavascriptExecutor js = (JavascriptExecutor) driver;
       js.executeScript("document.body.style.zoom='75%'");

       WebElement name = driver.findElement(By.xpath("//input[@placeholder='Type your name here...']"));
       name.sendKeys("Shenbagavalli");
       WebElement email = driver.findElement(By.xpath("//input[@placeholder='Type your email here...']"));
       email.sendKeys("shenbagamthamizhmani@gmail.com");
       WebElement password = driver.findElement(By.xpath("//input[@placeholder='Type your password here...']"));
       password.sendKeys("Sevvanthi@07");

       // Scroll to the Confirm Password field before typing
    WebElement confirmPassword = driver.findElement(By.xpath("//input[@placeholder='Type your password here again...']"));
    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", confirmPassword);
    confirmPassword.sendKeys("Sevvanthi@07");

       WebElement privacyCheckbox = driver.findElement(By.xpath("//input[@type='checkbox']"));
       privacyCheckbox.click();
       WebElement signupButton = driver.findElement(By.xpath("//p[text()='Signup']"));
       signupButton.click();

       

        System.out.println("End Test case: testCase06");

    }
    
}
