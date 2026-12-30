package com.feedertech.master.salescallreport;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.dashboardscreen.DashBoardResultBean;

import com.feedertech.master.user.UserDetail;



@Repository
@Transactional
public class SalesCallReportsDaoImpl implements SalesCallReportsDao {
	private final static Logger LOGGER = Logger.getLogger(SalesCallReportsDaoImpl.class);
 

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<SalesCallReportsBean> getList() {

		List<SalesCallReportsBean> travelList = new ArrayList<SalesCallReportsBean>();
		try {

			travelList = jdbcTemplate.query(SalesCallReportsQueryUtil.get_emp_List,new BeanPropertyRowMapper<SalesCallReportsBean>(SalesCallReportsBean.class), "","","","","","","");//empty params for def list

		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in List", e);

		}
		return travelList;
	}

	@Override
	public List<SalesCallReportsBean> searchportDtl(SalesCallReportsBean objBookingReportBean) throws Exception {

		List<SalesCallReportsBean> searchList = new ArrayList<SalesCallReportsBean>();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String whereCond = " where 1=1";

		try {
			
			String weekId="";
			if (objBookingReportBean.getWeekId() != null) {
			    weekId=objBookingReportBean.getWeekId().toString();
			}
			
	
			searchList = jdbcTemplate.query(SalesCallReportsQueryUtil.get_emp_List,new Object[] {objBookingReportBean.getSalesPersonId(),objBookingReportBean.getFromDate(),objBookingReportBean.getToDate(),weekId,objBookingReportBean.getRegion(),objBookingReportBean.getCountry(),objBookingReportBean.getLocation()},new BeanPropertyRowMapper<SalesCallReportsBean>(SalesCallReportsBean.class));

			

		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in Booking Report List", e);
		}
		return searchList;
		
	}

	@Override
	public SalesCallReportsResultBean getDrpdownlist() {
		// TODO Auto-generated method stub
		SalesCallReportsResultBean ResultBean = new SalesCallReportsResultBean();

		List<SalesCallReportsBean> companyList = new ArrayList<SalesCallReportsBean>();
		List<SalesCallReportsBean> departmentList = new ArrayList<SalesCallReportsBean>();
		List<SalesCallReportsBean> empList = new ArrayList<SalesCallReportsBean>();
		List<SalesCallReportsBean> positionList = new ArrayList<SalesCallReportsBean>();
		List<SalesCallReportsBean> regionList = new ArrayList<SalesCallReportsBean>();

		try {
			

			companyList = jdbcTemplate.query(SalesCallReportsQueryUtil.companyList,
					new BeanPropertyRowMapper<SalesCallReportsBean>(SalesCallReportsBean.class));

			departmentList = jdbcTemplate.query(SalesCallReportsQueryUtil.departmentList,
					new BeanPropertyRowMapper<SalesCallReportsBean>(SalesCallReportsBean.class));

			empList = jdbcTemplate.query(SalesCallReportsQueryUtil.empList,
					new BeanPropertyRowMapper<SalesCallReportsBean>(SalesCallReportsBean.class));

			positionList = jdbcTemplate.query(SalesCallReportsQueryUtil.positionList,
					new BeanPropertyRowMapper<SalesCallReportsBean>(SalesCallReportsBean.class));
			
			regionList = jdbcTemplate.query(SalesCallReportsQueryUtil.regionList,
					new BeanPropertyRowMapper<SalesCallReportsBean>(SalesCallReportsBean.class));

			ResultBean.setCompanyList(companyList);
			ResultBean.setDepartmentList(departmentList);
			ResultBean.setEmpList(empList);
			ResultBean.setPositionList(positionList);
			ResultBean.setRegionList(regionList);
			
		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error("Error in getDashBoardMasterList", e);
		}

		return ResultBean;
	}

	@Override
	public List<DashBoardResultBean> getdonutList(SalesCallReportsBean objBookingReportBean) {
		List<DashBoardResultBean> list = new ArrayList<DashBoardResultBean>();

		try {
			

			if (objBookingReportBean.getTypeId() == 1) {
				list = jdbcTemplate.query(SalesCallReportsQueryUtil.BranchdonutList,
						new BeanPropertyRowMapper<DashBoardResultBean>(DashBoardResultBean.class));
			}
			if (objBookingReportBean.getTypeId() == 2) {
				list = jdbcTemplate.query(SalesCallReportsQueryUtil.DepartmentdonutList,
						new BeanPropertyRowMapper<DashBoardResultBean>(DashBoardResultBean.class));
			}
			if (objBookingReportBean.getTypeId() == 3) {
				list = jdbcTemplate.query(SalesCallReportsQueryUtil.PositiondonutList,
						new BeanPropertyRowMapper<DashBoardResultBean>(DashBoardResultBean.class));
			}
			if (objBookingReportBean.getTypeId() == 4) {
				list = jdbcTemplate.query(SalesCallReportsQueryUtil.GenderdonutList,
						new BeanPropertyRowMapper<DashBoardResultBean>(DashBoardResultBean.class));
			}
			
			if (objBookingReportBean.getTypeId() == 5) {
				list = jdbcTemplate.query(SalesCallReportsQueryUtil.EmploymentdonutList,
						new BeanPropertyRowMapper<DashBoardResultBean>(DashBoardResultBean.class));
			}

			if (objBookingReportBean.getTypeId() == 6) {
				list = jdbcTemplate.query(SalesCallReportsQueryUtil.StatusdonutList,
						new BeanPropertyRowMapper<DashBoardResultBean>(DashBoardResultBean.class));
			}
			

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

}
