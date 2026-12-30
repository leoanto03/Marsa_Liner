package com.feedertech.commercial.bunkerRate;

public class BunkerRateQueryUtil {

	public static final String GETBUNKERRATELISTOLD = "with grp as (select distinct REQUEST_NO as bunkerRequestNo,simvesselname(VESSEL_ID) vesselName, max(q.created_dt) createdt from bunker_quotation q,bunker_request r WHERE request_no= "
			+ " request_id and STATUS is null and request_id not in (select request_no from bunker_quotation where status is not null ) group by REQUEST_NO, simvesselname(VESSEL_ID)) select (ROW_NUMBER () OVER (ORDER BY createdt))-1 as rowNo,* from grp "
			+ " ORDER BY createdt, bunkerRequestNo ASC";

	public static final String GETBUNKERRATELIST = "  with grp as (  "
			+ " select distinct REQUEST_NO as bunkerRequestNo,simvesselname(VESSEL_ID) vesselName, max(q.created_dt) createdt, "
			+ " STRING_AGG(DISTINCT CONCAT(bt.bunker_description, ' - ',CAST(ROUND(brd.quantity, 2) AS DECIMAL(10,2))), ', ') AS fuelQty, CONCAT(pm.port_desc,' (',r.place_of_supply,')') as portName "
			+ " from bunker_quotation q  "
			+ " inner join bunker_request r on q.request_no=r.request_id "
			+ " left join bunker_request_dtl brd on r.request_id=brd.request_id and brd.quantity>0 "
			+ " left join bunker_type bt on bt.bunker_id=brd.bunker_type_id "
			+ " inner join port_master pm on pm.port_code= r.place_of_supply "
			+ " WHERE  STATUS is null and r.request_id not in (select request_no from bunker_quotation where status is not null ) group by REQUEST_NO, simvesselname(VESSEL_ID),r.place_of_supply,pm.port_desc "
			+ " )  "
			+ " select (ROW_NUMBER () OVER (ORDER BY createdt))-1 as rowNo,* from grp  "
			+ "ORDER BY createdt, bunkerRequestNo ASC ";

	public static final String GETBUNKERRATELIST_OLD = " select BUNKER_QUOT_ID as quotationId,(select vendor_name from vendor_master where vendor_code=SUPPLIER_ID )  as supplierName , to_char(BUNKER_QUOT_DT,'dd/mm/yyyy')  as qdate,q.REQUEST_NO as bunkerRequestNo, "+
 " (select RATE_LOCAL_CUR from bunker_quotation_dtl where BUNKER_TYPE_ID='BT001' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID) as fuelOil,"
 + " (select RATE_LOCAL_CUR from bunker_quotation_dtl where BUNKER_TYPE_ID='BT012' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID) as fuelOilLs, "
 + " (select RATE_LOCAL_CUR from bunker_quotation_dtl where BUNKER_TYPE_ID='BT019' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID) as fuelOilUls, "
 + " (select RATE_LOCAL_CUR from bunker_quotation_dtl where BUNKER_TYPE_ID='BT002' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID) as gasOil,"
 + " (select RATE_LOCAL_CUR from bunker_quotation_dtl where BUNKER_TYPE_ID='BT010' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID) as lsMgo, "+
			" (select RATE_LOCAL_CUR from bunker_quotation_dtl where BUNKER_TYPE_ID='BT004' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID) as miscellaneous , q.REMARKS as remarks, q.APPROVED_BY as approvedBy,COALESCE(draft_status,'')  as approveStatus,"+
			" COALESCE(status,'') as confirmApproveStatus,simvesselname(VESSEL_ID) vesselName from bunker_quotation q,bunker_request r "+
			" WHERE request_no=request_id and STATUS is null and request_id not in (select request_no from bunker_quotation where status is not null) ORDER BY BUNKER_QUOT_ID ASC ";
	
//	public static final String GETBUNKERRATELIST_SUB = " select BUNKER_QUOT_ID as quotationId,(select vendor_name from vendor_master where vendor_code=SUPPLIER_ID )  as supplierName , to_char(BUNKER_QUOT_DT,'dd/mm/yyyy')  as qdate, (select RATE_LOCAL_CUR from bunker_quotation_dtl where BUNKER_TYPE_ID='BT001' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID) as fuelOil, (select RATE_LOCAL_CUR from bunker_quotation_dtl where BUNKER_TYPE_ID='BT012' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID) as fuelOilLs, (select RATE_LOCAL_CUR from bunker_quotation_dtl where BUNKER_TYPE_ID='BT002' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID) as gasOil, (select RATE_LOCAL_CUR from bunker_quotation_dtl where BUNKER_TYPE_ID='BT010' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID) as lsMgo, (select RATE_LOCAL_CUR from bunker_quotation_dtl where BUNKER_TYPE_ID='BT004' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID) as miscellaneous, (select sum(RATE_LOCAL_CUR) from bunker_quotation_dtl where BUNKER_TYPE_ID in ('BT005','BT006','BT015') and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID) as totalbarging, q.APPROVED_BY as approvedBy,COALESCE(draft_status,'')  as approveStatus, COALESCE(status,'') as confirmApproveStatus from bunker_quotation q,bunker_request r WHERE REQUEST_NO=? and request_no=request_id and STATUS is null and request_id not in (select request_no from bunker_quotation where status is not null) ORDER BY BUNKER_QUOT_ID ASC  ";
	
	public static final String GETBUNKERRATELIST_SUB ="SELECT q.BUNKER_QUOT_ID AS quotationId, (SELECT vendor_name FROM vendor_master WHERE vendor_code = q.SUPPLIER_ID) AS supplierName, "
			+ " TO_CHAR(q.BUNKER_QUOT_DT, 'DD/MM/YYYY') AS qdate, SUM(DISTINCT CASE WHEN bqd.BUNKER_TYPE_ID = 'BT001' THEN bqd.RATE_LOCAL_CUR ELSE 0 END) AS fuelOil,"
			+ " SUM(DISTINCT CASE WHEN bqd.BUNKER_TYPE_ID = 'BT012' THEN bqd.RATE_LOCAL_CUR ELSE 0 END) AS fuelOilLs, "
			+ " SUM(DISTINCT CASE WHEN bqd.BUNKER_TYPE_ID = 'BT019' THEN bqd.RATE_LOCAL_CUR ELSE 0 END) AS fuelOilUls, "
			+ " SUM(DISTINCT CASE WHEN bqd.BUNKER_TYPE_ID = 'BT002' THEN bqd.RATE_LOCAL_CUR ELSE 0 END) AS gasOil, "
			+ " SUM(DISTINCT CASE WHEN bqd.BUNKER_TYPE_ID = 'BT010' THEN bqd.RATE_LOCAL_CUR ELSE 0 END) AS lsMgo,"
			+ " SUM(DISTINCT CASE WHEN bqd.BUNKER_TYPE_ID = 'BT004' THEN bqd.RATE_LOCAL_CUR ELSE 0 END) AS miscellaneous,"
			+ " SUM(DISTINCT CASE WHEN bqd.BUNKER_TYPE_ID IN ('BT005', 'BT006', 'BT015') THEN bqd.RATE_LOCAL_CUR ELSE 0 END) AS totalBarging, "
			+ " SUM(DISTINCT CASE WHEN bqd.BUNKER_TYPE_ID IN ('BT001', 'BT012', 'BT002', 'BT010', 'BT019') THEN bqd.RATE_LOCAL_CUR ELSE 0 END) AS totalRate, "
			+ " SUM(DISTINCT CASE WHEN brd.BUNKER_TYPE_ID IN ('BT001', 'BT012', 'BT002', 'BT010', 'BT019') THEN brd.quantity ELSE 0 END) AS totalQty, "
			+ " SUM(DISTINCT (CASE WHEN brd.BUNKER_TYPE_ID = bqd.BUNKER_TYPE_ID THEN brd.quantity * bqd.RATE_LOCAL_CUR ELSE 0 END)) + SUM(DISTINCT CASE WHEN bqd.BUNKER_TYPE_ID IN ('BT005', 'BT006', 'BT015') THEN bqd.RATE_LOCAL_CUR ELSE 0 END) + SUM(DISTINCT CASE WHEN bqd.BUNKER_TYPE_ID = 'BT004' THEN bqd.RATE_LOCAL_CUR ELSE 0 END) AS totalBunkerAmount, "
			+ " q.APPROVED_BY AS approvedBy, COALESCE(q.draft_status, '') AS approveStatus,"
			+ " COALESCE(q.status, '') AS confirmApproveStatus "
			+ " FROM bunker_quotation q JOIN bunker_request r ON q.request_no = r.request_id "
			+ " LEFT JOIN bunker_quotation_dtl bqd ON bqd.SUPPLIER_QUOT_ID = q.BUNKER_QUOT_ID "
			+ " LEFT JOIN bunker_request_dtl brd ON brd.request_id = r.request_id AND brd.BUNKER_TYPE_ID = bqd.BUNKER_TYPE_ID WHERE q.request_no = ? "
			+ " AND q.STATUS IS NULL AND q.request_no NOT IN (SELECT request_no FROM bunker_quotation WHERE status IS NOT NULL) "
			+ " GROUP BY q.BUNKER_QUOT_ID, q.SUPPLIER_ID, q.BUNKER_QUOT_DT, q.APPROVED_BY, q.draft_status, q.status ORDER BY q.BUNKER_QUOT_ID ASC ";
			
	
	public static final String GETSUPPLIERLIST = "select vendor_code as id,vendor_name as text from vendor_master WHERE BUNKER_SUPPLIER='Y' ORDER BY VENDOR_NAME";

