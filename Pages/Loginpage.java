package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.pagefactory.ByAll;

import utilities.Elementutils;

public class Loginpage {

	private Elementutils utils;

	//locators
	private By pageTitle = By.xpath("//h1[text()='Sign in to RouteIQ']");
	private By orgCodeField=By.xpath("//input[@name='orgCode']");
	private By workEmailField = By.id("email");
	private By passwordField = By.id("password");
	private By signInButton= By.xpath("//button[text()='Sign in']");
	
	public Loginpage(WebDriver driver) {
		this.utils = new Elementutils(driver);
	}
	
	public boolean isLoginPageDisplayed() {
		return utils.isDisplayed(pageTitle);
	}
	
	public void enterOrgCode(String orgCode) {
		utils.type(orgCodeField,  orgCode);
	}
	
	public void enterWorkEmail(String email) {
		utils.type(workEmailField,  email);
	}
	
	public void enterPassword(String password) {
		utils.type(passwordField,  password);
	}
	
	
	public void clickSignIn() {
		utils.click(signInButton);
	}
	

	
	public void login(String orgCode, String email, String password) {
		enterOrgCode(orgCode);
		enterWorkEmail(email);
		enterPassword(password);
		clickSignIn();
		
	}
	
	public String getFieldMessage(String field) {
		return utils.waitForPresence(new ByAll(By.name(field), By.id(field)))
				.getDomProperty("validationMessage");
	}
	
}
