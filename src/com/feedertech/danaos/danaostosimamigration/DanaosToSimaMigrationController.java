package com.feedertech.danaos.danaostosimamigration;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceResultBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceService;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/danaostosimamigration")
public class DanaosToSimaMigrationController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(DanaosToSimaMigrationController.class);

	@Autowired
	private DanaosToSimaMigrationService danaosToSimaMigrationService;
	
	@Autowired
	private PurchaseInvoiceService purchaseInvoiceService;

	// Getting LPO List
	@RequestMapping("/lpolist")
	public @ResponseBody DanaosToSimaMigrationResultBean getDanaosToSimaMigrationLPOList(@RequestParam("limit") int limit,
			@RequestParam("offset") int offset) throws CustomException, InterruptedException {
		DanaosToSimaMigrationResultBean objDanaosToSimaMigrationResultBean = new DanaosToSimaMigrationResultBean();

		if (offset < 5000) {
			try {
				objDanaosToSimaMigrationResultBean.setlDanaosToSimaMigrationBeanLPO(danaosToSimaMigrationService.getDanaosToSimaMigrationLPOList(
						limit, offset));
				objDanaosToSimaMigrationResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}

		return objDanaosToSimaMigrationResultBean;
	}

	// Getting LPO List
	@RequestMapping("/invoicelist")
	public @ResponseBody DanaosToSimaMigrationResultBean getDanaosToSimaMigrationInvoiceList(@RequestParam("limit") int limit,
			@RequestParam("offset") int offset) throws CustomException, InterruptedException {
		DanaosToSimaMigrationResultBean objDanaosToSimaMigrationResultBean = new DanaosToSimaMigrationResultBean();

		if (offset < 5000) {
			try {
				objDanaosToSimaMigrationResultBean.setlDanaosToSimaMigrationBeanInvoice(danaosToSimaMigrationService
						.getDanaosToSimaMigrationInvoiceList(limit, offset));
				objDanaosToSimaMigrationResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}

		return objDanaosToSimaMigrationResultBean;
	}

	// Check Supplier Name
	@RequestMapping("/checkLpoSupplier")
	public @ResponseBody DanaosToSimaMigrationResultBean checkSupplierName(@RequestBody DanaosToSimaMigrationBean danaosToSimaMigrationBean)
			throws Exception {
		DanaosToSimaMigrationResultBean danaosToSimaMigrationResultBean = new DanaosToSimaMigrationResultBean();
		try {
			danaosToSimaMigrationResultBean = (danaosToSimaMigrationService.checkSupplierName(danaosToSimaMigrationBean));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return danaosToSimaMigrationResultBean;
	}

	// Check All Supplier Name
	@RequestMapping("/checkAllLpoSupplier")
	public @ResponseBody DanaosToSimaMigrationResultBean checkAllSupplierName(
			@RequestBody List<DanaosToSimaMigrationBean> lDanaosToSimaMigrationBeanLPO) throws Exception {
		DanaosToSimaMigrationResultBean objDanaosToSimaMigrationResultBean = new DanaosToSimaMigrationResultBean();
		try {
			objDanaosToSimaMigrationResultBean.setlDanaosToSimaMigrationBeanLPO(danaosToSimaMigrationService
					.checkAllSupplierName(lDanaosToSimaMigrationBeanLPO));
			objDanaosToSimaMigrationResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return objDanaosToSimaMigrationResultBean;
	}

	@RequestMapping("/saveLPOList")
	public @ResponseBody DanaosToSimaMigrationResultBean saveLpoList(@RequestBody List<DanaosToSimaMigrationBean> lDanaosToSimaMigrationBeanLPO)
			throws Exception {
		ArrayList LpoList = new ArrayList();
		System.out.println("save LPO");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		DanaosToSimaMigrationResultBean resultBean = new DanaosToSimaMigrationResultBean();

		try {
			resultBean.setMessage(danaosToSimaMigrationService.saveLpoList(userId, lDanaosToSimaMigrationBeanLPO));

		} catch (Exception e) {
		//	//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;
	}

	@RequestMapping("/saveLPO")
	public @ResponseBody DanaosToSimaMigrationResultBean saveLpo(@RequestBody DanaosToSimaMigrationBean danaosToSimaMigrationBeanLPO)
			throws Exception {
		ArrayList LpoList = new ArrayList();
		System.out.println("save LPO"+danaosToSimaMigrationBeanLPO.getMigratedLpoDate());
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		DanaosToSimaMigrationResultBean resultBean = new DanaosToSimaMigrationResultBean();

		try {
			resultBean.setMessage(danaosToSimaMigrationService.saveLpo(userId, danaosToSimaMigrationBeanLPO));

		} catch (Exception e) {
			////LOGGER.error("Error", e);
			resultBean.setMessage(e.getMessage());
			throw new CustomException();
		
		}
		return resultBean;
	}

	@RequestMapping("/savePINList")
	public @ResponseBody DanaosToSimaMigrationResultBean savePinList(@RequestBody List<DanaosToSimaMigrationBean> lDanaosToSimaMigrationBeanLPO)
			throws Exception {
		ArrayList LpoList = new ArrayList();
		System.out.println("save LPO");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		DanaosToSimaMigrationResultBean resultBean = new DanaosToSimaMigrationResultBean();

		try {
			String msg = danaosToSimaMigrationService.savePinList(userId, lDanaosToSimaMigrationBeanLPO);
			if ("Success".equalsIgnoreCase(msg)) {
				resultBean.setMessage("Purchase invoice saved successfully!");
				resultBean.setSuccess(true);
			} else {
				resultBean.setMessage(msg);
				resultBean.setSuccess(false);
			}

		} catch (Exception e) {
			resultBean.setSuccess(false);
		//	//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return resultBean;
	}

	@RequestMapping("/savePIN")
	public @ResponseBody DanaosToSimaMigrationResultBean savePin(@RequestBody DanaosToSimaMigrationBean danaosToSimaMigrationBeanLPO)
			throws Exception {
		ArrayList LpoList = new ArrayList();
		System.out.println("save LPO");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		DanaosToSimaMigrationResultBean resultBean = new DanaosToSimaMigrationResultBean();

		try {
			resultBean = danaosToSimaMigrationService.savePin(userId, danaosToSimaMigrationBeanLPO);
			if ("Success".equalsIgnoreCase(resultBean.getMessage())) {
				resultBean.setMessage("Purchase invoice saved successfully!");
				resultBean.setSuccess(true);
			} else {
				resultBean.setMessage("Purchase invoice not saved");
				resultBean.setSuccess(false);
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return resultBean;
	}

	@RequestMapping("/getPurchaseInvoiceDetail")
	public @ResponseBody PurchaseInvoiceListBean getPurchaseInvoiceDetail(@RequestParam("purchaseInvoiceNo") String sPurchaseInvoiceNo)
			throws CustomException {
		PurchaseInvoiceListBean objPurchaseInvoiceListBean = new PurchaseInvoiceListBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			objPurchaseInvoiceListBean = danaosToSimaMigrationService.getPurchaseInvoiceDetail(sPurchaseInvoiceNo, userDetails.getCompanyCode(),
					userDetails.getUserId());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPurchaseInvoiceListBean;
	}
	
	//Controller change
	@RequestMapping("/savePurInv")
	public @ResponseBody PurchaseInvoiceResultBean savePurchaseInvoice(@RequestBody PurchaseInvoiceListBean objPurchaseInvoiceBean) throws Exception {
		boolean isAdded = false;
		PurchaseInvoiceResultBean objResultBean = new PurchaseInvoiceResultBean();
		String sInvoiceNo="";
		
		try {
			sInvoiceNo = purchaseInvoiceService.checkPINExist(objPurchaseInvoiceBean);

			if(sInvoiceNo!=""){
				objResultBean.setPurchaseInvoiceNo(sInvoiceNo);
				objResultBean.setSuccess(false);
				objResultBean.setMessage("Purchase Invoice Already Exists " +sInvoiceNo);
			}else{
				objResultBean = purchaseInvoiceService.addPurchaseInvoice(objPurchaseInvoiceBean);
			}
		} catch (Exception e) {
			objResultBean.setSuccess(false);
			//LOGGER.error("Error", e);			
			throw new CustomException();

		}
		return objResultBean;
	}

}
