package com.feedertech.operations.vesselreport.noonReport;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailDAO;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceDao;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceService;

@Repository
@Transactional
public class NoonReportDaoImpl implements NoonReportDao {
	//private final static Logger LOGGER = LoggerFactory.getLogger(NoonReportDaoImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	GeneralInvoiceDao generalInvoiceDao;
	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	AgencyTariffDetailDAO agencyTariffDetailDAO;
	
	@Autowired
	GeneralInvoiceService objGeneralInvoiceService;


	@Override
	public NoonReportResultBean getNoonReportList(NoonReportBean bean, boolean isAgent, String userPort) {
		NoonReportResultBean resultBean = new NoonReportResultBean();
		List<NoonReportBean> list = new ArrayList<>();
		try {
			list = jdbcTemplate.query(NoonReportQueryUtil.noonReport_List,new BeanPropertyRowMapper<>(NoonReportBean.class));
			resultBean.setNoonReportList(list);
			resultBean.setMessage("success");
		} catch (Exception e) {
			resultBean.setMessage("failure");
			//LOGGER.error("Error in ", e);
		}
		return resultBean;
	}

	@Override
	public NoonReportBean geteditNoonReport(String noonid) {
		NoonReportBean bean = null;
		try {
			bean = editNoonReportHeader(noonid);
		} catch (Exception ex) {
			ex.printStackTrace();
			throw ex;
		}
		return bean;
	}

