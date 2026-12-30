package com.feedertech.master.phc.phcexclusion;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/phcexclusion")
public class PhcExclusionController {

	// //private final static Logger LOGGER = (Logger)
	// LoggerFactory.getLogger(PhcExclusionController.class);

	@Autowired
	private PhcExclusionService phcExclusionService;

	@RequestMapping("/list")
	public @ResponseBody PhcExclusionResultBean getList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		PhcExclusionResultBean phcExclusion = new PhcExclusionResultBean();
		try {
			phcExclusion.setlRphcExclusionBean(phcExclusionService.getList(limit, offset));
			phcExclusion.setSuccess(true);
		} catch (Exception e) {

			throw new CustomException();
		}
		return phcExclusion;
	}

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody BasicResultBean addphc(@RequestBody PhcExclusionBean objAccountHeadMasterBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		BasicResultBean resultBean = new BasicResultBean();
		resultBean.setSuccess(false);
		try {
			resultBean = phcExclusionService.addphc(objAccountHeadMasterBean, userId);
		} catch (Exception e) {
			throw new CustomException();
		}
		return resultBean;
	}

	@RequestMapping("/edit")
	public @ResponseBody PhcExclusionBean editphc(@RequestBody int id) throws CustomException {
		PhcExclusionBean objAccountHeadMasterBean = new PhcExclusionBean();
		try {
			objAccountHeadMasterBean = phcExclusionService.getAccountHeadValues(id);
			objAccountHeadMasterBean.setEdit(true);
		} catch (Exception e) {
			objAccountHeadMasterBean.setEdit(false);

			throw new CustomException();
		}
		return objAccountHeadMasterBean;
	}

	@RequestMapping("/portSeqList")
	public @ResponseBody PhcExclusionResultBean portSeqList(@RequestBody String mlo) throws CustomException {
		PhcExclusionResultBean resultBean = new PhcExclusionResultBean();
		try {
			resultBean = phcExclusionService.portSeqList(mlo);
		} catch (Exception e) {
			throw new CustomException();
		}
		return resultBean;
	}
	
	@RequestMapping(value = "/update" , method = RequestMethod.POST)
	public  @ResponseBody PhcExclusionResultBean updatephc(@RequestBody PhcExclusionBean objBean) {
		PhcExclusionResultBean objFeeCategoryResultBean = new PhcExclusionResultBean();
		try {
			objFeeCategoryResultBean=(phcExclusionService.updatephc(objBean));
		}catch (Exception e) {
			e.printStackTrace();
		}
		return objFeeCategoryResultBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deletephc(@RequestBody int id) throws Exception {
		boolean isDeleted = false;
		isDeleted = phcExclusionService.deletephc(id);
		return isDeleted;
	}
	@RequestMapping("/excelexport")
	public @ResponseBody PhcExclusionResultBean excelexport(@RequestBody String filename) {
		PhcExclusionResultBean resultBean = new PhcExclusionResultBean();
		try {
			System.out.println(filename);
			resultBean.setlRphcExclusionBean(phcExclusionService.getList(0, 10000));
		System.out.println(resultBean.getlRphcExclusionBean().size());
			phcExclusionService.excelexport(resultBean.getlRphcExclusionBean(), ConfigurationProps.exportFilesPath,filename);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
}
