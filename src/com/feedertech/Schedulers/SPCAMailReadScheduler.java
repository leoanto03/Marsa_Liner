package com.feedertech.Schedulers;

import java.io.BufferedReader;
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
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import javax.mail.Address;
import javax.mail.BodyPart;
import javax.mail.Flags;
import javax.mail.Folder;
import javax.mail.Message;
import javax.mail.Multipart;
import javax.mail.Session;
import javax.mail.Store;
import javax.mail.search.FlagTerm;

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
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.feedertech.Jsoup.HtmlToTextController;
import com.feedertech.commercial.spca.spcareport.SpcaReportQueryUtil;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.feedertech.operations.dangerousGoods.DangerousGoodsTktBean;
import com.sun.mail.util.MailSSLSocketFactory;

import microsoft.exchange.webservices.data.core.PropertySet;
import microsoft.exchange.webservices.data.core.service.item.EmailMessage;
import microsoft.exchange.webservices.data.core.service.item.Item;

@Repository
@Component("SPCAMailReadScheduler")
public class SPCAMailReadScheduler {

	private static String scheduleId;

	@Value("${scheduler.SPCAMailReadScheduler}")
	public void setScheduleId(String val) {
		SPCAMailReadScheduler.scheduleId = val;
	}
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;
	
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
    
	public void runScheduleJobMs() throws Exception {

		boolean status = false;

		Connection conn = null;
		String schedularSeqId = null;
		String db = ConfigurationProps.DBConnection;
		String dbuser = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;
		try {

			Class.forName("org.postgresql.Driver");
			conn = DriverManager.getConnection(db, dbuser, password);

			String ip;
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
			psl.setString(2, "Noon Report Mail Reading scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
	        String host = "outlook.office365.com";
	        String user = "appsupport@marsaocean.com";
	        String clientId = "e6a611f8-63cf-49df-8690-93d32ca9b404";
	        String clientSecret = "GJM8Q~Dxk7GIcb3K46dvHNEw0HPcPz1ZCaq3Dcmq";
	        String objectId = "02a018ea-e7e8-46f6-8b7c-9eeb60587a91";
	        objectId = "appsupport@marsaocean.com";

	        /* OLD
	        Application (client) ID		e6a611f8-63cf-49df-8690-93d32ca9b404
	        Object ID					02a018ea-e7e8-46f6-8b7c-9eeb60587a91
	        Directory (tenant) ID		8048f916-b2e3-4b7f-b08d-17ad562448a4
	        Secret ID					bd5cb9e1-f631-4e54-bf20-aa6cc8485272
	        Value ID: 					YFX8Q~xQ83hr5lXeJuHz_UKGj1CSp8yz9wcvqcS.
	        Secret ID: 					59b76c58-6de7-4a69-a68a-368c6ddae193
			*/

	        /* $$$$$$$$$$$$$$$$$$ NEW $$$$$$$$$$$$$$$$$$
	        Application (client) ID		e6a611f8-63cf-49df-8690-93d32ca9b404
	        Object ID					02a018ea-e7e8-46f6-8b7c-9eeb60587a91
	        Directory (tenant) ID		8048f916-b2e3-4b7f-b08d-17ad562448a4
	        Secret ID					bd5cb9e1-f631-4e54-bf20-aa6cc8485272
	        Value ID: 					ZHJ8Q~pdj_c_H7nxSwaG_xPY.0YE3YbGthCIycIR
	        Secret ID: 					5f558791-13af-4430-bebb-673055114516
			*/

			String accessToken = getAccessToken(clientId, clientSecret);
			
			System.out.println("Access token : "+accessToken);
			
		     
			  String graphApiUrl = "https://graph.microsoft.com/v1.0/users/" + objectId + "/mailFolders/inbox/messages";
	            String graphApiResponse = makeGraphApiCall(graphApiUrl, accessToken);
  
	            List<DangerousGoodsTktBean> tktCreateList = new ArrayList<>();
	            ObjectMapper objectMapper = new ObjectMapper();
	            JsonNode jsonNode = objectMapper.readTree(graphApiResponse);
	            JsonNode messagesNode = jsonNode.get("value");
	            
	            for (JsonNode messageNode : messagesNode) {
	            	
	            	DangerousGoodsTktBean rbean =  new DangerousGoodsTktBean();
	            	

            	    String frommail ="";
            	   JsonNode fromNode = messageNode.get("from");
	                if (fromNode != null) {
	                	
	                    for (JsonNode recipient : fromNode) {
	                        String receiverId = recipient.get("address").asText();
	                        if (frommail.isEmpty()) {
	                        	frommail =receiverId;
	                        }else {
	                        	frommail = frommail+","+receiverId;
	                        }
		                    }
	                }
	                
	            	    String tomail ="";
	            	   JsonNode toNode = messageNode.get("toRecipients");
		                if (toNode != null && toNode.isArray()) {
		                	
		                    for (JsonNode recipient : toNode) {
		                        String receiverId = recipient.get("emailAddress").get("address").asText();
		                        if (tomail.isEmpty()) {
			                        	tomail =receiverId;
		                        }else {
			                        	tomail = tomail+","+receiverId;
		                        }
			                    }
		                }  


						Integer id = 	jdbcTemplate.queryForInt(SpcaReportQueryUtil.MAIL_RECEIVD_ID);
						jdbcTemplate.update(SpcaReportQueryUtil.sInsertCM_RECIVD_MAILS, id,frommail,tomail,  messageNode.get("subject").asText() ) ;
		        if (messageNode.get("subject").asText().toUpperCase().contains("Noon".toUpperCase())) {
		        	
		        	//System.out.println(messagesNode);
 		             
		                String receiveDt = messageNode.get("receivedDateTime").asText();


		                ZonedDateTime utcDateTime = ZonedDateTime.parse(receiveDt, DateTimeFormatter.ISO_DATE_TIME);
		                ZonedDateTime istDateTime = utcDateTime.withZoneSameInstant(java.time.ZoneId.of("Asia/Kolkata"));
		                DateTimeFormatter istFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
		                String istFormatted = istDateTime.format(istFormatter);

		                System.out.println("Mail sub :"+messageNode.get("subject").asText());
		                
		    			String sub = messageNode.get("subject").asText();
		    			String vesselcode = "";
		    			try{
		    				vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+sub.split(":")[0].toLowerCase()+"%'",new Object[] { }, String.class);
		    			}catch(Exception e){
		    				e.printStackTrace();
		    				String[] vessl = sub.split(":")[0].split("\\s+") ;
		    				vesselcode = vessl[0];
		    				try{
		    					vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+vesselcode.toLowerCase()+"%'",new Object[] { }, String.class);
		    				}catch(Exception e1){
		    					e1.printStackTrace();
		    					if(vessl.length>1){
		    						vesselcode = vessl[1];
				    				try{
		    						vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+vesselcode.toLowerCase()+"%'",new Object[] { }, String.class);
				    				} catch(Exception e2){
				    					e2.printStackTrace();
				    				}
		    					}
		    				}
		    			}
		    			
		    			if (vesselcode != null && !vesselcode.isEmpty()) {
		    			List<String> lines= (HtmlToTextController.convertHtmlToText(messageNode.get("body").get("content").toString()));
		    			String MSG_CONTENT ="NOON "+ vesselcode+"-";
		    			Map map = new HashMap();
		    			int i =1;
		    			try {
		    			for(String line : lines){
		    				if(line.contains(":") || i<53){
		    					String values[] = line.split(":");
		    					if(values.length>1) {
//		    						map.put(values[0].substring(values[0].indexOf(".")+1), values[1].toString().trim());
		    						if(i == 33 ||i == 36 ||i == 39 || i == 42 ){
		    							String tmp = (values[1].toString().trim()).replace("â€“","-");
		    							String[] subdtl = tmp.split("-");
		    							if(subdtl!=null && subdtl.length==3) {
		    								for(String sbd : subdtl){
		    									String tmpt = sbd.trim().toUpperCase().replace("MT", "");
		    									tmpt = removeExtra(tmpt);
		    									map.put(i,CommonUtil.returnZeroForNull(tmpt));
		    									i++;
		    									MSG_CONTENT = MSG_CONTENT+"/"+sbd.trim();
		    								}	
		    							}else {
		    								map.put(i,"0");
		    								i++;
		    								map.put(i,"0");
		    								i++;
		    								map.put(i,"0");
		    								i++;
		    							}
		    						}else if(i == 21){
		    							String tmp = (values[1].toString().trim()).replace("â€“","-");
		    							String[] subdtl = tmp.split("-");
		    							String tmpt = subdtl[0].toString().trim().toUpperCase().replace("MT", "");
		    							tmpt = removeExtra(tmpt);
		    							map.put(i, tmpt);
		    							i++;
		    							MSG_CONTENT = MSG_CONTENT+"/"+values[1].toString().trim();
		    						}else if(i == 49 || i == 50 ){
		    							String tmp = values[1].toString().trim().toUpperCase().replace("MT", "");
		    							tmp = removeExtra(tmp);
		    							tmp = tmp.toUpperCase().replace("M", "");
		    							map.put(i, tmp);
		    							i++;
		    							MSG_CONTENT = MSG_CONTENT+"/"+values[1].toString().trim();
		    						}else{
		    							String tmp = values[1].toString().trim().toUpperCase().replace("MT", "");
		    							tmp = removeExtra(tmp);
		    							map.put(i, tmp);
		    							i++;
		    							MSG_CONTENT = MSG_CONTENT+"/"+values[1].toString().trim();
		    						}	
		    					}
		    				}
		    			}

		    			jdbcTemplate.update(SpcaReportQueryUtil.sInsertCM_MAIL_SUBJECT, id,  frommail,tomail, MSG_CONTENT ) ;
		    			jdbcTemplate.update(SpcaReportQueryUtil.schInsertSPcaNoon,
		    					new Object[] {id,dateFormat(map.get(3).toString()), frommail, tomail, MSG_CONTENT , 
		    							vesselcode,map.get(1).toString(),map.get(2).toString(),dateFormat(map.get(3).toString()), map.get(4).toString(),(map.get(5).toString()),  Double.parseDouble(map.get(6).toString()),  Double.parseDouble(map.get(7).toString()),Double.parseDouble(map.get(8).toString()) ,Double.parseDouble(map.get(9).toString()),    Double.parseDouble(map.get(10).toString()) ,Double.parseDouble(map.get(11).toString())
		    							,Double.parseDouble(map.get(12).toString()) ,  Double.parseDouble(map.get(13).toString()),   Double.parseDouble(map.get(14).toString()),Double.parseDouble(map.get(15).toString()),Double.parseDouble(map.get(16).toString()),map.get(17).toString(),map.get(18).toString(),map.get(19).toString(),Double.parseDouble(map.get(20).toString()),dateFormat(map.get(21).toString()),  map.get(22).toString(), 
		    							Double.parseDouble(CommonUtil.returnZeroForNull(map.get(23).toString())),  Double.parseDouble(CommonUtil.returnZeroForNull(map.get(24).toString())),Double.parseDouble(CommonUtil.returnZeroForNull(map.get(25).toString())),Double.parseDouble(CommonUtil.returnZeroForNull(map.get(26).toString())),Double.parseDouble(CommonUtil.returnZeroForNull(map.get(27).toString())),Double.parseDouble(CommonUtil.returnZeroForNull(map.get(28).toString())),Double.parseDouble(CommonUtil.returnZeroForNull(map.get(29).toString())),Double.parseDouble(CommonUtil.returnZeroForNull(map.get(30).toString())),  map.get(31).toString(),Double.parseDouble(CommonUtil.returnZeroForNull(map.get(32).toString())),   Double.parseDouble(CommonUtil.returnZeroForNull(map.get(33).toString())),
		    							 Double.parseDouble(map.get(34).toString()),Double.parseDouble(map.get(35).toString()),Double.parseDouble(map.get(36).toString()),Double.parseDouble(map.get(37).toString()),Double.parseDouble(map.get(38).toString()),Double.parseDouble(map.get(39).toString()),Double.parseDouble(map.get(40).toString()),
		    							 Double.parseDouble(map.get(41).toString()),  Double.parseDouble(map.get(42).toString()),Double.parseDouble(map.get(43).toString()),Double.parseDouble(map.get(44).toString()), Integer.parseInt(map.get(45).toString()),Integer.parseInt(map.get(46).toString()),Double.parseDouble(map.get(47).toString()),Double.parseDouble(map.get(48).toString()),Double.parseDouble(map.get(49).toString()),Double.parseDouble(map.get(50).toString()), (map.get(51).toString()) });
		    			status = true;


				} catch (Exception sqle) {
					  sqle.printStackTrace() ;
				}
		        }
 		                 }
  	            }


				psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
				psl.setString(1, scheduleId);
				psl.setString(2, "Noon Report Mail Reading scheduler End");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();

				psl = conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
				psl.setString(1, scheduleId);
				psl.execute();
				conn.close();
				
				String msg ="Success";
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
		} catch (Exception e) {
			System.out.println(e);
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
			throw e;
		} finally {
			if (conn != null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}
	}
	


	private String makeGraphApiCall(String apiUrl, String accessToken) throws URISyntaxException, ClientProtocolException, IOException {
        CloseableHttpClient client = HttpClients.createDefault();
        
        //URI uri = new URIBuilder(apiUrl).setParameter("$top", "1000").setParameter("$orderby", "receivedDateTime desc") .build();

        // Get today's date in the required format
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String todayDateString = formatter.format(today);
        
        URI uri = new URIBuilder(apiUrl).setParameter("$filter", "receivedDateTime ge " + todayDateString + "T00:00:00Z " + "and receivedDateTime lt " + todayDateString + "T23:59:59Z").build();
        
        HttpGet httpGet = new HttpGet(uri);
        httpGet.addHeader("Authorization", "Bearer " + accessToken);

        try (CloseableHttpResponse response = client.execute(httpGet)) {
            if (response.getStatusLine().getStatusCode() == 200) {
                // Read and return the API response
                return EntityUtils.toString(response.getEntity());
            } else {
                throw new RuntimeException("Graph API call failed with status code: " + response.getStatusLine().getStatusCode());
            }
        }
    }
	
	
	public void printAllMessages(Message[] msgs) throws Exception {
        for (int i = 0; i < msgs.length; i++) {
            System.out.println("MESSAGE #" + (i + 1) + ":");
            printEnvelope(msgs[i]);
        }
    }

    public void printEnvelope(Message message) throws Exception {

        Address[] a;

        if ((a = message.getFrom()) != null) {
            for (int j = 0; j < a.length; j++) {
                System.out.println("Email From : " + a[j].toString());
            }
        }

        String subject = message.getSubject();

        Date receivedDate = message.getReceivedDate();
        Date sentDate = message.getSentDate(); 

        SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");

        System.out.println("Email Subject : " + subject);

        if (receivedDate != null) {
            System.out.println("Received Date: " + df.format(receivedDate));
        }

        System.out.println("Sent Date : " + df.format(sentDate));
    }
	
	public void runScheduleJob() throws Exception {
		Properties props = new Properties();
		int retailer_id = 0;
		String userName = null;
		String emp_user_id = "";
		String userId = null;
		String hostName = "imap.gmail.com";
		String userid = "spcacapt@gmail.com";
		String password = "Paragon@321";
		String port = "993";


		try {
				Store store = null;
				Folder inbox = null;
				Message[] messages = null;
				// String hostName = "pop3.throwbill.com";
				props.put("mail.smtp.host", hostName);
				props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
				props.put("mail.smtp.auth", true);
				// props.put("mail.smtp.port", 995);
				props.put("mail.smtp.port", port);
				props.put("mail.smtp.timeout", "100000");
				props.put("mail.smtp.connectiontimeout", "100000");
				props.put("mail.smtp.starttls.enable", "false");
				props.put("mail.smtp.ssl.enable", "false");
				props.put("mail.pop3.starttls.enable", "true");
				props.put("mail.smtp.socketFactory.fallback", "true");

				MailSSLSocketFactory sf = new MailSSLSocketFactory();
				sf.setTrustAllHosts(true);
				props.put("mail.imap.ssl.trust", hostName);
				props.put("mail.imap.ssl.socketFactory", sf);
				Session session = Session.getDefaultInstance(props, null);
				store = session.getStore("imaps");
				try {

					store.connect(hostName, userid, password);
					inbox = store.getFolder("Inbox");
					inbox.open(Folder.READ_WRITE);

					Flags seen = new Flags(Flags.Flag.SEEN);// try changing this
					// to // RECENT

					// set it true or false for seen & unseen mail

					FlagTerm unseenFlagTerm = new FlagTerm(seen, false);
					messages = inbox.search(unseenFlagTerm);
					System.out.println("No of Unread Messages : " + inbox.getUnreadMessageCount());

					System.setProperty("javax.net.debug", "ssl");
				} catch (Exception e) {
					e.printStackTrace();
				}

				System.out.println("---------------------------------------");

				if (messages != null) {
					System.out.println("len" + messages.length);
					String content = "";
					for (int i = 0, n = messages.length; i < n; i++) {
						System.out.println("inside" + i);
						content = "";
						Object obj = messages[i].getContent();
						if (obj instanceof String) {
							content = obj.toString();
						}
						String toAddresses = "";
						Address[] recipients = messages[i].getRecipients(Message.RecipientType.TO);
						for (Address address : recipients) {
						    toAddresses= toAddresses.isEmpty()? address.toString() : toAddresses+","+address.toString() ;
						}
						Integer id = 	jdbcTemplate.queryForInt(SpcaReportQueryUtil.MAIL_RECEIVD_ID);
						jdbcTemplate.update(SpcaReportQueryUtil.sInsertCM_RECIVD_MAILS, id,messages[i].getFrom().toString(),toAddresses,  messages[i].getSubject() ) ;
						try {
							if(messages[i].getSubject().toLowerCase().contains("anchor")){
								saveAnchor(messages[i],id);
							}else if(messages[i].getSubject().toLowerCase().contains("atsea")){
//								saveAtsea(messages[i]);
							}else if(messages[i].getSubject().toLowerCase().contains("arr") || messages[i].getSubject().toLowerCase().contains("eosp")){
								saveArr(messages[i],id);
							}else if(messages[i].getSubject().toLowerCase().contains("bunker")){
								saveBunker(messages[i],id);
							}else if(messages[i].getSubject().toLowerCase().contains("dep")){
								saveDept(messages[i],id);
							}else if(messages[i].getSubject().toLowerCase().contains("eta")){
								saveETA(messages[i],id);
							}else if(messages[i].getSubject().toLowerCase().replace("\\s", "").contains("inport")){
								saveINPort(messages[i],id);
							}else if(messages[i].getSubject().toLowerCase().contains("noon")){
								saveNoon(messages[i],id);
							}
							
						} catch (Exception e) {
							e.printStackTrace();
						}
					}

				}
				inbox.close(true);
				store.close();
//				Thread.sleep(60000);
			System.out.println(new Date());
		} catch (Exception e) {
			System.out.println(e);
			e.printStackTrace();
			throw e;
		}
	}

	public void saveArr(Message messages,int id) {
		try {
			Object obj = messages .getContent();
			String sub = messages.getSubject();
			String vesselcode = "";
			try{
				vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+sub.split(":")[0].toLowerCase()+"%'",new Object[] { }, String.class);
			}catch(Exception e){
				e.printStackTrace();
				String[] vessl = sub.split(":")[0].split("\\s+") ;
				vesselcode = vessl[0];
				try{
					vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+vesselcode.toLowerCase()+"%'",new Object[] { }, String.class);
				}catch(Exception e1){
					e1.printStackTrace();
					if(vessl.length>1){
						vesselcode = vessl[1];
						vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+vesselcode.toLowerCase()+"%'",new Object[] { }, String.class);
					}
				}
			}
			
			String toAddresses = "";
			Address[] recipients = messages .getRecipients(Message.RecipientType.TO);
			for (Address address : recipients) {
			    toAddresses= toAddresses.isEmpty()? address.toString() : toAddresses+","+address.toString() ;
			}
			
			String content = "";
			if (obj instanceof String) {
				content = obj.toString();
			}else if (obj instanceof Multipart) {
				Multipart multiPart = (Multipart) obj;
				int multiPartCount = multiPart.getCount();
				for (int i = 0; i < multiPartCount; i++) {
					BodyPart bodyPart = multiPart.getBodyPart(i);
					if (bodyPart.isMimeType("text/*")) {
						if( !((String) bodyPart.getContent()).contains("html")){
							content = (String) bodyPart.getContent();
						}
				    }
				}
			}
			String lines[] = content.split("[\\r\\n]+");
			String MSG_CONTENT ="ARR -";
			Map map = new HashMap();
			int i =1,lineNo=1;
			for(String line : lines){
				String values[] = line.split(":");
//				map.put(values[0].substring(values[0].indexOf(".")+1), values[1].toString().trim());
				if(lineNo<18){
					if(i == 7 || i==8 || i==10 || i==12 || i==13  || i==15 || i==17 || i==20 || i==23 || i==25 || i==27 || i==29){
						String subdtl[] = values[1].toString().split("-");
						for(String sbd : subdtl){
							map.put(i, sbd.trim().replace("HRS", ""));
							i++;
							MSG_CONTENT = MSG_CONTENT+"/"+sbd.trim();
						}
					}else{
						map.put(i, (values[1].toString().trim().length()>15 ? values[1].toString().trim().substring(0, 15) : values[1].toString().trim().replace("HRS", "") ) );
						MSG_CONTENT = MSG_CONTENT+"/"+values[1].toString().trim();
						i++;
					}
					lineNo++;
				}
			}
