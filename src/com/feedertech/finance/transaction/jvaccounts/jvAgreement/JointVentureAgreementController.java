package com.feedertech.finance.transaction.jvaccounts.jvAgreement;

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
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/jvAgreement")
public class JointVentureAgreementController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(JointVentureAgreementController.class);

	@Autowired
	private JointVentureAgreementService objJVAgreementService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/jvalist")
	public @ResponseBody JointVentureAgreementResultBean getJointVentureAgreementHdrList(@RequestParam("limit") int limit,
			@RequestParam("offset") int offset) throws CustomException {
		JointVentureAgreementResultBean objJointVentureAgreementResultBean = new JointVentureAgreementResultBean();
		try {

			objJointVentureAgreementResultBean.setlJointVentureAgreementBean(objJVAgreementService.getJointVentureAgreementHdrList(limit, offset));
			objJointVentureAgreementResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0211", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objJointVentureAgreementResultBean;
	}

	@RequestMapping("/getJVPartnerList")
	public @ResponseBody List<JointVentureAgreementBean> getJVPartnerList() throws CustomException {
		List<JointVentureAgreementBean> lList = null;
		try {
			lList = objJVAgreementService.getJVPartnerList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return lList;
	}

	@RequestMapping(value = "/getVesselList")
	public @ResponseBody List<JointVentureAgreementBean> getVesselList() throws CustomException {
		List<JointVentureAgreementBean> lList = null;

		try {
			lList = objJVAgreementService.getVesselList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return lList;
	}

	@RequestMapping(value = "/getVoyageList")
	public @ResponseBody List<SelectivityBean> getVoyageList(@RequestParam("vessel_code") String vesselCode) throws CustomException {
		List<SelectivityBean> lList = null;

		try {
			lList = objJVAgreementService.getVoyageList(vesselCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return lList;
	}

	@RequestMapping("/getContainer")
	public @ResponseBody List getContainer() throws CustomException {
		List lContainer = new ArrayList();

		try {
			lContainer = objJVAgreementService.getContainer();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lContainer;
	}

	@RequestMapping("/save")
	public @ResponseBody JointVentureAgreementResultBean saveJVAgreeData(@RequestBody JointVentureAgreementBean objJointVentureAgreementBean)
			throws CustomException {
		JointVentureAgreementResultBean objJointVentureResultBean = new JointVentureAgreementResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		System.out.println("userId:::::::::creditNote::::::::::::::::::::::::::::::" + userId);
		try {
			objJointVentureResultBean.setlJointVentureAgreementBean(objJVAgreementService.saveJVAgreeData(objJointVentureAgreementBean, userId));
			objJointVentureResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objJointVentureResultBean;
	}

	@RequestMapping("/getJvAgreementDetailViewDatas")
	public @ResponseBody JointVentureAgreementBean getJointVentureAgreementHdrList(@RequestParam("jvAgreementNo") String jvAgreementNo)
			throws CustomException {
		JointVentureAgreementBean objJointVentureAgreementBean = new JointVentureAgreementBean();
		try {

			objJointVentureAgreementBean = objJVAgreementService.getJointVentureAgreementViewDatas(jvAgreementNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objJointVentureAgreementBean;
	}
}
