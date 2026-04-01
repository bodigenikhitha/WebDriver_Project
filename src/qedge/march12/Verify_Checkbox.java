package qedge.march12;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verify_Checkbox {

	public static void main(String[] args)throws InterruptedException {
		// create instance object
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		Thread.sleep(5000);
		//verify checkbox is checked or unchecked
		WebElement checkbox = driver.findElement(By.name("remember"));
		boolean value = checkbox.isSelected();
		System.out.println(value);
		//irrespective of check or uncheck
		checkbox.click();
		
		}
		
	}


