package TestCaseRepo;

import GenericUtility.BaseClass;
import ObjectRepo.AddNewPimPage;
import ObjectRepo.HomePage;
import ObjectRepo.PimPage;

public class TC_002 extends BaseClass {
	
	public void OE_002() throws Exception {
		HomePage hp = new HomePage(driver);
		hp.clickPimMenu();
		PimPage pp = new PimPage(driver);
		pp.clickOnAddNewPimIcon();
		
		AddNewPimPage anpp = new AddNewPimPage(driver);
		String fName = eUtil.getSingleCellDataFromExcelFile("Pim", 1, 1);
		String mName = eUtil.getSingleCellDataFromExcelFile("Pim", 1, 2);
		String lName = eUtil.getSingleCellDataFromExcelFile("Pim", 1, 3);
		anpp.addNewPimPage(fName, mName, lName);
		Thread.sleep(2000);
		anpp.getSaveBtn();
	}

}
