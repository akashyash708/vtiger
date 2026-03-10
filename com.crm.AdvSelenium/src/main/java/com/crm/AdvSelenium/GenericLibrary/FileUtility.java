package com.crm.AdvSelenium.GenericLibrary;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtility {

	public String readDataFromProperty(String key) throws IOException {
		FileInputStream f=new FileInputStream(ipathConstraints.propertypath);
		Properties p=new Properties();
		p.load(f);
		String data = p.getProperty(key);
		return data;
	}
	
	public String readDataFromExcel(String sheet,int row,int cell) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream(ipathConstraints.excelpath);
		Workbook wb = WorkbookFactory.create(fis);
	    String data = wb.getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
	    return data;
		
		
		
	}
}
