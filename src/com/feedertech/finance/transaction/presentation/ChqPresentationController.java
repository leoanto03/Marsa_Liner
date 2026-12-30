package com.feedertech.finance.transaction.presentation;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/chqPresentation")
public class ChqPresentationController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ChqPresentationController.class);

	@Autowired
	private ChqPresentationService chqPresentationService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public @ResponseBody ChqPresentationResultBean getPresentationList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		ChqPresentationResultBean objChqPresentationBean = new ChqPresentationResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objChqPresentationBean.setSwapMasterList(chqPresentationService.getPresentationHdrList(limit, offset, formCode, userId));
			objChqPresentationBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0252", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objChqPresentationBean;
	}

	@RequestMapping("/save")
	public @ResponseBody ChqPresentationResultBean savePresentation(@RequestBody ChqPresentationBean chqPresentationBean) throws CustomException {
		boolean isSuccess = false;
		ChqPresentationResultBean objChqPresentationBean = new ChqPresentationResultBean();
		try {
			objChqPresentationBean = chqPresentationService.savePresentation(chqPresentationBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objChqPresentationBean;
	}

	@RequestMapping("/realisationList")
	public @ResponseBody ChqPresentationResultBean getRealisationList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException {
		ChqPresentationResultBean objChqPresentationBean = new ChqPresentationResultBean();
		try {

			objChqPresentationBean.setSwapMasterList(chqPresentationService.getRealisationList(limit, offset));
			objChqPresentationBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0256", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objChqPresentationBean;
	}

	@RequestMapping("/getPresentationList")
	public @ResponseBody List<ChqPresentationBean> getPresentationList() throws CustomException {
		List<ChqPresentationBean> alChqPresentationBean = new ArrayList<>();
		try {

			alChqPresentationBean = chqPresentationService.getPresentationList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return alChqPresentationBean;
	}

	@RequestMapping("/getPresentationListEdit")
	public @ResponseBody List<ChqPresentationBean> getPresentationListEdit() throws CustomException {
		List<ChqPresentationBean> alChqPresentationBean = new ArrayList<>();
		try {

			alChqPresentationBean = chqPresentationService.getPresentationListEdit();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return alChqPresentationBean;
	}

	@RequestMapping("/saveRealisation")
	public @ResponseBody boolean saveRealisation(@RequestBody ChqPresentationBean chqPresentationBean) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = chqPresentationService.saveRealisation(chqPresentationBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/getDataforEdit")
	public @ResponseBody ChqPresentationBean getCreditNoteForEdit(@RequestParam("prCode") String prCode) throws CustomException {
		ChqPresentationBean chqPresentationBean = new ChqPresentationBean();
		try {
			chqPresentationBean = chqPresentationService.getCreditNoteForEdit(prCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return chqPresentationBean;
	}

	@RequestMapping("/updateOld")
	public @ResponseBody boolean updatePresentationOld(@RequestBody ChqPresentationBean chqPresentationBean) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = chqPresentationService.updatePresentationOld(chqPresentationBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSuccess;
	}
	
	@RequestMapping("/update")
	public @ResponseBody ChqPresentationResultBean updatePresentation(@RequestBody ChqPresentationBean chqPresentationBean) throws CustomException {
		boolean isSuccess = false;
		ChqPresentationResultBean objChqPresentationBean = new ChqPresentationResultBean();
		try {
			objChqPresentationBean = chqPresentationService.updatePresentation(chqPresentationBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objChqPresentationBean;

	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deletePresentation(@RequestBody String prCode) throws Exception {
		boolean isDeleted = false;
		isDeleted = chqPresentationService.deletePresentation(prCode);
		return isDeleted;
	}
	
//	@RequestMapping("/excelExport")
//	public @ResponseBody ChqPresentationResultBean excelexport(@RequestBody ChqPresentationBean chqPresentationBean) throws CustomException {
//		ChqPresentationResultBean resultBean = new ChqPresentationResultBean();
//		boolean isSuccess = false;
//		
//		
//			try {
//				isSuccess = chqPresentationService.excelExport(chqPresentationBean, ConfigurationProps.exportFilesPath + "/Cheque_presentation.xls");
//                resultBean.setSuccess(isSuccess);
//			} catch (Exception e) {
//				resultBean.setSuccess(isSuccess);
//				//LOGGER.error("Error", e);
//				throw new CustomException();
//			}
//
//		return resultBean;
//	}
//	
	// excel
	@RequestMapping(value = "/excelExport", method = RequestMethod.POST)
	public @ResponseBody ChqPresentationResultBean exportExcel( HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		ChqPresentationResultBean resultbean = new ChqPresentationResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			chqPresentationService.excelExportChq(ConfigurationProps.exportFilesPath,userId);
			resultbean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultbean;
	}
		
}
