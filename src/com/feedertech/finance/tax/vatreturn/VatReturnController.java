package com.feedertech.finance.tax.vatreturn;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/vatreturn")
public class VatReturnController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(VatReturnController.class);

	@Autowired
	VatReturnService vatReturnService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value = "/vatReturnPDFExport")
	public ModelAndView vatReturnPDFExport(@RequestParam("fromDate") String fromDate,@RequestParam("toDate") String toDate) {
		
		VatReturnResultBean vatReturnResultBean = new VatReturnResultBean();
		
		boolean isSuccess = false;
		
		ModelAndView obj = null;

		try {
			
			obj = new ModelAndView("finance/tax/vatReturn/vatReturnPDF");

			vatReturnResultBean = vatReturnService.vatReturnPDFExport(fromDate,toDate);
			vatReturnResultBean.setSuccess(true);
			
			obj.addObject("vatReturnResultBean", vatReturnResultBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return obj;
	
	}
	
	
	@RequestMapping("/vatReturnExcelExport")
	public @ResponseBody VatReturnResultBean vatReturnExcelExport(@RequestBody VatReturnBean vatReturnBean) throws CustomException {
		VatReturnResultBean vatReturnResultBean = new VatReturnResultBean();
		try {

			vatReturnResultBean = vatReturnService.vatReturnExcelExport(ConfigurationProps.exportFilesPath,vatReturnBean);
			vatReturnResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3560", "", "Export Excel");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return vatReturnResultBean;
	}
	
	@RequestMapping("/getVATAmountDetails")
	public @ResponseBody VatReturnBean getVATAmountDetails(@RequestBody VatReturnBean vatReturnBean) throws CustomException {
		VatReturnBean vatReturnResultBean = new VatReturnBean();
		try {

			vatReturnResultBean = vatReturnService.getVATAmountDetails(vatReturnBean);

		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3560", "", "VAT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return vatReturnResultBean;
	}
	
	@RequestMapping("/getVatBreakupDetails")
	public @ResponseBody List<VatReturnBean> getVatBreakupDetails(@RequestBody VatReturnBean vatReturnBean) throws CustomException {
		List<VatReturnBean> lDetails = new ArrayList<>();
		try {

			lDetails = vatReturnService.getVatBreakupDetails(vatReturnBean);

		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}

		return lDetails;
	}

	@RequestMapping("/sstReportExcelExport")
	public @ResponseBody VatReturnResultBean sstReportExcelExport(@RequestBody VatReturnBean vatReturnBean) throws CustomException {
		VatReturnResultBean vatReturnResultBean = new VatReturnResultBean();
		try {

			vatReturnResultBean = vatReturnService.sstReportExcelExport(ConfigurationProps.exportFilesPath,vatReturnBean);
			vatReturnResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3803", "", "Export Excel");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return vatReturnResultBean;
	}
	
	@RequestMapping("/getYearList")
	public @ResponseBody List<SelectivityBean> getYearList() throws CustomException {
		List<SelectivityBean> lYearList = new ArrayList<>();
		try {
			lYearList = vatReturnService.getYearList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lYearList;
	}
	
	@RequestMapping(value = "finalizeVATReturn", method = RequestMethod.POST)
	@ResponseBody
	public Map<String, Object> finalizeVATReturn(
	        @RequestBody VatReturnBean bean,
	        HttpSession session) {

	    Map<String, Object> response = new HashMap<>();
	    try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();


	        bean.setFinalizedBy(userDetails.getUserId());

	        // ── Calculate net payable (output VAT − input VAT) ──
	        double outputVat = bean.getStdVATamountTotal();
	        double inputVat  = bean.getStdExpensesVATTotal();
	        double netPayable = outputVat - inputVat;
	        bean.setNetPayable(String.valueOf(netPayable));

	        // ── Save and get generated doc number ──
	        String docNo = vatReturnService.finalizeVatReturn(bean);

	        response.put("status", "SUCCESS");
	        response.put("docNo",  docNo);
	        response.put("message", "VAT Return finalized successfully. Doc No: " + docNo);

	    } catch (Exception e) {
	        e.printStackTrace();
	        response.put("status",  "ERROR");
	        response.put("message", "Failed to finalize VAT Return: " + e.getMessage());
	    }
	    return response;
	}
	
    @RequestMapping(value = "getVatReturnList", method = RequestMethod.GET)
    @ResponseBody
    public List<VatReturnBean> getVatReturnList() {
        try {
            return vatReturnService.getVatReturnList();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    @RequestMapping(value = "deleteVatReturn", method = RequestMethod.POST)
    @ResponseBody
    public Map<String, Object> deleteVatReturn(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();
        try {
            String docNo = request.get("docNo");
            int rows = vatReturnService.deleteVatReturn(docNo);
            if (rows > 0) {
                response.put("status",  "SUCCESS");
                response.put("message", "Deleted successfully.");
            } else {
                response.put("status",  "ERROR");
                response.put("message", "Record not found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.put("status",  "ERROR");
            response.put("message", "Delete failed: " + e.getMessage());
        }
        return response;
    }
    
    @RequestMapping(value = "getVatReturnByDocNo", method = RequestMethod.POST)
    @ResponseBody
    public Map<String, Object> getVatReturnByDocNo(
            @RequestBody Map<String, String> request) {

        Map<String, Object> response = new HashMap<String, Object>();
        try {
            String docNo = request.get("docNo");

            if (docNo == null || docNo.trim().isEmpty()) {
                response.put("status",  "ERROR");
                response.put("message", "Doc No is required.");
                return response;
            }

            Map<String, Object> data = vatReturnService.getVatReturnByDocNo(docNo.trim());

            if (data.get("header") == null) {
                response.put("status",  "ERROR");
                response.put("message", "VAT Return not found for Doc No: " + docNo);
            } else {
                response.putAll(data);
                response.put("status", "SUCCESS");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.put("status",  "ERROR");
            response.put("message", "Failed to fetch: " + e.getMessage());
        }
        return response;
    }
}
