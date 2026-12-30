package com.feedertech.finance.controlscreen.claimapprovermapping;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserMasterResultBean;


@Controller
@RequestMapping(value = "app/claimapprovermapping")
public class claimApproverMappingController {
	
	//private final static Logger LOGGER = LoggerFactory.getLogger(claimApproverMappingController.class);

	@Autowired
	private claimApproverMappingService objClaimApproverMappingService;
	
	
	
	@RequestMapping(value = "/claimApproverMappingList")
	public @ResponseBody claimApproverMappingBean getclaimApproverMappingList() throws CustomException {
		claimApproverMappingBean claimApproverMappingBean = new claimApproverMappingBean();
		
		claimApproverMappingBean = objClaimApproverMappingService.getclaimApproverMappingList();
		claimApproverMappingBean.setSuccess(true);
		
		return claimApproverMappingBean;
	}	
	
	@RequestMapping(value = "/approverMailList")
	public @ResponseBody List<SelectivityBean> approverMailList() {
		List<SelectivityBean> lapproverMailList = new ArrayList<>();
		claimApproverMappingBean objClaimApproverMappingBean = new claimApproverMappingBean();
		try {
			try {
				lapproverMailList = objClaimApproverMappingService.approverMailList();
				objClaimApproverMappingBean.setSuccess(true);
			} catch (Exception e) {
				objClaimApproverMappingBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return lapproverMailList;
	}
	
	
	@RequestMapping(value = "/departmentList")
	public @ResponseBody List<SelectivityBean> departmentList() {
		List<SelectivityBean> ldepartmentList = new ArrayList<>();
		claimApproverMappingBean objClaimApproverMappingBean = new claimApproverMappingBean();
		try {
			try {
				ldepartmentList = objClaimApproverMappingService.departmentList();
				objClaimApproverMappingBean.setSuccess(true);
			} catch (Exception e) {
				objClaimApproverMappingBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return ldepartmentList;
	}
	
	@RequestMapping("/userlist")
	public @ResponseBody UserMasterResultBean userCompModList(HttpServletRequest request) throws Exception {
		UserMasterResultBean objUserMasterResultBean = new UserMasterResultBean();
		objUserMasterResultBean.setlUserMasterBean(objClaimApproverMappingService.getUserList());
		objUserMasterResultBean.setSuccess(true);
		return objUserMasterResultBean;
	}
	
	
	  @RequestMapping(value="/getEmpDtl") 
	  public @ResponseBody claimApproverMappingBean getEmpDtl(@RequestParam String empId) {
		  claimApproverMappingBean approverMappingBean = new  claimApproverMappingBean(); 
		  try { 
			  		approverMappingBean = objClaimApproverMappingService.getEmpDtl(empId);
			  		approverMappingBean.setSuccess(true);
	  
		  }catch (Exception e) { 
			  e.printStackTrace(); 
			  } 
		  return approverMappingBean;
	  }
	 
	
	/*
	 * @RequestMapping(value = "/getEmpDtl") public @ResponseBody
	 * List<SelectivityBean> getEmpDtl(@RequestParam String empId) {
	 * List<SelectivityBean> lemployee = new ArrayList<>();
	 * claimApproverMappingBean objClaimApproverMappingBean = new
	 * claimApproverMappingBean(); try { try { lemployee =
	 * objClaimApproverMappingService.getEmpDtl(empId);
	 * objClaimApproverMappingBean.setSuccess(true); } catch (Exception e) {
	 * objClaimApproverMappingBean.setSuccess(false); throw new
	 * CustomException(); }
	 * 
	 * } catch (Exception e) { }
	 * 
	 * return lemployee; }
	 */
	
	
	@RequestMapping(value="/save")
	public @ResponseBody claimApproverMappingBean save(@RequestBody claimApproverMappingBean claimApproverMappingBean) {
		claimApproverMappingBean approverMappingBean = new claimApproverMappingBean();
		try {
			approverMappingBean = objClaimApproverMappingService.save(claimApproverMappingBean);
			//approverMappingBean.setSuccess(true);
		}catch (Exception e) {
			e.printStackTrace();
		}
		return approverMappingBean;
	}
	
	@RequestMapping(value="/edit")
	public @ResponseBody claimApproverMappingBean edit(@RequestBody claimApproverMappingBean claimApproverMappingBean) {
		claimApproverMappingBean approverMappingBean = new claimApproverMappingBean();
		try {
			approverMappingBean = objClaimApproverMappingService.edit(claimApproverMappingBean);
			//approverMappingBean.setSuccess(true);
		}catch (Exception e) {
			e.printStackTrace();
		}
		return approverMappingBean;
	}	
	
	@RequestMapping(value="/delete")
	public @ResponseBody claimApproverMappingBean delete(@RequestBody String claimApproverMappingId) {
		claimApproverMappingBean approverMappingBean = new claimApproverMappingBean();
		try {
			approverMappingBean = objClaimApproverMappingService.delete(claimApproverMappingId);
			approverMappingBean.setSuccess(true);
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return approverMappingBean;
	}
}
