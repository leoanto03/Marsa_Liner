package com.feedertech.danaos.crewsallocation;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/danaoscrew")
public class CrewsAllocationController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CrewsAllocationController.class);

	@Autowired
	CrewAllocationService objCrewAllocationService;
	@Value("${files.filePathSales.serverPath}")
	public String ServerPath;
	
	@Value("${files.filePathSales.absolutePath}")
	public String absolutePath;
	

	
	@RequestMapping("/allocationList")
	public @ResponseBody CrewsAllocationResultBean getCrewsAllocation() throws CustomException, InterruptedException {

		CrewsAllocationResultBean objCrewsAllocationResultBean = new CrewsAllocationResultBean();
		try {
			objCrewsAllocationResultBean.setlCrewsAllocationBean(objCrewAllocationService.getCrewsAllocation());
			objCrewsAllocationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCrewsAllocationResultBean;
	}

	@RequestMapping("/allotmentList")
	public @ResponseBody CrewsAllocationResultBean getCrewsAllotments() throws CustomException, InterruptedException {

		CrewsAllocationResultBean objCrewsAllocationResultBean = new CrewsAllocationResultBean();
		try {
			objCrewsAllocationResultBean.setlCrewsAllocationBean(objCrewAllocationService.getCrewsAllocation());
			objCrewsAllocationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCrewsAllocationResultBean;
	}

	@RequestMapping("/remittanceList")
	public @ResponseBody CrewsAllocationResultBean getCrewsREmittance() throws CustomException, InterruptedException {

		CrewsAllocationResultBean objCrewsAllocationResultBean = new CrewsAllocationResultBean();
		try {
			objCrewsAllocationResultBean.setlCrewsAllocationBean(objCrewAllocationService.getCrewsAllocation());
			objCrewsAllocationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objCrewsAllocationResultBean;
	}

	@RequestMapping("/listview")
	public @ResponseBody CrewsAllocationBean getCrewsAllocationView(@RequestBody CrewsAllocationBean objCrewsAllocationBean) throws CustomException, InterruptedException {
		objCrewsAllocationBean = objCrewAllocationService.getCrewsAllocationView(objCrewsAllocationBean);
		return objCrewsAllocationBean;
	}
	
	@RequestMapping("/crewAllotmentApprove")
	public @ResponseBody CrewsAllocationResultBean crewAllotmentApprove(@RequestBody CrewsAllocationBean objCrewsAllocationBean) throws CustomException, InterruptedException {
		CrewsAllocationResultBean crewsAllocationResultBean=new CrewsAllocationResultBean();
		try{
			crewsAllocationResultBean=objCrewAllocationService.crewAllotmentApprove(objCrewsAllocationBean);
		}catch(Exception e){
			System.out.println("crew controller catch");
			crewsAllocationResultBean.setSuccess(false);
			crewsAllocationResultBean.setMessage("Unable to approve crew allotment!");
		
		}
		return crewsAllocationResultBean;
		
	}
	@RequestMapping("/search")
	public @ResponseBody CrewsAllocationResultBean searchlist(@RequestBody CrewsAllocationBean refbean)
			throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		CrewsAllocationResultBean refresultbean = null;
		List<CrewsAllocationBean> searchList = new ArrayList<>();
		try {
			
			refresultbean = objCrewAllocationService.searchlist(refbean);
//			refresultbean.setSearchList(searchList);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return refresultbean;
	}
	@RequestMapping(value = "/ExportExcel")
	public @ResponseBody CrewsAllocationResultBean exportExcel(@RequestBody CrewsAllocationBean reffbean, HttpServletRequest request,
			HttpServletRequest response) throws CustomException {
		CrewsAllocationResultBean refbean = new CrewsAllocationResultBean();
	
		try {
			System.out.println("Inside export excel");
			System.out.println(ServerPath);
			// objCrewAllocationService.ExportExcel(reffbean, ConfigurationProps.exportFilesPath);

			//"/CrewRemittance_" + reffbean.getVessel() +  "_" + reffbean.getPeriod() +  "_"  + reffbean.getYearCrew() +".xls");
			// refbean.setMessage(ServerPath+ "/CrewRemittance_" + reffbean.getVessel()+ "_"  +reffbean.getPeriod() +  "_"  +reffbean.getYearCrew() +".xlsx");
			
			 objCrewAllocationService.ExportExcel(reffbean, absolutePath+ "CrewRemittance_" + reffbean.getVessel() +  "_" + reffbean.getMonth() +  "_"  + reffbean.getYearCrew() +".xls");
			 refbean.setMessage("/"+ServerPath+ "/CrewRemittance_" + reffbean.getVessel()+ "_"  +reffbean.getMonth() +  "_"  +reffbean.getYearCrew() +".xls");
			 
				System.out.println("After"+ServerPath);
			refbean.setSuccess(true);
		
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return refbean;
	}
	
}
