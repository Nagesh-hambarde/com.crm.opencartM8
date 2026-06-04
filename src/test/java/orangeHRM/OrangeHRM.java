package orangeHRM;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.awt.Desktop.Action;
import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class OrangeHRM {
    public static WebDriver driver = null;

	@Test
public void main() throws InterruptedException {
	ChromeDriver driver=new ChromeDriver();
	 driver.manage().window().maximize();
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
     driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
     Thread.sleep(1000);
     Actions act=new Actions(driver);

     driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
     driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
     
     driver.findElement(By.xpath("//button[text()=' Login ']")).click();

     driver.findElement(By.className("oxd-main-menu-item")).click();
     driver.findElement(By.xpath("//button[text()=' Add ']")).click();

     
    driver.findElement(By.className("oxd-select-text-input")).click();
    act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
    
     
    driver.findElement(By.xpath("(//div[@class='oxd-select-text-input'])[2]")).click();
    act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
    

    driver.findElement(By.xpath("//div[@class='oxd-autocomplete-text-input--before']/../input")).sendKeys("peter");
    Thread.sleep(20000);
    act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();

    Random rm=new Random();
    int num=rm.nextInt(1000);
    String username="Nagesh"+num;
    
    driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys(username);
    
    String password="Nagesh@2003";
    driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[3]")).sendKeys(password);
    driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys(password);
    driver.findElement(By.xpath("//button[text()=' Save ']")).click();
    
	  WebElement ele = driver.findElement(By.xpath("//div[text()='Nagesh"+num+"']"));
      assertTrue(ele.isDisplayed(),"element is present ");
//	  if(ele.isDisplayed()) {
//	    System.out.println("Element Present");
//	} 
//	  else {
//	    System.out.println("Element Not Present");
//	}

}
}
