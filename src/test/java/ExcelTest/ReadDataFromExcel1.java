package ExcelTest;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadDataFromExcel1 {
	public static void main (String [] args) throws IOException {
		FileInputStream fis = new FileInputStream("E:\\New folder\\Eclipse WS\\ToolsQA\\data.xlsx");
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sh = wb.getSheet("Sheet1");
		XSSFRow rw;
		
		int row = sh.getLastRowNum();
		int cell = sh.getRow(0).getLastCellNum();
		System.out.println("Show data on console");

		for(int i=0; i<=row; i++)
		{
			rw = sh.getRow(i);
			for(int j=0; j<cell; j++)
			{
				String data = sh.getRow(i).getCell(j).toString();
				System.out.print(data+"\t");
			}
			System.out.println();
		}
		wb.close();
		fis.close();
		
	}

}
