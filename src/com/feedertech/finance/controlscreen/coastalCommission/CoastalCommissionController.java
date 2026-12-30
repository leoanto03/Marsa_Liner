package com.feedertech.finance.controlscreen.coastalCommission;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/coastalCommission")
public class CoastalCommissionController {

	private final static Logger LOGGER = LoggerFactory.getLogger(CoastalCommissionController.class);

	@Autowired
	private CoastalCommissionService coastalCommissionService;

	@RequestMapping("/list")
	public @ResponseBody CoastalCommissionResultBean getCoastalCommissionList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException, InterruptedException {
		CoastalCommissionResultBean objCoastalCommissionResultBean = new CoastalCommissionResultBean();
		if (offset < 5000) {
			try {
				objCoastalCommissionResultBean.setlCoastalCommissionBean(coastalCommissionService.getCoastalCommissionList(limit, offset));
				objCoastalCommissionResultBean.setSuccess(true);
			} catch (Exception e) {
				throw new CustomException();
			}
		}
		return objCoastalCommissionResultBean;
	}

	@RequestMapping("/getVesselList")
	public @ResponseBody CoastalCommissionResultBean getVesselList() throws CustomException {
		CoastalCommissionResultBean objBean = null;
		try {
			objBean = coastalCommissionService.getVesselList();
		} catch (Exception e) {
			throw new CustomException();
		}
		return objBean;
	}

