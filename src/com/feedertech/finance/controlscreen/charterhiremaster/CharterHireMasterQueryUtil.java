package com.feedertech.finance.controlscreen.charterhiremaster;

/**
 * 
 * @author paragon
 *
 */
public class CharterHireMasterQueryUtil {

	public static String sGetCharterHireMasterList = //"select charter_hire_code as chartererCode,vessel_name as vesselName from VESSEL_APPROVAL_CHRTRHIRE_HDR a INNER JOIN vessel_master c ON a.vessel_code=c.VESSEL_CODE WHERE c.flag <> 'C'  order by charter_hire_code desc";
	 "select distinct a.charter_hire_code as chartererCode,vessel_name as vesselName  "
	 + ",case when (cd.status ='A' or  cd.status='PA')   then 'A' else '' end eStatus "
	 + "from VESSEL_APPROVAL_CHRTRHIRE_HDR a INNER JOIN vessel_master c ON a.vessel_code=c.VESSEL_CODE "
	 + "left join (select max(from_date) from_date,max(to_date) to_date,charter_hire_code from VESSEL_APPROVAL_CHRTRHIRE_DTL group by  charter_hire_code) d "
	 + "on a.charter_hire_code=d.charter_hire_code "
	 + "left join voyagecompletionDate cd on   a.vessel_code= vessel and ( cd.status ='A' or  cd.status='PA') and  cd.completion_date between d.from_date and d.to_date and completion_date is not null "
	 + " WHERE a.vessel_flag <> 'C'  order by a.charter_hire_code desc";
	public static String sGetVesselList = //"select vessel_code as id,vessel_code || '-' || vessel_name as text from vessel_master where flag <> 'C' order by vessel_name ";
			" select vessel_code as id,vessel_code || '-' || vessel_name as text,coalesce(company_name,'-') as owner, flag as flag from vessel_master left join vbusiness_associate  on owners=company_code where flag <> 'C' order by vessel_name ";

	public static String sGetAccountHeadList = "select acct_head_code as id ,acct_head_name as text from account_head_master order by acct_head_name";

	public static String sGetCharterList = "select mlo_code as id,mlo_name as text from MLO_MASTER where mlo_code is not null order by mlo_name";

	public static String sGetCurrencyList = "select currency_code as id,currency_code as text from currency_master order by currency_code";

	public static String sGetExchangeRate = "select currency_default from currency_master where currency_code =?";

	public static String sGetOwnerName = "select a.company_name from vbusiness_associate a,vessel_master b where a.company_code = b.owners and b.vessel_code =?";

	public static String sGetAutoGenerateNumber = " SELECT CASE WHEN MAX(charter_hire_code)  IS NULL THEN 'CH00001'  ELSE rpad(max(charter_hire_code),2,'CH')  ||lpad(cast(cast((SUBSTRING(MAX(charter_hire_code),3)) as int)+1  as text),5,'0')  END FROM charter_hire_hdr";

	public static String sGetVoyageList = "select voyage_id as id ,voyage_id as text from voyage where vessel_id= ? ";

	public static String sInsertCharterHireMasterHDR = "insert into  CHARTER_HIRE_HDR  (CHARTER_HIRE_CODE , Acct_Head_Code , VESSEL_CODE, CURRENCY , EXCHANGE_RATE , AGREEMENT ,AGREEMENT_DAYS , REMARKS , CHARTER_MLO_CODE ,CHARTER_TERMS , CHARTER_PERIOD_FROM_DATE ,CHARTER_PERIOD_TO_DATE,VOYAGE_CODE,CREATED_BY,CREATED_DT) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,SYSDATE)";

	public static String sInsertCharterHireMasterDetails = "insert into  CHARTER_HIRE_DTL (CHARTER_HIRE_CODE , FROM_DATE , TO_DATE , HIRE_CHARGES , OTHER_CHARGES , TOTAL_CHARGES , SL_NO , LIABILITY , AWRP_COST , EWRI , KR , LOH , ARMED_GUARDS , CEV_CHARGES , CHARTER_TERMS) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static String sUpdateCharterHireMasterHDR = "UPDATE CHARTER_HIRE_HDR SET Acct_Head_Code =? , VESSEL_CODE =? , CURRENCY =? ,EXCHANGE_RATE=? , AGREEMENT =? , AGREEMENT_DAYS =? , REMARKS =?, CHARTER_MLO_CODE =?,CHARTER_TERMS =?, CHARTER_PERIOD_FROM_DATE = ?  ,CHARTER_PERIOD_TO_DATE = ?,VOYAGE_CODE=?  where CHARTER_HIRE_CODE =?";

	public static String sDeleteCharterHireHDr = "delete from VESSEL_APPROVAL_CHRTRHIRE_HDR where CHARTER_HIRE_CODE =?";

	public static String sDeleteCharterHireDetails = " delete from  VESSEL_APPROVAL_CHRTRHIRE_DTL where CHARTER_HIRE_CODE = ?";

