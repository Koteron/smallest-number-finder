package koteron.number_finder.util;

import koteron.number_finder.exception.BadRequestException;
import koteron.number_finder.exception.NotFoundException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Component
public class ExcelReader {
    public int[] readIntegers(String filePath) {
        List<Integer> list = new ArrayList<>();
        try (FileInputStream fis = new FileInputStream(filePath);
             XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

            XSSFSheet sheet = workbook.getSheetAt(0);

            for (Row row : sheet) {
                list.add((int) row.getCell(0).getNumericCellValue());
            }

        } catch (FileNotFoundException e) {
            throw new NotFoundException("File not found");
        } catch (IOException | IllegalStateException e) {
            throw new BadRequestException("An error occurred during file read: " + e.getMessage());
        }

        int[] primitiveArray = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            primitiveArray[i] = list.get(i);
        }

        return primitiveArray;
    }
}
