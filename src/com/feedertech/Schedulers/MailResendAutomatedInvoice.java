package com.feedertech.Schedulers;

import java.io.BufferedWriter;
import java.io.File;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.InvoiceBean;
import com.feedertech.finance.invoice.InvoiceDAO;
import com.feedertech.finance.invoice.InvoiceResultBean;
import com.feedertech.finance.invoice.InvoiceService;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceResultBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceService;
import com.feedertech.finance.invoice.generalInvoice.PrintGeneralInvoiceBean;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateQuery;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateResultBean;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateService;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewService;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("MailResendAutoCron")
public class MailResendAutomatedInvoice extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	InvoiceGenerateService invoiceGenerateService;

	@Autowired
	private InvoiceService invoiceService;

	@Autowired
	GeneralInvoiceService objGeneralInvoiceService;
	
	@Autowired
	private PHCInvoiceNewService objPHCInvoiceService;
	
	@Autowired
	InvoiceDAO invoicedao;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	@Value("${file.upload.hmm.edi.absolutepath}")
	private String ediFileUploadPath;

	@Value("${export.files.path.schedulers}")
	public String path;

	private static String scheduleId;
	@Value("${scheduler.SendUnsentAutoInvoices}")
	public void setScheduleId(String val) {
		MailResendAutomatedInvoice.scheduleId = val;
	}
	
	public void runScheduleJob() throws Exception {

		System.out.println("Mail Resend Automated Invoice Start-" + System.currentTimeMillis());
		List<InvoiceBean> invoice1 = new ArrayList<>();
		InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
		Connection conn = null;
 
		
		 String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
			String schedularSeqId = null;
		 String ip ;
		 try(final DatagramSocket socket = new DatagramSocket()){
			  socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
			  ip = socket.getLocalAddress().getHostAddress();
			}
		InvoiceGenerateResultBean invoiceGenerateResultBean = new InvoiceGenerateResultBean();
		conn = DriverManager.getConnection(db,user,password);

		try {
			
			ResultSet rsSeqmanual = null;

			PreparedStatement pslSeqmanual = conn.prepareStatement(SchedulerQueryUtil.Get_manualSequence);
			pslSeqmanual.setString(1, scheduleId);
			rsSeqmanual = pslSeqmanual.executeQuery();
			while (rsSeqmanual.next()) {
				schedularSeqId = rsSeqmanual.getString("scheduler_id");
				if (schedularSeqId.contains("SC")) {
					schedularSeqId = null;
				}
			}
			ResultSet rsSeq = null;
			if (schedularSeqId == null) {

				PreparedStatement pslSeq = conn.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
				rsSeq = pslSeq.executeQuery();
				while (rsSeq.next()) {
					schedularSeqId = rsSeq.getString("scheduler_id");
				}
			}

			PreparedStatement psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Resend unsent Automated Invoices Start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			//jdbcTemplate.update(SchedulerQueryUtil.log_update, "SCH030", "Resend unsent Automated Invoices Start", "",ip);

			invoice1 = jdbcTemplate.query(InvoiceGenerateQuery.GET_UNSENT_AUTO_INV_LIST, new BeanPropertyRowMapper<>(InvoiceBean.class));
			// List <String> genInvoiceList = new ArrayList<String>();
			System.out.println("Mail Resend Automated Invoice Fetched-"+invoice1.size()+" -size" + System.currentTimeMillis());
			String genInvoice = "";
			for (InvoiceBean obj : invoice1) {
				String invoice = obj.getInvoiceNo();
				// genInvoiceList.add(invoice);
				genInvoice = (genInvoice == "" || genInvoice.isEmpty()) ? invoice : genInvoice + "," + invoice;
				
				if( (!invoice.contains("MGI")) && (!invoice.contains("GSUGI")) && (!invoice.contains("SIGI")) && (!invoice.contains("PHC")) && (!invoice.contains("THC"))  ){
					///Freight invoices///
					String[] emailIds = null;
					String attach_file_format;
					String compLoc = "M001";
					String selectedDropDown = "BOTH";

					invoiceResultBean.setSuccess(false);
					invoiceResultBean.setInvoice(invoiceService.printInvoice(invoice, compLoc, selectedDropDown));
					invoiceResultBean.setSearchList(invoiceService.printInvoiceList(invoice, selectedDropDown));

					String paymentCenter = invoiceService.checkPayerForIndiaBankDetails(invoice);
					String payerNameId = invoiceService.getUserPayerId(invoiceResultBean.getInvoice().getPayerId(), "payer");
					String customerId = invoiceResultBean.getInvoice().getCustomerId();
					File fc = null;
					String path = ConfigurationProps.exportFilesPath;

					Email email = null;
					attach_file_format = invoiceService.getattachedformat(invoice);
					// fc = new File(path);

					BufferedWriter fileOut = null;

					String userMailId = invoiceService.getUserMailId(compLoc, "user");
					String fromEmail = userMailId;
					// String userMailId = "appsupport@marsaocean.com";
//					System.out.println("Payer Id = " + invoiceResultBean.getInvoice().getPayerId());

					String payerMailId = invoiceService.getUserMailId(invoiceResultBean.getInvoice().getPayerId(), "payer");
					// String payerMailId =
					// "md.abbasworld@gmail.com,ilsmuthu@gmail.com";//
					Calendar calendar = Calendar.getInstance();
					String day = String.valueOf(calendar.get(Calendar.DAY_OF_MONTH));
					String year = String.valueOf(calendar.get(Calendar.YEAR));
					String month = String.valueOf(calendar.get(Calendar.MONTH) + 1);
					if (Integer.parseInt(month) < 9) {
						month = "0" + month;
					}
					if (Integer.parseInt(day) < 9) {
						day = "0" + day;
					}

					String currentdate = year + "" + month + "" + day;

					if (!payerMailId.isEmpty()) { }

					 String refNo =invoiceResultBean.getInvoice().getReferenceNo();
					 
					if ("EDI".equals(attach_file_format)) {

						email.setSubject("AESIM-" + currentdate + " Voyage :" + invoiceResultBean.getInvoice().getVoyage()+ " Customer :" +invoiceResultBean.getInvoice().getCustomer());

						email.setBodyText("Invoice NO: " + invoice + "\nInvoice details :");
						if ("CEVE0001".equalsIgnoreCase(invoiceResultBean.getInvoice().getCustomerId())) {
							email.setBodyText(" Invoice NO: " + invoice + "\n Vessel :" + invoiceResultBean.getInvoice().getVessel() + "\n Voyage :"
									+ invoiceResultBean.getInvoice().getVoyage() + "\n Invoice Amount (USD) :" + invoiceResultBean.getInvoice().getStrTotalUSD());
						}
					} else {

						if(refNo !=null && !refNo.isEmpty()){
							 email.setSubject("Invoice NO: " + refNo + " Voyage :" + invoiceResultBean.getInvoice().getVoyage()+ " Customer :" +invoiceResultBean.getInvoice().getCustomer());
								email.setBodyText("Invoice details :"); 
						 }
						 else{
							 email.setSubject("Invoice NO: " + invoice + " Voyage :" + invoiceResultBean.getInvoice().getVoyage()+ " Customer :" +invoiceResultBean.getInvoice().getCustomer());
								email.setBodyText("Invoice details :"); 
						 }
						
						if ("CEVE0001".equalsIgnoreCase(invoiceResultBean.getInvoice().getCustomerId())) {
							email.setBodyText(" Invoice NO: " + invoice + "\n Vessel :" + invoiceResultBean.getInvoice().getVessel() + "\n Voyage :"
									+ invoiceResultBean.getInvoice().getVoyage() + "\n Invoice Amount (USD) :" + invoiceResultBean.getInvoice().getStrTotalUSD());
						}
						if ("CGOO0001".equalsIgnoreCase(invoiceResultBean.getInvoice().getCustomerId())) {
							email.setBodyText("Invoice details :\n\n Payee Name : " + invoiceResultBean.getInvoice().getAgent());
						}

						// email.setSubject("Invoice NO: " + invoice + " Voyage :" +
						// invoiceResultBean.getInvoice().getVoyage() +
						// " - Resending");
						// email.setBodyText("Hi,\n\nWe are resending the Invoice as particulars was missing in our earlier sent Invoice.\n\nRegards,\nFeedertech Support");
					}
//					System.out.println(customerId + "---" + payerNameId + "----" + attach_file_format);
					if (!"".equals(userMailId) && !"".equals(emailIds)) {

						if ("HTML".equals(attach_file_format)) {
							int seq = invoiceService.insertMailSentDetails(invoice, compLoc, attach_file_format + selectedDropDown, userMailId, payerMailId);
							invoiceService.GeneratedHTMLFormat(invoice, compLoc, selectedDropDown, email, seq);
							// invoiceService.GeneratedHTMLFormat(invoice, compLoc,
							// selectedDropDown, email, seq,request,response);

							invoiceResultBean.setSuccess(true);

						} else if ("EDI".equals(attach_file_format) && payerNameId.equals("WHL")) {
							int seq = invoiceService.insertMailSentDetails(invoice, compLoc, attach_file_format + selectedDropDown, userMailId, payerMailId);
							invoiceService.GeneratedEDIformat(invoice, path);
							path = path + "/" + invoice + ".edi";

							invoiceService.sendmail(email, seq, path);
							invoiceResultBean.setSuccess(true);

						} else if ("EDI".equals(attach_file_format) && customerId.equals("CHYU0001") && (payerNameId.equals("TRIDENT") || payerNameId.equals("HMM-DUBAI"))
								&& paymentCenter.equals("C0001")) {
							int seq = invoiceService.insertMailSentDetails(invoice, compLoc, attach_file_format + selectedDropDown, userMailId, payerMailId);
							invoiceResultBean.setInvoiceList(invoiceService.getCustomerInvoiceList("CHYU0001", invoice));
							String fullPath = invoiceService.generateInvoicDINEdiTextDocument(invoiceResultBean, path);
							path = path + "/" + fullPath;

							invoiceService.sendmail(email, seq, path);
							invoiceResultBean.setSuccess(true);

						} else if ("EDI".equals(attach_file_format) && customerId.equals("CHYU0001") && (payerNameId.equals("HMM") || payerNameId.equals("HMM-SIN"))) {
							if (!invoice.substring(0, 3).equals("SIN")) {
								int seq = invoiceService.insertMailSentDetails(invoice, compLoc, attach_file_format + selectedDropDown, userMailId, payerMailId);
								invoiceResultBean.setInvoiceList(invoiceService.getCustomerInvoiceList("CHYU0001", invoice));
								String fullPath = invoiceService.generateInvoicEdiTextDocument(invoiceResultBean, path);
								path = path + "/" + fullPath;

								invoiceService.sendmail(email, seq, path);
							}
							invoiceResultBean.setSuccess(true);
						} else if ("EDI".equals(attach_file_format) && payerNameId.equals("LOTTE-SIN")) {
							int seq = invoiceService.insertMailSentDetails(invoice, compLoc, attach_file_format + selectedDropDown, userMailId,
									payerMailId);
							invoiceResultBean.setInvoiceList(invoiceService.getCustomerInvoiceList("CHYU0001", invoice));
							String fullPath = invoiceService.generateInvoicEdiTextDocumentDyn(invoiceResultBean, path,payerNameId);
							path = path + "/" +fullPath;
							invoiceService.sendmail(email, seq, path);
							invoiceResultBean.setSuccess(true);

						} else if ("EDI".equals(attach_file_format) && !payerNameId.equals("WHL")) {
							int seq = invoiceService.insertMailSentDetails(invoice, compLoc, attach_file_format + selectedDropDown, userMailId, payerMailId);
							path = invoiceService.GeneratedinvoiceEDIformat(invoice);

							invoiceService.sendmail(email, seq, path);
							invoiceResultBean.setSuccess(true);

						} else if ("PDF".equals(attach_file_format)) {
							if (!(customerId.equals("CMAE0001") && invoiceResultBean.getSearchList().get(0).getPolcheck().matches("EGPSE|EGPSD") && invoiceResultBean.getSearchList().get(0).getPodcheck().matches("EGPSE|EGPSD"))) {
							int seq = invoiceService.insertMailSentDetails(invoice, compLoc, attach_file_format + selectedDropDown, userMailId, payerMailId);
							invoiceService.sendMailPDF(invoice, compLoc, selectedDropDown, email, seq);
							invoiceResultBean.setSuccess(true);
							}
							if (customerId.equals("CHYU0001") && !invoice.substring(0, 3).equals("SIN")) {/*
								
							*/
							}
							
						}

					}

					// return invoiceResultBean;
					invoiceGenerateResultBean.setSuccess(true);
				
				} else if( invoice.contains("PHC") || invoice.contains("THC") ) {
					////PHC and THC///
					try {
						objPHCInvoiceService.sendMailForPHCInvoice(invoice, "C0001", "support@paragondynamics.in", "M001", "both");	
					}catch(Exception e) {
						e.printStackTrace();
					}
					
				}else{
					///General invoices///
				Email email = new Email();  
				GeneralInvoiceResultBean objGeneralInvoiceResultBean = new GeneralInvoiceResultBean();  
				PrintGeneralInvoiceBean objGeneralInvoiceBean = new PrintGeneralInvoiceBean();  
				objGeneralInvoiceBean = objGeneralInvoiceService.getGeneralInvoiceForView(invoice);  
				objGeneralInvoiceResultBean.setPrintGLInvoice(objGeneralInvoiceBean);  
				// get user mail  
				BunkerRateEmployeeBean objEmployeeBean = objGeneralInvoiceService.getUserMail("M001");  
				// get payer email  
				String userMailId = objEmployeeBean.getEmployeeEmailId();   
				String sPayerMailId = objGeneralInvoiceService.getPayerMail(objGeneralInvoiceBean.getMloCode());     
				String path = ConfigurationProps.exportFilesPath;  
				
				String[] toEmailIds =  null;  
				email.setSubject("Invoice NO:" + invoice);  
				if (!sPayerMailId.isEmpty()) {
					if(objGeneralInvoiceBean.getCustomerCode().equals("C00843") && objGeneralInvoiceBean.getDfRelated().equals("Y") ){
						sPayerMailId = userMailId+",appsupport@marsaocean.com";
					}else{
						sPayerMailId = sPayerMailId + "," + userMailId+"";
					}
					
					sPayerMailId = sPayerMailId + "," + userMailId+","+"appsupport@marsaocean.com";
					String id = new String(userMailId);
					int index = id.indexOf('@');
					String ext = id.substring(index + 1);
 
			 
 					userMailId = "appsupport@marsaocean.com";
			 
					
					
					toEmailIds = sPayerMailId.split(",");
 					email.setFromEmailAddress(userMailId);
					email.setToEmailAddress(toEmailIds);
				}
				
				
				StringBuffer sb1 = new StringBuffer();


				sb1.append("Dear " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getMloName()) + "\n\n");
				sb1.append("Please find the attachment for Invoice details:\n\n");
				if(objGeneralInvoiceBean.getCustomerName().startsWith("EVERGREEN")){
					 sb1.append("Vessel :" +objGeneralInvoiceBean.getVesselName()+ "\n");
					 sb1.append("Voyage :" +objGeneralInvoiceBean.getVoyage()+ "\n");
					 sb1.append("Amount :" +objGeneralInvoiceBean.getTotalBCamount()+ "\n\n");
				 }

				sb1.append("Best Regards" + "\n\n");

				sb1.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName()) + "\n\n"
						+ CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "\n\n");
				sb1.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName()) + "\n\n");
				sb1.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress()) + "\n\n");
				sb1.append("T: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone()) + "\n\nF: "
						+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax()) + "\n\nEmail: "
						+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyEmailId()));

				email.setBodyText(sb1.toString());

				List <String> files = new ArrayList<>();

				  String sFilePath = objGeneralInvoiceService.generatePDF(objGeneralInvoiceBean,path);
				  
				  if(sFilePath!=null ){
				   files.add(sFilePath);
				  }
				  
				  try{
			    	String filepathdoc = ConfigurationProps.quotationFilesPath+"/"+invoice;
					  File folder = new File(filepathdoc);
					 
					  File[] listfiles= folder.listFiles();
					  String filePath="";
					  int i=0;
					  if(folder.listFiles()!=null){ 
						
					  for (File fileEntry : folder.listFiles()) {
				        	
					        if (fileEntry.isDirectory()) {
					           
					        } else {
				        		filePath = listfiles[i].toString();
		                        files.add(filePath);
					       
					        }
					     
					        i++;
					    }
					  }   
				  }catch(Exception e){
					  e.printStackTrace();
				  }
				  int mailseq = 0;
				try {
					int seq = invoiceService.insertMailSentDetails(invoice, "M001", path, userMailId,	sPayerMailId);
					mailseq = seq;
					MailUtility.sendMailMultipleAttachments(email, files);
					
					if (seq != 0) {
						invoicedao.updateMailSentDetails(seq);
					}
				} catch (Exception e) {
					e.printStackTrace();
					invoicedao.updateMailSentErrorDetails(mailseq, "Mail not sent");
				}
				
			}
			
			}

			try {
				jdbcTemplate.update(InvoiceGenerateQuery.INSERT_INV_AUTOMATION_MAIL, genInvoice);
			} catch (Exception e) {
				e.printStackTrace();
			}

			psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "Resend unsent Automated Invoices End");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close();

			String msg ="Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
			//jdbcTemplate.update(SchedulerQueryUtil.log_update, "SCH030", "Resend unsent Automated Invoices End", "",ip);
			jdbcTemplate.update(SchedulerQueryUtil.manual_update_test,scheduleId);

		} catch (Exception e) {
			System.out.println("Mail Resend Automated Invoice End-" + System.currentTimeMillis());
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
			e.printStackTrace();
			throw e;
		}finally {
			if (conn!= null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}
		System.out.println("Mail Resend Automated Invoice End-" + System.currentTimeMillis());
	}

}