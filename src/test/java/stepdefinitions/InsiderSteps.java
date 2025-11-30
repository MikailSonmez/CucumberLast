package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import utils.DriverManager;
import static org.junit.Assert.*;

import pages.*;

public class InsiderSteps {

    WebDriver driver = DriverManager.getDriver();

    HomePage homePage = new HomePage(driver);
    CareersPage careersPage = new CareersPage(driver);
    QAPage qaPage = new QAPage(driver);
    JobDetailsPage jobDetailsPage = new JobDetailsPage(driver);

    @Given("the user visits Insider homepage")
    public void visitHomePage() {
        driver.get("https://useinsider.com/");
        assertTrue(homePage.isHomePageOpened());
    }

    @When("the user navigates to Careers page")
    public void navigateToCareers() {
        homePage.openCompanyMenu();
        homePage.selectCareers();
    }

    @Then("locations, teams, and life at Insider sections should be visible")
    public void verifySections() {
        assertTrue(careersPage.isLocationsDisplayed());
        assertTrue(careersPage.isTeamsDisplayed());
        assertTrue(careersPage.isLifeAtInsiderDisplayed());
    }

    @When("the user filters QA jobs in Istanbul")
    public void filterJobs() {
        careersPage.goToQAPage();
        qaPage.clickSeeAllJobs();
        qaPage.filterIstanbul();
        qaPage.filterQA();
    }

    @Then("QA job list should be visible")
    public void verifyJobListExists() {
        assertTrue(qaPage.getJobList().size() > 0);
    }

    @Then("all jobs should have correct QA role details")
    public void verifyJobTexts() {
        assertTrue(qaPage.validateJobTexts());
    }

    @When("the user clicks View Role")
    public void clickViewRole() {
        qaPage.clickFirstViewRole();
    }

    @Then("the user should be redirected to the Lever application page")
    public void verifyLeverPage() {
        assertTrue(jobDetailsPage.isLeverPage());
    }
}
