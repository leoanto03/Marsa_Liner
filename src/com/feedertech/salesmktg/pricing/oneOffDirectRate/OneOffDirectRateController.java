package com.feedertech.salesmktg.pricing.oneOffDirectRate;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/oneOffDirect")
public class OneOffDirectRateController {

	@Autowired
	OneOffDirectRateService oneOffService;

	@Value("${report.export.files.absolutePath}")
	private String absPath;
	
	@RequestMapping(value = "/getCustCatgo", method = RequestMethod.POST)
	public @ResponseBody List getCustomerList(@RequestBody String customerName) throws CustomException {
		List CustomerList = new ArrayList();
		try {
			CustomerList = oneOffService.getCustomerList(customerName);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return CustomerList;
	}

	@RequestMapping(value = "/add")
	public @ResponseBody OneOffDirectRateBean create(@RequestBody OneOffDirectRateBean oneOff) {
		OneOffDirectRateBean Bean = new OneOffDirectRateBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			Bean = oneOffService.add(oneOff, userId);
			// Bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return Bean;
	}

	@RequestMapping(value = "/list", method = RequestMethod.POST)
	public @ResponseBody OneOffDirectRateBean getlist(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {

		OneOffDirectRateBean objagencybean = new OneOffDirectRateBean();
		try {
			objagencybean.setlOneOffDirectRateBean(oneOffService.getList(limit, offset));
			objagencybean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objagencybean;
	}

	@RequestMapping("/edit")
	public @ResponseBody OneOffDirectRateBean getEdit(@RequestBody String odrId) throws Exception {

		OneOffDirectRateBean bean = new OneOffDirectRateBean();
		bean = oneOffService.getEdit(odrId);
		// bean.setSuccess(true);

		return bean;

	}
	
	@RequestMapping("/viewdraft")
	public @ResponseBody OneOffDirectRateBean getViewdraft(@RequestBody String odrId) throws Exception {

		OneOffDirectRateBean bean = new OneOffDirectRateBean();
		bean = oneOffService.getViewdraft(odrId);
		// bean.setSuccess(true);

		return bean;

	}

	@RequestMapping(value = "/update")
	public @ResponseBody OneOffDirectRateBean Update(@RequestBody OneOffDirectRateBean oneOff) {
		OneOffDirectRateBean bean = new OneOffDirectRateBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			bean = oneOffService.update(oneOff, userId);
			
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;

	}
	
	@RequestMapping("/updatedraft")
	public @ResponseBody OneOffDirectRateBean updatedraft(@RequestBody OneOffDirectRateBean oneOff, HttpServletRequest request) throws CustomException {
		OneOffDirectRateBean bean = new OneOffDirectRateBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			bean = oneOffService.updatedraft(oneOff, request);
			
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}
	
	@RequestMapping("/updateapprovedraft")
	public @ResponseBody OneOffDirectRateBean updateapprovedraft(@RequestBody OneOffDirectRateBean oneOff, HttpServletRequest request) throws CustomException {
		OneOffDirectRateBean bean = new OneOffDirectRateBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			bean = oneOffService.updateapprovedraft(oneOff, request);
			
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}
	
	@RequestMapping("/rejectdraft")
	public @ResponseBody OneOffDirectRateBean rejectdraft(@RequestBody OneOffDirectRateBean oneOff, HttpServletRequest request) throws CustomException {
		OneOffDirectRateBean bean = new OneOffDirectRateBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			bean = oneOffService.rejectdraft(oneOff, request);
			
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}

	@RequestMapping(value = "/delete")
	public @ResponseBody boolean deleteline(@RequestBody String oneOff) {
		boolean isdeleted = false;
		try {
			isdeleted = oneOffService.delete(oneOff);
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isdeleted;

	}

	@RequestMapping("/getPortByISO")
	public @ResponseBody OneOffDirectRateResultBean getPortByISO(@RequestParam String portIso) throws CustomException {
		OneOffDirectRateResultBean portl = new OneOffDirectRateResultBean();
		try {
			portl.setPortList(oneOffService.getPortByIso(portIso));
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return portl;
	}

	@RequestMapping(value = "/getSailingDate")
	public @ResponseBody OneOffDirectRateBean getSailingDate(@RequestParam("pol") String port, @RequestParam("voyage") String voyage) {
		OneOffDirectRateBean bean = new OneOffDirectRateBean();

		try {
			bean = oneOffService.getSailingDate(port, voyage);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;

	}

	@RequestMapping("/saveuploadfile")
	public @ResponseBody OneOffDirectRateResultBean saveuploadfile(@RequestParam("file") MultipartFile file, @RequestParam("odrId") String odrId, HttpServletRequest request)
			throws CustomException {
		OneOffDirectRateResultBean objOneOffDirectRateResultBean = new OneOffDirectRateResultBean();

		String filepath = "";
		try {

			filepath = absPath+"ONEOFFDIRECTRATE/" + odrId;

			String path = filepath + "/" + FileNameUtil.sanitize(file.getOriginalFilename());

		    File directory = new File(filepath);
		    if (! directory.exists()){
		        directory.mkdirs();
		        // If you require it to make the entire directory path including parents,
		        // use directory.mkdirs(); here instead.
		    }
			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();

			oneOffService.insertFiles(odrId, FileNameUtil.sanitize(file.getOriginalFilename()), filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objOneOffDirectRateResultBean;
	}

	@RequestMapping("/getPortISoCodeList")
	public @ResponseBody OneOffDirectRateResultBean getPortISoCodeList() throws CustomException {
		OneOffDirectRateResultBean portl = new OneOffDirectRateResultBean();
		try {
			portl.setPortIsoList(oneOffService.getPortISoCodeList());
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return portl;
	}
	
}
