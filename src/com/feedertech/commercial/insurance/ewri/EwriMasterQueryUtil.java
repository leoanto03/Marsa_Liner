package com.feedertech.commercial.insurance.ewri;

public class EwriMasterQueryUtil {

	//@formatter:off
	
	public static final String getFromToDate ="select to_char(sch_start_date,'dd/mm/yyyy') fromDate,to_char(sch_end_date,'dd/mm/yyyy') toDate from voyage  where voyage_id =? ";
	
	public static final String SAVE_INSURANCE_TYPE_EW = "INSERT INTO INSURANCE_TYPE_EW( "
			+ "	INSURANCE_MASTER_ID, BROKER_CODE, INSURER_CODE, FROM_DATE, TO_DATE, VALUE,  INCREASED_VALUE, RATE_VALUE, RATE_INCREASED_VALUE,"
			+ "	RATE_WAR_RISK,    PREMIUM_VALUE,    PREMIUM_INCREASED_VALUE, PREMIUM_WAR_RISK,    DEDUCTIBLES,    MDAD,    TOTAL,vessel_sold_date,ewInType,ew_voyage,calcType,ncb,loh_value) "
			+ "	VALUES  (?, ?, ?,  to_timestamp(?, 'dd/mm/yyyy'),  to_timestamp(?, 'dd/mm/yyyy'), ?, ?,  ?, ?, ?, ?, ?, ?, ?, ?, ?, to_timestamp(?, 'dd/mm/yyyy') ,?,?,?,?,?) returning insurance_type_id";

	public static final String GET_VESSEL_WITH_INSURANCE_LIST = " SELECT im.INSURANCE_MASTER_ID insuranceMasterId ,v.vessel_name vesselName,im.vessel_code, INSURANCE_TYPE_ID insuranceTypeId, BROKER_CODE brokerCode, INSURER_CODE insurerCode,  TO_CHAR(hm.FROM_DATE,'dd/mm/yyyy') as fromDate,"
			+ " TO_CHAR(hm.TO_DATE,'dd/mm/yyyy') as toDate,  round(VALUE,2) as values, round(INCREASED_VALUE,2) as increasedValue, round(RATE_VALUE,2) as rateValue, round(RATE_INCREASED_VALUE,2) as rateIncreasedValue, round(RATE_WAR_RISK,2) as rateWarRisk,  round(PREMIUM_VALUE,2) as premiumValue, "
			+ " round(PREMIUM_INCREASED_VALUE,2) as premiumIncreasedValue,round((PREMIUM_VALUE+PREMIUM_INCREASED_VALUE)*0.005,2) as issuanceFee,round((PREMIUM_VALUE+PREMIUM_INCREASED_VALUE+((PREMIUM_VALUE+PREMIUM_INCREASED_VALUE)*0.005 )),2)as totalIssuance,  round(PREMIUM_WAR_RISK,2) premiumWarRisk,round((PREMIUM_WAR_RISK*0.005),2) warIssuance,"
			+ " round(PREMIUM_WAR_RISK+(PREMIUM_WAR_RISK*0.005),2) totalWar, round(DEDUCTIBLES,2) deductibles, round(MDAD,2) as mdad, round(TOTAL,2) as total,TO_CHAR(vessel_sold_date,'dd/mm/yyyy') as vesselSolddate,calcType,ncb,loh_value lohValue FROM INSURANCE_TYPE_ew hm  join insurance_master im on im.insurance_master_id=hm.insurance_master_id "
			+ " join vessel_master v  on v.vessel_code=im.vessel_code order by INSURANCE_TYPE_ID desc";

	public final static String getEditValues = "select INSURANCE_MASTER_ID insranceMasterId, BROKER_CODE brokerCode, INSURER_CODE insurerCode, FROM_DATE fromDate, TO_DATE toDate, VALUE, "
			+ " INCREASED_VALUE increasedValue, RATE_VALUE rateValue, RATE_INCREASED_VALUE rateIncreasedValue, 	RATE_WAR_RISK rateWarRisk,    PREMIUM_VALUE premiumValue,    PREMIUM_INCREASED_VALUE premiumIncreasedValue,"
			+ " PREMIUM_WAR_RISK as premiumWarRisk,    DEDUCTIBLES,    MDAD,    TOTAL,vessel_sold_date vesselSolddate,insurance_type_id insuranceTypeId,ew_voyage ewVoyage,calcType,ncb,loh_value lohValue  from insurance_type_ew   where insurance_type_id = ?::integer";

