package com.feedertech.master.port;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/portMaster")
public class PortMasterController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PortMasterController.class);

	@Autowired
	private PortMasterService objPortMasterService;

	@RequestMapping("/list")
	public @ResponseBody PortMasterResultBean getPortMasterList(@RequestParam("from") int offset, @RequestParam("to") int limit) throws Exception {
		PortMasterResultBean objPortMasterResultBean = new PortMasterResultBean();
		objPortMasterResultBean.setObjPortMaster(objPortMasterService.getPortMasterList());
		objPortMasterResultBean.setObjPortMasterExcel(objPortMasterService.getPortMasterListExcel());
		objPortMasterResultBean.setSuccess(true);
		return objPortMasterResultBean;
	}

	@RequestMapping("/getPort")
	public @ResponseBody List getPort() throws CustomException {
		List sPort = new ArrayList();

		try {
			sPort = objPortMasterService.getPort();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sPort;
	}

	@RequestMapping("/getPortTerminal")
	public @ResponseBody List getPortTerminal() throws CustomException {
		List sPort = new ArrayList();

		try {
			sPort = objPortMasterService.getPortTerminal();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sPort;
	}

	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody PortMasterResultBean exportExcel(@RequestBody PortMasterResultBean objWholeData, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		PortMasterResultBean reportBuilderResultBean = new PortMasterResultBean();
		try {
			objPortMasterService.excellexport(objWholeData, ConfigurationProps.exportFilesPath, null);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}

	@RequestMapping("/add")
	public @ResponseBody boolean addPortMasterInfo(@RequestBody PortMasterBean objPortMasterInfo) throws Exception {
		boolean isAdded = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		isAdded = objPortMasterService.addPortMasterInfo(objPortMasterInfo, userId);
		return isAdded;
	}

	@RequestMapping("/update")
	public @ResponseBody boolean updatePortMasterInfo(@RequestBody PortMasterBean objPortMasterInfo) throws Exception {
		boolean isAdded = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		isAdded = objPortMasterService.updatePortMasterInfo(objPortMasterInfo, userId);
		return isAdded;
	}

	@RequestMapping("/getCountryInfo")
	public @ResponseBody PortMasterResultBean getCountry() throws CustomException {
		PortMasterResultBean objResultBean = new PortMasterResultBean();

		try {
			objResultBean = objPortMasterService.getCountryInfo();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objResultBean;
	}

	@RequestMapping("/addDocks")
	public @ResponseBody PortMasterResultBean addDockeInfo(@RequestBody String objDocksName) throws Exception {
		boolean isAdded = false;
		PortMasterResultBean objResultBean = new PortMasterResultBean();
		isAdded = objPortMasterService.addDocksInfo(objDocksName);
		objResultBean.setSuccess(isAdded);
		if (isAdded) {
			objResultBean = objPortMasterService.getDocksInfo();
		}
		return objResultBean;
	}

	@RequestMapping("/deleteDocks")
	public @ResponseBody PortMasterResultBean deleteDockeInfo(@RequestBody String objDocksId) throws Exception {
		PortMasterResultBean objResultBean = new PortMasterResultBean();
		boolean isDeleted = false;
		isDeleted = objPortMasterService.deleteDockeInfo(objDocksId);
		objResultBean.setSuccess(isDeleted);
		if (isDeleted) {
			objResultBean = objPortMasterService.getDocksInfo();
		}
		return objResultBean;
	}

	@RequestMapping("/addBerths")
	public @ResponseBody PortMasterResultBean addBerthsInfo(@RequestBody String objBerthsName) throws Exception {
		PortMasterResultBean objResultBean = new PortMasterResultBean();
		boolean isAdded = false;
		isAdded = objPortMasterService.addBerthsInfo(objBerthsName);
		objResultBean.setSuccess(isAdded);
		if (isAdded) {
			objResultBean = objPortMasterService.getBerthsInfo();
		}
		return objResultBean;
	}

	@RequestMapping("/deleteBerths")
	public @ResponseBody PortMasterResultBean deleteBrethsInfo(@RequestBody String objBerthsId) throws Exception {
		PortMasterResultBean objResultBean = new PortMasterResultBean();
		boolean isDeleted = false;
		isDeleted = objPortMasterService.deleteBrethsInfo(objBerthsId);
		objResultBean.setSuccess(isDeleted);
		if (isDeleted) {
			objResultBean = objPortMasterService.getBerthsInfo();
		}
		return objResultBean;
	}

	@RequestMapping("/getPortMasterInfo")
	public @ResponseBody PortMasterBean getPortMasterInfo(@RequestParam("portNumber") String objPortMasterId) throws Exception {
		PortMasterBean objResult = new PortMasterBean();
		objResult = objPortMasterService.getPortMasterInfo(objPortMasterId);
		objResult.setSuccess(true);
		return objResult;
	}

	@RequestMapping("/getmulport")
	public @ResponseBody PortMasterBean getmulport(@RequestParam("portNumber") String objPortMasterId) throws Exception {
		PortMasterBean objResult = new PortMasterBean();
		objResult = objPortMasterService.getmulport(objPortMasterId);
		objResult.setSuccess(true);
		return objResult;
	}

	@RequestMapping("/deletePortMaster")
	public @ResponseBody boolean deletePortMasterInfo(@RequestBody String objPortMasterId) throws Exception {
		boolean isDeleted = false;
		isDeleted = objPortMasterService.deletePortMasterInfo(objPortMasterId);
		return isDeleted;
	}


	
	@RequestMapping("/queryAdd")
	public @ResponseBody PortMasterResultBean queryMasterInfo(@RequestBody PortMasterBean bean) throws Exception {
		 PortMasterResultBean rb =null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		rb = objPortMasterService.queryMasterInfo(bean, userId);
		return rb;
	}
	
	
	@RequestMapping(value = "/exportQuery")
	public @ResponseBody PortMasterResultBean exportVoyageConsumptionExcel(@RequestBody PortMasterBean objWholeData,HttpServletRequest request, HttpServletResponse response) throws Exception {
		PortMasterResultBean objQueryEditorResultBean = new PortMasterResultBean();
		try {
			
			objPortMasterService.exportQueryEditor(ConfigurationProps.exportFilesPath,objWholeData);
			
			objQueryEditorResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objQueryEditorResultBean;
	}
	
	@RequestMapping("/getOnloadVal")
	public @ResponseBody PortMasterResultBean getOnloadVal() throws CustomException {
		PortMasterResultBean objQueryEditorResultBean = new PortMasterResultBean();
		try {
			objQueryEditorResultBean = objPortMasterService.getOnloadVal();
			objQueryEditorResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objQueryEditorResultBean;
	}
	

	@RequestMapping("/gettableList")
	public @ResponseBody PortMasterResultBean gettableList(@RequestParam String schematype,@RequestParam String tabletype) throws CustomException {
		PortMasterResultBean objQueryEditorResultBean = new PortMasterResultBean();
		try {
			objQueryEditorResultBean = objPortMasterService.gettableList(schematype,tabletype);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objQueryEditorResultBean;
	}


	@RequestMapping("/getdbscript")
	public @ResponseBody PortMasterResultBean getdbscript(@RequestBody PortMasterBean bean) throws CustomException {
		PortMasterResultBean objQueryEditorResultBean = new PortMasterResultBean();
		try {
			objQueryEditorResultBean = objPortMasterService.getdbscript(bean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objQueryEditorResultBean;
	}

	/** Query Editor: find a table, view, function or procedure by partial name. */
	@RequestMapping("/searchDbObject")
	public @ResponseBody PortMasterResultBean searchDbObject(@RequestParam String searchText) throws CustomException {
		PortMasterResultBean objQueryEditorResultBean = new PortMasterResultBean();
		try {
			objQueryEditorResultBean = objPortMasterService.searchDbObject(searchText);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objQueryEditorResultBean;
	}

	/** Query Editor: turn the rows of a SELECT into INSERT statements. */
	@RequestMapping("/generateInsertScript")
	public @ResponseBody PortMasterResultBean generateInsertScript(@RequestBody PortMasterBean bean)
			throws CustomException {
		PortMasterResultBean objQueryEditorResultBean = new PortMasterResultBean();
		try {
			objQueryEditorResultBean = objPortMasterService.generateInsertScript(bean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objQueryEditorResultBean;
	}
}
