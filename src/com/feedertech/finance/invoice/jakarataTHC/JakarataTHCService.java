package com.feedertech.finance.invoice.jakarataTHC;

import java.util.List;

import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewBean;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewResultBean;

public interface JakarataTHCService {

	List<JakarataTHCBean> loadlist(JakarataTHCBean viewlist);

	PHCInvoiceNewResultBean viewPhcDetail(JakarataTHCBean viewlist);

	boolean checkBlExistWthSamePayer(String blNo, String accountName, String voyage);

	PHCInvoiceNewResultBean saveTempData(PHCInvoiceNewBean objPHCInvoiceBean, String userId, String string);

}
