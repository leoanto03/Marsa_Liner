package com.feedertech.salesmktg.dfProformaInvoice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceResultBean;


@Service
public class DFProformaInvoiceServiceImpl implements DFProformaInvoiceService  {
	
	@Autowired
	DFProformaInvoiceDAO dfProformaDAO;
	
	@Override
	public List<DFProformaInvoiceBean> getBookingID() {
		return dfProformaDAO.getBookingID();
	}
	
	@Override
	public List<DFProformaInvoiceBean> getDfProformaInvoiceList(int limit, int offset, String userId) throws Exception {

		return dfProformaDAO.getDfProformaInvoiceList(limit, offset, userId);
	}
	
	@Override
	public List<DFProformaInvoiceBean> getBookingIDValue(String bookReqId) {
		return dfProformaDAO.getBookingIDValue(bookReqId);
	}
	
	@Override
	public Double getBookingIDValueQuotation(String quotationNumber) {
		return dfProformaDAO.getBookingIDValueQuotation(quotationNumber);
	}
	
	@Override
	public List<DFProformaInvoiceBean> getCurrency() {
		return dfProformaDAO.getCurrency();
	}
	
	@Override
	public List<DFProformaInvoiceBean> getQuotation(String sector, String voyage, String customer) {
		return dfProformaDAO.getQuotation(sector, voyage, customer);
	}
	
	@Override
	public List<DFProformaInvoiceBean> getExchangeRates(String currencyCode) {
		return dfProformaDAO.getExchangeRates(currencyCode);
	}
	
	@Override
	public List<DFProformaInvoiceBean> getMloMaster(String customer,String sPol) {
		return dfProformaDAO.getMloMaster(customer,sPol);
	}
	
	@Override
	@Transactional
	public DFProformaInvoiceResultBean saveProformaInvoice(DFProformaInvoiceBean objProformaInvoiceBean,String userId,String mode) throws Exception {
		return dfProformaDAO.saveProformaInvoice(objProformaInvoiceBean, userId,mode);
	}
	
	@Override
	public List<DFProformaInvoiceBean> searchInvoiceDtl(DFProformaInvoiceBean invoiceBean, String userId) {
		// TODO Auto-generated method stub
		return dfProformaDAO.searchInvoiceDtl(invoiceBean,userId);
	}
	
	@Override
	public List<DFProformaInvoiceBean> getInvoiceReport(DFProformaInvoiceBean invoiceBean) {
		// TODO Auto-generated method stub
		return dfProformaDAO.getInvoiceReport(invoiceBean);
	}
	
	@Override
	public String claimIdCheck(String quotation) {
		return dfProformaDAO.claimIdCheck(quotation);
	}
	
	@Override
	public void insertFiles(String invoiceNo, String filename, String path) {
		dfProformaDAO.insertFiles(invoiceNo,filename,path);
		
	}
	
	@Override
	public String checkPayerForIndiaBankDetails(String invoice) {
		// TODO Auto-generated method stub
		return dfProformaDAO.checkPayerForIndiaBankDetails(invoice);
	}
	
	@Override
	public DFProformaInvoiceBean getDFInvoiceForView(String invoiceNo) {
		return dfProformaDAO.getDFInvoiceForView(invoiceNo);
	}
	
	@Override
	public boolean checkCCGService(String invoiceCode) throws Exception {
		return dfProformaDAO.checkCCGService(invoiceCode);
	}
	
	@Override
	public DFProformaInvoiceBean getDfProformaInvoiceView(String invoiceNo) {
		return dfProformaDAO.getDfProformaInvoiceView(invoiceNo);
	}
	
	@Override
	public DFProformaInvoiceResultBean getVatAccountGeneralInvoice(DFProformaInvoiceBean objGeneralInvoiceBean) {
		// TODO Auto-generated method stub
		return dfProformaDAO.getVatAccountGeneralInvoice(objGeneralInvoiceBean) ;
	}

}
