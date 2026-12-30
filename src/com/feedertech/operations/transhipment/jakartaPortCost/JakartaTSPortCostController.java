package com.feedertech.operations.transhipment.jakartaPortCost;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/tsJakarta")
public class JakartaTSPortCostController {

	@Autowired
	private JakartaTSPortCostService tsPortCostService;
	
	
	@RequestMapping("/list")
	public @ResponseBody JakartaTSPortCostResultBean getRateControlList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		JakartaTSPortCostResultBean objTSPortCostResultBean = new JakartaTSPortCostResultBean();

		if (offset < 5000) {
			try {
				objTSPortCostResultBean.setlRateControlBean(tsPortCostService.getRateControlList(limit, offset));
				objTSPortCostResultBean.setSuccess(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		return objTSPortCostResultBean;
	}
	
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody JakartaTSPortCostResultBean addRateControl(@RequestBody JakartaTSPortCostBean objTSPortCostBean){
		JakartaTSPortCostResultBean objTSPortCostResultBean = new JakartaTSPortCostResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			objTSPortCostBean.setUserId(userId);
			objTSPortCostResultBean = tsPortCostService.addRateControl(objTSPortCostBean);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return objTSPortCostResultBean;
	}
	

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody JakartaTSPortCostResultBean updateRateControl(@RequestBody JakartaTSPortCostBean objTSPortCostBean) {
		JakartaTSPortCostResultBean objTSPortCostResultBean = new JakartaTSPortCostResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			objTSPortCostBean.setUserId(userId);
			
			objTSPortCostResultBean = tsPortCostService.updateRateControl(objTSPortCostBean);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return objTSPortCostResultBean;
	}

	@RequestMapping("/getRateControlEditList")
	public @ResponseBody JakartaTSPortCostBean getRateControlEditList(@RequestParam("rateControlCode") String rateControlCode) throws Exception {
		JakartaTSPortCostBean objControlBean = new JakartaTSPortCostBean();
		objControlBean = tsPortCostService.getRateControlEditList(rateControlCode);
		return objControlBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteDistance(@RequestBody String rCode) throws Exception {
		boolean isDeleted = false;
		isDeleted = tsPortCostService.deleteRateControl(rCode);
		return isDeleted;
	}
	
	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody JakartaTSPortCostResultBean exportExcel( HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		JakartaTSPortCostResultBean reportBuilderResultBean = new JakartaTSPortCostResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String userId = userDetails.getUserId();
			tsPortCostService.excellexport(ConfigurationProps.exportFilesPath, null);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
	
	@RequestMapping("/saveuploadfile")
	public @ResponseBody JakartaTSPortCostResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("quotation") String quotation, HttpServletRequest request) throws CustomException {
		JakartaTSPortCostResultBean objQuotationResultBean= new JakartaTSPortCostResultBean();
		String filepath = "";
		try {
				
			if(quotation.contains(",")) {
				String [] splitquot = quotation.split(",");
				for(int i=0;i<splitquot.length;i++) {
					
					filepath = ConfigurationProps.jakartaFilesPath+"/"+splitquot[i];
					
					String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());

					File checkfile = new File(filepath);
					if (!checkfile.exists())
						checkfile.mkdir();

					File convFile = new File(path);

					FileOutputStream fos = new FileOutputStream(convFile);
					fos.write(file.getBytes());
					fos.close();
					
				tsPortCostService.insertFiles(splitquot[i], FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
				}
			}else {
				
				filepath = ConfigurationProps.jakartaFilesPath+"/"+quotation;
				
				String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());

				File checkfile = new File(filepath);
				if (!checkfile.exists())
					checkfile.mkdir();

				File convFile = new File(path);

				FileOutputStream fos = new FileOutputStream(convFile);
				fos.write(file.getBytes());
				fos.close();
				
				tsPortCostService.insertFiles(quotation, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objQuotationResultBean;
	}
	
	@RequestMapping("/handsonData")
	public @ResponseBody JakartaTSPortCostResultBean getDropDownValue() throws CustomException {
		JakartaTSPortCostResultBean bQuotationResultBean = new JakartaTSPortCostResultBean();
		try {
			bQuotationResultBean.setLdata(tsPortCostService.getDropDownValue());
			bQuotationResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bQuotationResultBean;
	}
	
}