//			System.out.println("msg :"+MSG_CONTENT);
//			Integer id = 	jdbcTemplate.queryForInt(SpcaReportQueryUtil.MAIL_SUBJECT_ID);
			jdbcTemplate.update(SpcaReportQueryUtil.sInsertCM_MAIL_SUBJECT, id,  MSG_CONTENT ) ;
//			id = 	jdbcTemplate.queryForInt(SpcaReportQueryUtil.SPCA_ID);
			jdbcTemplate.update(SpcaReportQueryUtil.schInsertSPcaArr,
					new Object[] {id,vesselcode,map.get(1).toString(),map.get(2).toString(),map.get(3).toString(),dateFormat(map.get(4).toString()),
							Double.parseDouble(map.get(5).toString()),Double.parseDouble(map.get(6).toString()),Double.parseDouble(map.get(7).toString()),Double.parseDouble(map.get(8).toString()) ,Double.parseDouble(map.get(10).toString()),Double.parseDouble(map.get(11).toString()), dateFormat(map.get(16).toString()) ,
							Double.parseDouble(map.get(17).toString()),Double.parseDouble(map.get(18).toString()),dateFormat(map.get(19).toString()),
							Double.parseDouble(map.get(20).toString()),Double.parseDouble(map.get(21).toString()), Double.parseDouble(map.get(22).toString()) , Double.parseDouble(map.get(23).toString()) ,Double.parseDouble(map.get(24).toString()), (map.get(25).toString()), (map.get(26).toString()),map.get(27).toString() ,(map.get(28).toString()), 
							(map.get(29).toString()), (map.get(30).toString()), (map.get(31).toString()) 

				});
		} catch (Exception sqle) {
			  sqle.printStackTrace() ;
		}
