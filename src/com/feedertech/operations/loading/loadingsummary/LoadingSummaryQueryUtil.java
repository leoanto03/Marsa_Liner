package com.feedertech.operations.loading.loadingsummary;

public class LoadingSummaryQueryUtil {

	public static final String sGetLoadingSummary = "select lo.loading_id,lo.SAILING_DT,lo.pol,lo.pod,bd.book_dtl_id,get_company(lo.mlo) as mlo_name,get_company(lo.SLOT_CODE) as slot_name,lo.voyage_id,br.VESSEL_ID from LOADING_SUMMARY lo LEFT join BOOKING_REQUEST_DETAIL bd on lo.BOOK_DTL_ID = bd.BOOK_DTL_ID LEFT join BOOKING_REQUEST_HEADER br on bd.BOOK_REQ_ID=br.BOOK_REQ_ID ORDER BY CREATED_DT desc OFFSET ? ROWS FETCH NEXT ? ROWS ONLY  ";

	public static final String sGetLoadingSummary(String portList) {
		if (portList != null) {
			return " select lo.loading_id,to_Char(sailing_dt,'dd/MM/yyyy hh24:mi') as sailingdt,lo.pol,lo.pod, lo.book_dtl_id,mlov.company_short_name as mlo_name,slotv.company_short_name as slot_name, lo.voyage_id, voy.VESSEL_ID,ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_view urIsView, ur.is_print urIsPrint from LOADING_SUMMARY lo INNER JOIN voyage voy on lo.voyage_id=voy.voyage_id "
					+ " join SECTOR_MASTER s on s.SECTOR_CODE = voy.SECTOR_ID "
					+ " join VIEW_USER_RIGHTS_FOR_LIST ur on ur.COMPANY_CODE = s.SEC_COMPANY_CODE "
					+ " join vbusiness_associate mlov on mlov.company_code=lo.mlo join vbusiness_associate slotv on slotv.company_code=lo.SLOT_CODE "
					+ " where form_code = ? and user_id = ? "
					+ "AND (lo.pod IN(" + portList + ") OR lo.pol IN(" + portList + "))  ORDER BY lo.sailing_dt desc limit 1000";
		} else {
			return " select lo.loading_id,to_Char(sailing_dt,'dd/MM/yyyy hh24:mi') as sailingdt,lo.pol,lo.pod, lo.book_dtl_id,mlov.company_short_name as mlo_name,slotv.company_short_name as slot_name, lo.voyage_id, voy.VESSEL_ID,ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_view urIsView, ur.is_print urIsPrint from LOADING_SUMMARY lo INNER JOIN voyage voy on lo.voyage_id=voy.voyage_id "
					+ " join SECTOR_MASTER s on s.SECTOR_CODE = voy.SECTOR_ID "
					+ " join VIEW_USER_RIGHTS_FOR_LIST ur on ur.COMPANY_CODE = s.SEC_COMPANY_CODE "
					+ " join vbusiness_associate mlov on mlov.company_code=lo.mlo join vbusiness_associate slotv on slotv.company_code=lo.SLOT_CODE "
					+ " where form_code = ? and user_id = ? "
					+ "ORDER BY lo.sailing_dt desc limit 1000 ";
		}
	}
	
	public static final String sGetLoadingSummarySinUser(String portList) {
		if (portList != null) {
			return " select lo.loading_id,to_Char(sailing_dt,'dd/MM/yyyy hh24:mi') as sailingdt,lo.pol,lo.pod, lo.book_dtl_id,mlov.company_short_name as mlo_name,slotv.company_short_name as slot_name , "
					+ " lo.voyage_id, voy.VESSEL_ID,ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_view urIsView, "
					+ " ur.is_print urIsPrint from LOADING_SUMMARY lo INNER JOIN voyage voy on lo.voyage_id=voy.voyage_id and voy.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('PSA') or to_port_id in  ('PSA'))) "
					+ " join SECTOR_MASTER s on s.SECTOR_CODE = voy.SECTOR_ID "
					+ " join VIEW_USER_RIGHTS_FOR_LIST ur on ur.COMPANY_CODE = s.SEC_COMPANY_CODE "
					+ " join vbusiness_associate mlov on mlov.company_code=lo.mlo join vbusiness_associate slotv on slotv.company_code=lo.SLOT_CODE "
					+ " where form_code = ? and user_id = ? "
					+ "AND (lo.pod IN(" + portList + ") OR lo.pol IN(" + portList + "))  ORDER BY lo.sailing_dt desc limit 1000";
		} else {
			return " select lo.loading_id,to_Char(sailing_dt,'dd/MM/yyyy hh24:mi') as sailingdt,lo.pol,lo.pod, lo.book_dtl_id,mlov.company_short_name as mlo_name,slotv.company_short_name as slot_name, "
					+ " lo.voyage_id, voy.VESSEL_ID,ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_view urIsView, ur.is_print urIsPrint from LOADING_SUMMARY lo "
					+ " INNER JOIN voyage voy on lo.voyage_id=voy.voyage_id and voy.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('PSA') or to_port_id in  ('PSA'))) "
					+ " join SECTOR_MASTER s on s.SECTOR_CODE = voy.SECTOR_ID "
					+ " join VIEW_USER_RIGHTS_FOR_LIST ur on ur.COMPANY_CODE in ('C0001','C0028','C0029') "
					+ " join vbusiness_associate mlov on mlov.company_code=lo.mlo join vbusiness_associate slotv on slotv.company_code=lo.SLOT_CODE "
					+ " where form_code = ? and user_id = ? "
					+ "ORDER BY lo.sailing_dt desc limit 1000 ";
		}
	}
	
	
	public static final String sGetLoadingSummaryMYUser(String portList) {
		if (portList != null) {
			return " select lo.loading_id,to_Char(sailing_dt,'dd/MM/yyyy hh24:mi') as sailingdt,lo.pol,lo.pod, lo.book_dtl_id,mlov.company_short_name as mlo_name,slotv.company_short_name as slot_name, "
					+ " lo.voyage_id, voy.VESSEL_ID,ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_view urIsView, "
					+ " ur.is_print urIsPrint from LOADING_SUMMARY lo INNER JOIN voyage voy on lo.voyage_id=voy.voyage_id and voy.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('MYPKL','MYPKG') or to_port_id in  ('MYPKL','MYPKG'))) "
					+ "  join SECTOR_MASTER s on s.SECTOR_CODE = voy.SECTOR_ID "
					+ "  join VIEW_USER_RIGHTS_FOR_LIST ur on ur.COMPANY_CODE = s.SEC_COMPANY_CODE "
					+ " join vbusiness_associate mlov on mlov.company_code=lo.mlo join vbusiness_associate slotv on slotv.company_code=lo.SLOT_CODE "
					+ " where form_code = ? and user_id = ? "
					+ "AND (lo.pod IN(" + portList + ") OR lo.pol IN(" + portList + "))  ORDER BY lo.sailing_dt desc limit 1000";
		} else {
			return " select lo.loading_id,to_Char(sailing_dt,'dd/MM/yyyy hh24:mi') as sailingdt,lo.pol,lo.pod, lo.book_dtl_id,mlov.company_short_name as mlo_name,slotv.company_short_name as slot_name, "
					+ " lo.voyage_id, voy.VESSEL_ID,ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_view urIsView, ur.is_print urIsPrint from LOADING_SUMMARY lo "
					+ " INNER JOIN voyage voy on lo.voyage_id=voy.voyage_id and voy.voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('MYPKL','MYPKG') or to_port_id in  ('MYPKL','MYPKG'))) "
					+ "  join SECTOR_MASTER s on s.SECTOR_CODE = voy.SECTOR_ID "
					+ " join VIEW_USER_RIGHTS_FOR_LIST ur on ur.COMPANY_CODE in ('C0001','C0028','C0029') "
					+ " join vbusiness_associate mlov on mlov.company_code=lo.mlo join vbusiness_associate slotv on slotv.company_code=lo.SLOT_CODE "
					+ " where form_code = ? and user_id = ? "
					+ "ORDER BY lo.sailing_dt desc limit 1000 ";
		}
	}
	

	public static final String sGetVesselList = "select  distinct v.vessel_code as id ,v.vessel_name as text, v.vessel_code as vesselCode from vessel_master v, vessel_service_master vsm, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where vsm.vessel_code = v.vessel_code and vsm.sector_code = sm.sector_code and sm.sec_company_code = ur.company_code and ur.form_code = ? and ur.user_id = ?";

	public static final String sGetVoyageList = " select voyage_id as id ,voyage_id as text from voyage order by voyage_id";

	public static final String getSlotAccounts = "select mlo_code as id,mlo_short_name as text from mlo_master  where SLOT_TYPE='Y' and MLO_ACTIVE = 'Y' order by  mlo_short_name";
	
	public static final String getSubSlotAccounts = "select mlo_code as id,mlo_short_name as text from mlo_master  where IS_SUB_SLOT='Y' order by  mlo_short_name";


	public static final String sGetVoyageListonVessel = "select voyage_id as id ,voyage_id as text from voyage where vessel_id= ? order by voyage_id";

	public static final String sGetVesseListonVoyage = "select  vessel_code AS id , vessel_name as text from VOYAGE v INNER JOIN VESSEL_MASTER vm  on  v.vessel_id =vm.vessel_code where v.VOYAGE_ID= ? ";

	public static final String getPortByVoyageId(String query) {
		if (query != null) {
			return "select distinct from_port_id ,port_sequence from voyage_port,port_master "
					+ "where from_port_id = port_code and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') "
					+ "and voyage_id = ? "+query+" order by port_sequence";
		} else {
			return "select distinct from_port_id ,port_sequence from voyage_port,port_master "
					+ "where from_port_id = port_code and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') "
					+ "and voyage_id = ? order by port_sequence";
		}

	}

	public static final String GET_POD = "select from_port_id, port_sequence from voyage_port,port_master where from_port_id = port_code and voyage_id = ? order by port_sequence";

	public static final String GET_POD(String portLists) {
		if (portLists != null) {
			return "select from_port_id, port_sequence from voyage_port,port_master where from_port_id = port_code and voyage_id = ? AND from_port_id in("
					+ portLists + ") order by port_sequence";
		} else {
			return "select from_port_id, port_sequence from voyage_port,port_master where from_port_id = port_code and voyage_id = ? order by port_sequence";
		}

	}

	public static final String sCheckExistVoyage = "select * from voyage where STATUS='C' AND VOYAGE_ID=?";

	public static final String sCheckUserPortList = "select EMP_ID,PORT from employee_master where LOGIN_FLAG='A' and EMP_ID=?";

