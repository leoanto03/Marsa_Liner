package com.feedertech.salesmktg.generalRateIncrease;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GRIServiceImpl implements GRIService {
	//private final static Logger LOGGER = LoggerFactory.getLogger(GRIServiceImpl.class);
	@Autowired
	GRIDAO objGRIDAO;

	@Override
	public List<GRIBean> getSurcharges() {
		return objGRIDAO.getSurcharges();
	}

	@Override
	public ArrayList getquotationsRecords(GRIBean bean) {
		return objGRIDAO.getquotationsRecords(bean);
	}

	@Override
	public void increaseQuotSurcharges(GRIBean lbean) {
		objGRIDAO.increaseQuotSurcharges(lbean);
	}

}
