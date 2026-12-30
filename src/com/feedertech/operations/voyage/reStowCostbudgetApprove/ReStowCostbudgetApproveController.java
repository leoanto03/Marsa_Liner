package com.feedertech.operations.voyage.reStowCostbudgetApprove;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.operation.report.voyageCostingOptimized.VoyageCostingResultBeanOptmzd;
import com.feedertech.operations.dangerousGoods.DGstatisticsBean;
import com.feedertech.operations.dangerousGoods.DangerousGoodsResultBean;
import com.feedertech.operations.voyage.miscellaneousApprove.MiscellaneousApproveBean;
import com.feedertech.operations.voyage.miscellaneousApprove.MiscellaneousApproveResultBean;


@Controller
@RequestMapping(value = "app/reStowCostbudgetApprove")
public class ReStowCostbudgetApproveController {

	@Autowired
	private ReStowCostbudgetApproveService reStowCostbudgetApproveService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/getreStowCosttariffrate")
	public @ResponseBody ReStowCostbudgetApproveResultBean getreStowCosttariffrate(@RequestBody ReStowCostbudgetApproveBean objReStowCostbudgetApproveBean, HttpServletRequest request) throws CustomException {
		ReStowCostbudgetApproveResultBean ObjReStowCostbudgetApproveResultBean = new ReStowCostbudgetApproveResultBean();
		try {
			ObjReStowCostbudgetApproveResultBean.setlReStowCostbudgetApproveBean(reStowCostbudgetApproveService.getreStowCosttariffrate(objReStowCostbudgetApproveBean));
			ObjReStowCostbudgetApproveResultBean.setSuccess(true);
		} catch (Exception e) {
			ObjReStowCostbudgetApproveResultBean.setSuccess(false);
			e.printStackTrace();
		}
		return ObjReStowCostbudgetApproveResultBean;
	}
	
	@RequestMapping("/savereStowCostbudgetApprove")
	public @ResponseBody ReStowCostbudgetApproveResultBean savereStowCostbudgetApprove(@RequestBody ReStowCostbudgetApproveBean objReStowCostbudgetApproveBean, HttpServletRequest request) throws CustomException {
		ReStowCostbudgetApproveResultBean resultBean = new ReStowCostbudgetApproveResultBean();
		try {
			resultBean = reStowCostbudgetApproveService.savereStowCostbudgetApprove(objReStowCostbudgetApproveBean, request);
		} catch (Exception e) {
			throw new CustomException();
		}
		return resultBean;
	}
	
