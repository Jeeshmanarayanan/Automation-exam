package page;


import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Set;
import java.util.logging.FileHandler;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
public class pageclass {
	

	    WebDriver driver;

	    public pageclass(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    @FindBy(tagName = "a")
	    List<WebElement> allLinks;

	    @FindBy(xpath = "//a[@target='_blank']")
	    WebElement newTabLink;

	    @FindBy(xpath = "//a[contains(text(),'Enroll')]")
	    WebElement enrollNow;

	    public void checkBrokenLinks() {

	        System.out.println("Total Links: " + allLinks.size());

	        for (WebElement link : allLinks) {
	            String url = link.getAttribute("href");

	            if (url == null || url.isEmpty())
	                continue;

	            try {
	                HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
	                connection.setRequestMethod("HEAD");
	                connection.connect();

	                int responseCode = connection.getResponseCode();

	                if (responseCode >= 400) {
	                    System.out.println("Broken Link: " + url);
	                }

	            } catch (Exception e) {
	                System.out.println("Invalid Link: " + url);
	            }
	        }
	    }

	    public void handleNewTab() {

	        String parent = driver.getWindowHandle();
	        newTabLink.click();

	        Set<String> windows = driver.getWindowHandles();

	        for (String win : windows) {
	            if (!win.equals(parent)) {
	                driver.switchTo().window(win);
	                break;
	            }
	        }

	        System.out.println("Title: " + driver.getTitle());
	        System.out.println("URL: " + driver.getCurrentUrl());

	        driver.close();
	        driver.switchTo().window(parent);
	    }

	    public void clickEnroll() {
	        enrollNow.click();
	    }

	    public void fillForm() {

	        driver.findElement(By.id("first-name")).sendKeys("Jeeshu");
	        driver.findElement(By.id("last-name")).sendKeys("Test");
	        driver.findElement(By.id("email")).sendKeys("jeeshu@test.com");
	        driver.findElement(By.id("mobile")).sendKeys("9999999999");
	    }

	    public void takeScreenshot() throws IOException {

	        TakesScreenshot ts = (TakesScreenshot) driver;
	        File src = ts.getScreenshotAs(OutputType.FILE);
	        File dest = new File("screenshot.png");
	       // FileHandler.copy(src, dest);
	    }
	}

