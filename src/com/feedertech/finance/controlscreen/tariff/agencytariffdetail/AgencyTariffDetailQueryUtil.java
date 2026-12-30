package com.feedertech.finance.controlscreen.tariff.agencytariffdetail;

public class AgencyTariffDetailQueryUtil {

	public static final String GET_AGENCY_TARIFF_DETAIL_VIEW = "Select VESSEL as vessel,VOYAGE as voyage,MTY_IMPORTS as emptyImport,MTY_EXPORTS as emptyExport,LADEN_IMPORTS as ladenImport,"
			+ "port_Sequence||'-'||port as port, port as portOnly,"
			+ "LADEN_EXPORTS as ladenExport,round(MTY_IMPORTS_RATE::numeric,2) as emptyImportRates,round(MTY_EXPORTS_RATE::numeric,2) as emptyExportRates,"
			+ "round(LADEN_IMPORTS_RATE::numeric,2) as ladenImportRates,round(LADEN_EXPORTS_RATE::numeric,2) as ladenExportRates,round(TOTAL_MTY_IMPORTS::numeric,2) as totalEmptyImport,"
			+ "round(TOTAL_MTY_EXPORTS::numeric,2) as totalEmptyExport,round(TOTAL_LADEN_IMPORTS::numeric,2) as totalLadenImport,round(TOTAL_LADEN_EXPORTS::numeric,2) as totalLadenExport,"
			+ "round(COURIER::numeric,2) as courier,round(OTHER::numeric,2) as other,round(HUSBANDARY_FEE::numeric,2) as husbandaryFee,round(COMMUNICATION::numeric,2) as communication,round(CONYEYANCE::numeric,2) as conveyance,"
			+ "TOTAL as total,next_voy,next_port,next_seq,round(service_tax::numeric,2) as  serviceTax, round(coalesce(laden_export20_rate,0)::numeric,2) as ladenExport20Rate, round(coalesce(laden_export40_rate,0)::numeric,2) as ladenExport40Rate, round(coalesce(laden_export20,0)::numeric,2) as ladenExport20, round(coalesce(laden_export40,0)::numeric,2) as ladenExport40 ,round((coalesce(laden_export20_rate,0) * coalesce(laden_export20,0)) ::numeric,2) as ladenExport20Total,round((coalesce(laden_export40_rate,0) * coalesce(laden_export40,0)) ::numeric,2) as ladenExport40Total   from AGENCY_TARIFF_CALC where AGENCY_TARIFF_CODE=?";

/*	public static final String GET_AGENCY_TARIFF_DETAIL_VIEW_Next_Voyage = "Select VESSEL as vessel,VOYAGE as voyage,MTY_IMPORTS as emptyImport,MTY_EXPORTS as emptyExport,LADEN_IMPORTS as ladenImport,port_Sequence||'-'||port as port,"
			+ "LADEN_EXPORTS as ladenExport,round(MTY_IMPORTS_RATE::numeric,2) as emptyImportRates,round(MTY_EXPORTS_RATE::numeric,2) as emptyExportRates,"
			+ "round(LADEN_IMPORTS_RATE::numeric,2) as ladenImportRates,round(LADEN_EXPORTS_RATE::numeric,2) as ladenExportRates,round(TOTAL_MTY_IMPORTS::numeric,2) as totalEmptyImport,"
			+ "round(TOTAL_MTY_EXPORTS::numeric,2) as totalEmptyExport,round(TOTAL_LADEN_IMPORTS::numeric,2) as totalLadenImport,round(TOTAL_LADEN_EXPORTS::numeric,2) as totalLadenExport,"
			+ "round(COURIER ::numeric,2)as courier,round(OTHER::numeric,2) as other,round(HUSBANDARY_FEE::numeric,2) as husbandaryFee,round(COMMUNICATION::numeric,2) as communication,round(CONYEYANCE::numeric,2) as conveyance,"
			+ "TOTAL as total,next_voy as nextVoyage,round(service_tax::numeric,2)  as  serviceTax from AGENCY_TARIFF_CALC 
			where voyage=? and (port_sequence||'-'||port) = ?";
*/
	
	
	public static final String GET_AGENCY_TARIFF_DETAIL_VIEW_Next_Voyage = "Select VESSEL as vessel,VOYAGE as voyage,MTY_IMPORTS as emptyImport,MTY_EXPORTS as emptyExport,LADEN_IMPORTS as ladenImport, "
	+ "port_Sequence||'-'||port as port,import_empty_basics_payment,export_empty_basics_payment,import_laden_basics_payment,export_laden_basics_payment, "
	+ "LADEN_EXPORTS as ladenExport, round(MTY_IMPORTS_RATE::numeric,2) as emptyImportRates,round(MTY_EXPORTS_RATE::numeric,2)  as emptyExportRates,round(LADEN_IMPORTS_RATE::numeric,2) as ladenImportRates,round(LADEN_EXPORTS_RATE::numeric,2) as ladenExportRates, "
	+ "round(TOTAL_MTY_IMPORTS::numeric,2) as totalEmptyImport, "
	+ "round(TOTAL_MTY_EXPORTS::numeric,2) as totalEmptyExport,round(TOTAL_LADEN_IMPORTS::numeric,2) as totalLadenImport,round(TOTAL_LADEN_EXPORTS::numeric,2) as totalLadenExport, "
	+ "round(COURIER::numeric,2) as courier,round(OTHER::numeric,2) as other,round(HUSBANDARY_FEE::numeric,2) as husbandaryFee,round(COMMUNICATION::numeric,2) as communication, "
	+ "round(CONYEYANCE::numeric,2) as conveyance, "
	+ "round(ADMINISTRATIVE_FEE::numeric,2) as administrativeFee, "
	+ "round(STAMP_DUTY_POST_STAMPS::numeric,2) as stampDutyPostStamps, "
	+ "round(CORRESPONDENCE::numeric,2) as correspondence, "
	+ "round(CUSTOMS_CLEARANCE::numeric,2) as customsClearance, "
	+ "round(CAR_HIRE::numeric,2) as carHire, "
	+ "TOTAL as total,next_voy,next_port,next_seq,round(service_tax::numeric,2) as  serviceTax , "
	+ "mty_import40 as mtyImports40,mty_import20 as mtyImports20, mty_export40 as mtyExports40, mty_export20 as mtyExports20, "
	+ "laden_import40 as ladenImports40 ,laden_import20 as ladenImports20, laden_export20_rate as exportLaden20  ,laden_export40_rate as exportLaden40  , "
	+ "round(MTY_IMPORTS_RATE::numeric,2) * round(mty_import20::numeric,2)   as totalmtyimp20, "
	+ "case when import_empty_basics_payment = 'Term' then round(MTY_IMPORTS_RATE::numeric,2) * 2   *round(mty_import40::numeric,2) else  round(MTY_IMPORTS_RATE::numeric,2) * round(mty_import40::numeric,2) end as totalmtyimp40, "
	+ "round(MTY_EXPORTS_RATE::numeric,2) * round(mty_export20::numeric,2)   as totalmtyexp20, "
	+ "case when import_empty_basics_payment = 'Term' then round(MTY_EXPORTS_RATE::numeric,2)  * 2  * round(mty_export40::numeric,2) else round(MTY_EXPORTS_RATE::numeric,2) * round(mty_export40::numeric,2) end  as totalmtyexp40, "
	+ "round(LADEN_IMPORTS_RATE::numeric,2) * round(laden_import20::numeric,2)   as totalladimp20, "
	+ "case when import_empty_basics_payment = 'Term' then round(LADEN_IMPORTS_RATE::numeric,2) * 2   * round(laden_import40::numeric,2) else round(LADEN_IMPORTS_RATE::numeric,2) * round(laden_import40::numeric,2) end  as totalladimp40, "
	+ "round(LADEN_EXPORTS_RATE::numeric,2) * round(laden_export20::numeric,2)   as totalladexp20, "
	+ "case when import_empty_basics_payment = 'Term' then round(LADEN_EXPORTS_RATE::numeric,2) * 2  *round(laden_export40::numeric,2)  else round(LADEN_EXPORTS_RATE::numeric,2) * round(laden_export40::numeric,2)  end as totalladexp40 "
	+ "from AGENCY_TARIFF_CALC where VOYAGE=? and (port_sequence||'-'||port) = ? ";

	public static final String GET_AGENCY_TARIFF_BreakUp_VIEW = " Select VESSEL as vessel,VOYAGE as voyage,MTY_IMPORTS as emptyImport,MTY_EXPORTS as emptyExport,LADEN_IMPORTS as ladenImport, "
			+ "port_Sequence||'-'||port as port, "
			+ "LADEN_EXPORTS as ladenExport,round(MTY_IMPORTS_RATE::numeric,2) as emptyImportRates,round(MTY_EXPORTS_RATE::numeric,2) as emptyExportRates, "
			+ "round(LADEN_IMPORTS_RATE::numeric,2) as ladenImportRates,round(LADEN_EXPORTS_RATE::numeric,2) as ladenExportRates,round(TOTAL_MTY_IMPORTS::numeric,2) as totalEmptyImport, "
			+ "round(TOTAL_MTY_EXPORTS::numeric,2) as totalEmptyExport,round(TOTAL_LADEN_IMPORTS::numeric,2) as totalLadenImport,round(TOTAL_LADEN_EXPORTS::numeric,2) as totalLadenExport, "
			+ "round(COURIER::numeric,2) as courier,round(OTHER::numeric,2) as other,round(HUSBANDARY_FEE::numeric,2) as husbandaryFee,round(COMMUNICATION::numeric,2) as communication,round(CONYEYANCE::numeric,2) as conveyance,TOTAL as total, "
			+ "round(spcl_mty_imports_rate::numeric,2) as spcl_mty_imports_rate,  round(spcl_mty_exports_rate::numeric,2) as spcl_mty_exports_rate , "
			+ "round(spcl_laden_imports_rate::numeric,2) as spcl_laden_imports_rate,  round(spcl_laden_exports_rate::numeric,2) as spcl_laden_exports_rate, "
			+ "round(spcl_mty_imports::numeric,2) as spcl_mty_imports,  round(spcl_mty_exports::numeric,2) as spcl_mty_exports, "
			+ "round(spcl_laden_imports::numeric,2) as spcl_laden_imports,  round(spcl_laden_exports::numeric,2) as spcl_laden_exports, "
			+ "round(spcl_total_mty_imports::numeric,2) as spcl_total_mty_imports,  round(spcl_total_mty_exports::numeric,2) as spcl_total_mty_exports, "
			+ "round(spcl_total_laden_imports::numeric,2) as spcl_total_laden_imports,  round(spcl_total_laden_exports::numeric,2) as spcl_total_laden_exports, "
			+ "exclude_customers ,exclude_slot sector ,slot ,subslot , "
			+ "next_voy,next_port,next_seq,round(service_tax::numeric,2) as  serviceTax "
			+ "from agency_tariff_spcl_calc where VOYAGE=? and port_Sequence||'-'||port =? limit 1;";
	
/*	public static final String GET_AGENCY_TARIFF_DETAIL_VIEW_voy = "Select VESSEL as vessel,VOYAGE as voyage,MTY_IMPORTS as emptyImport,MTY_EXPORTS as emptyExport,LADEN_IMPORTS as ladenImport,"
			+ "port_Sequence||'-'||port as port,"
			+ "LADEN_EXPORTS as ladenExport,round(MTY_IMPORTS_RATE::numeric,2) as emptyImportRates,round(MTY_EXPORTS_RATE::numeric,2) as emptyExportRates,"
			+ "round(LADEN_IMPORTS_RATE::numeric,2) as ladenImportRates,round(LADEN_EXPORTS_RATE::numeric,2) as ladenExportRates,round(TOTAL_MTY_IMPORTS::numeric,2) as totalEmptyImport,"
			+ "round(TOTAL_MTY_EXPORTS::numeric,2) as totalEmptyExport,round(TOTAL_LADEN_IMPORTS::numeric,2) as totalLadenImport,round(TOTAL_LADEN_EXPORTS::numeric,2) as totalLadenExport,"
			+ "round(COURIER::numeric,2) as courier,round(OTHER::numeric,2) as other,round(HUSBANDARY_FEE::numeric,2) as husbandaryFee,round(COMMUNICATION::numeric,2) as communication,round(CONYEYANCE::numeric,2) as conveyance,"
			+ "TOTAL as total,next_voy,next_port,next_seq,round(service_tax::numeric,2) as  serviceTax ,"
			+ "mty_import40 as mtyImports40,mty_import20 as mtyImports20, mty_export40 as mtyExports40, mty_export20 as mtyExports20, "
			+ "laden_import40 as ladenImports40 ,laden_import20 as ladenImports20, laden_export20 as exportLaden20  ,laden_export40 as exportLaden40  "
            + " from AGENCY_TARIFF_CALC where VOYAGE=?";
*/
	
	
	/*public static final String GET_AGENCY_TARIFF_DETAIL_VIEW_voy = "Select VESSEL as vessel,VOYAGE as voyage,MTY_IMPORTS as emptyImport,MTY_EXPORTS as emptyExport,LADEN_IMPORTS as ladenImport, "
			+ "port_Sequence||'-'||port as port, "
			+ "LADEN_EXPORTS as ladenExport, "
			+ "case when import_empty_basics_payment = 'Box' then round(MTY_IMPORTS_RATE::numeric,2) else round(MTY_IMPORTS_RATE::numeric,2) end as emptyImportRates, "
			+ "case when import_empty_basics_payment = 'Box' then round(MTY_EXPORTS_RATE::numeric,2) else  round(MTY_EXPORTS_RATE::numeric,2)  end as emptyExportRates, "
			+ "case when import_empty_basics_payment = 'Box' then round(LADEN_IMPORTS_RATE::numeric,2) else round(LADEN_IMPORTS_RATE::numeric,2)  end  as ladenImportRates, "
			+ "case when import_empty_basics_payment = 'Box' then round(LADEN_EXPORTS_RATE::numeric,2)  else  round(LADEN_EXPORTS_RATE::numeric,2)  end as ladenExportRates, "
			+ "round(TOTAL_MTY_IMPORTS::numeric,2) as totalEmptyImport, "
			+ "round(TOTAL_MTY_EXPORTS::numeric,2) as totalEmptyExport,round(TOTAL_LADEN_IMPORTS::numeric,2) as totalLadenImport,round(TOTAL_LADEN_EXPORTS::numeric,2) as totalLadenExport, "
			+ "round(COURIER::numeric,2) as courier,round(OTHER::numeric,2) as other,round(HUSBANDARY_FEE::numeric,2) as husbandaryFee,round(COMMUNICATION::numeric,2) as communication,round(CONYEYANCE::numeric,2) as conveyance, "
			+ "TOTAL as total,next_voy,next_port,next_seq,round(service_tax::numeric,2) as  serviceTax , "
			+ "mty_import40 as mtyImports40,mty_import20 as mtyImports20, mty_export40 as mtyExports40, mty_export20 as mtyExports20, "
			+ "laden_import40 as ladenImports40 ,laden_import20 as ladenImports20, laden_export20 as exportLaden20  ,"
			+ "laden_export40 as exportLaden40 , "
			+ " round(MTY_IMPORTS_RATE::numeric,2) * round(mty_import20::numeric,2)   as totalmtyimp20, "
			+ " round(MTY_IMPORTS_RATE::numeric,2) * round(mty_import40::numeric,2)   as totalmtyimp40, "
			+ " round(MTY_EXPORTS_RATE::numeric,2) * round(mty_export20::numeric,2)   as totalmtyexp20, "
			+ " round(MTY_EXPORTS_RATE::numeric,2) * round(mty_export40::numeric,2)   as totalmtyexp40, "
			+ " round(LADEN_IMPORTS_RATE::numeric,2) * round(laden_import20::numeric,2)   as totalladimp20, "
			+ " round(LADEN_IMPORTS_RATE::numeric,2) * round(laden_import40::numeric,2)   as totalladimp40, "
			+ " round(LADEN_EXPORTS_RATE::numeric,2) * round(laden_export20::numeric,2)   as totalladexp20, "
			+ " round(LADEN_EXPORTS_RATE::numeric,2) * round(laden_export40::numeric,2)   as totalladexp40 "
			+ "from AGENCY_TARIFF_CALC where VOYAGE=? ";*/
	
	/*
	public static final String GET_AGENCY_TARIFF_DETAIL_VIEW_voy = "Select VESSEL as vessel,VOYAGE as voyage,MTY_IMPORTS as emptyImport,MTY_EXPORTS as emptyExport,LADEN_IMPORTS as ladenImport, "
			+ "port_Sequence||'-'||port as port, "
			+ "LADEN_EXPORTS as ladenExport, "
			+ "case when import_empty_basics_payment = 'Box' then round(MTY_IMPORTS_RATE::numeric,2) when import_empty_basics_payment = 'Term' then round(MTY_IMPORTS_RATE::numeric,2) *2  else round(MTY_IMPORTS_RATE::numeric,2)  end as emptyImportRates, "
			+ "case when export_empty_basics_payment = 'Box' then round(MTY_EXPORTS_RATE::numeric,2) when export_empty_basics_payment ='Term'  then round(MTY_EXPORTS_RATE::numeric,2) *2  else  round(MTY_EXPORTS_RATE::numeric,2)  end as emptyExportRates, "
			+ "case when import_laden_basics_payment = 'Box' then round(LADEN_IMPORTS_RATE::numeric,2) when import_laden_basics_payment ='Term' then round(LADEN_IMPORTS_RATE::numeric,2) * 2  else round(LADEN_IMPORTS_RATE::numeric,2)   end  as ladenImportRates, "
			+ "case when export_laden_basics_payment = 'Box' then round(LADEN_EXPORTS_RATE::numeric,2)  when export_laden_basics_payment ='Term' then round(LADEN_EXPORTS_RATE::numeric,2) *2 else  round(LADEN_EXPORTS_RATE::numeric,2)  end as ladenExportRates, "
			+ "round(TOTAL_MTY_IMPORTS::numeric,2) as totalEmptyImport, "
			+ "round(TOTAL_MTY_EXPORTS::numeric,2) as totalEmptyExport,round(TOTAL_LADEN_IMPORTS::numeric,2) as totalLadenImport,round(TOTAL_LADEN_EXPORTS::numeric,2) as totalLadenExport, "
			+ "round(COURIER::numeric,2) as courier,round(OTHER::numeric,2) as other,round(HUSBANDARY_FEE::numeric,2) as husbandaryFee,round(COMMUNICATION::numeric,2) as communication, "
			+ "round(CONYEYANCE::numeric,2) as conveyance, "
			+ "TOTAL as total,next_voy,next_port,next_seq,round(service_tax::numeric,2) as  serviceTax , "
			+ "mty_import40 as mtyImports40,mty_import20 as mtyImports20, mty_export40 as mtyExports40, mty_export20 as mtyExports20, "
			+ "laden_import40 as ladenImports40 ,laden_import20 as ladenImports20, laden_export20_rate as exportLaden20  ,laden_export40_rate as exportLaden40  , "
			+ "round(MTY_IMPORTS_RATE::numeric,2) * round(mty_import20::numeric,2)   as totalmtyimp20, "
			+ "round(MTY_IMPORTS_RATE::numeric,2) * round(mty_import40::numeric,2)   as totalmtyimp40, "
			+ "round(MTY_EXPORTS_RATE::numeric,2) * round(mty_export20::numeric,2)   as totalmtyexp20, "
			+ "round(MTY_EXPORTS_RATE::numeric,2) * round(mty_export40::numeric,2)   as totalmtyexp40, "
			+ "round(LADEN_IMPORTS_RATE::numeric,2) * round(laden_import20::numeric,2)   as totalladimp20, "
			+ "round(LADEN_IMPORTS_RATE::numeric,2) * round(laden_import40::numeric,2)   as totalladimp40, "
			+ "round(LADEN_EXPORTS_RATE::numeric,2) * round(laden_export20::numeric,2)   as totalladexp20, "
			+ "round(LADEN_EXPORTS_RATE::numeric,2) * round(laden_export40::numeric,2)   as totalladexp40 "
			+ "from AGENCY_TARIFF_CALC where VOYAGE=?";
	*/
	
	
	// COMMENTED BY SUGAND
//	public static final String GET_AGENCY_TARIFF_DETAIL_VIEW_voy = "Select atc.VESSEL as vessel,atc.VOYAGE as voyage,atc.MTY_IMPORTS as emptyImport,atc.MTY_EXPORTS as emptyExport,atc.LADEN_IMPORTS as ladenImport,atc. "
//			+ "port_Sequence||'-'||atc.port as port,atc.import_empty_basics_payment,atc.export_empty_basics_payment,atc.import_laden_basics_payment, "
//			+ "atc.export_laden_basics_payment,atc. "
//			+ "LADEN_EXPORTS as ladenExport, "
//			+ "round(atc.MTY_IMPORTS_RATE::numeric,2) as emptyImportRates, "
//			+ "round(atc.MTY_EXPORTS_RATE::numeric,2)  as emptyExportRates, "
//			+ "round(atc.LADEN_IMPORTS_RATE::numeric,2) as ladenImportRates, "
//			+ "round(atc.LADEN_EXPORTS_RATE::numeric,2) as ladenExportRates, "
//			+ "round(atc.TOTAL_MTY_IMPORTS::numeric,2) as totalEmptyImport, "
//			+ "round(atc.TOTAL_MTY_EXPORTS::numeric,2) as totalEmptyExport, "
//			+ "round(atc.TOTAL_LADEN_IMPORTS::numeric,2) as totalLadenImport, "
//			+ "round(atc.TOTAL_LADEN_EXPORTS::numeric,2) as totalLadenExport, "
//			+ "round(coalesce(atc.TS_MTY_IMPORTS_RATE,0)::numeric,2) as tsemptyImportRates, "
//			+ "round(coalesce(atc.TS_MTY_EXPORTS_RATE,0)::numeric,2)  as tsemptyExportRates, "
//			+ "round(coalesce(atc.TS_LADEN_IMPORTS_RATE,0)::numeric,2) as tsladenImportRates, "
//			+ "round(coalesce(atc.TS_LADEN_EXPORTS_RATE,0)::numeric,2) as tsladenExportRates, "
//			+ "round(coalesce(atc.TS_TOTAL_MTY_IMPORTS,0)::numeric,2) as tstotalEmptyImport, "
//			+ "round(coalesce(atc.TS_TOTAL_MTY_EXPORTS,0)::numeric,2) as tstotalEmptyExport, "
//			+ "round(coalesce(atc.TS_TOTAL_LADEN_IMPORTS,0)::numeric,2) as tstotalLadenImport, "
//			+ "round(coalesce(atc.TS_TOTAL_LADEN_EXPORTS,0)::numeric,2) as tstotalLadenExport, "
//			+ "round(atc.COURIER::numeric,2) as courier, "
//			+ "round(atc.OTHER::numeric,2) as other, "
//			+ "round(atc.HUSBANDARY_FEE::numeric,2) as husbandaryFee, "
//			+ "round(atc.COMMUNICATION::numeric,2) as communication, "
//			+ "round(atc.CONYEYANCE::numeric,2) as conveyance, "
//			+ "atc.TOTAL as total,atc.next_voy,atc.next_port, "
//			+ "atc.next_seq,round(atc.service_tax::numeric,2) as  serviceTax , "
//			+ "atc.mty_import40 as mtyImports40, "
//			+ "atc.mty_import20 as mtyImports20, "
//			+ "atc.mty_export40 as mtyExports40,atc.mty_export20 as mtyExports20, "
//			+ "atc.laden_import40 as ladenImports40 ,atc.laden_import20 as ladenImports20, "
//			+ "atc. laden_export20 as exportLaden20  ,atc.laden_export40 as exportLaden40  , "
//			+ "round(atc.MTY_IMPORTS_RATE::numeric,2) * round(mty_import20::numeric,2)   as totalmtyimp20, "
//			+ "case when import_empty_basics_payment = 'Term' then round(atc.MTY_IMPORTS_RATE::numeric,2) * 2   *round(mty_import40::numeric,2) else  round(atc.MTY_IMPORTS_RATE::numeric,2) * round(mty_import40::numeric,2) end as totalmtyimp40, "
//			+ "round(atc.MTY_EXPORTS_RATE::numeric,2) * round(mty_export20::numeric,2)   as totalmtyexp20, "
//			+ "case when import_empty_basics_payment = 'Term' then round(atc.MTY_EXPORTS_RATE::numeric,2)  * 2  * round(atc.mty_export40::numeric,2) else round(atc.MTY_EXPORTS_RATE::numeric,2) * round(mty_export40::numeric,2) end  as totalmtyexp40, "
//			+ "round(atc.LADEN_IMPORTS_RATE::numeric,2) * round(laden_import20::numeric,2)   as totalladimp20, "
//			+ "case when import_empty_basics_payment = 'Term' then round(atc.LADEN_IMPORTS_RATE::numeric,2) * 2   * round(laden_import40::numeric,2) else round(atc.LADEN_IMPORTS_RATE::numeric,2) * round(laden_import40::numeric,2) end  as totalladimp40, "
//			+ "round(case when atc.port in (select port_code from port_master where country_id  ='C0002') then laden_export20_rate else atc.LADEN_EXPORTS_RATE end::numeric,2) * round(laden_export20::numeric,2)   as totalladexp20, "
//			+ "case when import_empty_basics_payment = 'Term' then round(case when atc.port in (select port_code from port_master where country_id  ='C0002') then laden_export40_rate else atc.LADEN_EXPORTS_RATE end::numeric,2) * 2  *round(laden_export40::numeric,2) "
//			+ "else round(case when atc.port in (select port_code from port_master where country_id  ='C0002') then laden_export40_rate else atc.LADEN_EXPORTS_RATE end::numeric,2) * "
//			+ "round(laden_export40::numeric,2)  end as totalladexp40, "
//			+ "atc.laden_export20_rate as china20Rate, "
//			+ "atc.laden_export40_rate china40Rate, "
//			+ "coalesce(atc.ts_mty_import40,0) as tsmtyImports40, "
//			+ "coalesce(atc.ts_mty_import20,0) as tsmtyImports20, "
//			+ "coalesce(atc.ts_mty_export40,0) as tsmtyExports40, "
//			+ "coalesce(atc.ts_mty_export20,0) as tsmtyExports20, "
//			+ "coalesce(atc.ts_laden_import40,0) as tsladenImports40 , "
//			+ "coalesce(atc.ts_laden_import20,0) as tsladenImports20, "
//			+ "coalesce(atc.ts_laden_export20,0) as tsexportLaden20  , "
//			+ "coalesce(atc.ts_laden_export40,0) as tsexportLaden40  , "
//			+ "round(coalesce(atc.TS_MTY_IMPORTS_RATE,0)::numeric,2) * round(coalesce(atc.ts_mty_import20,0)::numeric,2)   as tstotalmtyimp20, "
//			+ "case when ts_import_empty_basics_payment = 'Term' then round(coalesce(atc.TS_MTY_IMPORTS_RATE,0)::numeric,2) * 2 "
//			+ "*round(coalesce(atc.ts_mty_import40,0)::numeric,2) else  round(coalesce(atc.TS_MTY_IMPORTS_RATE,0)::numeric,2) * round(coalesce(atc.ts_mty_import40,0)::numeric,                2) end as tstotalmtyimp40, "
//			+ "round(coalesce(atc.TS_MTY_EXPORTS_RATE,0)::numeric,2) * round(coalesce(atc.ts_mty_export20,0)::numeric,2)   as tstotalmtyexp20, "
//			+ "case when ts_import_empty_basics_payment = 'Term' then round(coalesce(atc.TS_MTY_EXPORTS_RATE,0)::numeric,2)  * 2  * "
//			+ "round(coalesce(atc.ts_mty_export40,0)::numeric,2) else round(coalesce(atc.TS_MTY_EXPORTS_RATE,0)::numeric,2) * "
//			+ "round(coalesce(atc.ts_mty_export40,0)::numeric,2) end  as tstotalmtyexp40, "
//			+ "round(coalesce(atc.TS_LADEN_IMPORTS_RATE,0)::numeric,2) * round(coalesce(atc.ts_laden_import20,0)::numeric,2)   as tstotalladimp20, "
//			+ "case when ts_import_empty_basics_payment = 'Term' then round(coalesce(atc.TS_LADEN_IMPORTS_RATE,0)::numeric,2) * 2   * round(coalesce(atc.ts_laden_import40,0)::numeric,2) else round(coalesce(atc.TS_LADEN_IMPORTS_RATE,0)::numeric,2) * round(coalesce(atc.ts_laden_import40,0)::numeric,2) end  as tstotalladimp40, "
//			+ " "
//			+ "round(case when atc.port in (select port_code from port_master where country_id  ='C0002') then coalesce(atc.ts_laden_exports_rate,0) "
//			+ "else coalesce(atc.TS_LADEN_EXPORTS_RATE,0) end::numeric,2) * round(coalesce(atc.ts_laden_export20,0)::numeric,2)   as tstotalladexp20, "
//			+ " "
//			+ "case when ts_import_empty_basics_payment = 'Term' then round(case when atc.port in (select port_code from port_master where country_id  ='C0002') then coalesce(atc.ts_laden_exports_rate,0) else coalesce(atc.TS_LADEN_EXPORTS_RATE,0) end::numeric,2) * 2  *round(coalesce(atc.ts_laden_export40,0)::numeric,2) "
//			+ "else round(case when atc.port in (select port_code from port_master where country_id  ='C0002') then coalesce(atc.ts_laden_exports_rate,0) else coalesce(atc.TS_LADEN_EXPORTS_RATE,0) end::numeric,2) * "
//			+ "round(coalesce(atc.ts_laden_export40,0)::numeric,2)  end as tstotalladexp40, "
//			+ " "
//			+ "coalesce(atc.ts_laden_exports_rate,0) as tschina20Rate, "
//			+ "coalesce(atc.ts_laden_exports_rate,0) tschina40Rate, "
//			+ " "
//			+ "case when atc.port in "
//			+ "(select port_code from port_master where country_id  ='C0002') then 'T' else 'F' end as chinaPort, "
//			+ "coalesce(spl_mty_import20,0) spl_mtyImports20, "
//			+ "coalesce(spl_mty_import40,0) spl_mtyImports40, "
//			+ "coalesce(spl_mty_export20,0) spl_mtyExports20, "
//			+ "coalesce(spl_mty_export40,0) spl_mtyExports40, "
//			+ "coalesce(spl_laden_import20,0) spl_ladenImports20,coalesce(spl_laden_import40,0) spl_ladenImports40, "
//			+ "coalesce(spl_laden_export20,0) spl_exportLaden20,coalesce(spl_laden_export40,0) spl_exportLaden40, "
//			+ "round(coalesce(spcl_MTY_IMPORTS_RATE::numeric,0),2) * round(coalesce(spl_mty_import20::numeric,0),2)   as spltotalmtyimp20, "
//			+ "round(coalesce(spcl_MTY_IMPORTS_RATE::numeric,0),2) * round(coalesce(spl_mty_import40::numeric,0),2)  as spltotalmtyimp40, "
//			+ "round(coalesce(spcl_MTY_EXPORTS_RATE::numeric,0),2) * round(coalesce(spl_mty_export20::numeric,0),2)   as spltotalmtyexp20, "
//			+ "round(coalesce(spcl_MTY_EXPORTS_RATE::numeric,0),2) * round(coalesce(spl_mty_export40::numeric,0),2)   as spltotalmtyexp40, "
//			+ "round(coalesce(spcl_LADEN_IMPORTS_RATE::numeric,0),2) * round(coalesce(spl_laden_import20::numeric,0),2)   as spltotalladimp20, "
//			+ "round(coalesce(spcl_LADEN_IMPORTS_RATE::numeric,0),2) * round(coalesce(spl_laden_import40::numeric,0),2)   as spltotalladimp40, "
//			+ "round(coalesce(spcl_LADEN_EXPORTS_RATE ::numeric,0),2) * round(coalesce(spl_laden_export20::numeric,0),2)   as spltotalladexp20, "
//			+ "round(coalesce(spcl_LADEN_EXPORTS_RATE ::numeric,0),2) * round(coalesce(spl_laden_export40::numeric,0),2)   as spltotalladexp40, "
//			+ "coalesce(spcl_MTY_IMPORTS_RATE::numeric,0)   as spcl_emptyImportRates, "
//			+ "coalesce(spcl_MTY_EXPORTS_RATE::numeric,0)  as spcl_emptyExportRates, "
//			+ "coalesce(spcl_LADEN_IMPORTS_RATE::numeric,0)   as spcl_ladenImportRates, "
//			+ "coalesce(spcl_LADEN_EXPORTS_RATE::numeric,0)   as spcl_ladenExportRates "
//			+ "from agency_tariff_calc atc  left join agency_tariff_spcl_calc spl on atc.voyage=spl.voyage  and atc.port_sequence=spl.port_sequence "
//			+ "where atc.VOYAGE= ?";
	