	public static String INSERT_FILES="insert into bunkerquote_files(bunker_code,file_name,file_path) values(?,?,?)";


	/*
	 * public static final String GETBUNKERREQUESTLIST =
	 * "select request_id as id,request_id as text  from bunker_request " +
	 * "WHERE Request_Id NOT IN (select request_no from Bunker_Quotation where status='Approved') "
	 * + " order by request_id desc ";
	 */

//	public static final String GETBUNKERREQUESTLIST = "select request_id as id,request_id as text from ( "
//			+ " select request_id  from bunker_request WHERE Request_Id NOT IN (select request_no from Bunker_Quotation where status='Approved') and Request_Id NOT IN (select distinct request_id from BunkerRequestApproval_mail)  "
//			+ " union all  "
//			+ " select distinct br.request_id as request_id  from BunkerRequestApproval_mail b inner join bunker_request br on b.request_id=br.request_id and APPROVE_MAIL is not null "
//			+ " and br.Request_Id NOT IN (select request_no from Bunker_Quotation where status='Approved') ) t " + " order by request_id desc ";
	
	public static final String GETBUNKERREQUESTLIST = "select request_id as id,request_id as text from ( \r\n" + 
			"			 select distinct br.request_id as request_id  from bunker_request br where APPROVE_MAIL is not null \r\n" + 
			"			 and br.Request_Id NOT IN (select request_no from Bunker_Quotation where status='Approved') ) t   order by request_id desc ";

	public static final String THIRDPARTYBUNKQUOTATION_ID = //"SELECT CASE WHEN MAX(bunker_quot_id) IS NULL THEN 'SQT00001'  ELSE rpad(to_char(rPAD('SQT',3)),3)||  lpad(to_char(MAX(TO_NUMBER(SUBSTR(bunker_quot_id,4))+1)),5,'0') END   FROM bunker_quotation";

			" SELECT CASE WHEN MAX(bunker_quot_id) IS NULL THEN 'SQT00001' ELSE rpad(MAX(bunker_quot_id),'4','SQT')|| lpad(cast(cast((SUBSTRING(MAX(bunker_quot_id),5)) as int)+1 as text),4,'0') END AS bunker_quot_id  FROM bunker_quotation  ";
			
	public static final String BUNKQUOTATION_ID = //"SELECT CASE WHEN MAX(bunker_quot_id) IS NULL THEN 'SQ00001' ELSE rpad(to_char(rPAD('SQ',2)),2)||lpad(to_char(MAX(TO_NUMBER(SUBSTR(bunker_quot_id,4))+1)),5,'0') END FROM bunker_quotation";

			" SELECT CASE WHEN MAX(bunker_quot_id) IS NULL THEN 'SQ00001' ELSE rpad(MAX(bunker_quot_id),'3','SQ')||lpad(cast(cast((SUBSTRING(MAX(bunker_quot_id),4)) as int)+1 as text),4,'0') END AS bunker_quot_id   FROM bunker_quotation  where bunker_quot_id like 'SQ%' and bunker_quot_id NOT ILIKE  '%SQT%'" ;
			
	public static final String ADDBUNKERQUOTATION = "insert into bunker_quotation(supplier_id,bunker_quot_id,bunker_quot_dt,request_no,currency_rate ,remarks,created_by,company_wise,attachment,created_dt,draft_status,multiple_quotation) values (?,?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,now(),?,?)";

	public static final String CHECKBUNKERQUOTATION_DTL_EXIST = "select count(*) from Bunker_Quotation_Dtl where SUPPLIER_QUOT_ID=? and BUNKER_TYPE_ID=? and REQUEST_NO=?";

	public static final String ADDBUNKERQUOTATION_DTL1 = "insert into Bunker_Quotation_Dtl (SUPPLIER_QUOT_ID,BUNKER_TYPE_ID,RATE_LOCAL_CUR,RATE_USD,ACTIVE,REQUEST_NO,BARGING_TYPE) values (?,?,?,?,?,?,?)";
	public static final String ADDBUNKERQUOTATION_DTL ="insert into Bunker_Quotation_Dtl (SUPPLIER_QUOT_ID,BUNKER_TYPE_ID,RATE_LOCAL_CUR,RATE_USD,ACTIVE,REQUEST_NO,BARGING_TYPE,DISCOUNT_PCT,DISCOUNT_AMT,TOTAL_AMT,GNDTOT_AMT,ATTACHMENT)"
			+ "values (?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String SUPPLIERNAMELIST = "select VENDOR_CODE,VENDOR_CURR_CODE,VENDOR_EXG_RATE  from vendor_master where VENDOR_CODE=?";

	public static final String DELTEBUNKERQUOTATIONHDR = "delete from bunker_quotation where bunker_quot_id= ? ";

	public static final String DELTEBUNKERQUOTATIONDTL = "delete from Bunker_Quotation_Dtl where SUPPLIER_QUOT_ID= ? ";

