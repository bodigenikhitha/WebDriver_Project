package qedge.march3;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verify_Title {
	//verify expected title with actual title using getTitle method
	public static void main(String[] args) throws InterruptedException {
		//create instance object
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		//launch url
		driver.get("https://google.com");
		//suspend tool for 5 seconds
		Thread.sleep(5000);
		String Expected_Title ="GOOGLE";
		String Actual_Title = driver.getTitle();
		if(Actual_Title.equalsIgnoreCase(Expected_Title))
		{
			System.out.println("Title is Matching    "+Expected_Title+"       "+Actual_Title+"   "+"Test pass");
		}
		else
		{
			System.out.println("Title is Not Matching    "+Expected_Title+"       "+Actual_Title+"     "+"Test Fail");
		}
		Thread.sleep(5000);
		driver.quit();
	}

}
