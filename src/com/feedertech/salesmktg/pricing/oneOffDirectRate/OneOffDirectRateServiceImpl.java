package com.feedertech.salesmktg.pricing.oneOffDirectRate;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;

@Service
public class OneOffDirectRateServiceImpl implements OneOffDirectRateService {

	@Autowired
	OneOffDirectRateDAO oneOffDAO;
	
	@Value("${report.export.files.absolutePath}")
	private String absPath;

	@Override
	public List getCustomerList(String customerName) {
		// TODO Auto-generated method stub
		return oneOffDAO.getCustomerList(customerName);
	}

	@Override
	public OneOffDirectRateBean add(OneOffDirectRateBean oneOff, String userId) throws Exception {
		// TODO Auto-generated method stub
		return oneOffDAO.add(oneOff,userId);
	}

	@Override
	public List<OneOffDirectRateBean> getList(int limit, int offset) {
		// TODO Auto-generated method stub
		return oneOffDAO.getCustomerList(limit, offset);
	}

	@Override
	public OneOffDirectRateBean getEdit(String odrId) {
		// TODO Auto-generated method stub
		return oneOffDAO.getEdit(odrId);
	}
	
	@Override
	public OneOffDirectRateBean getViewdraft(String odrId) {
		// TODO Auto-generated method stub
		return oneOffDAO.getViewdraft(odrId);
	}

	@Override
	public OneOffDirectRateBean update(OneOffDirectRateBean oneOff, String userId) throws Exception {
		// TODO Auto-generated method stub
		return oneOffDAO.update(oneOff,userId);
	}
	
	/*@Override
	public OneOffDirectRateBean updatedraft(OneOffDirectRateBean oneOff, String userId) throws Exception {
		// TODO Auto-generated method stub
		return oneOffDAO.updatedraft(oneOff,userId);
	}*/
	
	@Override
	public OneOffDirectRateBean updatedraft(OneOffDirectRateBean oneOff, HttpServletRequest request) {
		OneOffDirectRateBean result =new OneOffDirectRateBean();
		try{
			StringBuffer sb=new StringBuffer(); 
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();	
		Email email = new Email();
		String customername=oneOffDAO.getcustomername(oneOff.getCustomerName());
		String emailid=oneOffDAO.getemail(userId);
		String ccmail=oneOffDAO.getccmail(oneOff.getOdrId());
		

		
		String from = "appsupport@marsaocean.com";
		email.setFromEmailAddress(from);
 		email.setSubject(customername+" : "+" ONE OFF RATE REQUEST for "+ oneOff.getPol()+"-"+oneOff.getPod()+" with VOLUME"+"-"+ oneOff.getvTues() +" ON "+ oneOff.getVoyage()+" ETA "+ oneOff.getSailingDate());	
		String ccmailid = ccmail+",appsupport@marsaocean.com,support@paragondynamics.in";
 		String[] mailid=(emailid).split(","); 
 		String[] cc=(ccmailid).split(",");
		email.setCcEmailAddress(cc);
		email.setToEmailAddress(mailid);		
		//if(oneOff.getStatus()=="S"){
			email.setBodyHtml(oneOff.getMailcontent());
			result.setMailcontent(oneOff.getMailcontent());
			//}else{
			//	email.setBodyHtml(oneOff.getContent());
			//	result.setMailcontent(oneOff.getContent());	
			//}
			
		
 		try{
 		
 			result.setSubject(oneOff.getSubject());
 			oneOffDAO.updatedraft(oneOff);
		}catch(Exception e){
			e.printStackTrace();
			return result;
		}
		MailUtility.sendMail(email, "");	
		result.setSuccess(true);
		if(!checkData(sb.toString()).isEmpty()){
			result.setMessage(" Email Id not updated ."+sb.toString());
			result.setSuccess(false);	
		}
		
		}catch(Exception e){
			e.printStackTrace();
		}
		return result;
	}
	
