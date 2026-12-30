package com.feedertech.operations.transhipment.jakartaPortCost;

import java.io.File;
import java.sql.Timestamp;
import java.sql.Types;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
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
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationBean;
import com.feedertech.salesmktg.quotation.QuotationChargesBean;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;

@Repository
public class JakartaTSPortCostDAOImpl implements JakartaTSPortCostDAO{
	
	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<JakartaTSPortCostBean> getRateControlList(int limit, int offset) {
		ArrayList<JakartaTSPortCostBean> controlList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JakartaTSPortCostQueryUtil.sGetRateControlList);

			for (Map row : rows) {
				
				JakartaTSPortCostBean bean = new JakartaTSPortCostBean();
				
				bean.setMlo((String) (row.get("mlo")));
				bean.setPayer((String) (row.get("payer")));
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
				
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(JakartaTSPortCostQueryUtil.GetContainerTypeList);
				for (Map rows2 : rows1) {
					//detailList.add((rows2.get("ceilrate")));
					detailList.add((row.get(rows2.get("containertype")+"_AED")));
				}
				bean.setLratecontrol(detailList);
				controlList.add(bean);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F3809","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return controlList;

	}

	@Override
	public JakartaTSPortCostResultBean addRateControl(JakartaTSPortCostBean objTSPortCostBean) {

		JakartaTSPortCostResultBean rBean = new JakartaTSPortCostResultBean();
		int value = 0, value1 = 0;
		String rateControlCodeAutoIncrement = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String createdBy = objTSPortCostBean.getUserId();

			// float m20 = 0;
			// float m40 = 0;
			// float m45 = 0;
			// float m20aed = 0;
			// float m40aed = 0;
			// float m45aed = 0;
			//
			// float d20 = 0;
			// float d40 = 0;
			// float d45 = 0;
			// float d20aed = 0;
			// float d40aed = 0;
			// float d45aed = 0;
			//
			// float r20 = 0;
			// float r40 = 0;
			// float r20aed = 0;
			// float r40aed = 0;
			//
			// float oog20 = 0;
			// float oog40 = 0;
			// float oog20aed = 0;
			// float oog40aed = 0;
			//
			// float imco20 = 0;
			// float imco40 = 0;
			// float imco20aed = 0;
			// float imco40aed = 0;
			//
			// float flexi20 = 0;
			// float flexi40 = 0;
			// float flexi20aed = 0;
			// float flexi40aed = 0;
			//
			// float di20 = 0;
			// float di40 = 0;
			// float di20aed = 0;
			// float di40aed = 0;
			//
			// float mi20 = 0;
			// float mi40 = 0;
			// float mi20aed = 0;
			// float mi40aed = 0;

			String fromDate = objTSPortCostBean.getFromdate();
			String rateType = objTSPortCostBean.getRateType();
			String currency = objTSPortCostBean.getCurrency();
			double exrate = objTSPortCostBean.getExchangeRate();
			String stack = objTSPortCostBean.getStack();
			String shipment = objTSPortCostBean.getShipment();
			String mlo = objTSPortCostBean.getMlo();
			String payer = objTSPortCostBean.getPayer();

			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(fromDate);
			java.sql.Timestamp fromdate = new Timestamp(date.getTime());

			String toDate = objTSPortCostBean.getTodate();

			DateFormat formatter1;
			formatter1 = new SimpleDateFormat("dd/MM/yyyy");
			Date date1 = formatter1.parse(toDate);
			java.sql.Timestamp todate = new Timestamp(date1.getTime());

			rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(JakartaTSPortCostQueryUtil.getRateControlCodeAutoIncrement, String.class);
			objTSPortCostBean.setRateControlCode(rateControlCodeAutoIncrement);


			// if (objTSPortCostBean.getLratecontrol().size() > 0) {
			// List<JakartaTSPortCostBean> lTSPortCostBean =
			// objTSPortCostBean.getLratecontrol();
			//
			// for (int index = 0; index < lTSPortCostBean.size(); index++) {
			//
			//
			// if (lTSPortCostBean.get(index).getContainertypeId().equals("1"))
			// {
			// m20 = lTSPortCostBean.get(index).getRate();
			// m20aed = lTSPortCostBean.get(index).getRateaed();
			// } else if
			// (lTSPortCostBean.get(index).getContainertypeId().equals("2")) {
			// m40 = lTSPortCostBean.get(index).getRate();
			// m40aed = lTSPortCostBean.get(index).getRateaed();
			// } else if
			// (lTSPortCostBean.get(index).getContainertypeId().equals("3")) {
			// m45 = lTSPortCostBean.get(index).getRate();
			// m45aed = lTSPortCostBean.get(index).getRateaed();
			// }
			//
			//
			//
			// else if
			// (lTSPortCostBean.get(index).getContainertypeId().equals("4")) {
			// d20 = lTSPortCostBean.get(index).getRate();
			// d20aed = lTSPortCostBean.get(index).getRateaed();
			// } else if
			// (lTSPortCostBean.get(index).getContainertypeId().equals("5")) {
			// d40 = lTSPortCostBean.get(index).getRate();
			// d40aed = lTSPortCostBean.get(index).getRateaed();
			// } else if
			// (lTSPortCostBean.get(index).getContainertypeId().equals("6")) {
			// d45 = lTSPortCostBean.get(index).getRate();
			// d45aed = lTSPortCostBean.get(index).getRateaed();
			// }
			//
			// else if
			// (lTSPortCostBean.get(index).getContainertypeId().equals("7")) {
			// r20 = lTSPortCostBean.get(index).getRate();
			// r20aed = lTSPortCostBean.get(index).getRateaed();
			// } else if
			// (lTSPortCostBean.get(index).getContainertypeId().equals("8")) {
			// r40 = lTSPortCostBean.get(index).getRate();
			// r40aed = lTSPortCostBean.get(index).getRateaed();
			// }
			//
			// else if
			// (lTSPortCostBean.get(index).getContainertypeId().equals("9")) {
			// oog20 = lTSPortCostBean.get(index).getRate();
			// oog20aed = lTSPortCostBean.get(index).getRateaed();
			// } else if
			// (lTSPortCostBean.get(index).getContainertypeId().equals("10")) {
			// oog40 = lTSPortCostBean.get(index).getRate();
			// oog40aed = lTSPortCostBean.get(index).getRateaed();
			// }
			//
			//
			// else if
			// (lTSPortCostBean.get(index).getContainertypeId().equals("11")) {
			// imco20 = lTSPortCostBean.get(index).getRate();
			// imco20aed = lTSPortCostBean.get(index).getRateaed();
			// } else if
			// (lTSPortCostBean.get(index).getContainertypeId().equals("12")) {
			// imco40 = lTSPortCostBean.get(index).getRate();
			// imco40aed = lTSPortCostBean.get(index).getRateaed();
			// }
			//
			// else if
			// (lTSPortCostBean.get(index).getContainertypeId().equals("13")) {
			// flexi20 = lTSPortCostBean.get(index).getRate();
			// flexi20aed = lTSPortCostBean.get(index).getRateaed();
			// } else if
			// (lTSPortCostBean.get(index).getContainertypeId().equals("14")) {
			// flexi40 = lTSPortCostBean.get(index).getRate();
			// flexi40aed = lTSPortCostBean.get(index).getRateaed();
			// }
			//
			// else if
			// (lTSPortCostBean.get(index).getContainertypeId().equals("15")) {
			// di20 = lTSPortCostBean.get(index).getRate();
			// di20aed = lTSPortCostBean.get(index).getRateaed();
			// } else if
			// (lTSPortCostBean.get(index).getContainertypeId().equals("16")) {
			// di40 = lTSPortCostBean.get(index).getRate();
			// di40aed = lTSPortCostBean.get(index).getRateaed();
			// }
			//
			// else if
			// (lTSPortCostBean.get(index).getContainertypeId().equals("17")) {
			// mi20 = lTSPortCostBean.get(index).getRate();
			// mi20aed = lTSPortCostBean.get(index).getRateaed();
			// } else if
			// (lTSPortCostBean.get(index).getContainertypeId().equals("18")) {
			// mi40 = lTSPortCostBean.get(index).getRate();
			// mi40aed = lTSPortCostBean.get(index).getRateaed();
			// }
			//
			//
			// }
			//
			// objTSPortCostBean.setD20(Double.parseDouble(String.valueOf(d20)));
			// objTSPortCostBean.setD40(Double.parseDouble(String.valueOf(d40)));
			// objTSPortCostBean.setM20(Double.parseDouble(String.valueOf(m20)));
			// objTSPortCostBean.setM40(Double.parseDouble(String.valueOf(m40)));
			// objTSPortCostBean.setR20(Double.parseDouble(String.valueOf(r20)));
			// objTSPortCostBean.setR40(Double.parseDouble(String.valueOf(r40)));
			// //objTSPortCostBean.setImco20(Double.parseDouble(String.valueOf(imco20)));
			// //objTSPortCostBean.setImco40(Double.parseDouble(String.valueOf(imco40)));
			//
			// }

			if (rateType.equalsIgnoreCase("Both")) {

				int[] type1 = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
						Types.DOUBLE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
				Object[] param1 = new Object[] { rateControlCodeAutoIncrement, mlo, payer, objTSPortCostBean.getPol(), fromdate, todate, currency, "Load", createdBy, exrate, stack,
						shipment, objTSPortCostBean.getPortType() };

				value = jdbcTemplate.update(JakartaTSPortCostQueryUtil.sAddRateControl, param1, type1);
				insertCharges(objTSPortCostBean, rateControlCodeAutoIncrement);
				
				rBean.setQuotationNo(rateControlCodeAutoIncrement);

				rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(JakartaTSPortCostQueryUtil.getRateControlCodeAutoIncrement, String.class);
				

				int[] type2 = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
						Types.DOUBLE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
				Object[] param2 = new Object[] { rateControlCodeAutoIncrement, mlo, payer, objTSPortCostBean.getPol(), fromdate, todate, currency, "Discharge", createdBy, exrate,
						stack, shipment, objTSPortCostBean.getPortType() };

				value = jdbcTemplate.update(JakartaTSPortCostQueryUtil.sAddRateControl, param2, type2);
				insertCharges(objTSPortCostBean, rateControlCodeAutoIncrement);
				
				rBean.setQuotationNo(rBean.getQuotationNo()+","+rateControlCodeAutoIncrement);

			} else {

				int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
						Types.DOUBLE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
				Object[] params = new Object[] { rateControlCodeAutoIncrement, mlo, payer, objTSPortCostBean.getPol(), fromdate, todate, currency, rateType, createdBy, exrate,
						stack, shipment, objTSPortCostBean.getPortType() };

				value = jdbcTemplate.update(JakartaTSPortCostQueryUtil.sAddRateControl, params, types);
				insertCharges(objTSPortCostBean, rateControlCodeAutoIncrement);
				
				rBean.setQuotationNo(rateControlCodeAutoIncrement);

			}

			if (value != 0) {
				rBean.setSuccess(true);
			}

		} catch (Exception ae) {
			ae.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}

