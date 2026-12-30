package com.feedertech.master.vessel;

public class VesselMasterQueryUtil {

	public static final String sAddVslLog = "INSERT INTO VSL_OP_TYPE_LOG (vessel_code, from_date, to_date, op_type, saved_date) VALUES (?,to_date(?,'dd/MM/yyyy'),to_date(?,'dd/MM/yyyy'),?, now())";

	public static final String sCheckFLAG = "SELECT COUNT(*) FROM VSL_OP_TYPE_LOG WHERE op_type = ? AND VESSEL_CODE = ?";

	// @formatter:off
	
	// @formatter:off
		/*public static String sViewVesselDetails = "SELECT * FROM (SELECT vessel_code vesselCode, vessel_name vesselName,case when flag='T' then 'Third Party' when flag = 'J' then 'Chartered - JV' when flag = 'O' then 'Owned - Chartered out' when flag = 'C' then 'Chartered - SSF' when flag = 'S' then 'Owned - SSF' when flag = 'R' then 'Owners Trading' when flag = 'U' then 'Owners - ThirdParty' else '' END as isFlag,  get_company_name(owners) owner, imo_no imoNumber, "
				+ "case when status='N' then 'Draft' else 'Approved' end as  status,0 as vesAppId, created_dt  FROM VESSEL_MASTER "
				+ "UNION"
				+ " SELECT vessel_code vesselCode, vessel_name vesselName,case when flag='T' then 'Third Party' when flag = 'J' then 'Chartered - JV' when flag = 'O' then 'Owned - Chartered out' when flag = 'C' then 'Chartered - SSF' when flag = 'S' then 'Owned - SSF' when flag = 'R' then 'Owners Trading' when flag = 'U' then 'Owners - ThirdParty' else '' END as isFlag, get_company_name(OWNR) owner, IMO_NUMBER  imoNumber,"
				+ " case when status='P' then 'Draft' else 'Approved' end as status, VESSEL_APPROVAL_ID as vesAppId, sysdate as created_dt FROM VESSEL_APPROVAL ) order by created_dt desc, status desc, vesselCode asc";
*/
 	public static String sViewVesselDetails =  "SELECT vesselCode,vesselName,isFlag,owner,imoNumber,status,vesAppId,created_dt,count FROM"  
 			+ "(SELECT vessel_code vesselCode, vessel_name vesselName,case when flag='T' then 'Third Party' when flag = 'J' then 'JV Operated' when flag = 'O' then 'Owned - Chartered out'  when flag = 'C' then 'Chartered - MARSALINER'  when flag = 'S' then 'Owned - MARSALINER' when flag = 'R' then 'Owners Trading' when flag = 'U' then 'Owners - ThirdParty' when flag = 'V' then 'Owned - Tonnage' else '' END as isFlag,"  
 			   + " get_company_name(owners) as owner, imo_no imoNumber, case when status='N' then 'Draft' else 'Approved' end as  status,0 as vesAppId, created_dt ,  "
 			  + " case when status='N' then 0 else 1 end  as count "
 			      +"FROM VESSEL_MASTER  "
 			     + " UNION  "
 			 + "  select vesselCode,vesselName,isFlag,owner,imoNumber,status,vesAppId,created_dt,count from  "
 			 + "  (SELECT vessel_code vesselCode, vessel_name vesselName,case when flag='T' then 'Third Party' when flag = 'J' then 'JV Operated' when flag = 'O' then 'Owned - Chartered out' when flag = 'C' then 'Chartered - MARSALINER' when flag = 'S' then 'Owned - MARSALINER'  when flag = 'R' then 'Owners Trading' when flag = 'U' then 'Owners - ThirdParty' when flag = 'V' then 'Owned - Tonnage' else '' END as isFlag,"  
 					  + "  get_company_name(OWNR) as owner, IMO_NUMBER  imoNumber,  "
 					 + "  case when (select count(*) from vessel_master where  upper(vessel_master_code)=upper(v.vessel_code) )=0 then  'Draft' else 'Approved' end as status,"  
 			   + " VESSEL_APPROVAL_ID as vesAppId, current_date as created_dt, (select count(*) from vessel_master where upper(vessel_master_code)=upper(v.vessel_code)  ) as count FROM VESSEL_APPROVAL v"  
 			 + "   where COALESCE(NULLIF(vessel_master_code, '')) is  null and status!='C' )as temp where ISFLAG is not null  )as out"
 			    + " order by created_dt desc, status desc, vesselCode asc";
	