	public static final String GET_AGENCY_TARIFF_DETAIL_VIEW_voy = "Select exg_rate as exgRate, trans_exg_rate as transExgRate, currency_code as currency, trans_currency_code as transCurrency, atc.VESSEL as vessel,atc.VOYAGE as voyage,atc.MTY_IMPORTS as emptyImport,atc.MTY_EXPORTS as emptyExport,atc.LADEN_IMPORTS as ladenImport,atc. "
			+ "			port_Sequence||'-'||atc.port as port,atc.import_empty_basics_payment,atc.export_empty_basics_payment,atc.import_laden_basics_payment, "
			+ "			atc.export_laden_basics_payment,atc.ts_import_empty_basics_payment,atc.ts_export_empty_basics_payment, " 
			+ "         atc.ts_import_laden_basics_payment,atc.ts_export_laden_basics_payment,"
			+ "         atc.LADEN_EXPORTS as ladenExport, "
			+ "			round(atc.MTY_IMPORTS_RATE::numeric,2) as emptyImportRates, "
			+ "			round(atc.MTY_EXPORTS_RATE::numeric,2)  as emptyExportRates, "
			+ "			round(atc.LADEN_IMPORTS_RATE::numeric,2) as ladenImportRates, "
			+ "			round(atc.LADEN_EXPORTS_RATE::numeric,2) as ladenExportRates, "
			+ "			round(atc.TOTAL_MTY_IMPORTS::numeric,2) as totalEmptyImport, "
			+ "			round(atc.TOTAL_MTY_EXPORTS::numeric,2) as totalEmptyExport, "
			+ "			round(atc.TOTAL_LADEN_IMPORTS::numeric,2) as totalLadenImport, "
			+ "			round(atc.TOTAL_LADEN_EXPORTS::numeric,2) as totalLadenExport, "
			+ "			round(coalesce(atc.TS_MTY_IMPORTS_RATE,0)::numeric,2) as tsemptyImportRates, "
			+ "			round(coalesce(atc.TS_MTY_EXPORTS_RATE,0)::numeric,2)  as tsemptyExportRates, "
			+ "			round(coalesce(atc.TS_LADEN_IMPORTS_RATE,0)::numeric,2) as tsladenImportRates, "
			+ "			round(coalesce(atc.TS_LADEN_EXPORTS_RATE,0)::numeric,2) as tsladenExportRates, "
			+ "			round(coalesce(atc.TS_TOTAL_MTY_IMPORTS,0)::numeric,2) as tstotalEmptyImport, "
			+ "			round(coalesce(atc.TS_TOTAL_MTY_EXPORTS,0)::numeric,2) as tstotalEmptyExport, "
			+ "			round(coalesce(atc.TS_TOTAL_LADEN_IMPORTS,0)::numeric,2) as tstotalLadenImport, "
			+ "			round(coalesce(atc.TS_TOTAL_LADEN_EXPORTS,0)::numeric,2) as tstotalLadenExport, "
			+ " round(coalesce(atc.MTY_IMPORT_TWENTY_RATE,0)::numeric,2) as emptyImportTwentyRates, " 
			+ " round(coalesce(atc.MTY_IMPORT_FOURTY_RATE,0)::numeric,2) as emptyImportFourtyRates, " 
			+ " round(coalesce(atc.MTY_EXPORT_TWENTY_RATE,0)::numeric,2) as emptyExportTwentyRates, " 
			+ " round(coalesce(atc.MTY_EXPORT_FOURTY_RATE,0)::numeric,2) as emptyExportFourtyRates, " 
			+ " round(coalesce(atc.LADEN_IMPORT_TWENTY_RATE,0)::numeric,2) as ladenImportTwentyRates, " 
			+ " round(coalesce(atc.LADEN_IMPORT_FOURTY_RATE,0)::numeric,2) as ladenImportFourtyRates, " 
			+ " round(coalesce(atc.LADEN_EXPORT_TWENTY_RATE,0)::numeric,2) as ladenExportTwentyRates, " 
			+ " round(coalesce(atc.LADEN_EXPORT_FOURTY_RATE,0)::numeric,2) as ladenExportFourtyRates, " 
			+ " round(coalesce(atc.TRANS_MTY_IMPORT_TWENTY_RATE,0)::numeric,2) as transEmptyImportTwentyRates, " 
			+ " round(coalesce(atc.TRANS_MTY_IMPORT_FOURTY_RATE,0)::numeric,2) as transEmptyImportFourtyRates, " 
			+ " round(coalesce(atc.TRANS_MTY_EXPORT_TWENTY_RATE,0)::numeric,2) as transEmptyExportTwentyRates, " 
			+ " round(coalesce(atc.TRANS_MTY_EXPORT_FOURTY_RATE,0)::numeric,2) as transEmptyExportFourtyRates, " 
			+ " round(coalesce(atc.TRANS_LADEN_IMPORT_TWENTY_RATE,0)::numeric,2) as transLadenImportTwentyRates, " 
			+ " round(coalesce(atc.TRANS_LADEN_IMPORT_FOURTY_RATE,0)::numeric,2) as transLadenImportFourtyRates, " 
			+ " round(coalesce(atc.TRANS_LADEN_EXPORT_TWENTY_RATE,0)::numeric,2) as transLadenExportTwentyRates, " 
			+ " round(coalesce(atc.TRANS_LADEN_EXPORT_FOURTY_RATE,0)::numeric,2) as transLadenExportFourtyRates, " 
			+ " round(coalesce(atc.MTY_IMPORT_TWENTY_RATE,0)::numeric,2) * round(coalesce(atc.mty_import20,0)::numeric,2) as totalMtyImportTwenty, " 
			+ " round(coalesce(atc.MTY_IMPORT_FOURTY_RATE,0)::numeric,2) * round(coalesce(atc.mty_import40,0)::numeric,2) as totalMtyImportFourty, " 
			+ " round(coalesce(atc.MTY_EXPORT_TWENTY_RATE,0)::numeric,2) * round(coalesce(atc.mty_export20,0)::numeric,2) as totalMtyExportTwenty, " 
			+ " round(coalesce(atc.MTY_EXPORT_FOURTY_RATE,0)::numeric,2) * round(coalesce(atc.mty_export40,0)::numeric,2) as totalMtyExportFourty, " 
			+ " round(coalesce(atc.LADEN_IMPORT_TWENTY_RATE,0)::numeric,2) * round(coalesce(atc.laden_import20,0)::numeric,2) as totalLadenImportTwenty, " 
			+ " round(coalesce(atc.LADEN_IMPORT_FOURTY_RATE,0)::numeric,2) * round(coalesce(atc.laden_import40,0)::numeric,2) as totalLadenImportFourty, " 
			+ " round(coalesce(atc.LADEN_EXPORT_TWENTY_RATE,0)::numeric,2) * round(coalesce(atc.laden_export20,0)::numeric,2) as totalLadenExportTwenty, " 
			+ " round(coalesce(atc.LADEN_EXPORT_FOURTY_RATE,0)::numeric,2) * round(coalesce(atc.laden_export40,0)::numeric,2) as totalLadenExportFourty, " 
			+ " round(coalesce(atc.TRANS_MTY_IMPORT_TWENTY_RATE,0)::numeric,2) * round(coalesce(atc.ts_mty_import20,0)::numeric,2) as totalTransMtyImportTwenty, " 
			+ " round(coalesce(atc.TRANS_MTY_IMPORT_FOURTY_RATE,0)::numeric,2) * round(coalesce(atc.ts_mty_import40,0)::numeric,2) as totalTransMtyImportFourty, " 
			+ " round(coalesce(atc.TRANS_MTY_EXPORT_TWENTY_RATE,0)::numeric,2) * round(coalesce(atc.ts_mty_export20,0)::numeric,2) as totalTransMtyExportTwenty, " 
			+ " round(coalesce(atc.TRANS_MTY_EXPORT_FOURTY_RATE,0)::numeric,2) * round(coalesce(atc.ts_mty_export40,0)::numeric,2) as totalTransMtyExportFourty, " 
			+ " round(coalesce(atc.TRANS_LADEN_IMPORT_TWENTY_RATE,0)::numeric,2) * round(coalesce(atc.ts_laden_import20,0)::numeric,2) as totalTransLadenImportTwenty, " 
			+ " round(coalesce(atc.TRANS_LADEN_IMPORT_FOURTY_RATE,0)::numeric,2) * round(coalesce(atc.ts_laden_import40,0)::numeric,2) as totalTransLadenImportFourty, " 
			+ " round(coalesce(atc.TRANS_LADEN_EXPORT_TWENTY_RATE,0)::numeric,2) * round(coalesce(atc.ts_laden_export20,0)::numeric,2) as totalTransLadenExportTwenty, " 
			+ " round(coalesce(atc.TRANS_LADEN_EXPORT_FOURTY_RATE,0)::numeric,2) * round(coalesce(atc.ts_laden_export40,0)::numeric,2) as totalTransLadenExportFourty, "
			+ "			round(atc.COURIER::numeric,2) as courier, "
			+ "			round(atc.OTHER::numeric,2) as other, "
			+ "			round(atc.HUSBANDARY_FEE::numeric,2) as husbandaryFee,"
			+ "         round(atc.SUPERVISION_FEES::numeric,2) as supervisionFees, "
			+ "         round(atc.DARDANELLES_IN::numeric,2) as dardanellesIn, "
			+ "         round(atc.DARDANELLES_OUT::numeric,2) as dardanellesOut, "
			+ "         round(atc.COMMUNICATIONS_DARDANELLES_IN::numeric,2) as communicationsDardanellesIn, "
			+ "         round(atc.COMMUNICATIONS_DARDANELLES_OUT::numeric,2) as communicationsDardanellesOut, "
			+ "         round(atc.GST::numeric,2) as gst, "
			+ "			round(atc.COMMUNICATION::numeric,2) as communication,"
			+ "         round(atc.TRANSPORTATION_SUNDRIES_FEE::numeric,2) as transportationSundriesFee, "
			+ "         round(atc.STAMP_DUTY_POST_STAMPS::numeric,2) as stampDutyPostStamps, "
			+ "         round(atc.CORRESPONDENCE::numeric,2) as correspondence, "
			+ "         round(atc.CUSTOMS_CLEARANCE::numeric,2) as customsClearance, "
			+ "         round(atc.CAR_HIRE::numeric,2) as carHire, "
			+ "         round(atc.INFORMATION_SERVICE_FEES::numeric,2) as information_service_fees, "
			+ "         round(atc.BERTHING_FACILITATE_FEES::numeric,2) as berthing_facilitate_fees, "
			+ "         round(atc.ADMINISTRATIVE_FEE::numeric,2) as administrativeFee, "
			+ "			round(atc.CONYEYANCE::numeric,2) as conveyance, "
			+ "			round(atc.TOTAL::numeric,2) as total,atc.next_voy,atc.next_port, "
			+ "			atc.next_seq,round(atc.service_tax::numeric,2) as  serviceTax , "
			+ "			atc.mty_import40 as mtyImports40, "
			+ "			atc.mty_import20 as mtyImports20, "
			+ "			atc.mty_export40 as mtyExports40,atc.mty_export20 as mtyExports20, "
			+ "			atc.glabva_mty_export40 as glabvaMtyExports40,atc.glabva_mty_export20 as glabvaMtyExports20, "
			+ "			atc.laden_import40 as ladenImports40 ,atc.laden_import20 as ladenImports20, "
			+ "			atc.laden_export20 as exportLaden20  ,atc.laden_export40 as exportLaden40, "
			+ "			atc.glabva_laden_export20 as glabvaExportLaden20  ,atc.glabva_laden_export40 as glabvaExportLaden40, "
			+ "			round(atc.MTY_IMPORTS_RATE::numeric,2) * round(mty_import20::numeric,2)   as totalmtyimp20, "
			+ "			case when import_empty_basics_payment = 'Term' then round(atc.MTY_IMPORTS_RATE::numeric,2) * 2   *round(mty_import40::numeric,2) else  round(atc.MTY_IMPORTS_RATE::numeric,2) * round(mty_import40::numeric,2) end as totalmtyimp40, "
			+ "			round(atc.MTY_EXPORTS_RATE::numeric,2) * round(mty_export20::numeric,2)   as totalmtyexp20, "
			+ "			round('25'::numeric,2) * round(glabva_mty_export20::numeric,2)   as glabvatotalmtyexp20, "
			+ "			case when import_empty_basics_payment = 'Term' then round(atc.MTY_EXPORTS_RATE::numeric,2)  * 2  * round(atc.mty_export40::numeric,2) else round(atc.MTY_EXPORTS_RATE::numeric,2) * round(mty_export40::numeric,2) end  as totalmtyexp40, "
			+ "			case when import_empty_basics_payment = 'Term' then round('5'::numeric,2)  * 2  * round(atc.glabva_mty_export40::numeric,2) else round('25'::numeric,2) * round(glabva_mty_export40::numeric,2) end  as glabvatotalmtyexp40, "
			+ "			round(atc.LADEN_IMPORTS_RATE::numeric,2) * round(laden_import20::numeric,2)   as totalladimp20, "
			+ "			case when import_empty_basics_payment = 'Term' then round(atc.LADEN_IMPORTS_RATE::numeric,2) * 2   * round(laden_import40::numeric,2) else round(atc.LADEN_IMPORTS_RATE::numeric,2) * round(laden_import40::numeric,2) end  as totalladimp40, "
			+ "			round(case when atc.port in (select port_code from port_master where country_id  ='C0002') then laden_export20_rate else atc.LADEN_EXPORTS_RATE end::numeric,2) * round(laden_export20::numeric,2)   as totalladexp20, "
			+ "			round('50'::numeric,2) * round(glabva_laden_export20::numeric,2)   as glabvaatotalladexp20, "
			+ "			case when import_empty_basics_payment = 'Term' then round(case when atc.port in (select port_code from port_master where country_id  ='C0002') then laden_export40_rate else atc.LADEN_EXPORTS_RATE end::numeric,2) * 2  *round(laden_export40::numeric,2) "
			+ "			else round(case when atc.port in (select port_code from port_master where country_id  ='C0002') then laden_export40_rate else atc.LADEN_EXPORTS_RATE end::numeric,2) * "
			+ "			round(laden_export40::numeric,2)  end as totalladexp40, "
			+ "			case when import_empty_basics_payment = 'Term' then round(case when atc.port in (select port_code from port_master where country_id  ='C0002') then '50' else '50' end::numeric,2) * 2  *round(glabva_laden_export40::numeric,2) "
			+ "			else round(case when atc.port in (select port_code from port_master where country_id  ='C0002') then '50' else '50' end::numeric,2) * "
			+ "			round(glabva_laden_export40::numeric,2)  end as glabvatotalladexp40, "
			+ "			atc.laden_export20_rate as china20Rate, "
			+ "			atc.laden_export40_rate china40Rate, "
			+ "			coalesce(atc.ts_mty_import40,0) as tsmtyImports40, "
			+ "			coalesce(atc.ts_mty_import20,0) as tsmtyImports20, "
			+ "			coalesce(atc.ts_mty_export40,0) as tsmtyExports40, "
			+ "			coalesce(atc.ts_mty_export20,0) as tsmtyExports20, "
			+ "			coalesce(atc.ts_laden_import40,0) as tsladenImports40 , "
			+ "			coalesce(atc.ts_laden_import20,0) as tsladenImports20, "
			+ "			coalesce(atc.ts_laden_export20,0) as tsexportLaden20  , "
			+ "			coalesce(atc.ts_laden_export40,0) as tsexportLaden40  , "
			+ "			round(coalesce(atc.TS_MTY_IMPORTS_RATE,0)::numeric,2) * round(coalesce(atc.ts_mty_import20,0)::numeric,2)   as tstotalmtyimp20, "
			+ "			case when ts_import_empty_basics_payment = 'Term' then round(coalesce(atc.TS_MTY_IMPORTS_RATE,0)::numeric,2) * 2 "
			+ "			*round(coalesce(atc.ts_mty_import40,0)::numeric,2) else  round(coalesce(atc.TS_MTY_IMPORTS_RATE,0)::numeric,2) * round(coalesce(atc.ts_mty_import40,0)::numeric,                2) end as tstotalmtyimp40, "
			+ "			round(coalesce(atc.TS_MTY_EXPORTS_RATE,0)::numeric,2) * round(coalesce(atc.ts_mty_export20,0)::numeric,2)   as tstotalmtyexp20, "
			+ "			case when ts_import_empty_basics_payment = 'Term' then round(coalesce(atc.TS_MTY_EXPORTS_RATE,0)::numeric,2)  * 2  * "
			+ "			round(coalesce(atc.ts_mty_export40,0)::numeric,2) else round(coalesce(atc.TS_MTY_EXPORTS_RATE,0)::numeric,2) * "
			+ "			round(coalesce(atc.ts_mty_export40,0)::numeric,2) end  as tstotalmtyexp40, "
			+ "			round(coalesce(atc.TS_LADEN_IMPORTS_RATE,0)::numeric,2) * round(coalesce(atc.ts_laden_import20,0)::numeric,2)   as tstotalladimp20, "
			+ "			case when ts_import_empty_basics_payment = 'Term' then round(coalesce(atc.TS_LADEN_IMPORTS_RATE,0)::numeric,2) * 2   * round(coalesce(atc.ts_laden_import40,0)::numeric,2) else round(coalesce(atc.TS_LADEN_IMPORTS_RATE,0)::numeric,2) * round(coalesce(atc.ts_laden_import40,0)::numeric,2) end  as tstotalladimp40, "
			+ "			  "
			+ "			round(case when atc.port in (select port_code from port_master where country_id  ='C0002') then coalesce(atc.ts_laden_exports_rate,0) "
			+ "			else coalesce(atc.TS_LADEN_EXPORTS_RATE,0) end::numeric,2) * round(coalesce(atc.ts_laden_export20,0)::numeric,2)   as tstotalladexp20, "
			+ "			  "
			+ "			case when ts_import_empty_basics_payment = 'Term' then round(case when atc.port in (select port_code from port_master where country_id  ='C0002') then coalesce(atc.ts_laden_exports_rate,0) else coalesce(atc.TS_LADEN_EXPORTS_RATE,0) end::numeric,2) * 2  *round(coalesce(atc.ts_laden_export40,0)::numeric,2) "
			+ "			else round(case when atc.port in (select port_code from port_master where country_id  ='C0002') then coalesce(atc.ts_laden_exports_rate,0) else coalesce(atc.TS_LADEN_EXPORTS_RATE,0) end::numeric,2) * "
			+ "			round(coalesce(atc.ts_laden_export40,0)::numeric,2)  end as tstotalladexp40, "
			+ "			  "
			+ "			coalesce(atc.ts_laden_exports_rate,0) as tschina20Rate, "
			+ "			coalesce(atc.ts_laden_exports_rate,0) tschina40Rate, "
			+ "			  "
			+ "			case when atc.port in "
			+ "			(select port_code from port_master where country_id  ='C0002') then 'T' else 'F' end as chinaPort, "
			+ "			coalesce(spl_mty_import20,0) spl_mtyImports20, "
			+ "			coalesce(spl_mty_import40,0) spl_mtyImports40, "
			+ "			coalesce(spl_mty_export20,0) spl_mtyExports20, "
			+ "			coalesce(spl_mty_export40,0) spl_mtyExports40, "
			+ "			coalesce(spl_laden_import20,0) spl_ladenImports20,coalesce(spl_laden_import40,0) spl_ladenImports40, "
			+ "			coalesce(spl_laden_export20,0) spl_exportLaden20,coalesce(spl_laden_export40,0) spl_exportLaden40, "
			+ "			round(coalesce(spcl_MTY_IMPORTS_RATE::numeric,0),2) * round(coalesce(spl_mty_import20::numeric,0),2)   as spltotalmtyimp20, "
			+ "			round(coalesce(spcl_MTY_IMPORTS_RATE::numeric,0),2) * round(coalesce(spl_mty_import40::numeric,0),2)  as spltotalmtyimp40, "
			+ "			round(coalesce(spcl_MTY_EXPORTS_RATE::numeric,0),2) * round(coalesce(spl_mty_export20::numeric,0),2)   as spltotalmtyexp20, "
			+ "			round(coalesce(spcl_MTY_EXPORTS_RATE::numeric,0),2) * round(coalesce(spl_mty_export40::numeric,0),2)   as spltotalmtyexp40, "
			+ "			round(coalesce(spcl_LADEN_IMPORTS_RATE::numeric,0),2) * round(coalesce(spl_laden_import20::numeric,0),2)   as spltotalladimp20, "
			+ "			round(coalesce(spcl_LADEN_IMPORTS_RATE::numeric,0),2) * round(coalesce(spl_laden_import40::numeric,0),2)   as spltotalladimp40, "
			+ "			round(coalesce(spcl_LADEN_EXPORTS_RATE ::numeric,0),2) * round(coalesce(spl_laden_export20::numeric,0),2)   as spltotalladexp20, "
			+ "			round(coalesce(spcl_LADEN_EXPORTS_RATE ::numeric,0),2) * round(coalesce(spl_laden_export40::numeric,0),2)   as spltotalladexp40, "
			+ "			coalesce(spcl_MTY_IMPORTS_RATE::numeric,0)   as spcl_emptyImportRates, "
			+ "			coalesce(spcl_MTY_EXPORTS_RATE::numeric,0)  as spcl_emptyExportRates, "
			+ "			coalesce(spcl_LADEN_IMPORTS_RATE::numeric,0)   as spcl_ladenImportRates, "
			+ "			coalesce(spcl_LADEN_EXPORTS_RATE::numeric,0)   as spcl_ladenExportRates,"
			+ "         round(atc.INFORMATION_SERVICE_FEES_RATE::numeric,2) as information_service_fees_rate,"
			+ "         coalesce(atc.CNTAOCONTAINERCOUNT::numeric,0) as cntaocontainercount, "
			+ "			atc.SLOT_KILL_IMPORTS as slotKillImport, round(atc.SLOT_KILL_IMPORTS_RATE::numeric,2) as slotKillImportRates, round(atc.TOTAL_SLOT_KILL_IMPORTS::numeric,2) as totalSlotKillImport, "
			+ "			atc.SLOT_KILL_EXPORTS as slotKillExport, round(atc.SLOT_KILL_EXPORTS_RATE::numeric,2) as slotKillExportRates, round(atc.TOTAL_SLOT_KILL_EXPORTS::numeric,2) as totalSlotKillExport "
			+ "			from agency_tariff_calc atc  left join agency_tariff_spcl_calc spl on atc.voyage=spl.voyage  and atc.port_sequence=spl.port_sequence "
			+ "			where atc.VOYAGE= ?";
	
	public static String GET_AGENCY_TARIFF_DETAIL = " SELECT a.AGENCY_TARIFF_CODE as agencyTariffCode,a.VESSEL as vessel,a.VOYAGE as voyage,a.PORT as portCode, "
			+ " a.PORT_SEQUENCE as portseq,COALESCE( a.TOTAL ,0)  :: double precision+ COALESCE( b.total ,0)  :: double precision   as amount,a.service_tax  as  serviceTax, case when avt.status='Close' and avt.status IS NOT NULL THEN 'Y' ELSE 'N' end as voyageclose, pw.voyage is not null as pendingWPRClosed  "
			+ "  FROM AGENCY_TARIFF_CALC a left join AGENCY_TARIFF_CALC b on a.next_voy=b.voyage and a.next_seq=b.port_sequence and a.next_port=b.port left join actual_voyage_time avt on avt.voyage_no = a.VOYAGE "
			+ " left join pending_wpr pw on pw.voyage = a.voyage and null_or_empty(pw.locked_by) = false "
			+ " where a.VOYAGE=?    ORDER BY portseq";

	// "SELECT AGENCY_TARIFF_CODE as agencyTariffCode,VESSEL as vessel,VOYAGE as voyage,PORT as portCode,PORT_SEQUENCE as portseq,TOTAL as amount,service_tax  as  serviceTax  FROM AGENCY_TARIFF_CALC where VOYAGE=?  ORDER BY portseq";

	public static String GET_AGENCY_TARIFF_DETAIL_BY_PORT = " SELECT a.AGENCY_TARIFF_CODE as agencyTariffCode,a.VESSEL as vessel,a.VOYAGE as voyage,a.PORT as portCode, "
			+ " a.PORT_SEQUENCE as portseq,COALESCE( a.TOTAL ,0)  :: double precision+ COALESCE( b.total ,0)  :: double precision   as amount,a.service_tax  as  serviceTax, case when avt.status='Close' and avt.status IS NOT NULL THEN 'Y' ELSE 'N' end as voyageclose, pw.voyage is not null as pendingWPRClosed  "
			+ "  FROM AGENCY_TARIFF_CALC a left join AGENCY_TARIFF_CALC b on a.next_voy=b.voyage and a.next_seq=b.port_sequence and a.next_port=b.port left join actual_voyage_time avt on avt.voyage_no = a.VOYAGE "
			+ " left join pending_wpr pw on pw.voyage = a.voyage and null_or_empty(pw.locked_by) = false "
			+ " where a.VOYAGE=? and a.PORT=? ORDER BY portseq";

	// "SELECT AGENCY_TARIFF_CODE as agencyTariffCode,VESSEL as vessel,VOYAGE as voyage,PORT as portCode,PORT_SEQUENCE as portseq,TOTAL as amount,service_tax  as  serviceTax  FROM AGENCY_TARIFF_CALC where VOYAGE=? and PORT=? ORDER BY portseq";

	public static String GET_VESSEL = "select vessel_code as id,(vessel_code||'-'||vessel_name) as text,vessel_code vesselCode,vessel_name vesselName from vessel_master   order by vessel_name";

	public static String GET_VOYAGE = "select voyage_id voyageCode  from voyage where vessel_id=? order by voyage_id";

	public static String GET_PORT = "select  distinct port_code portCode,port_sequence portseq from voyage_port ,port_master   where from_port_id=port_code and  voyage_id=?   ORDER BY port_sequence";

//	public static String GET_EMIRATES_DETAIL = "select count(*) from estimates esh inner join estimates_dtl esd on esh.estimate_code=esd.ESTIMATECODE "
//			+ " inner join AGENCY_TARIFF_CALC ag on esd.voyage_code=ag.voyage and esd.port_sequence=ag.PORT_SEQUENCE::int    and ag.port=esd.port where ag.voyage=?";

	
	public static String GET_EMIRATES_DETAIL = "select count(*) from estimates_dtl  where  voyage_code=? and  port=? and port_sequence=?::int and costtype='Agency Cost' and is_approved='Y'";
	public static String GET_EMIRATES_HDR = "select count(*) from estimates where voyage_code =?";
	public static String CHECK_DATA = "select  count(*) from estimates_dtl,AGENCY_TARIFF_CALC p where estimates_dtl.voyage_code=p.voyage and COSTTYPE='Agency Cost' "
			+ " and estimates_dtl.port_sequence=p.PORT_SEQUENCE::int  and p.port=estimates_dtl.port " + " and p.voyage=? and p.PORT_SEQUENCE=? and p.port=?";

	public static String CHECK_DATA_JV_NULL = "select  count(*) from estimates_dtl,AGENCY_TARIFF_CALC p where estimates_dtl.voyage_code=p.voyage and COSTTYPE='Agency Cost' "
			+ " and estimates_dtl.port_sequence=p.PORT_SEQUENCE::int  and p.port=estimates_dtl.port " + " and p.voyage=? and p.PORT_SEQUENCE=? and p.port=? and null_or_empty(journal_no)=true";

	public static String UPDATE_ESTIMATE = "update estimates_dtl set CHARGES=?,DEBIT=?,CREDIT=? where VOYAGE_CODE=? and PORT_SEQUENCE=? and port=? and costtype='Agency Cost' and journal_no is null ";
	public static String GET_VOYAGE_EST_ID = "select ESTIMATE_CODE from  estimates where voyage_code=?";

	public static String GET_ESTIMATES_DTL = "select  ed.Acct_Head_Code as accountHeadCode,ed.Acct_Head_Code_cr as crAccountHeadCode, Costtype AS costType,charges as bcAmount,narration as otherRemarks,PORT_SEQUENCE||'-'||port as port,pod_SEQUENCE||'-'||pod as  pod, "
			+ " JOURNAL_NO journalNo,sl_no as slNo  from estimates_dtl ed where estimatecode=? and costtype='Agency Cost' and voyage_code =? and port=? and port_sequence=?";

	public static final String GET_VESSEL_OPTR = "select sector_code as sectorcode,sector_name as sectorname,"
			+ " to_char(sch_end_date,'yyyy-mm-dd')::date-to_char(sch_start_date::date,'yyyy-mm-dd')::date expectedrvdays, "
			+ " activity_name as activity,vessel_optr as vesseloperator,vn.acct_head_code as vesselopeatoracctcode,location as companylocation,company_code as CompanyCode, "
			+ " case when flag='T' then 'Third Party' when flag = 'J' then 'Chartered - JV' when flag = 'O' then 'Owned - Chartered out'  when flag = 'C' then 'Chartered - MARSALINER'  when flag = 'S' then 'Owned - MARSALINER' when flag = 'R' then 'Owners Trading' when flag = 'U' then 'Owners - ThirdParty' else '' END  as vesselOwner "
			+ " from vessel_master ves join voyage v on ves.vessel_code=v.vessel_id " + " left join sector_master s on  s.sector_code=v.sector_id "
			+ " left join activity_master a on v.activity_code=a.activity_code " + " left join company_master m on m.company_code=s.sec_company_code "
			+ " left join vendor_master vn on v.vessel_optr =vn.vendor_short_name where v.voyage_id = ?";

	public static final String UPDATE_ESTIMATES_HDR_STATUS = "update estimates set status='PA' where ESTIMATE_CODE=?";

	public static final String GET_SL_NO_ESTIMATES = "select coalesce(max(sl_no),0) as sl_no from estimates_dtl where estimatecode=?";

