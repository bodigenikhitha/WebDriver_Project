package qedge.march11;



import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScript2 {

	public static void main(String[] args) throws InterruptedException {
		//create instance object
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		//create object for javascriptExecutor
		JavascriptExecutor js =(JavascriptExecutor)driver;
		//launch url
		js.executeScript("window.location='https://www.macys.com/'");
		Thread.sleep(5000);
		//scroll top to bottom vertically
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		Thread.sleep(5000);
		//scroll bottom to top vertically
		js.executeScript("window.scrollTo(document.body.scrollHeight,0)");
		Thread.sleep(5000);
		//scroll vertically to certain pixel
		js.executeScript("window.scrollBy(0,3000)");
		Thread.sleep(5000);
		driver.quit();
			}

}


