package com.Pom_Class;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pom_Class {
	WebDriver driver;

	public Pom_Class(WebDriver driver1) {
		this.driver = driver1;
		PageFactory.initElements(driver1, this);
	}

	// login link click
	@FindBy(xpath = "//a[normalize-space()='Log in']")
	WebElement clickloginLink;

	// Getter
	public WebElement getclickloginLink() {
		return clickloginLink;
	}

	// Setter
	public void setclickloginLink(WebElement e) {
		this.clickloginLink = e;
	}

	// enter email
	@FindBy(xpath = "//input[@id='Email']")
	WebElement emailBox;

	// Getter
	public WebElement getemailBox() {
		return emailBox;
	}

	// Setter
	public void setemailBox(WebElement e) {
		this.emailBox = e;
	}

	// -------------------------------------------------------------------------------------------------

	// enter Password
	@FindBy(xpath = "//input[@id='Password']")
	WebElement passwordBox;

	// Getter
	public WebElement getpasswordBox() {
		return passwordBox;
	}

	// Setter
	public void setpasswordBox(WebElement e) {
		this.passwordBox = e;
	}

	// -------------------------------------------------------------------------------------------------

	// click Login button
	@FindBy(xpath = "//input[@value='Log in']")
	WebElement clickLoginButton;

	// Getter
	public WebElement getclickLoginButton() {
		return clickLoginButton;
	}

	// Setter
	public void setclickLoginButton(WebElement e) {
		this.clickLoginButton = e;
	}

	// Entered Home page
	@FindBy(xpath = "//a[text()='93618kavi@gmail.com']")
	WebElement enterHomePage;

	// Getter
	public WebElement getenterHomePage() {
		return enterHomePage;
	}

	// Setter
	public void setenterHomePage(WebElement e) {
		this.enterHomePage = e;
	}

	// In Home page text
	@FindBy(xpath = "//strong[text()='Featured products']")
	WebElement HomePageText;

	// Getter
	public WebElement getHomePageText() {
		return HomePageText;
	}

	// Setter
	public void setHomePageText(WebElement e) {
		this.HomePageText = e;
	}

	// -------------------------------------------------------------------------------------------------

	// Search valid product
	@FindBy(xpath = "//input[@id='small-searchterms']")
	WebElement searchBox;

	// Getter
	public WebElement getsearchBox() {
		return searchBox;
	}

	// Setter
	public void setsearchBox(WebElement e) {
		this.searchBox = e;
	}

	// -------------------------------------------------------------------------------------------------

	// click Search button
	@FindBy(xpath = "//input[@value='Search']")
	WebElement searchButton;

	// Getter
	public WebElement getsearchButton() {
		return searchButton;
	}

	// Setter
	public void setsearchButton(WebElement e) {
		this.searchButton = e;
	}

	// -------------------------------------------------------------------------------------------------

	// Search Result displayed
	@FindBy(xpath = "//h2[@class='product-title']/child::a")
	WebElement searchResult;

	// Getter
	public WebElement getsearchResult() {
		return searchResult;
	}

	// Setter
	public void setsearchResult(WebElement e) {
		this.searchResult = e;
	}

}
