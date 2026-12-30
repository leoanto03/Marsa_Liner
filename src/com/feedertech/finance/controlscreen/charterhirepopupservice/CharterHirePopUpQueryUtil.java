package com.feedertech.finance.controlscreen.charterhirepopupservice;

public class CharterHirePopUpQueryUtil {

	public static final String INSERT_HDR = "insert into charterhire_statement (charterstmtcode,charter_from_period,charter_to_period,charter_amount,add_comm,offhire_bunker,lashing,communication,entertainment,charter_no,formulate,vessel,tab_no ,charterhire_code, net_amount, misc_agency , days , split ,created_dt,cscomevr ,cscomevrlash ,cs_bunker_remarks) "
			 + " values(?,?::timestamp without time zone,?::timestamp without time zone,?,?,?,?,?,?,?,?,?,? ,?, ?,? , get_decimal_days(?::timestamp without time zone,?::timestamp without time zone)  , ? ,now(),?,?,?)";
				public static final String ICD_NO = " SELECT COALESCE(MAX(charterstmtcode::int) + 1, 1) FROM charterhire_statement; ";
				public static final String INSERT_DTL = "insert into charterhire_statement_dtl (charterstmtcode,expenses,amount,details) values (?,?,?,?)";
				public static final String INSERT_SUB_DTL = "insert into charterhire_statement_sub_dtl (charterstmtcode,owner_expenses,owner_amount,owner_details) values (?,?,?,?)";
				public static final String EDIT_HDR = "select vessel as vesselcode,charter_no as srno , charterstmtcode as charterstmtcode, net_amount as netAmount ,misc_agency as miscAmount, formulate as formulate,charterstmtcode as chartersmtCode,charterhire_code as charterHireCode, to_char(charter_from_period,'dd/mm/yyyy HH24:MI') as fromDate,to_char(charter_to_period,'dd/mm/yyyy HH24:MI') as toDate,entertainment as entertainment,communication as communication,lashing as lashing,offhire_bunker as offhire_bunker,add_comm as add_comm,charter_amount as charterAmount,cscomevr ,cscomevrlash ,cs_bunker_remarks csBunkerRemarks  from charterhire_statement where charterstmtcode=?";
				public static final String EDIT_DTL = "select charterstmtcode as charterstmtcode, expenses as expenses,amount as newamount,details as details from charterhire_statement_dtl where charterstmtcode=? ";
				
				
				
				
				public static final String EDIT_DTL1 ="select charterstmtcode as charterstmtcode, owner_expenses as expenses,owner_amount as newamount,owner_details as details from charterhire_statement_sub_dtl where charterstmtcode=?";
				public static final String UPDATE_HDR = " update charterhire_statement "
				+ "set charter_from_period=? ::timestamp without time zone ,"
				+ "charter_to_period =? ::timestamp without time zone ,"
				+ "charter_amount=?,add_comm=?,offhire_bunker=?,days= get_decimal_days(?::timestamp without time zone,?::timestamp without time zone) ,lashing=?,"
				+ "communication=?,entertainment=?,charter_no=?, formulate=? ,net_amount=?, misc_agency=?,cscomevr=?,cscomevrlash=?,cs_bunker_remarks=?  "
				+ " where charterstmtcode=? ";
	public static final String DELETE_DTL_ROW = "delete from charterhire_statement_dtl where charterstmtcode=?";
	public static final String DELETE_SUB_DTL_ROW = " delete from charterhire_statement_sub_dtl where charterstmtcode=? ";
	public static final String ICD_DTL_NO = "SELECT CASE WHEN MAX(charterhire_code) IS NULL THEN 'CH00001' ELSE rpad(MAX(charterhire_code),2,'CH')|| lpad(cast(cast((SUBSTRING(MAX(charterhire_code),5)) as int) + 1 as text),5,'0') END charterHireCode FROM charterhire_statement_dtl ";
	public static final String ICD_SUB_DTLNO = "SELECT CASE WHEN MAX(charterhire_code) IS NULL THEN 'CH00001' ELSE rpad(MAX(charterhire_code),2,'CH')|| lpad(cast(cast((SUBSTRING(MAX(charterhire_code),5)) as int) + 1 as text),5,'0') END charterHireCode FROM charterhire_statement_sub_dtl ";
	public static final String ICD_NO_file = "SELECT CASE WHEN MAX(charterhire_code) IS NULL THEN 'CH00001' ELSE rpad(MAX(charterhire_code),2,'CH')|| lpad(cast(cast((SUBSTRING(MAX(charterhire_code),5)) as int) + 1 as text),5,'0') END charterHireCode FROM charterhire_statement";
	public static final String GET_DUPLICATE = "select count (*) from charterhire_statement where charter_no =? and charterhire_code=? ";
	public static final String NewVessellist =  ""
			+ "select  charterhire_code as charterHireCode,days as days, charter_no as srno,charterstmtcode as charterHireStmtCode, to_char(charter_from_period , 'dd/mm/yyyy') as charter_From_Period,to_char(charter_to_period , 'dd/mm/yyyy') as charter_To_Period, charter_amount as charter_amount,add_comm as add_comm, offhire_bunker as offhire_bunker,communication as communication,entertainment as entertainment,lashing as lashing, gross_amount as grossAmount, formulate as formulateCheck,net_amount as netAmount,vessel as vesselcode , v.flag as flag,v.vessel_name as vesselName, net_amount as net_amount, tab_no as  tabNo,  case when approved_status is not null  then 'Approved' when approved_status is  null  then 'Not Approved' end as approvedstatus from charterhire_statement c join  vessel_approval v on v.vessel_code=c.vessel where vessel =?  and v.flag='O' and charterhire_code ='CH00029'   order  by charterstmtcode   asc";
	public static final String Calculation_list = "select vessel_approval_chrtrhire_dtl.charter_hire_amount::text as charter_amount ,vessel_approval_chrtrhire_dtl.communication::text as communication , vessel_approval_chrtrhire_dtl.add_comm::text as add_comm,vessel_approval_chrtrhire_dtl.entertainment::text entertainmentS ,vessel_approval_chrtrhire_dtl.lashing::text  lashingS,comevr csComEvr,comevrlash csComEvrLash    from vessel_approval_chrtrhire_dtl join VESSEL_APPROVAL_CHRTRHIRE_HDR on VESSEL_APPROVAL_CHRTRHIRE_HDR.charter_hire_code= vessel_approval_chrtrhire_dtl.charter_hire_code where "
+ " VESSEL_APPROVAL_CHRTRHIRE_HDR.vessel_code=?  order by  sr_no desc limit 1";

