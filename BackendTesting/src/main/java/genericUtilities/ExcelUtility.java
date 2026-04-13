package genericUtilities;

	import java.io.FileInputStream;
	import java.io.FileOutputStream;

	import org.apache.poi.ss.usermodel.Workbook;
	import org.apache.poi.ss.usermodel.WorkbookFactory;
	import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;


	public class ExcelUtility {

		public String getDatafromexcel(String sheetName,int rowNum,int celNum) throws Throwable {
			
			FileInputStream fis=new FileInputStream("./testdata/testScriptdata.xlsx");
			Workbook wb=WorkbookFactory.create(fis);
			String data=wb.getSheet(sheetName).getRow(rowNum).getCell(celNum).getStringCellValue();
			wb.close();
			return data;
			
		}
		
		public int getRowcount(String sheetName) throws Throwable {
			FileInputStream fis=new FileInputStream("./testdata/testScriptdata.xlsx");
			
			Workbook wb=WorkbookFactory.create(fis);
			int rowcount=wb.getSheet(sheetName).getLastRowNum();
			wb.close();
			return rowcount;
			
		}
		public int getColumncount(String sheetName) throws Throwable {

		    FileInputStream fis = new FileInputStream("./testdata/testScriptdata.xlsx");
		    Workbook wb = WorkbookFactory.create(fis);

		    Sheet sh = wb.getSheet(sheetName);
		    Row row = sh.getRow(0); // header row

		    int columncount = row.getLastCellNum();

		    wb.close();
		    return columncount;
		}
		public void setDataIntoExcel(String sheetName,int rowNum,int celNum,String data) throws Throwable {
			FileInputStream fis=new FileInputStream("./testdata/testScriptdata.xlsx");
			Workbook wb=WorkbookFactory.create(fis);
	        wb.getSheet(sheetName).getRow(rowNum).createCell(celNum);
	        
	        FileOutputStream fos=new FileOutputStream("./testdata/testScriptdata.xlsx");
	        wb.write(fos);
	        wb.close();
			
		}
		
		

	}

