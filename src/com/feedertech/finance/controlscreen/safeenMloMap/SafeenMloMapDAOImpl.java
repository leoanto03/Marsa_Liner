package com.feedertech.finance.controlscreen.safeenMloMap;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;

@Repository
public class SafeenMloMapDAOImpl implements SafeenMloMapDAO{

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public SafeenMloMapResultBean getMloList() {
		// TODO Auto-generated method stub
		SafeenMloMapResultBean rBean = new SafeenMloMapResultBean();
		List<SafeenMloMapBean> gfslist = new ArrayList<>();
		List<SafeenMloMapBean> saflist = new ArrayList<>();
		try {

//			URL url = new URL("https://sfms.adports.ae/SAFEEN/app/invoice/getSafeenMlos");
////			URL url = new URL("http://192.168.5.72:8055/SAFEEN/app/invoice/getSafeenMlos");
//
//			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
//			connection.setRequestMethod("GET");
//
//			BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
//			String inputLine;
//			StringBuilder content = new StringBuilder();
//			while ((inputLine = in.readLine()) != null) {
//				content.append(inputLine);
//			}
//			in.close();
//
//			System.out.println("Response Content: " + content.toString());
//
//			JSONArray jsonObj = new JSONArray(content.toString());
//
//			for (int i = 0; i < jsonObj.length(); i++) {
//
//				JSONObject jsonObj3 = jsonObj.getJSONObject(i);
//				SafeenMloMapBean bean = new SafeenMloMapBean();
//
//				bean.setSafcustName(jsonObj3.getString("safcustName"));
//				bean.setSafcust(jsonObj3.getString("safcust"));
//				bean.setSafaccCode(jsonObj3.getString("safaccCode"));
//				bean.setSafcustAddress(jsonObj3.getString("safcustAddress"));
//				bean.setSafcustGst(jsonObj3.getString("safcustGst"));
//				bean.setId(jsonObj3.getString("safcust"));
//				bean.setText(jsonObj3.getString("safcust").concat("-").concat(jsonObj3.getString("safcustName")));
//				saflist.add(bean);
//
//			}
//			
//			
//			List<Map<String,Object>> rows = jdbcTemplate.queryForList(SafeenMloMapQueryUtil.getGfsList);
//			
//			for(Map row:rows) {
//				SafeenMloMapBean bean = new SafeenMloMapBean();
//				
//				bean.setGfscustName(row.get("mlo_name").toString());
//				bean.setGfscust(row.get("mlo_code").toString());
//				bean.setGfsaccCode(row.get("acct_head_code").toString());
//				bean.setGfscustAddress(row.get("address").toString());
//				bean.setGfscustGst(row.get("vat_no").toString());
//				bean.setId(row.get("mlo_code").toString());
//				bean.setText(row.get("mlo_code").toString().concat("-").concat(row.get("mlo_name").toString()));
//				gfslist.add(bean);
//				
//			}
//			
//			rBean.setSafeenList(saflist);
//			rBean.setGfsList(gfslist);
//			rBean.setSuccess(true);
			
		}catch (Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}


	@Override
	public SafeenMloMapResultBean saveMloMap(SafeenMloMapBean objBean) {
		// TODO Auto-generated method stub
		int value = 0;
		SafeenMloMapResultBean rBean = new SafeenMloMapResultBean();
		try {
			int count = jdbcTemplate.queryForInt(SafeenMloMapQueryUtil.getcount, objBean.getGfscust());

//			if (count == 0) {
//
//				int count1 = jdbcTemplate.queryForInt(SafeenMloMapQueryUtil.getsafeenmlocheck, objBean.getGfscust(), objBean.getSafcust());
//				if (count1 == 0) {

					value = jdbcTemplate.update(SafeenMloMapQueryUtil.saveMapMlo, objBean.getGfscust(), objBean.getGfscustName(), objBean.getGfsaccCode(),
							objBean.getGfscustAddress(), objBean.getGfscustGst(), objBean.getSafcust(), objBean.getSafcustName(), objBean.getSafaccCode(),
							objBean.getSafcustAddress(), objBean.getSafcustGst());
//				} else {
//					rBean.setMessage("Mlo already mapped in the system!");
//				}
//			} else {
//				rBean.setMessage("Mlo already mapped in the system!");
//			}
			if (value > 0) {
				rBean.setSuccess(true);
			} else {
				rBean.setSuccess(false);
			}
			
		}catch (Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}


	@Override
	public SafeenMloMapResultBean getList() {
		// TODO Auto-generated method stub
		SafeenMloMapResultBean rBean = new SafeenMloMapResultBean();
		try {
			rBean.setlSafeenMloMappingBean(jdbcTemplate.query(SafeenMloMapQueryUtil.getSavedList,new BeanPropertyRowMapper(SafeenMloMapBean.class)));
			rBean.setSuccess(true);
		}catch(Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3782","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return rBean;
	}
	
}