	public static String sViewVesselDetailsExcel = "SELECT COALESCE(VESSEL_CODE,'') AS vesselCode, COALESCE(VESSEL_NAME,'') AS vesselName, OWNERS  vendorCode, "
			+ "get_company_name(owners) AS owner, COALESCE(IMO_NO,'') AS imoNumber, "
			+ "COALESCE(FLAGOFFICIAL_NO,'') AS flagOfficialNumber, COALESCE(CALL_SIGN,'') AS callSign, "
			+ "COALESCE(YEAR_PLACE_BUILD,'') AS yearPlace, COALESCE(LOA_LBP,'') AS loaLBP, "
			+ "COALESCE(BEAM,0) beam,  COALESCE(GT_NT,0) grossReg, COALESCE(NET_REG_TON,0) netRegdTonnage, "
			+ "COALESCE(SUMMER_DWT_DRAFT,'') AS summerDwtDraft, COALESCE(NO_CREW,0) AS noOfCrew, COALESCE(F_W_CAPACITY,0) AS freshWaterCapacity, "
			+ "COALESCE(F_O_CAPACITY,0) AS foCapacity, COALESCE(FUEL_OIL_TYPE,'')  fuelOilType, COALESCE(F_O_CONSUM_SPEED,'') portFoConsumSpeed, "
			+ "COALESCE(G_O_CAPACITY,0) AS gasOilCapacity, COALESCE(GAS_OIL_TYPE,'') AS gasOilType, COALESCE(G_O_CONSUM,'') AS portGasOilConsumDay, "
			+ "COALESCE(VESSEL_SPEED,0) AS vesselSpeed, COALESCE(VESSEL_CAPACITY,0) AS vesselCapacity, "
			+ "COALESCE(FLAG,'') AS isFlag, COALESCE(CRANE_CAPACITY,0) AS craneCapacity,  COALESCE(NO_OF_REEFER,0) AS noRefPoints, "
			+ "COALESCE(GEARED,'') gear, COALESCE(HIGH_CUBE_LOAD,'') AS highCubeLoad, "
			+ "COALESCE(SWL_CAPACITY,0) AS swlOfCranes, COALESCE(DECK,'') AS deck, COALESCE(NO_OF_CRANES,0) AS noOfCranes, "
			+ "COALESCE(STEAMING_FUEL,'') AS steamFoConsum, COALESCE(STEAMING_GAS,'') AS steamGasOilConsumDay, "
			+ "COALESCE(VESSEL_ACTIVE,'') AS isActive, COALESCE(CLASS_CODE,'') AS classCode, COALESCE(summer_Draft,'') AS summerDraft, "
			+ "COALESCE(DWT,'') AS dwt, COALESCE(REGISTRY,'') AS registry, COALESCE(NOMINAL_TEUS,'') AS nominalTeus, "
			+ "COALESCE(SATC_NO,'') AS satcNo, COALESCE(FO_ME_CONS_12_KTS,'') AS fomeCons12Kts, COALESCE(FO_ME_CONS_13_KTS,'') AS fomeCons13Kts, "
			+ "COALESCE(FO_ME_CONS_15_KTS,'') AS fomeCons15Kts, COALESCE(FO_ME_CONS_16_KTS,'') AS fomeCons16Kts, "
			+ "COALESCE(FO_ME_CONS_17_KTS,'') AS fomeCons17Kts, COALESCE(PER_AUX_CONS_SEA,'') AS perAuxConsSea, "
			+ "COALESCE(PORT_CONS_WITH_CRANES,'') AS portConsWithCranes, COALESCE(PORT_CONS_WITHOUT_CRANES,'') AS portConsWithoutCranes, "
			+ "COALESCE(PER_REEFER_CONS_SEA,'') AS perReeferConsSea, COALESCE(PER_REEFER_CONS_PORT,'') AS perReeferConsPort, "
			+ "COALESCE(MOBILE_NUMBER,'') AS mobNo,to_char(FROM_DATE,'dd/MM/yyyy')  AS fromDate,to_char(TO_DATE,'dd/MM/yyyy') AS toDate, "
			+ "VESSEL_MASTER.MODIFIED_BY as modifiedBy, EMPLOYEE_MASTER.EMP_NAME as empName, "
			+ "to_char(VESSEL_MASTER.MODIFIED_DT,'dd/MM/yyyy') AS modifiedDate,COALESCE(COMMERCIAL_CATEGORY,'') AS comCategory  FROM VESSEL_MASTER "
			+ " LEFT JOIN EMPLOYEE_MASTER ON VESSEL_MASTER.MODIFIED_BY = EMPLOYEE_MASTER.EMP_ID ";
	public static String sOwnerDropDown = "select vendor_code as vendorCode, vendor_name as owner from VENDOR_MASTER where upper(VENDOR_ACTIVE)='Y' AND VENDOR_TYPE LIKE '%VO%'";
	public static String sVesselDropDown = "select  vessel_code vesselCode,vessel_name vesselName from vessel_master where" + " upper(vessel_active)='Y' ";

//	public static String sAddVesselMaster = " INSERT INTO VESSEL_MASTER (VESSEL_CODE, VESSEL_NAME, OWNERS, IMO_NO, FLAGOFFICIAL_NO," 
//			+ " CALL_SIGN, YEAR_PLACE_BUILD, LOA_LBP, BEAM, GT_NT, NET_REG_TON," 
//			+ " SUMMER_DWT_DRAFT, NO_CREW, F_W_CAPACITY, F_O_CAPACITY, FUEL_OIL_TYPE,FUEL_OIL_CST," 
//			+ " F_O_CONSUM_SPEED, G_O_CAPACITY, GAS_OIL_TYPE, G_O_CONSUM, VESSEL_SPEED," 
//			+ " VESSEL_CAPACITY, CREATED_BY, CREATED_DT," 
//			+ " CRANE_CAPACITY, NO_OF_REEFER,NO_OF_REEFER_UNDER," 
//			+ " HIGH_CUBE_LOAD, SWL_CAPACITY,NO_OF_CRANES," 
//			+ " STEAMING_FUEL, STEAMING_GAS, VESSEL_ACTIVE, GEARED, DECK, FLAG,CLASS_CODE,summer_Draft, DWT, REGISTRY, NOMINAL_TEUS, SATC_NO, FO_ME_CONS_12_KTS, FO_ME_CONS_13_KTS,FO_ME_CONS_14_KTS, FO_ME_CONS_15_KTS, FO_ME_CONS_16_KTS, "+ 
//"FO_ME_CONS_17_KTS, PER_AUX_CONS_SEA, PORT_CONS_WITH_CRANES, PORT_CONS_WITHOUT_CRANES, PER_REEFER_CONS_SEA, PER_REEFER_CONS_PORT,"+ 
//"MOBILE_NUMBER,STATUS,FROM_DATE,TO_DATE, COMMERCIAL_CATEGORY,Commercial_Vessel_Type,charter_type,purchase_date,vessel_email_id )" 
//			+ " VALUES (:vesselCode, :vesselName, :vendorCode, :imoNumber,"
//			+ " :flagOfficialNumber, :callSign, :yearPlace, :loaLBP, :beam, :grossReg," 
//			+ " :netRegdTonnage, :summerDwtDraft, :noOfCrew, :freshWaterCapacity," 
//			+ " :foCapacity, :fuelOilType,:fuelOilCst, :portFoConsumSpeed, :gasOilCapacity, :gasOilType," 
//			+ " :portGasOilConsumDay, :vesselSpeed, :vesselCapacity, :createdBy, now()," 
//			+ " :craneCapacity, :noRefPoints,:noRefPointsUnder, :highCubeLoad, :swlOfCranes, :noOfCranes, :steamFoConsum, "
//			+ ":steamGasOilConsumDay, :isActive, :gear, :deck, :isFlag,:classCode,:summerDraft, :dwt, :registry,:nominalTeus,:satcNo, :fomeCons12Kts, :fomeCons13Kts,:fomeCons14Kts, :fomeCons15Kts, :fomeCons16Kts, :fomeCons17Kts, :perAuxConsSea, "+
//			":portConsWithCranes, :portConsWithoutCranes, :perReeferConsSea, :perReeferConsPort, :mobNo , :status, to_date(:fromDate,'dd/MM/yyyy'), to_date(:toDate,'dd/MM/yyyy'), :comCategory,:commVesselType,:charteredType,to_date(:purchasedate,'dd/MM/yyyy'),:vesselEmailID)";

	
	public static String sAddVesselMaster = " INSERT INTO VESSEL_MASTER (VESSEL_CODE, VESSEL_NAME, OWNERS, IMO_NO, FLAGOFFICIAL_NO," 
		    + " CALL_SIGN, YEAR_PLACE_BUILD, LOA_LBP, BEAM, GT_NT, NET_REG_TON," 
		    + " SUMMER_DWT_DRAFT, NO_CREW, F_W_CAPACITY, F_O_CAPACITY, FUEL_OIL_TYPE,FUEL_OIL_CST," 
		    + " F_O_CONSUM_SPEED, G_O_CAPACITY, GAS_OIL_TYPE, G_O_CONSUM, VESSEL_SPEED," 
		    + " VESSEL_CAPACITY, CREATED_BY, CREATED_DT," 
		    + " CRANE_CAPACITY, NO_OF_REEFER,NO_OF_REEFER_UNDER," 
		    + " HIGH_CUBE_LOAD, SWL_CAPACITY,NO_OF_CRANES," 
		    + " STEAMING_FUEL, STEAMING_GAS, VESSEL_ACTIVE, GEARED, DECK, FLAG,CLASS_CODE,summer_Draft, DWT, REGISTRY, NOMINAL_TEUS, SATC_NO, "
		    + " FO_ME_CONS_8_KTS, FO_ME_CONS_9_KTS, FO_ME_CONS_10_KTS, FO_ME_CONS_11_KTS, "
		    + " FO_ME_CONS_12_KTS, FO_ME_CONS_13_KTS,FO_ME_CONS_14_KTS, FO_ME_CONS_15_KTS, FO_ME_CONS_16_KTS, FO_ME_CONS_17_KTS, "
		    + " FO_ME_CONS_18_KTS, FO_PORT_CONS_8_KTS, FO_PORT_CONS_9_KTS, FO_PORT_CONS_10_KTS, FO_PORT_CONS_11_KTS, FO_PORT_CONS_12_KTS, "
		    + " FO_PORT_CONS_13_KTS, FO_PORT_CONS_14_KTS, FO_PORT_CONS_15_KTS, FO_PORT_CONS_16_KTS, FO_PORT_CONS_17_KTS, FO_PORT_CONS_18_KTS, "
		    + " PER_AUX_CONS_SEA, PORT_CONS_WITH_CRANES, PORT_CONS_WITHOUT_CRANES, PER_REEFER_CONS_SEA, PER_REEFER_CONS_PORT,"+ 
		    " MOBILE_NUMBER,STATUS,FROM_DATE,TO_DATE, COMMERCIAL_CATEGORY,Commercial_Vessel_Type,charter_type,purchase_date,vessel_email_id )" + " VALUES (:vesselCode, :vesselName, :vendorCode, :imoNumber,"
		    + " :flagOfficialNumber, :callSign, :yearPlace, :loaLBP, :beam, :grossReg," 
		    + " :netRegdTonnage, :summerDwtDraft, :noOfCrew, :freshWaterCapacity," 
		    + " :foCapacity, :fuelOilType,:fuelOilCst, :portFoConsumSpeed, :gasOilCapacity, :gasOilType," 
		    + " :portGasOilConsumDay, :vesselSpeed, :vesselCapacity, :createdBy, now()," 
		    + " :craneCapacity, :noRefPoints,:noRefPointsUnder, :highCubeLoad, :swlOfCranes, :noOfCranes, :steamFoConsum, "
		    + " :steamGasOilConsumDay, :isActive, :gear, :deck, :isFlag,:classCode,:summerDraft, :dwt, :registry,:nominalTeus,:satcNo, "
		    + " :fomeCons8Kts, :fomeCons9Kts, :fomeCons10Kts, :fomeCons11Kts, "
		    + " :fomeCons12Kts, :fomeCons13Kts,:fomeCons14Kts, :fomeCons15Kts, :fomeCons16Kts, :fomeCons17Kts, "
		    + " :fomeCons18Kts, :foPortCons8Kts, :foPortCons9Kts, :foPortCons10Kts, :foPortCons11Kts, :foPortCons12Kts, "
		    + " :foPortCons13Kts, :foPortCons14Kts, :foPortCons15Kts, :foPortCons16Kts, :foPortCons17Kts, :foPortCons18Kts, "
		    + " :perAuxConsSea, :portConsWithCranes, :portConsWithoutCranes, :perReeferConsSea, :perReeferConsPort, :mobNo , :status, to_date(:fromDate,'dd/MM/yyyy'), to_date(:toDate,'dd/MM/yyyy'), :comCategory,:commVesselType,:charteredType,to_date(:purchasedate,'dd/MM/yyyy'),:vesselEmailID)";
	
