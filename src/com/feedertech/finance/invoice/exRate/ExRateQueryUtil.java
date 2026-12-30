package com.feedertech.finance.invoice.exRate;

public class ExRateQueryUtil {

	public static final String GET_VOYAGE_LIST_NEW = "select v.voyage_id as id, v.voyage_id as text from  voyage v join vessel_master ve on v.vessel_id = ve.vessel_code join df_quotation dq on dq.df_voyage =v.voyage_id "
			+ "where null_or_empty(dq.df_voyage)=false  and  v.created_date is not NULL  "
			+ "order by v.voyage_id ";

	public static final String GET_PAYER_LIST_NEW = "select distinct acct_head_code as id,payer_short_name||' - '||payer_name as text from payer_master order by payer_short_name||' - '||payer_name";
	
	public static String GET_QUOTATION = "select   distinct a.quotation_no quotationNo from df_quotation a  where a.active='Y' and quotation_no not in(select quotation from df_excess_inv_header where  status in('Approved')) ";

	public static String getDgIdAutoIncrement = "SELECT CASE WHEN MAX(ex_no) IS NULL  THEN 'D000001' ELSE 'D'||  (MAX(SUBSTRING(ex_no,2)::int)+1)::text  END as ex_no FROM df_excess_inv_header ";

	public static String List = "select ex_no as dfID ,  quotation as quotation,description as description,voyage as voyage,"
			+ "payercode as payercode,currency as currency,remarks as remarks, status as status,customercode as customercode,mm.mlo_name as customername,"
			+ "mm.mlo_name as payername,examount as examount from df_excess_inv_header eh "
			+ "left join mlo_master mm on mm.acct_head_code = eh.customercode left join payer_master nn on nn.acct_head_code=eh.payercode order by ex_no asc";

	public static String delete_HDR = "delete from df_excess_inv_header where ex_no=?";

	public static String delete_DTL = "delete from df_excess_inv_dtl where ex_no=?";

	public static final String INSERT_HDR = "INSERT INTO df_excess_inv_header(ex_no,quotation, description, voyage,payercode,currency,customercode,examount,totalTCAmount,totalBCAmount,status,created_by,created_dt)VALUES (?, ?, ?, ?, ?,?,?,?,?,?,?,?,now())";

	public static final String INSERT_DTL = "INSERT INTO df_excess_inv_dtl(ex_no,acchead, shortDetail, tcAmount,bcAmount)VALUES (?,?, ?, ?, ?)";

	public static final String GET_EX_DTL = "select ex_no as dfID ,  acchead as acchead,shortdetail as shortdetail,tcamount as tcamount,bcamount as bcamount from df_excess_inv_dtl  where ex_no=?";

	public static final String GET_EX_HDR = "select ex_no as dfID ,  quotation as quotation,description as description,voyage as voyage,payercode as payercode,currency as currency,customercode as customercode,examount as examount,totalTCAmount as totalTCAmount,totalBCAmount as totalBCAmount from df_excess_inv_header  where ex_no=?";

	public static final String UPDATE_HDR = "update df_excess_inv_header set quotation = ? , description = ? , voyage = ?,payercode=?,currency=?,customercode=?,examount=?,totalTCAmount=?,totalBCAmount=? where ex_no = ?";

	public static final String UPDATE_DTL = "update df_excess_inv_dtl set acchead = ? , shortdetail = ? , tcamount = ?,bcamount=? where ex_no = ?";

	public static final String APPROVE_HDR = "update df_excess_inv_header set remarks=?,status=?,created_by=?,created_dt=now() where ex_no=?";

	public static final String REJECT_HDR = "update df_excess_inv_header set remarks=?,status=?,created_by=?,created_dt=now() where ex_no=?";

	public static String sGetSupplierCurrRate = "select distinct ghdr.quotation_no,  df_voyage as voyage, null_or_empty(ert.value::numeric ,pm.payer_exg_rate) as examount,  pm.payer_curr_code as currency,  pm.acct_head_code as payercode,  mm.acct_head_code as customercode "
			+ "from df_quotation ghdr  inner join payer_master pm on pm.payer_code = ghdr.df_payer_code "
			+ "join exchange_rate_table ert on ert.currency = pm.payer_curr_code and ert.ex_date ::date=ghdr.df_sailing_date ::date "
			+ "left join mlo_master mm on mm.acct_head_code = ghdr.customer "
			+ "where ghdr.quotation_no =?";
	
	public static String INSERT_FILES="insert into exratedata_files(ex_no,file_name,file_path) values(?,?,?)";
	
	public static String getFileList="select file_name as filename,ex_no dfID from exratedata_files where ex_no= ?";
	
	public static final String delete_Files = "delete from exratedata_files where ex_no = ? and file_name=? ";
	public static final String delete_file = "delete from exratedata_files where ex_no = ?";



}
