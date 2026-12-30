package com.feedertech.finance.controlscreen.jvtariff;

public class JvTariffQueryUtil {



	public static final String GET_GENERATE_EXCEL_INVALID ="select  JPP.JV_TARIFF_NO, JPP.JVT_ID,JV.JV_TYPE,JTM.JV_TYPE_NAME RATE_TYPE,coalesce(SIMCOMPANYNAME(Customer),Customer) Customer,POL,POD, SECTOR,coalesce(SIMCOMPANYNAME(SLOT),SLOT) SLOT,to_char(JPP.VALID_FROM,'dd/mm/yyyy') VALID_FROM,to_char(JPP.VALID_TILL,'dd/mm/yyyy') VALID_TILL, M20 OFM20, 			  M40 OFM40, M45 OFM45, D20 OFD20,D40 OFD40,D45 OFD45, R20 OFR20,R40 OFR40,R45 OFR45,  IMCOM20,IMCOM40,IMCOM45,IMCOD20, IMCOD40,IMCOD45,IMCO51D20,IMCO51D40,IMCO51D45 	,		  CBRD20, CBRD40, CBRD45, EWRID20, EWRID40, EWRID45,  EWRIM20, EWRIM40, EWRIM45,   PHCM20, 			  PHCM40, PHCM45, PHCD20, PHCD40, PHCD45, THCM20, THCM40, THCM45, THCD20, THCD40, THCD45, CRSD20, CRSD40, CRSD45, CRSm20, CRSm40, CRSm45,FLEXID20, FLEXID40, FLEXID45, substr(remarks,0,(case WHEN strpos(substr(coalesce(remarks,''), 1),'<>')=0 THEN       length(remarks) ELSE strpos(substr(coalesce(remarks,''), 1),'<>')-1 END)+1) remarks,THCDOHAd20,THCDOHAd40,THCDOHAd45,THCQAHMDd20,THCQAHMDd40,THCQAHMDd45,reeferd20,reeferd40,reeferd45,imcothcd20,imcothcd40,imcothcd45,vessel,voyage,coalesce(SIMCOMPANYNAME(jv_sub_slot),jv_sub_slot) SUB_SLOT,ecrsd20,ecrsd40,ecrsd45,bafd20,bafd40,bafd45,bafm20,bafm40,bafm45,JTT.lssm20,JTT.lssm40,JTT.lssm45,JTT.lssd20,JTT.lssd40,JTT.lssd45,VALID_FROM as FORM,VALID_TILL as TILL from jv_tariff jv INNER JOIN JV_TARIFF_PORT_PAIR JPP on jv.JV_TARIFF_NO=JPP.JV_TARIFF_NO INNER JOIN JV_TARIFF_TUES JTT on JTT.JV_TARIFF_NO=JPP.JV_TARIFF_NO and JTT.JVT_ID=JPP.JVT_ID INNER JOIN JV_TYPE_MASTER JTM on JTM.JV_TYPE_CODE=jv.JV_TARIFF_PARTNER_ID   where (JPP.JV_TARIFF_NO like '%JVT%')   and VALID_FROM>=to_date('01/05/2018','dd/mm/yyyy')";

	public static String GET_JV_NO = "select * from jv_tariff where active='Y' and jv_tariff_no like";

