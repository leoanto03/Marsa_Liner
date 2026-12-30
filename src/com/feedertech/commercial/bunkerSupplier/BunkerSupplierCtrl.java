package com.feedertech.commercial.bunkerSupplier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping(value = "app/bunkerSup")
public class BunkerSupplierCtrl {
	
	@Autowired
	BunkerSupplierService bunkerSup;
	
	@RequestMapping("/list")
	public @ResponseBody BunkerSupplierListBean getList() {
		BunkerSupplierListBean lBean = new BunkerSupplierListBean();
		try {
			lBean = bunkerSup.getList();
		}catch(Exception e) {
			e.printStackTrace();
		}		
		return lBean;
	}
	

}
