package com.feedertech.Schedulers;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.Properties;

import javax.mail.Folder;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.feedertech.commercial.bunkerPlatt.BunkerPlattsService;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Repository
@Component("BunkerPlattsRate")
@Async
public class BunkerPlattsRate {

	@Autowired
	SchedularSummary schedularSummary;

	@Autowired
	private BunkerPlattsService bunkerPlattsSer;

	private static String scheduleId;

	@Value("${scheduler.BunkerPlattsRate.MailRead}")
	public void setScheduleId(String val) {
		BunkerPlattsRate.scheduleId = val;
	}

	Folder inbox;

	// Constructor of the calss.

	public static String getAccessToken(String clientId, String clientSecret) throws Exception {
		// Set the token endpoint URL
		String tokenEndpoint = "https://login.microsoftonline.com/8048f916-b2e3-4b7f-b08d-17ad562448a4/oauth2/v2.0/token";
		// Replace YOUR_TENANT_ID with your actual tenant ID

		// Prepare the token request parameters
		List<BasicNameValuePair> data = new ArrayList<>();
		data.add(new BasicNameValuePair("grant_type", "client_credentials"));
		data.add(new BasicNameValuePair("client_id", clientId));
		data.add(new BasicNameValuePair("client_secret", clientSecret));
		data.add(new BasicNameValuePair("scope", "https://graph.microsoft.com/.default"));

		// Create the HTTP client and request
		HttpClient client = HttpClients.createDefault();
		HttpPost request = new HttpPost(tokenEndpoint);
		request.setHeader("Content-Type", "application/x-www-form-urlencoded");
		request.setEntity(new UrlEncodedFormEntity(data, StandardCharsets.UTF_8));

		// Send the token request and handle the response
		HttpResponse response = client.execute(request);

		if (response.getStatusLine().getStatusCode() == 200) {
			// Parse the JSON response to extract the access token
			HttpEntity entity = response.getEntity();
			BufferedReader reader = new BufferedReader(new InputStreamReader(entity.getContent()));
			StringBuilder jsonResponse = new StringBuilder();
			String line;
			while ((line = reader.readLine()) != null) {
				jsonResponse.append(line);
			}

			// Extract the access token from the JSON response
			String accessToken = jsonResponse.toString().split("\"access_token\":\"")[1].split("\"")[0];
			return accessToken;
		} else {
			throw new RuntimeException("Failed to obtain access token. HTTP Status Code: " + response.getStatusLine().getStatusCode());
		}
	}