	@RequestMapping("/getVoyageList")
	public @ResponseBody CoastalCommissionResultBean getVoyageList(@RequestParam("vesselCode") String vesselCode) throws CustomException {
		CoastalCommissionResultBean coastalCommissionResultBean = new CoastalCommissionResultBean();
		try {
			coastalCommissionResultBean.setGetVoyageList(coastalCommissionService.getVoyageList(vesselCode));
			coastalCommissionResultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		return coastalCommissionResultBean;
	}

	@RequestMapping("/getPortList")
	public @ResponseBody CoastalCommissionResultBean getPortList(@RequestParam("voyageCode") String voyageCode) throws CustomException {
		CoastalCommissionResultBean coastalCommissionResultBean = new CoastalCommissionResultBean();
		try {
			coastalCommissionResultBean.setGetPortList(coastalCommissionService.getPortList(voyageCode));
			coastalCommissionResultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();

		}
		return coastalCommissionResultBean;
	}

	@RequestMapping("/getProvisionAmount")
	public @ResponseBody CoastalCommissionResultBean getProvisionAmount(@RequestBody CoastalCommissionBean objCoastalCommission) throws CustomException {
		CoastalCommissionResultBean resultBean = new CoastalCommissionResultBean();
		try {
			resultBean = coastalCommissionService.getProvisionAmount(objCoastalCommission);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}

	@RequestMapping("/getProvisionAmountList")
	public @ResponseBody CoastalCommissionResultBean getProvisionAmountList(@RequestBody CoastalCommissionBean objCoastalCommission) throws CustomException, InterruptedException {
		CoastalCommissionResultBean objCoastalCommissionResultBean = new CoastalCommissionResultBean();
		try {
			objCoastalCommissionResultBean.setlGetProvisionAmountList(coastalCommissionService.getProvisionAmountList(objCoastalCommission));
			objCoastalCommissionResultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objCoastalCommissionResultBean;
	}

	@RequestMapping("/approveProvisionAmountForDirectGI")
	public @ResponseBody CoastalCommissionResultBean approveProvisionAmountForDirectGI(@RequestBody CoastalCommissionBean objCoastalCommission) throws CustomException {
		CoastalCommissionResultBean resultBean = new CoastalCommissionResultBean();
		try {
			resultBean = coastalCommissionService.approveProvisionAmountForDirectGI(objCoastalCommission);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}

	@RequestMapping("/approveProvisionAmountForDraftGI")
	public @ResponseBody CoastalCommissionResultBean approveProvisionAmountForDraftGI(@RequestBody CoastalCommissionBean objCoastalCommission) throws CustomException {
		CoastalCommissionResultBean resultBean = new CoastalCommissionResultBean();
		try {
			resultBean = coastalCommissionService.approveProvisionAmountForDraftGI(objCoastalCommission);
		} catch (Exception e) {
			LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}

	@RequestMapping("/saveuploadfile")
	public @ResponseBody CoastalCommissionResultBean saveuploadfile(@RequestParam("file") MultipartFile file, @RequestParam("quotation") String quotation,
			@RequestParam("giInvNo") String giInvNo, HttpServletRequest request) throws CustomException {
		CoastalCommissionResultBean objCoastalCommissionResultBean = new CoastalCommissionResultBean();
		String filepath = "", filePathGI = "";
		try {
			filepath = ConfigurationProps.coastalCommissionFilesPath + quotation;
			String path = filepath + "/" + FileNameUtil.sanitize(file.getOriginalFilename());
			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();
			File convFile = new File(path);
			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			coastalCommissionService.insertFiles(quotation, FileNameUtil.sanitize(file.getOriginalFilename()), filepath);

			filePathGI = ConfigurationProps.quotationFilesPath + "/" + giInvNo;
			String pathGI = filePathGI + "/" + FileNameUtil.sanitize(file.getOriginalFilename());
			File checkfileGI = new File(filePathGI);
			if (!checkfileGI.exists())
				checkfileGI.mkdir();
			File convFileGI = new File(pathGI);
			FileOutputStream fosGI = new FileOutputStream(convFileGI);
			fosGI.write(file.getBytes());
			fosGI.close();
			coastalCommissionService.insertFilesGI(giInvNo, FileNameUtil.sanitize(file.getOriginalFilename()), filePathGI);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCoastalCommissionResultBean;
	}

	@RequestMapping("/saveuploadfiledraft")
	public @ResponseBody CoastalCommissionResultBean saveuploadfiledraft(@RequestParam("file") MultipartFile file, @RequestParam("quotation") String quotation,
			@RequestParam("giInvNo") String giInvNo, HttpServletRequest request) throws CustomException {
		CoastalCommissionResultBean objCoastalCommissionResultBean = new CoastalCommissionResultBean();
		String filepath = "", filePathGI = "";
		try {
			filepath = ConfigurationProps.coastalCommissionFilesPath + quotation;
			String path = filepath + "/" + FileNameUtil.sanitize(file.getOriginalFilename());
			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();
			File convFile = new File(path);
			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			coastalCommissionService.insertFiles(quotation, FileNameUtil.sanitize(file.getOriginalFilename()), filepath);

			filePathGI = ConfigurationProps.quotationFilesPath + "/" + giInvNo;
			String pathGI = filePathGI + "/" + FileNameUtil.sanitize(file.getOriginalFilename());
			File checkfileGI = new File(filePathGI);
			if (!checkfileGI.exists())
				checkfileGI.mkdir();
			File convFileGI = new File(pathGI);
			FileOutputStream fosGI = new FileOutputStream(convFileGI);
			fosGI.write(file.getBytes());
			fosGI.close();
			coastalCommissionService.insertFilesGI(giInvNo, FileNameUtil.sanitize(file.getOriginalFilename()), filePathGI);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCoastalCommissionResultBean;
	}

	@RequestMapping("/getCoastalCommissionView")
	public @ResponseBody CoastalCommissionResultBean getCoastalCommissionView(@RequestParam("invoiceNo") String invoiceNo) throws CustomException {
		CoastalCommissionResultBean coastalCommissionResultBean = new CoastalCommissionResultBean();
		try {
			coastalCommissionResultBean.setlCoastalCommissionBeanView(coastalCommissionService.getCoastalCommissionView(invoiceNo));
			coastalCommissionResultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		return coastalCommissionResultBean;
	}

}