//		return issucces;  
	}
	
	public void saveDept(Message messages,int id) {
		try {
			String sub = messages.getSubject();
			String vesselcode = "";
			try{
				vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+sub.split(":")[0].toLowerCase()+"%'",new Object[] { }, String.class);
			}catch(Exception e){
				e.printStackTrace();
				String[] vessl = sub.split(":")[0].split("\\s+") ;
				vesselcode = vessl[0];
				try{
					vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+vesselcode.toLowerCase()+"%'",new Object[] { }, String.class);
				}catch(Exception e1){
					e1.printStackTrace();
					if(vessl.length>1){
						vesselcode = vessl[1];
						vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+vesselcode.toLowerCase()+"%'",new Object[] { }, String.class);
					}
				}
			}		
			Object obj = messages .getContent();
			String content = "";
			if (obj instanceof String) {
				content = obj.toString();
			}else if (obj instanceof Multipart) {
				Multipart multiPart = (Multipart) obj;
				int multiPartCount = multiPart.getCount();
				for (int i = 0; i < multiPartCount; i++) {
					BodyPart bodyPart = multiPart.getBodyPart(i);
					if (bodyPart.isMimeType("text/*")) {
						if( !((String) bodyPart.getContent()).contains("html")){
							content = (String) bodyPart.getContent();
						}
				    }
				}
			}
			String lines[] = content.split("[\\r\\n]+");
			String MSG_CONTENT ="DEP"+ vesselcode+"-";
			Map map = new HashMap();
			int i =1,lineNo=1;
			for(String line : lines){
				if(lineNo<29){
					String values[] = line.split(":");
//					map.put(values[0].substring(values[0].indexOf(".")+1), values[1].toString().trim());
					if(i == 6 || i==9 || i==12 || i==16 || i==16 ||i==19||i==22||i==26||i==30||i==33||i==38){
						String subdtl[] = values[1].toString().split("-");
						for(String sbd : subdtl){
							map.put(i, sbd.trim().replace("HRS", ""));
							i++;
							MSG_CONTENT = MSG_CONTENT+"/"+sbd.trim();
						}
					}else{
						map.put(i, (values[1].toString().trim().length()>15 ? values[1].toString().trim().substring(0, 15) : values[1].toString().trim().replace("HRS", "") ) );
						MSG_CONTENT = MSG_CONTENT+"/"+values[1].toString().trim();
						i++;
					}
					lineNo++;
				}
			}
//			System.out.println("msg :"+MSG_CONTENT);
			jdbcTemplate.update(SpcaReportQueryUtil.sInsertCM_MAIL_SUBJECT, id,  MSG_CONTENT ) ;
