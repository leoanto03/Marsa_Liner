
package com.feedertech.finance.invoice.invoicegenerate;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Properties;

import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.Address;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.voyage.scheduleVoyage.ScheduleVoyageResultBean;
import com.feedertech.operations.voyage.scheduleVoyage.ScheduleVoyageServiceImpl;
import com.feedertech.operations.voyage.scheduleVoyage.VoyageScheduleDtlBean;

public class MailUtility {

	public static void sendMailexist(Email email, String path) throws Exception {

////		String host = "smtp.office365.com";
////
////		Properties properties = new Properties();
////		 properties.put("mail.smtp.auth", "true");
////	        properties.put("mail.smtp.host", host);
////	        properties.put("mail.smtp.starttls.enable", "true");
////			properties.put("mail.smtp.ssl.trust", "smtp.office365.com"); 
////			properties.put("mail.smtp.port", "587");
//		// Session session = Session.getInstance(properties);
//
//		String host = "192.168.2.22";
//		String username = "SMTP_Marsa_Apps";
//		String password = "M@r$@pp$mtP26%";
//
//		Properties properties = new Properties();
//
//		properties.put("mail.smtp.host", host);
//		properties.put("mail.smtp.port", "25");
//		properties.put("mail.smtp.auth", "true");
//
//		properties.put("mail.smtp.starttls.enable", "false");
//		properties.put("mail.smtp.ssl.enable", "false");
//		properties.put("mail.smtp.ssl.protocols", "TLSv1.2");	
//		properties.put("mail.smtp.UseDefaultCredentials",false);
//		Session session = Session.getInstance(properties, new javax.mail.Authenticator() {
//			protected javax.mail.PasswordAuthentication getPasswordAuthentication() {
//				return new javax.mail.PasswordAuthentication("SMTP_Marsa_Apps", "M@r$@pp$mtP26%");// "DTL9IEKY3Iw6");
//			}
//		});
//
//		try {
//
//			Transport bus = session.getTransport("smtp");
//			bus.connect("192.168.2.22", "SMTP_Marsa_Apps", "M@r$@pp$mtP26%");
//
//			Message msg = new MimeMessage(session);
////			msg.setFrom(new InternetAddress(email.getFromEmailAddress()));
//			
//			String fromEmail = email.getFromEmailAddress();
//
//			if (fromEmail == null || fromEmail.trim().isEmpty()) {
//			    fromEmail = "appinfo@marsaocean.com";
//			}
//
//			msg.setFrom(new InternetAddress(fromEmail));
//
//			// ----------------------------
//			// TO ADDRESS
//			// ----------------------------
//			int n = email.getToEmailAddress().length;
//			int m = 0;
//
//			InternetAddress[] addressTemp = new InternetAddress[n];
//
//			for (int i = 0; i < n; i++) {
//				if (!email.getToEmailAddress()[i].isEmpty()) {
//					addressTemp[m] = new InternetAddress(email.getToEmailAddress()[i]);
//					m++;
//				}
//			}
//
//			InternetAddress[] address = new InternetAddress[m];
//			for (int i = 0; i < n; i++) {
//				if (addressTemp[i] != null) {
//					address[i] = addressTemp[i];
//				}
//			}
//
////		    InternetAddress[] address = {
////				    new InternetAddress("marsafeeders@gmail.com"),
////				    new InternetAddress("kesavan@paragondynamics.in")
////				};
//
//			msg.setRecipients(Message.RecipientType.TO, address);
//
//			// ----------------------------
//			// CC ADDRESS
//			// ----------------------------
//			if (email.getCcEmailAddress() != null) {
//
//				int ccCount = email.getCcEmailAddress().length;
//				InternetAddress[] ccAddress = new InternetAddress[ccCount];
//
//				for (int i = 0; i < ccCount; i++) {
//					ccAddress[i] = new InternetAddress(email.getCcEmailAddress()[i]);
//				}
//				InternetAddress[] ccaddress = { new InternetAddress("marsafeeders@gmail.com"),
//						new InternetAddress("kesavan@paragondynamics.in") };
//				msg.setRecipients(Message.RecipientType.CC, ccaddress);
//
//				msg.setRecipients(Message.RecipientType.CC, ccAddress);
//			}
//
//			// ----------------------------
//			// BCC ADDRESS
//			// ----------------------------
//			if (email.getBccEmailAddress() != null) {
//
//				int bccCount = email.getBccEmailAddress().length + 1;
//				InternetAddress[] bccAddress = new InternetAddress[bccCount];
//
//				for (int i = 0; i < bccCount - 1; i++) {
//					bccAddress[i] = new InternetAddress(email.getBccEmailAddress()[i]);
//				}
//
//				bccAddress[bccCount - 1] = new InternetAddress("marsafeeders@gmail.com");
//
//				InternetAddress[] ccaddress = { new InternetAddress("marsafeeders@gmail.com"),
//						new InternetAddress("kesavan@paragondynamics.in") };
//				msg.setRecipients(Message.RecipientType.CC, ccaddress);
//
//				msg.setRecipients(Message.RecipientType.BCC, bccAddress);
//
//			} else {
//
//				InternetAddress[] bccAddress = new InternetAddress[1];
//				bccAddress[0] = new InternetAddress("marsafeeders@gmail.com");
//				InternetAddress[] ccaddress = { new InternetAddress("marsafeeders@gmail.com"),
//						new InternetAddress("kesavan@paragondynamics.in") };
//				msg.setRecipients(Message.RecipientType.CC, ccaddress);
//
//				msg.setRecipients(Message.RecipientType.BCC, bccAddress);
//			}
//
//			// ----------------------------
//			// SUBJECT + DATE
//			// ----------------------------
//			msg.setSubject(email.getSubject());
//			msg.setSentDate(new Date());
//
//			// ----------------------------
//			// CONTENT HANDLING
//			// ----------------------------
//			if (!"".equals(path) && email.getBodyHtml() != null) {
//
//				setFileAsAttachmentWithHTML(msg, path, email.getBodyHtml());
//				msg.saveChanges();
//				bus.sendMessage(msg, msg.getAllRecipients());
//				System.out.println("path");
//
//			}
//
//			if (!"".equals(path) && email.getBodyHtml() == null) {
//
//				setFileAsAttachment(msg, path, email.getBodyText());
//				msg.saveChanges();
//				bus.sendMessage(msg, msg.getAllRecipients());
//				System.out.println("path");
//
//			}
//
//			if (email.getBodyHtml() == null && email.getBodyText() != null && "".equals(path)) {
//
//				setTextContent(msg, email.getBodyText());
//				msg.saveChanges();
//				bus.sendMessage(msg, msg.getAllRecipients());
//				System.out.println("Body Text");
//
//			}
//
//			if ("".equals(path) && email.getBodyHtml() != null) {
//
//				setHTMLContent(msg, email.getBodyHtml());
//				msg.saveChanges();
//				bus.sendMessage(msg, msg.getAllRecipients());
//				System.out.println("Body html");
//			}
//
//			bus.close();
//
//		} catch (MessagingException mex) {
//
//			mex.printStackTrace();
//			sendErrorMail(email,mex,path);
//			sendMailexist(email, path);
//
//			while (mex.getNextException() != null) {
//				Exception ex = mex.getNextException();
//				ex.printStackTrace();
//
//				if (!(ex instanceof MessagingException))
//					break;
//				else
//					mex = (MessagingException) ex;
//			}
//
//			throw mex;
//
//		} finally {
//			System.out.println("mail core smtp error");
//		}

	}

