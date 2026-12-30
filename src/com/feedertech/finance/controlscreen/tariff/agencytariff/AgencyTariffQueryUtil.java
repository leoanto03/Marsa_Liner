package com.feedertech.finance.controlscreen.tariff.agencytariff;

public class AgencyTariffQueryUtil {

	public static String sGetAgencyTariffValues = " select agency_tariff_id as agencyTariffId,name_of_agent as agentCode,concat(mlo_name,vendor_name) as agentName,port as pol, "+
			" sector_code as service,to_char(agreement_date,'dd/mm/yyyy') ,to_char(effective_from,'dd/mm/yyyy') as effectiveDate,to_char(effective_to,'dd/mm/yyyy') as effectiveToDate "+
			" from agency_tariff a left join mlo_master b on a.name_of_agent= b.mlo_code  "+
			" left join vendor_master c on a.name_of_agent= c.vendor_code  "+
			" where a.active= 'Y' and   nullif(a.name_of_agent,'') is not null "+
			" order by agency_tariff_id desc,mlo_name,port asc ";
			//"select agency_tariff_id as agencyTariffId,name_of_agent as agentCode,mlo_name as agentName,port as pol,sector_code as service,to_char(agreement_date,'dd/mm/yyyy') from agency_tariff a,mlo_master b" + " where a.name_of_agent= b.mlo_code and active= 'Y' order by agency_tariff_id desc,mlo_name,port asc";
	
	public static String GET_AGENCY_TARIFF_VALUES_BY_USER = "select * from GET_AGENCY_TARIFF_LIST(?)";

	public static String getServiceQuery = "select sector_code as id,sector_name as text from sector_master ORDER BY SECTOR_NAME";
	
	public static String getAvgServiceQuery = "select sector_code as id,sector_code||'-'||sector_name as text from sector_master ORDER BY SECTOR_NAME";

	public static String getPOLQuery = "select port_code as id,port_code as text from port_master ORDER BY PORT_CODE ";
	
	public static String GET_MLO_SHORT =" select mlo_short_name from mlo_master where mlo_code = ? ";

	public static String sGetAgencyTariffUpdateValues = " select agency_tariff_id,NAME_OF_AGENT,AGENT_ADDRESS,MANAGING_OFFICE,AGREEMENT_PERIOD,NOTICE_PERIOD," + "TERMS_OF_PAYMENT,VESSEL_ATTEN_FEES_SSF,VESSEL_ATTEN_FEES_NON_SSF,SUPERVISION_FEES_SSF,SUPERVISION_FEES_NON_SSF,GST_SSF,GST_NON_SSF,DARDANELLES_IN_SSF,DARDANELLES_IN_NON_SSF,DARDANELLES_OUT_SSF,DARDANELLES_OUT_NON_SSF,COMMUNICATIONS_DARDANELLES_IN_SSF,COMMUNICATIONS_DARDANELLES_IN_NON_SSF,COMMUNICATIONS_DARDANELLES_OUT_SSF,COMMUNICATIONS_DARDANELLES_OUT_NON_SSF,INFORMATION_SERVICE_FEES_SSF,INFORMATION_SERVICE_FEES_NON_SSF,BERTHING_FACILITATE_FEES_SSF,BERTHING_FACILITATE_FEES_NON_SSF, ADMINISTRATIVE_FEE_SSF, ADMINISTRATIVE_FEE_NON_SSF,VESSEL_ATTEN_BASIC_PAYMENT,AGENCY_FEES_SSF," + "AGENCY_FEES_NON_SSF,export_laden_basics_payment,export_empty_basics_payment,import_laden_basics_payment,import_empty_basics_payment,EXPORT_LADEN_SSF,EXPORT_LADEN_NON_SSF,EXPORT_EMPTY_SSF," + "EXPORT_EMPTY_NON_SSF,IMPORT_LADEN_SSF,IMPORT_LADEN_NON_SSF,IMPORT_EMPTY_SSF,IMPORT_EMPTY_NON_SSF, EXPORT_LADEN_TWENTY, EXPORT_LADEN_FOURTY, EXPORT_EMPTY_TWENTY, EXPORT_EMPTY_FOURTY, IMPORT_LADEN_TWENTY, IMPORT_LADEN_FOURTY, IMPORT_EMPTY_TWENTY, IMPORT_EMPTY_FOURTY, TRANS_EXPORT_LADEN_TWENTY, TRANS_EXPORT_LADEN_FOURTY, TRANS_EXPORT_EMPTY_TWENTY, TRANS_EXPORT_EMPTY_FOURTY, TRANS_IMPORT_LADEN_TWENTY, TRANS_IMPORT_LADEN_FOURTY, TRANS_IMPORT_EMPTY_TWENTY, TRANS_IMPORT_EMPTY_FOURTY, "
			+ "AGENCY_CONVEYANCE_SSF,AGENCY_CONVEYANCE_NON_SSF,AGENCY_CONVEY_BASIC_PAYMENT,AGENCY_COMMUNICATION_SSF,AGENCY_COMMUNICATION_NON_SSF,TRANSPORTATION_SUNDRIES_SSF,TRANSPORTATION_SUNDRIES_NON_SSF,STAMP_DUTY_POST_STAMPS_SSF,STAMP_DUTY_POST_STAMPS_NON_SSF,STAMP_DUTY_POST_STAMPS_BASIC_PAYMENT," + "AGENCY_COMM_BASIC_PAYMENT,TRANSPORTATION_SUNDRIES_BASIC_PAYMENT,OTHERS_SSF,OTHERS_NON_SSF,OTHERS_BASIC_PAYMENT," + "CURRENCY_CODE,TRANSHIPMENT_CURRENCY_CODE,SECTOR_CODE,PORT,VOYAGE,TO_CHAR(effective_FROM,'DD/MM/YYYY') DEFINITE_FROM,TO_CHAR(effective_TO,'DD/MM/YYYY') DEFINITE_TO,TO_CHAR(INDEFINITE_DATE,'DD-MM-YYYY') INDEFINITE_DATE,NOTICE_PERIOD_TYPE,AGENCY_LUMP_SUM_PAYMENT,LUMP_SUM_AMT,"
					+ "spclexpLadenPaymentBasics,spclexpEmtyPaymentBasics,spclimpLadenPaymentBasics,spclimpEmptyPaymentBasics,spclexportLadenSSF, "+ 
" spclexportLadenNonSSF,spclexportEmptySSF,spclexportEmptyNonSSF,spclimportLadenSSF,spclimportLadenNonSSF,spclimportEmptySSF,spclimportEmptyNonSSF,tb_export_laden_ssf,tb_export_laden_non_ssf,tb_export_empty_ssf,tb_export_empty_non_ssf,tb_import_laden_ssf,tb_import_laden_non_ssf,tb_import_empty_ssf,tb_import_empty_non_ssf,tb_export_laden_basics_payment,tb_export_empty_basics_payment,tb_import_laden_basics_payment,tb_import_empty_basics_payment,SLOT_KILL_IMPORT_BASICS_PAYMENT,SLOT_KILL_EXPORT_BASICS_PAYMENT,SLOT_KILL_IMPORT_SSF,SLOT_KILL_IMPORT_NON_SSF,SLOT_KILL_EXPORT_SSF,SLOT_KILL_EXPORT_NON_SSF, CORRESPONDENCE_SSF, CORRESPONDENCE_NON_SSF, CORRESPONDENCE_BASIC_PAYMENT, CUSTOMS_CLEARANCE_SSF, CUSTOMS_CLEARANCE_NON_SSF, CUSTOMS_CLEARANCE_BASIC_PAYMENT, CAR_HIRE_SSF, CAR_HIRE_NON_SSF, CAR_HIRE_BASIC_PAYMENT from agency_tariff where agency_tariff_id= ? and active='Y'";
	// public static String getVoyageQuery =
	// "select voyage_Id from voyage Where sector_id in (?) ORDER BY voyage_id";

