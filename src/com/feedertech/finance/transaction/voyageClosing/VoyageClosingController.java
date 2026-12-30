package com.feedertech.finance.transaction.voyageClosing;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
/*import com.feedertech.core.util.CustomException;*/

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@RestController
@RequestMapping(value = "app/voyageClosing")
public class VoyageClosingController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(VoyageClosingController.class);

	@Autowired
	private VoyageClosingService voyageClosingService;

	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value = "/list", method = RequestMethod.POST)
	public @ResponseBody VoyageClosingResultBean voyageClosingList(@RequestParam String typeId,@RequestParam String year) throws CustomException {
		VoyageClosingResultBean voyageClosingResultBean = new VoyageClosingResultBean();
		try {
			voyageClosingResultBean = voyageClosingService.voyageClosingList(typeId,year);
			voyageClosingResultBean.setSuccess(true);
		} catch (CustomException e) {
			voyageClosingResultBean.setMessage(e.getMessage());
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3553", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return voyageClosingResultBean;
	}
	
	
	@RequestMapping("/save")
	public @ResponseBody VoyageClosingResultBean save(@RequestBody VoyageClosing voyageClosing) throws CustomException {
		VoyageClosingResultBean voyageClosingResultBean = new VoyageClosingResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			voyageClosingResultBean.setCheckList(voyageClosingService.save(voyageClosing, userId));
			voyageClosingResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "CLOSE VOYAGE", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return voyageClosingResultBean;
	}
	
	
	
	}
