package qedge.march3;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verify_Url {
    //Verify Url contains https:// protocol using getCurrentUrl Method
		public static void main(String[] args) throws InterruptedException {
			//create instance object
			WebDriver dr = new ChromeDriver();
			dr.manage().window().maximize();
			dr.manage().deleteAllCookies();
			//launch url
			dr.get("http://facebook.com");
			Thread.sleep(1000);
			String Expected = "https://";
			String Actual = dr.getCurrentUrl();
			if(Actual.startsWith(Expected))
			{
				System.out.println("Url is Secured  "+Expected+"    "+Actual+"   "+"test Pass");
			}
			else
			{
				System.out.println("Url is Not Secured  "+Expected+"    "+Actual+"   "+"test Fail");
				
			}
			dr.quit();
		}
	
}


