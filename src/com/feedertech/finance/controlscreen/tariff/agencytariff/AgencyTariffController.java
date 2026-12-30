package com.feedertech.finance.controlscreen.tariff.agencytariff;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

import jxl.write.WritableWorkbook;

@Controller
@RequestMapping(value = "app/agencyTariff")
public class AgencyTariffController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(AgencyTariffController.class);

	@Autowired
	private AgencyTariffService agencyTariffService;

	@RequestMapping("/list")
	public @ResponseBody AgencyTariffResultBean getAgencyTariffList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		AgencyTariffResultBean objagencyTariffResultBean = new AgencyTariffResultBean();

		if (offset < 5000) {
			try {
				objagencyTariffResultBean.setlAgencyTariffBean(agencyTariffService.getAgencyTariffList(limit, offset));
				objagencyTariffResultBean.setSuccess(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return objagencyTariffResultBean;
	}

	@RequestMapping("/getmlo")
	public @ResponseBody AgencyTariffResultBean getMLO() throws CustomException {
		AgencyTariffResultBean mloList = null;

		try {
			mloList = agencyTariffService.getMLO();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return mloList;
	}

	@RequestMapping("/getslot")
	public @ResponseBody AgencyTariffResultBean getSlot() throws CustomException {
		AgencyTariffResultBean slotList = null;

		try {
			slotList = agencyTariffService.getSlot();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return slotList;
	}

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody AgencyTariffResultBean addAgencyTariff(@RequestBody AgencyTariffBean objAgencyTariffBean) throws CustomException {
		boolean isSuccess = false;
		AgencyTariffResultBean objagencyTariffResultBean = new AgencyTariffResultBean();
		try {

			objagencyTariffResultBean = agencyTariffService.addAgencyTariff(objAgencyTariffBean);
			objagencyTariffResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return objagencyTariffResultBean;
	}
	
	@RequestMapping(value = "/update")
	public @ResponseBody AgencyTariffResultBean updateAgencyTariff(@RequestBody AgencyTariffBean objAgencyTariffBean) throws CustomException {
		boolean isSuccess = false;
		AgencyTariffResultBean objagencyTariffResultBean = new AgencyTariffResultBean();
		try {

			objagencyTariffResultBean = agencyTariffService.updateAgencyTariff(objAgencyTariffBean);
			objagencyTariffResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
            e.printStackTrace();
			throw new CustomException();
		}

		return objagencyTariffResultBean;
	}
	
	
	@RequestMapping(value = "/CheckAgfDateRange", method = RequestMethod.POST)
	public @ResponseBody boolean CheckAgfDateRange(@RequestBody AgencyTariffBean objAgencyTariffBean) throws CustomException {
		boolean isSuccess = false;
		AgencyTariffResultBean objagencyTariffResultBean = new AgencyTariffResultBean();
		try {

			isSuccess = agencyTariffService.CheckAgfDateRange(objAgencyTariffBean);
			objagencyTariffResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteAgencyTatiffDetail(@RequestBody Integer agentCode) throws Exception {
		boolean isDeleted = false;
		isDeleted = agencyTariffService.deleteAgencyTatiffDetail(agentCode);
		return isDeleted;
	}

	@RequestMapping("/edit")
	public @ResponseBody AgencyTariffBean editAgencyTariff(@RequestBody Integer agentCode) throws Exception {
		try {
			return agencyTariffService.editAgencyTariff(agentCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
	}

	@RequestMapping("/principal")
	public @ResponseBody AgencyTariffResultBean getPrincipal() throws CustomException {
		AgencyTariffResultBean principalList = null;
		try {
			principalList = agencyTariffService.getPrincipal();
			return principalList;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
	}

	@RequestMapping("/voyage")
	public @ResponseBody AgencyTariffResultBean getvoyage(@RequestParam("serviceID") String serviceID) throws CustomException {
		AgencyTariffResultBean voyageList = null;

		try {
			voyageList = agencyTariffService.getvoyage(serviceID);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return voyageList;
	}

	@RequestMapping("/pol")
	public @ResponseBody AgencyTariffResultBean getPol() throws CustomException {
		AgencyTariffResultBean polList = null;

		try {
			polList = agencyTariffService.getPol();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return polList;
	}

	@RequestMapping("/service")
	public @ResponseBody AgencyTariffResultBean getService() throws CustomException {
		AgencyTariffResultBean serviceList = null;
		try {
			serviceList = agencyTariffService.getService();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return serviceList;
	}

	@RequestMapping("/currency")
	public @ResponseBody AgencyTariffResultBean getCurrency() throws CustomException {
		AgencyTariffResultBean currencyList = null;
		try {
			currencyList = agencyTariffService.getCurrency();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return currencyList;
	}

	/*
	 * @RequestMapping("/agentName") public @ResponseBody List getAgentName()
	 * throws CustomException { List agentNameList = new ArrayList(); try {
	 * agentNameList = agencyTariffService.getAgentName(); } catch (Exception e)
	 * { //LOGGER.error("Error", e); throw new CustomException(); } return
	 * agentNameList; }
	 */
	@RequestMapping("/agentName")
	public @ResponseBody AgencyTariffResultBean getAgentName() throws CustomException {
		AgencyTariffResultBean agentNameList = null;
		try {
			agentNameList = agencyTariffService.getAgentName();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return agentNameList;
	}

	@RequestMapping("/activeAgentName")
	public @ResponseBody AgencyTariffResultBean getActiveAgentName() throws CustomException {
		AgencyTariffResultBean activeAgentNameList = null;
		try {
			activeAgentNameList = agencyTariffService.getActiveAgentName();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return activeAgentNameList;
	}

	@RequestMapping("/copyAgent")
	public @ResponseBody AgencyTariffResultBean copyAgent(@RequestParam("agentId") String agentId, @RequestParam("copyAgentId") String copyAgentId,@RequestParam("agencyTariffId") int agencyTariffId) throws CustomException {
		AgencyTariffResultBean objagencyTariffResultBean = new AgencyTariffResultBean();
		objagencyTariffResultBean = agencyTariffService.copyAgent(agentId, copyAgentId,agencyTariffId);
		return objagencyTariffResultBean;
	}

	@RequestMapping("/common")
	public @ResponseBody AgencyTariffResultBean getCommonFunctionForList() throws CustomException {
		AgencyTariffResultBean objagencyTariffResultBean = new AgencyTariffResultBean();
		objagencyTariffResultBean = agencyTariffService.getCommonFunctionForList();
		return objagencyTariffResultBean;
	}

	@RequestMapping("/uploadfile")
	public @ResponseBody AgencyTariffResultBean uploadFile(MultipartFile file) throws CustomException {
		AgencyTariffBean objAgencyTariffBean = new AgencyTariffBean();
		AgencyTariffResultBean objagencyTariffResultBean = new AgencyTariffResultBean();
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.endsWith("xls") || fileName.endsWith("xlsx")) {
					agencyTariffService.uploadFile(file);
					objagencyTariffResultBean.setSuccess(true);
				} else {
					objagencyTariffResultBean.setSuccess(false);
					System.out.println("Not a valid file format");
				}

			} else {
				objagencyTariffResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objagencyTariffResultBean;
	}
	
	@RequestMapping("/getAgencyCommissionList")
	public @ResponseBody AgencyTariffResultBean getAgencyCommissionList(@RequestBody AgencyCommissionBean commissionBean) {
		AgencyTariffResultBean objagencyTariffResultBean = new AgencyTariffResultBean();
		objagencyTariffResultBean.setAgencyCommissionList(agencyTariffService.getAgencyCommissionList(commissionBean));
		return objagencyTariffResultBean;
	}
	
	@RequestMapping("/getAgentList")
	public @ResponseBody AgencyTariffResultBean getAgentList(){
		AgencyTariffResultBean objagencyTariffResultBean = new AgencyTariffResultBean();
		objagencyTariffResultBean.setAgentList(agencyTariffService.getAgentList());
		return objagencyTariffResultBean;
	}
	 
	@RequestMapping("/getAgencyCommissionListReport")
	public @ResponseBody AgencyTariffResultBean getAgencyCommissionListReport(@RequestBody AgencyCommissionBean commissionBean) {
		AgencyTariffResultBean objagencyTariffResultBean = new AgencyTariffResultBean();
		List<AgencyCommissionBean> objAgencyCommissionBeanList = new ArrayList<>();
		String exportFilesPath=ConfigurationProps.exportFilesPath;
		//exportFilesPath ="D:/Ubir";
		try {
			objAgencyCommissionBeanList=agencyTariffService.getAgencyCommissionList(commissionBean);
			if (objAgencyCommissionBeanList.size() > 0) {
				String fName = "/agencyCommission.xls";
				 String fileName = exportFilesPath + fName;
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Sheet1", 0);
				workbook.write();
				workbook.close();
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("AGENT","SECTOR","VESSEL","VOYAGE","SAILING_DT","MONTH & YEAR","POL","LADEN IMPORT","EMPTY IMPORT","LADEN EXPORT","EMPTY EXPORT","LADEN IMPORT RATE","EMPTY IMPORT RATE","LADEN EXPORT RATE","EMPTY EXPORT RATE","LADEN IMPORT 20","LADEN IMPORT 40","EMPTY IMPORT 20","EMPTY IMPORT 40","LADEN EXPORT 20","LADEN EXPORT 40","EMPTY EXPORT 20","EMPTY EXPORT 40","TOTAL EMPTY IMPORTS","TOTAL LADEN IMPORTS","TOTAL EMPTY EXPORTS","TOTAL LADEN EXPORTS","TOTAL IMPORT (USD)","TOTAL Export (USD)","HUSBANDRY FEE","COMMUNICATION","CONVEYANCE","OTHER","TOTAL");
					Context context = new Context();
					context.putVar("objAgencyCommissionBeanList", objAgencyCommissionBeanList);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers,objAgencyCommissionBeanList,"agentCode,sectorCode,vesselName,voyageId,sailingDate,monthYear,pol,ladenImport,emptyImport,ladenExport,emptyExport,laden_imports_rate,mty_imports_rate,laden_exports_rate,mty_exports_rate,laden_import20,laden_import40,mty_import20,mty_import40,laden_export20,laden_export40,mty_export20, mty_export40,total_mty_imports,total_laden_imports,total_mty_exports,total_laden_exports,importTotalUSD,exportTotalUSD,husbandary_fee,communication,conyeyance,other,total", os);
					objagencyTariffResultBean.setSuccess(true);
				} catch (Exception e) {
					objagencyTariffResultBean.setSuccess(false);
				}
			} //  laden_export20,laden_export40,laden_export20_rate,laden_export40_rate
		}catch(Exception e){
			e.printStackTrace();
		}
		return objagencyTariffResultBean;
	}
	
	@RequestMapping(value="/getCompanyList")
	public @ResponseBody List getCompanyList(@RequestParam("agentCode") String agentCode) throws CustomException {
		List CompanyList = new ArrayList();
        try {
        	CompanyList = agencyTariffService.getCompanyList(agentCode);
         } catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
        return CompanyList;
	}
	
	@RequestMapping(value="/getPortList")
	public @ResponseBody List getPortList(@RequestParam("agentCode") String agentCode) throws CustomException {
		List PortList = new ArrayList();
        try {
        	PortList = agencyTariffService.getPortList(agentCode);
         } catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
        return PortList;
	}
	
	//ADDED BY GOKUL 
	@RequestMapping(value="/getSectorList")
	public @ResponseBody List getSectorList(@RequestParam("companyCode") String companyCode) throws CustomException {
		List PortList = new ArrayList();
        try {
        	PortList = agencyTariffService.getSectorList(companyCode);
         } catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
        return PortList;
	}
	//END
	
	//Added By Mohamed 
//	@RequestMapping("/saveuploadfile")
//	public @ResponseBody AgencyTariffResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("agencyTariffId") String agencyTariffId, HttpServletRequest request) throws CustomException {
//		AgencyTariffResultBean objAgencyTariffResultBean= new AgencyTariffResultBean();
//		String filepath = "";
//		try {
//			
//			// ADDED BY Mohamed FILE INSERTIONS FROM MSA SCREEN
//			
//				filepath = ConfigurationProps.quotationFilesPath+"/"+agencyTariffId;
//				
//			
//			// END
//			
//			String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());
//
//			File checkfile = new File(filepath);
//			if (!checkfile.exists())
//				checkfile.mkdir();
//
//			File convFile = new File(path);
//
//			FileOutputStream fos = new FileOutputStream(convFile);
//			fos.write(file.getBytes());
//			fos.close();
//			
//			agencyTariffService.insertFiles(agencyTariffId, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return objAgencyTariffResultBean;
//	}
//	
//	@RequestMapping(value = "/deleteFile")
//	public @ResponseBody boolean deleteline(@RequestBody AgencyTariffBean objAgencyTariffBean) {
//		boolean isdeleted = false;
//		try {
//			isdeleted = agencyTariffService.deleteFile(objAgencyTariffBean);
//			isdeleted = true;
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//
//		return isdeleted;
//
//	}
}