package com.feedertech.operations.vesselapproval;

public class VesselApprovalQueryUtil {

	//@formatter:off
	public static final String GET_VESSELAPPROVAL_LIST = "select VESSEL_APPROVAL_ID,VESSEL_NAME,STATUS from VESSEL_APPROVAL where status NOT IN ('C')  order by VESSEL_APPROVAL_ID desc";
	
	
	public static final String GET_VESSELAPPROVAL_POST_FIXTURE_LIST = "select VESSEL_APPROVAL_ID,upper(VESSEL_NAME) VESSEL_NAME,STATUS,redelivered from VESSEL_APPROVAL where (status = 'A' OR status = 'P')  ";

	public static final String GET_VAINSURANCEBEAN_LIST =
			"SELECT "
					+ "	VESSEL_APPROVAL_ID, "
					+ "	INSURANCE_ID, "
					+ "	TYPE, "
					+ "	TO_CHAR(PERIOD_FROM, 'dd/mm/yyyy') AS PERIOD_FROM, "
					+ "	TO_CHAR(PERIOD_TO, 'dd/mm/yyyy') AS PERIOD_TO, "
					+ "	COALESCE(AMOUNT, 0) AS AMOUNT, "
					+ "	INVOICE_NO, "
					+ "	REMARKS, "
					+ "	ALLOCATION_TYPE_CODE, "
					+ "	COALESCE(UPPER(TAB_NO), '') TAB_NO "
					+ "FROM "
					+ "	VESSEL_APPROVAL_INSURANCE "
					+ "WHERE "
					+ "	VESSEL_APPROVAL_ID = ? "
					+ "	AND UPPER(TAB_NO) = UPPER(?) "
					+ "UNION "
					+ "SELECT "
					+ "	'00' AS VESSEL_APPROVAL_ID, "
					+ "	'00' AS INSURANCE_ID, "
					+ "	'CL' AS TYPE, "
					+ "	TO_CHAR(a.FROM_DATE, 'dd/mm/yyyy') AS PERIOD_FROM, "
					+ "	TO_CHAR(a.TO_DATE, 'dd/mm/yyyy') AS PERIOD_TO, "
					+ "	COALESCE(PER_DAY_PREMIUM, 0) AS AMOUNT, "
					+ "	'xxx' AS INVOICE_NO, "
					+ "	'' AS REMARKS, "
					+ "	'PD' AS ALLOCATION_TYPE_CODE, "
					+ "	( "
					+ "		SELECT "
					+ "			MAX(UPPER(TAB_NO)) TAB_NO "
					+ "		FROM "
					+ "			VESSEL_APPROVAL_CHRTRHIRE_HDR "
					+ "		WHERE "
					+ "			VESSEL_APPROVAL_ID = ? LIMIT 1 "
					+ "	) "
					+ "	AS TAB_NO "
					+ "FROM "
					+ "	INSURANCE_TYPE_CL A "
					+ "	INNER JOIN "
					+ "		INSURANCE_MASTER B "
					+ "		ON A.INSURANCE_MASTER_ID = B.INSURANCE_MASTER_ID "
					+ "	INNER JOIN "
					+ "		VESSEL_APPROVAL "
					+ "		ON B.VESSEL_CODE = VESSEL_MASTER_CODE "
					+ "WHERE "
					+ "	VESSEL_APPROVAL_ID = ? "
					+ "	AND "
					+ "	( "
					+ "		SELECT "
					+ "			MAX(UPPER(TAB_NO)) TAB_NO "
					+ "		FROM "
					+ "			VESSEL_APPROVAL_CHRTRHIRE_HDR "
					+ "		WHERE "
					+ "			VESSEL_APPROVAL_ID = ? LIMIT 1 "
					+ "	) "
					+ "	= UPPER(?)";
			
			
			
			
			/* "select VESSEL_APPROVAL_ID, INSURANCE_ID , TYPE , TO_CHAR(PERIOD_FROM,'dd/mm/yyyy') as PERIOD_FROM,"
			+ "	TO_CHAR(PERIOD_TO,'dd/mm/yyyy') as PERIOD_TO,  coalesce(AMOUNT,0) as AMOUNT, INVOICE_NO, REMARKS, ALLOCATION_TYPE_CODE, coalesce(tab_no,'') tab_no  from VESSEL_APPROVAL_INSURANCE"
			+ " where VESSEL_APPROVAL_ID=? and upper(tab_no) =upper(?) ";*/

	public static final String INSERT_VAINSURANCEBEAN = "insert into VESSEL_APPROVAL_INSURANCE(VESSEL_APPROVAL_ID, TYPE, PERIOD_FROM, "
			+ " PERIOD_TO, AMOUNT, INVOICE_NO, ALLOCATION_TYPE_CODE, REMARKS, TAB_NO)  values(?,?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,?,?,?,?)";

	public static final String UPDATE_VAINSURANCEBEAN = "update VESSEL_APPROVAL_INSURANCE set TYPE=?, PERIOD_FROM=to_date(?,'dd/mm/yyyy'), "
			+ " PERIOD_TO=to_date(?,'dd/mm/yyyy'), AMOUNT=?, INVOICE_NO=?, ALLOCATION_TYPE_CODE=?, REMARKS=?, tab_no=? WHERE INSURANCE_ID = ?";

	public static final String DELETE_VAINSURANCEBEAN = "delete from VESSEL_APPROVAL_INSURANCE where INSURANCE_ID in (:insIdSet)";

	public static final String GET_VESSEL_MASTER = "SELECT BREADTH, "
			+"  BUILT, "
			+"  CALL_SIGN, "
			+"  CHARTER_HIRE_CODE, "
			+"  CLS, "
			+"  coalesce(CRANE_CAPACITY,'0') CRANE_CAPACITY, "
			+"  DWT, "
			+"  EFFECTIVE_TEUS, "
			+"  FLAG_OFFICIAL_NUMBER, "
			+"  FO_ME_CONS_8_KTS, FO_ME_CONS_9_KTS, FO_ME_CONS_10_KTS, FO_ME_CONS_11_KTS, "
			+"  FO_ME_CONS_12_KTS, "
			+"  FO_ME_CONS_13_KTS, "
			+"  FO_ME_CONS_14_KTS, "
			+"  FO_ME_CONS_15_KTS, "
			+"  FO_ME_CONS_16_KTS, "
			+"  FO_ME_CONS_17_KTS, "
			+"  FO_ME_CONS_18_KTS, FO_PORT_CONS_8_KTS, FO_PORT_CONS_9_KTS, FO_PORT_CONS_10_KTS, FO_PORT_CONS_11_KTS, FO_PORT_CONS_12_KTS, "
		    +"  FO_PORT_CONS_13_KTS, FO_PORT_CONS_14_KTS, FO_PORT_CONS_15_KTS, FO_PORT_CONS_16_KTS, FO_PORT_CONS_17_KTS, FO_PORT_CONS_18_KTS, "
			+"  FO_TYPE, "
			+"  FUEL_OIL_CST,"
			+"  coalesce(FRESH_WATER_CAPACITY,'0') FRESH_WATER_CAPACITY, "
			+"  GEARED, "
			+"  GRT_NRT, "
			+ " NET_REG_TON, "
			+"  HIGH_CUBE_LOAD, "
			+"  IMO_NUMBER, "
			+"  LOA_LBP_M, "
			+"  MGO_CONS_PORT, "
			+"  MGO_CONS_SEA, "
			+"  NOMINAL_TEUS, "
			+"  coalesce(NO_OF_CREW,'0') NO_OF_CREW, "
			+"  coalesce(NO_OF_CRANES,'0') NO_OF_CRANES, "
			+"  OWNR, "
			+"  PER_AUX_CONS_SEA, "
			+"  PER_REEFER_CONS_PORT, "
			+"  PER_REEFER_CONS_SEA, "
			+"  PORT_CONS_IDLING, "
			+"  PORT_CONS_WITHOUT_CRANES, "
			+"  PORT_CONS_WITH_CRANES, "
			+"  coalesce(REEFER_CAPACITY,'0') REEFER_CAPACITY , "
			+"  REGISTRY, "
			+"  SATC_NO, "
			+"  STATUS,"
			+ " FLAG, "
			+"  SUMMER_DWT_DRAFT, "
			+"  coalesce(SWL_OF_CAPACITY,'-') SWL_OF_CAPACITY, "
			+"  VESSEL_APPROVAL_ID, "
			+"  VESSEL_CODE, "
			+ " coalesce(VESSEL_MASTER_CODE,'-') VESSEL_MASTER_CODE, "
			+"  VESSEL_NAME, "
			+"  coalesce(VESSEL_SPEED,'-') VESSEL_SPEED, "
			+"  coalesce(MOBILE_NUMBER,'-') MOBILE_NUMBER , "
			+"  VESSEL_REQUEST_ID,COMPANY, "
			+"  BUNKER_DESCRIPTION, "
			+"  v.vendor_short_name  as vendorshortname, "
			+" service_speed as serviceSpeed, max_bunker_capacity as maxBunkerCapacity, trading_limits as tradingLimits, insured_value as insuredValue, owner_pi_club as ownersPIClub, charterer_pi_club as charterersPIClub,ship_broker as shipbroker, agreement_place as agreementPlace,TO_CHAR(agreement_date,'dd/mm/yyyy') AS agreementDate,"
			+ "price_on_delivery as bunkerPriceDelivery,"
			+ "price_on_redelivery as bunkerPriceRedelivery,"
			+ "place_of_delivery as placeOfDelivery,"
			+ "place_of_redelivery as placeOfRedelivery,"
			+ "TO_CHAR(earliest_date_delivery,'dd/mm/yyyy') AS earliestDateDelivery,"
			+ "TO_CHAR(latest_date_delivery,'dd/mm/yyyy') AS latestDateDelivery,"
			+ "period_of_charter as periodOfCharter,"
			+ "rate_of_hire_per_day as rateOfHire,"
			+ "general_average as generalAverage,"
			+ "law_and_arbitration as lawArbitration,"
			+ "brokerage_commission as brokerageCommision"
			+"  FROM VESSEL_APPROVAL "
			+"LEFT JOIN BUNKER_TYPE ON BUNKER_ID = FO_TYPE"
			+" LEFT JOIN vendor_master v ON v.vendor_code= ownr "
			+ " where VESSEL_APPROVAL_ID = ?";

	public static final String Get_CH_CODE ="select CHARTER_HIRE_CODE from  VESSEL_APPROVAL   WHERE VESSEL_APPROVAL_ID = ? ";

	public static final String UPDATE_VESSEL_MASTER_CH_CODE ="UPDATE VESSEL_APPROVAL SET"
			+" CHARTER_HIRE_CODE = ? "
			+" WHERE VESSEL_APPROVAL_ID = ?";
	
	public static final String UPDATE_VESSEL_CHARTER_STMT_DET ="update charterhire_statement SET charter_Amount= ? ,Comm_Lash = ?,other= ?,Gross_amount= ?, add_comm = ?,survey= ? ,offhire_bunker= ?,misc_agency= ? , "+
 " net_amount= ?, remitted_amount= ?, tab_no=?,charter_from_period= ?::timestamp without time zone  ,charter_to_period= ?::timestamp without time zone, communication = ?, entertainment = ?, victualing = ?, lashing = ?,formulate=?,days=get_decimal_days(?::timestamp without time zone,?::timestamp without time zone) "+
   //fo_onhire= ?, go_onhire=? "
    " where charterhire_code = ? and charterStmtCode=?";

	
	public static final String SAVE_charter_remitted_records   ="insert into charter_remitted_records (charterstmt_code,charterhire_code,voucher_no,vessel_name) values ( ? ,? ,?, ?) " ;
	
