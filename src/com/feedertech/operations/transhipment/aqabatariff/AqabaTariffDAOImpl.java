package com.feedertech.operations.transhipment.aqabatariff;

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

@Repository
public class AqabaTariffDAOImpl implements AqabaTariffDAO {
	@Autowired
	DataSource dataSource;
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public boolean add(AqabaTariffBean objAqabaTariffBean) throws CustomException {

		boolean issucces = false;
		int value = 0, value1 = 0;
		String rateControlCodeAutoIncrement = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String createdBy = objAqabaTariffBean.getUserId();

			float d20 = 0;
			float d40 = 0;
			
			float DG20 = 0;
			float DG40 = 0;
		
			String fromDate = objAqabaTariffBean.getFromdate();
			String type = objAqabaTariffBean.getType();
			String currency = objAqabaTariffBean.getCurrency();
			String CusCategory = objAqabaTariffBean.getCusCategory();

			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(fromDate);
			java.sql.Timestamp fromdate = new Timestamp(date.getTime());

			String toDate = objAqabaTariffBean.getTodate();

			DateFormat formatter1;
			formatter1 = new SimpleDateFormat("dd/MM/yyyy");
			Date date1 = formatter1.parse(toDate);
			java.sql.Timestamp todate = new Timestamp(date1.getTime());

			rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(AqabaTariffQueryUtil.getAutoIncrement, String.class);
			objAqabaTariffBean.setRateControlCode(rateControlCodeAutoIncrement);
			
			//if (value != 0) {
				if (objAqabaTariffBean.getLratecontrol().size() > 0) {
					List<AqabaTariffBean> lAqabaTariffBean = objAqabaTariffBean.getLratecontrol();

					for (int index = 0; index < lAqabaTariffBean.size(); index++) {

						
					if (lAqabaTariffBean.get(index).getContainertypeId().equals("1")) {
						d20 = lAqabaTariffBean.get(index).getRate();
						
					} else if (lAqabaTariffBean.get(index).getContainertypeId().equals("2")) {
						d40 = lAqabaTariffBean.get(index).getRate();
						
					}
					
					else if (lAqabaTariffBean.get(index).getContainertypeId().equals("3")) {
						DG20 = lAqabaTariffBean.get(index).getRate();
						
					} else if (lAqabaTariffBean.get(index).getContainertypeId().equals("4")) {
						DG40 = lAqabaTariffBean.get(index).getRate();
						
					}
						
					}
					
				}
				int[] types = new int[] { Types.VARCHAR, Types.VARCHAR , Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,
			    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.VARCHAR};
				Object[] params = new Object[] { rateControlCodeAutoIncrement, objAqabaTariffBean.getPol() , fromdate, todate, currency, type,CusCategory,
						d20,d40,DG20,DG40,createdBy};

				value = jdbcTemplate.update(AqabaTariffQueryUtil.sAddaqabatariff, params, types);
				
			//}
				
//				if(containertypew.equalsIgnoreCase("Both")){
//					if(type.equalsIgnoreCase("Both")){
//
//					    int[] types = new int[] { Types.VARCHAR, Types.VARCHAR,Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,
//					    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
//					    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.VARCHAR};
//						Object[] params = new Object[] { rateControlCodeAutoIncrement, objAqabaTariffBean.getPol() ,objAqabaTariffBean.getPod(), fromdate, todate, currency, "Import","WITHOUT EMPTY",
//								m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,DI20,DI40,MI20,MI40, 
//								createdBy};
//
//						value = jdbcTemplate.update(AqabaTariffQueryUtil.sAddaqabatariff, params, types);
//						
//						rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(AqabaTariffQueryUtil.getAutoIncrement, String.class);
//						
//						int[] types1 = new int[] { Types.VARCHAR, Types.VARCHAR,Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,
//					    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
//					    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.VARCHAR};
//						Object[] params1 = new Object[] { rateControlCodeAutoIncrement, objAqabaTariffBean.getPol() ,objAqabaTariffBean.getPod(), fromdate, todate, currency, "Export","WITH EMPTY",
//								m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,DI20,DI40,MI20,MI40, 
//								createdBy};
//
//						value = jdbcTemplate.update(AqabaTariffQueryUtil.sAddaqabatariff, params1, types1);
//						
//						rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(AqabaTariffQueryUtil.getAutoIncrement, String.class);
//
//		    int[] types11 = new int[] { Types.VARCHAR, Types.VARCHAR,Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,
//		    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
//		    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.VARCHAR};
//			Object[] params11 = new Object[] { rateControlCodeAutoIncrement, objAqabaTariffBean.getPol() ,objAqabaTariffBean.getPod(), fromdate, todate, currency, "Import","WITHOUT EMPTY",
//					m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,DI20,DI40,MI20,MI40, 
//					createdBy};
//
//			value = jdbcTemplate.update(AqabaTariffQueryUtil.sAddaqabatariff, params11, types11);
//			
//			rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(AqabaTariffQueryUtil.getAutoIncrement, String.class);
//			
//			int[] types111 = new int[] { Types.VARCHAR, Types.VARCHAR,Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,
//		    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
//		    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.VARCHAR};
//			Object[] params111 = new Object[] { rateControlCodeAutoIncrement, objAqabaTariffBean.getPol() ,objAqabaTariffBean.getPod(), fromdate, todate, currency, "Export","WITH EMPTY",
//					m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,DI20,DI40,MI20,MI40, 
//					createdBy};
//
//			value = jdbcTemplate.update(AqabaTariffQueryUtil.sAddaqabatariff, params111, types111);
//			}
//					else if(type.equalsIgnoreCase("Import")) {
//				rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(AqabaTariffQueryUtil.getAutoIncrement, String.class);
//
//			    int[] types11 = new int[] { Types.VARCHAR, Types.VARCHAR,Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,
//			    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
//			    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.VARCHAR};
//				Object[] params11 = new Object[] { rateControlCodeAutoIncrement, objAqabaTariffBean.getPol() ,objAqabaTariffBean.getPod(), fromdate, todate, currency, type,"WITHOUT EMPTY",
//						m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,DI20,DI40,MI20,MI40, 
//						createdBy};
//
//				value = jdbcTemplate.update(AqabaTariffQueryUtil.sAddaqabatariff, params11, types11);
//				
//				rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(AqabaTariffQueryUtil.getAutoIncrement, String.class);
//				
//				int[] types111 = new int[] { Types.VARCHAR, Types.VARCHAR,Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,
//			    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
//			    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.VARCHAR};
//				Object[] params111 = new Object[] { rateControlCodeAutoIncrement, objAqabaTariffBean.getPol() ,objAqabaTariffBean.getPod(), fromdate, todate, currency, type,"WITH EMPTY",
//						m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,DI20,DI40,MI20,MI40, 
//						createdBy};
//
//				value = jdbcTemplate.update(AqabaTariffQueryUtil.sAddaqabatariff, params111, types111);
//				}
//					else if(type.equalsIgnoreCase("Export")) {
//						
//						rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(AqabaTariffQueryUtil.getAutoIncrement, String.class);
//
//					    int[] types11 = new int[] { Types.VARCHAR, Types.VARCHAR,Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,
//					    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
//					    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.VARCHAR};
//						Object[] params11 = new Object[] { rateControlCodeAutoIncrement, objAqabaTariffBean.getPol() ,objAqabaTariffBean.getPod(), fromdate, todate, currency, type,"WITHOUT EMPTY",
//								m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,DI20,DI40,MI20,MI40, 
//								createdBy};
//
//						value = jdbcTemplate.update(AqabaTariffQueryUtil.sAddaqabatariff, params11, types11);
//						
//						rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(AqabaTariffQueryUtil.getAutoIncrement, String.class);
//						
//						int[] types111 = new int[] { Types.VARCHAR, Types.VARCHAR,Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,
//					    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
//					    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.VARCHAR};
//						Object[] params111 = new Object[] { rateControlCodeAutoIncrement, objAqabaTariffBean.getPol() ,objAqabaTariffBean.getPod(), fromdate, todate, currency, type,"WITH EMPTY",
//								m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,DI20,DI40,MI20,MI40, 
//								createdBy};
//
//						value = jdbcTemplate.update(AqabaTariffQueryUtil.sAddaqabatariff, params111, types111);
//					}
//				}else if (containertypew.equalsIgnoreCase("WITHOUT EMPTY")){
//					
//					if(type.equalsIgnoreCase("Both")) {
//						
//						rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(AqabaTariffQueryUtil.getAutoIncrement, String.class);
//						
//						 int[] types = new int[] { Types.VARCHAR, Types.VARCHAR,Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,
//						    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
//						    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.VARCHAR};
//							Object[] params = new Object[] { rateControlCodeAutoIncrement, objAqabaTariffBean.getPol() ,objAqabaTariffBean.getPod(), fromdate, todate, currency, "Import",containertypew,
//									m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,DI20,DI40,MI20,MI40, 
//									createdBy};
//
//							value = jdbcTemplate.update(AqabaTariffQueryUtil.sAddaqabatariff, params, types);
//							
//							rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(AqabaTariffQueryUtil.getAutoIncrement, String.class);
//							
//							int[] types1 = new int[] { Types.VARCHAR, Types.VARCHAR,Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,
//						    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
//						    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.VARCHAR};
//							Object[] params1 = new Object[] { rateControlCodeAutoIncrement, objAqabaTariffBean.getPol() ,objAqabaTariffBean.getPod(), fromdate, todate, currency, "Export",containertypew,
//									m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,DI20,DI40,MI20,MI40, 
//									createdBy};
//
//							value = jdbcTemplate.update(AqabaTariffQueryUtil.sAddaqabatariff, params1, types1);
//					}
//					else if(type.equalsIgnoreCase("Import")) {
//						rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(AqabaTariffQueryUtil.getAutoIncrement, String.class);
//						
//						 int[] types = new int[] { Types.VARCHAR, Types.VARCHAR,Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,
//						    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
//						    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.VARCHAR};
//							Object[] params = new Object[] { rateControlCodeAutoIncrement, objAqabaTariffBean.getPol() ,objAqabaTariffBean.getPod(), fromdate, todate, currency, "Import",containertypew,
//									m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,DI20,DI40,MI20,MI40, 
//									createdBy};
//
//							value = jdbcTemplate.update(AqabaTariffQueryUtil.sAddaqabatariff, params, types);
//						
//					}
//					else if(type.equalsIgnoreCase("Export")) {
//						rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(AqabaTariffQueryUtil.getAutoIncrement, String.class);
//						
//						 int[] types = new int[] { Types.VARCHAR, Types.VARCHAR,Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,
//						    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
//						    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.VARCHAR};
//							Object[] params = new Object[] { rateControlCodeAutoIncrement, objAqabaTariffBean.getPol() ,objAqabaTariffBean.getPod(), fromdate, todate, currency, "Export",containertypew,
//									m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,DI20,DI40,MI20,MI40, 
//									createdBy};
//
//							value = jdbcTemplate.update(AqabaTariffQueryUtil.sAddaqabatariff, params, types);
//						
//					}
//					
//				} else if (containertypew.equalsIgnoreCase("WITH EMPTY")){
//					if(type.equalsIgnoreCase("Both")) {
//						
//						rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(AqabaTariffQueryUtil.getAutoIncrement, String.class);
//						
//						 int[] types = new int[] { Types.VARCHAR, Types.VARCHAR,Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,
//						    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
//						    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.VARCHAR};
//							Object[] params = new Object[] { rateControlCodeAutoIncrement, objAqabaTariffBean.getPol() ,objAqabaTariffBean.getPod(), fromdate, todate, currency, "Import",containertypew,
//									m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,DI20,DI40,MI20,MI40, 
//									createdBy};
//
//							value = jdbcTemplate.update(AqabaTariffQueryUtil.sAddaqabatariff, params, types);
//							
//							rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(AqabaTariffQueryUtil.getAutoIncrement, String.class);
//							
//							int[] types1 = new int[] { Types.VARCHAR, Types.VARCHAR,Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,
//						    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
//						    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.VARCHAR};
//							Object[] params1 = new Object[] { rateControlCodeAutoIncrement, objAqabaTariffBean.getPol() ,objAqabaTariffBean.getPod(), fromdate, todate, currency, "Export",containertypew,
//									m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,DI20,DI40,MI20,MI40, 
//									createdBy};
//
//							value = jdbcTemplate.update(AqabaTariffQueryUtil.sAddaqabatariff, params1, types1);
//					}
//					else if(type.equalsIgnoreCase("Import")) {
//						rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(AqabaTariffQueryUtil.getAutoIncrement, String.class);
//						
//						 int[] types = new int[] { Types.VARCHAR, Types.VARCHAR,Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,
//						    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
//						    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.VARCHAR};
//							Object[] params = new Object[] { rateControlCodeAutoIncrement, objAqabaTariffBean.getPol() ,objAqabaTariffBean.getPod(), fromdate, todate, currency, "Import",containertypew,
//									m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,DI20,DI40,MI20,MI40, 
//									createdBy};
//
//							value = jdbcTemplate.update(AqabaTariffQueryUtil.sAddaqabatariff, params, types);
//						
//					}
//					else if(type.equalsIgnoreCase("Export")) {
//						rateControlCodeAutoIncrement = jdbcTemplate.queryForObject(AqabaTariffQueryUtil.getAutoIncrement, String.class);
//						
//						 int[] types = new int[] { Types.VARCHAR, Types.VARCHAR,Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,
//						    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,
//						    		Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.DOUBLE,Types.VARCHAR};
//							Object[] params = new Object[] { rateControlCodeAutoIncrement, objAqabaTariffBean.getPol() ,objAqabaTariffBean.getPod(), fromdate, todate, currency, "Export",containertypew,
//									m20,m40,m45,d20,d40,d45, r20,r40,oog20,oog40, imco20,imco40,flexi20,flexi40,DI20,DI40,MI20,MI40, 
//									createdBy};
//
//							value = jdbcTemplate.update(AqabaTariffQueryUtil.sAddaqabatariff, params, types);
//						
//					}
//					
//				}
				
				
			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			   // UserLog userLog = userlogDao.userLogForInsert(objOtherPortCostBean, rateControlCodeAutoIncrement, userDetails.getUserId());
			   // auditLogDao.auditLogForInsert(objOtherPortCostBean, userLog, null);	
		}

		} catch (Exception e) {

			throw new CustomException();
		}
		return issucces;
	}

	@Override
	public AqabaTariffBean getTaxEditList(String rateControlCode) {

		AqabaTariffBean objAqabaTariffBean = new AqabaTariffBean();
		List<AqabaTariffBean> lRateControlList = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(AqabaTariffQueryUtil.sGetEditList, new Object[] { rateControlCode });

			for (Map row : rows) {
				AqabaTariffBean bean = new AqabaTariffBean();
				bean.setFromdate((String) (row.get("fromdate")));
				bean.setTodate((String) (row.get("todate")));
				bean.setPol((String) (row.get("pol")));
				bean.setRateControlCode((String) (row.get("rateControlCode")));
				bean.setCurrency((String) (row.get("currency")));
				bean.setType((String) (row.get("type")));
				bean.setCusCategory((String) (row.get("CusCategory")));

				ArrayList detailList = new ArrayList();
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(AqabaTariffQueryUtil.GetContainerTypeList);

				for (Map rows2 : rows1) {
					AqabaTariffBean objBean = new AqabaTariffBean();

					String rt = row.get(rows2.get("CONTAINERTYPE")).toString();
					String id = rows2.get("CONTAINERTYPEID").toString();
					String name = rows2.get("CONTAINERTYPE").toString();

					objBean.setRate(Float.parseFloat(rt));
					objBean.setContainertypeId(id);
					objBean.setContainertype(name);

					detailList.add(objBean);
				}

				bean.setLratecontrol(detailList);
				lRateControlList.add(bean);
			}

			objAqabaTariffBean.setLratecontrol(lRateControlList);
		} catch (Exception ae) {
			ae.printStackTrace();

		}

		return objAqabaTariffBean;

	}

	@Override
	public List<AqabaTariffBean> getList(int limit, int offset) {
		ArrayList<AqabaTariffBean> controlList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(AqabaTariffQueryUtil.sGetList);

			for (Map row : rows) {
				AqabaTariffBean bean = new AqabaTariffBean();
				bean.setFromdate((String) (row.get("fromdate")));
				bean.setTodate((String) (row.get("todate")));
				bean.setPol((String) (row.get("pol")));
				bean.setRateControlCode((String) (row.get("rateControlCode")));
				bean.setCurrency((String) (row.get("currency")));
				bean.setCusCategory((String) (row.get("CusCategory")));
				bean.setType((String) (row.get("type")));

				ArrayList detailList = new ArrayList();
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(AqabaTariffQueryUtil.GetContainerTypeList);
				for (Map rows2 : rows1) {
					// detailList.add((rows2.get("ceilrate")));
					detailList.add((row.get(rows2.get("CONTAINERTYPE"))));
				}

				/*
				 * List<Map<String, Object>> rows2 =
				 * jdbcTemplate.queryForList(OtherPortCostQueryUtil.
				 * GetContainerTypeList); for (Map rows3: rows2) {
				 * detailList.add((row.get(rows3.get("containertype")+"_AED")));
				 * }
				 */

				bean.setLratecontrol(detailList);
				controlList.add(bean);
			}
			
			auditLogDao.auditLogForInsertList(new Object(), "F3764", "", "LIST");

		} catch (Exception ae) {
			ae.printStackTrace();
		}

		return controlList;

	}

	@Override
	public boolean update(AqabaTariffBean objAqabaTariffBean) {

		boolean issucces = false;
		int value = 0, value1 = 0;
		String rateControlCodeAutoIncrement = "";
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String modifiedBy = objAqabaTariffBean.getUserId();

			float d20 = 0;
			float d40 = 0;
			
			float DG20 = 0;
			float DG40 = 0;

			String fromDate = objAqabaTariffBean.getFromdate();
			String type = objAqabaTariffBean.getType();
			String currency = objAqabaTariffBean.getCurrency();
			String CusCategory = objAqabaTariffBean.getCusCategory();

			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(fromDate);
			java.sql.Timestamp fromdate = new Timestamp(date.getTime());

			String toDate = objAqabaTariffBean.getTodate();

			DateFormat formatter1;
			formatter1 = new SimpleDateFormat("dd/MM/yyyy");
			Date date1 = formatter1.parse(toDate);
			java.sql.Timestamp todate = new Timestamp(date1.getTime());

			/*
			 * rateControlCodeAutoIncrement =
			 * jdbcTemplate.queryForObject(OtherPortCostQueryUtil.
			 * getRateControlCodeAutoIncrement, String.class);
			 * objOtherPortCostBean.setRateControlCode(
			 * rateControlCodeAutoIncrement);
			 */

			
			//if (objAqabaTariffBean.getLratecontrol().size() > 0) {
			
			if (objAqabaTariffBean.getLratecontrol().size() > 0) {
				List<AqabaTariffBean> lAqabaTariffBean = objAqabaTariffBean.getLratecontrol();

				for (int index = 0; index < lAqabaTariffBean.size(); index++) {

					if (lAqabaTariffBean.get(index).getContainertypeId().equals("1")) {
						d20 = lAqabaTariffBean.get(index).getRate();
						
					} else if (lAqabaTariffBean.get(index).getContainertypeId().equals("2")) {
						d40 = lAqabaTariffBean.get(index).getRate();
						
					}
					
					else if (lAqabaTariffBean.get(index).getContainertypeId().equals("3")) {
						DG20 = lAqabaTariffBean.get(index).getRate();
						
					} else if (lAqabaTariffBean.get(index).getContainertypeId().equals("4")) {
						DG40 = lAqabaTariffBean.get(index).getRate();
						
					}

				}

			}

			int[] types = new int[] { Types.VARCHAR, Types.DATE, Types.DATE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.DOUBLE, Types.DOUBLE, Types.DOUBLE,
					Types.DOUBLE, Types.VARCHAR, Types.VARCHAR };
			Object[] params = new Object[] { objAqabaTariffBean.getPol(), fromdate, todate, currency, type, CusCategory,d20, d40,DG20, DG40, modifiedBy, objAqabaTariffBean.getRateControlCode() };

			value = jdbcTemplate.update(AqabaTariffQueryUtil.sUpdate, params, types);

			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				// UserLog userLog =
				// userlogDao.userLogForInsert(objOtherPortCostBean,
				// rateControlCodeAutoIncrement, userDetails.getUserId());
				// auditLogDao.auditLogForInsert(objOtherPortCostBean, userLog,
				// null);
			}

		} catch (Exception ae) {
			ae.printStackTrace();
		}
		return issucces;
	}

	@Override
	public boolean delete(String rCode) {

		boolean issucces = false;
		int value = 0, detailValue = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			AqabaTariffBean oldTSPort = getTaxEditList(rCode);
			value = jdbcTemplate.update(AqabaTariffQueryUtil.sDelete, rCode);
			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForDelete(oldTSPort, rCode, userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldTSPort, userLog, null);

			}

		} catch (Exception ae) {
			ae.printStackTrace();
		}
		return issucces;
	}

	@Override
	public List getContainerTypeList() throws Exception {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<AqabaTariffBean> containerTypeList = jdbcTemplate.query(AqabaTariffQueryUtil.GetContainerTypeList, new BeanPropertyRowMapper<>(AqabaTariffBean.class));
			System.out.println("List Size" + containerTypeList);
			return containerTypeList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

}
