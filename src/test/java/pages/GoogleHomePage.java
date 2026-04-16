package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class GoogleHomePage {
    WebDriver driver;

    //Locators
    @FindBy(id = "APjFqb")
    WebElement searchBoxLocator;

    @FindBy(xpath = "//input[@class='gNO89b']")
    WebElement searchBtnLocator;

//    @FindBy(xpath = "//span[@class='z1asCe MZy1Rb']")
//    WebElement searchIconLocator;

    @FindBy(xpath = "//ul[@role='listbox']//li//div[@role='option']")
    List<WebElement> optionsLocator;

    @FindBy(xpath = "//ul[@role='listbox']")
    WebElement optionEleLocator;

    @FindBy(tagName = "a")
    List<WebElement> allLinksLocator;

    //Constructor
    public GoogleHomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    //Actions
    public List<WebElement> getAllLinks() {
        return allLinksLocator;
    }

    public WebElement getSearchBox() {
        return searchBoxLocator;
    }

    public List<WebElement> getOptions() {
        return optionsLocator;
    }

    public WebElement getOptionEle() {
        return optionEleLocator;
    }

    public void clickSearchButton(int r) {

            searchBtnLocator.click();

//        else {
//            searchIconLocator.click();
//        }
    }
}