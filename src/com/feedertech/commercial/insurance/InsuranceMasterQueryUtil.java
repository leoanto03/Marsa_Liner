package com.feedertech.commercial.insurance;

public class InsuranceMasterQueryUtil {

	//@formatter:off
	public static final String GET_VESSEL_WITH_INSURANCE_LIST = 
			//"SELECT DISTINCT VESSEL_CODE,OWNER_TYPE,simvesselname(VESSEL_CODE) FROM INSURANCE_MASTER"; 
			//i.insurance_master_id insuranceMasterId,
		/*	" SELECT DISTINCT v.VESSEL_CODE VESSEL_CODE,case when OWNER_TYPE   in ('V','S','O','R') then 'S' "+
	"  when OWNER_TYPE in ('C','J') then 'C' end  as OWNER_TYPE,simvesselname(v.VESSEL_CODE) vessel FROM INSURANCE_MASTER i inner join vessel_master v on i.vessel_code=v.vessel_code  order by simvesselname(v.VESSEL_CODE) ";
*/
	" select VESSEL_CODE,OWNER_TYPE,vessel from ( "+
	" 		 SELECT DISTINCT  VESSEL_CODE VESSEL_CODE,case when commercial_vessel_type   in ('V','S','O','R') then 'S'  when commercial_vessel_type in ('C','J') then 'C' else '-' end  as OWNER_TYPE, "+
	" 		vessel_name vessel FROM  vessel_master v  )t where OWNER_TYPE  <>'-' order by vessel  ";

	public static final String GET_INSURANCE_MASTER_OT_LIST = "SELECT NAME, TO_CHAR(FROM_DATE,'dd/mm/yyyy') AS FROM_DATE, TO_CHAR(TO_DATE,'dd/mm/yyyy') AS TO_DATE, INSURANCE_MASTER_ID FROM INSURANCE_MASTER_OTHERS";

	public static final String GET_INSURANCE_MASTER = "SELECT INSURANCE_MASTER_ID,VESSEL_CODE,FOR_YEAR,OWNER_TYPE FROM INSURANCE_MASTER WHERE  VESSEL_CODE = ? ORDER BY FOR_YEAR DESC";

	public static final String GET_INSURANCE_MASTER_OT ="SELECT io.INSURANCE_MASTER_ID,  "
					  +"io.NAME, "
					  +"io.BROKER_CODE, "
					  +"bm.BROKER_NAME, "
					  +"io.INSURER_CODE, "
					  +"im.INSURER_NAME, "
					  +"TO_CHAR(io.FROM_DATE,'dd/mm/yyyy') AS FROM_DATE, "
					  +"TO_CHAR(io.TO_DATE,'dd/mm/yyyy') AS TO_DATE, "
					  +"io.PREMIUM, "
					  +"io.REMARKS_WITH_CALC, "
					  +"io.ALLOCATION_TYPE_CODE, "
					  +"io.NO_OF_ALLOCATION "
					  +"FROM INSURANCE_MASTER_OTHERS io inner join  INSURANCE_INSURER_MASTER im "
					  +"ON io.INSURER_CODE=im.INSURER_CODE inner join INSURANCE_BROKER_MASTER bm ON "
					  +"io.BROKER_CODE=bm.BROKER_CODE where "
					  +"INSURANCE_MASTER_ID = ?";

	public static final String DELETE_INSURANCE_MASTER_OT = "DELETE FROM INSURANCE_MASTER_OTHERS WHERE INSURANCE_MASTER_ID = ?";

	public static final String DELETE_INSURANCE_MASTER = "DELETE FROM INSURANCE_MASTER WHERE INSURANCE_MASTER_ID = ?";

	public static final String DELETE_INSURANCE_HM = "DELETE from INSURANCE_TYPE_HM WHERE  INSURANCE_MASTER_ID = ?";

	public static final String DELETE_INSURANCE_PI = "DELETE  from INSURANCE_TYPE_PI WHERE  INSURANCE_MASTER_ID = ?";

	public static final String DELETE_INSURANCE_CL = "DELETE  from INSURANCE_TYPE_CL WHERE  INSURANCE_MASTER_ID = ?";