//			System.out.println(id+"~"+vesselcode+"~"+map.get(1).toString()+"~"+map.get(2).toString()+"~"+map.get(3).toString()+"~"+dateFormat(map.get(4).toString())+"~"+ (map.get(5).toString())+"~"+ (map.get(6).toString())+"~"+ (map.get(7).toString())+"~"+dateFormat(map.get(8).toString()) +"~"+ (map.get(9).toString())+"~"+ (map.get(10).toString())+"~"+  
//							dateFormat((map.get(11).toString())) +"~"+ (map.get(12).toString())+"~"+ (map.get(13).toString())+"~"+ dateFormat(map.get(14).toString())+"~"+ (map.get(15).toString())+"~"+ (map.get(16).toString())+"~"+ map.get(17).toString()+"~"+  dateFormat(map.get(18).toString()) +"~"+ (map.get(19).toString())+"~"+ (map.get(20).toString())+"~"+ (map.get(21).toString())+"~"+ map.get(21).toString()+"~"+ (map.get(22).toString())+"~"+ (map.get(23).toString())+"~"+ (map.get(24).toString())+"~"+ (map.get(25).toString())+"~"+ Integer.parseInt(map.get(26).toString())+"~"+ (map.get(27).toString())+"~"+  (map.get(28).toString()) +"~"+ (map.get(29).toString()) +"~"+Integer.parseInt(map.get(30).toString())+"~"+  Integer.parseInt(map.get(31).toString())+"~"+Integer.parseInt(map.get(32).toString())+"~"+Integer.parseInt(map.get(33).toString())+"~"+ (map.get(34).toString())+"~"+ Integer.parseInt(map.get(35).toString())+"~"+ (map.get(36).toString())+"~"+Integer.parseInt(map.get(37).toString())+"~"+Integer.parseInt(map.get(38).toString())+"~"+ (map.get(39).toString())+"~" );
			jdbcTemplate.update(SpcaReportQueryUtil.schInsertSPcaDept,
					new Object[] {id,vesselcode,map.get(1).toString(),map.get(2).toString(),map.get(3).toString(), dateFormat(map.get(4).toString()),Double.parseDouble(map.get(5).toString()),Double.parseDouble(map.get(6).toString()),Double.parseDouble(map.get(7).toString()),dateFormat(map.get(8).toString()) ,Double.parseDouble(map.get(9).toString()),Double.parseDouble(map.get(10).toString()),	dateFormat((map.get(11).toString())) , Double.parseDouble(map.get(12).toString()),Double.parseDouble(map.get(13).toString()), dateFormat(map.get(15).toString()),Double.parseDouble(map.get(16).toString()), Double.parseDouble(map.get(17).toString()), (map.get(19).toString().replaceAll("[^\\d-]", "")) ,  dateFormat(map.get(20).toString()) ,Double.parseDouble(map.get(21).toString().replaceAll("[^\\d-]", "")),Double.parseDouble(map.get(22).toString()), Double.parseDouble(map.get(23).toString()),  map.get(24).toString(),Double.parseDouble(map.get(25).toString()),Double.parseDouble(map.get(26).toString()), Double.parseDouble(map.get(27).toString()),Double.parseDouble(map.get(28).toString()), Integer.parseInt(map.get(29).toString().split("/")[0].split(",")[0] ),Double.parseDouble(map.get(30).toString().replaceAll("[^0-9]", "")), Double.parseDouble(map.get(31).toString().replaceAll("[^0-9]", "")) ,Double.parseDouble(map.get(32).toString().replaceAll("[^0-9]", "")) , Integer.parseInt(map.get(33).toString()),  Integer.parseInt(map.get(34).toString()),Integer.parseInt(map.get(35).toString()),Integer.parseInt(map.get(36).toString()),  Double.parseDouble(map.get(37).toString()),  Integer.parseInt(map.get(38).toString()),Double.parseDouble(map.get(39).toString()), Integer.parseInt(map.get(40).toString()),Integer.parseInt(map.get(41).toString()),Double.parseDouble(map.get(42).toString().replaceAll("[^0-9]", ""))});
		} catch (Exception sqle) {
			  sqle.printStackTrace() ;
		}
	}

	public void saveAnchor(Message messages,int id) {
		try {
			Object obj = messages .getContent();
			String sub = messages.getSubject();
			String vesselcode = "";
			try{
				vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+sub.split(":")[0].toLowerCase()+"%'",new Object[] { }, String.class);
			}catch(Exception e){
				e.printStackTrace();
				String[] vessl = sub.split(":")[0].split("\\s+") ;
				vesselcode = vessl[0];
				try{
					vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+vesselcode.toLowerCase()+"%'",new Object[] { }, String.class);
				}catch(Exception e1){
					e1.printStackTrace();
					if(vessl.length>1){
						vesselcode = vessl[1];
						vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+vesselcode.toLowerCase()+"%'",new Object[] { }, String.class);
					}
				}
			}
			String toAddresses = "";
			Address[] recipients = messages .getRecipients(Message.RecipientType.TO);
			for (Address address : recipients) {
			    toAddresses= toAddresses.isEmpty()? address.toString() : toAddresses+","+address.toString() ;
			}
			
			String content = "";
			if (obj instanceof String) {
				content = obj.toString();
			}else if (obj instanceof Multipart) {
				Multipart multiPart = (Multipart) obj;
				int multiPartCount = multiPart.getCount();
				for (int i = 0; i < multiPartCount; i++) {
					BodyPart bodyPart = multiPart.getBodyPart(i);
					if (bodyPart.isMimeType("text/*")) {
						if( !((String) bodyPart.getContent()).contains("html")){
							content = (String) bodyPart.getContent();
						}
				    }
				}
			}
			String lines[] = content.split("[\\r\\n]+");
			
			Map map = new HashMap();
			int i =1,lineNo=1;
			String MSG_CONTENT ="Anchr"+ vesselcode+"-";
			for(String line : lines){
				if(lineNo<9){
					String values[] = line.split(":");
//					map.put(values[0].substring(values[0].indexOf(".")+1), values[1].toString().trim());
					if(lineNo == 6 ){
						String subdtl[] = values[1].toString().split("-");
						for(String sbd : subdtl){
							map.put(i, sbd.trim().replace("HRS", ""));
							i++;
							MSG_CONTENT = MSG_CONTENT+"/"+sbd.trim();
						}
					}else{
						map.put(i, (values[1].toString().trim().length()>15 ? values[1].toString().trim().substring(0, 15) : values[1].toString().trim().replace("HRS", "") ) );
						MSG_CONTENT = MSG_CONTENT+"/"+values[1].toString().trim();
						i++;
					}
					lineNo++;
				}
			}
//			System.out.println("msg :"+MSG_CONTENT);
//			Integer id = 	jdbcTemplate.queryForInt(SpcaReportQueryUtil.MAIL_SUBJECT_ID);
//			id = 	jdbcTemplate.queryForInt(SpcaReportQueryUtil.SPCA_ID);
			jdbcTemplate.update(SpcaReportQueryUtil.sInsertCM_MAIL_SUBJECT, id,  MSG_CONTENT ) ;
			jdbcTemplate.update(SpcaReportQueryUtil.schInsertSPcaAnchor,
					new Object[] {id,messages.getFrom()[0].toString(),toAddresses,MSG_CONTENT ,vesselcode,map.get(1).toString(),map.get(3).toString(),map.get(4).toString(),(map.get(5).toString()),Double.parseDouble(map.get(6).toString()),Integer.parseInt(map.get(9).toString()),dateFormat(map.get(10).toString() ),map.get(1).toString()  });
		} catch (Exception sqle) {
			  sqle.printStackTrace() ;
		}
//		return issucces;  
	}
	
	public void saveNoon(Message messages,int id) {
		try {
			Object obj = messages.getContent();
			String sub = messages.getSubject();
			String vesselcode = "";
			try{
				vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+sub.split(":")[0].toLowerCase()+"%'",new Object[] { }, String.class);
			}catch(Exception e){
				e.printStackTrace();
				String[] vessl = sub.split(":")[0].split("\\s+") ;
				vesselcode = vessl[0];
				try{
					vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+vesselcode.toLowerCase()+"%'",new Object[] { }, String.class);
				}catch(Exception e1){
					e1.printStackTrace();
					if(vessl.length>1){
						vesselcode = vessl[1];
						vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+vesselcode.toLowerCase()+"%'",new Object[] { }, String.class);
					}
				}
			}
			
			String toAddresses = "";
			Address[] recipients = messages .getRecipients(Message.RecipientType.TO);
			for (Address address : recipients) {
			    toAddresses= toAddresses.isEmpty()? address.toString() : toAddresses+","+address.toString() ;
			}
			String content = "";
			if (obj instanceof String) {
				content = obj.toString();
			}else if (obj instanceof Multipart) {
				Multipart multiPart = (Multipart) obj;
				int multiPartCount = multiPart.getCount();
				for (int i = 0; i < multiPartCount; i++) {
					BodyPart bodyPart = multiPart.getBodyPart(i);
					if (bodyPart.isMimeType("text/*")) {
						if( !((String) bodyPart.getContent()).contains("html")){
							content = (String) bodyPart.getContent();
						}
				    }
				}
			}
			String lines[] = content.split("[\\r\\n]+");
			String MSG_CONTENT ="NOON "+ vesselcode+"-";
			Map map = new HashMap();
			int i =1;
			for(String line : lines){
				if(i<39){
					String values[] = line.split(":");
//					map.put(values[0].substring(values[0].indexOf(".")+1), values[1].toString().trim());
					if(i == 8 ||i == 10 || i == 12 || i == 14 || i == 16 || i == 20 || i == 29 || i == 32 || i == 35 ){
						String subdtl[] = values[1].toString().split("-");
						for(String sbd : subdtl){
							map.put(i, sbd.trim().replace("HRS", ""));
							i++;
							MSG_CONTENT = MSG_CONTENT+"/"+sbd.trim();
						}
					}else{
						map.put(i, values[1].toString().trim().replace("HRS", ""));
						i++;
						MSG_CONTENT = MSG_CONTENT+"/"+values[1].toString().trim();
					}
				}
			}