	public static String INSERT_EMIRATES_DATA = "insert into estimates(ESTIMATE_CODE,VESSEL_CODE,voyage_code,SECTOR_CODE, "
			+ " EXPECTED_DAYS,ACTUAL_DAYS,CURRENCY,ENTRY_DT,REMARKS,CREATED_BY,CREATED_ON,COMPANY_CODE,STATUS,port,exchange_rate) "
			+ " select distinct ? as estimate_code,v.vessel_id,v.voyage_id,sector_code as sectorcode, to_char(sch_end_date,'yyyy-mm-dd')::date-to_char(sch_start_date::date,'yyyy-mm-dd')::date "
			+ " expectedrvdays, coalesce(round(total_no_voy_days),0) as actual_voy_days,'USD' as currency,now(),v.voyage_id || ' Actual Days: ' ||  round(total_no_voy_days)  as remarks,? as created_by,now(),m.company_code as companylocation , "
			+ " 'PA' as status,p.port,1 as ex_rate from  vessel_master ves join voyage v on ves.vessel_code=v.vessel_id "
			+ " inner join AGENCY_TARIFF_CALC p on v.voyage_id=p.voyage " + " left join view_statement_vsl_particulars va on va.voyage_id=v.voyage_id "
			+ " left join sector_master s on  s.sector_code=v.sector_id " + " left join activity_master a on v.activity_code=a.activity_code "
			+ " left join company_master m on m.company_code=s.sec_company_code " + " left join vendor_master vn on v.vessel_optr =vn.vendor_short_name where "
			+ " p.voyage=? and p.PORT_SEQUENCE=? and p.port=?";

	public static String INSERT_EMIRATES_DETAIL = "insert into estimates_dtl( ESTIMATECODE,COSTTYPE,CHARGES,DEBIT,CREDIT,NARRATION,ACCT_HEAD_CODE,SL_NO,port,ACCT_HEAD_CODE_CR,VOYAGE_CODE,PORT_SEQUENCE,SUB_ACCOUNT_CODE ) "
			+ " select distinct ? as estimate_code,'Agency Cost' as costtype, coalesce(p.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , "
			+ " coalesce(p.total,0)+coalesce(b.total,0) as AGENCY_CHARGES , coalesce(p.total,0)+coalesce(b.total,0) as AGENCY_CHARGES ,? as narration,'50010002' as debit,? as sl_no,p.port,'20050001' as credit,p.voyage,p.PORT_SEQUENCE::int,null "
			+ " from  vessel_master ves join voyage v on ves.vessel_code=v.vessel_id "
			+ " left join AGENCY_TARIFF_CALC p on v.voyage_id=p.voyage "
			+ " left join agency_tariff_calc b on p.voyage = b.next_voy and p.port=b.next_port and p.port_sequence=b.next_seq "
			+ " where   p.voyage=?  and p.PORT_SEQUENCE=? and p.port=?";

	public static String GET_VESSEL_OWNER = "select case when flag='T' then 'Third Party' when flag = 'J' then 'Chartered - JV' when flag = 'O' "
			+ " then 'Owned - Chartered out'  when flag = 'C' then 'Chartered - MARSALINER'  when flag = 'S' then 'Owned - MARSALINER' "
			+ " when flag = 'R' then 'Owners Trading' when flag = 'U' then 'Owners - ThirdParty' else '' END  as vesselOwner "
			+ " from voyage v join vessel_master vm on vm.VESSEL_CODE=v.VESSEL_ID where  v.voyage_id= ?";

	public static String checkEstCountCharterhire = "select count(*)  as cnt from estimates a join estimates_dtl d on estimate_code= estimatecode where d.costtype='Charter Hire Cost' and  a.voyage_code =? and nullif(journal_no,'') is not null";

	public static String getEstAmtCharterhire = "select sum(debit) as debit,journal_no as journal_no from estimates_dtl   where  costtype='Charter Hire Cost' and   voyage_code =?  and nullif(journal_no,'') is not null group by journal_no";

	public static String checkEstCountBunkerFOCost =  "select count(*)  as cnt from estimates a join estimates_dtl d on estimate_code= estimatecode where d.costtype='Bunker FO Cost' and  a.voyage_code =? and nullif(journal_no,'') is not null";

	public static String getEstAmtBunkerFOCost = "select sum(debit) as debit,journal_no as journal_no  from estimates_dtl   where  costtype='Bunker FO Cost' and   voyage_code =?  and nullif(journal_no,'') is not null group by journal_no";

	public static String checkEstCountBunkerGOCost="select count(*)  as cnt from estimates a join estimates_dtl d on estimate_code= estimatecode where d.costtype='Bunker GO Cost' and  a.voyage_code =? and nullif(journal_no,'') is not null";

	public static String getEstAmtBunkerGOCost = "select sum(debit) as debit,journal_no as journal_no from estimates_dtl   where  costtype='Bunker GO Cost' and   voyage_code =?  and nullif(journal_no,'') is not null group by journal_no";

	public static String checkEstCountPort = " select count(*)  as cnt from estimates a join estimates_dtl d on estimate_code= estimatecode where d.costtype='Port Cost' and  a.voyage_code =? and d.port=? and port_sequence::text=?  and nullif(journal_no,'') is not null ";

	public static String getEstAmtPort = " select sum(debit) as debit,journal_no as journal_no from estimates_dtl   where  costtype='Port Cost' and   voyage_code =? and  port=? and port_sequence::text=? and nullif(journal_no,'') is not null  group by journal_no ";

	public static final String GET_PORT_AGF = " select  distinct from_port_id,port_sequence ,v.voyage_id as voyage_id, vessel_optr,Activity_code,sector_id,company_wise as company, third_party from voyage_port vp,voyage v  where v.voyage_id= ? and v.voyage_id=vp.voyage_id and vp.is_next_voyage = 'N' and case when sector_id = 'IG-1' then from_port_id <> 'NSFT' else true end ORDER BY port_sequence ";
	
	public static final String GET_PORT_AGF_PORTWISE = "select  distinct from_port_id,port_sequence ,v.voyage_id as voyage_id, vessel_optr,Activity_code,sector_id,company_wise as company, third_party from voyage_port vp,voyage v  where v.voyage_id= ? and vp.from_port_id = ? and vp.port_sequence = ? and v.voyage_id=vp.voyage_id and vp.is_next_voyage = 'N' ORDER BY port_sequence";

	public static final String GET_COUNT = " select count(*) as count from agency_tariff_calc where voyage=? ";
	
	public static final String CheckAEKLFCount = " select count(*) as count from agency_tariff_calc where voyage=? and port = 'AEKLF' ";
	
	public static final String GET_CheckPortCount = " select count(*) as count from agency_tariff  where port =? and active='Y' ";

	public static final String GET_BOX_IMPORT_KWSWK = " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN from loading_summary   where approved_by is not null and    voyage_id= ? and pod=? and POD_SEQ=? and mlo not in ('C00277','C00592')  AND SLOT_CODE='BA1000' ";

	public static final String GET_BOX_EXPORT_KWSWK = "select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN from loading_summary  where approved_by is not null and voyage_id= ? and pol=? and port_sequence=? and mlo not in ('C00277','C00592') AND SLOT_CODE='BA1000' ";

	public static final String GET_BOX_IMPORT = " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' ";

	public static final String GET_BOX_EXPORT = "select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN from loading_summary  where approved_by is not null and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' ";

	public static final String GET_BOX_IMPORT_WITH_ROB = " select sum(MTY) as MTY,sum(LADEN) as LADEN from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'   "
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN  "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'   ) t ";

	public static final String GET_BOX_EXPORT_WITH_ROB = "select sum(MTY) as MTY,sum(LADEN) as LADEN from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000'  "
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN  "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' ) t ";

	public static final String GET_BOX_IMPORT_KWSWK_WITH_ROB = " select sum(MTY) as MTY,sum(LADEN) as LADEN from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'   and mlo not in ('C00277','C00592')  "
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN  "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'   and mlo not in ('C00277','C00592') ) t ";

	public static final String GET_BOX_EXPORT_KWSWK_WITH_ROB = "select sum(MTY) as MTY,sum(LADEN) as LADEN from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000'  and mlo not in ('C00277','C00592')"
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN  "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'   and mlo not in ('C00277','C00592')  ) t ";

	public static final String GET_BOX_IMPORT_KWSWK_WITH_ROB_Sing = " select sum(MTY) as MTY,sum(LADEN) as LADEN from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and subslot='BA1000' and mlo not in ('C00277','C00592')  "
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN  "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and subslot='BA1000' and mlo not in ('C00277','C00592') ) t ";

	public static final String GET_BOX_EXPORT_KWSWK_WITH_ROB_Sing = "select sum(MTY) as MTY,sum(LADEN) as LADEN from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and subslot='BA1000' and mlo not in ('C00277','C00592')"
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN  "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and subslot='BA1000' and mlo not in ('C00277','C00592')  ) t ";

	public static final String GET_BOX_IMPORT_WITH_ROB_Sing = " select sum(MTY) as MTY,sum(LADEN) as LADEN from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and subslot='BA1000' "
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN  "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and subslot='BA1000' ) t ";

	public static final String GET_BOX_EXPORT_WITH_ROB_Sing = "select sum(MTY) as MTY,sum(LADEN) as LADEN from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and subslot='BA1000' "
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN  "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and subslot='BA1000') t ";

	public static final String GET_BOX_IMPORT_SING = " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'  and subslot='BA1000' ";

	public static final String GET_BOX_EXPORT_SING = "select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000'  and subslot='BA1000'  ";

	public static final String GET_BOX_IMPORT_KWSWK_Sing = " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=? and mlo not in ('C00277','C00592')  AND SLOT_CODE='BA1000'  and subslot='BA1000'";

	public static final String GET_BOX_EXPORT_KWSWK_Sing = "select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN from loading_summary  where voyage_id= ? and pol=? and port_sequence=? and mlo not in ('C00277','C00592') AND SLOT_CODE='BA1000'  and subslot='BA1000' ";

	public static final String GET_RATE_SSF = "	select name_of_agent as agent , currency_code, COALESCE(transhipment_currency_code,'') transhipment_currency_code, COALESCE(NULLIF(port,''),'-')  as port, COALESCE(NULLIF(VESSEL_ATTEN_FEES_SSF,''),'0')  :: double precision   as husbandary_fees, COALESCE(NULLIF(SUPERVISION_FEES_SSF,''),'0')  :: double precision   as supervision_fees, COALESCE(NULLIF(GST_SSF,''),'0')  :: double precision   as gst, COALESCE(NULLIF(DARDANELLES_IN_SSF,''),'0')  :: double precision   as dardanellesIn,  COALESCE(NULLIF(DARDANELLES_OUT_SSF,''),'0')  :: double precision   as dardanellesOut,  COALESCE(NULLIF(COMMUNICATIONS_DARDANELLES_IN_SSF,''),'0')  :: double precision   as communicationsDardanellesIn,   COALESCE(NULLIF(COMMUNICATIONS_DARDANELLES_OUT_SSF,''),'0')  :: double precision   as communicationsDardanellesOut, COALESCE(NULLIF(INFORMATION_SERVICE_FEES_SSF,''),'0')  :: double precision as information_service_fees, COALESCE(NULLIF(BERTHING_FACILITATE_FEES_SSF,''),'0')  :: double precision as berthing_facilitate_fees, COALESCE(NULLIF(ADMINISTRATIVE_FEE_SSF,''),'0')  :: double precision as administrativeFee, COALESCE(NULLIF(IMPORT_EMPTY_SSF,''),'0')  :: double precision as mtyImports, "
			+ "  COALESCE(NULLIF(EXPORT_EMPTY_SSF,''),'0')  :: double precision  as mtyExport, COALESCE(NULLIF(IMPORT_LADEN_SSF,''),'0')  :: double precision  as ladenImport, COALESCE(NULLIF(EXPORT_LADEN_SSF,''),'0')  :: double precision  as ladenExport ,  "
			+ " COALESCE(NULLIF(EXPORT_LADEN_TWENTY,''),'0')  :: double precision  as ladenExportTwenty, "  
			+ " COALESCE(NULLIF(EXPORT_LADEN_FOURTY,''),'0')  :: double precision  as ladenExportFourty, "  
			+ " COALESCE(NULLIF(EXPORT_EMPTY_TWENTY,''),'0')  :: double precision  as mtyExportTwenty, " 
			+ " COALESCE(NULLIF(EXPORT_EMPTY_FOURTY,''),'0')  :: double precision  as mtyExportFourty, "  
			+ " COALESCE(NULLIF(IMPORT_LADEN_TWENTY,''),'0')  :: double precision  as ladenImportTwenty, "  
			+ " COALESCE(NULLIF(IMPORT_LADEN_FOURTY,''),'0')  :: double precision  as ladenImportFourty, "  
			+ " COALESCE(NULLIF(IMPORT_EMPTY_TWENTY,''),'0')  :: double precision  as mtyImportTwenty, " 
			+ " COALESCE(NULLIF(IMPORT_EMPTY_FOURTY,''),'0')  :: double precision  as mtyImportFourty, "
			+ " COALESCE(NULLIF(AGENCY_CONVEYANCE_SSF,''),'0')  :: double precision   conveyance_fee,  COALESCE(NULLIF(AGENCY_COMMUNICATION_SSF,''),'0')  :: double precision   as communicationFee, COALESCE(NULLIF(TRANSPORTATION_SUNDRIES_SSF,''),'0')  :: double precision   as transportationSundriesFee, COALESCE(NULLIF(STAMP_DUTY_POST_STAMPS_SSF,''),'0')  :: double precision   as stampDutyPostStamps, COALESCE(NULLIF(LUMP_SUM_AMT,''),'0') :: double precision    as lumpSum, "
			+ " COALESCE(NULLIF(others_ssf,''),'0')  :: double precision  as others_ssf, "
			+ " COALESCE(NULLIF(SLOT_KILL_IMPORT_SSF,''),'0')::double precision as slotKillImport, "
			+ " COALESCE(NULLIF(SLOT_KILL_EXPORT_SSF,''),'0')::double precision as slotKillExport, COALESCE(NULLIF(CORRESPONDENCE_SSF,''),'0'):: double precision as correspondence, COALESCE(NULLIF(CUSTOMS_CLEARANCE_SSF,''),'0'):: double precision as customsClearance, COALESCE(NULLIF(CAR_HIRE_SSF,''),'0'):: double precision as carHire from  AGENCY_tariff   where port= ?  and active='Y' "
			+ "  and  to_date(?,'dd/mm/yyyy')  >=to_date(to_char(effective_from,'dd/mm/yyyy'),'dd/mm/yyyy') and"
			+ "   to_date(?,'dd/mm/yyyy')  <=to_date(to_char(effective_to,'dd/mm/yyyy'),'dd/mm/yyyy')   ";
	
	public static final String GET_RATE_SSF_TRANSHIPMENT = "	select name_of_agent as agent , currency_code, COALESCE(transhipment_currency_code,'') transhipment_currency_code, COALESCE(NULLIF(port,''),'-')  as port, COALESCE(NULLIF(VESSEL_ATTEN_FEES_SSF,''),'0')  :: double precision   as husbandary_fees, COALESCE(NULLIF(SUPERVISION_FEES_SSF,''),'0')  :: double precision   as supervision_fees, COALESCE(NULLIF(GST_SSF,''),'0')  :: double precision   as gst, COALESCE(NULLIF(DARDANELLES_IN_SSF,''),'0')  :: double precision   as dardanellesIn,  COALESCE(NULLIF(DARDANELLES_OUT_SSF,''),'0')  :: double precision   as dardanellesOut,  COALESCE(NULLIF(COMMUNICATIONS_DARDANELLES_IN_SSF,''),'0')  :: double precision   as communicationsDardanellesIn,   COALESCE(NULLIF(COMMUNICATIONS_DARDANELLES_OUT_SSF,''),'0')  :: double precision   as communicationsDardanellesOut, COALESCE(NULLIF(INFORMATION_SERVICE_FEES_SSF,''),'0')  :: double precision as information_service_fees, COALESCE(NULLIF(BERTHING_FACILITATE_FEES_SSF,''),'0')  :: double precision as berthing_facilitate_fees, COALESCE(NULLIF(ADMINISTRATIVE_FEE_SSF,''),'0')  :: double precision as administrativeFee, COALESCE(NULLIF(TB_IMPORT_EMPTY_SSF,''),'0')  :: double precision as mtyImports, "
			+ "  COALESCE(NULLIF(TB_EXPORT_EMPTY_SSF,''),'0')  :: double precision  as mtyExport, COALESCE(NULLIF(TB_IMPORT_LADEN_SSF,''),'0')  :: double precision  as ladenImport, COALESCE(NULLIF(TB_EXPORT_LADEN_SSF,''),'0')  :: double precision  as ladenExport ,  "
			+ " COALESCE(NULLIF(TRANS_EXPORT_LADEN_TWENTY,''),'0')  :: double precision  as transLadenExportTwenty, " 
			+ " COALESCE(NULLIF(TRANS_EXPORT_LADEN_FOURTY,''),'0')  :: double precision  as transLadenExportFourty, " 
			+ " COALESCE(NULLIF(TRANS_EXPORT_EMPTY_TWENTY,''),'0')  :: double precision  as transMtyExportTwenty, " 
			+ " COALESCE(NULLIF(TRANS_EXPORT_EMPTY_FOURTY,''),'0')  :: double precision  as transMtyExportFourty, " 
			+ " COALESCE(NULLIF(TRANS_IMPORT_LADEN_TWENTY,''),'0')  :: double precision  as transLadenImportTwenty, " 
			+ " COALESCE(NULLIF(TRANS_IMPORT_LADEN_FOURTY,''),'0')  :: double precision  as transLadenImportFourty, " 
			+ " COALESCE(NULLIF(TRANS_IMPORT_EMPTY_TWENTY,''),'0')  :: double precision  as transMtyImportTwenty, " 
			+ " COALESCE(NULLIF(TRANS_IMPORT_EMPTY_FOURTY,''),'0')  :: double precision  as transMtyImportFourty, "
			+ " COALESCE(NULLIF(AGENCY_CONVEYANCE_SSF,''),'0')  :: double precision   conveyance_fee,  COALESCE(NULLIF(AGENCY_COMMUNICATION_SSF,''),'0')  :: double precision   as communicationFee, COALESCE(NULLIF(TRANSPORTATION_SUNDRIES_SSF,''),'0')  :: double precision   as transportationSundriesFee, COALESCE(NULLIF(STAMP_DUTY_POST_STAMPS_SSF,''),'0')  :: double precision   as stampDutyPostStamps, COALESCE(NULLIF(LUMP_SUM_AMT,''),'0') :: double precision    as lumpSum, COALESCE(NULLIF(CORRESPONDENCE_SSF,''),'0')::double precision as correspondence, COALESCE(NULLIF(CUSTOMS_CLEARANCE_SSF,''),'0'):: double precision as customsClearance, COALESCE(NULLIF(CAR_HIRE_SSF,''),'0'):: double precision as carHire, "
			+ " COALESCE(NULLIF(others_ssf,''),'0')  :: double precision  as others_ssf  from  AGENCY_tariff   where port= ?  and active='Y' "
			+ "  and  to_date(?,'dd/mm/yyyy')  >=to_date(to_char(effective_from,'dd/mm/yyyy'),'dd/mm/yyyy') and"
			+ "   to_date(?,'dd/mm/yyyy')  <=to_date(to_char(effective_to,'dd/mm/yyyy'),'dd/mm/yyyy')   ";


	public static final String GET_RATE_NON_SSF = "	select name_of_agent as agent , currency_code, COALESCE(transhipment_currency_code,'') transhipment_currency_code, COALESCE(NULLIF(port,''),'-')  as port, COALESCE(NULLIF(VESSEL_ATTEN_FEES_non_SSF,''),'0')  :: double precision   as husbandary_fees, COALESCE(NULLIF(SUPERVISION_FEES_NON_SSF,''),'0')  :: double precision  as supervision_fees, COALESCE(NULLIF(GST_NON_SSF,''),'0')  :: double precision  as gst, COALESCE(NULLIF(DARDANELLES_IN_NON_SSF,''),'0')  :: double precision  as dardanellesIn, COALESCE(NULLIF(DARDANELLES_OUT_NON_SSF,''),'0')  :: double precision  as dardanellesOut, COALESCE(NULLIF(COMMUNICATIONS_DARDANELLES_IN_NON_SSF,''),'0')  :: double precision  as communicationsDardanellesIn, COALESCE(NULLIF(COMMUNICATIONS_DARDANELLES_OUT_NON_SSF,''),'0')  :: double precision  as communicationsdardanellesOut, COALESCE(NULLIF(INFORMATION_SERVICE_FEES_NON_SSF,''),'0')  :: double precision as information_service_fees, COALESCE(NULLIF(BERTHING_FACILITATE_FEES_NON_SSF,''),'0')  :: double precision as berthing_facilitate_fees, COALESCE(NULLIF(ADMINISTRATIVE_FEE_NON_SSF,''),'0')  :: double precision as administrativeFee, COALESCE(NULLIF(import_empty_non_ssf,''),'0')  :: double precision as mtyImports, "
			+ "  COALESCE(NULLIF(export_empty_non_ssf,''),'0')  :: double precision  as mtyExport, COALESCE(NULLIF(import_laden_non_ssf,''),'0')  :: double precision  as ladenImport, COALESCE(NULLIF(export_laden_non_ssf,''),'0')  :: double precision  as ladenExport ,  "
			+ " COALESCE(NULLIF(EXPORT_LADEN_TWENTY,''),'0')  :: double precision  as ladenExportTwenty, " 
			+ " COALESCE(NULLIF(EXPORT_LADEN_FOURTY,''),'0')  :: double precision  as ladenExportFourty, " 
			+ " COALESCE(NULLIF(EXPORT_EMPTY_TWENTY,''),'0')  :: double precision  as mtyExportTwenty, " 
			+ " COALESCE(NULLIF(EXPORT_EMPTY_FOURTY,''),'0')  :: double precision  as mtyExportFourty, " 
			+ " COALESCE(NULLIF(IMPORT_LADEN_TWENTY,''),'0')  :: double precision  as ladenImportTwenty, " 
			+ " COALESCE(NULLIF(IMPORT_LADEN_FOURTY,''),'0')  :: double precision  as ladenImportFourty, " 
			+ " COALESCE(NULLIF(IMPORT_EMPTY_TWENTY,''),'0')  :: double precision  as mtyImportTwenty, " 
			+ " COALESCE(NULLIF(IMPORT_EMPTY_FOURTY,''),'0')  :: double precision  as mtyImportFourty, "
			+ " COALESCE(NULLIF(AGENCY_CONVEYANCE_non_SSF,''),'0')  :: double precision   conveyance_fee,  COALESCE(NULLIF(AGENCY_COMMUNICATION_non_SSF,''),'0')  :: double precision   as communicationFee, COALESCE(NULLIF(TRANSPORTATION_SUNDRIES_NON_SSF,''),'0')  :: double precision   as transportationSundriesFee, COALESCE(NULLIF(STAMP_DUTY_POST_STAMPS_NON_SSF,''),'0')  :: double precision   as stampDutyPostStamps, COALESCE(NULLIF(LUMP_SUM_AMT,''),'0') :: double precision    as lumpSum, "
			+ " COALESCE(NULLIF(others_non_ssf,''),'0')  :: double precision  as others_ssf, "
			+ " COALESCE(NULLIF(SLOT_KILL_IMPORT_SSF,''),'0')::double precision as slotKillImport, "
			+ " COALESCE(NULLIF(SLOT_KILL_EXPORT_SSF,''),'0')::double precision as slotKillExport, COALESCE(NULLIF(CORRESPONDENCE_NON_SSF,''),'0')::double precision as correspondence, COALESCE(NULLIF(CUSTOMS_CLEARANCE_NON_SSF,''),'0'):: double precision as customsClearance, COALESCE(NULLIF(CAR_HIRE_NON_SSF,''),'0'):: double precision as carHire from  AGENCY_tariff   where port= ?  and active='Y' "
			+ "  and  to_date(?,'dd/mm/yyyy')  >=to_date(to_char(effective_from,'dd/mm/yyyy'),'dd/mm/yyyy') and"
			+ "   to_date(?,'dd/mm/yyyy')  <=to_date(to_char(effective_to,'dd/mm/yyyy'),'dd/mm/yyyy')   ";
	
	public static final String GET_RATE_NON_SSF_TRANSHIPMENT = "	select name_of_agent as agent , currency_code, COALESCE(transhipment_currency_code,'') transhipment_currency_code, COALESCE(NULLIF(port,''),'-')  as port, COALESCE(NULLIF(VESSEL_ATTEN_FEES_non_SSF,''),'0')  :: double precision   as husbandary_fees, COALESCE(NULLIF(SUPERVISION_FEES_NON_SSF,''),'0')  :: double precision   as supervision_fees,  COALESCE(NULLIF(GST_NON_SSF,''),'0')  :: double precision   as gst, COALESCE(NULLIF(DARDANELLES_IN_NON_SSF,''),'0')  :: double precision  as dardanellesIn, COALESCE(NULLIF(DARDANELLES_OUT_NON_SSF,''),'0')  :: double precision  as dardanellesOut, COALESCE(NULLIF(COMMUNICATIONS_DARDANELLES_IN_NON_SSF,''),'0')  :: double precision  as communicationsDardanellesIn, COALESCE(NULLIF(COMMUNICATIONS_DARDANELLES_OUT_NON_SSF,''),'0')  :: double precision  as communicationsdardanellesOut, COALESCE(NULLIF(INFORMATION_SERVICE_FEES_NON_SSF,''),'0')  :: double precision as information_service_fees, COALESCE(NULLIF(BERTHING_FACILITATE_FEES_NON_SSF,''),'0')  :: double precision as berthing_facilitate_fees, COALESCE(NULLIF(ADMINISTRATIVE_FEE_NON_SSF,''),'0')  :: double precision as administrativeFee, COALESCE(NULLIF(tb_import_empty_non_ssf,''),'0')  :: double precision as mtyImports, "
			+ "  COALESCE(NULLIF(tb_export_empty_non_ssf,''),'0')  :: double precision  as mtyExport, COALESCE(NULLIF(tb_import_laden_non_ssf,''),'0')  :: double precision  as ladenImport, COALESCE(NULLIF(tb_export_laden_non_ssf,''),'0')  :: double precision  as ladenExport ,  "
			+ " COALESCE(NULLIF(TRANS_EXPORT_LADEN_TWENTY,''),'0')  :: double precision  as transLadenExportTwenty, " 
			+ " COALESCE(NULLIF(TRANS_EXPORT_LADEN_FOURTY,''),'0')  :: double precision  as transLadenExportFourty, " 
			+ " COALESCE(NULLIF(TRANS_EXPORT_EMPTY_TWENTY,''),'0')  :: double precision  as transMtyExportTwenty, " 
			+ " COALESCE(NULLIF(TRANS_EXPORT_EMPTY_FOURTY,''),'0')  :: double precision  as transMtyExportFourty, " 
			+ " COALESCE(NULLIF(TRANS_IMPORT_LADEN_TWENTY,''),'0')  :: double precision  as transLadenImportTwenty, " 
			+ " COALESCE(NULLIF(TRANS_IMPORT_LADEN_FOURTY,''),'0')  :: double precision  as transLadenImportFourty, " 
			+ " COALESCE(NULLIF(TRANS_IMPORT_EMPTY_TWENTY,''),'0')  :: double precision  as transMtyImportTwenty," 
			+ " COALESCE(NULLIF(TRANS_IMPORT_EMPTY_FOURTY,''),'0')  :: double precision  as transMtyImportFourty, "
			+ " COALESCE(NULLIF(AGENCY_CONVEYANCE_non_SSF,''),'0')  :: double precision   conveyance_fee,  COALESCE(NULLIF(AGENCY_COMMUNICATION_non_SSF,''),'0')  :: double precision   as communicationFee, COALESCE(NULLIF(TRANSPORTATION_SUNDRIES_NON_SSF,''),'0')  :: double precision   as transportationSundriesFee, COALESCE(NULLIF(STAMP_DUTY_POST_STAMPS_NON_SSF,''),'0')  :: double precision   as stampDutyPostStamps, COALESCE(NULLIF(LUMP_SUM_AMT,''),'0') :: double precision    as lumpSum, COALESCE(NULLIF(CORRESPONDENCE_NON_SSF,''),'0')::double precision as correspondence, COALESCE(NULLIF(CUSTOMS_CLEARANCE_NON_SSF,''),'0'):: double precision as customsClearance, COALESCE(NULLIF(CAR_HIRE_NON_SSF,''),'0'):: double precision as carHire, "
			+ " COALESCE(NULLIF(others_non_ssf,''),'0')  :: double precision  as others_ssf  from  AGENCY_tariff   where port= ?  and active='Y' "
			+ "  and  to_date(?,'dd/mm/yyyy')  >=to_date(to_char(effective_from,'dd/mm/yyyy'),'dd/mm/yyyy') and"
			+ "   to_date(?,'dd/mm/yyyy')  <=to_date(to_char(effective_to,'dd/mm/yyyy'),'dd/mm/yyyy')   ";

	public static final String insertAgencyTariffHdr = "  insert into Agency_tariff_calc"
			+ "(vessel,voyage,port,port_sequence,voyage_party,mty_imports_rate,mty_exports_rate,laden_imports_rate,"
			+ "laden_exports_rate,mty_import_twenty_rate,mty_import_fourty_rate,mty_export_twenty_rate,mty_export_fourty_rate,laden_import_twenty_rate,laden_import_fourty_rate,laden_export_twenty_rate,laden_export_fourty_rate,mty_imports,mty_exports,glabva_mty_exports,laden_imports,laden_exports,glabva_laden_exports,husbandary_fee,supervision_fees,gst,dardanelles_in,dardanelles_out,communications_dardanelles_in,communications_dardanelles_out,communication,transportation_sundries_fee,stamp_duty_post_stamps, information_service_fees,berthing_facilitate_fees,administrative_fee,conyeyance,courier,other,"
			+ "total_mty_imports,total_mty_exports,total_glabva_mty_exports,total_laden_imports,total_laden_exports,total_glabva_laden_exports,total,service_tax, lumpsum,"
			+ "laden_export20_rate,laden_export40_rate , mty_import20,mty_import40,mty_export20,"
			+ " mty_export40,glabva_mty_export20,glabva_mty_export40,laden_import20,laden_import40,laden_export20,laden_export40,glabva_laden_export20,glabva_laden_export40,"
			+ "export_laden_basics_payment,import_laden_basics_payment,"
			+ "export_empty_basics_payment ,import_empty_basics_payment,exg_rate,trans_exg_rate,currency_code,trans_currency_code,information_service_fees_rate,CntaoContainerCount,slot_kill_imports_rate,slot_kill_imports,total_slot_kill_imports,slot_kill_exports_rate,slot_kill_exports,total_slot_kill_exports,correspondence,customs_clearance,car_hire) "
			+ "	values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? ,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";
	
