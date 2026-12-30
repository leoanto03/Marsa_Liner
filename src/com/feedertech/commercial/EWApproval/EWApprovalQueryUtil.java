package com.feedertech.commercial.EWApproval;

public class EWApprovalQueryUtil {

	public static final String GET_HM_APPROVAL_LIST = "SELECT im.INSURANCE_MASTER_ID insuranceMasterId ,v.vessel_name vesselName,im.vessel_code, INSURANCE_TYPE_ID insuranceTypeId, BROKER_CODE brokerCode, INSURER_CODE insurerCode, "
				+" TO_CHAR(hm.FROM_DATE,'dd/mm/yyyy') as fromDate, TO_CHAR(hm.TO_DATE,'dd/mm/yyyy') as toDate, "
				+" round(VALUE,2) as values, round(INCREASED_VALUE,2) as increasedValue, round(RATE_VALUE,2) as rateValue, round(RATE_INCREASED_VALUE,2) as rateIncreasedValue, round(RATE_WAR_RISK,2) as rateWarRisk, "
				+" round(PREMIUM_VALUE,2) as premiumValue, round(PREMIUM_INCREASED_VALUE,2) as premiumIncreasedValue,round((PREMIUM_VALUE+PREMIUM_INCREASED_VALUE)*0.005,2) as issuanceFee,round((PREMIUM_VALUE+PREMIUM_INCREASED_VALUE+((PREMIUM_VALUE+PREMIUM_INCREASED_VALUE)*0.005 )),2)as totalIssuance, "
				+" round(PREMIUM_WAR_RISK,2) premiumWarRisk,round((PREMIUM_WAR_RISK*0.005),2) warIssuance,round(PREMIUM_WAR_RISK+(PREMIUM_WAR_RISK*0.005),2) totalWar, round(DEDUCTIBLES,2) deductibles, round(MDAD,2) as mdad, round(TOTAL,2) as total,TO_CHAR(vessel_sold_date,'dd/mm/yyyy') as vesselSolddate,ncb,loh_value lohValue FROM INSURANCE_TYPE_EW hm "
				+" join insurance_master im on im.insurance_master_id=hm.insurance_master_id join vessel_master v  on v.vessel_code=im.vessel_code WHERE im.for_year = ?";
	
	public static final String GET_HM_APPROVED_LIST = " with ins_master as ( "
			+ " select   total  as totalPremium,   upper(vessel_name) as vesselName  from insurance_type_ew lo  inner join insurance_master im on im.insurance_master_id = lo.insurance_master_id  inner join vessel_master v on v.vessel_code = im.vessel_code  where im.for_year = ? "
			+ " ),  ins_dtl as ("
			+ " select  sum(amount) as instalmenttotal,  upper(vessel_name) as vesselName from insurance_ew_approval_dtl where status=1 and year::numeric = ?::numeric group by upper(vessel_name )"
			+ " ),  t1 as( "
			+ " select id.vesselName,id.instalmenttotal,null_or_empty(im.totalpremium,0) totalpremium,null_or_empty((null_or_empty(im.totalpremium,0)-null_or_empty(id.instalmenttotal,0)),0 ) tobepaid from ins_master im left join ins_dtl id on upper(id.vesselname)=upper(im.vesselname) "
			+ "   ) "
			+ "  select  insurance_ew_approval_dtl_id as id,insurance_ew_approval_dtl_id as clApprovalDtlId, 	insurance_type_id as insuranceTypeId,to_char(ew_date,'DD/MM/YYYY') as dueDate,amount as actualAmount, upper(vessel_name) as vesselName, invoice_no as invoiceNo, quarter as quarter,instalment as instalment, purchase_invoice_no as purchaseInvNO,tobepaid "
			+ " from insurance_ew_approval_dtl ica left join t1 on upper(t1.vesselName)=upper(ica.vessel_Name) where year::numeric = ?::numeric and status=0    ";
	
