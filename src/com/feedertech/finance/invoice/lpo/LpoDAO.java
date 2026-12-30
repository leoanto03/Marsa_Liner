package com.feedertech.finance.invoice.lpo;

import java.text.ParseException;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface LpoDAO {
	public List<LpoListBean> getSupplierList() throws CustomException;

	// public List<LpoListBean> getPurchaseNo() throws CustomException;

	public List<LpoListBean> getSupplierCur(String supplierCode) throws CustomException;

	public List<LpoListBean> getPurchaseCur(String purchaseNo) throws CustomException;

	public List<LpoDetailBean> getAccountList() throws CustomException;

	public LpoResultBean addLpo(LpoListBean objLpoListBean) throws CustomException;
	
	public List<LpoListBean> getLpoAccountListDrpDwn() throws CustomException;

	// public String getInvoiceNo(String fullYear) throws CustomException;

	public List<LpoListBean> getPurchaseInvHdrList(String formCode, String userId) throws CustomException;

	
	public List<LpoListBean> getPurchaseInvsearchListBean(String formCode, String userId,String sLpoNo) throws CustomException;
	public boolean deleteLpo(String invoiceNo) throws CustomException;

	public List<LpoListBean> getCompanyList() throws CustomException;

	public List<LpoListBean> getSubGroupListDrpDwn() throws CustomException;

	public List<LpoListBean> getSubGrpAccountList(String subGrp) throws CustomException;

	public List<LpoListBean> getSubAccountList() throws CustomException;

	public LpoListBean getLpoDetail(String sLpoNo);

	public boolean updateLpo(LpoListBean objLpoBean);

	public List<LpoDetailBean> getCurrencyList();

	public LPOListPrintBean getLPOForView(String lpoNo);

	List<SelectivityBean> getReverseLpoNoList();

	public LpoResultBean reverseLpo(LpoListBean objLpoBean) throws CustomException,ParseException;
}
