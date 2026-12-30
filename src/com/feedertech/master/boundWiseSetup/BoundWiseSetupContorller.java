package com.feedertech.master.boundWiseSetup;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("app/boundwise")
public class BoundWiseSetupContorller {

	 @Autowired
	    private BoundWiseSetupService boundwisesetupservice;
	 
	 @RequestMapping("/add")
		public BoundWiseSetupResultBean add(@RequestBody BoundWiseSetupBean boundwwisebean) {
		 BoundWiseSetupResultBean result = new BoundWiseSetupResultBean();
			try {
				result = boundwisesetupservice.add(boundwwisebean);
			} catch (Exception e) {
				e.printStackTrace();
			}
			return result;
		}
	 
	 @RequestMapping(value = "/List", method = RequestMethod.GET)
	    public BoundWiseSetupResultBean getAgentList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) {
		 BoundWiseSetupResultBean resultBean = new BoundWiseSetupResultBean();
	        try {
	            resultBean.setList(boundwisesetupservice.getList(limit, offset));
	            resultBean.setSuccess(true);
	        } catch (Exception e) {
	            e.printStackTrace();
	            resultBean.setSuccess(false);
	            resultBean.setMessage("Error retrieving agent list.");
	        }
	        return resultBean;
	    }
}