	public static final String SAVE_charter_remitted_records_new   ="insert into charter_remitted_records (charterstmt_code,charterhire_code,voucher_no,vessel_name) (select charterstmtcode::numeric,charterhire_code,?,? from charterhire_statement  where charterhire_code = ? and charter_no =? )" ;

	//public static final String UPDATE_VESSEL_CHARTER_STMT_DET ="update charterhire_statement SET charter_Amount= ? ,Comm_Lash = ?,other= ?,Gross_amount= ?, add_comm = ?,survey= ? ,offhire_bunker= ?,misc_agency= ? , "+
 //" net_amount= ?, remitted_amount= ?,REMITTED_DATE=to_char(?,'dd/mm/yyyy hh24:mi')   where charterhire_code = ? and charterStmtCode=?";

//	public static final String UPDATE_VESSEL_MASTER ="UPDATE VESSEL_APPROVAL SET"
//			+"  BREADTH = ?,"
//			+"  BUILT = ?,"
//			+"  CALL_SIGN = ?,"
//			+"  CLS = ?,"
//			+"  CRANE_CAPACITY = ?,"
//			+"  DWT = ?,"
//			+"  EFFECTIVE_TEUS = ?,"
//			+"  FLAG_OFFICIAL_NUMBER = ?,"
//			 +"  FO_ME_CONS_8_KTS = ?, FO_ME_CONS_9_KTS = ?, FO_ME_CONS_10_KTS = ?, FO_ME_CONS_11_KTS = ?,"
//			    +"  FO_ME_CONS_12_KTS = ?,"
//			    +"  FO_ME_CONS_13_KTS = ?,"
//			    +"  FO_ME_CONS_14_KTS = ?,"
//			    +"  FO_ME_CONS_15_KTS = ?,"
//			    +"  FO_ME_CONS_16_KTS = ?,"
//			    +"  FO_ME_CONS_17_KTS = ?,"
//			    +"  FO_ME_CONS_18_KTS = ?, FO_PORT_CONS_8_KTS = ?, FO_PORT_CONS_9_KTS = ?, FO_PORT_CONS_10_KTS = ?, FO_PORT_CONS_11_KTS = ?, FO_PORT_CONS_12_KTS = ?, "
//			    +"  FO_PORT_CONS_13_KTS = ?, FO_PORT_CONS_14_KTS = ?, FO_PORT_CONS_15_KTS = ?, FO_PORT_CONS_16_KTS = ?, FO_PORT_CONS_17_KTS = ?, FO_PORT_CONS_18_KTS = ?, "
//			+ "FUEL_OIL_CST=?,"
//			+"  FRESH_WATER_CAPACITY = ?,"
//			+"  GEARED = ?,"
//			+"  GRT_NRT = ?,"
//			+"  HIGH_CUBE_LOAD = ?,"
//			+"  IMO_NUMBER = ?,"
//			+"  LOA_LBP_M = ?,"
//			+"  MGO_CONS_PORT = ?,"
//			+"  MGO_CONS_SEA = ?,"
//			+"  NOMINAL_TEUS = ?,"
//			+"  NO_OF_CREW = ?,"
//			+"  NO_OF_CRANES = ?,"
//			+"  OWNR = ?,"
//			+"  PER_AUX_CONS_SEA = ?,"
//			+"  PER_REEFER_CONS_PORT = ?,"
//			+"  PER_REEFER_CONS_SEA = ?,"
//			+"  PORT_CONS_IDLING = ?,"
//			+"  PORT_CONS_WITHOUT_CRANES = ?,"
//			+"  PORT_CONS_WITH_CRANES = ?,"
//			+"  REEFER_CAPACITY = ?,"
//			+"  REGISTRY = ?,"
//			+"  SATC_NO = ?,"
//			+"  STATUS = ?,"
//			+"  SUMMER_DWT_DRAFT = ?,"
//			+"  SWL_OF_CAPACITY = ?,"
//			+"  VESSEL_CODE = ?,"
//			+"  VESSEL_SPEED = ?,"
//			+"  MOBILE_NUMBER = ?,"
//			+ " NET_REG_TON = ?, "
//			+ " FLAG = ?,company=?,modified_by=?, modified_dt=now(),vp_approved_by=?,vp_approved_date=now() "
//			+"  WHERE VESSEL_APPROVAL_ID = ?";
	
	public static final String UPDATE_VESSEL_MASTER = "UPDATE VESSEL_APPROVAL SET "
		    + "BREADTH=?, BUILT=?, CALL_SIGN=?, CLS=?, CRANE_CAPACITY=?, DWT=?, EFFECTIVE_TEUS=?, FLAG_OFFICIAL_NUMBER=?, " // 1-8
		    + "FO_ME_CONS_8_KTS=?, FO_ME_CONS_9_KTS=?, FO_ME_CONS_10_KTS=?, FO_ME_CONS_11_KTS=?, " // 9-12
		    + "FO_ME_CONS_12_KTS=?, FO_ME_CONS_13_KTS=?, FO_ME_CONS_14_KTS=?, FO_ME_CONS_15_KTS=?, FO_ME_CONS_16_KTS=?, FO_ME_CONS_17_KTS=?, " // 13-18
		    + "FO_ME_CONS_18_KTS=?, FO_PORT_CONS_8_KTS=?, FO_PORT_CONS_9_KTS=?, FO_PORT_CONS_10_KTS=?, FO_PORT_CONS_11_KTS=?, FO_PORT_CONS_12_KTS=?, " // 19-24
		    + "FO_PORT_CONS_13_KTS=?, FO_PORT_CONS_14_KTS=?, FO_PORT_CONS_15_KTS=?, FO_PORT_CONS_16_KTS=?, FO_PORT_CONS_17_KTS=?, FO_PORT_CONS_18_KTS=?, " // 25-30
		    + "FO_TYPE=?, FUEL_OIL_CST=?, FRESH_WATER_CAPACITY=?, GEARED=?, GRT_NRT=?, HIGH_CUBE_LOAD=?, IMO_NUMBER=?, LOA_LBP_M=?, " // 31-38
		    + "MGO_CONS_PORT=?, MGO_CONS_SEA=?, NOMINAL_TEUS=?, NO_OF_CREW=?, NO_OF_CRANES=?, OWNR=?, PER_AUX_CONS_SEA=?, PER_REEFER_CONS_PORT=?, " // 39-46
		    + "PER_REEFER_CONS_SEA=?, PORT_CONS_IDLING=?, PORT_CONS_WITHOUT_CRANES=?, PORT_CONS_WITH_CRANES=?, REEFER_CAPACITY=?, REGISTRY=?, " // 47-52
		    + "SATC_NO=?, STATUS=?, SUMMER_DWT_DRAFT=?, SWL_OF_CAPACITY=?, VESSEL_CODE=?, VESSEL_SPEED=?, MOBILE_NUMBER=?, NET_REG_TON=?, " // 53-60
		    + "FLAG=?, company=?, modified_by=?, vp_approved_by=?, modified_dt=now(), vp_approved_date=now() " // 61-64
		    + "WHERE VESSEL_APPROVAL_ID = ?";
	
    public static final String GET_CHARTER_HIRE_HDR =  "SELECT CHARTER_HIRE_CODE, "
    		+"  vach.VESSEL_CODE,COALESCE(Vess.Vessel_Name,'-') as  Vessel_Name,"
    		+"  OWNR, "
    		+"  CHARTERER_CODE, "
    		+"  CURRENCY_CODE, "
    		+"  EXCHANGE_RATE, "
    		+"  TO_CHAR(OFF_HIRE_DATE,'dd/mm/yyyy hh24:mi') AS OFF_HIRE_DATE, "
    		+"  TO_CHAR(LAYCAN_DATE,'dd/mm/yyyy hh24:mi') AS LAYCAN_DATE, "
    		+"  coalesce(OFF_HIRE_HFO_QTY,'0') OFF_HIRE_HFO_QTY, "
    		+"  coalesce(OFF_HIRE_MGO_QTY,'0') OFF_HIRE_MGO_QTY, "
    		+"  coalesce(OFF_HIRE_HFO_PRICE,'0') OFF_HIRE_HFO_PRICE, "
    		+"  coalesce(OFF_HIRE_MGO_PRICE,'0') OFF_HIRE_MGO_PRICE, "
    		+"  TO_CHAR(ON_HIRE_DATE,'dd/mm/yyyy hh24:mi') AS ON_HIRE_DATE, "
    		+"  coalesce(ON_HIRE_HFO_QTY,'0') ON_HIRE_HFO_QTY, "
    		+"  coalesce(ON_HIRE_MGO_QTY,'0') ON_HIRE_MGO_QTY, "
    		+"  coalesce(ON_HIRE_HFO_PRICE,'0') ON_HIRE_HFO_PRICE, "
    		+"  coalesce(ON_HIRE_MGO_PRICE,'0') ON_HIRE_MGO_PRICE, "
    		+"  ADD_COMM, "
    		+"  TO_CHAR(CHARTER_FROM_DATE,'dd/mm/yyyy hh24:mi') AS CHARTER_FROM_DATE, "
    		+"  TO_CHAR(CHARTER_TO_DATE,'dd/mm/yyyy hh24:mi') AS CHARTER_TO_DATE, "
    		+"  BUNKER_REMARKS, "
    		+"  OWNR_BANK_DETAILS, "
    		+"  GENERAL_REMARKS,"
    		+"  coalesce(COMMUNICATION,'0') COMMUNICATION,"
    		+"  coalesce(LASHIN,'0') LASHIN,"
    		+"  REP_OR_VICTUAL,"
    		+"  CHARTER_PERIOD_MIN_TYPE, "
    		+"  coalesce(CHARTER_PERIOD_MIN_COUNT,'0') CHARTER_PERIOD_MIN_COUNT, "
    		+"  CHARTER_PERIOD_MAX_TYPE, "
    		+"  coalesce(CHARTER_PERIOD_MAX_COUNT,'0') CHARTER_PERIOD_MAX_COUNT, "
    		+"  coalesce(CHARTER_LIABILITY,'0') CHARTER_LIABILITY, COALESCE(TAB_NO,'') TAB_NO,coalesce(add_commision,'0') add_commision "
    		+" FROM VESSEL_APPROVAL_CHRTRHIRE_HDR vach left JOIN VESSEL_MASTER vess on Vess.Vessel_Code = vach.Vessel_code WHERE CHARTER_HIRE_CODE = ?";

    public static final String UPDATE_CHARTER_HIRE_HDR = "UPDATE VESSEL_APPROVAL_CHRTRHIRE_HDR "
			+"  SET ADD_COMM  = ?, "
			+"  BUNKER_REMARKS = ?, "
			+"  CHARTERER_CODE   = ?, "			
			+"  CHARTER_PERIOD_MIN_TYPE  = ?, "
			+"  CHARTER_PERIOD_MIN_COUNT = ?, "
			+"  CHARTER_PERIOD_MAX_TYPE  = ?, "
			+"  CHARTER_PERIOD_MAX_COUNT = ?, "
			+"  CURRENCY_CODE   = ?, "
			+"  EXCHANGE_RATE   = ?, "
			+"  GENERAL_REMARKS   = ?, "			
			+"  OFF_HIRE_HFO_QTY    = ?, "
			+"  OFF_HIRE_MGO_QTY   = ?, "
			+"  OFF_HIRE_HFO_PRICE   = ?, "
			+"  OFF_HIRE_MGO_PRICE = ?, "
			+"  ON_HIRE_DATE = ? , "
			+"  ON_HIRE_HFO_QTY = ?, "
			+"  ON_HIRE_MGO_QTY  = ?, "
			+"  ON_HIRE_HFO_PRICE = ?, "
			+"  ON_HIRE_MGO_PRICE = ?, "
			+"  OWNR = ?, "
			+"  OWNR_BANK_DETAILS = ?, "
			+"  CHARTER_LIABILITY = ?,"
			+ " COMMUNICATION = ?,"
			+ " LASHIN = ?,"
			+ " REP_OR_VICTUAL = ?, TAB_NO=?,CHARTER_FROM_DATE = ?,CHARTER_TO_DATE = ?,OFF_HIRE_DATE=?,laycan_date=?,add_commision=? WHERE CHARTER_HIRE_CODE = ?  ";
		

