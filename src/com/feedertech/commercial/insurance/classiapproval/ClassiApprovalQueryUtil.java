package com.feedertech.commercial.insurance.classiapproval;

public class ClassiApprovalQueryUtil {

	public static final String SELECT_CLASS_INSURANCE_TYPE_LIST = "select vessel_name, sum(amount), ctype, days, sum(premium) premium, sum(class1) class1, sum(class2) class2, sum(class3) class3 from ( "
			+ "select v.vessel_name, amount, 'I,II,III' as ctype, 96 as days, premium,premium as class1, premium as class2, 0 as class3 "
			+ "from INSURANCE_TYPE_CLASS_OT lo "
			+ "inner join insurance_master im on im.insurance_master_id = lo.insurance_master_id " 
			+ "inner join vessel_master v on v.vessel_code = im.vessel_code " 
			+ "where im.for_year = ? "
			+ "union "
			+ "select v.vessel_name, cost as amount, 'I,II,III' as ctype, 96 as days, premium,0 as class1, 0 as class2, premium as class3 "
			+ "from INSURANCE_TYPE_CLASS_T lo "
			+ "inner join insurance_master im on im.insurance_master_id = lo.insurance_master_id " 
			+ "inner join vessel_master v on v.vessel_code = im.vessel_code "
			+ "where im.for_year = ?) t group by vessel_name, days, ctype";
	public static final String SELECT_CLASS_PERIOD_LIST = "select vessel_name, days, class1, class3,classApprovalDtlId, class_date, invoice_no, case when status is null then 0 else status end as status, "
			+ "class1Amount,  class2Amount, class3Amount, approved_by, approved_on, insurance_type_id as insuranceTypeId, iflag, flag from ( "
			+ "select vessel_code, vessel_name, ctype, days, sum(premium) premium, sum(class1) class1, sum(class3) class3, string_agg(insurance_type_id || '',',') as insurance_type_id, string_agg(flag,',') iflag from ( "
			+ "select im.vessel_code,v.vessel_name, 'I,II,III' as ctype, 96 as days, premium,round(premium/4,2) as class1, 0 as class3, insurance_type_id, 'OT' flag "
			+ "from INSURANCE_TYPE_CLASS_OT lo "
			+ "inner join insurance_master im on im.insurance_master_id = lo.insurance_master_id " 
			+ "inner join vessel_master v on v.vessel_code = im.vessel_code "
			+ "where im.for_year = ? "
			+ "union "
			+ "select im.vessel_code,v.vessel_name, 'I,II,III' as ctype, 96 as days, premium,0 as class1, round(premium/4,2) as class3, insurance_type_id, 'T' flag "
			+ "from INSURANCE_TYPE_CLASS_T lo "
			+ "inner join insurance_master im on im.insurance_master_id = lo.insurance_master_id " 
			+ "inner join vessel_master v on v.vessel_code = im.vessel_code "
			+ "where im.for_year = ?) t group by vessel_code, vessel_name, days, ctype) temp1 "
			+ "left join ( "
			+ "select vessel_code, string_agg(classApprovalId||'',',') as classApprovalDtlId,class_date,invoice_no, status, sum(class1_amount) as class1Amount, sum(class2_amount) as class2Amount, sum(class3_amount) as class3Amount, approved_by, approved_on, string_agg(flag,',') flag from( "
			+ "select vessel_code,iad.insur_class_OT_approv_dtl_id as classApprovalId, itl.insurance_type_id, to_char(class_date,'dd/mm/yyyy') as class_date, invoice_no,  iad.status, "
			+ "class1_amount, class2_amount, 0 as class3_amount ,approved_by, approved_on, 'OT' flag from insur_class_OT_approv_dtl iad "
			+ "inner join insur_class_OT_approv ia on ia.insur_class_OT_approv_id = iad.insur_class_OT_approv_id "
			+ "inner join INSURANCE_TYPE_CLASS_OT itl on itl.insurance_type_id = iad.insurance_type_id "
			+ "inner join insurance_master im on im.insurance_master_id = itl.insurance_master_id "
			+ "where ia.period=? and im.for_year = ? "
			+ "union "
			+ "select vessel_code,iad.insur_class_T_approv_dtl_id as classApprovalId, itl.insurance_type_id, to_char(class_date,'dd/mm/yyyy') as class_date, invoice_no,  iad.status, " 
			+ "0 as class1_amount, 0 as class2_amount,0 as class3_amount, approved_by, approved_on, 'T' flag from insur_class_T_approv_dtl iad "
			+ "inner join insur_class_T_approv ia on ia.insur_class_T_approv_id = iad.insur_class_T_approv_id "
			+ "inner join INSURANCE_TYPE_CLASS_T itl on itl.insurance_type_id = iad.insurance_type_id "
			+ "inner join insurance_master im on im.insurance_master_id = itl.insurance_master_id "
			+ "where ia.period= ? and im.for_year = ?) temp2 group by vessel_code, class_date, invoice_no, status, approved_by, approved_on) temp2 "
			+ "on temp1.vessel_code = temp2.vessel_code order by approved_on desc nulls last, status desc, vessel_name ";
	
	
	public static final String SELECT_CLASS_VSL_PERIOD_LIST = "select vessel_name, days, class1, class3,classApprovalDtlId, class_date, invoice_no, case when status is null then 0 else status end as status, "
			+ "class1Amount,  class2Amount, class3Amount, approved_by, approved_on, insurance_type_id as insuranceTypeId, iflag, flag from ( "
			+ "select vessel_code, vessel_name, ctype, days, sum(premium) premium, sum(class1) class1, sum(class3) class3, string_agg(insurance_type_id || '',',') as insurance_type_id, string_agg(flag,',') iflag from ( "
			+ "select im.vessel_code,v.vessel_name, 'I,II,III' as ctype, 96 as days, premium,round(premium/4,2) as class1, 0 as class3, insurance_type_id, 'OT' flag "
			+ "from INSURANCE_TYPE_CLASS_OT lo "
			+ "inner join insurance_master im on im.insurance_master_id = lo.insurance_master_id " 
			+ "inner join vessel_master v on v.vessel_code = im.vessel_code "
			+ "where im.for_year = ? and vessel_name like ? "
			+ "union "
			+ "select im.vessel_code,v.vessel_name, 'I,II,III' as ctype, 96 as days, premium,0 as class1, round(premium/4,2) as class3, insurance_type_id, 'T' flag "
			+ "from INSURANCE_TYPE_CLASS_T lo "
			+ "inner join insurance_master im on im.insurance_master_id = lo.insurance_master_id " 
			+ "inner join vessel_master v on v.vessel_code = im.vessel_code "
			+ "where im.for_year = ? and vessel_name like ?) t group by vessel_code, vessel_name, days, ctype) temp1 "
			+ "left join ( "
			+ "select vessel_code, string_agg(classApprovalId||'',',') as classApprovalDtlId,class_date,invoice_no, status, sum(class1_amount) as class1Amount, sum(class2_amount) as class2Amount, sum(class3_amount) as class3Amount, approved_by, approved_on, string_agg(flag,',') flag from( "
			+ "select vessel_code,iad.insur_class_OT_approv_dtl_id as classApprovalId, itl.insurance_type_id, to_char(class_date,'dd/mm/yyyy') as class_date, invoice_no,  iad.status, "
			+ "class1_amount, class2_amount, 0 as class3_amount ,approved_by, approved_on, 'OT' flag from insur_class_OT_approv_dtl iad "
			+ "inner join insur_class_OT_approv ia on ia.insur_class_OT_approv_id = iad.insur_class_OT_approv_id "
			+ "inner join INSURANCE_TYPE_CLASS_OT itl on itl.insurance_type_id = iad.insurance_type_id "
			+ "inner join insurance_master im on im.insurance_master_id = itl.insurance_master_id "
			+ "where ia.period=? and im.for_year = ? "
			+ "union "
			+ "select vessel_code,iad.insur_class_T_approv_dtl_id as classApprovalId, itl.insurance_type_id, to_char(class_date,'dd/mm/yyyy') as class_date, invoice_no,  iad.status, " 
			+ "0 as class1_amount, 0 as class2_amount,0 as class3_amount, approved_by, approved_on, 'T' flag from insur_class_T_approv_dtl iad "
			+ "inner join insur_class_T_approv ia on ia.insur_class_T_approv_id = iad.insur_class_T_approv_id "
			+ "inner join INSURANCE_TYPE_CLASS_T itl on itl.insurance_type_id = iad.insurance_type_id "
			+ "inner join insurance_master im on im.insurance_master_id = itl.insurance_master_id "
			+ "where ia.period= ? and im.for_year = ?) temp2 group by vessel_code, class_date, invoice_no, status, approved_by, approved_on) temp2 "
			+ "on temp1.vessel_code = temp2.vessel_code order by approved_on desc nulls last, status desc, vessel_name ";
	
