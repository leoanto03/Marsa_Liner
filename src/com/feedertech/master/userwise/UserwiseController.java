package com.feedertech.master.userwise;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/userwiseSector")
public class UserwiseController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(UserwiseController.class);

	@Autowired
	private UserwiseService UserwiseService;

	@RequestMapping("/getEmployee")
	public @ResponseBody UserwiseResultBean getEmployee() throws CustomException {
		UserwiseResultBean objBean = null;
		try {
			objBean = UserwiseService.getEmployee();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBean;
	}

	@RequestMapping("/getSector")
	public @ResponseBody UserwiseResultBean getSector() throws CustomException {
		UserwiseResultBean sSector = null;
		try {
			sSector = UserwiseService.getSector();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return sSector;
	}

	@RequestMapping("/getPort")
	public @ResponseBody List getPort() throws CustomException {
		List sPort = new ArrayList();
		try {
			sPort = UserwiseService.getPort();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return sPort;
	}

	@RequestMapping("/add")
	public @ResponseBody boolean adduserwiseSector(@RequestBody UserwiseRowBean objuserwiseData) throws CustomException, JsonParseException, JsonMappingException, IOException {
		boolean isAdded = false;
		try {
			isAdded = UserwiseService.adduserwiseSector(objuserwiseData);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return isAdded;
	}

	@RequestMapping("/getEmployeeValues")
	public @ResponseBody UserwiseRowBean getEmployeeValues(@RequestBody String objEmpId) throws Exception {
		UserwiseRowBean objuserwiseRowBean = new UserwiseRowBean();
		objuserwiseRowBean = UserwiseService.getEmployeeValues(objEmpId);
		/* objuserwiseRowBean.setSuccess(true); */
		return objuserwiseRowBean;
	}

	@RequestMapping("/Edit")
	public @ResponseBody boolean edituserwiseSector(@RequestBody UserwiseRowBean objuserwiseData) throws CustomException, JsonParseException, JsonMappingException, IOException {
		boolean isUpdated = false;

		try {
			isUpdated = UserwiseService.edituserwiseSector(objuserwiseData);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return isUpdated;
	}

	@RequestMapping("/deleteEmployee")
	public @ResponseBody boolean deleteEmployeeInfo(@RequestBody UserwiseBean objEmployeeId) throws Exception {
		boolean isDeleted = false;
		isDeleted = UserwiseService.deleteEmployeeInfo(objEmployeeId);
		return isDeleted;
	}

	@RequestMapping("/viewlist")
	public @ResponseBody UserwiseResultBean getEmployeeViewList(@RequestParam("limit") int limit, @RequestParam("offset") int offset, @RequestParam("employee") String employee) throws CustomException {
		UserwiseResultBean objuserwiseResultViewBean = new UserwiseResultBean();
		if (offset < 5000) {
			try {
				if (employee != null && !employee.isEmpty()) {
					objuserwiseResultViewBean.setLuserwiseViewBean(UserwiseService.getEmployeeViewList(limit, offset, employee));
					objuserwiseResultViewBean.setSuccess(true);
				}
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objuserwiseResultViewBean;
	}

	@RequestMapping("/deletelist")
	public @ResponseBody UserwiseResultBean getEmployeeDeleteList(@RequestParam("limit") int limit, @RequestParam("offset") int offset, @RequestParam("employee") String employee) throws CustomException {
		UserwiseResultBean objuserwiseResultDeleteBean = new UserwiseResultBean();
		if (offset < 5000) {
			try {
				if (employee != null && !employee.isEmpty()) {
					objuserwiseResultDeleteBean.setLuserwiseDeleteBean(UserwiseService.getEmployeeDeleteList(limit, offset, employee));
					objuserwiseResultDeleteBean.setSuccess(true);
				}
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objuserwiseResultDeleteBean;
	}

	@RequestMapping("/list")
	public @ResponseBody UserwiseResultBean getList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException {
		UserwiseResultBean objuserwiseResultDeleteBean = new UserwiseResultBean();
		if (offset < 5000) {
			try {
				objuserwiseResultDeleteBean.setluserwiseBean(UserwiseService.getList(limit, offset));
				objuserwiseResultDeleteBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objuserwiseResultDeleteBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteEmployee(@RequestBody String empId) throws Exception {
		boolean isDeleted = false;
		isDeleted = UserwiseService.deleteEmployee(empId);
		return isDeleted;
	}

}
