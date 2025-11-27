package pagedetails;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class ProductComparison {
	WebDriver driver;
	   
	@FindBy(xpath="//*[@id=\"content\"]/div[3]/div[1]/div/div[2]/div[2]/button[3]")
	WebElement prod1c;
	
	@FindBy(xpath="//*[@id=\"content\"]/div[3]/div[2]/div/div[2]/div[2]/button[3]")
	WebElement prod2c;
	
	@FindBy(xpath="//*[@id=\"compare-total\"]")
	WebElement comparepage;
	
	@FindBy(xpath="//*[@id=\"content\"]/table/tbody[2]/tr/td[3]/a")
	WebElement removeitem;
	
	@FindBy(xpath="//*[@id=\"content\"]/table/tbody[2]/tr/td[2]/input")
	WebElement addtocart;
	
	public ProductComparison(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void compareproduct() throws InterruptedException {
		
		Thread.sleep(3000);
		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
		prod1c.click();
		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(3000);
		prod2c.click();
		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(3000);
		comparepage.click();
		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(3000);
		removeitem.click();
		Thread.sleep(3000);
		addtocart.click();
		Thread.sleep(3000);
	}

}
