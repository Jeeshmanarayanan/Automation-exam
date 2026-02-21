package test;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.baseclass;
import page.pageclass;


public class testclass extends baseclass {

	    @Test
	    public void completeTest() throws IOException 
	    {

	      pageclass page = new pageclass(WebDriver driver);

	        page.checkBrokenLinks();
	        page.handleNewTab();

	        Assert.assertTrue(driver.getCurrentUrl().contains("toolsqa"));

	        page.clickEnroll();
	        page.fillForm();
	        page.takeScreenshot();
	    }
	}

