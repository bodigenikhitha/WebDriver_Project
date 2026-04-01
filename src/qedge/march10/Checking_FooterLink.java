package qedge.march10;


import java.util.List;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checking_FooterLink {
public static void main(String[] args) throws InterruptedException {

		        WebDriver driver = new ChromeDriver();

		        driver.manage().window().maximize();
		        driver.manage().deleteAllCookies();
		        driver.get("https://www.facebook.com/");
		       Thread.sleep(2000);
		      

		        // Get all links on page
		        List<WebElement> links = driver.findElements(By.tagName("a"));

		        System.out.println("Total links: " + links.size());

		        for (WebElement link : links) {
		            System.out.println(link.getText());
		         
				
					System.out.println(link.getAttribute("href"));
					}
		         driver.quit();
	}
}
 
		



