package com.feedertech.master.customer.customergroup;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/customergroup")
public class customergroupController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(customergroupController.class);

	@Autowired
	private customergroupService customergroupservice;

	// Asset Add
	@RequestMapping(value = "/add")
	public @ResponseBody boolean addAssetMaster(@RequestBody customergroupResultBean objcustomergroupResultBean1) throws CustomException, JsonParseException, JsonMappingException, IOException { // =
		boolean isAdded = false; // false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();

		try {
			isAdded = customergroupservice.addCustomerGroup(objcustomergroupResultBean1, userId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return isAdded;
	}
	
	
	@RequestMapping(value = "/addsector")
	public @ResponseBody boolean addSector(@RequestBody customergroupResultBean objcustomergroupResultBean1) throws CustomException, JsonParseException, JsonMappingException, IOException { // =
		boolean isAdded = false; // false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();

		try {
			isAdded = customergroupservice.addSector(objcustomergroupResultBean1, userId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return isAdded;
	}

	// Populate company checkbox list
	@RequestMapping("/customerCheckboxList")
	public @ResponseBody customergroupResultBean CustomerGroupList() throws CustomException {
		customergroupResultBean objcustomergroupResultBean = new customergroupResultBean();

		try {
			objcustomergroupResultBean.setLcustomergroupBean(customergroupservice.getCustomerDetailsList());
			objcustomergroupResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objcustomergroupResultBean;
	}
	
	@RequestMapping("/sectorCheckboxList")
	public @ResponseBody customergroupResultBean sectorCheckboxList() throws CustomException {
		customergroupResultBean objcustomergroupResultBean = new customergroupResultBean();

		try {
			objcustomergroupResultBean.setLcustomergroupBean(customergroupservice.getSectorDetailsList());
			objcustomergroupResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objcustomergroupResultBean;
	}
	
	@RequestMapping("/sectoreditlist")
	public @ResponseBody customergroupResultBean SectorListedit() throws CustomException {
		customergroupResultBean objcustomergroupResultBean = new customergroupResultBean();

		try {
			objcustomergroupResultBean.setLcustomergroupBean(customergroupservice.getSectorListedit());

			objcustomergroupResultBean.setSuccess(true);
		} catch (Exception e) {
		e.printStackTrace();
		}

		return objcustomergroupResultBean;
	}

	// Populate company checkbox list
	@RequestMapping("/customerDetailListView")
	public @ResponseBody customergroupResultBean getCustomerGroupList(@RequestBody String customergroupcode) throws CustomException {
		customergroupResultBean objcustomergroupResultBean = new customergroupResultBean();

		try {
			objcustomergroupResultBean.setLcustomergroupBean(customergroupservice.getCustomerListView(customergroupcode));
			objcustomergroupResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objcustomergroupResultBean;
	}
	
	@RequestMapping("/sectorDetailListView")
	public @ResponseBody customergroupResultBean getsectorGroupList(@RequestBody String customergroupcode) throws CustomException {
		customergroupResultBean objcustomergroupResultBean = new customergroupResultBean();

		try {
			objcustomergroupResultBean.setLcustomergroupBean(customergroupservice.getsectorListView(customergroupcode));
			objcustomergroupResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objcustomergroupResultBean;
	}


	
	
	@RequestMapping("/customerList")
	public @ResponseBody customergroupResultBean CustomerList() throws CustomException {
		customergroupResultBean objcustomergroupResultBean = new customergroupResultBean();

		try {
			objcustomergroupResultBean.setLcustomergroupBean(customergroupservice.getCustomerList());

			objcustomergroupResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objcustomergroupResultBean;
	}
	
	

	
	@RequestMapping("/grouplist")
	public @ResponseBody customergroupResultBean grouplist() throws CustomException {
		customergroupResultBean objcustomergroupResultBean = new customergroupResultBean();

		try {
			objcustomergroupResultBean.setLsectorgroupBean(customergroupservice.grouplist());

			objcustomergroupResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objcustomergroupResultBean;
	}
	
	
	// Populate main table list
	@RequestMapping("/sectorList")
	public @ResponseBody customergroupResultBean SectorList() throws CustomException {
		customergroupResultBean objcustomergroupResultBean = new customergroupResultBean();

		try {
			objcustomergroupResultBean.setLcustomergroupBean(customergroupservice.getSectorList());

			objcustomergroupResultBean.setSuccess(true);
		} catch (Exception e) {
		e.printStackTrace();
		}

		return objcustomergroupResultBean;
	}
	


	// Asset Delete
	@RequestMapping("/delete")
	public @ResponseBody boolean deleteCustomerGroup(@RequestBody String customergroupcode) throws Exception {
		boolean isDeleted = false;
		isDeleted = customergroupservice.deleteCustomerGroup(customergroupcode);
		return isDeleted;
	}
	
	@RequestMapping("/deletesector")
	public @ResponseBody boolean deleteSectorGroup(@RequestBody String customergroupcode) throws Exception {
		boolean isDeleted = false;
		isDeleted = customergroupservice.deleteSectorGroup(customergroupcode);
		return isDeleted;
	}

	// Asset Edit
	@RequestMapping(value = "/edit")
	public @ResponseBody customergroupResultBean editCustomerGroup(@RequestBody String customergroupcode) throws Exception {
		try {
			return customergroupservice.editCustomerGroup(customergroupcode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
	}
	
	@RequestMapping(value = "/editsector")
	public @ResponseBody customergroupResultBean editsectorGroup(@RequestBody String customergroupcode) throws Exception {
		try {
			return customergroupservice.editsectorGroup(customergroupcode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
	}

	// Asset Update
	@RequestMapping(value = "/update")
	public @ResponseBody boolean updateCustomerGroup(@RequestBody customergroupResultBean objcustomergroupBean) throws CustomException {
		boolean isSuccess = false;
		customergroupResultBean objcustomergroupResultBean = new customergroupResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			isSuccess = customergroupservice.updateCustomerGroup(objcustomergroupBean, userId);
			if (isSuccess) {
				int offset = 0;
				int limit = 0;
				objcustomergroupResultBean.setLcustomergroupBean(customergroupservice.getCustomerList());
				objcustomergroupResultBean.setSuccess(true);
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}
		return isSuccess;
	}
	
	@RequestMapping(value = "/updatesector")
	public @ResponseBody boolean updatesectorGroup(@RequestBody customergroupResultBean objcustomergroupBean) throws CustomException {
		boolean isSuccess = false;
		customergroupResultBean objcustomergroupResultBean = new customergroupResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			isSuccess = customergroupservice.updatesectorGroup(objcustomergroupBean, userId);
			if (isSuccess) {
				int offset = 0;
				int limit = 0;
				objcustomergroupResultBean.setLcustomergroupBean(customergroupservice.getSectorList());
				objcustomergroupResultBean.setSuccess(true);
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}
		return isSuccess;
	}

}
