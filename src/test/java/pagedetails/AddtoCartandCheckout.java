package pagedetails;


import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class AddtoCartandCheckout {
	
	WebDriver driver;

	@FindBy(xpath = "//*[@id=\"top-links\"]/ul/li[2]")
	WebElement myaccount;

	@FindBy(xpath = "//*[@id=\"top-links\"]/ul/li[2]/ul/li[2]/a")
	WebElement login;

	@FindBy(xpath = "//*[@id=\"top-links\"]/ul/li[2]/ul/li[5]/a")
	WebElement logout;

	@FindBy(xpath = "//input[@id='input-email']")
	WebElement lemail;

	@FindBy(name = "password")
	WebElement lpass;

	@FindBy(xpath = "//*[@id=\"content\"]/div/div[2]/div/form/input")
	WebElement loginbtn;

	@FindBy(xpath = "//*[@id=\"menu\"]/div[2]/ul/li[3]/a")
	WebElement components;

	@FindBy(xpath = "//*[@id=\"menu\"]/div[2]/ul/li[1]/a")
	WebElement desktops;

	@FindBy(xpath = "//*[@id=\"menu\"]/div[2]/ul/li[2]/a")
	WebElement lapandnote;

	@FindBy(xpath = "//*[@id=\"menu\"]/div[2]/ul/li[2]/div/a")
	WebElement showall;

	@FindBy(id = "list-view")
	WebElement listview;

	@FindBy(id = "input-sort")
	WebElement prdtsort;

	@FindBy(id = "input-limit")
	WebElement prdtlimit;
	@FindBy(xpath = "//*[@id=\"content\"]/div[4]/div[1]/div/div[2]/div[1]/h4/a")
	WebElement product;

	@FindBy(id = "input-option225")
	WebElement date;
//    @FindBy(xpath="//*[@id=\"product\"]/div[1]/div/span/button")
//    WebElement datebtn;
//    
//    @FindBy(xpath="/html/body/div[3]/div/div[1]/table/thead/tr[1]/th[2]")
//    WebElement datepicker;
//    
//    @FindBy(xpath="/html/body/div[3]/div/div[1]/table/thead/tr[1]/th[3]")
//    WebElement nextarrow;

//    @FindBy(xpath="/html/body/div[3]/div/div[1]/table/tbody/tr[2]/td")
//    List <WebElement> daylist;

	@FindBy(id = "input-quantity")
	WebElement qty;

	@FindBy(id = "button-cart")
	WebElement cartbtn;

	@FindBy(xpath = "//*[@id=\"cart\"]/button")
	WebElement opencart;

	@FindBy(xpath = "//*[@id=\"cart\"]/ul/li[2]/div/p/a[1]/strong")
	WebElement viewcart;

	@FindBy(xpath = "//*[@id=\"accordion\"]/div[2]/div[1]/h4/a")
	WebElement shippingandtax;

	@FindBy(id = "input-country")
	WebElement country;

	@FindBy(id = "input-zone")
	WebElement state;

	@FindBy(id = "input-postcode")
	WebElement postcode;

	@FindBy(id = "button-quote")
	WebElement getquote;

	@FindBy(id = "input-payment-firstname")
	WebElement billfname;

	@FindBy(id = "input-payment-lastname")
	WebElement billlname;

	@FindBy(id = "input-payment-address-1")
	WebElement billaddr;

	@FindBy(id = "input-payment-city")
	WebElement billcity;

	@FindBy(id = "input-payment-postcode")
	WebElement billpostcode;

	@FindBy(id = "input-payment-country")
	WebElement billcountry;

	@FindBy(id = "input-payment-zone")
	WebElement billstate;

	@FindBy(name = "shipping_method")
	WebElement shippingrate;

	@FindBy(id = "button-shipping")
	WebElement applyshipping;

	@FindBy(xpath = "//*[@id=\"content\"]/div[3]/div[2]/a")
	WebElement checkoutbtn;

	@FindBy(xpath = "//*[@id=\"collapse-payment-address\"]/div/form/div[3]/label/input")
	WebElement newaddress;

//	@FindBy(xpath="//*[@id=\"collapse-payment-address\"]/div/form/div[1]/label/input")
//	WebElement existingaddress;

	@FindBy(id = "button-payment-address")
	WebElement payaddr;

	@FindBy(id = "button-shipping-address")
	WebElement deladdr;

	@FindBy(id = "button-shipping-method")
	WebElement shipmethod;

	@FindBy(id = "button-payment-method")
	WebElement paymethod;

	@FindBy(xpath = "//*[@id=\"collapse-payment-method\"]/div/div[2]/div/input[1]")
	WebElement agree;

	@FindBy(id = "button-confirm")
	WebElement confirmpay;

	@FindBy(xpath = "//*[@id=\"content\"]/h1")
	WebElement ordersuccess;

	@FindBy(xpath = "//*[@id=\"content\"]/div/div/a")
	WebElement cntn;

	public AddtoCartandCheckout(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void sendtocart() throws InterruptedException {
		myaccount.click();
		Thread.sleep(3000);
		login.click();
		lemail.sendKeys("sinu234@gmail.com");
		lpass.sendKeys("sinu@t96");
		loginbtn.click();

		Actions action = new Actions(driver);// store details of driver to action

		// Performing the mouse hover action on the target element.
		action.moveToElement(components).perform();
		Thread.sleep(2000);
		action.moveToElement(desktops).perform();
		Thread.sleep(2000);
		lapandnote.click();
		Thread.sleep(3000);
		showall.click();
		Thread.sleep(3000);
		listview.click();
		Thread.sleep(3000);

		Select s = new Select(prdtsort);
		s.selectByVisibleText("Name (A - Z)");
		Thread.sleep(2000);

		Select s2 = new Select(prdtlimit);
		s2.selectByVisibleText("25");
		Thread.sleep(2000);
		JavascriptExecutor js = (JavascriptExecutor) driver;//typecasting driver to interface jse 
		js.executeScript("window.scrollBy(0, 500)", "");

		product.click();
		js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		// datebtn.click();

//		while(true) {
//			String month = datepicker.getText();
//			if(month.equals("May 2025")) {
//				break;
//			}
//			else {
//				nextarrow.click();//click the next arrow to choose next month
//			}
//		}
//		//choose day
//		for(WebElement dateElement:daylist) {
//			String date = dateElement.getText();
//			if(date.equals("5")) {
//				dateElement.click();
//			}
//		}
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		// wait.until(ExpectedConditions.elementToBeClickable(cartbtn));
		date.clear();
		date.sendKeys("2025-05-06");
		Thread.sleep(3000);//delay task
		qty.clear();
		Thread.sleep(1000);
		qty.sendKeys("2");
		Thread.sleep(1000);
		cartbtn.click();
		Thread.sleep(2000);

	}

	public void getscreenshot() throws IOException {
		File src = opencart.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src, new File("D://CartScreenshot.png"));

	}

	public String checkout(String fn, String ln, String add, String city, String pcode) throws InterruptedException {
		String mainWindowHandle;
		Thread.sleep(2000);
		opencart.click();
		Thread.sleep(2000);
		viewcart.click();
		Thread.sleep(2000);

		shippingandtax.click();
		Thread.sleep(2000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 500)", "");

		Select c = new Select(country);
		c.selectByVisibleText("India");
		Thread.sleep(3000);

		Select st = new Select(state);
		st.selectByVisibleText("Kerala");
		Thread.sleep(2000);
		postcode.clear();
		postcode.sendKeys("674344");
		Thread.sleep(2000);
		getquote.click();
		mainWindowHandle = driver.getWindowHandle();
		Set<String> windowHandles = driver.getWindowHandles();
		for (String handle : windowHandles) {
			if (!handle.equals(mainWindowHandle)) {
				driver.switchTo().window(handle);
				break;
			}
		}
		
		Thread.sleep(3000);
		shippingrate.click();
		Thread.sleep(2000);
		applyshipping.click();
		driver.switchTo().window(mainWindowHandle);
		Thread.sleep(2000);
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait1.until(ExpectedConditions.visibilityOf(checkoutbtn));
		checkoutbtn.click();

		// newaddress.click();

		Thread.sleep(2000);
		// billing address section after checkout
		try {
			billfname.sendKeys(fn);
			billlname.sendKeys(ln);
			billaddr.sendKeys(add);
			billcity.sendKeys(city);
			billpostcode.sendKeys(pcode);
			Select co = new Select(billcountry);
			co.selectByVisibleText("India");
			Select bs = new Select(billstate);
			bs.selectByVisibleText("Kerala");
			Thread.sleep(2000);
		} catch (Exception e) {
			System.out.println(e);
		}
		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait2.until(ExpectedConditions.visibilityOf(payaddr));
		payaddr.click();

		Thread.sleep(2000);
		deladdr.click();

//		Thread.sleep(2000);
		shipmethod.click();
		Thread.sleep(2000);
		agree.click();
		Thread.sleep(2000);
		paymethod.click();
		Thread.sleep(2000);
		confirmpay.click();
		Thread.sleep(2000);
		Thread.sleep(3000);
		String successMessage = ordersuccess.getText();
		cntn.click();
		return successMessage;
	}

}