	public static final String DELETE_INSURANCE_AWR = "DELETE  from INSURANCE_TYPE_AWR WHERE  INSURANCE_MASTER_ID = ?";

	public static final String DELETE_INSURANCE_KNRLOH = "DELETE  from INSURANCE_TYPE_KNRLOH WHERE  INSURANCE_MASTER_ID = ?";

	public static final String GET_INSURANCE_TYPE_HM = "SELECT INSURANCE_MASTER_ID, INSURANCE_TYPE_ID, BROKER_CODE, INSURER_CODE, "
			+ " TO_CHAR(FROM_DATE,'dd/mm/yyyy') as FROM_DATE, TO_CHAR(TO_DATE,'dd/mm/yyyy') as TO_DATE,"
			+ " VALUE, INCREASED_VALUE, RATE_VALUE, RATE_INCREASED_VALUE, RATE_WAR_RISK, PREMIUM_VALUE, PREMIUM_INCREASED_VALUE,"
			+ " PREMIUM_WAR_RISK, DEDUCTIBLES, MDAD, TOTAL,TO_CHAR(vessel_sold_date,'dd/mm/yyyy') as vessel_sold_date FROM INSURANCE_TYPE_HM WHERE  INSURANCE_MASTER_ID = ?";

	public static final String GET_INSURANCE_TYPE_PI = "SELECT INSURANCE_MASTER_ID, INSURANCE_TYPE_ID, BROKER_CODE, CLUB_CODE,"
			+ " TO_CHAR(FROM_DATE,'dd/mm/yyyy') as FROM_DATE, TO_CHAR(TO_DATE,'dd/mm/yyyy') as TO_DATE, coalesce(NO_OF_DAYS,0) as NO_OF_DAYS, coalesce(MIN_NO_OF_DAYS,0) as MIN_NO_OF_DAYS, coalesce(GRT,0) as GRT, RATE, XS_LOSS, "
			+ " ADJUSTMENT, PNI_PREMIUM, FDND_PREMIUM, TOTAL_FDND_PNI_PREMIUM, coalesce(COLLISION_CLAIMS,0) as COLLISION_CLAIMS, "
			+ " coalesce(FIXEDNFLOATING_OBJECTS,0) as FIXEDNFLOATING_OBJECTS, coalesce(CARGO_CLAIMS,0) as CARGO_CLAIMS, coalesce(CREW_CLAIMS,0) as CREW_CLAIMS, coalesce(ALL_OTHER_CLAIMS,0) as ALL_OTHER_CLAIMS FROM INSURANCE_TYPE_PI WHERE  INSURANCE_MASTER_ID = ?";

	public static final String GET_INSURANCE_TYPE_CL = "SELECT INSURANCE_MASTER_ID, INSURANCE_TYPE_ID, BROKER_CODE, CLUB_CODE, "
			+ " TO_CHAR(FROM_DATE,'dd/mm/yyyy') as FROM_DATE, TO_CHAR(TO_DATE,'dd/mm/yyyy') as TO_DATE, TO_CHAR(return_DATE,'dd/mm/yyyy') as RETURN_DATE,"
			+ " GRT, NO_OF_DAYS, coalesce(no_of_credit_days,0) as no_of_credit_days, MIN_NO_OF_DAYS, PREMIUM_PNI, RATE_DTHHNM, RATE_PNI, PREMIUM_DTHHNM, VALUE_FDND, PREMIUM_FDND, "
			+ " VALUE_BUNKER, coalesce(RATE_BUNKER,0) RATE_BUNKER, PREMIUM_BUNKER, TOTAL_PREMIUM, coalesce(total_credit_premium,0) as total_credit_premium, PER_DAY_PREMIUM, coalesce(per_day_credit_premium,0) as per_day_credit_premium,"
			+ "coalesce(premium_credit_pni,0) as premium_credit_pni,coalesce(premium_credit_dthhnm,0) as premium_credit_dthhnm,coalesce(premium_credit_fdnd,0) as premium_credit_fdnd,coalesce(premium_credit_bunker,0) as premium_credit_bunker FROM INSURANCE_TYPE_CL WHERE INSURANCE_MASTER_ID = ?";

