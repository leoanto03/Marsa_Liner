package com.feedertech.finance.transaction.jvaccounts.swapAccounting;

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

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/jvSwapAcc")
public class JVSwapAccountingController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(JVSwapAccountingController.class);

	@Autowired
	private JVSwapAccountingService objSwapAccountingService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/swaplist")
	public @ResponseBody
	JVSwapAccountingResultBean getJVSwapAccountingHdrList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException {
		JVSwapAccountingResultBean objJVSwapAccountingResultBean = new JVSwapAccountingResultBean();
		try {

			objJVSwapAccountingResultBean.setSwapMasterList(objSwapAccountingService.getJVSwapAccountingHdrList(limit, offset));
			objJVSwapAccountingResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0215", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objJVSwapAccountingResultBean;
	}

	@RequestMapping("/getCustomerList")
	public @ResponseBody
	List<JVSwapAccountingBean> getCustomerList() throws CustomException {
		List<JVSwapAccountingBean> alJVSwapAccountingBean = new ArrayList<>();
		try {

			alJVSwapAccountingBean = objSwapAccountingService.getCustomerList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return alJVSwapAccountingBean;
	}

	@RequestMapping("/getVoyageList")
	public @ResponseBody
	List<JVSwapAccountingBean> getVoyageList() throws CustomException {
		List<JVSwapAccountingBean> alJVSwapAccountingBean = new ArrayList<>();
		try {

			alJVSwapAccountingBean = objSwapAccountingService.getVoyageList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return alJVSwapAccountingBean;
	}

	@RequestMapping("/getSwapVoyageList")
	public @ResponseBody
	List<JVSwapAccountingBean> getSwapVoyageList() throws CustomException {
		List<JVSwapAccountingBean> alJVSwapAccountingBean = new ArrayList<>();
		try {

			alJVSwapAccountingBean = objSwapAccountingService.getSwapVoyageList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return alJVSwapAccountingBean;
	}

	@RequestMapping("/getSwapPortList")
	public @ResponseBody
	List<JVSwapAccountingBean> getSwapPortList() throws CustomException {
		List<JVSwapAccountingBean> alJVSwapAccountingBean = new ArrayList<>();
		try {

			alJVSwapAccountingBean = objSwapAccountingService.getSwapPortList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return alJVSwapAccountingBean;
	}

	@RequestMapping("/getSwapSlotList")
	public @ResponseBody
	List<JVSwapAccountingBean> getSwapSlotList() throws CustomException {
		List<JVSwapAccountingBean> alJVSwapAccountingBean = new ArrayList<>();
		try {

			alJVSwapAccountingBean = objSwapAccountingService.getSwapSlotList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return alJVSwapAccountingBean;
	}

	@RequestMapping("/getBlNoList")
	public @ResponseBody
	List<JVSwapAccountingBean> getBlNoList(@RequestParam(value = "customerCode", required = false) String customer, @RequestParam(value = "voyage", required = false) String voyage, @RequestParam(value = "pol", required = false) String pol, @RequestParam(value = "pod", required = false) String pod, @RequestParam(value = "slot", required = false) String slot) throws CustomException {
		List<JVSwapAccountingBean> alJVSwapAccountingBean = new ArrayList<>();
		try {

			alJVSwapAccountingBean = objSwapAccountingService.getBlNoList(customer, voyage, pol, pod, slot);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return alJVSwapAccountingBean;
	}

	@RequestMapping("/getVolumeAndWeight")
	public @ResponseBody
	List<JVSwapAccountingDetailBean> getVolumeAndWeight(@RequestParam("ssfVoyage") String ssfVoyage, @RequestParam("swapVoyage") String swapVoyage, @RequestParam("pol") String pol, @RequestParam("pod") String pod, @RequestParam("slotCode") String slot, @RequestParam("swapDeclaration") String swapDec) throws CustomException {
		List<JVSwapAccountingDetailBean> alJVSwapAccountingBean = new ArrayList<>();
		try {

			alJVSwapAccountingBean = objSwapAccountingService.getVolumeAndWeight(ssfVoyage, swapVoyage, pol, pod, slot, swapDec);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return alJVSwapAccountingBean;
	}

	@RequestMapping("/getActualWeight")
	public @ResponseBody
	List<JVSwapAccountingDetailBean> getActualWeight(@RequestParam("blCode") String blCode, @RequestParam("swapType") String swapType, @RequestParam("voyage") String voyage, @RequestParam("exRate") float exRate, @RequestParam("pol") String pol, @RequestParam("pod") String pod, @RequestParam("slot") String slot, @RequestParam("swapVoyage") String swapVoyage, @RequestParam("volume") int volume, @RequestParam("weight") int weight) throws CustomException {
		List<JVSwapAccountingDetailBean> alJVSwapAccountingBean = new ArrayList<>();
		try {

			alJVSwapAccountingBean = objSwapAccountingService.getActualWeight(blCode, swapType, voyage, exRate, pol, pod, slot, swapVoyage, volume, weight);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return alJVSwapAccountingBean;
	}

	@RequestMapping("/save")
	public @ResponseBody
	boolean saveSwapAcct(@RequestBody JVSwapAccountingBean swapAccountingBean) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = objSwapAccountingService.saveSwapAcct(swapAccountingBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/update")
	public @ResponseBody
	boolean updateSwapAcct(@RequestBody JVSwapAccountingBean swapAccountingBean) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = objSwapAccountingService.updateSwapAcct(swapAccountingBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/getSwapDataForEdit")
	public @ResponseBody
	JVSwapAccountingBean getSwapDataForEdit(@RequestParam("swapCode") String swapCode) throws CustomException {
		JVSwapAccountingBean jvSwapAccountingBean = new JVSwapAccountingBean();
		try {
			jvSwapAccountingBean = objSwapAccountingService.getSwapDataForEdit(swapCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return jvSwapAccountingBean;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody boolean deleteQuotation(@RequestBody String swapNo) throws CustomException {
		boolean delete = false;
		try {
			objSwapAccountingService.delete(swapNo);
			delete = true;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return delete;

	}

}
