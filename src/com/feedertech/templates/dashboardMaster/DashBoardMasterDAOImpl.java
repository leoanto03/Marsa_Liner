package com.feedertech.templates.dashboardMaster;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.user.UserDetail;
import com.feedertech.templates.DocumentManagement.DocumentManagementQueryUtil;


@Repository
public class DashBoardMasterDAOImpl implements DashBoardMasterDAO{
	
	private final static Logger LOGGER = Logger.getLogger(DashBoardMasterDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<DashBoardMasterBean> getBranchList() {
		// TODO Auto-generated method stub
		List<DashBoardMasterBean> list = new ArrayList<DashBoardMasterBean>();
		
		try {
			

			list = jdbcTemplate.query(DashBoardMasterQueryUtil.list,new BeanPropertyRowMapper<DashBoardMasterBean>(DashBoardMasterBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in getDashBoardMasterList", e);
		}

		return list;
	}
	
	
	@Override
	public DashBoardMasterResultBean getDashboardMainlist() {
		// TODO Auto-generated method stub
		DashBoardMasterResultBean ResultBean = new DashBoardMasterResultBean();
				
		 List<DashBoardMasterBean> corporateList = new ArrayList<DashBoardMasterBean>();
		 List<DashBoardMasterBean> employeeHandBookList = new ArrayList<DashBoardMasterBean>();
	     List<DashBoardMasterBean> eventsList = new ArrayList<DashBoardMasterBean>();
	     List<DashBoardMasterBean> insuranceList = new ArrayList<DashBoardMasterBean>();
		 List<DashBoardMasterBean> vacanciesList = new ArrayList<DashBoardMasterBean>();
		 List<DashBoardMasterBean> complianceList = new ArrayList<DashBoardMasterBean>();
		 List<DashBoardMasterBean> empBdayList = new ArrayList<DashBoardMasterBean>();
		 List<DashBoardMasterBean> requestList = new ArrayList<DashBoardMasterBean>();
		 List<DashBoardMasterBean> probationList = new ArrayList<DashBoardMasterBean>();
		
		try {
			

			corporateList = jdbcTemplate.query(DashBoardMasterQueryUtil.CorporateList,new BeanPropertyRowMapper<DashBoardMasterBean>(DashBoardMasterBean.class));
			
			employeeHandBookList = jdbcTemplate.query(DashBoardMasterQueryUtil.employeeHandBookList,new BeanPropertyRowMapper<DashBoardMasterBean>(DashBoardMasterBean.class));
			
			eventsList = jdbcTemplate.query(DashBoardMasterQueryUtil.eventsList,new BeanPropertyRowMapper<DashBoardMasterBean>(DashBoardMasterBean.class));
			
			insuranceList = jdbcTemplate.query(DashBoardMasterQueryUtil.insuranceList,new BeanPropertyRowMapper<DashBoardMasterBean>(DashBoardMasterBean.class));
			
			vacanciesList = jdbcTemplate.query(DashBoardMasterQueryUtil.vacanciesList,new BeanPropertyRowMapper<DashBoardMasterBean>(DashBoardMasterBean.class));
			
			complianceList = jdbcTemplate.query(DashBoardMasterQueryUtil.complianceList,new BeanPropertyRowMapper<DashBoardMasterBean>(DashBoardMasterBean.class));
			
			empBdayList = jdbcTemplate.query(DashBoardMasterQueryUtil.empBdayList,new BeanPropertyRowMapper<DashBoardMasterBean>(DashBoardMasterBean.class));
			
			requestList = jdbcTemplate.query(DashBoardMasterQueryUtil.requestList,new BeanPropertyRowMapper<DashBoardMasterBean>(DashBoardMasterBean.class));
			
			probationList = jdbcTemplate.query(DashBoardMasterQueryUtil.probationList,new BeanPropertyRowMapper<DashBoardMasterBean>(DashBoardMasterBean.class));


			ResultBean.setCorporateList(corporateList);
			ResultBean.setEmployeeHandBookList(employeeHandBookList);
			ResultBean.setEventsList(eventsList);
			ResultBean.setInsuranceList(insuranceList);
			ResultBean.setVacanciesList(vacanciesList);
			ResultBean.setComplianceList(complianceList);
			ResultBean.setEmpBdayList(empBdayList);
			ResultBean.setRequestList(requestList);
			ResultBean.setProbationList(probationList);

		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in getDashBoardMasterList", e);
		}

		return ResultBean;
	}
	
	@Override
	public DashBoardMasterBean getDashboardMainEdit(Integer sNo) {
		// TODO Auto-generated method stub
		DashBoardMasterBean dashBoardMasterBean =new DashBoardMasterBean();
		List<DashBoardMasterDtlBean> objList = new ArrayList<DashBoardMasterDtlBean>();
		try {
			
			
			
			dashBoardMasterBean = jdbcTemplate.queryForObject(DashBoardMasterQueryUtil.getDashboardMainEdit,
					new Object[] { sNo },
					new BeanPropertyRowMapper<DashBoardMasterBean>(DashBoardMasterBean.class));
			
            List<Map<String, Object>> rows=null;
			
			
		    rows = jdbcTemplate.queryForList(DashBoardMasterQueryUtil.GET_FILE_PATH,
						new Object[] {sNo});
		    
		    for (Map row : rows) {
		    	DashBoardMasterDtlBean objDetailBean= new DashBoardMasterDtlBean();
				
		    	objDetailBean.setFilePath(row.get("dash_path").toString());
				
				objList.add(objDetailBean);
					
			}
		    dashBoardMasterBean.setUploadDetail(objList);
		}catch (DataAccessException e) {
			e.printStackTrace();
			LOGGER.error("Error in getDashboardMainEdit", e);

		}
		return dashBoardMasterBean;

	}
	
	
	@Override
	public DashBoardMasterBean insert(DashBoardMasterBean branch) throws Exception {
		// TODO Auto-generated method stub
		DashBoardMasterBean dashBoardMasterBean =new DashBoardMasterBean();
		Boolean isSuccess = false;

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			
			  List<DashBoardMasterBean> gcmList = new ArrayList<DashBoardMasterBean>();
			  

			
			 int sNo=jdbcTemplate.queryForObject(DashBoardMasterQueryUtil.INSERT,new Object[] {branch.getType(),branch.getTitle(),branch.getDescription(),branch.getYoutubeLink(),branch.getUploadImg(),
					 branch.getUploadDoc(),userDetails.getUserId(),branch.getNotCat(),branch.getGrpCat(),branch.getIndividualList()} , Integer.class);
			
			 for(String path:branch.getUploadImgList()){  
				 //System.out.println(path); 
				 
				 int i=jdbcTemplate.update(DashBoardMasterQueryUtil.INSERT_FILE_PATH,new Object[] {sNo,branch.getType(),path,'I',userDetails.getUserId()});
				} 
			 if(branch.getNotCat() == 1) {
				 gcmList = jdbcTemplate.query(DashBoardMasterQueryUtil.GCM_LIST,new BeanPropertyRowMapper<DashBoardMasterBean>(DashBoardMasterBean.class));
					for(int j=0;j<gcmList.size();j++) {
						fcmnotification1(gcmList.get(j).getGcmToken(), branch.getTitle());
					} 
			 }
			 
			 if(branch.getNotCat() == 2) {
				 String query="";
				  List<String> result = Arrays.asList(branch.getIndividualList().split("\\s*,\\s*"));
				  if(result.size() >0) {
				 query = "and  user_id in (";
				 for(int i=0;i<result.size();i++) {
					
					 if(i+1 == result.size()) {
						 query = query +"'"+result.get(i)+"'";
					 }else {
						 query = query +"'"+result.get(i)+"',";
					 }
				 }
				 query = query +")";
				  }
				 gcmList = jdbcTemplate.query(DashBoardMasterQueryUtil.GCM_LIST+query,new BeanPropertyRowMapper<DashBoardMasterBean>(DashBoardMasterBean.class));
					for(int j=0;j<gcmList.size();j++) {
						fcmnotification1(gcmList.get(j).getGcmToken(), branch.getTitle());
					} 
			 }
			 
			 if(branch.getNotCat() == 3) {
				 String query="";
				  List<String> result = Arrays.asList(branch.getIndividualList().split("\\s*,\\s*"));
				
				  if(result.size() >0) {
					  if(branch.getGrpCat() ==1) {
						  query = "and  country in (";
					  }
					  if(branch.getGrpCat() ==2) {
						  query = "and  dept in (";
					  }
					  if(branch.getGrpCat() ==3) {
						  query = "and  branch_department_id in (";
					  }
						 
						 for(int i=0;i<result.size();i++) {
							
							 if(i+1 == result.size()) {
								 query = query +"'"+result.get(i)+"'";
							 }else {
								 query = query +"'"+result.get(i)+"',";
							 }
						 }
						 query = query +")";
						  }  
				 gcmList = jdbcTemplate.query(DashBoardMasterQueryUtil.GCM_LIST+query,new BeanPropertyRowMapper<DashBoardMasterBean>(DashBoardMasterBean.class));
					for(int j=0;j<gcmList.size();j++) {
						fcmnotification1(gcmList.get(j).getGcmToken(), branch.getTitle());
					} 
			 }
			
			
			 if(sNo>0) {
	            	isSuccess = true;
	            	dashBoardMasterBean.setIsSuccess(isSuccess);
	            	
	            	UserLog userLog = userlogDao.userLogForInsert(branch.getType(), branch.getTitle(), userDetails.getUserId());
					auditLogDao.auditLogForInsert(branch, userLog, null);		
					
					
	            }
		}catch (Exception e) {
			e.printStackTrace();
			isSuccess = false;
			dashBoardMasterBean.setIsSuccess(isSuccess);
			LOGGER.error("Error in save", e);
			dashBoardMasterBean.setMessage("Error in save :" + e.getMessage());
		}
		return dashBoardMasterBean;
	}
	
	public boolean fcmnotification1(String TokenId, String message) throws Exception {
		// TODO Auto-generated method stub
		boolean isSuccess = false;
		// FcmNotifyResultBean fcmresultBean = new FcmNotifyResultBean();
		// String AUTH_KEY_FCM = "AIzaSyDNQUMvsIZ2TNOE9a9Ycc42yhJ-GwJk8cs";
		String AUTH_KEY_FCM = "AIzaSyBuvnH21disc0gWxLY-kQYZuE99NXmauKY";
		String API_URL_FCM = "https://fcm.googleapis.com/fcm/send";
		// String userDeviceIdKey1 =
		// "f6HfxJMMvQQ:APA91bHLhiNEbC5nHQzXbzYNKZw9kOSIEEHE8d9q8D2M476vYwnxtaVk71S_9L0aZ2_buuhpLmaUfDMAByf68y4E_PIqDQgW2jGZrRRh9kT6T1GdmnDcq3qHhOTsmdbeXA2QQaDoGz53";
		// String Notifyicon = "http://throwbill.com/retailer/img/40x40.png";
		// userDeviceIdKey is the device id you will query from your database

		String authKey = AUTH_KEY_FCM; // You FCM AUTH key
		String FMCurl = API_URL_FCM;

		URL url = new URL(FMCurl);
		HttpURLConnection conn = (HttpURLConnection) url.openConnection();

		conn.setUseCaches(false);
		conn.setDoInput(true);
		conn.setDoOutput(true);

		conn.setRequestMethod("POST");
		conn.setRequestProperty("Authorization", "key=" + authKey);
		conn.setRequestProperty("Content-Type", "application/json");
		// for (String fcmNotifyBean1 : fcmNotifyBean.getTokens()) {
		String fcmtoken = TokenId;// "fwxIAN_3Syc:APA91bGypEH1qqYaA5_tpYRyAqgvsnjtVeKNP7RZD878Fh6mAXsofKN6g5SgAP-cL9DHIqh7EqMT4DHdF0aCLMG7sUB93LIoqIsxeiTcRqEOkdLQkJA78cIyw0Yqp4m12Ff0pzKcoOVj";
		JSONObject json = new JSONObject();
		json.put("to", fcmtoken.trim());
		JSONObject info = new JSONObject();
		info.put("title", ""); // Notification title
		info.put("body", message); // Notification body
		info.put("image", "");
		info.put("image-type", "circle");// Notification
		// body
		json.put("notification", info);

		OutputStreamWriter wr = new OutputStreamWriter(conn.getOutputStream());
		wr.write(json.toString());
		wr.flush();
		conn.getInputStream();
		//System.out.println("json" + json);
		// }

		int responseCode = conn.getResponseCode();
		//System.out.println("\nSending 'POST' request to URL : " + url);

		//System.out.println("Response Code : " + responseCode);

		BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
		String inputLine;
		StringBuffer response = new StringBuffer();

		while ((inputLine = in.readLine()) != null) {
			response.append(inputLine);
		}
		in.close();

		return isSuccess;
	}
	
	
	
	@Override
	public DashBoardMasterBean getBranchEdit(Integer sNo) {
		// TODO Auto-generated method stub
		DashBoardMasterBean dashBoardMasterBean =new DashBoardMasterBean();
		List<DashBoardMasterDtlBean> objList = new ArrayList<DashBoardMasterDtlBean>();
		try {
			
			
			
			dashBoardMasterBean = jdbcTemplate.queryForObject(DashBoardMasterQueryUtil.GET_BRANCH_EDIT,
					new Object[] { sNo },
					new BeanPropertyRowMapper<DashBoardMasterBean>(DashBoardMasterBean.class));
			
			 List<Map<String, Object>> rows=null;
				
				
			    rows = jdbcTemplate.queryForList(DashBoardMasterQueryUtil.GET_FILE_PATH,
							new Object[] {sNo});
			    
			    for (Map row : rows) {
			    	DashBoardMasterDtlBean objDetailBean= new DashBoardMasterDtlBean();
					
			    	objDetailBean.setsNO(Integer.parseInt(row.get("s_no").toString()));
			    	objDetailBean.setFilePath(row.get("dash_path").toString());
					
					objList.add(objDetailBean);
						
				}
			    dashBoardMasterBean.setUploadDetail(objList);

		}catch (DataAccessException e) {
			e.printStackTrace();
			LOGGER.error("Error in edit", e);

		}
		return dashBoardMasterBean;

	}
	@Override
	public DashBoardMasterBean update(DashBoardMasterBean branch) throws Exception {
		// TODO Auto-generated method stub
		DashBoardMasterBean dashBoardMasterBean =new DashBoardMasterBean();
		Boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			
			
			Integer sNo = branch.getsNo();
			
			
			DashBoardMasterBean oldbean = getBranchEdit(sNo); 
		
			 
	    	 int i= jdbcTemplate.update(DashBoardMasterQueryUtil.UPDATE,new Object[] {branch.getType(),branch.getTitle(),branch.getDescription(),branch.getYoutubeLink(),branch.getUploadImg(),
					 branch.getUploadDoc(),userDetails.getUserId(),branch.getsNo()});
	    	 
	    	 int del=jdbcTemplate.update(DashBoardMasterQueryUtil.DELETE_FILE_PATH,new Object[] {sNo});
	    	 
	    	 for(DashBoardMasterDtlBean path:branch.getUploadDetail()){  
				 //System.out.println(path); 
				 
				 int j=jdbcTemplate.update(DashBoardMasterQueryUtil.UPDATE_FILE_PATH,new Object[] {sNo,branch.getType(),path.getFilePath(),'I',userDetails.getUserId()});
				} 
	    	 
	    	 for(String path:branch.getUploadImgList()){  
				 //System.out.println(path); 
				 
				 int k=jdbcTemplate.update(DashBoardMasterQueryUtil.UPDATE_FILE_PATH,new Object[] {sNo,branch.getType(),path,'I',userDetails.getUserId()});
				} 
				
            if(i>0) {
            	isSuccess = true;
            	dashBoardMasterBean.setIsSuccess(isSuccess);
            	
            	UserLog userLog = userlogDao.userLogForUpdate(oldbean, sNo, branch.getTitle(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldbean, sNo, userLog, null);
            }
		}catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			dashBoardMasterBean.setIsSuccess(isSuccess);
			LOGGER.error("Error in update", e);
			dashBoardMasterBean.setMessage("Error in save :" + e.getMessage());
    
		}
		return dashBoardMasterBean;
	}


	@Override
	public boolean delete(Integer sNo) {
		// TODO Auto-generated method stub
		boolean isDeleted = false;
		Boolean isSuccess = false;
		DashBoardMasterBean dashBoardMasterBean =new DashBoardMasterBean();

		 

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			DashBoardMasterBean oldbean = getBranchEdit(sNo); 
			jdbcTemplate.update(DashBoardMasterQueryUtil.delete, sNo);
			jdbcTemplate.update(DashBoardMasterQueryUtil.DELETE_FILE_PATH, sNo);
			
			UserLog userLog = userlogDao.userLogForDelete(oldbean, oldbean.getTitle(), userDetails.getUserId());
			auditLogDao.auditLogForDelete(oldbean, userLog, null);

			
			isDeleted = true;
		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
	    	dashBoardMasterBean.setIsSuccess(isSuccess);	
	    	LOGGER.error("Error in delete", e);
		}
		return isDeleted;
	}

