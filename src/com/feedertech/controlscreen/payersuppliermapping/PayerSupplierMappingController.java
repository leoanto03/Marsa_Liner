package com.feedertech.controlscreen.payersuppliermapping;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@RestController
@RequestMapping(value = "app/payersuppliermap")
public class PayerSupplierMappingController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PayerSupplierMappingController.class);
	
	@Autowired
	PayerSupplierMappingService payerSupplierMappingService;
	
	@RequestMapping("/psmaplist")
	public @ResponseBody PayerSupplierMappingResultBean getPayerSuppMapList(@RequestParam("limit") int limit, @RequestParam("offset") int offset,
			@RequestParam("formCode") String formCode) throws CustomException {
		PayerSupplierMappingResultBean objMapResultBean = new PayerSupplierMappingResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			objMapResultBean.setlPayerSupplierMappingBean(payerSupplierMappingService.getPayerSuppMapList(formCode, userId));
			objMapResultBean.setUserId(userId);
			objMapResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objMapResultBean;
	}
	
	@RequestMapping("/getSupplierList")
	public @ResponseBody List<SelectivityBean> getSupplierList() {

		List<SelectivityBean> lSupplierList = payerSupplierMappingService.getSupplierList();

		return lSupplierList;
	}
	
	@RequestMapping("/getPayerList")
	public @ResponseBody List<SelectivityBean> getPayerList() {

		List<SelectivityBean> lPayerList = payerSupplierMappingService.getPayerList();

		return lPayerList;
	}
	
	
	@RequestMapping("/save")
	public @ResponseBody PayerSupplierMappingResultBean savePayerSupplierMapping(@RequestBody PayerSupplierMappingBean objPayerSupplierMappingBean) {
		PayerSupplierMappingResultBean objMappingResultBean = new PayerSupplierMappingResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String companyCode = userDetails.getCompanyCode();
		boolean isSuccess = false;
		try {
			isSuccess = payerSupplierMappingService.savePayerSupplierMapping(objPayerSupplierMappingBean, userId, companyCode);
			if(isSuccess)
				objMappingResultBean.setSuccess(true);
			else
				objMappingResultBean.setSuccess(false);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return objMappingResultBean;
	}
	
	
	@RequestMapping("/edit")
	public @ResponseBody PayerSupplierMappingResultBean editPayerSupplierMapping(@RequestBody String sNo) throws CustomException {
		PayerSupplierMappingResultBean rBean = new PayerSupplierMappingResultBean();
		try {
			rBean = payerSupplierMappingService.editPayerSupplierMapping(sNo);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody boolean deletePayerSupplierMapping(@RequestBody String sNo) throws Exception {
		boolean isDeleted = false;
		isDeleted = payerSupplierMappingService.deletePayerSupplierMapping(sNo);
		return isDeleted;
	}
	
	@RequestMapping("/update")
	public @ResponseBody PayerSupplierMappingResultBean updatePayerSupplierMapping(@RequestBody PayerSupplierMappingBean objPayerSupplierMappingBean) {
		
		PayerSupplierMappingResultBean objMappingResultBean = new PayerSupplierMappingResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String companyCode = userDetails.getCompanyCode();
		boolean isSuccess = false;
		
		try {
			isSuccess = payerSupplierMappingService.updatePayerSupplierMapping(objPayerSupplierMappingBean, userId, companyCode);
			if(isSuccess)
				objMappingResultBean.setSuccess(true);
			else
				objMappingResultBean.setSuccess(false);

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
		}
		return objMappingResultBean;
	}
}
