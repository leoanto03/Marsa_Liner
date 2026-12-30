package com.feedertech.commercial.insurance.clapproval;

public class ClApprovalQueryUtil {
	
	public static final String SELECT_CL_INSURANCE_TYPE_LIST = "select lo.insurance_master_id as insuranceMasterId, broker_code as brokerCode, club_code as clubCode, to_char(lo.from_date,'DD/MM/YYYY') as fromDate, to_char(lo.to_date,'DD/MM/YYYY') as toDate, "
			+" no_of_days as noOfDays, min_no_of_days as minNoOfDays,rate_pni as ratePni,premium_pni as premiumPni, rate_dthhnm as rateDthhnm, premium_dthhnm as premiumDthhnm, "
			+" value_fdnd as valueFdnd, premium_fdnd as premiumFdnd,value_bunker as valueBunker,rate_bunker as rateBunker, premium_bunker as premiumBunker, "
			+" total_premium as totalPremium, per_day_premium as perDayPremium, grt as grt, insurance_type_id as insuranceTypeId, vessel_name as vesselName, "
			+" round(total_premium::numeric/4,2) as quarter1, round(total_premium::numeric/4,2) as quarter2,round(total_premium::numeric/4,2) as quarter3,round(total_premium::numeric/4,2) as quarter4 "
			+" from insurance_type_cl lo "
			+" inner join insurance_master im on im.insurance_master_id = lo.insurance_master_id "
			+" inner join vessel_master v on v.vessel_code = im.vessel_code "
			+" where im.for_year = ? ";
	
	public static final String SELECT_CL_INSURANCE_CREDIT_TYPE_LIST = "select lo.insurance_master_id as insuranceMasterId, broker_code as brokerCode, "
			+ "club_code as clubCode, to_char(lo.return_date,'DD/MM/YYYY') as fromDate, to_char(lo.to_date,'DD/MM/YYYY') as toDate, no_of_credit_days as noOfDays, "
			+ "min_no_of_days as minNoOfDays,rate_pni as ratePni,-abs(premium_credit_pni) as premiumPni, rate_dthhnm as rateDthhnm, -abs(premium_credit_dthhnm) as premiumDthhnm, "
			+ "value_fdnd as valueFdnd, -abs(premium_credit_fdnd) as premiumFdnd,value_bunker as valueBunker,rate_bunker as rateBunker, -abs(premium_credit_bunker) as premiumBunker, "
			+ "-abs(total_credit_premium) as totalPremium, per_day_credit_premium as perDayPremium, grt as grt, insurance_type_id as insuranceTypeId, vessel_name as vesselName,"
			+ " round(total_credit_premium::numeric/4,2) as quarter1, round(total_credit_premium::numeric/4,2) as quarter2,round(total_credit_premium::numeric/4,2) as quarter3,"
			+ "round(total_credit_premium::numeric/4,2) as quarter4 from insurance_type_cl lo "
			+ "inner join insurance_master im on im.insurance_master_id = lo.insurance_master_id "
			+ "inner join vessel_master v on v.vessel_code = im.vessel_code where im.for_year=? ";

	public static final String check_credit_exist = " select case when itc.return_date is not null then 1 else 0 end as count from insurance_type_cl itc where itc.insurance_master_id in (select insurance_master_id from insurance_master im inner join vessel_master v on v.vessel_code = im.vessel_code  where im.for_year =? and upper(vessel_name)=upper(?))  ";
	
	public static final String get_total_premium = " select sum (total_premium) as totalPremium from insurance_type_cl lo inner join insurance_master im on im.insurance_master_id = lo.insurance_master_id inner join vessel_master v on v.vessel_code = im.vessel_code where im.for_year=? and upper(vessel_name)=upper(?) group by vessel_name ";

	public static final String get_credit_total_premium = " select sum (case when return_date is not null then ABS(total_credit_premium) else 0 end) as totalPremium from insurance_type_cl lo inner join insurance_master im on im.insurance_master_id = lo.insurance_master_id inner join vessel_master v on v.vessel_code = im.vessel_code where im.for_year=? and upper(vessel_name)=upper(?) group by vessel_name ";

