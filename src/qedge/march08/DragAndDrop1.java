package qedge.march08;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://jqueryui.com/droppable/");
		Thread.sleep(5000);
		 driver.switchTo().frame(0);
		Actions ac = new Actions(driver);
		WebElement source = driver.findElement(By.id("draggable"));
		WebElement target = driver.findElement(By.id("droppable"));
		ac.dragAndDrop(source,target).build().perform();
		if(target.getText().contains("Dropped!"))
		{
			System.out.println("Drag and drop success");
		}
		else
		{
			System.out.println("Drag and drop unsuccess");
		}
		
		Thread.sleep(5000);		
		driver.quit();

	}

}
