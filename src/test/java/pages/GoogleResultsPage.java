package pages;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;
import java.util.Objects;

public class GoogleResultsPage {
    WebDriver driver;

    //Locators
    @FindBy(xpath = "//div[@id='result-stats']")
    WebElement resultStatsLocator;

    @FindBy(linkText = "All")
    WebElement allTabLocator;

    @FindBy(linkText = "News")
    WebElement newsTabLocator;

    @FindBy(linkText = "Images")
    WebElement imagesTabLocator;

    @FindBy(linkText = "Videos")
    WebElement videosTabLocator;

    @FindBy(className = "A6K0A")
    List<WebElement> allCountLocator;

    @FindBy(className = "SoaBEf")
    List<WebElement> newsCountLocator;

    @FindBy(className = "PmEWq")
    List<WebElement> videosCountLocator;

    //Constructor
    public GoogleResultsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    //Actions
    public WebElement createElement() {
        return resultStatsLocator;
    }

    public String getText() {
        WebElement ele = createElement();
        return Objects.requireNonNull(((JavascriptExecutor) driver)
                        .executeScript("return arguments[0].textContent;", ele))
                .toString();
    }
    public void clickAll() {
        allTabLocator.click();
    }
    public List<WebElement> getAllCount() {
        return allCountLocator;
    }
    public void clickNews() {
        newsTabLocator.click();
    }
    public List<WebElement> getNewsCount() {
        return newsCountLocator;
    }
    public void clickImages() {
        imagesTabLocator.click();
    }

    public void clickVideos() {
        videosTabLocator.click();
    }
    public List<WebElement> getVideosCount() {
        return videosCountLocator;
    }
}