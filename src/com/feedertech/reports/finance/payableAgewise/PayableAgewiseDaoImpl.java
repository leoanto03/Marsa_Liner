package com.feedertech.reports.finance.payableAgewise;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;

@Repository
public class PayableAgewiseDaoImpl implements PayableAgewiseDao {
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;
	//private final static Logger LOGGER = LoggerFactory.getLogger(PayableAgewiseDaoImpl.class);

	@Override
	public List<PayableAgewiseBean> getAccountPayableList(PayableAgewiseBean objPayableAgewiseBean) {
		// TODO Auto-generated method stub
		List<PayableAgewiseBean> lPayableAgewiseList = new ArrayList<>();
		List<PayableAgewiseBean> lPayableAgewiseHdrList = new ArrayList<>();

		lPayableAgewiseList = getPayableAgewiseHdr(objPayableAgewiseBean);
    
/*		List<PayableAgewiseBean> lPayableAgewiseDtlList = getPayableAgewiseDtl(objPayableAgewiseBean);
		objPayableAgewiseBean.setAlPayableAgewiseDtl(lPayableAgewiseDtlList);
		lPayableAgewiseList.addAll(objPayableAgewiseBean.getAlPayableAgewiseDtl());*/
		
		/*lPayableAgewiseList
		
		lPayableAgewiseList.addAll(objPayableAgewiseBean.getAlPayableAgewiseHdr());
		lPayableAgewiseList.addAll(objPayableAgewiseBean.getAlPayableAgewiseDtl());*/
		
		
		/*for (PayableAgewiseBean objPayableAgewiseTempBean : lPayableAgewiseHdrList) {
			objPayableAgewiseTempBean.setFromDate(objPayableAgewiseBean.getFromDate());
			objPayableAgewiseTempBean.setToDate(objPayableAgewiseBean.getToDate());
			objPayableAgewiseTempBean.setCompanyCode(objPayableAgewiseBean.getCompanyCode());
			List<PayableAgewiseBean> lPayableAgewiseDtlList = getPayableAgewiseDtl(objPayableAgewiseTempBean);
			objPayableAgewiseTempBean.setAlPayableAgewiseDtl(lPayableAgewiseDtlList);
			lPayableAgewiseList.add(objPayableAgewiseTempBe6an);
		}*/
		return lPayableAgewiseList;
	}
	
	@Override
	public List<PayableAgewiseBean> getAccountPayableListDtl(PayableAgewiseBean objPayableAgewiseBean) {
		
		List<PayableAgewiseBean> lPayableAgewiseList = new ArrayList<>();
	/*	DateFormat dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
		System.out.println("the query start date:" + dateTimeFormat.format(new Date()));*/
		lPayableAgewiseList=getPayableAgewiseDtlExport(objPayableAgewiseBean);
/*		System.out.println("the query end date:" + dateTimeFormat.format(new Date()));*/
		
		return lPayableAgewiseList;
	}
	
	@Override
	public List<PayableAgewiseBean> getAccountPayableListnew(PayableAgewiseBean objPayableAgewiseBean) {
		// TODO Auto-generated method stub
		List<PayableAgewiseBean> lPayableAgewiseList = new ArrayList<>();
		List<PayableAgewiseBean> lPayableAgewiseHdrList = new ArrayList<>();

		lPayableAgewiseHdrList = getPayableAgewiseHdrnew(objPayableAgewiseBean);

		for (PayableAgewiseBean objPayableAgewiseTempBean : lPayableAgewiseHdrList) {
			objPayableAgewiseTempBean.setFromDate(objPayableAgewiseBean.getFromDate());
			objPayableAgewiseTempBean.setToDate(objPayableAgewiseBean.getToDate());
			objPayableAgewiseTempBean.setCompanyCode(objPayableAgewiseBean.getCompanyCode());
			List<PayableAgewiseBean> lPayableAgewiseDtlList = getPayableAgewiseDtlnew(objPayableAgewiseTempBean);
			objPayableAgewiseTempBean.setAlPayableAgewiseDtl(lPayableAgewiseDtlList);
			lPayableAgewiseList.add(objPayableAgewiseTempBean);
		}
		return lPayableAgewiseList;
	}

