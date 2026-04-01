package qedge.march13;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {

	public static void main(String[] args) {
		//create instance object
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("http://webapp.qedgetech.com/");
		//create obejct for webdriverwait class
		WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(20));
		//wait until reset button clickable
		mywait.until(ExpectedConditions.elementToBeClickable(By.name("btnreset")));
		driver.findElement(By.name("btnreset")).click();
		//wait until username textbox is visible
		mywait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
		driver.findElement(By.name("username")).sendKeys("admin");
		//wait until password textbox is visible
		mywait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
		driver.findElement(By.name("password")).sendKeys("master");
		//wait until login button clickable
		mywait.until(ExpectedConditions.elementToBeClickable(By.name("btnsubmit")));
		driver.findElement(By.name("btnsubmit")).click();


	}

}
