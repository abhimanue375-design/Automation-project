package testNG;

import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Taskherbal {
	ChromeDriver driver;
	@BeforeTest
	public void before() {
		driver=new ChromeDriver();
		driver.get("https://rishiherbalindia.linker.store/");
	}
	@Test(priority=1,enabled=false)
	public void opensite() throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[1]/a/span")).click();
		driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[1]/ul/li[4]/a")).click();
		Thread.sleep(100);
		driver.findElement(By.xpath("/html/body/div[2]/div/div/div[2]/form/div[1]/input")).sendKeys("abhimanue375@gmail.com");
		driver.findElement(By.xpath("/html/body/div[2]/div/div/div[2]/form/div[2]/input")).sendKeys("Abhimanue.123");
		driver.findElement(By.xpath("//*[@id=\"ls-signup-overlay-v1\"]/div/div/div[2]/form/div[3]/label")).click();
		driver.findElement(By.xpath("/html/body/div[2]/div/div/div[2]/form/button")).click();
		Thread.sleep(1000);
	}
	@Test(priority=2)
	public void site2() throws InterruptedException {
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[1]/a/span")).click();
		Thread.sleep(1000);
		//driver.findElement(By.xpath("/html/body/div/header/div/div/div/div[1]/div[2]/div/ul/li[1]/ul/li[5]/a")).click();
		driver.findElement(By.linkText("Log In")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/div[1]/input")).sendKeys("abhimanue367@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/div[2]/input")).sendKeys("Abhimanue.1234");
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/div[2]/div/div/div[2]/div[1]/form/button[1]")).click();
		Thread.sleep(1000);
	}
	@Test(priority=3)
	public void site3() throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\"search\"]/input")).sendKeys("Herbal agro Growth Booster");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"search\"]/span/button/i")).click();
		Thread.sleep(1000);
	}
	
@Test(priority=4)
public void site4() throws InterruptedException {
	driver.findElement(By.xpath("//*[@id=\"content\"]/div[3]/div[1]/div/div/div[1]/div/a/img")).click();
	Thread.sleep(1000);
	driver.findElement(By.xpath("//*[@id=\"prod_cont\"]/div/div[4]/button[1]/span")).click();
	
}
@Test(priority=5)
public void site5() throws InterruptedException {
	                driver.findElement(By.xpath("//*[@id=\"menu\"]/ul/li[4]/a")).click();
	                Thread.sleep(1000);
	                driver.findElement(By.xpath("//*[@id=\"content\"]/div[3]/div[10]/div/div/div[1]/div/a/img")).click();
	                Thread.sleep(1000);
	                driver.findElement(By.xpath("//*[@id=\"prod_cont\"]/div/div[4]/button[1]/span")).click();
	                Thread.sleep(1000);
	                driver.findElement(By.xpath("//*[@id=\"menu\"]/ul/li[1]/a")).click();
	                Thread.sleep(1000);
	                driver.findElement(By.xpath("//*[@id=\"menu\"]/ul/li[2]/a")).click();
	                Thread.sleep(1000);
	                driver.findElement(By.xpath("//*[@id=\"menu\"]/ul/li[5]/a")).click();
	                Thread.sleep(1000);
	                driver.findElement(By.xpath("//*[@id=\"menu\"]/ul/li[6]/a")).click();
	                Thread.sleep(1000);
	                driver.findElement(By.xpath("//*[@id=\"menu\"]/ul/li[8]/a")).click();
	                Thread.sleep(1000);
}
@Test(priority=6)
public void site6() {
	JavascriptExecutor js=(JavascriptExecutor) driver;
	js.executeScript("window.scrollBy(0,1000)", "");
	driver.findElement(By.xpath("/html/body/div/footer/div[1]/div/div[2]/div[2]/div/ul/li[2]/a")).click();
}
@Test(priority=7)
public void site7() throws IOException {
	JavascriptExecutor js=(JavascriptExecutor) driver;
js.executeScript("window.scrollBy(0,1000)", "");
driver.findElement(By.xpath("/html/body/div/footer/div[1]/div/div[2]/div[4]/div/ul/li[1]/a")).click();
	
	File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	FileHandler.copy(src,new File("C:/Users/abhij/OneDrive/Desktop/screenshot/name4.png"));
	
}
@Test(priority=8)
public void site8() {
	String link="https://rishiherbalindia.linker.store/";
	try {
		URL url=new URL(link);
		HttpURLConnection connection=(HttpURLConnection)url.openConnection();
		connection.setRequestMethod("GET");
		connection.connect();
		if(connection.getResponseCode()==200) {
			System.out.println("valid +link");
		}
		else if(connection.getResponseCode()==400){
			System.out.println("broken link + link");
		}
		else
			System.out.println("other response code");
			
		}
	catch(Exception e) {
		System.out.println("Exception:" + e.getMessage());
	}
	}
}




