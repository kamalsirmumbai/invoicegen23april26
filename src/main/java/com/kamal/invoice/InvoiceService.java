package com.kamal.invoice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.*;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;

import java.io.FileOutputStream;
import java.util.List;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

@Service
public class InvoiceService
{
	@Autowired
	JavaMailSender jms;

	public String send(String name, String email,
					   List<String> item,
					   List<Integer> qty,
					   List<Double> price)
	{
		try
		{
			String filename = "invoice_" + System.currentTimeMillis() + ".pdf";

			Document doc = new Document();
			PdfWriter.getInstance(doc, new FileOutputStream(filename));
			doc.open();

			doc.add(new Paragraph("Invoice Bill"));
			doc.add(new Paragraph("------------------------------"));
			doc.add(new Paragraph("Customer: " + name));
			doc.add(new Paragraph("Email: " + email));
			doc.add(new Paragraph(" "));

			double grandTotal = 0;

			for(int i=0; i<item.size(); i++)
			{
				double total = qty.get(i) * price.get(i);
				grandTotal += total;

				doc.add(new Paragraph(
					item.get(i) +
					" | Qty: " + qty.get(i) +
					" | Price: " + price.get(i) +
					" | Total: " + total
				));
			}

			doc.add(new Paragraph("------------------------------"));
			doc.add(new Paragraph("Grand Total: " + grandTotal));
			doc.add(new Paragraph("Thank You!"));

			doc.close();

			// EMAIL
			MimeMessage mm = jms.createMimeMessage();
			MimeMessageHelper mmh = new MimeMessageHelper(mm, true);

			mmh.setTo(email);
			mmh.setSubject("Your Invoice");
			mmh.setText("Hi " + name + ",\nPlease find your invoice attached.");

			mmh.addAttachment("invoice.pdf", new java.io.File(filename));

			jms.send(mm);

			return "Invoice sent successfully!";
		}
		catch(Exception e)
		{
			return "Issue: " + e.getMessage();
		}
	}
}