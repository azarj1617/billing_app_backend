package com.webapp.java.controllers.Services;

import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.print.PageFormat;
import java.awt.print.Paper;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.io.IOException;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Collections;

import org.springframework.stereotype.Service;
import com.webapp.java.controllers.Customer;
import com.webapp.java.controllers.DTOModels.QuoteDetails;
import com.webapp.java.controllers.DTOModels.QuoteMaster;
@Service
public class PrinterService {
	   
	public String getDotBill(QuoteMaster quoteMaster) throws IOException {
		
		try {
//			List<QuoteDetails>qd = quoteMaster.getDetails();
//			List<Map<String, Object>> quoteList = new ArrayList<>();
//			List<Customer>cus = quoteMaster.getCustomer();
//			Object priceType = cus.get(0).getPriceType();
//			int i = 1;
//			 for (QuoteDetails quote : qd) {
//				 Map<String, Object> item = new HashMap<>();
//				 item.put("sno",  i++);
//				 item.put("itemName", quote.getItemDescription());
//				 item.put("quantity", (quote.getQuantity()).toString());
//				 System.out.print(priceType+"Price Type");
//				 if(priceType.equals(1)) {
//					 item.put("amount", quote.getQuantity() * quote.getWholeSalePrice());
//				 }else {
//					 item.put("amount", quote.getQuantity() * quote.getSellingPrice());
//				 }
//				 
//				 quoteList.add(item);
//			 	System.err.println(quote.getItemName());
//			 }
//			System.err.println("::::::::::::::  JSON FORMAT  ::::::::::::::");
//            ObjectMapper mapper = new ObjectMapper();
//            
//            String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(quoteList);
//            
//            System.err.println(json);
			//dynamic parameters required for report
//			Map<String, Object>billParams = new HashMap<String, Object>();
//			billParams.put("billType", "Quotation");
//			billParams.put("totalPrice", 1000.00);				
//			billParams.put("opBillData", new JRBeanCollectionDataSource(quoteList));
			
//			JasperPrint empReport =
//					JasperFillManager.fillReport
//				   (
//							JasperCompileManager.compileReport(
//							ResourceUtils.getFile("classpath:dot_bill_temp.jrxml")
//									.getAbsolutePath()) // path of the jasper report
//							, billParams // dynamic parameters
//							, new JREmptyDataSource()
//					);
			
			// Create a custom text exporter for dot matrix format
//	        JRTextExporter exporter = new JRTextExporter();
	        
	        // Set exporter parameters for dot matrix
//	        SimpleTextReportConfiguration configuration = new SimpleTextReportConfiguration();
//	        configuration.setCharWidth((float) 8);      // Monospaced font width
//	        configuration.setCharHeight((float) 12);    // Character height
//	        configuration.setPageWidthInChars(80);     // Standard dot matrix width
//	        configuration.setPageHeightInChars(66);    // Lines per page
	        
//	        configuration.set("\r\n"); // CRLF for dot matrix
	        
//	        exporter.setConfiguration(configuration);
	        
//	        // Create byte array output stream
//	        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
//	        exporter.setExporterOutput(new SimpleWriterExporterOutput(outputStream));
//	        exporter.setExporterInput(new SimpleExporterInput(empReport));
//	        
	        // Export to text
//	        exporter.exportReport();
//	        String outputFilePath="D:\\Angular\\text.txt";
//	        String content = outputStream.toString(StandardCharsets.ISO_8859_1.name());
////	        String dotMatrixContent = addDotMatrixControlCodes(content);
//	        Files.write(Paths.get(outputFilePath),
//	        		content.getBytes(StandardCharsets.ISO_8859_1),
//	        	    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
	        
//	        sendToDotMatrixPrinter(outputFilePath);
//	        PrinterJob job = PrinterJob.getPrinterJob();
//
//	        PageFormat pf = job.defaultPage();
//	        Paper paper = new Paper();
//	        double width = 288;   // 4 inches
//	        double height = 600;  // adjust if longer
//	        paper.setSize(width, height);
//	        paper.setImageableArea(0, 0, width, height); // full area usable
//	        pf.setPaper(paper);
//	        
//	        final int colSNo = 5;
//	        final int colItem = 40;
//	        final int colQty = 160;
//	        final int colAmount = 220;
//	        
//	        
//	        job.setPrintable((graphics, pageFormat, pageIndex) -> {
//	            if (pageIndex > 0) return Printable.NO_SUCH_PAGE;
//	            Graphics2D g2d = (Graphics2D) graphics;
//	            g2d.translate(pageFormat.getImageableX(), pageFormat.getImageableY());
//	            g2d.setFont(new Font("Roman", Font.BOLD, 14)); // Monospaced for alignment
//	            
//	            int y = 100;
//	            int lineHeight = 18;
//	            
//	            g2d.drawString("Quotation", colItem, y);
//	            y += lineHeight * 2;
//	            
//	            g2d.drawString("S.No", colSNo, y);
//	            g2d.drawString("Item Name", colItem, y);
//	            g2d.drawString("Qty", colQty, y);
//	            g2d.drawString("Amount", colAmount, y);
//	            
//	            y += lineHeight;
//	            
//	            for (Map<String, Object> item : quoteList) {
//	            	System.out.print(item);
//	            	g2d.setFont(new Font("Latha", Font.BOLD, 14));
//	                g2d.drawString(item.get("sno").toString(), colSNo, y);
//	                
//	                g2d.setFont(new Font("Latha", Font.BOLD, 12));
//	                g2d.drawString(item.get("itemName").toString(), colItem, y);
//	                
//	                g2d.setFont(new Font("Latha", Font.BOLD, 14));
//	                g2d.drawString(item.get("quantity").toString(), colQty, y);
//	                g2d.drawString(item.get("amount").toString(), colAmount, y);
//
//	                y += lineHeight;
//	                
//	            }
//	            y += lineHeight;
//	            g2d.drawString("Total " + "1000", 120, y);
//	            return Printable.PAGE_EXISTS;
//	        });
//	        job.print();
//	        
            quotePrint(quoteMaster);
	        
	        
//	        for (QuoteDetails q : qd) {
//	            q.setItemDescription(unicode2BaminiConvert(q.getItemDescription()));
//	        }
//	        printJava2D(qd);
			return "Bill Created Successfully...";
			
		} catch(Exception e) {
			e.printStackTrace();
//			return new ResponseEntity<byte[]>(HttpStatus.OK);
			return "falied";
		}
	}
//	private static String addDotMatrixControlCodes(String content) {
//        StringBuilder sb = new StringBuilder();
//        
//        // Dot matrix printer initialization
//        sb.append("\u001B@");    // Initialize printer
//        sb.append("\u001B2");    // Set line spacing
//        sb.append("\u000F");     // Condensed mode on
//        
//        // Add content
//        sb.append(content);
//        
//        // Paper advance and cut commands
//        sb.append("\r\n\r\n\r\n\r\n"); // Advance paper
//        sb.append("\u001Bm");          // Partial cut
//        
//        return sb.toString();
//    }
//	
	
private static void quotePrint(QuoteMaster quoteMaster) throws PrinterException {
	try {
	PrinterJob job = PrinterJob.getPrinterJob();

    PageFormat pf = job.defaultPage();
    Paper paper = new Paper();

    double width = 288;   // 4 inches (72 dpi * 4)
    double height = 600;  // temporary height
    paper.setSize(width, height);

    // Make entire paper printable (no margins, no centering)
    paper.setImageableArea(0, 0, width, height);
    pf.setPaper(paper);

    job.setPrintable((graphics, pageFormat, pageIndex) -> {
        if (pageIndex > 0) return Printable.NO_SUCH_PAGE;

        Graphics2D g2d = (Graphics2D) graphics;
        g2d.translate(pageFormat.getImageableX(), pageFormat.getImageableY());

        

        int y = 30;
        int lineHeight = 30;
        g2d.setFont(new Font("Latha", Font.PLAIN, 10));
        g2d.drawString("உ", 115, y);    
        
        y += lineHeight * 1.10;
        List<Customer>cus = quoteMaster.getCustomer();
        String firstName = Objects.toString(cus.get(0).getCustomerFirstName(), "");
        String lastName  = Objects.toString(cus.get(0).getCustomerLastName(), "");

        String customerName = firstName + " " + lastName;
        g2d.setFont(new Font("Roman", Font.BOLD, 11));
        g2d.drawString("Quotation", 90, y);
        
        y += lineHeight * 1.10;
        
        String dateTimeStr = quoteMaster.getQuoteDate().toString();
        LocalDateTime dateTime = LocalDateTime.parse(dateTimeStr);

        DateTimeFormatter outputFormat = DateTimeFormatter.ofPattern("dd-MM-yy");
        
        String formattedDate = dateTime.format(outputFormat);
        g2d.drawString("No.:"+quoteMaster.getDailyQuoteNo(), 0, y);
        g2d.drawString("Date:"+formattedDate, 120, y);
        
        y += lineHeight*1;
        
        g2d.setFont(new Font("Noto Sans Tamil", Font.BOLD, 10));
        g2d.drawString("Customer : ", 0, y);
        y += lineHeight*1;
        g2d.drawString(customerName, 0, y);
        y += lineHeight*0.45;
        
        g2d.setFont(new Font("Courier New", Font.PLAIN, 11));
//        g2d.drawString("----------------------------------------", 0, y);
        
        y += lineHeight;
        g2d.setFont(new Font("Roman", Font.BOLD, 11));
        g2d.drawString("S.No", 0, y);
        g2d.drawString("Item Name", 28, y);
        g2d.drawString("Qty", 135, y);
        g2d.drawString("Amount", 160, y);
        
        y += lineHeight * 0.60;
        g2d.setFont(new Font("Roman", Font.PLAIN, 11));
        g2d.drawString("--------------------------------------------------", 0, y);
        
        y += lineHeight;
        
        List<QuoteDetails>qd = quoteMaster.getDetails();
		List<Map<String, Object>> quoteList = new ArrayList<>();
		int i = 1;
		DecimalFormat dfQty = new DecimalFormat("#.##");
		DecimalFormat dfAmt = new DecimalFormat("0.00");
		
		Object priceType = cus.get(0).getPriceType();
		List<QuoteDetails> reversedQd = new ArrayList<>(qd);
		Collections.reverse(reversedQd);
		 for (QuoteDetails quote : reversedQd) {
			 Map<String, Object> item = new HashMap<>();
			 item.put("sno",  i++);
			 item.put("itemName", quote.getItemDescription());
			 item.put("quantity", (dfQty.format(quote.getQuantity())).toString());
			 if(priceType.equals(1)) {
				 item.put("amount", dfAmt.format(quote.getQuantity() * quote.getWholeSalePrice()));
			 }else {
				 item.put("amount", dfAmt.format(quote.getQuantity() * quote.getSellingPrice()));
			 }
			 
			 quoteList.add(item);
//		 	System.err.println(quote.getItemName());
		 }
		 Font itemFont   = new Font("Latha", Font.PLAIN, 11);
		 g2d.setFont(itemFont);
      	int colItem = 28;
      	int itemColumnWidth = 110; // width available for item name
      	for (Map<String, Object> item : quoteList) {
      	    g2d.setFont(new Font("Roman", Font.BOLD, 12));
      	    g2d.drawString(item.get("sno").toString(), 0, y);

      	    g2d.setFont(new Font("Noto Sans Tamil", Font.BOLD, 11));
      	    int textHeight = drawWrappedText(
      	        g2d,
      	        item.get("itemName").toString(),
      	        colItem,
      	        y,
      	        itemColumnWidth,
      	        lineHeight
      	    );
      	    
      	    // Qty & Amount aligned with first line of item name
//      	    g2d.setFont(new Font("Courier New", Font.BOLD, 12));
      	    Font romanBold = new Font("Roman", Font.BOLD, 12);
      	  	g2d.setFont(romanBold);
      	    g2d.drawString(item.get("quantity").toString(), 135, y);
      	  
      	    double amt = Double.parseDouble(item.get("amount").toString());
      	    String amountText = String.format("%.2f", amt);  // just 2 decimals
	
	      	FontMetrics fm = g2d.getFontMetrics(romanBold);
	      	int textWidth = fm.stringWidth(amountText);
	
	      	int colAmountRight = 200;  // right edge of amount column
	      	int x = colAmountRight - textWidth;
      	    g2d.drawString(amountText, x, y);

      	    // Advance y by wrapped height
      	    y += Math.max(textHeight, lineHeight);
      	}
      	g2d.drawString("--------------------------------------------------", 0, y+=lineHeight*0.20);
      	Font romanBold = new Font("Roman", Font.BOLD, 12);
  	  	g2d.setFont(romanBold);
   	  
  	    double netAmt = Double.parseDouble(dfAmt.format(quoteMaster.getTotalAmount()).toString());
  	    String totamountText = String.format("%.2f", netAmt);  // just 2 decimals

      	FontMetrics fm = g2d.getFontMetrics(romanBold);
      	int textWidth = fm.stringWidth(totamountText);

      	int colAmountRight = 185;  // right edge of amount column
      	int x = colAmountRight - textWidth;
  	    g2d.drawString("Total : " +totamountText, x, y+=lineHeight*0.5);
//      	g2d.drawString("Total : " + dfAmt.format(quoteMaster.getTotalAmount()), 152, y+=lineHeight*0.5);
      	g2d.drawString("--------------------------------------------------", 0, y+=lineHeight*0.60);
      	y += lineHeight * 5;
      	g2d.drawString(" ", 0, y);
        return Printable.PAGE_EXISTS;
    }, pf);

    job.print();
    }catch (Exception e) {
    	e.printStackTrace();
    }
}
	 
private static int drawWrappedText(Graphics2D g2d, String text, int x, int y, int maxWidth, int lineHeight) {
    FontMetrics fm = g2d.getFontMetrics();
    StringBuilder line = new StringBuilder();
    int curY = y;
    int lines = 0;

    for (String word : text.split(" ")) {
        String testLine = line.length() == 0 ? word : line + " " + word;
        int lineWidth = fm.stringWidth(testLine);

        if (lineWidth > maxWidth) {
            g2d.drawString(line.toString(), x, curY);
            curY += lineHeight;
            lines++;
            line = new StringBuilder(word);
        } else {
            line = new StringBuilder(testLine);
        }
    }

    if (line.length() > 0) {
        g2d.drawString(line.toString(), x, curY);
        lines++;
    }

    return lines * lineHeight; // total height used
}

//	private static void sendToDotMatrixPrinter(String filePath) throws Exception {
//	    // Preview output in console (UTF-8)
//		System.out.print(filePath);
//	    try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(filePath), StandardCharsets.UTF_8))) {
//	        String line;
//	        System.out.println("---- BILL PREVIEW ----");
//	        while ((line = br.readLine()) != null) {
//	            System.out.println(line);
//	        }
//	        System.out.println("----------------------");
//	    }
//
//	    // Define plain text flavor
//	    DocFlavor flavor = DocFlavor.INPUT_STREAM.AUTOSENSE;
//
//	    // Find TVS RP-45 printer
//	    PrintService targetService = null;
//	    PrintService[] services = PrintServiceLookup.lookupPrintServices(null, null);
//	    for (PrintService ps : services) {//	    	System.out.print(ps);
//	        if (ps.getName().contains("TVS RP45 SHOPPE (POS)")) { // match printer name
//	            targetService = ps;
//	            break;
//	        }
//	    }
//
//	    if (targetService == null) {
//	        System.out.println("No TVS RP-45 printer found!");
//	        return;
//	    }
//
//	    System.out.println("Printing to: " + targetService.getName());
//
//	    try (FileInputStream fis = new FileInputStream(filePath)) {
//	        DocPrintJob job = targetService.createPrintJob();
//	        Doc doc = new SimpleDoc(fis, flavor, null);
//	        job.print(doc, null);
//	    }
//
//	    System.out.println("Print job sent.");
//	}
	
