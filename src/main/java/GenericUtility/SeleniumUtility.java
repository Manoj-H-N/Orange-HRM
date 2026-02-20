package GenericUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;

public class SeleniumUtility {
	
	//Maximize
	public void maximizeWindow(WebDriver driver) {
		driver.manage().window().maximize();
	}
	
	//Minimize
	public void minimizeWindow(WebDriver driver) {
		driver.manage().window().minimize();
	}
	
	//Access Appli URL
	public void accessApplication(WebDriver driver , String url) {
		driver.get(url);
	}
	
	//Synchronization
	public void implicitWait(WebDriver driver , int maxTime) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(maxTime));
	}
	
	//Mouse Hover
	public void mouseHoverAction(WebDriver driver , WebElement element) {
		Actions act = new Actions(driver);
		act.moveToElement(element).perform();
	} 
	
	//Right Click 
	public void rightClickAction(WebDriver driver , WebElement element) {
		Actions act = new Actions(driver);
		act.contextClick(element).perform();
	} 
	
	//Dropdown
	public void selectOptionByValue(WebElement element , String value) {
		Select sel = new Select(element);
		sel.selectByValue(value);
	}
	
	//Alert
	public void acceptAlert(WebDriver driver) {
		driver.switchTo().alert().accept();	
	}
	
	public void cancelAlert(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}
	
	//Frames
	public void switchTOFrameUsingIndex(WebDriver driver , int frameIndex) {
		driver.switchTo().frame(frameIndex);	
	}
	
	public void swtichToFrameUsinfNameOrId(WebDriver driver , String nameOrId) {
		driver.switchTo().frame(nameOrId);	
	}
	
	public void switchToFrameUsingFrameElement(WebDriver driver , WebElement frameElement) {
		driver.switchTo().frame(frameElement);
	}
	
	//ScreenShot
	public String takeWebpageScreenShot(WebDriver driver , String screenShotName) throws IOException {
		TakesScreenshot Ts = (TakesScreenshot)driver;
		File src = Ts.getScreenshotAs(OutputType.FILE);
		File dest = new File(".\\ScreenShots\\"+screenShotName+".png");
		Files.copy(src, dest);
		return dest.getAbsolutePath();	           //Used for Listners
	}
}