//			System.out.println("msg :"+MSG_CONTENT);
//			Integer id = 	jdbcTemplate.queryForInt(SpcaReportQueryUtil.MAIL_SUBJECT_ID);
			jdbcTemplate.update(SpcaReportQueryUtil.sInsertCM_MAIL_SUBJECT, id,  MSG_CONTENT ) ;
//			id = 	jdbcTemplate.queryForInt(SpcaReportQueryUtil.SPCA_ID);
			jdbcTemplate.update(SpcaReportQueryUtil.schInsertSPcaNoon,
					new Object[] {id,messages.getFrom()[0].toString(),toAddresses,   MSG_CONTENT ,  vesselcode,map.get(1).toString(),dateFormat(map.get(3).toString()), map.get(4).toString(),(map.get(5).toString()),  Double.parseDouble(map.get(6).toString()),  Double.parseDouble(map.get(7).toString()),Double.parseDouble(map.get(8).toString()) ,Double.parseDouble(map.get(9).toString()),    Double.parseDouble(map.get(10).toString()) ,Double.parseDouble(map.get(11).toString()),Double.parseDouble(map.get(14).toString()) ,  Double.parseDouble(map.get(15).toString()),   map.get(16).toString(),map.get(17).toString(),dateFormat(map.get(18).toString()),  map.get(19).toString(),Double.parseDouble(map.get(20).toString()),  Double.parseDouble(map.get(22).toString()),  map.get(23).toString(),Double.parseDouble(map.get(24).toString()),   Double.parseDouble(map.get(25).toString()),Double.parseDouble(map.get(26).toString()),  map.get(27).toString(),Double.parseDouble(map.get(28).toString()),Double.parseDouble(map.get(29).toString()),Integer.parseInt(map.get(31).toString()),  Double.parseDouble(map.get(32).toString()),    Integer.parseInt(map.get(34).toString()),Double.parseDouble(map.get(35).toString()),  Integer.parseInt(map.get(35).toString()),map.get(1).toString()});
		} catch (Exception sqle) {
			  sqle.printStackTrace() ;
		}
//		return issucces;  
	}
	
	public void saveBunker(Message messages,int id) {
		try {
			Object obj = messages .getContent();
			String sub = messages.getSubject();
			String vesselcode = "";
			try{
				vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+sub.split(":")[0].toLowerCase()+"%'",new Object[] { }, String.class);
			}catch(Exception e){
				e.printStackTrace();
				String[] vessl = sub.split(":")[0].split("\\s+") ;
				vesselcode = vessl[0];
				try{
					vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+vesselcode.toLowerCase()+"%'",new Object[] { }, String.class);
				}catch(Exception e1){
					e1.printStackTrace();
					if(vessl.length>1){
						vesselcode = vessl[1];
						vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+vesselcode.toLowerCase()+"%'",new Object[] { }, String.class);
					}
				}
			}
			
			String toAddresses = "";
			Address[] recipients = messages .getRecipients(Message.RecipientType.TO);
			for (Address address : recipients) {
			    toAddresses= toAddresses.isEmpty()? address.toString() : toAddresses+","+address.toString() ;
			}
			String content = "";
			if (obj instanceof String) {
				content = obj.toString();
			}else if (obj instanceof Multipart) {
				Multipart multiPart = (Multipart) obj;
				int multiPartCount = multiPart.getCount();
				for (int i = 0; i < multiPartCount; i++) {
					BodyPart bodyPart = multiPart.getBodyPart(i);
					if (bodyPart.isMimeType("text/*")) {
						if( !((String) bodyPart.getContent()).contains("html")){
							content = (String) bodyPart.getContent();
						}
				    }
				}
			}
			String lines[] = content.split("[\\r\\n]+");
			String MSG_CONTENT ="BUNK "+ vesselcode+"-";
			Map map = new HashMap();
			int i =1;
			for(String line : lines){
				if(i<11){
					String values[] = line.split(":");
//					map.put(values[0].substring(values[0].indexOf(".")+1), values[1].toString().trim());
					if(i == 4 ||i == 9 ){
						String subdtl[] = values[1].toString().split("-");
						for(String sbd : subdtl){
							map.put(i, sbd.trim().replace("HRS", ""));
							i++;
							MSG_CONTENT = MSG_CONTENT+"/"+sbd.trim();
						}
					}else{
						map.put(i, values[1].toString().trim().replace("HRS", ""));
						i++;
						MSG_CONTENT = MSG_CONTENT+"/"+values[1].toString().trim();
					}
				}
			}
//			System.out.println("msg :"+MSG_CONTENT);
//			Integer id = 	jdbcTemplate.queryForInt(SpcaReportQueryUtil.MAIL_SUBJECT_ID);
			jdbcTemplate.update(SpcaReportQueryUtil.sInsertCM_MAIL_SUBJECT, id,  MSG_CONTENT ) ;
//			id = 	jdbcTemplate.queryForInt(SpcaReportQueryUtil.SPCA_ID);
			jdbcTemplate.update(SpcaReportQueryUtil.schInsertSPcaBunker,
					new Object[] {id,messages.getFrom()[0].toString(),toAddresses,MSG_CONTENT ,vesselcode,map.get(1).toString(),dateFormat(map.get(2).toString()),map.get(3).toString(),(map.get(4).toString()),Double.parseDouble(map.get(5).toString()),Double.parseDouble(map.get(6).toString()),Double.parseDouble(map.get(8).toString()) ,dateFormat(map.get(9).toString()), map.get(10).toString() ,  map.get(1).toString()   });
		} catch (Exception sqle) {
			  sqle.printStackTrace() ;
		}
