package com.feedertech.finance.phcinvoice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.finance.invoice.phcinvoicenew.PHCFilterBean;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewDAO;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewResultBean;

@Service
public class PHCInvoiceServiceNewImpl implements PHCInvoiceServiceNew {

	@Autowired
	PHCInvoiceDAONew objPHCInvoiceDAONew;
	
	@Autowired
	PHCInvoiceNewDAO objPHCInvoiceNewDAO;
	
	@Override
	public List<PHCInvoiceBeanNew> viewPendingPhcToInvoiceList(PHCFilterBean objPHCInvoiceBean,String mode) {
		// TODO Auto-generated method stub
		List<PHCInvoiceBeanNew> pendingBLList = objPHCInvoiceDAONew.viewPendingPhcToInvoiceList(objPHCInvoiceBean,mode);
		for(PHCInvoiceBeanNew bean :pendingBLList){
			PHCFilterBean filterBean = new PHCFilterBean();
			filterBean.setCustomerCode(bean.getMloCode());
			filterBean.setPod(bean.getFpod());
			filterBean.setPol(bean.getPol());
			filterBean.setBlNo(bean.getOriginalbl() );
			filterBean.setBillTerms(bean.getBillingTerms() );
			filterBean.setService(bean.getSectorName());
			filterBean.setVoyage(bean.getVoyageId());
			bean.setQuoteList(objPHCInvoiceNewDAO.getPayerDetails(filterBean));
		}
		 List<PHCInvoiceBeanNew> pendingPHCList = objPHCInvoiceDAONew.getPendingBill(objPHCInvoiceBean,pendingBLList);
		return pendingPHCList;
	}

	@Override
	public PHCInvoiceNewResultBean viewPhcDetail(String blNo, Integer flag, String bookdtlid, String slNo,String pr,String sp,String mode) {
		// TODO Auto-generated method stub
		return objPHCInvoiceDAONew.viewPhcDetail(blNo, flag, bookdtlid, slNo,pr,sp,mode);
	}

	@Override
	public boolean checkBlExistWthSamePayer(String blNo, String payer,String voyageId) {
		// TODO Auto-generated method stub
		return objPHCInvoiceDAONew.checkBlExistWthSamePayer(blNo, payer,voyageId);
	}
}
