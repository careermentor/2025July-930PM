package firstPkg;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class FileHandling_Excel 
{

	public static void readexcel() throws Exception
	{
		FileInputStream fis = new FileInputStream("C:\\TestData\\learnexcel.xlsx");
		
		
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		
		XSSFSheet sh1 = wb.getSheet("learn");
		
		
		int nr = sh1.getPhysicalNumberOfRows();
		
		System.out.println(nr);
		
		for(int i =0; i<nr; i++)
		{
			XSSFRow row = sh1.getRow(i);
			
			int nc = row.getPhysicalNumberOfCells();
			
			for(int j=0; j<nc; j++)
			{
				XSSFCell col = row.getCell(j);
				
				if(col.getCellType() == CellType.STRING)
				{
					System.out.print(col.getStringCellValue() +"    " );
				}
			
				else if(col.getCellType() == CellType.NUMERIC)
				{
					System.out.print(col.getNumericCellValue() +"    " );
				}
				
				else if(col.getCellType() == CellType.BOOLEAN)
				{
					System.out.print(col.getBooleanCellValue() +"    " );
				}
				
				
				
			}
			
			System.out.println();
			
		}
		/*
		
		//row1
		XSSFRow row1 = sh1.getRow(0);
		
		XSSFCell col1 = row1.getCell(0);
		System.out.print(col1.getStringCellValue() +"    " );
		
		XSSFCell col2 = row1.getCell(1);
		System.out.print(col2.getStringCellValue()+"    " );
		
		XSSFCell col3 = row1.getCell(2);
		System.out.print(col3.getNumericCellValue()+"    " );
		
		XSSFCell col4 = row1.getCell(3);
		System.out.print(col4.getBooleanCellValue() +"    " );
		
		XSSFCell col5 = row1.getCell(4);
		System.out.print(col5.getDateCellValue() +"    " );
		
		System.out.println();
		
		//row2
		
		XSSFRow row2 = sh1.getRow(1);
		
		XSSFCell col21 = row2.getCell(0);
		System.out.print(col21.getStringCellValue()+"    " );
		
		XSSFCell col22 = row2.getCell(1);
		System.out.print(col22.getStringCellValue()+"    " );
		
		XSSFCell col23 = row2.getCell(2);
		System.out.print(col23.getStringCellValue()+"    " );
		
		*/
		
	}
	
	
	public static void main(String[] args) throws Exception {
		readexcel();
	}
	
}
