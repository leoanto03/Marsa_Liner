package com.feedertech.finance.controlscreen.tsjvtariff;

public class TSJvTariffQueryUtil {

	public static String GET_JV_NO = "select * from jv_tariff where active='Y' and jv_tariff_no like";

	public static String GET_JV_TARIFF_DATA = "SELECT * FROM (SELECT null_or_empty(verify_flag,'N')  verifyflag,JV_terms_of_shipment termsofshipment,case when is_tbl=true then 'Y' else 'N' end as tbl, simcompanyname(slot) sSlots,simcompanyname(jv_sub_slot) subslot,to_char(VALID_FROM,'dd/mm/yyyy') validFrom,to_char(VALID_TILL,'dd/mm/yyyy') validTo,JV_TARIFF.created_dt,JV_TARIFF.JV_TARIFF_NO JVTariffNo,JV_TARIFF_PORT_PAIR.pol,JV_TARIFF_PORT_PAIR.pod,to_char(JV_TARIFF_DT,'dd/mm/yyyy') dataOfIssues,JV_TARIFF_PARTNER_ID jvpartner, "
			+ "			JV_TARIFF.JV_TYPE jvType, VESSEL,VOYAGE,JV_TYPE_MASTER.JV_TYPE_NAME jvPartnerName,coalesce(M.MLO_SHORT_NAME,JV_TARIFF.customer)  customer "
			+ "			FROM JV_TARIFF inner join JV_TARIFF_PORT_PAIR  on JV_TARIFF_PORT_PAIR.JV_TARIFF_NO = JV_TARIFF.JV_TARIFF_NO LEFT JOIN JV_TYPE_MASTER ON JV_TYPE_MASTER.JV_TYPE_CODE =JV_TARIFF.JV_TARIFF_PARTNER_ID "
			+ "			INNER JOIN MLO_MASTER M ON M.MLO_CODE=JV_TARIFF.CUSTOMER  where JV_TARIFF.active='Y' and JV_TARIFF.JV_TARIFF_NO like '%TSJ%' ORDER BY  JV_TARIFF.created_dt DESC LIMIT 50) a UNION "
			+ "       "
			+ "			SELECT * FROM (SELECT   null_or_empty(verify_flag,'N')  verifyflag,JV_terms_of_shipment termsofshipment,case when is_tbl=true then 'Y' else 'N' end as tbl, simcompanyname(slot) sSlots,simcompanyname(jv_sub_slot) subslot,to_char(VALID_FROM,'dd/mm/yyyy') validFrom,to_char(VALID_TILL,'dd/mm/yyyy') validTo,JV_TARIFF.created_dt,JV_TARIFF.JV_TARIFF_NO JVTariffNo,JV_TARIFF_PORT_PAIR.pol,JV_TARIFF_PORT_PAIR.pod,to_char(JV_TARIFF_DT,'dd/mm/yyyy') dataOfIssues,JV_TARIFF_PARTNER_ID jvpartner, "
			+ "			JV_TARIFF.JV_TYPE jvType, VESSEL,VOYAGE,JV_TYPE_MASTER.JV_TYPE_NAME jvPartnerName ,coalesce(M.MLO_SHORT_NAME,JV_TARIFF.customer) jvCategory "
			+ "			FROM JV_TARIFF inner join JV_TARIFF_PORT_PAIR  on JV_TARIFF_PORT_PAIR.JV_TARIFF_NO = JV_TARIFF.JV_TARIFF_NO LEFT JOIN JV_TYPE_MASTER ON JV_TYPE_MASTER.JV_TYPE_CODE =JV_TARIFF.JV_TARIFF_PARTNER_ID LEFT JOIN MLO_MASTER M ON M.MLO_CODE=JV_TARIFF.CUSTOMER "
			+ "			where JV_TARIFF.active='Y' and JV_TARIFF.JV_TARIFF_NO like '%TSJG%' ORDER BY  JV_TARIFF.created_dt DESC LIMIT 50) B order by  created_dt desc";