	public static final String GET_TOTAL_DTL_AMT = "select (sum(ot.class1_amount)+sum(ot.class2_amount))::varchar as otTotalDtlAmt,(sum(t.class3_amount))::varchar as tTotalDtlAmt from insur_class_OT_approv_dtl ot, insur_class_T_approv_dtl t "
			+ " where ot.period = t.period and ot.vessel_name = t.vessel_name and ot.year = t.year and t.year = ? "
			+ " and t.vessel_name = ? ";
	
	public static final String SELECT_CLASS_OT_APPROVAL_COUNT = "SELECT insur_class_OT_approv_id from insur_class_OT_approv where period = ? and for_year=?";
	
	public static final String SELECT_CLASS_T_APPROVAL_COUNT = "SELECT insur_class_T_approv_id from insur_class_T_approv where period = ? and for_year=?";
	
	public static final String INSERT_CLASS_OT_APPROVAL = "INSERT INTO insur_class_OT_approv(period, for_year) values(?, ?) returning insur_class_OT_approv_id";
	
	public static final String INSERT_CLASS_T_APPROVAL = "INSERT INTO insur_class_T_approv(period, for_year) values(?, ?) returning insur_class_T_approv_id";
	
	public static final String INSERT_CLASS_OT_APPROVAL_DTL = "INSERT INTO insur_class_OT_approv_dtl(insur_class_OT_approv_id , insurance_type_id, class_date, invoice_no, class1_amount, class2_amount, status, instalment, vessel_name, period, premium, year) values(:classOtAppId,:insuTypeId, to_date(:classDate, 'dd/mm/yyyy'), :invoiceNo, :class1Amount, :class2Amount, :status, :instalment, :vesselName, :period, :premium, :year)";
	
