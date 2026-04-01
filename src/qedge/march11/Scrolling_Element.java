package qedge.march11;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scrolling_Element {

	public static void main(String[] args) throws InterruptedException {
		//create instance object
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.location='https://www.Tatacliq.com/'");
		Thread.sleep(5000);
		//store footer link into webelement
		WebElement target_Element = driver.findElement(By.linkText("About Us"));
		// 2. Execute JavaScript to scroll the element into view
	    // 'arguments[0]' refers to the 'targetElement' passed as the second argument
		js.executeScript("arguments[0].scrollIntoView", target_Element);
		//js.executeScript("document.scrollIntoView", target_Element);
		Thread.sleep(5000);
		target_Element.click();
		String page_Title = js.executeScript("return document.title").toString();
		System.out.println(page_Title);
		Thread.sleep(5000);
		driver.quit();
		}
		
		}