	public static void sendMail(Email email, String path) throws Exception {

//		String host = "192.168.2.22";
//		String username = "SMTP_Marsa_Apps";
//		String password = "M@r$@pp$mtP26%";
//
//		Properties properties = new Properties();
//
//		properties.put("mail.smtp.host", host);
//		properties.put("mail.smtp.port", "25");
//		properties.put("mail.smtp.auth", "true");
//
//		properties.put("mail.smtp.starttls.enable", "false");
//		properties.put("mail.smtp.ssl.enable", "false");
//		properties.put("mail.smtp.ssl.protocols", "TLSv1.2");	
//		properties.put("mail.smtp.UseDefaultCredentials",false);
//		Session session = Session.getInstance(properties, new javax.mail.Authenticator() {
//			protected javax.mail.PasswordAuthentication getPasswordAuthentication() {
//				return new javax.mail.PasswordAuthentication("SMTP_Marsa_Apps", "M@r$@pp$mtP26%");// "DTL9IEKY3Iw6");
//			}
//		});
//		
//		// Determine if the caller is an agent user. Schedulers / @Async / Quartz threads
//		// have no SecurityContext, so guard the lookup — otherwise this NPEs.
//		boolean isAgent = false;
//		try {
//			Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//			if (auth != null && auth.getPrincipal() instanceof UserDetail) {
//				isAgent = ((UserDetail) auth.getPrincipal()).isAgent();
//			}
//		} catch (Exception ignore) {
//			// no security context available (background thread) — treat as non-agent
//		}
//
//
//		try {
//			Transport bus = session.getTransport("smtp");
//			bus.connect("192.168.2.22", "SMTP_Marsa_Apps", "M@r$@pp$mtP26%");
//			Message msg = new MimeMessage(session);
//			//msg.setFrom(new InternetAddress("appinfo@marsaocean.com"));
//			// msg.setFrom(new InternetAddress(email.getFromEmailAddress()));
//
//			String fromEmail = email.getFromEmailAddress();
//
//			if (fromEmail == null || fromEmail.trim().isEmpty()) {
//			    fromEmail = "appinfo@marsaocean.com";
//			}
//
//			if (isAgent) {
//
//				fromEmail = "appinfo@marsaocean.com";
//			}
//
//
//			msg.setFrom(new InternetAddress(fromEmail));
//
//			int n = email.getToEmailAddress().length;
//			int m = 0;
//			InternetAddress[] addressTemp = new InternetAddress[n];
//
//			for (int i = 0; i < n; i++) {
//				if (!email.getToEmailAddress()[i].isEmpty()) {
//					addressTemp[m] = new InternetAddress(email.getToEmailAddress()[i]);
//					m++;
//				}
//			}
//
//			InternetAddress[] address = new InternetAddress[m];
//
//			for (int i = 0; i < n; i++) {
//				if (addressTemp[i] != null) {
//					address[i] = addressTemp[i];
//				}
//			}
//
////		 InternetAddress[] address = {
////				    new InternetAddress("marsafeeders@gmail.com"),
////				    new InternetAddress("kesavan@paragondynamics.in")
////				};
//
//			msg.setRecipients(Message.RecipientType.TO, address);
//
//			if (email.getCcEmailAddress() != null ) {
//			    int ccCount = email.getCcEmailAddress().length;
//			    InternetAddress[] ccAddress = new InternetAddress[ccCount];
//
//			    for (int i = 0; i < ccCount; i++) {
//			     ccAddress[i] = new InternetAddress(email.getCcEmailAddress()[i]);
//			    }
//			    
//			    InternetAddress[] ccaddress;
//
//			    if (email.isBookingrequest()) {
//			        ccaddress = new InternetAddress[] {
//			            new InternetAddress("marsafeeders@gmail.com"),
//			            new InternetAddress("kesavan@paragondynamics.in"),
//			            new InternetAddress("Makhdoom@marsaocean.com"),
//			            new InternetAddress("gopi@paragondynamics.in")
//			        };
//			    }else if (isAgent) {
//
//    				ccaddress = new InternetAddress[] {
//    			            new InternetAddress("marsafeeders@gmail.com"),
//    			            new InternetAddress("kesavan@paragondynamics.in"),
//    			            new InternetAddress(email.getFromEmailAddress())
//    			        };
//
//    			} else {
//			        ccaddress = new InternetAddress[] {
//			            new InternetAddress("marsafeeders@gmail.com"),
//			            new InternetAddress("kesavan@paragondynamics.in"),
//
//			        };
//			    }
//
//			    msg.setRecipients(Message.RecipientType.CC, ccaddress);
//			   }
//			else {
//				 InternetAddress[] ccaddress;
//
//				 if (isAgent) {
//
//	    				ccaddress = new InternetAddress[] {
//	    			            new InternetAddress("marsafeeders@gmail.com"),
//	    			            new InternetAddress("kesavan@paragondynamics.in"),
//	    			            new InternetAddress(email.getFromEmailAddress())
//	    			        };
//
//	    			}
//
//				 else {
//						ccaddress = new InternetAddress[] {
//					            new InternetAddress("marsafeeders@gmail.com"),
//					            new InternetAddress("kesavan@paragondynamics.in")
//					        };
//				 }
//				 
//				 msg.setRecipients(Message.RecipientType.CC, ccaddress);
//			}
//
//			if (email.getBccEmailAddress() != null) {
//				int bccCount = email.getBccEmailAddress().length + 1;
//				InternetAddress[] bccAddress = new InternetAddress[bccCount];
//
//				for (int i = 0; i < bccCount - 1; i++) {
//					bccAddress[i] = new InternetAddress(email.getBccEmailAddress()[i]);
//				}
//
//				bccAddress[bccCount - 1] = new InternetAddress("marsafeeders@gmail.com");
//				InternetAddress[] ccaddress = { new InternetAddress("marsafeeders@gmail.com"),
//						new InternetAddress("kesavan@paragondynamics.in") };
//				msg.setRecipients(Message.RecipientType.BCC, bccAddress);
//
//			} else {
//				InternetAddress[] bccAddress = new InternetAddress[1];
//				bccAddress[0] = new InternetAddress("marsafeeders@gmail.com");
//				InternetAddress[] ccaddress = { new InternetAddress("marsafeeders@gmail.com"),
//						new InternetAddress("kesavan@paragondynamics.in") };
//				msg.setRecipients(Message.RecipientType.BCC, bccAddress);
//			}
//
//			//String a4[] = { "marsafeeders@gmail.com", "support@paragondynamics.in" };
//			// email.setBccEmailAddress(a4);
//
//			msg.setSubject(email.getSubject());
//			msg.setSentDate(new Date());
//
//			// Set message content and send
//			if (!"".equals(path) && email.getBodyHtml() != null) {
//
//				setFileAsAttachmentWithHTML(msg, path, email.getBodyHtml());
//				msg.saveChanges();
//				bus.sendMessage(msg, msg.getAllRecipients());
//
//				System.out.println("path");
//			}
//
//			if (!"".equals(path) && email.getBodyHtml() == null) {
//				setFileAsAttachment(msg, path, email.getBodyText());
//				msg.saveChanges();
//				bus.sendMessage(msg, msg.getAllRecipients());
//				System.out.println("path");
//			}
//
//			if (email.getBodyHtml() == null && email.getBodyText() != null && "".equals(path)) {
//				setTextContent(msg, email.getBodyText());
//				msg.saveChanges();
//				bus.sendMessage(msg, msg.getAllRecipients());
//				System.out.println("Body Text");
//			}
//
//			if ("".equals(path) && email.getBodyHtml() != null) {
//				setHTMLContent(msg, email.getBodyHtml());
//				msg.saveChanges();
//				bus.sendMessage(msg, msg.getAllRecipients());
//				System.out.println("Body html");
//			}
//
//			bus.close();
//
//		} catch (MessagingException mex) {
//			mex.printStackTrace();
//			sendErrorMail(email,mex,path);
//			while (mex.getNextException() != null) {
//				Exception ex = mex.getNextException();
//				ex.printStackTrace();
//
//				if (!(ex instanceof MessagingException))
//					break;
//				else
//					mex = (MessagingException) ex;
//			}
//
//			throw mex;
//		} finally {
//			System.out.println("mail core smtp error");
//		}

	}