	public static String getCurrency = "select CURRENCY_CODE as id,CURRENCY_NAME as text from currency_master";

	public static String company = "select company_code,location from Company_master";

	public static String getmlo = "select mlo_code agentCode,mlo_name agentName from mlo_master";

	public static String getMloQuery = "select mlo_code as id ,mlo_name as text from mlo_master";

	public static String getActiveAgent = "select at.agency_tariff_id as id,mm.vendor_name||'-'||(case when at.port is null then '' else at.port end) as text from vendor_master mm left JOIN agency_tariff at on at.name_of_agent = mm.vendor_code where at.active = 'Y'";

	public static String getMloQuery1 = 
			" with a as( "+
			" 	select vendor_code code,vendor_name vname,vendor_short_name shortname,concat(vendor_address,vendor_address1) agentAddress from vendor_master "+
			" 		),b as "+
			" 		( "+
			" 		select mlo_code code,mlo_name vname,mlo_short_name  shortname,concat(mlo_address,mlo_address1) agentAddress from mlo_master "+
			" 		where (mlo_name not in (select vname from a) or mlo_short_name not in (select shortname from a)) "+
			" 		),c as ( "+
			" 		select * from a union select * from b "+
					" 		) "+
			" 		select code as id,vname as text,vname agentName,  agentAddress from c order by code desc ";
					
			//"select mlo_code as id,mlo_name as text,mlo_name agentName,concat(mlo_address,mlo_address1) agentAddress from mlo_master ";

	public static String getMloQuery_agent = "select vendor_name as text , vendor_code as id , vendor_name as  agentName,"
			+ " concat(vendor_address,vendor_address1) agentAddress "
	+ " from vendor_master where vendor_code in ('V00670' ,'V00671','V00667','V00668' ,'V00669','V00743','V00636','V00629','V00699' )";
	 


	public static String getVoyageQuery = "select voyage_Id as id,voyage_Id as text  from voyage Where sector_id in (?) ORDER BY voyage_id";

	public static String getMloCode = "SELECT MLO_CODE,MLO_NAME from MLO_MASTER where MLO_SHORT_NAME= ?";

	public static String getAgentNameList = "SELECT MLO_CODE,mlo_name from MLO_MASTER where MLO_CODE= ?";

	public static String getCompanyList = "SELECT COMPANY_CODE as id,COMPANY_NAME companyName,ADDRESS companyAddress,LOCATION as text FROM COMPANY_MASTER";

	public static String getCompanyCode = "SELECT company_code FROM COMPANY_MASTER Where Location=?";
	public static String sAgencyTariffDetail = "insert into agency_tariff(NAME_OF_AGENT," + "AGENT_ADDRESS,MANAGING_OFFICE,AGREEMENT_PERIOD,NOTICE_PERIOD,TERMS_OF_PAYMENT,VESSEL_ATTEN_FEES_SSF,VESSEL_ATTEN_FEES_NON_SSF,SUPERVISION_FEES_SSF,SUPERVISION_FEES_NON_SSF,GST_SSF,GST_NON_SSF,DARDANELLES_IN_SSF,DARDANELLES_IN_NON_SSF,DARDANELLES_OUT_SSF,DARDANELLES_OUT_NON_SSF,COMMUNICATIONS_DARDANELLES_IN_SSF,COMMUNICATIONS_DARDANELLES_IN_NON_SSF,COMMUNICATIONS_DARDANELLES_OUT_SSF,COMMUNICATIONS_DARDANELLES_OUT_NON_SSF,INFORMATION_SERVICE_FEES_SSF,INFORMATION_SERVICE_FEES_NON_SSF,BERTHING_FACILITATE_FEES_SSF,BERTHING_FACILITATE_FEES_NON_SSF,ADMINISTRATIVE_FEE_SSF, ADMINISTRATIVE_FEE_NON_SSF,export_laden_basics_payment,export_empty_basics_payment,import_laden_basics_payment,import_empty_basics_payment,EXPORT_LADEN_SSF,EXPORT_LADEN_NON_SSF,EXPORT_EMPTY_SSF,EXPORT_EMPTY_NON_SSF,IMPORT_LADEN_SSF," + "IMPORT_LADEN_NON_SSF,IMPORT_EMPTY_SSF,IMPORT_EMPTY_NON_SSF,EXPORT_LADEN_TWENTY, EXPORT_LADEN_FOURTY, EXPORT_EMPTY_TWENTY, EXPORT_EMPTY_FOURTY, IMPORT_LADEN_TWENTY, IMPORT_LADEN_FOURTY, IMPORT_EMPTY_TWENTY, IMPORT_EMPTY_FOURTY, TRANS_EXPORT_LADEN_TWENTY, TRANS_EXPORT_LADEN_FOURTY, TRANS_EXPORT_EMPTY_TWENTY, TRANS_EXPORT_EMPTY_FOURTY, TRANS_IMPORT_LADEN_TWENTY, TRANS_IMPORT_LADEN_FOURTY, TRANS_IMPORT_EMPTY_TWENTY, TRANS_IMPORT_EMPTY_FOURTY, " + "AGENCY_CONVEYANCE_SSF,AGENCY_CONVEYANCE_NON_SSF," + "AGENCY_CONVEY_BASIC_PAYMENT,AGENCY_COMMUNICATION_SSF,"
			+ "AGENCY_COMMUNICATION_NON_SSF,TRANSPORTATION_SUNDRIES_SSF,TRANSPORTATION_SUNDRIES_NON_SSF, STAMP_DUTY_POST_STAMPS_SSF, STAMP_DUTY_POST_STAMPS_NON_SSF, STAMP_DUTY_POST_STAMPS_BASIC_PAYMENT,AGENCY_COMM_BASIC_PAYMENT,TRANSPORTATION_SUNDRIES_BASIC_PAYMENT,OTHERS_SSF," + "OTHERS_NON_SSF,OTHERS_BASIC_PAYMENT,active,CURRENCY_CODE,TRANSHIPMENT_CURRENCY_CODE,SECTOR_CODE,INDEFINITE_DATE,CREATED_BY,CREATED_DATE,NOTICE_PERIOD_TYPE,port,"
					+ "spclexpLadenPaymentBasics,spclexpEmtyPaymentBasics,spclimpLadenPaymentBasics,spclimpEmptyPaymentBasics,spclexportLadenSSF,spclexportLadenNonSSF,spclexportEmptySSF,spclexportEmptyNonSSF,spclimportLadenSSF,spclimportLadenNonSSF,spclimportEmptySSF,spclimportEmptyNonSSF,effective_from,effective_to,tb_export_laden_ssf,tb_export_laden_non_ssf,tb_export_empty_ssf,tb_export_empty_non_ssf,tb_import_laden_ssf,tb_import_laden_non_ssf,tb_import_empty_ssf,tb_import_empty_non_ssf,tb_export_laden_basics_payment,tb_export_empty_basics_payment,tb_import_laden_basics_payment,tb_import_empty_basics_payment,slot_kill_import_basics_payment,slot_kill_export_basics_payment,slot_kill_import_ssf,slot_kill_import_non_ssf,slot_kill_export_ssf,slot_kill_export_non_ssf, CORRESPONDENCE_SSF, CORRESPONDENCE_NON_SSF, CORRESPONDENCE_BASIC_PAYMENT, CUSTOMS_CLEARANCE_SSF, CUSTOMS_CLEARANCE_NON_SSF, CUSTOMS_CLEARANCE_BASIC_PAYMENT, CAR_HIRE_SSF, CAR_HIRE_NON_SSF, CAR_HIRE_BASIC_PAYMENT) "
					+ "values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_date(?,'dd/mm/yyyy'),?,current_date,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) RETURNING agency_tariff_id ";

