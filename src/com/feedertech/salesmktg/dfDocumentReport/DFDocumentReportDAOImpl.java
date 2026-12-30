package com.feedertech.salesmktg.dfDocumentReport;

import java.sql.Timestamp;
import java.time.LocalDateTime;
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

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class DFDocumentReportDAOImpl implements DFDocumentReportDAO {

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	DataSource dataSource;

	@Override
	public List<DFDocumentReportBean> getDfdocList(int limit, int offset) throws CustomException {
		List<DFDocumentReportBean> docList = new ArrayList<>();
		try {
			String sql = DFDocumentReportQueryUtil.GET_DOC_LIST;
			docList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(DFDocumentReportBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
			throw new CustomException();
		}
		return docList;
	}
	
	@Override
	public DFDocumentReportResultBean saveDF(DFDocumentReportBean bean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		DFDocumentReportResultBean retBean = new DFDocumentReportResultBean();
		int value = 0;
		int count = 0;
		String active="Y";
		try {
			
			Object[] params = new Object[] {bean.getSector(),bean.getCustomer(),bean.getContractType(), bean.getEffectivefrom(), bean.getEndon()};
			
			count = jdbcTemplate.queryForObject(DFDocumentReportQueryUtil.DF_Exists_Count, params,Integer.class);

			if (count == 0) {

				String docid = jdbcTemplate.queryForObject(DFDocumentReportQueryUtil.GET_DF_DOC_ID, String.class);

				value = jdbcTemplate.update(DFDocumentReportQueryUtil.INSERT_DF_DOC, docid, bean.getSector(),
						bean.getCustomer(), bean.getContractType(), bean.getPort(), bean.getBsateu(), bean.getBsawgt(),
						bean.getBsarate(), bean.getShippment(),bean.getDurationMonth(),
						bean.getDurationDays(), bean.getRemarks(),active,bean.getDftype(), bean.getEffectivefrom(), bean.getEndon(),  userDetails.getUserId());
				if (value != 0) {
					retBean.setSuccess(true);
					retBean.setDfid(docid);
				} else {
					retBean.setSuccess(false);
					retBean.setMessage("DF Document Library not saved.");
				}

			}else {
				retBean.setSuccess(false);
				retBean.setMessage("Details already available in the system");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return retBean;
	}

	@Override
	public void dfdocumentReportadd(List<DFDocumentReportBean> dfdocumentReportBean) throws CustomException {
		String active="Y";
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String createdBy = userDetails.getUserId();

			for (int i = 0; i < dfdocumentReportBean.size(); i++) {
				DFDocumentReportBean bean = dfdocumentReportBean.get(i);

				String docid = jdbcTemplate.queryForObject(DFDocumentReportQueryUtil.GET_DF_DOC_ID, String.class);

				jdbcTemplate.update(DFDocumentReportQueryUtil.INSERT_DF_DOC, docid, bean.getSector(),
						bean.getCustomer(), bean.getContractType(), bean.getPort(), bean.getBsateu(), bean.getBsawgt(),
						bean.getBsarate(), bean.getShippment(),bean.getDurationMonth(),
						bean.getDurationDays(),bean.getRemarks(),active,bean.getDftype(), bean.getEffectivefrom(), bean.getEndon(),  createdBy);
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
	}

	@Override
	public List<DFDocumentReportBean> DOCExcelExport() throws Exception {
		List<DFDocumentReportBean> rbean = new ArrayList<>();
		try {

			String query = DFDocumentReportQueryUtil.GET_DF_DOC_REPORT;
//			if (!checkNullValue(dfdocumentReportBean.getVoyage()).isEmpty()) {
//				query = query + "and voyage in ('" + competitionBean.getVoyage() + "')";
//			}

			System.out.println("Query : " + query);
			rbean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(DFDocumentReportBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}

		return rbean;
	}

	@Override
	public DFDocumentReportBean editDF(String dfCode) {

		DFDocumentReportBean dfdocumentReportBean = new DFDocumentReportBean();
		List<DFDocumentReportBean> fileList = new ArrayList<>();
		try {

			Object[] code = new Object[] { dfCode };
			dfdocumentReportBean = jdbcTemplate.queryForObject(DFDocumentReportQueryUtil.editDF, code,new BeanPropertyRowMapper<>(DFDocumentReportBean.class));
			fileList = jdbcTemplate.query(DFDocumentReportQueryUtil.getFileList, code,new BeanPropertyRowMapper<>(DFDocumentReportBean.class));
			dfdocumentReportBean.setFileList(fileList);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return dfdocumentReportBean;
	}

	@Override
	public DFDocumentReportResultBean updateDF(DFDocumentReportBean dfdocumentReportBean) {
		DFDocumentReportResultBean dfdocumentReportResultBean = new DFDocumentReportResultBean();

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String modified_by = userDetails.getUserId();
			LocalDateTime modified_at = LocalDateTime.now(); // Get the current timestamp

			// Format the timestamp as a string if needed
			Timestamp modified_dt = Timestamp.valueOf(modified_at);

			jdbcTemplate.update(DFDocumentReportQueryUtil.updateDF,
					new Object[] { dfdocumentReportBean.getSector(), dfdocumentReportBean.getCustomer(),
			dfdocumentReportBean.getContractType(), dfdocumentReportBean.getPort(),dfdocumentReportBean.getBsateu(), dfdocumentReportBean.getBsawgt(),
			dfdocumentReportBean.getBsarate(), dfdocumentReportBean.getShippment(),dfdocumentReportBean.getEndon(), dfdocumentReportBean.getDurationMonth(),
			dfdocumentReportBean.getDurationDays(),dfdocumentReportBean.getRemarks(),dfdocumentReportBean.getDftype(), dfdocumentReportBean.getEffectivefrom(),modified_by,dfdocumentReportBean.getDfid() });
			dfdocumentReportResultBean.setSuccess(true);
			dfdocumentReportResultBean.setDfid(dfdocumentReportBean.getDfid());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dfdocumentReportResultBean;
	}

	@Override
	public void insertFiles(String dfid, String filename, String path) {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(DFDocumentReportQueryUtil.INSERT_FILES, new Object[] { dfid, filename, path });

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}

	}

	@Override
	public void verifyFlag(String dfCode, String flag) {
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			 	jdbcTemplate.update(DFDocumentReportQueryUtil.UPDATE_VERIFY_DFDOC, new Object[] { flag,userId,dfCode});
			 
		}catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		
	}

	@Override
	public List<DFDocumentReportBean> searchReport(DFDocumentReportBean documentReportBean) {
		List<DFDocumentReportBean> lDFDocumentReportBean = new ArrayList<>();
		try {

			String customer = documentReportBean.getCustomer();
			String sector = documentReportBean.getSector();
			String port = documentReportBean.getPort();

			String query = " SELECT df_id as dfid,sector AS sector, mm.mlo_name AS customer, case when contract_type='1' then 'Multiple Port Pair' when contract_type = '2' then 'Round Trip' when contract_type = '3' then 'Legwise'  else '-' END as contractType,"
					+ " ddr.port AS port, bsa_tue AS bsateu, bsa_wgt AS bsawgt, bsa_rate AS bsarate, shipping_term AS shippment, "
					+ " TO_CHAR(effective_from, 'DD-MM-YYYY') AS effectivefrom, TO_CHAR(end_on, 'DD-MM-YYYY') AS endon, due_month AS durationMonth, termination_days AS durationDays,"
					+ " remarks AS remarks,case when dfcount>0 then 'Y' else 'N' end attachedfile,null_or_empty(verify_flag,'N')  verifyflag, "
					+ " null_or_empty(em.emp_name,'-') verifyName,emm.emp_name createdby,active,case when df_type='1' then 'Sell by MARSALINER' when df_type = '2' then 'Buy by MARSALINER' else '-' END as dftype "
					+ " FROM df_document_report ddr left join mlo_master mm on mm.mlo_code =ddr.customer "
					+ " left join employee_master em on em.emp_id =ddr.verified_by "
					+ " left join employee_master emm on emm.emp_id =ddr.created_by "
					+ " left join (select count(*) dfcount,df_code from df_doc_files group by df_code) ddf on ddf.df_code=df_id where active='Y' ";
					

			if (!"".equals(customer) && customer != null) {
				query = query + " AND ddr.customer in ('" + customer + "')"; 
			}

			if (!"".equals(sector) && sector != null) {
				query = query + " AND ddr.sector in ('" + sector + "')";
			}

			if (port != null && !"".equals(port)) {
				String[] ports = port.split("-");
				query += " AND (";
				for (int i = 0; i < ports.length; i++) {
					if (i > 0) {
						query += " OR ";
					}
					query += "ddr.port LIKE '%" + ports[i].trim() + "%'";
				}
				query += ")";
			}


			query = query + " order by ddr.created_dt desc";

			lDFDocumentReportBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(DFDocumentReportBean.class));

		} catch (Exception e) {
			e.printStackTrace();

		}
		return lDFDocumentReportBean;

	}

	@Override
	public String getchecknewmloisexists(String customer) {
		String mlocode = "";
		List<Map<String, Object>> rows = null;
		try {
			rows = jdbcTemplate.queryForList(DFDocumentReportQueryUtil.Check_mlo_code_new, new Object[] { customer });
			for (Map row : rows) {
				mlocode = String.valueOf(row.get("mlo_code"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return mlocode;
	}

	@Override
	public String getcheckServiceisexists(String sector) {
		String sectorCode = "";
		List<Map<String, Object>> rows = null;
		try {
			rows = jdbcTemplate.queryForList(DFDocumentReportQueryUtil.Check_sector_code_new, new Object[] { sector,sector });
			for (Map row : rows) {
				sectorCode = String.valueOf(row.get("sector_code"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return sectorCode;
	}

	@Override
	public String getcheckpolpodisexists(String port) {
		String portcode = "";
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DFDocumentReportQueryUtil.checkport,new Object[] { port });
			for (Map row : rows) {
				portcode = String.valueOf(row.get("port_code"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return portcode;
	}

	@Override
	public boolean deletedoc(String dfid) {
		boolean flag = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			Integer count = jdbcTemplate.update(DFDocumentReportQueryUtil.deleteDF, new Object[] { dfid });
			if (count != 0) {
				flag = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;

	}

}
