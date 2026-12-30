package com.feedertech.operations.transhipment.portCost;

import java.sql.Timestamp;
import java.sql.Types;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailQueryUtil;
import com.feedertech.master.port.PortMasterMsgUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.master.userwise.UserwiseMsgUtil;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryQueryUtil;

@Repository
public class TSPortCostDAOImpl implements TSPortCostDAO{

	//private final static Logger LOGGER = LoggerFactory.getLogger(TSPortCostDAOImpl.class);

	@Autowired
	DataSource dataSource;
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	JdbcTemplate jdbcTemplate;


	@Override
	public List<TSPortCostBean> getRateControlList(int limit, int offset) throws Exception {
		ArrayList<TSPortCostBean> controlList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TSPortCostQueryUtil.sGetRateControlList);

			for (Map row : rows) {
				TSPortCostBean bean = new TSPortCostBean();
				bean.setFromdate((String) (row.get("fromdate")));
				bean.setTodate((String) (row.get("todate")));
				bean.setPol((String) (row.get("pol")));
				bean.setExchangeRate(Double.parseDouble(row.get("exchangeRate").toString()));
				bean.setCurrency((String) (row.get("currency")));
				bean.setRateType((String) (row.get("rateType")));
				bean.setRateControlCode((String) (row.get("rateControlCode")));
				bean.setStack((String) (row.get("stack")));
				bean.setShipment((String) (row.get("shipment")));
				bean.setPortType(row.get("port_type").toString());

				ArrayList detailList = new ArrayList();
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TSPortCostQueryUtil.GetContainerTypeList);
				for (Map rows2 : rows1) {
					//detailList.add((rows2.get("ceilrate")));
					detailList.add((row.get(rows2.get("containertype")+"_AED")));
				}
				
				/*List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(TSPortCostQueryUtil.GetContainerTypeList);
				for (Map rows3: rows2) {
					detailList.add((row.get(rows3.get("containertype")+"_AED")));
				}*/


