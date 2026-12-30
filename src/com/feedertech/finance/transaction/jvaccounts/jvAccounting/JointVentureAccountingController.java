package com.feedertech.finance.transaction.jvaccounts.jvAccounting;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceController;

@RestController
@RequestMapping(value = "app/jvAccount")
public class JointVentureAccountingController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(GeneralInvoiceController.class);

	@Autowired
	JointVentureAccountingService objJointVentureAccountingService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public JointVentureAccountingResultBean getJVAccountingList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {
		JointVentureAccountingResultBean objJointVentureAccountingResultBean = new JointVentureAccountingResultBean();
		objJointVentureAccountingResultBean.setlJVAccountingList(objJointVentureAccountingService.getJVAccountsList(limit, offset));
		objJointVentureAccountingResultBean.setSuccess(true);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F0214", "", "LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return objJointVentureAccountingResultBean;
	}

	@RequestMapping("/getVoyageList")
	public List<JointVentureAccountingBean> getVoyageList(@RequestParam("VesselCode") String sVesselCode) throws CustomException {
		List<JointVentureAccountingBean> lVoyageList = new ArrayList<JointVentureAccountingBean>();

		try {
			lVoyageList = objJointVentureAccountingService.getVoyageList(sVesselCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lVoyageList;
	}

	@RequestMapping("/getVesselList")
	public List<JointVentureAccountingBean> getVesselList() throws CustomException {
		List<JointVentureAccountingBean> lVesselList = new ArrayList<JointVentureAccountingBean>();

		try {
			lVesselList = objJointVentureAccountingService.getVesselList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lVesselList;
	}

	@RequestMapping("/getPartnerList")
	public List<JointVentureAccountingBean> getPartnerList(@RequestParam("VesselCode") String sVesselCode) throws CustomException {
		List<JointVentureAccountingBean> lPartnerList = new ArrayList<JointVentureAccountingBean>();

		try {
			lPartnerList = objJointVentureAccountingService.getPartnerList(sVesselCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lPartnerList;
	}

	@RequestMapping("/getJVAgreementList")
	public List<JointVentureAccountingBean> getJVAgreementList(@RequestParam("VesselCode") String sVesselCode, @RequestParam("PartnerCode") String sPartnerCode) throws CustomException {
		List<JointVentureAccountingBean> lJvAgreementList = new ArrayList<JointVentureAccountingBean>();

		try {
			lJvAgreementList = objJointVentureAccountingService.getJVAgreementList(sVesselCode, sPartnerCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lJvAgreementList;
	}

	@RequestMapping("/getCurrencyList")
	public List<JointVentureAccountingBean> getCurrencyList() throws CustomException {
		List<JointVentureAccountingBean> lCurrencyList = new ArrayList<JointVentureAccountingBean>();

		try {
			lCurrencyList = objJointVentureAccountingService.getCurrencyList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCurrencyList;
	}

	@RequestMapping("/getVesselOperatorList")
	public List<JointVentureAccountingBean> getVesselOperatorList() throws CustomException {
		List<JointVentureAccountingBean> lVesselOperatorList = new ArrayList<JointVentureAccountingBean>();

		try {
			lVesselOperatorList = objJointVentureAccountingService.getVesselOperatorList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lVesselOperatorList;
	}

	@RequestMapping("/getJVAgreementDetail")
	public List<JointVentureAccountingBean> getJVAgreementDetail(@RequestParam("AgreementNo") String sAgreementNo) throws CustomException {
		List<JointVentureAccountingBean> lAgreementDetailList = new ArrayList<JointVentureAccountingBean>();

		try {
			lAgreementDetailList = objJointVentureAccountingService.getJVAgreementDetail(sAgreementNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lAgreementDetailList;
	}

	@RequestMapping("/getPortList")
	public List<JointVentureAccountingBean> getPortList(@RequestParam("voyageCode") String svoyageCode) throws CustomException {
		List<JointVentureAccountingBean> lPortList = new ArrayList<JointVentureAccountingBean>();

		try {
			lPortList = objJointVentureAccountingService.getPortList(svoyageCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lPortList;
	}

	@RequestMapping("/getSlotList")
	public List<JointVentureAccountingBean> getSlotList() throws CustomException {
		List<JointVentureAccountingBean> lPortList = new ArrayList<JointVentureAccountingBean>();

		try {
			lPortList = objJointVentureAccountingService.getSlotList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lPortList;
	}

	@RequestMapping("/getPoolQuoteList")
	public List<JointVentureAccountingBean> getPoolQuoteList(@RequestBody JointVentureAccountingBean objJointVentureAccountingBean) throws CustomException {
		List<JointVentureAccountingBean> lPoolQuoteList = new ArrayList<JointVentureAccountingBean>();

		try {
			lPoolQuoteList = objJointVentureAccountingService.getPoolQuoteList(objJointVentureAccountingBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lPoolQuoteList;
	}

	@RequestMapping("/getSectorCode")
	public List<JointVentureAccountingBean> getSectorCode(@RequestParam("voyageCode") String svoyageCode) throws CustomException {
		List<JointVentureAccountingBean> lSectorList = new ArrayList<JointVentureAccountingBean>();

		try {
			lSectorList = objJointVentureAccountingService.getSectorList(svoyageCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSectorList;
	}

	@RequestMapping("/getPoolingMatrixRate")
	public List<JointVentureAccountingBean> getPoolingMatrixRate(@RequestBody JointVentureAccountingBean objJointVentureAccountingBean) throws CustomException {
		List<JointVentureAccountingBean> lPoolRateQuoteList = new ArrayList<JointVentureAccountingBean>();

		try {
			lPoolRateQuoteList = objJointVentureAccountingService.getPoolingMatrixRate(objJointVentureAccountingBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lPoolRateQuoteList;
	}

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public boolean saveJVAccounting(@RequestBody JointVentureAccountingBean objJointVentureAccountingBean) throws CustomException {

		boolean isSuccess = false;
		try {
			isSuccess = objJointVentureAccountingService.saveJVAccounting(objJointVentureAccountingBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public boolean updateJVAccounting(@RequestBody JointVentureAccountingBean objJointVentureAccountingBean) throws CustomException {

		boolean isSuccess = false;
		try {
			isSuccess = objJointVentureAccountingService.updateJVAccounting(objJointVentureAccountingBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/getJvAccountDetail")
	public JointVentureAccountingBean getJvAccountDetail(@RequestParam("JvAccountNo") String sJvAccountNo) throws CustomException {
		JointVentureAccountingBean objJointVentureAccountingBean = new JointVentureAccountingBean();

		try {
			objJointVentureAccountingBean = objJointVentureAccountingService.getJvAccountDetail(sJvAccountNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objJointVentureAccountingBean;
	}

	@RequestMapping(value = "/delete")
	public boolean deleteJVAccounting(@RequestParam("JvAccountCode") String sJvAccountNo) throws CustomException {

		boolean isSuccess = false;
		try {
			isSuccess = objJointVentureAccountingService.deleteJVAccounting(sJvAccountNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/getJvAccountDetailforEdit")
	public JointVentureAccountingBean getJvAccountDetailforEdit(@RequestParam("JvAccountNo") String sJvAccountNo) throws CustomException {
		JointVentureAccountingBean objJointVentureAccountingBean = new JointVentureAccountingBean();

		try {
			objJointVentureAccountingBean = objJointVentureAccountingService.getJvAccountDetailforEdit(sJvAccountNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objJointVentureAccountingBean;
	}
}