	public static final String COUNT_CL = "select insurance_ew_approval_id from insurance_ew_approval where period::numeric=?::numeric and for_year::numeric=?::numeric";

	public static final String INSERT_CL_APPROVE = "INSERT INTO insurance_ew_approval(period, for_year) VALUES (?::numeric,?) returning insurance_ew_approval_id";

	public static final String INSERT_CL_APPROVE_DTL = "INSERT INTO insurance_ew_approval_dtl(insurance_ew_approval_id, insurance_type_id, ew_date, invoice_no, amount, status, vessel_name, year,remarks,period,quarter,instalment) VALUES (?, ?::int, to_date(?,'dd/mm/yyyy'), ?, ?, 0, ?, ?::numeric,?,?::int,?,?)";

	public static final String CHECK_CL_COUNT = "select count(*) from insurance_ew_approval_dtl where insurance_ew_approval_id=? and insurance_type_id =? and amount=? and upper(vessel_name)=upper(?::text) ";

	public static final String GET_VESSEL_AMOUNT = " with ins_master as ( "
			+ "  select   total as totalPremium,   vessel_name as vesselName  from insurance_type_ew lo  inner join insurance_master im on im.insurance_master_id = lo.insurance_master_id  inner join vessel_master v on v.vessel_code = im.vessel_code  where im.for_year = ? "
			+ "  ), ins_dtl as ( "
			+ "  select  sum(amount) as instalmenttotal,  upper(vessel_name) as vesselName from insurance_ew_approval_dtl where  year::numeric = ?::numeric group by upper(vessel_name) "
			+ "  ) "
			+ " select id.vesselName,id.instalmenttotal,null_or_empty(im.totalpremium,0) totalpremium,(null_or_empty(im.totalpremium,0)-id.instalmenttotal ) tobepaid from ins_dtl id left join ins_master im on id.vesselname=im.vesselname ";
	
	public static final String SELECT_CL_INSURANCE_TYPE_DTL_APPROVED_LIST = "select insurance_ew_approval_dtl_id as id,insurance_ew_approval_dtl_id as clApprovalDtlId, "
			+" 	insurance_type_id as insuranceTypeId,to_char(ew_date,'DD/MM/YYYY') as dueDate,amount as actualAmount, "
			+" vessel_name as vesselName, invoice_no as invoiceNo, quarter as quarter,instalment as instalment, purchase_invoice_no as purchaseInvNO,remarks "  
			+" 	from insurance_ew_approval_dtl where  "
			+" 	year::numeric = ?::numeric and status=1";
	
	public static final String UPDATE_CL_APPROVE_STATUS = "UPDATE insurance_ew_approval_dtl SET insurance_type_id=?, ew_date=to_date(?,'dd/mm/yyyy'), invoice_no=?, amount=?, status=1, approved_by=?, approved_on=now(), vessel_name=?, purchase_invoice_no = ?,remarks = ? WHERE insurance_ew_approval_dtl_id=?";

	public static final String UPDATE_EW_APPROVE_DTL = "UPDATE insurance_ew_approval_dtl SET insurance_type_id=?, ew_date=to_date(?,'dd/mm/yyyy'), invoice_no=?, amount=?, status=0, vessel_name=?, year=?::numeric, remarks=?, period=?::int WHERE insurance_ew_approval_dtl_id=?";

	
	
	
	
	
//	public static String INSERT_PURCHASE_INVOICE_HDR= " insert into purchase_invoice_hdr "+ 
//			 " (invoice_no,invoice_dt,supplier,due_dt,currency,exchange_rate,description,tc_amount,bc_amount,partyinvoice_no,partyinvoice_dt,company_code,"
//			 + "main_account_code,sub_group_code,ref_no,status,created_by,created_dt)"
//			 + "values (?,now(),?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,now(),?"
//			 + " ,?,?,?,'T',?,now())";
//	
//	public static String INSERT_PURCHASE_INVOICE_DTL= "  INSERT INTO purchase_invoice_dtl("+ 
//			" purchase_inv_no, act_name, sht_details, currency, exchange_rate, "+ 
//            " tc_amount, bc_amount,  subgroup_code, "+ 
//            "             sl_no,sub_account_code,   company,  ref_no) values"
//            + "(?,?,?,?,?,?,?,?,?,?,?,?)"; 
	
