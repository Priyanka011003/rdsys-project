package rdsavvy.controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import rdsavvy.entity.Account;
import rdsavvy.repository.AccountRepository;

@Controller
public class ExcelController {

    @Autowired
    private AccountRepository accountRepository;

    @GetMapping("/export/excel")
    public void exportExcel(HttpServletResponse response) throws IOException {

        response.setContentType(
                "application/octet-stream");

        response.setHeader(
                "Content-Disposition",
                "attachment; filename=accounts.xlsx");



        List<Account> accounts =
                accountRepository.findAll();



        Workbook workbook = new XSSFWorkbook();

        Sheet sheet =
                workbook.createSheet("RD Accounts");



        Row headerRow = sheet.createRow(0);

        headerRow.createCell(0)
                .setCellValue("Account Number");

        headerRow.createCell(1)
                .setCellValue("Customer Name");

        headerRow.createCell(2)
                .setCellValue("Monthly Deposit");

        headerRow.createCell(3)
                .setCellValue("Next Due Date");

        headerRow.createCell(4)
                .setCellValue("Payment Status");



        int rowCount = 1;

        for (Account account : accounts) {

            Row row =
                    sheet.createRow(rowCount++);

            row.createCell(0)
                    .setCellValue(account.getAccountNumber());

            row.createCell(1)
                    .setCellValue(account.getCustomerName());

            row.createCell(2)
                    .setCellValue(account.getMonthlyDeposit());

            row.createCell(3)
                    .setCellValue(
                            String.valueOf(
                                    account.getNextDueDate()));

            row.createCell(4)
                    .setCellValue(account.getPaymentStatus());
        }



        ServletOutputStream outputStream =
                response.getOutputStream();

        workbook.write(outputStream);

        workbook.close();

        outputStream.close();
    }
}