package com.feedertech.Schedulers;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDate;
import java.time.Month;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
import com.feedertech.commercial.bunkerPlatt.BunkerPlattsService;
import com.feedertech.commercial.bunkerRequest.BunkerRequestQueryUtil;
import com.feedertech.commercial.spca.spcareport.SpcaReportQueryUtil;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.operations.dangerousGoods.DangerousGoodsTktBean;

@Repository
@Component("Bunkerrobinsert")
public class Bunkerrobinsert {

	@Autowired
	SchedularSummary schedularSummary;

	@Autowired
	private BunkerPlattsService BunkerPlattsService;
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	private static String scheduleId;

	@Value("${scheduler.Bunkerrobinsert.MailRead}")
	public void setScheduleId(String val) {
		Bunkerrobinsert.scheduleId = val;
	}

	/*public void runMailRead() throws Exception {

		Connection conn = null;

		String db = ConfigurationProps.DBConnection;
		String user = ConfigurationProps.DBuserName;
		String password = ConfigurationProps.DBpassword;
		String schedularSeqId = null;
		String ip= "";

		try {

			Class.forName("org.postgresql.Driver");
			try {
			conn = DriverManager.getConnection(db, user, password);
			}catch(Exception e) {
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

			ExchangeService service = new ExchangeService(ExchangeVersion.Exchange2010_SP2);
			service.setUrl(new URI("https://webmail.simatech.com/EWS/Exchange.asmx"));
			ExchangeCredentials credentials = new WebCredentials("support1", "Gopes$12345");
			service.setCredentials(credentials);

			ItemView view = new ItemView(1000);
			view.getOrderBy().add(ItemSchema.DateTimeReceived, SortDirection.Descending);

			// Setting up the date
			Calendar localCalendar = Calendar.getInstance();
			localCalendar.add(Calendar.DATE, -5);

			Date time = localCalendar.getTime();

			// Get the current time
			Date currentTime = new Date();
			
			// Filter for emails received on today
			//SearchFilter dateFilter = new SearchFilter.SearchFilterCollection(LogicalOperator.And, new SearchFilter.IsGreaterThanOrEqualTo(ItemSchema.DateTimeReceived, time)); // ,new
																																												// SearchFilter.IsLessThanOrEqualTo(ItemSchema.DateTimeReceived,
			SearchFilter dateFilter = new SearchFilter.SearchFilterCollection(LogicalOperator.And,
				    new SearchFilter.IsGreaterThanOrEqualTo(ItemSchema.DateTimeReceived, time),
				    new SearchFilter.IsLessThanOrEqualTo(ItemSchema.DateTimeReceived, currentTime)
				);																																									// date.plusDays(1))

			SearchFilter subjectFilter = new SearchFilter.ContainsSubstring(ItemSchema.Subject, "SM MAHI:-Month End Bunker ROB Report");

			// Combine the date filter and subject filter using AND operator
			SearchFilter searchFilter = new SearchFilter.SearchFilterCollection(LogicalOperator.And, dateFilter, subjectFilter);

			FindItemsResults<Item> findResults = service.findItems(WellKnownFolderName.Inbox, searchFilter, view);
			service.loadPropertiesForItems(findResults, new PropertySet(BasePropertySet.FirstClassProperties, EmailMessageSchema.Body));

			try {

				for (Item item : findResults.getItems()) {
				    if (item instanceof EmailMessage) {
				        EmailMessage emailMessage = (EmailMessage) item;

				        // Access the body content
				        String bodyContent = emailMessage.getBody().toString();
				        
				        String plainText = removeHtmlTags(bodyContent);
				      
						String bunker_id = ""; 
				        
				       
				        String vesselName = extractSubstring(plainText, "Vessel Name: ", "VLSFO");
				        System.out.println("Vessel Name: " + vesselName);

				        // Extract VLSFO
				        String vlsfo = extractSubstring(plainText, "VLSFO : ", " MT");
				        System.out.println("VLSFO: " + vlsfo);

				        // Extract LSMGO
				        String lsmgo = extractSubstring(plainText, " LSMGO: ", " MT");
				        System.out.println("LSMGO: " + lsmgo);
				        
				        // Extract LSMGO
				        String hshfo = extractSubstring(plainText, "HSHFO: ", " MT");
				        System.out.println("HSHFO: " + hshfo);
				        
				        // Extract LSMGO
				        String mgo = extractSubstring(plainText, " MGO: ", " MT");
				        System.out.println("MGO: " + mgo);
				        System.out.println("Email Body Content: " + plainText);
				        
				     
				        if(vlsfo==null){
				        	vlsfo="0";
				        } 
				        if(lsmgo==null){
				        	lsmgo="0";
				        } 
				        if(hshfo==null){
				        	hshfo="0";
				        } 
				        if(mgo==null){
				        	mgo="0";
				        }
				        
						
				        bunker_id = jdbcTemplate.queryForObject(BunkerRequestQueryUtil.Bunker_Rob_id, String.class); 
						int save = jdbcTemplate.update(BunkerRequestQueryUtil.addbunker_rob_entry,
								new Object[] { bunker_id,"SM MAHI", " ",
										" ",Double.parseDouble(lsmgo),Double.parseDouble(mgo),Double.parseDouble(vlsfo),Double.parseDouble(hshfo),"31/12/2023","M001"});
				       
				        

				    }
				}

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
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);

				System.out.print("BunkerPlatts - MailRead End");
				conn.close();
			} catch (Exception e) {
				e.printStackTrace();
				String msg = e.toString();
				
				psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
				psl.setString(1, scheduleId);
				psl.setString(2, "BunkerPlatts - MailRead end");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();

				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);
			}

			System.out.println("---------------------------------------");

		} catch (Exception e) {
			System.out.println(e);
			e.printStackTrace();
			String msg = e.toString();
			
			if(msg.contains("The collection \"item\" is empty.")) {
			PreparedStatement psl = conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "BunkerPlatts - MailRead end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			}

			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, msg);
			throw e;
		}
	}*/
	
	
	
