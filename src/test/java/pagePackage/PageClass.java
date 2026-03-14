package pagePackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageClass {
	WebDriver driver;
	
    @FindBy(linkText = "Demo Site")
    WebElement ClickLink;
    
    @FindBy(xpath="//a[text()='Enroll Yourself']")
    WebElement enrollButton;


	
	public PageClass(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	
		
}
	 public List<WebElement> getLinks() {
	        return driver.findElements(By.tagName("a"));
	    }
	 


      public void clickLinks() {
	 ClickLink.click();
	        
	    }
       public String getTitle(){
     return driver.getTitle();
 }
       
       public String getURL(){
           return driver.getCurrentUrl();

	}
       
       public void clickenroll() {
           enrollButton.click();

       }
       
}