	public static final String GETSELECTEDQUOTATIONID = " select BUNKER_QUOT_ID as quotationId,SUPPLIER_ID  as supplierName, to_char(BUNKER_QUOT_DT,'dd/mm/yyyy')  as qdate, "
			+ "  REQUEST_NO as bunkerRequestNo, (currency_rate)  :: text  as currencyRate, attachment as attachment,vessel_id,simvesselname(vessel_id) as vesselName,voyage_id, "
			+ "  (select COALESCE(RATE_LOCAL_CUR,'0') :: text RATE_LOCAL_CUR from bunker_quotation_dtl where BUNKER_TYPE_ID='BT001' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID) as fuelOil,"
			+ "  (select COALESCE(RATE_LOCAL_CUR,'0'):: text RATE_LOCAL_CUR from bunker_quotation_dtl where BUNKER_TYPE_ID='BT002' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID) as gasOil,"
			+ "  (select COALESCE(RATE_LOCAL_CUR,'0') :: text RATE_LOCAL_CUR from bunker_quotation_dtl where BUNKER_TYPE_ID='BT004' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID) as miscellaneous, "
			+ "  (select COALESCE(RATE_LOCAL_CUR,'0') :: text  RATE_LOCAL_CUR from bunker_quotation_dtl where BUNKER_TYPE_ID='BT005' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID) as fo_barging,"
			+ "  (select COALESCE(BARGING_TYPE,'0') :: text  BARGING_TYPE from bunker_quotation_dtl where BUNKER_TYPE_ID='BT005' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID) as fo_radio, "
			+ "  (select COALESCE(RATE_LOCAL_CUR,'0')  :: text RATE_LOCAL_CUR from bunker_quotation_dtl where BUNKER_TYPE_ID='BT006' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID) as go_barging,"
			+ "  (select COALESCE(BARGING_TYPE,'0')  :: text  BARGING_TYPE from bunker_quotation_dtl where BUNKER_TYPE_ID='BT006' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID) as go_radio,"
			+ " (select COALESCE(RATE_LOCAL_CUR,'0') :: text  RATE_LOCAL_CUR from bunker_quotation_dtl where BUNKER_TYPE_ID='BT015' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID) as bargin_fee, "
			+ "   (select COALESCE(QUANTITY,'0') :: text  from Bunker_Request_dtl where BUNKER_TYPE_ID='BT001' and REQUEST_ID=Breq.Request_Id) as fuelQty , "
			+ "   (select COALESCE(QUANTITY,'0') :: text  from Bunker_Request_dtl where BUNKER_TYPE_ID='BT002' and REQUEST_ID=Breq.Request_Id) as gasQty ,"
			+ "   (select COALESCE(QUANTITY,'0') :: text  from Bunker_Request_dtl where BUNKER_TYPE_ID='BT004' and REQUEST_ID=Breq.Request_Id)  as miscellaneousQty ,"
			+ "   BQ.REMARKS as remarks,Breq.place_of_supply,BQ.draft_status, to_char(Breq.Reqd_Dt,'DD/MM/YYYY') as supplyDate, "
			+ "   to_char(Breq.Requiredatetwo,'DD/MM/YYYY') as supplyToDate, BQ.COMPANY_WISE as companyCode,"
			+ " (select COALESCE(QUANTITY,'0') :: text  from Bunker_Request_dtl where BUNKER_TYPE_ID='BT010' and REQUEST_ID=Breq.Request_Id) lsMgoRate,"
			+ " (select COALESCE(QUANTITY,'0') :: text  from Bunker_Request_dtl where BUNKER_TYPE_ID='BT011' and REQUEST_ID=Breq.Request_Id) fuelOilHsRate,"
			+ " (select COALESCE(QUANTITY,'0') :: text  from Bunker_Request_dtl where BUNKER_TYPE_ID='BT012' and REQUEST_ID=Breq.Request_Id) fuelOilVlsRate,"
			+ " (select COALESCE(QUANTITY,'0') :: text  from Bunker_Request_dtl where BUNKER_TYPE_ID='BT019' and REQUEST_ID=Breq.Request_Id) fuelOilUlsRate,"
			+ " (select COALESCE(RATE_LOCAL_CUR,'0') :: text RATE_LOCAL_CUR from bunker_quotation_dtl where BUNKER_TYPE_ID='BT010' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID) lsMgo ,"
			+ " (select COALESCE(RATE_LOCAL_CUR,'0') :: text RATE_LOCAL_CUR from bunker_quotation_dtl where BUNKER_TYPE_ID='BT011' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID) fuelOilHs ,"
			+ " (select COALESCE(RATE_LOCAL_CUR,'0') :: text RATE_LOCAL_CUR from bunker_quotation_dtl where BUNKER_TYPE_ID='BT012' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID) fuelOilVls, "
			+ " (select COALESCE(RATE_LOCAL_CUR,'0') :: text RATE_LOCAL_CUR from bunker_quotation_dtl where BUNKER_TYPE_ID='BT019' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID) fuelOilUls, (SELECT COALESCE(discount_pct,'0')::text FROM bunker_quotation_dtl \r\n" + 
			"        WHERE SUPPLIER_QUOT_ID=BUNKER_QUOT_ID LIMIT 1) AS discount_pct,\r\n" + 
			"\r\n" + 
			"    (SELECT COALESCE(discount_amt,'0')::text FROM bunker_quotation_dtl \r\n" + 
			"        WHERE SUPPLIER_QUOT_ID=BUNKER_QUOT_ID LIMIT 1) AS discount_amt,\r\n" + 
			"    (SELECT COALESCE(total_amt,'0')::text FROM bunker_quotation_dtl \r\n" + 
			"        WHERE SUPPLIER_QUOT_ID=BUNKER_QUOT_ID LIMIT 1) AS total_amt,\r\n" + 
			"    (SELECT COALESCE(GNDTOT_AMT,'0')::text FROM bunker_quotation_dtl \r\n" + 
			"        WHERE SUPPLIER_QUOT_ID=BUNKER_QUOT_ID LIMIT 1) AS GNDTOT_AMT,\r\n" + 
			"\r\n" + 
			"    (SELECT attachment FROM bunker_quotation_dtl \r\n" + 
			"        WHERE SUPPLIER_QUOT_ID=BUNKER_QUOT_ID LIMIT 1) AS attachment1  "
			+ " from bunker_quotation BQ  left join Bunker_Request breq on Breq.Request_Id = BQ.Request_No WHERE BUNKER_QUOT_ID= ?";

	/*public static final String GETSELECTEDQUOTATIONID = "select BUNKER_QUOT_ID as quotationId,SUPPLIER_ID  as supplierName, "
			+ "to_char(BUNKER_QUOT_DT,'dd/mm/yyyy')  as qdate,REQUEST_NO as bunkerRequestNo, "
			+ "to_char(currency_rate) as currencyRate, attachment as attachment, "
			+ "to_char((select RATE_LOCAL_CUR from bunker_quotation_dtl where BUNKER_TYPE_ID='BT001' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID)) as fuelOil, "
			+ "to_char((select RATE_LOCAL_CUR from bunker_quotation_dtl where BUNKER_TYPE_ID='BT002' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID)) as gasOil, "
			+ "to_char((select RATE_LOCAL_CUR from bunker_quotation_dtl where BUNKER_TYPE_ID='BT004' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID)) as miscellaneous, "
			+ "to_char((select RATE_LOCAL_CUR from bunker_quotation_dtl where BUNKER_TYPE_ID='BT005' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID)) as fo_barging, "
			+ "to_char((select BARGING_TYPE from bunker_quotation_dtl where BUNKER_TYPE_ID='BT005' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID)) as fo_radio, "
			+ "to_char((select RATE_LOCAL_CUR from bunker_quotation_dtl where BUNKER_TYPE_ID='BT006' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID)) as go_barging, "
			+ "to_char((select BARGING_TYPE from bunker_quotation_dtl where BUNKER_TYPE_ID='BT006' and SUPPLIER_QUOT_ID=BUNKER_QUOT_ID)) as go_radio, "
			+ " COALESCE(to_char((select QUANTITY from Bunker_Request_dtl where BUNKER_TYPE_ID='BT001' and REQUEST_ID=Breq.Request_Id)),'0') as fuelQty , "
			+ " COALESCE(to_char((select QUANTITY from Bunker_Request_dtl where BUNKER_TYPE_ID='BT002' and REQUEST_ID=Breq.Request_Id)),'0') as gasQty ,"
			+ " COALESCE(to_char((select QUANTITY from Bunker_Request_dtl where BUNKER_TYPE_ID='BT004' and REQUEST_ID=Breq.Request_Id)),'0') as miscellaneousQty ,"
			+ "BQ.REMARKS as remarks,Breq.place_of_supply,BQ.draft_status, TO_CHAR(Breq.Reqd_Dt,'DD/MM/YYYY') as supplyDate, TO_CHAR(Breq.Requiredatetwo,'DD/MM/YYYY') as supplyToDate, "
			+ "BQ.COMPANY_WISE as companyCode " + "from bunker_quotation BQ " + "left join Bunker_Request breq on Breq.Request_Id = BQ.Request_No "
			+ "WHERE BUNKER_QUOT_ID=?";*/

	public static final String DraftUpdatePO = " update po_bunker_suplied set supplied_dt=to_date(?,'dd/mm/yyyy'),supply_date_to=to_date(?,'dd/mm/yyyy') where request_no = ? ";
	
	public static final String countCheck = "select count(*) from bunker_quotation_dtl where BUNKER_TYPE_ID=? and SUPPLIER_QUOT_ID=?";
	
	public static final String countCheckPo = " select count(*) from po_bunker_supplied where request_no = ? ";

	public static final String UPDATEBUNKERQUOTATION = "update bunker_quotation set supplier_id=?,bunker_quot_dt=to_date(?,'dd/mm/yyyy'),request_no=?,currency_rate=?,remarks=?,modified_by=?,attachment=?,modified_date=now(), draft_status=? where bunker_quot_id=?";
	
	public static final String UPDATEBUNKERQUOTATION1 = "update bunker_quotation set supplier_id=?,bunker_quot_dt=to_date(?,'dd/mm/yyyy'),request_no=?,currency_rate=?,remarks=?,modified_by=?,attachment=?,modified_date=now(), draft_status=?,company_wise=? where bunker_quot_id=?";

	public static final String DraftUpdateBunkerQuote= "   update bunker_quotation set supplier_id = ?,bunker_quot_dt=to_date(?,'dd/mm/yyyy'), currency_rate =? ,remarks= ?,approve_port= ?, supply_dt= to_date(?,'dd/mm/yyyy') ,company_wise= ?,supply_date_to=to_date(?,'dd/mm/yyyy'),draft_status =?,modified_by =?,modified_date=now()  where bunker_quot_id = ? ";
	
