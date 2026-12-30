package com.feedertech.finance.controlscreen.coastalCommission;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CoastalCommissionServiceImpl implements CoastalCommissionService {

	@Autowired
	CoastalCommissionDAO objCoastalCommissionDAO;

	@Override
	public List<CoastalCommissionBean> getCoastalCommissionList(int limit, int offset) throws Exception {
		return objCoastalCommissionDAO.getCoastalCommissionList(limit, offset);

	}

	@Override
	public CoastalCommissionResultBean getVesselList() {
		return objCoastalCommissionDAO.getVesselList();
	}

	@Override
	public List<CoastalCommissionBean> getVoyageList(String vessel) {
		return objCoastalCommissionDAO.getVoyageList(vessel);
	}

	@Override
	public List<CoastalCommissionBean> getPortList(String voyage) {
		return objCoastalCommissionDAO.getPortList(voyage);
	}

	@Override
	public CoastalCommissionResultBean getProvisionAmount(CoastalCommissionBean objCoastalCommissionBean) throws Exception {
		return objCoastalCommissionDAO.getProvisionAmount(objCoastalCommissionBean);
	}

	@Override
	public List<CoastalCommissionBean> getProvisionAmountList(CoastalCommissionBean objCoastalCommissionBean) {
		return objCoastalCommissionDAO.getProvisionAmountList(objCoastalCommissionBean);
	}

	@Override
	public CoastalCommissionResultBean approveProvisionAmountForDirectGI(CoastalCommissionBean objCoastalCommissionBean) throws Exception {
		return objCoastalCommissionDAO.approveProvisionAmountForDirectGI(objCoastalCommissionBean);
	}

	@Override
	public CoastalCommissionResultBean approveProvisionAmountForDraftGI(CoastalCommissionBean objCoastalCommissionBean) throws Exception {
		return objCoastalCommissionDAO.approveProvisionAmountForDraftGI(objCoastalCommissionBean);
	}

	@Override
	public void insertFiles(String quotationNumber, String filename, String path) {
		objCoastalCommissionDAO.insertFiles(quotationNumber, filename, path);
	}

	@Override
	public List<CoastalCommissionBean> getCoastalCommissionView(String invoiceNo) throws Exception {
		return objCoastalCommissionDAO.getCoastalCommissionView(invoiceNo);
	}
	
	@Override
	public void insertFilesGI(String giInvNo, String filename, String path) {
		objCoastalCommissionDAO.insertFilesGI(giInvNo, filename, path);
	}

}
