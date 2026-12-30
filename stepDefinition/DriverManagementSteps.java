package stepDefinition;

import org.testng.Assert;

import DriverFactory.DriverFactory;
import Pages.DriverManagementPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DriverManagementSteps {
	private DriverManagementPage page;
	
    private DriverManagementPage driverManagementPage() {
    	if (page == null) {
    		page = new DriverManagementPage(DriverFactory.getDriver());
    	}
    	return page;
}
    
@When("user opens the Driver Management page")
public void openDriverManagement() {
	driverManagementPage().clickDriverManagement();
	
}

@Then("drivers page should be displayed")
public void verifyDriversPage() {
	Assert.assertTrue(driverManagementPage().isDriversPageDisplayed(), "Drivers page is not displayed");
}

@Then("driver management buttons should be displayed")
public void verifyButtons() {
	Assert.assertTrue(driverManagementPage().isButtonsDisplayed(),"Buttons are not displayed");
}

@When("user clicks the Add Driver button")
public void clickAddDriver() {
	driverManagementPage().clickAddDriver();
}

@Then("add driver form should be displayed")
public void verifyForm() {
	Assert.assertTrue(driverManagementPage().isFormDisplayed(), "Add driver form is not displayed");
}

@When("user enters name {string}")
public void enterName(String value) {
	driverManagementPage().enterName(value);
}

@When("user enters mobile number {string}")
public void enterMobile(String value) {
	driverManagementPage().enterMobile(value);
}


@When("user enters emergency number {string}")
public void enterEmergency(String value) {
	driverManagementPage().enterEmergency(value);
}

@When("user enters date of birth {string}")
public void enterDob(String value) {
	driverManagementPage().enterDob(value);
}

@When("user enters aadhaar number {string}")
public void enterAadhaar(String value) {
	driverManagementPage().enterAadhaar(value);
}

@When("user enters licence number {string}")
public void enterLicence(String value) {
	driverManagementPage().enterLicence(value);
}

@When("user enters licence expiry {string}")
public void enterExpiry(String value) {
	driverManagementPage().enterExpiry(value);
}

@When("user selects terminal {string}")
public void selectTerminal(String value) {
	driverManagementPage().selectTerminal(value);
}

@When("user selects corridor {string}")
public void selectCorridor(String value) {
	driverManagementPage().selectCorridor(value);
}

@When("user selects shift {string}")
public void selectshift(String value) {
	driverManagementPage().selectShift(value);
}

@When("user clicks the submit driver button") 
public void clickSubmitDriver() {
	driverManagementPage().clickSubmit();
}

@When("user enters valid driver details")
public void enterValidDetails() {
	driverManagementPage().fillDriverDetails("none", "");
}

@When("user enters driver details with {string} as {string}")
public void enterInvalidDetails(String field, String value) {
	driverManagementPage().fillDriverDetails(field, value);
}

@Then("driver name should be listed")
public void verifyDriverListed() {
	Assert.assertTrue(driverManagementPage().isDriverListed(), "Driver is not listed");

}
@Then("driver validation message {string} should be shown")
public void verifyValidationMessage(String error) {
	if (!error.isEmpty() ) {
		Assert.assertTrue(driverManagementPage().isErrorShown(error), "Error not shown: " + error);
	}
	Assert.assertTrue(driverManagementPage().isFormStillOpen(), "Form closed, driver may have been added");
	
}

@When("user selects the checkbox of the added driver")
public void selectAddedDriver() {
	driverManagementPage().selectAddDriver();
}

@When("user clicks the Edit button")
public void clickEdit() {
	driverManagementPage().clickEdit();
}

@Then("edit driver form should be displayed")
public void verifyEditForm() {
	Assert.assertTrue(driverManagementPage().isEditFormDisplayed(), "Edit driver form is not displayed");
}

@When("user changes the driver name")
public void changeDriverName() {
	driverManagementPage().changeDriverName();	
}

@When("user clicks the Save Changes button")
public void clickSaveChanges() {
	driverManagementPage().clickSaveChanges();
}

@Then("updated driver name should be listed")
public void verifyUpdatedName() {
	Assert.assertTrue(driverManagementPage().isDriverListed(), "Updated driver name is not listed");
}

@When("user clicks the Delete button")
public void clickDelete() {
	driverManagementPage().clickDelete();
}

@Then("delete confirmation popup should show the driver name")
public void verifyDeletePopup() {
	Assert.assertTrue(driverManagementPage().isPopupShowingName(), "Popup does not show the driver name");
}

@When("user clicks OK on the popup")
public void acceptPopup() {
	driverManagementPage().acceptPopup();
}

@When("user clicks Cancel on the popup")
public void dismissPopup() {
	driverManagementPage().dismissPopup();
}

@Then("deleted driver should not be listed")
public void verifyDriverRemoved() {
	Assert.assertTrue(driverManagementPage().isDriverRemoved(), "Driver is still listed");
}

@When("user clicks the {string} tab")
public void clickTab(String tab) {
	driverManagementPage().clickTab(tab);
}

@Then("{string} tab should be selected")
public void verifyTab(String tab) {
	Assert.assertTrue(driverManagementPage().isTabSelected(tab), tab + "tab is not selected");
}

@When("user selects {string} from the Zone filter")
public void selectZone(String zone) {
	driverManagementPage().selectZone(zone);
}

@Then("{string} should be selected in the Zone filter")
public void verifyZone(String zone) {
	Assert.assertEquals(driverManagementPage().getSelectedZone(), zone);
}

@When("user selects {string} from the Shift filter")
public void selectShiftFilter(String shift) {
	driverManagementPage().selectShiftFilter(shift);
}

@Then("{string} should be selected in the Shift filter")
public void verifyShiftFilter(String Shift) {
	Assert.assertEquals(driverManagementPage().getSelectedShiftFilter(),Shift);
}

}


	