    public static final String GET_AUTO_GENERATE_NUMBER = "SELECT   CASE     WHEN MAX(charter_hire_code) IS NULL     THEN 'CH00001'     ELSE rpad(max(charter_hire_code),2,'CH')      ||lpad(cast(cast((SUBSTRING(max(charter_hire_code),3))as int)+1 as text),5,'0')   END   FROM VESSEL_APPROVAL_CHRTRHIRE_HDR";
    
    public static final String AUTO_GEN_NO_CH_CODE_FOR_PG = "SELECT CASE WHEN MAX(charter_hire_code) IS NULL THEN 'CH00001' ELSE rpad(MAX(charter_hire_code),2,'CH')|| "+ 
			"lpad(cast(cast((SUBSTRING(MAX(charter_hire_code),3)) as int)+1 as text),5,'0') END AS charter_hire_code "+ 
			"FROM VESSEL_APPROVAL_CHRTRHIRE_HDR ";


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
    		+"    OFF_HIRE_DATE "
    		+"    LAYCAN_DATE "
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
    		+ "   ?, "
    		+" ? " ;
    	

    public static final String GET_CHARTER_HIRE_DTL = "SELECT CHARTER_HIRE_CODE, "
    		+"  TO_CHAR(FROM_DATE,'dd/mm/yyyy hh24:mi') AS FROM_DATE, "
    		+"  TO_CHAR(TO_DATE,'dd/mm/yyyy hh24:mi') AS TO_DATE, "
    		+"  coalesce(CHARTER_HIRE_AMOUNT,'0') CHARTER_HIRE_AMOUNT, "
    		+"  coalesce(OWNERS_EXPENSES,'0') OWNERS_EXPENSES, "
    		+"  coalesce(JV_CHARTER_HIRE_AMOUNT,'0') JV_CHARTER_HIRE_AMOUNT, "
    		+"  CHARTER_LIABILITY, "
    		+"  SR_NO,coalesce(CEV_LL,'0') cevll,COALESCE(tab_no,'') tab_no, "
    		+ " coalesce(communication,'0') as  communication, coalesce(entertainment,'0') as  entertainment, coalesce(lashing,'0') as  lashing, coalesce(victualing,'0') as  victualing, coalesce(others,'0') as  others,add_comm as addComm,comevr as comEvr,comevrlash as comEvrLash "
    		+"	FROM VESSEL_APPROVAL_CHRTRHIRE_DTL WHERE CHARTER_HIRE_CODE = ? ORDER BY to_date(TO_CHAR(FROM_DATE,'dd/mm/yyyy hh24:mi'),'dd/mm/yyyy hh24:mi') ASC";

    

    public static final String GET_CHARTER_HIRE_DTL1 = " with a as( "+
    		"  SELECT a.CHARTER_HIRE_CODE,  "+
    		" 	   TO_CHAR(d.FROM_DATE,'dd/mm/yyyy hh24:mi') AS FROM_DATE,   "+
    		" 	  TO_CHAR(d.TO_DATE,'dd/mm/yyyy hh24:mi') AS TO_DATE,   "+
    		" 	   coalesce(CHARTER_HIRE_AMOUNT,'0') CHARTER_HIRE_AMOUNT,   "+
    		" 	   coalesce(OWNERS_EXPENSES,'0') OWNERS_EXPENSES,  "+
    		" 	   coalesce(JV_CHARTER_HIRE_AMOUNT,'0') JV_CHARTER_HIRE_AMOUNT,  "+
    		" 	   d.CHARTER_LIABILITY,   "+
    		" 	   SR_NO,coalesce(CEV_LL,'0') cevll,COALESCE(d.tab_no,'') tab_no,   "+
    		" 	  coalesce(d.communication,'0') as  communication, coalesce(entertainment,'0') as  entertainment, "+
    		" coalesce(lashing,'0') as  lashing, coalesce(victualing,'0') as  victualing, coalesce(others,'0') as  others,d.add_comm as addComm ,a.vessel_code  "+
    		"  		 	FROM   VESSEL_APPROVAL_CHRTRHIRE_HDR a INNER JOIN vessel_master c ON a.vessel_code=c.VESSEL_CODE     "+
    		"  left join VESSEL_APPROVAL_CHRTRHIRE_DTL d on a.charter_hire_code=d.charter_hire_code "+
    		"  where a.CHARTER_HIRE_CODE = ?  "+
    		" ) "+
    		" ,b as  "+
    		" ( "+
    		" select * from voyagecompletionDate cd inner join a on vessel_code =a.vessel_code where ( cd.status ='A' or  cd.status='PA') "+
    		" and completion_date is not null    "+
    		"  ) "+
    		" select distinct a.* ,case when (b.status ='A' or  b.status='PA')   then 'A' else '' end eStatus  "+
    		"  from a left join b on a.vessel_code= vessel and    "+
    		" completion_date::timestamp without time zone between a.from_date::timestamp without time zone and a.to_date::timestamp without time zone "+
    		" ORDER BY  SR_NO ";
    
    public static final String UPDATE_CHARTER_HIRE_DTL = "UPDATE VESSEL_APPROVAL_CHRTRHIRE_DTL"
    		+"	SET FROM_DATE =?,"
    		+"  TO_DATE = ?,"
    		+"  CHARTER_HIRE_AMOUNT = ?,"
    		+"  JV_CHARTER_HIRE_AMOUNT = ?,"
    		+"  OWNERS_EXPENSES = ? ,CEV_LL =?, tab_no=? ,communication=? ,entertainment=? ,lashing=? ,victualing=? ,others =?,add_comm=?,comevr=?,comevrlash=?  "
    		+"	WHERE CHARTER_HIRE_CODE = ?"
    		+"	AND SR_NO = ?";

    public static final String DELETE_CHARTER_HIRE_DTL = "DELETE from VESSEL_APPROVAL_CHRTRHIRE_DTL "
    	    		+"	WHERE"
    	    		+"  CHARTER_HIRE_CODE = :charterHireCode"
    	    		+"	AND SR_NO IN (:srNoSet)";

	public static final String INSERT_CHARTER_HIRE_DTL = "INSERT "
			+"	INTO VESSEL_APPROVAL_CHRTRHIRE_DTL "
			+"  ( "
			+"    CHARTER_HIRE_CODE, "
			+"    FROM_DATE, "
			+"    TO_DATE, "
			+"    CHARTER_HIRE_AMOUNT, "
			+"    JV_CHARTER_HIRE_AMOUNT, "
			+"    OWNERS_EXPENSES, "
			+"     CEV_LL,TAB_NO,communication,entertainment,lashing,victualing,others,add_comm,comevr ,comevrlash  "
			+"  ) "
			+"  VALUES "
			+"  ( "
			+"    ?, "
			+"    ?, "
			+"    ?, "
			+"    ?, "
			+"    ?, "
			+"    ? ,"
			+ "   ? ,"
			+ "   ? ,?,?,?,?,?,?,?,? )" ;

	public static final String INSERT_VESSEL_MASTER_DRAFT_MAIN = "INSERT "
			+ " INTO VESSEL_MASTER_DRAFT "
			+ " ( VESSEL_CODE,VESSEL_NAME,IMO_NO,FLAGOFFICIAL_NO,CALL_SIGN,YEAR_PLACE_BUILD,LOA_LBP,BEAM,GT_NT,NET_REG_TON,"
			+ "	SUMMER_DWT_DRAFT,NO_CREW,F_W_CAPACITY, FUEL_OIL_TYPE,F_O_CONSUM_SPEED,G_O_CONSUM, VESSEL_CAPACITY , CRANE_CAPACITY, NO_OF_REEFER ,"
			+ " GEARED, HIGH_CUBE_LOAD ,NO_OF_CRANES,STEAMING_FUEL,STEAMING_GAS,CLASS_CODE,DWT,REGISTRY ,NOMINAL_TEUS ,SATC_NO,FO_ME_CONS_12_KTS,"
			+ " FO_ME_CONS_13_KTS, FO_ME_CONS_15_KTS,FO_ME_CONS_16_KTS,FO_ME_CONS_17_KTS, PER_AUX_CONS_SEA, PORT_CONS_WITH_CRANES, PORT_CONS_WITHOUT_CRANES,"
			+ " PER_REEFER_CONS_SEA,PER_REEFER_CONS_PORT, MOBILE_NUMBER,STATUS, VESSEL_DRAFT_ID, CREATED_BY, CREATED_DT ,flag, VESSEL_ACTIVE "
			+ " ) "
			+ " VALUES "
			+ " ( ?,?,?,?,?,?,?,?,?,?,"
			+ "  ?,?,?,?,?,?,?,?,?,?,"
			+ "  ?,?,?,?,?,?,?,?,?,?,"
			+ "  ?,?,?,?,?,?,?,?,?,?,"
			+ " ?,?, ?,"
			+ " sysdate,"
			+ " 'S' ,"
			+ " 'Y'"
			+ " ) ";


	public static final String CHECK_VESSEL_CODE_MASTER_MAIN = "select count(*) from vessel_master where vessel_code = ? ";


	public static final String GET_VESSEL_DRAFT_ID = "select GET_SEQ(?,3,'VESSEL_DRAFT_ID','VESSEL_MASTER_DRAFT') as draftId from dual";


	public static final String VESSEL_OPERATION_STATUS = "UPDATE VESSEL_APPROVAL SET STATUS = ?, VESSEL_MASTER_CODE = ?,modified_by=?,modified_dt= now() "
			+"  WHERE VESSEL_APPROVAL_ID = ?";
	
public static final String UPDATE_VESSEL_MASTER_CODE = " update vessel_approval set vessel_master_code= ? where VESSEL_APPROVAL_ID = ? ";
	
	public static final String UPDATE_VESSEL_MASTER_FLAG = " update vessel_master set flag= ? where VESSEL_code = ? ";

	
	public static final String checkVesselCodeInVslMaster= " select count(*) as cnt from vessel_master where vessel_code =? or vessel_name= ? ";


	public static final String CHNAGE_VESSEL_OPERATION_STATUS = "UPDATE VESSEL_APPROVAL SET STATUS = ? WHERE VESSEL_APPROVAL_ID = ?";


	public static final String CHK_VESSEL_APPROVAL_CHARTERHIRE_HDR = "select count(*) from VESSEL_APPROVAL_CHRTRHIRE_HDR where vessel_approval_id = ?";


	public static final String UPDATE_VESSEL_APPROVAL_CHARTERHIRE_HDR = "update VESSEL_APPROVAL_CHRTRHIRE_HDR set vessel_code = ? where vessel_approval_id = ?" ;


	public static final String GET_CHARTER_HIRE_Stmt =  
			