	public static String CHECK_VESSEL_CODE = "SELECT count(*) FROM vessel_master WHERE  VESSEL_CODE=?";
	
	public static String CHECK_TYPE_OF_OPERATION_NEW = " select vessel_code as vesselCode,op_type as flag,to_char(FROM_DATE,'dd/MM/yyyy')  AS fromDate, "
			+ " to_char(TO_DATE,'dd/MM/yyyy') AS toDate from vsl_op_type_log where vessel_code = ? ";
	
	public static String CHECK_TYPE_OF_OPERATION = " select vessel_code as vesselCode,flag,to_char(FROM_DATE,'dd/MM/yyyy')  AS fromDate,to_char(TO_DATE,'dd/MM/yyyy') AS toDate from vessel_master where vessel_code = ? ";

	
	public static String CHECK_VESSEL_NAME = "SELECT count(*) FROM vessel_master WHERE  VESSEL_NAME=?";
	
	public static String sCheckVesselCodeAndName = "SELECT count(*) FROM vessel_master WHERE  VESSEL_CODE=?";
	
	public static String sCheckVesselCodeAndNameUpdate = "SELECT count(*) FROM vessel_master WHERE vessel_code=? ";

	public static String sCheckVesselname_imo_number = "select count(*) from vessel_master vm where upper(replace(vm.vessel_name,' ',''))=upper(replace(?,' ',''))  or (vm.imo_no =? and ((vm.from_date::date,vm.to_date::date) overlaps (to_date(?,'dd/MM/yyyy'),to_date(?,'dd/MM/yyyy')))) ";

//	public static String GET_VESSEL_MASTER_DETAILS_FOR_EDIT = "SELECT distinct COALESCE(vm.VESSEL_CODE,'') AS vesselCode, COALESCE(vm.VESSEL_NAME,'') AS vesselName, "
//			+ "OWNERS  vendorCode, get_company_name(owners) AS owner, COALESCE(IMO_NO,'') AS imoNumber, COALESCE(FLAGOFFICIAL_NO,'') AS flagOfficialNumber, "
//			+ "COALESCE(vm.CALL_SIGN,'') AS callSign, COALESCE(YEAR_PLACE_BUILD,'') AS yearPlace, COALESCE(LOA_LBP,'') AS loaLBP, COALESCE(BEAM,0) beam,  COALESCE(GT_NT,0) grossReg, "
//			+ "COALESCE(vm.NET_REG_TON,0) netRegdTonnage, COALESCE(vm.SUMMER_DWT_DRAFT,'') AS summerDwtDraft, COALESCE(vm.NO_CREW,0) AS noOfCrew, COALESCE(vm.F_W_CAPACITY,0) AS freshWaterCapacity, "
//			+ "COALESCE(vm.F_O_CAPACITY,0) AS foCapacity, COALESCE(FUEL_OIL_TYPE,'')  fuelOilType,COALESCE(vm.FUEL_OIL_CST,'')  fuelOilCst, COALESCE(vm.F_O_CONSUM_SPEED,'') portFoConsumSpeed, "
//			+ "COALESCE(G_O_CAPACITY,0) AS gasOilCapacity, COALESCE(GAS_OIL_TYPE,'') AS gasOilType, COALESCE(G_O_CONSUM,'') AS portGasOilConsumDay, COALESCE(vm.VESSEL_SPEED,0) AS vesselSpeed, "
//			+ "COALESCE(VESSEL_CAPACITY,0) AS vesselCapacity, COALESCE(vm.FLAG,'') AS isFlag,COALESCE(vm.FLAG,'') AS oldVesselType, COALESCE(vm.CRANE_CAPACITY,0) AS craneCapacity,  COALESCE(vm.NO_OF_REEFER,0) AS noRefPoints,COALESCE(vm.NO_OF_REEFER_UNDER,0) AS noRefPointsUnder, "
//			+ "COALESCE(vm.GEARED,'') gear, COALESCE(vm.HIGH_CUBE_LOAD,'') AS highCubeLoad, COALESCE(vm.SWL_CAPACITY,0) AS swlOfCranes, COALESCE(vm.DECK,'') AS deck, "
//			+ "COALESCE(vm.NO_OF_CRANES,0) AS noOfCranes, COALESCE(vm.STEAMING_FUEL,'') AS steamFoConsum, COALESCE(STEAMING_GAS,'') AS steamGasOilConsumDay, COALESCE(VESSEL_ACTIVE,'') AS isActive, "
//			+ "COALESCE(CLASS_CODE,'') AS classCode, COALESCE(vm.summer_Draft,'') AS summerDraft, COALESCE(vm.DWT,'') AS dwt, COALESCE(vm.REGISTRY,'') AS registry, COALESCE(vm.NOMINAL_TEUS,'') AS nominalTeus, "
//			+ "COALESCE(vm.SATC_NO,'') AS satcNo, COALESCE(vm.FO_ME_CONS_12_KTS,'') AS fomeCons12Kts, COALESCE(vm.FO_ME_CONS_13_KTS,'') AS fomeCons13Kts,COALESCE(vm.FO_ME_CONS_14_KTS,'') AS fomeCons14Kts, "
//			+ "COALESCE(vm.FO_ME_CONS_15_KTS,'') AS fomeCons15Kts, COALESCE(vm.FO_ME_CONS_16_KTS,'') AS fomeCons16Kts, COALESCE(vm.FO_ME_CONS_17_KTS,'') AS fomeCons17Kts, "
//			+ "COALESCE(vm.PER_AUX_CONS_SEA,'') AS perAuxConsSea, COALESCE(vm.PORT_CONS_WITH_CRANES,'') AS portConsWithCranes, COALESCE(vm.PORT_CONS_WITHOUT_CRANES,'') AS portConsWithoutCranes, "
//			+ "COALESCE(vm.PER_REEFER_CONS_SEA,'') AS perReeferConsSea, COALESCE(vm.PER_REEFER_CONS_PORT,'') AS perReeferConsPort, COALESCE(vm.MOBILE_NUMBER,'') AS mobNo,to_char(vm.FROM_DATE,'dd/MM/yyyy')  AS fromDate,"
//			+ "to_char(vm.TO_DATE,'dd/MM/yyyy') AS toDate, to_char(vm.purchase_date,'dd/MM/yyyy') as purchasedate,vm.MODIFIED_BY as modifiedBy,get_empname(vm.MODIFIED_BY) modifiedByName, EMPLOYEE_MASTER.EMP_NAME as empName, to_char(vm.MODIFIED_DT,'dd/MM/yyyy') AS modifiedDate,"
//			+ "COALESCE(COMMERCIAL_CATEGORY,'') AS comCategory,coalesce(Commercial_Vessel_Type,'') as commVesselType, to_char(vm.created_dt,'dd/MM/yyyy')  AS createdDate,vm.created_by as createdBy,"
//			+ "get_empname(vm.created_by) createdByName,charter_type as charteredType,get_empname(va.modified_by) approvedByName,   va.modified_dt as approvedDate,vm.vessel_email_id as vesselEmailID FROM VESSEL_MASTER vm "
//			+ "LEFT JOIN EMPLOYEE_MASTER ON vm.MODIFIED_BY = EMPLOYEE_MASTER.EMP_ID  left join vessel_approval va on va.vessel_code=vm.vessel_code where vm.VESSEL_CODE =? ";
//	
	
