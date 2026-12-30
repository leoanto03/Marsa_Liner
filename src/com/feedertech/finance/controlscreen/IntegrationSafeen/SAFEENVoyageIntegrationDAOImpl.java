package com.feedertech.finance.controlscreen.IntegrationSafeen;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.json.JSONArray;
import org.json.JSONObject;
import org.jsoup.Jsoup;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class SAFEENVoyageIntegrationDAOImpl implements SAFEENVoyageIntegrationDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	// MARSALINER and SAFEEN Master API Token URL
	private static String tokenUrl;
	private static String cookie;
	private static String contenttype;
	private static String clientId;
	private static String clientSecret;
	private static String grantType;
	private static String scope;

	// MARSALINER and SAFEEN Master API Token URL
	private static String tokenUrlSafeen;
	private static String cookieSafeen;
	private static String contenttypeSafeen;
	private static String clientIdSafeen;
	private static String clientSecretSafeen;
	private static String grantTypeSafeen;
	private static String scopeSafeen;

	// MARSALINER Master API URL Link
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

	// SAFEEN Master API URL Link
	private static String safeenCountryUrl;
	private static String safeenPortUrl;
	private static String safeenActivityUrl;
	private static String safeeniDstanceUrl;
	private static String safeenServiceUrl;
	private static String safeenSectorPortUrl;
	private static String safeenVesselUrl;
	private static String safeenCompanyUrl;
	private static String safeenVoyageUrl;
	private static String safeenVendorUrl;

	@Value("${oauth.token.url}")
	public void setTokenUrl(String tokenUrl) {
		SAFEENVoyageIntegrationDAOImpl.tokenUrl = tokenUrl;
	}

	@Value("${oauth.cookie}")
	public void setCookie(String cookie) {
		SAFEENVoyageIntegrationDAOImpl.cookie = cookie;
	}

	@Value("${oauth.content-type}")
	public void setContenttype(String contenttype) {
		SAFEENVoyageIntegrationDAOImpl.contenttype = contenttype;
	}

	@Value("${oauth.client.id}")
	public void setClientId(String clientId) {
		SAFEENVoyageIntegrationDAOImpl.clientId = clientId;
	}

	@Value("${oauth.client.secret}")
	public void setClientSecret(String clientSecret) {
		SAFEENVoyageIntegrationDAOImpl.clientSecret = clientSecret;
	}

	@Value("${oauth.grant.type}")
	public void setGrantType(String grantType) {
		SAFEENVoyageIntegrationDAOImpl.grantType = grantType;
	}

	@Value("${oauth.scope}")
	public void setScope(String scope) {
		SAFEENVoyageIntegrationDAOImpl.scope = scope;
	}

	@Value("${oauth.service.voyage.url}")
	public void setVoyageUrl(String voyageUrl) {
		SAFEENVoyageIntegrationDAOImpl.voyageUrl = voyageUrl;
	}

	@Value("${oauth.service.activity.url}")
	public void setSctivityUrl(String activityUrl) {
		SAFEENVoyageIntegrationDAOImpl.activityUrl = activityUrl;
	}

	@Value("${oauth.service.country.url}")
	public void setCountryUrl(String countryUrl) {
		SAFEENVoyageIntegrationDAOImpl.countryUrl = countryUrl;
	}

	@Value("${oauth.service.port.url}")
	public void setPortUrl(String portUrl) {
		SAFEENVoyageIntegrationDAOImpl.portUrl = portUrl;
	}

	@Value("${oauth.service.distance.url}")
	public void setDistanceUrl(String distanceUrl) {
		SAFEENVoyageIntegrationDAOImpl.distanceUrl = distanceUrl;
	}

	@Value("${oauth.service.sector.url}")
	public void setServiceUrl(String serviceUrl) {
		SAFEENVoyageIntegrationDAOImpl.serviceUrl = serviceUrl;
	}

	@Value("${oauth.service.sectorPort.url}")
	public void setServicePortUrl(String servicePortUrl) {
		SAFEENVoyageIntegrationDAOImpl.servicePortUrl = servicePortUrl;
	}

	@Value("${oauth.service.vessel.url}")
	public void setVesselUrl(String vesselUrl) {
		SAFEENVoyageIntegrationDAOImpl.vesselUrl = vesselUrl;
	}

	@Value("${oauth.service.company.url}")
	public void setCompanyUrl(String companyUrl) {
		SAFEENVoyageIntegrationDAOImpl.companyUrl = companyUrl;
	}

	@Value("${oauth.service.vendor.url}")
	public void setVendorUrl(String vendorUrl) {
		SAFEENVoyageIntegrationDAOImpl.vendorUrl = vendorUrl;
	}

	@Value("${oauth.service.safeenCountryUrl.url}")
	public void setSafeenCountryUrl(String safeenCountryUrl) {
		SAFEENVoyageIntegrationDAOImpl.safeenCountryUrl = safeenCountryUrl;
	}

	@Value("${oauth.service.safeenPortUrl.url}")
	public void setSafeenPortUrl(String safeenPortUrl) {
		SAFEENVoyageIntegrationDAOImpl.safeenPortUrl = safeenPortUrl;
	}

	@Value("${oauth.service.safeenActivityUrl.url}")
	public void setSafeenActivityUrl(String safeenActivityUrl) {
		SAFEENVoyageIntegrationDAOImpl.safeenActivityUrl = safeenActivityUrl;
	}

	@Value("${oauth.service.safeeniDstanceUrl.url}")
	public void setSafeeniDstanceUrl(String safeeniDstanceUrl) {
		SAFEENVoyageIntegrationDAOImpl.safeeniDstanceUrl = safeeniDstanceUrl;
	}

	@Value("${oauth.service.safeenServiceUrl.url}")
	public void setSafeenServiceUrl(String safeenServiceUrl) {
		SAFEENVoyageIntegrationDAOImpl.safeenServiceUrl = safeenServiceUrl;
	}

	@Value("${oauth.service.safeenSectorPortUrl.url}")
	public void setSafeenSectorPortUrl(String safeenSectorPortUrl) {
		SAFEENVoyageIntegrationDAOImpl.safeenSectorPortUrl = safeenSectorPortUrl;
	}

	@Value("${oauth.service.safeenVesselUrl.url}")
	public void setSafeenVesselUrl(String safeenVesselUrl) {
		SAFEENVoyageIntegrationDAOImpl.safeenVesselUrl = safeenVesselUrl;
	}

	@Value("${oauth.service.safeenCompanyUrl.url}")
	public void setSafeenCompanyUrl(String safeenCompanyUrl) {
		SAFEENVoyageIntegrationDAOImpl.safeenCompanyUrl = safeenCompanyUrl;
	}

	@Value("${oauth.service.safeenVoyageUrl.url}")
	public void setSafeenVoyageUrl(String safeenVoyageUrl) {
		SAFEENVoyageIntegrationDAOImpl.safeenVoyageUrl = safeenVoyageUrl;
	}

	@Value("${oauth.service.safeenVendorUrl.url}")
	public void setsSfeenVendorUrl(String safeenVendorUrl) {
		SAFEENVoyageIntegrationDAOImpl.safeenVendorUrl = safeenVendorUrl;
	}

	@Value("${oauth.safeen.token.url}")
	public void setTokenUrlSafeen(String tokenUrlSafeen) {
		SAFEENVoyageIntegrationDAOImpl.tokenUrlSafeen = tokenUrlSafeen;
	}

	@Value("${oauth.safeen.cookie}")
	public void setCookieSafeen(String cookieSafeen) {
		SAFEENVoyageIntegrationDAOImpl.cookieSafeen = cookieSafeen;
	}

	@Value("${oauth.safeen.content-type}")
	public void setContenttypeSafeen(String contenttypeSafeen) {
		SAFEENVoyageIntegrationDAOImpl.contenttypeSafeen = contenttypeSafeen;
	}

	@Value("${oauth.safeen.client.id}")
	public void setClientIdSafeen(String clientIdSafeen) {
		SAFEENVoyageIntegrationDAOImpl.clientIdSafeen = clientIdSafeen;
	}

	@Value("${oauth.safeen.client.secret}")
	public void setClientSecretSafeen(String clientSecretSafeen) {
		SAFEENVoyageIntegrationDAOImpl.clientSecretSafeen = clientSecretSafeen;
	}

	@Value("${oauth.safeen.grant.type}")
	public void setGrantTypeSafeen(String grantTypeSafeen) {
		SAFEENVoyageIntegrationDAOImpl.grantTypeSafeen = grantTypeSafeen;
	}

	@Value("${oauth.safeen.scope}")
	public void setScopeSafeen(String scopeSafeen) {
		SAFEENVoyageIntegrationDAOImpl.scopeSafeen = scopeSafeen;
	}

	private String returnEmptyForNull(String inputString) {
		String s = "";
		try {

			if (inputString == null || inputString == "" || inputString.equals("null") || inputString == "null") {
				s = "";
			} else {
				s = inputString;
			}
		} catch (Exception e) {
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

	private double parseSafeDouble(String value) {
	    try {
	        if (value == null || value.trim().isEmpty()) {
	            return 0.0;
	        }
	        return Double.parseDouble(value);
	    } catch (NumberFormatException e) {
	        return 0.0; // or log and return -1 if you need to flag invalids
	    }
	}
	// SAFEEN Services

	@Override
	public String safeenCountryMasterSync(String input) {
		int statusCode = 0;
		String benzToken = null;
		//ClientResponse resp = null;
		String responseEntity = "";
//		try {
//			if (input != null) {
//				System.out.println("############################webservice#################################");
//
//				HttpClient httpClient = HttpClients.custom().build();
//				HttpResponse<String> benzConnection;
//				Unirest.setHttpClient(httpClient);
//
//				// Token Service
//				benzConnection = Unirest.post(tokenUrlSafeen).header("Content-Type", contenttypeSafeen)
//						.header("Cookie", cookieSafeen).field("client_id", clientIdSafeen)
//						.field("client_secret", clientSecretSafeen).field("grant_type", grantTypeSafeen)
//						.field("scope", scopeSafeen).asString();
//
//				statusCode = benzConnection.getStatus();
//
//				if (statusCode == 200) {
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					String token = benzTokenObj.getString("access_token");
//					System.out.println(token);
//
//					System.out.print(input);
//
//					JSONArray inputArray = new JSONArray(input);
//
//					// Send the POST request to the URL
//					Client restClient = Client.create();
//					WebResource webResource = restClient.resource(safeenCountryUrl);
//					resp = webResource.type("application/json").accept("application/json")
//							.header("Authorization", "Bearer " + token)
//							.post(ClientResponse.class, inputArray.toString());
//
//					statusCode = resp.getStatus();
//
//					responseEntity = resp.getEntity(String.class);
//					System.out.print(responseEntity);
//
//					// Here you can process the response, directly using the entity
//					if (statusCode == 200) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						System.out.print(responseBody.toString());
//						//	                    
//						//	                    URL url = new URL("http://localhost:8060/SAFEEN/app/safeenIntegration/safeenSectorResult?result="+responseBody.toString()+"");
//						//
//						//	        			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
//						//	        			connection.setRequestMethod("GET");
//						//
//						//	        			BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
//						//	        			String inputLine;
//						//	        			StringBuilder content = new StringBuilder();
//						//	        			while ((inputLine = in.readLine()) != null) {
//						//	        				content.append(inputLine);
//						//	        			}
//						//	        			in.close();
//					}
//
//				} else {
//					responseEntity = benzConnection.toString();
//				}
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}

		return responseEntity;
	}

	@Override
	public String safeenActivityMasterSync(String input) {
		int statusCode = 0;
		String benzToken = null;
		//ClientResponse resp = null;
		String responseEntity = "";
//		try {
//			if (input != null) {
//				System.out.println("############################webservice#################################");
//
//				HttpClient httpClient = HttpClients.custom().build();
//				HttpResponse<String> benzConnection;
//				Unirest.setHttpClient(httpClient);
//
//				// Token Service
//				benzConnection = Unirest.post(tokenUrlSafeen).header("Content-Type", contenttypeSafeen)
//						.header("Cookie", cookieSafeen).field("client_id", clientIdSafeen)
//						.field("client_secret", clientSecretSafeen).field("grant_type", grantTypeSafeen)
//						.field("scope", scopeSafeen).asString();
//
//				statusCode = benzConnection.getStatus();
//
//				if (statusCode == 200) {
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					String token = benzTokenObj.getString("access_token");
//					System.out.println(token);
//
//					System.out.print(input);
//
//					JSONArray inputArray = new JSONArray(input);
//
//					// Send the POST request to the URL
//					Client restClient = Client.create();
//					WebResource webResource = restClient.resource(safeenActivityUrl);
//					resp = webResource.type("application/json").accept("application/json")
//							.header("Authorization", "Bearer " + token)
//							.post(ClientResponse.class, inputArray.toString());
//
//					statusCode = resp.getStatus();
//
//					responseEntity = resp.getEntity(String.class);
//					System.out.print(responseEntity);
//
//					// Here you can process the response, directly using the entity
//					if (statusCode == 200) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						System.out.print(responseBody.toString());
//					}
//
//				} else {
//					responseEntity = benzConnection.toString();
//				}
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}

		return responseEntity;
	}

	@Override
	public String safeenPortMasterSync(String input) {
		int statusCode = 0;
		String benzToken = null;
		//ClientResponse resp = null;
		String responseEntity = "";
//		try {
//			if (input != null) {
//				System.out.println("############################webservice#################################");
//
//				HttpClient httpClient = HttpClients.custom().build();
//				HttpResponse<String> benzConnection;
//				Unirest.setHttpClient(httpClient);
//
//				// Token Service
//				benzConnection = Unirest.post(tokenUrlSafeen).header("Content-Type", contenttypeSafeen)
//						.header("Cookie", cookieSafeen).field("client_id", clientIdSafeen)
//						.field("client_secret", clientSecretSafeen).field("grant_type", grantTypeSafeen)
//						.field("scope", scopeSafeen).asString();
//
//				statusCode = benzConnection.getStatus();
//
//				if (statusCode == 200) {
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					String token = benzTokenObj.getString("access_token");
//					System.out.println(token);
//
//					System.out.print(input);
//
//					JSONArray inputArray = new JSONArray(input);
//
//					// Send the POST request to the URL
//					Client restClient = Client.create();
//					WebResource webResource = restClient.resource(safeenPortUrl);
//					resp = webResource.type("application/json").accept("application/json")
//							.header("Authorization", "Bearer " + token)
//							.post(ClientResponse.class, inputArray.toString());
//
//					statusCode = resp.getStatus();
//
//					responseEntity = resp.getEntity(String.class);
//					System.out.print(responseEntity);
//
//					// Here you can process the response, directly using the entity
//					if (statusCode == 200) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						System.out.print(responseBody.toString());
//					}
//
//				} else {
//					responseEntity = benzConnection.toString();
//				}
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}

		return responseEntity;
	}

	@Override
	public String safeenDistanceMasterSync(String input) {
		int statusCode = 0;
		String benzToken = null;
		//ClientResponse resp = null;
		String responseEntity = "";
//		try {
//			if (input != null) {
//				System.out.println("############################webservice#################################");
//
//				HttpClient httpClient = HttpClients.custom().build();
//				HttpResponse<String> benzConnection;
//				Unirest.setHttpClient(httpClient);
//
//				// Token Service
//				benzConnection = Unirest.post(tokenUrlSafeen).header("Content-Type", contenttypeSafeen)
//						.header("Cookie", cookieSafeen).field("client_id", clientIdSafeen)
//						.field("client_secret", clientSecretSafeen).field("grant_type", grantTypeSafeen)
//						.field("scope", scopeSafeen).asString();
//
//				statusCode = benzConnection.getStatus();
//
//				if (statusCode == 200) {
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					String token = benzTokenObj.getString("access_token");
//					System.out.println(token);
//
//					System.out.print(input);
//
//					JSONArray inputArray = new JSONArray(input);
//
//					// Send the POST request to the URL
//					Client restClient = Client.create();
//					WebResource webResource = restClient.resource(safeeniDstanceUrl);
//					resp = webResource.type("application/json").accept("application/json")
//							.header("Authorization", "Bearer " + token)
//							.post(ClientResponse.class, inputArray.toString());
//
//					statusCode = resp.getStatus();
//
//					responseEntity = resp.getEntity(String.class);
//					System.out.print(responseEntity);
//
//					// Here you can process the response, directly using the entity
//					if (statusCode == 200) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						System.out.print(responseBody.toString());
//					}
//
//				} else {
//					responseEntity = benzConnection.toString();
//				}
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}

		return responseEntity;
	}

	@Override
	public String safeenSectorMasterSync(String input) {
		int statusCode = 0;
		String benzToken = null;
	//	ClientResponse resp = null;
		String responseEntity = "";
//		try {
//			if (input != null) {
//				System.out.println("############################webservice#################################");
//
//				HttpClient httpClient = HttpClients.custom().build();
//				HttpResponse<String> benzConnection;
//				Unirest.setHttpClient(httpClient);
//
//				// Token Service
//				benzConnection = Unirest.post(tokenUrlSafeen).header("Content-Type", contenttypeSafeen)
//						.header("Cookie", cookieSafeen).field("client_id", clientIdSafeen)
//						.field("client_secret", clientSecretSafeen).field("grant_type", grantTypeSafeen)
//						.field("scope", scopeSafeen).asString();
//
//				statusCode = benzConnection.getStatus();
//
//				if (statusCode == 200) {
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					String token = benzTokenObj.getString("access_token");
//					System.out.println(token);
//
//					System.out.print(input);
//
//					JSONArray inputArray = new JSONArray(input);
//
//					// Send the POST request to the URL
//					Client restClient = Client.create();
//					WebResource webResource = restClient.resource(safeenServiceUrl);
//					resp = webResource.type("application/json").accept("application/json")
//							.header("Authorization", "Bearer " + token)
//							.post(ClientResponse.class, inputArray.toString());
//
//					statusCode = resp.getStatus();
//
//					responseEntity = resp.getEntity(String.class);
//					System.out.print(responseEntity);
//
//					// Here you can process the response, directly using the entity
//					if (statusCode == 200) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						System.out.print(responseBody.toString());
//					}
//
//				} else {
//					responseEntity = benzConnection.toString();
//				}
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}

		return responseEntity;
	}

	@Override
	public String safeenVesselMasterSync(String input) {
		int statusCode = 0;
		String benzToken = null;
	//	ClientResponse resp = null;
		String responseEntity = "";
		String message = "", errorMessage = "", status = "", error = "", error_description = "", error_codes = "";
//		try {
//			if (input != null) {
//				System.out.println("############################webservice#################################");
//
//				HttpClient httpClient = HttpClients.custom().build();
//				HttpResponse<String> benzConnection;
//				Unirest.setHttpClient(httpClient);
//
//				// Token Service
//				benzConnection = Unirest.post(tokenUrlSafeen).header("Content-Type", contenttypeSafeen)
//						.header("Cookie", cookieSafeen).field("client_id", clientIdSafeen)
//						.field("client_secret", clientSecretSafeen).field("grant_type", grantTypeSafeen)
//						.field("scope", scopeSafeen).asString();
//
//				statusCode = benzConnection.getStatus();
//
//				if (statusCode == 200) {
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					String token = benzTokenObj.getString("access_token");
//					System.out.println(token);
//
//					System.out.print(input);
//
//					JSONArray inputArray = new JSONArray(input);
//
//					// Send the POST request to the URL
//					Client restClient = Client.create();
//					WebResource webResource = restClient.resource(safeenVesselUrl);
//					resp = webResource.type("application/json").accept("application/json")
//							.header("Authorization", "Bearer " + token)
//							.post(ClientResponse.class, inputArray.toString());
//
//					statusCode = resp.getStatus();
//
//					responseEntity = resp.getEntity(String.class);
//					System.out.print(responseEntity);
//
//					if (statusCode == 200) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						message = responseBody.getString("message");
//						System.out.print(responseBody.toString());
//						int iTemp = jdbcTemplate.update(SAFEENVoyageIntegrationQueryUtil.inserLog_Safeen_Voyage, "",
//								status, statusCode, input, message, "SAFEEN Voyage Sync - ");
//
//					} else {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						message = responseBody.getString("message");
//						System.out.print(message);
//						int iTemp = jdbcTemplate.update(SAFEENVoyageIntegrationQueryUtil.inserLog_Safeen_Voyage, "",
//								status, statusCode, input, responseBody.toString(), "SAFEEN Voyage Sync - ");
//					}
//
//				} else {
//					responseEntity = benzConnection.toString();
//				}
//			}

//		} catch (Exception e) {
//			e.printStackTrace();
//		}

		return responseEntity;
	}

	@Override
	public String safeenCompanyMasterSync(String input) {
		int statusCode = 0;
		String benzToken = null;
	//	ClientResponse resp = null;
		String responseEntity = "";
//		try {
//			if (input != null) {
//				System.out.println("############################webservice#################################");
//
//				HttpClient httpClient = HttpClients.custom().build();
//				HttpResponse<String> benzConnection;
//				Unirest.setHttpClient(httpClient);
//
//				// Token Service
//				benzConnection = Unirest.post(tokenUrlSafeen).header("Content-Type", contenttypeSafeen)
//						.header("Cookie", cookieSafeen).field("client_id", clientIdSafeen)
//						.field("client_secret", clientSecretSafeen).field("grant_type", grantTypeSafeen)
//						.field("scope", scopeSafeen).asString();
//
//				statusCode = benzConnection.getStatus();
//
//				if (statusCode == 200) {
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					String token = benzTokenObj.getString("access_token");
//					System.out.println(token);
//
//					System.out.print(input);
//
//					JSONArray inputArray = new JSONArray(input);
//
//					// Send the POST request to the URL
//					Client restClient = Client.create();
//					WebResource webResource = restClient.resource(safeenCompanyUrl);
//					resp = webResource.type("application/json").accept("application/json")
//							.header("Authorization", "Bearer " + token)
//							.post(ClientResponse.class, inputArray.toString());
//
//					statusCode = resp.getStatus();
//
//					responseEntity = resp.getEntity(String.class);
//					System.out.print(responseEntity);
//
//					// Here you can process the response, directly using the entity
//					if (statusCode == 200) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						System.out.print(responseBody.toString());
//					}
//
//				} else {
//					responseEntity = benzConnection.toString();
//				}
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}

		return responseEntity;
	}

	@Override
	public String safeenSectorPortMasterSync(String input) {
		int statusCode = 0;
		String benzToken = null;
		//ClientResponse resp = null;
		String responseEntity = "";
//		try {
//			if (input != null) {
//				System.out.println("############################webservice#################################");
//
//				HttpClient httpClient = HttpClients.custom().build();
//				HttpResponse<String> benzConnection;
//				Unirest.setHttpClient(httpClient);
//
//				// Token Service
//				benzConnection = Unirest.post(tokenUrlSafeen).header("Content-Type", contenttypeSafeen)
//						.header("Cookie", cookieSafeen).field("client_id", clientIdSafeen)
//						.field("client_secret", clientSecretSafeen).field("grant_type", grantTypeSafeen)
//						.field("scope", scopeSafeen).asString();
//
//				statusCode = benzConnection.getStatus();
//
//				if (statusCode == 200) {
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					String token = benzTokenObj.getString("access_token");
//					System.out.println(token);
//
//					System.out.print(input);
//
//					JSONArray inputArray = new JSONArray(input);
//
//					// Send the POST request to the URL
//					Client restClient = Client.create();
//					WebResource webResource = restClient.resource(safeenSectorPortUrl);
//					resp = webResource.type("application/json").accept("application/json")
//							.header("Authorization", "Bearer " + token)
//							.post(ClientResponse.class, inputArray.toString());
//
//					statusCode = resp.getStatus();
//
//					responseEntity = resp.getEntity(String.class);
//					System.out.print(responseEntity);
//
//					// Here you can process the response, directly using the entity
//					if (statusCode == 200) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						System.out.print(responseBody.toString());
//					}
//
//				} else {
//					responseEntity = benzConnection.toString();
//				}
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}

		return responseEntity;
	}

	@Override
	public String safeenVendorMasterSync(String input) {
		int statusCode = 0;
		String benzToken = null;
	//	ClientResponse resp = null;
		String responseEntity = "";
//		try {
//			if (input != null) {
//				System.out.println("############################webservice#################################");
//
//				HttpClient httpClient = HttpClients.custom().build();
//				HttpResponse<String> benzConnection;
//				Unirest.setHttpClient(httpClient);
//
//				// Token Service
//				benzConnection = Unirest.post(tokenUrlSafeen).header("Content-Type", contenttypeSafeen)
//						.header("Cookie", cookieSafeen).field("client_id", clientIdSafeen)
//						.field("client_secret", clientSecretSafeen).field("grant_type", grantTypeSafeen)
//						.field("scope", scopeSafeen).asString();
//
//				statusCode = benzConnection.getStatus();
//
//				if (statusCode == 200) {
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					String token = benzTokenObj.getString("access_token");
//					System.out.println(token);
//
//					System.out.print(input);
//
//					JSONArray inputArray = new JSONArray(input);
//
//					// Send the POST request to the URL
//					Client restClient = Client.create();
//					WebResource webResource = restClient.resource(safeenVendorUrl);
//					resp = webResource.type("application/json").accept("application/json")
//							.header("Authorization", "Bearer " + token)
//							.post(ClientResponse.class, inputArray.toString());
//
//					statusCode = resp.getStatus();
//
//					responseEntity = resp.getEntity(String.class);
//					System.out.print(responseEntity);
//
//					// Here you can process the response, directly using the entity
//					if (statusCode == 200) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						System.out.print(responseBody.toString());
//					}
//
//				} else {
//					responseEntity = benzConnection.toString();
//				}
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}

		return responseEntity;
	}

	@Override
	public String safeenVoyageSync(String input) {
		int statusCode = 0;
		String benzToken = null;
	//	ClientResponse resp = null;
		String responseEntity = "";
		String message = "", errorMessage = "", status = "", error = "", error_description = "", error_codes = "";
//		try {
//			if (input != null) {
//				System.out.println("############################webservice#################################");
//
//				HttpClient httpClient = HttpClients.custom().build();
//				HttpResponse<String> benzConnection;
//				Unirest.setHttpClient(httpClient);
//
//				// Token Service
//				benzConnection = Unirest.post(tokenUrlSafeen).header("Content-Type", contenttypeSafeen)
//						.header("Cookie", cookieSafeen).field("client_id", clientIdSafeen)
//						.field("client_secret", clientSecretSafeen).field("grant_type", grantTypeSafeen)
//						.field("scope", scopeSafeen).asString();
//
//				statusCode = benzConnection.getStatus();
//
//				if (statusCode == 200) {
//					benzToken = benzConnection.getBody();
//					JSONObject benzTokenObj = new JSONObject(benzToken);
//					String token = benzTokenObj.getString("access_token");
//					System.out.println(token);
//
//					System.out.print(input);
//
//					JSONArray inputArray = new JSONArray(input);
//
//					// Send the POST request to the URL
//					Client restClient = Client.create();
//					WebResource webResource = restClient.resource(safeenVoyageUrl);
//					resp = webResource.type("application/json").accept("application/json")
//							.header("Authorization", "Bearer " + token)
//							.post(ClientResponse.class, inputArray.toString());
//
//					statusCode = resp.getStatus();
//
//					responseEntity = resp.getEntity(String.class);
//					System.out.print(responseEntity);
//
//					if (statusCode == 200) {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						status = responseBody.getString("status");
//						message = responseBody.getString("message");
//						System.out.print(responseBody.toString());
//						int iTemp = jdbcTemplate.update(SAFEENVoyageIntegrationQueryUtil.inserLog_Safeen_Voyage, "",
//								status, statusCode, input, message, "SAFEEN Voyage Sync - ");
//
//					} else {
//						JSONObject responseBody = new JSONObject(responseEntity);
//						message = responseBody.getString("message");
//						System.out.print(message);
//						int iTemp = jdbcTemplate.update(SAFEENVoyageIntegrationQueryUtil.inserLog_Safeen_Voyage, "",
//								status, statusCode, input, responseBody.toString(), "SAFEEN Voyage Sync - ");
//					}
//
//				} else {
//					responseEntity = benzConnection.toString();
//				}
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}

		return responseEntity;
	}

	@Override
	public SAFEENVoyageIntegrationResultBean safeenVoyageSyncService() {
		SAFEENVoyageIntegrationResultBean bean = new SAFEENVoyageIntegrationResultBean();

		try {
			// URL url = new
			// URL("https://sfms.adports.ae/SAFEEN/app/safeenIntegration/voyageSyncService");

			URL url = new URL("http://localhost:8060//SAFEEN/app/safeenIntegration/voyageSyncService");

			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("GET");

			BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
			StringBuilder content = new StringBuilder();
			String inputLine;
			while ((inputLine = in.readLine()) != null) {
				content.append(inputLine);
			}
			in.close();

			JSONObject jsonObj = new JSONObject(content.toString());
			JSONArray voyageList = jsonObj.getJSONArray("SAFEENVoyageBean");

			JSONArray jsonArray = new JSONArray();

			for (int i = 0; i < voyageList.length(); i++) {
				JSONObject row = voyageList.getJSONObject(i);
				JSONObject json = new JSONObject();

				json.put("vessel_name", returnEmptyForNull(row.optString("vesselname")));
				json.put("port_sequence", returnEmptyForNull(row.optString("portsequence")));
				json.put("registry", returnEmptyForNull(row.optString("registry")));
				json.put("imo_no", returnEmptyForNull(row.optString("imono")));
				json.put("call_sign", returnEmptyForNull(row.optString("callsign")));
				json.put("service", returnEmptyForNull(row.optString("service")));
				json.put("activity_name", returnEmptyForNull(row.optString("activityname")));
				json.put("sch_start_date", convertSqlDateFormate(row.optString("schstartdate")));
				json.put("sch_end_date", convertSqlDateFormate(row.optString("schenddate")));
				json.put("vessel_optr", returnEmptyForNull(row.optString("vesseloptr")));
				json.put("reason", returnEmptyForNull(row.optString("reason")));
				json.put("voyage_id", returnEmptyForNull(row.optString("voyageid")));
				json.put("from_port_id", returnEmptyForNull(row.optString("fromportid")));
				json.put("to_port_id", returnEmptyForNull(row.optString("toportid")));
				json.put("eta", convertSqlDateFormate(row.optString("eta")));
				json.put("ata", convertSqlDateFormate(row.optString("ata")));
				json.put("berth_hour", returnEmptyForNull(row.optString("berthhour")));
				json.put("berth_min", returnEmptyForNull(row.optString("berthmin")));
				json.put("etb", convertSqlDateFormate(row.optString("etb")));
				json.put("atb", convertSqlDateFormate(row.optString("atb")));
				json.put("stay_hrs", returnEmptyForNull(row.optString("stayhrs")));
				json.put("stay_min", returnEmptyForNull(row.optString("staymin")));
				json.put("stay_hrs_con", returnEmptyForNull(row.optString("stayhrscon")));
				json.put("etd", convertSqlDateFormate(row.optString("etd")));
				json.put("atd", convertSqlDateFormate(row.optString("atd")));
				json.put("distance", returnEmptyForNull(row.optString("distance")));
				json.put("speed", returnEmptyForNull(row.optString("speed")));
				json.put("steaming_hour", returnEmptyForNull(row.optString("steaminghour")));
				json.put("steaming_min", returnEmptyForNull(row.optString("steamingmin")));
				json.put("steaming_cont_hour", returnEmptyForNull(row.optString("steamingconthour")));
				json.put("rotation_no", returnEmptyForNull(row.optString("rotationno")));
				json.put("created_date", convertSqlDateFormate(row.optString("createddate")));
				json.put("modified_dt", convertSqlDateFormate(row.optString("modifieddt")));
				json.put("type_of_operation", returnEmptyForNull(row.optString("typeofOperation")));
				json.put("systemflag", returnEmptyForNull(row.optString("systemflag")));

				jsonArray.put(json);
			}

			String input = jsonArray.toString();
			// safeenCountryMasterSync(input);
			safeenVoyageSync(input);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}


	@Override
	public SAFEENVoyageIntegrationResultBean safeenVesselSyncService() {
		SAFEENVoyageIntegrationResultBean bean = new SAFEENVoyageIntegrationResultBean();

		try {
			URL url = new URL("http://localhost:8060/SAFEEN/app/safeenIntegration/vesselSyncService");
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("GET");

			BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
			StringBuilder content = new StringBuilder();
			String inputLine;
			while ((inputLine = in.readLine()) != null) {
				content.append(inputLine);
			}
			in.close();

			// Parse response JSON
			JSONObject responseJson = new JSONObject(content.toString());
			JSONArray voyageList = responseJson.optJSONArray("VesselMasterBean");

			// Final array to send
			JSONArray jsonArray = new JSONArray();

			// Loop through voyage list
			if (voyageList != null) {
				for (int i = 0; i < voyageList.length(); i++) {
					JSONObject vesselMasterBean = voyageList.getJSONObject(i);
					JSONObject vesselJson = new JSONObject();

					vesselJson.put("vessel_code", returnEmptyForNull(vesselMasterBean.optString("vesselCode")));
					vesselJson.put("vessel_name", returnEmptyForNull(vesselMasterBean.optString("vesselName")));
					vesselJson.put("owners", returnEmptyForNull(vesselMasterBean.optString("owners")));
					vesselJson.put("imo_no", returnEmptyForNull(vesselMasterBean.optString("imoNo")));
					vesselJson.put("flagofficial_no", returnEmptyForNull(vesselMasterBean.optString("flagOfficialNo")));
					vesselJson.put("call_sign", returnEmptyForNull(vesselMasterBean.optString("callSign")));
					vesselJson.put("year_place_build", returnEmptyForNull(vesselMasterBean.optString("yearPlaceBuild")));
					vesselJson.put("loa_lbp", returnEmptyForNull(vesselMasterBean.optString("loaLbp")));
					vesselJson.put("beam", parseSafeDouble(vesselMasterBean.optString("beam")));
					vesselJson.put("gt_nt", parseSafeDouble(vesselMasterBean.optString("gtNt")));
					vesselJson.put("net_reg_ton", parseSafeDouble(vesselMasterBean.optString("netRegTon")));
					vesselJson.put("summer_dwt_draft", returnEmptyForNull(vesselMasterBean.optString("summerDwtDraft")));
					vesselJson.put("no_crew", vesselMasterBean.optInt("noCrew"));
					vesselJson.put("f_w_capacity", parseSafeDouble(vesselMasterBean.optString("fwCapacity")));
					vesselJson.put("f_o_capacity", parseSafeDouble(vesselMasterBean.optString("foCapacity")));
					vesselJson.put("fuel_oil_type", returnEmptyForNull(vesselMasterBean.optString("fuelOilType")));
					vesselJson.put("f_o_consum_speed", returnEmptyForNull(vesselMasterBean.optString("foConsumpSpeed")));
					vesselJson.put("g_o_capacity", parseSafeDouble(vesselMasterBean.optString("goCapacity")));
					vesselJson.put("gas_oil_type", returnEmptyForNull(vesselMasterBean.optString("gasOilType")));
					vesselJson.put("g_o_consum", returnEmptyForNull(vesselMasterBean.optString("goConsump")));
					vesselJson.put("vessel_speed", parseSafeDouble(vesselMasterBean.optString("vesselSpeed")));
					vesselJson.put("vessel_capacity", parseSafeDouble(vesselMasterBean.optString("vesselCapacity")));
					vesselJson.put("vessel_iraq_capacity", parseSafeDouble(vesselMasterBean.optString("vesselIraqCapacity")));
					vesselJson.put("created_by", returnEmptyForNull(vesselMasterBean.optString("createdBy")));
					vesselJson.put("created_dt", returnEmptyForNull(vesselMasterBean.optString("createdDt")));
					vesselJson.put("modified_by", returnEmptyForNull(vesselMasterBean.optString("modifiedBy")));
					vesselJson.put("modified_dt", returnEmptyForNull(vesselMasterBean.optString("modifiedDt")));
					vesselJson.put("acct_head_code", returnEmptyForNull(vesselMasterBean.optString("acctHeadCode")));
					vesselJson.put("flag", returnEmptyForNull(vesselMasterBean.optString("flag")));
					vesselJson.put("crane_capacity", parseSafeDouble(vesselMasterBean.optString("craneCapacity")));
					vesselJson.put("no_of_reefer", vesselMasterBean.optInt("noOfReefer"));
					vesselJson.put("geared", returnEmptyForNull(vesselMasterBean.optString("geared")));
					vesselJson.put("high_cube_load", returnEmptyForNull(vesselMasterBean.optString("highCubeLoad")));
					vesselJson.put("swl_capacity", parseSafeDouble(vesselMasterBean.optString("swlCapacity")));
					vesselJson.put("deck", returnEmptyForNull(vesselMasterBean.optString("deck")));
					vesselJson.put("no_of_cranes", vesselMasterBean.optInt("noOfCranes"));
					vesselJson.put("steaming_fuel", returnEmptyForNull(vesselMasterBean.optString("steamingFuel")));
					vesselJson.put("steaming_gas", returnEmptyForNull(vesselMasterBean.optString("steamingGas")));
					vesselJson.put("vessel_active", returnEmptyForNull(vesselMasterBean.optString("vesselActive")));
					vesselJson.put("summar_dwt", returnEmptyForNull(vesselMasterBean.optString("summerDwt")));
					vesselJson.put("summar_draft", returnEmptyForNull(vesselMasterBean.optString("summerDraft")));
					vesselJson.put("class_code", returnEmptyForNull(vesselMasterBean.optString("classCode")));
					vesselJson.put("summer_draft", returnEmptyForNull(vesselMasterBean.optString("summerDraft")));
					vesselJson.put("dwt", returnEmptyForNull(vesselMasterBean.optString("dwt")));
					vesselJson.put("registry", returnEmptyForNull(vesselMasterBean.optString("registry")));
					vesselJson.put("nominal_teus", returnEmptyForNull(vesselMasterBean.optString("nominalTeus")));
					vesselJson.put("satc_no", returnEmptyForNull(vesselMasterBean.optString("satcNo")));
					vesselJson.put("fo_me_cons_12_kts", returnEmptyForNull(vesselMasterBean.optString("foMeCons12Kts")));
					vesselJson.put("fo_me_cons_13_kts", returnEmptyForNull(vesselMasterBean.optString("foMeCons13Kts")));
					vesselJson.put("fo_me_cons_14_kts", returnEmptyForNull(vesselMasterBean.optString("foMeCons14Kts")));
					vesselJson.put("fo_me_cons_15_kts", returnEmptyForNull(vesselMasterBean.optString("foMeCons15Kts")));
					vesselJson.put("fo_me_cons_16_kts", returnEmptyForNull(vesselMasterBean.optString("foMeCons16Kts")));
					vesselJson.put("fo_me_cons_17_kts", returnEmptyForNull(vesselMasterBean.optString("foMeCons17Kts")));
					vesselJson.put("per_aux_cons_sea", returnEmptyForNull(vesselMasterBean.optString("perAuxConsSea")));
					vesselJson.put("port_cons_with_cranes", returnEmptyForNull(vesselMasterBean.optString("portConsWithCranes")));
					vesselJson.put("port_cons_without_cranes", returnEmptyForNull(vesselMasterBean.optString("portConsWithoutCranes")));
					vesselJson.put("per_reefer_cons_sea", returnEmptyForNull(vesselMasterBean.optString("perReeferConsSea")));
					vesselJson.put("per_reefer_cons_port", returnEmptyForNull(vesselMasterBean.optString("perReeferConsPort")));
					vesselJson.put("mobile_number", returnEmptyForNull(vesselMasterBean.optString("mobileNumber")));
					vesselJson.put("status", returnEmptyForNull(vesselMasterBean.optString("status")));
					vesselJson.put("vessel_draft_id", returnEmptyForNull(vesselMasterBean.optString("vesselDraftId")));
					vesselJson.put("from_date", convertSqlDateFormate(vesselMasterBean.optString("fromDate")));
					vesselJson.put("to_date", convertSqlDateFormate(vesselMasterBean.optString("toDate")));
					vesselJson.put("reg_ton", parseSafeDouble(vesselMasterBean.optString("regTon")));
					vesselJson.put("commercial_category", returnEmptyForNull(vesselMasterBean.optString("commercialCategory")));
					vesselJson.put("commercial_vessel_type", returnEmptyForNull(vesselMasterBean.optString("commercialVesselType")));
					vesselJson.put("charter_type", returnEmptyForNull(vesselMasterBean.optString("charterType")));
					vesselJson.put("fuel_oil_cst", returnEmptyForNull(vesselMasterBean.optString("fuelOilCst")));
					vesselJson.put("no_of_reefer_under", vesselMasterBean.optInt("noOfReeferUnder"));
					vesselJson.put("purchase_date", convertSqlDateFormate(vesselMasterBean.optString("purchaseDate")));


					jsonArray.put(vesselJson);
				}

				// Convert array to string and send
				String input = jsonArray.toString();
				System.out.println(input);

				// Call the sync method with the final payload
				safeenVesselMasterSync(input);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}


}
