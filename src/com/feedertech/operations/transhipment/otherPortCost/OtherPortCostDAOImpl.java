package com.feedertech.operations.transhipment.otherPortCost;

import java.sql.Timestamp;
import java.sql.Types;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.master.userwise.UserwiseMsgUtil;
import com.feedertech.operations.transhipment.portCost.TSPortCostDAOImpl;
@Repository
public class OtherPortCostDAOImpl implements OtherPortCostDAO{ 

	//private final static Logger LOGGER = LoggerFactory.getLogger(TSPortCostDAOImpl.class);

	@Autowired
	DataSource dataSource;
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;


	@Override
	public List<OtherPortCostBean> getRateControlList(int limit, int offset) throws Exception {
		ArrayList<OtherPortCostBean> controlList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(OtherPortCostQueryUtil.sGetRateControlList);

			for (Map row : rows) {
				OtherPortCostBean bean = new OtherPortCostBean();
				bean.setFromdate((String) (row.get("fromdate")));
				bean.setTodate((String) (row.get("todate")));
				bean.setPol((String) (row.get("pol")));
				bean.setExchangeRate(Double.parseDouble(row.get("exchangeRate").toString()));
				bean.setCurrency((String) (row.get("currency")));
				bean.setRateType((String) (row.get("rateType")));
				bean.setLoadType((String) (row.get("loadType")));
				bean.setRateControlCode((String) (row.get("rateControlCode")));
				bean.setStack((String) (row.get("stack")));

				ArrayList detailList = new ArrayList();
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(OtherPortCostQueryUtil.GetContainerTypeList);
				for (Map rows2 : rows1) {
					//detailList.add((rows2.get("ceilrate")));
					detailList.add((row.get(rows2.get("containertype")+"_AED")));
				}
				
				/*List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(OtherPortCostQueryUtil.GetContainerTypeList);
				for (Map rows3: rows2) {
					detailList.add((row.get(rows3.get("containertype")+"_AED")));
				}*/


				bean.setLratecontrol(detailList);
				controlList.add(bean);
			}
			auditLogDao.auditLogForInsertList(new Object(), "F3606", "", "LIST");

		} catch (DataAccessException e) {
			//LOGGER.error("Error in adding list", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

		return controlList;

	}