	public static String GET_JV_TARIFF_DATA = "SELECT * FROM (SELECT null_or_empty(verify_flag,'N')  verifyflag,case when is_tbl=true then 'Y' else 'N' end as tbl, simcompanyname(slot) sSlots,simcompanyname(jv_sub_slot) subslot,to_char(VALID_FROM,'dd/mm/yyyy') validFrom,to_char(VALID_TILL,'dd/mm/yyyy') validTo,JV_TARIFF.created_dt,JV_TARIFF.JV_TARIFF_NO JVTariffNo,JV_TARIFF_PORT_PAIR.pol,JV_TARIFF_PORT_PAIR.pod,JV_TARIFF_PORT_PAIR.Sector as sSector,to_char(JV_TARIFF_DT,'dd/mm/yyyy') dataOfIssues,JV_TARIFF_PARTNER_ID jvpartner, case when   null_or_empty(file_name) then 'N' else 'Y' end as attachedfile, "
			+ " "
			+ "					JV_TARIFF.JV_TYPE jvType, VESSEL,VOYAGE,JV_TYPE_MASTER.JV_TYPE_NAME jvPartnerName,coalesce(M.MLO_SHORT_NAME,JV_TARIFF.customer)  customer, "
			+ "		         case when (JV_TARIFF.created_dt + '24:00:00'::interval) < now() then 'N' else 'Y' end as editflag,VALID_FROM as FORM,VALID_TILL as TILL "
			+ "					FROM JV_TARIFF inner join JV_TARIFF_PORT_PAIR  on JV_TARIFF_PORT_PAIR.JV_TARIFF_NO = JV_TARIFF.JV_TARIFF_NO LEFT JOIN JV_TYPE_MASTER ON JV_TYPE_MASTER.JV_TYPE_CODE =JV_TARIFF.JV_TARIFF_PARTNER_ID "
			+ "					left JOIN MLO_MASTER M ON M.MLO_CODE=JV_TARIFF.CUSTOMER "
			+ "                                        left join quotation_files qf on qf.quotation_no=JV_TARIFF.JV_TARIFF_NO "
			+ "					 where JV_TARIFF.active='Y' and JV_TARIFF.JV_TARIFF_NO like '%JVT%' ORDER BY  JV_TARIFF.created_dt DESC LIMIT 50) a UNION "
			+ "		        "
			+ "					SELECT * FROM (SELECT   null_or_empty(verify_flag,'N')  verifyflag,case when is_tbl=true then 'Y' else 'N' end as tbl, simcompanyname(slot) sSlots,simcompanyname(jv_sub_slot) subslot,to_char(VALID_FROM,'dd/mm/yyyy') validFrom,to_char(VALID_TILL,'dd/mm/yyyy') validTo,JV_TARIFF.created_dt,JV_TARIFF.JV_TARIFF_NO JVTariffNo,JV_TARIFF_PORT_PAIR.pol,JV_TARIFF_PORT_PAIR.pod,JV_TARIFF_PORT_PAIR.Sector as sSector,to_char(JV_TARIFF_DT,'dd/mm/yyyy') dataOfIssues,JV_TARIFF_PARTNER_ID jvpartner, case when   null_or_empty( file_name) then 'N' else 'Y' end as attachedfile, "
			+ " "
			+ "					JV_TARIFF.JV_TYPE jvType, VESSEL,VOYAGE,JV_TYPE_MASTER.JV_TYPE_NAME jvPartnerName ,coalesce(get_company_name(JV_TARIFF.customer),JV_TARIFF.customer) jvCategory, "
			+ "		         case when (JV_TARIFF.created_dt + '24:00:00'::interval) < now() then 'N' else 'Y' end as editflag,VALID_FROM as FORM,VALID_TILL as TILL "
			+ "					FROM JV_TARIFF inner join JV_TARIFF_PORT_PAIR  on JV_TARIFF_PORT_PAIR.JV_TARIFF_NO = JV_TARIFF.JV_TARIFF_NO LEFT JOIN JV_TYPE_MASTER ON JV_TYPE_MASTER.JV_TYPE_CODE =JV_TARIFF.JV_TARIFF_PARTNER_ID  left join quotation_files qf on qf.quotation_no=JV_TARIFF.JV_TARIFF_NO "
			+ "					where JV_TARIFF.active='Y' and JV_TARIFF.JV_TARIFF_NO like '%JVTG%' ORDER BY  JV_TARIFF.created_dt DESC LIMIT 50) B order by TILL desc NULLS FIRST,FORM desc,pol asc,pod asc";	
	public static String GET_GENERATE_EXCEL = "select  JPP.JV_TARIFF_NO, JPP.JVT_ID,JV.JV_TYPE,JTM.JV_TYPE_NAME RATE_TYPE,coalesce(SIMCOMPANYNAME(Customer),Customer) Customer,POL,POD, SECTOR,coalesce(SIMCOMPANYNAME(SLOT),SLOT) SLOT,to_char(JPP.VALID_FROM,'dd/mm/yyyy') VALID_FROM,to_char(JPP.VALID_TILL,'dd/mm/yyyy') VALID_TILL, M20 OFM20, 			  M40 OFM40, M45 OFM45, D20 OFD20,D40 OFD40,D45 OFD45, R20 OFR20,R40 OFR40,R45 OFR45,  IMCOM20,IMCOM40,IMCOM45,IMCOD20, IMCOD40,IMCOD45,IMCO51D20,IMCO51D40,IMCO51D45 	,		  CBRD20, CBRD40, CBRD45, EWRID20, EWRID40, EWRID45, EWRIM20, EWRIM40, EWRIM45, PHCM20, 			  PHCM40, PHCM45, PHCD20, PHCD40, PHCD45, THCM20, THCM40, THCM45, THCD20, THCD40, THCD45, CRSD20, CRSD40, CRSD45, CRSm20, CRSm40, CRSm45,FLEXID20, FLEXID40, FLEXID45, substr(remarks,0,(case WHEN strpos(substr(coalesce(remarks,''), 1),'<>')=0 THEN       length(remarks) ELSE strpos(substr(coalesce(remarks,''), 1),'<>')-1 END)+1) remarks,THCDOHAd20,THCDOHAd40,THCDOHAd45,THCQAHMDd20,THCQAHMDd40,THCQAHMDd45,reeferd20,reeferd40,reeferd45,imcothcd20,imcothcd40,imcothcd45,vessel,voyage,coalesce(SIMCOMPANYNAME(jv_sub_slot),jv_sub_slot) SUB_SLOT,ecrsd20,ecrsd40,ecrsd45,bafd20,bafd40,bafd45,bafm20,bafm40,bafm45,JTT.lssm20,JTT.lssm40,JTT.lssm45,JTT.lssd20,JTT.lssd40,JTT.lssd45,VALID_FROM as FORM,VALID_TILL as TILL from jv_tariff jv INNER JOIN JV_TARIFF_PORT_PAIR JPP on jv.JV_TARIFF_NO=JPP.JV_TARIFF_NO INNER JOIN JV_TARIFF_TUES JTT on JTT.JV_TARIFF_NO=JPP.JV_TARIFF_NO and JTT.JVT_ID=JPP.JVT_ID INNER JOIN JV_TYPE_MASTER JTM on JTM.JV_TYPE_CODE=jv.JV_TARIFF_PARTNER_ID   where (JPP.JV_TARIFF_NO like '%JVT%')";
	public static String GET_JV_PARTNER = "  select VENDOR_CODE,VENDOR_NAME,VENDOR_SHORT_NAME from vendor_master where vendor_type like '%JP%'  ";

