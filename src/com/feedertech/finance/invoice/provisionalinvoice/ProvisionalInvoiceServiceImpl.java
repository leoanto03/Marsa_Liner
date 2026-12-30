package com.feedertech.finance.invoice.provisionalinvoice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Service
public class ProvisionalInvoiceServiceImpl implements ProvisionalInvoiceService {

	@Autowired
	ProvisionalInvoiceDAO objProvisionalInvoiceDAO;

	@Override
	public List<ProvisionalInvoiceBean> getProvisionalInvoiceList(int limit, int offset, String formCode, String userId) {
		
		return objProvisionalInvoiceDAO.getProvisionalInvoiceList(limit,offset,formCode,userId);
	}

	@Override
	public List<ProvisionalInvoiceBean> getMloMaster(String sCustomerCode, String sPol) {
		
		return objProvisionalInvoiceDAO.getMloMaster(sCustomerCode,sPol);
	}

	@Override
	public List<ProvisionalInvoiceBean> getCompanyList() {
		
		return objProvisionalInvoiceDAO.getCompanyList();
	}

	@Override
	public String getCompanyCurrency(String sCompanyCode) {
		
		return objProvisionalInvoiceDAO.getCompanyCurrency(sCompanyCode);
	}

	@Override
	public List<ProvisionalInvoiceBean> getCustomerList() {
		
		return objProvisionalInvoiceDAO.getCustomerList();
	}

	@Override
	public List<ProvisionalInvoiceBean> getVesselList() {
		
		return objProvisionalInvoiceDAO.getVesselList();
	}

	@Override
	public List<ProvisionalInvoiceBean> getVoyageList(String vesselCode) {
		
		return objProvisionalInvoiceDAO.getVoyageList(vesselCode);
	}

	@Override
	public List<ProvisionalInvoiceBean> getBlList(String sVoyageCode, String sPol, String sCustomer) {
		
		return objProvisionalInvoiceDAO.getBlList(sVoyageCode,sPol,sCustomer);
	}

	@Override
	public List<ProvisionalInvoiceBean> getportList(String sVoyageCode) {
		
		return objProvisionalInvoiceDAO.getportList(sVoyageCode);
	}

	@Override
	public List<ProvisionalInvoiceBean> getAccountHeadList() {
		
		return objProvisionalInvoiceDAO.getAccountHeadList();
	}

	@Override
	public boolean saveProvisionalInvoice(ProvisionalInvoiceBean objProvisionalInvoiceBean) {
		
		return objProvisionalInvoiceDAO.saveProvisionalInvoice(objProvisionalInvoiceBean);
	}

	@Override
	public ProvisionalInvoiceBean edit(String provisionalInvoiceNo) {
		
		return objProvisionalInvoiceDAO.edit(provisionalInvoiceNo);
	}

	@Override
	public ProvisionalInvoiceBean fetchDetailList(String sBlno) {
		
		return objProvisionalInvoiceDAO.fetchDetailList(sBlno);
	}

	@Override
	public boolean deletePRIData(String generalInvoiceNo) {
		
		return objProvisionalInvoiceDAO.deletePRIData(generalInvoiceNo);
	}

	@Override
	public boolean updateProvisionalInvoice(ProvisionalInvoiceBean objProvisionalInvoiceBean) {
		return objProvisionalInvoiceDAO.updateProvisionalInvoice(objProvisionalInvoiceBean);
	}

	@Override
	public PrintProvisionalInvoiceBean getProvisionalInvoiceForView(String invoiceNo) {
		
		return objProvisionalInvoiceDAO.getProvisionalInvoiceForView(invoiceNo);
	}
	
}
