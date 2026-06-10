package rdsavvy.controller;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import rdsavvy.entity.Account;
import rdsavvy.service.AccountService;

@RestController
public class PdfController {

    @Autowired
    private AccountService accountService;

    @GetMapping("/download-receipt/{id}")
    public ResponseEntity<InputStreamResource>
    downloadReceipt(@PathVariable Long id) {

        Account account =
                accountService.getAccountById(id);

        Document document =
                new Document();

        ByteArrayOutputStream out =
                new ByteArrayOutputStream();

        try {

            PdfWriter.getInstance(
                    document,
                    out);

            document.open();

            Font titleFont =
                    FontFactory.getFont(
                            FontFactory.HELVETICA_BOLD,
                            24);

            Font normalFont =
                    FontFactory.getFont(
                            FontFactory.HELVETICA,
                            14);

            Paragraph title =
                    new Paragraph(
                            "RD PAYMENT RECEIPT",
                            titleFont);

            title.setAlignment(
                    Element.ALIGN_CENTER);

            document.add(title);

            document.add(
                    new Paragraph(" "));

            document.add(
                    new Paragraph(
                            "Account Number: "
                                    + account.getAccountNumber(),
                            normalFont));

            document.add(
                    new Paragraph(
                            "Customer Name: "
                                    + account.getCustomerName(),
                            normalFont));

            document.add(
                    new Paragraph(
                            "Mobile: "
                                    + account.getMobile(),
                            normalFont));

            document.add(
                    new Paragraph(
                            "Email: "
                                    + account.getEmail(),
                            normalFont));

            document.add(
                    new Paragraph(
                            "Monthly Deposit: ₹ "
                                    + account.getMonthlyDeposit(),
                            normalFont));

            document.add(
                    new Paragraph(
                            "Duration: "
                                    + account.getDurationMonths()
                                    + " Months",
                            normalFont));

            document.add(
                    new Paragraph(
                            "Maturity Amount: ₹ "
                                    + account.getMaturityAmount(),
                            normalFont));

            document.add(
                    new Paragraph(
                            "Status: "
                                    + account.getStatus(),
                            normalFont));

            document.add(
                    new Paragraph(" "));

            Paragraph footer =
                    new Paragraph(
                            "Thank you for banking with RD System.",
                            normalFont);

            footer.setAlignment(
                    Element.ALIGN_CENTER);

            document.add(footer);

            document.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        ByteArrayInputStream bis =
                new ByteArrayInputStream(
                        out.toByteArray());

        HttpHeaders headers =
                new HttpHeaders();

        headers.add(
                "Content-Disposition",
                "inline; filename=receipt.pdf");

        return ResponseEntity
                .ok()
                .headers(headers)
                .contentType(
                        MediaType.APPLICATION_PDF)
                .body(
                        new InputStreamResource(bis));
    }
}