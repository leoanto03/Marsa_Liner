package com.feedertech.reports.finance.corgCustomerWise;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.creditnote.CreditNoteBean;
import com.feedertech.finance.creditnote.CreditNoteDetailBean;
import com.feedertech.finance.creditnote.CreditNoteDetailRebillBean;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerationValue;
import com.feedertech.finance.transaction.debitnote.DebitNoteDetailBean;
import com.feedertech.salesmktg.debitQuotation.DebitQuotationBean;
import com.feedertech.salesmktg.debitQuotation.DebitQuotationResultBean;
import com.feedertech.salesmktg.debitQuotation.DebitQuotationService;

@Controller
@RequestMapping(value = "app/corgCustomerWise")
public class CorgCustomerWiseController {

	@Autowired
	CorgCustomerWiseService objCorgCustomerWiseService;
	
	@Autowired
	DebitQuotationService debitQuoteService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/getCustomerList")
	public @ResponseBody CorgCustomerWiseResultBean getMLOList() throws CustomException {
		CorgCustomerWiseResultBean objCorgCustomerWiseResultBean = new CorgCustomerWiseResultBean();
		try {
			objCorgCustomerWiseResultBean = objCorgCustomerWiseService.getMLOList();
		} catch (Exception e) {
			objCorgCustomerWiseResultBean.setSuccess(false);
			throw new CustomException();
		}
		return objCorgCustomerWiseResultBean;
	}
	
	@RequestMapping("/getPayerForCustomer")
	public @ResponseBody CorgCustomerWiseResultBean getPayerForCustomer(@RequestBody String customerCode) throws CustomException {
		CorgCustomerWiseResultBean resultBean = null;
		try {
			resultBean = objCorgCustomerWiseService.getPayerForCustomer(customerCode);
		} catch (Exception e) {
			throw new CustomException();
		}
		return resultBean;
	}
	
