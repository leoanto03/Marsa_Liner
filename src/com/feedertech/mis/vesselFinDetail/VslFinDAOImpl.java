package com.feedertech.mis.vesselFinDetail;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class VslFinDAOImpl implements VslFinDAO {

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<VslFinBean> getList(VslFinBean bean) throws CustomException {
		// TODO Auto-generated method stub
		List<VslFinBean> objbean = new ArrayList<VslFinBean>();
		String whereCond = "";
		try {
			// UserDetail userDetails = (UserDetail)
			// SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			// if (bean.getVoyage_id() != null &&
			// !bean.getVoyage_id().isEmpty()) {
			// whereCond = whereCond + " where voyage_id ='" +
			// bean.getVoyage_id() + "'";
			// }
			// if (bean.getLoading_id() != null &&
			// !bean.getLoading_id().isEmpty()) {
			// whereCond = whereCond + " and loading_id ='" +
			// bean.getLoading_id() + "'";
			// }

			objbean = jdbcTemplate.query(VslFinQueryUtil.onloadlist + whereCond + "", new BeanPropertyRowMapper<VslFinBean>(VslFinBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objbean;
	}

	@Override
	public VslFinResultBean insertData(VslFinResultBean rsBean) throws Exception {
		VslFinResultBean rBean = new VslFinResultBean();
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			Object[] params = new Object[] { rsBean.getHdrBean().getVesselName(), rsBean.getHdrBean().getCountryBuild(), rsBean.getHdrBean().getHomogeneoudIntake14t(),
					rsBean.getHdrBean().getSector(), rsBean.getHdrBean().getYardTier(), rsBean.getHdrBean().getEco(), rsBean.getHdrBean().getSize(), rsBean.getHdrBean().getGear(),
					rsBean.getHdrBean().getEfficiency(), rsBean.getHdrBean().getYearOfBuild(), rsBean.getHdrBean().getDwtCapacity(), rsBean.getHdrBean().getScrubberFitted(),
					rsBean.getHdrBean().getIceClass(), rsBean.getHdrBean().getRfCapacity(), rsBean.getHdrBean().getDownloadedBy(), rsBean.getHdrBean().getDownloadedDt(),
					rsBean.getHdrBean().getDownloadedFor(), rsBean.getHdrBean().getMsiBaseCase(), userDetail.getUserId() };
			int hdrId = jdbcTemplate.queryForObject(VslFinQueryUtil.INSERT_HEADER, params, Integer.class);
			for (VslFinDtlBean dtl : rsBean.getQtrlyDtl()) {
				params = new Object[] { hdrId, dtl.getQtrly(), dtl.getFairMrktValue(), dtl.getYr1TcRate(), userDetail.getUserId() };
				jdbcTemplate.update(VslFinQueryUtil.INSERT_QTRLY, params);
			}

			for (VslFinDtlBean dtl : rsBean.getAnnualDtl()) {
				params = new Object[] { hdrId, dtl.getAnnYear(), dtl.getNewBildCntrctPrice(), dtl.getYr0OldPrice(), dtl.getYr5OldPrice(), dtl.getYr10OldPrice(),
						dtl.getYr15OldPrice(), dtl.getYr20OldPrice(), dtl.getScrapPrice(), dtl.getYr1TcRate(), dtl.getOperatingCosts(), userDetail.getUserId() };
				jdbcTemplate.update(VslFinQueryUtil.INSERT_ANNL, params);
			}

			for (VslFinDtlBean dtl : rsBean.getPrjctDtl()) {
				params = new Object[] { hdrId, dtl.getAnnYear(), dtl.getAge(), dtl.getFairMrktValue(), dtl.getYr1TcRate(), dtl.getOperatingCosts(), userDetail.getUserId() };
				jdbcTemplate.update(VslFinQueryUtil.INSERT_PRJCT, params);
			}
			rBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}

	@Override
	public VslFinResultBean delete(String uId) {
		VslFinResultBean rsBean = new VslFinResultBean();
		try {
			jdbcTemplate.update(VslFinQueryUtil.DELETE_PRJCT, new Object[] { Integer.parseInt(uId) });
			jdbcTemplate.update(VslFinQueryUtil.DELETE_ANNUAL, new Object[] { Integer.parseInt(uId) });
			jdbcTemplate.update(VslFinQueryUtil.DELETE_QTRLY, new Object[] { Integer.parseInt(uId) });
			jdbcTemplate.update(VslFinQueryUtil.DELETE_HDR, new Object[] { Integer.parseInt(uId) });
			rsBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rsBean;
	}

	@Override
	public VslFinResultBean edit(String uId) {
		VslFinResultBean rsBean = new VslFinResultBean();
		try {
			rsBean.setHdrBean(jdbcTemplate.queryForObject(VslFinQueryUtil.EDIT_HDR, new Object[] { Integer.parseInt(uId) }, new BeanPropertyRowMapper<>(VslFinBean.class)));
			rsBean.setAnnualDtl(jdbcTemplate.query(VslFinQueryUtil.EDIT_ANN_DTL, new BeanPropertyRowMapper<>(VslFinDtlBean.class), Integer.parseInt(uId)));
			rsBean.setQtrlyDtl(jdbcTemplate.query(VslFinQueryUtil.EDIT_QTRLY_DTL, new BeanPropertyRowMapper<>(VslFinDtlBean.class), Integer.parseInt(uId)));
			rsBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rsBean;
	}

}