	public static final String get_to_be_paid_amount = " select sum (total_premium - case when return_date is not null then total_credit_premium else 0 end - (select sum(amount) from insurance_cl_approval_dtl icad where icad.year=? and upper(icad.vessel_name)=upper(?) and status=1)) as totalPremium from insurance_type_cl lo inner join insurance_master im on im.insurance_master_id = lo.insurance_master_id inner join vessel_master v on v.vessel_code = im.vessel_code where im.for_year=? and upper(vessel_name)=upper(?) group by vessel_name ";

	public static final String SELECT_CL_PERIOD_LIST = " select  vessel_name, clApprovalDtlId, cl_date, invoice_no, round(pamount,2) as pamount, "
			+" case when status is null then 0 else status end as status, round(amount) as amount, temp1.insurance_type_id as insuranceTypeId   from ( "
			+" select v.vessel_name, itl.insurance_type_id, round(total_premium/4,2) as pamount   "
			+" from insurance_type_cl itl  "
			+" inner join insurance_master im on im.insurance_master_id = itl.insurance_master_id  "
			+" inner join vessel_master v on v.vessel_code = im.vessel_code  "
			+" where im.for_year = ? ) temp1  "
			+" left join  "
			+" (select iad.insurance_cl_approval_dtl_id as clApprovalDtlId, itl.insurance_type_id, to_char(cl_date,'dd/mm/yyyy') as cl_date, invoice_no,  iad.status, iad.amount, " 
			+" approved_by, approved_on from insurance_cl_approval_dtl iad  "
			+" inner join insurance_cl_approval ia on ia.insurance_cl_approval_id = iad.insurance_cl_approval_id " 
			+" inner join insurance_type_cl itl on itl.insurance_type_id = iad.insurance_type_id  "
			+" inner join insurance_master im on im.insurance_master_id = itl.insurance_master_id  "
			+" where ia.period=? and im.for_year =?) temp2 on temp1.insurance_type_id = temp2.insurance_type_id "
			+" order by approved_on desc nulls last, vessel_name ";
	
	public static final String SELECT_CL_INSURANCE_TYPE_DTL_LIST = "select insurance_cl_approval_dtl_id as id,insurance_cl_approval_dtl_id as clApprovalDtlId, "
			+" 	insurance_type_id as insuranceTypeId,to_char(cl_date,'DD/MM/YYYY') as clDate,amount as amount, "
			+" vessel_name as vesselName, invoice_no as invoiceNo, quarter as quarter,instalment as instalment, purchase_invoice_no as purchaseInvNO "  
			+" 	from insurance_cl_approval_dtl where  "
			+" 	year::numeric = ?::numeric and status=0";
	
	public static final String SELECT_CL_INSURANCE_TYPE_DTL_LIST_dtls = " with ins_master as ( "
			+ " select   case when return_date is not null then (total_premium + ABS(total_credit_premium)) else total_premium end as totalPremium,   upper(vessel_name) as vesselName  from insurance_type_cl lo  inner join insurance_master im on im.insurance_master_id = lo.insurance_master_id  inner join vessel_master v on v.vessel_code = im.vessel_code  where im.for_year = ? "
			+ "), ins_dtl as ( "
			+ " select  sum(amount) as instalmenttotal,  upper(vessel_name) as vesselName from insurance_cl_approval_dtl where status=1 and year::numeric = ?::numeric group by upper(vessel_name ) "
			+ " ), t1 as( "
			+ "   select im.vesselName,null_or_empty(id.instalmenttotal,0),null_or_empty(im.totalpremium,0) totalpremium,(null_or_empty(im.totalpremium,0)-null_or_empty(id.instalmenttotal,0) ) tobepaid from ins_master im  left join ins_dtl id on upper(id.vesselname)=upper(im.vesselname)  "
			+ " )"
			+ " select insurance_cl_approval_dtl_id as id,insurance_cl_approval_dtl_id as clApprovalDtlId, 	insurance_type_id as insuranceTypeId,to_char(cl_date,'DD/MM/YYYY') as clDate,amount as amount, vessel_name as vesselName, invoice_no as invoiceNo, quarter as quarter,instalment as instalment, purchase_invoice_no as purchaseInvNO,tobepaid  	from insurance_cl_approval_dtl ica left join t1 on upper(t1.vesselName)=upper(ica.vessel_Name) where year::numeric = ?::numeric and status=0 ";

