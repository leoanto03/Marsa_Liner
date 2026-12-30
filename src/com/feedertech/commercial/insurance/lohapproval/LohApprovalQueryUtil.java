package com.feedertech.commercial.insurance.lohapproval;

public class LohApprovalQueryUtil {

	public static final String SELECT_LOH_INSURANCE_TYPE_LIST = "select v.vessel_name, no_of_days, round(rate,2) ::numeric rate, round(sum,2) as sum, round(amount,2) amount, "
			+ "round(premium,2) premium, round(premium/6,2) quarter1, round(premium/6,2) quarter2, "
			+ "round(premium/6,2) quarter3, round(premium/6,2) quarter4, round(premium/6,2) quarter5, round(premium/6,2) quarter6 " + "from insurance_type_loh lo "
			+ "inner join insurance_master im on im.insurance_master_id = lo.insurance_master_id " + "inner join vessel_master v on v.vessel_code = im.vessel_code "
			+ "where im.for_year = ?";
	
	public static final String SELECT_LOH_INSURANCE_TYPE_DTL_LIST = " select insurance_loh_approval_dtl_id as id,insurance_loh_approval_dtl_id as lohApprovalDtlId,insurance_type_id as insuranceTypeId,to_char(loh_date,'DD/MM/YYYY') as lohDate,amount as amount,vessel_name as vesselName, invoice_no as invoiceNo, purchase_invoice_no as purchaseInvNO, remarks ,quarter,instalment from insurance_loh_approval_dtl where "
			+ " year::numeric = ?::numeric  ";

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
	
	public static final String GET_TOTAL_AMT_DTL = "select sum(iad.amount) as totalDtlAmt from insurance_loh_approval_dtl iad "
			+ " inner join insurance_loh_approval ia on ia.insurance_loh_approval_id = iad.insurance_loh_approval_id " 
			+ " inner join insurance_type_loh itl on itl.insurance_type_id = iad.insurance_type_id  "
			+ " inner join insurance_master im on im.insurance_master_id = itl.insurance_master_id " 
			+ " inner join vessel_master v on v.vessel_code = im.vessel_code  "
			+ " where ia.period=? and im.for_year = ? and upper(v.vessel_name)= upper(?) ";


	public static final String INSERT_LOH_APPROVE = "INSERT INTO insurance_loh_approval(period, for_year) VALUES (?,?) returning insurance_loh_approval_id";

	public static final String INSERT_LOH_APPROVE_DTL = "INSERT INTO insurance_loh_approval_dtl(insurance_loh_approval_id, insurance_type_id, loh_date, invoice_no, amount, status, vessel_name, year,remarks,period,quarter,instalment) VALUES (?, ?, to_date(?,'dd/mm/yyyy'), ?, ?, 0, ?, ?::numeric,?,?::int,?,?)";
	
	public static final String UPDATE_LOH_APPROVE_DTL = "UPDATE insurance_loh_approval_dtl SET insurance_type_id=?, loh_date=to_date(?,'dd/mm/yyyy'), invoice_no=?, amount=?, status=0, vessel_name=?, year=?::numeric, remarks=?, period=?::int WHERE insurance_loh_approval_dtl_id=?";

	public static final String COUNT_LOH = "select insurance_loh_approval_id from insurance_loh_approval where period=? and for_year=?";
	
	public static final String UPDATE_LOH_APPROVE_STATUS = "UPDATE insurance_loh_approval_dtl SET insurance_type_id=?, loh_date=to_date(?,'dd/mm/yyyy'), invoice_no=?, amount=?, status=1, approved_by=?, approved_on=now(), vessel_name=?, purchase_invoice_no = ? WHERE insurance_loh_approval_dtl_id=?";
}
