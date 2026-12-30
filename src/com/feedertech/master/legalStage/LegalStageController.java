package com.feedertech.master.legalStage;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping( value= "/api/legalStage")
public class LegalStageController {
	
	@Autowired
	private LegalStageService service;
	
	//GET LIST
	@RequestMapping("/list")
	public List<LegalStageBean> getList() {
	    List<LegalStageBean> legalList = new ArrayList<>();
	    legalList = service.getList();
	    System.out.println("GET list");
	    return legalList;
	}

	
	//Save
	@RequestMapping(value="/insert",method = RequestMethod.POST)
		public @ResponseBody LegalStageBean insert(@RequestBody	LegalStageBean bean){
			
			LegalStageBean objBean =new LegalStageBean();
			
			try {
				objBean = service.insert(bean);
			}catch(Exception e) {
				e.printStackTrace();
			}
			return objBean ;
		
	}
	
	//edit
	@RequestMapping(value="/edit",method = RequestMethod.POST)
	public @ResponseBody LegalStageBean getEdit(@RequestParam("legalCode") String id) {
		
		LegalStageBean LegalStageBean = new LegalStageBean();
		LegalStageBean = service.getEdit(id);
		return LegalStageBean;
		
		
	}
	
	//Update
	@RequestMapping(value="/update",method = RequestMethod.POST)
	public @ResponseBody LegalStageBean update(@RequestBody LegalStageBean bean) {
		
		LegalStageBean obean = new LegalStageBean();
		
		try {
			obean = service.update(bean);
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return obean;
	}
	
	//delete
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



}
