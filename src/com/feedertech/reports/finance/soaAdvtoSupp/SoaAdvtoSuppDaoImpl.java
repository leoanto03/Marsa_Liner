package com.feedertech.reports.finance.soaAdvtoSupp;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


@Repository

public class SoaAdvtoSuppDaoImpl implements SoaAdvtoSuppDao{

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	@Qualifier("dataSource")
	DataSource dataSource;

	@Override
	public SoaAdvtoSuppResultBean getsoaAdvtoSuppReport(SoaAdvtoSuppBean soaAdvtoSuppBean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		
		SoaAdvtoSuppResultBean  resultBean =  new SoaAdvtoSuppResultBean();
		try {
			List<SoaAdvtoSuppBean> list = new ArrayList<>();

//			 List<SoaAdvtoSuppBean> list = jdbcTemplate.query(SoaAdvtoSuppQueryUtil.GET_SOA_ADV_TO_SUPP_REPORT_DATA, new Object[] 
//					 {soaAdvtoSuppBean.getCompanyCode(),soaAdvtoSuppBean.getSupplier() ,soaAdvtoSuppBean.getFromDate(),soaAdvtoSuppBean.getToDate()},
//					 new BeanPropertyRowMapper<>(SoaAdvtoSuppBean.class));
//			  resultBean.setSoaAdvtoSuppBeanList(list);

			  List<Map<String, Object>> reportData = jdbcTemplate.queryForList(
				        SoaAdvtoSuppQueryUtil.GET_SOA_ADV_TO_SUPP_REPORT_DATA,
				        new Object[] {
				                soaAdvtoSuppBean.getCompanyCode(),
				                soaAdvtoSuppBean.getFromDate(),
				                soaAdvtoSuppBean.getToDate(),
				                StringUtils.isNotBlank(soaAdvtoSuppBean.getSupplier()) ? soaAdvtoSuppBean.getSupplier() : null
				        }
				);
		  

			  for (Map<String, Object> row : reportData) {
				    SoaAdvtoSuppBean bean = new SoaAdvtoSuppBean();
				    bean.setSupplier      (row.get("supplier_code")  != null ? row.get("supplier_code").toString() : "");
				    bean.setDays0to7      (toBD(row.get("days_0_7")));
				    bean.setDays8to15     (toBD(row.get("days_8_15")));
				    bean.setDays16to30    (toBD(row.get("days_16_30")));
				    bean.setDays31to60    (toBD(row.get("days_31_60")));
				    bean.setDays61to90    (toBD(row.get("days_61_90")));
				    bean.setDays91to120   (toBD(row.get("days_91_120")));
				    bean.setDays121andabove(toBD(row.get("days_121_above")));
				    bean.setTotalAmount   (toBD(row.get("total_ageing")));
				    bean.setUnAdjusted    (toBD(row.get("advance_amount")));
				    bean.setOverDue       (toBD(row.get("overdue")));
				    bean.setTotalAmount   (toBD(row.get("total_amt")));
				    bean.setLedgerAmount  (toBD(row.get("ledger_aed")));
				    list.add(bean);
				}
				resultBean.setSoaAdvtoSuppBeanList(list);
			  
		  resultBean.setSuccess(true);
		

	} catch (DataAccessException e) {
		e.printStackTrace();
	}
	return resultBean;
	}
	
	private BigDecimal toBD(Object val) {
	    if (val == null) return BigDecimal.ZERO;
	    if (val instanceof BigDecimal) return (BigDecimal) val;
	    try { return new BigDecimal(val.toString()); }
	    catch (NumberFormatException e) { return BigDecimal.ZERO; }
	}

	@Override
	public SoaAdvtoSuppResultBean getsoaAdvtoSuppReportBreakUp(SoaAdvtoSuppBean soaAdvtoSuppBean) {
	    SoaAdvtoSuppResultBean resultBean = new SoaAdvtoSuppResultBean();
	    try {

	        List<Map<String, Object>> breakdownData = jdbcTemplate.queryForList(
	                "SELECT * FROM fn_soa_supplier_breakdown(?, to_date(?,'dd/mm/yyyy'), to_date(?,'dd/mm/yyyy'), ?)",
	                new Object[] {
	                        soaAdvtoSuppBean.getCompanyCode(),
	                        soaAdvtoSuppBean.getFromDate(),
	                        soaAdvtoSuppBean.getToDate(),
	                        soaAdvtoSuppBean.getSupplier()
	                }
	        );

	        List<SoaAdvtoSuppBean> breakdownList = new ArrayList<>();
	        for (Map<String, Object> row : breakdownData) {
	            SoaAdvtoSuppBean bean = new SoaAdvtoSuppBean();
	            bean.setSupplier        (row.get("supplier_code")  != null ? row.get("supplier_code").toString()  : "");
	            bean.setSupplierName    (row.get("supplier_name")  != null ? row.get("supplier_name").toString()  : "");
	            bean.setInvoiceNo       (row.get("invoice_no")     != null ? row.get("invoice_no").toString()     : "");
	            bean.setInvoiceDate     (row.get("invoice_date")   != null ? row.get("invoice_date").toString()   : "");
	            bean.setInvoiceAmt      (toBD(row.get("invoice_amt")));
	            bean.setDays0to30       (toBD(row.get("days_0_30")));
	            bean.setDays31to60      (toBD(row.get("days_31_60")));
	            bean.setDays61to90      (toBD(row.get("days_61_90")));
	            bean.setDays91to120     (toBD(row.get("days_91_120")));
	            bean.setDays121to150    (toBD(row.get("days_121_150")));
	            bean.setDays151andabove (toBD(row.get("days_151_above")));
	            bean.setTotalAmount     (toBD(row.get("total_ageing")));
	            bean.setUnAdjusted      (toBD(row.get("advance_amount")));
	            bean.setOverDue         (toBD(row.get("overdue")));
	            bean.setTotalAmount     (toBD(row.get("total_amt")));
	            bean.setLedgerAmount    (toBD(row.get("ledger_aed")));
	            breakdownList.add(bean);
	        }
	        resultBean.setSoaAdvtoSuppBeanList(breakdownList);

	        List<Map<String, Object>> breakupData = jdbcTemplate.queryForList(
	                "SELECT * FROM fn_supplier_breakup_all(?, to_date(?,'dd/mm/yyyy'), to_date(?,'dd/mm/yyyy'), ?)",
	                new Object[] {
	                        soaAdvtoSuppBean.getCompanyCode(),
	                        soaAdvtoSuppBean.getFromDate(),
	                        soaAdvtoSuppBean.getToDate(),
	                        soaAdvtoSuppBean.getSupplier()
	                }
	        );

	        List<SoaAdvtoSuppBean> breakupList = new ArrayList<>();
	        for (Map<String, Object> row : breakupData) {
	            SoaAdvtoSuppBean bean = new SoaAdvtoSuppBean();
	            bean.setInvoiceNo   (row.get("invoice_no")   != null ? row.get("invoice_no").toString()   : "");
	            bean.setInvoiceDate (row.get("invoice_date") != null ? row.get("invoice_date").toString()  : "");
	            bean.setInvoiceAmt  (toBD(row.get("amount")));
	            bean.setSourceType  (row.get("source_type")  != null ? row.get("source_type").toString()  : "");
	            breakupList.add(bean);
	        }
	        resultBean.setSoaBreakupBeanList(breakupList);

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return resultBean;
	}


}