//		return issucces;  
	}
	
	public void saveETA(Message messages,int id) {
		try {
			Object obj = messages .getContent();
			String sub = messages.getSubject();
			String vesselcode = "";
			try{
				vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+sub.split(":")[0].toLowerCase()+"%'",new Object[] { }, String.class);
			}catch(Exception e){
				e.printStackTrace();
				String[] vessl = sub.split(":")[0].split("\\s+") ;
				vesselcode = vessl[0];
				try{
					vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+vesselcode.toLowerCase()+"%'",new Object[] { }, String.class);
				}catch(Exception e1){
					e1.printStackTrace();
					if(vessl.length>1){
						vesselcode = vessl[1];
						vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+vesselcode.toLowerCase()+"%'",new Object[] { }, String.class);
					}
				}
			}			
			String toAddresses = "";
			Address[] recipients = messages .getRecipients(Message.RecipientType.TO);
			for (Address address : recipients) {
			    toAddresses= toAddresses.isEmpty()? address.toString() : toAddresses+","+address.toString() ;
			}
			String content = "";
			if (obj instanceof String) {
				content = obj.toString();
			}else if (obj instanceof Multipart) {
				Multipart multiPart = (Multipart) obj;
				int multiPartCount = multiPart.getCount();
				for (int i = 0; i < multiPartCount; i++) {
					BodyPart bodyPart = multiPart.getBodyPart(i);
					if (bodyPart.isMimeType("text/*")) {
						if( !((String) bodyPart.getContent()).contains("html")){
							content = (String) bodyPart.getContent();
						}
				    }
				}
			}
			String lines[] = content.split("[\\r\\n]+");
			String MSG_CONTENT ="ETA "+ vesselcode+"-";
			Map map = new HashMap();
			int i =1;
			for(String line : lines){
				if(i<11){
					String values[] = line.split(":");
						map.put(i, values[1].toString().trim().replace("HRS", ""));
						i++;
						MSG_CONTENT = MSG_CONTENT+"/"+values[1].toString().trim();
				}
			}
//			System.out.println("msg :"+MSG_CONTENT);
//			Integer id = 	jdbcTemplate.queryForInt(SpcaReportQueryUtil.MAIL_SUBJECT_ID);
			jdbcTemplate.update(SpcaReportQueryUtil.sInsertCM_MAIL_SUBJECT, id,  MSG_CONTENT ) ;
//			id = 	jdbcTemplate.queryForInt(SpcaReportQueryUtil.SPCA_ID);
			jdbcTemplate.update(SpcaReportQueryUtil.schInsertSPcaETA,
					new Object[] {id,messages.getFrom()[0].toString(),toAddresses,MSG_CONTENT ,vesselcode,map.get(1).toString(),map.get(3).toString(),dateFormat(map.get(4).toString()),Double.parseDouble(map.get(5).toString()),Double.parseDouble(map.get(6).toString()) ,  map.get(1).toString()   });
		} catch (Exception sqle) {
			  sqle.printStackTrace() ;
		}
//		return issucces;  
	}
	
	public void saveINPort(Message messages,int id) {
		try {
			Object obj = messages .getContent();
			String sub = messages.getSubject();
			String vesselcode = "";
			try{
				vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+sub.split(":")[0].toLowerCase()+"%'",new Object[] { }, String.class);
			}catch(Exception e){
				e.printStackTrace();
				String[] vessl = sub.split(":")[0].split("\\s+") ;
				vesselcode = vessl[0];
				try{
					vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+vesselcode.toLowerCase()+"%'",new Object[] { }, String.class);
				}catch(Exception e1){
					e1.printStackTrace();
					if(vessl.length>1){
						vesselcode = vessl[1];
						vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+vesselcode.toLowerCase()+"%'",new Object[] { }, String.class);
					}
				}
			}
			
			String toAddresses = "";
			Address[] recipients = messages .getRecipients(Message.RecipientType.TO);
			for (Address address : recipients) {
			    toAddresses= toAddresses.isEmpty()? address.toString() : toAddresses+","+address.toString() ;
			}
			String content = "";
			if (obj instanceof String) {
				content = obj.toString();
			}else if (obj instanceof Multipart) {
				Multipart multiPart = (Multipart) obj;
				int multiPartCount = multiPart.getCount();
				for (int i = 0; i < multiPartCount; i++) {
					BodyPart bodyPart = multiPart.getBodyPart(i);
					if (bodyPart.isMimeType("text/*")) {
						if( !((String) bodyPart.getContent()).contains("html")){
							content = (String) bodyPart.getContent();
						}
				    }
				}
			}
			String lines[] = content.split("[\\r\\n]+");
			String MSG_CONTENT ="INP "+ vesselcode+"-";
			Map map = new HashMap();
			int i =1;
			for(String line : lines){
				if(i<13){
					String values[] = line.split(":");
					if(i == 7 ){
						String subdtl[] = values[1].toString().split("-");
						for(String sbd : subdtl){
							map.put(i, sbd.trim().replace("HRS", ""));
							i++;
							MSG_CONTENT = MSG_CONTENT+"/"+sbd.trim();
						}
					}else{
						map.put(i, values[1].toString().trim().replace("HRS", ""));
						i++;
						MSG_CONTENT = MSG_CONTENT+"/"+values[1].toString().trim();
					}
				}
			}
//			System.out.println("msg :"+MSG_CONTENT);
//			Integer id = 	jdbcTemplate.queryForInt(SpcaReportQueryUtil.MAIL_SUBJECT_ID);
			jdbcTemplate.update(SpcaReportQueryUtil.sInsertCM_MAIL_SUBJECT, id,  MSG_CONTENT ) ;
//			id = 	jdbcTemplate.queryForInt(SpcaReportQueryUtil.SPCA_ID);
			jdbcTemplate.update(SpcaReportQueryUtil.schInsertSPcaInPort,
					new Object[] {id,messages.getFrom()[0].toString(),toAddresses,MSG_CONTENT ,vesselcode,map.get(1).toString(),map.get(3).toString(),Integer.parseInt(map.get(4).toString()),Integer.parseInt(map.get(5).toString()),Integer.parseInt(map.get(6).toString()) ,Double.parseDouble(map.get(7).toString()),Integer.parseInt(map.get(10).toString()) ,dateFormat(map.get(11).toString()) ,map.get(1).toString()   });
		} catch (Exception sqle) {
			  sqle.printStackTrace() ;
		}