	public static final String getVoyageParty = "select FLAG from VESSEL_MASTER VM INNER JOIN voyage V ON VM.VESSEL_CODE=V.VESSEL_ID   where voyage_id= ?";

	public static final String checkETD1 = "select to_char(ETA,'dd/MM/yyyy hh:MM:ss') as eta,(STAY_HRS + berth_hour) as stayhrs,(STAY_MIN+berth_min) as stayMin,STAY_HRS_CON from voyage_port where VOYAGE_ID= ? AND FROM_PORT_ID= ? AND PORT_SEQUENCE= ?";
	
	public static final String checkETD = "select distinct vp.voyage_id from voyage_port vp,voyage v , sector_master sm where  to_date(?,'DD/MM/YYYY') >= (NOW()::DATE -7 ) and ( (now()::date- to_date(?,'DD/MM/YYYY')) <=2  ) "
			+ " and vp.voyage_id=v.voyage_id and v.sector_id=sm.SECTOR_CODE   AND vp.VOYAGE_ID= ? AND FROM_PORT_ID= ? AND PORT_SEQUENCE= ?";

	public static final String after48approvedloading = "select * from FLSAPPROVED_24HRS_new where VOYAGE_ID= ? AND POL= ? AND TRIM(PORT_SEQUENCE)= ?";

	public static final String getUserCompany = "select COMPANY_CODE,LOGIN_FLAG from employee_master where EMP_ID=?";

	public static final String getUserCompanyCode = "select s.SEC_COMPANY_CODE from voyage v,sector_master s where v.sector_id = s.sector_code and v.VOYAGE_ID= ? ";

	public static final String getExVoyage = "select ex_voyage from transhipment_booking where book_req_id = ?";

	public static final String getAutoGenerateLoadingId = "select 'LO' || nextval('LOADING_ID_SEQ')";

	public static final String SInsertLoadingSummary = "INSERT INTO LOADING_SUMMARY (LOADING_ID,BOOK_DTL_ID,VOYAGE_ID,SAILING_DT,MLO,POL,PORT_SEQUENCE,POD,POD_SEQ,FPOD,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,MH40,DH40,RH40,DI20,DI40,DI45,MI20,MI40,ODO20,ODO40,OOGI20,OOGI40,FLEXI_20,FLEXI_40,NO_OF_TEUS,TOTAL_WEIGHT,OOG_SLOT_LOSS,REMARKS,WO_NO,IMCO_20,IMCO_40,STACK_TYPE,INCHARGE,INVOICE_TO,SHIPMENT,SHIPPER_ID,BL_GENERATED,EXVOYAGE,SLOT_CODE,CREATED_BY,flag,CREATED_DT,LOADING_DT,SUBSLOT,SPECIAL,TOTAL_MOVES,BILLING_TERMS) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,NOW(),NOW(),?,?,?,?)";

	public static final String sUpdateLoadingSummary = " UPDATE LOADING_SUMMARY SET SAILING_DT = to_date(?,'dd/MM/yyyy hh24:mi'),M20 = ? ,M40 = ?,M45 = ?,D20 = ?,D40 = ?,D45 = ?,R20 = ?,R40 = ?,OOG20 = ?,OOG40 = ?,RI20 = ?,RI40 = ?,MH40 = ?,DH40 = ?,RH40 = ?,DI20 = ?,DI40 = ?,DI45= ?, MI20 = ?,MI40 = ?,ODO20= ?,ODO40= ?,OOGI20= ?,OOGI40= ?,FLEXI_20 = ?,FLEXI_40 = ?,NO_OF_TEUS = ?,TOTAL_WEIGHT = ?,OOG_SLOT_LOSS = ?,REMARKS = ?,IMCO_20 = ?,IMCO_40 = ?,MODIFIED_BY = ?,imco_flag=?,FLEXI_FLAG=?,SPECIAL=?,SHIPMENT=?,TOTAL_MOVES=?,WO_NO=?,MODIFIED_DT=NOW() WHERE LOADING_ID = ? ";

	public static final String sUpdateLoadingSummaryCorrection = " UPDATE LOADING_SUMMARY SET M20 = ? ,M40 = ?,M45 = ?,D20 = ?,D40 = ?,D45 = ?,R20 = ?,R40 = ?,OOG20 = ?,OOG40 = ?,RI20 = ?,RI40 = ?,MH40 = ?,DH40 = ?,RH40 = ?,DI20 = ?,DI40 = ?,DI45= ?, MI20 = ?,MI40 = ?,ODO20= ?,ODO40= ?,OOGI20= ?,OOGI40= ?,FLEXI_20 = ?,FLEXI_40 = ?,NO_OF_TEUS = ?,OOG_SLOT_LOSS = ?,REMARKS = ?,IMCO_20 = ?,IMCO_40 = ?,MODIFIED_BY = ?,MODIFIED_DT=NOW(),TOTAL_WEIGHT=0,TOTAL_MOVES=0 WHERE LOADING_ID = ? ";

	public static final String trans_booking_old_dtl_stop_assigning = " update transhipment_request_detail set  flag12  =6,flag23 =6,flag34  =6,remarks=remarks||'-'||?   where booking_req_dtl_id  in(select book_dtl_id  from loading_summary  where  loading_id  =?)";
	
	public static final String sDeleteLoadingSummary = "DELETE FROM LOADING_SUMMARY WHERE LOADING_ID= ?";
	
	public static final String GET_JVNO_LOADING_ID = "select journal_no from journalvoucher_hdr   where   journal_narration  in ( "
	+ "select distinct systemnarration from jv_ts_port_cost_bk  where   loading_no =?) "
	+ "union "
	+ "select journal_no from journalvoucher_hdr   where journal_narration  in ( "
	+ "select distinct systemnarration from trans_posting_with_thcphc_old_bk  where   loading_no =?)";
	
	public static final String checkLoading = "select * from LOADING_SUMMARY where VOYAGE_ID=? and POL=? and PORT_SEQUENCE=? and APPROVED_BY is null ";

	public static final String checkSailing = "select * from LOADING_SUMMARY where VOYAGE_ID=? and POL=? and PORT_SEQUENCE=? and SAILING_DT::DATE >= NOW()::DATE - 30 and ( now()::date-SAILING_DT::DATE )<=2   and APPROVED_BY is null and APPROVED_DT is null";

	public static final String checkApprove = "select SAILING_DT from LOADING_SUMMARY where VOYAGE_ID=?  and POL=? and PORT_SEQUENCE=? and   APPROVED_BY is null and APPROVED_DT is null and SAILING_DT::DATE <= NOW()::DATE  order by SAILING_DT desc";

	public static final String getPortNAme = "select a.port_name from LOADING_SUMMARY ,port_master a where loading_id = ? and a.port_code=pol";

	public static final String sGenerateBill = "INSERT INTO Bill_of_lading_hdr (BL_NO,LOADING_NO,MLO,SHIPPER,CONSIGNEE,VOYAGE,POL,POD,POT,FPOD,PLACE_OF_DELIVERY,FR_PAID_AT,NOTIFY_PARTY,NO_OF_PKGS,DESCRIPTION_OF_GOODS,GROSS_WEIGHT,BL_TMPVOYAGE,CREATED_BY,CREATED_DT,BL_DATE,BL_TYPE,TRANSHIPMENT_FLAG,MARKS,BL_TEMPTOTAL,EX_VESSEL,bl_pqno) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,NOW(),NOW(),'S',0,'SOC','-',?,?)";

	public static final String sApproveLoading = "update LOADING_SUMMARY set APPROVED_BY = ?, APPROVED_DT = NOW(), UNLOCK_BY = NULL, UNLOCK_DT = NULL, status = 0 where loading_id = ?";

	public static final String blCheckQuery = "select trim(BL_GENERATED) from LOADING_SUMMARY where loading_id = ?";

	public static final String unlockLoading = "update LOADING_SUMMARY set APPROVED_BY = NULL, APPROVED_DT = NULL, UNLOCK_BY = ?, UNLOCK_DT = NOW(), STATUS = 1 where  loading_id = ?";

	public static final String deleteBl = "delete from bill_of_lading_hdr where loading_no = ?";

	public static final String adminInlockFirst = " SELECT count(*) from LOADING_SUMMARY_DRAFT where loading_id=?";

	public static final String sinsertLoadingSummaryDraft = "INSERT INTO LOADING_SUMMARY_DRAFT (LOADING_ID,BOOK_DTL_ID,VOYAGE_ID,SAILING_DT,MLO,POL,PORT_SEQUENCE,POD,POD_SEQ,FPOD,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,MH40,DH40,RH40,DI20,DI40,DI45,MI20,MI40,ODO20,ODO40,OOGI20,OOGI40,FLEXI_20,FLEXI_40,NO_OF_TEUS,TOTAL_WEIGHT,OOG_SLOT_LOSS,REMARKS,WO_NO,IMCO_20,IMCO_40,STACK_TYPE,INCHARGE,INVOICE_TO,SHIPMENT,SHIPPER_ID,BL_GENERATED,EXVOYAGE,SLOT_CODE,CREATED_BY,flag,CREATED_DT,LOADING_DT,DRAFT_APPROVED_BY,DRAFT_APPROVED_DT,APPROVED_BY,APPROVED_DT,imco_flag,FLEXI_FLAG,SUBSLOT,SPECIAL,BILLING_TERMS)"
			+ "SELECT LOADING_ID,BOOK_DTL_ID,VOYAGE_ID,SAILING_DT,MLO,POL,PORT_SEQUENCE,POD,POD_SEQ,FPOD,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,MH40,DH40,RH40,DI20,DI40,DI45,MI20,MI40,ODO20,ODO40,OOGI20,OOGI40,FLEXI_20,FLEXI_40,NO_OF_TEUS,TOTAL_WEIGHT,OOG_SLOT_LOSS,REMARKS,WO_NO,IMCO_20,IMCO_40,STACK_TYPE,INCHARGE,INVOICE_TO,SHIPMENT,SHIPPER_ID,BL_GENERATED,EXVOYAGE,SLOT_CODE,CREATED_BY,flag,CREATED_DT,LOADING_DT,DRAFT_APPROVED_BY,DRAFT_APPROVED_DT,APPROVED_BY,APPROVED_DT,imco_flag,FLEXI_FLAG,SUBSLOT,SPECIAL,BILLING_TERMS FROM LOADING_SUMMARY WHERE LOADING_ID= ? ";

