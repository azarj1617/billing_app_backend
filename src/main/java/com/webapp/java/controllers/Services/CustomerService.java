package com.webapp.java.controllers.Services;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.webapp.java.controllers.Customer;
import com.webapp.java.controllers.DAOModel.CustomerDao;
import com.webapp.java.controllers.DTOModels.DataSendVO;
@Service
public class CustomerService {
	@Autowired
	CustomerDao customerDao;

	public List<Customer> getCustomersList(int status) {
		return customerDao.getCustomerList(status);
	}
	
	public List<Customer> getSearchedCustomer(String searchTerm,int status) {
		return customerDao.searchCustomer(searchTerm,status);		
	}
	
	public DataSendVO<?> insertCustomer(Customer customer) {
		@SuppressWarnings("rawtypes")
		DataSendVO data = new DataSendVO();
		try {
			customerDao.saveCustomer(customer);
			String msg = (customer.getCustomerId()!=null)?"Cusotmer Data Updated Successfully":"Cusotmer Data Insetred Successfully";
			data.setMessage(msg);
			data.setStatus("SUCCESS");
			data.setStatusCode(200);
			return data;
			
		}catch(Exception e) {
			e.printStackTrace();
			data.setMessage("Cusotmer Data Not Insetred!");
			data.setStatus("FAILURE");
			data.setStatusCode(400);
			return data;
		}
		
	}
	
	@Transactional
	public void importCustmerDataExcel(MultipartFile file) {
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
		            String firstname = row.getCell(colIndex.get("firstname")).getStringCellValue();
		            String lastname = (row.getCell(colIndex.get("lastname"))!=null)?row.getCell(colIndex.get("lastname")).getStringCellValue():null;
		            String address = (row.getCell(colIndex.get("address"))!=null)?row.getCell(colIndex.get("address")).getStringCellValue():null;
		            String city = (row.getCell(colIndex.get("city"))!=null)?row.getCell(colIndex.get("city")).getStringCellValue():null;
		            String mobile =(row.getCell(colIndex.get("mobile"))!=null)?row.getCell(colIndex.get("mobile")).getStringCellValue():null;
		            String state = (row.getCell(colIndex.get("state"))!=null)?row.getCell(colIndex.get("state")).getStringCellValue():null;
		            int price_type = (int) row.getCell(colIndex.get("price_type")).getNumericCellValue();
		            int status = (int) row.getCell(colIndex.get("status")).getNumericCellValue();
		            String cus_old_no = row.getCell(colIndex.get("cus_old_no")).getStringCellValue();
		            
		            // Save Customer
		            Customer customer = new Customer();
		            customer.setCustomerFirstName(firstname);
		            customer.setCustomerLastName(lastname);
		            customer.setAddress(address);
		            customer.setCity(city);
		            customer.setMobile(mobile);
		            customer.setState(state);
		            customer.setPriceType(price_type);
			        customer.setStatus(status);
			        customer.setCusOldNo(cus_old_no);
			        customerDao.saveCustomer(customer);
		        }
		       }catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	}
	
}
