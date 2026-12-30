package com.feedertech.master.portAgentKpiEvaluation;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.model.SelectivityBean;

@RestController
@RequestMapping(value = "/app/portAgentKpiEvaluation")

public class PortAgentKpiController {
	@Autowired
	private PortAgentKpiService portService;
	
	

	@RequestMapping(value="/agentlist")
	public @ResponseBody List<SelectivityBean> getAgentList() {
	    return portService.getAgentList();
	}
	
	@RequestMapping(value="/schemelist")
	public @ResponseBody List<PortAgentKpiBean> getSchemeList() {
		
		//System.out.println("Get all list...");
		List<PortAgentKpiBean> portAgent = new ArrayList<>();
		try {
			portAgent = portService.getSchemeList();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return portAgent;
	}

	@RequestMapping(value="/getKpiDetailsByScheme", method = RequestMethod.GET)
	@ResponseBody
	public PortAgentKpiBean getKpiDetailsByScheme(@RequestParam("schemeCode") String schemeCode) {
	    PortAgentKpiBean portAgent = new PortAgentKpiBean();
	    try {
	        portAgent = portService.getKpiDetailsByScheme(schemeCode);
	    } catch(Exception e) {
	        e.printStackTrace();
	    }
	    return portAgent; 
	}

	@RequestMapping(value="/save", method = RequestMethod.POST)
	public @ResponseBody PortAgentKpiBean save(@RequestBody PortAgentKpiBean bean) {

	    try {
	        portService.save(bean);
	        
	    } catch (Exception e) {
	        e.printStackTrace();
	        bean.setIsSuccess(false);
	        bean.setMessage("Error in Save: " + e.getMessage());
	    }
	    return bean;
	}
	
	@RequestMapping("/list")
	public @ResponseBody List<PortAgentKpiBean> getList() {
		
		//System.out.println("Get all list...");
		List<PortAgentKpiBean> kpiEvallist = new ArrayList<>();
		try {
			kpiEvallist = portService.getList();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return kpiEvallist;
	}
	
	@RequestMapping(value="/delete", method = RequestMethod.GET)
	@ResponseBody
	public boolean getDelete(@RequestParam("portcode") String portcode) {
	    boolean isSuccess = false;
	    try {
	        isSuccess = portService.getDelete(portcode);
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return isSuccess;
	}

	
	@RequestMapping(value="/edit",method = RequestMethod.POST)
	public @ResponseBody PortAgentKpiBean getEdit(@RequestParam("portcode") String id){
		PortAgentKpiBean gradebean = new PortAgentKpiBean();
		    gradebean = portService.getEdit(id);
		    
		    return gradebean;
		
	}
	
	@RequestMapping(value="/update", method = RequestMethod.POST)
	public @ResponseBody PortAgentKpiBean update(@RequestBody PortAgentKpiBean bean) {

	    try {
	        portService.update(bean);
	        bean.setIsSuccess(true);
	    } catch (Exception e) {
	        e.printStackTrace();
	        bean.setIsSuccess(false);
	    }
	    return bean;
	}
	@RequestMapping(value="/view",method = RequestMethod.POST)
	public @ResponseBody PortAgentKpiBean getView(@RequestParam("portcode") String id){
		PortAgentKpiBean gradebean = new PortAgentKpiBean();
		    gradebean = portService.getView(id);
		    
		    return gradebean;
		
	}



}
