package qedge.march10;

import java.sql.Driver;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checking_FooterLinks {

	public static void main(String[] args)throws InterruptedException {
		//create instance object
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.facebook.com/");
		Thread.sleep(5000);
		//get collection of footer links in WebPage
		List<WebElement> links = driver.findElements(By.tagName("a"));
				System.out.println("No of footer links are::"+ all_Footerlinks.size());
				for (WebElement each : all_Footerlinks);
					System.out.println(each.getText());
		                     
				}
				driver.quit();

		}

}
