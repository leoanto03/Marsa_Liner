package com.feedertech.salesmktg.csd.tdrmlo;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.finance.invoice.InvoiceQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.finalloadingsummary.LoadingSummaryContainerBean;

@Repository
public class TdrMloDAOImpl implements TdrMloDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TdrMloDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public TdrMloResultBean getVesselList(String formCode, String userId) {
		TdrMloResultBean resultBean = new TdrMloResultBean();
		List<SelectivityBean> vesselList = new ArrayList<>();
		try {
			vesselList = jdbcTemplate.query(TdrMloQueryUtil.SELECT_ACTIVE_VESSELS, new BeanPropertyRowMapper<>(SelectivityBean.class),
					formCode, userId);
			resultBean.setVesselList(vesselList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public TdrMloResultBean getVoyageList(String vesselCode) {
		TdrMloResultBean resultBean = new TdrMloResultBean();
		List<SelectivityBean> voyageList = new ArrayList<>();
		try {
			voyageList = jdbcTemplate.query(TdrMloQueryUtil.SELECT_VOYAGE_BY_VESSEL_ID, new BeanPropertyRowMapper<>(
					SelectivityBean.class), vesselCode);
			resultBean.setVoyageList(voyageList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public TdrMloResultBean getMloList(String voyageId) {
		TdrMloResultBean resultBean = new TdrMloResultBean();
		List<SelectivityBean> mloList = new ArrayList<>();
		try {
			mloList = jdbcTemplate.query(TdrMloQueryUtil.SELECT_ACTIVE_MLO_BY_VOYAGE_ID, new BeanPropertyRowMapper<>(
					SelectivityBean.class), voyageId);
			resultBean.setMloList(mloList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			resultBean.setMessage("failure");
			//LOGGER.error("Error in ", e);

		}
		return resultBean;
	}

	@Override
	public TdrMloResultBean getPolList(String voyageId) {
		TdrMloResultBean resultBean = new TdrMloResultBean();
		List<SelectivityBean> polList = new ArrayList<>();
		try {
			polList = jdbcTemplate.query(TdrMloQueryUtil.SELECT_POL_BY_VOYAGE_ID, new BeanPropertyRowMapper<>(SelectivityBean.class),
					voyageId);
			resultBean.setPolList(polList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			resultBean.setMessage("failure");
			//LOGGER.error("Error in ", e);

		}
		return resultBean;
	}

	@Override
	public TdrMloResultBean getPodList(String voyageId, String portSequence) {
		TdrMloResultBean resultBean = new TdrMloResultBean();
		List<SelectivityBean> podList = new ArrayList<>();
		try {
			podList = jdbcTemplate.query(TdrMloQueryUtil.SELECT_POD_BY_VOYAGE_POL, new BeanPropertyRowMapper<>(SelectivityBean.class),
					voyageId, Integer.parseInt(portSequence));
			resultBean.setPodList(podList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			resultBean.setMessage("failure");
			//LOGGER.error("Error in ", e);

		}
		return resultBean;
	}

	@SuppressWarnings("deprecation")
	public int checkLoading(TdrMloBean tdrMlo) {
		int loadingCount = 0;
		try {
			Long count = jdbcTemplate.queryForLong(TdrMloQueryUtil.CHECK_LOADING, tdrMlo.getVoyageId(), tdrMlo.getMloCode(), tdrMlo.getPol(),
					tdrMlo.getPolSeq(), tdrMlo.getPod());
			if (count != null) {
				loadingCount = count.intValue();
			}
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);

		}
		return loadingCount;
	}

	public List<SelectivityBean> getContainerList() {
		List<SelectivityBean> containerList = null;
		try {
			containerList = jdbcTemplate.query(TdrMloQueryUtil.SELECT_CONTAINER_LIST, new BeanPropertyRowMapper<>(
					SelectivityBean.class));
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return containerList;
	}

	public String getVesselName(TdrMloBean tdrMlo) {
		String vesselName = "";
		try {
			vesselName = jdbcTemplate.queryForObject(TdrMloQueryUtil.SELECT_CONTAINER_LIST, String.class, tdrMlo.getVesselCode());
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return vesselName;
	}

	public List<SelectivityBean> getMloName(TdrMloBean tdrMlo) {
		List<SelectivityBean> containerList = null;
		try {
			containerList = jdbcTemplate.query(TdrMloQueryUtil.SELECT_CONTAINER_LIST, new BeanPropertyRowMapper<>(
					SelectivityBean.class));
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return containerList;
	}

	@Override
	public TdrMloResultBean saveTdrMlo(TdrMloBean tdrMlo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public TdrMloResultBean viewArrivalNotice(TdrMloBean tdrmlobean) {

		TdrMloResultBean resultBean = new TdrMloResultBean();
		String portSeq = "";
		String port = "";
		String polseq = "";
		String pol = "";
		String polCode = "";
		String podseq = "";
		String podCode = "";
		StringBuilder polseqBuilder = new StringBuilder();
		StringBuilder polCodeBuilder = new StringBuilder();

		if (!CommonExcelUtils.checkEmptyString(tdrmlobean.getPol()).equalsIgnoreCase("")) {
			String[] pollist = tdrmlobean.getPol().split(",");
			for (int i = 0; i < pollist.length; i++) {
				String[] polg = pollist[i].split("-");

				polseqBuilder.append("'").append(polg[0].trim()).append("',");
				polCodeBuilder.append("'").append(polg[1].trim()).append("',");

				polseq = polseqBuilder.toString();
				if (polseq.length() > 0) {
					polseq = polseq.substring(0, polseq.length() - 1);
				}

				polCode = polCodeBuilder.toString();
				if (polCode.length() > 0) {
					polCode = polCode.substring(0, polCode.length() - 1);
				}

			}

		}

		if (!CommonExcelUtils.checkEmptyString(tdrmlobean.getPort()).equalsIgnoreCase("")) {
			String[] pollist = tdrmlobean.getPort().split(",");
			for (int i = 0; i < pollist.length; i++) {
				String[] pod = pollist[i].split("-");

				polseqBuilder.append("'").append(pod[0].trim()).append("',");
				polCodeBuilder.append("'").append(pod[1].trim()).append("',");

				podseq = polseqBuilder.toString();
				if (podseq.length() > 0) {
					podseq = podseq.substring(0, podseq.length() - 1);
				}

				podCode = polCodeBuilder.toString();
				if (podCode.length() > 0) {
					podCode = podCode.substring(0, podCode.length() - 1);
				}
			}

		}

		try {
			String query = " select distinct to_char(sailing_dt,'dd/mm/yyyy') as saildate from  loading_summary where voyage_id ='" + tdrmlobean.getVoyage() + "'and pol in ("
					+ polCode + ") and port_sequence in (" + polseq + ")";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map<String, Object> values : rows) {
				tdrmlobean.setSaildate(String.valueOf(values.get("saildate")));
			}
			
			//Included on 19-11-2024 
			
			String query1 = "select count(*) from voyage where voyage_id = '"+ tdrmlobean.getVoyage() + "' and third_party in ('T')";
			int count = jdbcTemplate.queryForObject(query1,new Object[]{},Integer.class);

			if (count > 0) {
				
				String queryn = "select vp.voyage_id,port_sequence::int,from_port_id,to_char(eta,'dd/mm/yyyy hh24:mi') eta,to_char((eta + interval '1h' * berth_hour + interval '1h' * berth_min),'dd/mm/yyyy hh24:mi') etb from voyage_port vp where VOYAGE_ID ='"
						+ tdrmlobean.getVoyage() + "' and FROM_PORT_ID in (" + polCode + ") and PORT_SEQUENCE::varchar in(" + polseq + ")";
				List<Map<String, Object>> rowss = jdbcTemplate.queryForList(queryn);

				for (Map<String, Object> values : rowss) {
					tdrmlobean.setArrivaldate(String.valueOf(values.get("eta")));
					tdrmlobean.setBerthdate(String.valueOf(values.get("etb")));
				}
				
			} else {
			
			String queryn = "select voyage_id,to_port,port_sequence,to_char(vessel_arrived_harbour,'dd/mm/yyyy hh24:mi') eta,to_char(berthed,'dd/mm/yyyy hh24:mi') etb from vessel_arrival_hdr vah where VOYAGE_ID ='"
					+ tdrmlobean.getVoyage() + "' and to_port in (" + polCode + ") and PORT_SEQUENCE::varchar in(" + polseq + ")";
			List<Map<String, Object>> rowss = jdbcTemplate.queryForList(queryn);

			for (Map<String, Object> values : rowss) {
				tdrmlobean.setArrivaldate(String.valueOf(values.get("eta")));
				tdrmlobean.setBerthdate(String.valueOf(values.get("etb")));
			}
			
			}
			
			// END

			if (!"".equalsIgnoreCase(checkNullString(polCode))) {

				String queryn = "SELECT to_char(eta,'dd/mm/yyyy') as eta,(case when ROTATION_No='' or ROTATION_No is null or ROTATION_No='' then '0' else ROTATION_No  end) as rotationNo FROM VOYAGE_PORT where VOYAGE_ID ='"
						+ tdrmlobean.getVoyage() + "' and FROM_PORT_ID in (" + polCode + ") and PORT_SEQUENCE::varchar in(" + polseq + ")";
				List<Map<String, Object>> rowss = jdbcTemplate.queryForList(queryn);

				for (Map<String, Object> values : rowss) {
					tdrmlobean.setEta(String.valueOf(values.get("ETA")));
					tdrmlobean.setRotationNo(String.valueOf(values.get("rotationNo")));
				}
			}
			if (!"".equalsIgnoreCase(checkNullString(polCode))) {

				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TdrMloQueryUtil.GET_VOYAGE_WITHDIR, new Object[] { tdrmlobean.getVoyage(), polCode });
				for (Map<String, Object> values : rows1) {
					tdrmlobean.setVoyageWithDir(String.valueOf(values.get("VOYAGE")));
				}

				tdrmlobean.setVoyage(tdrmlobean.getVoyage());
			} else {
				tdrmlobean.setVoyageWithDir(tdrmlobean.getVoyage());
				tdrmlobean.setVoyage(tdrmlobean.getVoyage());
			}

			String vesselCode = jdbcTemplate.queryForObject(TdrMloQueryUtil.vesselName, new Object[] { tdrmlobean.getVessel() }, String.class);

			tdrmlobean.setVesselCode(vesselCode);

			String sectorCompanyCode = jdbcTemplate.queryForObject(TdrMloQueryUtil.seccompanycode, new Object[] { tdrmlobean.getVoyage() }, String.class);
			String nextVoyage = jdbcTemplate.queryForObject(TdrMloQueryUtil.getnextvoyage, new Object[] { tdrmlobean.getVoyage() }, String.class);

			tdrmlobean.setSectorCompanyCode(sectorCompanyCode);
			tdrmlobean.setNextVoyage(nextVoyage);
			tdrmlobean.setPort(tdrmlobean.getPort());
			tdrmlobean.setPol(tdrmlobean.getPol());

			resultBean.setItdrMloBean(tdrmlobean);
			resultBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return null;
	}

	@Override
	public int getCount(TdrMloBean tdrmlobean) {
		String pol = "", whereCond = "", whereCond1 = "", whereCondnew = "";
		int count = 0;
		String portSeq = "", port = "", polseq = "", polCode = "", podseq = "", podCode = "";

		StringBuilder polseqBuilder = new StringBuilder();
		StringBuilder polCodeBuilder = new StringBuilder();
		StringBuilder podseqBuilder = new StringBuilder();
		StringBuilder podCodeBuilder = new StringBuilder();

		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			if (!CommonExcelUtils.checkEmptyString(tdrmlobean.getPol()).equalsIgnoreCase("")) {
				String[] pollist = tdrmlobean.getPol().split(",");
				for (int i = 0; i < pollist.length; i++) {
					String[] polg = pollist[i].split("-");

					polseqBuilder.append("'").append(polg[0].trim()).append("',");
					polCodeBuilder.append("'").append(polg[1].trim()).append("',");

					polseq = polseqBuilder.toString();
					if (polseq.length() > 0) {
						polseq = polseq.substring(0, polseq.length() - 1);
					}

					polCode = polCodeBuilder.toString();
					if (polCode.length() > 0) {
						polCode = polCode.substring(0, polCode.length() - 1);
					}

				}

			}

			if (!CommonExcelUtils.checkEmptyString(tdrmlobean.getPort()).equalsIgnoreCase("")) {
				String[] pollist = tdrmlobean.getPort().split(",");
				for (int i = 0; i < pollist.length; i++) {
					String[] pod = pollist[i].split("-");

					podseqBuilder.append("'").append(pod[0].trim()).append("',");
					podCodeBuilder.append("'").append(pod[1].trim()).append("',");

					podseq = podseqBuilder.toString();
					if (podseq.length() > 0) {
						podseq = podseq.substring(0, podseq.length() - 1);
					}

					podCode = podCodeBuilder.toString();
					if (podCode.length() > 0) {
						podCode = podCode.substring(0, podCode.length() - 1);
					}
				}

			}

			if (!"".equalsIgnoreCase(checkNullString(tdrmlobean.getPortIsoCode()))) {
				whereCond1 += " l.POD in (" + tdrmlobean.getPortIsoCode() + ")";

			} else if (!"".equalsIgnoreCase(checkNullString(tdrmlobean.getPort()))) {
				whereCond1 += " AND l.POD in (" + podCode + ") and l.pod_seq in (" + podseq + ")";

			}
			if (!("").equals(polCode)) {
				whereCondnew += " AND l.pol in (" + polCode + ") and l.port_sequence in (" + polseq + ")";

			}

			String query = " select count(*) from loading_summary l where voyage_id='" + tdrmlobean.getVoyage() + "'" + whereCond + whereCond1 + whereCondnew
					+ " and approved_by is not null ";

			if (userDetail.getUserPortStr() != null && !userDetail.getUserPortStr().trim().isEmpty() && !userDetail.getUserPortStr().equals("''")) {

				query = query + " AND (l.pol in (" + userDetail.getUserPortStr() + ") or l.pod in (" + userDetail.getUserPortStr() + ") or l.fpod in ("
						+ userDetail.getUserPortStr() + ")) ";
			}

			count = jdbcTemplate.queryForObject(query, Integer.class);
			System.out.println(" count Query = " + query);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return count;
	}

	@Override
	public TdrMloResultBean getviewtdr(TdrMloBean tdrmlobean) {
		TdrMloResultBean resultBean = new TdrMloResultBean();

		List<TdrDetails> lCargoArrival = new ArrayList<>();
		String pol = "", port = "", whereCond = "", getReportData = "", whereCond1 = "", whereCond2 = "", whereCond3 = "", whereCondnew = "";
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String portSeq = "", polseq = "", polCode = "", podseq = "", podCode = "";

		StringBuilder polseqBuilder = new StringBuilder();
		StringBuilder polCodeBuilder = new StringBuilder();
		StringBuilder podseqBuilder = new StringBuilder();
		StringBuilder podCodeBuilder = new StringBuilder();
		try {

			if (!CommonExcelUtils.checkEmptyString(tdrmlobean.getPol()).equalsIgnoreCase("")) {
				String[] pollist = tdrmlobean.getPol().split(",");
				for (int i = 0; i < pollist.length; i++) {
					String[] polg = pollist[i].split("-");

					polseqBuilder.append("'").append(polg[0].trim()).append("',");
					polCodeBuilder.append("'").append(polg[1].trim()).append("',");

					polseq = polseqBuilder.toString();
					if (polseq.length() > 0) {
						polseq = polseq.substring(0, polseq.length() - 1);
					}

					polCode = polCodeBuilder.toString();
					if (polCode.length() > 0) {
						polCode = polCode.substring(0, polCode.length() - 1);
					}

				}

			}

			if (!CommonExcelUtils.checkEmptyString(tdrmlobean.getPort()).equalsIgnoreCase("")) {
				String[] pollist = tdrmlobean.getPort().split(",");
				for (int i = 0; i < pollist.length; i++) {
					String[] pod = pollist[i].split("-");

					podseqBuilder.append("'").append(pod[0].trim()).append("',");
					podCodeBuilder.append("'").append(pod[1].trim()).append("',");

					podseq = podseqBuilder.toString();
					if (podseq.length() > 0) {
						podseq = podseq.substring(0, podseq.length() - 1);
					}

					podCode = podCodeBuilder.toString();
					if (podCode.length() > 0) {
						podCode = podCode.substring(0, podCode.length() - 1);
					}
				}

			}

			if (!"".equalsIgnoreCase(checkNullString(tdrmlobean.getPortIsoCode()))) {
				whereCond1 += " AND l.POD in (" + tdrmlobean.getPortIsoCode() + ")";

			} else if (!("").equals(tdrmlobean.getPort())) {
				whereCond1 += " AND l.POD in (" + podCode + ") and l.pod_seq::text in (" + podseq + ")";

			}
			if (!("").equals(polCode)) {
				whereCondnew += " AND l.pol in (" + polCode + ") and l.port_sequence in (" + polseq + ")";

			}

			if (userDetail.getUserPortStr() != null && !userDetail.getUserPortStr().trim().isEmpty() && !userDetail.getUserPortStr().equals("''")) {

				whereCond3 += " AND (l.pol in (" + userDetail.getUserPortStr() + ") or l.pod in (" + userDetail.getUserPortStr() + ") or l.fpod in (" + userDetail.getUserPortStr()
						+ ")) ";
			}

			getReportData = " SELECT true as original,L.loading_id  as loadingid,bolh.bl_no as blno,mlo_name as mlo ,mlo_short_name mloShortName,to_char(L.CREATED_DT,'dd/mm/yyyy') book_req_dt,L.POL as pol,L.pod as pod,L.FPOD as fpod,l.remarks as remarks,  "
					+ " L.M20 as M20,L.D20 as D20,L.OOG20 as OOG20,L.R20 AS R20,L.RI20 AS RI20,L.M40 AS M40,L.D40 AS D40,L.OOG40 AS OOG40,L.R40 AS R40,L.RI40 AS RI40,  "
					+ " L.M45 AS M45,L.D45 AS D45, L.imco_20 as imco20,L.imco_40 as imco40,L.flexi_20 as flexi20,L.flexi_40 as flexi40,L.oog_slot_loss as slotloss,sum(L.M20+L.D20+L.R20+l.OOG20+L.RI20+L.imco_20 +L.flexi_20) AS SUM20 ,SUM(L.M40+L.D40+L.R40+L.OOG40+L.RI40+L.M45+L.D45+L.imco_40+L.flexi_40) AS SUM40,  "
					+ " SUM(L.M45+L.D45) AS SUM45 ,sum(L.M20+L.D20+L.R20+L.OOG20+L.RI20+L.imco_20+L.flexi_20 )+SUM(L.M40+L.D40+L.R40+L.OOG40+L.RI40+L.M45+L.D45+L.imco_40+L.flexi_40)*2 as teus,MLO_BOOKING_EMAIL as mloemail,get_company(l.SLOT_CODE) slot,get_company(l.SUBSLOT) subSlot "
					+ " ,l.stack_type as stack,l.special as special,arrival_notice_email  as tdremail FROM LOADING_summary L left join bill_of_lading_hdr bolh ON bolh.loading_no = L.loading_id ,mlo_master WHERE  L.SLOT_code='BA1000'  AND  l.mlo=mlo_code   "
					+ " and   L.approved_by  is not null and L.VOYAGE_ID= '" + tdrmlobean.getVoyage() + "'  " + whereCond1 + whereCond2 + whereCond3 + whereCond + whereCondnew
					+ " group by " + " L.loading_id,bolh.bl_no,mlo_name,L.POL,L.FPOD ,l.remarks,L.M20,L.D20,L.OOG20,L.R20,L.RI20,L.M40,L.D40,L.OOG40,L.R40,L.RI40,L.M45,L.D45,"
					+ " L.imco_20,L.imco_40,MLO_BOOKING_EMAIL,l.SLOT_CODE,l.SUBSLOT ,L.CREATED_DT,mlo_short_name,l.stack_type ,"
					+ "l.special,L.flexi_20,L.flexi_40,L.oog_slot_loss,arrival_notice_email order by CASE L.FPOD WHEN 'AEJE1' THEN 1 when 'AEJE1' THEN 2 when 'AEJE3' THEN 3 else 4 END ASC, L.FPOD DESC,L.POL";

			System.out.println("countloading1 :" + getReportData);
			lCargoArrival = jdbcTemplate.query(getReportData, new BeanPropertyRowMapper<>(TdrDetails.class));

//Included on 19-11-2024 
			
			String query = " select distinct to_char(sailing_dt,'dd/mm/yyyy hh24:mi') as saildate from  loading_summary where voyage_id ='" + tdrmlobean.getVoyage() + "'and pol in ("
					+ polCode + ") and port_sequence in (" + polseq + ")";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map<String, Object> values : rows) {
				tdrmlobean.setSaildatewithtime(String.valueOf(values.get("saildate")));
			}

			String query1 = "select count(*) from voyage where voyage_id = '"+ tdrmlobean.getVoyage() + "' and third_party in ('T')";
			int count = jdbcTemplate.queryForObject(query1,new Object[]{},Integer.class);

			if (count > 0) {

				String queryn = "select vp.voyage_id,port_sequence::int,from_port_id,to_char(eta,'dd/mm/yyyy hh24:mi') eta,to_char((eta + interval '1h' * berth_hour + interval '1h' * berth_min),'dd/mm/yyyy hh24:mi') etb from voyage_port vp where VOYAGE_ID ='"
						+ tdrmlobean.getVoyage() + "' and FROM_PORT_ID in (" + polCode
						+ ") and PORT_SEQUENCE::varchar in(" + polseq + ")";
				List<Map<String, Object>> rowss = jdbcTemplate.queryForList(queryn);

				for (Map<String, Object> values : rowss) {
					tdrmlobean.setArrivaldate(String.valueOf(values.get("eta")));
					tdrmlobean.setBerthdate(String.valueOf(values.get("etb")));
				}

			} else {

				String queryn = "select voyage_id,to_port,port_sequence,to_char(vessel_arrived_harbour,'dd/mm/yyyy hh24:mi') eta,to_char(berthed,'dd/mm/yyyy hh24:mi') etb from vessel_arrival_hdr vah where VOYAGE_ID ='"
						+ tdrmlobean.getVoyage() + "' and to_port in (" + polCode + ") and PORT_SEQUENCE::varchar in("
						+ polseq + ")";
				List<Map<String, Object>> rowss = jdbcTemplate.queryForList(queryn);

				for (Map<String, Object> values : rowss) {
					tdrmlobean.setArrivaldate(String.valueOf(values.get("eta")));
					tdrmlobean.setBerthdate(String.valueOf(values.get("etb")));
				}

			}

			// END

			resultBean.setiTdrDetails(lCargoArrival);
			resultBean.setItdrMloBean(tdrmlobean);

		} catch (Exception e) {
			resultBean.setMessage("failure");
			e.printStackTrace();

		}

		return resultBean;
	}

	@Override
	public TdrMloResultBean getviewcargoArrival(TdrMloBean tdrmlobean) {
		TdrMloResultBean resultBean = new TdrMloResultBean();

		List<TdrDetails> lCargoArrival = new ArrayList<>();
		String pol = "", port = "", whereCond = "", getReportData = "", whereCond1 = "", whereCond2 = "", whereCondnew = "", whereCond3 = "";
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String portSeq = "", polseq = "", polCode = "", podseq = "", podCode = "";

		StringBuilder polseqBuilder = new StringBuilder();
		StringBuilder polCodeBuilder = new StringBuilder();
		StringBuilder podseqBuilder = new StringBuilder();
		StringBuilder podCodeBuilder = new StringBuilder();
		try {

			if (!CommonExcelUtils.checkEmptyString(tdrmlobean.getPol()).equalsIgnoreCase("")) {
				String[] pollist = tdrmlobean.getPol().split(",");
				for (int i = 0; i < pollist.length; i++) {
					String[] polg = pollist[i].split("-");

					polseqBuilder.append("'").append(polg[0].trim()).append("',");
					polCodeBuilder.append("'").append(polg[1].trim()).append("',");

					polseq = polseqBuilder.toString();
					if (polseq.length() > 0) {
						polseq = polseq.substring(0, polseq.length() - 1);
					}

					polCode = polCodeBuilder.toString();
					if (polCode.length() > 0) {
						polCode = polCode.substring(0, polCode.length() - 1);
					}

				}

			}

			if (!CommonExcelUtils.checkEmptyString(tdrmlobean.getPort()).equalsIgnoreCase("")) {
				String[] pollist = tdrmlobean.getPort().split(",");
				for (int i = 0; i < pollist.length; i++) {
					String[] pod = pollist[i].split("-");

					podseqBuilder.append("'").append(pod[0].trim()).append("',");
					podCodeBuilder.append("'").append(pod[1].trim()).append("',");

					podseq = podseqBuilder.toString();
					if (podseq.length() > 0) {
						podseq = podseq.substring(0, podseq.length() - 1);
					}

					podCode = podCodeBuilder.toString();
					if (podCode.length() > 0) {
						podCode = podCode.substring(0, podCode.length() - 1);
					}
				}

			}

			if (!"".equalsIgnoreCase(checkNullString(tdrmlobean.getPortIsoCode()))) {
				whereCond1 += "AND  l.POD in (" + tdrmlobean.getPortIsoCode() + ")";

			} else if (!("").equals(tdrmlobean.getPort())) {
				whereCond1 += " AND l.POD in (" + podCode + ") and l.pod_seq::text in (" + podseq + ")";

			}

			if (!("").equals(pol)) {
				whereCondnew += " AND l.pol in (" + polCode + ") and l.port_sequence in (" + polseq + ")";

			}

			if (userDetail.getUserPortStr() != null && !userDetail.getUserPortStr().trim().isEmpty() && !userDetail.getUserPortStr().equals("''")) {

				whereCond3 += " AND (L.pol in (" + userDetail.getUserPortStr() + ") or L.pod in (" + userDetail.getUserPortStr() + ") or L.fpod in (" + userDetail.getUserPortStr()
						+ ")) ";
			}

			getReportData = " SELECT true as original,L.loading_id  as loadingid,mlo_name as mlo ,mlo_short_name mloShortName,to_char(L.CREATED_DT,'dd/mm/yyyy') book_req_dt,L.POL as pol,L.FPOD as fpod,l.remarks as remarks,  "
					+ " L.M20 as M20,L.D20 as D20,L.OOG20 as OOG20,L.R20 AS R20,L.RI20 AS RI20,L.M40 AS M40,L.D40 AS D40,L.OOG40 AS OOG40,L.R40 AS R40,L.RI40 AS RI40,  "
					+ " L.M45 AS M45,L.D45 AS D45, L.imco_20 as imco20,L.imco_40 as imco40,L.flexi_20 as flexi20,L.flexi_40 as flexi40,L.oog_slot_loss as slotloss,sum(L.M20+L.D20+L.R20+l.OOG20+L.RI20+L.imco_20 +L.flexi_20) AS SUM20 ,SUM(L.M40+L.D40+L.R40+L.OOG40+L.RI40+L.M45+L.D45+L.imco_40+L.flexi_40) AS SUM40,  "
					+ " SUM(L.M45+L.D45) AS SUM45 ,sum(L.M20+L.D20+L.R20+L.OOG20+L.RI20+L.imco_20+L.flexi_20 )+SUM(L.M40+L.D40+L.R40+L.OOG40+L.RI40+L.M45+L.D45+L.imco_40+L.flexi_40)*2 as teus,MLO_BOOKING_EMAIL as mloemail,get_company(l.SLOT_CODE) slot,get_company(l.SUBSLOT) subSlot "
					+ " ,l.stack_type as stack,l.special as special,arrival_notice_email  as tdremail FROM LOADING_summary L,mlo_master WHERE  L.SLOT_code='BA1000'  AND  l.mlo=mlo_code   "
					+ " and   approved_by  is not null and L.VOYAGE_ID= '" + tdrmlobean.getVoyage() + "'  " + whereCond1 + whereCond + whereCond2 + whereCond3 + whereCondnew
					+ " group by "
					+ " L.loading_id,mlo_name,L.POL,L.FPOD ,l.remarks,L.M20,L.D20,L.OOG20,L.R20,L.RI20,L.M40,L.D40,L.OOG40,L.R40,L.RI40,L.M45,L.D45, L.imco_20,L.imco_40,MLO_BOOKING_EMAIL,l.SLOT_CODE,l.SUBSLOT ,L.CREATED_DT,mlo_short_name,l.stack_type ,l.special,L.flexi_20,L.flexi_40,L.oog_slot_loss,arrival_notice_email order by CASE L.FPOD WHEN 'AEJE1' THEN 1 when 'AEJE1' THEN 2 when 'AEJE3' THEN 3 else 4 END ASC, L.FPOD DESC,L.POL";

			System.out.println("countloading :" + getReportData);
			lCargoArrival = jdbcTemplate.query(getReportData, new BeanPropertyRowMapper<>(TdrDetails.class));

           //Included on 19-11-2024 

			String query1 = "select count(*) from voyage where voyage_id = '"+ tdrmlobean.getVoyage() + "' and third_party in ('T')";
			int count = jdbcTemplate.queryForObject(query1,new Object[]{},Integer.class);

			if (count > 0) {

				String queryn = "select vp.voyage_id,port_sequence::int,from_port_id,to_char(eta,'dd/mm/yyyy hh24:mi') eta,to_char((eta + interval '1h' * berth_hour + interval '1h' * berth_min),'dd/mm/yyyy hh24:mi') etb from voyage_port vp where VOYAGE_ID ='"
						+ tdrmlobean.getVoyage() + "' and FROM_PORT_ID in (" + polCode
						+ ") and PORT_SEQUENCE::varchar in(" + polseq + ")";
				List<Map<String, Object>> rowss = jdbcTemplate.queryForList(queryn);

				for (Map<String, Object> values : rowss) {
					tdrmlobean.setArrivaldate(String.valueOf(values.get("eta")));
					tdrmlobean.setBerthdate(String.valueOf(values.get("etb")));
				}

			} else {

				String queryn = "select voyage_id,to_port,port_sequence,to_char(vessel_arrived_harbour,'dd/mm/yyyy hh24:mi') eta,to_char(berthed,'dd/mm/yyyy hh24:mi') etb from vessel_arrival_hdr vah where VOYAGE_ID ='"
						+ tdrmlobean.getVoyage() + "' and to_port in (" + polCode + ") and PORT_SEQUENCE::varchar in("
						+ polseq + ")";
				List<Map<String, Object>> rowss = jdbcTemplate.queryForList(queryn);

				for (Map<String, Object> values : rowss) {
					tdrmlobean.setArrivaldate(String.valueOf(values.get("eta")));
					tdrmlobean.setBerthdate(String.valueOf(values.get("etb")));
				}

			}

			// END

			resultBean.setiTdrDetails(lCargoArrival);
			resultBean.setItdrMloBean(tdrmlobean);
		} catch (Exception e) {
			resultBean.setMessage("failure");
			e.printStackTrace();

		}

		return resultBean;
	}

	public String checkNullString(String value) {
		try {
			value = value == null || value.equalsIgnoreCase("null") ? "" : value;
		} catch (Exception e) {

			return value;
		}

		return value;
	}

	@Override
	public List<TdrMloBean> getslotmsghdr(String voyage, String mloName, TdrDetails userArrivalNotice) {
		List<TdrMloBean> lTdrMloBean = new ArrayList<>();
		List<TdrMloBean> objSlotdtllist = new ArrayList<>();
		try {
			String blNo = "", cust = "", pol = "", pod = "", stack = "";
			String query = " select book_dtl_id,loading_id,bl_no,'" + voyage + "'  as voyage_id, "
					+ " a.pol pol,a.pod pod,a.fpod fpod,a.mlo mlo,slot,a.subslot subslot,nullif(stack,'') stack,trim(loading_summary.port_sequence)  port_sequence "
					+ " from booking_request_detail a left join loading_summary using (book_dtl_id) "
					+ "	left join bill_of_lading_hdr on loading_id=loading_no where bl_no='" + userArrivalNotice.getBlno() + "'  ";

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);
			for (Map row : rows) {

				blNo = checkNullString((String) row.get("bl_no"));
				stack = checkNullString((String) row.get("stack"));
				String tdrmsgquery = InvoiceQueryUtil.slotmessage_hdr + "  voyage_no='" + voyage + "' and pol='" + checkNullString((String) row.get("pol")) + "' and mlo_code='"
						+ checkNullString((String) row.get("mlo")) + "'";

				if (!"".equalsIgnoreCase(blNo)) {
					objSlotdtllist = jdbcTemplate.query(tdrmsgquery + " and BILL_NO = '" + blNo + "'", new BeanPropertyRowMapper<>(TdrMloBean.class));
				}

				if (objSlotdtllist.size() == 0) {

					if (!checkNullString((String) row.get("fpod")).equals("-")) {
						tdrmsgquery = tdrmsgquery + " and POD = '" + checkNullString((String) (row.get("fpod"))) + "'";
					} else {
						tdrmsgquery = tdrmsgquery + " and POD = '" + checkNullString((String) row.get("pod")) + "'";
					}

					tdrmsgquery = tdrmsgquery + " and inv.PORT_SEQUENCE  = '" + checkNullString((String) row.get("port_sequence")) + "'";

					if (!checkNullString((String) (row.get("slot"))).equals("-")) {
						tdrmsgquery = tdrmsgquery + " and SLOT = '" + checkNullString((String) row.get("slot")) + "'";
					}

					if (!checkNullString((String) row.get("subslot")).equals("-")) {
						tdrmsgquery = tdrmsgquery + " and (SUBSLOT = '" + checkNullString((String) row.get("subslot")) + "' or SUBSLOT is null or SUBSLOT = '')";
					}

					if (!stack.equals("")) {
						if (CommonExcelUtils.checkEmptyString(stack).contains(",")) {
							stack = stack.trim().replaceAll(",", "','").replaceAll("\\s", "");
						}

						tdrmsgquery = tdrmsgquery + " and (STACK_TYPE in ('" + stack + "') or STACK_TYPE is null) ";
					}

					tdrmsgquery = tdrmsgquery + " and BILL_NO is null ";

					objSlotdtllist = jdbcTemplate.query(tdrmsgquery, new BeanPropertyRowMapper<>(TdrMloBean.class));
				}

				lTdrMloBean.addAll(objSlotdtllist);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lTdrMloBean;
	}

	@Override
	public boolean save(TdrMloBean bean) {
		boolean result = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			jdbcTemplate.update(TdrMloQueryUtil.INSERT_EMAIL_BANK_SERVICE, new Object[] { bean.getTypeofMails(),
					bean.getServiceCode(), bean.getEmailId(), userId });
			result = true;
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public boolean update(TdrMloBean bean) {
		boolean result = false;
		String serviceCode = "";
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			if (!bean.getServiceCode().isEmpty() && !bean.getEmailId().isEmpty()) {
				jdbcTemplate.update(TdrMloQueryUtil.UPDATE_EMAIL_BANK_SERVICE, bean.getEmailId(), userId, bean.getServiceCode());
				result = true;

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public List<TdrMloBean> getEmailBankServiceList() {
		List<TdrMloBean> serviceList = new ArrayList<>();
		try {
			serviceList = jdbcTemplate.query(TdrMloQueryUtil.GET_EMAIL_BANK_SERVICE_LIST, new BeanPropertyRowMapper<>(
					TdrMloBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return serviceList;

	}

	@Override
	public List<TdrMloBean> getEmailBankServiceData(TdrMloBean emailBankServiceBean) {
		List<TdrMloBean> emailBankServiceList = new ArrayList<>();
		try {
			String sql = "";
			if (emailBankServiceBean.getServiceCode().isEmpty()) {
				sql = TdrMloQueryUtil.GET_EMAIL_BANK_SERVICE_DATA;
			} else {
				sql = TdrMloQueryUtil.GET_EMAIL_BANK_SERVICE_DATA + " where sector_code='" + emailBankServiceBean.getServiceCode() + "'";
			}
			emailBankServiceList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(TdrMloBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return emailBankServiceList;
	}

	@Override
	public boolean checkduplication(TdrMloBean tdrmlobean) {
		boolean result = false;
		try {

			int count = jdbcTemplate.queryForObject(TdrMloQueryUtil.CHECK_SERVICE, new Object[] { tdrmlobean.getServiceCode() }, Integer.class);
			if (count > 0) {
				result = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public List<TdrMloBean> getServiceList() {
		List<TdrMloBean> serviceList = new ArrayList<>();
		try {
			serviceList = jdbcTemplate.query(TdrMloQueryUtil.GET_SERVICE_LIST, new BeanPropertyRowMapper<>(
					TdrMloBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return serviceList;
	}

	@Override
	public List<LoadingSummaryContainerBean> getViewLoadingSummaryDetails(String voyage, String subSlot) {
		List<LoadingSummaryContainerBean> alResultLoadingSummary = new ArrayList<>();
		List subSlotList = new ArrayList();
		String subSlotS="";
		String finalQuery = "";
		String whereCondition="";
		try {

//			if ("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(subSlot)) || CommonExcelUtils.checkEmptyString(subSlot).isEmpty()) {
//				whereCondition = whereCondition + "subslot like '%' ";
//
//			} else {
//
//				if (subSlot.contains(",")) {
//
//					for (String stempPod : subSlot.split(",")) {
//						subSlotList.add(stempPod);
//					}
//
//					subSlotS = buildCommaSingleQuoteSeparatedString(subSlotList);
//
//					whereCondition = whereCondition + " get_company(subslot) in (" + subSlotS + ") ";
//
//				} else {
//					whereCondition = whereCondition + " get_company(subslot) in ('" + subSlot + "') ";
//				}
//
//			}

			finalQuery = "select * from ( "
					+ " select  lo.voyage_id,lo.LOADING_ID,lo.BOOK_DTL_ID,to_Char(lo.sailing_dt,'dd/MM/yyyy hh24:mi') as SAILING_DT,lo.MLO,get_company(lo.mlo) as mlo_short_name,"
					+ " lo.POL, trim(lo.PORT_SEQUENCE) as PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45,lo.R20,lo.R40,lo.OOG20,lo.OOG40,"
					+ " lo.RI20	,lo.RI40 ,lo.MH40	,lo.DH40	,lo.RH40	,lo.DI20	,lo.DI40	,lo.MI20	,lo.MI40	,lo.FLEXI_20,lo.FLEXI_40 ,lo.NO_OF_TEUS	,"
					+ " lo.TOTAL_WEIGHT	,lo.OOG_SLOT_LOSS	,lo.REMARKS	,lo.WO_NO	,lo.IMCO_20,lo.IMCO_40	,lo.STACK_type	, lo.INCHARGE	,lo.INVOICE_TO	,lo.SHIPMENT	,"
					+ " lo.SHIPPER_id	,lo.BL_GENERATED	,lo.EXVOYAGE	,lo.SLOT_CODE,get_company(lo.SLOT_CODE) as slot_name , lo.LOADING_DT,lo.flag,"
					+ " (coalesce(lo.M20, 0) + coalesce(lo.D20, 0) + coalesce(lo.R20,0) + coalesce(lo.OOG20,0) + coalesce(lo.RI20,0) +  coalesce(FLEXI_20,0) + coalesce(IMCO_20,0)) as total20 , "
					+ " (coalesce(lo.M40, 0) +  coalesce(lo.M45, 0) + coalesce(lo.D40, 0) + coalesce(lo.D45, 0)  + coalesce(lo.R40,0) + coalesce(lo.OOG40,0) + coalesce(lo.RI40,0) + "
					+ " coalesce(FLEXI_40,0) + coalesce(IMCO_40,0))  AS TOTAL40,  to_char(lo.approved_dt,'dd/MM/yyyy hh24:mi') as apprvdDate,lo.SUBSLOT,"
					+ " get_company(lo.SUBSLOT) as SUBSLOT_name,lo.Total_Moves,  lo.special,lo.EXVOYAGE,lo.BILLING_TERMS from loading_summary lo "
					+ " where voyage_id= '" + voyage + "'  and get_port_iso(pol) in ('AEJEA') and  (flag::integer) > 1 "
					+ " AND lo.approved_by is not null AND lo.approved_dt is not null )t  order by  PORT_SEQUENCE, pol, pod, mlo ";
			System.out.println("finalQuery : " + finalQuery);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(finalQuery);
			alResultLoadingSummary = valuesToLoad(rows);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return alResultLoadingSummary;
	}

	
	public static <T> String buildCommaSingleQuoteSeparatedString(Collection<T> values) {
		String[] str = values.toArray(new String[values.size()]);
		ArrayList<String> strList = new ArrayList<>();
		for (String k : str)
			strList.add("'" + k + "'");
		StringBuilder result = new StringBuilder();
		for (String val : strList) {
			result.append(val);
			result.append(",");
		}
		return result.substring(0, result.length() - 1);
	}

	private List<LoadingSummaryContainerBean> valuesToLoad(List<Map<String, Object>> rows ) {
		List<LoadingSummaryContainerBean> alResultLoadingSummary = new ArrayList<>();
		LoadingSummaryContainerBean objLoadingSummaryBean = null;
		if (rows.size() != 0) {
			for (Map<String, Object> row : rows) {
				objLoadingSummaryBean = new LoadingSummaryContainerBean();
				objLoadingSummaryBean.setDefaultcheckBoxId(false);
				 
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

}
