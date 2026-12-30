package com.feedertech.finance.tax.vesselreturn.freighttax;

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

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/freighttax")
public class FreightTaxController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(FreightTaxController.class);

	@Autowired
	FreightTaxService freightTaxService;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@RequestMapping("/list")
	public @ResponseBody List<FreightTaxBean> getTdsTaxList() throws CustomException {
		List<FreightTaxBean> tdsNatureBeanList = new ArrayList<FreightTaxBean>();
		try {
			tdsNatureBeanList = freightTaxService.getFreightTaxList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0262", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return tdsNatureBeanList;

	}

	@RequestMapping("/getDropDown")
	public @ResponseBody FreightTaxResultBean getDropDownList() throws CustomException {
		FreightTaxResultBean tdsNatureResultBean = null;
		try {
			tdsNatureResultBean = freightTaxService.getDropDownList();
			tdsNatureResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return tdsNatureResultBean;
	}

	@RequestMapping("/getVoyage")
	public @ResponseBody List<FreightTaxBean> getVoyageList(@RequestBody String vesselCode) throws CustomException {
		List<FreightTaxBean> vesselList = new ArrayList<FreightTaxBean>();

		try {
			vesselList = freightTaxService.getVoyageList(vesselCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselList;
	}

	@RequestMapping("/port")
	public @ResponseBody List<FreightTaxBean> getPortList(@RequestBody String voyage) throws CustomException {
		List<FreightTaxBean> portList = new ArrayList<FreightTaxBean>();

		try {
			portList = freightTaxService.getPortList(voyage);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return portList;
	}

	@RequestMapping("/getVesselDate")
	public @ResponseBody FreightTaxBean getVesselDate(@RequestBody FreightTaxBean freightTaxBeanObj) throws CustomException {
		FreightTaxBean freightTaxBean = null;
		try {
			freightTaxBean = freightTaxService.getDates(freightTaxBeanObj);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return freightTaxBean;
	}

	@RequestMapping("/getTdsNature")
	public @ResponseBody FreightTaxResultBean getTdsNatureList(@RequestParam("vendorCode") String vendorCode) throws CustomException {
		FreightTaxResultBean tdsNatureResultBean = null;
		try {
			tdsNatureResultBean = freightTaxService.getTdsNatureList(vendorCode);
			tdsNatureResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return tdsNatureResultBean;
	}

	@RequestMapping("/getTdsNatureData")
	public @ResponseBody FreightTaxBean getTdsNatureList(@RequestParam("vendorCode") String vendorCode, @RequestParam("natureCode") String tdsNatureCode) throws CustomException {
		FreightTaxBean tdsTaxBean = null;
		try {
			tdsTaxBean = freightTaxService.getTdsNatureData(vendorCode, tdsNatureCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return tdsTaxBean;
	}

	@RequestMapping("/save")
	public @ResponseBody FreightTaxResultBean save(@RequestBody FreightTaxBean freightTaxBeanObj) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		FreightTaxResultBean freightTaxResultBean = new FreightTaxResultBean();
		try {
			freightTaxBeanObj.setUserId(userId);
			freightTaxResultBean.setSuccess(freightTaxService.save(freightTaxBeanObj));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return freightTaxResultBean;
	}

	@RequestMapping("/edit")
	public @ResponseBody FreightTaxBean edit(@RequestParam("freightTaxCode") String freightTaxCode) throws CustomException {
		FreightTaxBean freightTaxBean = null;
		try {
			freightTaxBean = freightTaxService.edit(freightTaxCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return freightTaxBean;

	}

	@RequestMapping("/update")
	public @ResponseBody FreightTaxResultBean update(@RequestBody FreightTaxBean tdsNatureBeanObj) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		FreightTaxResultBean tdsNatureResultBean = new FreightTaxResultBean();
		try {
			tdsNatureBeanObj.setUserId(userId);
			tdsNatureResultBean.setSuccess(freightTaxService.updateTds(tdsNatureBeanObj));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return tdsNatureResultBean;
	}

	@RequestMapping("/deleteFreightTax")
	public @ResponseBody FreightTaxResultBean deleteFreightTax(@RequestParam("freightTaxCode") String freightTaxCode) throws CustomException {
		FreightTaxResultBean freightTaxResultBean = new FreightTaxResultBean();
		try {
			freightTaxResultBean.setSuccess(freightTaxService.deleteFreightTax(freightTaxCode));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return freightTaxResultBean;
	}
}