	public static final String sUpdateLoadingSummaryDraft = "UPDATE LOADING_SUMMARY_DRAFT SET SAILING_DT = to_date(?,'dd/MM/yyyy hh24:mi'),M20 = ? ,M40 = ?,M45 = ?,D20 = ?,D40 = ?,D45 = ?,R20 = ?,R40 = ?,OOG20 = ?,OOG40 = ?,RI20 = ?,RI40 = ?,MH40 = ?,DH40 = ?,RH40 = ?,DI20 = ?,DI40 = ?,DI45= ?, MI20 = ?,MI40 = ?,ODO20= ?,ODO40= ?,OOGI20= ?,OOGI40= ?,FLEXI_20 = ?,FLEXI_40= ?,NO_OF_TEUS = ?,TOTAL_WEIGHT = ?,OOG_SLOT_LOSS = ?,REMARKS = ?,IMCO_20 = ?,IMCO_40 = ?,ADMIN_UNLOCK_STATUS = ? ,SPECIAL=?,SHIPMENT=?,WO_NO=?,MODIFIED_BY = ?,MODIFIED_DT=NOW() WHERE LOADING_ID = ? ";

	public static final String blValue = "select bl_no from bill_of_lading_hdr where loading_no = ?";

	public static final String isSecLeg = "select loading_id from LOADING_SUMMARY where APPROVED_BY is not null and APPROVED_DT is not null and BL_GENERATED ='C' and loading_id = ?";

	public static final String deleteLoadingDraft = " delete from LOADING_SUMMARY_DRAFT where loading_id = ?";

	public static final String sInsertCorrectionAdvice = "INSERT INTO CORRECTION_ADVISE ( FC_ADVISE_NO , VESSEL , VOYAGE , LOADING_NO , POL , POD , SAILING_DT , STATUS , ADVICE_REMARKS , CREATED_BY , CREATED_DT) VALUES (?,?,?,?,?,?,?,?,?,?,NOW())";

	public static final String getCorrectionId = "select 'CA' || nextval('fc_Advice_no_seq')"; 

	public static final String checkininvoice = "select  LOADING_NO from VIEW_BL_CHECKIN_SI_GI where VOYAGE_NO=? and POL=? and POL_SEQ=?";

	public static final String Quantity = "SELECT (COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20,0) + COALESCE(OOG20,0) + COALESCE(RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0)) as total20 , (COALESCE(M40, 0)+  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40,0) + COALESCE(OOG40,0) + COALESCE(RI40,0) +COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0))   AS TOTAL40 FROM LOADING_SUMMARY WHERE LOADING_ID= ? ";

	public static final String sGetUpadteDetailQuery = "select LOADING_ID,to_Char(SAILING_DT,'dd/MM/yyyy hh24:mi') as SAILING_DT,MLO,get_company(mlo) as mlo_name,POL,PORT_SEQUENCE,POD,POD_SEQ,FPOD,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,MH40,DH40,RH40,DI20,DI40,DI45,MI20,MI40,ODO20,ODO40,OOGI20,OOGI40,FLEXI_20,FLEXI_40,NO_OF_TEUS,TOTAL_WEIGHT,OOG_SLOT_LOSS,REMARKS,WO_NO,IMCO_20,IMCO_40,STACK_TYPE,INCHARGE,INVOICE_TO,SHIPMENT,SHIPPER_ID,BL_GENERATED,EXVOYAGE,SLOT_CODE,get_company(SLOT_CODE) as slot_name ,LOADING_DT,flag,SUBSLOT,get_company(SUBSLOT) as SUBSLOT_name,Total_Moves,BILLING_TERMS from LOADING_SUMMARY where loading_id = trim(?)";

	public static final String getLoadingStatus = "select APPROVED_BY from LOADING_SUMMARY where loading_id = trim(?) and APPROVED_BY is  null";

	public static final String blCount = "select count(*) as count from singleinvoice_bl_dtl where bl_no = ?";

	public static final String sGetVesselName = "select vessel_name from voyage v INNER JOIN vessel_master vm on v.vessel_id=vm.vessel_code where voyage_id = ?";

	public static final String sGetVesselCode = "select vessel_id from voyage  where voyage_id = ?";

	public static final String activityservice = "select sector_name from voyage v,sector_master s,activity_master a where "
			+ "v.sector_id=s.sector_code and v.ACTIVITY_CODE=a.ACTIVITY_CODE AND voyage_ID=?";

	public static final String getContainers = "SELECT sum(M20+M40+M45) as EMPTY,sum(D20+D40+D45) as DRY FROM Loading_Summary WHERE VOYAGE_ID = ? and POL = ? and PORT_SEQUENCE = ? ";

	public static final String addAgencyTariff = " insert into AGENCY_TARIFF_HDR (VESSEL_ID,VOYAGE_ID,"
			+ "POL,SERVICE,TOTAL_EMPTY,TOTAL_DRY,EMPTY_RATE,DRY_RATE,AMT_EMPTY,AMT_DRY,CREATED_BY,CREATED_DATE,PORT_SEQ) values (?,?,?,?,?,?,?,?,?,?,?,NOW(),?) ";

	public static final String deleteAgencyTariff = "Delete from AGENCY_TARIFF_HDR where VOYAGE_ID = ? and POL = ? and PORT_SEQ = ? and SERVICE = ? ";

	public static final String get_MLO_Name = "select GET_COMPANY(?) as mloName";

	public static final String GET_LDING_RMKS = " select remarks  from loading_summary  where loading_id  in (select loading_no from correction_advise  where fc_advise_no  = ? ) ";
	
	public static final String UpdateSailingDate = "update loading_summary set SAILING_DT = ? where VOYAGE_ID=? and pol=? ";

	public static final String SGetTranshipmentPort = "select pol as pol,polseq as polSeq,pot1 as pot1,POT1_SEQ as pot1Seq,POT2 as pot2,POT2_SEQ as pot2Seq,POT3 as pot3,POT3_SEQ AS pot3Seq,POT4 AS pot4,POT4_SEQ AS pot4Seq,fpod AS fpod from TRANSHIPMENT_REQUEST_DETAIL where TRANSHIPMENT_DTL_ID= ? ";

	public static final String sDraftApproveLoading = "update LOADING_SUMMARY set DRAFT_APPROVED_BY = ?, DRAFT_APPROVED_DT = NOW() where loading_id = ?";

	public static final String getLoadingSummaryDetails = "select  to_char(SAILING_DT,'dd/MM/yyyy hh24:mi') as sailingDate,M20 as m20,M40 as m40,M45 as m45,D20 as d20,D40 as d40,D45 as d45,R20 as r20,R40 as r40,OOG20 as OOG20,OOG40 as OOG40,RI20 as rI20, "
			+ "RI40 as rI40	,MH40	as mH40,DH40	as DH40,RH40	as rH40,DI20 as dI20	,DI40 as dI40	,DI45 as dI45 ,MI20 as mI20, MI40 as mI40 ,ODO20 as odo20,ODO40 as odo40 ,OOGI20 as oogi20,OOGI40 as oogi40, FLEXI_20 as flexi20,FLEXI_40 as flexi40,COALESCE(NO_OF_TEUS,0) as totalTues, "
			+ "COALESCE(TOTAL_WEIGHT,0)	as weight,COALESCE(OOG_SLOT_LOSS,0) as oogslotLoss	,REMARKS as REMARKS	,WO_NO	as woNumber,IMCO_20	 as im20,IMCO_40 as im40	, "
			+ "STACK_TYPE as stack,SLOT_CODE as slotId,to_char(LOADING_DT,'dd/MM/yyyy hh24:mi') as loadingDate, "
			+ "COALESCE(to_char(Approved_DT,'dd/MM/yyyy hh24:mi'),'') as approvedDt,COALESCE(approved_by,'') as approvedBy, "
			+ "COALESCE(to_char(unlock_DT,'dd/MM/yyyy hh24:mi'),'') as unlockDt,COALESCE(unlock_By,'') as unlockBy, "
			+ "COALESCE(to_char(modified_dt,'dd/MM/yyyy hh24:mi'),'') as modifiedDt,COALESCE(modified_by,'') as modifiedBy "
			+ " from LOADING_SUMMARY where loading_id=?";

	public static final String getVoyPolandPort = "select voyage_id,pol,PORT_SEQUENCE from loading_summary where loading_id =?";

	public static final String sUpateBlRemarksLoading = "UPDATE BILL_OF_LADING_HDR SET GROSS_WEIGHT = ? ,NO_OF_PKGS= ?,DESCRIPTION_OF_GOODS= ?,MODIFIED_BY=? ,MODIFIED_DT=NOW() WHERE LOADING_NO = ?";

	public static final String sUpateBlRemarksLoading1 = "UPDATE BILL_OF_LADING_HDR SET NO_OF_PKGS= ?,DESCRIPTION_OF_GOODS= ?,MODIFIED_BY=? ,MODIFIED_DT=NOW() WHERE LOADING_NO = ?";

	public static final String INSERT_SLOT_LOAD_LIST = "INSERT INTO slot_msg_hdr (slot_msg_id,slot_msg_dt,vessel_id,voyage_no,port,sailing_dt,created_by,created_dt) "
			+ " select ?,NOW(),VESSEL_ID,VOYAGE_NO,pol,?,?,NOW() from"
			+ "(select distinct NOW(),VESSEL_ID,VOYAGE_NO,b.pol,NOW(),NOW(),a.BOOK_DTL_ID from TRANS_DISCHARGE_LOAD a "
			+ "  INNER join booking_request_detail b on  a.BOOK_DTL_ID=b.BOOK_DTL_ID "
			+ "  INNER JOIN booking_request_HEADER h on h.book_req_id=b.book_req_id "
			+ " where  a.BOOK_DTL_ID in (select book_dtl_id from loading_summary where loading_id =?))temp1";

