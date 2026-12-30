	package com.feedertech.master.user.recentlyChanged;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/recentlyChanged")
public class RecentlyChangedController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(RecentlyChangedController.class);

	@Autowired
	private RecentlyChangedService recentlyChangedService;

	@RequestMapping("/list")
	public @ResponseBody RecentlyChangedResultBean getRecentlyChangedList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException {
		RecentlyChangedResultBean objRecentlyChangedResultBean = new RecentlyChangedResultBean();
		try {
			objRecentlyChangedResultBean.setlRecentlyChangedBean(recentlyChangedService.getRecentlyChangedList(limit, offset));
			objRecentlyChangedResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objRecentlyChangedResultBean;
	}
	
	@RequestMapping("/formNameList")
	public @ResponseBody List<RecentlyChangedBean> getFormNameList() throws CustomException {
		List<RecentlyChangedBean> formNameList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			
			formNameList = recentlyChangedService.getFormNameList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return formNameList;
	}

	@RequestMapping("/save") 
	public @ResponseBody RecentlyChangedBean saveRecentlyChangedList(@RequestBody RecentlyChangedBean objRecentlyChangedBean) throws CustomException {
 		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		RecentlyChangedBean rbean = new RecentlyChangedBean();
		try {

			rbean = recentlyChangedService.saveRecentlyChangedList(objRecentlyChangedBean);
 
		} catch (Exception e) {
			throw new CustomException();
		}

		return rbean;
	}

	@RequestMapping("/update")
	public @ResponseBody RecentlyChangedBean updateRecentlyChangedList(@RequestBody RecentlyChangedBean objRecentlyChangedBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		RecentlyChangedBean rbean = new RecentlyChangedBean();
		try {

			rbean = recentlyChangedService.updateRecentlyChangedList(objRecentlyChangedBean);
			
		} catch (Exception e) {
			throw new CustomException();
		}

		return rbean;
	}

	@RequestMapping("/edit")
	public @ResponseBody RecentlyChangedBean editRecentlyChangedList(@RequestBody String recentlyChangedCode) throws Exception {
		RecentlyChangedBean objRateBean = new RecentlyChangedBean();
		objRateBean = recentlyChangedService.editRecentlyChangedList(recentlyChangedCode);

		return objRateBean;
	}

	

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteRecentlyChangedList(@RequestBody String rCCode) throws Exception {
		boolean isDeleted = false;
		isDeleted = recentlyChangedService.deleteRecentlyChangedList(rCCode);
		return isDeleted;
	}

	
	@RequestMapping("/marqueelist") 
	public @ResponseBody RecentlyChangedBean marqueeList() throws CustomException {
 		
		RecentlyChangedBean rbean = new RecentlyChangedBean();
		try {

			rbean = recentlyChangedService.marqueeList(rbean);
 
		} catch (Exception e) {
			throw new CustomException();
		}

		return rbean;
	}
	
	
}