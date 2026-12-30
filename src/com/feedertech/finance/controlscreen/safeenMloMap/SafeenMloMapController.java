package com.feedertech.finance.controlscreen.safeenMloMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping(value="app/safeenmlomap")
public class SafeenMloMapController {
	
	@Autowired
	SafeenMloMapService safmlo;
	
	@RequestMapping("/getMloList")
	public @ResponseBody SafeenMloMapResultBean getMloList(){
		SafeenMloMapResultBean rBean = new SafeenMloMapResultBean();
		try {
			rBean = safmlo.getMloList();			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;		
	}
	
	@RequestMapping("/save")
	public @ResponseBody SafeenMloMapResultBean saveMloMap(@RequestBody SafeenMloMapBean objBean){
		SafeenMloMapResultBean rBean = new SafeenMloMapResultBean();
		try {
			rBean = safmlo.saveMloMap(objBean);			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;		
	}
	
	@RequestMapping("/getList")
	public @ResponseBody SafeenMloMapResultBean getList(){
		SafeenMloMapResultBean rBean = new SafeenMloMapResultBean();
		try {
			rBean = safmlo.getList();			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;		
	}

}
