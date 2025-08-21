package driverFactory;

import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import commonFunctions.CustomerPage;
import commonFunctions.SupplierPage;
import util.AppUtil;
import util.ExcelFileUtil;

public class AppTest extends AppUtil {
	String FileInputData="./DataTables/ERP data.xlsx";
	String FileOutputData="./DataTables/SupplierModule.xlsx";
	String FileOutputData1="./DataTables/CustomerModule.xlsx";
	ExtentReports reports;
	ExtentTest logger;
	
	@Test(enabled=true, priority=0)
	public void verifySupplier() throws Throwable {
		reports =new ExtentReports("./target/ERP/supplier.html");
		logger=reports.startTest("supplier");
		
		//create object for ExcelFileUtil class
		ExcelFileUtil xl=new ExcelFileUtil(FileInputData);
		int rc=xl.Rowcount("supplierdata");
		Reporter.log("No of rows are ::" + rc, true);
		logger.log(LogStatus.INFO, "No of rows are ::" + rc);
		for(int i=1;i<=rc;i++) {
			String sname=xl.getCellData("supplierdata", i, 0);
			String address=xl.getCellData("supplierdata", i, 1);
			String city=xl.getCellData("supplierdata", i, 2);
			String country=xl.getCellData("supplierdata", i, 3);
			String cperson=xl.getCellData("supplierdata", i, 4);
			String phno=xl.getCellData("supplierdata", i, 5);
			String email=xl.getCellData("supplierdata", i, 6);
			String mnumber=xl.getCellData("supplierdata", i, 7);
			String notes=xl.getCellData("supplierdata", i, 8);
			
			SupplierPage sup=PageFactory.initElements(driver, SupplierPage.class);
			boolean res=sup.add_Supplier(sname, address, city, country, cperson, phno, email, mnumber, notes);
			if(res) {
				xl.setCellData("supplierdata", i, 9, "Pass",FileOutputData );
				logger.log(LogStatus.PASS, "supplier added successfully");
			}
			else {
				xl.setCellData("supplierdata", i, 9, "Fail",FileOutputData );
				logger.log(LogStatus.FAIL, "supplier added successfully");
			}
			reports.endTest(logger);
			reports.flush();
			
		}
	}
	
	@Test(enabled=true,priority=1)
	public void validateCustomer() throws Throwable {
		reports =new ExtentReports("./target/ERP/customer.html");
		
		ExcelFileUtil xl=new ExcelFileUtil(FileInputData);
		int rc=xl.Rowcount("CustomerData");
		Reporter.log("No of rows in customer sheet::" + rc, true);
		for(int i=1;i<=rc;i++) {
			logger=reports.startTest("validate test");
			String cname=xl.getCellData("CustomerData", i, 0);
			String address=xl.getCellData("CustomerData", i, 1);
			String city=xl.getCellData("CustomerData", i, 2);
			String country=xl.getCellData("CustomerData", i, 3);
			String cperson=xl.getCellData("CustomerData", i, 4);
			String phno=xl.getCellData("CustomerData", i, 5);
			String email=xl.getCellData("CustomerData", i, 6);
			String mnumber=xl.getCellData("CustomerData", i, 7);
			String notes=xl.getCellData("CustomerData", i, 8);
			logger.log(LogStatus.INFO, cname+"---"+address+"---"+city+"---"+country+"---"+cperson+"---"+phno+"---"+
			email+"---"+mnumber+"---"+notes);	
			CustomerPage cus=PageFactory.initElements(driver, CustomerPage.class);
			boolean res=cus.add_Customer(cname, address, city, country, cperson, phno, email, mnumber, notes);
			if(res) {
				xl.setCellData("CustomerData", i, 9, "Pass", FileOutputData1);
				logger.log(LogStatus.PASS, "customer added successfully");
			}
			else {
				xl.setCellData("CustomerData", i, 9, "Fail", FileOutputData1);
				logger.log(LogStatus.FAIL, "customer added unsuccessfully");
			}
			reports.endTest(logger);
			reports.flush();
			}
	}

}
