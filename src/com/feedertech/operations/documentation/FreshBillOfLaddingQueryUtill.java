package com.feedertech.operations.documentation;

public class FreshBillOfLaddingQueryUtill {
	public static String sGetbillofladdinglistValues = " select * from (SELECT pbd.BL_NO as billNo,to_char( pbd.BL_DATE,'dd/mm/yyyy') as billDate,mlo.mlo_name as mloName, "
			                                           +" pbd.VOYAGE as voyage from BILL_OF_LADING_HDR pbd, mlo_master mlo where pbd.MLO = mlo.mlo_code and (loading_no is   null or loading_no='') order by pbd.BL_DATE desc) as aa ";

	public static String sDeletefreshDetail = "delete from bill_of_lading_hdr where BL_NO = ?";

	public static String smloDropDown = "select mlo_code as mloName, mlo_code as id, mlo_name as text from MLO_MASTER";
	public static String spayerDropDown = "select payer_name as shipperName,payer_code as id,payer_short_name||'-'||payer_name as text from payer_master ";

	public static String svesselDropDown = "select VESSEL_CODE vesselId ,VESSEL_NAME vesselName  from VESSEL_MASTER order by VESSEL_NAME ASC";

	public static String spolDropDown = "select port_code as pol ,port_code as id, port_name as text from PORT_MASTER";

	public static String spodDropDown = "select port_code as pod, port_code as id, port_name as text from PORT_MASTER";

	public static String svoyageDropDown = "select voyage_id as id from VOYAGE";

	public static String sserviceDropDown = "select sector_code as id,SECTOR_NAME as text from sector_master";

	// public static String getBillIdAutoIncrement =
	// "SELECT CASE WHEN MAX(BL_NO) IS NULL THEN 'BL0000001' ELSE rpad(to_char(rpad('BL',2)),2)||lpad(to_char(MAX(TO_NUMBER(SUBSTR(BL_NO,6))+1)),7,0) END from BILL_OF_LADING_HDR";

	public static String getBillIdAutoIncrement = "SELECT CASE WHEN MAX(bl_no) IS NULL  THEN 'BL0000001' ELSE 'BL'|| lpad(cast(max(cast(SUBSTRING(bl_no,3,10) as int)+1) as text),7,'0') END from bill_of_lading_hdr where bl_no like 'BL%' ";

	public static String sAddBill = "insert into bill_of_lading_hdr (bl_no,mlo, consignee,voyage,pol,pod, notify_party,agent_name_refer,marks,no_of_pkgs,"
			+ " description_of_goods,gross_weight,measurement,freight_and_charges,place_of_delivery,ex_vessel, "
			+ " bl_date,bl_type ,TRANSHIPMENT_FLAG,created_by,created_dt,shipper,shipper_refer,shipper_address) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),?,?,?,now(),?,?,?)";
	public final static String GET_SERVICE = "select sector_id as sectorId,sector_name as id,sector_name as text from sector_master,voyage "
			+ "where voyage_id=?" + " and sector_id=sector_code order by sector_name";
	
	
	public final static String INSERT_CONT="insert into fresh_bl_container (bl_no,container_no,cont_type,cont_size) values(?,?,?,?)";
	public final static String DELETE_CONT="delete from fresh_bl_container where bl_no =?";

	public static String sUpdateBill = "update bill_of_lading_hdr set  mlo=?, consignee=?,voyage=?,pol=?,pod=?, notify_party=?,agent_name_refer=?,marks=?,no_of_pkgs=?,"
			+ " description_of_goods=?,gross_weight=?,measurement=?,freight_and_charges=?,place_of_delivery=?,ex_vessel=?, "
			+ " bl_type=?,TRANSHIPMENT_FLAG=?,modified_by=?,modified_dt=now(),shipper=?,shipper_refer=?,shipper_address=? where bl_no=?";
	