	public static final String INSERT_SLOT_LOAD_DTL_LIST = "   INSERT INTO slot_msg_DTL (slot_msg_dtl_id,slot_msg_id,mlo_code,slot,CONTAINER_NO,SLOT_SIZE,STOWAGE,WEIGHT,  pol,pod,fpod,REFER_TEMP,clas,OOG_UN_NO,CONTR_TYPE,MLO_SHRT_NAME,SLOT_LOSS,POL_SEQ,STACK_TYPE,SUBSLOT,book_dtl_id) "  
				+" select 'SMD'||nextval('SLOT_MSG_DTL_SEQ'),?,b.mlo,slot,CONTAINER_NO||check_digit,SIZE_TYPE,case When COALESCE(btrim(STOWAGE::text), ''::text)  = '' or STOWAGE is null "
				+" then 101010 ELSE cast(STOWAGE as int)  END STOWAGE,TOTAL_WEIGHT::double precision, "
				+" b.pol,b.pod,b.fpod,REEFER_SET_TEMP,IMCO,UNNO ,  "
				+" case When  DESIGNATION like 'T/S' then 'FULL' ELSE DESIGNATION END  CONTR_TYPE,get_company(b.mlo) mlo_short_name, "  
				+" case When  OUT_OF_GUAGE_IND like 'Y' then 1 ELSE 0 END  SLOT_LOSS,POLSEQ,STACK,SUBSLOT,a.book_dtl_id  from TRANS_DISCHARGE_LOAD a   "
				+" INNER join booking_request_detail b on  a.BOOK_DTL_ID=b.BOOK_DTL_ID   INNER JOIN booking_request_HEADER h "
				+" on h.book_req_id=b.book_req_id   where a.BOOK_DTL_ID in (select book_dtl_id from loading_summary where loading_id =?)";
	
	public static final String updateSlotDtls="update SLOT_MSG_DTL set bill_no=null,modified_by=null,modified_Date=null where BILL_NO IN (select bl_no from bill_of_lading_hdr where loading_no = ?)";
	
	public static final String getSlotDtls="select count(*) from SLOT_MSG_DTL where BILL_NO IN (select bl_no from bill_of_lading_hdr where loading_no = ?)";
	
	/*public static final String check_quotaion_exist="select distinct a.QUOTATION_NO from VW_BL_QT_DTLS a,VW_BL_FOR_INVOICE_GEN b where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL " 
													+" and a.bl_no=b.bl_no "
													+" and b.actual_payer=a.MLO_id AND a.bl_no in (select bl_no from BILL_OF_LADING_HDR where loading_no in ( select loading_id from loading_summary where loading_id= ?)) ";*/
//	public static final String check_quotaion_exist=" with t as ( "
//													+" select pol,fpod,mlo,sailing_dt from loading_summary where loading_id= ?) "
//													+" select count(*) from quotation qo inner join quotation_port_pair qp on qo.quotation_no =qp.quotation_no  "
//													+" where  (pol,pod,mlo_id) in (select pol,fpod,mlo from t) and (select sailing_dt::date from t )   BETWEEN VALID_FROM::date AND VALID_TILL::date and qo.active='Y' ";
//	
	
//	public static final String check_quotaion_exist= "with t as ( select pol,fpod,mlo,sailing_dt,(SELECT  count(*) from  inv_quote_pick_iso where service_code =get_sector(voyage_id) and  pol_iso=get_port_iso(pol) and  pod_iso =get_port_iso(fpod)) isoCount from loading_summary where  loading_id=  ? ) "
//			+ " select count(*) from quotation qo inner join quotation_port_pair qp on qo.quotation_no =qp.quotation_no " 
//			+ " where (case when (select isoCount from t )=0 then ((pol,pod,mlo_id) in (select pol,fpod,mlo from t)) else ((get_port_iso(pol),get_port_iso(pod),mlo_id) in (select get_port_iso(pol),get_port_iso(fpod),mlo from t)) end) and (select sailing_dt::date from t ) between VALID_from and  case when VALID_TILL is null then now() :: timestamp without time zone else VALID_TILL end and qo.active='Y' ";	
	
	public static final String check_quotaion_exist= "select count(*) from get_quote_by_loading(?)";
	
	/*public static final String SINSERT_CORRECTION_ADVICE="INSERT INTO correction_advise(fc_advise_no, loading_no, vessel, voyage, pol, pod, sailing_dt,status, advice_remarks, "
            					+" port_sequence, pod_seq, fpod, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40,di45,  " 
            					+" mi20, mi40,odo20,odo40,oogi20,oogi40, flexi_20, flexi_40, imco_20, imco_40, total_weight, oog_slot_loss, mlo, no_of_teus, created_by, created_dt ) "
            					+" VALUES (?, ?, ?, ?, ?, ?, to_date( ? ,'dd/MM/yyyy hh24:mi'), ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, now() )"; 
	*/
	public static final String sFETCH_CORRECTION_ADVICE=" select email_id as mailId,approved_by as approvedBy,cost as correctionCost,cost_type as costType from correction_advise ca INNER JOIN employee_master em on ca.created_by=em.emp_id where fc_advise_no = ? ";
	
	public static final String sFETCH_REJECT_CORRECTION_ADVICE=" select email_id as mailId,approved_by as approvedBy,cost as correctionCost,cost_type as costType from correction_advise ca INNER JOIN employee_master em on ca.created_by=em.emp_id where fc_advise_no in (?) ";

	
	public final static String GET_COUNT_CONTAINER = "select count(*) countdta,flag,TRANSHIPMENT_DTL_ID from (select a.TRANSHIPMENT_DTL_ID,"
			+ "			 b.flag,coalesce(a.M20,0)-coalesce(bM20,0) M20,coalesce(M40,0)-coalesce(bM40,0) M40,coalesce(M45,0)-coalesce(bM45,0) M45,coalesce(D20,0)-coalesce(bD20,0) D20,coalesce(D40,0)-coalesce(bD40,0) D40,coalesce(D45,0)-coalesce(bD45,0) D45, "
			+ "			coalesce(a.R20,0)-coalesce(bR20,0) R20,coalesce(R40,0)-coalesce(bR40,0) R40,coalesce(OOG20,0)-coalesce(bOOG20,0) OOG20,coalesce(OOG40,0)-coalesce(bOOG40,0) OOG40,coalesce(RI20,0)-coalesce(bRI20,0) RI20,coalesce(RI40,0)-coalesce(bRI40,0) RI40, "
			+ "			coalesce(a.MH40,0)-coalesce(bMH40,0) MH40,coalesce(DH40,0)-coalesce(bDH40,0) DH40,coalesce(RH40,0)-coalesce(bRH40,0) RH40,coalesce(DI20,0)-coalesce(bDI20,0) DI20,coalesce(DI40,0)-coalesce(bDI40,0) DI40,coalesce(MI20,0)-coalesce(bMI20,0) MI20, "
			+ "			coalesce(a.MI40,0)-coalesce(bMI40,0) MI40,  coalesce(WEIGHT,0)-coalesce(bWEIGHT,0) WEIGHT, coalesce(oog_slot_loss,0)-coalesce(boog_slot_loss,0) oog_slot_loss "
			+ "			from (select booking_req_dtl_id,TRANSHIPMENT_DTL_ID,ls.M20,  ls.M40,  ls.M45,  ls.D20,  ls.D40,  ls.D45,  ls.R20,  ls.R40,  ls.OOG20,  ls.OOG40,  ls.RI20,  ls.RI40, "
			+ "			ls.MH40,  ls.DH40,  ls.RH40,  ls.DI20,  ls.DI40,  ls.MI20,  ls.MI40,    ls.NO_OF_TEUS TOTAL_TUES,  ls.TOTAL_WEIGHT WEIGHT, "
			+ "			ls.OOG_SLOT_LOSS        from      TRANSHIPMENT_REQUEST_DETAIL dtl,TRANSHIPMENT_REQUEST_HEADER hdr,loading_summary ls "
			+ "			where hdr.BOOK_REQ_ID=dtl.BOOK_REQ_ID and dtl.booking_req_dtl_id=ls.book_dtl_id and TRANSHIPMENT_DTL_ID=?) A     left join "
			+ "	(select  ls.flag,TRANSHIPMENT_DTL_ID,sum(coalesce(ls.M20,0)) bM20,coalesce(sum(ls.M40),0) bM40,  "
			+ "			coalesce(sum(ls.M45),0) bM45,  "
					+ "			coalesce(sum(ls.D20),0) bD20,coalesce(sum(ls.D40),0) bD40,coalesce(sum(ls.D45),0) bD45,  "
				+ "			coalesce(sum(ls.R20),0) bR20,coalesce(sum(ls.R40),0) bR40,coalesce(sum(ls.OOG20),0) bOOG20,coalesce(sum(ls.OOG40),0) bOOG40,coalesce(sum(ls.RI20),0) bRI20,coalesce(sum(ls.RI40),0) bRI40,coalesce(sum(ls.MH40),0) bMH40, " 
				+ "			coalesce(sum(ls.DH40),0) bDH40,coalesce(sum(ls.RH40),0) bRH40,coalesce(sum(ls.DI20),0) bDI20,coalesce(sum(ls.DI40),0) bDI40,coalesce(sum(ls.DI45),0) bDI45,coalesce(sum(ls.MI20),0) bMI20,coalesce(sum(ls.MI40),0) bMI40  "
				+ "			,coalesce(sum(ls.TOTAL_WEIGHT),0) bweight,coalesce(sum(ls.oog_slot_loss),0) boog_slot_loss  "
				+ "			from   "
		     	+ "	   (select ls.flag,BD.TRANSHIPMENT_DTL_ID,ls.M20,ls.M40,ls.M45,ls.D20,ls.D40,ls.D45,ls.R20,ls.R40,ls.OOG20,ls.OOG40,ls.RI20,ls.RI40,ls.MH40,ls.DH40,ls.RH40,ls.DI20, "
	+ "	ls.DI40,ls.DI45,ls.MI20,ls.MI40,ls.TOTAL_WEIGHT,ls.oog_slot_loss from   BOOKING_REQUEST_DETAIL BD   "
			+ "	       inner join loading_summary ls on ls.BOOK_DTL_ID=BD.BOOK_DTL_ID where BD.approved_by is not null and  BD.approved_by<>'' "
		        	+ "	union "
	+ "	select ls.flag,ls.TRANSHIPMENT_DTL_ID,ls.M20,ls.M40,ls.M45,ls.D20,ls.D40,ls.D45,ls.R20,ls.R40,ls.OOG20,ls.OOG40,ls.RI20,ls.RI40,ls.MH40,ls.DH40,ls.RH40,ls.DI20, "
	+ "	ls.DI40,ls.DI45,ls.MI20,ls.MI40,BD.TOTAL_WEIGHT,ls.oog_slot_loss from   BOOKING_REQUEST_DETAIL ls   "
			+ "	       left join loading_summary BD on ls.BOOK_DTL_ID=BD.BOOK_DTL_ID where  (ls.approved_by is null or  ls.approved_by='') and  ls.book_req_id not in (select book_req_id from booking_request_header where voyage_no='ITT') "
		        	+ "	) ls "
						+ "	where "      	 
					   	+ "	ls.flag in (select flag from loading_summary where loading_id =?) and TRANSHIPMENT_DTL_ID=? " 
						+ "	group by TRANSHIPMENT_DTL_ID ,ls.flag  ) B       on (B.TRANSHIPMENT_DTL_ID=A.TRANSHIPMENT_DTL_ID) ) R where m20 <=0 and m40 <=0   and m45 <=0 " 
			+ "			and  d20 <=0 and d40 <=0   and d45 <=0 and r20<=0 and r40<=0 and oog20<=0 and oog40<=0 and ri20<=0 and ri40<=0 group by  flag,TRANSHIPMENT_DTL_ID";
	 
