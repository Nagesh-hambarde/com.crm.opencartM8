package com.crm.POM;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LandingPage {
	
	@FindBy(className="navbar-brand")
	private WebElement OpenCart;
	
	@FindBy(xpath="//a[text()='Features'][1]")
	private WebElement featurs;
	

	@FindBy(xpath="//a[text()='Demo'][1]")
	private WebElement demo;
	
	@FindBy(xpath="//a[text()='Marketplace'][1]")
	private WebElement marketplace;
	
	@FindBy(xpath="//a[text()='Blog'][1]")
	private WebElement blog;
	
	@FindBy(xpath="//a[text()='Download'][1]")
	private WebElement download;
	
	@FindBy(xpath="//li[@class='dropdown']")
	private WebElement resources ;
	
	@FindBy(xpath="//a[text()='Login'][1]")
	private WebElement login;
	
	@FindBy(xpath="//a[text()='Register'][1]")
	private WebElement register;
	
	@FindBy(xpath="//a[text()='Start now'][1]")
	private WebElement startNow;
	
	@FindBy(xpath="//a[text()='Quick Guide'][1]")
	private WebElement quickGuide;
	
	@FindBy(css=".btn.btn-white.btn-xl")
	private WebElement freeDownload;
	
	@FindBy(xpath="//a[text()='View Demo'][1]")
	private WebElement viewDemo;
	
	@FindBy(xpath="//a[text()='Get Started'][1]")
	 private WebElement getStarted;
	
	@FindBy(xpath="//div[@class='page-header']/../ul/li/a")
	private List<WebElement> localBusinesses;
	
	@FindBy(xpath="//a[text()='Visit Marketplace'][1]")
	 private WebElement visitMarketplace;
	
	@FindBy(xpath="//a[text()='Visit All'][1]")
	 private WebElement visitAll;
	
	@FindBy(xpath="//a[text()='Learn More'][1]")
	 private WebElement MS_LearnMore;
	
	@FindBy(xpath="//a[text()='Learn More'][2]")
	 private WebElement DS_LearnMore;
	
	@FindBy(xpath="//div[@class='col-md-12']/ul/li/a")
	private List<WebElement> featuredPressBy;
	
	@FindBy(xpath="//div[@class='col-sm-2'][1]/section/ul/li/a")
	private List<WebElement> footerOpenCart;
	
	@FindBy(xpath="//div[@class='col-sm-2'][2]/section/ul/li/a")
	private List<WebElement> footerCompany;
	
	@FindBy(xpath="//div[@class='col-sm-2'][3]/section/ul/li/a")
	private List<WebElement> footerSupport ;
	
	@FindBy(xpath="//div[@class='col-sm-2'][4]/section/ul/li/a")
	private List<WebElement> footerResources ;
	
	@FindBy(id="newsletter")
	private WebElement footerNewsLetter;
	
	@FindBy(xpath="//div[@id='social']ul/li[1]")
	private WebElement marketingPartnerImg;
	
	@FindBy(xpath="//div[@id='social']ul/li[2]")
	private WebElement linkedin;
	
	@FindBy(xpath="//div[@id='social']ul/li[3]")
	private WebElement facebook;
	
	@FindBy(xpath="//div[@id='social']ul/li[4]")
	private WebElement twitter;
	
public LandingPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public  WebElement getOpenCart() {
	return  OpenCart ;
}

public WebElement getFeaturs() {
	return  featurs ;
}

public WebElement getDemo() {
	return  demo ;
}

public WebElement getMarketplace() {
	return  marketplace ;
}

public WebElement getBlog() {
	return  blog;
}


public WebElement getDownload() {
	return  download ;
}

public WebElement getResources() {
	return  resources ;
}

public WebElement getLogin() {
	return  login ;
}

public WebElement getRegister() {
	return  register;
}

public WebElement getStartNow() {
	return startNow;
}

public WebElement getQuickGuide() {
	return  quickGuide ;
}

public WebElement getFreeDownload() {
	return  freeDownload;
}

public WebElement getViewDemo() {
	return  viewDemo ;
}

public WebElement getGetStarted() {
	return  getStarted;
}

public List<WebElement> getLocalBusinesses() {
	return  localBusinesses;
}

public WebElement getVisitMarketplace() {
	return  visitMarketplace;
}

public WebElement getVisitAll() {
	return  visitAll;
}

public  WebElement getMS_LearnMore() {
	return  MS_LearnMore;
}

public  WebElement getDS_LearnMore() {
	return  DS_LearnMore;
}

public List<WebElement> getFeaturedPressBy() {
	return  featuredPressBy;
}

public List<WebElement> getFooterOpenCart() {
	return footerOpenCart;
}

public List<WebElement> getFooterCompany() {
	return footerCompany;
}

public List<WebElement> getFooterSupport() {
	return footerSupport;
}

public List<WebElement> getFooterResources() {
	return footerResources;
}

public WebElement getFooterNewsLetter() {
	return footerNewsLetter;
}

public WebElement getMarketingPartnerImg() {
	return marketingPartnerImg;
}
}