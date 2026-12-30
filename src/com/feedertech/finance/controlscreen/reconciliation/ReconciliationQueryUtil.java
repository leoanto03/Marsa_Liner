package com.feedertech.finance.controlscreen.reconciliation;

public class ReconciliationQueryUtil {

	public static final String GET_LIST = "SELECT DISTINCT da.disbursement_code, " + " vpa.ia_no,  " + " vpa.acct_code      accountCode, " + " SUM(da.datcamt)    daTCAmt,  "
			+ " SUM(da.dabcamt)    daBCAmt,  " + " da.exchange_rate   daExchangeRate, " + " SUM(vpa.tc_amount) vpaTCAmt,  " + " SUM(vpa.bc_amount) vpaBCAmt,  "
			+ " vpa.exchange_rate  vpaExchangeRate,  " + " da.vessel,  " + " vpa.voyage         voyage, " + " vpa.port_sequence  portSequence, " + " vpa.port           port,  "
			+ " dah.month,  " + " dah.year,  " + " mr.remarks  " + " FROM   disbursement_accounting_hdr dah " + " join (SELECT dad.disbursement_code, "
			+ " dad.account_head_code,  " + " SUM(dad.amount_local) daTCAmt, " + " SUM(dad.amount_usd)   daBCAmt,  " + " dad.vessel,  " + " dad.voyage,  " + " dad.port,  "
			+ " dad.port_sequence, " + " dad.exchange_rate     exchange_rate " + " FROM   disbursement_accounting_hdr dah  " + " join disbursement_accounting_dtl dad "
			+ " ON dah.disbursement_code = dad.disbursement_code " + " AND dad.status = 'A'  " + " GROUP  BY dad.disbursement_code,  " + " dad.account_head_code,  "
			+ " dad.vessel,  " + " dad.voyage,  " + " dad.port,  " + " dad.port_sequence, " + " dad.exchange_rate) da " + " ON dah.disbursement_code = da.disbursement_code "
			+ " join voyage_provi_alloc_dtl vpa  " + " ON vpa.voyage = da.voyage  " + " AND vpa.port = da.port  " + " AND vpa.port_sequence :: text = da.port_sequence :: text "
			+ " AND est_amt != 0  " + " AND da.account_head_code = vpa.acct_code " + " left join mda_reconcile mr  " + " ON mr.disbursement_code = da.disbursement_code "
			+ " AND mr.ia_no = vpa.ia_no  " + " AND mr.acct_code = da.account_head_code " + " AND mr.month :: INT = dah.month  " + " AND mr.year :: INT = dah.year  "
			+ " WHERE  dah.supplier_code = ?  " + " AND dah.month :: INT = ? " + " AND dah.year :: INT = ?  " + " AND company_code = ?  " + " GROUP  BY da.disbursement_code, "
			+ " vpa.ia_no,  " + " vpa.acct_code, " + " da.voyage,  " + " da.vessel,  " + " vpa.voyage,  " + " vpa.port_sequence, " + " vpa.port,  " + " da.account_head_code, "
			+ " vpa.exchange_rate,  " + " da.exchange_rate,  " + " dah.month,  " + " dah.year,  " + " mr.remarks ";

	public static final String countCheck = " select count(*) from  mda_reconcile where disbursement_code=? and ia_no=? and acct_code=? and month=? and year=? ";

	public static final String INSERT_MDA_RECONSILE = " INSERT INTO mda_reconcile( " + " disbursement_code, ia_no, acct_code, vessel_code, "
			+ "voyage_id, port, port_sequence, month, year, disbursement_exrate," + "disbursement_tcamt, disbursement_bcamt, voyageprovialloc_exrate, "
			+ "voyageprovialloc_tcamt, voyageprovialloc_bcamt, remarks, created_by," + "created_date) " + "VALUES (?, ?, ?, ?, " + "?, ?, ?, ?, ?, ?, " + "?, ?, ?, "
			+ "?, ?, ?, ?, " + "now()) ";

	public static final String UPDATE_MDA_RECONSILE = "update mda_reconcile  set  remarks  =?,modified_by  =?,modified_date  =now() where disbursement_code=? and ia_no=? and acct_code=? and month=? and year=? ";

}