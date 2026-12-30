package com.feedertech.salesmktg.porttariffDetails;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.estimates.Estimates;
import com.feedertech.finance.controlscreen.estimates.EstimatesDAO;
import com.feedertech.finance.controlscreen.estimates.EstimatesDtlBean;
import com.feedertech.finance.controlscreen.estimates.EstimatesQueryUtil;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingBean;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingQueryUtil;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingService;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operation.report.voyageCosting.VoyageCostingQueryUtil;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryQueryUtil;
import com.feedertech.operations.vesselreport.weeklyperformance.WeeklyPerformanceDAO;

@Repository
public class PortTariffDetailsDAOImpl implements PortTariffDetailsDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PortTariffDetailsDAOImpl.class);
	@Autowired
	@Qualifier("dataSource")
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	@Autowired
	EstimatesDAO  estimatesDAO;
	
	@Autowired
	WeeklyPerformanceDAO weeklyPerformanceDao;
	
	@Autowired
	private DisbursementAccountingService disbursementAccountingService;
	
	final DecimalFormat dfNew = new DecimalFormat("0.00");

	@Override
	public List<PortTariffDetailsBean> getVessel(String formCode, String userId) {
		List<PortTariffDetailsBean> lPortTariffDetailsBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lPortTariffDetailsBean = jdbcTemplate.query(PortTariffDetailsQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<>(
					PortTariffDetailsBean.class), formCode, userId);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lPortTariffDetailsBean;
	}

	@Override
	public List<PortTariffDetailsBean> getVoyage(String vessel) {
		List<PortTariffDetailsBean> lPortTariffDetailsBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_VOYAGE, new Object[] { vessel });

			for (Map row : rows) {
				PortTariffDetailsBean bean = new PortTariffDetailsBean();
				bean.setId((String) row.get("voyageCode"));
				bean.setText((String) row.get("voyageCode"));
				bean.setVoyageCode((String) row.get("voyageCode"));
				bean.setVessel(vessel);
				lPortTariffDetailsBean.add(bean);

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lPortTariffDetailsBean;
	}

	@Override
	public List<PortTariffDetailsBean> getPort(String voyage) {
		List<PortTariffDetailsBean> lPortTariffDetailsBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_PORT, new Object[] { voyage });

			for (Map row : rows) {
				PortTariffDetailsBean bean = new PortTariffDetailsBean();
				bean.setId(String.valueOf(row.get("portseq")) + "-" + (String) row.get("portCode"));
				bean.setText(String.valueOf(row.get("portseq")) + "-" + (String) row.get("portCode"));
				bean.setPortCode((String) row.get("portCode"));
				bean.setPortseq(String.valueOf(row.get("portseq")));
				lPortTariffDetailsBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lPortTariffDetailsBean;
	}
	
	@Override
	public List<PortTariffDetailsBean> getVesselNew(String formCode, String userId) {
		List<PortTariffDetailsBean> lPortTariffDetailsBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lPortTariffDetailsBean = jdbcTemplate.query(PortTariffDetailsQueryUtil.GET_VESSEL_New, new BeanPropertyRowMapper<>(
					PortTariffDetailsBean.class) );
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lPortTariffDetailsBean;
	}

	@Override
	public List<PortTariffDetailsBean> getVoyageNew(String vessel) {
		List<PortTariffDetailsBean> lPortTariffDetailsBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_VOYAGE_New, new Object[] { vessel });

			for (Map row : rows) {
				PortTariffDetailsBean bean = new PortTariffDetailsBean();
				bean.setId((String) row.get("voyageCode"));
				bean.setText((String) row.get("voyageCode"));
				bean.setVoyageCode((String) row.get("voyageCode"));
				bean.setVessel(vessel);
				lPortTariffDetailsBean.add(bean);

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lPortTariffDetailsBean;
	}

	@Override
	public List<PortTariffDetailsBean> getPortNew(String voyage) {
		List<PortTariffDetailsBean> lPortTariffDetailsBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_PORT, new Object[] { voyage });

			for (Map row : rows) {
				PortTariffDetailsBean bean = new PortTariffDetailsBean();
				bean.setId(String.valueOf(row.get("portseq")) + "-" + (String) row.get("portCode"));
				bean.setText(String.valueOf(row.get("portseq")) + "-" + (String) row.get("portCode"));
				bean.setPortCode((String) row.get("portCode"));
				bean.setPortseq(String.valueOf(row.get("portseq")));
				lPortTariffDetailsBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lPortTariffDetailsBean;
	}


	@Override
	public List<PortTariffDetailsBean> getPortSeq(String voyage, String port) {
		List<PortTariffDetailsBean> lPortTariffDetailsBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lPortTariffDetailsBean = jdbcTemplate.query(PortTariffDetailsQueryUtil.GET_PORTSEQ, new Object[] { voyage, port },
					new BeanPropertyRowMapper<>(PortTariffDetailsBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lPortTariffDetailsBean;
	}

	@Override
	public boolean insertPortTariff(PortTariffDetailsBean bean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean exist = false;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int portseq = 0;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.CHECK_DUPLICATION, new Object[] {
					convertNullString(bean.getVoyageCode()).trim(), convertNullString(bean.getPortseq()).trim() });
			for (Map row : rows) {

				portseq = Integer.parseInt(String.valueOf(row.get("PORT_SEQUENCE")).trim());
			}
			String userId = userDetails.getUserId();
			if (portseq == 0) {

				String tariffcode = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.TARIFF_CODE, String.class);

				jdbcTemplate.update(
						PortTariffDetailsQueryUtil.INSERT_TARIFF_HDR,
						new Object[] { tariffcode, bean.getPortCode(), bean.getVesselCode(), bean.getVoyageCode(),
								Integer.parseInt(bean.getPortseq().trim()), bean.getExchangeRate(), 0.0, 0.0, bean.getArrivalDate(),
								bean.getDepartureDate(), bean.getBerthedDate(), bean.getGRT(), bean.getNRT(), bean.getLOA(), bean.getNOMOVES(),
								bean.getHATCHCOVER(), convertIntString(bean.getTugBerthNo()), convertIntString(bean.getTugUnberthNo()), bean.getTugHrsBerth(), bean.getTugHrsUnberth(),
								bean.getLOADTONS(), bean.getDISTONS(), bean.getGEARBOX(), bean.getNOHRS(), userId });

				bean.setTariffCode(tariffcode);
				UserLog userLog = userlogDao.userLogForInsert(bean, tariffcode, userDetails.getUserId());
				auditLogDao.auditLogForInsert(bean, userLog, null);
				calcTariffUpdate(bean);
				exist = true;
			}

		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
e.printStackTrace();
		}
		return exist;

	}

	@Override
	public boolean insertPortTariffCalc(PortTariffDetailsBean bean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean exist = false;
		try {
			String userId = userDetails.getUserId();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		/*	String tcode = "";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.CHECK_DUPLICATION_New,
					new Object[] { convertNullString(bean.getVoyageCode()).trim(), convertNullString(bean.getPortCode()).trim() });
			for (Map row : rows) {

				tcode = String.valueOf(row.get("tariff_code")).trim();
			}
			
			if ("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(tcode))) {*/

				String tariffcode = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.TARIFF_CODE_CALC_NEW, String.class);

				jdbcTemplate.update(PortTariffDetailsQueryUtil.INSERT_TARIFF_HDR_New,
						new Object[] { tariffcode, bean.getPortCode(), bean.getVesselCode().toUpperCase() , bean.getVoyageCode().toUpperCase(), null, bean.getExchangeRate(), 0.0, 0.0, bean.getArrivalDate(),
								bean.getDepartureDate(), bean.getBerthedDate(), bean.getGRT(), bean.getNRT(), bean.getLOA(), bean.getNOMOVES(), bean.getHATCHCOVER(),
								 bean.getTugBerthNo() ,  bean.getTugUnberthNo() , bean.getTugHrsBerth(), bean.getTugHrsUnberth(),
								bean.getLOADTONS(), bean.getDISTONS(), bean.getGEARBOX(), bean.getNOHRS(), bean.getTUGHRS(),  userId });
				Double totallocal = Double.parseDouble(new DecimalFormat("##.##").format(bean.getTotal()));
				Double totalusd = Double.parseDouble(new DecimalFormat("##.##").format(bean.getTotalUsd()));

				jdbcTemplate.update(PortTariffDetailsQueryUtil.CALC_TARIFF_VALUE_New, new Object[] { totallocal, totalusd,tariffcode});

				bean.setTariffCode(tariffcode);
				UserLog userLog = userlogDao.userLogForInsert(bean, tariffcode, userDetails.getUserId());
				auditLogDao.auditLogForInsert(bean, userLog, null);
				// calcTariffUpdateNew(bean);
			/*	exist = true;
			}*/

		} catch (Exception e) {
			////LOGGER.error("Error in ", e);
			e.printStackTrace();
		}
		return exist;

	}
	
	@Override
	public boolean  savePortCostRefreshdetails(List<PortTariffDetailsBean> objlist) {
		try{
			
	JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	UserDetail userDetails =null;

		//jdbcTemplate.update(PortTariffDetailsQueryUtil.DELETE_TARIFF_VESSEL, new Object[] { vessel, voyage });

		for(PortTariffDetailsBean bean:objlist){
		
			jdbcTemplate.update(
					PortTariffDetailsQueryUtil.INSERT_PORT_COST_REFRESH,new Object[] {bean.getVessel(), bean.getVoyage(),bean.getStartTime(),bean.getEndTime()});
	
	 }
		}catch(Exception e){
			e.printStackTrace();
			return false;
		}
		// TODO Auto-generated method stub
		return true;
	}
	
	

	@Override
	public boolean  refreshdata(List<PortTariffDetailsBean> objlist,String vessel,String voyage) {
		try{
			
		
	JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	UserDetail userDetails =null;
	String userId ="M001";
	/*if(SecurityContextHolder.getContext().getAuthentication().getPrincipal()!=null){
		userDetails   = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		userId = userDetails.getUserId();
	}*/
	
		jdbcTemplate.update(PortTariffDetailsQueryUtil.DELETE_TARIFF_VESSEL, new Object[] { vessel, voyage });
	
		  
		
		int i=0;
		for(PortTariffDetailsBean bean:objlist){
		
			String tariffcode = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.TARIFF_CODE, String.class);
			tariffcode=tariffcode+i;
			
			
			if("RITA-0003".equalsIgnoreCase(voyage) && "AEJE1".equalsIgnoreCase(bean.getPortCode()) && "1".equalsIgnoreCase(bean.getPortseq().trim())){
				
				 bean.setTotalUsd(7176);
				 
			 }
			
			 if("CHAR-0003".equalsIgnoreCase(voyage) && "INCOK".equalsIgnoreCase(bean.getPortCode()) && "8".equalsIgnoreCase(bean.getPortseq().trim()) ){
				 
			 }else if("NVER-0002".equalsIgnoreCase(voyage) && "INCOK".equalsIgnoreCase(bean.getPortCode()) && "5".equalsIgnoreCase(bean.getPortseq().trim())){
				 
			 }else{
				 
				 if(bean.getPortCode().equalsIgnoreCase("IQBGT")){
					 System.out.println(bean.getTotalUsd());
				 }
			 
			jdbcTemplate.update(
					PortTariffDetailsQueryUtil.INSERT_TARIFF_HDR,
					new Object[] { tariffcode, bean.getPortCode(), bean.getVesselCode(), bean.getVoyageCode(),
							Integer.parseInt(bean.getPortseq().trim()), bean.getExchangeRate(),bean.getTotal(), bean.getTotalUsd(), bean.getArrivalDate(),
							bean.getDepartureDate(), bean.getBerthedDate(), bean.getGRT(), bean.getNRT(), bean.getLOA(), bean.getNOMOVES(),
							bean.getHATCHCOVER(), bean.getTugBerthNo(), bean.getTugUnberthNo(), bean.getTugHrsBerth(), bean.getTugHrsUnberth(),
							bean.getLOADTONS(), bean.getDISTONS(), bean.getGEARBOX(), bean.getNOHRS(), userId });
			i++;

		}
	 }
		}catch(Exception e){
			e.printStackTrace();
			return false;
		}
		// TODO Auto-generated method stub
		return true;
	}
	
	
	@Override
	public List<PortTariffDetailsBean> getVoyageCompletedLast15Days() {
		
		 List<PortTariffDetailsBean> voyageList = new ArrayList<>();
		try{
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		
		String query = " set datestyle to DMY" ;
		jdbcTemplate.execute(query);

		voyageList = jdbcTemplate.query(PortTariffDetailsQueryUtil.GET_VOYAGE_LAST_15_DAYS, new Object[] {  },	new BeanPropertyRowMapper<>(PortTariffDetailsBean.class));
	
		}catch(Exception e){
			e.printStackTrace();
		
		}
		// TODO Auto-generated method stub
		return voyageList;
	}
	

	@Override
	public boolean updatePortTariff(PortTariffDetailsBean bean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean exist = false;
		int i = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String userId = userDetails.getUserId();
			jdbcTemplate.update(
					PortTariffDetailsQueryUtil.UPDATE_TARIFF_HDR,
					new Object[] { bean.getExchangeRate(), bean.getTotal(), bean.getTotalUsd(), bean.getArrivalDate(), bean.getDepartureDate(), bean.getBerthedDate(),
							bean.getGRT(), bean.getNRT(), bean.getLOA(), bean.getNOMOVES(), bean.getHATCHCOVER(), convertIntString(bean.getTugBerthNo()),
							convertIntString(bean.getTugUnberthNo()), bean.getTugHrsBerth(), bean.getTugHrsUnberth(), bean.getLOADTONS(), bean.getDISTONS(),
							bean.getGEARBOX(), bean.getNOHRS(), userId , bean.getTariffCode() });
			 
			
			exist = true;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return exist;

	}

	@Override
	public boolean updatePortTariffCalc(PortTariffDetailsBean bean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean exist = false;
		int i = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String userId = userDetails.getUserId();
			jdbcTemplate.update(
					PortTariffDetailsQueryUtil.UPDATE_TARIFF_HDR_Calc,
					new Object[] {   bean.getTotal(), bean.getTotalUsd() ,bean.getGRT(),bean.getNOHRS(),bean.getVesselCode().toUpperCase(), bean.getVoyageCode().toUpperCase(), userId , bean.getTariffCode() });
			 
			
			exist = true;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return exist;

	}
	
	@Override
	public void deletePortTariff(String code) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int i = 0;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<PortTariffDetailsBean> portTariffDetailsBean = editDetails(code);
		jdbcTemplate.update(PortTariffDetailsQueryUtil.DELETE_TARIFF_HDR, new Object[] { code });
		for(PortTariffDetailsBean oldBean : portTariffDetailsBean){
			if(i == 0){
				UserLog userLog = userlogDao.userLogForDelete(oldBean, code, userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldBean, userLog, null);
			}
			i++;
		}
	}
	
	@Override
	public void deletePortTariffNew(String code) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int i = 0;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<PortTariffDetailsBean> portTariffDetailsBean = editDetails(code);
		jdbcTemplate.update(PortTariffDetailsQueryUtil.DELETE_TARIFF_HDR_new, new Object[] { code });
		for(PortTariffDetailsBean oldBean : portTariffDetailsBean){
			if(i == 0){
				UserLog userLog = userlogDao.userLogForDelete(oldBean, code, userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldBean, userLog, null);
			}
			i++;
		}
	}

	private double calcTariffUpdate(PortTariffDetailsBean bean) {

		double totallocal = 0.0;
		double totalusd = 0.0;
		double serviceTax = 0.0, serviceTaxUSD = 0.0;
		try {
			double GRT = bean.getGRT();
			double value = 0.0;

			String currency = "USD";

			String DayOverArrival = "";
			String DayOverSailed = "";
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> overRow = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.CALC_OVER_TIME,
					new Object[] { bean.getBerthedDate(), bean.getDepartureDate(), bean.getBerthedDate(),
					bean.getDepartureDate(), bean.getBerthedDate() });

			for (Map row1 : overRow) {
				DayOverArrival = String.valueOf(row1.get("ArrivalDay"));
				DayOverSailed = String.valueOf(row1.get("SaliedDay"));
			}
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_CHARGETYPE_NEW,
					new Object[] { bean.getPortCode(), bean.getDepartureDate(), bean.getDepartureDate()  });
			for (Map row1 : rows1) {
				double totaldata = 0.0;
				value = 0.0;
				currency = String.valueOf(row1.get("CURRENCY_CODE")).trim();

				boolean chargeFlag = true;

				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_RATEPRICE_NEW,
						new Object[] { row1.get("PORT_TARIFF_SK") });
				for (Map row2 : rows2) {

					if (String.valueOf(row2.get("Type")).trim().equalsIgnoreCase("slab")) {

						if (chargeFlag) {

							if (Double.parseDouble(String.valueOf(row2.get("RANGE_FROM"))) >= GRT
									|| Double.parseDouble(String.valueOf(row2.get("RANGE_TO"))) >= GRT) {
								String calculationStr = String.valueOf(row2.get("CHARGE_PER_UNIT"));

								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT")));

								if (String.valueOf(row2.get("SLAB_ON1")) != null && !String.valueOf(row2.get("SLAB_ON1")).equalsIgnoreCase("null")) {
									double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON1"))) ? Double.parseDouble(String.valueOf(row2
											.get("SLAB_ON1"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON1")), bean.getPortCode());
									calculationStr = calculationStr + " " + "*" + " " + String.valueOf(row2.get("SLAB_ON1"));
									value = value * chargevaule;
								}

								if (String.valueOf(row2.get("SLAB_ON2")) != null && !String.valueOf(row2.get("SLAB_ON2")).equalsIgnoreCase("null")
										&& String.valueOf(row2.get("Operation1")) != null
										&& !String.valueOf(row2.get("Operation1")).equalsIgnoreCase("null")) {
									double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON2"))) ? Double.parseDouble(String.valueOf(row2
											.get("SLAB_ON2"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON2")), bean.getPortCode());

									calculationStr = calculationStr + " " + String.valueOf(row2.get("Operation1")) + " "
											+ String.valueOf(row2.get("SLAB_ON2"));
									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("+"))
										value = value + chargevaule;

									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("*"))
										value = value * chargevaule;

									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("-"))
										value = value - chargevaule;

									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("/"))
										value = value / chargevaule;

									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("%"))
										value = value % chargevaule;

								}

								if (String.valueOf(row2.get("SLAB_ON3")) != null && !String.valueOf(row2.get("SLAB_ON3")).equalsIgnoreCase("null")
										&& String.valueOf(row2.get("Operation3")) != null
										&& !String.valueOf(row2.get("Operation3")).equalsIgnoreCase("null")) {
									double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON3"))) ? Double.parseDouble(String.valueOf(row2
											.get("SLAB_ON3"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON3")), bean.getPortCode());

									calculationStr = calculationStr + " " + String.valueOf(row2.get("Operation3")) + " "
											+ String.valueOf(row2.get("SLAB_ON3"));
									if (String.valueOf(row2.get("Operation3")).trim().equalsIgnoreCase("+"))
										value = value + chargevaule;

									if (String.valueOf(row2.get("Operation3")).trim().equalsIgnoreCase("*"))
										value = value * chargevaule;

									if (String.valueOf(row2.get("Operation3")).trim().equalsIgnoreCase("-"))
										value = value - chargevaule;

									if (String.valueOf(row2.get("Operation3")).trim().equalsIgnoreCase("/"))
										value = value / chargevaule;

									if (String.valueOf(row2.get("Operation3")).trim().equalsIgnoreCase("%"))
										value = value % chargevaule;

								}

								chargeFlag = false;

							} else {

							}

						} else {

						}

					} else if (String.valueOf(row2.get("Type")).trim().equalsIgnoreCase("flat")) {

						String calculationStr = String.valueOf(row2.get("CHARGE_PER_UNIT"));

						value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT")));
						if (String.valueOf(row2.get("SLAB_ON1")) != null && !String.valueOf(row2.get("SLAB_ON1")).equalsIgnoreCase("null")
								&& String.valueOf(row2.get("SLAB_ON2")) != null && !String.valueOf(row2.get("SLAB_ON2")).equalsIgnoreCase("null")
								&& String.valueOf(row2.get("Operation2")) != null && !String.valueOf(row2.get("Operation2")).equalsIgnoreCase("null")
								&& String.valueOf(row2.get("Operation1")) != null && !String.valueOf(row2.get("Operation1")).equalsIgnoreCase("null")) {

							double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON1"))) ? Double.parseDouble(String.valueOf(row2
									.get("SLAB_ON1"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON1")), bean.getPortCode());

							double chargevale2 = isNumeric(String.valueOf(row2.get("SLAB_ON2"))) ? Double.parseDouble(String.valueOf(row2
									.get("SLAB_ON2"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON2")), bean.getPortCode());

							if (String.valueOf(row2.get("Operation2")).trim().equalsIgnoreCase("+"))
								value = chargevaule + chargevale2;

							if (String.valueOf(row2.get("Operation2")).trim().equalsIgnoreCase("*"))
								value = chargevaule * chargevale2;

							if (String.valueOf(row2.get("Operation2")).trim().equalsIgnoreCase("-"))
								value = chargevaule - chargevale2;

							if (String.valueOf(row2.get("Operation2")).trim().equalsIgnoreCase("/"))
								value = chargevaule / chargevale2;

							if (String.valueOf(row2.get("Operation2")).trim().equalsIgnoreCase("%"))
								value = chargevaule % chargevale2;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("+"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) + value;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("*"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) * value;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("-"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) - value;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("/"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) / value;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("%"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) % value;
							System.out.println(chargevaule + "-->" + value);
							calculationStr = calculationStr + " " + String.valueOf(row2.get("Operation1")) + "("
									+ String.valueOf(row2.get("SLAB_ON1")) + " " + String.valueOf(row2.get("Operation2")) + " "
									+ String.valueOf(row2.get("SLAB_ON2")) + ")";
						} else if (String.valueOf(row2.get("SLAB_ON1")) != null && !String.valueOf(row2.get("SLAB_ON1")).equalsIgnoreCase("null")
								&& String.valueOf(row2.get("Operation1")) != null && !String.valueOf(row2.get("Operation1")).equalsIgnoreCase("null")) {
							double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON1"))) ? Double.parseDouble(String.valueOf(row2
									.get("SLAB_ON1"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON1")), bean.getPortCode());

							value = chargevaule;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("+"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) + value;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("*"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) * value;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("-"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) - value;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("/"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) / value;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("%"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) % value;

							System.out.println(chargevaule + "-->" + value);

							calculationStr = calculationStr + " " + String.valueOf(row2.get("Operation1")) + " ("
									+ String.valueOf(row2.get("SLAB_ON1")) + ")";

						}

					}
					if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("BERTHING CHARGES (Overtime- fridays '&' Holidays)")
							&& DayOverArrival.trim().endsWith("FRIDAY")) {
						value = value;
					} else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("BERTHING CHARGES (Overtime- fridays '&' Holidays)")) {
						value = 0;
					} else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("UNBERTH HIRE CHARGES(Overtime- fridays '&' Holidays)")
							&& DayOverSailed.trim().endsWith("FRIDAY")) {
						value = value;
					} else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("UNBERTH HIRE CHARGES(Overtime- fridays '&' Holidays)")) {
						value = 0;
					} else {
						value = value;
					}
				}

				totaldata = totaldata + value;

				double exchangeRate = 1;
				List<Map<String, Object>> rowsex = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GETEXCHANGE_SALINGDATE,
						new Object[] { String.valueOf(row1.get("CURRENCY_CODE")), bean.getDepartureDate() });
				for (Map rows : rowsex) {
					exchangeRate = Double.parseDouble(String.valueOf(rows.get("value")));
					BigDecimal num = truncateDecimal(exchangeRate, 2);
					exchangeRate = num.doubleValue();
				}
				if (bean.getPortCode().trim().equals("AEJE1") || bean.getPortCode().trim().equals("ABU")) {
					exchangeRate = 3.67;
				} else if (bean.getPortCode().trim().equals("SADMM")) {
					exchangeRate = 3.75;
				} else if (bean.getPortCode().trim().equals("BHBAH")) {
					exchangeRate = 0.38;
				} else if (bean.getPortCode().trim().equals("KWSWK") || bean.getPortCode().trim().equals("KWSAA")) {
					exchangeRate = 0.28;
				}
				if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("SRL")) {
					exchangeRate = 3.75;
				} else if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("AED")
						|| String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("ABU")) {
					exchangeRate = 3.67;
				} else if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("BHD")) {
					exchangeRate = 0.377;
				}else if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("IRS")) {
					exchangeRate = 66.65;
				}else if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("ORL")) {
					exchangeRate = 0.38;
				}

				totallocal = totallocal + value;
				totalusd = totalusd + (value / exchangeRate);

			}

			int count = 0;
			int service_tax_per = 0;
			List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.INDIAN_PORT, new Object[] { bean.getPortCode()
					.trim() });
			// lbean.setServicecount(0);
			for (Map row : rows5) {
				count = Integer.parseInt(String.valueOf(row.get("count")) == null || String.valueOf(row.get("count")).equals("null") ? "0" : String
						.valueOf(row.get("count")));
				service_tax_per = Integer.parseInt(String.valueOf(row.get("service_tax")) == null
						|| String.valueOf(row.get("service_tax")).equals("null") ? "0" : String.valueOf(row.get("service_tax")));
			}

			if (count != 0) {
				serviceTax = totallocal * service_tax_per / 100;
				serviceTaxUSD = totalusd * service_tax_per / 100;
			}
			totallocal = totallocal + serviceTax;
			totalusd = totalusd + serviceTaxUSD;

			totallocal = !Double.isNaN(totallocal) ? totallocal : 0.0;
			totalusd = !Double.isNaN(totalusd) ? totalusd : 0.0;

			if ((bean.getPortCode().trim().equals("AEJE1") || bean.getPortCode().trim().equals("AEJE2") || bean.getPortCode().trim().equals("AEJE3") || bean.getPortCode().trim().equals("AEJE4"))) {
				totallocal = Math.round(totallocal);
				totalusd = Math.round(totallocal / 3.67);
			}

			totallocal = Double.parseDouble(new DecimalFormat("##.##").format(totallocal));
			totalusd = Double.parseDouble(new DecimalFormat("##.##").format(totalusd));

			jdbcTemplate.update(PortTariffDetailsQueryUtil.CALC_TARIFF_VALUE, new Object[] { totallocal, totalusd, bean.getTariffCode() });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}

		return totallocal;

	}
	
	private double calcTariffUpdateNew(PortTariffDetailsBean bean) {

		double totallocal = 0.0;
		double totalusd = 0.0;
		double serviceTax = 0.0, serviceTaxUSD = 0.0;
		try {
			double GRT = bean.getGRT();
			double value = 0.0;

			String currency = "USD";

			String DayOverArrival = "";
			String DayOverSailed = "";
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> overRow = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.CALC_OVER_TIME,
					new Object[] { bean.getPilotOnBoard(),bean.getPilotSailing(), bean.getBerthedDate(), bean.getDepartureDate(),
							bean.getBerthedDate(), bean.getDepartureDate(), bean.getBerthedDate()/*bean.getBerthedDate(), bean.getDepartureDate(), bean.getBerthedDate(),
					bean.getDepartureDate(), bean.getBerthedDate()*/ });

			for (Map row1 : overRow) {
				DayOverArrival = String.valueOf(row1.get("ArrivalDay"));
				DayOverSailed = String.valueOf(row1.get("SaliedDay"));
			}
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_CHARGETYPE_NEW,
					new Object[] { bean.getPort(), bean.getDepartureDate(), bean.getDepartureDate()  });
			for (Map row1 : rows1) {
				double totaldata = 0.0;
				value = 0.0;
				currency = String.valueOf(row1.get("CURRENCY_CODE")).trim();

				boolean chargeFlag = true;

				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_RATEPRICE_NEW,
						new Object[] { row1.get("PORT_TARIFF_SK") });
				for (Map row2 : rows2) {

					if (String.valueOf(row2.get("Type")).trim().equalsIgnoreCase("slab")) {

						if (chargeFlag) {

							if (Double.parseDouble(String.valueOf(row2.get("RANGE_FROM"))) >= GRT
									|| Double.parseDouble(String.valueOf(row2.get("RANGE_TO"))) >= GRT) {
								String calculationStr = String.valueOf(row2.get("CHARGE_PER_UNIT"));

								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT")));

								if (String.valueOf(row2.get("SLAB_ON1")) != null && !String.valueOf(row2.get("SLAB_ON1")).equalsIgnoreCase("null")) {
									double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON1"))) ? Double.parseDouble(String.valueOf(row2
											.get("SLAB_ON1"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON1")), bean.getPort());
									calculationStr = calculationStr + " " + "*" + " " + String.valueOf(row2.get("SLAB_ON1"));
									value = value * chargevaule;
								}

								if (String.valueOf(row2.get("SLAB_ON2")) != null && !String.valueOf(row2.get("SLAB_ON2")).equalsIgnoreCase("null")
										&& String.valueOf(row2.get("Operation1")) != null
										&& !String.valueOf(row2.get("Operation1")).equalsIgnoreCase("null")) {
									double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON2"))) ? Double.parseDouble(String.valueOf(row2
											.get("SLAB_ON2"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON2")), bean.getPort());

									calculationStr = calculationStr + " " + String.valueOf(row2.get("Operation1")) + " "
											+ String.valueOf(row2.get("SLAB_ON2"));
									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("+"))
										value = value + chargevaule;

									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("*"))
										value = value * chargevaule;

									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("-"))
										value = value - chargevaule;

									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("/"))
										value = value / chargevaule;

									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("%"))
										value = value % chargevaule;

								}

								if (String.valueOf(row2.get("SLAB_ON3")) != null && !String.valueOf(row2.get("SLAB_ON3")).equalsIgnoreCase("null")
										&& String.valueOf(row2.get("Operation3")) != null
										&& !String.valueOf(row2.get("Operation3")).equalsIgnoreCase("null")) {
									double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON3"))) ? Double.parseDouble(String.valueOf(row2
											.get("SLAB_ON3"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON3")), bean.getPort());

									calculationStr = calculationStr + " " + String.valueOf(row2.get("Operation3")) + " "
											+ String.valueOf(row2.get("SLAB_ON3"));
									if (String.valueOf(row2.get("Operation3")).trim().equalsIgnoreCase("+"))
										value = value + chargevaule;

									if (String.valueOf(row2.get("Operation3")).trim().equalsIgnoreCase("*"))
										value = value * chargevaule;

									if (String.valueOf(row2.get("Operation3")).trim().equalsIgnoreCase("-"))
										value = value - chargevaule;

									if (String.valueOf(row2.get("Operation3")).trim().equalsIgnoreCase("/"))
										value = value / chargevaule;

									if (String.valueOf(row2.get("Operation3")).trim().equalsIgnoreCase("%"))
										value = value % chargevaule;

								}

								chargeFlag = false;

							} else {

							}

						} else {

						}

					} else if (String.valueOf(row2.get("Type")).trim().equalsIgnoreCase("flat")) {

						String calculationStr = String.valueOf(row2.get("CHARGE_PER_UNIT"));

						value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT")));
						if (String.valueOf(row2.get("SLAB_ON1")) != null && !String.valueOf(row2.get("SLAB_ON1")).equalsIgnoreCase("null")
								&& String.valueOf(row2.get("SLAB_ON2")) != null && !String.valueOf(row2.get("SLAB_ON2")).equalsIgnoreCase("null")
								&& String.valueOf(row2.get("Operation2")) != null && !String.valueOf(row2.get("Operation2")).equalsIgnoreCase("null")
								&& String.valueOf(row2.get("Operation1")) != null && !String.valueOf(row2.get("Operation1")).equalsIgnoreCase("null")) {

							double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON1"))) ? Double.parseDouble(String.valueOf(row2
									.get("SLAB_ON1"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON1")), bean.getPort());

							double chargevale2 = isNumeric(String.valueOf(row2.get("SLAB_ON2"))) ? Double.parseDouble(String.valueOf(row2
									.get("SLAB_ON2"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON2")), bean.getPort());

							if (String.valueOf(row2.get("Operation2")).trim().equalsIgnoreCase("+"))
								value = chargevaule + chargevale2;

							if (String.valueOf(row2.get("Operation2")).trim().equalsIgnoreCase("*"))
								value = chargevaule * chargevale2;

							if (String.valueOf(row2.get("Operation2")).trim().equalsIgnoreCase("-"))
								value = chargevaule - chargevale2;

							if (String.valueOf(row2.get("Operation2")).trim().equalsIgnoreCase("/"))
								value = chargevaule / chargevale2;

							if (String.valueOf(row2.get("Operation2")).trim().equalsIgnoreCase("%"))
								value = chargevaule % chargevale2;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("+"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) + value;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("*"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) * value;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("-"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) - value;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("/"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) / value;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("%"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) % value;
							System.out.println(chargevaule + "-->" + value);
							calculationStr = calculationStr + " " + String.valueOf(row2.get("Operation1")) + "("
									+ String.valueOf(row2.get("SLAB_ON1")) + " " + String.valueOf(row2.get("Operation2")) + " "
									+ String.valueOf(row2.get("SLAB_ON2")) + ")";
						} else if (String.valueOf(row2.get("SLAB_ON1")) != null && !String.valueOf(row2.get("SLAB_ON1")).equalsIgnoreCase("null")
								&& String.valueOf(row2.get("Operation1")) != null && !String.valueOf(row2.get("Operation1")).equalsIgnoreCase("null")) {
							double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON1"))) ? Double.parseDouble(String.valueOf(row2
									.get("SLAB_ON1"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON1")), bean.getPort());

							value = chargevaule;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("+"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) + value;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("*"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) * value;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("-"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) - value;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("/"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) / value;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("%"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) % value;

							System.out.println(chargevaule + "-->" + value);

							calculationStr = calculationStr + " " + String.valueOf(row2.get("Operation1")) + " ("
									+ String.valueOf(row2.get("SLAB_ON1")) + ")";

						}

					}
					if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("BERTHING CHARGES (Overtime- fridays '&' Holidays)")
							&& DayOverArrival.trim().endsWith("FRIDAY")) {
						value = value;
					} else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("BERTHING CHARGES (Overtime- fridays '&' Holidays)")) {
						value = 0;
					} else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("UNBERTH HIRE CHARGES(Overtime- fridays '&' Holidays)")
							&& DayOverSailed.trim().endsWith("FRIDAY")) {
						value = value;
					} else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("UNBERTH HIRE CHARGES(Overtime- fridays '&' Holidays)")) {
						value = 0;
					} else {
						value = value;
					}
				}

				totaldata = totaldata + value;

				double exchangeRate = 1;
				List<Map<String, Object>> rowsex = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GETEXCHANGE_SALINGDATE,
						new Object[] { String.valueOf(row1.get("CURRENCY_CODE")), bean.getDepartureDate() });
				for (Map rows : rowsex) {
					exchangeRate = Double.parseDouble(String.valueOf(rows.get("value")));
					BigDecimal num = truncateDecimal(exchangeRate, 2);
					exchangeRate = num.doubleValue();
				}
				if (bean.getPort().trim().equals("AEJE1") || bean.getPort().trim().equals("ABU")) {
					exchangeRate = 3.67;
				} else if (bean.getPort().trim().equals("SADMM")) {
					exchangeRate = 3.75;
				} else if (bean.getPort().trim().equals("BHBAH")) {
					exchangeRate = 0.38;
				} else if (bean.getPort().trim().equals("KWSWK") || bean.getPort().trim().equals("KWSAA")) {
					exchangeRate = 0.28;
				}
				if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("SRL")) {
					exchangeRate = 3.75;
				} else if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("AED")
						|| String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("ABU")) {
					exchangeRate = 3.67;
				} else if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("BHD")) {
					exchangeRate = 0.377;
				}else if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("IRS")) {
					exchangeRate = 66.65;
				}else if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("ORL")) {
					exchangeRate = 0.38;
				}

				totallocal = totallocal + value;
				totalusd = totalusd + (value / exchangeRate);

			}

			int count = 0;
			int service_tax_per = 0;
			List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.INDIAN_PORT, new Object[] { bean.getPort()
					.trim() });
			// lbean.setServicecount(0);
			for (Map row : rows5) {
				count = Integer.parseInt(String.valueOf(row.get("count")) == null || String.valueOf(row.get("count")).equals("null") ? "0" : String
						.valueOf(row.get("count")));
				service_tax_per = Integer.parseInt(String.valueOf(row.get("service_tax")) == null
						|| String.valueOf(row.get("service_tax")).equals("null") ? "0" : String.valueOf(row.get("service_tax")));
			}

			if (count != 0) {
				serviceTax = totallocal * service_tax_per / 100;
				serviceTaxUSD = totalusd * service_tax_per / 100;
			}
			totallocal = totallocal + serviceTax;
			totalusd = totalusd + serviceTaxUSD;

			totallocal = !Double.isNaN(totallocal) ? totallocal : 0.0;
			totalusd = !Double.isNaN(totalusd) ? totalusd : 0.0;

			if ((bean.getPort().trim().equals("AEJE1") || bean.getPort().trim().equals("AEJE2") || bean.getPort().trim().equals("AEJE3") || bean.getPort().trim().equals("AEJE4"))) {
				totallocal = Math.round(totallocal);
				totalusd = Math.round(totallocal / 3.67);
			}

			totallocal = Double.parseDouble(new DecimalFormat("##.##").format(totallocal));
			totalusd = Double.parseDouble(new DecimalFormat("##.##").format(totalusd));

			jdbcTemplate.update(PortTariffDetailsQueryUtil.CALC_TARIFF_VALUE_New, new Object[] { totallocal, totalusd, bean.getTariffCode() });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}

		return totallocal;

	}

	@Override
	public List<PortTariffDetailsBean> editDetails(String code) {
		List<PortTariffDetailsBean> lPortTariffDetailsBean = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			boolean manualCalc=false;
			String manualGRT="",manualnohrs="",editTariffCode="";
			String sVoyage_id="",sVessel_id="",port_code="",sportSeq="",tariff_code="",sVoyage="";
			if(code.startsWith("M-")){
				manualGRT=code.split("-")[2];
				manualnohrs=code.split("-")[3];
			List<Map<String, Object>> rows10 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.getLatestPortTariffId, new Object[] { code.split("-")[1] });
			for (Map row : rows10) {
				sVoyage_id = String.valueOf(row.get("voyage_id")) ;
				sportSeq = String.valueOf(row.get("port_sequence")) ;
				code= String.valueOf(row.get("tariff_code")) ;
 
			}
			manualCalc=true;
		}
         else if(code.startsWith("E-")){
        	 editTariffCode=code.split("-")[1];
        	 List<Map<String, Object>> rows10 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.getEditPortTariffId, new Object[] { editTariffCode });
 			
 			for (Map row : rows10) {
 				sVessel_id=String.valueOf(row.get("vessel_id")) ;
 				sVoyage_id = String.valueOf(row.get("voyage_id")) ;
 				manualGRT = String.valueOf(row.get("grt")) ;
 				manualnohrs = String.valueOf(row.get("total_hrs")) ;
 				port_code= String.valueOf(row.get("port_code")) ;
  
 			}
 			
 			List<Map<String, Object>> rows11 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.getLatestPortTariffId, new Object[] { port_code });
			for (Map row : rows11) {
				sVoyage = String.valueOf(row.get("voyage_id")) ;
				sportSeq = String.valueOf(row.get("port_sequence")) ;
				code= String.valueOf(row.get("tariff_code")) ;
 
			}
 			manualCalc=true;
          }
		
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.VIEW_TARIFF, new Object[] { code });
			PortTariffDetailsBean lbean = new PortTariffDetailsBean();
			for (Map row : rows1) {
				lbean.setVesselCode(String.valueOf(row.get("VESSEL_ID")));
				lbean.setVoyageCode(String.valueOf(row.get("VOYAGE_ID")));
				lbean.setPortCode(String.valueOf(row.get("PORT_CODE")));
				lbean.setPortseq(String.valueOf(row.get("PORT_SEQUENCE")).trim());
				if(manualCalc == true && !"0".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(manualGRT))) {
					lbean.setGRT(Double.parseDouble(manualGRT));
					lbean.setVessel(sVessel_id);
					lbean.setVoyage(sVoyage_id);
				}else {
				lbean.setGRT(Double.parseDouble(convertNullString(String.valueOf(row.get("GRT")))));
				}
				lbean.setNRT(Double.parseDouble(convertNullString(String.valueOf(row.get("NRT")))));
				lbean.setLOA(convertNullString(String.valueOf(row.get("LOA"))));
				lbean.setArrivalDate(convertNullString(String.valueOf(row.get("VESSEL_ARRIVED"))));
				lbean.setBerthedDate(convertNullString(String.valueOf(row.get("VESSEL_BERTHED"))));
				lbean.setDepartureDate(convertNullString(String.valueOf(row.get("VESSEL_DEPATURE"))));
				lbean.setHATCHCOVER(Double.parseDouble(convertNullString(String.valueOf(row.get("HATCH_COVERS_MOVES")))));
				lbean.setNOMOVES(Double.parseDouble(convertNullString(String.valueOf(row.get("TOTAL_MOVES")))));
				lbean.setTugHrsBerth(convertNullString(String.valueOf(row.get("TUG_BERTH_HRS"))));
				lbean.setTugHrsUnberth(convertNullString(String.valueOf(row.get("TUG_UNBERTH_HRS"))));
			//	lbean.setNOHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOTAL_HRS")))));
				lbean.setGEARBOX(Double.parseDouble(convertNullString(String.valueOf(row.get("GEAR_BOX")))));

				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_VESSELREPORT,
						new Object[] { String.valueOf(row.get("VOYAGE_ID")), convertNullString(String.valueOf(row.get("PORT_SEQUENCE"))).trim() });

				for (Map row2 : rows2) {
					
			String tughr = isNumeric(convertNullString(String.valueOf(row2.get("TUG_BERTHING_HRS")).replace(":", ".").replace("null", "0"))) ? "1"
					: convertNullString(String.valueOf(row2.get("TUG_BERTHING_HRS")).replace(":", ".").replace("null", "0"));
			String untughr = isNumeric(convertNullString(String.valueOf(row2.get("TUG_UNBERTHING_HRS")).replace(":", ".")
					.replace("null", "0"))) ? "1" : convertNullString(String.valueOf(row2.get("TUG_UNBERTHING_HRS")).replace(":", ".")
					.replace("null", "0"));

			tughr = String.valueOf(row2.get("TUG_BERTHING_HRS")).replace(":", ".").replace("null", "0");
			untughr = String.valueOf(row2.get("TUG_UNBERTHING_HRS")).replace(":", ".").replace("null", "0");
			lbean.setArrivalDate(convertNullString(String.valueOf(row2.get("arrived_harbour"))));
			lbean.setBerthedDate(convertNullString(String.valueOf(row2.get("berthed_date"))));
			lbean.setDepartureDate(convertNullString(String.valueOf(row2.get("vessel_sailed"))));
			lbean.setHATCHCOVER(Double.parseDouble(convertNullString(String.valueOf(row2.get("hatch_cover_moves")))));
			lbean.setNOMOVES(Double.parseDouble(convertNullString(String.valueOf(row2.get("TOTAL_MOVES")))));
			lbean.setBERTHHRS(Double.parseDouble(convertNullString(String.valueOf(row2.get("BERTHHRS")))));
			
			String totaltug = "";
			String totaluntug = "";
			if (lbean.getPortCode().equals("AEKHL") || lbean.getPortCode().equals("AECSP")) {
				int tat = Integer.parseInt(tughr.substring(0, tughr.indexOf('.')));
				int hr = Integer.parseInt(tughr.substring(tughr.indexOf('.') + 1, tughr.length()));
				System.out.println("AEKHL tughr" + tat + " totaltug" + hr);
				double value = 0.0;
				if (hr != 0) {
					if (hr <= 15) {
						value = tat + 0.25;
					} else if (hr <= 30) {
						value = tat + 0.5;
					} else if (hr <= 45) {
						value = tat + 0.75;
					} else {
						value = tat + 1;
					}
				}
				
				totaltug = String.valueOf(Double.parseDouble(convertNullString(String.valueOf(row2.get("no_of_tugs")))) * value);
				
				tat = Integer.parseInt(tughr.substring(0, untughr.indexOf('.')));
				hr = Integer.parseInt(untughr.substring(untughr.indexOf('.') + 1, untughr.length()));
				
				if (hr != 0) {

					if (hr <= 15) {
						value = tat + 0.25;
					} else if (hr <= 30) {
						value = tat + 0.5;
					} else if (hr <= 45) {
						value = tat + 0.75;
					} else {
						value = tat + 1;
					}
				}
				
				totaluntug = String.valueOf(Double.parseDouble(convertNullString(String.valueOf(row2.get("Tugs_For_Sailing")))) * value);
				
			} else {
				totaltug = String.valueOf(Double.parseDouble(convertNullString(String.valueOf(row2.get("no_of_tugs"))))
						* Math.round(Math.ceil(Double.parseDouble(tughr))));
				totaluntug = String.valueOf(Double.parseDouble(convertNullString(String.valueOf(row2.get("Tugs_For_Sailing"))))
						* Math.round(Math.ceil(Double.parseDouble(untughr))));
			}

			lbean.setTugBerthNo(totaltug);
			lbean.setTugUnberthNo(totaluntug);
			lbean.setTugHrsBerth(convertNullString(String.valueOf(row2.get("TUG_BERTHING_HRS"))));
			lbean.setTugHrsUnberth(convertNullString(String.valueOf(row2.get("TUG_UNBERTHING_HRS"))));
			lbean.setNODAY(Double.parseDouble(convertNullString(String.valueOf(row2.get("TOT_HOURS_HRS")))));
			if(manualCalc == true && !"0".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(manualGRT))) {
				lbean.setNOHRS(Double.parseDouble(manualnohrs));
			}else {
				lbean.setNOHRS(Double.parseDouble(convertNullString(String.valueOf(row2.get("TOT_HOURS_HRS")))));
			}
			lbean.setGEARBOX(Double.parseDouble(convertNullString(String.valueOf(row2.get("GEAR_BOX")))));
			lbean.setOTHRS(Double.parseDouble(convertNullString(String.valueOf(row2.get("TOT_HOURS")))));
			lbean.setTUGHRS(Double.parseDouble(totaltug) + Double.parseDouble(totaluntug));
			lbean.setTotalDaysFromArrival(convertNullString(String.valueOf(row2.get("totaldaysfromarrival"))));
			lbean.setTUGINHRS(Double.parseDouble(totaltug));
			lbean.setTUGOUTHRS(Double.parseDouble(totaluntug));

		}
				List<Map<String, Object>> rows3 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_CURRENCY,
						new Object[] { String.valueOf(row.get("PORT_CODE")) });
				lbean.setCurrency("USD");
				for (Map row3 : rows3) {
					lbean.setCurrency(convertNullString(String.valueOf(row3.get("currency"))));
				}

				lbean.setExchangeRate(1.0);
				List<Map<String, Object>> rows4 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_EXCHANGE_RATE,
						new Object[] { lbean.getCurrency() });

				for (Map row4 : rows4) {
					lbean.setExchangeRate(Double.parseDouble(convertNullString(String.valueOf(row4.get("VALUE")))));
				}
				List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.INDIAN_PORT, new Object[] {  String.valueOf(row.get("PORT_CODE")) });
				// lbean.setServicecount(0);
				for (Map row5 : rows5) {
					lbean.setServicecount(Integer.parseInt(String.valueOf(row5.get("count")) == null
							|| String.valueOf(row5.get("count")).equals("null") ? "0" : String.valueOf(row5.get("count"))));
					lbean.setServiceTax(Double.parseDouble(String.valueOf(row.get("service_tax")) == null
							|| String.valueOf(row5.get("service_tax")).equals("null") ? "0" : String.valueOf(row5.get("service_tax"))));
				}

				lPortTariffDetailsBean.add(lbean);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lPortTariffDetailsBean;

	}
	
	
	@Override
	public List<PortTariffDetailsBean> editDetailsNew(String code) {
		List<PortTariffDetailsBean> lPortTariffDetailsBean = new ArrayList<>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows10 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.getVoybyPort1, new Object[] { code });
			String sVoyage="",sportSeq="",tariff_code="";
			for (Map row : rows10) {
				sVoyage = String.valueOf(row.get("voyage_id")) ;
				sportSeq = String.valueOf(row.get("port_sequence")) ;
				tariff_code= String.valueOf(row.get("tariff_code")) ;
 
			}

			
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.VIEW_TARIFF, new Object[] { tariff_code });
			PortTariffDetailsBean lbean = new PortTariffDetailsBean();
			for (Map row : rows1) {
				lbean.setVesselCode(String.valueOf(row.get("VESSEL_ID")));
				lbean.setVoyageCode(String.valueOf(row.get("VOYAGE_ID")));
				lbean.setPortCode(String.valueOf(row.get("PORT_CODE")));
				lbean.setPortseq(String.valueOf(row.get("PORT_SEQUENCE")).trim());
				lbean.setGRT(Double.parseDouble(convertNullString(String.valueOf(row.get("GRT")))));
				lbean.setNRT(Double.parseDouble(convertNullString(String.valueOf(row.get("NRT")))));
				lbean.setLOA(convertNullString(String.valueOf(row.get("LOA"))));
				lbean.setArrivalDate(convertNullString(String.valueOf(row.get("VESSEL_ARRIVED"))));
				lbean.setBerthedDate(convertNullString(String.valueOf(row.get("VESSEL_BERTHED"))));
				lbean.setDepartureDate(convertNullString(String.valueOf(row.get("VESSEL_DEPATURE"))));
				lbean.setHATCHCOVER(Double.parseDouble(convertNullString(String.valueOf(row.get("HATCH_COVERS_MOVES")))));
				lbean.setNOMOVES(Double.parseDouble(convertNullString(String.valueOf(row.get("TOTAL_MOVES")))));
				lbean.setTugHrsBerth(convertNullString(String.valueOf(row.get("TUG_BERTH_HRS"))));
				lbean.setTugHrsUnberth(convertNullString(String.valueOf(row.get("TUG_UNBERTH_HRS"))));
			//	lbean.setNOHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOTAL_HRS")))));
				lbean.setGEARBOX(Double.parseDouble(convertNullString(String.valueOf(row.get("GEAR_BOX")))));

			 	List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_VESSELREPORT,
						new Object[] { sVoyage,sportSeq.trim() });

				for (Map row2 : rows2) {
					
			String tughr = isNumeric(convertNullString(String.valueOf(row2.get("TUG_BERTHING_HRS")).replace(":", ".").replace("null", "0"))) ? "1"
					: convertNullString(String.valueOf(row2.get("TUG_BERTHING_HRS")).replace(":", ".").replace("null", "0"));
			String untughr = isNumeric(convertNullString(String.valueOf(row2.get("TUG_UNBERTHING_HRS")).replace(":", ".")
					.replace("null", "0"))) ? "1" : convertNullString(String.valueOf(row2.get("TUG_UNBERTHING_HRS")).replace(":", ".")
					.replace("null", "0"));

			tughr = String.valueOf(row2.get("TUG_BERTHING_HRS")).replace(":", ".").replace("null", "0");
			untughr = String.valueOf(row2.get("TUG_UNBERTHING_HRS")).replace(":", ".").replace("null", "0");
			lbean.setArrivalDate(convertNullString(String.valueOf(row2.get("arrived_harbour"))));
			lbean.setBerthedDate(convertNullString(String.valueOf(row2.get("berthed_date"))));
			lbean.setDepartureDate(convertNullString(String.valueOf(row2.get("vessel_sailed"))));
			lbean.setHATCHCOVER(Double.parseDouble(convertNullString(String.valueOf(row2.get("hatch_cover_moves")))));
			lbean.setNOMOVES(Double.parseDouble(convertNullString(String.valueOf(row2.get("TOTAL_MOVES")))));
			lbean.setBERTHHRS(Double.parseDouble(convertNullString(String.valueOf(row2.get("BERTHHRS")))));

			String totaltug = "";
			String totaluntug = "";
			if (lbean.getPortCode().equals("AEKHL")|| lbean.getPortCode().equals("AECSP")) {
				int tat = Integer.parseInt(tughr.substring(0, tughr.indexOf('.')));
				int hr = Integer.parseInt(tughr.substring(tughr.indexOf('.') + 1, tughr.length()));
				System.out.println("AEKHL tughr" + tat + " totaltug" + hr);
				double value = 0.0;
				if (hr != 0) {
					if (hr <= 15) {
						value = tat + 0.25;
					} else if (hr <= 30) {
						value = tat + 0.5;
					} else if (hr <= 45) {
						value = tat + 0.75;
					} else {
						value = tat + 1;
					}
				}
				
				totaltug = String.valueOf(Double.parseDouble(convertNullString(String.valueOf(row2.get("no_of_tugs")))) * value);
				
				tat = Integer.parseInt(tughr.substring(0, untughr.indexOf('.')));
				hr = Integer.parseInt(untughr.substring(untughr.indexOf('.') + 1, untughr.length()));
				
				if (hr != 0) {

					if (hr <= 15) {
						value = tat + 0.25;
					} else if (hr <= 30) {
						value = tat + 0.5;
					} else if (hr <= 45) {
						value = tat + 0.75;
					} else {
						value = tat + 1;
					}
				}
				
				totaluntug = String.valueOf(Double.parseDouble(convertNullString(String.valueOf(row2.get("Tugs_For_Sailing")))) * value);
				
			} else {
				totaltug = String.valueOf(Double.parseDouble(convertNullString(String.valueOf(row2.get("no_of_tugs"))))
						* Math.round(Math.ceil(Double.parseDouble(tughr))));
				totaluntug = String.valueOf(Double.parseDouble(convertNullString(String.valueOf(row2.get("Tugs_For_Sailing"))))
						* Math.round(Math.ceil(Double.parseDouble(untughr))));
			}

			lbean.setTugBerthNo(totaltug);
			lbean.setTugUnberthNo(totaluntug);
			lbean.setTugHrsBerth(convertNullString(String.valueOf(row2.get("TUG_BERTHING_HRS"))));
			lbean.setTugHrsUnberth(convertNullString(String.valueOf(row2.get("TUG_UNBERTHING_HRS"))));
			lbean.setNODAY(Double.parseDouble(convertNullString(String.valueOf(row2.get("TOT_HOURS_HRS")))));
			lbean.setNOHRS(Double.parseDouble(convertNullString(String.valueOf(row2.get("TOT_HOURS_HRS")))));
			lbean.setGEARBOX(Double.parseDouble(convertNullString(String.valueOf(row2.get("GEAR_BOX")))));
			lbean.setOTHRS(Double.parseDouble(convertNullString(String.valueOf(row2.get("TOT_HOURS")))));
			lbean.setTUGHRS(Double.parseDouble(totaltug) + Double.parseDouble(totaluntug));
			lbean.setTotalDaysFromArrival(convertNullString(String.valueOf(row2.get("totaldaysfromarrival"))));
			lbean.setTUGINHRS(Double.parseDouble(totaltug));
			lbean.setTUGOUTHRS(Double.parseDouble(totaluntug));

		} 
				List<Map<String, Object>> rows3 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_CURRENCY,
						new Object[] { String.valueOf(row.get("PORT_CODE")) });
				lbean.setCurrency("USD");
				for (Map row3 : rows3) {
					lbean.setCurrency(convertNullString(String.valueOf(row3.get("currency"))));
				}

				lbean.setExchangeRate(1.0);
				List<Map<String, Object>> rows4 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_EXCHANGE_RATE,
						new Object[] { lbean.getCurrency() });

				for (Map row4 : rows4) {
					lbean.setExchangeRate(Double.parseDouble(convertNullString(String.valueOf(row4.get("VALUE")))));
				}
				List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.INDIAN_PORT, new Object[] {  String.valueOf(row.get("PORT_CODE")) });
				// lbean.setServicecount(0);
				for (Map row5 : rows5) {
					lbean.setServicecount(Integer.parseInt(String.valueOf(row5.get("count")) == null
							|| String.valueOf(row5.get("count")).equals("null") ? "0" : String.valueOf(row5.get("count"))));
					lbean.setServiceTax(Double.parseDouble(String.valueOf(row.get("service_tax")) == null
							|| String.valueOf(row5.get("service_tax")).equals("null") ? "0" : String.valueOf(row5.get("service_tax"))));
				}

				lPortTariffDetailsBean.add(lbean);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lPortTariffDetailsBean;

	}

	public int calArrivToArrivalPrev(String ArrivalDate, String vessel, String port, String voyage) {
		int days = 31;

		days = calArrivToArrival(ArrivalDate, vessel, port, voyage);
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		if (days > 30) {
			List<Map<String, Object>> nextrow = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.FIND_PERVIOUS, new Object[] { voyage });
			for (Map rownext : nextrow) {
				String prev = String.valueOf(rownext.get("PRE_VOYAGE"));
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.CHECKING_30_ARRIVAL, new Object[] { vessel,
						port, ArrivalDate, prev });
				for (Map rowdetails : rows) {

					int count = Integer.parseInt(String.valueOf(rowdetails.get("count")));
					String prevarraival = String.valueOf(rowdetails.get("ARRIVED_HARBOUR"));
					List<Map<String, Object>> rdays = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.DAY_BETWEEN_TWO_ARRIVAL, new Object[] {
							ArrivalDate, prevarraival });
					for (Map rowdays : rdays) {
						days = (int) Math.round(Double.parseDouble(String.valueOf(rowdays.get("days"))));
						if (days < 30)
							return Math.round(30);

					}

				}

			}
		}
		return days;
	}

	public int calArrivToArrival(String ArrivalDate, String vessel, String port, String voyage) {
		int days = 31;
		if (port.equals("PIPAV") || port.equals("PICT") || port.equals("KGTL")) {
			System.out.println(port);
			int i = 1;
			String prev = voyage;
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			while (i <= 3) {

				List<Map<String, Object>> nextrow = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.FIND_PERVIOUS, new Object[] { voyage });
				for (Map rownext : nextrow) {
					prev = String.valueOf(rownext.get("PRE_VOYAGE"));

					List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.CHECKING_30_ARRIVAL, new Object[] { vessel,
							port, ArrivalDate, prev });
					for (Map rowdetails : rows) {

						int count = Integer.parseInt(String.valueOf(rowdetails.get("count")));
						String prevarraival = String.valueOf(rowdetails.get("ARRIVED_HARBOUR"));
						List<Map<String, Object>> rdays = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.DAY_BETWEEN_TWO_ARRIVAL, new Object[] {
								ArrivalDate, prevarraival });
						for (Map rowdays : rdays) {
							days = (int) Math.round(Double.parseDouble(String.valueOf(rowdays.get("days"))));
							if (Math.round(days) > 30) {
								return Math.round(days - 30);
							}

						}

					}
				}

				i++;
				voyage = prev;

			}
		}

		return days - 30;
	}

	@Override
	public List<PortTariffDetailsBean> getPortDetails(PortTariffDetailsBean bean) {
		List<PortTariffDetailsBean> lPortTariffDetailsBean = new ArrayList<>();
		String vesselCode = bean.getVesselCode();
		String voyageCode = bean.getVoyageCode();

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_PORTDETAILS, new Object[] {voyageCode, vesselCode,
					voyageCode });
			for (Map rowdetails : rows) {
				int i = 0;
				bean.setVesselCode(vesselCode);
				bean.setVoyageCode(voyageCode);
				bean.setPortCode(String.valueOf(rowdetails.get("from_port_id")));
				bean.setPortseq(String.valueOf(rowdetails.get("port_sequence")));
				bean.setSector(String.valueOf(rowdetails.get("sector_id")));

				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_VESSELIMP, new Object[] { vesselCode });
				PortTariffDetailsBean lbean = new PortTariffDetailsBean();

				String portCode = bean.getPortCode();
				String portseq = bean.getPortseq();
				lbean.setVesselCode(bean.getVesselCode());
				lbean.setVoyageCode(bean.getVoyageCode());
				lbean.setPortCode(bean.getPortCode());
				lbean.setPortseq(bean.getPortseq());
				lbean.setSector(bean.getSector());
				for (Map row : rows1) {
					lbean.setGRT(Double.parseDouble(convertNullString(String.valueOf(row.get("GRT")))));
					lbean.setNRT(Double.parseDouble(convertNullString(String.valueOf(row.get("NRT")))));
					lbean.setLOA(convertNullString(String.valueOf(row.get("LOA"))));
					lbean.setRegtonnage(convertNullString(String.valueOf(row.get("Reg_ton"))));

				}

				String prevPort = "";
				String nextPort = "";
				List<Map<String, Object>> pervrow = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.CHECKING_PERVIOUS_NEXT_PORT, new Object[] {
						bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq()) - 1) });
				for (Map prev : pervrow) {
					prevPort = String.valueOf(prev.get("to_PORT"));
				}

				List<Map<String, Object>> nextrow = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.CHECKING_PERVIOUS_NEXT_PORT, new Object[] {
						bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq()) + 1) });
				for (Map next : nextrow) {
					nextPort = String.valueOf(next.get("to_PORT"));
				}

				if (!bean.getPortCode().equals("AEJE1") && !bean.getPortCode().equals("AEJE2") && !bean.getPortCode().equals("AEJE3") && !bean.getPortCode().equals("AEJE4")) {

					List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_VESSELREPORT, new Object[] {
							voyageCode,  convertNullString(portseq).trim() });

					for (Map row : rows2) {
						System.out
								.println("TUG_BERTHING_HRS-->" + String.valueOf(row.get("TUG_BERTHING_HRS")).replace(":", ".").replace("null", "0"));
						String tughr = isNumeric(convertNullString(String.valueOf(row.get("TUG_BERTHING_HRS")).replace(":", ".").replace("null", "0"))) ? "1"
								: convertNullString(String.valueOf(row.get("TUG_BERTHING_HRS")).replace(":", ".").replace("null", "0"));
						String untughr = isNumeric(convertNullString(String.valueOf(row.get("TUG_UNBERTHING_HRS")).replace(":", ".")
								.replace("null", "0"))) ? "1" : convertNullString(String.valueOf(row.get("TUG_UNBERTHING_HRS")).replace(":", ".")
								.replace("null", "0"));

						tughr = String.valueOf(row.get("TUG_BERTHING_HRS")).replace(":", ".").replace("null", "0");
						untughr = String.valueOf(row.get("TUG_UNBERTHING_HRS")).replace(":", ".").replace("null", "0");
						lbean.setArrivalDate(convertNullString(String.valueOf(row.get("arrived_harbour"))));
						lbean.setBerthedDate(convertNullString(String.valueOf(row.get("berthed_date"))));
						lbean.setDepartureDate(convertNullString(String.valueOf(row.get("vessel_sailed"))));
						lbean.setHATCHCOVER(Double.parseDouble(convertNullString(String.valueOf(row.get("hatch_cover_moves")))));
						lbean.setArrivedharbourEOSP(convertNullString(String.valueOf(row.get("arrived_harbour_EOSP"))));
						lbean.setBERTHHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("BERTHHRS")))));

						lbean.setNOMOVES(Double.parseDouble(convertNullString(String.valueOf(row.get("TOTAL_MOVES")))));
						String totaltug = "";
						String totaluntug = "";
						if (bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP")) {
							int tat = Integer.parseInt(tughr.substring(0, tughr.indexOf('.')));
							int hr = Integer.parseInt(tughr.substring(tughr.indexOf('.') + 1, tughr.length()));
							System.out.println("AEKHL tughr" + tat + " totaltug" + hr);
							double value = 0.0;
							if (hr != 0) {
								if (hr <= 15) {
									value = tat + 0.25;
								} else if (hr <= 30) {
									value = tat + 0.5;
								} else if (hr <= 45) {
									value = tat + 0.75;
								} else {
									value = tat + 1;
								}
							}
							System.out.println("AEKHL tughr" + value);
							totaltug = String.valueOf(Double.parseDouble(convertNullString(String.valueOf(row.get("no_of_tugs")))) * value);
							System.out.println("AEKHL tughr totaltug" + totaltug);
							tat = Integer.parseInt(tughr.substring(0, untughr.indexOf('.')));
							hr = Integer.parseInt(untughr.substring(untughr.indexOf('.') + 1, untughr.length()));
							System.out.println("AEKHL tughr" + tat + " totaltug" + hr);
							if (hr != 0) {

								if (hr <= 15) {
									value = tat + 0.25;
								} else if (hr <= 30) {
									value = tat + 0.5;
								} else if (hr <= 45) {
									value = tat + 0.75;
								} else {
									value = tat + 1;
								}
							}
							System.out.println("AEKHL untughr" + value);
							totaluntug = String.valueOf(Double.parseDouble(convertNullString(String.valueOf(row.get("Tugs_For_Sailing")))) * value);
							System.out.println("AEKHL untughr totaluntug" + totaluntug);
						} else {
							totaltug = String.valueOf(Double.parseDouble(convertNullString(String.valueOf(row.get("no_of_tugs"))))
									* Math.round(Math.ceil(Double.parseDouble(tughr))));
							totaluntug = String.valueOf(Double.parseDouble(convertNullString(String.valueOf(row.get("Tugs_For_Sailing"))))
									* Math.round(Math.ceil(Double.parseDouble(untughr))));
						}

						lbean.setTugBerthNo(totaltug);
						lbean.setTugUnberthNo(totaluntug);
						lbean.setTugHrsBerth(convertNullString(String.valueOf(row.get("TUG_BERTHING_HRS"))));
						lbean.setTugHrsUnberth(convertNullString(String.valueOf(row.get("TUG_UNBERTHING_HRS"))));
						lbean.setNODAY(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS_HRS")))));
						lbean.setNOHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS")))));
						lbean.setGEARBOX(Double.parseDouble(convertNullString(String.valueOf(row.get("GEAR_BOX")))));
						lbean.setOTHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS")))));
						lbean.setTUGHRS(Double.parseDouble(totaltug) + Double.parseDouble(totaluntug));
						lbean.setTotalDaysFromArrival(convertNullString(String.valueOf(row.get("totaldaysfromarrival"))));
						lbean.setTUGINHRS(Double.parseDouble(totaltug));
						lbean.setTUGOUTHRS(Double.parseDouble(totaluntug));

						i++;
					}
				} else if (!prevPort.equals("AEJE1") && !prevPort.equals("AEJE2") && !prevPort.equals("AEJE3") && !prevPort.equals("AEJE4")) {
					String portseqence = "";
					String ports = "";
					List<Map<String, Object>> jabrows = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_JABALI_PORTDETAILS, new Object[] {
							vesselCode, voyageCode, Integer.parseInt(bean.getPortseq()) });

					for (Map jabrowdetails : jabrows) {
						ports = String.valueOf(jabrowdetails.get("ports"));
						portseqence = String.valueOf(jabrowdetails.get("portseq"));

					}
					String allports[] = new String[10];
					String allportseq[] = new String[10];
					if (ports.indexOf(",") != ',') {
						allports = ports.split(",");
						allportseq = portseqence.split(",");
					} else {
						allports[0] = ports;
						allportseq[0] = portseqence;
					}
					double hatchcover = 0;
					double tughr = 0;
					double gearbox = 0;
					String departureDate = "";
					double tugBerthNo = 0.0;
					double tugunBerthNo = 0.0;

					for (int a = 0; a < allports.length; a++) {

						if (!allports[a].equals(bean.getPortCode()) && !allportseq[a].equals(bean.getPortseq())) {
							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_VESSELREPORT, new Object[] {
									voyageCode, convertNullString(allportseq[a]) });

							for (Map row : rows2) {

								// if (a == 0) {
								tughr = tughr + Double.parseDouble(convertNullString(String.valueOf(row.get("no_of_tugs"))));
								tugBerthNo = tugBerthNo + Double.parseDouble(convertNullString(String.valueOf(row.get("no_of_tugs"))));
								// } else if (a == allports.length - 1) {
								tughr = tughr + Double.parseDouble(convertNullString(String.valueOf(row.get("Tugs_For_Sailing"))));
								tugunBerthNo = Double.parseDouble(convertNullString(String.valueOf(row.get("Tugs_For_Sailing"))));
								// }
								lbean.setDepartureDate(convertNullString(String.valueOf(row.get("vessel_sailed"))));
								hatchcover = hatchcover + Double.parseDouble(convertNullString(String.valueOf(row.get("hatch_cover_moves"))));

								gearbox = gearbox + Double.parseDouble(convertNullString(String.valueOf(row.get("GEAR_BOX"))));
								departureDate = convertNullString(String.valueOf(row.get("vessel_sailed")));

								lbean.setNOMOVES(Double.parseDouble(convertNullString(String.valueOf(row.get("TOTAL_MOVES")))));
								lbean.setTugHrsBerth(convertNullString(String.valueOf(row.get("TUG_BERTHING_HRS"))));
								lbean.setTugHrsUnberth(convertNullString(String.valueOf(row.get("TUG_UNBERTHING_HRS"))));
								lbean.setNODAY(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS_HRS")))));
								lbean.setNOHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS")))));
								lbean.setOTHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS")))));
								lbean.setBERTHHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("BERTHHRS")))));

								lbean.setTotalDaysFromArrival(convertNullString(String.valueOf(row.get("totaldaysfromarrival"))));
								i++;

							}
						} else if (allports[a].equals(bean.getPortCode()) && allportseq[a].equals(bean.getPortseq())) {
							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_VESSELREPORT, new Object[] {
									voyageCode, convertNullString(portseq.trim()) });

							for (Map row : rows2) {

								lbean.setArrivalDate(convertNullString(String.valueOf(row.get("arrived_harbour"))));
								lbean.setBerthedDate(convertNullString(String.valueOf(row.get("berthed_date"))));
								lbean.setDepartureDate(convertNullString(String.valueOf(row.get("vessel_sailed"))));
								departureDate = convertNullString(String.valueOf(row.get("vessel_sailed")));
								lbean.setArrivedharbourEOSP(convertNullString(String.valueOf(row.get("arrived_harbour_EOSP"))));
								lbean.setBERTHHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("BERTHHRS")))));


								hatchcover = hatchcover + Double.parseDouble(convertNullString(String.valueOf(row.get("hatch_cover_moves"))));
								// tughr = tughr +
								// Double.parseDouble(convertNullString(String.valueOf(row.get("no_of_tugs"))))
								// +
								// Double.parseDouble(convertNullString(String.valueOf(row.get("Tugs_For_Sailing"))));
								gearbox = gearbox + Double.parseDouble(convertNullString(String.valueOf(row.get("GEAR_BOX"))));
								// tugBerthNo = tugBerthNo +
								// Double.parseDouble(convertNullString(String.valueOf(row.get("no_of_tugs"))));
								// tugunBerthNo = tugunBerthNo +
								// Double.parseDouble(convertNullString(String.valueOf(row.get("Tugs_For_Sailing"))));

								// if (a == 0) {
								tughr = tughr + Double.parseDouble(convertNullString(String.valueOf(row.get("no_of_tugs"))));
								tugBerthNo = tugBerthNo + Double.parseDouble(convertNullString(String.valueOf(row.get("no_of_tugs"))));
								// } else if (a == allports.length - 1) {
								tughr = tughr + Double.parseDouble(convertNullString(String.valueOf(row.get("Tugs_For_Sailing"))));
								tugunBerthNo = tugunBerthNo + Double.parseDouble(convertNullString(String.valueOf(row.get("Tugs_For_Sailing"))));
								// }

								lbean.setNOMOVES(Double.parseDouble(convertNullString(String.valueOf(row.get("TOTAL_MOVES")))));

								lbean.setTugHrsBerth(convertNullString(String.valueOf(row.get("TUG_BERTHING_HRS"))));
								lbean.setTugHrsUnberth(convertNullString(String.valueOf(row.get("TUG_UNBERTHING_HRS"))));
								lbean.setNODAY(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS_HRS")))));

								lbean.setOTHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS")))));

								lbean.setTotalDaysFromArrival(convertNullString(String.valueOf(row.get("totaldaysfromarrival"))));
								i++;

							}
						}

					}
					System.out.println(lbean.getSector());
					lbean.setDepartureDate(departureDate);
					lbean.setHATCHCOVER(hatchcover);
					lbean.setGEARBOX(gearbox);
					System.out.println(tughr);
					lbean.setTUGHRS(tughr);
					lbean.setTugBerthNo(String.valueOf(tugBerthNo));
					lbean.setTugUnberthNo(String.valueOf(tugunBerthNo));

					List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.JABALI_TIME,
							new Object[] { lbean.getDepartureDate(), lbean.getBerthedDate(), lbean.getDepartureDate(), lbean.getArrivalDate() });

					for (Map row : rows2) {
						lbean.setNOHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS")))));
						lbean.setOTHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS")))));
						lbean.setNODAY(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS_HRS")))));

					}

				}

				lbean.setCurrency("USD");
				List<Map<String, Object>> rows3 = jdbcTemplate
						.queryForList(PortTariffDetailsQueryUtil.GET_CURRENCY, new Object[] { portCode.trim() });

				for (Map row : rows3) {
					lbean.setCurrency(convertNullString(String.valueOf(row.get("currency"))));
				}

				lbean.setExchangeRate(1.0);
				List<Map<String, Object>> rows4 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_EXCHANGE_RATE,
						new Object[] { lbean.getCurrency() });

				for (Map row : rows4) {
					lbean.setExchangeRate(Double.parseDouble(convertNullString(String.valueOf(row.get("VALUE")))));
				}

				List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.INDIAN_PORT, new Object[] { portCode.trim() });
				// lbean.setServicecount(0);
				for (Map row : rows5) {
					lbean.setServicecount(Integer.parseInt(String.valueOf(row.get("count")) == null
							|| String.valueOf(row.get("count")).equals("null") ? "0" : String.valueOf(row.get("count"))));
					lbean.setServiceTax(Double.parseDouble(String.valueOf(row.get("service_tax")) == null
							|| String.valueOf(row.get("service_tax")).equals("null") ? "0" : String.valueOf(row.get("service_tax"))));
				}

				if (i > 0) {
					if (bean.getPortCode().trim().equals("KWSAA") || bean.getPortCode().trim().equals("KWSWK")) {
						lbean.setPortList(getSHBSHKPorttariff(lbean));
					} else if (bean.getPortCode().trim().equals("OMSOH")) {
						lbean.setPortList(getSOHARPorttariff(lbean));
					} else {
						lbean.setPortList(getNewPorttariff(lbean));
					}

					lPortTariffDetailsBean.add(lbean);
				}

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}

		return lPortTariffDetailsBean;

	}

	@Override
	public List<PortTariffDetailsBean> getPortDetailsOld(PortTariffDetailsBean bean) {
		List<PortTariffDetailsBean> lPortTariffDetailsBean = new ArrayList<>();
		String vesselCode = bean.getVesselCode();
		String voyageCode = bean.getVoyageCode();

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_PORTDETAILS, new Object[] {voyageCode, vesselCode,
					voyageCode });
			for (Map rowdetails : rows) {

				bean.setVesselCode(vesselCode);
				bean.setVoyageCode(voyageCode);
				bean.setPortCode(String.valueOf(rowdetails.get("from_port_id")));
				bean.setPortseq(String.valueOf(rowdetails.get("port_sequence")));

				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_VESSELIMP, new Object[] { vesselCode });
				PortTariffDetailsBean lbean = new PortTariffDetailsBean();

				String portCode = bean.getPortCode();
				String portseq = bean.getPortseq();
				lbean.setVesselCode(bean.getVesselCode());
				lbean.setVoyageCode(bean.getVoyageCode());
				lbean.setPortCode(bean.getPortCode());
				lbean.setPortseq(bean.getPortseq());

				for (Map row : rows1) {
					lbean.setGRT(Double.parseDouble(convertNullString(String.valueOf(row.get("GRT")))));
					lbean.setNRT(Double.parseDouble(convertNullString(String.valueOf(row.get("NRT")))));
					lbean.setLOA(convertNullString(String.valueOf(row.get("LOA"))));

				}
				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_VESSELREPORT, new Object[] { voyageCode,
						convertNullString(portseq.trim()) });

				for (Map row : rows2) {
					lbean.setBERTHHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("BERTHHRS")))));

					lbean.setArrivalDate(convertNullString(String.valueOf(row.get("arrived_harbour"))));
					lbean.setBerthedDate(convertNullString(String.valueOf(row.get("berthed_date"))));
					lbean.setDepartureDate(convertNullString(String.valueOf(row.get("vessel_sailed"))));
					lbean.setHATCHCOVER(Double.parseDouble(convertNullString(String.valueOf(row.get("hatch_cover_moves")))));
					lbean.setNOMOVES(Double.parseDouble(convertNullString(String.valueOf(row.get("TOTAL_MOVES")))));
					lbean.setTugBerthNo(convertNullString(String.valueOf(row.get("no_of_tugs"))));
					lbean.setTugUnberthNo(convertNullString(String.valueOf(row.get("Tugs_For_Sailing"))));
					lbean.setTugHrsBerth(convertNullString(String.valueOf(row.get("TUG_BERTHING_HRS"))));
					lbean.setTugHrsUnberth(convertNullString(String.valueOf(row.get("TUG_UNBERTHING_HRS"))));
					lbean.setNOHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS")))));
					lbean.setGEARBOX(Double.parseDouble(convertNullString(String.valueOf(row.get("GEAR_BOX")))));
					lbean.setOTHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_TUG_HOURS")))));
					lbean.setTUGHRS(Double.parseDouble(convertNullString(lbean.getTugBerthNo()))
							+ Double.parseDouble(convertNullString(lbean.getTugUnberthNo())));
				}
				lbean.setCurrency("USD");
				List<Map<String, Object>> rows3 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_CURRENCY, new Object[] { portCode });

				for (Map row : rows3) {
					lbean.setCurrency(convertNullString(String.valueOf(row.get("currency"))));
				}

				lbean.setExchangeRate(1.0);
				List<Map<String, Object>> rows4 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_EXCHANGE_RATE,
						new Object[] { lbean.getCurrency() });

				for (Map row : rows4) {
					lbean.setExchangeRate(Double.parseDouble(convertNullString(String.valueOf(row.get("VALUE")))));
				}

				lbean.setPortList(getporttariff(lbean));

				lPortTariffDetailsBean.add(lbean);

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}

		return lPortTariffDetailsBean;

	}

	@Override
	public List getNewPorttariff(PortTariffDetailsBean bean) {
		List lPortTariffDetailsBean = new ArrayList();
		try {
			double GRT = bean.getGRT();
			double value = 0.0;
			double unitPrice = 0.0;

			String chargeDetails = "";
			String calculation = "";
			String DayOverArrival = "";
			String DayOverSailed = "";
			String berthnumber = "";
			String SaliedNUmber = "";
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			
			int j = 0;
			List<Map<String, Object>> overRow = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.CALC_OVER_TIME,
					new Object[] {bean.getPilotOnBoard(),bean.getPilotSailing(), bean.getBerthedDate(), bean.getDepartureDate(),
							bean.getBerthedDate(), bean.getDepartureDate(), bean.getBerthedDate() /* bean.getBerthedDate(), bean.getDepartureDate(), bean.getBerthedDate(),
					bean.getDepartureDate(), bean.getBerthedDate() */});
			

			for (Map row1 : overRow) {
				DayOverArrival = String.valueOf(row1.get("ArrivalDay"));
				DayOverSailed = String.valueOf(row1.get("SaliedDay"));
				SaliedNUmber = String.valueOf(row1.get("SaliedNUmber"));
			}

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_CHARGETYPE_NEW,
					new Object[] { bean.getPortCode(), bean.getDepartureDate(), bean.getDepartureDate()  });
			for (Map row1 : rows1) {

				System.out.println(calArrivToArrivalPrev(bean.getArrivalDate(), bean.getVesselCode(), bean.getPortCode(), bean.getVoyageCode())
						+ "--" + String.valueOf(row1.get("PORT_CHARGE_TYPE")));
				if (calArrivToArrival(bean.getArrivalDate(), bean.getVesselCode(), bean.getPortCode(), bean.getVoyageCode()) > 10
						&& (bean.getPortCode().trim().equalsIgnoreCase("INPAV") || bean.getPortCode().trim().equalsIgnoreCase("INCOK"))
						&& String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("PORT DUES")) {
				} /*
				 * else if (calArrivToArrival(bean.getArrivalDate(),
				 * bean.getVesselCode(), bean.getPortCode(),
				 * bean.getVoyageCode()) > 10 &&
				 * bean.getPortCode().trim().equalsIgnoreCase("PICT") &&
				 * String.valueOf (row1.get("PORT_CHARGE_TYPE")).equals(
				 * "LIGHT DUES")) {
				 * 
				 * }
				 */else {
					value = 0.0;
					ArrayList list = new ArrayList();

					chargeDetails = "";
					calculation = "";
					int i = 0;
					String unitvalu = "";
					String chargeType = "";
					boolean chargeFlag = true;
					ArrayList list1 = new ArrayList();
					list1.add(row1.get("CURRENCY_CODE"));
					String type = "";
					List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_RATEPRICE_NEW,
							new Object[] { row1.get("PORT_TARIFF_SK") });
					for (Map row2 : rows2) {
						list = new ArrayList();
						if (i == 0) {
							list.add(row1.get("PORT_CHARGE_TYPE"));
						} else {
							list.add("");
						}

						list.add(row2.get("CHARGE_PER_UNIT"));
						value = 0.0;
						type = String.valueOf(row2.get("Type"));
						if (String.valueOf(row2.get("Type")).trim().equalsIgnoreCase("slab")) {
							list.add(row2.get("RANGE_FROM") + "-" + row2.get("RANGE_TO"));
							if (chargeFlag) {

								if (Double.parseDouble(String.valueOf(row2.get("RANGE_FROM"))) >= GRT
										|| Double.parseDouble(String.valueOf(row2.get("RANGE_TO"))) >= GRT) {
									String calculationStr = String.valueOf(row2.get("CHARGE_PER_UNIT"));

									value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT")));

									if (String.valueOf(row2.get("SLAB_ON1")) != null
											&& !String.valueOf(row2.get("SLAB_ON1")).equalsIgnoreCase("null")) {
										double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON1"))) ? Double.parseDouble(String.valueOf(row2
												.get("SLAB_ON1"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON1")), bean.getPortCode());
										calculationStr = calculationStr + " " + "*" + " " + String.valueOf(row2.get("SLAB_ON1"));
										value = value * chargevaule;
									}

									if (String.valueOf(row2.get("SLAB_ON2")) != null
											&& !String.valueOf(row2.get("SLAB_ON2")).equalsIgnoreCase("null")
											&& String.valueOf(row2.get("Operation1")) != null
											&& !String.valueOf(row2.get("Operation1")).equalsIgnoreCase("null")) {
										double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON2"))) ? Double.parseDouble(String.valueOf(row2
												.get("SLAB_ON2"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON2")), bean.getPortCode());

										calculationStr = calculationStr + " " + String.valueOf(row2.get("Operation1")) + " "
												+ String.valueOf(row2.get("SLAB_ON2"));
										if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("+"))
											value = value + chargevaule;

										if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("*"))
											value = value * chargevaule;

										if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("-"))
											value = value - chargevaule;

										if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("/"))
											value = value / chargevaule;

										if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("%"))
											value = value % chargevaule;

									}

									if (String.valueOf(row2.get("SLAB_ON3")) != null
											&& !String.valueOf(row2.get("SLAB_ON3")).equalsIgnoreCase("null")
											&& String.valueOf(row2.get("Operation3")) != null
											&& !String.valueOf(row2.get("Operation3")).equalsIgnoreCase("null")) {
										double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON3"))) ? Double.parseDouble(String.valueOf(row2
												.get("SLAB_ON3"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON3")), bean.getPortCode());

										calculationStr = calculationStr + " " + String.valueOf(row2.get("Operation3")) + " "
												+ String.valueOf(row2.get("SLAB_ON3"));
										if (String.valueOf(row2.get("Operation3")).trim().equalsIgnoreCase("+"))
											value = value + chargevaule;

										if (String.valueOf(row2.get("Operation3")).trim().equalsIgnoreCase("*"))
											value = value * chargevaule;

										if (String.valueOf(row2.get("Operation3")).trim().equalsIgnoreCase("-"))
											value = value - chargevaule;

										if (String.valueOf(row2.get("Operation3")).trim().equalsIgnoreCase("/"))
											value = value / chargevaule;

										if (String.valueOf(row2.get("Operation3")).trim().equalsIgnoreCase("%"))
											value = value % chargevaule;

									}

									if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("BERTHING CHARGES (Overtime- fridays '&' Holidays)")
											&& DayOverArrival.trim().endsWith("FRIDAY")) {
										list.add(calculationStr);
										list.add(value);
									} else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals(
											"BERTHING CHARGES (Overtime- fridays '&' Holidays)")) {
										list.add("-");
										list.add("0");
									} else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals(
											"UNBERTH HIRE CHARGES(Overtime- fridays '&' Holidays)")
											&& DayOverSailed.trim().endsWith("FRIDAY")) {
										list.add(calculationStr);
										list.add(value);
									} else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals(
											"UNBERTH HIRE CHARGES(Overtime- fridays '&' Holidays)")) {
										list.add("-");
										list.add("0");
									} else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("PILOTAGE-IN")
											&& DayOverArrival.trim().endsWith("FRIDAY") && bean.getPortCode().trim().equals("BHBAH")) {
										list.add(calculationStr + "*25/100");
										list.add(value + value * 25 / 100);
									} else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("PILOTAGE-OUT")
											&& DayOverSailed.trim().endsWith("FRIDAY") && bean.getPortCode().trim().equals("BHBAH")) {
										list.add(calculationStr + "*25/100");
										list.add(value + value * 25 / 100);
									} else {

										double nodays = getSlabonvalues(bean, "NODAY", bean.getPortCode());
										if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("PORT DUES")
												&& (bean.getPortCode().trim().equals("AEJE1") || bean.getPortCode().trim().equals("AEJE2")
														|| bean.getPortCode().trim().equals("AEJE3") || bean.getPortCode().trim().equals("AEJE4")  || bean.getPortCode().trim().equals("OMSOH"))
												&& nodays > 3) {
											double first = 0.1 * bean.getGRT();
											double second = first * (nodays - 3);
											value = value + second;

											list.add(calculationStr + "+" + Math.floor(second));
											list.add(value);
										} else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("PORT DUES")
												&& (bean.getPortCode().trim().equals("AEJE1") || bean.getPortCode().trim().equals("AEJE2")
														|| bean.getPortCode().trim().equals("AEJE3") || bean.getPortCode().trim().equals("AEJE4") || bean.getPortCode().trim().equals("OMSOH"))
												&& nodays > 3) {
											double first = 0.004235 * bean.getGRT();
											double second = first * (nodays - 3);
											value = value + second;

											list.add(calculationStr + "+" + Math.floor(second));
											list.add(value);
										} else {
											list.add(calculationStr);
											list.add(value);
										}
									}

									chargeFlag = false;

								} else {
									list.add("");
									list.add("");
									list.add("");

								}

							} else {
								list.add("");
								list.add("");
								list.add("");

							}
							list.add(row1.get("service_tax_Calc"));

						} else if (String.valueOf(row2.get("Type")).trim().equalsIgnoreCase("increamental")) {
							list.add(row2.get("RANGE_FROM") + "-" + row2.get("RANGE_TO"));
							if (chargeFlag) {
								double previousValue = 0;
								double calculateIncremental = 0;
								String calIncrt = "";

								if (Double.parseDouble(String.valueOf(row2.get("RANGE_FROM"))) >= GRT
										|| Double.parseDouble(String.valueOf(row2.get("RANGE_TO"))) >= GRT) {

									List<Map<String, Object>> incrrow = jdbcTemplate.queryForList(
											PortTariffDetailsQueryUtil.GET_RATEPRICE_NEW_INCREAMENTAL, new Object[] { row1.get("PORT_TARIFF_SK"),
													bean.getGRT() });
									for (Map incrrowrow2 : incrrow) {

										if (Double.parseDouble(String.valueOf(incrrowrow2.get("RANGE_FROM"))) == 0) {

											previousValue = Double.parseDouble(String.valueOf(incrrowrow2.get("CHARGE_PER_UNIT")));
											calIncrt = calIncrt + String.valueOf(incrrowrow2.get("RANGE_TO")) + "*" + previousValue;

											calculateIncremental = calculateIncremental
													+ ((Double.parseDouble(String.valueOf(incrrowrow2.get("RANGE_TO"))))) * previousValue;

										} else {
											previousValue = Double.parseDouble(String.valueOf(incrrowrow2.get("CHARGE_PER_UNIT")));
											calculateIncremental = calculateIncremental
													+ ((Double.parseDouble(String.valueOf(incrrowrow2.get("RANGE_TO")))) - (Double.parseDouble(String
															.valueOf(incrrowrow2.get("RANGE_FROM"))) - 1)) * previousValue;
											calIncrt = calIncrt
													+ "+"
													+ ((Double.parseDouble(String.valueOf(incrrowrow2.get("RANGE_TO")))) + "-" + (Double
															.parseDouble(String.valueOf(incrrowrow2.get("RANGE_FROM"))) - 1)) + "*" + previousValue;
										}

										if (String.valueOf(incrrowrow2.get("SLAB_ON2")) != null
												&& !String.valueOf(incrrowrow2.get("SLAB_ON2")).equalsIgnoreCase("null")
												&& String.valueOf(incrrowrow2.get("Operation1")) != null
												&& !String.valueOf(incrrowrow2.get("Operation1")).equalsIgnoreCase("null")) {
											double chargevaule = isNumeric(String.valueOf(incrrowrow2.get("SLAB_ON2"))) ? Double.parseDouble(String
													.valueOf(incrrowrow2.get("SLAB_ON2"))) : getSlabonvalues(bean,
													String.valueOf(incrrowrow2.get("SLAB_ON2")), bean.getPortCode());

											calIncrt = calIncrt + " " + String.valueOf(incrrowrow2.get("Operation1")) + " "
													+ String.valueOf(row2.get("SLAB_ON2"));
											if (String.valueOf(incrrowrow2.get("Operation1")).trim().equalsIgnoreCase("+"))
												calculateIncremental = calculateIncremental + chargevaule;

											if (String.valueOf(incrrowrow2.get("Operation1")).trim().equalsIgnoreCase("*"))
												calculateIncremental = calculateIncremental * chargevaule;

											if (String.valueOf(incrrowrow2.get("Operation1")).trim().equalsIgnoreCase("-"))
												calculateIncremental = calculateIncremental - chargevaule;

											if (String.valueOf(incrrowrow2.get("Operation1")).trim().equalsIgnoreCase("/"))
												calculateIncremental = calculateIncremental / chargevaule;

											if (String.valueOf(incrrowrow2.get("Operation1")).trim().equalsIgnoreCase("%"))
												calculateIncremental = calculateIncremental % chargevaule;

										}
									}

									String calculationStr = String.valueOf(row2.get("CHARGE_PER_UNIT"));

									System.out.println("calculateIncremental--->" + calculateIncremental);
									value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT")));

									double diff = bean.getGRT() - (Double.parseDouble(String.valueOf(row2.get("RANGE_FROM"))) - 1);
									value = value * diff;
									calculationStr = calculationStr + " " + "*" + " " + diff;
									if (String.valueOf(row2.get("SLAB_ON2")) != null
											&& !String.valueOf(row2.get("SLAB_ON2")).equalsIgnoreCase("null")
											&& String.valueOf(row2.get("Operation1")) != null
											&& !String.valueOf(row2.get("Operation1")).equalsIgnoreCase("null")) {
										double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON2"))) ? Double.parseDouble(String.valueOf(row2
												.get("SLAB_ON2"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON2")), bean.getPortCode());

										calculationStr = calculationStr + " " + String.valueOf(row2.get("Operation1")) + " "
												+ String.valueOf(row2.get("SLAB_ON2"));
										if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("+"))
											value = value + chargevaule;

										if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("*"))
											value = value * chargevaule;

										if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("-"))
											value = value - chargevaule;

										if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("/"))
											value = value / chargevaule;

										if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("%"))
											value = value % chargevaule;

									}

									double sum = calculateIncremental + value;
									System.out.println(sum);
									if (calIncrt.equals("")) {
										list.add(calculationStr);
									} else {
										list.add(calIncrt + "+" + calculationStr);
									}

									list.add(sum);

									chargeFlag = false;

								} else {
									list.add("");
									list.add("");
									list.add("");

								}

							} else {
								list.add("");
								list.add("");
								list.add("");

							}
							list.add(row1.get("service_tax_Calc"));

						} else if (String.valueOf(row2.get("Type")).trim().equalsIgnoreCase("flat")) {
							list.add("");
							String calculationStr = String.valueOf(row2.get("CHARGE_PER_UNIT"));

							value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT")));
							if (String.valueOf(row2.get("SLAB_ON1")) != null && !String.valueOf(row2.get("SLAB_ON1")).equalsIgnoreCase("null")
									&& String.valueOf(row2.get("SLAB_ON2")) != null && !String.valueOf(row2.get("SLAB_ON2")).equalsIgnoreCase("null")
									&& String.valueOf(row2.get("Operation2")) != null
									&& !String.valueOf(row2.get("Operation2")).equalsIgnoreCase("null")
									&& String.valueOf(row2.get("Operation1")) != null
									&& !String.valueOf(row2.get("Operation1")).equalsIgnoreCase("null")) {

								double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON1"))) ? Double.parseDouble(String.valueOf(row2
										.get("SLAB_ON1"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON1")), bean.getPortCode());

								double chargevale2 = isNumeric(String.valueOf(row2.get("SLAB_ON2"))) ? Double.parseDouble(String.valueOf(row2
										.get("SLAB_ON2"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON2")), bean.getPortCode());

								if (String.valueOf(row2.get("Operation2")).trim().equalsIgnoreCase("+"))
									value = chargevaule + chargevale2;

								if (String.valueOf(row2.get("Operation2")).trim().equalsIgnoreCase("*"))
									value = chargevaule * chargevale2;

								if (String.valueOf(row2.get("Operation2")).trim().equalsIgnoreCase("-"))
									value = chargevaule - chargevale2;

								if (String.valueOf(row2.get("Operation2")).trim().equalsIgnoreCase("/"))
									value = chargevaule / chargevale2;

								if (String.valueOf(row2.get("Operation2")).trim().equalsIgnoreCase("%"))
									value = chargevaule % chargevale2;

								if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("+"))
									value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) + value;

								if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("*"))
									value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) * value;

								if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("-"))
									value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) - value;

								if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("/"))
									value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) / value;

								if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("%"))
									value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) % value;

								calculationStr = calculationStr + " " + String.valueOf(row2.get("Operation1")) + "("
										+ String.valueOf(row2.get("SLAB_ON1")) + " " + String.valueOf(row2.get("Operation2")) + " "
										+ String.valueOf(row2.get("SLAB_ON2")) + ")";
							} else if (String.valueOf(row2.get("SLAB_ON1")) != null && !String.valueOf(row2.get("SLAB_ON1")).equalsIgnoreCase("null")
									&& String.valueOf(row2.get("Operation1")) != null
									&& !String.valueOf(row2.get("Operation1")).equalsIgnoreCase("null")) {
								double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON1"))) ? Double.parseDouble(String.valueOf(row2
										.get("SLAB_ON1"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON1")), bean.getPortCode());

								value = chargevaule;

								if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("+"))
									value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) + value;

								if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("*"))
									value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) * value;

								if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("-"))
									value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) - value;

								if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("/"))
									value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) / value;

								if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("%"))
									value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) % value;
								System.out.println(chargevaule + "-->" + value);
								calculationStr = calculationStr + " " + String.valueOf(row2.get("Operation1")) + " ("
										+ String.valueOf(row2.get("SLAB_ON1")) + ")";

							}

							if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("BERTHING CHARGES (Overtime- fridays '&' Holidays)")
									&& DayOverArrival.trim().endsWith("FRIDAY")
									&& ( bean.getPortCode().trim().equals("OMSOH"))) {
								list.add(calculationStr);
								list.add(value);
							} 
							//2022 CHANGES BY SUG
							else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("BERTHING CHARGES (Overtime- fridays '&' Holidays)")
									&& DayOverArrival.trim().endsWith("SATURDAY")
									&& (bean.getPortCode().trim().equals("AEJE1") || bean.getPortCode().trim().equals("AEJE2")
											|| bean.getPortCode().trim().equals("AEJE3") || bean.getPortCode().trim().equals("AEJE4"))) {
								list.add(calculationStr);
								list.add(value);
							}
							//
							
							else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("BERTHING CHARGES (Overtime- fridays '&' Holidays)")
									&& (bean.getPortCode().trim().equals("AEJE1") || bean.getPortCode().trim().equals("AEJE2")
											|| bean.getPortCode().trim().equals("AEJE3") || bean.getPortCode().trim().equals("AEJE4") || bean.getPortCode().trim().equals("OMSOH"))) {
								list.add("-");
								list.add("0");
							} else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("UNBERTH HIRE CHARGES(Overtime- fridays '&' Holidays)")
									&& DayOverSailed.trim().endsWith("FRIDAY")
									&& ( bean.getPortCode().trim().equals("OMSOH"))) {
								list.add(calculationStr);
								list.add(value);
							}
							//2022 CHANGES BY SUG
							else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("UNBERTH HIRE CHARGES(Overtime- fridays '&' Holidays)")
									&& DayOverSailed.trim().endsWith("SATURDAY")
									&& (bean.getPortCode().trim().equals("AEJE1") || bean.getPortCode().trim().equals("AEJE2")
											|| bean.getPortCode().trim().equals("AEJE3") 	|| bean.getPortCode().trim().equals("AEJE4"))) {
								list.add(calculationStr);
								list.add(value);
							}
							//
							else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("UNBERTH HIRE CHARGES(Overtime- fridays '&' Holidays)")
									&& (bean.getPortCode().trim().equals("AEJE1") || bean.getPortCode().trim().equals("AEJE2")
											|| bean.getPortCode().trim().equals("AEJE3") || bean.getPortCode().trim().equals("AEJE4") || bean.getPortCode().trim().equals("OMSOH"))) {
								list.add("-");
								list.add("0");
							} else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("PILOTAGE-IN") && DayOverArrival.trim().endsWith("FRIDAY")
									&& bean.getPortCode().trim().equals("BHBAH")) {
								list.add(calculationStr + "*25/100");
								list.add(value + value * 25 / 100);
							} else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("PILOTAGE-OUT") && DayOverSailed.trim().endsWith("FRIDAY")
									&& bean.getPortCode().trim().equals("BHBAH")) {
								list.add(calculationStr + "*25/100");
								list.add(value + value * 25 / 100);
							} else {
								if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("PORT DUES")
										&& (bean.getPortCode().trim().equals("AEJE1") || bean.getPortCode().trim().equals("AEJE2") || bean
												.getPortCode().trim().equals("AEJE3") || bean
												.getPortCode().trim().equals("AEJE4")) && bean.getNODAY() > 3) {
									value = value + (0.1 * bean.getGRT()) * (bean.getNODAY() - 3);
									list.add(calculationStr);
									list.add(value);
								} else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("PORT DUES")
										&& (bean.getPortCode().trim().equals("OMSOH")) && bean.getNODAY() > 3) {
									value = value + (0.004235 * bean.getGRT()) * (bean.getNODAY() - 3);
									list.add(calculationStr);
									list.add(value);
								} else {
									list.add(calculationStr);
									list.add(value);
								}

							}

							list.add(row1.get("service_tax_Calc"));

						}
						list1.add(list);

						i++;
					}
					double exchangeRate = 1;
					List<Map<String, Object>> rowsex = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GETEXCHANGE_SALINGDATE, new Object[] {
							String.valueOf(row1.get("CURRENCY_CODE")), bean.getDepartureDate() });
					
					for (Map rows : rowsex) {
						exchangeRate = Double.parseDouble(String.valueOf(rows.get("value")));
						BigDecimal num = truncateDecimal(exchangeRate, 2);
						exchangeRate = num.doubleValue();
					}

					if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("SRL")) {
						exchangeRate = 3.75;
					} else if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("AED")
							|| String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("ABU")) {
						exchangeRate = 3.67;
					} else if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("BHD")) {
						exchangeRate = 0.377;
					} else if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("PKR")) {
						exchangeRate = 100.513;
					} else if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("IRS")) {
						exchangeRate = 63.13;
					}else if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("ORL")) {
						exchangeRate = 0.38;
					}else if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("IDR")) {
						
						try {
							
							Date date3 = sdf.parse(bean.getDepartureDate());
							Date date4 = sdf.parse("31/12/2020");
							
							if(date3.after(date4)){
								
								exchangeRate = 1400;
								
							}else{
								
								exchangeRate = 1180;
							}
							
						} catch (ParseException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}					
						
					}
					list1.add(calculation);
					list1.add(exchangeRate);
					list1.add(type);
					list1.add(chargeDetails);

					lPortTariffDetailsBean.add(list1);
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}

		return lPortTariffDetailsBean;
	}

	@Override
	public List getSOHARPorttariff(PortTariffDetailsBean bean) {
		List lPortTariffDetailsBean = new ArrayList();
		try {
			double GRT = bean.getGRT();
			double value = 0.0;
			double unitPrice = 0.0;

			String chargeDetails = "";
			String calculation = "";
			String DayOverArrival = "";
			String DayOverSailed = "";
			String berthnumber = "";
			String SaliedNUmber = "";
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int j = 0;
			List<Map<String, Object>> overRow = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.CALC_OVER_TIME,
					new Object[] { bean.getBerthedDate(), bean.getDepartureDate(), bean.getBerthedDate(),
					bean.getDepartureDate(), bean.getBerthedDate() });

			for (Map row1 : overRow) {
				DayOverArrival = String.valueOf(row1.get("ArrivalDay"));
				DayOverSailed = String.valueOf(row1.get("SaliedDay"));
				SaliedNUmber = String.valueOf(row1.get("SaliedNUmber"));
			}

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_CHARGETYPE_NEW,
					new Object[] { bean.getPortCode(), bean.getDepartureDate(), bean.getDepartureDate()  });
			for (Map row1 : rows1) {

				value = 0.0;
				ArrayList list = new ArrayList();

				chargeDetails = "";
				calculation = "";
				int i = 0;
				String unitvalu = "";
				String chargeType = "";
				boolean chargeFlag = true;
				ArrayList list1 = new ArrayList();
				list1.add(row1.get("CURRENCY_CODE"));
				String type = "";
				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_RATEPRICE_NEW,
						new Object[] { row1.get("PORT_TARIFF_SK") });
				for (Map row2 : rows2) {
					list = new ArrayList();
					if (i == 0) {
						list.add(row1.get("PORT_CHARGE_TYPE"));
					} else {
						list.add("");
					}

					list.add(row2.get("CHARGE_PER_UNIT"));
					value = 0.0;
					type = String.valueOf(row2.get("Type"));
					if (String.valueOf(row2.get("Type")).trim().equalsIgnoreCase("slab")) {
						list.add(row2.get("RANGE_FROM") + "-" + row2.get("RANGE_TO"));
						if (chargeFlag) {
							boolean condition = false;
							if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).contains("TUG")) {
								condition = Double.parseDouble(String.valueOf(row2.get("RANGE_FROM"))) >= getSlabonvalues(bean,
										String.valueOf("LOA"), bean.getPortCode())
										|| Double.parseDouble(String.valueOf(row2.get("RANGE_TO"))) >= getSlabonvalues(bean, String.valueOf("LOA"),
												bean.getPortCode());
							} else {
								condition = Double.parseDouble(String.valueOf(row2.get("RANGE_FROM"))) >= GRT
										|| Double.parseDouble(String.valueOf(row2.get("RANGE_TO"))) >= GRT;
							}
							System.out.println(String.valueOf(row1.get("PORT_CHARGE_TYPE")) + "condition" + condition);
							if (condition) {
								String calculationStr = String.valueOf(row2.get("CHARGE_PER_UNIT"));

								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT")));
								if (!String.valueOf(row1.get("PORT_CHARGE_TYPE")).contains("TUG")) {
									if (String.valueOf(row2.get("SLAB_ON1")) != null
											&& !String.valueOf(row2.get("SLAB_ON1")).equalsIgnoreCase("null")) {
										double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON1"))) ? Double.parseDouble(String.valueOf(row2
												.get("SLAB_ON1"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON1")), bean.getPortCode());
										calculationStr = calculationStr + " " + "*" + " " + String.valueOf(row2.get("SLAB_ON1"));
										value = value * chargevaule;
									}
								}

								if (String.valueOf(row2.get("SLAB_ON2")) != null && !String.valueOf(row2.get("SLAB_ON2")).equalsIgnoreCase("null")
										&& String.valueOf(row2.get("Operation1")) != null
										&& !String.valueOf(row2.get("Operation1")).equalsIgnoreCase("null")) {
									double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON2"))) ? Double.parseDouble(String.valueOf(row2
											.get("SLAB_ON2"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON2")), bean.getPortCode());

									calculationStr = calculationStr + " " + String.valueOf(row2.get("Operation1")) + " "
											+ String.valueOf(row2.get("SLAB_ON2"));
									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("+"))
										value = value + chargevaule;

									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("*"))
										value = value * chargevaule;

									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("-"))
										value = value - chargevaule;

									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("/"))
										value = value / chargevaule;

									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("%"))
										value = value % chargevaule;

								}

								if (String.valueOf(row2.get("SLAB_ON3")) != null && !String.valueOf(row2.get("SLAB_ON3")).equalsIgnoreCase("null")
										&& String.valueOf(row2.get("Operation3")) != null
										&& !String.valueOf(row2.get("Operation3")).equalsIgnoreCase("null")) {
									double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON3"))) ? Double.parseDouble(String.valueOf(row2
											.get("SLAB_ON3"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON3")), bean.getPortCode());

									calculationStr = calculationStr + " " + String.valueOf(row2.get("Operation3")) + " "
											+ String.valueOf(row2.get("SLAB_ON3"));
									if (String.valueOf(row2.get("Operation3")).trim().equalsIgnoreCase("+"))
										value = value + chargevaule;

									if (String.valueOf(row2.get("Operation3")).trim().equalsIgnoreCase("*"))
										value = value * chargevaule;

									if (String.valueOf(row2.get("Operation3")).trim().equalsIgnoreCase("-"))
										value = value - chargevaule;

									if (String.valueOf(row2.get("Operation3")).trim().equalsIgnoreCase("/"))
										value = value / chargevaule;

									if (String.valueOf(row2.get("Operation3")).trim().equalsIgnoreCase("%"))
										value = value % chargevaule;

								}

								if ((String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("TUG IN OVER TIME")
										|| String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("MOORING OVER TIME") || String.valueOf(
										row1.get("PORT_CHARGE_TYPE")).equals("PILOTAGE-IN"))
										&& DayOverArrival.trim().endsWith("FRIDAY")) {
									list.add(calculationStr);
									list.add(value);
								} else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("TUG IN OVER TIME")
										|| String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("MOORING OVER TIME")
										|| String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("PILOTAGE-IN")) {
									list.add("-");
									list.add("0");
								} else if ((String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("TUG OUT OVER TIME")
										|| String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("UNMOORING OVER TIME") || String.valueOf(
										row1.get("PORT_CHARGE_TYPE")).equals("PILOTAGE-OUT"))
										&& DayOverSailed.trim().endsWith("FRIDAY")) {

									list.add(calculationStr);
									list.add(value);
								} else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("TUG OUT OVER TIME")
										|| String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("UNMOORING OVER TIME")
										|| String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("PILOTAGE-OUT")) {
									list.add("-");
									list.add("0");
								} else {

									double nodays = getSlabonvalues(bean, "NODAY", bean.getPortCode());
									if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("PORT DUES")
											&& (bean.getPortCode().trim().equals("AEJE1") || bean.getPortCode().trim().equals("AEJE2")
													|| bean.getPortCode().trim().equals("AEJE3") || bean.getPortCode().trim().equals("AEJE4") || bean.getPortCode().trim().equals("OMSOH"))
											&& nodays > 3) {
										double first = 0.1 * bean.getGRT();
										double second = first * (nodays - 3);
										value = value + second;

										list.add(calculationStr + "+" + Math.floor(second));
										list.add(value);
									} else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("PORT DUES")
											&& (bean.getPortCode().trim().equals("AEJE1") || bean.getPortCode().trim().equals("AEJE2")
													|| bean.getPortCode().trim().equals("AEJE3") || bean.getPortCode().trim().equals("AEJE4") || bean.getPortCode().trim().equals("OMSOH"))
											&& nodays > 3) {
										double first = 0.004235 * bean.getGRT();
										double second = first * (nodays - 3);
										value = value + second;

										list.add(calculationStr + "+" + Math.floor(second));
										list.add(value);
									} else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).trim().contains("TUG")) {

										list.add(calculationStr);
										list.add(value);
									} else {
										list.add(calculationStr);
										list.add(value);
									}
								}

								chargeFlag = false;

							} else {
								list.add("");
								list.add("");
								list.add("");

							}

						} else {
							list.add("");
							list.add("");
							list.add("");

						}
						list.add(row1.get("service_tax_Calc"));

					} else if (String.valueOf(row2.get("Type")).trim().equalsIgnoreCase("increamental")) {
						list.add(row2.get("RANGE_FROM") + "-" + row2.get("RANGE_TO"));
						if (chargeFlag) {

							if (Double.parseDouble(String.valueOf(row2.get("RANGE_FROM"))) >= GRT
									|| Double.parseDouble(String.valueOf(row2.get("RANGE_TO"))) >= GRT) {
								double previousValue = 0;
								double calculateIncremental = 0;
								String calIncrt = "";
								List<Map<String, Object>> incrrow = jdbcTemplate.queryForList(
										PortTariffDetailsQueryUtil.GET_RATEPRICE_NEW_INCREAMENTAL,
										new Object[] { row1.get("PORT_TARIFF_SK"), bean.getGRT() });
								for (Map incrrowrow2 : incrrow) {

									if (Double.parseDouble(String.valueOf(incrrowrow2.get("RANGE_FROM"))) == 0) {

										previousValue = Double.parseDouble(String.valueOf(incrrowrow2.get("CHARGE_PER_UNIT")));
										calIncrt = calIncrt + String.valueOf(incrrowrow2.get("RANGE_TO")) + "*" + previousValue;

										calculateIncremental = calculateIncremental
												+ ((Double.parseDouble(String.valueOf(incrrowrow2.get("RANGE_TO"))))) * previousValue;

									} else {
										previousValue = Double.parseDouble(String.valueOf(incrrowrow2.get("CHARGE_PER_UNIT")));
										calculateIncremental = calculateIncremental
												+ ((Double.parseDouble(String.valueOf(incrrowrow2.get("RANGE_TO")))) - (Double.parseDouble(String
														.valueOf(incrrowrow2.get("RANGE_FROM"))) - 1)) * previousValue;
										calIncrt = calIncrt
												+ "+"
												+ ((Double.parseDouble(String.valueOf(incrrowrow2.get("RANGE_TO")))) - (Double.parseDouble(String
														.valueOf(incrrowrow2.get("RANGE_FROM"))) - 1)) + "*" + previousValue;
									}

									if (String.valueOf(incrrowrow2.get("SLAB_ON2")) != null
											&& !String.valueOf(incrrowrow2.get("SLAB_ON2")).equalsIgnoreCase("null")
											&& String.valueOf(incrrowrow2.get("Operation1")) != null
											&& !String.valueOf(incrrowrow2.get("Operation1")).equalsIgnoreCase("null")) {
										double chargevaule = isNumeric(String.valueOf(incrrowrow2.get("SLAB_ON2"))) ? Double.parseDouble(String
												.valueOf(incrrowrow2.get("SLAB_ON2"))) : getSlabonvalues(bean,
												String.valueOf(incrrowrow2.get("SLAB_ON2")), bean.getPortCode());

										calIncrt = calIncrt + " " + String.valueOf(incrrowrow2.get("Operation1")) + " "
												+ String.valueOf(row2.get("SLAB_ON2"));
										if (String.valueOf(incrrowrow2.get("Operation1")).trim().equalsIgnoreCase("+"))
											calculateIncremental = calculateIncremental + chargevaule;

										if (String.valueOf(incrrowrow2.get("Operation1")).trim().equalsIgnoreCase("*"))
											calculateIncremental = calculateIncremental * chargevaule;

										if (String.valueOf(incrrowrow2.get("Operation1")).trim().equalsIgnoreCase("-"))
											calculateIncremental = calculateIncremental - chargevaule;

										if (String.valueOf(incrrowrow2.get("Operation1")).trim().equalsIgnoreCase("/"))
											calculateIncremental = calculateIncremental / chargevaule;

										if (String.valueOf(incrrowrow2.get("Operation1")).trim().equalsIgnoreCase("%"))
											calculateIncremental = calculateIncremental % chargevaule;

									}
								}

								String calculationStr = String.valueOf(row2.get("CHARGE_PER_UNIT"));

								System.out.println(calculateIncremental);
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT")));

								double diff = bean.getGRT() - (Double.parseDouble(String.valueOf(row2.get("RANGE_FROM"))) - 1);
								value = value * diff;
								calculationStr = calculationStr + " " + "*" + " " + diff;
								if (String.valueOf(row2.get("SLAB_ON2")) != null && !String.valueOf(row2.get("SLAB_ON2")).equalsIgnoreCase("null")
										&& String.valueOf(row2.get("Operation1")) != null
										&& !String.valueOf(row2.get("Operation1")).equalsIgnoreCase("null")) {
									double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON2"))) ? Double.parseDouble(String.valueOf(row2
											.get("SLAB_ON2"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON2")), bean.getPortCode());

									calculationStr = calculationStr + " " + String.valueOf(row2.get("Operation1")) + " "
											+ String.valueOf(row2.get("SLAB_ON2"));
									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("+"))
										value = value + chargevaule;

									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("*"))
										value = value * chargevaule;

									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("-"))
										value = value - chargevaule;

									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("/"))
										value = value / chargevaule;

									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("%"))
										value = value % chargevaule;

								}

								double sum = calculateIncremental + value;
								System.out.println(sum);
								if (calIncrt.equals("")) {
									list.add(calculationStr);
								} else {
									list.add(calIncrt + "+" + calculationStr);
								}

								list.add(sum);

								chargeFlag = false;

							} else {
								list.add("");
								list.add("");
								list.add("");

							}

						} else {
							list.add("");
							list.add("");
							list.add("");

						}
						list.add(row1.get("service_tax_Calc"));

					} else if (String.valueOf(row2.get("Type")).trim().equalsIgnoreCase("flat")) {
						list.add("");
						String calculationStr = String.valueOf(row2.get("CHARGE_PER_UNIT"));

						value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT")));
						if (String.valueOf(row2.get("SLAB_ON1")) != null && !String.valueOf(row2.get("SLAB_ON1")).equalsIgnoreCase("null")
								&& String.valueOf(row2.get("SLAB_ON2")) != null && !String.valueOf(row2.get("SLAB_ON2")).equalsIgnoreCase("null")
								&& String.valueOf(row2.get("Operation2")) != null && !String.valueOf(row2.get("Operation2")).equalsIgnoreCase("null")
								&& String.valueOf(row2.get("Operation1")) != null && !String.valueOf(row2.get("Operation1")).equalsIgnoreCase("null")) {

							double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON1"))) ? Double.parseDouble(String.valueOf(row2
									.get("SLAB_ON1"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON1")), bean.getPortCode());

							double chargevale2 = isNumeric(String.valueOf(row2.get("SLAB_ON2"))) ? Double.parseDouble(String.valueOf(row2
									.get("SLAB_ON2"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON2")), bean.getPortCode());

							if (String.valueOf(row2.get("Operation2")).trim().equalsIgnoreCase("+"))
								value = chargevaule + chargevale2;

							if (String.valueOf(row2.get("Operation2")).trim().equalsIgnoreCase("*"))
								value = chargevaule * chargevale2;

							if (String.valueOf(row2.get("Operation2")).trim().equalsIgnoreCase("-"))
								value = chargevaule - chargevale2;

							if (String.valueOf(row2.get("Operation2")).trim().equalsIgnoreCase("/"))
								value = chargevaule / chargevale2;

							if (String.valueOf(row2.get("Operation2")).trim().equalsIgnoreCase("%"))
								value = chargevaule % chargevale2;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("+"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) + value;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("*"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) * value;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("-"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) - value;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("/"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) / value;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("%"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) % value;

							calculationStr = calculationStr + " " + String.valueOf(row2.get("Operation1")) + "("
									+ String.valueOf(row2.get("SLAB_ON1")) + " " + String.valueOf(row2.get("Operation2")) + " "
									+ String.valueOf(row2.get("SLAB_ON2")) + ")";
						} else if (String.valueOf(row2.get("SLAB_ON1")) != null && !String.valueOf(row2.get("SLAB_ON1")).equalsIgnoreCase("null")
								&& String.valueOf(row2.get("Operation1")) != null && !String.valueOf(row2.get("Operation1")).equalsIgnoreCase("null")) {
							double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON1"))) ? Double.parseDouble(String.valueOf(row2
									.get("SLAB_ON1"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON1")), bean.getPortCode());

							value = chargevaule;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("+"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) + value;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("*"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) * value;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("-"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) - value;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("/"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) / value;

							if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("%"))
								value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) % value;
							System.out.println(chargevaule + "-->" + value);
							calculationStr = calculationStr + " " + String.valueOf(row2.get("Operation1")) + " ("
									+ String.valueOf(row2.get("SLAB_ON1")) + ")";

						}

						if ((String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("TUG IN OVER TIME")
								|| String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("MOORING OVER TIME") || String.valueOf(
								row1.get("PORT_CHARGE_TYPE")).equals("PILOTAGE-IN"))
								&& DayOverArrival.trim().endsWith("FRIDAY")) {
							list.add(calculationStr);
							list.add(value);
						} else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("TUG IN OVER TIME")
								|| String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("MOORING OVER TIME")
								|| String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("PILOTAGE-IN")) {
							list.add("-");
							list.add("0");
						} else if ((String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("TUG OUT OVER TIME")
								|| String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("UNMOORING OVER TIME") || String.valueOf(
								row1.get("PORT_CHARGE_TYPE")).equals("PILOTAGE-OUT"))
								&& DayOverSailed.trim().endsWith("FRIDAY")) {
							list.add(calculationStr);
							list.add(value);
						} else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("TUG OUT OVER TIME")
								|| String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("UNMOORING OVER TIME")
								|| String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("PILOTAGE-OUT")) {
							list.add("-");
							list.add("0");
						} else {
							if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("PORT DUES")
									&& (bean.getPortCode().trim().equals("AEJE1") || bean.getPortCode().trim().equals("AEJE2") || bean.getPortCode()
											.trim().equals("AEJE3") || bean.getPortCode()
											.trim().equals("AEJE4")) && bean.getNODAY() > 3) {
								value = value + (0.1 * bean.getGRT()) * (bean.getNODAY() - 3);
								list.add(calculationStr);
								list.add(value);
							} else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("PORT DUES")
									&& (bean.getPortCode().trim().equals("OMSOH")) && bean.getNODAY() > 3) {
								value = value + (0.004235 * bean.getGRT()) * (bean.getNODAY() - 3);
								list.add(calculationStr);
								list.add(value);
							} else {
								list.add(calculationStr);
								list.add(value);
							}

						}

						list.add(row1.get("service_tax_Calc"));

					}
					list1.add(list);

					i++;
				}
				double exchangeRate = 1;
				List<Map<String, Object>> rowsex = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GETEXCHANGE_SALINGDATE,
						new Object[] { String.valueOf(row1.get("CURRENCY_CODE")), bean.getDepartureDate() });
				for (Map rows : rowsex) {
					exchangeRate = Double.parseDouble(String.valueOf(rows.get("value")));
					BigDecimal num = truncateDecimal(exchangeRate, 2);
					exchangeRate = num.doubleValue();
				}

				if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("SRL")) {
					exchangeRate = 3.75;
				} else if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("AED")
						|| String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("ABU")) {
					exchangeRate = 3.67;
				} else if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("BHD")) {
					exchangeRate = 0.377;
				} else if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("PKR")) {
					exchangeRate = 100.513;
				} else if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("ORL")) {
					exchangeRate = 0.38;
				}else if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("IRS")) {
					exchangeRate = 66.65;
				}else if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("ORL")) {
					exchangeRate = 0.38;
				}
				list1.add(calculation);
				list1.add(exchangeRate);
				list1.add(type);
				list1.add(chargeDetails);

				lPortTariffDetailsBean.add(list1);

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}

		return lPortTariffDetailsBean;
	}

	@Override
	public List getSHBSHKPorttariff(PortTariffDetailsBean bean) {
		List lPortTariffDetailsBean = new ArrayList();
		try {
			double GRT = bean.getGRT();
			double value = 0.0;
			double unitPrice = 0.0;

			String chargeDetails = "";
			String calculation = "";
			String DayOverArrival = "";
			String DayOverSailed = "";
			String berthnumber = "";
			String SaliedNUmber = "";

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int j = 0;
			List<Map<String, Object>> overRow = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.CALC_OVER_TIME,
					new Object[] { bean.getBerthedDate(), bean.getDepartureDate(), bean.getBerthedDate(),
					bean.getDepartureDate(), bean.getBerthedDate() });

			for (Map row1 : overRow) {
				DayOverArrival = String.valueOf(row1.get("ArrivalDay"));
				DayOverSailed = String.valueOf(row1.get("SaliedDay"));
				SaliedNUmber = String.valueOf(row1.get("SaliedNUmber"));

			}

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_CHARGETYPE_NEW,
					new Object[] { bean.getPortCode(), bean.getDepartureDate(), bean.getDepartureDate()  });
			for (Map row1 : rows1) {

				if (Integer.parseInt(bean.getTotalDaysFromArrival()) >= 80
						&& (bean.getPortCode().trim().equalsIgnoreCase("INPAV") || bean.getPortCode().trim().equalsIgnoreCase("COK"))
						&& String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("PORT DUES")) {
				} else {
					value = 0.0;
					ArrayList list = new ArrayList();

					chargeDetails = "";
					calculation = "";
					int i = 0;
					String unitvalu = "";
					String chargeType = "";
					boolean chargeFlag = true;
					ArrayList list1 = new ArrayList();
					list1.add(row1.get("CURRENCY_CODE"));
					String type = "";
					List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_RATEPRICE_NEW,
							new Object[] { row1.get("PORT_TARIFF_SK") });
					for (Map row2 : rows2) {
						list = new ArrayList();
						if (i == 0) {
							list.add(row1.get("PORT_CHARGE_TYPE"));
						} else {
							list.add("");
						}

						if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("BERTHING DUES") && bean.getPortCode().equals("KWSAA")) {
							double loa = isNumeric(bean.getLOA()) ? Double.parseDouble(bean.getLOA()) : 100;
							if (bean.getLOA().indexOf("/") != -1) {
								loa = Double.parseDouble(bean.getLOA().substring(0, bean.getLOA().indexOf("/")));
							}

							loa = Math.round(loa);
							if (loa < 77)
								value = 30;
							else if (loa < 182)
								value = 50;
							else if (loa < 222)
								value = 70;
							else
								value = 90;

							list.add(value);
						} else {
							list.add(row2.get("CHARGE_PER_UNIT"));
						}

						value = 0.0;
						type = String.valueOf(row2.get("Type"));
						if (String.valueOf(row2.get("Type")).trim().equalsIgnoreCase("slab")) {
							list.add(row2.get("RANGE_FROM") + "-" + row2.get("RANGE_TO"));
							if (chargeFlag) {

								if (Double.parseDouble(String.valueOf(row2.get("RANGE_FROM"))) >= GRT
										|| Double.parseDouble(String.valueOf(row2.get("RANGE_TO"))) >= GRT) {
									String calculationStr = String.valueOf(row2.get("CHARGE_PER_UNIT"));

									value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT")));

									if (String.valueOf(row2.get("SLAB_ON1")) != null
											&& !String.valueOf(row2.get("SLAB_ON1")).equalsIgnoreCase("null")) {
										double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON1"))) ? Double.parseDouble(String.valueOf(row2
												.get("SLAB_ON1"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON1")), bean.getPortCode());
										calculationStr = calculationStr + " " + "*" + " " + String.valueOf(row2.get("SLAB_ON1"));
										value = value * chargevaule;
									}

									if (String.valueOf(row2.get("SLAB_ON2")) != null
											&& !String.valueOf(row2.get("SLAB_ON2")).equalsIgnoreCase("null")
											&& String.valueOf(row2.get("Operation1")) != null
											&& !String.valueOf(row2.get("Operation1")).equalsIgnoreCase("null")) {
										double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON2"))) ? Double.parseDouble(String.valueOf(row2
												.get("SLAB_ON2"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON2")), bean.getPortCode());

										calculationStr = calculationStr + " " + String.valueOf(row2.get("Operation1")) + " "
												+ String.valueOf(row2.get("SLAB_ON2"));
										if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("+"))
											value = value + chargevaule;

										if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("*"))
											value = value * chargevaule;

										if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("-"))
											value = value - chargevaule;

										if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("/"))
											value = value / chargevaule;

										if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("%"))
											value = value % chargevaule;

									}

									if (String.valueOf(row2.get("SLAB_ON3")) != null
											&& !String.valueOf(row2.get("SLAB_ON3")).equalsIgnoreCase("null")
											&& String.valueOf(row2.get("Operation3")) != null
											&& !String.valueOf(row2.get("Operation3")).equalsIgnoreCase("null")) {
										double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON3"))) ? Double.parseDouble(String.valueOf(row2
												.get("SLAB_ON3"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON3")), bean.getPortCode());

										calculationStr = calculationStr + " " + String.valueOf(row2.get("Operation3")) + " "
												+ String.valueOf(row2.get("SLAB_ON3"));
										if (String.valueOf(row2.get("Operation3")).trim().equalsIgnoreCase("+"))
											value = value + chargevaule;

										if (String.valueOf(row2.get("Operation3")).trim().equalsIgnoreCase("*"))
											value = value * chargevaule;

										if (String.valueOf(row2.get("Operation3")).trim().equalsIgnoreCase("-"))
											value = value - chargevaule;

										if (String.valueOf(row2.get("Operation3")).trim().equalsIgnoreCase("/"))
											value = value / chargevaule;

										if (String.valueOf(row2.get("Operation3")).trim().equalsIgnoreCase("%"))
											value = value % chargevaule;

									}

									String prevPort = "";
									String nextPort = "";
									List<Map<String, Object>> pervrow = jdbcTemplate.queryForList(
											PortTariffDetailsQueryUtil.CHECKING_PERVIOUS_NEXT_PORT,
											new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq()) - 1) });
									for (Map prev : pervrow) {
										prevPort = String.valueOf(prev.get("to_PORT"));
									}

									List<Map<String, Object>> nextrow = jdbcTemplate.queryForList(
											PortTariffDetailsQueryUtil.CHECKING_PERVIOUS_NEXT_PORT,
											new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq()) + 1) });
									for (Map next : nextrow) {
										nextPort = String.valueOf(next.get("to_PORT"));
									}

									if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).trim().equals("PORT DUES")
											&& (prevPort.trim().equals("KWSWK") || prevPort.trim().equals("KWSAA"))) {

										list.add("-");
										list.add("0");
									} else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).trim().equals("PORT CLEARANCE CERTIFICATE")
											&& (nextPort.trim().equals("KWSWK") || nextPort.trim().equals("KWSAA"))) {

										list.add("-");
										list.add("0");
									} else {
										list.add(calculationStr);
										list.add(value);
									}

									chargeFlag = false;

								} else {
									list.add("");
									list.add("");
									list.add("");

								}

							} else {
								list.add("");
								list.add("");
								list.add("");

							}
							list.add(row1.get("service_tax_Calc"));

						} else if (String.valueOf(row2.get("Type")).trim().equalsIgnoreCase("flat")) {
							list.add("");
							String calculationStr = String.valueOf(row2.get("CHARGE_PER_UNIT"));
							double days = Double.parseDouble(SaliedNUmber);

							value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT")));
							if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("BERTHING DUES") && bean.getPortCode().equals("KWSAA")) {

								double loa = isNumeric(bean.getLOA()) ? Double.parseDouble(bean.getLOA()) : 100;
								if (bean.getLOA().indexOf("/") != -1) {
									loa = Double.parseDouble(bean.getLOA().substring(0, bean.getLOA().indexOf("/")));
								}

								loa = Math.round(loa);
								if (loa < 77)
									value = 30;
								else if (loa < 182)
									value = 50;
								else if (loa < 222)
									value = 70;
								else
									value = 90;

								calculationStr = value + "*" + Math.round(days + 1);
								value = value * Math.round(days + 1);
							} else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("BERTHING DUES") && bean.getPortCode().equals("KWSWK")) {

								calculationStr = value + "*" + Math.round(days + 1);
								value = value * Math.round(days + 1);
							} else {
								if (String.valueOf(row2.get("SLAB_ON1")) != null && !String.valueOf(row2.get("SLAB_ON1")).equalsIgnoreCase("null")
										&& String.valueOf(row2.get("SLAB_ON2")) != null
										&& !String.valueOf(row2.get("SLAB_ON2")).equalsIgnoreCase("null")
										&& String.valueOf(row2.get("Operation2")) != null
										&& !String.valueOf(row2.get("Operation2")).equalsIgnoreCase("null")
										&& String.valueOf(row2.get("Operation1")) != null
										&& !String.valueOf(row2.get("Operation1")).equalsIgnoreCase("null")) {

									double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON1"))) ? Double.parseDouble(String.valueOf(row2
											.get("SLAB_ON1"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON1")), bean.getPortCode());

									double chargevale2 = isNumeric(String.valueOf(row2.get("SLAB_ON2"))) ? Double.parseDouble(String.valueOf(row2
											.get("SLAB_ON2"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON2")), bean.getPortCode());

									if (String.valueOf(row2.get("Operation2")).trim().equalsIgnoreCase("+"))
										value = chargevaule + chargevale2;

									if (String.valueOf(row2.get("Operation2")).trim().equalsIgnoreCase("*"))
										value = chargevaule * chargevale2;

									if (String.valueOf(row2.get("Operation2")).trim().equalsIgnoreCase("-"))
										value = chargevaule - chargevale2;

									if (String.valueOf(row2.get("Operation2")).trim().equalsIgnoreCase("/"))
										value = chargevaule / chargevale2;

									if (String.valueOf(row2.get("Operation2")).trim().equalsIgnoreCase("%"))
										value = chargevaule % chargevale2;

									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("+"))
										value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) + value;

									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("*"))
										value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) * value;

									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("-"))
										value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) - value;

									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("/"))
										value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) / value;

									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("%"))
										value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) % value;

									calculationStr = calculationStr + " " + String.valueOf(row2.get("Operation1")) + "("
											+ String.valueOf(row2.get("SLAB_ON1")) + " " + String.valueOf(row2.get("Operation2")) + " "
											+ String.valueOf(row2.get("SLAB_ON2")) + ")";
								} else if (String.valueOf(row2.get("SLAB_ON1")) != null
										&& !String.valueOf(row2.get("SLAB_ON1")).equalsIgnoreCase("null")
										&& String.valueOf(row2.get("Operation1")) != null
										&& !String.valueOf(row2.get("Operation1")).equalsIgnoreCase("null")) {
									double chargevaule = isNumeric(String.valueOf(row2.get("SLAB_ON1"))) ? Double.parseDouble(String.valueOf(row2
											.get("SLAB_ON1"))) : getSlabonvalues(bean, String.valueOf(row2.get("SLAB_ON1")), bean.getPortCode());

									value = chargevaule;

									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("+"))
										value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) + value;

									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("*"))
										value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) * value;

									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("-"))
										value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) - value;

									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("/"))
										value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) / value;

									if (String.valueOf(row2.get("Operation1")).trim().equalsIgnoreCase("%"))
										value = Double.parseDouble(String.valueOf(row2.get("CHARGE_PER_UNIT"))) % value;

									calculationStr = calculationStr + " " + String.valueOf(row2.get("Operation1")) + " ("
											+ String.valueOf(row2.get("SLAB_ON1")) + ")";

								}
							}

							String prevPort = "";
							String nextPort = "";
							List<Map<String, Object>> pervrow = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.CHECKING_PERVIOUS_NEXT_PORT,
									new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq()) - 1) });
							for (Map prev : pervrow) {
								prevPort = String.valueOf(prev.get("to_PORT"));
							}
							List<Map<String, Object>> nextrow = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.CHECKING_PERVIOUS_NEXT_PORT,
									new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq()) + 1) });
							for (Map next : nextrow) {
								nextPort = String.valueOf(next.get("to_PORT"));
							}

							if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("PORT DUES")
									&& (prevPort.trim().equals("KWSWK") || prevPort.trim().equals("KWSAA"))) {

								list.add("-");
								list.add("0");
							} else if (String.valueOf(row1.get("PORT_CHARGE_TYPE")).equals("PORT CLEARANCE CERTIFICATE")
									&& (nextPort.trim().equals("KWSWK") || nextPort.trim().equals("KWSAA"))) {

								list.add("-");
								list.add("0");
							} else {

								list.add(calculationStr);
								list.add(value);
							}

							list.add(row1.get("service_tax_Calc"));

						}
						list1.add(list);

						i++;
					}
					double exchangeRate = 1;
					List<Map<String, Object>> rowsex = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GETEXCHANGE_SALINGDATE, new Object[] {
							String.valueOf(row1.get("CURRENCY_CODE")), bean.getDepartureDate() });
					for (Map rows : rowsex) {
						exchangeRate = Double.parseDouble(String.valueOf(rows.get("value")));
						BigDecimal num = truncateDecimal(exchangeRate, 2);
						exchangeRate = num.doubleValue();
					}
					/*
					 * if (bean.getPortCode().trim().equals("AEJE1") ||
					 * bean.getPortCode().trim().equals("ABU")) { exchangeRate =
					 * 3.67; } else if
					 * (bean.getPortCode().trim().equals("SADMM")) {
					 * exchangeRate = 3.75; } else if
					 * (bean.getPortCode().trim().equals("BHBAH")) {
					 * exchangeRate = 0.38; } else if
					 * (bean.getPortCode().trim().equals("KWSWK") ||
					 * bean.getPortCode().trim().equals("KWSAA")) { exchangeRate
					 * = 0.28; }
					 */
					if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("SRL")) {
						exchangeRate = 3.75;
					} else if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("AED")
							|| String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("ABU")) {
						exchangeRate = 3.67;
					} else if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("BHD")) {
						exchangeRate = 0.377;
					} else if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("KWD")) {
						exchangeRate = 0.28;
					} else if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("PKR")) {
						exchangeRate = 100.513;
					}else if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("IRS")) {
						exchangeRate = 66.65;
					}else if (String.valueOf(row1.get("CURRENCY_CODE")).trim().equals("ORL")) {
						exchangeRate = 0.38;
					}
					list1.add(calculation);
					list1.add(exchangeRate);
					list1.add(type);
					list1.add(chargeDetails);

					lPortTariffDetailsBean.add(list1);
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}

		return lPortTariffDetailsBean;
	}

	public static boolean isNumeric(String str) {
		try {
			double d = Double.parseDouble(str);
		} catch (NumberFormatException nfe) {
			return false;
		}
		return true;
	}

	public double getSlabonvalues(PortTariffDetailsBean bean, String slabon, String portcode) {
		double chargeonvalue = 0.0;

		String chargeon = slabon.trim();
		if (chargeon.equals("NA")) {
			chargeonvalue = bean.getNA();

		} else if (chargeon.equals("GRT")) {
			chargeonvalue = bean.getGRT();
		} else if (chargeon.equals("NRT")) {
			chargeonvalue = bean.getNRT();
		} else if (chargeon.equals("ASSIST")) {
			chargeonvalue = bean.getASSIST();
		} else if (chargeon.equals("NOCALL")) {
			chargeonvalue = bean.getNOCALL();
		} else if (chargeon.equals("TUGHRS")) {
			if (portcode.equals("AEKHL") || portcode.equals("AECSP")) {
				chargeonvalue = bean.getTUGHRS();
			} else {
				chargeonvalue = Math.round(bean.getTUGHRS());
			}
			System.out.println(bean.getTUGHRS());
		} else if (chargeon.equals("BERTHHRS")) {
			chargeonvalue = bean.getBERTHHRS();
		} else if (chargeon.equals("ANCHHRS")) {
			chargeonvalue = bean.getANCHHRS();
		} else if (chargeon.equals("TCALL")) {
			chargeonvalue = bean.getTCALL();
		} else if (chargeon.equals("LOA")) {
			double loa = isNumeric(bean.getLOA()) ? Double.parseDouble(bean.getLOA()) : 100;
			if (bean.getLOA().indexOf("/") != -1) {
				loa = Double.parseDouble(bean.getLOA().substring(0, bean.getLOA().indexOf("/")));
			}
			chargeonvalue = loa;
		} else if (chargeon.equals("OTHRS")) {
			System.out.println("bean.getOTHRS()" + bean.getOTHRS() + "Math.ceil(bean.getOTHRS())" + Math.ceil(bean.getOTHRS()));
			chargeonvalue = Math.round(Math.ceil(bean.getOTHRS()));
		} else if (chargeon.equals("GRANEHRS")) {
			chargeonvalue = bean.getGRANEHRS();
		} else if (chargeon.equals("DISTONS")) {
			chargeonvalue = bean.getDISTONS();
		} else if (chargeon.equals("LOADTONS")) {
			chargeonvalue = bean.getLOADTONS();
		} else if (chargeon.equals("PILOTAGE")) {
			chargeonvalue = bean.getPILOTAGE();
		} else if (chargeon.equals("UNBERTH")) {
			chargeonvalue = bean.getUNBERTH();
		} else if (chargeon.equals("TUGINHRS")) {
			chargeonvalue = bean.getTUGINHRS();
		} else if (chargeon.equals("TUGOUTHRS")) {
			chargeonvalue = bean.getTUGOUTHRS();
		} else if (chargeon.equals("HATCHCOVER")) {
			chargeonvalue = bean.getHATCHCOVER();
		} else if (chargeon.equals("GEARBOX")) {
			chargeonvalue = bean.getGEARBOX();
		} else if (chargeon.equals("UNITS")) {
			chargeonvalue = bean.getUNITS();
		} else if (chargeon.equals("REGTONNAGE")) {
			chargeonvalue = convertDoubleString(bean.getRegtonnage());
		} else if (chargeon.equals("NOHRS")) {
			if (portcode.trim().equals("INCOK")) {
				chargeonvalue = Math.round(Math.ceil(bean.getNOHRS()));
			} else if (portcode.trim().equals("VIZAG")) {
				chargeonvalue = Math.round(Math.ceil(bean.getNOHRS())) + 24;
			} else if (portcode.trim().equals("AEKHL") || portcode.equals("AECSP")) {
				chargeonvalue = Math.round(bean.getNOHRS());
			} else if (portcode.trim().equals("SAGT")) {
				chargeonvalue =  Math.ceil(bean.getNOHRS());
			} 
			
			 else if (portcode.trim().equals("JCT")) {
					chargeonvalue =  Math.ceil(bean.getNOHRS());
				} 
			
			else {
				chargeonvalue = Math.round(bean.getNOHRS());
			}
		} else if (chargeon.equals("NODAY")) {

			/*
			 * if (portcode.trim().equals("SADMM") ||
			 * portcode.trim().equals("SAJUB")) { chargeonvalue =
			 * Math.round(bean.getNODAY() / 24) + 1; } else {
			 */
			// chargeonvalue = Math.round(Math.ceil(bean.getNODAY() / 24));

			if (portcode.trim().equals("BHBAH")) {
				chargeonvalue = Math.round(Math.ceil(bean.getNODAY() / 24));
			} else if (portcode.trim().equals("SADMM") || portcode.trim().equals("SAJUB")) {
				chargeonvalue = Math.round(Math.ceil(bean.getNODAY() / 24));
				chargeonvalue = chargeonvalue > 1 ? chargeonvalue + 1 : chargeonvalue;
			} else {
				chargeonvalue = Math.round(Math.ceil(bean.getNOHRS() / 24));
			}
			
			System.out.println("NODAY----"+chargeonvalue) ;
			System.out.println("PORTCODE----"+portcode) ;
			System.out.println("eosp----"+bean.getArrivedharbourEOSP()) ;

			System.out.println("cosp----"+bean.getDepartureDate()) ;

			/* } */

		} else if (chargeon.equals("NOMOVES")) {
			chargeonvalue = 2;// bean.getNOMOVES();
		} else {
			chargeonvalue = 0;
		}
		return chargeonvalue;
	}

	public List getporttariff(PortTariffDetailsBean bean) {
		List lPortTariffDetailsBean = new ArrayList();
		try {
			double GRT = bean.getGRT();
			double value = 0.0;
			double unitPrice = 0.0;

			String chargeDetails = "";
			String calculation = "";

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int j = 0;
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_CHARGETYPE,
					new Object[] { bean.getPortCode() });
			for (Map row1 : rows1) {
				value = 0.0;
				ArrayList list = new ArrayList();

				chargeDetails = "";
				calculation = "";

				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_PORTTARIFF,
						new Object[] { bean.getPortCode(), String.valueOf(row1.get("PORT_CHARGE_TYPE")) });
				for (Map row2 : rows2) {
					int i = 0;
					String unitvalu = "(";
					double chargeonvalue = 0.0;
					unitPrice = 0.0;

					String chargeon = String.valueOf(row2.get("charge_on"));
					if (chargeon.equals("NA")) {
						chargeonvalue = bean.getNA();

					} else if (chargeon.equals("GRT")) {
						chargeonvalue = bean.getGRT();
					} else if (chargeon.equals("NRT")) {
						chargeonvalue = bean.getNRT();
					} else if (chargeon.equals("ASSIST")) {
						chargeonvalue = bean.getASSIST();
					} else if (chargeon.equals("NOCALL")) {
						chargeonvalue = bean.getNOCALL();
					} else if (chargeon.equals("TUGHRS")) {
						chargeonvalue = bean.getTUGHRS();
					} else if (chargeon.equals("BERTHHRS")) {
						chargeonvalue = bean.getBERTHHRS();
					} else if (chargeon.equals("ANCHHRS")) {
						chargeonvalue = bean.getANCHHRS();
					} else if (chargeon.equals("TCALL")) {
						chargeonvalue = bean.getTCALL();
					} else if (chargeon.equals("LOA")) {
						double loa = isNumeric(bean.getLOA()) ? Double.parseDouble(bean.getLOA()) : 100;
						if (bean.getLOA().indexOf("/") != -1) {
							loa = Double.parseDouble(bean.getLOA().substring(0, bean.getLOA().indexOf("/")));
						}
						chargeonvalue = loa;
					} else if (chargeon.equals("OTHRS")) {
						chargeonvalue = bean.getOTHRS();
					} else if (chargeon.equals("GRANEHRS")) {
						chargeonvalue = bean.getGRANEHRS();
					} else if (chargeon.equals("DISTONS")) {
						chargeonvalue = bean.getDISTONS();
					} else if (chargeon.equals("LOADTONS")) {
						chargeonvalue = bean.getLOADTONS();
					} else if (chargeon.equals("PILOTAGE")) {
						chargeonvalue = bean.getPILOTAGE();
					} else if (chargeon.equals("UNBERTH")) {
						chargeonvalue = bean.getUNBERTH();
					} else if (chargeon.equals("HATCHCOVER")) {
						chargeonvalue = bean.getHATCHCOVER();
					} else if (chargeon.equals("GEARBOX")) {
						chargeonvalue = bean.getGEARBOX();
					} else if (chargeon.equals("UNITS")) {
						chargeonvalue = bean.getUNITS();
					} else if (chargeon.equals("NOHRS")) {
						chargeonvalue = bean.getNOHRS();
					} else if (chargeon.equals("NODAY")) {
						chargeonvalue = Math.round(bean.getNOHRS() / 24);
					} else if (chargeon.equals("NOMOVES")) {
						chargeonvalue = bean.getNOMOVES();
					} else {
						chargeonvalue = 1;
					}
					boolean chargeFlag = true;
					ArrayList list1 = new ArrayList();
					list1.add(row1.get("CURRENCY_CODE"));
					List<Map<String, Object>> rows3 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_RATEPRICE,
							new Object[] { bean.getPortCode(), String.valueOf(row1.get("PORT_CHARGE_TYPE")), String.valueOf(row2.get("charge_on")) });
					for (Map row3 : rows3) {
						list = new ArrayList();
						if (i == 0) {
							list.add(row1.get("PORT_CHARGE_TYPE"));
						} else {
							list.add("");
						}

						list.add(row3.get("RANGE_FROM") + "-" + row3.get("RANGE_TO"));
						list.add(row3.get("CHARGE_PER_UNIT"));

						String val = String.valueOf(row3.get("is_increamental")) == null ? "false" : String.valueOf(row3.get("is_increamental"));
						double range = Double.parseDouble(String.valueOf(row3.get("RANGE_TO")))
								- Double.parseDouble(String.valueOf(row3.get("RANGE_FROM")));
						list.add("");

						if (val.equalsIgnoreCase("true")) {
							if (chargeFlag) {

								if (Double.parseDouble(String.valueOf(row3.get("RANGE_FROM"))) >= GRT
										|| Double.parseDouble(String.valueOf(row3.get("RANGE_TO"))) >= GRT) {
									chargeFlag = false;
									unitPrice = (GRT - Double.parseDouble(String.valueOf(row3.get("RANGE_FROM"))))
											* Double.parseDouble(String.valueOf(row3.get("CHARGE_PER_UNIT")))
											+ Double.parseDouble(String.valueOf(row3.get("RANGE_TO")));
									chargeFlag = false;
									unitvalu = "((" + GRT + "-" + Double.parseDouble(String.valueOf(row3.get("RANGE_FROM"))) + ")" + "*"
											+ Double.parseDouble(String.valueOf(row3.get("CHARGE_PER_UNIT"))) + "+"
											+ Double.parseDouble(String.valueOf(row3.get("RANGE_TO"))) + ")";

									list.add(row3.get("CHARGE_PER_UNIT") + "*" + row2.get("charge_on"));
									list.add(row3.get("CHARGE_PER_UNIT"));

								} else {
									list.add("");

								}

							} else {
								list.add("");

							}
						} else {
							if (chargeFlag) {

								if (Double.parseDouble(String.valueOf(row3.get("RANGE_FROM"))) >= GRT
										|| Double.parseDouble(String.valueOf(row3.get("RANGE_TO"))) >= GRT) {
									list.add(row3.get("CHARGE_PER_UNIT") + "*" + row2.get("charge_on"));
									list.add(row3.get("CHARGE_PER_UNIT"));

									chargeFlag = false;
									unitPrice = unitPrice + Double.parseDouble(String.valueOf(row3.get("CHARGE_PER_UNIT")));
									chargeFlag = false;
									unitvalu = String.valueOf(unitPrice);

								} else {
									list.add("");

								}
							} else {
								list.add("");

							}
						}

						list.add(val);
						list1.add(list);
						i++;
					}
					if (value != 0.0) {
						value = value * (unitPrice * chargeonvalue);
					} else {
						value = unitPrice * chargeonvalue;
					}

					if (chargeDetails != "") {
						chargeDetails = "(" + chargeDetails + ")*" + "(Charge Unit) " + unitvalu + " * (" + chargeon + ") " + chargeonvalue;
					} else {
						chargeDetails = "(Charge Unit) " + unitvalu + " * (" + chargeon + ") " + chargeonvalue;
					}
					if (calculation != "") {
						calculation = calculation + "+" + unitvalu + "*" + chargeon;
					} else {
						calculation = unitvalu + "*" + chargeon;
					}

					double exchangeRate = 1;
					List<Map<String, Object>> rowsex = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GETEXCHANGE,
							new Object[] { String.valueOf(row1.get("CURRENCY_CODE")) });
					for (Map rows : rowsex) {
						exchangeRate = Double.parseDouble(String.valueOf(rows.get("value")));
						BigDecimal num = truncateDecimal(exchangeRate, 2);
						exchangeRate = num.doubleValue();
					}
					list1.add(calculation);
					list1.add(exchangeRate);
					list1.add(value);
					list1.add(chargeDetails);
					lPortTariffDetailsBean.add(list1);
				}
				j++;
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}

		return lPortTariffDetailsBean;
	}

	@Override
	public List<PortTariffDetailsBean> getDetails(PortTariffDetailsBean bean) {
		List<PortTariffDetailsBean> lPortTariffDetailsBean = new ArrayList<>();
		String vesselCode = bean.getVesselCode();
		String voyageCode = bean.getVoyageCode();
		String portCode = bean.getPortCode();
		String portseq = bean.getPortseq();
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_VESSELIMP, new Object[] { vesselCode });
			PortTariffDetailsBean lbean = new PortTariffDetailsBean();
			lbean.setVesselCode(bean.getVesselCode());
			lbean.setVoyageCode(bean.getVoyageCode());
			lbean.setPortCode(bean.getPortCode());
			lbean.setPortseq(bean.getPortseq());

			for (Map row : rows1) {
				lbean.setGRT(Double.parseDouble(convertNullString(String.valueOf(row.get("GRT")))));
				lbean.setNRT(Double.parseDouble(convertNullString(String.valueOf(row.get("NRT")))));
				lbean.setLOA(convertNullString(String.valueOf(row.get("LOA"))));

			}
			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_VESSELREPORT, new Object[] { voyageCode,
					convertNullString(portseq.trim()) });

			for (Map row : rows2) {

				lbean.setArrivalDate(convertNullString(String.valueOf(row.get("arrived_harbour"))));
				lbean.setBerthedDate(convertNullString(String.valueOf(row.get("berthed_date"))));
				lbean.setDepartureDate(convertNullString(String.valueOf(row.get("vessel_sailed"))));
				lbean.setHATCHCOVER(Double.parseDouble(convertNullString(String.valueOf(row.get("hatch_cover_moves")))));
				lbean.setNOMOVES(Double.parseDouble(convertNullString(String.valueOf(row.get("TOTAL_MOVES")))));
				lbean.setTugBerthNo(convertNullString(String.valueOf(row.get("no_of_tugs"))));
				lbean.setTugUnberthNo(convertNullString(String.valueOf(row.get("Tugs_For_Sailing"))));
				lbean.setTugHrsBerth(convertNullString(String.valueOf(row.get("TUG_BERTHING_HRS"))));
				lbean.setTugHrsUnberth(convertNullString(String.valueOf(row.get("TUG_UNBERTHING_HRS"))));
				lbean.setNOHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS")))));
				lbean.setGEARBOX(Double.parseDouble(convertNullString(String.valueOf(row.get("GEAR_BOX")))));
				lbean.setBERTHHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("BERTHHRS")))));


			}
			lbean.setCurrency("USD");
			List<Map<String, Object>> rows3 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_CURRENCY, new Object[] { portCode });

			for (Map row : rows3) {
				lbean.setCurrency(convertNullString(String.valueOf(row.get("currency"))));
			}

			lbean.setExchangeRate(1.0);
			List<Map<String, Object>> rows4 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_EXCHANGE_RATE,
					new Object[] { lbean.getCurrency() });

			for (Map row : rows4) {
				lbean.setExchangeRate(Double.parseDouble(convertNullString(String.valueOf(row.get("VALUE")))));
			}
			lPortTariffDetailsBean.add(lbean);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lPortTariffDetailsBean;
	}

	@Override
	public List<PortTariffDetailsBean> getDetailsNew(PortTariffDetailsBean bean) {
		List<PortTariffDetailsBean> lPortTariffDetailsBean = new ArrayList<>();
		String vesselCode = bean.getVesselCode();
		String voyageCode = bean.getVoyageCode();
		String portCode = bean.getPortCode();
		String portseq = bean.getPortseq();
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			PortTariffDetailsBean lbean = new PortTariffDetailsBean();
			lbean.setVesselCode(bean.getVesselCode());
			lbean.setVoyageCode(bean.getVoyageCode());
			lbean.setPortCode(bean.getPortCode());
			lbean.setPortseq(bean.getPortseq());
			/*List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_VESSELIMP, new Object[] { vesselCode });

			for (Map row : rows1) {
				lbean.setGRT(Double.parseDouble(convertNullString(String.valueOf(row.get("GRT")))));
				lbean.setNRT(Double.parseDouble(convertNullString(String.valueOf(row.get("NRT")))));
				lbean.setLOA(convertNullString(String.valueOf(row.get("LOA"))));

			}*/
			
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.getVoybyPort, new Object[] { bean.getPortCode() });
			String sVoyage="",sportSeq="";
			for (Map row : rows1) {
				sVoyage = String.valueOf(row.get("voyage_no")) ;
				sportSeq = String.valueOf(row.get("port_sequence")) ;
 
			}
			
			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_VESSELREPORT,
					new Object[] { sVoyage, convertNullString(sportSeq.trim()) });

			for (Map row : rows2) {

				lbean.setArrivalDate(convertNullString(String.valueOf(row.get("arrived_harbour"))));
				lbean.setBerthedDate(convertNullString(String.valueOf(row.get("berthed_date"))));
				lbean.setDepartureDate(convertNullString(String.valueOf(row.get("vessel_sailed"))));
				lbean.setHATCHCOVER(Double.parseDouble(convertNullString(String.valueOf(row.get("hatch_cover_moves")))));
				lbean.setNOMOVES(Double.parseDouble(convertNullString(String.valueOf(row.get("TOTAL_MOVES")))));
				lbean.setTugBerthNo(convertNullString(String.valueOf(row.get("no_of_tugs"))));
				lbean.setTugUnberthNo(convertNullString(String.valueOf(row.get("Tugs_For_Sailing"))));
				lbean.setTugHrsBerth(convertNullString(String.valueOf(row.get("TUG_BERTHING_HRS"))));
				lbean.setTugHrsUnberth(convertNullString(String.valueOf(row.get("TUG_UNBERTHING_HRS"))));
				lbean.setNOHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS")))));
				lbean.setGEARBOX(Double.parseDouble(convertNullString(String.valueOf(row.get("GEAR_BOX")))));
				lbean.setBERTHHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("BERTHHRS")))));


			}
			lbean.setCurrency("USD");
			List<Map<String, Object>> rows3 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_CURRENCY, new Object[] { portCode });

			for (Map row : rows3) {
				lbean.setCurrency(convertNullString(String.valueOf(row.get("currency"))));
			}

			lbean.setExchangeRate(1.0);
			List<Map<String, Object>> rows4 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_EXCHANGE_RATE, new Object[] { lbean.getCurrency() });

			for (Map row : rows4) {
				lbean.setExchangeRate(Double.parseDouble(convertNullString(String.valueOf(row.get("VALUE")))));
			}
			lPortTariffDetailsBean.add(lbean);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lPortTariffDetailsBean;
	}

	
	@Override
	public List testCalculation(PortTariffDetailsBean bean) {
		List lPortTariffDetailsBean = new ArrayList();
		try {
			double GRT = bean.getGRT();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_CHARGETYPE,
					new Object[] { bean.getPortCode() });
			for (Map row1 : rows1) {
				ArrayList list = new ArrayList();
				HashMap map = new HashMap();
				map.put("directvalue", row1.get("direct_calculation"));
				map.put("chargeType", row1.get("PORT_CHARGE_TYPE"));
				map.put("currency", row1.get("CURRENCY_CODE"));
				ArrayList list1 = new ArrayList();
				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_PORTTARIFF,
						new Object[] { bean.getPortCode(), String.valueOf(row1.get("PORT_CHARGE_TYPE")) });
				for (Map row2 : rows2) {
					HashMap map1 = new HashMap();

					boolean chargeFlag = true;
					List<Map<String, Object>> rows3 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_RATEPRICE,
							new Object[] { bean.getPortCode(), String.valueOf(row1.get("PORT_CHARGE_TYPE")), String.valueOf(row2.get("charge_on")) });
					for (Map row3 : rows3) {
						HashMap map2 = new HashMap();
						ArrayList list2 = new ArrayList();
						String val = String.valueOf(row3.get("is_increamental")) == null ? "false" : String.valueOf(row3.get("is_increamental"));
						double range = Double.parseDouble(String.valueOf(row3.get("RANGE_TO")))
								- Double.parseDouble(String.valueOf(row3.get("RANGE_FROM")));

						if (val.equalsIgnoreCase("true")) {
							if (chargeFlag) {
								map2.put("is_increamental", val);
								if (Double.parseDouble(String.valueOf(row3.get("RANGE_FROM"))) >= GRT
										|| Double.parseDouble(String.valueOf(row3.get("RANGE_TO"))) >= GRT) {
									chargeFlag = false;

									map2.put("TYPE", String.valueOf(row2.get("charge_on")).toLowerCase());
									map2.put("RANGE_FROM", Double.parseDouble(String.valueOf(row3.get("RANGE_FROM"))));
									map2.put("RANGE_TO", Double.parseDouble(String.valueOf(row3.get("RANGE_TO"))));
									map2.put(String.valueOf(row2.get("charge_on")).toLowerCase(),
											Double.parseDouble(String.valueOf(row3.get("CHARGE_PER_UNIT"))));
								}

							}
						} else {
							if (chargeFlag) {
								map2.put("is_increamental", val);
								if (Double.parseDouble(String.valueOf(row3.get("RANGE_FROM"))) >= GRT
										|| Double.parseDouble(String.valueOf(row3.get("RANGE_TO"))) >= GRT) {

									Double.parseDouble(String.valueOf(row3.get("CHARGE_PER_UNIT")));
									chargeFlag = false;
									map2.put("TYPE", String.valueOf(row2.get("charge_on")).toLowerCase());
									map2.put("RANGE_FROM", Double.parseDouble(String.valueOf(row3.get("RANGE_FROM"))));
									map2.put("RANGE_TO", Double.parseDouble(String.valueOf(row3.get("RANGE_TO"))));
									map2.put(String.valueOf(row2.get("charge_on")).toLowerCase(),
											Double.parseDouble(String.valueOf(row3.get("CHARGE_PER_UNIT"))));
								}
							}
						}
						list1.add(map2);

					}

				}
				map.put("charges", list1);
				list.add(map);

				lPortTariffDetailsBean.add(list);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}

		return lPortTariffDetailsBean;
	}

	@Override
	public ArrayList<CalcTariffBean> doSearch(PortTariffDetailsBean bean) {

		String searchloading = "";
		ArrayList<CalcTariffBean> tariffList = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			String whereCond = "";
			String whereCond1 = "";
			String whereCond2 = "";
			String whereCond3 = "";
			if (!("").equalsIgnoreCase(CommonExcelUtils.checkEmptyString(bean.getVoyageCode()))) {
				whereCond = " and voyage_id = '" + bean.getVoyageCode() + "'";
			}

			if (!("").equalsIgnoreCase(CommonExcelUtils.checkEmptyString(bean.getPortCode()))) {
				whereCond1 = " and PORT_CODE = '" + bean.getPortCode() + "'";
			}
			if (!("").equalsIgnoreCase(CommonExcelUtils.checkEmptyString(bean.getVesselCode()))) {
				whereCond2 = " and VESSEL_ID = '" + bean.getVesselCode() + "'";
			}
			if (!("").equalsIgnoreCase(CommonExcelUtils.checkEmptyString(bean.getPortseq()))) {
				whereCond2 = " and PORT_SEQUENCE = '" + bean.getPortseq() + "'";

			}

			searchloading = "select * from (select distinct TARIFF_CODE, PORT_CODE , VESSEL_ID, VOYAGE_ID, "
					+ "	PORT_SEQUENCE, EXG_RATE, AMT_LOCAL, AMT_USD,GRT,NRT,LOA,TOTAL_MOVES,HATCH_COVERS_MOVES, "
					+ "	TOTAL_TUG_BERTH, TOTAL_TUG_UNBERTH, TUG_BERTH_HRS, TUG_UNBERTH_HRS,LOAD_TONS, "
					+ "	DISCHARGE_TONS,GEAR_BOX,TOTAL_HRS, "
					+ "	case when avt.status='Close' and avt.status IS NOT NULL THEN 'Y' ELSE 'N' end as voyageclose, "
					+ " pw.voyage is not null as pendingWPRClosed "
					+ "	from PORT_TARIFF_HDR pth inner join vessel_master vm on vm.vessel_code = pth.vessel_id "
					+ "	left join actual_voyage_time avt on avt.voyage_no = pth.voyage_id "
					+ " left join pending_wpr pw on pw.voyage = pth.voyage_id and null_or_empty(pw.locked_by) = false "
					+ "	where pth.vessel_id=vm.vessel_code";
			searchloading = searchloading + whereCond + whereCond1 + whereCond2 + "  order by TARIFF_CODE desc) a  limit 21";

			System.out.println(searchloading);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(searchloading);

			for (Map row : rows) {

				CalcTariffBean tariff = new CalcTariffBean();

				tariff.setTariffCode(convertNullString(String.valueOf(row.get("TARIFF_CODE"))));

				tariff.setPort(convertNullString(String.valueOf(row.get("PORT_CODE"))));

				tariff.setVesselName(convertNullString(String.valueOf(row.get("VESSEL_ID"))));

				tariff.setVoyage(convertNullString(String.valueOf(row.get("VOYAGE_ID"))));

				tariff.setPortSequence(convertNullString(String.valueOf(row.get("PORT_SEQUENCE"))));

				tariff.setCalctariff(Double.parseDouble(convertNullString(String.valueOf(row.get("AMT_LOCAL")))));

				tariff.setCalcUsd(Double.parseDouble(convertNullString(String.valueOf(row.get("AMT_USD")))));

				tariff.setCalctariffBD((BigDecimal) row.get("AMT_LOCAL"));

				tariff.setCalcUsdBD((BigDecimal) row.get("AMT_USD"));
				
				tariff.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
				
				tariff.setPendingWPRClosed((boolean)row.get("pendingWPRClosed"));

				tariffList.add(tariff);

			}
			auditLogDao.auditLogForInsertList(new Object(), "F0150", "", "LIST");
		} catch (Exception sqle) {
			sqle.printStackTrace();

		}
		return tariffList;

	}
	
	@Override
	public ArrayList<CalcTariffBean> searchPortTariffCalcNew(PortTariffDetailsBean bean) {

		String searchloading = "";
		ArrayList<CalcTariffBean> tariffList = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			String whereCond = "";
			String whereCond1 = "";
			String whereCond2 = "";
			String whereCond3 = "";
			if (!("").equalsIgnoreCase(CommonExcelUtils.checkEmptyString(bean.getVoyageCode()))) {
				whereCond = " and voyage_id = '" + bean.getVoyageCode() + "'";
			}

			if (!("").equalsIgnoreCase(CommonExcelUtils.checkEmptyString(bean.getPortCode()))) {
				whereCond1 = " and PORT_CODE = '" + bean.getPortCode() + "'";
			}
			if (!("").equalsIgnoreCase(CommonExcelUtils.checkEmptyString(bean.getVesselCode()))) {
				whereCond2 = " and VESSEL_ID = '" + bean.getVesselCode() + "'";
			}
			 

			searchloading = " select distinct TARIFF_CODE, PORT_CODE , VESSEL_ID, VOYAGE_ID,"
					+ " PORT_SEQUENCE, EXG_RATE, AMT_LOCAL, AMT_USD,GRT,NRT,LOA,TOTAL_MOVES,HATCH_COVERS_MOVES, "
					+ " TOTAL_TUG_BERTH, TOTAL_TUG_UNBERTH, TUG_BERTH_HRS, TUG_UNBERTH_HRS,LOAD_TONS, "
					+ " DISCHARGE_TONS,GEAR_BOX,TOTAL_HRS from port_tariff_calc_new pth  where 1=1 ";
			searchloading = searchloading + whereCond + whereCond1 + whereCond2 + "  order by TARIFF_CODE desc ";

			System.out.println(searchloading);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(searchloading);

			for (Map row : rows) {

				CalcTariffBean tariff = new CalcTariffBean();

				tariff.setTariffCode(convertNullString(String.valueOf(row.get("TARIFF_CODE"))));

				tariff.setPort(convertNullString(String.valueOf(row.get("PORT_CODE"))));

				tariff.setVesselName(convertNullString(String.valueOf(row.get("VESSEL_ID"))));

				tariff.setVoyage(convertNullString(String.valueOf(row.get("VOYAGE_ID"))));

				tariff.setPortSequence(convertNullString(String.valueOf(row.get("PORT_SEQUENCE"))));

				tariff.setCalctariff(Double.parseDouble(convertNullString(String.valueOf(row.get("AMT_LOCAL")))));

				tariff.setCalcUsd(Double.parseDouble(convertNullString(String.valueOf(row.get("AMT_USD")))));

				tariff.setCalctariffBD((BigDecimal) row.get("AMT_LOCAL"));

				tariff.setCalcUsdBD((BigDecimal) row.get("AMT_USD"));

				tariffList.add(tariff);

			}
			auditLogDao.auditLogForInsertList(new Object(), "F3621", "", "SEARCH");
		} catch (Exception sqle) {
			sqle.printStackTrace();

		}
		return tariffList;

	}

	private String convertNullString(String value) {
		if (!value.equals("null") && value != null) {
			value = value.trim();
		} else {
			value = "0.0";
		}
		return value;
	}
	private int convertIntString(String value) {
		int val=0;
		try{
		if (!value.equals("null") && value != null) {
			val = Integer.parseInt(value.trim());
		} 
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return val;
	}
	private double convertDoubleString(String value) {
		double val=0;
		try{
		if (!value.equals("null") && value != null) {
			val = Double.parseDouble(value.trim());
		} 
		}catch(Exception e)
		{
			return val;
		}
		return val;
	}

	private static BigDecimal truncateDecimal(double x, int numberofDecimals) {
		if (x > 0) {
			return new BigDecimal(String.valueOf(x)).setScale(numberofDecimals, BigDecimal.ROUND_FLOOR);
		} else {
			return new BigDecimal(String.valueOf(x)).setScale(numberofDecimals, BigDecimal.ROUND_CEILING);
		}
	}

	@Override
	public List<PortTariffDetailsBean> getExcelPortDetails(String vesselCode, String voyageCode) {
		PortTariffDetailsBean bean = new PortTariffDetailsBean();
		List<PortTariffDetailsBean> lPortTariffDetailsBean = new ArrayList<>();

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_PORTDETAILS, new Object[] {voyageCode, vesselCode,
					voyageCode });
			for (Map rowdetails : rows) {
				int i = 0;
				bean.setVesselCode(vesselCode);
				bean.setVoyageCode(voyageCode);
				bean.setPortCode(String.valueOf(rowdetails.get("from_port_id")));
				bean.setPortseq(String.valueOf(rowdetails.get("port_sequence")));
				bean.setSector(String.valueOf(rowdetails.get("sector_id")));

				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_VESSELIMP, new Object[] { vesselCode });
				PortTariffDetailsBean lbean = new PortTariffDetailsBean();

				String portCode = bean.getPortCode();
				String portseq = bean.getPortseq();
				lbean.setVesselCode(bean.getVesselCode());
				lbean.setVoyageCode(bean.getVoyageCode());
				lbean.setPortCode(bean.getPortCode());
				lbean.setPortseq(bean.getPortseq());
				lbean.setSector(bean.getSector());
				for (Map row : rows1) {
					lbean.setGRT(Double.parseDouble(convertNullString(String.valueOf(row.get("GRT")))));
					lbean.setNRT(Double.parseDouble(convertNullString(String.valueOf(row.get("NRT")))));
					lbean.setLOA(convertNullString(String.valueOf(row.get("LOA"))));
					lbean.setRegtonnage(convertNullString(String.valueOf(row.get("Reg_ton"))));

				}

				String prevPort = "";
				String nextPort = "";
				List<Map<String, Object>> pervrow = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.CHECKING_PERVIOUS_NEXT_PORT, new Object[] {
						bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq()) - 1) });
				for (Map prev : pervrow) {
					prevPort = String.valueOf(prev.get("to_PORT"));
				}

				List<Map<String, Object>> nextrow = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.CHECKING_PERVIOUS_NEXT_PORT, new Object[] {
						bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq()) + 1) });
				for (Map next : nextrow) {
					nextPort = String.valueOf(next.get("to_PORT"));
				}

				if (!bean.getPortCode().equals("AEJE1") && !bean.getPortCode().equals("AEJE2") && !bean.getPortCode().equals("AEJE3") && !bean.getPortCode().equals("AEJE4")) {

					List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_VESSELREPORT, new Object[] {
							voyageCode, convertNullString(portseq.trim()) });

					for (Map row : rows2) {
						System.out
								.println("TUG_BERTHING_HRS-->" + String.valueOf(row.get("TUG_BERTHING_HRS")).replace(":", ".").replace("null", "0"));
						String tughr = isNumeric(convertNullString(String.valueOf(row.get("TUG_BERTHING_HRS")).replace(":", ".").replace("null", "0"))) ? "1"
								: convertNullString(String.valueOf(row.get("TUG_BERTHING_HRS")).replace(":", ".").replace("null", "0"));
						String untughr = isNumeric(convertNullString(String.valueOf(row.get("TUG_UNBERTHING_HRS")).replace(":", ".")
								.replace("null", "0"))) ? "1" : convertNullString(String.valueOf(row.get("TUG_UNBERTHING_HRS")).replace(":", ".")
								.replace("null", "0"));

						tughr = String.valueOf(row.get("TUG_BERTHING_HRS")).replace(":", ".").replace("null", "0");
						untughr = String.valueOf(row.get("TUG_UNBERTHING_HRS")).replace(":", ".").replace("null", "0");
						lbean.setArrivalDate(convertNullString(String.valueOf(row.get("arrived_harbour"))));
						lbean.setBerthedDate(convertNullString(String.valueOf(row.get("berthed_date"))));
						lbean.setDepartureDate(convertNullString(String.valueOf(row.get("vessel_sailed"))));
						lbean.setHATCHCOVER(Double.parseDouble(convertNullString(String.valueOf(row.get("hatch_cover_moves")))));
						lbean.setNOMOVES(Double.parseDouble(convertNullString(String.valueOf(row.get("TOTAL_MOVES")))));
						lbean.setArrivedharbourEOSP(convertNullString(String.valueOf(row.get("arrived_harbour_EOSP"))));
						String totaltug = "";
						String totaluntug = "";
						if (bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP")) {
							totaltug = String.valueOf(Double.parseDouble(convertNullString(String.valueOf(row.get("no_of_tugs"))))
									* Double.parseDouble(tughr));
							totaluntug = String.valueOf(Double.parseDouble(convertNullString(String.valueOf(row.get("Tugs_For_Sailing"))))
									* Double.parseDouble(untughr));
						} else {
							totaltug = String.valueOf(Double.parseDouble(convertNullString(String.valueOf(row.get("no_of_tugs"))))
									* Math.round(Math.ceil(Double.parseDouble(tughr))));
							totaluntug = String.valueOf(Double.parseDouble(convertNullString(String.valueOf(row.get("Tugs_For_Sailing"))))
									* Math.round(Math.ceil(Double.parseDouble(untughr))));
						}

						lbean.setTugBerthNo(totaltug);
						lbean.setTugUnberthNo(totaluntug);
						lbean.setTugHrsBerth(convertNullString(String.valueOf(row.get("TUG_BERTHING_HRS"))));
						lbean.setTugHrsUnberth(convertNullString(String.valueOf(row.get("TUG_UNBERTHING_HRS"))));
						lbean.setNODAY(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS_HRS")))));
						lbean.setBERTHHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("BERTHHRS")))));
						lbean.setNOHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS")))));
						lbean.setGEARBOX(Double.parseDouble(convertNullString(String.valueOf(row.get("GEAR_BOX")))));
						lbean.setOTHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS")))));
						lbean.setBERTHHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("BERTHHRS")))));

						lbean.setTUGHRS(Double.parseDouble(totaltug) + Double.parseDouble(totaluntug));
						lbean.setTotalDaysFromArrival(convertNullString(String.valueOf(row.get("totaldaysfromarrival"))));
						lbean.setTUGINHRS(Double.parseDouble(totaltug));
						lbean.setTUGOUTHRS(Double.parseDouble(totaluntug));

						i++;
					}
				} else if (!prevPort.equals("AEJE1") && !prevPort.equals("AEJE2") && !prevPort.equals("AEJE3") && !prevPort.equals("AEJE4")) {
					String portseqence = "";
					String ports = "";
					List<Map<String, Object>> jabrows = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_JABALI_PORTDETAILS, new Object[] {
							vesselCode, voyageCode, Integer.parseInt(bean.getPortseq()) });

					for (Map jabrowdetails : jabrows) {
						ports = String.valueOf(jabrowdetails.get("ports"));
						portseqence = String.valueOf(jabrowdetails.get("portseq"));

					}
					String allports[] = new String[10];
					String allportseq[] = new String[10];
					if (ports.indexOf(",") != ',') {
						allports = ports.split(",");
						allportseq = portseqence.split(",");
					} else {
						allports[0] = ports;
						allportseq[0] = portseqence;
					}
					double hatchcover = 0;
					double tughr = 0;
					double gearbox = 0;
					String departureDate = "";
					double tugBerthNo = 0.0;
					double tugunBerthNo = 0.0;

					for (int a = 0; a < allports.length; a++) {

						if (!allports[a].equals(bean.getPortCode()) && !allportseq[a].equals(bean.getPortseq())) {
							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_VESSELREPORT, new Object[] {
									voyageCode, convertNullString(allportseq[a]) });

							for (Map row : rows2) {

								// if (a == 0) {
								tughr = tughr + Double.parseDouble(convertNullString(String.valueOf(row.get("no_of_tugs"))));
								tugBerthNo = tugBerthNo + Double.parseDouble(convertNullString(String.valueOf(row.get("no_of_tugs"))));
								// } else if (a == allports.length - 1) {
								tughr = tughr + Double.parseDouble(convertNullString(String.valueOf(row.get("Tugs_For_Sailing"))));
								tugunBerthNo = tugunBerthNo + Double.parseDouble(convertNullString(String.valueOf(row.get("Tugs_For_Sailing"))));
								// }
								lbean.setDepartureDate(convertNullString(String.valueOf(row.get("vessel_sailed"))));
								hatchcover = hatchcover + Double.parseDouble(convertNullString(String.valueOf(row.get("hatch_cover_moves"))));

								gearbox = gearbox + Double.parseDouble(convertNullString(String.valueOf(row.get("GEAR_BOX"))));
								departureDate = convertNullString(String.valueOf(row.get("vessel_sailed")));

								lbean.setNOMOVES(Double.parseDouble(convertNullString(String.valueOf(row.get("TOTAL_MOVES")))));
								lbean.setTugHrsBerth(convertNullString(String.valueOf(row.get("TUG_BERTHING_HRS"))));
								lbean.setTugHrsUnberth(convertNullString(String.valueOf(row.get("TUG_UNBERTHING_HRS"))));
								lbean.setNODAY(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS_HRS")))));
								lbean.setNOHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS")))));
								lbean.setOTHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS")))));
								lbean.setBERTHHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("BERTHHRS")))));


								lbean.setTotalDaysFromArrival(convertNullString(String.valueOf(row.get("totaldaysfromarrival"))));
								i++;

							}
						} else if (allports[a].equals(bean.getPortCode()) && allportseq[a].equals(bean.getPortseq())) {
							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_VESSELREPORT, new Object[] {
									voyageCode, convertNullString(portseq.trim()) });

							for (Map row : rows2) {

								lbean.setArrivalDate(convertNullString(String.valueOf(row.get("arrived_harbour"))));
								lbean.setBerthedDate(convertNullString(String.valueOf(row.get("berthed_date"))));
								lbean.setDepartureDate(convertNullString(String.valueOf(row.get("vessel_sailed"))));
								departureDate = convertNullString(String.valueOf(row.get("vessel_sailed")));
								lbean.setArrivedharbourEOSP(convertNullString(String.valueOf(row.get("arrived_harbour_EOSP"))));

								hatchcover = hatchcover + Double.parseDouble(convertNullString(String.valueOf(row.get("hatch_cover_moves"))));
								// tughr = tughr +
								// Double.parseDouble(convertNullString(String.valueOf(row.get("no_of_tugs"))))
								// +
								// Double.parseDouble(convertNullString(String.valueOf(row.get("Tugs_For_Sailing"))));
								gearbox = gearbox + Double.parseDouble(convertNullString(String.valueOf(row.get("GEAR_BOX"))));
								// tugBerthNo = tugBerthNo +
								// Double.parseDouble(convertNullString(String.valueOf(row.get("no_of_tugs"))));
								// tugunBerthNo = tugunBerthNo +
								// Double.parseDouble(convertNullString(String.valueOf(row.get("Tugs_For_Sailing"))));

								// if (a == 0) {
								tughr = tughr + Double.parseDouble(convertNullString(String.valueOf(row.get("no_of_tugs"))));
								tugBerthNo = tugunBerthNo + Double.parseDouble(convertNullString(String.valueOf(row.get("no_of_tugs"))));
								// } else if (a == allports.length - 1) {
								tughr = tughr + Double.parseDouble(convertNullString(String.valueOf(row.get("Tugs_For_Sailing"))));
								tugunBerthNo = tugunBerthNo + Double.parseDouble(convertNullString(String.valueOf(row.get("Tugs_For_Sailing"))));
								// }

								lbean.setNOMOVES(Double.parseDouble(convertNullString(String.valueOf(row.get("TOTAL_MOVES")))));

								lbean.setTugHrsBerth(convertNullString(String.valueOf(row.get("TUG_BERTHING_HRS"))));
								lbean.setTugHrsUnberth(convertNullString(String.valueOf(row.get("TUG_UNBERTHING_HRS"))));
								lbean.setNODAY(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS_HRS")))));

								lbean.setOTHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS")))));

								lbean.setTotalDaysFromArrival(convertNullString(String.valueOf(row.get("totaldaysfromarrival"))));
								i++;

							}
						}

					}
					System.out.println(lbean.getSector());
					lbean.setDepartureDate(departureDate);
					lbean.setHATCHCOVER(hatchcover);
					lbean.setGEARBOX(gearbox);
					System.out.println(tughr);
					lbean.setTUGHRS(tughr);
					lbean.setTugBerthNo(String.valueOf(tugBerthNo));
					lbean.setTugUnberthNo(String.valueOf(tugunBerthNo));

					List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.JABALI_TIME,
							new Object[] { lbean.getDepartureDate(), lbean.getBerthedDate(), lbean.getDepartureDate(), lbean.getArrivalDate() });

					for (Map row : rows2) {
						lbean.setNOHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS")))));
						lbean.setOTHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS")))));
						lbean.setNODAY(Double.parseDouble(convertNullString(String.valueOf(row.get("TOT_HOURS_HRS")))));

					}

				}

				lbean.setCurrency("USD");
				List<Map<String, Object>> rows3 = jdbcTemplate
						.queryForList(PortTariffDetailsQueryUtil.GET_CURRENCY, new Object[] { portCode.trim() });

				for (Map row : rows3) {
					lbean.setCurrency(convertNullString(String.valueOf(row.get("currency"))));
				}

				lbean.setExchangeRate(1.0);
				List<Map<String, Object>> rows4 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_EXCHANGE_RATE,
						new Object[] { lbean.getCurrency() });

				for (Map row : rows4) {
					lbean.setExchangeRate(Double.parseDouble(convertNullString(String.valueOf(row.get("VALUE")))));
				}

				List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.INDIAN_PORT, new Object[] { portCode.trim() });
				// lbean.setServicecount(0);
				for (Map row : rows5) {
					lbean.setServicecount(Integer.parseInt(String.valueOf(row.get("count")) == null
							|| String.valueOf(row.get("count")).equals("null") ? "0" : String.valueOf(row.get("count"))));
					lbean.setServiceTax(Integer.parseInt(String.valueOf(row.get("service_tax")) == null
							|| String.valueOf(row.get("service_tax")).equals("null") ? "0" : String.valueOf(row.get("service_tax"))));
				}

				if (i > 0) {

					lPortTariffDetailsBean.add(lbean);
				}

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}

		return lPortTariffDetailsBean;

	}

	@Override
	public String getExcelHeading(String port) {
		String slabon = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_PORT_HEADING_DATA, new Object[] { port.trim() });

		for (Map row : rows5) {
			slabon = String.valueOf(row.get("totalsubon"));

		}
		return slabon;
	}

	@Override
	public PortTariffDetailsResultBean saveEstimate(CalcTariffBean   code) {
		
		PortTariffDetailsResultBean resultbean=new PortTariffDetailsResultBean();
		try{
			SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
			String sCurrentdate = sdf.format(new Date());
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String estimateCode ="";
			String narration="NET PORT COST FOR - "+code.getVoyage();
//			System.out.println(PortTariffDetailsQueryUtil.GET_EMIRATES_DETAIL+" and status='A' "
//					+ "  limit 1" +code.getVoyage()+","+code.getPortSequence()+","+code.getPort());
			
			
			int count = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_EMIRATES_DETAIL,new Object[]{code.getVoyage(),code.getPort(),code.getPortSequence()}, Integer.class);
			if(count>0){
				resultbean.setMessage("ESTIMATE already approved for voyage");
				resultbean.setSuccess(false);
			}else{
				 count = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_EMIRATES_HDR,new Object[]{code.getVoyage()}, Integer.class);
					if(count>0){
						
						 count = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.CHECK_DATA
									+ "  limit 1",new Object[]{code.getVoyage(),code.getPortSequence(),code.getPort()}, Integer.class);
						 if(count>0){
							 count = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.CHECK_DATA_JV_NULL
										+ "  limit 1",new Object[]{code.getVoyage(),code.getPortSequence(),code.getPort()}, Integer.class);
							 System.out.println("Estimate jv number null: "+count);
								if(count>0){
									System.out.println("Estimate jv number null");
									estimateCode = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VOYAGE_EST_ID,new Object[]{code.getVoyage()}, String.class);
									 jdbcTemplate.update(PortTariffDetailsQueryUtil.UPDATE_ESTIMATE, new Object[] {code.getCalcUsd(),code.getCalcUsd(),code.getCalcUsd()
											 , code.getVoyage(),Integer.parseInt(code.getPortSequence()),code.getPort() });
									 resultbean.setMessage("ESTIMATE saved successfully");
									 resultbean.setSuccess(true);
								}else{
									resultbean.setMessage("ESTIMATE already approved for voyage");
									resultbean.setSuccess(false);
									return resultbean;
								}
						 }else{
							 estimateCode = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VOYAGE_EST_ID,new Object[]{code.getVoyage()}, String.class);
							 int slNo = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_SL_NO_ESTIMATES,new Object[]{estimateCode}, Integer.class);
							  slNo++;
							 jdbcTemplate.update(PortTariffDetailsQueryUtil.INSERT_EMIRATES_DETAIL, new Object[] { estimateCode,narration,slNo,code.getVoyage(),code.getPortSequence(),code.getPort() });
						 }
						 resultbean.setMessage("ESTIMATE saved successfully");
							resultbean.setSuccess(true);
					}else{
						UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
						String userId = userDetails.getUserId();
						
						estimateCode = jdbcTemplate.queryForObject(EstimatesQueryUtil.estimateCodeCreationQuery, String.class);
						String query = " set datestyle to DMY" ;
						jdbcTemplate.execute(query);
						jdbcTemplate.update(PortTariffDetailsQueryUtil.INSERT_EMIRATES_DATA, new Object[] { estimateCode,userId,code.getVoyage(),convertNullString(code.getPortSequence()),code.getPort() });
						jdbcTemplate.update(PortTariffDetailsQueryUtil.INSERT_EMIRATES_DETAIL, new Object[] { estimateCode,narration,1,code.getVoyage(),code.getPortSequence(),code.getPort() });
						resultbean.setMessage("ESTIMATE saved successfully");
						resultbean.setSuccess(true);
					}				
					System.out.println("Estimates Code: "+estimateCode );
					
					Estimates expectedDay = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VESSEL_OPTR, new BeanPropertyRowMapper<>(
							Estimates.class), code.getVoyage());
					System.out.println("vessel opr acct: "+expectedDay.getVesselOpeatorAcctCode());
					
					jdbcTemplate.execute(" set datestyle to DMY");
					
					Estimates	objEstimatesBean = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_ESTIMATES_HDR_ON_EDIT, new Object[] { estimateCode },
							new BeanPropertyRowMapper<>(Estimates.class));
					
					objEstimatesBean.setEntryDate(sCurrentdate);
					
					objEstimatesBean.setJvDate(code.getJvCreatedDate());
					objEstimatesBean.setSectorCode(expectedDay.getSectorCode());
					objEstimatesBean.setSectorName(expectedDay.getSectorName());
					objEstimatesBean.setExpectedRvDays(expectedDay.getExpectedRvDays());
					objEstimatesBean.setActivity(expectedDay.getActivity());
					objEstimatesBean.setVesselOperator(expectedDay.getVesselOperator());
					objEstimatesBean.setCompanyLocation(expectedDay.getCompanyLocation());
					objEstimatesBean.setVesselOpeatorAcctCode(expectedDay.getVesselOpeatorAcctCode());
					objEstimatesBean.setVesselOwner(expectedDay.getVesselOwner());