	public static final String GET_INSURANCE_TYPE_AWR = "SELECT INSURANCE_MASTER_ID, INSURANCE_TYPE_ID, BROKER_CODE , INSURER_CODE, "
			+ " TO_CHAR(FROM_DATE,'dd/mm/yyyy') as FROM_DATE, TO_CHAR(TO_DATE,'dd/mm/yyyy') as TO_DATE , ALLOCATION_TYPE_CODE, "
			+ " COUNT, PORT_ROTATION, PREMIUM , REMARKS_WITH_CALC, PORT FROM INSURANCE_TYPE_AWR WHERE INSURANCE_MASTER_ID = ?";

	public static final String GET_INSURANCE_TYPE_TP = "SELECT INSURANCE_MASTER_ID, INSURANCE_TYPE_ID, BROKER_CODE , INSURER_CODE, "
			+ " TO_CHAR(FROM_DATE,'dd/mm/yyyy') as FROM_DATE, TO_CHAR(TO_DATE,'dd/mm/yyyy') as TO_DATE , NO_OF_DAYS, "
			+ " PREMIUM , REMARKS_WITH_CALC FROM INSURANCE_TYPE_TP WHERE INSURANCE_MASTER_ID = ?";

	public static final String GET_INSURANCE_TYPE_KNRLOH = "SELECT INSURANCE_MASTER_ID, INSURANCE_TYPE_ID , BROKER_CODE, INSURER_CODE, "
			+ " TO_CHAR(FROM_DATE,'dd/mm/yyyy') as FROM_DATE, TO_CHAR(TO_DATE,'dd/mm/yyyy') as TO_DATE, ALLOCATION_TYPE_CODE, COUNT, "
			+ " PORT_ROTATION, KNR_PREMIUM, LOH_PREMIUM, TOTAL_PREMIUM, REMARKS_WITH_CALC, PORT FROM INSURANCE_TYPE_KNRLOH WHERE INSURANCE_MASTER_ID = ?";

	public static final String GET_INSURANCE_MASTER_ID = "SELECT INSURANCE_MASTER_ID FROM INSURANCE_MASTER WHERE VESSEL_CODE = ? AND OWNER_TYPE = ? AND FOR_YEAR = ?";

	public static final String GET_MAX_AWAR = "  select coalesce(max(insurance_type_id)+1,1) from INSURANCE_TYPE_AWR";
	
	public static final String SAVE_INSURANCE_MASTER = "INSERT INTO INSURANCE_MASTER(VESSEL_CODE, OWNER_TYPE, FOR_YEAR,INSURANCE_MASTER_ID) VALUES(?, ?, ?,(select max(insurance_master_id)+1 from INSURANCE_MASTER)) returning INSURANCE_MASTER_ID";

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

	public static final String SAVE_INSURANCE_TYPE_PI = "INSERT INTO INSURANCE_TYPE_PI("
			+ " INSURANCE_MASTER_ID, BROKER_CODE, CLUB_CODE, FROM_DATE, TO_DATE, NO_OF_DAYS, MIN_NO_OF_DAYS, GRT, RATE, XS_LOSS, ADJUSTMENT, PNI_PREMIUM, FDND_PREMIUM,"
			+ " TOTAL_FDND_PNI_PREMIUM, COLLISION_CLAIMS, "
			+ " FIXEDNFLOATING_OBJECTS, CARGO_CLAIMS, CREW_CLAIMS, ALL_OTHER_CLAIMS,insurance_type_id) VALUES(?, ?, ?, to_timestamp(?, 'dd/mm/yyyy'), to_timestamp(?, 'dd/mm/yyyy'), ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?,?,?,(  select max(insurance_type_id)+1 from INSURANCE_TYPE_PI) ) returning insurance_type_id";

