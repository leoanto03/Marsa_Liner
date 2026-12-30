package com.feedertech.commercial.purchaseOrder;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.CipherCryptoAdmin;

//import com.idaas.util.CommonUtil;

@Controller

public class MasterSupplierFeedbackController {

	@Autowired
	private PurchaseOrderService purchaseOrderService;
	
	@RequestMapping("/bunkerFeedback/{poNumber}/{time}/{error}")
	public ModelAndView bunkerFeedbackPage(HttpServletRequest request, HttpServletResponse response,@PathVariable String poNumber,@PathVariable String time,@PathVariable String error)
			throws CustomException {
//		userName = userName.replaceAll("@", "/");
		Long time1;
//		String redirect = "http://localhost:8087/MARSALINER/loginagain";
		String redirect = "https://80.227.247.14:8041/MARSALINER/loginagain";
		ModelAndView mv = new ModelAndView("/layout/masterFeedbackForm");
		try {
			time1 = Long.parseLong(CipherCryptoAdmin.Decrypt(time.replaceAll("@", "/")));
			/*
			 * if (Calendar.getInstance().getTimeInMillis() - time1 < 86400000)
			 * {
			 */
				String poNumberDecrypt = CipherCryptoAdmin.Decrypt(poNumber.replaceAll("@", "/"));
				boolean condition = purchaseOrderService.checkPOFeedbackSumitted(poNumberDecrypt);
				PurchaseOrderBean objPurchaseOrderResultBean = new PurchaseOrderBean();
				if (!condition) {
					objPurchaseOrderResultBean = purchaseOrderService.getPurchaseOrderPrint(poNumberDecrypt);
					mv.addObject("vessel", objPurchaseOrderResultBean.getVessel());
					mv.addObject("voyage", objPurchaseOrderResultBean.getVoyage());
					mv.addObject("port", objPurchaseOrderResultBean.getPort());
					mv.addObject("supplyDate", objPurchaseOrderResultBean.getSupplierDate());
					mv.addObject("supplier", objPurchaseOrderResultBean.getPhysicalSupplier());
					mv.addObject("poNumber", poNumber);
					mv.addObject("bunkerConfNo", objPurchaseOrderResultBean.getBunkerConf());
					mv.addObject("errMsg", error);
					mv.addObject("reTime", time);
					mv.addObject("onLoad", true);
					mv.addObject("timeValid", true);
					mv.addObject("poFeedbackSubmitted", false);
					mv.addObject("URL","https://80.227.247.14:8041/MARSALINER/bunkerFeedback/"+ poNumber +"/"+time+"/"+ error);
//					mv.addObject("URL", "http://localhost:8087/bunkerFeedback/" + poNumber + "/" + time + "/" + error);
				} else {
					mv.addObject("poNumber", poNumber);
					mv.addObject("errMsg", "Feedback Already submitted!");
					mv.addObject("reTime", time);
					mv.addObject("onLoad", true);
					mv.addObject("timeValid", true);
					mv.addObject("poFeedbackSubmitted", true);
					mv.addObject("URL","https://80.227.247.14:8041/MARSALINER/bunkerFeedback/"+ poNumber +"/"+time+"/"+ "Feedback Already submitted!");
//					mv.addObject("URL", "http://localhost:8087/bunkerFeedback/" + poNumber + "/" + time + "/" + "Feedback Already submitted!");
				} 
			/*} else {
				error = "Link Expired!";
				mv.addObject("poNumber", poNumber);
				mv.addObject("errMsg", error);
				mv.addObject("reTime", time);
				mv.addObject("onLoad", true);
				mv.addObject("timeValid", false);
				mv.addObject("URL","https://80.227.247.14:8041/MARSALINER/bunkerFeedback/"+ poNumber +"/"+time+"/"+ error);
				//mv.addObject("URL", "http://localhost:8087/bunkerFeedback/" + poNumber + "/" + time + "/" + error);
			}*/
		}catch (Exception e) {
			e.printStackTrace();
		}
		return mv;
	}
	
