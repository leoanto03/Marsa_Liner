package com.feedertech.operations.documentation;

public class BillOfLaddingQueryUtill {

	/*
	 * public static String sGetbillofladdinglistValues =
	 * "select * from (SELECT pbd.BL_NO as billNo, pbd.BL_DATE as sailDate,pbd.BL_DATE as billDate,mlo.mlo_name as mloName, pbd.LOADING_NO as loading, pbd.shipper as shipper,pbd.CONSIGNEE as consignee,pbd.notify_party as notify,pbd.ex_vessel as vessel,pbd.voyage as voyage,pbd.pol as pol,pbd.pod as pod,pbd.place_of_delivery as place,pbd.No_OF_BL as nobillofladding, pbd.marks as marksandnumbers, pbd.NO_OF_PKGS as noofpackers, pbd.DESCRIPTION_OF_GOODS as descofgoods,pbd.gross_weight as grossweight, mlo.MLO_NAME || mlo.MLO_ADDRESS || ' TEL: ' || mlo.MLO_OFF_TEL_NUM || ' FAX: ' || mlo.MLO_FAX_NUM as shipper1 from BILL_OF_LADING_HDR pbd, mlo_master mlo where pbd.MLO = mlo.mlo_code) where ROWNUM<100"
	 * ;
	 */
	public static String sGetbillofladdinglistValuess = "";
	
	public static String SELECT_SHIPPPER = "select mlo_code as id,mlo_name as text from mlo_master order by mlo_name";
	
	public static String sGetbillofladdinglistValues = "SELECT distinct pbd.BL_NO as billNo,to_char(l.SAILING_DT,'dd/mm/yyyy')"
		 +  " as sailDate,to_char(pbd.BL_DATE,'dd/mm/yyyy') as billDate,mlo.mlo_name as mloName,"
		  + " pbd.LOADING_NO as loading,mlo1.mlo_name as shipper,l.CONSIGNEE as consignee, mlo.MLO_ADDRESS || "
		  + " ' TEL: ' || mlo.MLO_OFF_TEL_NUM || ' FAX: ' || mlo.MLO_FAX_NUM consigneeMloAddrsDtl,l.notify_party "
		  + " as notify,pbd.service,pbd.vesselCode,pbd.vessel,pbd.voyage,pbd.pol as pol,pbd.pod as pod,pbd.place_of_delivery as "
		  + " place,pbd.No_OF_BL as nobillofladding, pbd.marks as marksandnumbers, pbd.NO_OF_PKGS as noofpackers, "
		  + " pbd.DESCRIPTION_OF_GOODS as descofgoods,pbd.gross_weight as grossweight, mlo.MLO_NAME as shipper1,pbd.fpod fpod,company,l.shipment "
		+  "from("
		+   "  select bl_no,bl_date,loading_no,voyage,bhdinner.pol,bhdinner.pod,bhdinner.place_of_delivery,"
		+   " bhdinner.no_of_bl,marks,bhdinner.no_of_pkgs,bhdinner.description_of_goods,bhdinner.gross_weight,bhdinner.fpod,"
		+" vom.sector_id as service,v.vessel_code vesselCode,v.vessel_name as vessel,mlo,sm.sec_company_code as company"
		+" from (select bl_no,bl_date,loading_no,consignee,notify_party,voyage,pol,pod,place_of_delivery,no_of_bl,marks,no_of_pkgs,"
		+" description_of_goods,gross_weight,fpod,ex_vessel,mlo from  BILL_OF_LADING_HDR order by bl_date desc) bhdinner inner join vessel_master v on "
		+" bhdinner.ex_vessel = v.vessel_code inner join "
		+" bl_voyage_pol_pod_seq vom on vom.voyage_id = bhdinner.voyage inner join sector_master sm on vom.sector_id = sm.sector_code) pbd inner join LOADING_SUMMARY l on trim(l.LOADING_ID) = trim(pbd.LOADING_NO)"
		+" inner join  mlo_master mlo  on  pbd.MLO = mlo.mlo_code inner join  mlo_master mlo1 on l.shipper_id = mlo1.mlo_code ";
	