	public static final String SELECT_CL_INSURANCE_TYPE_DTL_LIST_Type = " with ins_master as ( "
			+ " select   case when return_date is not null then (total_premium + ABS(total_credit_premium)) else total_premium end as totalPremium,   upper(vessel_name) as vesselName  from insurance_type_cl lo  inner join insurance_master im on im.insurance_master_id = lo.insurance_master_id  inner join vessel_master v on v.vessel_code = im.vessel_code  where im.for_year = ? "
			+ "), ins_dtl as ( "
			+ " select  sum(amount) as instalmenttotal,  upper(vessel_name) as vesselName from insurance_cl_approval_dtl where status=1 and year::numeric = ?::numeric group by upper(vessel_name ) "
			+ " ), t1 as( "
			+ "   select im.vesselName,null_or_empty(id.instalmenttotal,0),null_or_empty(im.totalpremium,0) totalpremium,(null_or_empty(im.totalpremium,0)-null_or_empty(id.instalmenttotal,0) ) tobepaid from ins_master im  left join ins_dtl id on upper(id.vesselname)=upper(im.vesselname)  "
			+ " )"
			+ " select insurance_cl_approval_dtl_id as id,insurance_cl_approval_dtl_id as clApprovalDtlId, 	insurance_type_id as insuranceTypeId,to_char(cl_date,'DD/MM/YYYY') as clDate,amount as amount, vessel_name as vesselName, invoice_no as invoiceNo, quarter as quarter,instalment as instalment, purchase_invoice_no as purchaseInvNO,tobepaid,(select sum(amount) from insurance_cl_approval_dtl icain where icain.year::numeric =ica.year::numeric and icain.status=ica.status and upper(icain.vessel_Name)=upper(ica.vessel_Name) and upper(icain.quarter)=upper(ica.quarter)) as pamount	from insurance_cl_approval_dtl ica left join t1 on upper(t1.vesselName)=upper(ica.vessel_Name) where year::numeric = ?::numeric and status=0 and upper(quarter)=upper(?) ";

	public static final String SELECT_CL_INSURANCE_TYPE_DTL_LIST_dtls_others = " with ins_master as ( "
			+ " select   case when return_date is not null then (total_premium + ABS(total_credit_premium)) else total_premium end as totalPremium,   upper(vessel_name) as vesselName  from insurance_type_cl lo  inner join insurance_master im on im.insurance_master_id = lo.insurance_master_id  inner join vessel_master v on v.vessel_code = im.vessel_code  where im.for_year = ? "
			+ "), ins_dtl as ( "
			+ " select  sum(amount) as instalmenttotal,  upper(vessel_name) as vesselName from insurance_cl_approval_dtl where status=1 and year::numeric = ?::numeric group by upper(vessel_name ) "
			+ " ), t1 as( "
			+ "   select im.vesselName,null_or_empty(id.instalmenttotal,0),null_or_empty(im.totalpremium,0) totalpremium,(null_or_empty(im.totalpremium,0)-null_or_empty(id.instalmenttotal,0) ) tobepaid from ins_master im  left join ins_dtl id on upper(id.vesselname)=upper(im.vesselname)  "
			+ " )"
			+ " select insurance_cl_approval_dtl_id as id,insurance_cl_approval_dtl_id as clApprovalDtlId, 	insurance_type_id as insuranceTypeId,to_char(cl_date,'DD/MM/YYYY') as clDate,amount as amount, vessel_name as vesselName, invoice_no as invoiceNo, quarter as quarter,instalment as instalment, purchase_invoice_no as purchaseInvNO,tobepaid,(select sum(amount) from insurance_cl_approval_dtl icain where icain.year::numeric =ica.year::numeric and icain.status=ica.status and upper(icain.vessel_Name)=upper(ica.vessel_Name) and upper(icain.quarter)=upper(ica.quarter)) as pamount	from insurance_cl_approval_dtl ica left join t1 on upper(t1.vesselName)=upper(ica.vessel_Name) where year::numeric = ?::numeric and status=0 and upper(quarter) not in (upper('P&I'),upper('FD&D'),upper('DTH'),upper('Bunker'),upper('Credit Note')) ";

	
	public static final String SELECT_CL_INSURANCE_DTL_LIST_GROUP = " with ins_master as ( "
			+ " select   case when return_date is not null then (total_premium + ABS(total_credit_premium)) else total_premium end as totalPremium,   upper(vessel_name) as vesselName  from insurance_type_cl lo  inner join insurance_master im on im.insurance_master_id = lo.insurance_master_id  inner join vessel_master v on v.vessel_code = im.vessel_code  where im.for_year = ? "
			+ "), ins_dtl as ( "
			+ " select  sum(amount) as instalmenttotal,  upper(vessel_name) as vesselName from insurance_cl_approval_dtl where status=1 and year::numeric = ?::numeric group by upper(vessel_name ) "
			+ " ), t1 as( "
			+ "   select im.vesselName,null_or_empty(id.instalmenttotal,0),null_or_empty(im.totalpremium,0) totalpremium,(null_or_empty(im.totalpremium,0)-null_or_empty(id.instalmenttotal,0) ) tobepaid from ins_master im  left join ins_dtl id on upper(id.vesselname)=upper(im.vesselname)  "
			+ " )"
			+ " select distinct vessel_name as vesselName,year  from insurance_cl_approval_dtl ica left join t1 on upper(t1.vesselName)=upper(ica.vessel_Name) where year::numeric = ?::numeric and status=0 ";
	