	public static final String SAVE_INSURANCE_TYPE_CL = "INSERT INTO INSURANCE_TYPE_CL("
			+ " INSURANCE_MASTER_ID, BROKER_CODE, CLUB_CODE, FROM_DATE, TO_DATE, RETURN_DATE, GRT, NO_OF_DAYS, no_of_credit_days, MIN_NO_OF_DAYS, PREMIUM_PNI, RATE_DTHHNM, RATE_PNI, "
			+ " PREMIUM_DTHHNM, VALUE_FDND, PREMIUM_FDND, VALUE_BUNKER, RATE_BUNKER, PREMIUM_BUNKER, premium_credit_pni, premium_credit_dthhnm, premium_credit_fdnd, premium_credit_bunker, TOTAL_PREMIUM, total_credit_premium, PER_DAY_PREMIUM, per_day_credit_premium) "
			+ " VALUES(?, ?, ?, to_timestamp(?, 'dd/mm/yyyy'), to_timestamp(?, 'dd/mm/yyyy'), to_timestamp(?, 'dd/mm/yyyy'), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) returning insurance_type_id";

	public static final String SAVE_INSURANCE_TYPE_AWR = "INSERT INTO INSURANCE_TYPE_AWR  ("
			+ " INSURANCE_MASTER_ID,    BROKER_CODE ,    INSURER_CODE,    FROM_DATE ,    TO_DATE ,    ALLOCATION_TYPE_CODE,    COUNT,    PORT_ROTATION,"
			+ " PREMIUM ,    REMARKS_WITH_CALC, port ) " + " VALUES  (  ?,  ?,  ?,  to_timestamp(?, 'dd/mm/yyyy'),  to_timestamp(?, 'dd/mm/yyyy'),  ?,  ?,  ?,  ?,  ?, ? )";

	public static final String SAVE_INSURANCE_TYPE_TP = "INSERT INTO INSURANCE_TYPE_TP  ("
			+ " INSURANCE_MASTER_ID,    BROKER_CODE ,    INSURER_CODE,    FROM_DATE ,    TO_DATE ,    NO_OF_DAYS," + " PREMIUM ,    REMARKS_WITH_CALC ) "
			+ " VALUES  (  ?,  ?,  ?,  ?,  ?,  ?,  ?,  ?)";

	public static final String GET_MAX_KNR = "    select coalesce(max(insurance_type_id)+1,1) from INSURANCE_TYPE_KNRLOH";
	
	public static final String SAVE_INSURANCE_TYPE_KNRLOH = "INSERT INTO INSURANCE_TYPE_KNRLOH("
			+ " INSURANCE_MASTER_ID, BROKER_CODE, INSURER_CODE, FROM_DATE, TO_DATE, ALLOCATION_TYPE_CODE, COUNT, PORT_ROTATION, KNR_PREMIUM, "
			+ " LOH_PREMIUM, TOTAL_PREMIUM, REMARKS_WITH_CALC, PORT) VALUES(?, ?, ?, to_timestamp(?, 'dd/mm/yyyy'), to_timestamp(?, 'dd/mm/yyyy'), ?, ?, ?, ?, ?, ?, ?, ?)";

	public static final String UPDATE_INSURANCE_TYPE_HM = "UPDATE INSURANCE_TYPE_HM SET BROKER_CODE = ?, INSURER_CODE = ?, FROM_DATE = to_timestamp(?, 'dd/mm/yyyy'), TO_DATE = to_timestamp(?, 'dd/mm/yyyy'),"
			+ " VALUE = ?, INCREASED_VALUE = ?, RATE_VALUE = ?, RATE_INCREASED_VALUE = ?, RATE_WAR_RISK = ?, PREMIUM_VALUE = ?, PREMIUM_INCREASED_VALUE = ?,"
			+ " PREMIUM_WAR_RISK = ?, DEDUCTIBLES = ?, MDAD = ?, TOTAL = ? ,vessel_sold_date=to_timestamp(?, 'dd/mm/yyyy') WHERE  INSURANCE_TYPE_ID = ?";

	public static final String UPDATE_INSURANCE_TYPE_PI = "UPDATE  INSURANCE_TYPE_PI SET  BROKER_CODE = ?, CLUB_CODE = ?, FROM_DATE = to_timestamp(?, 'dd/mm/yyyy'), TO_DATE = to_timestamp(?, 'dd/mm/yyyy'), NO_OF_DAYS = ?, MIN_NO_OF_DAYS = ?, "
			+ " GRT = ?, RATE = ?, XS_LOSS = ?, ADJUSTMENT = ?, PNI_PREMIUM = ?, FDND_PREMIUM = ?, TOTAL_FDND_PNI_PREMIUM = ?, COLLISION_CLAIMS = ?, "
			+ " FIXEDNFLOATING_OBJECTS = ?, CARGO_CLAIMS = ?, CREW_CLAIMS = ?, ALL_OTHER_CLAIMS = ? WHERE  INSURANCE_TYPE_ID = ?";