	@Override
	public List<DashBoardMasterBean> getDropdown1() {
		// TODO Auto-generated method stub
		List<DashBoardMasterBean> list = new ArrayList<DashBoardMasterBean>();

		try {
			

			list = jdbcTemplate.query(DashBoardMasterQueryUtil.GET_DROPDOWN, new BeanPropertyRowMapper<DashBoardMasterBean>(DashBoardMasterBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in getDropdown1", e);
		}

		return list;
	}

	@Override
	public List<DashBoardMasterBean> getDropdown2() {
		// TODO Auto-generated method stub
		List<DashBoardMasterBean> list = new ArrayList<DashBoardMasterBean>();

		try {
			

			list = jdbcTemplate.query(DashBoardMasterQueryUtil.GET_DROPDOWN_STATE, new BeanPropertyRowMapper<DashBoardMasterBean>(DashBoardMasterBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in getDropdown2", e);
		}

		return list;
	}

	@Override
	public List<DashBoardMasterBean> getDropdown3() {
		// TODO Auto-generated method stub
		List<DashBoardMasterBean> list = new ArrayList<DashBoardMasterBean>();

		try {
			

			list = jdbcTemplate.query(DashBoardMasterQueryUtil.GET_DROPDOWN_COMPANY, new BeanPropertyRowMapper<DashBoardMasterBean>(DashBoardMasterBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in getDropdown3", e);
		}

		return list;
	}

	
	
	@Override
	public DashBoardMasterResultBean uploadFile(MultipartFile file,List<String> filePath,Integer parentFileId) {
		// TODO Auto-generated method stub
		DashBoardMasterResultBean ResultBean = new DashBoardMasterResultBean();
		
		String file_Name = file.getOriginalFilename();
		int dotIndex = file_Name.lastIndexOf('.');
		
		if (dotIndex != -1) {
			file_Name = file_Name.substring(0, dotIndex);
        }

        System.out.println(file_Name);
		
		Integer FolderCnt = jdbcTemplate.queryForObject(DocumentManagementQueryUtil.GET_FOLDER_CNT,
				new Object[] { file_Name, parentFileId }, Integer.class);
		if (FolderCnt == 0) {
			
			
			String serverPath = "";

			Calendar cal = Calendar.getInstance();
			SimpleDateFormat sdf = new SimpleDateFormat("_dd_MM_yyyy_HH_mm_ss");
			String strDate = sdf.format(cal.getTime());
			if (!file.isEmpty()) {
				
				BufferedOutputStream stream = null;
				try {
					

					byte[] bytes = file.getBytes();
					String workingDir = System.getProperty("user.dir");
					String fileName;
					String myName;

					myName = "upload" + strDate;
					
					// new 
					String dirPath = "/";
					for (String path : filePath) {
					    dirPath += path + "/";
					}

					// end
					
//					String localPath = ConfigurationProps.documentaryFilesPath + dirPath;;
					String localPath = ConfigurationProps.documentaryFilesPath + dirPath;;
					String name = file.getOriginalFilename();
					System.out.println("Bytes :"+file.getSize());
					if(file.getSize() > 30000000) {
						ResultBean.setSuccess(true);
						return ResultBean;					
					}
					int dot = name.lastIndexOf('.');
					String base = (dot == -1) ? name : name.substring(0, dot);
					String extension = (dot == -1) ? "" : name.substring(dot + 1);
					File dir = new File(localPath);
				
					Date date = new Date();

					
					if(extension.equals("eml")) {
						base = base + "_" + date.getHours() + "_" + date.getMinutes() + "_" + date.getSeconds() + ".txt" ;
					}else {
						base = base + "_" + date.getHours() + "_" + date.getMinutes() + "_" + date.getSeconds() + "." + extension;
					}
					
					
					
			
						File serverFile = new File(dir.getAbsolutePath() + File.separator + base);
						stream = new BufferedOutputStream(new FileOutputStream(serverFile));
						stream.write(bytes);
						stream.close();
						
						serverPath=base;
						serverPath="docLibPath" + dirPath +base;
						ResultBean.setImgPath(serverPath);

					ResultBean.setSuccess(true);

				} catch (Exception e) {
					//LOGGER.error("Error in uploadFile", e);
					e.printStackTrace();
				} finally {
					try {
						stream.close();
					} catch (Exception e) {
						e.printStackTrace();
					}
			
				}
			}
				
		}
		else {
			ResultBean.setSuccess(false);
			ResultBean.setMessage("File Name Already Exist");
		}
		
		
		
		return ResultBean;
	}
	
	
	@Override
	public DashBoardMasterResultBean uploadfileItSupport(MultipartFile file) {
		// TODO Auto-generated method stub
		DashBoardMasterResultBean ResultBean = new DashBoardMasterResultBean();
		
		
		String serverPath = "";

		Calendar cal = Calendar.getInstance();
		SimpleDateFormat sdf = new SimpleDateFormat("_dd_MM_yyyy_HH_mm_ss");
		String strDate = sdf.format(cal.getTime());
		if (!file.isEmpty()) {
			try {
				

				byte[] bytes = file.getBytes();
				String workingDir = System.getProperty("user.dir");
				String fileName;
				String myName;

				myName = "upload" + strDate;
				String localPath = ConfigurationProps.exportFilesPath;
				//System.out.println(localPath);
				String name = file.getOriginalFilename();
				int dot = name.lastIndexOf('.');
				String base = (dot == -1) ? name : name.substring(0, dot);
				String extension = (dot == -1) ? "" : name.substring(dot + 1);
				File dir = new File(localPath);
			
				Date date = new Date();

				
				if(extension.equals("eml")) {
					base = base + "_" + date.getHours() + "_" + date.getMinutes() + "_" + date.getSeconds() + ".txt" ;
				}else {
					base = base + "_" + date.getHours() + "_" + date.getMinutes() + "_" + date.getSeconds() + "." + extension;
				}
					
					File serverFile = new File(dir.getAbsolutePath() +  File.separator + base);
					BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(serverFile));
					stream.write(bytes);
					stream.close();
					
					serverPath=base;
				/* serverPath="/filePath/"+base; */
					ResultBean.setImgPath(serverPath);

				ResultBean.setSuccess(true);

			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return ResultBean;
	}
	
	
	
	@Override
	public DashBoardMasterResultBean uploadfileBackDate(MultipartFile file) {
		// TODO Auto-generated method stub
		DashBoardMasterResultBean ResultBean = new DashBoardMasterResultBean();
		
		
		String serverPath = "";

		Calendar cal = Calendar.getInstance();
		SimpleDateFormat sdf = new SimpleDateFormat("_dd_MM_yyyy_HH_mm_ss");
		String strDate = sdf.format(cal.getTime());
		if (!file.isEmpty()) {
			try {
				

				byte[] bytes = file.getBytes();
				String workingDir = System.getProperty("user.dir");
				String fileName;
				String myName;

				myName = "upload" + strDate;
				String localPath = ConfigurationProps.exportFilesPath;
				//System.out.println(localPath);
				String name = file.getOriginalFilename();
				int dot = name.lastIndexOf('.');
				String base = (dot == -1) ? name : name.substring(0, dot);
				String extension = (dot == -1) ? "" : name.substring(dot + 1);
				File dir = new File(localPath);
			
				Date date = new Date();

				
				if(extension.equals("eml")) {
					base = base + "_" + date.getHours() + "_" + date.getMinutes() + "_" + date.getSeconds() + ".txt" ;
				}else {
					base = base + "_" + date.getHours() + "_" + date.getMinutes() + "_" + date.getSeconds() + "." + extension;
				}
					
					File serverFile = new File(dir.getAbsolutePath() +  File.separator + base);
					BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(serverFile));
					stream.write(bytes);
					stream.close();
					
					serverPath=base;
				/* serverPath="/filePath/"+base; */
					ResultBean.setImgPath(serverPath);

				ResultBean.setSuccess(true);

			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return ResultBean;
	}
	
	
	@Override
	public List<DashBoardMasterBean> allUsersList() {
		// TODO Auto-generated method stub
		List<DashBoardMasterBean> userslist = new ArrayList<DashBoardMasterBean>();
		
		try {
			

			userslist = jdbcTemplate.query(DashBoardMasterQueryUtil.ALL_USERS_LIST,new BeanPropertyRowMapper<DashBoardMasterBean>(DashBoardMasterBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in getUsersList", e);
		}

		return userslist;
	}
	
	
	@Override
	public List<DashBoardMasterBean> regionList() {
		// TODO Auto-generated method stub
		List<DashBoardMasterBean> regionList = new ArrayList<DashBoardMasterBean>();
		
		try {
			

			regionList = jdbcTemplate.query(DashBoardMasterQueryUtil.ALL_REGION_LIST,new BeanPropertyRowMapper<DashBoardMasterBean>(DashBoardMasterBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in getRegionList", e);
		}

		return regionList;
	}
	
	
	@Override
	public List<DashBoardMasterBean> departmentList() {
		// TODO Auto-generated method stub
		List<DashBoardMasterBean> departmentList = new ArrayList<DashBoardMasterBean>();
		
		try {
			

			departmentList = jdbcTemplate.query(DashBoardMasterQueryUtil.ALL_DEPARTMENT_LIST,new BeanPropertyRowMapper<DashBoardMasterBean>(DashBoardMasterBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in getDepartmentList", e);
		}

		return departmentList;
	}
	
	
	@Override
	public List<DashBoardMasterBean> branchList() {
		// TODO Auto-generated method stub
		List<DashBoardMasterBean> branchList = new ArrayList<DashBoardMasterBean>();
		
		try {
			

			branchList = jdbcTemplate.query(DashBoardMasterQueryUtil.ALL_BRANCH_LIST,new BeanPropertyRowMapper<DashBoardMasterBean>(DashBoardMasterBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in getBranchList", e);
		}

		return branchList;
	}

}
