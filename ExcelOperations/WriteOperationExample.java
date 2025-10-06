package com.ExcelOperations;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteOperationExample {

	public static void main(String[] args) throws IOException {
		FileInputStream excelTestDataFile=new FileInputStream("C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\April\\AutomationScripts\\src\\com\\ExcelOperations\\ReadData.xlsx");

		XSSFWorkbook excelWorkbook=new XSSFWorkbook(excelTestDataFile);
		XSSFSheet workbookSheet=excelWorkbook.createSheet("Test");
		
		XSSFRow sheetOfRow=workbookSheet.createRow(9);
		XSSFCell rowOfCell=sheetOfRow.createCell(7);
		rowOfCell.setCellValue("Tools");
		
		FileOutputStream saveExcelTestDataFile=new FileOutputStream("C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\April\\AutomationScripts\\src\\com\\ExcelOperations\\ReadData.xlsx");
		excelWorkbook.write(saveExcelTestDataFile);
	}

}
