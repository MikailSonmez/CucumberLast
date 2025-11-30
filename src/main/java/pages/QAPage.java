package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.interactions.Actions;
import java.time.Duration;
import java.util.List;

public class QAPage {
    private WebDriver driver;
    private WebDriverWait wait;
    Actions actions = new Actions(driver);
    @FindBy(xpath = "//a[contains(text(),'See all QA jobs')]")
    private WebElement seeAllJobsButton;

    @FindBy(id = "select2-filter-by-location-container")
    private WebElement locationFilter;

    @FindBy(id = "select2-filter-by-department-container")
    private WebElement departmentFilter;

    @FindBy(css = "div.position-list-item, div.job-item, li.job")
    private List<WebElement> jobListItems;

    private By jobPositionRelative = By.xpath("//span[contains(text(),'Department')]");
    private By jobDepartmentRelative = By.xpath("//span[contains(text(),'Department')]");
    private By jobLocationRelative = By.xpath(".//a[contains(text(),'position-location')]");

    private By viewRoleButtonRelative = By.xpath("//a[contains(text(),'View Role')]");

    public QAPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void clickSeeAllJobs() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(seeAllJobsButton)).click();
        } catch (Exception e) {
            By alt = By.xpath("//a[contains(text(),'jobs')]");
            wait.until(ExpectedConditions.elementToBeClickable(alt)).click();
        }
    }

    public void filterIstanbul() {
        try {
            if (locationFilter != null) {
                locationFilter.click();
            }
        } catch (Exception ignored) {}
        By istanbulOpt = By.xpath("//li[contains(text(),'Istanbul, Turkiye')]");
        wait.until(ExpectedConditions.elementToBeClickable(istanbulOpt)).click();
    }

    public void filterQA() {
        try {
            if (departmentFilter != null) {
                departmentFilter.click();
            }
        } catch (Exception ignored) {}
        By qaOpt = By.xpath("//li[contains(text(),'Quality Assurance')]");
        wait.until(ExpectedConditions.elementToBeClickable(qaOpt)).click();
    }

    public List<WebElement> getJobList() {
        return jobListItems;
    }

    public boolean validateJobTexts() {
        List<WebElement> jobs = getJobList();
        if (jobs == null || jobs.isEmpty()) return false;

        for (WebElement job : jobs) {
            String posText = "";
            String depText = "";
            String locText = "";

            try {
                WebElement p = job.findElement(jobPositionRelative);
                posText = p.getText();
            } catch (Exception ignored) {}

            try {
                WebElement d = job.findElement(jobDepartmentRelative);
                depText = d.getText();
            } catch (Exception ignored) {}

            try {
                WebElement l = job.findElement(jobLocationRelative);
                locText = l.getText();
            } catch (Exception ignored) {}

            if (!posText.toLowerCase().contains("Quality Assurance") && !posText.toLowerCase().contains("qa")) return false;
            if (!depText.toLowerCase().contains("Quality Assurance") && !depText.toLowerCase().contains("qa")) return false;
            if (!locText.toLowerCase().contains("Istanbul, Turkiye")) return false;
        }
        return true;
    }

    public void clickFirstViewRole() {
        List<WebElement> jobs = getJobList();
        if (jobs == null || jobs.isEmpty()) throw new RuntimeException("No jobs found to click View Role.");
        WebElement first = jobs.get(0);
        actions.moveToElement((WebElement) viewRoleButtonRelative).perform();
        WebElement btn = first.findElement(viewRoleButtonRelative);
        wait.until(ExpectedConditions.elementToBeClickable(btn)).click();
    }
}