	public static final String getVessellist=" select distinct simvesselname(vessel_code) vessel_code,for_year from insurance_master where nullif(simvesselname(vessel_code),'') is not null ";
	
	public static final String getVesselCode="  select distinct vessel_code from insurance_master inner join vessel_master using(vessel_code) where upper(vessel_name)= ?  ";

	public static final String getPremium="  select distinct b.vessel_code vessel_code,a.for_year for_year,c.premium_value hm_premium_value,c.premium_war_risk premium_war_risk "+
                                         " from insurance_master a inner join vessel_master b using(vessel_code) inner join insurance_type_hm c  using(insurance_master_id)  where a.for_year=? and upper(vessel_name)=? ";

	public static final String getHmAppAmt ="  select insurance_type,sum(actual_amount) amt,vessel_name,year from hm_approval_dtl inner join hm_approval_hdr using (hm_id)  where year::int  =?::int and upper(vessel_name)=? and upper(insurance_type)=?  group by insurance_type,vessel_name,year" ;


	public static String sAddPurchaseInvoice_HDR_draft_1= " insert into purchase_invoice_hdr_temp_ins "+ 
			 " (invoice_no,invoice_dt,supplier,due_dt,"
			 + "currency,exchange_rate,description,tc_amount,bc_amount,"
			 + "partyinvoice_no,partyinvoice_dt,company_code,"
			 + "main_account_code,sub_group_code,ref_no,status,created_by,created_dt,DRAFT_MODE)"
			 + "values "
			 + "(?,now(),?,to_date(?,'dd/mm/yyyy'),"
			 + "?,?,?,?,?,"
			 + "?,now(),?,"
			 + "?,?,?,'T',?,now(),?)";
	
	public static final String sAddPurchaseInvoice_HDR_draft = ""
			+ "INSERT INTO purchase_invoice_hdr_temp_ins "
			+ "(INVOICE_NO, INVOICE_DT,PURCHASE_NO,SUPPLIER, DUE_DT, "
			+ " CURRENCY,EXCHANGE_RATE, "
			+ "CREATED_BY, CREATED_DT,PARTYINVOICE_NO,PARTYINVOICE_DT,"
			+ "BC_AMOUNT,TC_AMOUNT,"
			+ "STATUS,COMPANY_CODE,DESCRIPTION,"
			+ "MAIN_ACCOUNT_CODE,SUB_GROUP_CODE,REF_NO,DRAFT_MODE)  "
			+ " VALUES"
			+ "(?,now(),COALESCE(?,'-'), ?,to_date(?,'dd-mm-yy'),"
			+ "?,?,"
			+ "?,now(),?,to_date(?,'dd-mm-yy'),"
			+ "?,?,"
			+ "'T',?,?,"
			+ "?,?,?,?)";

	
	public static String sAddPurchaseInvoice_DTL_draft= "  INSERT INTO purchase_invoice_dtl_temp_ins("+ 
			" purchase_inv_no, act_name, sht_details, currency, exchange_rate, "+ 
            " tc_amount, bc_amount,  subgroup_code, "+ 
            "             sl_no,sub_account_code,   company,  ref_no) values"
            + "(?,?,?,?,?,?,?,?,?,?,?,?)"; 
	
	public static final String GET_HM_VESSEL_LIST = "select distinct vessel_code as id,vessel_code as text from insurance_master where insurance_master_id in(select insurance_master_id from insurance_type_ew ) order by vessel_code ";
}
