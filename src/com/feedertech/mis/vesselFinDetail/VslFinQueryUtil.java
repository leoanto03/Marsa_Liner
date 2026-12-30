package com.feedertech.mis.vesselFinDetail;

public class VslFinQueryUtil {

	public static String onloadlist=" SELECT distinct vsl_financial_template_hdr_id vslFinancialTemplateHdrId, vessel_name vesselName, country_build countryBuild, homogeneoud_intake_14t homogeneoudIntake14t,        sector, yard_tier yardTier, eco, size, gear, efficiency, year_of_build yearOfBuild,        dwt_capacity dwtCapacity, scrubber_fitted scrubberFitted, ice_class iceClass, rf_capacity rfCapacity, downloaded_by downloadedBy,        downloaded_dt downloadedDt, downloaded_for downloadedFor, msi_base_case msiBaseCase, created_by createdBy, created_dt createdDt  FROM vsl_financial_template_hdr order by created_dt desc,vessel_name ";

	public static String INSERT_HEADER = "INSERT INTO vsl_financial_template_hdr( vessel_name, country_build, homogeneoud_intake_14t,      sector, yard_tier, eco, size, gear, efficiency, year_of_build,       dwt_capacity, scrubber_fitted, ice_class, rf_capacity, downloaded_by,         downloaded_dt, downloaded_for, msi_base_case, created_by, created_dt)    VALUES (?, ?, ?,    ?, ?, ?, ?, ?, ?, ?,   ?, ?, ?, ?, ?,    ?, ?, ?, ?, now()) returning vsl_financial_template_hdr_id";
	
	public static String INSERT_QTRLY = "INSERT INTO vsl_financial_template_qtly_dtl(          vsl_financial_template_hdr_id,      qtrly, fair_mrkt_value, yr1_tc_rate, created_by, created_dt) "
			+ "   VALUES (?,    ?, ?, ?, ?,now()) ";
	
	public static String INSERT_ANNL = "INSERT INTO vsl_financial_template_anual_dtl(    vsl_financial_template_hdr_id,           ann_year, new_bild_cntrct_price, yr_0_old_price, yr_5_old_price,           yr_10_old_price, yr_15_old_price, yr_20_old_price, scrap_price,             yr_1_tc_rate, operating_costs, created_by, created_dt)    VALUES (?,    ?, ?, ?, ?,       ?, ?, ?, ?,         ?, ?, ?, now())";
	
	public static String INSERT_PRJCT = "INSERT INTO vsl_financial_template_prjct_dtl(     vsl_financial_template_hdr_id,        ann_year, age, fair_mrkt_value, yr1_tc_rate, operating_costs,        created_by, created_dt)    VALUES (?,        ?, ?, ?, ?, ?,        ?, now()) ";
	
	public static String EDIT_HDR = "SELECT distinct vsl_financial_template_hdr_id vslFinancialTemplateHdrId, vessel_name vesselName, country_build countryBuild, homogeneoud_intake_14t homogeneoudIntake14t,        sector, yard_tier yardTier, eco, size, gear, efficiency, year_of_build yearOfBuild,        dwt_capacity dwtCapacity, scrubber_fitted scrubberFitted, ice_class iceClass, rf_capacity rfCapacity, downloaded_by downloadedBy,        downloaded_dt downloadedDt, downloaded_for downloadedFor, msi_base_case msiBaseCase, created_by createdBy, created_dt createdDt  FROM vsl_financial_template_hdr where vsl_financial_template_hdr_id=? order by created_dt desc,vessel_name ";
	
	public static String EDIT_ANN_DTL = "select distinct   va.vsl_financial_template_hdr_id vslFinancialTemplateHdrId,           va.ann_year annYear, va.new_bild_cntrct_price newBildCntrctPrice, va.yr_0_old_price yr0OldPrice, va.yr_5_old_price yr5OldPrice,           va.yr_10_old_price yr10OldPrice, va.yr_15_old_price yr15OldPrice, va.yr_20_old_price yr20OldPrice, va.scrap_price scrapPrice,             va.yr_1_tc_rate yr1TcRate, va.operating_costs operatingCosts,   vp.age, vp.fair_mrkt_value fairMrktValue, vp.yr1_tc_rate yr1TcRateVp, vp.operating_costs operatingCostsVp from vsl_financial_template_anual_dtl va join vsl_financial_template_prjct_dtl vp on va.vsl_financial_template_hdr_id=vp.vsl_financial_template_hdr_id and va.ann_year=vp.ann_year and va.vsl_financial_template_hdr_id=? order by va.ann_year ";
	
	public static String EDIT_QTRLY_DTL = "select vsl_financial_template_hdr_id vslFinancialTemplateHdrId,  vsl_financial_template_qtly_dtl_id vslFinancialTemplateQtlyDtlId, qtrly qtrly, fair_mrkt_value fairMrktValue, yr1_tc_rate yr1TcRate from vsl_financial_template_qtly_dtl where   vsl_financial_template_hdr_id =? order by vsl_financial_template_qtly_dtl_id,qtrly";
	
	public static String DELETE_PRJCT = "delete from vsl_financial_template_prjct_dtl where vsl_financial_template_hdr_id =?";

	public static String DELETE_ANNUAL = "delete from vsl_financial_template_anual_dtl where vsl_financial_template_hdr_id =?";

	public static String DELETE_QTRLY = "delete from vsl_financial_template_qtly_dtl where vsl_financial_template_hdr_id =?";

	public static String DELETE_HDR = "delete from vsl_financial_template_hdr where vsl_financial_template_hdr_id =?";

	
}