	public static String updateDate =" update agency_tariff set effective_from =? , effective_to =? where agency_tariff_id = ?";
	
	public static String insertTariff = "insert into agency_tariff(NAME_OF_AGENT," + "AGENT_ADDRESS,MANAGING_OFFICE,AGREEMENT_PERIOD,NOTICE_PERIOD," + "TERMS_OF_PAYMENT,VESSEL_ATTEN_FEES_SSF,VESSEL_ATTEN_FEES_NON_SSF," + "VESSEL_ATTEN_BASIC_PAYMENT,AGENCY_FEES_SSF,AGENCY_FEES_NON_SSF," + "export_laden_basics_payment,export_empty_basics_payment,import_laden_basics_payment,import_empty_basics_payment,EXPORT_LADEN_SSF,EXPORT_LADEN_NON_SSF," + "EXPORT_EMPTY_SSF,EXPORT_EMPTY_NON_SSF,IMPORT_LADEN_SSF," + "IMPORT_LADEN_NON_SSF,IMPORT_EMPTY_SSF,IMPORT_EMPTY_NON_SSF," + "AGENCY_CONVEYANCE_SSF,AGENCY_CONVEYANCE_NON_SSF,"
			+ "AGENCY_CONVEY_BASIC_PAYMENT,AGENCY_COMMUNICATION_SSF," + "AGENCY_COMMUNICATION_NON_SSF,AGENCY_COMM_BASIC_PAYMENT,OTHERS_SSF," + "OTHERS_NON_SSF,OTHERS_BASIC_PAYMENT,active,CURRENCY_CODE,SECTOR_CODE,PORT,INDEFINITE_DATE,CREATED_BY,CREATED_DATE,NOTICE_PERIOD_TYPE) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?," + "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'Y',?,?,?,?,to_date(?,'dd/mm/yyyy'),?,current_date,?,?)";

	public static String deleteAgencyTariffDetail = "delete from agency_tariff where active='Y' and agency_tariff_id = ?";

	public static String insertTariff1 = "insert into agency_tariff(NAME_OF_AGENT,AGENT_ADDRESS,MANAGING_OFFICE,AGREEMENT_PERIOD,NOTICE_PERIOD," + "TERMS_OF_PAYMENT,VESSEL_ATTEN_FEES_SSF,VESSEL_ATTEN_FEES_NON_SSF,VESSEL_ATTEN_BASIC_PAYMENT,AGENCY_FEES_SSF," + "AGENCY_FEES_NON_SSF,export_laden_basics_payment,export_empty_basics_payment,import_laden_basics_payment,import_empty_basics_payment,EXPORT_LADEN_SSF,EXPORT_LADEN_NON_SSF,EXPORT_EMPTY_SSF," + "EXPORT_EMPTY_NON_SSF,IMPORT_LADEN_SSF,IMPORT_LADEN_NON_SSF,IMPORT_EMPTY_SSF,IMPORT_EMPTY_NON_SSF,"
			+ "AGENCY_CONVEYANCE_SSF,AGENCY_CONVEYANCE_NON_SSF,AGENCY_CONVEY_BASIC_PAYMENT,AGENCY_COMMUNICATION_SSF,AGENCY_COMMUNICATION_NON_SSF," + "AGENCY_COMM_BASIC_PAYMENT,OTHERS_SSF,OTHERS_NON_SSF,OTHERS_BASIC_PAYMENT,active," + "CURRENCY_CODE,SECTOR_CODE,PORT,VOYAGE,DEFINITE_FROM," + "DEFINITE_TO,CREATED_BY,CREATED_DATE,NOTICE_PERIOD_TYPE) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,'Y',?,?,?,?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,current_date,?)";

	public static String sAgencyTariffDetail1 = "insert into agency_tariff(NAME_OF_AGENT," + "AGENT_ADDRESS,MANAGING_OFFICE,AGREEMENT_PERIOD,NOTICE_PERIOD," + "TERMS_OF_PAYMENT,VESSEL_ATTEN_FEES_SSF,VESSEL_ATTEN_FEES_NON_SSF,SUPERVISION_FEES_SSF,SUPERVISION_FEES_NON_SSF,GST_SSF,GST_NON_SSF,DARDANELLES_IN_SSF,DARDANELLES_IN_NON_SSF,DARDANELLES_OUT_SSF,DARDANELLES_OUT_NON_SSF,COMMUNICATIONS_DARDANELLES_IN_SSF,COMMUNICATIONS_DARDANELLES_IN_NON_SSF,COMMUNICATIONS_DARDANELLES_OUT_SSF,COMMUNICATIONS_DARDANELLES_OUT_NON_SSF,INFORMATION_SERVICE_FEES_SSF,INFORMATION_SERVICE_FEES_NON_SSF,BERTHING_FACILITATE_FEES_SSF,BERTHING_FACILITATE_FEES_NON_SSF, ADMINISTRATIVE_FEE_SSF, ADMINISTRATIVE_FEE_NON_SSF," + "export_laden_basics_payment,export_empty_basics_payment,import_laden_basics_payment,import_empty_basics_payment,EXPORT_LADEN_SSF,EXPORT_LADEN_NON_SSF," + "EXPORT_EMPTY_SSF,EXPORT_EMPTY_NON_SSF,IMPORT_LADEN_SSF," + "IMPORT_LADEN_NON_SSF,IMPORT_EMPTY_SSF,IMPORT_EMPTY_NON_SSF,EXPORT_LADEN_TWENTY, EXPORT_LADEN_FOURTY, EXPORT_EMPTY_TWENTY, EXPORT_EMPTY_FOURTY, IMPORT_LADEN_TWENTY, IMPORT_LADEN_FOURTY, IMPORT_EMPTY_TWENTY, IMPORT_EMPTY_FOURTY, TRANS_EXPORT_LADEN_TWENTY, TRANS_EXPORT_LADEN_FOURTY, TRANS_EXPORT_EMPTY_TWENTY, TRANS_EXPORT_EMPTY_FOURTY, TRANS_IMPORT_LADEN_TWENTY, TRANS_IMPORT_LADEN_FOURTY, TRANS_IMPORT_EMPTY_TWENTY, TRANS_IMPORT_EMPTY_FOURTY, " + "AGENCY_CONVEYANCE_SSF,AGENCY_CONVEYANCE_NON_SSF," + "AGENCY_CONVEY_BASIC_PAYMENT,AGENCY_COMMUNICATION_SSF,"
			+ "AGENCY_COMMUNICATION_NON_SSF,TRANSPORTATION_SUNDRIES_SSF,TRANSPORTATION_SUNDRIES_NON_SSF, STAMP_DUTY_POST_STAMPS_SSF, STAMP_DUTY_POST_STAMPS_NON_SSF, STAMP_DUTY_POST_STAMPS_BASIC_PAYMENT,AGENCY_COMM_BASIC_PAYMENT,TRANSPORTATION_SUNDRIES_BASIC_PAYMENT,OTHERS_SSF," + "OTHERS_NON_SSF,OTHERS_BASIC_PAYMENT,active,CURRENCY_CODE,TRANSHIPMENT_CURRENCY_CODE,SECTOR_CODE," + "DEFINITE_FROM,DEFINITE_TO,CREATED_BY,CREATED_DATE,NOTICE_PERIOD_TYPE,port,effective_from,effective_to,slot_kill_import_basics_payment,slot_kill_export_basics_payment,slot_kill_import_ssf,slot_kill_import_non_ssf,slot_kill_export_ssf,slot_kill_export_non_ssf, CORRESPONDENCE_SSF, CORRESPONDENCE_NON_SSF, CORRESPONDENCE_BASIC_PAYMENT, CUSTOMS_CLEARANCE_SSF, CUSTOMS_CLEARANCE_NON_SSF, CUSTOMS_CLEARANCE_BASIC_PAYMENT, CAR_HIRE_SSF, CAR_HIRE_NON_SSF, CAR_HIRE_BASIC_PAYMENT) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?," + "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,current_date,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) RETURNING agency_tariff_id ";

