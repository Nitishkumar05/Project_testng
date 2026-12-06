import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class FileRead {

    public static void main(String[] args) throws Exception {

        File f = new File("C:\\Users\\nitis\\eclipse-woekspace1\\FrameWorkClass2\\upload\\FrameWork_test_DB.xlsx");

        FileInputStream fin = new FileInputStream(f);

        XSSFWorkbook w = new XSSFWorkbook(fin);

        Sheet sheet = w.getSheet("Sheet1");
        
        for(int i=0;i<sheet.getPhysicalNumberOfRows();i++)
        {
        	Row row = sheet.getRow(i);
        	for (int j=0;j<row.getPhysicalNumberOfCells();j++)
        	{
        		Cell cell = row.getCell(j);
        		CellType cellType = cell.getCellType();
        		String value="";
        		if(cellType == cellType.STRING)
        		{
        			value = cell.getStringCellValue();
        		}
        		else
        		{
        			double d = cell.getNumericCellValue();
        			long l=(long)d;
        			value = String.valueOf(l);
        		}
        		System.out.println(value);
        	}
        	
        }

        // Row r = sheet.getRow(1);

        // Cell c = r.getCell(0);
//        int physicalNumberOfRows = sheet.getPhysicalNumberOfRows();
//        System.out.println(physicalNumberOfRows);
//        
//        Row r = sheet.getRow(0);
//        
//        int physicalNumberOfCells = r.getPhysicalNumberOfCells();
//        System.out.println(physicalNumberOfCells);
      //  System.out.println(c);

        // w.close();
        // fin.close();
    }
}