	public static void sendMailNew(Email email, String path) throws Exception {

//		String host = "192.168.2.22";
//		String username = "SMTP_Marsa_Apps";
//		String password = "M@r$@pp$mtP26%";
//
//		Properties properties = new Properties();
//
//		properties.put("mail.smtp.host", host);
//		properties.put("mail.smtp.port", "25");
//		properties.put("mail.smtp.auth", "true");
//
//		properties.put("mail.smtp.starttls.enable", "false");
//		properties.put("mail.smtp.ssl.enable", "false");
//		properties.put("mail.smtp.ssl.protocols", "TLSv1.2");	
//		properties.put("mail.smtp.UseDefaultCredentials",false);
//		Session session = Session.getInstance(properties, new javax.mail.Authenticator() {
//			protected javax.mail.PasswordAuthentication getPasswordAuthentication() {
//				return new javax.mail.PasswordAuthentication("SMTP_Marsa_Apps", "M@r$@pp$mtP26%");// "DTL9IEKY3Iw6");
//			}
//		});
//		
//
//
//		try {
//			Transport bus = session.getTransport("smtp");
//			bus.connect("192.168.2.22", "SMTP_Marsa_Apps", "M@r$@pp$mtP26%");
//			Message msg = new MimeMessage(session);
//			//msg.setFrom(new InternetAddress("appinfo@marsaocean.com"));
//			// msg.setFrom(new InternetAddress(email.getFromEmailAddress()));
//			
//			String fromEmail = email.getFromEmailAddress();
//
//			if (fromEmail == null || fromEmail.trim().isEmpty()) {
//			    fromEmail = "appinfo@marsaocean.com";
//			}
//			
//
//
//
//			msg.setFrom(new InternetAddress(fromEmail));
//
//			int n = email.getToEmailAddress().length;
//			int m = 0;
//			InternetAddress[] addressTemp = new InternetAddress[n];
//
//			for (int i = 0; i < n; i++) {
//				if (!email.getToEmailAddress()[i].isEmpty()) {
//					addressTemp[m] = new InternetAddress(email.getToEmailAddress()[i]);
//					m++;
//				}
//			}
//
//			InternetAddress[] address = new InternetAddress[m];
//
//			for (int i = 0; i < n; i++) {
//				if (addressTemp[i] != null) {
//					address[i] = addressTemp[i];
//				}
//			}
//
////		 InternetAddress[] address = {
////				    new InternetAddress("marsafeeders@gmail.com"),
////				    new InternetAddress("kesavan@paragondynamics.in")
////				};
//
//			msg.setRecipients(Message.RecipientType.TO, address);
//
//			if (email.getCcEmailAddress() != null ) {
//			    int ccCount = email.getCcEmailAddress().length;
//			    InternetAddress[] ccAddress = new InternetAddress[ccCount];
//
//			    for (int i = 0; i < ccCount; i++) {
//			     ccAddress[i] = new InternetAddress(email.getCcEmailAddress()[i]);
//			    }
//			    
//			    InternetAddress[] ccaddress;
//
//			    if (email.isBookingrequest()) {
//			        ccaddress = new InternetAddress[] {
//			            new InternetAddress("marsafeeders@gmail.com"),
//			            new InternetAddress("kesavan@paragondynamics.in"),
//			            new InternetAddress("Makhdoom@marsaocean.com"), 
//			            new InternetAddress("gopi@paragondynamics.in")
//			        };
//			    }else {
//			        ccaddress = new InternetAddress[] {       		
//			            new InternetAddress("marsafeeders@gmail.com"),
//			            new InternetAddress("kesavan@paragondynamics.in"),
//			           
//			        };
//			    }
//
//			    msg.setRecipients(Message.RecipientType.CC, ccaddress);
//			   }
//			else {
//				 InternetAddress[] ccaddress;
//				 
//						ccaddress = new InternetAddress[] {       		
//					            new InternetAddress("marsafeeders@gmail.com"),
//					            new InternetAddress("kesavan@paragondynamics.in")
//					        };
//				 
//				 
//				 msg.setRecipients(Message.RecipientType.CC, ccaddress);
//			}
//
//			if (email.getBccEmailAddress() != null) {
//				int bccCount = email.getBccEmailAddress().length + 1;
//				InternetAddress[] bccAddress = new InternetAddress[bccCount];
//
//				for (int i = 0; i < bccCount - 1; i++) {
//					bccAddress[i] = new InternetAddress(email.getBccEmailAddress()[i]);
//				}
//
//				bccAddress[bccCount - 1] = new InternetAddress("marsafeeders@gmail.com");
//				InternetAddress[] ccaddress = { new InternetAddress("marsafeeders@gmail.com"),
//						new InternetAddress("kesavan@paragondynamics.in") };
//				msg.setRecipients(Message.RecipientType.BCC, bccAddress);
//
//			} else {
//				InternetAddress[] bccAddress = new InternetAddress[1];
//				bccAddress[0] = new InternetAddress("marsafeeders@gmail.com");
//				InternetAddress[] ccaddress = { new InternetAddress("marsafeeders@gmail.com"),
//						new InternetAddress("kesavan@paragondynamics.in") };
//				msg.setRecipients(Message.RecipientType.BCC, bccAddress);
//			}
//
//			//String a4[] = { "marsafeeders@gmail.com", "support@paragondynamics.in" };
//			// email.setBccEmailAddress(a4);
//
//			msg.setSubject(email.getSubject());
//			msg.setSentDate(new Date());
//
//			// Set message content and send
//			if (!"".equals(path) && email.getBodyHtml() != null) {
//
//				setFileAsAttachmentWithHTML(msg, path, email.getBodyHtml());
//				msg.saveChanges();
//				bus.sendMessage(msg, msg.getAllRecipients());
//
//				System.out.println("path");
//			}
//
//			if (!"".equals(path) && email.getBodyHtml() == null) {
//				setFileAsAttachment(msg, path, email.getBodyText());
//				msg.saveChanges();
//				bus.sendMessage(msg, msg.getAllRecipients());
//				System.out.println("path");
//			}
//
//			if (email.getBodyHtml() == null && email.getBodyText() != null && "".equals(path)) {
//				setTextContent(msg, email.getBodyText());
//				msg.saveChanges();
//				bus.sendMessage(msg, msg.getAllRecipients());
//				System.out.println("Body Text");
//			}
//
//			if ("".equals(path) && email.getBodyHtml() != null) {
//				setHTMLContent(msg, email.getBodyHtml());
//				msg.saveChanges();
//				bus.sendMessage(msg, msg.getAllRecipients());
//				System.out.println("Body html");
//			}
//
//			bus.close();
//
//		} catch (MessagingException mex) {
//			mex.printStackTrace();
//			sendErrorMail(email,mex,path);
//			while (mex.getNextException() != null) {
//				Exception ex = mex.getNextException();
//				ex.printStackTrace();
//
//				if (!(ex instanceof MessagingException))
//					break;
//				else
//					mex = (MessagingException) ex;
//			}
//
//			throw mex;
//		} finally {
//			System.out.println("mail core smtp error");
//		}

	}
	
	public static void sendMailMultipleAttachmentsExist(Email email, List<String> lFilePaths)
			throws MessagingException {


//		String host = "192.168.2.22";
//		String username = "SMTP_Marsa_Apps";
//		String password = "M@r$@pp$mtP26%";
//
//		Properties properties = new Properties();
//
//		properties.put("mail.smtp.host", host);
//		properties.put("mail.smtp.port", "25");
//		properties.put("mail.smtp.auth", "true");
//
//		properties.put("mail.smtp.starttls.enable", "false");
//		properties.put("mail.smtp.ssl.enable", "false");
//		properties.put("mail.smtp.ssl.protocols", "TLSv1.2");	
//		properties.put("mail.smtp.UseDefaultCredentials",false);
//		Session session = Session.getInstance(properties, new javax.mail.Authenticator() {
//			protected javax.mail.PasswordAuthentication getPasswordAuthentication() {
//				return new javax.mail.PasswordAuthentication("SMTP_Marsa_Apps", "M@r$@pp$mtP26%");// "DTL9IEKY3Iw6");
//			}
//		});
//
//		// Determine if the caller is an agent user. Schedulers / @Async / Quartz threads
//		// have no SecurityContext, so guard the lookup — otherwise this NPEs.
//		boolean isAgent = false;
//		try {
//			Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//			if (auth != null && auth.getPrincipal() instanceof UserDetail) {
//				isAgent = ((UserDetail) auth.getPrincipal()).isAgent();
//			}
//		} catch (Exception ignore) {
//			// no security context available (background thread) — treat as non-agent
//		}
//
//		
//		try {
//			Transport bus = session.getTransport("smtp");
//			bus.connect("192.168.2.22", "SMTP_Marsa_Apps", "M@r$@pp$mtP26%");
//
//			Message msg = new MimeMessage(session);
////			msg.setFrom(new InternetAddress("appinfo@marsaocean.com"));
//			
//			String fromEmail = email.getFromEmailAddress();
//
//			if (fromEmail == null || fromEmail.trim().isEmpty()) {
//			    fromEmail = "appinfo@marsaocean.com";
//			}
//			
//	        if (isAgent) {
//				
//				fromEmail = "appinfo@marsaocean.com";
//			}
//
//			msg.setFrom(new InternetAddress(fromEmail));
//
//			// msg.setFrom(new InternetAddress(email.getFromEmailAddress()));
//
//			int n = email.getToEmailAddress().length;
//			int m = 0;
//			InternetAddress[] addressTemp = new InternetAddress[n];
//
//			for (int i = 0; i < n; i++) {
//				if (!email.getToEmailAddress()[i].isEmpty()) {
//					addressTemp[m] = new InternetAddress(email.getToEmailAddress()[i]);
//					m++;
//				}
//			}
//
//			InternetAddress[] address = new InternetAddress[m];
//
//			for (int i = 0; i < n; i++) {
//				if (addressTemp[i] != null) {
//					address[i] = addressTemp[i];
//				}
//			}
//
////		 InternetAddress[] address = {
////				    new InternetAddress("marsafeeders@gmail.com")
////				   // new InternetAddress("kesavan@paragondynamics.in")
////				};
//
//			msg.setRecipients(Message.RecipientType.TO, address);
//
//			if (email.getCcEmailAddress() != null  ) {
//			    int ccCount = email.getCcEmailAddress().length;
//			    InternetAddress[] ccAddress = new InternetAddress[ccCount];
//
//			    for (int i = 0; i < ccCount; i++) {
//			     ccAddress[i] = new InternetAddress(email.getCcEmailAddress()[i]);
//			    }
//			    
//			    InternetAddress[] ccaddress;
//
//		      if (isAgent) {
//    				
//    				ccaddress = new InternetAddress[] {       		
//    			            new InternetAddress("marsafeeders@gmail.com"),
//    			            new InternetAddress("kesavan@paragondynamics.in"),
//    			            new InternetAddress(email.getFromEmailAddress())
//    			        };
//    				
//    			} else {
//			        ccaddress = new InternetAddress[] {       		
//			            new InternetAddress("marsafeeders@gmail.com"),
//			            new InternetAddress("kesavan@paragondynamics.in"),
//			           
//			        };
//			    }
//
//			    msg.setRecipients(Message.RecipientType.CC, ccaddress);
//			   }
//			
//			else {
//				 InternetAddress[] ccaddress;
//				 
//				 if (isAgent) {
//	    				
//	    				ccaddress = new InternetAddress[] {       		
//	    			            new InternetAddress("marsafeeders@gmail.com"),
//	    			            new InternetAddress("kesavan@paragondynamics.in"),
//	    			            new InternetAddress(email.getFromEmailAddress())
//	    			        };
//	    				
//	    			}
//				 
//				 else {
//						ccaddress = new InternetAddress[] {       		
//					            new InternetAddress("marsafeeders@gmail.com"),
//					            new InternetAddress("kesavan@paragondynamics.in")
//					        };
//				 }
//				 
//				 msg.setRecipients(Message.RecipientType.CC, ccaddress);
//			}
//
//			if (email.getBccEmailAddress() != null) {
//				int bccCount = email.getBccEmailAddress().length + 1;
//				InternetAddress[] bccAddress = new InternetAddress[bccCount];
//
//				for (int i = 0; i < bccCount - 1; i++) {
//					bccAddress[i] = new InternetAddress(email.getBccEmailAddress()[i]);
//				}
//
//				bccAddress[bccCount - 1] = new InternetAddress("marsafeeders@gmail.com");
//				InternetAddress[] ccaddress = { new InternetAddress("marsafeeders@gmail.com"),
//						new InternetAddress("kesavan@paragondynamics.in") };
//				msg.setRecipients(Message.RecipientType.CC, ccaddress);
//				// msg.setRecipients(Message.RecipientType.BCC, bccAddress);
//
//			} else {
//				InternetAddress[] bccAddress = new InternetAddress[1];
//				bccAddress[0] = new InternetAddress("marsafeeders@gmail.com");
//				InternetAddress[] ccaddress = { new InternetAddress("marsafeeders@gmail.com"),
//						new InternetAddress("kesavan@paragondynamics.in") };
//				msg.setRecipients(Message.RecipientType.CC, ccaddress);
//				// msg.setRecipients(Message.RecipientType.BCC, bccAddress);
//			}
//
//			String a4[] = { "marsafeeders@gmail.com", "support@paragondynamics.in", "ilsmuthu@gmail.com" };
//			// email.setBccEmailAddress(a4);
//
//			msg.setSubject(email.getSubject());
//			msg.setSentDate(new Date());
//
//			Multipart multipart = new MimeMultipart();
//
//			MimeBodyPart messageBodyPart = new MimeBodyPart();
//			messageBodyPart.setText(email.getBodyText());
//			multipart.addBodyPart(messageBodyPart);
//
//			// Attachment
//			for (String sFilePath : lFilePaths) {
//				if (!"".equals(sFilePath)) {
//					messageBodyPart = new MimeBodyPart();
//					DataSource source = new FileDataSource(sFilePath);
//					messageBodyPart.setDataHandler(new DataHandler(source));
//					messageBodyPart.setFileName(source.getName());
//					multipart.addBodyPart(messageBodyPart);
//				}
//			}
//
//			msg.setContent(multipart);
//			msg.saveChanges();
//
//			bus.sendMessage(msg, msg.getAllRecipients());
//			bus.close();
//
//		} catch (MessagingException mex) {
//			mex.printStackTrace();
//			String path = " ";
//			sendErrorMail(email,mex,path);
//			sendMailMultipleAttachmentsExist(email, lFilePaths);
//
//			while (mex.getNextException() != null) {
//				Exception ex = mex.getNextException();
//				ex.printStackTrace();
//
//				if (!(ex instanceof MessagingException))
//					break;
//				else
//					mex = (MessagingException) ex;
//			}
//
//			throw mex;
//		} finally {
//			System.out.println("mail core smtp error");
//		}

	}