			"  with a as (  "
			+" select  ROW_NUMBER() OVER (ORDER BY cast(CHARTERSTMTCODE as INT ) asc)   srno,a.charterhire_code charterhire_code,charterStmtCode,     "
			+" 	  to_char(charter_From_Period,'dd/mm/yyyy hh24:mi') charter_From_Period,to_char(charter_To_Period,'dd/mm/yyyy hh24:mi') charter_To_Period,     "  
			+" 	   round(coalesce(charter_Amount,'0')::numeric,2) charter_Amount ,round(coalesce(Comm_Lash,'0')::numeric,2) Comm_Lash ,round(coalesce(other,'0')::numeric,2) other,   "
			+" 	 // --round(coalesce(fo_onhire,'0')::numeric,2) fo_onhire,round(coalesce(go_onhire,'0')::numeric,2) go_onhire,  "
			+" 	 	round(coalesce(Gross_amount,'0')::numeric,2) Gross_amount,       "
			+" 	   round(coalesce(a.add_comm,'0')::numeric,2) add_comm ,round(coalesce(survey,'0')::numeric,2)  survey,round(coalesce(offhire_bunker,'0')::numeric,2) offhire_bunker,       "
			+" 	   round(coalesce(misc_agency,'0')::numeric,2) misc_agency ,round(coalesce(net_amount,'0')::numeric,2) net_amount,round(coalesce(remitted_amount,'0')::numeric,2) remitted_amount,    "  
			+" 	     to_char(remitted_date,'dd/mm/yyyy hh24:mi') remitted_date,split,coalesce(OTHERS_USED,'0') othersUsed,days, coalesce(a.tab_no,'') tab_no  ,      "
			+" 	  	c.vessel_approval_id,c.vessel_code,c.vessel_name,c.flag,b.charterer_code as chartererName,   "
			+" 	  on_hire_hfo_qty, on_hire_hfo_price,on_hire_mgo_qty,on_hire_mgo_price,  "
				  +" 	   round(coalesce(a.communication,'0')::numeric,2) communicationS, round(coalesce(entertainment,'0')::numeric,2) entertainmentS,   "
			+" 	  round(coalesce(lashing,'0')::numeric,2) lashingS, round(coalesce(victualing,'0')::numeric,2) victualingS,nullif(to_char(approved_dt,'dd/mm/yyyy'),'') approved_dt    "
			+" 	     from charterhire_statement a inner join vessel_approval_chrtrhire_hdr  b on a.charterhire_code=b.charter_hire_code      "
			+" 	  inner join vessel_approval c on c.charter_hire_code like '%' || ? || '%'       "
			+" 	  left join charter_remitted_records d on charterStmtCode::numeric=charterstmt_code and a.charterhire_code=d.charterhire_code  "
			+" 	  where a.charterhire_code = ? and net_amount<>'0' order by cast(CHARTERSTMTCODE as INT ) asc  "
		+" 	) ,getpin as  "
		+" 	( "
		+" 	 select (select vessel_code from vessel_approval_chrtrhire_hdr  where charter_hire_code =?) vessel_code , "
		+" 	 voucher_no payment_order_no,to_char(voucher_dt,'dd/mm/yyyy') payment_order_dt,bc_amount pay_amountusd from cashbank_pay_hdr where voucher_no in ( "
		+" 	select voucher_no from cashbank_pay_dtl where allocated_bill in ( "
		+" 	select payment_order_no from payment_order where pur_inv_no in ( "
		+" 	select distinct purchase_inv_no from purchase_invoice_dtl where act_name='10070004' and vessel in ( "
		+" 	select vessel_code from vessel_approval_chrtrhire_hdr  where charter_hire_code =?))  order by payment_order_dt asc )) "
		+" 	) ,filterbasedonDate as ( "
		+" 	select a.*,b.* from a a left outer join  getpin b on a.vessel_code=b.vessel_code  "
		+" 	where payment_order_dt::date >charter_From_Period::date+ (interval '2 day')  and payment_order_dt::date<=charter_to_Period::date+ (interval '2 day') order by srno asc "
		+" 	 ) ,getremaingData as ( "
		+" 	 select a.*,''::text vessel_code,''::text  payment_order_no ,''::text payment_order_dt,'0'::numeric as pay_amountusd from a where a.charterstmtcode not in (select charterstmtcode from filterbasedonDate) "
		+" 	 )select * from ( "
					 +" 	 select * from filterbasedonDate union select * from getremaingData) t  order by srno asc ";

/* " with a as( "
  +" select  ROW_NUMBER() OVER (ORDER BY cast(CHARTERSTMTCODE as INT ) asc)   srno,a.charterhire_code charterhire_code,charterStmtCode,    "
	+"  to_char(charter_From_Period,'dd/mm/yyyy hh24:mi') charter_From_Period,to_char(charter_To_Period,'dd/mm/yyyy hh24:mi') charter_To_Period,    "  
	+"   round(coalesce(charter_Amount,'0')::numeric,2) charter_Amount ,round(coalesce(Comm_Lash,'0')::numeric,2) Comm_Lash ,round(coalesce(other,'0')::numeric,2) other,  "
	// --round(coalesce(fo_onhire,'0')::numeric,2) fo_onhire,round(coalesce(go_onhire,'0')::numeric,2) go_onhire, 
	+" 	round(coalesce(Gross_amount,'0')::numeric,2) Gross_amount,      "
	+"   round(coalesce(a.add_comm,'0')::numeric,2) add_comm ,round(coalesce(survey,'0')::numeric,2)  survey,round(coalesce(offhire_bunker,'0')::numeric,2) offhire_bunker,    "  
	+"   round(coalesce(misc_agency,'0')::numeric,2) misc_agency ,round(coalesce(net_amount,'0')::numeric,2) net_amount,round(coalesce(remitted_amount,'0')::numeric,2) remitted_amount,  "   
	+"     to_char(remitted_date,'dd/mm/yyyy hh24:mi') remitted_date,split,coalesce(OTHERS_USED,'0') othersUsed,days, coalesce(a.tab_no,'') tab_no  ,   "  
	+"  	c.vessel_approval_id,c.vessel_code,c.vessel_name,c.flag,b.charterer_code as chartererName,  "
	+"  on_hire_hfo_qty, on_hire_hfo_price,on_hire_mgo_qty,on_hire_mgo_price, "
	+"   round(coalesce(a.communication,'0')::numeric,2) communicationS, round(coalesce(entertainment,'0')::numeric,2) entertainmentS,  "
	+"  round(coalesce(lashing,'0')::numeric,2) lashingS, round(coalesce(victualing,'0')::numeric,2) victualingS,nullif(to_char(approved_dt,'dd/mm/yyyy'),'') approved_dt  ,voucher_no, "
	+" (select  payment_order_no   from  payment_order where pur_inv_no = voucher_no  order by payment_order_dt asc limit 1), "
	+" (select  to_Char(payment_order_dt,'dd/mm/yyyy') as payment_order_dt  from  payment_order where pur_inv_no = voucher_no  order by payment_order_dt asc limit 1)  , "
	+" (select  pay_amountusd::numeric as pay_amountusd  from  payment_order where pur_inv_no = voucher_no  order by payment_order_dt asc limit 1)  "
	+"     from charterhire_statement a inner join vessel_approval_chrtrhire_hdr  b on a.charterhire_code=b.charter_hire_code     "
	+"  inner join vessel_approval c on c.charter_hire_code like '%' || ? || '%'      "
	+"  left join charter_remitted_records d on charterStmtCode::numeric=charterstmt_code and a.charterhire_code=d.charterhire_code "
	+"  where a.charterhire_code = ? and net_amount<>'0' order by cast(CHARTERSTMTCODE as INT ) asc  "
	+" ) "
	+"  select srno,charterhire_code,charterStmtCode,charter_From_Period ,charter_To_Period,charter_Amount,Comm_Lash, "
	+"   round(coalesce(other,'0')::numeric,2)  as other ,Gross_amount,add_comm,survey,offhire_bunker,misc_agency,net_amount,remitted_amount, "
   +" remitted_date,othersUsed,days,tab_no, vessel_approval_id, vessel_code, vessel_name, flag,   chartererName,communicationS,entertainmentS, lashingS,victualingS,approved_dt, "
   +" ( select voucher_dt payment_order_dt from cashbank_pay_hdr where voucher_no in (select  voucher_no  from  cashbank_pay_dtl where allocated_bill = payment_order_no)  order by voucher_dt asc limit 1), "
   +" ( select voucher_no payment_order_no from cashbank_pay_hdr where voucher_no in (select  voucher_no  from  cashbank_pay_dtl where allocated_bill = payment_order_no)  order by voucher_dt asc limit 1), "
  +" ( select coalesce(bc_amount,'0') pay_amountusd from cashbank_pay_hdr where voucher_no in (select  voucher_no  from  cashbank_pay_dtl where allocated_bill = payment_order_no)  order by voucher_dt asc limit 1)   from a ";
*/
  

				public static final String GET_CHARTER_HIRE_Stmt_Report =  	 "  select  ROW_NUMBER() OVER (ORDER BY cast(CHARTERSTMTCODE as INT ) asc) AS srno,charterhire_code charterHireCode,charterStmtCode charterHireStmtCode,"
						 + "to_char(charter_From_Period,'dd/mm/yyyy hh24:mi') charter_From_Period,to_char(charter_To_Period,'dd/mm/yyyy hh24:mi') charter_To_Period,"
						 + " coalesce(charter_Amount,'0') charter_Amount ,coalesce(Comm_Lash,'0') Comm_Lash ,coalesce(other,'0') other, "+
						 " coalesce(Gross_amount,'0') Gross_amount,coalesce(add_comm,'0') add_comm ,coalesce(survey,'0')  survey,coalesce(offhire_bunker,'0') offhire_bunker, "+
						 " coalesce(misc_agency,'0') misc_agency ,coalesce(net_amount,'0') net_amount,coalesce(remitted_amount,'0') remitted_amount,"
						 + "to_char(remitted_date,'dd/mm/yyyy hh24:mi') remitted_date,split,coalesce(OTHERS_USED,'0') othersUsed,simvesselname(vessel) vessel,days,coalesce(trim(to_char(cast(CHARTER_AMOUNT as double precision)  / nullif(days::numeric(18,2),'0') :: numeric,'99999999999999999D99')),'0')  as charterAmt    "
						 + " from charterhire_statement where charterStmtCode = ?  order by  cast(CHARTERSTMTCODE as INT ) asc ";
				
				public static final String sgetPeriodValuesNoSPlit =" select to_char(charter_From_Period,'dd/mm/yyyy hh24:mi') charter_From_Period,to_char(charter_To_Period,'dd/mm/yyyy hh24:mi') charter_To_Period, "+
						" CHARTER_AMOUNT,round(DAYS,2) as DAYS,trim(to_char(cast(CHARTER_AMOUNT as double precision)  / nullif(days::numeric(18,2),'0') :: int,'99999999999999999D99'))  as chartAmt,coalesce(OTHERS_USED,'0') othersUsed from charterhire_statement where CHARTERSTMTCODE= ? ";

				
				public static final String sgetPeriodValuesSPlit =" select to_char(charter_From_Period,'dd/mm/yyyy hh24:mi') charter_From_Period,to_char(charter_To_Period,'dd/mm/yyyy hh24:mi') charter_To_Period, "+
							" CHARTER_AMOUNT,round(DAYS,2) as DAYS,trim(to_char(cast(CHARTER_AMOUNT as double precision)  / nullif(days::numeric(18,2),'0') :: int,'99999999999999999D99'))  as chartAmt,coalesce(OTHERS_USED,'0') othersUsed from charterhire_statement where split= ? ";

			public static final String sCheckSplit = "select split from charterhire_statement where CHARTERSTMTCODE =?  ";

			public static final String sgetOtherUsedDet = " select insurance_id,type,amount from VESSEL_APPROVAL_INSURANCE where insurance_id in (?)";

			public static final String sGetAddComm =" select add_commision ,a.add_comm add_comm,survey,offhire_bunker,misc_agency from "
					+ " charterhire_statement a inner join VESSEL_APPROVAL_CHRTRHIRE_hdr on charterhire_code=charter_hire_code  where charterstmtcode= ? " ;
		//	= " select add_comm from charterhire_statement where charterstmtcode= ? ";
//" select add_comm from charterhire_statement where split= ? ";
			public static final String sGetAddCommWithSplit = " select add_commision ,a.add_comm add_comm,survey,offhire_bunker,misc_agency from "
					+ " charterhire_statement a inner join VESSEL_APPROVAL_CHRTRHIRE_hdr on charterhire_code=charter_hire_code  where split= ? " ;

