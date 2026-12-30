package com.feedertech.finance.invoice.lpo;

import java.text.ParseException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

@Component
public class LpoServiceImpl implements LpoService {

	@Autowired
	LpoDAO objLpoDAO;

	@Override
	public List<LpoListBean> getSupplierList() throws CustomException {

		return objLpoDAO.getSupplierList();
	}

	/*
	 * @Override public List<LpoListBean> getPurchaseNo() throws CustomException
	 * {
	 * 
	 * return objLpoDAO.getPurchaseNo(); }
	 */
	@Override
	public List<LpoListBean> getSupplierCur(String supplierCode) throws CustomException {

		return objLpoDAO.getSupplierCur(supplierCode);
	}

	@Override
	public List<LpoListBean> getPurchaseCur(String purchaseNo) throws CustomException {

		return objLpoDAO.getPurchaseCur(purchaseNo);
	}

	@Override
	public List<LpoDetailBean> getAccountList() throws CustomException {

		return objLpoDAO.getAccountList();
	}

	@Override
	public LpoResultBean addLpo(LpoListBean objLpoBean) throws CustomException {
		return objLpoDAO.addLpo(objLpoBean);

	}
	
	@Override
	public List<LpoListBean> getLpoAccountListDrpDwn() throws CustomException {

		return objLpoDAO.getLpoAccountListDrpDwn();
	}

	@Override
	public List<LpoListBean> getPurchaseInvHdrList(String formCode, String userId) throws CustomException {

		return objLpoDAO.getPurchaseInvHdrList(formCode, userId);
	}

	
	@Override
	public List<LpoListBean> getPurchaseInvsearchListBean(String formCode, String userId,String sLpoNo) throws CustomException {

		return objLpoDAO.getPurchaseInvsearchListBean(formCode, userId,sLpoNo);
	}
	@Override
	public boolean deleteLpo(String invoiceNo) throws CustomException {

		return objLpoDAO.deleteLpo(invoiceNo);
	}

	@Override
	public List<LpoListBean> getCompanyList() throws CustomException {

		return objLpoDAO.getCompanyList();
	}

	@Override
	public List<LpoListBean> getSubGroupListDrpDwn() throws CustomException {
		return objLpoDAO.getSubGroupListDrpDwn();
	}

	@Override
	public List<LpoListBean> getSubGrpAccountList(String subGrp) throws CustomException {

		return objLpoDAO.getSubGrpAccountList(subGrp);
	}

	@Override
	public List<LpoListBean> getSubAccountList() throws CustomException {

		return objLpoDAO.getSubAccountList();
	}

	@Override
	public LpoListBean getLpoDetail(String sLpoNo) {

		return objLpoDAO.getLpoDetail(sLpoNo);
	}

	@Override
	public boolean updateLpo(LpoListBean objLpoBean) {

		return objLpoDAO.updateLpo(objLpoBean);
	}

	@Override
	public List<LpoDetailBean> getCurrencyList() {

		return objLpoDAO.getCurrencyList();
	}

	@Override
	public LPOListPrintBean getLPOForView(String lpoNo) {
		return objLpoDAO.getLPOForView(lpoNo);
	}

	@Override
	public List<SelectivityBean> getReverseLpoNoList() {
		return objLpoDAO.getReverseLpoNoList();
	}

	@Override
	public LpoResultBean reverseLpo(LpoListBean objLpoBean) throws ParseException,CustomException {
		return objLpoDAO.reverseLpo(objLpoBean);
	}

}