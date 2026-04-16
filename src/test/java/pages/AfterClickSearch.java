package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AfterClickSearch {
    WebDriver driver;
    public AfterClickSearch(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }
    @FindBy(xpath ="//span[@class='z1asCe MZy1Rb']")
    WebElement searchIconLocator;
    public void clickSearchButton() {
            searchIconLocator.click();

    }
}