	public static final String SELECT_CL_INSURANCE_TYPE_DTL_LIST_NEW = " with ins_master as ( "
			+ " select   total_premium as totalPremium,   upper(vessel_name) as vesselName  from insurance_type_cl lo  inner join insurance_master im on im.insurance_master_id = lo.insurance_master_id  inner join vessel_master v on v.vessel_code = im.vessel_code "
			+ "), ins_dtl as ( "
			+ " select  sum(amount) as instalmenttotal,  upper(vessel_name) as vesselName from insurance_cl_approval_dtl where status=1 group by upper(vessel_name ) "
			+ " ), t1 as( "
			+ "   select im.vesselName,null_or_empty(id.instalmenttotal,0),null_or_empty(im.totalpremium,0) totalpremium,(null_or_empty(im.totalpremium,0)-null_or_empty(id.instalmenttotal,0) ) tobepaid from ins_master im  left join ins_dtl id on upper(id.vesselname)=upper(im.vesselname)  "
			+ " )"
			+ " select insurance_cl_approval_dtl_id as id,insurance_cl_approval_dtl_id as clApprovalDtlId, 	insurance_type_id as insuranceTypeId,to_char(cl_date,'DD/MM/YYYY') as clDate,amount as amount, ica.vessel_name as vesselName, vm.vessel_code as vesselCode, invoice_no as invoiceNo, quarter as quarter,instalment as instalment, purchase_invoice_no as purchaseInvNO,tobepaid  	from insurance_cl_approval_dtl ica left join t1 on upper(t1.vesselName)=upper(ica.vessel_Name) left join vessel_master vm on upper(vm.vessel_name)=upper(ica.vessel_name) where ica.status=0 ";
	
	public static final String SELECT_CL_INSURANCE_TYPE_DTL_APPROVED_LIST = "select insurance_cl_approval_dtl_id as id,insurance_cl_approval_dtl_id as clApprovalDtlId, "
			+" 	insurance_type_id as insuranceTypeId,to_char(cl_date,'DD/MM/YYYY') as clDate,amount as amount, "
			+" vessel_name as vesselName, invoice_no as invoiceNo, quarter as quarter,instalment as instalment, purchase_invoice_no as purchaseInvNO,remarks "  
			+" 	from insurance_cl_approval_dtl where  "
			+" 	year::numeric = ?::numeric and status=1";
	