	public static final String UPDATE_INSURANCE_TYPE_CL = "UPDATE  INSURANCE_TYPE_CL SET BROKER_CODE = ?, CLUB_CODE = ?, FROM_DATE = to_timestamp(?, 'dd/mm/yyyy'), TO_DATE = to_timestamp(?, 'dd/mm/yyyy'), return_date = to_timestamp(?, 'dd/mm/yyyy'), "
			+ " GRT = ?, NO_OF_DAYS = ?, no_of_credit_days = ?, MIN_NO_OF_DAYS = ?, PREMIUM_PNI = ?, RATE_DTHHNM = ?, RATE_PNI = ?, PREMIUM_DTHHNM = ?, VALUE_FDND = ?,"
			+ " PREMIUM_FDND = ?, VALUE_BUNKER = ?, RATE_BUNKER = ?, premium_credit_pni = ?, premium_credit_dthhnm = ?, premium_credit_fdnd = ?, premium_credit_bunker = ?, PREMIUM_BUNKER = ?, TOTAL_PREMIUM = ?, total_credit_premium = ?, PER_DAY_PREMIUM = ?, per_day_credit_premium = ? WHERE  INSURANCE_TYPE_ID = ?";

	public static final String UPDATE_INSURANCE_TYPE_TP = "UPDATE INSURANCE_TYPE_TP SET BROKER_CODE = ? , INSURER_CODE = ?, FROM_DATE = ? , TO_DATE = ? ,"
			+ " NO_OF_DAYS = ?, PREMIUM = ? , REMARKS_WITH_CALC = ? WHERE INSURANCE_TYPE_ID = ?";

	public static final String UPDATE_INSURANCE_TYPE_AWR = "UPDATE INSURANCE_TYPE_AWR SET BROKER_CODE = ? , INSURER_CODE = ?, FROM_DATE = to_timestamp(?, 'dd/mm/yyyy') , TO_DATE = to_timestamp(?, 'dd/mm/yyyy') ,"
			+ " ALLOCATION_TYPE_CODE = ?, COUNT = ?, PORT_ROTATION = ?, premium_credit_pni = ?, premium_credit_dthhnm = ?, premium_credit_fdnd = ?, premium_credit_bunker = ?, PREMIUM = ? , REMARKS_WITH_CALC = ?, port = ? WHERE INSURANCE_TYPE_ID = ?";

	public static final String UPDATE_INSURANCE_TYPE_KNRLOH = "UPDATE INSURANCE_TYPE_KNRLOH SET BROKER_CODE = ?, INSURER_CODE = ?, "
			+ " FROM_DATE = to_timestamp(?, 'dd/mm/yyyy'), TO_DATE = to_timestamp(?, 'dd/mm/yyyy'), ALLOCATION_TYPE_CODE = ?, COUNT = ?, PORT_ROTATION = ?, KNR_PREMIUM = ?,"
			+ " LOH_PREMIUM = ?, TOTAL_PREMIUM = ?, REMARKS_WITH_CALC = ?, PORT = ?  WHERE INSURANCE_TYPE_ID = ?";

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
	
	

	public static void main(String[] args) {
		System.out.println(SAVE_INSURANCE_TYPE_PI);
	}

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

	public static final String SELECT_INSURANCE_TYPE_PI_FOR_REPORT="select v.vessel_name vesselName, "
				+ "bm.broker_name brokerName,"
				+ "cm.club_name clubName,"
				+ "pi.from_date fromDate,pi.to_date toDate, "
				+"pi.grt grt,pi.rate rate,pi.xs_loss xsLoss, "
				+"pi.adjustment adjustment,pi.pni_premium pniPremium,pi.total_fdnd_pni_premium totalFdndPniPremium, "
				+"pi.collision_claims collisionClaims,pi.fixednfloating_objects fixednfloatingObjects,pi.cargo_claims cargoClaims,pi.crew_claims crewClaims, "
				+"pi.all_other_claims allOtherClaims from INSURANCE_TYPE_PI pi inner join "
				+"INSURANCE_MASTER im on pi.insurance_master_id=im.insurance_master_id "
				+"inner join vessel_master v on im.vessel_code=v.vessel_code "
				+"inner join INSURANCE_BROKER_MASTER bm on pi.broker_code=bm.broker_code::varchar "
				+ "inner join INSURANCE_CLUB_MASTER cm on pi.club_code=cm.club_code "
				+"where "
				+"im.vessel_code in (";