	public static final String INSERT_CLASS_T_APPROVAL_DTL = "INSERT INTO insur_class_T_approv_dtl(insur_class_T_approv_id , insurance_type_id, class_date, invoice_no, class3_amount, status, instalment, vessel_name, period, premium, year) values(:classtAppId,:insuTypeId, to_date(:classDate,'dd/mm/yyyy'), :invoiceNo, :class3Amount, :status, :instalment, :vesselName, :period, :premium, :year)";
	
	public static final String UPDATE_CLASS_OT_APPROVAL = "UPDATE insur_class_OT_approv_dtl SET class_date=to_date(?,'dd/mm/yyyy'), invoice_no = ?, class1_amount = ?, class2_amount=?, instalment = ? where insur_class_OT_approv_dtl_id = ?";
	
	public static final String UPDATE_CLASS_T_APPROVAL = "UPDATE insur_class_T_approv_dtl SET class_date=to_date(?,'dd/mm/yyyy'), invoice_no = ?, class3_amount = ?, instalment = ? where insur_class_T_approv_dtl_id = ?";
	
	public static final String UPDATE_CLASS_OT_APPROVE_STATUS = "UPDATE insur_class_OT_approv_dtl SET class_date=to_date(?,'dd/mm/yyyy'), invoice_no = ?, class1_amount = ?, class2_amount=?, approved_by=?, approved_on = now(), status = 1 where insur_class_OT_approv_dtl_id = ?";
	
	public static final String UPDATE_CLASS_T_APPROVE_STATUS = "UPDATE insur_class_T_approv_dtl SET class_date=to_date(?,'dd/mm/yyyy'), invoice_no = ?, class3_amount = ?, approved_by=?, approved_on = now(), status = 1 where insur_class_T_approv_dtl_id = ?";
	
public static final String UPDATE_CLASS_OT_APPROVE_PIN = "UPDATE insur_class_OT_approv_dtl SET purchase_invoice_no = ? where insur_class_OT_approv_dtl_id = ?";
	
	public static final String UPDATE_CLASS_T_APPROVE_PIN = "UPDATE insur_class_T_approv_dtl SET purchase_invoice_no = ? where insur_class_T_approv_dtl_id = ?";
	
	public static final String SELECT_CURRENT_YEAR = "SELECT to_char(now(),'yyyy')";
 
	
}