	public static final String updateAgencyTariffHdr = "update Agency_tariff_calc set ts_mty_imports_rate=?,ts_mty_exports_rate=?,ts_laden_imports_rate=?, "
			+ "			ts_laden_exports_rate=?,trans_mty_import_twenty_rate=?,trans_mty_import_fourty_rate=?,trans_mty_export_twenty_rate=?,trans_mty_export_fourty_rate=?,trans_laden_import_twenty_rate=?,trans_laden_import_fourty_rate=?,trans_laden_export_twenty_rate=?,trans_laden_export_fourty_rate=?,ts_mty_imports=?,ts_mty_exports=?,ts_laden_imports=?,ts_laden_exports=?,	ts_total_mty_imports=?,ts_total_mty_exports=?,ts_total_laden_imports=?,ts_total_laden_exports=?,ts_export_laden_basics_payment=?, "
			+ "			ts_import_laden_basics_payment=?,ts_import_empty_basics_payment=?,ts_export_empty_basics_payment=?, "
			+ "			ts_laden_export20_rate=?,ts_laden_export40_rate=? , ts_mty_import20=?,ts_mty_import40=?,ts_mty_export20=?, "
			+ "		    ts_mty_export40=?,ts_laden_import20=?,ts_laden_import40=?,ts_laden_export20=?,ts_laden_export40=?,gst=gst+?,total=total+?,service_tax=service_tax+? "
			+ "            where voyage=? and port=? and port_sequence=?";

	public static final String insertAgencyTariffHdrSpcl = "  insert into agency_tariff_spcl_calc"
			+ "(vessel,voyage,port,port_sequence,voyage_party,mty_imports_rate,mty_exports_rate,laden_imports_rate,"
			+ "laden_exports_rate,mty_imports,mty_exports,laden_imports,laden_exports,husbandary_fee,communication,conyeyance,courier,other,"
			+ "total_mty_imports,total_mty_exports,total_laden_imports,total_laden_exports,"
			+ " spcl_mty_imports_rate, spcl_mty_exports_rate, spcl_laden_imports_rate, spcl_laden_exports_rate, spcl_mty_imports, spcl_mty_exports, "
			+ "spcl_laden_imports, spcl_laden_exports,  spcl_total_mty_imports, spcl_total_mty_exports, spcl_total_laden_imports, spcl_total_laden_exports,"
			+ " spl_mty_import20,spl_mty_import40,spl_mty_export20,"
			+ " spl_mty_export40,spl_laden_import20,spl_laden_import40,spl_laden_export20,spl_laden_export40, "
			+ "exclude_customers ,exclude_slot ,slot  ,subslot ,"
			+ "total,service_tax  ) " + "	values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? ) ";
	
	public static final String updateAgencyTariffHdrSpcl = "update agency_tariff_spcl_calc set ts_mty_imports_rate=?,ts_mty_exports_rate=?,ts_laden_imports_rate=?,ts_laden_exports_rate=?,ts_mty_imports=?,ts_mty_exports=?,\\r\\n\"\r\n"
			+ "			+ \"ts_laden_imports=?,ts_laden_exports=?,ts_total_mty_imports=?, \"\r\n"
			+ "			+ \"ts_total_mty_exports=?, ts_total_laden_imports=?,ts_total_laden_exports=? where voyage=? and port=? and port_sequence=?";

	
	public static final String sgetPreviousVoy = "select pre_voyage from voyage where voyage_id= ? ";

	public static final String getVoyDetails = "select voyage_id,from_port_id,port_sequence from voyage_port where voyage_id= ?  and  from_port_id=? and is_next_voyage='Y' ";

	public static final String updateROB = " update agency_tariff_calc set next_voy=?, next_port=?, next_seq=?  where voyage=? and port=? and port_sequence =?  ";

	public static final String check_KWSAA_KWSWK = " select (select count(*) as KWSWK_COUNT from voyage_port  where voyage_id= ?  and  from_port_id in ('KWSWK')), (select count(*) as KWSAA_COUNT from voyage_port  where voyage_id= ?  and  from_port_id in ('KWSAA')) ";

	public static final String check_MYPKL_MYPKG = " select count(*) as cnt from voyage_port where (voyage_id,from_port_id,port_sequence::int) in "+ 
" (select voyage_id,(select from_port_id from voyage_port v where v.voyage_id=p.voyage_id and v.port_sequence::int=p.port_sequence::int-1),port_sequence::int-1 "+ 
" from voyage_port p where voyage_id=? and from_port_id=? and port_sequence::text=?) and from_port_id='MYPKL' " ;
			
			//" select count(*) as cnt from voyage_port where (voyage_id,from_port_id,port_sequence::int) in (select voyage_id,'MYPKL'::text,port_sequence::int-1 from voyage_port where voyage_id=? and from_port_id=? and port_sequence::text=?) ";

	public static final String check_AEKLF = " select distinct voyage_id,pol,sailing_dt from loading_summary where  voyage_id in "
			+ " (select voyage_id from voyage where third_party='S') and (select * from get_week_no(sailing_dt::date))::int =? and pol='IQUQC' and to_char(sailing_dt, 'YYYY')::int=? and to_char(sailing_dt, 'mm')::int=? order by sailing_dt ";
			
	public static final String check_Week = " select * from ( "+
			" select ROW_NUMBER () OVER (order by voyage_id) AS RowNum, voyage_id,pol,sailing_dt from ("+
		" select distinct voyage_id,pol,sailing_dt from loading_summary where  voyage_id in "+
 " 	 (select voyage_id from voyage where third_party='S') and (select * from get_week_no(sailing_dt::date))::int =? and pol=? and to_char(sailing_dt, 'YYYY')::int=? "+
 " and to_char(sailing_dt, 'mm')::int=? order by sailing_dt asc ) t )t1 where RowNum in (1,3)		";
	
	public static final String check_Week_new = " select * from ( "+
			" select ROW_NUMBER () OVER (order by sailing_dt) AS RowNum, voyage_id,pol,sailing_dt from ("+
		" select distinct voyage_id,pol,sailing_dt from loading_summary where  voyage_id in "+
 " 	 (select voyage_id from voyage where third_party='S') and (select * from get_week_no(sailing_dt::date))::int =? and pol=? and to_char(sailing_dt, 'YYYY')::int=? "+
 " and to_char(sailing_dt, 'mm')::int=? order by sailing_dt asc ) t )t1 where RowNum in (1,3)		";
			
			/*" select distinct voyage_id,pol,sailing_dt from loading_summary where  voyage_id in "
			+ " (select voyage_id from voyage where third_party='S') and (select * from get_week_no(sailing_dt::date))::int =? and pol=? and to_char(sailing_dt, 'YYYY')::int=? and to_char(sailing_dt, 'mm')::int=? order by sailing_dt limit 1";
				*/
			//" select count(*) as cnt from voyage_port where from_port_id='AEKLF' and is_next_voyage='N' and voyage_id = ?" ;
	
	public static final String CHECK_INDIA_PORT = " select count(*) as cnt from ( "+
     " select  *  from country_master where country_id in (select country_id from port_master where port_code not in ('ADANI','IMICT','INHZA','INCOK','INTUT','INPAV','INKRI','INIXY','INCCU','INHAL','BMCT','NSFT') and port_code= ?) and country_name='INDIA' "+
" union "+
" select *  from country_master where country_id in (select country_id from port_master where port_code= ?  and port_code='BDCGP') "+
" ) t" ;
	
	public static final String CHECK_UAE_PORT = " select count(*) as cnt from port_master where country_id='C0001' and port_code= ? ";
			//" select count(*) as cnt from country_master where country_id in (select country_id from port_master where port_code= ? ) and country_name='INDIA' ";

	public static final String getTermsOfCalc = "with a as( select case when (select count(*)  from loading_summary where voyage_id=? and pol=? and port_sequence::int=?::int)>0 then "
			+ "                          (select sailing_dt  from loading_summary where voyage_id=? and pol=? and port_sequence::int=?::int limit 1) "
			+ "                          else "
			+ "                          (select sailing_dt  from loading_summary where    voyage_id=? and pod=? and pod_seq::int=?::int limit 1 ) "
			+ "			 end as sailing_dt) "
			+ "			select import_empty_basics_payment,import_laden_basics_payment,export_empty_basics_payment,export_laden_basics_payment,slot_kill_import_basics_payment,slot_kill_export_basics_payment "
			+ "			from agency_tariff where port=? and active='Y' and case when (select sailing_dt::date from a ) is null then now()::date "
			+ "			 between effective_from::date and effective_to::date else (select sailing_dt::date from a ) between effective_from::date and effective_to::date end";
	
	public static final String getTermsOfCalcTranshipment = "with a as( select case when (select count(*)  from loading_summary where voyage_id=? and pol=? and port_sequence::int=?::int)>0 then "
			+ "                          (select sailing_dt  from loading_summary where voyage_id=? and pol=? and port_sequence::int=?::int limit 1) "
			+ "                          else "
			+ "                          (select sailing_dt  from loading_summary where    voyage_id=? and pod=? and pod_seq::int=?::int limit 1 ) "
			+ "			 end as sailing_dt) "
			+ "			select tb_import_empty_basics_payment,tb_import_laden_basics_payment,tb_export_empty_basics_payment,tb_export_laden_basics_payment "
			+ "			from agency_tariff where port=? and active='Y' and case when (select sailing_dt::date from a ) is null then now()::date "
			+ "			 between effective_from::date and effective_to::date else (select sailing_dt::date from a ) between effective_from::date and effective_to::date end";

	public static final String GET_BOX_IMPORT_Mty_KWSWK_WITH_ROB_teus = " select sum(MTY) as MTY,sum(MTY20) as MTY20 ,sum(MTY40) as MTY40  from (  "
			+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
			+ "  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)    "
			+ "  union all    "
			+ "  select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id   "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t   ";

	public static final String GET_BOX_IMPORT_Laden_KWSWK_WITH_ROB_teus = " select  sum(LADEN) as LADEN , sum(LADENIMP20) as LADENIMP20,sum(LADENIMP40) as LADENIMP40 from (  "
			+ "   select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,"
			+ "    COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,"
			+ "   COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40) ,'0') as  LADENIMP40 "
			+ "   from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  "
			+ "   union all   "
			+ "   select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,			  "
			+ "   COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,"
			+ "   COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40) ,'0') as  LADENIMP40 "
			+ "  from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id  "
			+ " 	  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t  ";

	public static final String GET_BOX_export_Mty_KWSWK_WITH_ROB_teus_mty = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
			+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40    "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)"
			+ "  union all  "
			+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40    "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";

	public static final String GET_BOX_export_Laden_KWSWK_WITH_ROB_teus_laden = 
			"select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
					+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,"
					+ " COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
					+ " COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
					+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
					+ "  union all  "
					+ "  select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN, "
					+ " COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
					+ " COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
					+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
					+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";

