import java.io.File;
import java.io.FileOutputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class FileWrite {
	public static void main(String[] args) throws Exception {
		
		File f = new File("C:\\Users\\nitis\\eclipse-woekspace1\\FrameWorkClass2\\upload\\Book1.xlsx");
		XSSFWorkbook w= new XSSFWorkbook();
		XSSFSheet sheet=w.createSheet("Input");
		XSSFRow row=sheet.createRow(0);
		XSSFCell cell=row.createCell(0);
		cell.setCellValue("java");
		
		FileOutputStream fin = new FileOutputStream(f);
		w.write(fin);
		System.out.println("Finished");
	}

}
