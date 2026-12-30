package com.feedertech.finance.transaction.jvaccounts.swapAccounting;

public class JVSwapAccountingQueryUtil {

	public static final String GET_SWAP_HDR_LIST = "select s.SWAP_ACCT_CODE swapCode,m.MLO_NAME customerName,e.payer_name payerName,s.VOYAGE_CODE voyageCode ,to_char(SWAP_ACCT_DT, 'dd/mm/yyyy') swapDate,s.CURRENCY currencyCode,s.EXCHANGE_RATE exRate from mlo_master m,payer_master e,swap_acct_hdr s,voyage v where s.VOYAGE_CODE=v.VOYAGE_ID and s.MLO_CODE=m.MLO_CODE and s.PAYER_CODE=e.payer_code order by s.SWAP_ACCT_CODE desc";

	//public static final String GET_CUSTOMER_LIST = "SELECT MM.MLO_Name customerName,MM.MLO_CODE customerCode,MMD.PAYER_ID payerCode, MMPN.MLO_NAME as payerName,CM.currency_name as currencyName, CM.currency_code as currencyCode, MM.MLO_EXG_RATE as exRate from MLO_MASTER MM, MLO_MASTER_DTL MMD, MLO_MASTER MMPN , currency_master CM where MMD.PAYER_ID=MMPN.MLO_CODE and MM.MLO_CODE=MMD.MLO_CODE and MM.MLO_CURR_CODE = CM.currency_code and rownum<21 order by MM.MLO_Name";
	
	public static final String GET_CUSTOMER_LIST = "SELECT MM.MLO_Name customerName,MM.MLO_CODE customerCode,MMD.PAYER_ID payerCode, MMPN.payer_name as payerName,CM.currency_name as currencyName, CM.currency_code as currencyCode, MM.MLO_EXG_RATE as exRate from MLO_MASTER MM, MLO_MASTER_DTL MMD, payer_master MMPN , currency_master CM where MMD.PAYER_ID=MMPN.payer_code and MM.MLO_CODE=MMD.MLO_CODE and MM.MLO_CURR_CODE = CM.currency_code order by MM.MLO_Name";

	public static final String GET_VOYAGE_LIST = "select distinct a.SSF_VOYAGE voyageCode ,a.swap_hdr_code swapCode from SWAP_PORT_PAIR a,SWAP_DECLARATION b where b.SWAP_CODE=a.SWAP_HDR_CODE and b.active='Y' order by a.SSF_VOYAGE";

	public static final String GET_SWAP_VOYAGE_LIST = "select distinct(a.swap_voyage) lswapVoyage,a.swap_hdr_code swapCode from  swap_port_pair a,SWAP_DECLARATION b where b.SWAP_CODE=a.SWAP_HDR_CODE and b.active='Y' order by swap_voyage";

	public static final String GET_SWAP_PORT_LIST = "select distinct(FROM_PORT_ID) lswapPort from voyage_port order by FROM_PORT_ID";

	public static final String GET_SWAP_SLOT_LIST = "select mlo_code lswapSlotCode,mlo_name lswapSlotName from mlo_master where mlo_type='S' order by mlo_name";

	public static final String GET_SWAP_VOYAGE_VOLUME = "select swap_vol,swap_wt from swap_port_pair where ssf_voyage=? and swap_voyage=? and pol=? and pod=? and slot_code=? and swap_hdr_code=?";

	public static final String GET_SWAP_ACTUAL_VOLUME = "select c.CONTAINER_TYPE,a.QUANTITY,b.GROSS_WEIGHT from loading_container_type a,bill_of_lading_hdr b,container_type c where b.BL_NO in (?) and b.LOADING_NO=a.LOADING_ID and a.CONTAINER_TYPE_ID = c.CONTAINER_TYPE_ID";

	public static final String GET_SWAP_TOTAL = "select a.RATE from swap_charges a,swap_port_pair b where b.SSF_VOYAGE= ? and b.SWAP_VOYAGE= ? and b.POL= ? and b.POD= ? and b.SLOT_CODE= ? and b.SWAP_DTL_ID=a.SPP_ID and a.SURCHARGE_ID='SC0001' and a.CONTAINER_TYPE_ID='11' ";
	
	public static final String GET_SWAP_TOTAL1 = "select a.d20 from swap_charges a,swap_port_pair b where b.SSF_VOYAGE= ? and b.SWAP_VOYAGE= ? and b.POL= ? and b.POD= ? and b.SLOT_CODE= ? and b.SWAP_DTL_ID=a.SWAP_DTL_ID and a.SURCHARGE_ID='SC0001' ";

	public static final String SAVE_SWAP_RATE = "insert into SWAP_ACCT_RATE (SWAP_ACCT_DTL_CODE,sl_no,LADEN_RATE,EMPTY_RATE) values (?,?,?,?)";

	public static final String SAVE_SWAP_HDR = "insert into SWAP_ACCT_HDR (SWAP_ACCT_CODE,MLO_CODE,PAYER_CODE,SWAP_ACCT_DT,VOYAGE_CODE,CURRENCY,EXCHANGE_RATE,CREATED_DT,CREATED_BY)values(?,?,?,to_date(?,'DD-MM-YY'),?,?,?,now(),?)";

