package com.feedertech.salesmktg.averagerate;

import java.math.BigDecimal;
import java.sql.Types;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.CompanyDetails.CompanyDetailsMsgUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;

@Repository
public class AverageRateDAOImpl implements AverageRateDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(AverageRateDAOImpl.class);

	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;


	// Fetching Port DropDown
	@Override
	public List getPol() {
		List lAssetMasterBean = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(AverageRateQueryUtil.ports);
			for (Map row : rows) {
				AverageRateBean bean = new AverageRateBean();
				bean.setPol((String) row.get("pol"));
				lAssetMasterBean.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVessel", e);
		}
		return lAssetMasterBean;
	}

	// Fetching Port DropDown
	@Override
	public List getPod() {
		List lAssetMasterBean = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(AverageRateQueryUtil.ports);
			for (Map row : rows) {
				AverageRateBean bean = new AverageRateBean();
				bean.setPod((String) row.get("pol"));
				lAssetMasterBean.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVessel", e);
		}
		return lAssetMasterBean;
	}

	// Add
	@Override
	public boolean addAverageRate(AverageRate objWholeData) throws CustomException {
		// TODO Auto-generated method stub
		boolean isAdded = false;
		
				List<AverageRateBean> averageRateBean = objWholeData.getAverageRateBean();
				AverageRateBean bean= new AverageRateBean();
		try {
			AverageRateBean objAverageRateBean= new AverageRateBean();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			for (int i = 0; i < averageRateBean.size(); i++) {
				String pol = (averageRateBean.get(i)).getPol().trim().toUpperCase();
				String pod = (averageRateBean.get(i)).getPod().trim().toUpperCase();
				String from = (averageRateBean.get(i)).getValidfromDate();
				String till = (averageRateBean.get(i)).getValidtillDate();
	
		
				//System.out.println("averag++++++++++++" +avgratecode );
				double bdm20 = (averageRateBean.get(i)).getM20();
				
				double bdm40 = (averageRateBean.get(i)).getM40();
				 
				double bdd20 = (averageRateBean.get(i)).getD20();
				 
				double bdd40 = (averageRateBean.get(i)).getD40();
				 
				double bdr20 = (averageRateBean.get(i)).getR20();
			 
				double bdr40 = (averageRateBean.get(i)).getR40();
				 
				NamedParameterJdbcTemplate namedjdbcTemplate = new NamedParameterJdbcTemplate(dataSource);
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				Map parameters = new HashMap();
				parameters.put("pol", pol);
				parameters.put("pod", pod);
				parameters.put("validfromDate", from);
				parameters.put("validtillDate", till);
				//parameters.put("Average code", avgratecode);
				parameters.put("m20", bdm20);
				parameters.put("m40", bdm40);
				parameters.put("d20", bdd20);
				parameters.put("d40", bdd40);
				parameters.put("r20", bdr20);
				parameters.put("r40", bdr40);
				parameters.put("userId", userId);
			String	avgratecode = jdbcTemplate.queryForObject(AverageRateQueryUtil.Get_Code_Id, String.class);
				objAverageRateBean.setAvgratecode(avgratecode);
					namedjdbcTemplate.update(AverageRateQueryUtil.sAddAverageRate, parameters);
				isAdded = true;
				UserLog userLog = userlogDao.userLogForInsert(averageRateBean.get(i),avgratecode, userDetails.getUserId());
				auditLogDao.auditLogForInsert(averageRateBean.get(i), userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in add", e);
		}
		return isAdded;
	}

	// Delete
	@Override
	public boolean deleteAverageRate(String averagecode) throws CustomException {
		int val = 1;
		boolean isDeleted = false;
		try {
			AverageRateBean averageRate = editAverageRate(averagecode);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			val = jdbcTemplate.update(AverageRateQueryUtil.sDeleteAverageRate, averagecode);
			isDeleted = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForDelete(averageRate, averagecode, userDetails.getUserId());
			auditLogDao.auditLogForDelete(averageRate, userLog, null);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in deleteCompanyDetail", e);
			throw new CustomException(CompanyDetailsMsgUtil.ERROR_DELETE);
		}
		return isDeleted;
	}

	// Edit
	@Override
	public AverageRateBean editAverageRate(String averagecode) throws CustomException {
		AverageRateBean objAverageRateBean = new AverageRateBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { averagecode };
			Map row = jdbcTemplate.queryForMap(AverageRateQueryUtil.sEditAverageRate, params, types);
			objAverageRateBean.setPol((String) row.get("pol"));
			objAverageRateBean.setPod((String) row.get("pod"));
			SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
			if (row.get("validfromDate") != null) {
				String validfromdate = dateFormat.format(row.get("validfromDate"));
				objAverageRateBean.setValidfromDate((validfromdate));
			} else {
				objAverageRateBean.setValidfromDate(null);
			}
			if (row.get("validtillDate") != null) {
				String validtillDate = dateFormat.format(row.get("validtillDate"));
				objAverageRateBean.setValidtillDate(validtillDate);
			} else {
				objAverageRateBean.setValidtillDate(null);
			}
			
			double dm20 = Double.parseDouble(String.valueOf(row.get("m20")));
			objAverageRateBean.setM20(dm20);
			
			double dm40 = Double.parseDouble(String.valueOf(row.get("m40")));
			objAverageRateBean.setM40(dm40);
			
			double dd20 = Double.parseDouble(String.valueOf(row.get("d20")));
			objAverageRateBean.setD20(dd20);
			
			double dd40 = Double.parseDouble(String.valueOf(row.get("d40")));
			objAverageRateBean.setD40(dd40);
			
			double dr20 =Double.parseDouble(String.valueOf(row.get("r20")));
			objAverageRateBean.setR20(dr20);
			
			double dr40 = Double.parseDouble(String.valueOf(row.get("r40")));
			objAverageRateBean.setR40(dr40);
			objAverageRateBean.setAvgratecode((String) row.get("avgratecode"));
			objAverageRateBean.setEdit(true);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in editCompanyDetails", e);
			throw new CustomException(CompanyDetailsMsgUtil.ERROR_ADD);
		}
		return objAverageRateBean;
	}

	// Update
	@Override
	public boolean updateAverageRate(AverageRate objWholeData) throws CustomException {
		// TODO Auto-generated method stub
		boolean isAdded = false;
		String pol = null;
		String pod = null;
		String avgratecode = null;
		 
		List<AverageRateBean> averageRateBean = objWholeData.getAverageRateBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			
			for (int i = 0; i < averageRateBean.size(); i++) {
				AverageRateBean oldbean=editAverageRate(averageRateBean.get(i).getAvgratecode());
				if (averageRateBean.get(i).getPol() == null) {
				} else {
					pol = (averageRateBean.get(i)).getPol().trim().toUpperCase();
				}
				if (averageRateBean.get(i).getPod() == null) {
				} else {
					pod = (averageRateBean.get(i)).getPod().trim().toUpperCase();
				}
				String from = (averageRateBean.get(i)).getValidfromDate();
				String till = (averageRateBean.get(i)).getValidtillDate();
				double dm20 = (averageRateBean.get(i)).getM20();
				BigDecimal bdm20 = new BigDecimal(dm20);
				double dm40 = (averageRateBean.get(i)).getM40();
				BigDecimal bdm40 = new BigDecimal(dm40);
				double dd20 = (averageRateBean.get(i)).getD20();
				BigDecimal bdd20 = new BigDecimal(dd20);
				double dd40 = (averageRateBean.get(i)).getD40();
				BigDecimal bdd40 = new BigDecimal(dd40);
				double dr20 = (averageRateBean.get(i)).getR20();
				BigDecimal bdr20 = new BigDecimal(dr20);
				double dr40 = (averageRateBean.get(i)).getR40();
				BigDecimal bdr40 = new BigDecimal(dr40);
				if ((averageRateBean.get(i)).getAvgratecode() != null) {
					avgratecode = (averageRateBean.get(i)).getAvgratecode().trim().toUpperCase();
				} else {
					avgratecode = null;
				}
				NamedParameterJdbcTemplate namedjdbcTemplate = new NamedParameterJdbcTemplate(dataSource);
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				Map parameters = new HashMap();
				parameters.put("pol", pol);
				parameters.put("pod", pod);
				parameters.put("validfromDate", from);
				parameters.put("validtillDate", till);
				parameters.put("m20", bdm20);
				parameters.put("m40", bdm40);
				parameters.put("d20", bdd20);
				parameters.put("d40", bdd40);
				parameters.put("r20", bdr20);
				parameters.put("r40", bdr40);
				parameters.put("userId", userId);
				parameters.put("avgratecode", avgratecode);
				
				if (avgratecode == null) {
					namedjdbcTemplate.update(AverageRateQueryUtil.sAddAverageRate, parameters);
				}
				namedjdbcTemplate.update(AverageRateQueryUtil.sUpdateAverageRate, parameters);
				isAdded = true;
				UserLog userLog = userlogDao.userLogForUpdate(oldbean, averageRateBean.get(i), avgratecode, userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldbean, averageRateBean.get(i), userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCompanyDetails", e);
			throw new CustomException(CompanyDetailsMsgUtil.ERROR_ADD);
		}
		return isAdded;
	}

	// Populate Grid
	@Override
	public List<AverageRateBean> getAverageRateList(int limit, int offset) {
		List<AverageRateBean> lAverageRateBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
String query =AverageRateQueryUtil.sViewAverageRate;
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String location="";
			List<Map<String, Object>> rows12= jdbcTemplate.queryForList(QuotationQueryUtil.GET_EMP_LOCATION,new Object[]{userId});
		
			for (Map row : rows12) {
				location=String.valueOf(row.get("company_code"));		
			}
			if(!location.equalsIgnoreCase("C0001")){
				query = query + " where created_by in (select emp_id from employee_master where company_code ='"+location+"')";
			}
			query=query+" order by avgratecode DESC";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);
			for (Map row : rows) {
				AverageRateBean objAverageRateBean = new AverageRateBean();
				objAverageRateBean.setPol((String) row.get("pol"));
				objAverageRateBean.setPod((String) row.get("pod"));
				SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
				if (row.get("validfromDate") != null) {
					String validfromdate = dateFormat.format(row.get("validfromDate"));
					objAverageRateBean.setValidfromDate((validfromdate));
				} else {
					objAverageRateBean.setValidfromDate(null);
				}
				if (row.get("validtillDate") != null) {
					String validtillDate = dateFormat.format(row.get("validtillDate"));
					objAverageRateBean.setValidtillDate(validtillDate);
				} else {
					objAverageRateBean.setValidtillDate(null);
				}
				
				double dm20 = Double.parseDouble(String.valueOf(row.get("m20")));
				objAverageRateBean.setM20(dm20);

				
				double dm40 = Double.parseDouble(String.valueOf(row.get("m40")));
				objAverageRateBean.setM40(dm40);

				
				double dd20 = Double.parseDouble(String.valueOf(row.get("d20")));
				objAverageRateBean.setD20(dd20);

				
				double dd40 = Double.parseDouble(String.valueOf(row.get("d40")));
				objAverageRateBean.setD40(dd40);

				
				double dr20 =Double.parseDouble(String.valueOf(row.get("r20")));
				objAverageRateBean.setR20(dr20);

				
				double dr40 = Double.parseDouble(String.valueOf(row.get("r40")));
				objAverageRateBean.setR40(dr40);

				objAverageRateBean.setAvgratecode((String) row.get("avgratecode"));

				lAverageRateBean.add(objAverageRateBean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getCompanyDetailsList", e);
			// throw new CustomException(CompanyDetailsMsgUtil.ERROR_ADD);
		}
		try {
			auditLogDao.auditLogForInsertList("","F0187","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return lAverageRateBean;
	}
	
	
	@Override
	public List<AverageRateBean> AverageRateNewList(AverageRateBean objWholeData){
		List<AverageRateBean> lAverageRateBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String query =" select * from vw_get_average_rate('"+objWholeData.getValidFrom()+"','"+objWholeData.getValidTo()+"','"+objWholeData.getSector()+"','"+objWholeData.getPol()+"','"+objWholeData.getPod()+"','"+objWholeData.getPolisocode()+"','"+objWholeData.getPodisocode()+"') ";
			System.out.println("AverageRateNewList query :"+query);
			lAverageRateBean = jdbcTemplate.query(query, new Object[] { },	new BeanPropertyRowMapper<>(AverageRateBean.class));

		} catch ( Exception e) {
		e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F0187","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return lAverageRateBean;
	}
}
