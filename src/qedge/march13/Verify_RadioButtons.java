package qedge.march13;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verify_RadioButtons {

	public static void main(String[] args)throws InterruptedException {
		// create instance object
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://jqueryui.com/checkboxradio/");
		Thread.sleep(5000);
		//switch to frame
		driver.switchTo().frame(0);
		//get collection of radiobuttons 
		List<WebElement> all_radiobuttons = driver.findElements(By.xpath("/html/body/div/fieldset[1]/label"));
		System.out.println(all_radiobuttons.size());
		for (WebElement each : all_radiobuttons) {
			System.out.println(each.getText());
			each.click();
		}
		Thread.sleep(5000);
		driver.quit();

	}

}
