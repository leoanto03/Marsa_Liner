package com.feedertech.finance.transaction.voyageClosing;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.finance.creditnote.CreditNoteBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operation.report.voyageCosting.VoyageCostingDAO;

@Repository
public class VoyageClosingDAOImpl implements VoyageClosingDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(VoyageClosingDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	VoyageCostingDAO voyageCostingDAO;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Override
	public VoyageClosingResultBean voyageClosingList(String typeId,String year) {
		VoyageClosingResultBean resultBean = new VoyageClosingResultBean();
		List<VoyageClosing> voyageClosingList = new ArrayList<>();
		try {
			String dynQuery = "with t as(select voyage_id as voyage,vm.vessel_name as vessel,vo.sch_start_date as scdate,vo.sector_id as service from voyage vo inner join vessel_master vm on vm.vessel_code= vo.vessel_id) select t.service as service,vm.consolidate_voyage_name as consolidateVoyageName,t.voyage,vessel,(SELECT extract(week from scdate))as week,(SELECT extract(year from scdate))as year,(SELECT extract(month from scdate))as month from t  left join voyage_closing_mapping vm on vm.voyage = t.voyage  inner join sector_master sm on sm.sector_code=t.service where  sm.sec_company_code ='C0003'";
			voyageClosingList = jdbcTemplate.query(VoyageClosingQueryUtil.SELECT_LIST, new BeanPropertyRowMapper<>(VoyageClosing.class));

			if (typeId.equalsIgnoreCase("P")) {
				dynQuery = dynQuery + " and (SELECT extract(year from scdate)) ="+ year +"and t.voyage not in (select voyage from voyage_closing_mapping)";
				voyageClosingList = jdbcTemplate.query(dynQuery, new BeanPropertyRowMapper<>(VoyageClosing.class));
			} else if (typeId.equalsIgnoreCase("A")) {

				dynQuery = dynQuery + "and (SELECT extract(year from scdate)) ="+ year +"and t.voyage in (select voyage from voyage_closing_mapping)";
				voyageClosingList = jdbcTemplate.query(dynQuery, new BeanPropertyRowMapper<>(VoyageClosing.class));
			} else {

				dynQuery = dynQuery + "and (SELECT extract(year from scdate)) ="+ year;
				voyageClosingList = jdbcTemplate.query(dynQuery, new BeanPropertyRowMapper<>(VoyageClosing.class));

			}

			resultBean.setEstimatesList(voyageClosingList);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Order List", e);

		}
		return resultBean;
	}

	@Override
	public boolean save(VoyageClosing voyageClosing, String userId) throws ParseException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<VoyageClosing> alCreditNoteList = new ArrayList<>();
		CreditNoteBean bean = null;
		String sCompanyCode = "", sLocnName = "";
		boolean isSuccess = false;
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);

			List<VoyageClosing> crTableData = voyageClosing.getCheckList();
			for (VoyageClosing objCreditNoteDetailBean : crTableData) {

				// for (int i = 0; i < crTableData.size(); i++) {
				jdbcTemplate.update(VoyageClosingQueryUtil.SAVE, new Object[] { objCreditNoteDetailBean.getVoyage(), voyageClosing.getConsolidateVoyage() });
				isSuccess = true;
				// }

			}

		}

		catch (Exception e) {
			isSuccess = false;
			e.printStackTrace();
		}
		return isSuccess;

	}
}
