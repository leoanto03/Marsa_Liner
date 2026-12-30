package com.feedertech.controlscreen.closingaccounts;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class ClosingAccountsServiceImpl implements ClosingAccountsService {

	@Autowired
	ClosingAccountsDAO objClosingAccountsDAO;

	@Override
	public List<ClosingAccountsBean> getClosingList() throws CustomException {
		// TODO Auto-generated method stub
		return objClosingAccountsDAO.getClosingList();
	}

	@Override
	public boolean delete(String closingAccountCode) throws CustomException {
		// TODO Auto-generated method stub
		return objClosingAccountsDAO.delete(closingAccountCode);
	}

	@Override
	public boolean save(ClosingAccountsBean objClosingAccountsBean) throws CustomException {
		// TODO Auto-generated method stub
		return objClosingAccountsDAO.save(objClosingAccountsBean);
	}

	
	@Override
	public boolean chkDate(String cbReceiptDate) throws CustomException {
		// TODO Auto-generated method stub
		return objClosingAccountsDAO.chkDate( cbReceiptDate);
	}

	
}
