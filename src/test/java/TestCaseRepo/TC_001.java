package TestCaseRepo;

import org.testng.annotations.Test;

import GenericUtility.BaseClass;
import ObjectRepo.AddNewPimPage;
import ObjectRepo.HomePage;
import ObjectRepo.PimPage;

public class TC_001 extends BaseClass {
	
	@Test
	public void OE_001() throws Exception {
		HomePage hp = new HomePage(driver);
		hp.clickPimMenu();
		PimPage pp = new PimPage(driver);
		pp.clickOnAddNewPimIcon();
		
		AddNewPimPage anpp = new AddNewPimPage(driver);
		String fName = eUtil.getSingleCellDataFromExcelFile("Pim", 1, 1);
		String lName = eUtil.getSingleCellDataFromExcelFile("Pim", 1, 2);
		anpp.addNewPimPage(fName, lName);
		Thread.sleep(2000);
		anpp.getSaveBtn();
	}
	
//	
	
}
