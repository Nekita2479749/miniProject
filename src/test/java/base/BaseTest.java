package base;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import pages.GoogleHomePage;

import java.io.File;
import java.time.Duration;
import java.util.List;

public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;

    @Parameters("browser")
    @BeforeClass
    public void setupBrowser(String browser) {
        if (browser.equalsIgnoreCase("Chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(2));
        wait = new WebDriverWait(driver, Duration.ofSeconds(120));
        driver.get("https://google.com");
        //Homepage total links
        GoogleHomePage ghp=new GoogleHomePage(driver);
        List<WebElement> allLinks = ghp.getAllLinks();
        System.out.println("Number of links : " + allLinks.size());
        int i = 0;
        //Printing all links
        for (WebElement l : allLinks) {
            System.out.print(++i + "." + l.getText() + ", ");
        }
        System.out.println();
        allLinks.clear();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }


    public void takeScreenShot(String fileName) {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File sourceFile = ts.getScreenshotAs(OutputType.FILE);
        File targetFile = new File(System.getProperty("user.dir") + "\\screenshots\\" + fileName + ".png");
        sourceFile.renameTo(targetFile);
    }

    public void takeScreenShotSpecific(WebElement element, String fileName) {
        File sourceFile = element.getScreenshotAs(OutputType.FILE);
        File targetFile = new File(System.getProperty("user.dir") + "\\screenshots\\" + fileName + ".png");
        sourceFile.renameTo(targetFile);
    }
}