	@RequestMapping("/saveuploadfile")
	public @ResponseBody ReStowCostbudgetApproveResultBean saveuploadfile(@RequestParam("file") MultipartFile file, @RequestParam("quotation") String quotation,
			HttpServletRequest request) throws CustomException {
		ReStowCostbudgetApproveResultBean objReStowCostbudgetApproveResultBean = new ReStowCostbudgetApproveResultBean();
		String filepath = "";
		try {
			filepath = ConfigurationProps.rstcFilesPath + "/" + quotation;
			String path = filepath + "/" + FileNameUtil.sanitize(file.getOriginalFilename());
			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();
			File convFile = new File(path);
			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			reStowCostbudgetApproveService.insertFiles(quotation, FileNameUtil.sanitize(file.getOriginalFilename()), filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objReStowCostbudgetApproveResultBean;
	}
	
	@RequestMapping("/getReStowCostView")
	public @ResponseBody ReStowCostbudgetApproveBean getReStowCostView(@RequestParam("reStowCostNo") String reStowCostNo) throws CustomException {
		ReStowCostbudgetApproveBean ObjReStowCostbudgetApproveBean = new ReStowCostbudgetApproveBean();
		try {
			ObjReStowCostbudgetApproveBean = reStowCostbudgetApproveService.getReStowCostView(reStowCostNo);
		} catch (Exception e) {
			throw new CustomException();
		}
		return ObjReStowCostbudgetApproveBean;
	}
	
	@RequestMapping("/approveFirstLevel")
	public @ResponseBody ReStowCostbudgetApproveResultBean approveFirstLevel(@RequestBody ReStowCostbudgetApproveBean objReStowCostbudgetApproveBean, HttpServletRequest request) throws CustomException {
		ReStowCostbudgetApproveResultBean objBean = new ReStowCostbudgetApproveResultBean();
		try {
			objBean = reStowCostbudgetApproveService.approveFirstLevel(objReStowCostbudgetApproveBean, request);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objBean;
	}
	
	@RequestMapping("/rejectFirstLevel")
	public @ResponseBody ReStowCostbudgetApproveResultBean rejectFirstLevel(@RequestBody ReStowCostbudgetApproveBean bean, HttpServletRequest request) throws CustomException {
		ReStowCostbudgetApproveResultBean objBean = new ReStowCostbudgetApproveResultBean();
		try {
			objBean = reStowCostbudgetApproveService.rejectFirstLevel(bean, request);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objBean;
	}
	
	@RequestMapping("/list")
	public @ResponseBody ReStowCostbudgetApproveResultBean getReStowCostbudgetApproveList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException, InterruptedException {
		ReStowCostbudgetApproveResultBean objReStowCostbudgetApproveResultBean = new ReStowCostbudgetApproveResultBean();
		if (offset < 5000) {
			try {
				objReStowCostbudgetApproveResultBean.setlReStowCostbudgetApproveBean(reStowCostbudgetApproveService.getReStowCostbudgetApproveList(limit, offset));
				objReStowCostbudgetApproveResultBean.setSuccess(true);
			} catch (Exception e) {
				throw new CustomException();
			} finally {
				try {
					Object beanLog = new Object();
					auditLogDao.auditLogForInsertList(new Object(), "F3830", "", "List");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
		}
		return objReStowCostbudgetApproveResultBean;
	}
	
	@RequestMapping("/getAllocatedInfo")
	public @ResponseBody List<ReStowCostbudgetApproveBean> getAllocatedInfo(@RequestBody ReStowCostbudgetApproveBean reStowCostbudgetApproveBean) throws CustomException {
		List<ReStowCostbudgetApproveBean> chargesList = new ArrayList<>();
		try {
			chargesList = reStowCostbudgetApproveService.getAllocatedInfo(reStowCostbudgetApproveBean);
		} catch (Exception e) {
			throw new CustomException();
		}
		return chargesList;
	}
	
	 @RequestMapping(value = "/reStowCostbudgetApproveExportExcel")
		public @ResponseBody ReStowCostbudgetApproveResultBean reStowCostbudgetApproveExportExcel(@RequestBody ReStowCostbudgetApproveBean reStowCostbudgetApproveBean, 
				HttpServletRequest request, HttpServletResponse response) throws Exception {
		 ReStowCostbudgetApproveResultBean objReStowCostbudgetApproveResultBean = new ReStowCostbudgetApproveResultBean();
			try {

				reStowCostbudgetApproveService.reStowCostbudgetApproveExportExcel(ConfigurationProps.rstcFilesPath, reStowCostbudgetApproveBean );

				objReStowCostbudgetApproveResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				e.printStackTrace();
				objReStowCostbudgetApproveResultBean.setSuccess(false);
				throw new CustomException();
				
			}
			return objReStowCostbudgetApproveResultBean;
		}
	 
	 @RequestMapping("/getValidPortList")
		public @ResponseBody ReStowCostbudgetApproveResultBean getValidPortList() throws CustomException {
		 ReStowCostbudgetApproveResultBean objBean = null;
			try {
				objBean = reStowCostbudgetApproveService.getValidPortList();
			} catch (Exception e) {
				throw new CustomException();
			}
			return objBean;
		}
	 
	 @RequestMapping("/reStowStatscnt")
		public @ResponseBody reStowStatisticsBean reStowStatscnt(@RequestBody reStowStatisticsBean objRequestBean)
				throws CustomException, InterruptedException {
		 reStowStatisticsBean res = new reStowStatisticsBean();
			try {
				res=reStowCostbudgetApproveService.reStowStatscnt(objRequestBean);

			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

			return res;
		}
	 
	 @RequestMapping("/getreStowforAprRejStats")
		public @ResponseBody ReStowCostbudgetApproveResultBean getreStowforAprRejStats(@RequestBody reStowStatisticsBean objRequestBean)
				throws CustomException, InterruptedException {
		 ReStowCostbudgetApproveResultBean objReStowResultBean = new ReStowCostbudgetApproveResultBean();
			try {
				objReStowResultBean = reStowCostbudgetApproveService.getreStowforAprRejStats(objRequestBean);
	 			
	 			
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}

			return objReStowResultBean;
		}
}
