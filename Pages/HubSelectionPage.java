package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.Elementutils;

public class HubSelectionPage {
	
	
	
	private Elementutils utils;
	
	//Locators
	private By pageHeading=By.xpath("//*[contains(text(),'Select operational hub')]");
	private By launchButton=By.xpath("//button[contains(.,'Launch Operations Dashboard')]");
	
	//constructor
	public HubSelectionPage(WebDriver driver) {
		this.utils=new Elementutils(driver);
	}
	
	//pagecheck
	
	public boolean isHubPageDisplayed() {
		try {
			utils.waitForUrlContains("/auth/selecthub");
			return utils.isDisplayed(pageHeading);
		}catch(Exception e) {
			return false;
		}
	}
	
	private By hubOption(String hubName) {
		return By.xpath("//*[contains(text(), '" + hubName + "')]");
	}

	public boolean ishubDisplayed(String hubName) {
		return utils.isDisplayed(hubOption(hubName));
	}
	
	public void selectHub(String hubName) {
		utils.click(hubOption(hubName));
	}

	
	public String getCurrentUrl(){
		return utils.getCurrentUrl();
	}
	
	public void clickLaunchDashboard() {
		utils.click(launchButton);
	}

}