	public static String GET_PORT = " select distinct port_id from sector_port " + "where sector_id = ? ";

	public static String GET_SURCHARGE = " select sur_code,sur_name " + " from surcharge_master  order by TRID ";

	public static String JV_TARIFF_NUMBER = "SELECT CASE WHEN MAX(JV_TARIFF_NO) IS NULL THEN 'JVTS0001'  ELSE 'JVTS' || lpad(CAST((max(to_number(substr(JV_TARIFF_NO,5),'999999999999'))+1) AS TEXT),4,'0') END As JVNUMBER FROM JV_TARIFF  where JV_TARIFF_NO like 'JVTS%' ";

	public static String INSERT_JV_TARIFF = "  INSERT INTO JV_TARIFF (JV_TARIFF_NO,JV_TARIFF_DT,JV_TARIFF_PARTNER_ID,JV_TYPE, "
			+ " VESSEL,VOYAGE,ACTIVE,CREATED_BY,CREATED_DT,customer) " + " VALUES (?,to_date(?,'dd-mm-yy'),?,?,?,?,?,?,now(),?)";

	public static String UPDATE_JV_TARIFF = "UPDATE  JV_TARIFF set JV_TARIFF_DT=to_date(?,'dd-mm-yy')," + " JV_TARIFF_PARTNER_ID=?,JV_TYPE=?,"
			+ "vessel=?,voyage=?,active=?,modified_by=?,modified_dt=now(),customer=? where JV_TARIFF_NO=?";