	public static void sendMailMultipleAttachments(Email email, List<String> lFilePaths) throws MessagingException {
//		String host = "192.168.2.22";
//		String username = "SMTP_Marsa_Apps";
//		String password = "M@r$@pp$mtP26%";
//
//		Properties properties = new Properties();
//
//		properties.put("mail.smtp.host", host);
//		properties.put("mail.smtp.port", "25");
//		properties.put("mail.smtp.auth", "true");
//
//		properties.put("mail.smtp.starttls.enable", "false");
//		properties.put("mail.smtp.ssl.enable", "false");
//		properties.put("mail.smtp.ssl.protocols", "TLSv1.2");
//		properties.put("mail.smtp.UseDefaultCredentials", false);
//
//		Session session = Session.getInstance(properties, new javax.mail.Authenticator() {
//			protected javax.mail.PasswordAuthentication getPasswordAuthentication() {
//				return new javax.mail.PasswordAuthentication("SMTP_Marsa_Apps", "M@r$@pp$mtP26%");
//			}
//		});
//
//		try {
//
//			Transport bus = session.getTransport("smtp");
//			bus.connect("192.168.2.22", "SMTP_Marsa_Apps", "M@r$@pp$mtP26%");
//
//			Message msg = new MimeMessage(session);
//
//			String fromEmail = "appinfo@marsaocean.com";
//			if (fromEmail == null || fromEmail.trim().isEmpty()) {
//				fromEmail = "appinfo@marsaocean.com";
//			}
//
//			msg.setFrom(new InternetAddress(fromEmail));
//
//			/* ---------------- TO EMAIL ---------------- */
//
//			if (email.getToEmailAddress() != null && email.getToEmailAddress().length > 0) {
//
//				int n = email.getToEmailAddress().length;
//				int m = 0;
//
//				InternetAddress[] addressTemp = new InternetAddress[n];
//
//				for (int i = 0; i < n; i++) {
//
//					String toEmail = email.getToEmailAddress()[i];
//
//					if (toEmail != null && !toEmail.trim().isEmpty()) {
//						addressTemp[m] = new InternetAddress(toEmail.trim());
//						m++;
//					}
//				}
//
//				InternetAddress[] address = new InternetAddress[m];
//
//				for (int i = 0; i < m; i++) {
//					address[i] = addressTemp[i];
//				}
//
//				if (address.length > 0) {
//					msg.setRecipients(Message.RecipientType.TO, address);
//				}
//			}
//
//			/* ---------------- CC EMAIL ---------------- */
//
//			if (email.getCcEmailAddress() != null && email.getCcEmailAddress().length > 0) {
//
//				int ccCount = email.getCcEmailAddress().length;
//
//				List<InternetAddress> ccList = new ArrayList<>();
//
//				for (int i = 0; i < ccCount; i++) {
//
//					String cc = email.getCcEmailAddress()[i];
//
//					if (cc != null && !cc.trim().isEmpty()) {
//						ccList.add(new InternetAddress(cc.trim()));
//					}
//				}
//
//				if (!ccList.isEmpty()) {
//					msg.setRecipients(Message.RecipientType.CC,
//							ccList.toArray(new InternetAddress[0]));
//				}
//
//			} else {
//
//				if (email.getFromEmailAddress() != null && !email.getFromEmailAddress().trim().isEmpty()) {
//
//					InternetAddress[] ccaddress = {
//							new InternetAddress(email.getFromEmailAddress().trim())
//					};
//
//					msg.setRecipients(Message.RecipientType.CC, ccaddress);
//				}
//			}
//
//			/* ---------------- BCC EMAIL ---------------- */
//
//			if (email.getBccEmailAddress() != null && email.getBccEmailAddress().length > 0) {
//
//				int bccCount = email.getBccEmailAddress().length;
//
//				List<InternetAddress> bccList = new ArrayList<>();
//
//				for (int i = 0; i < bccCount; i++) {
//
//					String bcc = email.getBccEmailAddress()[i];
//
//					if (bcc != null && !bcc.trim().isEmpty()) {
//						bccList.add(new InternetAddress(bcc.trim()));
//					}
//				}
//
//				if (!bccList.isEmpty()) {
//					msg.setRecipients(Message.RecipientType.BCC,
//							bccList.toArray(new InternetAddress[0]));
//				}
//
//			} else {
//
//				InternetAddress[] bccaddress = {
//						new InternetAddress("vishnubalaji@paragondynamics.in")
//				};
//
//				msg.setRecipients(Message.RecipientType.BCC, bccaddress);
//			}
//
//			/* ---------------- EMAIL BODY ---------------- */
//
//			Multipart multipart = new MimeMultipart();
//
//			MimeBodyPart messageBodyPart = new MimeBodyPart();
//
//			if (email.getBodyText() != null) {
//				messageBodyPart.setContent(email.getBodyText(), "text/html; charset=utf-8");
//			} else {
//				messageBodyPart.setText("");
//			}
//
//			multipart.addBodyPart(messageBodyPart);
//
//			/* ---------------- ATTACHMENTS ---------------- */
//
//			if (lFilePaths != null) {
//
//				for (String sFilePath : lFilePaths) {
//
//					if (sFilePath != null && !sFilePath.trim().isEmpty()) {
//
//						MimeBodyPart filePart = new MimeBodyPart();
//
//						DataSource source = new FileDataSource(sFilePath);
//
//						filePart.setDataHandler(new DataHandler(source));
//						filePart.setFileName(source.getName());
//
//						multipart.addBodyPart(filePart);
//					}
//				}
//			}
//			msg.setSubject(email.getSubject());
// 			msg.setSentDate(new Date());
//			msg.setContent(multipart);
//			msg.saveChanges();
//
//			/* ---------------- SEND MAIL ---------------- */
//
//			Address[] recipients = msg.getAllRecipients();
//
//			if (recipients != null && recipients.length > 0) {
//				bus.sendMessage(msg, recipients);
//			}
//
//			bus.close();
//
//		} catch (MessagingException mex) {
//
//			mex.printStackTrace();
//
//			String path = "";
//			sendErrorMail(email, mex, path);
//
//			while (mex.getNextException() != null) {
//
//				Exception ex = mex.getNextException();
//				ex.printStackTrace();
//
//				if (!(ex instanceof MessagingException))
//					break;
//				else
//					mex = (MessagingException) ex;
//			}
//
//			throw mex;
//
//		} finally {
//
//			System.out.println("mail core smtp error");
//		}
	}