	public static final String DraftUpdateBunkerReq = " update bunker_request set voyage_id= ?,reqd_dt=to_date(?,'dd/mm/yyyy') , requiredatetwo=to_date(?,'dd/mm/yyyy') where request_id = ? ";
	
	public static final String UPDATEBUNKERQUOTATION_DTL = "update Bunker_Quotation_Dtl set RATE_LOCAL_CUR=?,RATE_USD=?,ACTIVE=?,REQUEST_NO=?,BARGING_TYPE=?,discount_pct=?,discount_amt=?,total_amt=?,GNDTOT_AMT=?,attachment=? where BUNKER_TYPE_ID=? and SUPPLIER_QUOT_ID=?";

	public static final String DraftUPDATEBUNKERQUOTATION_DTL = "update Bunker_Quotation_Dtl set RATE_LOCAL_CUR=?,RATE_USD=?,ACTIVE=?,BARGING_TYPE=? where BUNKER_TYPE_ID=? and SUPPLIER_QUOT_ID=?";
	
	public static final String countFuelCheck = "select count(*) from bunker_request_dtl where BUNKER_TYPE_ID in('BT001','BT011','BT012','BT009','BT019') and REQUEST_ID=?";

	public static final String countGasCheck = "select count(*) from bunker_request_dtl where BUNKER_TYPE_ID in('BT002','BT010') and REQUEST_ID=?";

	public static final String fuelQuantity = "select quantity from bunker_request_dtl where BUNKER_TYPE_ID in('BT001','BT011','BT012','BT019') and REQUEST_ID = ?";

	public static final String gasQuantity = "select quantity from bunker_request_dtl where BUNKER_TYPE_ID in('BT002','BT010')  and REQUEST_ID = ?";

	public static final String getPolList = "select port_code as id, port_name as text from port_master order by port_name asc";

	public static final String getSurveyorList = "select manage_id as id, m_name as text from manage_surveyor order by m_name asc";

	public static final String approveBunkerRate = "update bunker_quotation set APPROVE_PORT=?,supply_dt=?,SUPPLY_DATE_TO=?, company_wise=?, draft_status=? where bunker_quot_id = ? ";

	public static final String finalapproveBunkerRate = "update bunker_quotation set approved_by = ?, approved_dt = now(),status = ? where bunker_quot_id = ?";

	public static final String approveBunkerRateDtl = "update bunker_quotation_dtl set active= ? where supplier_quot_id= ? and bunker_type_id=?";

	public static final String genThirdBunkerConfirmId ="SELECT CASE WHEN (select count(*) "
			+ "from po_bunker_supplied where purchase_ref_no like 'GBCT%' and "
			+ "SUBSTRING(purchase_ref_no,4,1)='T')=0 THEN 'GBCT00001'  ELSE 'GBCT' || "
			+ "lpad(cast(max(cast(SUBSTRING(purchase_ref_no,5)  as int)+1) as text),5,'0') END "
			+ "AS bun_ref_no FROM po_bunker_supplied where purchase_ref_no like 'GBCT%' and "
			+ "SUBSTRING(purchase_ref_no,4,1)='T'";
			/*"SELECT CASE WHEN MAX(purchase_ref_no) IS NULL THEN 'GBCT00001' "
			+ "ELSE 'GBCT' || lpad(cast(cast((SUBSTRING(MAX(purchase_ref_no),4)) "
			+ "as int)+1 as text),5,'0') END AS bun_ref_no FROM po_bunker_supplied where purchase_ref_no like 'GBC%'";*/
			/* "SELECT CASE WHEN MAX(bun_ref_no) IS NULL THEN 'BCT00001' ELSE rpad(to_char(rPAD('BCT',3)),3)||"
			+ " lpad(to_char(MAX(TO_NUMBER(SUBSTR(bun_ref_no,4))+1)),5,'0') END FROM bunkerconfirm_approve"; */
		//	" SELECT CASE WHEN MAX(bun_ref_no) IS NULL THEN 'BCT00001'  ELSE rpad(MAX(bun_ref_no),'4','BCT')||  lpad(cast(cast((SUBSTRING(MAX(bun_ref_no),4)) as int)+1 as text),4,'0') END AS bun_ref_no   FROM bunkerconfirm_approve " ;
   //" select  replace('TBC'||to_char(max(right(purchase_ref_no,5)::int)+1,'BC00000'),' ','') as bun_ref_no from po_bunker_supplied where purchase_ref_no not like 'BCT%' ";
	public static final String genBunkerConfirmId =/* "SELECT CASE WHEN MAX(bun_ref_no) IS NULL THEN 'BC00001' ELSE rpad(to_char(rPAD('BC',2)),2)||"
			+ " lpad(to_char(MAX(TO_NUMBER(SUBSTR(bun_ref_no,4))+1)),5,'0') END FROM bunkerconfirm_approve";*/
			
			"  SELECT CASE WHEN MAX(bun_ref_no) IS NULL THEN 'BCT00001'  ELSE rpad(MAX(bun_ref_no),'3','BC')|| lpad(cast(cast((SUBSTRING(MAX(bun_ref_no),4)) as int)+1 as text),4,'0') END AS bun_ref_no   FROM bunkerconfirm_approve where bun_ref_no like 'BC%' and bun_ref_no NOT LIKE  '%BCT%' ";


	public static final String genDubaiBunkerConfirmId = "  SELECT "
			+ "    'GBC' || LPAD( "
			+ "        COALESCE(MAX(RIGHT(purchase_ref_no, 5)::INT) + 1, 1)::TEXT, "
			+ "        5, "
			+ "        '0' "
			+ "    ) AS bun_ref_no "
			+ " FROM po_bunker_supplied "
			+ " WHERE purchase_ref_no NOT LIKE 'BCT%'; ";
	
	public static final String genSingBunkerConfirmId =
"select  replace('SBC'||to_char(max(right(purchase_ref_no,5)::int)+1,'BC00000'),' ','') as bun_ref_no from po_bunker_supplied where purchase_ref_no not like 'BCT%'";



	public static final String genMalaysiaBunkerConfirmId =
			" select  replace('MBC'||to_char(max(right(purchase_ref_no,5)::int)+1,'BC00000'),' ','') as bun_ref_no from "
			+ " po_bunker_supplied where purchase_ref_no not like 'BCT%'" ;

	public static final String getVoyageFlag =" with a as "+
			 " ( "+
			 " select voyage_id as voyage ,third_party from voyage union select 'TP_VOYAGE' as voyage ,'T' as third_party union select 'ADHOC' as voyage ,'T' as third_party  "+
			 " union select 'REPOSITION' as voyage , 'T' as third_party  union select 'OWN_VOYAGE' as voyage , 'OWN_VOYAGE' as third_party  "+
			 " ) select third_party from a where voyage in (select voyage_id from bunker_request where request_id=?) ";

	public static final String checkVoyageFlagCount =" with a as "+
			 " ( "+
			 " select voyage_id as voyage ,third_party from voyage union select 'TP_VOYAGE' as voyage ,'T' as third_party union select 'ADHOC' as voyage ,'T' as third_party  "+
			 " union select 'REPOSITION' as voyage , 'T' as third_party  union select 'OWN_VOYAGE' as voyage , 'OWN_VOYAGE' as third_party  "+
			 " ) select count(*) from a where voyage in (select voyage_id from bunker_request where request_id=?) ";
	
	public static final String insertBunkerConfirmApprove = "insert into bunkerconfirm_approve(BUN_REF_NO,BUN_QUO_NO,BUN_REQ_NO,APPROVE_DT) "
			+ " values(?,?,?,now())";

	public static final String generatePurchaseOrderId = " SELECT "
			+ "    'P' || LPAD( "
			+ "        COALESCE(MAX(RIGHT(purchase_order_no, 4)::INT) + 1, 1)::TEXT, "
			+ "        5, "
			+ "        '0' "
			+ "    ) AS purchase_order_no "
			+ "FROM po_bunker_supplied; "; 
	
	public static final String getVesselName = "select VESSEL_name from bunker_request,vessel_master where vessel_id=vessel_code and request_id=?";

	public static final String getBunkerReqDtl = "select voyage_id as voyage,vessel_id as vesselId,APPROVE_PORT as port, "
			+ "bq.COMPANY_WISE as companyCode from bunker_request, bunker_quotation bq, "
			+ "bunkerconfirm_approve where REQUEST_NO = request_id and bq.bunker_quot_id = bun_quo_no AND request_id = ?  and bun_ref_no = ? ";