	public static String GET_VESSEL_MASTER_DETAILS_FOR_EDIT = "SELECT distinct COALESCE(vm.VESSEL_CODE,'') AS vesselCode, COALESCE(vm.VESSEL_NAME,'') AS vesselName, "
		    + "OWNERS vendorCode, get_company_name(owners) AS owner, COALESCE(IMO_NO,'') AS imoNumber, COALESCE(FLAGOFFICIAL_NO,'') AS flagOfficialNumber, "
		    + "COALESCE(vm.CALL_SIGN,'') AS callSign, COALESCE(YEAR_PLACE_BUILD,'') AS yearPlace, COALESCE(LOA_LBP,'') AS loaLBP, COALESCE(BEAM,0) beam, COALESCE(GT_NT,0) grossReg, "
		    + "COALESCE(vm.NET_REG_TON,0) netRegdTonnage, COALESCE(vm.SUMMER_DWT_DRAFT,'') AS summerDwtDraft, COALESCE(vm.NO_CREW,0) AS noOfCrew, COALESCE(vm.F_W_CAPACITY,0) AS freshWaterCapacity, "
		    + "COALESCE(vm.F_O_CAPACITY,0) AS foCapacity, COALESCE(FUEL_OIL_TYPE,'') fuelOilType,COALESCE(vm.FUEL_OIL_CST,'') fuelOilCst, COALESCE(vm.F_O_CONSUM_SPEED,'') portFoConsumSpeed, "
		    + "COALESCE(G_O_CAPACITY,0) AS gasOilCapacity, COALESCE(GAS_OIL_TYPE,'') AS gasOilType, COALESCE(G_O_CONSUM,'') AS portGasOilConsumDay, COALESCE(vm.VESSEL_SPEED,0) AS vesselSpeed, "
		    + "COALESCE(VESSEL_CAPACITY,0) AS vesselCapacity, COALESCE(vm.FLAG,'') AS isFlag,COALESCE(vm.FLAG,'') AS oldVesselType, COALESCE(vm.CRANE_CAPACITY,0) AS craneCapacity, COALESCE(vm.NO_OF_REEFER,0) AS noRefPoints,COALESCE(vm.NO_OF_REEFER_UNDER,0) AS noRefPointsUnder, "
		    + "COALESCE(vm.GEARED,'') gear, COALESCE(vm.HIGH_CUBE_LOAD,'') AS highCubeLoad, COALESCE(vm.SWL_CAPACITY,0) AS swlOfCranes, COALESCE(vm.DECK,'') AS deck, "
		    + "COALESCE(vm.NO_OF_CRANES,0) AS noOfCranes, COALESCE(vm.STEAMING_FUEL,'') AS steamFoConsum, COALESCE(STEAMING_GAS,'') AS steamGasOilConsumDay, COALESCE(VESSEL_ACTIVE,'') AS isActive, "
		    + "COALESCE(CLASS_CODE,'') AS classCode, COALESCE(vm.summer_Draft,'') AS summerDraft, COALESCE(vm.DWT,'') AS dwt, COALESCE(vm.REGISTRY,'') AS registry, COALESCE(vm.NOMINAL_TEUS,'') AS nominalTeus, "
		    + "COALESCE(vm.SATC_NO,'') AS satcNo, "
		    + "COALESCE(vm.FO_ME_CONS_8_KTS,'') AS fomeCons8Kts, COALESCE(vm.FO_ME_CONS_9_KTS,'') AS fomeCons9Kts, COALESCE(vm.FO_ME_CONS_10_KTS,'') AS fomeCons10Kts, COALESCE(vm.FO_ME_CONS_11_KTS,'') AS fomeCons11Kts, "
		    
