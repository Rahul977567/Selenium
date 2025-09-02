import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.safari.SafariDriver;

public class DataFetchFromExcel {

	public static void main(String[] args) throws IOException, InterruptedException {

		
		FileInputStream fis = new FileInputStream("./Excel/Data.xlsx");
		XSSFWorkbook book = new XSSFWorkbook(fis);
		XSSFSheet sheet = book.getSheet("Sheet1");
		XSSFRow row1 = sheet.getRow(1);
		XSSFCell cell1 = row1.getCell(0);
		String value1 = cell1.getStringCellValue();
		XSSFCell cell2 = row1.getCell(1);
		String value2 = cell2.getStringCellValue();
		
		WebDriver driver = new SafariDriver();
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
		
		driver.findElement(By.name("email")).sendKeys(value1);
		driver.findElement(By.name("pass")).sendKeys(value2);
		
		driver.findElement(By.name("login")).click();
		
		
		
		
	}

}
