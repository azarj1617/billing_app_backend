package com.webapp.java.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.webapp.java.controllers.DTOModels.DataSendVO;
import com.webapp.java.controllers.Services.CustomerService;

@RestController
@RequestMapping(value = "/customers",produces = MediaType.APPLICATION_JSON_VALUE)
public class CustomerController {
	@Autowired  
    CustomerService customerService;
	
	@GetMapping("/get-all-customers")
	public List<Customer> getCustomersList(@RequestParam int status) {
	  return customerService.getCustomersList(status);
	}
	
	@GetMapping("/search-customer-data")
	public List<Customer> searchCustomerData(@RequestParam String searchTerm,int status) {
	  return customerService.getSearchedCustomer(searchTerm,status);
	}
	
	@PostMapping("save-customer")
	public DataSendVO<?> saveCustomerData(@RequestBody Customer customer) {
	  return customerService.insertCustomer(customer); 
	}
	
	@PostMapping("/import-customers")
	public ResponseEntity<DataSendVO> importItems(@RequestParam("file") MultipartFile file   ){
		DataSendVO data = new DataSendVO();
		try {
			customerService.importCustmerDataExcel(file);	
			data.setStatus("SUCCESS");
			data.setStatusCode(200);
			data.setMessage("Customers Data Imported successfully");
			return ResponseEntity.ok(data);
		}catch(Exception e) {
			e.printStackTrace();
			data.setStatus("FAILURE");
			data.setStatusCode(400);
			data.setMessage("Import failed!");
			return ResponseEntity.status(500).body(data);
		}
	}
	
}
