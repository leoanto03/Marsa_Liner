package com.feedertech.danaos.crewsallocation;

public class CrewAllocationQueryUtil {
	public static String sGETCREW = "select distinct ad.VESSEL_CODE as vesselCode,v.VESSEL_NAME as vessel,ad.ALLOT_PERIOD as period,ad.ALLOT_YEAR as yearCrew,TO_CHAR(ad.ALLOT_START,'DD-MM-YYYY') as dateCrew from DANAOS_ALLOTS_DUE ad inner join DANAOS_VESSEL_DATA v on ad.VESSEL_CODE=v.VESSEL_CODE order by ad.ALLOT_YEAR desc,ad.ALLOT_PERIOD asc";
	
	public static String GET_CREW_ALLOT_LIST =" select distinct ad.VESSEL_CODE as vesselCode,v.VESSEL_NAME as vessel,ad.ALLOT_PERIOD as period,ad.ALLOT_YEAR as yearCrew,"
	    +"TO_CHAR(ad.ALLOT_START,'DD-MM-YYYY') as dateCrew,ca.status as status,ca.jv_no as jvNo,TO_CHAR(ca.approve_date,'DD-MM-YYYY') as crewAllocDate from DANAOS_ALLOTS_DUE ad " 
	    +" inner join DANAOS_VESSEL_DATA v on ad.VESSEL_CODE=v.VESSEL_CODE " 
	    +" left join danaos_crew_allotment_hdr ca on ca.vessel=v.vessel_name and ca.allot_period=ad.allot_period  and ca.crew_allot_date=ad.ALLOT_START and "
	    +" ca.allot_year=ad.allot_year where   ad.ALLOT_YEAR::int >=2016 order by ca.status,ad.ALLOT_YEAR desc,ad.ALLOT_PERIOD asc ";

	public static String sGETCREWLIST = "select distinct ad.VESSEL_CODE vesselCode,v.VESSEL_NAME vessel,ad.ALLOT_PERIOD period,ad.ALLOT_YEAR yearCrew,TO_CHAR(ad.ALLOT_START,'DD-MM-YYYY') dateCrew from DANAOS_ALLOTS_DUE ad inner join DANAOS_VESSEL_DATA v on ad.VESSEL_CODE=v.VESSEL_CODE order by ad.ALLOT_YEAR desc,ad.ALLOT_PERIOD asc";
	public static String sGETCREWVIEW = "select * from (select distinct ad.VESSEL_CODE vesselCode,v.VESSEL_NAME vessel,ad.ALLOT_PERIOD period,ad.ALLOT_YEAR yearCrew,TO_CHAR(ad.ALLOT_START,'DD-MM-YYYY') dateCrew from DANAOS_ALLOTS_DUE ad inner join DANAOS_VESSEL_DATA v on ad.VESSEL_CODE = v.VESSEL_CODE) WHERE vesselCode =? and period = ?";
	public static String sGETCREWVIEW1 = "select distinct per.PERSONS_SURNAME,per.PERSONS_NAME,per.PERSONS_CODE ,"
			+ "ad.VESSEL_CODE,v.VESSEL_NAME,TO_CHAR(ALLOT_START,'DD-MM-YYYY') as asOfDate,ALLOT_PERIOD,ALLOT_YEAR,PAYING_BANK,"
			+ "ALLOT_PAID_CURR,ALLOT_PAID_AMOUNT,ALLOT_MGA_CURR,ALLOT_BOOK_CURR,"
			+" string_agg(distinct b.BANK_NAME::text, ','::text ORDER BY b.BANK_NAME::text) AS BANK_NAME,"
			+"string_agg(distinct b.BRANCH_NAME::text, ','::text ORDER BY b.BRANCH_NAME::text) AS BRANCH_NAME,"
			+"string_agg(distinct b.BANK_BENEFICIARY::text, ','::text ORDER BY b.BANK_BENEFICIARY::text) AS BANK_BENEFICIARY,"
			+"string_agg(distinct b.BANK_ACCOUNT_NO::text, ','::text ORDER BY b.BANK_ACCOUNT_NO::text) AS BANK_ACCOUNT_NO, "
			+" string_agg(distinct b.BANK_IBAN::text, ','::text ORDER BY b.BANK_IBAN::text) AS BANK_IBAN "
			+ " from DANAOS_ALLOTS_DUE ad inner join DANAOS_PERSONS per on ad.ALLOT_PERSON=per.PERSONS_CODE inner join DANAOS_PERSONS_BANK_DETAILS b on ad.ALLOT_PERSON=b.PERSONS_CODE inner join DANAOS_VESSEL_DATA v on ad.VESSEL_CODE=v.VESSEL_CODE where v.VESSEL_NAME =? and ad.ALLOT_PERIOD  =? and ad.ALLOT_YEAR =? and ad.ALLOT_START=to_date(?,'DD-MM-YYYY') "
			+" group by per.PERSONS_SURNAME,per.PERSONS_NAME,per.PERSONS_CODE ,ad.VESSEL_CODE,"
			+" v.VESSEL_NAME,ALLOT_START ,ALLOT_PERIOD,ALLOT_YEAR,PAYING_BANK, "
			+" ALLOT_PAID_CURR,ALLOT_PAID_AMOUNT,ALLOT_MGA_CURR,ALLOT_BOOK_CURR ";
	
