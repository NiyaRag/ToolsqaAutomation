package testPackage;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import basePackage.BaseClass;
import pagePackage.PageClass;

public class TestClass extends BaseClass {
	 PageClass pg=new PageClass(driver);


	
	
	 @Test
	    public void checkLinks() throws InterruptedException {
		 PageClass pg=new PageClass(driver);

	        List<WebElement> links = pg.getLinks();
	        System.out.println("Total Links: " + links.size());
	        Thread.sleep(2000);
	    }
	
		
	    @Test
	    public void newTab() throws InterruptedException {
	    	 PageClass pg=new PageClass(driver);

	        pg.clickLinks();

	        for(String tab : driver.getWindowHandles()) {
	            driver.switchTo().window(tab);
	            Thread.sleep(2000);
	        }

	        System.out.println(driver.getTitle());
	    }
	    @Test
	    public void verifyTitle() throws InterruptedException{
	    	 PageClass pg=new PageClass(driver);
	        String title = pg.getTitle();

	        System.out.println(title);
	        Thread.sleep(2000);
	    }
	    
	    @Test
	    public void verifyURL() throws InterruptedException{
	    	 PageClass pg=new PageClass(driver);

	        String actualURL = pg.getURL();
	        String expectedURL = "https://www.toolsqa.com/";
Thread.sleep(2000);
	        Assert.assertEquals(actualURL, expectedURL);
	    }
	
       @Test
       public void clickEnrollButton() throws InterruptedException{

    PageClass pg = new PageClass(driver);
    pg.clickenroll();
    Thread.sleep(2000);
       }
}

	 
	

	    