	public static final String UPDATE_INSURANCE_TYPE_EW = "UPDATE INSURANCE_TYPE_EW SET BROKER_CODE = ?, INSURER_CODE = ?, FROM_DATE = to_timestamp(?, 'dd/mm/yyyy'), TO_DATE = to_timestamp(?, 'dd/mm/yyyy'),"
			+ " VALUE = ?, INCREASED_VALUE = ?, RATE_VALUE = ?, RATE_INCREASED_VALUE = ?, RATE_WAR_RISK = ?, PREMIUM_VALUE = ?, PREMIUM_INCREASED_VALUE = ?,"
			+ " PREMIUM_WAR_RISK = ?, DEDUCTIBLES = ?, MDAD = ?, TOTAL = ? ,vessel_sold_date=to_timestamp(?, 'dd/mm/yyyy'),ewInType=?, calcType=?,ncb=?,loh_value=? WHERE  INSURANCE_TYPE_ID = ?";

	public static final String VOY_COUNT = "select count(*) from insurance_type_ew where insurance_master_id  =? and ew_voyage=?";
	
	public static final String OVERLAP_COUNT = "select count(*) from insurance_type_ew where insurance_master_id  =? and (to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy')) overlaps (from_date::date,to_date::date)";
	
	public static final String get_hdr_details = "select ew_voyage ewVoyage,ewintype,vessel_code vessel,for_year from insurance_type_ew ie join insurance_master im on im.insurance_master_id=ie.insurance_master_id where insurance_type_id=? ";
	
	public static final String DELETE_INSURANCE_MASTER = "DELETE FROM insurance_type_ew WHERE insurance_type_id = ?";

	
	

	public static final String GET_INSURANCE_MASTER = "SELECT INSURANCE_MASTER_ID,VESSEL_CODE,FOR_YEAR,OWNER_TYPE FROM INSURANCE_MASTER WHERE  VESSEL_CODE = ? ORDER BY FOR_YEAR DESC";


	public static final String DELETE_INSURANCE_HM = "DELETE from INSURANCE_TYPE_HM WHERE  INSURANCE_MASTER_ID = ?";

	public static final String GET_INSURANCE_TYPE_HM = "SELECT INSURANCE_MASTER_ID, INSURANCE_TYPE_ID, BROKER_CODE, INSURER_CODE, "
			+ " TO_CHAR(FROM_DATE,'dd/mm/yyyy') as FROM_DATE, TO_CHAR(TO_DATE,'dd/mm/yyyy') as TO_DATE,"
			+ " VALUE, INCREASED_VALUE, RATE_VALUE, RATE_INCREASED_VALUE, RATE_WAR_RISK, PREMIUM_VALUE, PREMIUM_INCREASED_VALUE,"
			+ " PREMIUM_WAR_RISK, DEDUCTIBLES, MDAD, TOTAL,TO_CHAR(vessel_sold_date,'dd/mm/yyyy') as vessel_sold_date FROM INSURANCE_TYPE_HM WHERE  INSURANCE_MASTER_ID = ?";

	public static final String GET_INSURANCE_MASTER_ID = "SELECT INSURANCE_MASTER_ID FROM INSURANCE_MASTER WHERE VESSEL_CODE = ? AND OWNER_TYPE = (select case when commercial_vessel_type='C' or commercial_vessel_type='J' then 'C' else 'S' end from vessel_master where vessel_code=?) AND FOR_YEAR = ?";

	public static final String GET_MAX_AWAR = "  select coalesce(max(insurance_type_id)+1,1) from INSURANCE_TYPE_AWR";
	
	public static final String SAVE_INSURANCE_MASTER = "INSERT INTO INSURANCE_MASTER(VESSEL_CODE, OWNER_TYPE, FOR_YEAR,INSURANCE_MASTER_ID) VALUES(?, (select case when commercial_vessel_type='C' or commercial_vessel_type='J' then 'C' else 'S' end from vessel_master where vessel_code=?), ?,(select max(insurance_master_id)+1 from INSURANCE_MASTER)) returning INSURANCE_MASTER_ID";

