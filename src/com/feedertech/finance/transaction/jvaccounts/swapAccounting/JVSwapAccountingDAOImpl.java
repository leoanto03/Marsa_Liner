package com.feedertech.finance.transaction.jvaccounts.swapAccounting;

import java.sql.Types;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class JVSwapAccountingDAOImpl implements JVSwapAccountingDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(JVSwapAccountingDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Override
	public List<JVSwapAccountingBean> getJVSwapAccountingHdrList(int limit, int offset) {

		List<JVSwapAccountingBean> lJVAHdrList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lJVAHdrList = jdbcTemplate.query(JVSwapAccountingQueryUtil.GET_SWAP_HDR_LIST, new BeanPropertyRowMapper<>(
					JVSwapAccountingBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in JV Swap Accounting List", e);
		}
		return lJVAHdrList;
	}

	@Override
	public List<JVSwapAccountingBean> getCustomerList() {

		List<JVSwapAccountingBean> lCustomerList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			lCustomerList = jdbcTemplate.query(JVSwapAccountingQueryUtil.GET_CUSTOMER_LIST, new BeanPropertyRowMapper<>(
					JVSwapAccountingBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Customer LIST", e);
		}
		return lCustomerList;

	}

	@Override
	public List<JVSwapAccountingBean> getVoyageList() {

		List<JVSwapAccountingBean> lVoyageList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			lVoyageList = jdbcTemplate.query(JVSwapAccountingQueryUtil.GET_VOYAGE_LIST, new BeanPropertyRowMapper<>(
					JVSwapAccountingBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Voyage LIST", e);
		}
		return lVoyageList;

	}

	@Override
	public List<JVSwapAccountingBean> getSwapVoyageList() {
		List<JVSwapAccountingBean> lswapVoyageList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			lswapVoyageList = jdbcTemplate.query(JVSwapAccountingQueryUtil.GET_SWAP_VOYAGE_LIST, new BeanPropertyRowMapper<>(
					JVSwapAccountingBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Voyage LIST", e);
		}
		return lswapVoyageList;
	}

	@Override
	public List<JVSwapAccountingBean> getSwapPortList() {
		List<JVSwapAccountingBean> lswapPortList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			lswapPortList = jdbcTemplate.query(JVSwapAccountingQueryUtil.GET_SWAP_PORT_LIST, new BeanPropertyRowMapper<>(
					JVSwapAccountingBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}
		return lswapPortList;
	}

	@Override
	public List<JVSwapAccountingBean> getSwapSlotList() {
		List<JVSwapAccountingBean> lSwapSlotList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			lSwapSlotList = jdbcTemplate.query(JVSwapAccountingQueryUtil.GET_SWAP_SLOT_LIST, new BeanPropertyRowMapper<>(
					JVSwapAccountingBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Slot LIST", e);
		}
		return lSwapSlotList;
	}

	@Override
	public List<JVSwapAccountingDetailBean> getVolumeAndWeight(String ssfVoyage, String swapVoyage, String pol, String pod, String slot,
			String swapDec) throws CustomException {
		// TODO Auto-generated method stub
		ArrayList<JVSwapAccountingDetailBean> volList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JVSwapAccountingQueryUtil.GET_SWAP_VOYAGE_VOLUME, new Object[] { ssfVoyage,
					swapVoyage, pol, pod, slot, swapDec });
			for (Map row : rows) {
				JVSwapAccountingDetailBean bean = new JVSwapAccountingDetailBean();
				bean.setSwapVolume(Integer.valueOf((String) row.get("swap_vol")));
				bean.setSwapWeight(Float.valueOf((String) row.get("swap_wt")));
				volList.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Supplier Currency List", e);
			throw new CustomException("Error in Get Volume and Weight List");
		}
		return volList;

	}

	@Override
	public List<JVSwapAccountingBean> getBlNoList(String customer, String voyage, String pol, String pod, String slot) {
		// TODO Auto-generated method stub
		List<JVSwapAccountingBean> lSwapBlList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			/*
			 * String query =
			 * "select b.BL_NO lswapBl from loading a,bill_of_lading_hdr b where b.LOADING_NO=a.LOADING_ID and a.voyage_id='"
			 * + voyage + "' and b.mlo='" + customer + "' and b.SHIPPER='" +
			 * customer + "'";
			 * 
			 * if (!"select".equals(pol)) { query += " and a.pol in (" + pol +
			 * ")"; } if (!"select".equals(pod)) { query += " and a.pod in (" +
			 * pod + ")"; }
			 * 
			 * if (!"select".equals(slot)) { query += " and a.SLOT_CODE='" +
			 * slot + "'"; }
			 */

			/*String query = "select b.BL_NO lswapBl from loading a,bill_of_lading_hdr b where b.LOADING_NO=a.LOADING_ID and a.voyage_id='" + voyage
					+ "'";
			query = query + " and a.VOYAGE_ID=b.VOYAGE and b.MLO=a.MLO and b.SHIPPER=a.SHIPPER_ID";*/
			
			String query = "select b.BL_NO lswapBl from loading_summary a,bill_of_lading_hdr b where b.LOADING_NO=a.LOADING_ID and a.voyage_id='" + voyage
					+ "'";
			query = query + " and a.VOYAGE_ID=b.VOYAGE and b.MLO=a.MLO and b.SHIPPER=a.SHIPPER_ID";

			//System.out.println(query);

			lSwapBlList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(JVSwapAccountingBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in BL No LIST", e);
		}
		return lSwapBlList;
	}

	@Override
	public List<JVSwapAccountingDetailBean> getActualWeight(String blCode, String swapType, String voyage, float exRate, String pol, String pod,
			String slot, String swapVoyage, int volume, int weight1) {
		// TODO Auto-generated method stub
		ArrayList<JVSwapAccountingDetailBean> volList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int d20 = 0, d40 = 0, m20 = 0, m40 = 0, total = 0, difference = 0;
			double diffWeight = 0, rate = 0;
			String weight = "";
			JVSwapAccountingDetailBean bean = new JVSwapAccountingDetailBean();
			/*List<Map<String, Object>> rows = jdbcTemplate.queryForList(JVSwapAccountingQueryUtil.GET_SWAP_ACTUAL_VOLUME, new Object[] { blCode });
			for (Map row : rows) {

				if (row.get("CONTAINER_TYPE").toString().equalsIgnoreCase("D20") || row.get("CONTAINER_TYPE").toString().equalsIgnoreCase("R20")
						|| row.get("CONTAINER_TYPE").toString().equalsIgnoreCase("OOG20")
						|| row.get("CONTAINER_TYPE").toString().equalsIgnoreCase("RI20")) {
					d20 += Integer.parseInt(row.get("QUANTITY").toString());
				} else if (row.get("CONTAINER_TYPE").toString().equalsIgnoreCase("D40")
						|| row.get("CONTAINER_TYPE").toString().equalsIgnoreCase("D45")
						|| row.get("CONTAINER_TYPE").toString().equalsIgnoreCase("R40")
						|| row.get("CONTAINER_TYPE").toString().equalsIgnoreCase("OOG40")
						|| row.get("CONTAINER_TYPE").toString().equalsIgnoreCase("RI40")) {
					d40 += Integer.parseInt(row.get("QUANTITY").toString());
				} else if (row.get("CONTAINER_TYPE").toString().equalsIgnoreCase("M20")) {
					m20 += Integer.parseInt(row.get("QUANTITY").toString());
				} else if (row.get("CONTAINER_TYPE").toString().equalsIgnoreCase("M40")) {
					m40 += Integer.parseInt(row.get("QUANTITY").toString());
				}
				total = d20 + d40 + m20 + m40;
				weight = row.get("GROSS_WEIGHT").toString();
			}*/
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(JVSwapAccountingQueryUtil.GET_SWAP_ACTUAL_DTLS, new Object[] { blCode });
			for (Map row : rows) {
				d20 += Integer.parseInt(row.get("D20").toString()) + Integer.parseInt(row.get("R20").toString()) + Integer.parseInt(row.get("OOG20").toString()) + Integer.parseInt(row.get("RI20").toString());
				d40 += Integer.parseInt(row.get("D40").toString()) + Integer.parseInt(row.get("D45").toString()) + Integer.parseInt(row.get("R40").toString()) + Integer.parseInt(row.get("OOG40").toString()) + Integer.parseInt(row.get("RI40").toString());
				m20 += Integer.parseInt(row.get("M20").toString());
				m40 += Integer.parseInt(row.get("M40").toString());
				total = d20 + d40 + m20 + m40;
				weight = row.get("GROSS_WEIGHT").toString();
				}

			if (swapType.equalsIgnoreCase("MARSALINER")) {
				System.out.println("Container Total :  d20 -- " + d20 + "   --d40 --" + d40 + "   --m20 --" + m20 + "   --m40 --" + m40);

				bean.setSsfD20(d20);
				bean.setSsfD40(d40);
				bean.setSsfM20(m20);
				bean.setSsfM40(m40);
				bean.setSsfTotal(total);

				bean.setSsfVolume(volume);
				difference = total - bean.getSsfVolume();
				bean.setSsfDifference(difference);
				bean.setSsfLaden(difference);

				bean.setSsfWeight(weight1);
				diffWeight = Double.parseDouble(weight) - bean.getSsfWeight();
				bean.setSsfDiffWeight(diffWeight);
				bean.setSsfActualWeight(Float.parseFloat(weight));

				if (bean.getSsfLaden() > 0) {

					rate = calculatingAmount(voyage, swapVoyage, pol, pod, slot);
					bean.setSsfLadenRate(rate);

				}

			} else {
				bean.setSwapD20(d20);
				bean.setSwapD40(d40);
				bean.setSwapM20(m20);
				bean.setSwapM40(m40);
				bean.setSwapTotal(total);

				bean.setSwapVolume(volume);
				difference = total - bean.getSwapVolume();
				bean.setSwapDifference(difference);
				bean.setSwapLaden(difference);

				bean.setSwapWeight(weight1);
				diffWeight = Float.parseFloat(weight) - bean.getSwapWeight();
				bean.setSwapDiffWeight(diffWeight);
				bean.setSwapActualWeight(Float.parseFloat(weight));

				if (bean.getSwapLaden() > 0) {

					rate = calculatingAmount(voyage, swapVoyage, pol, pod, slot);
					bean.setSwapLadenRate(rate);

				}
			}

			volList.add(bean);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Actual Weight", e);
		}
		return volList;
	}

	private double calculatingAmount(String voyage, String swapVoyage, String pol, String pod, String slot) {
		double amount = 0;
		try {
			System.out.println("voyage:::::::RAGSTHALA::::::::;" + amount);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			/*amount = jdbcTemplate.queryForObject(JVSwapAccountingQueryUtil.GET_SWAP_TOTAL, new Object[] { voyage, swapVoyage, pol, pod, slot },
					Double.class);*/
			
			amount = jdbcTemplate.queryForObject(JVSwapAccountingQueryUtil.GET_SWAP_TOTAL1, new Object[] { voyage, swapVoyage, pol, pod, slot },
					Double.class);
			System.out.println("amount:::::::RAGSTHALA::::::::;" + amount);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Rate", e);
		}
		return amount;
	}

	@Override
	public boolean saveSwapAcct(JVSwapAccountingBean swapAccountingBean) {
		boolean success = false;
		int isSaved = 0;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId(), swapCode = generateSwapCode();

			/*
			 * SWAP_ACCT_CODE,MLO_CODE,PAYER_CODE,SWAP_ACCT_DT,VOYAGE_CODE,CURRENCY
			 * , EXCHANGE_RATE,CREATED_DT,CREATED_BY
			 */

			jdbcTemplate = new JdbcTemplate(dataSource);
			isSaved = jdbcTemplate.update(
					JVSwapAccountingQueryUtil.SAVE_SWAP_HDR,
					new Object[] { swapCode, swapAccountingBean.getCustomerCode(), swapAccountingBean.getPayerCode(),
							swapAccountingBean.getSwapDate(), swapAccountingBean.getVoyageCode(), swapAccountingBean.getCurrencyCode(),
							swapAccountingBean.getExRate(), userId });

			if (isSaved > 0)
				success = saveSwapAcctDetails(swapCode, swapAccountingBean);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Save Swap", e);
		}
		return success;
	}

	private boolean saveSwapAcctDetails(String swapCode, JVSwapAccountingBean swapAccountingBean) {
		// TODO Auto-generated method stub
		boolean status = false;
		String swapVoyage, swapPol, swapPod, swapSlot, swapBlno, ssfVoyage, ssfPol, ssfPod, ssfSlot, ssfBlno, swapDtlCode, ssfDtlCode;
		int swapVolume, swapActual, swapD20, swapD40, swapM20, swapM40, swapTotal, swapDifference, swapLaden, swapEmpty, ssfVolume, ssfActual, ssfD20, ssfD40, ssfM20, ssfM40, ssfTotal, ssfDifference, ssfLaden, ssfEmpty, issf = 0, iswap = 0, itype = 0;
		float swapAmt, swapWeight, swapActualWeight, swapDiffWeight, swapEmptyRate, swapLadenRate, swapLocalAmt, ssfAmt, ssfWeight, ssfActualWeight, ssfDiffWeight, ssfEmptyRate, ssfLadenRate, ssfLocalAmt;
		try {

			ArrayList alDetailList = swapAccountingBean.getJvSwapDetail();
			System.out.println("alDetailList :::::::::::::::::::: ");
			System.out.println(alDetailList);
			for (int i = 0; i < alDetailList.size(); i++) {
				HashMap hmDetail = (HashMap) alDetailList.get(i);

				ArrayList alRowList = (ArrayList) hmDetail.get("DetailList");
				System.out.println("alRowList :::::::::::::::::::: ");
				System.out.println(alRowList);
				for (int j = 0; j < alRowList.size(); j++) {
					HashMap hmRowMap = (HashMap) alRowList.get(j);

					/* Swap Account Details........................ */

					if (!"".equalsIgnoreCase(hmRowMap.get("swapVolume").toString()) && !"".equalsIgnoreCase(hmRowMap.get("swapTotal").toString())) {
						swapDtlCode = generateSwapDtlCode();
						swapVoyage = hmRowMap.get("swapVoyage").toString();
						swapPol = hmRowMap.get("swapPol").toString();
						swapPod = hmRowMap.get("swapPod").toString();
						swapSlot = hmRowMap.get("swapSlot").toString();
						swapBlno = hmRowMap.get("swapBlno").toString();

						swapVolume = Integer.valueOf(hmRowMap.get("swapVolume").toString());
						swapActual = Integer.valueOf(hmRowMap.get("swapTotal").toString());
						swapD20 = Integer.valueOf(hmRowMap.get("swapD20").toString());
						swapD40 = Integer.valueOf(hmRowMap.get("swapD40").toString());
						swapM20 = Integer.valueOf(hmRowMap.get("swapM20").toString());
						swapM40 = Integer.valueOf(hmRowMap.get("swapM40").toString());
						swapTotal = Integer.valueOf(hmRowMap.get("swapTotal").toString());
						swapDifference = Integer.valueOf(hmRowMap.get("swapDifference").toString());
						swapLaden = Integer.valueOf(hmRowMap.get("swapLaden").toString());
						swapEmpty = Integer.valueOf(hmRowMap.get("swapEmpty").toString());

						swapAmt = Float.valueOf(hmRowMap.get("swapAmt").toString());
						swapWeight = Float.valueOf(hmRowMap.get("swapWeight").toString());
						swapActualWeight = Float.valueOf(hmRowMap.get("swapActualWeight").toString());
						swapDiffWeight = Float.valueOf(hmRowMap.get("swapDiffWeight").toString());
						swapEmptyRate = Float.valueOf(hmRowMap.get("swapEmptyRate").toString());
						swapLadenRate = Float.valueOf(hmRowMap.get("swapLadenRate").toString());
						swapLocalAmt = Float.valueOf(hmRowMap.get("swapLocalAmt").toString());
						itype = 1;

						jdbcTemplate = new JdbcTemplate(dataSource);
						iswap = jdbcTemplate.update(JVSwapAccountingQueryUtil.SAVE_SWAP_DTL, new Object[] { swapDtlCode, swapCode, swapVoyage,
								swapPol, swapPod, swapSlot, swapBlno, swapVolume, swapWeight, swapD20, swapD40, swapM20, swapM40, swapTotal,
								swapActualWeight, swapDiffWeight, swapDifference, swapLaden, swapEmpty, swapAmt, swapLocalAmt, itype });

						saveSwapRateDtl(swapDtlCode, itype, swapLadenRate, swapEmptyRate);
					}

					/* Ssf Account Details........................ */

					if (!"".equalsIgnoreCase(hmRowMap.get("ssfVolume").toString()) && !"".equalsIgnoreCase(hmRowMap.get("ssfTotal").toString())) {
						ssfDtlCode = generateSwapDtlCode();
						if (!hmRowMap.get("ssfVoyage").toString().isEmpty() && !"".equalsIgnoreCase(hmRowMap.get("ssfVoyage").toString()))
							ssfVoyage = hmRowMap.get("ssfVoyage").toString();
						else
							ssfVoyage = swapAccountingBean.getVoyageCode();

						ssfPol = hmRowMap.get("ssfPol").toString();
						ssfPod = hmRowMap.get("ssfPod").toString();
						ssfSlot = hmRowMap.get("ssfSlot").toString();
						ssfBlno = hmRowMap.get("ssfBlno").toString();

						ssfVolume = Integer.valueOf(hmRowMap.get("ssfVolume").toString());
						ssfActual = Integer.valueOf(hmRowMap.get("swapTotal").toString());
						ssfD20 = Integer.valueOf(hmRowMap.get("ssfD20").toString());
						ssfD40 = Integer.valueOf(hmRowMap.get("ssfD40").toString());
						ssfM20 = Integer.valueOf(hmRowMap.get("ssfM20").toString());
						ssfM40 = Integer.valueOf(hmRowMap.get("ssfM40").toString());
						ssfTotal = Integer.valueOf(hmRowMap.get("ssfTotal").toString());
						ssfDifference = Integer.valueOf(hmRowMap.get("ssfDifference").toString());
						ssfLaden = Integer.valueOf(hmRowMap.get("ssfLaden").toString());
						ssfEmpty = Integer.valueOf(hmRowMap.get("ssfEmpty").toString());

						ssfAmt = Float.valueOf(hmRowMap.get("ssfAmt").toString());
						ssfWeight = Float.valueOf(hmRowMap.get("ssfWeight").toString());
						ssfActualWeight = Float.valueOf(hmRowMap.get("ssfActualWeight").toString());
						ssfDiffWeight = Float.valueOf(hmRowMap.get("ssfDiffWeight").toString());
						ssfEmptyRate = Float.valueOf(hmRowMap.get("ssfEmptyRate").toString());
						ssfLadenRate = Float.valueOf(hmRowMap.get("ssfLadenRate").toString());
						ssfLocalAmt = Float.valueOf(hmRowMap.get("ssfLocalAmt").toString());
						itype = 2;

						issf = jdbcTemplate.update(JVSwapAccountingQueryUtil.SAVE_SWAP_DTL, new Object[] { ssfDtlCode, swapCode, ssfVoyage, ssfPol,
								ssfPod, ssfSlot, ssfBlno, ssfVolume, ssfWeight, ssfD20, ssfD40, ssfM20, ssfM40, ssfTotal, ssfActualWeight,
								ssfDiffWeight, ssfDifference, ssfLaden, ssfEmpty, ssfAmt, ssfLocalAmt, itype });

						saveSwapRateDtl(ssfDtlCode, itype, ssfLadenRate, ssfEmptyRate);
					}
				}
				if (issf > 0 || iswap > 0)
					status = true;

			}
		} catch (Exception e) {
			//LOGGER.error("Error in Save Swap", e);
		}
		return status;
	}

	private boolean saveSwapRateDtl(String swapDtlCode, int slNo, float ladenRate, float emptyRate) {
		boolean success = false;
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(JVSwapAccountingQueryUtil.SAVE_SWAP_RATE, new Object[] { swapDtlCode, slNo, ladenRate, emptyRate });
			success = true;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Save Rate", e);
		}
		return success;
	}

	private boolean updateSwapRateDtl(String swapDtlCode, int slNo, float ladenRate, float emptyRate) {
		boolean success = false;
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(JVSwapAccountingQueryUtil.UPDATE_SWAP_RATE, new Object[] { slNo, ladenRate, emptyRate, swapDtlCode });
			success = true;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Update Rate", e);
		}
		return success;
	}

	private String generateSwapDtlCode() {
		// TODO Auto-generated method stub
		String swapDtlCode = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
//			swapDtlCode = jdbcTemplate.queryForObject(JVSwapAccountingQueryUtil.SWAP_DTL_CODE, String.class);
			swapDtlCode = jdbcTemplate.queryForObject(JVSwapAccountingQueryUtil.SWAP_DTL_CODE1, String.class);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Swap Code Generation", e);
		}
		return swapDtlCode;
	}

	private String generateSwapCode() {
		// TODO Auto-generated method stub
		String swapCode = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			/*swapCode = jdbcTemplate.queryForObject(JVSwapAccountingQueryUtil.SWAP_CODE, String.class);*/
			swapCode = jdbcTemplate.queryForObject(JVSwapAccountingQueryUtil.SWAP_CODE1, String.class);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Swap Code Generation", e);
		}
		return swapCode;
	}

	@Override
	public JVSwapAccountingBean getSwapDataForEdit(String swapCode) {

		JVSwapAccountingBean accountingBean = new JVSwapAccountingBean();
		ArrayList finalList = new ArrayList();
		ArrayList<JVSwapAccountingDetailBean> dtlList = null;
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			int[] types = new int[] { Types.VARCHAR };

			Map map = jdbcTemplate.queryForMap(JVSwapAccountingQueryUtil.GET_SWAP_HDR_EDIT, new Object[] { swapCode }, types);

			/*
			 * hdr.SWAP_ACCT_CODE swapCode,hdr.MLO_CODE
			 * customerCode,hdr.PAYER_CODE payerCode,hdr.SWAP_ACCT_DT
			 * swapDate,hdr.VOYAGE_CODE voyageCode,hdr.CURRENCY
			 * currencyCode,hdr.EXCHANGE_RATE exRate,m.MLO_NAME
			 * customerName,e.MLO_NAME payerName
			 */
			accountingBean.setSwapCode(map.get("swapCode").toString());
			accountingBean.setSwapDate(map.get("swapDate").toString());
			accountingBean.setCustomerCode(map.get("customerCode").toString());
			accountingBean.setCustomerName(map.get("customerName").toString());
			accountingBean.setPayerCode(map.get("payerCode").toString());
			accountingBean.setPayerName(map.get("payerName").toString());
			accountingBean.setVoyageCode(map.get("voyageCode").toString());
			accountingBean.setCurrencyCode(map.get("currencyCode").toString());
			accountingBean.setExRate(Float.valueOf(map.get("exRate").toString()));

			if (map.get("swapCode") != null && !map.get("swapCode").toString().isEmpty()) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JVSwapAccountingQueryUtil.GET_SWAP_DTL_EDIT,
						new Object[] { map.get("swapCode").toString() });
				/*
				 * SWAP_ACCT_DTL_CODE,SWAP_ACCT_CODE ,SWAP_VOYAGE_CODE , POL,
				 * POD, SLOT, BL_NO, SWAP_VOLUME , SWAP_WEIGHT, D20, D40 , M20 ,
				 * M40 , TOTAL, ACTUAL_WT ,DIFF_WEIGHT, DIFF_VOLUME, LADEN,
				 * EMPTY, AMT_USD , AMT_LOCAL,SL_NO
				 */

				JVSwapAccountingDetailBean dtlBean = null;
				Map detailMap = null;
				dtlList = new ArrayList<>();
				int cnt = 0;
				for (Map row : rows) {
					if (cnt % 2 == 0) {
						detailMap = new HashMap<>();
						dtlBean = new JVSwapAccountingDetailBean();
					}

					if (Integer.valueOf(row.get("SL_NO").toString()) == 1) {
						dtlBean.setSwapDtlCode((String) row.get("SWAP_ACCT_DTL_CODE"));
						dtlBean.setSwapVoyage((String) row.get("SWAP_VOYAGE_CODE"));
						dtlBean.setSwapPol((String) row.get("POL"));
						dtlBean.setSwapPod((String) row.get("POD"));
						dtlBean.setSwapSlot((String) row.get("SLOT"));
						dtlBean.setSwapBlno((String) row.get("BL_NO"));
						dtlBean.setSwapActual(Integer.valueOf(row.get("TOTAL").toString()));
						dtlBean.setSwapVolume(Integer.valueOf(row.get("SWAP_VOLUME").toString()));
						dtlBean.setSwapD20(Integer.valueOf(row.get("D20").toString()));
						dtlBean.setSwapD40(Integer.valueOf(row.get("D40").toString()));
						dtlBean.setSwapM20(Integer.valueOf(row.get("M20").toString()));
						dtlBean.setSwapM40(Integer.valueOf(row.get("M40").toString()));
						dtlBean.setSwapTotal(Integer.valueOf(row.get("TOTAL").toString()));
						dtlBean.setSwapActualWeight(Float.parseFloat(row.get("ACTUAL_WT").toString()));
						dtlBean.setSwapDiffWeight(Float.parseFloat(row.get("DIFF_WEIGHT").toString()));
						dtlBean.setSwapWeight(Float.parseFloat(row.get("SWAP_WEIGHT").toString()));
						dtlBean.setSwapDifference(Integer.valueOf(row.get("DIFF_VOLUME").toString()));
						dtlBean.setSwapLaden(Integer.valueOf(row.get("LADEN").toString()));
						dtlBean.setSwapEmpty(Integer.valueOf(row.get("EMPTY").toString()));
						dtlBean.setSwapAmt(Float.parseFloat(row.get("AMT_USD").toString()));
						dtlBean.setSwapLocalAmt(Float.parseFloat(row.get("AMT_LOCAL").toString()));

					} else {

						dtlBean.setSsfDtlCode((String) row.get("SWAP_ACCT_DTL_CODE"));
						dtlBean.setSsfVoyage((String) row.get("SWAP_VOYAGE_CODE"));
						dtlBean.setSsfPol((String) row.get("POL"));
						dtlBean.setSsfPod((String) row.get("POD"));
						dtlBean.setSsfSlot((String) row.get("SLOT"));
						dtlBean.setSsfBlno((String) row.get("BL_NO"));
						dtlBean.setSsfActual(Integer.valueOf(row.get("TOTAL").toString()));
						dtlBean.setSsfVolume(Integer.valueOf(row.get("SWAP_VOLUME").toString()));
						dtlBean.setSsfD20(Integer.valueOf(row.get("D20").toString()));
						dtlBean.setSsfD40(Integer.valueOf(row.get("D40").toString()));
						dtlBean.setSsfM20(Integer.valueOf(row.get("M20").toString()));
						dtlBean.setSsfM40(Integer.valueOf(row.get("M40").toString()));
						dtlBean.setSsfTotal(Integer.valueOf(row.get("TOTAL").toString()));
						dtlBean.setSsfActualWeight(Float.parseFloat(row.get("ACTUAL_WT").toString()));
						dtlBean.setSsfDiffWeight(Float.parseFloat(row.get("DIFF_WEIGHT").toString()));
						dtlBean.setSsfWeight(Float.parseFloat(row.get("SWAP_WEIGHT").toString()));
						dtlBean.setSsfDifference(Integer.valueOf(row.get("DIFF_VOLUME").toString()));
						dtlBean.setSsfLaden(Integer.valueOf(row.get("LADEN").toString()));
						dtlBean.setSsfEmpty(Integer.valueOf(row.get("EMPTY").toString()));
						dtlBean.setSsfAmt(Float.parseFloat(row.get("AMT_USD").toString()));
						dtlBean.setSsfLocalAmt(Float.parseFloat(row.get("AMT_LOCAL").toString()));

					}

					cnt++;
					if (cnt % 2 == 0) {
						dtlList.add(dtlBean);
						detailMap.put("DetailList", dtlList);
					}
				}
				finalList.add(detailMap);
			}
			accountingBean.setJvSwapDetail(finalList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in JV Swap Accounting List", e);
		}
		return accountingBean;
	}

	@Override
	public boolean updateSwapAcct(JVSwapAccountingBean swapAccountingBean) {
		boolean success = false;
		int isUpdated = 0;
		try {

			/*
			 * update SWAP_ACCT_HDR set
			 * MLO_CODE=?,PAYER_CODE=?,SWAP_ACCT_DT=to_date
			 * (?,'DD-MM-YY'),VOYAGE_CODE=?,CURRENCY=?,EXCHANGE_RATE=? where
			 * SWAP_ACCT_CODE=?
			 */

			jdbcTemplate = new JdbcTemplate(dataSource);
			isUpdated = jdbcTemplate.update(JVSwapAccountingQueryUtil.UPDATE_SWAP_HDR,
					new Object[] { swapAccountingBean.getCustomerCode(), swapAccountingBean.getPayerCode(), swapAccountingBean.getSwapDate(),
							swapAccountingBean.getVoyageCode(), swapAccountingBean.getCurrencyCode(), swapAccountingBean.getExRate(),
							swapAccountingBean.getSwapCode() });

			if (isUpdated > 0)
				success = updateSwapAcctDetails(swapAccountingBean);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Save Swap", e);
		}
		return success;
	}

	private boolean updateSwapAcctDetails(JVSwapAccountingBean swapAccountingBean) {
		// TODO Auto-generated method stub
		boolean status = false;
		String swapVoyage, swapPol, swapPod, swapSlot, swapBlno, ssfVoyage, ssfPol, ssfPod, ssfSlot, ssfBlno, swapDtlCode, ssfDtlCode;
		int swapVolume, swapActual, swapD20, swapD40, swapM20, swapM40, swapTotal, swapDifference, swapLaden, swapEmpty, ssfVolume, ssfActual, ssfD20, ssfD40, ssfM20, ssfM40, ssfTotal, ssfDifference, ssfLaden, ssfEmpty, issf = 0, iswap = 0, itype = 0;
		float swapAmt, swapWeight, swapActualWeight, swapDiffWeight, swapEmptyRate, swapLadenRate, swapLocalAmt, ssfAmt, ssfWeight, ssfActualWeight, ssfDiffWeight, ssfEmptyRate, ssfLadenRate, ssfLocalAmt;
		try {

			String swapCode = swapAccountingBean.getSwapCode();
			ArrayList alDetailList = swapAccountingBean.getJvSwapDetail();
			System.out.println("alDetailList :::::::::::::::::::: ");
			System.out.println(alDetailList);
			for (int i = 0; i < alDetailList.size(); i++) {
				HashMap hmDetail = (HashMap) alDetailList.get(i);

				ArrayList alRowList = (ArrayList) hmDetail.get("DetailList");
				System.out.println("alRowList :::::::::::::::::::: ");
				System.out.println(alRowList);
				for (int j = 0; j < alRowList.size(); j++) {
					HashMap hmRowMap = (HashMap) alRowList.get(j);

					/* Swap Account Details........................ */

					if (!"".equalsIgnoreCase(hmRowMap.get("swapVolume").toString()) && !"".equalsIgnoreCase(hmRowMap.get("swapTotal").toString())) {

						swapDtlCode = hmRowMap.get("swapDtlCode").toString();
						swapVoyage = hmRowMap.get("swapVoyage").toString();
						swapPol = hmRowMap.get("swapPol").toString();
						swapPod = hmRowMap.get("swapPod").toString();
						swapSlot = hmRowMap.get("swapSlot").toString();
						swapBlno = hmRowMap.get("swapBlno").toString();

						swapVolume = Integer.valueOf(hmRowMap.get("swapVolume").toString());
						swapActual = Integer.valueOf(hmRowMap.get("swapTotal").toString());
						swapD20 = Integer.valueOf(hmRowMap.get("swapD20").toString());
						swapD40 = Integer.valueOf(hmRowMap.get("swapD40").toString());
						swapM20 = Integer.valueOf(hmRowMap.get("swapM20").toString());
						swapM40 = Integer.valueOf(hmRowMap.get("swapM40").toString());
						swapTotal = Integer.valueOf(hmRowMap.get("swapTotal").toString());
						swapDifference = Integer.valueOf(hmRowMap.get("swapDifference").toString());
						swapLaden = Integer.valueOf(hmRowMap.get("swapLaden").toString());
						swapEmpty = Integer.valueOf(hmRowMap.get("swapEmpty").toString());

						swapAmt = Float.valueOf(hmRowMap.get("swapAmt").toString());
						swapWeight = Float.valueOf(hmRowMap.get("swapWeight").toString());
						swapActualWeight = Float.valueOf(hmRowMap.get("swapActualWeight").toString());
						swapDiffWeight = Float.valueOf(hmRowMap.get("swapDiffWeight").toString());
						swapEmptyRate = Float.valueOf(hmRowMap.get("swapEmptyRate").toString());
						swapLadenRate = Float.valueOf(hmRowMap.get("swapLadenRate").toString());
						swapLocalAmt = Float.valueOf(hmRowMap.get("swapLocalAmt").toString());
						itype = 1;

						jdbcTemplate = new JdbcTemplate(dataSource);

						if (!"".equalsIgnoreCase(swapDtlCode) && swapDtlCode != null) {
							iswap = jdbcTemplate.update(JVSwapAccountingQueryUtil.UPDATE_SWAP_DTL,
									new Object[] { swapCode, swapVoyage, swapPol, swapPod, swapSlot, swapBlno, swapVolume, swapWeight, swapD20,
											swapD40, swapM20, swapM40, swapTotal, swapActualWeight, swapDiffWeight, swapDifference, swapLaden,
											swapEmpty, swapAmt, swapLocalAmt, itype, swapDtlCode });
							updateSwapRateDtl(swapDtlCode, itype, swapLadenRate, swapEmptyRate);
						} else {
							swapDtlCode = generateSwapDtlCode();
							iswap = jdbcTemplate.update(JVSwapAccountingQueryUtil.SAVE_SWAP_DTL, new Object[] { swapDtlCode, swapCode, swapVoyage,
									swapPol, swapPod, swapSlot, swapBlno, swapVolume, swapWeight, swapD20, swapD40, swapM20, swapM40, swapTotal,
									swapActualWeight, swapDiffWeight, swapDifference, swapLaden, swapEmpty, swapAmt, swapLocalAmt, itype });
							saveSwapRateDtl(swapDtlCode, itype, swapLadenRate, swapEmptyRate);
						}

					}

					/* Ssf Account Details........................ */

					if (!"".equalsIgnoreCase(hmRowMap.get("ssfVolume").toString()) && !"".equalsIgnoreCase(hmRowMap.get("ssfTotal").toString())) {

						if (hmRowMap.get("ssfDtlCode") != null)
							ssfDtlCode = hmRowMap.get("ssfDtlCode").toString();
						else
							ssfDtlCode = "";

						if (!hmRowMap.get("ssfVoyage").toString().isEmpty() && !"".equalsIgnoreCase(hmRowMap.get("ssfVoyage").toString()))
							ssfVoyage = hmRowMap.get("ssfVoyage").toString();
						else
							ssfVoyage = swapAccountingBean.getVoyageCode();

						ssfPol = hmRowMap.get("ssfPol").toString();
						ssfPod = hmRowMap.get("ssfPod").toString();
						ssfSlot = hmRowMap.get("ssfSlot").toString();
						ssfBlno = hmRowMap.get("ssfBlno").toString();

						ssfVolume = Integer.valueOf(hmRowMap.get("ssfVolume").toString());
						ssfActual = Integer.valueOf(hmRowMap.get("swapTotal").toString());
						ssfD20 = Integer.valueOf(hmRowMap.get("ssfD20").toString());
						ssfD40 = Integer.valueOf(hmRowMap.get("ssfD40").toString());
						ssfM20 = Integer.valueOf(hmRowMap.get("ssfM20").toString());
						ssfM40 = Integer.valueOf(hmRowMap.get("ssfM40").toString());
						ssfTotal = Integer.valueOf(hmRowMap.get("ssfTotal").toString());
						ssfDifference = Integer.valueOf(hmRowMap.get("ssfDifference").toString());
						ssfLaden = Integer.valueOf(hmRowMap.get("ssfLaden").toString());
						ssfEmpty = Integer.valueOf(hmRowMap.get("ssfEmpty").toString());

						ssfAmt = Float.valueOf(hmRowMap.get("ssfAmt").toString());
						ssfWeight = Float.valueOf(hmRowMap.get("ssfWeight").toString());
						ssfActualWeight = Float.valueOf(hmRowMap.get("ssfActualWeight").toString());
						ssfDiffWeight = Float.valueOf(hmRowMap.get("ssfDiffWeight").toString());
						ssfEmptyRate = Float.valueOf(hmRowMap.get("ssfEmptyRate").toString());
						ssfLadenRate = Float.valueOf(hmRowMap.get("ssfLadenRate").toString());
						ssfLocalAmt = Float.valueOf(hmRowMap.get("ssfLocalAmt").toString());
						itype = 2;

						if (!"".equalsIgnoreCase(ssfDtlCode) && ssfDtlCode != null) {
							iswap = jdbcTemplate.update(JVSwapAccountingQueryUtil.UPDATE_SWAP_DTL, new Object[] { swapCode, ssfVoyage, ssfPol,
									ssfPod, ssfSlot, ssfBlno, ssfVolume, ssfWeight, ssfD20, ssfD40, ssfM20, ssfM40, ssfTotal, ssfActualWeight,
									ssfDiffWeight, ssfDifference, ssfLaden, ssfEmpty, ssfAmt, ssfLocalAmt, itype, ssfDtlCode });
							updateSwapRateDtl(ssfDtlCode, itype, ssfLadenRate, ssfEmptyRate);
						} else {
							ssfDtlCode = generateSwapDtlCode();
							issf = jdbcTemplate.update(JVSwapAccountingQueryUtil.SAVE_SWAP_DTL, new Object[] { ssfDtlCode, swapCode, ssfVoyage,
									ssfPol, ssfPod, ssfSlot, ssfBlno, ssfVolume, ssfWeight, ssfD20, ssfD40, ssfM20, ssfM40, ssfTotal,
									ssfActualWeight, ssfDiffWeight, ssfDifference, ssfLaden, ssfEmpty, ssfAmt, ssfLocalAmt, itype });
							saveSwapRateDtl(ssfDtlCode, itype, ssfLadenRate, ssfEmptyRate);
						}
					}
				}
				if (issf > 0 || iswap > 0)
					status = true;

			}
		} catch (Exception e) {
			//LOGGER.error("Error in Save Swap", e);
		}
		return status;
	}

	@Override
	public void delete(String swapNo) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<JVSwapAccountingBean> bean = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			bean = jdbcTemplate.query(JVSwapAccountingQueryUtil.GET_rate_delete, new BeanPropertyRowMapper<>(
					JVSwapAccountingBean.class), swapNo);
			
			for (JVSwapAccountingBean obj : bean) {
				String code = obj.getCode();
				jdbcTemplate.update(JVSwapAccountingQueryUtil.delete_from_rate,new Object[] { code });
			}
			
			jdbcTemplate.update(JVSwapAccountingQueryUtil.delete_from_dtl,new Object[] { swapNo });
			
			jdbcTemplate.update(JVSwapAccountingQueryUtil.delete_from_hdr,new Object[] { swapNo });
			
		}catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
}