	public static String sGetCharterHireHeder = " SELECT CHARTER_HIRE_CODE, vach.VESSEL_CODE,COALESCE(Vess.Vessel_Name,'') as  Vessel_Name,  OWNR, "
			+ " CHARTERER_CODE,  CURRENCY_CODE, EXCHANGE_RATE, TO_CHAR(OFF_HIRE_DATE,'dd/mm/yyyy hh24:mi') AS OFF_HIRE_DATE, "
			+ " coalesce(OFF_HIRE_HFO_QTY,0) OFF_HIRE_HFO_QTY,  coalesce(OFF_HIRE_MGO_QTY,0) OFF_HIRE_MGO_QTY,  coalesce(OFF_HIRE_HFO_PRICE,0) OFF_HIRE_HFO_PRICE, "
			+ " coalesce(OFF_HIRE_MGO_PRICE,0) OFF_HIRE_MGO_PRICE, TO_CHAR(ON_HIRE_DATE,'dd/mm/yyyy hh24:mi') AS ON_HIRE_DATE,coalesce(ON_HIRE_HFO_QTY,0) ON_HIRE_HFO_QTY, "
			+ " coalesce(ON_HIRE_MGO_QTY,0) ON_HIRE_MGO_QTY, coalesce(ON_HIRE_HFO_PRICE,0) ON_HIRE_HFO_PRICE, coalesce(ON_HIRE_MGO_PRICE,0) ON_HIRE_MGO_PRICE, "
			+ " ADD_COMM, BUNKER_REMARKS, OWNR_BANK_DETAILS,GENERAL_REMARKS,CHARTER_PERIOD_MIN_TYPE,coalesce(CHARTER_PERIOD_MIN_COUNT,0) CHARTER_PERIOD_MIN_COUNT, CHARTER_PERIOD_MAX_TYPE, "
			+ " coalesce(CHARTER_PERIOD_MAX_COUNT,0) CHARTER_PERIOD_MAX_COUNT	 FROM VESSEL_APPROVAL_CHRTRHIRE_HDR vach left JOIN VESSEL_MASTER vess on Vess.Vessel_Code = vach.Vessel_code WHERE CHARTER_HIRE_CODE = ?";

	public static final String GET_CHARTER_HIRE_DTL = 
			  "SELECT CHARTER_HIRE_CODE, " + "  TO_CHAR(FROM_DATE,'dd/mm/yyyy hh24:mi') AS FROM_DATE, "
			+ "  TO_CHAR(TO_DATE,'dd/mm/yyyy hh24:mi') AS TO_DATE, " + "  coalesce(CHARTER_HIRE_AMOUNT,0) CHARTER_HIRE_AMOUNT, "
			+ "  coalesce(JV_CHARTER_HIRE_AMOUNT,0) JV_CHARTER_HIRE_AMOUNT, " + "  SR_NO,coalesce(cast(CEV_LL as integer),0) cevll "
			+ "FROM VESSEL_APPROVAL_CHRTRHIRE_DTL WHERE CHARTER_HIRE_CODE = ?"; 

	public static final String getCharterNameList = //"SELECT CHARTER_NAME as id, CHARTER_NAME as text FROM CHARTER_NAME_MASTER ORDER BY CHARTER_NAME ASC";
			" select mlo_name as id , mlo_name as text from mlo_master where is_charter='Y' order by mlo_name asc ";

	public static final String GET_CHARTER_NAME_COUNT = "SELECT COUNT(CHARTER_NAME) FROM CHARTER_NAME_MASTER WHERE CHARTER_NAME=?";
	
	public static final String getVesselName= "	select vessel_name from vessel_approval where vessel_approval_id in (select vessel_approval_id from vessel_approval_chrtrhire_hdr  where charter_hire_code = ?) ";

	public static final String INSERT_CHARTER_NAME = "INSERT INTO CHARTER_NAME_MASTER (CHARTER_NAME) VALUES (?)";
	
