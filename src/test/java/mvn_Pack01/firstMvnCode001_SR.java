package mvn_Pack01;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class firstMvnCode001_SR
{
 WebDriver driver;
 
 @BeforeTest
 public void LaunchBrowser() throws InterruptedException
 {
  WebDriverManager.chromedriver().setup();
  driver=new ChromeDriver();
  driver.manage().window().maximize();
  driver.get("https://blazedemo.com/");
  Thread.sleep(2000);
  
 }
  @Test
  public void DropdownHandle() throws InterruptedException 
  {
   WebElement list=driver.findElement(By.name("fromPort"));
   Select s=new Select(list);
   Thread.sleep(2000);
   
   List<WebElement> alloptions=s.getOptions();
   System.out.println(alloptions.size());
   
   for(int i=0; i<alloptions.size();i++)
   {
    System.out.println(alloptions.get(i).getText());
   }
   
  }
  
  @AfterTest
  public void CloseBrowser()
  {
   // driver.close();
  }
}