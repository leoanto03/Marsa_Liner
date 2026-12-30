package com.feedertech.master.thcatuqr;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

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
@RequestMapping(value = "app/thcatuqr")
public class ThcAtUqrController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ThcAtUqrController.class);

	@Autowired
	ThcAtUqrService objThcAtUqrService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/list")
	public @ResponseBody ThcAtUqrResultBean viewData(@RequestParam("limit") int limit, @RequestParam("offset") int offset) {
		ThcAtUqrResultBean stackCostResultBean = new ThcAtUqrResultBean();

		try {
			stackCostResultBean.setlThcAtUqrBean(objThcAtUqrService.viewData(limit, offset));
			stackCostResultBean.setSuccess(true);
			stackCostResultBean.setSuccess("true");
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return stackCostResultBean;
	}

	@RequestMapping("/add")
	public @ResponseBody ThcAtUqrResultBean save(@RequestBody ThcAtUqrBean bean) {
		ThcAtUqrResultBean rbean = new ThcAtUqrResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();

		try {
			rbean.setSuccess(objThcAtUqrService.save(bean, userId));
			rbean.setSuccess("true");

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			rbean.setSuccess(false);
		}

		return rbean;
	}

	@RequestMapping("/update")
	public @ResponseBody ThcAtUqrResultBean update(@RequestBody ThcAtUqrBean bean) {
		ThcAtUqrResultBean rbean = new ThcAtUqrResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			rbean.setSuccess(objThcAtUqrService.update(bean, userId));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			rbean.setSuccess(false);
		}

		return rbean;
	}

 

	// delete
	@RequestMapping("/delete")
	public @ResponseBody boolean delete(@RequestParam String id) throws Exception {
		boolean isDeleted = false;
		isDeleted = objThcAtUqrService.delete(id);
		return isDeleted;
	}

	@RequestMapping(value = "/excel" )
	public @ResponseBody void exportExcel(@RequestParam("voyage") String voyage, @RequestParam("vessel") String vessel,  @RequestParam("filename") String filename
			,HttpServletRequest request, HttpServletResponse response) throws CustomException {

		try {
			 objThcAtUqrService.thcUQrExcelExport(ConfigurationProps.exportFilesPath, voyage, vessel,filename) ;
			
		} catch (Exception e) {
			e.printStackTrace();
			e.getMessage();
			throw new CustomException();

		} finally {
			try {
				auditLogDao.auditLogForInsertList("","F0199","","EXPORT THC COST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}


	}
	
	@RequestMapping(value = "/excelTWF" )
	public @ResponseBody void exportExcelTWF(@RequestParam("voyage") String voyage, @RequestParam("vessel") String vessel,  @RequestParam("filename") String filename
			,HttpServletRequest request, HttpServletResponse response) throws CustomException {

		try {
			 objThcAtUqrService.thcUQrExcelExportTWF(ConfigurationProps.exportFilesPath, voyage, vessel,filename) ;
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		} finally {
			try {
				auditLogDao.auditLogForInsertList("","F0199","","EXPORT TWF THC COST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}


	}
	
	@RequestMapping("/checking")
	public @ResponseBody ThcAtUqrResultBean getchecking(@RequestBody List<ThcAtUqrBean> bean) throws CustomException {
		ThcAtUqrResultBean objGeneralInvoiceBean = new ThcAtUqrResultBean();
		try {
			objGeneralInvoiceBean = objThcAtUqrService.getchecking(bean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objGeneralInvoiceBean;
	}
	@RequestMapping("/checking1")
	public @ResponseBody ThcAtUqrResultBean getchecking1(@RequestBody List<ThcAtUqrBean> bean) throws CustomException {
		ThcAtUqrResultBean objGeneralInvoiceBean = new ThcAtUqrResultBean();
		try {
			objGeneralInvoiceBean = objThcAtUqrService.getchecking1(bean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objGeneralInvoiceBean;
	}
	@RequestMapping("/check")
	public @ResponseBody ThcAtUqrResultBean getcheck(@RequestParam("voyage") String voyage) throws CustomException {
		ThcAtUqrResultBean objGeneralInvoiceBean = new ThcAtUqrResultBean();
		try {
			objGeneralInvoiceBean = objThcAtUqrService.getcheck(voyage);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objGeneralInvoiceBean;
	}
	@RequestMapping("/check1")
	public @ResponseBody ThcAtUqrResultBean getcheck1(@RequestParam("voyage") String voyage) throws CustomException {
		ThcAtUqrResultBean objGeneralInvoiceBean = new ThcAtUqrResultBean();
		try {
			objGeneralInvoiceBean = objThcAtUqrService.getcheck1(voyage);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objGeneralInvoiceBean;
	}
	@RequestMapping("/check2")
	public @ResponseBody ThcAtUqrResultBean getcheck2(@RequestParam("voyage") String voyage) throws CustomException {
		ThcAtUqrResultBean objGeneralInvoiceBean = new ThcAtUqrResultBean();
		try {
			objGeneralInvoiceBean = objThcAtUqrService.getcheck2(voyage);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objGeneralInvoiceBean;
	}
	@RequestMapping(value = "/excelDA" )
	public @ResponseBody ThcAtUqrResultBean exportExcelDA(@RequestParam("voyage") String voyage, @RequestParam("vessel") String vessel, @RequestParam("port") String port, @RequestParam("filename") String filename
			,HttpServletRequest request, HttpServletResponse response) throws CustomException {
		ThcAtUqrResultBean resultbean = new ThcAtUqrResultBean();
		try {
			resultbean= objThcAtUqrService.thcUQrExcelExportDA(ConfigurationProps.exportFilesPath, voyage, vessel,filename,port) ;
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
return resultbean;

	}
	@RequestMapping(value = "/DA" )
	public @ResponseBody ThcAtUqrResultBean DA(@RequestParam("voyage") String voyage, @RequestParam("vessel") String vessel, @RequestParam("port") String port,@RequestParam("portSeq") String portSeq) throws CustomException {
		ThcAtUqrResultBean resultbean = new ThcAtUqrResultBean();
		try {
			String accountCode= "";
			resultbean= objThcAtUqrService.DA(accountCode, voyage, vessel,port,portSeq) ;
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
return resultbean;

	}
	
	@RequestMapping(value = "/DA1" )
	public @ResponseBody ThcAtUqrResultBean DA(@RequestParam("accountCode") String accountCode,
			@RequestParam("voyage") String voyage, @RequestParam("vessel") String vessel,
			@RequestParam("port") String port, @RequestParam("portSeq") String portSeq) throws CustomException {
		ThcAtUqrResultBean resultbean = new ThcAtUqrResultBean();
		try {
			resultbean = objThcAtUqrService.DA(accountCode, voyage, vessel, port, portSeq);

		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();

		}
		return resultbean;

	}

	@RequestMapping(value = "/excelSlot" )
	public @ResponseBody void excelSlot(@RequestParam("voyage") String voyage, @RequestParam("vessel") String vessel,  @RequestParam("filename") String filename
			,HttpServletRequest request, HttpServletResponse response) throws CustomException {

		try {
			 objThcAtUqrService.slotcostExcel(ConfigurationProps.exportFilesPath, voyage, filename) ;
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		} finally {
			try {
				auditLogDao.auditLogForInsertList("","F0199","","EXPORT SLOT COST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}


	}
	
	@RequestMapping(value = "/ExportExcel", method = RequestMethod.POST)
	public @ResponseBody ThcAtUqrBean getExcelReportExportList(
			@RequestBody ThcAtUqrBean bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		ThcAtUqrBean objLeaseAgreementReportBean = new ThcAtUqrBean();

		try {
		
			System.out.println("List Of  fee excel");
			List<ThcAtUqrBean> list=objThcAtUqrService.List(bean);
			List<ThcAtUqrBean> list1=objThcAtUqrService.SearchList(bean);
			objThcAtUqrService.excellExport(bean,ConfigurationProps.exportFilesPath);

			objLeaseAgreementReportBean.setSuccess(true);
		} catch (Exception e) {
			System.out.println(e);

		} finally {
			try {
				auditLogDao.auditLogForInsertList("","F0199","","EXPORT T/S THC COST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objLeaseAgreementReportBean;
	}
	
	
/*	@RequestMapping("/sample")
	public @ResponseBody ThcAtUqrResultBean sample(@RequestBody List<ThcAtUqrBean> bean) {
		ThcAtUqrResultBean rbean = new ThcAtUqrResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();

		try {
			//rbean.setSuccess(objThcAtUqrService.save(bean, userId));
			System.out.println("test");

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			rbean.setSuccess(false);
		}

		return rbean;
	}*/
	
 
}
