package testdetails;

import java.io.File;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import envdetailspkg.EnvDetails;
import pagedetails.AddtoCartandCheckout;
import pagedetails.ForgotPassword;
import pagedetails.LoginPage;
import pagedetails.OrderHistory;
import pagedetails.ProductComparison;
import pagedetails.RegisterPage;
import pagedetails.WishList;
import utilitiespkg.ExcelUtils;

public class TestDetials extends EnvDetails {
	@Test(priority=-1)
	public void titleverificationHome() {
		driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
		String expected="Your Store";
		String actual = driver.getTitle();
		Assert.assertEquals(actual,expected);
	}
	@Test(priority=0)
	public void titleverificationLogin() {
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		String expected="Account Login";
		String actual = driver.getTitle();
		Assert.assertEquals(actual,expected);
		
	}
	
	@Test(priority=1)
	public void titleverificationRegister() {
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/register");
		String expected="Register Account";
		String actual = driver.getTitle();
		Assert.assertEquals(actual,expected);
		
	}
	
	
	@Test(priority=2)
	public void titleverificationCart() {
		driver.get("https://tutorialsninja.com/demo/index.php?route=checkout/cart");
		String expected="Shopping Cart";
		String actual = driver.getTitle();
		Assert.assertEquals(actual,expected);
		
	}
	

	
    @Test(priority=3)
	public void contentVerificationHome(){
    	driver.get("https://tutorialsninja.com/demo/");
        String src = driver.getPageSource();
        
     //   List<String> expectedProducts = Arrays.asList("Desktops", "Laptops & Notebooks", "Components", "Tablets", "Software", "Phones & PDAs", "Cameras", "MP3 Players");
     
//        for (int i = 0; i < expectedProducts.size(); i++) {
//        	String expected = expectedProducts.get(i);
//            Assert.assertTrue(src.contains(expected));
//        }
        Assert.assertTrue(src.contains("Qafox.com"));
	}
    
	@Test(priority=4)
	public void registeruser() throws InterruptedException {
		RegisterPage p1 = new RegisterPage(driver);

		String xl = "D:\\ProjectApril2025.xlsx";
		String Sheet = "Registration";
		int rowCount = ExcelUtils.getRowCount(xl, Sheet);
		System.out.println(rowCount);

		for (int i = 1; i < rowCount; i++) {
			String firstname = ExcelUtils.getCellValue(xl, Sheet, i, 0);
			System.out.println("First name = " + firstname);
			String lastname = ExcelUtils.getCellValue(xl, Sheet, i, 1);
			System.out.println("Last name = " + lastname);
			String emailid = ExcelUtils.getCellValue(xl, Sheet, i, 2);

			String telephoneno = ExcelUtils.getCellValue(xl, Sheet, i, 3);

			String pass = ExcelUtils.getCellValue(xl, Sheet, i, 4);

			String conpass = ExcelUtils.getCellValue(xl, Sheet, i, 5);

			String subscribe = ExcelUtils.getCellValue(xl, Sheet, i, 6);

			Thread.sleep(10000);
			// Passing parameters
			 
		//	p1.inputValues(firstname, lastname, emailid, telephoneno, pass, conpass, subscribe);
			String successMessage = p1.inputValues(firstname, lastname, emailid, telephoneno, pass, conpass, subscribe);
			
		//	String successMessage = p1.successornot();
			
	        Assert.assertEquals(successMessage,"Your Account Has Been Created!", "Registration form failed to submit correctly.");

		}
	}

	@Test(dependsOnMethods= {"registeruser"},priority=5)
	//@Test(enabled=false)
	public void login() throws InterruptedException {
		LoginPage p2 = new LoginPage(driver);
		String x1 = "D:\\ProjectApril2025.xlsx";
		String Sheet = "Login";
		int rowCount = ExcelUtils.getRowCount(x1, Sheet);
		System.out.println(rowCount);

		for (int i = 1; i < rowCount; i++) {
			String email = ExcelUtils.getCellValue(x1, Sheet, i, 0);
			System.out.println("loginemail" + email);
			String passw = ExcelUtils.getCellValue(x1, Sheet, i, 1);
			System.out.println("loginpassword = " + passw);

			Thread.sleep(5000);

			// Passing parameters

			p2.inputcredentials(email, passw, i, rowCount);

		}
	}