	// A simple, single-part text/plain e-mail.
	private static void setTextContent(Message msg, String bodytext) throws MessagingException {
//		// Set message content
//		msg.setText(bodytext);
//
//		// Alternate form
//		msg.setContent(bodytext, "text/plain");

	}

	// Set a file as an attachment. Uses JAF FileDataSource.
	private static void setFileAsAttachment(Message msg, String filename, String bodytext) throws MessagingException {

		// Create and fill first part
//		MimeBodyPart p1 = new MimeBodyPart();
//		p1.setText(bodytext + "\n Please find the attached file");//
//
//		// Create second part
//		MimeBodyPart p2 = new MimeBodyPart();
//
//		// Put a file in the second part
//		FileDataSource fds = new FileDataSource(filename);
//		p2.setDataHandler(new DataHandler(fds));
//		p2.setFileName(fds.getName());
//
//		// Create the Multipart. Add BodyParts to it.
//		Multipart mp = new MimeMultipart();
//		mp.addBodyPart(p1);
//		mp.addBodyPart(p2);
//
//		// Set Multipart as the message's content
//		msg.setContent(mp);
	}

	// Set a file as an attachment. Uses JAF FileDataSource.
	private static void setFileAsAttachmentWithHTML(Message msg, String filename, String bodyhtml)
			throws MessagingException {
		// Create second part
//		MimeBodyPart p1 = new MimeBodyPart();
//		p1.setDataHandler(new DataHandler(new HTMLDataSource(bodyhtml)));
//
//		MimeBodyPart p2 = new MimeBodyPart();
//
//		// Put a file in the second part
//		FileDataSource fds = new FileDataSource(filename);
//		p2.setDataHandler(new DataHandler(fds));
//		p2.setFileName(fds.getName());
//
//		// Create the Multipart. Add BodyParts to it.
//		Multipart mp = new MimeMultipart();
//		mp.addBodyPart(p1);
//		mp.addBodyPart(p2);
//
//		// Set Multipart as the message's content
//		msg.setContent(mp);

	}

	private static void setFileAsAttachmentWithHTML(Message msg, String filename, String bodyhtml, String bodyimage)
			throws MessagingException {
		// Create second part
//		MimeBodyPart p1 = new MimeBodyPart();
//		p1.setDataHandler(new DataHandler(new HTMLDataSource(bodyhtml)));
//		p1.setContent(bodyhtml, "text/html");
//		MimeBodyPart p2 = new MimeBodyPart();
//
//		// Put a file in the second part
//		FileDataSource fds = new FileDataSource(filename);
//		p2.setDataHandler(new DataHandler(fds));
//		p2.setFileName(fds.getName());
//
//		// Create the Multipart. Add BodyParts to it.
//		Multipart mp = new MimeMultipart();
//		mp.addBodyPart(p1);
//		p1 = new MimeBodyPart();
//		DataSource sfds = new FileDataSource(bodyimage);
//
//		p1.setDataHandler(new DataHandler(sfds));
//		p1.setHeader("Content-ID", "<image>");
//		mp.addBodyPart(p1);
//		mp.addBodyPart(p2);
//
//		// Set Multipart as the message's content
//		msg.setContent(mp);

	}

	public static void sendMailRRR(Email email, String path) throws Exception {

	}

	public static void sendMailTDR(Email email, String path) throws Exception {

	}

	public static void sendMailswiflyRRR(Email email, String path) throws Exception {

	}

	public static String multiSmtpTDR(Email email, String path) throws Exception {
		return path;

	}

	// Set a single part html content.
	// Sending data of any type is similar.
	public static void setHTMLContent(Message msg, String bodyhtml) throws MessagingException {

		// String html = "<html><head><title>" +
		// msg.getSubject() +
		// "</title></head><body><h1>" +
		// msg.getSubject() +
		// "</h1><p>This is a test of sending an HTML e-mail" +
		// " through Java.</body></html>";

		// HTMLDataSource is an inner class
//		msg.setDataHandler(new DataHandler(new HTMLDataSource(bodyhtml)));
	}

	/*
	 * Inner class to act as a JAF datasource to send HTML e-mail content
	 */
	static class HTMLDataSource implements DataSource {
		private String html;

		public HTMLDataSource(String htmlString) {
			html = htmlString;
		}

		// Return html string in an InputStream.
		// A new stream must be returned each time.
		@Override
		public InputStream getInputStream() throws IOException {
			if (html == null)
				throw new IOException("Null HTML");
			return new ByteArrayInputStream(html.getBytes());
		}

		@Override
		public OutputStream getOutputStream() throws IOException {
			throw new IOException("This DataHandler cannot write HTML");
		}

		@Override
		public String getContentType() {
			return "text/html";
		}

		@Override
		public String getName() {
			return "JAF text/html dataSource to send e-mail only";
		}
	}

