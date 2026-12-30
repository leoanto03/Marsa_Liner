package com.feedertech.commercial.piapproval;

public class PIApprovalQueryUtil {

	public static final String GETPI_APPROVAL_LIST = "SELECT it.INSURANCE_MASTER_ID,v.vessel_name vesselName,im.vessel_code vesselCode,im.for_year, INSURANCE_TYPE_ID, ibm.BROKER_NAME, CLUB_CODE clubCode, TO_CHAR(it.FROM_DATE,'dd/mm/yyyy') as FROM_DATE, TO_CHAR(it.TO_DATE,'dd/mm/yyyy') as TO_DATE, GRT, RATE, XS_LOSS," 
			  +"ADJUSTMENT, PNI_PREMIUM, FDND_PREMIUM, TOTAL_FDND_PNI_PREMIUM, COLLISION_CLAIMS,FIXEDNFLOATING_OBJECTS, CARGO_CLAIMS, CREW_CLAIMS, ALL_OTHER_CLAIMS FROM INSURANCE_TYPE_PI it join insurance_master im on im.insurance_master_id=it.insurance_master_id " 
			   +"join INSURANCE_BROKER_MASTER ibm on ibm.BROKER_CODE=it.BROKER_CODE::int join vessel_master v  on v.vessel_code=im.vessel_code where im.for_year = ? order by CLUB_CODE";
	
	public static final String GETPI_APPROVAL_LIST_DTL = "SELECT it.INSURANCE_MASTER_ID,v.vessel_name vesselName,im.vessel_code vesselCode,im.for_year, INSURANCE_TYPE_ID, ibm.BROKER_NAME, CLUB_CODE clubCode, TO_CHAR(it.FROM_DATE,'dd/mm/yyyy') as FROM_DATE, TO_CHAR(it.TO_DATE,'dd/mm/yyyy') as TO_DATE, GRT, RATE, XS_LOSS," 
			  +"ADJUSTMENT, PNI_PREMIUM, FDND_PREMIUM, TOTAL_FDND_PNI_PREMIUM, COLLISION_CLAIMS,FIXEDNFLOATING_OBJECTS, CARGO_CLAIMS, CREW_CLAIMS, ALL_OTHER_CLAIMS FROM INSURANCE_TYPE_PI it join insurance_master im on im.insurance_master_id=it.insurance_master_id " 
			   +"join INSURANCE_BROKER_MASTER ibm on ibm.BROKER_CODE=it.BROKER_CODE::int join vessel_master v  on v.vessel_code=im.vessel_code where im.for_year = ? and vessel_name like ? order by CLUB_CODE";
	
	
	public static final String INSERT_PREMIUM_DETAIL = "INSERT INTO pi_approval(insurance_type_id, for_year, from_date, to_date, club_code," 
            	+"vessel_code, premium_amount, credit_note_no, credit_note_amount, remarks,quarter,actual_amount,invoice,due_date,pin_no,instalment, created_by, created_dt,invoice_type)"
            	+"  VALUES (?::int, ?, to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'), ?,?, ?::numeric, ?, ?,?,?,?,?,to_date(?,'dd/mm/yyyy'),?,?, ?, now(),?)";
	
	public static final String Update_PREMIUM_DETAIL = " update pi_approval set invoice =?,due_date=to_date(?,'dd/mm/yyyy'),actual_amount =? ,remarks= ?,modified_by=?, "
			+ " modified_dt=now()  where pi_id::numeric=?::numeric  " ;
	
	public static final String Update_Pin_no = " update pi_approval set pin_no =?  where pi_id::numeric=?::numeric  " ;
	
	public static final String GET_VESSEL_COUNT ="select count(*) from vessel_master where upper(vessel_name) = upper( ? )";

			 

}