	public static final String getSupplierDtl = "Select VENDOR_NAME, VENDOR_CODE, VENDOR_ADDRESS, VENDOR_ADDRESS1, VENDOR_CURR_CODE, VENDOR_EXG_RATE, "
			+ " VENDOR_CONTACT_TEL_NUM, VENDOR_CONTACT_FAX_NUM, VENDOR_CONTACT_PERSON from vendor_master, "
			+ " bunker_quotation where supplier_id=VENDOR_CODE  and BUNKER_QUOT_ID= ? ";

	public static final String getpurchaseDtl = "select BUNKER_TYPE_ID,bunker_desc,Grade_req,quantity,rate_local_cur,total "
			+ " from bunkerConfirmcalc where BUNKER_QUOT_ID= ?";

	public static final String insertPOBunkerSupplied = "insert into po_bunker_supplied(PURCHASE_ORDER_NO,PURCHASE_ORDER_DT,VOYAGE_ID,VESSEL_ID,SUPPLIED_PORT,REQUEST_NO,"
			+ "CREATED_BY,CREATED_DT,SUPPLIER_ID,SUPPLIED_DT,SUPPLY_DATE_TO,CON_RATE,CONTACT_PERSON,TELE_NO,FAX_NO,PURCHASE_REF_NO,COMPANY_CODE,NOMINATED_DATE)"
			+ "values(?,?,?,?,?,?,?,now(),?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,to_date(?,'dd/mm/yyyy'))";

	public static final String insertJVHdr = "insert into journalvoucher_hdr (journal_no,journal_date,journal_narration,journal_company_code, "
			+ " journal_created_by, journal_created_dt,REF_NO) values(?,now(),?,?,?,now(),?)";
	
	public static String insertJVHdr_New = "insert into journalvoucher_hdr (journal_no,journal_date,journal_narration,journal_company_code, "
			+ " journal_created_by,journal_approved_by, journal_created_dt,journal_approved_dt,REF_NO) values(?,now(),?,?,?,?,now(),now(),?)";
	
	public static String insertPO_Bunker_Mapping = " insert into po_bunker_supplied_mapping  (purchase_order_no,old_jv_no,new_jv_no,purchase_no,created_dt) values(?,?,?,?,now())";

	public static final String genPOSupplierId = /*"(SELECT CASE WHEN MAX(PO_SUPPLIER_CODE) IS NULL THEN 'S00001' ELSE rpad(to_char(rPAD('S',1)),1)||lpad(to_char(MAX(TO_NUMBER(SUBSTR"
			+ " (PO_SUPPLIER_CODE,2))+1)),5,'0') END FROM po_bunker_supplied_dtl)";*/
			
			"  SELECT CASE WHEN MAX(PO_SUPPLIER_CODE) IS NULL THEN 'S00001'  ELSE rpad(MAX(PO_SUPPLIER_CODE),'2','S')||  lpad(cast(cast((SUBSTRING(MAX(PO_SUPPLIER_CODE),3)) as int)+1 as text),4,'0') END AS PO_SUPPLIER_CODE   FROM po_bunker_supplied_dtl ";

	public static final String insertpoBunkerDtl = "insert into po_bunker_supplied_dtl(PURCHASE_ORDER_NO,BUNKER_TYPE_ID, QUANTITY,quantity_delivered ,AMOUNT_LOCAL,AMOUNT_USD,GRADE,PO_SUPPLIER_CODE) "
			+ "values (?,?,?,?,?,?,?,?) ";

