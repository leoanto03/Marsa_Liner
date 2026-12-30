package com.feedertech.finance.controlscreen.Integration;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.jsoup.Jsoup;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.service.ServiceMasterTableDetail;

@Repository
public class GFSVoyageIntegrationDAOImpl implements GFSVoyageIntegrationDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	//MARSALINER and SAFEEN  Master API Token URL 
	private static String tokenUrl;
	private static String cookie;
	private static String contenttype;
    private static String clientId;
    private static String clientSecret;
    private static String grantType;
    private static String scope;
    
    
  //MARSALINER and SAFEEN  Master API Token URL 
  	private static String tokenUrlSafeen;
  	private static String cookieSafeen;
  	private static String contenttypeSafeen;
    private static String clientIdSafeen;
    private static String clientSecretSafeen;
    private static String grantTypeSafeen;
    private static String scopeSafeen;
    
    //MARSALINER Master API URL Link
    private static String voyageUrl;
    private static String activityUrl;
    private static String countryUrl;
    private static String portUrl;
    private static String distanceUrl;
    private static String serviceUrl;
    private static String servicePortUrl;
	private static String vesselUrl;
    private static String companyUrl;
    private static String vendorUrl;
    private static String userUrl;
    
    @Value("${oauth.token.url}")
    public void setTokenUrl(String tokenUrl) {
        GFSVoyageIntegrationDAOImpl.tokenUrl = tokenUrl;
    }
    
    @Value("${oauth.cookie}")
    public void setCookie(String cookie) {
        GFSVoyageIntegrationDAOImpl.cookie = cookie;
    }
    
    @Value("${oauth.content-type}")
    public void setContenttype(String contenttype) {
        GFSVoyageIntegrationDAOImpl.contenttype = contenttype;
    }

    @Value("${oauth.client.id}")
    public void setClientId(String clientId) {
        GFSVoyageIntegrationDAOImpl.clientId = clientId;
    }

    @Value("${oauth.client.secret}")
    public void setClientSecret(String clientSecret) {
        GFSVoyageIntegrationDAOImpl.clientSecret = clientSecret;
    }

    @Value("${oauth.grant.type}")
    public void setGrantType(String grantType) {
        GFSVoyageIntegrationDAOImpl.grantType = grantType;
    }

    @Value("${oauth.scope}")
    public void setScope(String scope) {
        GFSVoyageIntegrationDAOImpl.scope = scope;
    }
    
    @Value("${oauth.service.voyage.url}")
    public void setVoyageUrl(String voyageUrl) {
        GFSVoyageIntegrationDAOImpl.voyageUrl = voyageUrl;
    }
    
    @Value("${oauth.service.activity.url}")
    public void setSctivityUrl(String activityUrl) {
        GFSVoyageIntegrationDAOImpl.activityUrl = activityUrl;
    }
    
    @Value("${oauth.service.country.url}")
    public void setCountryUrl(String countryUrl) {
        GFSVoyageIntegrationDAOImpl.countryUrl = countryUrl;
    }
    
    @Value("${oauth.service.port.url}")
    public void setPortUrl(String portUrl) {
        GFSVoyageIntegrationDAOImpl.portUrl = portUrl;
    }
    
    @Value("${oauth.service.distance.url}")
    public void setDistanceUrl(String distanceUrl) {
        GFSVoyageIntegrationDAOImpl.distanceUrl = distanceUrl;
    }
    
    @Value("${oauth.service.sector.url}")
    public void setServiceUrl(String serviceUrl) {
        GFSVoyageIntegrationDAOImpl.serviceUrl = serviceUrl;
    }
    
    @Value("${oauth.service.sectorPort.url}")
	public void setServicePortUrl(String servicePortUrl) {
		GFSVoyageIntegrationDAOImpl.servicePortUrl = servicePortUrl;
	}
    
    @Value("${oauth.service.vessel.url}")
    public void setVesselUrl(String vesselUrl) {
        GFSVoyageIntegrationDAOImpl.vesselUrl = vesselUrl;
    }
    
    @Value("${oauth.service.company.url}")
    public void setCompanyUrl(String companyUrl) {
        GFSVoyageIntegrationDAOImpl.companyUrl = companyUrl;
    }
    
    @Value("${oauth.service.vendor.url}")
    public void setVendorUrl(String vendorUrl) {
        GFSVoyageIntegrationDAOImpl.vendorUrl = vendorUrl;
    }
    
    @Value("${oauth.service.user.url}")
    public void setUserUrl(String userUrl) {
        GFSVoyageIntegrationDAOImpl.userUrl = userUrl;
    }
    
    
    
    @Override
	public GFSVoyageIntegrationResultBean getVoyageSyncDetails(String voyageId, String methodName) {
		List<GFSVoyageBean> editVoyageHeader = new ArrayList<>();
		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();
		Integer refcount = 0;
		try {
			editVoyageHeader = jdbcTemplate.query(GFSVoyageIntegrationQueryUtil.getVoyageSyncDetails, new Object[] { voyageId }, new BeanPropertyRowMapper<>(GFSVoyageBean.class));
			
			String checkVoyageFlag=jdbcTemplate.queryForObject(GFSVoyageIntegrationQueryUtil.checkVoyageType,new Object[]{voyageId},String.class);
			
			refcount = jdbcTemplate.queryForObject(GFSVoyageIntegrationQueryUtil.getSyncVoyageCheckCount,Integer.class);
			
			if (checkVoyageFlag.equals("S") && refcount != null && refcount > 0) {
				bean = voyageSync(editVoyageHeader, voyageId,methodName);
			}else {
				bean.setMessage("Voyage Sync Automation has been Hold..!");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public GFSVoyageIntegrationResultBean syncScheduleVoyage(String voyageId, String methodName) {
		List<GFSVoyageBean> editVoyageHeader = new ArrayList<>();
		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();
		Integer refcount = 0;
		try {

			editVoyageHeader = jdbcTemplate.query(GFSVoyageIntegrationQueryUtil.getScheduleVoyageSyncDetails,new Object[] { voyageId }, new BeanPropertyRowMapper<>(GFSVoyageBean.class));
			refcount = jdbcTemplate.queryForObject(GFSVoyageIntegrationQueryUtil.getScheduleVoyageCheckCount,Integer.class);
			if (refcount != null && refcount > 0) {
				bean = voyageSync(editVoyageHeader, voyageId, methodName);
			} else {
				bean.setMessage("Voyage Sync Automation has been Hold..!");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	public synchronized GFSVoyageIntegrationResultBean voyageSync(List<GFSVoyageBean> voyageBean, String voyageId, String methodName)
			throws CustomException {
		GFSVoyageIntegrationResultBean returnbean = new GFSVoyageIntegrationResultBean();
		String input = "", message = "", errorMessage = "", status = "", error = "", error_description = "",error_codes = "";
		int statusCode = 0,tokenStatus = 0;
		String benzToken = null;
//		try {
//
//			if (voyageBean != null && !voyageBean.isEmpty()) {
//
//				System.out.println("############################webservice#################################");
//
//				HttpClient httpClient = HttpClients.custom().build();
//
//				HttpResponse<String> benzConnection;
//				Unirest.setHttpClient(httpClient);
//
////				benzConnection = Unirest
////						.post("https://login.microsoftonline.com/ebabonline.onmicrosoft.com/oauth2/v2.0/token")
////						.header("Cookie", "fpc=AkGHjubZnylPpuwW8-qmpbWMnMPTAgAAAB14c94OAAAA; stsservicecookie=estsfd; x-ms-gateway-slice=estsfd")
////						.header("Content-Type", "application/x-www-form-urlencoded")
////						.field("client_id", "f0a127aa-f75b-4883-9181-40f42fd54388")
////						.field("client_secret", "aaN8Q~3kxfgVIWDXy-zOwFDwpLpVAGd6HONZXb~~")
////						.field("grant_type", "client_credentials")
////						.field("scope", "https://graph.microsoft.com/.default").asString();
//
////				benzConnection = Unirest
////						.post("https://login.microsoftonline.com/ebabonline.onmicrosoft.com/oauth2/v2.0/token")
////						.header("Content-Type", "application/x-www-form-urlencoded")
////						.header("Cookie", "fpc=AhUf8phlCklAvothuDEjO7iiXS_1AgAAAIbVCd8OAAAA--FaXgEAAABl1gnfDgAAAA; stsservicecookie=estsfd; x-ms-gateway-slice=estsfd")
////						.field("client_id", "ef221aa3-7f01-4573-85ee-e50348a2f2c9")
////						.field("client_secret", "QiQ8Q~yQ6_yzwo0E4oNMSGkQMCzQMK1PmMbr5amr")
////						.field("grant_type", "client_credentials")
////						.field("scope", "https://graph.microsoft.com/.default").asString();
//
//				benzConnection = Unirest.post(tokenUrl).header("Content-Type", contenttype).header("Cookie", cookie)
//						.field("client_id", clientId).field("client_secret", clientSecret)
//						.field("grant_type", grantType).field("scope", scope).asString();
//
//				tokenStatus = benzConnection.getStatus();
//
//				if (tokenStatus == 200) {
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					String token = benzTokenObj.getString("access_token");
//					System.out.println(token);
//					
//					for(GFSVoyageBean row:voyageBean) {
//						if (!input.isEmpty()) {
//							input = input + ",";
//						}
//						if (input.isEmpty()) {
//							input = input + "[";
//						}
//	        	    input = input +"{\r\n"
//	        		 
//	         		+ "\"vessel_name\":\""+returnEmptyForNull(row.getVesselname())+"\",\r\n"
//	         		+ "\"port_sequence\": \""+returnEmptyForNull(row.getPortsequence())+"\",\r\n"
//	         		+ "\"registry\": \""+returnEmptyForNull(row.getRegistry())+"\",\r\n"
//	         		+ "\"imo_no\": \""+returnEmptyForNull(row.getImono())+"\",\r\n"
//	         		+ "\"call_sign\": \""+returnEmptyForNull(row.getCallsign())+"\",\r\n"
//	         		+ "\"service\": \""+returnEmptyForNull(row.getService())+"\",\r\n"
//	         		+ "\"activity_name\": \""+returnEmptyForNull(row.getActivityname())+"\",\r\n"
//	         		+ "\"sch_start_date\": \""+convertSqlDateFormate(row.getSchstartdate())+"\",\r\n"
//	         		+ "\"sch_end_date\": \""+convertSqlDateFormate(row.getSchenddate())+"\",\r\n"
//	         		+ "\"vessel_optr\": \""+returnEmptyForNull(row.getVesseloptr())+"\",\r\n"
//	         		+ "\"reason\": \""+returnEmptyForNull(row.getReason())+"\",\r\n"
//	         		+ "\"voyage_id\": \""+returnEmptyForNull(row.getVoyageid())+"\",\r\n"
//	         		+ "\"from_port_id\": \""+returnEmptyForNull(row.getFromportid())+"\",\r\n"
//	         		+ "\"to_port_id\": \""+returnEmptyForNull(row.getToportid())+"\",\r\n"
//	         		+ "\"eta\": \""+convertSqlDateFormate(row.getEta())+"\",\r\n"
//	         		+ "\"ata\": \""+convertSqlDateFormate(row.getAta())+"\",\r\n"
//	         		+ "\"berth_hour\": \""+returnEmptyForNull(row.getBerthhour())+"\",\r\n"
//	         		+ "\"berth_min\": \""+returnEmptyForNull(row.getBerthmin())+"\",\r\n"
//	         		+ "\"etb\": \""+convertSqlDateFormate(row.getEtb())+"\",\r\n"
//	         		+ "\"atb\": \""+convertSqlDateFormate(row.getAtb())+"\",\r\n"
//	         		+ "\"stay_hrs\":\""+returnEmptyForNull(row.getStayhrs())+"\",\r\n"      
//	         		+ "\"stay_min\": \""+returnEmptyForNull(row.getStaymin())+"\",\r\n"
//	         		+ "\"stay_hrs_con\": \""+returnEmptyForNull(row.getStayhrscon())+"\",\r\n"
//	         		+ "\"etd\": \""+convertSqlDateFormate(row.getEtd())+"\",\r\n"
//	         		+ "\"atd\": \""+convertSqlDateFormate(row.getAtd())+"\",\r\n"
//	         		+ "\"distance\": \""+returnEmptyForNull(row.getDistance())+"\",\r\n"
//	         		+ "\"speed\": \""+returnEmptyForNull(row.getSpeed())+"\",\r\n"
//	         		+ "\"steaming_hour\": \""+returnEmptyForNull(row.getSteaminghour())+"\",\r\n"
//	         		+ "\"steaming_min\": \""+returnEmptyForNull(row.getSteamingmin())+"\",\r\n"
//	         		+ "\"steaming_cont_hour\": \""+returnEmptyForNull(row.getSteamingconthour())+"\",\r\n"
//	         		+ "\"rotation_no\": \""+returnEmptyForNull(row.getRotationno())+"\",\r\n"
//	         		+ "\"created_date\": \""+convertSqlDateFormate(row.getCreateddate())+"\",\r\n"
//	         		+ "\"modified_dt\": \""+convertSqlDateFormate(row.getModifieddt())+"\",\r\n"
//	         	    + "\"type_of_operation\": \""+returnEmptyForNull(row.getTypeofOperation())+"\",\r\n"
//	         		+ "\"systemflag\": \""+returnEmptyForNull(row.getSystemflag())+"\"\r\n"
//	         		+ "}";
//	              }
//
//					input = input + "]\r\n";
//
//					System.out.print(input);
//					// Convert to JSONObject
//					// JSONObject inputObj = new JSONObject(input);
//					JSONArray inputArray = new JSONArray(input);
//
//					Client restClient = Client.create();
//					WebResource webResource = restClient.resource(voyageUrl);
//					ClientResponse resp = webResource.type("application/json").accept("application/json").header("Authorization", "Bearer " + token)
//							.post(ClientResponse.class, inputArray.toString());
//
//					statusCode = resp.getStatus();
//
//					String responseEntity = resp.getEntity(String.class);
//					System.out.print(responseEntity);
//
//					
//
//					if (statusCode == 400) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						//status = responseBody.getString("status");
//						message = responseBody.getString("message");
//						System.out.print(message);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserLog, voyageId, status,statusCode, input, message, "Voyage Sync - " + methodName);
//						returnbean.setMessage("Voyage Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 200) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						message = responseBody.getString("message");
//						System.out.print(message);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserLog, voyageId, status,statusCode, input, message, "Voyage Sync - " + methodName);
//						returnbean.setMessage("Voyage Sync Successfully..!");
//						returnbean.setSuccess(true);
//					} else if (statusCode == 401) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("error");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserLog, voyageId, status,statusCode, input, benzToken.toString(), "Voyage Sync - " + methodName);
//						returnbean.setMessage("Voyage Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 404) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserLog, voyageId, status,statusCode, input, benzToken.toString(), "Voyage Sync - " + methodName);
//						returnbean.setMessage("Voyage Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 502) {
//						String requestMesssage = extractMessageFromHtml(responseEntity);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserLog, voyageId, status,statusCode, input, requestMesssage, "Voyage Sync");
//						returnbean.setMessage("Voyage Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 403) {
//						String requestMesssage = extractMessageFromHtml(responseEntity);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserLog, voyageId, status,statusCode, input, requestMesssage, "Voyage Sync");
//						returnbean.setMessage("Voyage Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserLog, voyageId, status,statusCode, input, benzToken.toString(), "Voyage Sync - " + methodName);
//						returnbean.setMessage("Voyage Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					}
//
//				} else {
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserLog, voyageId, benzConnection.getStatusText(), statusCode, benzToken.toString(),
//				    benzTokenObj.getString("error_description"), "Voyage Sync - " + methodName);
//					returnbean.setMessage("Voyage Sync Not Successfully..!");
//					returnbean.setSuccess(false);
//				}
//
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserLog, voyageId, status, tokenStatus, input, message,"Voyage Sync - " + methodName);
//			returnbean.setMessage("Voyage Sync Not Successfully..!");
//		}
		return returnbean;
	}
	
	private String returnEmptyForNull(String inputString) {
		String s = "";
		try{
			
		if (inputString == null || inputString == "" || inputString.equals("null") || inputString == "null") {
			s = "";
		} else {
			s = inputString;
		}
		}catch(Exception e){
			e.printStackTrace();
		}
		return s;
	}
	
	public static String convertSqlDateFormate(String dateString1) {
	    String outputString = "";
	    try {
	        if (dateString1 == null || dateString1.trim().isEmpty() || "null".equalsIgnoreCase(dateString1.trim())) {
	        	return "";
	        }
	        DateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); // Input format (24-hour clock)
	        Date date = inputFormat.parse(dateString1.trim());
	        DateFormat outputFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss"); // Desired output format
	        outputString = outputFormat.format(date);
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return outputString;
	}
	
	private String convertSqlDateFormate(Timestamp timestamp) {
	    if (timestamp == null) return "";
	    return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss").format(timestamp);
	}
	
	private String returnEmptyForNull(Object value) {
	    return value == null ? "" : value.toString();
	}

	private String convertInputStreamToString(InputStream inputStream) throws IOException {
		BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
		StringBuilder stringBuilder = new StringBuilder();
		String line;
		while ((line = reader.readLine()) != null) {
			stringBuilder.append(line);
		}
		reader.close();
		return stringBuilder.toString();
	}
	
	// Method to extract text from HTML response
	private static String extractMessageFromHtml(String html) {
	    return Jsoup.parse(html).text(); // Jsoup library will clean the HTML tags
	}

	@Override
	public int getSyncVoyageCheck() {
		int refcount = 0;
		try {
			refcount = jdbcTemplate.queryForObject(GFSVoyageIntegrationQueryUtil.getSyncVoyageCheckCount,Integer.class);
		} catch (Exception e) {
			// TODO: handle exception
		}

		return refcount;
	}

	@Override
	public synchronized GFSVoyageIntegrationResultBean activitySync(String activitycode, String methodName) {
		ActivityMasterBean activityBean = new ActivityMasterBean();
		GFSVoyageIntegrationResultBean returnbean = new GFSVoyageIntegrationResultBean();
		String input = "", message = "", errorMessage = "", status = "", error = "", error_description = "",error_codes = "";
		int statusCode = 0;
		String benzToken = null;
		Integer refcount = 0;
//		try {
//			
//			refcount = jdbcTemplate.queryForObject(GFSVoyageIntegrationQueryUtil.getActivityCheckCount,Integer.class);
//			
//			if (refcount != null && refcount > 0) {
//			
//			activityBean = jdbcTemplate.queryForObject(GFSVoyageIntegrationQueryUtil.getActivitySyncDetails,new Object[] { activitycode }, new BeanPropertyRowMapper<>(ActivityMasterBean.class));
//
//			if (activityBean != null) {
//
//				System.out.println("############################webservice#################################");
//
//				HttpClient httpClient = HttpClients.custom().build();
//
//				HttpResponse<String> benzConnection;
//				Unirest.setHttpClient(httpClient);
//
//				benzConnection = Unirest.post(tokenUrl).header("Content-Type", contenttype).header("Cookie", cookie)
//						.field("client_id", clientId).field("client_secret", clientSecret)
//						.field("grant_type", grantType).field("scope", scope).asString();
//
//				statusCode = benzConnection.getStatus();
//
//				if (statusCode == 200) {
//
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					String token = benzTokenObj.getString("access_token");
//					System.out.println(token);
//
//					
//					input = input +"[ {\r\n"
//			        		 
//	         					+ "\"activity_code\":\""+returnEmptyForNull(activityBean.getActivitycode())+"\",\r\n"
//	         					+ "\"activity_name\":\""+returnEmptyForNull(activityBean.getActivityname())+"\",\r\n"
//	         					+ "\"activity_flag\":\""+returnEmptyForNull(activityBean.getActivityflag())+"\",\r\n"
//	         					+ "\"activity_short\":\""+returnEmptyForNull(activityBean.getActivityshort())+"\",\r\n"
//	         					+ "\"applicablefor\":\""+returnEmptyForNull(activityBean.getApplicablefor())+"\",\r\n";
//	         					
//	         		input = input + "}]\r\n";
//					
//
//					System.out.print(input);
//
//					// Convert to JSONObject // JSONObject inputObj = new JSONObject(input);
//					JSONArray inputArray = new JSONArray(input);
//
//					Client restClient = Client.create();
//					WebResource webResource = restClient.resource(activityUrl);
//					ClientResponse resp = webResource.type("application/json").accept("application/json")
//							.header("Authorization", "Bearer " + token).post(ClientResponse.class, inputArray.toString());
//
//					statusCode = resp.getStatus();
//
//					String responseEntity = resp.getEntity(String.class);
//					System.out.print(responseEntity);
//
//					if (statusCode == 400) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						//status = responseBody.getString("status");
//						message = responseBody.getString("message");
//						System.out.print(message);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, activitycode, status,statusCode, input, message, "Activity Sync - " + methodName);
//						returnbean.setMessage("Activity Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 200) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						message = responseBody.getString("message");
//						System.out.print(message);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, activitycode, status,statusCode, input, message, "Activity Sync - " + methodName);
//						returnbean.setMessage("Activity Sync Successfully..!");
//						returnbean.setSuccess(true);
//					} else if (statusCode == 401) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("error");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, activitycode, status,statusCode, input, benzToken.toString(), "Activity Sync - " + methodName);
//						returnbean.setMessage("Activity Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 404) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, activitycode, status,statusCode, input, benzToken.toString(), "Activity Sync - " + methodName);
//						returnbean.setMessage("Activity Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 502) {
//						String requestMesssage = extractMessageFromHtml(responseEntity);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, activitycode, status,statusCode, input, requestMesssage, "Activity Sync - " + methodName);
//						returnbean.setMessage("Country Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, activitycode, status,statusCode, input, benzToken.toString(), "Activity Sync - " + methodName);
//						returnbean.setMessage("Activity Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					}
//
//				} else {
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, activitycode,benzConnection.getStatusText(), statusCode,
//					benzToken.toString(),benzTokenObj.getString("error_description"), "Activity Sync - " + methodName);
//					returnbean.setMessage("Activity Sync Not Successfully..!");
//					returnbean.setSuccess(false);
//				}
//
//			}
//			
//		} else {
//			returnbean.setMessage("Activity Sync Automation has been Hold..!"); 
//		}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, activitycode, status, statusCode, input, message,"Activity Sync - " + methodName);
//			returnbean.setMessage("Activity Sync Not Successfully..!");
//		}

		return returnbean;
	}
	
	@Override
	public synchronized GFSVoyageIntegrationResultBean countrySync(String countryid, String methodName) {
		CountryMasterBean countryBean = new CountryMasterBean();
		GFSVoyageIntegrationResultBean returnbean = new GFSVoyageIntegrationResultBean();
		String input = "", message = "", errorMessage = "", status = "", error = "", error_description = "",error_codes = "";
		int statusCode = 0;
		String benzToken = null;
		Integer refcount = 0;
//		try {
//			
//			refcount = jdbcTemplate.queryForObject(GFSVoyageIntegrationQueryUtil.getCountryCheckCount,Integer.class);
//			
//			if (refcount != null && refcount > 0) {
//			
//			countryBean = jdbcTemplate.queryForObject(GFSVoyageIntegrationQueryUtil.getCountrySyncDetails,new Object[] { countryid }, new BeanPropertyRowMapper<>(CountryMasterBean.class));
//			
//			if (countryBean != null) {
//				
//				System.out.println("############################webservice#################################");
//
//				HttpClient httpClient = HttpClients.custom().build();
//
//				HttpResponse<String> benzConnection;
//				Unirest.setHttpClient(httpClient);
//
//				benzConnection = Unirest.post(tokenUrl).header("Content-Type", contenttype).header("Cookie", cookie)
//						.field("client_id", clientId).field("client_secret", clientSecret)
//						.field("grant_type", grantType).field("scope", scope).asString();
//
//				statusCode = benzConnection.getStatus();
//
//				if (statusCode == 200) {
//
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					String token = benzTokenObj.getString("access_token");
//					System.out.println(token);
//					
//					input = input +"[ {\r\n"
//			        		 
//	         					+ "\"country_id\":\""+returnEmptyForNull(countryBean.getCountryid())+"\",\r\n"
//	         					+ "\"country_name\":\""+returnEmptyForNull(countryBean.getCountryname())+"\",\r\n"
//	         					+ "\"country_desc\":\""+returnEmptyForNull(countryBean.getCountrydesc())+"\",\r\n"
//	         					+ "\"port_abbrevation\":\""+returnEmptyForNull(countryBean.getPortabbrevation())+"\",\r\n"
//	         					+ "\"client_type\":\""+returnEmptyForNull(countryBean.getClienttype())+"\",\r\n";
//	         					
//	         		input = input + "}]\r\n";
//	         		
//	         		System.out.print(input);
//
//					// Convert to JSONObject // JSONObject inputObj = new JSONObject(input);
//					JSONArray inputArray = new JSONArray(input);
//
//					Client restClient = Client.create();
//					WebResource webResource = restClient.resource(countryUrl);
//					ClientResponse resp = webResource.type("application/json").accept("application/json")
//							.header("Authorization", "Bearer " + token).post(ClientResponse.class, inputArray.toString());
//
//					statusCode = resp.getStatus();
//
//					String responseEntity = resp.getEntity(String.class);
//					System.out.print(responseEntity);
//					
//					
//					if (statusCode == 400) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						//status = responseBody.getString("status");
//						message = responseBody.getString("message");
//						System.out.print(message);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, countryid, status,statusCode, input, message, "Country Sync - " + methodName);
//						returnbean.setMessage("Country Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 200) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						message = responseBody.getString("message");
//						System.out.print(message);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, countryid, status,statusCode, input, message, "Country Sync - " + methodName);
//						returnbean.setMessage("Country Sync Successfully..!");
//						returnbean.setSuccess(true);
//					} else if (statusCode == 401) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("error");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, countryid, status,statusCode, input, benzToken.toString(), "Country Sync - " + methodName);
//						returnbean.setMessage("Country Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 404) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, countryid, status,statusCode, input, benzToken.toString(), "Country Sync - " + methodName);
//						returnbean.setMessage("Country Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					}  else if (statusCode == 502) {
//						String requestMesssage = extractMessageFromHtml(responseEntity);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, countryid, status,statusCode, input, requestMesssage, "Country Sync - " + methodName);
//						returnbean.setMessage("Country Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					}  else {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, countryid, status,statusCode, input, benzToken.toString(), "Country Sync - " + methodName);
//						returnbean.setMessage("Country Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					}
//					
//				}else {
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, countryid,benzConnection.getStatusText(), statusCode, benzToken.toString(),benzTokenObj.getString("error_description"), "Country Sync - " + methodName);
//					returnbean.setMessage("Country Sync Not Successfully..!");
//					returnbean.setSuccess(false);
//				}
//				
//			}
//			
//			} else {
//				returnbean.setMessage("Country Sync Automation has been Hold..!"); 
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, countryid, status, statusCode, input, message,"Activity Sync - " + methodName);
//			returnbean.setMessage("Activity Sync Not Successfully..!");
//		}
		return returnbean;
	}

	@Override
	public synchronized GFSVoyageIntegrationResultBean portSync(String portcode, String methodName) {

		PortMasterBean portMasterBean = new PortMasterBean();
		GFSVoyageIntegrationResultBean returnbean = new GFSVoyageIntegrationResultBean();
		String input = "", message = "", errorMessage = "", status = "", error = "", error_description = "",error_codes = "";
		int statusCode = 0;
		String benzToken = null;
		Integer refcount = 0;
//		try {
//			
//			refcount = jdbcTemplate.queryForObject(GFSVoyageIntegrationQueryUtil.getPortCheckCount,Integer.class);
//			
//			if (refcount != null && refcount > 0) {
//			
//			portMasterBean = jdbcTemplate.queryForObject(GFSVoyageIntegrationQueryUtil.getPortSyncDetails,new Object[] { portcode }, new BeanPropertyRowMapper<>(PortMasterBean.class));
//			
//			if (portMasterBean != null) {
//				
//				System.out.println("############################webservice#################################");
//
//				HttpClient httpClient = HttpClients.custom().build();
//
//				HttpResponse<String> benzConnection;
//				Unirest.setHttpClient(httpClient);
//
//				benzConnection = Unirest.post(tokenUrl).header("Content-Type", contenttype).header("Cookie", cookie)
//						.field("client_id", clientId).field("client_secret", clientSecret)
//						.field("grant_type", grantType).field("scope", scope).asString();
//
//				statusCode = benzConnection.getStatus();
//
//				if (statusCode == 200) {
//
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					String token = benzTokenObj.getString("access_token");
//					System.out.println(token);
//					
//					input = input + "[ {\r\n"
//					        + "\"port_code\":\"" + returnEmptyForNull(portMasterBean.getPortcode()) + "\",\r\n"
//					        + "\"port_name\":\"" + returnEmptyForNull(portMasterBean.getPortname()) + "\",\r\n"
//					        + "\"country_id\":\"" + returnEmptyForNull(portMasterBean.getCountryid()) + "\",\r\n"
//					        + "\"port_desc\":\"" + returnEmptyForNull(portMasterBean.getPortdesc()) + "\",\r\n"
//					        + "\"port_email\":\"" + returnEmptyForNull(portMasterBean.getPortemail()) + "\",\r\n"
//					        + "\"port_status\":\"" + returnEmptyForNull(portMasterBean.getPortstatus()) + "\",\r\n"
//					        + "\"created_by\":\"" + returnEmptyForNull(portMasterBean.getCreatedby()) + "\",\r\n"
//					        + "\"created_dt\":\"" + convertSqlDateFormate(portMasterBean.getCreateddt()) + "\",\r\n"
//					        + "\"modified_by\":\"" + portMasterBean.getModifiedby() + "\",\r\n"
//					        + "\"modified_dt\":\"" + portMasterBean.getModifieddt() + "\",\r\n"
//					        + "\"docks_id\":\"" + portMasterBean.getDocksid() + "\",\r\n"
//					        + "\"berths_id\":\"" + portMasterBean.getBerthsid() + "\",\r\n"
//					        + "\"rtg\":\"" + portMasterBean.getRtg() + "\",\r\n"
//					        + "\"qgc\":\"" + portMasterBean.getQgc() + "\",\r\n"
//					        + "\"rmqc\":\"" + portMasterBean.getRmqc() + "\",\r\n"
//					        + "\"rmgc\":\"" + portMasterBean.getRmgc() + "\",\r\n"
//					        + "\"no_of_cranes\":\"" + portMasterBean.getNoofcranes() + "\",\r\n"
//					        + "\"icd\":\"" + portMasterBean.getIcd() + "\",\r\n"
//					        + "\"reach_stack\":\"" + portMasterBean.getReachstack() + "\",\r\n"
//					        + "\"empty_handlers\":\"" + portMasterBean.getEmptyhandlers() + "\",\r\n"
//					        + "\"website_address\":\"" + portMasterBean.getWebsiteaddress() + "\",\r\n"
//					        + "\"port_iso_code\":\"" + portMasterBean.getPortisocode() + "\",\r\n"
//					        + "\"trans_free_days\":" + portMasterBean.getTransfreedays() + ",\r\n"
//					        + "\"is_port\":\"" + portMasterBean.getIsport() + "\",\r\n"
//					        + "\"old_port_code\":\"" + portMasterBean.getOldportcode() + "\",\r\n"
//					        + "\"service_tax\":" + portMasterBean.getServicetax() + ",\r\n"
//					        + "\"dpw\":\"" + portMasterBean.getDpw() + "\",\r\n"
//					        + "\"lcn_code\":\"" + portMasterBean.getLcncode() + "\",\r\n"
//					        + "\"mol_port_name\":\"" + portMasterBean.getMolportname() + "\",\r\n"
//					        + "\"unece\":\"" + portMasterBean.getUnece() + "\",\r\n"
//					        + "\"rebate\":" + portMasterBean.getRebate() +",\r\n"
//					        + "\"std\":\"" + portMasterBean.getStd() + "\",\r\n"
//					        + "\"dst\":\"" + portMasterBean.getDst() + "\"\r\n"
//					        + "}]\r\n";       		 
//				
//	         			System.out.print(input);
//
//					// Convert to JSONObject // JSONObject inputObj = new JSONObject(input);
//					JSONArray inputArray = new JSONArray(input);
//
//					Client restClient = Client.create();
//					WebResource webResource = restClient.resource(portUrl);
//					ClientResponse resp = webResource.type("application/json").accept("application/json")
//							.header("Authorization", "Bearer " + token).post(ClientResponse.class, inputArray.toString());
//
//					statusCode = resp.getStatus();
//
//					String responseEntity = resp.getEntity(String.class);
//					System.out.print(responseEntity);
//					
//					
//					if (statusCode == 400) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						//status = responseBody.getString("status");
//						message = responseBody.getString("message");
//						System.out.print(message);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, portcode, status,statusCode, input, message, "Port Sync - " + methodName);
//						returnbean.setMessage("Port Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 200) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						message = responseBody.getString("message");
//						System.out.print(message);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, portcode, status,statusCode, input, message,  "Port Sync - " + methodName);
//						returnbean.setMessage("Port Sync Successfully..!");
//						returnbean.setSuccess(true);
//					} else if (statusCode == 401) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("error");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, portcode, status,statusCode, input, benzToken.toString(), "Port Sync - " + methodName);
//						returnbean.setMessage("Port Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 404) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, portcode, status,statusCode, input, benzToken.toString(),  "Port Sync - " + methodName);
//						returnbean.setMessage("Port Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 502) {
//						String requestMesssage = extractMessageFromHtml(responseEntity);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, portcode, status,statusCode, input, requestMesssage,  "Port Sync - " + methodName);
//						returnbean.setMessage("Country Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, portcode, status,statusCode, input, benzToken.toString(),  "Port Sync - " + methodName);
//						returnbean.setMessage("Port Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					}
//					
//				}else {
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, portcode,benzConnection.getStatusText(), statusCode, benzToken.toString(),benzTokenObj.getString("error_description"),  "Port Sync - " + methodName);
//					returnbean.setMessage("Port Sync Not Successfully..!");
//					returnbean.setSuccess(false);
//				}
//				
//			}
//			
//			} else {
//				returnbean.setMessage("Port Sync Automation has been Hold..!"); 
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, portcode, status, statusCode, input, message, "Port Sync - " + methodName);
//			returnbean.setMessage("Port Sync Not Successfully..!");
//		}
		return returnbean;
	}

	@Override
	public synchronized GFSVoyageIntegrationResultBean distanceSync(String distanceNo, String methodName) {

		DistanceMasterBean distanceMasterBean = new DistanceMasterBean();
		GFSVoyageIntegrationResultBean returnbean = new GFSVoyageIntegrationResultBean();
		String input = "", message = "", errorMessage = "", status = "", error = "", error_description = "",error_codes = "";
		int statusCode = 0;
		String benzToken = null;
		Integer refcount = 0;
//		try {
//			
//			refcount = jdbcTemplate.queryForObject(GFSVoyageIntegrationQueryUtil.getDistanceCheckCount,Integer.class);
//			
//			if (refcount != null && refcount > 0) {
//			
//			distanceMasterBean = jdbcTemplate.queryForObject(GFSVoyageIntegrationQueryUtil.getDistanceSyncDetails,new Object[] { distanceNo }, new BeanPropertyRowMapper<>(DistanceMasterBean.class));
//			
//			if (distanceMasterBean != null) {
//				
//				System.out.println("############################webservice#################################");
//
//				HttpClient httpClient = HttpClients.custom().build();
//
//				HttpResponse<String> benzConnection;
//				Unirest.setHttpClient(httpClient);
//
//				benzConnection = Unirest.post(tokenUrl).header("Content-Type", contenttype).header("Cookie", cookie)
//						.field("client_id", clientId).field("client_secret", clientSecret)
//						.field("grant_type", grantType).field("scope", scope).asString();
//
//				statusCode = benzConnection.getStatus();
//
//				if (statusCode == 200) {
//
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					String token = benzTokenObj.getString("access_token");
//					System.out.println(token);
//					
//					input = input + "[ {\r\n"
//					        + "\"from_port\":\"" + returnEmptyForNull(distanceMasterBean.getFromport()) + "\",\r\n"
//					        + "\"to_port\":\"" + returnEmptyForNull(distanceMasterBean.getToport()) + "\",\r\n"
//					        + "\"distance\":" + distanceMasterBean.getDistance() + ",\r\n"
//					        + "\"created_by\":\"" + returnEmptyForNull(distanceMasterBean.getCreatedby()) + "\",\r\n"
//					        + "\"created_dt\":\"" + convertSqlDateFormate(distanceMasterBean.getCreateddt()) + "\",\r\n"
//					        + "\"modified_by\":\"" + returnEmptyForNull(distanceMasterBean.getModifiedby()) + "\",\r\n"
//					        + "\"modified_dt\":\"" + convertSqlDateFormate(distanceMasterBean.getModifieddt()) + "\",\r\n"
//					        + "\"leg_dec\":\"" + returnEmptyForNull(distanceMasterBean.getLegdec()) + "\"\r\n"
//					        + "}]\r\n";       		 
//				
//	         			System.out.print(input);
//
//					// Convert to JSONObject // JSONObject inputObj = new JSONObject(input);
//					JSONArray inputArray = new JSONArray(input);
//
//					Client restClient = Client.create();
//					WebResource webResource = restClient.resource(distanceUrl);
//					ClientResponse resp = webResource.type("application/json").accept("application/json")
//							.header("Authorization", "Bearer " + token).post(ClientResponse.class, inputArray.toString());
//
//					statusCode = resp.getStatus();
//
//					String responseEntity = resp.getEntity(String.class);
//					System.out.print(responseEntity);
//					
//					
//					if (statusCode == 400) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						//status = responseBody.getString("status");
//						message = responseBody.getString("message");
//						System.out.print(message);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, distanceNo, status,statusCode, input, message, "Distance Master Sync - " + methodName);
//						returnbean.setMessage("Distance Master Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 200) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						message = responseBody.getString("message");
//						System.out.print(message);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, distanceNo, status,statusCode, input, message, "Distance Master Sync - " + methodName);
//						returnbean.setMessage("Distance Master Sync Successfully..!");
//						returnbean.setSuccess(true);
//					} else if (statusCode == 401) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("error");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, distanceNo, status,statusCode, input, benzToken.toString(), "Distance Master Sync - " + methodName);
//						returnbean.setMessage("Distance Master Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 404) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, distanceNo, status,statusCode, input, benzToken.toString(), "Distance Master Sync - " + methodName);
//						returnbean.setMessage("Distance Master Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 502) {
//						String requestMesssage = extractMessageFromHtml(responseEntity);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, distanceNo, status,statusCode, input, requestMesssage, "Distance Sync - " + methodName);
//						returnbean.setMessage("Country Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, distanceNo, status,statusCode, input, benzToken.toString(), "Distance Master Sync - " + methodName);
//						returnbean.setMessage("Distance Master Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					}
//					
//				}else {
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, distanceNo,benzConnection.getStatusText(), statusCode, benzToken.toString(),benzTokenObj.getString("error_description"), "Distance Master Sync - " + methodName);
//					returnbean.setMessage("Distance Master Sync Not Successfully..!");
//					returnbean.setSuccess(false);
//				}
//				
//			}
//			
//			} else {
//				returnbean.setMessage("Distance Sync Automation has been Hold..!"); 
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, distanceNo, status, statusCode, input, message,"Port Sync - " + methodName);
//			returnbean.setMessage("Distance Master Sync Not Successfully..!");
//		}
		return returnbean;
	}

	@Override
	public synchronized GFSVoyageIntegrationResultBean sectorMasterSync(String sectorcode, String methodName) {

		ServiceMasterBean distanceMasterBean = new ServiceMasterBean();
		List<ServiceMasterTableDetail> objDetailData = new ArrayList<>();
		GFSVoyageIntegrationResultBean returnbean = new GFSVoyageIntegrationResultBean();
		String input = "",detailinput = "", message = "", errorMessage = "", status = "", error = "", error_description = "",error_codes = "";
		int statusCode = 0;
		String benzToken = null;
		Integer refcount = 0;
//		try {
//			
//			refcount = jdbcTemplate.queryForObject(GFSVoyageIntegrationQueryUtil.getServiceCheckCount,Integer.class);
//			
//			if (refcount != null && refcount > 0) {
//			
//			distanceMasterBean = jdbcTemplate.queryForObject(GFSVoyageIntegrationQueryUtil.getServiceSyncDetails,new Object[] { sectorcode }, new BeanPropertyRowMapper<>(ServiceMasterBean.class));
//			objDetailData = jdbcTemplate.query(GFSVoyageIntegrationQueryUtil.getSectorPortSync,new Object[] { sectorcode }, new BeanPropertyRowMapper<>(ServiceMasterTableDetail.class));
//			if (distanceMasterBean != null) {
//				
//				System.out.println("############################webservice#################################");
//
//				HttpClient httpClient = HttpClients.custom().build();
//
//				HttpResponse<String> benzConnection;
//				Unirest.setHttpClient(httpClient);
//
//				benzConnection = Unirest.post(tokenUrl).header("Content-Type", contenttype).header("Cookie", cookie)
//						.field("client_id", clientId).field("client_secret", clientSecret)
//						.field("grant_type", grantType).field("scope", scope).asString();
//
//				statusCode = benzConnection.getStatus();
//
//				if (statusCode == 200) {
//
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					String token = benzTokenObj.getString("access_token");
//					System.out.println(token);
//					
//					input = input + "[ {\r\n"
//					        + "\"sector_code\":\"" + returnEmptyForNull(distanceMasterBean.getSectorcode()) + "\",\r\n"
//					        + "\"sector_name\":\"" + returnEmptyForNull(distanceMasterBean.getSectorname()) + "\",\r\n"
//					        + "\"sector_slno\":" + distanceMasterBean.getSectorslno() + ",\r\n"
//					        + "\"operation_since\":\"" + returnEmptyForNull(distanceMasterBean.getOperationsince()) + "\",\r\n"
//					        + "\"eqpt_cntrl\":\"" + returnEmptyForNull(distanceMasterBean.getEqptcntrl()) + "\",\r\n"
//					        + "\"created_by\":\"" + returnEmptyForNull(distanceMasterBean.getCreatedby()) + "\",\r\n"
//					        + "\"created_dt\":\"" + convertSqlDateFormate(distanceMasterBean.getCreateddt()) + "\",\r\n"
//					        + "\"modified_by\":\"" + returnEmptyForNull(distanceMasterBean.getModifiedby()) + "\",\r\n"
//					        + "\"modified_dt\":\"" + convertSqlDateFormate(distanceMasterBean.getModifieddt()) + "\",\r\n"
//					        + "\"sector_active\":\"" + returnEmptyForNull(distanceMasterBean.getSectoractive()) + "\",\r\n"
//					        + "\"commence_date\":\"" + convertSqlDateFormate(distanceMasterBean.getCommencedate()) + "\",\r\n"
//					        + "\"completion_date\":\"" + convertSqlDateFormate(distanceMasterBean.getCompletiondate()) + "\",\r\n"
//					        + "\"sec_company_code\":\"" + returnEmptyForNull(distanceMasterBean.getSeccompanycode()) + "\",\r\n"
//					        + "\"malaysia_sector\":\"" + returnEmptyForNull(distanceMasterBean.getMalaysiasector()) + "\"\r\n"
//					        + "} ]\r\n"; 
//					
//					for(int i=0;i<objDetailData.size();i++) {
//						if(detailinput.isEmpty()) {
//					detailinput = "[ {\r\n"
//					        + "\"sector_id\":\"" + returnEmptyForNull(sectorcode) + "\",\r\n"
//					        + "\"port_id\":\"" + returnEmptyForNull(objDetailData.get(i).getPortCode()) + "\",\r\n"
//					        + "\"trans_hub\":\"" + returnEmptyForNull(objDetailData.get(i).getTranshipmentHub()) + "\",\r\n"
//					        + "\"leg_dec\":\"" + returnEmptyForNull(objDetailData.get(i).getLegDescription()) + "\",\r\n"
//					        + "\"sl_no\":" + objDetailData.get(i).getSlNo() + ",\r\n"
//					        + "\"to_port\":\"" + returnEmptyForNull(objDetailData.get(i).getToPort()) + "\",\r\n"
//					        + "\"berth_hour\":" + objDetailData.get(i).getBerthHour() + ",\r\n"
//					        + "\"berth_min\":" + objDetailData.get(i).getBerthMin() + ",\r\n"
//					        + "\"port_stay_hour\":" + objDetailData.get(i).getStayHour() + ",\r\n"
//					        + "\"port_stay_min\":" + objDetailData.get(i).getStayMin() + ",\r\n"
//					        + "\"steaming_hour\":" + objDetailData.get(i).getSteamingHour() + ",\r\n"
//					        + "\"steaming_min\":" + objDetailData.get(i).getSteamingMin() + ",\r\n"
//					        + "\"distance\":" + objDetailData.get(i).getDistance() + ",\r\n"
//					        + "\"speed\":" + objDetailData.get(i).getSpeed() + ",\r\n"
//							+ "\"out_value\":" + objDetailData.get(i).getOutValue() + ",\r\n"
//							+ "\"zone_value\":" + objDetailData.get(i).getZoneValue() + ",\r\n"
//							+ "\"window_day\":\"" + returnEmptyForNull(objDetailData.get(i).getWindowDay()) + "\",\r\n"
//							+ "\"window_from_date\":\"" + convertSqlDateFormate(objDetailData.get(i).getFromDate()) + "\",\r\n"
//							+ "\"window_to_date\":\"" + convertSqlDateFormate(objDetailData.get(i).getToDate()) + "\",\r\n"
//							+ "\"window_to_day\":\"" + returnEmptyForNull(objDetailData.get(i).getWindowToDay()) + "\",\r\n"
//							+ "\"bunker_port\":\"" + returnEmptyForNull(objDetailData.get(i).getBunkerPort()) + "\",\r\n"
//							+ "\"systemflag\": \""+returnEmptyForNull(objDetailData.get(i).getSystemflag())+"\"\r\n"
//					        + "} \r\n"; 
//						} else {
//							detailinput = detailinput + ", {\r\n"
//							        + "\"sector_id\":\"" + returnEmptyForNull(sectorcode) + "\",\r\n"
//							        + "\"port_id\":\"" + returnEmptyForNull(objDetailData.get(i).getPortCode()) + "\",\r\n"
//							        + "\"trans_hub\":\"" + returnEmptyForNull(objDetailData.get(i).getTranshipmentHub()) + "\",\r\n"
//							        + "\"leg_dec\":\"" + returnEmptyForNull(objDetailData.get(i).getLegDescription()) + "\",\r\n"
//							        + "\"sl_no\":" + objDetailData.get(i).getSlNo() + ",\r\n"
//							        + "\"to_port\":\"" + returnEmptyForNull(objDetailData.get(i).getToPort()) + "\",\r\n"
//							        + "\"berth_hour\":" + objDetailData.get(i).getBerthHour() + ",\r\n"
//							        + "\"berth_min\":" + objDetailData.get(i).getBerthMin() + ",\r\n"
//							        + "\"port_stay_hour\":" + objDetailData.get(i).getStayHour() + ",\r\n"
//							        + "\"port_stay_min\":" + objDetailData.get(i).getStayMin() + ",\r\n"
//							        + "\"steaming_hour\":" + objDetailData.get(i).getSteamingHour() + ",\r\n"
//							        + "\"steaming_min\":" + objDetailData.get(i).getSteamingMin() + ",\r\n"
//							        + "\"distance\":" + objDetailData.get(i).getDistance() + ",\r\n"
//							        + "\"speed\":" + objDetailData.get(i).getSpeed() + ",\r\n"
//									+ "\"out_value\":" + objDetailData.get(i).getOutValue() + ",\r\n"
//									+ "\"zone_value\":" + objDetailData.get(i).getZoneValue() + ",\r\n"
//									+ "\"window_day\":\"" + returnEmptyForNull(objDetailData.get(i).getWindowDay()) + "\",\r\n"
//									+ "\"window_from_date\":\"" + convertSqlDateFormate(objDetailData.get(i).getFromDate()) + "\",\r\n"
//									+ "\"window_to_date\":\"" + convertSqlDateFormate(objDetailData.get(i).getToDate()) + "\",\r\n"
//									+ "\"window_to_day\":\"" + returnEmptyForNull(objDetailData.get(i).getWindowToDay()) + "\",\r\n"
//									+ "\"bunker_port\":\"" + returnEmptyForNull(objDetailData.get(i).getBunkerPort()) + "\",\r\n"
//									+ "\"systemflag\": \""+returnEmptyForNull(objDetailData.get(i).getSystemflag())+"\"\r\n"
//							        + "} \r\n"; 
//						}
//					
//					}
//					
//					detailinput += "]";
//				
//	         			System.out.print(input);
//	         			System.out.print(detailinput);
//
//					// Convert to JSONObject // JSONObject inputObj = new JSONObject(input);
//					JSONArray inputArray = new JSONArray(input);
//					JSONArray detailinputArray = new JSONArray(detailinput);
//
//					Client restClient = Client.create();
//					WebResource webResource = restClient.resource(serviceUrl);
//					ClientResponse resp = webResource.type("application/json").accept("application/json")
//							.header("Authorization", "Bearer " + token).post(ClientResponse.class, inputArray.toString());
//
//					statusCode = resp.getStatus();
//
//					String responseEntity = resp.getEntity(String.class);
//					System.out.print("Header - "+ responseEntity);
//					
//					
//					if (statusCode == 400) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						message = responseBody.getString("message");
//						System.out.print(message);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, sectorcode, status,statusCode, input, message, "Service Master Sync - " + methodName);
//						returnbean.setMessage("Service Master Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 200) {
//						
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						message = responseBody.getString("message");
//						System.out.print(message);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, sectorcode, status,statusCode, input, message, "Service Master Sync - " + methodName);
//						returnbean.setMessage("Service Master Sync Successfully..!");
//						returnbean.setSuccess(true);
//						
//						//Detail part Start
//						
//						Client restClient1 = Client.create();
//						WebResource webResource1 = restClient1.resource(servicePortUrl);
//						ClientResponse resp1 = webResource1.type("application/json").accept("application/json")
//								.header("Authorization", "Bearer " + token).post(ClientResponse.class, detailinputArray.toString());
//
//						statusCode = resp1.getStatus();
//
//						String responseEntity1 = resp1.getEntity(String.class);
//						System.out.print("Detail - "+ responseEntity1);
//						
//						if (statusCode == 400) {
//							JSONObject responseBody1 = new JSONObject(responseEntity1);
//							message = responseBody1.getString("message");
//							System.out.print(message);
//							jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, sectorcode, status,statusCode, detailinput, message, "Service Master Detail Sync - " + methodName);
//							returnbean.setMessage("Service Master Detail Sync Not Successfully..!");
//							returnbean.setSuccess(false);
//						} else if(statusCode == 200) {
//							JSONObject responseBody1 = new JSONObject(responseEntity1);
//							status = responseBody1.getString("status");
//							message = responseBody1.getString("message");
//							System.out.print(message);
//							jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, sectorcode, status,statusCode, detailinput, message, "Service Master Detail Sync - " + methodName);
//							returnbean.setMessage("Service Master Detail Sync Successfully..!");
//							returnbean.setSuccess(true);
//						} else if (statusCode == 401) {
//							JSONObject responseBody1 = new JSONObject(responseEntity1);
//							status = responseBody1.getString("error");
//							jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, sectorcode, status,statusCode, detailinput, benzToken.toString(), "Service Master Detail Sync - " + methodName);
//							returnbean.setMessage("Service Master Detail Sync Not Successfully..!");
//							returnbean.setSuccess(false);
//						} else if (statusCode == 404) {
//							JSONObject responseBody1 = new JSONObject(responseEntity1);
//							status = responseBody1.getString("status");
//							jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, sectorcode, status,statusCode, detailinput, benzToken.toString(), "Service Master Detail Sync - " + methodName);
//							returnbean.setMessage("Service Master Detail Sync Not Successfully..!");
//							returnbean.setSuccess(false);
//						} else if (statusCode == 502) {
//							String requestMesssage1 = extractMessageFromHtml(responseEntity1);
//							jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, sectorcode, status,statusCode, detailinput, requestMesssage1, "Service Master Detail Sync - " + methodName);
//							returnbean.setMessage("Service Master Detail Sync Not Successfully..!");
//							returnbean.setSuccess(false);
//						} else {
//							JSONObject responseBody1 = new JSONObject(responseEntity1);
//							status = responseBody1.getString("status");
//							jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, sectorcode, status,statusCode, detailinput, benzToken.toString(), "Service Master Detail Sync - " + methodName);
//							returnbean.setMessage("Service Master Detail Sync Not Successfully..!");
//							returnbean.setSuccess(false);
//						}
//						
//						// Detail Part END 
//						
//					} else if (statusCode == 401) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("error");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, sectorcode, status,statusCode, input, benzToken.toString(), "Service Master Sync - " + methodName);
//						returnbean.setMessage("Service Master Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 404) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, sectorcode, status,statusCode, input, benzToken.toString(), "Service Master Sync - " + methodName);
//						returnbean.setMessage("Service Master Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 502) {
//						String requestMesssage = extractMessageFromHtml(responseEntity);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, sectorcode, status,statusCode, input, requestMesssage, "Service Sync - " + methodName);
//						returnbean.setMessage("Country Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, sectorcode, status,statusCode, input, benzToken.toString(), "Service Master Sync - " + methodName);
//						returnbean.setMessage("Service Master Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					}
//					
//				}else {
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, sectorcode,benzConnection.getStatusText(), statusCode, benzToken.toString(),benzTokenObj.getString("error_description"), "Service Master Sync - " + methodName);
//					returnbean.setMessage("Distance Master Sync Not Successfully..!");
//					returnbean.setSuccess(false);
//				}
//				
//			}
//			
//			} else {
//				returnbean.setMessage("Distance Sync Automation has been Hold..!"); 
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, sectorcode, status, statusCode, input, message,"Service Master Sync - " + methodName);
//			returnbean.setMessage("Service Master Sync Not Successfully..!");
//		}
		return returnbean;
	}

	@Override
	public synchronized GFSVoyageIntegrationResultBean vesselMasterSync(String vesselcode, String methodName) {

		VesselMasterBean vesselMasterBean = new VesselMasterBean();
		GFSVoyageIntegrationResultBean returnbean = new GFSVoyageIntegrationResultBean();
		String input = "", message = "", errorMessage = "", status = "", error = "", error_description = "",error_codes = "";
		int statusCode = 0;
		String benzToken = null;
		Integer refcount = 0;
//		try {
//			
//			refcount = jdbcTemplate.queryForObject(GFSVoyageIntegrationQueryUtil.getVesselCheckCount,Integer.class);
//			
//			if (refcount != null && refcount > 0) {
//			
//			vesselMasterBean = jdbcTemplate.queryForObject(GFSVoyageIntegrationQueryUtil.getVesselSyncDetails,new Object[] { vesselcode }, new BeanPropertyRowMapper<>(VesselMasterBean.class));
//			
//			if (vesselMasterBean != null) {
//				
//				System.out.println("############################webservice#################################");
//
//				HttpClient httpClient = HttpClients.custom().build();
//
//				HttpResponse<String> benzConnection;
//				Unirest.setHttpClient(httpClient);
//
//				benzConnection = Unirest.post(tokenUrl).header("Content-Type", contenttype).header("Cookie", cookie)
//						.field("client_id", clientId).field("client_secret", clientSecret)
//						.field("grant_type", grantType).field("scope", scope).asString();
//
//				statusCode = benzConnection.getStatus();
//
//				if (statusCode == 200) {
//
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					String token = benzTokenObj.getString("access_token");
//					System.out.println(token);
//					
//					input = input + "[ {\r\n"
//					        + "\"vessel_code\":\"" + returnEmptyForNull(vesselMasterBean.getVesselCode()) + "\",\r\n"
//					        + "\"vessel_name\":\"" + returnEmptyForNull(vesselMasterBean.getVesselName()) + "\",\r\n"
//					        + "\"owners\":\"" + returnEmptyForNull(vesselMasterBean.getOwners()) + "\",\r\n"
//					        + "\"imo_no\":\"" + returnEmptyForNull(vesselMasterBean.getImoNo()) + "\",\r\n"
//					        + "\"flagofficial_no\":\"" + returnEmptyForNull(vesselMasterBean.getFlagOfficialNo()) + "\",\r\n"
//					        + "\"call_sign\":\"" + returnEmptyForNull(vesselMasterBean.getCallSign()) + "\",\r\n"
//					        + "\"year_place_build\":\"" + returnEmptyForNull(vesselMasterBean.getYearPlaceBuild()) + "\",\r\n"
//					        + "\"loa_lbp\":\"" + returnEmptyForNull(vesselMasterBean.getLoaLbp()) + "\",\r\n"
//					        + "\"beam\":" + vesselMasterBean.getBeam() + ",\r\n"
//					        + "\"gt_nt\":" + vesselMasterBean.getGtNt() + ",\r\n"
//					        + "\"net_reg_ton\":" + vesselMasterBean.getNetRegTon() + ",\r\n"
//					        + "\"summer_dwt_draft\":\"" + returnEmptyForNull(vesselMasterBean.getSummerDwtDraft()) + "\",\r\n"
//					        + "\"no_crew\":" + vesselMasterBean.getNoCrew() + ",\r\n"
//					        + "\"f_w_capacity\":" + vesselMasterBean.getFwCapacity() + ",\r\n"
//					        + "\"f_o_capacity\":" + vesselMasterBean.getFoCapacity() + ",\r\n"
//					        + "\"fuel_oil_type\":\"" + returnEmptyForNull(vesselMasterBean.getFuelOilType()) + "\",\r\n"
//					        + "\"f_o_consum_speed\":\"" + returnEmptyForNull(vesselMasterBean.getFoConsumpSpeed()) + "\",\r\n"
//					        + "\"g_o_capacity\":" + vesselMasterBean.getGoCapacity() + ",\r\n"
//					        + "\"gas_oil_type\":\"" + returnEmptyForNull(vesselMasterBean.getGasOilType()) + "\",\r\n"
//					        + "\"g_o_consum\":\"" + returnEmptyForNull(vesselMasterBean.getGoConsump()) + "\",\r\n"
//					        + "\"vessel_speed\":" + vesselMasterBean.getVesselSpeed() + ",\r\n"
//					        + "\"vessel_capacity\":" + vesselMasterBean.getVesselCapacity() + ",\r\n"
//					        + "\"vessel_iraq_capacity\":" + vesselMasterBean.getVesselIraqCapacity() + ",\r\n"
//					        + "\"created_by\":\"" + returnEmptyForNull(vesselMasterBean.getCreatedBy()) + "\",\r\n"
//					        + "\"created_dt\":\"" + convertSqlDateFormate(vesselMasterBean.getCreatedDt()) + "\",\r\n"
//					        + "\"modified_by\":\"" + returnEmptyForNull(vesselMasterBean.getModifiedBy()) + "\",\r\n"
//					        + "\"modified_dt\":\"" + convertSqlDateFormate(vesselMasterBean.getModifiedDt()) + "\",\r\n"
//					        + "\"acct_head_code\":\"" + returnEmptyForNull(vesselMasterBean.getAcctHeadCode()) + "\",\r\n"
//					        + "\"flag\":\"" + returnEmptyForNull(vesselMasterBean.getFlag()) + "\",\r\n"
//					        + "\"crane_capacity\":" + vesselMasterBean.getCraneCapacity() + ",\r\n"
//					        + "\"no_of_reefer\":" + vesselMasterBean.getNoOfReefer() + ",\r\n"
//					        + "\"geared\":\"" + returnEmptyForNull(vesselMasterBean.getGeared()) + "\",\r\n"
//					        + "\"high_cube_load\":\"" + returnEmptyForNull(vesselMasterBean.getHighCubeLoad()) + "\",\r\n"
//					        + "\"swl_capacity\":" + vesselMasterBean.getSwlCapacity() + ",\r\n"
//					        + "\"deck\":\"" + returnEmptyForNull(vesselMasterBean.getDeck()) + "\",\r\n"
//					        + "\"no_of_cranes\":" + vesselMasterBean.getNoOfCranes() + ",\r\n"
//					        + "\"steaming_fuel\":\"" + returnEmptyForNull(vesselMasterBean.getSteamingFuel()) + "\",\r\n"
//					        + "\"steaming_gas\":\"" + returnEmptyForNull(vesselMasterBean.getSteamingGas()) + "\",\r\n"
//					        + "\"vessel_active\":\"" + returnEmptyForNull(vesselMasterBean.getVesselActive()) + "\",\r\n"
//					        + "\"summar_dwt\":\"" + returnEmptyForNull(vesselMasterBean.getSummerDwt()) + "\",\r\n"
//					        + "\"summar_draft\":\"" + returnEmptyForNull(vesselMasterBean.getSummerDraft()) + "\",\r\n"
//					        + "\"class_code\":\"" + returnEmptyForNull(vesselMasterBean.getClassCode()) + "\",\r\n"
//					        + "\"summer_draft\":\"" + returnEmptyForNull(vesselMasterBean.getSummerDraft()) + "\",\r\n"
//					        + "\"dwt\":\"" + returnEmptyForNull(vesselMasterBean.getDwt()) + "\",\r\n"
//					        + "\"registry\":\"" + returnEmptyForNull(vesselMasterBean.getRegistry()) + "\",\r\n"
//					        + "\"nominal_teus\":\"" + returnEmptyForNull(vesselMasterBean.getNominalTeus()) + "\",\r\n"
//					        + "\"satc_no\":\"" + returnEmptyForNull(vesselMasterBean.getSatcNo()) + "\",\r\n"
//					        + "\"fo_me_cons_12_kts\":\"" + returnEmptyForNull(vesselMasterBean.getFoMeCons12Kts()) + "\",\r\n"
//					        + "\"fo_me_cons_13_kts\":\"" + returnEmptyForNull(vesselMasterBean.getFoMeCons13Kts()) + "\",\r\n"
//					        + "\"fo_me_cons_15_kts\":\"" + returnEmptyForNull(vesselMasterBean.getFoMeCons15Kts()) + "\",\r\n"
//					        + "\"fo_me_cons_16_kts\":\"" + returnEmptyForNull(vesselMasterBean.getFoMeCons16Kts()) + "\",\r\n"
//					        + "\"fo_me_cons_17_kts\":\"" + returnEmptyForNull(vesselMasterBean.getFoMeCons17Kts()) + "\",\r\n"
//					        + "\"per_aux_cons_sea\":\"" + returnEmptyForNull(vesselMasterBean.getPerAuxConsSea()) + "\",\r\n"
//					        + "\"port_cons_with_cranes\":\"" + returnEmptyForNull(vesselMasterBean.getPortConsWithCranes()) + "\",\r\n"
//					        + "\"port_cons_without_cranes\":\"" + returnEmptyForNull(vesselMasterBean.getPortConsWithoutCranes()) + "\",\r\n"
//					        + "\"per_reefer_cons_sea\":\"" + returnEmptyForNull(vesselMasterBean.getPerReeferConsSea()) + "\",\r\n"
//					        + "\"per_reefer_cons_port\":\"" + returnEmptyForNull(vesselMasterBean.getPerReeferConsPort()) + "\",\r\n"
//					        + "\"mobile_number\":\"" + returnEmptyForNull(vesselMasterBean.getMobileNumber()) + "\",\r\n"
//					        + "\"status\":\"" + returnEmptyForNull(vesselMasterBean.getStatus()) + "\",\r\n"
//					        + "\"vessel_draft_id\":\"" + returnEmptyForNull(vesselMasterBean.getVesselDraftId()) + "\",\r\n"
//					        + "\"from_date\":\"" + returnEmptyForNull(vesselMasterBean.getFromDate()) + "\",\r\n"
//					        + "\"to_date\":\"" + returnEmptyForNull(vesselMasterBean.getToDate()) + "\",\r\n"
//					        + "\"reg_ton\":" + vesselMasterBean.getRegTon() + ",\r\n"
//					        + "\"commercial_category\":\"" + returnEmptyForNull(vesselMasterBean.getCommercialCategory()) + "\",\r\n"
//					        + "\"commercial_vessel_type\":\"" + returnEmptyForNull(vesselMasterBean.getCommercialVesselType()) + "\",\r\n"
//					        + "\"charter_type\":\"" + returnEmptyForNull(vesselMasterBean.getCharterType()) + "\",\r\n"
//					        + "\"fo_me_cons_14_kts\":\"" + returnEmptyForNull(vesselMasterBean.getFoMeCons14Kts()) + "\",\r\n"
//					        + "\"fuel_oil_cst\":\"" + returnEmptyForNull(vesselMasterBean.getFuelOilCst()) + "\",\r\n"
//					        + "\"no_of_reefer_under\":" + vesselMasterBean.getNoOfReeferUnder() + ",\r\n"
//					        + "\"purchase_date\":\"" + convertSqlDateFormate(vesselMasterBean.getPurchaseDate()) + "\",\r\n"
//					        + "\"vessel_email_id\":\"" + returnEmptyForNull(vesselMasterBean.getVesselEmailId()) + "\",\r\n"
//					        + "\"minispeed\":" + vesselMasterBean.getMiniSpeed() + ",\r\n"
//					        + "\"maxspeed\":" + vesselMasterBean.getMaxSpeed() + "\r\n"
//					        + "}]\r\n";      		 
//				
//	         			System.out.print(input);
//
//					// Convert to JSONObject // JSONObject inputObj = new JSONObject(input);
//					JSONArray inputArray = new JSONArray(input);
//
//					Client restClient = Client.create();
//					WebResource webResource = restClient.resource(vesselUrl);
//					ClientResponse resp = webResource.type("application/json").accept("application/json")
//							.header("Authorization", "Bearer " + token).post(ClientResponse.class, inputArray.toString());
//
//					statusCode = resp.getStatus();
//
//					String responseEntity = resp.getEntity(String.class);
//					System.out.print(responseEntity);
//					
//					
//					if (statusCode == 400) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						//status = responseBody.getString("status");
//						message = responseBody.getString("message");
//						System.out.print(message);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, vesselcode, status,statusCode, input, message, "Vessel Master Sync - " + methodName);
//						returnbean.setMessage("Vessel Master Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 200) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						message = responseBody.getString("message");
//						System.out.print(message);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, vesselcode, status,statusCode, input, message, "Vessel Master Sync - " + methodName);
//						returnbean.setMessage("Vessel Master Sync Successfully..!");
//						returnbean.setSuccess(true);
//					} else if (statusCode == 401) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("error");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, vesselcode, status,statusCode, input, benzToken.toString(), "Vessel Master Sync - " + methodName);
//						returnbean.setMessage("Vessel Master Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 404) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, vesselcode, status,statusCode, input, benzToken.toString(), "Vessel Master Sync - " + methodName);
//						returnbean.setMessage("Vessel Master Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 502) {
//						String requestMesssage = extractMessageFromHtml(responseEntity);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, vesselcode, status,statusCode, input, requestMesssage, "Vessel Master Sync - " + methodName);
//						returnbean.setMessage("Country Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, vesselcode, status,statusCode, input, benzToken.toString(), "Vessel Master Sync - " + methodName);
//						returnbean.setMessage("Vessel Master Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					}
//					
//				}else {
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, vesselcode,benzConnection.getStatusText(), statusCode, benzToken.toString(),benzTokenObj.getString("error_description"), "Vessel Master Sync - " + methodName);
//					returnbean.setMessage("Vessel Master Sync Not Successfully..!");
//					returnbean.setSuccess(false);
//				}
//				
//			}
//			
//			} else {
//				returnbean.setMessage("Vessel Master Sync Automation has been Hold..!"); 
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, vesselcode, status, statusCode, input, message,"Vessel Master Sync - " + methodName);
//			returnbean.setMessage("Vessel Master Sync Not Successfully..!");
//		}
		return returnbean;
	}

	@Override
	public synchronized GFSVoyageIntegrationResultBean companyMasterSync(String companycode, String methodName) {

		CompanyMasterBean companyMasterBean = new CompanyMasterBean();
		GFSVoyageIntegrationResultBean returnbean = new GFSVoyageIntegrationResultBean();
		String input = "", message = "", errorMessage = "", status = "", error = "", error_description = "",error_codes = "";
		int statusCode = 0;
		String benzToken = null;
		Integer refcount = 0;
//		try {
//			
//			refcount = jdbcTemplate.queryForObject(GFSVoyageIntegrationQueryUtil.getCompanyCheckCount,Integer.class);
//			
//			if (refcount != null && refcount > 0) {
//			
//			companyMasterBean = jdbcTemplate.queryForObject(GFSVoyageIntegrationQueryUtil.getCompanySyncDetails,new Object[] { companycode }, new BeanPropertyRowMapper<>(CompanyMasterBean.class));
//			
//			if (companyMasterBean != null) {
//				
//				System.out.println("############################webservice#################################");
//
//				HttpClient httpClient = HttpClients.custom().build();
//
//				HttpResponse<String> benzConnection;
//				Unirest.setHttpClient(httpClient);
//
//				benzConnection = Unirest.post(tokenUrl).header("Content-Type", contenttype).header("Cookie", cookie)
//						.field("client_id", clientId).field("client_secret", clientSecret)
//						.field("grant_type", grantType).field("scope", scope).asString();
//
//				statusCode = benzConnection.getStatus();
//
//				if (statusCode == 200) {
//
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					String token = benzTokenObj.getString("access_token");
//					System.out.println(token);
//					
//					input = input + "[ {\r\n"
//					        + "\"company_code\":\"" + returnEmptyForNull(companyMasterBean.getCompanycode()) + "\",\r\n"
//					        + "\"company_name\":\"" + returnEmptyForNull(companyMasterBean.getCompanyname()) + "\",\r\n"
//					        + "\"address\":\"" + returnEmptyForNull(companyMasterBean.getAddress()) + "\",\r\n"
//					        + "\"ph_no\":\"" + returnEmptyForNull(companyMasterBean.getPhno()) + "\",\r\n"
//					        + "\"fax_no\":\"" + returnEmptyForNull(companyMasterBean.getFaxno()) + "\",\r\n"
//					        + "\"email\":\"" + returnEmptyForNull(companyMasterBean.getEmail()) + "\",\r\n"
//					        + "\"person_incharge\":\"" + returnEmptyForNull(companyMasterBean.getPersonincharge()) + "\",\r\n"
//					        + "\"relationship\":\"" + returnEmptyForNull(companyMasterBean.getRelationship()) + "\",\r\n"
//					        + "\"inter_comp_group\":\"" + returnEmptyForNull(companyMasterBean.getIntercompgroup()) + "\",\r\n"
//					        + "\"created_by\":\"" + returnEmptyForNull(companyMasterBean.getCreatedby()) + "\",\r\n"
//					        + "\"created_date\":\"" + convertSqlDateFormate(companyMasterBean.getCreateddate()) + "\",\r\n"
//					        + "\"modified_by\":\"" + returnEmptyForNull(companyMasterBean.getModifiedby()) + "\",\r\n"
//					        + "\"modified_date\":\"" + convertSqlDateFormate(companyMasterBean.getModifieddate()) + "\",\r\n"
//					        + "\"location\":\"" + returnEmptyForNull(companyMasterBean.getLocation()) + "\",\r\n"
//					        + "\"currency\":\"" + returnEmptyForNull(companyMasterBean.getCurrency()) + "\",\r\n"
//					        + "\"short_name\":\"" + returnEmptyForNull(companyMasterBean.getShortname()) + "\",\r\n"
//					        + "\"display_name\":\"" + returnEmptyForNull(companyMasterBean.getDisplayname()) + "\",\r\n"
//					        + "\"display_address\":\"" + returnEmptyForNull(companyMasterBean.getDisplayaddress()) + "\",\r\n"
//					        + "\"is_operation\":\"" + returnEmptyForNull(companyMasterBean.getIsoperation()) + "\",\r\n"
//					        + "\"country\":\"" + returnEmptyForNull(companyMasterBean.getCountry()) + "\",\r\n"
//					        + "\"account_head\":\"" + returnEmptyForNull(companyMasterBean.getAccounthead()) + "\",\r\n"
//					        + "\"intra_name\":\"" + returnEmptyForNull(companyMasterBean.getIntraname()) + "\",\r\n"
//					        + "\"vat_no\":\"" + returnEmptyForNull(companyMasterBean.getVatno()) + "\",\r\n"
//					        + "\"active\":\"" + returnEmptyForNull(companyMasterBean.getActive()) + "\"\r\n"
//					        + "}]\r\n";     		 
//				
//	         			System.out.print(input);
//
//					// Convert to JSONObject // JSONObject inputObj = new JSONObject(input);
//					JSONArray inputArray = new JSONArray(input);
//
//					Client restClient = Client.create();
//					WebResource webResource = restClient.resource(companyUrl);
//					ClientResponse resp = webResource.type("application/json").accept("application/json")
//							.header("Authorization", "Bearer " + token).post(ClientResponse.class, inputArray.toString());
//
//					statusCode = resp.getStatus();
//
//					String responseEntity = resp.getEntity(String.class);
//					System.out.print(responseEntity);
//					
//					
//					if (statusCode == 400) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						//status = responseBody.getString("status");
//						message = responseBody.getString("message");
//						System.out.print(message);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, companycode, status,statusCode, input, message, "Company Master Sync - " + methodName);
//						returnbean.setMessage("Company Master Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 200) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						message = responseBody.getString("message");
//						System.out.print(message);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, companycode, status,statusCode, input, message, "Company Master Sync - " + methodName);
//						returnbean.setMessage("Company Master Sync Successfully..!");
//						returnbean.setSuccess(true);
//					} else if (statusCode == 401) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("error");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, companycode, status,statusCode, input, benzToken.toString(), "Company Master Sync - " + methodName);
//						returnbean.setMessage("Company Master Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 404) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, companycode, status,statusCode, input, benzToken.toString(), "Company Master Sync - " + methodName);
//						returnbean.setMessage("Company Master Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 502) {
//						String requestMesssage = extractMessageFromHtml(responseEntity);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, companycode, status,statusCode, input, requestMesssage, "Company Master Sync - " + methodName);
//						returnbean.setMessage("Country Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, companycode, status,statusCode, input, benzToken.toString(), "Company Master Sync - " + methodName);
//						returnbean.setMessage("Company Master Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					}
//					
//				}else {
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, companycode,benzConnection.getStatusText(), statusCode, benzToken.toString(),benzTokenObj.getString("error_description"), "Company Master Sync - " + methodName);
//					returnbean.setMessage("Company Master Sync Not Successfully..!");
//					returnbean.setSuccess(false);
//				}
//				
//			}
//			
//			} else {
//				returnbean.setMessage("Company Master Sync Automation has been Hold..!"); 
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, companycode, status, statusCode, input, message,"Company Master Sync - " + methodName);
//			returnbean.setMessage("Company Master Sync Not Successfully..!");
//		}
		return returnbean;
	}

	@Override
	public GFSVoyageIntegrationResultBean vendorMasterSync(String vendorCode, String methodName) {

		VendorMasterBean vendorMasterBean = new VendorMasterBean();
		GFSVoyageIntegrationResultBean returnbean = new GFSVoyageIntegrationResultBean();
		String input = "", message = "", errorMessage = "", status = "", error = "", error_description = "",error_codes = "";
		int statusCode = 0;
		String benzToken = null;
		Integer refcount = 0;
//		try {
//			
//			refcount = jdbcTemplate.queryForObject(GFSVoyageIntegrationQueryUtil.getVendorCheckCount,Integer.class);
//			
//			if (refcount != null && refcount > 0) {
//			
//				vendorMasterBean = jdbcTemplate.queryForObject(GFSVoyageIntegrationQueryUtil.getVendorSyncDetails,new Object[] { vendorCode }, new BeanPropertyRowMapper<>(VendorMasterBean.class));
//			
//			if (vendorMasterBean != null) {
//				
//				System.out.println("############################webservice#################################");
//
//				HttpClient httpClient = HttpClients.custom().build();
//
//				HttpResponse<String> benzConnection;
//				Unirest.setHttpClient(httpClient);
//
//				benzConnection = Unirest.post(tokenUrl).header("Content-Type", contenttype).header("Cookie", cookie)
//						.field("client_id", clientId).field("client_secret", clientSecret)
//						.field("grant_type", grantType).field("scope", scope).asString();
//
//				statusCode = benzConnection.getStatus();
//
//				if (statusCode == 200) {
//
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					String token = benzTokenObj.getString("access_token");
//					System.out.println(token);
//					
//					input = input + "[ {\r\n"
//					        + "\"vendor_name\":\"" + returnEmptyForNull(vendorMasterBean.getVendorName()) + "\",\r\n"
//					        + "\"vendor_code\":\"" + returnEmptyForNull(vendorMasterBean.getVendorCode()) + "\",\r\n"
//					        + "\"vendor_address\":\"" + returnEmptyForNull(vendorMasterBean.getVendorAddress()).replace("\n", "\\n") + "\",\r\n"
//					        + "\"vendor_address1\":\"" + returnEmptyForNull(vendorMasterBean.getVendorAddress1()).replace("\n", "\\n") + "\",\r\n"
//					        + "\"vendor_country_id\":\"" + returnEmptyForNull(vendorMasterBean.getVendorCountryId()) + "\",\r\n"
//					        + "\"vendor_off_tel_num\":\"" + returnEmptyForNull(vendorMasterBean.getVendorOffTelNum()) + "\",\r\n"
//					        + "\"vendor_fax_num\":\"" + returnEmptyForNull(vendorMasterBean.getVendorFaxNum()) + "\",\r\n"
//					        + "\"vendor_telex_num\":\"" + returnEmptyForNull(vendorMasterBean.getVendorTelexNum()) + "\",\r\n"
//					        + "\"vendor_email\":\"" + returnEmptyForNull(vendorMasterBean.getVendorEmail()) + "\",\r\n"
//					        + "\"vendor_credit_limit\":\"" + returnEmptyForNull(vendorMasterBean.getVendorCreditLimit()) + "\",\r\n"
//					        + "\"vendor_curr_code\":\"" + returnEmptyForNull(vendorMasterBean.getVendorCurrCode()) + "\",\r\n"
//					        + "\"vendor_exg_rate\":\"" + returnEmptyForNull(vendorMasterBean.getVendorExgRate()) + "\",\r\n"
//					        + "\"vendor_contact_person\":\"" + returnEmptyForNull(vendorMasterBean.getVendorContactPerson()) + "\",\r\n"
//					        + "\"vendor_contact_email\":\"" + returnEmptyForNull(vendorMasterBean.getVendorContactEmail()) + "\",\r\n"
//					        + "\"vendor_contact_tel_num\":\"" + returnEmptyForNull(vendorMasterBean.getVendorContactTelNum()) + "\",\r\n"
//					        + "\"vendor_contact_fax_num\":\"" + returnEmptyForNull(vendorMasterBean.getVendorContactFaxNum()) + "\",\r\n"
//					        + "\"vendor_type\":\"" + returnEmptyForNull(vendorMasterBean.getVendorType()) + "\",\r\n"
//					        + "\"vendor_jv_type\":\"" + returnEmptyForNull(vendorMasterBean.getVendorJvType()) + "\",\r\n"
//					        + "\"vendor_active\":\"" + returnEmptyForNull(vendorMasterBean.getVendorActive()) + "\",\r\n"
//					        + "\"vendor_credit_period\":\"" + returnEmptyForNull(vendorMasterBean.getVendorCreditPeriod()) + "\",\r\n"
//					        + "\"vendor_credit_period_type\":\"" + returnEmptyForNull(vendorMasterBean.getVendorCreditPeriodType()) + "\",\r\n"
//					        + "\"vendor_credit_amt\":\"" + returnEmptyForNull(vendorMasterBean.getVendorCreditAmt()) + "\",\r\n"
//					        + "\"bene_bank_acct_num\":\"" + returnEmptyForNull(vendorMasterBean.getBeneBankAcctNum()) + "\",\r\n"
//					        + "\"bene_bank_acct_name\":\"" + returnEmptyForNull(vendorMasterBean.getBeneBankAcctName()) + "\",\r\n"
//					        + "\"bene_address\":\"" + returnEmptyForNull(vendorMasterBean.getBeneAddress()) + "\",\r\n"
//					        + "\"bene_swift_code\":\"" + returnEmptyForNull(vendorMasterBean.getBeneSwiftCode()) + "\",\r\n"
//					        + "\"corres_bank_acct_num\":\"" + returnEmptyForNull(vendorMasterBean.getCorresBankAcctNum()) + "\",\r\n"
//					        + "\"corres_bank_acct_name\":\"" + returnEmptyForNull(vendorMasterBean.getCorresBankAcctName()) + "\",\r\n"
//					        + "\"corres_bank_acct_addr\":\"" + returnEmptyForNull(vendorMasterBean.getCorresBankAcctAddr()) + "\",\r\n"
//					        + "\"corres_bank_swift_code\":\"" + returnEmptyForNull(vendorMasterBean.getCorresBankSwiftCode()) + "\",\r\n"
//					        + "\"vendor_short_name\":\"" + returnEmptyForNull(vendorMasterBean.getVendorShortName()) + "\",\r\n"
//					        + "\"vendor_credit_amt_type\":\"" + returnEmptyForNull(vendorMasterBean.getVendorCreditAmtType()) + "\",\r\n"
//					        + "\"created_by\":\"" + returnEmptyForNull(vendorMasterBean.getCreatedBy()) + "\",\r\n"
//					        + "\"created_date\":\"" + convertSqlDateFormate(vendorMasterBean.getCreatedDate()) + "\",\r\n"
//					        + "\"modified_by\":\"" + returnEmptyForNull(vendorMasterBean.getModifiedBy()) + "\",\r\n"
//					        + "\"modified_date\":\"" + convertSqlDateFormate(vendorMasterBean.getModifiedDate()) + "\",\r\n"
//					        + "\"acct_head_code\":\"" + returnEmptyForNull(vendorMasterBean.getAcctHeadCode()) + "\",\r\n"
//					        + "\"bunker_supplier\":\"" + returnEmptyForNull(vendorMasterBean.getBunkerSupplier()) + "\",\r\n"
//					        + "\"opening_balance\":\"" + returnEmptyForNull(vendorMasterBean.getOpeningBalance()) + "\",\r\n"
//					        + "\"opening_balance_dt\":\"" + convertSqlDateFormate(vendorMasterBean.getOpeningBalanceDt()) + "\",\r\n"
//					        + "\"related_party\":\"" + returnEmptyForNull(vendorMasterBean.getRelatedParty()) + "\",\r\n"
//					        + "\"vat_no\":\"" + returnEmptyForNull(vendorMasterBean.getVatNo()) + "\"\r\n"
//					        + "} ]";
//   		 
//				
//	         			System.out.print(input);
//
//					// Convert to JSONObject // JSONObject inputObj = new JSONObject(input);
//					JSONArray inputArray = new JSONArray(input);
//
//					Client restClient = Client.create();
//					WebResource webResource = restClient.resource(vendorUrl);
//					ClientResponse resp = webResource.type("application/json").accept("application/json")
//							.header("Authorization", "Bearer " + token).post(ClientResponse.class, inputArray.toString());
//
//					statusCode = resp.getStatus();
//
//					String responseEntity = resp.getEntity(String.class);
//					System.out.print(responseEntity);
//					
//					
//					if (statusCode == 400) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						//status = responseBody.getString("status");
//						message = responseBody.getString("message");
//						System.out.print(message);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, vendorCode, status,statusCode, input, message, "Vendor Master Sync - " + methodName);
//						returnbean.setMessage("Vendor Master Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 200) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						message = responseBody.getString("message");
//						System.out.print(message);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, vendorCode, status,statusCode, input, message, "Vendor Master Sync - " + methodName);
//						returnbean.setMessage("Vendor Master Sync Successfully..!");
//						returnbean.setSuccess(true);
//					} else if (statusCode == 401) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("error");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, vendorCode, status,statusCode, input, benzToken.toString(), "Vendor Master Sync - " + methodName);
//						returnbean.setMessage("Vendor Master Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 404) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, vendorCode, status,statusCode, input, benzToken.toString(), "Vendor Master Sync - " + methodName);
//						returnbean.setMessage("Vendor Master Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 502) {
//						String requestMesssage = extractMessageFromHtml(responseEntity);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, vendorCode, status,statusCode, input, requestMesssage, "Vendor Master Sync - " + methodName);
//						returnbean.setMessage("Vendor Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, vendorCode, status,statusCode, input, benzToken.toString(), "Vendor Master Sync - " + methodName);
//						returnbean.setMessage("Vendor Master Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					}
//					
//				}else {
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, vendorCode,benzConnection.getStatusText(), statusCode, benzToken.toString(),benzTokenObj.getString("error_description"), "Vendor Master Sync - " + methodName);
//					returnbean.setMessage("Vendor Master Sync Not Successfully..!");
//					returnbean.setSuccess(false);
//				}
//				
//			}
//			
//			} else {
//				returnbean.setMessage("Vendor Master Sync Automation has been Hold..!"); 
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, vendorCode, status, statusCode, input, message,"Vendor Master Sync - " + methodName);
//			returnbean.setMessage("Vendor Master Sync Not Successfully..!");
//		}
		return returnbean;
	}


	
	@Override
	public GFSVoyageIntegrationResultBean safeenTestService() {
	    GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();

//	    try {
//	        //URL url = new URL("https://sfms.adports.ae/SAFEEN/app/safeenIntegration/safeenTestService");
//	    	
//	    	  URL url = new URL("http://localhost:8060//SAFEEN/app/safeenIntegration/safeenTestService");
//
//	        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
//	        connection.setRequestMethod("GET");
//
//	        BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
//	        StringBuilder content = new StringBuilder();
//	        String inputLine;
//	        while ((inputLine = in.readLine()) != null) {
//	            content.append(inputLine);
//	        }
//	        in.close();
//
//	        JSONObject jsonObj = new JSONObject(content.toString());
//	        JSONArray voyageList = jsonObj.getJSONArray("SAFEENVoyageBean");
//
//	        JSONArray jsonArray = new JSONArray();
//
//	        for (int i = 0; i < voyageList.length(); i++) {
//	            JSONObject row = voyageList.getJSONObject(i);
//	            JSONObject json = new JSONObject();
//
//	            json.put("vessel_name", returnEmptyForNull(row.optString("vesselname")));
//	            json.put("port_sequence", returnEmptyForNull(row.optString("portsequence")));
//	            json.put("registry", returnEmptyForNull(row.optString("registry")));
//	            json.put("imo_no", returnEmptyForNull(row.optString("imono")));
//	            json.put("call_sign", returnEmptyForNull(row.optString("callsign")));
//	            json.put("service", returnEmptyForNull(row.optString("service")));
//	            json.put("activity_name", returnEmptyForNull(row.optString("activityname")));
//	            json.put("sch_start_date", convertSqlDateFormate(row.optString("schstartdate")));
//	            json.put("sch_end_date", convertSqlDateFormate(row.optString("schenddate")));
//	            json.put("vessel_optr", returnEmptyForNull(row.optString("vesseloptr")));
//	            json.put("reason", returnEmptyForNull(row.optString("reason")));
//	            json.put("voyage_id", returnEmptyForNull(row.optString("voyageid")));
//	            json.put("from_port_id", returnEmptyForNull(row.optString("fromportid")));
//	            json.put("to_port_id", returnEmptyForNull(row.optString("toportid")));
//	            json.put("eta", convertSqlDateFormate(row.optString("eta")));
//	            json.put("ata", convertSqlDateFormate(row.optString("ata")));
//	            json.put("berth_hour", returnEmptyForNull(row.optString("berthhour")));
//	            json.put("berth_min", returnEmptyForNull(row.optString("berthmin")));
//	            json.put("etb", convertSqlDateFormate(row.optString("etb")));
//	            json.put("atb", convertSqlDateFormate(row.optString("atb")));
//	            json.put("stay_hrs", returnEmptyForNull(row.optString("stayhrs")));
//	            json.put("stay_min", returnEmptyForNull(row.optString("staymin")));
//	            json.put("stay_hrs_con", returnEmptyForNull(row.optString("stayhrscon")));
//	            json.put("etd", convertSqlDateFormate(row.optString("etd")));
//	            json.put("atd", convertSqlDateFormate(row.optString("atd")));
//	            json.put("distance", returnEmptyForNull(row.optString("distance")));
//	            json.put("speed", returnEmptyForNull(row.optString("speed")));
//	            json.put("steaming_hour", returnEmptyForNull(row.optString("steaminghour")));
//	            json.put("steaming_min", returnEmptyForNull(row.optString("steamingmin")));
//	            json.put("steaming_cont_hour", returnEmptyForNull(row.optString("steamingconthour")));
//	            json.put("rotation_no", returnEmptyForNull(row.optString("rotationno")));
//	            json.put("created_date", convertSqlDateFormate(row.optString("createddate")));
//	            json.put("modified_dt", convertSqlDateFormate(row.optString("modifieddt")));
//	            json.put("type_of_operation", returnEmptyForNull(row.optString("typeofOperation")));
//	            json.put("systemflag", returnEmptyForNull(row.optString("systemflag")));
//
//	            jsonArray.put(json);
//	        }
//
//	        String input = jsonArray.toString(); 
//	        //safeenCountryMasterSync(input);
//	      //  safeenVoyageSync(input);
//
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	    }

	    return bean;
	}

	@Override
	public GFSVoyageIntegrationResultBean userSync(String empId, String methodName) {

		EmployeeMasterBean employeeMasterBean = new EmployeeMasterBean();
		GFSVoyageIntegrationResultBean returnbean = new GFSVoyageIntegrationResultBean();
		String input = "", message = "", errorMessage = "", status = "", error = "", error_description = "",error_codes = "";
		int statusCode = 0;
		String benzToken = null;
		Integer refcount = 0;
//		try {
//			
//			refcount = jdbcTemplate.queryForObject(GFSVoyageIntegrationQueryUtil.getUserCheckCount,Integer.class);
//			
//			if (refcount != null && refcount > 0) {
//			
//				employeeMasterBean = jdbcTemplate.queryForObject(GFSVoyageIntegrationQueryUtil.getUserSyncDetails,new Object[] { empId }, new BeanPropertyRowMapper<>(EmployeeMasterBean.class));
//			
//			if (employeeMasterBean != null) {
//				
//				System.out.println("############################webservice#################################");
//
//				HttpClient httpClient = HttpClients.custom().build();
//
//				HttpResponse<String> benzConnection;
//				Unirest.setHttpClient(httpClient);
//
//				benzConnection = Unirest.post(tokenUrl).header("Content-Type", contenttype).header("Cookie", cookie)
//						.field("client_id", clientId).field("client_secret", clientSecret)
//						.field("grant_type", grantType).field("scope", scope).asString();
//
//				statusCode = benzConnection.getStatus();
//
//				if (statusCode == 200) {
//
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					String token = benzTokenObj.getString("access_token");
//					System.out.println(token);
//					
//					input = input + "[ {\r\n"
//						    + "\"empId\":\"" + returnEmptyForNull(employeeMasterBean.getEmpId()) + "\",\r\n"
//						    + "\"empName\":\"" + returnEmptyForNull(employeeMasterBean.getEmpName()) + "\",\r\n"
//						    + "\"dtOfJoin\":\"" + convertSqlDateFormate(employeeMasterBean.getDtOfJoin()) + "\",\r\n"
//						    + "\"dtOfBirth\":\"" + convertSqlDateFormate(employeeMasterBean.getDtOfBirth()) + "\",\r\n"
//						    + "\"brthIdenty\":\"" + returnEmptyForNull(employeeMasterBean.getBrthIdenty()) + "\",\r\n"
//						    + "\"bloodGroup\":\"" + returnEmptyForNull(employeeMasterBean.getBloodGroup()) + "\",\r\n"
//						    + "\"designation\":\"" + returnEmptyForNull(employeeMasterBean.getDesignation()) + "\",\r\n"
//						    + "\"dept\":\"" + returnEmptyForNull(employeeMasterBean.getDept()) + "\",\r\n"
//						    + "\"acctHeadCode\":\"" + returnEmptyForNull(employeeMasterBean.getAcctHeadCode()) + "\",\r\n"
//						    + "\"basicPay\":\"" + returnEmptyForNull(employeeMasterBean.getBasicPay()) + "\",\r\n"
//						    + "\"grossSal\":\"" + returnEmptyForNull(employeeMasterBean.getGrossSal()) + "\",\r\n"
//						    + "\"netSal\":\"" + returnEmptyForNull(employeeMasterBean.getNetSal()) + "\",\r\n"
//						    + "\"address\":\"" + returnEmptyForNull(employeeMasterBean.getAddress()).replace("\n", "\\n") + "\",\r\n"
//						    + "\"contactNo\":\"" + returnEmptyForNull(employeeMasterBean.getContactNo()) + "\",\r\n"
//						    + "\"emailId\":\"" + returnEmptyForNull(employeeMasterBean.getEmailId()) + "\",\r\n"
//						    + "\"password\":\"" + returnEmptyForNull(employeeMasterBean.getPassword()) + "\",\r\n"
//						    + "\"passportNo\":\"" + returnEmptyForNull(employeeMasterBean.getPassportNo()) + "\",\r\n"
//						    + "\"placeIssue\":\"" + returnEmptyForNull(employeeMasterBean.getPlaceIssue()) + "\",\r\n"
//						    + "\"status\":\"" + returnEmptyForNull(employeeMasterBean.isStatus()) + "\",\r\n"
//						    + "\"saRight\":\"" + returnEmptyForNull(employeeMasterBean.isSaRight()) + "\",\r\n"
//						    + "\"paymentMode\":\"" + returnEmptyForNull(employeeMasterBean.getPaymentMode()) + "\",\r\n"
//						    + "\"bankAcctNo\":\"" + returnEmptyForNull(employeeMasterBean.getBankacctNo()) + "\",\r\n"
//						    + "\"createdBy\":\"" + returnEmptyForNull(employeeMasterBean.getCreatedBy()) + "\",\r\n"
//						    + "\"createdDt\":\"" + convertSqlDateFormate(employeeMasterBean.getCreatedDt()) + "\",\r\n"
//						    + "\"modifiedBy\":\"" + returnEmptyForNull(employeeMasterBean.getModifiedBy()) + "\",\r\n"
//						    + "\"modifiedDt\":\"" + convertSqlDateFormate(employeeMasterBean.getModifiedDt()) + "\",\r\n"
//						    + "\"dtOfLeave\":\"" + convertSqlDateFormate(employeeMasterBean.getDtOfLeave()) + "\",\r\n"
//						    + "\"dtProbationFrom\":\"" + convertSqlDateFormate(employeeMasterBean.getDtProbationFrom()) + "\",\r\n"
//						    + "\"dtProbationTo\":\"" + convertSqlDateFormate(employeeMasterBean.getDtProbationTo()) + "\",\r\n"
//						    + "\"confirmationDt\":\"" + convertSqlDateFormate(employeeMasterBean.getConfirmationDt()) + "\",\r\n"
//						    + "\"companyCode\":\"" + returnEmptyForNull(employeeMasterBean.getCompanyCode()) + "\",\r\n"
//						    + "\"accessStatus\":\"" + returnEmptyForNull(employeeMasterBean.getAccessStatus()) + "\",\r\n"
//						    + "\"chPasswordDt\":\"" + convertSqlDateFormate(employeeMasterBean.getChPasswordDt()) + "\",\r\n"
//						    + "\"loginFlag\":\"" + returnEmptyForNull(employeeMasterBean.getLoginFlag()) + "\",\r\n"
//						    + "\"port\":\"" + returnEmptyForNull(employeeMasterBean.getPort()) + "\",\r\n"
//						    + "\"profileImg\":\"" + returnEmptyForNull(employeeMasterBean.getProfileImg()) + "\",\r\n"
//						    + "\"serviceLoc\":\"" + returnEmptyForNull(employeeMasterBean.getServiceLoc()) + "\",\r\n"
//						    + "\"assignedSupportUser\":\"" + returnEmptyForNull(employeeMasterBean.getAssignedSupportUser()) + "\",\r\n"
//						    + "\"fileRemarks\":\"" + returnEmptyForNull(employeeMasterBean.getFileRemarks()) + "\",\r\n"
//						    + "\"deactiveDt\":\"" + convertSqlDateFormate(employeeMasterBean.getDeactiveDt()) + "\"\r\n"
//						    + "} ]";
//				
//	         			System.out.print(input);
//
//					// Convert to JSONObject // JSONObject inputObj = new JSONObject(input);
//					JSONArray inputArray = new JSONArray(input);
//
//					Client restClient = Client.create();
//					WebResource webResource = restClient.resource(userUrl);
//					ClientResponse resp = webResource.type("application/json").accept("application/json")
//							.header("Authorization", "Bearer " + token).post(ClientResponse.class, inputArray.toString());
//
//					statusCode = resp.getStatus();
//
//					String responseEntity = resp.getEntity(String.class);
//					System.out.print(responseEntity);
//					
//					
//					if (statusCode == 400) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						//status = responseBody.getString("status");
//						message = responseBody.getString("message");
//						System.out.print(message);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, empId, status,statusCode, input, message, "Employee Master Sync - " + methodName);
//						returnbean.setMessage("Employee Master Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 200) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						message = responseBody.getString("message");
//						System.out.print(message);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, empId, status,statusCode, input, message, "Employee Master Sync - " + methodName);
//						returnbean.setMessage("Employee Master Sync Successfully..!");
//						returnbean.setSuccess(true);
//					} else if (statusCode == 401) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("error");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, empId, status,statusCode, input, benzToken.toString(), "Employee Master Sync - " + methodName);
//						returnbean.setMessage("Employee Master Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 404) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, empId, status,statusCode, input, benzToken.toString(), "Employee Master Sync - " + methodName);
//						returnbean.setMessage("Employee Master Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else if (statusCode == 502) {
//						String requestMesssage = extractMessageFromHtml(responseEntity);
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, empId, status,statusCode, input, requestMesssage, "Employee Master Sync - " + methodName);
//						returnbean.setMessage("Vendor Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					} else {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						int iTemp = jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, empId, status,statusCode, input, benzToken.toString(), "Employee Master Sync - " + methodName);
//						returnbean.setMessage("Employee Master Sync Not Successfully..!");
//						returnbean.setSuccess(false);
//					}
//					
//				}else {
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, empId,benzConnection.getStatusText(), statusCode, benzToken.toString(),benzTokenObj.getString("error_description"), "Employee Master Sync - " + methodName);
//					returnbean.setMessage("Employee Master Sync Not Successfully..!");
//					returnbean.setSuccess(false);
//				}
//				
//			}
//			
//			} else {
//				returnbean.setMessage("Employee Master Sync Automation has been Hold..!"); 
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//			jdbcTemplate.update(GFSVoyageIntegrationQueryUtil.inserMasterLog, empId, status, statusCode, input, message,"Employee Master Sync - " + methodName);
//			returnbean.setMessage("Employee Master Sync Not Successfully..!");
//		}
		return returnbean;
	}


	
}