		    + "COALESCE(vm.FO_ME_CONS_12_KTS,'') AS fomeCons12Kts, COALESCE(vm.FO_ME_CONS_13_KTS,'') AS fomeCons13Kts,COALESCE(vm.FO_ME_CONS_14_KTS,'') AS fomeCons14Kts, "
		    + "COALESCE(vm.FO_ME_CONS_15_KTS,'') AS fomeCons15Kts, COALESCE(vm.FO_ME_CONS_16_KTS,'') AS fomeCons16Kts, COALESCE(vm.FO_ME_CONS_17_KTS,'') AS fomeCons17Kts, "
		    + "COALESCE(vm.FO_ME_CONS_18_KTS,'') AS fomeCons18Kts, "
		    + "COALESCE(vm.FO_PORT_CONS_8_KTS,'') AS foPortCons8Kts, COALESCE(vm.FO_PORT_CONS_9_KTS,'') AS foPortCons9Kts, COALESCE(vm.FO_PORT_CONS_10_KTS,'') AS foPortCons10Kts, "
		    + "COALESCE(vm.FO_PORT_CONS_11_KTS,'') AS foPortCons11Kts, COALESCE(vm.FO_PORT_CONS_12_KTS,'') AS foPortCons12Kts, COALESCE(vm.FO_PORT_CONS_13_KTS,'') AS foPortCons13Kts, "
		    + "COALESCE(vm.FO_PORT_CONS_14_KTS,'') AS foPortCons14Kts, COALESCE(vm.FO_PORT_CONS_15_KTS,'') AS foPortCons15Kts, COALESCE(vm.FO_PORT_CONS_16_KTS,'') AS foPortCons16Kts, "
		    + "COALESCE(vm.FO_PORT_CONS_17_KTS,'') AS foPortCons17Kts, COALESCE(vm.FO_PORT_CONS_18_KTS,'') AS foPortCons18Kts, "
		    
		    + "COALESCE(vm.PER_AUX_CONS_SEA,'') AS perAuxConsSea, COALESCE(vm.PORT_CONS_WITH_CRANES,'') AS portConsWithCranes, COALESCE(vm.PORT_CONS_WITHOUT_CRANES,'') AS portConsWithoutCranes, "
		    + "COALESCE(vm.PER_REEFER_CONS_SEA,'') AS perReeferConsSea, COALESCE(vm.PER_REEFER_CONS_PORT,'') AS perReeferConsPort, COALESCE(vm.MOBILE_NUMBER,'') AS mobNo,to_char(vm.FROM_DATE,'dd/MM/yyyy') AS fromDate,"
		    + "to_char(vm.TO_DATE,'dd/MM/yyyy') AS toDate, to_char(vm.purchase_date,'dd/MM/yyyy') as purchasedate,vm.MODIFIED_BY as modifiedBy,get_empname(vm.MODIFIED_BY) modifiedByName, EMPLOYEE_MASTER.EMP_NAME as empName, to_char(vm.MODIFIED_DT,'dd/MM/yyyy') AS modifiedDate,"
		    + "COALESCE(COMMERCIAL_CATEGORY,'') AS comCategory,coalesce(Commercial_Vessel_Type,'') as commVesselType, to_char(vm.created_dt,'dd/MM/yyyy') AS createdDate,vm.created_by as createdBy,"
		    + "get_empname(vm.created_by) createdByName,charter_type as charteredType,get_empname(va.modified_by) approvedByName, va.modified_dt as approvedDate,vm.vessel_email_id as vesselEmailID FROM VESSEL_MASTER vm "
		    + "LEFT JOIN EMPLOYEE_MASTER ON vm.MODIFIED_BY = EMPLOYEE_MASTER.EMP_ID left join vessel_approval va on va.vessel_code=vm.vessel_code where vm.VESSEL_CODE =? ";
	
