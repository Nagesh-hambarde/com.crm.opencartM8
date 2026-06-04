package ProjectObjectDependancy;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.crm.FileUtility.ReadFromProperties;
import com.crm.POM.LandingPage;
import com.crm.POM.RegisterPage;

public class SampleOpenCart {
	
public static WebDriver driver=null;

@Test
public void main() throws IOException {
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
    LandingPage home=new LandingPage(driver);
    
  home.getRegister().click();
//    home.getFeaturs().click();	
    //home.getResources().click();
//       home.getGetStarted().click();
//       
//       //for click multiple links in list
//       List<WebElement> businesses =home.getLocalBusinesses();
//       for(WebElement element : businesses) {
//           element.click();
//       }
//       
//       List<WebElement> pressBy =home.getFeaturedPressBy();
//       for(WebElement element : pressBy) {
//           element.click();
//       }
    
//    List<WebElement> openCart =home.getFooterOpenCart();
//  for(WebElement element :openCart ) {
//      element.click();
//      driver.navigate().back();
//  }
       
}

}