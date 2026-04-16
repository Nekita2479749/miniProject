package tests;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import pages.GoogleHomePage;
import pages.GoogleResultsPage;
import pages.AfterClickSearch;
import searchDataProvider.ConvertData;
import utils.ExcelUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import java.util.List;

public class GoogleSearchTest extends BaseTest {
    public int r=1;
    public String excelPath = System.getProperty("user.dir") + "\\Resources\\GoogleSearch_miniProject.xlsx";


    @DataProvider(name = "getSearchData")
    public String[] findSearchData() {
        return ConvertData.getSearchData(excelPath,"Sheet1");
    }

    @Test(dataProvider = "getSearchData")
    public void googleSearchTest(String searchText) throws Exception {

        GoogleHomePage homePage = new GoogleHomePage(driver);
        GoogleResultsPage resultsPage = new GoogleResultsPage(driver);

        //Excel Setup
        ExcelUtils excelUtils = new ExcelUtils(excelPath);
        Sheet sheet = excelUtils.getSheetAt(0);
        Row row = sheet.getRow(r);
            //Typing search text
            WebElement searchBox = homePage.getSearchBox();
            searchBox.clear();
            searchBox.sendKeys(searchText);
            //Counting search options
            List<WebElement> options = homePage.getOptions();
            int totalOptionsCount = options.size();
            System.out.println("Number of options displayed= " + totalOptionsCount);
            //Screenshot of the options
            WebElement optionEle = homePage.getOptionEle();
            takeScreenShotSpecific(optionEle, "options_element");
            //Printing all search options
            System.out.println("Search options -->>");
            int j = 0;
            for (WebElement opt : options) {
                System.out.println(++j + "." + opt.getText());
            }
            //Google search button clicked
            if(r==1) {
                homePage.clickSearchButton(r);
            }else{
                AfterClickSearch acs=new AfterClickSearch(driver);
                acs.clickSearchButton();
            }
            System.out.println("Google Search button clicked");
            //About xxxx results


            String text = resultsPage.getText();
            System.out.println("Text: " + text);

            //Clicking "All"
            resultsPage.clickAll();
            List<WebElement> allCount = resultsPage.getAllCount();
            int totalAllCount = allCount.size();
            Assert.assertTrue(totalAllCount > 0, "All tab returned no results for: " + searchText);
            System.out.println("After clicking All the count is: " + totalAllCount);
            takeScreenShot("allClick_fullPage");

            //Clicking "News"
            resultsPage.clickNews();
            List<WebElement> newsCount  = resultsPage.getNewsCount();
            int totalNewsCount = newsCount.size();
            System.out.println("After clicking News the count is: " + totalNewsCount);
            takeScreenShot("newsClick_fullPage");
            //Clicking "Images"
            resultsPage.clickImages();
            takeScreenShot("imageClick_fullPage");

            //Clicking "Videos"
            resultsPage.clickVideos();
            takeScreenShot("videosClick_fullPage");
            List<WebElement> videosCount = resultsPage.getVideosCount();
            int totalVideosCount = videosCount.size();
            System.out.println("After clicking Videos the count is: " + totalVideosCount);

            //Filling the Excel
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
            r++;
            //Navigate back for next iteration
//            driver.get("https://google.com");
        // Save Excel
        excelUtils.saveAndClose();
        System.out.println("Test execution completed.");
    }
}