	public final static String GET_BOOKING_FLAG ="select trans_flag,TRANSHIPMENT_DTL_ID from  booking_request_detail,loading_summary where booking_request_detail.book_dtl_id=loading_summary.book_dtl_id and loading_summary.loading_id=? ";
	public final static String CHECK_LEG_DATA="select count(*) countdata,coalesce(max(flag)::int,1) as flag,TRANSHIPMENT_DTL_ID,fpod from booking_request_detail where TRANSHIPMENT_DTL_ID in(select TRANSHIPMENT_DTL_ID from booking_request_detail b,loading_summary l where b.book_dtl_id=l.book_dtl_id and l.loading_id=?) group by TRANSHIPMENT_DTL_ID,fpod ";
	
	public final static String CHECK_BUNKER_CONFIRMATION="Select COUNT(*) from voyage voy INNER JOIN vessel_master vm on voy.vessel_id=vm.vessel_code  INNER JOIN sector_master sm on sm.sector_code=voy.sector_id " 
									+ " where  voy.created_date::date >= to_date('01/07/2016','DD/MM/YYYY')  and voy.third_party='S' "
									+ " and activity_code in ('A0001','A0002') and sec_CompaNy_Code='C0001'   and voy.voyage_id= ? ";
	
//	public final static String CHECK_BUNKER_CONFIRMATION_PRE_VOYAGE="select count(*) from VIEW_BUNKERCLOSING_FO_NEW where next_qty >= 5 and pre_voyage = ?";
	
//	public final static String CHECK_BUNKER_CONFIRMATION_PRE_VOYAGE="select count(*) from departure_rob_dtl where departure_id  in (select departure_id from vessel_departure_hdr where voyage_no= ? and trim(PORT_SEQUENCE) ||'-'||port_id IN (?) )  and (fuel_type_id='BT012' or fuel_type_id='BT010')  and rob_departure_qty > 5";

	public final static String CHECK_BUNKER_CONFIRMATION_PRE_VOYAGE =
		    "select coalesce(sum((case when coalesce(bosp_fo_qty,0) > 5 then 1 else 0 end) "
		  + "+ (case when coalesce(bosp_do_qty,0) > 5 then 1 else 0 end)),0) "
		  + "from vessel_departure_hdr "
		  + "where voyage_no = ? and trim(PORT_SEQUENCE) ||'-'|| port_id IN (?)";
	
	public final static String CHECK_BUNKER_CONFIRMATION_ON_HIRE="select count(*) from on_hire  where onhire_fo_qty >=5 and voyage_id= ? ";
	
	public final static String CHECK_CHARTER_CONFIRMATION_VOYAGE ="select count(*) from vessel_approval_chrtrhire_dtl vad where charter_hire_code in ( " 
						+ " select charter_hire_code from VESSEL_APPROVAL_CHRTRHIRE_hdr where vessel_Code in (Select vessel_id from voyage where  voyage_id= ? )) "
						+ " and to_date(?,'DD/MM/YYYY') between FROM_DATE::date  and  TO_DATE::date and charter_hire_amount > 0";
	
	//public final static String CHECK_PURCHASEQUOTE_CONFIRMATION ="select count(*) from voyage voy INNER JOIN sector_master sm on sm.sector_code=voy.sector_id INNER JOIN vendor_master vm on voy.vessel_optr=vm.vendor_short_name where voy.third_party='T' and sm.sec_CompaNy_Code='C0001' and  voy.activity_Code='A0003' and vendor_code not in ('V00621')   and voyage_id= ? ";
	
	public final static String CHECK_PURCHASEQUOTE_CONFIRMATION ="select count(*) from voyage voy INNER JOIN sector_master sm on sm.sector_code=voy.sector_id where voy.third_party='T' and sm.sec_CompaNy_Code in('C0001','C0003','C0028','C0029') and  voy.activity_Code='A0003'  and upper(trim(voy.vessel_optr)) not in ('IWS') and voy.sector_id not in('CCG SERVICE') and voy.voyage_id= ? ";
	
	public final static String CHECK_PURCHASEQUOTE_WSHIPMENT="with t as ( "
					+" select vendor_code,sector_id,shipment,pol,pod,LO.LOADING_ID,LO.VOYAGE_ID,SAILING_DT "
					+" from loading_summary lo INNER JOIN voyage voy on lo.voyage_id=voy.voyage_id " 
					+" INNER JOIN vendor_master vm on voy.vessel_optr=vm.vendor_short_name "
					+" where lo.loading_id= ? " 
					+" 	) "
					+" select count(*) from purchase_quotation pq inner join purchase_quotation_port_pair pqd on pq.QUOTATION_NO =pqd.QUOTATION_NO " 
					+" where (vendor_id,sector,get_port_iso(pol),get_port_iso(pod),terms_of_shipment ) in (select vendor_code,sector_id,get_port_iso(pol),get_port_iso(pod),shipment from t) "
					+" and  (select SAILING_DT::date from t) between valid_from::date and valid_till::date ";

	public final static String CHECK_PURCHASEQUOTE_WOSHIPMENT="with t as ( "
			+" select vendor_code,sector_id,'FIFO' AS shipment,pol,pod,LO.LOADING_ID,LO.VOYAGE_ID,SAILING_DT "
			+" from loading_summary lo INNER JOIN voyage voy on lo.voyage_id=voy.voyage_id " 
			+" INNER JOIN vendor_master vm on voy.vessel_optr=vm.vendor_short_name "
			+" where lo.loading_id= ? " 
			+" 	) "
			+" select count(*) from purchase_quotation pq inner join purchase_quotation_port_pair pqd on pq.QUOTATION_NO =pqd.QUOTATION_NO " 
			+" where (vendor_id,sector,get_port_iso(pol),get_port_iso(pod),terms_of_shipment ) in (select vendor_code,sector_id,get_port_iso(pol),get_port_iso(pod),shipment::text from t) "
			+" and  (select SAILING_DT::date from t) between valid_from::date and valid_till::date ";

	public final static String CHECK_PURCHASEQUOTE_NOSHIPMENT="with t as ( "
			+" select vendor_code,sector_id,shipment,pol,pod,LO.LOADING_ID,LO.VOYAGE_ID,SAILING_DT "
			+" from loading_summary lo INNER JOIN voyage voy on lo.voyage_id=voy.voyage_id " 
			+" INNER JOIN vendor_master vm on voy.vessel_optr=vm.vendor_short_name "
			+" where lo.loading_id= ? and vendor_code not in ('V00621')" 
			+" 	) "
			+" select count(*) from purchase_quotation pq inner join purchase_quotation_port_pair pqd on pq.QUOTATION_NO =pqd.QUOTATION_NO " 
			+" where (vendor_id,get_port_iso(pol),get_port_iso(pod) ) in (select vendor_code,get_port_iso(pol),get_port_iso(pod) from t) "
			+" and  (select SAILING_DT::date from t) between valid_from::date and valid_till::date ";
	
	public final static String ADVICE = "SELECT fc_advise_no as correctionId, loading_no as loadingId, vessel, voyage,   TO_CHAR( sailing_dt,'DD/MM/YYYY') as sailing_dt , "+
		      " status, created_by ||'-'||get_empname(created_by) as createdBy, TO_CHAR( created_dt,'DD/MM/YYYY hh24:mi')  as createdDate , approved_by ||'-'|| get_empname(approved_by) as approvedBy, TO_CHAR (approved_date,'DD/MM/YYYY hh24:mi') as approvedDt,rejected_by ||'-'|| get_empname(rejected_by) as rejectedBy, TO_CHAR (rejected_date,'DD/MM/YYYY hh24:mi') as rejectedDt,"+
		      " get_company(mlo) as mlo, port_sequence ||'-'|| pol as pol,pod_seq ||'-'|| pod as pod, fpod, m20, m40, m45, d20, d40, d45, "+
		     " r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40, "+
		      " mi20, mi40, flexi_20, flexi_40, imco_20, imco_40, total_weight,ODO20,ODO40,OOGI20,OOGI40, "+
		      " oog_slot_loss, no_of_teus,get_company(slot) as slotName,get_company(subslot) as subSlot,special,shipment,stack,wono,invoice_no,billingterms,department,requested_department reqdepartment"+
		 " FROM correction_advise ca where loading_no is not null ";
	
	public static final String getVoyaageCompanyCode = " select company_wise from voyage where voyage_id= ? ";
	
	public static final String CHECK_DEPARTURE_EXIST_OR_NOT=" select count(*) from vessel_departure_hdr  where bosp_dt::date  >= (NOW()::DATE -7 ) and (NOW()::date-bosp_dt::date) <= 2 and voyage_no= ? and port_id= ? and port_Sequence::int = ?";
	
	public static final String CHECK_DEPARTURE_EXIST_OR_NOT_FOR_VOYAGE = " select count(*) from vessel_departure_hdr  where voyage_no= ? and port_id= ? and port_Sequence::int = ?";
	
	
	
	
	public final static String sdeleteInvoicedSlotMessageContainer="DELETE from slot_msg_dtl where status = ?";
	
	public static final String sApprovedBy=" select count(*) from loading_summary where loading_id= ? ";

	public static final String sUpdateCorrectionAdvice(String methodId){
		
		String val= methodId.equals("CA") ? " approved_by=?,approved_date =now() " : "cr_approved_by=? , cr_approved_date = NOW() ";
		
		return   " UPDATE correction_advise SET  mlo=?,pol=?,port_sequence=?, pod=?, pod_seq=?,fpod=?, m20=?, m40=?, m45=?, "
				+ " d20=?, d40=?, d45=?, r20=?, r40=?, oog20=?, oog40=?, ri20=?, ri40=?, mh40=?, dh40=?, rh40=?, di20=?, "
				+ " di40=?,di45=?, mi20=?, mi40=?,odo20=?, odo40=?, oogi20=?, oogi40=?, flexi_20=?, flexi_40=?, imco_20=?, "
				+ " imco_40=?,no_of_teus=?, total_weight=?, oog_slot_loss=?, approve_remarks=?, cost=?, cost_type=?,"+val+"  WHERE fc_advise_no=?";
		
	}

