package com.feedertech.operations.loading.transSummary;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;
import java.util.Map;

import org.springframework.security.core.context.SecurityContextHolder;

import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.transDischargeLoad.TransDischargeLoadDtlBean;

public class TransModuleMailFormat {

	public static String convertExcepToString(Exception e) {

		StringWriter sw = new StringWriter();
		PrintWriter pw = new PrintWriter(sw);
		e.printStackTrace(pw);
		
		return sw.toString();
	}
	public static boolean sendTariff(String subject,String screen ) {
		boolean result = false;
		try {
			Email email = new Email();

			String toAdd = "appsupport@marsaocean.com";

			if (!checkData(toAdd).isEmpty() && checkData(toAdd).indexOf(",") != -1) {
				toAdd = toAdd;
			}
			System.out.println(toAdd);
			String[] to = toAdd.split(",");

			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			String[] bccMail = { "support@paragondynamics.in" };
			email.setBccEmailAddress(bccMail);
			email.setSubject(subject);
			email.setBodyHtml(screen);

			if (!"".equals(from) && !"".equals(toAdd)) {
				MailUtility.sendMail(email, "");
			}
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		return result;
	}
	public static boolean sendMail(String mail, String values) {
		boolean result = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			
			
			Email email = new Email();

			String toAdd = mail+","+userDetails.getEmail();

			if (!checkData(toAdd).isEmpty() && checkData(toAdd).indexOf(",") != -1) {
				toAdd = toAdd;
			}
			String[] to = toAdd.split(",");

			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);

			email.setSubject("TRANSHIPMENT UNITS CONNECTION VESSEL NOTIFICATION");
			email.setBodyHtml(values);
			String[] bccMail = { "support@paragondynamics.in" };
			email.setBccEmailAddress(bccMail);
			
			if (!"".equals(from) && !"".equals(toAdd)) {
				new Thread(new Runnable() {
					@Override
					public void run() {
						try {
							Thread.sleep(1000);
							MailUtility.sendMail(email, "");
						} catch (Exception e) {
							e.printStackTrace();
						}
					}
				}).start();
				
			}
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		return result;
	}
	
	public static boolean unassignsendMail(String mail, String values) {
		boolean result = false;
		try {
			Email email = new Email();

			String toAdd = mail;

			if (!checkData(toAdd).isEmpty() && checkData(toAdd).indexOf(",") != -1) {
				toAdd = toAdd;
			}
			String[] to = toAdd.split(",");
			System.out.println(mail+"----mail---");

			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);

			email.setSubject("TRANSHIPMENT UNITS UN ASSIGNED NOTIFICATION");
			email.setBodyHtml(values);
			//String[] ccEmailAddress = {"sherry@paragondynamics.in"};
			//email.setCcEmailAddress(ccEmailAddress);
			String[] bccMail = { "support@paragondynamics.in","marsafeeders@gmail.com" };
			email.setBccEmailAddress(bccMail);
			if (!"".equals(from) && !"".equals(toAdd)) {
				MailUtility.sendMail(email, "");
			}
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		return result;
	}
	public static boolean sendMail(String mail, String values,String subject) {
		boolean result = false;
		try {
			Email email = new Email();

			String toAdd = mail;

			if (!checkData(toAdd).isEmpty() && checkData(toAdd).indexOf(",") != -1) {
				toAdd = toAdd;
			}
			String[] to = toAdd.split(",");
			System.out.println(mail+"----mail---");

			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);

			email.setSubject(subject);
			email.setBodyHtml(values);
			String[] bccMail = { "support@paragondynamics.in" };
			email.setBccEmailAddress(bccMail);
			if (!"".equals(from) && !"".equals(toAdd)) {
				MailUtility.sendMail(email, "");
			}
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		return result;
	}
	public static boolean sendMailOOG(String mail, String values) {
		boolean result = false;
		try {
			Email email = new Email();

			String toAdd = mail;

			if (!checkData(toAdd).isEmpty() && checkData(toAdd).indexOf(",") != -1) {
				toAdd = toAdd;
			}
			String[] to = toAdd.split(",");

			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);

			email.setSubject("OOG APPROVAL");
			email.setBodyHtml(values);

			if (!"".equals(from) && !"".equals(toAdd)) {
				MailUtility.sendMail(email, "");
			}
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		return result;
	}
	
