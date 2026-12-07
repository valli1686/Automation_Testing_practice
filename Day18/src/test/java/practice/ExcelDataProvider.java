package practice;
import java.io.InputStream;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

public class ExcelDataProvider {
    @DataProvider(name = "excelLoginData")
    public static Object[][] getData() throws Exception {
        try (InputStream input = ExcelDataProvider.class.getResourceAsStream("/testdata.xlsx")) {
            if (input == null) throw new IllegalStateException("Missing testdata.xlsx");
            try (Workbook workbook = new XSSFWorkbook(input)) {
                Sheet sheet = workbook.getSheet("Login");
                if (sheet == null) throw new IllegalStateException("Missing Login sheet");
                Object[][] data = new Object[sheet.getLastRowNum()][3];
                DataFormatter formatter = new DataFormatter();
                for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                    Row row = sheet.getRow(i);
                    for (int k = 0; k < 3; k++) {
                        String value = row == null ? "" : formatter.formatCellValue(row.getCell(k));
                        data[i - 1][k] = value.equals("(blank)") ? "" : value;
                    }
                }
                return data;
            }
        }
    }
}
