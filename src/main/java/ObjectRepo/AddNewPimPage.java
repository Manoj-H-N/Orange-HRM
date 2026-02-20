package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddNewPimPage {
	
	@FindBy(name="firstName")
	private WebElement firstNameTextField;
	
	@FindBy(name="middleName")
	private WebElement middleNameTextField;
	
	@FindBy(name="lastName")
	private WebElement lastNameTextField;
	
//	@FindBy()
//	private WebElement empIdTextField;
	
	@FindBy(xpath = "//div[@class=\"oxd-switch-wrapper\"]/label")
	private WebElement createRatioBtn;
	
	@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[3]")
	private WebElement userNameTextField;
	
//	@FindBy()
//	private WebElement statusOptionBtn;
	
	@FindBy(xpath = "(//input[@type='password'])[1]")
	private WebElement passwordTextField;
	
	@FindBy(xpath = "(//input[@type='password'])[2]")
	private WebElement confirmPasswordTextField;
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement saveBtn;
	
	//Constructor
	public AddNewPimPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	//Getter
	public WebElement getFirstNameTextField() {
		return firstNameTextField;
	}

	public WebElement getMiddleNameTextField() {
		return middleNameTextField;
	}

	public WebElement getLastNameTextField() {
		return lastNameTextField;
	}

	public WebElement getCreateRatioBtn() {
		return createRatioBtn;
	}

	public WebElement getUserNameTextField() {
		return userNameTextField;
	}

	public WebElement getPasswordTextField() {
		return passwordTextField;
	}

	public WebElement getConfirmPasswordTextField() {
		return confirmPasswordTextField;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}
	
	//Methods
	public void addNewPimPage(String FName, String LName ) {
		getFirstNameTextField().sendKeys(FName);
		getLastNameTextField().sendKeys(LName);
		getSaveBtn().click();
	}
	
	public void addNewPimPage(String FName,String MName, String LName ) {
		getFirstNameTextField().sendKeys(FName);
		getMiddleNameTextField().sendKeys(MName);
		getLastNameTextField().sendKeys(LName);
		getSaveBtn().click();
	}
	
	public void addNewPimPage(String FName, String MName, String LName, String UName, String PWName, String CPWName) {
		getFirstNameTextField().sendKeys(FName);
		getMiddleNameTextField().sendKeys(MName);
		getLastNameTextField().sendKeys(LName);
		getCreateRatioBtn().click();
		getUserNameTextField().sendKeys(UName);
		getPasswordTextField().sendKeys(PWName);
		getConfirmPasswordTextField().sendKeys(CPWName);
		getSaveBtn().click();
	}
}