	public static final String GET_BOX_IMPORT_KWSWK_WITH_ROB_box_mty = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40  from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  = ?)   "
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(M20),'0') as MTY20,   COALESCE(sum(M40+M45),'0') as MTY40   "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ) t ";

	public static final String GET_BOX_IMPORT_KWSWK_WITH_ROB_box_laden = " select  sum(LADEN) as LADEN , sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,"
			+ " COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,	 "
			+ " COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  "
			+ "  union all  "
			+ "  select COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN  ,"
			+ "  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,	"
			+ " COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40"
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";

	
	public static final String GET_BOX_EXPORT_KWSWK_WITH_ROB_box_mty = "select sum(MTY) as MTY ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40 "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)"
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";

	public static final String GET_BOX_EXPORT_KWSWK_WITH_ROB_box_laden = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,"
			+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
			+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40 "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)"
			+ "  union all  "
			+ "  select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,		"
			+ "	COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
			+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ) t ";

	public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus = " select sum(MTY) as MTY  ,sum(MTY20) as MTY20, sum(MTY40) as MTY40  from ( "
			+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  "
			+ "  union all  "
			+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ) t ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_reg = " select sum(MTY) as MTY  ,sum(MTY20) as MTY20, sum(MTY40) as MTY40  from ( "
			+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  "
			+ "  union all  "
			+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ) t ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_ts = " select sum(MTY) as MTY  ,sum(MTY20) as MTY20, sum(MTY40) as MTY40  from ( "
			+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  "
			+ "  union all  "
			+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ) t ";
	
	
	public static final String GET_BOX_IMPORT_JOAQJ_WITH_ROB_mty_teus = " select sum(MTY) as MTY  ,sum(MTY20) as MTY20, sum(MTY40) as MTY40  from ( "
			+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO')  "
			+ "  union all  "
			+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO') ) t ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_subslot_C01349 = " select sum(MTY) as MTY  ,sum(MTY20) as MTY20, sum(MTY40) as MTY40  from ( "
			+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  and subslot not in (?) "
			+ "  union all  "
			+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and subslot not in (?) ) t ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_mty_box = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40 from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_reg = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40 from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_ts = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40 from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";
	
	public static final String GET_BOX_IMPORT_JOAQJ_WITH_ROB_mty_box = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40 from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO') "
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO')  ) t ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_subslot_C01349 = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40 from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and subslot not in (?)"
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and subslot not in (?) ) t ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus = " select sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
			+ " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  "
			+ "  union all  "
			+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_reg = " select sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
			+ " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  "
			+ "  union all  "
			+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_ts = " select sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
			+ " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  "
			+ "  union all  "
			+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";
	
	public static final String GET_BOX_IMPORT_JOAQJ_WITH_ROB_laden_teus = " select sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
			+ " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO')  "
			+ "  union all  "
			+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO')  ) t ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_subslot_C01349 = " select sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
			+ " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)   and subslot not in (?) "
			+ "  union all  "
			+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and subslot not in (?)) t ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_laden_box = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  "
			+ "  union all  "
			+ "  select COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_reg = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  "
			+ "  union all  "
			+ "  select COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";
	
	
	public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_ts = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  "
			+ "  union all  "
			+ "  select COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";
	
	
	public static final String GET_BOX_IMPORT_JOAQJ_WITH_ROB_laden_box = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO')  "
			+ "  union all  "
			+ "  select COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO')  ) t ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_subslot_C01349 = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)   and subslot not in (?)  "
			+ "  union all  "
			+ "  select COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and subslot not in (?)) t ";

	public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus = "select sum(MTY) as MTY  ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
			+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40 "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ) t ";
	
	public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_reg = "select sum(MTY) as MTY  ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
			+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40 "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ) t ";
	
	public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_ts = "select sum(MTY) as MTY  ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
			+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40 "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ) t ";
	
	public static final String GET_BOX_EXPORT_JOAQJ_WITH_ROB_mty_teus = "select sum(MTY) as MTY  ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
			+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO') "
			+ "  union all  "
			+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40 "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO') ) t ";

	public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_subslot_C01349 = "select sum(MTY) as MTY  ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
			+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and subslot not in (?)"
			+ "  union all  "
			+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40 "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and subslot not in (?) ) t ";
	
	public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
			+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,	"
			+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,	"
			+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";
	
	public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_reg = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
			+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,	"
			+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,	"
			+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";
	
	public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_ts = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
			+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,	"
			+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,	"
			+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";
	
	public static final String GET_BOX_EXPORT_JOAQJ_WITH_ROB_laden_teus = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
			+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,	"
			+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO') "
			+ "  union all  "
			+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,	"
			+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO') ) t ";
	
	
	public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_subslot_C01349 = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
			+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,	"
			+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and subslot not in (?) "
			+ "  union all  "
			+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,	"
			+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and subslot not in (?)) t ";

	public static final String GET_BOX_EXPORT_WITH_ROB_mty_box = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";
	
	public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_reg = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";
	
	public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_ts = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";
	
	public static final String GET_BOX_EXPORT_JOAQJ_WITH_ROB_mty_box = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO') "
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO') ) t ";

	public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_subslot_C01349 = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and subslot not in (?)"
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and subslot not in (?)) t ";
	
	public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_subslot_C01349 = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,	"
			+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
			+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and subslot not in (?) "
			+ "  union all  "
			+ "  select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,"
			+ "			COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
			+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and subslot not in (?)) t ";
	
	public static final String GET_BOX_EXPORT_WITH_ROB_laden_box = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,	"
			+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
			+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,"
			+ "			COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
			+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";
	
	public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_reg = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,	"
			+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
			+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,"
			+ "			COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
			+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";
	
	public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_ts = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,	"
			+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
			+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,"
			+ "			COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
			+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";
	
	
	public static final String GET_BOX_EXPORT_JOAQJ_WITH_ROB_laden_box = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,	"
			+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
			+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO') "
			+ "  union all  "
			+ "  select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,"
			+ "			COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
			+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO') ) t ";

	
	public static final String GET_BOX_IMPORT_KWSWK_box_mty = " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";

	public static final String GET_BOX_IMPORT_KWSWK_box_laden = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

	public static final String GET_BOX_IMPORT_KWSWK_teus_mty = " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

	public static final String GET_BOX_IMPORT_KWSWK_teus_laden = " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN , COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?    AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

	public static final String GET_BOX_EXPORT_KWSWK_box_mty = "select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20 ,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";

	public static final String GET_BOX_EXPORT_KWSWK_box_laden = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN , COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40 from loading_summary  where voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

	public static final String GET_BOX_EXPORT_KWSWK_teus_mty = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20 ,COALESCE(sum(M40+M45),'0') as MTYE40 from loading_summary  where voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";

	public static final String GET_BOX_EXPORT_KWSWK_teus_laden = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";
	
	public static final String GET_BOX_IMPORT_box_mty = " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";
	
	public static final String GET_BOX_IMPORT_box_mty_reg = " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";
	
	public static final String GET_BOX_IMPORT_box_mty_ts = " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";
	
	public static final String GET_BOX_JOAQJ_IMPORT_box_mty = " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO')";

	public static final String GET_BOX_IMPORT_box_mty_subslot_C01349 = " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and subslot not in (?)";

	public static final String GET_BOX_IMPORT_box_laden = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";
	
	public static final String GET_BOX_IMPORT_box_laden_reg = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";
	
	public static final String GET_BOX_IMPORT_box_laden_ts = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";
	
	public static final String GET_BOX_JOAQJ_IMPORT_box_laden = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO')";


	public static final String GET_BOX_IMPORT_box_laden_subslot_C01349 = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and subslot not in (?)";

	public static final String GET_BOX_IMPORT_teus_mty = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY , COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";
	
	public static final String GET_BOX_IMPORT_teus_mty_reg = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY , COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";
	
	public static final String GET_BOX_IMPORT_teus_mty_ts = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY , COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";
	
	public static final String GET_BOX_JOAQJ_IMPORT_teus_mty = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY , COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO') ";


	public static final String GET_BOX_IMPORT_teus_mty_subslot_C01349 = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY , COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and subslot not in (?) ";

	public static final String GET_BOX_IMPORT_teus_laden = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";
	
	public static final String GET_BOX_IMPORT_teus_laden_reg = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";
	
	public static final String GET_BOX_IMPORT_teus_laden_ts = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";
	
	public static final String GET_BOX_JOAQJ_IMPORT_teus_laden = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO') ";


	public static final String GET_BOX_IMPORT_teus_laden_subslot_C01349 = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and subslot not in (?) ";

	public static final String GET_BOX_EXPORT_box_mty  = "select COALESCE(sum(M20+M40+M45),'0') as MTY   ,COALESCE(sum(M20),'0') as MTYE20 ,"
			+ " COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";
	
	public static final String GET_BOX_EXPORT_box_mty_reg  = "select COALESCE(sum(M20+M40+M45),'0') as MTY   ,COALESCE(sum(M20),'0') as MTYE20 ,"
			+ " COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where (flag::int=0 or (flag::int=1 and pod=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";
	
	public static final String GET_BOX_EXPORT_box_mty_ts  = "select COALESCE(sum(M20+M40+M45),'0') as MTY   ,COALESCE(sum(M20),'0') as MTYE20 ,"
			+ " COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where (flag::int>1 or (flag::int=1 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";
	
	public static final String GET_BOX_JOAQJ_EXPORT_box_mty  = "select COALESCE(sum(M20+M40+M45),'0') as MTY   ,COALESCE(sum(M20),'0') as MTYE20 ,"
			+ " COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO') ";

	public static final String GET_BOX_EXPORT_box_mty_subslot_C01349  = "select COALESCE(sum(M20+M40+M45),'0') as MTY   ,COALESCE(sum(M20),'0') as MTYE20 ,"
			+ " COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and subslot not in (?) ";

	public static final String GET_BOX_EXPORT_box_laden = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40 from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";
	
	public static final String GET_BOX_EXPORT_box_laden_reg = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40 from loading_summary  where (flag::int=0 or (flag::int=1 and pod=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";
	
	public static final String GET_BOX_EXPORT_box_laden_ts = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40 from loading_summary  where (flag::int>1 or (flag::int=1 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";
	
	public static final String GET_BOX_JOAQJ_EXPORT_box_laden = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40 from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO')";


	public static final String GET_BOX_EXPORT_box_laden_subslot_C01349 = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40 from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and subslot not in (?)";

	public static final String GET_BOX_EXPORT_teus_mty = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,"
			+ "COALESCE(sum(M20),'0') as MTYE20 ,COALESCE(sum(M40+M45),'0') as MTYE40 from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";
	
	public static final String GET_BOX_EXPORT_teus_mty_reg = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,"
			+ "COALESCE(sum(M20),'0') as MTYE20 ,COALESCE(sum(M40+M45),'0') as MTYE40 from loading_summary  where (flag::int=0 or (flag::int=1 and pod=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";
	
	public static final String GET_BOX_EXPORT_teus_mty_ts = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,"
			+ "COALESCE(sum(M20),'0') as MTYE20 ,COALESCE(sum(M40+M45),'0') as MTYE40 from loading_summary  where (flag::int>1 or (flag::int=1 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";
	
	public static final String GET_BOX_JOAQJ_EXPORT_teus_mty = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,"
			+ "COALESCE(sum(M20),'0') as MTYE20 ,COALESCE(sum(M40+M45),'0') as MTYE40 from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO') ";

	public static final String GET_BOX_EXPORT_teus_mty_subslot_C01349 = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,"
			+ "COALESCE(sum(M20),'0') as MTYE20 ,COALESCE(sum(M40+M45),'0') as MTYE40 from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and subslot not in (?) ";

	public static final String GET_BOX_EXPORT_teus_laden = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";
	
	public static final String GET_BOX_EXPORT_teus_laden_reg = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  from loading_summary  where (flag::int=0 or (flag::int=1 and pod=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";
	
	public static final String GET_BOX_EXPORT_teus_laden_ts = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  from loading_summary  where (flag::int>1 or (flag::int=1 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";

	public static final String GET_BOX_JOAQJ_EXPORT_teus_laden = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO') ";

	public static final String GET_BOX_EXPORT_teus_laden_subslot_C01349 = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and subslot not in (?) ";
	
	//// with out slot  & sub slot 
	public static final String GET_BOX_IMPORT_box_mty_without_slot = " select COALESCE(sum(M20+M40+M45),'0') as MTY  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

	public static final String GET_BOX_IMPORT_box_laden_without_slot = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

	public static final String GET_BOX_IMPORT_teus_mty_without_slot = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";

	public static final String GET_BOX_IMPORT_teus_laden_without_slot = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";

	public static final String GET_BOX_EXPORT_box_mty_without_slot  = "select COALESCE(sum(M20+M40+M45),'0') as MTY  from loading_summary  where voyage_id= ? and pol=? and port_sequence=?   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";

	public static final String GET_BOX_EXPORT_box_laden_without_slot = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN from loading_summary  where voyage_id= ? and pol=? and port_sequence=?   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

	public static final String GET_BOX_EXPORT_teus_mty_without_slot = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY from loading_summary  where voyage_id= ? and pol=? and port_sequence=?   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";

	public static final String GET_BOX_EXPORT_teus_laden_without_slot = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN from loading_summary  where voyage_id= ? and pol=? and port_sequence=?  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";

	public static final String GET_BOX_EXPORT_box_laden_China = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADEN_20 ,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADEN_40,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";
	
	
	public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_without_slot = " select sum(MTY) as MTY,sum(MTY20) as MTY20, sum(MTY40) as MTY40  from ( "
			+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  "
			+ "  union all  "
			+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ) t ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_without_slot = " select sum(MTY) as MTY,sum(MTY20) as MTY20, sum(MTY40) as MTY40  from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?     and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_without_slot = " select sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
			+ " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?     and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  "
			+ "  union all  "
			+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_without_slot = " select  sum(LADEN) as LADEN from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?    and mlo not in (select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  "
			+ "  union all  "
			+ "  select COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN  "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";

	public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_without_slot = "select sum(MTY) as MTY, sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40 from ( "
			+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40 "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40"
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')     and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ) t ";

	public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_without_slot = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
			+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN , "
			+ "			COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
			+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "

			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?     and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN, "
			+ "			COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
			+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "

			+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";

	public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_without_slot = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40 "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40 "
			+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')  and mlo not in (select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";

	
	public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_without_slot = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN , "
			+ "			COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
			+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "

			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN , "
			+ "			COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
			+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "

			+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";

	//////
	///////// _sing
	
	public static final String GET_BOX_IMPORT_Mty_KWSWK_WITH_ROB_teus_sing = " select sum(MTY) as MTY,sum(MTY20) as MTY20, sum(MTY40) as MTY40 from (  "
			+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
			+ "  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE in ('BA1000') and approved_by is not null and subslot in ('BA1000','C00925') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)    ) t   ";
	
	public static final String GET_BOX_IMPORT_Mty_KWSWK_WITH_ROB_teus_sing_reg = " select sum(MTY) as MTY,sum(MTY20) as MTY20, sum(MTY40) as MTY40 from (  "
			+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
			+ "  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE in ('BA1000') and approved_by is not null and subslot in ('BA1000','C00925') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)    ) t   ";

	public static final String GET_BOX_IMPORT_Laden_KWSWK_WITH_ROB_teus_sing = " select  sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from (  "
			+ "   select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,"
			+ "			COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
			+ "   from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null  AND SLOT_CODE in ('BA1000')  and subslot in ('BA1000','C00925')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)   ) t  ";
	
	public static final String GET_BOX_IMPORT_Laden_KWSWK_WITH_ROB_teus_sing_reg = " select  sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from (  "
			+ "   select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,"
			+ "			COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
			+ "   from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null  AND SLOT_CODE in ('BA1000')  and subslot in ('BA1000','C00925')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)   ) t  ";

	public static final String GET_BOX_export_Mty_KWSWK_WITH_ROB_teus_mty_sing = "select sum(MTY) as MTY ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40 from ( "
			+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40    "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and subslot in ('BA1000','C00925') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";
	
	public static final String GET_BOX_export_Mty_KWSWK_WITH_ROB_teus_mty_sing_reg = "select sum(MTY) as MTY ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40 from ( "
			+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40    "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and subslot in ('BA1000','C00925') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";

	public static final String GET_BOX_export_Laden_KWSWK_WITH_ROB_teus_laden_sing = 
			"select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
					+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,"
					+ " COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
					+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and subslot in ('BA1000','C00925') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ) t ";
	
	public static final String GET_BOX_export_Laden_KWSWK_WITH_ROB_teus_laden_sing_reg = 
			"select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
					+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,"
					+ " COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
					+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and subslot in ('BA1000','C00925') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ) t ";


	public static final String GET_BOX_IMPORT_KWSWK_WITH_ROB_box_mty_sing = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE in ('BA1000')  and subslot in ('BA1000','C00925') and approved_by is not null and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)    ) t ";
	
	public static final String GET_BOX_IMPORT_KWSWK_WITH_ROB_box_mty_sing_reg = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE in ('BA1000')  and subslot in ('BA1000','C00925') and approved_by is not null and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)    ) t ";

	public static final String GET_BOX_IMPORT_KWSWK_WITH_ROB_box_laden_sing = " select  sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,	"
			+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null  AND SLOT_CODE in ('BA1000')  and subslot in ('BA1000','C00925')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)    ) t ";
	
	public static final String GET_BOX_IMPORT_KWSWK_WITH_ROB_box_laden_sing_reg = " select  sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,	"
			+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null  AND SLOT_CODE in ('BA1000')  and subslot in ('BA1000','C00925')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)    ) t ";

	
	public static final String GET_BOX_EXPORT_KWSWK_WITH_ROB_box_mty_sing = "select sum(MTY) as MTY  ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40   "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and subslot in ('BA1000','C00925') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ) t ";
	
	public static final String GET_BOX_EXPORT_KWSWK_WITH_ROB_box_mty_sing_reg = "select sum(MTY) as MTY  ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40   "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and subslot in ('BA1000','C00925') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ) t ";

	public static final String GET_BOX_EXPORT_KWSWK_WITH_ROB_box_laden_sing = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,"
			+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000') and subslot in ('BA1000','C00925')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";
	
	public static final String GET_BOX_EXPORT_KWSWK_WITH_ROB_box_laden_sing_reg = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,"
			+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000') and subslot in ('BA1000','C00925')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";

	public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_sing = " select sum(MTY) as MTY,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
			+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')     ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_sing_ts = " select sum(MTY) as MTY,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
			+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')     ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_sing_reg = " select sum(MTY) as MTY,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
			+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')     ";
	
	
	public static final String GET_BOX_IMPORT_JOAQJ_WITH_ROB_mty_teus_sing = " select sum(MTY) as MTY,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
			+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')     ";
	
	public static final String GET_BOX_IMPORT_JOAQJ_WITH_ROB_mty_teus_sing_reg = " select sum(MTY) as MTY,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
			+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')     ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_sing = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=? and approved_by is not null  AND SLOT_CODE in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_sing_ts = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=? and approved_by is not null  AND SLOT_CODE in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_sing_reg = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=? and approved_by is not null  AND SLOT_CODE in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ";
	
	public static final String GET_BOX_IMPORT_JOAQJ_WITH_ROB_mty_box_sing = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=? and approved_by is not null  AND SLOT_CODE in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO')  ";
	
	public static final String GET_BOX_IMPORT_JOAQJ_WITH_ROB_mty_box_sing_reg = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=? and approved_by is not null  AND SLOT_CODE in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO')  ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_sing = "select  sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
			+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,"
			+ " COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')       ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_sing_ts = "select  sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
			+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,"
			+ " COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')       ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_sing_reg = "select  sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
			+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,"
			+ " COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')       ";
	
	public static final String GET_BOX_IMPORT_JOAQJ_WITH_ROB_laden_teus_sing = "select  sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
			+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,"
			+ " COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')       ";
	
	public static final String GET_BOX_IMPORT_JOAQJ_WITH_ROB_laden_teus_sing_reg = "select  sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
			+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,"
			+ " COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')       ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_sing = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')     and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)    ";
	
	
	public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_sing_ts = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')     and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)    ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_sing_reg = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')     and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)    ";
	
	public static final String GET_BOX_IMPORT_JOAQJ_WITH_ROB_laden_box_sing = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')     and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? )  and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO')   ";
	
	public static final String GET_BOX_IMPORT_JOAQJ_WITH_ROB_laden_box_sing_reg = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')     and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? )  and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO')   ";

	public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_sing = "select sum(MTY) as MTY ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
			+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000')     ";
	
	public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_sing_ts = "select sum(MTY) as MTY ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
			+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000')     ";
	
	public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_sing_reg = "select sum(MTY) as MTY ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
			+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000')     ";
	
	public static final String GET_BOX_EXPORT_JOAQJ_WITH_ROB_mty_teus_sing = "select sum(MTY) as MTY ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
			+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000')     ";
	
	public static final String GET_BOX_EXPORT_JOAQJ_WITH_ROB_mty_teus_reg = "select sum(MTY) as MTY ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
			+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000')     ";

	public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_sing = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
			+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2  as LADEN,"
			+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')      ";
	
	public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_sing_ts = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
			+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2  as LADEN,"
			+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')      ";
	
	public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_sing_reg = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
			+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2  as LADEN,"
			+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')      ";
	
	public static final String GET_BOX_EXPORT_JOAQJ_WITH_ROB_laden_teus_sing = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
			+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2  as LADEN,"
			+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')      ";
	
	public static final String GET_BOX_EXPORT_JOAQJ_WITH_ROB_laden_teus_sing_reg = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
			+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2  as LADEN,"
			+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')      ";


	public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_sing = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40   "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)    ";
	
	public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_sing_ts = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40   "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)    ";
	
	
	public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_sing_reg = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40   "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)    ";
	
	public static final String GET_BOX_EXPORT_JOAQJ_WITH_ROB_mty_box_sing = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40   "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO')    ";
	
	public static final String GET_BOX_EXPORT_JOAQJ_WITH_ROB_mty_box_sing_reg = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40   "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO')    ";

	
	public static final String GET_BOX_EXPORT_JOAQJ_WITH_ROB_laden_box_sing = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,"
			+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000')    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO')    ";
	
	public static final String GET_BOX_EXPORT_JOAQJ_WITH_ROB_laden_box_sing_reg = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,"
			+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000')    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO')    ";
	
	public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_sing = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,"
			+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000')    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)    ";
	
	public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_sing_ts = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,"
			+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000')    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)    ";

	public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_sing_reg = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,"
			+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000')    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)    ";
	
	public static final String GET_BOX_IMPORT_KWSWK_box_mty_sing = " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   and approved_by is not null   AND SLOT_CODE in ('BA1000') and subslot in ('BA1000','C00925') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";
	
	public static final String GET_BOX_IMPORT_KWSWK_box_mty_sing_reg = " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   and approved_by is not null   AND SLOT_CODE in ('BA1000') and subslot in ('BA1000','C00925') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";

	public static final String GET_BOX_IMPORT_KWSWK_box_laden_sing = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000')  and subslot in ('BA1000','C00925') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

	public static final String GET_BOX_IMPORT_KWSWK_teus_mty_sing = " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   and approved_by is not null  AND SLOT_CODE in ('BA1000')  and subslot in ('BA1000','C00925') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";
	
	public static final String GET_BOX_IMPORT_KWSWK_teus_mty_sing_reg = " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   and approved_by is not null  AND SLOT_CODE in ('BA1000')  and subslot in ('BA1000','C00925') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

	public static final String GET_BOX_IMPORT_KWSWK_teus_laden_sing = " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000')  and subslot in ('BA1000','C00925') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

	public static final String GET_BOX_EXPORT_KWSWK_box_mty_sing = "select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40   from loading_summary  where voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null   AND SLOT_CODE in ('BA1000')  and subslot in ('BA1000','C00925') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

	public static final String GET_BOX_EXPORT_KWSWK_box_laden_sing = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null  AND SLOT_CODE in ('BA1000') and subslot in ('BA1000','C00925')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";
	
	public static final String GET_BOX_EXPORT_KWSWK_box_laden_sing_reg = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null  AND SLOT_CODE in ('BA1000') and subslot in ('BA1000','C00925')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";


	public static final String GET_BOX_EXPORT_KWSWK_teus_mty_sing = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null   AND SLOT_CODE in ('BA1000') and subslot in ('BA1000','C00925') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";

	public static final String GET_BOX_EXPORT_KWSWK_teus_laden_sing = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40 from loading_summary  where voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null   AND SLOT_CODE in ('BA1000') and subslot in ('BA1000','C00925') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";
	
	public static final String GET_BOX_IMPORT_box_mty_sing = " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE  in ('BA1000')  and approved_by is not null    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";
	
	public static final String GET_BOX_IMPORT_box_mty_sing_ts = " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE  in ('BA1000')  and approved_by is not null    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

	public static final String GET_BOX_IMPORT_box_mty_sing_reg = " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and  approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE  in ('BA1000')  and approved_by is not null    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

	
	public static final String GET_BOX_IMPORT_JOAQJ_box_mty_sing = " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE  in ('BA1000')  and approved_by is not null    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO') ";


	public static final String GET_BOX_IMPORT_box_laden_sing = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE  in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";
	
	public static final String GET_BOX_IMPORT_box_laden_sing_ts = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE  in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

	public static final String GET_BOX_IMPORT_box_laden_sing_reg = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE  in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

	public static final String GET_BOX_IMPORT_JOAQJ_box_laden_sing = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE  in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO') ";


	public static final String GET_BOX_IMPORT_teus_mty_sing = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000')      ";
	
	public static final String GET_BOX_IMPORT_teus_mty_sing_ts = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000')      ";

	
	public static final String GET_BOX_IMPORT_teus_mty_sing_reg = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000')      ";

	
	public static final String GET_BOX_IMPORT_JOAQJ_teus_mty_sing = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000')      ";


	public static final String GET_BOX_IMPORT_teus_laden_sing = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000')       ";
	
	public static final String GET_BOX_IMPORT_teus_laden_sing_ts = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000')       ";
	
	public static final String GET_BOX_IMPORT_teus_laden_sing_reg = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where (flag::int=0 or (flag::int=1 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000')       ";
	
	public static final String GET_BOX_IMPORT_JOAQJ_teus_laden_sing = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000')       ";


	public static final String GET_BOX_EXPORT_box_mty_sing  = "select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";
	
	public static final String GET_BOX_EXPORT_box_mty_sing_ts  = "select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where (flag::int>1 or (flag::int=1 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

	public static final String GET_BOX_EXPORT_box_mty_sing_reg  = "select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where (flag::int=0 or (flag::int=1 and pod=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

	
	public static final String GET_BOX_EXPORT_JOAQJ_box_mty_sing  = "select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO') ";


	public static final String GET_BOX_EXPORT_box_laden_sing = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";
	
	public static final String GET_BOX_EXPORT_box_laden_sing_ts = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   from loading_summary  where (flag::int>1 or (flag::int=1 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";
	
	public static final String GET_BOX_EXPORT_box_laden_sing_reg = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   from loading_summary  where (flag::int=0 or (flag::int=1 and pod=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

	public static final String GET_BOX_EXPORT_JOAQJ_box_laden_sing = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =? ) and  mlo  in (select distinct cust_code from customer_master  where cust_category='CAT_B_MLO') ";


	public static final String GET_BOX_EXPORT_teus_mty_sing = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null    ";
	
	public static final String GET_BOX_EXPORT_teus_mty_sing_ts = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where (flag::int>1 or (flag::int=1 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null    ";
	
	public static final String GET_BOX_EXPORT_teus_mty_sing_reg = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where (flag::int=0 or (flag::int=1 and pod=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null    ";

	
	public static final String GET_BOX_EXPORT_JOAQJ_teus_mty_sing = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null    ";


	public static final String GET_BOX_EXPORT_teus_laden_sing = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null     ";
	
	public static final String GET_BOX_EXPORT_teus_laden_sing_ts = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   from loading_summary  where (flag::int>1 or (flag::int=1 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null     ";
	
	public static final String GET_BOX_EXPORT_teus_laden_sing_reg = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   from loading_summary  where (flag::int=0 or (flag::int=1 and pod=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null     ";

	public static final String GET_BOX_EXPORT_JOAQJ_teus_laden_sing = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null     ";


	public static final String getSailingDate ="select case when (select count(*)  from loading_summary where voyage_id=? and pol=? and port_sequence::int=?::int)>0 then "
			+ "                          (select to_char(sailing_dt,'dd/mm/yyyy')  from loading_summary where voyage_id=? and pol=? and port_sequence::int=?::int limit 1) "
			+ "                          else "
			+ "                          (select to_char(sailing_dt,'dd/mm/yyyy')  from loading_summary where    voyage_id=? and pod=? and pod_seq::int=?::int limit 1 ) "
			+ "			 end as sailing_dt";
	
	public static final String check_EMC_load = " select count(*) as cnt from loading_summary where voyage_id =? and (pol= ? or pod= ?) and  mlo   in ( select customer_code from agency_tariff_spcltariff_cust where port =?)   ";


public static final String GET_IMPORT_teus_mty = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where port =pod) ";

	public static final String GET_IMPORT_teus_laden = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo   in ( select customer_code from agency_tariff_portwise_cust_exclude where port =pod) ";
	public static final String GET_EXPORT_teus_mty = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo   in ( select customer_code from agency_tariff_portwise_cust_exclude where port =pol) ";

	public static final String GET_EXPORT_teus_laden = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo   in ( select customer_code from agency_tariff_portwise_cust_exclude where port =pol) ";

	
	public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_sing_count = " select sum(MTY) as MTY  from ( "
			+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY   "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE in ('BA1000')  and subslot in ('BA1000','C00925') and approved_by is not null   ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_sing_count = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0') as MTY,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE in ('BA1000')   and approved_by is not null   ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_MTY_BOX_SING_COUNT_AQUABA =  "select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40 from ( "
	 + "			  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 "
	 + "			  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' "
	 + "			  and   mlo   in ( select customer_code from agency_tariff_spcltariff_cust inner join  customer_master on customer_code=cust_code where port =pod "
	 + "			  and cust_category='CAT_B_MLO' ) "
	 + "			  union all "
	 + "			  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 "
	 + "			  from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence "
	 + "			  from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
	 + "			  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' "
	 + "			  and   mlo   in ( select customer_code from agency_tariff_spcltariff_cust inner join  customer_master on customer_code=cust_code where port =pod "
	 + "			  and cust_category='CAT_B_MLO' )) t ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_MTY_BOX_SING_COUNT_AQUABA1 =  "select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40 from ( "
			 + "			  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 "
			 + "			  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' "
			 + "			  and   mlo   in ( select customer_code from agency_tariff_spcltariff_cust inner join  customer_master on customer_code=cust_code where port =pod "
			 + "			  and cust_category='CAT_B_MLO' ) and   subslot in ('BA1000','C00925') "
			 + "			  union all "
			 + "			  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 "
			 + "			  from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence "
			 + "			  from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			 + "			  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' "
			 + "			  and   mlo   in ( select customer_code from agency_tariff_spcltariff_cust inner join  customer_master on customer_code=cust_code where port =pod "
			 + "			  and cust_category='CAT_B_MLO' ) and   subslot in ('BA1000','C00925') ) t ";
	
	
	public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_sing_count = "select  sum(LADEN) as LADEN from ( "
			+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE in ('BA1000')  and subslot in ('BA1000','C00925') and approved_by is not null   ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_sing_count =" select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')  as LADENIMP40 "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE in ('BA1000')   and approved_by is not null   ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_LADEN_BOX_SING_COUNT_AQUABA =
	"select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
	+ "			  select COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20, "
	+ "			  COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
	+ "			  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' "
	+ "			  and   mlo   in ( select customer_code from agency_tariff_spcltariff_cust inner join  customer_master on customer_code=cust_code where port =pod "
	+ "			  and cust_category='CAT_B_MLO' ) "
	+ "			  union all "
	+ "			  select COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20, "
	+ "			  COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
	+ "			  from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence "
	+ "			  from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
	+ "			  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' "
	+ "			  and   mlo   in ( select customer_code from agency_tariff_spcltariff_cust inner join  customer_master on customer_code=cust_code where port =pod "
	+ "			  and cust_category='CAT_B_MLO' )) t ";
	
	
	public static final String GET_BOX_IMPORT_WITH_ROB_LADEN_BOX_SING_COUNT_AQUABA1 =
			"select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
			+ "			  select COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20, "
			+ "			  COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
			+ "			  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' "
			+ "			  and   mlo   in ( select customer_code from agency_tariff_spcltariff_cust inner join  customer_master on customer_code=cust_code where port =pod "
			+ "			  and cust_category='CAT_B_MLO' ) and   subslot in ('BA1000','C00925') "
			+ "			  union all "
			+ "			  select COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20, "
			+ "			  COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
			+ "			  from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence "
			+ "			  from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "			  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' "
			+ "			  and   mlo   in ( select customer_code from agency_tariff_spcltariff_cust inner join  customer_master on customer_code=cust_code where port =pod "
			+ "			  and cust_category='CAT_B_MLO' ) and   subslot in ('BA1000','C00925')) t ";
	
		public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_sing_count = "select sum(MTY) as MTY  from ( "
			+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY  "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE in ('BA1000')  and subslot in ('BA1000','C00925') and approved_by is not null   ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_sing_count = " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20, COALESCE(sum(M40+M45),'0') as MTYE40 "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE in ('BA1000')  and approved_by is not null   ";

			
	
	public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_sing_count = "select  sum(LADEN) as LADEN from ( "
			+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2  as LADEN "
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE in ('BA1000')  and subslot in ('BA1000','C00925') and approved_by is not null    ";
	
	public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_sing_count =  " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')  as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40"
			+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE in ('BA1000')  and approved_by is not null    ";
		

	public static final String getCurrentVoyData=  " select distinct voyage_id,sailing_dt,to_char(sailing_dt, 'MM')::int as mm ,to_char(sailing_dt, 'YYYY')::int as yyyy,(select * from get_week_no(sailing_dt::date)) as week from loading_summary where voyage_id =? and pol=? and port_sequence=? limit 1" ;

	public static final String checkmsk=  " select sum(count) as cnt from ( "+
			" select count(*) from loading_summary inner join voyage using(voyage_id) where get_company(mlo)='MSK' and voyage_id=? and pol=? and port_sequence=? "+  
			" and slot_code='BA1000' and vessel_optr='MARSALINER' "+
			" union all "+
			" select count(*) from loading_summary  inner join voyage using(voyage_id) where get_company(mlo)='MSK' and voyage_id=? and pod=? and pod_seq=?  "+
			" and slot_code='BA1000' and vessel_optr='MARSALINER' "+
			" ) t" ;

	public static final String checkcma=  " select sum(count) as cnt from ( "+
			" select count(*) from loading_summary inner join voyage using(voyage_id) where mlo in  ('C00167','C00060') and voyage_id=? and pol=? and port_sequence=? "+  
			" and slot_code='BA1000' and vessel_optr='MARSALINER' "+
			" union all "+
			" select count(*) from loading_summary  inner join voyage using(voyage_id) where mlo in  ('C00167','C00060') and voyage_id=? and pod=? and pod_seq=?  "+
			" and slot_code='BA1000' and vessel_optr='MARSALINER' "+
			" ) t" ;
	
	public static final String getFirstVoyInMnth =" select distinct voyage_id ,sailing_dt,pol from loading_summary where to_char(sailing_dt, 'MM')::int=? and to_char(sailing_dt, 'YYYY')::int=? and pol=? "+
   " and voyage_id in (select voyage_id from voyage where third_party='S') order by sailing_dt asc limit 1" ;

	public static final String check_Zim_load = " select count(*) as cnt from loading_summary where voyage_id =? and (pol= ? or pod= ?) and get_company(mlo)='ZIM' ";
	
	public static final String checkEstCount = " select count(*)  as cnt from estimates a join estimates_dtl d on estimate_code= estimatecode where d.costtype='Agency Cost' and  a.voyage_code =? and d.port=? and port_sequence::text=?  and nullif(journal_no,'') is not null ";

	public static final String getEstAmt=" select sum(journal_debit) as debit from journalvoucher_dtl where  journal_account_head='50010002' and journal_no like '%JVPR%' and journal_voyage=? and port=? and port_sequence::text=?  ";

	public static final String getVoyages = " select distinct voyage_id from loading_summary where   voyage_id in ( select voyage_id from voyage where company_wise='C0003') and sailing_dt>=to_date('01/11/2017','dd/mm/yyyy') and sailing_dt<=to_date('31/12/2017','dd/mm/yyyy') order by voyage_id " ;
	
	public static final String checkEstCountTHC = " select count(*)  as cnt from estimates a join estimates_dtl d on estimate_code= estimatecode where d.costtype='THC Cost' and  a.voyage_code =? and d.port=? and port_sequence::text=?  and nullif(journal_no,'') is not null ";
	
	public static final String getEstAmtTHC =" select sum(debit) as debit,journal_no as journal_no from estimates_dtl   where  costtype='THC Cost' and   voyage_code =? and  port=? and port_sequence::text=? and nullif(journal_no,'') is not null group by journal_no ";

	public static final String getEstAmtCurrentTHC =" select port, voyage_id,coalesce(sum(cost),0) as cost,trim(port_sequence) port_sequence, sum(total_weight) total_weight,max(General_mertic) General_mertic, "+
			" max(mh40) mh40,   max(dh40) dh40, max(rh40) rh40, max(di20) di20 , max(di40) di40, max(mi20) mi20, max(mi40) mi40, max(m20) m20, max(m40) m40,  "+
			" max(m45) m45, max(d20) d20, max(d40) d40, max(d45) d45, max(r20)  r20, max(r40) r40, max(oog20) oog20,   max(oog40) oog40, max(ri20) ri20, max(ri40) ri40 ,  "+
			" max(imco20) imco20, max(imco40) imco40, max(lcmh40) lcmh40, max(lcdh40) lcdh40, max(lcrh40) lcrh40, max(lcdi20) lcdi20 , max(lcdi40) lcdi40,  "+
			" max(lcmi20) lcmi20, max(lcmi40) lcmi40, max(lcm20) lcm20, max(lcm40) lcm40, max(lcm45) lcm45, max(lcd20) lcd20, max(lcd40) lcd40, max(lcd45) lcd45,  "+
			" max(lcr20)  lcr20, max(lcr40) lcr40, max(lcoog20) lcoog20,  max(lcoog40) lcoog40, max(lcri20) lcri20, max(lcri40) lcri40 ,  max(lcimco20) lcimco20, "+
			" max(lcimco40) lcimco40,   sum(lmh40) lmh40, sum(ldh40) ldh40,  sum(lrh40) lrh40,  sum( ldi20) ldi20 ,  sum(ldi40) ldi40, sum(lmi20) lmi20,  "+
			" sum(lmi40) lmi40, sum( lm20) lm20,  sum(lm40) lm40,  sum(lm45) lm45,  sum(ld20) ld20,  sum(ld40) ld40,  sum(ld45) ld45, sum(lr20)  lr20,  "+
			" sum(lr40) lr40, sum(loog20) loog20, sum(loog40) loog40,  sum(lri20) lri20,  sum(lri40) lri40 ,  sum(limco20) limco20,  sum(limco40) limco40,max(STEVEDORE) STEVEDORE, "+
			" sum(STEVEDOREcost) STEVEDOREcost,sum(noofcontainer) noofcontainer,coalesce(sum(loogi20),0) loogi20,coalesce(sum(loogi40),0) loogi40,coalesce(max(oogi20),0) oogi20, "+
			" coalesce(max(oogi40),0) oogi40,coalesce(max(lcoogi20),0) lcoogi20, coalesce(max(lcoogi40),0) lcoogi40,coalesce(max(exchangerate),1) exchangerate,  "+
			" max(import_mh40) import_mh40,max(import_dh40) import_dh40,  max(import_rh40) import_rh40,  max(import_di20) import_di20, "+
			" max(import_di40) import_di40,max(import_mi20) import_mi20,  max(import_mi40) import_mi40,  max(import_m20) import_m20,  max(import_m40) import_m40, "+
			" max(import_m45) import_m45,  max(import_d20) import_d20,  max(import_d40) import_d40,  max(import_d45) import_d45,  max(import_r20) import_r20,  "+
			" max(import_r40) import_r40, max(import_oog20) import_oog20, max(import_oog40) import_oog40,  max(import_ri20) import_ri20,  max(import_ri40) import_ri40,  "+
			" max(import_imco20) import_imco20, max(import_imco40) import_imco40, max(import_oogi20)import_oogi20, max(import_oogi40) import_oogi40,  "+
			" max(export_mh40) export_mh40,  max(export_dh40) export_dh40,  max(export_rh40) export_rh40,  max(export_di20) export_di20, max(export_di40) export_di40,   "+
			" max(export_mi20) export_mi20,  max(export_mi40) export_mi40,  max(export_m20) export_m20,  max(export_m40) export_m40, max(export_m45) export_m45,   "+
			" max(export_d20) export_d20,  max(export_d40) export_d40,  max(export_d45) export_d45,  max(export_r20) export_r20,  max(export_r40) export_r40,  "+
			" max(export_oog20) export_oog20, max(export_oog40) export_oog40,  max(export_ri20) export_ri20,  max(export_ri40) export_ri40,   max(export_imco20) export_imco20,  "+
			" max(export_imco40) export_imco40, max(export_oogi20)export_oogi20, max(export_oogi40) export_oogi40  "+
			" from cal_thc_cost(?,?,?)   group by port, voyage_id, port_sequence" ;
	
		public static final String getvslSectorDet= " select vessel_id,sector_id,company_wise from voyage where voyage_id= ? ";
		
		public static final String GET_FLS_PORT_PAIR="select distinct * from (select distinct port_sequence||'-'||pol as pol_with_seq,pod_seq||'-'||pod as pod_with_seq,pol,pod,port_sequence,pod_seq from loading_summary where voyage_id=? and pol= ?   and port_sequence=? "
				+ " and loading_id not in (select loading_id from loading_summary where flag::int<=1 and pod  in (select port_code from port_master where country_id='C0017') and pol  in (select port_code from port_master where country_id='C0017') and fpod  in (select port_code from port_master where country_id='C0017') and voyage_id in (select voyage_id from voyage where sector_id ='IWCS') ))ls order by port_sequence,pod_seq";
		
		public static final String checkEstCountSlot = " select count(*)  as cnt from estimates a join estimates_dtl d on estimate_code= estimatecode where d.costtype='Slot Cost' and  a.voyage_code =? and d.port=? and port_sequence::text=? and d.pod=? and d.pod_sequence::text= ? and nullif(journal_no,'') is not null ";

		public static final String getEstAmtSlot =" select sum(debit) as debit,journal_no as journal_no from estimates_dtl   where  costtype='Slot Cost' and   voyage_code =? and  port=? and port_sequence::text=? and  pod=? and  pod_sequence::text= ?  and nullif(journal_no,'') is not null group by journal_no ";

	

		public static final String getTariffId ="with a as( select case when (select count(*)  from loading_summary where voyage_id=? and pol=? and port_sequence::int=?::int)>0 then "
				+ "                          (select sailing_dt  from loading_summary where voyage_id=? and pol=? and port_sequence::int=?::int limit 1) "
				+ "                          else "
				+ "                          (select sailing_dt  from loading_summary where    voyage_id=? and pod=? and pod_seq::int=?::int limit 1 ) "
				+ "			 end as sailing_dt "
				+ "				 ) "
				+ "				 select agency_tariff_id::text as  agency_tariff_id,case when (select sailing_dt::date from a)>='2021-08-01'::date then 'true' else 'false' end as SailingDate_01_08_2021 from agency_tariff where port=? and active='Y' and "
				+ "				 case when (select sailing_dt::date from a ) is null then now()::date between effective_from::date and effective_to::date "
				+ "				  else (select sailing_dt::date from a ) between effective_from::date and effective_to::date end";
				

		public static final String GET_LS_COUNT = "select count(*) from loading_summary where pol = ?";
		
		
		public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_Iraq = " select sum(MTY) as MTY,sum(MTY20) as MTY20, sum(MTY40) as MTY40  from ( "
				+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and subslot not in ('C01225') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  "
				+ "  union all  "
				+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 "
				+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'  and subslot not in ('C01225')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ) t ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_Iraq = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40  from ( "
				+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'  and subslot not in ('C01225') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
				+ "  union all  "
				+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
				+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'  and subslot not in ('C01225') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_Iraq = " select sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
				+ " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,			"
				+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,"
				+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'  and subslot not in ('C01225') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  "
				+ "  union all  "
				+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,	"
				+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,"
				+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
				+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'  and subslot not in ('C01225') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_Iraq = " select  sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
				+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,"
				+ "			COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,"
				+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'  and subslot not in ('C01225') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  "
				+ "  union all  "
				+ "  select COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN , "
				+ "			COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,"
				+ " COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
				+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'  and subslot not in ('C01225') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";

		public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_Iraq = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
				+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40   "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000'  and subslot not in ('C01225') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
				+ "  union all  "
				+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40 "
				+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'  and subslot not in ('C01225') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ) t ";

		public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_Iraq = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
				+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,"
				+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000'  and subslot not in ('C01225') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
				+ "  union all  "
				+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,		"
				+ "	COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
				+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'  and subslot not in ('C01225') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";

		public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_Iraq = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
				+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000'  and subslot not in ('C01225') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
				+ "  union all  "
				+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
				+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'  and subslot not in ('C01225') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";

		
		public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_Iraq = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
				+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,"
				+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
				+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000'  and subslot not in ('C01225') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
				+ "  union all  "
				+ "  select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,"
				+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
				+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
				+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'  and subslot not in ('C01225') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";

		
		public static final String GET_BOX_IMPORT_box_mty_Iraq = " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'  and subslot not in ('C01225')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

		public static final String GET_BOX_IMPORT_box_laden_Iraq = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  AND SLOT_CODE='BA1000'  and subslot not in ('C01225')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

		public static final String GET_BOX_IMPORT_teus_mty_Iraq = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY , COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  AND SLOT_CODE='BA1000'  and subslot not in ('C01225')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";

		public static final String GET_BOX_IMPORT_teus_laden_Iraq = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'  and subslot not in ('C01225')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";

		public static final String GET_BOX_EXPORT_box_mty_Iraq  = "select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTYE20 ,COALESCE(sum(M40+M45),'0') as MTYE40 from loading_summary  where voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000'  and subslot not in ('C01225') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";

		public static final String GET_BOX_EXPORT_box_laden_Iraq = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=?  AND SLOT_CODE='BA1000'  and subslot not in ('C01225')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

		public static final String GET_BOX_EXPORT_teus_mty_Iraq = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY , COALESCE(sum(M20),'0') as MTYE20 ,COALESCE(sum(M40),'0') as MTYE40 from loading_summary  where voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000'  and subslot not in ('C01225') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";

		public static final String GET_BOX_EXPORT_teus_laden_Iraq = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=?  AND SLOT_CODE='BA1000'  and subslot not in ('C01225') and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";

		public static final String check_SAJED_RSGT_NCT_SCT = " select from_port_id,port_sequence  as RSGT_COUNT from voyage_port  where voyage_id= ?  and  from_port_id in ('SAJED','SARGT','NCT','SASCT') ";

		public static final String GET_PORT_ISO = "select  get_port_iso(?)";
		
		public static final String GET_Vessel_ID = "select vessel_code from vessel_master where vessel_name=? ";

		public static final String GET_IGNORE_SERVICETAX_COUNT = "select count(*) from ignore_service_tax where voyage = ? and port = ?";

		public static final String GET_BOX_GLABVA_EXPORT_box_mty = "with t as ( "
				+ " "
				+ " select 0 as MTY   ,0 as MTYE20 , "
				+ "			 0 as MTYE40, COALESCE(sum(M20+M40+M45),'0') as MTYGLABVA, COALESCE(sum(M20),'0') as MTYEGLABVA20, COALESCE(sum(M40+M45),'0') as MTYEGLABVA40 "
				+ "			   from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo = 'C02115' "
				+ "union all "
				+ " "
				+ "select COALESCE(sum(M20+M40+M45),'0') as MTY, COALESCE(sum(M20),'0') as  MTYE20, COALESCE(sum(M40+M45),'0') as MTYE40, 0 as MTYGLABVA   ,0 as MTYEGLABVA20 , "
				+ "			 0 as MTYEGLABVA40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo not in ('C02115')) "
				+ "  "
				+ "select sum(MTY) MTY, sum(MTYE20) MTYE20, sum(MTYE40) MTYE40, sum(MTYGLABVA) MTYGLABVA, sum(MTYEGLABVA20) MTYEGLABVA20, sum(MTYEGLABVA40) MTYEGLABVA40 from t";

		public static final String GET_BOX_GLABVA_EXPORT_teus_mty = "with t as ( "
				+ " "
				+ " "
				+ "select 0  as MTY  , "
				+ "			0 as MTYE20 ,0 as MTYE40, COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTYGLABVA, COALESCE(sum(M20),'0') as MTYEGLABVA20, COALESCE(sum(M40+M45),'0') as MTYEGLABVA40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo = 'C02115' "
				+ " "
				+ "			union all "
				+ " "
				+ "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY, COALESCE(sum(M20),'0') as  MTYE20, COALESCE(sum(M40+M45),'0') as MTYE40, 0  as MTYGLABVA  , "
				+ "			0 as MTYEGLABVA20 ,0 as MTYEGLABVA40 from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo not in ('C02115') "
				+ " "
				+ "			) "
				+ " "
				+ "	select sum(MTY) MTY, sum(MTYE20) MTYE20, sum(MTYE40) MTYE40, sum(MTYGLABVA) MTYGLABVA, sum(MTYEGLABVA20) MTYEGLABVA20, sum(MTYEGLABVA40) MTYEGLABVA40 from t";

		public static final String GET_BOX_GLABVA_EXPORT_box_laden = "with t as ( "
				+ " "
				+ " "
				+ "	select  0 as LADEN ,0 as LADENEXP20,0 as LADENEXP40, COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADENGLABVA, COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXPGLABVA20, COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXPGLABVA40 from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo = 'C02115' "
				+ " "
				+ "	union all "
				+ " "
				+ "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40, 0 as LADENGLABVA, 0 as LADENEXPGLABVA20, 0 as LADENEXPGLABVA40 from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo not in  ('C02115') "
				+ " "
				+ ") "
				+ " "
				+ "select sum(LADEN) LADEN, sum(LADENEXP20) LADENEXP20, sum(LADENEXP40) LADENEXP40, sum(LADENGLABVA) LADENGLABVA, sum(LADENEXPGLABVA20) LADENEXPGLABVA20, sum(LADENEXPGLABVA40) LADENEXPGLABVA40 from t";

		public static final String GET_BOX_GLABVA_EXPORT_teus_laden = "with t as ( "
+ "select 0 as LADEN,0 as LADENEXP20,0 as LADENEXP40, COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADENGLABVA, COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXPGLABVA20, COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXPGLABVA40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo = 'C02115' "
+ " "
+ "union all "
+ " "
+ "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20, COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40, 0 as LADENGLABVA, 0 as LADENEXPGLABVA20,0 as LADENEXPGLABVA40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo not in ('C02115') "
+ " "
+ ") "
+ " "
+ "select sum(LADEN) LADEN, sum(LADENEXP20) LADENEXP20, sum(LADENEXP40) LADENEXP40, sum(LADENGLABVA) LADENGLABVA, sum(LADENEXPGLABVA20) LADENEXPGLABVA20, sum(LADENEXPGLABVA40) LADENEXPGLABVA40 from t";

		public static final String GET_BOX_GLABVA_EXPORT_WITH_ROB_mty_box = "with t as ( "
				+ "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40, sum(MTYGLABVA) as MTYGLABVA, sum(MTYEGLABVA20) as MTYEGLABVA20, sum(MTYEGLABVA40) as MTYEGLABVA40 from ( "
				+ "			 select  0 as MTY, 0 as MTYE20, 0 as MTYE40, COALESCE(sum(M20+M40+M45),'0') as MTYGLABVA ,COALESCE(sum(M20),'0') as MTYEGLABVA20,COALESCE(sum(M40+M45),'0') as MTYEGLABVA40 "
				+ "			 from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo = 'C02115' "
				+ "			  union all "
				+ "			  select 0 as MTY, 0 as MTYE20, 0 as MTYE40,COALESCE(sum(M20+M40+M45),'0') as MTYGLABVA  ,COALESCE(sum(M20),'0') as MTYEGLABVA20,COALESCE(sum(M40+M45),'0') as MTYEGLABVA40 "
				+ "			 from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "			  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo = 'C02115' "
				+ " "
				+ "			  ) t "
				+ " "
				+ "			  union all "
				+ "			   "
				+ "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40, sum(MTYGLABVA) as MTYGLABVA, sum(MTYEGLABVA20) as MTYEGLABVA20, sum(MTYEGLABVA40) as MTYEGLABVA40 from ( "
				+ "			 select  COALESCE(sum(M20+M40+M45),'0') as MTY, COALESCE(sum(M20),'0') as MTYE20, COALESCE(sum(M40+M45),'0') as MTYE40, 0 as MTYGLABVA , 0 as MTYEGLABVA20, 0 as MTYEGLABVA40 "
				+ "			 from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo not in  ('C02115') "
				+ "			  union all "
				+ "			  select COALESCE(sum(M20+M40+M45),'0') as MTY, COALESCE(sum(M20),'0') as MTYE20, COALESCE(sum(M40+M45),'0') as MTYE40, 0 as MTYGLABVA  , 0 as MTYEGLABVA20, 0 as MTYEGLABVA40 "
				+ "			 from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "			  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo not in ('C02115') "
				+ " "
				+ ") t "
				+ "			   "
				+ ") "
				+ " "
				+ "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40, sum(MTYGLABVA) as MTYGLABVA, sum(MTYEGLABVA20) as MTYEGLABVA20, sum(MTYEGLABVA40) as MTYEGLABVA40 from t";

		public static final String GET_BOX_GLABVA_EXPORT_WITH_ROB_mty_teus = "with t as ( "
				+ " "
				+ "select sum(MTY) as MTY  ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40, sum(MTYGLABVA) as MTYGLABVA, sum(MTYEGLABVA20) as MTYEGLABVA20, sum(MTYEGLABVA40) as MTYEGLABVA40  from ( "
				+ "			 select 0 as MTY, 0 as MTYE20, 0 as MTYE40,COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTYGLABVA,COALESCE(sum(M20),'0') as MTYEGLABVA20,COALESCE(sum(M40+M45),'0') as MTYEGLABVA40 "
				+ "			 from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo = 'C02115' "
				+ "			  union all "
				+ "			  select 0 as MTY, 0 as MTYE20, 0 as MTYE40,COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTYGLABVA,COALESCE(sum(M20),'0') as MTYEGLABVA20,COALESCE(sum(M40+M45),'0') as MTYEGLABVA40 "
				+ "			 from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "			  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo = 'C02115' ) t "
				+ " "
				+ " "
				+ "			   union all "
				+ " "
				+ " "
				+ "select sum(MTY) as MTY  ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40, sum(MTYGLABVA) as MTYGLABVA, sum(MTYEGLABVA20) as MTYEGLABVA20, sum(MTYEGLABVA40) as MTYEGLABVA40  from ( "
				+ "			 select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY, COALESCE(sum(M20),'0') as MTYE20, COALESCE(sum(M40+M45),'0') as MTYE40,  0 as MTYGLABVA,0 as MTYEGLABVA20,0 as MTYEGLABVA40 "
				+ "			 from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo not in ('C02115') "
				+ "			  union all "
				+ "			  select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY, COALESCE(sum(M20),'0') as MTYE20, COALESCE(sum(M40+M45),'0') as MTYE40, 0  as MTYGLABVA,0 as MTYEGLABVA20,0 as MTYEGLABVA40 "
				+ "			 from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "			  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo not in ('C02115') ) t ) "
				+ " "
				+ "			  select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40, sum(MTYGLABVA) as MTYGLABVA, sum(MTYEGLABVA20) as MTYEGLABVA20, sum(MTYEGLABVA40) as MTYEGLABVA40 from t";

		public static final String GET_BOX_GLABVA_EXPORT_WITH_ROB_laden_box = "with t as ( "
				+ " "
				+ "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40, sum(LADENGLABVA) LADENGLABVA, sum(LADENEXPGLABVA20) LADENEXPGLABVA20, sum(LADENEXPGLABVA40) LADENEXPGLABVA40 from ( "
				+ "			 select  0 as LADEN ,0 as LADENEXP20,0 as LADENEXP40,COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADENGLABVA , "
				+ "					COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXPGLABVA20, "
				+ "			COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXPGLABVA40 "
				+ "			 from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo = 'C02115' "
				+ "			  union all "
				+ "			  select  0 as LADEN ,0 as LADENEXP20,0 as LADENEXP40,COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADENGLABVA, "
				+ "						COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXPGLABVA20, "
				+ "			COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXPGLABVA40 "
				+ "			 from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "			  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo = 'C02115') t "
				+ " "
				+ "			  union all "
				+ " "
				+ "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40, sum(LADENGLABVA) LADENGLABVA, sum(LADENEXPGLABVA20) LADENEXPGLABVA20, sum(LADENEXPGLABVA40) LADENEXPGLABVA40 from ( "
				+ "			 select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40,0 as LADENGLABVA , "
				+ "					0 as LADENEXPGLABVA20, "
				+ "			0 as LADENEXPGLABVA40 "
				+ "			 from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo not in  ('C02115') "
				+ "			  union all "
				+ "			  select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40,0 as LADENGLABVA, "
				+ "						0 as LADENEXPGLABVA20, "
				+ "			0 as LADENEXPGLABVA40 "
				+ "			 from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "			  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo not in  ('C02115')) t "
				+ " "
				+ ") "
				+ " "
				+ "select sum(LADEN) LADEN, sum(LADENEXP20) LADENEXP20, sum(LADENEXP40) LADENEXP40, sum(LADENGLABVA) LADENGLABVA, sum(LADENEXPGLABVA20) LADENEXPGLABVA20, sum(LADENEXPGLABVA40) LADENEXPGLABVA40 from t";

		public static final String GET_BOX_GLABVA_EXPORT_WITH_ROB_laden_teus = "with t as ( "
				+ " "
				+ "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40, sum(LADENGLABVA) LADENGLABVA, sum(LADENEXPGLABVA20) LADENEXPGLABVA20, sum(LADENEXPGLABVA40) LADENEXPGLABVA40  from ( "
				+ "			 select 0 as LADEN ,0 as LADENEXP20,0 as LADENEXP40,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADENGLABVA, "
				+ "					COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXPGLABVA20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXPGLABVA40 "
				+ "			 from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo = 'C02115' "
				+ "			  union all "
				+ "			  select  0 as LADEN ,0 as LADENEXP20,0 as LADENEXP40,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADENGLABVA , "
				+ "					COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXPGLABVA20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXPGLABVA40 "
				+ "			 from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "			  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo = 'C02115') t "
				+ " "
				+ "			  union all "
				+ " "
				+ "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40, sum(LADENGLABVA) LADENGLABVA, sum(LADENEXPGLABVA20) LADENEXPGLABVA20, sum(LADENEXPGLABVA40) LADENEXPGLABVA40  from ( "
				+ "			 select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN, "
				+ "					COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40, 0 as LADENGLABVA, "
				+ "					0 as LADENEXPGLABVA20,0 as LADENEXPGLABVA40 "
				+ "			 from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo not in ('C02115') "
				+ "			  union all "
				+ "			  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN , "
				+ "					COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40, 0 as LADENGLABVA, "
				+ "					0 as LADENEXPGLABVA20,0 as LADENEXPGLABVA40 "
				+ "			 from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "			  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo not in ('C02115')) t "
				+ " "
				+ "			  ) "
				+ " "
				+ "			  select sum(LADEN) LADEN, sum(LADENEXP20) LADENEXP20, sum(LADENEXP40) LADENEXP40, sum(LADENGLABVA) LADENGLABVA, sum(LADENEXPGLABVA20) LADENEXPGLABVA20, sum(LADENEXPGLABVA40) LADENEXPGLABVA40 from t";

		public static final String GET_SAILING_DATE_COUNT = "select count(*)  from  AGENCY_tariff   where port= ?  and active='Y' "
+ "			  and  to_date(?,'dd/mm/yyyy')  >=to_date(to_char(effective_from,'dd/mm/yyyy'),'dd/mm/yyyy') "
+ "			  and "
+ "			   to_date(?,'dd/mm/yyyy')  <=to_date(to_char(effective_to,'dd/mm/yyyy'),'dd/mm/yyyy')";

		public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_reg_MAHI_0045 = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   "
			+ " from loading_summary   where (pod=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  "
			+ "  union all  "
			+ "  select COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
			+ " from loading_summary   where  (pod=fpod) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";

		public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_reg_MAHI_0045 = "select sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
			+ " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
			+ " from loading_summary   where (pod=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  "
			+ "  union all  "
			+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
			+ " from loading_summary   where (pod=fpod) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";

		public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_ts_MAHI_0045 = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
				+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and pod!=fpod  "
				+ "  union all  "
				+ "  select COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and pod!=fpod  ) t ";

		public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_ts_MAHI_0045 = " select sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
				+ " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and pod!=fpod  "
				+ "  union all  "
				+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and pod!=fpod  ) t ";

		public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_reg_MAHI_0045 = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,	"
			+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
			+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,"
			+ "			COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
			+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1)) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";

		public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_reg_MAHI_0045 = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
				+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,	"
				+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
				+ " from loading_summary   where (flag::int=0 or (flag::int=1)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
				+ "  union all  "
				+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,	"
				+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
				+ " from loading_summary   where (flag::int=0 or (flag::int=1)) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";

		public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_ts_MAHI_0045 = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,	"
			+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
			+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where (flag::int>1 or (flag::int=2 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,"
			+ "			COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
			+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
			+ " from loading_summary   where (flag::int>1 or (flag::int=2 and pod!=fpod)) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";

		public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_ts_MAHI_0045 = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
			+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,	"
			+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
			+ " from loading_summary   where (flag::int>1 or (flag::int=2 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,	"
			+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where (flag::int>1 or (flag::int=2 and pod!=fpod)) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";

		public static final String GET_BOX_IMPORT_box_laden_reg_MAHI_0045 = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where (pod=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

		public static final String GET_BOX_IMPORT_teus_laden_reg_MAHI_0045 = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where (pod=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";

		public static final String GET_BOX_EXPORT_box_laden_reg_MAHI_0045 = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40 from loading_summary  where (flag::int=0 or (flag::int=1)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

		public static final String GET_BOX_EXPORT_teus_laden_reg_MAHI_0045 = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  from loading_summary  where (flag::int=0 or (flag::int=1)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";

		public static final String GET_BOX_IMPORT_box_laden_ts_MAHI_0045 = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and pod!=fpod";

		public static final String GET_BOX_IMPORT_teus_laden_ts_MAHI_0045 = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and pod!=fpod ";

		public static final String GET_BOX_EXPORT_box_laden_ts_MAHI_0045 = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40 from loading_summary  where (flag::int>1 or (flag::int=2 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

		public static final String GET_BOX_EXPORT_teus_laden_ts_MAHI_0045 = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  from loading_summary  where (flag::int>1 or (flag::int=2 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";

		public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_sing_reg_MAHI_0045 = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
			+ " from loading_summary   where (flag::int=0 or (flag::int=2 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')     and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)    ";

		public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_sing_reg_MAHI_0045 = "select  sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
			+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,"
			+ " COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
			+ " from loading_summary   where (flag::int=0 or (flag::int=2 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')       ";

		public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_sing_reg_MAHI_0045 = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,"
			+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000')    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)    ";

		public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_sing_reg_MAHI_0045 = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
			+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2  as LADEN,"
			+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')      ";

		public static final String GET_BOX_IMPORT_box_laden_sing_reg_MAHI_0045 = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   from loading_summary   where (flag::int=0 or (flag::int=2 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE  in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

		public static final String GET_BOX_IMPORT_teus_laden_sing_reg_MAHI_0045 = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where (flag::int=0 or (flag::int=2 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000')       ";

		public static final String GET_BOX_EXPORT_box_laden_sing_reg_MAHI_0045 = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   from loading_summary  where (flag::int=0 or (flag::int=1)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

		public static final String GET_BOX_EXPORT_teus_laden_sing_reg_MAHI_0045 = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   from loading_summary  where (flag::int=0 or (flag::int=1)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null     ";

		public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_sing_ts_MAHI_0045 = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and(flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')     and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  and pod!=fpod  ";

		public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_sing_ts_MAHI_0045 = "select  sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
			+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,"
			+ " COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000') and pod!=fpod      ";

		public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_sing_ts_MAHI_0045 = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,"
			+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where (flag::int>1 or (flag::int=2 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000')    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)    ";

		public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_sing_ts_MAHI_0045 = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
			+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2  as LADEN,"
			+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where (flag::int>1 or (flag::int=2 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')      ";

		public static final String GET_BOX_IMPORT_box_laden_sing_ts_MAHI_0045 = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE  in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and pod!=fpod ";

		public static final String GET_BOX_IMPORT_teus_laden_sing_ts_MAHI_0045 = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000')  and pod!=fpod     ";

		public static final String GET_BOX_EXPORT_box_laden_sing_ts_MAHI_0045 = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   from loading_summary  where (flag::int>1 or (flag::int=2 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

		public static final String GET_BOX_EXPORT_teus_laden_sing_ts_MAHI_0045 = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   from loading_summary  where (flag::int>1 or (flag::int=2 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null     ";

		public static final String GET_TRANSHIPMENT_PORT_LIST_VENDOR_WISE = "with t as( "
				+ "select DISTINCT unnest(string_to_array(port,',')) port from employee_master where emp_id IN (select emp_id from vendor_agent_mapping where acct_head_code IN ('VGLO0003','VGFS0001')) and status = 'Y' order by port "
				+ " "
				+ ") "
				+ " "
				+ "select * from t where port not in ('INTUT','INKAT')";

		public static final String GET_EXCHANGE_RATE = "select CASE WHEN count(*) > 0 THEN MAX(value) ELSE (select value from exchange_rate_table where currency = 'EUR' order by ex_date desc limit 1) end  from exchange_rate_table where currency = ? and to_char(ex_date,'dd/mm/yyyy') = ?";

		public static final String getFirstSpainPortESBCNTerminal = " select from_port_id from voyage_port where voyage_id = ? and from_port_id in ('ESTPN','ESBST','ESBCN') and is_next_voyage <> 'Y' order by port_sequence asc limit 1 ";
		
		public static final String getFirstSpainPortESVLCTerminal = " select from_port_id from voyage_port where voyage_id = ? and from_port_id in ('ESAPM','ESCSP','ESVLC') and is_next_voyage <> 'Y' order by port_sequence asc limit 1 ";

		public static final String GET_POL_COUNT = "select count(*)  from loading_summary where voyage_id=? and pol=? and port_sequence::int=?::int";

		public static final String GET_THIRD_PARTY_COUNT = "select count(*) from voyage where third_party = 'T' and voyage_id = ?";

		public static final String getTermsOfCalcETA = "with a as( select eta sailing_dt from voyage_port where voyage_id = ? and from_port_id = ? and port_sequence = ?::int) "
				+ "			 			select import_empty_basics_payment,import_laden_basics_payment,export_empty_basics_payment,export_laden_basics_payment,slot_kill_import_basics_payment,slot_kill_export_basics_payment "
				+ "			 			from agency_tariff where port=? and active='Y' and case when (select sailing_dt::date from a ) is null then now()::date "
				+ "			 			 between effective_from::date and effective_to::date else (select sailing_dt::date from a ) between effective_from::date and effective_to::date end";

		public static final String getTariffIdETA = "with a as( select eta sailing_dt from voyage_port where voyage_id = ? and from_port_id = ? and port_sequence = ?::int) "
				+ "				 select agency_tariff_id::text as  agency_tariff_id,case when (select sailing_dt::date from a)>='2021-08-01'::date then 'true' else 'false' end as SailingDate_01_08_2021 from agency_tariff where port=? and active='Y' and "
				+ "				 case when (select sailing_dt::date from a ) is null then now()::date between effective_from::date and effective_to::date "
				+ "				  else (select sailing_dt::date from a ) between effective_from::date and effective_to::date end";

		public static final String getTermsOfCalcETATranshipment = "with a as( select eta sailing_dt from voyage_port where voyage_id = ? and from_port_id = ? and port_sequence = ?::int) "
			+ "			select tb_import_empty_basics_payment,tb_import_laden_basics_payment,tb_export_empty_basics_payment,tb_export_laden_basics_payment "
			+ "			from agency_tariff where port=? and active='Y' and case when (select sailing_dt::date from a ) is null then now()::date "
			+ "			 between effective_from::date and effective_to::date else (select sailing_dt::date from a ) between effective_from::date and effective_to::date end";

		public static final String getSailingDateETA = " select to_char(eta,'dd/mm/yyyy') sailing_dt from voyage_port where voyage_id = ? and from_port_id = ? and port_sequence = ?::int";
		
		public static String identify_month = "select date_part('month',to_timestamp(?,'DD/MM/YYYY hh24:mi'))::varchar";
		
		public static String identify_year = "select date_part('year',to_timestamp(?,'DD/MM/YYYY hh24:mi'))::varchar";
//		
//		public static String singleCountCheck = " with a as(select distinct ls.voyage_id,min(sailing_dt) sailing_dt from voyage_port vp inner join loading_summary ls on ls.voyage_id =  vp.voyage_id "
//				+ " where extract(month from sailing_dt)::varchar = ? and extract(year from sailing_dt)::varchar = ? and from_port_id = ? and is_next_voyage <> 'Y' "
//				+ " group by ls.voyage_id order by sailing_dt limit 1) select count(*) from a where a.voyage_id = ? ";
		
		public static String singleCountCheck = "select * from Communication_fee_count_ck(?,?,?,?) ";
		
		public static final String GET_EXRATE_PORT_LIST = " select port from ex_rate_applicable_ports ";
		
		public static final String GET_EXRATE_PORT_LIST_FOR_MOROCCO = " select port from ex_rate_applicable_ports_for_morrocco ";
		
		public static final String GET_EXRATE_PORT_LIST_FOR_LIBYA = " select port from ex_rate_applicable_ports_for_libya ";
		
		public static final String GET_SECTOR = "select sector_id from voyage where  voyage_id= ?";
		
		public static final String GET_RATE_SSF_MBK = "	select name_of_agent as agent , currency_code, COALESCE(transhipment_currency_code,'') transhipment_currency_code, COALESCE(NULLIF(port,''),'-')  as port, COALESCE(NULLIF(VESSEL_ATTEN_FEES_SSF,''),'0')  :: double precision   as husbandary_fees, COALESCE(NULLIF(SUPERVISION_FEES_SSF,''),'0')  :: double precision   as supervision_fees, COALESCE(NULLIF(GST_SSF,''),'0')  :: double precision   as gst, COALESCE(NULLIF(DARDANELLES_IN_SSF,''),'0')  :: double precision   as dardanellesIn,  COALESCE(NULLIF(DARDANELLES_OUT_SSF,''),'0')  :: double precision   as dardanellesOut,  COALESCE(NULLIF(COMMUNICATIONS_DARDANELLES_IN_SSF,''),'0')  :: double precision   as communicationsDardanellesIn,   COALESCE(NULLIF(COMMUNICATIONS_DARDANELLES_OUT_SSF,''),'0')  :: double precision   as communicationsDardanellesOut, COALESCE(NULLIF(INFORMATION_SERVICE_FEES_SSF,''),'0')  :: double precision as information_service_fees, COALESCE(NULLIF(BERTHING_FACILITATE_FEES_SSF,''),'0')  :: double precision as berthing_facilitate_fees, COALESCE(NULLIF(ADMINISTRATIVE_FEE_SSF,''),'0')  :: double precision as administrativeFee, COALESCE(NULLIF(IMPORT_EMPTY_SSF,''),'0')  :: double precision as mtyImports, "
				+ "  COALESCE(NULLIF(EXPORT_EMPTY_SSF,''),'0')  :: double precision  as mtyExport, COALESCE(NULLIF(IMPORT_LADEN_SSF,''),'0')  :: double precision  as ladenImport, COALESCE(NULLIF(EXPORT_LADEN_SSF,''),'0')  :: double precision  as ladenExport ,  "
				+ " COALESCE(NULLIF(EXPORT_LADEN_TWENTY,''),'0')  :: double precision  as ladenExportTwenty, "  
				+ " COALESCE(NULLIF(EXPORT_LADEN_FOURTY,''),'0')  :: double precision  as ladenExportFourty, "  
				+ " COALESCE(NULLIF(EXPORT_EMPTY_TWENTY,''),'0')  :: double precision  as mtyExportTwenty, " 
				+ " COALESCE(NULLIF(EXPORT_EMPTY_FOURTY,''),'0')  :: double precision  as mtyExportFourty, "  
				+ " COALESCE(NULLIF(IMPORT_LADEN_TWENTY,''),'0')  :: double precision  as ladenImportTwenty, "  
				+ " COALESCE(NULLIF(IMPORT_LADEN_FOURTY,''),'0')  :: double precision  as ladenImportFourty, "  
				+ " COALESCE(NULLIF(IMPORT_EMPTY_TWENTY,''),'0')  :: double precision  as mtyImportTwenty, " 
				+ " COALESCE(NULLIF(IMPORT_EMPTY_FOURTY,''),'0')  :: double precision  as mtyImportFourty, "
				+ " COALESCE(NULLIF(AGENCY_CONVEYANCE_SSF,''),'0')  :: double precision   conveyance_fee,  COALESCE(NULLIF(AGENCY_COMMUNICATION_SSF,''),'0')  :: double precision   as communicationFee, COALESCE(NULLIF(TRANSPORTATION_SUNDRIES_SSF,''),'0')  :: double precision   as transportationSundriesFee, COALESCE(NULLIF(STAMP_DUTY_POST_STAMPS_SSF,''),'0')  :: double precision   as stampDutyPostStamps, COALESCE(NULLIF(LUMP_SUM_AMT,''),'0') :: double precision    as lumpSum, "
				+ " COALESCE(NULLIF(others_ssf,''),'0')  :: double precision  as others_ssf, "
				+ " COALESCE(NULLIF(SLOT_KILL_IMPORT_SSF,''),'0')::double precision as slotKillImport, "
				+ " COALESCE(NULLIF(SLOT_KILL_EXPORT_SSF,''),'0')::double precision as slotKillExport, COALESCE(NULLIF(CORRESPONDENCE_SSF,''),'0')::double precision as correspondence, COALESCE(NULLIF(CUSTOMS_CLEARANCE_SSF,''),'0'):: double precision as customsClearance, COALESCE(NULLIF(CAR_HIRE_SSF,''),'0'):: double precision as carHire from  agency_tariff_mbk   where port= ?  and active='Y' "
				+ "  and  to_date(?,'dd/mm/yyyy')  >=to_date(to_char(effective_from,'dd/mm/yyyy'),'dd/mm/yyyy') and"
				+ "   to_date(?,'dd/mm/yyyy')  <=to_date(to_char(effective_to,'dd/mm/yyyy'),'dd/mm/yyyy')   ";
		
		public static final String GET_RATE_SSF_TRANSHIPMENT_MBK = "	select name_of_agent as agent , currency_code, COALESCE(transhipment_currency_code,'') transhipment_currency_code, COALESCE(NULLIF(port,''),'-')  as port, COALESCE(NULLIF(VESSEL_ATTEN_FEES_SSF,''),'0')  :: double precision   as husbandary_fees, COALESCE(NULLIF(SUPERVISION_FEES_SSF,''),'0')  :: double precision   as supervision_fees, COALESCE(NULLIF(GST_SSF,''),'0')  :: double precision   as gst, COALESCE(NULLIF(DARDANELLES_IN_SSF,''),'0')  :: double precision   as dardanellesIn,  COALESCE(NULLIF(DARDANELLES_OUT_SSF,''),'0')  :: double precision   as dardanellesOut,  COALESCE(NULLIF(COMMUNICATIONS_DARDANELLES_IN_SSF,''),'0')  :: double precision   as communicationsDardanellesIn,   COALESCE(NULLIF(COMMUNICATIONS_DARDANELLES_OUT_SSF,''),'0')  :: double precision   as communicationsDardanellesOut, COALESCE(NULLIF(INFORMATION_SERVICE_FEES_SSF,''),'0')  :: double precision as information_service_fees, COALESCE(NULLIF(BERTHING_FACILITATE_FEES_SSF,''),'0')  :: double precision as berthing_facilitate_fees, COALESCE(NULLIF(ADMINISTRATIVE_FEE_SSF,''),'0')  :: double precision as administrativeFee, COALESCE(NULLIF(TB_IMPORT_EMPTY_SSF,''),'0')  :: double precision as mtyImports, "
				+ "  COALESCE(NULLIF(TB_EXPORT_EMPTY_SSF,''),'0')  :: double precision  as mtyExport, COALESCE(NULLIF(TB_IMPORT_LADEN_SSF,''),'0')  :: double precision  as ladenImport, COALESCE(NULLIF(TB_EXPORT_LADEN_SSF,''),'0')  :: double precision  as ladenExport ,  "
				+ " COALESCE(NULLIF(TRANS_EXPORT_LADEN_TWENTY,''),'0')  :: double precision  as transLadenExportTwenty, " 
				+ " COALESCE(NULLIF(TRANS_EXPORT_LADEN_FOURTY,''),'0')  :: double precision  as transLadenExportFourty, " 
				+ " COALESCE(NULLIF(TRANS_EXPORT_EMPTY_TWENTY,''),'0')  :: double precision  as transMtyExportTwenty, " 
				+ " COALESCE(NULLIF(TRANS_EXPORT_EMPTY_FOURTY,''),'0')  :: double precision  as transMtyExportFourty, " 
				+ " COALESCE(NULLIF(TRANS_IMPORT_LADEN_TWENTY,''),'0')  :: double precision  as transLadenImportTwenty, " 
				+ " COALESCE(NULLIF(TRANS_IMPORT_LADEN_FOURTY,''),'0')  :: double precision  as transLadenImportFourty, " 
				+ " COALESCE(NULLIF(TRANS_IMPORT_EMPTY_TWENTY,''),'0')  :: double precision  as transMtyImportTwenty, " 
				+ " COALESCE(NULLIF(TRANS_IMPORT_EMPTY_FOURTY,''),'0')  :: double precision  as transMtyImportFourty, "
				+ " COALESCE(NULLIF(AGENCY_CONVEYANCE_SSF,''),'0')  :: double precision   conveyance_fee,  COALESCE(NULLIF(AGENCY_COMMUNICATION_SSF,''),'0')  :: double precision   as communicationFee, COALESCE(NULLIF(TRANSPORTATION_SUNDRIES_SSF,''),'0')  :: double precision   as transportationSundriesFee, COALESCE(NULLIF(STAMP_DUTY_POST_STAMPS_SSF,''),'0')  :: double precision   as stampDutyPostStamps, COALESCE(NULLIF(LUMP_SUM_AMT,''),'0') :: double precision    as lumpSum, COALESCE(NULLIF(CORRESPONDENCE_SSF,''),'0')::double precision as correspondence, COALESCE(NULLIF(CUSTOMS_CLEARANCE_SSF,''),'0'):: double precision as customsClearance, COALESCE(NULLIF(CAR_HIRE_SSF,''),'0'):: double precision as carHire, "
				+ " COALESCE(NULLIF(others_ssf,''),'0')  :: double precision  as others_ssf  from  agency_tariff_mbk   where port= ?  and active='Y' "
				+ "  and  to_date(?,'dd/mm/yyyy')  >=to_date(to_char(effective_from,'dd/mm/yyyy'),'dd/mm/yyyy') and"
				+ "   to_date(?,'dd/mm/yyyy')  <=to_date(to_char(effective_to,'dd/mm/yyyy'),'dd/mm/yyyy')   ";
		
		public static final String GET_RATE_NON_SSF_MBK = "	select name_of_agent as agent , currency_code, COALESCE(transhipment_currency_code,'') transhipment_currency_code, COALESCE(NULLIF(port,''),'-')  as port, COALESCE(NULLIF(VESSEL_ATTEN_FEES_non_SSF,''),'0')  :: double precision   as husbandary_fees, COALESCE(NULLIF(SUPERVISION_FEES_NON_SSF,''),'0')  :: double precision  as supervision_fees, COALESCE(NULLIF(GST_NON_SSF,''),'0')  :: double precision  as gst, COALESCE(NULLIF(DARDANELLES_IN_NON_SSF,''),'0')  :: double precision  as dardanellesIn, COALESCE(NULLIF(DARDANELLES_OUT_NON_SSF,''),'0')  :: double precision  as dardanellesOut, COALESCE(NULLIF(COMMUNICATIONS_DARDANELLES_IN_NON_SSF,''),'0')  :: double precision  as communicationsDardanellesIn, COALESCE(NULLIF(COMMUNICATIONS_DARDANELLES_OUT_NON_SSF,''),'0')  :: double precision  as communicationsdardanellesOut, COALESCE(NULLIF(INFORMATION_SERVICE_FEES_NON_SSF,''),'0')  :: double precision as information_service_fees, COALESCE(NULLIF(BERTHING_FACILITATE_FEES_NON_SSF,''),'0')  :: double precision as berthing_facilitate_fees, COALESCE(NULLIF(ADMINISTRATIVE_FEE_NON_SSF,''),'0')  :: double precision as administrativeFee, COALESCE(NULLIF(import_empty_non_ssf,''),'0')  :: double precision as mtyImports, "
				+ "  COALESCE(NULLIF(export_empty_non_ssf,''),'0')  :: double precision  as mtyExport, COALESCE(NULLIF(import_laden_non_ssf,''),'0')  :: double precision  as ladenImport, COALESCE(NULLIF(export_laden_non_ssf,''),'0')  :: double precision  as ladenExport ,  "
				+ " COALESCE(NULLIF(EXPORT_LADEN_TWENTY,''),'0')  :: double precision  as ladenExportTwenty, " 
				+ " COALESCE(NULLIF(EXPORT_LADEN_FOURTY,''),'0')  :: double precision  as ladenExportFourty, " 
				+ " COALESCE(NULLIF(EXPORT_EMPTY_TWENTY,''),'0')  :: double precision  as mtyExportTwenty, " 
				+ " COALESCE(NULLIF(EXPORT_EMPTY_FOURTY,''),'0')  :: double precision  as mtyExportFourty, " 
				+ " COALESCE(NULLIF(IMPORT_LADEN_TWENTY,''),'0')  :: double precision  as ladenImportTwenty, " 
				+ " COALESCE(NULLIF(IMPORT_LADEN_FOURTY,''),'0')  :: double precision  as ladenImportFourty, " 
				+ " COALESCE(NULLIF(IMPORT_EMPTY_TWENTY,''),'0')  :: double precision  as mtyImportTwenty, " 
				+ " COALESCE(NULLIF(IMPORT_EMPTY_FOURTY,''),'0')  :: double precision  as mtyImportFourty, "
				+ " COALESCE(NULLIF(AGENCY_CONVEYANCE_non_SSF,''),'0')  :: double precision   conveyance_fee,  COALESCE(NULLIF(AGENCY_COMMUNICATION_non_SSF,''),'0')  :: double precision   as communicationFee, COALESCE(NULLIF(TRANSPORTATION_SUNDRIES_NON_SSF,''),'0')  :: double precision   as transportationSundriesFee, COALESCE(NULLIF(STAMP_DUTY_POST_STAMPS_NON_SSF,''),'0')  :: double precision   as stampDutyPostStamps, COALESCE(NULLIF(LUMP_SUM_AMT,''),'0') :: double precision    as lumpSum, "
				+ " COALESCE(NULLIF(others_non_ssf,''),'0')  :: double precision  as others_ssf, "
				+ " COALESCE(NULLIF(SLOT_KILL_IMPORT_SSF,''),'0')::double precision as slotKillImport, "
				+ " COALESCE(NULLIF(SLOT_KILL_EXPORT_SSF,''),'0')::double precision as slotKillExport, COALESCE(NULLIF(CORRESPONDENCE_NON_SSF,''),'0')::double precision as correspondence, COALESCE(NULLIF(CUSTOMS_CLEARANCE_NON_SSF,''),'0'):: double precision as customsClearance, COALESCE(NULLIF(CAR_HIRE_NON_SSF,''),'0'):: double precision as carHire from  agency_tariff_mbk   where port= ?  and active='Y' "
				+ "  and  to_date(?,'dd/mm/yyyy')  >=to_date(to_char(effective_from,'dd/mm/yyyy'),'dd/mm/yyyy') and"
				+ "   to_date(?,'dd/mm/yyyy')  <=to_date(to_char(effective_to,'dd/mm/yyyy'),'dd/mm/yyyy')   ";
		
		public static final String GET_RATE_NON_SSF_TRANSHIPMENT_MBK = "	select name_of_agent as agent , currency_code, COALESCE(transhipment_currency_code,'') transhipment_currency_code, COALESCE(NULLIF(port,''),'-')  as port, COALESCE(NULLIF(VESSEL_ATTEN_FEES_non_SSF,''),'0')  :: double precision   as husbandary_fees, COALESCE(NULLIF(SUPERVISION_FEES_NON_SSF,''),'0')  :: double precision   as supervision_fees,  COALESCE(NULLIF(GST_NON_SSF,''),'0')  :: double precision   as gst, COALESCE(NULLIF(DARDANELLES_IN_NON_SSF,''),'0')  :: double precision  as dardanellesIn, COALESCE(NULLIF(DARDANELLES_OUT_NON_SSF,''),'0')  :: double precision  as dardanellesOut, COALESCE(NULLIF(COMMUNICATIONS_DARDANELLES_IN_NON_SSF,''),'0')  :: double precision  as communicationsDardanellesIn, COALESCE(NULLIF(COMMUNICATIONS_DARDANELLES_OUT_NON_SSF,''),'0')  :: double precision  as communicationsdardanellesOut, COALESCE(NULLIF(INFORMATION_SERVICE_FEES_NON_SSF,''),'0')  :: double precision as information_service_fees, COALESCE(NULLIF(BERTHING_FACILITATE_FEES_NON_SSF,''),'0')  :: double precision as berthing_facilitate_fees, COALESCE(NULLIF(ADMINISTRATIVE_FEE_NON_SSF,''),'0')  :: double precision as administrativeFee, COALESCE(NULLIF(tb_import_empty_non_ssf,''),'0')  :: double precision as mtyImports, "
				+ "  COALESCE(NULLIF(tb_export_empty_non_ssf,''),'0')  :: double precision  as mtyExport, COALESCE(NULLIF(tb_import_laden_non_ssf,''),'0')  :: double precision  as ladenImport, COALESCE(NULLIF(tb_export_laden_non_ssf,''),'0')  :: double precision  as ladenExport ,  "
				+ " COALESCE(NULLIF(TRANS_EXPORT_LADEN_TWENTY,''),'0')  :: double precision  as transLadenExportTwenty, " 
				+ " COALESCE(NULLIF(TRANS_EXPORT_LADEN_FOURTY,''),'0')  :: double precision  as transLadenExportFourty, " 
				+ " COALESCE(NULLIF(TRANS_EXPORT_EMPTY_TWENTY,''),'0')  :: double precision  as transMtyExportTwenty, " 
				+ " COALESCE(NULLIF(TRANS_EXPORT_EMPTY_FOURTY,''),'0')  :: double precision  as transMtyExportFourty, " 
				+ " COALESCE(NULLIF(TRANS_IMPORT_LADEN_TWENTY,''),'0')  :: double precision  as transLadenImportTwenty, " 
				+ " COALESCE(NULLIF(TRANS_IMPORT_LADEN_FOURTY,''),'0')  :: double precision  as transLadenImportFourty, " 
				+ " COALESCE(NULLIF(TRANS_IMPORT_EMPTY_TWENTY,''),'0')  :: double precision  as transMtyImportTwenty," 
				+ " COALESCE(NULLIF(TRANS_IMPORT_EMPTY_FOURTY,''),'0')  :: double precision  as transMtyImportFourty, "
				+ " COALESCE(NULLIF(AGENCY_CONVEYANCE_non_SSF,''),'0')  :: double precision   conveyance_fee,  COALESCE(NULLIF(AGENCY_COMMUNICATION_non_SSF,''),'0')  :: double precision   as communicationFee, COALESCE(NULLIF(TRANSPORTATION_SUNDRIES_NON_SSF,''),'0')  :: double precision   as transportationSundriesFee, COALESCE(NULLIF(STAMP_DUTY_POST_STAMPS_NON_SSF,''),'0')  :: double precision   as stampDutyPostStamps, COALESCE(NULLIF(LUMP_SUM_AMT,''),'0') :: double precision    as lumpSum, COALESCE(NULLIF(CORRESPONDENCE_NON_SSF,''),'0')::double precision as correspondence, COALESCE(NULLIF(CUSTOMS_CLEARANCE_NON_SSF,''),'0'):: double precision as customsClearance, COALESCE(NULLIF(CAR_HIRE_NON_SSF,''),'0'):: double precision as carHire, "
				+ " COALESCE(NULLIF(others_non_ssf,''),'0')  :: double precision  as others_ssf  from  agency_tariff_mbk   where port= ?  and active='Y' "
				+ "  and  to_date(?,'dd/mm/yyyy')  >=to_date(to_char(effective_from,'dd/mm/yyyy'),'dd/mm/yyyy') and"
				+ "   to_date(?,'dd/mm/yyyy')  <=to_date(to_char(effective_to,'dd/mm/yyyy'),'dd/mm/yyyy')   ";

		public static final String GET_MBK_PORT_LIST = "select port_id from mbk_ports";

		public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_sing_reg_MAHI_0045 = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where (flag::int=0 or (flag::int=2 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=? and approved_by is not null  AND SLOT_CODE in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";

		public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_sing_reg_MAHI_0045 = " select sum(MTY) as MTY,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
			+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where (flag::int=0 or (flag::int=2 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000') ";

		public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_sing_reg_MAHI_0045 = " select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40   "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ";

		public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_sing_reg_MAHI_0045 = " select sum(MTY) as MTY ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
			+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000') ";

		public static final String GET_BOX_IMPORT_box_mty_sing_reg_MAHI_0045 = " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where (flag::int=0 or (flag::int=2 and pod=fpod)) and  approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE  in ('BA1000')  and approved_by is not null    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";

		public static final String GET_BOX_IMPORT_teus_mty_sing_reg_MAHI_0045 = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where (flag::int=0 or (flag::int=2 and pod=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000')   ";

		public static final String GET_BOX_EXPORT_box_mty_sing_reg_MAHI_0045 = " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where (flag::int=0 or (flag::int=1)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";

		public static final String GET_BOX_EXPORT_teus_mty_sing_reg_MAHI_0045 = " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where (flag::int=0 or (flag::int=1)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null  ";

		public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_sing_ts_MAHI_0045 = "  select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=? and approved_by is not null  AND SLOT_CODE in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  and pod!=fpod ";

		public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_sing_ts_MAHI_0045 = " select sum(MTY) as MTY,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
			+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and pod!=fpod   ";

		public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_sing_ts_MAHI_0045 = " select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40   "
			+ " from loading_summary   where (flag::int>1 or (flag::int=2 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)   ";

		public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_sing_ts_MAHI_0045 = " select sum(MTY) as MTY ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
			+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where (flag::int>1 or (flag::int=2 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000')  ";

		public static final String GET_BOX_IMPORT_box_mty_sing_ts_MAHI_0045 = " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE  in ('BA1000')  and approved_by is not null    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and pod!=fpod ";

		public static final String GET_BOX_IMPORT_teus_mty_sing_ts_MAHI_0045 = "  select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000')   and pod!=fpod  ";

		public static final String GET_BOX_EXPORT_box_mty_sing_ts_MAHI_0045 = " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where (flag::int>1 or (flag::int=2 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";

		public static final String GET_BOX_EXPORT_teus_mty_sing_ts_MAHI_0045 = " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where (flag::int>1 or (flag::int=2 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null   ";

		public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_reg_MAHI_0045 = "select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40 from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 "
			+ " from loading_summary   where (pod=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
			+ " from loading_summary   where (pod=fpod) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";

		public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_reg_MAHI_0045 = "select sum(MTY) as MTY  ,sum(MTY20) as MTY20, sum(MTY40) as MTY40  from ( "
			+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
			+ " from loading_summary   where (pod=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  "
			+ "  union all  "
			+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where (pod=fpod) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ) t";

		public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_reg_MAHI_0045 = " select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1)) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";

		public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_reg_MAHI_0045 = " select sum(MTY) as MTY  ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
			+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40 "
			+ " from loading_summary   where (flag::int=0 or (flag::int=1)) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ) t ";

		public static final String GET_BOX_IMPORT_box_mty_reg_MAHI_0045 = " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where (pod=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";

		public static final String GET_BOX_IMPORT_teus_mty_reg_MAHI_0045 = "select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY , COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where (pod=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";

		public static final String GET_BOX_EXPORT_box_mty_reg_MAHI_0045 = " select COALESCE(sum(M20+M40+M45),'0') as MTY   ,COALESCE(sum(M20),'0') as MTYE20 ,"
			+ " COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where (flag::int=0 or (flag::int=1)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ";

		public static final String GET_BOX_EXPORT_teus_mty_reg_MAHI_0045 = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,"
			+ "COALESCE(sum(M20),'0') as MTYE20 ,COALESCE(sum(M40+M45),'0') as MTYE40 from loading_summary  where (flag::int=0 or (flag::int=1)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

		public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_ts_MAHI_0045 = "select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40 from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and pod!=fpod "
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and pod!=fpod ) t ";

		public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_ts_MAHI_0045 = "  select sum(MTY) as MTY  ,sum(MTY20) as MTY20, sum(MTY40) as MTY40  from ( "
			+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and pod!=fpod  "
			+ "  union all  "
			+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  and pod!=fpod ) t  ";

		public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_ts_MAHI_0045 = " select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where (flag::int>1 or (flag::int=2 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where (flag::int>1 or (flag::int=2 and pod!=fpod)) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t  ";

		public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_ts_MAHI_0045 = " select sum(MTY) as MTY  ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
			+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where (flag::int>1 or (flag::int=2 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
			+ "  union all  "
			+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40 "
			+ " from loading_summary   where (flag::int>1 or (flag::int=2 and pod!=fpod)) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ) t  ";

		public static final String GET_BOX_IMPORT_box_mty_ts_MAHI_0045 = " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and pod!=fpod ";

		public static final String GET_BOX_IMPORT_teus_mty_ts_MAHI_0045 = "  select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY , COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and pod!=fpod  ";

		public static final String GET_BOX_EXPORT_box_mty_ts_MAHI_0045 = " select COALESCE(sum(M20+M40+M45),'0') as MTY   ,COALESCE(sum(M20),'0') as MTYE20 ,"
			+ " COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where (flag::int>1 or (flag::int=2 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";

		public static final String GET_BOX_EXPORT_teus_mty_ts_MAHI_0045 = " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,"
			+ "COALESCE(sum(M20),'0') as MTYE20 ,COALESCE(sum(M40+M45),'0') as MTYE40 from loading_summary  where (flag::int>1 or (flag::int=2 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_MAPTM = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40 from ( "
				+ " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') "
				+ "  union all  "
				+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
				+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  and mlo in ('C00234') ) t ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_MAPTM = " select sum(MTY) as MTY  ,sum(MTY20) as MTY20, sum(MTY40) as MTY40  from ( "
				+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') "
				+ "  union all  "
				+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
				+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ) t ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_MAPTM = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
				+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') "
				+ "  union all  "
				+ "  select COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
				+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ) t ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_MAPTM = " select sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
				+ " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') "
				+ "  union all  "
				+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
				+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ) t ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_MAPTM = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
				+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') "
				+ "  union all  "
				+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
				+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ) t ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_MAPTM = "select sum(MTY) as MTY  ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
				+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') "
				+ "  union all  "
				+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40 "
				+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ) t ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_MAPTM = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
				+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,	"
				+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
				+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') "
				+ "  union all  "
				+ "  select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,"
				+ "			COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
				+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
				+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ) t ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_MAPTM = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
				+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,	"
				+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') "
				+ "  union all  "
				+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,	"
				+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
				+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ) t ";
		
		public static final String GET_BOX_IMPORT_box_mty_MAPTM = " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ";
		
		public static final String GET_BOX_IMPORT_teus_mty_MAPTM = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY , COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ";
		
		public static final String GET_BOX_IMPORT_box_laden_MAPTM = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ";
		
		public static final String GET_BOX_IMPORT_teus_laden_MAPTM = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ";
		
		public static final String GET_BOX_EXPORT_box_mty_MAPTM  = "select COALESCE(sum(M20+M40+M45),'0') as MTY   ,COALESCE(sum(M20),'0') as MTYE20 ,"
				+ " COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ";
		
		public static final String GET_BOX_EXPORT_teus_mty_MAPTM = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,"
				+ "COALESCE(sum(M20),'0') as MTYE20 ,COALESCE(sum(M40+M45),'0') as MTYE40 from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ";
		
		public static final String GET_BOX_EXPORT_box_laden_MAPTM = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40 from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ";
		
		public static final String GET_BOX_EXPORT_teus_laden_MAPTM = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_sing_MAPTM = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
				+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=? and approved_by is not null  AND SLOT_CODE in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_sing_MAPTM = " select sum(MTY) as MTY,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
				+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and mlo in ('C00234')   ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_sing_MAPTM = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
				+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')     and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  and mlo in ('C00234')  ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_sing_MAPTM = "select  sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
				+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,"
				+ " COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and mlo in ('C00234')     ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_sing_MAPTM = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
				+ " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40   "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234')   ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_sing_MAPTM = "select sum(MTY) as MTY ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
				+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000')  and mlo in ('C00234')   ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_sing_MAPTM = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
				+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,"
				+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000')    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234')   ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_sing_MAPTM = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
				+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2  as LADEN,"
				+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000') and mlo in ('C00234')     ";
		
		public static final String GET_BOX_IMPORT_box_mty_sing_MAPTM = " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE  in ('BA1000')  and approved_by is not null    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ";
		
		public static final String GET_BOX_IMPORT_teus_mty_sing_MAPTM = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000') and mlo in ('C00234')     ";
		
		public static final String GET_BOX_IMPORT_box_laden_sing_MAPTM = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE  in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ";
		
		public static final String GET_BOX_IMPORT_teus_laden_sing_MAPTM = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000')  and mlo in ('C00234')     ";
		
		public static final String GET_BOX_EXPORT_box_mty_sing_MAPTM  = "select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ";
		
		public static final String GET_BOX_EXPORT_teus_mty_sing_MAPTM = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null  and mlo in ('C00234')  ";
		
		public static final String GET_BOX_EXPORT_box_laden_sing_MAPTM = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ";
		
		public static final String GET_BOX_EXPORT_teus_laden_sing_MAPTM = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null  and mlo in ('C00234')   ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_ts_MAPTM = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40 from ( "
				+ " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') "
				+ "  union all  "
				+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ) t ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_ts_MAPTM = " select sum(MTY) as MTY  ,sum(MTY20) as MTY20, sum(MTY40) as MTY40  from ( "
				+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') "
				+ "  union all  "
				+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ) t ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_ts_MAPTM = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
				+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') "
				+ "  union all  "
				+ "  select COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ) t ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_ts_MAPTM = " select sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
				+ " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') "
				+ "  union all  "
				+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ) t ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_ts_MAPTM = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
				+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') "
				+ "  union all  "
				+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ) t ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_ts_MAPTM = "select sum(MTY) as MTY  ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
				+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') "
				+ "  union all  "
				+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40 "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ) t ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_ts_MAPTM = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
				+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,	"
				+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
				+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') "
				+ "  union all  "
				+ "  select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,"
				+ "			COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
				+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ) t ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_ts_MAPTM = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
				+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,	"
				+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') "
				+ "  union all  "
				+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,	"
				+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ) t ";
		
		public static final String GET_BOX_IMPORT_box_mty_ts_MAPTM = " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ";
		
		public static final String GET_BOX_IMPORT_teus_mty_ts_MAPTM = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY , COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ";
		
		public static final String GET_BOX_IMPORT_box_laden_ts_MAPTM = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ";
		
		public static final String GET_BOX_IMPORT_teus_laden_ts_MAPTM = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ";
		
		public static final String GET_BOX_EXPORT_box_mty_ts_MAPTM  = "select COALESCE(sum(M20+M40+M45),'0') as MTY   ,COALESCE(sum(M20),'0') as MTYE20 ,"
				+ " COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where (flag::int>1 or (flag::int=1 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ";
		
		public static final String GET_BOX_EXPORT_teus_mty_ts_MAPTM = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,"
				+ "COALESCE(sum(M20),'0') as MTYE20 ,COALESCE(sum(M40+M45),'0') as MTYE40 from loading_summary  where (flag::int>1 or (flag::int=1 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ";
		
		public static final String GET_BOX_EXPORT_box_laden_ts_MAPTM = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40 from loading_summary  where (flag::int>1 or (flag::int=1 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ";
		
		public static final String GET_BOX_EXPORT_teus_laden_ts_MAPTM = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  from loading_summary  where (flag::int>1 or (flag::int=1 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_sing_ts_MAPTM = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
				+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=? and approved_by is not null  AND SLOT_CODE in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_sing_ts_MAPTM = " select sum(MTY) as MTY,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
				+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and mlo in ('C00234')   ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_sing_ts_MAPTM = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
				+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and(flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')     and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234')   ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_sing_ts_MAPTM = "select  sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
				+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,"
				+ " COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and mlo in ('C00234')     ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_sing_ts_MAPTM = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
				+ " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40   "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  and mlo in ('C00234')  ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_sing_ts_MAPTM = "select sum(MTY) as MTY ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
				+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000') and mlo in ('C00234')    ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_sing_ts_MAPTM = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
				+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,"
				+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000')    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  and mlo in ('C00234')  ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_sing_ts_MAPTM = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
				+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2  as LADEN,"
				+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
				+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000') and mlo in ('C00234')     ";
		
		public static final String GET_BOX_IMPORT_box_mty_sing_ts_MAPTM = " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE  in ('BA1000')  and approved_by is not null    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ";
		
		public static final String GET_BOX_IMPORT_teus_mty_sing_ts_MAPTM = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000') and mlo in ('C00234')     ";
		
		public static final String GET_BOX_IMPORT_box_laden_sing_ts_MAPTM = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE  in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ";
		
		public static final String GET_BOX_IMPORT_teus_laden_sing_ts_MAPTM = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000') and mlo in ('C00234')      ";
		
		public static final String GET_BOX_EXPORT_box_mty_sing_ts_MAPTM  = "select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where (flag::int>1 or (flag::int=1 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ";
		
		public static final String GET_BOX_EXPORT_teus_mty_sing_ts_MAPTM = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where (flag::int>1 or (flag::int=1 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null  and mlo in ('C00234')  ";
		
		public static final String GET_BOX_EXPORT_box_laden_sing_ts_MAPTM = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   from loading_summary  where (flag::int>1 or (flag::int=1 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and mlo in ('C00234') ";
		
		public static final String GET_BOX_EXPORT_teus_laden_sing_ts_MAPTM = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   from loading_summary  where (flag::int>1 or (flag::int=1 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null and mlo in ('C00234')    ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_TRANS_APP_PORTS = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40 from ( "
				+ " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) "
				+ "  union all  "
				+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
				+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) ) t ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_TRANS_APP_PORTS = " select sum(MTY) as MTY  ,sum(MTY20) as MTY20, sum(MTY40) as MTY40  from ( "
				+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) "
				+ "  union all  "
				+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
				+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) ) t ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_TRANS_APP_PORTS = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
				+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) "
				+ "  union all  "
				+ "  select COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
				+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) ) t ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_TRANS_APP_PORTS = " select sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
				+ " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) "
				+ "  union all  "
				+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
				+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) ) t ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_TRANS_APP_PORTS = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
				+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) "
				+ "  union all  "
				+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
				+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) ) t ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_TRANS_APP_PORTS = "select sum(MTY) as MTY  ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
				+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) "
				+ "  union all  "
				+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40 "
				+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) ) t ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_TRANS_APP_PORTS = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
				+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,	"
				+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
				+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) "
				+ "  union all  "
				+ "  select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,"
				+ "			COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
				+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
				+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) ) t ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_TRANS_APP_PORTS = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
				+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,	"
				+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) "
				+ "  union all  "
				+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,	"
				+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
				+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) ) t ";
		
		public static final String GET_BOX_IMPORT_box_mty_TRANS_APP_PORTS = " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) ";
		
		public static final String GET_BOX_IMPORT_teus_mty_TRANS_APP_PORTS = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY , COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) ";
		
		public static final String GET_BOX_IMPORT_box_laden_TRANS_APP_PORTS = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) ";
		
		public static final String GET_BOX_IMPORT_teus_laden_TRANS_APP_PORTS = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) ";
		
		public static final String GET_BOX_EXPORT_box_mty_TRANS_APP_PORTS  = "select COALESCE(sum(M20+M40+M45),'0') as MTY   ,COALESCE(sum(M20),'0') as MTYE20 ,"
				+ " COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) ";
		
		public static final String GET_BOX_EXPORT_teus_mty_TRANS_APP_PORTS = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,"
				+ "COALESCE(sum(M20),'0') as MTYE20 ,COALESCE(sum(M40+M45),'0') as MTYE40 from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) ";
		
		public static final String GET_BOX_EXPORT_box_laden_TRANS_APP_PORTS = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40 from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) ";
		
		public static final String GET_BOX_EXPORT_teus_laden_TRANS_APP_PORTS = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_sing_TRANS_APP_PORTS = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
				+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=? and approved_by is not null  AND SLOT_CODE in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_sing_TRANS_APP_PORTS = " select sum(MTY) as MTY,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
				+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod))   ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_sing_TRANS_APP_PORTS = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
				+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')     and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod))   ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_sing_TRANS_APP_PORTS = "select  sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
				+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,"
				+ " COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod))     ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_sing_TRANS_APP_PORTS = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
				+ " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40   "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod))   ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_sing_TRANS_APP_PORTS = "select sum(MTY) as MTY ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
				+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000')  and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod))    ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_sing_TRANS_APP_PORTS = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
				+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,"
				+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000')    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)   and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod))   ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_sing_TRANS_APP_PORTS = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
				+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2  as LADEN,"
				+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
				+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod))      ";
		
		public static final String GET_BOX_IMPORT_box_mty_sing_TRANS_APP_PORTS = " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE  in ('BA1000')  and approved_by is not null    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) ";
		
		public static final String GET_BOX_IMPORT_teus_mty_sing_TRANS_APP_PORTS = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000')   and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod))    ";
		
		public static final String GET_BOX_IMPORT_box_laden_sing_TRANS_APP_PORTS = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE  in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) ";
		
		public static final String GET_BOX_IMPORT_teus_laden_sing_TRANS_APP_PORTS = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000')   and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod))    ";
		
		public static final String GET_BOX_EXPORT_box_mty_sing_TRANS_APP_PORTS  = "select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) ";
		
		public static final String GET_BOX_EXPORT_teus_mty_sing_TRANS_APP_PORTS = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod))   ";
		
		public static final String GET_BOX_EXPORT_box_laden_sing_TRANS_APP_PORTS = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod)) ";
		
		public static final String GET_BOX_EXPORT_teus_laden_sing_TRANS_APP_PORTS = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null  and (flag::int=0 or (flag::int in (1,2,3,4,5) and pod=fpod))    ";
		
		public static final String GET_THIRD_PARTY_VOYAGE_LIST = " select distinct voyage_id from voyage where third_party = 'T' order by voyage_id asc ";
		
		public static final String CHECK_MALAYA_PORT = " select count(*) as cnt from port_master where country_id = 'C0023' and port_status = 'Y' and port_code = ? ";
		
		public static final String GET_PORT_LIST_FOR_EGYPT = " select port from egypt_port_list ";
		
		public static final String CHECK_INDONESIA_PORT = " select count(*) as cnt from port_master where country_id = 'C0029' and port_status = 'Y' and port_code = ? ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_ts_TRANS = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40 from ( "
				+ " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
				+ "  union all  "
				+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_ts_TRANS = " select sum(MTY) as MTY  ,sum(MTY20) as MTY20, sum(MTY40) as MTY40  from ( "
				+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  "
				+ "  union all  "
				+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ) t ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_ts_TRANS = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
				+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  "
				+ "  union all  "
				+ "  select COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_ts_TRANS = " select sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
				+ " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  "
				+ "  union all  "
				+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ) t ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_ts_TRANS = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
				+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
				+ "  union all  "
				+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_ts_TRANS = "select sum(MTY) as MTY  ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
				+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
				+ "  union all  "
				+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40 "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ) t ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_ts_TRANS = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
				+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,	"
				+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
				+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
				+ "  union all  "
				+ "  select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,"
				+ "			COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
				+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_ts_TRANS = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
				+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,	"
				+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
				+ "  union all  "
				+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,	"
				+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";
		
		public static final String GET_BOX_IMPORT_box_mty_ts_TRANS = " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";
		
		public static final String GET_BOX_IMPORT_teus_mty_ts_TRANS = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY , COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";
		
		public static final String GET_BOX_IMPORT_box_laden_ts_TRANS = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";
		
		public static final String GET_BOX_IMPORT_teus_laden_ts_TRANS = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";
		
		public static final String GET_BOX_EXPORT_box_mty_ts_TRANS  = "select COALESCE(sum(M20+M40+M45),'0') as MTY   ,COALESCE(sum(M20),'0') as MTYE20 ,"
				+ " COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where (flag::int in (1,2,3,4,5) and pod!=fpod) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";
		
		public static final String GET_BOX_EXPORT_teus_mty_ts_TRANS = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,"
				+ "COALESCE(sum(M20),'0') as MTYE20 ,COALESCE(sum(M40+M45),'0') as MTYE40 from loading_summary  where (flag::int in (1,2,3,4,5) and pod!=fpod) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";
		
		public static final String GET_BOX_EXPORT_box_laden_ts_TRANS = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40 from loading_summary  where (flag::int in (1,2,3,4,5) and pod!=fpod) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";
		
		public static final String GET_BOX_EXPORT_teus_laden_ts_TRANS = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  from loading_summary  where (flag::int in (1,2,3,4,5) and pod!=fpod) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_sing_ts_TRANS = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
				+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=? and approved_by is not null  AND SLOT_CODE in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_sing_ts_TRANS = " select sum(MTY) as MTY,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
				+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')     ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_sing_ts_TRANS = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
				+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')     and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)    ";
		
		public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_sing_ts_TRANS = "select  sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
				+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,"
				+ " COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')       ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_sing_ts_TRANS = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
				+ " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40   "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)    ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_sing_ts_TRANS = "select sum(MTY) as MTY ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
				+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000')     ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_sing_ts_TRANS = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
				+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,"
				+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000')    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)    ";
		
		public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_sing_ts_TRANS = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
				+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2  as LADEN,"
				+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')      ";

		public static final String GET_BOX_IMPORT_box_mty_sing_ts_TRANS = " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE  in ('BA1000')  and approved_by is not null    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";
		
		public static final String GET_BOX_IMPORT_teus_mty_sing_ts_TRANS = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000')      ";
		
		public static final String GET_BOX_IMPORT_box_laden_sing_ts_TRANS = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE  in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";
		
		public static final String GET_BOX_IMPORT_teus_laden_sing_ts_TRANS = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000')       ";
		
		public static final String GET_BOX_EXPORT_box_mty_sing_ts_TRANS  = "select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where (flag::int in (1,2,3,4,5) and pod!=fpod) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";
		
		public static final String GET_BOX_EXPORT_teus_mty_sing_ts_TRANS = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where (flag::int in (1,2,3,4,5) and pod!=fpod) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null    ";
		
		public static final String GET_BOX_EXPORT_box_laden_sing_ts_TRANS = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   from loading_summary  where (flag::int in (1,2,3,4,5) and pod!=fpod) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";
		
		public static final String GET_BOX_EXPORT_teus_laden_sing_ts_TRANS = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   from loading_summary  where (flag::int in (1,2,3,4,5) and pod!=fpod) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null     ";
		
	public static final String GET_BOX_EXPORT_WITH_ROB_SLOT_KILL = " select  sum(oogSlotLoss) as oogSlotLossE from (select  COALESCE(sum(oog_slot_loss),'0') as oogSlotLoss "
			+ " from loading_summary where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' "
			+ " and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) union all  "
			+ " select COALESCE(sum(oog_slot_loss),'0') as oogSlotLoss from loading_summary where approved_by is not null "
			+ " and (voyage_id,pol,port_sequence::int) in (select v.voyage_id,from_port_id,port_sequence from voyage v "
			+ " inner join voyage_port vp on v.voyage_id = vp.voyage_id where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? "
			+ " and is_next_voyage='Y') AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_SLOT_KILL = " select sum(oogSlotLoss) as oogSlotLoss from (select COALESCE(sum(oog_slot_loss),'0') as oogSlotLoss "
			+ " from loading_summary where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=? AND SLOT_CODE='BA1000' "
			+ " and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) union all  "
			+ " select COALESCE(sum(oog_slot_loss),'0') as oogSlotLoss from loading_summary where approved_by is not null "
			+ " and (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ " where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y') "
			+ " AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";
	
	public static final String GET_BOX_IMPORT_SLOT_KILL = " select COALESCE(sum(oog_slot_loss),'0') as oogSlotLoss from loading_summary where approved_by is not null "
			+ " and voyage_id= ? and pod = ? and POD_SEQ = ? AND SLOT_CODE='BA1000' and mlo not in (select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";
	
	public static final String GET_BOX_EXPORT_SLOT_KILL = " select COALESCE(sum(oog_slot_loss),'0') as oogSlotLossE from loading_summary where voyage_id = ? and pol = ? "
			+ " and port_sequence = ? AND SLOT_CODE='BA1000' and mlo not in (select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_laden_SLOT_KILL = " select sum(oogSlotLoss) as oogSlotLoss from (select COALESCE(sum(oog_slot_loss),'0') as oogSlotLoss  "
			+ " from loading_summary where approved_by is not null and voyage_id = ? and pod = ? and POD_SEQ = ? and approved_by is not null AND SLOT_CODE in ('BA1000') "
			+ " and mlo not in (select customer_code from agency_tariff_portwise_cust_exclude where id::text = ?) ";
	
	public static final String GET_BOX_EXPORT_WITH_ROB_laden_SLOT_KILL = " select sum(oogSlotLoss) as oogSlotLossE from (select COALESCE(sum(oog_slot_loss),'0') as oogSlotLoss "
			+ " from loading_summary  where approved_by is not null and  voyage_id = ? and pol = ? and port_sequence = ? and approved_by is not null AND SLOT_CODE in ('BA1000') "
			+ " and mlo not in (select customer_code from agency_tariff_portwise_cust_exclude where id::text = ?) ";
	
	public static final String GET_BOX_IMPORT_box_SLOT_KILL = " select COALESCE(sum(oog_slot_loss),'0') as oogSlotLoss from loading_summary where approved_by is not null "
			+ " and voyage_id = ? and pod = ? and POD_SEQ = ? and approved_by is not null AND SLOT_CODE in ('BA1000') and mlo not in (select customer_code from agency_tariff_portwise_cust_exclude where id::text = ?) ";
	
	public static final String GET_BOX_EXPORT_box_SLOT_KILL = " select COALESCE(sum(oog_slot_loss),'0') as oogSlotLossE from loading_summary where voyage_id = ? and pol = ? "
			+ " and port_sequence = ? AND SLOT_CODE in ('BA1000') and approved_by is not null and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text = ?) ";

	public static final String GET_COUNT_POL_VNCMT = "select count(*) from loading_summary ls where voyage_id =? and pol= ? and port_sequence =? and pod ='VNITC'";

	public static final String GET_COUNT_POL_VNITC = "select count(*) from loading_summary ls where voyage_id =? and pol= ? and port_sequence =? and pod ='VNCMT'";

	public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_ts_TRANS_VNCMT_VNITC = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40 from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 "
			+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' =? then ((pod = 'VNCMT' and fpod = 'VNITC')) else ((pod = 'VNITC' and fpod = 'VNCMT')) end "
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
			+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' =? then ((pod = 'VNCMT' and fpod = 'VNITC')) else ((pod = 'VNITC' and fpod = 'VNCMT')) end ) t ";

	public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_ts_TRANS_VNCMT_VNITC = " select sum(MTY) as MTY  ,sum(MTY20) as MTY20, sum(MTY40) as MTY40  from ( "
			+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
			+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' =? then ((pod = 'VNCMT' and fpod = 'VNITC')) else ((pod = 'VNITC' and fpod = 'VNCMT')) end  "
			+ "  union all  "
			+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' =? then ((pod = 'VNCMT' and fpod = 'VNITC')) else ((pod = 'VNITC' and fpod = 'VNCMT')) end ) t ";

	public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_ts_TRANS_VNCMT_VNITC = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
				+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' =? then ((pod = 'VNCMT' and fpod = 'VNITC')) else ((pod = 'VNITC' and fpod = 'VNCMT')) end  "
				+ "  union all  "
				+ "  select COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' =? then ((pod = 'VNCMT' and fpod = 'VNITC')) else ((pod = 'VNITC' and fpod = 'VNCMT')) end ) t ";

	public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_ts_TRANS_VNCMT_VNITC = " select sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
				+ " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' =? then ((pod = 'VNCMT' and fpod = 'VNITC')) else ((pod = 'VNITC' and fpod = 'VNCMT')) end  "
				+ "  union all  "
				+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' =? then ((pod = 'VNCMT' and fpod = 'VNITC')) else ((pod = 'VNITC' and fpod = 'VNCMT')) end  ) t ";

	public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_ts_TRANS_VNCMT_VNITC =  "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
				+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' =? then ((pod = 'VNCMT' and fpod = 'VNITC')) else ((pod = 'VNITC' and fpod = 'VNCMT')) end "
				+ "  union all  "
				+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' =? then ((pod = 'VNCMT' and fpod = 'VNITC')) else ((pod = 'VNITC' and fpod = 'VNCMT')) end ) t ";

	public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_ts_TRANS_VNCMT_VNITC = "select sum(MTY) as MTY  ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
				+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' =? then ((pod = 'VNCMT' and fpod = 'VNITC')) else ((pod = 'VNITC' and fpod = 'VNCMT')) end "
				+ "  union all  "
				+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40 "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' =? then ((pod = 'VNCMT' and fpod = 'VNITC')) else ((pod = 'VNITC' and fpod = 'VNCMT')) end  ) t ";

	public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_ts_TRANS_VNCMT_VNITC = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
				+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,	"
				+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
				+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' =? then ((pod = 'VNCMT' and fpod = 'VNITC')) else ((pod = 'VNITC' and fpod = 'VNCMT')) end"
				+ "  union all  "
				+ "  select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,"
				+ "			COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
				+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' =? then ((pod = 'VNCMT' and fpod = 'VNITC')) else ((pod = 'VNITC' and fpod = 'VNCMT')) end ) t ";

	public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_ts_TRANS_VNCMT_VNITC =  "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
				+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,	"
				+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' =? then ((pod = 'VNCMT' and fpod = 'VNITC')) else ((pod = 'VNITC' and fpod = 'VNCMT')) end"
				+ "  union all  "
				+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,	"
				+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
				+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
				+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' =? then ((pod = 'VNCMT' and fpod = 'VNITC')) else ((pod = 'VNITC' and fpod = 'VNCMT')) end ) t ";
		
		
	public static final String GET_BOX_IMPORT_box_mty_ts_TRANS_VNCMT_VNITC = " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' =? then ((pod = 'VNCMT' and fpod = 'VNITC')) else ((pod = 'VNITC' and fpod = 'VNCMT')) end";
	
	public static final String GET_BOX_IMPORT_teus_mty_ts_TRANS_VNCMT_VNITC = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY , COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' =? then ((pod = 'VNCMT' and fpod = 'VNITC')) else ((pod = 'VNITC' and fpod = 'VNCMT')) end";
	
	public static final String GET_BOX_IMPORT_box_laden_ts_TRANS_VNCMT_VNITC = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' =? then ((pod = 'VNCMT' and fpod = 'VNITC')) else ((pod = 'VNITC' and fpod = 'VNCMT')) end";
	
	public static final String GET_BOX_IMPORT_teus_laden_ts_TRANS_VNCMT_VNITC = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' =? then ((pod = 'VNCMT' and fpod = 'VNITC')) else ((pod = 'VNITC' and fpod = 'VNCMT')) end ";
	
	public static final String GET_BOX_EXPORT_box_mty_ts_TRANS_VNCMT_VNITC  = "select COALESCE(sum(M20+M40+M45),'0') as MTY   ,COALESCE(sum(M20),'0') as MTYE20 ,"
			+ " COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where (flag::int in (1,2,3,4,5) and pod!=fpod) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' =? then ((pod = 'VNCMT' and fpod = 'VNITC')) else ((pod = 'VNITC' and fpod = 'VNCMT')) end ";
	
	public static final String GET_BOX_EXPORT_teus_mty_ts_TRANS_VNCMT_VNITC = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,"
			+ "COALESCE(sum(M20),'0') as MTYE20 ,COALESCE(sum(M40+M45),'0') as MTYE40 from loading_summary  where (flag::int in (1,2,3,4,5) and pod!=fpod) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' =? then ((pod = 'VNCMT' and fpod = 'VNITC')) else ((pod = 'VNITC' and fpod = 'VNCMT')) end ";
	
	public static final String GET_BOX_EXPORT_box_laden_ts_TRANS_VNCMT_VNITC = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40 from loading_summary  where (flag::int in (1,2,3,4,5) and pod!=fpod) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' =? then ((pod = 'VNCMT' and fpod = 'VNITC')) else ((pod = 'VNITC' and fpod = 'VNCMT')) end";
	
	public static final String GET_BOX_EXPORT_teus_laden_ts_TRANS_VNCMT_VNITC = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  from loading_summary  where (flag::int in (1,2,3,4,5) and pod!=fpod) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' =? then ((pod = 'VNCMT' and fpod = 'VNITC')) else ((pod = 'VNITC' and fpod = 'VNCMT')) end ";
	
	public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_ts_TRANS_NON_VNCMT_VNITC = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40 from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 "
			+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' = ? then ((pod = 'VNCMT' and fpod <> 'VNITC')) else ((pod = 'VNITC' and fpod <> 'VNCMT')) end "
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
			+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' = ? then ((pod = 'VNCMT' and fpod <> 'VNITC')) else ((pod = 'VNITC' and fpod <> 'VNCMT')) end ) t ";

	public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_ts_TRANS_NON_VNCMT_VNITC = " select sum(MTY) as MTY  ,sum(MTY20) as MTY20, sum(MTY40) as MTY40  from ( "
			+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
			+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' = ? then ((pod = 'VNCMT' and fpod <> 'VNITC')) else ((pod = 'VNITC' and fpod <> 'VNCMT')) end   "
			+ "  union all  "
			+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
			+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' = ? then ((pod = 'VNCMT' and fpod <> 'VNITC')) else ((pod = 'VNITC' and fpod <> 'VNCMT')) end  ) t ";

	public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_ts_TRANS_NON_VNCMT_VNITC = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   "
			+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' = ? then ((pod = 'VNCMT' and fpod <> 'VNITC')) else ((pod = 'VNITC' and fpod <> 'VNCMT')) end   "
			+ "  union all  "
			+ "  select COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
			+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' = ? then ((pod = 'VNCMT' and fpod <> 'VNITC')) else ((pod = 'VNITC' and fpod <> 'VNCMT')) end ) t ";

	public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_ts_TRANS_NON_VNCMT_VNITC = " select sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
			+ " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
			+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  and case when 'VNCMT' = ? then ((pod = 'VNCMT' and fpod <> 'VNITC')) else ((pod = 'VNITC' and fpod <> 'VNCMT')) end   "
			+ "  union all  "
			+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
			+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  and case when 'VNCMT' = ? then ((pod = 'VNCMT' and fpod <> 'VNITC')) else ((pod = 'VNITC' and fpod <> 'VNCMT')) end   ) t ";

	public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_ts_TRANS_NON_VNCMT_VNITC =  "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
			+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  and case when 'VNCMT' = ? then ((pod = 'VNCMT' and fpod <> 'VNITC')) else ((pod = 'VNITC' and fpod <> 'VNCMT')) end  "
			+ "  union all  "
			+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  and case when 'VNCMT' = ? then ((pod = 'VNCMT' and fpod <> 'VNITC')) else ((pod = 'VNITC' and fpod <> 'VNCMT')) end  ) t ";

