package pagedetails;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WishList {
	WebDriver driver;

	@FindBy(xpath = "//*[@id=\"search\"]/input")
	WebElement searchbox;

	@FindBy(xpath = "//*[@id=\"top-links\"]/ul/li[2]")
	WebElement myaccount;

	@FindBy(xpath = "//*[@id=\"top-links\"]/ul/li[2]/ul/li[5]/a")
	WebElement logout;

	@FindBy(xpath = "//*[@id=\"search\"]/span/button")
	WebElement searchbtn1;

	@FindBy(name = "category_id")
	WebElement category;

	@FindBy(name = "sub_category")
	WebElement subcat;

	@FindBy(name = "description")
	WebElement description;

	@FindBy(id = "button-search")
	WebElement searchbtn2;

	@FindBy(xpath = "//*[@id=\"content\"]/div[3]/div[1]/div/div[2]/div[2]/button[2]")
	WebElement wishlist;
	// input[@id='input-email']
	@FindBy(xpath = "//input[@id='input-email']")
	WebElement lemail;

	@FindBy(name = "password")
	WebElement lpass;

	@FindBy(xpath = "//*[@id=\"content\"]/div/div[2]/div/form/input")
	WebElement loginbtn;

	@FindBy(id = "wishlist-total")
	WebElement gotowishlist;

	@FindBy(xpath = "/html/body/div[2]/ul/li[1]/a")
	WebElement homeicon;

	public WishList(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void search(String item) throws InterruptedException {
		Thread.sleep(2000);
		searchbox.clear();
		searchbox.sendKeys(item);
		Thread.sleep(1000);
		searchbtn1.click();
		Thread.sleep(1000);
		Select c = new Select(category);
		c.selectByValue("24");
		Thread.sleep(1000);
		subcat.click();
		Thread.sleep(1000);
		description.click();
		Thread.sleep(2000);
		searchbtn2.click();
	}

	public void addtowishlist() throws InterruptedException {
		Thread.sleep(2000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 400)", "");
		Thread.sleep(1000);
		wishlist.click();
		Thread.sleep(1000);
		gotowishlist.click();
		Thread.sleep(1000);

	}

	public void loginfromwishlist() throws InterruptedException {
		lemail.sendKeys("sinu234@gmail.com");
		Thread.sleep(1000);
		lpass.sendKeys("sinu@t96");
		Thread.sleep(1000);
		loginbtn.click();
       
        
	}

	public void gotohome() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(homeicon));// due to elementclickinterceptedexception
		//JavascriptExecuter js = (JavascriptExecuter)driver;
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", homeicon);
		homeicon.click();
		Thread.sleep(3000);
	}

}
