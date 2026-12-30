package Pages;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import utilities.Elementutils;
import utilities.FakerUtils;

public class DriverManagementPage {
	private WebDriver driver;
	private Elementutils utils;
	private String driverName;
	private String driverMobile;

	
	//locators - driver Page
	private By driverMenu = By.xpath("//a[@href='/app/drivermgmt']");
	private By pageTitle = By.xpath("//h1[normalize-space()='Drivers']");
	private By addDriverButton = By.xpath("//button[normalize-space()='+ Add Driver']");
	private By searchField = By.xpath("//input[starts-with(@placeholder, 'Search driver name')]");
	
	
	//locators - add driver form 
	private By formTitle = By.xpath("//h1[normalize-space()='Enroll New Driver']");
	private By nameField = By.xpath("//input[@placeholder='Amit Patil']");
	private By mobileField = By.xpath("//label[starts-with(normalize-space(),'Contact Mobile Number')]/following::input[@type='tel'][1]");
	private By emergencyField = By.xpath("//label[starts-with(normalize-space(), 'Emergency Contact Mobile Number')]/following::input[@type='tel'][1]");
	private By dobField = By.xpath("//label[normalize-space()='Date Of Birth']/following-sibling::input");
	private By aadhaarField = By.xpath("//label[normalize-space()='Aadhaar Card No.']/following::input[1]");
	private By licenceField = By.xpath("//input[@placeholder='Enter licence number']");
	private By expiryField = By.xpath("//label[normalize-space()='Licence Expiry Date']/following-sibling::input");
	private By terminalDropdown =By.xpath("//label[normalize-space()='Assigned Terminal Node']/following-sibling::select"); 
    private By corridorDropdown = By.xpath("//label[normalize-space()='Primary Operational Corridor']/following-sibling::select");
    private By submitButton = By.xpath("//form//button[@type='submit' and normalize-space()='Add Driver']");
    private By editButton = By.xpath("//button[normalize-space()='Edit']");
    private By deleteButton = By.xpath("//button[normalize-space()='Clear']/preceding-sibling::button[normalize-space()='Delete']");
    private By editTitle = By.xpath("//*[normalize-space()='Edit Driver']");
    private By saveButton = By.xpath("//button[normalize-space()='Save Changes']");
    private By zoneFilter = By.xpath("//label[normalize-space()='Zone:']/following-sibling::select");
    private By shiftFilter = By.xpath("//label[normalize-space()='Shift:']/following-sibling::select");
    
	//Constructor
    public DriverManagementPage(WebDriver driver) {
    	this.driver = driver;
    	this.utils  = new Elementutils(driver);
}
    public void clickDriverManagement() {
    	utils.click(driverMenu);
    }
       
   public boolean isDriversPageDisplayed() {
    	return utils.isDisplayed(pageTitle);
    	
    }
   
   public boolean isButtonsDisplayed() {
	  return utils.isDisplayed(addDriverButton) && utils.isDisplayed(searchField);
   }
    
    public void clickAddDriver() {
    	utils.click(addDriverButton);
   }
   
    public boolean isFormDisplayed() {
    	return utils.isDisplayed(formTitle);
   }
    
    public void enterName(String value) {
    	if (value.equals("name")) {
    		value = FakerUtils.getFirstName() + " " + FakerUtils.getLastName();
 }
    	driverName = value;
    	utils.type(nameField,  value);
   }
    
    public void enterMobile(String value) {
    	if (value.equals("mobile")) {
    		value = FakerUtils.getPhoneNumber();
 }
    	driverMobile = value;
    	utils.waitForPresence(mobileField).sendKeys(Keys.END, value);
   }
    
      public void enterEmergency(String value) {
    	if (value.equals("emergency")) {
    		value = FakerUtils.getPhoneNumber();
    	}
    	utils.waitForPresence(emergencyField).sendKeys(Keys.END, value);
    }
    
    public void enterDob(String value) {
    	if (value.equals("dob")) {
    		value = FakerUtils.getDateOfBirth();
    	}
    	utils.waitForPresence(dobField).sendKeys(value.replace("-", ""));
    }
    
    public void enterAadhaar(String value) {
    	if (value.equals("aadhaar")) {
    		value = FakerUtils.getAadhaarNumber();
    	}
    	utils.type(aadhaarField, value);
    }
    
    public void enterLicence(String value) {
    	if (value.equals("licence")) {
    		value = FakerUtils.getLicenceNumber();
    	}
    	utils.type(licenceField, value);
    }
    
    public void enterExpiry(String value) {
    	if (value.equals("expiry")) {
    		value = FakerUtils.getExpiryDate();
    	}
    	utils.waitForPresence(expiryField).sendKeys(value.replace("-", ""));
    }
    
    public void selectTerminal(String value) {
    	if (!value.isEmpty()) {
    		Select terminal = new Select(utils.waitForPresence(terminalDropdown));
    		for (WebElement option : terminal.getOptions()) {
    			System.out.println("OPTION: " + option.getText());
    		}
    		terminal.selectByVisibleText(value);
    	}
    }
    
    public void selectCorridor(String value) {
    	if (!value.isEmpty()) {
    		new Select(utils.waitForPresence(corridorDropdown)).selectByVisibleText(value);
    	}
    }
    
