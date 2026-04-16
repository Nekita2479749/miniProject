package utils;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ExcelUtils {
    private String excelPath;
    private FileInputStream fis;
    private Workbook workbook;
    //constructor
    public ExcelUtils(String excelPath) throws IOException {
        this.excelPath = excelPath;
        fis = new FileInputStream(excelPath);
        workbook = new XSSFWorkbook(fis);
    }
    public Sheet getSheetAt(int index) {
        return workbook.getSheetAt(index);
    }
    public void saveAndClose() throws IOException {
        fis.close();
        FileOutputStream fos = new FileOutputStream(excelPath);
        workbook.write(fos);
        fos.close();
        workbook.close();
    }
}