	public void runOffice365MailRead() throws Exception {

		Connection conn = null;

		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;
		String schedularSeqId = null;
		String ip = "";
		String alert = "";

		try {

			Class.forName("org.postgresql.Driver");
			try {
				conn = DriverManager.getConnection(db, user, password);
			} catch (Exception e) {
				e.printStackTrace();
			}
			try (final DatagramSocket socket = new DatagramSocket()) {
				socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				ip = socket.getLocalAddress().getHostAddress();
			}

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

			PreparedStatement psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "BunkerPlatts - MailRead Start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			System.out.print("BunkerPlatts - MailRead Start");

			DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			Date datePrint = new Date();
			System.out.println("Before Query Exe : " + dateFormat.format(datePrint));

			String host = "outlook.office365.com";
			String userId = "support@paragondynamics.in";
			String clientId = "ee712b7c-7fd3-4a44-b57e-8a4fc768e321";
			String clientSecret = "5mj8Q~dXPoTWePjtaqgirUtcYNl86cukEXLugbsa";
			String objectId = "3cd83944-2171-4ff1-a277-59295367b649";
			objectId = "support@paragondynamics.in";
 

			String accessToken = getAccessToken(clientId, clientSecret);

			System.out.println("Access token : " + accessToken);

			String graphApiUrl = "https://graph.microsoft.com/v1.0/users/" + objectId + "/mailFolders/inbox/messages";
			alert = makeGraphApiCall(graphApiUrl, accessToken, objectId);

			psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "BunkerPlatts - MailRead end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			psl = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			String msg = "Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, alert + "-Mail Read " + msg);

			System.out.print("BunkerPlatts - MailRead End");

			datePrint = new Date();
			System.out.println("After Query Exe : " + dateFormat.format(datePrint));

			conn.close();

			System.out.println("---------------------------------------");

		} catch (Exception e) {
			System.out.println(e);
			e.printStackTrace();
			String msg = e.toString();

			// if(msg.contains("The collection \"item\" is empty.")) {
			PreparedStatement psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "BunkerPlatts - MailRead end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			// }

			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);
			throw e;
		}
	}

	private static String saveAttachments(String messageId, String accessToken, String attachmentFilePath, String objectId) throws IOException {

		String filename = "";
		// String url = "https://graph.microsoft.com/v1.0/me/messages/" +
		// messageId + "/attachments";
		String url = "https://graph.microsoft.com/v1.0/users/" + objectId + "/messages/" + messageId + "/attachments";

		try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
			HttpGet request = new HttpGet(url);
			request.setHeader("Authorization", "Bearer " + accessToken);
			request.setHeader("Accept", "application/json");

			try (CloseableHttpResponse response = httpClient.execute(request)) {
				String responseString = EntityUtils.toString(response.getEntity());
				filename = parseAndSaveAttachments(responseString, attachmentFilePath);
			}
		}
		return filename;
	}

	private static String parseAndSaveAttachments(String responseString, String attachmentFilePath) throws IOException {
		String filename = "";
		ObjectMapper objectMapper = new ObjectMapper();
		JsonNode attachmentsNode = objectMapper.readTree(responseString).get("value");

		for (JsonNode attachmentNode : attachmentsNode) {
			System.out.println("Attachment Name: " + attachmentNode.get("name").asText());
			if (attachmentNode.has("contentBytes")) {
				String contentBytes = attachmentNode.get("contentBytes").asText();
				byte[] attachmentData = Base64.getDecoder().decode(contentBytes);
				saveAttachmentToFile(attachmentNode.get("name").asText(), attachmentData, attachmentFilePath);
				filename = attachmentNode.get("name").asText();
			}
		}
		return filename;
	}

	private static void saveAttachmentToFile(String fileName, byte[] attachmentData, String attachmentFilePath) {
		File directory = new File(attachmentFilePath);
		if (!directory.exists()) {
			directory.mkdir();
		}

		try (FileOutputStream fos = new FileOutputStream(new File(directory, fileName))) {
			fos.write(attachmentData);
			System.out.println("Attachment saved as: " + fileName);
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	private String makeGraphApiCall(String apiUrl, String accessToken, String objectId) throws URISyntaxException, ClientProtocolException, IOException {
		String alert = "";
		int count = 0;
		CloseableHttpClient client = HttpClients.createDefault();

		// URI uri = new URIBuilder(apiUrl).setParameter("$top",
		// "1000").setParameter("$orderby", "receivedDateTime desc") .build();

		// Get today's date in the required format
		LocalDate today = LocalDate.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		String todayDateString = formatter.format(today);

		// URI uri = new URIBuilder(apiUrl).setParameter("$filter",
		// "receivedDateTime ge " + todayDateString + "T00:00:00Z " + "and
		// receivedDateTime lt " + todayDateString + "T23:59:59Z").build();

		String startOfDay = todayDateString + "T01:00:00Z";
		String endOfDay = todayDateString + "T23:59:59Z";

		URI uri = new URIBuilder(apiUrl).setParameter("$filter", "receivedDateTime ge " + startOfDay + " and receivedDateTime lt " + endOfDay)
				.setParameter("$orderby", "receivedDateTime desc").build();

		boolean morePages = true;

		while (morePages) {
			HttpGet httpGet = new HttpGet(uri);
			httpGet.addHeader("Authorization", "Bearer " + accessToken);

			try (CloseableHttpResponse response = client.execute(httpGet)) {
				if (response.getStatusLine().getStatusCode() == 200) {
					String responseBody = EntityUtils.toString(response.getEntity());
					ObjectMapper mapper = new ObjectMapper();
					JsonNode jsonNode = mapper.readTree(responseBody);
					JsonNode emails = jsonNode.get("value");

					// Process the emails
					if (emails.isArray()) {
						for (JsonNode messageNode : emails) {
							System.out.println("Subject: " + messageNode.get("subject").asText());
							if (messageNode.get("subject").asText().toUpperCase().contains("Platts".toUpperCase())) {
								if (messageNode.get("hasAttachments").asBoolean()) {
									System.out.println("This message has attachments.");
									try {
										String attachmentFilePath = ConfigurationProps.bunkeruploadFiles;
										String fileName = "";
										fileName = saveAttachments(messageNode.get("id").asText(), accessToken, attachmentFilePath, objectId);

										bunkerPlattsSer.uploadMailPdfFile(attachmentFilePath, fileName);
										count = 1;
									} catch (IOException e) {
										e.printStackTrace();
									}
								}
							}
						}
					}

					// Check if there is a next page
					JsonNode nextLink = jsonNode.get("@odata.nextLink");
					if (nextLink != null) {
						uri = new URI(nextLink.asText());
					} else {
						morePages = false;
					}
				} else {
					throw new RuntimeException("Graph API call failed with status code: " + response.getStatusLine().getStatusCode());
				}
			}
		}

		if (count > 0) {
			alert = "";
		} else {
			alert = "Data Not Avaiable";
		}

		return alert;
	}

	public void runMailRead() throws Exception {

		Connection conn = null;

		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;
		String schedularSeqId = null;
		String ip = "";
		
		Properties props = new Properties();
		String hostName = "imap.gmail.com";
		String userid = "marsafeeders@gmail.com";
		String mailpassword = "ofsz hrxi sqnl nruu";
		String port = "993";


//		try {
//
//			Class.forName("org.postgresql.Driver");
//			try {
//				conn = DriverManager.getConnection(db, user, password);
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//			try (final DatagramSocket socket = new DatagramSocket()) {
//				socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
//				ip = socket.getLocalAddress().getHostAddress();
//			}
//
//			ResultSet rsSeqmanual = null;
//
//			PreparedStatement pslSeqmanual = conn.prepareStatement(SchedulerQueryUtil.Get_manualSequence);
//			pslSeqmanual.setString(1, scheduleId);
//			rsSeqmanual = pslSeqmanual.executeQuery();
//			while (rsSeqmanual.next()) {
//				schedularSeqId = rsSeqmanual.getString("scheduler_id");
//				if (schedularSeqId.contains("SC")) {
//					schedularSeqId = null;
//				}
//			}
//			ResultSet rsSeq = null;
//			if (schedularSeqId == null) {
//
//				PreparedStatement pslSeq = conn.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
//				rsSeq = pslSeq.executeQuery();
//				while (rsSeq.next()) {
//					schedularSeqId = rsSeq.getString("scheduler_id");
//				}
//			}
//
//			PreparedStatement psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
//			psl.setString(1, scheduleId);
//			psl.setString(2, "BunkerPlatts - MailRead Start");
//			psl.setString(3, schedularSeqId);
//			psl.setString(4, ip);
//			psl.execute();
//
//			System.out.print("BunkerPlatts - MailRead Start");
//
//			DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//			Date datePrint = new Date();
//			System.out.println("Before Query Exe : " + dateFormat.format(datePrint));
//			
//			Store store = null;
//			Folder inbox = null;
//			Message[] messages = null;
//			// String hostName = "pop3.throwbill.com";
//			props.put("mail.smtp.host", hostName);
//			props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
//			props.put("mail.smtp.auth", true);
//			// props.put("mail.smtp.port", 995);
//			props.put("mail.smtp.port", port);
//			props.put("mail.smtp.timeout", "100000");
//			props.put("mail.smtp.connectiontimeout", "100000");
//			props.put("mail.smtp.starttls.enable", "false");
//			props.put("mail.smtp.ssl.enable", "false");
//			props.put("mail.pop3.starttls.enable", "true");
//			props.put("mail.smtp.socketFactory.fallback", "true");
//
//			MailSSLSocketFactory sf = new MailSSLSocketFactory();
//			sf.setTrustAllHosts(true);
//			props.put("mail.imap.ssl.trust", hostName);
//			props.put("mail.imap.ssl.socketFactory", sf);
//			Session session = Session.getDefaultInstance(props, null);
//			store = session.getStore("imaps");
//
//			store.connect(hostName, userid, mailpassword);
//			inbox = store.getFolder("Inbox");
//			inbox.open(Folder.READ_WRITE);
//
//			// Get today's date
//			Calendar cal = Calendar.getInstance();
//			cal.set(Calendar.HOUR_OF_DAY, 0);
//			cal.set(Calendar.MINUTE, 0);
//			cal.set(Calendar.SECOND, 0);
//			cal.set(Calendar.MILLISECOND, 0);
//			Date today = cal.getTime();
//
//			// Create a search term for today's emails
//			SearchTerm todayTerm = new SentDateTerm(SentDateTerm.EQ, today);
//
//			// Create a search term for subject
//			String subjectToSearch = "Platts Bunkerwire"; // Replace with your desired subject
//			SearchTerm subjectTerm = new SubjectTerm(subjectToSearch);
//
//			// Combine both terms
//			SearchTerm combinedTerm = new AndTerm(todayTerm, subjectTerm);
//
//			// Retrieve messages that match the search term
//			messages = inbox.search(combinedTerm);
//
//			System.out.println("No of Unread Messages : " + inbox.getUnreadMessageCount());
//
//			System.setProperty("javax.net.debug", "ssl");
//			System.out.println("---------------------------------------");
//
//			for (Message message : messages) {
//				if (message.getContent() instanceof Multipart) {
//					Multipart multipart = (Multipart) message.getContent();
//
//					for (int i = 0; i < multipart.getCount(); i++) {
//						BodyPart bodyPart = multipart.getBodyPart(i);
//
//						// Check if the body part is an attachment
//						if (Part.ATTACHMENT.equalsIgnoreCase(bodyPart.getDisposition())
//								&& bodyPart.getFileName().endsWith(".pdf")) {
//							System.out.println("Found PDF: " + bodyPart.getFileName());
//
//							// Get the input stream for the attachment
//							InputStream is = bodyPart.getInputStream();
//
//							// Use Apache PDFBox to read the PDF content
//							PDDocument document = PDDocument.load(is);
//							PDFTextStripper pdfStripper = new PDFTextStripper();
//							String pdfText = pdfStripper.getText(document);
//							String attachmentFilePath = ConfigurationProps.bunkeruploadFiles;
//							String fileName = bodyPart.getFileName();
//							// saveAttachments(pdfText, accessToken, attachmentFilePath, objectId);
//
//							// Save the PDF file to the specified directory
//							InputStream is1 = bodyPart.getInputStream();
//							File file = new File(attachmentFilePath + File.separator + bodyPart.getFileName());
//							FileOutputStream fos = new FileOutputStream(file);
//
//							byte[] buffer = new byte[4096];
//							int bytesRead;
//							while ((bytesRead = is1.read(buffer)) != -1) {
//								fos.write(buffer, 0, bytesRead);
//							}
//
//							fos.close();
//							is1.close();
//
//							System.out.println("Saved PDF to: " + file.getAbsolutePath());
//
//							bunkerPlattsSer.uploadMailPdfFile(attachmentFilePath, fileName);
//							document.close();
//							System.out.println("PDF Content: ");
//							System.out.println(pdfText);
//							System.out.println("--------------");
//						}
//					}
//				}
//			}
//
//			inbox.close(true);
//			store.close();
////				Thread.sleep(60000);
//			System.out.println(new Date());
//			
//			psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
//			psl.setString(1, scheduleId);
//			psl.setString(2, "BunkerPlatts - MailRead end");
//			psl.setString(3, schedularSeqId);
//			psl.setString(4, ip);
//			psl.execute();
//
//			psl = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
//			psl.setString(1, scheduleId);
//			psl.execute();
//			String msg = "Success";
//			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);
//
//			System.out.println("BunkerPlatts - MailRead End");
//
//			datePrint = new Date();
//			System.out.println("After Query Exe : " + dateFormat.format(datePrint));
//
//			conn.close();
//
//			System.out.println("---------------------------------------");
//		} catch (Exception e) {
//			System.out.println(e);
//			e.printStackTrace();
//			String msg = e.toString();
//
//			// if(msg.contains("The collection \"item\" is empty.")) {
//			PreparedStatement psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
//			psl.setString(1, scheduleId);
//			psl.setString(2, "BunkerPlatts - MailRead end");
//			psl.setString(3, schedularSeqId);
//			psl.setString(4, ip);
//			psl.execute();
//			// }
//
//			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);
//			throw e;
//		}
	}
	
}
