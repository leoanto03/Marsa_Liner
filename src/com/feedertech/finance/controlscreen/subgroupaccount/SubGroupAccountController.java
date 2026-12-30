package com.feedertech.finance.controlscreen.subgroupaccount;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/subgroupacct")
public class SubGroupAccountController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(SubGroupAccountController.class);

	@Autowired
	private SubGroupAccountService subGroupAccountService;

	@RequestMapping("/getGrpHdDrpDwn")
	public @ResponseBody SubGroupAccountResultListBean getGrpHdDrpDwn() throws CustomException {
		SubGroupAccountResultListBean lgetGrpHdList = new SubGroupAccountResultListBean();
		try {
			lgetGrpHdList = subGroupAccountService.getGrpHeadDrpDwn();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return lgetGrpHdList;
	}

	@RequestMapping(value = "/add")
	public @ResponseBody boolean addSubGroupAccount(@RequestBody SubGroupAccountBean objSubGroupAccountBean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		boolean isAdded = false;
		SubGroupAccountResultListBean objSubGrpAcctResultBean = new SubGroupAccountResultListBean();

		try {
			isAdded = subGroupAccountService.addSubGroupAccount(objSubGroupAccountBean, userId);

			if (isAdded) {
				try {
					int offset = 0;
					int limit = 0;
					objSubGrpAcctResultBean.setObjSubGroupAccountBeanBean(subGroupAccountService.getSubGroupAccountList(limit, offset));
					objSubGrpAcctResultBean.setSuccess(true);
				} catch (Exception e) {
					//LOGGER.error("Error", e);
					throw new CustomException();
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return isAdded;
	}

	@RequestMapping("/list")
	public @ResponseBody SubGroupAccountResultListBean getSubGroupAccountList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException {
		SubGroupAccountResultListBean objSubGrpAcctResultBean = new SubGroupAccountResultListBean();
		if (offset < 5000) {
			try {
				objSubGrpAcctResultBean.setObjSubGroupAccountBeanBean(subGroupAccountService.getSubGroupAccountList(limit, offset));
				objSubGrpAcctResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objSubGrpAcctResultBean;
	}

	@RequestMapping("/edit")
	public @ResponseBody SubGroupAccountResultListBean getSubGroupAccountEditData(@RequestBody int subGroupHeadCode) throws CustomException {
		SubGroupAccountResultListBean objSubGrpAcctResultBean = new SubGroupAccountResultListBean();
		try {
			objSubGrpAcctResultBean.setObjSubGroupAccountBeanBean(subGroupAccountService.getSubGroupAccountEditData(subGroupHeadCode));
			objSubGrpAcctResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objSubGrpAcctResultBean;
	}

	@RequestMapping(value = "/update")
	public @ResponseBody boolean updateSubGroupAccount(@RequestBody SubGroupAccountBean objSubGroupAccountBean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		boolean isAdded = false;
		SubGroupAccountResultListBean objSubGrpAcctResultBean = new SubGroupAccountResultListBean();

		try {
			isAdded = subGroupAccountService.updateSubGroupAccount(objSubGroupAccountBean, userId);

			if (isAdded) {
				try {
					int offset = 0;
					int limit = 0;
					objSubGrpAcctResultBean.setObjSubGroupAccountBeanBean(subGroupAccountService.getSubGroupAccountList(limit, offset));
					objSubGrpAcctResultBean.setSuccess(true);
				} catch (Exception e) {
					//LOGGER.error("Error", e);
					throw new CustomException();
				}
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return isAdded;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteSubGroupAccount(@RequestBody String subGroupHeadCode) throws Exception {
		boolean isDeleted = false;
		isDeleted = subGroupAccountService.deleteSubGroupAccount(subGroupHeadCode);
		return isDeleted;
	}
	
	
	@RequestMapping("/accountcode")
	public @ResponseBody SubGroupAccountResultListBean getAccountcode(@RequestParam("subgroup") String subgroup) throws CustomException {
		SubGroupAccountResultListBean objSubGrpAcctResultBean = new SubGroupAccountResultListBean();
		
			try {
				objSubGrpAcctResultBean.setObjSubGroupAccountBeanBean(subGroupAccountService.getAccountcode(subgroup));
				objSubGrpAcctResultBean.setSuccess(true);
			} catch (Exception e) {
				
				throw new CustomException();
			
		}
		return objSubGrpAcctResultBean;
	}
	
	
}