	//@Test(dependsOnMethods= {"login","registeruser"})
	@Test(priority=6)
	public void forgotpassword() throws InterruptedException {
		ForgotPassword fp = new ForgotPassword(driver);
		String emid = "abc@gmail.com";
		
		Thread.sleep(5000);

		fp.inputcredentials(emid);

   }
	
   @Test(priority=7)

   public void addtocartandCheckouttest() throws InterruptedException {
	   
	   AddtoCartandCheckout crt = new AddtoCartandCheckout(driver);
	   crt.sendtocart();
	   String fn="Anu";
	   String ln="M";
	   String add="Anu M, Kalluvalappil House, M S Road, Calicut";
	   String city="Calicut";
	   String pcode="675644";
	   
	   String successMessage = crt.checkout(fn,ln,add,city,pcode);
       Assert.assertEquals(successMessage,"Your order has been placed!");

   }
   
   @Test(priority=8)
   public void productwishlist() throws InterruptedException {
	   WishList w = new WishList(driver);
	   String item="Touch";
	   w.search(item);
	   w.addtowishlist();
	 //  w.loginfromwishlist();
	   
   }
   
   @Test(priority=9)
	public void titleverificationWishlist() throws InterruptedException {
		WishList w = new WishList(driver);
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/wishlist");
		String expected="My Wish List";
		//w.loginfromwishlist();
		String actual = driver.getTitle();
		Assert.assertEquals(actual,expected);
		w.gotohome();
		
	}
	
   @Test(priority=10)
   public void productcompare() throws InterruptedException {
	   WishList w = new WishList(driver);
	   ProductComparison comp = new ProductComparison(driver);
	   String item="Touch";
	   w.search(item);
	   comp.compareproduct();
   }
   
   @Test(dependsOnMethods= {"addtocartandCheckouttest"},priority=11)
   
   public void orderHistoryTransactions() throws InterruptedException {
	   OrderHistory order = new OrderHistory(driver);
	   order.gethistory();
	   order.transactions();
   }
   
   @Test(priority=12)
   public void pagescreenshot() throws Exception {
	driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
   	File src =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);// typecasting driver to TakesScreenshot interface
   	FileHandler.copy(src, new File("D://HomePageScreenshot.png"));
   	
   }
   @Test(priority=13)
   public void elementscreenshot() throws Exception {
	   AddtoCartandCheckout sc = new AddtoCartandCheckout(driver);
	   sc.getscreenshot();
   	
   }
   
   @Test(priority=14)
   public void brokenlinks() {
   	List<WebElement> li = driver.findElements(By.tagName("a")); //get all link tags
   	System.out.println("Total links:"+li.size());// get the number of link tags
   	
   	for(WebElement data:li) {//iterating each link tag
   		String links=data.getAttribute("href");// get the value of href, which contain link
   		String textlink = data.getText();// get the text given in the link tag
       	System.out.println(textlink+"\t"+links);//print it
           verifylinks(links);//method to verify the connection of links, so each link passed to verifylinks method to check its connection
   	}
   	
   }
   public void verifylinks(String u) {
   	try {
   	  URL ul = new URL(u);//create URL object and copy u to ul inorder to access methods in URL class
   	  HttpURLConnection con = (HttpURLConnection) ul.openConnection(); //type casting ul to http protocol
   	  con.setConnectTimeout(3000);//set timeout time as 3s
   	  con.connect();// try to connect to the link
//   	  if(con.getResponseCode()==200) {// if the response code is 200 then its a valid link
//   		  System.out.println("Valid "+u);
//   	  }
//   	  
   	  Assert.assertTrue(con.getResponseCode()==200);
   	  
//   	  else {
//   		  System.out.println("Invalid "+u);// otherwise invalid link
//
//   	  }
   	}
   	catch(Exception e){
   		System.out.println(e);
   	}
   	
   }
   
   
   
   @AfterTest
   
   public void closetest() {
	   driver.quit();
   }
	   

}
