package qedge.march11;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TableHandling1 {

	public static void main(String[] args) throws InterruptedException {
		// create instance object
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://money.rediff.com/tools/forex");
         Thread.sleep(2000);
         //print specific row cell data
         String cell_data1 = driver.findElement(By.xpath("//table[@class ='dataTable']/tbody/tr[11]/td[1]")).getText();
         String cell_data2 = driver.findElement(By.xpath("//table[@class ='dataTable']/tbody/tr[11]/td[2]")).getText();
         System.out.println(cell_data1);
         System.out.println(cell_data2);
         driver.quit();
         
	}

}
