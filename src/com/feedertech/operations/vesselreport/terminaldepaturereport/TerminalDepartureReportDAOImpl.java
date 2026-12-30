package com.feedertech.operations.vesselreport.terminaldepaturereport;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.operations.loading.finalloadingsummary.FinalLoadingSummaryDAOImpl;
import com.feedertech.operations.loading.finalloadingsummary.LoadingSummaryContainerBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummarySlotBean;

@Repository
public class TerminalDepartureReportDAOImpl implements TerminalDepartureReportDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(FinalLoadingSummaryDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Override
	public List<LoadingSummaryContainerBean> getViewLoadingSummaryDetails(String vessel, String voyage, String polName, int polSequence,
			String podName) {
		List<LoadingSummaryContainerBean> alResultLoadingSummary = new ArrayList<LoadingSummaryContainerBean>();
		String finalQuery = "";
		try {
			finalQuery = finalViewQuery(voyage, polName, podName, polSequence);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(finalQuery);
			alResultLoadingSummary = valuesToLoad(rows, vessel);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return alResultLoadingSummary;
	}

	private List<LoadingSummaryContainerBean> valuesToLoad(List<Map<String, Object>> rows, String vessel) {
		List<LoadingSummaryContainerBean> alResultLoadingSummary = new ArrayList<LoadingSummaryContainerBean>();
		LoadingSummaryContainerBean objLoadingSummaryBean = null;
		if (rows.size() != 0) {
			for (Map<String, Object> row : rows) {
				objLoadingSummaryBean = new LoadingSummaryContainerBean();
				objLoadingSummaryBean.setDefaultcheckBoxId(false);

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
				objLoadingSummaryBean.setM20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("M20")))));
				objLoadingSummaryBean.setM40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("M40")))));
				objLoadingSummaryBean.setM45(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("M45")))));
				objLoadingSummaryBean.setD20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("D20")))));
				objLoadingSummaryBean.setD40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("D40")))));
				objLoadingSummaryBean.setD45(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("D45")))));
				objLoadingSummaryBean.setR20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("R20")))));
				objLoadingSummaryBean.setR40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("R40")))));
				objLoadingSummaryBean.setOOG20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("OOG20")))));
				objLoadingSummaryBean.setOOG40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("OOG40")))));
				objLoadingSummaryBean.setrI20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("RI20")))));
				objLoadingSummaryBean.setrI40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("RI40")))));
				objLoadingSummaryBean.setmH40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("MH40")))));
				objLoadingSummaryBean.setDH40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("DH40")))));
				objLoadingSummaryBean.setrH40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("RH40")))));
				objLoadingSummaryBean.setdI20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("DI20")))));
				objLoadingSummaryBean.setdI40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("DI40")))));
				objLoadingSummaryBean.setmI20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("MI20")))));
				objLoadingSummaryBean.setmI40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("MI40")))));
				objLoadingSummaryBean.setFlexi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("FLEXI_20"))));
				objLoadingSummaryBean.setIm20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IMCO_20"))));
				objLoadingSummaryBean.setFlexi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("FLEXI_40"))));
				objLoadingSummaryBean.setIm40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IMCO_40"))));

				objLoadingSummaryBean.setTotalTues(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("NO_OF_TEUS")))));
				objLoadingSummaryBean.setWeight(CommonExcelUtils.convertStringToDouble((String.valueOf(row.get("TOTAL_WEIGHT")))));
				objLoadingSummaryBean.setOogslotLoss(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG_SLOT_LOSS"))));
				objLoadingSummaryBean.setOogi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOGI20"))));
				objLoadingSummaryBean.setOogi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOGI40"))));
				objLoadingSummaryBean.setREMARKS(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("REMARKS"))));
				objLoadingSummaryBean.setWoNumber(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("WO_NO"))));

				objLoadingSummaryBean.setStack(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("STACK_TYPE"))));
				objLoadingSummaryBean.setImCharge(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("INCHARGE"))));
				objLoadingSummaryBean.setInvoiceTo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("INVOICE_TO"))));
				objLoadingSummaryBean.setShipment(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SHIPMENT"))));
				objLoadingSummaryBean.setApprvdBy(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("APPROVED_BY"))));
				objLoadingSummaryBean.setApprovedDt(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("apprvdDate"))));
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
				objLoadingSummaryBean.setSpecial(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("special"))));
				objLoadingSummaryBean.setExvoyage(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("EXVOYAGE"))));
				objLoadingSummaryBean.setBillingTerms(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("BILLING_TERMS"))));

				alResultLoadingSummary.add(objLoadingSummaryBean);
			}
			System.out.println("Success");
		}

		return alResultLoadingSummary;

	}

	private String finalViewQuery(String voyage, String polName, String podName, int polSequence) {
		String viewQuery;
		String whereCond = "";
		whereCond = "lo.voyage_id = '" + voyage + "'";

		if (!("").equals(polName)) {
			whereCond = whereCond + " and lo.pol = '" + polName + "' and lo.PORT_SEQUENCE = '" + polSequence + "'";
		}

		if (!("").equals(podName)) {
			whereCond = whereCond + " and lo.pod ='" + podName + "'";
		}

		viewQuery = "select bl.BL_NO,lo.voyage_id,lo.LOADING_ID,lo.BOOK_DTL_ID,to_Char(lo.sailing_dt,'dd/MM/yyyy hh24:mi') as SAILING_DT,lo.MLO,get_company(lo.mlo) as mlo_short_name,lo.POL,trim(lo.PORT_SEQUENCE) as PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45,lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20	,lo.RI40	,lo.MH40	,lo.DH40	,lo.RH40	,lo.DI20	,lo.DI40	,lo.MI20	,lo.MI40	,lo.FLEXI_20,lo.FLEXI_40	,lo.NO_OF_TEUS	,lo.TOTAL_WEIGHT	,lo.OOG_SLOT_LOSS	,lo.REMARKS	,lo.WO_NO	,lo.IMCO_20,lo.IMCO_40	,lo.STACK_type	,lo.INCHARGE	,lo.INVOICE_TO	,case when null_or_empty(lo.SHIPMENT) then 'FI/FO' else lo.SHIPMENT end as SHIPMENT	,lo.SHIPPER_id	,lo.BL_GENERATED	,lo.EXVOYAGE	,lo.SLOT_CODE,get_company(lo.SLOT_CODE) as slot_name ,lo.LOADING_DT,lo.flag,(coalesce(lo.M20, 0) + coalesce(lo.D20, 0) + coalesce(lo.R20,0) + coalesce(lo.OOG20,0) + coalesce(lo.RI20,0) + coalesce(FLEXI_20,0) + coalesce(IMCO_20,0)) as total20 , (coalesce(lo.M40, 0) +  coalesce(lo.M45, 0) + coalesce(lo.D40, 0) + coalesce(lo.D45, 0) + coalesce(lo.R40,0) + coalesce(lo.OOG40,0) + coalesce(lo.RI40,0) + coalesce(FLEXI_40,0) + coalesce(IMCO_40,0))  AS TOTAL40,to_char(lo.approved_dt,'dd/MM/yyyy hh24:mi') as apprvdDate,lo.SUBSLOT,get_company(lo.SUBSLOT) as SUBSLOT_name,lo.Total_Moves,lo.special,lo.EXVOYAGE,lo.BILLING_TERMS,coalesce(lo.oogi20,0) as oogi20,coalesce(lo.oogi40,0) as oogi40 from loading_summary lo LEFT JOIN BILL_OF_LADING_HDR bl on bl.loading_no=lo.LOADING_ID where "
				+ whereCond + "AND lo.approved_by is not null AND lo.approved_dt is not null  order by lo.PORT_SEQUENCE,lo.pol,lo.pod,lo.mlo";

		return viewQuery;
	}

	@Override
	public List<LoadingSummaryBean> getSlotHeaderList(String voyage, String polName, int polSequence, String podName) {
		ArrayList<LoadingSummaryBean> alResult = new ArrayList<LoadingSummaryBean>();
		String viewQuery = "";
		String whereCond = "";
		LoadingSummaryBean objLoadingSummaryBean = null;
		try {

			whereCond = "lo.voyage_id = '" + voyage + "'";

			if (!("").equals(polName)) {
				whereCond = whereCond + " and lo.pol = '" + polName + "' and lo.PORT_SEQUENCE = '" + polSequence + "'";
			}

			if (!("").equals(podName)) {
				whereCond = whereCond + " and lo.pod ='" + podName + "'";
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
	public List<LoadingSummarySlotBean> getViewSlotwithPortList(String voyage, String polName, int polSequence, String podName) {
		ArrayList<LoadingSummarySlotBean> alResultslotport = new ArrayList<LoadingSummarySlotBean>();
		String viewQuery = "";
		String whereCond = "";
		LoadingSummarySlotBean objLoadingSummarySlotBean = null;
		try {

			whereCond = "voyage_id = '" + voyage + "' and pol = '" + polName + "' and PORT_SEQUENCE = '" + polSequence + "'";

			if (!("").equals(podName)) {
				whereCond = whereCond + " and pod ='" + podName + "'";
			}

			viewQuery = "select pol,pod,sum(total20) as finaltotal20,sum(total40) as finaltotal40,sum(weight) as finalweight,sum(totaltues) as finaltotal,sum(oogslotLoss) As finalSlotLoss from (select pol,pod, SLOT_CODE,sum(total20) AS total20 ,sum(total40) as total40,sum(TOTAL_WEIGHT) as weight ,sum(NO_OF_TEUS) as totaltues,sum(OOG_SLOT_LOSS) AS oogslotLoss from (select pol,pod, SLOT_CODE, (coalesce(M20, 0) + coalesce(D20, 0) + coalesce(R20,0) + coalesce(OOG20,0) + coalesce(RI20,0) + coalesce(FLEXI_20,0) + coalesce(IMCO_20,0)) as total20,(coalesce(M40, 0)+  coalesce(M45, 0) + coalesce(D40, 0) + coalesce(D45, 0) + coalesce(R40,0) + coalesce(OOG40,0) + coalesce(RI40,0) +coalesce(FLEXI_40,0) + coalesce(IMCO_40,0)) as total40,TOTAL_WEIGHT,NO_OF_TEUS,OOG_SLOT_LOSS from loading_summary where "
					+ whereCond
					+ " AND approved_by is not null AND approved_dt is not null ) tdr  group by SLOT_CODE,pol,pod) tdr1 group by pol,pod order by pod";
			System.out.println("viewQuery::::::::"+viewQuery);
			List<Map<String, Object>> rowsToIterate = jdbcTemplate.queryForList(viewQuery);
			if (rowsToIterate.size() > 0) {
				for (Map<String, Object> rows : rowsToIterate) {
					objLoadingSummarySlotBean = new LoadingSummarySlotBean();
					objLoadingSummarySlotBean.setPol(rows.get("pol").toString());
					objLoadingSummarySlotBean.setPod(rows.get("pod").toString());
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
	public List<LoadingSummarySlotBean> getSlotBasedTotalList(String voyage, String polName, int polSequence, String podName) {
		ArrayList<LoadingSummarySlotBean> alResult = new ArrayList<LoadingSummarySlotBean>();
		String viewQuery = "", whereCond = "";
		LoadingSummarySlotBean objLoadingSummarySlotBean = null;
		try {

			whereCond = "voyage_id = '" + voyage + "' and pol = '" + polName + "' and PORT_SEQUENCE = '" + polSequence + "'";
			if (!("").equals(podName)) {
				whereCond = whereCond + " and pod ='" + podName + "'";
			}

			viewQuery = "select pol,pod, SLOT_CODE, get_company(SLOT_CODE) as slot_name,sum(total20) AS total20 ,sum(total40) as total40,sum(TOTAL_WEIGHT) as weight ,sum(NO_OF_TEUS) as totaltues,sum(OOG_SLOT_LOSS) AS oogslotLoss from (select pol,pod, SLOT_CODE, (coalesce(M20, 0) + coalesce(D20, 0) + coalesce(R20,0) + coalesce(OOG20,0) + coalesce(RI20,0) + coalesce(FLEXI_20,0) + coalesce(IMCO_20,0)) as total20,(coalesce(M40, 0)+  coalesce(M45, 0) + coalesce(D40, 0) + coalesce(D45, 0) + coalesce(R40,0) + coalesce(OOG40,0) + coalesce(RI40,0) + coalesce(FLEXI_40,0) + coalesce(IMCO_40,0)) as total40,TOTAL_WEIGHT,NO_OF_TEUS,OOG_SLOT_LOSS from loading_summary where "
					+ whereCond + " AND approved_by is not null AND approved_dt is not null) tdr group by SLOT_CODE,pol,pod order by pod";
			
			System.out.println("viewQuery: "+viewQuery);
			List<Map<String, Object>> rowsToIterate = jdbcTemplate.queryForList(viewQuery);
			if (rowsToIterate.size() > 0) {
				for (Map<String, Object> rows : rowsToIterate) {
					objLoadingSummarySlotBean = new LoadingSummarySlotBean();
					objLoadingSummarySlotBean.setSlotid(rows.get("SLOT_CODE").toString());
					objLoadingSummarySlotBean.setSlotName(rows.get("slot_name").toString());
					objLoadingSummarySlotBean.setPol(rows.get("pol").toString());
					objLoadingSummarySlotBean.setPod(rows.get("pod").toString());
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
	public List<LoadingSummarySlotBean> getViewSlotwithPortList1(String voyage, String polName, int polSequence, String podName) {
		ArrayList<LoadingSummarySlotBean> alResultslotport = new ArrayList<LoadingSummarySlotBean>();
		String viewQuery = "";
		String whereCond = "";
		LoadingSummarySlotBean objLoadingSummarySlotBean = null;
		try {

			whereCond = "voyage_id = '" + voyage + "'";

			if (!("").equals(polName)) {
				whereCond = whereCond + " and pol = '" + polName + "' and PORT_SEQUENCE = '" + polSequence + "'";
			}

			if (!("").equals(podName)) {
				whereCond = whereCond + " and pod ='" + podName + "'";
			}

			viewQuery = "select pol,pod,PORT_SEQUENCE,sum(total20) as finaltotal20,sum(total40) as finaltotal40,sum(weight) as finalweight,sum(totaltues) as finaltotal,sum(oogslotLoss) As finalSlotLoss from (select pol,pod,PORT_SEQUENCE, SLOT_CODE,sum(total20) AS total20 ,sum(total40) as total40,sum(TOTAL_WEIGHT) as weight ,sum(NO_OF_TEUS) as totaltues,sum(OOG_SLOT_LOSS) AS oogslotLoss from (select pol,pod,PORT_SEQUENCE, SLOT_CODE, (coalesce(M20, 0) + coalesce(D20, 0) + coalesce(R20,0) + coalesce(OOG20,0) + coalesce(RI20,0) + coalesce(FLEXI_20,0) + coalesce(IMCO_20,0)) as total20,(coalesce(M40, 0)+  coalesce(M45, 0) + coalesce(D40, 0) + coalesce(D45, 0) + coalesce(R40,0) + coalesce(OOG40,0) + coalesce(RI40,0) + coalesce(FLEXI_40,0) + coalesce(IMCO_40,0)) as total40,TOTAL_WEIGHT,NO_OF_TEUS,OOG_SLOT_LOSS from loading_summary where "
					+ whereCond
					+ " AND approved_by is not null AND approved_dt is not null )  group by SLOT_CODE,pol,pod,PORT_SEQUENCE)group by pol,pod,PORT_SEQUENCE order by PORT_SEQUENCE";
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
	public List<LoadingSummarySlotBean> getSlotBasedTotalList1(String voyage, String polName, int polSequence, String podName) {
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

			viewQuery = "select pol,pod,PORT_SEQUENCE, SLOT_CODE, get_company(SLOT_CODE) as slot_name,sum(total20) AS total20 ,sum(total40) as total40,sum(TOTAL_WEIGHT) as weight ,sum(NO_OF_TEUS) as totaltues,sum(OOG_SLOT_LOSS) AS oogslotLoss from (select pol,pod,PORT_SEQUENCE, SLOT_CODE, (coalesce(M20, 0) + coalesce(D20, 0) + coalesce(R20,0) + coalesce(OOG20,0) + coalesce(RI20,0) + coalesce(FLEXI_20,0) + coalesce(IMCO_20,0)) as total20,(coalesce(M40, 0)+  coalesce(M45, 0) + coalesce(D40, 0) + coalesce(D45, 0) + coalesce(R40,0) + coalesce(OOG40,0) + coalesce(RI40,0) + coalesce(FLEXI_40,0) + coalesce(IMCO_40,0)) as total40,TOTAL_WEIGHT,NO_OF_TEUS,OOG_SLOT_LOSS from loading_summary where "
					+ whereCond
					+ " AND approved_by is not null AND approved_dt is not null) group by SLOT_CODE,pol,pod,PORT_SEQUENCE order by PORT_SEQUENCE";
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

	public double calculateTotalValues(String methdName, LoadingSummaryContainerBean objLoadingSummaryBean) {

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
			case "Total Teus":
				value = ((objLoadingSummaryBean.getOogslotLoss()) + (objLoadingSummaryBean.getM20() + objLoadingSummaryBean.getD20()
						+ objLoadingSummaryBean.getR20() + objLoadingSummaryBean.getOOG20() + objLoadingSummaryBean.getrI20()
						+ objLoadingSummaryBean.getFlexi20() + objLoadingSummaryBean.getIm20()))
						+ (2 * (objLoadingSummaryBean.getM40() + objLoadingSummaryBean.getM45() + objLoadingSummaryBean.getD40()
								+ objLoadingSummaryBean.getD45() + objLoadingSummaryBean.getR40() + objLoadingSummaryBean.getrI40()
								+ objLoadingSummaryBean.getOOG40() + objLoadingSummaryBean.getFlexi40() + objLoadingSummaryBean.getIm40()));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return value;
	}

	@Override
	public TerminalDepartureBean vesselDetails(String vesselId, String voyage, String polName, int polSequence, String podName) {
		TerminalDepartureBean tdrBean = new TerminalDepartureBean();
		String whereCond = "";
		try {
			/*
			 * String exequery =
			 * TerminalDepartureReportQueryUtil.vesselDetailsQuery +
			 * " and VESSEL_NAME='" + vesselId + "' and VOYAGE_NO ='" + voyage +
			 * "' and port_id='" + polName + "' and port_sequence='" +
			 * polSequence + "'";
			 */

			Map<String, Object> mapObj = jdbcTemplate.queryForMap(TerminalDepartureReportQueryUtil.VESSEL_NAME_DETAILS, new Object[] { vesselId,
					voyage });

			tdrBean.setVesselName(CommonExcelUtils.checkEmptyString((String) mapObj.get("VESSEL_NAME")));
			tdrBean.setVoyageNo(CommonExcelUtils.checkEmptyString((String) mapObj.get("VOYAGE_ID")));
			tdrBean.setSectorName(CommonExcelUtils.checkEmptyString((String) mapObj.get("SECTOR_NAME")));

			whereCond = "and VESSEL_NAME='" + vesselId + "' and VOYAGE_NO ='" + voyage + "'";

			if (!("").equals(polName)) {
				whereCond = whereCond + " and port_id = '" + polName + "' and port_sequence = '" + polSequence + "'";
			}

			String exequery = TerminalDepartureReportQueryUtil.vesselDetailsQuery + whereCond;

			List<Map<String, Object>> tdrBeanlist = jdbcTemplate.queryForList(exequery);
			if(tdrBeanlist==null || tdrBeanlist.isEmpty()) {
				whereCond="";
				whereCond = "and v.vessel_id='" + vesselId + "' and vp.voyage_id ='" + voyage + "'";

				if (!("").equals(polName)) {
					whereCond = whereCond + " and vp.from_port_id = '" + polName + "' and vp.port_sequence = '" + polSequence + "'";
				}
				exequery = TerminalDepartureReportQueryUtil.vesselDetailsQuery_tp + whereCond;
				tdrBeanlist = jdbcTemplate.queryForList(exequery);
			}
			
			for (Map<String, Object> rowstpIterate : tdrBeanlist) {

				tdrBean.setPortCode((CommonUtil.returnEmptyForNull((String) rowstpIterate.get("portCode"))));
				tdrBean.setCommencedOpr((CommonUtil.returnEmptyForNull((String) rowstpIterate.get("commencedOpr"))));
				tdrBean.setCompletedOpr((CommonUtil.returnEmptyForNull((String) rowstpIterate.get("completedOpr"))));
				tdrBean.setSldPort((CommonUtil.returnEmptyForNull((String) rowstpIterate.get("sldPort"))));
				tdrBean.setNextPort((CommonUtil.returnEmptyForNull((String) rowstpIterate.get("nextPort"))));
				tdrBean.setEtaNextPort((CommonUtil.returnEmptyForNull((String) rowstpIterate.get("etaNextPort"))));
				tdrBean.setSailingDraftFwd((CommonUtil.returnEmptyForNull((String) rowstpIterate.get("sailingDraftFwd"))));
				tdrBean.setSailingDraftAft((CommonUtil.returnEmptyForNull((String) rowstpIterate.get("sailingDraftAft"))));
				tdrBean.setDepartureRemarks((CommonUtil.returnEmptyForNull((String) rowstpIterate.get("tdrRemarks"))));
				tdrBean.setRemarks((CommonUtil.returnEmptyForNull((String) rowstpIterate.get("remarks"))));

			}

			String exequery1 = TerminalDepartureReportQueryUtil.vesselTimeQuery + " where vessel='" + vesselId + "' and voyage_id='" + voyage
					+ "' and port_sequence='" + polSequence + "'";

			List<Map<String, Object>> bunkerRows = jdbcTemplate.queryForList(exequery1);
			if(bunkerRows==null || bunkerRows.isEmpty()) {
				exequery1 = TerminalDepartureReportQueryUtil.vesselTimeQuery_tp + " where v.third_party ='T' and vp.eta is not null and v.vessel_id='" + vesselId + "' and vp.voyage_id='" + voyage
						+ "' and vp.port_sequence='" + polSequence + "'";
				bunkerRows = jdbcTemplate.queryForList(exequery1);
			}
			
			for (Map<String, Object> rows2 : bunkerRows) {
				tdrBean.setDate((CommonUtil.returnEmptyForNull((String) rows2.get("currentDate"))));
				tdrBean.setVesselArrivalTime((CommonUtil.returnEmptyForNull((String) rows2.get("vesselArrivalTime"))));
				tdrBean.setVesselBerthedTime((CommonUtil.returnEmptyForNull((String) rows2.get("vesselDeparuretime"))));
				tdrBean.setArrivalRemarks((CommonUtil.returnEmptyForNull((String) rows2.get("COMMENTS"))));
			}
			tdrBean.setBunkerQtyList(getBunkerList(vesselId, voyage, polName, polSequence, podName));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return tdrBean;
	}

	public List<TerminalDepartureBean> getBunkerList(String vesselId, String voyage, String polName, int polSequence, String podName) {
		List<TerminalDepartureBean> bunkerQtyList = new ArrayList<TerminalDepartureBean>();

		try {
			String bunkerId = "";
			String bunkerName = "";
			TerminalDepartureBean tdrObj = null;
			List<Map<String, Object>> rowsToIterate = jdbcTemplate.queryForList(TerminalDepartureReportQueryUtil.bunkerDetails);
			for (Map<String, Object> rows : rowsToIterate) {
				tdrObj = new TerminalDepartureBean();
				bunkerId = CommonUtil.returnEmptyForNull((String) rows.get("BUNKER_ID"));
				bunkerName = CommonUtil.returnEmptyForNull((String) rows.get("BUNKER_DESCRIPTION"));
				tdrObj.setBunkerName(bunkerName);

//				String query = "select coalesce(quantity,0) as quantity,bunker_TYPE_id from vessel_arrival_rob_dtl,"
//						+ "vessel_arrival_hdr  where vessel_arrival_id=arrival_rpt_id " + "and vessel= '" + vesselId + "' and voyage_id='" + voyage
//						+ "' and  port_sequence = '" + polSequence + "' " + " and bunker_TYPE_id='" + bunkerId + "'";
				
				String query =
					    "select coalesce(case when ?::text='BT012' then h.eosp_fo_qty "
					  + "                     when ?::text='BT010' then h.eosp_do_qty "
					  + "                     else d.quantity end, 0) as quantity "
					  + "from vessel_arrival_hdr h "
					  + "left join vessel_arrival_rob_dtl d on d.vessel_arrival_id = h.arrival_rpt_id and d.bunker_type_id = ? "
					  + "where h.vessel = ? and h.voyage_id = ? and h.port_sequence = ?";
				List<Map<String, Object>> bunkerRows = jdbcTemplate.queryForList(query);
				if (bunkerRows.size() > 0) {
					for (Map<String, Object> rows1 : bunkerRows) {
						tdrObj.setArrivalQty(Double.parseDouble(rows1.get("quantity").toString()));
					}
				} else {
					tdrObj.setArrivalQty(0);
				}
//				String query1 = "select coalesce(ROB_RECIEVED_QTY,0) as ROB_RECIEVED_QTY,coalesce(ROB_Departure_QTY,0) as ROB_Departure_QTY,FUEL_TYPE_ID from  "
//						+ "DEPARTURE_ROB_DTL d,vessel_departure_hdr c where c.departure_id=d.departure_id "
//						+ "and  voyage_no='"
//						+ voyage
//						+ "' and vessel_name='"
//						+ vesselId
//						+ "' and port_id='"
//						+ polName
//						+ "' "
//						+ "and port_sequence ='"
//						+ polSequence
//						+ "' and FUEL_TYPE_ID='" + bunkerId + "'";
//
//				List<Map<String, Object>> bunkerRows1 = jdbcTemplate.queryForList(query1);
				
				String query1 =
					    "select coalesce(case when ?::text='BT012' then c.bunker_supply_fo_qty "
					  + "                     when ?::text='BT010' then c.bunker_supply_do_qty "
					  + "                     else d.rob_recieved_qty end,0) as ROB_RECIEVED_QTY, "
					  + "       coalesce(case when ?::text='BT012' then c.bosp_fo_qty "
					  + "                     when ?::text='BT010' then c.bosp_do_qty "
					  + "                     else d.rob_departure_qty end,0) as ROB_Departure_QTY, "
					  + "       ?::text as FUEL_TYPE_ID "
					  + "from vessel_departure_hdr c "
					  + "left join departure_rob_dtl d on d.departure_id = c.departure_id and d.fuel_type_id = ? "
					  + "where c.voyage_no = ? and c.vessel_name = ? and c.port_id = ? and c.port_sequence = ?";

					List<Map<String, Object>> bunkerRows1 = jdbcTemplate.queryForList(query1,
					    bunkerId, bunkerId, bunkerId, bunkerId, bunkerId, bunkerId,
					    voyage, vesselId, polName, polSequence);

				if (bunkerRows1.size() > 0) {
					for (Map<String, Object> rows2 : bunkerRows1) {
						tdrObj.setReceivedQty(Double.parseDouble(rows2.get("ROB_RECIEVED_QTY").toString()));
						tdrObj.setDepartureQty(Double.parseDouble(rows2.get("ROB_Departure_QTY").toString()));
					}
				} else {
					tdrObj.setArrivalQty(0);
				}
				bunkerQtyList.add(tdrObj);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return bunkerQtyList;
	}

}
