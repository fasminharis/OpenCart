package pagedetails;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrderHistory {
	WebDriver driver;

	@FindBy(xpath = "//*[@id=\"top-links\"]/ul/li[2]")
	WebElement myaccount;

	@FindBy(xpath = "//*[@id=\"top-links\"]/ul/li[2]/ul/li[2]/a")
	WebElement login;

	@FindBy(xpath = "//input[@id='input-email']")
	WebElement lemail;

	@FindBy(name = "password")
	WebElement lpass;

	@FindBy(xpath = "//*[@id=\"content\"]/div/div[2]/div/form/input")
	WebElement loginbtn;

	@FindBy(xpath = "//*[@id=\"top-links\"]/ul/li[2]/ul/li[2]/a")
	WebElement orderhistory;

	@FindBy(xpath = "//*[@id=\"top-links\"]/ul/li[2]/ul/li[3]/a")
	WebElement transactions;

	public OrderHistory(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void gethistory() throws InterruptedException {
		myaccount.click();
		Thread.sleep(1000);
//		login.click();
//		Thread.sleep(1000);
//		lemail.sendKeys("sinu234@gmail.com");
//		Thread.sleep(1000);
//		lpass.sendKeys("sinu@t96");
//		Thread.sleep(1000);
//		loginbtn.click();
//		Thread.sleep(1000);
//		myaccount.click();
//		Thread.sleep(1000);
		orderhistory.click();
		Thread.sleep(3000);

	}

	public void transactions() throws InterruptedException {
		Thread.sleep(2000);
		myaccount.click();
		Thread.sleep(1000);
		transactions.click();
		Thread.sleep(2000);
	}

}
