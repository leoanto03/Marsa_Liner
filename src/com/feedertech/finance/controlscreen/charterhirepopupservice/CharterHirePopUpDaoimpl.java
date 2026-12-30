package com.feedertech.finance.controlscreen.charterhirepopupservice;
import java.io.File;
import java.util.ArrayList;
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
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.vesselapproval.VesselApprovalQueryUtil;
@Repository
public class CharterHirePopUpDaoimpl implements  CharterHirePopUpDao {
	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<CharterHirePopUpListBean> getList(String no) throws Exception {
		List<CharterHirePopUpListBean> bean = new ArrayList<>();
		CharterHirePopUpListBean bean1 = new CharterHirePopUpListBean();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			
			String query1 = "  with a as (  "
					+ "  select   case when approved_status is not null  then 'Approved' when approved_status is  null  then 'Not Approved' end as approvedstatus,charter_no srno ,a.charterhire_code charterhire_code,charterStmtCode,      	  to_char(charter_From_Period,'dd/mm/yyyy hh24:mi') charter_From_Period,to_char(charter_To_Period,'dd/mm/yyyy hh24:mi') charter_To_Period,      	   round(coalesce(charter_Amount,'0')::numeric,2) charter_Amount ,round(coalesce(Comm_Lash,'0')::numeric,2) Comm_Lash ,round( (coalesce(other,'0')::numeric+(select null_or_empty(sum(null_or_empty(amount,0)::numeric),0) from charterhire_statement_dtl csd where csd.charterstmtcode =a.charterstmtcode) )::numeric,2) other ,    	 	round(coalesce(Gross_amount,'0')::numeric,2) Gross_amount,        	   round(coalesce(a.add_comm,'0')::numeric,2) add_comm ,round(coalesce(survey,'0')::numeric,2)  survey,round(coalesce(offhire_bunker,'0')::numeric,2) offhire_bunker,        	   round(coalesce(misc_agency,'0')::numeric,2) misc_agency ,round(coalesce(net_amount,'0')::numeric,2) net_amount,round(coalesce(remitted_amount,'0')::numeric,2) remitted_amount,     	     to_char(remitted_date,'dd/mm/yyyy hh24:mi') remitted_date,split, ( null_or_empty(OTHERS_USED,'0' ) ::numeric+(select null_or_empty(sum(null_or_empty(owner_amount,'0')::numeric),0) from charterhire_statement_sub_dtl csd where csd.charterstmtcode =a.charterstmtcode) )::text  othersUsed,days, coalesce(a.tab_no,'') tab_no  ,       	  	c.vessel_approval_id,c.vessel_code,c.vessel_name,c.flag,b.charterer_code as chartererName,    	  on_hire_hfo_qty, on_hire_hfo_price,on_hire_mgo_qty,on_hire_mgo_price,   	   round(coalesce(a.communication,'0')::numeric,2) communicationS, round(coalesce(entertainment,'0')::numeric,2) entertainmentS,    	  round(coalesce(lashing,'0')::numeric,2) lashingS, round(coalesce(victualing,'0')::numeric,2) victualingS,nullif(to_char(approved_dt,'dd/mm/yyyy'),'') approved_dt,a.formulate,     	  round(coalesce(cscomevr,'0')::numeric,2) csComEvr,round(coalesce(csComEvrLash,'0')::numeric,2) csComEvrLash    from charterhire_statement a inner join vessel_approval_chrtrhire_hdr  b on a.charterhire_code=b.charter_hire_code       	  inner join vessel_approval c on c.charter_hire_code like '%' || '"+no+"' || '%'        	  where a.charterhire_code = '"+no+"' and net_amount<>'0' order by cast(CHARTERSTMTCODE as INT ) asc   	"
					+ ") ,getpin as   	(	 "
					+ " select (select vessel_code from vessel_approval_chrtrhire_hdr  where charter_hire_code ='"+no+"') vessel_code1 ,  	 voucher_no payment_order_no,to_char(voucher_dt,'dd/mm/yyyy') payment_order_dt,bc_amount pay_amountusd from cashbank_pay_hdr where voucher_no in (  	select voucher_no from cashbank_pay_dtl where allocated_bill in (  	select payment_order_no from payment_order where pur_inv_no in (  	select distinct purchase_inv_no from purchase_invoice_dtl where act_name='10070004' and vessel in (  	select vessel_code from vessel_approval_chrtrhire_hdr  where charter_hire_code ='"+no+"')))   and   voucher_no not in (select distinct voucher_no from (  select * from cashbank_pay_hdr where voucher_no  in (select actual_voucher_no from cashbank_pay_hdr where nullif(actual_voucher_no,'') is not null)  union  select * from cashbank_pay_hdr where nullif(actual_voucher_no,'') is not null  and nullif(actual_voucher_no,'')  in (select  voucher_no from cashbank_pay_hdr )) t   ))  	"
					+ ") ,filterbasedonDate as ( 	"
					+ "  	select a.*,a.vessel_code vessel_code1,coalesce((select payment_order_no from getpin b where a.vessel_code=b.vessel_code1 and net_amount=pay_amountusd and  "
				+ " payment_order_dt::date >=charter_From_Period::date   and payment_order_dt::date<=charter_to_Period::date order by payment_order_no limit 1 ),"
				+ " (select payment_order_no from getpin b where a.vessel_code=b.vessel_code1 and net_amount=pay_amountusd and payment_order_dt::date >=charter_From_Period::date+ (interval '3 day')  and payment_order_dt::date<=charter_to_Period::date+ (interval '3 day') order by payment_order_no limit 1 )) payment_order_no ,"
				+ " coalesce((select payment_order_dt from getpin b where a.vessel_code=b.vessel_code1 and net_amount=pay_amountusd and payment_order_dt::date >=charter_From_Period::date   and payment_order_dt::date<=charter_to_Period::date order by payment_order_no limit 1 ),"
				+ " (select payment_order_dt from getpin b where a.vessel_code=b.vessel_code1 and net_amount=pay_amountusd and payment_order_dt::date >=charter_From_Period::date+ (interval '3 day')  and payment_order_dt::date<=charter_to_Period::date+ (interval '3 day') order by payment_order_no limit 1 )) payment_order_dt,"
				+ " coalesce((select pay_amountusd from getpin b where a.vessel_code=b.vessel_code1 and net_amount=pay_amountusd and payment_order_dt::date >=charter_From_Period::date   and payment_order_dt::date<=charter_to_Period::date order by payment_order_no limit 1 ),"
				+ " (select pay_amountusd from getpin b where a.vessel_code=b.vessel_code1 and net_amount=pay_amountusd and payment_order_dt::date >=charter_From_Period::date+ (interval '3 day')  and payment_order_dt::date<=charter_to_Period::date+ (interval '3 day') order by payment_order_no limit 1 )) pay_amountusd "
				+ " from a a where approvedstatus='Approved' order by srno asc "
					+ ") ,getremaingData as (  	"
					+ " select a.*,''::text vessel_code1,''::text  payment_order_no ,''::text payment_order_dt,'0'::numeric as pay_amountusd from a where a.charterstmtcode not in (select charterstmtcode from filterbasedonDate)  	 "
					+ ")select * from (  SELECT a.approvedstatus,a.srno charter_no,a.charterhire_code,charterstmtcode,charter_from_period,charter_to_period,charter_amount,comm_lash,  other,gross_amount,add_comm,survey,offhire_bunker,misc_agency,net_amount,remitted_amount,remitted_date,split,othersused,days,tab_no,vessel_approval_id,vessel_code,  	vessel_name,flag,charterername,on_hire_hfo_qty,on_hire_hfo_price,on_hire_mgo_qty,on_hire_mgo_price,communications,entertainments,lashings,victualings,approved_dt,formulate,  	vessel_code1,string_agg( payment_order_no,',') payment_order_no,string_agg( payment_order_dt,',') payment_order_dt,string_agg( coalesce(pay_amountusd,0)::text,',') pay_amountusd ,csComEvr,csComEvrLash  FROM filterbasedonDate a group by a.approvedstatus,a.srno,a.charterhire_code,charterstmtcode,charter_from_period,charter_to_period,charter_amount,comm_lash,  	other,gross_amount,add_comm,survey,offhire_bunker,misc_agency,net_amount,remitted_amount,remitted_date,split,othersused,days,tab_no,vessel_approval_id,vessel_code,  	vessel_name,flag,charterername,on_hire_hfo_qty,on_hire_hfo_price,on_hire_mgo_qty,on_hire_mgo_price,communications,entertainments,lashings,victualings,approved_dt,formulate,  	vessel_code1,csComEvr,csComEvrLash   "
					+ " UNION  "
					+ " SELECT a.approvedstatus,a.srno,a.charterhire_code,charterstmtcode,charter_from_period,charter_to_period,charter_amount,comm_lash, other,gross_amount,add_comm,survey,offhire_bunker,misc_agency,net_amount,remitted_amount,remitted_date,split,othersused,days,tab_no,vessel_approval_id,vessel_code, 	vessel_name,flag,charterername,on_hire_hfo_qty,on_hire_hfo_price,on_hire_mgo_qty,on_hire_mgo_price,communications,entertainments,lashings,victualings,approved_dt,formulate, 	vessel_code1,string_agg( payment_order_no,',') payment_order_no,string_agg( payment_order_dt,',') payment_order_dt,string_agg( coalesce(pay_amountusd,0)::text,','),csComEvr,csComEvrLash    FROM getremaingData a group by a.approvedstatus,a.srno,a.charterhire_code,charterstmtcode,charter_from_period,charter_to_period,charter_amount,comm_lash, 	other,gross_amount,add_comm,survey,offhire_bunker,misc_agency,net_amount,remitted_amount,remitted_date,split,othersused,days,tab_no,vessel_approval_id,vessel_code, 	vessel_name,flag,charterername,on_hire_hfo_qty,on_hire_hfo_price,on_hire_mgo_qty,on_hire_mgo_price,communications,entertainments,lashings,victualings,approved_dt,formulate, vessel_code1,csComEvr,csComEvrLash  ) t  order by SUBSTRING(charter_no FROM '([0-9]+)')::BIGINT asc,charter_from_period::timestamp  ";
			
			
//			String query1 =""
//					+ "with a as ( "
//					+ "						 select case when approved_status is not null  then"
//					+ " 'Approved' when approved_status is  null  then 'Not Approved' end as approvedstatus ,"
//					+ "charter_no ,a.charterhire_code ,charterstmtcode , "
//					+ "						 	  to_char(charter_From_Period,'dd/mm/yyyy hh24:mi') charter_From_Period,to_char(charter_To_Period,'dd/mm/yyyy hh24:mi') charter_To_Period, "
//					+ "						 	   round(coalesce(charter_Amount,'0')::numeric,2) charter_Amount ,round(coalesce(Comm_Lash,'0')::numeric,2) Comm_Lash , "
//					+ " round( (coalesce(other,'0')::numeric+(select null_or_empty(sum(amount::numeric),0) from charterhire_statement_dtl csd where csd.charterstmtcode =a.charterstmtcode) )::numeric,2) other, "
//					+ "						 	 	round(coalesce(Gross_amount,'0')::numeric,2) Gross_amount, "
//					+ "						 	   round(coalesce(a.add_comm,'0')::numeric,2) add_comm ,round(coalesce(survey,'0')::numeric,2)  survey,round(coalesce(offhire_bunker,'0')::numeric,2) offhire_bunker, "
//					+ "						 	   round(coalesce(misc_agency,'0')::numeric,2) misc_agency ,round(coalesce(net_amount,'0')::numeric,2) net_amount,round(coalesce(remitted_amount,'0')::numeric,2) remitted_amount, "
//					+ "						 	     to_char(remitted_date,'dd/mm/yyyy hh24:mi') remitted_date,split, "
//					+ "( null_or_empty(OTHERS_USED,'0' ) ::numeric+(select null_or_empty(sum(null_or_empty(owner_amount,'0')::numeric),0) from charterhire_statement_sub_dtl csd where csd.charterstmtcode =a.charterstmtcode) )::text  othersUsed ,days, coalesce(a.tab_no,'') tab_no  , "
//					+ "						 	  	c.vessel_approval_id,c.vessel_code,c.vessel_name,c.flag,b.charterer_code as chartererName, "
//					+ "						 	  on_hire_hfo_qty, on_hire_hfo_price,on_hire_mgo_qty,on_hire_mgo_price, "
//					+ "							   	   round(coalesce(a.communication,'0')::numeric,2) communicationS, round(coalesce(entertainment,'0')::numeric,2) entertainmentS, "
//					+ "						 	  round(coalesce(lashing,'0')::numeric,2) lashingS, round(coalesce(victualing,'0')::numeric,2) victualingS,nullif(to_char(approved_dt,'dd/mm/yyyy'),'') approved_dt,"
//					+ "							round(coalesce(cscomevr,'0')::numeric,2) csComEvr,round(coalesce(csComEvrLash,'0')::numeric,2) csComEvrLash   "
//					+ "						 	     from charterhire_statement a inner join vessel_approval_chrtrhire_hdr  b on a.charterhire_code=b.charter_hire_code "
//					+ "						 	  inner join vessel_approval c on c.charter_hire_code like '%' || '"+no+"' || '%' "
//					+ "						 	  left join charter_remitted_records d on charterStmtCode::numeric=charterstmt_code and a.charterhire_code=d.charterhire_code "
//					+ "						 	  where a.charterhire_code =  '"+no+"' and net_amount<>'0' order by cast(CHARTERSTMTCODE as INT ) asc "
//					+ "					 	) ,getpin as "
//					+ "					 	( "
//					+ "					 	 select (select vessel_code from vessel_approval_chrtrhire_hdr  where charter_hire_code = '"+no+"') vesselcode , "
//					+ "					 	 voucher_no payment_order_no,to_char(voucher_dt,'dd/mm/yyyy') payment_order_dt,bc_amount pay_amountusd from cashbank_pay_hdr where voucher_no in ( "
//					+ "					 	select voucher_no from cashbank_pay_dtl where allocated_bill in ( "
//					+ "					 	select payment_order_no from payment_order where pur_inv_no in ( "
//					+ "					 	select distinct purchase_inv_no from purchase_invoice_dtl where act_name='10070004' and vessel in ( "
//					+ "					 	select vessel_code from vessel_approval_chrtrhire_hdr  where charter_hire_code = '"+no+"'))  order by payment_order_dt asc )) "
//					+ "					 	) ,filterbasedonDate as ( "
//					+ "					 	select a.*,b.* from a a left outer join  getpin b on a.vessel_code=b.vesselcode "
//					+ "					 	where charter_From_Period::date between (select to_char(to_timestamp( payment_order_dt,'dd/mm/yyyy hh24:mi')-interval  '2'  day,'dd/mm/yyyy hh24:mi'))::date and "
//					+ "					 	 (select to_char(to_timestamp( payment_order_dt,'dd/mm/yyyy hh24:mi') + interval  '2'  day,'dd/mm/yyyy hh24:mi'))::date order by charter_no asc "
//					+ "					 	 ) ,getremaingData as ( "
//					+ "					 	 select a.*,''::text vesselcode,''::text  payment_order_no ,''::text payment_order_dt,'0'::numeric as pay_amountusd from a where a.charterstmtcode not in (select charterstmtcode from filterbasedonDate) "
//					+ "					 	 )select * from ( "
//					+ "								  	 select * from filterbasedonDate union select * from getremaingData) t  order by  charterstmtcode   asc";
	
		
			

			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(query1);

/*			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(VesselApprovalQueryUtil.GET_CHARTER_HIRE_Stmt,new Object[] { charterHireCode,charterHireCode,charterHireCode,charterHireCode });
*/			for (Map<String, Object> row : lRows) {
	             CharterHirePopUpListBean objVACharterHireStmtBean = new CharterHirePopUpListBean();
				
				Double grossAmount= Double.valueOf(row.get("charter_Amount").toString())+
						Double.valueOf(row.get("communicationS").toString())+
						Double.valueOf(row.get("entertainmentS").toString())+Double.valueOf(row.get("lashingS").toString())+
						Double.valueOf(row.get("victualingS").toString())+Double.valueOf(row.get("other").toString());
				Double minusAmount= Double.valueOf(row.get("add_comm").toString())+Double.valueOf(row.get("offhire_bunker").toString())+
						Double.valueOf(row.get("misc_agency").toString())+Double.valueOf(row.get("survey").toString());
			//	objVACharterHireStmtBean.setSrno(Integer.parseInt(row.get("srno").toString()));
				objVACharterHireStmtBean.setSrno((String) row.get("charter_no"));
				objVACharterHireStmtBean.setApprovedstatus((String) row.get("approvedstatus"));
				objVACharterHireStmtBean.setCharterHireCode((String) row.get("charterhire_code"));
				objVACharterHireStmtBean.setCharterHireStmtCode((String) row.get("charterstmtcode"));
				objVACharterHireStmtBean.setCharter_From_Period((String) row.get("charter_From_Period"));
				objVACharterHireStmtBean.setCharter_To_Period((String) row.get("charter_To_Period"));
				objVACharterHireStmtBean.setCharter_Amount(Double.valueOf(row.get("charter_Amount").toString()));
				objVACharterHireStmtBean.setComm_Lash(Double.valueOf(row.get("Comm_Lash").toString()));
				objVACharterHireStmtBean.setOther(Double.valueOf(row.get("other").toString()));
				objVACharterHireStmtBean.setOthersUsed( (row.get("othersUsed").toString()) );
				objVACharterHireStmtBean.setGross_amount(CommonExcelUtils.truncateDecimal(grossAmount).doubleValue());
				objVACharterHireStmtBean.setAdd_comm(Double.valueOf(row.get("add_comm").toString()));
				objVACharterHireStmtBean.setSurvey(Double.valueOf(row.get("survey").toString()));
				objVACharterHireStmtBean.setOffhire_bunker(Double.valueOf(row.get("offhire_bunker").toString()));
				objVACharterHireStmtBean.setMisc_agency(Double.valueOf(row.get("misc_agency").toString()));
				objVACharterHireStmtBean.setNet_amount(Double.valueOf(row.get("net_amount").toString()));
				/*objVACharterHireStmtBean.setRemitted_amount(Double.valueOf(row.get("pay_amountusd").toString()));*/
				objVACharterHireStmtBean.setRemitted_amount(row.get("pay_amountusd").toString());
				objVACharterHireStmtBean.setRemitted_date(CommonUtil.returnEmptyForNull((String)row.get("payment_order_no")) +" / "+CommonUtil.returnEmptyForNull((String)row.get("payment_order_dt")));
				objVACharterHireStmtBean.setTabNo(CommonUtil.returnEmptyForNull((String) row.get("tab_no")));
				objVACharterHireStmtBean.setDays(Double.parseDouble((String.valueOf(row.get("days")))));
				objVACharterHireStmtBean.setVesselApprovalId(Integer.parseInt((String.valueOf(row.get("vessel_approval_id")))));
				objVACharterHireStmtBean.setVesselcode(CommonUtil.returnEmptyForNull((String) row.get("vessel_code")));
				objVACharterHireStmtBean.setVesselName(CommonUtil.returnEmptyForNull((String) row.get("vessel_name")));
				objVACharterHireStmtBean.setFlag(CommonUtil.returnEmptyForNull((String) row.get("flag"))); 
				objVACharterHireStmtBean.setChartererName(CommonUtil.returnEmptyForNull((String) row.get("chartererName"))); 
				
				objVACharterHireStmtBean.setCommunicationS(Double.valueOf(row.get("communicationS").toString()));
				objVACharterHireStmtBean.setEntertainmentS(Double.valueOf(row.get("entertainmentS").toString()));
				objVACharterHireStmtBean.setLashingS(Double.valueOf(row.get("lashingS").toString()));
				objVACharterHireStmtBean.setVictualingS(Double.valueOf(row.get("victualingS").toString()));
				objVACharterHireStmtBean.setVoucherNo(CommonUtil.returnEmptyForNull((String)row.get("payment_order_no")));
				objVACharterHireStmtBean.setRemittanceDate(CommonUtil.returnEmptyForNull((String)row.get("approved_dt")));
				objVACharterHireStmtBean.setFormulateCheck(CommonUtil.returnEmptyForNull((String)row.get("formulate")));
				objVACharterHireStmtBean.setCsComEvr(Double.valueOf(row.get("csComEvr").toString()));
				objVACharterHireStmtBean.setCsComEvrLash(Double.valueOf(row.get("csComEvrLash").toString()));
				
				bean.add(objVACharterHireStmtBean);
			}
		
		
		
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	@Override
	public List<CharterHirePopUpListBean> getCalculationList(String no) throws Exception {
		List<CharterHirePopUpListBean> bean = new ArrayList<>();
		CharterHirePopUpListBean bean1 = new CharterHirePopUpListBean();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			bean = jdbcTemplate.query(CharterHirePopUpQueryUtil.Calculation_list, 
					new BeanPropertyRowMapper<>(CharterHirePopUpListBean.class), new Object[]{no});
	
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	@Override
	public CharterHirePopUpBean insert(CharterHirePopUpBean bean) throws Exception {
		Boolean isSuccess = false;
		// TODO Auto-generated method stub
		CharterHirePopUpBean beanlist = new CharterHirePopUpBean();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			String splitId="";
			String query = "set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			int	splitIdchk = jdbcTemplate.queryForObject(CharterHirePopUpQueryUtil.GET_DUPLICATE,
					new Object [] { bean.getSrno(), bean.getCharterHireCode()},Integer.class);
		
		if(splitIdchk>0){
			try{
				splitId =   jdbcTemplate.queryForObject(VesselApprovalQueryUtil.GET_SPLIT_ID, new Object[] { bean.getSrno(), bean.getCharterHireCode()}, String.class);
			}catch (Exception e){
				e.printStackTrace();
			}
		   }
			if(splitIdchk<0){
				splitId = null;
			}
			
			
			
			String charterNo="";
			charterNo=jdbcTemplate.queryForObject(CharterHirePopUpQueryUtil.ICD_NO, String.class);
			
				jdbcTemplate.update(CharterHirePopUpQueryUtil.INSERT_HDR,charterNo,
	     	bean.getFromDate(),bean.getToDate(), bean.getCharterAmount(),
	     	bean.getAdd_comm(),bean.getOffhire_bunker(),bean.getLashingS(),
	     	bean.getCommunicationS(),
			bean.getEntertainmentS(),bean.getSrno(),bean.getFormulate(),
			bean.getVesselcode(),bean.getTabNo(),bean.getCharterHireCode(),bean.getNet_amount(),
			bean.getMiscAmount(), bean.getFromDate() ,bean.getToDate(), splitId ,bean.getCsComEvr(),bean.getCsComEvrLash(),bean.getCsBunkerRemarks() );
			int k = 0;
			for (CharterHirePopUpBean dtl : bean.getChDtl()) {
				k = 1;

				int i = jdbcTemplate.update(CharterHirePopUpQueryUtil.INSERT_DTL,charterNo,
						dtl.getExpenses(),dtl.getNewamount(),
						dtl.getDetails()
						);

				k++;

			}
			for (CharterHirePopUpBean dtl : bean.getChDtl1()) {
				int i = jdbcTemplate.update(CharterHirePopUpQueryUtil.INSERT_SUB_DTL, charterNo, dtl.getExpenses(),dtl.getNewamount(),
						dtl.getDetails());
				k++;
			}
			isSuccess = true;
			beanlist.setIsSuccess(isSuccess);
			beanlist.setCharterstmtcode(charterNo);
			}catch (DataAccessException e) {
				e.printStackTrace();
				isSuccess = false;
				beanlist.setMessage("Error in save :" + e.getMessage());
			}
		UserLog userLog = userlogDao.userLogForInsert(bean, bean.getCharterHireCode(), userDetails.getUserId());
		auditLogDao.auditLogForInsert(bean, userLog, null);
		return beanlist;
		}
	
