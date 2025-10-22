package mvn_Pack01;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ScrollEX 
{
	WebDriver driver;
	@BeforeTest
	public void LaunchBrowser() throws InterruptedException
	{
		WebDriverManager.chromedriver().setup();
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.selenium.dev/");
		  Thread.sleep(2000);
		
	}
  @Test
  public void ScrollPage () throws InterruptedException 
  {
	 
	  JavascriptExecutor js=(JavascriptExecutor)driver;
	  
	  WebElement ch= driver.findElement(By.xpath("//img[@title='LambdaTest']"));
	  js.executeScript("arguments[0].scrollIntoView()",ch);
	  Thread.sleep(2000);
	  
	  
	  js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
	  Thread.sleep(2000);
	  
	  js.executeScript("window.scrollTo(0,-document.body.scrollHeight)");
	  Thread.sleep(2000);
	  
	 
	  
  }
  
  @AfterTest
  public void CloseBrowser()
  {
	  //driver.close();
  }
}
