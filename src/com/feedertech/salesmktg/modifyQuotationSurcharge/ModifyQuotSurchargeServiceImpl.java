package com.feedertech.salesmktg.modifyQuotationSurcharge;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ModifyQuotSurchargeServiceImpl implements ModifyQuotSurchargeService {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ModifyQuotSurchargeServiceImpl.class);
	@Autowired
	ModifyQuotSurchargeDAO objGRIDAO;

	@Override
	public List<ModifyQuotSurchargeBean> getSurcharges() {
		return objGRIDAO.getSurcharges();
	}

	@Override
	public ArrayList getquotationsRecords(ModifyQuotSurchargeBean bean) {
		return objGRIDAO.getquotationsRecords(bean);
	}
	
	@Override
	public ArrayList getquotationsRecordsForModify(ModifyQuotSurchargeBean bean) {
		return objGRIDAO.getquotationsRecordsForModify(bean);
	}
	
	@Override
	public ArrayList getDefaultList(ModifyQuotSurchargeBean bean) {
		return objGRIDAO.getDefaultList(bean);
	}

	@Override
	public ModifyQuotSurchargeResultBean increaseQuotSurcharges(ModifyQuotSurchargeBean lbean) throws Exception{
		return objGRIDAO.increaseQuotSurcharges(lbean);
	}
	
	@Override
	public ModifyQuotSurchargeResultBean grincreamentCreateNew(ModifyQuotSurchargeBean lbean) throws Exception{
		return objGRIDAO.grincreamentCreateNew(lbean);
	}
	
	@Override
	public List getCustomerList(String category) {
		return objGRIDAO.getCustomerList(category);
	}

}
