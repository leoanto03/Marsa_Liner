package com.feedertech.operations.loading.loadingWorkOrder;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;


	
	

@Controller
@RequestMapping(value = "app/loadingWorkorder")

public class LoadingWorkorderController {

	@Autowired
	private LoadingWorkorderService ObjLoadingWorkorderService;
	
	@RequestMapping("/list")
	public @ResponseBody List<LoadingWorkorderBean> getStateList() {
		System.out.println("Get Loading Work Order...");
		List<LoadingWorkorderBean> detentionList = new ArrayList<>();
		detentionList = ObjLoadingWorkorderService.getInbound();
		return detentionList;
	}
	
	@RequestMapping(value = "/search" ,method = RequestMethod.POST)
	public @ResponseBody List<LoadingWorkorderBean>  search(@RequestBody LoadingWorkorderBean ObjPhcWorkorderBean) {
		System.out.println("Get Loading Work Order Search...");
		List<LoadingWorkorderBean> detentionList = new ArrayList<>();
		try {
			detentionList = ObjLoadingWorkorderService.search(ObjPhcWorkorderBean);
		} catch (Exception e) {
			e.printStackTrace();
		} 
		return detentionList;

	}
	
	@RequestMapping(value = "/update" ,method = RequestMethod.POST)
	public @ResponseBody LoadingWorkorderBean update(@RequestBody LoadingWorkorderBean ObjPhcWorkorderBean) {
		LoadingWorkorderBean bean = new LoadingWorkorderBean();
		try {
			bean = ObjLoadingWorkorderService.update(ObjPhcWorkorderBean);
		} catch (Exception e) {

			e.printStackTrace();
		} 
		return bean;

	}


}