	public static final String SELECT_CL_VSL_PERIOD_LIST = " select  vessel_name, clApprovalDtlId, cl_date, invoice_no, round(pamount,2) as pamount, case when status is null then 0 else status end as status, round(amount) as amount, temp1.insurance_type_id as insuranceTypeId   from ( "
			+" select v.vessel_name, itl.insurance_type_id, round(total_premium/4,2) as pamount from insurance_type_cl itl " 
			+" inner join insurance_master im on im.insurance_master_id = itl.insurance_master_id " 
			+" inner join vessel_master v on v.vessel_code = im.vessel_code  "
			+" where im.for_year::numeric = ?::numeric and upper(v.vessel_name) = upper(?)) temp1 " 
			+" left join  "
			+" (select iad.insurance_cl_approval_dtl_id as clApprovalDtlId, itl.insurance_type_id, to_char(cl_date,'dd/mm/yyyy') as cl_date, invoice_no,  iad.status, iad.amount, " 
			+" approved_by, approved_on from insurance_cl_approval_dtl iad  "
			+" inner join insurance_cl_approval ia on ia.insurance_cl_approval_id = iad.insurance_cl_approval_id " 
			+" inner join insurance_type_cl itl on itl.insurance_type_id = iad.insurance_type_id  "
			+" inner join insurance_master im on im.insurance_master_id = itl.insurance_master_id  "
			+" where ia.period::numeric=?::numeric and im.for_year::numeric = ?::numeric) temp2 on temp1.insurance_type_id = temp2.insurance_type_id order by approved_on desc nulls last, vessel_name ";

	
	public static final String GET_TOTAL_AMT_DTL = "select sum(iad.amount) as totalDtlAmt from insurance_cl_approval_dtl iad  "
			+" inner join insurance_cl_approval ia on ia.insurance_cl_approval_id = iad.insurance_cl_approval_id  "
			+" inner join insurance_type_cl itl on itl.insurance_type_id = iad.insurance_type_id  "
			+" inner join insurance_master im on im.insurance_master_id = itl.insurance_master_id  "
			+" inner join vessel_master v on v.vessel_code = im.vessel_code "
			+" where ia.period::numeric=?::numeric and im.for_year::numeric = ?::numeric and v.vessel_name = ?";
	
	public static final String COUNT_CL = "select insurance_cl_approval_id from insurance_cl_approval where period::numeric=?::numeric and for_year::numeric=?::numeric";
	
	public static final String INSERT_CL_APPROVE = "INSERT INTO insurance_cl_approval(period, for_year) VALUES (?::numeric,?) returning insurance_cl_approval_id";

	public static final String INSERT_CL_APPROVE_DTL = "INSERT INTO insurance_cl_approval_dtl(insurance_cl_approval_id, insurance_type_id, cl_date, invoice_no, amount, status, vessel_name, year,remarks,period,quarter,instalment) VALUES (?, ?::int, to_date(?,'dd/mm/yyyy'), ?, ?, 0, ?, ?::numeric,?,?::int,?,?) returning insurance_cl_approval_dtl_id ";

	public static final String UPDATE_CL_APPROVE_DTL = "UPDATE insurance_cl_approval_dtl SET insurance_type_id=?, cl_date=to_date(?,'dd/mm/yyyy'), invoice_no=?, amount=?, status=0, vessel_name=?, year=?::numeric, remarks=?, period=?::int WHERE insurance_cl_approval_dtl_id=?";

	public static final String UPDATE_CL_APPROVE_STATUS = "UPDATE insurance_cl_approval_dtl SET insurance_type_id=?, cl_date=to_date(?,'dd/mm/yyyy'), invoice_no=?, amount=?, status=1, approved_by=?, approved_on=now(), vessel_name=?, purchase_invoice_no = ?,remarks = ? WHERE insurance_cl_approval_dtl_id=?";

	public static final String SELECT_LOH_INSURANCE_TYPE_LIST = "select v.vessel_name, no_of_days, round(rate,2) ::numeric rate, round(sum,2) as sum, round(amount,2) amount, "
			+ "round(premium,2) premium, round(premium/6,2) quarter1, round(premium/6,2) quarter2, "
			+ "round(premium/6,2) quarter3, round(premium/6,2) quarter4, round(premium/6,2) quarter5, round(premium/6,2) quarter6 " + "from insurance_type_loh lo "
			+ "inner join insurance_master im on im.insurance_master_id = lo.insurance_master_id " + "inner join vessel_master v on v.vessel_code = im.vessel_code "
			+ "where im.for_year = ?";
	