//					objEstimatesBean.setJvCreatedDate(code.getJvCreatedDate());
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_ESTIMATES_DTL, new Object[] { estimateCode,code.getVoyage(),code.getPort(),Integer.parseInt(code.getPortSequence())  });
					List<EstimatesDtlBean> portCostList = new ArrayList<>();
					for (Map row : rows) {
						EstimatesDtlBean	objEstimatesDtlBean = new EstimatesDtlBean();
						String costType = (String) row.get("costType");
						BigDecimal bcAmt = (BigDecimal) row.get("bcAmount");
						String estPol=(String) row.get("port");							
						
						objEstimatesDtlBean.setSlNo(Integer.parseInt(row.get("slNo").toString()));	
				
						objEstimatesDtlBean.setCostType(costType);
						objEstimatesDtlBean.setAccountHeadCode((String) row.get("accountHeadCode"));
						objEstimatesDtlBean.setCrAccountHeadCode((String) row.get("crAccountHeadCode"));
						objEstimatesDtlBean.setCurrency("USD");
						objEstimatesDtlBean.setExchangeRate(1);
						objEstimatesDtlBean.setBcAmount(bcAmt.doubleValue());
						objEstimatesDtlBean.setTcAmount(bcAmt.doubleValue());
						objEstimatesDtlBean.setOtherRemarks((String) row.get("otherRemarks"));
						objEstimatesDtlBean.setPort(estPol);
						portCostList.add(objEstimatesDtlBean);
					}
					objEstimatesBean.setPortcostcheckap(true);
					objEstimatesBean.setPortCostList(portCostList);
					estimatesDAO.approveEstimates(objEstimatesBean,"Port Tariff"); 
					jdbcTemplate.update(PortTariffDetailsQueryUtil.UPDATE_ESTIMATES_HDR_STATUS, new Object[] { estimateCode });
			}

			
			
		}catch(Exception e){
			e.printStackTrace();
			resultbean.setMessage("Unable to save ESTIMATE "+e.getMessage());
			resultbean.setSuccess(false);
		}
		return resultbean;
	}
	
	@Override
	public PortTariffDetailsBean  getportCostAmt(String port, String vesselID){
		PortTariffDetailsBean objPortTariffDetailsBean = new PortTariffDetailsBean();
		Double total = 0.0;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.getportCostAmt, new Object[] { vesselID,port.trim() });

		for (Map row : rows5) {
			total = Double.valueOf(String.valueOf(row.get("total")));

		}
		objPortTariffDetailsBean.setTotal(total);
		return objPortTariffDetailsBean;
	}

	@Override
	public List<PortTariffDetailsBean> editDetails1(PortTariffDetailsBean obj) {

		List<PortTariffDetailsBean> lPortTariffDetailsBean = new ArrayList<>();

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.VIEW_TARIFF, new Object[] { obj.getVoyage(),obj.getPort(),obj.getPortseq(),obj.getVessel() });
			PortTariffDetailsBean lbean = new PortTariffDetailsBean();
			for (Map row : rows1) {
				lbean.setVesselCode(String.valueOf(row.get("VESSEL_ID")));
				lbean.setVoyageCode(String.valueOf(row.get("VOYAGE_ID")));
				lbean.setPortCode(String.valueOf(row.get("PORT_CODE")));
				lbean.setPortseq(String.valueOf(row.get("PORT_SEQUENCE")).trim());
				lbean.setGRT(Double.parseDouble(convertNullString(String.valueOf(row.get("GRT")))));
				lbean.setNRT(Double.parseDouble(convertNullString(String.valueOf(row.get("NRT")))));
				lbean.setLOA(convertNullString(String.valueOf(row.get("LOA"))));
				lbean.setArrivalDate(convertNullString(String.valueOf(row.get("VESSEL_ARRIVED"))));
				lbean.setBerthedDate(convertNullString(String.valueOf(row.get("VESSEL_BERTHED"))));
				lbean.setDepartureDate(convertNullString(String.valueOf(row.get("VESSEL_DEPATURE"))));
				lbean.setHATCHCOVER(Double.parseDouble(convertNullString(String.valueOf(row.get("HATCH_COVERS_MOVES")))));
				lbean.setNOMOVES(Double.parseDouble(convertNullString(String.valueOf(row.get("TOTAL_MOVES")))));
				lbean.setTugHrsBerth(convertNullString(String.valueOf(row.get("TUG_BERTH_HRS"))));
				lbean.setTugHrsUnberth(convertNullString(String.valueOf(row.get("TUG_UNBERTH_HRS"))));
			//	lbean.setNOHRS(Double.parseDouble(convertNullString(String.valueOf(row.get("TOTAL_HRS")))));
				lbean.setGEARBOX(Double.parseDouble(convertNullString(String.valueOf(row.get("GEAR_BOX")))));

				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_VESSELREPORT,
						new Object[] { String.valueOf(row.get("VOYAGE_ID")), convertNullString(String.valueOf(row.get("PORT_SEQUENCE"))).trim() });

				for (Map row2 : rows2) {
					
			String tughr = isNumeric(convertNullString(String.valueOf(row2.get("TUG_BERTHING_HRS")).replace(":", ".").replace("null", "0"))) ? "1"
					: convertNullString(String.valueOf(row2.get("TUG_BERTHING_HRS")).replace(":", ".").replace("null", "0"));
			String untughr = isNumeric(convertNullString(String.valueOf(row2.get("TUG_UNBERTHING_HRS")).replace(":", ".")
					.replace("null", "0"))) ? "1" : convertNullString(String.valueOf(row2.get("TUG_UNBERTHING_HRS")).replace(":", ".")
					.replace("null", "0"));

			tughr = String.valueOf(row2.get("TUG_BERTHING_HRS")).replace(":", ".").replace("null", "0");
			untughr = String.valueOf(row2.get("TUG_UNBERTHING_HRS")).replace(":", ".").replace("null", "0");
			lbean.setArrivalDate(convertNullString(String.valueOf(row2.get("arrived_harbour"))));
			lbean.setBerthedDate(convertNullString(String.valueOf(row2.get("berthed_date"))));
			lbean.setDepartureDate(convertNullString(String.valueOf(row2.get("vessel_sailed"))));
			lbean.setHATCHCOVER(Double.parseDouble(convertNullString(String.valueOf(row2.get("hatch_cover_moves")))));
			lbean.setNOMOVES(Double.parseDouble(convertNullString(String.valueOf(row2.get("TOTAL_MOVES")))));
			lbean.setBERTHHRS(Double.parseDouble(convertNullString(String.valueOf(row2.get("BERTHHRS")))));

			String totaltug = "";
			String totaluntug = "";
			if (lbean.getPortCode().equals("AEKHL") || lbean.getPortCode().equals("AECSP")) {
				int tat = Integer.parseInt(tughr.substring(0, tughr.indexOf('.')));
				int hr = Integer.parseInt(tughr.substring(tughr.indexOf('.') + 1, tughr.length()));
				System.out.println("AEKHL tughr" + tat + " totaltug" + hr);
				double value = 0.0;
				if (hr != 0) {
					if (hr <= 15) {
						value = tat + 0.25;
					} else if (hr <= 30) {
						value = tat + 0.5;
					} else if (hr <= 45) {
						value = tat + 0.75;
					} else {
						value = tat + 1;
					}
				}
				
				totaltug = String.valueOf(Double.parseDouble(convertNullString(String.valueOf(row2.get("no_of_tugs")))) * value);
				
				tat = Integer.parseInt(tughr.substring(0, untughr.indexOf('.')));
				hr = Integer.parseInt(untughr.substring(untughr.indexOf('.') + 1, untughr.length()));
				
				if (hr != 0) {

					if (hr <= 15) {
						value = tat + 0.25;
					} else if (hr <= 30) {
						value = tat + 0.5;
					} else if (hr <= 45) {
						value = tat + 0.75;
					} else {
						value = tat + 1;
					}
				}
				
				totaluntug = String.valueOf(Double.parseDouble(convertNullString(String.valueOf(row2.get("Tugs_For_Sailing")))) * value);
				
			} else {
				totaltug = String.valueOf(Double.parseDouble(convertNullString(String.valueOf(row2.get("no_of_tugs"))))
						* Math.round(Math.ceil(Double.parseDouble(tughr))));
				totaluntug = String.valueOf(Double.parseDouble(convertNullString(String.valueOf(row2.get("Tugs_For_Sailing"))))
						* Math.round(Math.ceil(Double.parseDouble(untughr))));
			}

			lbean.setTugBerthNo(totaltug);
			lbean.setTugUnberthNo(totaluntug);
			lbean.setTugHrsBerth(convertNullString(String.valueOf(row2.get("TUG_BERTHING_HRS"))));
			lbean.setTugHrsUnberth(convertNullString(String.valueOf(row2.get("TUG_UNBERTHING_HRS"))));
			lbean.setNODAY(Double.parseDouble(convertNullString(String.valueOf(row2.get("TOT_HOURS_HRS")))));
			lbean.setNOHRS(Double.parseDouble(convertNullString(String.valueOf(row2.get("TOT_HOURS_HRS")))));
			lbean.setGEARBOX(Double.parseDouble(convertNullString(String.valueOf(row2.get("GEAR_BOX")))));
			lbean.setOTHRS(Double.parseDouble(convertNullString(String.valueOf(row2.get("TOT_HOURS")))));
			lbean.setTUGHRS(Double.parseDouble(totaltug) + Double.parseDouble(totaluntug));
			lbean.setTotalDaysFromArrival(convertNullString(String.valueOf(row2.get("totaldaysfromarrival"))));
			lbean.setTUGINHRS(Double.parseDouble(totaltug));
			lbean.setTUGOUTHRS(Double.parseDouble(totaluntug));

		}
				List<Map<String, Object>> rows3 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_CURRENCY,
						new Object[] { String.valueOf(row.get("PORT_CODE")) });
				lbean.setCurrency("USD");
				for (Map row3 : rows3) {
					lbean.setCurrency(convertNullString(String.valueOf(row3.get("currency"))));
				}

				lbean.setExchangeRate(1.0);
				List<Map<String, Object>> rows4 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_EXCHANGE_RATE,
						new Object[] { lbean.getCurrency() });

				for (Map row4 : rows4) {
					lbean.setExchangeRate(Double.parseDouble(convertNullString(String.valueOf(row4.get("VALUE")))));
				}
				List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.INDIAN_PORT, new Object[] {  String.valueOf(row.get("PORT_CODE")) });
				// lbean.setServicecount(0);
				for (Map row5 : rows5) {
					lbean.setServicecount(Integer.parseInt(String.valueOf(row5.get("count")) == null
							|| String.valueOf(row5.get("count")).equals("null") ? "0" : String.valueOf(row5.get("count"))));
					lbean.setServiceTax(Double.parseDouble(String.valueOf(row.get("service_tax")) == null
							|| String.valueOf(row5.get("service_tax")).equals("null") ? "0" : String.valueOf(row5.get("service_tax"))));
				}

				lPortTariffDetailsBean.add(lbean);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lPortTariffDetailsBean;

	
	}

	@Override
	public List<CalcTariffBean> thcCalc(String vessel, String voyage) {
		
		List<CalcTariffBean> thcDetails = new ArrayList<>();
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			thcDetails = jdbcTemplate.query(PortTariffDetailsQueryUtil.THC_COST, new Object[] { voyage }, new BeanPropertyRowMapper<>(
					CalcTariffBean.class));
			
			auditLogDao.auditLogForInsertList(new Object(), "F3641", "", "LIST");

		}catch(Exception e){
			e.printStackTrace();
		}
		// TODO Auto-generated method stub
		return thcDetails;
	}

	@Override
	public PortTariffDetailsResultBean saveEstimateTHC(CalcTariffBean code) {
		
		PortTariffDetailsResultBean resultbean=new PortTariffDetailsResultBean();
		try{
			SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
			String sCurrentdate = sdf.format(new Date());
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String estimateCode ="";
			String narration="NET THC COST FOR - "+code.getVoyage();
			int count = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_EMIRATES_DETAIL_THC+" and status='A' "
					+ "  limit 1",new Object[]{code.getPortSequence(),code.getVoyage()}, Integer.class);
			if(count>0){
				resultbean.setMessage("ESTIMATE already approved for voyage");
				resultbean.setSuccess(false);
			}else{
				 count = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_EMIRATES_THC ,new Object[]{code.getVoyage()}, Integer.class);
					if(count>0){
						
						 count = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.CHECK_DATA_THC
									+ "  limit 1",new Object[]{code.getVoyage(),code.getPortSequence(),code.getPort()}, Integer.class);
						 if(count>0){
							 count = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.CHECK_DATA_JV_NULL_THC
										+ "  limit 1",new Object[]{code.getVoyage(),code.getPortSequence(),code.getPort()}, Integer.class);
							 System.out.println("Estimate jv number null: "+count);
								if(count>0){
									System.out.println("Estimate jv number null");
									estimateCode = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VOYAGE_EST_ID,new Object[]{code.getVoyage()}, String.class);
									 jdbcTemplate.update(PortTariffDetailsQueryUtil.UPDATE_ESTIMATE_THC, new Object[] {code.getCalcUsd(),code.getCalcUsd(),code.getCalcUsd()
											 , code.getVoyage(),Integer.parseInt(code.getPortSequence()),code.getPort() });
									 resultbean.setMessage("ESTIMATE saved successfully");
									 resultbean.setSuccess(true);
								}else{
									resultbean.setMessage("ESTIMATE already approved for voyage");
									resultbean.setSuccess(false);
									return resultbean;
								}
						 }else{
							 estimateCode = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VOYAGE_EST_ID,new Object[]{code.getVoyage()}, String.class);
							 int slNo = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_SL_NO_ESTIMATES,new Object[]{estimateCode}, Integer.class);
							 
							 jdbcTemplate.update(PortTariffDetailsQueryUtil.INSERT_EMIRATES_DETAIL_THC, new Object[] { estimateCode, code.getCalcUsd(), code.getCalcUsd(), code.getCalcUsd(), narration, slNo+1, code.getPort(), code.getVoyage(),
										Integer.parseInt(code.getPortSequence()) });
						 }
						 resultbean.setMessage("ESTIMATE saved successfully");
							resultbean.setSuccess(true);
					}else{
						UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
						String userId = userDetails.getUserId();
						
						estimateCode = jdbcTemplate.queryForObject(EstimatesQueryUtil.estimateCodeCreationQuery, String.class);
						
						Estimates expectedDay = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VESSEL_OPTR, new BeanPropertyRowMapper<>(Estimates.class),
								code.getVoyage());

						Estimates estimatesObj = new Estimates();
						estimatesObj.setEntryDate(sCurrentdate);

						estimatesObj.setJvDate(estimatesObj.getEntryDate());
						estimatesObj.setSectorCode(expectedDay.getSectorCode());
						estimatesObj.setSectorName(expectedDay.getSectorName());
						estimatesObj.setExpectedRvDays(expectedDay.getExpectedRvDays());
						estimatesObj.setActivity(expectedDay.getActivity());
						estimatesObj.setVesselOperator(expectedDay.getVesselOperator());
						estimatesObj.setCompanyLocation(expectedDay.getCompanyLocation());
						estimatesObj.setVesselOpeatorAcctCode(expectedDay.getVesselOpeatorAcctCode());
						estimatesObj.setVesselOwner(expectedDay.getVesselOwner());
						
						jdbcTemplate.update(PortTariffDetailsQueryUtil.INSERT_EMIRATES_DATA_THC, new Object[] {  estimateCode, code.getVesselName(), code.getVoyage(),
								estimatesObj.getSectorCode(), String.valueOf(estimatesObj.getExpectedRvDays()), String.valueOf(estimatesObj.getActualRvDays()), "USD",
								"Estimate for the voyage - " + estimatesObj.getVoyageId(), userId, "C0001", "P", code.getPort(), 1  });
						
						jdbcTemplate.update(PortTariffDetailsQueryUtil.INSERT_EMIRATES_DETAIL_THC, new Object[] { estimateCode, code.getCalcUsd(), code.getCalcUsd(), code.getCalcUsd(), narration, 1, code.getPort(), code.getVoyage(),
								Integer.parseInt(code.getPortSequence()) });
						resultbean.setMessage("ESTIMATE saved successfully");
						resultbean.setSuccess(true);
					}				
					System.out.println("Estimates Code: "+estimateCode );
					
					Estimates expectedDay = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VESSEL_OPTR, new BeanPropertyRowMapper<>(
							Estimates.class), code.getVoyage());
					System.out.println("vessel opr acct: "+expectedDay.getVesselOpeatorAcctCode());
					
					jdbcTemplate.execute(" set datestyle to DMY");
					
					Estimates	objEstimatesBean = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_ESTIMATES_HDR_ON_EDIT, new Object[] { estimateCode },
					
							new BeanPropertyRowMapper<>(Estimates.class));
					
					objEstimatesBean.setEntryDate(sCurrentdate);
					
					objEstimatesBean.setJvDate(code.getJvCreatedDate());
					objEstimatesBean.setSectorCode(expectedDay.getSectorCode());
					objEstimatesBean.setSectorName(expectedDay.getSectorName());
					objEstimatesBean.setExpectedRvDays(expectedDay.getExpectedRvDays());
					objEstimatesBean.setActivity(expectedDay.getActivity());
					objEstimatesBean.setVesselOperator(expectedDay.getVesselOperator());
					objEstimatesBean.setCompanyLocation(expectedDay.getCompanyLocation());
					objEstimatesBean.setVesselOpeatorAcctCode(expectedDay.getVesselOpeatorAcctCode());
					objEstimatesBean.setVesselOwner(expectedDay.getVesselOwner());
