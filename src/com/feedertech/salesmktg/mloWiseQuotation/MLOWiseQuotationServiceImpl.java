package com.feedertech.salesmktg.mloWiseQuotation;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MLOWiseQuotationServiceImpl implements MLOWiseQuotationService {
	//private final static Logger LOGGER = LoggerFactory.getLogger(MLOWiseQuotationServiceImpl.class);
	@Autowired
	MLOWiseQuotationDAO objMLOWiseQuotationDAO;

	@Override
	public List<MLOWiseQuotationBean> getMlowiseQuotation(MLOWiseQuotationBean bean) {
		return objMLOWiseQuotationDAO.getMlowiseQuotation(bean);
	}
	@Override
	public List<MLOWiseQuotationBean> getMlowiseTransQuotation(MLOWiseQuotationBean bean) {
		return objMLOWiseQuotationDAO.getMlowiseTransQuotation(bean);
	}
}