	public static String FIND_SURCHARGE_CODE = "select sur_code from surcharge_master where sur_name=upper(?)";

	public static String INSERT_CONTAINER_CHARGES = " insert into JV_TARIFF_CONTAINER_CHARGES (JV_TARIFF_NO,JVT_ID,"
			+ " SURCHARGE_ID,M20,M40,M45,D20,D40,D45,OOG20,OOG40,R20,R40,RI20,RI40,NIL_VAL) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";

	public static String INSERT_PORT_PAIR = " INSERT INTO JV_TARIFF_PORT_PAIR (JVT_ID,JV_TARIFF_NO,POL,POD,SECTOR,VALID_FROM,VALID_TILL,remarks,slot,is_tbl,tbl_special,jv_sub_slot) VALUES(?,?,?,?,?,to_date(?,'dd-mm-yy'),to_date(?,'dd-mm-yy'),?,?,?,?,?) ";

	public static String GET_CHARGES_SUR = "  select JV_TARIFF_NO,JVT_ID,"
			+ " SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45 ,R20,R40,OOG20,OOG40,RI20,RI40,NIL_VAL from (select  JV_TARIFF_NO,JVT_ID,"
			+ " SURCHARGE_ID,sur_name,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,NIL_VAL" + " from JV_TARIFF_CONTAINER_CHARGES qc ,"
			+ " surcharge_master sm WHERE JV_TARIFF_NO=?  and JVT_ID=? " + "  and qc.SURCHARGE_ID" + " =sm.SUR_CODE) a ";

	public static String GET_JV_HEADER = "SELECT coalesce(GET_EMPNAME(JV_TARIFF.CREATED_BY),'') CREATED_BY ,coalesce(to_char(JV_TARIFF.CREATED_DT,'dd/MM/yyyy'),'') CREATED_DT,coalesce(GET_EMPNAME(JV_TARIFF.MODIFIED_BY),'') MODIFIED_BY,coalesce(to_char(JV_TARIFF.MODIFIED_DT,'dd/MM/yyyy'),'') MODIFIED_DT,JV_TARIFF_NO,to_char(JV_TARIFF_DT,'dd/mm/yyyy') jvTariffDT,JV_TARIFF_PARTNER_ID,JV_TYPE,VESSEL,VOYAGE, "
			+ "VENDOR_NAME,JV_TARIFF.customer,COALESCE(MLO_MASTER.MLO_NAME,JV_TARIFF.customer) as customerName  FROM JV_TARIFF "
			+ "LEFT JOIN vendor_master ON vendor_master.VENDOR_CODE =JV_TARIFF.JV_TARIFF_PARTNER_ID "
			+ "LEFT JOIN mlo_master on mlo_master.mlo_code = JV_TARIFF.customer " + "WHERE JV_TARIFF_NO=?";

