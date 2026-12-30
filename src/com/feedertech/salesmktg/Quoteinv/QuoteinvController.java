package com.feedertech.salesmktg.Quoteinv;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;


@Controller
@RequestMapping(value = "app/Quotationandinvoice")
public class QuoteinvController {
	
	@Autowired
	QuoteinvService QuoteinvService;
	
	@Autowired
	AuditLogDAO auditLogDao;
 
	@RequestMapping(value = "/getQuotationNo", method = RequestMethod.GET)
	public @ResponseBody QuoteinvResultBean getQuotation() throws CustomException {
		QuoteinvResultBean quotationResultBean = new QuoteinvResultBean();
		try {
			quotationResultBean.setlQuotationBean(QuoteinvService.getQuotation());
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return quotationResultBean;

	}
	
	@RequestMapping(value = "/getGeneralinv", method = RequestMethod.GET)
	public @ResponseBody QuoteinvResultBean getGeneralinv() throws CustomException {
		QuoteinvResultBean quotationResultBean = new QuoteinvResultBean();
		try {
			quotationResultBean.setlQuotationBean1(QuoteinvService.getGeneralinv());
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return quotationResultBean;

	}
	
	@RequestMapping(value = "/saveQuoteandinv", method = RequestMethod.POST)
	public @ResponseBody boolean saveQuotation(@RequestBody QuoteinvBean quotationBean) throws CustomException {
		boolean isSuccess = false; 
		try {
			isSuccess=QuoteinvService.saveQuotationHeader(quotationBean);
			quotationBean.setIsSuccess(isSuccess);

		} catch (Exception e) {
			
			throw new CustomException();

		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3681", "", "MAP");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return isSuccess;
	}
	
	// excel
	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody QuoteinvResultBean exportExcel(@RequestBody QuoteinvBean quotationBean, HttpServletRequest request,	HttpServletResponse response) throws CustomException {
		QuoteinvResultBean objQuoteinvResultBean = new QuoteinvResultBean();
	   try {
		   QuoteinvService.excellexport(quotationBean, ConfigurationProps.exportFilesPath, null);
	        objQuoteinvResultBean.setSuccess(true);
		   } catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3681", "", "EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
	return objQuoteinvResultBean;
   }

}