	public static final String SELECT_INSURANCE_TYPE_AWR_FOR_REPORT="select v.vessel_name vesselName ,"
				+ "bm.broker_name brokerName,iim.insurer_name insurerName, "
				+ "awr.from_date fromDate, "
				+"awr.to_date toDate,awr.count count,awr.port_rotation portRotation,awr.premium premium "
				+"from insurance_type_awr awr inner join insurance_master im on "
				+"awr.insurance_master_id=im.insurance_master_id inner join "
				+"vessel_master v on im.vessel_code=v.vessel_code "
				+"inner join INSURANCE_BROKER_MASTER bm on awr.broker_code=bm.broker_code "
				+"inner join INSURANCE_INSURER_MASTER iim on awr.insurer_code=iim.insurer_code "
				+"where "
				+"im.vessel_code in (";

	public static final String SELECT_INSURANCE_TYPE_KNR_LOH_FOR_REPORT="select v.vessel_name vessel_name,"
				+ "bm.broker_name brokerName,iim.insurer_name insurerName, "
				+ "knr.from_date fromDate,knr.to_date toDate,knr.count count , "
				+"knr.port_rotation portRotation,knr.knr_premium knrPremium,knr.loh_premium lohPremium, "
				+"knr.total_premium totalPremium "
				+"from insurance_type_knrloh knr inner join "
				+"insurance_master im on im.insurance_master_id=knr.insurance_master_id inner join "
				+"vessel_master v on v.vessel_code=im.vessel_code "
				+"inner join INSURANCE_BROKER_MASTER bm on knr.broker_code=bm.broker_code "
				+"inner join INSURANCE_INSURER_MASTER iim on knr.insurer_code=iim.insurer_code "
				+"where "
				+"im.vessel_code in ( ";

	public static final String SELECT_INSURANCE_TYPE_CL_FOR_REPORT="select v.vessel_name vesselName,"
				+ "bm.broker_name brokerName,"
				+ "cm.club_name clubName,"
				+ "cl.from_date fromDate,cl.to_date toDate, "
				+"cl.no_of_days noOfDays,cl.min_no_of_days minNoOfDays, "
				+"cl.rate_pni ratePNI,cl.premium_pni premiumPNI,cl.rate_dthhnm rateDTHHNM,cl.premium_dthhnm premiumDTHHNM,cl.value_fdnd valueFDND, "
				+"cl.premium_fdnd premiumFDND, "
				+"cl.value_bunker valueBunker,cl.rate_bunker rateBunker,cl.premium_bunker premiumBunker, "
				+"cl.total_premium totalPremium,cl.per_day_premium perDayPremium,cl.grt grt "
				+"from "
				+"insurance_type_cl cl inner join "
				+"insurance_master im on im.insurance_master_id=cl.insurance_master_id "
				+"inner join "
				+"vessel_master v on v.vessel_code=im.vessel_code "
				+"inner join INSURANCE_BROKER_MASTER bm on cl.broker_code=bm.broker_code "
				+ "inner join INSURANCE_CLUB_MASTER cm on cl.club_code=cm.club_code "
				+"where "
				+"im.vessel_code in ( ";

	public static final String SELECT_INSURANCE_TYPE_LOH_FOR_REPORT = "select v.vessel_name vesselName,hl.amount dailyAmount,hl.no_of_days,hl.rate,"
			+ " hl.sum sum,hl.premium  from INSURANCE_TYPE_LOH hl inner join INSURANCE_MASTER im on "
			+ " hl.insurance_master_id = im.insurance_master_id "
			+ " inner join vessel_master v on im.vessel_code = v.vessel_code where im.VESSEL_CODE in ( ";