	public static final String SAVE_INSURANCE_MASTER_OT = "INSERT "
			+"	INTO INSURANCE_MASTER_OTHERS "
			+"  ( "
			+"    BROKER_CODE, "
			+"    INSURER_CODE, "
			+"    FROM_DATE, "
			+"    TO_DATE, "
			+"    PREMIUM, "
			+"    NAME, "
			+"    REMARKS_WITH_CALC,"
			+"	  ALLOCATION_TYPE_CODE,"
			+"	  NO_OF_ALLOCATION "
			+"  ) "
			+"  VALUES "
			+"  ( "
			+"    ?, "
			+"    ?, "
			+"    to_timestamp(?, 'dd/mm/yyyy'), "
			+"    to_timestamp(?, 'dd/mm/yyyy'), "
			+"    ?, "
			+"    ?, "
			+"    ?,"
			+"   ?,"
			+"   ? "
			+"  ) returning insurance_master_id";

	public static final String UPDATE_INSURANCE_MASTER_OT = "UPDATE INSURANCE_MASTER_OTHERS "
			+"SET BROKER_CODE           = ?, "
			+"  INSURER_CODE            = ?, "
			+"  FROM_DATE               = to_timestamp(?, 'dd/mm/yyyy'), "
			+"  TO_DATE                 = to_timestamp(?, 'dd/mm/yyyy'), "
			+"  PREMIUM                 = ?, "
			+"  NAME                    = ?, "
			+"  REMARKS_WITH_CALC       = ?,"
			+ " ALLOCATION_TYPE_CODE    = ?,"
			+ " NO_OF_ALLOCATION        = ? "
			+"WHERE INSURANCE_MASTER_ID = ?";

	public static final String SAVE_INSURANCE_TYPE_HM = "INSERT INTO INSURANCE_TYPE_HM( "
			+ "	INSURANCE_MASTER_ID, BROKER_CODE, INSURER_CODE, FROM_DATE, TO_DATE, VALUE,  INCREASED_VALUE, RATE_VALUE, RATE_INCREASED_VALUE,"
			+ "	RATE_WAR_RISK,    PREMIUM_VALUE,    PREMIUM_INCREASED_VALUE, PREMIUM_WAR_RISK,    DEDUCTIBLES,    MDAD,    TOTAL,vessel_sold_date,insurance_type_id) "
			+ "	VALUES  (?, ?, ?,  to_timestamp(?, 'dd/mm/yyyy'),  to_timestamp(?, 'dd/mm/yyyy'), ?, ?,  ?, ?, ?, ?, ?, ?, ?, ?, ?, to_timestamp(?, 'dd/mm/yyyy'),(  select max(insurance_type_id)+1 from INSURANCE_TYPE_HM)) returning insurance_type_id";

	public static final String GET_MAX_KNR = "    select coalesce(max(insurance_type_id)+1,1) from INSURANCE_TYPE_KNRLOH";
	

	public static final String UPDATE_INSURANCE_TYPE_HM = "UPDATE INSURANCE_TYPE_HM SET BROKER_CODE = ?, INSURER_CODE = ?, FROM_DATE = to_timestamp(?, 'dd/mm/yyyy'), TO_DATE = to_timestamp(?, 'dd/mm/yyyy'),"
			+ " VALUE = ?, INCREASED_VALUE = ?, RATE_VALUE = ?, RATE_INCREASED_VALUE = ?, RATE_WAR_RISK = ?, PREMIUM_VALUE = ?, PREMIUM_INCREASED_VALUE = ?,"
			+ " PREMIUM_WAR_RISK = ?, DEDUCTIBLES = ?, MDAD = ?, TOTAL = ? ,vessel_sold_date=to_timestamp(?, 'dd/mm/yyyy') WHERE  INSURANCE_TYPE_ID = ?";

	public static final String GET_BROKER_LIST = "SELECT BROKER_NAME,BROKER_CODE FROM INSURANCE_BROKER_MASTER";