			public static final String sGetCommLashing = " select  round(coalesce(communication,'0')::numeric,2)+ round(coalesce(entertainment,'0')::numeric,2)+  round(coalesce(lashing,'0')::numeric,2) + round(coalesce(victualing,'0')::numeric,2) as COMM_LASH     from charterhire_statement where charterstmtcode= ? ";

			public static final String sGetCommLashingWithSplit = " select  round(coalesce(communication,'0')::numeric,2) + round(coalesce(entertainment,'0')::numeric,2) +  round(coalesce(lashing,'0')::numeric,2) + round(coalesce(victualing,'0')::numeric,2) as COMM_LASH     from charterhire_statement where split= ? ";

			public static final String sGetTotalWithSplit= 
				 
			 " select  coalesce(CHARTER_AMOUNT::numeric,'0')+round(coalesce(communication,'0')::numeric,2)+ round(coalesce(entertainment,'0')::numeric,2)+  "+
			 " round(coalesce(lashing,'0')::numeric,2) + round(coalesce(victualing,'0')::numeric,2)+round(coalesce(other,'0')::numeric,2)  - coalesce(ADD_COMM::numeric,'0')-coalesce(survey::numeric,0)-coalesce(offhire_bunker::numeric,0)-coalesce(misc_agency::numeric,0)  as total "+
			  " from charterhire_statement where split=  ? ";
					//" select coalesce(sum(CHARTER_AMOUNT::numeric)+sum(COMM_LASH::numeric)+sum(OTHER::numeric)-sum(ADD_COMM::numeric),'0') as total from charterhire_statement where split= ? ";

			 public static final String sGetTotal = 
					 ""
							 + "with a as( "
							 + "							   select  coalesce(CHARTER_AMOUNT::numeric,'0')+round(coalesce(communication,'0')::numeric,2)+ round(coalesce(entertainment,'0')::numeric,2)+ "
							 + "							  round(coalesce(lashing,'0')::numeric,2)+ round (coalesce(victualing,'0')::numeric,2)+round(coalesce(other,'0')::numeric,2)  - coalesce(ADD_COMM::numeric,'0')-coalesce(survey::numeric,0)+coalesce(offhire_bunker::numeric,0)-coalesce(misc_agency::numeric,0)  as total "
							 + "							   from charterhire_statement where charterstmtcode=  ? "
							 + "							   ) ,b as( "
							 + "			  "
							 + "select case when (select count(*) from charterhire_statement_dtl where charterstmtcode= ?)=0 then 0  else (select sum(amount::numeric) from charterhire_statement_dtl where charterstmtcode=?)  end  as total2 "
							 + "							   ), c as ( "
							 + "							  "
							 + "select case when (select count(*) from charterhire_statement_sub_dtl where charterstmtcode= ?)=0 then 0  else (select sum(owner_amount::numeric) from charterhire_statement_sub_dtl where charterstmtcode= ?)  end  as total3 "
							 + "							 ) "
							 + "							 select total+total2-total3 as total from a,b,c";
					// "  select coalesce(sum(CHARTER_AMOUNT::numeric)+sum(COMM_LASH::numeric)+sum(OTHER::numeric)-sum(ADD_COMM::numeric),'0') as total from charterhire_statement where charterstmtcode=? ";

			 public static final String sGetbankDet =" select OWNR_BANK_DETAILS from VESSEL_APPROVAL_CHRTRHIRE_hdr where CHARTER_HIRE_CODE in (select CHARTERHIRE_CODE from charterhire_statement where  CHARTERSTMTCODE =? )  ";
			 
			 public static final String getBunkerValues = " select coalesce(on_hire_hfo_qty,'0') as fo_qty , coalesce(on_hire_hfo_price,'0') as fo_price, round(coalesce(on_hire_hfo_qty,'0')*coalesce(on_hire_hfo_price,'0'),2) as fo_total ,  coalesce(on_hire_mgo_qty,'0') as go_qty,coalesce(on_hire_mgo_price,'0') as go_price ,round(coalesce(on_hire_mgo_qty,'0') *coalesce(on_hire_mgo_price,'0'),2) as go_total from VESSEL_APPROVAL_CHRTRHIRE_hdr where charter_hire_code= ? ";
			 
			 public static final String getOtherValue = " select  coalesce(other,'0') as other from charterhire_statement where charterstmtcode= ? ";
			 
			 public static final String getCharterBunkerValues = "select count(*) from charterhire_statement where coalesce(fo_onhire,'0') + coalesce(go_onhire,'0') >0  and charterhire_code=? and charterstmtcode=? ";

			 
			 public static final String sGetCharterSoaPeriod =/* " select  ROW_NUMBER() OVER (ORDER BY to_number(trim(charterStmtCode)) asc) AS srno,charterhire_code charterHireCode,charterStmtCode charterHireStmtCode, "+
						" to_char(charter_From_Period,'dd/mm/yyyy hh24:mi') charter_From_Period,to_char(charter_To_Period,'dd/mm/yyyy hh24:mi') charter_To_Period, "+
						" coalesce(charter_Amount,'0') charter_Amount ,simvesselname(vessel) vessel,days,CHARTER_AMOUNT/days as charterAmt   "+
						" from charterhire_statement where vessel = ?  order by to_number(trim(charterStmtCode)) asc" ;*/

" select CHARTER_HIRE_CODE ,VESSEL_CODE,charter_From_Period,charter_To_Period,days,CHARTER_HIRE_AMOUNT charterAmt,CHARTER_HIRE_AMOUNT*days as charter_Amount from  "
+"(select h.CHARTER_HIRE_CODE,h.VESSEL_CODE, to_char(d.FROM_DATE,'dd/mm/yyyy hh24:mi')  charter_From_Period, "
+"  to_char(d.TO_DATE,'dd/mm/yyyy hh24:mi')  charter_To_Period, "
+" round(to_date(to_char(d.TO_DATE,'dd/mm/yyyy hh24:mi'),'dd/mm/yyyy hh24:mi')- to_date(to_char(d.FROM_DATE,'dd/mm/yyyy hh24:mi'),'dd/mm/yyyy hh24:mi'),2) days  ," 
+" CHARTER_HIRE_AMOUNT  from VESSEL_APPROVAL_CHRTRHIRE_hdr h left join VESSEL_APPROVAL_CHRTRHIRE_dtl d on h.CHARTER_HIRE_CODE = d.CHARTER_HIRE_CODE  "
+" where h.CHARTER_HIRE_CODE=? ORDER BY to_date(TO_CHAR(FROM_DATE,'dd/mm/yyyy hh24:mi'),'dd/mm/yyyy hh24:mi') ASC ) t ";
			 
			 public static final String sGetVesselname =" select vessel_name  from vessel_approval a inner join vessel_approval_chrtrhire_hdr b on  a.vessel_approval_id = b.vessel_approval_id  where b.charter_hire_code = ? "; 
			 
			 public static final String sGetCharterSoaCommLash  =" select   coalesce(sum(Comm_Lash :: numeric ),'0') Comm_Lash  from charterhire_statement where charterhire_code = ?   ";

			 public static final String sGetOtherUsed = "   SELECT  string_agg(coalesce(nullif(OTHERS_USED,''),'0'),',') as OTHERS_USED   FROM charterhire_statement  where charterhire_code = ?   and OTHERS_USED is not null ";
					 
					 //" SELECT coalesce(LISTAGG(OTHERS_USED, ',') WITHIN GROUP (ORDER BY OTHERS_USED),'0') OTHERS_USED FROM charterhire_statement where vessel = ?   and OTHERS_USED is not null ";

			 public static final String sGetAddCommCharterSoa = " select coalesce(sum(add_comm :: numeric),'0') add_comm from charterhire_statement where charterhire_code =     ? ";
			 
			 public static final String sGetTotalCharterSoa = "  select coalesce(sum(CHARTER_AMOUNT :: numeric)+sum(COMM_LASH :: numeric)+sum(OTHER :: numeric)-sum(ADD_COMM :: numeric),'0') as total from charterhire_statement where charterhire_code=? ";

			  
			 public static final String  sGetbankDetCharterSoa = " select OWNR_BANK_DETAILS from VESSEL_APPROVAL_CHRTRHIRE_hdr where CHARTER_HIRE_CODE =? ";


			public static final String GET_CHARTER_HIRE_CODE_FROM_VACH_HDR = "select charter_hire_code charterHireCode, COALESCE(TAB_NO,'') tabNo from VESSEL_APPROVAL_CHRTRHIRE_HDR where vessel_approval_id = ? order by tabno  asc";


			public static final String INSERT_CHARTER_HIRE_MULTIPLE_HDR  ="INSERT "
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
		    		+"   REP_OR_VICTUAL,TAB_NO,"
		    		+"    CHARTER_FROM_DATE, "
		    		+"    CHARTER_TO_DATE, "
		    		+"    OFF_HIRE_DATE,"
		    		+    "LAYCAN_DATE,add_commision,"
		    		+ "   vessel_flag " 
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
		    		+"    ?, "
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
		    		+ "   ?,?,?,?,?,?,?,'C') ";


			public static String getvesselcode="select vessel_code from  vessel_approval where vessel_approval_id=?";


			public static String getvesselcount ="select count(*) from vessel_approval where vessel_code=?";


			public static String checkveselname="with a as(select count(*) from vessel_master vm where upper(replace(vm.vessel_name,' ',''))=upper(replace(?,' ','')) "
					+ "or upper(replace(vm.vessel_code,' ',''))=upper(replace(?,' ',''))) select case when count > 0 then 'true' else 'false' end as count from a ";

	public static void main(String[] args) {
		System.out.println(UPDATE_CHARTER_HIRE_HDR);
	}
	
	public static final String INSERT_CUSTOMER = "insert into mlo_master(MLO_CODE, MLO_NAME, MLO_ADDRESS, MLO_ADDRESS1, "
			+ "MLO_COUNTRY_ID,  MLO_OFF_TEL_NUM, MLO_FAX_NUM, MLO_TELEX_NUM, " + "MLO_EMAIL, MLO_CREDIT_LIMIT, MLO_CURR_CODE, MLO_EXG_RATE, "
			+ "MLO_CONTACT_TEL_NUM, MLO_CONTACT_FAX_NUM, MLO_TYPE,  MLO_ACTIVE," + " MLO_JV_TYPE_SHARE_RVC, MLO_JV_TYPE_SLOT_SWAP, MLO_JV_TYPE_COST,"
			+ " MLO_JV_TYPE_DEAD_FREIGHT, EMAIL_BOOKING, EMAIL_PRICING_SALES, " + "EMAIL_OPERATIONS, EMAIL_FINANCE, MLO_BOOKING_CONTACT_PERSON, "
			+ "MLO_PRICING_CONTACT_PERSON, MLO_OPERATION_CONTACT_PERSON, " + "MLO_FINANCE_CONTACT_PERSON, MLO_BOOKING_EMAIL, MLO_PRICING_EMAIL"
			+ ", MLO_OPERATION_EMAIL, MLO_FINANCE_EMAIL, MLO_SHORT_NAME," + "created_by,created_date,acct_head_code,bl_related,type_of_cust,"
			+ "MLO_CITY,COMPANY_TYPE,MLO_AREA,ATTACH_FILE_FORMAT,CATEGORY,DEPOSITAMT,"
			+ "CONTROLLING_AGENT,SLOT_TYPE,CREDIT_MLO_TYPE,MLO_OR_PAYER,PAYMENT_CENTER_COUNTRY,"
			+ "IS_VSL_OPERATOR,MLO_CATEGORY,RELATED_PARTY,IS_SUB_SLOT,CREDIT_AMNT,CREDIT_DAYS ,FINANCE_ATTN, INVOICE_MAIL,is_charter) " + "values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, "
			+ "?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, LTRIM(RTRIM (?)), ?,current_timestamp,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	public static final String GET_GENERAL_INV_LOCATION = "select country as location from company_master where company_code = ?";
	
