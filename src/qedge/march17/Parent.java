package qedge.march17;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Parent {
public static WebDriver driver;
public static void launchUrl(String Url)
{
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().deleteAllCookies();
	driver.get(Url);
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
}
public static void adminLogin(String user,String pass)
{
	driver.findElement(By.name("btnreset")).click();
	driver.findElement(By.name("username")).sendKeys(user);
	driver.findElement(By.name("password")).sendKeys(pass);
	driver.findElement(By.name("btnsubmit")).click();
}
public static void CloseBrw()
{
	driver.findElement(By.xpath("//a[@id='logout']")).click();
    driver.quit();
}
}