	@RequestMapping("/submitMasterFeedback")
	public @ResponseBody ModelAndView submitMasterFeedback(HttpServletRequest request, HttpServletResponse response)
			throws CustomException {
		String redirect = "https://80.227.247.14:8041/MARSALINER";
//		String redirect = "http://localhost:8087/MARSALINER/";
		String poNumber = "";
		Long time;
		PurchaseOrderBean setBeanValues = new PurchaseOrderBean();
		ModelAndView mv = new ModelAndView("/layout/masterFeedbackForm");
		try {
			request.getRequestURL().toString();
			time = Long.parseLong(CipherCryptoAdmin.Decrypt(request.getParameter("reTime").replaceAll("@", "/")));
			System.out.println(request.getParameter("pointOne"));
			System.out.println(request.getParameter("pointTwo"));
			System.out.println(request.getParameter("pointThr"));
			System.out.println(request.getParameter("pointFou"));
			System.out.println(request.getParameter("pointFiv"));
			System.out.println(request.getParameter("pointSix"));
			System.out.println(request.getParameter("pointSev"));
			System.out.println(request.getParameter("pointEig"));
			System.out.println(request.getParameter("pointNine"));
			System.out.println(request.getParameter("pointTen"));
			/* if(Calendar.getInstance().getTimeInMillis()-time < 86400000){ */
			poNumber = CipherCryptoAdmin.Decrypt(request.getParameter("poNumber").replaceAll("@", "/"));
//				userName = userName.replaceAll("@", "/");
				setBeanValues.setPointOne(request.getParameter("pointOne"));
				setBeanValues.setPointTwo(request.getParameter("pointTwo"));
				setBeanValues.setPointThree(request.getParameter("pointThr"));
				setBeanValues.setPointFour(request.getParameter("pointFou"));
				setBeanValues.setPointFive(request.getParameter("pointFiv"));
				setBeanValues.setPointSix(request.getParameter("pointSix"));
				setBeanValues.setPointSeven(request.getParameter("pointSev"));
				setBeanValues.setPointEight(request.getParameter("pointEig"));
				setBeanValues.setPointNine(request.getParameter("pointNine"));
				setBeanValues.setPointTen(request.getParameter("pointTen"));
				setBeanValues.setRemarks(request.getParameter("remarks"));
				setBeanValues.setBarge(request.getParameter("barge"));
				setBeanValues.setCaptName(request.getParameter("name"));
				setBeanValues.setCaptRank(request.getParameter("rank"));
				setBeanValues.setCreatedBy(request.getParameter("macAddress"));
				setBeanValues.setPurchaseOrderNo(poNumber);
				setBeanValues = purchaseOrderService.submitFeedback(setBeanValues);
				if (setBeanValues.isSuccess()) {
					mv.addObject("poNumber", request.getParameter("poNumber"));
					mv.addObject("errMsg", "Feedback submitted sucessfully!");
					mv.addObject("reTime", time);
					mv.addObject("onLoad", false);
					mv.addObject("successSave", setBeanValues.isSuccess());
					mv.addObject("URL","https://80.227.247.14:8041/MARSALINER/bunkerFeedback/"+ request.getParameter("poNumber") +"/" + request.getParameter("reTime") + "/" + "Feedback submitted sucessfully!");
//					mv.addObject("URL", "http://localhost:8087/MARSALINER/bunkerFeedback/" + request.getParameter("poNumber") + "/" + request.getParameter("reTime") + "/" + "Feedback submitted sucessfully!");
				} else {
					mv.addObject("poNumber", request.getParameter("poNumber"));
					mv.addObject("errMsg", "An error occurred when submitting feedback!");
					mv.addObject("reTime", time);
					mv.addObject("onLoad", false);
					mv.addObject("successSave", false);
					mv.addObject("URL","https://80.227.247.14:8041/MARSALINER/bunkerFeedback/"+ request.getParameter("poNumber") +"/" + request.getParameter("reTime") + "/" + "An error occurred when submitting feedback!");
//					mv.addObject("URL", "http://localhost:8087/MARSALINER/bunkerFeedback/" + request.getParameter("poNumber") + "/" + request.getParameter("reTime") + "/" + "An error occurred when submitting feedback!");
				}

		/*}else{
			mv = new ModelAndView("/layout/masterFeedbackForm");
			redirect = redirect +"/bunkerFeedback/"+request.getParameter("poNumber")+"/"+request.getParameter("reTime")+"/"+"Link Expired!";
		}*/
		} catch (Exception e) {
			throw new CustomException();
		}
		
		return mv;
	}
	
}