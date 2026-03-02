package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadindDataFromMultipleRow {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		FileInputStream fis=new FileInputStream("./src\\test\\resources\\M46.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		int rowcount = sh.getLastRowNum();
		
		/*
		for(int i=1;i<=rowcount;i++)
		{
			String value1 = sh.getRow(i).getCell(0).getStringCellValue();
			String value2 = sh.getRow(i).getCell(1).getStringCellValue();
			System.out.println(value1+"=="+value2);
		}
		*/
		for (Row row : sh) {
			String value = row.getCell(0).getStringCellValue();
			String value1=row.getCell(1).getStringCellValue();
			//String value2 = row.getCell(2).getStringCellValue();
			System.out.println(value+"=="+value1);
		}
	
		}public ReadindDataFromMultipleRow() {
			// TODO Auto-generated constructor stub
		}
	}