	@Override
	public void insertFiles(String dbCode,String filename, String path) {
	
			try {
//				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
				jdbcTemplate.update(CharterHirePopUpQueryUtil.INSERT_FILES, new Object[] {  dbCode,filename, path });

			} catch (Exception se) {
				se.printStackTrace();
				throw se;
			}

		}
	
	////edit
	@Override
	public CharterHirePopUpBean edit(String no) throws Exception {
		CharterHirePopUpBean bean = new CharterHirePopUpBean();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			bean = jdbcTemplate.queryForObject(CharterHirePopUpQueryUtil.EDIT_HDR,
							new Object[] { no },
							new BeanPropertyRowMapper<>(CharterHirePopUpBean.class));	
			List<CharterHirePopUpBean> dtllistBean = jdbcTemplate.query(CharterHirePopUpQueryUtil.EDIT_DTL,new Object[]
					{no},new BeanPropertyRowMapper<>(CharterHirePopUpBean.class));	
			
			List<CharterHirePopUpBean> dtllistBean1 = jdbcTemplate.query(CharterHirePopUpQueryUtil.EDIT_DTL1,new Object[]
					{no},new BeanPropertyRowMapper<>(CharterHirePopUpBean.class));	
			
			bean.setChDtl(dtllistBean);
			bean.setChDtl1(dtllistBean1);
			bean.setFiles(fetchFileName(no));
		//	bean.setCharterHirePopUpBean(bean);
		
			
		}catch (DataAccessException e) {
			e.printStackTrace();
		}
		return bean;
	}	
	
	public static List<CharterHirePopUpBean> fetchFileName(String id) {

		List<CharterHirePopUpBean> quotCharges = new ArrayList<>();
		try {
			String filepath = ConfigurationProps.exportFilesPath + "/" + id;
			File folder = new File(filepath);
			if (folder.listFiles() != null) {
				for (File fileEntry : folder.listFiles()) {
					if (fileEntry.isDirectory()) {

					} else {
						CharterHirePopUpBean bean = new CharterHirePopUpBean();
						bean.setFilename(fileEntry.getName());
						bean.setFilepath(ConfigurationProps.exportFilesPath + "/" + id);
						bean.setCharterstmtcode(id);
						quotCharges.add(bean);

					}
				}
			}

			/*
			 * List<Map<String, Object>> rows =
			 * jdbcTemplate.queryForList(QuotationQueryUtil.GET_Files, new
			 * Object[] { quotationNo }); for (Map row : rows) {
			 * QuotationFileBean bean=new QuotationFileBean();
			 * bean.setFilename(String.valueOf(row.get("file_name")).trim());
			 * bean.setQuotation(quotationNo); quotCharges.add(bean); }
			 */

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}
	@Override
	public CharterHirePopUpBean update(CharterHirePopUpBean bean) throws Exception {
		// TODO Auto-generated method stub
		Boolean isSuccess = false;
		CharterHirePopUpBean beanlist = new CharterHirePopUpBean();
	       UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
		
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			int i=jdbcTemplate.update(CharterHirePopUpQueryUtil.UPDATE_HDR,	bean.getFromDate(),bean.getToDate(), bean.getCharterAmount(), bean.getAdd_comm(),bean.getOffhire_bunker(),bean.getFromDate(),bean.getToDate(),bean.getLashingS(),bean.getCommunicationS(),
					bean.getEntertainmentS(),bean.getSrno(),
					bean.getFormulate(),bean.getNet_amount(),
					bean.getMiscAmount(),bean.getCsComEvr(),bean.getCsComEvrLash(),bean.getCsBunkerRemarks()  ,bean.getCharterstmtcode());
//			if(i>0) {
			int dlt1 = jdbcTemplate.update(CharterHirePopUpQueryUtil.DELETE_DTL_ROW,bean.getCharterstmtcode());
			int dlt = jdbcTemplate.update(CharterHirePopUpQueryUtil.DELETE_SUB_DTL_ROW,bean.getCharterstmtcode());
				
				int k=0;
//				if (dlt>0) {
				for (CharterHirePopUpBean dtl : bean.getChDtl()) {
					  k=1;
					
				//	String charterNoDtl=jdbcTemplate.queryForObject(CharterHirePopUpQueryUtil.ICD_DTL_NO, String.class);
					int l = jdbcTemplate.update(CharterHirePopUpQueryUtil.INSERT_DTL,bean.getCharterstmtcode(),
							dtl.getExpenses(),dtl.getNewamount(),
							dtl.getDetails()		);
				
					k++;


				}
//			}
				
				for (CharterHirePopUpBean dtl : bean.getChDtl1()) {
					  
				//	String charterNoDtl=jdbcTemplate.queryForObject(CharterHirePopUpQueryUtil.ICD_SUB_DTLNO, String.class);
					int l = jdbcTemplate.update(CharterHirePopUpQueryUtil.INSERT_SUB_DTL,bean.getCharterstmtcode(),
							dtl.getExpenses(),dtl.getNewamount(),
							dtl.getDetails());
					k++;
				}
//			}
			UserLog userLog = userlogDao.userLogForUpdate(beanlist, bean, bean.getCharterstmtcode(), userDetails.getUserId());

			isSuccess = true;
			beanlist.setCharterstmtcode(bean.getCharterstmtcode());
			beanlist.setIsSuccess(isSuccess);
		}catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			beanlist.setMessage("Error in save :" + e.getMessage());
		}	
		return beanlist;
	}
	
	@Override
	public boolean deleteStmtFile(String charterHireStmtCode,String name){
		boolean checkStatus = false;
		try{
			jdbcTemplate.update(CharterHirePopUpQueryUtil.DELETE_STMT_FILE,charterHireStmtCode,name);
			 File file = new File(ConfigurationProps.exportFilesPath+"/"+charterHireStmtCode+"/"+name); 
		        if(file.delete()) 
		        { 
//		            System.out.println("File deleted successfully"); 
		        } 
			checkStatus = true;
		}catch(Exception e){
			e.printStackTrace();
		}
		return checkStatus;
	}
	
}
