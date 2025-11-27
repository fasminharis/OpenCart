package pagedetails;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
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

	@FindBy(xpath = "//*[@id=\"top-links\"]/ul/li[2]/ul/li[5]/a")
	WebElement logout;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void inputcredentials(String eid, String pwd, int i, int rowCount) throws InterruptedException {
   
	    Thread.sleep(3000);
		myaccount.click();
	    Thread.sleep(3000);
		login.click();
	    Thread.sleep(2000);
		lemail.sendKeys(eid);
	    Thread.sleep(2000);
		lpass.sendKeys(pwd);
	    Thread.sleep(3000);
		loginbtn.click();

//		if(i!=rowCount) {
	    Thread.sleep(2000);
		myaccount.click();
	    Thread.sleep(2000);
		logout.click();
//		}
	}

}