	public static String GET_JV_PORT_PAIR = "SELECT JVT_ID,JV_TARIFF_NO,POL,POD,to_char(VALID_FROM,'dd/mm/yyyy') VALID_FROM, "
			+ "to_char(VALID_TILL,'dd/mm/yyyy') VALID_TILL,array_to_string(array_agg(distinct JV_TARIFF_PORT_PAIR.SECTOR), ',')  SECTOR,JV_TARIFF_PORT_PAIR.remarks, "
			+ "array_to_string(array_agg(distinct JV_TARIFF_PORT_PAIR.slot), ',')  AS slot,coalesce(is_tbl,false) is_tbl,tbl_special,jv_sub_slot  "
			+ "FROM JV_TARIFF_PORT_PAIR  WHERE JV_TARIFF_NO=? GROUP BY JVT_ID,JV_TARIFF_NO,POL,POD, VALID_FROM, "
			+ "VALID_TILL,JV_TARIFF_PORT_PAIR.remarks,is_tbl,tbl_special,jv_sub_slot ORDER BY JVT_ID";

	public static String GET_JV_PORT_PAIR_VIEW = "SELECT JVT_ID,JV_TARIFF_NO,POL,POD,to_char(VALID_FROM,'dd/mm/yyyy') VALID_FROM, "
			+ "to_char(VALID_TILL,'dd/mm/yyyy') VALID_TILL,array_to_string(array_agg(distinct JV_TARIFF_PORT_PAIR.SECTOR), ',')  SECTOR,JV_TARIFF_PORT_PAIR.remarks, "
			+ " array_to_string(array_agg(distinct SIMCOMPANYNAME(JV_TARIFF_PORT_PAIR.slot)), ',')  AS slot,coalesce(is_tbl,false) is_tbl,SIMCOMPANYNAME(JV_TARIFF_PORT_PAIR.jv_sub_slot) jv_sub_slot "
			+ "FROM JV_TARIFF_PORT_PAIR  WHERE JV_TARIFF_NO=? GROUP BY JVT_ID,JV_TARIFF_NO,POL,POD, VALID_FROM, "
			+ "VALID_TILL,JV_TARIFF_PORT_PAIR.remarks,is_tbl,jv_sub_slot ORDER BY JVT_ID";

	public static String GET_SURCHARGE_Defalut = " select sur_code,sur_name "
			+ " from surcharge_master where (sur_name like 'OF%' or  sur_desc like 'REEFER SURCHARGE' or sur_name like 'IMCO')  and active='Y'  order by TRID ";

	public static String GET_SURCHARGE_NDefalut = " select sur_code,sur_name "
			+ " from surcharge_master where active='Y' and DEFAULT_VALUE='N' order by TRID ";

	public static String DELETE_CONTAINER = " delete from JV_TARIFF_CONTAINER_CHARGES " + " where JV_TARIFF_NO=? ";

	public static String DELETE_PORT_PAIR = " delete from JV_TARIFF_PORT_PAIR where JV_TARIFF_NO = ? ";

	public static String DELETE_JV_TARIFF = "update JV_TARIFF set active='N'" + " where JV_TARIFF_NO = ? ";
	

	public static String BULK_MODIFICATION = "update JV_TARIFF_PORT_PAIR set VALID_TIll=to_date(?,'dd-mm-yyyy')    where "
			+ " jv_tariff_no=? and JVT_ID=?  and VALID_FROM<=to_date(?,'dd-mm-yyyy') ";
	

	public static String UPDATE_REMARKS_BULK = "update JV_TARIFF set  modified_by=?,modified_dt=now()  where JV_TARIFF_NO=?";
	
	public static String UPDATE_VERIFY_JV="update JV_TARIFF set verify_flag=?,VERIFIED_BY=?,VERIFIED_dt=now() where JV_TARIFF_NO=?";


	public static String CHECK_RATE_EXISTS_OLD = " select jvt.jv_tariff_no as jv_tariff_no from jv_tariff jvt left join jv_tariff_port_pair pp on pp.jv_tariff_no = jvt.jv_tariff_no where jvt.customer =? and pp.pol=? and pp.pod=?";
	
