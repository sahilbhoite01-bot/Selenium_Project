package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
        FileInputStream fls = new FileInputStream(".\\src\\test\\resources\\Manual testing project.xlsx");
        Workbook wb = WorkbookFactory.create(fls);
        Sheet sh = wb.getSheet("Sheet1");
        String data1 = sh.getRow(0).getCell(0).toString();
        String data2 = sh.getRow(0).getCell(1).toString();
        String data3 = sh.getRow(0).getCell(2).toString();
        String data4 = sh.getRow(0).getCell(3).toString();
        String data5 = sh.getRow(0).getCell(4).toString();
        String data6 = sh.getRow(0).getCell(5).toString();
        System.out.println(data1);
        System.out.println(data2);
        System.out.println(data3);
        System.out.println(data4);
        System.out.println(data5);
        System.out.println(data6);
	}

}
