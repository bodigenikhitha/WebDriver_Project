package qedge.march11;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScript_Locating {

	public static void main(String[] args) throws InterruptedException {
		// create instance object
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		JavascriptExecutor js = (JavascriptExecutor)driver;
		//launch url
		js.executeScript("window.location= 'http://orangehrm.qedgetech.com/'");
		Thread.sleep(2000);
		js.executeScript("document.querySelector(\"#txtUsername\").value='Admin'");
		js.executeScript("document.getElementById('txtPassword').value='Qedge123!@#'");
		js.executeScript("document.querySelector('#btnLogin').click()");
		Thread.sleep(5000);
		String Expected ="dashboard";
		String Actual = js.executeScript("return document.URL").toString();
		if(Actual.contains(Expected))
		{
			System.out.println("Login Success   "+Expected+"         "+Actual+"    "+"Test Pass");
		}
		else
		{
			String Error_Message = js.executeScript("return document.querySelector('#spanMessage').innerHTML").toString();
			System.out.println(Error_Message+"     "+Expected+"     "+Actual+"   "+"Test Fail");
		}
		Thread.sleep(5000);
		driver.quit();
		}

		}