	public static final String GET_CLUB_LIST = "SELECT CLUB_NAME,CLUB_CODE FROM INSURANCE_CLUB_MASTER";

	public static final String GET_INSURER_LIST = "SELECT INSURER_NAME,INSURER_CODE FROM INSURANCE_INSURER_MASTER";

	final static String GET_VESSEL = /* "select distinct vessel_code as id,vessel_name as text, "
			+ "gt_nt as grt, "
			+ "net_reg_ton as nrt, "
			+ "flag as vesselFlag, "
			+ "YEAR_PLACE_BUILD built ,"
			+ "SUMMER_DWT_DRAFT draft "
			+ "from vessel_master where VESSEL_ACTIVE = 'Y' "
			+ "and vessel_code is not null and vessel_name is not null "
			+ "order by vessel_name "; */
	
 	" select vessel_code as id,vessel_name as text, gt_nt as grt,net_reg_ton as nrt, case when commercial_vessel_type   in ('V','S','O','R') then 'S' "+
	"  when commercial_vessel_type in ('C','J') then 'C' end  as vesselFlag,YEAR_PLACE_BUILD built ,SUMMER_DWT_DRAFT draft "+
	" from vessel_master where VESSEL_ACTIVE = 'Y'  and vessel_code is not null and vessel_name is not null "+
	" and commercial_vessel_type  in ('V','S','O','C','J','R') order by vessel_name "; 
	
	public static final String SELECT_INSURANCE_TYPE_HM_FOR_REPORT="select v.vessel_name vesselName, "
				+ "bm.broker_name brokerName,iim.insurer_name insurerName, "
				+ "hm.from_date fromDate,hm.to_date toDate,hm.value as value, "
				+"hm.increased_value increasedValue,hm.rate_war_risk rateWarRisk, "
				+"hm.premium_value premium_value, "
				+"hm.premium_increased_value premiumIncreasedValue, "
				+"hm.premium_war_risk premiumWarRisk,hm.deductibles deductibles,hm.mdad MDAD,hm.total total "
				+"from INSURANCE_TYPE_HM hm "
				+"inner join INSURANCE_MASTER im on hm.insurance_master_id=im.insurance_master_id "
				+"inner join vessel_master v on im.vessel_code=v.vessel_code "
				+"inner join INSURANCE_BROKER_MASTER bm on hm.broker_code=bm.broker_code "
				+"inner join INSURANCE_INSURER_MASTER iim on iim.insurer_code=hm.insurer_code "
				+"where "
				+"im.vessel_code in (";


	public final static String GET_VESSEL_MINIMAL = "select vessel_code as id,vessel_name as text  "
			+ "from vessel_master where VESSEL_ACTIVE = 'Y' "
			+ "and vessel_code is not null and vessel_name is not null "
			+ "order by vessel_name ";

	public static final String GET_FINANCIAL_YEAR_LIST = "select FINYEAR_ID as id, FINYEAR_ID as text from Finyear_Defn ";

	public static final String GET_CLAIM_VESSEL_LIST = "SELECT VESSEL_NAME AS id, VESSEL_NAME as text FROM CLAIM_VESSEL ORDER BY VESSEL_NAME ASC";
	
	public static final String INSURER_COUNT = "select count(insurer_name) from INSURANCE_INSURER_MASTER where insurer_name=?";
	
	public static final String BROKER_COUNT = "select count(broker_name) from INSURANCE_BROKER_MASTER where broker_name=?";
	
	public static final String INSERT_INSURER = "insert into insurance_insurer_master(insurer_name) values(?)";
	
	public static final String INSERT_BROKER = "insert into insurance_broker_master(broker_name) values(?)";
	
	public final static String GET_Vesselist = " select vessel_CODE,vessel_NAME  from vessel_master where vessel_active='Y' order by vessel_NAME asc ";

	public final static String GET_Broker  =" select broker_code,upper(broker_name) as broker_name from INSURANCE_BROKER_MASTER ";
	
	public final static String GET_Insurer  =" select insurer_code,upper(insurer_name) as insurer_name from INSURANCE_INSURER_MASTER ";
	
	public final static String GET_Club  =" select club_code,upper(club_name) as club_name from INSURANCE_club_MASTER ";

	}