	public static String INSERT_FILES="insert into charterhire_statement_files (charterstmtcode, file_name , file_path) values(?,?,?)";
/*	public static String list="	select  charterhire_code as charterHireCode,days as days, charter_no as srno,"
			+ "charterstmtcode as charterHireStmtCode,"
			+ " to_char(charter_from_period , 'dd/mm/yyyy HH24:MI') as charter_From_Period,"
			+ "to_char(charter_to_period , 'dd/mm/yyyy HH24:MI') as charter_To_Period,"
			+ " charter_amount as charter_amount,add_comm as add_comm,"
			+ " offhire_bunker as offhire_bunker,communication as communication,"
			+ "entertainment as entertainment,lashing as lashing, gross_amount as grossAmount"
			+ ", formulate as formulateCheck,net_amount as netAmount,vessel as vesselcode , v.flag as flag,v.vessel_name as vesselName, net_amount as net_amount, tab_no as  tabNo,  case when approved_status is not null  then 'Approved' when approved_status is  null  then 'Not Approved' end as approvedstatus from charterhire_statement c join  vessel_approval v on v.vessel_code=c.vessel where vessel =?   order  by charterstmtcode   asc"   ;
*/
	
	public static String list= "with a as ( "
			+ "			 select case when approved_status is not null  then 'Approved' when approved_status is  null  then 'Not Approved' end as approvedstatus ,charter_no   srno,a.charterhire_code charterHireCode,charterstmtcode as charterHireStmtCode, "
			+ "			 	  to_char(charter_From_Period,'dd/mm/yyyy hh24:mi') charter_From_Period,to_char(charter_To_Period,'dd/mm/yyyy hh24:mi') charter_To_Period, "
			+ "			 	   round(coalesce(charter_Amount,'0')::numeric,2) charter_Amount ,round(coalesce(Comm_Lash,'0')::numeric,2) Comm_Lash ,round(coalesce(other,'0')::numeric,2) other, "
			+ "			 	  "
			+ "			 	 	round(coalesce(Gross_amount,'0')::numeric,2) Gross_amount, "
			+ "			 	   round(coalesce(a.add_comm,'0')::numeric,2) add_comm ,round(coalesce(survey,'0')::numeric,2)  survey,round(coalesce(offhire_bunker,'0')::numeric,2) offhire_bunker, "
			+ "			 	   round(coalesce(misc_agency,'0')::numeric,2) misc_agency ,round(coalesce(net_amount,'0')::numeric,2) net_amount,round(coalesce(remitted_amount,'0')::numeric,2) remitted_amount, "
			+ "			 	     to_char(remitted_date,'dd/mm/yyyy hh24:mi') remitted_date,split,coalesce(OTHERS_USED,'0') othersUsed,days, coalesce(a.tab_no,'') tab_no  , "
			+ "			 	  	c.vessel_approval_id,c.vessel_code,c.vessel_name,c.flag,b.charterer_code as chartererName, "
			+ "			 	  on_hire_hfo_qty, on_hire_hfo_price,on_hire_mgo_qty,on_hire_mgo_price, "
			+ "				   	   round(coalesce(a.communication,'0')::numeric,2) communicationS, round(coalesce(entertainment,'0')::numeric,2) entertainmentS, "
			+ "			 	  round(coalesce(lashing,'0')::numeric,2) lashingS, round(coalesce(victualing,'0')::numeric,2) victualingS,nullif(to_char(approved_dt,'dd/mm/yyyy'),'') approved_dt "
			+ "			 	     from charterhire_statement a inner join vessel_approval_chrtrhire_hdr  b on a.charterhire_code=b.charter_hire_code "
			+ "			 	  inner join vessel_approval c on c.charter_hire_code like '%' || ? || '%' "
			+ "			 	  left join charter_remitted_records d on charterStmtCode::numeric=charterstmt_code and a.charterhire_code=d.charterhire_code "
			+ "			 	  where a.charterhire_code = ? and net_amount<>'0' order by cast(CHARTERSTMTCODE as INT ) asc "
			+ "		 	) ,getpin as "
			+ "		 	( "
			+ "		 	 select (select vessel_code from vessel_approval_chrtrhire_hdr  where charter_hire_code =?) vesselcode , "
			+ "		 	 voucher_no payment_order_no,to_char(voucher_dt,'dd/mm/yyyy') payment_order_dt,bc_amount pay_amountusd from cashbank_pay_hdr where voucher_no in ( "
			+ "		 	select voucher_no from cashbank_pay_dtl where allocated_bill in ( "
			+ "		 	select payment_order_no from payment_order where pur_inv_no in ( "
			+ "		 	select distinct purchase_inv_no from purchase_invoice_dtl where act_name='10070004' and vessel in ( "
			+ "		 	select vessel_code from vessel_approval_chrtrhire_hdr  where charter_hire_code =?))  order by payment_order_dt asc )) "
			+ "		 	) ,filterbasedonDate as ( "
			+ "		 	select a.*,b.* from a a left outer join  getpin b on a.vessel_code=b.vesselcode "
			+ "		 	where payment_order_dt::date >charter_From_Period::date+ (interval '2 day')  and payment_order_dt::date<=charter_to_Period::date+ (interval '2 day') order by srno asc "
			+ "		 	 ) ,getremaingData as ( "
			+ "		 	 select a.*,''::text vesselcode,''::text  payment_order_no ,''::text payment_order_dt,'0'::numeric as pay_amountusd from a where a.charterHireStmtCode not in (select charterHireStmtCode from filterbasedonDate) "
			+ "		 	 )select * from ( "
			+ "					  	 select * from filterbasedonDate union select * from getremaingData) t  order by  charterHireStmtCode   asc";
	
	public static final String DELETE_STMT_FILE = "delete from charterhire_statement_files where charterstmtcode =? and file_name  =? ";
	
	
}
