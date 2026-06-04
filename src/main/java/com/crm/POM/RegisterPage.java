package com.crm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	
	@FindBy(xpath="(//a[text()='Register'])[2]")
	private WebElement register;
	
	@FindBy(id="input-username")
	private WebElement username;
	
	@FindBy(id="input-firstname")
	private WebElement firstname;
	
	@FindBy(id="input-lastname")
	private WebElement lastname;
	
	@FindBy(id="input-email")
	private WebElement email;
	
	@FindBy(id="input-country")
	private WebElement country;
	
	@FindBy(id="input-password")
	private WebElement password;
	

	
	public RegisterPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getRegister() {
		return  register;
	}
	
	public WebElement getUsernName() {
		return  username;
	}
	
	public WebElement getFirstName() {
		return  firstname;
	}
	
	public WebElement getLastName() {
		return  lastname;
	}
	
	public WebElement getEmail() {
		return  email;
	}
	
	public WebElement getCountry() {
		return  country;
	}
	
	public WebElement getPassword() {
		return  password;
	}
}