package com.neotech.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {

	private static Workbook book;
	private static Sheet sheet;

	// 1st we are sending a filepath to method
	private static void openExcel(String filePath) {
		try {
			FileInputStream fis = new FileInputStream(filePath);
			book = new XSSFWorkbook(fis);
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	// 2nd we are loading the sheet
	private static void loadSheet(String sheetName) {
		sheet = book.getSheet(sheetName);

	}

	// 3rd count the rows
	private static int rowCount() {
		return sheet.getPhysicalNumberOfRows();
	}

	// 4th count the columns
	private static int columnCount(int rowIndex) {
		return sheet.getRow(rowIndex).getLastCellNum();
	}

	private static String cellData(int rowIndex, int columnIndex) {
		return sheet.getRow(rowIndex).getCell(columnIndex).getRichStringCellValue().toString();
	}

	// This method useful for testNg framework we just wanted to create just in case
	// !

	public static Object[][] excelIntoArray(String filePath, String sheetName) {
		// open the file
		openExcel(filePath);

		// load the sheet
		loadSheet(sheetName);

		// define the number of rows
		int rowNumber = rowCount();

		// defining the number of columns
		int columnNumber = columnCount(0);

		Object[][] data = new Object[rowNumber - 1][columnNumber];

		for (int row = 1; row < rowNumber; row++) {
			for (int col = 0; col < columnNumber; col++) {
				data[row - 1][col] = cellData(row, col); // Re-assigning the data object !
			}
		}
		return data;

	}

	// This is the method for cucumber framework
	public static List<Map<String, String>> excelIntoListOfMaps(String filePath, String sheetName) {
		// open the excel file
		openExcel(filePath);

		// load the sheet
		loadSheet(sheetName);

		List<Map<String, String>> list = new ArrayList<>();

		for (int row = 1; row < rowCount(); row++) {
			Map<String, String> rowMap = new LinkedHashMap<>();

			for (int col = 0; col < columnCount(row); col++) {
				String key = cellData(0, col);
				String value = cellData(row, col);

				rowMap.put(key, value);

			}
			list.add(rowMap);

		}
		return list;
	}
}
