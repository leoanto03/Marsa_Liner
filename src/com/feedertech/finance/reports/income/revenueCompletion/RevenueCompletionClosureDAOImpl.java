package com.feedertech.finance.reports.income.revenueCompletion;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.master.user.UserDetail;

@Repository
public class RevenueCompletionClosureDAOImpl implements RevenueCompletionClosureDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(RevenueCompletionClosureDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Override
	public List<RevenueCompletionClosureBean> getVesselData() {
		List<RevenueCompletionClosureBean> list = new ArrayList<RevenueCompletionClosureBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(RevenueCompletionClosureQueryUtil.GET_VESSEL_DATA);

			for (Map row : rows) {
				RevenueCompletionClosureBean bean = new RevenueCompletionClosureBean();
				bean.setId(String.valueOf(row.get("VESSEL_CODE")));
				bean.setText(String.valueOf(row.get("VESSEL_name")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<RevenueCompletionClosureBean> getVoyageData(String vessel) {
		List<RevenueCompletionClosureBean> list = new ArrayList<RevenueCompletionClosureBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(RevenueCompletionClosureQueryUtil.GET_VOYAGE_DATA, new Object[] { vessel });

			for (Map row : rows) {
				RevenueCompletionClosureBean bean = new RevenueCompletionClosureBean();
				bean.setId(String.valueOf(row.get("VOYAGE_ID")));
				bean.setText(String.valueOf(row.get("VOYAGE_ID")));
				bean.setSector(String.valueOf(row.get("sector_id")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<RevenueCompletionClosureBean> getPortData(String voyage) {
		List<RevenueCompletionClosureBean> list = new ArrayList<RevenueCompletionClosureBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(RevenueCompletionClosureQueryUtil.GET_PORT_DATA, new Object[] { voyage });

			for (Map row : rows) {
				RevenueCompletionClosureBean bean = new RevenueCompletionClosureBean();
				bean.setId(String.valueOf(row.get("port_code")));
				bean.setText(String.valueOf(row.get("port_code")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	@Override
	public List<RevenueCompletionClosureBean> getServiceData() {
		List<RevenueCompletionClosureBean> list = new ArrayList<RevenueCompletionClosureBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(RevenueCompletionClosureQueryUtil.GET_SERVICE_DATA);

			for (Map row : rows) {
				RevenueCompletionClosureBean bean = new RevenueCompletionClosureBean();
				bean.setId(String.valueOf(row.get("sector_code")));
				bean.setText(String.valueOf(row.get("sector_code")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;

	}

	@Override
	public List<RevenueCompletionClosureBean> getSlotData() {
		List<RevenueCompletionClosureBean> list = new ArrayList<RevenueCompletionClosureBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(RevenueCompletionClosureQueryUtil.GET_SLOT_DATA);

			for (Map row : rows) {
				RevenueCompletionClosureBean bean = new RevenueCompletionClosureBean();
				bean.setId(String.valueOf(row.get("mlo_code")));
				bean.setText(String.valueOf(row.get("mlo_short_name")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

	private String convertNullString(String value) {
		try {
			if (value.trim().equals("null") || value.trim() == null || value == "null") {
				value = "";
			}
		} catch (Exception e) {
			e.printStackTrace();
			value = "";

		}

		return value;
	}

	@Override
	public List<RevenueCompletionClosureBean> getAddData(RevenueCompletionClosureBean ibean) {
		List<RevenueCompletionClosureBean> list = new ArrayList<RevenueCompletionClosureBean>();
		try {
			String wherecondition = "";

			if (convertNullString(ibean.getVoyage()).isEmpty()) {
				wherecondition = wherecondition + " and LOADING_SUMMARY.VOYAGE_ID like '%'";
			} else if (convertNullString(ibean.getVessel()).isEmpty()) {
				wherecondition = wherecondition + " and LOADING_SUMMARY.VOYAGE_ID like '" + ibean.getVessel() + "%'";
			} else {
				wherecondition = wherecondition + " and LOADING_SUMMARY.VOYAGE_ID like '" + ibean.getVoyage() + "%'";
			}

			if (convertNullString(ibean.getPol()).isEmpty()) {
				wherecondition = wherecondition + " and LOADING_SUMMARY.POL like '%'";
			} else {
				wherecondition = wherecondition + " and LOADING_SUMMARY.POL like '" + ibean.getPol() + "%'";
			}
			if (convertNullString(ibean.getPod()).isEmpty()) {
				wherecondition = wherecondition + " and LOADING_SUMMARY.POD like '%'";
			} else {
				wherecondition = wherecondition + " and LOADING_SUMMARY.POD like '" + ibean.getPod() + "%' ";
			}

			if (convertNullString(ibean.getSlotact()).isEmpty()) {
				wherecondition = wherecondition + " and LOADING_SUMMARY.SLOT_CODE like '%'";
			} else {
				wherecondition = wherecondition + " and LOADING_SUMMARY.SLOT_CODE like '" + ibean.getSlotact() + "%' ";
			}

			if (!convertNullString(ibean.getFromDate()).isEmpty())
				wherecondition = wherecondition + " and b.bl_date >= to_date('" + ibean.getFromDate() + "','mm/dd/yyyy')";

			if (!convertNullString(ibean.getToDate()).isEmpty())
				wherecondition = wherecondition + " and b.bl_date <= to_date('" + ibean.getToDate() + "','mm/dd/yyyy')";
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(RevenueCompletionClosureQueryUtil.GET_DYNAMICS_ADD_DATA + wherecondition
					+ "ORDER BY  LOADING_SUMMARY.voyage_id,LOADING_SUMMARY.POL,LOADING_SUMMARY.POD, LOADING_SUMMARY.PORT_SEQUENCE");

			for (Map row : rows) {
				RevenueCompletionClosureBean bean = new RevenueCompletionClosureBean();

				String loadingId = String.valueOf(row.get("LOADING_ID"));
				bean.setVessel(convertNullString(String.valueOf(row.get("vessel_id"))));
				bean.setVoyage(convertNullString(String.valueOf(row.get("VOYAGE_ID"))));
				bean.setPol(convertNullString(String.valueOf(row.get("pol"))));
				bean.setPod(convertNullString(String.valueOf(row.get("pod"))));
				bean.setMlo(convertNullString(String.valueOf(row.get("mloname"))));
				bean.setSlotAc(convertNullString(String.valueOf(row.get("slotname"))));
				bean.setSubslot(convertNullString(String.valueOf(row.get("subslotname"))));
				bean.setTwenty(Integer.parseInt(String.valueOf(row.get("teus20"))));
				bean.setForty(Integer.parseInt(String.valueOf(row.get("teus40"))));
				bean.setTotalTeus(Integer.parseInt(String.valueOf(row.get("total_teus"))));
				bean.setWeight(convertNullString(String.valueOf(row.get("TOTAL_WEIGHT"))));
				bean.setMh40(convertNullString(String.valueOf(row.get("MH40"))));
				bean.setDh40(convertNullString(String.valueOf(row.get("DH40"))));
				bean.setRh40(convertNullString(String.valueOf(row.get("RH40"))));
				bean.setDi20(convertNullString(String.valueOf(row.get("DI20"))));
				bean.setDi40(convertNullString(String.valueOf(row.get("DI40"))));
				bean.setOogSlotAc(convertNullString(String.valueOf(row.get("OOG_SLOT_LOSS"))));
				bean.setSailingDate(convertNullString(String.valueOf(row.get("SAILING_DT"))));
				bean.setBlno(convertNullString(String.valueOf(row.get("bl_no"))));

				bean.setInvoiceType("To be invoiced");
				List<Map<String, Object>> birows = jdbcTemplate.queryForList(RevenueCompletionClosureQueryUtil.GET_BILLING_DATA,
						new Object[] { String.valueOf(row.get("bl_no")) });

				for (Map birow : birows) {
					bean.setBilRemarks(convertNullString(String.valueOf(birow.get("bill_remarks"))));
					bean.setInvoiceType(convertNullString(String.valueOf(birow.get("REVENVE_CLOSE"))));
				}

				bean.setSpecial(convertNullString(String.valueOf(row.get("SPECIAL"))));
				bean.setBillTerm(convertNullString(String.valueOf(row.get("BILLING_TERMS"))));
				bean.setShipment(convertNullString(String.valueOf(row.get("SHIPMENT"))));
				bean.setRemarks(convertNullString(String.valueOf(row.get("Remarks"))));
				bean.setFlagRemarks("textArea");
				bean.setD20(Integer.parseInt(String.valueOf(row.get("D20"))));
				bean.setD40(Integer.parseInt(String.valueOf(row.get("D40"))));
				bean.setD45(Integer.parseInt(String.valueOf(row.get("D45"))));
				bean.setM20(Integer.parseInt(String.valueOf(row.get("M20"))));
				bean.setM40(Integer.parseInt(String.valueOf(row.get("M40"))));
				bean.setM45(Integer.parseInt(String.valueOf(row.get("M45"))));
				bean.setR20(Integer.parseInt(String.valueOf(row.get("R20"))));
				bean.setR40(Integer.parseInt(String.valueOf(row.get("R40"))));
				bean.setRi20(Integer.parseInt(String.valueOf(row.get("RI20"))));
				bean.setRi40(Integer.parseInt(String.valueOf(row.get("RI40"))));
				bean.setOog20(Integer.parseInt(String.valueOf(row.get("OOG20"))));
				bean.setOog40(Integer.parseInt(String.valueOf(row.get("OOG40"))));
				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<RevenueCompletionClosureBean> getViewData(RevenueCompletionClosureBean ibean) {
		List<RevenueCompletionClosureBean> list = new ArrayList<RevenueCompletionClosureBean>();
		try {
			String wherecondition = "";

			if (convertNullString(ibean.getVoyage()).isEmpty()) {
				wherecondition = wherecondition + " and LOADING_SUMMARY.VOYAGE_ID like '%'";
			} else if (convertNullString(ibean.getVessel()).isEmpty()) {
				wherecondition = wherecondition + " and LOADING_SUMMARY.VOYAGE_ID like '" + ibean.getVessel() + "%'";
			} else {
				wherecondition = wherecondition + " and LOADING_SUMMARY.VOYAGE_ID like '" + ibean.getVoyage() + "%'";
			}

			if (convertNullString(ibean.getPol()).isEmpty()) {
				wherecondition = wherecondition + " and LOADING_SUMMARY.POL like '%'";
			} else {
				wherecondition = wherecondition + " and LOADING_SUMMARY.POL like '" + ibean.getPol() + "%'";
			}
			if (convertNullString(ibean.getPod()).isEmpty()) {
				wherecondition = wherecondition + " and LOADING_SUMMARY.POD like '%'";
			} else {
				wherecondition = wherecondition + " and LOADING_SUMMARY.POD like '" + ibean.getPod() + "%' ";
			}

			if (convertNullString(ibean.getSlotact()).isEmpty()) {
				wherecondition = wherecondition + " and LOADING_SUMMARY.SLOT_CODE like '%'";
			} else {
				wherecondition = wherecondition + " and LOADING_SUMMARY.SLOT_CODE like '" + ibean.getSlotact() + "%' ";
			}

			if (!convertNullString(ibean.getFromDate()).isEmpty())
				wherecondition = wherecondition + " and b.bl_date >= to_date('" + ibean.getFromDate() + "','mm/dd/yyyy')";

			if (!convertNullString(ibean.getToDate()).isEmpty())
				wherecondition = wherecondition + " and b.bl_date <= to_date('" + ibean.getToDate() + "','mm/dd/yyyy')";
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(RevenueCompletionClosureQueryUtil.GET_DYNAMICS_VIEW_DATA + wherecondition
					+ "ORDER BY  LOADING_SUMMARY.voyage_id,LOADING_SUMMARY.POL,LOADING_SUMMARY.POD, LOADING_SUMMARY.PORT_SEQUENCE");

			for (Map row : rows) {
				RevenueCompletionClosureBean bean = new RevenueCompletionClosureBean();

				String loadingId = String.valueOf(row.get("LOADING_ID"));
				bean.setVessel(convertNullString(String.valueOf(row.get("vessel_id"))));
				bean.setVoyage(convertNullString(String.valueOf(row.get("VOYAGE_ID"))));
				bean.setPol(convertNullString(String.valueOf(row.get("pol"))));
				bean.setPod(convertNullString(String.valueOf(row.get("pod"))));
				bean.setMlo(convertNullString(String.valueOf(row.get("mloname"))));
				bean.setSlotAc(convertNullString(String.valueOf(row.get("slotname"))));
				bean.setTwenty(Integer.parseInt(String.valueOf(row.get("teus20"))));
				bean.setForty(Integer.parseInt(String.valueOf(row.get("teus40"))));
				bean.setTotalTeus(Integer.parseInt(String.valueOf(row.get("total_teus"))));
				bean.setWeight(convertNullString(String.valueOf(row.get("TOTAL_WEIGHT"))));
				bean.setSubslot(convertNullString(String.valueOf(row.get("subslotname"))));
				bean.setMh40(convertNullString(String.valueOf(row.get("MH40"))));
				bean.setDh40(convertNullString(String.valueOf(row.get("DH40"))));
				bean.setRh40(convertNullString(String.valueOf(row.get("RH40"))));
				bean.setDi20(convertNullString(String.valueOf(row.get("DI20"))));
				bean.setDi40(convertNullString(String.valueOf(row.get("DI40"))));
				bean.setOogSlotAc(convertNullString(String.valueOf(row.get("OOG_SLOT_LOSS"))));
				bean.setSailingDate(convertNullString(String.valueOf(row.get("SAILING_DT"))));
				bean.setBlno(convertNullString(String.valueOf(row.get("bl_no"))));

				bean.setInvoiceType("To be invoiced");
				List<Map<String, Object>> birows = jdbcTemplate.queryForList(RevenueCompletionClosureQueryUtil.GET_BILLING_DATA,
						new Object[] { String.valueOf(row.get("bl_no")).trim() });

				for (Map birow : birows) {
					bean.setBilRemarks(convertNullString(String.valueOf(birow.get("bill_remarks"))));
					bean.setInvoiceType(convertNullString(String.valueOf(birow.get("REVENVE_CLOSE"))));
				}

				System.out.println(bean.getInvoiceType());
				bean.setSpecial(convertNullString(String.valueOf(row.get("SPECIAL"))));
				bean.setBillTerm(convertNullString(String.valueOf(row.get("BILLING_TERMS"))));
				bean.setShipment(convertNullString(String.valueOf(row.get("SHIPMENT"))));
				bean.setRemarks(convertNullString(String.valueOf(row.get("Remarks"))));
				bean.setFlagRemarks("textArea");
				bean.setD20(Integer.parseInt(String.valueOf(row.get("D20"))));
				bean.setD40(Integer.parseInt(String.valueOf(row.get("D40"))));
				bean.setD45(Integer.parseInt(String.valueOf(row.get("D45"))));
				bean.setM20(Integer.parseInt(String.valueOf(row.get("M20"))));
				bean.setM40(Integer.parseInt(String.valueOf(row.get("M40"))));
				bean.setM45(Integer.parseInt(String.valueOf(row.get("M45"))));
				bean.setR20(Integer.parseInt(String.valueOf(row.get("R20"))));
				bean.setR40(Integer.parseInt(String.valueOf(row.get("R40"))));
				bean.setRi20(Integer.parseInt(String.valueOf(row.get("RI20"))));
				bean.setRi40(Integer.parseInt(String.valueOf(row.get("RI40"))));
				bean.setOog20(Integer.parseInt(String.valueOf(row.get("OOG20"))));
				bean.setOog40(Integer.parseInt(String.valueOf(row.get("OOG40"))));
				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<RevenueCompletionClosureBean> getEditData(RevenueCompletionClosureBean ibean) {
		List<RevenueCompletionClosureBean> list = new ArrayList<RevenueCompletionClosureBean>();
		try {
			String wherecondition = "";

			if (convertNullString(ibean.getVoyage()).isEmpty()) {
				wherecondition = wherecondition + " and LOADING_SUMMARY.VOYAGE_ID like '%'";
			} else if (convertNullString(ibean.getVessel()).isEmpty()) {
				wherecondition = wherecondition + " and LOADING_SUMMARY.VOYAGE_ID like '" + ibean.getVessel() + "%'";
			} else {
				wherecondition = wherecondition + " and LOADING_SUMMARY.VOYAGE_ID like '" + ibean.getVoyage() + "%'";
			}

			if (convertNullString(ibean.getPol()).isEmpty()) {
				wherecondition = wherecondition + " and LOADING_SUMMARY.POL like '%'";
			} else {
				wherecondition = wherecondition + " and LOADING_SUMMARY.POL like '" + ibean.getPol() + "%'";
			}
			if (convertNullString(ibean.getPod()).isEmpty()) {
				wherecondition = wherecondition + " and LOADING_SUMMARY.POD like '%'";
			} else {
				wherecondition = wherecondition + " and LOADING_SUMMARY.POD like '" + ibean.getPod() + "%' ";
			}

			if (convertNullString(ibean.getSlotact()).isEmpty()) {
				wherecondition = wherecondition + " and LOADING_SUMMARY.SLOT_CODE like '%'";
			} else {
				wherecondition = wherecondition + " and LOADING_SUMMARY.SLOT_CODE like '" + ibean.getSlotact() + "%' ";
			}

			if (!convertNullString(ibean.getFromDate()).isEmpty())
				wherecondition = wherecondition + " and b.bl_date >= to_date('" + ibean.getFromDate() + "','mm/dd/yyyy')";

			if (!convertNullString(ibean.getToDate()).isEmpty())
				wherecondition = wherecondition + " and b.bl_date <= to_date('" + ibean.getToDate() + "','mm/dd/yyyy')";
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(RevenueCompletionClosureQueryUtil.GET_DYNAMICS_EDIT_DATA + wherecondition
					+ "ORDER BY  LOADING_SUMMARY.voyage_id,LOADING_SUMMARY.POL,LOADING_SUMMARY.POD, LOADING_SUMMARY.PORT_SEQUENCE");

			for (Map row : rows) {
				RevenueCompletionClosureBean bean = new RevenueCompletionClosureBean();
				bean.setVessel(String.valueOf(row.get("vessel_id")));
				String loadingId = String.valueOf(row.get("LOADING_ID"));
				bean.setVoyage(convertNullString(String.valueOf(row.get("VOYAGE_ID"))));
				bean.setPol(convertNullString(String.valueOf(row.get("pol"))));
				bean.setPod(convertNullString(String.valueOf(row.get("pod"))));
				bean.setMlo(convertNullString(String.valueOf(row.get("mloname"))));
				bean.setSlotAc(convertNullString(String.valueOf(row.get("slotname"))));
				bean.setTwenty(Integer.parseInt(String.valueOf(row.get("teus20"))));
				bean.setForty(Integer.parseInt(String.valueOf(row.get("teus40"))));
				bean.setTotalTeus(Integer.parseInt(String.valueOf(row.get("total_teus"))));
				bean.setWeight(convertNullString(String.valueOf(row.get("TOTAL_WEIGHT"))));
				bean.setMh40(convertNullString(String.valueOf(row.get("MH40"))));
				bean.setDh40(convertNullString(String.valueOf(row.get("DH40"))));
				bean.setRh40(convertNullString(String.valueOf(row.get("RH40"))));
				bean.setDi20(convertNullString(String.valueOf(row.get("DI20"))));
				bean.setDi40(convertNullString(String.valueOf(row.get("DI40"))));
				bean.setOogSlotAc(convertNullString(String.valueOf(row.get("OOG_SLOT_LOSS"))));
				bean.setSailingDate(convertNullString(String.valueOf(row.get("SAILING_DT"))));
				bean.setBlno(convertNullString(String.valueOf(row.get("bl_no"))));
				bean.setSpecial(convertNullString(String.valueOf(row.get("SPECIAL"))));
				bean.setBillTerm(convertNullString(String.valueOf(row.get("BILLING_TERMS"))));
				bean.setShipment(convertNullString(String.valueOf(row.get("SHIPMENT"))));
				bean.setSubslot(convertNullString(String.valueOf(row.get("subslotname"))));
				bean.setInvoiceType("To be invoiced");
				List<Map<String, Object>> birows = jdbcTemplate.queryForList(RevenueCompletionClosureQueryUtil.GET_BILLING_DATA,
						new Object[] { String.valueOf(row.get("bl_no")) });
				System.out.println(String.valueOf(row.get("bl_no")));
				for (Map birow : birows) {
					bean.setBilRemarks(convertNullString(String.valueOf(birow.get("bill_remarks"))));
					bean.setInvoiceType(convertNullString(String.valueOf(birow.get("REVENVE_CLOSE"))));
				}

				bean.setRemarks(convertNullString(String.valueOf(row.get("Remarks"))));
				bean.setFlagRemarks("textArea");
				bean.setD20(Integer.parseInt(String.valueOf(row.get("D20"))));
				bean.setD40(Integer.parseInt(String.valueOf(row.get("D40"))));
				bean.setD45(Integer.parseInt(String.valueOf(row.get("D45"))));
				bean.setM20(Integer.parseInt(String.valueOf(row.get("M20"))));
				bean.setM40(Integer.parseInt(String.valueOf(row.get("M40"))));
				bean.setM45(Integer.parseInt(String.valueOf(row.get("M45"))));
				bean.setR20(Integer.parseInt(String.valueOf(row.get("R20"))));
				bean.setR40(Integer.parseInt(String.valueOf(row.get("R40"))));
				bean.setRi20(Integer.parseInt(String.valueOf(row.get("RI20"))));
				bean.setRi40(Integer.parseInt(String.valueOf(row.get("RI40"))));
				bean.setOog20(Integer.parseInt(String.valueOf(row.get("OOG20"))));
				bean.setOog40(Integer.parseInt(String.valueOf(row.get("OOG40"))));
				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public boolean insertData(List<RevenueCompletionClosureBean> bean) {
		boolean result = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			for (RevenueCompletionClosureBean l : bean) {
				if (l.isSelect()) {
					int count = jdbcTemplate.queryForObject(RevenueCompletionClosureQueryUtil.GET_REVENVE_EXISTS, new Object[] { l.getBlno() },
							Integer.class);

					int closecount = jdbcTemplate.queryForObject(RevenueCompletionClosureQueryUtil.GET_REVENVE_CLOSE_EXISTS,
							new Object[] { l.getBlno() }, Integer.class);

					if (count == 0) {
						String revcode = getREVID();
						jdbcTemplate.update(RevenueCompletionClosureQueryUtil.INSERT_REVENVE,
								new Object[] { revcode, l.getBlno(), l.getRemarks(), l.getBilRemarks() });
					} else {
						jdbcTemplate.update(RevenueCompletionClosureQueryUtil.UPDATE_REVENVE,
								new Object[] { l.getRemarks(), l.getBilRemarks(), l.getBlno() });
					}

					if (closecount == 0) {

						jdbcTemplate.update(RevenueCompletionClosureQueryUtil.INSERT_REVENVE_CLOSE,
								new Object[] { l.getBlno(), l.getType(), l.getRemarks(), userId });
					} else {
						jdbcTemplate.update(RevenueCompletionClosureQueryUtil.UPDATE_REVENVE_CLOSE,
								new Object[] { l.getRemarks(), l.getType(), l.getBlno() });
					}
				}

			}

			result = true;
		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		return result;
	}

	private String getREVID() {
		String code = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(RevenueCompletionClosureQueryUtil.GET_REVENVE_DATA);
			for (Map row : rows) {
				code = convertNullString(String.valueOf(row.get("revenclose")));
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		return code;

	}
}