	public static final String SELECT_LOH_INSURANCE_TYPE_DTL_LIST = " select insurance_loh_approval_dtl_id as id,insurance_loh_approval_dtl_id as lohApprovalDtlId,insurance_type_id as insuranceTypeId,to_char(loh_date,'DD/MM/YYYY') as lohDate,amount as amount,vessel_name as vesselName, invoice_no as invoiceNo, purchase_invoice_no as purchaseInvNO, remarks  from insurance_loh_approval_dtl where "
			+ " year::numeric = ?::numeric  ";//quarter,//instalment

	public static final String SELECT_LOH_PERIOD_LIST = "select  vessel_name, lohApprovalDtlId, loh_date, invoice_no, round(pamount,2) as pamount, case when status is null then 0 else status end as status, round(amount) as amount, temp1.insurance_type_id as insuranceTypeId   from ( "
			+ "select v.vessel_name, itl.insurance_type_id, round(premium/6,2) as pamount from insurance_type_loh itl "
			+ "inner join insurance_master im on im.insurance_master_id = itl.insurance_master_id "
			+ "inner join vessel_master v on v.vessel_code = im.vessel_code "
			+ "where im.for_year = ? ) temp1 "
			+ "left join "
			+ "(select iad.insurance_loh_approval_dtl_id as lohApprovalDtlId, itl.insurance_type_id, to_char(loh_date,'dd/mm/yyyy') as loh_date, invoice_no,  iad.status, iad.amount, "
			+ "approved_by, approved_on from insurance_loh_approval_dtl iad "
			+ "inner join insurance_loh_approval ia on ia.insurance_loh_approval_id = iad.insurance_loh_approval_id "
			+ "inner join insurance_type_loh itl on itl.insurance_type_id = iad.insurance_type_id "
			+ "inner join insurance_master im on im.insurance_master_id = itl.insurance_master_id "
			+ "where ia.period=? and im.for_year = ?) temp2 on temp1.insurance_type_id = temp2.insurance_type_id order by approved_on desc nulls last, vessel_name";
	
	public static final String SELECT_LOH_VSL_PERIOD_LIST = "select  vessel_name, lohApprovalDtlId, loh_date, invoice_no, round(pamount,2) as pamount, case when status is null then 0 else status end as status, round(amount) as amount, temp1.insurance_type_id as insuranceTypeId   from ( "
			+ "select v.vessel_name, itl.insurance_type_id, round(premium/6,2) as pamount from insurance_type_loh itl "
			+ "inner join insurance_master im on im.insurance_master_id = itl.insurance_master_id "
			+ "inner join vessel_master v on v.vessel_code = im.vessel_code "
			+ "where im.for_year = ? and v.vessel_name = ? ) temp1 "
			+ "left join "
			+ "(select iad.insurance_loh_approval_dtl_id as lohApprovalDtlId, itl.insurance_type_id, to_char(loh_date,'dd/mm/yyyy') as loh_date, invoice_no,  iad.status, iad.amount, "
			+ "approved_by, approved_on from insurance_loh_approval_dtl iad "
			+ "inner join insurance_loh_approval ia on ia.insurance_loh_approval_id = iad.insurance_loh_approval_id "
			+ "inner join insurance_type_loh itl on itl.insurance_type_id = iad.insurance_type_id "
			+ "inner join insurance_master im on im.insurance_master_id = itl.insurance_master_id "
			+ "where ia.period=? and im.for_year = ?) temp2 on temp1.insurance_type_id = temp2.insurance_type_id order by approved_on desc nulls last, vessel_name";


	public static final String INSERT_LOH_APPROVE = "INSERT INTO insurance_loh_approval(period, for_year) VALUES (?,?) returning insurance_loh_approval_id";

	public static final String INSERT_LOH_APPROVE_DTL = "INSERT INTO insurance_loh_approval_dtl(insurance_loh_approval_id, insurance_type_id, loh_date, invoice_no, amount, status, vessel_name, year,remarks,period,quarter,instalment) VALUES (?, ?, to_date(?,'dd/mm/yyyy'), ?, ?, 0, ?, ?::numeric,?,?::int,?,?)";
	
