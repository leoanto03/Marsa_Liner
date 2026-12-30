package com.feedertech.finance.transaction.presentation;

public class ChqPresentationQueryUtil {
//	ROUND((amount*3.6725),2) as usd

	public static final String GET_PRESNTATION_HDR_LIST = "select pr_id prCode , payer_name customerName, cheque_no chqNo, to_char(cheque_dt, 'dd-mm-yyyy') chqDate, amount chqAmnt, ROUND((amount*pr.exg_rate),2) as usd, pr.status status, to_char(PRESENT_DT, 'dd-mm-yyyy') presentDate,"
			+ "cm.company_name companyName,drawn_bank drwnBank,deposit_bank depositBank,to_char(chq_recived_date, 'dd-mm-yyyy') chqRcvdDate, ur.is_delete urIsDelete, ur.is_modify urIsEdit,ur.is_print urIsPrint,ur.is_view urIsView from PRESENTATION_REALISATION pr inner join payer_master mm on  mm.acct_head_code = pr.customer left join company_master cm on cm.company_code = PR_COMPANY_CODE left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = PR_COMPANY_CODE where form_code= ? and user_id = ? order by pr.pr_id desc";

	public static final String SAVE_PRESENTATION = "INSERT INTO presentation_realisation(pr_id, customer, cheque_no, cheque_dt, amount, presented,  created_by, created_dt, pr_company_code, present_dt, drawn_bank,deposit_bank,chq_recived_date,exg_rate)VALUES (?, ?, ?, to_timestamp(?, 'dd/mm/yyyy'), ?, ?, ?, current_timestamp, ?, to_timestamp(?, 'dd/mm/yyyy'), ?, ?, to_timestamp(?, 'dd/mm/yyyy'),?);";

	public static String PRESENTATION_CODE= "SELECT CASE WHEN MAX(pr_id) IS NULL THEN ?||'00001' ELSE rpad(MAX(pr_id),4,?)|| lpad(cast(cast((SUBSTRING(MAX(pr_id),5)) as int)+1 as text),5,'0') END AS pr_id FROM PRESENTATION_REALISATION where pr_id like ?";
	
	public static final String GET_REALISATION_HDR_LIST = "select to_char(REALISED_DT, 'dd-mm-yyyy') realisedDate,pr_id prCode , mlo_name customerName, cheque_no chqNo, to_char(cheque_dt, 'dd-mm-yyyy') chqDate, amount chqAmnt, pr.status status, to_char(PRESENT_DT, 'dd-mm-yyyy') presentDate,cm.company_name companyName,drawn_bank drwnBank,deposit_bank depositBank,to_char(chq_recived_date, 'dd-mm-yyyy') chqRcvdDate  from PRESENTATION_REALISATION pr inner join mlo_master mm on   mm.mlo_code = pr.customer left join company_master cm on cm.company_code = PR_COMPANY_CODE where status is not null order by realisedDate desc";

	public static final String PRESENTATION_COMBO = "select pr_id as id, pr_id as text,mlo_name customerName,pr.customer customerCode,cheque_no chqNo from PRESENTATION_REALISATION  pr inner join mlo_master mm on   mm.mlo_code = pr.customer where status is null order by pr_id";

	public static final String SAVE_REALISATION = "update PRESENTATION_REALISATION set status = ?,REALISED_DT = to_date(?,'DD-MM-YY'), modified_by = ?, modified_dt = to_date(to_char(now(),'DD-MM-YY'),'DD-MM-YY') where pr_id = ?";

	public static final String GET_PRESENTATION_EDIT = "select PR_ID prCode,CUSTOMER customerCode,CUSTOMER customerName,CHEQUE_NO chqNo,to_char(CHEQUE_DT,'dd/mm/yyyy') chqDate,AMOUNT chqAmnt, STATUS status, to_char(PRESENT_DT,'dd/mm/yyyy') presentDate, to_char(REALISED_DT,'dd/mm/yyyy') realisedDate,PR_COMPANY_CODE companyCode,DRAWN_BANK drwnBank,DEPOSIT_BANK depositBank,to_char(CHQ_RECIVED_DATE,'dd/mm/yyyy') chqRcvdDate ,exg_rate as exgrate  from PRESENTATION_REALISATION where PR_ID =?";

	public static final String sDeletePresentation = "Delete from PRESENTATION_REALISATION where pr_id =?";

	public static String sCompanyDropDown = "select company_code as id, company_name as text,company_code as companyCode, company_name as companyName from company_master";

	public static String GETCUSTOMERLIST = "SELECT a.mlo_code as id,a.mlo_name as text,a.mlo_code as customerCode,a.mlo_name as customerName FROM mlo_master a ORDER BY a.mlo_name";

	public static String UPDATE_PRESENTATION = "update PRESENTATION_REALISATION set CUSTOMER =?,CHEQUE_NO=?,CHEQUE_DT=to_timestamp(?, 'dd/mm/yyyy'),AMOUNT=?,STATUS=?,MODIFIED_BY=?,MODIFIED_DT=current_timestamp,PRESENT_DT=to_timestamp(?, 'dd/mm/yyyy'),PR_COMPANY_CODE=?,DRAWN_BANK=?,DEPOSIT_BANK=?,CHQ_RECIVED_DATE=to_timestamp(?, 'dd/mm/yyyy'), exg_rate =?  where PR_ID=?";

	public static final String PRESENTATION_COMBO_EDIT = "select pr_id id, pr_id text,mlo_name customerName,pr.customer customerCode,cheque_no chqNo from PRESENTATION_REALISATION  pr inner join mlo_master mm on   mm.mlo_code = pr.customer order by pr_id";
	
	public static final String GET_PRESNTATION_HDR_LIST_EX = "select pr_id prCode , payer_name customerName, cheque_no chqNo, to_char(cheque_dt, 'dd-mm-yyyy') chqDate, amount chqAmnt, pr.status status, to_char(PRESENT_DT, 'dd-mm-yyyy') presentDate,form_code,user_id,presented,ROUND((amount/pr.exg_rate),2) as usd, "
			+ "cm.company_name companyName,drawn_bank drwnBank,deposit_bank depositBank,to_char(chq_recived_date, 'dd-mm-yyyy') chqRcvdDate, ur.is_delete urIsDelete, ur.is_modify urIsEdit,ur.is_print urIsPrint,ur.is_view urIsView from PRESENTATION_REALISATION pr inner join payer_master mm on  mm.acct_head_code = pr.customer left join company_master cm on cm.company_code = PR_COMPANY_CODE left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = PR_COMPANY_CODE where form_code='F0252' and user_id= ? order by pr.pr_id desc";

}
