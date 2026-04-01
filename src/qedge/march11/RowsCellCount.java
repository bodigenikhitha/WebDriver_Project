package qedge.march11;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RowsCellCount {

	public static void main(String[] args) throws InterruptedException {
		// create instance object
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://money.rediff.com/tools/forex");
		Thread.sleep(2000);
		//store table in webelement
		WebElement webtable = driver.findElement(By.className("dataTable"));
		//get collection of rows in webtable
		List<WebElement> rows = webtable.findElements(By.tagName("tr"));
		System.out.println("No of rows are  "+rows.size());
		//iterate all rows
		for(int i=1;i<rows.size();i++)
		{
			//get cell collection from each row
			List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));
			System.out.println("Row No."+i+"      "+"Column size   "+cols.size());
		}
		Thread.sleep(5000);
		driver.quit();
	}
			
}	
		


