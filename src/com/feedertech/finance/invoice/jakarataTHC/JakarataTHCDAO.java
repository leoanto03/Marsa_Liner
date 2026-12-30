package com.feedertech.finance.invoice.jakarataTHC;

import java.util.List;

import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewBean;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewResultBean;

public interface JakarataTHCDAO {

	List<JakarataTHCBean> loadlist(JakarataTHCBean viewlist);

	PHCInvoiceNewResultBean viewPhcDetail(JakarataTHCBean viewlist);

	boolean checkBlExistWthSamePayer(String blNo, String payer, String voyage);

	List<PHCInvoiceNewBean> saveTempData(PHCInvoiceNewBean objPHCInvoiceBean, String userId, String mode);

}
