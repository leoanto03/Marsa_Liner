package com.feedertech.master.projectdeclaration;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/projectdeclaration")
public class ProjectDeclarationController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ProjectDeclarationController.class);

	@Autowired
	private ProjectDeclarationService projectdeclarationservice;

	// Populate Grid
	@RequestMapping("/list")
	public @ResponseBody ProjectDeclarationResultBean AssetMasterList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException {
		ProjectDeclarationResultBean objProjectDeclarationResultBean = new ProjectDeclarationResultBean();
		if (offset < 5000) {
			try {
				objProjectDeclarationResultBean.setlProjectDeclarationBean(projectdeclarationservice.getProjectDeclarationList(limit, offset));
				objProjectDeclarationResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objProjectDeclarationResultBean;
	}

	// Asset Add
	@RequestMapping(value = "/add")
	public @ResponseBody boolean addAssetMaster(@RequestBody ProjectDeclarationResultBean objProjectDeclarationResultBean) throws CustomException, JsonParseException, JsonMappingException, IOException { // =
		boolean isAdded = false; // false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();

		try {
			isAdded = projectdeclarationservice.addProjectDeclaration(objProjectDeclarationResultBean, userId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return isAdded;
	}

	// AccountHeadName DropDown
	@RequestMapping("/getacctheadname")
	public @ResponseBody List getOwner() throws CustomException {
		List sAcctHeadName = new ArrayList();

		try {
			sAcctHeadName = projectdeclarationservice.getAcctHeadName();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return sAcctHeadName;
	}

	// Asset Delete
	@RequestMapping("/delete")
	public @ResponseBody boolean deleteProjectDeclaration(@RequestBody String projectcode) throws Exception {
		boolean isDeleted = false;
		isDeleted = projectdeclarationservice.deleteProjectDeclaration(projectcode);
		return isDeleted;
	}

	// Asset Edit
	@RequestMapping(value = "/edit")
	public @ResponseBody ProjectDeclarationBean editProjectDeclaration(@RequestBody String projectcode) throws Exception {
		try {
			return projectdeclarationservice.editProjectDeclaration(projectcode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
	}

	// Asset Update
	@RequestMapping(value = "/update")
	public @ResponseBody boolean updateProjectDeclaration(@RequestBody ProjectDeclarationBean objProjectDeclarationBean) throws CustomException {
		boolean isSuccess = false;
		ProjectDeclarationResultBean objProjectDeclarationResultBean = new ProjectDeclarationResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			isSuccess = projectdeclarationservice.updateProjectDeclaration(objProjectDeclarationBean, userId);
			if (isSuccess) {
				int offset = 0;
				int limit = 0;
				objProjectDeclarationResultBean.setlProjectDeclarationBean(projectdeclarationservice.getProjectDeclarationList(limit, offset));
				objProjectDeclarationResultBean.setSuccess(true);
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}
		return isSuccess;
	}

}