	public void runMailRead() throws Exception {


		try {
				String receivedDate;
				Date rDate;
				// String hostName = "pop3.throwbill.com";
				
				   String host = "outlook.office365.com";
			        String user = "appsupport@marsaocean.com";
			        String clientId = "e6a611f8-63cf-49df-8690-93d32ca9b404";
			        String clientSecret = "ZHJ8Q~pdj_c_H7nxSwaG_xPY.0YE3YbGthCIycIR";
			        String objectId = "02a018ea-e7e8-46f6-8b7c-9eeb60587a91";
			        objectId = "appsupport@marsaocean.com";
			        
			        
		        
				String accessToken = getAccessToken(clientId, clientSecret);
				
				System.out.println("Access token : "+accessToken);
				
				  String graphApiUrl = "https://graph.microsoft.com/v1.0/users/" + objectId + "/mailFolders/inbox/messages";
		            String graphApiResponse = makeGraphApiCall(graphApiUrl, accessToken);
		           
		            LocalDate hardcodedDate = LocalDate.of(2023, Month.DECEMBER, 20);

		            // Get the current date and time
		            Instant currentInstant = hardcodedDate.atStartOfDay(ZoneOffset.UTC).toInstant();
;
		            OffsetDateTime currentDateTime = OffsetDateTime.ofInstant(currentInstant, ZoneId.systemDefault());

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
			        if (messageNode.get("subject").asText().toUpperCase().contains("Month End Bunker".toUpperCase())) {
			        	
			        	String receiveDt = messageNode.get("receivedDateTime").asText();


		                ZonedDateTime utcDateTime = ZonedDateTime.parse(receiveDt, DateTimeFormatter.ISO_DATE_TIME);
		                ZonedDateTime istDateTime = utcDateTime.withZoneSameInstant(java.time.ZoneId.of("Asia/Kolkata"));
		                DateTimeFormatter istFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
		                String istFormatted = istDateTime.format(istFormatter);

		                System.out.println("Mail sub :"+messageNode.get("subject").asText());
		                
		                String sub = messageNode.get("subject").asText();
		                
		    			List<String> lines= (HtmlToTextController.convertHtmlToText(messageNode.get("body").get("content").toString()));
		    			Map map = new HashMap();
		    			int i =1;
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
		    									//MSG_CONTENT = MSG_CONTENT+"/"+sbd.trim();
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
		    						//	i++;
		    					//		MSG_CONTENT = MSG_CONTENT+"/"+values[1].toString().trim();
		    						}else if(i == 49 || i == 50 ){
		    							String tmp = values[1].toString().trim().toUpperCase().replace("MT", "");
		    							tmp = removeExtra(tmp);
		    							tmp = tmp.toUpperCase().replace("M", "");
		    							map.put(i, tmp);
		    							i++;
		    						//	MSG_CONTENT = MSG_CONTENT+"/"+values[1].toString().trim();
		    						}
		    						/*else if(i ==1){
		    							String tmp = values[1].toString().trim().toUpperCase().replace("AT 23", "");
		    							tmp = removeExtra(tmp);
		    							
		    							map.put(i, tmp);
		    							i++;
		    						//	MSG_CONTENT = MSG_CONTENT+"/"+values[1].toString().trim();
		    						}*/
		    						else{
		    							String tmp = values[1].toString().trim().toUpperCase().replace("MT", "");
		    							tmp = removeExtra(tmp);
		    							map.put(i, tmp);
		    							i++;
		    						//	MSG_CONTENT = MSG_CONTENT+"/"+values[1].toString().trim();
		    						}	
		    					}
		    				}
		    			}
		    			
		    			String query = "set datestyle to DMY";
		    			jdbcTemplate.execute(query);
		    			
		    			String bunker_id = jdbcTemplate.queryForObject(BunkerRequestQueryUtil.Bunker_Rob_id, String.class); 
						int save = jdbcTemplate.update(BunkerRequestQueryUtil.addbunker_rob_entry,
								new Object[] { bunker_id,map.get(2).toString(), " ",
										" ",Double.parseDouble(map.get(4).toString()),Double.parseDouble(map.get(6).toString()),Double.parseDouble(map.get(3).toString()),Double.parseDouble(map.get(5).toString()),"31-01-2024 00:00:00","M001"});

						
						
						
						
						
			        }
			        
			        
		            }
		            
		            
				
			/*	ExchangeService service = new ExchangeService(ExchangeVersion.Exchange2010_SP2);
				service.setUrl(new URI("https://webmail.simatech.com/EWS/Exchange.asmx"));
				ExchangeCredentials credentials = new WebCredentials("vslreports.marsa", "11122233334");
				service.setCredentials(credentials);
				
//				System.out.println(service.getUrl());

				PropertySet itempropertyset = new PropertySet(BasePropertySet.FirstClassProperties);
				itempropertyset.setRequestedBodyType( BodyType.Text) ;
				ItemView view = new ItemView(500);
				view.setPropertySet(itempropertyset);
				view.getOrderBy().add(ItemSchema.DateTimeReceived, SortDirection.Descending);
				
				// Setting up the date
				Calendar localCalendar = Calendar.getInstance();
				localCalendar.add(Calendar.DATE, -5);

				Date time = localCalendar.getTime();

				// Get the current time
				Date currentTime = new Date();
				
				// view.set PropertySet(new PropertySet(BasePropertySet.IdOnly,
				// ItemSchema.Subject, ItemSchema.DateTimeReceived,
				// BasePropertySet.));
				//SearchFilter sf = new SearchFilter.SearchFilterCollection(LogicalOperator.And, new SearchFilter.IsEqualTo(EmailMessageSchema.IsRead, false));
				SearchFilter sf = new SearchFilter.SearchFilterCollection(LogicalOperator.And,
					    new SearchFilter.IsGreaterThanOrEqualTo(ItemSchema.DateTimeReceived, time),
					    new SearchFilter.IsLessThanOrEqualTo(ItemSchema.DateTimeReceived, currentTime)
					);																																									// date.plusDays(1))

//				FindItemsResults<Item> findResults = service.findItems(WellKnownFolderName.Inbox, sf, new ItemView(100));
				FindItemsResults<Item> findResults = service.findItems(WellKnownFolderName.Inbox, sf,view);

				try {

					
					

						for (Item item : findResults) {
							String d = item.getDateTimeReceived().toString();
							Date v_date = new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy", Locale.ENGLISH).parse(d);
							DateFormat format1 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
							receivedDate = format1.format(v_date);
							String sender = ((EmailMessage) item).getSender().getName();
							rDate = format1.parse(receivedDate);
						    if (item instanceof EmailMessage) {
						        EmailMessage emailMessage = (EmailMessage) item;

						        // Access the body content
						        String bodyContent = emailMessage.getBody().toString();
						        
						        String plainText = removeHtmlTags(bodyContent);
						      
								String bunker_id = ""; 
						        
						       
						        String vesselName = extractSubstring(plainText, "Vessel Name: ", "VLSFO");
						        System.out.println("Vessel Name: " + vesselName);

						        // Extract VLSFO
						        String vlsfo = extractSubstring(plainText, "VLSFO : ", " MT");
						        System.out.println("VLSFO: " + vlsfo);

						        // Extract LSMGO
						        String lsmgo = extractSubstring(plainText, " LSMGO: ", " MT");
						        System.out.println("LSMGO: " + lsmgo);
						        
						        // Extract LSMGOR
						        String hshfo = extractSubstring(plainText, "HSHFO: ", " MT");
						        System.out.println("HSHFO: " + hshfo);
						        
						        // Extract LSMGO
						        String mgo = extractSubstring(plainText, " MGO: ", " MT");
						        System.out.println("MGO: " + mgo);
						        System.out.println("Email Body Content: " + plainText);
						    }
						}
							
						} catch (Exception e) {
							e.printStackTrace();
						}*/
					


					System.setProperty("javax.net.debug", "ssl");
				} catch (Exception e) {
					e.printStackTrace();
				}

				System.out.println("---------------------------------------");