	public static String CHECK_RATE_EXISTS = "   select distinct jvt.jv_tariff_no as jv_tariff_no from jv_tariff jvt left join jv_tariff_port_pair pp on pp.jv_tariff_no = jvt.jv_tariff_no where jvt.customer =? and pp.pol=? and pp.pod=? "
  +" and (VALID_FROM,VALID_TILL) overlaps (to_date(?,'dd/mm/yyyy')-interval '1' day,to_date(?,'dd/mm/yyyy')+interval '1' day) order by jvt.jv_tariff_no desc limit 1";
	
	public static String CHECK_RATE_EXISTS_EXTEND_TARIFF= " select jvt.jv_tariff_no as jv_tariff_no from jv_tariff jvt left join jv_tariff_port_pair pp on pp.jv_tariff_no = jvt.jv_tariff_no where jvt.customer in (select mlo_code from mlo_master where mlo_short_name=?) and pp.pol=? and pp.pod=? and   to_date(?,'dd/mm/yyyy')  between  valid_from::date and valid_till::date";

	public static String CHECK_TARIFF_VALIDITY= " select to_char(valid_from,'dd/mm/yyyy') valid_from, to_char(valid_till,'dd/mm/yyyy') valid_till,get_company(customer) customer, "
	+" jv_tariff_port_pair.jv_tariff_no from jv_tariff,jv_tariff_port_pair  where "
			+"  jv_tariff_port_pair.jv_tariff_no=jv_tariff.jv_tariff_no and jv_tariff.active='Y'  "
		+" 	 and coalesce(jv_tariff_port_pair.sector,'')=? and jv_tariff_port_pair.pol=? and jv_tariff_port_pair.pod=? "
		+" 	  and jv_tariff.customer=? and jv_tariff.jv_type=? and jv_tariff.jv_tariff_partner_id=? and coalesce(jv_tariff_port_pair.slot,'')=? "
		+" 	  and coalesce(jv_tariff_port_pair.jv_sub_slot,'')=? "
			+"     and (jv_tariff_port_pair.valid_from, jv_tariff_port_pair.valid_till) OVERLAPS (to_date(?,'dd-mm-yyyy')::DATE, to_date(?,'dd-mm-yyyy')::DATE)  and jv_tariff_port_pair.valid_from > to_date(?,'dd-mm-yyyy')::DATE -interval '1' day ";
	
	public static String UPDATE_TARIFF_VALIDITY = "update jv_tariff_port_pair set valid_till = (select to_date(?,'dd/mm/yyyy')-interval '1' day),remarks =? where "
			+ " jv_tariff_no=? and to_date(?,'dd/mm/yyyy') <= (select to_date(?,'dd/mm/yyyy')-interval '1' day)";


	public static String CHECK_FROMDATE_VALIDITY = "select to_date(?,'dd-mm-yyyy') >  to_date(?,'dd-mm-yyyy') as chkdt ";
	
	public static String CHECK_TARIFF_VALIDITY_BEFORE_SAVE= " select to_char(valid_from,'dd/mm/yyyy') valid_from, to_char(valid_till,'dd/mm/yyyy') valid_till,get_company(customer) customer, "
	+" jv_tariff_port_pair.jv_tariff_no from jv_tariff,jv_tariff_port_pair  where "
			+"  jv_tariff_port_pair.jv_tariff_no=jv_tariff.jv_tariff_no and jv_tariff.active='Y'  "
		+" 	 and coalesce(jv_tariff_port_pair.sector,'')=? and jv_tariff_port_pair.pol=? and jv_tariff_port_pair.pod=? "
		+" 	  and jv_tariff.customer=?  and jv_tariff.jv_type=? and jv_tariff.jv_tariff_partner_id=? "
			+"     and (jv_tariff_port_pair.valid_from, jv_tariff_port_pair.valid_till) OVERLAPS (to_date(?,'dd-mm-yyyy')::DATE, to_date(?,'dd-mm-yyyy')::DATE)  and jv_tariff_port_pair.valid_from > to_date(?,'dd-mm-yyyy')::DATE -interval '1' day ";
	
