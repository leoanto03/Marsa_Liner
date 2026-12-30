package com.feedertech.master.thcatuqr;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.sql.DataSource;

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
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.estimates.EstimatesQueryUtil;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsQueryUtil;

@Repository
public class ThcAtUqrDAOImpl implements ThcAtUqrDAO {

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	//private final static Logger LOGGER = LoggerFactory.getLogger(ThcAtUqrDAOImpl.class);

	@Override
	public List<ThcAtUqrBean> viewData(int limit, int offset) throws Exception {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<ThcAtUqrBean> lThcAtUqrBean = jdbcTemplate.query(ThcAtUqrQueryUtil.VIEW_DATA, new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
			auditLogDao.auditLogForInsertList(new Object(), "F3488", "", "LIST");
			return lThcAtUqrBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}

	@Override
	public boolean add(ThcAtUqrBean listbean, String userId) throws Exception {
		boolean isSuccess = false;
		ThcAtUqrResultBean ObjBean = new ThcAtUqrResultBean();

		try {
			int generateid = 1;
			int oldrecord = 0;
			String rateType = listbean.getRateTypeNew();
			generateid = jdbcTemplate.queryForObject(ThcAtUqrQueryUtil.SELECT_ID,Integer.class);
			jdbcTemplate.update(ThcAtUqrQueryUtil.PREVIOUS_ID_UPDATE, new Object[] { listbean.getValidFrom(), listbean.getCustomer(), listbean.getPort(), rateType });
			oldrecord = jdbcTemplate.queryForObject(ThcAtUqrQueryUtil.GENERATE_OLD_ID, new Object[] { listbean.getCustomer(), listbean.getPort() }, Integer.class);
			
			String cust[] = listbean.getCustomer().split(",");
			for (int i = 0; i < cust.length; i++) {

				if (rateType.equalsIgnoreCase("Both")) {

					jdbcTemplate.update(ThcAtUqrQueryUtil.INSERT,
							new Object[] { generateid, cust[i], listbean.getPort(), listbean.getM20(), listbean.getM40(), listbean.getM45(), listbean.getD20(), listbean.getD40(),
									listbean.getD45(), listbean.getDh40(), listbean.getMh40(), listbean.getR20(), listbean.getR40(), listbean.getImco20(), listbean.getImco40(),
									listbean.getOog20(), listbean.getOog40(), userId, listbean.getCurrency(), listbean.getShipment(), listbean.getRi20(), listbean.getRi40(),
									listbean.getDi20(), listbean.getDi40(), listbean.getMi20(), listbean.getMi40(), listbean.getRh40(), listbean.getGeneralMertic(),
									listbean.getValidFrom(), listbean.getStevedore(), listbean.getOogi20(), listbean.getOogi40(), listbean.getFlexi20(), listbean.getFlexi40(),
									"Load" });

					generateid++;

					jdbcTemplate.update(ThcAtUqrQueryUtil.INSERT,
							new Object[] { generateid, cust[i], listbean.getPort(), listbean.getM20(), listbean.getM40(), listbean.getM45(), listbean.getD20(), listbean.getD40(),
									listbean.getD45(), listbean.getDh40(), listbean.getMh40(), listbean.getR20(), listbean.getR40(), listbean.getImco20(), listbean.getImco40(),
									listbean.getOog20(), listbean.getOog40(), userId, listbean.getCurrency(), listbean.getShipment(), listbean.getRi20(), listbean.getRi40(),
									listbean.getDi20(), listbean.getDi40(), listbean.getMi20(), listbean.getMi40(), listbean.getRh40(), listbean.getGeneralMertic(),
									listbean.getValidFrom(), listbean.getStevedore(), listbean.getOogi20(), listbean.getOogi40(), listbean.getFlexi20(), listbean.getFlexi40(),
									"Discharge" });

					generateid++;

				} else {

					jdbcTemplate.update(ThcAtUqrQueryUtil.INSERT,
							new Object[] { generateid, cust[i], listbean.getPort(), listbean.getM20(), listbean.getM40(), listbean.getM45(), listbean.getD20(), listbean.getD40(),
									listbean.getD45(), listbean.getDh40(), listbean.getMh40(), listbean.getR20(), listbean.getR40(), listbean.getImco20(), listbean.getImco40(),
									listbean.getOog20(), listbean.getOog40(), userId, listbean.getCurrency(), listbean.getShipment(), listbean.getRi20(), listbean.getRi40(),
									listbean.getDi20(), listbean.getDi40(), listbean.getMi20(), listbean.getMi40(), listbean.getRh40(), listbean.getGeneralMertic(),
									listbean.getValidFrom(), listbean.getStevedore(), listbean.getOogi20(), listbean.getOogi40(), listbean.getFlexi20(), listbean.getFlexi40(),
									rateType });

					generateid++;

				}

				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForInsert(listbean, cust[i], userDetails.getUserId());
				auditLogDao.auditLogForInsert(listbean, userLog, null);
			}

			isSuccess = true;

		} catch (Exception ex) {

			ex.printStackTrace();
		}
		return isSuccess;
	}

	public double checkDoubleData(String value) {
		double v = 0;
		try {
			v = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0 : Double.parseDouble(value);
		} catch (Exception e) {

			return 0;
		}

		return v;
	}

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	@Override
	public boolean update(ThcAtUqrBean listbean, String userId) {
		boolean isSuccess = false;
		ThcAtUqrResultBean ObjBean = new ThcAtUqrResultBean();
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			ThcAtUqrBean oldBean = new ThcAtUqrBean();
			List<ThcAtUqrBean> lThcAtUqrBean = jdbcTemplate.query(ThcAtUqrQueryUtil.EDIT, new Object[] { Integer.parseInt(listbean.getId()) },
					new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
			if (lThcAtUqrBean.size() > 0) {
				oldBean = lThcAtUqrBean.get(0);
			}

			jdbcTemplate.update(ThcAtUqrQueryUtil.UPDATE,
					new Object[] { listbean.getM20(), listbean.getM40(), listbean.getM45(), listbean.getD20(), listbean.getD40(), listbean.getD45(), listbean.getDh40(),
							listbean.getMh40(), listbean.getR20(), listbean.getR40(), listbean.getImco20(), listbean.getImco40(), listbean.getOog20(), listbean.getOog40(), userId,
							listbean.getCurrency(), listbean.getShipment(), listbean.getRi20(), listbean.getRi40(), listbean.getDi20(), listbean.getDi40(), listbean.getMi20(),
							listbean.getMi40(), listbean.getRh40(),listbean.getGeneralMertic(),listbean.getValidFrom(),listbean.getStevedore(),listbean.getOogi20(),listbean.getOogi40(), listbean.getCustomer(), listbean.getPort(),
							listbean.getFlexi20(),listbean.getFlexi40()});

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForUpdate(oldBean, listbean, listbean.getCustomer(), userDetails.getUserId());
			auditLogDao.auditLogForUpdate(oldBean, listbean, userLog, null);

			isSuccess = true;

		} catch (Exception ex) {

			ex.printStackTrace();
			isSuccess = false;
		}
		return isSuccess;
	}

	@Override
	public boolean delete(String id) {
		boolean isDeleted = false;

		try {
			ThcAtUqrBean bean = new ThcAtUqrBean();
			List<ThcAtUqrBean> lThcAtUqrBean = jdbcTemplate.query(ThcAtUqrQueryUtil.EDIT, new Object[] { Integer.parseInt(id) }, new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
			if (lThcAtUqrBean.size() > 0) {
				bean = lThcAtUqrBean.get(0);
			}
			jdbcTemplate.update(ThcAtUqrQueryUtil.DELETE, new Object[] { Integer.parseInt(id) });

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForDelete(bean, bean.getCustomer(), userDetails.getUserId());
			auditLogDao.auditLogForDelete(bean, userLog, null);
			isDeleted = true;
		} catch (Exception e) {
			e.printStackTrace();

		}
		return isDeleted;
	}

	@Override
	public List<Map<String, Object>> getvoyagePort(String voyage) {
		List<Map<String, Object>> rows = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			rows = jdbcTemplate.queryForList(ThcAtUqrQueryUtil.GET_VOYAGE_PORTS, new Object[] { voyage });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getonHireFoValues", e);
		}
		return rows;
	}
	@Override
	public List<ThcAtUqrBean> getvoyagePort1(String voyage) {

		List<ThcAtUqrBean> rows = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			rows = jdbcTemplate.query(ThcAtUqrQueryUtil.GET_VOYAGE_PORTS, new Object[] { voyage },new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getonHireFoValues", e);
		}
		return rows;
	}
	@Override
	public List<ThcAtUqrBean>  getThcCost1(String portseq, String voyage, String port) {
		List<ThcAtUqrBean> rows = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			/*if(!port.contains("PSA") && !port.contains("CNTAO") && !port.contains("CNSHA") && !port.contains("CNNSA") && !port.contains("CNNGB") && !port.contains("CNDCB") && !port.contains("CNXMN")
					&& !port.contains("CNSHK")){*/
			
			String getValidPortList = jdbcTemplate.queryForObject(ThcAtUqrQueryUtil.GET_VALID_THC_OTHER_PORT_LIST,
					String.class);
			// Checking if the extracted port exists in the validPortList
			boolean statusCheck = getValidPortList.contains(port);
			
			
//			if(!port.contains("CNTAO") && !port.contains("CNSHA") && !port.contains("CNNSA") && !port.contains("CNNGB") && !port.contains("CNDCB") && !port.contains("CNXMN")
//					&& !port.contains("CNSHK") && !port.contains("THLCH")){
		
		if (!statusCheck) {
				
					rows = jdbcTemplate.query(ThcAtUqrQueryUtil.GET_THC_AT_UQR_COST1, new Object[] { voyage, port, portseq },new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
				
			
			System.out.println(rows);
			}else if(statusCheck){
				
				if (port.contains("CNNGB")) {

					rows = jdbcTemplate.query(DisbursementAccountingQueryUtil.Terminal_Stevedore_CNNGB_breakup_VPA,
							new BeanPropertyRowMapper<>(ThcAtUqrBean.class), voyage, portseq, voyage, portseq, voyage, port, portseq, voyage, portseq, voyage,
							portseq, voyage, port, portseq);

				}else if (port.contains("CNSHK")) {

					rows = jdbcTemplate.query(DisbursementAccountingQueryUtil.Terminal_Stevedore_CNSHK_VPA_breakup,
							new BeanPropertyRowMapper<>(ThcAtUqrBean.class), voyage, portseq, voyage, portseq, voyage, port, portseq, voyage, voyage, portseq, voyage,
							portseq, voyage, port, portseq, voyage);

				}else if (port.contains("THLCH")) {

					rows = jdbcTemplate.query(DisbursementAccountingQueryUtil.Terminal_Stevedore_THLCH_VPA_breakup,
							new BeanPropertyRowMapper<>(ThcAtUqrBean.class), port, voyage, port, portseq, voyage, port, portseq, voyage, port, portseq,
							port, voyage, port, portseq,voyage, port, portseq);

				}else {

					rows = jdbcTemplate.query(DisbursementAccountingQueryUtil.Terminal_Stevedore_VPA_breakup,
							new BeanPropertyRowMapper<>(ThcAtUqrBean.class), port, voyage, port, portseq, voyage, port, portseq, voyage, port, portseq,
							port, voyage, port, portseq,voyage, port, portseq);

				}
				
				/*rows = jdbcTemplate.query(ThcAtUqrQueryUtil.Terminal_Stevedore_breakup, new Object[] { port, voyage, port, portseq, voyage, port, portseq, voyage,
						port, voyage, port, portseq,voyage, port, portseq, port, voyage, portseq, port, voyage, portseq},new BeanPropertyRowMapper<>(ThcAtUqrBean.class));*/
			}
			else
			{
				rows = jdbcTemplate.query(ThcAtUqrQueryUtil.GET_THC_AT_UQR_COST_PSA_PHC1, new Object[] { voyage, port, portseq },new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
				
				System.out.println(rows);
			}
		} catch (Exception e) {
			//LOGGER.error("Error in getonHireFoValues", e);
			e.printStackTrace();
			
		}
		return rows;
	
	}
	@Override
	public List<Map<String, Object>> getThcCost(String portseq, String voyage, String port) {
		List<Map<String, Object>> rows = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			/*if(!"PSA".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(port))){*/
					rows = jdbcTemplate.queryForList(ThcAtUqrQueryUtil.GET_THC_AT_UQR_COST, new Object[] { voyage, port, portseq });
				
			
			System.out.println(rows);
			/*}
			else
			{
				int count = jdbcTemplate.queryForObject("select count(*) from (select distinct pol_code, pol_seq,voyage_no from outbound_tans_local_dtl union select distinct pol_code, pol_seq ,voyage_no from inbound_tans_local_dtl)t where voyage_no in ('"+voyage+"') and pol_code in ('"+port+"') and pol_seq in ('"+portseq+"')", new Object[]{}, Integer.class);
				if(count > 0){
					rows = jdbcTemplate.queryForList(ThcAtUqrQueryUtil.GET_THC_AT_UQR_COST_PSA, new Object[] { voyage, port, portseq });
				}
				else{
					rows = jdbcTemplate.queryForList(ThcAtUqrQueryUtil.GET_THC_AT_UQR_COST_PSA_PHC, new Object[] { voyage, port, portseq });
				}
				System.out.println(rows);
			}*/

		} catch (Exception e) {
			//LOGGER.error("Error in getonHireFoValues", e);
		}
		return rows;
	}
	
	@Override
	public List<Map<String, Object>> getThcCostTWF(String portseq, String voyage, String port) {
		List<Map<String, Object>> rows = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			/*if(!"PSA".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(port))){*/
					rows = jdbcTemplate.queryForList(ThcAtUqrQueryUtil.GET_THC_AT_UQR_COST_TWF, new Object[] { voyage, port, portseq });
				
			
			System.out.println(rows);
			/*}
			else
			{
				int count = jdbcTemplate.queryForObject("select count(*) from (select distinct pol_code, pol_seq,voyage_no from outbound_tans_local_dtl union select distinct pol_code, pol_seq ,voyage_no from inbound_tans_local_dtl)t where voyage_no in ('"+voyage+"') and pol_code in ('"+port+"') and pol_seq in ('"+portseq+"')", new Object[]{}, Integer.class);
				if(count > 0){
					rows = jdbcTemplate.queryForList(ThcAtUqrQueryUtil.GET_THC_AT_UQR_COST_PSA, new Object[] { voyage, port, portseq });
				}
				else{
					rows = jdbcTemplate.queryForList(ThcAtUqrQueryUtil.GET_THC_AT_UQR_COST_PSA_PHC, new Object[] { voyage, port, portseq });
				}
				System.out.println(rows);
			}*/

		} catch (Exception e) {
			//LOGGER.error("Error in getonHireFoValues", e);
		}
		return rows;
	}
	
