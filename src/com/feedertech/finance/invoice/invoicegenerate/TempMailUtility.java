package com.feedertech.finance.invoice.invoicegenerate;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Date;
import java.util.Properties;

import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

import com.feedertech.common.util.MailConstants;

public class TempMailUtility {

	public static void sendMail(Email email, String path) throws Exception {

		Properties props = new Properties();
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.socketFactory.port", "465");
		props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
		props.put("mail.smtp.host", MailConstants.smtpHost);
//		props.put("mail.smtp.port", MailConstants.smtpPort);

		Session session = Session.getInstance(props, new javax.mail.Authenticator() {
			@Override
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(MailConstants.senderId, MailConstants.senderPass);
			}
		});

		try {
			// Transport bus = session.getTransport("smtp");
			// bus.connect("172.168.1.6", "appsupport@marsaocean.com",
			// "feedertech9");

			// Live Server
			// bus.connect("207.126.147.11", "feedertech", "password");
			// bus.connect("eu-smtp-outbound-1.mimecast.com",
			// "appsupport@marsaocean.com", "Passw0rd");
			// Tutorial
			// bus.connect("207.126.147.11", "tutorial", "tutorial");

			// bus.connect();
			// Instantiate a message
			Message msg = new MimeMessage(session);

			// Set message attributes
			msg.setFrom(new InternetAddress(email.getFromEmailAddress()));

			int n = email.getToEmailAddress().length;
			InternetAddress[] address = new InternetAddress[n];
			for (int i = 0; i < n; i++) {
				address[i] = new InternetAddress(email.getToEmailAddress()[i]);

			}

			//
			msg.addRecipients(Message.RecipientType.TO, address);
			// Parse a comma-separated list of email addresses. Be strict.

			if (email.getCcEmailAddress() != null) {
				int ccCount = email.getCcEmailAddress().length;
				InternetAddress[] ccAddress = new InternetAddress[ccCount];
				for (int i = 0; i < ccCount; i++) {
					ccAddress[i] = new InternetAddress(email.getCcEmailAddress()[i]);
				}
				msg.addRecipients(Message.RecipientType.CC, ccAddress); // Parse
																		// comma/space-separated
			}
			// msg.setRecipients(
			// Message.RecipientType.BCC, InternetAddress.parse(to, false));

			msg.setSubject(email.getSubject());
			msg.setSentDate(new Date());

			// Set message content and send

			if (!"".equals(path)) {

				setFileAsAttachment(msg, path, email.getBodyText());
			}
			if (email.getBodyHtml() == null && email.getBodyText() != null && "".equals(path))

			{
				setTextContent(msg, email.getBodyText());
			}
			if (email.getBodyHtml() != null) {

				setHTMLContent(msg, email.getBodyHtml());
			}
			msg.saveChanges();
			Transport.send(msg);

		} catch (MessagingException mex) {
			// Prints all nested (chained) exceptions as well
			mex.printStackTrace();
			// How to access nested exceptions
			while (mex.getNextException() != null) {
				// Get next exception in chain
				Exception ex = mex.getNextException();
				ex.printStackTrace();
				if (!(ex instanceof MessagingException))
					break;
				else
					mex = (MessagingException) ex;
			}
			throw mex;
		}
		// finally added
		finally {
//			System.out.println("");
		}
		//
	}

	// A simple, single-part text/plain e-mail.
	private static void setTextContent(Message msg, String bodytext) throws MessagingException {
		// Set message content
		msg.setText(bodytext);

		// Alternate form
		msg.setContent(bodytext, "text/plain");

	}

	// Set a file as an attachment. Uses JAF FileDataSource.
	private static void setFileAsAttachment(Message msg, String filename, String bodytext) throws MessagingException {

		// Create and fill first part
		MimeBodyPart p1 = new MimeBodyPart();
		p1.setText(bodytext + " \n Please find the attached file");

		// Create second part
		MimeBodyPart p2 = new MimeBodyPart();

		// Put a file in the second part
		FileDataSource fds = new FileDataSource(filename);
		p2.setDataHandler(new DataHandler(fds));
		p2.setFileName(fds.getName());

		// Create the Multipart. Add BodyParts to it.
		Multipart mp = new MimeMultipart();
		mp.addBodyPart(p1);
		mp.addBodyPart(p2);

		// Set Multipart as the message's content
		msg.setContent(mp);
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
		msg.setDataHandler(new DataHandler(new HTMLDataSource(bodyhtml)));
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
}