	@Override
	public List<PayableAgewiseBean> getPayableAgewiseHdr(PayableAgewiseBean objPayableAgewiseBean) {
		// TODO Auto-generated method stub
		List<PayableAgewiseBean> lPayableAgewiseHdrList = new ArrayList<>();
		PayableAgewiseBean bean = new PayableAgewiseBean();
		double totalInvoiced = 0, totalPaid = 0 , totalBalance = 0 , total = 0, totalAedSum = 0;
		try {
			String companyCodes[] = objPayableAgewiseBean.getCompanyCode().split(",");
			String compCode="";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode==""){
					compCode=   "'"+companyCodes[i];
				}					
				else{
					compCode+= ","+companyCodes[i];
				}
			}
			compCode +=  "'";
			
			String supplier=jdbcTemplate.queryForObject("select string_agg(distinct vw.suppliercode,',') as supplier from vw_supplier_ageing_report("+compCode+",'"+objPayableAgewiseBean.getFromDate()+"','"+objPayableAgewiseBean.getToDate()+"') vw where null_or_empty(vw.suppliercode)=false",String.class);

	    	System.out.println("companyCodes update" + compCode);	
	    	String sDynamicQuery1 =  "select * from vw_supplier_ageing_report_aed("+compCode+",'"+objPayableAgewiseBean.getFromDate()+"','"+objPayableAgewiseBean.getToDate()+"')";
			//String sDynamicQuery2 =  " select * from get_payable_report_info(null, "+"'" +objPayableAgewiseBean.getFromDate()+"','"+objPayableAgewiseBean.getToDate()+"' )";
			System.out.println("compCode::::"+compCode);
	    	System.out.println("companyCodes update" + sDynamicQuery1);	

