package com.feedertech.operations.transhipment.misccharges;

public class MiscChargesQueryUtil {
	public static final String UPDATE_TENDER_CALENDAR_STATUS = "update tender_calendar set status = 'false' where tender_calendar_id = ? ";

	public static final String GENERATE_CODE ="SELECT CASE WHEN MAX(rf_oog_tariff_id) IS NULL  THEN 'RG00001' ELSE rpad(MAX(rf_oog_tariff_id),2,'RG')|| lpad(cast(cast((SUBSTRING(MAX(rf_oog_tariff_id),3)) as int)+1  as text),5,'0') END as rf_oog_tariff_id FROM rf_oog_tariff";

	public static final String Editfilename = "select file_name   from databank_files where db_code=?";
	public static  String EDIT = "select rf_oog_tariff_id as id, case when is_active ='t' then 'true' else 'false' end as active, customer as mlo,(select mlo_name  from mlo_master where customer=mlo_code) as custName, "
			+ " payer as payer ,(select payer_name from payer_master where payer=payer_code) as payerName,to_char(valid_from,'dd/mm/yyyy') as validFrom,to_char(valid_to,'dd/mm/yyyy') as validTo ,(select  acct_head_name from account_head_master where acct_head_code=con_type) as charges,con_type as contype,D20_rate as d20rate,D40_rate as d40rate,M20_rate as m20rate ,M40_rate as m40rate , D20_per_hour as d20hour , D40_per_hour as d40hour, M20_per_hour as m20hour, M40_per_hour as m40hour from rf_oog_tariff where rf_oog_tariff_id=?";

	public static  String UPDATE_TARIFF =  " update rf_oog_tariff set rf_oog_tariff_id = ? ,customer = ? ,payer = ?,valid_from = to_date(?,'dd/mm/yyyy'),valid_to = to_date(?,'dd/mm/yyyy')  ,  "
		 +" 	con_type = ?,  "
		+" 			D20_rate=?,D40_rate=?,M20_rate=?,M40_rate=? , D20_per_hour=?,D40_per_hour=?,M20_per_hour=?,M40_per_hour=?,is_active=?, modified_by =? ,modified_dt= now() where rf_oog_tariff_id = ? ";

	public static  String DELETE_TENDER_CALENDAR = "DELETE  FROM tender_calendar  WHERE tender_calendar_id=?";

	public static  String GET_LIST = "select rf_oog_tariff_id as id, case when  t.is_active = 'Y' then 'YES' else 'NO' end  as active,  m.mlo_name as mlo,p.payer_name as payer, "
			+ "to_char(valid_from,'dd/mm/yyyy') as validFrom,to_char(valid_to,'dd/mm/yyyy') as validTo ,con_type as contype,D20_rate as d20rate,"
			+ "D40_rate as d40rate,M20_rate as m20rate	,M40_rate as m40rate , D20_per_hour as d20hour , D40_per_hour as d40hour, M20_per_hour as m20hour,"
			+ " M40_per_hour as m40hour, coalesce((select count(*) from rf_oog_invoice_hdr h where h.rf_oog_tariff_id = t.rf_oog_tariff_id)::int,0) invcount "
			+ "from rf_oog_tariff t join mlo_master m on m.mlo_code=t.customer "
			+ "join payer_master p on p.payer_code=t.payer  order by  created_dt DESC";

	public static  String add = "insert into rf_oog_tariff(rf_oog_tariff_id,customer,payer,valid_from,valid_to,con_type,D20_rate,D40_rate,M20_rate,M40_rate,D20_per_hour,D40_per_hour,M20_per_hour,M40_per_hour,is_active,created_by,created_dt)   values (?,?,?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,?,?,?,?,?,now())";
	public static  String 	ADD ="insert into rf_oog_tariff(rf_oog_tariff_id,customer,payer,valid_from,valid_to,con_type,D20_rate,D40_rate,M20_rate,M40_rate,is_active,  created_by,created_dt)   values (?,?,?,to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,?,now())" ;
	public static String select_previous_id = "SELECT  case when (select max(db_code)from data_bank where db_code~*?)"
				+"	 is null then '00001' ELSE   lpad(cast(cast((SUBSTRING((select max(db_code) from data_bank where db_code~*?),2)) "
				+"		 as int)+1  as text),4,'0')  END";

	public static String delete="delete from rf_oog_tariff where rf_oog_tariff_id=?;";

	public static String DuplicateCheck ="select count(*) from rf_oog_tariff where valid_to:: date between  to_date(?,'dd/mm/yyyy') and to_date(?,'dd/mm/yyyy')    "
	+   " and customer=?   and payer=? ";

	public static String checkTariffDuplicate(String tariffId, String customer, String payer, String chargeType, String valiefrom, String validto){
		if(tariffId == null){
			tariffId = "";
		}
		String query = "select * from fn_check_rog_tariff_duplicate('"+tariffId+"', '"+customer+"', '"+payer+"', '"+chargeType+"', to_date('"+valiefrom+"','dd/mm/yyyy'), to_date('"+validto+"','dd/mm/yyyy'))";
		return query;
	}
	

}