public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_ts_TRANS_NON_VNCMT_VNITC = "select sum(MTY) as MTY  ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
			+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
			+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  and case when 'VNCMT' = ? then ((pod = 'VNCMT' and fpod <> 'VNITC')) else ((pod = 'VNITC' and fpod <> 'VNCMT')) end  "
			+ "  union all  "
			+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40 "
			+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  and case when 'VNCMT' = ? then ((pod = 'VNCMT' and fpod <> 'VNITC')) else ((pod = 'VNITC' and fpod <> 'VNCMT')) end   ) t ";

public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_ts_TRANS_NON_VNCMT_VNITC = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
			+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,	"
			+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
			+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  and case when 'VNCMT' = ? then ((pod = 'VNCMT' and fpod <> 'VNITC')) else ((pod = 'VNITC' and fpod <> 'VNCMT')) end  "
			+ "  union all  "
			+ "  select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,"
			+ "			COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
			+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
			+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  and case when 'VNCMT' = ? then ((pod = 'VNCMT' and fpod <> 'VNITC')) else ((pod = 'VNITC' and fpod <> 'VNCMT')) end   ) t ";

public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_ts_TRANS_NON_VNCMT_VNITC =  "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
			+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,	"
			+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
			+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  and case when 'VNCMT' = ? then ((pod = 'VNCMT' and fpod <> 'VNITC')) else ((pod = 'VNITC' and fpod <> 'VNCMT')) end  "
			+ "  union all  "
			+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,	"
			+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
			+ " from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
			+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)  and case when 'VNCMT' = ? then ((pod = 'VNCMT' and fpod <> 'VNITC')) else ((pod = 'VNITC' and fpod <> 'VNCMT')) end   ) t ";
	