	public static boolean sendMail1(String mail, String values) {
		boolean result = false;
		try {
			Email email = new Email();

			String toAdd = mail;

			if (!checkData(toAdd).isEmpty() && checkData(toAdd).indexOf(",") != -1) {
				toAdd = toAdd;
			}
			String[] to = toAdd.split(",");

			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);

			email.setSubject("DG APPROVAL");
			email.setBodyHtml(values);

			if (!"".equals(from) && !"".equals(toAdd)) {
				MailUtility.sendMail(email, "");
			}
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		return result;
	}

	public static boolean sendErrorMail(String values) {
		boolean result = false;
		try {
			Email email = new Email();
			StringBuffer sb = new StringBuffer();
			sb.append("<html><body>");
			sb.append("<div>Hi,</div><br>");
			sb.append("<div style=\"width:100%;color:red;font-size: 35px;text-align: center;\">"+values+"</div></body></html>");
			
			String toAdd = "support@paragondynamics.in, marsafeeders@gmail.com";
			String[] to = toAdd.split(",");

			String from = "appsupport@marsaocean.com";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);

			email.setSubject("TBL COSTING SCHEDULER - FIND ERROR");
			email.setBodyHtml(sb.toString());

			if (!"".equals(from) && !"".equals(toAdd)) {
				MailUtility.sendMail(email, "");
			}
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		return result;
	}
	public static boolean sendErrorMailCRR(String values) {
		boolean result = false;
		try {
//			Email email = new Email();
//			StringBuffer sb = new StringBuffer();
//			sb.append("<html><body>");
//			sb.append("<div>Hi,</div><br>");
//			sb.append("<div style=\"width:100%;color:red;font-size: 35px;text-align: center;\">"+values+"</div></body></html>");
//			
//			String toAdd = "support@paragondynamics.in, marsafeeders@gmail.com";
//			String[] to = toAdd.split(",");
//
//			String from = "appsupport@marsaocean.com";
//			email.setFromEmailAddress(from);
//			email.setToEmailAddress(to);
//
//			email.setSubject("CUSTOMER RATE REQUEST - FIND ERROR");
//			email.setBodyHtml(sb.toString());
//
//			if (!"".equals(from) && !"".equals(toAdd)) {
//				MailUtility.sendMail(email, "");
//			}
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		return result;
	}

	public static String generateTransSummaryForMail(TransSummaryBean bean, List<Map<String, Object>> rowdb) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = userDetails.getUsername();
		String userId = userDetails.getUserId();
		StringBuffer sb = new StringBuffer();
		try {
			String desport = "";
			String originport = "";

			sb.append("<html><body>");
			int i = 0;
			for (Map rows : rowdb) {
				if (i == 0) {

					String agentvoyage = checkData(String.valueOf(rows.get("AGENT_VOYAGE_NUMBER")));
					if (agentvoyage.indexOf("-") != -1) {
						String arr[] = agentvoyage.split("-");
						agentvoyage = arr[1];
					}

					String curragentvoyage = checkData(String.valueOf(rows.get("CURR_VOYAGE")));
					String currenctvessel = "";
					currenctvessel = checkData(String.valueOf(rows.get("CURR_VESSEL_NAME")));
					if (curragentvoyage.indexOf("-") != -1) {
						String arr[] = curragentvoyage.split("-");
						curragentvoyage = arr[1];
						if (currenctvessel.isEmpty()) {
							currenctvessel = arr[0];
						}

					}

					desport = checkData(String.valueOf(rows.get("DISTINATION_PORT")));
					originport = checkData(String.valueOf(rows.get("ORIGIN_PORT")));

					sb.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><u>ARRIVAL VESSEL(1st LEG)</u></td>" + "<td align='center' ><u>T/S PORT</u></td>"
							+ "<td align='center' ><u>CONNECTION VESSEL(2nd LEG)</u></td></tr>" + "<tr><td align='center' ><b>ROTATION:</b>"
							+ checkData(String.valueOf(rows.get("ROTATION_NUMBER")))
							+ "</td>"
							+ "<td align='center' rowspan=7><b>JEBEL ALI(AEJEA)</b></td>"
							+ "<td align='center' ><b>ROTATION:</b>"
							+ checkData(String.valueOf(rows.get("ROTATION_NO")))
							+ "</td></tr>"
							+ "</tr>"
							+ "<tr><td align='center' ><b>VESSEL:</b>"
							+ ""
							+ checkData(String.valueOf(rows.get("VESSEL_NAME")))
							+ "</td>"
							+ "<td align='center' ><b>VESSEL:</b>"
							+ currenctvessel
							+ "</td></tr>"
							+ "<tr><td align='center' ><b>VOY:</b>"
							+ ""
							+ agentvoyage
							+ "</td>"
							+ "<td align='center' ><b>VOY:</b>"
							+ curragentvoyage
							+ "</td></tr>"
							+ "<tr><td align='center' ><b>POL:</b>"
							+ ""
							+ checkData(String.valueOf(rows.get("INBOUND_POL")))
							+ "</td>"

							+ "<td align='center' ><b>POL:</b>"
							+ checkData(String.valueOf(rows.get("INBOUND_POD")))
							+ "</td></tr>"
							+ "<tr><td align='center' ><b>POD:</b>"
							+ "" + checkData(String.valueOf(rows.get("INBOUND_POD"))) + "</td>"

							+ "<td align='center' ><b>POD:</b>" + checkData(String.valueOf(rows.get("OUTBOUND_POD"))) + "</td></tr>" 
							+ "<tr><td align='center' ><b>ETA:</b>"
							+ "" + checkData(String.valueOf(rows.get("INBOUND_ETA"))) + "</td>"

							+ "<td align='center' ><b>ETA:</b>" + checkData(String.valueOf(rows.get("OUTBOUND_ETA"))) + "</td></tr>"
							+ "<tr><td align='center' ><b>ETD:</b>"
							+ "" + checkData(String.valueOf(rows.get("INBOUND_ETD"))) + "</td>"

							+ "<td align='center' ><b>ETD:</b>" + checkData(String.valueOf(rows.get("OUTBOUND_ETD"))) + "</td></tr>" + "</TABLE><br> ");

					i++;
				}
			}

			sb.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: yellow;'>"
					+ "<TD align='center' width='5%' height='22' >" + "<FONT face=Verdana size=2><b>MLO</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>CONTAINER NO</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>CHECK DIGIT</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>ISO CODE</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>DESIGNATION</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>SEAL NO</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>ORIGIN NO</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>LOAD PORT</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>DESTINATION PORT</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>TOTAL WEIGHT</b></font></TD> "
					+ " <TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>AGENT NAME</b></font></TD> "
					+ " <TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CONTACT</b></font></TD> "
					+ " <TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>AGENT EMAIL</b></font></TD>"
					+ " </tr>");

