package com.feedertech.mis.uploadreport;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
@Repository
public class UploadReportDAOImpl implements  UploadReportDAO{
	
	@Autowired
	DataSource dataSource;
	
	@Override
	public List<SelectivityBean> getDropDown() {
		List<SelectivityBean> list = new ArrayList<SelectivityBean>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			list = jdbcTemplate.query(UploadReportQueryUtil.ContainerNoList,new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			////LOGGER.error("Error in Getting Container Number List", e);
		}

		return list;
	}

	@Override
	public List<UploadReportBean> getList(UploadReportBean bean) throws CustomException {
		// TODO Auto-generated method stub
		List<UploadReportBean> objbean = new ArrayList<UploadReportBean>();
		String whereCond = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if (bean.getVoyage_id() != null && !bean.getVoyage_id().isEmpty()) {
				whereCond = whereCond + " where voyage_id ='" + bean.getVoyage_id() + "'";
			}
			if (bean.getLoading_id() != null && !bean.getLoading_id().isEmpty()) {
				whereCond = whereCond + " and loading_id ='" + bean.getLoading_id() + "'";
			}
		

			objbean = jdbcTemplate.query(UploadReportQueryUtil.onloadlist + whereCond + "",
					new BeanPropertyRowMapper<UploadReportBean>(UploadReportBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objbean;
	}

	@Override
	public List<Map<String, Object>> list(UploadReportBean bean) {
		List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
		try { 
		/*	String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			 */
			String whereCond = "";
 
/*	if (!convertNullString(fromdate).isEmpty()) {
				wherecondition = wherecondition + " and  to_date(to_char(invoice_dt,'dd-mm-yyyy'),'dd-mm-yyyy')  >= " + "to_date('" + fromdate + "','dd-mm-yyyy')  ";
			}
			if (!convertNullString(todate).isEmpty()) {
				wherecondition = wherecondition + " and  to_date(to_char(invoice_dt,'dd-mm-yyyy'),'dd-mm-yyyy')  <= " + "to_date('" + todate + "','dd-mm-yyyy') ";
			}
		*/
			if (bean.getVoyage_id() != null && !bean.getVoyage_id().isEmpty()) {
				whereCond = whereCond + " where voyage_id='" + bean.getVoyage_id() + "'";
			}
			if (bean.getLoading_id() != null && !bean.getLoading_id().isEmpty()) {
				whereCond = whereCond + " and loading_id ='" + bean.getLoading_id() + "'";
			}
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		//	System.out.println(TransReportQueryUtil.PENDING_CONTAINER_TO_ASSIGN);
			list = jdbcTemplate
					.queryForList(UploadReportQueryUtil.list+ whereCond + "");

		} catch (DataAccessException e) {
			////LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public UploadReportBean getStatus(String containerId) throws Exception {
		UploadReportBean Bean = new UploadReportBean();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			List<UploadReportBean> listBean = jdbcTemplate.query(UploadReportQueryUtil.POPUPLIST,new Object[] { containerId},
					new BeanPropertyRowMapper<UploadReportBean>(UploadReportBean.class));
			List<UploadReportBean> listBean1 = jdbcTemplate.query(UploadReportQueryUtil.POPUPLIST1,new Object[] { containerId},
					new BeanPropertyRowMapper<UploadReportBean>(UploadReportBean.class));
/*			List<UploadReportBean> listbean2 = jdbcTemplate.query(UploadReportQueryUtil.Date,new Object[] { containerId},
					new BeanPropertyRowMapper<UploadReportBean>(UploadReportBean.class));*/
			String dummy=listBean.get(0).getScontainerno();
			String dummy1=listBean1.get(0).getScontainerno();
			String dummy2=listBean.get(0).getCreated_date();
			//String dummy2=listbean2.get(0).getScontainerno();

			Bean.setScontainerno(dummy);
			Bean.setScontainerno(dummy1);
			Bean.setCreated_date(dummy2);
		//	Bean.setScontainerno(dummy2);

		//	Bean.setCreated_date(listBean);
		//	Bean.setCreatedDate(listbean2);
			Bean.setCreated_date(dummy2);
			Bean.setDetailList(listBean);
			Bean.setGrid2(listBean1);
		} catch (DataAccessException e) {
			e.printStackTrace();
			

		}
		return Bean;
	}
}
