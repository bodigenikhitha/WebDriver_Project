package qedge.march12;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_table {

	public static void main(String[] args)throws InterruptedException {
		String target_data = "UK";
		boolean Found = false;
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.w3schools.com/html/html_tables.asp");
		Thread.sleep(2000);
		//store table into webelement object
		WebElement webtable = driver.findElement(By.className("ws-table-all"));
		//get collection of rows from table
		List<WebElement> rows = webtable.findElements(By.tagName("tr"));
		System.out.println("No of rows are  "+rows.size());
		//iterate all rows
		for(int i=1;i<rows.size();i++)
		{
			//get cell collection from each row
			List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));
			for (WebElement eachcell : cols) {
				if(eachcell.getText().equals(target_data))
				{
					System.out.println("Found \"" + target_data + "\" in row " + i);
					Found = true;
		            break; // Exit inner loop
				}
			}
			if(Found)//Exit Outer loop
				break;
			
		}
		
		
		
		

	}

}
