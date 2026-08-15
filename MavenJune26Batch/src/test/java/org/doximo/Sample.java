package org.doximo;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Sample {

	public static void main(String[] args) throws IOException {
		//File location
		File file=new File("C:\\Users\\Ezhil\\eclipse-workspace\\MavenJune26Batch\\target\\newfile.xlsx");
		
		//To read
		FileInputStream finStream=new FileInputStream(file);
		
		//Workbook
		Workbook w=new XSSFWorkbook(finStream);
		
		//To get particular sheet from workbook
		Sheet s = w.getSheet("input");
		
		int numberOfRows = s.getPhysicalNumberOfRows();
		System.out.println("No of Rows: "+numberOfRows);
		
		Row r = s.getRow(0);
		int numberOfCells = r.getPhysicalNumberOfCells();
		System.out.println("No of Cells: "+numberOfCells);

	}

}
