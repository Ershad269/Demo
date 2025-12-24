package com.ninzacrm.genericutility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	
	public String oGetDataFromExcel(String Sheetname ,int r,int c) throws EncryptedDocumentException, IOException {
FileInputStream eis = new FileInputStream("./src/main/resources/CreateCampaign.xlsx");
		
		Workbook wb = WorkbookFactory.create(eis);
		
		Sheet sh=wb.getSheet(Sheetname);
		
		Row row= sh.getRow(r);
		
		Cell cell = row.getCell(c);
		
		String value = cell.getStringCellValue();
		
		return value;
	}

}
