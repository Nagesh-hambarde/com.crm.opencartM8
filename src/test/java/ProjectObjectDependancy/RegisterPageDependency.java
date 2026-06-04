package ProjectObjectDependancy;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import com.crm.FileUtility.ReadFromProperties;
import com.crm.POM.LandingPage;
import com.crm.POM.RegisterPage;

public class RegisterPageDependency {
	public static WebDriver driver=null;
    public static ChromeOptions options;

	@Test
	public void main() throws IOException, InterruptedException {
	ChromeOptions options=new ChromeOptions();
	options.addArguments("--incognito");
	String browser=ReadFromProperties.singleData("browser");
	String url=ReadFromProperties.singleData("url");
	
	    if(browser.equalsIgnoreCase("chrome")) {
			 driver=new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox")){
			 driver=new FirefoxDriver();
		}
		else if(browser.equalsIgnoreCase("edge")) {
			 driver=new EdgeDriver();
		}
		else {
			 driver=new ChromeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
   
		Actions act=new Actions(driver);
	    RegisterPage register=new RegisterPage(driver);
           Thread.sleep(500);
          
            register.getRegister().isDisplayed();
            register.getRegister().click();
            register.getUsernName().isDisplayed();
            register.getUsernName().sendKeys("Nagesh");
          
}
}
