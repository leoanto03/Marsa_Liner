package com.feedertech.finance.openingBalance;

import java.util.HashMap;
import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;

//import com.mbk.master.mabl.MablResultBean;


public interface OpeningBalanceDAO {
	
	public List<OpeningBalanceBean> getBranchList1(OpeningBalanceBean bean) throws Exception;

	public List<OpeningBalanceBean> getBranchList() throws Exception;
	public OpeningBalanceResultBean getdropList() throws Exception;
	OpeningBalanceResultBean save(OpeningBalanceBean mablBean);
	OpeningBalanceResultBean editMabl(int transactionid);
	public OpeningBalanceResultBean update(OpeningBalanceBean mablBean);

	public HashMap<String, String> getCompany();

	public HashMap<String, String> getPayer();

	public HashMap<String, String> getAccount();

	public HashMap<String, String> getCustomer();

	public List<OpeningBalanceBean> getJournalVoucherList(OpeningBalanceBean journalVoucherBean);

	public OpeningBalanceResultBean generateJv(OpeningBalanceBean mablBean);
	
	public int getcurrency(String currency);

	public String getAcctheadCode(String acctHeadCode);

	public String getCustomer(String customer);

	public String getVendorCode(String vendorName);

	public OpeningBalanceResultBean editGl(String transactionid);
	
	
}
