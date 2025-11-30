package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//a[contains(text(),'Company')]")
    private WebElement companyMenu;

    @FindBy(xpath = "//a[contains(text(),'Careers')]")
    private WebElement careersLink;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void openCompanyMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(companyMenu)).click();
    }

    public void selectCareers() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(careersLink)).click();
        } catch (Exception e) {
            By careersInMenu = By.xpath("//a[contains(text(),'Careers')]");
            wait.until(ExpectedConditions.elementToBeClickable(careersInMenu)).click();
        }
    }

    public boolean isHomePageOpened() {
        try {
            String title = driver.getTitle().toLowerCase();
            if (title.contains("insider")) return true;
        } catch (Exception ignored) {}
        try {
            return companyMenu.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
