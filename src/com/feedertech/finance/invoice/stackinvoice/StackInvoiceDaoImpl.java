package com.feedertech.finance.invoice.stackinvoice;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.commercial.bunkerRate.BunkerRateQueryUtil;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.GeneralLedgerProcedureBean;
import com.feedertech.common.util.GeneralLedgerProcedureUtil;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.creditnote.CreditNoteQueryUtil;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceQueryUtil;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateQuery;
import com.feedertech.master.user.UserDetail;

@Repository
public class StackInvoiceDaoImpl implements StackInvoiceDao {

	//private final static Logger LOGGER = LoggerFactory.getLogger(StackInvoiceDaoImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}
	 public String generateCostJournalNumber(String sCompanyCode) {

	    	String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
	    				   sCurrentYear = sCurrentYear.substring(2);
	    				  String GET_LOCATION_WITH_COMPANY_ID = "select country as location from company_master where company_code = ? ";
	    			 
						  	
	    					String AUTO_GEN_PG_JOURNAL_NO = "SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ?||'00001' ELSE rpad(MAX(JOURNAL_NO),7,?)|| "
					  				+ "lpad(cast(cast((SUBSTRING(MAX(JOURNAL_NO),8)) as int)+1 as text),(case when length(cast(cast((SUBSTRING(MAX(JOURNAL_NO),8)) as int)+1 as text))>5 then length(cast(cast((SUBSTRING(MAX(JOURNAL_NO),8)) as int)+1 as text)) else 5 end),'0') END AS JOURNAL_NO "
					  				+ "FROM journalvoucher_hdr where JOURNAL_NO like ?";
						  		
						  		 String sLocnName="";
								  String journalNo = "";
								  try{
									  System.out.println(sCompanyCode);
									 
									
									List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(GET_LOCATION_WITH_COMPANY_ID,new Object[]{sCompanyCode});

									for(Map<String, Object> rs1:rows1){
										sLocnName = String.valueOf(rs1.get("LOCATION"));
									}
									
									
									  sLocnName = sLocnName.substring(0, 2);



								  String sJVYearWithLike = "", sJVYear = "",sJVLocn="",sJVstartingNo=""; 

								    
								  sJVYearWithLike = "MJVTS" + sCurrentYear + "%";
			    					sJVYear = "MJVTS" + sCurrentYear;		
								    
								    List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(AUTO_GEN_PG_JOURNAL_NO,new Object[]{sJVYear,sJVYear,sJVYearWithLike});

									for(Map<String, Object> rs1:rows2){
										journalNo = String.valueOf(rs1.get("JOURNAL_NO"));
									}
									
						 
								  

								  } catch (Exception e) {
									  e.printStackTrace();
								  }
								  return journalNo;
	    				 }
	    				 public String getCostRefernceNo(String sCompanyCode, String journalNumber)   {

	    					 String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
	    				   sCurrentYear = sCurrentYear.substring(2);
	    				  String refno = "";
	    				  String GET_OWNERS_COMPANY = "select company_code from owners_company";

	    					String GET_REF_NO_FEEDER = "select replace( 'MJVTS'||"+sCurrentYear+" || to_char(COALESCE(max(substr(REF_NO,8,6))::int,0) +1,'00000'),' ','') as ref from JOURNALVOUCHER_HDR  where REF_NO like 'MJVT"+sCurrentYear+"%'";


	    					String GET_REF_NO_OWNERS ="select replace( 'OJVTS'||"+sCurrentYear+" || to_char( COALESCE(max(substr(REF_NO,8,6))::int,0) +1,'00000'),' ','') as ref from JOURNALVOUCHER_HDR where REF_NO like 'OJVT"+sCurrentYear+"%'";

	    				  try{
	    					  List<String> lOwnersCompany = new ArrayList<>();
	    						
	    					  
	    						List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(GET_OWNERS_COMPANY);

	    						for(Map<String, Object> rowVale:rows1){
	    							  lOwnersCompany.add(String.valueOf(rowVale.get("COMPANY_CODE")));
	    						}



	    					  if ("C0001".equalsIgnoreCase(sCompanyCode)) {			   

	    							rows1 = jdbcTemplate.queryForList(GET_REF_NO_FEEDER);

	    							for(Map<String, Object> rowVale:rows1){
	    								refno =String.valueOf(rowVale.get("ref"));
	    							}
	    							

	    					  } else if (lOwnersCompany.contains(sCompanyCode)) {
	    						 
	    							
	    							rows1 = jdbcTemplate.queryForList(GET_REF_NO_OWNERS);

	    							for(Map<String, Object> rowVale:rows1){
	    								refno =String.valueOf(rowVale.get("ref"));
	    							}
	    							
	    					  } else {
	    					   refno = journalNumber;
	    					  }
	    					  }catch(Exception e){
	    					  e.printStackTrace();
	    				  }
	    				  return refno;
	    				 }
	@Override
	public List<StackInvoiceBean> getPendingInvoiceList(StackInvoiceBean bean) {
		List<StackInvoiceBean> lStackInvoiceBean = new ArrayList<>();
		try {
			String validFrom = bean.getValidfrom();
			String validTo = bean.getValidto();
			String mlo = bean.getMlo();
			String wherecon = "";
			if (!checkData(validFrom).isEmpty()) {
				wherecon = wherecon + " and s.CREATED_dt>= " + "to_date('" + validFrom + "','dd-mm-yyyy')";
			}

			if (!checkData(validTo).isEmpty()) {
				wherecon = wherecon + " and s.CREATED_dt <= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			}

			if (!checkData(mlo).isEmpty()) {
				wherecon = wherecon + " AND upper(cusid) like '%" + mlo.toUpperCase() + "%'";
			}
		System.out.println(StackInvoiceQueryUtil.GET_PENDING_STACK_INVOICE+"---"+wherecon);
			lStackInvoiceBean = jdbcTemplate.query(StackInvoiceQueryUtil.GET_PENDING_STACK_INVOICE + wherecon, new Object[] {},
					new BeanPropertyRowMapper<>(StackInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getGeneralInvoiceList", e);
		}
		return lStackInvoiceBean;
	}

	@Override
	public List<StackInvoiceBean> getGeneralInvoiceList(int limit, int offset, String formCode, String userId) {
		List<StackInvoiceBean> lGeneralInvoiceList = new ArrayList<>();
		try {
			lGeneralInvoiceList = jdbcTemplate.query(StackInvoiceQueryUtil.GETGENERALINVOICELIST, new Object[] { formCode, userId },
					new BeanPropertyRowMapper<>(StackInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getGeneralInvoiceList", e);
			// throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return lGeneralInvoiceList;
	}
	
	@Override
	public List<StackInvoiceBean> getGeneralInvoiceViewList(int limit, int offset, String formCode, String userId) {
		List<StackInvoiceBean> lGeneralInvoiceList = new ArrayList<>();
		try {
			lGeneralInvoiceList = jdbcTemplate.query(StackInvoiceQueryUtil.GETGENERALINVOICEVIEWLIST, new Object[] { formCode, userId },
					new BeanPropertyRowMapper<>(StackInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getGeneralInvoiceList", e);
			// throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return lGeneralInvoiceList;
	}
	
	@Override
	public List<StackInvoiceBean> getinvoiceNo(String pocode) { 
		List<StackInvoiceBean> lBean = new ArrayList<>();
		try {
			
			String where =" where invoice_no ilike '%"+pocode+"%' and null_or_empty(invoice_no)=false";
			String con =" order by invoice_no";
			String query = (StackInvoiceQueryUtil.GET_Stackinvoice+where+con);
			
			System.out.println(query);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				StackInvoiceBean bean = new StackInvoiceBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
				//bean.setPoNo((String) row.get("order_code"));
				

				lBean.add(bean);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in vessel", e);
		}
		return lBean;
	}
	
	@Override
	public List<StackInvoiceBean> getGeneralInvoiceSearchList(int limit, int offset, String formCode, String userId,String invoiceNo) {
		List<StackInvoiceBean> lGeneralInvoiceList = new ArrayList<>();
		try {
			lGeneralInvoiceList = jdbcTemplate.query(StackInvoiceQueryUtil.GETGENERALINVOICESEARCHLIST, new Object[] { formCode, userId,invoiceNo },
					new BeanPropertyRowMapper<>(StackInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getGeneralInvoiceList", e);
			// throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return lGeneralInvoiceList;
	}

	@Override
	public List<StackInvoiceBean> getMloMaster(String sCustomerCode, String sPol) {
		List<StackInvoiceBean> lMLOList = new ArrayList<>();
		try {
			if (sPol != null && !sPol.isEmpty()) {
				lMLOList = jdbcTemplate.query(StackInvoiceQueryUtil.GETMLOLISTBYPOL, new Object[] { sCustomerCode, sPol },
						new BeanPropertyRowMapper<>(StackInvoiceBean.class));
			} else {
				lMLOList = jdbcTemplate.query(StackInvoiceQueryUtil.GETMLOLIST, new Object[] { sCustomerCode },
						new BeanPropertyRowMapper<>(StackInvoiceBean.class));
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in MLO LIST", e);
		}
		return lMLOList;
	}

	@Override
	public List<StackInvoiceBean> getCustomerList() {
		List<StackInvoiceBean> lCustomerList = new ArrayList<>();
		try {
			lCustomerList = jdbcTemplate.query(StackInvoiceQueryUtil.GETCUSTOMERLIST, new BeanPropertyRowMapper<>(
					StackInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Customer LIST", e);
		}
		return lCustomerList;
	}

	@Override
	public List<StackInvoiceBean> getVesselList() {
		List<StackInvoiceBean> lVoyageVesselList = new ArrayList<>();
		try {
			lVoyageVesselList = jdbcTemplate.query(StackInvoiceQueryUtil.GETVESSELLIST, new BeanPropertyRowMapper<>(
					StackInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Customer LIST", e);
		}
		return lVoyageVesselList;
	}

	@Override
	public List<StackInvoiceBean> getVoyageList(String vesselCode) {
		List<StackInvoiceBean> lvesselList = new ArrayList<>();
		try {
			lvesselList = jdbcTemplate.query(StackInvoiceQueryUtil.GETVOYAGELIST, new Object[] { vesselCode },
					new BeanPropertyRowMapper<>(StackInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}
		return lvesselList;
	}

	@Override
	public List<StackInvoiceBean> getportList(String sVoyageCode) {
		List<StackInvoiceBean> lPortList = new ArrayList<>();
		try {
			lPortList = jdbcTemplate.query(StackInvoiceQueryUtil.GETPORTLIST, new Object[] { sVoyageCode },
					new BeanPropertyRowMapper<>(StackInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}
		return lPortList;
	}

	@Override
	public List<StackInvoiceBean> getAccountHeadList() {
		List<StackInvoiceBean> lAccountHeadList = new ArrayList<>();
		try {
			lAccountHeadList = jdbcTemplate.query(StackInvoiceQueryUtil.GETACCOUNTHEADLIST, new BeanPropertyRowMapper<>(
					StackInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}
		return lAccountHeadList;
	}

	public double getExchangeRate(String currencyCode) {
		double dExchangeRate = 1.0;
		try {
			dExchangeRate = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.GET_EXCHANGE_RATE, Double.class, new Object[]{currencyCode, currencyCode});
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get currencyCode List", e);
		}
		return dExchangeRate;
	}

	@Transactional
	@Override
	public synchronized StackInvoiceResultBean saveGeneralInvoice(StackInvoiceBean objStackInvoiceBean, String userId,String mode) {
		StackInvoiceResultBean bean = new StackInvoiceResultBean();
		boolean isSuccess = false;

		String sLocation = getLocationForGeneralInvoice("C0001");
		String sInvoiceNo = generateGeneralInvoiceNo(sLocation);
		System.out.println("sInvoiceNo" + sInvoiceNo);
		objStackInvoiceBean.setInvoiceNo(sInvoiceNo);

		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		String sCurrentdate = sdf.format(new Date());
		objStackInvoiceBean.setInvoiceDate(sCurrentdate);
		try{
			if ("True".equalsIgnoreCase(objStackInvoiceBean.getBlRelated())) {
				objStackInvoiceBean.setBlRelated("Y");
			}

			else {
				objStackInvoiceBean.setBlRelated("N");
			}

			int totsl20 = objStackInvoiceBean.getD20() + objStackInvoiceBean.getM20() + objStackInvoiceBean.getR20() + objStackInvoiceBean.getRi20() + objStackInvoiceBean.getOog20()
					+ objStackInvoiceBean.getImco_20();
			int totsl40 = objStackInvoiceBean.getD40() + objStackInvoiceBean.getD45() + objStackInvoiceBean.getM40() + objStackInvoiceBean.getM45() + objStackInvoiceBean.getR40()
					+ objStackInvoiceBean.getRi40() + objStackInvoiceBean.getOog40() + objStackInvoiceBean.getImco_40();
			double exchargerate = getExchangeRate(objStackInvoiceBean.getCurrencyCode());
			String vessel = "";
			;
			/*
			 * if(vessel.indexOf("-")!=-1){ String a[]=vessel.split("-");
			 * vessel=a[0];
			 * 
			 * }
			 */
			objStackInvoiceBean.setVesselcode(vessel);
			int id = jdbcTemplate.queryForObject(StackInvoiceQueryUtil.CHECK_DUPLICATION, new Object[] { userId, objStackInvoiceBean.getRev(),
					objStackInvoiceBean.getRev() * exchargerate, objStackInvoiceBean.getInvoiceDate(), objStackInvoiceBean.getPayeraccountCode(), objStackInvoiceBean.getExvoyage(),
					objStackInvoiceBean.getMlo(), objStackInvoiceBean.getPol(), objStackInvoiceBean.getPod(), "Stack Usage -" + objStackInvoiceBean.getStackusageId() }, Integer.class);
			if(id == 0){
				id = jdbcTemplate.queryForObject(" with tdl as(select stack_usage_id ,mlo,rotation_number,string_agg(replace(upper( container_no||check_digit),' ',''),'@') as container_nos from trans_discharge_load group by stack_usage_id ,mlo,rotation_number ), "
											+ " stck_cnt as( select tdl.rotation_number, string_agg(container_nos,'@') as cntno from stack_usage su inner join tdl on tdl.stack_usage_id =su.stack_usage_id where null_or_empty(su.reversal_approved_by)=true and ( tdl.rotation_number ) in(select tdl.rotation_number from stack_usage s1 join tdl on tdl.stack_usage_id=s1.stack_usage_id where s1.stack_usage_id = ? ) group by tdl.rotation_number), "
											+ " final as(select *,(select count(*) from (select unnest(string_to_array( cntno, '@')) )ct1)ct1, (select count(*) from (select distinct unnest(string_to_array( cntno, '@')) )ct1)disct1 from stck_cnt ) "
											+ " select case when ct1= disct1 then 1 else 0 end as cnt from final  ", new Object[] { objStackInvoiceBean.getStackusageId() }, Integer.class);
				if(id==1){
					id = 0;
				}else{
					id = 1;
				}
			}
			
			if (id == 0) {
				Boolean isInvoiceable = false;
				isInvoiceable = jdbcTemplate.queryForObject("  with tdl as (select rotation_number, upper( container_no )  as container_nos from trans_discharge_load  where stack_usage_id= ? ), "
						+ " stk_inv_cnt as(select rot_number,upper(contnr_no )  as conr_nos from stack_usage_inv_cntr where new_invoice_allow ='N' group by  rot_number, contnr_no   ) "
						+ "  select case when count(*)>0 then false else true end status from tdl where (rotation_number,container_nos) in (select rot_number,conr_nos from stk_inv_cnt)  ", new Object[] { objStackInvoiceBean.getStackusageId() }, Boolean.class);

				boolean isValid = true;
				//for (bean bean : llStackInvoiceBean) {
					isValid = true;
					if (CommonUtil.returnEmptyForNull(objStackInvoiceBean.getStack_cost_id()).isEmpty() || objStackInvoiceBean.getStackCount()!=objStackInvoiceBean.getTdlCount() ) {
						isValid = false;
					} else {
						if (objStackInvoiceBean.getD20() != 0 && objStackInvoiceBean.getD20RATE() == 0) {
							isValid = false;
						} else if (objStackInvoiceBean.getD40() != 0 && objStackInvoiceBean.getD40RATE() == 0) {
							isValid = false;
						} else if (objStackInvoiceBean.getD45() != 0 && objStackInvoiceBean.getD45RATE() == 0) {
							isValid = false;
						} else if (objStackInvoiceBean.getM20() != 0 && objStackInvoiceBean.getM20RATE() == 0) {
							isValid = false;
						} else if (objStackInvoiceBean.getM40() != 0 && objStackInvoiceBean.getM40RATE() == 0) {
							isValid = false;
						} else if (objStackInvoiceBean.getM45() != 0 && objStackInvoiceBean.getM45RATE() == 0) {
							isValid = false;
						} else if (objStackInvoiceBean.getR20() != 0 && objStackInvoiceBean.getR20RATE() == 0) {
							isValid = false;
						} else if (objStackInvoiceBean.getR40() != 0 && objStackInvoiceBean.getR40RATE() == 0) {
							isValid = false;
						} else if (objStackInvoiceBean.getRi20() != 0 && objStackInvoiceBean.getRi20RATE() == 0) {
							isValid = false;
						} else if (objStackInvoiceBean.getRi40() != 0 && objStackInvoiceBean.getRi40RATE() == 0) {
							isValid = false;
						} else if (objStackInvoiceBean.getImco_20() != 0 && objStackInvoiceBean.getImco_20RATE() == 0) {
							isValid = false;
						} else if (objStackInvoiceBean.getImco_40() != 0 && objStackInvoiceBean.getImco_40RATE() == 0) {
							isValid = false;
						} else if (objStackInvoiceBean.getOog20() != 0 && objStackInvoiceBean.getOog20RATE() == 0) {
							isValid = false;
						} else if (objStackInvoiceBean.getOog40() != 0 && objStackInvoiceBean.getOog40RATE() == 0) {
							isValid = false;
						}

					}
					//String narration="";
					//if (isValid == true) {

						
				if(isInvoiceable!=null &&  isInvoiceable && isValid){

					if (objStackInvoiceBean.getRev() > 0) {
						System.out.println(objStackInvoiceBean.getVesselcode());

						jdbcTemplate.update(StackInvoiceQueryUtil.SAVE_GENERAL_INVOICE_HDR,
								new Object[] { objStackInvoiceBean.getInvoiceNo(), objStackInvoiceBean.getInvoiceDate(), objStackInvoiceBean.getBlRelated(), objStackInvoiceBean.getMlo(),
										"Stack Usage -" + objStackInvoiceBean.getStackusageId(), objStackInvoiceBean.getCurrencyCode(), exchargerate, objStackInvoiceBean.getExvoyage(),
										"INDEFINITE", totsl20, totsl40, objStackInvoiceBean.getRev(), objStackInvoiceBean.getRev() * exchargerate,
										objStackInvoiceBean.getPayeraccountCode(), vessel, objStackInvoiceBean.getPol(), objStackInvoiceBean.getPod(), "C0001",
										objStackInvoiceBean.getBl(), userId, AccountsConstants.TRADE_DEBTORS_AH, AccountsConstants.TRADE_DEBTORS_SG,mode });

						if ((objStackInvoiceBean.getBlRelated() == "Y") && (objStackInvoiceBean.getBl() != null)) {
							if (objStackInvoiceBean.getBl().length() > 0) {

								try {
									jdbcTemplate.update(StackInvoiceQueryUtil.ADDBL, new Object[] { objStackInvoiceBean.getInvoiceNo(), objStackInvoiceBean.getBl() });
								} catch (DataAccessException sqle) {
									throw sqle;

								}
							}
						}

						// isSuccess =
						saveGeneralInvoiceCreditHeaderProcedureCall(objStackInvoiceBean);

						isSuccess = saveGeneralInvoiceDetails(sInvoiceNo, objStackInvoiceBean);

						jdbcTemplate.update(StackInvoiceQueryUtil.UPDATE_STACK_INVOICE, new Object[] { objStackInvoiceBean.getInvoiceNo(), objStackInvoiceBean.getStack_cost_id(),
								objStackInvoiceBean.getStackusageId() });
						jdbcTemplate.update("insert into stack_usage_inv_cntr(rot_number,contnr_no,chk_dgt,stck_inv_no,stck_usgid) (select rotation_number,container_no ,check_digit,stack_invoice_id,su.stack_usage_id from trans_discharge_load tdl inner join stack_usage su on su.stack_usage_id=tdl.stack_usage_id where su.stack_usage_id= ? )", new Object[] { objStackInvoiceBean.getStackusageId() });
						jdbcTemplate.update("insert into stack_usage_inv_cntr_dtl(rott_number,contner_no,chk_dgit,stck_inve_no,stck_usg_id) (select rotation_number,container_no ,check_digit,stack_invoice_id,su.stack_usage_id from trans_discharge_load tdl inner join stack_usage su on su.stack_usage_id=tdl.stack_usage_id where su.stack_usage_id= ? )", new Object[] { objStackInvoiceBean.getStackusageId() });
						
						jdbcTemplate.update("update stack_usage_inv_cntr set new_invoice_allow  ='N' where (replace(replace(contnr_no,'CA_',''),'DP_','')::text, rot_number ) in (select distinct  container_no,rotation_number   from trans_discharge_load tdl inner join stack_usage su on su.stack_usage_id=tdl.stack_usage_id where su.stack_usage_id= ? )", new Object[] { objStackInvoiceBean.getStackusageId() });

//						String jvno = generateCostJournalNumber("C0001");
//						String ref = getCostRefernceNo("C0001", jvno);
//
//						jdbcTemplate.update(" INSERT INTO JOURNALVOUCHER_HDR(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, " + " JOURNAL_CREATED_BY, "
//								+ " JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,ref_no) " +
//
//								"select ?,invoice_dt,systemnarration,'M001',now(),'C0001', ? from (select systemnarration,invoice_dt,invoice_no,sum(lcost.debit), sum(lcost.credit),"
//								+ "	    lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id," + "	     lcost.account_head, lcost.sub_group_code, "
//								+ "	    lcost.exchange_rate, lcost.currency from  stack_inv_cost lcost where invoice_no =  "
//								+ "  ?   group by  lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id," + "	     lcost.account_head, lcost.sub_group_code, "
//								+ "	    lcost.exchange_rate, lcost.currency,invoice_dt,invoice_no,systemnarration) a where invoice_no =? limit 1 "
//
//						, new Object[] { jvno, ref, sInvoiceNo, sInvoiceNo });
//
//						jdbcTemplate
//								.update("INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT, "
//										+ "			 JOURNAL_CREDIT,JOURNAL_NARRATION,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE, "
//										+ "			 JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO, "
//										+ "		 COMPANY,ref_no,port,port_sequence) "
//										+ "     SELECT ?,account_head,'USD',1,cast( DEBIT as double precision)*1,cast( CREDIT as double precision)*1,systemnarration, "
//										+ "     voyage_id,vessel_id,sector_id,sub_group_code, "
//										+ "     cast(DEBIT as double precision) as DEBIT,cast( credit as double precision) as credit,row_number() over (order by voyage_id asc) as rownum,si_company_code,?,port,portseq from "
//										+ "" + "  (select systemnarration,loading_no,sum(lcost.debit) debit, sum(lcost.credit) credit, "
//										+ " lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id, " + " lcost.account_head, lcost.sub_group_code,port,portseq "
//										+ " from  stack_inv_cost lcost where invoice_no =?  " +
//
//										" group by  lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id,"
//										+ "lcost.account_head, lcost.sub_group_code,loading_no,systemnarration,port,portseq " + " ) jv_ts_port_cost "
//
//								, new Object[] { jvno, ref, sInvoiceNo });

						bean.setCode(sInvoiceNo);
						bean.setSuccess(true);

					} else {
						bean.setSuccess(false);
						bean.setMessage("Invoice amount is 0!");

					}
				}else{
					bean.setSuccess(false);
					bean.setMessage("Invoice seems to be a duplication and try later to avoid any confusion");
				}
				
				
			} else {
				bean.setSuccess(false);
				bean.setMessage("Invoice seems to be a duplication and try trow to avoid any confusion");
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return bean;
	}

	private boolean saveGeneralInvoiceCreditHeaderProcedureCall(StackInvoiceBean objStackInvoiceBean) {
		boolean isSuccess = false;
		Connection conn = null;
		try {
			double exchargerate = getExchangeRate(objStackInvoiceBean.getCurrencyCode());
			conn = jdbcTemplate.getDataSource().getConnection();
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_DEBTORS_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_DEBTORS_SG);// TradeDebtors
			objGeneralLedgerProcedureBean.setTransactionNo(objStackInvoiceBean.getInvoiceNo());
			objGeneralLedgerProcedureBean.setCurrencyCode(objStackInvoiceBean.getCurrencyCode());
			objGeneralLedgerProcedureBean.setExchangeRate(exchargerate);
			objGeneralLedgerProcedureBean.setBcAmount(objStackInvoiceBean.getRev());
			objGeneralLedgerProcedureBean.setTcAmount(objStackInvoiceBean.getRev()*exchargerate );
			objGeneralLedgerProcedureBean.setLedgerDate(objStackInvoiceBean.getInvoiceDate());
			objGeneralLedgerProcedureBean.setCompanyCode("C0001");
			objGeneralLedgerProcedureBean.setSubAccountCode(objStackInvoiceBean.getPayeraccountCode());
			objGeneralLedgerProcedureBean.setNarration("Stack Usage -" + objStackInvoiceBean.getStackusageId());

			//isSuccess = GeneralLedgerProcedureUtil.saveDebitEntryForHeaderProcedureCall(objGeneralLedgerProcedureBean, conn);

			jdbcTemplate.queryForList(CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION, new Object[]{
					objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
					objGeneralLedgerProcedureBean.getTransactionNo(),objGeneralLedgerProcedureBean.getCurrencyCode(),
					objGeneralLedgerProcedureBean.getExchangeRate(),objGeneralLedgerProcedureBean.getTcAmount(),0,
					objGeneralLedgerProcedureBean.getBcAmount(), 0,"INSERT", 
					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(),CommonUtil.DISPLAY_DATE_FORMAT1),0,
					objGeneralLedgerProcedureBean.getCompanyCode(),objGeneralLedgerProcedureBean.getSubAccountCode(),
					objGeneralLedgerProcedureBean.getNarration(),null,null,null});
			
		} catch (DataAccessException | SQLException e) {
			//LOGGER.error("Error in save the Header Records in General Ledger!", e);
		} finally {
			if (conn != null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}

		return isSuccess;
	}

	private boolean deleteGeneralInvoiceHeaderProcedureCall(StackInvoiceBean objGeneralInvoiceBean) {
		boolean isSuccess = false;
		Connection conn = null;
		try {
			conn = jdbcTemplate.getDataSource().getConnection();
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_DEBTORS_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_DEBTORS_SG);// TradeDebtors
			objGeneralLedgerProcedureBean.setTransactionNo(objGeneralInvoiceBean.getInvoiceNo());
			objGeneralLedgerProcedureBean.setCurrencyCode(objGeneralInvoiceBean.getCurrencyCode());
			objGeneralLedgerProcedureBean.setExchangeRate(Double.parseDouble(objGeneralInvoiceBean.getExchangeRate()));
			objGeneralLedgerProcedureBean.setBcAmount(objGeneralInvoiceBean.getTotalBCamount());
			objGeneralLedgerProcedureBean.setTcAmount(objGeneralInvoiceBean.getTotalTCamount());
			objGeneralLedgerProcedureBean.setLedgerDate(objGeneralInvoiceBean.getInvoiceDate());
			objGeneralLedgerProcedureBean.setCompanyCode(objGeneralInvoiceBean.getCompanyCode());
			objGeneralLedgerProcedureBean.setSubAccountCode(objGeneralInvoiceBean.getCustomerName());

			isSuccess = GeneralLedgerProcedureUtil.deleteDebitEntryHeaderProcedure(objGeneralLedgerProcedureBean, conn);
		} catch (DataAccessException | SQLException e) {
			//LOGGER.error("Error in Delete the Header Records in General Ledger!", e);
		} finally {
			if (conn != null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}

		return isSuccess;
	}

	public boolean saveGeneralInvoiceDetails(String sInvoiceNo, StackInvoiceBean bean) {
		boolean isSuccess = false;
		try {
			int slNo = 1;
			int iGiDtl = 0;

			double exchargerate = getExchangeRate(bean.getCurrencyCode());
			String narration="";
			if(bean.getD20()!=0 && bean.getD20RATE()!=0){
				narration=narration+ bean.getD20() +"* 20 DRY @  USD "+ bean.getD20RATE();
			}
			if(bean.getD40()!=0 && bean.getD40RATE()!=0){
				if(!narration.isEmpty()){
					narration=narration+ " , ";
				}
				narration=narration+" "+ bean.getD40() +"* 40 DRY @ USD "+ bean.getD40RATE();
			}
			if(bean.getD45()!=0 && bean.getD45RATE()!=0){
				if(!narration.isEmpty()){
					narration=narration+ " , ";
				}
				narration=narration+" "+  bean.getD45() +"* 45 DRY @ USD  "+ bean.getD45RATE();
			}
			if(bean.getM20()!=0 && bean.getM20RATE()!=0){
				if(!narration.isEmpty()){
					narration=narration+ " , ";
				}
				narration=narration+" "+  bean.getM20() +"* 20 MT @  USD "+ bean.getM20RATE();
			}
			if(bean.getM40()!=0 && bean.getM40RATE()!=0){
				if(!narration.isEmpty()){
					narration=narration+ " , ";
				}
				narration=narration+" "+ bean.getM40() +"* 40 MT @  USD "+ bean.getM40RATE();
			}
			if(bean.getM45()!=0 && bean.getM45RATE()!=0){
				if(!narration.isEmpty()){
					narration=narration+ " , ";
				}
				narration=narration+" "+  bean.getM45() +"* 45 MT @  USD "+ bean.getM45RATE();
			}
			
			if(bean.getOog20()!=0 && bean.getOog20RATE()!=0){
				if(!narration.isEmpty()){
					narration=narration+ " , ";
				}
				narration=narration+" "+  bean.getOog20() +"* 20 OOG @  USD "+ bean.getOog20RATE();
			}
			if(bean.getOog40()!=0 && bean.getOog40RATE()!=0){
				if(!narration.isEmpty()){
					narration=narration+ " , ";
				}
				narration=narration+" "+ bean.getOog40() +"* 40 OOG @  USD  "+ bean.getOog40RATE();
			}
			if(bean.getRi20()!=0 && bean.getRi20RATE()!=0){
				if(!narration.isEmpty()){
					narration=narration+ " , ";
				}
				narration=narration+" "+  bean.getRi20() +"* 20 Refer Imco @ USD "+ (bean.getRi20RATE());
			}
			
			if(bean.getRi40()!=0 && bean.getRi40RATE()!=0){
				if(!narration.isEmpty()){
					narration=narration+ " , ";
				}
				narration=narration+" "+  bean.getRi40() +"* 40 Refer Imco @  USD "+ (bean.getRi40RATE());
			}
			
			if(bean.getR20()!=0 && bean.getR20RATE()!=0){
				if(!narration.isEmpty()){
					narration=narration+ " , ";
				}
				narration=narration+" "+  bean.getR20() +"* 20 Refer  @  USD "+ (bean.getR20RATE());
			}
			
			if(bean.getR40()!=0 && bean.getR40RATE()!=0){
				if(!narration.isEmpty()){
					narration=narration+ " , ";
				}
				narration=narration+" "+  bean.getR40() +"* 40 Refer  @ USD "+ (bean.getR40RATE());
			}
			
			if(bean.getImco_20()!=0 && bean.getImco_20RATE()!=0){
				if(!narration.isEmpty()){
					narration=narration+ " , ";
				}
				narration=narration+" "+  bean.getImco_20() +"* 20 Imco @  USD "+ (bean.getImco_20RATE());
			}
			
			if(bean.getImco_40()!=0 && bean.getImco_40RATE()!=0){
				if(!narration.isEmpty()){
					narration=narration+ " , ";
				}
				narration=narration+" "+  bean.getImco_40() +"* 20 Imco @  USD "+ (bean.getImco_40RATE());
			}


			/*int iGiDtl = jdbcTemplate.update(StackInvoiceQueryUtil.SAVE_GENERAL_INVOICE_DTL, new Object[] { sInvoiceNo, slNo, "40070010",
					narration, bean.getRev(), bean.getRev()* exchargerate , null, bean.getVesselcode(), bean.getServiceCode(), bean.getExvoyage(), null, null, null, null, null,
					bean.getCurrencyCode(), null, null, null, null, "C0001", null, null

			});*/
			
			if(bean.getServiceCode() != null) {
				iGiDtl = jdbcTemplate.update(StackInvoiceQueryUtil.SAVE_GENERAL_INVOICE_DTL, new Object[] { sInvoiceNo, slNo, "40070010",
						narration, bean.getRev(), bean.getRev()* exchargerate , null, bean.getVesselcode(), bean.getServiceCode() , bean.getExvoyage(), null, null, null, null, null,
						bean.getCurrencyCode(), null, null, null, null, "C0001", null, null
	
				});
				}
			else {
				iGiDtl = jdbcTemplate.update(StackInvoiceQueryUtil.SAVE_GENERAL_INVOICE_DTL, new Object[] { sInvoiceNo, slNo, "40070010",
						narration, bean.getRev(), bean.getRev()* exchargerate , null, bean.getVesselcode(), "INDEFINITE" , bean.getExvoyage(), null, null, null, null, null,
						bean.getCurrencyCode(), null, null, null, null, "C0001", null, null
	
				});
				
			}
			
			 
				GeneralInvoiceBean	obj =new GeneralInvoiceBean();
				if ((bean.getBlRelated() == "Y") && (bean.getBl() != null)) {
					if (bean.getBl().length() > 0) {
						 	obj = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.GET_BL_POL, new Object[] { bean.getBl() },
								new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));
					}
				}
			slNo++;
			String clientType = jdbcTemplate.queryForObject(GeneralInvoiceQueryUtil.CLIENT_TYPE,new Object[]{bean.getPayeraccountCode()},String.class);
			
			String serviceType = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SERVICE_TYPE,new Object[]{"40070010"},String.class);
			
			String serviceProvided = "";
			
			if("Freight Service".equalsIgnoreCase(serviceType.trim())){
				serviceProvided = "Both";
				
			}else if(!CommonUtil.checkEmptyString(obj.getPod()).isEmpty()) {
				
				if(obj.getPod().matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH"))  //UAE PORTS check..
					serviceProvided = "domestic";
				else
					serviceProvided = "international";
			}else{
				serviceProvided = "domestic";
			}

			String tax_perc="0";
			String taxAccount="";
			List<Map<String, Object>> rows = null;
			 if(!CommonUtil.checkEmptyString(serviceProvided).isEmpty()) {
				 rows =jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_TAX,
							new Object[] { serviceType,serviceProvided,clientType });
			 }else{
				 
				 rows =jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_TAX_WITHOUT_SERVCE,
							new Object[] { serviceType,clientType });
					
			 }
		
			for (Map row : rows) {
				if(row.get("tax_type") != null){
					tax_perc=row.get("tax_perc").toString().trim();
					taxAccount=row.get("tax_account_id").toString().trim();
				}
			}
			
			double tctax =  bean.getRev()* exchargerate * ( Double.parseDouble(tax_perc) / 100 ) ;
			
			double bctax =   bean.getRev() * ( Double.parseDouble(tax_perc) / 100 );
			
			
			  jdbcTemplate.update(StackInvoiceQueryUtil.SAVE_GENERAL_INVOICE_DTL, new Object[] { sInvoiceNo, slNo,taxAccount, "40070010",
					 bctax, tctax , null, bean.getVesselcode(), bean.getServiceCode(), bean.getVoyage(), null, null, null, null, null,
					bean.getCurrencyCode(), null, null, null, null, "C0001", null, null

			});
			
				slNo++;
			if (iGiDtl > 0)
				isSuccess = true;
			else
				isSuccess = false;

		} catch (Exception e) {
			e.printStackTrace();

		}
		return isSuccess;
	}

	public String generateGeneralInvoiceNo(String sLocation) {

		String sInvoiceNo = "";
		String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		sLocation = sLocation.substring(0, 2);
		String sGITerm,sStatingNo;
		int sGITermLength=0;
	
			sCurrentYear = sCurrentYear.substring(2);
			sGITerm = "GSUGI" + sCurrentYear;
			sStatingNo ="GSUGI"+ sCurrentYear+"00001";
			sGITermLength = (sGITerm.length() + 2);

		 
		
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(StackInvoiceQueryUtil.GET_GENERAL_INVOICE_NO,
				new Object[] {sGITerm,sStatingNo, sGITerm,sGITerm, sGITerm + '%' });
		for (Map row : rows) {
			sInvoiceNo = (String) row.get("INVOICE_NO");
		}

		return sInvoiceNo;
	}

	public String getLocationForGeneralInvoice(String sCompanyCode) {
		String sLocation = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(StackInvoiceQueryUtil.GET_GENERAL_INV_LOCATION, new Object[] { sCompanyCode });
		for (Map row : rows) {
			sLocation = (String) row.get("LOCATION");
		}
		return sLocation;
	}

	@Override
	public List<StackInvoiceBean> getBlList(String sVoyageCode, String sPol, String sCustomer) {

		List<StackInvoiceBean> lBlList = new ArrayList<>();
		try {
			lBlList = jdbcTemplate.query(StackInvoiceQueryUtil.GETBLLIST, new Object[] { sVoyageCode, sPol, sCustomer },
					new BeanPropertyRowMapper<>(StackInvoiceBean.class));

			getExchangeRate(lBlList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}
		return lBlList;

	}

	private void getExchangeRate(List<StackInvoiceBean> lBlList) {

		for (int i = 0; i < lBlList.size(); i++) {
			StackInvoiceBean objGeneralInvoiceBean = lBlList.get(i);
			lBlList = jdbcTemplate.query(StackInvoiceQueryUtil.GETEXCHANGERATE, new Object[] { objGeneralInvoiceBean.getSailingDate(),
					objGeneralInvoiceBean.getMloCode() }, new BeanPropertyRowMapper<>(StackInvoiceBean.class));

		}
	}

	@Override
	public StackInvoiceBean edit(String generalInvoiceNo) {

		StackInvoiceBean objGeneralInvoiceBean = null;
		try {
			objGeneralInvoiceBean = new StackInvoiceBean();

			objGeneralInvoiceBean = jdbcTemplate.queryForObject(StackInvoiceQueryUtil.EDITGENERALINVOICE, new Object[] { generalInvoiceNo },
					new BeanPropertyRowMapper<>(StackInvoiceBean.class));

			objGeneralInvoiceBean.setbLlist(getBlList(objGeneralInvoiceBean.getVoyage(), objGeneralInvoiceBean.getPol(),
					objGeneralInvoiceBean.getCustomerName()));
			objGeneralInvoiceBean.setCustomerList(getCustomerList());
			objGeneralInvoiceBean.setVesselList(getVesselList());
			objGeneralInvoiceBean.setVoyageList(getVoyageList(objGeneralInvoiceBean.getVesselcode()));
			objGeneralInvoiceBean.setMloList(getMloMaster(objGeneralInvoiceBean.getCustomerName(), objGeneralInvoiceBean.getPol()));
			objGeneralInvoiceBean.setPortList(getportList(objGeneralInvoiceBean.getVoyage()));
			getBlDetail(objGeneralInvoiceBean);
			objGeneralInvoiceBean = getGeneralInvoiceDetailList(objGeneralInvoiceBean);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in edit data GI", e);
		}

		return objGeneralInvoiceBean;

	}

	@Override
	public StackInvoiceBean fetchDetailList(String sBlno) {
		StackInvoiceBean objGeneralInvoiceBean = new StackInvoiceBean();
		List<StackInvoiceDetailBean> lgeneralInvoiceDetList = new ArrayList<>();
		lgeneralInvoiceDetList = jdbcTemplate.query(StackInvoiceQueryUtil.getDetailListFromSingleInv, new Object[] { sBlno },
				new BeanPropertyRowMapper<>(StackInvoiceDetailBean.class));

		objGeneralInvoiceBean.setGIDtl(lgeneralInvoiceDetList);

		return objGeneralInvoiceBean;
	}

	private StackInvoiceBean getGeneralInvoiceDetailList(StackInvoiceBean objGeneralInvoiceBean) {
		List<StackInvoiceDetailBean> lgeneralInvoiceDetList = new ArrayList<>();
		lgeneralInvoiceDetList = jdbcTemplate.query(StackInvoiceQueryUtil.getGeneralInvoiceDetailList,
				new Object[] { objGeneralInvoiceBean.getInvoiceNo() },
				new BeanPropertyRowMapper<>(StackInvoiceDetailBean.class));

		objGeneralInvoiceBean.setGIDtl(lgeneralInvoiceDetList);

		return objGeneralInvoiceBean;
	}

	private void getBlDetail(StackInvoiceBean objGeneralInvoiceBean) {
		if (objGeneralInvoiceBean.getBlRelated().equalsIgnoreCase("Y")) {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(StackInvoiceQueryUtil.VIEWUPDATEBL,
					new Object[] { objGeneralInvoiceBean.getInvoiceNo() });

			for (Map row : rows) {
				objGeneralInvoiceBean.setBl(row.get("bl_no").toString());
			}

		}

	}

	@Override
	public List<StackInvoiceBean> getCompanyList() {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		List<StackInvoiceBean> lCompanyList = new ArrayList<>();
		try {
			lCompanyList = jdbcTemplate.query(StackInvoiceQueryUtil.GETCOMPANYUSERLIST, new Object[] { userId },
					new BeanPropertyRowMapper<>(StackInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}
		return lCompanyList;
	}

	@Override
	public String getCompanyCurrency(String sCompanyCode) {
		String sCompanyCurrency = "";
		try {
			sCompanyCurrency = jdbcTemplate.queryForObject(StackInvoiceQueryUtil.GET_COMPANY_CURRENCY, new Object[] { sCompanyCode }, String.class);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}

		return sCompanyCurrency;
	}

	@Override
	public PrintStackInvoiceBean getGeneralInvoiceForView(String invoiceNo) {
		PrintStackInvoiceBean objGeneralInvoiceBean = null;
		List<StackInvoiceDetailBean> lGIDetList = new ArrayList<>();
		try {
			objGeneralInvoiceBean = new PrintStackInvoiceBean();

			objGeneralInvoiceBean = jdbcTemplate.queryForObject(StackInvoiceQueryUtil.GET_GENERAL_INVOICE_HDR_VIEW, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<>(PrintStackInvoiceBean.class));

			lGIDetList = jdbcTemplate.query(StackInvoiceQueryUtil.GET_GENERAL_INVOICE_DTL_VIEW,
					new Object[] { objGeneralInvoiceBean.getInvoiceNo() }, new BeanPropertyRowMapper<>(
							StackInvoiceDetailBean.class));
			// System.out.println("GI Print amount changes");
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(StackInvoiceQueryUtil.GET_GENERAL_INVOICE_DTL_TOTAL,
					new Object[] { invoiceNo });
			for (Map row : rows) {
				objGeneralInvoiceBean.setTotalBCamount(((BigDecimal) row.get("BC_AMOUNT")).doubleValue());
				objGeneralInvoiceBean.setTotalTCamount(((BigDecimal) row.get("TC_AMOUNT")).doubleValue());
			}

			objGeneralInvoiceBean.setGiDtl(lGIDetList);
			objGeneralInvoiceBean.setTotalTCAmountInWords(CommonUtil.currencyInWords(objGeneralInvoiceBean.getTotalTCamount(),
					objGeneralInvoiceBean.getCurrencyName()));
			objGeneralInvoiceBean.setTotalBCAmountInWords(CommonUtil.currencyInWords(objGeneralInvoiceBean.getTotalBCamount(),
					objGeneralInvoiceBean.getCompanyCurrency()));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in view data GI:::", e);
		}
		return objGeneralInvoiceBean;
	}

	// code added for mail
	@Override
	public BunkerRateEmployeeBean getUserMail(String userId) {
		BunkerRateEmployeeBean objEmployeeBean = new BunkerRateEmployeeBean();
		try {
			objEmployeeBean = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_EMPLOYEE_DETAILS_FOR_MAIL, new Object[] { userId },
					new BeanPropertyRowMapper<>(BunkerRateEmployeeBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Fetching user mail::", e);
		}
		return objEmployeeBean;
	}

	@Override
	public String getPayerMail(String payerId) {
		String sPayerMail = "";
		try {
			sPayerMail = jdbcTemplate.queryForObject(StackInvoiceQueryUtil.GETPAYERMAILID, new Object[] { payerId }, String.class);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Fetching user mail::", e);
		}
		return sPayerMail;
	}

	@Override
	public ArrayList getSlotDetail(String voyage, String mloCode, String pol, String pod, String invoiceNo) {/*
																											 * List
																											 * <
																											 * SlotMessageDtlBean
																											 * >
																											 * slot_msg_cont_list
																											 * =
																											 * new
																											 * ArrayList
																											 * <
																											 * SlotMessageDtlBean
																											 * >
																											 * (
																											 * )
																											 * ;
																											 * try
																											 * {
																											 * voyagewithdir
																											 * =
																											 * getVoyageforslot
																											 * (
																											 * voyage
																											 * ,
																											 * pol
																											 * )
																											 * ;
																											 * 
																											 * try
																											 * {
																											 * slot_msg_cont_list
																											 * =
																											 * jdbcTemplate
																											 * .
																											 * query
																											 * (
																											 * GeneralInvoiceQueryUtil
																											 * .
																											 * GETCOMPANYUSERLIST
																											 * ,
																											 * new
																											 * Object
																											 * [
																											 * ]
																											 * {
																											 * userId
																											 * }
																											 * ,
																											 * new
																											 * BeanPropertyRowMapper
																											 * <
																											 * SlotMessageDtlBean
																											 * >
																											 * (
																											 * SlotMessageDtlBean
																											 * .
																											 * class
																											 * )
																											 * )
																											 * ;
																											 * 
																											 * }
																											 * catch
																											 * (
																											 * DataAccessException
																											 * e
																											 * )
																											 * {
																											 * LOGGER
																											 * .
																											 * error
																											 * (
																											 * "Error in Port LIST"
																											 * ,
																											 * e
																											 * )
																											 * ;
																											 * }
																											 * 
																											 * PreparedStatement
																											 * pst
																											 * =
																											 * connection
																											 * .
																											 * prepareStatement
																											 * (
																											 * slotmsgquery
																											 * )
																											 * ;
																											 * rs
																											 * =
																											 * pst
																											 * .
																											 * executeQuery
																											 * (
																											 * )
																											 * ;
																											 * while
																											 * (
																											 * rs
																											 * .
																											 * next
																											 * (
																											 * )
																											 * )
																											 * {
																											 * SlotMessageDtl
																											 * slotMessageDtl
																											 * =
																											 * new
																											 * SlotMessageDtl
																											 * (
																											 * )
																											 * ;
																											 * slotMessageDtl
																											 * .
																											 * setSlot_dtl_id
																											 * (
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 1
																											 * )
																											 * )
																											 * ;
																											 * slotMessageDtl
																											 * .
																											 * setVessel
																											 * (
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 2
																											 * )
																											 * )
																											 * ;
																											 * slotMessageDtl
																											 * .
																											 * setVoyage_id
																											 * (
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 3
																											 * )
																											 * )
																											 * ;
																											 * slotMessageDtl
																											 * .
																											 * setMlo
																											 * (
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 4
																											 * )
																											 * )
																											 * ;
																											 * slotMessageDtl
																											 * .
																											 * setPol
																											 * (
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 5
																											 * )
																											 * )
																											 * ;
																											 * slotMessageDtl
																											 * .
																											 * setPod
																											 * (
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 6
																											 * )
																											 * )
																											 * ;
																											 * 
																											 * /
																											 * /
																											 * String
																											 * voyagewithdir
																											 * =
																											 * getVoyageforslot
																											 * (
																											 * pst1
																											 * ,
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 3
																											 * )
																											 * ,
																											 * /
																											 * /
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 5
																											 * )
																											 * )
																											 * ;
																											 * slotMessageDtl
																											 * .
																											 * setVoyageIdwithdir
																											 * (
																											 * voyagewithdir
																											 * )
																											 * ;
																											 * 
																											 * slotMessageDtl
																											 * .
																											 * setSail_date
																											 * (
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 7
																											 * )
																											 * )
																											 * ;
																											 * slotMessageDtl
																											 * .
																											 * setContainer_NO
																											 * (
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 8
																											 * )
																											 * )
																											 * ;
																											 * slotMessageDtl
																											 * .
																											 * setSize
																											 * (
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 9
																											 * )
																											 * )
																											 * ;
																											 * slotMessageDtl
																											 * .
																											 * setStowage
																											 * (
																											 * rs
																											 * .
																											 * getLong
																											 * (
																											 * 10
																											 * )
																											 * )
																											 * ;
																											 * slotMessageDtl
																											 * .
																											 * setWeight
																											 * (
																											 * rs
																											 * .
																											 * getDouble
																											 * (
																											 * 11
																											 * )
																											 * )
																											 * ;
																											 * slotMessageDtl
																											 * .
																											 * setContr_type
																											 * (
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 12
																											 * )
																											 * )
																											 * ;
																											 * slotMessageDtl
																											 * .
																											 * setClas
																											 * (
																											 * trim
																											 * (
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 13
																											 * )
																											 * )
																											 * )
																											 * ;
																											 * /
																											 * /
																											 * Imco
																											 * Class
																											 * slotMessageDtl
																											 * .
																											 * setSetting
																											 * (
																											 * trim
																											 * (
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 14
																											 * )
																											 * )
																											 * )
																											 * ;
																											 * /
																											 * /
																											 * Refer
																											 * Temp
																											 * slotMessageDtl
																											 * .
																											 * setRemarks
																											 * (
																											 * trim
																											 * (
																											 * rs
																											 * .
																											 * getString
																											 * (
																											 * 15
																											 * )
																											 * )
																											 * )
																											 * ;
																											 * slot_msg_cont_list
																											 * .
																											 * add
																											 * (
																											 * slotMessageDtl
																											 * )
																											 * ;
																											 * }
																											 * 
																											 * }
																											 * catch
																											 * (
																											 * SQLException
																											 * sqle
																											 * )
																											 * {
																											 * throw
																											 * sqle
																											 * ;
																											 * 
																											 * }
																											 */
		return null;

	}

	@Override
	public boolean reverseInvoice(String invoiceNo) {
		Connection connection = null;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
		String  year = jdbcTemplate.queryForObject(StackInvoiceQueryUtil.GET_YEAR,new Object[]{},String.class);

			connection = jdbcTemplate.getDataSource().getConnection();
			CallableStatement cs1 = connection.prepareCall("{call sp_reverse_general_inv('"+invoiceNo+"','"+year+"','"+userId+"')}");
			cs1.execute();
			cs1.close();

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		} finally {
			if (connection != null)
				try {
					connection.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}
		return true;
	}

}
