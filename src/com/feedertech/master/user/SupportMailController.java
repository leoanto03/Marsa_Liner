package com.feedertech.master.user;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;



@Controller
@RequestMapping(value = "app/supportMail")
public class SupportMailController {

	@Autowired
	private SupportMailService supportMailService;
	
	@RequestMapping(value = "/pushToDB")
	public @ResponseBody boolean pushToDB() throws Exception {
		boolean isSuccess = false;
		isSuccess = supportMailService.pushToDB();
		return isSuccess;
	}

	@RequestMapping(value = "/mailRead", method = RequestMethod.POST)
	public @ResponseBody boolean getMail(@RequestBody SupportMail supportMail) throws Exception {
		boolean isSuccess = false;
		isSuccess = supportMailService.getMail(supportMail);
		return isSuccess;
	}
	
	@RequestMapping(value = "/list", method = RequestMethod.POST)
	public @ResponseBody List<SupportMailPop> getList(@RequestBody SupportMail supportMail) throws Exception {
		List<SupportMailPop> list = new ArrayList<SupportMailPop>();
		list = supportMailService.getList(supportMail);
		return list;
	}
	
	@RequestMapping(value = "/edit", method = RequestMethod.POST)
	public @ResponseBody SupportMailPop getEditList(@RequestBody SupportMailPop supportMail) throws Exception {
		supportMail = supportMailService.getEditList(supportMail);
		return supportMail;
	}
	
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody boolean update(@RequestBody SupportMailPop supportMail) throws Exception {
		boolean isSuccess = false;
		isSuccess = supportMailService.update(supportMail);
		return isSuccess;
	}
	
	
	@RequestMapping(value = "/list1", method = RequestMethod.POST)
	public @ResponseBody List<SupportMailPop> getSummaryList(@RequestBody SupportMail supportMail) throws Exception {
		List<SupportMailPop> list = new ArrayList<SupportMailPop>();
		list = supportMailService.getList(supportMail);
		return list;
	} 
	@RequestMapping(value = "/excelExport", method = RequestMethod.POST)
	public @ResponseBody boolean getExcelExport(@RequestBody SupportMail supportMail) throws Exception {
		boolean isSuccess = false;
		isSuccess = supportMailService.getExcelExport(supportMail);
		return isSuccess;
	}
	
	
}