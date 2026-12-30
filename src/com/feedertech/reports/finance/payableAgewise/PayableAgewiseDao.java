package com.feedertech.reports.finance.payableAgewise;

import java.util.List;

public interface PayableAgewiseDao {

	List<PayableAgewiseBean> getAccountPayableList(PayableAgewiseBean objPayableAgewiseBean);
	List<PayableAgewiseBean> getAccountPayableListDtl(PayableAgewiseBean objPayableAgewiseBean);

	
	List<PayableAgewiseBean> getAccountPayableListnew(PayableAgewiseBean objPayableAgewiseBean);

	
	List<PayableAgewiseBean> getPayableAgewiseHdr(PayableAgewiseBean objPayableAgewiseBean);

	List<PayableAgewiseBean> getPayableAgewiseDtl(PayableAgewiseBean objPayableAgewiseBean);
	

	List<PayableAgewiseBean> getPayableAgewiseHdrnew(PayableAgewiseBean objPayableAgewiseBean);

	List<PayableAgewiseBean> getPayableAgewiseDtlnew(PayableAgewiseBean objPayableAgewiseBean);

	PayableAgewiseResultBean getSupplierSoaBreakup(PayableAgewiseBean bean);

}