	public static String GET_GENERATE_EXCEL = "select  JPP.JV_TARIFF_NO, JPP.JVT_ID,JV.JV_TYPE,JTM.JV_TYPE_NAME RATE_TYPE,coalesce(SIMCOMPANYNAME(Customer),Customer) Customer,POL,POD, SECTOR,coalesce(SIMCOMPANYNAME(SLOT),SLOT) SLOT,to_char(JPP.VALID_FROM,'dd/mm/yyyy') VALID_FROM,to_char(JPP.VALID_TILL,'dd/mm/yyyy') VALID_TILL, M20 OFM20, 			  M40 OFM40, M45 OFM45, D20 OFD20,D40 OFD40,D45 OFD45, R20 OFR20,R40 OFR40,R45 OFR45,  IMCOM20,IMCOM40,IMCOM45,IMCOD20, IMCOD40,IMCOD45,IMCO51D20,IMCO51D40,IMCO51D45 	,		  CBRD20, CBRD40, CBRD45, EWRID20, EWRID40, EWRID45, PHCM20, 			  PHCM40, PHCM45, PHCD20, PHCD40, PHCD45, THCM20, THCM40, THCM45, THCD20, THCD40, THCD45, CRSD20, CRSD40, CRSD45, CRSm20, CRSm40, CRSm45,FLEXID20, FLEXID40, FLEXID45, substr(remarks,0,(case WHEN strpos(substr(coalesce(remarks,''), 1),'<>')=0 THEN       length(remarks) ELSE strpos(substr(coalesce(remarks,''), 1),'<>')-1 END)+1) remarks,THCDOHAd20,THCDOHAd40,THCDOHAd45,THCQAHMDd20,THCQAHMDd40,THCQAHMDd45,vessel,voyage ,bafd20,bafd40,bafd45,bafm20,bafm40,bafm45,JTT.lssm20,JTT.lssm40,JTT.lssm45,JTT.lssd20,JTT.lssd40,JTT.lssd45 from jv_tariff jv INNER JOIN JV_TARIFF_PORT_PAIR JPP on jv.JV_TARIFF_NO=JPP.JV_TARIFF_NO INNER JOIN JV_TARIFF_TUES JTT on JTT.JV_TARIFF_NO=JPP.JV_TARIFF_NO and JTT.JVT_ID=JPP.JVT_ID left JOIN JV_TYPE_MASTER JTM on JTM.JV_TYPE_CODE=jv.JV_TARIFF_PARTNER_ID   where JV.ACTIVE='Y'  and (JPP.JV_TARIFF_NO like '%TSJ%')";	
	public static String GET_JV_PARTNER = "  select VENDOR_CODE,VENDOR_NAME,VENDOR_SHORT_NAME from vendor_master where vendor_type like '%JP%'  ";

	public static String GET_PORT = " select distinct port_id from sector_port " + "where sector_id = ? ";

	public static String GET_SURCHARGE = " select sur_code,sur_name " + " from surcharge_master  order by TRID ";

	public static String JV_TARIFF_NUMBER = "SELECT CASE WHEN MAX(JV_TARIFF_NO) IS NULL THEN 'TSJT0001'  ELSE 'TSJT' || lpad(CAST((max(to_number(substr(JV_TARIFF_NO,5),'999999999999'))+1) AS TEXT),4,'0') END As JVNUMBER FROM JV_TARIFF  where JV_TARIFF_NO like 'TSJT%' ";
	

	public static String JV_TARIFF_NUMBER_GENRAL = "SELECT CASE WHEN MAX(JV_TARIFF_NO) IS NULL THEN 'GTSJG0001'  ELSE 'GTSJG' || lpad(CAST((max(to_number(substr(JV_TARIFF_NO,6),'999999999999'))+1 ) AS TEXT),(case when length(cast(cast((SUBSTRING(MAX(JV_TARIFF_NO),6)) as int)+1 as text))>4 then length(cast(cast((SUBSTRING(MAX(JV_TARIFF_NO),6)) as int)+1 as text)) else 4  end),'0') END As JVNUMBER FROM JV_TARIFF  where JV_TARIFF_NO like 'GTSJG%'  ";

	
	public static String INSERT_JV_TARIFF = "  INSERT INTO JV_TARIFF (JV_TARIFF_NO,JV_TARIFF_DT,JV_TARIFF_PARTNER_ID,JV_TYPE, "
			+ " VESSEL,VOYAGE,ACTIVE,CREATED_BY,CREATED_DT,customer) " + " VALUES (?,to_date(?,'dd-mm-yy'),?,?,?,?,?,?,now(),?)";

