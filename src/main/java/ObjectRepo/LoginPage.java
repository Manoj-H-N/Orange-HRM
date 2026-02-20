package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	//User name Path
	@FindBy(name="username")
	private WebElement usernameTextFields;
	
	//Password name path
	@FindBy(name="password")
	private WebElement passwordTextFields;
	
	//Login Button
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement loginBtn;

//Initailizing the WebElement
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
//Getter Method
	public WebElement getUsernameTextFields() {
		return usernameTextFields;
	}

	public WebElement getPasswordTextFields() {
		return passwordTextFields;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}
	
//Utilizing the WebElement
	public void LoginToApplication(String username , String password) {
		getUsernameTextFields().sendKeys(username);
		getPasswordTextFields().sendKeys(password);
		getLoginBtn().click();
	}
}