	/*public static String sGetbillofladdinglistValuesOnEDit  = "SELECT distinct pbd.BL_NO as billNo,to_char(l.SAILING_DT,'dd/mm/yyyy')"
			+"as sailDate,to_char(pbd.BL_DATE,'dd/mm/yyyy') as billDate,pbd.mloName as mloName,"
			+"pbd.LOADING_NO as loading,mlo1.mlo_name as shipper,pbd.shipperCode as shipperCode,pbd.CONSIGNEE as consignee,"
			+"pbd.notify_party "
			+"as notify,pbd.service,pbd.vessel,pbd.voyage,pbd.pol as pol,pbd.pod as pod,pbd.place_of_delivery as "
			+"place,pbd.No_OF_BL as nobillofladding, pbd.marks as marksandnumbers, pbd.NO_OF_PKGS as noofpackers, "
			+"pbd.DESCRIPTION_OF_GOODS as descofgoods,pbd.gross_weight as grossweight, mlo.MLO_NAME || mlo.MLO_ADDRESS ||"
			  +" ' TEL: ' || mlo.MLO_OFF_TEL_NUM || ' FAX: ' || mlo.MLO_FAX_NUM as shipper1,pbd.fpod fpod "
			  +"from("
			 +"select mloName,shipperCode,bl_no,bl_date,loading_no,consignee,notify_party,voyage,bhdinner.pol,bhdinner.pod,bhdinner.place_of_delivery,"
			+"bhdinner.no_of_bl,marks,bhdinner.no_of_pkgs,bhdinner.description_of_goods,bhdinner.gross_weight,bhdinner.fpod,"
			 +"vom.sector_id as service,v.vessel_name as vessel,mlo"
			 +" from (select mlo.mlo_name mloName,BILL_OF_LADING_HDR.shipper shipperCode, bl_no,bl_date,loading_no,consignee,notify_party,voyage,pol,pod,place_of_delivery,no_of_bl,marks,no_of_pkgs,"
			 +"description_of_goods,gross_weight,fpod,ex_vessel,mlo from  BILL_OF_LADING_HDR inner join mlo_master mlo"
			+" on BILL_OF_LADING_HDR.shipper=mlo.mlo_code "
			 +" order by bl_date desc ) bhdinner "
			 +" inner join vessel_master v on "
			+" bhdinner.ex_vessel = v.vessel_code inner join "
			 +" bl_voyage_pol_pod_seq vom on vom.voyage_id = bhdinner.voyage) pbd inner join LOADING_SUMMARY l on trim(l.LOADING_ID) = trim(pbd.LOADING_NO)"
			 +" inner join  mlo_master mlo  on  pbd.MLO = mlo.mlo_code inner join  mlo_master mlo1 on l.shipper_id = mlo1.mlo_code  where bl_no =?";*/
	
