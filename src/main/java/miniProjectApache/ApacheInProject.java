package miniProjectApache;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.time.Duration;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ApacheInProject {
    private static WebDriver driver;
    private static WebDriverWait wait;
    //Handling multiple browsers Chrome/Firefox.
    public static void setupBrowser(String browser) {
//        ChromeOptions opt=new ChromeOptions();
//        opt.addArguments("--headless=new");
        if (browser.equalsIgnoreCase("Chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }
        driver.manage().window().maximize();

        //wait statement
        driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(2));
        wait = new WebDriverWait(driver,Duration.ofSeconds(120));
        driver.get("https://google.com");
    }

    public static void takeScreenShot(String fileName){
        TakesScreenshot ts = (TakesScreenshot)driver ;
        File sourceFile = ts.getScreenshotAs(OutputType.FILE);
        File targetFile = new File(System.getProperty("user.dir")+"\\screenshots\\"+fileName+".png");
        sourceFile.renameTo(targetFile);
    }
    public static void takeScreenShotSpecific(WebElement element, String fileName){
        File sourceFile = element.getScreenshotAs(OutputType.FILE);
        File targetFile = new File(System.getProperty("user.dir")+"\\screenshots\\"+fileName+".png");
        sourceFile.renameTo(targetFile);
    }

    //Main method
    public static void main(String[] args) {
        try {
            //read path
            String excelPath = System.getProperty("user.dir")+"\\Resources\\GoogleSearch_miniProject.xlsx";

            setupBrowser("Chrome");

            // Excel Setup
            FileInputStream fis = new FileInputStream(excelPath);
            Workbook workbook = new XSSFWorkbook(fis);
            Sheet sheet = workbook.getSheetAt(0);

            //homepage total link
            List<WebElement> allLinks = driver.findElements(By.tagName("a"));
            System.out.println("Number of links : " + allLinks.size());
            int i = 0;


            //printing all link
            for (WebElement l : allLinks) {
                System.out.print(++i + "." + l.getText() + ", ");
            }
            System.out.println();


            for (int r = 1; r <= sheet.getLastRowNum(); r++) {
                Row row = sheet.getRow(r);
                String searchText = row.getCell(0).getStringCellValue();
                //Typing "Cognizant"
                WebElement searchBox = driver.findElement(By.id("APjFqb"));
                searchBox.clear();
                searchBox.sendKeys(searchText);
                //counting search options
                List<WebElement> options = driver.findElements(By.xpath("//ul[@role='listbox']//li//div[@role='option']"));
                int totalOptionsCount = options.size();
                System.out.println("Number of options displayed= " + totalOptionsCount);
                //screenshot of the options
                WebElement optionEle = driver.findElement(By.xpath("//ul[@role='listbox']"));
                takeScreenShotSpecific(optionEle, "options_element");
                //printing aqll search options
                System.out.println("Search options --->>");
                int j = 0;
                for (WebElement opt : options) {
                    System.out.println(++j + "." + opt.getText());
                }
                //Google search button clicked
                if(r==1){
                    driver.findElement(By.xpath("//input[@class='gNO89b']")).click();
                }
                else{
                    driver.findElement(By.xpath("//span[@class='z1asCe MZy1Rb']")).click();
                }
                System.out.println("Google Search button clicked");
                //About xxxx results
                WebElement ele= driver.findElement(By.xpath("//div[@id='result-stats']"));
                String text= ((JavascriptExecutor) driver).executeScript("return arguments[0].textContent;",ele).toString();
                System.out.println("Text: "+text);

                //Clicking "All"
                driver.findElement(By.linkText("All")).click();
                List<WebElement> allCount = driver.findElements(By.className("A6K0A"));
                int totalAllCount = allCount.size();
                System.out.println("After clicking All the count is: " + totalAllCount);
                //Taking full page screenshot
                takeScreenShot("allClick_fullPage");

                //Clicking "News"
                driver.findElement(By.linkText("News")).click();
                List<WebElement> newsCount = driver.findElements(By.className("SoaBEf"));
                int totalNewsCount = newsCount.size();
                System.out.println("After clicking News the count is: " + totalNewsCount);
                //Taking full page screenshot
                takeScreenShot("newsClick_fullPage");

                //Clicking "images"
                driver.findElement(By.linkText("Images")).click();
                //Taking full page screenshot
                takeScreenShot("imageClick_fullPage");


                //Clicking "Videos"
                driver.findElement(By.linkText("Videos")).click();
                takeScreenShot("videosClick_fullPage");
                List<WebElement> videosCount = driver.findElements(By.className("PmEWq"));
                int totalVideosCount = videosCount.size();
                System.out.println("After clicking Videos the count is: " + totalVideosCount);

                //filling the excel
                Cell about_count = row.createCell(1);
                about_count.setCellValue(text);

                Cell option_count = row.createCell(2);
                option_count.setCellValue(totalOptionsCount);

                Cell all_count = row.createCell(3);
                all_count.setCellValue(totalAllCount);

                Cell news_count = row.createCell(4);
                news_count.setCellValue(totalNewsCount);

                Cell videos_count = row.createCell(5);
                videos_count.setCellValue(totalVideosCount);

            }
            // Save Excel
            fis.close();
            FileOutputStream fos = new FileOutputStream(excelPath);
            workbook.write(fos);
            fos.close();
            workbook.close();
            driver.quit();
            System.out.println("Test execution completed.");
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
