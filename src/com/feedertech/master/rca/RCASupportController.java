package com.feedertech.master.rca;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;


@RestController
@RequestMapping(value = "app/RCASupport")
public class RCASupportController {

	@Autowired
	private RCASupportService RCASupportService;
	
	
	//getsector details
	@RequestMapping("/getissueId")
	public @ResponseBody RCASupportResultBean getissueIddetails() throws CustomException {
		RCASupportResultBean resultBean = new RCASupportResultBean();
		try {
			resultBean = RCASupportService.getissueId();
			
		} catch (Exception e) {
			
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}
	
	@RequestMapping("/getAutoGenissueId")
	public @ResponseBody RCASupportResultBean getAutoGenissueIddetails() throws CustomException {
		RCASupportResultBean resultBean = new RCASupportResultBean();
		try {
			resultBean = RCASupportService.getAutoGenissueId();
			
		} catch (Exception e) {
			
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}
	
	
	@RequestMapping(value = "/getTicketsDeatils")
	public RCASupportResultBean getTicketsDeatils(@RequestParam("ticketId") String ticketId) {

		RCASupportResultBean objResultBean = new RCASupportResultBean();

		objResultBean = RCASupportService.getTicketsDeatils(ticketId);

		return objResultBean;
	}
	
	
	@RequestMapping(value = "/save", method = RequestMethod.POST, consumes = { "multipart/form-data" })
	public @ResponseBody RCASupportResultBean saveWithFile(@RequestPart("RCASupportBean") RCASupportBean rcaSupportBeanobj,
	        @RequestPart(value = "file", required = false) MultipartFile[] files, HttpServletRequest request) {
		
		RCASupportResultBean objResultBean = new RCASupportResultBean();
		
		try {
			objResultBean = RCASupportService.saveWithFile(rcaSupportBeanobj,files);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return objResultBean;
	}
	
	@RequestMapping("/list")
	public @ResponseBody RCASupportResultBean getrcaSupportTabSummary(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		RCASupportResultBean objResultBean = new RCASupportResultBean();

		try {
	        if (offset < 5000) {
	            List<RCASupportBean> list = RCASupportService.getrcaSupportTabSummary(limit, offset);
	            objResultBean.setlRCASupportBean(list);
	            objResultBean.setSuccess(true);
	        } else {
	            objResultBean.setSuccess(false);
	            objResultBean.setMessage("Offset exceeds the limit.");
	        }
	    } catch (Exception e) {
	        objResultBean.setSuccess(false);
	        objResultBean.setMessage("Error occurred while fetching data.");
	        e.printStackTrace();
	    }

	    return objResultBean;
	}
	
	@RequestMapping("/edit")
	public @ResponseBody RCASupportResultBean geteditrcaSupportTabSummary(@RequestBody String dNo) throws CustomException {
		RCASupportResultBean supportBeanListobj = new RCASupportResultBean();
		try {
			supportBeanListobj = RCASupportService.geteditrcaSupportTabSummary(dNo);
			supportBeanListobj.setSuccess(true);
		} catch (Exception e) {
			supportBeanListobj.setSuccess(false);
			 e.printStackTrace();
		}
		return supportBeanListobj;
	}
	
	@RequestMapping(value = "/update", method = RequestMethod.POST, consumes = { "multipart/form-data" })
	public @ResponseBody RCASupportResultBean updateWithdata(@RequestPart("RCASupportBean") RCASupportBean rcaSupportBeanobj,
	        @RequestPart(value = "file", required = false) MultipartFile[] files, HttpServletRequest request) {
		
		RCASupportResultBean objResultBean = new RCASupportResultBean();
		
		try {
			objResultBean = RCASupportService.updateWithdata(rcaSupportBeanobj,files);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return objResultBean;
	}
	
		@RequestMapping("/getRunningVoyageList")
	    public RCASupportResultBean getRunningVoyageList() throws Exception {
	        RCASupportResultBean supportBeanListobj = new RCASupportResultBean();
	        try {
	            List<RunningVoyageBean> runningVoyageList = RCASupportService.getRunningVoyageList();
	            supportBeanListobj.setRunningVoyageList(runningVoyageList);
	            supportBeanListobj.setSuccess(true);
	        } catch (Exception e) {
	            supportBeanListobj.setSuccess(false);
	            throw new CustomException();
	        }
	        return supportBeanListobj;
	    }
}
