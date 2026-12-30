package com.feedertech.finance.invoice.rfooginvoice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;
@Service
public class RfoogInvoiceServiceImpl implements RfoogInvoiceService{

	@Autowired
	RfoogInvoiceDAO objRfoogInvoiceDAO;

	@Override
	public List<RfoogInvoiceBean> getPendingInvoiceList(RfoogInvoiceBean bean) {
		return objRfoogInvoiceDAO.getPendingInvoiceList(bean);
	}
	@Override
	public List<RfoogInvoiceBean> getGeneralInvoiceList(int limit, int offset, String formCode, String userId) throws Exception {

		return objRfoogInvoiceDAO.getGeneralInvoiceList(limit, offset, formCode, userId);
	}
	
	@Override
	public RfoogInvoiceBean getStackData(RfoogInvoiceBean stackusageId) throws Exception {
		return objRfoogInvoiceDAO.getStackData(stackusageId);
	}

	@Override
	public RfoogInvoiceResultBean add(RfoogInvoiceBean MiscChargesBean, String userId)  throws CustomException  {
		// TODO Auto-generated method stub
		return objRfoogInvoiceDAO.add(MiscChargesBean,userId);
	}
	@Override
	public PrintRfOOGInvoiceBean getRFOOGInvoiceDtl(String invoiceNo) {
		return objRfoogInvoiceDAO.getRFOOGInvoiceDtl(invoiceNo);
	}
	@Override
	public String checkPayerForIndiaBankDetails(String invoice) {
		// TODO Auto-generated method stub
		return objRfoogInvoiceDAO.checkPayerForIndiaBankDetails(invoice);
	}

}
