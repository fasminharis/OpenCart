package pagedetails;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class ForgotPassword {
	WebDriver driver;
	@FindBy(xpath = "//*[@id=\"top-links\"]/ul/li[2]")
	WebElement myaccount;

	@FindBy(xpath = "//*[@id=\"top-links\"]/ul/li[2]/ul/li[2]/a")
	WebElement login;
	
	@FindBy(xpath="/html[1]/body[1]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[2]/a[1]")
	WebElement forgotpwd;
	
	@FindBy(xpath = "//input[@id='input-email']")
	WebElement emailfpwd;
	
	@FindBy(xpath="//*[@id=\"content\"]/form/div/div[2]/input")
	WebElement continuefp;
	
	public ForgotPassword(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	public void inputcredentials(String emid) throws InterruptedException {
		myaccount.click();
		Thread.sleep(3000);
		login.click();
		forgotpwd.click();
		emailfpwd.sendKeys(emid);
		continuefp.click();
		
	}

}
