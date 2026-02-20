package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PimPage {
	
	public PimPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//button[text()=' Add ']")
	private WebElement addNewPimIcon;
	
	public WebElement getaddNewPimIcon() {
		return addNewPimIcon;
	}
	
	public void clickOnAddNewPimIcon() {
		getaddNewPimIcon().click();
	}
}