//					objEstimatesBean.setJvCreatedDate(code.getJvCreatedDate());
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_ESTIMATES_DTL_THC, new Object[] { estimateCode,code.getVoyage(),code.getPort(),Integer.parseInt(code.getPortSequence())  });
					List<EstimatesDtlBean> portCostList = new ArrayList<>();
					for (Map row : rows) {
						EstimatesDtlBean	objEstimatesDtlBean = new EstimatesDtlBean();
						String costType = (String) row.get("costType");
						BigDecimal bcAmt = (BigDecimal) row.get("bcAmount");
						String estPol=(String) row.get("port");							
						
						objEstimatesDtlBean.setSlNo(Integer.parseInt(row.get("slNo").toString()));	
				
						objEstimatesDtlBean.setCostType(costType);
						objEstimatesDtlBean.setAccountHeadCode((String) row.get("accountHeadCode"));
						objEstimatesDtlBean.setCrAccountHeadCode((String) row.get("crAccountHeadCode"));
						objEstimatesDtlBean.setCurrency("USD");
						objEstimatesDtlBean.setExchangeRate(1);
						objEstimatesDtlBean.setBcAmount(bcAmt.doubleValue());
						objEstimatesDtlBean.setTcAmount(bcAmt.doubleValue());
						objEstimatesDtlBean.setOtherRemarks((String) row.get("otherRemarks"));
						objEstimatesDtlBean.setPort(estPol);
						portCostList.add(objEstimatesDtlBean);
					}
					//objEstimatesBean.setPortcostcheckap(true);
					objEstimatesBean.setThcCostList(portCostList);
					estimatesDAO.approveEstimates(objEstimatesBean,"THC Tariff"); 
					jdbcTemplate.update(PortTariffDetailsQueryUtil.UPDATE_ESTIMATES_HDR_STATUS, new Object[] { estimateCode });
			}

			
			
		}catch(Exception e){
			e.printStackTrace();
			resultbean.setMessage("Unable to save ESTIMATE "+e.getMessage());
			resultbean.setSuccess(false);
		}
		return resultbean;
	}
	
	
	
	
	//Values for Other Cost Items.................................
	
	@Override
	public List<CalcTariffBean> otherCostCalc(String vessel, String voyage) {
		Estimates estimates=new Estimates();
		List<CalcTariffBean> otherCost = new ArrayList<>();
		 DisbursementAccountingBean disbursementAccountingBean = new DisbursementAccountingBean();
		 Estimates objEstimatesBean = new Estimates();
		
		try {
			List<EstimatesDtlBean> termCostList = new ArrayList<>();
			List<EstimatesDtlBean> IPACostList = new ArrayList<>();
			List<EstimatesDtlBean> tallyCostList = new ArrayList<>();
			List<EstimatesDtlBean> agencycrcCostList = new ArrayList<>();
			List<EstimatesDtlBean> lashCostList = new ArrayList<>();
			List<EstimatesDtlBean> ittChargeList = new ArrayList<>();
			List<EstimatesDtlBean> lashUnlashChargeList = new ArrayList<>();
			List<EstimatesDtlBean> dardanellesChargeList = new ArrayList<>();
			List<EstimatesDtlBean> portChangeChargeList = new ArrayList<>();
			List<EstimatesDtlBean> suezCanalTransitChargesList = new ArrayList<>();
			List<EstimatesDtlBean> reStowCostList = new ArrayList<>();
			List<EstimatesDtlBean> ittCostList = new ArrayList<>();
			List<EstimatesDtlBean> stateAgentEmptyMonitoringList = new ArrayList<>();
			List<EstimatesDtlBean> tsCostPrivateVendorList = new ArrayList<>();
			
			//Individual Cost Approve _ Charges
			List<EstimatesDtlBean> freightTaxList = new ArrayList<>();
			List<EstimatesDtlBean> AgencyMonitoringFeeList = new ArrayList<>();
			List<EstimatesDtlBean> miscportCostunList = new ArrayList<>();
			List<EstimatesDtlBean> AQABAPortList = new ArrayList<>();
			
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.execute(" set datestyle to DMY");
			String company = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COMPANY, String.class, voyage);
			
			List<Map<String, Object>> rows = null;
			
			boolean isPendingWPRClosed = weeklyPerformanceDao.checkWPRClosed(voyage);
			
			List<Map<String, Object>> flsPortRowster = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_FLS_PORT_PAIR_TERMINAL, new Object[] { voyage });
			for (Map row : flsPortRowster) {
				String pol = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pol")));
			//	String pod = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pod")));
				String polWSeq = String.valueOf(row.get("pol_with_seq"));
			//	String podWSeq = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pod_with_seq")));
				
				String polSeq =  CommonUtil.returnEmptyForNull(String.valueOf(row.get("port_sequence")));
				
				double termAmt = 0;
				Integer totalteus = 0;
				double bcAmtEsbst = 0.0;
				double bcAmtEsbcn = 0.0;
				double bcAmtInccu = 0.0;
				
				if (pol.trim().equalsIgnoreCase("ESBST")) {
					totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_MOVES, new Object[] { voyage , pol.trim() , polSeq.trim() },
							Integer.class);
					if (totalteus < 80) {
						List<Map<String, Object>> sailingDtRow = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_SAILING_DATE,
								new Object[] { voyage , pol.trim() , Integer.parseInt(polSeq.trim()) });
						for (Map rowNew : sailingDtRow) {
							disbursementAccountingBean.setSailedDate(String.valueOf(rowNew.get("SAILING_DT")));
						}
						DisbursementAccountingBean objCommonUtilityBean = new DisbursementAccountingBean();
						objCommonUtilityBean = disbursementAccountingService.getExchangeRateWithSailed("EUR", disbursementAccountingBean.getSailedDate());
						Double exRate = objCommonUtilityBean.getExchangeRate();
						bcAmtEsbst = 8045.36 / exRate; // (8045.36 - Tc Amount)
						termAmt = Double.parseDouble(dfNew.format(bcAmtEsbst));
					} else {
						termAmt = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.TERMINAL_STEVEDORE_NEW,
								new Object[] { voyage , pol.trim() , polSeq.trim() }, Double.class);
					}
				}else if (pol.trim().equalsIgnoreCase("ESBCN")) {
					totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_MOVES, new Object[] { objEstimatesBean.getVoyageId(), pol.trim(), polSeq.trim() },
							Integer.class);
					if (totalteus < 50) {
						List<Map<String, Object>> sailingDtRow = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_SAILING_DATE,
								new Object[] { voyage, pol.trim(), Integer.parseInt(polSeq.trim()) });
						for (Map row1 : sailingDtRow) {
							disbursementAccountingBean.setSailedDate(String.valueOf(row1.get("SAILING_DT")));
						}
						DisbursementAccountingBean objCommonUtilityBean = new DisbursementAccountingBean();
						objCommonUtilityBean = disbursementAccountingService.getExchangeRateWithSailed("EUR", disbursementAccountingBean.getSailedDate());
						Double exRate = objCommonUtilityBean.getExchangeRate();
						bcAmtEsbcn = 4719.50 / exRate; // (4719.50 - Tc Amount)
						termAmt = Double.parseDouble(dfNew.format(bcAmtEsbcn));
					} else {
						termAmt = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.TERMINAL_STEVEDORE_NEW,
								new Object[] { voyage, pol.trim(), polSeq.trim() }, Double.class);
					}
				} else if (pol.trim().equalsIgnoreCase("INCCU")) {
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					String sailingDate = "";
					List<Map<String, Object>> sailingDtRow = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_SAILING_DATE,
							new Object[] { voyage, pol.trim(), Integer.parseInt(polSeq.trim()) });
					for (Map rowNew : sailingDtRow) {
						sailingDate = String.valueOf(rowNew.get("SAILING_DT"));
					}
					if (sailingDate.equalsIgnoreCase("")) {
						List<Map<String, Object>> etaDtRow = jdbcTemplate.queryForList(DisbursementAccountingQueryUtil.GET_ETA_DATE,
								new Object[] { voyage, pol.trim(), Integer.parseInt(polSeq.trim()) });
						for (Map rowNew1 : etaDtRow) {
							sailingDate = String.valueOf(rowNew1.get("ETA_DT"));
						}
					}
					if (!sailingDate.equalsIgnoreCase("")) {
						// Date dateSailed = sdf.parse(sailingDate);
						// Date dateForTerminalActive = sdf.parse("01/03/2023");
						// if (dateSailed.after(dateForTerminalActive)) {
						String vesselOptr = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VSL_OPTR_BY_VGE, new Object[] { voyage.trim() },
								String.class);
						if (vesselOptr.trim().equalsIgnoreCase("MARSALINER")) {
							DisbursementAccountingBean objCommonUtilityBean = new DisbursementAccountingBean();
							objCommonUtilityBean = disbursementAccountingService.getExchangeRateWithSailed("INR", sailingDate);
							Double exRate = objCommonUtilityBean.getExchangeRate();
							bcAmtInccu = 9440.00 / exRate; // (9440.00 - Tc Amount)
							termAmt = Double.parseDouble(dfNew.format(bcAmtInccu));
						}
						// }
					}
				}else {
				
				/*--------------------------------------------------------------*/
				termAmt =  jdbcTemplate.queryForObject(VoyageCostingQueryUtil.TERMINAL_STEVEDORE_NEW, new Object[] {  voyage , pol.trim() , polSeq.trim() }, Double.class);
				}
				EstimatesDtlBean termcostobj = new EstimatesDtlBean();
				termcostobj.setCostType("Terminal Stevedore");
				termcostobj.setPort(pol.trim());
				//slotCostObj.setPod(podWSeq);
				termcostobj.setAccountHeadCode("");
				termcostobj.setCurrency("USD");
				termcostobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
				termcostobj.setExchangeRate(1);
				termcostobj.setBcAmount(termAmt);
				termcostobj.setTcAmount(termAmt);
				termcostobj.setBcAmountApproved(termAmt);
				termcostobj.setOtherRemarks("TERMINAL STEVEDORE COST FOR - " + voyage);
				termcostobj.setPolSeq(Integer.parseInt(polSeq.trim()));
				termCostList.add(termcostobj);
			}
			
			//IPA Stevedore cost
			
			List<Map<String, Object>> flsPortRowsterIPA = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_FLS_PORT_PAIR_TERMINAL, new Object[] { voyage });
			for (Map row : flsPortRowster) {
				String pol = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pol")));
			//	String pod = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pod")));
				String polWSeq = String.valueOf(row.get("pol_with_seq"));
			//	String podWSeq = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pod_with_seq")));
				
				String polSeq =  CommonUtil.returnEmptyForNull(String.valueOf(row.get("port_sequence")));
				
				double termAmt = 0;
		
				termAmt =  jdbcTemplate.queryForObject(VoyageCostingQueryUtil.IPA_STEVEDORING_NEW, new Object[] {  voyage , pol.trim() , polSeq.trim() }, Double.class);
				
				EstimatesDtlBean termcostobj = new EstimatesDtlBean();
				termcostobj.setCostType("IPA STEVEDORING Cost");
				termcostobj.setPort(pol.trim());
				//slotCostObj.setPod(podWSeq);
				termcostobj.setAccountHeadCode("");
				termcostobj.setCurrency("USD");
				termcostobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
				termcostobj.setExchangeRate(1);
				termcostobj.setBcAmount(termAmt);
				termcostobj.setTcAmount(termAmt);
				termcostobj.setBcAmountApproved(termAmt);
				termcostobj.setOtherRemarks("IPA STEVEDORING COST FOR - " + voyage);
				termcostobj.setPolSeq(Integer.parseInt(polSeq.trim()));
				IPACostList.add(termcostobj);
			}
			
			
			//TALLY COST
			List<Map<String, Object>> flsPortRowstally = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_FLS_PORT_PAIR_TERMINAL, new Object[] { voyage });
			for (Map row : flsPortRowstally) {
				String pol = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pol")));
			//	String pod = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pod")));
				String polWSeq = String.valueOf(row.get("pol_with_seq"));
			//	String podWSeq = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pod_with_seq")));
				String polSeq =  CommonUtil.returnEmptyForNull(String.valueOf(row.get("port_sequence")));
				
				
				double tallyAmt = 0;
				
				
				tallyAmt =  jdbcTemplate.queryForObject(VoyageCostingQueryUtil.TALLY_NEW, new Object[] {  voyage , pol.trim() , polSeq.trim() }, Double.class);
				
				EstimatesDtlBean tallycostobj = new EstimatesDtlBean();
				tallycostobj.setCostType("Tally");
				tallycostobj.setPort(pol.trim());
				//slotCostObj.setPod(podWSeq);
				tallycostobj.setAccountHeadCode("");
				tallycostobj.setCurrency("USD");
				tallycostobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
				tallycostobj.setExchangeRate(1);
				tallycostobj.setBcAmount(tallyAmt);
				tallycostobj.setTcAmount(tallyAmt);
				tallycostobj.setBcAmountApproved(tallyAmt);
				tallycostobj.setOtherRemarks("TALLY COST FOR - " + voyage);
				tallycostobj.setPolSeq(Integer.parseInt(polSeq.trim()));
				tallyCostList.add(tallycostobj);
			}
			
			

			//AGENCY CRC
			List<Map<String, Object>> flsPortRowsagency = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_FLS_PORT_PAIR_TERMINAL, new Object[] { voyage });
			for (Map row : flsPortRowsagency) {
				String pol = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pol")));
			//	String pod = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pod")));
				String polWSeq = String.valueOf(row.get("pol_with_seq"));
			//	String podWSeq = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pod_with_seq")));
				
				String polSeq =  CommonUtil.returnEmptyForNull(String.valueOf(row.get("port_sequence")));
				
				double agencyAmt = 0;
				
				
				agencyAmt =  jdbcTemplate.queryForObject(VoyageCostingQueryUtil.AGENYC_CRC_NEW, new Object[] {  voyage , pol.trim() , polSeq.trim() }, Double.class);
				
				
				EstimatesDtlBean agencycrcostobj = new EstimatesDtlBean();
				agencycrcostobj.setCostType("Agency Crc");
				agencycrcostobj.setPort(pol.trim());
				agencycrcostobj.setAccountHeadCode("");
				agencycrcostobj.setCurrency("USD");
				agencycrcostobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
				agencycrcostobj.setExchangeRate(1);
				agencycrcostobj.setBcAmount(agencyAmt);
				agencycrcostobj.setTcAmount(agencyAmt);
				agencycrcostobj.setBcAmountApproved(agencyAmt);
				agencycrcostobj.setPolSeq(Integer.parseInt(polSeq.trim()));
				agencycrcostobj.setOtherRemarks("AGENCY CRC COST FOR - " + voyage);
				agencycrcCostList.add(agencycrcostobj);
			}
			
			
			//lashing
			List<Map<String, Object>> flsPortRowslashing = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_FLS_PORT_PAIR_TERMINAL, new Object[] { voyage });
			for (Map row : flsPortRowslashing) {
				String pol = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pol")));
			//	String pod = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pod")));
				String polWSeq = String.valueOf(row.get("pol_with_seq"));
			//	String podWSeq = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pod_with_seq")));
				
				String polSeq =  CommonUtil.returnEmptyForNull(String.valueOf(row.get("port_sequence")));
				
				double lashingAmt = 0;
				
				
				lashingAmt =  jdbcTemplate.queryForObject(VoyageCostingQueryUtil.LASHING_GALEX_CIX_NEW, new Object[] {  voyage , pol.trim() , polSeq.trim() }, Double.class);
				
				
				EstimatesDtlBean lashcostobj = new EstimatesDtlBean();
				lashcostobj.setCostType("Lashing");
				lashcostobj.setPort(pol.trim());
				lashcostobj.setAccountHeadCode("");
				lashcostobj.setCurrency("USD");
				lashcostobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
				lashcostobj.setExchangeRate(1);
				lashcostobj.setBcAmount(lashingAmt);
				lashcostobj.setTcAmount(lashingAmt);
				lashcostobj.setBcAmountApproved(lashingAmt);
				lashcostobj.setOtherRemarks("LASHING COST FOR - " + voyage);
				lashcostobj.setPolSeq(Integer.parseInt(polSeq.trim()));
				lashCostList.add(lashcostobj);
			}
			
			// ADDED BY SUNDAR FOR ITT CHARGES (ITT Charge - Lanka CICT/SAGT)
			
			List<Map<String, Object>> flsPortRowsItt = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_FLS_PORT_PAIR_TERMINAL, new Object[] { voyage });
			for (Map row : flsPortRowsItt) {
				String pol = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pol")));
				String polWSeq = String.valueOf(row.get("pol_with_seq"));
				String polSeq =  CommonUtil.returnEmptyForNull(String.valueOf(row.get("port_sequence")));
				double ittAmt = 0;
				
				ittAmt =  jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_ITT_TOTAL_COUNT, new Object[] {  voyage , pol.trim() , polSeq.trim() }, Double.class);
				
				EstimatesDtlBean ittcostobj = new EstimatesDtlBean();
				ittcostobj.setCostType("Itt Charges");
				ittcostobj.setPort(pol.trim());
				ittcostobj.setAccountHeadCode("");
				ittcostobj.setCurrency("USD");
				ittcostobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
				ittcostobj.setExchangeRate(1);
				ittcostobj.setBcAmount(ittAmt);
				ittcostobj.setTcAmount(ittAmt);
				ittcostobj.setBcAmountApproved(ittAmt);
				ittcostobj.setOtherRemarks("ITT CHARGES FOR - " + voyage);
				ittcostobj.setPolSeq(Integer.parseInt(polSeq.trim()));
				ittChargeList.add(ittcostobj);
				
			}
			
			// END
			
			// ADDED BY SUNDAR FOR LASHING/UNLASHING CHARGES (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)

			List<Map<String, Object>> flsPortRowsLashingUnlashing = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_FLS_PORT_PAIR_TERMINAL, new Object[] { voyage });
			for (Map row : flsPortRowsLashingUnlashing) {
				String pol = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pol")));
				String polWSeq = String.valueOf(row.get("pol_with_seq"));
				String polSeq = CommonUtil.returnEmptyForNull(String.valueOf(row.get("port_sequence")));
				double lashUnlashAmt = 0;
				
				List<String> turkeyPortList = new ArrayList<>();

				turkeyPortList = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_TURKEY_PORT_LIST, String.class);

				if (turkeyPortList.contains(pol.trim())) {

					lashUnlashAmt = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_TOTAL_CONTAINER_COUNT_FOR_SAPH, new Object[] { voyage, pol.trim() }, Double.class);

					EstimatesDtlBean lashunlashcostobj = new EstimatesDtlBean();
					lashunlashcostobj.setCostType("Lashing/Unlashing");
					lashunlashcostobj.setPort(pol.trim());
					lashunlashcostobj.setAccountHeadCode("");
					lashunlashcostobj.setCurrency("USD");
					lashunlashcostobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
					lashunlashcostobj.setExchangeRate(1);
					lashunlashcostobj.setBcAmount(lashUnlashAmt);
					lashunlashcostobj.setTcAmount(lashUnlashAmt);
					lashunlashcostobj.setBcAmountApproved(lashUnlashAmt);
					lashunlashcostobj.setOtherRemarks("LASHING/UNLASHING FOR - " + voyage);
					lashunlashcostobj.setPolSeq(Integer.parseInt(polSeq.trim()));
					lashUnlashChargeList.add(lashunlashcostobj);

				} else {

					EstimatesDtlBean lashunlashcostobj = new EstimatesDtlBean();
					lashunlashcostobj.setCostType("Lashing/Unlashing");
					lashunlashcostobj.setPort(pol.trim());
					lashunlashcostobj.setAccountHeadCode("");
					lashunlashcostobj.setCurrency("USD");
					lashunlashcostobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
					lashunlashcostobj.setExchangeRate(1);
					lashunlashcostobj.setBcAmount(lashUnlashAmt);
					lashunlashcostobj.setTcAmount(lashUnlashAmt);
					lashunlashcostobj.setBcAmountApproved(lashUnlashAmt);
					lashunlashcostobj.setOtherRemarks("LASHING/UNLASHING FOR - " + voyage);
					lashunlashcostobj.setPolSeq(Integer.parseInt(polSeq.trim()));
					lashUnlashChargeList.add(lashunlashcostobj);

				}

			}
			
			// END LASHING/UNLASHING
			
			// ADDED BY SUNDAR FOR DARDANELLES CHARGES (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)
			
			List<Map<String, Object>> flsPortRowsDardanelles = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_FLS_PORT_PAIR_TERMINAL, new Object[] { voyage });
			for (Map row : flsPortRowsDardanelles) {
				String pol = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pol")));
				String polWSeq = String.valueOf(row.get("pol_with_seq"));
				String polSeq = CommonUtil.returnEmptyForNull(String.valueOf(row.get("port_sequence")));
				double dardanellesAmt = 0;

				List<String> turkeyPortList = new ArrayList<>();

				turkeyPortList = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_TURKEY_PORT_LIST, String.class);

				if (turkeyPortList.contains(pol.trim())) {

					String arr[] = voyage.split("-");
					String vesselCode = arr[0];

					dardanellesAmt = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_TOTAL_DARDANELLES_AMOUNT,
							new Object[] { vesselCode.trim(), voyage.trim(), pol.trim(), polSeq.trim() }, Double.class);

					EstimatesDtlBean dardanellesobj = new EstimatesDtlBean();
					dardanellesobj.setCostType("DARDANELLES");
					dardanellesobj.setPort(pol.trim());
					dardanellesobj.setAccountHeadCode("");
					dardanellesobj.setCurrency("USD");
					dardanellesobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
					dardanellesobj.setExchangeRate(1);
					dardanellesobj.setBcAmount(dardanellesAmt);
					dardanellesobj.setTcAmount(dardanellesAmt);
					dardanellesobj.setBcAmountApproved(dardanellesAmt);
					dardanellesobj.setOtherRemarks("DARDANELLES FOR - " + voyage);
					dardanellesobj.setPolSeq(Integer.parseInt(polSeq.trim()));
					dardanellesChargeList.add(dardanellesobj);

				} else {

					EstimatesDtlBean dardanellesobj = new EstimatesDtlBean();
					dardanellesobj.setCostType("DARDANELLES");
					dardanellesobj.setPort(pol.trim());
					dardanellesobj.setAccountHeadCode("");
					dardanellesobj.setCurrency("USD");
					dardanellesobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
					dardanellesobj.setExchangeRate(1);
					dardanellesobj.setBcAmount(dardanellesAmt);
					dardanellesobj.setTcAmount(dardanellesAmt);
					dardanellesobj.setBcAmountApproved(dardanellesAmt);
					dardanellesobj.setOtherRemarks("DARDANELLES FOR - " + voyage);
					dardanellesobj.setPolSeq(Integer.parseInt(polSeq.trim()));
					dardanellesChargeList.add(dardanellesobj);

				}

			}

			// END
			
			// ADDED BY SUNDAR FOR PORT CHANGE CHARGE (Port tariff - THLCH _ PCC)

			List<Map<String, Object>> flsPortRowsPortChangeCharge = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_FLS_PORT_PAIR_TERMINAL, new Object[] { voyage });
			for (Map row : flsPortRowsPortChangeCharge) {
				String pol = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pol")));
				String polWSeq = String.valueOf(row.get("pol_with_seq"));
				String polSeq = CommonUtil.returnEmptyForNull(String.valueOf(row.get("port_sequence")));
				double portChangeChargeAmt = 0;

				if (pol.trim().equalsIgnoreCase("THLCH")) {

					portChangeChargeAmt = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_TOTAL_FOR_PORT_CHANGE_CHARGE, new Object[] { voyage, pol.trim(), polSeq.trim() },
							Double.class);

					EstimatesDtlBean portchangechargecostobj = new EstimatesDtlBean();
					portchangechargecostobj.setCostType("Port Change Charge");
					portchangechargecostobj.setPort(pol.trim());
					portchangechargecostobj.setAccountHeadCode("");
					portchangechargecostobj.setCurrency("USD");
					portchangechargecostobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
					portchangechargecostobj.setExchangeRate(1);
					portchangechargecostobj.setBcAmount(portChangeChargeAmt);
					portchangechargecostobj.setTcAmount(portChangeChargeAmt);
					portchangechargecostobj.setBcAmountApproved(portChangeChargeAmt);
					portchangechargecostobj.setOtherRemarks("PORT CHANGE CHARGE FOR - " + voyage);
					portchangechargecostobj.setPolSeq(Integer.parseInt(polSeq.trim()));
					portChangeChargeList.add(portchangechargecostobj);

				} else {

					EstimatesDtlBean portchangechargecostobj = new EstimatesDtlBean();
					portchangechargecostobj.setCostType("Port Change Charge");
					portchangechargecostobj.setPort(pol.trim());
					portchangechargecostobj.setAccountHeadCode("");
					portchangechargecostobj.setCurrency("USD");
					portchangechargecostobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
					portchangechargecostobj.setExchangeRate(1);
					portchangechargecostobj.setBcAmount(portChangeChargeAmt);
					portchangechargecostobj.setTcAmount(portChangeChargeAmt);
					portchangechargecostobj.setBcAmountApproved(portChangeChargeAmt);
					portchangechargecostobj.setOtherRemarks("PORT CHANGE CHARGE FOR - " + voyage);
					portchangechargecostobj.setPolSeq(Integer.parseInt(polSeq.trim()));
					portChangeChargeList.add(portchangechargecostobj);

				}

			}
			
			// END PORT CHANGE CHARGE
			
			// ADDED BY SUNDAR FOR EGSUZ PORT (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)

			List<Map<String, Object>> flsPortRowsSuezCanalTransitCharges = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_FLS_PORT_PAIR_TERMINAL, new Object[] { voyage });
			for (Map row : flsPortRowsSuezCanalTransitCharges) {
				String pol = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pol")));
				String polWSeq = String.valueOf(row.get("pol_with_seq"));
				String polSeq = CommonUtil.returnEmptyForNull(String.valueOf(row.get("port_sequence")));
				double suezCanalTransitChargesAmt = 0;
				int suezCanalTransitChargesDepartureCount = 0;

				if (pol.trim().equalsIgnoreCase("EGSUZ")) {

					suezCanalTransitChargesDepartureCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_SUEZ_CANAL_TRANSIT_CHARGES_DEPARTURE_COUNT, Integer.class,
							voyage.trim(), pol.trim(), polSeq.trim());

					if (suezCanalTransitChargesDepartureCount > 0) {

						suezCanalTransitChargesAmt = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_SUEZ_CANAL_TRANSIT_CHARGES,
								new Object[] { voyage, pol.trim(), polSeq.trim() }, Double.class);

					}

					EstimatesDtlBean suezcanaltransitchargescostobj = new EstimatesDtlBean();
					suezcanaltransitchargescostobj.setCostType("Suez Canal Transhit Charges");
					suezcanaltransitchargescostobj.setPort(pol.trim());
					suezcanaltransitchargescostobj.setAccountHeadCode("");
					suezcanaltransitchargescostobj.setCurrency("USD");
					suezcanaltransitchargescostobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
					suezcanaltransitchargescostobj.setExchangeRate(1);
					suezcanaltransitchargescostobj.setBcAmount(suezCanalTransitChargesAmt);
					suezcanaltransitchargescostobj.setTcAmount(suezCanalTransitChargesAmt);
					suezcanaltransitchargescostobj.setBcAmountApproved(suezCanalTransitChargesAmt);
					suezcanaltransitchargescostobj.setOtherRemarks("SUEZ CANAL TRANSIT CHARGES FOR - " + voyage);
					suezcanaltransitchargescostobj.setPolSeq(Integer.parseInt(polSeq.trim()));
					suezCanalTransitChargesList.add(suezcanaltransitchargescostobj);

				} else {

					EstimatesDtlBean suezcanaltransitchargescostobj = new EstimatesDtlBean();
					suezcanaltransitchargescostobj.setCostType("Suez Canal Transhit Charges");
					suezcanaltransitchargescostobj.setPort(pol.trim());
					suezcanaltransitchargescostobj.setAccountHeadCode("");
					suezcanaltransitchargescostobj.setCurrency("USD");
					suezcanaltransitchargescostobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
					suezcanaltransitchargescostobj.setExchangeRate(1);
					suezcanaltransitchargescostobj.setBcAmount(suezCanalTransitChargesAmt);
					suezcanaltransitchargescostobj.setTcAmount(suezCanalTransitChargesAmt);
					suezcanaltransitchargescostobj.setBcAmountApproved(suezCanalTransitChargesAmt);
					suezcanaltransitchargescostobj.setOtherRemarks("SUEZ CANAL TRANSIT CHARGES FOR - " + voyage);
					suezcanaltransitchargescostobj.setPolSeq(Integer.parseInt(polSeq.trim()));
					suezCanalTransitChargesList.add(suezcanaltransitchargescostobj);

				}

			}
			
			// END PORT CHANGE CHARGE
			
			// ADDED BY SUNDAR FOR RESTOW COST (New Module _ Operation - Misc Cost Approve)
			
			List<Map<String, Object>> flsPortRowsRestowCost = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_FLS_PORT_PAIR_TERMINAL, new Object[] { voyage });
			for (Map row : flsPortRowsRestowCost) {
				String pol = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pol")));
				String polWSeq = String.valueOf(row.get("pol_with_seq"));
				String polSeq =  CommonUtil.returnEmptyForNull(String.valueOf(row.get("port_sequence")));
				double restowAmt = 0;
				int restowMiscCount = 0;
				
				restowMiscCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_RESTOW_COST_MISC_COUNT, Integer.class, voyage.trim(), pol.trim(), polSeq.trim());

				if (restowMiscCount > 0) {

					restowAmt = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_RESTOW_COST_MISC, new Object[] { voyage, pol.trim(), polSeq.trim() }, Double.class);

				}
				
				EstimatesDtlBean restowcostobj = new EstimatesDtlBean();
				restowcostobj.setCostType("RE-STOW COST(Budgeted)");
				restowcostobj.setPort(pol.trim());
				restowcostobj.setAccountHeadCode("");
				restowcostobj.setCurrency("USD");
				restowcostobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
				restowcostobj.setExchangeRate(1);
				restowcostobj.setBcAmount(restowAmt);
				restowcostobj.setTcAmount(restowAmt);
				restowcostobj.setBcAmountApproved(restowAmt);
				restowcostobj.setOtherRemarks("RE-STOW COST(Budgeted) FOR - " + voyage);
				restowcostobj.setPolSeq(Integer.parseInt(polSeq.trim()));
				reStowCostList.add(restowcostobj);
				
			}
			
			// END RESTOW COST
			
			// ADDED BY SUNDAR FOR ITT COST (New Module _ Operation - Misc Cost Approve)
			
			List<Map<String, Object>> flsPortRowsIttCost = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_FLS_PORT_PAIR_TERMINAL, new Object[] { voyage });
			for (Map row : flsPortRowsIttCost) {
				String pol = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pol")));
				String polWSeq = String.valueOf(row.get("pol_with_seq"));
				String polSeq =  CommonUtil.returnEmptyForNull(String.valueOf(row.get("port_sequence")));
				double ittAmt = 0;
				int ittMiscCount = 0;
				
				ittMiscCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_ITT_COST_MISC_COUNT, Integer.class, voyage.trim(), pol.trim(), polSeq.trim());

				if (ittMiscCount > 0) {

					ittAmt = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_ITT_COST_MISC, new Object[] { voyage, pol.trim(), polSeq.trim() }, Double.class);

				}
				
				EstimatesDtlBean ittcostobj = new EstimatesDtlBean();
				ittcostobj.setCostType("ITT COST(Budgeted)");
				ittcostobj.setPort(pol.trim());
				ittcostobj.setAccountHeadCode("");
				ittcostobj.setCurrency("USD");
				ittcostobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
				ittcostobj.setExchangeRate(1);
				ittcostobj.setBcAmount(ittAmt);
				ittcostobj.setTcAmount(ittAmt);
				ittcostobj.setBcAmountApproved(ittAmt);
				ittcostobj.setOtherRemarks("ITT COST(Budgeted) FOR - " + voyage);
				ittcostobj.setPolSeq(Integer.parseInt(polSeq.trim()));
				ittCostList.add(ittcostobj);
				
			}
			
			// END ITT COST
			
			// ADDED BY MOHAMED FOR Freight Tax (Individual Cost Approve _Charges)

			List<Map<String, Object>> flsPortRowsFreightTax = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_FLS_PORT_PAIR_TERMINAL, new Object[] { voyage });
			for (Map row : flsPortRowsFreightTax) {
				String pol = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pol")));
				String polWSeq = String.valueOf(row.get("pol_with_seq"));
				String polSeq = CommonUtil.returnEmptyForNull(String.valueOf(row.get("port_sequence")));
				double ittAmt = 0;

				if (pol.trim().equalsIgnoreCase("THLCH")) {

					List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_FreightTax_Teus, new Object[] { voyage });

					double totalteus = 0.0;

					for (Map row2 : rows1) {
						// bean.setSector_wise_rate(row2.get("sector_wise_rate").toString());
						totalteus = totalteus + Double.parseDouble(row2.get("sector_wise_rate").toString());
					}

					// GET_FreightTax_invoiceamt
					String invoiceamt = "";
					invoiceamt = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_FreightTax_invoiceamt, new Object[] { voyage }, String.class);

					// Parse invoiceamt to double
					double invoiceAmtDouble = Double.parseDouble(invoiceamt);

					// Calculate total amount
					double totalAmount = totalteus + invoiceAmtDouble;

					// Calculate FreightTaxamt
					double freightTaxAmt = (totalAmount * 1.5) / 100;

					if (freightTaxAmt > 0) {
						EstimatesDtlBean freightTaxobj = new EstimatesDtlBean();
						freightTaxobj.setCostType("Freight Tax");
						freightTaxobj.setPort(pol.trim());
						freightTaxobj.setAccountHeadCode("");
						freightTaxobj.setCurrency("USD");
						freightTaxobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
						freightTaxobj.setExchangeRate(1);
						freightTaxobj.setBcAmount(freightTaxAmt);
						freightTaxobj.setTcAmount(freightTaxAmt);
						freightTaxobj.setBcAmountApproved(freightTaxAmt);
						freightTaxobj.setOtherRemarks("Freight Tax FOR - " + voyage);
						freightTaxobj.setPolSeq(Integer.parseInt(polSeq.trim()));
						freightTaxList.add(freightTaxobj);
					}else {
						EstimatesDtlBean freightTaxobj = new EstimatesDtlBean();
						freightTaxobj.setCostType("Freight Tax");
						freightTaxobj.setPort(pol.trim());
						freightTaxobj.setAccountHeadCode("");
						freightTaxobj.setCurrency("USD");
						freightTaxobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
						freightTaxobj.setExchangeRate(1);
						freightTaxobj.setBcAmount(0);
						freightTaxobj.setTcAmount(0);
						freightTaxobj.setBcAmountApproved(0);
						freightTaxobj.setOtherRemarks("Freight Tax FOR - " + voyage);
						freightTaxobj.setPolSeq(Integer.parseInt(polSeq.trim()));
						freightTaxList.add(freightTaxobj);
					}
				}
			}

			// END Freight Tax
						
						
			// ADDED BY MOHAMED FOR Agency Monitoring Fee (Individual Cost Approve _Charges)

			List<Map<String, Object>> flsPortRowsAgencyMonitoringFeeCharges = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_FLS_PORT_PAIR_TERMINAL, new Object[] { voyage });
			for (Map row : flsPortRowsAgencyMonitoringFeeCharges) {
				String pol = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pol")));
				String polWSeq = String.valueOf(row.get("pol_with_seq"));
				String polSeq = CommonUtil.returnEmptyForNull(String.valueOf(row.get("port_sequence")));
				double AgencyMonitoringFeeCharges = 0;
				int countAgencyMonitoringFee = 0;

				countAgencyMonitoringFee = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_AGENCYMONITORINGFEE_COUNT,
						new Object[] { voyage.trim(), pol.trim(), polSeq.trim() }, Integer.class);

				if (countAgencyMonitoringFee > 0) {

					AgencyMonitoringFeeCharges = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_TOTAL_TUES_AGENCYMONITORINGFEE,
							new Object[] {  voyage.trim(), pol.trim(), polSeq.trim() }, Double.class);

				}

				EstimatesDtlBean AgencyMonitoringFeeobj = new EstimatesDtlBean();
				AgencyMonitoringFeeobj.setCostType("Agency Monitoring Fee");
				AgencyMonitoringFeeobj.setPort(pol.trim());
				AgencyMonitoringFeeobj.setAccountHeadCode("");
				AgencyMonitoringFeeobj.setCurrency("USD");
				AgencyMonitoringFeeobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
				AgencyMonitoringFeeobj.setExchangeRate(1);
				AgencyMonitoringFeeobj.setBcAmount(AgencyMonitoringFeeCharges);
				AgencyMonitoringFeeobj.setTcAmount(AgencyMonitoringFeeCharges);
				AgencyMonitoringFeeobj.setBcAmountApproved(AgencyMonitoringFeeCharges);
				AgencyMonitoringFeeobj.setOtherRemarks("Agency Monitoring Fee FOR - " + voyage);
				AgencyMonitoringFeeobj.setPolSeq(Integer.parseInt(polSeq.trim()));
				AgencyMonitoringFeeList.add(AgencyMonitoringFeeobj);

			}

			// END Agency Monitoring Fee
			
			// ADDED BY MOHAMED FOR MiscCostCharge (Re-Stow Cost, Reefer Cost, Hazardous Surcharge Cost, Lashing Unlashing Cost, ITT Cost, Other Cost) (Individual Cost Approve_Charges)

			List<Map<String, Object>> flsPortRowsreStowCost = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_FLS_PORT_PAIR_TERMINAL, new Object[] { voyage });
			for (Map row : flsPortRowsreStowCost) {
			String pol = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pol")));
			String polWSeq = String.valueOf(row.get("pol_with_seq"));
			String polSeq = CommonUtil.returnEmptyForNull(String.valueOf(row.get("port_sequence")));
			double miscportcost1 = 0.0;
			int reStowCount = 0;
			
			String miscCountCheck = " with a as( with t1 as ( select departure_id, round((cost / exchange)::numeric) as amount from departure_des_detail "
					+ " where cost_type = 'MARSALINER Expenses' group by departure_id,cost,exchange ) "
					+ " select distinct hdr.voyage_no, hdr.port_id, hdr.port_sequence, coalesce(sum(amount),0) as total from vessel_departure_hdr hdr "
					+ " left join t1 on t1.departure_id = hdr.departure_id where hdr.voyage_no = '" + voyage.trim() + "' and hdr.port_id = '"
					+ pol.trim() + "' and hdr.port_sequence = '" + polSeq.trim() + "'"
					+ " group by hdr.voyage_no,hdr.port_id,hdr.port_sequence order by port_sequence ) "
					+ " select coalesce(a.total,0) as total from voyage_port vp left join a on a.voyage_no= vp.voyage_id and a.port_sequence::int = vp.port_sequence::int "
					+ " where is_next_voyage != 'Y' and voyage_id =  '" + voyage.trim() + "' and vp.from_port_id = '" + pol.trim()
					+ "' and vp.port_sequence::varchar = '" + polSeq.trim() + "'  order by vp.port_sequence::int ";

			Double MiscCostChargeCount1 = jdbcTemplate.queryForObject(miscCountCheck, new Object[] {}, Double.class);
			
			

	
			if (MiscCostChargeCount1 > 0) {

				String miscportcost = "";

				miscportcost = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_MISC_PORT_COST,
						new Object[] { voyage.trim(), pol.trim(), polSeq.trim() }, String.class);

				miscportcost1 = Double.parseDouble(miscportcost);

			}

			EstimatesDtlBean miscportcostobj = new EstimatesDtlBean();
			miscportcostobj.setCostType("Misc Port Cost");
			miscportcostobj.setPort(pol.trim());
			miscportcostobj.setAccountHeadCode("");
			miscportcostobj.setCurrency("USD");
			miscportcostobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
			miscportcostobj.setExchangeRate(1);
			miscportcostobj.setBcAmount(miscportcost1);
			miscportcostobj.setTcAmount(miscportcost1);
			miscportcostobj.setBcAmountApproved(miscportcost1);
			miscportcostobj.setOtherRemarks("Misc Port Cost FOR - " + voyage);
			miscportcostobj.setPolSeq(Integer.parseInt(polSeq.trim()));
			miscportCostunList.add(miscportcostobj);

			}

			// END Re-Stow Cost
			
			// ADDED BY MOHAMED FOR AQABA Cost (Individual Cost Approve_Charges)

			List<Map<String, Object>> flsPortRowsAQABAPortc = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_FLS_PORT_PAIR_TERMINAL, new Object[] { voyage });
			for (Map row : flsPortRowsAQABAPortc) {
				String pol = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pol")));
				String polWSeq = String.valueOf(row.get("pol_with_seq"));
				String polSeq = CommonUtil.returnEmptyForNull(String.valueOf(row.get("port_sequence")));
				double AQABAPortc = 0;
				int countAQABAPort = 0;

				if (pol.trim().equalsIgnoreCase("JOAQJ")) {

					String AQABAPortCount1 = "select count(*) from get_Aqaba_port_RebateAmt(?,?)";

					countAQABAPort = jdbcTemplate.queryForObject(AQABAPortCount1, new Object[] { voyage.trim(), pol.trim() }, Integer.class);
					if (countAQABAPort > 0) {
						AQABAPortc = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_get_Aqaba_port_RebateAmt, new Object[] { voyage.trim(), pol.trim() }, Double.class);

						if (AQABAPortc > 0) {
							EstimatesDtlBean AQABAPortcobj = new EstimatesDtlBean();
							AQABAPortcobj.setCostType("AQABA Cost");
							AQABAPortcobj.setPort(pol.trim());
							AQABAPortcobj.setAccountHeadCode("");
							AQABAPortcobj.setCurrency("USD");
							AQABAPortcobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
							AQABAPortcobj.setExchangeRate(1);
							AQABAPortcobj.setBcAmount(AQABAPortc);
							AQABAPortcobj.setTcAmount(AQABAPortc);
							AQABAPortcobj.setBcAmountApproved(AQABAPortc);
							AQABAPortcobj.setOtherRemarks("AQABA Cost FOR - " + voyage);
							AQABAPortcobj.setPolSeq(Integer.parseInt(polSeq.trim()));
							AQABAPortList.add(AQABAPortcobj);
						} else {
							EstimatesDtlBean AQABAPortcobj = new EstimatesDtlBean();
							AQABAPortcobj.setCostType("AQABA Cost");
							AQABAPortcobj.setPort(pol.trim());
							AQABAPortcobj.setAccountHeadCode("");
							AQABAPortcobj.setCurrency("USD");
							AQABAPortcobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
							AQABAPortcobj.setExchangeRate(1);
							AQABAPortcobj.setBcAmount(AQABAPortc);
							AQABAPortcobj.setTcAmount(AQABAPortc);
							AQABAPortcobj.setBcAmountApproved(AQABAPortc);
							AQABAPortcobj.setOtherRemarks("AQABA Cost FOR - " + voyage);
							AQABAPortcobj.setPolSeq(Integer.parseInt(polSeq.trim()));
							AQABAPortList.add(AQABAPortcobj);
						}
					} else {
						EstimatesDtlBean AQABAPortcobj = new EstimatesDtlBean();
						AQABAPortcobj.setCostType("AQABA Cost");
						AQABAPortcobj.setPort(pol.trim());
						AQABAPortcobj.setAccountHeadCode("");
						AQABAPortcobj.setCurrency("USD");
						AQABAPortcobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
						AQABAPortcobj.setExchangeRate(1);
						AQABAPortcobj.setBcAmount(0);
						AQABAPortcobj.setTcAmount(0);
						AQABAPortcobj.setBcAmountApproved(0);
						AQABAPortcobj.setOtherRemarks("AQABA Cost FOR - " + voyage);
						AQABAPortcobj.setPolSeq(Integer.parseInt(polSeq.trim()));
						AQABAPortList.add(AQABAPortcobj);
					}

				}
			}

			// END AQABA Cost
			
			// ADDED BY SUNDAR FOR STATE AGENT EMPTY MONITORING (TARIFF UPDATE AT IRAQ PORT)

			List<Map<String, Object>> flsPortRowsStateAgentEmptyMonitoring = jdbcTemplate.queryForList(EstimatesQueryUtil.GET_FLS_PORT_PAIR_TERMINAL, new Object[] { voyage });
			for (Map row : flsPortRowsStateAgentEmptyMonitoring) {
				String pol = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pol")));
				String polWSeq = String.valueOf(row.get("pol_with_seq"));
				String polSeq = CommonUtil.returnEmptyForNull(String.valueOf(row.get("port_sequence")));
				double stateAgentEmptyMonitoringAmt = 0;
				int stateAgentEmptyMonitoringCount = 0;

				if (pol.trim().equalsIgnoreCase("ICT") || pol.trim().equalsIgnoreCase("IQBGT") || pol.trim().equalsIgnoreCase("UQR")) {
					
					stateAgentEmptyMonitoringCount = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_STATE_AGENT_EMPTY_MONITORING_COUNT, Integer.class,
							voyage.trim(), pol.trim(), polSeq.trim(), "IQD");

					if (stateAgentEmptyMonitoringCount > 0) {

						stateAgentEmptyMonitoringAmt = jdbcTemplate.queryForObject(VoyageCostingQueryUtil.GET_TOTAL_FOR_STATE_AGENT_EMPTY_MONITORING, 
								new Object[] { voyage, pol.trim(), polSeq.trim(), "IQD" }, Double.class);

					}

					EstimatesDtlBean stateAgentEmptyMonitoringobj = new EstimatesDtlBean();
					stateAgentEmptyMonitoringobj.setCostType("STATE AGENT EMPTY MONITORING");
					stateAgentEmptyMonitoringobj.setPort(pol.trim());
					stateAgentEmptyMonitoringobj.setAccountHeadCode("");
					stateAgentEmptyMonitoringobj.setCurrency("USD");
					stateAgentEmptyMonitoringobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
					stateAgentEmptyMonitoringobj.setExchangeRate(1);
					stateAgentEmptyMonitoringobj.setBcAmount(stateAgentEmptyMonitoringAmt);
					stateAgentEmptyMonitoringobj.setTcAmount(stateAgentEmptyMonitoringAmt);
					stateAgentEmptyMonitoringobj.setBcAmountApproved(stateAgentEmptyMonitoringAmt);
					stateAgentEmptyMonitoringobj.setOtherRemarks("STATE AGENT EMPTY MONITORING FOR - " + voyage);
					stateAgentEmptyMonitoringobj.setPolSeq(Integer.parseInt(polSeq.trim()));
					stateAgentEmptyMonitoringList.add(stateAgentEmptyMonitoringobj);

				} else {

					EstimatesDtlBean stateAgentEmptyMonitoringobj = new EstimatesDtlBean();
					stateAgentEmptyMonitoringobj.setCostType("STATE AGENT EMPTY MONITORING");
					stateAgentEmptyMonitoringobj.setPort(pol.trim());
					stateAgentEmptyMonitoringobj.setAccountHeadCode("");
					stateAgentEmptyMonitoringobj.setCurrency("USD");
					stateAgentEmptyMonitoringobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
					stateAgentEmptyMonitoringobj.setExchangeRate(1);
					stateAgentEmptyMonitoringobj.setBcAmount(stateAgentEmptyMonitoringAmt);
					stateAgentEmptyMonitoringobj.setTcAmount(stateAgentEmptyMonitoringAmt);
					stateAgentEmptyMonitoringobj.setBcAmountApproved(stateAgentEmptyMonitoringAmt);
					stateAgentEmptyMonitoringobj.setOtherRemarks("STATE AGENT EMPTY MONITORING FOR - " + voyage);
					stateAgentEmptyMonitoringobj.setPolSeq(Integer.parseInt(polSeq.trim()));
					stateAgentEmptyMonitoringList.add(stateAgentEmptyMonitoringobj);

				}

			}
			
			// END STATE AGENT EMPTY MONITORING
			
			
			// ADDED BY MOHAMED RIYAS FOR T/S COST FOR PRIVATE VENDOR (TALLY NEW Request - KEMBA - TT2500162)

			List<Map<String, Object>> flsPortRowstsCostPrivateVendor = jdbcTemplate
					.queryForList(EstimatesQueryUtil.GET_FLS_PORT_PAIR_TERMINAL, new Object[] { voyage });
			for (Map row : flsPortRowstsCostPrivateVendor) {
				String pol = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pol")));
				String polWSeq = String.valueOf(row.get("pol_with_seq"));
				String polSeq = CommonUtil.returnEmptyForNull(String.valueOf(row.get("port_sequence")));
				double tsCostPrivateVendorAmt = 0;
				int tsCostPrivateVendorCount = 0;
				
				int portSequence = Integer.parseInt(String.valueOf(polSeq.trim()));

				if (pol.trim().equalsIgnoreCase("KEMBA")) {

					tsCostPrivateVendorCount = jdbcTemplate.queryForObject(
							VoyageCostingQueryUtil.GET_TS_COST_FOR_PRIVATE_VENDOR_COUNT, Integer.class, voyage.trim(),pol.trim(), portSequence);

					if (tsCostPrivateVendorCount > 0) {

						tsCostPrivateVendorAmt = jdbcTemplate.queryForObject(
								VoyageCostingQueryUtil.GET_TOTAL_TS_COST_FOR_PRIVATE_VENDOR, new Object[] { voyage, pol.trim(), portSequence }, Double.class);

					}
					EstimatesDtlBean tsCostPrivateVendorobj = new EstimatesDtlBean();
					tsCostPrivateVendorobj.setCostType("T/S COST FOR PRIVATE VENDOR");
					tsCostPrivateVendorobj.setPort(pol.trim());
					tsCostPrivateVendorobj.setAccountHeadCode("");
					tsCostPrivateVendorobj.setCurrency("USD");
					tsCostPrivateVendorobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
					tsCostPrivateVendorobj.setExchangeRate(1);
					tsCostPrivateVendorobj.setBcAmount(tsCostPrivateVendorAmt);
					tsCostPrivateVendorobj.setTcAmount(tsCostPrivateVendorAmt);
					tsCostPrivateVendorobj.setBcAmountApproved(tsCostPrivateVendorAmt);
					tsCostPrivateVendorobj.setOtherRemarks("NET T/S COST FOR PRIVATE VENDOR FOR - " + voyage);
					tsCostPrivateVendorobj.setPolSeq(Integer.parseInt(polSeq.trim()));
					tsCostPrivateVendorList.add(tsCostPrivateVendorobj);
				} else {
					EstimatesDtlBean tsCostPrivateVendorobj = new EstimatesDtlBean();
					tsCostPrivateVendorobj.setCostType("T/S COST FOR PRIVATE VENDOR");
					tsCostPrivateVendorobj.setPort(pol.trim());
					tsCostPrivateVendorobj.setAccountHeadCode("");
					tsCostPrivateVendorobj.setCurrency("USD");
					tsCostPrivateVendorobj.setVoyageclose(convertNullString(String.valueOf(row.get("voyageclose"))));
					tsCostPrivateVendorobj.setExchangeRate(1);
					tsCostPrivateVendorobj.setBcAmount(tsCostPrivateVendorAmt);
					tsCostPrivateVendorobj.setTcAmount(tsCostPrivateVendorAmt);
					tsCostPrivateVendorobj.setBcAmountApproved(tsCostPrivateVendorAmt);
					tsCostPrivateVendorobj.setOtherRemarks("NET T/S COST FOR PRIVATE VENDOR FOR - " + voyage);
					tsCostPrivateVendorobj.setPolSeq(Integer.parseInt(polSeq.trim()));
					tsCostPrivateVendorList.add(tsCostPrivateVendorobj);
				}

			}

			// END T/S COST FOR PRIVATE VENDOR
			
			for(EstimatesDtlBean dtlBean : agencycrcCostList){
				CalcTariffBean bean = new CalcTariffBean();
				bean.setVesselName(vessel);
				bean.setVoyage(voyage);
				bean.setPort(dtlBean.getPort());
				bean.setCalcUsd(dtlBean.getBcAmount());
				bean.setVoyageclose(dtlBean.getVoyageclose());
				bean.setPortSeq(dtlBean.getPolSeq());
				bean.setChargeType("Agency Crc");
				bean.setPendingWPRClosed(isPendingWPRClosed);
				otherCost.add(bean);
			}
			
			for(EstimatesDtlBean dtlBean : termCostList){
				CalcTariffBean bean = new CalcTariffBean();
				bean.setVesselName(vessel);
				bean.setVoyage(voyage);
				bean.setPort(dtlBean.getPort());
				bean.setPortSeq(dtlBean.getPolSeq());
				bean.setCalcUsd(dtlBean.getBcAmount());
				bean.setVoyageclose(dtlBean.getVoyageclose());
				bean.setChargeType("Terminal Stevedore");
				bean.setPendingWPRClosed(isPendingWPRClosed);
				otherCost.add(bean);
			}
			
			for(EstimatesDtlBean dtlBean : IPACostList){
				CalcTariffBean bean = new CalcTariffBean();
				bean.setVesselName(vessel);
				bean.setVoyage(voyage);
				bean.setPort(dtlBean.getPort());
				bean.setPortSeq(dtlBean.getPolSeq());
				bean.setCalcUsd(dtlBean.getBcAmount());
				bean.setVoyageclose(dtlBean.getVoyageclose());
				bean.setChargeType("IPA STEVEDORING Cost");
				bean.setPendingWPRClosed(isPendingWPRClosed);
				otherCost.add(bean);
			}
			
			for(EstimatesDtlBean dtlBean : tallyCostList){
				CalcTariffBean bean = new CalcTariffBean();
				bean.setVesselName(vessel);
				bean.setVoyage(voyage);
				bean.setPort(dtlBean.getPort());
				bean.setPortSeq(dtlBean.getPolSeq());
				bean.setCalcUsd(dtlBean.getBcAmount());
				bean.setVoyageclose(dtlBean.getVoyageclose());
				bean.setChargeType("Tally");
				bean.setPendingWPRClosed(isPendingWPRClosed);
				otherCost.add(bean);
			}
			
			for(EstimatesDtlBean dtlBean : lashCostList){
				CalcTariffBean bean = new CalcTariffBean();
				bean.setVesselName(vessel);
				bean.setVoyage(voyage);
				bean.setPort(dtlBean.getPort());
				bean.setCalcUsd(dtlBean.getBcAmount());
				bean.setVoyageclose(dtlBean.getVoyageclose());
				bean.setPortSeq(dtlBean.getPolSeq());
				bean.setChargeType("Lashing");
				bean.setPendingWPRClosed(isPendingWPRClosed);
				otherCost.add(bean);
			}
			
			// ADDED BY SUNDAR FOR ITT CHARGES (ITT Charge - Lanka CICT/SAGT)
			
			for(EstimatesDtlBean dtlBean : ittChargeList){
				CalcTariffBean bean = new CalcTariffBean();
				bean.setVesselName(vessel);
				bean.setVoyage(voyage);
				bean.setPort(dtlBean.getPort());
				bean.setCalcUsd(dtlBean.getBcAmount());
				bean.setVoyageclose(dtlBean.getVoyageclose());
				bean.setPortSeq(dtlBean.getPolSeq());
				bean.setChargeType("ITT CHARGES");
				bean.setPendingWPRClosed(isPendingWPRClosed);
				otherCost.add(bean);
			}
			
			// END
			
			// ADDED BY SUNDAR FOR DARDANELLES (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)
			
			for(EstimatesDtlBean dtlBean : lashUnlashChargeList){
				CalcTariffBean bean = new CalcTariffBean();
				bean.setVesselName(vessel);
				bean.setVoyage(voyage);
				bean.setPort(dtlBean.getPort());
				bean.setCalcUsd(dtlBean.getBcAmount());
				bean.setVoyageclose(dtlBean.getVoyageclose());
				bean.setPortSeq(dtlBean.getPolSeq());
				bean.setChargeType("LASHING/UNLASHING");
				bean.setPendingWPRClosed(isPendingWPRClosed);
				otherCost.add(bean);
			}
			
			for(EstimatesDtlBean dtlBean : dardanellesChargeList){
				CalcTariffBean bean = new CalcTariffBean();
				bean.setVesselName(vessel);
				bean.setVoyage(voyage);
				bean.setPort(dtlBean.getPort());
				bean.setCalcUsd(dtlBean.getBcAmount());
				bean.setVoyageclose(dtlBean.getVoyageclose());
				bean.setPortSeq(dtlBean.getPolSeq());
				bean.setChargeType("DARDANELLES");
				bean.setPendingWPRClosed(isPendingWPRClosed);
				otherCost.add(bean);
			}
			
			// END
			
			// ADDED BY SUNDAR FOR PORT CHANGE CHARGE (Port tariff - THLCH _ PCC)

			for(EstimatesDtlBean dtlBean : portChangeChargeList){
				CalcTariffBean bean = new CalcTariffBean();
				bean.setVesselName(vessel);
				bean.setVoyage(voyage);
				bean.setPort(dtlBean.getPort());
				bean.setCalcUsd(dtlBean.getBcAmount());
				bean.setVoyageclose(dtlBean.getVoyageclose());
				bean.setPortSeq(dtlBean.getPolSeq());
				bean.setChargeType("PORT CHANGE CHARGE");
				bean.setPendingWPRClosed(isPendingWPRClosed);
				otherCost.add(bean);
			}
			
			
			// END
			
			// ADDED BY SUNDAR FOR EGSUZ PORT (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)

			for(EstimatesDtlBean dtlBean : suezCanalTransitChargesList){
				CalcTariffBean bean = new CalcTariffBean();
				bean.setVesselName(vessel);
				bean.setVoyage(voyage);
				bean.setPort(dtlBean.getPort());
				bean.setCalcUsd(dtlBean.getBcAmount());
				bean.setVoyageclose(dtlBean.getVoyageclose());
				bean.setPortSeq(dtlBean.getPolSeq());
				bean.setChargeType("SUEZ CANAL TRANSIT CHARGES");
				bean.setPendingWPRClosed(isPendingWPRClosed);
				otherCost.add(bean);
			}
			
			
			// END
			
			// ADDED BY SUNDAR FOR RESTOW & ITT COST (New Module _ Operation - Misc Cost Approve)
			
			for (EstimatesDtlBean dtlBean : reStowCostList) {
				CalcTariffBean bean = new CalcTariffBean();
				bean.setVesselName(vessel);
				bean.setVoyage(voyage);
				bean.setPort(dtlBean.getPort());
				bean.setCalcUsd(dtlBean.getBcAmount());
				bean.setVoyageclose(dtlBean.getVoyageclose());
				bean.setPortSeq(dtlBean.getPolSeq());
				bean.setChargeType("RE-STOW COST(Budgeted)");
				bean.setPendingWPRClosed(isPendingWPRClosed);
				otherCost.add(bean);
			}

			for (EstimatesDtlBean dtlBean : ittCostList) {
				CalcTariffBean bean = new CalcTariffBean();
				bean.setVesselName(vessel);
				bean.setVoyage(voyage);
				bean.setPort(dtlBean.getPort());
				bean.setCalcUsd(dtlBean.getBcAmount());
				bean.setVoyageclose(dtlBean.getVoyageclose());
				bean.setPortSeq(dtlBean.getPolSeq());
				bean.setChargeType("ITT COST(Budgeted)");
				bean.setPendingWPRClosed(isPendingWPRClosed);
				otherCost.add(bean);
			}
			
			// END
			
			// ADDED BY MOHAMED FOR Freight Tax , Agency Monitoring Fee, Re-Stow
			// Cost, Reefer Cost, Hazardous Surcharge Cost, Lashing Unlashing Cost, ITT Cost,
			// Other Cost & AQABA Cost (Individual Cost Approve _ Charges)

			for (EstimatesDtlBean dtlBean : freightTaxList) {
				CalcTariffBean bean = new CalcTariffBean();
				bean.setVesselName(vessel);
				bean.setVoyage(voyage);
				bean.setPort(dtlBean.getPort());
				bean.setCalcUsd(dtlBean.getBcAmount());
				bean.setVoyageclose(dtlBean.getVoyageclose());
				bean.setPortSeq(dtlBean.getPolSeq());
				bean.setChargeType("Freight Tax");
				bean.setPendingWPRClosed(isPendingWPRClosed);
				otherCost.add(bean);
			}

			for (EstimatesDtlBean dtlBean : AgencyMonitoringFeeList) {
				CalcTariffBean bean = new CalcTariffBean();
				bean.setVesselName(vessel);
				bean.setVoyage(voyage);
				bean.setPort(dtlBean.getPort());
				bean.setCalcUsd(dtlBean.getBcAmount());
				bean.setVoyageclose(dtlBean.getVoyageclose());
				bean.setPortSeq(dtlBean.getPolSeq());
				bean.setChargeType("Agency Monitoring Fee");
				bean.setPendingWPRClosed(isPendingWPRClosed);
				otherCost.add(bean);
			}
			for (EstimatesDtlBean dtlBean : miscportCostunList) {
				CalcTariffBean bean = new CalcTariffBean();
				bean.setVesselName(vessel);
				bean.setVoyage(voyage);
				bean.setPort(dtlBean.getPort());
				bean.setCalcUsd(dtlBean.getBcAmount());
				bean.setVoyageclose(dtlBean.getVoyageclose());
				bean.setPortSeq(dtlBean.getPolSeq());
				bean.setChargeType("Misc Port Cost");
				bean.setPendingWPRClosed(isPendingWPRClosed);
				otherCost.add(bean);
			}
			
			for (EstimatesDtlBean dtlBean : AQABAPortList) {
				CalcTariffBean bean = new CalcTariffBean();
				bean.setVesselName(vessel);
				bean.setVoyage(voyage);
				bean.setPort(dtlBean.getPort());
				bean.setCalcUsd(dtlBean.getBcAmount());
				bean.setVoyageclose(dtlBean.getVoyageclose());
				bean.setPortSeq(dtlBean.getPolSeq());
				bean.setChargeType("AQABA Cost");
				bean.setPendingWPRClosed(isPendingWPRClosed);
				otherCost.add(bean);
			}

			// END
			
			// ADDED BY SUNDAR FOR STATE AGENT EMPTY MONITORING (TARIFF UPDATE AT IRAQ PORT)
			
			for(EstimatesDtlBean dtlBean : stateAgentEmptyMonitoringList){
				CalcTariffBean bean = new CalcTariffBean();
				bean.setVesselName(vessel);
				bean.setVoyage(voyage);
				bean.setPort(dtlBean.getPort());
				bean.setCalcUsd(dtlBean.getBcAmount());
				bean.setVoyageclose(dtlBean.getVoyageclose());
				bean.setPortSeq(dtlBean.getPolSeq());
				bean.setChargeType("STATE AGENT EMPTY MONITORING");
				bean.setPendingWPRClosed(isPendingWPRClosed);
				otherCost.add(bean);
			}
			
			// END
			
			// ADDED BY MOHAMED RIYAS FOR T/S COST FOR PRIVATE VENDOR (TALLY NEW Request - KEMBA - TT2500162)

			for (EstimatesDtlBean dtlBean : tsCostPrivateVendorList) {
				CalcTariffBean bean = new CalcTariffBean();
				bean.setVesselName(vessel);
				bean.setVoyage(voyage);
				bean.setPort(dtlBean.getPort());
				bean.setCalcUsd(dtlBean.getBcAmount());
				bean.setVoyageclose(dtlBean.getVoyageclose());
				bean.setPortSeq(dtlBean.getPolSeq());
				bean.setChargeType("T/S COST FOR PRIVATE VENDOR");
				bean.setPendingWPRClosed(isPendingWPRClosed);
				otherCost.add(bean);
			}

			// END T/S COST FOR PRIVATE VENDOR
			
			Collections.sort(otherCost, new Comparator() {

		        @Override
				public int compare(Object o1, Object o2) {

		            String x1 = ((CalcTariffBean) o1).getChargeType();
		            String x2 = ((CalcTariffBean) o2).getChargeType();
		            int sComp = x1.compareTo(x2);

		            if (sComp != 0) {
		               return sComp;
		            } 

		            Integer x11 = ((CalcTariffBean) o1).getPortSeq();
		            Integer x12 = ((CalcTariffBean) o2).getPortSeq();
		            return x11.compareTo(x12);
		    }});
			auditLogDao.auditLogForInsertList(new Object(), "F3642", "", "LIST");
		}catch(Exception e){
			e.printStackTrace();
		}
		return otherCost;
	}

	
	@Override
	public PortTariffDetailsResultBean saveEstimateOtherCost(CalcTariffBean code) {
		
		PortTariffDetailsResultBean resultbean=new PortTariffDetailsResultBean();
		try{
			SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
			String sCurrentdate = sdf.format(new Date());
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String estimateCode ="";
			String narration="NET "+code.getChargeType()+" FOR - "+code.getVoyage();
			
//			code.setPortSequence(String.valueOf(code.getPortSeq()));
			int count = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_EMIRATES_DETAIL_OTHERS+" and status='A' "
					+ "  limit 1",new Object[]{code.getPortSequence(),code.getVoyage(),code.getChargeType()}, Integer.class);
			if(count>0){
				resultbean.setMessage("ESTIMATE already approved for voyage");
				resultbean.setSuccess(false);
			}else{
				 count = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_EMIRATES_THC ,new Object[]{code.getVoyage()}, Integer.class);
					if(count>0){
						
						 count = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.CHECK_DATA_OTHERS
									+ "  limit 1",new Object[]{code.getVoyage(),code.getChargeType(),code.getPortSequence(),code.getPort()}, Integer.class);
						 if(count>0){
							 count = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.CHECK_DATA_JV_NULL_OTHERS
										+ "  limit 1",new Object[]{code.getVoyage(),code.getChargeType(),code.getPortSequence(),code.getPort()}, Integer.class);
							 System.out.println("Estimate jv number null: "+count);
								if(count>0){
									System.out.println("Estimate jv number null");
									estimateCode = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VOYAGE_EST_ID,new Object[]{code.getVoyage()}, String.class);
									 jdbcTemplate.update(PortTariffDetailsQueryUtil.UPDATE_ESTIMATE_OTHERS, new Object[] {code.getCalcUsd(),code.getCalcUsd(),code.getCalcUsd()
											 , code.getVoyage(),Integer.parseInt(code.getPortSequence()),code.getPort(),code.getChargeType() });
									 resultbean.setMessage("ESTIMATE saved successfully");
									 resultbean.setSuccess(true);
								}else{
									resultbean.setMessage("ESTIMATE already approved for voyage");
									resultbean.setSuccess(false);
									return resultbean;
								}
						 }else{
							 estimateCode = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VOYAGE_EST_ID,new Object[]{code.getVoyage()}, String.class);
							 int slNo = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_SL_NO_ESTIMATES,new Object[]{estimateCode}, Integer.class);
							 
							 jdbcTemplate.update(PortTariffDetailsQueryUtil.INSERT_EMIRATES_DETAIL_OTHERS, new Object[] { estimateCode, code.getChargeType(), code.getCalcUsd(), code.getCalcUsd(), code.getCalcUsd(), narration, slNo+1, code.getPort(), code.getVoyage(),
										Integer.parseInt(code.getPortSequence()) });
						 }
						 resultbean.setMessage("ESTIMATE saved successfully");
							resultbean.setSuccess(true);
					}else{
						UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
						String userId = userDetails.getUserId();
						
						estimateCode = jdbcTemplate.queryForObject(EstimatesQueryUtil.estimateCodeCreationQuery, String.class);
						
						Estimates expectedDay = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VESSEL_OPTR, new BeanPropertyRowMapper<>(Estimates.class),
								code.getVoyage());
						
						String company = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_COMPANY, String.class, code.getVoyage());

						Estimates estimatesObj = new Estimates();
						estimatesObj.setEntryDate(sCurrentdate);

						estimatesObj.setJvDate(estimatesObj.getEntryDate());
						estimatesObj.setSectorCode(expectedDay.getSectorCode());
						estimatesObj.setSectorName(expectedDay.getSectorName());
						estimatesObj.setExpectedRvDays(expectedDay.getExpectedRvDays());
						estimatesObj.setActivity(expectedDay.getActivity());
						estimatesObj.setVesselOperator(expectedDay.getVesselOperator());
						estimatesObj.setCompanyLocation(expectedDay.getCompanyLocation());
						estimatesObj.setVesselOpeatorAcctCode(expectedDay.getVesselOpeatorAcctCode());
						estimatesObj.setVesselOwner(expectedDay.getVesselOwner());
						
						jdbcTemplate.update(PortTariffDetailsQueryUtil.INSERT_EMIRATES_DATA_THC, new Object[] {  estimateCode, code.getVesselName(), code.getVoyage(),
								estimatesObj.getSectorCode(), String.valueOf(estimatesObj.getExpectedRvDays()), String.valueOf(estimatesObj.getActualRvDays()), "USD",
								"Estimate for the voyage - " + estimatesObj.getVoyageId(), userId, company, "P", code.getPort(), 1  });
						
						jdbcTemplate.update(PortTariffDetailsQueryUtil.INSERT_EMIRATES_DETAIL_OTHERS, new Object[] { estimateCode,code.getChargeType(), code.getCalcUsd(), code.getCalcUsd(), code.getCalcUsd(), narration, 1, code.getPort(), code.getVoyage(),
								Integer.parseInt(code.getPortSequence()) });
						resultbean.setMessage("ESTIMATE saved successfully");
						resultbean.setSuccess(true);
					}				
					System.out.println("Estimates Code: "+estimateCode );
					
					Estimates expectedDay = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VESSEL_OPTR, new BeanPropertyRowMapper<>(
							Estimates.class), code.getVoyage());
					System.out.println("vessel opr acct: "+expectedDay.getVesselOpeatorAcctCode());
					
					jdbcTemplate.execute(" set datestyle to DMY");
					
					Estimates	objEstimatesBean = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_ESTIMATES_HDR_ON_EDIT, new Object[] { estimateCode },
							new BeanPropertyRowMapper<>(Estimates.class));
					
					objEstimatesBean.setEntryDate(sCurrentdate);
					
					objEstimatesBean.setJvDate(code.getJvCreatedDate());
					objEstimatesBean.setSectorCode(expectedDay.getSectorCode());
					objEstimatesBean.setSectorName(expectedDay.getSectorName());
					objEstimatesBean.setExpectedRvDays(expectedDay.getExpectedRvDays());
					objEstimatesBean.setActivity(expectedDay.getActivity());
					objEstimatesBean.setVesselOperator(expectedDay.getVesselOperator());
					objEstimatesBean.setCompanyLocation(expectedDay.getCompanyLocation());
					objEstimatesBean.setVesselOpeatorAcctCode(expectedDay.getVesselOpeatorAcctCode());
					objEstimatesBean.setVesselOwner(expectedDay.getVesselOwner());
