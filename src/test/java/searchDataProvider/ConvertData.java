package searchDataProvider;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;

public class ConvertData {
    public static String[] getSearchData(String filePath,String sheetName){
        try {
            FileInputStream fis = new FileInputStream(filePath);
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            XSSFSheet sheet = workbook.getSheet(sheetName);
            int rowCount = sheet.getLastRowNum(); // e.g., 5 for rows 0–5
            int colCount = 0; // Fix 2: Only username (A) and password (B)
            String[] data = new String[rowCount];

            // Fix 3: Use i <= rowCount to include the last row
            for (int i = 1; i <= rowCount; i++) {
                    XSSFCell cell = sheet.getRow(i).getCell(colCount);
                    data[i - 1] = (cell != null) ? cell.toString() : "";
            }
            workbook.close();
            fis.close();
            return data;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