	public static String UPDATE_JV_TARIFF = "UPDATE  JV_TARIFF set JV_TARIFF_DT=to_date(?,'dd-mm-yy')," + " JV_TARIFF_PARTNER_ID=?,JV_TYPE=?,"
			+ "vessel=?,voyage=?,active=?,modified_by=?,modified_dt=now(),customer=? where JV_TARIFF_NO=?";

	public static String FIND_SURCHARGE_CODE = "select sur_code from surcharge_master where sur_name=upper(?)";

	public static String INSERT_CONTAINER_CHARGES = " insert into JV_TARIFF_CONTAINER_CHARGES (JV_TARIFF_NO,JVT_ID,"
			+ " SURCHARGE_ID,M20,M40,M45,D20,D40,D45,OOG20,OOG40,R20,R40,RI20,RI40,trans_port_id,type_load_dis) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";
	
	public static String INSERT_TOTAL_CHARGES_OF = "insert into TRANS_JV_TARIFF_CONTAINER_CHARGES (JV_TARIFF_NO,JVT_ID,surcharge_id,m20,m40,m45, "+
			"d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40,trans_port_id) "+
			"select JV_TARIFF_NO,JVT_ID,'SC0001',sum(case when m20<0    then 0 else  m20 end) m20,"+
			"sum(case when  m40<0  then 0 else  m40 end) m40,sum(case when  m45<0 then 0 else  m45 end) m45,"+
			"sum(case when d20<0  then 0 else  d20 end) d20,"+
			"sum(case when   d40<0 then 0 else  d40 end) d40,"+
			"sum(case when  d45<0 then 0 else d45 end) d45,0,0,0,0,0,0,1 from JV_TARIFF_CONTAINER_CHARGES  "+
			"where (surcharge_id  like 'SC0001'  or surcharge_id  in (select acct_head_code from account_head_master)) and JV_TARIFF_NO=? and JVT_ID=? group by JV_TARIFF_NO,JVT_ID"; 
				
	public static String INSERT_TOTAL_CHARGES_OTHER = "insert into TRANS_JV_TARIFF_CONTAINER_CHARGES (JV_TARIFF_NO,JVT_ID,surcharge_id,m20,m40,m45, "+
			"d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40,trans_port_id) "+
			"select JV_TARIFF_NO,JVT_ID,surcharge_id,sum(case when m20<0    then 0 else  m20 end) m20,"+
			"sum(case when  m40<0  then 0 else  m40 end) m40,sum(case when  m45<0 then 0 else  m45 end) m45,"+
			"sum(case when d20<0  then 0 else  d20 end) d20,"+
			"sum(case when   d40<0 then 0 else  d40 end) d40,"+
			"sum(case when  d45<0 then 0 else d45 end) d45,0,0,0,0,0,0,1 from JV_TARIFF_CONTAINER_CHARGES  "+
			"where (surcharge_id not like 'SC0001'  and surcharge_id not in (select acct_head_code from account_head_master)) and JV_TARIFF_NO=? and JVT_ID=? group by JV_TARIFF_NO,JVT_ID,surcharge_id"; 
			
	public static String INSERT_PORT_PAIR = " INSERT INTO JV_TARIFF_PORT_PAIR (JVT_ID,JV_TARIFF_NO,POL,POD,SECTOR,VALID_FROM,VALID_TILL,remarks,slot,pot1,pot2,pot3,pot4,JV_terms_of_shipment,jv_sub_slot) VALUES(?,?,?,?,?,to_date(?,'dd-mm-yy'),to_date(?,'dd-mm-yy'),?,?,?,?,?,?,?,?) ";

	public static String GET_CHARGES_SUR = "  select JV_TARIFF_NO,JVT_ID,"
			+ " SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45 ,R20,R40,OOG20,OOG40,RI20,RI40 from (select  JV_TARIFF_NO,JVT_ID,"
			+ " SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40" + " from JV_TARIFF_CONTAINER_CHARGES qc ,"
			+ " surcharge_master sm WHERE JV_TARIFF_NO=?  and JVT_ID=? " + "  and qc.SURCHARGE_ID" + " =sm.SUR_CODE) a ";

