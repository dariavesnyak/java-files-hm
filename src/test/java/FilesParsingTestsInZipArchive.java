import com.codeborne.pdftest.PDF;
import com.codeborne.xlstest.XLS;
import com.opencsv.CSVReader;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.io.InputStreamReader;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class FilesParsingTestsInZipArchive {

    private ClassLoader cl = FilesParsingTestsInZipArchive.class.getClassLoader();


    @DisplayName("Проверка CSV файла в zip архиве")
    @Test
    void checkCVSfileContainStringArray() throws Exception {
        try (ZipInputStream zip = new ZipInputStream(cl.getResourceAsStream("test_files.zip")
        )) {
            ZipEntry entry;
            while ((entry = zip.getNextEntry()) != null) {
                if (entry.getName().contains("csv")) {
                    CSVReader csvReader = new CSVReader(new InputStreamReader(zip));
                    List<String[]> data = csvReader.readAll();
                    Assertions.assertEquals(4, data.size());
                    Assertions.assertArrayEquals(
                            new String[] {"Git Pocket Guide", "Richard E. Silverman"},
                            data.get(0)
                    );
                    Assertions.assertArrayEquals(
                            new String[] {"Learning JavaScript Design Patterns", "Addy Osmani"},
                            data.get(1)
                    );
                }
            }
        }
    }

    @DisplayName("Проверка PDF файла в zip архиве")
    @Test
    void checkPDFfileContainTitle() throws Exception {
        try (ZipInputStream zip = new ZipInputStream(cl.getResourceAsStream("test_files.zip")
        )) {
            ZipEntry entry;
            while ((entry = zip.getNextEntry()) != null) {
                if  (entry.getName().contains("pdf")) {
                    PDF pdf = new PDF(zip);
                    Assertions.assertEquals("Тестовый файл", pdf.title);
                }
            }
        }
    }

    @Test
    @DisplayName("Проверка таблицы на содержание значения")
    void checkXlsFileContainText() throws Exception {

        try (ZipInputStream zip = new ZipInputStream(cl.getResourceAsStream("test_files.zip"))) {
            ZipEntry entry;
            while ((entry = zip.getNextEntry()) != null) {
                if  (entry.getName().contains("xlsx")) {
                    XLS xls = new XLS(zip);
                    String actualValue = xls.excel.getSheetAt(0).getRow(1).getCell(0).getStringCellValue();
                    Assertions.assertTrue(actualValue.contains("Git Pocket Guide"));
                }
            }
        }
    }
}
