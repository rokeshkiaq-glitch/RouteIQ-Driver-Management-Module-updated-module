package stepDefinition;


import org.testng.Assert;


import DriverFactory.DriverFactory;
import Pages.DashboardPage;
import Pages.HubSelectionPage;
import Pages.Loginpage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.ConfigReader;



public class LoginSteps {
	
	private Loginpage loginPage;
	private HubSelectionPage hubPage;
	private DashboardPage dashboardPage;
	
	
	@Given("user is on the RouteIQ login page")
	public void openLoginPage() {
		loginPage = new Loginpage(DriverFactory.getDriver());
		Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page is not displayed");
	}
	@When("user enters organization code {string}")
	public void enterOrganizationCode(String orgCode) {
		loginPage.enterOrgCode(getValue(orgCode, "orgCode", "APP_ORGANIZATION_CODE"));
	}
	
	@When("user enters work email {string}")
	public void enterEmail(String email) {
		loginPage.enterWorkEmail(getValue(email, "workEmail", "APP_WORK_EMAIL"));
	}
	
	@When("user enters password {string}")
	public void enterUserPassword(String password) {
		loginPage.enterPassword(getValue(password, "password", "APP_PASSWORD"));
	}
	
	
	private String getValue(String input, String placeholder, String configKey) {
		return input.equals(placeholder) ? ConfigReader.get(configKey) : input;
	}
	
	
	@When("user clicks the Sign-in button")
	public void clickSignIn() {
		Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page is not displayed");
		loginPage.clickSignIn();
		
	}
	
	@Then("{string} should have no browser message")
	public void verifyNoBrowserMessage(String field) {
		Assert.assertEquals(loginPage.getFieldMessage(field), "", "Browser message shown: " + field);
	}
	
	@Then("user should stay on the login page")
	public void verifyStillonloginPage() {
    Assert.assertTrue(loginPage.isLoginPageDisplayed(), "User left the login page");
	}
	
	
	@Then("hub selection page should be displayed")
	public void verifyHubPage() {
		hubPage = new HubSelectionPage(DriverFactory.getDriver());
		Assert.assertTrue(hubPage.isHubPageDisplayed(),"Hub selection page is not displayed");
	}
	
	@When("user selects the configured hub")
	public void selectHub() {
		Assert.assertTrue(hubPage.isHubPageDisplayed(),"Hub selection page is not displayed");
		hubPage.selectHub(ConfigReader.get("hubName"));
	}
	
	@When("user clicks on Launch Operations Dashboard button")
	public void launchDashboard() {
		Assert.assertTrue(hubPage.isHubPageDisplayed(), "Hub selection page is not displayed");
		hubPage.clickLaunchDashboard();
	}
	
	@When("user clicks on the launch operation in hub page")
	public void launchFromHubPage() {
		hubPage = new HubSelectionPage(DriverFactory.getDriver());
		Assert.assertTrue(hubPage.isHubPageDisplayed(), "Hub selection page is not displayed");
		hubPage.selectHub(ConfigReader.get("hubName"));
		hubPage.clickLaunchDashboard();
	}
	
	@Then("operations dashboard page should be displayed")
	public void verifyDashboard() {
		dashboardPage = new DashboardPage(DriverFactory.getDriver());
		Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "operations dashboard is not displayed");
	}
	
	@Then("configured hub should be shown on the dashboard")
	public void verifySelectedHub() {
		Assert.assertTrue(dashboardPage.isSelectedHubDisplayed(ConfigReader.get("hubName")),
				"Selected hub is not shown");
	}
	
	

	
	
	
	
	
	

}