	public static String sAgencyTariffDetailLumpSum = "insert into agency_tariff(NAME_OF_AGENT, AGENT_ADDRESS, MANAGING_OFFICE, AGREEMENT_PERIOD, NOTICE_PERIOD," + "TERMS_OF_PAYMENT,CURRENCY_CODE,TRANSHIPMENT_CURRENCY_CODE,INDEFINITE_DATE,AGENCY_LUMP_SUM_PAYMENT,LUMP_SUM_AMT,active, NOTICE_PERIOD_TYPE,port) values (?,?,?,?,?,?,?,?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?)";

	public static String sAgencyTariffDetailLumpSumDefinite = "insert into agency_tariff(NAME_OF_AGENT, AGENT_ADDRESS, MANAGING_OFFICE, AGREEMENT_PERIOD, NOTICE_PERIOD," + "TERMS_OF_PAYMENT,CURRENCY_CODE,TRANSHIPMENT_CURRENCY_CODE,DEFINITE_FROM,DEFINITE_TO,AGENCY_LUMP_SUM_PAYMENT,LUMP_SUM_AMT,active, NOTICE_PERIOD_TYPE,port) values (?,?,?,?,?,?,?,?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,?,?,?,?)";

	public static String selectMlo = "select name_of_agent from agency_tariff " + "where agency_tariff_id = ? and active = 'Y'";

	// Updates the active as No if it exists already
	public static String updateMlo = "update  agency_tariff set active = 'N' " + "where name_of_agent=?  and port=? and active ='Y'";
	public static String DIABLE_AGENCY_TARIFF = "update  agency_tariff set active = 'N' " + "where agency_tariff_id =?  and active ='Y'";

	public static String sUpdateAgencyTariffDetail = "UPDATE agency_tariff SET MANAGING_OFFICE=?,AGREEMENT_PERIOD=?,NOTICE_PERIOD=?,TERMS_OF_PAYMENT=?,VESSEL_ATTEN_FEES_SSF=?,VESSEL_ATTEN_FEES_NON_SSF=?,SUPERVISION_FEES_SSF=?,SUPERVISION_FEES_NON_SSF=?,GST_SSF=?,GST_NON_SSF=?,DARDANELLES_IN_SSF=?,DARDANELLES_IN_NON_SSF=?,DARDANELLES_OUT_SSF=?,DARDANELLES_OUT_NON_SSF=?,COMMUNICATIONS_DARDANELLES_IN_SSF=?,COMMUNICATIONS_DARDANELLES_IN_NON_SSF=?,COMMUNICATIONS_DARDANELLES_OUT_SSF=?,COMMUNICATIONS_DARDANELLES_OUT_NON_SSF=?,INFORMATION_SERVICE_FEES_SSF=?,INFORMATION_SERVICE_FEES_NON_SSF=?,BERTHING_FACILITATE_FEES_SSF=?,BERTHING_FACILITATE_FEES_NON_SSF=?,ADMINISTRATIVE_FEE_SSF=?,ADMINISTRATIVE_FEE_NON_SSF=?,VESSEL_ATTEN_BASIC_PAYMENT=?,AGENCY_FEES_SSF=?,AGENCY_FEES_NON_SSF=?,export_laden_basics_payment=?,export_empty_basics_payment=?,import_laden_basics_payment=?,import_empty_basics_payment=?,EXPORT_LADEN_SSF=?,EXPORT_LADEN_NON_SSF=?,EXPORT_EMPTY_SSF=?,EXPORT_EMPTY_NON_SSF=?,IMPORT_LADEN_SSF=?,IMPORT_LADEN_NON_SSF=?,IMPORT_EMPTY_SSF=?,IMPORT_EMPTY_NON_SSF=?,EXPORT_LADEN_TWENTY=?, EXPORT_LADEN_FOURTY=?, EXPORT_EMPTY_TWENTY=?, EXPORT_EMPTY_FOURTY=?, IMPORT_LADEN_TWENTY=?, IMPORT_LADEN_FOURTY=?, IMPORT_EMPTY_TWENTY=?, IMPORT_EMPTY_FOURTY=?, TRANS_EXPORT_LADEN_TWENTY=?, TRANS_EXPORT_LADEN_FOURTY=?, TRANS_EXPORT_EMPTY_TWENTY=?, TRANS_EXPORT_EMPTY_FOURTY=?, TRANS_IMPORT_LADEN_TWENTY=?, TRANS_IMPORT_LADEN_FOURTY=?, TRANS_IMPORT_EMPTY_TWENTY=?, TRANS_IMPORT_EMPTY_FOURTY=?, AGENCY_CONVEYANCE_SSF=?,AGENCY_CONVEYANCE_NON_SSF=?,AGENCY_CONVEY_BASIC_PAYMENT=?,AGENCY_COMMUNICATION_SSF=?,AGENCY_COMMUNICATION_NON_SSF=?,TRANSPORTATION_SUNDRIES_SSF=?,TRANSPORTATION_SUNDRIES_NON_SSF=?,STAMP_DUTY_POST_STAMPS_SSF=?,STAMP_DUTY_POST_STAMPS_NON_SSF=?,STAMP_DUTY_POST_STAMPS_BASIC_PAYMENT=?,AGENCY_COMM_BASIC_PAYMENT=?,TRANSPORTATION_SUNDRIES_BASIC_PAYMENT=?,OTHERS_SSF=?,"
			+ "OTHERS_NON_SSF=?,OTHERS_BASIC_PAYMENT=?,CURRENCY_CODE=?, TRANSHIPMENT_CURRENCY_CODE=?, effective_from =TO_DATE(?, 'DD-MM-YYYY'),effective_TO=TO_DATE (?, 'DD-MM-YYYY'),port=?,tb_export_laden_basics_payment=?,tb_export_empty_basics_payment=?,tb_import_laden_basics_payment=?,tb_import_empty_basics_payment=?,tb_export_laden_ssf=?,tb_export_laden_non_ssf=?,tb_export_empty_ssf=?,tb_export_empty_non_ssf=?,tb_import_laden_ssf=?,tb_import_laden_non_ssf=?,tb_import_empty_ssf=?,tb_import_empty_non_ssf=?,slot_kill_import_basics_payment=?,slot_kill_export_basics_payment=?,slot_kill_import_ssf=?,slot_kill_import_non_ssf=?,slot_kill_export_ssf=?,slot_kill_export_non_ssf=?, CORRESPONDENCE_SSF=?, CORRESPONDENCE_NON_SSF=?, CORRESPONDENCE_BASIC_PAYMENT=?, CUSTOMS_CLEARANCE_SSF=?, CUSTOMS_CLEARANCE_NON_SSF=?, CUSTOMS_CLEARANCE_BASIC_PAYMENT=?, CAR_HIRE_SSF=?, CAR_HIRE_NON_SSF=?, CAR_HIRE_BASIC_PAYMENT=? WHERE agency_tariff_id=?";

