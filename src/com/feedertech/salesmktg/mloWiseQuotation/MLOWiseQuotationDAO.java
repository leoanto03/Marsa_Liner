package com.feedertech.salesmktg.mloWiseQuotation;

import java.util.List;

public interface MLOWiseQuotationDAO {
	public List<MLOWiseQuotationBean> getMlowiseQuotation(MLOWiseQuotationBean bean);
	public List<MLOWiseQuotationBean> getMlowiseTransQuotation(MLOWiseQuotationBean bean);
}