	/*public static String GET_VESSEL_MASTER_DRAFT_DETAILS_FOR_EDIT = "SELECT COALESCE(VESSEL_CODE,'') AS vesselCode, COALESCE(VESSEL_NAME,'') AS vesselName, OWNERS  vendorCode, "
			+ "get_company_name(owners) AS owner, COALESCE(IMO_NO,'') AS imoNumber, "
			+ "COALESCE(FLAGOFFICIAL_NO,'') AS flagOfficialNumber, COALESCE(CALL_SIGN,'') AS callSign, "
			+ "COALESCE(YEAR_PLACE_BUILD,'') AS yearPlace, COALESCE(LOA_LBP,'') AS loaLBP, "
			+ "COALESCE(BEAM,0) beam,  COALESCE(GT_NT,0) grossReg, COALESCE(NET_REG_TON,0) netRegdTonnage, "
			+ "COALESCE(SUMMER_DWT_DRAFT,'') AS summerDwtDraft, COALESCE(NO_CREW,0) AS noOfCrew, COALESCE(F_W_CAPACITY,0) AS freshWaterCapacity, "
			+ "COALESCE(F_O_CAPACITY,0) AS foCapacity, COALESCE(FUEL_OIL_TYPE,'')  fuelOilType, COALESCE(F_O_CONSUM_SPEED,'') portFoConsumSpeed, "
			+ "COALESCE(G_O_CAPACITY,0) AS gasOilCapacity, COALESCE(GAS_OIL_TYPE,'') AS gasOilType, COALESCE(G_O_CONSUM,'') AS portGasOilConsumDay, "
			+ "COALESCE(VESSEL_SPEED,0) AS vesselSpeed, COALESCE(VESSEL_CAPACITY,0) AS vesselCapacity, "
			+ "COALESCE(FLAG,'') AS isFlag, COALESCE(CRANE_CAPACITY,0) AS craneCapacity,  COALESCE(NO_OF_REEFER,0) AS noRefPoints, "
			+ "COALESCE(GEARED,'') gear, COALESCE(HIGH_CUBE_LOAD,'') AS highCubeLoad, "
			+ "COALESCE(SWL_CAPACITY,0) AS swlOfCranes, COALESCE(DECK,'') AS deck, COALESCE(NO_OF_CRANES,0) AS noOfCranes, "
			+ "COALESCE(STEAMING_FUEL,'') AS steamFoConsum, COALESCE(STEAMING_GAS,'') AS steamGasOilConsumDay, "
			+ "COALESCE(VESSEL_ACTIVE,'') AS isActive, COALESCE(CLASS_CODE,'') AS classCode, COALESCE(summer_Draft,'') AS summerDraft, "
			+ "COALESCE(DWT,'') AS dwt, COALESCE(REGISTRY,'') AS registry, COALESCE(NOMINAL_TEUS,'') AS nominalTeus, "
			+ "COALESCE(SATC_NO,'') AS satcNo, COALESCE(FO_ME_CONS_12_KTS,'') AS fomeCons12Kts, COALESCE(FO_ME_CONS_13_KTS,'') AS fomeCons13Kts, "
			+ "COALESCE(FO_ME_CONS_15_KTS,'') AS fomeCons15Kts, COALESCE(FO_ME_CONS_16_KTS,'') AS fomeCons16Kts, "
			+ "COALESCE(FO_ME_CONS_17_KTS,'') AS fomeCons17Kts, COALESCE(PER_AUX_CONS_SEA,'') AS perAuxConsSea, "
			+ "COALESCE(PORT_CONS_WITH_CRANES,'') AS portConsWithCranes, COALESCE(PORT_CONS_WITHOUT_CRANES,'') AS portConsWithoutCranes, "
			+ "COALESCE(PER_REEFER_CONS_SEA,'') AS perReeferConsSea, COALESCE(PER_REEFER_CONS_PORT,'') AS perReeferConsPort, "
			+ "COALESCE(MOBILE_NUMBER,'') AS mobNo FROM VESSEL_MASTER_DRAFT where VESSEL_DRAFT_ID =?";*/
	
	
	public static String GET_VESSEL_MASTER_DRAFT_DETAILS_FOR_EDIT = "SELECT COALESCE(VESSEL_CODE,'') AS vesselCode, COALESCE(VESSEL_NAME,'') AS vesselName,"
	+"  COALESCE(BUILT,'') AS yearPlace, "
	+"  COALESCE(CALL_SIGN,'') AS callSign, "
	+"  COALESCE(CLS,'') AS classCode, "
	+"  COALESCE(CRANE_CAPACITY,0) AS craneCapacity,  "
	+"  COALESCE(DWT,'') AS dwt, "
	+"  COALESCE(EFFECTIVE_TEUS,0) AS vesselCapacity, "
	+"  COALESCE(FLAG_OFFICIAL_NUMBER,'') AS flagOfficialNumber, "
	+ "COALESCE(vm.FO_ME_CONS_8_KTS,'') AS fomeCons8Kts, COALESCE(vm.FO_ME_CONS_9_KTS,'') AS fomeCons9Kts, COALESCE(vm.FO_ME_CONS_10_KTS,'') AS fomeCons10Kts, COALESCE(vm.FO_ME_CONS_11_KTS,'') AS fomeCons11Kts, "
    
		    + "COALESCE(vm.FO_ME_CONS_12_KTS,'') AS fomeCons12Kts, COALESCE(vm.FO_ME_CONS_13_KTS,'') AS fomeCons13Kts,COALESCE(vm.FO_ME_CONS_14_KTS,'') AS fomeCons14Kts, "
		    + "COALESCE(vm.FO_ME_CONS_15_KTS,'') AS fomeCons15Kts, COALESCE(vm.FO_ME_CONS_16_KTS,'') AS fomeCons16Kts, COALESCE(vm.FO_ME_CONS_17_KTS,'') AS fomeCons17Kts, "
		    + "COALESCE(vm.FO_ME_CONS_18_KTS,'') AS fomeCons18Kts, "
		    + "COALESCE(vm.FO_PORT_CONS_8_KTS,'') AS foPortCons8Kts, COALESCE(vm.FO_PORT_CONS_9_KTS,'') AS foPortCons9Kts, COALESCE(vm.FO_PORT_CONS_10_KTS,'') AS foPortCons10Kts, "
		    + "COALESCE(vm.FO_PORT_CONS_11_KTS,'') AS foPortCons11Kts, COALESCE(vm.FO_PORT_CONS_12_KTS,'') AS foPortCons12Kts, COALESCE(vm.FO_PORT_CONS_13_KTS,'') AS foPortCons13Kts, "
		    + "COALESCE(vm.FO_PORT_CONS_14_KTS,'') AS foPortCons14Kts, COALESCE(vm.FO_PORT_CONS_15_KTS,'') AS foPortCons15Kts, COALESCE(vm.FO_PORT_CONS_16_KTS,'') AS foPortCons16Kts, "
		    + "COALESCE(vm.FO_PORT_CONS_17_KTS,'') AS foPortCons17Kts, COALESCE(vm.FO_PORT_CONS_18_KTS,'') AS foPortCons18Kts, "
	+"  COALESCE(FO_TYPE,'') AS fuelOilType, "
	+"  COALESCE(FUEL_OIL_CST,'') AS fuelOilCst, "
	+"  COALESCE(FRESH_WATER_CAPACITY,0) AS freshWaterCapacity, "
	+"  COALESCE(GEARED,'') gear, "
	+"  COALESCE(GRT_NRT,0) grossReg, "
	+ " COALESCE(NET_REG_TON,0) netRegdTonnage, "
	+"  COALESCE(HIGH_CUBE_LOAD,'') AS highCubeLoad, "
	+"  COALESCE(IMO_NUMBER,'') AS imoNumber, "
	+"  COALESCE(LOA_LBP_M,'') AS loaLBP, "
	+"  COALESCE(MGO_CONS_PORT,'') AS portGasOilConsumDay, "
	+"  COALESCE(MGO_CONS_SEA,'') AS steamGasOilConsumDay, "
	+"  COALESCE(NOMINAL_TEUS,'') AS nominalTeus, "
	+"  COALESCE(NO_OF_CREW,0) AS noOfCrew, "
	+"  COALESCE(NO_OF_CRANES,0) AS noOfCranes, "
	+"  COALESCE(PER_AUX_CONS_SEA,'') AS perAuxConsSea, "
	+"  COALESCE(PER_REEFER_CONS_PORT,'') AS perReeferConsPort, "
	+"  COALESCE(PER_REEFER_CONS_SEA,'') AS perReeferConsSea, "
	+"  COALESCE(PORT_CONS_IDLING,'') portFoConsumSpeed, "
	+"  COALESCE(PORT_CONS_WITHOUT_CRANES,'') AS portConsWithoutCranes, "
	+"  COALESCE(PORT_CONS_WITH_CRANES,'') AS portConsWithCranes, "
	+"  COALESCE(REEFER_CAPACITY,0) AS noRefPoints, "
	+"  COALESCE(REGISTRY,'') AS registry, "
	+"  COALESCE(SATC_NO,'') AS satcNo, "
	+"  COALESCE(SUMMER_DWT_DRAFT,'') AS summerDwtDraft, "
	//+"  COALESCE(SWL_OF_CAPACITY,'') AS swlOfCranes, "
	+"  COALESCE(VESSEL_APPROVAL_ID,0) as vesAppId, "
	//+"  COALESCE(VESSEL_SPEED,'') AS vesselSpeed, "
	+"  COALESCE(MOBILE_NUMBER,'') AS mobNo,"
	+ " COALESCE(FLAG,'') AS isFlag, "
	+ "COALESCE(OWNR,'') AS vendorCode,to_char(purchase_date,'dd/MM/yyyy') as purchasedate"
	+"  FROM VESSEL_APPROVAL vm "
	+ " where VESSEL_APPROVAL_ID = ?";
	