	public static final String SELECT_INSURANCE_TYPE_CLASS_OT_FOR_REPORT = "select v.vessel_name vesselName,ot.amount dailyAmount,"
			+ " ot.rate rate,ot.premium premium from INSURANCE_TYPE_CLASS_OT ot inner join INSURANCE_MASTER im on "
			+ " ot.insurance_master_id = im.insurance_master_id inner join vessel_master v on im.vessel_code = v.vessel_code "
			+ " where im.VESSEL_CODE in ( ";

	public static final String SELECT_INSURANCE_TYPE_CLASS_T_FOR_REPORT = "select v.vessel_name vesselName,ct.cost dailyAmount,ct.rate rate,"
			+ " ct.premium premium from INSURANCE_TYPE_CLASS_T ct inner join INSURANCE_MASTER im on "
			+ " ct.insurance_master_id = im.insurance_master_id inner join vessel_master v on im.vessel_code = v.vessel_code "
			+ " where im.VESSEL_CODE in ( ";

	public static final String SAVE_INSURANCE_TYPE_LOH = "INSERT INTO INSURANCE_TYPE_LOH( "
			+ "	INSURANCE_MASTER_ID, AMOUNT, NO_OF_DAYS, RATE, SUM, PREMIUM) "
			+ "	VALUES  (?, ?, ?, ?, ?, ?) returning insurance_type_id";

	public static final String UPDATE_INSURANCE_TYPE_LOH = "UPDATE INSURANCE_TYPE_LOH SET AMOUNT = ? , NO_OF_DAYS = ?, RATE = ? ,SUM=?, PREMIUM = ? "
			+ " WHERE INSURANCE_TYPE_ID = ?";

	public static final String GET_INSURANCE_TYPE_LOH="select insurance_master_id,insurance_type_id,amount,no_of_days,rate,sum,premium from insurance_type_loh where insurance_master_id=?";

	public static final String SAVE_INSURANCE_TYPE_CLASS_OT = "INSERT INTO INSURANCE_TYPE_CLASS_OT( "
			+ "	INSURANCE_MASTER_ID, AMOUNT, RATE, PREMIUM) "
			+ "	VALUES  (?, ?, ?, ?) returning insurance_type_id";
	
	public static final String SAVE_INSURANCE_TYPE_CLASS_TWO = "INSERT INTO insurance_type_class_two( "
			+ "	INSURANCE_MASTER_ID, AMOUNT, RATE, PREMIUM) "
			+ "	VALUES  (?, ?, ?, ?) returning insurance_type_id";

	public static final String UPDATE_INSURANCE_TYPE_CLASS_OT = "UPDATE INSURANCE_TYPE_CLASS_OT SET AMOUNT = ? , RATE = ? , PREMIUM = ? "
			+ " WHERE INSURANCE_TYPE_ID = ?";
	
	public static final String UPDATE_INSURANCE_TYPE_CLASS_TWO = "UPDATE insurance_type_class_two SET AMOUNT = ? , RATE = ? , PREMIUM = ? "
			+ " WHERE INSURANCE_TYPE_ID = ?";

	public static final String GET_INSURANCE_TYPE_CLASS_OT="select insurance_master_id,insurance_type_id,amount,rate,premium from insurance_type_class_ot where insurance_master_id=?";
	
	public static final String GET_INSURANCE_TYPE_CLASS_TWO="select insurance_master_id,insurance_type_id,amount,rate,premium from insurance_type_class_two where insurance_master_id=?";

	public static final String SAVE_INSURANCE_TYPE_CLASS_T = "INSERT INTO INSURANCE_TYPE_CLASS_T( "
			+ "	INSURANCE_MASTER_ID, COST, RATE, PREMIUM) "
			+ "	VALUES  (?, ?, ?, ?) returning insurance_type_id";

	public static final String UPDATE_INSURANCE_TYPE_CLASS_T = "UPDATE INSURANCE_TYPE_CLASS_T SET COST = ? , RATE = ? , PREMIUM = ? "
			+ " WHERE INSURANCE_TYPE_ID = ?";

	public static final String GET_INSURANCE_TYPE_CLASS_T="select insurance_master_id,insurance_type_id,COST,rate,premium from insurance_type_class_t where insurance_master_id=?";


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