	@Override
	public OneOffDirectRateBean updateapprovedraft(OneOffDirectRateBean oneOff, HttpServletRequest request) {
		OneOffDirectRateBean result =new OneOffDirectRateBean();
		String ccmailid ="";
		try{
			StringBuffer sb=new StringBuffer(); 
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();	
		Email email = new Email();
		String customername=oneOffDAO.getcustomername(oneOff.getCustomerName());
		String emailid=oneOffDAO.getemail(userId);
		String ccmail=oneOffDAO.getccmodifymail(oneOff.getOdrId());


		String from = "appsupport@marsaocean.com";
		email.setFromEmailAddress(from);
 		email.setSubject("ONE OFF"+"-"+customername+"-"+oneOff.getVoyage()+"-"+"APPROVED");	
 		if(ccmail != null && ccmail !="") {
 			 ccmailid = ccmail+",appsupport@marsaocean.com,support@paragondynamics.in";
 		}else {
 			 ccmailid = "appsupport@marsaocean.com,support@paragondynamics.in";
 		}
 		
        String[] mailid=(emailid).split(",");
        String[] cc=(ccmailid).split(",");
		email.setCcEmailAddress(cc);
		email.setToEmailAddress(mailid);	
		//if(oneOff.getStatus()=="S"){
		email.setBodyText(oneOff.getMailcontent());
		result.setMailcontent(oneOff.getMailcontent());
		//}else{
		//	email.setBodyHtml(oneOff.getContent());
		//	result.setMailcontent(oneOff.getContent());	
		//}
		String filepath = absPath+"ONEOFFDIRECTRATE/" +oneOff.getOdrId();
		List <String> files = new ArrayList<>();
		File folder = new File(filepath);
			  if(folder.listFiles()!=null){ 
			  for (File fileEntry : folder.listFiles()) {
			        if (fileEntry.isDirectory()) {
			           
			        } else {
			        	files.add(filepath+"/"+fileEntry.getName());
				        System.out.println("File Path : "+filepath+"/"+fileEntry.getName());
			        }
			    }
		}
		
		
 		try{
 		
 			result.setSubject(oneOff.getSubject());
 			oneOffDAO.updateapprove(oneOff);
		}catch(Exception e){
			e.printStackTrace();
			return result;
		}
		//MailUtility.sendMail(email, "");	
		MailUtility.sendMailMultipleAttachments(email, files);
		result.setSuccess(true);
		if(!checkData(sb.toString()).isEmpty()){
			result.setMessage(" Email Id not updated ."+sb.toString());
			result.setSuccess(false);	
		}
		
		}catch(Exception e){
			e.printStackTrace();
		}
		return result;
	}
	
	@Override
	public OneOffDirectRateBean rejectdraft(OneOffDirectRateBean oneOff, HttpServletRequest request) {
		OneOffDirectRateBean result =new OneOffDirectRateBean();
		try{
			StringBuffer sb=new StringBuffer(); 
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();	
		Email email = new Email();
		String customername=oneOffDAO.getcustomername(oneOff.getCustomerName());
		String emailid=oneOffDAO.getemail(userId);


		String from = "appsupport@marsaocean.com";
		email.setFromEmailAddress(from);
 		email.setSubject("ONE OFF"+"-"+customername+"-"+oneOff.getVoyage()+"-"+"REJECT");		
 		String[] mailid=(emailid).split(","); 
		String[] cc = {"support@paragondynamics.in"};
		email.setCcEmailAddress(cc);
		email.setToEmailAddress(mailid);		
		//if(oneOff.getStatus()=="S"){
			email.setBodyHtml(oneOff.getMailcontent());
			result.setMailcontent(oneOff.getMailcontent());
			//}else{
			//	email.setBodyHtml(oneOff.getContent());
			//	result.setMailcontent(oneOff.getContent());	
		//	}
			
		
 		try{
 		
 			result.setSubject(oneOff.getSubject());
 			oneOffDAO.updatereject(oneOff);
		}catch(Exception e){
			e.printStackTrace();
			return result;
		}
		MailUtility.sendMail(email, "");	
		result.setSuccess(true);
		if(!checkData(sb.toString()).isEmpty()){
			result.setMessage(" Email Id not updated ."+sb.toString());
			result.setSuccess(false);	
		}
		
		}catch(Exception e){
			e.printStackTrace();
		}
		return result;
	}
	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	@Override
	public boolean delete(String oneOff) {
		// TODO Auto-generated method stub
		return oneOffDAO.delete(oneOff);
	}

	@Override
	public List getPortByIso(String portIso) {
		// TODO Auto-generated method stub
		return oneOffDAO.getPortByIso(portIso);
	}

	@Override
	public OneOffDirectRateBean getSailingDate(String port, String voyage) {
		// TODO Auto-generated method stub
		return oneOffDAO.getSailingDate(port,voyage);
	}

	@Override
	public void insertFiles(String odrId, String filename, String path) {
		// TODO Auto-generated method stub
		oneOffDAO.insertFiles(odrId,filename,path);
	}

	@Override
	public List<OneOffDirectRateBean> getPortISoCodeList() {
		// TODO Auto-generated method stub
		return oneOffDAO.getPortISoCodeList();
	}

}
