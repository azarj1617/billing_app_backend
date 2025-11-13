package com.webapp.java.controllers.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.webapp.java.controllers.DAOModel.QuoteMasterDao;
import com.webapp.java.controllers.DTOModels.QuoteDetails;
import com.webapp.java.controllers.DTOModels.QuoteMaster;

@Service
public class QuoteMasterService {
	@Autowired
	QuoteMasterDao QMDao;
	@Autowired 
	PrinterService printServ;
	public List<QuoteMaster> getQuotes(){
		return QMDao.getQuoteList();
	}
	public List<QuoteMaster> getQuotesBetweenDate(String startDate,String endDate){
		return QMDao.getQuoteListUsingDate(startDate,endDate);
	}
	
	public QuoteMaster getQuoteById(int quoteId){
		return QMDao.getQuoteById(quoteId);
	}
	
	@Transactional
    public void saveQuotation(QuoteMaster qm) {
		if(qm.getQuoteId() != null) {
			QMDao.updateQuote(qm.getQuoteId(), qm.getTotalAmount(),qm.getCustomerId());
			QMDao.deleteQuoteItems(qm);
			for (QuoteDetails d : qm.getDetails()) {
				if(d.getQuoteDetailId()!=null) {
					QMDao.updateQuoteDetail(d);
				}else {
					QMDao.insertQuoteDetail(d);
				}	            
	        }
			if(qm.isPrint()) {
				 try {
				        printServ.getDotBill(qm);
				 }catch (Exception e) {
				        	e.printStackTrace();
		        }
			}
			return;
		}
        // Save master
        int quoteId = QMDao.insertQuoteMaster(qm);
        
        for (QuoteDetails d : qm.getDetails()) {
        	
             d.setQuoteId(quoteId);

            QMDao.insertQuoteDetail(d);
        }
        if(qm.isPrint()) {
	        try {
	        
	        printServ.getDotBill(qm);
	        }catch (Exception e) {
	        	e.printStackTrace();
	        }
        }
   }
	public String getLatestQuoteNumber() {
		return QMDao.getLatestQuoteNo();
	}
}
