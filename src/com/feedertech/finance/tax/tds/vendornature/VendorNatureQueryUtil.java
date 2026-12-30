package com.feedertech.finance.tax.tds.vendornature;

public class VendorNatureQueryUtil {
	final static String GET_TDSNATURE = "select TDS_NAT_ID as id,TDS_NATURE as text from TDS_NATURE_MASTER order by TDS_NATURE";

	final static String GET_VENDOR = "select VENDOR_CODE as id,VENDOR_NAME as text from VENDOR_MASTER order by VENDOR_NAME";

	final static String GENERATE_VENDORNATURE_ID = "SELECT CASE WHEN MAX(TDS_REL_ID) IS NULL  THEN 'VN0001' ELSE "
			+" rpad(MAX(TDS_REL_ID),2,'VN')|| lpad(cast(cast((SUBSTRING(MAX(TDS_REL_ID),5)) as int)+1  as text),5,'0') END FROM  TDS_VENDOR_NATURE";

	final static String SAVE_VENDORNATURE = "INSERT INTO TDS_VENDOR_NATURE (TDS_REL_ID,TDS_VENDOR,TDS_NATURE,TDS_VENDOR_TYPE," + "TDS_DESC,CREATED_BY,CREATED_DT) " + "VALUES (?,?,?,?,?,?,now())";

	final static String GET_VENDORNATURE_LIST = "SELECT A.TDS_REL_ID as vendorNatureCode, a.tds_desc as description,B.VENDOR_NAME as vendorName,C.TDS_NATURE,CASE A.TDS_VENDOR_TYPE WHEN 'C' THEN 'Company' WHEN 'I' THEN 'Individual' END as tdsNatureType FROM TDS_VENDOR_NATURE A,VENDOR_MASTER B,TDS_NATURE_MASTER C WHERE A.TDS_VENDOR=B.VENDOR_CODE AND A.TDS_NATURE=C.TDS_NAT_ID";

	final static String EDIT_VENDORNATURE = "select TDS_REL_ID as vendorNatureCode,TDS_VENDOR as vendorCode,TDS_NATURE as tdsNatureCode,TDS_VENDOR_TYPE as tdsNatureType,TDS_DESC as description from TDS_VENDOR_NATURE where TDS_REL_ID=?";

	final static String UPDATE_VENDORNATURE = "update TDS_VENDOR_NATURE set TDS_VENDOR=?,TDS_NATURE=?," + "TDS_VENDOR_TYPE=?,TDS_DESC=?,MODIFIED_BY=?,MODIFIED_DT=now() where TDS_REL_ID=?";

	final static String DELETE_VENDORNATURE = "delete from TDS_VENDOR_NATURE where TDS_REL_ID=? ";

	final static String vendorstatusquery = "select * from TDS_VENDOR_NATURE WHERE TDS_VENDOR=? and TDS_NATURE=?";
}