	public static String sUpdateAgencyTariffDetail1 = "UPDATE agency_tariff SET MANAGING_OFFICE=?,AGREEMENT_PERIOD=?,NOTICE_PERIOD=?,TERMS_OF_PAYMENT=?,VESSEL_ATTEN_FEES_SSF=?,VESSEL_ATTEN_FEES_NON_SSF=?,SUPERVISION_FEES_SSF=?,SUPERVISION_FEES_NON_SSF=?,GST_SSF=?,GST_NON_SSF=?,DARDANELLES_IN_SSF=?,DARDANELLES_IN_NON_SSF=?,DARDANELLES_OUT_SSF=?,DARDANELLES_OUT_NON_SSF=?,COMMUNICATIONS_DARDANELLES_IN_SSF=?,COMMUNICATIONS_DARDANELLES_IN_NON_SSF=?,COMMUNICATIONS_DARDANELLES_OUT_SSF=?,COMMUNICATIONS_DARDANELLES_OUT_NON_SSF=?,INFORMATION_SERVICE_FEES_SSF=?,INFORMATION_SERVICE_FEES_NON_SSF=?,BERTHING_FACILITATE_FEES_SSF=?,BERTHING_FACILITATE_FEES_NON_SSF=?,ADMINISTRATIVE_FEE_SSF=?,ADMINISTRATIVE_FEE_NON_SSF=?,VESSEL_ATTEN_BASIC_PAYMENT=?,AGENCY_FEES_SSF=?,AGENCY_FEES_NON_SSF=?,export_laden_basics_payment=?,export_empty_basics_payment=?,import_laden_basics_payment=?,import_empty_basics_payment=?,EXPORT_LADEN_SSF=?,EXPORT_LADEN_NON_SSF=?,EXPORT_EMPTY_SSF=?,EXPORT_EMPTY_NON_SSF=?,IMPORT_LADEN_SSF=?,IMPORT_LADEN_NON_SSF=?,IMPORT_EMPTY_SSF=?,IMPORT_EMPTY_NON_SSF=?,EXPORT_LADEN_TWENTY=?, EXPORT_LADEN_FOURTY=?, EXPORT_EMPTY_TWENTY=?, EXPORT_EMPTY_FOURTY=?, IMPORT_LADEN_TWENTY=?, IMPORT_LADEN_FOURTY=?, IMPORT_EMPTY_TWENTY=?, IMPORT_EMPTY_FOURTY=?, TRANS_EXPORT_LADEN_TWENTY=?, TRANS_EXPORT_LADEN_FOURTY=?, TRANS_EXPORT_EMPTY_TWENTY=?, TRANS_EXPORT_EMPTY_FOURTY=?, TRANS_IMPORT_LADEN_TWENTY=?, TRANS_IMPORT_LADEN_FOURTY=?, TRANS_IMPORT_EMPTY_TWENTY=?, TRANS_IMPORT_EMPTY_FOURTY=?, AGENCY_CONVEYANCE_SSF=?,AGENCY_CONVEYANCE_NON_SSF=?,AGENCY_CONVEY_BASIC_PAYMENT=?,AGENCY_COMMUNICATION_SSF=?,AGENCY_COMMUNICATION_NON_SSF=?,TRANSPORTATION_SUNDRIES_SSF=?,TRANSPORTATION_SUNDRIES_NON_SSF=?,STAMP_DUTY_POST_STAMPS_SSF=?,STAMP_DUTY_POST_STAMPS_NON_SSF=?,STAMP_DUTY_POST_STAMPS_BASIC_PAYMENT=?,AGENCY_COMM_BASIC_PAYMENT=?,TRANSPORTATION_SUNDRIES_BASIC_PAYMENT=?,OTHERS_SSF=?,"
			+ "OTHERS_NON_SSF=?,OTHERS_BASIC_PAYMENT=?,CURRENCY_CODE=?, TRANSHIPMENT_CURRENCY_CODE=?, effective_FROM=TO_DATE (?, 'DD-MM-YYYY'),effective_TO=TO_DATE (?, 'DD-MM-YYYY'),port=?,tb_export_laden_basics_payment=?,tb_export_empty_basics_payment=?,tb_import_laden_basics_payment=?,tb_import_empty_basics_payment=?,tb_export_laden_ssf=?,tb_export_laden_non_ssf=?,tb_export_empty_ssf=?,tb_export_empty_non_ssf=?,tb_import_laden_ssf=?,tb_import_laden_non_ssf=?,tb_import_empty_ssf=?,tb_import_empty_non_ssf=?,slot_kill_import_basics_payment=?,slot_kill_export_basics_payment=?,slot_kill_import_ssf=?,slot_kill_import_non_ssf=?,slot_kill_export_ssf=?,slot_kill_export_non_ssf=?, CORRESPONDENCE_SSF=?, CORRESPONDENCE_NON_SSF=?, CORRESPONDENCE_BASIC_PAYMENT=?, CUSTOMS_CLEARANCE_SSF=?, CUSTOMS_CLEARANCE_NON_SSF=?, CUSTOMS_CLEARANCE_BASIC_PAYMENT=?, CAR_HIRE_SSF=?, CAR_HIRE_NON_SSF=?, CAR_HIRE_BASIC_PAYMENT=? WHERE agency_tariff_id=?";

	public static String getMloList = "   select mlo_code agentCode,mlo_short_name agentName from mlo_master where mlo_active='Y' order by mlo_short_name  ";

	public static String getSlotList = "select mlo_code agentCode,mlo_short_name agentName from mlo_master where slot_type='Y'";

	public static String insertMloCode = "insert into mlo_agency_tariff_mapping (AGENTCODE,MLO_CODE,agency_tariff_id) values (?,?,?) ";
	
	public static String insertExcludeMloCode= "insert into agency_tariff_portwise_cust_exclude (id,port,customer_code,customer_shortname) values (?,?,?,?)" ;

	public static String insertSlotCode = "insert into slot_agencytariff_mapping (AGENT_CODE,SLOT_CODE,agency_tariff_id) values (?,?,?) ";
	
	public static String insertSpcltariffCustomer = "insert into agency_tariff_spcltariff_cust (id , port,customer_code , customer_short_name) values (?,?,?,?) " ;

	public static String sGetPOL = "Select POL from POL_AGENCY_TARIFF_MAPPING where agency_tariff_id=?";

	public static String sGetMLOCode = "Select customer_code customer from agency_tariff_portwise_cust_exclude where id=?";

	public static String sGetSlotCode = "Select SLOT_CODE slot from slot_agencytariff_mapping where agency_tariff_id=?";
	
	public static String sGetSpcltariffCustomer = "Select customer_code spclcustomerCodes from agency_tariff_spcltariff_cust where id=?";

	public static String deleteExcludeMlo  = "  delete from agency_tariff_portwise_cust_exclude where id=?";

	public static String deleteMloCodes = "delete from mlo_agency_tariff_mapping where agency_tariff_id = ?";

	public static String deletePol = "delete from POL_AGENCY_TARIFF_MAPPING where agency_tariff_id = ?";

	public static String deleteSlotCodes = "delete from slot_agencytariff_mapping where agency_tariff_id = ?";

