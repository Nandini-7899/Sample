package com.ExcelOperations;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadOperations {

	public static void main(String[] args) throws IOException {
		
		FileInputStream excelTestDataFile=new FileInputStream("C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\April\\AutomationScripts\\src\\com\\ExcelOperations\\ReadData.xlsx");

	XSSFWorkbook excelWorkbook=new XSSFWorkbook(excelTestDataFile);
	XSSFSheet workbookSheet=excelWorkbook.getSheet("Sheet1");
	XSSFRow sheetOfRow=workbookSheet.getRow(8);
	XSSFCell rowOfCell=sheetOfRow.getCell(3);
	String testData=rowOfCell.getStringCellValue();
	System.out.println(testData);
	
	}

}