public static final String GET_BOX_IMPORT_box_mty_ts_TRANS_NON_VNCMT_VNITC = " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' = ? then ((pod = 'VNCMT' and fpod <> 'VNITC')) else ((pod = 'VNITC' and fpod <> 'VNCMT')) end";

public static final String GET_BOX_IMPORT_teus_mty_ts_TRANS_NON_VNCMT_VNITC = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY , COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' = ? then ((pod = 'VNCMT' and fpod <> 'VNITC')) else ((pod = 'VNITC' and fpod <> 'VNCMT')) end ";

public static final String GET_BOX_IMPORT_box_laden_ts_TRANS_NON_VNCMT_VNITC = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' = ? then ((pod = 'VNCMT' and fpod <> 'VNITC')) else ((pod = 'VNITC' and fpod <> 'VNCMT')) end";

public static final String GET_BOX_IMPORT_teus_laden_ts_TRANS_NON_VNCMT_VNITC = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where (flag::int in (1,2,3,4,5) and pod!=fpod) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' = ? then ((pod = 'VNCMT' and fpod <> 'VNITC')) else ((pod = 'VNITC' and fpod <> 'VNCMT')) end ";

public static final String GET_BOX_EXPORT_box_mty_ts_TRANS_NON_VNCMT_VNITC  = "select COALESCE(sum(M20+M40+M45),'0') as MTY   ,COALESCE(sum(M20),'0') as MTYE20 ,"
		+ " COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where (flag::int in (1,2,3,4,5) and pod!=fpod) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' = ? then ((pod = 'VNCMT' and fpod <> 'VNITC')) else ((pod = 'VNITC' and fpod <> 'VNCMT')) end ";