	  public static final String INSERT_CHARTER_HIRE_HDR  ="INSERT "
	    		+"INTO VESSEL_APPROVAL_CHRTRHIRE_HDR "
	    		+"  ( "
	    		+"    ADD_COMM, "
	    		+"    BUNKER_REMARKS, "
	    		+"    VESSEL_APPROVAL_ID, "
	    		+"    CHARTERER_CODE, "
	    		+"    CHARTER_HIRE_CODE, "    	
	    		+"    CHARTER_PERIOD_MIN_TYPE, "
	    		+"    CHARTER_PERIOD_MIN_COUNT, "
	    		+"    CHARTER_PERIOD_MAX_TYPE, "
	    		+"    CHARTER_PERIOD_MAX_COUNT, "
	    		+"    CURRENCY_CODE, "
	    		+"    EXCHANGE_RATE, "
	    		+"    GENERAL_REMARKS, "    		
	    		+"    OFF_HIRE_HFO_QTY, "
	    		+"    OFF_HIRE_MGO_QTY, "
	    		+"    OFF_HIRE_HFO_PRICE, "
	    		+"    OFF_HIRE_MGO_PRICE, "
	    		+"    ON_HIRE_DATE, "
	    		+"    ON_HIRE_HFO_QTY, "
	    		+"    ON_HIRE_MGO_QTY, "
	    		+"    ON_HIRE_HFO_PRICE, "
	    		+"    ON_HIRE_MGO_PRICE, "
	    		+"    OWNR, "
	    		+"    OWNR_BANK_DETAILS, "
	    		+"    VESSEL_CODE, "
	    		+"    CHARTER_LIABILITY,"
	    		+"   COMMUNICATION,"
	    		+"   LASHIN,"
	    		+"   REP_OR_VICTUAL,"
	    		+"    CHARTER_FROM_DATE, "
	    		+"    CHARTER_TO_DATE, "
	    		+"    OFF_HIRE_DATE, "
	    		+"    vessel_flag "
	    		+"  ) "
	    		+"  VALUES "
	    		+"  ( "
	    		+"    ?, "
	    		+"    ?, "
	    		+"    ?, "
	    		+"    ?, "
	    		+"    ?, "    		
	    		+"    ?, "
	    		+"    ?, "
	    		+"    ?, "
	    		+"    ?, "
	    		+"    ?, "
	    		+"    ?, "
	    		+"    ?, "    		
	    		+"    ?, "
	    		+"    ?, "
	    		+"    ?, "
	    		+"    ?, "
	    		+"    ? ,"
	    		+"    ?, "
	    		+"    ?, "
	    		+"    ?, "
	    		+"    ?, "
	    		+"    ?, "
	    		+"    ?, "
	    		+"    ?,"
	    		+"    ?,"
	    		+ "   ?,"
	    		+ "   ?,"
	    		+ "   ?,?,?,?,?) " ;
	  

		public static final String INSERT_CHARTER_HIRE_DTL = "INSERT "
				+"	INTO VESSEL_APPROVAL_CHRTRHIRE_DTL "
				+"  ( "
				+"    CHARTER_HIRE_CODE, "
				+"    FROM_DATE, "
				+"    TO_DATE, "
				+"    CHARTER_HIRE_AMOUNT, "
				+"    JV_CHARTER_HIRE_AMOUNT, "
				+"    OWNERS_EXPENSES, "
				+"     CEV_LL ,communication,entertainment,lashing,victualing,others,add_comm"
				+"  ) "
				+"  VALUES "
				+"  ( "
				+"    ?, "
				+"    ?, "
				+"    ?, "
				+"    ?, "
				+"    ?, "
				+"    ? ,"
				+ "   ?,?,?,?,?,?,? "
				+"  )" ;
	    	
	
		public static final String INSERT_VAINSURANCEBEAN = "insert into VESSEL_APPROVAL_INSURANCE_jv(charterhire_code, TYPE, PERIOD_FROM, "
				+ " PERIOD_TO, AMOUNT, INVOICE_NO, ALLOCATION_TYPE_CODE, REMARKS )  values(?,?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,?,?,? )";

		public static final String UPDATE_VAINSURANCEBEAN = "update VESSEL_APPROVAL_INSURANCE_jv set TYPE=?, PERIOD_FROM=to_date(?,'dd/mm/yyyy'), "
				+ " PERIOD_TO=to_date(?,'dd/mm/yyyy'), AMOUNT=?, INVOICE_NO=?, ALLOCATION_TYPE_CODE=?, REMARKS=?  WHERE INSURANCE_ID = ?";

		public static final String DELETE_VAINSURANCEBEAN = "delete from VESSEL_APPROVAL_INSURANCE_jv where INSURANCE_ID in (:insIdSet)";
		
		public static final String GET_VAINSURANCEBEAN_LIST = "select charterhire_code, INSURANCE_ID , TYPE , TO_CHAR(PERIOD_FROM,'dd/mm/yyyy') as PERIOD_FROM,"
				+ "	TO_CHAR(PERIOD_TO,'dd/mm/yyyy') as PERIOD_TO, AMOUNT, INVOICE_NO, REMARKS, ALLOCATION_TYPE_CODE   from VESSEL_APPROVAL_INSURANCE_jv"
				+ " where charterhire_code=?  ";
		
		public static final String get_split_chrt_no = "select distinct charter_no from charterhire_statement where charterhire_code = ? and charterstmtcode =? limit 1";

		public static final String GET_EXCEL_EXPOT_DETAILS = " select hdr.charter_hire_code as charterHireCode,hdr.vessel_code vesselCode,vessel_name vesselName,to_char(dtl.from_date,'dd-mm-yyyy') charterFromDate,to_char(dtl.to_date,'dd-mm-yyyy') charterToDate,charter_hire_amount charterHireUsdAmount,dtl.add_comm addCommBox,dtl.communication,entertainment,victualing,lashing,others from vessel_approval_chrtrhire_dtl dtl inner join vessel_approval_chrtrhire_hdr hdr on hdr.charter_hire_code=dtl.charter_hire_code inner join vessel_master vm on vm.vessel_code=hdr.vessel_code where 1=1 ";
}
