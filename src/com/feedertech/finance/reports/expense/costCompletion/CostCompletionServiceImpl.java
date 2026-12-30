package com.feedertech.finance.reports.expense.costCompletion;

import java.text.ParseException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CostCompletionServiceImpl implements CostCompletionService {
	
	@Autowired
	CostCompletionDAO ccDao;

	@Override
	public List<CostCompletionBean> getList(CostCompletionBean objBean) {
		// TODO Auto-generated method stub
		return ccDao.getList(objBean);
	}

	@Transactional
	@Override
	public CostCompletionResultBean closeProvision(CostCompletionBean objBean) throws ParseException {
		// TODO Auto-generated method stub
		return ccDao.closeProvision(objBean);
	}

	@Override
	public CostCompletionResultBean saveRemarks(CostCompletionBean objBean) {
		// TODO Auto-generated method stub
		return ccDao.saveRemarks(objBean);
	}

	@Override
	public List<CostCompletionBean> getBreakUp(CostCompletionBean objBean) {
		// TODO Auto-generated method stub
		return ccDao.getBreakUp(objBean);
	}

	@Override
	public CostCompletionResultBean voyageHide(CostCompletionBean objBean) {
		// TODO Auto-generated method stub
		return ccDao.voyageHide(objBean);
	}

	@Override
	public List<CostCompletionBean> getBalanceList(CostCompletionBean objBean) {
		// TODO Auto-generated method stub
		return ccDao.getBalanceList(objBean);
	}

	@Override
	public CostCompletionResultBean getBrkList(CostCompletionBean objBean) {
		// TODO Auto-generated method stub
		return ccDao.getBrkList(objBean);
	}
	
	

}
