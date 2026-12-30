package com.feedertech.finance.controlscreen.vendormaster;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.model.CustomerMasterResultBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping("app/vendorMaster")
public class VendorMasterController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(VendorMasterController.class);
	@Autowired
	private VendorMasterService objvendorMasterService;
	
	@Value("${report.export.files.absolutePath}")
	private String vendorfilePath;

	@RequestMapping("/add")
	public @ResponseBody VendorMasterResultBean insertVendorMasterDetails(@RequestBody VendorMasterDTOBean objvendorDtoBean) {
		boolean isSuccess = false;
		VendorMasterResultBean rsltBean = new VendorMasterResultBean();
		try {
			isSuccess = objvendorMasterService.sInsertVendorMasterDetails(objvendorDtoBean);
			String vendorCode = objvendorMasterService.getVendorCode(objvendorDtoBean.getVendorShortName());
			if (isSuccess) {
				rsltBean.setVendorCode(vendorCode);
				rsltBean.setMessage("Inserted Sucessfully");
				rsltBean.setSuccess(true);
				rsltBean.setType("sucess");
			}
		} catch (Exception ae) {
			ae.printStackTrace();
		}

		return rsltBean;
	}

	@RequestMapping("/update")
	public @ResponseBody VendorMasterResultBean updateVendorMasterDetails(@RequestBody VendorMasterDTOBean objvendorDtoBean) {
		VendorMasterResultBean rsltBean = new VendorMasterResultBean();
		boolean isSuccess = false;
		rsltBean.setSuccess(false);
		try {
			rsltBean = objvendorMasterService.sUpdateVendorMasterDetails(objvendorDtoBean);
		} catch (Exception ae) {
			ae.printStackTrace();
		}

		return rsltBean;
	}

	@RequestMapping("/list")
	public @ResponseBody List getVesselMasterList() {
		List alresult = new ArrayList();
		try {
			alresult = objvendorMasterService.getVendorMaterList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			try {

			} catch (Exception e1) {
				e1.printStackTrace();
			}
		}
		return alresult;
	}

	@RequestMapping("/dropDownList")
	public @ResponseBody VendorMasterResultBean getDropDownList() throws CustomException {
		List lCurrencyList = new ArrayList();
		List lCountryList = new ArrayList();
		List lCountryCodeList = new ArrayList();
		VendorMasterResultBean ojVendorMasterResultBean = new VendorMasterResultBean();
		try {
			lCurrencyList = objvendorMasterService.getCurrencyList();
			lCountryList = objvendorMasterService.getCountryList();
			lCountryCodeList = objvendorMasterService.getCountryCodeList();
			ojVendorMasterResultBean.setListCountryList(lCountryList);
			ojVendorMasterResultBean.setListCurrencyList(lCurrencyList);
			ojVendorMasterResultBean.setListCountryCodeList(lCountryCodeList);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

		}

		return ojVendorMasterResultBean;
	}

	@RequestMapping("/exchangeRate")
	public @ResponseBody Double getExchangeRateValue(@RequestParam("currencyCode") String currency) throws CustomException {
		double exchangeRate = 0.0;
		try {
			exchangeRate = objvendorMasterService.getExchangerate(currency);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

		}
		return exchangeRate;
	}

	@RequestMapping(value = "/delete")
	public @ResponseBody boolean deleteVendorMaster(@RequestParam("vendorCode") String vendorCode) throws CustomException {
		boolean isDeleted = false;
		try {
			isDeleted = objvendorMasterService.sDeleteVendorMasterDetails(vendorCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

		}

		return isDeleted;
	}

	@RequestMapping(value = "/EditList")
	public @ResponseBody VendorMasterResultBean getEditValues(@RequestParam("vendorCode") String vendorCode) throws CustomException {
		VendorMasterResultBean ojVendorMasterResultBean = new VendorMasterResultBean();

		try {
			ojVendorMasterResultBean.setObjVendorMasterDtoBean(objvendorMasterService.sgetEditVendorList(vendorCode));
		} catch (Exception e) {
			//LOGGER.error("Error", e);

		}

		return ojVendorMasterResultBean;
	}
	
	@RequestMapping(value = "/checkVesselOperatorExists")
	public @ResponseBody VendorMasterResultBean checkVesselOperatorExists(@RequestBody String vendorCode) throws CustomException {
		VendorMasterResultBean ojVendorMasterResultBean = new VendorMasterResultBean();

		try {
			ojVendorMasterResultBean=objvendorMasterService.checkVesselOperatorExists(vendorCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return ojVendorMasterResultBean;
	}
	
	/**
	 *generateExcel
	 */
	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody VendorMasterResultBean excelExport(@RequestBody VendorMasterResultBean objWholeData, HttpServletRequest request, HttpServletResponse response) throws CustomException{
		VendorMasterResultBean reportBuilderResultBean = new VendorMasterResultBean();
		try {
			objvendorMasterService.excelExport(objWholeData, ConfigurationProps.exportFilesPath, null);
			reportBuilderResultBean.setSuccess(true);
			reportBuilderResultBean.setFilePath(ConfigurationProps.exportFilesPath);
			reportBuilderResultBean.setFileName("/VendorMasterTable.xlsx");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return reportBuilderResultBean;
		
	}
	
	@RequestMapping("/saveuploadfile")
	public @ResponseBody CustomerMasterResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("vendorCode") String vendorCode, HttpServletRequest request) throws CustomException {
		CustomerMasterResultBean resultBean= new CustomerMasterResultBean();
		try {
			
			String filepath = vendorfilePath+"Vendor/" +vendorCode;

			
			String path = filepath +"/"+ FileNameUtil.sanitize(file.getOriginalFilename());
			
			  File directory = new File(filepath);
			    if (! directory.exists()){
			        directory.mkdirs();
			        
			    }
			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			objvendorMasterService.insertFiles(vendorCode, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping(value = "/deleteFiles")
	public @ResponseBody boolean deleteline(@RequestBody VendorMasterDTOBean objcustomer) {
		boolean isdeleted = false;
		try {
			isdeleted = objvendorMasterService.delete(objcustomer);
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isdeleted;

	}
	
	@RequestMapping("/checkVendorExist")
	public @ResponseBody VendorMasterResultBean checkVendorExist(@RequestBody VendorMasterBean vendorMasterBean) throws Exception {
		VendorMasterResultBean vendorMasterResultBean = new VendorMasterResultBean();
		try {
			boolean isExist = objvendorMasterService.checkVendorExist(vendorMasterBean);
			boolean isVendorNameExists = objvendorMasterService.checkVendorNameExist(vendorMasterBean);
			vendorMasterResultBean.setExists(isExist);
			vendorMasterResultBean.setVendorNameExists(isVendorNameExists);
			vendorMasterResultBean.setSuccess(true);
		} catch (Exception e) {
			vendorMasterResultBean.setSuccess(false);
		}
		return vendorMasterResultBean;
	}
	
	
}
