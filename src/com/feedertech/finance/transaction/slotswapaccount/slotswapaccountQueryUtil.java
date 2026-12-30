package com.feedertech.finance.transaction.slotswapaccount;

public class slotswapaccountQueryUtil {
	
	public static final String count = "SELECT CASE WHEN MAX(slot_swap_accounting_code) IS NULL  THEN 'SWJV1800001' ELSE rpad(MAX(slot_swap_accounting_code),4,'SWJV') || lpad(cast(cast((SUBSTRING(MAX(slot_swap_accounting_code),5,11)) as int)+1  as text),7,'0') END FROM slot_swap_accounting";

	public static String sector = "select sector_code as id,sector_code as text from sector_master where sector_active='Y' and sec_company_code='C0003' order by sector_code asc";
	
	public static String Operator = "select distinct vessel_optr as text,vessel_optr as id  from voyage where sector_id =?  and vessel_optr is not null and vessel_optr<>'' order by vessel_optr asc  ";

	
	public static String voyageList = "select voyage_id as id,voyage_id as text,vessel_optr as vesseloptr from voyage where sector_id = UPPER(?) order by voyage_id asc";
	
	public static String Vessel = "select vm.vessel_code as id,vm.vessel_code as text from voyage v inner join vessel_master vm on vm.vessel_code = v.vessel_id where UPPER(voyage_id) = UPPER(?) order by vessel_code asc";
	
	/*public static String save = "insert into slot_swap_accounting(slot_swap_accounting_code,mainservice_name,mainvoyage_pairing,swapservice_name,swapvoyage_name,swap_amount,status_name,created_by,created_date,transaction_date)values(?,?,?,?,?,?,?,?,now(),to_date(?,'dd/mm/yyyy'))";*/
	
	public static String List = "select slot_swap_service_id as rowId,swap_a_sevice as swapaName,status_name as statusName,swap_a_operator as swapaoperatorName,swap_b_sevice as swapbName,swap_b_operator as swapboperatorName from slot_swap_service order by slot_swap_service_id desc";
	
	public static String delete = "delete from slot_swap_accounting where slot_swap_accounting_id = ?";
	
	public static String edit = "select slot_swap_accounting_id as rowId,slot_swap_accounting_code as slotswapaccountNo,mainservice_name as mainserviceName,mainvoyage_pairing as mainvoyagePairing,swapservice_name as swapServiceName,swapvoyage_name as swapVoyageName,swap_amount as swapAmount,to_char(transaction_date,'dd/mm/yyyy') as dateTranscation,status_name as statusName from slot_swap_accounting where slot_swap_accounting_id=?";

	public static String update = "update slot_swap_accounting set slot_swap_accounting_code=?,mainservice_name=?,mainvoyage_pairing=?,swapservice_name=?,swapvoyage_name=?,swap_amount=?,status_name=?,modified_by=?,modified_date=now(),transaction_date=to_date(?,'dd/mm/yyyy') where slot_swap_accounting_id=?";
	
	public static String getVessel = "select vm.vessel_code as vesselName from voyage v inner join vessel_master vm on vm.vessel_code = v.vessel_id where UPPER(sector_id) = UPPER(?)  and  UPPER(voyage_id) = UPPER(?)";

	public static String save1 = "insert into slot_swap_service(swap_a_sevice,swap_a_operator,swap_b_sevice,swap_b_operator,created_by,created_date,status_name)values(?,?,?,?,?,now(),?) returning slot_swap_service_id";
	
	public static String save2 = "insert into slot_A_service(sevice_a_vessel,sevice_a_voyage,sevice_a_wore,sevice_a_reus,sevice_a_nationapp,week_selection,remarks,slot_swap_service_id)values(?,?,?,?,?,?,?,?) returning slot_A_service_id";
	
	public static String save3 = "insert into slot_B_service(sevice_b_vessel,sevice_b_voyage,sevice_b_wore,sevice_b_reus,sevice_b_nationapp,remarks,slot_A_service_id)values(?,?,?,?,?,?,?)";
	
	public static String edit1 = "select slot_swap_service_id as rowId,status_name as statusName,swap_a_sevice as swapaName,swap_a_operator as swapaoperatorName,swap_b_sevice as swapbName,swap_b_operator as swapboperatorName from slot_swap_service where slot_swap_service_id =?";
	
	public static String edit2 = "select slot_A_service_id as inid,week_selection as weekselect,sevice_a_vessel avessel,sevice_a_voyage avoyage,sevice_a_wore aswapwe,sevice_a_reus astexus,sevice_a_nationapp anationalapp,remarks as remarks from slot_A_service where slot_swap_service_id =?";
	
	public static String edit3 = "select slot_A_service_id as inid, sevice_b_vessel inbvessel,sevice_b_voyage inbvoyage,sevice_b_wore inbswapwe,sevice_b_reus inbstexus,sevice_b_nationapp inbnationalapp,remarks as remarks from slot_B_service where slot_A_service_id =?";

	public static String update1 = "update slot_swap_service set swap_a_sevice=?,swap_a_operator=?,swap_b_sevice=?,swap_b_operator=?,modified_by=?,modified_date=now(),status_name=? where slot_swap_service_id=?";
	
	public static String update2 = "update slot_A_service set sevice_a_vessel=?,sevice_a_voyage=?,sevice_a_wore=?,sevice_a_reus=?,sevice_a_nationapp=? where slot_swap_service_id=?";
	
	public static String update3 = "update slot_B_service set sevice_b_vessel=?,sevice_b_voyage=?,sevice_b_wore=?,sevice_b_reus=?,sevice_b_nationapp=? where slot_A_service_id=?";
	
	public static String update4 = "update slot_swap_service set slot_swap_service_id=(?)-1 where slot_swap_service_id=?";
	
	public static String update5 = "update slot_A_service set slot_swap_service_id=(?)-1 where slot_swap_service_id=?";
	
	public static String select1 = "select slot_A_service_id as inid from slot_A_service where sevice_a_vessel=? and sevice_a_voyage=? and sevice_a_wore=? and sevice_a_reus=? and sevice_a_nationapp=? and slot_swap_service_id =? limit 1";
	
	public static String delete1 = "delete from slot_swap_service where slot_swap_service_id=?";
	
	public static String delete2 = "delete from slot_A_service where slot_swap_service_id=?";
	
	public static String select4 = "select count(*) from slot_A_service where slot_swap_service_id =?";
	
	public static String delete3 = "delete from slot_B_service where slot_A_service_id=?";
	
	public static String select2 = "select count(*) from slot_A_service where slot_swap_service_id =?";
	
	public static String select3 = "select slot_A_service_id as inid from slot_A_service where slot_swap_service_id =?";
	
	public static String SERVICE_COMPANY="select sec_company_code from sector_master where   sector_code =?";
	
	public static String UPDATE_JV="update  slot_swap_service set jv_number =? where slot_swap_service_id=?";  
			
	}
