package com.feedertech.finance.transaction.cashflowledger;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface CashflowService {
	
	public List<CashflowBean> getList();
	
	public List<CashflowBean> getListSearch(String fdate,String todate,String vendorCode);
	
	public CashflowBean edit(int rowid) throws Exception;
	
	public boolean update(CashflowBean update) throws Exception;

	public boolean delete(int rowid) throws Exception;
		
	Object save(CashflowBean bean) throws Exception;
	
	public CashflowResultBean selectivity() throws Exception;
	
	CashflowBean exportCashflowBean(String exportFilesPath, String fdate,String todate,String vendorCode);
	
	public CashflowResultBean selectivity1() throws Exception;
	public CashflowResultBean paymentList() throws Exception;
	
	public List<CashflowBean> getPaymentDtls(String supplierCode) throws CustomException;
	
	public List<CashflowBean> getPaymentDtlsSupplier(String supplierCode,String voucherNo) throws CustomException;




}