	private NoonReportBean editNoonReportHeader(String noonid) {
		NoonReportBean bean = null;
		try {
			Map<String, Object> map = jdbcTemplate.queryForMap(NoonReportQueryUtil.get_noon_report_by_id, Integer.parseInt(noonid));

			if (map != null) {
				bean = new NoonReportBean();
				if (map.get("mailDate") != null) {
					bean.setMailDate(map.get("mailDate").toString().trim());
				}
				if (map.get("mailSubject") != null) {
					bean.setMailSubject(map.get("mailSubject").toString().trim());
				}
				if (map.get("voyageId") != null) {
					bean.setVoyageId(map.get("voyageId").toString().trim());
				}
				if (map.get("fromMailID") != null) {
					bean.setFromMailID(map.get("fromMailID").toString().trim());
				}
				if (map.get("toMailID") != null) {
					bean.setToMailID(map.get("toMailID").toString().trim());
				}
				if (map.get("reportDate") != null) {
					bean.setReportDate(map.get("reportDate").toString().trim());
				}
				if (map.get("latitude") != null) {
					bean.setLatitude(map.get("latitude").toString().trim());
				}
				if (map.get("longitude") != null) {
					bean.setLongitude(map.get("longitude").toString().trim());
				}
				if (map.get("hrsSeaPassLastNoon") != null) {
					bean.setHrsSeaPassLastNoon(Double.valueOf(map.get("hrsSeaPassLastNoon").toString().trim()));
				}
				if (map.get("averageSpeed") != null) {
					bean.setAverageSpeed(Double.valueOf(map.get("averageSpeed").toString().trim()));
				}
				if (map.get("distanceCovered") != null) {
					bean.setDistanceCovered(Double.valueOf(map.get("distanceCovered").toString().trim()));
				}
				if (map.get("distanceRemaining") != null) {
					bean.setDistanceRemaining(Double.valueOf(map.get("distanceRemaining").toString().trim()));
				}
				if (map.get("foROBinMT") != null) {
					bean.setFoROBinMT(Double.valueOf(map.get("foROBinMT").toString().trim()));
				}
				if (map.get("foConsumptioninMT") != null) {
					bean.setFoConsumptioninMT(Double.valueOf(map.get("foConsumptioninMT").toString().trim()));
				}
				if (map.get("windDirection") != null) {
					bean.setWindDirection(map.get("windDirection").toString().trim());
				}
				if (map.get("seaCondtion") != null) {
					bean.setSeaCondtion(map.get("seaCondtion").toString().trim());
				}
				if (map.get("etaNextPort") != null) {
					bean.setEtaNextPort(map.get("etaNextPort").toString().trim());
				}
				if (map.get("etaDateTime") != null) {
					bean.setEtaDateTime(map.get("etaDateTime").toString().trim());
				}
				if (map.get("fwROBinMT") != null) {
					bean.setFwROBinMT(Double.valueOf(map.get("fwROBinMT").toString().trim()));
				}
				if (map.get("fwConsumptioninMT") != null) {
					bean.setFwConsumptioninMT(Double.valueOf(map.get("fwConsumptioninMT").toString().trim()));
				}
				if (map.get("doROBinMT") != null) {
					bean.setDoROBinMT(Double.valueOf(map.get("doROBinMT").toString().trim()));
				}
				if (map.get("doConsumptioninMT") != null) {
					bean.setDoConsumptioninMT(Double.valueOf(map.get("doConsumptioninMT").toString().trim()));
				}
				if (map.get("scavengePressTemp") != null) {
					bean.setScavengePressTemp(map.get("scavengePressTemp").toString().trim());
				}
				if (map.get("fuelIndexECR") != null) {
					bean.setFuelIndexECR(Double.valueOf(map.get("fuelIndexECR").toString().trim()));
				}
				if (map.get("powerECR") != null) {
					bean.setPowerECR(Double.valueOf(map.get("powerECR").toString().trim()));
				}
				if (map.get("ccpPitch") != null) {
					bean.setCcpPitch(Double.valueOf(map.get("ccpPitch").toString().trim()));
				}
				if (map.get("slip") != null) {
					bean.setSlip(map.get("slip").toString().trim());
				}
				if (map.get("noOfAUXengineFirst") != null) {
					bean.setNoOfAUXengineFirst(Double.valueOf(map.get("noOfAUXengineFirst").toString().trim()));
				}
				if (map.get("noOfAUXengineHRSFirst") != null) {
					bean.setNoOfAUXengineHRSFirst(Double.valueOf(map.get("noOfAUXengineHRSFirst").toString().trim()));
				}
				if (map.get("noOfAUXengineSecond") != null) {
					bean.setNoOfAUXengineSecond(Double.valueOf(map.get("noOfAUXengineSecond").toString().trim()));
				}
				if (map.get("rpm") != null) {
					bean.setRpm(Double.valueOf(map.get("rpm").toString().trim()));
				}
				if (map.get("ownerID") != null) {
					bean.setOwnerID(Double.valueOf(map.get("ownerID").toString().trim()));
				}
				if (map.get("companyCode") != null) {
					bean.setCompanyCode(map.get("companyCode").toString().trim());
				}
				if (map.get("noOfAUXengineThird") != null) {
					bean.setNoOfAUXengineThird(Double.valueOf(map.get("noOfAUXengineThird").toString().trim()));
				}
				if (map.get("noOfAUXengineHRSThird") != null) {
					bean.setNoOfAUXengineHRSThird(Double.valueOf(map.get("noOfAUXengineHRSThird").toString().trim()));
				}
				if (map.get("voyagetrim") != null) {
					bean.setVoyagetrim(map.get("voyagetrim").toString().trim());
				}
				if (map.get("noOfAUXengineHRSFourth") != null) {
					bean.setNoOfAUXengineHRSFourth(Double.valueOf(map.get("noOfAUXengineHRSFourth").toString().trim()));
				}
				if (map.get("noOfAUXengineConsFourth") != null) {
					bean.setNoOfAUXengineConsFourth(Double.valueOf(map.get("noOfAUXengineConsFourth").toString().trim()));
				}
				if (map.get("noOfAUXengineLoadFourth") != null) {
					bean.setNoOfAUXengineLoadFourth(Double.valueOf(map.get("noOfAUXengineLoadFourth").toString().trim()));
				}
				if (map.get("seaCondition") != null) {
					bean.setSeaCondition(map.get("seaCondition").toString().trim());
				}
				if (map.get("mgoConsumptioninMT") != null) {
					bean.setMgoConsumptioninMT(Double.valueOf(map.get("mgoConsumptioninMT").toString().trim()));
				}
				if (map.get("mgoROBinMT") != null) {
					bean.setMgoROBinMT(Double.valueOf(map.get("mgoROBinMT").toString().trim()));
				}
				if (map.get("lsmgoConsumptioninMT") != null) {
					bean.setLsmgoConsumptioninMT(Double.valueOf(map.get("lsmgoConsumptioninMT").toString().trim()));
				}
				if (map.get("lsmgoROBinMT") != null) {
					bean.setLsmgoROBinMT(Double.valueOf(map.get("lsmgoROBinMT").toString().trim()));
				}
				if (map.get("presentSpeed") != null) {
					bean.setPresentSpeed(Double.valueOf(map.get("presentSpeed").toString().trim()));
				}
				if (map.get("currentDirection") != null) {
					bean.setCurrentDirection(map.get("currentDirection").toString().trim());
				}
				if (map.get("currentSpeed") != null) {
					bean.setCurrentSpeed(Double.valueOf(map.get("currentSpeed").toString().trim()));
				}
				if (map.get("fwProduction") != null) {
					bean.setFwProduction(Double.valueOf(map.get("fwProduction").toString().trim()));
				}
				if (map.get("scavengeTemp") != null) {
					bean.setScavengeTemp(Double.valueOf(map.get("scavengeTemp").toString().trim()));
				}
				if (map.get("noOfAUXengineConsFirst") != null) {
					bean.setNoOfAUXengineConsFirst(Double.valueOf(map.get("noOfAUXengineConsFirst").toString().trim()));
				}
				if (map.get("noOfAUXengineLoadFirst") != null) {
					bean.setNoOfAUXengineLoadFirst(Double.valueOf(map.get("noOfAUXengineLoadFirst").toString().trim()));
				}
				if (map.get("noOfAUXengineConsSecond") != null) {
					bean.setNoOfAUXengineConsSecond(Double.valueOf(map.get("noOfAUXengineConsSecond").toString().trim()));
				}
				if (map.get("noOfAUXengineLoadSecond") != null) {
					bean.setNoOfAUXengineLoadSecond(Double.valueOf(map.get("noOfAUXengineLoadSecond").toString().trim()));
				}
				if (map.get("noOfAUXengineConsThird") != null) {
					bean.setNoOfAUXengineConsThird(Double.valueOf(map.get("noOfAUXengineConsThird").toString().trim()));
				}
				if (map.get("noOfAUXengineLoadThird") != null) {
					bean.setNoOfAUXengineLoadThird(Double.valueOf(map.get("noOfAUXengineLoadThird").toString().trim()));
				}
				if (map.get("liveReefer") != null) {
					bean.setLiveReefer(Double.valueOf(map.get("liveReefer").toString().trim()));
				}
				if (map.get("ballastMT") != null) {
					bean.setBallastMT(Double.valueOf(map.get("ballastMT").toString().trim()));
				}
				if (map.get("cargoMT") != null) {
					bean.setCargoMT(Double.valueOf(map.get("cargoMT").toString().trim()));
				}
				if (map.get("displacement") != null) {
					bean.setDisplacement(Double.valueOf(map.get("displacement").toString().trim()));
				}
				if (map.get("draftFWD") != null) {
					bean.setDraftFWD(Double.valueOf(map.get("draftFWD").toString().trim()));
				}
				if (map.get("draftAft") != null) {
					bean.setDraftAft(Double.valueOf(map.get("draftAft").toString().trim()));
				}
				if (map.get("runningAE") != null) {
					bean.setRunningAE(map.get("runningAE").toString().trim());
				}
				if (map.get("direction") != null) {
					bean.setDirection(map.get("direction").toString().trim());
				}
			}
		} catch (Exception e) {
			throw e;
		}
		return bean;
	}
	

	@Override
	public ResultSet getNoonRptRs() throws SQLException {

		Connection connection = null;
		ResultSet result = null;
		String filterQuery = NoonReportQueryUtil.get_noon_report;


		try {

			connection = jdbcTemplate.getDataSource().getConnection();
			
			Statement stmt = connection.createStatement();
			result = stmt.executeQuery(filterQuery);

		} catch (SQLException sqle) {
			sqle.printStackTrace();
			throw sqle;
		}finally {
			if (connection != null)
				try {
					connection.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}
		return result;

	}

	
}
