package com.feedertech.finance.controlscreen.charterhirepopupservice;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.operations.vesselapproval.VesselApprovalResultBean;
@RestController
@RequestMapping(value = "app/charterhirestatement")
public class CharterHirePopUpController {
	@Autowired
	private CharterHirePopUpService CharterHirePopUpService;
	@RequestMapping("/list")  
	public @ResponseBody List<CharterHirePopUpListBean> getList(@RequestParam("charterHireCode") String no) throws Exception {
		System.out.println(" LIST...");

		List<CharterHirePopUpListBean> list = new ArrayList<>();
		
		list=CharterHirePopUpService.getList(no);

		return list;
	}
	@RequestMapping("/calculationlist")  
	public @ResponseBody List<CharterHirePopUpListBean> getCalculationList(@RequestParam("vesselcode") String no) throws Exception {
		System.out.println(" LIST...");

		List<CharterHirePopUpListBean> list = new ArrayList<>();
		
		list=CharterHirePopUpService.getCalculationList(no);

		return list;
	}
	//Add Method
	@RequestMapping(value = "/save" ,method = RequestMethod.POST)
	public  CharterHirePopUpBean save(@RequestBody CharterHirePopUpBean bean) {
		CharterHirePopUpBean objbranchResultBean = new CharterHirePopUpBean();
		try {
			objbranchResultBean = CharterHirePopUpService.insert(bean);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		return objbranchResultBean;

	}
	
	@RequestMapping("/saveuploadfile")
	public @ResponseBody CharterHirePopUpResultBean saveuploadfile(@RequestParam("file") MultipartFile file,@RequestParam("charterstmtcode") String dbCode, HttpServletRequest request) throws CustomException {
		CharterHirePopUpResultBean objDataBankResultBean= new CharterHirePopUpResultBean();
		try {

			
			String filepath = ConfigurationProps.exportFilesPath+"/"+dbCode;
			String path = filepath+"/"+ FileNameUtil.sanitize(file.getOriginalFilename());

			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			
			CharterHirePopUpService.insertFiles(dbCode, FileNameUtil.sanitize(file.getOriginalFilename()),filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objDataBankResultBean;
	}
	@RequestMapping(value="/edit") 
	public @ResponseBody  CharterHirePopUpBean getEdit(@RequestParam("charterHireStmtCode") String no) {
	
		CharterHirePopUpBean bean = new CharterHirePopUpBean();
		try {
			bean = CharterHirePopUpService.edit(no);
		}catch(Exception e) {
			e.printStackTrace();
		}

		return bean;
	}
	//Update Method
			@RequestMapping(value = "/update" ,method = RequestMethod.POST)
			public  CharterHirePopUpBean update(@RequestBody CharterHirePopUpBean bean) {
				CharterHirePopUpBean bean1 = new CharterHirePopUpBean();
				try {
					bean1 = CharterHirePopUpService.update(bean);
					
				} catch (Exception e) {
					e.printStackTrace();
				} 
				return bean1;
			}
			
			@RequestMapping("/deleteStmtFile")
			public @ResponseBody VesselApprovalResultBean deleteStmtFile(@RequestParam String charterHireStmtCode,String name)
					throws Exception {
				VesselApprovalResultBean objVesselApprovalResultBean = new VesselApprovalResultBean();
				try {
					boolean isSuccess = CharterHirePopUpService.deleteStmtFile( charterHireStmtCode, name);
					objVesselApprovalResultBean.setSuccess(isSuccess);
				} catch (Exception e) {
					e.printStackTrace();
					throw new CustomException();
				}
				return objVesselApprovalResultBean;
			}
	
}