    public void selectShift(String value) {
    	utils.click(By.xpath("//p[normalize-space()='" + value + "']/ancestor::button"));
    }
    
    public void fillDriverDetails(String field, String value) {
    	enterName(field.equals("name") ? value : "name");
    	enterMobile(field.equals("mobile") ? value : "mobile");
    	enterEmergency(field.equals("emergency") ? value : "emergency");
    	enterDob(field.equals("dob") ? value : "dob");
    	enterAadhaar(field.equals("aadhaar") ? value : "aadhaar");
    	enterLicence(field.equals("licence") ? value : "licence");
    	enterExpiry(field.equals("expiry") ? value : "expiry");
    	selectTerminal(field.equals("terminal") ? value : "Bhiwandi central hub (BH-001)");
    	selectCorridor(field.equals("corridor") ? value : "Mumbai Central Corridor");
    	selectShift("Morning Shift");
    	
    }
    
     public void clickSubmit() {
    	utils.click(submitButton);
    }
    
   public boolean isErrorShown(String message) {
	   for (WebElement field :driver.findElements(By.cssSelector("form input:invalid, form select:invalid"))){
	   		if (field.getAttribute("validationMessage").contains(message)) {
	   			return true;
	   		}
	   }
	  return utils.isTextDisplayed(message);
	   }
   public boolean isFormStillOpen() {
	   try {
		   new WebDriverWait(driver, Duration.ofSeconds(5))
		       .until(ExpectedConditions.invisibilityOfElementLocated(formTitle));
		   return false;
	   } catch(TimeoutException e) {
		   return true;
	   }
   }
   
   public boolean isDriverListed() {
	   utils.waitForInvisibility(formTitle);
	   utils.waitForPresence(searchField).sendKeys(Keys.chord(Keys.CONTROL, "a"), driverMobile);
	   try {
		   new WebDriverWait(driver, Duration.ofSeconds(20))
		      .until(ExpectedConditions.visibilityOfElementLocated(
		    		  By.xpath("//tr[contains(.,'" + driverName + "')]")));
	   return true;
	   }
	   catch (TimeoutException e) {
		   return false;
	   }
}
  public void selectAddDriver() {
	  utils.click(By.xpath("//tr[contains(.,'" + driverName + "')]//input[@type='checkbox']"));
	  }
  
  public void clickEdit() {
	  utils.click(editButton);
  }
  
  public boolean isEditFormDisplayed() {
	  return utils.isDisplayed(editTitle);
  }
   
  public void changeDriverName() {
	  driverName = FakerUtils.getFirstName() + " " + FakerUtils.getLastName();
	  utils.waitForPresence(nameField).sendKeys(Keys.chord(Keys.CONTROL, "a"), driverName);
  }
  
  public void clickSaveChanges() {
	  utils.click(saveButton);
	  utils.waitForInvisibility(editTitle);
  }
  
  public void clickDelete() {
	  utils.click(deleteButton);
  }
   
  public boolean isPopupShowingName() {
	  return new WebDriverWait(driver, Duration.ofSeconds(10))
			  .until(ExpectedConditions.alertIsPresent())
			  .getText().contains(driverName);
  }
  
  public void acceptPopup() {
	  new WebDriverWait(driver, Duration.ofSeconds(10))
	  .until(ExpectedConditions.alertIsPresent()).accept();
  }
  
  public void dismissPopup() {
	  new WebDriverWait(driver, Duration.ofSeconds(10))
	  .until(ExpectedConditions.alertIsPresent()).dismiss();
  }
  
  public boolean isDriverRemoved() {
	  utils.waitForPresence(searchField).sendKeys(Keys.chord(Keys.CONTROL, "a"), driverMobile);
	  try {
		  new WebDriverWait(driver, Duration.ofSeconds(20))
		  .until(ExpectedConditions.invisibilityOfElementLocated(
				  By.xpath("//tr[contains(.,'" + driverName + "')]")));
		  return true;
	  } catch (TimeoutException e) {
		  return false;
		  
	  }
  }
  
  public void clickTab(String tab) {
	  utils.click(By.xpath("//button[normalize-space(text())='" + tab + "']"));
}
  
  public boolean isTabSelected(String tab) {
	  try {
		  new WebDriverWait(driver, Duration.ofSeconds(10))
		  .until(ExpectedConditions.attributeContains(
				  By.xpath( "//button[normalize-space(text())='" + tab + "']"), "class", "bg-blue-600"));
		  return true;
	  } catch (TimeoutException e) {
		  return false;
	  }
  }
  
  public void selectZone(String zone) {
	  new Select(utils.waitForPresence(zoneFilter)).selectByVisibleText(zone);
  }
  
  public String getSelectedZone() {
	  return new Select(utils.waitForPresence(zoneFilter)).getFirstSelectedOption().getText();
  }
  
  public void selectShiftFilter(String shift) {
	  new Select(utils.waitForPresence(shiftFilter)).selectByVisibleText(shift);
  }
  
  public String getSelectedShiftFilter() {
	  return new Select(utils.waitForPresence(shiftFilter)).getFirstSelectedOption().getText();
			  
  }
  
}