	public static final String SAVE_SWAP_DTL = "insert into SWAP_ACCT_DTL (SWAP_ACCT_DTL_CODE,SWAP_ACCT_CODE,SWAP_VOYAGE_CODE,POL,POD,SLOT,BL_NO,SWAP_VOLUME,SWAP_WEIGHT,D20,D40,M20,M40,TOTAL,ACTUAL_WT,DIFF_WEIGHT,DIFF_VOLUME,LADEN,EMPTY,AMT_USD,AMT_LOCAL,SL_NO) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String SWAP_CODE = "SELECT CASE WHEN MAX(SWAP_ACCT_CODE) IS NULL THEN 'SW00001'  ELSE rpad(to_char(rPAD('SW',2)),2) ||lpad(to_char(MAX(TO_NUMBER(SUBSTR(SWAP_ACCT_CODE,4))+1)),5,0) END  FROM SWAP_ACCT_HDR";
	
	public static final String SWAP_CODE1 = "SELECT CASE WHEN MAX(SWAP_ACCT_CODE) IS NULL THEN 'SW00001' ELSE rpad(MAX(SWAP_ACCT_CODE),'2','SW')|| lpad(cast(cast((SUBSTRING(MAX(SWAP_ACCT_CODE),4)) as int)+1 as text),5,'0') END AS SWAP_ACCT_CODE FROM SWAP_ACCT_HDR";

	public static final String SWAP_DTL_CODE = "select 'SWD'|| nvl(lpad(to_char(max(to_number(substr(SWAP_ACCT_DTL_CODE,4)))+1)," + "decode(length(to_char(max(to_number(substr(SWAP_ACCT_DTL_CODE,4)))+1)),1,4,1,4,2,4,3,4,4,4," + "length(to_char(max(to_number(substr(SWAP_ACCT_DTL_CODE,4)))+1))),'0'),'0001') from SWAP_ACCT_DTL";
	
	public static final String SWAP_DTL_CODE1 = "SELECT CASE WHEN MAX(SWAP_ACCT_DTL_CODE) IS NULL THEN 'SWD00001' ELSE rpad(MAX(SWAP_ACCT_DTL_CODE),'3','SWD')|| lpad(cast(cast((SUBSTRING(MAX(SWAP_ACCT_DTL_CODE),5)) as int)+1 as text),5,'0') END AS SWAP_ACCT_DTL_CODE FROM SWAP_ACCT_DTL";

	public static final String GET_SWAP_HDR_EDIT = "select hdr.SWAP_ACCT_CODE swapCode,hdr.MLO_CODE customerCode,hdr.PAYER_CODE payerCode,to_char(hdr.SWAP_ACCT_DT,'dd/mm/yyyy') swapDate,hdr.VOYAGE_CODE voyageCode,hdr.CURRENCY currencyCode,hdr.EXCHANGE_RATE exRate,m.MLO_NAME customerName,e.payer_name payerName from SWAP_ACCT_HDR hdr , mlo_master m,payer_master e where hdr.MLO_CODE=m.MLO_CODE and hdr.PAYER_CODE=e.PAYER_CODE and swap_acct_code = ?";

	public static final String GET_SWAP_DTL_EDIT = "select SWAP_ACCT_DTL_CODE,SWAP_ACCT_CODE ,SWAP_VOYAGE_CODE , POL,   POD,   SLOT,  BL_NO, SWAP_VOLUME  , SWAP_WEIGHT,  D20, D40  , M20 , M40  , TOTAL ,ACTUAL_WT ,DIFF_WEIGHT, DIFF_VOLUME, LADEN, EMPTY, AMT_USD , AMT_LOCAL,SL_NO from swap_acct_dtl where SWAP_ACCT_CODE = ?";

	public static final String UPDATE_SWAP_HDR = "update SWAP_ACCT_HDR set MLO_CODE=?,PAYER_CODE=?,SWAP_ACCT_DT=to_date(?,'DD-MM-YY'),VOYAGE_CODE=?,CURRENCY=?,EXCHANGE_RATE=? where SWAP_ACCT_CODE=?";

	public static final String UPDATE_SWAP_DTL = "update SWAP_ACCT_DTL set SWAP_ACCT_CODE =?,SWAP_VOYAGE_CODE =?,POL =?,POD =?,SLOT =?,BL_NO =?,SWAP_VOLUME =?,SWAP_WEIGHT =?,D20 =?,D40 =?,M20 =?,M40 =?,TOTAL =?,ACTUAL_WT =?,DIFF_WEIGHT =?,DIFF_VOLUME =?,LADEN =?,EMPTY =?,AMT_USD =?,AMT_LOCAL =?,SL_NO =? where SWAP_ACCT_DTL_CODE =?";

	public static final String UPDATE_SWAP_RATE = "update swap_acct_rate set sl_no =?,laden_rate=?,empty_rate=? where swap_acct_dtl_code=?";
	
	public static final String GET_SWAP_ACTUAL_DTLS = "select a.d20 D20 ,a.r20 R20 ,a.oog20 OOG20 ,a.ri20 RI20 ,a.d40 D40 ,a.d45 D45 ,a.r40 R40,a.oog40 OOG40,a.ri40 RI40,a.m20 M20,a.m40 M40 ,b.GROSS_WEIGHT from loading_summary a,bill_of_lading_hdr b where b.BL_NO in (?) and b.LOADING_NO=a.LOADING_ID ";
	
	public static final String GET_rate_delete = "select swap_acct_dtl_code code from swap_acct_dtl where swap_acct_code  = ?";
	
	public static final String delete_from_rate = "delete from swap_acct_rate where swap_acct_dtl_code = ?";
	
	public static final String delete_from_dtl = "delete from swap_acct_dtl where swap_acct_code = ?";
	
	public static final String delete_from_hdr = "delete from swap_acct_hdr where swap_acct_code = ?";

}
