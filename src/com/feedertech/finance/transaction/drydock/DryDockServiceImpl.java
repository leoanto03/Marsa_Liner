package com.feedertech.finance.transaction.drydock;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;
@Service
public class DryDockServiceImpl implements DryDockService{
	@Autowired
	DryDockDAO DryDockDAO;

	@Override
	public List<DryDockBean> getTenderList()  throws CustomException{
		// TODO Auto-generated method stub
		return DryDockDAO.getTenderList();
	}

	@Override
	public DryDockBean addTender(DryDockBean DryDockBean, String userId)  throws CustomException  {
		// TODO Auto-generated method stub
		return DryDockDAO.addTender(DryDockBean,userId);
	}

	@Override
	public DryDockResultBean getTenderCalendar(String tenderCalendarId) {
		// TODO Auto-generated method stub
		return DryDockDAO.getTenderCalendar(tenderCalendarId);
	}

	@Override
	public DryDockBean updateTenderCalendar(DryDockBean DryDockBean, String userId) throws CustomException {
		// TODO Auto-generated method stub
		return DryDockDAO.updateTenderCalendar(DryDockBean,userId);
	}

	@Override
	public boolean deleteTenderCalendar(String tenderCalendarId) {
		// TODO Auto-generated method stub
		return DryDockDAO.deleteTenderCalendar(tenderCalendarId);
	}

}