	public static String GET_AGREE_PERIOD = "select AGREEMENT_PERIOD,port from agency_tariff where agency_tariff_id=? and active='Y'";
	public static String GET_AGENCY_TARIFF_ID="select max(agency_tariff_id) as agency_tariff_id from agency_tariff ";

	public static String copyTariffAgree = "insert into agency_tariff(NAME_OF_AGENT,AGENT_ADDRESS,MANAGING_OFFICE,AGREEMENT_PERIOD,NOTICE_PERIOD, " + " TERMS_OF_PAYMENT,VESSEL_ATTEN_FEES_SSF,VESSEL_ATTEN_FEES_NON_SSF, " + " export_laden_basics_payment,export_empty_basics_payment,import_laden_basics_payment,import_empty_basics_payment,EXPORT_LADEN_SSF,EXPORT_LADEN_NON_SSF, " + " EXPORT_EMPTY_SSF,EXPORT_EMPTY_NON_SSF,IMPORT_LADEN_SSF, " + " IMPORT_LADEN_NON_SSF,IMPORT_EMPTY_SSF,IMPORT_EMPTY_NON_SSF, "
			+ " AGENCY_CONVEYANCE_SSF,AGENCY_CONVEYANCE_NON_SSF,AGENCY_CONVEY_BASIC_PAYMENT,AGENCY_COMMUNICATION_SSF,AGENCY_COMMUNICATION_NON_SSF,AGENCY_COMM_BASIC_PAYMENT,OTHERS_SSF, " + " OTHERS_NON_SSF,OTHERS_BASIC_PAYMENT,active,CURRENCY_CODE,SECTOR_CODE,PORT,VOYAGE,DEFINITE_FROM,DEFINITE_TO,CREATED_BY,CREATED_DATE,NOTICE_PERIOD_TYPE,agency_lump_sum_payment,lump_sum_amt) " + " select ?,AGENT_ADDRESS,MANAGING_OFFICE,AGREEMENT_PERIOD,NOTICE_PERIOD, " + " TERMS_OF_PAYMENT,VESSEL_ATTEN_FEES_SSF,VESSEL_ATTEN_FEES_NON_SSF, "
			+ " export_laden_basics_payment,export_empty_basics_payment,import_laden_basics_payment,import_empty_basics_payment,EXPORT_LADEN_SSF,EXPORT_LADEN_NON_SSF, " + " EXPORT_EMPTY_SSF,EXPORT_EMPTY_NON_SSF,IMPORT_LADEN_SSF, " + " IMPORT_LADEN_NON_SSF,IMPORT_EMPTY_SSF,IMPORT_EMPTY_NON_SSF, " + " AGENCY_CONVEYANCE_SSF,AGENCY_CONVEYANCE_NON_SSF,AGENCY_CONVEY_BASIC_PAYMENT, " + " AGENCY_COMMUNICATION_SSF,AGENCY_COMMUNICATION_NON_SSF,AGENCY_COMM_BASIC_PAYMENT,OTHERS_SSF, " + " OTHERS_NON_SSF,OTHERS_BASIC_PAYMENT,active,CURRENCY_CODE,SECTOR_CODE,PORT,VOYAGE, " + " DEFINITE_FROM,DEFINITE_TO,CREATED_BY,CREATED_DATE,NOTICE_PERIOD_TYPE,agency_lump_sum_payment,lump_sum_amt "
			+ " from agency_tariff where agency_tariff_id =? and active ='Y' ";

	public static String copyTariff = "insert into agency_tariff(NAME_OF_AGENT, " + " AGENT_ADDRESS,MANAGING_OFFICE,AGREEMENT_PERIOD,NOTICE_PERIOD, " + " TERMS_OF_PAYMENT,VESSEL_ATTEN_FEES_SSF,VESSEL_ATTEN_FEES_NON_SSF, " + " export_laden_basics_payment,export_empty_basics_payment,import_laden_basics_payment,import_empty_basics_payment,EXPORT_LADEN_SSF,EXPORT_LADEN_NON_SSF, " + " EXPORT_EMPTY_SSF,EXPORT_EMPTY_NON_SSF,IMPORT_LADEN_SSF, " + " IMPORT_LADEN_NON_SSF,IMPORT_EMPTY_SSF,IMPORT_EMPTY_NON_SSF, "
			+ " AGENCY_CONVEYANCE_SSF,AGENCY_CONVEYANCE_NON_SSF,AGENCY_CONVEY_BASIC_PAYMENT,AGENCY_COMMUNICATION_SSF,AGENCY_COMMUNICATION_NON_SSF,AGENCY_COMM_BASIC_PAYMENT,OTHERS_SSF, " + " OTHERS_NON_SSF,OTHERS_BASIC_PAYMENT,active,CURRENCY_CODE,SECTOR_CODE,PORT,VOYAGE,INDEFINITE_DATE,CREATED_BY,CREATED_DATE,NOTICE_PERIOD_TYPE) " + " select ?,AGENT_ADDRESS,MANAGING_OFFICE,AGREEMENT_PERIOD,NOTICE_PERIOD, " + " TERMS_OF_PAYMENT,VESSEL_ATTEN_FEES_SSF,VESSEL_ATTEN_FEES_NON_SSF, " + " export_laden_basics_payment,export_empty_basics_payment,import_laden_basics_payment,import_empty_basics_payment,EXPORT_LADEN_SSF,EXPORT_LADEN_NON_SSF, "
			+ " EXPORT_EMPTY_SSF,EXPORT_EMPTY_NON_SSF,IMPORT_LADEN_SSF, " + " IMPORT_LADEN_NON_SSF,IMPORT_EMPTY_SSF,IMPORT_EMPTY_NON_SSF, " + " AGENCY_CONVEYANCE_SSF,AGENCY_CONVEYANCE_NON_SSF,AGENCY_CONVEY_BASIC_PAYMENT, " + " AGENCY_COMMUNICATION_SSF,AGENCY_COMMUNICATION_NON_SSF,AGENCY_COMM_BASIC_PAYMENT,OTHERS_SSF, " + " OTHERS_NON_SSF,OTHERS_BASIC_PAYMENT,active,CURRENCY_CODE,SECTOR_CODE,PORT,VOYAGE, " + " INDEFINITE_DATE,CREATED_BY,CREATED_DATE,NOTICE_PERIOD_TYPE " + " from agency_tariff where agency_tariff_id =? and active ='Y' ";

	public static String COPY_MLO_MAPPING = " INSERT INTO mlo_agency_tariff_mapping " + " select ?,MLO_CODE,? from mlo_agency_tariff_mapping where agency_tariff_id=?";

	public static String COPY_SLOT_MAPPING = "INSERT INTO slot_agencytariff_mapping " + " select ?,SLOT_CODE,? from slot_agencytariff_mapping where agency_tariff_id=?";
	
	public static String COPY_EXTRA_CHARGE="INSERT INTO EXTRA_FEES_AGENCY_TARIFF  select ?,extra_charge_name,extra_amount,? from EXTRA_FEES_AGENCY_TARIFF where agency_tariff_id=?";

	public static String insertPolCode = "insert into POL_AGENCY_TARIFF_MAPPING (AGENT_CODE,POL) values (?,?)";

	public static String CopyPolCode = "INSERT INTO POL_AGENCY_TARIFF_MAPPING " + " select ?,POL from POL_AGENCY_TARIFF_MAPPING where AGENT_CODE=?";

	public static String insertExtraCharges = "INSERT INTO EXTRA_FEES_AGENCY_TARIFF (AGENT_CODE,EXTRA_AMOUNT,EXTRA_CHARGE_NAME,agency_tariff_id)values(?,?,?,?)";