	public static String  sGetbillofladdinglistValuesOnEDit =   
		     "  select BILL_OF_LADING_HDR.BL_NO as billNo,BILL_OF_LADING_HDR.mlo as customer_code,to_char(l.SAILING_DT,'dd/mm/yyyy')  as sailDate,mlo.mlo_name as mlo,   "                     
		      +"  to_char(BILL_OF_LADING_HDR.BL_DATE,'dd/mm/yyyy') as billDate,shippermlo.mlo_name as mloName,        "                
		               +" BILL_OF_LADING_HDR.LOADING_NO as loading,shippermlo.mlo_name as shipper,BILL_OF_LADING_HDR.shipper as shipperCode,  "                      
		              +"  BILL_OF_LADING_HDR.CONSIGNEE as consignee,BILL_OF_LADING_HDR.notify_party as notify,vom.sector_id as service,  "                      
		               +" v.vessel_name as vessel,BILL_OF_LADING_HDR.voyage,BILL_OF_LADING_HDR.pol as pol,BILL_OF_LADING_HDR.pod as pod,  "                      
		               +" BILL_OF_LADING_HDR.place_of_delivery as place,BILL_OF_LADING_HDR.No_OF_BL as nobillofladding,     "                    
		              +"  BILL_OF_LADING_HDR.marks as marksandnumbers, BILL_OF_LADING_HDR.NO_OF_PKGS as noofpackers,  "                       
		               +" BILL_OF_LADING_HDR.DESCRIPTION_OF_GOODS as descofgoods,round(BILL_OF_LADING_HDR.gross_weight::numeric,3) as grossweight, "    
		              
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
		              +"l.shipment shipment "
		               +" from   BILL_OF_LADING_HDR  "                      
		               + " inner join mlo_master shippermlo on BILL_OF_LADING_HDR.shipper=shippermlo.mlo_code    "                     
		               + "  inner join vessel_master v on BILL_OF_LADING_HDR.ex_vessel = v.vessel_code    "                     
		               +" inner join voyage vom on vom.voyage_id = BILL_OF_LADING_HDR.voyage      "                  
		               +" inner join LOADING_SUMMARY l on trim(l.LOADING_ID) = trim(BILL_OF_LADING_HDR.LOADING_NO)    "                    
		              +"  inner join  mlo_master mlo  on  BILL_OF_LADING_HDR.MLO = mlo.mlo_code    "                     
		              +"  inner join  mlo_master consigneemlo  on  consigneemlo.MLO_short_name = BILL_OF_LADING_HDR.consignee  "                      
		               +" where bl_no = ANY(select unnest(string_to_array(?,','))) ";


/*	public static String sGetbillofladdinglistValuesOnEDit = "select * from (SELECT distinct pbd.BL_NO as billNo ,  to_char(l.SAILING_DT,'dd/mm/yyyy') sailDate ,"
			+ " to_char(pbd.BL_DATE,'dd/mm/yyyy') as billDate,"
			+ " mlo.mlo_name as mlo, pbd.LOADING_NO as loading, vom.sector_id as service , pbd.AGENT_NAME_REFER agent , VALUE_OF_RECIEPT as valueReceipt , l.pre_carraige_by carriage ,"
			+ " pbd.shipper as shipperCode,mlo.mlo_name as shipper ,mlo.mlo_code as shipperCode,  pbd.CONSIGNEE as consignee,pbd.notify_party as notify,v.vessel_name as"
			+ " vessel,pbd.voyage as voyage,pbd.pol as pol,pbd.pod as pod,pbd.place_of_delivery as place,pbd.No_OF_BL as nobillofladding,"
			+ " pbd.marks as marksandnumbers, pbd.MEASUREMENT as mesurement , pbd.FREIGHT_AND_CHARGES fright,pbd.NO_OF_PKGS as noofpackers, pbd.DESCRIPTION_OF_GOODS as descofgoods,"
			+ " pbd.gross_weight as grossweight, "
			+ " mlo.MLO_NAME || mlo.MLO_ADDRESS || ' TEL: ' || mlo.MLO_OFF_TEL_NUM || ' FAX: ' || mlo.MLO_FAX_NUM as address,pbd.fpod fpod "
			+ " from BILL_OF_LADING_HDR pbd, mlo_master mlo,vessel_master v , loading_summary l ,VOYAGE_POL_POD_SEQ vom where pbd.MLO = mlo.mlo_code and "
			+ " pbd.ex_vessel = v.vessel_code and l.LOADING_ID = pbd.LOADING_NO and vom.voyage_id = pbd.voyage and  l.shipper_id = mlo.mlo_code ) as aa where billNo = ";
*/
	
	public static String SELECT_SHIPPER_CODE = "select mlo_code from mlo_master where mlo_name=?";
	
	public static String updateBillOfLaddin = "update BILL_OF_LADING_HDR "
			+ " set  BL_DATE = to_date(:billDate,'dd-mm-yy'),LOADING_NO = :loading, shipper = :shipperCode , SHIPPER_REFER = :shipper1, CONSIGNEE = :consignee ,"
			+ " notify_party = :notify , voyage = :voyage ,pol = :pol, pod = :pod, place_of_delivery = :placeofdelivery ,"
			+ " No_OF_BL = :nobillofladding ,marks = :marksandnumbers ,NO_OF_PKGS = :packer ,DESCRIPTION_OF_GOODS = :descofgoods , "
			+ " gross_weight = :grossweight,FREIGHT_AND_CHARGES  = :fright , MEASUREMENT = :mesurement , SERVICE_BL_NO  = :service ,AGENT_NAME_REFER = :agent ,VALUE_OF_RECIEPT = :valueReceipt, "
			+ " consignee_address = :consigneeAdr,consignee_address1 =:consigneeAdr1,consignee_country_id=:consigneeCtry,consignee_area=:consigneeArea,consignee_tele_num =:consigneeTel"
			+ " where BL_NO = :blNo ";

	public static String GET_SLOTLIST = "SELECT slot_msg_dtl_id,vessel_name,VOYAGE_NO,mlo_name,POL,POD,SAILING_DT,"
			+ " CONTAINER_NO,SLOT_SIZE,STOWAGE,WEIGHT,CONTR_TYPE,IMCO,REFER,remarks FROM INV_Container_dtls where ";
	
	public static String GET_BL_NO = "select bl_no as id,bl_no as text from bill_of_lading_hdr";
	

}
