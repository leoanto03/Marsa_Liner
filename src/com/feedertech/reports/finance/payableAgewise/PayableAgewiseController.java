package com.feedertech.reports.finance.payableAgewise;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/apAgewise")
public class PayableAgewiseController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PayableAgewiseController.class);

	@Autowired
	private PayableAgewiseService objPayableAgewiseService;

	@RequestMapping(value = "/getApAgewiseHdr", method = RequestMethod.POST)
	public @ResponseBody PayableAgewiseResultBean getApAgewiseHdr(@RequestBody PayableAgewiseBean objPayableAgewiseBean) {
		List<PayableAgewiseBean> lPayableAgewiseHdrList = new ArrayList<PayableAgewiseBean>();
		PayableAgewiseResultBean objPayableAgewiseResultBean = new PayableAgewiseResultBean();
		try {
			try {
				lPayableAgewiseHdrList = objPayableAgewiseService.getPayableAgewiseHdr(objPayableAgewiseBean);
				objPayableAgewiseResultBean.setlPayableAgewiseHdrList(lPayableAgewiseHdrList);
				objPayableAgewiseResultBean.setSuccess(true);
			} catch (Exception e) {
				objPayableAgewiseResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objPayableAgewiseResultBean;
	}

	@RequestMapping(value = "/getApAgewiseDtl", method = RequestMethod.POST)
	public @ResponseBody PayableAgewiseResultBean getArAgewiseDtl(@RequestBody PayableAgewiseBean objPayableAgewiseBean) {
		List<PayableAgewiseBean> lPayableAgewiseDtlList = new ArrayList<PayableAgewiseBean>();
		PayableAgewiseResultBean objPayableAgewiseResultBean = new PayableAgewiseResultBean();
		try {
			try {
				lPayableAgewiseDtlList = objPayableAgewiseService.getApAgewiseDtl(objPayableAgewiseBean);
				objPayableAgewiseResultBean.setlPayableAgewiseDtlList(lPayableAgewiseDtlList);
				objPayableAgewiseResultBean.setSuccess(true);
			} catch (Exception e) {
				objPayableAgewiseResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objPayableAgewiseResultBean;
	}

	@RequestMapping(value = "/exportAPAgewiseExcel", method = RequestMethod.POST)
	public @ResponseBody PayableAgewiseResultBean exportAPAgewiseExcel(@RequestBody PayableAgewiseBean objPayableAgewiseBean,
			HttpServletRequest request, HttpServletResponse response) {
		PayableAgewiseResultBean objPayableAgewiseResultBean = new PayableAgewiseResultBean();
		boolean isSuccess = false;
		try {
			try {
				isSuccess = objPayableAgewiseService.exportAPAgewiseExcel(ConfigurationProps.exportFilesPath, objPayableAgewiseBean);
				objPayableAgewiseResultBean.setSuccess(isSuccess);
			} catch (Exception e) {
				objPayableAgewiseResultBean.setSuccess(isSuccess);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objPayableAgewiseResultBean;
	}
	
	@RequestMapping(value = "/exportAPAgewiseExcelnew", method = RequestMethod.POST)
	public @ResponseBody PayableAgewiseResultBean exportAPAgewiseExcelnew(@RequestBody PayableAgewiseBean objPayableAgewiseBean,
			HttpServletRequest request, HttpServletResponse response) {
		PayableAgewiseResultBean objPayableAgewiseResultBean = new PayableAgewiseResultBean();
		boolean isSuccess = false;
		try {
			try {
				isSuccess = objPayableAgewiseService.exportAPAgewiseExcelnew(ConfigurationProps.exportFilesPath, objPayableAgewiseBean);
				objPayableAgewiseResultBean.setSuccess(isSuccess);
			} catch (Exception e) {
				objPayableAgewiseResultBean.setSuccess(isSuccess);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objPayableAgewiseResultBean;
	}

	// ════════════════════════════════════════════════════════════════════════
	// SUPPLIER SOA POPUP ENDPOINTS
	// ════════════════════════════════════════════════════════════════════════
	@RequestMapping(value = "/getSupplierSoaBreakup", method = RequestMethod.POST)
	public @ResponseBody PayableAgewiseResultBean getSupplierSoaBreakup(@RequestBody PayableAgewiseBean bean) {
		PayableAgewiseResultBean result = new PayableAgewiseResultBean();
		try {
			result = objPayableAgewiseService.getSupplierSoaBreakup(bean);
		} catch (Exception e) {
			result.setSuccess(false);
		}
		return result;
	}

	@RequestMapping(value = "/exportSupplierSoaBreakup", method = RequestMethod.POST)
	public @ResponseBody PayableAgewiseResultBean exportSupplierSoaBreakup(@RequestBody PayableAgewiseBean bean,
			HttpServletRequest request, HttpServletResponse response) {
		PayableAgewiseResultBean result = new PayableAgewiseResultBean();
		boolean isSuccess = false;
		try {
			try {
				isSuccess = objPayableAgewiseService.exportSupplierSoaBreakup(ConfigurationProps.exportFilesPath, bean);
				result.setSuccess(isSuccess);
			} catch (Exception e) {
				result.setSuccess(false);
				throw new CustomException();
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		return result;
	}
}