	public static String unicode2BaminiConvert(String unicodeText) {
		 String unicodeStr = unicodeText;
		 unicodeStr = unicodeStr.replace("ஸ்ரீ", "=");
 		unicodeStr = unicodeStr.replace(",", ">");
 		unicodeStr = unicodeStr.replace("ஜௌ", "n[s");
 		unicodeStr = unicodeStr.replace("ஜோ", "N[h");
 		unicodeStr = unicodeStr.replace("ஜொ", "n[h");
 		unicodeStr = unicodeStr.replace("ஜா", "[h");
 		unicodeStr = unicodeStr.replace("ஜி", "[p");
 		unicodeStr = unicodeStr.replace("ஜீ", "[P");
 		unicodeStr = unicodeStr.replace("ஜு", "[{");
 		unicodeStr = unicodeStr.replace("ஜூ", "[_");
 		unicodeStr = unicodeStr.replace("ஜெ", "n[");
 		unicodeStr = unicodeStr.replace("ஜே", "N[");
 		unicodeStr = unicodeStr.replace("ஜை", "i[");
 		unicodeStr = unicodeStr.replace("ஜ்", "[;");
 		unicodeStr = unicodeStr.replace("ஜ", "[");
 		unicodeStr = unicodeStr.replace("கௌ", "nfs");
 		unicodeStr = unicodeStr.replace("கோ", "Nfh");
 		unicodeStr = unicodeStr.replace("கொ", "nfh");
 		unicodeStr = unicodeStr.replace("கா", "fh");
 		unicodeStr = unicodeStr.replace("கி", "fp");
 		unicodeStr = unicodeStr.replace("கீ", "fP");
 		unicodeStr = unicodeStr.replace("கு", "F");
 		unicodeStr = unicodeStr.replace("கூ", "$");
 		unicodeStr = unicodeStr.replace("கெ", "nf");
 		unicodeStr = unicodeStr.replace("கே", "Nf");
 		unicodeStr = unicodeStr.replace("கை", "if");
 		unicodeStr = unicodeStr.replace("க்", "f;");
 		unicodeStr = unicodeStr.replace("க", "f");
 		unicodeStr = unicodeStr.replace("ஙௌ", "nqs");
 		unicodeStr = unicodeStr.replace("ஙோ", "Nqh");
 		unicodeStr = unicodeStr.replace("ஙொ", "nqh");
 		unicodeStr = unicodeStr.replace("ஙா", "qh");
 		unicodeStr = unicodeStr.replace("ஙி", "qp");
 		unicodeStr = unicodeStr.replace("ஙீ", "qP");
 		unicodeStr = unicodeStr.replace("ஙு", "*");
 		unicodeStr = unicodeStr.replace("ஙூ", "*");
 		unicodeStr = unicodeStr.replace("ஙெ", "nq");
 		unicodeStr = unicodeStr.replace("ஙே", "Nq");
 		unicodeStr = unicodeStr.replace("ஙை", "iq");
 		unicodeStr = unicodeStr.replace("ங்", "q;");
 		unicodeStr = unicodeStr.replace("ங", "q");
 		unicodeStr = unicodeStr.replace("சௌ", "nrs");
 		unicodeStr = unicodeStr.replace("சோ", "Nrh");
 		unicodeStr = unicodeStr.replace("சொ", "nrh");
 		unicodeStr = unicodeStr.replace("சா", "rh");
 		unicodeStr = unicodeStr.replace("சி", "rp");
 		unicodeStr = unicodeStr.replace("சீ", "rP");
 		unicodeStr = unicodeStr.replace("சு", "R");
 		unicodeStr = unicodeStr.replace("சூ", "R+");
 		unicodeStr = unicodeStr.replace("செ", "nr");
 		unicodeStr = unicodeStr.replace("சே", "Nr");
 		unicodeStr = unicodeStr.replace("சை", "ir");
 		unicodeStr = unicodeStr.replace("ச்", "r;");
 		unicodeStr = unicodeStr.replace("ச", "r");
 		unicodeStr = unicodeStr.replace("ஞௌ", "nQs");
 		unicodeStr = unicodeStr.replace("ஞோ", "NQh");
 		unicodeStr = unicodeStr.replace("ஞொ", "nQh");
 		unicodeStr = unicodeStr.replace("ஞா", "Qh");
 		unicodeStr = unicodeStr.replace("ஞி", "Qp");
 		unicodeStr = unicodeStr.replace("ஞீ", "QP");
 		unicodeStr = unicodeStr.replace("ஞு", "*");
 		unicodeStr = unicodeStr.replace("ஞூ", "*");
 		unicodeStr = unicodeStr.replace("ஞெ", "nQ");
 		unicodeStr = unicodeStr.replace("ஞே", "NQ");
 		unicodeStr = unicodeStr.replace("ஞை", "iQ");
 		unicodeStr = unicodeStr.replace("ஞ்", "Q;");
 		unicodeStr = unicodeStr.replace("ஞ", "Q");
 		unicodeStr = unicodeStr.replace("டௌ", "nls");
 		unicodeStr = unicodeStr.replace("டோ", "Nlh");
 		unicodeStr = unicodeStr.replace("டொ", "nlh");
 		unicodeStr = unicodeStr.replace("டா", "lh");
 		unicodeStr = unicodeStr.replace("டி", "b");
 		unicodeStr = unicodeStr.replace("டீ", "B");
 		unicodeStr = unicodeStr.replace("டு", "L");
 		unicodeStr = unicodeStr.replace("டூ", "^");
 		unicodeStr = unicodeStr.replace("டெ", "nl");
 		unicodeStr = unicodeStr.replace("டே", "Nl");
 		unicodeStr = unicodeStr.replace("டை", "il");
 		unicodeStr = unicodeStr.replace("ட்", "l;");
 		unicodeStr = unicodeStr.replace("ட", "l");
 		unicodeStr = unicodeStr.replace("ணௌ", "nzs");
 		unicodeStr = unicodeStr.replace("ணோ", "Nzh");
 		unicodeStr = unicodeStr.replace("ணொ", "nzh");
 		unicodeStr = unicodeStr.replace("ணா", "zh");
 		unicodeStr = unicodeStr.replace("ணி", "zp");
 		unicodeStr = unicodeStr.replace("ணீ", "zP");
 		unicodeStr = unicodeStr.replace("ணு", "Z");
 		unicodeStr = unicodeStr.replace("ணூ", "Z}");
 		unicodeStr = unicodeStr.replace("ணெ", "nz");
 		unicodeStr = unicodeStr.replace("ணே", "Nz");
 		unicodeStr = unicodeStr.replace("ணை", "iz");
 		unicodeStr = unicodeStr.replace("ண்", "z;");
 		unicodeStr = unicodeStr.replace("ண", "z");
 		unicodeStr = unicodeStr.replace("தௌ", "njs");
 		unicodeStr = unicodeStr.replace("தோ", "Njh");
 		unicodeStr = unicodeStr.replace("தொ", "njh");
 		unicodeStr = unicodeStr.replace("தா", "jh");
 		unicodeStr = unicodeStr.replace("தி", "jp");
 		unicodeStr = unicodeStr.replace("தீ", "jP");
 		unicodeStr = unicodeStr.replace("து", "J");
 		unicodeStr = unicodeStr.replace("தூ", "J}");
 		unicodeStr = unicodeStr.replace("தெ", "nj");
 		unicodeStr = unicodeStr.replace("தே", "Nj");
 		unicodeStr = unicodeStr.replace("தை", "ij");
 		unicodeStr = unicodeStr.replace("த்", "j;");
 		unicodeStr = unicodeStr.replace("த", "j");
 		unicodeStr = unicodeStr.replace("நௌ", "nes");
 		unicodeStr = unicodeStr.replace("நோ", "Neh");
 		unicodeStr = unicodeStr.replace("நொ", "neh");
 		unicodeStr = unicodeStr.replace("நா", "eh");
 		unicodeStr = unicodeStr.replace("நி", "ep");
 		unicodeStr = unicodeStr.replace("நீ", "eP");
 		unicodeStr = unicodeStr.replace("நு", "E");
 		unicodeStr = unicodeStr.replace("நூ", "E}");
 		unicodeStr = unicodeStr.replace("நெ", "ne");
 		unicodeStr = unicodeStr.replace("நே", "Ne");
 		unicodeStr = unicodeStr.replace("நை", "ie");
 		unicodeStr = unicodeStr.replace("ந்", "e;");
 		unicodeStr = unicodeStr.replace("ந", "e");
 		unicodeStr = unicodeStr.replace("னௌ", "nds");
 		unicodeStr = unicodeStr.replace("னோ", "Ndh");
 		unicodeStr = unicodeStr.replace("னொ", "ndh");
 		unicodeStr = unicodeStr.replace("னா", "dh");
 		unicodeStr = unicodeStr.replace("னி", "dp");
 		unicodeStr = unicodeStr.replace("னீ", "dP");
 		unicodeStr = unicodeStr.replace("னு", "D");
 		unicodeStr = unicodeStr.replace("னூ", "D}");
 		unicodeStr = unicodeStr.replace("னெ", "nd");
 		unicodeStr = unicodeStr.replace("னே", "Nd");
 		unicodeStr = unicodeStr.replace("னை", "id");
 		unicodeStr = unicodeStr.replace("ன்", "d;");
 		unicodeStr = unicodeStr.replace("ன", "d");
 		unicodeStr = unicodeStr.replace("பௌ", "ngs");
 		unicodeStr = unicodeStr.replace("போ", "Ngh");
 		unicodeStr = unicodeStr.replace("பொ", "ngh");
 		unicodeStr = unicodeStr.replace("பா", "gh");
 		unicodeStr = unicodeStr.replace("பி", "gp");
 		unicodeStr = unicodeStr.replace("பீ", "gP");
 		unicodeStr = unicodeStr.replace("பு", "G");
 		unicodeStr = unicodeStr.replace("பூ", "G+");
 		unicodeStr = unicodeStr.replace("பெ", "ng");
 		unicodeStr = unicodeStr.replace("பே", "Ng");
 		unicodeStr = unicodeStr.replace("பை", "ig");
 		unicodeStr = unicodeStr.replace("ப்", "g;");
 		unicodeStr = unicodeStr.replace("ப", "g");
 		unicodeStr = unicodeStr.replace("மௌ", "nks");
 		unicodeStr = unicodeStr.replace("மோ", "Nkh");
 		unicodeStr = unicodeStr.replace("மொ", "nkh");
 		unicodeStr = unicodeStr.replace("மா", "kh");
 		unicodeStr = unicodeStr.replace("மி", "kp");
 		unicodeStr = unicodeStr.replace("மீ", "kP");
 		unicodeStr = unicodeStr.replace("மு", "K");
 		unicodeStr = unicodeStr.replace("மூ", "%");
 		unicodeStr = unicodeStr.replace("மெ", "nk");
 		unicodeStr = unicodeStr.replace("மே", "Nk");
 		unicodeStr = unicodeStr.replace("மை", "ik");
 		unicodeStr = unicodeStr.replace("ம்", "k;");
 		unicodeStr = unicodeStr.replace("ம", "k");
 		unicodeStr = unicodeStr.replace("யௌ", "nas");
 		unicodeStr = unicodeStr.replace("யோ", "Nah");
 		unicodeStr = unicodeStr.replace("யொ", "nah");
 		unicodeStr = unicodeStr.replace("யா", "ah");
 		unicodeStr = unicodeStr.replace("யி", "ap");
 		unicodeStr = unicodeStr.replace("யீ", "aP");
 		unicodeStr = unicodeStr.replace("யு", "A");
 		unicodeStr = unicodeStr.replace("யூ", "A+");
 		unicodeStr = unicodeStr.replace("யெ", "na");
 		unicodeStr = unicodeStr.replace("யே", "Na");
 		unicodeStr = unicodeStr.replace("யை", "ia");
 		unicodeStr = unicodeStr.replace("ய்", "a;");
 		unicodeStr = unicodeStr.replace("ய", "a");
 		unicodeStr = unicodeStr.replace("ரௌ", "nus");
 		unicodeStr = unicodeStr.replace("ரோ", "Nuh");
 		unicodeStr = unicodeStr.replace("ரொ", "nuh");
 		unicodeStr = unicodeStr.replace("ரா", "uh");
 		unicodeStr = unicodeStr.replace("ரி", "up");
 		unicodeStr = unicodeStr.replace("ரீ", "uP");
 		unicodeStr = unicodeStr.replace("ரு", "U");
 		unicodeStr = unicodeStr.replace("ரூ", "\\&");
 		unicodeStr = unicodeStr.replace("ரெ", "nu");
 		unicodeStr = unicodeStr.replace("ரே", "Nu");
 		unicodeStr = unicodeStr.replace("ரை", "iu");
 		unicodeStr = unicodeStr.replace("ர்", "u;");
 		unicodeStr = unicodeStr.replace("ர", "u");
 		unicodeStr = unicodeStr.replace("லௌ", "nys");
 		unicodeStr = unicodeStr.replace("லோ", "Nyh");
 		unicodeStr = unicodeStr.replace("லொ", "nyh");
 		unicodeStr = unicodeStr.replace("லா", "yh");
 		unicodeStr = unicodeStr.replace("லி", "yp");
 		unicodeStr = unicodeStr.replace("லீ", "yP");
 		unicodeStr = unicodeStr.replace("லு", "Y");
 		unicodeStr = unicodeStr.replace("லூ", "Y}");
 		unicodeStr = unicodeStr.replace("லெ", "ny");
 		unicodeStr = unicodeStr.replace("லே", "Ny");
 		unicodeStr = unicodeStr.replace("லை", "iy");
 		unicodeStr = unicodeStr.replace("ல்", "y;");
 		unicodeStr = unicodeStr.replace("ல", "y");
 		unicodeStr = unicodeStr.replace("ளௌ", "nss");
 		unicodeStr = unicodeStr.replace("ளோ", "Nsh");
 		unicodeStr = unicodeStr.replace("ளொ", "nsh");
 		unicodeStr = unicodeStr.replace("ளா", "sh");
 		unicodeStr = unicodeStr.replace("ளி", "sp");
 		unicodeStr = unicodeStr.replace("ளீ", "sP");
 		unicodeStr = unicodeStr.replace("ளு", "S");
 		unicodeStr = unicodeStr.replace("ளூ", "Sh");
 		unicodeStr = unicodeStr.replace("ளெ", "ns");
 		unicodeStr = unicodeStr.replace("ளே", "Ns");
 		unicodeStr = unicodeStr.replace("ளை", "is");
 		unicodeStr = unicodeStr.replace("ள்", "s;");
 		unicodeStr = unicodeStr.replace("ள", "s");
 		unicodeStr = unicodeStr.replace("வௌ", "nts");
 		unicodeStr = unicodeStr.replace("வோ", "Nth");
 		unicodeStr = unicodeStr.replace("வொ", "nth");
 		unicodeStr = unicodeStr.replace("வா", "th");
 		unicodeStr = unicodeStr.replace("வி", "tp");
 		unicodeStr = unicodeStr.replace("வீ", "tP");
 		unicodeStr = unicodeStr.replace("வு", "T");
 		unicodeStr = unicodeStr.replace("வூ", "T+");
 		unicodeStr = unicodeStr.replace("வெ", "nt");
 		unicodeStr = unicodeStr.replace("வே", "Nt");
 		unicodeStr = unicodeStr.replace("வை", "it");
 		unicodeStr = unicodeStr.replace("வ்", "t;");
 		unicodeStr = unicodeStr.replace("வ", "t");
 		unicodeStr = unicodeStr.replace("ழௌ", "nos");
 		unicodeStr = unicodeStr.replace("ழோ", "Noh");
 		unicodeStr = unicodeStr.replace("ழொ", "noh");
 		unicodeStr = unicodeStr.replace("ழா", "oh");
 		unicodeStr = unicodeStr.replace("ழி", "op");
 		unicodeStr = unicodeStr.replace("ழீ", "oP");
 		unicodeStr = unicodeStr.replace("ழு", "O");
 		unicodeStr = unicodeStr.replace("ழூ", "*");
 		unicodeStr = unicodeStr.replace("ழெ", "no");
 		unicodeStr = unicodeStr.replace("ழே", "No");
 		unicodeStr = unicodeStr.replace("ழை", "io");
 		unicodeStr = unicodeStr.replace("ழ்", "o;");
 		unicodeStr = unicodeStr.replace("ழ", "o");
 		unicodeStr = unicodeStr.replace("றௌ", "nws");
 		unicodeStr = unicodeStr.replace("றோ", "Nwh");
 		unicodeStr = unicodeStr.replace("றொ", "nwh");
 		unicodeStr = unicodeStr.replace("றா", "wh");
 		unicodeStr = unicodeStr.replace("றி", "wp");
 		unicodeStr = unicodeStr.replace("றீ", "wP");
 		unicodeStr = unicodeStr.replace("று", "W");
 		unicodeStr = unicodeStr.replace("றூ", "W}");
 		unicodeStr = unicodeStr.replace("றெ", "nw");
 		unicodeStr = unicodeStr.replace("றே", "Nw");
 		unicodeStr = unicodeStr.replace("றை", "iw");
 		unicodeStr = unicodeStr.replace("ற்", "w;");
 		unicodeStr = unicodeStr.replace("ற", "w");
 		unicodeStr = unicodeStr.replace("ஹௌ", "n`s");
 		unicodeStr = unicodeStr.replace("ஹோ", "N`h");
 		unicodeStr = unicodeStr.replace("ஹொ", "n`h");
 		unicodeStr = unicodeStr.replace("ஹா", "`h");
 		unicodeStr = unicodeStr.replace("ஹி", "`p");
 		unicodeStr = unicodeStr.replace("ஹீ", "`P");
 		unicodeStr = unicodeStr.replace("ஹு", "{`");
 		unicodeStr = unicodeStr.replace("ஹூ", "`_");
 		unicodeStr = unicodeStr.replace("ஹெ", "n`");
 		unicodeStr = unicodeStr.replace("ஹே", "N`");
 		unicodeStr = unicodeStr.replace("ஹை", "i`");
 		unicodeStr = unicodeStr.replace("ஹ்", "`;");
 		unicodeStr = unicodeStr.replace("ஹ", "`");
 		unicodeStr = unicodeStr.replace("ஷௌ", "n\\s");
 		unicodeStr = unicodeStr.replace("ஷோ", "N\\h");
 		unicodeStr = unicodeStr.replace("ஷொ", "n\\h");
 		unicodeStr = unicodeStr.replace("ஷா", "\\h");
 		unicodeStr = unicodeStr.replace("ஷி", "\\p");
 		unicodeStr = unicodeStr.replace("ஷீ", "\\P");
 		unicodeStr = unicodeStr.replace("ஷு", "\\{");
 		unicodeStr = unicodeStr.replace("ஷூ", "\\\\_");
 		unicodeStr = unicodeStr.replace("ஷெ", "n\\");
 		unicodeStr = unicodeStr.replace("ஷே", "N\\");
 		unicodeStr = unicodeStr.replace("ஷை", "i\\");
 		unicodeStr = unicodeStr.replace("ஷ்", "\\;");
 		unicodeStr = unicodeStr.replace("ஷ", "\\");
 		unicodeStr = unicodeStr.replace("ஸௌ", "n]s");
 		unicodeStr = unicodeStr.replace("ஸோ", "N]h");
 		unicodeStr = unicodeStr.replace("ஸொ", "n]h");
 		unicodeStr = unicodeStr.replace("ஸா", "]h");
 		unicodeStr = unicodeStr.replace("ஸி", "]p");
 		unicodeStr = unicodeStr.replace("ஸீ", "]P");
 		unicodeStr = unicodeStr.replace("ஸு", "]{");
 		unicodeStr = unicodeStr.replace("ஸூ", "]_");
 		unicodeStr = unicodeStr.replace("ஸெ", "n]");
 		unicodeStr = unicodeStr.replace("ஸே", "N]");
 		unicodeStr = unicodeStr.replace("ஸை", "i]");
 		unicodeStr = unicodeStr.replace("ஸ்", "];");
 		unicodeStr = unicodeStr.replace("ஸ", "]");
 		unicodeStr = unicodeStr.replace("அ", "m");
 		unicodeStr = unicodeStr.replace("ஆ", "M");
 		unicodeStr = unicodeStr.replace("இ", ",");
 		unicodeStr = unicodeStr.replace("ஈ", "<");
 		unicodeStr = unicodeStr.replace("உ", "c");
 		unicodeStr = unicodeStr.replace("ஊ", "C");
 		unicodeStr = unicodeStr.replace("எ", "v");
 		unicodeStr = unicodeStr.replace("ஏ", "V");
 		unicodeStr = unicodeStr.replace("ஐ", "I");
 		unicodeStr = unicodeStr.replace("ஒ", "x");
 		unicodeStr = unicodeStr.replace("ஓ", "X");
 		unicodeStr = unicodeStr.replace("ஔ", "xs");
 		unicodeStr = unicodeStr.replace("ஃ", "\"");
 		
 		return unicodeStr;
	}
	
}