	public static final String GET_CHARTER_CODE =" select mlo_code from mlo_master where mlo_name= ? ";
	
	public static final String GET_VESSEL_BY_CHARTER_CODE= " select acct_head_code,company_code,company_name from vessel_approval_chrtrhire_hdr inner join vbusiness_associate on upper(ownr)=company_name where charter_hire_code = ? ";

	public static final String GET_SPlit_Count=" select count(*) from charterhire_statement  where charterhire_code=? and upper(tab_no)=upper(?)  and split=? ";

//	public static final String sgetSplitnos = " with a as (select charterstmtcode from charterhire_statement where charterstmtcode  = ? "
//    		+ " union "
//    		+ " select charterstmtcode from charterhire_statement where split = ?), "
//    		+ " b as (select charterstmtcode as bcharterstmtcode,split from charterhire_statement where null_or_empty(split)=false), "
//    		+ " c as (select * from a join b on a.charterstmtcode = b.bcharterstmtcode union select * from a join b on  a.charterstmtcode = b.split) "
//    		+ " select charterstmtcode from c union select split from c "; 
	
	public static final String GET_Invoice_data_with_split	= " select to_char(min(charter_from_period),'dd/mm/yyyy')  ,to_char(max(charter_to_period),'dd/mm/yyyy') ,sum(COALESCE(charter_amount,'0')::numeric) as charter_amount , "+
                          " sum(COALESCE(communication,'0')::numeric) as communication, sum(COALESCE(entertainment,'0')::numeric) as entertainment, "
                          + " sum(COALESCE(lashing,'0')::numeric) as lashing, sum(COALESCE(victualing,'0')::numeric) as victualing,sum(round(coalesce(cscomevr,'0')::numeric,2)) csComEvr,sum(round(coalesce(cscomevrlash,'0')::numeric,2)) csComEvrLash, "
                          + " sum(COALESCE(other,'0')::numeric) as other,sum(COALESCE(offhire_bunker,'0')::numeric) as offhire_bunker , COALESCE(add_comm,'0')::numeric as add_comm,"
                          + "(nvl((select sum( amount::numeric) from charterhire_statement_dtl sd where null_or_empty(amount)=false and  sd.charterstmtcode = charterhire_statement.charterstmtcode),0.0)"
                          		+ " - nvl((select sum(owner_amount::numeric) from charterhire_statement_sub_dtl sd where null_or_empty(owner_amount)=false and sd.charterstmtcode = charterhire_statement.charterstmtcode),0.0) ) dtlamt "
                          		+ " from   charterhire_statement where charterhire_code = ? and charter_no =? and upper(tab_no)=upper(?)  group by add_comm,charterstmtcode ";
	
	public static final String GET_Invoice_data = " select to_char(charter_from_period,'dd/mm/yyyy')   ,round(coalesce(cscomevr,'0')::numeric,2) cscomevr,round(coalesce(cscomevrlash,'0')::numeric,2) cscomevrlash, to_char(charter_to_period,'dd/mm/yyyy')  ,COALESCE(charter_amount,'0')::numeric as charter_amount ,"
			+ " COALESCE(communication,'0')::numeric as communication,COALESCE(entertainment,'0')::numeric as entertainment, "
			+ " COALESCE(lashing,'0')::numeric as lashing,COALESCE(victualing,'0')::numeric as victualing,COALESCE(other,'0')::numeric as other,"
			+ " COALESCE(offhire_bunker,'0')::numeric as offhire_bunker,COALESCE(add_comm,'0')::numeric as add_comm, "
			+ "(nvl((select sum( amount::numeric) from charterhire_statement_dtl  where null_or_empty(amount)=false and charterstmtcode in (select charterstmtcode from charterhire_statement where charterhire_code = ? and charter_no =? )),0.0)"
					+ " -nvl((select sum(owner_amount::numeric) from charterhire_statement_sub_dtl  where null_or_empty(owner_amount)=false and charterstmtcode in (select charterstmtcode from charterhire_statement where charterhire_code = ? and charter_no =? )),0.0) ) dtlamt "
					+ " from charterhire_statement where charterhire_code=?   and upper(tab_no)=upper(?)  and charterstmtcode=?" ;

	
	public static final String get_on_hire_price = " select (on_hire_hfo_qty*on_hire_hfo_price)::numeric(18,2) as on_hire_fo_price, (on_hire_mgo_qty*on_hire_mgo_price)::numeric(18,2) as on_hire_go_price from  vessel_approval_chrtrhire_hdr  where charter_hire_code= ? ";

	public static final String sgetvesselCompanyCode = " select company from vessel_approval where upper(vessel_code) =? ";
	
	public static final String Update_CharterHireStmtApproveDt = " update charterhire_statement set approved_dt= now() where charterstmtcode::int = ?::int ";

	public static final String GET_MAX_CHARTERSTMT = "(select max(charterstmtcode::int)+1 from charterhire_statement)";
	
	public static final String INSERT_VESSEL_CHARTER_STMT_DET = "insert into charterhire_statement (charterhire_code,charterStmtCode,charter_Amount,Comm_Lash ,other,Gross_amount, add_comm, survey ,offhire_bunker,misc_agency ,  net_amount, remitted_amount, tab_no,charter_from_period  ,charter_to_period, communication , entertainment , victualing , lashing,days,vessel,created_dt,formulate,split ) " 
+ " values(?,?,?,?,?,?,?,?,?,?,?,?,?,?::timestamp without time zone,?::timestamp without time zone,?,?,?,?,get_decimal_days(?::timestamp without time zone,?::timestamp without time zone),?,now(),?,?) ";

	public static final String DELETE_CHARTER_STMT = "delete from charterhire_statement where charterhire_code  =?   and charterstmtcode=?";

//	public static final String GET_SPLIT_ID_old = "select charterstmtcode from charterhire_statement  where charterhire_code=? and charter_to_period::timestamp=to_timestamp(?,'dd/mm/yyyy hh24:mi')::timestamp without time zone -interval '1 min'";
	public static final String GET_SPLIT_ID_old = "select  charterstmtcode   from charterhire_statement  where charterhire_code=? and charter_to_period::date=to_date(?,'dd/mm/yyyy') ";
	
	public static final String GET_SPLIT_ID = "select charterstmtcode from charterhire_statement where charter_no =? and charterhire_code=? order by charterstmtcode desc limit 1";

	public static final String SAVE_APPROVED_STATUS = "update charterhire_statement set approved_status=?,approved_dt=now() where charterstmtcode =?";

	public static final String SAVE_APPROVED_STATUS_NEW = "update charterhire_statement set approved_status=? ,approved_dt=now() where charterhire_code = ? and charter_no =? ";

	public static final String Split_Up_Chk = "select split from  charterhire_statement where charterstmtcode=?";


	public static final String SAVE_SPLITUP_STATUS = "update charterhire_statement set approved_status=? where split =?";


	public static final String GETowner_details = null;

	public static double convertStringToDouble(String s) {
		if (s == null || "null".equalsIgnoreCase(s)) {
			return 0;
		} else if (s.trim().length() <= 0) {
			return 0;
		} else {
			return Double.parseDouble(s);
		}
	}
	
	public static final String sgetPeriodValuesSPlit_new =" select to_char(charter_From_Period,'dd/mm/yyyy hh24:mi') charter_From_Period,to_char(charter_To_Period,'dd/mm/yyyy hh24:mi') charter_To_Period, "+
			" CHARTER_AMOUNT,round(DAYS,2) as DAYS,trim(to_char(cast(CHARTER_AMOUNT as double precision)  / nullif(days::numeric(18,2),'0') :: numeric,'99999999999999999D99'))  as chartAmt,coalesce(OTHERS_USED,'0') othersUsed from charterhire_statement where charterhire_code = ? and charter_no =?";

	public static final String sget_com_amt = "select sum(nvl(add_comm,'0.0')::numeric) as add_comm from charterhire_statement  where  charterhire_code = ? and charter_no =?";

	public static final String sGetCommLashingWithSplit_new = " select  round(coalesce(communication,'0')::numeric,2) communication,round(coalesce(entertainment,'0')::numeric,2) entertainment, round(coalesce(victualing,'0')::numeric,2) victualing ,round(coalesce(communication,'0')::numeric,2) + round(coalesce(entertainment,'0')::numeric,2) + round(coalesce(victualing,'0')::numeric,2) as COMM_LASH ,cscomevr as ls1,cscomevrlash as ls2, round(coalesce(lashing,'0')::numeric,2) as lashing,survey,offhire_bunker,misc_agency    from charterhire_statement where charterhire_code = ? and charter_no =? ";

	public static final String get_charter_expense_details = " select expenses ,amount from charterhire_statement_dtl  where  charterstmtcode in(select charterstmtcode from charterhire_statement where charterhire_code=? and charter_no=?) order by expenses";
	
	public static final String sGetAddCommWithSplit_new = " select add_commision ,a.add_comm add_comm,survey,offhire_bunker,misc_agency from "
			+ " charterhire_statement a inner join VESSEL_APPROVAL_CHRTRHIRE_hdr on charterhire_code=charter_hire_code where a.charterhire_code=? and a.charter_no=? ";

	public static final String get_other_expense_dtl = "select expenses ,amount from charterhire_statement_dtl  where  charterstmtcode in(select charterstmtcode from charterhire_statement where charterhire_code = ? and charter_no =? ) order by expenses";
	
	public static final String get_owner_other_expense_dtl = "select  owner_expenses,owner_amount from charterhire_statement_sub_dtl  where   charterstmtcode in(select charterstmtcode from charterhire_statement where charterhire_code = ? and charter_no =? ) and null_or_empty(owner_amount)=false order by owner_expenses";
	
	public static final String sGetTotalWithSplit_new="select sum(net_amount::numeric) as total   from charterhire_statement where  charterhire_code =? and charter_no =?  ";

	public static final String GET_ATTACHED_FILES_CHARTER = "select file_path||'/'||file_name as fileName from charterhire_statement_files  where charterstmtcode in(select charterstmtcode from charterhire_statement where charterhire_code=? and charter_no=? )";

	///-----------charter soa////////
	public static final String sGetCharterSoaPeriod_new = "with chacd as (select ?::text as chcd), "
			+ " chstmt as (select round(to_date(to_char( charter_to_period,'dd/mm/yyyy hh24:mi'),'dd/mm/yyyy hh24:mi')- to_date(to_char( charter_from_period,'dd/mm/yyyy hh24:mi'),'dd/mm/yyyy hh24:mi'),2) daydiff,* from charterhire_statement join chacd on charterhire_code  =chcd ), "
			+ " vac as ( select vacd.CHARTER_HIRE_CODE,VESSEL_CODE, vacd.FROM_DATE   charter_From_Periodvd,  vacd.TO_DATE charter_To_Periodvd,  round(to_date(to_char(vacd.TO_DATE,'dd/mm/yyyy hh24:mi'),'dd/mm/yyyy hh24:mi')- to_date(to_char(vacd.FROM_DATE,'dd/mm/yyyy hh24:mi'),'dd/mm/yyyy hh24:mi'),2) days  , "
			+ " CHARTER_HIRE_AMOUNT  from vessel_approval_chrtrhire_hdr vac join vessel_approval_chrtrhire_dtl vacd on vacd.charter_hire_code=vac.charter_hire_code and vac.charter_hire_code in(select * from chacd) ) "
			+ " select sum(charter_amount::numeric)charterAmt,sum(daydiff) days,charter_hire_amount,to_char(charter_from_periodvd,'dd/mm/yyyy hh24:mi') charter_from_periodvd,to_char(charter_to_periodvd,'dd/mm/yyyy hh24:mi') charter_to_periodvd from chstmt , vac where chstmt.charter_From_Period+(1 * interval '1 minute') between charter_From_Periodvd and charter_To_Periodvd group by charter_hire_amount,charter_from_periodvd,charter_To_Periodvd order by charter_To_Periodvd";

