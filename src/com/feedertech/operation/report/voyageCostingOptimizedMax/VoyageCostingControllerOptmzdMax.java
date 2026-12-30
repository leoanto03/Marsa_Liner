package com.feedertech.operation.report.voyageCostingOptimizedMax;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "voyageCostingOptmzdMax")
public class VoyageCostingControllerOptmzdMax {
	
	//private final static Logger LOGGER = LoggerFactory.getLogger(VoyageCostingController.class);

		@Autowired
		private VoyageCostingServiceOptmzdMax VoyageCostingServiceOptmzd;
		
		@Autowired
		VoyageCostingDAOOptmzdMax VoyageCostingDAO;
				
		@Autowired
		AuditLogDAO auditLogDao;
		
		@RequestMapping(value = "/exportExcelOptmzd")
		public @ResponseBody VoyageCostingResultBeanOptmzdMax exportExcel(@RequestParam("voyage") String voyage, @RequestParam("revenueParam") String revenueParam, HttpServletRequest request, HttpServletResponse response) throws Exception {
			VoyageCostingResultBeanOptmzdMax objVoyageCostingResultBean = new VoyageCostingResultBeanOptmzdMax();
			String timeStamp = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());
			try {
				System.out.println("exportExcel start"+timeStamp);
				String imgPath = request.getServletContext().getRealPath("/MARSALINER/img");
				String fileName = VoyageCostingServiceOptmzd.excelExport(ConfigurationProps.exportFilesPath, imgPath, voyage, revenueParam, "NO");
				objVoyageCostingResultBean.setFileName(fileName);
				objVoyageCostingResultBean.setSuccess(true);
				timeStamp = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());
				System.out.println("exportExcel end"+timeStamp);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			} finally {
				try {
					auditLogDao.auditLogForInsertList("","F0199","","EXPORT TO EXCEL");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
			return objVoyageCostingResultBean;
		}
		
}