//					objEstimatesBean.setJvCreatedDate(code.getJvCreatedDate());
					
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_ESTIMATES_DTL_OTHERS, new Object[] { estimateCode,code.getChargeType(),code.getVoyage(),code.getPort(),Integer.parseInt(code.getPortSequence())  });
					List<EstimatesDtlBean> portCostList = new ArrayList<>();
					for (Map row : rows) {
						EstimatesDtlBean	objEstimatesDtlBean = new EstimatesDtlBean();
						String costType = (String) row.get("costType");
						BigDecimal bcAmt = (BigDecimal) row.get("bcAmount");
						String estPol=(String) row.get("port");							
						
						objEstimatesDtlBean.setSlNo(Integer.parseInt(row.get("slNo").toString()));	
				
						objEstimatesDtlBean.setCostType(costType);
						objEstimatesDtlBean.setAccountHeadCode((String) row.get("accountHeadCode"));
						objEstimatesDtlBean.setCrAccountHeadCode((String) row.get("crAccountHeadCode"));
						objEstimatesDtlBean.setCurrency("USD");
						objEstimatesDtlBean.setExchangeRate(1);
						objEstimatesDtlBean.setBcAmount(bcAmt.doubleValue());
						objEstimatesDtlBean.setTcAmount(bcAmt.doubleValue());
						objEstimatesDtlBean.setOtherRemarks((String) row.get("otherRemarks"));
						objEstimatesDtlBean.setPort(estPol);
						portCostList.add(objEstimatesDtlBean);
					}
					//objEstimatesBean.setPortcostcheckap(true);
					objEstimatesBean.setThcCostList(portCostList);
					estimatesDAO.approveEstimates(objEstimatesBean,"THC Tariff"); 
					jdbcTemplate.update(PortTariffDetailsQueryUtil.UPDATE_ESTIMATES_HDR_STATUS, new Object[] { estimateCode });
			}

			
			
		}catch(Exception e){
			e.printStackTrace();
			resultbean.setMessage("Unable to save ESTIMATE "+e.getMessage());
			resultbean.setSuccess(false);
		}
		return resultbean;
	}
	
	
	
	@Override
	public PortTariffDetailsResultBean checkShiftBooking(CalcTariffBean tariffcode, String approveFrom) throws CustomException {
		PortTariffDetailsResultBean estimateResultBean = new PortTariffDetailsResultBean();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		Boolean shiftBookingDone = false;
		try{
			shiftBookingDone = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.CHECK_SHIFT_BOOKING_DONE, new Object[] { tariffcode.getVoyage(),tariffcode.getVoyage(),tariffcode.getVoyage(),tariffcode.getVoyage(),tariffcode.getVoyage()}, Boolean.class);

			estimateResultBean.setSuccess(shiftBookingDone);
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return estimateResultBean;
	}
	

}