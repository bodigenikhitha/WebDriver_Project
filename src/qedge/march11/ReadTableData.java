package qedge.march11;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReadTableData {

	public static void main(String[] args)throws InterruptedException {
		// create instance object
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://money.rediff.com/tools/forex");
		Thread.sleep(5000);
		//store table into webelement
		WebElement webtable = driver.findElement(By.className("dataTable"));
		//get rows collection from webtable
		List<WebElement> rows = webtable.findElements(By.tagName("tr"));
		System.out.println("No of rows are::"+rows.size());
		//iterate each row
		for (WebElement eachrow : rows) {
			//get collection of each row cell size
			List<WebElement> cols = eachrow.findElements(By.tagName("td"));
			//iterate each cell
			for (WebElement eachcell : cols) {
				System.out.print(eachcell.getText()+"   "+"t");
			}
			System.out.println();
			System.out.println("    ");
		}
		driver.quit();


	}

}
