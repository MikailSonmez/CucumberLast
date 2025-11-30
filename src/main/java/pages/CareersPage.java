package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CareersPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//a[contains(text(),'Careers')]")
    private WebElement careersHeader;

    @FindBy(xpath = "//a[contains(text(),'Locations')]")
    private WebElement locationsBlock;

    @FindBy(xpath = "//a[contains(text(),'Teams')]")
    private WebElement teamsBlock;

    @FindBy(xpath = "//a[contains(text(),'Life at')]")
    private WebElement lifeAtInsiderBlock;

    @FindBy(xpath = "//a[contains(text(),'quality-assurance')]")
    private WebElement qaPageLink;

    public CareersPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public boolean isLocationsDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(locationsBlock)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isTeamsDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(teamsBlock)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLifeAtInsiderDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(lifeAtInsiderBlock)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void goToQAPage() {
        wait.until(ExpectedConditions.elementToBeClickable(qaPageLink)).click();
    }

    public boolean isCareersHeaderVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(careersHeader)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
