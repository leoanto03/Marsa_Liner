package com.feedertech.finance.invoice.dfPendingPurchaseInvoice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.finance.controlscreen.disbursementInvoice.ProvisionalAllocationBean;
import com.feedertech.finance.invoice.dfInvoice.copy.DfInvoiceBean;

@Service
public class DfPendingPurchaseInvoiceServiceImpl implements DfPendingPurchaseInvoiceService{

	
	@Autowired
	DfPendingPurchaseInvoiceDAO invoicedao;

	@Override
	public List<DfPendingPurchaseInvoiceBean> dfPendingInvoiceGenerateNewlist() {
		// TODO Auto-generated method stub
		return invoicedao.dfPendingInvoiceGenerateNewlist();
	}

	@Override
	public DfPendingPurchaseGIBean getdfviewList(String quotation, String qType, String supplier, String voyage) {
		// TODO Auto-generated method stub
		return invoicedao.getdfviewList(quotation, qType,supplier,voyage);
	}

	@Override
	public List<ProvisionalAllocationBean> getAllocateCharges(String quotation, String qType, String supplier, String voyage) {
		// TODO Auto-generated method stub
		return invoicedao.getAllocateCharges(quotation,qType,supplier,voyage);
	}

	@Override
	public DfPendingPurchaseInvoiceResultBean updatePiano(DfPendingPurchaseGIBean objBean) {
		// TODO Auto-generated method stub
		return invoicedao.updatePiano(objBean);
	}

	@Override
	public List<DfPendingPurchaseInvoiceBean> dfPendingInvoiceGeneratelist(DfInvoiceBean objBean) {
		// TODO Auto-generated method stub
		return invoicedao.dfPendingInvoiceGeneratelist(objBean);
	}
	
	
}