public static final String GET_BOX_EXPORT_teus_mty_ts_TRANS_NON_VNCMT_VNITC = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,"
		+ "COALESCE(sum(M20),'0') as MTYE20 ,COALESCE(sum(M40+M45),'0') as MTYE40 from loading_summary  where (flag::int in (1,2,3,4,5) and pod!=fpod) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' = ? then ((pod = 'VNCMT' and fpod <> 'VNITC')) else ((pod = 'VNITC' and fpod <> 'VNCMT')) end ";

public static final String GET_BOX_EXPORT_box_laden_ts_TRANS_NON_VNCMT_VNITC = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40 from loading_summary  where (flag::int in (1,2,3,4,5) and pod!=fpod) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' = ? then ((pod = 'VNCMT' and fpod <> 'VNITC')) else ((pod = 'VNITC' and fpod <> 'VNCMT')) end";

public static final String GET_BOX_EXPORT_teus_laden_ts_TRANS_NON_VNCMT_VNITC = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  from loading_summary  where (flag::int in (1,2,3,4,5) and pod!=fpod) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and case when 'VNCMT' = ? then ((pod = 'VNCMT' and fpod <> 'VNITC')) else ((pod = 'VNITC' and fpod <> 'VNCMT')) end ";

public static final String GET_SLOT_KILL_APPLICABLE_PORTS = " select port from slot_kill_applicable_port ";

public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_sing_MAPTM_SPECIAL = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
		+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=? and approved_by is not null  AND SLOT_CODE in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_sing_MAPTM_SPECIAL = " select sum(MTY) as MTY,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
		+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000') and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_sing_MAPTM_SPECIAL = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
		+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')     and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_sing_MAPTM_SPECIAL = "select  sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
		+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,"
		+ " COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000') and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_sing_MAPTM_SPECIAL = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
		+ " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40   "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_sing_MAPTM_SPECIAL = "select sum(MTY) as MTY ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
		+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000') and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_sing_MAPTM_SPECIAL = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
		+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,"
		+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000')    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_sing_MAPTM_SPECIAL = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
		+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2  as LADEN,"
		+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000') and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_box_mty_sing_MAPTM_SPECIAL = " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE  in ('BA1000')  and approved_by is not null    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_teus_mty_sing_MAPTM_SPECIAL = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000') and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_box_laden_sing_MAPTM_SPECIAL = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE  in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_teus_laden_sing_MAPTM_SPECIAL = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000') and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_box_mty_sing_MAPTM_SPECIAL  = "select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_teus_mty_sing_MAPTM_SPECIAL = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_box_laden_sing_MAPTM_SPECIAL = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_teus_laden_sing_MAPTM_SPECIAL = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_sing_ts_MAPTM_SPECIAL = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
		+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
		+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=? and approved_by is not null  AND SLOT_CODE in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_sing_ts_MAPTM_SPECIAL = " select sum(MTY) as MTY,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
		+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
		+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000') and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_sing_ts_MAPTM_SPECIAL = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
		+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
		+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and(flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')     and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_sing_ts_MAPTM_SPECIAL = "select  sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
		+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,"
		+ " COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
		+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000') and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_sing_ts_MAPTM_SPECIAL = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
		+ " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40   "
		+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_sing_ts_MAPTM_SPECIAL = "select sum(MTY) as MTY ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
		+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
		+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000') and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_sing_ts_MAPTM_SPECIAL = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
		+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,"
		+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
		+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000')    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S'  ";

public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_sing_ts_MAPTM_SPECIAL = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
		+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2  as LADEN,"
		+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
		+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000') and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_box_mty_sing_ts_MAPTM_SPECIAL = " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE  in ('BA1000')  and approved_by is not null    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_teus_mty_sing_ts_MAPTM_SPECIAL = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000') and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_box_laden_sing_ts_MAPTM_SPECIAL = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE  in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_teus_laden_sing_ts_MAPTM_SPECIAL = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000') and special = 'AGENCY COMM FOR T/S'  ";

public static final String GET_BOX_EXPORT_box_mty_sing_ts_MAPTM_SPECIAL  = "select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where (flag::int>1 or (flag::int=1 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_teus_mty_sing_ts_MAPTM_SPECIAL = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where (flag::int>1 or (flag::int=1 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_box_laden_sing_ts_MAPTM_SPECIAL = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   from loading_summary  where (flag::int>1 or (flag::int=1 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_teus_laden_sing_ts_MAPTM_SPECIAL = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   from loading_summary  where (flag::int>1 or (flag::int=1 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_MAPTM_SPECIAL = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40 from ( "
		+ " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' "
		+ "  union all  "
		+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
		+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
		+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ) t ";

public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_MAPTM_SPECIAL = " select sum(MTY) as MTY  ,sum(MTY20) as MTY20, sum(MTY40) as MTY40  from ( "
		+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' "
		+ "  union all  "
		+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
		+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
		+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ) t ";

public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_MAPTM_SPECIAL = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
		+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' "
		+ "  union all  "
		+ "  select COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
		+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
		+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ) t ";

public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_MAPTM_SPECIAL = " select sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
		+ " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' "
		+ "  union all  "
		+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
		+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
		+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ) t ";

public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_MAPTM_SPECIAL = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
		+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' "
		+ "  union all  "
		+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
		+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
		+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ) t ";

public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_MAPTM_SPECIAL = "select sum(MTY) as MTY  ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
		+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' "
		+ "  union all  "
		+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40 "
		+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
		+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ) t ";

public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_MAPTM_SPECIAL = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
		+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,	"
		+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
		+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' "
		+ "  union all  "
		+ "  select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,"
		+ "			COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
		+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
		+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
		+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ) t ";

public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_MAPTM_SPECIAL = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
		+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,	"
		+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' "
		+ "  union all  "
		+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,	"
		+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
		+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
		+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ) t ";

public static final String GET_BOX_IMPORT_box_mty_MAPTM_SPECIAL = " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_teus_mty_MAPTM_SPECIAL = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY , COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_box_laden_MAPTM_SPECIAL = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_teus_laden_MAPTM_SPECIAL = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_box_mty_MAPTM_SPECIAL  = "select COALESCE(sum(M20+M40+M45),'0') as MTY   ,COALESCE(sum(M20),'0') as MTYE20 ,"
		+ " COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_teus_mty_MAPTM_SPECIAL = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,"
		+ "COALESCE(sum(M20),'0') as MTYE20 ,COALESCE(sum(M40+M45),'0') as MTYE40 from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_box_laden_MAPTM_SPECIAL = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40 from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_teus_laden_MAPTM_SPECIAL = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_ts_MAPTM_SPECIAL = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40 from ( "
		+ " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 "
		+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' "
		+ "  union all  "
		+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
		+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
		+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ) t ";

public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_ts_MAPTM_SPECIAL = " select sum(MTY) as MTY  ,sum(MTY20) as MTY20, sum(MTY40) as MTY40  from ( "
		+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
		+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' "
		+ "  union all  "
		+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
		+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
		+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ) t ";

public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_ts_MAPTM_SPECIAL = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
		+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   "
		+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' "
		+ "  union all  "
		+ "  select COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
		+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
		+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ) t ";

public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_ts_MAPTM_SPECIAL = " select sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
		+ " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
		+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' "
		+ "  union all  "
		+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
		+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
		+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ) t ";

public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_ts_MAPTM_SPECIAL = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
		+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
		+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' "
		+ "  union all  "
		+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
		+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
		+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ) t ";

public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_ts_MAPTM_SPECIAL = "select sum(MTY) as MTY  ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
		+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
		+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' "
		+ "  union all  "
		+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40 "
		+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
		+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ) t ";

public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_ts_MAPTM_SPECIAL = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
		+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,	"
		+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
		+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
		+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' "
		+ "  union all  "
		+ "  select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,"
		+ "			COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
		+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
		+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
		+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ) t ";

public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_ts_MAPTM_SPECIAL = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
		+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,	"
		+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
		+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' "
		+ "  union all  "
		+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,	"
		+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
		+ " from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
		+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ) t ";

public static final String GET_BOX_IMPORT_box_mty_ts_MAPTM_SPECIAL = " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_teus_mty_ts_MAPTM_SPECIAL = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY , COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_box_laden_ts_MAPTM_SPECIAL = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_teus_laden_ts_MAPTM_SPECIAL = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where (flag::int>1 or (flag::int=1 and pod!=fpod)) and approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_box_mty_ts_MAPTM_SPECIAL  = "select COALESCE(sum(M20+M40+M45),'0') as MTY   ,COALESCE(sum(M20),'0') as MTYE20 ,"
		+ " COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where (flag::int>1 or (flag::int=1 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_teus_mty_ts_MAPTM_SPECIAL = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,"
		+ "COALESCE(sum(M20),'0') as MTYE20 ,COALESCE(sum(M40+M45),'0') as MTYE40 from loading_summary  where (flag::int>1 or (flag::int=1 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_box_laden_ts_MAPTM_SPECIAL = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40 from loading_summary  where (flag::int>1 or (flag::int=1 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_teus_laden_ts_MAPTM_SPECIAL = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  from loading_summary  where (flag::int>1 or (flag::int=1 and pod!=fpod)) and voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BERTHED_SAILED_DIFFERENCE = "SELECT COALESCE((SELECT (vdh.vessel_sailed::date - vah.berthed::date) + 1 FROM vessel_arrival_hdr vah JOIN vessel_departure_hdr vdh ON vah.voyage_id = vdh.voyage_no AND vah.to_port = vdh.port_id AND vah.port_sequence = vdh.port_sequence WHERE vdh.voyage_no = ? AND vdh.port_id = ? AND vdh.port_sequence = ? LIMIT 1), 0)";


public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_ts_MAPTM_SPECIAL_1ST_JUN = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40 from ( "
		+ " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)"
		+ "  union all  "
		+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
		+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
		+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ) t ";
		
public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_ts_MAPTM_SPECIAL_1ST_JUN = " select sum(MTY) as MTY  ,sum(MTY20) as MTY20, sum(MTY40) as MTY40  from ( "
		+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40   "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
		+ "  union all  "
		+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
		+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
		+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000'  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) ) t ";

public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_ts_MAPTM_SPECIAL_1ST_JUN = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
		+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) "
		+ "  union all  "
		+ "  select COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
		+ " from loading_summary   where  approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
		+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";

public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_ts_MAPTM_SPECIAL_1ST_JUN = " select sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
		+ " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)"
		+ "  union all  "
		+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
		+ " from loading_summary   where approved_by is not null and  (voyage_id,pod,pod_seq::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
		+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)) t ";
	
public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_ts_MAPTM_SPECIAL_1ST_JUN = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
		+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' "
		+ "  union all  "
		+ "  select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
		+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
		+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ) t ";


public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_ts_MAPTM_SPECIAL_1ST_JUN = "select sum(MTY) as MTY  ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40  from ( "
		+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' "
		+ "  union all  "
		+ "  select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40 "
		+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
		+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ) t ";


public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_ts_MAPTM_SPECIAL_1ST_JUN = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
		+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,	"
		+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
		+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' "
		+ "  union all  "
		+ "  select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,"
		+ "			COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,"
		+ "COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
		+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
		+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ) t ";

public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_ts_MAPTM_SPECIAL_1ST_JUN = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
		+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,	"
		+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' "
		+ "  union all  "
		+ "  select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,	"
		+ "		COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
		+ " from loading_summary   where approved_by is not null and  (voyage_id,pol,port_sequence::int) in (  select v.voyage_id,from_port_id,port_sequence from voyage v inner join voyage_port vp on v.voyage_id=vp.voyage_id "
		+ "  where v.voyage_id in (select pre_voyage from voyage where voyage_id=?) and from_port_id=? and is_next_voyage='Y')   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ) t ";


public static final String GET_BOX_IMPORT_box_mty_ts_MAPTM_SPECIAL_1ST_JUN = " select COALESCE(sum(M20+M40+M45),'0') as MTY  ,COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

public static final String GET_BOX_IMPORT_teus_mty_ts_MAPTM_SPECIAL_1ST_JUN = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY , COALESCE(sum(M20),'0') as MTY20 ,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

public static final String GET_BOX_IMPORT_box_laden_ts_MAPTM_SPECIAL_1ST_JUN = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";

public static final String GET_BOX_IMPORT_teus_laden_ts_MAPTM_SPECIAL_1ST_JUN = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";


public static final String GET_BOX_EXPORT_box_mty_ts_MAPTM_SPECIAL_1ST_JUN  = "select COALESCE(sum(M20+M40+M45),'0') as MTY   ,COALESCE(sum(M20),'0') as MTYE20 ,"
		+ " COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where  voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_teus_mty_ts_MAPTM_SPECIAL_1ST_JUN = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,"
		+ "COALESCE(sum(M20),'0') as MTYE20 ,COALESCE(sum(M40+M45),'0') as MTYE40 from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";


public static final String GET_BOX_EXPORT_box_laden_ts_MAPTM_SPECIAL_1ST_JUN = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40 from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";


public static final String GET_BOX_EXPORT_teus_laden_ts_MAPTM_SPECIAL_1ST_JUN = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE='BA1000' and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";


public static final String GET_BOX_IMPORT_WITH_ROB_mty_box_sing_ts_MAPTM_SPECIAL_1ST_JUN = " select sum(MTY) as MTY ,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
		+ " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=? and approved_by is not null  AND SLOT_CODE in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";


public static final String GET_BOX_IMPORT_WITH_ROB_mty_teus_sing_ts_MAPTM_SPECIAL_1ST_JUN = " select sum(MTY) as MTY,sum(MTY20) as MTY20, sum(MTY40) as MTY40   from ( "
		+ " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')";


public static final String GET_BOX_IMPORT_WITH_ROB_laden_box_sing_ts_MAPTM_SPECIAL_1ST_JUN = " select  sum(LADEN) as LADEN,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40  from ( "
		+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  "
		+ " from loading_summary   where  approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')     and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?)";


public static final String GET_BOX_IMPORT_WITH_ROB_laden_teus_sing_ts_MAPTM_SPECIAL_1ST_JUN = "select  sum(LADEN) as LADEN ,sum(LADENIMP20) as LADENIMP20,  sum(LADENIMP40) as LADENIMP40 from ( "
		+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN ,"
		+ " COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40 "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null AND SLOT_CODE in ('BA1000')";

public static final String GET_BOX_EXPORT_WITH_ROB_mty_box_sing_ts_MAPTM_SPECIAL_1ST_JUN = "select sum(MTY) as MTY,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
		+ " select COALESCE(sum(M20+M40+M45),'0') as MTY,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40   "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000')  and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";


public static final String GET_BOX_EXPORT_WITH_ROB_mty_teus_sing_ts_MAPTM_SPECIAL_1ST_JUN = "select sum(MTY) as MTY ,sum(MTYE20) as MTYE20, sum(MTYE40) as MTYE40   from ( "
		+ " select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2 as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000') and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_WITH_ROB_laden_box_sing_ts_MAPTM_SPECIAL_1ST_JUN = "select  sum(LADEN) as LADEN ,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40 from ( "
		+ " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN ,"
		+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=? and approved_by is not null  AND SLOT_CODE in ('BA1000')    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S'  ";

public static final String GET_BOX_EXPORT_WITH_ROB_laden_teus_sing_ts_MAPTM_SPECIAL_1ST_JUN = "select  sum(LADEN) as LADEN,sum(LADENEXP20) as LADENEXP20,  sum(LADENEXP40) as LADENEXP40  from ( "
		+ " select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2  as LADEN,"
		+ "COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40  "
		+ " from loading_summary   where approved_by is not null and  voyage_id= ? and pol=? and port_sequence=?  and approved_by is not null AND SLOT_CODE in ('BA1000') and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_box_mty_sing_ts_MAPTM_SPECIAL_1ST_JUN = " select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?   AND SLOT_CODE  in ('BA1000')  and approved_by is not null    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_teus_mty_sing_ts_MAPTM_SPECIAL_1ST_JUN = " select  COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY  ,COALESCE(sum(M20),'0') as MTY20,COALESCE(sum(M40+M45),'0') as MTY40 from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000') and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_box_laden_sing_ts_MAPTM_SPECIAL_1ST_JUN = " select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40   from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE  in ('BA1000')   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_IMPORT_teus_laden_sing_ts_MAPTM_SPECIAL_1ST_JUN = " select  COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENIMP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENIMP40  from loading_summary   where approved_by is not null and  voyage_id= ? and pod=? and POD_SEQ=?  and approved_by is not null   AND SLOT_CODE in ('BA1000') and special = 'AGENCY COMM FOR T/S'  ";

public static final String GET_BOX_EXPORT_box_mty_sing_ts_MAPTM_SPECIAL_1ST_JUN  = "select COALESCE(sum(M20+M40+M45),'0') as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null    and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_teus_mty_sing_ts_MAPTM_SPECIAL_1ST_JUN = "select COALESCE(sum(M20),'0')+ COALESCE(sum(M40+M45),'0')*2  as MTY ,COALESCE(sum(M20),'0') as MTYE20,COALESCE(sum(M40+M45),'0') as MTYE40  from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_box_laden_sing_ts_MAPTM_SPECIAL_1ST_JUN = "select  COALESCE(sum(D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40),'0') as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null   and mlo not in ( select customer_code from agency_tariff_portwise_cust_exclude where id::text  =?) and special = 'AGENCY COMM FOR T/S' ";

public static final String GET_BOX_EXPORT_teus_laden_sing_ts_MAPTM_SPECIAL_1ST_JUN = "select COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') +COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0')*2 as LADEN,COALESCE(sum(D20+R20+OOG20+RI20+FLEXI_20+IMCO_20),'0') as LADENEXP20,COALESCE(sum(D40+D45+R40+OOG40+RI40+FLEXI_40+IMCO_40),'0') as LADENEXP40   from loading_summary  where voyage_id= ? and pol=? and port_sequence=? AND SLOT_CODE in ('BA1000')  and approved_by is not null and special = 'AGENCY COMM FOR T/S' ";


}