	public static String GET_JV_HEADER = "SELECT coalesce(GET_EMPNAME(JV_TARIFF.CREATED_BY),'') CREATED_BY ,coalesce(to_char(JV_TARIFF.CREATED_DT,'dd/MM/yyyy'),'') CREATED_DT,coalesce(GET_EMPNAME(JV_TARIFF.MODIFIED_BY),'') MODIFIED_BY,coalesce(to_char(JV_TARIFF.MODIFIED_DT,'dd/MM/yyyy'),'') MODIFIED_DT,JV_TARIFF_NO,to_char(JV_TARIFF_DT,'dd/mm/yyyy') jvTariffDT,JV_TARIFF_PARTNER_ID,JV_TYPE,VESSEL,VOYAGE, "
			+ "VENDOR_NAME,JV_TARIFF.customer,COALESCE(MLO_MASTER.MLO_NAME,JV_TARIFF.customer) as customerName  FROM JV_TARIFF "
			+ "LEFT JOIN vendor_master ON vendor_master.VENDOR_CODE =JV_TARIFF.JV_TARIFF_PARTNER_ID "
			+ "LEFT JOIN mlo_master on mlo_master.mlo_code = JV_TARIFF.customer " + "WHERE JV_TARIFF_NO=?";

	public static String GET_JV_PORT_PAIR = "SELECT JV_terms_of_shipment,JVT_ID,JV_TARIFF_NO,POL,POD,to_char(VALID_FROM,'dd/mm/yyyy') VALID_FROM, "
			+ "to_char(VALID_TILL,'dd/mm/yyyy') VALID_TILL,SECTOR,JV_TARIFF_PORT_PAIR.remarks, "
			+ "array_to_string(array_agg(JV_TARIFF_PORT_PAIR.slot), ',')  AS slot,pot1,pot2,pot3,pot4,jv_sub_slot "
			+ "FROM JV_TARIFF_PORT_PAIR  WHERE JV_TARIFF_NO=? GROUP BY JVT_ID,JV_TARIFF_NO,POL,POD, VALID_FROM, "
			+ "VALID_TILL,SECTOR,JV_TARIFF_PORT_PAIR.remarks,pot1,pot2,pot3,pot4,JV_terms_of_shipment,jv_sub_slot  ORDER BY JVT_ID";

	public static String GET_JV_PORT_PAIR_VIEW = "SELECT JV_terms_of_shipment,JVT_ID,JV_TARIFF_NO,POL,POD,to_char(VALID_FROM,'dd/mm/yyyy') VALID_FROM, "
			+ "to_char(VALID_TILL,'dd/mm/yyyy') VALID_TILL,SECTOR,JV_TARIFF_PORT_PAIR.remarks, "
			+ " array_to_string(array_agg(SIMCOMPANYNAME(JV_TARIFF_PORT_PAIR.slot)), ',')  AS slot,coalesce(is_tbl,false) is_tbl,pot1,pot2,pot3,pot4,SIMCOMPANYNAME(JV_TARIFF_PORT_PAIR.jv_sub_slot) jv_sub_slot  "
			+ "FROM JV_TARIFF_PORT_PAIR  WHERE JV_TARIFF_NO=? GROUP BY JVT_ID,JV_TARIFF_NO,POL,POD, VALID_FROM, "
			+ "VALID_TILL,SECTOR,JV_TARIFF_PORT_PAIR.remarks,is_tbl,pot1,pot2,pot3,pot4,JV_terms_of_shipment,jv_sub_slot ORDER BY JVT_ID";

	public static String GET_SURCHARGE_Defalut = " select sur_code,sur_name "
			+ " from surcharge_master where (sur_name like 'OF%' or  sur_desc like 'REEFER SURCHARGE' or sur_name like 'IMCO')  and active='Y'  order by TRID ";

	public static String GET_SURCHARGE_NDefalut = " select sur_code,sur_name "
			+ " from surcharge_master where active='Y' and DEFAULT_VALUE='N' order by TRID ";

