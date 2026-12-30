package com.feedertech.master.sector;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/vesselSector")
public class VesselSectorController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselSectorController.class);

	@Autowired
	private VesselSectorService vesselSectorService;

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody boolean addVesselSector(@RequestBody VesselSectorBean objVesselSectorDTOBean) throws CustomException {
		boolean isSuccess = false;
		try {
			System.out.println("It COmes");
			isSuccess = vesselSectorService.addVesselSector(objVesselSectorDTOBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return isSuccess;
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody boolean updateVesselSector(@RequestBody VesselSectorBean objVesselSectorDTOBean) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = vesselSectorService.updateVesselSector(objVesselSectorDTOBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}
		return isSuccess;
	}

	@RequestMapping("/edit/{serviceId}")
	public @ResponseBody VesselSectorBean editVesselValues(@PathVariable("serviceId") String serviceId) throws CustomException {
		VesselSectorBean vesselsectorList = new VesselSectorBean();
		try {
			vesselsectorList = vesselSectorService.getVesselValues(serviceId);
			vesselsectorList.setIsEdit(true);
		} catch (Exception e) {
			vesselsectorList.setIsEdit(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return vesselsectorList;
	}

	@RequestMapping("/list")
	public @ResponseBody VesselSectorResultBean getVesselSectorList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException, InterruptedException {
		VesselSectorResultBean objVesselSectorResultBean = new VesselSectorResultBean();

		if (offset < 5000) {
			try {
				objVesselSectorResultBean.setlVesselSectorBean(vesselSectorService.getVesselSectorList(limit, offset));
				objVesselSectorResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objVesselSectorResultBean;
	}

	@RequestMapping("/getSector")
	public @ResponseBody VesselSectorResultBean getSector() throws CustomException {
		VesselSectorResultBean VesselSectorResultBean = new VesselSectorResultBean();
		List<SelectivityBean> sectorList = new ArrayList<SelectivityBean>();

		try {

			sectorList = vesselSectorService.getSector();
			VesselSectorResultBean.setSectorList(sectorList);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return VesselSectorResultBean;
	}

	@RequestMapping("/getVessel")
	public @ResponseBody VesselSectorResultBean getVessel() throws CustomException {
		VesselSectorResultBean VesselSectorResultBean = new VesselSectorResultBean();
		List<SelectivityBean> vesselList = new ArrayList<SelectivityBean>();
		try {
			vesselList = vesselSectorService.getVessel();
			VesselSectorResultBean.setVesselList(vesselList);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return VesselSectorResultBean;
	}

	@RequestMapping("/getCapacity")
	public @ResponseBody VesselSectorResultBean getCapacity(@RequestBody String vesselCode) throws CustomException {
		VesselSectorResultBean VesselSectorResultBean = new VesselSectorResultBean();
		List<SelectivityBean> capacityList = new ArrayList<SelectivityBean>();
		try {
			capacityList = vesselSectorService.getCapacity(vesselCode);
			VesselSectorResultBean.setCapacityList(capacityList);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return VesselSectorResultBean;
	}

	@RequestMapping("/getSlotAccount")
	public @ResponseBody VesselSectorResultBean getSlotAccount() throws CustomException {
		VesselSectorResultBean objBean = null;
		try {
			objBean = vesselSectorService.getSlotAccount();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getCustomer")
	public @ResponseBody VesselSectorResultBean getCustomer() throws CustomException {
		VesselSectorResultBean objBean = new VesselSectorResultBean();
		List<VesselSectorBean> customerList = new ArrayList<VesselSectorBean>();
		try {
			objBean = vesselSectorService.getCustomer();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/getPol")
	public @ResponseBody VesselSectorResultBean getPol() throws CustomException {
		VesselSectorResultBean VesselSectorResultBean = new VesselSectorResultBean();
		List<SelectivityBean> polList = new ArrayList<SelectivityBean>();
		try {
			polList = vesselSectorService.getPol();
			VesselSectorResultBean.setPolList(polList);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return VesselSectorResultBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteVesselSector(@RequestBody String serviceId) throws Exception {
		boolean isDeleted = false;
		isDeleted = vesselSectorService.deleteVesselSector(serviceId);
		return isDeleted;
	}

}
