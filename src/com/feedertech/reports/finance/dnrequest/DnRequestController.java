package com.feedertech.reports.finance.dnrequest;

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

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerationValue;
import com.feedertech.finance.transaction.debitnote.DebitNoteBean;
import com.feedertech.finance.transaction.debitnote.DebitNoteDetailBean;

@Controller
@RequestMapping(value = "app/dnRequest")
public class DnRequestController {

	@Autowired
	DnRequestService objCorgCustomerWiseService;
	
	
	//list functionalities
	@RequestMapping(value = "/listCNInvoice", method = RequestMethod.POST)
	public @ResponseBody DnRequestResultBean listCNInvoice() {
		DnRequestResultBean objCorgCustomerWiseResultBean = new DnRequestResultBean();
		try {
			try {
				objCorgCustomerWiseResultBean = objCorgCustomerWiseService.listCNInvoice();			
				objCorgCustomerWiseResultBean.setSuccess(true);
			} catch (Exception e) {
				objCorgCustomerWiseResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objCorgCustomerWiseResultBean;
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
	
	
	//list functionalities Ends
	
	
	//Add functionalities Starts
	
	@RequestMapping(value = "/listInvoice",method = RequestMethod.GET)
	public @ResponseBody DnRequestResultBean listInvoice(@RequestParam String invoiceNo) {
		DnRequestResultBean objCorgCustomerWiseResultBean = new DnRequestResultBean();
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
	public @ResponseBody DnRequestResultBean viewInvoice(@RequestParam("invoiceNo") String invoiceNo) {
		DnRequestResultBean objCorgCustomerWiseResultBean = new DnRequestResultBean();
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
	
	
	@RequestMapping("/getInvoiceDetails")
	public @ResponseBody List<DebitNoteBean> getInvoiceDetails(@RequestParam("invoiceno") String invoiceno) {
		List<DebitNoteBean> lInvoiceNoList = null;
		lInvoiceNoList = objCorgCustomerWiseService.getInvoiceDetails(invoiceno);

		return lInvoiceNoList;
	}
	
	
	@RequestMapping("/getActualInvDtl")
	public @ResponseBody DebitNoteBean getActualInvDtl(@RequestBody DnRequestBean objCorgCustomerWiseBean) {
		DebitNoteBean DebitNoteDetailBean = new DebitNoteBean();
		
		InvoiceGenerationValue invoiceGenerateVal = new InvoiceGenerationValue();
		List<DebitNoteDetailBean> actualInvList = null;
		List<DebitNoteDetailBean> rebillInvList = null;
		List<DebitNoteDetailBean> diffInvList = null;
		List<DebitNoteDetailBean> calInvList = null;

		actualInvList = objCorgCustomerWiseService.getActualInvDtl(objCorgCustomerWiseBean);
		rebillInvList = objCorgCustomerWiseService.getRebillInvDtl(objCorgCustomerWiseBean);
	
		diffInvList = objCorgCustomerWiseService.getdiffInvDtl(objCorgCustomerWiseBean);

		DebitNoteDetailBean = objCorgCustomerWiseService.getValidQuote(objCorgCustomerWiseBean.getRevQuo());
		DebitNoteDetailBean.setActualInvList(actualInvList);
		DebitNoteDetailBean.setRebillInvList(rebillInvList);
		DebitNoteDetailBean.setDiffInvList(diffInvList);
		
		for (int i = 0; i < actualInvList.size(); i++) {

			if (actualInvList.get(i).getNarration().contains("Total")) {
				DebitNoteDetailBean.setInvoiceAmount(actualInvList.get(i).getBcAmount());
				DebitNoteDetailBean.setCreditAmount(actualInvList.get(i).getBcAmount());
			}

		}

		if (rebillInvList.size() > 1) {

			for (int i = 0; i < rebillInvList.size(); i++) {

				if (rebillInvList.get(i).getNarration().contains("Total")) {
					DebitNoteDetailBean.setRebillamt((String.valueOf(rebillInvList.get(i).getBcAmount())));
				}

			}

			Double diff = Double.parseDouble(DebitNoteDetailBean.getRebillamt()) - DebitNoteDetailBean.getInvoiceAmount();

			DebitNoteDetailBean.setCredBCAmount(diff);

			if (diff > 0) {

				DebitNoteDetailBean.setNarration("Profit");
			} else if (diff == 0) {
				DebitNoteDetailBean.setNarration("No Profit/Loss");

			} else {
				DebitNoteDetailBean.setNarration("Loss");

			}
		}
		return DebitNoteDetailBean;

	}
	
	
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public @ResponseBody DnRequestResultBean save(@RequestBody DnRequestBean objCorgCustomerWiseBean) {
		DnRequestResultBean bean = new DnRequestResultBean();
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
	
	
	
	
	@RequestMapping(value = "/sendReqMail", method = RequestMethod.POST)
	public @ResponseBody DnRequestResultBean cnReqMail(@RequestBody DnRequestBean objCorg,HttpServletRequest request) {
		DnRequestResultBean objCorgResultBean = new DnRequestResultBean();
		boolean isSuccess = false;
		try {

			isSuccess = objCorgCustomerWiseService.cnReqMail(objCorg,request);
			objCorgResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCorgResultBean;
	}
	
	
	@RequestMapping(value = "/editCNInvoice", method = RequestMethod.POST)
	public @ResponseBody DnRequestResultBean editCNInvoice(@RequestParam("cnReq") String cnReq) {
		DnRequestResultBean objCorgCustomerWiseResultBean = new DnRequestResultBean();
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
	
	@RequestMapping(value = "/approve", method = RequestMethod.POST)
	public @ResponseBody boolean approve(@RequestBody DnRequestBean objCorgCustomerWiseBean) {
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
	
	
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody boolean update(@RequestBody DnRequestBean objCorgCustomerWiseBean) {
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
	
	//add functionalities Ends
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	@RequestMapping("/getCustomerList")
	public @ResponseBody DnRequestResultBean getMLOList() throws CustomException {
		DnRequestResultBean objCorgCustomerWiseResultBean = new DnRequestResultBean();
		try {
			objCorgCustomerWiseResultBean = objCorgCustomerWiseService.getMLOList();
		} catch (Exception e) {
			objCorgCustomerWiseResultBean.setSuccess(false);
			throw new CustomException();
		}
		return objCorgCustomerWiseResultBean;
	}
	
	@RequestMapping("/getPayerForCustomer")
	public @ResponseBody DnRequestResultBean getPayerForCustomer(@RequestBody String customerCode) throws CustomException {
		DnRequestResultBean resultBean = null;
		try {
			resultBean = objCorgCustomerWiseService.getPayerForCustomer(customerCode);
		} catch (Exception e) {
			throw new CustomException();
		}
		return resultBean;
	}
	
	@RequestMapping(value = "/viewCorgReportAsOnDate", method = RequestMethod.POST)
	public @ResponseBody DnRequestResultBean viewCorgReportAsOnDate(@RequestBody DnRequestBean objCorgCustomerWiseBean) {
		List<DnRequestBean> lCorgList = new ArrayList<DnRequestBean>();
		DnRequestResultBean objCorgCustomerWiseResultBean = new DnRequestResultBean();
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
	public @ResponseBody DnRequestResultBean viewCorgReportAsOnDateWeekly(@RequestBody DnRequestBean objCorgCustomerWiseBean) {
		DnRequestResultBean objCorg = new DnRequestResultBean();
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
	public @ResponseBody DnRequestResultBean exportExcel(@RequestBody DnRequestBean objCorgCustomerWiseBean,HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		DnRequestResultBean reportBuilderResultBean=new DnRequestResultBean();
		try {
			DnRequestResultBean objCorg = objCorgCustomerWiseService.viewCorgReportAsOnDateWeekly(objCorgCustomerWiseBean);
			objCorgCustomerWiseService.excellexport(objCorg.getlCorgList(), ConfigurationProps.exportFilesPath,objCorgCustomerWiseBean.getMloName(),objCorgCustomerWiseBean.getPayerName());
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
	
	@RequestMapping(value = "/consolidatedView", method = RequestMethod.POST)
	public @ResponseBody DnRequestResultBean consolidatedView(@RequestBody DnRequestBean objCorgCustomerWiseBean) {
		List<DnRequestBean> lCorgList = new ArrayList<DnRequestBean>();
		DnRequestResultBean objCorgCustomerWiseResultBean = new DnRequestResultBean();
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
	public @ResponseBody DnRequestResultBean viewCorgReportAsOnDateSupplier(@RequestBody DnRequestBean objCorgCustomerWiseBean) {
		List<DnRequestBean> lCorgList = new ArrayList<DnRequestBean>();
		DnRequestResultBean objCorgCustomerWiseResultBean = new DnRequestResultBean();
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
	public @ResponseBody DnRequestResultBean generateSupplierExcel(@RequestBody DnRequestBean objCorgCustomerWiseBean,HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		DnRequestResultBean reportBuilderResultBean=new DnRequestResultBean();
		try {
			DnRequestResultBean objCorg = objCorgCustomerWiseService.viewCorgReportAsOnDateWeeklySupplier(objCorgCustomerWiseBean);
			objCorgCustomerWiseService.excellSupplierexport(objCorg.getlCorgList(), ConfigurationProps.exportFilesPath,objCorgCustomerWiseBean.getSupplierName());
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
	
	@RequestMapping(value = "/viewSummary", method = RequestMethod.POST)
	public @ResponseBody DnRequestResultBean viewSummary(@RequestBody DnRequestBean objCorgCustomerWiseBean) {
		List<DnRequestBean> lCorgList = new ArrayList<DnRequestBean>();
		DnRequestResultBean objCorgCustomerWiseResultBean = new DnRequestResultBean();
		try {
			try {
				objCorgCustomerWiseResultBean = objCorgCustomerWiseService.viewSummary(objCorgCustomerWiseBean);				
				objCorgCustomerWiseResultBean.setSuccess(true);
			} catch (Exception e) {
				objCorgCustomerWiseResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objCorgCustomerWiseResultBean;
	}
	
	@RequestMapping(value = "/viewRebillSum", method = RequestMethod.POST)
	public @ResponseBody DnRequestResultBean viewRebillSum(@RequestBody DnRequestBean objCorgCustomerWiseBean) {
		List<DnRequestBean> lCorgList = new ArrayList<DnRequestBean>();
		DnRequestResultBean objCorgCustomerWiseResultBean = new DnRequestResultBean();
		try {
			try {
				objCorgCustomerWiseResultBean = objCorgCustomerWiseService.viewRebillSum(objCorgCustomerWiseBean);				
				objCorgCustomerWiseResultBean.setSuccess(true);
			} catch (Exception e) {
				objCorgCustomerWiseResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objCorgCustomerWiseResultBean;
	}
	
	@RequestMapping(value = "/exportRebill", method = RequestMethod.POST)
	public @ResponseBody DnRequestResultBean generateRebillSumExcel(@RequestBody DnRequestBean objCorgCustomerWiseBean,HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		DnRequestResultBean reportBuilderResultBean=new DnRequestResultBean();
		try {
			DnRequestResultBean summary = objCorgCustomerWiseService.viewSummary(objCorgCustomerWiseBean);
			DnRequestResultBean details = objCorgCustomerWiseService.viewRebillSum(objCorgCustomerWiseBean);
			objCorgCustomerWiseService.generateRebillSumExcel(summary,details, ConfigurationProps.exportFilesPath,objCorgCustomerWiseBean.getYear());
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
	
	@RequestMapping(value = "/corgView", method = RequestMethod.POST)
	public @ResponseBody DnRequestResultBean corgView(@RequestBody DnRequestBean objCorgCustomerWiseBean) {
		List<DnRequestBean> lCorgList = new ArrayList<DnRequestBean>();
		DnRequestResultBean objCorgCustomerWiseResultBean = new DnRequestResultBean();
		try {
			try {
				objCorgCustomerWiseResultBean = objCorgCustomerWiseService.corgView(objCorgCustomerWiseBean);				
				objCorgCustomerWiseResultBean.setSuccess(true);
			} catch (Exception e) {
				objCorgCustomerWiseResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objCorgCustomerWiseResultBean;
	}	
	
	@RequestMapping(value = "/approveviamail")
	public ModelAndView  approveLevel1(@RequestParam ("id") String cnNum,HttpServletRequest request) {
		DnRequestResultBean corgResultBean = new DnRequestResultBean();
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
		DnRequestResultBean corgResultBean = new DnRequestResultBean();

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

	
	
	
	

	
}
