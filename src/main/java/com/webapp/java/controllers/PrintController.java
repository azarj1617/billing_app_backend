package com.webapp.java.controllers;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.webapp.java.controllers.DTOModels.DataSendVO;
import com.webapp.java.controllers.DTOModels.QuoteMaster;
import com.webapp.java.controllers.Services.PrinterService;

@RestController
@RequestMapping(value = "/print",
				produces = MediaType.APPLICATION_JSON_VALUE)
public class PrintController {
	@Autowired
	private PrinterService printerService ;
	
	@PostMapping("/dot-bill")
	public ResponseEntity<DataSendVO> printQuote(@RequestBody QuoteMaster qm) throws IOException {
		printerService.getDotBill(qm);
		DataSendVO data = new DataSendVO();
		data.setStatus("SUCCESS");
		data.setStatusCode(200);
		data.setMessage("Quote Printed successfully!");
		return ResponseEntity.ok(data);
	}
	
}
