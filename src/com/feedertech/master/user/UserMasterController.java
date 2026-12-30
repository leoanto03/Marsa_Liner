package com.feedertech.master.user;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/usermaster")
public class UserMasterController {

	@Autowired
	private UserMasterService userMasterService;

	@RequestMapping(value = "/getuserpermissions/{userId}/{companyCode}/{moduleCode}")
	public @ResponseBody UserMasterResultBean getUserPermissions(@PathVariable("userId") String userId,
			@PathVariable("companyCode") String companyCode, @PathVariable("moduleCode") String moduleCode) throws Exception {
		UserMasterResultBean objUserMasterResultBean = new UserMasterResultBean();
		objUserMasterResultBean.setlFormMasterBean(userMasterService.getFormMasterListByCompanyUser(userId, companyCode, moduleCode));
		objUserMasterResultBean.setSuccess(true);
		return objUserMasterResultBean;
	}

	@RequestMapping(value = "/saveuserpermissions/{userId}/{companyCode}/{moduleCode}", method = RequestMethod.POST)
	public @ResponseBody UserMasterResultBean setUserPermissions(@RequestBody List<FormMasterBean> lFormMasterBean,
			@PathVariable("userId") String userId, @PathVariable("companyCode") String companyCode, @PathVariable("moduleCode") String moduleCode)
			throws Exception {
		UserMasterResultBean objUserMasterResultBean = new UserMasterResultBean();
		objUserMasterResultBean.setlFormMasterBean(userMasterService.saveFormMasterListByCompanyUser(lFormMasterBean, userId, companyCode, moduleCode));
		objUserMasterResultBean.setSuccess(true);
		return objUserMasterResultBean;
	}

	@RequestMapping(value = "/getdesgnpermissions/{desgnCode}/{moduleCode}", method = RequestMethod.GET)
	public @ResponseBody UserMasterResultBean getDesgnPermissions(@PathVariable("desgnCode") String desgnCode,
			@PathVariable("moduleCode") String moduleCode) throws Exception {
		UserMasterResultBean objUserMasterResultBean = new UserMasterResultBean();
		objUserMasterResultBean.setlFormMasterBean(userMasterService.getFormMasterListByDesgn(desgnCode, moduleCode));
		objUserMasterResultBean.setSuccess(true);
		return objUserMasterResultBean;
	}

	@RequestMapping(value = "/savedesgnpermissions/{desgnCode}/{moduleCode}", method = RequestMethod.POST)
	public @ResponseBody UserMasterResultBean saveDesgnPermissions(@RequestBody List<FormMasterBean> lFormMasterBean,
			@PathVariable("desgnCode") String desgnCode, @PathVariable("moduleCode") String moduleCode) throws Exception {
		UserMasterResultBean objUserMasterResultBean = new UserMasterResultBean();
		objUserMasterResultBean.setlFormMasterBean(userMasterService.saveFormMasterListByDesgn(lFormMasterBean, desgnCode, moduleCode));
		objUserMasterResultBean.setSuccess(true);
		return objUserMasterResultBean;
	}

	@RequestMapping("/insertusertouser")
	public @ResponseBody UserMasterResultBean insertUserToUser(@RequestParam("fromUserId") String fromUserId,
			@RequestParam("toUserId") String toUserId, @RequestParam("compMapped") String compMapped) throws Exception {
		UserMasterResultBean objUserMasterResultBean = new UserMasterResultBean();
		objUserMasterResultBean.setSuccess(userMasterService.insertUserToUser(fromUserId, toUserId, compMapped));
		return objUserMasterResultBean;
	}
	
	 //all company rights
	
	@RequestMapping("/insertAllCompanyToUser")
	public @ResponseBody UserMasterResultBean insertAllCompanyToUser(@RequestParam("fromUserId") String fromUserId,
			@RequestParam("toUserId") String toUserId, @RequestParam("compMapped") String compMapped) throws Exception {
		UserMasterResultBean objUserMasterResultBean = new UserMasterResultBean();
		objUserMasterResultBean.setSuccess(userMasterService.insertAllCompanyToUser(fromUserId, toUserId, compMapped));
		return objUserMasterResultBean;
	}
	
	

	@RequestMapping("/insertcompanytocompany")
	public @ResponseBody UserMasterResultBean insertCompanyToCompany(@RequestParam("fromCompId") String fromCompId,
			@RequestParam("toCompId") String toCompId, @RequestParam("userId") String userId) throws Exception {
		UserMasterResultBean objUserMasterResultBean = new UserMasterResultBean();
		objUserMasterResultBean.setUserMasterBean(userMasterService.insertCompanyToCompany(fromCompId, toCompId, userId));
		objUserMasterResultBean.setSuccess(true);
		return objUserMasterResultBean;
	}

