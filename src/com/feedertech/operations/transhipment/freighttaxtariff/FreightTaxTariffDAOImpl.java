package com.feedertech.operations.transhipment.freighttaxtariff;

import java.sql.Timestamp;
import java.sql.Types;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class FreightTaxTariffDAOImpl implements FreightTaxTariffDAO {

	@Autowired
	DataSource dataSource;
	
	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public boolean addFreightTax(FreightTaxTariffBean objFreightTaxTariffBean) throws CustomException {

		boolean issucces = false;
		int value = 0;
		String rateControlCodeAutoIncrement = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String createdBy = objFreightTaxTariffBean.getUserId();
			
		
			String fromDate = objFreightTaxTariffBean.getFromdate();		
			String currency = objFreightTaxTariffBean.getCurrency();
			double rate = objFreightTaxTariffBean.getRate();


			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(fromDate);
			java.sql.Timestamp fromdate = new Timestamp(date.getTime());

			String toDate = objFreightTaxTariffBean.getTodate();

			DateFormat formatter1;
			formatter1 = new SimpleDateFormat("dd/MM/yyyy");
			Date date1 = formatter1.parse(toDate);
			java.sql.Timestamp todate = new Timestamp(date1.getTime());

			rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(FreightTaxTariffQueryUtil.getFreightTaxTariffCodeAutoIncrement, String.class);
			objFreightTaxTariffBean.setRateControlCode(rateControlCodeAutoIncrement);
	
				

		    int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR,Types.DOUBLE, Types.VARCHAR};
			Object[] params = new Object[] { rateControlCodeAutoIncrement, objFreightTaxTariffBean.getPol(),objFreightTaxTariffBean.getPod(), fromdate, todate, currency,rate,createdBy };

			value = jdbcTemplate.update(FreightTaxTariffQueryUtil.sAddFreightTaxControl, params, types);
			
			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		}

		} catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			ae.printStackTrace();
		}
		return issucces;
	}

	@Override
	public List<FreightTaxTariffBean> getList(int limit, int offset) {
		ArrayList<FreightTaxTariffBean> controlList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(FreightTaxTariffQueryUtil.sGetFreightTaxTariffList);

			for (Map row : rows) {
				FreightTaxTariffBean bean = new FreightTaxTariffBean();
				bean.setFromdate((String) (row.get("fromdate")));
				bean.setTodate((String) (row.get("todate")));
				bean.setPol((String) (row.get("pol")));
				bean.setPod((String) (row.get("pod")));
				bean.setRate(Double.parseDouble(row.get("rate").toString()));
				bean.setCurrency((String) (row.get("currency")));
				bean.setRateControlCode((String) (row.get("rateControlCode")));

				controlList.add(bean);
			}
			
			auditLogDao.auditLogForInsertList(new Object(), "F3763", "", "LIST");

		} catch (Exception ae) {
			//LOGGER.error("Error in adding list", e);
			ae.printStackTrace();
		}

		return controlList;

	}

	@Override
	public FreightTaxTariffBean getRateControlEditList(String rateControlCode) {

		FreightTaxTariffBean objFreightTaxTariffBean = new FreightTaxTariffBean();
		List<FreightTaxTariffBean> lRateControlList = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(FreightTaxTariffQueryUtil.sGetEditList, new Object[] { rateControlCode });

			for (Map row : rows) {
				FreightTaxTariffBean bean = new FreightTaxTariffBean();
				bean.setFromdate((String) (row.get("fromdate")));
				bean.setTodate((String) (row.get("todate")));
				bean.setPol((String) (row.get("pol")));
				bean.setPod((String) (row.get("pod")));
				bean.setRate(Double.parseDouble(row.get("rate").toString()));
				bean.setCurrency((String) (row.get("currency")));
				bean.setRateControlCode((String) (row.get("rateControlCode")));
				lRateControlList.add(bean);
			}

			objFreightTaxTariffBean.setLratecontrol(lRateControlList);
		} catch (Exception ae) {
			ae.printStackTrace();

		}

		return objFreightTaxTariffBean;

	}

	@Override
	public boolean updateRateControl(FreightTaxTariffBean objFreightTaxTariffBean) {

		boolean issucces = false;
		int value = 0;
		String rateControlCodeAutoIncrement = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String modifiedBy = objFreightTaxTariffBean.getUserId();
			
		
			String fromDate = objFreightTaxTariffBean.getFromdate();		
			String currency = objFreightTaxTariffBean.getCurrency();
			double rate = objFreightTaxTariffBean.getRate();


			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(fromDate);
			java.sql.Timestamp fromdate = new Timestamp(date.getTime());

			String toDate = objFreightTaxTariffBean.getTodate();

			DateFormat formatter1;
			formatter1 = new SimpleDateFormat("dd/MM/yyyy");
			Date date1 = formatter1.parse(toDate);
			java.sql.Timestamp todate = new Timestamp(date1.getTime());
				

		    int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR,Types.DOUBLE, Types.VARCHAR,Types.VARCHAR};
			Object[] params = new Object[] { objFreightTaxTariffBean.getPol(),objFreightTaxTariffBean.getPod(), fromdate, todate, currency,rate,modifiedBy,objFreightTaxTariffBean.getRateControlCode() };

			value = jdbcTemplate.update(FreightTaxTariffQueryUtil.supdateFreightTaxControl, params, types);
			
			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		}
					
			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			   // UserLog userLog = userlogDao.userLogForInsert(objOtherPortCostBean, rateControlCodeAutoIncrement, userDetails.getUserId());
			   // auditLogDao.auditLogForInsert(objOtherPortCostBean, userLog, null);	
		}

		} catch (Exception ae) {
			ae.printStackTrace();
		}
		return issucces;
	}

	
	@Override
	public boolean deleteTax(String rCode) {

		boolean issucces = false;
		int value = 0, detailValue = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			FreightTaxTariffBean oldTSPort = getRateControlEditList(rCode);
				value = jdbcTemplate.update(FreightTaxTariffQueryUtil.sDeleteTax, rCode);
				if (value != 0) {
					issucces = true;
					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();		
					UserLog userLog = userlogDao.userLogForDelete(oldTSPort, rCode, userDetails.getUserId());
					auditLogDao.auditLogForDelete(oldTSPort, userLog, null);

				}
			
		}  catch (Exception ae) {
			ae.printStackTrace();
		}
		return issucces;
	}

	@Override
	public boolean CheckAgfDateRange(FreightTaxTariffBean objFreightTaxTariffBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		boolean isDeleted = false;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Integer count=0;
			String query =" select count(*)::text as cnt  from freight_tax_tariff where "
					+ "  pol ='"+objFreightTaxTariffBean.getPol()+"' and pod = '"+objFreightTaxTariffBean.getPod()+"' "
					+ " and  ( to_date('"+objFreightTaxTariffBean.getFromdate()+"','dd/mm/yyyy')  between from_dt and to_dt  or "
					+ " to_date('"+objFreightTaxTariffBean.getTodate()+"','dd/mm/yyyy')  between from_dt and to_dt )";
		 
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(query);
			for (Map row : rows1) {
				System.out.println("value" + Integer.parseInt((String) row.get("cnt")));
				count= Integer.parseInt((String) row.get("cnt"));
					}
			
			if(count == 0){
			isDeleted = true;
			}
		 

		} catch (DataAccessException e) {
			//LOGGER.error("Error in CheckAgfDateRange", e);
		}

		return isDeleted;
	}

//	@Override
//	public boolean delete(String rCode) {
//
//		boolean issucces = false;
//		int value = 0, detailValue = 0;
//		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
//				value = jdbcTemplate.update(OtherPortCostQueryUtil.sDeleteRateControl, rCode);
//				if (value != 0) {
//					issucces = true;
//					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();		
//					UserLog userLog = userlogDao.userLogForDelete( rCode, userDetails.getUserId());
//					auditLogDao.auditLogForDelete(oldTSPort, userLog, null);
//
//				}
//			
//		} catch (DataAccessException e) {
//			//LOGGER.error("Error in Delete", e);
//			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
//		}
//		return issucces;
//	}

}