	public static String GET_COMPANY_CODE="select company_code from COMPANY_VESSEL_MAPPING where DANOS_VESSEL =?";
	public static String GET_VESSEL_CODE="select vessel_code from vessel_master where vessel_name =?";
	
	public static String SAVE_CREW_ALLOT_HDR="INSERT INTO danaos_crew_allotment_hdr(vessel, allot_period, allot_year, amount, created_by, created_dt, status,jv_no,crew_allot_date,approve_date) VALUES (?, ?, ?, ?, ?, now(),  'A',?,to_date(?,'dd-mm-yyyy'),to_date(?,'dd/mm/yyyy'))";
	public static String SAVE_CREW_ALLOT_DTL="INSERT INTO danaos_crew_allotment_dtl(crew_name, crew_account, approve_date, amount, currency, exchange_rate)  VALUES (?, ?, to_date(?,'dd-mm-yy'), ?, ?, ?)";
	
	public static final String ADD_JOURNAL_VOUCHER_DTL = " INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT, "
			+ " JOURNAL_CREDIT,JOURNAL_NARRATION,JOURNAL_DEPARTMENT,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE, "
			+ " JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO,SUB_ACCOUNT_CODE,EMPLOYEE,PORT,AGENT,LOCATION ,CUSTOMER,SUPPLIER,DESIGNATION, "
			+ " COMPANY,COST_CENTER,QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE,REF_NO)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	public static final String get_search_list_harsha = "with per as ( "

			+ " select PERSONS_NAME ||' '|| PERSONS_SURNAME as crewname,PERSONS_CODE ,"
  + " PASSPORT_NUMBER ||' / '|| to_char(PASSPORT_EXPIRY_DATE ,'dd.mm.yyyy') as identity1"
  + " from DANAOS_PERSONS"
 + "  ),"
 + "  ad as ("
  + "    select VESSEL_CODE, VESSEL_NAME,allot_period, ALLOT_YEAR, ALLOT_PERSON ,bank_name,account_no,"
  + "    allot_beneficiary as acHolderName,account_no as bankIban, allot_address1, allot_address2,"
 + "     allot_address1 ||' '|| country as physicalAddress,allot_paid_amount as amount,allot_paid_curr as currency"
 + "     from DANAOS_ALLOTS_DUE join DANAOS_VESSEL_DATA using(VESSEL_CODE)"
+ "      where ALLOT_PERIOD  = ? and ALLOT_YEAR =? and vessel_name=?"
 + "     and allot_paid_amount<>0 "
   
 + " ),"
 + " di as("
 + "  select description as bankName,code from danaos_identifiers where identifier='SBANK'"
 + " ),"
+ "  bd as("
      + "        SELECT DISTINCT(dpbd.PERSONS_CODE) PERSONS_CODE ,bank_account_no,"
     
         + "      COALESCE(bank_swift,bank_swift ||' '|| bank_iban) bankSwift,"
          + "     bank_address_2_1  ||' '|| bank_country_2 as physicalAddress,"
          + "      COALESCE(branch_name_2) as DOB,"
          + "     case when nullif(dpbd.branch_name_2,'') is null then to_char(dp.persons_birth_date::date,'DD/MM/YYYY')::text else dpbd.branch_name_2 end as DOB1,"
              + "    COALESCE(bank_account_no_2  ||' '|| bank_iban_2,PASSPORT_NUMBER ||' / '|| to_char(PASSPORT_EXPIRY_DATE ,'dd.mm.yyyy')) as identity,"
              + " case when nullif( bank_account_no_2 ||' '|| bank_iban_2 ,'') is null then PASSPORT_NUMBER ||' / '|| to_char(PASSPORT_EXPIRY_DATE ,'dd.mm.yyyy') "
+ " 	else  bank_account_no_2 ||' '|| bank_iban_2 end as identity1,"

           + "   bank_address_1 ||' '|| bank_address_2 ||' '|| branch_name as intermediary,bank_address_2_1"
         + "     FROM DANAOS_PERSONS_BANK_DETAILS AS dpbd join DANAOS_PERSONS dp on dpbd.PERSONS_CODE = dp.PERSONS_CODE "
            		 + "      join di on code= dpbd.bank_name"
         + "     where "
        + "        (not null_or_empty(bank_name_2)  OR "
            		   + " ( not null_or_empty(dpbd.bank_name)  AND dpbd.PERSONS_CODE NOT IN(SELECT dpbd.PERSONS_CODE FROM DANAOS_PERSONS_BANK_DETAILS AS dpbd "
        + "      WHERE not null_or_empty(bank_name_2))))"
      + "     )"
 + " select ad.*,per.*,di.*,bd.*,   case when nullif(bd.bank_address_2_1,'') is null then  allot_address1 ||' '||   allot_address2 else bd.bank_address_2_1 end as physicalAddress1   from ad"
  + " left join  per on ad.ALLOT_PERSON=per.PERSONS_CODE"
 + "  left join  di on di.code=ad.bank_name "
  + " left join bd ON (ad.ALLOT_PERSON = bd.persons_code and ad.account_no = bd.bank_account_no) order by acHolderName  ";


	
	public static final String get_search_list = "with per as ( "

			+ " select PERSONS_NAME ||' '|| PERSONS_SURNAME as crewname,PERSONS_CODE ,"
+ " PASSPORT_NUMBER ||' / '|| to_char(PASSPORT_EXPIRY_DATE ,'dd.mm.yyyy') as identity1"
+ " from DANAOS_PERSONS"
+ " ),"
+ " ad as ("
   + " select VESSEL_CODE, VESSEL_NAME,allot_period, ALLOT_YEAR, ALLOT_PERSON ,bank_name,account_no,"
 + "   allot_beneficiary as acHolderName,account_no as bankIban,"
  + "  allot_address1 ||' '|| country as physicalAddress1,allot_paid_amount as amount,allot_paid_curr as currency"
 + "   from DANAOS_ALLOTS_DUE join DANAOS_VESSEL_DATA using(VESSEL_CODE)"
  + "  where ALLOT_PERIOD  =? and ALLOT_YEAR =? and vessel_name=? "
  + "  and allot_paid_amount<>0 "
   
+ "),"
+ "di as("
 + "select description as bankName,code from danaos_identifiers where identifier='SBANK'"
+ "),"
+ "bd as("
        + "    SELECT DISTINCT(dpbd.PERSONS_CODE) PERSONS_CODE ,bank_account_no,"
     
       + "      COALESCE(bank_swift,bank_swift ||' '|| bank_iban) bankSwift,"
       + "     bank_address_2_1  ||' '||  bank_city_2 ||' '|| bank_country_2 as physicalAddress,"
        + "    branch_name_2 as DOB,"
        + "    COALESCE(bank_account_no_2  ||' '|| bank_iban_2,'') as identity,"
       + "     bank_address_1 ||' '|| bank_address_2 ||' '|| branch_name as intermediary"
       + "     FROM DANAOS_PERSONS_BANK_DETAILS AS dpbd, DANAOS_PERSONS dp"
        + "    where dpbd.PERSONS_CODE = dp.PERSONS_CODE "
       + "     AND (not null_or_empty(bank_name_2)  OR ( not null_or_empty(dpbd.bank_name)  AND dpbd.PERSONS_CODE NOT IN(SELECT dpbd.PERSONS_CODE FROM DANAOS_PERSONS_BANK_DETAILS AS dpbd "
       + "     WHERE not null_or_empty(bank_name_2))))"
     + "    )"
+ "select ad.*,per.*,di.*,bd.* from ad"
+ " left join  per on ad.ALLOT_PERSON=per.PERSONS_CODE"
+ " left join  di on di.code=ad.bank_name "
+ " left join bd ON (ad.ALLOT_PERSON = bd.persons_code and ad.account_no = bd.bank_account_no) order by acHolderName " ;
public static final String search="select distinct ad.VESSEL_CODE as vesselCode,v.VESSEL_NAME as vessel,ad.ALLOT_PERIOD as period,ad.ALLOT_YEAR as yearCrew, "
			 + "TO_CHAR(ad.ALLOT_START,'DD-MM-YYYY') as dateCrew,ca.status as status,ca.jv_no as jvNo,TO_CHAR(ca.approve_date,'DD-MM-YYYY') as crewAllocDate from DANAOS_ALLOTS_DUE ad   "
	     + " inner join DANAOS_VESSEL_DATA v on ad.VESSEL_CODE=v.VESSEL_CODE   "
	      + "left join danaos_crew_allotment_hdr ca on ca.vessel=v.vessel_name and ca.allot_period=ad.allot_period  and ca.crew_allot_date=ad.ALLOT_START and  "
	     + " ca.allot_year=ad.allot_year  ";
	
	
}
//where  v.VESSEL_name like 'SIMA PRIDE%' AND ad.ALLOT_PERIOD=1  AND ad.ALLOT_YEAR like '2017%'