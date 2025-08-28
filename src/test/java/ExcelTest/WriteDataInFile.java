package ExcelTest;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteDataInFile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		FileOutputStream fos = new FileOutputStream("E:\\New folder\\Eclipse WS\\ToolsQA\\WrittenData.xlsx");
		XSSFWorkbook wb = new XSSFWorkbook();
		XSSFSheet sh = wb.createSheet();
		XSSFRow rw = sh.createRow(0);
		rw.createCell(0).setCellValue("Java");
		rw.createCell(1).setCellValue("Selenium");
		rw.createCell(2).setCellValue("200");
		
		XSSFRow rw1 = sh.createRow(1);
		rw1.createCell(0).setCellValue("C");
		rw1.createCell(1).setCellValue("Selenium");
		rw1.createCell(2).setCellValue("321");
		
		XSSFRow rw2 = sh.createRow(2);
		rw2.createCell(0).setCellValue("C++");
		rw2.createCell(1).setCellValue("Test");
		rw2.createCell(2).setCellValue("333");
		
		wb.write(fos);
		wb.close();
		fos.close();
		
		System.out.println("File created successfully check by refreshing project.");



	}

}