	public static void sendMailimage(Email email, String path, String imagepth) throws Exception {


//		String host = "192.168.2.22";
//		String username = "SMTP_Marsa_Apps";
//		String password = "M@r$@pp$mtP26%";
//
//		Properties properties = new Properties();
//
//		properties.put("mail.smtp.host", host);
//		properties.put("mail.smtp.port", "25");
//		properties.put("mail.smtp.auth", "true");
//
//		properties.put("mail.smtp.starttls.enable", "false");
//		properties.put("mail.smtp.ssl.enable", "false");
//		properties.put("mail.smtp.ssl.protocols", "TLSv1.2");	
//		properties.put("mail.smtp.UseDefaultCredentials",false);
//		Session session = Session.getInstance(properties, new javax.mail.Authenticator() {
//			protected javax.mail.PasswordAuthentication getPasswordAuthentication() {
//				return new javax.mail.PasswordAuthentication("SMTP_Marsa_Apps", "M@r$@pp$mtP26%");// "DTL9IEKY3Iw6");
//			}
//		});
//		
//		// Determine if the caller is an agent user. Schedulers / @Async / Quartz threads
//		// have no SecurityContext, so guard the lookup — otherwise this NPEs.
//		boolean isAgent = false;
//		try {
//			Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//			if (auth != null && auth.getPrincipal() instanceof UserDetail) {
//				isAgent = ((UserDetail) auth.getPrincipal()).isAgent();
//			}
//		} catch (Exception ignore) {
//			// no security context available (background thread) — treat as non-agent
//		}
//
//
//		try {
//			Transport bus = session.getTransport("smtp");
////		 bus.connect("smtp.office365.com",
////		            "appsupport@marsaocean.com",
////		            "L@663455559745ov");
//
//			bus.connect("192.168.2.22", "SMTP_Marsa_Apps", "M@r$@pp$mtP26%");
//
//			// bus.connect("eu-smtp-outbound-2.mimecast.com",
//			// "feedertech@paragondynamics.in", "Passw0rd");
//			// Message msg = new MimeMessage(session);
//			// msg.setFrom(new InternetAddress(email.getFromEmailAddress()));
//
//			// Transport bus = session.getTransport("smtp");
//			// bus.connect("eu-smtp-outbound-2.mimecast.com",
//			// "feedertech@paragondynamics.in", "DeActive#22");
//			// bus.connect(host, "feedersupport@paragondynamics.in", "Gfsfs8924#*");
//			Message msg = new MimeMessage(session);
//			//msg.setFrom(new InternetAddress("appinfo@marsaocean.com"));
//
//			// msg.setFrom(new InternetAddress(email.getFromEmailAddress()));
//			
//			String fromEmail = email.getFromEmailAddress();
//
//			if (fromEmail == null || fromEmail.trim().isEmpty()) {
//			    fromEmail = "appinfo@marsaocean.com";
//			}
//			
//	if (isAgent) {
//				
//				fromEmail = "appinfo@marsaocean.com";
//			}
//
//			msg.setFrom(new InternetAddress(fromEmail));
//
//			int n = email.getToEmailAddress().length;
//			int m = 0;
//			InternetAddress[] addressTemp = new InternetAddress[n];
//			for (int i = 0; i < n; i++) {
//				if (!email.getToEmailAddress()[i].isEmpty()) {
//					addressTemp[m] = new InternetAddress(email.getToEmailAddress()[i]);
//					m++;
//				}
//			}
//
//			InternetAddress[] address = new InternetAddress[m];
//			for (int i = 0; i < n; i++) {
//				if (addressTemp[i] != null) {
//					address[i] = addressTemp[i];
//				}
//			}
//
////		 InternetAddress[] address = {
////				    new InternetAddress("marsafeeders@gmail.com")
////				   // new InternetAddress("kesavan@paragondynamics.in")
////				};
//
//			msg.setRecipients(Message.RecipientType.TO, address);
//
//			if (email.getCcEmailAddress() != null  ) {
//			    int ccCount = email.getCcEmailAddress().length;
//			    InternetAddress[] ccAddress = new InternetAddress[ccCount];
//
//			    for (int i = 0; i < ccCount; i++) {
//			     ccAddress[i] = new InternetAddress(email.getCcEmailAddress()[i]);
//			    }
//			    
//			    InternetAddress[] ccaddress;
//
//              if (isAgent) {
//    				
//    				ccaddress = new InternetAddress[] {       		
//    			            new InternetAddress("marsafeeders@gmail.com"),
//    			            new InternetAddress("kesavan@paragondynamics.in"),
//    			            new InternetAddress(email.getFromEmailAddress())
//    			        };
//    				
//    			} else {
//			        ccaddress = new InternetAddress[] {       		
//			            new InternetAddress("marsafeeders@gmail.com"),
//			            new InternetAddress("kesavan@paragondynamics.in"),
//			           
//			        };
//			    }
//
//			    msg.setRecipients(Message.RecipientType.CC, ccaddress);
//			   }
//			else {
//				 InternetAddress[] ccaddress;
//				 
//				 if (isAgent) {
//	    				
//	    				ccaddress = new InternetAddress[] {       		
//	    			            new InternetAddress("marsafeeders@gmail.com"),
//	    			            new InternetAddress("kesavan@paragondynamics.in"),
//	    			            new InternetAddress(email.getFromEmailAddress())
//	    			        };
//	    				
//	    			}
//				 
//				 else {
//						ccaddress = new InternetAddress[] {       		
//					            new InternetAddress("marsafeeders@gmail.com"),
//					            new InternetAddress("kesavan@paragondynamics.in")
//					        };
//				 }
//				 
//				 msg.setRecipients(Message.RecipientType.CC, ccaddress);
//			}
//
//			if (email.getBccEmailAddress() != null) {
//				int bccCount = email.getBccEmailAddress().length;
//				InternetAddress[] bccAddress = new InternetAddress[bccCount];
//				for (int i = 0; i < bccCount; i++) {
//					bccAddress[i] = new InternetAddress(email.getBccEmailAddress()[i]);
//				}
//
//				InternetAddress[] ccaddress = { new InternetAddress("marsafeeders@gmail.com"),
//						new InternetAddress("kesavan@paragondynamics.in") };
//				msg.setRecipients(Message.RecipientType.CC, ccaddress);
//				// msg.setRecipients(Message.RecipientType.BCC, bccAddress);
//			}
//
//			// String a4[] = {
//			// "marsafeeders@gmail.com",
//			// "support@paragondynamics.in",
//			// "meena@paragondynamics.in",
//			// "ilsmuthu@gmail.com"
//			// };
//
//			// email.setBccEmailAddress(a4);
//			msg.setSubject(email.getSubject());
//			msg.setSentDate(new Date());
//
//			if (!"".equals(path) && email.getBodyHtml() != null) {
//				setFileAsAttachmentWithHTML(msg, path, email.getBodyHtml());
//				msg.saveChanges();
//				bus.sendMessage(msg, msg.getAllRecipients());
//			}
//
//			if (!"".equals(path) && email.getBodyHtml() == null) {
//				setFileAsAttachment(msg, path, email.getBodyText());
//				msg.saveChanges();
//				bus.sendMessage(msg, msg.getAllRecipients());
//			}
//
//			if (email.getBodyHtml() == null && email.getBodyText() != null && "".equals(path)) {
//				setTextContent(msg, email.getBodyText());
//				msg.saveChanges();
//				bus.sendMessage(msg, msg.getAllRecipients());
//			}
//
//			if ("".equals(path) && email.getBodyHtml() != null) {
//				setHTMLContent(msg, email.getBodyHtml());
//				msg.saveChanges();
//				bus.sendMessage(msg, msg.getAllRecipients());
//			}
//
//			bus.close();
//
//		} catch (MessagingException mex) {
//			mex.printStackTrace();
//			sendErrorMail(email,mex,path);
////		     while (mex.getNextException() != null) {
////		         Exception ex = mex.getNextException();
////		         ex.printStackTrace();
////		         if (!(ex instanceof MessagingException))
////		             break;
////		         else
////		             mex = (MessagingException) ex;
////		     }
////		     throw mex;
//		}
//
//		finally {
//			System.out.println("mail core smtp error");
//		}
	}

	public static void sendMailHTML(Email email, String htmlContent) throws Exception {


//		String host = "192.168.2.22";
//		String username = "SMTP_Marsa_Apps";
//		String password = "M@r$@pp$mtP26%";
//
//		Properties properties = new Properties();
//
//		properties.put("mail.smtp.host", host);
//		properties.put("mail.smtp.port", "25");
//		properties.put("mail.smtp.auth", "true");
//
//		properties.put("mail.smtp.starttls.enable", "false");
//		properties.put("mail.smtp.ssl.enable", "false");
//		properties.put("mail.smtp.ssl.protocols", "TLSv1.2");	
//		properties.put("mail.smtp.UseDefaultCredentials",false);
//		Session session = Session.getInstance(properties, new javax.mail.Authenticator() {
//			protected javax.mail.PasswordAuthentication getPasswordAuthentication() {
//				return new javax.mail.PasswordAuthentication("SMTP_Marsa_Apps", "M@r$@pp$mtP26%");// "DTL9IEKY3Iw6");
//			}
//		});
//		
//		// Determine if the caller is an agent user. Schedulers / @Async / Quartz threads
//		// have no SecurityContext, so guard the lookup — otherwise this NPEs.
//		boolean isAgent = false;
//		try {
//			Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//			if (auth != null && auth.getPrincipal() instanceof UserDetail) {
//				isAgent = ((UserDetail) auth.getPrincipal()).isAgent();
//			}
//		} catch (Exception ignore) {
//			// no security context available (background thread) — treat as non-agent
//		}
//
//
//		try {
//			Transport bus = session.getTransport("smtp");
////		 bus.connect("smtp.office365.com",
////		            "appsupport@marsaocean.com",
////		            "L@663455559745ov");
//			bus.connect("192.168.2.22", "SMTP_Marsa_Apps", "M@r$@pp$mtP26%");
//
//			Message msg = new MimeMessage(session);
//			
////			msg.setFrom(new InternetAddress("appinfo@marsaocean.com"));
//
//			// msg.setFrom(new InternetAddress(email.getFromEmailAddress()));
//			
//			String fromEmail = email.getFromEmailAddress();
//
//			if (fromEmail == null || fromEmail.trim().isEmpty()) {
//			    fromEmail = "appinfo@marsaocean.com";
//			}
//	if (isAgent) {
//				
//				fromEmail = "appinfo@marsaocean.com";
//			}
//
//			msg.setFrom(new InternetAddress(fromEmail));
//
//			int n = email.getToEmailAddress().length;
//			int m = 0;
//			InternetAddress[] addressTemp = new InternetAddress[n];
//			for (int i = 0; i < n; i++) {
//				if (!email.getToEmailAddress()[i].isEmpty()) {
//					addressTemp[m] = new InternetAddress(email.getToEmailAddress()[i]);
//					m++;
//				}
//			}
//
//			InternetAddress[] address = new InternetAddress[m];
//			for (int i = 0; i < n; i++) {
//				if (addressTemp[i] != null) {
//					address[i] = addressTemp[i];
//				}
//			}
//
////		 InternetAddress[] address = {
////				    new InternetAddress("leoselvaraj123@gmail.com"),
////				    new InternetAddress("marsafeeders@gmail.com")
////				   // new InternetAddress("kesavan@paragondynamics.in")
////				};
//
//			msg.setRecipients(Message.RecipientType.TO, address);
//
//			if (email.getCcEmailAddress() != null ) {
//			    int ccCount = email.getCcEmailAddress().length;
//			    InternetAddress[] ccAddress = new InternetAddress[ccCount];
//
//			    for (int i = 0; i < ccCount; i++) {
//			     ccAddress[i] = new InternetAddress(email.getCcEmailAddress()[i]);
//			    }
//			    
//			    InternetAddress[] ccaddress;
//
//	 if (isAgent) {
//    				
//    				ccaddress = new InternetAddress[] {       		
//    			            new InternetAddress("marsafeeders@gmail.com"),
//    			            new InternetAddress("kesavan@paragondynamics.in"),
//    			            new InternetAddress(email.getFromEmailAddress())
//    			        };
//    				
//    			} else {
//			        ccaddress = new InternetAddress[] {       		
//			            new InternetAddress("marsafeeders@gmail.com"),
//			            new InternetAddress("kesavan@paragondynamics.in"),
//			           
//			        };
//			    }
//
//			    msg.setRecipients(Message.RecipientType.CC, ccaddress);
//			   }
//			
//			else {
//				 InternetAddress[] ccaddress;
//				 
//				 if (isAgent) {
//	    				
//	    				ccaddress = new InternetAddress[] {       		
//	    			            new InternetAddress("marsafeeders@gmail.com"),
//	    			            new InternetAddress("kesavan@paragondynamics.in"),
//	    			            new InternetAddress(email.getFromEmailAddress())
//	    			        };
//	    				
//	    			}
//				 
//				 else {
//						ccaddress = new InternetAddress[] {       		
//					            new InternetAddress("marsafeeders@gmail.com"),
//					            new InternetAddress("kesavan@paragondynamics.in")
//					        };
//				 }
//				 
//				 msg.setRecipients(Message.RecipientType.CC, ccaddress);
//			}
//
//			if (email.getBccEmailAddress() != null) {
//				int bccCount = email.getBccEmailAddress().length;
//				InternetAddress[] bccAddress = new InternetAddress[bccCount];
//				for (int i = 0; i < bccCount; i++) {
//					bccAddress[i] = new InternetAddress(email.getBccEmailAddress()[i]);
//				}
//
//				InternetAddress[] ccaddress = { new InternetAddress("marsafeeders@gmail.com"),
//						new InternetAddress("kesavan@paragondynamics.in") };
//				msg.setRecipients(Message.RecipientType.CC, ccaddress);
//				// msg.setRecipients(Message.RecipientType.BCC, bccAddress);
//			}
//
//			msg.setSubject(email.getSubject());
//			msg.setContent(htmlContent, "text/html; charset=UTF-8");
//
//			// SEND USING SAME TRANSPORT
//			bus.sendMessage(msg, msg.getAllRecipients());
//
//			bus.close();
//
//		} catch (MessagingException mex) {
//			mex.printStackTrace();
//			String path= "";
//			sendErrorMail(email,mex,path);
//		}
//
//		finally {
//			System.out.println("mail core smtp error");
//		}

	}
	
