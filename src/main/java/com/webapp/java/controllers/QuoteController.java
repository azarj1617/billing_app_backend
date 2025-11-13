package com.webapp.java.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.webapp.java.controllers.DTOModels.DataSendVO;
import com.webapp.java.controllers.DTOModels.DateDTO;
import com.webapp.java.controllers.DTOModels.QuoteMaster;
import com.webapp.java.controllers.Services.QuoteMasterService;

@RestController
@RequestMapping(value = "/quotes",produces = MediaType.APPLICATION_JSON_VALUE)
public class QuoteController {
	
	@Autowired  
    QuoteMasterService quoteMasterService;
	
	@GetMapping("/get-quotes")
	public List<QuoteMaster> getAllQuotes() {
	  return quoteMasterService.getQuotes();
	}
	
	@PostMapping("/getQuotesByDate")
	public List<QuoteMaster> getQuotesByDate(@RequestBody DateDTO date) {
	  return quoteMasterService.getQuotesBetweenDate(date.getStartDate(),date.getEndDate());
	}
	
	@GetMapping("/getQuoteById")
	public QuoteMaster getQuoteById(@RequestParam int quoteId) {
	  return quoteMasterService.getQuoteById(quoteId);
	}
	
	@PostMapping(value = "/saveQuote")
	public DataSendVO createQuote(@RequestBody QuoteMaster quoteMaster) {
	    quoteMasterService.saveQuotation(quoteMaster);
	    String message = (quoteMaster.getQuoteId() != null) 
	            ? "Quotation updated successfully!" 
	            : "Quotation saved successfully!";
	    
	    DataSendVO data = new DataSendVO();
	    data.setStatusCode(200);
	    data.setStatus("SUCCESS");        
	    data.setMessage(message);
	    return data;
	}
	@GetMapping("/get-quote-number")
	public Map<String, String> getLatestQuoteNumber() {
		String latestQuoteNo = quoteMasterService.getLatestQuoteNumber();
		Map<String, String> response = new HashMap<>();
		response.put("quoteNo", latestQuoteNo);
		return response;
	}
	
}
