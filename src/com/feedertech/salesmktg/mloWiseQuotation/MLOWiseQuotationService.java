package com.feedertech.salesmktg.mloWiseQuotation;

import java.util.List;

public interface MLOWiseQuotationService {
	public List<MLOWiseQuotationBean> getMlowiseQuotation(MLOWiseQuotationBean bean);
	public List<MLOWiseQuotationBean> getMlowiseTransQuotation(MLOWiseQuotationBean bean);
}
