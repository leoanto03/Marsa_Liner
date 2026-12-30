package com.feedertech.commercial.DataBank;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;
@Service
public class DataBankServiceImpl implements DataBankService{
	@Autowired
	DataBankDAO DataBankDAO;

	@Override
	public List<DataBankBean> getTenderList()  throws CustomException{
		// TODO Auto-generated method stub
		return DataBankDAO.getTenderList();
	}

	@Override
	public DataBankBean addTender(DataBankBean DataBankBean, String userId)  throws CustomException  {
		// TODO Auto-generated method stub
		return DataBankDAO.addTender(DataBankBean,userId);
	}

	@Override
	public DataBankResultBean getTenderCalendar(String tenderCalendarId) {
		// TODO Auto-generated method stub
		return DataBankDAO.getTenderCalendar(tenderCalendarId);
	}

	@Override
	public DataBankBean updateTenderCalendar(DataBankBean DataBankBean, String userId) throws CustomException {
		// TODO Auto-generated method stub
		return DataBankDAO.updateTenderCalendar(DataBankBean,userId);
	}

	@Override
	public boolean deleteTenderCalendar(String tenderCalendarId) {
		// TODO Auto-generated method stub
		return DataBankDAO.deleteTenderCalendar(tenderCalendarId);
	}

	@Override
	public void insertFiles(String dbCode,String filename, String path) {
		DataBankDAO.insertFiles(dbCode,filename,path);
		
	}
}
