package com.feedertech.finance.invoice.eInvoice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EInvoiceServiceImpl implements EInvoiceService {

	@Autowired
	private EInvoiceDao lEInvoiceDao;

	@Override
	public List getVendorlist() {
		// TODO Auto-generated method stub
		return lEInvoiceDao.getVendorlist();
	}

	@Override
	public List getPayerlist() {
		// TODO Auto-generated method stub
		return lEInvoiceDao.getPayerlist();
	}

	@Override
	public List getCountryCodeList() {
		// TODO Auto-generated method stub
		return lEInvoiceDao.getCountryCodeList();
	}

	@Override
	public EInvoiceBean sgetEditVendorList(String vendorCode) {
		// TODO Auto-generated method stub
		return lEInvoiceDao.sgetEditVendorList(vendorCode);
	}

	@Override
	public EInvoiceResultBean updateVendor(EInvoiceBean iEInvoiceBean) {
		// TODO Auto-generated method stub
		return lEInvoiceDao.updateVendor(iEInvoiceBean);
	}

	@Override
	public EInvoiceBean getEditPayerValues(String payer) {
		// TODO Auto-generated method stub
		return lEInvoiceDao.getEditPayerValues(payer);
	}

	@Override
	public EInvoiceResultBean updatePayer(EInvoiceBean iEInvoiceBean) {
		// TODO Auto-generated method stub
		return lEInvoiceDao.updatePayer(iEInvoiceBean);
	}

	@Override
	public EInvoiceResultBean getDocumentDetailsAPIService() {
		// TODO Auto-generated method stub
		return lEInvoiceDao.getDocumentDetailsAPIService();
	}

}
