package com.feedertech.finance.transaction.drydock;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface DryDockDAO {
	List<DryDockBean> getTenderList()  throws CustomException;

	DryDockBean addTender(DryDockBean DryDockBean, String userId)  throws CustomException ;

	DryDockResultBean getTenderCalendar(String tenderCalendarId);

	DryDockBean updateTenderCalendar(DryDockBean DryDockBean, String userId) throws CustomException;

	boolean deleteTenderCalendar(String tenderCalendarId);
}