	@RequestMapping(value = "/viewCorgReportAsOnDate", method = RequestMethod.POST)
	public @ResponseBody CorgCustomerWiseResultBean viewCorgReportAsOnDate(@RequestBody CorgCustomerWiseBean objCorgCustomerWiseBean) {
		List<CorgCustomerWiseBean> lCorgList = new ArrayList<>();
		CorgCustomerWiseResultBean objCorgCustomerWiseResultBean = new CorgCustomerWiseResultBean();
		try {
			try {
				lCorgList = objCorgCustomerWiseService.viewCorgReportAsOnDate(objCorgCustomerWiseBean);
				objCorgCustomerWiseResultBean.setlCorgList(lCorgList);
				objCorgCustomerWiseResultBean.setSuccess(true);
			} catch (Exception e) {
				objCorgCustomerWiseResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objCorgCustomerWiseResultBean;
	}
	
	@RequestMapping(value = "/viewCorgReportAsOnDateWeekly", method = RequestMethod.POST)
	public @ResponseBody CorgCustomerWiseResultBean viewCorgReportAsOnDateWeekly(@RequestBody CorgCustomerWiseBean objCorgCustomerWiseBean) {
		CorgCustomerWiseResultBean objCorg = new CorgCustomerWiseResultBean();
		try {
			try {
				objCorg = objCorgCustomerWiseService.viewCorgReportAsOnDateWeekly(objCorgCustomerWiseBean);
				objCorg.setSuccess(true);
			} catch (Exception e) {
				objCorg.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objCorg;
	}
	
	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody CorgCustomerWiseResultBean exportExcel(@RequestBody CorgCustomerWiseBean objCorgCustomerWiseBean,HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		CorgCustomerWiseResultBean reportBuilderResultBean=new CorgCustomerWiseResultBean();
		try {
			CorgCustomerWiseResultBean objCorg = objCorgCustomerWiseService.viewCorgReportAsOnDateWeekly(objCorgCustomerWiseBean);
			objCorgCustomerWiseService.excellexport(objCorg.getlCorgList(), ConfigurationProps.exportFilesPath,objCorgCustomerWiseBean.getMloName(),objCorgCustomerWiseBean.getPayerName());
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
	
	@RequestMapping(value = "/consolidatedView", method = RequestMethod.POST)
	public @ResponseBody CorgCustomerWiseResultBean consolidatedView(@RequestBody CorgCustomerWiseBean objCorgCustomerWiseBean) {
		List<CorgCustomerWiseBean> lCorgList = new ArrayList<>();
		CorgCustomerWiseResultBean objCorgCustomerWiseResultBean = new CorgCustomerWiseResultBean();
		try {
			try {
				lCorgList = objCorgCustomerWiseService.consolidatedView(objCorgCustomerWiseBean);
				objCorgCustomerWiseResultBean.setlCorgList(lCorgList);
				objCorgCustomerWiseResultBean.setSuccess(true);
			} catch (Exception e) {
				objCorgCustomerWiseResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objCorgCustomerWiseResultBean;
	}
	
	@RequestMapping(value = "/viewSupplierCard", method = RequestMethod.POST)
	public @ResponseBody CorgCustomerWiseResultBean viewCorgReportAsOnDateSupplier(@RequestBody CorgCustomerWiseBean objCorgCustomerWiseBean) {
		List<CorgCustomerWiseBean> lCorgList = new ArrayList<>();
		CorgCustomerWiseResultBean objCorgCustomerWiseResultBean = new CorgCustomerWiseResultBean();
		try {
			try {
				objCorgCustomerWiseResultBean = objCorgCustomerWiseService.viewCorgReportAsOnDateWeeklySupplier(objCorgCustomerWiseBean);
				//objCorgCustomerWiseResultBean.setlCorgList(lCorgList);
				objCorgCustomerWiseResultBean.setSuccess(true);
			} catch (Exception e) {
				objCorgCustomerWiseResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objCorgCustomerWiseResultBean;
	}
	
	@RequestMapping(value = "/generateSupplierExcel", method = RequestMethod.POST)
	public @ResponseBody CorgCustomerWiseResultBean generateSupplierExcel(@RequestBody CorgCustomerWiseBean objCorgCustomerWiseBean,HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		CorgCustomerWiseResultBean reportBuilderResultBean=new CorgCustomerWiseResultBean();
		try {
			CorgCustomerWiseResultBean objCorg = objCorgCustomerWiseService.viewCorgReportAsOnDateWeeklySupplier(objCorgCustomerWiseBean);
			objCorgCustomerWiseService.excellSupplierexport(objCorg.getlCorgList(), ConfigurationProps.exportFilesPath,objCorgCustomerWiseBean.getSupplierName());
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
	
	@RequestMapping(value = "/viewSummary", method = RequestMethod.POST)
	public @ResponseBody CorgCustomerWiseResultBean viewSummary(@RequestBody CorgCustomerWiseBean objCorgCustomerWiseBean) {
		List<CorgCustomerWiseBean> lCorgList = new ArrayList<>();
		CorgCustomerWiseResultBean objCorgCustomerWiseResultBean = new CorgCustomerWiseResultBean();
		try {
			try {
				objCorgCustomerWiseResultBean = objCorgCustomerWiseService.viewSummary(objCorgCustomerWiseBean);
				//objCorgCustomerWiseResultBean.setlCorgList(lCorgList);
				objCorgCustomerWiseResultBean.setSuccess(true);
			} catch (Exception e) {
				objCorgCustomerWiseResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3530", "", "View Summary");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objCorgCustomerWiseResultBean;
	}
	
	@RequestMapping(value = "/viewRebillSum", method = RequestMethod.POST)
	public @ResponseBody CorgCustomerWiseResultBean viewRebillSum(@RequestBody CorgCustomerWiseBean objCorgCustomerWiseBean) {
		List<CorgCustomerWiseBean> lCorgList = new ArrayList<>();
		CorgCustomerWiseResultBean objCorgCustomerWiseResultBean = new CorgCustomerWiseResultBean();
		try {
			try {
				objCorgCustomerWiseResultBean = objCorgCustomerWiseService.viewRebillSum(objCorgCustomerWiseBean);
				//objCorgCustomerWiseResultBean.setlCorgList(lCorgList);
				objCorgCustomerWiseResultBean.setSuccess(true);
			} catch (Exception e) {
				objCorgCustomerWiseResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3530", "", "View Details");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objCorgCustomerWiseResultBean;
	}
	
	@RequestMapping(value = "/exportRebill", method = RequestMethod.POST)
	public @ResponseBody CorgCustomerWiseResultBean generateRebillSumExcel(@RequestBody CorgCustomerWiseBean objCorgCustomerWiseBean,HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		CorgCustomerWiseResultBean reportBuilderResultBean=new CorgCustomerWiseResultBean();
		try {
			CorgCustomerWiseResultBean summary = objCorgCustomerWiseService.viewSummary(objCorgCustomerWiseBean);
			CorgCustomerWiseResultBean details = objCorgCustomerWiseService.viewRebillSum(objCorgCustomerWiseBean);
			objCorgCustomerWiseService.generateRebillSumExcel(summary,details, ConfigurationProps.exportFilesPath,objCorgCustomerWiseBean.getYear());
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3530", "", "Export Excel");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return reportBuilderResultBean;
	}
	
	@RequestMapping(value = "/corgView", method = RequestMethod.POST)
	public @ResponseBody CorgCustomerWiseResultBean corgView(@RequestBody CorgCustomerWiseBean objCorgCustomerWiseBean) {
		List<CorgCustomerWiseBean> lCorgList = new ArrayList<>();
		CorgCustomerWiseResultBean objCorgCustomerWiseResultBean = new CorgCustomerWiseResultBean();
		try {
			try {
				objCorgCustomerWiseResultBean = objCorgCustomerWiseService.corgView(objCorgCustomerWiseBean);
				//objCorgCustomerWiseResultBean.setlCorgList(lCorgList);
				objCorgCustomerWiseResultBean.setSuccess(true);
			} catch (Exception e) {
				objCorgCustomerWiseResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objCorgCustomerWiseResultBean;
	}
	
	@RequestMapping(value = "/listInvoice",method = RequestMethod.GET)
	public @ResponseBody CorgCustomerWiseResultBean listInvoice(@RequestParam String invoiceNo) {
		CorgCustomerWiseResultBean objCorgCustomerWiseResultBean = new CorgCustomerWiseResultBean();
		try {
			try {
				objCorgCustomerWiseResultBean = objCorgCustomerWiseService.listInvoice(invoiceNo);			
				objCorgCustomerWiseResultBean.setSuccess(true);
			} catch (Exception e) {
				objCorgCustomerWiseResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objCorgCustomerWiseResultBean;
	}
	
	@RequestMapping(value = "/viewInvoice", method = RequestMethod.POST)
	public @ResponseBody CorgCustomerWiseResultBean viewInvoice(@RequestParam("invoiceNo") String invoiceNo) {
		CorgCustomerWiseResultBean objCorgCustomerWiseResultBean = new CorgCustomerWiseResultBean();
		try {
			try {
				objCorgCustomerWiseResultBean = objCorgCustomerWiseService.viewInvoice(invoiceNo);			
				objCorgCustomerWiseResultBean.setSuccess(true);
			} catch (Exception e) {
				objCorgCustomerWiseResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objCorgCustomerWiseResultBean;
	}
	
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public @ResponseBody CorgCustomerWiseResultBean save(@RequestBody CorgCustomerWiseBean objCorgCustomerWiseBean) {
		CorgCustomerWiseResultBean bean = new CorgCustomerWiseResultBean();
		try {
			try {
				bean = objCorgCustomerWiseService.save(objCorgCustomerWiseBean);			
			} catch (Exception e) {
				throw new CustomException();
			}
		} catch (Exception e) {
		}
		return bean;
	}
	
	@RequestMapping(value = "/listCNInvoice", method = RequestMethod.POST)
	public @ResponseBody CorgCustomerWiseResultBean listCNInvoice() {
		CorgCustomerWiseResultBean objCorgCustomerWiseResultBean = new CorgCustomerWiseResultBean();
		try {
			try {
				objCorgCustomerWiseResultBean = objCorgCustomerWiseService.listCNInvoice();			
				objCorgCustomerWiseResultBean.setSuccess(true);
			} catch (Exception e) {
				objCorgCustomerWiseResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3531", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objCorgCustomerWiseResultBean;
	}
	
	@RequestMapping(value = "/editCNInvoice", method = RequestMethod.POST)
	public @ResponseBody CorgCustomerWiseResultBean editCNInvoice(@RequestParam("cnReq") String cnReq) {
		CorgCustomerWiseResultBean objCorgCustomerWiseResultBean = new CorgCustomerWiseResultBean();
		try {
			try {
				objCorgCustomerWiseResultBean = objCorgCustomerWiseService.editCNInvoice(cnReq);			
				objCorgCustomerWiseResultBean.setSuccess(true);
			} catch (Exception e) {
				objCorgCustomerWiseResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objCorgCustomerWiseResultBean;
	}
	
	
	
	@RequestMapping(value = "/viewCNInvoice", method = RequestMethod.POST)
	public @ResponseBody CorgCustomerWiseResultBean viewCNInvoice(@RequestParam("cnReq") String cnReq) {
		CorgCustomerWiseResultBean objCorgCustomerWiseResultBean = new CorgCustomerWiseResultBean();
		try {
			try {
				objCorgCustomerWiseResultBean = objCorgCustomerWiseService.viewCNInvoice(cnReq);			
				objCorgCustomerWiseResultBean.setSuccess(true);
			} catch (Exception e) {
				objCorgCustomerWiseResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objCorgCustomerWiseResultBean;
	}
	
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody boolean update(@RequestBody CorgCustomerWiseBean objCorgCustomerWiseBean) {
		boolean isSuccess = false;
		try {
			try {
				isSuccess = objCorgCustomerWiseService.update(objCorgCustomerWiseBean);			
			} catch (Exception e) {
				throw new CustomException();
			}
		} catch (Exception e) {
		}
		return isSuccess;
	}
	
	
	@RequestMapping(value = "/approve", method = RequestMethod.POST)
	public @ResponseBody boolean approve(@RequestBody CorgCustomerWiseBean objCorgCustomerWiseBean) {
		boolean isSuccess = false;
		try {
			try {
				isSuccess = objCorgCustomerWiseService.approve(objCorgCustomerWiseBean);			
			} catch (Exception e) {
				throw new CustomException();
			}
		} catch (Exception e) {
		}
		return isSuccess;
	}
	
	@RequestMapping(value = "/reject", method = RequestMethod.POST)
	public @ResponseBody boolean reject(@RequestBody String cnno) {
		boolean isSuccess = false;
		try {
			try {
				isSuccess = objCorgCustomerWiseService.reject(cnno);			
			} catch (Exception e) {
				throw new CustomException();
			}
		} catch (Exception e) {
		}
		return isSuccess;
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	public @ResponseBody boolean delete(@RequestBody String cnno) {
		boolean isSuccess = false;
		try {
			try {
				isSuccess = objCorgCustomerWiseService.delete(cnno);			
			} catch (Exception e) {
				throw new CustomException();
			}
		} catch (Exception e) {
		}
		return isSuccess;
	}
	
	@RequestMapping("/getInvoiceDetails")
	public @ResponseBody List<CreditNoteBean> getInvoiceDetails(@RequestParam("invoiceno") String invoiceno) {
		List<CreditNoteBean> lInvoiceNoList = null;
		lInvoiceNoList = objCorgCustomerWiseService.getInvoiceDetails(invoiceno);

		return lInvoiceNoList;
	}
	
	@RequestMapping(value = "/excelexport", method = RequestMethod.POST)
	public @ResponseBody boolean excelexport(@RequestBody String filename) {
		boolean isSuccess = false;
		try {
			try {
				     objCorgCustomerWiseService.excelexport(filename);			
			} catch (Exception e) {
				throw new CustomException();
			}
		} catch (Exception e) {
		}
		return isSuccess;
	}
	
	
	@RequestMapping(value = "/sendReqMail", method = RequestMethod.POST)
	public @ResponseBody CorgCustomerWiseResultBean cnReqMail(@RequestBody CorgCustomerWiseBean objCorg,HttpServletRequest request) {
		CorgCustomerWiseResultBean objCorgResultBean = new CorgCustomerWiseResultBean();
		boolean isSuccess = false;
		try {

			isSuccess = objCorgCustomerWiseService.cnReqMail(objCorg,request);
			objCorgResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCorgResultBean;
	}
	
	@RequestMapping(value = "/approveviamail")
	public ModelAndView  approveLevel1(@RequestParam ("id") String cnNum,HttpServletRequest request) {
		CorgCustomerWiseResultBean corgResultBean = new CorgCustomerWiseResultBean();
		boolean isSuccess = false;
		ModelAndView obj = null;

		try {

			corgResultBean = objCorgCustomerWiseService.approveviamail(cnNum,request);
			corgResultBean.setSuccess(true);
			
			if(corgResultBean.getErrorMessage() == null){
				
				obj = new ModelAndView("reports/finance/CNApprove");
				obj.addObject("corgResultBean", corgResultBean);
			}
			else{
				
				obj = new ModelAndView("reports/finance/CNAlreadyApprove");
				obj.addObject("corgResultBean", corgResultBean);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return obj;
	
	}
	
	
	@RequestMapping(value = "/rejectviamail")
	public ModelAndView rejectviamail(@RequestParam ("id") String cnNum,HttpServletRequest request) {
		boolean isSuccess = false;
		ModelAndView obj = null;
		CorgCustomerWiseResultBean corgResultBean = new CorgCustomerWiseResultBean();

		try {
			try {
				corgResultBean = objCorgCustomerWiseService.rejectviamail(cnNum,request);	
				if(corgResultBean.getErrorMessage() == null){
					
					
					obj = new ModelAndView("reports/finance/CNReject");
					obj.addObject("corgResultBean", corgResultBean);
				}
				else
				{
				
				obj = new ModelAndView("reports/finance/CNAlreadyApprove");
				obj.addObject("corgResultBean", corgResultBean);
				}
					
				
			} catch (Exception e) {
				throw new CustomException();
			}
		} catch (Exception e) {
		}
		return obj;
	}

	
	
	
	

	@RequestMapping("/getRevQuotationDtl")
	public @ResponseBody CreditNoteBean getRevQuotationDtl(@RequestBody CorgCustomerWiseBean objCorgCustomerWiseBean) {
		CreditNoteBean creditNoteDetailBean = new CreditNoteBean();
		try{
			creditNoteDetailBean = objCorgCustomerWiseService.getRevQuoteDtl(objCorgCustomerWiseBean.getRevQuo(),objCorgCustomerWiseBean.getPayer());
		}catch (Exception e) {
			e.printStackTrace();
		}
	return creditNoteDetailBean;

}

	@RequestMapping("/getActualInvDtl")
	public @ResponseBody CreditNoteBean getActualInvDtl(@RequestBody CorgCustomerWiseBean objCorgCustomerWiseBean) {
		CreditNoteBean creditNoteDetailBean = new CreditNoteBean();
		
		InvoiceGenerationValue invoiceGenerateVal = new InvoiceGenerationValue();
		List<CreditNoteDetailBean> actualInvList = null;
		List<CreditNoteDetailBean> rebillInvList = null;
		List<CreditNoteDetailRebillBean> rebillInvforRebillList = null;
		List<CreditNoteDetailBean> diffInvList = null;
		List<CreditNoteDetailBean> calInvList = null;
		List<CreditNoteDetailBean> newDebitNoteList = null;
		try{
		actualInvList = objCorgCustomerWiseService.getActualInvDtl(objCorgCustomerWiseBean);
		rebillInvList = objCorgCustomerWiseService.getRebillInvDtl(objCorgCustomerWiseBean);
		rebillInvforRebillList = objCorgCustomerWiseService.getRebillInvforRebillDtl(objCorgCustomerWiseBean);
		diffInvList = objCorgCustomerWiseService.getdiffInvDtl(objCorgCustomerWiseBean);

		if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objCorgCustomerWiseBean.getCnType()))
				&& objCorgCustomerWiseBean.getCnType().equalsIgnoreCase("A")){
			DebitQuotationBean obj = new DebitQuotationBean();
			List<String> invNo = new ArrayList<>();
			invNo.add(objCorgCustomerWiseBean.getInvoiceNo());
			obj.setInvoiceNo(invNo);
			obj.setQuotationNo(objCorgCustomerWiseBean.getRevQuo());
			DebitQuotationResultBean rsbean =  objCorgCustomerWiseService.getDebitNoteInvoiceList(obj);
//			DebitQuotationResultBean rsbean =  debitQuoteService.getDebitNoteInvoiceList(obj);
			rsbean.getDebitList().get(0).getDebittables();
			for(DebitNoteDetailBean dbBean:rsbean.getDebitList().get(0).getDebittables()){
				boolean isSurAvailable = false;
				for(CreditNoteDetailBean cnBean:diffInvList){
					if(dbBean.getDrdtlAccountHead()==null || cnBean.getSurchargeId()==null || cnBean.getInvcntrid()==null || dbBean.getCntrTypen()==null  ){
						System.out.println("drdtlacthd"+dbBean.getDrdtlAccountHead());
						System.out.println("cns"+cnBean.getSurchargeId());
						System.out.println("invcntrid"+cnBean.getInvcntrid());
						System.out.println("cntyp"+dbBean.getCntrTypen());
					}
					if(cnBean.getSurchargeId().equals(dbBean.getDrdtlAccountHead()) && cnBean.getInvcntrid()!=null && cnBean.getInvcntrid().equals(dbBean.getCntrTypen()) ){
						cnBean.setNewBcamount(dbBean.getBcAmount());
						cnBean.setNewTcamount(dbBean.getTcAmount());
						cnBean.setDiff(Math.round( (cnBean.getOldBcamount()-cnBean.getNewBcamount())*100 )/100.00 );
						cnBean.setDifftc(Math.round( (cnBean.getTcamount()-cnBean.getNewTcamount())*100 )/100.00 );
						String cnar[] = cnBean.getNarration().split("USD");
						String dnar[] = dbBean.getDtlNarration().split("USD");
						if(dnar.length>1 && cnar.length>1){
							cnBean.setNarration(dnar[0]+ "USD "+ Math.round((Double.parseDouble(dnar[1].replaceAll("\\s+","")) - Double.parseDouble(cnar[1].replaceAll("\\s+","")) ) * 100.00)/100.00  );
						}
//						cnBean.setNarration( cnBean.getNarration().substring(0, cnBean.getNarration().indexOf("USD")+1) + dbBean.getDtlNarration() );
						if(cnBean.getDiff()>0){
							cnBean.setProfitLoss("Profit");
						}else if(cnBean.getDiff()<0){
							cnBean.setProfitLoss("Loss");
						}else{
							cnBean.setProfitLoss("No Profit/Loss");
						}
						isSurAvailable = true;
						break;
					}
				}
				if(isSurAvailable==false){
					CreditNoteDetailBean cnNb = new CreditNoteDetailBean();
					cnNb.setSurchargeId(dbBean.getDrdtlAccountHead() );
					cnNb.setAccountHeadName(dbBean.getAccountHeadName());
					cnNb.setBcamount(0);
					cnNb.setTcamount(0);
					cnNb.setNarration(dbBean.getAccountHeadName()+" "+dbBean.getDtlNarration());
					cnNb.setNewBcamount(dbBean.getBcAmount());
					cnNb.setNewTcamount(dbBean.getTcAmount());
					cnNb.setDiff(cnNb.getBcamount()-cnNb.getNewBcamount());
					cnNb.setDifftc(cnNb.getTcamount()-cnNb.getNewTcamount());
					cnNb.setProfitLoss("Profit");
					diffInvList.add(cnNb);
					CreditNoteDetailBean cnNb1  = cnNb; 
					cnNb1.setBcamount(dbBean.getBcAmount());
					rebillInvList.add(cnNb1);
				}
			}
			double totalBc =0,totalTc=0,totalNewBc =0,totalNewTc=0,totalDifAmount=0,totalDifTcAmount=0;
			double rtotalBc =0,rtotalTc=0,rtotalNewBc =0,rtotalNewTc=0,rtotalDifAmount=0,rtotalDifTcAmount=0;
			for(CreditNoteDetailBean cnBean:diffInvList){
				if(!cnBean.getNarration().equalsIgnoreCase("Total")){
					totalBc+=cnBean.getBcamount();
					totalTc+=cnBean.getTcamount();
					totalNewBc+=cnBean.getNewBcamount();
					totalNewTc+=cnBean.getNewTcamount();
					totalDifAmount+=cnBean.getDiff();
					totalDifTcAmount+=cnBean.getDifftc();
				}
			}
			
			for(CreditNoteDetailBean cnBean:rebillInvList){
				if(!cnBean.getNarration().equalsIgnoreCase("Total")){
					rtotalBc+=cnBean.getBcamount();
					rtotalTc+=cnBean.getTcamount();
					rtotalNewBc+=cnBean.getNewBcamount();
					rtotalNewTc+=cnBean.getNewTcamount();
					rtotalDifAmount+=cnBean.getDiff();
					rtotalDifTcAmount+=cnBean.getDifftc();
				}
			}
			for(CreditNoteDetailBean cnBean:diffInvList){
				if(cnBean.getNarration().equalsIgnoreCase("Total")){
					cnBean.setBcamount(totalBc);
					cnBean.setTcamount(totalTc);
					cnBean.setNewBcamount(totalNewBc);
					cnBean.setNewTcamount(totalNewTc);
					cnBean.setDiff(totalDifAmount);
					cnBean.setDifftc(totalDifTcAmount);
				}
			}
			for(CreditNoteDetailBean cnBean:rebillInvList){
				if(cnBean.getNarration().equalsIgnoreCase("Total")){
					cnBean.setBcamount(rtotalBc);
					cnBean.setTcamount(rtotalTc);
					cnBean.setNewBcamount(rtotalNewBc);
					cnBean.setNewTcamount(rtotalNewTc);
					cnBean.setDiff(rtotalDifAmount);
					cnBean.setDifftc(rtotalDifTcAmount);
				}
			}
		}
		creditNoteDetailBean = objCorgCustomerWiseService.getValidQuote(objCorgCustomerWiseBean.getRevQuo());
		creditNoteDetailBean.setActualInvList(actualInvList);
		creditNoteDetailBean.setRebillInvList(rebillInvList);
		creditNoteDetailBean.setDiffInvList(diffInvList);
		creditNoteDetailBean.setRebillInvforRebillList(rebillInvforRebillList);
		for (int i = 0; i < actualInvList.size(); i++) {

			if (actualInvList.get(i).getNarration().contains("Total")) {
				creditNoteDetailBean.setInvoiceAmount(actualInvList.get(i).getBcamount());
				creditNoteDetailBean.setCreditAmount(actualInvList.get(i).getBcamount());
			}

		}

		if (rebillInvList.size() > 1) {

			for (int i = 0; i < rebillInvList.size(); i++) {

				if (rebillInvList.get(i).getNarration().contains("Total")) {
					creditNoteDetailBean.setRebillamt((String.valueOf(rebillInvList.get(i).getBcamount())));
				}

			}

			Double diff = Double.parseDouble(creditNoteDetailBean.getRebillamt()) - creditNoteDetailBean.getInvoiceAmount();

			creditNoteDetailBean.setCredBCAmount(diff);

			if (diff > 0) {

				creditNoteDetailBean.setNarration("Profit");
			} else if (diff == 0) {
				creditNoteDetailBean.setNarration("No Profit/Loss");

			} else {
				creditNoteDetailBean.setNarration("Loss");

			}
		}
		}catch (Exception e) {
			e.printStackTrace();
		}
		return creditNoteDetailBean;

	}
	
	@RequestMapping(value="/getHdrDtlforRebill") 
	public @ResponseBody CorgCustomerWiseBean getRebillHdr(@RequestParam("invoiceno") String invoiceno,@RequestParam("quotno") String quotno) {
	
		CorgCustomerWiseBean bean = new CorgCustomerWiseBean();
		
		try {
			bean = objCorgCustomerWiseService.getRebillHdr(invoiceno,quotno);
		} catch (Exception e) {
	
			e.printStackTrace();
		}

		return bean;
	}
	
}
