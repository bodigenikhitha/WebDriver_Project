package qedge.march12;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verify_Link {

	public static void main(String[] args)throws InterruptedException {
		//create instance object
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.google.com/");
		Thread.sleep(2000);
		try {
			if(driver.findElement(By.linkText("Demolink")).isDisplayed())
			{
				System.out.println("Demo Link Found in Google page");
			}
		} catch (Throwable t) {
			System.out.println("Demo Link Not Found in Google page");
		}
				
		driver.quit();
	}
		

	}