	public static final String INSERT_BOOKING=" INSERT INTO BOOKING_REQUEST_DETAIL(BOOK_DTL_ID,BOOK_REQ_ID, MLO,POL,POD,FPOD,SLOT,SUBSLOT,M20, M40,M45, D20, D40, D45, R20, R40, OOG20, OOG40, RI20, RI40,MH40,DH40, RH40, DI20,DI40,DI45, MI20, MI40, ODO20, ODO40,OOGI20, OOGI40, FLEXI_20,FLEXI_40,TOTAL_TUES,WEIGHT,OOG_SLOT_LOSS,REMARKS,WO_NO,IM51_20 ,IM51_40,STACK,INVOICE_TO,SHIPMENT,STATUS,approved_by,FLAG,SHIPPER,CREATED_BY,POLSEQ,PODSEQ,SPECIAL,billing_terms,mode_of_booking,BOOK_REQ_DT,CREATED_DATE,approved_date)  VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),now(),now())";

	public final static String INSERT_TRANSHIPMENT_BOOKING_HDR = "INSERT INTO TRANSHIPMENT_REQUEST_HEADER (BOOK_REQ_ID, BOOK_REQ_DT, VESSEL_ID, VOYAGE_NO, SECTOR_ID,SLOT_AC,TRANSHIPMENT_TYPE,TRANSHIPMENTSELECT,BOOKING_MODE,CREATED_BY,CREATED_DATE,MODIFIED_BY,MODIFIED_DATE ) VALUES (?,now(),?,?,?,?,?,?,?,?,now(),null,null)";

	public static final String SInsertCorrectionLoadingSummary = "INSERT INTO LOADING_SUMMARY (LOADING_ID,BOOK_DTL_ID,VOYAGE_ID,SAILING_DT,MLO,POL,PORT_SEQUENCE,POD,POD_SEQ,FPOD,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,MH40,DH40,RH40,DI20,DI40,DI45,MI20,MI40,ODO20,ODO40,OOGI20,OOGI40,FLEXI_20,FLEXI_40,NO_OF_TEUS,TOTAL_WEIGHT,OOG_SLOT_LOSS,REMARKS,WO_NO,IMCO_20,IMCO_40,STACK_TYPE,INVOICE_TO,SHIPMENT,SHIPPER_ID,BL_GENERATED,SLOT_CODE,CREATED_BY,flag,SUBSLOT,SPECIAL,IS_DPA,APPROVED_BY,BILLING_TERMS,TOTAL_MOVES,APPROVED_DT,CREATED_DT,LOADING_DT)  VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,NOW(),NOW(),NOW()) ";

	public static final String sUpdateLoadingSummaryCA = " UPDATE LOADING_SUMMARY SET mlo=?,slot_code=?,SUBSLOT = ?,pol=?,port_sequence=?,pod=?,pod_Seq=?,fpod=?,M20 = ? ,M40 = ?,M45 = ?,D20 = ?,D40 = ?,D45 = ?,R20 = ?,R40 = ?,OOG20 = ?,OOG40 = ?,RI20 = ?,RI40 = ?,MH40 = ?,DH40 = ?,RH40 = ?,DI20 = ?,DI40 = ?,DI45= ?, MI20 = ?,MI40 = ?,ODO20= ?,ODO40= ?,OOGI20= ?,OOGI40= ?,FLEXI_20 = ?,FLEXI_40 = ?,NO_OF_TEUS = ?,TOTAL_WEIGHT = ?,OOG_SLOT_LOSS = ?,REMARKS = ?,IMCO_20 = ?,IMCO_40 = ?,MODIFIED_BY = ?,SPECIAL=?,SHIPMENT=?,SHIPPER_ID=?,TOTAL_MOVES=?,flag=?,BILLING_TERMS = ?,STACK_TYPE=?,WO_NO=?,INVOICE_TO =?,MODIFIED_DT=NOW() WHERE LOADING_ID = ? ";
	
	public static final String sUpateBlRemarksLoadingCA = "UPDATE BILL_OF_LADING_HDR SET MLO = ?,POL = ?,POD = ?,FPOD =?,CONSIGNEE = ?,NOTIFY_PARTY = ?, GROSS_WEIGHT = ? ,NO_OF_PKGS= ?,DESCRIPTION_OF_GOODS= ?,MODIFIED_BY=? ,MODIFIED_DT=NOW() WHERE LOADING_NO = ?";
	
	public static final String UPDATE_BOOKING_REQUEST_DETAIL = "UPDATE BOOKING_REQUEST_DETAIL set MLO=?,POL=?,POD=?,SLOT=?, SUBSLOT= ? , FPOD = ? ,M20 =?,M40=?,M45=?, D20=?,D40=?, D45=?,R20=?,R40=?,OOG20 =?,OOG40=?,RI20=?,RI40=?,MH40=?,DH40=?,RH40 = ?,DI20=?, DI40=?, DI45=?, MI20=?,MI40=?, ODO20=?,ODO40=?,OOGI20=?,OOGI40=?, FLEXI_20 =?,FLEXI_40 =?,TOTAL_TUES = ? ,WEIGHT = ?,OOG_SLOT_LOSS=?,REMARKS = ?,WO_NO=?,IM51_20=?,IM51_40 = ?,STACK = ?,INVOICE_TO =?,SHIPMENT=?,SHIPPER=?,POLSEQ = ?, PODSEQ=? ,SPECIAL=?,MODIFIED_BY = ?,MODIFIED_DATE=now(),flag=?, BILLING_TERMS = ?,mode_of_booking='CA' where BOOK_DTL_ID = ?";
	
	public static final String GET_TRANSHIPMENT_COUNT = "select count(*) from TRANSHIPMENT_REQUEST_DETAIL where BOOKING_REQ_DTL_ID = ?";
	
	public final static String GET_SUB_SLOT = "select mlo_CODE as id,MLO_SHORT_NAME as text from mlo_master where IS_SUB_SLOT='Y' order by mlo_NAME asc";


	public static final String SINSERT_CORRECTION_ADVICE_detial=" INSERT INTO correction_advise_detail(fc_advise_no,loading_id, vessel, voyage, sailing_dt, mlo,pol, pod, port_sequence, pod_seq, fpod, slot, subslot, stack, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40,flexi_20, flexi_40, imco_20, imco_40, oog_slot_loss, total_weight,no_of_teus, mh40, dh40, rh40, di20, di40, mi20, mi40, di45, odo20, odo40, oogi20, oogi40, wono, special, shipment, billingterms,advice_remarks,reason, created_by, created_dt,invoice_to) "
		    	+" VALUES ( ?, ?,?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?,?, now(),?) ";
			
	public static final String GET_BOOK_DTL_ID= "Select book_dtl_id from loading_summary where loading_id= ?";
	
	public static final String sUpdateCorrectionAdviceapprove = "update correction_advise_detail set ref_loading_id=?, APPROVED_DATE = NOW(),approve_remarks = ?, APPROVED_BY=?,cost = ?,cost_type=?  where   fc_advise_no_dtl = ?";
	
	public static final String Check_Correction_detail_count =" select count(*) from correction_advise_detail where rejected_by is null and fc_Advise_no = ?";
	
	public static final String Check_Correction_Approvdetail_count =" select count(*) from correction_advise_detail where approved_by is null and fc_Advise_no = ?";

	public static final String getCorrectionADviceReportDetails ="SELECT fc_advise_no as correctionId, loading_id as loadingId, vessel, voyage,port_sequence ||'-'|| pol as pol, pod_seq ||'-'||pod as pod,  TO_CHAR( sailing_dt,'DD/MM/YYYY') as sailingDate , " 
			+" created_by as createdBy, TO_CHAR( created_dt,'DD/MM/YYYY')  as createdDate ,advice_remarks as adviceRemarks, "
			+" case when cost is null then 0 else cost end as  correctionCost, cost_type as costType, get_company(mlo) as mlo,  "
			+" fpod, m20, m40, m45, d20, d40, d45,  "
			+" r20, r40, oog20 as OOG20, oog40 as OOG40, ri20 as rI20, ri40 as rI40, mh40 as mH40, dh40 as DH40, rh40 as rH40, "
			+" di20 as dI20, di40 as dI40,di45 as dI45,mi20 as mI20 , mi40 as mI40,odo20,odo40,oogi20,oogi40,flexi_20 as flexi20, flexi_40 as flexi40, "
			+" imco_20 as im20, imco_40 as im40, total_weight as weight,oog_slot_loss as oogslotLoss, no_of_teus as totalTeus, "
			+" ref_loading_id as refLoadingId,get_company(slot) as slotName,get_company(subslot) as subSlot,special,shipment,stack,wono as woNumber,reason  as correctionReason,billingterms as billingTerms"
			+" FROM correction_advise_detail  where fc_advise_no = ? order by created_dt desc " ;
	
	public static final String getCorrectionApproveDetails="select * from (SELECT cad.fc_advise_no as correctionId, loading_id as loadingId, cad.vessel, cad.voyage,cad.port_sequence ||'-'|| cad.pol as pol, cad.pod_seq ||'-'||cad.pod as pod,  TO_CHAR( cad.sailing_dt,'DD/MM/YYYY') as sailingDate , "  
			+" invoice_no,status,cad.created_by ||'-'|| get_empname(cad.created_by) as createdBy, TO_CHAR( cad.created_dt,'DD/MM/YYYY')  as created_dt ,cad.advice_remarks as adviceRemarks,  "
			+" case when cad.cost is null then 0 else cad.cost end as  correctionCost, cad.cost_type as costType, get_company(cad.mlo) as mlo, "  
			+" cad.fpod, cad.m20, cad.m40, cad.m45, cad.d20, cad.d40, cad.d45,  "
			+" cad.r20, cad.r40, cad.oog20 as OOG20, cad.oog40 as OOG40, cad.ri20 as rI20, cad.ri40 as rI40, cad.mh40 as mH40,cad.dh40 as DH40, cad.rh40 as rH40,  "
			+" cad.di20 as dI20, cad.di40 as dI40,cad.di45 as dI45,cad.mi20 as mI20 , cad.mi40 as mI40,cad.odo20,cad.odo40,cad.oogi20,cad.oogi40,cad.flexi_20 as flexi20, cad.flexi_40 as flexi40, "  
			+"  cad.imco_20 as im20, cad.imco_40 as im40, cad.total_weight as weight,cad.oog_slot_loss as oogslotLoss, cad.no_of_teus as totalTeus,  "
			+" ref_loading_id as refLoadingId,get_company(cad.slot) as slotName,get_company(cad.subslot) as subSlot,cad.special,cad.shipment,cad.stack,cad.wono as woNumber,cad.reason  as correctionReason,cad.approved_by ||'-'|| get_empname(cad.approved_by) as approvedBy, TO_CHAR (cad.approved_date,'DD/MM/YYYY hh24:mi') as approvedDt,cad.rejected_by ||'-'|| get_empname(cad.rejected_by) as rejectedBy, TO_CHAR (cad.rejected_date,'DD/MM/YYYY hh24:mi') as rejectedDt,reason,ca.department "
			+" FROM correction_advise_detail cad inner join correction_advise ca on ca.fc_advise_no=cad.fc_advise_no ) temp  where correctionId is not null " ;
	
