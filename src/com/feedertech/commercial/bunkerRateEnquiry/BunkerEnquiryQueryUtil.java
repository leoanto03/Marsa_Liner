package com.feedertech.commercial.bunkerRateEnquiry;

public class BunkerEnquiryQueryUtil {

	public static final String GETBUNKERRATELIST = " select BUNKER_ENQUIRY_ID as quotationId,(select vendor_name from vendor_master where vendor_code=SUPPLIER_ID )  as supplierName , (BUNKER_ENQUIRYT_DT,'dd/mm/yyyy')  as qdate,BUNKER_ENQUIRY.REQUEST_NO as bunkerRequestNo,"
			+ "(select RATE_LOCAL_CUR from BUNKER_ENQUIRY_DTL where BUNKER_TYPE_ID='BT001' and SUPPLIER_QUOT_ID=BUNKER_ENQUIRY_ID) as fuelOil,(select RATE_LOCAL_CUR from BUNKER_ENQUIRY_DTL where BUNKER_TYPE_ID='BT002' and SUPPLIER_QUOT_ID=BUNKER_ENQUIRY_ID) as gasOil,"
			+ "(select RATE_LOCAL_CUR from BUNKER_ENQUIRY_DTL where BUNKER_TYPE_ID='BT004' and SUPPLIER_QUOT_ID=BUNKER_ENQUIRY_ID) as miscellaneous , REMARKS as remarks from BUNKER_ENQUIRY ";

	public static final String GETSUPPLIERLIST = "select vendor_code as id,vendor_name as text from vendor_master WHERE BUNKER_SUPPLIER='Y' ORDER BY VENDOR_NAME";

	public static final String GETBUNKERREQUESTLIST = "select request_id as id ,request_id as text from bunker_request order by request_id desc";

	public static final String THIRDPARTYBUNKQUOTATION_ID = "SELECT CASE WHEN MAX(BUNKER_ENQUIRY_ID) IS NULL  THEN 'BET00001' ELSE  rpad(MAX(BUNKER_ENQUIRY_ID),2,'SQ')||"
		                                                    + "	 lpad(cast(cast((SUBSTRING(MAX(BUNKER_ENQUIRY_ID),5)) as int)+1  as text),5,'0') END FROM BUNKER_ENQUIRY ";

	public static final String BUNKQUOTATION_ID =  "SELECT CASE WHEN MAX(BUNKER_ENQUIRY_ID) IS NULL  THEN 'BE00001' ELSE  rpad(MAX(BUNKER_ENQUIRY_ID),2,'SQ')||"
		                                           + "	 lpad(cast(cast((SUBSTRING(MAX(BUNKER_ENQUIRY_ID),5)) as int)+1  as text),5,'0') END FROM BUNKER_ENQUIRY ";

	public static final String ADDBUNKERQUOTATION = "insert into BUNKER_ENQUIRY(supplier_id,BUNKER_ENQUIRY_ID,BUNKER_ENQUIRYT_DT ,request_no,created_by,created_dt) values (?,?,?,?,?,now())";

	public static final String ADDBUNKERQUOTATION_DTL = "insert into BUNKER_ENQUIRY_DTL (SUPPLIER_QUOT_ID,BUNKER_TYPE_ID,RATE_LOCAL_CUR,RATE_USD,ACTIVE,REQUEST_NO) values (?,?,?,?,?,?)";

	public static final String SUPPLIERNAMELIST = "select VENDOR_CODE,VENDOR_CURR_CODE,VENDOR_EXG_RATE  from vendor_master where VENDOR_CODE=?";

	public static final String DELTEBUNKERQUOTATIONHDR = "delete from BUNKER_ENQUIRY where BUNKER_ENQUIRY_ID= ? ";

	public static final String DELTEBUNKERQUOTATIONDTL = "delete from BUNKER_ENQUIRY_DTL where SUPPLIER_QUOT_ID= ? ";

