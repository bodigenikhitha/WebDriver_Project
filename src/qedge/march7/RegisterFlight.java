package qedge.march7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegisterFlight {

	public static void main(String[] args) throws InterruptedException {
		//create instance object
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://flights.qedgetech.com/");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();
		driver.findElement(By.xpath("//input[@id='name']")).sendKeys("rita");
		driver.findElement(By.xpath("//input[@id='contact']")).sendKeys("233445567");
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("test80904@gmail.com");
		driver.findElement(By.xpath("//input[@id='address']")).sendKeys("test@123");
		driver.findElement(By.xpath("//select[@name='gender']")).sendKeys("Male");
		driver.findElement(By.xpath("//input[@id='popupDatepicker']")).sendKeys("20-12-1987");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@id='flexCheckChecked']")).click();
		driver.findElement(By.xpath("//input[@name='submit']")).click();
		Thread.sleep(5000);
		driver.quit();


	}

}