	public final static String CHECK_CCG_SERVCIE="SELECT count(*)  from voyage where voyage_id = ?  and sector_id ='CCG SERVICE'";
	
	public final static String CHECK_VOYAGE_OPERATION ="select vsl_operation_flag from voyage where voyage_id= ?";
	
	public final static String GET_MLO_PAYER ="select DISTINCT payer_id as ID, payer_short_name as text from MLO_MASTER_DTL ml INNER JOIN payer_master pm on ml.payer_id=pm.payer_Code where  pm.payer_Active='Y' and  mlo_code= ?  and get_port_iso(port_code)=get_port_iso(?) and get_port_iso(pod)=get_port_iso(?) union select DISTINCT invoice_to as ID, payer_short_name as text from loading_summary lo INNER JOIN payer_master pm on lo.invoice_to=pm.payer_Code where null_or_empty(invoice_to)=false and loading_id=? ";
	
	public final static String SUPDATE_CORRECTION_ADVICE_detial ="UPDATE correction_advise_detail   SET  mlo=?, pol=?, pod=?, port_sequence=?, pod_seq=?,fpod=?, slot=?, subslot=?, stack=?, m20=?, m40=?, m45=?, d20=?,d40=?, d45=?, r20=?, r40=?, oog20=?, oog40=?, ri20=?, ri40=?, flexi_20=?, flexi_40=?, imco_20=?, imco_40=?, oog_slot_loss=?, total_weight=?, no_of_teus=?, mh40=?, dh40=?, rh40=?, di20=?,di40=?,di45=?,  mi20=?, mi40=?, odo20=?, odo40=?, oogi20=?, oogi40=?, wono=?,  shipment=?, billingterms=?, advice_remarks=?,reason=?, cost=?, cost_type=?,  invoice_to=?,modified_by = ?,modified_date =now(),special=?  WHERE fc_advise_no_dtl= ? ";

	/**
	 * Partial-approve header update. Sets STATUS='PA', stamps L1 approver,
	 * and routes the record to the L2 department picked by the L1 approver
	 * during partial-approve. (Replaces the legacy hard-coded department='DP002'
	 * route-to-Operations rule.)
	 * Params: 1=department (L2), 2=pa_approved_by (userId), 3=fc_advise_no.
	 */
	public final static String UPDATE_CORRECTION_ADVICE_PARTIAL_HDR ="UPDATE correction_advise SET STATUS='PA', department=?, pa_approved_by=?, pa_approved_date=NOW() WHERE fc_advise_no=?";

	/**
	 * Look up the active department codes a user is registered as an approver
	 * for in the correction_advise_approver mapping. Used by the new approval
	 * gating, in union with employee_master.dept, to decide which CA rows the
	 * user can see/act on.
	 * Param: 1=emp_id.
	 */
	public final static String GET_USER_APPROVER_DEPTS ="SELECT department FROM correction_advise_approver WHERE emp_id = ? AND is_active = 'Y' AND status = 'Y'";
	
	public final static String sInsertCA_header = " INSERT INTO correction_advise( fc_advise_no, loading_no, vessel, voyage, pol, pod, sailing_dt," 
			+" status, mlo, port_sequence, pod_seq, fpod, m20, m40, m45, d20, d40, d45,  "
			+" r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40,  "
			+" mi20, mi40, flexi_20, flexi_40, imco_20, imco_40, total_weight, "
			+" oog_slot_loss, no_of_teus, di45, odo20, odo40, oogi20, oogi40, "
			+" slot, subslot, stack, wono, "
			+" special, shipment, billingterms,created_by,remarks, created_dt,invoice_to,invoice_no,department,requested_department) "
			+" SELECT   ?,loading_id,?, voyage_id, pol, pod, sailing_dt, "
			+" 'W', mlo ,port_sequence ,pod_seq,fpod,m20, m40, m45, d20, d40,d45, "
			+" r20, r40, oog20, oog40, ri20, ri40, mh40,dh40, rh40, di20, di40 , "
			+" mi20, mi40, flexi_20, flexi_40, imco_20, imco_40,total_weight, "
			+" oog_slot_loss,no_of_teus ,di45, odo20, odo40, oogi20, oogi40,slot_code,subslot,stack_type, "
			+" wo_no,special,shipment,billing_terms,?,remarks, now(),invoice_to,?,?,? "
			+" FROM loading_summary where loading_id=?";
	
	public final static String getAllPolList = "select distinct from_port_id  as id,from_port_id as text from voyage_port,port_master,voyage vo where from_port_id = port_code and vo.voyage_id = voyage_port.voyage_id and voyage_port.voyage_id in (select distinct v.voyage_id from "
			+ " voyage v, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where v.sector_id = sm.sector_code and sm.sec_company_code = ur.company_code and "
			+ " ur.form_code = ? and ur.user_id = ?) order by id";
	
	public final static String getVoyage = "select voyage_id  as id,voyage_id as text from voyage where vessel_id = ? and voyage_id in (select distinct v.voyage_id from "
			+ " voyage v, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where v.sector_id = sm.sector_code and sm.sec_company_code = ur.company_code and "
			+ " ur.form_code = ? and ur.user_id = ?) order by voyage_id";
	
	public final static String CHECK_SHIFT_BOOKING_DONE ="with correctiondtls as ("
			+ " select loading_no  from correction_advise  where  voyage =? "
			+ "),a1 as ( "
			+ " select *  from voyage_port  where voyage_id =?"
			+ "),a3 as ("
			+ " select a1.from_port_id as pol,a1.port_sequence polseq,a2.from_port_id toport,a2.port_sequence podseq from a1 cross join a1 a2 where a1.port_sequence<a2.port_sequence"
			+ "),loaddtls as ("
			+ " select distinct pol as port,port_sequence::int,pod,pod_seq::int   From loading_summary"
			+ " where voyage_id =? and loading_id not in(select loading_no  from correctiondtls )"
			+ "),bookdtlsnotappr as ("
			+ " select distinct brd.pol as port,brd.polseq port_sequence,brd.pod,brd.podseq pod_seq  From booking_request_detail  brd join booking_request_header brh using(book_req_id)"
			+ " where null_or_empty(brd.approved_by) and brh.voyage_no=? "
			+ "),bookdtlsappr as ( "
			+ "select distinct brd.pol as port,brd.polseq port_sequence,brd.pod,brd.podseq pod_seq  From booking_request_detail  brd join booking_request_header brh using(book_req_id) join loading_summary ls on ls.book_dtl_id =brd.book_dtl_id "
			+ "where null_or_empty(brd.approved_by)=false and brh.voyage_no=? and loading_id not in(select loading_no  from correctiondtls) "
			+ "),t1 as ( "
			+ "select * from loaddtls union select * from bookdtlsnotappr union select * from bookdtlsappr "
			+ "),t2 as ( "
			+ "select * from t1 where (port,port_sequence::int,pod,pod_seq) not in (select pol, polseq, toport, podseq from a3) "
			+ ")select case when count(*)>0 then false else true end from t2";
	
	public final static String GET_CA_BL_LIST = "select unnest(string_to_array((select concat(bl_no,',',other_bl) from singleinvoice_bl_dtl  where null_or_empty(other_bl)=false and  invoice_no= ? ), ','))";
	
	public final static String UPDATE_REVENUE_FOR_CA = "update revenue_completion_close set revenve_close = concat(?,revenve_close) where bl_no=? ";
	
	public static final String UPDATE_TRANSHIPMENT_REQUEST_DTL = "UPDATE TRANSHIPMENT_REQUEST_DETAIL set MLO=?,POL=?,POLSEQ=?,POT1_SEQ=?,POT1=?,POT2='',POT3='',POT4='',SLOT=?, FPOD = ? ,M20 =?,M40=?,M45=?, D20=?,D40=?, D45=?,R20=?,R40=?,OOG20 =?,OOG40=?,RI20=?,RI40=?,MH40=?,DH40=?,RH40 = ?,DI20=?, DI40=?, DI45=?, MI20=?,MI40=?, ODO20=?,ODO40=?, OOGI20=?,OOGI40=?, FLEXI_20 = ? ,FLEXI_40 =?,TOTAL_TUES = ? ,WEIGHT = ?,OOG_SLOT_LOSS=?,REMARKS = ?,WO_NO=?,IM51_20=?,IM51_40=?,STACK = ?,IMCHARGE=?,INVOICE_TO =?,SHIPMENT=?,SHIPPER=?,SPECIAL=?,BILLING_TERMS = ? ,TRANSHIPMENTSELECT=?,sub_slot=?,FLAG12=? where BOOKING_REQ_DTL_ID =?";

	public static final String GET_TS_FLAG = "select case when flag::integer >0 then true else false end from loading_summary where loading_id= ? ";
	
	public static final String CHECK_Voyage_Start_Before_May = "select case when sch_start_date::date<to_date('01/05/2018','dd/mm/yyyy') then true else false end as voyageAlert from voyage where voyage_id = ? ";
	
	public static final String getBlNo = "select bl_no as billNo from singleinvoice_bl_dtl where invoice_no =?";
	
	public static final String getLoadingNo = "select loading_no as loadingNo from bill_of_lading_hdr where bl_no =?";

	public static final String getPolSeq = "select port_sequence as polSeq from loading_summary where loading_id   =?";

	public static final String getPodSeq = "select pod_seq as podSeq from loading_summary where loading_id   =?";

	public static final String CA_ALLOW = "select * from check_before_ca(?,?) ";
	
	public static final String CHK_FRST_LEG_APPR = "with tld as ( "
			+ " select loading_id,is_frst_tdr_apprvd(loading_id) as isfrstapprvdflg from loading_summary where flag  ::numeric >1 and loading_id   in(select unnest(string_to_array(?, ','))) "
			+ " ) "
			+ " select case when count(*)>0 then false else true end from tld where isfrstapprvdflg=false";
	