	// public static final String GETSELECTEDQUOTATIONID =
	// " select BUNKER_ENQUIRY_ID as quotationId,SUPPLIER_ID as supplierName ,
	// to_char(BUNKER_QUOT_DT,'dd/mm/yyyy') as qdate,REQUEST_NO as
	// bunkerRequestNo,(select RATE_LOCAL_CUR from BUNKER_ENQUIRY_DTL where
	// BUNKER_TYPE_ID='BT001' and SUPPLIER_QUOT_ID=BUNKER_ENQUIRY_ID) as
	// fuelOil,(select RATE_LOCAL_CUR from BUNKER_ENQUIRY_DTL where
	// BUNKER_TYPE_ID='BT002' and SUPPLIER_QUOT_ID=BUNKER_ENQUIRY_ID) as
	// gasOil,"
	//
	// +
	// "(select RATE_LOCAL_CUR from BUNKER_ENQUIRY_DTL where
	// BUNKER_TYPE_ID='BT004' and SUPPLIER_QUOT_ID=BUNKER_ENQUIRY_ID) as
	// miscellaneous , REMARKS as remarks from BUNKER_ENQUIRY WHERE
	// BUNKER_ENQUIRY_ID=?";

	public static final String GETSELECTEDQUOTATIONID = "select BUNKER_ENQUIRY_ID as quotationId,SUPPLIER_ID  as supplierName ,"
			+ " to_char(BUNKER_ENQUIRYT_DT,'dd/mm/yyyy') "
			+ " as qdate,REQUEST_NO as bunkerRequestNo, (currency_rate) as currencyRate, "
            + "((select RATE_LOCAL_CUR from BUNKER_ENQUIRY_DTL"
            + " where BUNKER_TYPE_ID='BT001' and SUPPLIER_QUOT_ID=BUNKER_ENQUIRY_ID)) as fuelOil, "
            + "((select RATE_LOCAL_CUR from BUNKER_ENQUIRY_DTL where BUNKER_TYPE_ID='BT002' "
          + " and SUPPLIER_QUOT_ID=BUNKER_ENQUIRY_ID)) as gasOil, "
          +  "((select RATE_LOCAL_CUR from BUNKER_ENQUIRY_DTL "
          +  " where BUNKER_TYPE_ID='BT004' and SUPPLIER_QUOT_ID=BUNKER_ENQUIRY_ID)) as miscellaneous, "
          + "  REMARKS as remarks,BUNKER_QUOT_ID from BUNKER_ENQUIRY WHERE BUNKER_ENQUIRY_ID=?";

	public static final String countCheck = "select count(*) from BUNKER_ENQUIRY_DTL where BUNKER_TYPE_ID=? and SUPPLIER_QUOT_ID=?";

	public static final String UPDATEBUNKERQUOTATION = "update BUNKER_ENQUIRY set supplier_id=?,BUNKER_ENQUIRYT_DT=to_date(?,'dd/mm/yyyy'),MODIFIED_BY= ?,MODIFIED_DATE= now() where  BUNKER_ENQUIRY_ID=? and request_no =? ";

	public static final String UPDATEBUNKERQUOTATION_DTL = "update BUNKER_ENQUIRY_DTL set RATE_LOCAL_CUR=?,RATE_USD=?,ACTIVE=?,REQUEST_NO=? where BUNKER_TYPE_ID=? and SUPPLIER_QUOT_ID=?";

	public static final String GET_QUOTATION_LIST = "select BUNKER_QUOT_ID as id, BUNKER_QUOT_ID as text from bunker_quotation where Supplier_Id= ? ";

	// public static final String GET_BUNKER_REQ_DETAILS = "select b.request_no
	// as bunkerRequestNo, t.bunker_description as
	// bunkerTypeName,COALESCE(b.rate_local_cur,0) AS bunkerTypeRate "
	// + "from bunker_quotation_dtl b,bunker_type t where
	// t.bunker_id=b.bunker_type_id and b.Supplier_Quot_Id=? ";

	public static final String GET_BUNKER_REQ_DETAILS = "  select request_id as bunkerRequestNo , sum(fo_qty) as fueloil,sum(go_qty) as gasoil from ( select request_id,(case when bunker_type_id='BT001' then "
			+ " quantity else 0 end ) as fo_qty ,(case when bunker_type_id='BT002' then quantity else 0 end ) as go_qty  from bunker_request_dtl  where request_id= ? ) where (fo_qty <>0 or go_qty<>0) group by request_id ";
	public static final String GET_BUNKER_REQuest_DETAILS = " select request_id as id from bunker_request where request_id not in (select request_no from bunker_quotation) and request_id is not null ";

