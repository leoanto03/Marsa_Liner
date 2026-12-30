package com.feedertech.operations.vesselreport.cargoArrival;

public class CargoArrivalQueryUtil {

	public static final String SELECT_ACTIVE_VESSELS = "SELECT  vessel_code AS id,  vessel_code||'-'||vessel_name AS text  FROM  vessel_master "
			+ "WHERE vessel_active='Y' AND vessel_name is not null  ORDER BY  vessel_name";
	
	public static final String SELECT_ACTIVE_VESSELS_SIN_USER_OLD = "SELECT  vessel_code AS id,  vessel_code||'-'||vessel_name AS text  FROM  vessel_master "
			+ "WHERE vessel_active='Y' AND vessel_name is not null and vessel_code in (select distinct vessel_id from voyage where mktg_flag ='SIN-MKTG') ORDER BY  vessel_name";	
	public static final String SELECT_ACTIVE_VESSELS_SIN_USER=
			" SELECT  vessel_code AS id,  vessel_code||'-'||vessel_name AS text  FROM  vessel_master "
					+ " WHERE vessel_active='Y' AND vessel_name is not null and vessel_code in (select distinct vessel_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('PSA') or to_port_id in  ('PSA')) ) ORDER BY  vessel_name";
			
	public static final String SELECT_ACTIVE_VESSELS_SIN_USER_JEASON=
			" SELECT  vessel_code AS id,  vessel_code||'-'||vessel_name AS text  FROM  vessel_master "
					+ " WHERE vessel_active='Y' AND vessel_name is not null and vessel_code in (select distinct vessel_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('PSA','KRPUS','KRKAN','CNTAG','CNSHK','CNTAO','CNNGB','CNSHA','CNDCB','CNXMN') or to_port_id in  ('PSA','KRPUS','KRKAN','CNTAG','CNSHK','CNTAO','CNNGB','CNSHA','CNDCB','CNXMN')) or sector_id in ('CIX','GALEX','ADHOC (SIN)','CISC','CSC','AES','SGS','ADHOC-SPICT','CUL- ADHOC','EBS','FAS') or null_or_empty(mktg_flag,'')='SIN-MKTG') ORDER BY  vessel_name";
	
	public static final String SELECT_ACTIVE_VESSELS_MALAYSIA_USER=
			" SELECT  vessel_code AS id,  vessel_code||'-'||vessel_name AS text  FROM  vessel_master "
					+ " WHERE vessel_active='Y' AND vessel_name is not null and vessel_code in (select distinct vessel_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('MYPKL','MYPKG') or to_port_id in  ('MYPKL','MYPKG')) ) ORDER BY  vessel_name";
			
	
	public static final String SELECT_VOYAGE_BY_VESSEL_ID = "SELECT  voyage_id AS id,  voyage_id AS text  FROM  voyage  WHERE "
			+ "vessel_id=?  AND voyage_id is not null  ORDER BY voyage_id ";
	
	public static final String SELECT_VOYAGE_BY_VESSEL_ID_SIN = "SELECT  voyage_id AS id,  voyage_id AS text  FROM  voyage  WHERE "
			+ "vessel_id=?  AND voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('PSA') or to_port_id in  ('PSA')))  ORDER BY voyage_id ";
	
	public static final String SELECT_VOYAGE_BY_VESSEL_ID_MY = "SELECT  voyage_id AS id,  voyage_id AS text  FROM  voyage  WHERE "
			+ "vessel_id=?  AND voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('MYPKL','MYPKG') or to_port_id in  ('MYPKL','MYPKG')) )  ORDER BY voyage_id ";

	public static final String SELECT_PORT_BY_VOYAGE_ID = "SELECT " + "vp.port_sequence || ' - ' || vp.from_port_id AS id, "
			+ "vp.port_sequence || ' - ' || p.port_name AS text " + "FROM " + "voyage_port vp, " + "port_master p " + "WHERE "
			+ "vp.from_port_id = p.port_code " + "AND vp.voyage_id=? " + "AND vp.from_port_id is not null " + "ORDER BY vp.port_sequence asc";
	
	public static final String SELECT_USER_PORT_BY_VOYAGE_ID_OLD = "SELECT " + "vp.port_sequence || ' - ' || vp.from_port_id AS id, "
			+ "vp.port_sequence || ' - ' || p.port_name AS text " + "FROM " + "voyage_port vp, " + "port_master p " + "WHERE "
			+ "vp.from_port_id = p.port_code " + "AND vp.voyage_id=? " + "AND vp.from_port_id is not null ";
	
	public static final String SELECT_USER_PORT_BY_VOYAGE_ID = "SELECT distinct vp.port_sequence || ' - ' || vp.from_port_id AS id, "
			+ " vp.port_sequence || ' - ' || vp.from_port_id AS text, vp.port_sequence FROM booking_request_header h,booking_request_detail d, voyage_port vp "
			+ " WHERE h.voyage_no = ? AND d.book_req_id = h.book_req_id AND vp.voyage_id= h.voyage_no and (vp.from_port_id = d.pol or vp.from_port_id = d.pod) ";
	
