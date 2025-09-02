import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.safari.SafariDriver;

public class FlipkartPageUrl {

	public static void main(String[] args) throws IOException {
		
		WebDriver driver = new SafariDriver();
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		
		List<WebElement> eles = driver.findElements(By.xpath("//a"));
		FileInputStream fis = new FileInputStream("./Excel/Data.xlsx");
		XSSFWorkbook book = new XSSFWorkbook(fis);
		XSSFSheet sheet = book.createSheet("Flipkart Links");
		for(int i=0; i<eles.size(); i++)
		{
			WebElement ele = eles.get(i);
			String url = ele.getAttribute("href");
			XSSFRow row = sheet.createRow(i);
			XSSFCell cell = row.createCell(0);
			cell.setCellValue(url);
			
		}
		
		FileOutputStream fos = new FileOutputStream("./Excel/Data.xlsx");
		book.write(fos);
		book.close();
		fis.close();
		fos.close();
		driver.quit();
		
		
	}

}
