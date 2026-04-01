package qedge.march11;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReadCellData {

	public static void main(String[] args) throws InterruptedException {
		// create instance object
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://money.rediff.com/tools/forex");
		Thread.sleep(2000);
		//Store table into webelement
		WebElement webtable = driver.findElement(By.className("dataTable"));
		//get collection of rows
		List<WebElement> rows = webtable.findElements(By.tagName("tr"));
		int row = rows.size()-1;
		System.out.println("No of rows are::"+row);
		//iterate all rows
		List<WebElement> cols = rows.get(210).findElements(By.tagName("td"));
		String cname = cols.get(0).getText();
		String crate = cols.get(1).getText();
		System.out.println(cname+"      "+crate);
	
	driver.quit();
}
		

	}


