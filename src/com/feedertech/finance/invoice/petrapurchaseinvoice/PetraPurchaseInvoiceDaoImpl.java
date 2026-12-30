package com.feedertech.finance.invoice.petrapurchaseinvoice;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


@Repository
public class PetraPurchaseInvoiceDaoImpl implements PetraPurchaseInvoiceDao{

	
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<Map<String, Object>> getList() {

        String query = "SELECT * FROM vw_petra_purchase_invoice_list";

        return jdbcTemplate.queryForList(query);
    }

	@Override
	public PetraPurchaseInvoiceBean getPetraPurchaseInvoiceForView(String purInvoiceNo) {
		
	    PetraPurchaseInvoiceBean result = new PetraPurchaseInvoiceBean();

	    // ---- HEADER ----
	    String headerSql = "SELECT * FROM fn_petra_pin_hdr(?)";

	    PetraPurchaseInvoiceBean header = jdbcTemplate.queryForObject(
	        headerSql,
	        new Object[]{purInvoiceNo},
	        (rs, rowNum) -> {
	        	PetraPurchaseInvoiceBean h = new PetraPurchaseInvoiceBean();
	            h.setPetraInv(rs.getString("petra_inv"));
	            h.setInvoiceDate(rs.getString("invoice_date"));
	            h.setCompany(rs.getString("company"));
	            h.setCurrency(rs.getString("currency"));
	            h.setExchangeRate(rs.getBigDecimal("exchange_rate"));
	            h.setTotalTc(rs.getBigDecimal("total_tc"));
	            h.setTotalBc(rs.getBigDecimal("total_bc"));
	            h.setSupplierInvoiceNo(rs.getString("supplier_invoice_no"));
	            h.setSupplierInvoiceDate(rs.getString("supplier_invoice_date"));
	            h.setMarsaVendorName(rs.getString("marsa_vendor_name"));
	            h.setLinkedInvoiceNo(rs.getString("linked_invoice_no"));
	            return h;
	        }
	    );
	    result.setHeader(header);

	    // ---- DETAILS ----
	    String detailSql = "SELECT * FROM fn_petra_pin_dtl(?)";

	    List<PetraPurchaseInvoiceDetailBean> details = jdbcTemplate.query(
	        detailSql,
	        new Object[]{purInvoiceNo},
	        (rs, rowNum) -> {
	            PetraPurchaseInvoiceDetailBean d = new PetraPurchaseInvoiceDetailBean();
	            d.setItem(rs.getString("item"));
	            d.setDescription(rs.getString("description"));
	            d.setPoQty(rs.getBigDecimal("po_qty"));
	            d.setInvoiceQty(rs.getBigDecimal("invoice_qty"));
	            d.setUnitPrice(rs.getBigDecimal("unit_price"));
	            d.setTotalPrice(rs.getBigDecimal("total_price"));
	            d.setDiscountAmount(rs.getBigDecimal("discount_amount"));
	            d.setTaxPer(rs.getBigDecimal("tax_per"));
	            d.setTaxAmount(rs.getBigDecimal("tax_amount"));
	            d.setTotalAmt(rs.getBigDecimal("total_amt"));
	            return d;
	        }
	    );
	    result.setDetails(details);

	    return result;
	}
}
