package com.feedertech.finance.controlscreen.accounthead;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.finance.controlscreen.attributes.AttributeBean;

@Service
public class AccountHeadMasterServiceImpl implements AccountHeadMasterService {
	@Autowired
	AccountHeadMasterDAO objAcctHeadMasterDAO;

	@Override
	public List<AccountHeadMasterBean> getAcctHeadMasterList(int limit, int offset) throws Exception {
		return objAcctHeadMasterDAO.getAcctHeadMasterList(limit, offset);
	}

	@Override
	public AccountHeadMasterResultBean getSubGroupHead() {
		return objAcctHeadMasterDAO.getSubGroupHead();
	}

	@Override
	public boolean addAcctHeadMaster(AccountHeadMasterBean objSubGroupAccountBean, String userId) throws Exception {
		return objAcctHeadMasterDAO.addAcctHeadMaster(objSubGroupAccountBean, userId);
	}

	@Override
	public AccountHeadMasterBean getAccountHeadValues(int subGrpAcctCode) throws Exception {
		return objAcctHeadMasterDAO.getAccountHeadValues(subGrpAcctCode);
	}

	@Override
	public boolean updateAcctHeadMaster(AccountHeadMasterBean objSubGroupAccountBean) throws Exception {
		return objAcctHeadMasterDAO.updateAcctHeadMaster(objSubGroupAccountBean);
	}
	
	@Override
	public AccountHeadMasterResultBean getSubGroupHeadsgrp() {
		return objAcctHeadMasterDAO.getSubGroupHeadsgrp(); 
	}

	@Override
	public boolean deleteAcctHeadMaster(String subGrpAcctCode) throws Exception {
		return objAcctHeadMasterDAO.deleteAcctHeadMaster(subGrpAcctCode);
	}

	@Override
	public List<AttributeBean> getAttributeList() {
		return objAcctHeadMasterDAO.getAttributeList();
	}

	@Override
	public List<String> getSGAttributeList(String sSubGroupCode) {
		return objAcctHeadMasterDAO.getSGAttributeList(sSubGroupCode);
	}
	
	@Override
	public boolean checkAccHeadNameExist(AccountHeadMasterBean accountHeadMasterBean) throws Exception {
		return objAcctHeadMasterDAO.checkAccHeadNameExist(accountHeadMasterBean);
	}

}
