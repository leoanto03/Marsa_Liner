package com.feedertech.operations.loading.transcyfoassign;

import java.util.List;

import org.springframework.web.bind.annotation.RequestParam;

import com.feedertech.operations.loading.transSummary.TransSummaryResultBean;
import com.feedertech.operations.loading.transhipmentloading.TransLoadingBean;
import com.feedertech.operations.loading.transhipmentloading.TransLoadingResultBean;

public interface TransCyfoAssignService {

	 
	public List<TransCyfoAssignBean> getTransSummary(TransCyfoAssignBean bean) throws Exception;
	
	public TransLoadingResultBean getvessel(@RequestParam("pol") String pol, @RequestParam("pod") String pod) ;
	
	public TransSummaryResultBean assignCYfo(TransSummaryResultBean bean) ;
	
	public TransLoadingResultBean getPolSeq(String voyageId, String pol);
	public TransLoadingResultBean getPodSeq(String voyageId, String pod) ;
	
	public List<TransLoadingBean> getSlotMsgData(TransSummaryResultBean data) ;
	
	public boolean insertSlotMsg(List<TransLoadingBean> list);

 
}
