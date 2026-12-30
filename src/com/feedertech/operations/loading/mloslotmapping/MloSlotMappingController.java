package com.feedertech.operations.loading.mloslotmapping;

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

import com.feedertech.common.model.Mlo;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/mloslotmapping")
public class MloSlotMappingController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(MloSlotMappingController.class);

	@Autowired
	private MloSlotMappingService mloSlotMappingService;

	@RequestMapping(value = "/getMloList")
	public @ResponseBody LoadingResultBean getMloList() throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			System.out.println("user port in  cust slot mapping::" + userDetails.getUserPortStr());
			List<Mlo> mloList = mloSlotMappingService.getMloShortNameList();
			List<String> portIsoCodeList = mloSlotMappingService.getPortIsoCodeList(userDetails.isAgent(), userDetails.getUserPortStr());
			List<Mlo> slotList = mloSlotMappingService.getSlotList();
			LoadingResultBean loadingResultBean = new LoadingResultBean();
			loadingResultBean.setSlotList(slotList);
			loadingResultBean.setMloList(mloList);
			loadingResultBean.setPortIsoCodeList(portIsoCodeList);
			return loadingResultBean;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

	}

	@RequestMapping(value = "/getMloSlotMappingList")
	public @ResponseBody LoadingResultBean getMloSlotMappingList(@RequestParam(value = "mloCode") String mloCode,
			@RequestParam(value = "slotCode") String slotCode) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			List<MloSlotMapping> mloList = mloSlotMappingService.getMloSlotMappingList(mloCode, slotCode);
			List<String> portIsoCodeList = mloSlotMappingService.getPortIsoCodeList(userDetails.isAgent(), userDetails.getUserPortStr());
			LoadingResultBean loadingResultBean = new LoadingResultBean();
			loadingResultBean.setMloSlotMappingList(mloList);
			loadingResultBean.setPortIsoCodeList(portIsoCodeList);
			return loadingResultBean;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

	}

	@RequestMapping(value = "/saveMloSlotMapping")
	public @ResponseBody LoadingResultBean insertMloSlotMapping(@RequestBody LoadingResultBean loadingResultBean) throws Exception {
		LoadingResultBean resultBean = new LoadingResultBean();
		try {
			resultBean = mloSlotMappingService.insertMloSlotMapping(loadingResultBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}

	@RequestMapping(value = "/getMloSlotMapByPortIsoCode")
	public @ResponseBody LoadingResultBean getMloSlotMappingListByPortIsoCode(@RequestParam(value = "portIsoCode") String portIsoCode)
			throws Exception {
		try {
			List<MloSlotMapping> mloList = mloSlotMappingService.getMloSlotMapByPortIsoCode(portIsoCode);

			LoadingResultBean loadingResultBean = new LoadingResultBean();
			loadingResultBean.setMloSlotMappingList(mloList);
			return loadingResultBean;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

	}

	@RequestMapping(value = "/deleteMloSlotMapping")
	public @ResponseBody LoadingResultBean deletMloSlotMapping(@RequestParam(value = "portIsoCode") String portIsoCode) throws Exception {
		LoadingResultBean resultBean = new LoadingResultBean();
		try {
			resultBean = mloSlotMappingService.deleteMloSlotMapping(portIsoCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}
}