	public static final String sGetCharterSoaPeriod_new_dubai_visit = "with chacd as (select ?::text as chcd), "
			+ " chstmt as (select round(to_date(to_char( charter_to_period,'dd/mm/yyyy hh24:mi'),'dd/mm/yyyy hh24:mi')- to_date(to_char( charter_from_period,'dd/mm/yyyy hh24:mi'),'dd/mm/yyyy hh24:mi'),2) daydiff,* from charterhire_statement join chacd on charterhire_code  =chcd ), "
			+ " vac as ( select vacd.CHARTER_HIRE_CODE,VESSEL_CODE, vacd.FROM_DATE   charter_From_Periodvd,  vacd.TO_DATE charter_To_Periodvd,  round(to_date(to_char(vacd.TO_DATE,'dd/mm/yyyy hh24:mi'),'dd/mm/yyyy hh24:mi')- to_date(to_char(vacd.FROM_DATE,'dd/mm/yyyy hh24:mi'),'dd/mm/yyyy hh24:mi'),2) days  , "
			+ " CHARTER_HIRE_AMOUNT  from vessel_approval_chrtrhire_hdr vac join vessel_approval_chrtrhire_dtl vacd on vacd.charter_hire_code=vac.charter_hire_code and vac.charter_hire_code in(select * from chacd) ) "
			+ " select sum(charter_amount::numeric)charterAmt,sum(daydiff) days,charter_hire_amount,to_char(charter_from_period,'dd/mm/yyyy hh24:mi') charter_from_periodvd,to_char(charter_to_period,'dd/mm/yyyy hh24:mi') charter_to_periodvd from chstmt , vac where chstmt.charter_From_Period+(1 * interval '1 minute') between charter_From_Periodvd and charter_To_Periodvd group by charter_hire_amount,charter_from_period,charter_to_period order by charter_to_period";
	
	public static final String sget_com_amt_soa_new = "select  sum(add_comm::numeric) add_comm from charterhire_statement where charterhire_code  = ?  ";
	
	public static final String sGetCommLashing_soa_new = " select  sum(round(coalesce(communication,'0')::numeric,2)) communication,sum(round(coalesce(entertainment,'0')::numeric,2)) entertainment,sum( round(coalesce(victualing,'0')::numeric,2)) victualing ,sum(round(coalesce(communication,'0')::numeric,2)) + sum(round(coalesce(entertainment,'0')::numeric,2)) + sum(round(coalesce(victualing,'0')::numeric,2)) as COMM_LASH ,sum(cscomevr) as ls1,sum(cscomevrlash) as ls2, sum(round(coalesce(lashing,'0')::numeric,2)) as lashing,sum(survey::numeric) survey,sum(offhire_bunker::numeric) offhire_bunker,round(sum(misc_agency::numeric),2) misc_agency    from charterhire_statement where charterhire_code = ? ";
	
	public static final String get_other_expense_dtl_soa = "select  expenses ,sum(amount::numeric) amount from charterhire_statement_dtl  where  charterstmtcode in(select charterstmtcode from charterhire_statement where charterhire_code = ?  ) group by expenses order by expenses";

	public static final String get_owner_other_expense_dtl_soa = "select  owner_expenses,sum(owner_amount::numeric) owner_amount from charterhire_statement_sub_dtl  where   charterstmtcode in(select charterstmtcode from charterhire_statement where charterhire_code = ?  ) and null_or_empty(owner_amount)=false group by  owner_expenses order by owner_expenses";

	public static final String sGetTotalWithSoa_new="select  sum(net_amount::numeric) as total   from charterhire_statement where  charterhire_code = ?  ";

	 public static final String sGetbankDet_soa =" select OWNR_BANK_DETAILS from VESSEL_APPROVAL_CHRTRHIRE_hdr where CHARTER_HIRE_CODE in ( ? )  ";

	 public static final String get_remittance_dtl_soa = "  select sum(pay_amount) remitamt from payment_order where pur_inv_no in (  select distinct purchase_inv_no from purchase_invoice_dtl where act_name='10070004' and vessel in (  	select vessel_code from vessel_approval_chrtrhire_hdr  where charter_hire_code = ? )) ";

	 public static final String get_remittance_dtl_soa_with_CN_CHDATE = " select sum(pay_amount) remitamt from payment_order po where po.payment_order_no in (select payment_order_no from payment_order where pur_inv_no in (select distinct pih.invoice_no from purchase_invoice_hdr pih where pih.invoice_no in (select distinct purchase_inv_no from purchase_invoice_dtl where act_name='10070004' and vessel in (select vessel_code from vessel_approval_chrtrhire_hdr  where charter_hire_code =?)) and partyinvoice_dt  between (select min(charter_from_period) from charterhire_statement  where charterhire_code =?) and (select max(charter_to_period) from charterhire_statement  where charterhire_code =?))) ";
	
	 public static final String UPDATE_VSL_APPRVL_RDLVRY = "update vessel_approval set redelivered =?, redelivered_date = to_date(?,'dd/mm/yyyy')  where vessel_approval_id=?";
	 
	 public static final String UPDATE_VSL_APPRVL_RDLVRY_rtbck = "update vessel_approval set redelivered =?, return_back_date = to_date(?,'dd/mm/yyyy')  where vessel_approval_id=?";


	public static final String UPDATE_VESSEL_DETAIL_APPPRVL ="UPDATE VESSEL_APPROVAL SET"
			+"  BREADTH = ?,"
			+"  BUILT = ?,"
			+"  CALL_SIGN = ?,"
			+"  CLS = ?,"
			+"  CRANE_CAPACITY = ?,"
			+"  DWT = ?,"
			+"  EFFECTIVE_TEUS = ?,"
			+"  FLAG_OFFICIAL_NUMBER = ?,"
			+"  FO_ME_CONS_8_KTS = ?, FO_ME_CONS_9_KTS = ?, FO_ME_CONS_10_KTS = ?, FO_ME_CONS_11_KTS = ?,"
			+"  FO_ME_CONS_12_KTS = ?,"
			+"  FO_ME_CONS_13_KTS = ?,"
			+"  FO_ME_CONS_14_KTS = ?,"
			+"  FO_ME_CONS_15_KTS = ?,"
			+"  FO_ME_CONS_16_KTS = ?,"
			+"  FO_ME_CONS_17_KTS = ?,"
			+"  FO_ME_CONS_18_KTS = ?, FO_PORT_CONS_8_KTS = ?, FO_PORT_CONS_9_KTS = ?, FO_PORT_CONS_10_KTS = ?, FO_PORT_CONS_11_KTS = ?, FO_PORT_CONS_12_KTS = ?, "
		    +"  FO_PORT_CONS_13_KTS = ?, FO_PORT_CONS_14_KTS = ?, FO_PORT_CONS_15_KTS = ?, FO_PORT_CONS_16_KTS = ?, FO_PORT_CONS_17_KTS = ?, FO_PORT_CONS_18_KTS = ?, "
			+"  FO_TYPE = ?,"
			+ "FUEL_OIL_CST=?,"
			+"  FRESH_WATER_CAPACITY = ?,"
			+"  GEARED = ?,"
			+"  GRT_NRT = ?,"
			+"  HIGH_CUBE_LOAD = ?,"
			+"  IMO_NUMBER = ?,"
			+"  LOA_LBP_M = ?,"
			+"  MGO_CONS_PORT = ?,"
			+"  MGO_CONS_SEA = ?,"
			+"  NOMINAL_TEUS = ?,"
			+"  NO_OF_CREW = ?,"
			+"  NO_OF_CRANES = ?,"
			+"  OWNR = ?,"
			+"  PER_AUX_CONS_SEA = ?,"
			+"  PER_REEFER_CONS_PORT = ?,"
			+"  PER_REEFER_CONS_SEA = ?,"
			+"  PORT_CONS_IDLING = ?,"
			+"  PORT_CONS_WITHOUT_CRANES = ?,"
			+"  PORT_CONS_WITH_CRANES = ?,"
			+"  REEFER_CAPACITY = ?,"
			+"  REGISTRY = ?,"
			+"  SATC_NO = ?,"
			+"  STATUS = ?,"
			+"  SUMMER_DWT_DRAFT = ?,"
			+"  SWL_OF_CAPACITY = ?,"			
			+"  VESSEL_SPEED = ?,"
			+"  MOBILE_NUMBER = ?,"
			+ " NET_REG_TON = ?, "
			+ " FLAG = ?,company=?,MODIFIED_BY=?,MODIFIED_DT=now(),"
			+" service_speed=?,max_bunker_capacity=?,trading_limits=?,insured_value=?,owner_pi_club=?,charterer_pi_club=?,ship_broker=?,agreement_place=?,agreement_date=to_timestamp(?, 'dd/mm/yyyy'),"
			+"price_on_delivery=?,price_on_redelivery=?,place_of_delivery=?,place_of_redelivery=?,earliest_date_delivery=to_timestamp(?, 'dd/mm/yyyy'),"
			+ "latest_date_delivery=to_timestamp(?, 'dd/mm/yyyy'),period_of_charter=?,rate_of_hire_per_day=?,general_average=?,law_and_arbitration=?,brokerage_commission=?"
			+"  WHERE VESSEL_APPROVAL_ID = ?";	
	public static final String  UPDATE_VESSEL_MASTER_EDIT="UPDATE VESSEL_MASTER  SET FLAG=?,IMO_NO=?,YEAR_PLACE_BUILD=?,GT_NT=?,NO_CREW=?,"
			+"FUEL_OIL_TYPE=?,FUEL_OIL_CST=?,CRANE_CAPACITY=?,DWT=?,REGISTRY=?,NOMINAL_TEUS=?,SATC_NO=?,NET_REG_TON=?,PER_AUX_CONS_SEA=?,LOA_LBP=?,FLAGOFFICIAL_NO=?,F_W_CAPACITY=?,"
			+"GEARED=?,CALL_SIGN=?,"
			+"FO_ME_CONS_8_KTS=?, FO_ME_CONS_9_KTS=?, FO_ME_CONS_10_KTS=?, FO_ME_CONS_11_KTS=?,"
			+ "FO_ME_CONS_12_KTS=?,FO_ME_CONS_13_KTS=?,FO_ME_CONS_14_KTS=?,FO_ME_CONS_15_KTS=?,FO_ME_CONS_16_KTS=?,FO_ME_CONS_17_KTS=?,"
			+"FO_ME_CONS_18_KTS=?, FO_PORT_CONS_8_KTS=?, FO_PORT_CONS_9_KTS=?, FO_PORT_CONS_10_KTS=?, FO_PORT_CONS_11_KTS=?, FO_PORT_CONS_12_KTS=?, "
			+"FO_PORT_CONS_13_KTS=?, FO_PORT_CONS_14_KTS=?, FO_PORT_CONS_15_KTS=?, FO_PORT_CONS_16_KTS=?, FO_PORT_CONS_17_KTS=?, FO_PORT_CONS_18_KTS=?, "
			+ " NO_OF_CRANES=?,PORT_CONS_WITH_CRANES=?,"
			+"PORT_CONS_WITHOUT_CRANES=?, HIGH_CUBE_LOAD=?,PER_REEFER_CONS_SEA=?,PER_REEFER_CONS_PORT=?,MOBILE_NUMBER=?,VESSEL_CAPACITY=?,MODIFIED_BY=?,MODIFIED_DT=now() WHERE VESSEL_CODE= ?";


//	public static final String INSERT_VESSEL_MASTER =  " INSERT INTO VESSEL_MASTER (VESSEL_CODE, VESSEL_NAME, OWNERS, IMO_NO, FLAGOFFICIAL_NO," 
//			+ " CALL_SIGN, YEAR_PLACE_BUILD, LOA_LBP, BEAM, GT_NT, NET_REG_TON," 
//			+ " SUMMER_DWT_DRAFT, NO_CREW, F_W_CAPACITY, F_O_CAPACITY, FUEL_OIL_TYPE,FUEL_OIL_CST," 
//			+ " F_O_CONSUM_SPEED, G_O_CAPACITY, GAS_OIL_TYPE, G_O_CONSUM, VESSEL_SPEED," 
//			+ " VESSEL_CAPACITY, CREATED_BY, CREATED_DT," 
//			+ " CRANE_CAPACITY, NO_OF_REEFER,NO_OF_REEFER_UNDER," 
//			+ " HIGH_CUBE_LOAD, SWL_CAPACITY,NO_OF_CRANES," 
//			+ " STEAMING_FUEL, STEAMING_GAS, VESSEL_ACTIVE, GEARED, DECK, FLAG,CLASS_CODE,summer_Draft, DWT, REGISTRY, NOMINAL_TEUS, SATC_NO, FO_ME_CONS_12_KTS, FO_ME_CONS_13_KTS,FO_ME_CONS_14_KTS, FO_ME_CONS_15_KTS, FO_ME_CONS_16_KTS, "+ 
//"FO_ME_CONS_17_KTS, PER_AUX_CONS_SEA, PORT_CONS_WITH_CRANES, PORT_CONS_WITHOUT_CRANES, PER_REEFER_CONS_SEA, PER_REEFER_CONS_PORT,"+ 
//"MOBILE_NUMBER,STATUS,FROM_DATE,TO_DATE, COMMERCIAL_CATEGORY,Commercial_Vessel_Type,charter_type )" 
//			+ " VALUES (?, ?,?,?,"
//			+ " ?, ?,?, ?,?,?," 
//			+ " ?, ?, ?, ?," 
//			+ " ?,?,?, ?,?, ?," 
//			+ " ?, ?,?, ?, now()," 
//			+ " ?, ?,?, ?,?, ?, ?, "
//			+ "?, ?, ?, ?, ?,?,?, ?, ?,?,?, ?, ?,?, ?,?, ?, ?, "+
//			"?,?, ?, ?, ? , ?, null, null, ?,?,?)";
	