	private static void sendErrorMail(Email email,Exception ex,String path) {
//	    try {
//	        Properties props = new Properties();
//	        props.put("mail.smtp.host", "192.168.2.22");
//	        props.put("mail.smtp.port", "25");
//	        props.put("mail.smtp.auth", "true");
//	        props.put("mail.smtp.starttls.enable", "false");
//	        props.put("mail.smtp.ssl.enable", "false");
//
//	        Session session = Session.getInstance(props, new javax.mail.Authenticator() {
//	            protected javax.mail.PasswordAuthentication getPasswordAuthentication() {
//	                return new javax.mail.PasswordAuthentication("SMTP_Marsa_Apps","M@r$@pp$mtP26%" );
//	            }
//	        });
//	    	// Determine if the caller is an agent user. Schedulers / @Async / Quartz threads
//	    	// have no SecurityContext, so guard the lookup — otherwise this NPEs.
//	    	boolean isAgent = false;
//	    	try {
//	    		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//	    		if (auth != null && auth.getPrincipal() instanceof UserDetail) {
//	    			isAgent = ((UserDetail) auth.getPrincipal()).isAgent();
//	    		}
//	    	} catch (Exception ignore) {
//	    		// no security context available (background thread) — treat as non-agent
//	    	}
//
//
//	        Transport bus = session.getTransport("smtp");
//			bus.connect("192.168.2.22", "SMTP_Marsa_Apps", "M@r$@pp$mtP26%");
//			Message msg = new MimeMessage(session);
//			//msg.setFrom(new InternetAddress("appinfo@marsaocean.com"));
//			// msg.setFrom(new InternetAddress(email.getFromEmailAddress()));
//			
//			String fromEmail = "appinfo@marsaocean.com";
//
//
//
//			msg.setFrom(new InternetAddress(fromEmail));
//
//			int n = email.getToEmailAddress().length;
//			int m = 0;
//			InternetAddress[] addressTemp = new InternetAddress[n];
//
//			for (int i = 0; i < n; i++) {
//				if (!email.getToEmailAddress()[i].isEmpty()) {
//					addressTemp[m] = new InternetAddress(email.getToEmailAddress()[i]);
//					m++;
//				}
//			}
//
//			InternetAddress[] address = new InternetAddress[m];
//
//			for (int i = 0; i < n; i++) {
//				if (addressTemp[i] != null) {
//					address[i] = addressTemp[i];
//				}
//			}
//
////		 InternetAddress[] address = {
////				    new InternetAddress("marsafeeders@gmail.com"),
////				    new InternetAddress("kesavan@paragondynamics.in")
////				};
//
//			msg.setRecipients(Message.RecipientType.TO, address);
//
//			if (email.getCcEmailAddress() != null ) {
//			    int ccCount = email.getCcEmailAddress().length;
//			    InternetAddress[] ccAddress = new InternetAddress[ccCount];
//
//			    for (int i = 0; i < ccCount; i++) {
//			     ccAddress[i] = new InternetAddress(email.getCcEmailAddress()[i]);
//			    }
//			    
//			    InternetAddress[] ccaddress;
//
//			    if (email.isBookingrequest()) {
//			        ccaddress = new InternetAddress[] {
//			            new InternetAddress("marsafeeders@gmail.com"),
//			            new InternetAddress("kesavan@paragondynamics.in"),
//			            new InternetAddress("Makhdoom@marsaocean.com"), 
//			            new InternetAddress("gopi@paragondynamics.in")
//			        };
//			    }else if (isAgent) {
//    				
//    				ccaddress = new InternetAddress[] {       		
//    			            new InternetAddress("marsafeeders@gmail.com"),
//    			            new InternetAddress("kesavan@paragondynamics.in"),
//    			            new InternetAddress(email.getFromEmailAddress())
//    			        };
//    				
//    			} else {
//			        ccaddress = new InternetAddress[] {       		
//			            new InternetAddress("marsafeeders@gmail.com"),
//			            new InternetAddress("kesavan@paragondynamics.in"),
//			           
//			        };
//			    }
//
//			    msg.setRecipients(Message.RecipientType.CC, ccaddress);
//			   }
//			
//			else {
//				 InternetAddress[] ccaddress;
//				 
//				 if (isAgent) {
//	    				
//	    				ccaddress = new InternetAddress[] {       		
//	    			            new InternetAddress("marsafeeders@gmail.com"),
//	    			            new InternetAddress("kesavan@paragondynamics.in"),
//	    			            new InternetAddress(email.getFromEmailAddress())
//	    			        };
//	    				
//	    			}
//				 
//				 else {
//						ccaddress = new InternetAddress[] {       		
//					            new InternetAddress("marsafeeders@gmail.com"),
//					            new InternetAddress("kesavan@paragondynamics.in")
//					        };
//				 }
//				 
//				 msg.setRecipients(Message.RecipientType.CC, ccaddress);
//			}
//
//			if (email.getBccEmailAddress() != null) {
//				int bccCount = email.getBccEmailAddress().length + 1;
//				InternetAddress[] bccAddress = new InternetAddress[bccCount];
//
//				for (int i = 0; i < bccCount - 1; i++) {
//					bccAddress[i] = new InternetAddress(email.getBccEmailAddress()[i]);
//				}
//
//				bccAddress[bccCount - 1] = new InternetAddress("marsafeeders@gmail.com");
//				InternetAddress[] ccaddress = { new InternetAddress("marsafeeders@gmail.com"),
//						new InternetAddress("kesavan@paragondynamics.in") };
//				msg.setRecipients(Message.RecipientType.BCC, bccAddress);
//
//			} else {
//				InternetAddress[] bccAddress = new InternetAddress[1];
//				bccAddress[0] = new InternetAddress("marsafeeders@gmail.com");
//				InternetAddress[] ccaddress = { new InternetAddress("marsafeeders@gmail.com"),
//						new InternetAddress("kesavan@paragondynamics.in") };
//				msg.setRecipients(Message.RecipientType.BCC, bccAddress);
//			}
//
//			//String a4[] = { "marsafeeders@gmail.com", "support@paragondynamics.in" };
//			// email.setBccEmailAddress(a4);
//
//			msg.setSubject(email.getSubject());
//			msg.setSentDate(new Date());
//
//			// Set message content and send
//			if (!"".equals(path) && email.getBodyHtml() != null) {
//
//				setFileAsAttachmentWithHTML(msg, path, email.getBodyHtml());
//				msg.saveChanges();
//				bus.sendMessage(msg, msg.getAllRecipients());
//
//				System.out.println("path");
//			}
//
//			if (!"".equals(path) && email.getBodyHtml() == null) {
//				setFileAsAttachment(msg, path, email.getBodyText());
//				msg.saveChanges();
//				bus.sendMessage(msg, msg.getAllRecipients());
//				System.out.println("path");
//			}
//
//			if (email.getBodyHtml() == null && email.getBodyText() != null && "".equals(path)) {
//				setTextContent(msg, email.getBodyText());
//				msg.saveChanges();
//				bus.sendMessage(msg, msg.getAllRecipients());
//				System.out.println("Body Text");
//			}
//
//			if ("".equals(path) && email.getBodyHtml() != null) {
//				setHTMLContent(msg, email.getBodyHtml());
//				msg.saveChanges();
//				bus.sendMessage(msg, msg.getAllRecipients());
//				System.out.println("Body html");
//			}
//
//			bus.close();
//
//	    }  catch (MessagingException mex) {
//			mex.printStackTrace();
//			sendErrorMailNew(mex);
//		}
	}
	
