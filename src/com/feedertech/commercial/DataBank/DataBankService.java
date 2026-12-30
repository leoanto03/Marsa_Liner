package com.feedertech.commercial.DataBank;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface DataBankService {
	List<DataBankBean> getTenderList() throws Exception;

	DataBankBean addTender(DataBankBean DataBankBean, String userId)  throws CustomException ;

	DataBankResultBean getTenderCalendar(String tenderCalendarId);

	DataBankBean updateTenderCalendar(DataBankBean DataBankBean, String userId) throws CustomException;

	boolean deleteTenderCalendar(String tenderCalendarId);
	
	public void insertFiles(String dbCode,String  filename,String  path) ;
	
	
	
}
