package com.feedertech.Schedulers;

import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.stereotype.Component;

@Component("portCosting")
@Configurable
public class CurrentDataPortTariff implements PortTariffDetailsQuery {/*
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	
	
	private static String scheduleId;
	@Value("${scheduler.CurrentData.PortTariff}")
	public void setScheduleId(String val) {
		CurrentDataPortTariff.scheduleId = val;
	}
	
    public static final String DEFAULT_ENCODING = "UTF-8"; 
    static BASE64Encoder enc = new BASE64Encoder();
    static BASE64Decoder dec = new BASE64Decoder();
    
    String schedularSeqId = null;


	private static CurrentDataPortTariff objCurrentDataPortTariff = new CurrentDataPortTariff();
	private Connection connection = null;

	public void runScheduleJob() throws Exception {
		try {
			//objCurrentDataPortTariff.GetConnection();
			// objCurrentDataPortTariff.doProcessCreated();
			// objCurrentDataPortTariff.GetConnection();
			// objCurrentDataPortTariff.doProcessModiFied();
			// objCurrentDataPortTariff.doProcess();
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	private void doProcessCreated() throws Exception {
		ResultSet rs = null;

		try {

			objCurrentDataPortTariff.GetConnection();
			PreparedStatement pst1 = connection
					.prepareStatement(getPortCostingVoyagesDate);
			rs = pst1.executeQuery();
			while (rs.next()) {
				PortTariffDetailsBean parmchk = new PortTariffDetailsBean();
				parmchk.setVesselCode(rs.getString(1));
				parmchk.setVoyageCode(rs.getString(2));

				System.out.println("parmchk.setVesselCode()"
						+ parmchk.getVesselCode() + "parmchk.getPortCode()"
						+ parmchk.getPortCode());

				objCurrentDataPortTariff.getPortDetails(parmchk);

			}
			pst1.close();
			rs.close();
			connection.close();

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	private void doProcess() throws Exception {
		ResultSet rs = null;
		String schedularSeqId = null;
		SchedularSummary schedularSummary = new SchedularSummary();
		PreparedStatement psl2 = null;

		try {
			objCurrentDataPortTariff.GetConnection();
			
			 String ip ;
			 try(final DatagramSocket socket = new DatagramSocket()){
				  socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				  ip = socket.getLocalAddress().getHostAddress();
				}
			
			ResultSet rsSeqmanual = null;
			

			PreparedStatement pslSeqmanual = connection.prepareStatement(SchedulerQueryUtil.Get_manualSequence);
			pslSeqmanual.setString(1, scheduleId);
			rsSeqmanual = pslSeqmanual.executeQuery();
			while (rsSeqmanual.next()) {
				schedularSeqId = rsSeqmanual.getString("scheduler_id");
				if (schedularSeqId.contains("SC")) {
					schedularSeqId = null;
				}
			}
			ResultSet rsSeq = null;
			if (schedularSeqId == null) {

				PreparedStatement pslSeq = connection.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
				rsSeq = pslSeq.executeQuery();
				while (rsSeq.next()) {
					schedularSeqId = rsSeq.getString("scheduler_id");
				}
			}

			PreparedStatement psl=connection.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "PortCosting scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			System.out.println("success in sideeee");
			
			
			
			PreparedStatement pst1 = connection
					.prepareStatement(getPortCostingVoyagesDate60);
			rs = pst1.executeQuery();
			while (rs.next()) {
				PortTariffDetailsBean parmchk = new PortTariffDetailsBean();
				parmchk.setVesselCode(rs.getString(1));
				parmchk.setVoyageCode(rs.getString(2));
				
				 * parmchk.setPortCode(rs.getString(3).trim());
				 * parmchk.setPortseq(rs.getString(4).trim());
				 
				objCurrentDataPortTariff.getPortDetails(parmchk);

			}
		
			
			
 
			psl=connection.prepareStatement(SchedulerQueryUtil.log_update);
				psl.setString(1, scheduleId);
				psl.setString(2, "PortCosting scheduler end");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();
				System.out.println("success in outside");
				
				psl=connection.prepareStatement(SchedulerQueryUtil.manual_update_test);
				psl.setString(1, scheduleId);
				psl.execute();
			
				psl.close();
				rs.close();
				

		//		psl2=connection.prepareStatement(SchedulerQueryUtil.Update_ERROR_Log);
				psl2.setString(1, "Success");
				psl2.setString(2, scheduleId);
				psl2.setString(3, schedularSeqId);
 				psl2.execute();
				
		} catch (Exception e) {
			e.printStackTrace();
		//	psl2=connection.prepareStatement(SchedulerQueryUtil.Update_ERROR_Log);
			psl2.setString(1, e.toString());
			psl2.setString(2, scheduleId);
			psl2.setString(3, schedularSeqId);
			psl2.execute();
			throw e;
		}
		
		psl2.close();
		connection.close();

	}

	private void doProcessModiFied() throws Exception {
		ResultSet rs = null;

		try {
			objCurrentDataPortTariff.GetConnection();
			PreparedStatement pst1 = connection
					.prepareStatement(getPortCostingVoyagesModifiedDate);
			rs = pst1.executeQuery();
			while (rs.next()) {
				PortTariffDetailsBean parmchk = new PortTariffDetailsBean();
				parmchk.setVesselCode(rs.getString(1));
				parmchk.setVoyageCode(rs.getString(2));

				objCurrentDataPortTariff.getPortDetails(parmchk);

			}
			pst1.close();
			rs.close();
			connection.close();
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

	}

	public void addTariffNew(PortTariffDetailsBean tariff) throws Exception {
		ResultSet rs = null;
		ResultSet rs1 = null;

		try {
			// connection.setAutoCommit(false);
			PreparedStatement pst = connection
					.prepareStatement(insertTariffHdr);
			String code = tariffCodeCreation();
			pst.setString(1, code);
			pst.setString(2, tariff.getPortCode());
			pst.setString(3, tariff.getVesselCode());
			pst.setString(4, tariff.getVoyageCode());
			pst.setString(5, tariff.getPortseq());

			pst.setDouble(6, tariff.getExchangeRate());
			pst.setDouble(7, tariff.getTotalAmount());
			pst.setDouble(8, tariff.getTotalAmountUSD());

			pst.setString(9, tariff.getArrivalDate());
			pst.setString(10, tariff.getDepartureDate());
			pst.setString(11, tariff.getBerthedDate());

			pst.setDouble(12, tariff.getGRT());
			pst.setDouble(13, tariff.getNRT());
			pst.setString(14, tariff.getLOA());

			pst.setDouble(15, tariff.getNOMOVES());
			pst.setDouble(16, tariff.getHATCHCOVER());
			if (tariff.getTugBerthNo().contains(".")) {
				String[] a = tariff.getTugBerthNo().split(".");
				if (a != null && a.length > 0) {
					tariff.setTugBerthNo(a[0]);
				}

			}

			if (tariff.getTugUnberthNo().contains(".")) {
				String[] a = tariff.getTugUnberthNo().split(".");

				if (a != null && a.length > 0) {
					tariff.setTugUnberthNo(a[0]);
				}
			}

			pst.setDouble(17, Double.parseDouble(tariff.getTugBerthNo()));
			pst.setDouble(18, Double.parseDouble(tariff.getTugUnberthNo()));

			pst.setString(19, tariff.getTugHrsBerth());
			pst.setString(20, tariff.getTugHrsUnberth());

			pst.setDouble(21, tariff.getLOADTONS());
			pst.setDouble(22, tariff.getDISTONS());

			pst.setDouble(23, tariff.getGEARBOX());
			pst.setString(24, tariff.getNOHRS() + "");
			pst.setString(25, "M001");

			int affectedRows = pst.executeUpdate();
			System.out.println(affectedRows + " row(s) affected !!");
			pst.close();
			// connection.commit();

		} catch (Exception sqle) {
			// connection.rollback();
			sqle.printStackTrace();
			throw sqle;
		}
	}

	public List<PortTariffDetailsBean> getPortDetails(PortTariffDetailsBean bean) {
		List<PortTariffDetailsBean> lPortTariffDetailsBean = new ArrayList<>();
		String vesselCode = bean.getVesselCode();
		String voyageCode = bean.getVoyageCode();

		try {
			objCurrentDataPortTariff.GetConnection();
			PreparedStatement pst1 = connection
					.prepareStatement(GET_PORTDETAILS);
			pst1.setString(1, vesselCode);
			pst1.setString(2, voyageCode);
			System.out.println(vesselCode + "--" + voyageCode);
			ResultSet rowdetails = pst1.executeQuery();
			while (rowdetails.next()) {

				int i = 0;
				bean.setVesselCode(vesselCode);
				bean.setVoyageCode(voyageCode);
				bean.setPortCode(String.valueOf(rowdetails
						.getString("from_port_id")));
				bean.setPortseq(String.valueOf(rowdetails
						.getString("port_sequence")));
				bean.setSector(String.valueOf(rowdetails.getString("sector_id")));

				PortTariffDetailsBean lbean = new PortTariffDetailsBean();

				String portCode = bean.getPortCode();
				String portseq = bean.getPortseq();
				lbean.setVesselCode(bean.getVesselCode());
				lbean.setVoyageCode(bean.getVoyageCode());
				lbean.setPortCode(bean.getPortCode());
				lbean.setPortseq(bean.getPortseq());
				lbean.setSector(bean.getSector());

				System.out.println(portCode + "--" + portseq);

				PreparedStatement rows1 = connection
						.prepareStatement(GET_VESSELIMP);
				rows1.setString(1, vesselCode);

				ResultSet rowrs = rows1.executeQuery();
				while (rowrs.next()) {

					lbean.setGRT(Double.parseDouble(CommonUtil
							.convertNullString(String.valueOf(rowrs
									.getString("GRT")))));
					lbean.setNRT(Double.parseDouble(CommonUtil
							.convertNullString(String.valueOf(rowrs
									.getString("NRT")))));
					lbean.setLOA(CommonUtil.convertNullString(String
							.valueOf(rowrs.getString("LOA"))));
					lbean.setRegtonnage(CommonUtil.convertNullString(String
							.valueOf(rowrs.getString("REG_TON"))));

				}
				rowrs.close();
				rows1.close();
				String prevPort = "";
				String nextPort = "";

				PreparedStatement pervrow = connection
						.prepareStatement(CHECKING_PERVIOUS_NEXT_PORT);
				pervrow.setString(1, bean.getVoyageCode());
				pervrow.setString(2,
						String.valueOf(Integer.parseInt(bean.getPortseq()) - 1));

				ResultSet prev = pervrow.executeQuery();
				while (prev.next()) {

					prevPort = String.valueOf(prev.getString("to_PORT"));
				}
				prev.close();
				pervrow.close();

				PreparedStatement nextrow = connection
						.prepareStatement(CHECKING_PERVIOUS_NEXT_PORT);
				nextrow.setString(1, bean.getVoyageCode());
				nextrow.setString(2, ""
						+ (Integer.parseInt(bean.getPortseq()) + 1));

				ResultSet next = nextrow.executeQuery();
				while (next.next()) {

					nextPort = String.valueOf(next.getString("to_PORT"));
				}
				next.close();
				nextrow.close();
				if (!bean.getPortCode().equals("AEJE1")
						&& !bean.getPortCode().equals("AEJE2")
						&& !bean.getPortCode().equals("AEJE3")) {

					PreparedStatement rows2 = connection
							.prepareStatement(GET_VESSELREPORT);
					rows2.setString(1, voyageCode);
					rows2.setString(2, "" + Integer.parseInt(bean.getPortseq()));

					ResultSet row = rows2.executeQuery();
					while (row.next()) {

						System.out
								.println("TUG_BERTHING_HRS-->"
										+ String.valueOf(
												row.getString("TUG_BERTHING_HRS"))
												.replace(":", ".")
												.replace("null", "0"));
						String tughr = CommonUtil
								.isNumeric(CommonUtil.convertNullString(String
										.valueOf(
												row.getString("TUG_BERTHING_HRS"))
										.replace(":", ".").replace("null", "0"))) ? "1"
								: CommonUtil
										.convertNullString(String
												.valueOf(
														row.getString("TUG_BERTHING_HRS"))
												.replace(":", ".")
												.replace("null", "0"));
						String untughr = CommonUtil.isNumeric(CommonUtil.convertNullString(String
										.valueOf(
												row.getString("TUG_UNBERTHING_HRS"))
										.replace(":", ".").replace("null", "0"))) ? "1"
								: CommonUtil
										.convertNullString(String
												.valueOf(
														row.getString("TUG_UNBERTHING_HRS"))
												.replace(":", ".")
												.replace("null", "0"));

						tughr = String
								.valueOf(row.getString("TUG_BERTHING_HRS"))
								.replace(":", ".").replace("null", "0");
						untughr = String
								.valueOf(row.getString("TUG_UNBERTHING_HRS"))
								.replace(":", ".").replace("null", "0");
						lbean.setArrivalDate(CommonUtil
								.convertNullString(String.valueOf(row
										.getString("arrived_harbour"))));
						lbean.setBerthedDate(CommonUtil
								.convertNullString(String.valueOf(row
										.getString("berthed_date"))));
						lbean.setDepartureDate(CommonUtil
								.convertNullString(String.valueOf(row
										.getString("vessel_sailed"))));
						lbean.setHATCHCOVER(Double.parseDouble(CommonUtil
								.convertNullString(String.valueOf(row
										.getString("hatch_cover_moves")))));
						lbean.setNOMOVES(Double.parseDouble(CommonUtil
								.convertNullString(String.valueOf(row
										.getString("TOTAL_MOVES")))));
						String totaltug = "";
						String totaluntug = "";
					 
						totaltug = String.valueOf(Double.parseDouble(CommonUtil
								.convertNullString(String.valueOf(row
										.getString("no_of_tugs")))));
					 
						totaluntug = String
								.valueOf(Double.parseDouble(CommonUtil.convertNullString(String
										.valueOf(row
												.getString("Tugs_For_Sailing")))));
						*//**
						 * Math.round(Math.ceil(Double .parseDouble(untughr))));
						 *//*
						// }
						lbean.setBerthNo(String.valueOf(row.getString("berth_no")));
						lbean.setTugBerthNo(totaltug);
						lbean.setTugUnberthNo(totaluntug);
						lbean.setTugHrsBerth(CommonUtil
								.convertNullString(String.valueOf(row
										.getString("TUG_BERTHING_HRS"))));
						lbean.setTugHrsUnberth(CommonUtil
								.convertNullString(String.valueOf(row
										.getString("TUG_UNBERTHING_HRS"))));
						lbean.setNODAY(Double.parseDouble(CommonUtil
								.convertNullString(String.valueOf(row
										.getString("TOT_HOURS_HRS")))));
						lbean.setNOHRS(Double.parseDouble(CommonUtil
								.convertNullString(String.valueOf(row
										.getString("TOT_HOURS_HRS")))));
						lbean.setGEARBOX(Double.parseDouble(CommonUtil
								.convertNullString(String.valueOf(row
										.getString("GEAR_BOX")))));
						lbean.setOTHRS(Double.parseDouble(CommonUtil
								.convertNullString(String.valueOf(row
										.getString("TOT_HOURS")))));
						lbean.setTUGHRS(Double.parseDouble(totaltug)
								+ Double.parseDouble(totaluntug));
						lbean.setTotalDaysFromArrival(CommonUtil
								.convertNullString(String.valueOf(row
										.getString("totaldaysfromarrival"))));
						lbean.setTUGINHRS(Double.parseDouble(totaltug));
						lbean.setTUGOUTHRS(Double.parseDouble(totaluntug));

						i++;
					}
					row.close();
					rows2.close();
				} else if (!prevPort.equals("AEJE1") && !prevPort.equals("AEJE2")
						&& !prevPort.equals("AEJE3")) {
					String portseqence = "";
					String ports = "";

					PreparedStatement jabrows = connection
							.prepareStatement(GET_JABALI_PORTDETAILS);
					jabrows.setString(1, vesselCode);
					jabrows.setString(2, voyageCode);
					jabrows.setInt(3, Integer.parseInt(bean.getPortseq()));

					ResultSet jabrowdetails = jabrows.executeQuery();
					while (jabrowdetails.next()) {

						ports = String
								.valueOf(jabrowdetails.getString("ports"));
						portseqence = String.valueOf(jabrowdetails
								.getString("portseq"));

					}
					jabrowdetails.close();
					jabrows.close();

					System.out.println(ports);
					System.out.println(portseqence);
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
					double tugunhr = 0;
					double gearbox = 0;
					String departureDate = "";
					double tugBerthNo = 0.0;
					double tugunBerthNo = 0.0;

					for (int a = 0; a < allports.length; a++) {

						if (!allports[a].equals(bean.getPortCode())
								&& (allportseq[a].equals(String.valueOf(Integer
										.parseInt(bean.getPortseq()) + 1)) || allportseq[a]
										.equals(String.valueOf(Integer
												.parseInt(bean.getPortseq()) + 2)))) {

							PreparedStatement rows2 = connection
									.prepareStatement(GET_VESSELREPORT);

							rows2.setString(1, voyageCode);
							rows2.setString(2,
									"" + Integer.parseInt(allportseq[a]));
							ResultSet row = null;
							row = rows2.executeQuery();
							System.out.println(hatchcover);
							while (row.next()) {

								lbean.setDepartureDate(CommonUtil
										.convertNullString(String.valueOf(row
												.getString("vessel_sailed"))));
								hatchcover = hatchcover
										+ Double.parseDouble(CommonUtil.convertNullString(String.valueOf(row
												.getString("hatch_cover_moves"))));

								tughr = tughr
										+ Double.parseDouble(CommonUtil.convertNullString(String.valueOf(row
												.getString("no_of_tugs"))));
								tugBerthNo = tugBerthNo
										+ Double.parseDouble(CommonUtil.convertNullString(String.valueOf(row
												.getString("no_of_tugs"))));

								tugunhr = tugunhr
										+ Double.parseDouble(CommonUtil.convertNullString(String.valueOf(row
												.getString("Tugs_For_Sailing"))));
								tugunBerthNo = tugunBerthNo
										+ Double.parseDouble(CommonUtil.convertNullString(String.valueOf(row
												.getString("Tugs_For_Sailing"))));

								gearbox = gearbox
										+ Double.parseDouble(CommonUtil.convertNullString(String
												.valueOf(row
														.getString("GEAR_BOX"))));
								departureDate = CommonUtil
										.convertNullString(String.valueOf(row
												.getString("vessel_sailed")));

								lbean.setNOMOVES(Double.parseDouble(CommonUtil
										.convertNullString(String.valueOf(row
												.getString("TOTAL_MOVES")))));
								lbean.setTugHrsBerth(CommonUtil.convertNullString(String
										.valueOf(row
												.getString("TUG_BERTHING_HRS"))));
								lbean.setTugHrsUnberth(CommonUtil.convertNullString(String.valueOf(row
										.getString("TUG_UNBERTHING_HRS"))));
								lbean.setNODAY(Double.parseDouble(CommonUtil
										.convertNullString(String.valueOf(row
												.getString("TOT_HOURS_HRS")))));
								lbean.setNOHRS(Double.parseDouble(CommonUtil
										.convertNullString(String.valueOf(row
												.getString("TOT_HOURS")))));
								lbean.setOTHRS(Double.parseDouble(CommonUtil
										.convertNullString(String.valueOf(row
												.getString("TOT_HOURS")))));

								lbean.setTotalDaysFromArrival(CommonUtil.convertNullString(String.valueOf(row
										.getString("totaldaysfromarrival"))));
								lbean.setBerthNo(String.valueOf(row.getString("berth_no")));
								i++;

							}
							System.out.println(hatchcover);
							row.close();
							rows2.close();

						} else if (allports[a].equals(bean.getPortCode())
								&& allportseq[a].equals(bean.getPortseq())) {

							PreparedStatement rows2 = connection
									.prepareStatement(GET_VESSELREPORT);

							rows2.setString(1, voyageCode);
							rows2.setString(2,
									"" + Integer.parseInt(bean.getPortseq()));
							ResultSet row = null;
							row = rows2.executeQuery();
							while (row.next()) {
								lbean.setBerthNo(String.valueOf(row.getString("berth_no")));
								lbean.setArrivalDate(CommonUtil
										.convertNullString(String.valueOf(row
												.getString("arrived_harbour"))));
								lbean.setBerthedDate(CommonUtil
										.convertNullString(String.valueOf(row
												.getString("berthed_date"))));
								lbean.setDepartureDate(CommonUtil
										.convertNullString(String.valueOf(row
												.getString("vessel_sailed"))));
								departureDate = CommonUtil
										.convertNullString(String.valueOf(row
												.getString("vessel_sailed")));
								hatchcover = hatchcover
										+ Double.parseDouble(CommonUtil.convertNullString(String.valueOf(row
												.getString("hatch_cover_moves"))));
								// tughr = tughr +
								// Double.parseDouble(convertNullString(String.valueOf(row.get("no_of_tugs"))))
								// ;
								gearbox = gearbox
										+ Double.parseDouble(CommonUtil.convertNullString(String
												.valueOf(row
														.getString("GEAR_BOX"))));

								tughr = tughr
										+ Double.parseDouble(CommonUtil.convertNullString(String.valueOf(row
												.getString("no_of_tugs"))));
								tugBerthNo = tugBerthNo
										+ Double.parseDouble(CommonUtil.convertNullString(String.valueOf(row
												.getString("no_of_tugs"))));

								tugunhr = tugunhr
										+ Double.parseDouble(CommonUtil.convertNullString(String.valueOf(row
												.getString("Tugs_For_Sailing"))));
								tugunBerthNo = tugunBerthNo
										+ Double.parseDouble(CommonUtil.convertNullString(String.valueOf(row
												.getString("Tugs_For_Sailing"))));

								lbean.setNOMOVES(Double.parseDouble(CommonUtil
										.convertNullString(String.valueOf(row
												.getString("TOTAL_MOVES")))));

								lbean.setTugHrsBerth(CommonUtil.convertNullString(String
										.valueOf(row
												.getString("TUG_BERTHING_HRS"))));
								lbean.setTugHrsUnberth(CommonUtil.convertNullString(String.valueOf(row
										.getString("TUG_UNBERTHING_HRS"))));
								lbean.setNODAY(Double.parseDouble(CommonUtil
										.convertNullString(String.valueOf(row
												.getString("TOT_HOURS_HRS")))));

								lbean.setOTHRS(Double.parseDouble(CommonUtil
										.convertNullString(String.valueOf(row
												.getString("TOT_HOURS")))));

								lbean.setTotalDaysFromArrival(CommonUtil.convertNullString(String.valueOf(row
										.getString("totaldaysfromarrival"))));
								i++;

							}
							System.out.println(hatchcover);
							row.close();
							rows2.close();
						}

					}

					System.out.println(hatchcover);
					lbean.setDepartureDate(departureDate);
					lbean.setHATCHCOVER(hatchcover);
					lbean.setGEARBOX(gearbox);
					lbean.setTUGHRS(tughr + tugunhr);
					lbean.setTugBerthNo(String.valueOf(tugBerthNo));
					lbean.setTugUnberthNo(String.valueOf(tugunBerthNo));
					PreparedStatement rows2 = connection
							.prepareStatement(JABALI_TIME);

					rows2.setString(1, lbean.getDepartureDate());
					rows2.setString(2, lbean.getBerthedDate());
					rows2.setString(3, lbean.getDepartureDate());
					rows2.setString(4, lbean.getArrivalDate());

					ResultSet row = rows2.executeQuery();
					while (row.next()) {

						lbean.setNOHRS(Double.parseDouble(CommonUtil
								.convertNullString(String.valueOf(row
										.getString("TOT_HOURS")))));
						lbean.setOTHRS(Double.parseDouble(CommonUtil
								.convertNullString(String.valueOf(row
										.getString("TOT_HOURS")))));
						lbean.setNODAY(Double.parseDouble(CommonUtil
								.convertNullString(String.valueOf(row
										.getString("TOT_HOURS_HRS")))));

					}
					row.close();
					rows2.close();

				}

				lbean.setCurrency("USD");
				PreparedStatement rows3 = connection
						.prepareStatement(GET_CURRENCY);

				rows3.setString(1, portCode.trim());

				ResultSet row = rows3.executeQuery();
				while (row.next()) {

					lbean.setCurrency(CommonUtil.convertNullString(String
							.valueOf(row.getString("currency"))));
				}
				row.close();
				rows3.close();

				lbean.setExchangeRate(1.0);
				PreparedStatement rows4 = connection
						.prepareStatement(GET_EXCHANGE_RATE);

				rows4.setString(1, lbean.getCurrency());

				ResultSet rowex = rows4.executeQuery();
				while (rowex.next()) {

					lbean.setExchangeRate(Double.parseDouble(CommonUtil
							.convertNullString(String.valueOf(rowex
									.getString("VALUE")))));
				}

				rowex.close();
				rows4.close();

				PreparedStatement rows5 = connection
						.prepareStatement(INDIAN_PORT);

				rows5.setString(1, portCode.trim());

				ResultSet rows5Rs = rows5.executeQuery();
				while (rows5Rs.next()) {

					lbean.setServicecount(Integer.parseInt(String
							.valueOf(rows5Rs.getString("count")) == null
							|| String.valueOf(rows5Rs.getString("count"))
									.equals("null") ? "0" : String
							.valueOf(rows5Rs.getString("count"))));
					lbean.setServiceTax(Double.parseDouble(String
							.valueOf(rows5Rs.getString("service_tax")) == null
							|| String.valueOf(rows5Rs.getString("service_tax"))
									.equals("null") ? "0" : String
							.valueOf(rows5Rs.getString("service_tax"))));
				}
				rows5Rs.close();
				rows5.close();
				PreparedStatement deletePort = connection
						.prepareStatement(DELETE_PORT);
				deletePort.setString(1, lbean.getPortCode());
				deletePort.setString(2, lbean.getVesselCode());
				deletePort.setString(3, lbean.getVoyageCode());
				deletePort.setString(4, lbean.getPortseq());
				deletePort.executeUpdate();
				deletePort.close();

				if (i > 0) {

					if (bean.getPortCode().trim().equals("KWSAA")
							|| bean.getPortCode().trim().equals("KWSWK")) {
						lbean = getSHBSHKPorttariff(lbean);
						addTariffNew(lbean);
					} else if (bean.getPortCode().trim().equals("OMSOH")) {
						lbean = getSOHARPorttariff(lbean);
						addTariffNew(lbean);
					} else if (bean.getPortCode().trim().equals("OMSOH")) {
						lbean = getSOHARPorttariff(lbean);
						addTariffNew(lbean);
					} else if (bean.getPortCode().trim().equals("UQR")
							|| bean.getPortCode().trim().equals("IQSS")
							|| bean.getPortCode().trim().equals("IQSK")
							|| bean.getPortCode().trim().equals("IQSG")
							|| bean.getPortCode().trim().equals("ICT")
							|| bean.getPortCode().trim().equals("IQSP")) {
						lbean = getUqrIQSKPorttariff(lbean);
						addTariffNew(lbean);
					} else {
					lbean = getNewPorttariff(lbean);
						addTariffNew(lbean);
					}

				}

			}

			rowdetails.close();
			pst1.close();
			
		} catch (Exception e) {
			e.printStackTrace();

		}

		return lPortTariffDetailsBean;

	}

	public int calArrivToArrival(String ArrivalDate, String vessel,
			String port, String voyage) {
		int days = 31;
		try {
			if (port.equals("PIPAV") || port.equals("PICT")) {
				System.out.println(port);
				int i = 1;
				String prev = voyage;

				while (i <= 3) {

					PreparedStatement nextrow = connection
							.prepareStatement(FIND_PERVIOUS);

					nextrow.setString(1, voyage);

					ResultSet rownext = nextrow.executeQuery();
					while (rownext.next()) {

						prev = String.valueOf(rownext.getString("PRE_VOYAGE"));

						PreparedStatement rows = connection
								.prepareStatement(CHECKING_30_ARRIVAL);

						rows.setString(1, vessel);
						rows.setString(2, port);
						rows.setString(3, ArrivalDate);
						rows.setString(4, prev);

						ResultSet rowdetails = rows.executeQuery();
						while (rowdetails.next()) {

							int count = Integer.parseInt(String
									.valueOf(rowdetails.getString("count")));
							String prevarraival = String.valueOf(rowdetails
									.getString("ARRIVED_HARBOUR"));

							PreparedStatement rdays = connection
									.prepareStatement(DAY_BETWEEN_TWO_ARRIVAL);

							rdays.setString(1, ArrivalDate);
							rdays.setString(2, prevarraival);

							ResultSet rowdays = rdays.executeQuery();
							while (rowdays.next()) {
								days = (int) Math.round(Double
										.parseDouble(String.valueOf(rowdays
												.getString("days"))));
								if (Math.round(days) > 30) {
									return Math.round(days - 30);
								}

							}
							rowdays.close();
							rdays.close();

						}
						rowdetails.close();
						rows.close();
					}
					nextrow.close();
					rownext.close();
					i++;
					voyage = prev;

				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return days - 30;
	}

	public PortTariffDetailsBean getSOHARPorttariff(PortTariffDetailsBean bean) {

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

			int j = 0;

			PreparedStatement overRow = connection
					.prepareStatement(CALC_OVER_TIME);

			overRow.setString(1, bean.getBerthedDate());
			overRow.setString(2, bean.getDepartureDate());
			overRow.setString(3, bean.getDepartureDate());
			overRow.setString(4, bean.getBerthedDate());

			ResultSet row1 = overRow.executeQuery();
			while (row1.next()) {

				DayOverArrival = String.valueOf(row1.getString("ArrivalDay"));
				DayOverSailed = String.valueOf(row1.getString("SaliedDay"));
				SaliedNUmber = String.valueOf(row1.getString("SaliedNUmber"));
			}
			row1.close();
			overRow.close();
			double total = 0.0;
			double serviceTax = 0.0;
			double totalUSD = 0.0;
			double khftotal = 0.0;
			double khftotalUSD = 0.0;
			double serviceTaxUSD = 0.0;
			PreparedStatement rows1 = connection
					.prepareStatement(GET_CHARGETYPE_NEW);

			rows1.setString(1, bean.getPortCode());
			rows1.setString(2, bean.getDepartureDate());

			row1 = rows1.executeQuery();
			while (row1.next()) {

				double exchangeRate = 1;

				PreparedStatement rowsex = connection
						.prepareStatement(GETEXCHANGE_SALINGDATE);
				System.out.println("CURRENCY CODE"
						+ String.valueOf(row1.getString("CURRENCY_CODE")));

				rowsex.setString(1,
						String.valueOf(row1.getString("CURRENCY_CODE")));
				rowsex.setString(2, bean.getDepartureDate());

				ResultSet rows = rowsex.executeQuery();
				while (rows.next()) {

					exchangeRate = Double.parseDouble(String.valueOf(rows
							.getString("value")));
					BigDecimal num = CommonUtil
							.truncateDecimal(exchangeRate, 2);
					exchangeRate = num.doubleValue();
				}
				System.out.println("exchangeRate" + exchangeRate);
				rows.close();
				rowsex.close();
				if (String.valueOf(row1.getString("CURRENCY_CODE")).trim()
						.equals("SRL")) {
					exchangeRate = 3.75;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("AED")
						|| String.valueOf(row1.getString("CURRENCY_CODE"))
								.trim().equals("ABU")) {
					exchangeRate = 3.67;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("BHD")) {
					exchangeRate = 0.377;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("PKR")) {
					exchangeRate = 100.513;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("ORL")) {
					exchangeRate = 0.38;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("KWD")) {
					exchangeRate = 0.28;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("PKR")) {
					exchangeRate = 100.513;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("IDR")) {
					exchangeRate = 1180;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("IRS")) {
					exchangeRate = 63.13;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("ORL")) {
					exchangeRate = 0.38;
				}

				System.out.println(calArrivToArrival(bean.getArrivalDate(),
						bean.getVesselCode(), bean.getPortCode(),
						bean.getVoyageCode())
						+ "--"
						+ String.valueOf(row1.getString("PORT_CHARGE_TYPE")));

				value = 0.0;

				chargeDetails = "";
				calculation = "";

				boolean chargeFlag = true;

				String type = "";

				PreparedStatement rows2 = connection
						.prepareStatement(GET_RATEPRICE_NEW);

				rows2.setInt(1, row1.getInt("PORT_TARIFF_SK"));

				ResultSet row2 = rows2.executeQuery();
				while (row2.next()) {

					System.out.println("row1.getString(ORT_CHARGE_TYPE)"
							+ row1.getString("PORT_CHARGE_TYPE") + "value--"
							+ value);
					type = String.valueOf(row2.getString("Type"));
					if (String.valueOf(row2.getString("Type")).trim()
							.equalsIgnoreCase("slab")) {

						if (chargeFlag) {
							boolean condition = false;
							if (String.valueOf(
									row1.getString("PORT_CHARGE_TYPE"))
									.contains("TUG")) {
								condition = Double.parseDouble(String
										.valueOf(row2.getString("RANGE_FROM"))) >= getSlabonvalues(
										bean, String.valueOf("LOA"),
										bean.getPortCode())
										|| Double
												.parseDouble(String.valueOf(row2
														.getString("RANGE_TO"))) >= getSlabonvalues(
												bean, String.valueOf("LOA"),
												bean.getPortCode());
							} else {
								condition = Double.parseDouble(String
										.valueOf(row2.getString("RANGE_FROM"))) >= GRT
										|| Double
												.parseDouble(String.valueOf(row2
														.getString("RANGE_TO"))) >= GRT;
							}
							System.out.println(String.valueOf(row1
									.getString("PORT_CHARGE_TYPE"))
									+ "condition" + condition);
							if (condition) {
								value = Double.parseDouble(String.valueOf(row2
										.getString("CHARGE_PER_UNIT")));
								int nodays = (int) getSlabonvalues(bean,
										"NODAY", bean.getPortCode());
								if (String.valueOf(
										row1.getString("PORT_CHARGE_TYPE"))
										.equals("PORT DUES")
										&& (bean.getPortCode().trim()
												.equals("OMSOH")) && nodays > 5) {
									value = 0.0043;
								}
								if (!String.valueOf(
										row1.getString("PORT_CHARGE_TYPE"))
										.contains("TUG")) {
									if (String.valueOf(row2
											.getString("SLAB_ON1")) != null
											&& !String.valueOf(
													row2.getString("SLAB_ON1"))
													.equalsIgnoreCase("null")) {
										double chargevaule = CommonUtil
												.isNumeric(String.valueOf(row2
														.getString("SLAB_ON1"))) ? Double
												.parseDouble(String.valueOf(row2
														.getString("SLAB_ON1")))
												: getSlabonvalues(
														bean,
														String.valueOf(row2
																.getString("SLAB_ON1")),
														bean.getPortCode());
										System.out.println(String.valueOf(row2
												.getString("SLAB_ON1")));
										value = value * chargevaule;
									}
								}
								if (String.valueOf(row2.getString("SLAB_ON2")) != null
										&& !String.valueOf(
												row2.getString("SLAB_ON2"))
												.equalsIgnoreCase("null")
										&& String.valueOf(row2
												.getString("Operation1")) != null
										&& !String.valueOf(
												row2.getString("Operation1"))
												.equalsIgnoreCase("null")) {
									double chargevaule = CommonUtil
											.isNumeric(String.valueOf(row2
													.getString("SLAB_ON2"))) ? Double
											.parseDouble(String.valueOf(row2
													.getString("SLAB_ON2")))
											: getSlabonvalues(
													bean,
													String.valueOf(row2
															.getString("SLAB_ON2")),
													bean.getPortCode());

									if (String
											.valueOf(
													row2.getString("Operation1"))
											.trim().equalsIgnoreCase("+"))
										value = value + chargevaule;

									if (String
											.valueOf(
													row2.getString("Operation1"))
											.trim().equalsIgnoreCase("*"))
										value = value * chargevaule;

									if (String
											.valueOf(
													row2.getString("Operation1"))
											.trim().equalsIgnoreCase("-"))
										value = value - chargevaule;

									if (String
											.valueOf(
													row2.getString("Operation1"))
											.trim().equalsIgnoreCase("/"))
										value = value / chargevaule;

									if (String
											.valueOf(
													row2.getString("Operation1"))
											.trim().equalsIgnoreCase("%"))
										value = value % chargevaule;

								}

								if (String.valueOf(row2.getString("SLAB_ON3")) != null
										&& !String.valueOf(
												row2.getString("SLAB_ON3"))
												.equalsIgnoreCase("null")
										&& String.valueOf(row2
												.getString("Operation3")) != null
										&& !String.valueOf(
												row2.getString("Operation3"))
												.equalsIgnoreCase("null")) {
									double chargevaule = CommonUtil
											.isNumeric(String.valueOf(row2
													.getString("SLAB_ON3"))) ? Double
											.parseDouble(String.valueOf(row2
													.getString("SLAB_ON3")))
											: getSlabonvalues(
													bean,
													String.valueOf(row2
															.getString("SLAB_ON3")),
													bean.getPortCode());

									if (String
											.valueOf(
													row2.getString("Operation3"))
											.trim().equalsIgnoreCase("+"))
										value = value + chargevaule;

									if (String
											.valueOf(
													row2.getString("Operation3"))
											.trim().equalsIgnoreCase("*"))
										value = value * chargevaule;

									if (String
											.valueOf(
													row2.getString("Operation3"))
											.trim().equalsIgnoreCase("-"))
										value = value - chargevaule;

									if (String
											.valueOf(
													row2.getString("Operation3"))
											.trim().equalsIgnoreCase("/"))
										value = value / chargevaule;

									if (String
											.valueOf(
													row2.getString("Operation3"))
											.trim().equalsIgnoreCase("%"))
										value = value % chargevaule;

								}

								if ((String.valueOf(
										row1.getString("PORT_CHARGE_TYPE"))
										.equals("TUG IN OVER TIME")
										|| String
												.valueOf(
														row1.getString("PORT_CHARGE_TYPE"))
												.equals("MOORING OVER TIME") || String
										.valueOf(
												row1.getString("PORT_CHARGE_TYPE"))
										.equals("PILOTAGE-IN"))
										&& DayOverArrival.trim().endsWith(
												"FRIDAY")) {

									total = total + value;
									totalUSD = totalUSD
											+ (value / exchangeRate);
								} else if (String.valueOf(
										row1.getString("PORT_CHARGE_TYPE"))
										.equals("TUG IN OVER TIME")
										|| String
												.valueOf(
														row1.getString("PORT_CHARGE_TYPE"))
												.equals("MOORING OVER TIME")
										|| String
												.valueOf(
														row1.getString("PORT_CHARGE_TYPE"))
												.equals("PILOTAGE-IN")) {
									total = total + 0;
									totalUSD = totalUSD + 0;
								} else if ((String.valueOf(
										row1.getString("PORT_CHARGE_TYPE"))
										.equals("TUG OUT OVER TIME")
										|| String
												.valueOf(
														row1.getString("PORT_CHARGE_TYPE"))
												.equals("UNMOORING OVER TIME") || String
										.valueOf(
												row1.getString("PORT_CHARGE_TYPE"))
										.equals("PILOTAGE-OUT"))
										&& DayOverSailed.trim().endsWith(
												"FRIDAY")) {
									total = total + value;
									totalUSD = totalUSD
											+ (value / exchangeRate);
								} else if (String.valueOf(
										row1.getString("PORT_CHARGE_TYPE"))
										.equals("TUG OUT OVER TIME")
										|| String
												.valueOf(
														row1.getString("PORT_CHARGE_TYPE"))
												.equals("UNMOORING OVER TIME")
										|| String
												.valueOf(
														row1.getString("PORT_CHARGE_TYPE"))
												.equals("PILOTAGE-OUT")) {
									total = total + 0;
									totalUSD = totalUSD + 0;
								} else if (String
										.valueOf(
												row1.getString("PORT_CHARGE_TYPE"))
										.equals("CONTAINER TERMINAL OT-PUBLIC HOLIDAY/WK END")
										&& (!DayOverArrival.trim().endsWith(
												"FRIDAY")
												&& !DayOverArrival.trim()
														.endsWith("SATURDAY")
												&& !DayOverSailed.trim()
														.endsWith("FRIDAY") && !DayOverSailed
												.trim().endsWith("SATURDAY"))) {

									total = total + 0;
									totalUSD = totalUSD + 0;
								} else {
									if (String.valueOf(
											row1.getString("PORT_CHARGE_TYPE"))
											.equals("PORT DUES")
											&& (bean.getPortCode().trim()
													.equals("OMSOH"))
											&& nodays > 5) {
										value = value
												+ (0.004235 * bean.getGRT());

										total = total + value;
										totalUSD = totalUSD
												+ (value / exchangeRate);

									} else {
										total = total + value;
										totalUSD = totalUSD
												+ (value / exchangeRate);
									}

								}
								chargeFlag = false;
								System.out.println(chargeFlag);
							}

						}

					} else if (String.valueOf(row2.getString("Type")).trim()
							.equalsIgnoreCase("increamental")) {

						if (chargeFlag) {

							if (Double.parseDouble(String.valueOf(row2
									.getString("RANGE_FROM"))) >= GRT
									|| Double.parseDouble(String.valueOf(row2
											.getString("RANGE_TO"))) >= GRT) {
								double previousValue = 0;
								double calculateIncremental = 0;
								String calIncrt = "";
								PreparedStatement incrrow = connection
										.prepareStatement(GET_RATEPRICE_NEW_INCREAMENTAL);

								incrrow.setString(1,
										row1.getString("PORT_TARIFF_SK"));
								incrrow.setDouble(2, bean.getGRT());
								ResultSet incrrowrow2 = incrrow.executeQuery();
								while (incrrowrow2.next()) {

									if (Double.parseDouble(String
											.valueOf(incrrowrow2
													.getString("RANGE_FROM"))) == 0) {

										previousValue = Double
												.parseDouble(String.valueOf(incrrowrow2
														.getString("CHARGE_PER_UNIT")));
										calIncrt = calIncrt
												+ String.valueOf(incrrowrow2
														.getString("RANGE_TO"))
												+ "*" + previousValue;
										calculateIncremental = calculateIncremental
												+ Double.parseDouble(String.valueOf(incrrowrow2
														.getString("RANGE_TO")))
												* previousValue;
									} else {
										previousValue = Double
												.parseDouble(String.valueOf(incrrowrow2
														.getString("CHARGE_PER_UNIT")));

										calculateIncremental = calculateIncremental
												+ ((Double
														.parseDouble(String
																.valueOf(incrrowrow2
																		.getString("RANGE_TO")))) - (Double
														.parseDouble(String
																.valueOf(incrrowrow2
																		.getString("RANGE_FROM"))) - 1))
												* previousValue;

									}

									if (String.valueOf(incrrowrow2
											.getString("SLAB_ON2")) != null
											&& !String
													.valueOf(
															incrrowrow2
																	.getString("SLAB_ON2"))
													.equalsIgnoreCase("null")
											&& String.valueOf(incrrowrow2
													.getString("Operation1")) != null
											&& !String
													.valueOf(
															incrrowrow2
																	.getString("Operation1"))
													.equalsIgnoreCase("null")) {
										double chargevaule = CommonUtil
												.isNumeric(String.valueOf(incrrowrow2
														.getString("SLAB_ON2"))) ? Double
												.parseDouble(String.valueOf(incrrowrow2
														.getString("SLAB_ON2")))
												: getSlabonvalues(
														bean,
														String.valueOf(incrrowrow2
																.getString("SLAB_ON2")),
														bean.getPortCode());

										if (String
												.valueOf(
														incrrowrow2
																.getString("Operation1"))
												.trim().equalsIgnoreCase("+"))
											calculateIncremental = calculateIncremental
													+ chargevaule;

										if (String
												.valueOf(
														incrrowrow2
																.getString("Operation1"))
												.trim().equalsIgnoreCase("*"))
											calculateIncremental = calculateIncremental
													* chargevaule;

										if (String
												.valueOf(
														incrrowrow2
																.getString("Operation1"))
												.trim().equalsIgnoreCase("-"))
											calculateIncremental = calculateIncremental
													- chargevaule;

										if (String
												.valueOf(
														incrrowrow2
																.getString("Operation1"))
												.trim().equalsIgnoreCase("/"))
											calculateIncremental = calculateIncremental
													/ chargevaule;

										if (String
												.valueOf(
														incrrowrow2
																.getString("Operation1"))
												.trim().equalsIgnoreCase("%"))
											calculateIncremental = calculateIncremental
													% chargevaule;

									}

								}
								incrrowrow2.close();
								incrrow.close();

								value = Double.parseDouble(String.valueOf(row2
										.getString("CHARGE_PER_UNIT")));

								double diff = bean.getGRT()
										- (Double
												.parseDouble(String.valueOf(row2
														.getString("RANGE_FROM"))) - 1);
								value = value * diff;

								if (String.valueOf(row2.getString("SLAB_ON2")) != null
										&& !String.valueOf(
												row2.getString("SLAB_ON2"))
												.equalsIgnoreCase("null")
										&& String.valueOf(row2
												.getString("Operation1")) != null
										&& !String.valueOf(
												row2.getString("Operation1"))
												.equalsIgnoreCase("null")) {
									double chargevaule = CommonUtil
											.isNumeric(String.valueOf(row2
													.getString("SLAB_ON2"))) ? Double
											.parseDouble(String.valueOf(row2
													.getString("SLAB_ON2")))
											: getSlabonvalues(
													bean,
													String.valueOf(row2
															.getString("SLAB_ON2")),
													bean.getPortCode());

									if (String
											.valueOf(
													row2.getString("Operation1"))
											.trim().equalsIgnoreCase("+"))
										value = value + chargevaule;

									if (String
											.valueOf(
													row2.getString("Operation1"))
											.trim().equalsIgnoreCase("*"))
										value = value * chargevaule;

									if (String
											.valueOf(
													row2.getString("Operation1"))
											.trim().equalsIgnoreCase("-"))
										value = value - chargevaule;

									if (String
											.valueOf(
													row2.getString("Operation1"))
											.trim().equalsIgnoreCase("/"))
										value = value / chargevaule;

									if (String
											.valueOf(
													row2.getString("Operation1"))
											.trim().equalsIgnoreCase("%"))
										value = value % chargevaule;

								}

								value = calculateIncremental + value;

								total = total + value;
								totalUSD = totalUSD + (value / exchangeRate);

								if (CommonUtil.convertNullEmpty(
										row1.getString("service_tax_Calc"))
										.equals("Y")) {
									serviceTax = serviceTax + value;
									serviceTaxUSD = serviceTaxUSD
											+ (value / exchangeRate);
								}

								if (bean.getPortCode().equals("AEKHL")
										&& (String
												.valueOf(
														row1.getString("PORT_CHARGE_TYPE"))
												.equalsIgnoreCase(
														"HATCH COVER COST") || String
												.valueOf(
														row1.getString("PORT_CHARGE_TYPE"))
												.equalsIgnoreCase(
														"GEAR BOX SHIFTING"))) {
									khftotal = khftotal + value;

									khftotalUSD = khftotalUSD
											+ (value / exchangeRate);
								}

								chargeFlag = false;

							}

						}

					} else if (String.valueOf(row2.getString("Type")).trim()
							.equalsIgnoreCase("flat")) {
						System.out.println("no of hrs" + bean.getNOHRS());
						value = Double.parseDouble(String.valueOf(row2
								.getString("CHARGE_PER_UNIT")));
						if (String.valueOf(row1.getString("PORT_CHARGE_TYPE"))
								.equals("PORT DUES")
								&& (bean.getPortCode().trim().equals("AEJE1")
										|| bean.getPortCode().trim()
												.equals("AEJE2")
										|| bean.getPortCode().trim()
												.equals("AEJE3") || bean
										.getPortCode().trim().equals("OMSOH"))
								&& bean.getNODAY() > 3) {
							value = 0.1;
						}
						if (String.valueOf(row2.getString("SLAB_ON1")) != null
								&& !String.valueOf(row2.getString("SLAB_ON1"))
										.equalsIgnoreCase("null")
								&& String.valueOf(row2.getString("SLAB_ON2")) != null
								&& !String.valueOf(row2.getString("SLAB_ON2"))
										.equalsIgnoreCase("null")
								&& String.valueOf(row2.getString("Operation2")) != null
								&& !String
										.valueOf(row2.getString("Operation2"))
										.equalsIgnoreCase("null")
								&& String.valueOf(row2.getString("Operation1")) != null
								&& !String
										.valueOf(row2.getString("Operation1"))
										.equalsIgnoreCase("null")) {

							double chargevaule = CommonUtil.isNumeric(String
									.valueOf(row2.getString("SLAB_ON1"))) ? Double
									.parseDouble(String.valueOf(row2
											.getString("SLAB_ON1")))
									: getSlabonvalues(bean, String.valueOf(row2
											.getString("SLAB_ON1")),
											bean.getPortCode());

							double chargevale2 = CommonUtil.isNumeric(String
									.valueOf(row2.getString("SLAB_ON2"))) ? Double
									.parseDouble(String.valueOf(row2
											.getString("SLAB_ON2")))
									: getSlabonvalues(bean, String.valueOf(row2
											.getString("SLAB_ON2")),
											bean.getPortCode());

							if (String.valueOf(row2.getString("Operation2"))
									.trim().equalsIgnoreCase("+"))
								value = chargevaule + chargevale2;

							if (String.valueOf(row2.getString("Operation2"))
									.trim().equalsIgnoreCase("*"))
								value = chargevaule * chargevale2;

							if (String.valueOf(row2.getString("Operation2"))
									.trim().equalsIgnoreCase("-"))
								value = chargevaule - chargevale2;

							if (String.valueOf(row2.getString("Operation2"))
									.trim().equalsIgnoreCase("/"))
								value = chargevaule / chargevale2;

							if (String.valueOf(row2.getString("Operation2"))
									.trim().equalsIgnoreCase("%"))
								value = chargevaule % chargevale2;

							if (String.valueOf(row2.getString("Operation1"))
									.trim().equalsIgnoreCase("+"))
								value = Double.parseDouble(String.valueOf(row2
										.getString("CHARGE_PER_UNIT"))) + value;

							if (String.valueOf(row2.getString("Operation1"))
									.trim().equalsIgnoreCase("*"))
								value = Double.parseDouble(String.valueOf(row2
										.getString("CHARGE_PER_UNIT"))) * value;

							if (String.valueOf(row2.getString("Operation1"))
									.trim().equalsIgnoreCase("-"))
								value = Double.parseDouble(String.valueOf(row2
										.getString("CHARGE_PER_UNIT"))) - value;

							if (String.valueOf(row2.getString("Operation1"))
									.trim().equalsIgnoreCase("/"))
								value = Double.parseDouble(String.valueOf(row2
										.getString("CHARGE_PER_UNIT"))) / value;

							if (String.valueOf(row2.getString("Operation1"))
									.trim().equalsIgnoreCase("%"))
								value = Double.parseDouble(String.valueOf(row2
										.getString("CHARGE_PER_UNIT"))) % value;

						} else if (String.valueOf(row2.getString("SLAB_ON1")) != null
								&& !String.valueOf(row2.getString("SLAB_ON1"))
										.equalsIgnoreCase("null")
								&& String.valueOf(row2.getString("Operation1")) != null
								&& !String
										.valueOf(row2.getString("Operation1"))
										.equalsIgnoreCase("null")) {
							double chargevaule = CommonUtil.isNumeric(String
									.valueOf(row2.getString("SLAB_ON1"))) ? Double
									.parseDouble(String.valueOf(row2
											.getString("SLAB_ON1")))
									: getSlabonvalues(bean, String.valueOf(row2
											.getString("SLAB_ON1")),
											bean.getPortCode());

							value = chargevaule;

							if (String.valueOf(row2.getString("Operation1"))
									.trim().equalsIgnoreCase("+"))
								value = Double.parseDouble(String.valueOf(row2
										.getString("CHARGE_PER_UNIT"))) + value;

							if (String.valueOf(row2.getString("Operation1"))
									.trim().equalsIgnoreCase("*"))
								value = Double.parseDouble(String.valueOf(row2
										.getString("CHARGE_PER_UNIT"))) * value;

							if (String.valueOf(row2.getString("Operation1"))
									.trim().equalsIgnoreCase("-"))
								value = Double.parseDouble(String.valueOf(row2
										.getString("CHARGE_PER_UNIT"))) - value;

							if (String.valueOf(row2.getString("Operation1"))
									.trim().equalsIgnoreCase("/"))
								value = Double.parseDouble(String.valueOf(row2
										.getString("CHARGE_PER_UNIT"))) / value;

							if (String.valueOf(row2.getString("Operation1"))
									.trim().equalsIgnoreCase("%"))
								value = Double.parseDouble(String.valueOf(row2
										.getString("CHARGE_PER_UNIT"))) % value;

						}

						if ((String.valueOf(row1.getString("PORT_CHARGE_TYPE"))
								.equals("TUG IN OVER TIME")
								|| String.valueOf(
										row1.getString("PORT_CHARGE_TYPE"))
										.equals("MOORING OVER TIME") || String
								.valueOf(row1.getString("PORT_CHARGE_TYPE"))
								.equals("PILOTAGE-IN"))
								&& DayOverArrival.trim().endsWith("FRIDAY")) {

							total = total + value;
							totalUSD = totalUSD + (value / exchangeRate);
						} else if (String.valueOf(
								row1.getString("PORT_CHARGE_TYPE")).equals(
								"TUG IN OVER TIME")
								|| String.valueOf(
										row1.getString("PORT_CHARGE_TYPE"))
										.equals("MOORING OVER TIME")
								|| String.valueOf(
										row1.getString("PORT_CHARGE_TYPE"))
										.equals("PILOTAGE-IN")) {
							total = total + 0;
							totalUSD = totalUSD + 0;
						} else if ((String.valueOf(
								row1.getString("PORT_CHARGE_TYPE")).equals(
								"TUG OUT OVER TIME")
								|| String.valueOf(
										row1.getString("PORT_CHARGE_TYPE"))
										.equals("UNMOORING OVER TIME") || String
								.valueOf(row1.getString("PORT_CHARGE_TYPE"))
								.equals("PILOTAGE-OUT"))
								&& DayOverSailed.trim().endsWith("FRIDAY")) {
							total = total + value;
							totalUSD = totalUSD + (value / exchangeRate);
						} else if (String.valueOf(
								row1.getString("PORT_CHARGE_TYPE")).equals(
								"TUG OUT OVER TIME")
								|| String.valueOf(
										row1.getString("PORT_CHARGE_TYPE"))
										.equals("UNMOORING OVER TIME")
								|| String.valueOf(
										row1.getString("PORT_CHARGE_TYPE"))
										.equals("PILOTAGE-OUT")) {
							total = total + 0;
							totalUSD = totalUSD + 0;
						} else if (String.valueOf(
								row1.getString("PORT_CHARGE_TYPE")).equals(
								"CONTAINER TERMINAL OT-PUBLIC HOLIDAY/WK END")
								&& (!DayOverArrival.trim().endsWith("FRIDAY")
										&& !DayOverArrival.trim().endsWith(
												"SATURDAY")
										&& !DayOverSailed.trim().endsWith(
												"FRIDAY") && !DayOverSailed
										.trim().endsWith("SATURDAY"))) {

							total = total + 0;
							totalUSD = totalUSD + 0;
						} else {
							if (String.valueOf(
									row1.getString("PORT_CHARGE_TYPE")).equals(
									"PORT DUES")
									&& (bean.getPortCode().trim()
											.equals("OMSOH"))
									&& bean.getNODAY() > 5) {
								value = value + (0.004235 * bean.getGRT());

								total = total + value;
								totalUSD = totalUSD + (value / exchangeRate);

							} else {
								total = total + value;
								totalUSD = totalUSD + (value / exchangeRate);
							}

						}

					}

				}

				System.out.println("row1.getString(ORT_CHARGE_TYPE)"
						+ row1.getString("PORT_CHARGE_TYPE") + "value--"
						+ value);
				row2.close();
				rows2.close();
				row2.close();
				rows2.close();

			}
			row1.close();
			rows1.close();
			serviceTax = serviceTax * bean.getServiceTax() / 100;
			serviceTaxUSD = serviceTaxUSD * bean.getServiceTax() / 100;

			totalUSD = totalUSD + serviceTaxUSD;

			total = total + serviceTax;

			total = Math.round(CommonUtil.truncateDecimal(total, 2)
					.doubleValue());
			totalUSD = Math.round(CommonUtil.truncateDecimal(totalUSD, 2)
					.doubleValue());

			bean.setTotalAmount(total);
			bean.setTotalAmountUSD(totalUSD);
			System.out.println("bean.getPortCode()--total" + total);
			System.out.println("bean.getPortCode()--totalUSD" + totalUSD);
		} catch (Exception e) {
			e.printStackTrace();

		}

		return bean;

	}

	public PortTariffDetailsBean getNewPorttariff(PortTariffDetailsBean bean) {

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

			int j = 0;

			PreparedStatement overRow = connection
					.prepareStatement(CALC_OVER_TIME);

			overRow.setString(1, bean.getBerthedDate());
			overRow.setString(2, bean.getDepartureDate());
			overRow.setString(3, bean.getDepartureDate());
			overRow.setString(4, bean.getBerthedDate());

			ResultSet row1 = overRow.executeQuery();
			while (row1.next()) {

				DayOverArrival = String.valueOf(row1.getString("ArrivalDay"));
				DayOverSailed = String.valueOf(row1.getString("SaliedDay"));
				SaliedNUmber = String.valueOf(row1.getString("SaliedNUmber"));
			}
			row1.close();
			overRow.close();
			double total = 0.0;
			double serviceTax = 0.0;
			double totalUSD = 0.0;
			double khftotal = 0.0;
			double khftotalUSD = 0.0;
			double serviceTaxUSD = 0.0;
			PreparedStatement rows1 = connection
					.prepareStatement(GET_CHARGETYPE_NEW);

			rows1.setString(1, bean.getPortCode());
			rows1.setString(2, bean.getDepartureDate());

			row1 = rows1.executeQuery();
			while (row1.next()) {

				double exchangeRate = 1;

				PreparedStatement rowsex = connection
						.prepareStatement(GETEXCHANGE_SALINGDATE);
				System.out.println("CURRENCY CODE"
						+ String.valueOf(row1.getString("CURRENCY_CODE")));

				rowsex.setString(1,
						String.valueOf(row1.getString("CURRENCY_CODE")));
				rowsex.setString(2, bean.getDepartureDate());

				ResultSet rows = rowsex.executeQuery();
				while (rows.next()) {

					exchangeRate = Double.parseDouble(String.valueOf(rows
							.getString("value")));
					BigDecimal num = CommonUtil
							.truncateDecimal(exchangeRate, 2);
					exchangeRate = num.doubleValue();
				}
				System.out.println("exchangeRate" + exchangeRate);
				rows.close();
				rowsex.close();
				if (String.valueOf(row1.getString("CURRENCY_CODE")).trim()
						.equals("SRL")) {
					exchangeRate = 3.75;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("AED")
						|| String.valueOf(row1.getString("CURRENCY_CODE"))
								.trim().equals("ABU")) {
					exchangeRate = 3.67;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("BHD")) {
					exchangeRate = 0.377;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("PKR")) {
					exchangeRate = 100.513;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("ORL")) {
					exchangeRate = 0.38;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("KWD")) {
					exchangeRate = 0.28;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("PKR")) {
					exchangeRate = 100.513;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("IDR")) {
					exchangeRate = 1180;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("IRS")) {
					exchangeRate = 63.13;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("ORL")) {
					exchangeRate = 0.38;
				}

				System.out.println(calArrivToArrival(bean.getArrivalDate(),
						bean.getVesselCode(), bean.getPortCode(),
						bean.getVoyageCode())
						+ "--"
						+ String.valueOf(row1.getString("PORT_CHARGE_TYPE")));
				if (calArrivToArrival(bean.getArrivalDate(),
						bean.getVesselCode(), bean.getPortCode(),
						bean.getVoyageCode()) > 10
						&& (bean.getPortCode().trim().equalsIgnoreCase("INPAV") || bean
								.getPortCode().trim().equalsIgnoreCase("INCOK"))
						&& String.valueOf(row1.getString("PORT_CHARGE_TYPE"))
								.equals("PORT DUES")) {
				} else if (calArrivToArrival(bean.getArrivalDate(),
						bean.getVesselCode(), bean.getPortCode(),
						bean.getVoyageCode()) > 10
						&& bean.getPortCode().trim().equalsIgnoreCase("PICT")
						&& String.valueOf(row1.getString("PORT_CHARGE_TYPE"))
								.equals("LIGHT DUES")) {

				} else {
					value = 0.0;

					chargeDetails = "";
					calculation = "";

					boolean chargeFlag = true;

					String type = "";

					PreparedStatement rows2 = connection
							.prepareStatement(GET_RATEPRICE_NEW);

					rows2.setInt(1,
							Integer.parseInt(row1.getString("PORT_TARIFF_SK")));

					ResultSet row2 = rows2.executeQuery();
					while (row2.next()) {

						System.out.println("row1.getString(ORT_CHARGE_TYPE)"
								+ row1.getString("PORT_CHARGE_TYPE")
								+ "value--" + value);
						type = String.valueOf(row2.getString("Type"));
						if (String.valueOf(row2.getString("Type")).trim()
								.equalsIgnoreCase("slab")) {

							if (chargeFlag) {

								if (Double.parseDouble(String.valueOf(row2
										.getString("RANGE_FROM"))) >= GRT
										|| Double
												.parseDouble(String.valueOf(row2
														.getString("RANGE_TO"))) >= GRT) {

									value = Double
											.parseDouble(String.valueOf(row2
													.getString("CHARGE_PER_UNIT")));
									int nodays = (int) getSlabonvalues(bean,
											"NODAY", bean.getPortCode());
									if (String.valueOf(
											row1.getString("PORT_CHARGE_TYPE"))
											.equals("PORT DUES")
											&& (bean.getPortCode().trim()
													.equals("AEJE1")
													|| bean.getPortCode()
															.trim()
															.equals("AEJE2")
													|| bean.getPortCode()
															.trim()
															.equals("AEJE3") || bean
													.getPortCode().trim()
													.equals("OMSOH"))
											&& nodays > 3) {
										value = 0.1;
									}

									if (String.valueOf(row2
											.getString("SLAB_ON1")) != null
											&& !String.valueOf(
													row2.getString("SLAB_ON1"))
													.equalsIgnoreCase("null")) {
										double chargevaule = CommonUtil
												.isNumeric(String.valueOf(row2
														.getString("SLAB_ON1"))) ? Double
												.parseDouble(String.valueOf(row2
														.getString("SLAB_ON1")))
												: getSlabonvalues(
														bean,
														String.valueOf(row2
																.getString("SLAB_ON1")),
														bean.getPortCode());

										value = value * chargevaule;
									}

									if (String.valueOf(row2
											.getString("SLAB_ON2")) != null
											&& !String.valueOf(
													row2.getString("SLAB_ON2"))
													.equalsIgnoreCase("null")
											&& String.valueOf(row2
													.getString("Operation1")) != null
											&& !String
													.valueOf(
															row2.getString("Operation1"))
													.equalsIgnoreCase("null")) {
										double chargevaule = CommonUtil
												.isNumeric(String.valueOf(row2
														.getString("SLAB_ON2"))) ? Double
												.parseDouble(String.valueOf(row2
														.getString("SLAB_ON2")))
												: getSlabonvalues(
														bean,
														String.valueOf(row2
																.getString("SLAB_ON2")),
														bean.getPortCode());

										if (String
												.valueOf(
														row2.getString("Operation1"))
												.trim().equalsIgnoreCase("+"))
											value = value + chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation1"))
												.trim().equalsIgnoreCase("*"))
											value = value * chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation1"))
												.trim().equalsIgnoreCase("-"))
											value = value - chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation1"))
												.trim().equalsIgnoreCase("/"))
											value = value / chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation1"))
												.trim().equalsIgnoreCase("%"))
											value = value % chargevaule;

									}

									if (String.valueOf(row2
											.getString("SLAB_ON3")) != null
											&& !String.valueOf(
													row2.getString("SLAB_ON3"))
													.equalsIgnoreCase("null")
											&& String.valueOf(row2
													.getString("Operation3")) != null
											&& !String
													.valueOf(
															row2.getString("Operation3"))
													.equalsIgnoreCase("null")) {
										double chargevaule = CommonUtil
												.isNumeric(String.valueOf(row2
														.getString("SLAB_ON3"))) ? Double
												.parseDouble(String.valueOf(row2
														.getString("SLAB_ON3")))
												: getSlabonvalues(
														bean,
														String.valueOf(row2
																.getString("SLAB_ON3")),
														bean.getPortCode());

										if (String
												.valueOf(
														row2.getString("Operation3"))
												.trim().equalsIgnoreCase("+"))
											value = value + chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation3"))
												.trim().equalsIgnoreCase("*"))
											value = value * chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation3"))
												.trim().equalsIgnoreCase("-"))
											value = value - chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation3"))
												.trim().equalsIgnoreCase("/"))
											value = value / chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation3"))
												.trim().equalsIgnoreCase("%"))
											value = value % chargevaule;

									}

									if (String
											.valueOf(
													row1.getString("PORT_CHARGE_TYPE"))
											.equals("BERTHING CHARGES (Overtime- fridays '&' Holidays)")
											&& DayOverArrival.trim().endsWith(
													"FRIDAY")) {

										if (CommonUtil
												.convertNullEmpty(
														row1.getString("service_tax_Calc"))
												.equals("Y")) {
											serviceTax = serviceTax + value;
											serviceTaxUSD = serviceTaxUSD
													+ (value / exchangeRate);
										}
										total = total + value;

										totalUSD = totalUSD
												+ (value / exchangeRate);
										if (bean.getPortCode().equals("AEKHL")
												&& (String
														.valueOf(
																row1.getString("PORT_CHARGE_TYPE"))
														.equalsIgnoreCase(
																"HATCH COVER COST") || String
														.valueOf(
																row1.getString("PORT_CHARGE_TYPE"))
														.equalsIgnoreCase(
																"GEAR BOX SHIFTING"))) {
											khftotal = khftotal + value;

											khftotalUSD = khftotalUSD
													+ (value / exchangeRate);
										}
									} else if (String
											.valueOf(
													row1.getString("PORT_CHARGE_TYPE"))
											.equals("BERTHING CHARGES (Overtime- fridays '&' Holidays)")) {
										total = total + 0;
										if (CommonUtil
												.convertNullEmpty(
														row1.getString("service_tax_Calc"))
												.equals("Y")) {
											serviceTax = serviceTax + 0;
										}
										if (bean.getPortCode().equals("AEKHL")
												&& (String
														.valueOf(
																row1.getString("PORT_CHARGE_TYPE"))
														.equalsIgnoreCase(
																"HATCH COVER COST") || String
														.valueOf(
																row1.getString("PORT_CHARGE_TYPE"))
														.equalsIgnoreCase(
																"GEAR BOX SHIFTING"))) {
											khftotal = khftotal + 0;

											khftotalUSD = khftotalUSD + 0;
										}
									} else if (String
											.valueOf(
													row1.getString("PORT_CHARGE_TYPE"))
											.equals("UNBERTH HIRE CHARGES(Overtime- fridays '&' Holidays)")
											&& DayOverSailed.trim().endsWith(
													"FRIDAY")) {
										total = total + value;
										totalUSD = totalUSD
												+ (value / exchangeRate);
										if (CommonUtil
												.convertNullEmpty(
														row1.getString("service_tax_Calc"))
												.equals("Y")) {
											serviceTax = serviceTax + value;
											serviceTaxUSD = serviceTaxUSD
													+ (value / exchangeRate);
										}
										if (bean.getPortCode().equals("AEKHL")
												&& (String
														.valueOf(
																row1.getString("PORT_CHARGE_TYPE"))
														.equalsIgnoreCase(
																"HATCH COVER COST") || String
														.valueOf(
																row1.getString("PORT_CHARGE_TYPE"))
														.equalsIgnoreCase(
																"GEAR BOX SHIFTING"))) {
											khftotal = khftotal + value;

											khftotalUSD = khftotalUSD
													+ (value / exchangeRate);
										}
									} else if (String
											.valueOf(
													row1.getString("PORT_CHARGE_TYPE"))
											.equals("UNBERTH HIRE CHARGES(Overtime- fridays '&' Holidays)")) {
										total = total + 0;
										if (CommonUtil
												.convertNullEmpty(
														row1.getString("service_tax_Calc"))
												.equals("Y")) {
											serviceTax = serviceTax + 0;
										}
										if (bean.getPortCode().equals("AEKHL")
												&& (String
														.valueOf(
																row1.getString("PORT_CHARGE_TYPE"))
														.equalsIgnoreCase(
																"HATCH COVER COST") || String
														.valueOf(
																row1.getString("PORT_CHARGE_TYPE"))
														.equalsIgnoreCase(
																"GEAR BOX SHIFTING"))) {
											khftotal = khftotal + 0;

											khftotalUSD = khftotalUSD + 0;
										}
									} else if (String.valueOf(
											row1.getString("PORT_CHARGE_TYPE"))
											.equals("PILOTAGE-IN")
											&& DayOverArrival.trim().endsWith(
													"FRIDAY")
											&& bean.getPortCode().trim()
													.equals("BHBAH")) {
										total = total + value + value * 25
												/ 100;
										totalUSD = totalUSD
												+ ((value + value * 25 / 100))
												/ exchangeRate;

										if (CommonUtil
												.convertNullEmpty(
														row1.getString("service_tax_Calc"))
												.equals("Y")) {
											serviceTax = serviceTax + value
													+ value * 25 / 100;
											serviceTaxUSD = serviceTaxUSD
													+ ((value + value * 25 / 100))
													/ exchangeRate;
										}
										if (bean.getPortCode().equals("AEKHL")
												&& (String
														.valueOf(
																row1.getString("PORT_CHARGE_TYPE"))
														.equalsIgnoreCase(
																"HATCH COVER COST") || String
														.valueOf(
																row1.getString("PORT_CHARGE_TYPE"))
														.equalsIgnoreCase(
																"GEAR BOX SHIFTING"))) {
											khftotal = khftotal + value * 25
													/ 100;

											khftotalUSD = khftotalUSD
													+ ((value + value * 25 / 100))
													/ exchangeRate;
										}

									} else if (String.valueOf(
											row1.getString("PORT_CHARGE_TYPE"))
											.equals("PILOTAGE-OUT")
											&& DayOverSailed.trim().endsWith(
													"FRIDAY")
											&& bean.getPortCode().trim()
													.equals("BHBAH")) {
										total = total + value + value * 25
												/ 100;
										totalUSD = totalUSD
												+ ((value + value * 25 / 100))
												/ exchangeRate;
										if (CommonUtil
												.convertNullEmpty(
														row1.getString("service_tax_Calc"))
												.equals("Y")) {
											serviceTax = serviceTax + value
													+ value * 25 / 100;
											serviceTaxUSD = serviceTaxUSD
													+ ((value + value * 25 / 100))
													/ exchangeRate;
										}
										if (bean.getPortCode().equals("AEKHL")
												&& (String
														.valueOf(
																row1.getString("PORT_CHARGE_TYPE"))
														.equalsIgnoreCase(
																"HATCH COVER COST") || String
														.valueOf(
																row1.getString("PORT_CHARGE_TYPE"))
														.equalsIgnoreCase(
																"GEAR BOX SHIFTING"))) {
											khftotal = khftotal + value + value
													* 25 / 100;

											khftotalUSD = khftotalUSD
													+ ((value + value * 25 / 100))
													/ exchangeRate;
										}
									} else {

										nodays = (int) getSlabonvalues(bean,
												"NODAY", bean.getPortCode());
										if (String
												.valueOf(
														row1.getString("PORT_CHARGE_TYPE"))
												.equals("PORT DUES")
												&& (bean.getPortCode().trim()
														.equals("AEJE1")
														|| bean.getPortCode()
																.trim()
																.equals("AEJE2")
														|| bean.getPortCode()
																.trim()
																.equals("AEJE3") || bean
														.getPortCode().trim()
														.equals("OMSOH"))
												&& nodays > 3) {
											double first = 0.1 * bean.getGRT();
											double f = 0.2 * bean.getGRT();
											double day = nodays - 3;
											first = first * day;
											value = f + first;

											total = total + value;
											totalUSD = totalUSD
													+ (value / exchangeRate);
											if (CommonUtil
													.convertNullEmpty(
															row1.getString("service_tax_Calc"))
													.equals("Y")) {
												serviceTax = serviceTax + value;
												serviceTaxUSD = serviceTaxUSD
														+ (value / exchangeRate);
											}

											if (bean.getPortCode().equals(
													"AEKHL")
													&& (String
															.valueOf(
																	row1.getString("PORT_CHARGE_TYPE"))
															.equalsIgnoreCase(
																	"HATCH COVER COST") || String
															.valueOf(
																	row1.getString("PORT_CHARGE_TYPE"))
															.equalsIgnoreCase(
																	"GEAR BOX SHIFTING"))) {
												khftotal = khftotal + value;

												khftotalUSD = khftotalUSD
														+ (value / exchangeRate);
											}

										} else if (String
												.valueOf(
														row1.getString("PORT_CHARGE_TYPE"))
												.equals("PORT DUES")
												&& (bean.getPortCode().trim()
														.equals("AEJE1")
														|| bean.getPortCode()
																.trim()
																.equals("AEJE2")
														|| bean.getPortCode()
																.trim()
																.equals("AEJE3") || bean
														.getPortCode().trim()
														.equals("OMSOH"))
												&& nodays > 3) {
											double first = 0.004235 * bean
													.getGRT();
											double second = first
													* (nodays - 3);
											value = value + second;
											total = total + value;
											totalUSD = totalUSD
													+ (value / exchangeRate);
											if (CommonUtil
													.convertNullEmpty(
															row1.getString("service_tax_Calc"))
													.equals("Y")) {
												serviceTax = serviceTax + value;
												serviceTaxUSD = serviceTaxUSD
														+ (value / exchangeRate);
											}
											if (bean.getPortCode().equals(
													"AEKHL")
													&& (String
															.valueOf(
																	row1.getString("PORT_CHARGE_TYPE"))
															.equalsIgnoreCase(
																	"HATCH COVER COST") || String
															.valueOf(
																	row1.getString("PORT_CHARGE_TYPE"))
															.equalsIgnoreCase(
																	"GEAR BOX SHIFTING"))) {
												khftotal = khftotal + value;

												khftotalUSD = khftotalUSD
														+ (value / exchangeRate);
											}

										} else {
											total = total + value;
											totalUSD = totalUSD
													+ (value / exchangeRate);
											if (CommonUtil
													.convertNullEmpty(
															row1.getString("service_tax_Calc"))
													.equals("Y")) {
												serviceTax = serviceTax + value;
												serviceTaxUSD = serviceTaxUSD
														+ (value / exchangeRate);
											}
											if (bean.getPortCode().equals(
													"AEKHL")
													&& (String
															.valueOf(
																	row1.getString("PORT_CHARGE_TYPE"))
															.equalsIgnoreCase(
																	"HATCH COVER COST") || String
															.valueOf(
																	row1.getString("PORT_CHARGE_TYPE"))
															.equalsIgnoreCase(
																	"GEAR BOX SHIFTING"))) {
												khftotal = khftotal + value;

												khftotalUSD = khftotalUSD
														+ (value / exchangeRate);
											}

										}
									}

									chargeFlag = false;

								}

							}

						} else if (String.valueOf(row2.getString("Type"))
								.trim().equalsIgnoreCase("increamental")) {

							if (chargeFlag) {

								if (Double.parseDouble(String.valueOf(row2
										.getString("RANGE_FROM"))) >= GRT
										|| Double
												.parseDouble(String.valueOf(row2
														.getString("RANGE_TO"))) >= GRT) {
									double previousValue = 0;
									double calculateIncremental = 0;
									String calIncrt = "";
									PreparedStatement incrrow = connection
											.prepareStatement(GET_RATEPRICE_NEW_INCREAMENTAL);

									incrrow.setInt(1, Integer.parseInt(row1
											.getString("PORT_TARIFF_SK")));
									incrrow.setDouble(2, bean.getGRT());
									ResultSet incrrowrow2 = incrrow
											.executeQuery();
									while (incrrowrow2.next()) {

										if (Double
												.parseDouble(String.valueOf(incrrowrow2
														.getString("RANGE_FROM"))) == 0) {

											previousValue = Double
													.parseDouble(String
															.valueOf(incrrowrow2
																	.getString("CHARGE_PER_UNIT")));
											calIncrt = calIncrt
													+ String.valueOf(incrrowrow2
															.getString("RANGE_TO"))
													+ "*" + previousValue;
											calculateIncremental = calculateIncremental
													+ Double.parseDouble(String
															.valueOf(incrrowrow2
																	.getString("RANGE_TO")))
													* previousValue;
										} else {
											previousValue = Double
													.parseDouble(String
															.valueOf(incrrowrow2
																	.getString("CHARGE_PER_UNIT")));

											calculateIncremental = calculateIncremental
													+ ((Double
															.parseDouble(String
																	.valueOf(incrrowrow2
																			.getString("RANGE_TO")))) - (Double
															.parseDouble(String
																	.valueOf(incrrowrow2
																			.getString("RANGE_FROM"))) - 1))
													* previousValue;

										}

										if (String.valueOf(incrrowrow2
												.getString("SLAB_ON2")) != null
												&& !String
														.valueOf(
																incrrowrow2
																		.getString("SLAB_ON2"))
														.equalsIgnoreCase(
																"null")
												&& String
														.valueOf(incrrowrow2
																.getString("Operation1")) != null
												&& !String
														.valueOf(
																incrrowrow2
																		.getString("Operation1"))
														.equalsIgnoreCase(
																"null")) {
											double chargevaule = CommonUtil
													.isNumeric(String
															.valueOf(incrrowrow2
																	.getString("SLAB_ON2"))) ? Double
													.parseDouble(String
															.valueOf(incrrowrow2
																	.getString("SLAB_ON2")))
													: getSlabonvalues(
															bean,
															String.valueOf(incrrowrow2
																	.getString("SLAB_ON2")),
															bean.getPortCode());

											if (String
													.valueOf(
															incrrowrow2
																	.getString("Operation1"))
													.trim()
													.equalsIgnoreCase("+"))
												calculateIncremental = calculateIncremental
														+ chargevaule;

											if (String
													.valueOf(
															incrrowrow2
																	.getString("Operation1"))
													.trim()
													.equalsIgnoreCase("*"))
												calculateIncremental = calculateIncremental
														* chargevaule;

											if (String
													.valueOf(
															incrrowrow2
																	.getString("Operation1"))
													.trim()
													.equalsIgnoreCase("-"))
												calculateIncremental = calculateIncremental
														- chargevaule;

											if (String
													.valueOf(
															incrrowrow2
																	.getString("Operation1"))
													.trim()
													.equalsIgnoreCase("/"))
												calculateIncremental = calculateIncremental
														/ chargevaule;

											if (String
													.valueOf(
															incrrowrow2
																	.getString("Operation1"))
													.trim()
													.equalsIgnoreCase("%"))
												calculateIncremental = calculateIncremental
														% chargevaule;

										}

									}
									incrrowrow2.close();
									incrrow.close();

									value = Double
											.parseDouble(String.valueOf(row2
													.getString("CHARGE_PER_UNIT")));

									double diff = bean.getGRT()
											- (Double
													.parseDouble(String.valueOf(row2
															.getString("RANGE_FROM"))) - 1);
									value = value * diff;

									if (String.valueOf(row2
											.getString("SLAB_ON2")) != null
											&& !String.valueOf(
													row2.getString("SLAB_ON2"))
													.equalsIgnoreCase("null")
											&& String.valueOf(row2
													.getString("Operation1")) != null
											&& !String
													.valueOf(
															row2.getString("Operation1"))
													.equalsIgnoreCase("null")) {
										double chargevaule = CommonUtil
												.isNumeric(String.valueOf(row2
														.getString("SLAB_ON2"))) ? Double
												.parseDouble(String.valueOf(row2
														.getString("SLAB_ON2")))
												: getSlabonvalues(
														bean,
														String.valueOf(row2
																.getString("SLAB_ON2")),
														bean.getPortCode());

										if (String
												.valueOf(
														row2.getString("Operation1"))
												.trim().equalsIgnoreCase("+"))
											value = value + chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation1"))
												.trim().equalsIgnoreCase("*"))
											value = value * chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation1"))
												.trim().equalsIgnoreCase("-"))
											value = value - chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation1"))
												.trim().equalsIgnoreCase("/"))
											value = value / chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation1"))
												.trim().equalsIgnoreCase("%"))
											value = value % chargevaule;

									}

									value = calculateIncremental + value;

									total = total + value;
									totalUSD = totalUSD
											+ (value / exchangeRate);

									if (CommonUtil.convertNullEmpty(
											row1.getString("service_tax_Calc"))
											.equals("Y")) {
										serviceTax = serviceTax + value;
										serviceTaxUSD = serviceTaxUSD
												+ (value / exchangeRate);
									}

									if (bean.getPortCode().equals("AEKHL")
											&& (String
													.valueOf(
															row1.getString("PORT_CHARGE_TYPE"))
													.equalsIgnoreCase(
															"HATCH COVER COST") || String
													.valueOf(
															row1.getString("PORT_CHARGE_TYPE"))
													.equalsIgnoreCase(
															"GEAR BOX SHIFTING"))) {
										khftotal = khftotal + value;

										khftotalUSD = khftotalUSD
												+ (value / exchangeRate);
									}

									chargeFlag = false;

								}

							}

						} else if (String.valueOf(row2.getString("Type"))
								.trim().equalsIgnoreCase("flat")) {
							System.out.println("no of hrs" + bean.getNOHRS());
							value = Double.parseDouble(String.valueOf(row2
									.getString("CHARGE_PER_UNIT")));

							int nodays = (int) getSlabonvalues(bean, "NODAY",
									bean.getPortCode());

							if (String.valueOf(
									row1.getString("PORT_CHARGE_TYPE")).equals(
									"PORT DUES")
									&& (bean.getPortCode().trim()
											.equals("AEJE1")
											|| bean.getPortCode().trim()
													.equals("AEJE2")
											|| bean.getPortCode().trim()
													.equals("AEJE3") || bean
											.getPortCode().trim()
											.equals("OMSOH")) && nodays > 3) {
								value = 0.1;
							}
							if (String.valueOf(row2.getString("SLAB_ON1")) != null
									&& !String.valueOf(
											row2.getString("SLAB_ON1"))
											.equalsIgnoreCase("null")
									&& String.valueOf(row2
											.getString("SLAB_ON2")) != null
									&& !String.valueOf(
											row2.getString("SLAB_ON2"))
											.equalsIgnoreCase("null")
									&& String.valueOf(row2
											.getString("Operation2")) != null
									&& !String.valueOf(
											row2.getString("Operation2"))
											.equalsIgnoreCase("null")
									&& String.valueOf(row2
											.getString("Operation1")) != null
									&& !String.valueOf(
											row2.getString("Operation1"))
											.equalsIgnoreCase("null")) {

								double chargevaule = CommonUtil
										.isNumeric(String.valueOf(row2
												.getString("SLAB_ON1"))) ? Double
										.parseDouble(String.valueOf(row2
												.getString("SLAB_ON1")))
										: getSlabonvalues(
												bean,
												String.valueOf(row2
														.getString("SLAB_ON1")),
												bean.getPortCode());

								double chargevale2 = CommonUtil
										.isNumeric(String.valueOf(row2
												.getString("SLAB_ON2"))) ? Double
										.parseDouble(String.valueOf(row2
												.getString("SLAB_ON2")))
										: getSlabonvalues(
												bean,
												String.valueOf(row2
														.getString("SLAB_ON2")),
												bean.getPortCode());

								if (String
										.valueOf(row2.getString("Operation2"))
										.trim().equalsIgnoreCase("+"))
									value = chargevaule + chargevale2;

								if (String
										.valueOf(row2.getString("Operation2"))
										.trim().equalsIgnoreCase("*"))
									value = chargevaule * chargevale2;

								if (String
										.valueOf(row2.getString("Operation2"))
										.trim().equalsIgnoreCase("-"))
									value = chargevaule - chargevale2;

								if (String
										.valueOf(row2.getString("Operation2"))
										.trim().equalsIgnoreCase("/"))
									value = chargevaule / chargevale2;

								if (String
										.valueOf(row2.getString("Operation2"))
										.trim().equalsIgnoreCase("%"))
									value = chargevaule % chargevale2;

								if (String
										.valueOf(row2.getString("Operation1"))
										.trim().equalsIgnoreCase("+"))
									value = Double
											.parseDouble(String.valueOf(row2
													.getString("CHARGE_PER_UNIT")))
											+ value;

								if (String
										.valueOf(row2.getString("Operation1"))
										.trim().equalsIgnoreCase("*"))
									value = Double
											.parseDouble(String.valueOf(row2
													.getString("CHARGE_PER_UNIT")))
											* value;

								if (String
										.valueOf(row2.getString("Operation1"))
										.trim().equalsIgnoreCase("-"))
									value = Double
											.parseDouble(String.valueOf(row2
													.getString("CHARGE_PER_UNIT")))
											- value;

								if (String
										.valueOf(row2.getString("Operation1"))
										.trim().equalsIgnoreCase("/"))
									value = Double
											.parseDouble(String.valueOf(row2
													.getString("CHARGE_PER_UNIT")))
											/ value;

								if (String
										.valueOf(row2.getString("Operation1"))
										.trim().equalsIgnoreCase("%"))
									value = Double
											.parseDouble(String.valueOf(row2
													.getString("CHARGE_PER_UNIT")))
											% value;

							} else if (String.valueOf(row2
									.getString("SLAB_ON1")) != null
									&& !String.valueOf(
											row2.getString("SLAB_ON1"))
											.equalsIgnoreCase("null")
									&& String.valueOf(row2
											.getString("Operation1")) != null
									&& !String.valueOf(
											row2.getString("Operation1"))
											.equalsIgnoreCase("null")) {
								double chargevaule = CommonUtil
										.isNumeric(String.valueOf(row2
												.getString("SLAB_ON1"))) ? Double
										.parseDouble(String.valueOf(row2
												.getString("SLAB_ON1")))
										: getSlabonvalues(
												bean,
												String.valueOf(row2
														.getString("SLAB_ON1")),
												bean.getPortCode());

								value = chargevaule;

								if (String
										.valueOf(row2.getString("Operation1"))
										.trim().equalsIgnoreCase("+"))
									value = Double
											.parseDouble(String.valueOf(row2
													.getString("CHARGE_PER_UNIT")))
											+ value;

								if (String
										.valueOf(row2.getString("Operation1"))
										.trim().equalsIgnoreCase("*"))
									value = Double
											.parseDouble(String.valueOf(row2
													.getString("CHARGE_PER_UNIT")))
											* value;

								if (String
										.valueOf(row2.getString("Operation1"))
										.trim().equalsIgnoreCase("-"))
									value = Double
											.parseDouble(String.valueOf(row2
													.getString("CHARGE_PER_UNIT")))
											- value;

								if (String
										.valueOf(row2.getString("Operation1"))
										.trim().equalsIgnoreCase("/"))
									value = Double
											.parseDouble(String.valueOf(row2
													.getString("CHARGE_PER_UNIT")))
											/ value;

								if (String
										.valueOf(row2.getString("Operation1"))
										.trim().equalsIgnoreCase("%"))
									value = Double
											.parseDouble(String.valueOf(row2
													.getString("CHARGE_PER_UNIT")))
											% value;

							}

							if (String
									.valueOf(row1.getString("PORT_CHARGE_TYPE"))
									.equals("BERTHING CHARGES (Overtime- fridays '&' Holidays)")
									&& DayOverArrival.trim().endsWith("FRIDAY")
									&& (bean.getPortCode().trim()
											.equals("AEJE1")
											|| bean.getPortCode().trim()
													.equals("AEJE2")
											|| bean.getPortCode().trim()
													.equals("AEJE3") || bean
											.getPortCode().trim()
											.equals("OMSOH"))) {

								total = total + value;
								totalUSD = totalUSD + (value / exchangeRate);
								if (CommonUtil.convertNullEmpty(
										row1.getString("service_tax_Calc"))
										.equals("Y")) {
									serviceTax = serviceTax + value;
									serviceTaxUSD = serviceTaxUSD
											+ (value / exchangeRate);
								}

							} else if (String
									.valueOf(row1.getString("PORT_CHARGE_TYPE"))
									.equals("BERTHING CHARGES (Overtime- fridays '&' Holidays)")
									&& (bean.getPortCode().trim()
											.equals("AEJE1")
											|| bean.getPortCode().trim()
													.equals("AEJE2")
											|| bean.getPortCode().trim()
													.equals("AEJE3") || bean
											.getPortCode().trim()
											.equals("OMSOH"))) {
								total = total + 0;
								if (CommonUtil.convertNullEmpty(
										row1.getString("service_tax_Calc"))
										.equals("Y")) {
									serviceTax = serviceTax + 0;
								}

							} else if (String
									.valueOf(row1.getString("PORT_CHARGE_TYPE"))
									.equals("UNBERTH HIRE CHARGES(Overtime- fridays '&' Holidays)")
									&& DayOverSailed.trim().endsWith("FRIDAY")
									&& (bean.getPortCode().trim()
											.equals("AEJE1")
											|| bean.getPortCode().trim()
													.equals("AEJE2")
											|| bean.getPortCode().trim()
													.equals("AEJE3") || bean
											.getPortCode().trim()
											.equals("OMSOH"))) {
								total = total + value;
								totalUSD = totalUSD + (value / exchangeRate);
								if (CommonUtil.convertNullEmpty(
										row1.getString("service_tax_Calc"))
										.equals("Y")) {
									serviceTax = serviceTax + value;
									serviceTaxUSD = serviceTaxUSD
											+ (value / exchangeRate);
								}

							} else if (String
									.valueOf(row1.getString("PORT_CHARGE_TYPE"))
									.equals("UNBERTH HIRE CHARGES(Overtime- fridays '&' Holidays)")
									&& (bean.getPortCode().trim()
											.equals("AEJE1")
											|| bean.getPortCode().trim()
													.equals("AEJE2")
											|| bean.getPortCode().trim()
													.equals("AEJE3") || bean
											.getPortCode().trim()
											.equals("OMSOH"))) {
								total = total + 0;
								if (CommonUtil.convertNullEmpty(
										row1.getString("service_tax_Calc"))
										.equals("Y")) {
									serviceTax = serviceTax + 0;
								}

							} else if (String.valueOf(
									row1.getString("PORT_CHARGE_TYPE")).equals(
									"PILOTAGE-IN")
									&& DayOverArrival.trim().endsWith("FRIDAY")
									&& bean.getPortCode().trim()
											.equals("BHBAH")) {

								total = total + value + value * 25 / 100;
								totalUSD = totalUSD
										+ ((value + value * 25 / 100) / exchangeRate);
								if (CommonUtil.convertNullEmpty(
										row1.getString("service_tax_Calc"))
										.equals("Y")) {
									serviceTax = serviceTax + value + value
											* 25 / 100;
									serviceTaxUSD = serviceTaxUSD
											+ ((value + value * 25 / 100) / exchangeRate);
								}

							} else if (String.valueOf(
									row1.getString("PORT_CHARGE_TYPE")).equals(
									"PILOTAGE-OUT")
									&& DayOverSailed.trim().endsWith("FRIDAY")
									&& bean.getPortCode().trim()
											.equals("BHBAH")) {
								total = total + value + value * 25 / 100;
								totalUSD = totalUSD
										+ ((value + value * 25 / 100) / exchangeRate);
								if (CommonUtil.convertNullEmpty(
										row1.getString("service_tax_Calc"))
										.equals("Y")) {
									serviceTax = serviceTax + value + value
											* 25 / 100;
									serviceTaxUSD = serviceTaxUSD
											+ ((value + value * 25 / 100) / exchangeRate);
								}
							} else {
								if (String.valueOf(
										row1.getString("PORT_CHARGE_TYPE"))
										.equals("PORT DUES")
										&& (bean.getPortCode().trim()
												.equals("AEJE1")
												|| bean.getPortCode().trim()
														.equals("AEJE2") || bean
												.getPortCode().trim()
												.equals("AEJE3")) && nodays > 3) {
									double first = 0.1 * bean.getGRT();
									double f = 0.2 * bean.getGRT();
									double day = nodays - 3;
									first = first * day;
									value = f + first;

									total = total + value;
									totalUSD = totalUSD
											+ (value / exchangeRate);
									if (CommonUtil.convertNullEmpty(
											row1.getString("service_tax_Calc"))
											.equals("Y")) {
										serviceTax = serviceTax + value;

										serviceTaxUSD = serviceTaxUSD
												+ (value / exchangeRate);
									}
								} else if (String.valueOf(
										row1.getString("PORT_CHARGE_TYPE"))
										.equals("PORT DUES")
										&& (bean.getPortCode().trim()
												.equals("OMSOH"))
										&& bean.getNODAY() > 3) {
									value = value + (0.004235 * bean.getGRT())
											* (bean.getNODAY() - 3);
									total = total + value;
									totalUSD = totalUSD
											+ (value / exchangeRate);
									if (CommonUtil.convertNullEmpty(
											row1.getString("service_tax_Calc"))
											.equals("Y")) {
										serviceTax = serviceTax + value;
										serviceTaxUSD = serviceTaxUSD
												+ (value / exchangeRate);
									}
								} else {
									total = total + value;
									totalUSD = totalUSD
											+ (value / exchangeRate);
									if (CommonUtil.convertNullEmpty(
											row1.getString("service_tax_Calc"))
											.equals("Y")) {
										serviceTax = serviceTax + value;
										serviceTaxUSD = serviceTaxUSD
												+ (value / exchangeRate);
									}
									if (bean.getPortCode().equals("AEKHL")
											&& (String
													.valueOf(
															row1.getString("PORT_CHARGE_TYPE"))
													.equalsIgnoreCase(
															"HATCH COVER COST") || String
													.valueOf(
															row1.getString("PORT_CHARGE_TYPE"))
													.equalsIgnoreCase(
															"GEAR BOX SHIFTING"))) {
										khftotal = khftotal + value;

										khftotalUSD = khftotalUSD
												+ (value / exchangeRate);
									}
								}

							}

						}

					}

					System.out.println("row1.getString(ORT_CHARGE_TYPE)"
							+ row1.getString("PORT_CHARGE_TYPE") + "value--"
							+ value);
					row2.close();
					rows2.close();
					row2.close();
					rows2.close();
				}
			}
			row1.close();
			rows1.close();
			serviceTax = serviceTax * bean.getServiceTax() / 100;
			serviceTaxUSD = serviceTaxUSD * bean.getServiceTax() / 100;

			totalUSD = totalUSD + serviceTaxUSD;

			total = total + serviceTax;

			if (bean.getPortCode().equals("AEJE1")
					|| bean.getPortCode().equals("AEJE2")
					|| bean.getPortCode().equals("AEJE3")) {
				total = Math.round(total);
				totalUSD = Math.round(total / 3.67);
			} else if (bean.getPortCode().equals("SADMM")
					|| bean.getPortCode().equals("SAJUB")) {
				total = CommonUtil.truncateDecimal(total, 2).doubleValue();
				totalUSD = CommonUtil.truncateDecimal(total / 3.75, 2)
						.doubleValue();

			} else if (bean.getPortCode().equals("BHBAH")) {
				total = CommonUtil.truncateDecimal(total, 2).doubleValue();
				totalUSD = CommonUtil.truncateDecimal(totalUSD, 2)
						.doubleValue();
			} else {
				total = CommonUtil.truncateDecimal(total, 2).doubleValue();
				totalUSD = CommonUtil.truncateDecimal(totalUSD, 2)
						.doubleValue();

			}

			if (bean.getPortCode().equals("AEKHL") && total > 11100) {
				total = 11100 + khftotal;

				totalUSD = total / 3.67;

				total = CommonUtil.truncateDecimal(total, 2).doubleValue();
				totalUSD = CommonUtil.truncateDecimal(totalUSD, 2)
						.doubleValue();
			}

			bean.setTotalAmount(total);
			bean.setTotalAmountUSD(totalUSD);
			System.out.println("bean.getPortCode()--total" + total);
			System.out.println("bean.getPortCode()--totalUSD" + totalUSD);
		} catch (Exception e) {
			e.printStackTrace();

		}

		return bean;

	}

	public PortTariffDetailsBean getUqrIQSKPorttariff(PortTariffDetailsBean bean) {

		try {
			double GRT = bean.getGRT();
			double value = 0.0;

			String DayOverArrival = "";
			String DayOverSailed = "";
			String chargeDetails = "";
			String calculation = "";
			String SaliedNUmber = "";

			int j = 0;

			PreparedStatement overRow = connection
					.prepareStatement(CALC_OVER_TIME);

			overRow.setString(1, bean.getBerthedDate());
			overRow.setString(2, bean.getDepartureDate());
			overRow.setString(3, bean.getDepartureDate());
			overRow.setString(4, bean.getBerthedDate());

			ResultSet row1 = overRow.executeQuery();
			while (row1.next()) {

				DayOverArrival = String.valueOf(row1.getString("ArrivalDay"));
				DayOverSailed = String.valueOf(row1.getString("SaliedDay"));
				SaliedNUmber = String.valueOf(row1.getString("SaliedNUmber"));
			}
			row1.close();
			overRow.close();
			double total = 0.0;
			double serviceTax = 0.0;
			double totalUSD = 0.0;

			double serviceTaxUSD = 0.0;
			PreparedStatement rows1 = connection
					.prepareStatement(GET_CHARGETYPE_NEW);

			rows1.setString(1, bean.getPortCode());
			rows1.setString(2, bean.getDepartureDate());

			row1 = rows1.executeQuery();
			while (row1.next()) {

				double exchangeRate = 1;

				PreparedStatement rowsex = connection.prepareStatement(GETEXCHANGE_SALINGDATE);
				rowsex.setString(1,String.valueOf(row1.getString("CURRENCY_CODE")));
				rowsex.setString(2, bean.getDepartureDate());

				ResultSet rows = rowsex.executeQuery();
				while (rows.next()) {

					exchangeRate = Double.parseDouble(String.valueOf(rows
							.getString("value")));
					BigDecimal num = CommonUtil
							.truncateDecimal(exchangeRate, 2);
					exchangeRate = num.doubleValue();
				}

				rows.close();
				rowsex.close();
				if (String.valueOf(row1.getString("CURRENCY_CODE")).trim()
						.equals("SRL")) {
					exchangeRate = 3.75;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("AED")
						|| String.valueOf(row1.getString("CURRENCY_CODE"))
								.trim().equals("ABU")) {
					exchangeRate = 3.67;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("BHD")) {
					exchangeRate = 0.377;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("PKR")) {
					exchangeRate = 100.513;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("ORL")) {
					exchangeRate = 0.38;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("KWD")) {
					exchangeRate = 0.28;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("PKR")) {
					exchangeRate = 100.513;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("IDR")) {
					exchangeRate = 1180;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("IRS")) {
					exchangeRate = 63.13;
				} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
						.trim().equals("ORL")) {
					exchangeRate = 0.38;
				}


					value = 0.0;

					chargeDetails = "";
					calculation = "";

					boolean chargeFlag = true;

					String type = "";
					PreparedStatement rows2 = connection.prepareStatement(GET_RATEPRICE_NEW);

					rows2.setInt(1,Integer.parseInt(row1.getString("PORT_TARIFF_SK")));

					ResultSet row2 = rows2.executeQuery();
					while (row2.next()) {


						type = String.valueOf(row2.getString("Type"));
						if (String.valueOf(row2.getString("Type")).trim()
								.equalsIgnoreCase("slab")) {

							if (chargeFlag) {

								if (Double.parseDouble(String.valueOf(row2
										.getString("RANGE_FROM"))) >= GRT
										|| Double.parseDouble(String.valueOf(row2.getString("RANGE_TO"))) >= GRT) {

									value = Double.parseDouble(String.valueOf(row2
													.getString("CHARGE_PER_UNIT")));
									int nodays = (int) getSlabonvalues(bean,
											"NODAY", bean.getPortCode());

									double value1=0.0;
									double value2=0.0;
									if (String.valueOf(row2
											.getString("SLAB_ON1")) != null
											&& !String.valueOf(
													row2.getString("SLAB_ON1"))
													.equalsIgnoreCase("null")  && !String.valueOf(row2.getString("SLAB_ON1")).isEmpty()) {
										double chargevaule = CommonUtil
												.isNumeric(String.valueOf(row2
														.getString("SLAB_ON1"))) ? Double
												.parseDouble(String.valueOf(row2
														.getString("SLAB_ON1")))
												: getSlabonvalues(
														bean,
														String.valueOf(row2
																.getString("SLAB_ON1")),
														bean.getPortCode());

										value = value * chargevaule;
									}

									if (String.valueOf(row2
											.getString("SLAB_ON2")) != null
											&& !String.valueOf(
													row2.getString("SLAB_ON2"))
													.equalsIgnoreCase("null")  && !String.valueOf(row2.getString("SLAB_ON2")).isEmpty()
											&& String.valueOf(row2
													.getString("Operation1")) != null
											&& !String
													.valueOf(
															row2.getString("Operation1"))
													.equalsIgnoreCase("null")  && !String.valueOf(row2.getString("Operation1")).isEmpty()) {
										double chargevaule = CommonUtil
												.isNumeric(String.valueOf(row2
														.getString("SLAB_ON2"))) ? Double
												.parseDouble(String.valueOf(row2
														.getString("SLAB_ON2")))
												: getSlabonvalues(
														bean,
														String.valueOf(row2
																.getString("SLAB_ON2")),
														bean.getPortCode());

										if (String
												.valueOf(
														row2.getString("Operation1"))
												.trim().equalsIgnoreCase("+"))
											value = value + chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation1"))
												.trim().equalsIgnoreCase("*"))
											value = value * chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation1"))
												.trim().equalsIgnoreCase("-"))
											value = value - chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation1"))
												.trim().equalsIgnoreCase("/"))
											value = value / chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation1"))
												.trim().equalsIgnoreCase("%"))
											value = value % chargevaule;

									}

									if (String.valueOf(row2
											.getString("SLAB_ON3")) != null
											&& !String.valueOf(
													row2.getString("SLAB_ON3"))
													.equalsIgnoreCase("null")  && !String.valueOf(row2.getString("SLAB_ON3")).isEmpty()
											&& String.valueOf(row2
													.getString("Operation3")) != null
											&& !String
													.valueOf(
															row2.getString("Operation3"))
													.equalsIgnoreCase("null")  && !String.valueOf(row2.getString("Operation3")).isEmpty()) {
										double chargevaule = CommonUtil
												.isNumeric(String.valueOf(row2
														.getString("SLAB_ON3"))) ? Double
												.parseDouble(String.valueOf(row2
														.getString("SLAB_ON3")))
												: getSlabonvalues(
														bean,
														String.valueOf(row2
																.getString("SLAB_ON3")),
														bean.getPortCode());

										if (String
												.valueOf(
														row2.getString("Operation3"))
												.trim().equalsIgnoreCase("+"))
											value = value + chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation3"))
												.trim().equalsIgnoreCase("*"))
											value = value * chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation3"))
												.trim().equalsIgnoreCase("-"))
											value = value - chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation3"))
												.trim().equalsIgnoreCase("/"))
											value = value / chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation3"))
												.trim().equalsIgnoreCase("%"))
											value = value % chargevaule;

									}

									String prevPort = "";
									String nextPort = "";
									String nextberthno="";
									PreparedStatement pervrow = connection
											.prepareStatement(CHECKING_PERVIOUS_NEXT_PORT);
									pervrow.setString(1, bean.getVoyageCode());
									pervrow.setString(2, String.valueOf(Integer
											.parseInt(bean.getPortseq()) - 1));
									ResultSet prev = pervrow.executeQuery();
									while (prev.next()) {
										prevPort = String.valueOf(prev
												.getString("to_PORT"));
									}

									prev.close();
									pervrow.close();

									PreparedStatement nextrow = connection
											.prepareStatement(CHECKING_PERVIOUS_NEXT_PORT);
									nextrow.setString(1, bean.getVoyageCode());
									nextrow.setString(2, String.valueOf(Integer
											.parseInt(bean.getPortseq()) + 1));
									ResultSet next = nextrow.executeQuery();
									while (next.next()) {
										nextPort = String.valueOf(next
												.getString("to_PORT"));
									}

									next.close();
									nextrow.close();

									if(String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("LOCAL AGENCY FEE")){
										double chargevaule1 = getSlabonvalues(
														bean,
														"LADEN",
														bean.getPortCode());

										double chargevaule2 = getSlabonvalues(
												bean,
												"EMPTY",
												bean.getPortCode());

										value = (Double.parseDouble(String.valueOf(row2
												.getString("CHARGE_PER_UNIT")))*chargevaule1) + (5*chargevaule2);
									}

									if ((String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("IPA MARINE DUES")
											|| String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("COMMUNICATION")
											|| String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("STATE AGENCY")
											|| String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("SUNDRIES TO PORT")
											|| String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("SUNDRIES TO MARINE") ||  String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("CUSTOMS SUPERVISION") 	)
											&& (prevPort.trim().equals("UQR") || prevPort.trim().equals("IQSS")  || prevPort.trim().equals("IQSK")
													 || prevPort.trim().equals("IQSG")  || prevPort.trim().equals("ICT")  || prevPort.trim().equals("IQSP"))) {

										total = total + 0;

										totalUSD = totalUSD
												+ (0);
									}else if ((String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("SHIFTING CHARGES") ||  String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("SUNDRIES FOR SHIFTING"))
											&& (!prevPort.trim().equals("UQR") && !prevPort.trim().equals("IQSS")  && !prevPort.trim().equals("IQSK")
													 && !prevPort.trim().equals("IQSG")  && !prevPort.trim().equals("ICT")  && !prevPort.trim().equals("IQSP"))) {

										total = total + 0;

										totalUSD = totalUSD
												+ (0);
									}else if ((String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("SHIFTING CHARGES")  || String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("HATCH COVER COST")
											|| String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("BERTHING DUES") || String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("GEAR BOX CHARGES")
											 || String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("SUNDRIES FOR SHIFTING"))
											&& (nextPort.trim().equals("UQR") || nextPort.trim().equals("IQSS")  || nextPort.trim().equals("IQSK")
													 || nextPort.trim().equals("IQSG")  || nextPort.trim().equals("ICT")  || nextPort.trim().equals("IQSP")) && bean.getBerthNo().equals(nextberthno)) {

										total = total + 0;

										totalUSD = totalUSD
												+ (0);
									}
								 else {

									 total = total + value;
										totalUSD = totalUSD
												+ (value / exchangeRate);
										if (CommonUtil
												.convertNullEmpty(
														row1.getString("service_tax_Calc"))
												.equals("Y")) {
											serviceTax = serviceTax + value;
											serviceTaxUSD = serviceTaxUSD
													+ (value / exchangeRate);
										}
								 }

									chargeFlag = false;

								}

							}

						} else if (String.valueOf(row2.getString("Type"))
								.trim().equalsIgnoreCase("increamental")) {

							if (chargeFlag) {

								if (Double.parseDouble(String.valueOf(row2
										.getString("RANGE_FROM"))) >= GRT
										|| Double
												.parseDouble(String.valueOf(row2
														.getString("RANGE_TO"))) >= GRT) {
									double previousValue = 0;
									double calculateIncremental = 0;
									String calIncrt = "";
									PreparedStatement incrrow = connection
											.prepareStatement(GET_RATEPRICE_NEW_INCREAMENTAL);

									incrrow.setInt(1, Integer.parseInt(row1
											.getString("PORT_TARIFF_SK")));
									incrrow.setDouble(2, bean.getGRT());
									ResultSet incrrowrow2 = incrrow
											.executeQuery();
									while (incrrowrow2.next()) {

										if (Double
												.parseDouble(String.valueOf(incrrowrow2
														.getString("RANGE_FROM"))) == 0) {

											previousValue = Double
													.parseDouble(String
															.valueOf(incrrowrow2
																	.getString("CHARGE_PER_UNIT")));
											calIncrt = calIncrt
													+ String.valueOf(incrrowrow2
															.getString("RANGE_TO"))
													+ "*" + previousValue;
											calculateIncremental = calculateIncremental
													+ Double.parseDouble(String
															.valueOf(incrrowrow2
																	.getString("RANGE_TO")))
													* previousValue;
										} else {
											previousValue = Double
													.parseDouble(String
															.valueOf(incrrowrow2
																	.getString("CHARGE_PER_UNIT")));

											calculateIncremental = calculateIncremental
													+ ((Double
															.parseDouble(String
																	.valueOf(incrrowrow2
																			.getString("RANGE_TO")))) - (Double
															.parseDouble(String
																	.valueOf(incrrowrow2
																			.getString("RANGE_FROM"))) - 1))
													* previousValue;

										}

										if (String.valueOf(incrrowrow2
												.getString("SLAB_ON2")) != null
												&& !String
														.valueOf(
																incrrowrow2
																		.getString("SLAB_ON2"))
														.equalsIgnoreCase(
																"null")  && !String.valueOf(row2.getString("SLAB_ON2")).isEmpty()
												&& String
														.valueOf(incrrowrow2
																.getString("Operation1")) != null
												&& !String
														.valueOf(
																incrrowrow2
																		.getString("Operation1"))
														.equalsIgnoreCase(
																"null")  && !String.valueOf(row2.getString("Operation1")).isEmpty()) {
											double chargevaule = CommonUtil
													.isNumeric(String
															.valueOf(incrrowrow2
																	.getString("SLAB_ON2"))) ? Double
													.parseDouble(String
															.valueOf(incrrowrow2
																	.getString("SLAB_ON2")))
													: getSlabonvalues(
															bean,
															String.valueOf(incrrowrow2
																	.getString("SLAB_ON2")),
															bean.getPortCode());

											if (String
													.valueOf(
															incrrowrow2
																	.getString("Operation1"))
													.trim()
													.equalsIgnoreCase("+"))
												calculateIncremental = calculateIncremental
														+ chargevaule;

											if (String
													.valueOf(
															incrrowrow2
																	.getString("Operation1"))
													.trim()
													.equalsIgnoreCase("*"))
												calculateIncremental = calculateIncremental
														* chargevaule;

											if (String
													.valueOf(
															incrrowrow2
																	.getString("Operation1"))
													.trim()
													.equalsIgnoreCase("-"))
												calculateIncremental = calculateIncremental
														- chargevaule;

											if (String
													.valueOf(
															incrrowrow2
																	.getString("Operation1"))
													.trim()
													.equalsIgnoreCase("/"))
												calculateIncremental = calculateIncremental
														/ chargevaule;

											if (String
													.valueOf(
															incrrowrow2
																	.getString("Operation1"))
													.trim()
													.equalsIgnoreCase("%"))
												calculateIncremental = calculateIncremental
														% chargevaule;

										}

									}
									incrrowrow2.close();
									incrrow.close();

									value = Double
											.parseDouble(String.valueOf(row2
													.getString("CHARGE_PER_UNIT")));

									double diff = bean.getGRT()
											- (Double
													.parseDouble(String.valueOf(row2
															.getString("RANGE_FROM"))) - 1);
									value = value * diff;

									if (String.valueOf(row2
											.getString("SLAB_ON2")) != null
											&& !String.valueOf(
													row2.getString("SLAB_ON2"))
													.equalsIgnoreCase("null") && !String.valueOf(row2.getString("SLAB_ON2")).isEmpty()
											&& String.valueOf(row2
													.getString("Operation1")) != null
											&& !String
													.valueOf(
															row2.getString("Operation1"))
													.equalsIgnoreCase("null") && !String.valueOf(row2.getString("Operation1")).isEmpty()) {
										double chargevaule = CommonUtil
												.isNumeric(String.valueOf(row2
														.getString("SLAB_ON2"))) ? Double
												.parseDouble(String.valueOf(row2
														.getString("SLAB_ON2")))
												: getSlabonvalues(
														bean,
														String.valueOf(row2
																.getString("SLAB_ON2")),
														bean.getPortCode());

										if (String
												.valueOf(
														row2.getString("Operation1"))
												.trim().equalsIgnoreCase("+"))
											value = value + chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation1"))
												.trim().equalsIgnoreCase("*"))
											value = value * chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation1"))
												.trim().equalsIgnoreCase("-"))
											value = value - chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation1"))
												.trim().equalsIgnoreCase("/"))
											value = value / chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation1"))
												.trim().equalsIgnoreCase("%"))
											value = value % chargevaule;

									}

									String prevPort = "";
									String nextPort = "";
									String nextberthno="";
									PreparedStatement pervrow = connection
											.prepareStatement(CHECKING_PERVIOUS_NEXT_PORT);
									pervrow.setString(1, bean.getVoyageCode());
									pervrow.setString(2, String.valueOf(Integer
											.parseInt(bean.getPortseq()) - 1));
									ResultSet prev = pervrow.executeQuery();
									while (prev.next()) {
										prevPort = String.valueOf(prev
												.getString("to_PORT"));
									}

									prev.close();
									pervrow.close();

									PreparedStatement nextrow = connection
											.prepareStatement(CHECKING_PERVIOUS_NEXT_PORT);
									nextrow.setString(1, bean.getVoyageCode());
									nextrow.setString(2, String.valueOf(Integer
											.parseInt(bean.getPortseq()) + 1));
									ResultSet next = nextrow.executeQuery();
									while (next.next()) {
										nextPort = String.valueOf(next
												.getString("to_PORT"));
										nextberthno=	String.valueOf(next.getString("berth_no"));
									}

									next.close();
									nextrow.close();


									if ((String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("IPA MARINE DUES")
											|| String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("COMMUNICATION")
											|| String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("STATE AGENCY")
											|| String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("SUNDRIES TO PORT")
											|| String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("SUNDRIES TO MARINE") ||  String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("CUSTOMS SUPERVISION") 	)
											&& (prevPort.trim().equals("UQR") || prevPort.trim().equals("IQSS")  || prevPort.trim().equals("IQSK")
													 || prevPort.trim().equals("IQSG")  || prevPort.trim().equals("ICT")  || prevPort.trim().equals("IQSP"))) {

										total = total + 0;

										totalUSD = totalUSD
												+ (0);
									}else if ((String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("SHIFTING CHARGES") ||  String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("SUNDRIES FOR SHIFTING"))
											&& (!prevPort.trim().equals("UQR") && !prevPort.trim().equals("IQSS")  && !prevPort.trim().equals("IQSK")
													 && !prevPort.trim().equals("IQSG")  && !prevPort.trim().equals("ICT")  && !prevPort.trim().equals("IQSP"))) {

										total = total + 0;

										totalUSD = totalUSD
												+ (0);
									}else if ((String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("SHIFTING CHARGES")  || String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("HATCH COVER COST")
											|| String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("BERTHING DUES") || String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("GEAR BOX CHARGES")
											 || String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("SUNDRIES FOR SHIFTING"))
											&& (nextPort.trim().equals("UQR") || nextPort.trim().equals("IQSS")  || nextPort.trim().equals("IQSK")
													 || nextPort.trim().equals("IQSG")  || nextPort.trim().equals("ICT")  || nextPort.trim().equals("IQSP")) && bean.getBerthNo().equals(nextberthno)) {

										total = total + 0;

										totalUSD = totalUSD
												+ (0);
									}
									else{
										total = total + value;
										totalUSD = totalUSD
												+ (value / exchangeRate);
										if (CommonUtil
												.convertNullEmpty(
														row1.getString("service_tax_Calc"))
												.equals("Y")) {
											serviceTax = serviceTax + value;
											serviceTaxUSD = serviceTaxUSD
													+ (value / exchangeRate);
										}
									}


									chargeFlag = false;

								}

							}

						} else if (String.valueOf(row2.getString("Type"))
								.trim().equalsIgnoreCase("flat")) {

							value = Double.parseDouble(String.valueOf(row2
									.getString("CHARGE_PER_UNIT")));

							int nodays = (int) getSlabonvalues(bean, "NODAY",
									bean.getPortCode());

							if (String.valueOf(row2.getString("SLAB_ON1")) != null
									&& !String.valueOf(
											row2.getString("SLAB_ON1"))
											.equalsIgnoreCase("null") && !String.valueOf(row2.getString("SLAB_ON1")).isEmpty()
									&& String.valueOf(row2
											.getString("SLAB_ON2")) != null
									&& !String.valueOf(
											row2.getString("SLAB_ON2"))
											.equalsIgnoreCase("null") && !String.valueOf(row2.getString("SLAB_ON2")).isEmpty()
									&& String.valueOf(row2
											.getString("Operation2")) != null
									&& !String.valueOf(
											row2.getString("Operation2"))
											.equalsIgnoreCase("null") && !String.valueOf(row2.getString("Operation2")).isEmpty()
									&& String.valueOf(row2
											.getString("Operation1")) != null
									&& !String.valueOf(
											row2.getString("Operation1"))
											.equalsIgnoreCase("null")  && !String.valueOf(row2.getString("Operation1")).isEmpty()) {

								double chargevaule = CommonUtil
										.isNumeric(String.valueOf(row2
												.getString("SLAB_ON1"))) ? Double
										.parseDouble(String.valueOf(row2
												.getString("SLAB_ON1")))
										: getSlabonvalues(
												bean,
												String.valueOf(row2
														.getString("SLAB_ON1")),
												bean.getPortCode());

								double chargevale2 = CommonUtil
										.isNumeric(String.valueOf(row2
												.getString("SLAB_ON2"))) ? Double
										.parseDouble(String.valueOf(row2
												.getString("SLAB_ON2")))
										: getSlabonvalues(
												bean,
												String.valueOf(row2
														.getString("SLAB_ON2")),
												bean.getPortCode());

								if (String
										.valueOf(row2.getString("Operation2"))
										.trim().equalsIgnoreCase("+"))
									value = chargevaule + chargevale2;

								if (String
										.valueOf(row2.getString("Operation2"))
										.trim().equalsIgnoreCase("*"))
									value = chargevaule * chargevale2;

								if (String
										.valueOf(row2.getString("Operation2"))
										.trim().equalsIgnoreCase("-"))
									value = chargevaule - chargevale2;

								if (String
										.valueOf(row2.getString("Operation2"))
										.trim().equalsIgnoreCase("/"))
									value = chargevaule / chargevale2;

								if (String
										.valueOf(row2.getString("Operation2"))
										.trim().equalsIgnoreCase("%"))
									value = chargevaule % chargevale2;

								if (String
										.valueOf(row2.getString("Operation1"))
										.trim().equalsIgnoreCase("+"))
									value = Double
											.parseDouble(String.valueOf(row2
													.getString("CHARGE_PER_UNIT")))
											+ value;

								if (String
										.valueOf(row2.getString("Operation1"))
										.trim().equalsIgnoreCase("*"))
									value = Double
											.parseDouble(String.valueOf(row2
													.getString("CHARGE_PER_UNIT")))
											* value;

								if (String
										.valueOf(row2.getString("Operation1"))
										.trim().equalsIgnoreCase("-"))
									value = Double
											.parseDouble(String.valueOf(row2
													.getString("CHARGE_PER_UNIT")))
											- value;

								if (String
										.valueOf(row2.getString("Operation1"))
										.trim().equalsIgnoreCase("/"))
									value = Double
											.parseDouble(String.valueOf(row2
													.getString("CHARGE_PER_UNIT")))
											/ value;

								if (String
										.valueOf(row2.getString("Operation1"))
										.trim().equalsIgnoreCase("%"))
									value = Double
											.parseDouble(String.valueOf(row2
													.getString("CHARGE_PER_UNIT")))
											% value;

							} else if (String.valueOf(row2
									.getString("SLAB_ON1")) != null
									&& !String.valueOf(
											row2.getString("SLAB_ON1"))
											.equalsIgnoreCase("null") && !String.valueOf(row2.getString("SLAB_ON1")).isEmpty()
									&& String.valueOf(row2
											.getString("Operation1")) != null
									&& !String.valueOf(
											row2.getString("Operation1"))
											.equalsIgnoreCase("null") &&  !String.valueOf(row2.getString("SLAB_ON1")).isEmpty()) {
								double chargevaule = CommonUtil
										.isNumeric(String.valueOf(row2
												.getString("SLAB_ON1"))) ? Double
										.parseDouble(String.valueOf(row2
												.getString("SLAB_ON1")))
										: getSlabonvalues(
												bean,
												String.valueOf(row2
														.getString("SLAB_ON1")),
												bean.getPortCode());

								value = chargevaule;

								if (String
										.valueOf(row2.getString("Operation1"))
										.trim().equalsIgnoreCase("+"))
									value = Double
											.parseDouble(String.valueOf(row2
													.getString("CHARGE_PER_UNIT")))
											+ value;

								if (String
										.valueOf(row2.getString("Operation1"))
										.trim().equalsIgnoreCase("*"))
									value = Double
											.parseDouble(String.valueOf(row2
													.getString("CHARGE_PER_UNIT")))
											* value;

								if (String
										.valueOf(row2.getString("Operation1"))
										.trim().equalsIgnoreCase("-"))
									value = Double
											.parseDouble(String.valueOf(row2
													.getString("CHARGE_PER_UNIT")))
											- value;

								if (String
										.valueOf(row2.getString("Operation1"))
										.trim().equalsIgnoreCase("/"))
									value = Double
											.parseDouble(String.valueOf(row2
													.getString("CHARGE_PER_UNIT")))
											/ value;

								if (String.valueOf(row2.getString("Operation1"))
										.trim().equalsIgnoreCase("%"))
									value = Double
											.parseDouble(String.valueOf(row2
													.getString("CHARGE_PER_UNIT")))
											% value;

							}

							String prevPort = "";
							String nextPort = "";
							String nextberthno="";
							PreparedStatement pervrow = connection
									.prepareStatement(CHECKING_PERVIOUS_NEXT_PORT);
							pervrow.setString(1, bean.getVoyageCode());
							pervrow.setString(2, String.valueOf(Integer
									.parseInt(bean.getPortseq()) - 1));
							ResultSet prev = pervrow.executeQuery();
							while (prev.next()) {
								prevPort = String.valueOf(prev
										.getString("to_PORT"));
							}

							prev.close();
							pervrow.close();

							PreparedStatement nextrow = connection
									.prepareStatement(CHECKING_PERVIOUS_NEXT_PORT);
							nextrow.setString(1, bean.getVoyageCode());
							nextrow.setString(2, String.valueOf(Integer
									.parseInt(bean.getPortseq()) + 1));
							ResultSet next = nextrow.executeQuery();
							while (next.next()) {
								nextPort = String.valueOf(next
										.getString("to_PORT"));
								nextberthno= String.valueOf(next.getString("berth_no"));
							}

							next.close();
							nextrow.close();

							if ((String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("IPA MARINE DUES")
									|| String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("COMMUNICATION")
									|| String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("STATE AGENCY")
									|| String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("SUNDRIES TO PORT")
									|| String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("SUNDRIES TO MARINE") ||  String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("CUSTOMS SUPERVISION") 	)
									&& (prevPort.trim().equals("UQR") || prevPort.trim().equals("IQSS")  || prevPort.trim().equals("IQSK")
											 || prevPort.trim().equals("IQSG")  || prevPort.trim().equals("ICT")  || prevPort.trim().equals("IQSP"))) {

								total = total + 0;

								totalUSD = totalUSD
										+ (0);
							}else if ((String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("SHIFTING CHARGES") ||  String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("SUNDRIES FOR SHIFTING"))
									&& (!prevPort.trim().equals("UQR") && !prevPort.trim().equals("IQSS")  && !prevPort.trim().equals("IQSK")
											 && !prevPort.trim().equals("IQSG")  && !prevPort.trim().equals("ICT")  && !prevPort.trim().equals("IQSP"))) {

								total = total + 0;

								totalUSD = totalUSD
										+ (0);
							}else if ((String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("SHIFTING CHARGES")  || String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("HATCH COVER COST")
									|| String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("BERTHING DUES") || String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("GEAR BOX CHARGES")
									 || String.valueOf(row1.getString("PORT_CHARGE_TYPE")).trim().equals("SUNDRIES FOR SHIFTING"))
									&& (nextPort.trim().equals("UQR") || nextPort.trim().equals("IQSS")  || nextPort.trim().equals("IQSK")
											 || nextPort.trim().equals("IQSG")  || nextPort.trim().equals("ICT")  || nextPort.trim().equals("IQSP")) && bean.getBerthNo().equals(nextberthno)) {

								total = total + 0;

								totalUSD = totalUSD
										+ (0);
							}

 else {total = total + value;
	totalUSD = totalUSD
			+ (value / exchangeRate);
	if (CommonUtil.convertNullEmpty(
			row1.getString("service_tax_Calc"))
			.equals("Y")) {
		serviceTax = serviceTax + value;
		serviceTaxUSD = serviceTaxUSD
				+ (value / exchangeRate);
	}
}

						}


						System.out.println("row1.getString(ORT_CHARGE_TYPE)"
								+ row1.getString("PORT_CHARGE_TYPE") + "value--"
								+ value);

				}
					row2.close();
					rows2.close();
					row2.close();
					rows2.close();

			}
			row1.close();
			rows1.close();
			serviceTax = serviceTax * bean.getServiceTax() / 100;
			serviceTaxUSD = serviceTaxUSD * bean.getServiceTax() / 100;

			totalUSD = totalUSD + serviceTaxUSD;

			total = total + serviceTax;


				total = CommonUtil.truncateDecimal(total, 2).doubleValue();
				totalUSD = CommonUtil.truncateDecimal(totalUSD, 2)
						.doubleValue();





			bean.setTotalAmount(total);
			bean.setTotalAmountUSD(totalUSD);
			System.out.println(bean.getPortCode()+"--total" + total);
			System.out.println(bean.getPortCode()+"--totalUSD" + totalUSD);
		} catch (Exception e) {
			e.printStackTrace();

		}

		return bean;
	}

	public PortTariffDetailsBean getSHBSHKPorttariff(PortTariffDetailsBean bean) {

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

			PreparedStatement overRow = connection
					.prepareStatement(CALC_OVER_TIME);

			overRow.setString(1, bean.getBerthedDate());
			overRow.setString(2, bean.getDepartureDate());
			overRow.setString(3, bean.getDepartureDate());
			overRow.setString(4, bean.getBerthedDate());
			System.out.println(bean.getBerthedDate() + "--"
					+ bean.getDepartureDate());

			ResultSet row1 = overRow.executeQuery();
			while (row1.next()) {
				DayOverArrival = String.valueOf(row1.getString("ArrivalDay"));
				DayOverSailed = String.valueOf(row1.getString("SaliedDay"));
				SaliedNUmber = String.valueOf(row1.getString("SaliedNUmber"));

			}
			row1.close();
			overRow.close();

			double total = 0.0;
			double serviceTax = 0.0;
			double totalUSD = 0.0;
			double serviceTaxUSD = 0.0;

			PreparedStatement rows1 = connection
					.prepareStatement(GET_CHARGETYPE_NEW);

			rows1.setString(1, bean.getPortCode());
			rows1.setString(2, bean.getDepartureDate());

			row1 = rows1.executeQuery();
			while (row1.next()) {

				if (Integer.parseInt(bean.getTotalDaysFromArrival()) >= 80
						&& (bean.getPortCode().trim().equalsIgnoreCase("INPAV") || bean
								.getPortCode().trim().equalsIgnoreCase("INCOK"))
						&& String.valueOf(row1.getString("PORT_CHARGE_TYPE"))
								.equals("PORT DUES")) {
				} else {
					value = 0.0;
					PreparedStatement rows2 = connection
							.prepareStatement(GET_RATEPRICE_NEW);

					rows2.setInt(1, row1.getInt("PORT_TARIFF_SK"));

					boolean chargeFlag = true;

					double exchangeRate = 1;

					PreparedStatement rowsex = connection
							.prepareStatement(GETEXCHANGE_SALINGDATE);

					rowsex.setString(1,
							String.valueOf(row1.getString("CURRENCY_CODE")));
					rowsex.setString(2, bean.getDepartureDate());

					ResultSet rows = rowsex.executeQuery();
					while (rows.next()) {

						exchangeRate = Double.parseDouble(String.valueOf(rows
								.getString("value")));
						BigDecimal num = CommonUtil.truncateDecimal(
								exchangeRate, 2);
						exchangeRate = num.doubleValue();
					}

					rows.close();
					rowsex.close();
					if (String.valueOf(row1.getString("CURRENCY_CODE")).trim()
							.equals("SRL")) {
						exchangeRate = 3.75;
					} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
							.trim().equals("AED")
							|| String.valueOf(row1.getString("CURRENCY_CODE"))
									.trim().equals("ABU")) {
						exchangeRate = 3.67;
					} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
							.trim().equals("BHD")) {
						exchangeRate = 0.377;
					} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
							.trim().equals("PKR")) {
						exchangeRate = 100.513;
					} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
							.trim().equals("ORL")) {
						exchangeRate = 0.38;
					} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
							.trim().equals("KWD")) {
						exchangeRate = 0.28;
					} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
							.trim().equals("PKR")) {
						exchangeRate = 100.513;
					} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
							.trim().equals("IDR")) {
						exchangeRate = 1180;
					} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
							.trim().equals("IRS")) {
						exchangeRate = 63.13;
					} else if (String.valueOf(row1.getString("CURRENCY_CODE"))
							.trim().equals("ORL")) {
						exchangeRate = 0.38;
					}
					System.out.println(exchangeRate);

					ResultSet row2 = rows2.executeQuery();
					while (row2.next()) {
						System.out.println("row1.getString(ORT_CHARGE_TYPE)"
								+ row1.getString("PORT_CHARGE_TYPE")
								+ "value--" + value);
						if (String.valueOf(row1.getString("PORT_CHARGE_TYPE"))
								.equals("BERTHING DUES")
								&& bean.getPortCode().equals("KWSAA")) {
							double loa = CommonUtil.isNumeric(bean.getLOA()) ? Double
									.parseDouble(bean.getLOA()) : 100;
							if (bean.getLOA().indexOf("/") != -1) {
								loa = Double.parseDouble(bean.getLOA()
										.substring(0,
												bean.getLOA().indexOf("/")));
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

						}

						if (String.valueOf(row2.getString("Type")).trim()
								.equalsIgnoreCase("slab")) {

							if (chargeFlag) {

								if (Double.parseDouble(String.valueOf(row2
										.getString("RANGE_FROM"))) >= GRT
										|| Double
												.parseDouble(String.valueOf(row2
														.getString("RANGE_TO"))) >= GRT) {
									value = Double
											.parseDouble(String.valueOf(row2
													.getString("CHARGE_PER_UNIT")));

									if (String.valueOf(row2
											.getString("SLAB_ON1")) != null
											&& !String.valueOf(
													row2.getString("SLAB_ON1"))
													.equalsIgnoreCase("null")) {
										double chargevaule = CommonUtil
												.isNumeric(String.valueOf(row2
														.getString("SLAB_ON1"))) ? Double
												.parseDouble(String.valueOf(row2
														.getString("SLAB_ON1")))
												: getSlabonvalues(
														bean,
														String.valueOf(row2
																.getString("SLAB_ON1")),
														bean.getPortCode());

										value = value * chargevaule;
									}

									if (String.valueOf(row2
											.getString("SLAB_ON2")) != null
											&& !String.valueOf(
													row2.getString("SLAB_ON2"))
													.equalsIgnoreCase("null")
											&& String.valueOf(row2
													.getString("Operation1")) != null
											&& !String
													.valueOf(
															row2.getString("Operation1"))
													.equalsIgnoreCase("null")) {
										double chargevaule = CommonUtil
												.isNumeric(String.valueOf(row2
														.getString("SLAB_ON2"))) ? Double
												.parseDouble(String.valueOf(row2
														.getString("SLAB_ON2")))
												: getSlabonvalues(
														bean,
														String.valueOf(row2
																.getString("SLAB_ON2")),
														bean.getPortCode());

										if (String
												.valueOf(
														row2.getString("Operation1"))
												.trim().equalsIgnoreCase("+"))
											value = value + chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation1"))
												.trim().equalsIgnoreCase("*"))
											value = value * chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation1"))
												.trim().equalsIgnoreCase("-"))
											value = value - chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation1"))
												.trim().equalsIgnoreCase("/"))
											value = value / chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation1"))
												.trim().equalsIgnoreCase("%"))
											value = value % chargevaule;

									}

									if (String.valueOf(row2
											.getString("SLAB_ON3")) != null
											&& !String.valueOf(
													row2.getString("SLAB_ON3"))
													.equalsIgnoreCase("null")
											&& String.valueOf(row2
													.getString("Operation3")) != null
											&& !String
													.valueOf(
															row2.getString("Operation3"))
													.equalsIgnoreCase("null")) {
										double chargevaule = CommonUtil
												.isNumeric(String.valueOf(row2
														.getString("SLAB_ON3"))) ? Double
												.parseDouble(String.valueOf(row2
														.getString("SLAB_ON3")))
												: getSlabonvalues(
														bean,
														String.valueOf(row2
																.getString("SLAB_ON3")),
														bean.getPortCode());

										if (String
												.valueOf(
														row2.getString("Operation3"))
												.trim().equalsIgnoreCase("+"))
											value = value + chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation3"))
												.trim().equalsIgnoreCase("*"))
											value = value * chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation3"))
												.trim().equalsIgnoreCase("-"))
											value = value - chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation3"))
												.trim().equalsIgnoreCase("/"))
											value = value / chargevaule;

										if (String
												.valueOf(
														row2.getString("Operation3"))
												.trim().equalsIgnoreCase("%"))
											value = value % chargevaule;

									}

									String prevPort = "";
									String nextPort = "";
									PreparedStatement pervrow = connection
											.prepareStatement(CHECKING_PERVIOUS_NEXT_PORT);
									pervrow.setString(1, bean.getVoyageCode());
									pervrow.setString(2, String.valueOf(Integer
											.parseInt(bean.getPortseq()) - 1));
									ResultSet prev = pervrow.executeQuery();
									while (prev.next()) {
										prevPort = String.valueOf(prev
												.getString("to_PORT"));
									}

									prev.close();
									pervrow.close();

									PreparedStatement nextrow = connection
											.prepareStatement(CHECKING_PERVIOUS_NEXT_PORT);
									nextrow.setString(1, bean.getVoyageCode());
									nextrow.setString(2, String.valueOf(Integer
											.parseInt(bean.getPortseq()) + 1));
									ResultSet next = nextrow.executeQuery();
									while (next.next()) {
										nextPort = String.valueOf(next
												.getString("to_PORT"));
									}

									next.close();
									nextrow.close();

									if (String
											.valueOf(
													row1.getString("PORT_CHARGE_TYPE"))
											.trim().equals("PORT DUES")
											&& (prevPort.trim().equals("KWSWK") || prevPort
													.trim().equals("KWSAA"))) {

										total = total + 0;
										totalUSD = totalUSD + 0;
										if (CommonUtil
												.convertNullEmpty(
														row1.getString("service_tax_Calc"))
												.equals("Y")) {
											serviceTax = serviceTax + 0;
										}
									} else if (String
											.valueOf(
													row1.getString("PORT_CHARGE_TYPE"))
											.trim()
											.equals("PORT CLEARANCE CERTIFICATE")
											&& (nextPort.trim().equals("KWSWK") || nextPort
													.trim().equals("KWSAA"))) {

										total = total + 0;
										total = total + 0;
										if (CommonUtil
												.convertNullEmpty(
														row1.getString("service_tax_Calc"))
												.equals("Y")) {
											serviceTax = serviceTax + 0;
											serviceTaxUSD = serviceTaxUSD + 0;
										}
									} else {

										total = total + value;
										totalUSD = totalUSD
												+ (value / exchangeRate);
										if (CommonUtil
												.convertNullEmpty(
														row1.getString("service_tax_Calc"))
												.equals("Y")) {
											serviceTax = serviceTax + value;
											serviceTaxUSD = serviceTaxUSD
													+ (value / exchangeRate);
										}

									}

									chargeFlag = false;

								}

							}

						} else if (String.valueOf(row2.getString("Type"))
								.trim().equalsIgnoreCase("flat")) {
							System.out.println("no of hrs" + bean.getNOHRS());

							double days = Double
									.parseDouble(SaliedNUmber == null
											|| SaliedNUmber.isEmpty() ? "0.0"
											: SaliedNUmber);

							value = Double.parseDouble(String.valueOf(row2
									.getString("CHARGE_PER_UNIT")));
							if (String.valueOf(
									row1.getString("PORT_CHARGE_TYPE")).equals(
									"BERTHING DUES")
									&& bean.getPortCode().equals("KWSAA")) {

								double loa = CommonUtil
										.isNumeric(bean.getLOA()) ? Double
										.parseDouble(bean.getLOA()) : 100;
								if (bean.getLOA().indexOf("/") != -1) {
									loa = Double
											.parseDouble(bean
													.getLOA()
													.substring(
															0,
															bean.getLOA()
																	.indexOf(
																			"/")));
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

								value = value * Math.round(days + 1);
							} else if (String.valueOf(
									row1.getString("PORT_CHARGE_TYPE")).equals(
									"BERTHING DUES")
									&& bean.getPortCode().equals("KWSWK")) {
								value = value * Math.round(days + 1);
							} else {
								if (String.valueOf(row2.getString("SLAB_ON1")) != null
										&& !String.valueOf(
												row2.getString("SLAB_ON1"))
												.equalsIgnoreCase("null")
										&& String.valueOf(row2
												.getString("SLAB_ON2")) != null
										&& !String.valueOf(
												row2.getString("SLAB_ON2"))
												.equalsIgnoreCase("null")
										&& String.valueOf(row2
												.getString("Operation2")) != null
										&& !String.valueOf(
												row2.getString("Operation2"))
												.equalsIgnoreCase("null")
										&& String.valueOf(row2
												.getString("Operation1")) != null
										&& !String.valueOf(
												row2.getString("Operation1"))
												.equalsIgnoreCase("null")) {

									double chargevaule = CommonUtil
											.isNumeric(String.valueOf(row2
													.getString("SLAB_ON1"))) ? Double
											.parseDouble(String.valueOf(row2
													.getString("SLAB_ON1")))
											: getSlabonvalues(
													bean,
													String.valueOf(row2
															.getString("SLAB_ON1")),
													bean.getPortCode());

									double chargevale2 = CommonUtil
											.isNumeric(String.valueOf(row2
													.getString("SLAB_ON2"))) ? Double
											.parseDouble(String.valueOf(row2
													.getString("SLAB_ON2")))
											: getSlabonvalues(
													bean,
													String.valueOf(row2
															.getString("SLAB_ON2")),
													bean.getPortCode());

									if (String
											.valueOf(
													row2.getString("Operation2"))
											.trim().equalsIgnoreCase("+"))
										value = chargevaule + chargevale2;

									if (String
											.valueOf(
													row2.getString("Operation2"))
											.trim().equalsIgnoreCase("*"))
										value = chargevaule * chargevale2;

									if (String
											.valueOf(
													row2.getString("Operation2"))
											.trim().equalsIgnoreCase("-"))
										value = chargevaule - chargevale2;

									if (String
											.valueOf(
													row2.getString("Operation2"))
											.trim().equalsIgnoreCase("/"))
										value = chargevaule / chargevale2;

									if (String
											.valueOf(
													row2.getString("Operation2"))
											.trim().equalsIgnoreCase("%"))
										value = chargevaule % chargevale2;

									if (String
											.valueOf(
													row2.getString("Operation1"))
											.trim().equalsIgnoreCase("+"))
										value = Double
												.parseDouble(String.valueOf(row2
														.getString("CHARGE_PER_UNIT")))
												+ value;

									if (String
											.valueOf(
													row2.getString("Operation1"))
											.trim().equalsIgnoreCase("*"))
										value = Double
												.parseDouble(String.valueOf(row2
														.getString("CHARGE_PER_UNIT")))
												* value;

									if (String
											.valueOf(
													row2.getString("Operation1"))
											.trim().equalsIgnoreCase("-"))
										value = Double
												.parseDouble(String.valueOf(row2
														.getString("CHARGE_PER_UNIT")))
												- value;

									if (String
											.valueOf(
													row2.getString("Operation1"))
											.trim().equalsIgnoreCase("/"))
										value = Double
												.parseDouble(String.valueOf(row2
														.getString("CHARGE_PER_UNIT")))
												/ value;

									if (String
											.valueOf(
													row2.getString("Operation1"))
											.trim().equalsIgnoreCase("%"))
										value = Double
												.parseDouble(String.valueOf(row2
														.getString("CHARGE_PER_UNIT")))
												% value;

								} else if (String.valueOf(row2
										.getString("SLAB_ON1")) != null
										&& !String.valueOf(
												row2.getString("SLAB_ON1"))
												.equalsIgnoreCase("null")
										&& String.valueOf(row2
												.getString("Operation1")) != null
										&& !String.valueOf(
												row2.getString("Operation1"))
												.equalsIgnoreCase("null")) {
									double chargevaule = CommonUtil
											.isNumeric(String.valueOf(row2
													.getString("SLAB_ON1"))) ? Double
											.parseDouble(String.valueOf(row2
													.getString("SLAB_ON1")))
											: getSlabonvalues(
													bean,
													String.valueOf(row2
															.getString("SLAB_ON1")),
													bean.getPortCode());

									value = chargevaule;

									if (String
											.valueOf(
													row2.getString("Operation1"))
											.trim().equalsIgnoreCase("+"))
										value = Double
												.parseDouble(String.valueOf(row2
														.getString("CHARGE_PER_UNIT")))
												+ value;

									if (String
											.valueOf(
													row2.getString("Operation1"))
											.trim().equalsIgnoreCase("*"))
										value = Double
												.parseDouble(String.valueOf(row2
														.getString("CHARGE_PER_UNIT")))
												* value;

									if (String
											.valueOf(
													row2.getString("Operation1"))
											.trim().equalsIgnoreCase("-"))
										value = Double
												.parseDouble(String.valueOf(row2
														.getString("CHARGE_PER_UNIT")))
												- value;

									if (String
											.valueOf(
													row2.getString("Operation1"))
											.trim().equalsIgnoreCase("/"))
										value = Double
												.parseDouble(String.valueOf(row2
														.getString("CHARGE_PER_UNIT")))
												/ value;

									if (String
											.valueOf(
													row2.getString("Operation1"))
											.trim().equalsIgnoreCase("%"))
										value = Double
												.parseDouble(String.valueOf(row2
														.getString("CHARGE_PER_UNIT")))
												% value;

								}
							}
							String prevPort = "";
							String nextPort = "";

							PreparedStatement pervrow = connection
									.prepareStatement(CHECKING_PERVIOUS_NEXT_PORT);
							pervrow.setString(1, bean.getVoyageCode());
							pervrow.setString(2, String.valueOf(Integer
									.parseInt(bean.getPortseq()) - 1));

							ResultSet prev = pervrow.executeQuery();
							while (prev.next()) {

								prevPort = String.valueOf(prev
										.getString("to_PORT"));
							}
							prev.close();
							pervrow.close();

							PreparedStatement nextrow = connection
									.prepareStatement(CHECKING_PERVIOUS_NEXT_PORT);
							nextrow.setString(1, bean.getVoyageCode());
							nextrow.setString(2, String.valueOf(Integer
									.parseInt(bean.getPortseq()) + 1));

							ResultSet next = nextrow.executeQuery();
							while (next.next()) {

								nextPort = String.valueOf(next
										.getString("to_PORT"));
							}
							next.close();
							nextrow.close();

							if (String.valueOf(
									row1.getString("PORT_CHARGE_TYPE")).equals(
									"PORT DUES")
									&& (prevPort.trim().equals("KWSWK") || prevPort
											.trim().equals("KWSAA"))) {

								total = total + 0;
								if (CommonUtil.convertNullEmpty(
										row1.getString("service_tax_Calc"))
										.equals("Y")) {
									serviceTax = serviceTax + 0;

								}
							} else if (String.valueOf(
									row1.getString("PORT_CHARGE_TYPE")).equals(
									"PORT CLEARANCE CERTIFICATE")
									&& (nextPort.trim().equals("KWSWK") || nextPort
											.trim().equals("KWSAA"))) {

								total = total + 0;
								if (CommonUtil.convertNullEmpty(
										row1.getString("service_tax_Calc"))
										.equals("Y")) {
									serviceTax = serviceTax + 0;
								}

							} else {
								total = total + value;
								totalUSD = totalUSD + (value / exchangeRate);
								if (CommonUtil.convertNullEmpty(
										row1.getString("service_tax_Calc"))
										.equals("Y")) {
									serviceTax = serviceTax + value;
									serviceTaxUSD = serviceTaxUSD
											+ (value / exchangeRate);
								}

							}

						}
						System.out.println("row1.getString(ORT_CHARGE_TYPE)"
								+ row1.getString("PORT_CHARGE_TYPE")
								+ "value--" + value);
					}

				}
			}
			row1.close();
			rows1.close();

			serviceTax = serviceTax * bean.getServiceTax() / 100;
			serviceTaxUSD = serviceTaxUSD * bean.getServiceTax() / 100;
			totalUSD = totalUSD + serviceTaxUSD;
			total = total + serviceTax;

			if (bean.getPortCode().equals("AEJE1")
					|| bean.getPortCode().equals("AEJE2")
					|| bean.getPortCode().equals("AEJE3")) {
				total = Math.round(total);
				totalUSD = Math.round(total / 3.67);
			} else if (bean.getPortCode().equals("SADMM")
					|| bean.getPortCode().equals("SAJUB")) {
				total = CommonUtil.truncateDecimal(total, 2).doubleValue();
				totalUSD = CommonUtil.truncateDecimal(total / 3.75, 2)
						.doubleValue();

			} else if (bean.getPortCode().equals("BHBAH")) {
				total = CommonUtil.truncateDecimal(total, 2).doubleValue();
				totalUSD = CommonUtil.truncateDecimal(totalUSD, 2)
						.doubleValue();
			} else {
				total = CommonUtil.truncateDecimal(total, 2).doubleValue();
				totalUSD = CommonUtil.truncateDecimal(totalUSD, 2)
						.doubleValue();

			}

			bean.setTotalAmount(total);
			bean.setTotalAmountUSD(totalUSD);
		} catch (Exception e) {
			e.printStackTrace();

		}

		return bean;
	}

	private String tariffCodeCreation() {
		String tariffcode = null;
		ResultSet rs = null;
		try {
			Statement st = connection.createStatement();
			rs = st.executeQuery(tariffCodeCreation);
			rs.next();
			tariffcode = rs.getString(1);
		} catch (SQLException sqle) {

		}
		System.out.println(tariffcode);
		return tariffcode;
	}

	public double getSlabonvalues(PortTariffDetailsBean bean, String slabon,
			String portcode) {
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
			if (portcode.equals("AEKHL")) {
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

			double loa = CommonUtil.isNumeric(bean.getLOA()) ? Double
					.parseDouble(bean.getLOA()) : 100;
			if (bean.getLOA().indexOf("/") != -1) {
				loa = Double.parseDouble(bean.getLOA().substring(0,
						bean.getLOA().indexOf("/")));
			}
			chargeonvalue = loa;
		} else if (chargeon.equals("OTHRS")) {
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
			System.out.println(" bean.getTUGINHRS()" + bean.getTUGINHRS());
		} else if (chargeon.equals("TUGOUTHRS")) {
			chargeonvalue = bean.getTUGOUTHRS();
			System.out.println(" bean.getTUGOUTHRS()" + bean.getTUGOUTHRS());
		} else if (chargeon.equals("HATCHCOVER")) {
			chargeonvalue = bean.getHATCHCOVER();
		} else if (chargeon.equals("GEARBOX")) {
			chargeonvalue = bean.getGEARBOX();
		} else if (chargeon.equals("UNITS")) {
			chargeonvalue = bean.getUNITS();
		} else if (chargeon.equals("REGTONNAGE")) {
			chargeonvalue = Double.parseDouble(bean.getRegtonnage());
		} else if (chargeon.equals("NOHRS")) {
			if (portcode.trim().equals("INCOK")) {
				chargeonvalue = Math.round(Math.ceil(bean.getNOHRS()));
			} else if (portcode.trim().equals("INVTZ")) {
				chargeonvalue = Math.round(Math.ceil(bean.getNOHRS())) + 24;
			} else {
				chargeonvalue = Math.round(bean.getNOHRS());
			}
		}else if (chargeon.equals("NOOFCONTAINER")) {
			chargeonvalue=getContainerDetails(bean.getVoyageCode(),bean.getPortCode(),"noofcontainer");
		}else if (chargeon.equals("LADEN")) {
			chargeonvalue=getContainerDetails(bean.getVoyageCode(),bean.getPortCode(),"laden");
		}else if (chargeon.equals("EMPTY")) {

			chargeonvalue=getContainerDetails(bean.getVoyageCode(),bean.getPortCode(),"empty");
		} else if (chargeon.equals("NODAY")) {

			if (portcode.trim().equals("BHBAH")) {
				chargeonvalue = Math.round(Math.ceil(bean.getNODAY() / 24));
			} else if (portcode.trim().equals("SADMM")
					|| portcode.trim().equals("SAJUB")) {
				chargeonvalue = findDay(bean.getBerthedDate(),
						bean.getDepartureDate()) == 0 ? 1 + findDay(
						bean.getBerthedDate(), bean.getDepartureDate())
						: findDay(bean.getBerthedDate(),
								bean.getDepartureDate());

			}  else if (portcode.trim().equals("AEJE1") || portcode.trim().equals("AEJE2") || portcode.trim().equals("AEJE3")
					|| portcode.trim().equals("OMSOH") || portcode.trim().equals("IQSK") || portcode.trim().equals("IQSG") || portcode.trim().equals("IQSP")
					|| portcode.trim().equals("IQSS")  || portcode.trim().equals("UQR") ) {
				chargeonvalue = Math.round(Math.ceil(bean.getNODAY() / 24));
				chargeonvalue = findDay(bean.getBerthedDate(),
						bean.getDepartureDate());
				if (chargeonvalue == 0) {
					chargeonvalue = 1 + findDay(bean.getBerthedDate(),
							bean.getDepartureDate());// Math.round(Math.ceil(bean.getNODAY()
				}

			} else {
				chargeonvalue = Math.round(Math.ceil(bean.getNOHRS() / 24));
			}
			chargeonvalue = findDay(bean.getBerthedDate(),
					bean.getDepartureDate());
			if (chargeonvalue == 0) {
				chargeonvalue = 1 + findDay(bean.getBerthedDate(),
						bean.getDepartureDate());// Math.round(Math.ceil(bean.getNODAY()
			}

		} else if (chargeon.equals("NIGHTHRS")) {
			if (findDay(bean.getBerthedDate(), bean.getDepartureDate()) == 0) {

				String ber[] = bean.getDepartureDate().split(" ");
				String hr[] = ber[1].split(":");
				String time = Integer.parseInt(hr[0]) + "."
						+ Integer.parseInt(hr[1]);
				double tohr = Integer.parseInt(hr[0]) < 21 ? 0.0 : Double
						.parseDouble(time) - 21;
				chargeonvalue = Math.round(tohr);
			} else {
				long nodays = findDay(bean.getBerthedDate(),
						bean.getDepartureDate());

				String ber[] = bean.getDepartureDate().split(" ");
				String hr[] = ber[1].split(":");
				String time = Integer.parseInt(hr[0]) + "."
						+ Integer.parseInt(hr[1]);

				double tohr = (nodays * 24) + 2 + Double.parseDouble(time);
				chargeonvalue = Math.round(tohr);

			}

		} else if (chargeon.equals("NOMOVES")) {
			chargeonvalue = 2;
		} else {
			chargeonvalue = 0;
		}
		return chargeonvalue;
	}

	public long findDay(String bearthdate, String depadate) {
		long diffDays = 0;
		try {
			// Creates two calendars instances
			Calendar cal1 = Calendar.getInstance();
			Calendar cal2 = Calendar.getInstance();

			// Set the date for both of the calendar instance
			String date = bearthdate;
			String date1 = depadate;
			String spspace[] = date.split(" ");
			String spspace1[] = date1.split(" ");

			String shsspace[] = spspace[0].split("/");
			String shsspace1[] = spspace1[0].split("/");

			cal1.set(Integer.parseInt(shsspace[2]),
					Integer.parseInt(shsspace[1]),
					Integer.parseInt(shsspace[0]));
			cal2.set(Integer.parseInt(shsspace1[2]),
					Integer.parseInt(shsspace1[1]),
					Integer.parseInt(shsspace1[0]));

			long milis1 = cal1.getTimeInMillis();
			long milis2 = cal2.getTimeInMillis();

			// Calculate difference in milliseconds
			long diff = milis2 - milis1;

			// Calculate difference in seconds
			long diffSeconds = diff / 1000;

			// Calculate difference in minutes
			long diffMinutes = diff / (60 * 1000);

			// Calculate difference in hours
			long diffHours = diff / (60 * 60 * 1000);

			// Calculate difference in days
			diffDays = diff / (24 * 60 * 60 * 1000);


			if(Integer.parseInt(shsspace[2])== Integer.parseInt(shsspace1[2]) && 
					Integer.parseInt(shsspace[1])== Integer.parseInt(shsspace1[1])){
				int dated=Integer.parseInt(shsspace1[0])-Integer.parseInt(shsspace[0]);
				if(dated==diffDays){
					diffDays=diffDays+1;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return diffDays;
	}

	public double getContainerDetails(String voyage,String port,String type){
		double chargeonvalue=0;

		try{
		String GET_CONTAINER_DETAILS ="select sum((d20+m20+r20+ri20+oog20)+2*(d40+d45+m40+m45+r40+ri40+oog40)) noofcontainer,sum(d20+r20+ri20+oog20+d40+d45+r40+ri40+oog40) laden,sum(m20+m40+m45)  empty from loading_summary where voyage_id=? and (pol =? or pod=?)";

		PreparedStatement pst1 = connection
				.prepareStatement(GET_CONTAINER_DETAILS);
		pst1.setString(1,voyage);
		pst1.setString(2,port);
		pst1.setString(3,port);
		ResultSet row1 = pst1.executeQuery();
		while (row1.next()) {

			if(type.equals("noofcontainer")){
				chargeonvalue = Double.parseDouble(String.valueOf(row1.getString("noofcontainer")));
			}else if(type.equals("empty")){
				chargeonvalue = Double.parseDouble(String.valueOf(row1.getString("empty")));
			}else if(type.equals("laden")){
				chargeonvalue = Double.parseDouble(String.valueOf(row1.getString("laden")));
			}




		}
		pst1.close();
		row1.close();

		}catch(Exception e){
			e.printStackTrace();
		}
		System.out.println(type+"-----"+chargeonvalue);

		return chargeonvalue;
	}

	private void GetConnection() throws Exception {
		
		 String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
	     
		try {
			
			String probFile = ConfigurationProps.exportFilesPath;
			
			Properties prop = new Properties();
			InputStream input = new FileInputStream(probFile);
			prop.load(input);

			String dbUrl = prop.getProperty("database");
			String dbUname = prop.getProperty("dbuser");
			String dbPwd = prop.getProperty("dbpassword");
			String dbDecPwd = base64decode(dbPwd);
			

			Class.forName("org.postgresql.Driver");
			//connection = DriverManager.getConnection(dbUrl, dbUname, dbDecPwd);

			//Class.forName("org.postgresql.Driver");
			//connection =DriverManager.getConnection("jdbc:postgresql://192.168.5.69/gfs_live_may_9","postgres","paragon01");
			//connection = jdbcTemplate.getDataSource().getConnection();
			
			connection = DriverManager.getConnection(db,user,password);
			
			
			ResultSet rsSeq=null;
			PreparedStatement pslSeq=connection.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
			rsSeq= pslSeq.executeQuery();
			while(rsSeq.next()){
				schedularSeqId = rsSeq.getString("scheduler_id");
			}
			
			
			
			 connection.setAutoCommit(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	

    public static String base64encode(String text) {
        try {
            return enc.encode(text.getBytes(DEFAULT_ENCODING));
        } catch (UnsupportedEncodingException e) {
            return null;
        }
    }//base64encode

    public static String base64decode(String text) {
        try {
            return new String(dec.decodeBuffer(text), DEFAULT_ENCODING);
        } catch (IOException e) {
            return null;
        }
    }//base64decode

*/}