	public static final String UPDATE_LOH_APPROVE_DTL = "UPDATE insurance_loh_approval_dtl SET insurance_type_id=?, loh_date=to_date(?,'dd/mm/yyyy'), invoice_no=?, amount=?, status=0, vessel_name=?, year=?::numeric, remarks=?, period=?::int WHERE insurance_loh_approval_dtl_id=?";

	public static final String COUNT_LOH = "select insurance_loh_approval_id from insurance_loh_approval where period=? and for_year=?";
	
	public static final String UPDATE_LOH_APPROVE_STATUS = "UPDATE insurance_loh_approval_dtl SET insurance_type_id=?, loh_date=to_date(?,'dd/mm/yyyy'), invoice_no=?, amount=?, status=1, approved_by=?, approved_on=now(), vessel_name=?, purchase_invoice_no = ? WHERE insurance_loh_approval_dtl_id=?";

	public static final String GET_VESSEL_COUNT ="select count(*) from vessel_master where upper(vessel_name) = upper( ? )";

	public static final String GET_CL_VESSEL_LIST = "select distinct vessel_name as id,vessel_name  as text from insurance_cl_approval_dtl order by vessel_name ";
	
	public static final String CHECK_CL_COUNT = "select count(*) from insurance_cl_approval_dtl where insurance_cl_approval_id=? and insurance_type_id =? and amount=? and upper(vessel_name)=upper(?::text) ";
	
	public static final String GET_VESSEL_AMOUNT = "with ins_master as ( "
			+ " select   total_premium as totalPremium,   vessel_name as vesselName  from insurance_type_cl lo  inner join insurance_master im on im.insurance_master_id = lo.insurance_master_id  inner join vessel_master v on v.vessel_code = im.vessel_code  where im.for_year = ? "
			+ " ), ins_dtl as ( "
			+ " select  sum(amount) as instalmenttotal,  upper(vessel_name) as vesselName from insurance_cl_approval_dtl where  year::numeric = ?::numeric and upper(quarter)!=upper('Credit Note') group by upper(vessel_name) "
			+ " ) "
			+ " select id.vesselName,id.instalmenttotal,null_or_empty(im.totalpremium,0) totalpremium,(null_or_empty(im.totalpremium,0)-id.instalmenttotal ) tobepaid from ins_dtl id left join ins_master im on id.vesselname=im.vesselname";
	
	public static final String GET_VESSEL_AMOUNT_CN = "with ins_master as ( "
			+ " select case when return_date is not null then coalesce(ABS(total_credit_premium),0) else 0 end as totalPremium,   vessel_name as vesselName  from insurance_type_cl lo  inner join insurance_master im on im.insurance_master_id = lo.insurance_master_id  inner join vessel_master v on v.vessel_code = im.vessel_code  where im.for_year = ? "
			+ " ), ins_dtl as ( "
			+ " select  sum(amount) as instalmenttotal,  upper(vessel_name) as vesselName from insurance_cl_approval_dtl where  year::numeric = ?::numeric and upper(quarter)=upper('Credit Note') group by upper(vessel_name) "
			+ " ) "
			+ " select id.vesselName,id.instalmenttotal,null_or_empty(im.totalpremium,0) totalpremium,(null_or_empty(im.totalpremium,0)-id.instalmenttotal ) tobepaid from ins_dtl id left join ins_master im on id.vesselname=im.vesselname";
	
	public static final String deleteCL = "delete from insurance_cl_approval_dtl where insurance_cl_approval_dtl_id = ?::integer ";

	public static String INSERT_FILES="insert into insurance_cl_files(insurance_dtl_id,file_name,file_path) values(?,?,?)";

	public static final String GET_vendor_acct_code =" select vm.acct_head_code from vendor_master vm inner join insurance_type_cl itc on itc.club_code=vm.vendor_short_name inner join insurance_master im on im.insurance_master_id=itc.insurance_master_id inner join vessel_master vsm on vsm.vessel_code=im.vessel_code where upper(vsm.vessel_name)=upper(?) and im.for_year=? ";

}



