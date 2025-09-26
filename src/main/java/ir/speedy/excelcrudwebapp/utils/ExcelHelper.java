package ir.speedy.excelcrudwebapp.utils;

import ir.speedy.excelcrudwebapp.models.User;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExcelHelper {

    private static final String[] HEADERS = new String[]{"Id", "FirstName", "LastName", "BirthDate"};
    private static final String SHEET_NAME = "Users";

    public void writeExcelToDisk(String filePath, List<User> users) throws IOException {
        try (Workbook workbook = new XSSFWorkbook();
             FileOutputStream fileOut = new FileOutputStream(filePath)) {
            Sheet sheet = workbook.createSheet(SHEET_NAME);
            Row row = sheet.createRow(0);
            for (int i = 0; i < HEADERS.length; i++) {
                Cell cell = row.createCell(i);
                cell.setCellValue(HEADERS[i]);
            }
            int rowNum = 1;
            for (User user : users) {
                row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(user.getId());
                row.createCell(1).setCellValue(user.getName());
                row.createCell(2).setCellValue(user.getLastName());
                row.createCell(3).setCellValue(user.getBirthDate());
            }
            workbook.write(fileOut);
        }
    }public void writeExcelToResponse(List<User> users, HttpServletResponse response) throws IOException {
        try (Workbook workbook = new XSSFWorkbook();
             ServletOutputStream outputStream = response.getOutputStream()) {
            Sheet sheet = workbook.createSheet(SHEET_NAME);
            Row row = sheet.createRow(0);
            for (int i = 0; i < HEADERS.length; i++) {
                Cell cell = row.createCell(i);
                cell.setCellValue(HEADERS[i]);
            }
            int rowNum = 1;
            for (User user : users) {
                row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(user.getId());
                row.createCell(1).setCellValue(user.getName());
                row.createCell(2).setCellValue(user.getLastName());
                row.createCell(3).setCellValue(user.getBirthDate());
            }
            workbook.write(outputStream);
        }
    }



    public List<User> readExcel(String filePath) throws IOException {
        List<User> userList = new ArrayList<>();
        try (FileInputStream fileIn = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fileIn)) {
            Sheet sheet = workbook.getSheet(SHEET_NAME);
            if (sheet == null|| sheet.getLastRowNum()==0 ) {
                return userList;
            }

            Iterator<Row> rows = sheet.iterator();
            rows.next();

            while (rows.hasNext()) {
                Row row = rows.next();
                User user = new User();
                user.setId(row.getCell(0).getStringCellValue());
                user.setName((String) row.getCell(1).getStringCellValue());
                user.setLastName((String) row.getCell(2).getStringCellValue());
                user.setBirthDate((String) row.getCell(3).getStringCellValue());

                userList.add(user);
            }
        }
        return userList;
    }

    public void updateExcel(String filePath, String id, User updatedUser) throws IOException {
        try (FileInputStream fileIn = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fileIn)) {
            Sheet sheet = workbook.getSheet(SHEET_NAME);

            for (Row row : sheet) {
                if (row.getRowNum() == 0)
                    continue;
                if (row.getCell(0).getStringCellValue().equals(id)) {
                    if (updatedUser.getName() != null)
                        row.getCell(1).setCellValue(updatedUser.getName());
                    if (updatedUser.getLastName() != null)
                        row.getCell(2).setCellValue(updatedUser.getLastName());
                    if (updatedUser.getBirthDate() != null)
                        row.getCell(3).setCellValue(updatedUser.getBirthDate());
                    break;
                }
            }
            try (FileOutputStream fileOut = new FileOutputStream(filePath)) {
                workbook.write(fileOut);
            }
        }
    }

    public void deleteExcelRow(String filePath, String id) throws IOException {
        try (FileInputStream fileIn = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fileIn)) {
            Sheet sheet = workbook.getSheet(SHEET_NAME);

            for (Row row : sheet) {
                if (row.getRowNum() == 0)
                    continue;
                if (row.getCell(0).getStringCellValue().equals(id)) {
                    int rowNum = row.getRowNum();
                    sheet.removeRow(row);
                    break;
                }
            }
            try (FileOutputStream fileOut = new FileOutputStream(filePath)) {
                workbook.write(fileOut);
            }
        }
    }


}