	private static void sendErrorMailNew(Exception ex) {
//	    try {
//	        Properties props = new Properties();
//	        props.put("mail.smtp.host", "192.168.2.22");
//	        props.put("mail.smtp.port", "25");
//	        props.put("mail.smtp.auth", "true");
//	        props.put("mail.smtp.starttls.enable", "false");
//	        props.put("mail.smtp.ssl.enable", "false");
//
//	        Session session = Session.getInstance(props, new javax.mail.Authenticator() {
//	            protected javax.mail.PasswordAuthentication getPasswordAuthentication() {
//	                return new javax.mail.PasswordAuthentication("SMTP_Marsa_Apps","M@r$@pp$mtP26%" );
//	            }
//	        });
//
//	        Message msg = new MimeMessage(session);
//	        msg.setFrom(new InternetAddress("appinfo@marsaocean.com"));
//
//	        InternetAddress[] to = {
//	            new InternetAddress("kesavan@paragondynamics.in"),
//	            new InternetAddress("marsafeeders@gmail.com")
//	        };
//
//	        msg.setRecipients(Message.RecipientType.TO, to);
//	        msg.setSubject("SMTP FAILURE - Live System");
//
//	        StringBuilder body = new StringBuilder();
//	        body.append("SMTP Mail Sending Failed\n\n");
//	        body.append("Error Message:\n");
//	        body.append(ex.getMessage()).append("\n\n");
//
//	        body.append("Stack Trace:\n");
//	        for (StackTraceElement ste : ex.getStackTrace()) {
//	            body.append(ste.toString()).append("\n");
//	        }
//
//	        msg.setText(body.toString());
//	        Transport.send(msg);
//
//	    } catch (Exception ignored) {
//	        // LAST resort — if this fails, nothing else can be done
//	        ignored.printStackTrace();
//	    }
	}

	public static void sendMailWithUnsubscribe(Email email, String path) throws Exception {

//		String host = "192.168.2.22";
//		String username = "SMTP_Marsa_Apps";
//		String password = "M@r$@pp$mtP26%";
//
//		Properties properties = new Properties();
//
//		properties.put("mail.smtp.host", host);
//		properties.put("mail.smtp.port", "25");
//		properties.put("mail.smtp.auth", "true");
//
//		properties.put("mail.smtp.starttls.enable", "false");
//		properties.put("mail.smtp.ssl.enable", "false");
//		properties.put("mail.smtp.ssl.protocols", "TLSv1.2");	
//		properties.put("mail.smtp.UseDefaultCredentials",false);
//		Session session = Session.getInstance(properties, new javax.mail.Authenticator() {
//			protected javax.mail.PasswordAuthentication getPasswordAuthentication() {
//				return new javax.mail.PasswordAuthentication("SMTP_Marsa_Apps", "M@r$@pp$mtP26%");
//			}
//		});
//
//		try {
//			Transport bus = session.getTransport("smtp");
//			bus.connect("192.168.2.22", "SMTP_Marsa_Apps", "M@r$@pp$mtP26%");
//			
//			String fromEmail = email.getFromEmailAddress();
//			if (fromEmail == null || fromEmail.trim().isEmpty()) {
//			    fromEmail = "appinfo@marsaocean.com";
//			}
//
//			String[] toEmails = email.getToEmailAddress();
//			
//			if (toEmails != null) {
//				for (int i = 0; i < toEmails.length; i++) {
//					String currentToEmail = toEmails[i];
//					
//					if (currentToEmail == null || currentToEmail.trim().isEmpty()) {
//						continue;
//					}
//
//					Message msg = new MimeMessage(session);
//					msg.setFrom(new InternetAddress(fromEmail));
//					msg.setRecipients(Message.RecipientType.TO, new InternetAddress[]{new InternetAddress(currentToEmail)});
//
//					if (email.getCcEmailAddress() != null) {
//						InternetAddress[] ccaddress = { new InternetAddress("marsafeeders@gmail.com"),
//								new InternetAddress("kesavan@paragondynamics.in") };
//						msg.setRecipients(Message.RecipientType.CC, ccaddress);
//					}
//
//					if (email.getBccEmailAddress() != null) {
//						InternetAddress[] ccaddress = { new InternetAddress("marsafeeders@gmail.com"),
//								new InternetAddress("kesavan@paragondynamics.in") };
//						msg.setRecipients(Message.RecipientType.CC, ccaddress);
//					} else {
//						InternetAddress[] ccaddress = { new InternetAddress("marsafeeders@gmail.com"),
//								new InternetAddress("kesavan@paragondynamics.in") };
//						msg.setRecipients(Message.RecipientType.CC, ccaddress);
//					}
//
//					msg.setSubject(email.getSubject());
//					msg.setSentDate(new Date());
//
//					// ====================================================================
//					// GENERATE UNIQUE UNSUBSCRIBE LINK & CONVERT TEXT TO HTML
//					// ====================================================================
//					String bodyHtml = email.getBodyHtml();
//					String bodyText = email.getBodyText();
//					
//					String encodedEmail = URLEncoder.encode(currentToEmail, "UTF-8");
//					String encodedSubject = URLEncoder.encode(email.getSubject() != null ? email.getSubject() : "", "UTF-8");
//					
//					String unsubUrl = "http://80.227.247.14:8041/MARSALINER/app/unsubscribe/view?email=" 
//							+ encodedEmail + "&subject=" + encodedSubject;
//					
//					String unsubscribeHtml = "<br><br><hr><p style=\"font-size: 12px; color: #666; text-align: center;\">"
//							+ "If you no longer wish to receive these emails, you can "
//							+ "<a href=\"" + unsubUrl + "\">Unsubscribe</a>.</p>";
//					
//					// MAGIC FIX: If email is Plain Text, convert it to HTML so the link works!
//					if (bodyHtml == null && bodyText != null) {
//					    bodyHtml = "<div style=\"font-family: Arial, sans-serif; font-size: 14px;\">" 
//					             + bodyText.replace("\n", "<br>") 
//					             + "</div>";
//					    bodyText = null; // Clear plain text because we upgraded it to HTML
//					}
//
//					if (bodyHtml != null) {
//					    bodyHtml = bodyHtml + unsubscribeHtml;
//					}
//
//					// ====================================================================
//					// SET CONTENT AND SEND
//					// ====================================================================
//					if (!"".equals(path) && bodyHtml != null) {
//						setFileAsAttachmentWithHTML(msg, path, bodyHtml);
//						msg.saveChanges();
//						bus.sendMessage(msg, msg.getAllRecipients());
//						System.out.println("path");
//					} else if (!"".equals(path) && bodyHtml == null) {
//						setFileAsAttachment(msg, path, bodyText);
//						msg.saveChanges();
//						bus.sendMessage(msg, msg.getAllRecipients());
//						System.out.println("path");
//					} else if (bodyHtml == null && bodyText != null && "".equals(path)) {
//						setTextContent(msg, bodyText);
//						msg.saveChanges();
//						bus.sendMessage(msg, msg.getAllRecipients());
//						System.out.println("Body Text");
//					} else if ("".equals(path) && bodyHtml != null) {
//						setHTMLContent(msg, bodyHtml);
//						msg.saveChanges();
//						bus.sendMessage(msg, msg.getAllRecipients());
//						System.out.println("Body html");
//					}
//				}
//			}
//
//			bus.close();
//
//		} catch (MessagingException mex) {
//			mex.printStackTrace();
//			// sendErrorMail(mex); // Uncomment if you have this method
//			while (mex.getNextException() != null) {
//				Exception ex = mex.getNextException();
//				ex.printStackTrace();
//
//				if (!(ex instanceof MessagingException))
//					break;
//				else
//					mex = (MessagingException) ex;
//			}
//
//			throw mex;
//		} finally {
//			System.out.println("mail core smtp error");
//		}
	}

}