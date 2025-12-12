package com.conduit.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.util.*;

public class ExcelUtils {
    private String path;
    private Workbook workbook;

    public ExcelUtils(String path) {
        try {
            this.path = path;
            FileInputStream fis = new FileInputStream(new File(path));
            workbook = new XSSFWorkbook(fis);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Map<String, String>> getData(String sheetName) {
        List<Map<String, String>> data = new ArrayList<>();
        Sheet sheet = workbook.getSheet(sheetName);
        if (sheet == null) return data;
        Row headerRow = sheet.getRow(0);
        int colCount = headerRow.getLastCellNum();
        for (int r = 1; r <= sheet.getLastRowNum(); r++) {
            Row row = sheet.getRow(r);
            if (row == null) continue;
            Map<String, String> rowData = new HashMap<>();
            for (int c = 0; c < colCount; c++) {
                Cell headerCell = headerRow.getCell(c);
                Cell cell = row.getCell(c);
                String header = headerCell.getStringCellValue();
                String value = "";
                if (cell != null) {
                    cell.setCellType(CellType.STRING);
                    value = cell.getStringCellValue().trim();
                }
                rowData.put(header, value);
            }
            data.add(rowData);
        }
        return data;
    }
}

