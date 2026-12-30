package com.feedertech.operations.loading.operationdetails;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
@Repository
public class OperationdetailsDAOImpl implements OperationdetailsDAO{
	
	@Autowired
	DataSource dataSource;
	
	
	@Override
	public List<OperationdetailsBean> getOperationdetailsList(OperationdetailsBean bean) {
		List<OperationdetailsBean> operationdetailsBean = new ArrayList<>();
		
		String whereCond = "";
		try {
			
			if (bean.getVesselname() != null && !bean.getVesselname().isEmpty()) {
				whereCond = whereCond + " and brh.vessel_id='" + bean.getVesselname() + "'";
			}
			if (bean. getCustomer() != null && !bean.getCustomer().isEmpty()){
				whereCond = whereCond + " and brd.mlo='" + bean.getCustomer() + "'";
			}
			if (bean.getBookrequesetid() != null && !bean.getBookrequesetid().isEmpty()){
				whereCond = whereCond + " and brd.book_dtl_id like '%" + bean.getBookrequesetid() + "%'";
			}
			if (bean.getVoyage() != null && !bean.getVoyage().isEmpty()){
				whereCond = whereCond + " and   brh.voyage_no ='" + bean.getVoyage() + "'";
			}
			if (bean.getLoadingNo() != null && !bean.getLoadingNo().isEmpty()){
				whereCond = whereCond + " and  ls.loading_id ='" + bean.getLoadingNo() + "'";
			}
			if (bean.getBillno() != null && !bean.getBillno().isEmpty()){
				whereCond = whereCond + " and bolh.bl_no='" + bean.getBillno() + "'";
			}
			if (bean.getQuotationNo() != null && !bean.getQuotationNo().isEmpty()){
				whereCond = whereCond + " and sih.quotation_no ='" + bean.getQuotationNo() + "'";
			}
			if (bean.getPol() != null && !bean.getPol().isEmpty()){
				whereCond = whereCond + " and  concat(brd.pol,'-',brd.polseq)='" + bean.getPol() + "'";
			}
			if (bean.getPod() != null && !bean.getPod().isEmpty()){
				whereCond = whereCond + " and concat(brd.pod,'-',brd.podseq)='" + bean.getPod() + "'";
			}
			if (bean.getInvoiceno() != null && !bean.getInvoiceno().isEmpty()){
				whereCond = whereCond + " and (gib.invoice_no='" + bean.getInvoiceno() + "' or si.invoice_no	like '%"+ bean.getInvoiceno()+"%')";
			}
			whereCond = whereCond + "group by brh.book_req_id ,brh.vessel_id,vs.vessel_name, brh.voyage_no,brd.book_dtl_id,mlo.mlo_name,brd.mlo, brd.pol,brd.pod,brd.fpod,ls.loading_id,bolh.bl_no,bolh.dummy_bl_no,si.invoice_no,gib.invoice_no,si.invoice_dt,sih.quotation_no ";
			System.out.println(OperationdetailsQueryUtil.sOperationdetailsList+whereCond);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			operationdetailsBean = jdbcTemplate.query(OperationdetailsQueryUtil.sOperationdetailsList+whereCond,
					new BeanPropertyRowMapper<>(OperationdetailsBean.class));
			
		} catch (DataAccessException e) {
		
			e.printStackTrace();
		}
		return operationdetailsBean;
		

	}

}
