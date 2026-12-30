package com.feedertech.operation.alligatorVoyageSync;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Properties;

import javax.security.auth.login.Configuration;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;

import org.apache.http.HttpResponse;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.messaging.jmq.util.BASE64Decoder;
import com.sun.messaging.jmq.util.BASE64Encoder;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLContext;

import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.ssl.SSLSocketFactory;



@RestController
@RequestMapping(value = "app/alligatorVoyageSync")
@Component("AlligatorVoyageSync")
public class AlligatorVoyageSync {
	
	public static final String DEFAULT_ENCODING = "UTF-8";
    static BASE64Encoder enc = new BASE64Encoder();
    static BASE64Decoder dec = new BASE64Decoder();

    private static String scheduleId;
	@Value("${scheduler.stockusage.pl}")
	public void setScheduleId(String val) {
		AlligatorVoyageSync.scheduleId = val;
	}
	
	@RequestMapping(value = "/voyageSync")
	public void voyageSync() throws Exception {
		
		Connection conn = null;
		ResultSet rs = null, rs3 = null, rs5 = null, rs6 = null, rsServ = null, rsmax = null, rsprevoyg = null,rsprevoygCheck = null;
		
		PreparedStatement pst = null, ps4 = null, pst8 = null, pst9 =null, pstSvc = null , pstmax = null,delnextvoy= null,updtNextvoy = null,pstprevoyg = null,updtPrevvoy = null,pstprevoygCheck = null; 
		Statement stq = null;
		Statement stq1 = null;

		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		DateFormat dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
		DateFormat dateFormats = new SimpleDateFormat("dd-MM-yyyy");
		
		try {
			
			System.out.println("MARSALINER to Alligator Voyage Sync Scheduler started .................." + dateTimeFormat.format(new Date()));
			
			Class.forName("org.postgresql.Driver");
			String url =ConfigurationProps.DBConnection;
//			String url = "jdbc:postgresql://80.227.247.14:5441/marsa";
//			String url =  "jdbc:postgresql://192.168.5.33:5432/GFS_15_07_2025";
			Properties props = new Properties();
			props.setProperty("user", ConfigurationProps.DBuserName);
//			props.setProperty("password", "Paragon@01");
			props.setProperty("password", ConfigurationProps.DBpassword);
			conn = DriverManager.getConnection(url, props);

						String query1 = "set datestyle to DMY";
						stq1 = conn.createStatement();
						stq1.executeUpdate(query1);
						stq1.close();
						
//					 	deletedVoyageExcludeFromSync(conn, conn1);
						
						String mainquery = "select to_char(min(eta), 'dd/MM/yyyy hh24:mi') as eta,voywithbound,voy,vessel_id, vessel_name,sector_id,to_char(sch_start_date,  'dd/MM/yyyy hh24:mi') as sch_start_date, to_char(sch_end_date, 'dd/MM/yyyy hh24:mi') as sch_end_date, activity_code, third_party, created_by, to_char(created_date, 'dd/MM/yyyy hh24:mi') as created_date, status,company_wise,vessel_optr, vsl_operation_flag,'' as proforma_port_cost,0 as chater_hire_cost, 0 as total_agency_cost,0 as misc_cost,0 as other_expanses, 0 as proforma_investment, '' as fo_rvbunker_cost, '' as go_rvbunker_cost,'' as reason, 'J' as vsl_operation_flag, '' as proforma_days, '' as charter_liability,'' as awrp,'' as add_comm, '' as ewri, '' as proforma_hours, '' as proforma_mins, '' as mktg_flag,'' as nextsector_id, '' as vlsfo_rvbunker_cost, '' as lsmgo_rvbunker_cost,bound   from vw_get_sync_alligator_voy_list() group by voywithbound,voy,vessel_id, vessel_name,sector_id,sch_start_date,sch_end_date,activity_code, third_party,created_by,created_date,status,company_wise,vessel_optr ,vsl_operation_flag,bound order by min(eta) asc,voy ";
							
					    pst = conn.prepareStatement(mainquery);
						rs = pst.executeQuery();
						
						List<AlligatorVoyageSyncBean> combinedList = new ArrayList<>();

						Integer index = 0;
						while (rs.next()) {
							try {
								
								// Process rs now
								AlligatorVoyageSyncBean rBean = new AlligatorVoyageSyncBean();
							    
								rBean.setEta(safeGetString(rs, "eta"));
								rBean.setVoywithbound(safeGetString(rs, "voywithbound"));
								rBean.setVoy(safeGetString(rs, "voy"));
								rBean.setVessel_id(safeGetString(rs, "vessel_id"));
								rBean.setVessel_name(safeGetString(rs, "vessel_name"));
								rBean.setSector_id(safeGetString(rs, "sector_id"));
								rBean.setSch_start_date(safeGetString(rs, "sch_start_date"));
								rBean.setSch_end_date(safeGetString(rs, "sch_end_date"));
								rBean.setActivity_code(safeGetString(rs, "activity_code"));
								rBean.setThird_party(safeGetString(rs, "third_party"));
								rBean.setCreated_by(safeGetString(rs, "created_by"));
								rBean.setCreated_date(safeGetString(rs, "created_date"));
								rBean.setStatus(safeGetString(rs, "status"));
								rBean.setCompany_wise(safeGetString(rs, "company_wise"));
								rBean.setVessel_optr(safeGetString(rs, "vessel_optr"));
								rBean.setVsl_operation_flag(safeGetString(rs, "vsl_operation_flag"));

								rBean.setProforma_port_cost(safeGetString(rs, "proforma_port_cost"));
								rBean.setChater_hire_cost(safeGetInt(rs, "chater_hire_cost"));
								rBean.setTotal_agency_cost(safeGetInt(rs, "total_agency_cost"));
								rBean.setMisc_cost(safeGetInt(rs, "misc_cost"));
								rBean.setOther_expanses(safeGetInt(rs, "other_expanses"));
								rBean.setProforma_investment(safeGetInt(rs, "proforma_investment"));

								rBean.setFo_rvbunker_cost(safeGetString(rs, "fo_rvbunker_cost"));
								rBean.setGo_rvbunker_cost(safeGetString(rs, "go_rvbunker_cost"));
								rBean.setReason(safeGetString(rs, "reason"));
								rBean.setProforma_days(safeGetString(rs, "proforma_days"));
								rBean.setCharter_liability(safeGetString(rs, "charter_liability"));
								rBean.setAwrp(safeGetString(rs, "awrp"));
								rBean.setAdd_comm(safeGetString(rs, "add_comm"));
								rBean.setEwri(safeGetString(rs, "ewri"));
								rBean.setProforma_hours(safeGetString(rs, "proforma_hours"));
								rBean.setProforma_mins(safeGetString(rs, "proforma_mins"));
								rBean.setMktg_flag(safeGetString(rs, "mktg_flag"));
								rBean.setNextsector_id(safeGetString(rs, "nextsector_id"));
								rBean.setVlsfo_rvbunker_cost(safeGetString(rs, "vlsfo_rvbunker_cost"));
								rBean.setLsmgo_rvbunker_cost(safeGetString(rs, "lsmgo_rvbunker_cost"));
								rBean.setBound(safeGetString(rs, "bound"));
								rBean.setVoyageWithBound("N");
								rBean.setRowIndex(index);
								
							    combinedList.add(rBean);
								
								try {
									String GFS_VOYAGE_PORT = "select distinct voywithbound,voy,vessel_id, vessel_name,sector_id, gfsFromport, port_sequence, from_port_id,rotation_no, to_char(eta, 'dd/MM/yyyy hh24:mi') as eta,  to_char(etd, 'dd/MM/yyyy hh24:mi') as etd, stay_hrs , speed,  steaming_hour, call_id, agency_charges, port_charges,stay_hrs_con, steaming_cont_hour,  to_port_id, stay_min,steaming_min,steaming_cont_min , berth_hour, berth_min,is_next_voyage, out_value,zone_value,leg_dec,bound from vw_get_sync_alligator_voy_list() where voywithbound= ?  order by voy,port_sequence ";
									
									ps4 = conn.prepareStatement(GFS_VOYAGE_PORT);
									ps4.setString(1, rs.getString("voywithbound")); 
									rs3 = ps4.executeQuery();
									
									// Process rs3 first
									while (rs3.next()) {
										AlligatorVoyageSyncBean vd = new AlligatorVoyageSyncBean();
									    vd.setVoywithbound(rs3.getString("voywithbound"));
									    vd.setVoy(rs3.getString("voy"));
									    vd.setVessel_id(rs3.getString("vessel_id"));
									    vd.setVessel_name(rs3.getString("vessel_name"));
									    vd.setSector_id(rs3.getString("sector_id"));
									    vd.setGfsFromport(rs3.getString("gfsFromport"));
									    vd.setPort_sequence(rs3.getInt("port_sequence"));
									    vd.setFrom_port_id(rs3.getString("from_port_id"));
									    vd.setRotation_no(rs3.getString("rotation_no"));
									    vd.setEta(rs3.getString("eta"));
									    vd.setEtd(rs3.getString("etd"));
									    vd.setStay_hrs(rs3.getInt("stay_hrs"));
									    vd.setSpeed(rs3.getDouble("speed"));
									    vd.setSteaming_hour(rs3.getInt("steaming_hour"));
									    vd.setCall_id(rs3.getString("call_id"));
									    vd.setAgency_charges(rs3.getInt("agency_charges"));
									    vd.setPort_charges(rs3.getInt("port_charges"));
									    vd.setStay_hrs_con(rs3.getInt("stay_hrs_con"));
									    vd.setSteaming_cont_hour(rs3.getInt("steaming_cont_hour"));
									    vd.setTo_port_id(rs3.getString("to_port_id"));
									    vd.setStay_min(rs3.getInt("stay_min"));
									    vd.setSteaming_min(rs3.getInt("steaming_min"));
									    vd.setBerth_hour(rs3.getInt("berth_hour"));
									    vd.setBerth_min(rs3.getInt("berth_min"));
									    vd.setIs_next_voyage(rs3.getString("is_next_voyage"));
									    vd.setOut_value(rs3.getInt("out_value"));
									    vd.setZone_value(rs3.getDouble("zone_value"));
									    vd.setLeg_dec(rs3.getString("leg_dec"));
									    vd.setVoyageWithBound("Y");
									    vd.setRowIndex(index);
									    combinedList.add(vd);
									}
								} catch(Exception e) {
									e.printStackTrace();
								}
								
								
								rs3.close();
							} catch(Exception e) {
								rs3.close();
							}
							index++;
						}
						
						
						
						
//						String aligatorUrl = "http://localhost:8001/alligator/api/gfsalligator/voyagelistsave";
						String aligatorUrl = "";
						
						System.out.println("URL" + aligatorUrl);
 						
						ObjectMapper mapper = new ObjectMapper();
						
					   
						String userJson = null;
						userJson = mapper.writeValueAsString(combinedList);
						
						
						rs.close();
						
						System.out.println("Posting...");
						AlligatorVoyageSync cont = new AlligatorVoyageSync();
						String dataHistory = cont.postRequest(aligatorUrl,userJson);
						System.out.println("Response...");
						ObjectMapper objMapper = new ObjectMapper();
						AlligatorVoyageSyncBean resultBean = mapper.readValue(dataHistory, AlligatorVoyageSyncBean.class);

						// for insert the excluded voyage list to ensure that previous voyages are ignored in the next scheduler run...
						for(AlligatorVoyageSyncBean excludeDtl: resultBean.getExcludeList()) {
							pst8 = conn.prepareStatement("insert into alligator_voyage_exclude (voyage,voy_map,sync_insert_date) values (?,?,?)");
							pst8.setString(1, excludeDtl.getVoywithbound().trim());
							pst8.setString(2, excludeDtl.getVoy().trim());
							pst8.setTimestamp(3, getCurrentTimeStamp());
							pst8.execute();
						}
						
						System.out.println("MARSALINER to Alligator Voyage Sync Scheduler completed..." + dateTimeFormat.format(new Date()));
						
						
		}catch (Exception e) {
				e.printStackTrace();
			}finally {
				try {
					if (conn != null && !conn.isClosed()) {
						if (pst != null)
							pst.close();
						if (ps4 != null)
							ps4.close();
						if (pst8 != null)
							pst8.close();
						
						conn.close();
					}

				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			}
		
		
	}
	
	/*public String postRequest(String url, String data) {
		String output = null;
		StringBuffer stringBuffer = new StringBuffer();
		try {
			
			DefaultHttpClient httpClient = new DefaultHttpClient();
			httpClient.getCredentialsProvider().setCredentials(new AuthScope(AuthScope.ANY_HOST, AuthScope.ANY_PORT),
					new UsernamePasswordCredentials("admin", "admin"));

			HttpPost postRequest = new HttpPost(url);

			StringEntity input = new StringEntity(data);
			input.setContentType("application/json");
			postRequest.setEntity(input);
			postRequest.addHeader("Authorization", "Basic Z3NhcmFsYXlhOlBhc3N3b3JkNA==");
			postRequest.addHeader("Content-Type", "application/json");
			HttpResponse response = httpClient.execute(postRequest);
			if (response.getStatusLine().getStatusCode() != 200) {
				throw new RuntimeException("Failed : HTTP error code : " + response.getStatusLine().getStatusCode());
			}
			BufferedReader br = new BufferedReader(new InputStreamReader((response.getEntity().getContent())));
			System.out.println("Output from Server .... \n");
			while ((output = br.readLine()) != null) {
				System.out.println(output);
				stringBuffer.append(output).append("\n");
			}
			httpClient.getConnectionManager().shutdown();

		} catch (MalformedURLException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return stringBuffer.toString();
	}*/
	
	
	// allow
	/*public String postRequest(String url, String data) {
	    String output = null;
	    StringBuffer stringBuffer = new StringBuffer();

	    try {
	        SSLContext sslContext = SSLContext.getInstance("TLS");
	        sslContext.init(null, new javax.net.ssl.TrustManager[]{
	            new javax.net.ssl.X509TrustManager() {
	                public void checkClientTrusted(X509Certificate[] chain, String authType) {}
	                public void checkServerTrusted(X509Certificate[] chain, String authType) {}
	                public X509Certificate[] getAcceptedIssuers() { return new X509Certificate[0]; }
	            }
	        }, new java.security.SecureRandom());

	        SSLSocketFactory sf = new SSLSocketFactory(sslContext, SSLSocketFactory.ALLOW_ALL_HOSTNAME_VERIFIER);

	        DefaultHttpClient httpClient = new DefaultHttpClient();
	        httpClient.getConnectionManager().getSchemeRegistry().register(new Scheme("https", 443, sf));

	        httpClient.getCredentialsProvider().setCredentials(
	                new AuthScope(AuthScope.ANY_HOST, AuthScope.ANY_PORT),
	                new UsernamePasswordCredentials("admin", "admin"));

	        HttpPost postRequest = new HttpPost(url);

	        StringEntity input = new StringEntity(data, "UTF-8");
	        input.setContentType("application/json");
	        postRequest.setEntity(input);
	        postRequest.addHeader("Authorization", "Basic Z3NhcmFsYXlhOlBhc3N3b3JkNA==");
	        postRequest.addHeader("Content-Type", "application/json");

	        HttpResponse response = httpClient.execute(postRequest);

	        if (response.getStatusLine().getStatusCode() != 200) {
	            throw new RuntimeException("Failed : HTTP error code : " + response.getStatusLine().getStatusCode());
	        }

	        BufferedReader br = new BufferedReader(new InputStreamReader((response.getEntity().getContent())));
	        System.out.println("Output from Server .... \n");
	        while ((output = br.readLine()) != null) {
	            System.out.println(output);
	            stringBuffer.append(output).append("\n");
	        }

	        httpClient.getConnectionManager().shutdown();

	    } catch (MalformedURLException e) {
	    	System.out.println("MalformedURLException...");
	        e.printStackTrace();
	    } catch (IOException e) {
	    	System.out.println("IOException...");
	        e.printStackTrace();
	    } catch (Exception e) { // For SSL exceptions
	    	System.out.println("SSL exceptions...");
	        e.printStackTrace();
	    }
	    return stringBuffer.toString();
	}*/
	
	
	public String postRequest(String url, String data) {
	    StringBuilder stringBuffer = new StringBuilder();

	    try {
	        // Create SSL context that trusts everything
	        SSLContext sslContext = SSLContext.getInstance("TLS");
	        sslContext.init(null, new javax.net.ssl.TrustManager[]{
	            new javax.net.ssl.X509TrustManager() {
	                public void checkClientTrusted(X509Certificate[] chain, String authType) {}
	                public void checkServerTrusted(X509Certificate[] chain, String authType) {}
	                public X509Certificate[] getAcceptedIssuers() { return new X509Certificate[0]; }
	            }
	        }, new java.security.SecureRandom());

	        // Build SSLSocketFactory with hostname verification disabled
	        SSLSocketFactory sslSocketFactory = new SSLSocketFactory(
	            sslContext,
	            SSLSocketFactory.ALLOW_ALL_HOSTNAME_VERIFIER
	        );

	        // Create *local* HttpClient (only for this request)
	        DefaultHttpClient httpClient = new DefaultHttpClient();
	        httpClient.getConnectionManager().getSchemeRegistry().register(new Scheme("https", 443, sslSocketFactory));

	        // Set basic authentication credentials
	        httpClient.getCredentialsProvider().setCredentials(
	            new AuthScope(AuthScope.ANY_HOST, AuthScope.ANY_PORT),
	            new UsernamePasswordCredentials("admin", "admin")
	        );

	        // Prepare POST request
	        HttpPost postRequest = new HttpPost(url);
	        StringEntity input = new StringEntity(data, "UTF-8");
	        input.setContentType("application/json");
	        postRequest.setEntity(input);

	        // Optional: add Authorization header (only if you really need it)
	        postRequest.addHeader("Authorization", "Basic Z3NhcmFsYXlhOlBhc3N3b3JkNA==");

	        // Execute
	        HttpResponse response = httpClient.execute(postRequest);

	        if (response.getStatusLine().getStatusCode() != 200) {
	            throw new RuntimeException("Failed : HTTP error code : " + response.getStatusLine().getStatusCode());
	        }

	        try (BufferedReader br = new BufferedReader(new InputStreamReader(response.getEntity().getContent()))) {
	            String line;
	            while ((line = br.readLine()) != null) {
	                stringBuffer.append(line).append("\n");
	            }
	        }

	        // Close *only this client* so other clients are unaffected
	        httpClient.getConnectionManager().shutdown();

	    } catch (Exception e) {
	    	System.out.println(".....Error.....");
	        e.printStackTrace();
	    }

	    return stringBuffer.toString();
	}


	
	public  boolean deletedVoyageExcludeFromSync(Connection gfsCon,
			Connection cordCon) {

		PreparedStatement pst = null, ps2 = null, ps3 = null, ps4 = null, ps5 = null;
		ResultSet rs = null, rs2 = null, rs3 = null, rs4 = null;
		boolean isSuccess = false;
		try {

			System.out.println("Deleted list Calling...........");

			pst = cordCon.prepareStatement("select distinct voyage_id from bk.voyage where created_by ='ASC0001' and ta ='D' and tt::date = now()::date");
			rs = pst.executeQuery();

			while (rs.next()) {
				ps2 = gfsCon.prepareStatement("select count(*) from vsl_voyage_schedule where voyage_id = ?");
				ps2.setString(1, rs.getString(1).trim());
				rs2 = ps2.executeQuery();

				int voyageCnt = 0;
				while (rs2.next()) {

					voyageCnt = rs2.getInt(1);
				}

				System.out.println("Cord Del Voyage :: " + rs.getString(1).trim() + " -- Cnt -- " + voyageCnt);

				if (voyageCnt > 0) {

					ps3 = gfsCon.prepareStatement("insert into alligator_voyage_exclude values (?)");
					ps3.setString(1, rs.getString(1).trim());

					ps3.execute();

				} else {

					String[] voy = rs.getString(1).trim().split("-");

					String vslName = "", vslCode = "";

					ps4 = cordCon.prepareStatement("select vesselname from tb_vessels where vesselcode = ?");
					ps4.setString(1, voy[0]);
					rs3 = ps4.executeQuery();

					while (rs3.next()) {
						vslName = rs3.getString(1);
					}

					ps5 = gfsCon.prepareStatement("select vessel_code from vessel_master  where vessel_name =?");
					ps5.setString(1, vslName);

					rs4 = ps5.executeQuery();

					while (rs4.next()) {
						vslCode = rs4.getString(1);
					}

					if (vslCode == "")
					{
						ps5 = gfsCon.prepareStatement("select vessel_code from vessel_master  where vessel_code =?");
						ps5.setString(1, voy[0]);
						rs4 = ps5.executeQuery();
						
						while (rs4.next()) {
							vslCode = rs4.getString(1);
						}

						
					}
					
					
					System.out.println("MARSALINER Vessel :::" + vslCode + "-" + voy[1]);
					ps3 = gfsCon.prepareStatement("insert into alligator_voyage_exclude values (?)");
					ps3.setString(1, vslCode + "-" + voy[1]);
					ps3.execute();

					System.out.println("Cord Delete Completed...........");

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (pst != null)
					pst.close();

				if (ps2 != null)
					ps2.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return isSuccess;
	}
	
	public static Timestamp getCurrentTimeStamp() {
		java.util.Date today = new java.util.Date();
		return new Timestamp(today.getTime());
	}
	
	public static Timestamp getTimeStamp(Date dt) {
		return new Timestamp(dt.getTime());
	}
	
	public static String safeGetString(ResultSet rs, String column) throws SQLException {
	    String val = rs.getString(column);
	    return val != null ? val : "";
	}
	
	public static int safeGetInt(ResultSet rs, String column) throws SQLException {
	    int val = rs.getInt(column);
	    return rs.wasNull() ? 0 : val;
	}
	
	public static double safeGetDouble(ResultSet rs, String column) throws SQLException {
        double val = rs.getDouble(column);
        return rs.wasNull() ? 0.0 : val;
	}
}