	public static final String PORTISOCODE_BY_VOYAGE_ID =" select   STRING_AGG(chr(39)||port_code ||chr(39),  ',' ORDER BY port_code) As id,port_iso_code as text from  "+
		" (select distinct port_code,port_iso_code from voyage_port inner join port_master on port_code=from_port_id  where voyage_id=? )  "+
		" port_master GROUP BY port_iso_code ORDER BY port_iso_code  ";
	
	public static final String USER_PORTISOCODE_BY_VOYAGE_ID_OLD =" select   STRING_AGG(chr(39)||port_code ||chr(39),  ',' ORDER BY port_code) As id,port_iso_code as text from  "+
			" (select distinct port_code,port_iso_code from voyage_port inner join port_master on port_code=from_port_id  where voyage_id=? )  "+
			" port_master   ";	
	
	public static final String USER_PORTISOCODE_BY_VOYAGE_ID ="select   STRING_AGG(chr(39)||port_code ||chr(39),  ',' ORDER BY port_code) As id, t.port_iso_code as text "
			+ " from (SELECT distinct p.port_code,p.port_iso_code FROM booking_request_header h, booking_request_detail d, voyage_port vp, port_master p "
			+ " WHERE p.port_code = vp.from_port_id and h.voyage_no = ? AND d.book_req_id = h.book_req_id AND vp.voyage_id= h.voyage_no and (vp.from_port_id = d.pol or vp.from_port_id = d.pod) ";
			

	public static final String GET_ETA_ROTATION_NO = "SELECT to_char(eta,'dd/mm/yyyy') as eta,(case when ROTATION_No=' ' or ROTATION_No is null or ROTATION_No='' then '0' else ROTATION_No  end) as rotationNo "
			+ "FROM VOYAGE_PORT where VOYAGE_ID=? and FROM_PORT_ID=? and PORT_SEQUENCE=? ::integer ";
	
	public static final String GET_ETA_ROTATION_NO_PORT_ISO_CODE =" SELECT to_char(eta,'dd/mm/yyyy') as eta,(case when ROTATION_No=' ' or ROTATION_No is null or ROTATION_No='' then '0' else ROTATION_No  end) as rotationNo "+  
			" FROM VOYAGE_PORT where VOYAGE_ID= ? and FROM_PORT_ID in (?) limit 1  " ;
	
	public static final String GET_VOYAGE_WITHDIR = "select distinct v.VOYAGE_ID|| case when LEG_DEC='.' or LEG_DEC='01' then '' else upper (substr(trim(sp.LEG_DEC),0,1))end  AS VOYAGE from sector_master sm , sector_port sp , voyage v where sm.SECTOR_CODE=sp.SECTOR_ID and v.SECTOR_ID=sm.SECTOR_CODE and v.VOYAGE_ID=? and sp.PORT_ID=?";

	public final static String vesselName = "select vessel_name from vessel_master  where vessel_code = ? ";

	public final static String portName = "select port_name from port_master where port_code = ?";

	public final static String seccompanycode = "select s.sec_company_code  from voyage v,sector_master s,company_master c "
			+ "where v.SECTOR_ID=s.SECTOR_CODE and c.COMPANY_CODE=s.SEC_COMPANY_CODE and v.VOYAGE_ID= ? ";

	public final static String countloading = "select count(*) from booking_request_header hdr , booking_request_detail dtl where hdr.BOOK_REQ_ID=dtl.BOOK_REQ_ID "
			+ "and hdr.VOYAGE_NO= ? and dtl.pod=?";

	public final static String getReportData = " SELECT D.BOOK_DTL_ID as book_dtl_id,mlo_name as mlo ,mlo_short_name mloShortName,to_char(h.CREATED_DATE,'dd/mm/yyyy') book_req_dt,D.POL as pol,L.FPOD as fpod,l.remarks as remarks, "
			+ " D.M20 as M20,D.D20 as D20,D.OOG20 as OOG20,D.R20 AS R20,D.RI20 AS RI20,D.M40 AS M40,D.D40 AS D40,D.OOG40 AS OOG40,D.R40 AS R40,D.RI40 AS RI40,"
			+ " D.M45 AS M45,D.D45 AS D45,sum(D.M20+D.D20+D.R20+D.OOG20+D.RI20 ) AS SUM20 ,SUM(D.M40+D.D40+D.R40+D.OOG40+D.RI40+D.M45+D.D45) AS SUM40,"
			+ " SUM(D.M45+D.D45) AS SUM45 ,sum(D.M20+D.D20+D.R20+D.OOG20+D.RI20 )+SUM(D.M40+D.D40+D.R40+D.OOG40+D.RI40+D.M45+D.D45)*2 as teus,MLO_BOOKING_EMAIL as mloemail,get_company(l.SLOT_CODE) slot,get_company(l.SUBSLOT) subSlot"
			+ " FROM BOOKING_REQUEST_Header H , BOOKING_REQUEST_DeTaiL D,LOADING_summary L,mlo_master WHERE H.BOOK_REQ_ID=D.BOOK_REQ_ID and D.SLOT='BA1000'"
			+ " AND L.BOOK_DTL_ID=D.BOOK_DTL_ID and D.mlo=mlo_code AND H.VOYAGE_NO= ? AND D.POD =?"
			+ " group by D.BOOK_DTL_ID,mlo_name,D.POL,L.FPOD ,l.remarks,D.M20,D.D20,D.OOG20,D.R20,D.RI20,D.M40,D.D40,D.OOG40,D.R40,D.RI40,D.M45,D.D45,MLO_BOOKING_EMAIL,l.SLOT_CODE,l.SUBSLOT ,h.CREATED_DATE,mlo_short_name order by CASE L.FPOD WHEN 'AEJE1' THEN 1 when 'AEJE2' THEN 2 when 'AEJE3' THEN 3 else 4 END ASC, L.FPOD DESC,D.POL";