//				inbox.close(true);
//				store.close();
//				Thread.sleep(60000);
			System.out.println(new Date());
			
	
	}
	
	String removeExtra(String tmp) {
		try {
			
				tmp = tmp.toUpperCase().replace("N/A", "0");
				tmp = tmp.toUpperCase().replace("NA", "0");
				tmp = tmp.toUpperCase().replace("NIL", "0");
				tmp = tmp.trim();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return tmp;
	}
	
	private String makeGraphApiCall(String apiUrl, String accessToken) throws URISyntaxException, ClientProtocolException, IOException {
        CloseableHttpClient client = HttpClients.createDefault();
        
        //URI uri = new URIBuilder(apiUrl).setParameter("$top", "1000").setParameter("$orderby", "receivedDateTime desc") .build();

        // Get today's date in the required format
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String todayDateString = formatter.format(today);
     //   String todayDateString="2024-01-01";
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

/*	private static String extractSubstring(String data, String startTag, String endTag) {
        int startIndex = data.indexOf(startTag);
        if (startIndex == -1) {
            return null; // Start tag not found
        }

        startIndex += startTag.length();

        int endIndex = data.indexOf(endTag, startIndex);
        if (endIndex == -1) {
            return null; // End tag not found
        }

        return data.substring(startIndex, endIndex);
    }*/
	
	 private static String extractSubstring(String data, String startTag, String endTag) {
	        int startIndex = data.indexOf(startTag);
	        if (startIndex == -1) {
	            return null; // Start tag not found
	        }

	        startIndex += startTag.length();

	        int endIndex;
	        if (endTag.isEmpty()) {
	            endIndex = data.length(); // Use the end of the string if endTag is empty
	        } else {
	            endIndex = data.indexOf(endTag,startIndex);
	            if (endIndex == -1) {
	                return null; // End tag not found
	            }
	        }

	        return data.substring(startIndex, endIndex);
	    }
	

	public static String removeHtmlTags(String html) {
        // Remove HTML tags using a regular expression
        String plainText = html.replaceAll("\\<.*?\\>", "");

        // Remove extra whitespaces and newlines
        plainText = plainText.replaceAll("\\s+", " ").trim();

        return plainText;
    }

}
