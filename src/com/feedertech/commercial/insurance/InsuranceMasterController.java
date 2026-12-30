package com.feedertech.commercial.insurance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.commercial.HMApproval.HMApprovalResultBean;
import com.feedertech.commercial.spca.spcareport.SpcaReportBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/insurancemaster")
public class InsuranceMasterController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(InsuranceMasterController.class);

	@Autowired
	InsuranceMasterService insuranceMasterService;

	/** Insurance Owned/Charted **/
	@RequestMapping("/list")
	public @ResponseBody InsuranceMasterResultBean getInsuranceMasterList() throws CustomException {
		InsuranceMasterResultBean insuranceMasterResultBean = new InsuranceMasterResultBean();
		try {
			insuranceMasterResultBean.setlInsuranceMasterBean(insuranceMasterService.getInsuranceMasterList());
			insuranceMasterResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return insuranceMasterResultBean;
	}

	@RequestMapping("/getinsurancemaster/{vesselCode}")
	public @ResponseBody InsuranceMasterResultBean getInsuranceMasterById(@PathVariable("vesselCode") String vesselCode) throws CustomException {
		InsuranceMasterResultBean insuranceMasterResultBean = new InsuranceMasterResultBean();
		try {
			insuranceMasterResultBean.setlInsuranceMasterBean(insuranceMasterService.getInsuranceMaster(vesselCode));
			insuranceMasterResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		}
		return insuranceMasterResultBean;
	}

	@RequestMapping("/getdropdowns")
	public @ResponseBody InsuranceMasterResultBean getDropDownValues() throws CustomException {
		InsuranceMasterResultBean insuranceMasterResultBean = new InsuranceMasterResultBean();
		try {
			List<SpcaReportBean> ownnedVesselList = new ArrayList<>();
			List<SpcaReportBean> charteredSsfVesselList = new ArrayList<>();
			/*List<SpcaReportBean> thirdPartyVesselList = new ArrayList<SpcaReportBean>();
			List<SpcaReportBean> ownedCharteredVesselList = new ArrayList<SpcaReportBean>();
			List<SpcaReportBean> charteredJvVesselList = new ArrayList<SpcaReportBean>();
			List<SpcaReportBean> ownersTradingVesselList = new ArrayList<SpcaReportBean>();
			List<SpcaReportBean> ownersThirdPartyVesselList = new ArrayList<SpcaReportBean>();*/
			Map<String, List<SpcaReportBean>> mVesselList = new HashMap<>();
			mVesselList.put("S", ownnedVesselList);
			mVesselList.put("C", charteredSsfVesselList);
			//mVesselList.put("T", thirdPartyVesselList);
		//	mVesselList.put("O", ownedCharteredVesselList);
		//	mVesselList.put("J", charteredJvVesselList);
			//mVesselList.put("R", ownersTradingVesselList);
			//mVesselList.put("U", ownersThirdPartyVesselList);
			for (SpcaReportBean spcaReportBean : insuranceMasterService.getVesselList()) {
				if (spcaReportBean.getVesselFlag().equalsIgnoreCase("S")) {
					ownnedVesselList.add(spcaReportBean);
				} else if (spcaReportBean.getVesselFlag().equalsIgnoreCase("C")) {
					charteredSsfVesselList.add(spcaReportBean);
				}
				/*} else if (spcaReportBean.getVesselFlag().equalsIgnoreCase("T")) {
					thirdPartyVesselList.add(spcaReportBean);
				} else if (spcaReportBean.getVesselFlag().equalsIgnoreCase("O")) {
					ownedCharteredVesselList.add(spcaReportBean);*/
				/* else if (spcaReportBean.getVesselFlag().equalsIgnoreCase("J")) {
					charteredJvVesselList.add(spcaReportBean);
				}
			 else if (spcaReportBean.getVesselFlag().equalsIgnoreCase("R")) {
				 ownersTradingVesselList.add(spcaReportBean);
				} else if (spcaReportBean.getVesselFlag().equalsIgnoreCase("U")) {
					ownersThirdPartyVesselList.add(spcaReportBean);
				}*/
			}
			insuranceMasterResultBean.setmVesselList(mVesselList);
			insuranceMasterResultBean.setlOwnerBean(CommonUtil.getOwnerListForInsurance());
			insuranceMasterResultBean.setlAllocationType(CommonUtil.getAllocationTypeList());
			insuranceMasterResultBean.setlBrokerBean(insuranceMasterService.getBrokerList());
			insuranceMasterResultBean.setlInsurerBean(insuranceMasterService.getInsurerList());
			insuranceMasterResultBean.setlClubBean(insuranceMasterService.getClubList());
			insuranceMasterResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return insuranceMasterResultBean;
	}

	@RequestMapping(value = "/saveinsurancemaster", method = RequestMethod.POST)
	public @ResponseBody InsuranceMasterResultBean saveInsuranceTypeHM(@RequestBody InsuranceMasterBean objInsuranceMasterBean)
			throws CustomException {
		try{
			return insuranceMasterService.saveInsuranceMaster(objInsuranceMasterBean);
		}catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
	}

	@RequestMapping(value = "/deleteinsurancemaster/{insuranceMasterId}")
	public @ResponseBody boolean deleteInsuranceMaster(@PathVariable Long insuranceMasterId) throws CustomException {
		
		boolean isSuccess = false;
		try {
			isSuccess = insuranceMasterService.deleteInsuranceMaster(insuranceMasterId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return true;
	}

	/*********************** Insurance Others *******************************/
	@RequestMapping("/listot")
	public @ResponseBody InsuranceMasterResultBean getInsuranceMasterOtList() throws CustomException {
		InsuranceMasterResultBean insuranceMasterResultBean = new InsuranceMasterResultBean();
		try {
			insuranceMasterResultBean.setlInsuranceMasterOtBean(insuranceMasterService.getInsuranceMasterOtList());
			insuranceMasterResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return insuranceMasterResultBean;
	}

	@RequestMapping("/getinsurancemasterot/{insuranceMasterId}")
	public @ResponseBody InsuranceMasterResultBean getInsuranceMasterOtById(@PathVariable("insuranceMasterId") Long insuranceMasterId)
			throws CustomException {
		InsuranceMasterResultBean insuranceMasterResultBean = new InsuranceMasterResultBean();
		try {
			insuranceMasterResultBean.setInsuranceMasterOtBean(insuranceMasterService.getInsuranceMasterOt(insuranceMasterId));
			insuranceMasterResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return insuranceMasterResultBean;
	}

	@RequestMapping(value = "/saveinsurancemasterot", method = RequestMethod.POST)
	public @ResponseBody InsuranceMasterResultBean saveInsuranceMasterOt(@RequestBody InsuranceMasterOtBean objInsuranceMasterOtBean)
			throws Exception {
		InsuranceMasterResultBean insuranceMasterResultBean = new InsuranceMasterResultBean();
		Long insuranceMasterId = insuranceMasterService.saveInsuranceMasterOt(objInsuranceMasterOtBean);
		if (insuranceMasterId != NumberUtils.LONG_ZERO) {
			insuranceMasterResultBean.setInsuranceMasterOtBean(insuranceMasterService.getInsuranceMasterOt(insuranceMasterId));
			insuranceMasterResultBean.setSuccess(true);
		}
		return insuranceMasterResultBean;
	}

	@RequestMapping(value = "/deleteinsurancemasterot/{insuranceMasterId}")
	public @ResponseBody boolean deleteInsuranceMasterOt(@PathVariable Long insuranceMasterId) throws CustomException {
		return insuranceMasterService.deleteInsuranceMasterOt(insuranceMasterId);
	}

	@RequestMapping("/getdropdownvaluesot")
	public @ResponseBody InsuranceMasterResultBean getDropDownValuesOt() throws CustomException {
		InsuranceMasterResultBean insuranceMasterResultBean = new InsuranceMasterResultBean();
		try {
			insuranceMasterResultBean.setlBrokerBean(insuranceMasterService.getBrokerList());
			insuranceMasterResultBean.setlInsurerBean(insuranceMasterService.getInsurerList());
			insuranceMasterResultBean.setlAllocationType(CommonUtil.getThirdPartyAllocationTypeList());

			insuranceMasterResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return insuranceMasterResultBean;
	}

	@RequestMapping(value = "/exportExcel", method = RequestMethod.POST)
	public @ResponseBody InsuranceMasterResultBean exportExcel(@RequestBody InsuranceMasterReportBean insuranceMasterReportBean,
			HttpServletRequest request) throws Exception {
		InsuranceMasterResultBean result = new InsuranceMasterResultBean();
		try {
			InsuranceMasterResultBean insuranceMasterResultBean = new InsuranceMasterResultBean();
			insuranceMasterResultBean = insuranceMasterService.getInsuranceTypesList(insuranceMasterReportBean);
			String filePath = request.getServletContext().getRealPath("/assets/excelDocument");
			insuranceMasterService.excelExport(insuranceMasterResultBean, filePath);
			result.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return result;
	}
	
	
	@RequestMapping(value = "/search", method = RequestMethod.POST)
	public @ResponseBody InsuranceMasterResultBean search(@RequestBody InsuranceMasterReportBean insuranceMasterReportBean,
			HttpServletRequest request) throws Exception {
		InsuranceMasterResultBean insuranceMasterResultBean = new InsuranceMasterResultBean();
		try {
			insuranceMasterResultBean = insuranceMasterService.getInsuranceTypesList(insuranceMasterReportBean);
			insuranceMasterResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return insuranceMasterResultBean;
	}
	
	@RequestMapping(value = "/addInsurerOrBroker")
	public @ResponseBody InsuranceMasterResultBean addInsurerOrBroker(@RequestParam("code") String code,@RequestParam("type") String type) throws CustomException {
		boolean isSuccess = false;
		InsuranceMasterResultBean objResultBean = new InsuranceMasterResultBean();
		isSuccess = insuranceMasterService.addInsurerOrBroker(code,type);
		objResultBean.setlBrokerBean(insuranceMasterService.getBrokerList());
		objResultBean.setlInsurerBean(insuranceMasterService.getInsurerList());
		if (isSuccess){
			objResultBean.setSuccess(true);
		}
		else{
			objResultBean.setSuccess(false);
		}

		return objResultBean;
	}
	
	
	@RequestMapping("/uploadfile")
	public @ResponseBody HMApprovalResultBean uploadFile(@RequestParam MultipartFile file)
			throws CustomException {
		HMApprovalResultBean hmApprovalResultBean =new HMApprovalResultBean();
		String message = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
					message = insuranceMasterService.uploadFile(file);
				if (message.contains("uploaded successfully!")) {
					hmApprovalResultBean.setSuccess(true);
				} else {
					hmApprovalResultBean.setSuccess(false);
				}
				hmApprovalResultBean.setMessage(message);
				
			} else {
				hmApprovalResultBean.setSuccess(false);
				message = "Not a valid file format";
				hmApprovalResultBean.setMessage(message);
			}
			}else {
				hmApprovalResultBean.setMessage("Not a valid file Content");
				hmApprovalResultBean.setSuccess(false);
			}
			System.out.println(message);
		} catch (Exception e) {
			hmApprovalResultBean.setMessage(e.getMessage() + ": Excel file cannot be uploaded");
		}
		return hmApprovalResultBean;
	}
	
	
	@RequestMapping("/uploadClassFile")
	public @ResponseBody HMApprovalResultBean uploadClassFile(@RequestParam MultipartFile file)	throws CustomException {
		HMApprovalResultBean hmApprovalResultBean =new HMApprovalResultBean();
		String message = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
					message = insuranceMasterService.uploadClassFile(file);
					if (message.contains("uploaded successfully!")) {
						hmApprovalResultBean.setSuccess(true);
					} else {
						hmApprovalResultBean.setSuccess(false);
					}
					hmApprovalResultBean.setMessage(message);
					
				} else {
					hmApprovalResultBean.setSuccess(false);
					message = "Not a valid file format";
					hmApprovalResultBean.setMessage(message);
				}
				}else {
					hmApprovalResultBean.setMessage("Not a valid file Content");
					hmApprovalResultBean.setSuccess(false);
				}
				System.out.println(message);
			} catch (Exception e) {
				hmApprovalResultBean.setMessage(e.getMessage() + ": Excel file cannot be uploaded");
			}
			return hmApprovalResultBean;
		}
	
	@RequestMapping("/uploadPIFile")
	public @ResponseBody HMApprovalResultBean uploadPIFile(@RequestParam MultipartFile file) throws CustomException {
		HMApprovalResultBean hmApprovalResultBean =new HMApprovalResultBean();
		String message = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
					message = insuranceMasterService.uploadPIFile(file);
					if (message.contains("uploaded successfully!")) {
						hmApprovalResultBean.setSuccess(true);
					} else {
						hmApprovalResultBean.setSuccess(false);
					}
					hmApprovalResultBean.setMessage(message);
					
				} else {
					hmApprovalResultBean.setSuccess(false);
					message = "Not a valid file format";
					hmApprovalResultBean.setMessage(message);
				}
				}else {
					hmApprovalResultBean.setMessage("Not a valid file Content");
					hmApprovalResultBean.setSuccess(false);
				}
				System.out.println(message);
			} catch (Exception e) {
				hmApprovalResultBean.setMessage(e.getMessage() + ": Excel file cannot be uploaded");
			}
			return hmApprovalResultBean;
		}
	
	@RequestMapping("/uploadCharterCLFile")
	public @ResponseBody HMApprovalResultBean uploadCharterCLFile(@RequestParam MultipartFile file) throws CustomException {
		HMApprovalResultBean hmApprovalResultBean =new HMApprovalResultBean();
		String message = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
					message = insuranceMasterService.uploadCharterCLFile(file);
					if (message.contains("uploaded successfully!")) {
						hmApprovalResultBean.setSuccess(true);
					} else {
						hmApprovalResultBean.setSuccess(false);
					}
					hmApprovalResultBean.setMessage(message);
					
				} else {
					hmApprovalResultBean.setSuccess(false);
					message = "Not a valid file format";
					hmApprovalResultBean.setMessage(message);
				}
				}else {
					hmApprovalResultBean.setMessage("Not a valid file Content");
					hmApprovalResultBean.setSuccess(false);
				}
				System.out.println(message);
			} catch (Exception e) {
				hmApprovalResultBean.setMessage(e.getMessage() + ": Excel file cannot be uploaded");
			}
			return hmApprovalResultBean;
		}
	
	
	@RequestMapping("/uploadExcelForLoh")
	public @ResponseBody HMApprovalResultBean uploadExcelForLoh(@RequestParam MultipartFile file) throws CustomException {
		HMApprovalResultBean hmApprovalResultBean =new HMApprovalResultBean();
		String message = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
					message = insuranceMasterService.uploadExcelForLoh(file);
					if (message.contains("uploaded successfully!")) {
						hmApprovalResultBean.setSuccess(true);
					} else {
						hmApprovalResultBean.setSuccess(false);
					}
					hmApprovalResultBean.setMessage(message);
					
				} else {
					hmApprovalResultBean.setSuccess(false);
					message = "Not a valid file format";
					hmApprovalResultBean.setMessage(message);
				}
				}else {
					hmApprovalResultBean.setMessage("Not a valid file Content");
					hmApprovalResultBean.setSuccess(false);
				}
				System.out.println(message);
			} catch (Exception e) {
				hmApprovalResultBean.setMessage(e.getMessage() + ": Excel file cannot be uploaded");
			}
			return hmApprovalResultBean;
		}

}
