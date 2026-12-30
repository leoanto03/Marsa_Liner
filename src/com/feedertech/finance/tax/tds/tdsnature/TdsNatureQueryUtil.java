package com.feedertech.finance.tax.tds.tdsnature;

public class TdsNatureQueryUtil {
	final static String SAVE_TDSNATURE = "INSERT INTO TDS_NATURE_MASTER (TDS_NAT_ID,TDS_NATURE,TDS_SECTION,TDS_TAX_CMPY," + "TDS_TAX_INDIV,TDS_SUR_CMPY,TDS_SUR_INDIV,TDS_EC_CMPY,TDS_EC_INDIV,CREATED_BY,CREATED_DT) " + "VALUES (?,?,?,?,?,?,?,?,?,?,current_timestamp)";

	final static String GENERATE_TDSNATURE_ID = "SELECT CASE WHEN MAX(TDS_NAT_ID) IS NULL THEN 'NA0001' ELSE rpad(max(TDS_NAT_ID),2,'NA')||lpad(cast(cast((substring(MAX(TDS_NAT_ID),4)) as int)+1 as text),4,'0') END FROM TDS_NATURE_MASTER";

	final static String TDSNATURE_LIST = "SELECT TDS_NAT_ID as natureCode,TDS_NATURE as nature,TDS_SECTION as section FROM  TDS_NATURE_MASTER order by TDS_NAT_ID desc";

	final static String naturesquery = "select TDS_NAT_ID,TDS_NATURE from TDS_NATURE_MASTER";

	final static String sectionqury = "select TDS_SECTION from TDS_NATURE_MASTER";

	final static String searchquery = "SELECT TDS_NAT_ID,TDS_NATURE,TDS_SECTION FROM TDS_NATURE_MASTER";

	final static String EDIT_TDSNATURE = "SELECT TDS_NAT_ID as natureCode,TDS_NATURE as nature,TDS_SECTION as section,TDS_TAX_CMPY as companyTax," + " TDS_TAX_INDIV as individualTax,TDS_SUR_CMPY as companySurcharge,TDS_SUR_INDIV as individualSurcharge ,TDS_EC_CMPY as companyEduCess,TDS_EC_INDIV as individualEduCess " + " FROM TDS_NATURE_MASTER where TDS_NAT_ID=?";

	final static String UPDATE_TDSNATURE = "update TDS_NATURE_MASTER set TDS_NATURE=?,TDS_SECTION=?,TDS_TAX_CMPY=?," + "TDS_TAX_INDIV=?,TDS_SUR_CMPY=?,TDS_SUR_INDIV=?,TDS_EC_CMPY=?,TDS_EC_INDIV=?," + "MODIFIED_BY=?,MODIFIED_DT=current_timestamp where TDS_NAT_ID=?";

	final static String DELETE_TDSNATURE = "delete from tds_nature_master where TDS_NAT_ID=?";

}
