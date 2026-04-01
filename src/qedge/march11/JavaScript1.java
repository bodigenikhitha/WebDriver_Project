package qedge.march11;



import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScript1 {

	public static void main(String[] args) throws InterruptedException {
		//create instance object
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		//create object for javascriptExecutor
		JavascriptExecutor js = (JavascriptExecutor)driver;
		// launch url
		js.executeScript("window.location='https://macys.com'");
	    Thread.sleep(5000);
	    //print title and length of title
	    String str_Url = js.executeScript("return document.URL").toString();
		System.out.println(str_Url);
		System.out.println(str_Url.length());
		//print domain name and lenght of domain
		String str_Domain = js.executeScript("return document.domain").toString();
		System.out.println(str_Domain);
		System.out.println(str_Domain.length());
		Thread.sleep(5000);
		driver.quit();
		
	}

}
