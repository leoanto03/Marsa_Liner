package com.feedertech.commercial.platsPrice;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/plattsPrice")
public class PlattsPriceController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(PlattsPriceController.class);

	@Autowired
	PlattsPriceService plattsPriceService;
 
	@Autowired
	ServletContext context;

 
	@RequestMapping(value = "/addPort")
	public @ResponseBody PlattsPriceResultBean addClaimVessel(@RequestParam("newPortValue") String port) throws CustomException {
		boolean isSuccess = false;
		PlattsPriceResultBean objResultBean = new PlattsPriceResultBean();
		isSuccess = plattsPriceService.addport(port);
		if (isSuccess)
			objResultBean.setSuccess(true);
		else
			objResultBean.setSuccess(false);

		return objResultBean;
	}
	
	@RequestMapping("/getPlatsPortList")
	public @ResponseBody PlattsPriceResultBean getPlatsPortList() throws CustomException {
		PlattsPriceResultBean plattsPriceResultBean = new PlattsPriceResultBean();

		plattsPriceResultBean.setlPlattsPriceBean(plattsPriceService.getPlatsPortList());
		plattsPriceResultBean.setSuccess(true);
		return plattsPriceResultBean;
	}
	
	@RequestMapping("/insert")
	public @ResponseBody PlattsPriceResultBean insertPlattsPrice(@RequestBody PlattsPriceBean plattsPriceBean) throws CustomException {
		PlattsPriceResultBean plattsPriceResultBean = new PlattsPriceResultBean();
		plattsPriceResultBean.setSuccess(plattsPriceService.insertPlattsPrice(plattsPriceBean));
		return plattsPriceResultBean;
	}
	
	@RequestMapping("/list")
	public @ResponseBody PlattsPriceResultBean getPlattsPriceList(@RequestParam("finYear") String finYear) throws CustomException {
		PlattsPriceResultBean plattsPriceResultBean = new PlattsPriceResultBean();
		plattsPriceResultBean.setlPlattsPrice(plattsPriceService.getPlattsPriceList(finYear));
		plattsPriceResultBean.setSuccess(true);
		return plattsPriceResultBean;
	}
	
	 
	
	  
	@RequestMapping("/getEditData")
	public @ResponseBody PlattsPriceResultBean getEditData(@RequestParam("plattsPriceRefId") String plattsPriceRefId) throws CustomException {
		PlattsPriceResultBean plattsPriceResultBean = new PlattsPriceResultBean();
			plattsPriceResultBean.setPlattsPriceBean(plattsPriceService.getPlattsPrice(plattsPriceRefId));
			plattsPriceResultBean.setSuccess(true);
		return plattsPriceResultBean;
	}
	
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody PlattsPriceResultBean updateplattsPrice(@RequestBody PlattsPriceBean plattsPriceBean) throws CustomException {
		PlattsPriceResultBean plattsPriceResultBean = new PlattsPriceResultBean();
		plattsPriceResultBean.setSuccess(plattsPriceService.updateplattsPrice(plattsPriceBean));
		return plattsPriceResultBean;
	}
	
	@RequestMapping(value = "/delete/{plattsPriceRefId}")
	public @ResponseBody PlattsPriceResultBean deleteplattsPrice(@PathVariable("plattsPriceRefId") String plattsPriceRefId) throws CustomException {
		PlattsPriceResultBean plattsPriceResultBean = new PlattsPriceResultBean();
		plattsPriceResultBean.setSuccess(plattsPriceService.deleteplattsPrice(plattsPriceRefId));
		return plattsPriceResultBean;
	}
	
	@RequestMapping("/sendMail")
	public @ResponseBody PlattsPriceResultBean sendMail(@RequestBody PlattsPriceBean plattsPriceBean) {
		PlattsPriceResultBean plattsPriceResultBean = new PlattsPriceResultBean();
		try {
			plattsPriceResultBean = plattsPriceService.sendMail(plattsPriceBean,ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return plattsPriceResultBean;
	}
	
	@RequestMapping("/search")
	public @ResponseBody PlattsPriceResultBean search(@RequestBody PlattsPriceBean plattsPriceBean) {
		PlattsPriceResultBean plattsPriceResultBean = new PlattsPriceResultBean();
		try {
			plattsPriceResultBean.setlPlattsPrice(plattsPriceService.search(plattsPriceBean));
			plattsPriceResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return plattsPriceResultBean;
	}
	
	
	@RequestMapping(value = "/exportExcel")
	public @ResponseBody PlattsPriceResultBean exportExcel(@RequestBody PlattsPriceBean plattsPriceBean,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		PlattsPriceResultBean objPlattsPriceResultBean = new PlattsPriceResultBean();
		try {
			String fileName = plattsPriceService.excelExport(ConfigurationProps.exportFilesPath,plattsPriceBean);
			objPlattsPriceResultBean.setFileName(fileName);
			objPlattsPriceResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPlattsPriceResultBean;
	}
	
	
	@RequestMapping("/uploadfile")
	public @ResponseBody PlattsPriceResultBean uploadFile(@RequestParam MultipartFile file)
			throws CustomException {
		PlattsPriceResultBean plattsPriceResultBean =new PlattsPriceResultBean();
		String message = "";
		try {
			if (!file.isEmpty()) {
				String fileName = file.getOriginalFilename();
				if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
					message = plattsPriceService.uploadFile(file);
					
					if (message.contains("uploaded successfully!")) {
						plattsPriceResultBean.setSuccess(true);
					} else {
						plattsPriceResultBean.setSuccess(false);
					}

					plattsPriceResultBean.setMessage(message);
				} else {
					plattsPriceResultBean.setSuccess(false);
					message = "Not a valid file format";
					plattsPriceResultBean.setMessage(message);
				}
				}else {
					plattsPriceResultBean.setMessage("Not a valid file Content");
					plattsPriceResultBean.setSuccess(false);
				}
			} catch (Exception e) {
				e.printStackTrace();
				plattsPriceResultBean.setMessage(e.getMessage() + ": Excel file cannot be uploaded");
			}
			return plattsPriceResultBean;
	}

}