	@Override
	public List getContainerTypeList() throws Exception {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<OtherPortCostBean> containerTypeList = jdbcTemplate.query(OtherPortCostQueryUtil.GetContainerTypeList, new BeanPropertyRowMapper<>(OtherPortCostBean.class));
			System.out.println("List Size" + containerTypeList);
			return containerTypeList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public boolean addRateControl(OtherPortCostBean objOtherPortCostBean) throws Exception {

		boolean issucces = false;
		int value = 0, value1 = 0;
		String rateControlCodeAutoIncrement = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String createdBy = objOtherPortCostBean.getUserId();
			
			float m20 = 0;
			float m40 = 0;
			float m45 = 0;
			float m20aed = 0;
			float m40aed = 0;
			float m45aed = 0;
			
			float d20 = 0;
			float d40 = 0;
			float d45 = 0;
			float d20aed = 0;
			float d40aed = 0;
			float d45aed = 0;
						
			float r20 = 0;
			float r40 = 0;
			float r20aed = 0;
			float r40aed = 0;
			
			float oog20 = 0;
			float oog40 = 0;
			float oog20aed = 0;
			float oog40aed = 0;
			
			float imco20 = 0;
			float imco40 = 0;
			float imco20aed = 0;
			float imco40aed = 0;			
			
			float flexi20 = 0;
			float flexi40 = 0;
			float flexi20aed = 0;
			float flexi40aed = 0;
			
			float di20 = 0;
			float di40 = 0;
			float di20aed = 0;
			float di40aed = 0;
			
			float mi20 = 0;
			float mi40 = 0;
			float mi20aed = 0;
			float mi40aed = 0;
		
			String fromDate = objOtherPortCostBean.getFromdate();
			String rateType = objOtherPortCostBean.getRateType();
			String loadType = objOtherPortCostBean.getLoadType();
			String currency = objOtherPortCostBean.getCurrency();
			double exrate = objOtherPortCostBean.getExchangeRate();
			String stack = objOtherPortCostBean.getStack();

			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(fromDate);
			java.sql.Timestamp fromdate = new Timestamp(date.getTime());

			String toDate = objOtherPortCostBean.getTodate();

			DateFormat formatter1;
			formatter1 = new SimpleDateFormat("dd/MM/yyyy");
			Date date1 = formatter1.parse(toDate);
			java.sql.Timestamp todate = new Timestamp(date1.getTime());

			rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(OtherPortCostQueryUtil.getRateControlCodeAutoIncrement, String.class);
			objOtherPortCostBean.setRateControlCode(rateControlCodeAutoIncrement);
			
			//if (value != 0) {
				if (objOtherPortCostBean.getLratecontrol().size() > 0) {
					List<OtherPortCostBean> lOtherPortCostBean = objOtherPortCostBean.getLratecontrol();

					for (int index = 0; index < lOtherPortCostBean.size(); index++) {

						
					if (lOtherPortCostBean.get(index).getContainertypeId().equals("1")) {
						m20 = lOtherPortCostBean.get(index).getRate();
						m20aed = lOtherPortCostBean.get(index).getRateaed();
					} else if (lOtherPortCostBean.get(index).getContainertypeId().equals("2")) {
						m40 = lOtherPortCostBean.get(index).getRate();
						m40aed = lOtherPortCostBean.get(index).getRateaed();
					} else if (lOtherPortCostBean.get(index).getContainertypeId().equals("3")) {
						m45 = lOtherPortCostBean.get(index).getRate();
						m45aed = lOtherPortCostBean.get(index).getRateaed();
					} 
					
					
					
					else if (lOtherPortCostBean.get(index).getContainertypeId().equals("4")) {
						d20 = lOtherPortCostBean.get(index).getRate();
						d20aed = lOtherPortCostBean.get(index).getRateaed();
					} else if (lOtherPortCostBean.get(index).getContainertypeId().equals("5")) {
						d40 = lOtherPortCostBean.get(index).getRate();
						d40aed = lOtherPortCostBean.get(index).getRateaed();
					} else if (lOtherPortCostBean.get(index).getContainertypeId().equals("6")) {
						d45 = lOtherPortCostBean.get(index).getRate();
						d45aed = lOtherPortCostBean.get(index).getRateaed();
					} 
					
					else if (lOtherPortCostBean.get(index).getContainertypeId().equals("7")) {
						r20 = lOtherPortCostBean.get(index).getRate();
						r20aed = lOtherPortCostBean.get(index).getRateaed();
					} else if (lOtherPortCostBean.get(index).getContainertypeId().equals("8")) {
						r40 = lOtherPortCostBean.get(index).getRate();
						r40aed = lOtherPortCostBean.get(index).getRateaed();
					}
					
					else if (lOtherPortCostBean.get(index).getContainertypeId().equals("9")) {
						oog20 = lOtherPortCostBean.get(index).getRate();
						oog20aed = lOtherPortCostBean.get(index).getRateaed();
					} else if (lOtherPortCostBean.get(index).getContainertypeId().equals("10")) {
						oog40 = lOtherPortCostBean.get(index).getRate();
						oog40aed = lOtherPortCostBean.get(index).getRateaed();
					}
					
					
					else if (lOtherPortCostBean.get(index).getContainertypeId().equals("11")) {
						imco20 = lOtherPortCostBean.get(index).getRate();
						imco20aed = lOtherPortCostBean.get(index).getRateaed();
					} else if (lOtherPortCostBean.get(index).getContainertypeId().equals("12")) {
						imco40 = lOtherPortCostBean.get(index).getRate();
						imco40aed = lOtherPortCostBean.get(index).getRateaed();
					}
					
					else if (lOtherPortCostBean.get(index).getContainertypeId().equals("13")) {
						flexi20 = lOtherPortCostBean.get(index).getRate();
						flexi20aed = lOtherPortCostBean.get(index).getRateaed();
					} else if (lOtherPortCostBean.get(index).getContainertypeId().equals("14")) {
						flexi40 = lOtherPortCostBean.get(index).getRate();
						flexi40aed = lOtherPortCostBean.get(index).getRateaed();
					}
					else if (lOtherPortCostBean.get(index).getContainertypeId().equals("15")) {
						di20 = lOtherPortCostBean.get(index).getRate();
						di20aed = lOtherPortCostBean.get(index).getRateaed();
					} else if (lOtherPortCostBean.get(index).getContainertypeId().equals("16")) {
						di40 = lOtherPortCostBean.get(index).getRate();
						di40aed = lOtherPortCostBean.get(index).getRateaed();
					}
					
					else if (lOtherPortCostBean.get(index).getContainertypeId().equals("17")) {
						mi20 = lOtherPortCostBean.get(index).getRate();
						mi20aed = lOtherPortCostBean.get(index).getRateaed();
					} else if (lOtherPortCostBean.get(index).getContainertypeId().equals("18")) {
						mi40 = lOtherPortCostBean.get(index).getRate();
						mi40aed = lOtherPortCostBean.get(index).getRateaed();
					}
					
					
						
					}
					
					objOtherPortCostBean.setD20(Double.parseDouble(String.valueOf(d20)));
					objOtherPortCostBean.setD40(Double.parseDouble(String.valueOf(d40)));
					objOtherPortCostBean.setM20(Double.parseDouble(String.valueOf(m20)));
					objOtherPortCostBean.setM40(Double.parseDouble(String.valueOf(m40)));
					objOtherPortCostBean.setR20(Double.parseDouble(String.valueOf(r20)));
					objOtherPortCostBean.setR40(Double.parseDouble(String.valueOf(r40)));
					//objOtherPortCostBean.setImco20(Double.parseDouble(String.valueOf(imco20)));
					//objOtherPortCostBean.setImco40(Double.parseDouble(String.valueOf(imco40)));
					
				}
			//}
				
				
			if(rateType.equalsIgnoreCase("Both")){
				
			    int[] type1 = new int[] { Types.VARCHAR, Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR, 
			    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
			    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE, 
			    		Types.VARCHAR,Types.DOUBLE,Types.VARCHAR,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE };
				Object[] param1 = new Object[] { rateControlCodeAutoIncrement, objOtherPortCostBean.getPol(), fromdate, todate, currency, "Load",
						m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,
						m20aed,m40aed,m45aed,d20aed,d40aed,d45aed, r20aed,r40aed,oog20aed,oog40aed, imco20aed,imco40aed,flexi20aed,flexi40aed, createdBy,exrate,stack,di20,di40,di20aed,di40aed,mi20,mi40,mi20aed,mi40aed };

				value = jdbcTemplate.update(OtherPortCostQueryUtil.sAddRateControl, param1, type1);
				
				
				rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(OtherPortCostQueryUtil.getRateControlCodeAutoIncrement, String.class);
				
				
			    int[] type2 = new int[] { Types.VARCHAR, Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR, 
			    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
			    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE, 
			    		Types.VARCHAR,Types.DOUBLE,Types.VARCHAR,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE };
				Object[] param2 = new Object[] { rateControlCodeAutoIncrement, objOtherPortCostBean.getPol(), fromdate, todate, currency, "Discharge",
						m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,
						m20aed,m40aed,m45aed,d20aed,d40aed,d45aed, r20aed,r40aed,oog20aed,oog40aed, imco20aed,imco40aed,flexi20aed,flexi40aed, createdBy,exrate,stack,di20,di40,di20aed,di40aed,mi20,mi40,mi20aed,mi40aed };

				value = jdbcTemplate.update(OtherPortCostQueryUtil.sAddRateControl, param2, type2);
				
				
			}else{

		    int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,
		    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
		    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE, 
		    		Types.VARCHAR,Types.DOUBLE,Types.VARCHAR,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE };
			Object[] params = new Object[] { rateControlCodeAutoIncrement, objOtherPortCostBean.getPol(), fromdate, todate, currency, rateType,loadType,
					m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,
					m20aed,m40aed,m45aed,d20aed,d40aed,d45aed, r20aed,r40aed,oog20aed,oog40aed, imco20aed,imco40aed,flexi20aed,flexi40aed, 
					createdBy,exrate,stack,di20,di40,di20aed,di40aed,mi20,mi40,mi20aed,mi40aed };

			value = jdbcTemplate.update(OtherPortCostQueryUtil.sAddRateControl, params, types);
			
			}
			
			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			   // UserLog userLog = userlogDao.userLogForInsert(objOtherPortCostBean, rateControlCodeAutoIncrement, userDetails.getUserId());
			   // auditLogDao.auditLogForInsert(objOtherPortCostBean, userLog, null);	
		}

		} catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			ae.printStackTrace();
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}
	
	//
	@Override
	public OtherPortCostBean getRateControlEditList(String rateControlCode) throws Exception {

		OtherPortCostBean objOtherPortCostBean = new OtherPortCostBean();
		List<OtherPortCostBean> lRateControlList = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(OtherPortCostQueryUtil.sGetRateControlEditList, new Object[] { rateControlCode });

			for (Map row : rows) {
				OtherPortCostBean bean = new OtherPortCostBean();
				bean.setFromdate((String) (row.get("fromdate")));
				bean.setTodate((String) (row.get("todate")));
				bean.setPol((String) (row.get("pol")));
				bean.setRateType((String) (row.get("rateType")));
				bean.setLoadType((String) (row.get("loadType")));
				bean.setRateControlCode((String) (row.get("rateControlCode")));
				bean.setCurrency((String) (row.get("currency")));
				//bean.setExchangeRate((double) (row.get("exchangeRate")));
				bean.setExchangeRate(Double.parseDouble(row.get("exchangeRate").toString()));
				bean.setStack((String) (row.get("stack")));

				ArrayList detailList = new ArrayList();
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(OtherPortCostQueryUtil.GetContainerTypeList);
				
				for (Map rows2 : rows1) {
					OtherPortCostBean objBean = new OtherPortCostBean();
					
					String rt = row.get(rows2.get("CONTAINERTYPE")).toString(); 
					String id = rows2.get("CONTAINERTYPEID").toString(); 
					String name = rows2.get("CONTAINERTYPE").toString(); 
					
					String rtAed = row.get(rows2.get("CONTAINERTYPE")+"_AED").toString(); 
					String idAed = rows2.get("CONTAINERTYPEID").toString(); 
					String nameAed = rows2.get("CONTAINERTYPE").toString(); 
					
					objBean.setRate(Float.parseFloat(rt));
					objBean.setContainertypeId(id);
					objBean.setContainertype(name);
					
					objBean.setRateaed(Float.parseFloat(rtAed));
					objBean.setContainertypeId(idAed);
					objBean.setContainertype(nameAed);
					
					detailList.add(objBean);
				}
				
								

				bean.setLratecontrol(detailList);
				lRateControlList.add(bean);
			}

			objOtherPortCostBean.setLratecontrol(lRateControlList);
		} catch (Exception ae) {
			ae.printStackTrace();

		}

		return objOtherPortCostBean;

	}



	@Override
	public boolean deleteRateControl(String rCode) throws Exception {

		boolean issucces = false;
		int value = 0, detailValue = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			OtherPortCostBean oldTSPort = getRateControlEditList(rCode);
				value = jdbcTemplate.update(OtherPortCostQueryUtil.sDeleteRateControl, rCode);
				if (value != 0) {
					issucces = true;
					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();		
					UserLog userLog = userlogDao.userLogForDelete(oldTSPort, rCode, userDetails.getUserId());
					auditLogDao.auditLogForDelete(oldTSPort, userLog, null);

				}
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}
	
	@Override
	public boolean updateRateControl(OtherPortCostBean objOtherPortCostBean) throws Exception {

		boolean issucces = false;
		int value = 0, value1 = 0;
		String rateControlCodeAutoIncrement = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String modifiedBy = objOtherPortCostBean.getUserId();
			
			float m20 = 0;
			float m40 = 0;
			float m45 = 0;
			float m20aed = 0;
			float m40aed = 0;
			float m45aed = 0;
			
			float d20 = 0;
			float d40 = 0;
			float d45 = 0;
			float d20aed = 0;
			float d40aed = 0;
			float d45aed = 0;
						
			float r20 = 0;
			float r40 = 0;
			float r20aed = 0;
			float r40aed = 0;
			
			float oog20 = 0;
			float oog40 = 0;
			float oog20aed = 0;
			float oog40aed = 0;
			
			float imco20 = 0;
			float imco40 = 0;
			float imco20aed = 0;
			float imco40aed = 0;			
			
			float flexi20 = 0;
			float flexi40 = 0;
			float flexi20aed = 0;
			float flexi40aed = 0;
			
			float di20 = 0;
			float di40 = 0;
			float di20aed = 0;
			float di40aed = 0;
			
			float mi20 = 0;
			float mi40 = 0;
			float mi20aed = 0;
			float mi40aed = 0;
		
			String fromDate = objOtherPortCostBean.getFromdate();
			String rateType = objOtherPortCostBean.getRateType();
			String loadType = objOtherPortCostBean.getLoadType();
			String currency = objOtherPortCostBean.getCurrency();
			double exrate = objOtherPortCostBean.getExchangeRate();

			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(fromDate);
			java.sql.Timestamp fromdate = new Timestamp(date.getTime());

			String toDate = objOtherPortCostBean.getTodate();

			DateFormat formatter1;
			formatter1 = new SimpleDateFormat("dd/MM/yyyy");
			Date date1 = formatter1.parse(toDate);
			java.sql.Timestamp todate = new Timestamp(date1.getTime());

			/*rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(OtherPortCostQueryUtil.getRateControlCodeAutoIncrement, String.class);
			objOtherPortCostBean.setRateControlCode(rateControlCodeAutoIncrement);*/
			
			
				if (objOtherPortCostBean.getLratecontrol().size() > 0) {
					List<OtherPortCostBean> lOtherPortCostBean = objOtherPortCostBean.getLratecontrol();

					for (int index = 0; index < lOtherPortCostBean.size(); index++) {

						
					if (lOtherPortCostBean.get(index).getContainertypeId().equals("1")) {
						m20 = lOtherPortCostBean.get(index).getRate();
						m20aed = lOtherPortCostBean.get(index).getRateaed();
					} else if (lOtherPortCostBean.get(index).getContainertypeId().equals("2")) {
						m40 = lOtherPortCostBean.get(index).getRate();
						m40aed = lOtherPortCostBean.get(index).getRateaed();
					} else if (lOtherPortCostBean.get(index).getContainertypeId().equals("3")) {
						m45 = lOtherPortCostBean.get(index).getRate();
						m45aed = lOtherPortCostBean.get(index).getRateaed();
					} 
					
					
					
					else if (lOtherPortCostBean.get(index).getContainertypeId().equals("4")) {
						d20 = lOtherPortCostBean.get(index).getRate();
						d20aed = lOtherPortCostBean.get(index).getRateaed();
					} else if (lOtherPortCostBean.get(index).getContainertypeId().equals("5")) {
						d40 = lOtherPortCostBean.get(index).getRate();
						d40aed = lOtherPortCostBean.get(index).getRateaed();
					} else if (lOtherPortCostBean.get(index).getContainertypeId().equals("6")) {
						d45 = lOtherPortCostBean.get(index).getRate();
						d45aed = lOtherPortCostBean.get(index).getRateaed();
					} 
					
					else if (lOtherPortCostBean.get(index).getContainertypeId().equals("7")) {
						r20 = lOtherPortCostBean.get(index).getRate();
						r20aed = lOtherPortCostBean.get(index).getRateaed();
					} else if (lOtherPortCostBean.get(index).getContainertypeId().equals("8")) {
						r40 = lOtherPortCostBean.get(index).getRate();
						r40aed = lOtherPortCostBean.get(index).getRateaed();
					}
					
					else if (lOtherPortCostBean.get(index).getContainertypeId().equals("9")) {
						oog20 = lOtherPortCostBean.get(index).getRate();
						oog20aed = lOtherPortCostBean.get(index).getRateaed();
					} else if (lOtherPortCostBean.get(index).getContainertypeId().equals("10")) {
						oog40 = lOtherPortCostBean.get(index).getRate();
						oog40aed = lOtherPortCostBean.get(index).getRateaed();
					}
					
					
					else if (lOtherPortCostBean.get(index).getContainertypeId().equals("11")) {
						imco20 = lOtherPortCostBean.get(index).getRate();
						imco20aed = lOtherPortCostBean.get(index).getRateaed();
					} else if (lOtherPortCostBean.get(index).getContainertypeId().equals("12")) {
						imco40 = lOtherPortCostBean.get(index).getRate();
						imco40aed = lOtherPortCostBean.get(index).getRateaed();
					}
					
					else if (lOtherPortCostBean.get(index).getContainertypeId().equals("13")) {
						flexi20 = lOtherPortCostBean.get(index).getRate();
						flexi20aed = lOtherPortCostBean.get(index).getRateaed();
					} else if (lOtherPortCostBean.get(index).getContainertypeId().equals("14")) {
						flexi40 = lOtherPortCostBean.get(index).getRate();
						flexi40aed = lOtherPortCostBean.get(index).getRateaed();
					}
					else if (lOtherPortCostBean.get(index).getContainertypeId().equals("15")) {
						di20 = lOtherPortCostBean.get(index).getRate();
						di20aed = lOtherPortCostBean.get(index).getRateaed();
					} else if (lOtherPortCostBean.get(index).getContainertypeId().equals("16")) {
						di40 = lOtherPortCostBean.get(index).getRate();
						di40aed = lOtherPortCostBean.get(index).getRateaed();
					}
					
					else if (lOtherPortCostBean.get(index).getContainertypeId().equals("17")) {
						mi20 = lOtherPortCostBean.get(index).getRate();
						mi20aed = lOtherPortCostBean.get(index).getRateaed();
					} else if (lOtherPortCostBean.get(index).getContainertypeId().equals("18")) {
						mi40 = lOtherPortCostBean.get(index).getRate();
						mi40aed = lOtherPortCostBean.get(index).getRateaed();
					}
					
						
					}
					
					objOtherPortCostBean.setD20(Double.parseDouble(String.valueOf(d20)));
					objOtherPortCostBean.setD40(Double.parseDouble(String.valueOf(d40)));
					objOtherPortCostBean.setM20(Double.parseDouble(String.valueOf(m20)));
					objOtherPortCostBean.setM40(Double.parseDouble(String.valueOf(m40)));
					objOtherPortCostBean.setR20(Double.parseDouble(String.valueOf(r20)));
					objOtherPortCostBean.setR40(Double.parseDouble(String.valueOf(r40)));
					//objOtherPortCostBean.setImco20(Double.parseDouble(String.valueOf(imco20)));
					//objOtherPortCostBean.setImco40(Double.parseDouble(String.valueOf(imco40)));
					
				}
			
				
				
			

		    int[] types = new int[] { Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,
		    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
		    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE, 
		    		Types.VARCHAR,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.VARCHAR };
			Object[] params = new Object[] { objOtherPortCostBean.getPol(), fromdate, todate, currency, rateType,loadType,
					m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,
					m20aed,m40aed,m45aed,d20aed,d40aed,d45aed, r20aed,r40aed,oog20aed,oog40aed, imco20aed,imco40aed,flexi20aed,flexi40aed, 
					modifiedBy,exrate,di20,di40,di20aed,di40aed,mi20,mi40,mi20aed,mi40aed,objOtherPortCostBean.getRateControlCode() };

			value = jdbcTemplate.update(OtherPortCostQueryUtil.sUpdateRateControl, params, types);
			
						
			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			   // UserLog userLog = userlogDao.userLogForInsert(objOtherPortCostBean, rateControlCodeAutoIncrement, userDetails.getUserId());
			   // auditLogDao.auditLogForInsert(objOtherPortCostBean, userLog, null);	
		}

		} catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}
		

	//old
	public boolean updateRateControlOld(OtherPortCostBean objOtherPortCostBean) throws Exception {

		boolean issucces = false;
		int value = 0, detailValue = 0;
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String modifiedBy = objOtherPortCostBean.getUserId();
			
			float d20 = 0;
			float d40 = 0;
			float m20 = 0;
			float m40 = 0;
			float r20 = 0;
			float r40 = 0;
			
			float imco20 = 0;
			float imco40 = 0;
			
			String fromDate = objOtherPortCostBean.getFromdate();

			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(fromDate);
			java.sql.Timestamp fromdate = new Timestamp(date.getTime());

			String toDate = objOtherPortCostBean.getTodate();
			OtherPortCostBean oldTSPort = getRateControlEditList(objOtherPortCostBean.getRateControlCode());
			DateFormat formatter1;
			formatter1 = new SimpleDateFormat("dd/MM/yyyy");
			Date date1 = formatter1.parse(toDate);
			java.sql.Timestamp todate = new Timestamp(date1.getTime());




				if (objOtherPortCostBean.getLratecontrol().size() > 0) {
					List<OtherPortCostBean> lOtherPortCostBean = objOtherPortCostBean.getLratecontrol();

					for (int index = 0; index < lOtherPortCostBean.size(); index++) {

						
						if(lOtherPortCostBean.get(index).getContainertypeId().equals("11")){
						d20 = lOtherPortCostBean.get(index).getRate();
						}else if(lOtherPortCostBean.get(index).getContainertypeId().equals("14")){
						d40 = lOtherPortCostBean.get(index).getRate();	
						}else if(lOtherPortCostBean.get(index).getContainertypeId().equals("1")){
						m20 = lOtherPortCostBean.get(index).getRate();	
						}else if(lOtherPortCostBean.get(index).getContainertypeId().equals("2")){
						m40 = lOtherPortCostBean.get(index).getRate();
						}else if (lOtherPortCostBean.get(index).getContainertypeId().equals("24")) {
							r20 = lOtherPortCostBean.get(index).getRate();
						} else if (lOtherPortCostBean.get(index).getContainertypeId().equals("26")) {
							r40 = lOtherPortCostBean.get(index).getRate();
						} else if (lOtherPortCostBean.get(index).getContainertypeId().equals("57")) {
							imco20 = lOtherPortCostBean.get(index).getRate();
						} else if (lOtherPortCostBean.get(index).getContainertypeId().equals("58")) {
							imco40 = lOtherPortCostBean.get(index).getRate();
						}
						
					}
				}
				
				objOtherPortCostBean.setD20(Double.parseDouble(String.valueOf(d20)));
				objOtherPortCostBean.setD40(Double.parseDouble(String.valueOf(d40)));
				objOtherPortCostBean.setM20(Double.parseDouble(String.valueOf(m20)));
				objOtherPortCostBean.setM40(Double.parseDouble(String.valueOf(m40)));
				objOtherPortCostBean.setR20(Double.parseDouble(String.valueOf(r20)));
				objOtherPortCostBean.setR40(Double.parseDouble(String.valueOf(r40)));
			
			int[] types = new int[] { Types.VARCHAR, Types.DATE, Types.DATE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE, Types.VARCHAR, Types.VARCHAR };
			Object[] params = new Object[] { objOtherPortCostBean.getPol(),  fromdate, todate,m20,m40,d20,d40,r20,r40,imco20,imco40, modifiedBy, objOtherPortCostBean.getRateControlCode() };

			value = jdbcTemplate.update(OtherPortCostQueryUtil.sUpdateRateControl, params, types);

			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				//UserLog userLog = userlogDao.userLogForUpdate(oldTSPort, objOtherPortCostBean, objOtherPortCostBean.getRateControlCode(), userDetails.getUserId());
				//auditLogDao.auditLogForUpdate(oldTSPort, objOtherPortCostBean, userLog, null);
			}
		} catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}
	
	
	
	

	@Override
	public List getPort() throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<OtherPortCostBean> portList = jdbcTemplate.query(OtherPortCostQueryUtil.GetPort, new BeanPropertyRowMapper<>(OtherPortCostBean.class));
			return portList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}
	//  Email Bank  //
	
	//Save
		@Override
		public boolean saveControl(OtherPortCostBean objOtherPortCostBean) throws Exception {

			boolean issucces = false;
			int value = 0, value1 = 0;
			String code = "";
			
			try {
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				String createdBy = objOtherPortCostBean.getUserId();
				
				code = jdbcTemplate.queryForObject(OtherPortCostQueryUtil.code, String.class);
				objOtherPortCostBean.setRateControlCode(code);
				
				String mailid=objOtherPortCostBean.getEmailid();
				String email="";
				 StringBuffer col = new StringBuffer(",");
					if(mailid!=null && !mailid.isEmpty())
					{
						String[] mailAddress =  getMailIdSeparate(mailid) ;
						
						for(int i=0;i<mailAddress.length;i++)
						{
							if( !mailAddress[i].isEmpty() )
							{
								if(email.isEmpty()){
									email = mailAddress[i];
								}else{
									email = email+","+mailAddress[i];
								}
							}
							
						}
						
					}
				
				
				int[] type1 = new int[] { Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,Types.VARCHAR};
					Object[] param1 = new Object[] { code, objOtherPortCostBean.getCustomerCategory(),objOtherPortCostBean.getCustomer(),email,createdBy,};

					value = jdbcTemplate.update(OtherPortCostQueryUtil.addEmailBAnk, param1, type1);
					issucces = true;
				/*if (value != 0) {
					issucces = true;
					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				   // UserLog userLog = userlogDao.userLogForInsert(objOtherPortCostBean, rateControlCodeAutoIncrement, userDetails.getUserId());
				   // auditLogDao.auditLogForInsert(objOtherPortCostBean, userLog, null);	
			}*/

			} catch (Exception ae) {
				//LOGGER.error("Error in addCodeStandard", ae);
				throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
			}
			return issucces;
		}
		private String[] getMailIdSeparate(String emailids1) {
			String[] toIds = emailids1.split(",");
			return toIds;
		}
		//List
		@Override
		public List<OtherPortCostBean> getList(int limit, int offset) throws CustomException {
			try {
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

				List<OtherPortCostBean> lFinyearBean1 = jdbcTemplate.query(OtherPortCostQueryUtil.list,
						new BeanPropertyRowMapper<>(OtherPortCostBean.class));
					
				return lFinyearBean1;
			} catch (DataAccessException e) {
				//LOGGER.error("Error in adding list", e);
				throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
			}
			
		}
		//Edit
		@Override
		public OtherPortCostBean getValues(String objallocId) throws Exception {
			OtherPortCostBean objServiceallocationRowBean = new OtherPortCostBean();

			List<OtherPortCostBean> objMainData = new ArrayList<>();

			try {
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(OtherPortCostQueryUtil.edit, objallocId);
				for (Map row : rows) {
					
					OtherPortCostBean objHeaderData = new OtherPortCostBean();
					objServiceallocationRowBean.setCustomercode((String) row.get("customercode"));
					objServiceallocationRowBean.setCustomer((String) row.get("customer"));
					objServiceallocationRowBean.setCustomerCategory((String) row.get("customerCategory"));
					objServiceallocationRowBean.setEmailid((String) row.get("emailid"));

					
					
					objMainData.add(objHeaderData);
				}
				// }
				objServiceallocationRowBean.setServiceallocation(objMainData);

			} catch (DataAccessException e) {
				//LOGGER.error("Error in Delete", e);
				throw new CustomException(UserwiseMsgUtil.ERROR_LIST);
			}
			return objServiceallocationRowBean;
		}
		//update
		
		@Override
		public boolean updateControl(OtherPortCostBean objOtherPortCostBean) throws Exception {

			boolean issucces = false;
			int value = 0, value1 = 0;
			
			
			try {
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				String createdBy = objOtherPortCostBean.getUserId();
				
				String mailid=objOtherPortCostBean.getEmailid();
				String email="";
				 StringBuffer col = new StringBuffer(",");
					if(mailid!=null && !mailid.isEmpty())
					{
						String[] mailAddress =  getMailIdSeparate(mailid) ;
						
						for(int i=0;i<mailAddress.length;i++)
						{
							if( !mailAddress[i].isEmpty() )
							{
								if(email.isEmpty()){
									email = mailAddress[i];
								}else{
									email = email+","+mailAddress[i];
								}
							}
							
						}
						
					}
				
				
				int[] type1 = new int[] { Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,Types.VARCHAR};
					Object[] param1 = new Object[] {  objOtherPortCostBean.getCustomer(),objOtherPortCostBean.getCustomerCategory(),email,createdBy,objOtherPortCostBean.getCustomercode()};

					value = jdbcTemplate.update(OtherPortCostQueryUtil.update, param1, type1);
					issucces = true;
				/*if (value != 0) {
					issucces = true;
					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				   // UserLog userLog = userlogDao.userLogForInsert(objOtherPortCostBean, rateControlCodeAutoIncrement, userDetails.getUserId());
				   // auditLogDao.auditLogForInsert(objOtherPortCostBean, userLog, null);	
			}*/

			} catch (Exception ae) {
				//LOGGER.error("Error in addCodeStandard", ae);
				throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
			}
			return issucces;
		}
		//Update
		@Override
		public boolean deleteServiceAllocation(String allocId) throws CustomException {

			boolean issucces = false;

			try {
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

				jdbcTemplate.update(OtherPortCostQueryUtil.delete, allocId);

				

				issucces = true;

			} catch (DataAccessException e) {
				//LOGGER.error("Error in Delete", e);
				throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
			}
			return issucces;
		}
}