	public final static String getReportDataxl = " SELECT D.BOOK_DTL_ID as book_dtl_id,mlo_name as mlo ,D.POL as pol,L.FPOD as fpod,l.remarks as remarks, "
			+ " D.M20 as M20,D.D20 as D20,D.OOG20 as OOG20,D.R20 AS R20,D.RI20 AS RI20,D.M40 AS M40,D.D40 AS D40,D.OOG40 AS OOG40,D.R40 AS R40,D.RI40 AS RI40,"
			+ " D.M45 AS M45,D.D45 AS D45,sum(D.M20+D.D20+D.R20+D.OOG20+D.RI20 ) AS SUM20 ,SUM(D.M40+D.D40+D.R40+D.OOG40+D.RI40+D.M45+D.D45) AS SUM40,"
			+ " SUM(D.M45+D.D45) AS SUM45 ,sum(D.M20+D.D20+D.R20+D.OOG20+D.RI20 )+SUM(D.M40+D.D40+D.R40+D.OOG40+D.RI40+D.M45+D.D45)*2 as teus,get_company(l.SLOT_CODE) slot,get_company(l.SUBSLOT) subSlot"
			+ " FROM BOOKING_REQUEST_Header H , BOOKING_REQUEST_DeTaiL D,LOADING_summary L,mlo_master WHERE H.BOOK_REQ_ID=D.BOOK_REQ_ID and D.SLOT='BA1000'"
			+ " AND L.BOOK_DTL_ID=D.BOOK_DTL_ID and D.mlo=mlo_code AND D.BOOK_DTL_ID =? "
			+ " group by D.BOOK_DTL_ID,mlo_name,D.POL,L.FPOD ,l.remarks,D.M20,D.D20,D.OOG20,D.R20,D.RI20,D.M40,D.D40,D.OOG40,D.R40,D.RI40,D.M45,D.D45,l.SLOT_CODE,l.SUBSLOT ";

	public final static String mloName = "select mlo_name from mlo_master where mlo_code= ?";

	public final static String mloloadingdate = " SELECT DTL.BOOK_DTL_ID as book_dtl_id,to_char(HDR.BOOK_REQ_DT,'mm/dd/yyyy') as book_req_dt,HDR.VOYAGE_NO as voyage,DTL.MLO as mlo, "
			+ " SIMPORTNAME(DTL.POL) as pol, SIMPORTNAME(DTL.POD) as pod ,DTL.FPOD as fpod,l.REMARKS as remarks FROM BOOKING_REQUEST_HeaDeR HDR, BOOKING_REQUEST_DeTaiL DTL,loading_summary l "
			+ " WHERE dtl.BOOK_REQ_ID=HDR.BOOK_REQ_ID AND dtl.BOOK_DTL_ID=l.BOOK_DTL_ID AND DTL.BOOK_DTL_ID=? AND HDR.VOYAGE_NO=? ";

	public final static String mloaddress = "select mlo_code, mlo_name, mlo_address,"
			+ " mlo_address1, MLO_BOOKING_EMAIL, mlo_short_name from mlo_master " + "where mlo_code = ? ";

	public final static String getemailBank = " select ARR_NOTICE_EMAIL from EMAIL_BANK_SIN where ARR_NOTICE_EMAIL is not null and MLO_CODE= ? and pod =? ";

	public final static String slotmsgquery = " SELECT 	slot_msg_dtl_id as slot_dtl_id,vessel_name as vessel,VOYAGE_NO as voyageId,mlo_name as mlo,POL as pol,POD as pod,SAILING_DT as sailingDt,"
			+ " CONTAINER_NO as containerNO,SLOT_SIZE as slotsize,STOWAGE as stowage,WEIGHT as weight,CONTR_TYPE as contrType,IMCO as imco,REFER as refer,remarks as remarks FROM INV_Container_dtls where "
			+ "  voyage_no= ? and pol= ? and pod= ? and mlo_name = ? ";

}
