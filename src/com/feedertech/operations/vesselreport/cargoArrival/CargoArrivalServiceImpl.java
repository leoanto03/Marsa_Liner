package com.feedertech.operations.vesselreport.cargoArrival;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.util.IOUtils;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFClientAnchor;
import org.apache.poi.xssf.usermodel.XSSFDrawing;
import org.apache.poi.xssf.usermodel.XSSFPicture;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.finance.invoice.SlotMessageDtlBean;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.finalloadingsummary.LoadingSummaryContainerBean;
import com.feedertech.unsubscribe.UnsubscribeService;

@Transactional
@Service
public class CargoArrivalServiceImpl implements CargoArrivalService {

	/** Send mode chosen in the footer of the Cargo Arrival Notice screen. */
	private static final String SEND_MODE_POL = "POL";

	/** Heading row of the container break up, shared by the per booking and the per POL layouts. */
	private static final String[] CONTAINER_HEADINGS = { "Customer", " ", "M20", "M40", "M45", "D20", "D40", "D45", "R20", "R40", "OOG20",
			"OOG40", "RI20", "RI40", "IM51-20", "IM51-40", "FLEXI-20", "FLEXI-40", "SLOT LOSS", "20's", "40's", "Total Teus", "Remarks" };

	/** Heading row of the slot / container detail list. */
	private static final String[] SLOT_DETAIL_HEADINGS = { "S.NO", "TYPE", "Container_No", "Slot_Size", "Weight", "IMCO", "REFER",
			"Remarks", "POD Agent" };

	@Autowired
	CargoArrivalDao cargoArrivalDao;
	
	@Autowired
	UnsubscribeService unsubscribeService;

	@Override
	public CargoArrivalResultBean getVesselList() {
		CargoArrivalResultBean resultBean = cargoArrivalDao.getVesselList();
		return resultBean;
	}

	@Override
	public CargoArrivalResultBean getVoyageList(String vesselCode) {
		CargoArrivalResultBean resultBean = cargoArrivalDao.getVoyageList(vesselCode);
		return resultBean;
	}

	@Override
	public CargoArrivalResultBean getPortList(String voyageId) {
		CargoArrivalResultBean resultBean = cargoArrivalDao.getPortList(voyageId);
		return resultBean;
	}
	@Override
	public CargoArrivalResultBean viewArrivalNotice(CargoArrivalReportBean cargoArrivalReportBean) {
		return cargoArrivalDao.viewArrivalNotice(cargoArrivalReportBean);
	}

	@Override
	public List<CargoAriivalReportBeanDtl> getviewcargoArrival(CargoArrivalReportBean cargoArrivalReportBean) {
		return cargoArrivalDao.getviewcargoArrival(cargoArrivalReportBean);
	}
	
	@Override
	public List<CargoAriivalReportBeanDtl> getviewcargoArrivalDetLoading(CargoArrivalReportBean cargoArrivalReportBean) {
		return cargoArrivalDao.getviewcargoArrivalDetLoading(cargoArrivalReportBean);
	}

	public String stack2string(Exception e) throws Exception {
		try {
			StringWriter sw = new StringWriter();
			PrintWriter pw = new PrintWriter(sw);
			e.printStackTrace(pw);
			return "------\r\n" + sw.toString() + "------\r\n";
		} catch (Exception e2) {
			return "Error";
		}
	}

	public String checkNullString(String value) {
		try {
			if (value == null || value.isEmpty() || "null".equalsIgnoreCase(value)) {
				value = "";
			} else {
				value = value;
			}
		} catch (Exception e) {
			e.printStackTrace();

		}

		return value;
	}

