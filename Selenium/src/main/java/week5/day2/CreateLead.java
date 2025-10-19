package week5.day2;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CreateLead extends ProjectSpecifiMethod {

	@DataProvider(name = "getData")
	public String[][] fetchData() throws IOException {

//		String[][] data = new String[3][4];
//
//		data[0][0] = "Testleaf";
//		data[0][1] = "Dilip";
//		data[0][2] = "Kumar";
//		data[0][3] = "90807060";
//
//		data[1][0] = "Testleaf";
//		data[1][1] = "Aravind";
//		data[1][2] = "R";
//		data[1][3] = "80907060";
//
//		data[2][0] = "Testleaf";
//		data[2][1] = "Ragu";
//		data[2][2] = "G";
//		data[2][3] = "70809060";

		return ExcelDataToTestCase.excelSheet();
	}

	@Test(dataProvider = "getData")
	public void createLead(String cName, String fName, String lName, String phNo) {

		driver.findElement(By.linkText("Leads")).click();
		driver.findElement(By.linkText("Create Lead")).click();
		driver.findElement(By.id("createLeadForm_companyName")).sendKeys(cName);
		driver.findElement(By.id("createLeadForm_firstName")).sendKeys(fName);
		driver.findElement(By.id("createLeadForm_lastName")).sendKeys(lName);
		driver.findElement(By.id("createLeadForm_primaryPhoneNumber")).sendKeys(phNo);
		driver.findElement(By.name("submitButton")).click();
		String text = driver.findElement(By.id("viewLead_companyName_sp")).getText();
		if (text.contains("Testleaf")) {
			System.out.println("Lead created successfully");
		} else {
			System.out.println("Lead is not created");
		}

//		Test -->
//		<test name="LeadsTest1">
//			<parameter name="browser" value="edge"></parameter>
//			<classes>
//				<class name="week5.day2.EditLead" />
//			</classes>
//		</test> <!--
	}

}
