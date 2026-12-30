package com.feedertech.operation.report.schedulesimulator;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;


@Controller
@RequestMapping(value = "app/operations/ScheduleSimulator")
public class ScheduleSimulatorController {
	@Autowired
	ScheduleSimulatorService scheduleSimulatorService;
	
	@RequestMapping(value="/search",method= RequestMethod.POST)
	public @ResponseBody ScheduleSimulatorResultBean getVoyageList(@RequestBody ScheduleSimulatorBean vesselPerf) throws CustomException {
		ScheduleSimulatorResultBean ScheduleResultBean = null;
		try {
			ScheduleResultBean = scheduleSimulatorService.search(vesselPerf);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
			

		}
		return ScheduleResultBean;
	}
	
	@RequestMapping(value="/timezone",method= RequestMethod.POST)
	public @ResponseBody ScheduleSimulatorResultBean gettimezone(@RequestBody ScheduleSimulatorBean vesselPerf) throws CustomException {
		ScheduleSimulatorResultBean ScheduleResultBean = null;
		try {
			ScheduleResultBean = scheduleSimulatorService.gettimezone(vesselPerf);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
			

		}
		return ScheduleResultBean;
	}
	
	@RequestMapping(value="/timezone1",method= RequestMethod.POST)
	public @ResponseBody ScheduleSimulatorResultBean gettimezone1(@RequestBody ScheduleSimulatorBean vesselPerf) throws CustomException {
		ScheduleSimulatorResultBean ScheduleResultBean = null;
		try {
			ScheduleResultBean = scheduleSimulatorService.gettimezone1(vesselPerf);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
			

		}
		return ScheduleResultBean;
	}
	
	@RequestMapping(value="/timezonecal",method= RequestMethod.POST)
	public @ResponseBody ScheduleSimulatorResultBean gettimezonecal(@RequestBody ScheduleSimulatorBean vesselPerf) throws CustomException {
		ScheduleSimulatorResultBean ScheduleResultBean = null;
		try {
			ScheduleResultBean = scheduleSimulatorService.gettimezonecal(vesselPerf);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
			

		}
		return ScheduleResultBean;
	}
	
	@RequestMapping(value="/timezonecal1",method= RequestMethod.POST)
	public @ResponseBody ScheduleSimulatorResultBean gettimezonecal1(@RequestBody ScheduleSimulatorBean vesselPerf) throws CustomException {
		ScheduleSimulatorResultBean ScheduleResultBean = null;
		try {
			ScheduleResultBean = scheduleSimulatorService.gettimezonecal1(vesselPerf);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
			

		}
		return ScheduleResultBean;
	}
	
	
	@RequestMapping(value = "/add")
	public @ResponseBody ScheduleSimulatorBean create(@RequestBody ScheduleSimulatorBean vesselPerf) throws CustomException{
		ScheduleSimulatorBean Bean = new ScheduleSimulatorBean();
		try {
			Bean = scheduleSimulatorService.add(vesselPerf);
			// Bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return Bean;
	}
	
	
	@RequestMapping(value = "/exportExcel", method = RequestMethod.POST)
	public @ResponseBody ScheduleSimulatorResultBean exportExcel(@RequestBody ScheduleSimulatorBean vesselPerf, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		ScheduleSimulatorResultBean reportBuilderResultBean = new ScheduleSimulatorResultBean();
		try {
			scheduleSimulatorService.excellexport(vesselPerf,ConfigurationProps.exportFilesPath, null);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
	
	@RequestMapping(value = "/exportExcelsave", method = RequestMethod.POST)
	public @ResponseBody ScheduleSimulatorResultBean exportExcelsave(@RequestParam ("proformaName") String proformaname, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		ScheduleSimulatorResultBean reportBuilderResultBean = new ScheduleSimulatorResultBean();
		try {
			scheduleSimulatorService.exportExcelsave(proformaname,ConfigurationProps.exportFilesPath, null);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
	
	@RequestMapping("/sendtoMail")
	public @ResponseBody ScheduleSimulatorResultBean sendtoMail(@RequestBody ScheduleSimulatorBean vesselPerf, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		ScheduleSimulatorResultBean reportBuilderResultBean = new ScheduleSimulatorResultBean();
		boolean error = false;
		try {
			 error = scheduleSimulatorService.sendtoMail(vesselPerf,  ConfigurationProps.exportFilesPath);
			 reportBuilderResultBean.setCheck(error);
		} catch (Exception e) {
			e.printStackTrace();

		}
		return reportBuilderResultBean;
	}
	
	@RequestMapping("/sectorVessel")
	public @ResponseBody List<ScheduleSimulatorBean> SectorBasedVessel(@RequestParam("sectorCode") String sectorCode) throws CustomException {
		List<ScheduleSimulatorBean> objScheduleSimulatorBean = new ArrayList<>();
		try {
			objScheduleSimulatorBean = scheduleSimulatorService.getSectorBasedVessel(sectorCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objScheduleSimulatorBean;
	}
	
	
	@RequestMapping(value = "/list", method = RequestMethod.POST)
	public @ResponseBody ScheduleSimulatorResultBean getlist(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {

		ScheduleSimulatorResultBean objagencybean = new ScheduleSimulatorResultBean();
		try {
			objagencybean.setSchduleBean(scheduleSimulatorService.getList(limit, offset));
			objagencybean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objagencybean;
	}
	
	
	@RequestMapping("/edit")
	public @ResponseBody ScheduleSimulatorBean getEdit(@RequestParam ("proformaName") String proformaname) throws Exception {

		ScheduleSimulatorBean bean = new ScheduleSimulatorBean();
		bean = scheduleSimulatorService.getEdit(proformaname);

		return bean;

	}
	
	@RequestMapping(value = "/update")
	public @ResponseBody ScheduleSimulatorBean update(@RequestBody ScheduleSimulatorBean vesselPerf) throws CustomException{
		ScheduleSimulatorBean Bean = new ScheduleSimulatorBean();
		try {
			Bean = scheduleSimulatorService.update(vesselPerf);
			// Bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return Bean;
	}
	
	@RequestMapping(value = "/delete")
	public @ResponseBody boolean deleteline(@RequestBody String proformaname) {
		boolean isdeleted = false;
		try {
			isdeleted = scheduleSimulatorService.delete(proformaname);
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isdeleted;

	}
	
	@RequestMapping("/getbunkerrate")
	public @ResponseBody ScheduleSimulatorBean getbunkerrate(@RequestParam("vesselCode") String vesselCode) throws Exception {
		ScheduleSimulatorBean objControlBean = new ScheduleSimulatorBean();
		objControlBean = scheduleSimulatorService.getbunkerrate(vesselCode);
		return objControlBean;
	}
	
	@RequestMapping("/getautoincrement")
	public @ResponseBody ScheduleSimulatorBean getautoincrement(@RequestParam("service") String service) throws Exception {
		ScheduleSimulatorBean objControlBean = new ScheduleSimulatorBean();
		objControlBean = scheduleSimulatorService.getautoincrement(service);
		return objControlBean;
	}

}
