package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToRegisterDemoWebUsingExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./testData/testData1.xlsx"); 
		Workbook wb = WorkbookFactory.create(fis);
		
		String URL = wb.getSheet("Sheet2").getRow(0).getCell(0).toString();
		String FIRSTNAME = wb.getSheet("Sheet2").getRow(1).getCell(0).getStringCellValue();
		String LASTNAME = wb.getSheet("Sheet2").getRow(2).getCell(0).getStringCellValue();
		String EMAIL = wb.getSheet("Sheet2").getRow(3).getCell(0).getStringCellValue();
		String PW = wb.getSheet("Sheet2").getRow(4).getCell(0).getStringCellValue();
		String CPW = wb.getSheet("Sheet2").getRow(1).getCell(0).getStringCellValue();
		
		// test scripts
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get(URL);
		driver.findElement(By.id("gender-female")).click();
		driver.findElement(By.id("FirstName")).sendKeys(FIRSTNAME);
		driver.findElement(By.id("LastName")).sendKeys(LASTNAME);
		driver.findElement(By.id("Email")).sendKeys(EMAIL);
		driver.findElement(By.id("Password")).sendKeys(PW);
		driver.findElement(By.id("ConfirmPassword")).sendKeys(CPW);
		driver.findElement(By.id("register-button")).click();
		
		
				
		
		
		
		

	}

}
