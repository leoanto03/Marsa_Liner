package com.feedertech.master.vessel;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/vesselMaster")
public class VesselMasterController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselMasterController.class);

	@Autowired
	private VesselMasterService vesselMasterService;

	// @Autowired
	// private RedisTemplate<String, VesselMasterBean> redisTemplate;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value = "/add")
	public @ResponseBody boolean addVesselMaster(@RequestBody VesselMasterBean objVesselSectorBean) throws Exception {
		boolean isAdded = false;
		VesselMasterResultBean objVesselMasterResultBean = new VesselMasterResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String formCode = "F0046";
		try {
			isAdded = vesselMasterService.addVesselMaster(objVesselSectorBean, userId);

			if (isAdded) {
				try {
					int offset = 0;
					int limit = 0;
					objVesselMasterResultBean.setlVesselMasterBean(vesselMasterService.getVesselMasterList(limit, offset, formCode));
					objVesselMasterResultBean.setSuccess(true);
				} catch (Exception e) {
					//LOGGER.error("Error", e);
				}
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);

		}
		return isAdded;
	}

	@RequestMapping(value = "/editDraft")
	public @ResponseBody VesselMasterBean editVesselMasterDraft(@RequestBody String vesAppId, HttpServletRequest request) throws CustomException {
		VesselMasterBean objVesselMasterBean = new VesselMasterBean();
		try {
			objVesselMasterBean = vesselMasterService.editVesselMasterDraft(vesAppId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objVesselMasterBean;
	}

	@RequestMapping(value = "/edit")
	public @ResponseBody VesselMasterBean editVesselMaster(@RequestBody String vesselCode, HttpServletRequest request) throws CustomException {
		VesselMasterBean objVesselMasterBean = new VesselMasterBean();
		try {
			objVesselMasterBean = vesselMasterService.editVesselMaster(vesselCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objVesselMasterBean;
	}

	@RequestMapping(value = "/update")
	public @ResponseBody VesselMasterResultBean updateVesselMaster(@RequestBody VesselMasterBean objVesselMasterBean) throws CustomException {
		boolean isSuccess = false;
		VesselMasterResultBean objVesselMasterResultBean = new VesselMasterResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		int offset = 0, limit = 0;
		String formCode = "F0046";
		try {
//			System.out.println(objVesselMasterBean);
			objVesselMasterResultBean = vesselMasterService.updateVesselMaster(objVesselMasterBean, userId);
			if (objVesselMasterResultBean.isSuccess()) {

				objVesselMasterResultBean.setlVesselMasterBean(vesselMasterService.getVesselMasterList(limit, offset, formCode));
				objVesselMasterResultBean.setSuccess(true);
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		// return "redirect://vessel/vesselSector";
		return objVesselMasterResultBean;
	}

	@RequestMapping("/getTypeList")
	public @ResponseBody VesselMasterResultBean getTypeList(@RequestBody String vesselCode,HttpServletRequest request) throws CustomException {

		VesselMasterResultBean objVesselMasterResultBean = new VesselMasterResultBean();
			try {
				objVesselMasterResultBean.setVesselTypeList(vesselMasterService.getTypeList(vesselCode));
				objVesselMasterResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		return objVesselMasterResultBean;
	}
	
	@RequestMapping("/list")
	public @ResponseBody VesselMasterResultBean getVesselMasterList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode, HttpServletRequest request) throws CustomException {
		VesselMasterBean bean22 = new VesselMasterBean();
		bean22.setCompany(true);
		bean22.setCraneCapacity(100);
		bean22.setCreatedBy("fdsfsfsdf");
		bean22.setDeck("deck" + 111);

		String dd = request.getSession().getId() + VesselMasterBean.class;
		// redisTemplate.opsForValue().set(dd, bean22);

		VesselMasterResultBean objVesselMasterResultBean = new VesselMasterResultBean();
		if (offset < 5000) {
			try {
				objVesselMasterResultBean.setlVesselMasterBean(vesselMasterService.getVesselMasterList(limit, offset, formCode));
				objVesselMasterResultBean.setlVesselMasterBeanExcel(vesselMasterService.getVesselMasterExcelList(limit, offset, formCode));
				objVesselMasterResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objVesselMasterResultBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody VesselMasterResultBean deleteVesselMaster(@RequestParam("vesselCode") String vesselCode, @RequestParam("vesAppId") int vesAppId)
			throws Exception {
		VesselMasterResultBean vesselMasterResultBean = new VesselMasterResultBean();
		vesselMasterResultBean = vesselMasterService.deleteVesselMaster(vesselCode, vesAppId);
		return vesselMasterResultBean;
	}

	@RequestMapping("/getOwner")
	public @ResponseBody VesselMasterResultBean getOwner() throws CustomException {
		VesselMasterResultBean vesselMasterResultBean = new VesselMasterResultBean();
		List<SelectivityBean> vesselList = new ArrayList<>();
		try {
			vesselList = vesselMasterService.getOwner();
			vesselMasterResultBean.setOwnerList(vesselList);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return vesselMasterResultBean;
	}

	@RequestMapping("/getVessel")
	public @ResponseBody List getVessel() throws CustomException {
		List sVessel = new ArrayList();

		try {
			sVessel = vesselMasterService.getVessel();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sVessel;
	}

	// excel
	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody VesselMasterResultBean exportExcel(@RequestBody VesselMasterResultBean objWholeData, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		VesselMasterResultBean reportBuilderResultBean = new VesselMasterResultBean();
		try {
			vesselMasterService.excellexport(objWholeData, ConfigurationProps.exportFilesPath, null);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
	
	@RequestMapping("/checkVesselExist")
	public @ResponseBody VesselMasterResultBean checkCustomerExist(@RequestBody VesselMasterBean vesselMasterBean) throws Exception {
		VesselMasterResultBean vesselMasterResultBean = new VesselMasterResultBean();
		try {
			vesselMasterResultBean = vesselMasterService.checkCodeName(vesselMasterBean);
			//vesselMasterResultBean.setIsExists(isExist);
			vesselMasterResultBean.setSuccess(true);
		} catch (Exception e) {
			vesselMasterResultBean.setSuccess(false);
		}
		return vesselMasterResultBean;
	}
	
	@RequestMapping("/checkTypeofOperation")
	public @ResponseBody VesselMasterResultBean checkTypeofOperation(@RequestBody VesselMasterBean vesselMasterBean) throws Exception {
		VesselMasterResultBean vesselMasterResultBean = new VesselMasterResultBean();
		try {
			vesselMasterResultBean = vesselMasterService.checkTypeofOperation(vesselMasterBean);
			//vesselMasterResultBean.setIsExists(isExist);
			vesselMasterResultBean.setSuccess(true);
		} catch (Exception e) {
			vesselMasterResultBean.setSuccess(false);
		}
		return vesselMasterResultBean;
	}
	
	@RequestMapping("/vesseldeplist")
	public @ResponseBody VesselMasterResultBean vesseldeplist() throws CustomException {
		VesselMasterBean bean22 = new VesselMasterBean();	
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();


		VesselMasterResultBean objVesselMasterResultBean = new VesselMasterResultBean();
		
			try {
				objVesselMasterResultBean.setVesseldepList(vesselMasterService.getVesseldeplist());		
				objVesselMasterResultBean.setUserId(userDetails.getUserId());

				objVesselMasterResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			} finally {
				try {
					Object beanLog = new Object();
					auditLogDao.auditLogForInsertList(new Object(), "F3576", "", "List");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
		
		return objVesselMasterResultBean;
	}
	
	@RequestMapping("/getHistory")
	public @ResponseBody VesselMasterResultBean getTypeHistory(@RequestParam("vesselCode") String vesselCode) throws Exception {
		VesselMasterResultBean bean = new VesselMasterResultBean();
		bean.setSuccess(false);
		try {
			bean = vesselMasterService.getTypeHistory(vesselCode);
			bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
}
