package com.feedertech.master.mrg;

import java.io.File;
import java.io.FileOutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.employee.department.DepartmentController;
import com.feedertech.master.user.UserDetail;



@Controller
	@RequestMapping(value = "app/mrg")
	public class MrgController {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(DepartmentController.class);
	
		@Autowired
		private MrgService exchangerateService;
		
		@RequestMapping(value = "/list" ,method = RequestMethod.POST)
		public @ResponseBody List<MrgBean> getDropDown(@RequestBody MrgBean MrgBean) {
			List<MrgBean> List = new ArrayList<>();
			try {
				List=exchangerateService.getList(MrgBean);
			}catch(Exception e) {
				e.printStackTrace();
			}
			return List;
		}
		
		
		@RequestMapping(value = "/save" ,method = RequestMethod.POST)
		public @ResponseBody MrgResultBean save(@RequestBody MrgBean exchangerate) {
			MrgResultBean rsBean = new MrgResultBean();
			try {
				rsBean = exchangerateService.insert(exchangerate);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} 
			return rsBean;

		}
		
		@RequestMapping(value="/edit") 
		public @ResponseBody MrgResultBean getEdit(@RequestBody String mrgId) {
			MrgResultBean rsBean = new MrgResultBean();
			try {
				rsBean=exchangerateService.getEdit(mrgId);
			}catch(Exception e) {
				e.printStackTrace();
			}
			return rsBean;
		}
		

		@RequestMapping(value="/view") 
		public @ResponseBody MrgResultBean getView(@RequestBody String mrgId) {
			MrgResultBean rsBean = new MrgResultBean();
			try {
				rsBean=exchangerateService.getView(mrgId);
			}catch(Exception e) {
				e.printStackTrace();
			}
			return rsBean;
		}
		
		
		@RequestMapping(value = "/update" ,method = RequestMethod.POST)
		public @ResponseBody MrgResultBean Update(@RequestBody MrgBean exchangerate) {
			MrgResultBean rsBean = new MrgResultBean();
			try {
				rsBean = exchangerateService.update(exchangerate);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} 
			return rsBean;

		}
		
	
		
		@RequestMapping(value="/delete") 
		public @ResponseBody MrgResultBean deleteCustomer(@RequestParam("mrgId")  String mrgId) throws Exception {
			MrgResultBean rsBean = new MrgResultBean();
			try{
				rsBean = exchangerateService.delete(mrgId);	
			}catch(Exception e){
				LOGGER.error("Error", e);
				throw new CustomException();
			}
			
			return rsBean;
		}
		@RequestMapping(value="/deleteselectedRow") 
		public @ResponseBody MrgResultBean deleteselectedRow(@RequestBody MrgDtlBean tmpDelList) {
		//public @ResponseBody MrgResultBean deleteselectedRow(@RequestParam("tmpDelList") Integer mrgId) throws Exception {
			MrgResultBean rsBean = new MrgResultBean();
			try{
				rsBean = exchangerateService.deleteselectedRow(tmpDelList);	
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} 
			
			return rsBean;
		}
		
		

		@RequestMapping("/SendMailRRR")
		public @ResponseBody MrgBean SendMailRRR(@RequestBody MrgBean bean) throws Exception {
			MrgBean MrgBean = new MrgBean();
			boolean isDeleted = false;
			MrgBean = exchangerateService.SendMailRRR(bean);
			return MrgBean;
		}
		
		

		@RequestMapping("/SendBulkMail")
		public @ResponseBody MrgBean SendBulkMail(@RequestBody MrgBean bean, HttpServletRequest request, HttpServletResponse response) throws Exception {
			MrgBean MrgBean = new MrgBean();
			boolean isDeleted = false;
			MrgBean = exchangerateService.SendBulkMail(bean,ConfigurationProps.exportFilesPath,request,response);
			return MrgBean;
		}
		
		@RequestMapping("/getdefaultchargeList")
		public @ResponseBody List<MrgBean> getdefaultchargeList(@RequestParam("pol")  String pol,@RequestParam("crnyName")  String crnyName,@RequestParam("type")  String type,@RequestParam("pod")  String pod) throws Exception {
			List<MrgBean> listBean = new ArrayList<MrgBean>();
			try{
				listBean = exchangerateService.getdefaultchargeList(pol,crnyName,type,pod);			
			}catch(Exception e){
				e.printStackTrace();
			}
			return listBean;
		}
		

		@RequestMapping("/viewFilter")
		public @ResponseBody MrgBean viewFilter(@RequestBody MrgBean bean) throws Exception {
			MrgBean MrgBean = new MrgBean();
			boolean isDeleted = false;
			MrgBean = exchangerateService.viewFilter(bean);
			return MrgBean;
		}
		@RequestMapping("/getFeederDetail")
		public @ResponseBody List<MrgBean> getFeederDetail(@RequestParam("pol")  String pol,@RequestParam("pod")  String pod,@RequestParam("validfrom") String validfrom,@RequestParam("validTill") String validTill) throws Exception {
			List<MrgBean> listBean = new ArrayList<MrgBean>();
			try{
				listBean = exchangerateService.getFeederDetail(pol,pod,validfrom,validTill);			
			}catch(Exception e){
				e.printStackTrace();
			}
			return listBean;
		}
		
		@RequestMapping("/getMRGno")
		public @ResponseBody MrgBean getMRGno(@RequestParam("pol")  String pol,@RequestParam("pod")  String pod) throws Exception {
			MrgBean listBean = new MrgBean();
			try{
				listBean = exchangerateService.getMRGno(pol,pod);			
			}catch(Exception e){
				e.printStackTrace();
			}
			return listBean;
		}
		
@RequestMapping("/uploadfile")
public @ResponseBody MrgResultBean uploadFile(MultipartFile file) throws CustomException {
	MrgResultBean resultBean = new MrgResultBean();
	
	FileOutputStream fos =null;
	
	try {
		if (!file.isEmpty()) {
			String fileName = file.getOriginalFilename();
			if (fileName.endsWith("xls") || fileName.endsWith("xlsx") || 
					fileName.endsWith("XLS") || fileName.endsWith("XLSX")) {
//				
//				String local  = ConfigurationProps.exportFilesPath;
//				
//				String quote = null;
////				if(agentCorrectionId.contains(",")){
////					String[] quotearray = agentCorrectionId.split(",");
////					quote = quotearray[0];
////				}else{
////					 quote = agentCorrectionId;
////				}
////				
////				
//				Date currentDate = new Date();
//				String date = currentDate.getDate() + "_" + currentDate.getHours() + "_" + currentDate.getMinutes() + "_" + currentDate.getSeconds();
//				
//				String filepath = local ;
//				
//				File checkfile = new File(filepath);
//				if (!checkfile.exists())
//					checkfile.mkdir();
//				
//				String fileName1 = local +"/"+file.getOriginalFilename();
//			
//				File convFile = new File(fileName1);
//
//				FileOutputStream fos = new FileOutputStream(convFile);
//				fos.write(file.getBytes());
//				fos.close();
//				
				
				
				resultBean = exchangerateService.uploadFile(file);
				if(resultBean.getSuccess()) {


					
					String filepath = ConfigurationProps.exportFilesPath;
					String path = filepath+"/"+ file.getOriginalFilename();

					File checkfile = new File(filepath);
					if (!checkfile.exists())
						checkfile.mkdir();

					File convFile = new File(path);

					fos = new FileOutputStream(convFile);
					fos.write(file.getBytes());
					fos.close();
					
					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					String ipAddress=userDetails.getUserIpAddress();
					String buttonName = "Import";
					String uploadedBy = userDetails.getUserId();
				    DateFormat df = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				       Date dateobj = new Date();
				       //System.out.println(df.format(dateobj));
					String uploadedDate = df.format(dateobj).toString();
					MrgBean bean = new MrgBean();
					bean.setFileName(fileName);
					bean.setFilePath(filepath);
					bean.setButtonName(buttonName);
					bean.setUploadedBy(uploadedBy);
					bean.setUploadedDate(uploadedDate);
					bean.setIpAddress(ipAddress);
					
				exchangerateService.uploadInsert(bean);
				}
			} else {
				resultBean.setSuccess(false);
				resultBean.setMessage("Not a valid file format");
				//System.out.println("Not a valid file format");
			}

		} else {
			resultBean.setSuccess(false);
		}
	} catch (Exception e) {
		e.printStackTrace();
	} finally {
		try {
			fos.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	return resultBean;
}

@RequestMapping(value = "/ExportPDF", method = RequestMethod.POST)
public @ResponseBody MrgBean ExportPDF(@RequestBody MrgBean MrgBean) throws Exception {
//	MrgBean MrgBean =new MrgBean();
	List<MrgBean> list = new ArrayList<>();
//	list=exchangerateService.getList(MrgBean);

//	String fileName = ConfigurationProps.exportFilesPath + "/MRG.pdf";
	MrgBean = exchangerateService.pdfExport(MrgBean,ConfigurationProps.exportFilesPath) ;


	return MrgBean;
}

@RequestMapping(value = "/ExportPDFBulk", method = RequestMethod.POST)
public @ResponseBody MrgBean ExportPDFBulk(@RequestBody MrgBean MrgBean , HttpServletRequest request, HttpServletResponse response) throws Exception {
//	MrgBean MrgBean =new MrgBean();
//	List<MrgBean> list = new ArrayList<>();
//	list=exchangerateService.getList(MrgBean);

//	String fileName = ConfigurationProps.exportFilesPath + "/MRG.pdf";
	MrgBean = exchangerateService.pdfExportBulk(MrgBean,ConfigurationProps.exportFilesPath) ;


	return MrgBean;
}

@RequestMapping(value="/getmrgLog") 
public @ResponseBody List<MrgBean> getmrgLog() {
	List<MrgBean> rsBean = new ArrayList<>();
	try {
		rsBean=exchangerateService.getmrgLog();
	}catch(Exception e) {
		e.printStackTrace();
	}
	return rsBean;
}

@RequestMapping(value = "/ExportExcel", method = RequestMethod.POST)
public @ResponseBody MrgResultBean getExcelReportExportList(@RequestBody MrgBean bean,HttpServletRequest request,
		HttpServletResponse response) throws CustomException {
	boolean success =false;
	MrgResultBean objMrgResultBean = new MrgResultBean();
	MrgBean MrgBean = new MrgBean();
	List<MrgBean> rsbean = new ArrayList<>();
 	try {
// 		MrgBean = exchangerateService.pdfExport(MrgBean,ConfigurationProps.exportFilesPath) ;

 		rsbean = exchangerateService.getMRG_VIEW_DETAILS(bean);
		success = exchangerateService.excellExport(rsbean,ConfigurationProps.exportFilesPath) ;
		if(success)
			objMrgResultBean.setSuccess(true);
		else
			objMrgResultBean.setSuccess(false);
	} catch (Exception e) {
		//System.out.println(e);

	}
	return objMrgResultBean;
}

@RequestMapping(value = "/ExportExcelnew", method = RequestMethod.POST)
public @ResponseBody MrgResultBean getExcelReportExportListnew(@RequestBody List<MrgBean> Listbean,HttpServletRequest request,
		HttpServletResponse response) throws CustomException {
	boolean success =false;
	MrgResultBean objMrgResultBean = new MrgResultBean();
	MrgBean MrgBean = new MrgBean();
	List<MrgBean> rsbean = new ArrayList<>();
 	try {
// 		MrgBean = exchangerateService.pdfExport(MrgBean,ConfigurationProps.exportFilesPath) ;

 		rsbean = exchangerateService.GETMRG_VIEW_DETAILS_NEW(Listbean);
		success = exchangerateService.excellExport(rsbean,ConfigurationProps.exportFilesPath) ;
		if(success)
			objMrgResultBean.setSuccess(true);
		else
			objMrgResultBean.setSuccess(false);
	} catch (Exception e) {
		//System.out.println(e);

	}
	return objMrgResultBean;
}


@RequestMapping(value = "/ExportPDFBulkNew", method = RequestMethod.POST)
public @ResponseBody MrgBean ExportPDFBulkNew(@RequestBody List<MrgBean> MrgBean , HttpServletRequest request, HttpServletResponse response) throws Exception {
	MrgBean MrgBeanNew =new MrgBean();
//	List<MrgBean> list = new ArrayList<>();
//	list=exchangerateService.getList(MrgBean);

//	String fileName = ConfigurationProps.exportFilesPath + "/MRG.pdf";
	MrgBean = exchangerateService.pdfExportBulkNEW(MrgBean,ConfigurationProps.exportFilesPath) ;
	MrgBeanNew.setSuccess(true);

	return MrgBeanNew;
}

@RequestMapping(value = "/searchList" ,method = RequestMethod.POST)
public @ResponseBody MrgResultBean searchList(@RequestBody MrgBean MrgBean) {
	MrgResultBean bean = new MrgResultBean();
	try {
		bean=exchangerateService.searchList(MrgBean);
	}catch(Exception e) {
		e.printStackTrace();
	}
	return bean;
}

@RequestMapping(value = "/updateValidity" ,method = RequestMethod.POST)
public @ResponseBody MrgResultBean updateValidity(@RequestBody List<MrgBean> MrgBean) {
	MrgResultBean bean = new MrgResultBean();
	try {
		bean=exchangerateService.updateValidity(MrgBean);
	}catch(Exception e) {
		e.printStackTrace();
	}
	return bean;
}

@RequestMapping(value = "/reviewflo")
public @ResponseBody MrgBean reviewflo(@RequestBody MrgBean bean) {
	MrgBean bean1 = new MrgBean();
	try {
		bean1 = exchangerateService.reviewflo(bean);
		
	} catch (Exception e) {
		e.printStackTrace();
	} 
	return bean1;
}

@RequestMapping(value = "/review" ,method = RequestMethod.POST)
public  MrgBean review(@RequestBody MrgBean bean) {
	MrgBean bean1 = new MrgBean();
	try {
		bean1 = exchangerateService.review(bean);
		
	} catch (Exception e) {
		e.printStackTrace();
	} 
	return bean1;
}


@RequestMapping(value = "/reviewlistMrg" ,method = RequestMethod.POST)
public @ResponseBody List<MrgBean> reviewlist(@RequestBody MrgBean bean) throws Exception {
	//System.out.println(" LIST...");

	List<MrgBean> list = new ArrayList<>();
	
	list=exchangerateService.reviewlist(bean);

	return list;
}


@RequestMapping("/unreviewlist")
public List<MrgBean> unreviewlist() throws Exception {
	//System.out.println(" LIST...");

	List<MrgBean> list = new ArrayList<>();
	
	list=exchangerateService.unreviewlist();

	return list;
}



}
