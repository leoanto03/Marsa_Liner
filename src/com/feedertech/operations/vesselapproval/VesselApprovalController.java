package com.feedertech.operations.vesselapproval;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.model.CustomerMasterResultBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.master.vessel.VesselMasterService;

@Controller
@RequestMapping(value = "app/vesselapproval")
public class VesselApprovalController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselApprovalController.class);

	@Autowired
	private VesselApprovalService vesselApprovalService;

	@Autowired
	private VesselMasterService vesselMasterService;
	
	// Getting List
	@RequestMapping("/list")
	public @ResponseBody VesselApprovalResultBean getVesselApprovalList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws Exception {
		VesselApprovalResultBean objVesselApprovalResultBean = new VesselApprovalResultBean();

		if (offset < 5000) {
			try {
				objVesselApprovalResultBean.setLvesselApprovalBean(vesselApprovalService.getVesselApprovalList(limit, offset));
				objVesselApprovalResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}

		return objVesselApprovalResultBean;
	}

	
	
	
	// Getting Post Fixture List
	@RequestMapping("/postfixturelist")
	public @ResponseBody VesselApprovalResultBean getVesselApprovalPostList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,@RequestParam("type") String type)
			throws Exception {
		VesselApprovalResultBean objVesselApprovalResultBean = new VesselApprovalResultBean();

		if (offset < 5000) {
			try {
				objVesselApprovalResultBean.setLvesselApprovalBean(vesselApprovalService.getVesselApprovalPostList(limit, offset,type));
				objVesselApprovalResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}

		return objVesselApprovalResultBean;
	}

	@RequestMapping("/getvesselapproval/{vesselApprovalId}")
	public @ResponseBody VesselApprovalResultBean getVesselApproval(@PathVariable("vesselApprovalId") Long vesselApprovalId) throws Exception {
		VesselApprovalResultBean objVesselApprovalResultBean = new VesselApprovalResultBean();
		List<VACharterHireHDRBean>  alChBean = new ArrayList<>();
		List<VACharterHireStmtBean> lChStmtBean = new ArrayList<>();
		try {
			VesselMasterBean vesselMasterBean = vesselApprovalService.getVesselMasterBean(vesselApprovalId);
			objVesselApprovalResultBean.setVesselMasterBean(vesselMasterBean);
			// objVesselApprovalResultBean.setlVAInsuranceBean(vesselApprovalService.getVAInsuranceBeanList(vesselApprovalId));
			List<VACharterHireHDRBean> lCharterHireCodeList = vesselApprovalService.getVACharterHireCodes(vesselApprovalId);
			
			for(VACharterHireHDRBean objBean : lCharterHireCodeList){
				objVesselApprovalResultBean.setCharterHireHDRBean(vesselApprovalService.getCharterHireHDRBean(objBean.getCharterHireCode(),vesselApprovalId,objBean.getTabNo()));
				alChBean.add(objVesselApprovalResultBean.getCharterHireHDRBean());
				System.out.println("charter_hire_code::::::::::;"+objBean.getCharterHireCode());
				//objVesselApprovalResultBean.setObjCharterHireStmtBean(vesselApprovalService.getCharterHireStmtDynamicBean(objBean.getCharterHireCode()));
				//lChStmtBean.add(objVesselApprovalResultBean.getObjCharterHireStmtBean());
			}
			
			objVesselApprovalResultBean.setLvesselApprovalHDRBean(alChBean);
			//objVesselApprovalResultBean.setLvesselApprovalChartHireStmtBean(lChStmtBean);
			//objVesselApprovalResultBean.setCharterHireHDRBean(vesselApprovalService.getCharterHireHDRBean(vesselMasterBean.getCharterHireCode()));
			//objVesselApprovalResultBean.setCharterHireStmtBean(vesselApprovalService.getCharterHireStmtBean(vesselMasterBean.getCharterHireCode()));

			objVesselApprovalResultBean.setCurrencyList(vesselApprovalService.getCurrencyList());
			objVesselApprovalResultBean.setCharterList(vesselApprovalService.getCharterList());
			objVesselApprovalResultBean.setlAllocationTypeBean(CommonUtil.getAllocationTypeList());
			objVesselApprovalResultBean.setsDays(CommonUtil.getDaysListNew());
			objVesselApprovalResultBean.setsMonths(CommonUtil.getMonthsList5Years());
			objVesselApprovalResultBean.setPeriodTypes(CommonUtil.getPeriodTypes());
			objVesselApprovalResultBean.setInsuranceTypeList(CommonUtil.getInsuranceTypeList());
			objVesselApprovalResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVesselApprovalResultBean;
	}

	@RequestMapping("/getCharterNameList")
	public @ResponseBody VesselApprovalResultBean getCharterNameList() throws Exception {
		VesselApprovalResultBean objVesselApprovalResultBean = new VesselApprovalResultBean();
		try {

			objVesselApprovalResultBean.setCharterNameList(vesselApprovalService.getCharterNameList());
			objVesselApprovalResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVesselApprovalResultBean;
	}

	@RequestMapping("/savevesselmaster")
	public @ResponseBody VesselApprovalResultBean saveVesselMaster(@RequestBody VesselMasterBean objVesselMasterBean) throws Exception {
		VesselApprovalResultBean objVesselApprovalResultBean = new VesselApprovalResultBean();
		boolean isAdded = false;
		try {
			isAdded = vesselApprovalService.getVessel(objVesselMasterBean);
			if(isAdded==false ){
				boolean isSuccess = vesselApprovalService.updateVesselMasterBean(objVesselMasterBean);
				objVesselApprovalResultBean.setVesselMasterBean(vesselApprovalService.getVesselMasterBean(objVesselMasterBean.getVesselApprovalId()));
				objVesselApprovalResultBean.setSuccess(isSuccess);
			}else{
				objVesselApprovalResultBean.setSuccess(false);
				objVesselApprovalResultBean.setMessage("Vessel Could not be created! Found same vessel code available -" + objVesselMasterBean.getVesselCode() + " -Do you want to merge"  );
			}
			
		} catch (Exception e) {
			e.printStackTrace();			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVesselApprovalResultBean;
	}

 	@RequestMapping("/saveinsurancebean")
	public @ResponseBody VesselApprovalResultBean saveInsuranceBean(@RequestBody List<VAInsuranceBean> lInsuranceBean) throws Exception {
		VesselApprovalResultBean objVesselApprovalResultBean = new VesselApprovalResultBean();
		try {
			if (lInsuranceBean.size() > 0) {
				boolean isSuccess = vesselApprovalService.saveVAInsuranceBean(lInsuranceBean, lInsuranceBean.get(0).getVesselApprovalId(),lInsuranceBean.get(0).getTabNo());
				if (isSuccess) {
					objVesselApprovalResultBean.setlVAInsuranceBean(vesselApprovalService.getVAInsuranceBeanList(lInsuranceBean.get(0)
							.getVesselApprovalId(),lInsuranceBean.get(0).getTabNo()));
					objVesselApprovalResultBean.setSuccess(isSuccess);
				}
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVesselApprovalResultBean;
	} 

	@RequestMapping("/savecharterhirebean")
	public @ResponseBody VesselApprovalResultBean saveCharterHirebean(@RequestBody VACharterHireHDRBean charterHireHDRBean) throws Exception {
		VesselApprovalResultBean objVesselApprovalResultBean = new VesselApprovalResultBean();
		try {
			String charterHireCode = charterHireHDRBean.getCharterHireCode();

			String periodError = CharterHirePeriodValidator.validate(charterHireHDRBean.getlChaterHireDTLBean());
			if (StringUtils.isNotEmpty(periodError)) {
				objVesselApprovalResultBean.setSuccess(false);
				objVesselApprovalResultBean.setMessage(periodError);
				return objVesselApprovalResultBean;
			}

			if (StringUtils.isNotEmpty(charterHireCode)) {
				boolean isSuccess = vesselApprovalService.updateCharterHireHDRBean(charterHireHDRBean);
				if (isSuccess) {
					objVesselApprovalResultBean.setSuccess(isSuccess);
					objVesselApprovalResultBean.setCharterHireHDRBean(vesselApprovalService.getCharterHireHDRBean(charterHireCode,charterHireHDRBean.getVesselApprovalId(),charterHireHDRBean.getTabNo()));
				}
			} else {
				charterHireCode = vesselApprovalService.saveCharterHireHDRBean(charterHireHDRBean);
				if (StringUtils.isNoneEmpty(charterHireCode)) {
					objVesselApprovalResultBean.setSuccess(true);
					objVesselApprovalResultBean.setCharterHireHDRBean(vesselApprovalService.getCharterHireHDRBean(charterHireCode,charterHireHDRBean.getVesselApprovalId(),charterHireHDRBean.getTabNo()));
				}
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVesselApprovalResultBean;
	}
	
	@RequestMapping("/saveMultiTabCharterhirebean")
	public @ResponseBody VesselApprovalResultBean saveMultiTabCharterhirebean(@RequestBody List<VACharterHireHDRBean> lvesselApprovalHDRBean) throws Exception {
		VesselApprovalResultBean objVesselApprovalResultBean = new VesselApprovalResultBean();
		List<VACharterHireHDRBean>  alChBean = new ArrayList<>();
		try {
			String oldCharterHireCode = "";
			int tabNo=1;

			// validate every tab before writing any of them, so a bad tab cannot
			// leave earlier tabs already saved
			int checkTabNo = 1;
			for (VACharterHireHDRBean charterHireHDRBean : lvesselApprovalHDRBean) {
				String periodError = CharterHirePeriodValidator.validate(charterHireHDRBean.getlChaterHireDTLBean());
				if (StringUtils.isNotEmpty(periodError)) {
					objVesselApprovalResultBean.setSuccess(false);
					objVesselApprovalResultBean.setMessage("Tab " + checkTabNo + ": " + periodError);
					return objVesselApprovalResultBean;
				}
				checkTabNo++;
			}

			for(VACharterHireHDRBean charterHireHDRBean : lvesselApprovalHDRBean){
				String charterHireCode = CommonUtil.returnEmptyForNull(charterHireHDRBean.getCharterHireCode());
				charterHireHDRBean.setTitle("Tab "+tabNo);
				if (StringUtils.isNotEmpty(charterHireCode)) {
					oldCharterHireCode = charterHireCode;
					boolean isSuccess = vesselApprovalService.updateCharterHireHDRBean(charterHireHDRBean);
					if (isSuccess) {
						objVesselApprovalResultBean.setSuccess(isSuccess);
						
						objVesselApprovalResultBean.setCharterHireHDRBean(vesselApprovalService.getCharterHireHDRBean(charterHireCode,charterHireHDRBean.getVesselApprovalId(),charterHireHDRBean.getTabNo()));
						alChBean.add(objVesselApprovalResultBean.getCharterHireHDRBean());
					}
				} else {
					charterHireCode = vesselApprovalService.saveCharterHireMultipleHDRBean(charterHireHDRBean,oldCharterHireCode);
					if (StringUtils.isNoneEmpty(charterHireCode)) {
						objVesselApprovalResultBean.setSuccess(true);
						objVesselApprovalResultBean.setCharterHireHDRBean(vesselApprovalService.getCharterHireHDRBean(charterHireCode,charterHireHDRBean.getVesselApprovalId(),charterHireHDRBean.getTabNo()));
						alChBean.add(objVesselApprovalResultBean.getCharterHireHDRBean());
					}
				}
				objVesselApprovalResultBean.setLvesselApprovalHDRBean(alChBean);
				tabNo++;
			}
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVesselApprovalResultBean;
	}

	@RequestMapping(value = "/print")
	public ModelAndView printCharterHireStatement(@RequestBody VACharterHireHDRBean vACharterHireHDRBeanObj) throws Exception {
		ModelAndView obj = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		System.out.println("usd amt=" + vACharterHireHDRBeanObj.getTotalAmount());
		try {
			obj = new ModelAndView("operations/vesselapproval/postFixtureCharterHirePrint");
			obj.addObject("charterReportList", vACharterHireHDRBeanObj);
			obj.addObject("userName", userDetails.getUsername());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return obj;
	}
	
	@RequestMapping("/printCharterHire")
	public ModelAndView printCharterHire(@RequestParam("charterHireNo") String charterHireNo, @RequestParam("rowNo") String rowNo)
			throws Exception {
		ModelAndView obj = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		VesselApprovalPrintBean wholeBean = null;
		try {
			obj = new ModelAndView("operations/vesselapproval/CharterHirePrint");
			
			wholeBean = vesselApprovalService.getPrintDetails(charterHireNo, Integer.parseInt(rowNo));
					
			obj.addObject("charterReportList", wholeBean);
			obj.addObject("userName", userDetails.getUsername());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return obj;
	}

	@RequestMapping("/updateVesselRow")
	public @ResponseBody VesselApprovalResultBean updateVesselDetailBean(@RequestBody VesselMasterBean objVesselMasterBean) throws CustomException{
		VesselApprovalResultBean objVesselApprovalResultBean = new VesselApprovalResultBean();
		try{
			boolean isSuccess=vesselApprovalService.updateVesselDetailBean(objVesselMasterBean);
			objVesselApprovalResultBean.setVesselMasterBean(objVesselMasterBean);
			objVesselApprovalResultBean.setSuccess(isSuccess);
		}catch(Exception e){
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVesselApprovalResultBean;
	}
	@RequestMapping("/updateCharterHireStmtBean")
	public @ResponseBody VesselApprovalResultBean updateCharterHireStmtBean(@RequestBody VACharterHireStmtBean objVACharterHireStmtBean)
			throws Exception {
		VesselApprovalResultBean objVesselApprovalResultBean = new VesselApprovalResultBean();
		try {
			boolean isSuccess = vesselApprovalService.updateCharterHireStmtBean(objVACharterHireStmtBean);
			objVesselApprovalResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVesselApprovalResultBean;
	}
	
	@RequestMapping("/saveCharterHireStmtBean")
	public @ResponseBody VesselApprovalResultBean saveCharterHireStmtBean(@RequestBody VACharterHireStmtBean objVACharterHireStmtBean)
			throws Exception {
		VesselApprovalResultBean objVesselApprovalResultBean = new VesselApprovalResultBean();
		try {
			objVesselApprovalResultBean = vesselApprovalService.saveCharterHireStmtBean(objVACharterHireStmtBean);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVesselApprovalResultBean;
	}
	
	@RequestMapping("/sendMailCharter")
	public @ResponseBody VesselApprovalResultBean sendMailCharter(@RequestBody VACharterHireStmtBean objVACharterHireStmtBean)
			throws Exception {
		VesselApprovalResultBean objVesselApprovalResultBean = new VesselApprovalResultBean();
		try {
			boolean isSuccess = vesselApprovalService.sendMailCharter(objVACharterHireStmtBean,ConfigurationProps.exportFilesPath);
			objVesselApprovalResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVesselApprovalResultBean;
	}
	
	
	@RequestMapping("/generateCharterHireReport")
	public @ResponseBody VesselApprovalResultBean generateCharterHireReport(@RequestBody VACharterHireStmtBean objVACharterHireStmtBean, HttpServletRequest request,
			HttpServletResponse response)
			throws Exception {
		VesselApprovalResultBean objVesselApprovalResultBean = new VesselApprovalResultBean();
		try {
			
			String fileName=vesselApprovalService.generateCharterHireReport(objVACharterHireStmtBean, ConfigurationProps.exportFilesPath);
			objVACharterHireStmtBean.setFileName(fileName);
			objVesselApprovalResultBean.setFileName(fileName);
			objVesselApprovalResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVesselApprovalResultBean;
	}
	
	@RequestMapping("/CharterHireSOAReport")
	public @ResponseBody VesselApprovalResultBean CharterHireSOAReport(@RequestBody String charterCode , HttpServletRequest request,
			HttpServletResponse response)
			throws Exception {
		VesselApprovalResultBean objVesselApprovalResultBean = new VesselApprovalResultBean();
		try {
			
			String fileName=vesselApprovalService.CharterHireSOAReport(charterCode, ConfigurationProps.exportFilesPath);
			objVesselApprovalResultBean.setFileName(fileName);
			objVesselApprovalResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVesselApprovalResultBean;
	}

	@RequestMapping("/approveMailToBilling")
	public @ResponseBody VesselApprovalResultBean approveMailToBilling(@RequestBody VACharterHireDTLBean objVACharterHireDTLBean) throws Exception {
		VesselApprovalResultBean objVesselApprovalResultBean = new VesselApprovalResultBean();
		try {
			boolean isSuccess = vesselApprovalService.approveMailToBilling(objVACharterHireDTLBean);
			objVesselApprovalResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVesselApprovalResultBean;
	}

	@RequestMapping(value = "/addCharterName")
	public @ResponseBody VesselApprovalResultBean addCharterName(@RequestParam("newChartererValue") String charterName) throws CustomException {
		boolean isSuccess = false;
		VesselApprovalResultBean objResultBean = new VesselApprovalResultBean();
		isSuccess = vesselApprovalService.addCharterName(charterName);
		if (isSuccess)
			objResultBean.setSuccess(true);
		else
			objResultBean.setSuccess(false);

		return objResultBean;
	}
	
	@RequestMapping("/saveCustomer")
	public @ResponseBody CustomerMasterResultBean saveCustomer(@RequestBody CustomMasterBean customerMasterBean) throws Exception {
		CustomerMasterResultBean result = new CustomerMasterResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSaved = vesselApprovalService.saveCustomer(customerMasterBean,userDetails.getUserId());
		if (isSaved) {
			result.setMessage("Inserted Sucessfully");
			result.setSuccess(true);
			result.setType("sucess");
		}
		return result;
	}
	
	@RequestMapping("/generateStmtInvoice")
	public @ResponseBody VesselApprovalResultBean generateStmtInvoice(@RequestBody VACharterHireStmtBean objVACharterHireStmtBean)
			throws Exception {
		VesselApprovalResultBean objVesselApprovalResultBean = new VesselApprovalResultBean();
		try {
			boolean isSuccess = vesselApprovalService.generateStmtInvoice(objVACharterHireStmtBean);
			objVesselApprovalResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVesselApprovalResultBean;
	}
	
	@RequestMapping("/RunSoa")
	public @ResponseBody VesselApprovalResultBean RunSoa(@RequestBody VACharterHireStmtBean objVACharterHireStmtBean)
			throws Exception {
		VesselApprovalResultBean objVesselApprovalResultBean = new VesselApprovalResultBean();
		try {
			//boolean isSuccess = vesselApprovalService.generateStmtInvoice(objVACharterHireStmtBean);
		//	objVesselApprovalResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVesselApprovalResultBean;
	}
	
	@RequestMapping("/deleteStmt")
	public @ResponseBody VesselApprovalResultBean deleteStmt(@RequestParam String charterHireCode,String charterHireStmtCode)
			throws Exception {
		VesselApprovalResultBean objVesselApprovalResultBean = new VesselApprovalResultBean();
		try {
			boolean isSuccess = vesselApprovalService.deleteStmt( charterHireCode, charterHireStmtCode);
			objVesselApprovalResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVesselApprovalResultBean;
	}
	
	@RequestMapping("/updateCharterHireStmtBeanRdlvry")
	public @ResponseBody VesselApprovalResultBean updateCharterHireStmtBeanRdlvry(@RequestBody VesselMasterBean objVACharterHireStmtBean)
			throws Exception {
		VesselApprovalResultBean objVesselApprovalResultBean = new VesselApprovalResultBean();
		try {
			objVesselApprovalResultBean = vesselApprovalService.updateCharterHireStmtBeanRdlvry(objVACharterHireStmtBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVesselApprovalResultBean;
	}
	

	// Getting Insurance List
	@RequestMapping("/insurancelist")
	public @ResponseBody VesselApprovalResultBean getInsuranceList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException, InterruptedException {
		VesselApprovalResultBean objEmpmasterResultBean = new VesselApprovalResultBean();

		if (offset < 5000) {
			try {
				objEmpmasterResultBean.setlVAInsuranceBean(vesselApprovalService.getInsuranceList(limit, offset));
				objEmpmasterResultBean.setSuccess(true);
			} catch (Exception e) {
				objEmpmasterResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objEmpmasterResultBean;
	}
	
	@RequestMapping("/vesselcodemodify")
	public @ResponseBody VesselApprovalResultBean vesselCodeModify(@RequestBody VesselMasterBean objVesselMasterBean) throws Exception {
		VesselApprovalResultBean objVesselApprovalResultBean = new VesselApprovalResultBean();
		try {
			objVesselApprovalResultBean = vesselApprovalService.vesselCodeModify(objVesselMasterBean);
		} catch (Exception e) {
			e.printStackTrace();

		}
		return objVesselApprovalResultBean;
	}
	
	
}
