package pagedetails;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	// instance variable

		WebDriver driver;

		@FindBy(xpath = "//input[@id='input-firstname']")
		WebElement fname;

		@FindBy(id = "input-lastname")
		WebElement lname;

		@FindBy(xpath = "//*[@id=\"top-links\"]/ul/li[2]")
		WebElement myaccount;

		@FindBy(xpath = "//*[@id=\"top-links\"]/ul/li[2]/ul/li[1]/a")
		WebElement register;

		@FindBy(xpath = "//input[@id='input-email']")
		WebElement email;

		@FindBy(id = "input-telephone")
		WebElement telephone;

		@FindBy(id = "input-password")
		WebElement password;

		@FindBy(id = "input-confirm")
		WebElement conformpass;

		@FindBy(xpath = "//*[@id=\"content\"]/form/fieldset[3]/div/div/label[1]/input")
		WebElement subscribeyes;

		@FindBy(xpath = "//*[@id=\"content\"]/form/fieldset[3]/div/div/label[2]/input")
		WebElement subscribeno;

		@FindBy(xpath = "//*[@id=\"content\"]/form/div/div/input[1]")
		WebElement agreepolicy;

		@FindBy(xpath = "//*[@id=\"content\"]/form/div/div/input[2]")
		WebElement submitreg;

		@FindBy(xpath = "//*[@id=\"content\"]/div/div/a")
		WebElement continuebtn;

		@FindBy(xpath = "//*[@id=\"content\"]/h1")
		WebElement successmsg;

		@FindBy(xpath = "//*[@id=\"top-links\"]/ul/li[2]/ul/li[5]/a")
		WebElement logout;

		// constructor
		public RegisterPage(WebDriver driver) {
			//this.driver refer to current object 
			this.driver = driver;//assigns driver to current object driver
			PageFactory.initElements(driver, this);//initializes all the webElements located by @FindBy annotation in this current class using the driver
		}

		public String inputValues(String firstname, String lastname, String emailid, String telephoneno, String pass,
				String conpass, String subscribe) throws InterruptedException {

			myaccount.click();
			Thread.sleep(3000);
			register.click();
			fname.sendKeys(firstname);
			lname.sendKeys(lastname);
			email.sendKeys(emailid);
			telephone.sendKeys(telephoneno);
			password.sendKeys(pass);
			conformpass.sendKeys(conpass);

			if (subscribe.equalsIgnoreCase("Yes")) {
				subscribeyes.click();
			} else if (subscribe.equalsIgnoreCase("No")) {
				subscribeno.click();
			}

			boolean policy = agreepolicy.isSelected();
			if (!policy) {
				agreepolicy.click();
			}
			submitreg.click();
			Thread.sleep(3000);
			String successMessage = successmsg.getText();
			// System.out.println("MESSAGE"+successMessage);
			continuebtn.click();

			myaccount.click();
			logout.click();
			return successMessage;

		}

}