	public static final String GET_FRST_LEG_NON_APPR = "with tld as (  "
			+ " select loading_id,is_frst_tdr_apprvd(loading_id) as isfrstapprvdflg from loading_summary where flag  ::numeric >1 and loading_id   in(select unnest(string_to_array(?, ',')))  "
			+ " )  select string_agg(distinct loading_id,',') from tld where isfrstapprvdflg=false";
	
	public static final String UPDATE_OF_INV_BL_DTL_R = "update singleinvoice_bl_dtl set bl_no=bl_no||'R' where invoice_no = ? and bl_no!=get_blno( ? ) ";
	
	public static final String Ctrl_dtl_insert = "INSERT INTO ctr_dtl( "
			+ "  msg_id, vessel_id, voyage_id, mlo, slot_ac, etd, pol_code, pod_code, " 
			+ "  pot_code, fpod_code, pol_seq, pod_seq, container_no, stowage,  "
			+ " ctr_size, weight, capacity_type, class, set_temp, slot_loss,  "
			+ " remarks_tdr, remarks_slot, rf_flag, oog_flag, local_ts_ind, thru_bl_flag, " 
			+ " df_flag, highcube_flag, ft_ctr_size, ft_ctr_type, dg_flag, ft_mlo,  "
			+ " ft_slot_ac, bundle_flag, orig_rem_slot, iso_size_type, created_date,  "
			+ " sub_slot, pod_sequence, special, special_type, specialtype, multi_agent, " 
			+ " do_fee, payment, remarks_tdr_outbound, bl, id, invoiced, vgm,  "
			+ " unique_cargo_reference_number, dg2_flag, unberthing_time, dfee_amnt, " 
			+ " payer_name, do_flag) "
			+ " (select msg_id, vessel_id, voyage_id, mlo, slot_ac, etd, pol_code, pod_code, " 
			+ " pot_code, fpod_code, pol_seq, pod_seq, container_no, stowage,  "
            + " ctr_size, weight, capacity_type, class, set_temp, slot_loss,  "
            + " remarks_tdr, remarks_slot, rf_flag, oog_flag, local_ts_ind, thru_bl_flag, " 
            + " df_flag, highcube_flag, ft_ctr_size, ft_ctr_type, dg_flag, ft_mlo,  "
            + " ft_slot_ac, bundle_flag, orig_rem_slot, iso_size_type, created_date,  "
            + " sub_slot, pod_sequence, special, special_type, specialtype, multi_agent, " 
            + " do_fee, payment, remarks_tdr_outbound, bl, id, invoiced, vgm,  "
            + " unique_cargo_reference_number, dg2_flag, unberthing_time, dfee_amnt, " 
            + " payer_name, do_flag from ctr_dtl_ca "
            + " where null_or_empty(fc_adviseno) =true and null_or_empty(ca_status)=true and voyage_id  =? and ft_mlo  =simcompanyname(?) and pol_code=? and pol_seq  =? and pod_code=? )";
	
	public static final String OUTBOUND_TANS_DTL_INSERT= "INSERT INTO outbound_tans_local_dtl( " 
			+ " msg_id, vessel_id, voyage_no, ft_mlo, ft_slot_ac, remarks_tdr,  " 
			+ " do_fee, payment, sub_slot, pol_code, pod_code, pot_code, fpod_code,  " 
			+ " pol_seq, pod_sequence, teu, weight, m20, m40, m45, d20, d40,  " 
			+ " d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20,  " 
			+ " di40, slot_loss, local_ts_ind, special, shipment, created_date,  " 
			+ " created_by, remarks_tdr_outbound, bl, invoiced, phc_invoice_no,  " 
			+ " dfee_amnt, imco_20, imco_40, mi20, mi40, payer_name, do20, do40,  " 
			+ " manualinvoice) " 
			+ " (select msg_id, ? as  vessel_id,? as voyage_no, simcompanycode(ft_mlo) as ft_mlo, simcompanycode(ft_slot_ac) as ft_slot_ac, remarks_tdr,  " 
			+ " case when do_fee ='false' then 'N' else 'Y' end as do_fee, case when payment ='false' then 'N' else 'Y' end as  payment, simcompanycode(sub_slot) as sub_slot, pol_code, pod_code, pot_code, fpod_code,  " 
            + " pol_seq, pod_sequence, teu, weight, m20, m40, m45, d20, d40,  " 
            + " d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, "  
            + " di40, slot_loss, local_ts_ind, null as special,null as shipment, now() as created_date, " 
            + " ? as created_by,remarks_tdr_outbound, bl,0 as invoiced, null as phc_invoice_no,  " 
            + " dfee_amnt, imco_20, imco_40, mi20, mi40, payer_code, do20, do40,  " 
            + " case when manualinvoice ='false' then 'N' else 'Y' end as  manualinvoice from vw_outbound_local_trans_dtl_ca(?,?,?) ) ";
	
	public static final String Ctrl_dtl_CA_UPDATE = "update ctr_dtl_ca set fc_adviseno =?, ca_status ='A' where voyage_id  =? and ft_mlo  =simcompanyname(?) and pol_code=? and pol_seq  =? and pod_code=? ";
	
	public static final String CHECK__CA_STATUS = "select case when ((select no_of_teus from loading_summary  where loading_id =loading_no )=0 and (select count(*) from correction_advise cas where cas.loading_no=ca.loading_no and cas.status='A')=1) then true when null_or_empty(rejected_by)=false then true when  null_or_empty(approved_by)=false then true  else false end from correction_advise ca where  fc_advise_no =? ";
	
	public static final String CHECK_DISPUTE_STATUS_FOR_LD = " select count(*) from dispute_correction where transaction_no=? and status='P' ";

	public static final String GET_DISPUTE_LD_DTL = " select dispute_id as disputeId,department  as departmentId,remarks,status,bc_amount  as bcAmount,to_char(transaction_date,'dd/mm/yyyy')  as transactionDate, transaction_no as transactionNo from dispute_correction where  dispute_id  =? and status='P' ";

	public final static String GET_MAIL_SENT_INVOICE_SEQ = " select nextVal('loading_correction_mail_sent_seq') as SEQ_NO";

	public final static String INSERT_MAIL_SENT_INVOICE = "insert into loading_mail_sent_correction (loading_correction_mail_sent_id,INVOICE_NO,SEND_DT,SEND_BY,FROM_EMAIL_ID,TO_EMAIL_ID,ATTACHED_TYPE ) "
			+ " values (?,?,now(),?,?,?,?)";

	public final static String UPDATE_MAIL_SENT_INVOICE = "update loading_mail_sent_correction set SENT_DT = now(),error_log='SENT SUCCESS' where loading_correction_mail_sent_id = ?";
	
	public final static String UPDATE_MAIL_ERROR_INVOICE = "update loading_mail_sent_correction set error_log = ? where loading_correction_mail_sent_id = ?";

	public static final String GET_VOYAGE_EXISTS_IN_SYNC = "select count(*) from coastal_sync_voyage where voyage_id = ?";

	public static final String GET_LOADING_APPROVED_COUNT = "select count(*) from loading_summary where voyage_id = ? and pol = ? and port_sequence = ? and null_or_empty(approved_by) = false and null_or_empty(approved_dt::text) = false and flag in ('0','1') ";

	public final static String GET_VOYAGE_THIRD_PARTY_TYPE ="select third_party from voyage where voyage_id= ?";
	
	public static final String getCADetailsforMailManual = " select fc_advise_no as correctionId, vessel, voyage, concat(port_sequence, '-',pol) pol, concat(pod, '-',pod_seq) pod, mlo, get_company(mlo) as mloName, slot as slotId, get_company(slot) as slotName, coalesce(cost,0) as correctionCost,null_or_empty(cost_type,'-') as costType, concat(correction_advise.created_by, '-',emp.emp_name) as correctionReqId, correction_advise.created_by as createdBy, emp.email_id as createdByMail, correction_advise.approved_by as approvedBy,empAppr.emp_name as approvedByName, empAppr.email_id as approvedByMail from correction_advise left join employee_master emp on emp.emp_id=correction_advise.created_by left join employee_master empAppr on empAppr.emp_id=correction_advise.approved_by    where  fc_advise_no=? and loading_no is not null ";

	public static final String INSERT_FILES = "insert into correction_req_files values (?,?,?);";

	public static final String getcorrectionId = "select fc_advise_no from correction_advise where loading_no = ?";
	
	public static final String getLoadingWisTsTHCAvailability = "select * from get_loading_ts_thc_availability(?)";
	
	public static final String ADD_TDR_DELAYED_APPROVAL = "insert into tdr_delayed_approval (user_id, approved_date, reason, loadings) VALUES (?, now(), ?, ?)";
	
	public static final String GET_VOYAGE_COMPANY = " select trim(company_wise) as company from voyage where voyage_id in (select distinct voyage_id from loading_summary where loading_id = ?) ";

	public static final String UPDATE_BOOKING_REQUEST_DETAIL_ID = "update loading_summary set BOOK_DTL_ID = ? where loading_id = ?";
	
    public static final String GET_VOYAGE_COMPANY_COUNT = " select count(*) from voyage where voyage_id in (select distinct voyage_id from loading_summary where loading_id = ?) ";
	
	public static final String GET_VOYAGE_COMPANY_FROM_BK = " select trim(company_wise) as company from voyage where voyage_id in (select distinct voyage_id from bk.loading_summary where loading_id = ?) ";

	public static final String getNILCount = "select count(*) from loading_summary where mlo = 'C02622' and voyage_id = ? and pol = ? and port_sequence = ? and pod = ? and pod_seq = ? and fpod = ?";

	public static final String last_port_check = "select case when max(port_sequence) = ?::int then 1 else 2 end from voyage_port where voyage_id = ?"; //and is_next_voyage = 'N'

	public static final String getOffHireCount = " select count(*) from off_hire oh where voyage_id = ? and port_id = ? and port_seq = ?::int ";

	public static final String sailing_date_check = "select case when (select * from get_sailing_date(?,?,?))::date = to_date(?,'dd/mm/yyyy hh24:mi') then 0 else 1 end as check";

	public static final String getLoadCount = "select count(*) from loading_summary where voyage_id = ? and pol = ? and port_sequence = ? ";

	public static final String getNILCount_beforeLoading = "select count(*) from loading_summary where voyage_id = ? and port_sequence||'-'||pol = ? and mlo = 'C02622' ";

	public static final String GET_PRIORLOADING_ALLOCATE_CHECK = "select * from is_proforma_receipt_allocated(?)";
}