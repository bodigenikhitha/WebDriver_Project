package qedge.march3;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Browser_Methods {

	public static void main(String[] args)throws InterruptedException {
		// create instance object
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		//launch url
		driver.get("https://www.qatarairways.com/");
			//suspend tool using hard time	
			Thread.sleep(2000); 
		//print title and length of title
		String page_title = driver.getTitle();
		System.out.println(page_title);
		System.out.println(page_title.length());
		//print current url and length of url
		String str_Url = driver.getCurrentUrl();
		System.out.println(str_Url);
		System.out.println(str_Url.length());
		//suspend tool using hard time
		Thread.sleep(2000);
		//close brower
		driver.quit();
	}
}