package com.feedertech.commercial.DataBank;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
@Controller
@RequestMapping(value = "app/databank")
public class DataBankController {
	@Autowired
	private DataBankService DataBankService;

	@RequestMapping("/list")
	public @ResponseBody DataBankResultBean getTenderList() throws Exception {
		DataBankResultBean DataBankResultBean = new DataBankResultBean();
		DataBankResultBean.setDataList(DataBankService.getTenderList());
		DataBankResultBean.setSuccess(true);
		return DataBankResultBean;
	}
	@RequestMapping("/add")
	public @ResponseBody DataBankBean addTender(@RequestBody DataBankBean DataBankBean) throws Exception {
		boolean isAdded = false;
		DataBankBean  bean = new DataBankBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		bean = DataBankService.addTender(DataBankBean, userId);
		return bean;
	}
	
	@RequestMapping("/edit")
	public @ResponseBody DataBankResultBean getTenderCalendar(@RequestParam("dbCode") String tenderCalendarId) throws Exception {
		DataBankResultBean DataBankResultBean = new DataBankResultBean();
		DataBankResultBean = DataBankService.getTenderCalendar(tenderCalendarId);
		DataBankResultBean.setSuccess(true);
		return DataBankResultBean;
	}
	@RequestMapping("/update")
	public @ResponseBody DataBankBean updateTenderCalendar(@RequestBody DataBankBean DataBankBean) throws Exception {
		boolean isAdded = false;
		DataBankBean bean = new DataBankBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		bean = DataBankService.updateTenderCalendar(DataBankBean, userId);
		return bean;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody boolean deleteTenderCalendar(@RequestBody String tenderCalendarId) throws Exception {
		boolean isDeleted = false;
		isDeleted = DataBankService.deleteTenderCalendar(tenderCalendarId);
		return isDeleted;
	}
	
	@RequestMapping("/saveuploadfile")
	public @ResponseBody DataBankResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("dbCode") String dbCode, HttpServletRequest request) throws CustomException {
		DataBankResultBean objDataBankResultBean= new DataBankResultBean();
		try {
			 
			String filepath = ConfigurationProps.exportFilesPath+"/"+dbCode;
			String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			DataBankService.insertFiles(dbCode, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objDataBankResultBean;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
