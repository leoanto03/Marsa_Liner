package com.feedertech.master.kpiGradeLogin;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;

@RestController
@RequestMapping( value ="/app/kpiGradeLogin")

public class KpiGradeController {
	@Autowired
	private KpiGradeService service;

	@RequestMapping("/list")
	public List<KpiGradeBean> getList(){
		
		List<KpiGradeBean> gList = new ArrayList<>();
		
		gList = service.getList();
		
		return gList;
	}
	
	@RequestMapping("/actionRequired")
	public List<SelectivityBean> getAction() {
		System.out.println("Get Action Required...");

		List<SelectivityBean> dropdown = new ArrayList<>();

		dropdown = service.getAction();

		return dropdown;
	
	}
	
	@RequestMapping(value="/insert",method = RequestMethod.POST)
	public @ResponseBody KpiGradeBean insert(@RequestBody KpiGradeBean bean) {
		KpiGradeBean objBean = new KpiGradeBean();
		try {
			objBean = service.insert(bean);
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return objBean;
		
		
	}
	
	@RequestMapping(value="/edit",method = RequestMethod.POST)
	public @ResponseBody KpiGradeBean getEdit(@RequestParam("gradeId") String id){
		KpiGradeBean gradebean = new KpiGradeBean();
		    gradebean = service.getEdit(id);
		    
		    return gradebean;
		
	}
	
	@RequestMapping(value = "/update",method = RequestMethod.POST)
	public @ResponseBody KpiGradeBean update(@RequestBody KpiGradeBean bean) {
		KpiGradeBean obean = new KpiGradeBean();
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
	
	
	
	
	@RequestMapping(value = "/allowEditDelete", method = RequestMethod.POST)
	@ResponseBody
	public boolean allow(@RequestBody String gradeId) {
		boolean isSuccess = false;

		try {
			isSuccess = service.allow(gradeId);	
			}catch(Exception e) {
				e.printStackTrace();
			}
		return isSuccess;
	}
	
	@RequestMapping(value="/firstEntry",method = RequestMethod.POST)
	@ResponseBody
	public boolean firstEntry(@RequestBody int cycle) {
		boolean isSuccess = false;

		try {
			isSuccess = service.firstEntry(cycle);	
			}catch(Exception e) {
				e.printStackTrace();
			}
		return isSuccess;
	}
	
	@RequestMapping(value = "/checkInactive", method = RequestMethod.POST)
	@ResponseBody
	public boolean checkInactive(@RequestBody String gradeId) {
		boolean isSuccess = false;

		try {
			isSuccess = service.checkInactive(gradeId);	
			}catch(Exception e) {
				e.printStackTrace();
			}
		return isSuccess;
	}
	
	


}
