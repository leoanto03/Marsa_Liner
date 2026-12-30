package com.feedertech.operations.vesselreport.dischargeSummary;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummarySlotBean;
import com.feedertech.operations.loading.slotMessage.SlotMessageFileUploadBean;
import com.feedertech.operations.loading.slotMessage.SlotMessageQueryUtil;

@Repository
public class DischargeSummaryDAOImpl implements DischargeSummaryDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(DischargeSummaryDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Override
	public List<LoadingSummaryBean> getViewLoadingSummaryDetails(String voyage, String polName, int polSequence, String podName, int podSequence,
			String slotAc, String stack) {
		List<LoadingSummaryBean> alResultLoadingSummary = new ArrayList<LoadingSummaryBean>();
		String finalQuery = "";

		try {
			finalQuery = finalViewQuery(voyage, polName, podName, polSequence, podSequence, slotAc, stack);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(finalQuery);
			if (rows.size() != 0) {
				alResultLoadingSummary = valuesToLoad(rows);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return alResultLoadingSummary;
	}

	private List<LoadingSummaryBean> valuesToLoad(List<Map<String, Object>> rows) {
		List<LoadingSummaryBean> alResultLoadingSummary = new ArrayList<LoadingSummaryBean>();
		LoadingSummaryBean objLoadingSummaryBean = null;
		if (rows.size() != 0) {
			for (Map<String, Object> row : rows) {
				objLoadingSummaryBean = new LoadingSummaryBean();
				objLoadingSummaryBean.setDefaultcheckBoxId(true);
				objLoadingSummaryBean.setBlNo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("BL_NO"))));
				objLoadingSummaryBean.setVoyage(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("voyage_id"))));
				objLoadingSummaryBean.setLoadingId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("LOADING_ID"))));
				objLoadingSummaryBean.setLoadingDate(CommonExcelUtils.getCurrentDateToString((Timestamp) row.get("LOADING_DT")));
				objLoadingSummaryBean.setBookDetailId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("BOOK_DTL_ID"))));
				objLoadingSummaryBean.setSailingDate(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SAILING_DT"))));
				objLoadingSummaryBean.setMlo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("MLO"))));
				objLoadingSummaryBean.setMloName(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("MLO_SHORT_NAME"))));
				objLoadingSummaryBean.setSlotId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SLOT_CODE"))));
				objLoadingSummaryBean.setSlotName(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SLOT_NAME"))));

				String poldtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POL")));
				String polseq = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("PORT_SEQUENCE")));
				String poddtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD")));
				polseq = polseq.replaceAll("\\s", "");
				objLoadingSummaryBean.setPol(poldtl);
				objLoadingSummaryBean.setPod(poddtl);
				objLoadingSummaryBean.setPortSequence(polseq);
				objLoadingSummaryBean.setPodSequence(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD_SEQ"))));
				objLoadingSummaryBean.setFpod(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("FPOD"))));
				if (objLoadingSummaryBean.getPod().equalsIgnoreCase(objLoadingSummaryBean.getFpod())) {
					objLoadingSummaryBean.setFpod("-");
				}

				objLoadingSummaryBean.setM20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M20"))));
				objLoadingSummaryBean.setM40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M40"))));
				objLoadingSummaryBean.setM45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M45"))));
				objLoadingSummaryBean.setD20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D20"))));
				objLoadingSummaryBean.setD40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D40"))));
				objLoadingSummaryBean.setD45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D45"))));
				objLoadingSummaryBean.setR20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("R20"))));
				objLoadingSummaryBean.setR40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("R40"))));
				objLoadingSummaryBean.setOOG20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG20"))));
				objLoadingSummaryBean.setOOG40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG40"))));
				objLoadingSummaryBean.setrI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RI20"))));
				objLoadingSummaryBean.setrI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RI40"))));
				objLoadingSummaryBean.setmH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MH40"))));
				objLoadingSummaryBean.setDH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DH40"))));
				objLoadingSummaryBean.setrH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RH40"))));
				objLoadingSummaryBean.setdI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DI20"))));
				objLoadingSummaryBean.setdI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DI40"))));
				objLoadingSummaryBean.setmI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MI20"))));
				objLoadingSummaryBean.setmI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MI40"))));
				objLoadingSummaryBean.setFlexi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("FLEXI_20"))));
				objLoadingSummaryBean.setIm20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IMCO_20"))));
				objLoadingSummaryBean.setFlexi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("FLEXI_40"))));
				objLoadingSummaryBean.setIm40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IMCO_40"))));
				objLoadingSummaryBean.setOogslotLoss(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG_SLOT_LOSS"))));
				objLoadingSummaryBean.setTotalTues(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("NO_OF_TEUS"))));
				objLoadingSummaryBean.setWeight(CommonExcelUtils.convertStringToDouble((String.valueOf(row.get("TOTAL_WEIGHT")))));
				objLoadingSummaryBean.setREMARKS(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("REMARKS"))));
				objLoadingSummaryBean.setWoNumber(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("WO_NO"))));
				objLoadingSummaryBean.setImCharge(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("INCHARGE"))));
				objLoadingSummaryBean.setStack(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("STACK_TYPE"))));
				objLoadingSummaryBean.setInvoiceTo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("INVOICE_TO"))));
				objLoadingSummaryBean.setShipment(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SHIPMENT"))));
				objLoadingSummaryBean.setApprovedBy(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("APPROVED_BY"))));
				objLoadingSummaryBean.setApprovedDt(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("apprvdDate"))));
				objLoadingSummaryBean.setFlag(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("flag"))));
				objLoadingSummaryBean.setShipper(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SHIPPER_ID"))));
				objLoadingSummaryBean.setTotal20(Integer.parseInt(String.valueOf(row.get("TOTAL20"))));
				objLoadingSummaryBean.setTotal40(Integer.parseInt(String.valueOf(row.get("TOTAL40"))));
				objLoadingSummaryBean.setSubSlotId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SUBSLOT"))));
				objLoadingSummaryBean.setSubSlot(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SUBSLOT_name"))));
				objLoadingSummaryBean.setTotalMoves(calculateTotalValues("Total Moves", objLoadingSummaryBean));
				objLoadingSummaryBean.setTotalEmpty(calculateTotalValues("Total Empty", objLoadingSummaryBean));
				objLoadingSummaryBean.setTotalRefer(calculateTotalValues("Total Refer", objLoadingSummaryBean));
				objLoadingSummaryBean.setTotaloogSlot(calculateTotalValues("Total OogSlot", objLoadingSummaryBean));
				objLoadingSummaryBean.setTotalEmptyMoves(calculateTotalValues("Total Empty Moves", objLoadingSummaryBean));
				objLoadingSummaryBean.setTotalLadenMoves(calculateTotalValues("Total Latent Moves", objLoadingSummaryBean));
				objLoadingSummaryBean.setSpecial(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("special"))));
				objLoadingSummaryBean.setBillingTerms(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("BILLING_TERMS"))));
				alResultLoadingSummary.add(objLoadingSummaryBean);
			}
		}
		return alResultLoadingSummary;

	}

	private String finalViewQuery(String voyage, String polName, String podName, int polSequence, int podsequence, String slotAc, String stack) {
		String viewQuery;
		String whereCond = "";
		whereCond = "lo.voyage_id = '" + voyage + "'";

		if (!("").equals(polName)) {
			whereCond = whereCond + " and lo.pol = '" + polName + "' and btrim(lo.PORT_SEQUENCE) = '" + polSequence + "'";
		}

		if (!("").equals(podName)) {
			whereCond = whereCond + " and lo.pod ='" + podName + "'";
		}

		if (0 != podsequence) {
			whereCond = whereCond + " and lo.POD_SEQ ='" + podsequence + "'";
		}

		if (!("").equals(slotAc)) {
			whereCond = whereCond + " and lo.SLOT_CODE ='" + slotAc + "'";
		}
		if (!("").equals(stack)) {
			whereCond = whereCond + " and lo.STACK_TYPE ='" + stack + "'";
		}

		viewQuery = "select bl.BL_NO,lo.voyage_id,lo.LOADING_ID,lo.BOOK_DTL_ID,to_Char(lo.sailing_dt,'dd/MM/yyyy hh24:mi') as SAILING_DT,lo.MLO,get_company(lo.mlo) as mlo_short_name,lo.POL,trim(lo.PORT_SEQUENCE) as PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45,lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20	,lo.RI40	,lo.MH40	,lo.DH40	,lo.RH40	,lo.DI20	,lo.DI40	,lo.MI20	,lo.MI40	,lo.FLEXI_20,lo.FLEXI_40	,lo.NO_OF_TEUS	,lo.TOTAL_WEIGHT	,lo.OOG_SLOT_LOSS	,lo.REMARKS	,lo.WO_NO	,lo.IMCO_20,lo.IMCO_40	,lo.STACK_type	,lo.INCHARGE	,lo.INVOICE_TO	,lo.SHIPMENT	,lo.SHIPPER_id	,lo.BL_GENERATED	,lo.EXVOYAGE	,lo.SLOT_CODE,get_company(lo.SLOT_CODE) as slot_name ,lo.LOADING_DT,lo.flag,(COALESCE(lo.M20, 0) + COALESCE(lo.D20, 0) + COALESCE(lo.R20,0) + COALESCE(lo.OOG20,0) + COALESCE(lo.RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0)) as total20 , (COALESCE(lo.M40, 0) +  COALESCE(lo.M45, 0) + COALESCE(lo.D40, 0) + COALESCE(lo.D45, 0) + COALESCE(lo.R40,0) + COALESCE(lo.OOG40,0) + COALESCE(lo.RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0))  AS TOTAL40,to_char(lo.approved_dt,'dd/MM/yyyy hh24:mi') as apprvdDate,lo.SUBSLOT,get_company(lo.SUBSLOT) as SUBSLOT_name,lo.Total_Moves,lo.special,lo.EXVOYAGE ,(select port_iso_code from port_master where port_code=lo.pol) polIsoCode,	(select port_iso_code from port_master where port_code=lo.pod) podIsoCode ,	case when lo.pod = lo.fpod then '' else (select port_iso_code from port_master where port_code=lo.fpod) end as  fpodIsoCode,lo.BILLING_TERMS from loading_summary lo LEFT JOIN BILL_OF_LADING_HDR bl on bl.loading_no=lo.LOADING_ID where "
				+ whereCond + "AND lo.approved_by is not null AND lo.approved_dt is not null  order by lo.PORT_SEQUENCE,lo.pol,lo.pod,lo.mlo";

		return viewQuery;
	}

	@Override
	public List<LoadingSummaryBean> getSlotHeaderList(String voyage, String polName, int polSequence, String podName, int podsequence, String slotAc,
			String stack) {
		ArrayList<LoadingSummaryBean> alResult = new ArrayList<LoadingSummaryBean>();
		String viewQuery = "";
		String whereCond = "";
		LoadingSummaryBean objLoadingSummaryBean = null;
		try {
			

			whereCond = "lo.voyage_id = '" + voyage + "'";

			if (!("").equals(polName)) {
				whereCond = whereCond + " and lo.pol = '" + polName + "' and btrim(lo.PORT_SEQUENCE) = '" + polSequence + "'";
			}

			if (!("").equals(podName)) {
				whereCond = whereCond + " and lo.pod ='" + podName + "'";
			}
			if (0 != podsequence) {
				whereCond = whereCond + " and lo.POD_SEQ ='" + podsequence + "'";
			}

			if (!("").equals(slotAc)) {
				whereCond = whereCond + " and lo.SLOT_CODE ='" + slotAc + "'";
			}
			if (!("").equals(stack)) {
				whereCond = whereCond + " and lo.STACK_TYPE ='" + stack + "'";
			}
			viewQuery = "select distinct SLOT_CODE, get_company(SLOT_CODE) as slot_name  from loading_summary lo  where " + whereCond
					+ "AND lo.approved_by is not null AND lo.approved_dt is not null order by slot_name";
			List<Map<String, Object>> rowsToIterate = jdbcTemplate.queryForList(viewQuery);
			if (rowsToIterate.size() > 0) {
				for (Map<String, Object> rows : rowsToIterate) {
					objLoadingSummaryBean = new LoadingSummaryBean();
					objLoadingSummaryBean.setSlotId(rows.get("SLOT_CODE").toString());
					objLoadingSummaryBean.setSlotName(rows.get("slot_name").toString());
					objLoadingSummaryBean.setColumn20("20'S");
					objLoadingSummaryBean.setColumn40("40'S");
					objLoadingSummaryBean.setColumntotal("Total Teus");
					objLoadingSummaryBean.setColumnWeight("Weight");
					objLoadingSummaryBean.setColumnSlotLoss("Slot Loss");
					alResult.add(objLoadingSummaryBean);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return alResult;
	}

	@Override
	public List<LoadingSummarySlotBean> getViewSlotwithPortList(String voyage, String polName, int polSequence, String podName, int podsequence,
			String slotAc, String stack) {
		ArrayList<LoadingSummarySlotBean> alResultslotport = new ArrayList<LoadingSummarySlotBean>();
		String viewQuery = "";
		String whereCond = "";
		LoadingSummarySlotBean objLoadingSummarySlotBean = null;
		try {
			whereCond = "voyage_id = '" + voyage + "'";

			if (!("").equals(polName)) {
				whereCond = whereCond + " and pol = '" + polName + "' and btrim(PORT_SEQUENCE) = '" + polSequence + "'";
			}

			if (!("").equals(podName)) {
				whereCond = whereCond + " and pod ='" + podName + "'";
			}
			if (0 != podsequence) {
				whereCond = whereCond + " and POD_SEQ ='" + podsequence + "'";
			}

			if (!("").equals(slotAc)) {
				whereCond = whereCond + " and SLOT_CODE ='" + slotAc + "'";
			}

			if (!("").equals(stack)) {
				whereCond = whereCond + " and STACK_TYPE ='" + stack + "'";
			}

			viewQuery = "select pol,pod,PORT_SEQUENCE,sum(total20) as finaltotal20,sum(total40) as finaltotal40,sum(weight) as finalweight,sum(totaltues) as finaltotal,sum(oogslotLoss) As finalSlotLoss from ( select pol,pod,PORT_SEQUENCE, SLOT_CODE,sum(total20) AS total20 ,sum(total40) as total40,sum(TOTAL_WEIGHT) as weight ,sum(NO_OF_TEUS) as totaltues,sum(OOG_SLOT_LOSS) AS oogslotLoss from ( select pol,pod,PORT_SEQUENCE, SLOT_CODE, (COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20,0) + COALESCE(OOG20,0) + COALESCE(RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0)) as total20,(COALESCE(M40, 0)+  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40,0) + COALESCE(OOG40,0) + COALESCE(RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0)) as total40,TOTAL_WEIGHT,NO_OF_TEUS,OOG_SLOT_LOSS from loading_summary where "
					+ whereCond
					+ " AND approved_by is not null AND approved_dt is not null )temp  group by SLOT_CODE,pol,pod,PORT_SEQUENCE )temp1 group by pol,pod,PORT_SEQUENCE order by PORT_SEQUENCE,pod";
			List<Map<String, Object>> rowsToIterate = jdbcTemplate.queryForList(viewQuery);
			if (rowsToIterate.size() > 0) {
				for (Map<String, Object> rows : rowsToIterate) {
					objLoadingSummarySlotBean = new LoadingSummarySlotBean();
					objLoadingSummarySlotBean.setPol(rows.get("pol").toString());
					objLoadingSummarySlotBean.setPod(rows.get("pod").toString());
					objLoadingSummarySlotBean.setPolSeq(String.valueOf(rows.get("PORT_SEQUENCE")));
					objLoadingSummarySlotBean.setFinaltotal20(Integer.parseInt(String.valueOf(rows.get("finaltotal20"))));
					objLoadingSummarySlotBean.setFinaltota40(Integer.parseInt(String.valueOf(rows.get("finaltotal40"))));
					objLoadingSummarySlotBean.setFinaltotalweight(Double.parseDouble(String.valueOf(rows.get("finalweight"))));
					objLoadingSummarySlotBean.setFinaltotaltues(Integer.parseInt(String.valueOf(rows.get("finaltotal"))));
					objLoadingSummarySlotBean.setFinalTotalSlotLoss(Integer.parseInt(String.valueOf(rows.get("finalSlotLoss"))));
					alResultslotport.add(objLoadingSummarySlotBean);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return alResultslotport;
	}

	@Override
	public List<LoadingSummarySlotBean> getSlotBasedTotalList(String voyage, String polName, int polSequence, String podName, int podsequence,
			String slotAc, String stack) {
		ArrayList<LoadingSummarySlotBean> alResult = new ArrayList<LoadingSummarySlotBean>();
		String viewQuery = "", whereCond = "";
		LoadingSummarySlotBean objLoadingSummarySlotBean = null;
		try {
			whereCond = "voyage_id = '" + voyage + "'";

			if (!("").equals(polName)) {
				whereCond = whereCond + " and pol = '" + polName + "' and PORT_SEQUENCE = '" + polSequence + "'";
			}

			if (!("").equals(podName)) {
				whereCond = whereCond + " and pod ='" + podName + "'";
			}
			if (0 != podsequence) {
				whereCond = whereCond + " and POD_SEQ ='" + podsequence + "'";
			}

			if (!("").equals(slotAc)) {
				whereCond = whereCond + " and SLOT_CODE ='" + slotAc + "'";
			}
			if (!("").equals(stack)) {
				whereCond = whereCond + " and STACK_TYPE ='" + stack + "'";
			}

			viewQuery = "select pol,pod,PORT_SEQUENCE, SLOT_CODE, get_company(SLOT_CODE) as slot_name,sum(total20) AS total20 ,sum(total40) as total40,sum(TOTAL_WEIGHT) as weight ,sum(NO_OF_TEUS) as totaltues,sum(OOG_SLOT_LOSS) AS oogslotLoss from (select pol,pod,PORT_SEQUENCE, SLOT_CODE, (COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20,0) + COALESCE(OOG20,0) + COALESCE(RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0)) as total20,(COALESCE(M40, 0)+  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40,0) + COALESCE(OOG40,0) + COALESCE(RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0)) as total40,TOTAL_WEIGHT,NO_OF_TEUS,OOG_SLOT_LOSS from loading_summary where "
					+ whereCond
					+ " AND approved_by is not null AND approved_dt is not null)temp group by SLOT_CODE,pol,pod,PORT_SEQUENCE order by PORT_SEQUENCE,pod";
			List<Map<String, Object>> rowsToIterate = jdbcTemplate.queryForList(viewQuery);
			if (rowsToIterate.size() > 0) {
				for (Map<String, Object> rows : rowsToIterate) {
					objLoadingSummarySlotBean = new LoadingSummarySlotBean();
					objLoadingSummarySlotBean.setSlotid(rows.get("SLOT_CODE").toString());
					objLoadingSummarySlotBean.setSlotName(rows.get("slot_name").toString());
					objLoadingSummarySlotBean.setPol(rows.get("pol").toString());
					objLoadingSummarySlotBean.setPod(rows.get("pod").toString());
					objLoadingSummarySlotBean.setPolSeq(String.valueOf(rows.get("PORT_SEQUENCE")));
					objLoadingSummarySlotBean.setTotal20(Integer.parseInt(String.valueOf(rows.get("total20"))));
					objLoadingSummarySlotBean.setTota40(Integer.parseInt(String.valueOf(rows.get("total40"))));
					objLoadingSummarySlotBean.setTotalweight(Double.parseDouble(String.valueOf(rows.get("weight"))));
					objLoadingSummarySlotBean.setTotaltues(Integer.parseInt(String.valueOf(rows.get("totaltues"))));
					objLoadingSummarySlotBean.setTotalSlotLoss(Integer.parseInt(String.valueOf(rows.get("oogslotLoss"))));
					alResult.add(objLoadingSummarySlotBean);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return alResult;
	}

	@Override
	public DischargeSummaryBean fetchingActivityService(String voyage) {
		DischargeSummaryBean objbean = null;
		try {
			objbean = jdbcTemplate.queryForObject(DischargeSummaryQueryUtil.activityservice, new Object[] { voyage },
					new BeanPropertyRowMapper<DischargeSummaryBean>(DischargeSummaryBean.class));
			objbean.setVoyage(voyage);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objbean;
	}

	public double calculateTotalValues(String methdName, LoadingSummaryBean objLoadingSummaryBean) {

		double value = 0;
		try {
			switch (methdName) {
			case "Total Empty":
				value = objLoadingSummaryBean.getM20() + objLoadingSummaryBean.getM40() + objLoadingSummaryBean.getM45();
				break;
			case "Total Refer":
				value = objLoadingSummaryBean.getrI20() + objLoadingSummaryBean.getrI40() + objLoadingSummaryBean.getR20()
						+ objLoadingSummaryBean.getR40();
				break;
			case "Total OogSlot":
				value = objLoadingSummaryBean.getOogslotLoss();
				break;
			case "Total Empty Moves":
				value = objLoadingSummaryBean.getM20() + objLoadingSummaryBean.getM40() + objLoadingSummaryBean.getM45();
				break;
			case "Total Latent Moves":
				value = (objLoadingSummaryBean.getD20() + objLoadingSummaryBean.getD40() + objLoadingSummaryBean.getD45()
						+ objLoadingSummaryBean.getR20() + objLoadingSummaryBean.getR40() + objLoadingSummaryBean.getOOG20()
						+ objLoadingSummaryBean.getOOG40() + objLoadingSummaryBean.getrI20() + objLoadingSummaryBean.getrI40()
						+ objLoadingSummaryBean.getFlexi20() + objLoadingSummaryBean.getFlexi40() + objLoadingSummaryBean.getIm20() + objLoadingSummaryBean
						.getIm40());
				break;
			case "Total Moves":
				value = (objLoadingSummaryBean.getD20() + objLoadingSummaryBean.getD40() + objLoadingSummaryBean.getD45()
						+ objLoadingSummaryBean.getR20() + objLoadingSummaryBean.getR40() + objLoadingSummaryBean.getOOG20()
						+ objLoadingSummaryBean.getOOG40() + objLoadingSummaryBean.getrI20() + objLoadingSummaryBean.getrI40()
						+ objLoadingSummaryBean.getFlexi20() + objLoadingSummaryBean.getFlexi40() + objLoadingSummaryBean.getIm20()
						+ objLoadingSummaryBean.getIm40() + objLoadingSummaryBean.getM20() + objLoadingSummaryBean.getM40() + objLoadingSummaryBean
						.getM45());
				break;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return value;
	}

	@Override
	public DischargeSummaryResultBean insertConfrimTotDetails(DischargeSummaryBean objBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		DischargeSummaryResultBean objResultBean = new DischargeSummaryResultBean();
		int count = 0, val = 0;
		try {
			String podList[] = objBean.getPod().split("-");
			int podSeq = Integer.parseInt(podList[0]);
			String pod = podList[1];

			count = jdbcTemplate.queryForInt(DischargeSummaryQueryUtil.checkavailable, new Object[] { objBean.getVoyage(), pod, podSeq });
			if (count == 0) {
				String autogenerateId = jdbcTemplate.queryForObject(DischargeSummaryQueryUtil.autoGenerateId, String.class);
				val = sinsertDischargeSummary(userDetails.getUserId(), autogenerateId, "CONFIRM", pod, podSeq, objBean);
				if (val > 0) {
					objResultBean.setSuccess(true);
				} else {
					objResultBean.setSuccess(false);
					objResultBean.setErrors("Error Not Saved");
				}

			} else {
				objResultBean.setSuccess(false);
				objResultBean.setErrors("TotalTeus and No of Containers were already available!");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}

	private int sinsertDischargeSummary(String userId, String autogenerateId, String message, String pod, int podseq, DischargeSummaryBean objBean) {
		int val = 0;
		int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.INTEGER,
				Types.INTEGER, Types.INTEGER, Types.VARCHAR, Types.VARCHAR };
		Object[] params = new Object[] { autogenerateId, objBean.getVesselId(), objBean.getVoyage(), pod, podseq, objBean.getTotTeus(),
				objBean.getTotTeus(), objBean.getTotContainers(), objBean.getTotContainers(), message, userId };

		val = jdbcTemplate.update(DischargeSummaryQueryUtil.SAveDETAILS, params, types);

		return val;
	}

	@SuppressWarnings("deprecation")
	@Override
	public DischargeSummaryResultBean checkDetailexist(DischargeSummaryDTO objDischargeSummaryDTO) {
		DischargeSummaryResultBean objresBean = new DischargeSummaryResultBean();
		int count = 0;
		try {
			String podList[] = objDischargeSummaryDTO.getPod().split("-");
			int podSeq = Integer.parseInt(podList[0]);
			String pod = podList[1];

			count = jdbcTemplate.queryForInt(DischargeSummaryQueryUtil.checkavailable,	new Object[] { objDischargeSummaryDTO.getVoyage(), pod, podSeq });
			if (count == 0) {
				objresBean.setSuccess(true);
			} else {
				String code = jdbcTemplate.queryForObject(DischargeSummaryQueryUtil.GETSTATUS, new Object[] { objDischargeSummaryDTO.getVoyage(),
						pod, podSeq }, String.class);
				if (code.equalsIgnoreCase("REJECT")) {
					objresBean.setCode("R");
				} else {
					objresBean.setCode("C");
				}
				objresBean.setSuccess(false);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objresBean;

	}

	@Transactional
	@Override
	public String uploadFile(ArrayList<SlotMessageFileUploadBean> slotList, SlotMessageFileUploadBean objFileUploadBean, String vessel,
			String voyage, String pod) throws Exception {

		int value = 0, detailValue = 0;
		String getSlotMessageAutoIncrement = "", getSlotMessageDetailAutoIncrement = "";
		String createdBy = "";
		String msg = "";
		String mloCode = "";
		String slotCode = "", subSlotCode;
		try {
			String podList[] = pod.split("-");
			int podSeq = Integer.parseInt(podList[0]);
			String podNam = podList[1];
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			createdBy = userDetails.getUserId();
			DischargeSummaryBean objBean = new DischargeSummaryBean();
			objBean.setVesselId(vessel);
			objBean.setVoyage(voyage);

			String autogenerateId = jdbcTemplate.queryForObject(DischargeSummaryQueryUtil.autoGenerateId, String.class);
			int val = sinsertDischargeSummary(createdBy, autogenerateId, "REJECT", podNam, podSeq, objBean);

			if (val > 0) {
				getSlotMessageAutoIncrement = jdbcTemplate.queryForObject(DischargeSummaryQueryUtil.sGetAutoGenerateNumber, String.class);

				Date date = new Date();
				java.sql.Timestamp timeStampDate = new Timestamp(date.getTime());

				Date date1 = new Date();
				java.sql.Timestamp createdDate = new Timestamp(date1.getTime());

				int[] types = new int[] { Types.VARCHAR, Types.DATE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.DATE, Types.VARCHAR,
						Types.DATE, Types.VARCHAR };
				Object[] params = new Object[] { getSlotMessageAutoIncrement, timeStampDate, objFileUploadBean.getVessel(),
						objFileUploadBean.getVoyage(), objFileUploadBean.getPort(), timeStampDate, createdBy, createdDate, autogenerateId };

				detailValue = jdbcTemplate.update(DischargeSummaryQueryUtil.sInsertSlotMessage, params, types);
				for (int index = 0; index < slotList.size(); index++) {
					mloCode = "";
					slotCode = "";
					subSlotCode = "";
					if (detailValue != 0) {
						getSlotMessageDetailAutoIncrement = jdbcTemplate.queryForObject(DischargeSummaryQueryUtil.sGetAutoGenerateDetailNumber,
								String.class);

						System.out.println(getSlotMessageAutoIncrement + " / " + getSlotMessageDetailAutoIncrement);
						String mlocode1 = getMloIsoMapping(slotList.get(index).getMlo(), slotList.get(index).getPol(), slotList.get(index).getSlot());
						
						if (slotList.get(index).getSlot() != null && !slotList.get(index).getSlot().trim().isEmpty()) {
							slotCode = jdbcTemplate.queryForObject(SlotMessageQueryUtil.GET_MLO_CODE, new Object[] { slotList.get(index).getSlot()
									.trim() }, String.class);
						}
						if (slotList.get(index).getSubSlot() != null && !slotList.get(index).getSubSlot().trim().isEmpty()) {
							subSlotCode = jdbcTemplate.queryForObject(SlotMessageQueryUtil.GET_MLO_CODE, new Object[] { slotList.get(index)
									.getSubSlot().trim() }, String.class);
						}
						System.out.println("mlocode::" + mloCode);
						System.out.println("slot" + slotCode);
						System.out.println("subSlotCode" + subSlotCode);

						Object[] params1 = new Object[] { getSlotMessageDetailAutoIncrement, getSlotMessageAutoIncrement, mlocode1,
								slotList.get(index).getContainerNo(), Integer.valueOf(slotList.get(index).getSize()),
								slotList.get(index).getStowage(), slotList.get(index).getWeight(), slotList.get(index).getPol(),
								slotList.get(index).getPod(), slotList.get(index).getFpod(), slotList.get(index).getContainerType(),
								slotList.get(index).getClas(), slotList.get(index).getSetting(), slotList.get(index).getSlotloss(),
								slotList.get(index).getRemarks(), slotList.get(index).getPolSeqNo(), slotList.get(index).getStack(), slotCode,
								slotList.get(index).getMlo(), subSlotCode };

						value = jdbcTemplate.update(DischargeSummaryQueryUtil.sInsertSlotMessageDetails, params1);
					}

				}

				if (value != 0) {
					msg = slotList.size() + " Rows uploaded successfully!";
				} else {
					msg = "File Upload Failed!";
				}
			}

		} catch (Exception e) {
			msg = e.getMessage();
			e.printStackTrace();
		}

		return msg;

	}

	private String getMloIsoMapping(String mloshortname, String pol, String slot) throws SQLException {
		String mlo_code = null;
		String mlo = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(SlotMessageQueryUtil.getmlobabli, new Object[] { mloshortname, pol, slot });
		for (Map row : rows) {
			mlo_code = String.valueOf(row.get("mlo_code"));
		}
		if (rows.size() == 0) {
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(SlotMessageQueryUtil.getMlocode, new Object[] { mloshortname });
			for (Map row1 : rows1) {
				mlo_code = String.valueOf(row1.get("mlo_code"));
			}
		}
		return mlo_code;
	}
}
