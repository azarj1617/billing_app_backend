package com.webapp.java.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.webapp.java.controllers.DTOModels.DataSendVO;
import com.webapp.java.controllers.DTOModels.ItemMaster;
import com.webapp.java.controllers.Services.ItemMasterService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(value = "/items",
				produces = MediaType.APPLICATION_JSON_VALUE)
public class ItemMasterController {
	@Autowired  
    ItemMasterService itemMasterService;
	
	@GetMapping(value = "/get-all-items",produces = MediaType.APPLICATION_JSON_VALUE)
	public List<ItemMaster> getData(@RequestParam(required = false) Long status) {
	  return itemMasterService.getAllItems(status);
	}
	
	@GetMapping(value = "/get-item-details",produces = MediaType.APPLICATION_JSON_VALUE)
	public ItemMaster getItemsDetails(@RequestParam Long itemId) {
	  return itemMasterService.getItemsDetailsById(itemId);
	}
	
	@PostMapping(value = "/insert-item",produces = MediaType.APPLICATION_JSON_VALUE)
	public DataSendVO<?> addItem(@RequestBody ItemMaster item) {
	  return itemMasterService.addItem(item);  
	 
	}
	
	@PostMapping(value = "/update-item",produces = MediaType.APPLICATION_JSON_VALUE)
	public DataSendVO<?> updateItem(@RequestBody ItemMaster item) {
	  return itemMasterService.updateItem(item);
	}
	
	@GetMapping(value = "/search-items",produces = MediaType.APPLICATION_JSON_VALUE)
	public  List<ItemMaster> getItemsDetails(@RequestParam String searchTerm,@RequestParam int status,@RequestParam String type) {
	  return itemMasterService.getSearchItems(status,searchTerm,type);
	}
	
	@PostMapping("/import-items")
	public ResponseEntity<DataSendVO> importItems(@RequestParam("file") MultipartFile file   ) {
		DataSendVO data = new DataSendVO();
		try {
			itemMasterService.importExcel(file);
			 
				data.setStatus("SUCCESS");
				data.setStatusCode(200);
				data.setMessage("Items Imported successfully!");
				
            return ResponseEntity.ok(data);
        } catch (Exception e) {
        		e.printStackTrace();
        	
	        	data.setStatus("FAILURE");
				data.setStatusCode(200);
				data.setMessage("Import failed: " + e.getMessage());
				
            return ResponseEntity.status(200).body(data);
        }
	}
}