	public static final String insertJVDtl = "insert into journalvoucher_dtl (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,"
			+ "JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT,JOURNAL_CREDIT, JOURNAL_NARRATION ,JOURNAL_DEPARTMENT,JOURNAL_VOYAGE,"
			+ "JOURNAL_VESSEL ,JOURNAL_SECTOR ,SUB_GROUP_CODE,SUB_ACCOUNT_CODE,journal_debitusd,journal_creditusd, sl_no,COMPANY, local_debit_amt ,local_credit_amt) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String insertVoyageVesselQuantity = "insert into voyage_vessel_qty (VOUCHER_NO,VOUCHER_DATE,VOYAGE_ID,vessel_id,ESTIMATED_LOCAL,"
			+ " ESTIMATED_USD,CURRENCY,EXCH_RATE,QTY,sub_group,acct_head,sl_no) values(?,now(),?,?,?,?,?,?,?,?,?,?)";

	public static final String GET_SUPPLIER_NAME = "SELECT VENDOR_NAME FROM VENDOR_MASTER WHERE VENDOR_CODE=?";

	public static final String GET_SURVEYOR_NAME = "select M_name as name ,Mail_id as emailId,CONTACT_PERSON as contactperson from MANAGE_SURVEYOR where MANAGE_ID= ?";

	public static final String GET_EMPLOYEE_DETAILS_FOR_MAIL = "select Emp.Emp_Name employeeName, Desig.Desgn_Name designationName, Comp.Company_Name companyName, Comp.Address companyAddress, "
			+ "Comp.Ph_No companyPhone, Comp.Fax_No companyFax, Emp.Email_Id companyEmailId, Emp.Email_Id employeeEmailId from Employee_Master Emp "
			+ "LEFT JOIN Company_Master comp on Comp.Company_Code = Emp.Company_Code "
			+ "LEFT JOIN Designation_Master desig on desig.Desgn_code = Emp.Designation " + "where Emp.Emp_Id=?";

	public static final String GET_PORT_NAME_WITH_APPROVED_BUNKER = "select PORT_DESC from port_master where port_code=?";

	public static final String GET_BUNKER_CONFIRM_LIST = " SELECT  Bconf.Bun_Ref_No AS bunkerConfirmRefNo, Bquot.Bunker_Quot_Id AS quotationId, TO_CHAR(Bquot.Bunker_Quot_Dt,'DD/MM/YYYY') AS qdate,  "+
			" Supp.Vendor_Name AS supplierName, Bquot.Request_No AS bunkerRequestNo,vessel_name vesselName, VOYAGE_ID voyage, "+ 
			" (select coalesce(sum(rate_local_cur),0) from bunker_quotation_dtl bqd where bqd.request_no=bquot.request_no and bqd.supplier_quot_id=Bquot.Bunker_Quot_Id and bqd.bunker_type_id='BT001') as fuelOilLsRate, "+
			" (select coalesce(sum(rate_local_cur),0) from bunker_quotation_dtl bqd where bqd.request_no=bquot.request_no and bqd.supplier_quot_id=Bquot.Bunker_Quot_Id and bqd.bunker_type_id='BT002') as gasRate, "+
			" (select coalesce(sum(rate_local_cur),0) from bunker_quotation_dtl bqd where bqd.request_no=bquot.request_no and bqd.supplier_quot_id=Bquot.Bunker_Quot_Id and bqd.bunker_type_id='BT010') as lsMgoRate, "+
			" (select coalesce(sum(rate_local_cur),0) from bunker_quotation_dtl bqd where bqd.request_no=bquot.request_no and bqd.supplier_quot_id=Bquot.Bunker_Quot_Id and bqd.bunker_type_id='BT012') as fuelOilVlsRate, "+
			" (select coalesce(sum(rate_local_cur),0) from bunker_quotation_dtl bqd where bqd.request_no=bquot.request_no and bqd.supplier_quot_id=Bquot.Bunker_Quot_Id and bqd.bunker_type_id='BT019') as fuelOilUlsRate, "
			+ "bunker_survey_code as bunkerSurveyCode "+ 
			" FROM bunkerconfirm_approve bconf   "+
			" LEFT JOIN BUNKER_QUOTATION bquot on Bquot.Bunker_Quot_Id = Bconf.Bun_Quo_No   "+
			" LEFT JOIN VENDOR_MASTER supp on Supp.Vendor_Code = Bquot.Supplier_Id    "+
			" left join po_bunker_supplied on BUN_REF_NO = PURCHASE_REF_NO  "+
			" inner join vessel_master on VESSEL_ID =vessel_code order by right(BUN_REF_NO,5)::int desc ";
	
			/*" SELECT  Bconf.Bun_Ref_No AS bunkerConfirmRefNo, Bquot.Bunker_Quot_Id AS quotationId, TO_CHAR(Bquot.Bunker_Quot_Dt,'DD/MM/YYYY') AS qdate,  "+
			" Supp.Vendor_Name AS supplierName, Bquot.Request_No AS bunkerRequestNo,vessel_name vesselName, VOYAGE_ID voyage FROM bunkerconfirm_approve bconf   "+
			" LEFT JOIN BUNKER_QUOTATION bquot on Bquot.Bunker_Quot_Id = Bconf.Bun_Quo_No   "+
			" LEFT JOIN VENDOR_MASTER supp on Supp.Vendor_Code = Bquot.Supplier_Id    "+
			" left join po_bunker_supplied on BUN_REF_NO = PURCHASE_REF_NO  "+
			" inner join vessel_master on VESSEL_ID =vessel_code order by right(BUN_REF_NO,5)::int desc   ";*/

	public static final String GET_BUNKER_TYPE_RATE_LIST = "select t.bunker_description as bunkerTypeName,null_or_empty(b.rate_local_cur,0.0) AS bunkerTypeRate "
			+ "from bunker_quotation_dtl b,bunker_type t  where  " + "t.bunker_id=b.bunker_type_id and supplier_quot_id= ? "
			+ "and bunker_type_id=? and active='Y'";

	public static final String GET_BUNKER_CONFIRM_REF_NO = "select BUN_REF_NO from bunkerconfirm_approve where bun_quo_no=? and bun_req_no =? limit 1";

	public static final String GET_BUNKER_CONFIRM_APPROVED_LIST_FOR_PRINT = "select BQ.BUNKER_QUOT_ID as quotationId,	s.vendor_name as supplierName, "
			+ "s.vendor_email as vendorEmail,s.VENDOR_CONTACT_PERSON as vendorContPerson,v.VESSEL_NAME as vesselName,TO_CHAR(bq.Bunker_Quot_Dt,'DD/MM/YYYY') AS qdate, "
			+ " concat(p.PORT_DESC,' - ',upper(cm.country_name)) as portName,to_char(BQ.APPROVED_DT,'dd/mm/yyyy') as bunkerApprovedDate,bq.supply_dt as supplyDate,bq.company_wise as companyLocation, "
			+ "Bq.Supply_Date_To as supplyToDate, ?  as bunkerConfirmRefNo  "
			+ "from vendor_master s,port_master p,bunker_request br ,bunker_quotation bq ,vessel_master v, country_master cm  "
			+ "where cm.country_id=p.country_id and bq.SUPPLIER_ID=s.vendor_code and bq.REQUEST_NO=br.REQUEST_ID and br.VESSEL_ID=v.VESSEL_CODE  and bq.APPROVE_PORT=p.PORT_CODE "
			+ "and bq.BUNKER_QUOT_ID=?";

	public static final String GET_BUNKER_CONFIRM_DTL_LIST_FOR_PRINT = "select BUNKER_TYPE_ID AS bunkerTypeId,bunker_desc AS bunkerTypeName,COALESCE(Grade_req,'') as grade,COALESCE(quantity,'0') quantity, "
			+ "COALESCE(rate_local_cur,'0') AS bunkerTypeRate,COALESCE(total,'0') total from bunkerConfirmcalc where BUNKER_QUOT_ID= ?";

	public static final String GET_LOCATION_NAME = "select Address,ph_no,Fax_no,email,location from COMPANY_MASTER where company_code=?";

	public static final String GET_BUNKER_REQUEST_DETAIL_LIST = "select vessel_id vesselCode, vessel_name as vesselName, voyage_id as voyage, to_char(reqd_dt,'dd/mm/yyyy') as supplyDate,to_char(requiredatetwo,'dd/mm/yyyy') as supplyToDate,place_of_supply as pol from bunker_request br "
			+ "LEFT JOIN VESSEL_MASTER vess on Vess.Vessel_Code = Br.Vessel_Id where request_id=?";
	
	public static final String GET_BUNKER_REQUEST_DETAIL_QUANTITY = " select request_id, coalesce(sum(quantity) FILTER (WHERE bunker_type_id = 'BT001'),0) AS \"fueloilReq\", coalesce(sum(quantity) FILTER (WHERE bunker_type_id = 'BT002'),0) AS \"gasoilReq\", coalesce(sum(quantity) FILTER (WHERE bunker_type_id = 'BT010'),0) AS \"lsMgoReq\", coalesce(sum(quantity) FILTER (WHERE bunker_type_id = 'BT012'),0) AS \"fuelOilVlsReq\", coalesce(sum(quantity) FILTER (WHERE bunker_type_id = 'BT019'),0) AS \"fuelOilUlsReq\" FROM bunker_request_dtl where request_id=? GROUP BY request_id; ";

	public static final String GET_BUNKERCONF_SUPPLY_DETAILS_FOR_MAIL = "SELECT  Bconf.Bun_Ref_No AS bunkerConfirmRefNo, Bquot.Bunker_Quot_Id AS quotationId, "
			+ "TO_CHAR(Bquot.Bunker_Quot_Dt,'DD/MM/YYYY') AS qdate, vess.vessel_code as vesselCode, Vess.Vessel_Name as vesselName, "
			+ "to_char(pohdr.supplied_dt,'DD/MM/YYYY') as supplyDate, to_char(pohdr.supply_date_to::date,'DD/MM/YYYY') as supplyToDate,Supp.Vendor_Name AS supplierName, "
			+ "supp.vendor_contact_person vendorContPerson, supp.vendor_email as vendorEmail, "
			+ "Bquot.Request_No AS bunkerRequestNo, bquot.company_wise as companyCode,comp.Address companyaddr,comp.ph_no companyphno, "
			+ "comp.Fax_no companyfaxno,comp.email companymail,concat(ports.PORT_DESC,' - ',upper(cm.country_name)) pol FROM bunkerconfirm_approve bconf "
			+ "LEFT JOIN BUNKER_QUOTATION bquot on Bquot.Bunker_Quot_Id = Bconf.Bun_Quo_No "
			+ "LEFT JOIN VENDOR_MASTER supp on Supp.Vendor_Code = Bquot.Supplier_Id "
			+ "LEFT JOIN Po_Bunker_Supplied pohdr on Pohdr.Purchase_Ref_No= Bconf.Bun_Ref_No "
			+ "LEFT JOIN VESSEL_MASTER vess on Vess.Vessel_Code=Pohdr.Vessel_Id "
			+ "LEFT JOIN port_master ports on ports.port_code = pohdr.supplied_port "
			+ "LEFT JOIN country_master cm on cm.country_id = ports.country_id "
			+ "INNER JOIN COMPANY_MASTER comp on comp.company_code = bquot.company_wise " + "where bconf.Bun_Ref_No=?";

	/*
	 * public static final String GET_BUNKERCONF_PO_SUPPLY_DETAILS_FOR_MAIL =
	 * "SELECT podtl.BUNKER_TYPE_ID as bunkerTypeId, CASE WHEN (SELECT BUNKER_ID FROM BUNKER_TYPE WHERE BUNKER_ID=podtl.BUNKER_TYPE_ID)='BT001' THEN 'Fuel Oil' "
	 * +
	 * "WHEN (SELECT BUNKER_ID FROM BUNKER_TYPE WHERE BUNKER_ID=podtl.BUNKER_TYPE_ID)='BT002' THEN 'Gas Oil' else '' END as typeOfFuel, "
	 * +
	 * "COALESCE(QUANTITY,'0') as supplyQty, COALESCE(AMOUNT_USD,'0') amount,COALESCE(AMOUNT_USD,'0')/COALESCE(QUANTITY,'0') as price, GRADE as grade FROM Po_Bunker_Supplied pohdr "
	 * +
	 * "left join Po_Bunker_Supplied_Dtl podtl on Podtl.Purchase_Order_No = Pohdr.Purchase_Order_No  where Pohdr.Purchase_Ref_No=? and QUANTITY is not null and QUANTITY <> 0 "
	 * ;
	 */

	public static final String GET_BUNKERCONF_PO_SUPPLY_DETAILS_FOR_MAIL = " select BUNKER_TYPE_ID AS bunkerTypeId,bunker_desc AS typeOfFuel,COALESCE(Grade_req,'') as grade,COALESCE(quantity,'0') supplyQty, COALESCE(rate_local_cur,'0') AS price,COALESCE(total,'0') amount from bunkerConfirmcalc where BUNKER_QUOT_ID in (select bq.bunker_quot_id from bunker_quotation bq where bq.request_no in (select pbs.request_no from po_bunker_supplied pbs where pbs.purchase_ref_no=?)) ";

	
	public static final String GET_SEARCH = " SELECT  Bconf.Bun_Ref_No AS bunkerConfirmRefNo, Bquot.Bunker_Quot_Id AS quotationId, TO_CHAR(Bquot.Bunker_Quot_Dt,'DD/MM/YYYY') AS qdate,  "+
			" Supp.Vendor_Name AS supplierName, Bquot.Request_No AS bunkerRequestNo,vessel_name vesselName, VOYAGE_ID voyage, "+ 
			" (select coalesce(sum(rate_local_cur),0) from bunker_quotation_dtl bqd where bqd.request_no=bquot.request_no and bqd.supplier_quot_id=Bquot.Bunker_Quot_Id and bqd.bunker_type_id='BT001') as fuelOilLsRate, "+
			" (select coalesce(sum(rate_local_cur),0) from bunker_quotation_dtl bqd where bqd.request_no=bquot.request_no and bqd.supplier_quot_id=Bquot.Bunker_Quot_Id and bqd.bunker_type_id='BT002') as gasRate, "+
			" (select coalesce(sum(rate_local_cur),0) from bunker_quotation_dtl bqd where bqd.request_no=bquot.request_no and bqd.supplier_quot_id=Bquot.Bunker_Quot_Id and bqd.bunker_type_id='BT010') as lsMgoRate, "+
			" (select coalesce(sum(rate_local_cur),0) from bunker_quotation_dtl bqd where bqd.request_no=bquot.request_no and bqd.supplier_quot_id=Bquot.Bunker_Quot_Id and bqd.bunker_type_id='BT012') as fuelOilVlsRate,"
			+ "(select coalesce(sum(rate_local_cur),0) from bunker_quotation_dtl bqd where bqd.request_no=bquot.request_no and bqd.supplier_quot_id=Bquot.Bunker_Quot_Id and bqd.bunker_type_id='BT019') as fuelOilUlsRate, "
			+ "bunker_survey_code as bunkerSurveyCode "+ 
			" FROM bunkerconfirm_approve bconf   "+
			" LEFT JOIN BUNKER_QUOTATION bquot on Bquot.Bunker_Quot_Id = Bconf.Bun_Quo_No   "+
			" LEFT JOIN VENDOR_MASTER supp on Supp.Vendor_Code = Bquot.Supplier_Id    "+
			" LEFT JOIN  port_master p on bquot.APPROVE_PORT = p.PORT_CODE "+
			" left join po_bunker_supplied on BUN_REF_NO = PURCHASE_REF_NO  "+
			" inner join vessel_master on VESSEL_ID =vessel_code ";
			
//			"SELECT  Bconf.Bun_Ref_No AS bunkerConfirmRefNo, Bquot.Bunker_Quot_Id AS quotationId, TO_CHAR(Bquot.Bunker_Quot_Dt,'DD/MM/YYYY') AS qdate, p.port_name as portName,"
//			 + "Supp.Vendor_Name AS supplierName, Bquot.Request_No AS bunkerRequestNo,vessel_name vesselName, VOYAGE_ID voyage "
//			 + " FROM bunkerconfirm_approve bconf  "
//			 + " LEFT JOIN BUNKER_QUOTATION bquot on Bquot.Bunker_Quot_Id = Bconf.Bun_Quo_No " 
//			 + " LEFT JOIN  port_master p on bquot.APPROVE_PORT = p.PORT_CODE "
//			 + " LEFT JOIN VENDOR_MASTER supp on Supp.Vendor_Code = Bquot.Supplier_Id  " 
//			 + " left join po_bunker_supplied on BUN_REF_NO = PURCHASE_REF_NO  "
//			 + " inner join vessel_master on VESSEL_ID =vessel_code  ";
	
//	public static final String GET_bunker_all_quotes =
//			
//			" WITH a AS ( SELECT request_id , simvesselname(vessel_id) vessel_id , voyage_id , place_of_supply , company_wise , ( SELECT coalesce(quantity, 0) FROM bunker_request_dtl c WHERE bunker_type_id = 'BT001' AND request_id = a.request_id ) AS fuelQty , ( SELECT coalesce(quantity, 0) FROM bunker_request_dtl c WHERE bunker_type_id = 'BT012' AND request_id = a.request_id ) AS fuelOilVls, ( SELECT coalesce(quantity, 0) FROM bunker_request_dtl c WHERE bunker_type_id = 'BT019' AND request_id = a.request_id ) AS fuelOilUls, ( SELECT coalesce(quantity, 0) FROM bunker_request_dtl c WHERE bunker_type_id = 'BT002' AND request_id = a.request_id ) AS gasQty, ( SELECT coalesce(quantity, 0) FROM bunker_request_dtl c WHERE bunker_type_id = 'BT010' AND request_id = a.request_id ) AS lsMgo FROM bunker_request a INNER JOIN bunker_request_dtl using (request_id) "
//			+ " ) , b AS ( "
// + " SELECT DISTINCT Bunker_Quot_Id AS quotationId , TO_CHAR(Bunker_Quot_Dt, 'DD/MM/YYYY') AS qdate , Supplier_Id , a.request_no bunkerRequestNo , ( SELECT coalesce(rate_local_cur::NUMERIC, '0') FROM BUNKER_QUOTATION_dtl c WHERE bunker_type_id = 'BT001' AND supplier_quot_id = a.bunker_quot_id ) AS fuelRate , ( SELECT coalesce(rate_local_cur::NUMERIC, '0') FROM BUNKER_QUOTATION_dtl c WHERE bunker_type_id = 'BT012' AND supplier_quot_id = a.bunker_quot_id ) AS fuelOilVlsRate, ( SELECT coalesce(rate_local_cur::NUMERIC, '0') FROM BUNKER_QUOTATION_dtl c WHERE bunker_type_id = 'BT019' AND supplier_quot_id = a.bunker_quot_id ) AS fuelOilUlsRate, ( SELECT coalesce(rate_local_cur::NUMERIC, '0') FROM BUNKER_QUOTATION_dtl c WHERE bunker_type_id = 'BT002' AND supplier_quot_id = a.bunker_quot_id ) AS gasRate,( SELECT coalesce(rate_local_cur::NUMERIC, '0') FROM BUNKER_QUOTATION_dtl c WHERE bunker_type_id = 'BT010' AND supplier_quot_id = a.bunker_quot_id ) AS lsMgoRate FROM BUNKER_QUOTATION a INNER JOIN BUNKER_QUOTATION_dtl ON bunker_quot_id = supplier_quot_id " 
// + " ) , d AS ( "
// + " SELECT vendor_code , vendor_name FROM VENDOR_MASTER " 
// + " ) , e AS ( "
// + " SELECT bun_ref_no , bun_quo_no , bun_req_no FROM bunkerconfirm_approve " 
// + " ) SELECT DISTINCT request_id bunkerRequestNo , quotationId quotationId , qdate , vendor_name supplierName , vessel_id vesselName , voyage_id voyage , place_of_supply portName , fuelQty,fuelOilVls , gasQty ,lsMgo, fuelRate,fuelOilVlsRate , gasRate ,lsMgoRate, getBunkerRequestStatus(bun_req_no, bun_quo_no, bun_ref_no) AS approveStatus FROM a RIGHT JOIN b ON request_id = bunkerRequestNo INNER JOIN d ON b.Supplier_Id = d.vendor_code LEFT JOIN e ON request_id = bun_req_no AND quotationId = bun_quo_no ORDER BY quotationid desc " ;
	
	public static final String GET_bunker_all_quotes = "  with grp as (  "
			+ " select distinct REQUEST_NO as bunkerRequestNo,simvesselname(VESSEL_ID) vesselName, max(q.created_dt) createdt, "
			+ " STRING_AGG(DISTINCT CONCAT(bt.bunker_description, ' - ',CAST(ROUND(brd.quantity, 2) AS DECIMAL(10,2))), ', ') AS fuelQty, CONCAT(pm.port_desc,' (',r.place_of_supply,')') as portName "
			+ " from bunker_quotation q  " + " inner join bunker_request r on q.request_no=r.request_id "
			+ " left join bunker_request_dtl brd on r.request_id=brd.request_id and brd.quantity>0 "
			+ " left join bunker_type bt on bt.bunker_id=brd.bunker_type_id "
			+ " inner join port_master pm on pm.port_code= r.place_of_supply "
			+ " group by REQUEST_NO, simvesselname(VESSEL_ID),r.place_of_supply,pm.port_desc "
			+ " )  " + " select (ROW_NUMBER () OVER (ORDER BY createdt DESC))-1 as rowNo,* from grp  "
			+ "ORDER BY createdt DESC ";
	
	public static final String GETBUNKERRATELIST_SUB_ALL = "SELECT q.BUNKER_QUOT_ID AS quotationId, (SELECT vendor_name FROM vendor_master WHERE vendor_code = q.SUPPLIER_ID) AS supplierName, "
			+ " TO_CHAR(q.BUNKER_QUOT_DT, 'DD/MM/YYYY') AS qdate, SUM(DISTINCT CASE WHEN bqd.BUNKER_TYPE_ID = 'BT001' THEN bqd.RATE_LOCAL_CUR ELSE 0 END) AS fuelOil,"
			+ " SUM(DISTINCT CASE WHEN bqd.BUNKER_TYPE_ID = 'BT012' THEN bqd.RATE_LOCAL_CUR ELSE 0 END) AS fuelOilLs, "
			+ " SUM(DISTINCT CASE WHEN bqd.BUNKER_TYPE_ID = 'BT019' THEN bqd.RATE_LOCAL_CUR ELSE 0 END) AS fuelOilUls, "
			+ " SUM(DISTINCT CASE WHEN bqd.BUNKER_TYPE_ID = 'BT002' THEN bqd.RATE_LOCAL_CUR ELSE 0 END) AS gasOil, "
			+ " SUM(DISTINCT CASE WHEN bqd.BUNKER_TYPE_ID = 'BT010' THEN bqd.RATE_LOCAL_CUR ELSE 0 END) AS lsMgo,"
			+ " SUM(DISTINCT CASE WHEN bqd.BUNKER_TYPE_ID = 'BT004' THEN bqd.RATE_LOCAL_CUR ELSE 0 END) AS miscellaneous,"
			+ " SUM(DISTINCT CASE WHEN bqd.BUNKER_TYPE_ID IN ('BT005', 'BT006', 'BT015') THEN bqd.RATE_LOCAL_CUR ELSE 0 END) AS totalBarging, "
			+ " SUM(DISTINCT CASE WHEN bqd.BUNKER_TYPE_ID IN ('BT001', 'BT012', 'BT002', 'BT010', 'BT019') THEN bqd.RATE_LOCAL_CUR ELSE 0 END) AS totalRate, "
			+ " SUM(DISTINCT CASE WHEN brd.BUNKER_TYPE_ID IN ('BT001', 'BT012', 'BT002', 'BT010', 'BT019') THEN brd.quantity ELSE 0 END) AS totalQty, "
			+ " SUM(DISTINCT (CASE WHEN brd.BUNKER_TYPE_ID = bqd.BUNKER_TYPE_ID THEN brd.quantity * bqd.RATE_LOCAL_CUR ELSE 0 END)) + SUM(DISTINCT CASE WHEN bqd.BUNKER_TYPE_ID IN ('BT005', 'BT006', 'BT015') THEN bqd.RATE_LOCAL_CUR ELSE 0 END) + SUM(DISTINCT CASE WHEN bqd.BUNKER_TYPE_ID = 'BT004' THEN bqd.RATE_LOCAL_CUR ELSE 0 END) AS totalBunkerAmount, "
			+ " q.APPROVED_BY AS approvedBy, COALESCE(q.draft_status, '') AS approveStatus,"
			+ " COALESCE(q.status, '') AS confirmApproveStatus "
			+ " FROM bunker_quotation q JOIN bunker_request r ON q.request_no = r.request_id "
			+ " LEFT JOIN bunker_quotation_dtl bqd ON bqd.SUPPLIER_QUOT_ID = q.BUNKER_QUOT_ID "
			+ " LEFT JOIN bunker_request_dtl brd ON brd.request_id = r.request_id AND brd.BUNKER_TYPE_ID = bqd.BUNKER_TYPE_ID WHERE q.request_no = ? "
			+ " GROUP BY q.BUNKER_QUOT_ID, q.SUPPLIER_ID, q.BUNKER_QUOT_DT, q.APPROVED_BY, q.draft_status, q.status ORDER BY q.BUNKER_QUOT_ID ASC ";


	public static final String GET_BUNKER_CONFIRM_LIST_WITHOUT_TB_VOY = " SELECT  Bconf.Bun_Ref_No AS bunkerConfirmRefNo, Bquot.Bunker_Quot_Id AS quotationId, TO_CHAR(Bquot.Bunker_Quot_Dt,'DD/MM/YYYY') AS qdate,  "+
			" Supp.Vendor_Name AS supplierName, Bquot.Request_No AS bunkerRequestNo,vessel_name vesselName, VOYAGE_ID voyage,bunker_survey_code as bunkerSurveyCode FROM bunkerconfirm_approve bconf   "+
			" LEFT JOIN BUNKER_QUOTATION bquot on Bquot.Bunker_Quot_Id = Bconf.Bun_Quo_No   "+
			" LEFT JOIN VENDOR_MASTER supp on Supp.Vendor_Code = Bquot.Supplier_Id    "+
			" left join po_bunker_supplied on BUN_REF_NO = PURCHASE_REF_NO  "+
			" inner join vessel_master on VESSEL_ID =vessel_code where voyage_id not in ('TP_VOYAGE') order by right(BUN_REF_NO,5)::int desc ";
			
			
	
	
			
			/*" with a as "+
			" ( "+
			" select request_id,simvesselname(vessel_id) vessel_id,voyage_id,place_of_supply,company_wise from bunker_request "+  
			" ), b as ( "+
			" select  Bunker_Quot_Id AS quotationId, TO_CHAR( Bunker_Quot_Dt,'DD/MM/YYYY') AS qdate,Supplier_Id,request_no bunkerRequestNo  from BUNKER_QUOTATION "+
			"  ) ,d as "+
			"  ( "+
			" select vendor_code,vendor_name from VENDOR_MASTER "+
			"  ) "+
			" select request_id bunkerRequestNo,quotationId quotationId,qdate  ,vendor_name supplierName,vessel_id vesselName,voyage_id voyage,place_of_supply portName "+
			" from a right join b  on request_id= bunkerRequestNo "+
			" inner join d on   b.Supplier_Id=d.vendor_code ORDER BY request_id ";*/

	public static final String checkBunkerReqAndQuoteType =" select count(*) from bunker_request_dtl  where   request_id=? and bunker_type_id in (select bunker_type_id  from bunker_quotation_dtl  where request_no=? ) ";
	
	public static final String get_other_bunker_types_RATE = " select string_agg(bunker_type_id,',') from bunker_quotation_dtl bqd where bqd.supplier_quot_id=? and bqd.bunker_type_id not in ('BT004','BT013','BT015') group by supplier_quot_id ";

	public static final String get_other_bunker_types = " select string_agg(bunker_type_id,',')  from po_bunker_supplied_dtl where purchase_order_no=? and bunker_type_id not in ('BT004','BT013','BT015') group by purchase_order_no ";

	public static final String Get_VESSEL_CODE = " select vm.vessel_code from vessel_master vm where vm.vessel_name=? ";
	
	public static final String get_PO_Port = " select pbs.supplied_port from po_bunker_supplied pbs where pbs.purchase_ref_no=? " ;
	
	public static final String get_PO_SUPPLY_DATE = " select to_char(pbs.purchase_order_dt,'DD/MM/YYYY') from po_bunker_supplied pbs where pbs.purchase_ref_no=? " ;

	public static final String insert_bunker_survey = " insert into surveyor (bunker_surveyor_code,port,bc_number,vessel,voyage, surveyor_date, created_by,created_on) values (?,?,?,?,?,to_date(?,'DD/MM/YYY'),?,now()); ";

	public static final String UPDATE_bunker_survey_quote = "update bunker_quotation set bunker_survey_code =? where bunker_quot_id=?";

	public static final String get_PO_QTY_UPATE_STATUS = " select sum(case when pbsd.quantity_delivered=0 then pbsd.quantity else pbsd.quantity_delivered end) from po_bunker_supplied_dtl pbsd where pbsd.purchase_order_no in (select pbs.purchase_order_no from po_bunker_supplied pbs  where pbs.purchase_ref_no =?) " ;

	public static final String get_PO_STATUS = " select count(*) from surveyor s where s.bc_number=? " ;

	public static String getBunkerRateCreatedBy = " select created_by from  bunker_quotation where  bunker_quot_id =? ";

	public static final String GET_FILES_BY_QUOTATION_ID =
		    "SELECT bunker_code, file_name, file_path " +
		    "FROM bunkerquote_files " +
		    "WHERE bunker_code = ? " +
		    "ORDER BY file_name ASC";
}