	public static String DELETE_CONTAINER = " delete from JV_TARIFF_CONTAINER_CHARGES " + " where JV_TARIFF_NO=? ";
	
	public static String DELETE_TRANS_CONTAINER =" delete from TRANS_JV_TARIFF_CONTAINER_CHARGES  " + " where JV_TARIFF_NO=? ";

	public static String DELETE_PORT_PAIR = " delete from JV_TARIFF_PORT_PAIR where JV_TARIFF_NO = ? ";

	public static String DELETE_JV_TARIFF = "update JV_TARIFF set active='N'" + " where JV_TARIFF_NO = ? ";
	

	public static String BULK_MODIFICATION = "update JV_TARIFF_PORT_PAIR set VALID_TIll=to_date(?,'dd-mm-yyyy')    where "
			+ " jv_tariff_no=? and JVT_ID=?  and VALID_FROM<=to_date(?,'dd-mm-yyyy') ";
	

	public static String UPDATE_REMARKS_BULK = "update JV_TARIFF set  modified_by=?,modified_dt=now()  where JV_TARIFF_NO=?";
	public static String GET_CHARGES = " select * from  (select  JV_TARIFF_NO,JVT_ID,ACCT_HEAD_NAME || COALESCE(type_load_dis,'') as sur_name,M20,M40,M45,D20,D40,D45,TRANS_PORT_ID,type_load_dis "
			+ " from JV_TARIFF_CONTAINER_CHARGES qc,ACCOUNT_HEAD_MASTER ac where JV_TARIFF_NO=? and JVT_ID=? and trans_port_id=? and TYPE_LOAD_DIS ='-DISCHARGE' "
			+ " and ac.ACCT_HEAD_CODE=qc.SURCHARGE_ID) F UNION ALL "
			+ " select * from (select  JV_TARIFF_NO,JVT_ID,ACCT_HEAD_NAME || COALESCE(type_load_dis,'') as sur_name,M20,M40,M45,D20,D40,D45,TRANS_PORT_ID,type_load_dis "
			+ " from JV_TARIFF_CONTAINER_CHARGES qc,ACCOUNT_HEAD_MASTER ac where JV_TARIFF_NO=? and JVT_ID=? and trans_port_id=? and TYPE_LOAD_DIS ='-LOADING' "
			+ " and ac.ACCT_HEAD_CODE=qc.SURCHARGE_ID) S	 UNION ALL  "
			+ " select * from (select  JV_TARIFF_NO,JVT_ID, "
			+ "  sur_name ,M20,M40,M45,D20,D40,D45,TRANS_PORT_ID,type_load_dis "
			+ "  from JV_TARIFF_CONTAINER_CHARGES qc  "
			+ " , surcharge_master sm  WHERE JV_TARIFF_NO=? and JVT_ID=? and trans_port_id=? and  qc.SURCHARGE_ID=sm.SUR_CODE) T ";
	
	public static String TOTAL_CHARGES = "  select  JV_TARIFF_NO,JVT_ID,SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40 from "
			+ " TRANS_JV_TARIFF_CONTAINER_CHARGES qc , surcharge_master sm WHERE JV_TARIFF_NO=?   and qc.SURCHARGE_ID  =sm.SUR_CODE and JVT_ID=?   ";

	
	public static String INSERTJVPARTNER="insert into jv_tariff_partner (jv_tariff_no,jvt_id, jv_tariff_partner_id,trans_port_id) values (?,?,?,?)";
	
	public static String GET_PARTNER_DATA="select  * from jv_tariff_partner where jv_tariff_no=? and jvt_id=?  order by trans_port_id";
	
	public static String DELETE_PARTNER_DATA = " delete from jv_tariff_partner where JV_TARIFF_NO = ? ";
	public static String VIEW_PARTNER_DATA="select JV_TYPE_MASTER.JV_TYPE_NAME from jv_tariff_partner, JV_TYPE_MASTER   where JV_TYPE_MASTER.JV_TYPE_CODE =jv_tariff_partner.jv_tariff_partner_id and  jv_tariff_no=? and jvt_id=?  order by trans_port_id";

}
