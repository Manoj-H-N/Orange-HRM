package TestCaseRepo;

import org.testng.annotations.Test;

import GenericUtility.BaseClass;
import ObjectRepo.AddNewPimPage;
import ObjectRepo.HomePage;
import ObjectRepo.PimPage;

public class TC_003 extends BaseClass {
	@Test
	
	public void OE_003() throws Exception {
		HomePage hp = new HomePage(driver);
		hp.clickPimMenu();
		PimPage pp = new PimPage(driver);
		pp.clickOnAddNewPimIcon();
		
		AddNewPimPage anpp = new AddNewPimPage(driver);
		String fName = eUtil.getSingleCellDataFromExcelFile("Pim", 4, 1);
		String mName = eUtil.getSingleCellDataFromExcelFile("Pim", 4, 2);
		String lName = eUtil.getSingleCellDataFromExcelFile("Pim", 4, 3);
		Thread.sleep(3000);
		anpp.getCreateRatioBtn();
		Thread.sleep(1000);
		String uName = eUtil.getSingleCellDataFromExcelFile("Pim", 4, 5);
		String pName = eUtil.getSingleCellDataFromExcelFile("Pim", 4, 6);
		String cpName = eUtil.getSingleCellDataFromExcelFile("Pim", 4, 7);
		anpp.addNewPimPage(fName, mName, lName, uName, pName, cpName);
		Thread.sleep(2000);
		anpp.getSaveBtn();
    }

}