	public static String sUpdatepurchasedate="update VESSEL_MASTER SET purchase_date=to_date(null,'dd/MM/yyyy') WHERE VESSEL_CODE=:vesselCode";
	
	public static String sUpdatepurchasedatevalue="update VESSEL_MASTER SET PURCHASE_DATE=to_date(:purchasedate,'dd/MM/yyyy') WHERE VESSEL_CODE=:vesselCode";

//	public static String sUpdateVesselMaster = "UPDATE VESSEL_MASTER"
//			+ " SET  VESSEL_NAME=:vesselName, OWNERS=:vendorCode, IMO_NO=:imoNumber, FLAGOFFICIAL_NO=:flagOfficialNumber, CALL_SIGN=:callSign, YEAR_PLACE_BUILD=:yearPlace, LOA_LBP=:loaLBP, BEAM=:beam, GT_NT=:grossReg, NET_REG_TON=:netRegdTonnage, SUMMER_DWT_DRAFT=:summerDwtDraft, NO_CREW=:noOfCrew, F_W_CAPACITY=:freshWaterCapacity, F_O_CAPACITY=:foCapacity, FUEL_OIL_TYPE= :fuelOilType,FUEL_OIL_CST= :fuelOilCst, F_O_CONSUM_SPEED=:portFoConsumSpeed, G_O_CAPACITY=:gasOilCapacity, GAS_OIL_TYPE=:gasOilType, G_O_CONSUM=:portGasOilConsumDay, VESSEL_SPEED=:vesselSpeed, VESSEL_CAPACITY=:vesselCapacity, MODIFIED_BY=:modifiedBy, MODIFIED_DT=now(), CRANE_CAPACITY= :craneCapacity, NO_OF_REEFER=:noRefPoints,NO_OF_REEFER_UNDER=:noRefPointsUnder, HIGH_CUBE_LOAD=:highCubeLoad, SWL_CAPACITY=:swlOfCranes, NO_OF_CRANES=:noOfCranes, STEAMING_FUEL=:steamFoConsum, STEAMING_GAS=:steamGasOilConsumDay, VESSEL_ACTIVE=:isActive, GEARED=:gear, DECK=:deck, "
//			+ " FLAG=:isFlag,"
//			+ " CLASS_CODE=:classCode,summer_Draft=:summerDraft, DWT=:dwt, REGISTRY=:registry, NOMINAL_TEUS=:nominalTeus, SATC_NO=:satcNo, FO_ME_CONS_12_KTS=:fomeCons12Kts, "+ 
//"FO_ME_CONS_13_KTS=:fomeCons13Kts,FO_ME_CONS_14_KTS=:fomeCons14Kts, FO_ME_CONS_15_KTS=:fomeCons15Kts, FO_ME_CONS_16_KTS=:fomeCons16Kts,  "+
//"FO_ME_CONS_17_KTS=:fomeCons17Kts, PER_AUX_CONS_SEA=:perAuxConsSea, PORT_CONS_WITH_CRANES=:portConsWithCranes, "+ 
//"PORT_CONS_WITHOUT_CRANES=:portConsWithoutCranes, PER_REEFER_CONS_SEA=:perReeferConsSea, PER_REEFER_CONS_PORT=:perReeferConsPort, "+ 
//"MOBILE_NUMBER=:mobNo, FROM_DATE=to_date(:fromDate,'dd/MM/yyyy'), TO_DATE=to_date(:toDate,'dd/MM/yyyy'), COMMERCIAL_CATEGORY=:comCategory,Commercial_Vessel_Type=:commVesselType, charter_type=:charteredType, vessel_email_id=:vesselEmailID WHERE VESSEL_CODE=:vesselCode";

	
	public static String sUpdateVesselMaster = "UPDATE VESSEL_MASTER"
		    + " SET VESSEL_NAME=:vesselName, OWNERS=:vendorCode, IMO_NO=:imoNumber, FLAGOFFICIAL_NO=:flagOfficialNumber, CALL_SIGN=:callSign, YEAR_PLACE_BUILD=:yearPlace, LOA_LBP=:loaLBP, BEAM=:beam, GT_NT=:grossReg, NET_REG_TON=:netRegdTonnage, SUMMER_DWT_DRAFT=:summerDwtDraft, NO_CREW=:noOfCrew, F_W_CAPACITY=:freshWaterCapacity, F_O_CAPACITY=:foCapacity, FUEL_OIL_TYPE= :fuelOilType,FUEL_OIL_CST= :fuelOilCst, F_O_CONSUM_SPEED=:portFoConsumSpeed, G_O_CAPACITY=:gasOilCapacity, GAS_OIL_TYPE=:gasOilType, G_O_CONSUM=:portGasOilConsumDay, VESSEL_SPEED=:vesselSpeed, VESSEL_CAPACITY=:vesselCapacity, MODIFIED_BY=:modifiedBy, MODIFIED_DT=now(), CRANE_CAPACITY= :craneCapacity, NO_OF_REEFER=:noRefPoints,NO_OF_REEFER_UNDER=:noRefPointsUnder, HIGH_CUBE_LOAD=:highCubeLoad, SWL_CAPACITY=:swlOfCranes, NO_OF_CRANES=:noOfCranes, STEAMING_FUEL=:steamFoConsum, STEAMING_GAS=:steamGasOilConsumDay, VESSEL_ACTIVE=:isActive, GEARED=:gear, DECK=:deck, "
		    + " FLAG=:isFlag,"
		    + " CLASS_CODE=:classCode,summer_Draft=:summerDraft, DWT=:dwt, REGISTRY=:registry, NOMINAL_TEUS=:nominalTeus, SATC_NO=:satcNo, "
		    + " FO_ME_CONS_8_KTS=:fomeCons8Kts, FO_ME_CONS_9_KTS=:fomeCons9Kts, FO_ME_CONS_10_KTS=:fomeCons10Kts, FO_ME_CONS_11_KTS=:fomeCons11Kts, "
		    + " FO_ME_CONS_12_KTS=:fomeCons12Kts, FO_ME_CONS_13_KTS=:fomeCons13Kts,FO_ME_CONS_14_KTS=:fomeCons14Kts, FO_ME_CONS_15_KTS=:fomeCons15Kts, FO_ME_CONS_16_KTS=:fomeCons16Kts, "
		    + " FO_ME_CONS_17_KTS=:fomeCons17Kts, FO_ME_CONS_18_KTS=:fomeCons18Kts, "
		    + " FO_PORT_CONS_8_KTS=:foPortCons8Kts, FO_PORT_CONS_9_KTS=:foPortCons9Kts, FO_PORT_CONS_10_KTS=:foPortCons10Kts, FO_PORT_CONS_11_KTS=:foPortCons11Kts, "
		    + " FO_PORT_CONS_12_KTS=:foPortCons12Kts, FO_PORT_CONS_13_KTS=:foPortCons13Kts, FO_PORT_CONS_14_KTS=:foPortCons14Kts, FO_PORT_CONS_15_KTS=:foPortCons15Kts, "
		    + " FO_PORT_CONS_16_KTS=:foPortCons16Kts, FO_PORT_CONS_17_KTS=:foPortCons17Kts, FO_PORT_CONS_18_KTS=:foPortCons18Kts, "
		    + " PER_AUX_CONS_SEA=:perAuxConsSea, PORT_CONS_WITH_CRANES=:portConsWithCranes, "
		    + " PORT_CONS_WITHOUT_CRANES=:portConsWithoutCranes, PER_REEFER_CONS_SEA=:perReeferConsSea, PER_REEFER_CONS_PORT=:perReeferConsPort, "
		    + " MOBILE_NUMBER=:mobNo, FROM_DATE=to_date(:fromDate,'dd/MM/yyyy'), TO_DATE=to_date(:toDate,'dd/MM/yyyy'), COMMERCIAL_CATEGORY=:comCategory,Commercial_Vessel_Type=:commVesselType, charter_type=:charteredType, vessel_email_id=:vesselEmailID WHERE VESSEL_CODE=:vesselCode";
	
