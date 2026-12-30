package com.feedertech.operations.loading.transcyfoassign;

import java.util.Date;

import javax.servlet.ServletContext;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.util.CustomException;
import com.feedertech.operations.loading.transSummary.TransSummaryResultBean;
import com.feedertech.operations.loading.transhipmentloading.TransLoadingResultBean;

@RestController
@RequestMapping(value = "app/transCyfo")
public class TransCyfoAssignController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(TransCyfoAssignController.class);
	@Autowired
	private TransCyfoAssignService objTransCyfoAssignService;

	@Autowired
	ServletContext context;
 
	  

	@RequestMapping("/transSummary")
	public @ResponseBody TransCyfoAssignResultBean getTransSummary(@RequestBody TransCyfoAssignBean bean) {
		TransCyfoAssignResultBean transDischargeLoadResultBean = new TransCyfoAssignResultBean();
	
		try {

			transDischargeLoadResultBean.setTransSummaryBean(objTransCyfoAssignService.getTransSummary(bean));
			transDischargeLoadResultBean.setSuccess(true);
		} catch (Exception e) {
			transDischargeLoadResultBean.setSuccess(false);
			transDischargeLoadResultBean.setMessage("Unable to show data "+e.getMessage());
		}
		
		return transDischargeLoadResultBean;
	}
	
	@RequestMapping("/vessel")
	public @ResponseBody TransLoadingResultBean getVessel(@RequestParam String pol, @RequestParam String pod) throws CustomException {
		TransLoadingResultBean objBean = new TransLoadingResultBean();

		try {
			objBean = objTransCyfoAssignService.getvessel(pol, pod);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	
	@RequestMapping("/insert")
	public @ResponseBody TransSummaryResultBean assignCYfo(@RequestBody TransSummaryResultBean bean) {
		TransSummaryResultBean transSummaryResultBean = new TransSummaryResultBean();
		System.out.println(new Date());
		try {

			transSummaryResultBean = objTransCyfoAssignService.assignCYfo(bean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		System.out.println(new Date());
		return transSummaryResultBean;
	}
	@RequestMapping("/getPolSeq")
	public @ResponseBody TransLoadingResultBean getPolSeq(@RequestParam String voyageId, @RequestParam String pol) throws CustomException {
		TransLoadingResultBean objBean = new TransLoadingResultBean();

		try {
			objBean = objTransCyfoAssignService.getPolSeq(voyageId, pol);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getPodSeq")
	public @ResponseBody TransLoadingResultBean getPodSeq(@RequestParam String voyageId, @RequestParam String pod) throws CustomException {
		TransLoadingResultBean objBean = new TransLoadingResultBean();

		try {
			objBean = objTransCyfoAssignService.getPodSeq(voyageId, pod);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	
	@RequestMapping("/container")
	public @ResponseBody TransLoadingResultBean slotmsg(@RequestBody TransSummaryResultBean bean) {
		TransLoadingResultBean transLoadingResultBean = new TransLoadingResultBean();
		
		try {

			transLoadingResultBean.setTranshipmentLoading(objTransCyfoAssignService.getSlotMsgData(bean));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		
		return transLoadingResultBean;
	}
	
	@RequestMapping("/insertSlotMsg")
	public @ResponseBody TransLoadingResultBean insertSlotMsg(@RequestBody TransLoadingResultBean bean) throws CustomException {
		TransLoadingResultBean objtransLoading = new TransLoadingResultBean();
		try {
			objtransLoading.setSuccess(objTransCyfoAssignService.insertSlotMsg(bean.getTranshipmentLoading()));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objtransLoading;
	}

}
