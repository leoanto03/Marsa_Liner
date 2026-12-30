package com.feedertech.commercial.vesselcharteringdetail;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.util.CustomException;
@RestController 
@RequestMapping(value = "app/vesselcharteringdetail")
public class VesselcharteringdetailController { 

	@Autowired
	VesselcharteringdetailService vesselcharterdetailservice;
	
	@RequestMapping(value = "/add")
	public @ResponseBody VesselcharteringdetailBean create(@RequestBody VesselcharteringdetailBean detailtab) {
		VesselcharteringdetailBean Bean = new VesselcharteringdetailBean();
		try {
			Bean =vesselcharterdetailservice.add(detailtab);
			// Bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return Bean;
	}    

	@RequestMapping("/getlist") 
	public @ResponseBody VesselcharteringdetailBean getTenderList() throws Exception {
		VesselcharteringdetailBean VesselcharteringdetailBean = new VesselcharteringdetailBean();
		VesselcharteringdetailBean = vesselcharterdetailservice.getTenderList();
		VesselcharteringdetailBean.setSuccess(true);
		return VesselcharteringdetailBean;
	}
	
    
	@RequestMapping("/edit")
	public @ResponseBody VesselcharteringdetailBean editQuotation(@RequestParam("charterid") String charterid) throws CustomException {
		VesselcharteringdetailBean objVesselcharteringdetailBean= new VesselcharteringdetailBean();

		objVesselcharteringdetailBean = vesselcharterdetailservice.edit(charterid);

		return objVesselcharteringdetailBean;
	}
  
	@RequestMapping("/update")
	public @ResponseBody VesselcharteringdetailBean Update(@RequestBody VesselcharteringdetailBean  detailtab) {
		VesselcharteringdetailBean bean = new VesselcharteringdetailBean();
		try {
			bean = vesselcharterdetailservice.update(detailtab);
			bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;

	}  
	
	@RequestMapping("/delete")
	public @ResponseBody boolean deleteline(@RequestParam ("vesselCode") String vesselCode) {
		boolean isdeleted = false;
		try {
			isdeleted =vesselcharterdetailservice.delete(vesselCode);
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isdeleted;

	}

	
}
