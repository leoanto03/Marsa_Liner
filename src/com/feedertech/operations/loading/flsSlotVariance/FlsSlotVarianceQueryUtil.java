package com.feedertech.operations.loading.flsSlotVariance;

public class FlsSlotVarianceQueryUtil {

	public static String sGetCustomerShortName = "select MLO_SHORT_NAME from MLO_MASTER where MLO_CODE = ? and MLO_ACTIVE='Y' ";
	
	public static String MLO_MASTER="SELECT mlo_code as id , MLO_SHORT_NAME ||'-'||MLO_NAME as text FROM MLO_MASTER WHERE MLO_OR_PAYER = 'MLO' ORDER BY MLO_SHORT_NAME";
	
	public static String LAST_REFRESHED="select REFERSH_BY || ' at ' ||to_char(REFERSH_DATE,'dd/MM/yyyy hh24:mi') as lastrefresh from REFERSH_SLOT where row_id = (select max(row_id) from REFERSH_SLOT)";
	
	public static String GET_SLOT_DETAILS_WITHOUT_BL="SELECT voyage,trim(POL_SEQ) as portSequence,pol,pod,fpod,COALESCE(mlo_code,'-') as mlo,slot as slotId, " 
				+" COALESCE(bill_no,'-') as blNo,COALESCE(stack_type,'-') as stack, m20,m40,d20,d40,r20,  "
				+" r40,oog20 AS OOG20,oog40 AS OOG40,di20 AS dI20,di40 AS dI40,ri20 AS rI20,ri40 AS rI40 ,  "
				+" im20,im40, flexi20,flexi40,slotdtlid FROM slot_sum_total_dxb_fls_calc where (bill_no is null or bill_no ='') and  voyage='SGS-0056' ";
	
	public static String GET_LOADING_SUMMARY ="SELECT voyage_id as voyage,trim(port_sequence) as portSequence,lo.pol as pol,lo.pod as pod,lo.fpod as fpod,lo.mlo as mlo,slot_code as slotId, "  
				+" bl_no as blNo,COALESCE(stack_type,'-') as stack, m20,m40,m45,d20,d40,d45,r20, "
				+" r40,oog20 AS OOG20,oog40 AS OOG40,di20 AS dI20,di40 AS dI40,ri20 AS rI20,ri40 AS rI40 , "  
				+" imco_20 as im20,imco_40 as im40,flexi_20 as flexi20,flexi_40 as flexi40 FROM loading_Summary lo inner join bill_of_lading_hdr bl on lo.loading_id =bl.loading_no "
				+" where bl.bl_no NOT IN (select bill_no from slot_sum_total_dxb_fls_calc where bill_no is not null) and voyage_id='SGS-0056'";
	
	public static String Insert_Variance_slot="INSERT INTO variance_slot(voyage, pol, pod, fpod, pol_seq, mlo_code, slot_code, stack_type, bill_no, m20, m40, d20, d40, di20, di40, r20, r40, oog20, oog40, " 
            							+ " ri20, ri40, imco20, imco40, flexi20, flexi40, created_dt) "
            							+ "	VALUES (?, ?, ?, ?, ?, ?, ?, ?,  "
            							+ " ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,  "
            							+"	?, ?, ?, ?, ?, ?, NOW())";
	
	public static String table_Clear="TRUNCATE TABLE variance_slot";
	
	public static String VERESK_VARIANCE_CHECK="select * from update_slot_veresk_variance()";
	
	public static final String GET_VOYAGE_ACTIVITY = "select activity_code from voyage where  voyage_id =? ";
}