	@Override
	public boolean bulkMail(CargoArrivalReportBean cargoArrivalReportBean, String imgPath, String path) {
		boolean error = false;
		if (SEND_MODE_POL.equalsIgnoreCase(checkNullString(cargoArrivalReportBean.getSendMode()))) {
			return bulkMailByPol(cargoArrivalReportBean, imgPath, path, false);
		}
		try {
			List<CargoAriivalReportBeanDtl> alAriivalReportBeanDtls = cargoArrivalReportBean.getlCargoArrivalReportDetailBean();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String locationid = userDetails.getCompanyCode();
			String userName = userDetails.getUsername();
			String from = userDetails.getEmail();
			
			boolean check = false;
			String fileName = "";
			String expString = "";
			String emailids = "";
			String mlomail = "";
			String mloEmail = "";
			StringBuffer str = new StringBuffer();

			Iterator ite = alAriivalReportBeanDtls.iterator();
			while (ite.hasNext()) {
				Email email = new Email();
				CargoAriivalReportBeanDtl userArrivalNotice = (CargoAriivalReportBeanDtl) ite.next();
				if (userArrivalNotice.isCheck()) {
					check = userArrivalNotice.isCheck1();
					mloEmail = "";
					mlomail ="";
					mloEmail = userArrivalNotice.getMloemail();

					fileName = userArrivalNotice.getBook_dtl_id();

					createExcel(cargoArrivalReportBean, userArrivalNotice, check, fileName, imgPath, path);

					emailids = mloEmail;
					mlomail = mloEmail;

					if (from == null || from == "") {

						from = "support@paragondynamics.in";
					}

					if (emailids == null || emailids == "") {

						emailids = "support@paragondynamics.in";
					}

					if (emailids != null && from != null) {

						String Fpod = userArrivalNotice.getFpod();
						
						// Replace ";" with "," in the emailids string
						emailids = emailids.replace(";", ",");

						if (Fpod == null || Fpod == "") {
							emailids = emailids + "," + from;

						} else {
							if (locationid.equals("C0003")) {
								emailids = emailids + "," + from;
							} else {
								emailids = emailids + "," + from;
							}
						}

						String[] to = emailids.split(",");

						if( userId!=null && userId.matches("E666|E597") ){
							email.setFromEmailAddress("support@paragondynamics.in");
						}else{
							email.setFromEmailAddress(from);	
						}
						
						email.setToEmailAddress(to);
						
//						String toCCMailIds = "support@paragondynamics.in";
//						String[] ccEmailAddress =  toCCMailIds.split(",");
//						email.setCcEmailAddress(ccEmailAddress);
						String[] bccMail = { "support@paragondynamics.in" };
						email.setBccEmailAddress(bccMail);
						StringBuffer sb = new StringBuffer() ;
						sb.append("Cargo Arrival Notice for Voyage : " + checkNullString(cargoArrivalReportBean.getVoyageWithDir()));
						if(!checkNullString(cargoArrivalReportBean.getPort()).isEmpty()) {
							sb.append( " Port : " + checkNullString(cargoArrivalReportBean.getPort()) );
						}
						sb.append(" Rotation No : "	+ checkNullString(cargoArrivalReportBean.getRotationNo())); 
						if(!checkNullString(cargoArrivalReportBean.getEtaPort()).isEmpty()) {
							sb.append( " Pol : " + checkNullString(cargoArrivalReportBean.getEtaPort()) );
						}
//						if(!checkNullString(cargoArrivalReportBean.getPort()).isEmpty()) {
//							sb.append( " Port : " + checkNullString(cargoArrivalReportBean.getPort()) );
//						}
						email.setSubject(sb.toString());
						String nextVoyage = checkNullString(cargoArrivalReportBean.getNextVoyage());

						if (locationid.equals("C0003")) {
							sb = new StringBuffer() ;
							sb.append("Dear All," + "\n\n" + "Please find the attached file for 20’ / 40’ BREAK UP arriving from sub vsl to "
									+ checkNullString(cargoArrivalReportBean.getPort())+ ". \n\n" + "Cargo Arrival Notice  "+ "\n VesselName : "+ checkNullString(cargoArrivalReportBean.getVessel()) 
									+ "\n Voyage:"	+ checkNullString(cargoArrivalReportBean.getVoyageWithDir()) );
							if(!checkNullString(cargoArrivalReportBean.getPort()).isEmpty()) {
								sb.append("\n PORT(POD):"+ checkNullString(cargoArrivalReportBean.getPort()) );
							}
							if(!checkNullString(cargoArrivalReportBean.getEta()).isEmpty()) {
								sb.append("\n ETA:" + checkNullString(cargoArrivalReportBean.getEta()));
							}
							if(!checkNullString(cargoArrivalReportBean.getEtaPort()).isEmpty()) {
								sb.append("\n ETA Port:" + checkNullString(cargoArrivalReportBean.getEtaPort()) );
							}
							if(!checkNullString(cargoArrivalReportBean.getRotationNo()).isEmpty()) {
								sb.append( "\n ROTATION NO:"+ checkNullString(cargoArrivalReportBean.getRotationNo()) );
							}
							if(!checkNullString(nextVoyage).isEmpty()) {
								sb.append("\n NEXT VOYAGE:" + nextVoyage);
							}
							sb.append("\n\n " + checkNullString(userName)

							+ "\n\n\n\n\n============================================================== . \n\n"
							+ "Please find the attached file \n\n" + "Above volumes are basis Final CBF received from our agents &"
							+ " may vary from the Final loading,\n\nPlease coordinate with your Agents for exact volume,"
							+ " break-up, final loading, etc.prior sending the discharge lists to Port.\n\n Pls check if MRN no. generated for sub vsl/voy,  if not request in writing for NOC generation."
							+ "If any late fee due to MRN not generated, Marsa Liner Shipping LLC will not accept any charges related to NOC.\n\nArrival notices are sent "
							+ "as part of our exclusive customer service.We wish to highlight that it is not obligatory to "
							+ "send the arrival notices as we are already providing you with vessel positions, "
							+ "arrival,berthing etc on a daily basis and detailed down line schedules which "
							+ "covers all the required information.Please note carrier will not be responsible "
							+ "for not sending a separate arrival notification for any vessel as the same info covers "
							+ "in our daily schedule update and hence we will not be responsible for any cost related "
							+ "to this matter.\n\n Should you require any further clarification / "
							+ "assistance,please do not hesitate to contact us.\n\n "
							+ "===================================================== .\n\n");
							email.setBodyText(sb.toString());
						} else {
							sb = new StringBuffer() ;
							
							sb.append("Dear All," + "\n\n" + "Please find the attached file for 20’ / 40’ BREAK UP arriving from sub vsl to "
									+ checkNullString(cargoArrivalReportBean.getPort()) 
									+ ". \n\n" + "Cargo Arrival Notice  \n VesselName :"
									+ checkNullString(cargoArrivalReportBean.getVessel()) 
									+ "\n Voyage:" + checkNullString(cargoArrivalReportBean.getVoyageWithDir()));
							if(!checkNullString(cargoArrivalReportBean.getPort()).isEmpty()) {
								sb.append("\n PORT(POD):" + checkNullString(cargoArrivalReportBean.getPort()) );
							}
							if(!checkNullString(cargoArrivalReportBean.getEta()).isEmpty()) {
								sb.append("\n ETA:" + checkNullString(cargoArrivalReportBean.getEta()));
							}
							if(!checkNullString(cargoArrivalReportBean.getEtaPort()).isEmpty()) {
								sb.append("\n ETA Port:" + checkNullString(cargoArrivalReportBean.getEtaPort()) );
							}
							if(!checkNullString(cargoArrivalReportBean.getRotationNo()).isEmpty()) {
								sb.append("\n ROTATION NO:" + checkNullString(cargoArrivalReportBean.getRotationNo()));
							}
							if(!checkNullString(nextVoyage).isEmpty()) {
								sb.append("\n NEXT VOYAGE:" + checkNullString(nextVoyage));
							}
							sb.append( "\n\n\n\n\n============================================================== . \n\n"
									+ "Please find the attached file \n\n" + "Above volumes are basis Final CBF received from our agents &"
									+ " may vary from the Final loading,\n\nPlease coordinate with your Agents for exact volume,"
									+ " break-up, final loading, etc.prior sending the discharge lists to Port.\n\n Pls check if MRN no. generated for sub vsl/voy,  if not request in writing for NOC generation."
									+ "If any late fee due to MRN not generated, Marsa Liner Shipping LLC will not accept any charges related to NOC.\n\n Arrival notices are sent "
									+ "as part of our exclusive customer service.We wish to highlight that it is not obligatory to "
									+ "send the arrival notices as we are already providing you with vessel positions, "
									+ "arrival,berthing etc on a daily basis and detailed down line schedules which "
									+ "covers all the required information.Please note carrier will not be responsible "
									+ "for not sending a separate arrival notification for any vessel as the same info covers "
									+ "in our daily schedule update and hence we will not be responsible for any cost related "
									+ "to this matter.\n\n Should you require any further clarification / "
									+ "assistance,please do not hesitate to contact us.\n\n "
									+ "===================================================== .\n\n");
							
							email.setBodyText(sb.toString());
						}
						try {
							error = true;
							String fullpath = path + File.separator + fileName + ".xlsx";
							MailUtility.sendMail(email, fullpath);
						} catch (Exception e) {
							error = false;
							e.printStackTrace();

							expString = stack2string(e);
							int temp = expString.indexOf("MessagingException");
							if (temp > 0) {
								String temp1 = expString.substring(temp, 400);

								expString = temp1;
							} else {

							}
						} finally {
							System.out.println("cargo arrival");
						}
						//
						if (error == false) {
							email.setFromEmailAddress(from);
							String[] to2 = from.split(",");
							email.setToEmailAddress(to2);
							String[] ccExpMail = { "support@paragondynamics.in" };
							email.setCcEmailAddress(ccExpMail);
							email.setSubject("Cargo Arrival Notice: # Mail Not sent for Mlo " + mlomail);

							str.append("Found Invalid Mail Id for Mlo(" + mlomail
									+ "), Pls check and update the Invalid email ids for this mlo then try sending emails. \n");
							email.setBodyText(str.toString());
							String fullpath = path + File.separator + fileName + ".xlsx";
							MailUtility.sendMail(email, fullpath);
							error = false;
						}
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			System.out.println("cargo arrival");
		}
		return error;
	}
	
	
	@Override
	public boolean UnsubscribebulkMail(CargoArrivalReportBean cargoArrivalReportBean, String imgPath, String path) {
		boolean error = false;
		if (SEND_MODE_POL.equalsIgnoreCase(checkNullString(cargoArrivalReportBean.getSendMode()))) {
			return bulkMailByPol(cargoArrivalReportBean, imgPath, path, true);
		}
		try {
			List<CargoAriivalReportBeanDtl> alAriivalReportBeanDtls = cargoArrivalReportBean.getlCargoArrivalReportDetailBean();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String locationid = userDetails.getCompanyCode();
			String userName = userDetails.getUsername();
			String from = userDetails.getEmail();
			
			boolean check = false;
			String fileName = "";
			String expString = "";
			String emailids = "";
			String mlomail = "";
			String mloEmail = "";
			StringBuffer str = new StringBuffer();

			Iterator ite = alAriivalReportBeanDtls.iterator();
			while (ite.hasNext()) {
				Email email = new Email();
				CargoAriivalReportBeanDtl userArrivalNotice = (CargoAriivalReportBeanDtl) ite.next();
				if (userArrivalNotice.isCheck()) {
					check = userArrivalNotice.isCheck1();
					mloEmail = "";
					mlomail ="";
					mloEmail = userArrivalNotice.getMloemail();

					fileName = userArrivalNotice.getBook_dtl_id();

					createExcel(cargoArrivalReportBean, userArrivalNotice, check, fileName, imgPath, path);

					emailids = mloEmail;
					mlomail = mloEmail;

					if (from == null || from == "") {

						from = "support@paragondynamics.in";
					}

					if (emailids == null || emailids == "") {

						emailids = "support@paragondynamics.in";
					}

					if (emailids != null && from != null) {

						String Fpod = userArrivalNotice.getFpod();
						
						// Replace ";" with "," in the emailids string
						emailids = emailids.replace(";", ",");

						if (Fpod == null || Fpod == "") {
							emailids = emailids + "," + from;

						} else {
							if (locationid.equals("C0003")) {
								emailids = emailids + "," + from;
							} else {
								emailids = emailids + "," + from;
							}
						}

						String[] to = emailids.split(",");

						if( userId!=null && userId.matches("E666|E597") ){
							email.setFromEmailAddress("support@paragondynamics.in");
						}else{
							email.setFromEmailAddress(from);	
						}
						
//						email.setToEmailAddress(to);
						
//						String toCCMailIds = "support@paragondynamics.in";
//						String[] ccEmailAddress =  toCCMailIds.split(",");
//						email.setCcEmailAddress(ccEmailAddress);
						String[] bccMail = { "support@paragondynamics.in" };
						email.setBccEmailAddress(bccMail);
						StringBuffer sb = new StringBuffer() ;
						sb.append("Cargo Arrival Notice for Voyage : " + checkNullString(cargoArrivalReportBean.getVoyageWithDir()));
						if(!checkNullString(cargoArrivalReportBean.getPort()).isEmpty()) {
							sb.append( " Port : " + checkNullString(cargoArrivalReportBean.getPort()) );
						}
						sb.append(" Rotation No : "	+ checkNullString(cargoArrivalReportBean.getRotationNo())); 
						if(!checkNullString(cargoArrivalReportBean.getEtaPort()).isEmpty()) {
							sb.append( " Pol : " + checkNullString(cargoArrivalReportBean.getEtaPort()) );
						}
//						if(!checkNullString(cargoArrivalReportBean.getPort()).isEmpty()) {
//							sb.append( " Port : " + checkNullString(cargoArrivalReportBean.getPort()) );
//						}
						email.setSubject(sb.toString());
						
						String baseSubject = "Cargo Arrival Notice"; 
	                    
	                    String[] validToEmails = unsubscribeService.filterValidEmails(to, sb.toString());
	                    
	                    // If no valid emails are left after filtering, skip sending entirely!
	                    if (validToEmails == null || validToEmails.length == 0) {
	                        System.out.println("All recipients have unsubscribed. Skipping email for: " + mlomail);
	                        continue; 
	                    }
	                    
	                    // Set only the VALID emails to the email object
	                    email.setToEmailAddress(validToEmails);
						
						String nextVoyage = checkNullString(cargoArrivalReportBean.getNextVoyage());

						if (locationid.equals("C0003")) {
							sb = new StringBuffer() ;
							sb.append("Dear All," + "\n\n" + "Please find the attached file for 20’ / 40’ BREAK UP arriving from sub vsl to "
									+ checkNullString(cargoArrivalReportBean.getPort())+ ". \n\n" + "Cargo Arrival Notice  "+ "\n VesselName : "+ checkNullString(cargoArrivalReportBean.getVessel()) 
									+ "\n Voyage:"	+ checkNullString(cargoArrivalReportBean.getVoyageWithDir()) );
							if(!checkNullString(cargoArrivalReportBean.getPort()).isEmpty()) {
								sb.append("\n PORT(POD):"+ checkNullString(cargoArrivalReportBean.getPort()) );
							}
							if(!checkNullString(cargoArrivalReportBean.getEta()).isEmpty()) {
								sb.append("\n ETA:" + checkNullString(cargoArrivalReportBean.getEta()));
							}
							if(!checkNullString(cargoArrivalReportBean.getEtaPort()).isEmpty()) {
								sb.append("\n ETA Port:" + checkNullString(cargoArrivalReportBean.getEtaPort()) );
							}
							if(!checkNullString(cargoArrivalReportBean.getRotationNo()).isEmpty()) {
								sb.append( "\n ROTATION NO:"+ checkNullString(cargoArrivalReportBean.getRotationNo()) );
							}
							if(!checkNullString(nextVoyage).isEmpty()) {
								sb.append("\n NEXT VOYAGE:" + nextVoyage);
							}
							sb.append("\n\n " + checkNullString(userName)

							+ "\n\n\n\n\n============================================================== . \n\n"
							+ "Please find the attached file \n\n" + "Above volumes are basis Final CBF received from our agents &"
							+ " may vary from the Final loading,\n\nPlease coordinate with your Agents for exact volume,"
							+ " break-up, final loading, etc.prior sending the discharge lists to Port.\n\n Pls check if MRN no. generated for sub vsl/voy,  if not request in writing for NOC generation."
							+ "If any late fee due to MRN not generated, Marsa Liner Shipping LLC will not accept any charges related to NOC.\n\nArrival notices are sent "
							+ "as part of our exclusive customer service.We wish to highlight that it is not obligatory to "
							+ "send the arrival notices as we are already providing you with vessel positions, "
							+ "arrival,berthing etc on a daily basis and detailed down line schedules which "
							+ "covers all the required information.Please note carrier will not be responsible "
							+ "for not sending a separate arrival notification for any vessel as the same info covers "
							+ "in our daily schedule update and hence we will not be responsible for any cost related "
							+ "to this matter.\n\n Should you require any further clarification / "
							+ "assistance,please do not hesitate to contact us.\n\n "
							+ "===================================================== .\n\n");
							email.setBodyText(sb.toString());
						} else {
							sb = new StringBuffer() ;
							
							sb.append("Dear All," + "\n\n" + "Please find the attached file for 20’ / 40’ BREAK UP arriving from sub vsl to "
									+ checkNullString(cargoArrivalReportBean.getPort()) 
									+ ". \n\n" + "Cargo Arrival Notice  \n VesselName :"
									+ checkNullString(cargoArrivalReportBean.getVessel()) 
									+ "\n Voyage:" + checkNullString(cargoArrivalReportBean.getVoyageWithDir()));
							if(!checkNullString(cargoArrivalReportBean.getPort()).isEmpty()) {
								sb.append("\n PORT(POD):" + checkNullString(cargoArrivalReportBean.getPort()) );
							}
							if(!checkNullString(cargoArrivalReportBean.getEta()).isEmpty()) {
								sb.append("\n ETA:" + checkNullString(cargoArrivalReportBean.getEta()));
							}
							if(!checkNullString(cargoArrivalReportBean.getEtaPort()).isEmpty()) {
								sb.append("\n ETA Port:" + checkNullString(cargoArrivalReportBean.getEtaPort()) );
							}
							if(!checkNullString(cargoArrivalReportBean.getRotationNo()).isEmpty()) {
								sb.append("\n ROTATION NO:" + checkNullString(cargoArrivalReportBean.getRotationNo()));
							}
							if(!checkNullString(nextVoyage).isEmpty()) {
								sb.append("\n NEXT VOYAGE:" + checkNullString(nextVoyage));
							}
							sb.append( "\n\n\n\n\n============================================================== . \n\n"
									+ "Please find the attached file \n\n" + "Above volumes are basis Final CBF received from our agents &"
									+ " may vary from the Final loading,\n\nPlease coordinate with your Agents for exact volume,"
									+ " break-up, final loading, etc.prior sending the discharge lists to Port.\n\n Pls check if MRN no. generated for sub vsl/voy,  if not request in writing for NOC generation."
									+ "If any late fee due to MRN not generated, Marsa Liner Shipping LLC will not accept any charges related to NOC.\n\n Arrival notices are sent "
									+ "as part of our exclusive customer service.We wish to highlight that it is not obligatory to "
									+ "send the arrival notices as we are already providing you with vessel positions, "
									+ "arrival,berthing etc on a daily basis and detailed down line schedules which "
									+ "covers all the required information.Please note carrier will not be responsible "
									+ "for not sending a separate arrival notification for any vessel as the same info covers "
									+ "in our daily schedule update and hence we will not be responsible for any cost related "
									+ "to this matter.\n\n Should you require any further clarification / "
									+ "assistance,please do not hesitate to contact us.\n\n "
									+ "===================================================== .\n\n");
							
							email.setBodyText(sb.toString());
						}
						try {
							error = true;
							String fullpath = path + File.separator + fileName + ".xlsx";
							MailUtility.sendMailWithUnsubscribe(email, fullpath);
						} catch (Exception e) {
							error = false;
							e.printStackTrace();

							expString = stack2string(e);
							int temp = expString.indexOf("MessagingException");
							if (temp > 0) {
								String temp1 = expString.substring(temp, 400);

								expString = temp1;
							} else {

							}
						} finally {
							System.out.println("cargo arrival");
						}
						//
						if (error == false) {
							email.setFromEmailAddress(from);
							String[] to2 = from.split(",");
							email.setToEmailAddress(to2);
							String[] ccExpMail = { "support@paragondynamics.in" };
							email.setCcEmailAddress(ccExpMail);
							email.setSubject("Cargo Arrival Notice: # Mail Not sent for Mlo " + mlomail);

							str.append("Found Invalid Mail Id for Mlo(" + mlomail
									+ "), Pls check and update the Invalid email ids for this mlo then try sending emails. \n");
							email.setBodyText(str.toString());
							String fullpath = path + File.separator + fileName + ".xlsx";
							MailUtility.sendMailWithUnsubscribe(email, fullpath);
							error = false;
						}
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			System.out.println("cargo arrival");
		}
		return error;
	}

	/**
	 * Sends one mail per POL instead of one mail per booking. The ticked rows are grouped by their
	 * loading port, each group produces a single workbook holding every booking of that POL stacked
	 * one under the other with its slot detail, and the recipients are the mail ids of those
	 * bookings combined - or whatever the user typed over them in the footer summary.
	 */
	private boolean bulkMailByPol(CargoArrivalReportBean cargoArrivalReportBean, String imgPath, String path, boolean unsubscribe) {
		// allSent stays true only while every loading port got away cleanly, sentAny guards the
		// case where nothing was ticked at all - both have to hold before the screen reports success.
		boolean allSent = true;
		boolean sentAny = false;
		try {
			List<CargoAriivalReportBeanDtl> alAriivalReportBeanDtls = cargoArrivalReportBean.getlCargoArrivalReportDetailBean();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String locationid = userDetails.getCompanyCode();
			String userName = userDetails.getUsername();
			String from = userDetails.getEmail();

			if (from == null || from == "") {
				from = "support@paragondynamics.in";
			}

			Map<String, List<CargoAriivalReportBeanDtl>> polMap = groupTickedRowsByPol(alAriivalReportBeanDtls);

			for (Map.Entry<String, List<CargoAriivalReportBeanDtl>> polEntry : polMap.entrySet()) {

				String pol = polEntry.getKey();
				List<CargoAriivalReportBeanDtl> polRows = polEntry.getValue();

				Email email = new Email();
				String expString = "";
				StringBuffer str = new StringBuffer();
				boolean sent = false;

				String fileName = "CargoArrivalNotice_" + safeFileName(cargoArrivalReportBean.getVoyage()) + "_" + safeFileName(pol);

				createExcelForPol(cargoArrivalReportBean, polRows, pol, fileName, imgPath, path);

				String emailids = resolvePolEmailIds(cargoArrivalReportBean, pol, polRows);
				if (emailids == null || emailids.isEmpty()) {
					emailids = "support@paragondynamics.in";
				}
				emailids = emailids + "," + from;

				String[] to = toDistinctAddresses(emailids);

				if (userId != null && userId.matches("E666|E597")) {
					email.setFromEmailAddress("support@paragondynamics.in");
				} else {
					email.setFromEmailAddress(from);
				}

				String[] bccMail = { "support@paragondynamics.in" };
				email.setBccEmailAddress(bccMail);

				String subject = polMailSubject(cargoArrivalReportBean, pol);
				email.setSubject(subject);

				if (unsubscribe) {
					String[] validToEmails = unsubscribeService.filterValidEmails(to, subject);

					// If no valid emails are left after filtering, skip sending entirely!
					if (validToEmails == null || validToEmails.length == 0) {
						System.out.println("All recipients have unsubscribed. Skipping email for POL: " + pol);
						continue;
					}
					email.setToEmailAddress(validToEmails);
				} else {
					email.setToEmailAddress(to);
				}

				email.setBodyText(polMailBodyText(cargoArrivalReportBean, pol, polRows, userName, locationid));

				try {
					String fullpath = path + File.separator + fileName + ".xlsx";
					if (unsubscribe) {
						MailUtility.sendMailWithUnsubscribe(email, fullpath);
					} else {
						MailUtility.sendMail(email, fullpath);
					}
					sent = true;
					sentAny = true;
				} catch (Exception e) {
					sent = false;
					e.printStackTrace();

					expString = stack2string(e);
					int temp = expString.indexOf("MessagingException");
					if (temp > 0) {
						String temp1 = expString.substring(temp, 400);

						expString = temp1;
					} else {

					}
				} finally {
					System.out.println("cargo arrival");
				}

				if (sent == false) {
					// One POL failing must not stop the loading ports behind it, so the
					// notice about the failure is sent on a best effort basis only.
					allSent = false;
					try {
						email.setFromEmailAddress(from);
						String[] to2 = from.split(",");
						email.setToEmailAddress(to2);
						String[] ccExpMail = { "support@paragondynamics.in" };
						email.setCcEmailAddress(ccExpMail);
						email.setSubject("Cargo Arrival Notice: # Mail Not sent for Pol " + pol);

						str.append("Found Invalid Mail Id for Pol(" + pol
								+ "), Pls check and update the Invalid email ids for the customers of "
								+ "this loading port then try sending emails. \n");
						email.setBodyText(str.toString());
						String fullpath = path + File.separator + fileName + ".xlsx";
						if (unsubscribe) {
							MailUtility.sendMailWithUnsubscribe(email, fullpath);
						} else {
							MailUtility.sendMail(email, fullpath);
						}
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			}

		} catch (Exception e) {
			allSent = false;
			e.printStackTrace();
		} finally {
			System.out.println("cargo arrival");
		}
		return allSent && sentAny;
	}

	/** Ticked rows keyed by POL, keeping the order the screen listed them in. */
	private Map<String, List<CargoAriivalReportBeanDtl>> groupTickedRowsByPol(List<CargoAriivalReportBeanDtl> alAriivalReportBeanDtls) {

		Map<String, List<CargoAriivalReportBeanDtl>> polMap = new LinkedHashMap<String, List<CargoAriivalReportBeanDtl>>();

		if (alAriivalReportBeanDtls == null) {
			return polMap;
		}

		Iterator ite = alAriivalReportBeanDtls.iterator();
		while (ite.hasNext()) {
			CargoAriivalReportBeanDtl userArrivalNotice = (CargoAriivalReportBeanDtl) ite.next();
			if (!userArrivalNotice.isCheck()) {
				continue;
			}
			String pol = checkNullString(userArrivalNotice.getPol()).trim();
			List<CargoAriivalReportBeanDtl> polRows = polMap.get(pol);
			if (polRows == null) {
				polRows = new ArrayList<CargoAriivalReportBeanDtl>();
				polMap.put(pol, polRows);
			}
			polRows.add(userArrivalNotice);
		}

		return polMap;
	}

	/**
	 * The mail ids typed over the POL in the footer summary win. When the user left that box alone
	 * we fall back to the mail ids carried by the booking rows themselves.
	 */
	private String resolvePolEmailIds(CargoArrivalReportBean cargoArrivalReportBean, String pol, List<CargoAriivalReportBeanDtl> polRows) {

		if (cargoArrivalReportBean.getPolGroups() != null) {
			for (CargoArrivalPolGroupBean polGroup : cargoArrivalReportBean.getPolGroups()) {
				if (polGroup == null) {
					continue;
				}
				if (checkNullString(pol).equalsIgnoreCase(checkNullString(polGroup.getPol()).trim())
						&& !checkNullString(polGroup.getEmailIds()).trim().isEmpty()) {
					return checkNullString(polGroup.getEmailIds()).trim();
				}
			}
		}

		StringBuffer sb = new StringBuffer();
		for (CargoAriivalReportBeanDtl userArrivalNotice : polRows) {
			String mloEmail = checkNullString(userArrivalNotice.getMloemail()).trim();
			if (mloEmail.isEmpty()) {
				continue;
			}
			if (sb.length() > 0) {
				sb.append(",");
			}
			sb.append(mloEmail);
		}

		return sb.toString();
	}

	/** Splits on both separators the screen allows and drops repeats, keeping the first spelling seen. */
	private String[] toDistinctAddresses(String emailids) {

		List<String> addresses = new ArrayList<String>();
		Set<String> seen = new HashSet<String>();

		String[] parts = checkNullString(emailids).replace(";", ",").split(",");
		for (int i = 0; i < parts.length; i++) {
			String address = parts[i].trim();
			if (address.isEmpty()) {
				continue;
			}
			if (seen.add(address.toLowerCase())) {
				addresses.add(address);
			}
		}

		return addresses.toArray(new String[addresses.size()]);
	}

	/** Strips whatever Windows and Excel refuse to carry in a name. */
	private String safeFileName(String value) {
		String name = checkNullString(value).replaceAll("[\\\\/:*?\"<>|\\[\\]]", "_").trim();
		return name.isEmpty() ? "NA" : name;
	}

	/** Same as above, plus the 31 character ceiling Excel puts on a sheet name. */
	private String safeSheetName(String value) {
		String name = safeFileName(value);
		return name.length() > 31 ? name.substring(0, 31) : name;
	}

	/** Same wording as the per booking subject, with the loading port of this group as the Pol. */
	private String polMailSubject(CargoArrivalReportBean cargoArrivalReportBean, String pol) {

		StringBuffer sb = new StringBuffer();
		sb.append("Cargo Arrival Notice for Voyage : " + checkNullString(cargoArrivalReportBean.getVoyageWithDir()));
		if (!checkNullString(cargoArrivalReportBean.getPort()).isEmpty()) {
			sb.append(" Port : " + checkNullString(cargoArrivalReportBean.getPort()));
		}
		sb.append(" Rotation No : " + checkNullString(cargoArrivalReportBean.getRotationNo()));
		if (!checkNullString(pol).isEmpty()) {
			sb.append(" Pol : " + checkNullString(pol));
		}
		return sb.toString();
	}

	private String polMailBodyText(CargoArrivalReportBean cargoArrivalReportBean, String pol, List<CargoAriivalReportBeanDtl> polRows,
			String userName, String locationid) {

		StringBuffer bookings = new StringBuffer();
		for (CargoAriivalReportBeanDtl userArrivalNotice : polRows) {
			if (bookings.length() > 0) {
				bookings.append(", ");
			}
			bookings.append(checkNullString(userArrivalNotice.getBook_dtl_id()));
		}

		String nextVoyage = checkNullString(cargoArrivalReportBean.getNextVoyage());
		StringBuffer sb = new StringBuffer();

		sb.append("Dear All," + "\n\n" + "Please find the attached file for 20’ / 40’ BREAK UP arriving from sub vsl to "
				+ checkNullString(cargoArrivalReportBean.getPort()) + ". \n\n" + "Cargo Arrival Notice  " + "\n VesselName : "
				+ checkNullString(cargoArrivalReportBean.getVessel()) + "\n Voyage:"
				+ checkNullString(cargoArrivalReportBean.getVoyageWithDir()));
		if (!checkNullString(cargoArrivalReportBean.getPort()).isEmpty()) {
			sb.append("\n PORT(POD):" + checkNullString(cargoArrivalReportBean.getPort()));
		}
		if (!checkNullString(cargoArrivalReportBean.getEta()).isEmpty()) {
			sb.append("\n ETA:" + checkNullString(cargoArrivalReportBean.getEta()));
		}
		if (!checkNullString(pol).isEmpty()) {
			sb.append("\n POL:" + checkNullString(pol));
		}
		if (!checkNullString(cargoArrivalReportBean.getRotationNo()).isEmpty()) {
			sb.append("\n ROTATION NO:" + checkNullString(cargoArrivalReportBean.getRotationNo()));
		}
		if (!checkNullString(nextVoyage).isEmpty()) {
			sb.append("\n NEXT VOYAGE:" + nextVoyage);
		}
		sb.append("\n BOOKINGS:" + bookings.toString());

		if (locationid.equals("C0003")) {
			sb.append("\n\n " + checkNullString(userName));
		}

		sb.append("\n\n\n\n\n============================================================== . \n\n" + "Please find the attached file \n\n"
				+ "Above volumes are basis Final CBF received from our agents &"
				+ " may vary from the Final loading,\n\nPlease coordinate with your Agents for exact volume,"
				+ " break-up, final loading, etc.prior sending the discharge lists to Port.\n\n Pls check if MRN no. generated for sub vsl/voy,  if not request in writing for NOC generation."
				+ "If any late fee due to MRN not generated, Marsa Liner Shipping LLC will not accept any charges related to NOC.\n\nArrival notices are sent "
				+ "as part of our exclusive customer service.We wish to highlight that it is not obligatory to "
				+ "send the arrival notices as we are already providing you with vessel positions, "
				+ "arrival,berthing etc on a daily basis and detailed down line schedules which "
				+ "covers all the required information.Please note carrier will not be responsible "
				+ "for not sending a separate arrival notification for any vessel as the same info covers "
				+ "in our daily schedule update and hence we will not be responsible for any cost related "
				+ "to this matter.\n\n Should you require any further clarification / " + "assistance,please do not hesitate to contact us.\n\n "
				+ "===================================================== .\n\n");

		return sb.toString();
	}

	/**
	 * One sheet holding the voyage header once, then a banner for the POL and every booking of that
	 * POL stacked below it, each with its container break up and - where the row asked for it - its
	 * slot and container detail.
	 */
	private void createExcelForPol(CargoArrivalReportBean cargoArrivalReportBean, List<CargoAriivalReportBeanDtl> polRows, String pol,
			String filename, String imgPath, String path) {

		try {
			XSSFWorkbook wb = new XSSFWorkbook();

			Sheet sheet1 = wb.createSheet(safeSheetName(pol));
			Row row = sheet1.createRow((short) 0);
			sheet1.setColumnWidth((short) 0, (short) ((1 * 8) / ((double) 1 / 20)));

			sheet1.setMargin((short) 0, 0.25);
			sheet1.setMargin((short) 1, 0.25);
			sheet1.setMargin((short) 2, 0.25);
			sheet1.setMargin((short) 3, 0.25);

			PrintSetup ps = sheet1.getPrintSetup();

			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 3);

			CellStyle style = wb.createCellStyle();

			Font font = wb.createFont();

			font.setFontHeightInPoints((short) 12);
			font.setFontName("Verdana");
			font.setBoldweight((short) 10);
			style.setFont(font);

			CellStyle style1 = stylebold(wb, style);
			CellStyle styledisp = styledisp(wb, style);

			firstrow(sheet1, row, wb, imgPath);

			int rowIdx = 3;
			rowIdx = polVoyageHeaderAt(cargoArrivalReportBean, sheet1, style1, styledisp, rowIdx);
			rowIdx = polBannerAt(sheet1, wb, pol, polRows, rowIdx + 1);

			for (CargoAriivalReportBeanDtl userArrivalNotice : polRows) {

				rowIdx = bookingHeaderAt(userArrivalNotice, sheet1, style1, styledisp, rowIdx);
				rowIdx = containerHeadingsAt(sheet1, wb, rowIdx);
				rowIdx = containerQuantitiesAt(userArrivalNotice, sheet1, styledisp, rowIdx);

				if (userArrivalNotice.isCheck1()) {
					if (userArrivalNotice.isOriginal() != false) {
						List<SlotMessageDtlBean> contr_slotmsg_list = cargoArrivalDao.getslotmsghdr(cargoArrivalReportBean.getVoyage(),
								userArrivalNotice.getMloName(), userArrivalNotice);

						rowIdx = slotDetailAt(contr_slotmsg_list, sheet1, styledisp, rowIdx);
					}
				}

				rowIdx = rowIdx + 1;
			}

			System.out.println(path + filename);
			FileOutputStream fileOut = new FileOutputStream(path + File.separator + filename + ".xlsx");
			wb.write(fileOut);
			fileOut.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/** Voyage, vessel, eta, rotation and next voyage - written once at the top of a POL sheet. */
	private int polVoyageHeaderAt(CargoArrivalReportBean cargoArrivalReportBean, Sheet sheet1, CellStyle style1, CellStyle style2,
			int rowIdx) {

		Row row;
		Cell cell;
		style1.setAlignment(CellStyle.ALIGN_LEFT);

		row = sheet1.createRow(rowIdx);
		cell = row.createCell((short) 1);
		cell.setCellStyle(style1);
		cell.setCellValue("Voyage");
		cell = row.createCell((short) 2);
		sheet1.setColumnWidth((short) 2, (short) ((30 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style2);
		cell.setCellValue(checkNullString(cargoArrivalReportBean.getVoyage()));

		cell = row.createCell((short) 3);
		cell.setCellStyle(style1);
		cell.setCellValue("Rotation No");
		cell = row.createCell((short) 4);
		cell.setCellStyle(style2);
		cell.setCellValue(checkNullString(cargoArrivalReportBean.getRotationNo()));

		row = sheet1.createRow(rowIdx + 1);
		cell = row.createCell((short) 1);
		cell.setCellStyle(style1);
		cell.setCellValue("Vessel");
		cell = row.createCell((short) 2);
		cell.setCellStyle(style2);
		cell.setCellValue(checkNullString(cargoArrivalReportBean.getVessel()));

		cell = row.createCell((short) 3);
		cell.setCellStyle(style1);
		cell.setCellValue("ETA");
		cell = row.createCell((short) 4);
		cell.setCellStyle(style2);
		cell.setCellValue(checkNullString(cargoArrivalReportBean.getEta()));

		row = sheet1.createRow(rowIdx + 2);
		cell = row.createCell((short) 1);
		cell.setCellStyle(style1);
		cell.setCellValue("PORT(POD)");
		cell = row.createCell((short) 2);
		cell.setCellStyle(style2);
		cell.setCellValue(checkNullString(cargoArrivalReportBean.getPort()));

		cell = row.createCell((short) 3);
		cell.setCellStyle(style1);
		cell.setCellValue("Next Voyage");
		cell = row.createCell((short) 4);
		cell.setCellStyle(style2);
		cell.setCellValue(checkNullString(cargoArrivalReportBean.getNextVoyage()));

		return rowIdx + 3;
	}

	/** The banner that opens a POL section - loading port, how many bookings and the teus under it. */
	private int polBannerAt(Sheet sheet1, XSSFWorkbook wb, String pol, List<CargoAriivalReportBeanDtl> polRows, int rowIdx) {

		int teus = 0;
		for (CargoAriivalReportBeanDtl userArrivalNotice : polRows) {
			teus = teus + userArrivalNotice.getTeus();
		}

		CellStyle cellStyle = wb.createCellStyle();
		Font font = wb.createFont();
		font.setFontHeightInPoints((short) 11);
		font.setFontName("Bookman Old Style");
		font.setColor(HSSFColor.BLACK.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		cellStyle = setborder(cellStyle);
		cellStyle.setFont(font);
		cellStyle.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
		cellStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);

		Row row = sheet1.createRow(rowIdx);
		for (short colIdx = 1; colIdx <= 9; colIdx++) {
			Cell cell = row.createCell(colIdx);
			cell.setCellStyle(cellStyle);
		}
		row.getCell(1).setCellValue("POL " + checkNullString(pol) + "   -   " + polRows.size() + " booking(s) , " + teus + " teus");
		sheet1.addMergedRegion(new CellRangeAddress(rowIdx, rowIdx, 1, 9));

		return rowIdx + 1;
	}

	/** Booking id, loading date, pol, pod, slot and sub slot for one booking inside a POL section. */
	private int bookingHeaderAt(CargoAriivalReportBeanDtl userArrivalNotice, Sheet sheet1, CellStyle style1, CellStyle style2, int rowIdx) {

		Row row;
		Cell cell;
		style1.setAlignment(CellStyle.ALIGN_LEFT);

		row = sheet1.createRow(rowIdx);
		cell = row.createCell((short) 1);
		cell.setCellStyle(style1);
		cell.setCellValue("Booking");
		cell = row.createCell((short) 2);
		cell.setCellStyle(style2);
		cell.setCellValue(checkNullString(userArrivalNotice.getBook_dtl_id()));

		cell = row.createCell((short) 3);
		cell.setCellStyle(style1);
		cell.setCellValue("Loading Date");
		cell = row.createCell((short) 4);
		cell.setCellStyle(style2);
		cell.setCellValue(checkNullString(userArrivalNotice.getBook_req_dt()));

		row = sheet1.createRow(rowIdx + 1);
		cell = row.createCell((short) 1);
		cell.setCellStyle(style1);
		cell.setCellValue("POL");
		cell = row.createCell((short) 2);
		cell.setCellStyle(style2);
		cell.setCellValue(checkNullString(userArrivalNotice.getPol()));

		cell = row.createCell((short) 3);
		cell.setCellStyle(style1);
		cell.setCellValue("SLOT");
		cell = row.createCell((short) 4);
		cell.setCellStyle(style2);
		cell.setCellValue(checkNullString(userArrivalNotice.getSlot()));

		row = sheet1.createRow(rowIdx + 2);
		cell = row.createCell((short) 1);
		cell.setCellStyle(style1);
		cell.setCellValue("POD");
		cell = row.createCell((short) 2);
		cell.setCellStyle(style2);
		cell.setCellValue(checkNullString(userArrivalNotice.getFpod()));

		cell = row.createCell((short) 3);
		cell.setCellStyle(style1);
		cell.setCellValue("SUB SLOT");
		cell = row.createCell((short) 4);
		cell.setCellStyle(style2);
		cell.setCellValue(checkNullString(userArrivalNotice.getSubSlot()));

		return rowIdx + 3;
	}

	/** Same headings as the per booking sheet, written at whatever row the section reached. */
	private int containerHeadingsAt(Sheet sheet1, XSSFWorkbook wb, int rowIdx) {

		CellStyle cellStyle = wb.createCellStyle();
		Font font = wb.createFont();
		font.setFontHeightInPoints((short) 11);
		font.setFontName("Bookman Old Style ");
		cellStyle = setborder(cellStyle);
		font.setColor(HSSFColor.BLACK.index);
		font.setBoldweight((short) 12);
		cellStyle.setFont(font);

		Row row = sheet1.createRow(rowIdx);
		for (int i = 0; i < CONTAINER_HEADINGS.length; i++) {
			Cell cell = row.createCell((short) (i + 1));
			cell.setCellStyle(cellStyle);
			cell.setCellValue(CONTAINER_HEADINGS[i]);
		}
		sheet1.setColumnWidth((short) 18, (short) ((25 * 8) / ((double) 1 / 20)));

		return rowIdx + 1;
	}

	/** The container break up of one booking, in the same column order as the headings above. */
	private int containerQuantitiesAt(CargoAriivalReportBeanDtl userArrivalNotice, Sheet sheet1, CellStyle cellStyle, int rowIdx) {

		Row row = sheet1.createRow(rowIdx);
		Cell cell;

		cell = row.createCell((short) 1);
		cell.setCellValue(checkNullString(userArrivalNotice.getMlo()));

		cell = row.createCell((short) 2);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(" ");

		int[] quantities = { userArrivalNotice.getM20(), userArrivalNotice.getM40(), userArrivalNotice.getM45(), userArrivalNotice.getD20(),
				userArrivalNotice.getD40(), userArrivalNotice.getD45(), userArrivalNotice.getR20(), userArrivalNotice.getR40(),
				userArrivalNotice.getOOG20(), userArrivalNotice.getOOG40(), userArrivalNotice.getRI20(), userArrivalNotice.getRI40(),
				userArrivalNotice.getImco20(), userArrivalNotice.getImco40(), userArrivalNotice.getFlexi20(),
				userArrivalNotice.getFlexi40(), userArrivalNotice.getSlotloss(), userArrivalNotice.getSUM20(),
				userArrivalNotice.getSUM40(), userArrivalNotice.getTeus() };

		for (int i = 0; i < quantities.length; i++) {
			cell = row.createCell((short) (i + 3));
			cell.setCellStyle(cellStyle);
			cell.setCellValue(quantities[i]);
		}

		cell = row.createCell((short) 23);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(checkNullString(userArrivalNotice.getRemarks()));

		return rowIdx + 1;
	}

	/** The slot and container list of one booking, written at whatever row the section reached. */
	private int slotDetailAt(List<SlotMessageDtlBean> contr_slotmsg_list, Sheet sheet1, CellStyle styledisp, int rowIdx) {

		try {
			Row row = sheet1.createRow(rowIdx);
			Cell cell;

			for (int i = 0; i < SLOT_DETAIL_HEADINGS.length; i++) {
				cell = row.createCell((short) (i + 1));
				cell.setCellValue(SLOT_DETAIL_HEADINGS[i]);
			}

			if (contr_slotmsg_list == null) {
				return rowIdx + 1;
			}

			int p1 = rowIdx + 1;
			int i = 1;

			for (SlotMessageDtlBean slotMessageDtl : contr_slotmsg_list) {

				row = sheet1.createRow((short) p1);

				cell = row.createCell((short) 1);
				cell.setCellValue(i);

				cell = row.createCell((short) 2);
				cell.setCellValue(slotMessageDtl.getContainerType());

				cell = row.createCell((short) 3);
				cell.setCellValue(slotMessageDtl.getContainerNO());

				cell = row.createCell((short) 4);
				cell.setCellValue(slotMessageDtl.getSlotsize());

				cell = row.createCell((short) 5);
				cell.setCellValue(slotMessageDtl.getWeight());

				cell = row.createCell((short) 6);
				cell.setCellValue(slotMessageDtl.getImco());

				cell = row.createCell((short) 7);
				cell.setCellValue(slotMessageDtl.getRefer());

				cell = row.createCell((short) 8);
				cell.setCellValue(slotMessageDtl.getRemarks());

				cell = row.createCell((short) 9);
				cell.setCellValue(slotMessageDtl.getPodAgent());

				p1++;
				i++;
			}

			return p1;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rowIdx + 1;
	}

	private void createExcel(CargoArrivalReportBean cargoArrivalReportBean, CargoAriivalReportBeanDtl userArrivalNotice, boolean check,
			String filename, String imgPath, String path) {
		List<SlotMessageDtlBean> contr_slotmsg_list = null;

		try {
			XSSFWorkbook wb = new XSSFWorkbook();

			Sheet sheet1 = wb.createSheet(filename);
			// sheet1.setZoom(4,5);
			Row row = sheet1.createRow((short) 0);
			sheet1.setColumnWidth((short) 0, (short) ((1 * 8) / ((double) 1 / 20)));

			// sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.25);
			sheet1.setMargin((short) 1, 0.25);
			sheet1.setMargin((short) 2, 0.25);
			sheet1.setMargin((short) 3, 0.25);

			PrintSetup ps = sheet1.getPrintSetup();

			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 3);

			// ps.setHeaderMargin(0);

			CellStyle style = wb.createCellStyle();

			Font font = wb.createFont();

			font.setFontHeightInPoints((short) 12);
			font.setFontName("Verdana");
			font.setBoldweight((short) 10);
			style.setFont(font);

			CellStyle style1 = stylebold(wb, style);
			CellStyle style2 = stylebold2(wb, style);
			CellStyle style3 = stylebold3(wb, style);
			CellStyle styledisp = styledisp(wb, style);

			// call private methods
			firstrow(sheet1, row, wb, imgPath);
			secondrow(cargoArrivalReportBean, userArrivalNotice, sheet1, style1, styledisp);
			third4and5rows(userArrivalNotice, sheet1, style1, styledisp);
			containernamesforheading(sheet1, wb);
			conaiterquantitylist(cargoArrivalReportBean, userArrivalNotice, sheet1, styledisp);
			if (check ) {
				if( userArrivalNotice.isOriginal()!=false) {
					contr_slotmsg_list = cargoArrivalDao.getslotmsghdr(cargoArrivalReportBean.getVoyage(), userArrivalNotice.getMloName(), userArrivalNotice);

					conaiterquantitylist(contr_slotmsg_list, sheet1, styledisp);
				}
			}

			System.out.println(path + filename);
			FileOutputStream fileOut = new FileOutputStream(path + File.separator + filename + ".xlsx");
			wb.write(fileOut);
			fileOut.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private CellStyle stylebold(Workbook wb, CellStyle style) {
		Font font;

		style = wb.createCellStyle();
		font = wb.createFont();
		style = setborder(style);
		// font.setColor(Color.BLUE.index);
		font.setFontHeightInPoints((short) 10);
		font.setFontName("Bookman Old Style");
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		style.setFont(font);
		return style;
	}

	private CellStyle stylebold2(Workbook wb, CellStyle style) {
		Font font = wb.createFont();

		style.setAlignment(CellStyle.ALIGN_CENTER);

		font.setFontHeightInPoints((short) 12);
		font.setFontName("Bookman Old Style");
		font.setBoldweight((short) 15);
		style.setFont(font);
		return style;
	}

	private CellStyle stylebold3(Workbook wb, CellStyle style) {
		Font font = wb.createFont();

		style.setAlignment(CellStyle.VERTICAL_CENTER);

		font.setFontHeightInPoints((short) 12);
		font.setFontName("Bookman Old Style");
		font.setBoldweight((short) 15);
		style.setFont(font);
		return style;
	}

	private CellStyle styledisp(Workbook wb, CellStyle style) {
		style.setAlignment(CellStyle.ALIGN_LEFT);
		Font font = wb.createFont();
		font.setFontHeightInPoints((short) 10);
		style = setborder(style);
		font.setFontName("verdana");
		font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		style.setFont(font);
		return style;
	}

	private CellStyle setborder(CellStyle cellStyle) {
		cellStyle.setBorderBottom(CellStyle.BORDER_THIN);
		cellStyle.setBottomBorderColor(HSSFColor.BLACK.index);
		cellStyle.setBorderLeft(CellStyle.BORDER_THIN);
		cellStyle.setLeftBorderColor(HSSFColor.BLACK.index);
		cellStyle.setBorderRight(CellStyle.BORDER_THIN);
		cellStyle.setRightBorderColor(HSSFColor.BLACK.index);
		cellStyle.setBorderTop(CellStyle.BORDER_THIN);
		cellStyle.setTopBorderColor(HSSFColor.BLACK.index);
		return cellStyle;
	}

	private void firstrow(Sheet sheet1, Row row, Workbook wb, String imgPath) throws IOException {

		try {

			Cell cell = row.createCell((short) 6);
			cell.setCellValue("Marsa Ocean Shipping");
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 6, (short) 10));

			cell = row.createCell((short) 6);
			cell.setCellValue("Cargo Arrival Notice");
			sheet1.addMergedRegion(new CellRangeAddress(1, (short) 1, 6, (short) 10));

			CellStyle style = wb.createCellStyle();

			Font font = wb.createFont();

			font.setFontHeightInPoints((short) 12);
			font.setFontName("Verdana");
			font.setBoldweight((short) 10);
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_LEFT);
			cell.setCellStyle(style);

			InputStream my_banner_image = new FileInputStream(imgPath + File.separator + "voyage-logo.png");
			byte[] bytes = IOUtils.toByteArray(my_banner_image);
			int my_picture_id = wb.addPicture(bytes, Workbook.PICTURE_TYPE_JPEG);
			my_banner_image.close();
			XSSFDrawing drawing = (XSSFDrawing) sheet1.createDrawingPatriarch();
			XSSFClientAnchor my_anchor = new XSSFClientAnchor();
			my_anchor.setAnchorType(2);
			my_anchor.setRow1(0);
			my_anchor.setCol1(2);
			my_anchor.setRow2(2);
			my_anchor.setCol2(2);
			XSSFPicture my_picture = drawing.createPicture(my_anchor, my_picture_id);
			my_picture.resize();
			my_picture.setLineStyle(XSSFPicture.EMU_PER_PIXEL);

			sheet1.createFreezePane(0, 2);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void secondrow(CargoArrivalReportBean cargoArrivalReportBean, CargoAriivalReportBeanDtl userArrivalNotice, Sheet sheet1, CellStyle style1,
			CellStyle style2) {

		Row row;
		Cell cell;
		style1.setAlignment(CellStyle.ALIGN_LEFT);
		row = sheet1.createRow(3);
		cell = row.createCell((short) 1);
		cell.setCellStyle(style1);
		cell.setCellValue("Loading Date");

		cell = row.createCell((short) 2);
		cell.setCellStyle(style2);
		cell.setCellValue(userArrivalNotice.getBook_req_dt());

		cell = row.createCell((short) 3);
		cell.setCellStyle(style1);
		cell.setCellValue("Rotation No");
		cell = row.createCell((short) 4);
		cell.setCellStyle(style2);
		cell.setCellValue(cargoArrivalReportBean.getRotationNo());

		row = sheet1.createRow((short) 4);
		cell = row.createCell((short) 1);
		cell.setCellStyle(style1);
		cell.setCellValue("Voyage");

		cell = row.createCell((short) 2);
		sheet1.setColumnWidth((short) 2, (short) ((30 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style2);
		cell.setCellValue(cargoArrivalReportBean.getVoyage());

		cell = row.createCell((short) 3);
		cell.setCellStyle(style1);
		cell.setCellValue("ETA");
		cell = row.createCell((short) 4);
		cell.setCellStyle(style2);
		cell.setCellValue(cargoArrivalReportBean.getEta());

		row = sheet1.createRow((short) 5);
		cell = row.createCell((short) 1);
		cell.setCellStyle(style1);
		cell.setCellValue("Vessel");
		cell = row.createCell((short) 2);
		cell.setCellStyle(style2);
		cell.setCellValue(cargoArrivalReportBean.getVessel());

		cell = row.createCell((short) 3);
		cell.setCellStyle(style1);
		cell.setCellValue("Next Voyage");
		cell = row.createCell((short) 4);
		cell.setCellStyle(style2);
		cell.setCellValue(cargoArrivalReportBean.getNextVoyage());

	}

	private void third4and5rows(CargoAriivalReportBeanDtl userArrivalNotice, Sheet sheet1, CellStyle style1, CellStyle style2) {
		Row row;
		Cell cell;
		style1.setAlignment(CellStyle.ALIGN_LEFT);

		row = sheet1.createRow((short) 6);
		cell = row.createCell((short) 1);
		cell.setCellStyle(style1);
		cell.setCellValue("POL");
		cell = row.createCell((short) 2);
		cell.setCellStyle(style2);
		cell.setCellValue(userArrivalNotice.getPol());

		cell = row.createCell((short) 3);
		cell.setCellStyle(style1);
		cell.setCellValue("SLOT");
		cell = row.createCell((short) 4);
		cell.setCellStyle(style2);
		cell.setCellValue(userArrivalNotice.getSlot());

		row = sheet1.createRow((short) 7);
		cell = row.createCell((short) 1);
		cell.setCellStyle(style1);
		cell.setCellValue("POD");

		cell = row.createCell((short) 2);
		cell.setCellStyle(style2);
		cell.setCellValue(userArrivalNotice.getFpod());

		cell = row.createCell((short) 3);
		cell.setCellStyle(style1);
		cell.setCellValue("SUB SLOT");

		cell = row.createCell((short) 4);
		cell.setCellStyle(style2);
		cell.setCellValue(userArrivalNotice.getSubSlot());
	}

	private void containernamesforheading(Sheet sheet1, XSSFWorkbook wb) {

		Row row;
		Cell cell;

		CellStyle cellStyle = wb.createCellStyle();
		Font font = wb.createFont();
		font.setFontHeightInPoints((short) 11);
		font.setFontName("Bookman Old Style ");
		cellStyle = setborder(cellStyle);
		font.setColor(HSSFColor.BLACK.index);
		font.setBoldweight((short) 12);
		cellStyle.setFont(font);

		row = sheet1.createRow((short) 8);
		cell = row.createCell((short) 1);
		cell.setCellStyle(cellStyle);
		cell.setCellValue("Customer");

		cell = row.createCell((short) 2);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(" ");

		cell = row.createCell((short) 3);
		cell.setCellStyle(cellStyle);
		cell.setCellValue("M20");

		cell = row.createCell((short) 4);
		cell.setCellStyle(cellStyle);
		cell.setCellValue("M40");

		cell = row.createCell((short) 5);
		cell.setCellStyle(cellStyle);
		cell.setCellValue("M45");

		cell = row.createCell((short) 6);
		cell.setCellStyle(cellStyle);
		cell.setCellValue("D20");

		cell = row.createCell((short) 7);
		cell.setCellStyle(cellStyle);
		cell.setCellValue("D40");

		cell = row.createCell((short) 8);
		cell.setCellStyle(cellStyle);
		cell.setCellValue("D45");

		cell = row.createCell((short) 9);
		cell.setCellStyle(cellStyle);
		cell.setCellValue("R20");

		cell = row.createCell((short) 10);
		cell.setCellStyle(cellStyle);
		cell.setCellValue("R40");

		cell = row.createCell((short) 11);
		cell.setCellStyle(cellStyle);
		cell.setCellValue("OOG20");

		cell = row.createCell((short) 12);
		cell.setCellStyle(cellStyle);
		cell.setCellValue("OOG40");

		cell = row.createCell((short) 13);
		cell.setCellStyle(cellStyle);
		cell.setCellValue("RI20");

		cell = row.createCell((short) 14);
		cell.setCellStyle(cellStyle);
		cell.setCellValue("RI40");
		cell = row.createCell((short) 15);
		cell.setCellStyle(cellStyle);
		cell.setCellValue("IM51-20");

		cell = row.createCell((short) 16);
		cell.setCellStyle(cellStyle);
		cell.setCellValue("IM51-40");
		cell = row.createCell((short) 17);
		cell.setCellStyle(cellStyle);
		cell.setCellValue("FLEXI-20");

		cell = row.createCell((short) 18);
		cell.setCellStyle(cellStyle);
		cell.setCellValue("FLEXI-40");
		cell = row.createCell((short) 19);
		cell.setCellStyle(cellStyle);
		cell.setCellValue("SLOT LOSS");

		cell = row.createCell((short) 20);
		cell.setCellStyle(cellStyle);
		cell.setCellValue("20's");

		cell = row.createCell((short) 21);
		cell.setCellStyle(cellStyle);
		cell.setCellValue("40's");

		cell = row.createCell((short) 22);
		cell.setCellStyle(cellStyle);
		cell.setCellValue("Total Teus");

		cell = row.createCell((short) 23);
		cell.setCellStyle(cellStyle);
		cell.setCellValue("Remarks");
		sheet1.setColumnWidth((short) 18, (short) ((25 * 8) / ((double) 1 / 20)));
	}

	private void conaiterquantitylist(CargoArrivalReportBean cargoArrivalReportBean, CargoAriivalReportBeanDtl userArrivalNotice, Sheet sheet1,
			CellStyle cellStyle) {

		Row row;
		Cell cell;

		row = sheet1.createRow((short) 9);
		cell = row.createCell((short) 1);
		cell.setCellValue(userArrivalNotice.getMlo());

		cell = row.createCell((short) 2);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(" ");

		cell = row.createCell((short) 3);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getM20());

		cell = row.createCell((short) 4);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getM40());

		cell = row.createCell((short) 5);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getM45());

		cell = row.createCell((short) 6);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getD20());

		cell = row.createCell((short) 7);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getD40());

		cell = row.createCell((short) 8);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getD45());

		cell = row.createCell((short) 9);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getR20());

		cell = row.createCell((short) 10);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getR40());

		cell = row.createCell((short) 11);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getOOG20());

		cell = row.createCell((short) 12);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getOOG40());

		cell = row.createCell((short) 13);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getRI20());

		cell = row.createCell((short) 14);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getRI40());
		cell = row.createCell((short) 15);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getImco20());

		cell = row.createCell((short) 16);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getImco40());

		cell = row.createCell((short) 17);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getFlexi20());
		cell = row.createCell((short) 18);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getFlexi40());
		cell = row.createCell((short) 19);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getSlotloss());
		cell = row.createCell((short) 20);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getSUM20());

		cell = row.createCell((short) 21);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getSUM40());

		cell = row.createCell((short) 22);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getTeus());

		cell = row.createCell((short) 23);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getRemarks());

	}

	private void conaiterquantitylist(List<SlotMessageDtlBean> contr_slotmsg_list, Sheet sheet1, CellStyle styledisp) {
		try {

			Row row;
			Cell cell;

			row = sheet1.createRow((short) 11);

			cell = row.createCell((short) 1);
			cell.setCellValue("S.NO");

			cell = row.createCell((short) 2);
			cell.setCellValue("TYPE");

			cell = row.createCell((short) 3);
			cell.setCellValue("Container_No");

			cell = row.createCell((short) 4);
			cell.setCellValue("Slot_Size");

			cell = row.createCell((short) 5);
			cell.setCellValue("Weight");

			cell = row.createCell((short) 6);
			cell.setCellValue("IMCO");

			cell = row.createCell((short) 7);
			cell.setCellValue("REFER");

			cell = row.createCell((short) 8);
			cell.setCellValue("Remarks");
			
			cell = row.createCell((short) 9);
			cell.setCellValue("POD Agent");

			int p1 = 12;
			int i = 1;

			for (SlotMessageDtlBean slotMessageDtl : contr_slotmsg_list) {

				row = sheet1.createRow((short) p1);

				cell = row.createCell((short) 1);
				cell.setCellValue(i);

				cell = row.createCell((short) 2);
				cell.setCellValue(slotMessageDtl.getContainerType());

				cell = row.createCell((short) 3);
				cell.setCellValue(slotMessageDtl.getContainerNO());

				cell = row.createCell((short) 4);
				cell.setCellValue(slotMessageDtl.getSlotsize() );

				cell = row.createCell((short) 5);
				cell.setCellValue(slotMessageDtl.getWeight());

				cell = row.createCell((short) 6);
				cell.setCellValue(slotMessageDtl.getImco());

				cell = row.createCell((short) 7);
				cell.setCellValue(slotMessageDtl.getRefer());

				cell = row.createCell((short) 8);
				cell.setCellValue(slotMessageDtl.getRemarks());
				
				cell = row.createCell((short) 9);
				cell.setCellValue(slotMessageDtl.getPodAgent());

				p1++;
				i++;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public int getCount(CargoArrivalReportBean cargoArrivalReportBean) {
		return cargoArrivalDao.getCount(cargoArrivalReportBean);
	}
	 
	
	@Override
	public boolean sendMailJea(CargoArrivalReportBean cargoArrivalReportBean, String path) {
		boolean error = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String from = userDetails.getEmail();
			 
			boolean check = false;
			String fileName = "";
			String emailids = "";
			String mlomail = "";
			 String mloEmail = "support@paragondynamics.in";
			//String mloEmail = "appsupport@marsaocean.com";
			String emailBcc = "marsafeeders@gmail.com";

			emailids = mloEmail + "," + from;
				Email email = new Email(); 

					fileName = "CargoArrivalNotice";

				 	createExcelMail(cargoArrivalReportBean,  fileName, path);

					if (from == null || from == "") {

						from = "support@paragondynamics.in";
					}
 
						String[] to = emailids.split(",");
						String[] bcc = emailBcc.split(",");

						email.setFromEmailAddress(from);
						email.setToEmailAddress(to);
						email.setBccEmailAddress(bcc);
						
						email.setSubject("Cargo Arrival Notice for Voyage : " + checkNullString(cargoArrivalReportBean.getVoyage())
								+ " Port : " + "AEJE1,AEJE2,AEJE3");
						 
							email.setBodyText("Dear All," + "\n\n" + "Please find the attached file for 20’ / 40’ BREAK UP for sub vsl  "
									+ checkNullString(cargoArrivalReportBean.getVessel()) + ". \n\n" +  "Voyage:"
									+ checkNullString(cargoArrivalReportBean.getVoyage()) + "\n PORT(POD):"
									+ "AEJE1,AEJE2,AEJE3"
								);
						
						try {
							error = true;
						 //	path = "E:\\Excel export\\Uploads";
							String fullpath = path + File.separator + fileName + ".xlsx";
							MailUtility.sendMail(email, fullpath);
						} catch (Exception e) {
							error = false;
							e.printStackTrace();
						} finally {
						}
			 
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			System.out.println("cargo arrival");
		}
		return error;
	}

	private void createExcelMail(CargoArrivalReportBean cargoArrivalReportBean, 
			String filename,  String path) {

		try {
			XSSFWorkbook wb = new XSSFWorkbook();

			Sheet sheet1 = wb.createSheet(filename);
			// sheet1.setZoom(4,5);
			Row row = sheet1.createRow((short) 0);
			sheet1.setColumnWidth((short) 0, (short) ((1 * 8) / ((double) 1 / 20)));

			// sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.25);
			sheet1.setMargin((short) 1, 0.25);
			sheet1.setMargin((short) 2, 0.25);
			sheet1.setMargin((short) 3, 0.25);

			PrintSetup ps = sheet1.getPrintSetup();

			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 3);
 

			CellStyle style = wb.createCellStyle();

			Font font = wb.createFont();

			font.setFontHeightInPoints((short) 12);
			font.setFontName("Verdana");
			font.setBoldweight((short) 10);
			style.setFont(font);
 
			CellStyle styledisp = styledisp(wb, style);
 
				flsContainerquantitylist(cargoArrivalReportBean, sheet1, styledisp,wb);
		 
			System.out.println(path + filename);
			// path = "E:\\Excel export\\Uploads";
			FileOutputStream fileOut = new FileOutputStream(path + File.separator + filename + ".xlsx");
			wb.write(fileOut);
			fileOut.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void flsContainerquantitylist(CargoArrivalReportBean cargoArrivalReportBean, Sheet sheet1, CellStyle styledisp,XSSFWorkbook wb ) {
		try {
			List<LoadingSummaryContainerBean> alLoadingSummaryDetailsWithContainer = new ArrayList<>();
			alLoadingSummaryDetailsWithContainer = cargoArrivalDao.getViewLoadingSummaryDetails(cargoArrivalReportBean.getVoyage(),cargoArrivalReportBean.getSubSlot());
			
			setExcelSubHeader(sheet1, styledisp);

			setExcelRows(sheet1, alLoadingSummaryDetailsWithContainer, wb, styledisp );
			 
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
 

	private void setExcelRows(Sheet sheet1, List<LoadingSummaryContainerBean> loadingSummaryMasterDetails, XSSFWorkbook workbook, CellStyle subHeaderStyle) {
		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			/**
			 * Sub Total and Grand Total
			 */

			XSSFCellStyle totalStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			int rCount = 1 ;
			int stm20 = 0, tm20 = 0, stm40 = 0, tm40 = 0, stm45 = 0, tm45 = 0, std20 = 0, std45 = 0, std40 = 0, td20 = 0, td45 = 0, td40 = 0, str20 = 0, str40 = 0, stoog20 = 0, stoog40 = 0, stri20 = 0, stri40 = 0, tr20 = 0, tr40 = 0, toog20 = 0, toog40 = 0, tri20 = 0, tri40 = 0;
			int stTotal20 = 0, tTotal20 = 0, sTotal40 = 0, tTotal40 = 0, stTotal = 0, tTotal = 0, stMH40 = 0, tMH40 = 0, stDH40 = 0, tDH40 = 0, stRH40 = 0, tRH40 = 0, stDI20 = 0, tDI20 = 0, stDI40 = 0, tDI40 = 0, stMI20 = 0, tMI20 = 0, stMI40 = 0, tMI40 = 0, stFLEXI = 0, stFLEXI40 = 0, tFLEXI = 0, tFLEXI40 = 0, stIm40 = 0, tIm40 = 0, stoogslotLoss = 0, toogslotLoss = 0, stIm51 = 0, tIm51 = 0;
			double stTotalempty = 0, tTotalempty = 0, stTotalRefer = 0, tTotalRefer = 0, stTotOogslot = 0, tTotOOgslot = 0, stTEM = 0, tTEM = 0, stTLM = 0, tTLM = 0, stTotMoves = 0, tTotMoves = 0;
			double stweight = 0.0, tWeight = 0.0;
			int globalGrandTotal = 0;
			subHeaderStyle.setWrapText(true);
			int count = 0;
			for (int i = 0; i < loadingSummaryMasterDetails.size(); i++) {
				/* oldPod = objBean.getPod(); */

				if (i == 0) {

					Row row = sheet1.createRow((short) rCount);
					count = 0;
					
					Cell cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getVoyage());
					
					cell  = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getPol());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getPod());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getFpod());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getMloName());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getSlotName());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getSubSlot());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getM20());
					stm20 += loadingSummaryMasterDetails.get(i).getM20();
					tm20 += stm20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getM40());
					stm40 += loadingSummaryMasterDetails.get(i).getM40();
					tm40 += stm40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getM45());
					stm45 += loadingSummaryMasterDetails.get(i).getM45();
					tm45 += stm45;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getD20());
					std20 += loadingSummaryMasterDetails.get(i).getD20();
					td20 += std20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getD40());
					std40 += loadingSummaryMasterDetails.get(i).getD40();
					td40 += std40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getD45());
					std45 += loadingSummaryMasterDetails.get(i).getD45();
					td45 += std45;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getR20());
					str20 += loadingSummaryMasterDetails.get(i).getR20();
					tr20 += str20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getR40());
					str40 += loadingSummaryMasterDetails.get(i).getR40();
					tr40 += str40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOOG20());
					stoog20 += loadingSummaryMasterDetails.get(i).getOOG20();
					toog20 += stoog20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOOG40());
					stoog40 += loadingSummaryMasterDetails.get(i).getOOG40();
					toog40 += stoog40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getrI20());
					stri20 += loadingSummaryMasterDetails.get(i).getrI20();
					tri20 += stri20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getrI40());
					stri40 += loadingSummaryMasterDetails.get(i).getrI40();
					tri40 += stri40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotal20());
					stTotal20 += loadingSummaryMasterDetails.get(i).getTotal20();
					tTotal20 += stTotal20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotal40());
					sTotal40 += loadingSummaryMasterDetails.get(i).getTotal40();
					tTotal40 += sTotal40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotalTues());
					stTotal += loadingSummaryMasterDetails.get(i).getTotalTues();
					tTotal += stTotal;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getWeight());
					stweight += loadingSummaryMasterDetails.get(i).getWeight();
					tWeight += stweight;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getmH40());
					stMH40 += loadingSummaryMasterDetails.get(i).getmH40();
					tMH40 += stMH40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getDH40());
					stDH40 += loadingSummaryMasterDetails.get(i).getDH40();
					tDH40 += stDH40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getrH40());
					stRH40 += loadingSummaryMasterDetails.get(i).getrH40();
					tRH40 += stRH40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getdI20());
					stDI20 += loadingSummaryMasterDetails.get(i).getdI20();
					tDI20 += stDI20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getdI40());
					stDI40 += loadingSummaryMasterDetails.get(i).getdI40();
					tDI40 += stDI40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getmI20());
					stMI20 += loadingSummaryMasterDetails.get(i).getmI20();
					tMI20 += stMI20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getmI40());
					stMI40 += loadingSummaryMasterDetails.get(i).getmI40();
					tMI40 += stMI40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi20());
					stFLEXI += loadingSummaryMasterDetails.get(i).getFlexi20();
					tFLEXI += stFLEXI;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi40());
					stFLEXI40 += loadingSummaryMasterDetails.get(i).getFlexi40();
					tFLEXI40 += stFLEXI40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getIm20());
					stIm51 += loadingSummaryMasterDetails.get(i).getIm20();
					tIm51 += stIm51;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getIm40());
					stIm40 += loadingSummaryMasterDetails.get(i).getIm40();
					tIm40 += stIm40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOogslotLoss());
					stoogslotLoss += loadingSummaryMasterDetails.get(i).getOogslotLoss();
					toogslotLoss += stoogslotLoss;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getREMARKS());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getExvoyage());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getSpecial());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getBillingTerms());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotalEmpty());
					stTotalempty += loadingSummaryMasterDetails.get(i).getTotalEmpty();
					tTotalempty += stTotalempty;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotalRefer());
					stTotalRefer += loadingSummaryMasterDetails.get(i).getTotalRefer();
					tTotalRefer += stTotalRefer;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotaloogSlot());
					stTotOogslot += loadingSummaryMasterDetails.get(i).getTotaloogSlot();
					tTotOOgslot += stTotOogslot;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotalEmptyMoves());
					stTEM += loadingSummaryMasterDetails.get(i).getTotalEmptyMoves();
					tTEM += stTEM;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotalLadenMoves());
					stTLM += loadingSummaryMasterDetails.get(i).getTotalLadenMoves();
					tTLM += stTLM;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotalMoves());
					stTotMoves += loadingSummaryMasterDetails.get(i).getTotalMoves();
					tTotMoves += stTotMoves;

					rCount = rCount + 1;
				} else {

					if (loadingSummaryMasterDetails.get(i).getPod().equals(loadingSummaryMasterDetails.get(i - 1).getPod())) {

						Row row1 = sheet1.createRow((short) rCount);
						count = 0;
						
						Cell cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getVoyage());
						
						cell1   = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getPol());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getPod());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getFpod());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getMloName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getSlotName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getSubSlot());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getM20());
						stm20 += loadingSummaryMasterDetails.get(i).getM20();
						tm20 += loadingSummaryMasterDetails.get(i).getM20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getM40());
						stm40 += loadingSummaryMasterDetails.get(i).getM40();
						tm40 += loadingSummaryMasterDetails.get(i).getM40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getM45());
						stm45 += loadingSummaryMasterDetails.get(i).getM45();
						tm45 += loadingSummaryMasterDetails.get(i).getM45();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getD20());
						std20 += loadingSummaryMasterDetails.get(i).getD20();
						td20 += loadingSummaryMasterDetails.get(i).getD20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getD40());
						std40 += loadingSummaryMasterDetails.get(i).getD40();
						td40 += loadingSummaryMasterDetails.get(i).getD40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getD45());
						std45 += loadingSummaryMasterDetails.get(i).getD45();
						td45 += loadingSummaryMasterDetails.get(i).getD45();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getR20());
						str20 += loadingSummaryMasterDetails.get(i).getR20();
						tr20 += loadingSummaryMasterDetails.get(i).getR20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getR40());
						str40 += loadingSummaryMasterDetails.get(i).getR40();
						tr40 += loadingSummaryMasterDetails.get(i).getR40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOOG20());
						stoog20 += loadingSummaryMasterDetails.get(i).getOOG20();
						toog20 += loadingSummaryMasterDetails.get(i).getOOG20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOOG40());
						stoog40 += loadingSummaryMasterDetails.get(i).getOOG40();
						toog40 += loadingSummaryMasterDetails.get(i).getOOG40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getrI20());
						stri20 += loadingSummaryMasterDetails.get(i).getrI20();
						tri20 += loadingSummaryMasterDetails.get(i).getrI20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getrI40());
						stri40 += loadingSummaryMasterDetails.get(i).getrI40();
						tri40 += loadingSummaryMasterDetails.get(i).getrI40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotal20());
						stTotal20 += loadingSummaryMasterDetails.get(i).getTotal20();
						tTotal20 += loadingSummaryMasterDetails.get(i).getTotal20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotal40());
						sTotal40 += loadingSummaryMasterDetails.get(i).getTotal40();
						tTotal40 += loadingSummaryMasterDetails.get(i).getTotal40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotalTues());
						stTotal += loadingSummaryMasterDetails.get(i).getTotalTues();
						tTotal += loadingSummaryMasterDetails.get(i).getTotalTues();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getWeight());
						stweight += loadingSummaryMasterDetails.get(i).getWeight();
						tWeight += loadingSummaryMasterDetails.get(i).getWeight();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getmH40());
						stMH40 += loadingSummaryMasterDetails.get(i).getmH40();
						tMH40 += loadingSummaryMasterDetails.get(i).getmH40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getDH40());
						stDH40 += loadingSummaryMasterDetails.get(i).getDH40();
						tDH40 += loadingSummaryMasterDetails.get(i).getDH40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getrH40());
						stRH40 += loadingSummaryMasterDetails.get(i).getrH40();
						tRH40 += loadingSummaryMasterDetails.get(i).getrH40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getdI20());
						stDI20 += loadingSummaryMasterDetails.get(i).getdI20();
						tDI20 += loadingSummaryMasterDetails.get(i).getdI20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getdI40());
						stDI40 += loadingSummaryMasterDetails.get(i).getdI40();
						tDI40 += loadingSummaryMasterDetails.get(i).getdI40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getmI20());
						stMI20 += loadingSummaryMasterDetails.get(i).getmI20();
						tMI20 += loadingSummaryMasterDetails.get(i).getmI20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getmI40());
						stMI40 += loadingSummaryMasterDetails.get(i).getmI40();
						tMI40 += loadingSummaryMasterDetails.get(i).getmI40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi20());
						stFLEXI += loadingSummaryMasterDetails.get(i).getFlexi20();
						tFLEXI += loadingSummaryMasterDetails.get(i).getFlexi20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi40());
						stFLEXI40 += loadingSummaryMasterDetails.get(i).getFlexi40();
						tFLEXI40 += loadingSummaryMasterDetails.get(i).getFlexi40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getIm20());
						stIm51 += loadingSummaryMasterDetails.get(i).getIm20();
						tIm51 += stIm51;

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getIm40());
						stIm40 += loadingSummaryMasterDetails.get(i).getIm40();
						tIm40 += stIm40;

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOogslotLoss());
						stoogslotLoss += loadingSummaryMasterDetails.get(i).getOogslotLoss();
						toogslotLoss += loadingSummaryMasterDetails.get(i).getOogslotLoss();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getREMARKS());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getExvoyage());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getSpecial());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getBillingTerms());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotalEmpty());
						stTotalempty += loadingSummaryMasterDetails.get(i).getTotalEmpty();
						tTotalempty += loadingSummaryMasterDetails.get(i).getTotalEmpty();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotalRefer());
						stTotalRefer += loadingSummaryMasterDetails.get(i).getTotalRefer();
						tTotalRefer += loadingSummaryMasterDetails.get(i).getTotalRefer();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotaloogSlot());
						stTotOogslot += loadingSummaryMasterDetails.get(i).getTotaloogSlot();
						tTotOOgslot += loadingSummaryMasterDetails.get(i).getTotaloogSlot();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotalEmptyMoves());
						stTEM += loadingSummaryMasterDetails.get(i).getTotalEmptyMoves();
						tTEM += loadingSummaryMasterDetails.get(i).getTotalEmptyMoves();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotalLadenMoves());
						stTLM += loadingSummaryMasterDetails.get(i).getTotalLadenMoves();
						tTLM += loadingSummaryMasterDetails.get(i).getTotalLadenMoves();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotalMoves());
						stTotMoves += loadingSummaryMasterDetails.get(i).getTotalMoves();
						tTotMoves += loadingSummaryMasterDetails.get(i).getTotalMoves();

						rCount = rCount + 1;
					} else {

						Row row2 =sheet1.createRow((short) rCount);
						count = 1;
						Cell cell2 = row2.createCell(count++);
						sheet1.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 5));
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue("Sub Total For " + loadingSummaryMasterDetails.get(i - 1).getPod());

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stm20);
						stm20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stm40);
						stm40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue(stm45);
						stm45 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std20);
						std20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std40);
						std40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std45);
						std45 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(str20);
						str20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(str40);
						str40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoog20);
						stoog20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoog40);
						stoog40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stri20);
						stri20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stri40);
						stri40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotal20);
						stTotal20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(sTotal40);
						sTotal40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotal);
						stTotal = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stweight);
						stweight = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMH40);
						stMH40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDH40);
						stDH40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stRH40);
						stRH40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDI20);
						stDI20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDI40);
						stDI40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMI20);
						stMI20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMI40);
						stMI40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stFLEXI);
						stFLEXI = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stFLEXI40);
						stFLEXI40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stIm51);
						stIm51 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stIm40);
						stIm40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoogslotLoss);
						stoogslotLoss = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotalempty);
						stTotalempty = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotalRefer);
						stTotalRefer = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotOogslot);
						stTotOogslot = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTEM);
						stTEM = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTLM);
						stTLM = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotMoves);
						stTotMoves = 0;

						rCount = rCount + 1;

						Row row3 = sheet1.createRow((short) rCount);
						count = 0;
						
						Cell cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getVoyage());
						
						cell3  = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getPol());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getPod());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getFpod());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getMloName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getSlotName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getSubSlot());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getM20());
						stm20 += loadingSummaryMasterDetails.get(i).getM20();
						tm20 += stm20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getM40());
						stm40 += loadingSummaryMasterDetails.get(i).getM40();
						tm40 += stm40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getM45());
						stm45 += loadingSummaryMasterDetails.get(i).getM45();
						tm45 += stm45;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getD20());
						std20 += loadingSummaryMasterDetails.get(i).getD20();
						td20 += std20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getD40());
						std40 += loadingSummaryMasterDetails.get(i).getD40();
						td40 += std40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getD45());
						std45 += loadingSummaryMasterDetails.get(i).getD45();
						td45 += std45;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getR20());
						str20 += loadingSummaryMasterDetails.get(i).getR20();
						tr20 += str20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getR40());
						str40 += loadingSummaryMasterDetails.get(i).getR40();
						tr40 += str40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOOG20());
						stoog20 += loadingSummaryMasterDetails.get(i).getOOG20();
						toog20 += stoog20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOOG40());
						stoog40 += loadingSummaryMasterDetails.get(i).getOOG40();
						toog40 += stoog40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getrI20());
						stri20 += loadingSummaryMasterDetails.get(i).getrI20();
						tri20 += stri20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getrI40());
						stri40 += loadingSummaryMasterDetails.get(i).getrI40();
						tri40 += stri40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotal20());
						stTotal20 += loadingSummaryMasterDetails.get(i).getTotal20();
						tTotal20 += stTotal20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotal40());
						sTotal40 += loadingSummaryMasterDetails.get(i).getTotal40();
						tTotal40 += sTotal40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotalTues());
						stTotal += loadingSummaryMasterDetails.get(i).getTotalTues();
						tTotal += stTotal;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getWeight());
						stweight += loadingSummaryMasterDetails.get(i).getWeight();
						tWeight += stweight;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getmH40());
						stMH40 += loadingSummaryMasterDetails.get(i).getmH40();
						tMH40 += stMH40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getDH40());
						stDH40 += loadingSummaryMasterDetails.get(i).getDH40();
						tDH40 += stDH40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getrH40());
						stRH40 += loadingSummaryMasterDetails.get(i).getrH40();
						tRH40 += stRH40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getdI20());
						stDI20 += loadingSummaryMasterDetails.get(i).getdI20();
						tDI20 += stDI20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getdI40());
						stDI40 += loadingSummaryMasterDetails.get(i).getdI40();
						tDI40 += stDI40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getmI20());
						stMI20 += loadingSummaryMasterDetails.get(i).getmI20();
						tMI20 += stMI20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getmI40());
						stMI40 += loadingSummaryMasterDetails.get(i).getmI40();
						tMI40 += stMI40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi20());
						stFLEXI += loadingSummaryMasterDetails.get(i).getFlexi20();
						tFLEXI += stFLEXI;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi40());
						stFLEXI40 += loadingSummaryMasterDetails.get(i).getFlexi40();
						tFLEXI40 += stFLEXI40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getIm20());
						stIm51 += loadingSummaryMasterDetails.get(i).getIm20();
						tIm51 += stIm51;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getIm40());
						stIm40 += loadingSummaryMasterDetails.get(i).getIm40();
						tIm40 += stIm40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOogslotLoss());
						stoogslotLoss += loadingSummaryMasterDetails.get(i).getOogslotLoss();
						toogslotLoss += stoogslotLoss;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getREMARKS());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getExvoyage());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getSpecial());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getBillingTerms());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotalEmpty());
						stTotalempty += loadingSummaryMasterDetails.get(i).getTotalEmpty();
						tTotalempty += stTotalempty;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotalRefer());
						stTotalRefer += loadingSummaryMasterDetails.get(i).getTotalRefer();
						tTotalRefer += stTotalRefer;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotaloogSlot());
						stTotOogslot += loadingSummaryMasterDetails.get(i).getTotaloogSlot();
						tTotOOgslot += stTotOogslot;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotalEmptyMoves());
						stTEM += loadingSummaryMasterDetails.get(i).getTotalEmptyMoves();
						tTEM += stTEM;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotalLadenMoves());
						stTLM += loadingSummaryMasterDetails.get(i).getTotalLadenMoves();
						tTLM += stTLM;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotalMoves());
						stTotMoves += loadingSummaryMasterDetails.get(i).getTotalMoves();
						tTotMoves += stTotMoves;

						rCount = rCount + 1;
					}

				}

				if (i == loadingSummaryMasterDetails.size() - 1) {

					Row row4 = sheet1.createRow((short) rCount);
					count = 1;
					Cell cell4 = row4.createCell(count++);
					sheet1.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 5));
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue("Sub Total For " + loadingSummaryMasterDetails.get(i).getPod());

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stm20);
					stm20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stm40);
					stm40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue(stm45);
					stm45 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std20);
					std20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std40);
					std40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std45);
					std45 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(str20);
					str20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(str40);
					str40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoog20);
					stoog20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoog40);
					stoog40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stri20);
					stri20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stri40);
					stri40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotal20);
					stTotal20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(sTotal40);
					sTotal40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotal);
					stTotal = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stweight);
					stweight = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMH40);
					stMH40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDH40);
					stDH40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stRH40);
					stRH40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDI20);
					stDI20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDI40);
					stDI40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMI20);
					stMI20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMI40);
					stMI40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stFLEXI);
					stFLEXI = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stFLEXI40);
					stFLEXI40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stIm51);
					stIm51 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stIm40);
					stIm40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoogslotLoss);
					stoogslotLoss = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotalempty);
					stTotalempty = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotalRefer);
					stTotalRefer = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotOogslot);
					stTotOogslot = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTEM);
					stTEM = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTLM);
					stTLM = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotMoves);
					stTotMoves = 0;

					rCount = rCount + 1;

					Row row5 = sheet1.createRow((short) rCount);
					count = 1;
					Cell cell5 = row5.createCell(count++);
					sheet1.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 5));
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue("Grand  Total ");

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tm20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tm40);

					cell5 = row5.createCell(count++);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue(tm45);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td45);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tr20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tr40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toog20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toog40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tri20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tri40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tWeight);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tRH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDI20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDI40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMI20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMI40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tFLEXI);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tFLEXI40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tIm51);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tIm40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toogslotLoss);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotalempty);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotalRefer);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotOOgslot);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTEM);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTLM);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotMoves);

					globalGrandTotal = rCount + 2;
				}

			}
		 
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	private void setExcelSubHeader(Sheet sheet1, CellStyle styledisp) {
		try {

			Row row = sheet1.createRow((short) 0);
			row.setHeight((short) 700);
			styledisp.setWrapText(true);
			for (int i = 0; i < 40; i++) {
				sheet1.autoSizeColumn(i);
			}
			int count = 0;
			
			Cell cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("VOYAGE");
			
			 cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("POL");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("POD");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("FPOD");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("MLO");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("SLOT A/C");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("SUB SLOT");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("M20");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("M40");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("M45");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("D20");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("D40");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("D45");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("R20");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("R40");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("OOG20");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("OOG40");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("RI20");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("RI40");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("20'S");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("40'S");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("TOTAL TEUS");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("WEIGHT");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("MH40");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("DH40");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("RH40");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("DI20");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("DI40");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("MI20");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("MI40");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("FLEXI-20");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("FLEXI-40");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("IM51-20");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("IM51-40");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("OOG SL");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("REMARKS");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("EX VOYAGE");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("SPECIAL");
			
			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("BILLING TERMS");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("TOTAL EMPTY");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("TOTAL REFER");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("TOTAL OOGSLOT");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("TOTAL EMPTY MOVES");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("TOTAL LADEN MOVES");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("TOTAL MOVES");

			count = 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	 
	

}