	@RequestMapping("/usercompanymodulelist")
	public @ResponseBody UserMasterResultBean userCompModList(HttpServletRequest request) throws Exception {
		UserMasterResultBean objUserMasterResultBean = new UserMasterResultBean();
		objUserMasterResultBean.setlUserMasterBean(userMasterService.getUserList());
		objUserMasterResultBean.setlCompanyDetailsBean(userMasterService.getCompanyList());
		objUserMasterResultBean.setlModuleMasterBean(userMasterService.getModuleMasterList());
		objUserMasterResultBean.setlPropertyMasterBean(userMasterService.getPropertyMasterBeanList());
		objUserMasterResultBean.setSuccess(true);
		return objUserMasterResultBean;
	}
	
	@RequestMapping("/usercompanymodulelistFinance")
	public @ResponseBody UserMasterResultBean userCompModFinanceList(HttpServletRequest request) throws Exception {
		UserMasterResultBean objUserMasterResultBean = new UserMasterResultBean();
		objUserMasterResultBean.setlUserMasterBean(userMasterService.getUserList());
		objUserMasterResultBean.setlCompanyDetailsBean(userMasterService.getCompanyList());
		objUserMasterResultBean.setlModuleMasterBean(userMasterService.getModuleMasterFinanceList());
		objUserMasterResultBean.setlPropertyMasterBean(userMasterService.getPropertyMasterBeanList());
		objUserMasterResultBean.setSuccess(true);
		return objUserMasterResultBean;
	}

	@RequestMapping("/userlist")
	public @ResponseBody UserMasterResultBean getUserList(@RequestParam("companyCode") String companyCode) throws Exception {
		UserMasterResultBean objUserMasterResultBean = new UserMasterResultBean();
		objUserMasterResultBean.setlUserMasterBean(userMasterService.getUserList(companyCode));
		objUserMasterResultBean.setSuccess(true);
		return objUserMasterResultBean;
	}

	@RequestMapping("/desgnmodulelist")
	public @ResponseBody UserMasterResultBean getDesignationList(HttpServletRequest request) throws Exception {
		UserMasterResultBean objUserMasterResultBean = new UserMasterResultBean();
		objUserMasterResultBean.setlDesignationMasterBean(userMasterService.getDesignationList());
		objUserMasterResultBean.setlModuleMasterBean(userMasterService.getModuleMasterList());
		objUserMasterResultBean.setlPropertyMasterBean(userMasterService.getPropertyMasterBeanList());
		objUserMasterResultBean.setSuccess(true);
		return objUserMasterResultBean;
	}

	@RequestMapping("/getCompanyList")
	public @ResponseBody List<UserMasterBean> getCompanyList(@RequestParam("formCode") String formCode) throws CustomException {
		List<UserMasterBean> lCompanyList = new ArrayList<>();

		try {
			lCompanyList = userMasterService.getCompanyList(formCode);
			System.out.println(lCompanyList);
		} catch (Exception e) {
			throw new CustomException();
		}

		return lCompanyList;
	}
	
	@RequestMapping("/getCompanyListVoyFlag")
	public @ResponseBody List<UserMasterBean> getCompanyListVoyFlag(@RequestParam("formCode") String formCode) throws CustomException {
		List<UserMasterBean> lCompanyList = new ArrayList<>();

		try {
			lCompanyList = userMasterService.getCompanyListVoyFlag(formCode);
			System.out.println(lCompanyList);
		} catch (Exception e) {
			throw new CustomException();
		}

		return lCompanyList;
	}

	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody UserMasterResultBean excelexport(@RequestBody UserMasterBean objWholeData, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		UserMasterResultBean objUserMasterResultBean = new UserMasterResultBean();
		try {
			userMasterService.excellexport(objWholeData, ConfigurationProps.exportFilesPath, null);

		} catch (Exception e) {
			e.printStackTrace();
		}
		/*
		 * objUserMasterResultBean.setlFormMasterBean(userMasterService
		 * .saveFormMasterListByCompanyUser(lFormMasterBean, userId,
		 * companyCode, moduleCode)); objUserMasterResultBean.setSuccess(true);
		 */
		return objUserMasterResultBean;
	}
	

	@RequestMapping(value = "/generateEmployeeCompany", method = RequestMethod.POST)
	public @ResponseBody UserMasterResultBean generateEmployeeCompany(@RequestBody UserMasterBean objWholeData, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		UserMasterResultBean objUserMasterResultBean = new UserMasterResultBean();
		try {
			
			userMasterService.generateEmployeeCompany(objWholeData, ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			e.printStackTrace();
		}
		/*
		 * objUserMasterResultBean.setlFormMasterBean(userMasterService
		 * .saveFormMasterListByCompanyUser(lFormMasterBean, userId,
		 * companyCode, moduleCode)); objUserMasterResultBean.setSuccess(true);
		 */
		return objUserMasterResultBean;
	}

}
