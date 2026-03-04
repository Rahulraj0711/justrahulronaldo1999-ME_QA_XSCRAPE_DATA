package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    WebDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */
    @Test(enabled = true)
    public  void testCase01(){
        System.out.println("Start Test case: testCase01");

        // Open the scrap website url
        Wrappers.wrap_openUrl(driver);

        // Navigate to Hockey Teams website by clicking on the appropriate link and wait until table is visible
        Wrappers.wrap_navigateToScrapWebsite(driver, By.partialLinkText("Hockey"), By.className("table"));

        // Get the details of Hockey Teams with Win % less than 40% (0.40) by iterating through 4 pages
        // Store the data extracted in the ArrayList<HashMap>
        ArrayList<HashMap<Object, Object>> hockeyTeamsDataList=Wrappers.wrap_tc01_getHockeyTeamsDetails(driver);

        // Create a JSON file and write the extracted data into the file using Jackson API.
        File jsonFile=Wrappers.wrap_convertToJSONFile(hockeyTeamsDataList, "hockey-team-data");

        // TestNG Assert to confirm the file is created and is not empty.
        Wrappers.wrap_assertFile(jsonFile);

        System.out.println("End Test case: testCase01");
    }

    @Test(enabled = true)
    public  void testCase02(){
        System.out.println("Start Test case: testCase02");

        // Open the scrap website url
        Wrappers.wrap_openUrl(driver);

        // Navigate to Oscar Winning Films website by clicking on the appropriate link and wait until 1st year link is visible
        Wrappers.wrap_navigateToScrapWebsite(driver, By.partialLinkText("Oscar"), By.cssSelector("a.year-link:nth-of-type(1)"));

        // Get the details of top 5 Oscar Winning Films from each year 
        // Store the data extracted in the ArrayList<HashMap>
        ArrayList<HashMap<Object,Object>> filmsDetailsList=Wrappers.wrap_tc02_getOscarFilmsDetails(driver);

        // Create a JSON file and write the extracted data into the file using Jackson API.
        File jsonFile=Wrappers.wrap_convertToJSONFile(filmsDetailsList, "oscar-winner-data");

        // TestNG Assert to confirm the file is created and is not empty.
        Wrappers.wrap_assertFile(jsonFile);

        System.out.println("End Test case: testCase02");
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