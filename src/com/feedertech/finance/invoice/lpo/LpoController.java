package com.feedertech.finance.invoice.lpo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/invoice/lpo")
public class LpoController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(LpoController.class);

	@Autowired
	private LpoService lpoService;

	@RequestMapping("/getSupplierList")
	public @ResponseBody List<LpoListBean> getSupplierList() throws CustomException {
		List<LpoListBean> listVendormaster = new ArrayList<>();
		try {
			listVendormaster = lpoService.getSupplierList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return listVendormaster;
	}

	/*
	 * @RequestMapping("/getPurchaseNo") public @ResponseBody List<LpoListBean>
	 * getPurchaseNo() throws CustomException { List<LpoListBean> purchaseNoList
	 * = new ArrayList<LpoListBean>(); try { purchaseNoList =
	 * lpoService.getPurchaseNo(); } catch (Exception e) { //LOGGER.error("Error",
	 * e); throw new CustomException(); }
	 * 
	 * return purchaseNoList; }
	 */

	@RequestMapping("/getCompanyList")
	public @ResponseBody List<LpoListBean> getCompanyList() throws CustomException {
		List<LpoListBean> purchaseNoList = new ArrayList<>();
		try {
			purchaseNoList = lpoService.getCompanyList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return purchaseNoList;
	}

	@RequestMapping("/getSupplierCur")
	public @ResponseBody List<LpoListBean> getSupplierCur(@RequestBody String supplierCode) throws CustomException {
		List<LpoListBean> supplierCur = new ArrayList<>();
		try {
			supplierCur = lpoService.getSupplierCur(supplierCode);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return supplierCur;
	}

	@RequestMapping("/getPurchaseCur")
	public @ResponseBody List<LpoListBean> getPurchaseCur(@RequestBody String purchaseNo) throws CustomException {
		List<LpoListBean> purchaseCur = new ArrayList<>();
		try {
			purchaseCur = lpoService.getPurchaseCur(purchaseNo);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return purchaseCur;
	}

	@RequestMapping("/getSubGroupList")
	public @ResponseBody List<LpoListBean> getSubGroupListDrpDwn() throws CustomException {
		List<LpoListBean> lSubGrpLst = new ArrayList<>();
		try {
			lSubGrpLst = lpoService.getSubGroupListDrpDwn();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSubGrpLst;
	}

	@RequestMapping("/getAccountList")
	public @ResponseBody List<LpoListBean> getLpoAccountListDrpDwn() throws CustomException {
		List<LpoListBean> acctLst = new ArrayList<>();
		try {
			acctLst = lpoService.getLpoAccountListDrpDwn();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return acctLst;
	}

	@RequestMapping("/getSubAccountList")
	public @ResponseBody List<LpoListBean> getSubAccountList() throws CustomException {
		List<LpoListBean> lsubacctLst = new ArrayList<>();
		try {
			lsubacctLst = lpoService.getSubAccountList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lsubacctLst;
	}

	@RequestMapping("/getCurrencyList")
	public @ResponseBody List<LpoDetailBean> getCurrencyList() throws CustomException {
		List<LpoDetailBean> currencyList = new ArrayList<>();
		try {
			currencyList = lpoService.getCurrencyList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return currencyList;
	}

	@RequestMapping("/getSubGrpAccountList")
	public @ResponseBody List<LpoListBean> getSubGrpAccountList(@RequestBody String subGrp) throws CustomException {
		List<LpoListBean> acctLst = new ArrayList<>();
		try {
			acctLst = lpoService.getSubGrpAccountList(subGrp);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return acctLst;
	}

	@RequestMapping("/savePurInv")
	public @ResponseBody LpoResultBean saveLpo(@RequestBody LpoListBean objLpoBean) throws Exception {
		boolean isAdded = false;
		LpoResultBean objResultBean = new LpoResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			objLpoBean.setUserId(userDetails.getUserId());

			objResultBean = lpoService.addLpo(objLpoBean);
			objResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return objResultBean;
	}
	
	@RequestMapping("/updateLpo")
	public @ResponseBody boolean updateLpo(@RequestBody LpoListBean objLpoBean) throws Exception {
		boolean isupdated = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			objLpoBean.setUserId(userDetails.getUserId());
			isupdated = lpoService.updateLpo(objLpoBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return isupdated;
	}

	@RequestMapping("/list")
	public @ResponseBody LpoResultBean getPurchaseInvHdrListBean(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		LpoResultBean objPurInvLstHdrResultBean = new LpoResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objPurInvLstHdrResultBean.setLpoList(lpoService.getPurchaseInvHdrList(formCode, userId));
			objPurInvLstHdrResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPurInvLstHdrResultBean;
	}
	
	
	@RequestMapping("/search")
	public @ResponseBody LpoResultBean getPurchaseInvsearchListBean(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode,@RequestParam("LpoNo") String sLpoNo) throws CustomException {
		LpoResultBean objPurInvLstHdrResultBean = new LpoResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objPurInvLstHdrResultBean.setLpoList(lpoService.getPurchaseInvsearchListBean(formCode, userId,sLpoNo));
			objPurInvLstHdrResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPurInvLstHdrResultBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteLpo(@RequestBody String invoiceNO) throws Exception {
		boolean isDeleted = false;
		isDeleted = lpoService.deleteLpo(invoiceNO);
		return isDeleted;
	}

	@RequestMapping("/getLpoDetail")
	public @ResponseBody LpoListBean getLpoDetail(@RequestParam("lpoNo") String sLpoNo) throws CustomException {
		LpoListBean objLpoListBean = new LpoListBean();
		try {
			objLpoListBean = lpoService.getLpoDetail(sLpoNo);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objLpoListBean;
	}

	@RequestMapping("/print")
	public ModelAndView printLPO(@RequestParam("lpoNo") String lpoNo) throws Exception {
		ModelAndView obj = null;
		obj = new ModelAndView("finance/transaction/print/printLPO");

		LPOListPrintBean objBean = new LPOListPrintBean();
		objBean = lpoService.getLPOForView(lpoNo);

		obj.addObject("LPOList", objBean);

		return obj;
	}

	@RequestMapping("/reverseLpoNo")
	public @ResponseBody List<SelectivityBean> getReversedLpoNo() throws CustomException {
		List<SelectivityBean> reverseLpoNoList = new ArrayList<>();
		try {
			reverseLpoNoList = lpoService.getReverseLpoNoList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return reverseLpoNoList;
	}

	@RequestMapping("/reverseLpo")
	public @ResponseBody LpoResultBean reverseLpo(@RequestBody LpoListBean objLpoBean) throws CustomException {
		LpoResultBean objLpoResultBean = new LpoResultBean();
		boolean isSuccess = false;
		String sErrorMessage = "";
		try {
			objLpoResultBean = lpoService.reverseLpo(objLpoBean);
		//	isSuccess = true;
			objLpoResultBean.setsErrorMessage(sErrorMessage);
			//objLpoResultBean.setSuccess(isSuccess);
		} catch (CustomException e) {
			sErrorMessage = "Error.Please try again later!..";
			isSuccess = false;
			objLpoResultBean.setsErrorMessage(sErrorMessage);
			objLpoResultBean.setSuccess(isSuccess);
			//LOGGER.error("Error", e);
			throw new CustomException();

		}catch (Exception e) {
			sErrorMessage = "Error.Please try again later!..";
			isSuccess = false;
			objLpoResultBean.setsErrorMessage(sErrorMessage);
			objLpoResultBean.setSuccess(isSuccess);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objLpoResultBean;
		
		/*LpoResultBean lpoResultBean = new LpoResultBean();
		try {
			lpoResultBean = lpoService.reverseLpo(objLpoBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lpoResultBean;*/
	}
}