	public static final String GET_BUNKERCONF_SUPPLY_DETAILS_FOR_MAIL = "  select BUNKER_ENQUIRY_ID as bunkerConfirmRefNo,request_id as bunkerRequestNo,vessel_name as vesselName,pol,req_dt as supplyDate, "
			+ " REQUIREDATETWO as supplyToDate ,VENDOR_CONTACT_PERSON vendorContPerson,  VENDOR_CONTACT_EMAIL vendorEmail,  nvl(sum(fo_qty),0) as fueloil,nvl(sum(go_qty),0) as gasoil  "
			+ " from ( select BUNKER_ENQUIRY_ID,a.request_id,vessel_name,place_of_supply as pol ,to_char(REQD_DT,'dd/mm/yyyy') as req_dt,  "
			+ " to_char(REQUIREDATETWO,'dd/mm/yyyy') as  REQUIREDATETWO ,VENDOR_CONTACT_PERSON, VENDOR_CONTACT_EMAIL, "
			+ " (case when bunker_type_id='BT001' then  quantity else 0 end ) as fo_qty , "
			+ " (case when bunker_type_id='BT002' then quantity else 0 end ) as go_qty "
			+ " from bunker_request a left join bunker_request_dtl d on a.request_id =d.request_id "
			+ " inner join bunker_enquiry  b on a.request_id =b.request_no " + " inner join vendor_master v on b.SUPPLIER_id= v.vendor_code  "
			+ " inner join vessel_master vm  on a.vessel_id= vm.VESSEL_CODE  ) " + " where   (fo_qty <>0 or go_qty<>0) and BUNKER_ENQUIRY_ID = ? "
			+ " group by BUNKER_ENQUIRY_ID,request_id,vessel_name,pol,req_dt,REQUIREDATETWO,VENDOR_CONTACT_PERSON,   VENDOR_CONTACT_EMAIL ";

	public static final String GET_EMPLOYEE_DETAILS_FOR_MAIL = "select BUNKER_ENQUIRY_ID as bunkerConfirmRefNo,request_id as bunkerRequestNo,vessel_name as vesselName,pol,req_dt as supplyDate," 
			+     " REQUIREDATETWO as supplyToDate ,VENDOR_CONTACT_PERSON vendorContPerson,  VENDOR_CONTACT_EMAIL vendorEmail,"
			   	+ "coalesce(sum(fo_qty),0) as fueloil,coalesce(sum(go_qty),0) as gasoil "
			   	+ "  from ( select BUNKER_ENQUIRY_ID,a.request_id,vessel_name,place_of_supply as pol ,to_char(REQD_DT,'dd/mm/yyyy') as req_dt,"
			      	+ "  to_char(REQUIREDATETWO,'dd/mm/yyyy') as  REQUIREDATETWO ,VENDOR_CONTACT_PERSON, VENDOR_CONTACT_EMAIL,  "
			      	+ "  (case when bunker_type_id='BT001' then  quantity else 0 end ) as fo_qty ,"
			         	+ " (case when bunker_type_id='BT002' then quantity else 0 end ) as go_qty  "
			        	+ "  from bunker_request a left join bunker_request_dtl d on a.request_id =d.request_id "
			        	+ "   inner join bunker_enquiry  b on a.request_id =b.request_no  inner join vendor_master "
			         	+ "  v on b.SUPPLIER_id= v.vendor_code   inner join vessel_master vm  on a.vessel_id= vm.VESSEL_CODE  )  as ff"
			         	+ "  where   (fo_qty <>0 or go_qty<>0)  and BUNKER_ENQUIRY_ID = ?"
			          	+ "  group by BUNKER_ENQUIRY_ID,request_id,vessel_name,pol,req_dt,REQUIREDATETWO,VENDOR_CONTACT_PERSON,  "
			          	+ "   VENDOR_CONTACT_EMAIL ";
}