				bean.setLratecontrol(detailList);
				controlList.add(bean);
			}
			
			auditLogDao.auditLogForInsertList(new Object(), "F3429", "", "LIST");

		} catch (DataAccessException e) {
			//LOGGER.error("Error in adding list", e);
			e.printStackTrace();
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}finally {
			try {
				TSPortCostBean beanLog = new TSPortCostBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		try {
			auditLogDao.auditLogForInsertList("","F3429","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return controlList;

	}

	@Override
	public List getContainerTypeList() throws Exception {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<TSPortCostBean> containerTypeList = jdbcTemplate.query(TSPortCostQueryUtil.GetContainerTypeList, new BeanPropertyRowMapper<>(TSPortCostBean.class));
			System.out.println("List Size" + containerTypeList);
			return containerTypeList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public boolean addRateControl(TSPortCostBean objTSPortCostBean) throws Exception {

		boolean issucces = false;
		int value = 0, value1 = 0;
		String rateControlCodeAutoIncrement = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String createdBy = objTSPortCostBean.getUserId();
			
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
		
			String fromDate = objTSPortCostBean.getFromdate();
			String rateType = objTSPortCostBean.getRateType();
			String currency = objTSPortCostBean.getCurrency();
			double exrate = objTSPortCostBean.getExchangeRate();
			String stack = objTSPortCostBean.getStack();
			String shipment = objTSPortCostBean.getShipment();

			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(fromDate);
			java.sql.Timestamp fromdate = new Timestamp(date.getTime());

			String toDate = objTSPortCostBean.getTodate();

			DateFormat formatter1;
			formatter1 = new SimpleDateFormat("dd/MM/yyyy");
			Date date1 = formatter1.parse(toDate);
			java.sql.Timestamp todate = new Timestamp(date1.getTime());

			rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(TSPortCostQueryUtil.getRateControlCodeAutoIncrement, String.class);
			objTSPortCostBean.setRateControlCode(rateControlCodeAutoIncrement);
			
			//if (value != 0) {
				if (objTSPortCostBean.getLratecontrol().size() > 0) {
					List<TSPortCostBean> lTSPortCostBean = objTSPortCostBean.getLratecontrol();

					for (int index = 0; index < lTSPortCostBean.size(); index++) {

						
					if (lTSPortCostBean.get(index).getContainertypeId().equals("1")) {
						m20 = lTSPortCostBean.get(index).getRate();
						m20aed = lTSPortCostBean.get(index).getRateaed();
					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("2")) {
						m40 = lTSPortCostBean.get(index).getRate();
						m40aed = lTSPortCostBean.get(index).getRateaed();
					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("3")) {
						m45 = lTSPortCostBean.get(index).getRate();
						m45aed = lTSPortCostBean.get(index).getRateaed();
					} 
					
					
					
					else if (lTSPortCostBean.get(index).getContainertypeId().equals("4")) {
						d20 = lTSPortCostBean.get(index).getRate();
						d20aed = lTSPortCostBean.get(index).getRateaed();
					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("5")) {
						d40 = lTSPortCostBean.get(index).getRate();
						d40aed = lTSPortCostBean.get(index).getRateaed();
					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("6")) {
						d45 = lTSPortCostBean.get(index).getRate();
						d45aed = lTSPortCostBean.get(index).getRateaed();
					} 
					
					else if (lTSPortCostBean.get(index).getContainertypeId().equals("7")) {
						r20 = lTSPortCostBean.get(index).getRate();
						r20aed = lTSPortCostBean.get(index).getRateaed();
					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("8")) {
						r40 = lTSPortCostBean.get(index).getRate();
						r40aed = lTSPortCostBean.get(index).getRateaed();
					}
					
					else if (lTSPortCostBean.get(index).getContainertypeId().equals("9")) {
						oog20 = lTSPortCostBean.get(index).getRate();
						oog20aed = lTSPortCostBean.get(index).getRateaed();
					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("10")) {
						oog40 = lTSPortCostBean.get(index).getRate();
						oog40aed = lTSPortCostBean.get(index).getRateaed();
					}
					
					
					else if (lTSPortCostBean.get(index).getContainertypeId().equals("11")) {
						imco20 = lTSPortCostBean.get(index).getRate();
						imco20aed = lTSPortCostBean.get(index).getRateaed();
					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("12")) {
						imco40 = lTSPortCostBean.get(index).getRate();
						imco40aed = lTSPortCostBean.get(index).getRateaed();
					}
					
					else if (lTSPortCostBean.get(index).getContainertypeId().equals("13")) {
						flexi20 = lTSPortCostBean.get(index).getRate();
						flexi20aed = lTSPortCostBean.get(index).getRateaed();
					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("14")) {
						flexi40 = lTSPortCostBean.get(index).getRate();
						flexi40aed = lTSPortCostBean.get(index).getRateaed();
					}
					
					else if (lTSPortCostBean.get(index).getContainertypeId().equals("15")) {
						di20 = lTSPortCostBean.get(index).getRate();
						di20aed = lTSPortCostBean.get(index).getRateaed();
					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("16")) {
						di40 = lTSPortCostBean.get(index).getRate();
						di40aed = lTSPortCostBean.get(index).getRateaed();
					}
					
					else if (lTSPortCostBean.get(index).getContainertypeId().equals("17")) {
						mi20 = lTSPortCostBean.get(index).getRate();
						mi20aed = lTSPortCostBean.get(index).getRateaed();
					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("18")) {
						mi40 = lTSPortCostBean.get(index).getRate();
						mi40aed = lTSPortCostBean.get(index).getRateaed();
					}
					
						
					}
					
					objTSPortCostBean.setD20(Double.parseDouble(String.valueOf(d20)));
					objTSPortCostBean.setD40(Double.parseDouble(String.valueOf(d40)));
					objTSPortCostBean.setM20(Double.parseDouble(String.valueOf(m20)));
					objTSPortCostBean.setM40(Double.parseDouble(String.valueOf(m40)));
					objTSPortCostBean.setR20(Double.parseDouble(String.valueOf(r20)));
					objTSPortCostBean.setR40(Double.parseDouble(String.valueOf(r40)));
					//objTSPortCostBean.setImco20(Double.parseDouble(String.valueOf(imco20)));
					//objTSPortCostBean.setImco40(Double.parseDouble(String.valueOf(imco40)));
					
				}
			//}
				
				
			if(rateType.equalsIgnoreCase("Both")){
				
			    int[] type1 = new int[] { Types.VARCHAR, Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR, 
			    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
			    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE, 
			    		Types.VARCHAR,Types.DOUBLE,Types.VARCHAR,Types.VARCHAR,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.VARCHAR};
				Object[] param1 = new Object[] { rateControlCodeAutoIncrement, objTSPortCostBean.getPol(), fromdate, todate, currency, "Load",
						m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,
						m20aed,m40aed,m45aed,d20aed,d40aed,d45aed, r20aed,r40aed,oog20aed,oog40aed, imco20aed,imco40aed,flexi20aed,flexi40aed, createdBy,exrate,stack,shipment,di20,di40,di20aed,di40aed,mi20,mi40,mi20aed,mi40aed,objTSPortCostBean.getPortType()};

				value = jdbcTemplate.update(TSPortCostQueryUtil.sAddRateControl, param1, type1);
				
				
				rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(TSPortCostQueryUtil.getRateControlCodeAutoIncrement, String.class);
				
				
			    int[] type2 = new int[] { Types.VARCHAR, Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR, 
			    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
			    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
			    		Types.VARCHAR,Types.DOUBLE,Types.VARCHAR,Types.VARCHAR,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.VARCHAR};
				Object[] param2 = new Object[] { rateControlCodeAutoIncrement, objTSPortCostBean.getPol(), fromdate, todate, currency, "Discharge",
						m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,
						m20aed,m40aed,m45aed,d20aed,d40aed,d45aed, r20aed,r40aed,oog20aed,oog40aed, imco20aed,imco40aed,flexi20aed,flexi40aed, createdBy,exrate,stack,shipment,di20,di40,di20aed,di40aed,mi20,mi40,mi20aed,mi40aed,objTSPortCostBean.getPortType()};

				value = jdbcTemplate.update(TSPortCostQueryUtil.sAddRateControl, param2, type2);
				
				if(stack.equalsIgnoreCase("MARSALINER")){
					
					rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(TSPortCostQueryUtil.getRateControlCodeAutoIncrement, String.class);
					
				    int[] type1e = new int[] { Types.VARCHAR, Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR, 
				    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
				    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE, 
				    		Types.VARCHAR,Types.DOUBLE,Types.VARCHAR,Types.VARCHAR,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.VARCHAR};
					Object[] param1e = new Object[] { rateControlCodeAutoIncrement, objTSPortCostBean.getPol(), fromdate, todate, currency, "Load",
							m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,
							m20aed,m40aed,m45aed,d20aed,d40aed,d45aed, r20aed,r40aed,oog20aed,oog40aed, imco20aed,imco40aed,flexi20aed,flexi40aed, createdBy,exrate,"",shipment,di20,di40,di20aed,di40aed,mi20,mi40,mi20aed,mi40aed,objTSPortCostBean.getPortType()};

					value = jdbcTemplate.update(TSPortCostQueryUtil.sAddRateControl, param1e, type1e);
					
					rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(TSPortCostQueryUtil.getRateControlCodeAutoIncrement, String.class);

					
					
				    int[] type2e = new int[] { Types.VARCHAR, Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR, 
				    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
				    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
				    		Types.VARCHAR,Types.DOUBLE,Types.VARCHAR,Types.VARCHAR,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.VARCHAR};
					Object[] param2e = new Object[] { rateControlCodeAutoIncrement, objTSPortCostBean.getPol(), fromdate, todate, currency, "Discharge",
							m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,
							m20aed,m40aed,m45aed,d20aed,d40aed,d45aed, r20aed,r40aed,oog20aed,oog40aed, imco20aed,imco40aed,flexi20aed,flexi40aed, createdBy,exrate,"",shipment,di20,di40,di20aed,di40aed,mi20,mi40,mi20aed,mi40aed,objTSPortCostBean.getPortType()};

					value = jdbcTemplate.update(TSPortCostQueryUtil.sAddRateControl, param2e, type2e);
					
					
				}				
			}else{

		    int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR, 
		    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
		    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE, 
		    		Types.VARCHAR,Types.DOUBLE,Types.VARCHAR,Types.VARCHAR,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.VARCHAR};
			Object[] params = new Object[] { rateControlCodeAutoIncrement, objTSPortCostBean.getPol(), fromdate, todate, currency, rateType,
					m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,
					m20aed,m40aed,m45aed,d20aed,d40aed,d45aed, r20aed,r40aed,oog20aed,oog40aed, imco20aed,imco40aed,flexi20aed,flexi40aed, 
					createdBy,exrate,stack,shipment,di20,di40,di20aed,di40aed,mi20,mi40,mi20aed,mi40aed,objTSPortCostBean.getPortType()};

			value = jdbcTemplate.update(TSPortCostQueryUtil.sAddRateControl, params, types);
			
			if(stack.equalsIgnoreCase("MARSALINER")){
			
			rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(TSPortCostQueryUtil.getRateControlCodeAutoIncrement, String.class);
			
			int[] typesE = new int[] { Types.VARCHAR, Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR, 
		    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
		    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE, 
		    		Types.VARCHAR,Types.DOUBLE,Types.VARCHAR,Types.VARCHAR,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.VARCHAR};
			Object[] paramsE = new Object[] { rateControlCodeAutoIncrement, objTSPortCostBean.getPol(), fromdate, todate, currency, rateType,
					m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,
					m20aed,m40aed,m45aed,d20aed,d40aed,d45aed, r20aed,r40aed,oog20aed,oog40aed, imco20aed,imco40aed,flexi20aed,flexi40aed, 
					createdBy,exrate,"",shipment,di20,di40,di20aed,di40aed,mi20,mi40,mi20aed,mi40aed,objTSPortCostBean.getPortType()};

			value = jdbcTemplate.update(TSPortCostQueryUtil.sAddRateControl, paramsE, typesE);
			
			
			
			}
			}
			
			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			   // UserLog userLog = userlogDao.userLogForInsert(objTSPortCostBean, rateControlCodeAutoIncrement, userDetails.getUserId());
			   // auditLogDao.auditLogForInsert(objTSPortCostBean, userLog, null);	
		}

		} catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}
	
	//
	@Override
	public TSPortCostBean getRateControlEditList(String rateControlCode) throws Exception {

		TSPortCostBean objTSPortCostBean = new TSPortCostBean();
		List<TSPortCostBean> lRateControlList = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TSPortCostQueryUtil.sGetRateControlEditList, new Object[] { rateControlCode });

			for (Map row : rows) {
				TSPortCostBean bean = new TSPortCostBean();
				bean.setFromdate((String) (row.get("fromdate")));
				bean.setTodate((String) (row.get("todate")));
				bean.setPol((String) (row.get("pol")));
				bean.setRateType((String) (row.get("rateType")));
				bean.setRateControlCode((String) (row.get("rateControlCode")));
				bean.setCurrency((String) (row.get("currency")));
				//bean.setExchangeRate((double) (row.get("exchangeRate")));
				bean.setExchangeRate(Double.parseDouble(row.get("exchangeRate").toString()));
				bean.setStack((String) (row.get("stack")));
				bean.setShipment((String) (row.get("shipment")));
				bean.setPortType((String) (row.get("port_type")));

				ArrayList detailList = new ArrayList();
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TSPortCostQueryUtil.GetContainerTypeList);
				
				for (Map rows2 : rows1) {
					TSPortCostBean objBean = new TSPortCostBean();
					
					String rt;
					if((row.get(rows2.get("CONTAINERTYPE")) == null) || (row.get(rows2.get("CONTAINERTYPE")) == "")){
						 rt = "0";
						
					}else{
						 rt = row.get(rows2.get("CONTAINERTYPE")).toString(); 
					}	
					
					
					String id = rows2.get("CONTAINERTYPEID").toString(); 
					String name = rows2.get("CONTAINERTYPE").toString(); 
					
					
					String rtAed;
					if(row.get(rows2.get("CONTAINERTYPE")+"_AED") == null || row.get(rows2.get("CONTAINERTYPE")+"_AED") == ""){
						 rtAed = "0";
						
					}else{
						 rtAed = row.get(rows2.get("CONTAINERTYPE")+"_AED").toString(); 
					}	
					
					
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

			objTSPortCostBean.setLratecontrol(lRateControlList);
		} catch (Exception ae) {
			ae.printStackTrace();

		}

		return objTSPortCostBean;

	}



	@Override
	public boolean deleteRateControl(String rCode) throws Exception {

		boolean issucces = false;
		int value = 0, detailValue = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			TSPortCostBean oldTSPort = getRateControlEditList(rCode);
				value = jdbcTemplate.update(TSPortCostQueryUtil.sDeleteRateControl, rCode);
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
	public boolean updateRateControl(TSPortCostBean objTSPortCostBean) throws Exception {

		boolean issucces = false;
		int value = 0, value1 = 0;
		String rateControlCodeAutoIncrement = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String modifiedBy = objTSPortCostBean.getUserId();
			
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
		
			String fromDate = objTSPortCostBean.getFromdate();
			String rateType = objTSPortCostBean.getRateType();
			String currency = objTSPortCostBean.getCurrency();
			double exrate = objTSPortCostBean.getExchangeRate();
			String shipment = objTSPortCostBean.getShipment();
			String stack = objTSPortCostBean.getStack();

			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(fromDate);
			java.sql.Timestamp fromdate = new Timestamp(date.getTime());

			String toDate = objTSPortCostBean.getTodate();

			DateFormat formatter1;
			formatter1 = new SimpleDateFormat("dd/MM/yyyy");
			Date date1 = formatter1.parse(toDate);
			java.sql.Timestamp todate = new Timestamp(date1.getTime());

			/*rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(TSPortCostQueryUtil.getRateControlCodeAutoIncrement, String.class);
			objTSPortCostBean.setRateControlCode(rateControlCodeAutoIncrement);*/
			
			
				if (objTSPortCostBean.getLratecontrol().size() > 0) {
					List<TSPortCostBean> lTSPortCostBean = objTSPortCostBean.getLratecontrol();

					for (int index = 0; index < lTSPortCostBean.size(); index++) {

						
					if (lTSPortCostBean.get(index).getContainertypeId().equals("1")) {
						m20 = lTSPortCostBean.get(index).getRate();
						m20aed = lTSPortCostBean.get(index).getRateaed();
					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("2")) {
						m40 = lTSPortCostBean.get(index).getRate();
						m40aed = lTSPortCostBean.get(index).getRateaed();
					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("3")) {
						m45 = lTSPortCostBean.get(index).getRate();
						m45aed = lTSPortCostBean.get(index).getRateaed();
					} 
					
					
					
					else if (lTSPortCostBean.get(index).getContainertypeId().equals("4")) {
						d20 = lTSPortCostBean.get(index).getRate();
						d20aed = lTSPortCostBean.get(index).getRateaed();
					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("5")) {
						d40 = lTSPortCostBean.get(index).getRate();
						d40aed = lTSPortCostBean.get(index).getRateaed();
					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("6")) {
						d45 = lTSPortCostBean.get(index).getRate();
						d45aed = lTSPortCostBean.get(index).getRateaed();
					} 
					
					else if (lTSPortCostBean.get(index).getContainertypeId().equals("7")) {
						r20 = lTSPortCostBean.get(index).getRate();
						r20aed = lTSPortCostBean.get(index).getRateaed();
					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("8")) {
						r40 = lTSPortCostBean.get(index).getRate();
						r40aed = lTSPortCostBean.get(index).getRateaed();
					}
					
					else if (lTSPortCostBean.get(index).getContainertypeId().equals("9")) {
						oog20 = lTSPortCostBean.get(index).getRate();
						oog20aed = lTSPortCostBean.get(index).getRateaed();
					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("10")) {
						oog40 = lTSPortCostBean.get(index).getRate();
						oog40aed = lTSPortCostBean.get(index).getRateaed();
					}
					
					
					else if (lTSPortCostBean.get(index).getContainertypeId().equals("11")) {
						imco20 = lTSPortCostBean.get(index).getRate();
						imco20aed = lTSPortCostBean.get(index).getRateaed();
					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("12")) {
						imco40 = lTSPortCostBean.get(index).getRate();
						imco40aed = lTSPortCostBean.get(index).getRateaed();
					}
					
					else if (lTSPortCostBean.get(index).getContainertypeId().equals("13")) {
						flexi20 = lTSPortCostBean.get(index).getRate();
						flexi20aed = lTSPortCostBean.get(index).getRateaed();
					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("14")) {
						flexi40 = lTSPortCostBean.get(index).getRate();
						flexi40aed = lTSPortCostBean.get(index).getRateaed();
					}
					
					else if (lTSPortCostBean.get(index).getContainertypeId().equals("15")) {
						di20 = lTSPortCostBean.get(index).getRate();
						di20aed = lTSPortCostBean.get(index).getRateaed();
					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("16")) {
						di40 = lTSPortCostBean.get(index).getRate();
						di40aed = lTSPortCostBean.get(index).getRateaed();
					}
					
					else if (lTSPortCostBean.get(index).getContainertypeId().equals("17")) {
						mi20 = lTSPortCostBean.get(index).getRate();
						mi20aed = lTSPortCostBean.get(index).getRateaed();
					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("18")) {
						mi40 = lTSPortCostBean.get(index).getRate();
						mi40aed = lTSPortCostBean.get(index).getRateaed();
					}
					
						
					}
					
					objTSPortCostBean.setD20(Double.parseDouble(String.valueOf(d20)));
					objTSPortCostBean.setD40(Double.parseDouble(String.valueOf(d40)));
					objTSPortCostBean.setM20(Double.parseDouble(String.valueOf(m20)));
					objTSPortCostBean.setM40(Double.parseDouble(String.valueOf(m40)));
					objTSPortCostBean.setR20(Double.parseDouble(String.valueOf(r20)));
					objTSPortCostBean.setR40(Double.parseDouble(String.valueOf(r40)));
					//objTSPortCostBean.setImco20(Double.parseDouble(String.valueOf(imco20)));
					//objTSPortCostBean.setImco40(Double.parseDouble(String.valueOf(imco40)));
					
				}
			
				
				
			

		    int[] types = new int[] { Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR, 
		    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
		    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE, 
		    		Types.VARCHAR,Types.DOUBLE,Types.VARCHAR,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.VARCHAR,Types.VARCHAR,Types.VARCHAR };
			Object[] params = new Object[] { objTSPortCostBean.getPol(), fromdate, todate, currency, rateType,
					m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,
					m20aed,m40aed,m45aed,d20aed,d40aed,d45aed, r20aed,r40aed,oog20aed,oog40aed, imco20aed,imco40aed,flexi20aed,flexi40aed, 
					modifiedBy,exrate,shipment,di20,di40,di20aed,di40aed,mi20,mi40,mi20aed,mi40aed,objTSPortCostBean.getPortType(),stack,objTSPortCostBean.getRateControlCode() };

			value = jdbcTemplate.update(TSPortCostQueryUtil.sUpdateRateControl, params, types);
			
						
			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			   // UserLog userLog = userlogDao.userLogForInsert(objTSPortCostBean, rateControlCodeAutoIncrement, userDetails.getUserId());
			   // auditLogDao.auditLogForInsert(objTSPortCostBean, userLog, null);	
		}

		} catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}
		

	//old
	public boolean updateRateControlOld(TSPortCostBean objTSPortCostBean) throws Exception {

		boolean issucces = false;
		int value = 0, detailValue = 0;
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String modifiedBy = objTSPortCostBean.getUserId();
			
			float d20 = 0;
			float d40 = 0;
			float m20 = 0;
			float m40 = 0;
			float r20 = 0;
			float r40 = 0;
			
			float imco20 = 0;
			float imco40 = 0;
			
			String fromDate = objTSPortCostBean.getFromdate();

			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(fromDate);
			java.sql.Timestamp fromdate = new Timestamp(date.getTime());

			String toDate = objTSPortCostBean.getTodate();
			TSPortCostBean oldTSPort = getRateControlEditList(objTSPortCostBean.getRateControlCode());
			DateFormat formatter1;
			formatter1 = new SimpleDateFormat("dd/MM/yyyy");
			Date date1 = formatter1.parse(toDate);
			java.sql.Timestamp todate = new Timestamp(date1.getTime());




				if (objTSPortCostBean.getLratecontrol().size() > 0) {
					List<TSPortCostBean> lTSPortCostBean = objTSPortCostBean.getLratecontrol();

					for (int index = 0; index < lTSPortCostBean.size(); index++) {

						
						if(lTSPortCostBean.get(index).getContainertypeId().equals("11")){
						d20 = lTSPortCostBean.get(index).getRate();
						}else if(lTSPortCostBean.get(index).getContainertypeId().equals("14")){
						d40 = lTSPortCostBean.get(index).getRate();	
						}else if(lTSPortCostBean.get(index).getContainertypeId().equals("1")){
						m20 = lTSPortCostBean.get(index).getRate();	
						}else if(lTSPortCostBean.get(index).getContainertypeId().equals("2")){
						m40 = lTSPortCostBean.get(index).getRate();
						}else if (lTSPortCostBean.get(index).getContainertypeId().equals("24")) {
							r20 = lTSPortCostBean.get(index).getRate();
						} else if (lTSPortCostBean.get(index).getContainertypeId().equals("26")) {
							r40 = lTSPortCostBean.get(index).getRate();
						} else if (lTSPortCostBean.get(index).getContainertypeId().equals("57")) {
							imco20 = lTSPortCostBean.get(index).getRate();
						} else if (lTSPortCostBean.get(index).getContainertypeId().equals("58")) {
							imco40 = lTSPortCostBean.get(index).getRate();
						}
						
					}
				}
				
				objTSPortCostBean.setD20(Double.parseDouble(String.valueOf(d20)));
				objTSPortCostBean.setD40(Double.parseDouble(String.valueOf(d40)));
				objTSPortCostBean.setM20(Double.parseDouble(String.valueOf(m20)));
				objTSPortCostBean.setM40(Double.parseDouble(String.valueOf(m40)));
				objTSPortCostBean.setR20(Double.parseDouble(String.valueOf(r20)));
				objTSPortCostBean.setR40(Double.parseDouble(String.valueOf(r40)));
			
			int[] types = new int[] { Types.VARCHAR, Types.DATE, Types.DATE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE, Types.VARCHAR, Types.VARCHAR };
			Object[] params = new Object[] { objTSPortCostBean.getPol(),  fromdate, todate,m20,m40,d20,d40,r20,r40,imco20,imco40, modifiedBy, objTSPortCostBean.getRateControlCode() };

			value = jdbcTemplate.update(TSPortCostQueryUtil.sUpdateRateControl, params, types);

			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				//UserLog userLog = userlogDao.userLogForUpdate(oldTSPort, objTSPortCostBean, objTSPortCostBean.getRateControlCode(), userDetails.getUserId());
				//auditLogDao.auditLogForUpdate(oldTSPort, objTSPortCostBean, userLog, null);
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
			List<TSPortCostBean> portList = jdbcTemplate.query(TSPortCostQueryUtil.GetPort, new BeanPropertyRowMapper<>(TSPortCostBean.class));
			return portList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}
	//  Email Bank  //
	
	//Save
		@Override
		public boolean saveControl(TSPortCostBean objTSPortCostBean) throws Exception {

			boolean issucces = false;
			int value = 0, value1 = 0;
			String code = "";
			
			try {
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				String createdBy = objTSPortCostBean.getUserId();
				
				code = jdbcTemplate.queryForObject(TSPortCostQueryUtil.code, String.class);
				objTSPortCostBean.setRateControlCode(code);
				
				String mailid=objTSPortCostBean.getEmailid();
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
				
				
				int[] type1 = new int[] { Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,Types.VARCHAR};
					Object[] param1 = new Object[] { code, objTSPortCostBean.getCustomerCategory(),objTSPortCostBean.getCustomer(),email,"Y",createdBy};

					value = jdbcTemplate.update(TSPortCostQueryUtil.addEmailBAnk, param1, type1);
					issucces = true;
				/*if (value != 0) {
					issucces = true;
					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				   // UserLog userLog = userlogDao.userLogForInsert(objTSPortCostBean, rateControlCodeAutoIncrement, userDetails.getUserId());
				   // auditLogDao.auditLogForInsert(objTSPortCostBean, userLog, null);	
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
		public List<TSPortCostBean> getList(int limit, int offset) throws CustomException {
			try {
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

				List<TSPortCostBean> lFinyearBean1 = jdbcTemplate.query(TSPortCostQueryUtil.list,
						new BeanPropertyRowMapper<>(TSPortCostBean.class));

				try {
					auditLogDao.auditLogForInsertList("", "F3571", "", "LIST");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
				return lFinyearBean1;
			} catch (DataAccessException e) {
				//LOGGER.error("Error in adding list", e);
				throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
			}
			
		}

		@Override
		public List<TSPortCostBean> getEmailBankMasterListExcel() throws CustomException {
			List<TSPortCostBean> ObjListExcel = new ArrayList<>();
			try {
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				ObjListExcel = jdbcTemplate.query(TSPortCostQueryUtil.emailbank_list_excel, new BeanPropertyRowMapper<>(
						TSPortCostBean.class));
				return ObjListExcel;

			} catch (DataAccessException e) {
				//LOGGER.error("Error in addCodeStandard", e);
				throw new CustomException(PortMasterMsgUtil.ERROR_LIST);
			}
		}
		
		//Edit
		@Override
		public TSPortCostBean getValues(String objallocId) throws Exception {
			TSPortCostBean objServiceallocationRowBean = new TSPortCostBean();

			List<TSPortCostBean> objMainData = new ArrayList<>();

			try {
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(TSPortCostQueryUtil.edit, objallocId);
				for (Map row : rows) {
					
					TSPortCostBean objHeaderData = new TSPortCostBean();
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
		public boolean updateControl(TSPortCostBean objTSPortCostBean) throws Exception {

			boolean issucces = false;
			int value = 0, value1 = 0;
			
			
			try {
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				String createdBy = objTSPortCostBean.getUserId();
				
				String mailid=objTSPortCostBean.getEmailid();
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
					Object[] param1 = new Object[] {  objTSPortCostBean.getCustomer(),objTSPortCostBean.getCustomerCategory(),email,createdBy,objTSPortCostBean.getCustomercode()};

					value = jdbcTemplate.update(TSPortCostQueryUtil.update, param1, type1);
					issucces = true;
				/*if (value != 0) {
					issucces = true;
					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				   // UserLog userLog = userlogDao.userLogForInsert(objTSPortCostBean, rateControlCodeAutoIncrement, userDetails.getUserId());
				   // auditLogDao.auditLogForInsert(objTSPortCostBean, userLog, null);	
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

				jdbcTemplate.update(TSPortCostQueryUtil.delete, allocId);

				

				issucces = true;

			} catch (DataAccessException e) {
				//LOGGER.error("Error in Delete", e);
				throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
			}
			return issucces;
		}
		
		@Override
		public List<Map<String, Object>> generateExcelExport() {
			List<Map<String, Object>> rows = new ArrayList<>();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(TSPortCostQueryUtil.EXCEL_LIST, new Object[] { });
			return rows;
		}
		

		@Transactional
		@Override
		public void approveJVTS(String loadingId, String correctionId) {
			try {
				
				int approvedCount = jdbcTemplate.queryForObject(TSPortCostQueryUtil.GET_APPROVED_COUNT, new Object[] {  "%" + loadingId + "%"  }, Integer.class);
				if(approvedCount == 0) {
					return;
				}
				
				int reversedCount = jdbcTemplate.queryForObject(TSPortCostQueryUtil.GET_REVERSED_COUNT, new Object[] {  "%" + loadingId + "%"  }, Integer.class);
				if(reversedCount == 0 || approvedCount != reversedCount) {
					return;
				}
				
				String voyageId = jdbcTemplate.queryForObject(TSPortCostQueryUtil.GET_VOYAGE_BY_LOADING, new Object[] { loadingId }, String.class);
				String voyageSector = jdbcTemplate.queryForObject(AgencyTariffDetailQueryUtil.GET_SECTOR, new Object[] { voyageId }, String.class);
				String company = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getVoyaageCompanyCode, new Object[] { voyageId }, String.class);
				
				if(voyageSector.equals("CSC")) {
					company = "C0028";
				}
				
			     String jvno = generateJournalNumber(company);
				 String costjvno = generateCostJournalNumber(company);
				 String sref = getCostRefernceNo(company,jvno);											
			    
			    jdbcTemplate.query("SELECT sp_add_jvt(?, ?, ?, ?)", 
			    	    new Object[]{costjvno, company, sref, loadingId},
			    	    rs -> {} 
			    	);

			    
				jdbcTemplate.update(TSPortCostQueryUtil.ADD_TS_THC_BREAKUP, new Object[] { correctionId, loadingId });

				
			} catch(Exception e) {
				System.out.println("ERROR WHILE APPROVE");
				e.printStackTrace();
			}
		}
		
		public String generateJournalNumber(String sCompanyCode) {

			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sCurrentYear = sCurrentYear.substring(2);
			String GET_LOCATION_WITH_COMPANY_ID = "select country as location from company_master where company_code = ? ";
			String AUTO_GEN_PG_JOURNAL_NO_SIN = "select  case when maxdata is null or maxdata ='0' or maxdata='' then  ? else ?||  maxdata::int+1 end  JOURNAL_NO  from  ( "
					+ "select null_or_empty(max(lpad(SUBSTRING(JOURNAL_NO,8,length(JOURNAL_NO)),5,'0')),0) maxdata  from JOURNALVOUCHER_DTL where JOURNAL_NO like ?)a";

			String AUTO_GEN_PG_JOURNAL_NO = "SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ?||'00001' ELSE rpad(MAX(JOURNAL_NO),6,?)|| "
					+ "lpad(cast(cast((SUBSTRING(MAX(JOURNAL_NO),7)) as int)+1 as text),(case when length(cast(cast((SUBSTRING(MAX(JOURNAL_NO),7)) as int)+1 as text))>5 then length(cast(cast((SUBSTRING(MAX(JOURNAL_NO),7)) as int)+1 as text)) else 5 end),'0') END AS JOURNAL_NO "
					+ "FROM journalvoucher_hdr where JOURNAL_NO like ?";

			String sLocnName = "";
			String journalNo = "";
			try {
				System.out.println(sCompanyCode);
				sLocnName = jdbcTemplate.queryForObject(GET_LOCATION_WITH_COMPANY_ID, new Object[] { sCompanyCode }, String.class);
				sLocnName = sLocnName.substring(0, 2);

				String sJVYearWithLike = "", sJVYear = "", sJVLocn = "", sJVstartingNo = "";

				if ("C0028".equalsIgnoreCase(sCompanyCode)) {
					sJVYearWithLike = "SJVT" + sCurrentYear + "%";
					sJVYear = "SJVT" + sCurrentYear;
				} else {
					sJVYearWithLike = "MJVT" + sCurrentYear + "%";
					sJVYear = "MJVT" + sCurrentYear;
				}
				
				journalNo = jdbcTemplate.queryForObject(AUTO_GEN_PG_JOURNAL_NO, new Object[] { sJVYear, sJVYear, sJVYearWithLike }, String.class);

			} catch (Exception e) {
				e.printStackTrace();
			}
			return journalNo;

		}
		
		public String generateCostJournalNumber(String sCompanyCode) {

			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sCurrentYear = sCurrentYear.substring(2);
			String GET_LOCATION_WITH_COMPANY_ID = "select country as location from company_master where company_code = ? ";
			String AUTO_GEN_PG_JOURNAL_NO_SIN = "select  case when maxdata is null or maxdata ='0' or maxdata='' then  ? else ?||  maxdata::int+1 end JOURNAL_NO  from  ( "
					+ "select null_or_empty(max(lpad(SUBSTRING(JOURNAL_NO,9,length(JOURNAL_NO)),5,'0')),0) maxdata  from JOURNALVOUCHER_DTL where JOURNAL_NO like ?)a";

			String AUTO_GEN_PG_JOURNAL_NO = "SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ?||'00001' ELSE rpad(MAX(JOURNAL_NO),7,?)|| "
					+ "lpad(cast(cast((SUBSTRING(MAX(JOURNAL_NO),8)) as int)+1 as text),(case when length(cast(cast((SUBSTRING(MAX(JOURNAL_NO),8)) as int)+1 as text))>5 then length(cast(cast((SUBSTRING(MAX(JOURNAL_NO),8)) as int)+1 as text)) else 5 end),'0') END AS JOURNAL_NO "
					+ "FROM journalvoucher_hdr where JOURNAL_NO like ?";
			String sLocnName = "";
			String journalNo = "";
			try {
				System.out.println(sCompanyCode);
				sLocnName = jdbcTemplate.queryForObject(GET_LOCATION_WITH_COMPANY_ID, new Object[] { sCompanyCode }, String.class);				
				sLocnName = sLocnName.substring(0, 2);

				String sJVYearWithLike = "", sJVYear = "", sJVLocn = "", sJVstartingNo = "";

				if ("C0028".equalsIgnoreCase(sCompanyCode)) {
					sJVYearWithLike = "SJVTS" + sCurrentYear + "%";
					sJVYear = "SJVTS" + sCurrentYear;
				} else {
					sJVYearWithLike = "MJVTS" + sCurrentYear + "%";
					sJVYear = "MJVTS" + sCurrentYear;
				}
				
				journalNo = jdbcTemplate.queryForObject(AUTO_GEN_PG_JOURNAL_NO, new Object[] { sJVYear, sJVYear, sJVYearWithLike }, String.class);

			} catch (Exception e) {
				e.printStackTrace();
			}
			return journalNo;
		}

		public String getCostRefernceNo(String sCompanyCode, String journalNumber) {

			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sCurrentYear = sCurrentYear.substring(2);
			String refno = "";
			String GET_OWNERS_COMPANY = "select company_code from owners_company";

			String GET_REF_NO_FEEDER = "select replace( 'MJVTS'||" + sCurrentYear
					+ " || to_char(COALESCE(max(substr(REF_NO,8,6))::int,0) +1,'00000'),' ','') as ref from JOURNALVOUCHER_HDR  where REF_NO like 'MJVT"
					+ sCurrentYear + "%'";

			String GET_REF_NO_OWNERS = "select replace( 'OJVTS'||" + sCurrentYear
					+ " || to_char( COALESCE(max(substr(REF_NO,8,6))::int,0) +1,'00000'),' ','') as ref from JOURNALVOUCHER_HDR where REF_NO like 'OJVT"
					+ sCurrentYear + "%'";

			try {
				List<String> lOwnersCompany = new ArrayList<>();
				lOwnersCompany = jdbcTemplate.queryForList(GET_OWNERS_COMPANY, String.class);

				if ("C0001".equalsIgnoreCase(sCompanyCode)) {
					
					refno = jdbcTemplate.queryForObject(GET_REF_NO_FEEDER, String.class);

				} else if (lOwnersCompany.contains(sCompanyCode)) {
					
					refno = jdbcTemplate.queryForObject(GET_REF_NO_OWNERS, String.class);
					
				} else {
					refno = journalNumber;
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			return refno;
		}

}