	public static String CHECK_VALIDITY_BEFORE_SAVE_16_11= " select to_char(valid_from,'dd/mm/yyyy') valid_from, to_char(valid_till,'dd/mm/yyyy') valid_till,get_company(customer) customer, "
	+" jv_tariff_port_pair.jv_tariff_no from jv_tariff,jv_tariff_port_pair  where "
			+"  jv_tariff_port_pair.jv_tariff_no=jv_tariff.jv_tariff_no and jv_tariff.active='Y'  "
		+" 	 and coalesce(jv_tariff_port_pair.sector,'')=? and jv_tariff_port_pair.pol=? and jv_tariff_port_pair.pod=? "
		+" 	  and jv_tariff.customer=?  and jv_tariff.jv_type=? and jv_tariff.jv_tariff_partner_id=? and coalesce(jv_tariff_port_pair.slot,'')=? and coalesce(jv_tariff_port_pair.jv_sub_slot,'')=?"
			+"     and (jv_tariff_port_pair.valid_from, jv_tariff_port_pair.valid_till) OVERLAPS (to_date(?,'dd-mm-yyyy')::DATE, to_date(?,'dd-mm-yyyy')::DATE)  and jv_tariff_port_pair.valid_from > to_date(?,'dd-mm-yyyy')::DATE -interval '1' day ";
	
	
	public static String CHECK_TARIFF_VALIDITY_BEFORE_SAVE_ONEOFF= " select to_char(valid_from,'dd/mm/yyyy') valid_from, to_char(valid_till,'dd/mm/yyyy') valid_till,get_company(customer) customer, "
			+" jv_tariff_port_pair.jv_tariff_no from jv_tariff,jv_tariff_port_pair  where "
					+"  jv_tariff_port_pair.jv_tariff_no=jv_tariff.jv_tariff_no and jv_tariff.active='Y'  "
				+" 	 and coalesce(jv_tariff_port_pair.sector,'')=? and jv_tariff_port_pair.pol=? and jv_tariff_port_pair.pod=? "
				+" 	  and jv_tariff.customer=?  and jv_tariff.jv_type=? and jv_tariff.jv_tariff_partner_id=? and jv_tariff.voyage=? "
					+"     and (jv_tariff_port_pair.valid_from, jv_tariff_port_pair.valid_till) OVERLAPS (to_date(?,'dd-mm-yyyy')::DATE, to_date(?,'dd-mm-yyyy')::DATE)  and jv_tariff_port_pair.valid_from > to_date(?,'dd-mm-yyyy')::DATE -interval '1' day ";
			
	public static String CHECK_TARIFF_VALIDITY_BEFORE_SAVE_ONEOFF_16_11= " select to_char(valid_from,'dd/mm/yyyy') valid_from, to_char(valid_till,'dd/mm/yyyy') valid_till,get_company(customer) customer, "
			+" jv_tariff_port_pair.jv_tariff_no from jv_tariff,jv_tariff_port_pair  where "
					+"  jv_tariff_port_pair.jv_tariff_no=jv_tariff.jv_tariff_no and jv_tariff.active='Y'  "
				+" 	 and coalesce(jv_tariff_port_pair.sector,'')=? and jv_tariff_port_pair.pol=? and jv_tariff_port_pair.pod=? "
				+" 	  and jv_tariff.customer=?  and jv_tariff.jv_type=? and jv_tariff.jv_tariff_partner_id=? and coalesce(jv_tariff_port_pair.slot,'')=? and coalesce(jv_tariff_port_pair.jv_sub_slot,'')=? and jv_tariff.voyage=? "
					+"     and (jv_tariff_port_pair.valid_from, jv_tariff_port_pair.valid_till) OVERLAPS (to_date(?,'dd-mm-yyyy')::DATE, to_date(?,'dd-mm-yyyy')::DATE)  and jv_tariff_port_pair.valid_from > to_date(?,'dd-mm-yyyy')::DATE -interval '1' day ";
			
}