	public static final String INSERT_VESSEL_MASTER = "INSERT INTO VESSEL_MASTER (VESSEL_CODE, VESSEL_NAME, OWNERS, IMO_NO, FLAGOFFICIAL_NO, " 
		    + "CALL_SIGN, YEAR_PLACE_BUILD, LOA_LBP, BEAM, GT_NT, NET_REG_TON, SUMMER_DWT_DRAFT, NO_CREW, F_W_CAPACITY, F_O_CAPACITY, " 
		    + "FUEL_OIL_TYPE, FUEL_OIL_CST, F_O_CONSUM_SPEED, G_O_CAPACITY, GAS_OIL_TYPE, G_O_CONSUM, VESSEL_SPEED, VESSEL_CAPACITY, CREATED_BY, CREATED_DT, " 
		    + "CRANE_CAPACITY, NO_OF_REEFER, NO_OF_REEFER_UNDER, HIGH_CUBE_LOAD, SWL_CAPACITY, NO_OF_CRANES, STEAMING_FUEL, STEAMING_GAS, VESSEL_ACTIVE, " 
		    + "GEARED, DECK, FLAG, CLASS_CODE, summer_Draft, DWT, REGISTRY, NOMINAL_TEUS, SATC_NO, " 
		    + "FO_ME_CONS_8_KTS, FO_ME_CONS_9_KTS, FO_ME_CONS_10_KTS, FO_ME_CONS_11_KTS, FO_ME_CONS_12_KTS, FO_ME_CONS_13_KTS, FO_ME_CONS_14_KTS, " 
		    + "FO_ME_CONS_15_KTS, FO_ME_CONS_16_KTS, FO_ME_CONS_17_KTS, FO_ME_CONS_18_KTS, " 
		    + "FO_PORT_CONS_8_KTS, FO_PORT_CONS_9_KTS, FO_PORT_CONS_10_KTS, FO_PORT_CONS_11_KTS, FO_PORT_CONS_12_KTS, FO_PORT_CONS_13_KTS, " 
		    + "FO_PORT_CONS_14_KTS, FO_PORT_CONS_15_KTS, FO_PORT_CONS_16_KTS, FO_PORT_CONS_17_KTS, FO_PORT_CONS_18_KTS, " 
		    + "PER_AUX_CONS_SEA, PORT_CONS_WITH_CRANES, PORT_CONS_WITHOUT_CRANES, PER_REEFER_CONS_SEA, PER_REEFER_CONS_PORT, " 
		    + "MOBILE_NUMBER, STATUS, FROM_DATE, TO_DATE, COMMERCIAL_CATEGORY, Commercial_Vessel_Type, charter_type) " 
		    + "VALUES ("
		    + "?,?,?,?,?, ?,?,?,?,?, ?,?,?,?,?, ?,?,?,?,?, ?,?,?,?,now(), " // 1-24 (25 is now)
		    + "?,?,?,?,?, ?,?,?,?,?, ?,?,?,?,?, ?,?,?, " // 26-43
		    + "?,?,?,?,?,?,?, ?,?,?,?, " // 44-54
		    + "?,?,?,?,?,?,?,?,?,?,?, " // 55-65
		    + "?,?,?,?,?, ?,?,?,?,?,?,?)";
	public static final String  get_insurance_details= "SELECT (select vessel_code from VESSEL_APPROVAL where VESSEL_APPROVAL_ID =vai.VESSEL_APPROVAL_ID limit 1) vesselCode,(select vessel_name from VESSEL_APPROVAL where VESSEL_APPROVAL_ID =vai.VESSEL_APPROVAL_ID limit 1) vesselName, VESSEL_APPROVAL_ID as vesselApprovalId, INSURANCE_ID as insuranceId, TYPE as insuranceType, TO_CHAR(PERIOD_FROM, 'dd/mm/yyyy') AS periodFrom, TO_CHAR(PERIOD_TO, 'dd/mm/yyyy') AS periodTo, COALESCE(AMOUNT, 0) AS AMOUNT, INVOICE_NO invoiceNo, REMARKS, ALLOCATION_TYPE_CODE as allocationTypeCode, COALESCE(UPPER(TAB_NO), '') as tabNo "
					+ " FROM VESSEL_APPROVAL_INSURANCE vai "
					+ " WHERE now()::date between PERIOD_FROM::date and PERIOD_TO::date "
					+ " UNION "
					+ " SELECT (select vessel_code from VESSEL_APPROVAL where VESSEL_APPROVAL_ID =VESSEL_APPROVAL.VESSEL_APPROVAL_ID limit 1) vesselCode,(select vessel_name from VESSEL_APPROVAL where VESSEL_APPROVAL_ID =VESSEL_APPROVAL.VESSEL_APPROVAL_ID limit 1) vesselName,'00' AS vesselApprovalId, '00' AS insuranceId, 'CL' AS insuranceType, TO_CHAR(FROM_DATE, 'dd/mm/yyyy') AS periodFrom, TO_CHAR(TO_DATE, 'dd/mm/yyyy') AS periodTo, COALESCE(PER_DAY_PREMIUM, 0) AS AMOUNT, 'xxx' AS invoiceNo, '' AS REMARKS, 'PD' as allocationTypeCode, (SELECT MAX(UPPER(TAB_NO)) TAB_NO FROM VESSEL_APPROVAL_CHRTRHIRE_HDR WHERE VESSEL_APPROVAL_ID =VESSEL_APPROVAL_ID LIMIT 1 ) as tabNo "
					+ " FROM INSURANCE_TYPE_CL A "
					+ " INNER JOIN INSURANCE_MASTER B ON A.INSURANCE_MASTER_ID = B.INSURANCE_MASTER_ID "
					+ " INNER JOIN VESSEL_APPROVAL ON B.VESSEL_CODE = VESSEL_MASTER_CODE "
					+ " WHERE  now()::date between FROM_DATE::date and TO_DATE::date ";


	public static final String UPDATE_VESSEL_CODE = "UPDATE VESSEL_APPROVAL SET STATUS ='A',vessel_master_code =?,modified_by=?,modified_dt= now(),vessel_code=?  WHERE vessel_approval_id= ? ";


	public static final String NEW_VESSEL_DETAILS = "SELECT BREADTH,  BUILT,  CALL_SIGN, CHARTER_HIRE_CODE,CLS, coalesce(CRANE_CAPACITY,'0') CRANE_CAPACITY, DWT,  EFFECTIVE_TEUS, FLAG_OFFICIAL_NUMBER, FO_ME_CONS_8_KTS, FO_ME_CONS_9_KTS, FO_ME_CONS_10_KTS, FO_ME_CONS_11_KTS, "
			+ "FO_ME_CONS_12_KTS,  FO_ME_CONS_13_KTS,  FO_ME_CONS_14_KTS, FO_ME_CONS_15_KTS,  FO_ME_CONS_16_KTS, FO_ME_CONS_17_KTS,"
			 + "FO_ME_CONS_18_KTS, FO_PORT_CONS_8_KTS, FO_PORT_CONS_9_KTS, FO_PORT_CONS_10_KTS, FO_PORT_CONS_11_KTS, FO_PORT_CONS_12_KTS, "
			    + "FO_PORT_CONS_13_KTS, FO_PORT_CONS_14_KTS, FO_PORT_CONS_15_KTS, FO_PORT_CONS_16_KTS, FO_PORT_CONS_17_KTS, FO_PORT_CONS_18_KTS, "
			+ "FO_TYPE,  FUEL_OIL_CST, coalesce(FRESH_WATER_CAPACITY,'0') FRESH_WATER_CAPACITY, "
			+ "GEARED, GRT_NRT,NET_REG_TON, HIGH_CUBE_LOAD, IMO_NUMBER,  LOA_LBP_M,  MGO_CONS_PORT,  MGO_CONS_SEA, NOMINAL_TEUS,  coalesce(NO_OF_CREW,'0') NO_OF_CREW, "
			+ "coalesce(NO_OF_CRANES,'0') NO_OF_CRANES,  OWNR,  PER_AUX_CONS_SEA,  PER_REEFER_CONS_PORT,  PER_REEFER_CONS_SEA, PORT_CONS_IDLING,PORT_CONS_WITHOUT_CRANES, "
			+ "PORT_CONS_WITH_CRANES, coalesce(REEFER_CAPACITY,'0') REEFER_CAPACITY ,  REGISTRY,  SATC_NO,STATUS,FLAG,SUMMER_DWT_DRAFT,coalesce(SWL_OF_CAPACITY,'-') SWL_OF_CAPACITY, "
			+ "VESSEL_APPROVAL_ID,VESSEL_CODE,coalesce(VESSEL_MASTER_CODE,'-') VESSEL_MASTER_CODE, VESSEL_NAME,coalesce(VESSEL_SPEED,'-') VESSEL_SPEED, "
			+ "coalesce(MOBILE_NUMBER,'-') MOBILE_NUMBER ,VESSEL_REQUEST_ID,COMPANY, BUNKER_DESCRIPTION,  v.vendor_short_name  as vendorshortname"
			+ " FROM VESSEL_APPROVAL LEFT JOIN BUNKER_TYPE ON BUNKER_ID = FO_TYPE  LEFT JOIN vendor_master v ON v.vendor_code= ownr where vessel_code = ? and  IMO_NUMBER is not null";


}
