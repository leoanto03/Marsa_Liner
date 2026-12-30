package com.feedertech.operations.loading.transcyfoassign;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.operations.loading.transSummary.TransSummaryResultBean;
import com.feedertech.operations.loading.transhipmentloading.TransLoadingBean;
import com.feedertech.operations.loading.transhipmentloading.TransLoadingResultBean;

@Service
public class TransCyfoAssignServiceImpl implements TransCyfoAssignService {

	@Autowired
	TransCyfoAssignDAO objTransCyfoAssignDAO;

	 

	@Override
	public List<TransCyfoAssignBean> getTransSummary(TransCyfoAssignBean bean) throws Exception{
		return objTransCyfoAssignDAO.getTransSummary(bean);
	}

	
	public String checkData(String value) {
		try {
			value = value == null || value.isEmpty() || value.equals("null") ? "" : value;
		} catch (Exception e) {
			value = "";
		}

		return value;
	}


	@Override
	public TransLoadingResultBean getvessel(String pol, String pod) {
		return objTransCyfoAssignDAO.getvessel(pol,pod);
	}


	@Override
	public TransSummaryResultBean assignCYfo(TransSummaryResultBean bean) {
		return objTransCyfoAssignDAO.assignCYfo(bean);
	}


	@Override
	public TransLoadingResultBean getPolSeq(String voyageId, String pol) {
		return objTransCyfoAssignDAO.getPolSeq(voyageId,pol);
	}


	@Override
	public TransLoadingResultBean getPodSeq(String voyageId, String pod) {
		return objTransCyfoAssignDAO.getPodSeq(voyageId,pod);
	}


	@Override
	public List<TransLoadingBean> getSlotMsgData(TransSummaryResultBean data) {
		return objTransCyfoAssignDAO.getSlotMsgData(data);
	}


	@Override
	public boolean insertSlotMsg(List<TransLoadingBean> list) {
		return objTransCyfoAssignDAO.insertSlotMsg(list);
	}

	

	

	

	

	 

	
}