//		return issucces;  
	}
	
	private static String dateFormat(String date1) {
		String date = "";
		try {
		      date =date1.replace("/", "-").replace(":", "");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return date;
	}
	
	public boolean saveNoon(Item messages,int id, PropertySet itempropertyset) {
		boolean status = false;
		try {
			
			messages.load(itempropertyset);
//			if(messages instanceof EmailMessage) {
//				EmailMessage emailMessage = ((EmailMessage) messages);
//				System.out.println( emailMessage.getBody());
//				
//			}
//			System.out.println( messages.getBody());
			String content = ( messages.getBody().toString());
			String sub = messages.getSubject();
			String vesselcode = "";
			try{
				vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+sub.split(":")[0].toLowerCase()+"%'",new Object[] { }, String.class);
			}catch(Exception e){
				e.printStackTrace();
				String[] vessl = sub.split(":")[0].split("\\s+") ;
				vesselcode = vessl[0];
				try{
					vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+vesselcode.toLowerCase()+"%'",new Object[] { }, String.class);
				}catch(Exception e1){
					e1.printStackTrace();
					if(vessl.length>1){
						vesselcode = vessl[1];
						vesselcode = jdbcTemplate.queryForObject(	"select vessel_code from vessel_master  where lower(vessel_name)  like '%"+vesselcode.toLowerCase()+"%'",new Object[] { }, String.class);
					}
				}
			}
			
			String toAddresses = "";
			toAddresses = ((EmailMessage) messages).getToRecipients().toString();
//			Address[] recipients = messages .getDisplayTo()Recipients(Message.RecipientType.TO);
//			for (Address address : recipients) {
//			    toAddresses= toAddresses.isEmpty()? address.toString() : toAddresses+","+address.toString() ;
//			}
//			String content = "";
//			if (obj instanceof Text) {
//				content = obj.toString();
//			}else if (obj instanceof Multipart) {
//				Multipart multiPart = (Multipart) obj;
//				int multiPartCount = multiPart.getCount();
//				for (int i = 0; i < multiPartCount; i++) {
//					BodyPart bodyPart = multiPart.getBodyPart(i);
//					if (bodyPart.isMimeType("text/*")) {
//						if( !((String) bodyPart.getContent()).contains("html")){
//							content = (String) bodyPart.getContent();
//						}
//				    }
//				}
//			}
			String lines[] = content.split("[\\r\\n]+");
			String MSG_CONTENT ="NOON "+ vesselcode+"-";
			Map map = new HashMap();
			int i =1;
			for(String line : lines){
				if(line.contains(":") || i<53){
					String values[] = line.split(":");
					if(values.length>1) {
//						map.put(values[0].substring(values[0].indexOf(".")+1), values[1].toString().trim());
						if(i == 33 ||i == 36 ||i == 39 || i == 42 ){
							String tmp = (values[1].toString().trim()).replace("–","-");
							String[] subdtl = tmp.split("-");
							if(subdtl!=null && subdtl.length==3) {
								for(String sbd : subdtl){
									String tmpt = sbd.trim().toUpperCase().replace("MT", "");
									tmpt = removeExtra(tmpt);
									map.put(i,CommonUtil.returnZeroForNull(tmpt));
									i++;
									MSG_CONTENT = MSG_CONTENT+"/"+sbd.trim();
								}	
							}else {
								map.put(i,"0");
								i++;
								map.put(i,"0");
								i++;
								map.put(i,"0");
								i++;
							}
						}else if(i == 21){
							String tmp = (values[1].toString().trim()).replace("–","-");
							String[] subdtl = tmp.split("-");
							String tmpt = subdtl[0].toString().trim().toUpperCase().replace("MT", "");
							tmpt = removeExtra(tmpt);
							map.put(i, tmpt);
							i++;
							MSG_CONTENT = MSG_CONTENT+"/"+values[1].toString().trim();
						}else if(i == 49 || i == 50 ){
							String tmp = values[1].toString().trim().toUpperCase().replace("MT", "");
							tmp = removeExtra(tmp);
							tmp = tmp.toUpperCase().replace("M", "");
							map.put(i, tmp);
							i++;
							MSG_CONTENT = MSG_CONTENT+"/"+values[1].toString().trim();
						}else{
							String tmp = values[1].toString().trim().toUpperCase().replace("MT", "");
							tmp = removeExtra(tmp);
							map.put(i, tmp);
							i++;
							MSG_CONTENT = MSG_CONTENT+"/"+values[1].toString().trim();
						}	
					}
				}
			}
//			System.out.println("msg :"+MSG_CONTENT);
//			Integer id = 	jdbcTemplate.queryForInt(SpcaReportQueryUtil.MAIL_SUBJECT_ID);
			jdbcTemplate.update(SpcaReportQueryUtil.sInsertCM_MAIL_SUBJECT, id,  MSG_CONTENT ) ;
//			id = 	jdbcTemplate.queryForInt(SpcaReportQueryUtil.SPCA_ID);
			jdbcTemplate.update(SpcaReportQueryUtil.schInsertSPcaNoon,
					new Object[] {id,dateFormat(map.get(3).toString()),((EmailMessage) messages).getFrom().toString(),toAddresses,   MSG_CONTENT , 
							vesselcode,map.get(1).toString(),map.get(2).toString(),dateFormat(map.get(3).toString()), map.get(4).toString(),(map.get(5).toString()),  Double.parseDouble(map.get(6).toString()),  Double.parseDouble(map.get(7).toString()),Double.parseDouble(map.get(8).toString()) ,Double.parseDouble(map.get(9).toString()),    Double.parseDouble(map.get(10).toString()) ,Double.parseDouble(map.get(11).toString())
							,Double.parseDouble(map.get(12).toString()) ,  Double.parseDouble(map.get(13).toString()),   Double.parseDouble(map.get(14).toString()),Double.parseDouble(map.get(15).toString()),Double.parseDouble(map.get(16).toString()),map.get(17).toString(),map.get(18).toString(),map.get(19).toString(),Double.parseDouble(map.get(20).toString()),dateFormat(map.get(21).toString()),  map.get(22).toString(), 
							Double.parseDouble(CommonUtil.returnZeroForNull(map.get(23).toString())),  Double.parseDouble(CommonUtil.returnZeroForNull(map.get(24).toString())),Double.parseDouble(CommonUtil.returnZeroForNull(map.get(25).toString())),Double.parseDouble(CommonUtil.returnZeroForNull(map.get(26).toString())),Double.parseDouble(CommonUtil.returnZeroForNull(map.get(27).toString())),Double.parseDouble(CommonUtil.returnZeroForNull(map.get(28).toString())),Double.parseDouble(CommonUtil.returnZeroForNull(map.get(29).toString())),Double.parseDouble(CommonUtil.returnZeroForNull(map.get(30).toString())),  map.get(31).toString(),Double.parseDouble(CommonUtil.returnZeroForNull(map.get(32).toString())),   Double.parseDouble(CommonUtil.returnZeroForNull(map.get(33).toString())),
							 Double.parseDouble(map.get(34).toString()),Double.parseDouble(map.get(35).toString()),Double.parseDouble(map.get(36).toString()),Double.parseDouble(map.get(37).toString()),Double.parseDouble(map.get(38).toString()),Double.parseDouble(map.get(39).toString()),Double.parseDouble(map.get(40).toString()),
							 Double.parseDouble(map.get(41).toString()),  Double.parseDouble(map.get(42).toString()),Double.parseDouble(map.get(43).toString()),Double.parseDouble(map.get(44).toString()), Integer.parseInt(map.get(45).toString()),Integer.parseInt(map.get(46).toString()),Double.parseDouble(map.get(47).toString()),Double.parseDouble(map.get(48).toString()),Double.parseDouble(map.get(49).toString()),Double.parseDouble(map.get(50).toString()), (map.get(51).toString()) });
			status = true;
		} catch (Exception sqle) {
			  sqle.printStackTrace() ;
		}
		return status;  
	}
	
	String removeExtra(String tmp) {
		try {
				tmp = tmp.toUpperCase().replace("KTS", "");
				tmp = tmp.toUpperCase().replace("KNS", "");
				tmp = tmp.toUpperCase().replace("KW", "");
				tmp = tmp.toUpperCase().replace("HRS", "");
				tmp = tmp.toUpperCase().replace("TEU", "");
				tmp = tmp.toUpperCase().replace("TEUS", "");
				tmp = tmp.toUpperCase().replace("BAR", "");
				tmp = tmp.toUpperCase().replace("DEG C", "");
				tmp = tmp.toUpperCase().replace("N.A", "0");
				tmp = tmp.toUpperCase().replace("NM", "");
				tmp = tmp.toUpperCase().replace("N/A", "0");
				tmp = tmp.toUpperCase().replace("NA", "0");
				tmp = tmp.toUpperCase().replace("NIL", "0");
				tmp = tmp.trim();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return tmp;
	}
	
}
