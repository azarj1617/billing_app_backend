package com.webapp.java.controllers.Services;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Cell;
import com.webapp.java.controllers.DAOModel.ItemMasterDao;
import com.webapp.java.controllers.DTOModels.DataSendVO;
import com.webapp.java.controllers.DTOModels.ItemMaster;
import com.webapp.java.controllers.DTOModels.PriceDetails;

@Service

public class ItemMasterService {
	@Autowired
	ItemMasterDao itemDao;

	public List<ItemMaster> getAllItems(Long status) {
		return itemDao.getItemsList(status);
	}
	
	public ItemMaster getItemsDetailsById(Long itemId) {
		return itemDao.getItemsDetailsById(itemId);
	}
	
	@Transactional
	public DataSendVO addItem(ItemMaster items) {
		 DataSendVO data = new DataSendVO();
		try {
			int itemId = itemDao.addItem(items);
	        
	        for (PriceDetails pd : items.getPriceDetails()) {
	        	
	            pd.setItemId(itemId);
	            pd.setMrp(pd.getMrp());
	            pd.setSellingPrice(pd.getSellingPrice());
	            pd.setSaveValue(pd.getSaveValue());
	            pd.setWholeSalePrice(pd.getWholeSalePrice());

	            itemDao.addPriceDetails(pd);
	            
	      	  data.setStatus("SUCCESS");
	      	  data.setStatusCode(200);
	      	  data.setMessage("Item Inserted Successfully");
	        }
		}catch(RuntimeException e) {
			data.setStatusCode(500);
			data.setStatus("FAILURE");
			data.setMessage("Failed!");
			data.setData(e);
			throw e;     
		}
		return data;		
	}
	@Transactional
	public DataSendVO<Exception> updateItem(ItemMaster items) {
		DataSendVO<Exception> data = new DataSendVO<Exception>();
		try {
			itemDao.updateItem(items);
			
			for (PriceDetails pd : items.getPriceDetails()) {

				if (Objects.nonNull(pd) && Objects.nonNull(pd.getPriceId())) {
				    itemDao.updatePriceDetails(pd);
				} else if (Objects.nonNull(pd)) {
				    itemDao.addPriceDetails(pd);
				}				
			}
			
			for (Integer priceId : items.getDeletedPriceIds()) {
				itemDao.deletePriceDetails(priceId);
		    }	
			data.setStatusCode(200);
			data.setStatus("SUCCESS");
			data.setMessage("Item Details Updated Successfully");
			return data;
		}catch (RuntimeException e) {
			data.setStatusCode(500);
			data.setStatus("FAILURE");
			data.setMessage("Failed!");
			data.setData(e);
			throw e;
		}
		
	}
	
	public List<ItemMaster> getSearchItems(int status,String searchItem,String type){ 
		return itemDao.getSearchItemsList(status,searchItem,type);
	}
	
	@Transactional
	public void importExcel(MultipartFile file) {
	    try (InputStream is = file.getInputStream();
	         Workbook workbook = WorkbookFactory.create(is)) {

	        Sheet sheet = workbook.getSheetAt(0);

	        // Map column names → column index
	        Row headerRow = sheet.getRow(0);
	        Map<String, Integer> colIndex = new HashMap<>();
	        for (Cell cell : headerRow) {
	            colIndex.put(cell.getStringCellValue().trim().toLowerCase(), cell.getColumnIndex());
	        }
	        
	        int nonEmptyRows = 0;
	        for (int i = sheet.getFirstRowNum(); i <= sheet.getLastRowNum(); i++) {
	            Row row = sheet.getRow(i);
	            if (row != null && row.getPhysicalNumberOfCells() > 0) {
	                nonEmptyRows++;
	            }
	        }
	        
	        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
	            Row row = sheet.getRow(i);
	            if (row == null) continue;

	            // Read values by column name
	            String itemName = row.getCell(colIndex.get("item_name")).getStringCellValue();
	            String uom = row.getCell(colIndex.get("uom")).getStringCellValue();
	            String description = row.getCell(colIndex.get("item_description")).getStringCellValue();
	            String eac = row.getCell(colIndex.get("ea_code")).getStringCellValue();
	            int status = (int) row.getCell(colIndex.get("status")).getNumericCellValue();
	            String category = row.getCell(colIndex.get("category")).getStringCellValue();
	            String itemCodeOld = row.getCell(colIndex.get("item_code_old")).getStringCellValue();
	          
	            double mrp = row.getCell(colIndex.get("mrp")).getNumericCellValue();
	            double sellingPrice = row.getCell(colIndex.get("selling_price")).getNumericCellValue();
	            double costPrice = row.getCell(colIndex.get("cost_price")).getNumericCellValue();
	            double wholeSalePrice = row.getCell(colIndex.get("whole_sale_price")).getNumericCellValue();

	            // Save item
	            ItemMaster item = new ItemMaster();
	            item.setItemName(itemName);
	            item.setUom(uom);
	            item.setItemDescription(description);
	            item.setEaCode(eac);
	            item.setStatus(status);
	            item.setCategory(category);
	            item.setItemCodeOld(itemCodeOld);
		        String getItemName = itemDao.getItemsDetailsByEAC(eac);   
		        Long itemId;
		        if (getItemName == null) {
		            // Item does not exist, insert it
		            itemId = itemDao.saveItem(item);
		            PriceDetails pd = new PriceDetails();
		            pd.setMrp(mrp);
		            pd.setSellingPrice(sellingPrice);
		            pd.setWholeSalePrice(wholeSalePrice);
		            pd.setCostPrice(costPrice);
		            itemDao.savePrice(pd, itemId);
		        } else {
		            // Item exists, get its ID
		            itemId = itemDao.getItemIdByEAC(eac); // You need this method
	            	 // Save price
		            PriceDetails pd = new PriceDetails();
		            pd.setMrp(mrp);
		            pd.setSellingPrice(sellingPrice);
		            pd.setWholeSalePrice(wholeSalePrice);
		            pd.setCostPrice(costPrice);
		            
		            itemDao.savePrice(pd, itemId);
	            }
		      }
	    } catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}		
}
