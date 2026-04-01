package qedge.march08;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop2 {
// getlocation is used to find any webelement location in a webpage with point class
	public static void main(String[] args) throws InterruptedException {
		//create instance object
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().deleteAllCookies();
			driver.get("https://jqueryui.com/droppable/");
			Thread.sleep(5000);
			 driver.switchTo().frame(0);
			Actions ac = new Actions(driver);
			WebElement source = driver.findElement(By.id("draggable"));
			WebElement target = driver.findElement(By.id("droppable"));
            //get target X and Y coordinates
			int x = target.getLocation().getX();
			int Y = target.getLocation().getY();
			System.out.println(x+"  "+Y);
			ac.dragAndDropBy(source, x,Y).build().perform();
	}

}