	public static String EDIT_BILL="select bl_no,mlo, consignee,voyage,pol,pod, notify_party,agent_name_refer,marks,no_of_pkgs,"
			+ " description_of_goods,gross_weight,measurement,freight_and_charges,place_of_delivery,ex_vessel, "
			+ " bl_date,bl_type ,TRANSHIPMENT_FLAG,created_by,created_dt,shipper,shipper_refer,shipper_address from bill_of_lading_hdr where bl_no=?";
	
	
	public static String EDIT_BILL_CONT=" select bl_no,container_no,cont_type,cont_size from fresh_bl_container where bl_no=?";
	public static String  sGetbillofladdinglistValuesOnEDit =   
		     "  select BILL_OF_LADING_HDR.BL_NO as billNo,to_char(l.SAILING_DT,'dd/mm/yyyy')  as sailDate,mlo.mlo_name as mlo,   "                     
		      +"  to_char(BILL_OF_LADING_HDR.BL_DATE,'dd/mm/yyyy') as billDate,shippermlo.mlo_name as mloName,        "                
		               +" BILL_OF_LADING_HDR.LOADING_NO as loading,shippermlo.mlo_name as shipper,BILL_OF_LADING_HDR.shipper as shipperCode,  "                      
		              +"  BILL_OF_LADING_HDR.CONSIGNEE as consignee,BILL_OF_LADING_HDR.notify_party as notify,vom.sector_id as service,  "                      
		               +" v.vessel_name as vessel,BILL_OF_LADING_HDR.voyage,BILL_OF_LADING_HDR.pol as pol,BILL_OF_LADING_HDR.pod as pod,  "                      
		               +" BILL_OF_LADING_HDR.place_of_delivery as place,BILL_OF_LADING_HDR.No_OF_BL as nobillofladding,     "                    
		              +"  BILL_OF_LADING_HDR.marks as marksandnumbers, BILL_OF_LADING_HDR.NO_OF_PKGS as noofpackers,  "                       
		               +" BILL_OF_LADING_HDR.DESCRIPTION_OF_GOODS as descofgoods,BILL_OF_LADING_HDR.gross_weight as grossweight, "    
		              
		 +"   mlo.mlo_name as mloName , (case when (consignee_address is not null AND consignee_address <> '') then ( ' '||consignee_address) else '' end)||"   
		 +"  (case when consignee_tele_num is not null AND consignee_tele_num <> ''  then (' TEL: '||consignee_tele_num) else '' end)||"   
		                 +"   (case when consignee_area is not null  AND consignee_area  <> '' then (' AREA: '||  consignee_area) else '' end)"   
		                         +"   as consigneeAddr ,"   
		                          
		                      +"   shippermlo.MLO_NAME as mloName ,(case when (shippermlo.MLO_ADDRESS is not null and shippermlo.MLO_ADDRESS  <> '')  then (' '||shippermlo.MLO_ADDRESS) else '' end)||"   
		               +"  (case when shippermlo.MLO_OFF_TEL_NUM is not null AND  shippermlo.MLO_OFF_TEL_NUM <> '' then (' TEL: '||shippermlo.MLO_OFF_TEL_NUM ) else '' end)||"   
		                 +"   (case when shippermlo.MLO_FAX_NUM is not null AND shippermlo.MLO_FAX_NUM <> '' then (' FAX : '||  shippermlo.MLO_FAX_NUM ) else '' end)"   
		                        +"    as shipper1 ,"   
		                          
		                           +"      consigneemlo.MLO_NAME as mloName ,(case when (consigneemlo.MLO_ADDRESS is not null and consigneemlo.MLO_ADDRESS  <> '' ) then (' '||consigneemlo.MLO_ADDRESS) else '' end)|| "
		                   +"  (case when consigneemlo.MLO_OFF_TEL_NUM is not null AND consigneemlo.MLO_OFF_TEL_NUM  <> ''  then (' TEL: '|| consigneemlo.MLO_OFF_TEL_NUM) else '' end)||"
		                  +"  (case when consigneemlo.MLO_FAX_NUM  is not null AND consigneemlo.MLO_FAX_NUM <> '' then (' FAX : '||  shippermlo.MLO_FAX_NUM ) else '' end)"
		                       +"      as consigneeMloAddrDtl ,"
		                +"  BILL_OF_LADING_HDR.fpod fpod,    "                    
		               +" consignee_address,consignee_address1,consignee_country_id,consignee_area,consignee_tele_num,    "                    
		              +"  consigneemlo.MLO_ADDRESS,consigneemlo.MLO_ADDRESS1,consigneemlo.MLO_country_id,consigneemlo.mlo_area,"
		               +" consigneemlo.MLO_OFF_TEL_NUM ,      "           
		              +"l.shipment shipment,BILL_OF_LADING_HDR.shipper_address "
		               +" from   BILL_OF_LADING_HDR  "                      
		               + " left join mlo_master shippermlo on BILL_OF_LADING_HDR.shipper=shippermlo.mlo_code    "                     
		               + "  left join vessel_master v on BILL_OF_LADING_HDR.ex_vessel = v.vessel_code    "                     
		               +" left join voyage vom on vom.voyage_id = BILL_OF_LADING_HDR.voyage      "                  
		               +" left join LOADING_SUMMARY l on trim(l.LOADING_ID) = trim(BILL_OF_LADING_HDR.LOADING_NO)    "                    
		              +"  left join  mlo_master mlo  on  BILL_OF_LADING_HDR.MLO = mlo.mlo_code    "                     
		              +"  left join  mlo_master consigneemlo  on  consigneemlo.MLO_short_name = BILL_OF_LADING_HDR.consignee  "                      
		               +" where bl_no = ? ";
}
