package ObjectRepo;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import GenericUtility.SeleniumUtility;

public class HomePage {
	
//Admin
	@FindBy(xpath = "//span[text()='Admin']")
	private WebElement adminMenu;
//Pim
	@FindBy(xpath = "//span[text()='PIM']")
	private WebElement pimMenu;
//Leave
	@FindBy(xpath = "//span[text()='Leave']]")
	private WebElement leaveMenu;
//Time
	@FindBy(xpath = "//span[text()='Time']")
	private WebElement timeMenu;
//Recuitment
	@FindBy(xpath = "//span[text()='Recruitment']")
	private WebElement recuitmentMenu;
//My Info
	@FindBy(xpath = "//span[text()='My Info']")
	private WebElement myInfoMenu;
//Performance
	@FindBy(xpath = "//span[text()='Performance']")
	private WebElement perfromanceMenu;
//DashBoard
	@FindBy(xpath = "//span[text()='Dashboard']")
	private WebElement dashboardMenu;
//Directory
	@FindBy(xpath = "//span[text()='Directory']")
	private WebElement directoryMenu;
//Maintance	
	@FindBy(xpath = "//span[text()='Maintenance']")
	private WebElement maintenanceMenu;
//Claim	
	@FindBy(xpath = "//span[text()='Claim']")
	private WebElement claimMenu;
//Buzz
	@FindBy(xpath = "//span[text()='Buzz']")
	private WebElement buzzMenu;
	
	
//Logout Option
	@FindBy(xpath = "//span[@class='oxd-userdropdown-tab']")
	private WebElement profileMenu;
	
	@FindBy(xpath = "//a[text()='Logout']")
	private WebElement logoutOption;
	
	
	//Initailizing 
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	//Getter Method
	public WebElement getAdminMenu() {
		return adminMenu;
	}
	public WebElement getPimMenu() {
		return pimMenu;
	}
	public WebElement getLeaveMenu() {
		return leaveMenu;
	}
	public WebElement getTimeMenu() {
		return timeMenu;
	}
	public WebElement getRecuitmentMenu() {
		return recuitmentMenu;
	}
	public WebElement getMyInfoMenu() {
		return myInfoMenu;
	}
	public WebElement getPerfromanceMenu() {
		return perfromanceMenu;
	}
	public WebElement getDashboardMenu() {
		return dashboardMenu;
	}
	public WebElement getDirectoryMenu() {
		return directoryMenu;
	}
	public WebElement getMaintenanceMenu() {
		return maintenanceMenu;
	}
	public WebElement getClaimMenu() {
		return claimMenu;
	}
	public WebElement getBuzzMenu() {
		return buzzMenu;
	}
	public WebElement getProfileMenu() {
		return profileMenu;
	}
	public WebElement getLogoutOption() {
		return logoutOption;
	}
	
	//WebElement Method
	public void clickAdminMenu() {
		getAdminMenu().click();
	}
	
	public void clickPimMenu() {
		getPimMenu().click();
	}
	
	public void clickLeaveMenu() {
		getLeaveMenu().click();
	}
	
	public void clickTimeMenu() {
		getTimeMenu().click();
	}
	
	public void clickRecruitmentMenu() {
		getRecuitmentMenu().click();
	}
	
	public void clickMyInfoMenu() {
		getMyInfoMenu().click();
	}
	
	public void clickPerformanceMenu() {
		getPerfromanceMenu().click();
	}
	
	public void clickDashboardMenu() {
		getDashboardMenu().click();
	}
	
	public void clickDirectoryMenu() {
		getDirectoryMenu().click();
	}
	
	public void clickMaintenanceMenu() {
		getMaintenanceMenu().click();
	}
	
	public void clickClaimMenu() {
		getClaimMenu().click();
	}
	
	public void clickBuzzMenu() {
		getBuzzMenu().click();
	}
	
	public void clickProfileMenu() {
		getProfileMenu().click();
	}
	
	//Mouse Hovering to Logout Option
	public void logoutOption(WebDriver driver) {
		getProfileMenu();
		SeleniumUtility sUtil = new SeleniumUtility();
		sUtil.mouseHoverAction(driver, getLogoutOption());
		getLogoutOption().click();
	}
}
