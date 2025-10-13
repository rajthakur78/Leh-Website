package com.Leh.Admin.util;

import com.Leh.Admin.model.Student;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfWriter;

import java.awt.Color;
import java.io.ByteArrayOutputStream;

public class CertificateGenerator {

    public static byte[] generate(Student student) {
        try {
            Document document = new Document(PageSize.A4);
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            PdfWriter.getInstance(document, out);
            document.open();

            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 26, Color.BLUE);
            Font bodyFont = FontFactory.getFont(FontFactory.HELVETICA, 16, Color.DARK_GRAY);
            Font labelFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16, Color.BLACK);

            Paragraph title = new Paragraph("Certificate of Completion", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(30);
            document.add(title);

            document.add(new Paragraph("Reference ID: " + student.getReferenceId(), labelFont));
            document.add(new Paragraph("Name: " + student.getUsername(), bodyFont));
            document.add(new Paragraph("Date of Birth: " + student.getDob(), bodyFont));
            document.add(new Paragraph("Course: " + student.getCourse(), bodyFont));
            document.add(new Paragraph("Duration: " + student.getDuration(), bodyFont));
            document.add(new Paragraph("Batch Time: " + student.getBatchTime(), bodyFont));
            document.add(new Paragraph(" "));
            document.add(new Paragraph("This certifies that the above student has successfully completed the course.", bodyFont));
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Authorized by Admin", labelFont));

            document.close();
            return out.toByteArray();

        } catch (Exception e) {
            System.err.println("Error generating certificate: " + e.getMessage());
            return new byte[0];
        }
    }
}
