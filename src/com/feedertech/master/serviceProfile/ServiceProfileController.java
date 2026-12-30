package com.feedertech.master.serviceProfile;

import java.io.IOException;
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

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.service.CommonUtilityService;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/serviceProfile")
public class ServiceProfileController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ServiceProfileController.class);

	@Autowired
	private ServiceProfileService ServiceMasterService;
	@Autowired
	private CommonUtilityService commService;

	@RequestMapping("/list")
	public @ResponseBody ServiceProfileResultBean getServiceMasterList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		ServiceProfileResultBean objServiceMasterResultBean = new ServiceProfileResultBean();
		Thread.sleep(5000);
		if (offset < 5000) {
			try {
				objServiceMasterResultBean.setlServiceMasterBean(ServiceMasterService.getServiceMasterList(limit, offset));
				objServiceMasterResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objServiceMasterResultBean;
	}

	@RequestMapping("/getService")
	public @ResponseBody List getService() throws CustomException {
		List sPort = new ArrayList();

		try {
			sPort = ServiceMasterService.getService();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sPort;
	}

	@RequestMapping("/vesselOptrList")
	public @ResponseBody List<SelectivityBean> getVesselOptr() throws CustomException {
		try {
			return  commService.getVslOptrList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
	}
	
	@RequestMapping("/getCompanyLocation")
	public @ResponseBody ServiceProfileResultBean getCompanyLocation() throws CustomException {
		ServiceProfileResultBean objRsltBean = new ServiceProfileResultBean();

		try {
			objRsltBean = ServiceMasterService.getCompanyLocation();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objRsltBean;
	}

	@RequestMapping("/getPortforEdit")
	public @ResponseBody ServiceProfileResultBean getportforEdit(@RequestBody String sectorCode) throws CustomException {
		ServiceProfileResultBean objRsltBean = new ServiceProfileResultBean();

		try {
			objRsltBean = ServiceMasterService.getportforEdit(sectorCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objRsltBean;
	}

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody ServiceProfileBean addServiceMaster(@RequestBody ServiceProfileResultBean objServiceMasterResultBean) throws CustomException, JsonParseException, JsonMappingException, IOException {
		boolean isSuccess = false;
		ServiceProfileBean objServiceMasterBean = new ServiceProfileBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			System.out.println("divya");

			objServiceMasterBean = ServiceMasterService.addServiceMaster(objServiceMasterResultBean,userDetails.getUserId());

			if (objServiceMasterBean.isSuccess()) {
				try {
					int offset = 0;
					int limit = 0;
					objServiceMasterResultBean.setlServiceMasterBean(ServiceMasterService.getServiceMasterList(limit, offset));
					objServiceMasterResultBean.setSuccess(true);
				} catch (Exception e) {
					//LOGGER.error("Error", e);
					throw new CustomException();
				}
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objServiceMasterBean;
	}

	@RequestMapping(value = "/addDetail", method = RequestMethod.POST)
	public @ResponseBody ServiceProfileBean addServiceDetail(@RequestBody ServiceProfileResultBean objServiceMasterResultBean) throws CustomException, JsonParseException, JsonMappingException, IOException {
		boolean isSuccess = false;
		ServiceProfileBean objServiceMasterBean = new ServiceProfileBean();
		try {
			objServiceMasterBean = ServiceMasterService.addServiceDetail(objServiceMasterResultBean );

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objServiceMasterBean;
	}
	@RequestMapping("/edit")
	public @ResponseBody ServiceProfileResultBean editServiceMaster(@RequestBody String sectorCode) throws Exception {
		ServiceProfileResultBean objServiceMasterResultBean = new ServiceProfileResultBean();
		objServiceMasterResultBean = ServiceMasterService.editServiceMaster(sectorCode);
		objServiceMasterResultBean.setSuccess(true);
		return objServiceMasterResultBean;
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody ServiceProfileBean updateServiceMaster(@RequestBody ServiceProfileResultBean objServiceMasterResultBean) throws CustomException, JsonParseException, JsonMappingException, IOException {
		boolean isSuccess = false;
		ServiceProfileBean objServiceMasterBean = new ServiceProfileBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
//			System.out.println("divya");

			objServiceMasterBean = ServiceMasterService.updateServiceMaster(objServiceMasterResultBean,userDetails.getUserId());

			if (objServiceMasterBean.isSuccess()) {
				try {
					int offset = 0;
					int limit = 0;
					objServiceMasterResultBean.setlServiceMasterBean(ServiceMasterService.getServiceMasterList(limit, offset));
					objServiceMasterResultBean.setSuccess(true);
				} catch (Exception e) {
					//LOGGER.error("Error", e);
					throw new CustomException();
				}
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objServiceMasterBean;
	}
	
	@RequestMapping(value = "/updateDetail", method = RequestMethod.POST)
	public @ResponseBody ServiceProfileBean updateServiceMasterDetail(@RequestBody ServiceProfileResultBean objServiceMasterResultBean) throws CustomException, JsonParseException, JsonMappingException, IOException {
		boolean isSuccess = false;
		ServiceProfileBean objServiceMasterBean = new ServiceProfileBean();
		try {
//			System.out.println("divya");

			objServiceMasterBean = ServiceMasterService.updateServiceMasterDetail(objServiceMasterResultBean );
			objServiceMasterResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objServiceMasterBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteServiceMaster(@RequestBody String SectorCode) throws Exception {
		boolean isDeleted = false;
		isDeleted = ServiceMasterService.deleteServiceMaster(SectorCode);
		return isDeleted;
	}

	@RequestMapping("/excelexport")
	public @ResponseBody ServiceProfileResultBean excelExportSecProf(@RequestBody ServiceProfileResultBean rsBean,HttpServletRequest request, HttpServletResponse response) throws Exception {
		rsBean.setSuccess(false);
		try{
			String imgPath = request.getServletContext().getRealPath("/MARSALINER/img");
			ServiceMasterService.excelExportSecProf( ConfigurationProps.exportFilesPath, rsBean.getFileName(),imgPath);
			rsBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
		}
		return rsBean;
	}
	
}
