package com.crm.OrangeHRMPom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPom {

	@FindBy(xpath = "(//button[@type='button'])[6]")
	private WebElement addPlus;
	
	@FindBy(xpath = "(//div[@class='oxd-select-wrapper'])[1]")
	private WebElement userRole;
	
	@FindBy(xpath = "(//div[@class='oxd-select-wrapper'])[2]")
	private WebElement status;
	
	@FindBy(xpath = "(//input[@type='password'])[1]")
	private WebElement password;
	
	@FindBy(xpath = "//input[@placeholder='Type for hints...']")
	private WebElement employeeName;
	
	@FindBy(xpath  = "(//input[@autocomplete='off'])[1]")
	private WebElement username;

	@FindBy(xpath = "(//input[@type='password'])[2]")
	private WebElement confirmPassword;
	
	@FindBy(xpath = "(//button[@type='submit'])[1]")
	private WebElement save;
	
	public AdminPom(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	
	public  WebElement addPlus()
	{
		return addPlus;
	}
	
	public WebElement userRole()
	{
		return userRole;
	}
	
	public WebElement status()
	{
		return status;
	}
	
	public WebElement password()
	{
		return password;
	}
	
	public WebElement employeeName()
	{
		return employeeName;
	}
	
	public WebElement username()
	{
		return username;
	}
	
	public WebElement confirmPassword()
	{
		return confirmPassword;
	}
	public WebElement save() {
		return save;
	}
}
	