	public static String deleteExtraCharges = "delete from EXTRA_FEES_AGENCY_TARIFF where agency_tariff_id = ?";
	
	public static String deleteSpclCharges = " delete from agency_tariff_spcltariff_cust where id = ?";

	public static String sGetExtraCharge = "Select EXTRA_AMOUNT,EXTRA_CHARGE_NAME from EXTRA_FEES_AGENCY_TARIFF where agency_tariff_id = ? ";
	
	public static final String SELECT_AGENT_COMISSION_LIST =
			 " with a as ( "+
					 " select distinct l.voyage_id,pol, "+
					 "  port_sequence, sailing_dt::date sailing_dt ,vessel_name,sector_code  from loading_summary l inner join voyage v on l.voyage_id=v.voyage_id   "+   
					 " inner join vessel_master vm on vm.vessel_code=v.vessel_id inner join sector_master on sector_code=sector_id  "+
					 " ),     "+
					 " b as ( "+
					 " select name_of_agent,currency_code,mty_imports,laden_imports,mty_exports,laden_exports,total_mty_imports,"+
					 " total_mty_exports,total_laden_imports,total_laden_exports,  AC.voyage,AC.port_sequence,AC.port     "+
					 " from agency_tariff_calc AC inner join agency_tariff AT on AC.port=AT.port and AT.active='Y'"+
					 " ),"+
					 " c as ("+
					 " select value::numeric,a.sailing_dt::date,b.currency_code  from exchange_rate_table ex inner join a on  ex. ex_date::date=a.sailing_dt::date inner join b on currency=b.currency_code "+
					 " )"+
					 " select name_of_agent,mlo_name as agentCode,sector_code sectorCode,vessel_name vesselName,voyage_id voyageId,pol,b.port_sequence, to_char(a.sailing_dt,'dd/mm/yyyy') sailingDate ,   "+   
					 " value::numeric as exRate,mty_imports emptyImport,laden_imports ladenImport,total_mty_imports+total_laden_imports as importTotalUSD,  "+   
					 " total_mty_imports+total_laden_imports*value importTotalINR,mty_exports emptyExport,laden_exports ladenExport,     "+
					 " total_mty_exports+total_laden_exports exportTotalUSD,total_mty_exports+total_laden_exports*value as exportTotalINR,"+
					 " 0 importSlot,0 exportSlot,0 totalSlotUSD,0 totalSlotINR    "+ 
				 " from a,b,c,mlo_master where a.voyage_id=b.voyage and a.port_sequence=b.port_sequence  "+
				 " and a.sailing_dt::date=c.sailing_dt::date and c.currency_code=b.currency_code and mlo_master.mlo_code=name_of_agent ? order by sailing_dt,voyage_id,b.port_sequence asc ";
			
			
			
			/*"with a as (select distinct l.voyage_id,pol,"
			+ "port_sequence, sailing_dt::date sailing_dt ,vessel_name,sector_code,value::numeric from loading_summary l inner join voyage v on l.voyage_id=v.voyage_id  "
			+ "inner join vessel_master vm on vm.vessel_code=v.vessel_id inner join sector_master on sector_code=sector_id "
			+ "inner join exchange_rate_table ex on l.sailing_dt::date=ex. ex_date::date  and currency='INR'), "
			+ "b as (select mty_imports,laden_imports,mty_exports,laden_exports,total_mty_imports,"
			+ "total_mty_exports,total_laden_imports,total_laden_exports, voyage,port_sequence,port "
			+ "from agency_tariff_calc ) "
			+ "select sector_code sectorCode,vessel_name vesselName,voyage_id voyageId,pol,b.port_sequence, to_char(sailing_dt,'dd/mm/yyyy') sailingDate ,  "
			+ "value::numeric as exRate,mty_imports emptyImport,laden_imports ladenImport,total_mty_imports+total_laden_imports as importTotalUSD, "
			+ "total_mty_imports+total_laden_imports*value importTotalINR,mty_exports emptyExport,laden_exports ladenExport, "
			+ "total_mty_exports+total_laden_exports exportTotalUSD,total_mty_exports+total_laden_exports*value as exportTotalINR,"
			+ "0 importSlot,0 exportSlot,0 totalSlotUSD,0 totalSlotINR "
			+ "from a,b where a.voyage_id=b.voyage and a.port_sequence=b.port_sequence  and "
			+ "sailing_dt::date  between   to_date(?,'dd/mm/yyyy')  and  "
			+ "to_date(?,'dd/mm/yyyy') "
			+ "order by sailing_dt,voyage_id,b.port_sequence asc";*/
	
	public static final String SELECT_AGENT_LIST="select distinct vendor_code as id,vendor_name as text from agency_tariff inner join vendor_master m on vendor_code=name_of_agent  "
			+ "where active='Y' and nullif(name_of_agent,'') is not null and vendor_active = 'Y' order by vendor_name";

//	public static final String INSERT_FILES = "insert into agency_tariff_files(agencyTariffId,file_name,file_path) values(?,?,?)";

//	public static final String getFileList = "select file_name as filename,agencyTariffId agencyTariffId from agency_tariff_files where agencyTariffId= ? ";

//	public static final String delete_Files = "delete from agency_tariff_files where agencyTariffId = ? and file_name=?";

	public static final String GET_vendor_code = "select vendor_code  from vendor_master where acct_head_code = ? ";

	public static final String GET_agency_tariff_id = "SELECT max(agency_tariff_id)  as agency_tariff_id FROM agency_tariff WHERE name_of_agent = ? and port = ? ;"; 
			
			/*" select * from ( "+
			" 	select distinct mlo_code as id,mlo_name as text from agency_tariff inner join mlo_master m on mlo_code=name_of_agent  where active='Y' and nullif(name_of_agent,'') is not null "+ 
			" 	union "+
			" 	select distinct vendor_code as id,vendor_name as text from vendor_master inner join agency_tariff on vendor_code=name_of_agent where active='Y' and nullif(name_of_agent,'') is not null "+
			" 	) t "+
			" 	 order by text ";*/
	
	public static String getLineQuery="select distinct line_code as id, line_code as text  from trans_discharge_load";
	
	public static String GET_COMPANY = " select distinct mh.company_code as id, cm.company_code||'-'||cm.short_name as text from mda_hdr mh inner join company_master cm on cm.company_code = mh.company_code "
			+ " where supplier_code in (select distinct acct_head_code from vendor_agent_mapping where vendor_code = ?) and mh.company_code not in ('C0003') order by mh.company_code asc ";
	
	public static String GET_PORT = "select distinct atc.port as id, atc.port as text from agency_tariff_calc atc inner join agency_tariff at on at.port = atc.port "
			+ " inner join vendor_agent_mapping vam on vam.vendor_code = at.name_of_agent where name_of_agent = ? and null_or_empty(atc.port)=false ";

