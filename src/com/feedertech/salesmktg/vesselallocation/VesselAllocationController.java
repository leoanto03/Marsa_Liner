package com.feedertech.salesmktg.vesselallocation;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.InvoiceController;

@Controller
@RequestMapping(value = "app/vesselallocation")
public class VesselAllocationController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(InvoiceController.class);

	@Autowired
	private VesselAllocationService vesselAllocationService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/vessel")
	public @ResponseBody VesselAllocationResultBean getVessel(String formCode) throws CustomException {
		VesselAllocationResultBean objBean = new VesselAllocationResultBean();

		try {
			objBean = vesselAllocationService.getvessel(formCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/voyage")
	public @ResponseBody VesselAllocationResultBean getvoyage(@RequestBody String vesselCode) throws CustomException {
		VesselAllocationResultBean objBean = new VesselAllocationResultBean();

		try {
			objBean = vesselAllocationService.getvoyage(vesselCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	// Getting List

	@RequestMapping("/list")
	public @ResponseBody VesselAllocationResultBean getVesselAllocationList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException, InterruptedException {
		VesselAllocationResultBean objVesselAllocationResultBean = new VesselAllocationResultBean();

		if (offset < 5000) {
			try {
				objVesselAllocationResultBean.setlVesselAllocationBean(vesselAllocationService.getVesselAllocationList(limit, offset));
				objVesselAllocationResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			} finally {
				try {
					Object beanLog = new Object();
					auditLogDao.auditLogForInsertList(new Object(), "F0142", "", "List");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
		}

		return objVesselAllocationResultBean;
	}

	@RequestMapping("/slot")
	public @ResponseBody VesselAllocationResultBean getSlot() throws CustomException {
		VesselAllocationResultBean objBean = new VesselAllocationResultBean();

		try {
			objBean = vesselAllocationService.getSlot();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/port")
	public @ResponseBody VesselAllocationResultBean getPort(@RequestBody() String charterTermsVoyage) throws CustomException {
		VesselAllocationResultBean objBean = new VesselAllocationResultBean();

		try {
			objBean = vesselAllocationService.getPort(charterTermsVoyage);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody boolean addVesselAllocation(@RequestBody VesselAllocationDetailBean objVesselAllocationDTO) throws CustomException {
		boolean isSuccess = false;
		VesselAllocationResultBean objVesselAllocationResultBean = new VesselAllocationResultBean();
		try {

			isSuccess = vesselAllocationService.insertVesselAllocation(objVesselAllocationDTO);
			objVesselAllocationResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/getVesselAllocationEditList")
	public @ResponseBody VesselAllocationDetailBean getVesselAllocationEditList(@RequestParam("charterTermsVoyage") String charterTermsVoyage)
			throws CustomException {
		VesselAllocationDetailBean objDetailBean = new VesselAllocationDetailBean();
		objDetailBean = vesselAllocationService.getVesselAllocationEditList(charterTermsVoyage);
		return objDetailBean;
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody boolean updateVesselAllocation(@RequestBody VesselAllocationDetailBean objVesselAllocationDTO) throws CustomException {
		boolean isSuccess = false;
		VesselAllocationResultBean objVesselAllocationResultBean = new VesselAllocationResultBean();
		try {

			isSuccess = vesselAllocationService.updateVesselAllocation(objVesselAllocationDTO);
			objVesselAllocationResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteVesselAllocation(@RequestBody String charterTermsVoyage) throws Exception {
		boolean isDeleted = false;
		isDeleted = vesselAllocationService.deleteVesselAllocation(charterTermsVoyage);
		return isDeleted;
	}

}