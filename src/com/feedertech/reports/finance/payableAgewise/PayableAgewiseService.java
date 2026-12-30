package com.feedertech.reports.finance.payableAgewise;

import java.util.List;

public interface PayableAgewiseService {

	List<PayableAgewiseBean> getPayableAgewiseHdr(PayableAgewiseBean objPayableAgewiseBean);

	List<PayableAgewiseBean> getApAgewiseDtl(PayableAgewiseBean objPayableAgewiseBean);

	boolean exportAPAgewiseExcel(String sFilePath, PayableAgewiseBean objPayableAgewiseBean);

	boolean exportAPAgewiseExcelnew(String sFilePath, PayableAgewiseBean objPayableAgewiseBean);

	PayableAgewiseResultBean getSupplierSoaBreakup(PayableAgewiseBean bean);

	boolean exportSupplierSoaBreakup(String sFilePath, PayableAgewiseBean bean);

}
