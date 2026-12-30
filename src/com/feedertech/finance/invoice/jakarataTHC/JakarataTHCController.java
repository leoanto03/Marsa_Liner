package com.feedertech.finance.invoice.jakarataTHC;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewBean;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewResultBean;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewService;
import com.feedertech.master.user.UserDetail;


@Controller
@RequestMapping(value = "app/jakartaTHC")
public class JakarataTHCController {
	

	@Autowired
	JakarataTHCService jakTHCService;
	
	@Autowired
	private PHCInvoiceNewService objPHCInvoiceService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value = "/loadlist")
	public @ResponseBody JakarataTHCResultBean getViewList(@RequestBody JakarataTHCBean viewlist) throws Exception {

		JakarataTHCResultBean rBean = new JakarataTHCResultBean();

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			List<JakarataTHCBean> invoiceList = jakTHCService.loadlist(viewlist);

			if (invoiceList.isEmpty()) {
				rBean.setLoadlist(new ArrayList<>());
				rBean.setSuccess(false);
			} else {
				rBean.setSuccess(true);
				rBean.setLoadlist(invoiceList);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}  finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3810", "", "SUBMIT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return rBean;
	}
	
	@RequestMapping(value = "/getJakartaTHCDetails")
	public  @ResponseBody PHCInvoiceNewResultBean viewPhcPendingList(@RequestBody JakarataTHCBean viewlist) throws CustomException {
		PHCInvoiceNewResultBean objPhcInvoiceNewResultBean= jakTHCService.viewPhcDetail(viewlist);
		return objPhcInvoiceNewResultBean;
	}
	
	@RequestMapping("/saveTHC")
	public @ResponseBody PHCInvoiceNewResultBean saveTEMPData(@RequestBody PHCInvoiceNewBean objPHCInvoiceBean) throws CustomException {
		PHCInvoiceNewResultBean objPHCInvoiceResultBean = new PHCInvoiceNewResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		System.out.println("Jakarta - THC SAVE saveTEMP");
		try {
			boolean isExist=jakTHCService.checkBlExistWthSamePayer(objPHCInvoiceBean.getBlNo(),objPHCInvoiceBean.getAccountName(),objPHCInvoiceBean.getVoyage());
			if(!isExist){
				objPHCInvoiceResultBean = jakTHCService.saveTempData(objPHCInvoiceBean, userId,"M");
				
				if(objPHCInvoiceResultBean.isSuccess()) {
				String phcInvoiceNo = objPHCInvoiceResultBean.getlPHCInvoiceBean().get(0).getPHCInvoiceCode();
				objPHCInvoiceResultBean = objPHCInvoiceService.sendMailForPHCInvoice(phcInvoiceNo, userDetails.getCompanyCode(),userDetails.getEmail(),userDetails.getUserId(), "both" );
				}
//				objPHCInvoiceResultBean.setSuccess(true);
//				objPHCInvoiceResultBean.setMessage(objPHCInvoiceResultBean.getlPHCInvoiceBean().get(0).getText());
			}else{
				objPHCInvoiceResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
			objPHCInvoiceResultBean.setSuccess(false);
		}
		return objPHCInvoiceResultBean;
	}

}
