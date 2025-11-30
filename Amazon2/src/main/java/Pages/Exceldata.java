package Pages;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;

public class Exceldata {
	
	
	@DataProvider(name = "akash")
    public void getDataFromExcel() throws IOException {
 
	FileInputStream file=new FileInputStream("C:\\Users\\hp\\Documents\\Book4.xlsx");//
		
		Workbook work=WorkbookFactory.create(file);//it use to open the excel file
	 
	
		
		Sheet sht= work.getSheet("Sheet1");
		
		for (Row row : sht) {
		    for (Cell cell : row) {
		          System.out.print(cell.getStringCellValue() + "\t");
		    }
		}
	}


}