	public static String GET_SECTOR = "select distinct sector_code as id, sector_code as text  from sector_master where sec_company_code =? ";
	
//	public static String GET_AGENCY_TARIFF_REFRESH_VOYAGE_LIST = " with a as(select distinct voyage_code from estimates where status = 'A' order by voyage_code), "
//			+ " b as(select distinct lo.voyage_id,pol,port_sequence,pod,pod_seq,MAX(loading_id) loading_id from loading_summary lo, voyage vy where lo.voyage_id = vy.voyage_id "
//			+ " and activity_code in ('A0001') and sector_id not in ('IWCS','SMILE','CCG SERVICE') and loading_id in (select loading_id from loading_summary "
//			+ " where coalesce(estimated, 'N') = 'N') and approved_dt :: date >= '2023-02-01' and loading_id not in ( select loading_id  from pq_estimate_missed_charges_own) "
//			+ " and lo.slot_code ='BA1000' and lo.voyage_id in (select voyage from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y') "
//			+ " group by lo.voyage_id,pol,port_sequence,pod,pod_seq order by lo.voyage_id,pol,port_sequence) "
//			+ " select distinct voyage_id as voyage from b where voyage_id not in (select * from a) ";
	
//	public static String GET_AGENCY_TARIFF_REFRESH_VOYAGE_LIST = " with a as(select distinct voyage_code from estimates where status = 'A' order by voyage_code), " 
//			+ " b as(select distinct v.voyage_id, from_port_id, vp.port_sequence::varchar from voyage v inner join voyage_port vp on vp.voyage_id = v.voyage_id " 
//			+ " inner join loading_summary lo on lo.voyage_id = v.voyage_id where v.voyage_id in (select voyage from voyage_rvc_review_command " 
//			+ " where null_or_empty(approve_status,'N')='Y') and is_next_voyage <> 'Y' and sector_id not in ('IWCS','SMILE','CCG SERVICE') " 
//			+ " and lo.approved_dt::date >= '2023-11-01' and third_party = 'S' order by v.voyage_id, port_sequence asc) " 
//			+ " select distinct voyage_id from b where voyage_id not in (select * from a) ";
	
//	public static String GET_AGENCY_TARIFF_REFRESH_VOYAGE_LIST = " with a as (select distinct v.voyage_id, from_port_id, vp.port_sequence::varchar from voyage v inner join voyage_port vp on vp.voyage_id = v.voyage_id " 
//			+ " inner join loading_summary lo on lo.voyage_id = v.voyage_id where v.voyage_id in (select voyage from voyage_rvc_review_command " 
//			+ " where null_or_empty(approve_status,'N')='Y') and is_next_voyage <> 'Y' and sector_id not in ('IWCS','SMILE','CCG SERVICE') " 
//			+ " and lo.voyage_id in (select distinct voyage_no from actual_voyage_time, voyage where completion_date is not null and actual_voyage_time.voyage_no = voyage.voyage_id) " 
//			+ " and lo.approved_dt::date >= '2023-12-17' and third_party = 'S' and activity_code not in ('A0002','A0003') and lo.slot_code ='BA1000' order by v.voyage_id, port_sequence asc) "
//			+ " ,b as (select distinct v.voyage_id, from_port_id, vp.port_sequence::varchar from voyage v inner join voyage_port vp on vp.voyage_id = v.voyage_id " 
//			+ " inner join loading_summary lo on lo.voyage_id = v.voyage_id where v.voyage_id in (select voyage from voyage_rvc_review_command " 
//			+ " where null_or_empty(approve_status,'N')='Y') and is_next_voyage <> 'Y' and sector_id not in ('IWCS','SMILE','CCG SERVICE') " 
//			+ " and lo.voyage_id in (select distinct voyage_no from actual_voyage_time, voyage where completion_date is not null and actual_voyage_time.voyage_no = voyage.voyage_id) " 
//			+ " and lo.approved_dt::date >= '2023-12-24' and third_party = 'S' and activity_code in ('A0002') and vessel_optr = 'MARSALINER' and lo.slot_code ='BA1000' order by v.voyage_id, port_sequence asc) "
//			+ " select distinct voyage_id from a union select distinct voyage_id from b ";
	
	public static String GET_AGENCY_TARIFF_REFRESH_VOYAGE_LIST = " with approved as(select distinct voyage_code from estimates where status = 'A' order by voyage_code), "
			+ " a as (select distinct v.voyage_id, from_port_id, vp.port_sequence::varchar, company_wise, activity_code, third_party, vessel_optr " 
			+ " from voyage v inner join voyage_port vp on vp.voyage_id = v.voyage_id inner join loading_summary lo on lo.voyage_id = v.voyage_id " 
			+ " where v.voyage_id in (select voyage from voyage_rvc_review_command where null_or_empty(approve_status,'N')='Y') " 
			+ " and is_next_voyage <> 'Y' and sector_id not in ('IWCS','SMILE','CCG SERVICE') " 
			+ " and lo.voyage_id in (select distinct voyage_no from actual_voyage_time, voyage where completion_date is not null and actual_voyage_time.voyage_no = voyage.voyage_id)  " 
			+ " and lo.approved_dt::date >= '2023-12-24' and third_party = 'S' and activity_code not in ('A0003') and lo.slot_code ='BA1000' order by v.voyage_id, port_sequence asc)" 
			+ " ,without_loading_summary as (select t1.voyage_id from voyage t1 left join (select voyage_id, count(*) as cnt from loading_summary group by voyage_id) " 
			+ " t2 on t1.voyage_id = t2.voyage_id where t2.voyage_id is null or t2.cnt = 0 order by t1.voyage_id asc)" 
			+ " ,b as (select distinct v.voyage_id, from_port_id, vp.port_sequence::varchar, company_wise, activity_code, third_party, vessel_optr " 
			+ " from voyage v inner join voyage_port vp on vp.voyage_id = v.voyage_id where v.voyage_id in (select voyage from voyage_rvc_review_command " 
			+ " where null_or_empty(approve_status,'N')='Y') and is_next_voyage <> 'Y' and sector_id not in ('IWCS','SMILE','CCG SERVICE')" 
			+ " and v.voyage_id in (select distinct voyage_no from actual_voyage_time, voyage where completion_date is not null and actual_voyage_time.voyage_no = voyage.voyage_id)" 
			+ " and third_party = 'S' and activity_code not in ('A0003') and v.voyage_id in (select voyage_id from without_loading_summary) " 
			+ " and v.voyage_id not in (select voyage_id from a) and v.sch_start_date::date >= '2023-12-24' order by v.voyage_id, port_sequence asc)" 
			+ " select distinct voyage_id from a where voyage_id not in (select * from approved) union select distinct voyage_id from b where voyage_id not in (select * from approved) order by voyage_id asc ";
	
//	public static String GET_AGENCY_TARIFF_REFRESH_TP_VOYAGE_LIST = " with a as(select distinct voyage_code from estimates where status = 'A' order by voyage_code), " 
//			+ " b as(select distinct v.voyage_id, from_port_id, vp.port_sequence::varchar from voyage v inner join voyage_port vp on vp.voyage_id = v.voyage_id " 
//			+ " inner join loading_summary lo on lo.voyage_id = v.voyage_id and is_next_voyage <> 'Y' and sector_id not in ('IWCS','SMILE','CCG SERVICE','TCT') " 
//			+ " and third_party = 'T' and lo.approved_dt::date >= '2023-11-01' and lo.slot_code ='BA1000' order by v.voyage_id, port_sequence asc) " 
//			+ " select * from b where voyage_id not in (select * from a) ";
	
	public static String GET_AGENCY_TARIFF_REFRESH_TP_VOYAGE_LIST = " select distinct v.voyage_id from voyage v inner join voyage_port vp on vp.voyage_id = v.voyage_id " 
			+ " inner join loading_summary lo on lo.voyage_id = v.voyage_id and is_next_voyage <> 'Y' and sector_id not in ('IWCS','SMILE','CCG SERVICE','TCT') "
			+ " and lo.voyage_id in (select distinct voyage_no from actual_voyage_time, voyage where completion_date is not null and actual_voyage_time.voyage_no = voyage.voyage_id) "
			+ " and lo.approved_dt::date >= '2023-12-24' and lo.slot_code ='BA1000' and third_party = 'T' and activity_code not in ('A0003') order by v.voyage_id ";

}