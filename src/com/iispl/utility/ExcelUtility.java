package com.iispl.utility;

import com.iispl.entity.SourceSystem;
import com.iispl.entity.Transaction;
import com.iispl.enums.*;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ExcelUtility {

    public List<Transaction> readTransactionsFromExcel(SourceSystem source) {
        List<Transaction> transactions = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(source.getFilePath());
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);

            for (int i = 1; i <= sheet.getLastRowNum(); i++) { // skip header
                Row row = sheet.getRow(i);

                if (row == null) continue;

                Transaction t = new Transaction();

                t.setTxnId(UUID.randomUUID());
                t.setSourceId(source.getSourceId());
                t.setFromBank(BankName.valueOf(source.getSourceName().toUpperCase()));

                t.setToBank(BankName.valueOf(getCellStringValue(row.getCell(0))));
                t.setAmount(BigDecimal.valueOf(row.getCell(1).getNumericCellValue()));
                t.setChannel(Channel.valueOf(getCellStringValue(row.getCell(2))));
                t.setCrdr(CreditOrDebit.valueOf(getCellStringValue(row.getCell(3))));
                t.setTransactionStatus(TransactionStatus.valueOf(getCellStringValue(row.getCell(4))));

                t.setApprovalStatus(ApprovalStatus.MAKER_PENDING);

                String txnTimeStr = getCellStringValue(row.getCell(5));
                t.setTxnTime(LocalDateTime.parse(txnTimeStr.replace(" ", "T")));

                transactions.add(t);
            }

        } catch (Exception e) {
            throw new RuntimeException("Error reading Excel file for source: " + source.getSourceName(), e);
        }

        return transactions;
    }

    private String getCellStringValue(Cell cell) {
        if (cell == null) return "";

        if (cell.getCellType() == CellType.STRING) {
            return cell.getStringCellValue().trim().toUpperCase();
        } else if (cell.getCellType() == CellType.NUMERIC) {
            return String.valueOf((long) cell.getNumericCellValue());
        }

        return cell.toString().trim().toUpperCase();
    }
}