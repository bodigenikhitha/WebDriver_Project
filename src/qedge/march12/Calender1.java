package qedge.march12;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Calender1 {

	public static void main(String[] args)throws InterruptedException {
		String dob = "15-Dec-1995";
		String temp[]= dob.split("-");
		String date = temp[0];
		String month = temp[1];
		String year = temp[2];
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://flights.qedgetech.com/ ");
		Thread.sleep(2000);
		driver.findElement(By.partialLinkText("Regist")).click();
		driver.findElement(By.name("dob")).click();
		//select year from listbox 
		new Select(driver.findElement(By.className("ui-datepicker-year"))).selectByVisibleText(year);
		Thread.sleep(5000);
		new Select(driver.findElement(By.className("ui-datepicker-month"))).selectByVisibleText(month);
		Thread.sleep(5000);
		//store table into webelement
		WebElement webtable = driver.findElement(By.className("ui-datepicker-calendar"));
		//get rows collection
		List<WebElement> rows = webtable.findElements(By.tagName("tr"));
		//iterate all rows
		for (WebElement eachrow : rows) {
			//get cell collection from each row
			List<WebElement> cols = eachrow.findElements(By.tagName("td"));
			//iterate all cell
			for (WebElement eachcell : cols) {
				if(eachcell.getText().equals(date))
				{
					//click date
					eachcell.click();
				}
			}
		}
		Thread.sleep(5000);
		driver.quit();


	}

}
