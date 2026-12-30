package com.feedertech.controlscreen.closingaccounts;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface ClosingAccountsService {

	List<ClosingAccountsBean> getClosingList() throws CustomException;

	boolean delete(String closingAccountCode) throws CustomException;

	boolean save(ClosingAccountsBean objClosingAccountsBean) throws CustomException;
	
	boolean chkDate(String cbReceiptDate) throws CustomException;

}
