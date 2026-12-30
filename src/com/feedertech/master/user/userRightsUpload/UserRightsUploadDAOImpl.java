package com.feedertech.master.user.userRightsUpload;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UserRightsUploadDAOImpl implements UserRightsUploadDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	DataSource dataSource;

	@Override
	public UserRightsUploadResultBean getUserCompanyList() {
		// TODO Auto-generated method stub
		UserRightsUploadResultBean Bean = new UserRightsUploadResultBean();
		List<UserRightsUploadBean> userList = new ArrayList<>();
		List<UserRightsUploadBean> companyList = new ArrayList<>();

		try {

			List<Map<String, Object>> user = jdbcTemplate.queryForList(UserRightsUploadQueryUtil.getUser);

			for (Map row : user) {
				UserRightsUploadBean objBean = new UserRightsUploadBean();
				objBean.setId(row.get("id").toString());
				objBean.setText(row.get("text").toString());
				userList.add(objBean);
			}

			List<Map<String, Object>> company = jdbcTemplate.queryForList(UserRightsUploadQueryUtil.getCompany);

			for (Map values : company) {
				UserRightsUploadBean objBean = new UserRightsUploadBean();
				objBean.setId(values.get("id").toString());
				objBean.setText(values.get("text").toString());
				companyList.add(objBean);
			}

			Bean.setUserList(userList);
			Bean.setCompanyList(companyList);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return Bean;
	}

	@Override
	public UserRightsUploadResultBean insertintoTable(List<Integer> uploadBeanList,int companyUserId) {
		// TODO Auto-generated method stub
		UserRightsUploadResultBean beanNew = new UserRightsUploadResultBean();	
		int formPropertyid = 0;
		try {
				for (int i = 0 ; i < uploadBeanList.size(); i++) {
					formPropertyid = uploadBeanList.get(i);
					
					int countCheck = jdbcTemplate.queryForObject(UserRightsUploadQueryUtil.getCount,new Object[] { formPropertyid,companyUserId }, Integer.class);
					if(countCheck == 0) {
						jdbcTemplate.update(UserRightsUploadQueryUtil.INSERT_USER_RIGHTS,companyUserId,formPropertyid);
					} else {
						jdbcTemplate.update(UserRightsUploadQueryUtil.delete_User,companyUserId,formPropertyid);
						jdbcTemplate.update(UserRightsUploadQueryUtil.INSERT_USER_RIGHTS,companyUserId,formPropertyid);
					}
					
				}
				beanNew.setValue(true);
		} catch (Exception e) {
			e.getStackTrace();
			e.printStackTrace();
		}
		return beanNew;
	}

	@Override
	public UserRightsUploadResultBean getformCode(String formName) {
		// TODO Auto-generated method stub		
		UserRightsUploadResultBean Bean = new UserRightsUploadResultBean();
		List Code = new ArrayList<>();
		List CodeId = new ArrayList<>();
		  try { 
			  List<Map<String, Object>> PropertyCode = jdbcTemplate.queryForList(UserRightsUploadQueryUtil.getPropertyCode,new Object[] { formName }); 
			  
			  for(Map row : PropertyCode) {
				  Code.add(row.get("property_code"));
				  Bean.setPropertyCode(Code); 
			  }
			  
			  List<Map<String, Object>> formPropertyId = jdbcTemplate.queryForList(UserRightsUploadQueryUtil.getFormPropertyID,new Object[] { formName });
			 
			  for(Map values : formPropertyId) {
				  CodeId.add(values.get("form_property_id"));
				  Bean.setFormProperetyId(CodeId);
			  }
			  
		} catch (Exception e) {
			e.printStackTrace();
		}
		  return Bean;		 
	}

	@Override
	public boolean getformCodeCheck(List<String> formNames, String company, String user) {
		// TODO Auto-generated method stub
		boolean check = false;
		List formPropertyId = new ArrayList<>();
		int countCheck = 0;
		try {
			
			for(int i=0;i<formNames.size();i++) {
				String name = formNames.get(i);
				 List<Map<String, Object>> list  = jdbcTemplate.queryForList(UserRightsUploadQueryUtil.getFormPropertyID,new Object[] { name });
				
				 for(Map values : list) {
					 formPropertyId.add(values.get("form_property_id"));					 
				  }
				
			}
			
			for(int j=0;j<formPropertyId.size();j++) {
				String companyId =  jdbcTemplate.queryForObject(UserRightsUploadQueryUtil.getCompanyId,new Object[] { company,user },String.class);
				countCheck = jdbcTemplate.queryForObject(UserRightsUploadQueryUtil.getCount,new Object[] { formPropertyId.get(j),companyId }, Integer.class);
				
				if(countCheck == 0) {
					check = false;
				}else {
					check = true;
					break;
				}
			}
			
			
					
		}catch (Exception e) {
			e.printStackTrace();
		}
		return check;
	}

}