	private void insertCharges(JakartaTSPortCostBean objTSPortCostBean, String rateControlCodeAutoIncrement) {
		// TODO Auto-generated method stub
		String surchargeCode = "";
		String surName = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		int qppId = 1;
		try {
			for (int i = 0; i < objTSPortCostBean.getHandson().size(); i++) {
				QuotationChargesBean bean = new QuotationChargesBean();
				HashMap handMap = (HashMap) objTSPortCostBean.getHandson().get(i);

				surName = (String) handMap.get("Type");
				surchargeCode = findSurchargeCode(checkData(surName));

				if (!checkData(surName).isEmpty() && !checkData(surchargeCode).isEmpty()) {

					double quantityValue_M20 = checkDoubleData(String.valueOf(handMap.get("M20")).equals("NIL")?"-1":String.valueOf(handMap.get("M20")));
					double quantityValue_M40 = checkDoubleData(String.valueOf(handMap.get("M40")).equals("NIL")?"-1":String.valueOf(handMap.get("M40")));
					double quantityValue_M45 = checkDoubleData(String.valueOf(handMap.get("M45")).equals("NIL")?"-1":String.valueOf(handMap.get("M45")));
					double quantityValue_D20 = checkDoubleData(String.valueOf(handMap.get("D20")).equals("NIL")?"-1":String.valueOf(handMap.get("D20")));
					double quantityValue_D40 = checkDoubleData(String.valueOf(handMap.get("D40")).equals("NIL")?"-1":String.valueOf(handMap.get("D40")));
					double quantityValue_D45 = checkDoubleData(String.valueOf(handMap.get("D45")).equals("NIL")?"-1":String.valueOf(handMap.get("D45")));

					double quantityValue_OOG20 = 0.0;
					double quantityValue_OOG40 = 0.0;
					double quantityValue_R20 = 0.0;
					double quantityValue_R40 = 0.0;
					double quantityValue_RI20 = 0.0;
					double quantityValue_RI40 = 0.0;

					if ((quantityValue_M20 != 0.0) || (quantityValue_M40 != 0.0) || (quantityValue_M45 != 0.0) || (quantityValue_D20 != 0.0)
							|| (quantityValue_D40 != 0.0) || (quantityValue_D45 != 0.0) || (quantityValue_OOG20 != 0.0)
							|| (quantityValue_OOG40 != 0.0) || (quantityValue_R20 != 0.0) || (quantityValue_R40 != 0.0)
							|| (quantityValue_RI20 != 0.0) || (quantityValue_RI20 != 0.0)) {

						jdbcTemplate.update(JakartaTSPortCostQueryUtil.insertCharges, new Object[] { rateControlCodeAutoIncrement, qppId, surchargeCode,
								quantityValue_M20, quantityValue_M40, quantityValue_M45, quantityValue_D20, quantityValue_D40, quantityValue_D45,
								quantityValue_OOG20, quantityValue_OOG40, quantityValue_R20, quantityValue_R40, quantityValue_RI20,
								quantityValue_RI40, qppId });

					}

				}

			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	public double checkDoubleData(String value) {
		double val=0.0;
		try {
			val = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0.0 :Double.parseDouble(value);
		} catch (Exception e) {

			return val;
		}

		return val;
	}

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value =="null" || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}
	
	private String findSurchargeCode(String containerKey) {

		String surchargeCode = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(QuotationQueryUtil.findSurchargeCode, new Object[] { containerKey });

			for (Map row : rows) {
				surchargeCode = (String) row.get("sur_code");
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return surchargeCode;
	}
	
	@Override
	public JakartaTSPortCostResultBean updateRateControl(JakartaTSPortCostBean objTSPortCostBean) {

		JakartaTSPortCostResultBean rBean = new JakartaTSPortCostResultBean();
		int value = 0, value1 = 0;
		String rateControlCodeAutoIncrement = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String modifiedBy = objTSPortCostBean.getUserId();
			
//			float m20 = 0;
//			float m40 = 0;
//			float m45 = 0;
//			float m20aed = 0;
//			float m40aed = 0;
//			float m45aed = 0;
//			
//			float d20 = 0;
//			float d40 = 0;
//			float d45 = 0;
//			float d20aed = 0;
//			float d40aed = 0;
//			float d45aed = 0;
//						
//			float r20 = 0;
//			float r40 = 0;
//			float r20aed = 0;
//			float r40aed = 0;
//			
//			float oog20 = 0;
//			float oog40 = 0;
//			float oog20aed = 0;
//			float oog40aed = 0;
//			
//			float imco20 = 0;
//			float imco40 = 0;
//			float imco20aed = 0;
//			float imco40aed = 0;			
//			
//			float flexi20 = 0;
//			float flexi40 = 0;
//			float flexi20aed = 0;
//			float flexi40aed = 0;
//			
//			float di20 = 0;
//			float di40 = 0;
//			float di20aed = 0;
//			float di40aed = 0;
//			
//			float mi20 = 0;
//			float mi40 = 0;
//			float mi20aed = 0;
//			float mi40aed = 0;
		
			String fromDate = objTSPortCostBean.getFromdate();
			String rateType = objTSPortCostBean.getRateType();
			String currency = objTSPortCostBean.getCurrency();
			double exrate = objTSPortCostBean.getExchangeRate();
			String shipment = objTSPortCostBean.getShipment();
			String mlo = objTSPortCostBean.getMlo();
			String payer = objTSPortCostBean.getPayer();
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

//				if (objTSPortCostBean.getLratecontrol().size() > 0) {
//					
//					List<JakartaTSPortCostBean> lTSPortCostBean = objTSPortCostBean.getLratecontrol();
//
//					for (int index = 0; index < lTSPortCostBean.size(); index++) {
//
//						
//					if (lTSPortCostBean.get(index).getContainertypeId().equals("1")) {
//						m20 = lTSPortCostBean.get(index).getRate();
//						m20aed = lTSPortCostBean.get(index).getRateaed();
//					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("2")) {
//						m40 = lTSPortCostBean.get(index).getRate();
//						m40aed = lTSPortCostBean.get(index).getRateaed();
//					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("3")) {
//						m45 = lTSPortCostBean.get(index).getRate();
//						m45aed = lTSPortCostBean.get(index).getRateaed();
//					} 
//					
//					
//					
//					else if (lTSPortCostBean.get(index).getContainertypeId().equals("4")) {
//						d20 = lTSPortCostBean.get(index).getRate();
//						d20aed = lTSPortCostBean.get(index).getRateaed();
//					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("5")) {
//						d40 = lTSPortCostBean.get(index).getRate();
//						d40aed = lTSPortCostBean.get(index).getRateaed();
//					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("6")) {
//						d45 = lTSPortCostBean.get(index).getRate();
//						d45aed = lTSPortCostBean.get(index).getRateaed();
//					} 
//					
//					else if (lTSPortCostBean.get(index).getContainertypeId().equals("7")) {
//						r20 = lTSPortCostBean.get(index).getRate();
//						r20aed = lTSPortCostBean.get(index).getRateaed();
//					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("8")) {
//						r40 = lTSPortCostBean.get(index).getRate();
//						r40aed = lTSPortCostBean.get(index).getRateaed();
//					}
//					
//					else if (lTSPortCostBean.get(index).getContainertypeId().equals("9")) {
//						oog20 = lTSPortCostBean.get(index).getRate();
//						oog20aed = lTSPortCostBean.get(index).getRateaed();
//					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("10")) {
//						oog40 = lTSPortCostBean.get(index).getRate();
//						oog40aed = lTSPortCostBean.get(index).getRateaed();
//					}
//					
//					
//					else if (lTSPortCostBean.get(index).getContainertypeId().equals("11")) {
//						imco20 = lTSPortCostBean.get(index).getRate();
//						imco20aed = lTSPortCostBean.get(index).getRateaed();
//					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("12")) {
//						imco40 = lTSPortCostBean.get(index).getRate();
//						imco40aed = lTSPortCostBean.get(index).getRateaed();
//					}
//					
//					else if (lTSPortCostBean.get(index).getContainertypeId().equals("13")) {
//						flexi20 = lTSPortCostBean.get(index).getRate();
//						flexi20aed = lTSPortCostBean.get(index).getRateaed();
//					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("14")) {
//						flexi40 = lTSPortCostBean.get(index).getRate();
//						flexi40aed = lTSPortCostBean.get(index).getRateaed();
//					}
//					
//					else if (lTSPortCostBean.get(index).getContainertypeId().equals("15")) {
//						di20 = lTSPortCostBean.get(index).getRate();
//						di20aed = lTSPortCostBean.get(index).getRateaed();
//					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("16")) {
//						di40 = lTSPortCostBean.get(index).getRate();
//						di40aed = lTSPortCostBean.get(index).getRateaed();
//					}
//					
//					else if (lTSPortCostBean.get(index).getContainertypeId().equals("17")) {
//						mi20 = lTSPortCostBean.get(index).getRate();
//						mi20aed = lTSPortCostBean.get(index).getRateaed();
//					} else if (lTSPortCostBean.get(index).getContainertypeId().equals("18")) {
//						mi40 = lTSPortCostBean.get(index).getRate();
//						mi40aed = lTSPortCostBean.get(index).getRateaed();
//					}
//					
//						
//					}
//					
//					objTSPortCostBean.setD20(Double.parseDouble(String.valueOf(d20)));
//					objTSPortCostBean.setD40(Double.parseDouble(String.valueOf(d40)));
//					objTSPortCostBean.setM20(Double.parseDouble(String.valueOf(m20)));
//					objTSPortCostBean.setM40(Double.parseDouble(String.valueOf(m40)));
//					objTSPortCostBean.setR20(Double.parseDouble(String.valueOf(r20)));
//					objTSPortCostBean.setR40(Double.parseDouble(String.valueOf(r40)));
//					//objTSPortCostBean.setImco20(Double.parseDouble(String.valueOf(imco20)));
//					//objTSPortCostBean.setImco40(Double.parseDouble(String.valueOf(imco40)));
//					
//				}
			
				
				
			

		    int[] types = new int[] { Types.VARCHAR,Types.VARCHAR,Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR, 
		    		Types.VARCHAR,Types.DOUBLE,Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,Types.VARCHAR };
			Object[] params = new Object[] { mlo,payer,objTSPortCostBean.getPol(), fromdate, todate, currency, rateType, 
					modifiedBy,exrate,shipment,objTSPortCostBean.getPortType(),stack,objTSPortCostBean.getRateControlCode() };

			value = jdbcTemplate.update(JakartaTSPortCostQueryUtil.sUpdateRateControl, params, types);
			jdbcTemplate.update(JakartaTSPortCostQueryUtil.sDeleteRateControlCharges, objTSPortCostBean.getRateControlCode());
			insertCharges(objTSPortCostBean, objTSPortCostBean.getRateControlCode() );
			
			rBean.setQuotationNo(objTSPortCostBean.getRateControlCode());
			
						
			if (value != 0) {
				rBean.setSuccess(true);
		}

		} catch (Exception ae) {
			ae.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}

	@Override
	public JakartaTSPortCostBean getRateControlEditList(String rateControlCode) {

		JakartaTSPortCostBean objTSPortCostBean = new JakartaTSPortCostBean();
		List<JakartaTSPortCostBean> lRateControlList = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JakartaTSPortCostQueryUtil.sGetRateControlEditList, new Object[] { rateControlCode });

			for (Map row : rows) {
				
				JakartaTSPortCostBean bean = new JakartaTSPortCostBean();
				
				bean.setMlo(row.get("mlo").toString());
				bean.setMloName(row.get("mloName").toString());
				bean.setPayer(row.get("payer").toString());
				bean.setPayerName(row.get("payerName").toString());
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
				bean.setCreatedBy((String) (row.get("empname")));
				bean.setCreatedDt((String) (row.get("createddt")));

				ArrayList hanson = new ArrayList();
				
				try {
					String surname = "";
					HashMap map = new HashMap();

					List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(JakartaTSPortCostQueryUtil.GET_CHARGES_SUR,
							new Object[] { rateControlCode });
					for (Map rowss : rows1) {
						map = new HashMap();

						surname = (String) rowss.get("sur_name");
						map.put("Type", rowss.get("sur_name"));						
						map.put("M20", checkData((String) rowss.get("NIL_VAL")).equalsIgnoreCase("NIL") ?"NIL":rowss.get("M20"));
						map.put("M40", checkData((String) rowss.get("NIL_VAL")).equalsIgnoreCase("NIL") ?"NIL":rowss.get("M40"));
						map.put("M45", checkData((String) rowss.get("NIL_VAL")).equalsIgnoreCase("NIL") ?"NIL":rowss.get("M45"));
						map.put("D45", checkData((String) rowss.get("NIL_VAL")).equalsIgnoreCase("NIL") ?"NIL": rowss.get("D45"));
						map.put("D20", checkData((String) rowss.get("NIL_VAL")).equalsIgnoreCase("NIL") ?"NIL": rowss.get("D20"));
						map.put("D40", checkData((String) rowss.get("NIL_VAL")).equalsIgnoreCase("NIL") ?"NIL": rowss.get("D40"));

						hanson.add(map);
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
				bean.setHandson(hanson);
				lRateControlList.add(bean);
			}
			
			objTSPortCostBean.setFiles(fetchFileName(rateControlCode));
			objTSPortCostBean.setLratecontrol(lRateControlList);
		} catch (Exception ae) {
			ae.printStackTrace();
		}

		return objTSPortCostBean;

	}
	
	private List<JakartaTSPortCostBean> fetchFileName(String rateControlCode) {

		List<JakartaTSPortCostBean> quotCharges = new ArrayList<>();
		try {
			String filepath = ConfigurationProps.jakartaFilesPath+"/"+rateControlCode;
			  File folder = new File(filepath);
			  if(folder.listFiles()!=null){ 
			  for (File fileEntry : folder.listFiles()) {
			        if (fileEntry.isDirectory()) {
			           
			        } else {
			        	JakartaTSPortCostBean bean=new JakartaTSPortCostBean();
						bean.setFilename(fileEntry.getName());
						bean.setFilepath(filepath);
						bean.setRateControlCode(rateControlCode);
						bean.setCheckFlag(false);
						quotCharges.add(bean);
			           
			        }
			    }
		}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}

	@Override
	public boolean deleteRateControl(String rCode) {
		// TODO Auto-generated method stub
		boolean issucces = false;
		int value = 0, detailValue = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			JakartaTSPortCostBean oldTSPort = getRateControlEditList(rCode);
			value = jdbcTemplate.update(JakartaTSPortCostQueryUtil.sDeleteRateControlCharges, rCode);
				value = jdbcTemplate.update(JakartaTSPortCostQueryUtil.sDeleteRateControl, rCode);
				if (value != 0) {
					issucces = true;
					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();		
					UserLog userLog = userlogDao.userLogForDelete(oldTSPort, rCode, userDetails.getUserId());
					auditLogDao.auditLogForDelete(oldTSPort, userLog, null);
				}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return issucces;
	}

	@Override
	public List<Map<String, Object>> generateExcelExport() {
		// TODO Auto-generated method stub
		List<Map<String, Object>> rows = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		rows = jdbcTemplate.queryForList(JakartaTSPortCostQueryUtil.EXCEL_LIST, new Object[] { });
		return rows;
	}

	@Override
	public void insertFiles(String quotation, String originalFilename, String filepath) {
		// TODO Auto-generated method stub
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(JakartaTSPortCostQueryUtil.INSERT_FILES, new Object[] { quotation, originalFilename, filepath });

		}catch (Exception se) {
			se.printStackTrace();
		}	
	}

	@Override
	public List getDropDownValue() {
		List lQuotationBean = new ArrayList<QuotationBean>();
		try {
			HashMap<String, List<QuotationBean>> map = new HashMap<>();
			map.put("surchargeDefault", getSurchargeDefault());
			map.put("surcharge", getSurcharge());
			map.put("container", getContainer());
			lQuotationBean.add(map);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}

		return lQuotationBean;
	}
	
	public List getSurchargeDefault() {

		List lQuotationBean1 = new ArrayList();
		List lQuotationBean5 = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JakartaTSPortCostQueryUtil.getSurcharge);
			HashMap map = new HashMap();

			for (Map row : rows) {

				map = new HashMap();
				map.put("Type", row.get("sur_name"));
				map.put("D20", 0.0);
				map.put("D40", 0.0);
				map.put("D45", 0.0);

				map.put("M20", 0.0);
				map.put("M40", 0.0);
				map.put("M45", 0.0);
				map.put("nilvalues", "");
				lQuotationBean5.add(map);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
			e.printStackTrace();
		}
		return lQuotationBean5;
	}

	public List getContainer() {
		List lQuotationBean = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(QuotationQueryUtil.containerQuery);

			lQuotationBean.add("TYPE OF CHARGES");
			for (Map row : rows) {

				lQuotationBean.add(row.get("container_type"));

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lQuotationBean;
	}
	
	public List getSurcharge() {

		List lQuotationBean1 = new ArrayList();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JakartaTSPortCostQueryUtil.getSurcharge);
			HashMap map = new HashMap();

			for (Map row : rows) {
				lQuotationBean1.add(row.get("sur_name"));
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lQuotationBean1;
	}

}