			if(compCode!="" && compCode!=null ){
				lPayableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery1,
						new BeanPropertyRowMapper<>(PayableAgewiseBean.class));

			}
			/*else
			{
				lPayableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery2,
						new BeanPropertyRowMapper<>(PayableAgewiseBean.class));
			}*/

			// Without Zero: drop suppliers whose balance in the selected currency is zero
			if (Boolean.FALSE.equals(objPayableAgewiseBean.getWithZero())) {
				boolean isAed = "AED".equalsIgnoreCase(objPayableAgewiseBean.getCurrency());
				List<PayableAgewiseBean> lNonZeroList = new ArrayList<>();
				for (PayableAgewiseBean hdr : lPayableAgewiseHdrList) {
					double balance = isAed ? hdr.getTotalAed() : hdr.getTotal();
					if (Math.abs(balance) >= 0.005) {
						lNonZeroList.add(hdr);
					}
				}
				lPayableAgewiseHdrList = lNonZeroList;
			}

			for(int i=0;i<lPayableAgewiseHdrList.size();i++) {
				totalInvoiced = totalInvoiced + (lPayableAgewiseHdrList.get(i).getTotalinvoiced());
				totalPaid = totalPaid + (lPayableAgewiseHdrList.get(i).getTotalpaid());
				totalBalance = totalBalance + (lPayableAgewiseHdrList.get(i).getBalance());
				total = total + (lPayableAgewiseHdrList.get(i).getTotal());
				totalAedSum = totalAedSum + (lPayableAgewiseHdrList.get(i).getTotalAed());
			}

			bean.setTotal(Double.parseDouble(String.format("%.2f",total)));
			bean.setTotalAed(Double.parseDouble(String.format("%.2f",totalAedSum)));
			bean.setTotalinvoiced(Double.parseDouble(String.format("%.2f",totalInvoiced)));
			bean.setTotalpaid(Double.parseDouble(String.format("%.2f",totalPaid)));
			bean.setBalance(Double.parseDouble(String.format("%.2f",totalBalance)));
			bean.setSupplierCode("TOTAL");
			lPayableAgewiseHdrList.add(bean);

			try {
				PayableAgewiseBean beanLog = new PayableAgewiseBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0336","","VIEW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Payable Agewise hdr List", e);
			e.printStackTrace();
		}
		return lPayableAgewiseHdrList;
	}
	
	@Override
	public List<PayableAgewiseBean> getPayableAgewiseHdrnew(PayableAgewiseBean objPayableAgewiseBean) {
		// TODO Auto-generated method stub
		List<PayableAgewiseBean> lPayableAgewiseHdrList = new ArrayList<>();
		PayableAgewiseBean bean = new PayableAgewiseBean();
		double totalInvoiced = 0, totalPaid = 0 , totalBalance = 0 , total = 0;
		try {
			String companyCodes[] = objPayableAgewiseBean.getCompanyCode().split(",");
			String compCode="";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode==""){
					compCode=   "'"+companyCodes[i];
				}					
				else{
					compCode+= ","+companyCodes[i];
				}
			}
			compCode +=  "'";
	    	System.out.println("companyCodes update" + compCode);	
	    	String sDynamicQuery1 =  "select * from vw_supplier_ageing_report_only_unallocated("+compCode+",'"+objPayableAgewiseBean.getFromDate()+"','"+objPayableAgewiseBean.getToDate()+"')";
			String sDynamicQuery2 =  " select * from vw_supplier_ageing_report_only_unallocated(null, "+"'" +objPayableAgewiseBean.getFromDate()+"','"+objPayableAgewiseBean.getToDate()+"' )";
			System.out.println("compCode::::"+compCode);
			System.out.println(sDynamicQuery1);
			System.out.println(sDynamicQuery2);
			
			if(compCode!="" && compCode!=null ){
				lPayableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery1,
						new BeanPropertyRowMapper<>(PayableAgewiseBean.class));
				
			}
			else
			{
				lPayableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery2,
						new BeanPropertyRowMapper<>(PayableAgewiseBean.class));
			}
			
			for(int i=0;i<lPayableAgewiseHdrList.size();i++) {
				totalInvoiced = totalInvoiced + (lPayableAgewiseHdrList.get(i).getTotalinvoiced());
				totalPaid = totalPaid + (lPayableAgewiseHdrList.get(i).getTotalpaid());
				totalBalance = totalBalance + (lPayableAgewiseHdrList.get(i).getBalance());
				total = total + (lPayableAgewiseHdrList.get(i).getTotal());
			}
			
			bean.setTotal(Double.parseDouble(String.format("%.2f",total)));
			bean.setTotalinvoiced(Double.parseDouble(String.format("%.2f",totalInvoiced)));
			bean.setTotalpaid(Double.parseDouble(String.format("%.2f",totalPaid)));
			bean.setBalance(Double.parseDouble(String.format("%.2f",totalBalance)));
			bean.setSupplierCode("TOTAL");
			lPayableAgewiseHdrList.add(bean);
				

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Payable Agewise hdr List", e);
			e.printStackTrace();
		}
		return lPayableAgewiseHdrList;
	}

	@Override
	public List<PayableAgewiseBean> getPayableAgewiseDtl(PayableAgewiseBean objPayableAgewiseBean) {
		// TODO Auto-generated method stub

		List<PayableAgewiseBean> lPayableAgewiseDtlList = new ArrayList<>();
		try {
			
			String companyCodes[] = objPayableAgewiseBean.getCompanyCode().split(",");
			String compCode="";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode==""){
					compCode=   "'"+companyCodes[i];
				}					
				else{
					compCode+= ","+companyCodes[i];
				}
			}
			compCode +=  "'";
	/*    	String sDynamicQuery1 =  "select * from vw_supplier_ageing_report("+compCode+",'"+objPayableAgewiseBean.getSupplierCode()+"','"+objPayableAgewiseBean.getFromDate()+"','"+objPayableAgewiseBean.getToDate()+"')";
			///String sDynamicQuery2 =  " select * from vw_supplier_ageing_report(null,'"+objPayableAgewiseBean.getSupplierCode()+"','"+objPayableAgewiseBean.getFromDate()+"','"+objPayableAgewiseBean.getToDate()+"')";
			System.out.println("compCode::::"+compCode);*/
			
			String supplier=jdbcTemplate.queryForObject("select string_agg(distinct vw.suppliercode,',') as supplier from vw_supplier_ageing_report("+compCode+",'"+objPayableAgewiseBean.getFromDate()+"','"+objPayableAgewiseBean.getToDate()+"') vw where null_or_empty(vw.suppliercode)=false",String.class);

	    	System.out.println("companyCodes update" + compCode);	
	    	String sDynamicQuery1 =  "select * from vw_supplier_ageing_report_aed("+compCode+",'"+objPayableAgewiseBean.getSupplierCode()+"','"+objPayableAgewiseBean.getFromDate()+"','"+objPayableAgewiseBean.getToDate()+"')";
			System.out.println("compCode::::"+compCode);
			
			if(compCode!="" && compCode!=null ){
				lPayableAgewiseDtlList = jdbcTemplate.query(sDynamicQuery1,
						new BeanPropertyRowMapper<>(PayableAgewiseBean.class));
				
			}
		/*	else
			{
				lPayableAgewiseDtlList = jdbcTemplate.query(sDynamicQuery2,
						new BeanPropertyRowMapper<>(PayableAgewiseBean.class));
			}*/
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Get Receivable Agewise Dtl List", e);
		}
		return lPayableAgewiseDtlList;

	}
	
	public List<PayableAgewiseBean> getPayableAgewiseDtlExport(PayableAgewiseBean objPayableAgewiseBean) {
		// TODO Auto-generated method stub

		List<PayableAgewiseBean> lPayableAgewiseDtlList = new ArrayList<>();
		try {
			
			String companyCodes[] = objPayableAgewiseBean.getCompanyCode().split(",");
			String compCode="";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode==""){
					compCode=   "'"+companyCodes[i];
				}					
				else{
					compCode+= ","+companyCodes[i];
				}
			}
			compCode +=  "'";
	/*    	String sDynamicQuery1 =  "select * from vw_supplier_ageing_report("+compCode+",'"+objPayableAgewiseBean.getSupplierCode()+"','"+objPayableAgewiseBean.getFromDate()+"','"+objPayableAgewiseBean.getToDate()+"')";
			///String sDynamicQuery2 =  " select * from vw_supplier_ageing_report(null,'"+objPayableAgewiseBean.getSupplierCode()+"','"+objPayableAgewiseBean.getFromDate()+"','"+objPayableAgewiseBean.getToDate()+"')";
			System.out.println("compCode::::"+compCode);*/
			
			String supplier=jdbcTemplate.queryForObject("select string_agg(distinct vw.suppliercode,',') as supplier from vw_supplier_ageing_report("+compCode+",'"+objPayableAgewiseBean.getFromDate()+"','"+objPayableAgewiseBean.getToDate()+"') vw where null_or_empty(vw.suppliercode)=false",String.class);

	    	System.out.println("companyCodes update" + compCode);	
	    	String sDynamicQuery1 =  "select * from get_payable_report_info_test_breakup("+compCode+",'"+supplier+"','"+objPayableAgewiseBean.getFromDate()+"','"+objPayableAgewiseBean.getToDate()+"')";
			System.out.println("compCode::::"+compCode);
			
			if(compCode!="" && compCode!=null ){
				lPayableAgewiseDtlList = jdbcTemplate.query(sDynamicQuery1,
						new BeanPropertyRowMapper<>(PayableAgewiseBean.class));
				
			}
		/*	else
			{
				lPayableAgewiseDtlList = jdbcTemplate.query(sDynamicQuery2,
						new BeanPropertyRowMapper<>(PayableAgewiseBean.class));
			}*/
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in Get Receivable Agewise Dtl List", e);
		}
		return lPayableAgewiseDtlList;

	}
	@Override
	public List<PayableAgewiseBean> getPayableAgewiseDtlnew(PayableAgewiseBean objPayableAgewiseBean) {
		// TODO Auto-generated method stub

		List<PayableAgewiseBean> lPayableAgewiseDtlList = new ArrayList<>();
		try {
			
			String companyCodes[] = objPayableAgewiseBean.getCompanyCode().split(",");
			String compCode="";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode==""){
					compCode=   "'"+companyCodes[i];
				}					
				else{
					compCode+= ","+companyCodes[i];
				}
			}
			compCode +=  "'";
	    	String sDynamicQuery1 =  "select * from vw_supplier_ageing_report_only_unallocated("+compCode+",'"+objPayableAgewiseBean.getSupplierCode()+"','"+objPayableAgewiseBean.getFromDate()+"','"+objPayableAgewiseBean.getToDate()+"')";
			String sDynamicQuery2 =  " select * from vw_supplier_ageing_report_only_unallocated(null,'"+objPayableAgewiseBean.getSupplierCode()+"','"+objPayableAgewiseBean.getFromDate()+"','"+objPayableAgewiseBean.getToDate()+"')";
			System.out.println("compCode::::"+compCode);
			System.out.println(sDynamicQuery1);
			System.out.println(sDynamicQuery2);
			
			if(compCode!="" && compCode!=null ){
				lPayableAgewiseDtlList = jdbcTemplate.query(sDynamicQuery1,
						new BeanPropertyRowMapper<>(PayableAgewiseBean.class));
				
			}
			else
			{
				lPayableAgewiseDtlList = jdbcTemplate.query(sDynamicQuery2,
						new BeanPropertyRowMapper<>(PayableAgewiseBean.class));
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Receivable Agewise Dtl List", e);
		}
		return lPayableAgewiseDtlList;

	}

	// ════════════════════════════════════════════════════════════════════════
	// SUPPLIER SOA POPUP — never touches the existing list-page functions
	// ════════════════════════════════════════════════════════════════════════
	@Override
	public PayableAgewiseResultBean getSupplierSoaBreakup(PayableAgewiseBean bean) {
		PayableAgewiseResultBean result = new PayableAgewiseResultBean();
		List<PayableAgewiseBean> soaList    = new ArrayList<>();
		List<PayableAgewiseBean> ageingList = new ArrayList<>();
		try {
			String company  = bean.getCompanyCode()  == null ? "C0001" : bean.getCompanyCode();
			String supplier = bean.getSupplierCode() == null ? ""      : bean.getSupplierCode();
			String asOnDate = bean.getToDate()       == null ? ""      : bean.getToDate();

			// Transaction list
			java.util.List<java.util.Map<String, Object>> soaRows = jdbcTemplate.queryForList(
				"SELECT * FROM fn_supplier_soa_breakup_temp(?, to_date(?,'DD/MM/YYYY'), ?)",
				new Object[] { supplier, asOnDate, company }
			);
			for (java.util.Map<String, Object> row : soaRows) {
				PayableAgewiseBean b = new PayableAgewiseBean();
				b.setInvoiceNo        (row.get("invoice_no")         != null ? row.get("invoice_no").toString()         : "");
				b.setInvoiceDate      (row.get("invoice_date")       != null ? row.get("invoice_date").toString()       : "");
				b.setPartyInvoiceNo   (row.get("party_invoice_no")   != null ? row.get("party_invoice_no").toString()   : "");
				b.setPartyInvoiceDate (row.get("party_invoice_date") != null ? row.get("party_invoice_date").toString() : "");
				b.setCurrency         (row.get("currency")           != null ? row.get("currency").toString()           : "");
				b.setAmount           (toDouble(row.get("amount")));
				b.setPaidAmount       (toDouble(row.get("paid_amount")));
				b.setBalanceField     (toDouble(row.get("balance")));
				b.setPayVoucherNo     (row.get("pay_voucher_no")     != null ? row.get("pay_voucher_no").toString()     : "");
				b.setPayDate          (row.get("pay_date")           != null ? row.get("pay_date").toString()           : "");
				b.setChequeNo         (row.get("cheque_no")          != null ? row.get("cheque_no").toString()          : "");
				b.setDescription      (row.get("description")        != null ? row.get("description").toString()        : "");
				soaList.add(b);
			}
			result.setSupplierSoaList(soaList);

			// Ageing summary
			java.util.List<java.util.Map<String, Object>> ageRows = jdbcTemplate.queryForList(
				"SELECT * FROM fn_supplier_ageing_summary_temp(?, to_date(?,'DD/MM/YYYY'), ?)",
				new Object[] { supplier, asOnDate, company }
			);
			for (java.util.Map<String, Object> row : ageRows) {
				PayableAgewiseBean b = new PayableAgewiseBean();
				b.setDays0to15    (toDouble(row.get("days0to15")));
				b.setDays16to30   (toDouble(row.get("days16to30")));
				b.setDays31to45   (toDouble(row.get("days31to45")));
				b.setDays46to60   (toDouble(row.get("days46to60")));
				b.setAbove60      (toDouble(row.get("above60")));
				b.setAbove90      (toDouble(row.get("above90")));
				b.setAbove100     (toDouble(row.get("above100")));
				b.setAbove120     (toDouble(row.get("above120")));
				b.setAbove180popup(toDouble(row.get("above180")));
				b.setUnAdjusted   (toDouble(row.get("unadjusted")));
				b.setTotalAmount  (toDouble(row.get("total_amount")));
				ageingList.add(b);
			}
			result.setAgeingList(ageingList);
			result.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			result.setSuccess(false);
		}
		return result;
	}

	private static double toDouble(Object o) {
		if (o == null) return 0d;
		try { return Double.parseDouble(o.toString()); }
		catch (Exception e) { return 0d; }
	}

}
