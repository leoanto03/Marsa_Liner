package com.feedertech.master.kpiCategories;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.util.ConfigurationProps;

@RestController
@RequestMapping(value ="/app/kpiCategories")

public class kpiCategoriesController {
	
	@Autowired
	private KpiCategoriesService service;

	@RequestMapping("/list")
	public List<KpiCategoriesBean> getList(){
		
		List<KpiCategoriesBean> kpList = new ArrayList<>();
		
		kpList = service.getList();
		
		return kpList;
	}
	
	
	
	
	@RequestMapping(value="/insert",method = RequestMethod.POST)
	public @ResponseBody KpiCategoriesBean insert(@RequestBody KpiCategoriesBean bean) {
		KpiCategoriesBean objBean = new KpiCategoriesBean();
		try {
			objBean = service.insert(bean);
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return objBean;
		
		
	}
	
	
	
	@RequestMapping(value="/edit",method = RequestMethod.POST)
	public @ResponseBody KpiCategoriesBean getEdit(@RequestParam("catcode") String id){
		    KpiCategoriesBean kpibean = new KpiCategoriesBean();
		    kpibean = service.getEdit(id);
		    
		    return kpibean;
		
	}
	
	@RequestMapping(value = "/update",method = RequestMethod.POST)
	public @ResponseBody KpiCategoriesBean update(@RequestBody KpiCategoriesBean bean) {
		KpiCategoriesBean obean = new KpiCategoriesBean();
		try {
			obean = service.update(bean);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return obean;
	}
	
	@RequestMapping(value="/delete",method = RequestMethod.POST)
	public @ResponseBody boolean delete(@RequestBody String id) {
		boolean isDeleted = false;

		try {
			isDeleted = service.delete(id);	
			}catch(Exception e) {
				e.printStackTrace();
			}
		return isDeleted;
	}
	@RequestMapping(value = "/excelExport", method = RequestMethod.POST)
	public @ResponseBody boolean ExportExcel(@RequestBody KpiCategoriesBean kpBean, HttpServletRequest request,
			HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			isSuccess = service.ExportExcel(ConfigurationProps.exportFilesPath, kpBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
	



}