	public static String sDeleteVesselMaster = "DELETE  FROM vessel_master WHERE VESSEL_CODE=?";

	public static String sDeleteVesselMasterDraft = "DELETE  FROM vessel_master_draft WHERE VESSEL_DRAFT_ID=?";

	public static String sUpdateVslLog = "UPDATE VSL_OP_TYPE_LOG SET  TO_DATE = to_date(?,'dd/MM/yyyy') where vessel_code = ? and vsl_op_type_log_id = ?  ";
	
	public static String sUpdateVslLogExist = "UPDATE VSL_OP_TYPE_LOG SET TO_DATE = to_date(?,'dd/MM/yyyy') - interval '1' day where VESSEL_CODE = ?  and vsl_op_type_log_id = ?  ";

	public static String sDeleteVesselMasterlog = "DELETE  FROM VSL_OP_TYPE_LOG WHERE VESSEL_CODE=?";

	public static String get_Vessel_type_History = " select from_date as fromDate,to_date as toDate,op_type as oldVesselType from (select coalesce(to_char(from_date,'DD-MM-YYYY'),'01-01-2018'::varchar) as from_date,"
			+ " coalesce(to_char(to_date,'DD-MM-YYYY'),'Till Date'::varchar) as to_date,op_type from vessel_op_type_log  where vessel_code = ?) x order by to_date(from_date,'DD-MM-YYYY') asc ";


	public static final String GET_TYPE_LIST_EDIT = "select 'Third Party' as id, 'Third Party' as text "
+ " union "
+ " select 'Owned Tonnage' as id,'Owned Tonnage' as text "
+ " union "
+ " select 'JV Operated' as id,'JV Operated' as text "
+ " union "
+ " select case when flag = 'O' then " 
+ " 'Owned - Chartered out'  when flag = 'C' then 'Chartered - MARSALINER'  when flag = 'S' then 'Owned - MARSALINER' when flag = 'R' then 'Owners Trading' when flag = 'U' " 
+ " then 'Owners - ThirdParty' else '' END as id,case when flag = 'O' then  "
+ " 'Owned - Chartered out'  when flag = 'C' then 'Chartered - MARSALINER'  when flag = 'S' then 'Owned - MARSALINER' when flag = 'R' then 'Owners Trading' when flag = 'U' " 
+ " then 'Owners - ThirdParty' else '' END as text from vessel_master where flag not in('T','V','J') and vessel_code=? group by flag ";
//+ " union "
//+ "  select case when flag = 'O' then " 
// + "'Owned - Chartered out'  when flag = 'C' then 'Chartered - SSF'  when flag = 'S' then 'Owned - SSF' when flag = 'R' then 'Owners Trading' when flag = 'U' "  
// + "then 'Owners - ThirdParty' else '' END as id,case when flag = 'O' then   "
// + "'Owned - Chartered out'  when flag = 'C' then 'Chartered - SSF'  when flag = 'S' then 'Owned - SSF' when flag = 'R' then 'Owners Trading' when flag = 'U' "  
// + "then 'Owners - ThirdParty' else '' END as text from VESSEL_APPROVAL where vessel_approval_id=? and flag not in('T','V','J')  group by flag ";
	
	public static final String checkVesselInVoyage = "select count(*) from voyage where vessel_id = ?";
	
	public static final String Get_vessel_dep_list = "select crt_req_id as id,vdreq.departure_id_cr as requestedId,bosp_dt departureDate,port_sequence_cr portSeq,port_id_cr as port,vessel_name_cr vesselName,voyage_no_cr voyageId,case when level_one_approved = 'Pending' then 'false' when level_one_approved = 'Level One Rejected' then 'Level One Rejected' else 'true' end  as status1,case when level_two_approved = 'Pending' then 'false' when level_two_approved = 'Level Two Rejected' then 'Level Two Rejected' else 'true' end  as status2 from vessel_departure_hdr_crt_req  vdreq order by departure_id_cr desc";

	public static final String sCheckFLAGLog = "SELECT COUNT(*) FROM vessel_op_type_log WHERE op_type = ? AND vessel_code = ?";

	public static final String GET_TYPE = " SELECT vessel_code, flag FROM vessel_master WHERE vessel_code=?";

	public static final String INSERT_OLD_TYPE_LOG = "INSERT INTO vessel_op_type_log (vessel_code,to_date, op_type) VALUES (?,to_timestamp(?,'dd/mm/yyyy HH24:MI') - interval '1 day',?)";

	public static final String CheckCount = "select count(*) from vessel_op_type_log  where from_date::date >= to_date(?,'dd/mm/yyyy') and vessel_code = ?";

	public static final String GET_Date = "select (case when to_char(max(from_date),'dd/mm/yyyy HH24:MI') is not null then to_char(max(from_date),'dd/mm/yyyy HH24:MI') else '' end) as from_date ,vessel_code from vessel_op_type_log  where vessel_code = ? group by vessel_code limit 1";

	public static final String UPDATE_TYPE_LOG = "update  vessel_op_type_log set  to_date = to_timestamp(?,'dd/mm/yyyy HH24:MI') - interval '1 day'  where vessel_code = ? AND from_date = to_timestamp(?,'dd/mm/yyyy HH24:MI')";

	public static final String INSERT_NEW_TYPE_LOG = "insert into vessel_op_type_log(vessel_code,from_date,op_type) VALUES(?,to_timestamp(?,'dd/mm/yyyy HH24:MI'),?)";
	
	

	
	
	

	
}