			for (Map rows : rowdb) {

				sb.append("<TR>" + "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("MLO"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("CONTAINER_NO"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("CHECK_DIGIT"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("ISO_CODE"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("DESIGNATION"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("SEAL_NO"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("ORIGIN_PORT"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("LOAD_PORT"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("DISTINATION_PORT"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("TOTAL_WEIGHT"))) + "</TD> "
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("agent_name"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("contact"))) + "</TD> "
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("agent_email"))) + "</TD>"
						+ "</tr>");
			}
			sb.append("</table>");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("<br>");

			sb.append("<b><u>IMPORTANT NOTE</u></b>");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("1.PLEASE NOTE THE CONNECTION VESSEL DETAILS ABOVE.");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("2.CONNECTION VESSEL MAY CHANGE SUBJECT TO 1ST LEG VESSEL, 2ND LEG VESSEL ARRIVAL TO T/S PORT & PHYSICAL LANDING OF CONTAINER AT T/S PORT TO CONNECT");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("3. WE WILL TRY OUR BEST TO CONNECT THE UNITS ON FIRST AVAILABLE VESSEL");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("4.AGENTS ARE REQUESTED TO ADVICE CUSTOMER ACCORDINGLY ONCE CONNECTION DETAILS ARE RECEIVED.");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("5.ALSO REQUEST CUSTOMER TO LIAISE WITH POL/POD AGENT FOR CARGO ARRIVAL NOTICE");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("6.IF ANY CHANGES IN CONNECTION VESSEL REVISED ALERT WILL BE SENT ACCORDINGLY");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("7.Marsa Ocean IS NOT LIABLE FOR ANY CLAIMS IF CONNECTION OF CARGO IS DELAYED DUE TO OPERATIONAL REASONS / ACT OF GOD / UNFORESEEN CIRCUMSTANCES / CONDITION BEYOND THE CONTROL OF VESSEL OPERATOR");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("BEST REGARDS,");
			sb.append("<br>");
			sb.append(userId+"-"+username+",");
			sb.append("<br>");
			/*sb.append("TRANSHIPMENT DESK,");
			sb.append("<br>");*/
			sb.append("Marsa Liner Shipping LLC.,");
		 
			sb.append("<br>");
			sb.append("<br>");
			sb.append("<br>");

			sb.append("THIS IS SYSTEM GENERATED AUTO MAIL …");
			sb.append("<br>");

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

		return sb.toString();

	}

	public static String generateTransSummaryForMail(List<Map<String, Object>> rowdb) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = userDetails.getUsername();
		String userId = userDetails.getUserId();
		StringBuffer sb = new StringBuffer();
		try {
			String desport = "";
			String originport = "";

			sb.append("<html><body>");
			int i = 0;
			for (Map rows : rowdb) {
				if (i == 0) {

					String agentvoyage = checkData(String.valueOf(rows.get("AGENT_VOYAGE_NUMBER")));
					if (agentvoyage.indexOf("-") != -1) {
						String arr[] = agentvoyage.split("-");
						agentvoyage = arr[1];
					}

					String curragentvoyage = checkData(String.valueOf(rows.get("CURR_VOYAGE")));
					String currenctvessel = "";
					currenctvessel = checkData(String.valueOf(rows.get("CURR_VESSEL_NAME")));
					if (curragentvoyage.indexOf("-") != -1) {
						String arr[] = curragentvoyage.split("-");
						curragentvoyage = arr[1];
						if (currenctvessel.isEmpty()) {
							currenctvessel = arr[0];
						}

					}

					desport = checkData(String.valueOf(rows.get("DISTINATION_PORT")));
					originport = checkData(String.valueOf(rows.get("ORIGIN_PORT")));

					sb.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><u>ARRIVAL VESSEL(1st LEG)</u></td>" + "<td align='center' ><u>T/S PORT</u></td>"
							+ "<td align='center' ><u>CONNECTION VESSEL(2nd LEG)</u></td></tr>" + ""
									+ "<tr>"
									+ "<td align='center' ><b>ROTATION:</b>"
							+ checkData(String.valueOf(rows.get("ROTATION_NUMBER")))
							+ "</td>"
							+ "<td align='center' rowspan=7><b>JEBEL ALI(AEJEA)</b></td>"
							+ "<td align='center' ><b>ROTATION:</b>"
							+ checkData(String.valueOf(rows.get("ROTATION_NO")))
							+ "</td></tr>"
							+ "</tr>"
							+ "<tr><td align='center' ><b>VESSEL:</b>"
							+ ""
							+ checkData(String.valueOf(rows.get("VESSEL_NAME")))
							+ "</td>"
							+ "<td align='center' ><b>VESSEL:</b>"
							+ currenctvessel
							+ "</td></tr>"
							+ "<tr><td align='center' ><b>VOY:</b>"
							+ ""
							+ agentvoyage
							+ "</td>"
							+ "<td align='center' ><b>VOY:</b>"
							+ curragentvoyage
							+ "</td></tr>"
							+ "<tr><td align='center' ><b>POL:</b>"
							+ ""
							+ checkData(String.valueOf(rows.get("INBOUND_POL")))
							+ "</td>"

							+ "<td align='center' ><b>POL:</b>"
							+ checkData(String.valueOf(rows.get("OUTBOUND_POL")))
							+ "</td></tr>"
							+ "<tr><td align='center' ><b>POD:</b>"
							+ "" + checkData(String.valueOf(rows.get("INBOUND_POD"))) + "</td>"

							+ "<td align='center' ><b>POD:</b>" + checkData(String.valueOf(rows.get("OUTBOUND_POD"))) + "</td></tr>" 
							+ "<tr><td align='center' ><b>ETA:</b>"
							+ "" + checkData(String.valueOf(rows.get("INBOUND_ETA"))) + "</td>"

							+ "<td align='center' ><b>ETA:</b>" + checkData(String.valueOf(rows.get("OUTBOUND_ETA"))) + "</td></tr>"
							+ "<tr><td align='center' ><b>ETD:</b>"
							+ "" + checkData(String.valueOf(rows.get("INBOUND_ETD"))) + "</td>"

							+ "<td align='center' ><b>ETD:</b>" + checkData(String.valueOf(rows.get("OUTBOUND_ETD"))) + "</td></tr>" + "</TABLE><br> ");

					/*sb.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> " + "<tr>	" + "<td align='center' ><b>ETD:</b>"
							+ checkData(String.valueOf(rows.get("ETDDATE"))) + "</td>" + "<td align='center' ><b>ETA:</b>" + checkData(String.valueOf(rows.get("ETANEXTPORT")))
							+ "</td></tr>"

							+ "</TABLE><br> ");*/
					i++;
				}
			}

			sb.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: yellow;'>"
					+ "<TD align='center' width='5%' height='22' >" + "<FONT face=Verdana size=2><b>MLO</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>CONTAINER NO</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>CHECK DIGIT</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>ISO CODE</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>DESIGNATION</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>SEAL NO</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>ORIGIN NO</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>LOAD PORT</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>DESTINATION PORT</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>TOTAL WEIGHT</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>AGENT NAME</b></font></TD> "
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CONTACT</b></font></TD> "
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>AGENT EMAIL</b></font></TD></tr>");

			for (Map rows : rowdb) {

				sb.append("<TR>" + "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("MLO"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("CONTAINER_NO"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("CHECK_DIGIT"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("ISO_CODE"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("DESIGNATION"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("SEAL_NO"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("ORIGIN_PORT"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("LOAD_PORT"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("DISTINATION_PORT"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("TOTAL_WEIGHT"))) + "</TD>"
						+ "  <TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("agent_name"))) + "</TD>"
						+ " <TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("contact"))) + "</TD>"
						+ " <TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("agent_email"))) + "</TD>"
						+ "</tr>");
			}
			sb.append("</table>");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("<br>");

			sb.append("<b><u>IMPORTANT NOTE</u></b>");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("1.PLEASE NOTE THE CONNECTION VESSEL DETAILS ABOVE.");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("2.CONNECTION VESSEL MAY CHANGE SUBJECT TO 1ST LEG VESSEL, 2ND LEG VESSEL ARRIVAL TO T/S PORT & PHYSICAL LANDING OF CONTAINER AT T/S PORT TO CONNECT");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("3. WE WILL TRY OUR BEST TO CONNECT THE UNITS ON FIRST AVAILABLE VESSEL");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("4.AGENTS ARE REQUESTED TO ADVICE CUSTOMER ACCORDINGLY ONCE CONNECTION DETAILS ARE RECEIVED.");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("5.ALSO REQUEST CUSTOMER TO LIAISE WITH POL/POD AGENT FOR CARGO ARRIVAL NOTICE");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("6.IF ANY CHANGES IN CONNECTION VESSEL REVISED ALERT WILL BE SENT ACCORDINGLY");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("7.Marsa Ocean IS NOT LIABLE FOR ANY CLAIMS IF CONNECTION OF CARGO IS DELAYED DUE TO OPERATIONAL REASONS / ACT OF GOD / UNFORESEEN CIRCUMSTANCES / CONDITION BEYOND THE CONTROL OF VESSEL OPERATOR");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("BEST REGARDS,");
			sb.append("<br>");
			sb.append(userId+"-"+username+",");
			sb.append("<br>");
			/*sb.append("TRANSHIPMENT DESK,");
			sb.append("<br>");*/
			sb.append("Marsa Liner Shipping LLC.,");			
			sb.append("<br>");
			sb.append("<br>");
			sb.append("<br>");

			sb.append("THIS IS SYSTEM GENERATED AUTO MAIL …");
			sb.append("<br>");

		} catch (Exception e) {

			throw e;
		}

		return sb.toString();

	}
	
	public static String generateTransSummaryForMailNonTBL(List<Map<String, Object>> rowdb) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String username = userDetails.getUsername();
		String userId = userDetails.getUserId();
		StringBuffer sb = new StringBuffer();
		try {
			String desport = "";
			String originport = "";

			sb.append("<html><body>");
			int i = 0;
			for (Map rows : rowdb) {
				if (i == 0) {

					String agentvoyage = checkData(String.valueOf(rows.get("AGENT_VOYAGE_NUMBER")));
					if (agentvoyage.indexOf("-") != -1) {
						String arr[] = agentvoyage.split("-");
						agentvoyage = arr[1];
					}

					String curragentvoyage = checkData(String.valueOf(rows.get("CURR_VOYAGE")));
					String currenctvessel = "";
					currenctvessel = checkData(String.valueOf(rows.get("CURR_VESSEL_NAME")));
					if (curragentvoyage.indexOf("-") != -1) {
						String arr[] = curragentvoyage.split("-");
						curragentvoyage = arr[1];
						if (currenctvessel.isEmpty()) {
							currenctvessel = arr[0];
						}

					}

					desport = checkData(String.valueOf(rows.get("DISTINATION_PORT")));
					originport = checkData(String.valueOf(rows.get("ORIGIN_PORT")));

					sb.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><u>ARRIVAL VESSEL </u></td>" + "<td align='center' ><u>T/S PORT</u></td>"
							+ "<td align='center' ><u>CONNECTION VESSEL </u></td></tr>" + "<tr><td align='center' ><b>ROTATION:</b>"
							+ checkData(String.valueOf(rows.get("ROTATION_NUMBER")))
							+ "</td>"
							+ "<td align='center' rowspan=7><b>"+checkData(String.valueOf(rows.get("INBOUND_POD")))+" </b></td>"
							+ "<td align='center' ><b>ROTATION:</b>"
							+ checkData(String.valueOf(rows.get("ROTATION_NO")))
							+ "</td></tr>"
							+ "</tr>"
							+ "<tr><td align='center' ><b>VESSEL:</b>"
							+ ""
							+ checkData(String.valueOf(rows.get("VESSEL_NAME")))
							+ "</td>"
							+ "<td align='center' ><b>VESSEL:</b>"
							+ currenctvessel
							+ "</td></tr>"
							+ "<tr><td align='center' ><b>VOY:</b>"
							+ ""
							+ agentvoyage
							+ "</td>"
							+ "<td align='center' ><b>VOY:</b>"
							+ curragentvoyage
							+ "</td></tr>"
							+ "<tr><td align='center' ><b>POL:</b>"
							+ ""
							+ checkData(String.valueOf(rows.get("INBOUND_POL")))
							+ "</td>"

							+ "<td align='center' ><b>POL:</b>"
							+ checkData(String.valueOf(rows.get("INBOUND_POD")))
							+ "</td></tr>"
							+ "<tr><td align='center' ><b>POD:</b>"
							+ "" + checkData(String.valueOf(rows.get("INBOUND_POD"))) + "</td>"

							+ "<td align='center' ><b>POD:</b>" + checkData(String.valueOf(rows.get("OUTBOUND_POD"))) + "</td></tr>" 
							+ "<tr><td align='center' ><b>ETA:</b>"
							+ "" + checkData(String.valueOf(rows.get("INBOUND_ETA"))) + "</td>"

							+ "<td align='center' ><b>ETA:</b>" + checkData(String.valueOf(rows.get("OUTBOUND_ETA"))) + "</td></tr>"
							+ "<tr><td align='center' ><b>ETD:</b>"
							+ "" + checkData(String.valueOf(rows.get("INBOUND_ETD"))) + "</td>"

							+ "<td align='center' ><b>ETD:</b>" + checkData(String.valueOf(rows.get("OUTBOUND_ETD"))) + "</td></tr>" + "</TABLE><br> ");

					/*sb.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> " + "<tr>	" + "<td align='center' ><b>ETD:</b>"
							+ checkData(String.valueOf(rows.get("ETDDATE"))) + "</td>" + "<td align='center' ><b>ETA:</b>" + checkData(String.valueOf(rows.get("ETANEXTPORT")))
							+ "</td></tr>"

							+ "</TABLE><br> ");*/
					i++;
				}
			}

			sb.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: yellow;'>"
					+ "<TD align='center' width='5%' height='22' >" + "<FONT face=Verdana size=2><b>MLO</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>CONTAINER NO</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>CHECK DIGIT</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>ISO CODE</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>DESIGNATION</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>SEAL NO</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>ORIGIN NO</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>LOAD PORT</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>DESTINATION PORT</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>TOTAL WEIGHT</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>AGENT NAME</b></font></TD> "
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>CONTACT</b></font></TD> "
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>AGENT EMAIL</b></font></TD></tr>");

			for (Map rows : rowdb) {

				sb.append("<TR>" + "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("MLO"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("CONTAINER_NO"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("CHECK_DIGIT"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("ISO_CODE"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("DESIGNATION"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("SEAL_NO"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("ORIGIN_PORT"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("LOAD_PORT"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("DISTINATION_PORT"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("TOTAL_WEIGHT"))) + "</TD>"
						+ "  <TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("agent_name"))) + "</TD>"
						+ " <TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("contact"))) + "</TD>"
						+ " <TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(rows.get("agent_email"))) + "</TD>"
						+ "</tr>");
			}
			sb.append("</table>");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("<br>");

			sb.append("<b><u>IMPORTANT NOTE</u></b>");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("1.PLEASE NOTE THE CONNECTION VESSEL DETAILS ABOVE.");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("2.CONNECTION VESSEL MAY CHANGE SUBJECT TO 1ST LEG VESSEL, 2ND LEG VESSEL ARRIVAL TO T/S PORT & PHYSICAL LANDING OF CONTAINER AT T/S PORT TO CONNECT");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("3. WE WILL TRY OUR BEST TO CONNECT THE UNITS ON FIRST AVAILABLE VESSEL");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("4.AGENTS ARE REQUESTED TO ADVICE CUSTOMER ACCORDINGLY ONCE CONNECTION DETAILS ARE RECEIVED.");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("5.ALSO REQUEST CUSTOMER TO LIAISE WITH POL/POD AGENT FOR CARGO ARRIVAL NOTICE");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("6.IF ANY CHANGES IN CONNECTION VESSEL REVISED ALERT WILL BE SENT ACCORDINGLY");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("7.Marsa Ocean IS NOT LIABLE FOR ANY CLAIMS IF CONNECTION OF CARGO IS DELAYED DUE TO OPERATIONAL REASONS / ACT OF GOD / UNFORESEEN CIRCUMSTANCES / CONDITION BEYOND THE CONTROL OF VESSEL OPERATOR");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("<br>");
			sb.append("BEST REGARDS,");
			sb.append("<br>");
			sb.append(userId+"-"+username+",");
			sb.append("<br>");
			/*sb.append("TRANSHIPMENT DESK,");
			sb.append("<br>");*/
			sb.append("Marsa Liner Shipping LLC.,");			
			sb.append("<br>");
			sb.append("<br>");
			sb.append("<br>");

			sb.append("THIS IS SYSTEM GENERATED AUTO MAIL …");
			sb.append("<br>");

		} catch (Exception e) {

			throw e;
		}

		return sb.toString();

	}

	public static String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}
	public static boolean sendMailFlexitank(String mail, String values) {
		boolean result = false;
		try {
			Email email = new Email();

			String toAdd = mail;

			if (!checkData(toAdd).isEmpty() && checkData(toAdd).indexOf(",") != -1) {
				toAdd = toAdd;
			}
			String[] to = toAdd.split(",");

			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);

			email.setSubject("Flexi-Tank Approval");
			email.setBodyHtml(values);

			if (!"".equals(from) && !"".equals(toAdd)) {
				MailUtility.sendMail(email, "");
			}
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		return result;
	}
	
	
	public static  boolean   sendMailByFpodTransDischarge(String emailId,String fpod,TransDischargeLoadDtlBean listBean,String company) {
		boolean result = false;
		try {
			Email email = new Email();

			String toAdd = emailId;

			if (!checkData(toAdd).isEmpty() && checkData(toAdd).indexOf(",") != -1) {
				toAdd = toAdd;
			}
			String[] to = toAdd.split(",");

			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
 
			
			
			email.setSubject("UPLOAD T/S /"+company+"/"+listBean.getLoad_vessel() + "/"+listBean.getExp_arrive_date());
			StringBuffer sb = new StringBuffer();
			String path1 = "";

			sb.append("<html><body>");
			sb.append(
					"<div style=\"width:100%\">\"TRANSDISCHARGE -FPOD- " +fpod+ "</b></div><br><br>");
			
			sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">SHIPMENT TERM</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">LINE CODE</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">VOYAGE AGENT CODE</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">EX-VESSEL NAME</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">AGENT’S VOYAGE NUMBER</th>"
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">PORT CODE OF DISCHARGE</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">EXPECTED TO ARRIVE DATE</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">EX-VESSEL ROTATION NUMBER</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">LOAD VESSEL NAME (ONLY FOR S/U, FICY)</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">LOAD VESSEL ROTATION NBR (ONLY FOR S/U, FICY)</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">MESSAGE TYPE</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">NO OF INSTALMENT</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">STACK USAGE</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">MLO</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">CONTAINER NO.</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">CHECK DIGIT</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">ISO CODE </th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">DESIGNATION</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">STOWAGE</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">SEAL NO.</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">CONTENT CODE</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">ORIGIN PORT</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">LOAD PORT</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">POT1</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">POT2</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">POT3</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">F DESTINATION PORT</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">Total WEIGHT in Multiple of 100 (Incl Tare Wt)</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">CONSIGNEE</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">CONSIGNEE ADDRESS</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">STACK USAGE TYPE</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">AGENT NAME</th>"	
                    + "</thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getShipment_term()+ "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getLine_code() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getVoyage_agent_code() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getVessel_name()+ "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getAgent_voyage_number() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getPort_code_dis()+ "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getExp_arrive_date() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getRotation_number() + "</td>";
			if(listBean.getLoad_vessel() != null && listBean.getLoad_vessel() != "") {
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getLoad_vessel()+ "</td>";

			}
			else {
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">-</td>";

			}
			if (listBean.getLoad_rotation() != null && listBean.getLoad_rotation() != "") {
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getLoad_rotation() + "</td>";
			}
			else
			{sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" ;
			
			}
			
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getMess_type() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getNo_of_instalment() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getStack_usage() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getMlo()+ "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getContainer_no() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getCheck_digit() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getIso_code() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getDesignation() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getStowage() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getSeal_no()+ "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getCont_code() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getOrigin_port() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getLoad_port() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getPot1() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getPot2() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getPot3() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getDestination_port_iso()+ "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getTotal_weight() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getConsignee_name() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getConsignee_address() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getStackusgtype() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getAgent_name() + "</td>";
			sTrHtml += "</tr> ";
			trTag = trTag + sTrHtml;

			sb.append(trTag);
			sb.append("</tbody>");
			sb.append("</table>");
			
			sb.append("</body>");

			sb.append("</table></body></html>");

			email.setBodyHtml(sb.toString());

			if (!"".equals(from) && !"".equals(toAdd)) {
				MailUtility.sendMail(email, "");
			}
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		return result;
	}

	
	//customerlogin
	public static  boolean   sendMailByFpod(String emailId,String fpod,TransSummaryBean listBean) {
		boolean result = false;
		try {
			Email email = new Email();

			String toAdd = emailId;

			if (!checkData(toAdd).isEmpty() && checkData(toAdd).indexOf(",") != -1) {
				toAdd = toAdd;
			}
			String[] to = toAdd.split(",");

			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
 
			email.setSubject("STACK USAGE  - "+fpod);
			StringBuffer sb = new StringBuffer();
			String path1 = "";

			sb.append("<html><body>");
			sb.append(
					"<div style=\"width:100%\">\"STACK USAGE -FPOD- " +fpod+ "</b></div><br><br>");
			
			sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Customer</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Voyage</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Load Vessel</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">D20</th>"
					+ "<th style=\"padding: 10px; background-color: #42A5F5;\">D40</th>"
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">D45</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">M20</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">M40</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">M45</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">R20</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">R40</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">OOG20</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">OOG40</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">RI20</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">RI40</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">IMC5120</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">IMC5140</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">POL</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">POD</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">FPOD</th>"	
					+ "<th style=\"padding: 10px;   background-color: #42A5F5;\">ETA</th>"	
                    + "</thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getCustomershortname()+ "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getVoyage() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getLoadvessel() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getD20()+ "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getD40() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getD45() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getM20() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getM40() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getM45() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getR20() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getR40() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getOog20() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getOog40() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getRi20() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getRi40() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getImc5120() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getImc5140() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getPol() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getPod() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getPod() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + listBean.getExp_arrive_date() + "</td>";
			sTrHtml += "</tr> ";
			trTag = trTag + sTrHtml;

			sb.append(trTag);
			sb.append("</tbody>");
			sb.append("</table>");
			
			sb.append("</body>");

			sb.append("</table></body></html>");

			email.setBodyHtml(sb.toString());

			if (!"".equals(from) && !"".equals(toAdd)) {
				MailUtility.sendMail(email, "");
			}
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		return result;
	}

}
