package com.feedertech.salesmktg.porttariffDetailsOptimized;

import java.util.List;

import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingBean;



public interface OtherCostOptimizedDAO {
	
	public List<OtherCostOptimizedBean> otherCostCalcOptimized(String vessel, String voyage);

	DisbursementAccountingBean getExchangeRateWithSailed(String currencyCode, String sailedDate);

	boolean checkWPRClosed(String voyageId);

}