	@Override
	public ThcAtUqrResultBean getcheck1(String voyage) {
		ThcAtUqrResultBean resultbean = new ThcAtUqrResultBean();
		List<ThcAtUqrBean> list = new ArrayList<>();


		try {
			List<ThcAtUqrBean> totalcontainerlist = new ArrayList<>();

			totalcontainerlist=jdbcTemplate.query(ThcAtUqrQueryUtil.totalcontainerlist, new Object[] {voyage},new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
			for(ThcAtUqrBean dtlbean:totalcontainerlist){
				List<ThcAtUqrBean> containerlistLoad = new ArrayList<>();
				List<ThcAtUqrBean> containerlistDis = new ArrayList<>();
				List<ThcAtUqrBean> tsratelist = new ArrayList<>();
				List<ThcAtUqrBean> containerType = new ArrayList<>();
				ThcAtUqrBean bean1 = new ThcAtUqrBean();
				containerlistLoad = jdbcTemplate.query(ThcAtUqrQueryUtil.containerlistLoad, new Object[]{voyage,dtlbean.getPod(),dtlbean.getPodSeq()},new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
				
				containerlistDis = jdbcTemplate.query(ThcAtUqrQueryUtil.containerlistDis, new Object[]{voyage,dtlbean.getPod(),dtlbean.getPodSeq()},new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
				 for(ThcAtUqrBean cbean:containerlistLoad) {
			int count = jdbcTemplate.queryForObject("select count(*) FROM TS_PORT_COST where  rate_type='Load' and pol='"+cbean.getPod()+"' and (null_or_empty(thc_pol_dt('"+cbean.getVoyageId()+"','"+cbean.getPod()+"','"+cbean.getPodSeq()+"')::text ,thc_pod_dt('"+cbean.getVoyageId()+"','"+cbean.getPod()+"','"+cbean.getPodSeq()+"')::text))::date between from_dt and coalesce(to_dt,now());", Integer.class);
			if(count>0) {
				    containerType = jdbcTemplate.query(ThcAtUqrQueryUtil.containertypeforts, new Object[]{},new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
			         tsratelist=jdbcTemplate.query("SELECT distinct TS_PORT_COST.pol, m20, m40, m45, d20, d40, d45, r20, r40, oog20,oog40,TS_PORT_COST.currency currency FROM TS_PORT_COST where rate_type='Load' and  pol=trim('"+cbean.getPod()+"') and (null_or_empty(thc_pol_dt('"+cbean.getVoyageId()+"','"+cbean.getPod()+"','"+cbean.getPodSeq()+"')::text ,thc_pod_dt('"+cbean.getVoyageId()+"','"+cbean.getPod()+"','"+cbean.getPodSeq()+"')::text))::date between from_dt and coalesce(to_dt,now()) limit 1",new BeanPropertyRowMapper<>(ThcAtUqrBean.class));

				    for(ThcAtUqrBean str: containerType) {
				    	ThcAtUqrBean objGeneralInvoiceBean = new ThcAtUqrBean();
						String value =str.getContainerType();
					 if(value.equalsIgnoreCase("M20")) {
							
							if(cbean.getM20() > 0) {
								if(tsratelist.get(0).getM20() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setLoadDischarge("Load");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);
										
								}
							}
						}
					 if(value.equalsIgnoreCase("M40")) {
							
							if(cbean.getM40() > 0) {
								if(tsratelist.get(0).getM40() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setLoadDischarge("Load");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
					 if(value.equalsIgnoreCase("M45")) {
							
							if(cbean.getM45() > 0) {
								if(tsratelist.get(0).getM45() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setLoadDischarge("Load");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
					 if(value.equalsIgnoreCase("D20")) {
							
							if(cbean.getD20() > 0) {
								if(tsratelist.get(0).getD20() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setLoadDischarge("Load");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
					 if(value.equalsIgnoreCase("D40")) {
							
							if(cbean.getD40() > 0) {
								if(tsratelist.get(0).getD40() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setLoadDischarge("Load");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
					 if(value.equalsIgnoreCase("D45")) {
							
							if(cbean.getD45() > 0) {
								if(tsratelist.get(0).getD45() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setLoadDischarge("Load");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
					 if(value.equalsIgnoreCase("R20")) {
							
							if(cbean.getR20() > 0) {
								if(tsratelist.get(0).getR20() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setLoadDischarge("Load");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
					 if(value.equalsIgnoreCase("R40")) {
							
							if(cbean.getR40() > 0) {
								if(tsratelist.get(0).getR40() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setLoadDischarge("Load");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
					 if(value.equalsIgnoreCase("OOG20")) {
							
							if(cbean.getOog20() > 0) {
								if(tsratelist.get(0).getOog20() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setLoadDischarge("Load");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
					 if(value.equalsIgnoreCase("OOG40")) {
							
							if(cbean.getOog40() > 0) {
								if(tsratelist.get(0).getOog40() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setLoadDischarge("Load");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}	
				}
				 
				 if(list.size() > 0) {
					 String str = "Load Rate not available for the ";
                    String print1 = "Load Rate not available for the ";
					 for(ThcAtUqrBean  bean : list) {

						 str =  str +" Port -  " +bean.getPod() +" & Container Type - "+bean.getRateType() +";;    ";
						 print1 =  print1 +" Port -  " +bean.getPod() +" "+bean.getPodSeq()+ " & Container Type - "+bean.getRateType() +";;    ";
							resultbean.setCheck("true");

					 }
					 //System.out.println(print1);

						resultbean.setlThcAtUqrBean(list);
						resultbean.setMessage(str);
							}
				}
				 }
				    for(ThcAtUqrBean cbean: containerlistDis) {
int count=jdbcTemplate.queryForObject("select count(*) FROM TS_PORT_COST where  rate_type='Discharge' and pol='"+cbean.getPod()+"' and (null_or_empty(thc_pol_dt('"+cbean.getVoyageId()+"','"+cbean.getPod()+"','"+cbean.getPodSeq()+"')::text ,thc_pod_dt('"+cbean.getVoyageId()+"','"+cbean.getPod()+"','"+cbean.getPodSeq()+"')::text))::date between from_dt and coalesce(to_dt,now());", Integer.class);
					  if(count>0) {
						    containerType = jdbcTemplate.query(ThcAtUqrQueryUtil.containertypeforts, new Object[]{},new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
					         tsratelist=jdbcTemplate.query("SELECT distinct TS_PORT_COST.pol, m20, m40, m45, d20, d40, d45, r20, r40, oog20,oog40,TS_PORT_COST.currency currency FROM TS_PORT_COST where  rate_type='Discharge' and pol=trim('"+cbean.getPod()+"') and (null_or_empty(thc_pol_dt('"+cbean.getVoyageId()+"','"+cbean.getPod()+"','"+cbean.getPodSeq()+"')::text ,thc_pod_dt('"+cbean.getVoyageId()+"','"+cbean.getPod()+"','"+cbean.getPodSeq()+"')::text))::date between from_dt and coalesce(to_dt,now()) limit 1",new BeanPropertyRowMapper<>(ThcAtUqrBean.class));

						    for(ThcAtUqrBean str: containerType) {
						    	ThcAtUqrBean objGeneralInvoiceBean = new ThcAtUqrBean();
								String value =str.getContainerType();
							 if(value.equalsIgnoreCase("M20")) {
									
									if(cbean.getM20() > 0) {
										if(tsratelist.get(0).getM20() <= 0) {
											 	//System.out.println("port container "+value +" is 0");
												objGeneralInvoiceBean.setLoadDischarge("Discharge");
												objGeneralInvoiceBean.setPod(dtlbean.getPod());
												objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
												objGeneralInvoiceBean.setRateType(value);
												objGeneralInvoiceBean.setSuccess(false);
												list.add(objGeneralInvoiceBean);
												
										}
									}
								}
							 if(value.equalsIgnoreCase("M40")) {
									
									if(cbean.getM40() > 0) {
										if(tsratelist.get(0).getM40() <= 0) {
											 	//System.out.println("port container "+value +" is 0");
												objGeneralInvoiceBean.setLoadDischarge("Discharge");
												objGeneralInvoiceBean.setPod(dtlbean.getPod());	
												objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
												objGeneralInvoiceBean.setRateType(value);
												objGeneralInvoiceBean.setSuccess(false);
												list.add(objGeneralInvoiceBean);

										}
									}
								}
							 if(value.equalsIgnoreCase("M45")) {
									
									if(cbean.getM45() > 0) {
										if(tsratelist.get(0).getM45() <= 0) {
											 	//System.out.println("port container "+value +" is 0");
												objGeneralInvoiceBean.setLoadDischarge("Discharge");
												objGeneralInvoiceBean.setPod(dtlbean.getPod());
												objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
												objGeneralInvoiceBean.setRateType(value);
												objGeneralInvoiceBean.setSuccess(false);
												list.add(objGeneralInvoiceBean);

										}
									}
								}
							 if(value.equalsIgnoreCase("D20")) {
									
									if(cbean.getD20() > 0) {
										if(tsratelist.get(0).getD20() <= 0) {
											 	//System.out.println("port container "+value +" is 0");
												objGeneralInvoiceBean.setPod(dtlbean.getPod());
												objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
												objGeneralInvoiceBean.setLoadDischarge("Discharge");
												objGeneralInvoiceBean.setRateType(value);
												objGeneralInvoiceBean.setSuccess(false);
												list.add(objGeneralInvoiceBean);

										}
									}
								}
							 if(value.equalsIgnoreCase("D40")) {
									
									if(cbean.getD40() > 0) {
										if(tsratelist.get(0).getD40() <= 0) {
											 	//System.out.println("port container "+value +" is 0");
												objGeneralInvoiceBean.setLoadDischarge("Discharge");
												objGeneralInvoiceBean.setPod(dtlbean.getPod());
												objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
												objGeneralInvoiceBean.setRateType(value);
												objGeneralInvoiceBean.setSuccess(false);
												list.add(objGeneralInvoiceBean);

										}
									}
								}
							 if(value.equalsIgnoreCase("D45")) {
									
									if(cbean.getD45() > 0) {
										if(tsratelist.get(0).getD45() <= 0) {
											 	//System.out.println("port container "+value +" is 0");
												objGeneralInvoiceBean.setLoadDischarge("Discharge");
												objGeneralInvoiceBean.setPod(dtlbean.getPod());
												objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
												objGeneralInvoiceBean.setRateType(value);
												objGeneralInvoiceBean.setSuccess(false);
												list.add(objGeneralInvoiceBean);

										}
									}
								}
							 if(value.equalsIgnoreCase("R20")) {
									
									if(cbean.getR20() > 0) {
										if(tsratelist.get(0).getR20() <= 0) {
											 	//System.out.println("port container "+value +" is 0");
												objGeneralInvoiceBean.setLoadDischarge("Discharge");
												objGeneralInvoiceBean.setPod(dtlbean.getPod());
												objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
												objGeneralInvoiceBean.setRateType(value);
												objGeneralInvoiceBean.setSuccess(false);
												list.add(objGeneralInvoiceBean);

										}
									}
								}
							 if(value.equalsIgnoreCase("R40")) {
									
									if(cbean.getR40() > 0) {
										if(tsratelist.get(0).getR40() <= 0) {
											 	//System.out.println("port container "+value +" is 0");
												objGeneralInvoiceBean.setLoadDischarge("Discharge");
			                                    objGeneralInvoiceBean.setPod(dtlbean.getPod());
												objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
												objGeneralInvoiceBean.setRateType(value);
												objGeneralInvoiceBean.setSuccess(false);
												list.add(objGeneralInvoiceBean);

										}
									}
								}
							 if(value.equalsIgnoreCase("OOG20")) {
									
									if(cbean.getOog20() > 0) {
										if(tsratelist.get(0).getOog20() <= 0) {
											 	//System.out.println("port container "+value +" is 0");
												objGeneralInvoiceBean.setLoadDischarge("Discharge");
												objGeneralInvoiceBean.setPod(dtlbean.getPod());
												objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
												objGeneralInvoiceBean.setRateType(value);
												objGeneralInvoiceBean.setSuccess(false);
												list.add(objGeneralInvoiceBean);

										}
									}
								}
							 if(value.equalsIgnoreCase("OOG40")) {
									
									if(cbean.getOog40() > 0) {
										if(tsratelist.get(0).getOog40() <= 0) {
											 	//System.out.println("port container "+value +" is 0");
												objGeneralInvoiceBean.setLoadDischarge("Discharge");
			                                    objGeneralInvoiceBean.setPod(dtlbean.getPod());
												objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
												objGeneralInvoiceBean.setRateType(value);
												objGeneralInvoiceBean.setSuccess(false);
												list.add(objGeneralInvoiceBean);

										}
									}
								}	
						}
					  }
						 if(list.size() > 0) {
							 String str1 ="Discharge Rate not available for the ";
							 String print ="Discharge Rate not available for the ";

							 for(ThcAtUqrBean  bean : list) {
								 
								 str1 =  str1 +" Port -  " +bean.getPod() +" & Container Type - "+bean.getRateType() +";;    ";
								 print =  print +" Port -  " +bean.getPod() +" "+bean.getPodSeq()+ " & Container Type - "+bean.getRateType() +";;    ";

									resultbean.setCheck("true");

							 }
							 System.out.println(print);
							 resultbean.setdThcAtUqrBean(list);
								resultbean.setMessage1(str1);

						 }
							 }
							
		
			
      }
		}catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return resultbean;
	}
	
	@Override
	public ThcAtUqrResultBean getcheck(String voyage) {
		ThcAtUqrResultBean resultbean = new ThcAtUqrResultBean();
		List<ThcAtUqrBean> list = new ArrayList<>();

    try {
			List<ThcAtUqrBean> totalcontainerlist = new ArrayList<>();

			totalcontainerlist=jdbcTemplate.query(ThcAtUqrQueryUtil.totalcontainerlist, new Object[] {voyage},new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
			for(ThcAtUqrBean dtlbean:totalcontainerlist){
				List<ThcAtUqrBean> containerlist = new ArrayList<>();
				List<ThcAtUqrBean> ratelist = new ArrayList<>();
				List<ThcAtUqrBean> containerType = new ArrayList<>();
				ThcAtUqrBean bean1 = new ThcAtUqrBean();
				containerlist = jdbcTemplate.query(ThcAtUqrQueryUtil.containerlist, new Object[]{voyage,dtlbean.getPod(),dtlbean.getPodSeq(),voyage,dtlbean.getPod(),dtlbean.getPodSeq()},new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
				 for(ThcAtUqrBean cbean:containerlist) {
				int count = jdbcTemplate.queryForObject("select count(*) FROM thc_at_uqr_cost where (shipment ='' or shipment ='FIFO') and port='"+cbean.getPod()+"' and (null_or_empty(thc_pol_dt('"+cbean.getVoyageId()+"','"+cbean.getPod()+"','"+cbean.getPodSeq()+"')::text ,thc_pod_dt('"+cbean.getVoyageId()+"','"+cbean.getPod()+"','"+cbean.getPodSeq()+"')::text))::date between valid_from and coalesce(valid_till,now());", Integer.class);
				 if(count>0) {
				    containerType = jdbcTemplate.query(ThcAtUqrQueryUtil.containertype, new Object[]{},new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
			         ratelist=jdbcTemplate.query("SELECT distinct thc_at_uqr_cost.port,mh40,dh40, rh40, di20, di40,mi20, mi40, m20, m40, m45, d20, d40, d45, r20, r40, oog20,oog40, ri20, ri40, imco20, imco40,oogi20,oogi40,thc_at_uqr_cost.currency currency,service_tax FROM thc_at_uqr_cost where (shipment ='' or shipment ='FIFO') and port=trim('"+cbean.getPod()+"') and (null_or_empty(thc_pol_dt('"+cbean.getVoyageId()+"','"+cbean.getPod()+"','"+cbean.getPodSeq()+"')::text ,thc_pod_dt('"+cbean.getVoyageId()+"','"+cbean.getPod()+"','"+cbean.getPodSeq()+"')::text))::date between valid_from and coalesce(valid_till,now()) limit 1",new BeanPropertyRowMapper<>(ThcAtUqrBean.class));

				    for(ThcAtUqrBean str: containerType) {
				    	ThcAtUqrBean objGeneralInvoiceBean = new ThcAtUqrBean();
						String value =str.getContainerType();
					 if(value.equalsIgnoreCase("M20")) {
							
							if(cbean.getM20() > 0) {
								if(ratelist.get(0).getM20() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);
										
								}
							}
						}
					 if(value.equalsIgnoreCase("M40")) {
							
							if(cbean.getM40() > 0) {
								if(ratelist.get(0).getM40() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
					 if(value.equalsIgnoreCase("M45")) {
							
							if(cbean.getM45() > 0) {
								if(ratelist.get(0).getM45() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
					 if(value.equalsIgnoreCase("D20")) {
							
							if(cbean.getD20() > 0) {
								if(ratelist.get(0).getD20() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
					 if(value.equalsIgnoreCase("D40")) {
							
							if(cbean.getD40() > 0) {
								if(ratelist.get(0).getD40() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
					 if(value.equalsIgnoreCase("D45")) {
							
							if(cbean.getD45() > 0) {
								if(ratelist.get(0).getD45() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
					 if(value.equalsIgnoreCase("R20")) {
							
							if(cbean.getR20() > 0) {
								if(ratelist.get(0).getR20() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
					 if(value.equalsIgnoreCase("R40")) {
							
							if(cbean.getR40() > 0) {
								if(ratelist.get(0).getR40() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
					 if(value.equalsIgnoreCase("OOG20")) {
							
							if(cbean.getOog20() > 0) {
								if(ratelist.get(0).getOog20() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
					 if(value.equalsIgnoreCase("OOG40")) {
							
							if(cbean.getOog40() > 0) {
								if(ratelist.get(0).getOog40() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						} if(value.equalsIgnoreCase("RI20")) {
							
							if(cbean.getRi20() > 0) {
								if(ratelist.get(0).getRi20() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						} if(value.equalsIgnoreCase("RI40")) {
							
							if(cbean.getRi20() > 0) {
								if(ratelist.get(0).getRi20() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						} if(value.equalsIgnoreCase("IMCO20")) {
							
							if(cbean.getImco20() > 0) {
								if(ratelist.get(0).getImco20() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						} if(value.equalsIgnoreCase("IMCO40")) {
							
							if(cbean.getImco40() > 0) {
								if(ratelist.get(0).getImco40() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						} if(value.equalsIgnoreCase("MH40")) {
							
							if(cbean.getMh40() > 0) {
								if(ratelist.get(0).getMh40() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						} if(value.equalsIgnoreCase("DH40")) {
							
							if(cbean.getDh40() > 0) {
								if(ratelist.get(0).getDh40() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}if(value.equalsIgnoreCase("RH40")) {
							
							if(cbean.getRh40() > 0) {
								if(ratelist.get(0).getRh40() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
                         if(value.equalsIgnoreCase("DI20")) {
							
							if(cbean.getDi20() > 0) {
								if(ratelist.get(0).getDi20() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}if(value.equalsIgnoreCase("DI40")) {
							
							if(cbean.getDi40() > 0) {
								if(ratelist.get(0).getDi40() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}if(value.equalsIgnoreCase("MI20")) {
							
							if(cbean.getMi20() > 0) {
								if(ratelist.get(0).getMi20() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}if(value.equalsIgnoreCase("MI40")) {
							
							if(cbean.getMi40() > 0) {
								if(ratelist.get(0).getMi40() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(dtlbean.getPod());
										objGeneralInvoiceBean.setPodSeq(dtlbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
				    }
					}	
				
				
				 if(list.size() > 0) {
					 String str ="Rate not available for the ";
					 
					 for(ThcAtUqrBean  bean : list) {
						 
						 str = str +" Port -  " +bean.getPod() +" & Container Type - "+bean.getRateType() +";;    ";
							resultbean.setCheck("true");

					 }
						resultbean.setlThcAtUqrBean(list);
						resultbean.setMessage(str);

				 }
				 }
			}
			
      } catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return resultbean;
	}
	
	@Override
	public ThcAtUqrResultBean getcheck2(String voyage) {
		ThcAtUqrResultBean resultbean = new ThcAtUqrResultBean();
		List<ThcAtUqrBean> list = new ArrayList<>();

		try {
			List<ThcAtUqrBean> totalcontainerlist = new ArrayList<>();
			int count = jdbcTemplate.queryForObject(ThcAtUqrQueryUtil.voyagecount, new Object[]{voyage}, Integer.class);
            if(count>0) {
			
			totalcontainerlist=jdbcTemplate.query(ThcAtUqrQueryUtil.totalcontainerlist, new Object[] {voyage},new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
			for(ThcAtUqrBean dtlbean:totalcontainerlist){
               List<ThcAtUqrBean> clist = new ArrayList<>();
				List<ThcAtUqrBean> containerType = new ArrayList<>();
				ThcAtUqrBean bean1 = new ThcAtUqrBean();
				clist=jdbcTemplate.query(ThcAtUqrQueryUtil.list, new Object[]{voyage,dtlbean.getPod()},new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
				if(clist.size()>0) {
				for(ThcAtUqrBean cbean:clist) {
					    containerType = jdbcTemplate.query(ThcAtUqrQueryUtil.containertypenew, new Object[]{},new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
					    for(ThcAtUqrBean str: containerType) {
					    	ThcAtUqrBean objGeneralInvoiceBean = new ThcAtUqrBean();
							String value =str.getContainerType();
						 if(value.equalsIgnoreCase("M20")) {
								
								if(cbean.getM20() > 0) {
									if(cbean.getM20_rate() <= 0) {
										 	////System.out.println("port container "+value +" is 0");
											objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);
									}
								}
							}
						 if(value.equalsIgnoreCase("M40")) {
								
								if(cbean.getM40() > 0) {
									if(cbean.getM40_rate() <= 0) {
										 	////System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());
											objGeneralInvoiceBean.setQno(cbean.getQno());
                                            objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							}
						 if(value.equalsIgnoreCase("M45")) {
								
								if(cbean.getM45() > 0) {
									if(cbean.getM45_rate() <= 0) {
										 	////System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
                                            objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							}
						 if(value.equalsIgnoreCase("D20")) {
								
								if(cbean.getD20() > 0) {
									if(cbean.getD20_rate() <= 0) {
										 	////System.out.println("port container "+value +" is 0");
											objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							}
						 if(value.equalsIgnoreCase("D40")) {
								
								if(cbean.getD40() > 0) {
									if(cbean.getD40_rate() <= 0) {
										 	////System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
                                            objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							}
						 if(value.equalsIgnoreCase("D45")) {
								
								if(cbean.getD45() > 0) {
									if(cbean.getD45_rate() <= 0) {
										 	////System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							}
						 if(value.equalsIgnoreCase("R20")) {
								
								if(cbean.getR20() > 0) {
									if(cbean.getR20_rate() <= 0) {
										 	////System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							}
						 if(value.equalsIgnoreCase("R40")) {
								
								if(cbean.getR40() > 0) {
									if(cbean.getR40_rate() <= 0) {
										 	////System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							}
						 if(value.equalsIgnoreCase("OOG20")) {
								
								if(cbean.getOog20() > 0) {
									if(cbean.getOog20_rate() <= 0) {
										 	////System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							}
						 if(value.equalsIgnoreCase("OOG40")) {
								
								if(cbean.getOog40() > 0) {
									if(cbean.getOog40_rate() <= 0) {
										 	////System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							} if(value.equalsIgnoreCase("RI20")) {
								
								if(cbean.getRi20() > 0) {
									if(cbean.getRi20_rate() <= 0) {
										 	////System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							} if(value.equalsIgnoreCase("RI40")) {
								
								if(cbean.getRi20() > 0) {
									if(cbean.getRi40_rate() <= 0) {
										 	////System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							} if(value.equalsIgnoreCase("IMCO20")) {
								
								if(cbean.getImco20() > 0) {
									if(cbean.getIm20_rate() <= 0) {
										 	////System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							} if(value.equalsIgnoreCase("IMCO40")) {
								
								if(cbean.getImco40() > 0) {
									if(cbean.getIm40_rate() <= 0) {
										 	////System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							} if(value.equalsIgnoreCase("FLEXI20")) {
								
								if(cbean.getFlexi_20() > 0) {
									if(cbean.getFlexi20_rate() <= 0) {
										 	////System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							} if(value.equalsIgnoreCase("FLEXI40")) {
								
								if(cbean.getFlexi_40() > 0) {
									if(cbean.getFlexi40_rate() <= 0) {
										 	////System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							}
	                         if(value.equalsIgnoreCase("DI20")) {
								
								if(cbean.getDi20() > 0) {
									if(cbean.getDi20_rate() <= 0 ) {
										 	////System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							}if(value.equalsIgnoreCase("DI40")) {
								
								if(cbean.getDi40() > 0) {
									if(cbean.getDi40_rate() <= 0) {
										 	////System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							}if(value.equalsIgnoreCase("MI20")) {
								
								if(cbean.getMi20() > 0) {
									if(cbean.getMi20_rate() <= 0) {
										 	////System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							}if(value.equalsIgnoreCase("MI40")) {
								
								if(cbean.getMi40() > 0) {
									if(cbean.getMi40_rate() <= 0) {
										 	////System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							}
                                if(value.equalsIgnoreCase("OOG_SLOT_LOSS")) {
								   if(cbean.getOog_slot_loss() > 0) {
									if(cbean.getOog_loss_rate() <= 0 ) {
										 	////System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							  }
							}

				}}
			}
				
				 if(list.size() > 0) {
					 String str ="Rate not available in the ";

					 for(ThcAtUqrBean  bean : list) {
						 str = str+" Quotation - "+bean.getQno()+" for the port pair " +bean.getPol() +" - "+bean.getPod() +" & Container Type - "+bean.getRateType() +";;  ";

						 resultbean.setCheck("true");

					 }
                       System.out.println(str);					
					   resultbean.setlThcAtUqrBean(list);
					   resultbean.setMessage(str);

				 

			
				}
			}
            
     
			}
		catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return resultbean;
	}
	
		 
	@Override
	public List<Map<String, Object>> getThcPortCost(String portseq, String voyage, String port) {
		List<Map<String, Object>> rows = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			rows = jdbcTemplate.queryForList(ThcAtUqrQueryUtil.GET_THC_PORT_COST, new Object[] { voyage, port, portseq,voyage, port, portseq });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getonHireFoValues", e);
		}
		return rows;
	}
	
	@Override
	public List<Map<String, Object>> getThcPortCostTWF(String portseq, String voyage, String port) {
		List<Map<String, Object>> rows = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			rows = jdbcTemplate.queryForList(ThcAtUqrQueryUtil.GET_THC_PORT_COST_TWF, new Object[] { voyage, port, portseq,voyage, port, portseq });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getonHireFoValues", e);
		}
		return rows;
	}
	
	@Override
	public  List<ThcAtUqrBean>  getThcPortCost1(String portseq, String voyage, String port) {
		List<ThcAtUqrBean> rows = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			rows = jdbcTemplate.query(ThcAtUqrQueryUtil.GET_THC_PORT_COST, new Object[] { voyage, port, portseq,voyage, port, portseq },new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getonHireFoValues", e);
		}
		return rows;
	}
	
	@Override
	public List<List<Map<String, Object>>> getSlotCost(String voyage) {
		List<List<Map<String, Object>>> list=new ArrayList<>();
		Set<String> processedPolPodSet = new HashSet<>();
		 try{
 
	List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(ThcAtUqrQueryUtil.GET_FLS_PORT_PAIR, new Object[] { voyage });
	  
		
		for (Map<String, Object> row1 : rows1) {
			String pol=CommonUtil.returnEmptyForNull(String.valueOf(row1.get("pol")));
			String pod=CommonUtil.returnEmptyForNull(String.valueOf(row1.get("pod")));
			
			 // Skip if both are empty
		    if (pol.isEmpty() && pod.isEmpty()) {
		        continue;
		    }
		    
		    String polPodKey = pol + "-" + pod;

		    // Skip if already processed
		    if (processedPolPodSet.contains(polPodKey)) {
		        continue;
		    }
			  
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_SLOT_COST_EXCELEXPORT,
					new Object[] { voyage,pol,pod });
			
			list.add(rows);
			
			// Mark as processed
		    processedPolPodSet.add(polPodKey);
			
		}
	} catch (DataAccessException e) {
		//LOGGER.error("Error in getonHireFoValues", e);
	}
	return list;
	}
	
	@Override
	public List<ThcAtUqrBean> SearchList(ThcAtUqrBean bean) throws Exception {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<ThcAtUqrBean> list = new ArrayList<>();
		ThcAtUqrBean bean2 = new ThcAtUqrBean();
		String whereCond = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			if (bean.getVoyageNo() != null && !bean.getVoyageNo().isEmpty()) {
				whereCond = whereCond + " and dtl.journal_voyage='" + bean.getVoyageNo() + "'";
			}
			if (bean.getVesselId() != null && !bean.getVesselId().isEmpty()) {
				whereCond = whereCond + " and dtl.journal_vessel='" + bean.getVesselId() + "'";
			}
			list = jdbcTemplate.query(ThcAtUqrQueryUtil.SEARCH_LIST  + whereCond + "",
					new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
System.out.println("query++++"+ThcAtUqrQueryUtil.SEARCH_LIST  + whereCond);

			
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in Getting Container List", e);
		}
		return list;
	}
	
	@Override
	public List<ThcAtUqrBean> List(ThcAtUqrBean bean) throws Exception {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<ThcAtUqrBean> list = new ArrayList<>();
		ThcAtUqrBean bean2 = new ThcAtUqrBean();
		String whereCond = "";
		String query = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	
			if(bean.getVesselId().isEmpty() && bean.getVoyageNo().isEmpty()){
				list = jdbcTemplate.query(ThcAtUqrQueryUtil.FULL_LIST, 
						new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
				
				query=ThcAtUqrQueryUtil.FULL_LIST;
			}else if (!bean.getVesselId().isEmpty() && bean.getVoyageNo().isEmpty()){
				list = jdbcTemplate.query(ThcAtUqrQueryUtil.WITHVESSELLIST, new Object[] {bean.getVesselId()},
						new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
				
				query=ThcAtUqrQueryUtil.WITHVESSELLIST;
			
			}else if(!bean.getVesselId().isEmpty() && !bean.getVoyageNo().isEmpty()) {
				list = jdbcTemplate.query(ThcAtUqrQueryUtil.LIST, new Object[] {bean.getVesselId(),bean.getVoyageNo()},
					new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
				
				query=ThcAtUqrQueryUtil.LIST;
			}
			
			System.out.println("query++++details"+ query);
			
			
			
				} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in Getting Container List", e);
		}
		return list;
	}
	
	
	@Override
	public List<ThcAtUqrBean> ListContainer(ThcAtUqrBean bean) throws Exception {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<ThcAtUqrBean> list = new ArrayList<>();
		ThcAtUqrBean bean2 = new ThcAtUqrBean();
		String whereCond = "";
		String query = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	
	
			
		   if(!bean.getVesselId().isEmpty() && !bean.getVoyageNo().isEmpty()) {
				list = jdbcTemplate.query(ThcAtUqrQueryUtil.LIST_CONTAINER, new Object[] {bean.getVoyageNo(),bean.getVoyageNo()},
					new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
				
				query=ThcAtUqrQueryUtil.LIST_CONTAINER;
			}
			
			System.out.println("query++++details"+ query);
			
			
			
				} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in Getting Container List", e);
		}
		return list;
	}
	@Override
	public List<ThcAtUqrBean> ListContainerNew(ThcAtUqrBean bean) throws Exception {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<ThcAtUqrBean> list = new ArrayList<>();
		ThcAtUqrBean bean2 = new ThcAtUqrBean();
		String whereCond = "";
		String query = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	
	
			
		   if(!bean.getVesselId().isEmpty() && !bean.getVoyageNo().isEmpty()) {
				list = jdbcTemplate.query(ThcAtUqrQueryUtil.LIST_CONTAINER_NEW, new Object[] {bean.getVoyageNo(),bean.getVoyageNo()},
					new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
				
				query=ThcAtUqrQueryUtil.LIST_CONTAINER_NEW;
			}
			
			System.out.println("query++++details"+ query);
			
			
			
				} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in Getting Container List", e);
		}
		return list;
	}

	@Override
	public ThcAtUqrResultBean getchecking(List<ThcAtUqrBean> bean) {

		ThcAtUqrResultBean resultbean = new ThcAtUqrResultBean();
		List<ThcAtUqrBean> list = new ArrayList<>();

    try {
    	String voyage=bean.get(0).getVoyageId();
		for(ThcAtUqrBean bean1:bean) {
			if(bean1.isOtheraccountcheckap()==true) {
             List<ThcAtUqrBean> containerlist = new ArrayList<>();
				List<ThcAtUqrBean> ratelist = new ArrayList<>();
				List<ThcAtUqrBean> containerType = new ArrayList<>();
				if(bean1.isOtheraccountcheckap()==true) {
				String port = bean1.getPort();
				String ports=port.substring(2);
				String portSeq=port.substring(0,1);
				containerlist = jdbcTemplate.query(ThcAtUqrQueryUtil.containerlist, new Object[]{voyage,ports,portSeq,voyage,ports,portSeq},new BeanPropertyRowMapper<>(ThcAtUqrBean.class));

				int count = jdbcTemplate.queryForInt(ThcAtUqrQueryUtil.count,ports,voyage,ports,portSeq,voyage,ports,portSeq);
				 if(count>0) {
				for(ThcAtUqrBean cbean:containerlist) {
				    containerType = jdbcTemplate.query(ThcAtUqrQueryUtil.containertype, new Object[]{},new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
			         ratelist=jdbcTemplate.query("SELECT distinct thc_at_uqr_cost.port,mh40,dh40, rh40, di20, di40,mi20, mi40, m20, m40, m45, d20, d40, d45, r20, r40, oog20,oog40, ri20, ri40, imco20, imco40,oogi20,oogi40,thc_at_uqr_cost.currency currency,service_tax FROM thc_at_uqr_cost where (shipment ='' or shipment ='FIFO') and port=trim('"+ports+"') and (null_or_empty(thc_pol_dt('"+voyage+"','"+ports+"','"+portSeq+"')::text ,thc_pod_dt('"+voyage+"','"+ports+"','"+portSeq+"')::text))::date between valid_from and coalesce(valid_till,now()) limit 1",new BeanPropertyRowMapper<>(ThcAtUqrBean.class));

				    for(ThcAtUqrBean str: containerType) {
				    	ThcAtUqrBean objGeneralInvoiceBean = new ThcAtUqrBean();
						String value =str.getContainerType();
					 if(value.equalsIgnoreCase("M20")) {
							
							if(cbean.getM20() > 0) {
								if(ratelist.get(0).getM20() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(cbean.getPod());
										objGeneralInvoiceBean.setPodSeq(cbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);
										
								}
							}
						}
					 if(value.equalsIgnoreCase("M40")) {
							
							if(cbean.getM40() > 0) {
								if(ratelist.get(0).getM40() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(cbean.getPod());
										objGeneralInvoiceBean.setPodSeq(cbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
					 if(value.equalsIgnoreCase("M45")) {
							
							if(cbean.getM45() > 0) {
								if(ratelist.get(0).getM45() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(cbean.getPod());
										objGeneralInvoiceBean.setPodSeq(cbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
					 if(value.equalsIgnoreCase("D20")) {
							
							if(cbean.getD20() > 0) {
								if(ratelist.get(0).getD20() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(cbean.getPod());
										objGeneralInvoiceBean.setPodSeq(cbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
					 if(value.equalsIgnoreCase("D40")) {
							
							if(cbean.getD40() > 0) {
								if(ratelist.get(0).getD40() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(cbean.getPod());
										objGeneralInvoiceBean.setPodSeq(cbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
					 if(value.equalsIgnoreCase("D45")) {
							
							if(cbean.getD45() > 0) {
								if(ratelist.get(0).getD45() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(cbean.getPod());
										objGeneralInvoiceBean.setPodSeq(cbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
					 if(value.equalsIgnoreCase("R20")) {
							
							if(cbean.getR20() > 0) {
								if(ratelist.get(0).getR20() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(cbean.getPod());
										objGeneralInvoiceBean.setPodSeq(cbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
					 if(value.equalsIgnoreCase("R40")) {
							
							if(cbean.getR40() > 0) {
								if(ratelist.get(0).getR40() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(cbean.getPod());
										objGeneralInvoiceBean.setPodSeq(cbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
					 if(value.equalsIgnoreCase("OOG20")) {
							
							if(cbean.getOog20() > 0) {
								if(ratelist.get(0).getOog20() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(cbean.getPod());
										objGeneralInvoiceBean.setPodSeq(cbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
					 if(value.equalsIgnoreCase("OOG40")) {
							
							if(cbean.getOog40() > 0) {
								if(ratelist.get(0).getOog40() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(cbean.getPod());
										objGeneralInvoiceBean.setPodSeq(cbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						} if(value.equalsIgnoreCase("RI20")) {
							
							if(cbean.getRi20() > 0) {
								if(ratelist.get(0).getRi20() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(cbean.getPod());
										objGeneralInvoiceBean.setPodSeq(cbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						} if(value.equalsIgnoreCase("RI40")) {
							
							if(cbean.getRi20() > 0) {
								if(ratelist.get(0).getRi20() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(cbean.getPod());
										objGeneralInvoiceBean.setPodSeq(cbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						} if(value.equalsIgnoreCase("IMCO20")) {
							
							if(cbean.getImco20() > 0) {
								if(ratelist.get(0).getImco20() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(cbean.getPod());
										objGeneralInvoiceBean.setPodSeq(cbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						} if(value.equalsIgnoreCase("IMCO40")) {
							
							if(cbean.getImco40() > 0) {
								if(ratelist.get(0).getImco40() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(cbean.getPod());
										objGeneralInvoiceBean.setPodSeq(cbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						} if(value.equalsIgnoreCase("MH40")) {
							
							if(cbean.getMh40() > 0) {
								if(ratelist.get(0).getMh40() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(cbean.getPod());
										objGeneralInvoiceBean.setPodSeq(cbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						} if(value.equalsIgnoreCase("DH40")) {
							
							if(cbean.getDh40() > 0) {
								if(ratelist.get(0).getDh40() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(cbean.getPod());
										objGeneralInvoiceBean.setPodSeq(cbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}if(value.equalsIgnoreCase("RH40")) {
							
							if(cbean.getRh40() > 0) {
								if(ratelist.get(0).getRh40() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(cbean.getPod());
										objGeneralInvoiceBean.setPodSeq(cbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
                         if(value.equalsIgnoreCase("DI20")) {
							
							if(cbean.getDi20() > 0) {
								if(ratelist.get(0).getDi20() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(cbean.getPod());
										objGeneralInvoiceBean.setPodSeq(cbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}if(value.equalsIgnoreCase("DI40")) {
							
							if(cbean.getDi40() > 0) {
								if(ratelist.get(0).getDi40() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(cbean.getPod());
										objGeneralInvoiceBean.setPodSeq(cbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}if(value.equalsIgnoreCase("MI20")) {
							
							if(cbean.getMi20() > 0) {
								if(ratelist.get(0).getMi20() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(cbean.getPod());
										objGeneralInvoiceBean.setPodSeq(cbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}if(value.equalsIgnoreCase("MI40")) {
							
							if(cbean.getMi40() > 0) {
								if(ratelist.get(0).getMi40() <= 0) {
									 	//System.out.println("port container "+value +" is 0");
										objGeneralInvoiceBean.setPod(cbean.getPod());
										objGeneralInvoiceBean.setPodSeq(cbean.getPodSeq());
										objGeneralInvoiceBean.setRateType(value);
										objGeneralInvoiceBean.setSuccess(false);
										list.add(objGeneralInvoiceBean);

								}
							}
						}
						}	
				
				}	
				 }
				}
			}}
				 if(list.size() > 0) {
					 String str ="Rate not available for the ";
					 
					 for(ThcAtUqrBean  bean1 : list) {
						 
						 str = str + " Port -  " +bean1.getPod() +" & Container Type - "+bean1.getRateType() +";;    ";
							resultbean.setCheck("true");

					 }
						resultbean.setlThcAtUqrBean(list);
						resultbean.setMessage(str);

				 }

				 String values=resultbean.getMessage();

				 if(values!=null) {
				
             
				 Connection conn = null;
					try {
						conn = jdbcTemplate.getDataSource().getConnection();
						
						//ResultSet rs = null;
						//PreparedStatement pst = null;
						Statement stq = null;
						Statement stq1 = null;
			
									SimpleDateFormat formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");  
								    Date date = new Date();  
								    System.out.println(formatter.format(date));
								    String now = formatter.format(date);
									String total = null;
									String pass = null;
									String fail = null;
									String manual = null;
									//pst = conn.prepareStatement(bean2);

									//rs = pst.executeQuery();
							
									
									//psEmail = conn.prepareStatement("select distinct voyage_hub from temp_fls_quot_mail");
									//rsEmail = psEmail.executeQuery();
									Email email = new Email();

									PreparedStatement psEmail = null;
									ResultSet rsEmail = null;
									StringBuffer st = new StringBuffer();
							        NumberFormat myFormat = NumberFormat.getInstance();
							        
                         	st.append("<html><body>");
										st.append(
												"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
														+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
														+ "Estimate Approval - Tariff missing details.        THC Cost List"+"</b></FONT></td></tr></TABLE><br> ");

										st.append(
												"<TABLE  border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
														+ "<TR style='background-color: green;'>"
				+ "<td align='left'><FONT face=Verdana size=2><b>voyage</b></font>"
														
														+ "</td>"
														+ "<td align='center'><FONT face=Verdana size=2><b>Port</b></font>"
														
														+ "</td>"
														  
														+ "<td align='center'><FONT face=Verdana size=2><b>Container</b></font>"
														
														+ "</td>" 
														
				
														+ "</TR>"
										
												
												);

										 for(ThcAtUqrBean  bean2: list) {
										//while (rs.next()) { 
										st.append(
				 										 "<TR>"
				 												+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>"+voyage+"</b></font></TD>"
														+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2 ><b>"+bean2.getPod()+"</b></font></TD>"
														
															 	+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b> "+bean2.getRateType()+"</b></font></TD>"

        );						 	
														
									//}
						 }
				 					//pst.close();
									//rs.close(); 
										 email.setSubject("Estimate Approval - Tariff missing details.");
				 						st.append("</table></body></html>");
									 

										String from = "appsupport@marsaocean.com";
									//	String[] to = {"support@paragondynamics.in","marsafeeders@gmail.com","sgopes@gmail.com"};
										//String[] to = {"md.abbasworld@gmail.com","ilsmuthu@gmail.com","support@feedertech.sg"};
								        String[] to = {"hemalathakarunakaran1998@gmail.com" }; 
										String[] cc = {"support@paragondynamics.in" }; 
										//,"muthu@paragondynamics.in"};
										email.setFromEmailAddress(from);
										email.setToEmailAddress(to);
										email.setCcEmailAddress(cc);
										email.setBodyHtml(st.toString());
				                       
										MailUtility.sendMail(email, "");
										 
										
						
	 
									conn.close();
								} catch (Exception e) {
									e.printStackTrace();
									 
								} finally {
									if (conn != null)
										try {
											conn.close();
										} catch (SQLException e) {
											e.printStackTrace();
										}
								}


				 }
			
			
      } catch (DataAccessException e) {
    	     e.printStackTrace();
			//LOGGER.error("Error in Get company List", e);
			
		}
		return resultbean;
	
	}

	@Override
	public ThcAtUqrResultBean getchecking1(List<ThcAtUqrBean> bean) {
		ThcAtUqrResultBean resultbean = new ThcAtUqrResultBean();
		List<ThcAtUqrBean> list = new ArrayList<>();

		try {
String voyage=bean.get(0).getVoyageId();
			for(ThcAtUqrBean cbean1:bean) { 
					if( cbean1.isOtheraccountcheckap()==true) {
						String port = cbean1.getPort();

			String ports=port.substring(2);
			List<ThcAtUqrBean> clist = new ArrayList<>();
				List<ThcAtUqrBean> containerType = new ArrayList<>();
				ThcAtUqrBean bean1 = new ThcAtUqrBean();
				
				clist=jdbcTemplate.query(ThcAtUqrQueryUtil.list, new Object[]{voyage,ports},new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
				if(clist.size()>0) {
				for(ThcAtUqrBean cbean:clist) {
					    containerType = jdbcTemplate.query(ThcAtUqrQueryUtil.containertypenew, new Object[]{},new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
					    for(ThcAtUqrBean str: containerType) {
					    	ThcAtUqrBean objGeneralInvoiceBean = new ThcAtUqrBean();
							String value =str.getContainerType();
						 if(value.equalsIgnoreCase("M20")) {
								
								if(cbean.getM20() > 0) {
									if(cbean.getM20_rate() <= 0) {
										 	//System.out.println("port container "+value +" is 0");
											objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);
									}
								}
							}
						 if(value.equalsIgnoreCase("M40")) {
								
								if(cbean.getM40() > 0) {
									if(cbean.getM40_rate() <= 0) {
										 	//System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());
											objGeneralInvoiceBean.setQno(cbean.getQno());
                                            objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							}
						 if(value.equalsIgnoreCase("M45")) {
								
								if(cbean.getM45() > 0) {
									if(cbean.getM45_rate() <= 0) {
										 	//System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
                                            objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							}
						 if(value.equalsIgnoreCase("D20")) {
								
								if(cbean.getD20() > 0) {
									if(cbean.getD20_rate() <= 0) {
										 	//System.out.println("port container "+value +" is 0");
											objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							}
						 if(value.equalsIgnoreCase("D40")) {
								
								if(cbean.getD40() > 0) {
									if(cbean.getD40_rate() <= 0) {
										 	//System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
                                            objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							}
						 if(value.equalsIgnoreCase("D45")) {
								
								if(cbean.getD45() > 0) {
									if(cbean.getD45_rate() <= 0) {
										 	//System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							}
						 if(value.equalsIgnoreCase("R20")) {
								
								if(cbean.getR20() > 0) {
									if(cbean.getR20_rate() <= 0) {
										 	//System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							}
						 if(value.equalsIgnoreCase("R40")) {
								
								if(cbean.getR40() > 0) {
									if(cbean.getR40_rate() <= 0) {
										 	//System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							}
						 if(value.equalsIgnoreCase("OOG20")) {
								
								if(cbean.getOog20() > 0) {
									if(cbean.getOog20_rate() <= 0) {
										 	//System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							}
						 if(value.equalsIgnoreCase("OOG40")) {
								
								if(cbean.getOog40() > 0) {
									if(cbean.getOog40_rate() <= 0) {
										 	//System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							} if(value.equalsIgnoreCase("RI20")) {
								
								if(cbean.getRi20() > 0) {
									if(cbean.getRi20_rate() <= 0) {
										 	//System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							} if(value.equalsIgnoreCase("RI40")) {
								
								if(cbean.getRi40() > 0) {
									if(cbean.getRi40_rate() <= 0) {
										 	//System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							} if(value.equalsIgnoreCase("IMCO20")) {
								
								if(cbean.getImco20() > 0) {
									if(cbean.getIm20_rate() <= 0) {
										 	//System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							} if(value.equalsIgnoreCase("IMCO40")) {
								
								if(cbean.getImco40() > 0) {
									if(cbean.getIm40_rate() <= 0) {
										 	//System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							} if(value.equalsIgnoreCase("FLEXI20")) {
								
								if(cbean.getFlexi_20() > 0) {
									if(cbean.getFlexi20_rate() <= 0) {
										 	//System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							} if(value.equalsIgnoreCase("FLEXI40")) {
								
								if(cbean.getFlexi_40() > 0) {
									if(cbean.getFlexi40_rate() <= 0) {
										 	//System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							}
	                         if(value.equalsIgnoreCase("DI20")) {
								
								if(cbean.getDi20() > 0) {
									if(cbean.getDi20_rate() <= 0 ) {
										 	//System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							}if(value.equalsIgnoreCase("DI40")) {
								
								if(cbean.getDi40() > 0) {
									if(cbean.getDi40_rate() <= 0) {
										 	//System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							}if(value.equalsIgnoreCase("MI20")) {
								
								if(cbean.getMi20() > 0) {
									if(cbean.getMi20_rate() <= 0) {
										 	//System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							}if(value.equalsIgnoreCase("MI40")) {
								
								if(cbean.getMi40() > 0) {
									if(cbean.getMi40_rate() <= 0) {
										 	//System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							}
                                if(value.equalsIgnoreCase("OOG_SLOT_LOSS")) {
								   if(cbean.getOog_slot_loss() > 0) {
									if(cbean.getOog_loss_rate() <= 0 ) {
										 	//System.out.println("port container "+value +" is 0");
										 	objGeneralInvoiceBean.setPol(cbean.getPol());
											objGeneralInvoiceBean.setPod(cbean.getPod());	
											objGeneralInvoiceBean.setQno(cbean.getQno());
											objGeneralInvoiceBean.setRateType(value);
											objGeneralInvoiceBean.setSuccess(false);
											list.add(objGeneralInvoiceBean);

									}
								}
							  }
							}

				}
				}
					}
			}
			
				 if(list.size() > 0) {
					 String str ="Rate not available in the ";

					 for(ThcAtUqrBean  bean2: list) {
						 str = str+"  port pair " +bean2.getPol() +" - "+bean2.getPod() +" & Container Type - "+bean2.getRateType() +";;  ";

						 resultbean.setCheck("true");

					 }
                       System.out.println(str);					
					   resultbean.setlThcAtUqrBean(list);
					   resultbean.setMessage1(str);                         
				 }
				   String values=resultbean.getMessage1();

				 if(values!=null) {
				
             
				 Connection conn = null;
					try {
						conn = jdbcTemplate.getDataSource().getConnection();
						
						//ResultSet rs = null;
						//PreparedStatement pst = null;
						Statement stq = null;
						Statement stq1 = null;
			
									SimpleDateFormat formatter = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");  
								    Date date = new Date();  
								    System.out.println(formatter.format(date));
								    String now = formatter.format(date);
									String total = null;
									String pass = null;
									String fail = null;
									String manual = null;
									//pst = conn.prepareStatement(bean2);

									//rs = pst.executeQuery();
							
									
									//psEmail = conn.prepareStatement("select distinct voyage_hub from temp_fls_quot_mail");
									//rsEmail = psEmail.executeQuery();
									Email email = new Email();

									PreparedStatement psEmail = null;
									ResultSet rsEmail = null;
									StringBuffer st = new StringBuffer();
							        NumberFormat myFormat = NumberFormat.getInstance();
							        
                         	st.append("<html><body>");
										st.append(
												"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
														+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
														+ "Estimate Approval - Tariff missing details.        Slot Cost List"+"</b></FONT></td></tr></TABLE><br> ");

										st.append(
												"<TABLE  border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
														+ "<TR style='background-color: green;'>"
				+ "<td align='left'><FONT face=Verdana size=2><b>voyage</b></font>"
														
														+ "</td>"
														+ "<td align='center'><FONT face=Verdana size=2><b>Pol</b></font>"
														
														+ "</td>"
														 
														+ "<td align='center'><FONT face=Verdana size=2><b>pod</b></font>"
														
														+ "</td>"
														 
														+ "<td align='center'><FONT face=Verdana size=2><b>Container</b></font>"
														
														+ "</td>" 
														
				
														+ "</TR>"
										
												
												);

										 for(ThcAtUqrBean  bean2: list) {
										//while (rs.next()) { 
										st.append(
				 										 "<TR>"
				 												+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b>"+voyage+"</b></font></TD>"
														+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2 ><b>"+bean2.getPol()+"</b></font></TD>"
														
													 	+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b> "+bean2.getPod()+"</b></font></TD>"
															 	+ "<TD align='center' width='10%' height='22' ><FONT face=Verdana size=2><b> "+bean2.getRateType()+"</b></font></TD>"

        );						 	
														
									//}
						 }
				 					//pst.close();
									//rs.close(); 
										 email.setSubject("Estimate Approval - Tariff missing details.");
				 						st.append("</table></body></html>");
									 

										String from = "appsupport@marsaocean.com";
									//	String[] to = {"support@paragondynamics.in","marsafeeders@gmail.com","sgopes@gmail.com"};
										//String[] to = {"md.abbasworld@gmail.com","ilsmuthu@gmail.com","support@feedertech.sg"};
								        String[] to = {"hemalathakarunakaran1998@gmail.com" }; 
										String[] cc = {"support@paragondynamics.in" }; 
										//,"muthu@paragondynamics.in"};
										email.setFromEmailAddress(from);
										email.setToEmailAddress(to);
										email.setCcEmailAddress(cc);
										email.setBodyHtml(st.toString());
				                       
										MailUtility.sendMail(email, "");
										 
										
						
	 
									conn.close();
								} catch (Exception e) {
									e.printStackTrace();
									 
								} finally {
									if (conn != null)
										try {
											conn.close();
										} catch (SQLException e) {
											e.printStackTrace();
										}
								}


				 }

			}			
		catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return resultbean;
	}

	@Override
	public ThcAtUqrResultBean getDA(String accountCode,String voyage, String vessel, String port,String portSeq) {
		ThcAtUqrResultBean result = new ThcAtUqrResultBean();
		List<ThcAtUqrBean> listw1=new ArrayList<>();
		List<ThcAtUqrBean> list=new ArrayList<>();
		final DecimalFormat dfNew = new DecimalFormat("0.00");
		try {
		   double total1=0;
	   listw1=   getThcCost1( portSeq,  voyage,  port);
	
	 /*if(port.contains("PSA")) {
	   for(int i=0; i<listw1.size() ; i++) {
	   String a =	   Double.toString(Math.floor(listw1.get(i).getLcm20()));
	   double inum = Double.parseDouble(a);
	   listw1.get(i).setLcm20(inum);
	   String a1 =	   Double.toString(Math.floor(listw1.get(i).getLcm40()));
	   double inum1 = Double.parseDouble(a1);
	   listw1.get(i).setM40(inum1); 
	   String a2 =	   Double.toString(Math.floor(listw1.get(i).getLcm45()));
	   double inum2 = Double.parseDouble(a2);
	   listw1.get(i).setLcm45(inum2);
	   String a3 =	   Double.toString(Math.floor(listw1.get(i).getLcd20()));
	   double inum3 = Double.parseDouble(a3);
	   listw1.get(i).setLcd20(inum3);
	   String a4 =	   Double.toString(Math.floor(listw1.get(i).getLcd40()));
	   double inum4 = Double.parseDouble(a4);
	   listw1.get(i).setLcd40(inum4); 
	   String a5 =	   Double.toString(Math.floor(listw1.get(i).getLcd45()));
	   double inum5 = Double.parseDouble(a5);
	   listw1.get(i).setLcd45(inum5); 
	   String a6 =	   Double.toString(Math.floor(listw1.get(i).getLcr20()));
	   double inum6 = Double.parseDouble(a6);
	   listw1.get(i).setLcr20(inum6);
	   String a7 =	   Double.toString(Math.floor(listw1.get(i).getLcr40()));
	   double inum7 = Double.parseDouble(a7);
	   listw1.get(i).setLcr40(inum7);
	   String a8 =	   Double.toString(Math.floor(listw1.get(i).getLcdi20()));
	   double inum8 = Double.parseDouble(a8);
	   listw1.get(i).setLcdi20(inum8);
	   String a9=	   Double.toString(Math.floor(listw1.get(i).getLcdi40()));
	   double inum9 = Double.parseDouble(a9);
	   listw1.get(i).setLcdi40(inum9);
	   String a10 =	   Double.toString(Math.floor(listw1.get(i).getLcimco20()));
	   double inum10 = Double.parseDouble(a10);
	   listw1.get(i).setLcimco20(inum10);
	   String a11 =	   Double.toString(Math.floor(listw1.get(i).getLcimco40()));
	   double inum11 = Double.parseDouble(a11);
	   listw1.get(i).setLcimco40(inum11);
	   String a12 =	   Double.toString(Math.floor(listw1.get(i).getLcoog20()));
	   double inum12 = Double.parseDouble(a12);
	   listw1.get(i).setLcoog20(inum12);
	   String a13 =	   Double.toString(Math.floor(listw1.get(i).getLcoog40()));
	   double inum13 = Double.parseDouble(a13);
	   listw1.get(i).setLcoog40(inum13);
	   String a14 =	   Double.toString(Math.floor(listw1.get(i).getLcflexi20()));
	   double inum14 = Double.parseDouble(a14);
	   listw1.get(i).setLcflexi20(inum14);
	   String a15 =	   Double.toString(Math.floor(listw1.get(i).getLcflexi40()));
	   double inum15 = Double.parseDouble(a15);
	   listw1.get(i).setLcflexi40(inum15);
	 //listw1.get(i).setStevedore(listw1.get(i).getLcSTEVEDORE()*listw1.get(i).getImport_STEVEDORE()+listw1.get(i).getLcSTEVEDORE()*listw1.get(i).getExport_STEVEDORE());

 }
	   
 listw1.get(0).setM20_rate(listw1.get(0).getLcm20()*listw1.get(0).getImport_m20()+listw1.get(0).getLcm20()*listw1.get(0).getExport_m20()+listw1.get(1).getLcm20()*listw1.get(1).getImport_m20()+listw1.get(1).getLcm20()*listw1.get(1).getExport_m20());
 listw1.get(0).setM40_rate(listw1.get(0).getLcm40()*listw1.get(0).getImport_m40()+listw1.get(0).getLcm40()*listw1.get(0).getExport_m40()+listw1.get(1).getLcm40()*listw1.get(1).getImport_m40()+listw1.get(1).getLcm40()*listw1.get(1).getExport_m40());
 listw1.get(0).setR20_rate(listw1.get(0).getLcr20()*listw1.get(0).getImport_r20()+listw1.get(0).getLcr20()*listw1.get(0).getExport_r20()+listw1.get(1).getLcr20()*listw1.get(1).getImport_r20()+listw1.get(1).getLcr20()*listw1.get(1).getExport_r20());
 listw1.get(0).setR40_rate(listw1.get(0).getLcr40()*listw1.get(0).getImport_r40()+listw1.get(0).getLcr40()*listw1.get(0).getExport_r40()+listw1.get(1).getLcr40()*listw1.get(1).getImport_r40()+listw1.get(1).getLcr40()*listw1.get(1).getExport_r40());
 listw1.get(0).setM45_rate(listw1.get(0).getLcm45()*listw1.get(0).getImport_m45()+listw1.get(0).getLcm45()*listw1.get(0).getExport_m45()+listw1.get(1).getLcm45()*listw1.get(1).getImport_m45()+listw1.get(1).getLcm45()*listw1.get(1).getExport_m45());
 listw1.get(0).setRi20_rate(listw1.get(0).getLcri20()*listw1.get(0).getImport_ri20()+listw1.get(0).getLcri20()*listw1.get(0).getExport_ri20()+listw1.get(1).getLcri20()*listw1.get(1).getImport_ri20()+listw1.get(1).getLcri20()*listw1.get(1).getExport_ri20());
 listw1.get(0).setRi40_rate(listw1.get(0).getLcri40()*listw1.get(0).getImport_ri40()+listw1.get(0).getLcri40()*listw1.get(0).getExport_ri40()+listw1.get(1).getLcri40()*listw1.get(1).getImport_ri40()+listw1.get(1).getLcri40()*listw1.get(1).getExport_ri40());
 listw1.get(0).setD20_rate(listw1.get(0).getLcd20()*listw1.get(0).getImport_d20()+listw1.get(0).getLcd20()*listw1.get(0).getExport_d20()+listw1.get(1).getLcd20()*listw1.get(1).getImport_d20()+listw1.get(1).getLcd20()*listw1.get(1).getExport_d20());
 listw1.get(0).setD40_rate(listw1.get(0).getLcd40()*listw1.get(0).getImport_d40()+listw1.get(0).getLcd40()*listw1.get(0).getExport_d40()+listw1.get(1).getLcd40()*listw1.get(1).getImport_d40()+listw1.get(1).getLcd40()*listw1.get(1).getExport_d40());
 listw1.get(0).setD45_rate(listw1.get(0).getLcd45()*listw1.get(0).getImport_d45()+listw1.get(0).getLcd45()*listw1.get(0).getExport_d45()+listw1.get(1).getLcd45()*listw1.get(1).getImport_d45()+listw1.get(1).getLcd45()*listw1.get(1).getExport_d45());
 listw1.get(0).setDi20_rate(listw1.get(0).getLcdi20()*listw1.get(0).getImport_di20()+listw1.get(0).getLcdi20()*listw1.get(0).getExport_di20()+listw1.get(1).getLcdi20()*listw1.get(1).getImport_di20()+listw1.get(1).getLcdi20()*listw1.get(1).getExport_di20());
 listw1.get(0).setDi40_rate(listw1.get(0).getLcdi20()*listw1.get(0).getImport_di40()+listw1.get(0).getLcdi20()*listw1.get(0).getExport_di40()+listw1.get(1).getLcdi20()*listw1.get(1).getImport_di40()+listw1.get(1).getLcdi20()*listw1.get(1).getExport_di40());
 listw1.get(0).setOog20_rate(listw1.get(0).getLcoog20()*listw1.get(0).getImport_oog20()+listw1.get(0).getLcoog20()*listw1.get(0).getExport_oog20()+listw1.get(1).getLcoog20()*listw1.get(1).getImport_oog20()+listw1.get(1).getLcoog20()*listw1.get(1).getExport_oog20());
 listw1.get(0).setOog40_rate(listw1.get(0).getLcoog40()*listw1.get(0).getImport_oog40()+listw1.get(0).getLcoog40()*listw1.get(0).getExport_oog40()+listw1.get(1).getLcoog40()*listw1.get(1).getImport_oog40()+listw1.get(1).getLcoog40()*listw1.get(1).getExport_oog40());
 listw1.get(0).setIm20_rate(listw1.get(0).getLcimco20()*listw1.get(0).getImport_imco20()+listw1.get(0).getLcimco20()*listw1.get(0).getExport_imco20()+listw1.get(1).getLcimco20()*listw1.get(1).getImport_imco20()+listw1.get(1).getLcimco20()*listw1.get(1).getExport_imco20());
 listw1.get(0).setIm40_rate(listw1.get(0).getLcimco40()*listw1.get(0).getImport_imco40()+listw1.get(0).getLcimco40()*listw1.get(0).getExport_imco40()+listw1.get(1).getLcimco40()*listw1.get(1).getImport_imco40()+listw1.get(1).getLcimco40()*listw1.get(1).getExport_imco40());
 listw1.get(0).setFlexi40_rate(listw1.get(0).getLcflexi40()*listw1.get(0).getImport_flexi40()+listw1.get(0).getLcflexi40()*listw1.get(0).getExport_flexi40()+listw1.get(1).getLcflexi40()*listw1.get(1).getImport_flexi40()+listw1.get(1).getLcflexi40()*listw1.get(1).getExport_flexi40());
 listw1.get(0).setFlexi20_rate(listw1.get(0).getLcflexi20()*listw1.get(0).getImport_flexi20()+listw1.get(0).getLcflexi20()*listw1.get(0).getExport_flexi20()+listw1.get(1).getLcflexi20()*listw1.get(1).getImport_flexi20()+listw1.get(1).getLcflexi20()*listw1.get(1).getExport_flexi20());
 listw1.get(0).setGeneral_mertic(listw1.get(0).getLcGeneralmertic()*listw1.get(0).getImport_Generalmertic()+listw1.get(0).getLcGeneralmertic()*listw1.get(1).getExport_Generalmertic()+listw1.get(1).getLcGeneralmertic()*listw1.get(1).getImport_Generalmertic()+listw1.get(1).getLcGeneralmertic()*listw1.get(1).getExport_Generalmertic());
 listw1.get(0).setMuntajat(0);

 }
	 else*/ 
	   
	   String getValidPortList = jdbcTemplate.queryForObject(ThcAtUqrQueryUtil.GET_VALID_THC_OTHER_PORT_LIST,
				String.class);
		// Checking if the extracted port exists in the validPortList
		boolean statusCheck = getValidPortList.contains(port);
	 
		 if(statusCheck) {
		 
	  if(listw1.size() > 1) {
		 listw1.get(0).setExport_m20(listw1.get(1).getImport_m20());
		 listw1.get(0).setExport_m40(listw1.get(1).getImport_m40());
		 listw1.get(0).setExport_r20(listw1.get(1).getImport_r20());
		 listw1.get(0).setExport_r40(listw1.get(1).getImport_r40());
		 listw1.get(0).setExport_m45(listw1.get(1).getImport_m45());
		 listw1.get(0).setExport_ri20(listw1.get(1).getImport_ri20());
		 listw1.get(0).setExport_ri40(listw1.get(1).getImport_ri40());
		 listw1.get(0).setExport_d20(listw1.get(1).getImport_d20());
		 listw1.get(0).setExport_d40(listw1.get(1).getImport_d40());
		 listw1.get(0).setExport_d45(listw1.get(1).getImport_d45());
		 listw1.get(0).setExport_di20(listw1.get(1).getImport_di20());
		 listw1.get(0).setExport_di40(listw1.get(1).getImport_di40());
		 listw1.get(0).setExport_oog20(listw1.get(1).getImport_oog20());
		 listw1.get(0).setExport_oog40(listw1.get(1).getImport_oog40());
		 listw1.get(0).setExport_imco20(listw1.get(1).getImport_imco20());
		 listw1.get(0).setExport_imco40(listw1.get(1).getImport_imco40());
		 listw1.get(0).setExport_flexi40(listw1.get(1).getImport_flexi40());
		 listw1.get(0).setExport_flexi20(listw1.get(1).getImport_flexi20());
	  } 
		 listw1.get(0).setLcdi20(listw1.get(0).getLcimco20());
		 listw1.get(0).setLcdi40(listw1.get(0).getLcimco40());



		  String a =	   Double.toString(listw1.get(0).getLcm20());
		   double inum = Double.parseDouble(a);
		   listw1.get(0).setLcm20(inum);
		   String a1 =	   Double.toString(listw1.get(0).getLcm40());
		   double inum1 = Double.parseDouble(a1);
		   listw1.get(0).setM40(inum1); 
		   String a2 =	   Double.toString(listw1.get(0).getLcm45());
		   double inum2 = Double.parseDouble(a2);
		   listw1.get(0).setLcm45(inum2);
		   String a3 =	   Double.toString(listw1.get(0).getLcd20());
		   double inum3 = Double.parseDouble(a3);
		   listw1.get(0).setLcd20(inum3);
		   String a4 =	   Double.toString(listw1.get(0).getLcd40());
		   double inum4 = Double.parseDouble(a4);
		   listw1.get(0).setLcd40(inum4); 
		   String a5 =	   Double.toString(listw1.get(0).getLcd45());
		   double inum5 = Double.parseDouble(a5);
		   listw1.get(0).setLcd45(inum5); 
		   String a6 =	   Double.toString(listw1.get(0).getLcr20());
		   double inum6 = Double.parseDouble(a6);
		   listw1.get(0).setLcr20(inum6);
		   String a7 =	   Double.toString(listw1.get(0).getLcr40());
		   double inum7 = Double.parseDouble(a7);
		   listw1.get(0).setLcr40(inum7);
		   String a8 =	   Double.toString(listw1.get(0).getLcdi20());
		   double inum8 = Double.parseDouble(a8);
		   listw1.get(0).setLcdi20(inum8);
		   String a9=	   Double.toString(listw1.get(0).getLcdi40());
		   double inum9 = Double.parseDouble(a9);
		   listw1.get(0).setLcdi40(inum9);
		   String a10 =	   Double.toString(listw1.get(0).getLcimco20());
		   double inum10 = Double.parseDouble(a10);
		   listw1.get(0).setLcimco20(inum10);
		   String a11 =	   Double.toString(listw1.get(0).getLcimco40());
		   double inum11 = Double.parseDouble(a11);
		   listw1.get(0).setLcimco40(inum11);
		   String a12 =	   Double.toString(listw1.get(0).getLcoog20());
		   double inum12 = Double.parseDouble(a12);
		   listw1.get(0).setLcoog20(inum12);
		   String a13 =	   Double.toString(listw1.get(0).getLcoog40());
		   double inum13 = Double.parseDouble(a13);
		   listw1.get(0).setLcoog40(inum13);
		   String a14 =	   Double.toString(listw1.get(0).getLcflexi20());
		   double inum14 = Double.parseDouble(a14);
		   listw1.get(0).setLcflexi20(inum14);
		   String a15 =	   Double.toString(listw1.get(0).getLcflexi40());
		   double inum15 = Double.parseDouble(a15);
		   listw1.get(0).setLcflexi40(inum15);
			 //listw1.get(0).setStevedore(listw1.get(0).getLcSTEVEDORE()*listw1.get(0).getImport_STEVEDORE()+listw1.get(0).getLcSTEVEDORE()*listw1.get(0).getExport_STEVEDORE());

		   listw1.get(0).setM20_rate(listw1.get(0).getLcm20()*listw1.get(0).getImport_m20()+listw1.get(0).getLcm20()*listw1.get(0).getExport_m20());
			 listw1.get(0).setM40_rate(listw1.get(0).getLcm40()*listw1.get(0).getImport_m40()+listw1.get(0).getLcm40()*listw1.get(0).getExport_m40());
	         listw1.get(0).setR20_rate(listw1.get(0).getLcr20()*listw1.get(0).getImport_r20()+listw1.get(0).getLcr20()*listw1.get(0).getExport_r20());
			 listw1.get(0).setR40_rate(listw1.get(0).getLcr40()*listw1.get(0).getImport_r40()+listw1.get(0).getLcr40()*listw1.get(0).getExport_r40());
			 listw1.get(0).setM45_rate(listw1.get(0).getLcm45()*listw1.get(0).getImport_m45()+listw1.get(0).getLcm45()*listw1.get(0).getExport_m45());
	         listw1.get(0).setRi20_rate(listw1.get(0).getLcri20()*listw1.get(0).getImport_ri20()+listw1.get(0).getLcri20()*listw1.get(0).getExport_ri20());
			 listw1.get(0).setRi40_rate(listw1.get(0).getLcri40()*listw1.get(0).getImport_ri40()+listw1.get(0).getLcri40()*listw1.get(0).getExport_ri40());
			 listw1.get(0).setD20_rate(listw1.get(0).getLcd20()*listw1.get(0).getImport_d20()+listw1.get(0).getLcd20()*listw1.get(0).getExport_d20());
			 listw1.get(0).setD40_rate(listw1.get(0).getLcd40()*listw1.get(0).getImport_d40()+listw1.get(0).getLcd40()*listw1.get(0).getExport_d40());
			 listw1.get(0).setD45_rate(listw1.get(0).getLcd45()*listw1.get(0).getImport_d45()+listw1.get(0).getLcd45()*listw1.get(0).getExport_d45());
			 listw1.get(0).setDi20_rate(listw1.get(0).getLcdi20()*listw1.get(0).getImport_di20()+listw1.get(0).getLcdi20()*listw1.get(0).getExport_di20());
			 listw1.get(0).setDi40_rate(listw1.get(0).getLcdi20()*listw1.get(0).getImport_di40()+listw1.get(0).getLcdi20()*listw1.get(0).getExport_di40());
			 listw1.get(0).setOog20_rate(listw1.get(0).getLcoog20()*listw1.get(0).getImport_oog20()+listw1.get(0).getLcoog20()*listw1.get(0).getExport_oog20());
			 listw1.get(0).setOog40_rate(listw1.get(0).getLcoog40()*listw1.get(0).getImport_oog40()+listw1.get(0).getLcoog40()*listw1.get(0).getExport_oog40());
			 listw1.get(0).setIm20_rate(listw1.get(0).getLcimco20()*listw1.get(0).getImport_imco20()+listw1.get(0).getLcimco20()*listw1.get(0).getExport_imco20());
			 listw1.get(0).setIm40_rate(listw1.get(0).getLcimco40()*listw1.get(0).getImport_imco40()+listw1.get(0).getLcimco40()*listw1.get(0).getExport_imco40());
			 listw1.get(0).setFlexi40_rate(listw1.get(0).getLcflexi40()*listw1.get(0).getImport_flexi40()+listw1.get(0).getLcflexi40()*listw1.get(0).getExport_flexi40());
			 listw1.get(0).setFlexi20_rate(listw1.get(0).getLcflexi20()*listw1.get(0).getImport_flexi20()+listw1.get(0).getLcflexi20()*listw1.get(0).getExport_flexi20());
			 listw1.get(0).setGeneral_mertic(listw1.get(0).getLcGeneralmertic()*listw1.get(0).getImport_Generalmertic()+listw1.get(0).getLcGeneralmertic()*listw1.get(0).getExport_Generalmertic());
			 listw1.get(0).setMuntajat(listw1.get(0).getQahmd_cost_tc());
			 listw1.get(0).setAdministrationAndStampDuty(0);
			 listw1.get(0).setAdministrationAndStampDutyTc(0);

	   
  }	 
			else {

				String a = Double.toString(listw1.get(0).getM20l());
				double inum = Double.parseDouble(a);
				listw1.get(0).setM20l(inum);
				String a1 = Double.toString(listw1.get(0).getM40l());
				double inum1 = Double.parseDouble(a1);
				listw1.get(0).setM40l(inum1);
				String a2 = Double.toString(listw1.get(0).getM45l());
				double inum2 = Double.parseDouble(a2);
				listw1.get(0).setM45l(inum2);
				String a3 = Double.toString(listw1.get(0).getD20l());
				double inum3 = Double.parseDouble(a3);
				listw1.get(0).setD20l(inum3);
				String a4 = Double.toString(listw1.get(0).getD40l());
				double inum4 = Double.parseDouble(a4);
				listw1.get(0).setD40l(inum4);
				String a5 = Double.toString(listw1.get(0).getD45l());
				double inum5 = Double.parseDouble(a5);
				listw1.get(0).setD45l(inum5);
				String a6 = Double.toString(listw1.get(0).getR20l());
				double inum6 = Double.parseDouble(a6);
				listw1.get(0).setR20l(inum6);
				String a7 = Double.toString(listw1.get(0).getR40l());
				double inum7 = Double.parseDouble(a7);
				listw1.get(0).setR40l(inum7);
				String a8 = Double.toString(listw1.get(0).getDi20l());
				double inum8 = Double.parseDouble(a8);
				listw1.get(0).setDi20l(inum8);
				String a9 = Double.toString(listw1.get(0).getDi40l());
				double inum9 = Double.parseDouble(a9);
				listw1.get(0).setDi40l(inum9);
				String a10 = Double.toString(listw1.get(0).getImco20l());
				double inum10 = Double.parseDouble(a10);
				listw1.get(0).setImco20l(inum10);
				String a11 = Double.toString(listw1.get(0).getImco40l());
				double inum11 = Double.parseDouble(a11);
				listw1.get(0).setImco40l(inum11);
				String a12 = Double.toString(listw1.get(0).getOog20l());
				double inum12 = Double.parseDouble(a12);
				listw1.get(0).setOog20l(inum12);
				String a13 = Double.toString(listw1.get(0).getOog40l());
				double inum13 = Double.parseDouble(a13);
				listw1.get(0).setOog40l(inum13);
				String a14 = Double.toString(listw1.get(0).getFlexi20l());
				double inum14 = Double.parseDouble(a14);
				listw1.get(0).setFlexi20l(inum14);
				String a15 = Double.toString(listw1.get(0).getFlexi40l());
				double inum15 = Double.parseDouble(a15);
				listw1.get(0).setFlexi40l(inum15);

				String a16 = Double.toString(listw1.get(0).getM20d());
				double inum16 = Double.parseDouble(a16);
				listw1.get(0).setM20d(inum16);
				String a17 = Double.toString(listw1.get(0).getM40d());
				double inum17 = Double.parseDouble(a17);
				listw1.get(0).setM40d(inum17);
				String a18 = Double.toString(listw1.get(0).getM45d());
				double inum18 = Double.parseDouble(a18);
				listw1.get(0).setM45d(inum18);
				String a19 = Double.toString(listw1.get(0).getD20d());
				double inum19 = Double.parseDouble(a19);
				listw1.get(0).setD20d(inum19);
				String a20 = Double.toString(listw1.get(0).getD40d());
				double inum20 = Double.parseDouble(a20);
				listw1.get(0).setD40d(inum20);
				String a21 = Double.toString(listw1.get(0).getD45d());
				double inum21 = Double.parseDouble(a21);
				listw1.get(0).setD45d(inum21);
				String a22 = Double.toString(listw1.get(0).getR20d());
				double inum22 = Double.parseDouble(a22);
				listw1.get(0).setR20d(inum22);
				String a23 = Double.toString(listw1.get(0).getR40d());
				double inum23 = Double.parseDouble(a23);
				listw1.get(0).setR40d(inum23);
				String a24 = Double.toString(listw1.get(0).getDi20d());
				double inum24 = Double.parseDouble(a24);
				listw1.get(0).setDi20d(inum24);
				String a25 = Double.toString(listw1.get(0).getDi40d());
				double inum25 = Double.parseDouble(a25);
				listw1.get(0).setDi40d(inum25);
				String a26 = Double.toString(listw1.get(0).getImco20d());
				double inum26 = Double.parseDouble(a26);
				listw1.get(0).setImco20d(inum26);
				String a27 = Double.toString(listw1.get(0).getImco40d());
				double inum27 = Double.parseDouble(a27);
				listw1.get(0).setImco40d(inum27);
				String a28 = Double.toString(listw1.get(0).getOog20d());
				double inum28 = Double.parseDouble(a28);
				listw1.get(0).setOog20d(inum28);
				String a29 = Double.toString(listw1.get(0).getOog40d());
				double inum29 = Double.parseDouble(a29);
				listw1.get(0).setOog40d(inum29);
				String a30 = Double.toString(listw1.get(0).getFlexi20d());
				double inum30 = Double.parseDouble(a30);
				listw1.get(0).setFlexi20d(inum30);
				String a31 = Double.toString(listw1.get(0).getFlexi40d());
				double inum31 = Double.parseDouble(a31);
				listw1.get(0).setFlexi40d(inum31);

				// listw1.get(0).setStevedore(listw1.get(0).getLcSTEVEDORE()*listw1.get(0).getImport_STEVEDORE()+listw1.get(0).getLcSTEVEDORE()*listw1.get(0).getExport_STEVEDORE());

				listw1.get(0).setM20_rate(
						Double.parseDouble(dfNew.format(listw1.get(0).getM20l() * listw1.get(0).getImport_m20() + listw1.get(0).getM20d() * listw1.get(0).getExport_m20())));
				listw1.get(0).setM40_rate(
						Double.parseDouble(dfNew.format(listw1.get(0).getM40l() * listw1.get(0).getImport_m40() + listw1.get(0).getM40d() * listw1.get(0).getExport_m40())));
				listw1.get(0).setR20_rate(
						Double.parseDouble(dfNew.format(listw1.get(0).getR20l() * listw1.get(0).getImport_r20() + listw1.get(0).getR20d() * listw1.get(0).getExport_r20())));
				listw1.get(0).setR40_rate(
						Double.parseDouble(dfNew.format(listw1.get(0).getR40l() * listw1.get(0).getImport_r40() + listw1.get(0).getR40d() * listw1.get(0).getExport_r40())));
				listw1.get(0).setM45_rate(
						Double.parseDouble(dfNew.format(listw1.get(0).getM45l() * listw1.get(0).getImport_m45() + listw1.get(0).getM45d() * listw1.get(0).getExport_m45())));
				listw1.get(0).setRi20_rate(
						Double.parseDouble(dfNew.format(listw1.get(0).getRi20l() * listw1.get(0).getImport_ri20() + listw1.get(0).getRi20d() * listw1.get(0).getExport_ri20())));
				listw1.get(0).setRi40_rate(
						Double.parseDouble(dfNew.format(listw1.get(0).getRi40l() * listw1.get(0).getImport_ri40() + listw1.get(0).getRi40d() * listw1.get(0).getExport_ri40())));
				listw1.get(0).setD20_rate(
						Double.parseDouble(dfNew.format(listw1.get(0).getD20l() * listw1.get(0).getImport_d20() + listw1.get(0).getD20d() * listw1.get(0).getExport_d20())));
				listw1.get(0).setD40_rate(
						Double.parseDouble(dfNew.format(listw1.get(0).getD40l() * listw1.get(0).getImport_d40() + listw1.get(0).getD40d() * listw1.get(0).getExport_d40())));
				listw1.get(0).setD45_rate(
						Double.parseDouble(dfNew.format(listw1.get(0).getD45l() * listw1.get(0).getImport_d45() + listw1.get(0).getD45d() * listw1.get(0).getExport_d45())));
				listw1.get(0).setDi20_rate(
						Double.parseDouble(dfNew.format(listw1.get(0).getDi20l() * listw1.get(0).getImport_di20() + listw1.get(0).getDi20d() * listw1.get(0).getExport_di20())));
				listw1.get(0).setDi40_rate(
						Double.parseDouble(dfNew.format(listw1.get(0).getDi40l() * listw1.get(0).getImport_di40() + listw1.get(0).getDi40d() * listw1.get(0).getExport_di40())));
				listw1.get(0).setOog20_rate(Double
						.parseDouble(dfNew.format(listw1.get(0).getOog20l() * listw1.get(0).getImport_oog20() + listw1.get(0).getOog20d() * listw1.get(0).getExport_oog20())));
				listw1.get(0).setOog40_rate(Double
						.parseDouble(dfNew.format(listw1.get(0).getOog40l() * listw1.get(0).getImport_oog40() + listw1.get(0).getOog40d() * listw1.get(0).getExport_oog40())));
				listw1.get(0).setIm20_rate(Double
						.parseDouble(dfNew.format(listw1.get(0).getImco20l() * listw1.get(0).getImport_imco20() + listw1.get(0).getImco20d() * listw1.get(0).getExport_imco20())));
				listw1.get(0).setIm40_rate(Double
						.parseDouble(dfNew.format(listw1.get(0).getImco40l() * listw1.get(0).getImport_imco40() + listw1.get(0).getImco40d() * listw1.get(0).getExport_imco40())));
				listw1.get(0).setFlexi40_rate(Double.parseDouble(
						dfNew.format(listw1.get(0).getFlexi40l() * listw1.get(0).getImport_flexi40() + listw1.get(0).getFlexi40d() * listw1.get(0).getExport_flexi40())));
				listw1.get(0).setFlexi20_rate(Double.parseDouble(
						dfNew.format(listw1.get(0).getFlexi20l() * listw1.get(0).getImport_flexi20() + listw1.get(0).getFlexi20d() * listw1.get(0).getExport_flexi20())));
				listw1.get(0).setGeneral_mertic(listw1.get(0).getLcGeneralmertic() * listw1.get(0).getImport_Generalmertic()
						+ listw1.get(0).getLcGeneralmertic() * listw1.get(0).getExport_Generalmertic());
				listw1.get(0).setMuntajat(listw1.get(0).getQahmd_cost_tc());
				listw1.get(0).setAdministrationAndStampDuty(listw1.get(0).getAdministrationAndStampDuty());
				listw1.get(0).setAdministrationAndStampDutyTc(listw1.get(0).getAdministrationAndStampDutyTc());
				listw1.get(0).setCurrency(listw1.get(0).getCurrency());
				listw1.get(0).setExchangerate(listw1.get(0).getExchangerate());

			}

			if (port.contains("QAHMD")) {
				total1 = (listw1.get(0).getM20_rate() + listw1.get(0).getM40_rate() + listw1.get(0).getM45_rate() + listw1.get(0).getD40_rate() + listw1.get(0).getD45_rate()
						+ listw1.get(0).getD20_rate() + listw1.get(0).getR20_rate() + listw1.get(0).getR40_rate() + listw1.get(0).getRi20_rate() + listw1.get(0).getRi40_rate()
						+ listw1.get(0).getDi20_rate() + listw1.get(0).getDi40_rate() + listw1.get(0).getOog20_rate() + listw1.get(0).getOog40_rate() + listw1.get(0).getIm20_rate()
						+ listw1.get(0).getIm40_rate() + listw1.get(0).getFlexi20_rate() + listw1.get(0).getFlexi40_rate() + listw1.get(0).getStevedore()
						+ listw1.get(0).getGeneral_mertic() + listw1.get(0).getQahmd_cost_tc() + listw1.get(0).getAdministrationAndStampDuty());
				total1 = Double.parseDouble(dfNew.format(total1));
			} else {

				total1 = (listw1.get(0).getM20_rate() + listw1.get(0).getM40_rate() + listw1.get(0).getM45_rate() + listw1.get(0).getD40_rate() + listw1.get(0).getD45_rate()
						+ listw1.get(0).getD20_rate() + listw1.get(0).getR20_rate() + listw1.get(0).getR40_rate() + listw1.get(0).getRi20_rate() + listw1.get(0).getRi40_rate()
						+ listw1.get(0).getDi20_rate() + listw1.get(0).getDi40_rate() + listw1.get(0).getOog20_rate() + listw1.get(0).getOog40_rate() + listw1.get(0).getIm20_rate()
						+ listw1.get(0).getIm40_rate() + listw1.get(0).getFlexi20_rate() + listw1.get(0).getFlexi40_rate() + listw1.get(0).getStevedore()
						+ listw1.get(0).getGeneral_mertic() + listw1.get(0).getAdministrationAndStampDuty());
				total1 = Double.parseDouble(dfNew.format(total1));
			}
		 
			result.setTotal(total1);

			result.setlThcAtUqrBean(listw1);
			double d = Double.parseDouble(portSeq);
			double amount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.amount, Double.class, accountCode, voyage, port, portSeq);
			list = jdbcTemplate.query(PortTariffDetailsQueryUtil.invoiceList, new Object[] { accountCode, voyage, port, portSeq }, new BeanPropertyRowMapper<>(ThcAtUqrBean.class));
			result.setVoyageList(list);

			result.setAmount(amount);
		} catch (Exception e) {
			e.printStackTrace();
		}
		// TODO Auto-generated method stub
		return result;
	}
	
	@Override
	public List<List<Map<String, Object>>> getwightOverTues(String voyage) {
		List<List<Map<String, Object>>> list=new ArrayList<>();
		Set<String> processedPolPodSet = new HashSet<>();
		 try{
 
	List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(ThcAtUqrQueryUtil.GET_FLS_PORT_PAIR, new Object[] { voyage });
	  
		
		for (Map<String, Object> row1 : rows1) {
			String pol=CommonUtil.returnEmptyForNull(String.valueOf(row1.get("pol")));
			String pod=CommonUtil.returnEmptyForNull(String.valueOf(row1.get("pod")));
			
			 // Skip if both are empty
		    if (pol.isEmpty() && pod.isEmpty()) {
		        continue;
		    }
		    
		    String polPodKey = pol + "-" + pod;

		    // Skip if already processed
		    if (processedPolPodSet.contains(polPodKey)) {
		        continue;
		    }
			  
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_WIGHTOVER_TUE_EXCELEXPORT,
					new Object[] { voyage,pol,pod });
			
			list.add(rows);
			
			// Mark as processed
		    processedPolPodSet.add(polPodKey);
			
		}
	} catch (DataAccessException e) {
		//LOGGER.error("Error in getonHireFoValues", e);
	}
	return list;
	}
	
	
 
}
