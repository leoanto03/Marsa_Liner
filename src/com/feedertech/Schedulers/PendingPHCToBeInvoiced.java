package com.feedertech.Schedulers;

import java.io.File;
import java.io.FileOutputStream;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFDataFormat;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFPrintSetup;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.phcinvoicenew.PHCFilterBean;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewBean;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewDAO;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewService;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("PendingPHCToBeInvoiced")
public class PendingPHCToBeInvoiced extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	PHCInvoiceNewDAO objPHCInvoiceNewDAO;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	@Autowired
	private PHCInvoiceNewService objPHCInvoiceService;
	
	private static String scheduleId;
	@Value("${scheduler.Pending.PHC}")
	public void setScheduleId(String val) {
		PendingPHCToBeInvoiced.scheduleId = val;
	}

	/*@Value("${export.files.path.schedulers}")
	public String path;*/

//	public String path = ConfigurationProps.exportFilesPath;
	
	public void runScheduleJob() throws Exception {
		
		 String db = ConfigurationProps.DBConnection;
	     String user = ConfigurationProps.DBuserName;
	     String password = ConfigurationProps.DBpassword;
		Connection conn = null;
		
		Class.forName("org.postgresql.Driver");
		conn = DriverManager.getConnection(db,user,password);
		
		String ip ;
		 try(final DatagramSocket socket = new DatagramSocket()){
			  socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
			  ip = socket.getLocalAddress().getHostAddress();
			}
		
		ResultSet rsSeqmanual = null;
		String schedularSeqId = null;

		PreparedStatement pslSeqmanual = conn.prepareStatement(SchedulerQueryUtil.Get_manualSequence);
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

			PreparedStatement pslSeq = conn.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
			rsSeq = pslSeq.executeQuery();
			while (rsSeq.next()) {
				schedularSeqId = rsSeq.getString("scheduler_id");
			}
		}

		PreparedStatement psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
		psl.setString(1, scheduleId);
		psl.setString(2, "PendingPHC scheduler start");
		psl.setString(3, schedularSeqId);
		psl.setString(4, ip);
		psl.execute();

		//conn = jdbcTemplate.getDataSource().getConnection();

		List<PHCInvoiceBean> pendingInvoiceList = null;
		List<PHCInvoiceBean> pendingToPhcInvoiceList = new ArrayList<>();
		List<PHCInvoiceBean> outPendingInvoiceList = null;
		List<PHCInvoiceBean> inPendingInvoiceList = null;

		Set<String> pendingVoaygeList = new HashSet<>();
		PHCInvoiceBean objTotPHCInvoiceBean = null;
		Map<String, String> payerMap = null;

		try {

			String date = null;
			PreparedStatement ps2 = conn.prepareStatement("select to_char(current_date,'dd-mm-yy') ");
			ResultSet rsw = ps2.executeQuery();
			while (rsw.next()) {
				date = rsw.getString(1);
			}
			rsw.close();
			ps2.close();

			java.util.Date today = new java.util.Date();

//			String pendingVoyage = "select distinct voyage_no from inbound_tans_local_dtl where invoiced=0  and voyage_no is not null and voyage_no !='' and voyage_no not in ('TESTING-0004')  "
//					+ " union all "
//					+ " select distinct voyage_no from outbound_tans_local_dtl  where invoiced=0 and voyage_no is not null and voyage_no !='' and voyage_no not in ('TESTING-0004') order by voyage_no ";

			String pendingVoyage = "select distinct voyage_id voyage_no from loading_summary  where approved_dt  is not null and approved_by is not null  and lower(billing_terms) !='not to be invoiced' and lower(billing_terms) !='swap' and (pol ='PSA' or pod='PSA') and slot_code::text = 'BA1000' and voyage_id in(select distinct voyage_no from inbound_tans_local_dtl where invoiced=0  and voyage_no is not null and voyage_no !='' and voyage_no not in ('TESTING-0004')   union all   select distinct voyage_no from outbound_tans_local_dtl  where invoiced=0 and voyage_no is not null and voyage_no !='' and voyage_no not in ('TESTING-0004') order by voyage_no) order by voyage_id";
					
			PreparedStatement psVoyage = conn.prepareStatement(pendingVoyage);
			ResultSet rsVoyage = psVoyage.executeQuery();
			while (rsVoyage.next()) {
				String voyage = rsVoyage.getString(1);
				pendingVoaygeList.add(voyage);
			}
			rsVoyage.close();
			psVoyage.close();
			System.out.println("Opening time ==============>" + today.getTime());
			for (String voy : pendingVoaygeList) {
				System.out.println("Voyage---" + voy);
				String cyShipment = "";
				String bl = "BL0076525,BL0090513,BL0090514,BL0093934,BL0093927,BL0084898,BL0090377,BL0099130,BL0095307,BL0076542,BL0096134,BL0097859,BL0100976";
				String slNo = "";
				PreparedStatement psmt = null;
				ResultSet rst = null;
				pendingInvoiceList = new ArrayList<>();
				String getTotalFlsApprvdDetailsFrmJul = "select bookdtlid,loadingNo,blNo,originalbl,vesselName,voyageId,sectorName,pol,port_Sequence::int as polSeq,pod, "
						+ " pod_seq::int as podSeq,fpod,pot,customer,mloCode,sailingDate,leg,flag,shipment,blremarks as remarks,podeta,loadbillterms as billingTerms "
						+ " from view_phc_pending_list_test where   to_date(sailingDate,'dd/mm/yyyy')>=to_date('01/01/2024', 'dd/mm/yyyy') and blno is not null and voyageId ='"
						+ voy
						+ "' and blno not in ('BL0076525','BL0090513','BL0090514','BL0100976','BL0093934','BL0093927','BL0084898','BL0090377','BL0099130','BL0095307','BL0076542','BL0096134','BL0097859') and blno not in(select bl_no from exclusion_bl ) order by voyageId,port_Sequence::int,pod_seq::int";
				/* union SELECT phc_invoice_bl_dtl.bl_no FROM phc_invoice_bl_dtl */
				psmt = conn.prepareStatement(getTotalFlsApprvdDetailsFrmJul);
				rst = psmt.executeQuery();
				while (rst.next()) {
					objTotPHCInvoiceBean = new PHCInvoiceBean();
					objTotPHCInvoiceBean.setBookdtlid(rst.getString("bookdtlid"));
					objTotPHCInvoiceBean.setLoadingNo(rst.getString("loadingNo"));
					objTotPHCInvoiceBean.setBlNo(rst.getString("blNo"));
					objTotPHCInvoiceBean.setOriginalbl(rst.getString("originalbl"));
					objTotPHCInvoiceBean.setVesselName(rst.getString("vesselName"));
					objTotPHCInvoiceBean.setVoyageId(rst.getString("voyageId"));
					objTotPHCInvoiceBean.setSectorName(rst.getString("sectorName"));
					objTotPHCInvoiceBean.setPol(rst.getString("pol"));
					objTotPHCInvoiceBean.setPolSeq(rst.getInt("polSeq"));
					objTotPHCInvoiceBean.setPod(rst.getString("pod"));
					objTotPHCInvoiceBean.setPodSeq(rst.getInt("podSeq"));
					objTotPHCInvoiceBean.setFpod(rst.getString("fpod"));
					objTotPHCInvoiceBean.setPot(rst.getString("pot"));
					objTotPHCInvoiceBean.setCustomer(rst.getString("customer"));
					objTotPHCInvoiceBean.setMloCode(rst.getString("mloCode"));
					objTotPHCInvoiceBean.setSailingDate(rst.getString("sailingDate"));
					objTotPHCInvoiceBean.setLeg(rst.getString("leg"));
					objTotPHCInvoiceBean.setFlag(rst.getString("flag"));
					objTotPHCInvoiceBean.setShipment(rst.getString("shipment"));
					objTotPHCInvoiceBean.setRemarks(rst.getString("remarks"));
					objTotPHCInvoiceBean.setPodEta(rst.getString("podeta"));
					objTotPHCInvoiceBean.setBillingTerms(rst.getString("billingTerms"));
					PHCFilterBean filterBean = new PHCFilterBean();
					filterBean.setCustomerCode(rst.getString("mloCode"));
					filterBean.setPod(rst.getString("pod"));
					filterBean.setPol(rst.getString("pol"));
					filterBean.setBlNo(rst.getString("originalbl"));
					filterBean.setBillTerms(rst.getString("billingTerms"));
					filterBean.setService(rst.getString("sectorName"));
					filterBean.setVoyage(rst.getString("voyageId"));
					objTotPHCInvoiceBean.setQuoteList(objPHCInvoiceNewDAO.getPayerDetails(filterBean));
					objTotPHCInvoiceBean.setAvailable(objPHCInvoiceService.getSlotstatus(rst.getString("blNo")).equals("Y")? true : false);
					pendingInvoiceList.add(objTotPHCInvoiceBean);
				}
				rst.close();
				psmt.close();

				/**
				 * Out Bound Details
				 */
				outPendingInvoiceList = new ArrayList<>();
				String sql = "select voyage_no as voyageId,ft_mlo as mloCode,pol_seq as polSeq,pol_code as pol,"
						+ " pod_Sequence as podSeq,pod_code as pod,fpod_code as fpod,local_ts_ind as service,id as slNo,(m20+m40+m45) as totEmpty ,(d20+d40+d45+r20+r40+oog20+oog40+ri20+ri40+di20+di40+mi20+mi40+imco_20+imco_40) as totCount,bl,(di20+di40+mi20+mi40+imco_20+imco_40) as totDg,payment,payer_name "
						+ " from outbound_tans_local_dtl where  voyage_no ='" + voy + "'  and ft_Slot_ac ='BA1000' and invoiced=0 ";

				psmt = conn.prepareStatement(sql);
				rst = psmt.executeQuery();
				while (rst.next()) {
					objTotPHCInvoiceBean = new PHCInvoiceBean();
					objTotPHCInvoiceBean.setVoyageId(rst.getString("voyageId"));
					objTotPHCInvoiceBean.setMloCode(rst.getString("mloCode"));
					objTotPHCInvoiceBean.setPol(rst.getString("pol"));
					objTotPHCInvoiceBean.setPolSeq(rst.getInt("polSeq"));
					objTotPHCInvoiceBean.setPod(rst.getString("pod"));
					objTotPHCInvoiceBean.setPodSeq(rst.getInt("podSeq"));
					objTotPHCInvoiceBean.setFpod(rst.getString("fpod"));
					objTotPHCInvoiceBean.setService(rst.getString("service"));
					objTotPHCInvoiceBean.setSlNo(rst.getString("slNo"));
					objTotPHCInvoiceBean.setTotMty(rst.getInt("totEmpty"));
					objTotPHCInvoiceBean.setTotCount(rst.getInt("totCount"));
					objTotPHCInvoiceBean.setDocBl(rst.getInt("bl"));
					objTotPHCInvoiceBean.setTotDg(rst.getInt("totDg"));
					objTotPHCInvoiceBean.setPayment(rst.getString("payment"));
					objTotPHCInvoiceBean.setPayer(rst.getString("payer_name"));
					outPendingInvoiceList.add(objTotPHCInvoiceBean);
				}
				rst.close();
				psmt.close();

				/**
				 * In Bound Details
				 */

				inPendingInvoiceList = new ArrayList<>();
				sql = "select voyage_no as voyageId,ft_mlo_code as mloCode,pol_seq as polSeq,pol_code as pol,"
						+ " pod_Seq as podSeq,pod_code as pod,fpod_code as fpod,local_ts_ind as service,id as slNo,ft_mlo as payer,(m20+m40+m45) as totEmpty ,(d20+d40+d45+r20+r40+oog20+oog40+ri20+ri40+di20+di40+mi20+mi40+imco_20+imco_40) as totCount,bl,(di20+di40+mi20+mi40+imco_20+imco_40) as totDg,payment"
						+ " from inbound_tans_local_dtl where   voyage_no ='" + voy + "' AND  ft_Slot_ac ='BA1000' and invoiced=0 and ft_mlo_code is not null ";

				psmt = conn.prepareStatement(sql);
				rst = psmt.executeQuery();
				while (rst.next()) {
					objTotPHCInvoiceBean = new PHCInvoiceBean();
					objTotPHCInvoiceBean.setVoyageId(rst.getString("voyageId"));
					objTotPHCInvoiceBean.setMloCode(rst.getString("mloCode"));
					objTotPHCInvoiceBean.setPol(rst.getString("pol"));
					objTotPHCInvoiceBean.setPolSeq(rst.getInt("polSeq"));
					objTotPHCInvoiceBean.setPod(rst.getString("pod"));
					objTotPHCInvoiceBean.setPodSeq(rst.getInt("podSeq"));
					objTotPHCInvoiceBean.setFpod(rst.getString("fpod"));
					objTotPHCInvoiceBean.setService(rst.getString("service"));
					objTotPHCInvoiceBean.setSlNo(rst.getString("slNo"));
					objTotPHCInvoiceBean.setTotMty(rst.getInt("totEmpty"));
					objTotPHCInvoiceBean.setTotCount(rst.getInt("totCount"));
					objTotPHCInvoiceBean.setDocBl(rst.getInt("bl"));
					objTotPHCInvoiceBean.setTotDg(rst.getInt("totDg"));
					objTotPHCInvoiceBean.setPayment(rst.getString("payment"));
					inPendingInvoiceList.add(objTotPHCInvoiceBean);
				}
				rst.close();
				psmt.close();

				if (!outPendingInvoiceList.isEmpty()) {
					for (PHCInvoiceBean objInvoiceBeanNew : pendingInvoiceList) {
						for (PHCInvoiceNewBean quotList : objInvoiceBeanNew.getQuoteList()) {
							String shipment = checkEmptyStringSToHypen(objInvoiceBeanNew.getShipment());
							Boolean DISChargeIncluded = false;
							if (quotList.getDisChargeIncluded() != null && quotList.getDisChargeIncluded().equalsIgnoreCase("Y")) {
								DISChargeIncluded = true;
								System.out.println("PHC NOT INVOICED BECAUSE OF QUOTATION-" + quotList.getQuotationNo() + " for BL NO. " + objInvoiceBeanNew.getBlNo());
							}
							if (objInvoiceBeanNew.getBillingTerms() != null && objInvoiceBeanNew.getBillingTerms().equalsIgnoreCase("DF")) {
								shipment = "-";
							} else {
								shipment = CommonExcelUtils.checkEmptyStringSToHypen(quotList.getShipment());
							}

							if (!shipment.equals("-")) {
								String cyShipmentarr[] = shipment.split("/");
								cyShipment = cyShipmentarr[0].substring(0, 2);
							}else{
								cyShipment = "";
							}
							slNo = "";
							Map<String, String> payerMapOut = new HashMap<>();
							for (PHCInvoiceBean outBoundObj : outPendingInvoiceList) {
								if ((objInvoiceBeanNew.getVoyageId().equalsIgnoreCase(outBoundObj.getVoyageId()))
										&& (objInvoiceBeanNew.getPol().equalsIgnoreCase(outBoundObj.getPol()))
										&& (objInvoiceBeanNew.getPod().equalsIgnoreCase(outBoundObj.getPod()))
										&& (objInvoiceBeanNew.getFpod().equalsIgnoreCase(outBoundObj.getFpod()))
										&& (objInvoiceBeanNew.getMloCode().equalsIgnoreCase(outBoundObj.getMloCode()))
										&& (objInvoiceBeanNew.getPolSeq() == outBoundObj.getPolSeq()) && (objInvoiceBeanNew.getPodSeq() == outBoundObj.getPodSeq())) {
									String service = checkEmptyString(outBoundObj.getService());
									if (service.equals("R")) {
										service = "L";
									}

									/*
									 * if ((shipment.equals("CY/CY") ||
									 * cyShipment.equals("CY") ) &&
									 * service.equals("T") &&
									 * outBoundObj.getTotDg() == 0 ) { bl
									 * +=bl.equals("") ?
									 * objInvoiceBeanNew.getBlNo() :
									 * ","+objInvoiceBeanNew.getBlNo();
									 * if(convertStringToInt
									 * (String.valueOf(outBoundObj.getDocBl()))
									 * > 0){ slNo += slNo.equals("") ?
									 * outBoundObj.getSlNo() :
									 * ","+outBoundObj.getSlNo(); } }else if
									 * ((shipment.equals("CY/CY") ||
									 * cyShipment.equals("CY")) &&
									 * outBoundObj.getTotMty() > 0 &&
									 * outBoundObj.getTotCount() == 0) { bl
									 * +=bl.equals("") ?
									 * objInvoiceBeanNew.getBlNo() :
									 * ","+objInvoiceBeanNew.getBlNo();
									 * if(convertStringToInt
									 * (String.valueOf(outBoundObj.getDocBl()))
									 * > 0){ slNo += slNo.equals("") ?
									 * outBoundObj.getSlNo() :
									 * ","+outBoundObj.getSlNo(); } }else{ slNo
									 * += slNo.equals("") ?
									 * outBoundObj.getSlNo() :
									 * ","+outBoundObj.getSlNo(); }
									 */

									if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && service.equals("T") && outBoundObj.getTotDg() == 0) {
										bl += bl.equals("") ? objInvoiceBeanNew.getBlNo() : "," + objInvoiceBeanNew.getBlNo();
										if (convertStringToInt(String.valueOf(outBoundObj.getDocBl())) > 0 && DISChargeIncluded == false) {
//											if (!isEmpty(outBoundObj.getPayer())) {
												if (payerMapOut.containsKey(outBoundObj.getPayer())) {
													String slDtl = payerMapOut.get(outBoundObj.getPayer());
													String temp1 = slDtl.equals("") ? outBoundObj.getSlNo() : slDtl + "-" + outBoundObj.getSlNo();
													payerMapOut.remove(outBoundObj.getPayer());
													payerMapOut.put(outBoundObj.getPayer(), temp1);
												} else {
													payerMapOut.put(outBoundObj.getPayer(), outBoundObj.getSlNo());
												}
//											} else {
												slNo += slNo.equals("") ? outBoundObj.getSlNo() : "," + outBoundObj.getSlNo();
//											}
										}

									} else if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && outBoundObj.getTotMty() > 0 && outBoundObj.getTotCount() == 0) {
										bl += bl.equals("") ? objInvoiceBeanNew.getBlNo() : "," + objInvoiceBeanNew.getBlNo();
										if (convertStringToInt(String.valueOf(outBoundObj.getDocBl())) > 0 && DISChargeIncluded == false) {
//											if (!isEmpty(outBoundObj.getPayer())) {
												if (payerMapOut.containsKey(outBoundObj.getPayer())) {
													String slDtl = payerMapOut.get(outBoundObj.getPayer());
													String temp1 = slDtl.equals("") ? outBoundObj.getSlNo() : slDtl + "-" + outBoundObj.getSlNo();
													payerMapOut.remove(outBoundObj.getPayer());
													payerMapOut.put(outBoundObj.getPayer(), temp1);
												} else {
													payerMapOut.put(outBoundObj.getPayer(), outBoundObj.getSlNo());
												}
//											} else {
												slNo += slNo.equals("") ? outBoundObj.getSlNo() : "," + outBoundObj.getSlNo();
//											}
										}
									} else {
										if (DISChargeIncluded == false) {
//											if (!isEmpty(outBoundObj.getPayer())) {
												if (payerMapOut.containsKey(outBoundObj.getPayer())) {
													String slDtl = payerMapOut.get(outBoundObj.getPayer());
													String temp1 = slDtl.equals("") ? outBoundObj.getSlNo() : slDtl + "-" + outBoundObj.getSlNo();
													payerMapOut.remove(outBoundObj.getPayer());
													payerMapOut.put(outBoundObj.getPayer(), temp1);
												} else {
													payerMapOut.put(outBoundObj.getPayer(), outBoundObj.getSlNo());
												}
//											} else {
												slNo += slNo.equals("") ? outBoundObj.getSlNo() : "," + outBoundObj.getSlNo();
//											}
										}
									}
								}
							}
//							if (!slNo.equals("")) {
//								bl += bl.equals("") ? objInvoiceBeanNew.getBlNo() : "," + objInvoiceBeanNew.getBlNo();
//								objInvoiceBeanNew.setSlNo(slNo);
//								objInvoiceBeanNew.setAvailable(true);
//								pendingToPhcInvoiceList.add(objInvoiceBeanNew);
//							}
							if (!payerMapOut.isEmpty()) {
//								Collection<String> payerOutDetails = payerMapOut.values();
								for (Entry<String, String> entry : payerMapOut.entrySet()) {
									bl += bl.equals("") ? objInvoiceBeanNew.getBlNo() : "," + objInvoiceBeanNew.getBlNo();
									PHCInvoiceBean objPhcInvoiceBean = new PHCInvoiceBean();
									objPhcInvoiceBean.setBlNo(objInvoiceBeanNew.getBlNo());
									objPhcInvoiceBean.setOriginalbl(objInvoiceBeanNew.getOriginalbl());
									objPhcInvoiceBean.setBookdtlid(objInvoiceBeanNew.getBookdtlid());
									objPhcInvoiceBean.setLoadingNo(objInvoiceBeanNew.getLoadingNo());
									objPhcInvoiceBean.setSectorName(objInvoiceBeanNew.getSectorName());
									objPhcInvoiceBean.setVesselName(objInvoiceBeanNew.getVesselName());
									objPhcInvoiceBean.setVoyageId(objInvoiceBeanNew.getVoyageId());
									objPhcInvoiceBean.setPolSeq(objInvoiceBeanNew.getPolSeq());
									objPhcInvoiceBean.setPol(objInvoiceBeanNew.getPol());
									objPhcInvoiceBean.setPodSeq(objInvoiceBeanNew.getPodSeq());
									objPhcInvoiceBean.setPod(objInvoiceBeanNew.getPod());
									objPhcInvoiceBean.setFpod(objInvoiceBeanNew.getFpod());
									objPhcInvoiceBean.setPot(objInvoiceBeanNew.getPot());
									objPhcInvoiceBean.setCustomer(objInvoiceBeanNew.getCustomer());
									objPhcInvoiceBean.setMloCode(objInvoiceBeanNew.getMloCode());
									objPhcInvoiceBean.setSailingDate(objInvoiceBeanNew.getSailingDate());
									objPhcInvoiceBean.setFlag(objInvoiceBeanNew.getFlag());
									objPhcInvoiceBean.setLeg(objInvoiceBeanNew.getLeg());
									objPhcInvoiceBean
											.setShipment(objInvoiceBeanNew.getBillingTerms() != null && objInvoiceBeanNew.getBillingTerms().equalsIgnoreCase("DF") ? "FIFO"
													: quotList.getShipment());
									objPhcInvoiceBean.setRemarks(objInvoiceBeanNew.getRemarks());
									objPhcInvoiceBean.setPodEta(objInvoiceBeanNew.getPodEta());
									objPhcInvoiceBean.setSlNo(entry.getValue().trim());
									if(entry!=null && entry.getKey()!=null && !entry.getKey().trim().isEmpty()){
										objPhcInvoiceBean.setAvailable(true);	
									}else{
										objPhcInvoiceBean.setAvailable(false);							
									}
									objPhcInvoiceBean.setPayment(getPaymentType(entry.getValue().trim(), "O", conn));
									pendingToPhcInvoiceList.add(objPhcInvoiceBean);
								}
							}
						}
					}
				}
				if (!inPendingInvoiceList.isEmpty()) {
					slNo = "";
					for (PHCInvoiceBean objInvoiceBeanNew : pendingInvoiceList) {
						for (PHCInvoiceNewBean quotList : objInvoiceBeanNew.getQuoteList()) {
							String shipment = checkEmptyStringSToHypen(objInvoiceBeanNew.getShipment());
							Boolean DISChargeIncluded = false;
							if (quotList.getDisChargeIncluded() != null && quotList.getDisChargeIncluded().equalsIgnoreCase("Y")) {
								DISChargeIncluded = true;
								System.out.println("Inbound PHC NOT INVOICED BECAUSE OF QUOTATION-" + quotList.getQuotationNo() + " for BL NO. " + objInvoiceBeanNew.getBlNo());
							}
							if (objInvoiceBeanNew.getBillingTerms() != null && objInvoiceBeanNew.getBillingTerms().equalsIgnoreCase("DF")) {
								shipment = "-";
							} else {
								shipment = CommonExcelUtils.checkEmptyStringSToHypen(quotList.getShipment());
							}

							if (!shipment.equals("-")) {
								String cyShipmentarr[] = shipment.split("/");
								if (cyShipmentarr.length > 1) {
									cyShipment = cyShipmentarr[1];
								} else {
									cyShipment = cyShipmentarr[0];
								}
							}else{
								cyShipment = "";
							}
							slNo = "";
							payerMap = new HashMap<>();
							for (PHCInvoiceBean inBoundObj : inPendingInvoiceList) {
								if ((objInvoiceBeanNew.getVoyageId().equalsIgnoreCase(inBoundObj.getVoyageId()))
										&& (objInvoiceBeanNew.getPol().equalsIgnoreCase(inBoundObj.getPol())) && (objInvoiceBeanNew.getPod().equalsIgnoreCase(inBoundObj.getPod()))
										&& (objInvoiceBeanNew.getFpod().equalsIgnoreCase(inBoundObj.getFpod()))
										&& (objInvoiceBeanNew.getMloCode().equalsIgnoreCase(inBoundObj.getMloCode())) && (objInvoiceBeanNew.getPolSeq() == inBoundObj.getPolSeq())
										&& (objInvoiceBeanNew.getPodSeq() == inBoundObj.getPodSeq())) {
									String service = checkEmptyString(inBoundObj.getService());
									if (service.equals("R")) {
										service = "L";
									}

									if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && service.equals("T") && inBoundObj.getTotDg() == 0) {
										bl += bl.equals("") ? objInvoiceBeanNew.getBlNo() : "," + objInvoiceBeanNew.getBlNo();

										if (convertStringToInt(String.valueOf(inBoundObj.getDocBl())) > 0 && DISChargeIncluded == false) {
											quotList.setId(inBoundObj.getPayer());
											if (payerMap.containsKey(inBoundObj.getPayer())) {
												String slDtl = payerMap.get(inBoundObj.getPayer());
												String temp1 = slDtl.equals("") ? inBoundObj.getSlNo() : slDtl + "-" + inBoundObj.getSlNo();
												payerMap.remove(inBoundObj.getPayer());
												payerMap.put(inBoundObj.getPayer(), temp1);
											} else {
												payerMap.put(inBoundObj.getPayer(), inBoundObj.getSlNo());
											}
										}

									} else if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && inBoundObj.getTotMty() > 0 && inBoundObj.getTotCount() == 0) {
										bl += bl.equals("") ? objInvoiceBeanNew.getBlNo() : "," + objInvoiceBeanNew.getBlNo();

										if (convertStringToInt(String.valueOf(inBoundObj.getDocBl())) > 0 && DISChargeIncluded == false) {
											quotList.setId(inBoundObj.getPayer());
											if (payerMap.containsKey(inBoundObj.getPayer())) {
												String slDtl = payerMap.get(inBoundObj.getPayer());
												String temp1 = slDtl.equals("") ? inBoundObj.getSlNo() : slDtl + "-" + inBoundObj.getSlNo();
												payerMap.remove(inBoundObj.getPayer());
												payerMap.put(inBoundObj.getPayer(), temp1);
											} else {
												payerMap.put(inBoundObj.getPayer(), inBoundObj.getSlNo());
											}
										}

									} else {
										if (DISChargeIncluded == false) {
											quotList.setId(inBoundObj.getPayer());
											if (payerMap.containsKey(inBoundObj.getPayer())) {
												String slDtl = payerMap.get(inBoundObj.getPayer());
												String temp1 = slDtl.equals("") ? inBoundObj.getSlNo() : slDtl + "-" + inBoundObj.getSlNo();
												payerMap.remove(inBoundObj.getPayer());
												payerMap.put(inBoundObj.getPayer(), temp1);
											} else {
												payerMap.put(inBoundObj.getPayer(), inBoundObj.getSlNo());
											}
										}
									}

								}
							}
							if (!payerMap.isEmpty()) {
								Collection<String> payerDetails = payerMap.values();
								for (String mapPayerDetail : payerDetails) {
									bl += bl.equals("") ? objInvoiceBeanNew.getBlNo() : "," + objInvoiceBeanNew.getBlNo();
									PHCInvoiceBean objPhcInvoiceBeanNew = new PHCInvoiceBean();
									objPhcInvoiceBeanNew.setBlNo(objInvoiceBeanNew.getBlNo());
									objPhcInvoiceBeanNew.setOriginalbl(objInvoiceBeanNew.getOriginalbl());
									objPhcInvoiceBeanNew.setBookdtlid(objInvoiceBeanNew.getBookdtlid());
									objPhcInvoiceBeanNew.setLoadingNo(objInvoiceBeanNew.getLoadingNo());
									objPhcInvoiceBeanNew.setSectorName(objInvoiceBeanNew.getSectorName());
									objPhcInvoiceBeanNew.setVesselName(objInvoiceBeanNew.getVesselName());
									objPhcInvoiceBeanNew.setVoyageId(objInvoiceBeanNew.getVoyageId());
									objPhcInvoiceBeanNew.setPolSeq(objInvoiceBeanNew.getPolSeq());
									objPhcInvoiceBeanNew.setPol(objInvoiceBeanNew.getPol());
									objPhcInvoiceBeanNew.setPodSeq(objInvoiceBeanNew.getPodSeq());
									objPhcInvoiceBeanNew.setPod(objInvoiceBeanNew.getPod());
									objPhcInvoiceBeanNew.setFpod(objInvoiceBeanNew.getFpod());
									objPhcInvoiceBeanNew.setPot(objInvoiceBeanNew.getPot());
									objPhcInvoiceBeanNew.setCustomer(objInvoiceBeanNew.getCustomer());
									objPhcInvoiceBeanNew.setMloCode(objInvoiceBeanNew.getMloCode());
									objPhcInvoiceBeanNew.setSailingDate(objInvoiceBeanNew.getSailingDate());
									objPhcInvoiceBeanNew.setFlag(objInvoiceBeanNew.getFlag());
									objPhcInvoiceBeanNew.setLeg(objInvoiceBeanNew.getLeg());
									objPhcInvoiceBeanNew.setShipment(objInvoiceBeanNew.getBillingTerms() != null && objInvoiceBeanNew.getBillingTerms().equalsIgnoreCase("DF") ? "FIFO"
											: quotList.getShipment());
									objPhcInvoiceBeanNew.setRemarks(objInvoiceBeanNew.getRemarks());
									objPhcInvoiceBeanNew.setPodEta(objInvoiceBeanNew.getPodEta());
									objPhcInvoiceBeanNew.setSlNo(mapPayerDetail);
									objPhcInvoiceBeanNew.setAvailable(true);
									objPhcInvoiceBeanNew.setPayment(getPaymentType(mapPayerDetail, "I", conn));
									pendingToPhcInvoiceList.add(objPhcInvoiceBeanNew);
								}
							}
						}
					}
				}
				if (!bl.equals("")) {
					String[] bllist = bl.split(",");
					bl = "";
					for (int i = 0; i < bllist.length; i++) {
						bl += "'" + bllist[i] + "',";
					}
					StringBuilder str = new StringBuilder(bl);
					bl = str.replace(bl.lastIndexOf(","), bl.lastIndexOf(",") + 1, "").toString();
				}
				sql = "  select bookdtlid,loadingNo,blNo,originalbl,vesselName,voyageId,sectorName,pol,port_Sequence::int as polSeq,pod,"
						+ " pod_seq::int as podSeq,fpod,pot,customer,mloCode,sailingDate,leg,flag,shipment,blremarks as remarks, podeta "
						+ " from view_phc_pending_list_test where to_date(sailingDate,'dd/mm/yyyy')>=to_date('01/01/2024', 'dd/mm/yyyy') and blno is not null and  blno not in ( SELECT phc_invoice_bl_dtl.bl_no FROM phc_invoice_bl_dtl union select bl_no from exclusion_bl) and voyageid='"
						+ voy + "'";
				if (!bl.equals("")) {
					sql += "and blno not in (" + bl + ") ORDER BY port_Sequence::int";
				} else {
					sql += " ORDER BY port_Sequence::int";
				}

				psmt = conn.prepareStatement(sql);
				rst = psmt.executeQuery();
				while (rst.next()) {
					objTotPHCInvoiceBean = new PHCInvoiceBean();
					objTotPHCInvoiceBean.setBookdtlid(rst.getString("bookdtlid"));
					objTotPHCInvoiceBean.setLoadingNo(rst.getString("loadingNo"));
					objTotPHCInvoiceBean.setBlNo(rst.getString("blNo"));
					objTotPHCInvoiceBean.setOriginalbl(rst.getString("originalbl"));
					objTotPHCInvoiceBean.setVesselName(rst.getString("vesselName"));
					objTotPHCInvoiceBean.setVoyageId(rst.getString("voyageId"));
					objTotPHCInvoiceBean.setSectorName(rst.getString("sectorName"));
					objTotPHCInvoiceBean.setPol(rst.getString("pol"));
					objTotPHCInvoiceBean.setPolSeq(rst.getInt("polSeq"));
					objTotPHCInvoiceBean.setPod(rst.getString("pod"));
					objTotPHCInvoiceBean.setPodSeq(rst.getInt("podSeq"));
					objTotPHCInvoiceBean.setFpod(rst.getString("fpod"));
					objTotPHCInvoiceBean.setPot(rst.getString("pot"));
					objTotPHCInvoiceBean.setCustomer(rst.getString("customer"));
					objTotPHCInvoiceBean.setMloCode(rst.getString("mloCode"));
					objTotPHCInvoiceBean.setSailingDate(rst.getString("sailingDate"));
					objTotPHCInvoiceBean.setLeg(rst.getString("leg"));
					objTotPHCInvoiceBean.setFlag(rst.getString("flag"));
					objTotPHCInvoiceBean.setShipment(rst.getString("shipment"));
					objTotPHCInvoiceBean.setRemarks(rst.getString("remarks"));
					objTotPHCInvoiceBean.setPodEta(rst.getString("podeta"));
					objTotPHCInvoiceBean.setAvailable(false);
					pendingToPhcInvoiceList.add(objTotPHCInvoiceBean);
				}
				rst.close();
				psmt.close();
			}
			Collections.sort(pendingToPhcInvoiceList, new PHCInvoiceBean());

			String filename = createExceltomail(pendingToPhcInvoiceList, date, conn,  ConfigurationProps.exportFilesPath);

			File fc = new File( ConfigurationProps.exportFilesPath);
			if (fc.exists()) {
			} else {
				fc.mkdirs();
			}

			System.out.println( ConfigurationProps.exportFilesPath);

			Email email = new Email();

			String from = "appsupport@marsaocean.com";

			// String[] to = {"iffah@feedertech.sg","support@feedertech.sg"};
			String[] to = { "appsupport@marsaocean.com"};

			// String[] to = {"md.abbasworld@gmail.com"};
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);

			StringBuffer st = new StringBuffer();

			st.append("Save the attachment in local folder (eg. Desktop) and open with Microsoft excel.");
			st.append("\n\n\n Thanks,\n Team - MARSALINER");

			email.setBodyText(st.toString());
			email.setSubject("Pending PHC to be Invoiced - MARSALINER ");
			String[] bccMail = { "support@paragondynamics.in"  };
			email.setBccEmailAddress(bccMail);
			sendMail(email,  ConfigurationProps.exportFilesPath + filename);
			
			psl=conn.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "PendingPHC scheduler end");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();
			
			psl=conn.prepareStatement(SchedulerQueryUtil.manual_update_test);
			psl.setString(1, scheduleId);
			psl.execute();
			conn.close();
			
			String msg ="Success";
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
			
		} catch (Exception e) {
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());

			throw e;

		}finally {
			if (conn != null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}
	}

	public static String createExceltomail(List<PHCInvoiceBean> pendingToPhcInvoiceList, String date, Connection connect, String path) throws Exception {

		XSSFWorkbook wb = new XSSFWorkbook();
		XSSFSheet sheet1 = wb.createSheet("Pending PHC");
		sheet1.setZoom(4, 5);
		XSSFRow header = sheet1.createRow((short) 0);
		XSSFCellStyle style = wb.createCellStyle();
		XSSFFont font = wb.createFont();

		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		style.setFont(font);
		style.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		XSSFCell cell = header.createCell((short) 0);
		cell.setCellStyle(style);
		cell.setCellValue("Pending PHC");

		sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 30));

		sheet1.setFitToPage(true);
		sheet1.setMargin((short) 0, 0.20);
		sheet1.setMargin((short) 1, 0.20);
		sheet1.setMargin((short) 2, 0.20);
		sheet1.setMargin((short) 3, 0.20);
		XSSFPrintSetup ps = sheet1.getPrintSetup();

		// sheet1.setAutobreaks(true);

		ps.setFitHeight((short) 1);
		ps.setFitWidth((short) 1);
		ps.setFooterMargin(0);
		ps.setLandscape(true);
		ps.setLeftToRight(true);
		ps.setScale((short) 75);
		ps.setPaperSize((short) 9);
		ps.setHeaderMargin(0);
		getheadings(sheet1, wb);
		XSSFRow hssfRow = null;

		int p1 = 2;

		// CellStyle dateCellStyle = wb.createCellStyle();

		XSSFCellStyle dateCellStyle = wb.createCellStyle();

		XSSFDataFormat dataFormat = wb.createDataFormat();
		short format = dataFormat.getFormat("dd/MM/yyyy");
		dateCellStyle.setDataFormat(format);

		SimpleDateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy");
		String sqldelete = "delete from pending_phc_daily ";
		PreparedStatement psmt3 = null;
		psmt3 = connect.prepareStatement(sqldelete);
		psmt3.execute();

		for (PHCInvoiceBean objPhcInvoiceBean : pendingToPhcInvoiceList) {

			psmt3 = null;

			String sqlinsert = "insert into pending_phc_daily (sector,vessel,voyage,pol,pod,fpod,customer,sailing_date,leg,booking_id,loading_id,bl,shipment,status,reason_for_pending,bill_type,available,pod_eta) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
			psmt3 = connect.prepareStatement(sqlinsert);
			String status = "";
			hssfRow = sheet1.createRow((short) p1);

			cell = hssfRow.createCell((short) 0);
			cell.setCellValue(objPhcInvoiceBean.getSectorName());
			psmt3.setString(1, objPhcInvoiceBean.getSectorName());

			cell = hssfRow.createCell((short) 1);
			cell.setCellValue(objPhcInvoiceBean.getVesselName());
			psmt3.setString(2, objPhcInvoiceBean.getVesselName());

			cell = hssfRow.createCell((short) 2);
			cell.setCellValue(objPhcInvoiceBean.getVoyageId());
			psmt3.setString(3, objPhcInvoiceBean.getVoyageId());

			cell = hssfRow.createCell((short) 3);
			cell.setCellValue(objPhcInvoiceBean.getPol());
			psmt3.setString(4, objPhcInvoiceBean.getPol());

			cell = hssfRow.createCell((short) 4);
			cell.setCellValue(objPhcInvoiceBean.getPod());
			psmt3.setString(5, objPhcInvoiceBean.getPod());

			cell = hssfRow.createCell((short) 5);
			cell.setCellValue(objPhcInvoiceBean.getFpod());
			psmt3.setString(6, objPhcInvoiceBean.getFpod());

			cell = hssfRow.createCell((short) 6);
			cell.setCellValue(objPhcInvoiceBean.getCustomer());
			psmt3.setString(7, objPhcInvoiceBean.getCustomer());

			cell = hssfRow.createCell((short) 7);
			Date today = dt1.parse(objPhcInvoiceBean.getSailingDate());
			cell.setCellValue(today);
			cell.setCellStyle(dateCellStyle);
			psmt3.setString(8, objPhcInvoiceBean.getSailingDate());

			cell = hssfRow.createCell((short) 8);
			cell.setCellValue(objPhcInvoiceBean.getPodEta());
			psmt3.setString(18, objPhcInvoiceBean.getPodEta());

			cell = hssfRow.createCell((short) 9);
			cell.setCellValue(objPhcInvoiceBean.getLeg());
			psmt3.setString(9, objPhcInvoiceBean.getLeg());

			cell = hssfRow.createCell((short) 10);
			cell.setCellValue(objPhcInvoiceBean.getBookdtlid());
			psmt3.setString(10, objPhcInvoiceBean.getBookdtlid());

			cell = hssfRow.createCell((short) 11);
			cell.setCellValue(objPhcInvoiceBean.getLoadingNo());
			psmt3.setString(11, objPhcInvoiceBean.getLoadingNo());

			cell = hssfRow.createCell((short) 12);
			cell.setCellValue(objPhcInvoiceBean.getBlNo());
			psmt3.setString(12, objPhcInvoiceBean.getBlNo());

			cell = hssfRow.createCell((short) 13);
			cell.setCellValue(checkEmptyStringSToHypen(objPhcInvoiceBean.getShipment()));
			psmt3.setString(13, objPhcInvoiceBean.getShipment());

			cell = hssfRow.createCell((short) 14);
			status = objPhcInvoiceBean.isAvailable() ? "Ready For Invoice" : "-";
			cell.setCellValue(status);
			psmt3.setString(14, status);

			cell = hssfRow.createCell((short) 15);
			String msg = objPhcInvoiceBean.getPol().equals("PSA") ? "Out Bound" : "In Bound";
			status = !objPhcInvoiceBean.isAvailable() ? " " + msg + " details not Uploaded/Exported for this BL !" : "-";
			cell.setCellValue(status);
			psmt3.setString(15, status);

			cell = hssfRow.createCell((short) 16);
			cell.setCellValue(objPhcInvoiceBean.getPayment());
			psmt3.setString(16, objPhcInvoiceBean.getPayment());
			psmt3.setBoolean(17, objPhcInvoiceBean.isAvailable());
			psmt3.execute();

			p1++;

		}

		File fc = new File(path);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}
		FileOutputStream fileOut = new FileOutputStream(path + "Pending PHC To Be Invoiced-" + date + ".xlsx");
		wb.write(fileOut);
		fileOut.close();
		return "Pending PHC To Be Invoiced-" + date + ".xlsx";

	}

	/**
	 * @param sheet1
	 * @param wb
	 */
	private static void getheadings(XSSFSheet sheet1, XSSFWorkbook wb) {

		XSSFRow row1 = sheet1.createRow((short) 1);
		XSSFCellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		XSSFCell cell = row1.createCell((short) 0);
		cell.setCellStyle(style);
		cell.setCellValue("SECTOR");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style);
		cell.setCellValue("VESSEL");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style);
		cell.setCellValue("VOYAGE");

		cell = row1.createCell((short) 3);
		cell.setCellStyle(style);
		cell.setCellValue("POL");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style);
		cell.setCellValue("POD");

		cell = row1.createCell((short) 5);
		cell.setCellStyle(style);
		cell.setCellValue("FPOD");

		cell = row1.createCell((short) 6);
		cell.setCellStyle(style);
		cell.setCellValue("CUSTOMER");

		cell = row1.createCell((short) 7);
		cell.setCellStyle(style);
		cell.setCellValue("SAILING_DATE");

		cell = row1.createCell((short) 8);
		cell.setCellStyle(style);
		cell.setCellValue("ETA (POD)");

		cell = row1.createCell((short) 9);
		cell.setCellStyle(style);
		cell.setCellValue("LEG");

		cell = row1.createCell((short) 10);
		cell.setCellStyle(style);
		cell.setCellValue("BOOKING_ID");

		cell = row1.createCell((short) 11);
		cell.setCellStyle(style);
		cell.setCellValue("LOADING_ID");

		cell = row1.createCell((short) 12);
		cell.setCellStyle(style);
		cell.setCellValue("BL");

		cell = row1.createCell((short) 13);
		cell.setCellStyle(style);
		cell.setCellValue("SHIPMENT");

		cell = row1.createCell((short) 14);
		cell.setCellStyle(style);
		cell.setCellValue("STATUS");

		cell = row1.createCell((short) 15);
		cell.setCellStyle(style);
		cell.setCellValue("REASON FOR PENDING");

		cell = row1.createCell((short) 16);
		cell.setCellStyle(style);
		cell.setCellValue("Bill Type");

	}

	private static void setHeading(XSSFWorkbook wb, XSSFCellStyle cellStyle) {
		XSSFFont font = wb.createFont();
		font.setColor(HSSFColor.BLACK.index);
		font.setFontName("Arial");
		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 9);
		cellStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		cellStyle.setFont(font);
		cellStyle.setWrapText(true);

	}

	public static String checkEmptyStringSToHypen(String s1) {
		if (s1 == null || s1.equalsIgnoreCase("null") || s1.equals("")) {
			return "-";
		} else {
			return s1;
		}
	}

	public static String checkEmptyString(String s1) {
		if (s1 == null || s1.equalsIgnoreCase("null")) {
			return "";
		} else {
			return s1;
		}
	}

	public static int convertStringToInt(String s) {

		if (s == null || "null".equalsIgnoreCase(s)) {

			return 0;

		} else if (s.trim().length() <= 0) {

			return 0;

		} else {

			return Integer.parseInt(s);

		}

	}

	public static boolean isEmpty(String s1) {
		if (s1 == null || s1.equalsIgnoreCase("null") || s1.equals("")) {
			return true;
		} else {
			return false;
		}
	}

	public static String getPaymentType(String slNo, String type, Connection conn3) {
		String paymentType = "manual";

		try {
			PreparedStatement psmt3 = null;
			ResultSet rst3 = null;
			String sql3 = "";
			slNo = slNo.replace("-", ",");
			// slNo = "8976,8977";
			if (slNo != null && !slNo.isEmpty()) {
				if (type.equalsIgnoreCase("I")) {
					System.out.println("select string_agg(case when payment='Y' then 'Manual Inv.' else 'System Inv.' end,',') from inbound_tans_local_dtl where id in (" + slNo
							+ ")");
					sql3 = "select string_agg(case when payment='Y' then 'Paid/Manual Inv.' else 'Not Paid/System Inv.' end,',') as type from inbound_tans_local_dtl where id in ("
							+ slNo + ")";

					psmt3 = conn3.prepareStatement(sql3);
					rst3 = psmt3.executeQuery();
					while (rst3.next()) {
						paymentType = rst3.getString("type");
					}

					// paymentType =
					// jdbcTemplate.queryForObject("select string_agg(case when payment='Y' then 'Manual Inv.' else 'System Inv.' end,',') from inbound_tans_local_dtl where id in ("
					// + slNo + ")",String.class);
				} else if (type.equalsIgnoreCase("O")) {
					sql3 = "select string_agg(case when payment='Y' then 'Paid/Manual Inv.' else 'Not Paid/System Inv.' end,',') as type from outbound_tans_local_dtl where id in ("
							+ slNo + ")";

					psmt3 = conn3.prepareStatement(sql3);
					rst3 = psmt3.executeQuery();
					while (rst3.next()) {
						paymentType = rst3.getString("type");
					}
					// paymentType =
					// jdbcTemplate.queryForObject("select string_agg(case when payment='Y' then 'Manual Inv.' else 'System Inv.' end,',') from outbound_tans_local_dtl where id in ("
					// + slNo + ")",String.class);
				}
			} else {
				paymentType = "Pending";
			}
			psmt3.close();
			rst3.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return paymentType;
	}

}





//-------------------------------------old----------------------------
//package com.feedertech.Schedulers;
//
//import java.io.File;
//import java.io.FileOutputStream;
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.text.SimpleDateFormat;
//import java.util.ArrayList;
//import java.util.Collection;
//import java.util.Collections;
//import java.util.Date;
//import java.util.HashMap;
//import java.util.HashSet;
//import java.util.List;
//import java.util.Map;
//import java.util.Set;
//
//import org.apache.poi.hssf.usermodel.HSSFCellStyle;
//import org.apache.poi.hssf.usermodel.HSSFFont;
//import org.apache.poi.hssf.util.HSSFColor;
//import org.apache.poi.ss.util.CellRangeAddress;
//import org.apache.poi.xssf.usermodel.XSSFCell;
//import org.apache.poi.xssf.usermodel.XSSFCellStyle;
//import org.apache.poi.xssf.usermodel.XSSFDataFormat;
//import org.apache.poi.xssf.usermodel.XSSFFont;
//import org.apache.poi.xssf.usermodel.XSSFPrintSetup;
//import org.apache.poi.xssf.usermodel.XSSFRow;
//import org.apache.poi.xssf.usermodel.XSSFSheet;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.stereotype.Component;
//
//import com.feedertech.finance.invoice.invoicegenerate.Email;
//import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
//
//
//
//@Component("PendingPHCToBeInvoiced")
//public class PendingPHCToBeInvoiced extends MailUtility {
//
//	@Autowired
//	JdbcTemplate jdbcTemplate;
//	
//	@Value("${export.files.path.schedulers}")
//	public String path;
//
//	public void runScheduleJob() throws Exception {
//		Connection conn = null;
//		
//			
//		conn = jdbcTemplate.getDataSource().getConnection();
//
//		List<PHCInvoiceBean> pendingInvoiceList=null;
//		List<PHCInvoiceBean> pendingToPhcInvoiceList=new ArrayList<>();
//		List<PHCInvoiceBean> outPendingInvoiceList=null;
//		List<PHCInvoiceBean> inPendingInvoiceList=null;
//
//		Set<String> pendingVoaygeList=new HashSet<>();
//		PHCInvoiceBean objTotPHCInvoiceBean =null;
//		Map<String,String> payerMap=null;
//
//		try {
//
//			
//
//			String date = null;
//			PreparedStatement ps2 = conn
//					.prepareStatement("select to_char(current_date,'dd-mm-yy') ");
//			ResultSet rsw = ps2.executeQuery();
//			while (rsw.next()) {
//				date = rsw.getString(1);
//			}
//			rsw.close();
//			ps2.close();
//
//
//
//            java.util.Date today = new java.util.Date();
//
//			String pendingVoyage="select distinct voyage_no from inbound_tans_local_dtl where invoiced=0  and voyage_no is not null and voyage_no !='' and voyage_no not in ('TESTING-0004')  "
//					+" union all "
//					+" select distinct voyage_no from outbound_tans_local_dtl  where invoiced=0 and voyage_no is not null and voyage_no !='' and voyage_no not in ('TESTING-0004') order by voyage_no ";
//
//			PreparedStatement psVoyage = conn.prepareStatement(pendingVoyage);
//			ResultSet rsVoyage = psVoyage.executeQuery();
//			while (rsVoyage.next()) {
//				String voyage= rsVoyage.getString(1);
//				pendingVoaygeList.add(voyage);
//			}
//			rsVoyage.close();
//			psVoyage.close();
//			System.out.println("Opening time ==============>"+today.getTime());
//		for(String voy :pendingVoaygeList){
//						System.out.println("Voyage---"+voy);
//						String cyShipment ="";
//						String bl="BL0076525,BL0090513,BL0090514,BL0093934,BL0093927,BL0084898,BL0090377,BL0099130,BL0095307,BL0076542,BL0096134,BL0097859,BL0100976";
//						String slNo="";
//						PreparedStatement psmt  =null;
//						ResultSet rst =null;
//						pendingInvoiceList=new ArrayList<>();
//						String getTotalFlsApprvdDetailsFrmJul ="select bookdtlid,loadingNo,blNo,originalbl,vesselName,voyageId,sectorName,pol,port_Sequence::int as polSeq,pod, "
//								+" pod_seq::int as podSeq,fpod,pot,customer,mloCode,sailingDate,leg,flag,shipment,blremarks as remarks,podeta "
//								+" from view_phc_pending_list_test where   to_date(sailingDate,'dd/mm/yyyy')>to_date('01/07/2016', 'dd/mm/yyyy') and blno is not null and voyageId ='"+voy+"' and blno not in ('BL0076525','BL0090513','BL0090514','BL0100976','BL0093934','BL0093927','BL0084898','BL0090377','BL0099130','BL0095307','BL0076542','BL0096134','BL0097859') and blno not in(select bl_no from exclusion_bl ) order by voyageId,port_Sequence::int,pod_seq::int";
///*union  SELECT phc_invoice_bl_dtl.bl_no FROM phc_invoice_bl_dtl*/
//						psmt = conn.prepareStatement(getTotalFlsApprvdDetailsFrmJul);
//						rst = psmt.executeQuery();
//						while (rst.next()) {
//							objTotPHCInvoiceBean = new PHCInvoiceBean();
//							objTotPHCInvoiceBean.setBookdtlid(rst.getString("bookdtlid"));
//							objTotPHCInvoiceBean.setLoadingNo(rst.getString("loadingNo"));
//							objTotPHCInvoiceBean.setBlNo(rst.getString("blNo"));
//							objTotPHCInvoiceBean.setOriginalbl(rst.getString("originalbl"));
//							objTotPHCInvoiceBean.setVesselName(rst.getString("vesselName"));
//							objTotPHCInvoiceBean.setVoyageId(rst.getString("voyageId"));
//							objTotPHCInvoiceBean.setSectorName(rst.getString("sectorName"));
//							objTotPHCInvoiceBean.setPol(rst.getString("pol"));
//							objTotPHCInvoiceBean.setPolSeq(rst.getInt("polSeq"));
//							objTotPHCInvoiceBean.setPod(rst.getString("pod"));
//							objTotPHCInvoiceBean.setPodSeq(rst.getInt("podSeq"));
//							objTotPHCInvoiceBean.setFpod(rst.getString("fpod"));
//							objTotPHCInvoiceBean.setPot(rst.getString("pot"));
//							objTotPHCInvoiceBean.setCustomer(rst.getString("customer"));
//							objTotPHCInvoiceBean.setMloCode(rst.getString("mloCode"));
//							objTotPHCInvoiceBean.setSailingDate(rst.getString("sailingDate"));
//							objTotPHCInvoiceBean.setLeg(rst.getString("leg"));
//							objTotPHCInvoiceBean.setFlag(rst.getString("flag"));
//							objTotPHCInvoiceBean.setShipment(rst.getString("shipment"));
//							objTotPHCInvoiceBean.setRemarks(rst.getString("remarks"));
//							objTotPHCInvoiceBean.setPodEta(rst.getString("podeta"));
//							pendingInvoiceList.add(objTotPHCInvoiceBean);
//						}
//						rst.close();
//						psmt.close();
//
//
//						/**
//						 *  Out Bound Details
//						 */
//						outPendingInvoiceList=new ArrayList<>();
//						String sql="select voyage_no as voyageId,ft_mlo as mloCode,pol_seq as polSeq,pol_code as pol,"
//								+ " pod_Sequence as podSeq,pod_code as pod,fpod_code as fpod,local_ts_ind as service,id as slNo,(m20+m40+m45) as totEmpty ,(d20+d40+d45+r20+r40+oog20+oog40+ri20+ri40+di20+di40+mi20+mi40+imco_20+imco_40) as totCount,bl,(di20+di40+mi20+mi40+imco_20+imco_40) as totDg,payment,payer_name "
//								+ " from outbound_tans_local_dtl where  voyage_no ='"+voy+"'  and ft_Slot_ac ='BA1000' and invoiced=0 ";
//
//						psmt = conn.prepareStatement(sql);
//						rst = psmt.executeQuery();
//						while (rst.next()) {
//							objTotPHCInvoiceBean = new PHCInvoiceBean();
//							objTotPHCInvoiceBean.setVoyageId(rst.getString("voyageId"));
//							objTotPHCInvoiceBean.setMloCode(rst.getString("mloCode"));
//							objTotPHCInvoiceBean.setPol(rst.getString("pol"));
//							objTotPHCInvoiceBean.setPolSeq(rst.getInt("polSeq"));
//							objTotPHCInvoiceBean.setPod(rst.getString("pod"));
//							objTotPHCInvoiceBean.setPodSeq(rst.getInt("podSeq"));
//							objTotPHCInvoiceBean.setFpod(rst.getString("fpod"));
//							objTotPHCInvoiceBean.setService(rst.getString("service"));
//							objTotPHCInvoiceBean.setSlNo(rst.getString("slNo"));
//							objTotPHCInvoiceBean.setTotMty(rst.getInt("totEmpty"));
//							objTotPHCInvoiceBean.setTotCount(rst.getInt("totCount"));
//							objTotPHCInvoiceBean.setDocBl(rst.getInt("bl"));
//							objTotPHCInvoiceBean.setTotDg(rst.getInt("totDg"));
//							objTotPHCInvoiceBean.setPayment(rst.getString("payment"));
//							objTotPHCInvoiceBean.setPayer(rst.getString("payer_name"));
//							outPendingInvoiceList.add(objTotPHCInvoiceBean);
//						}
//						rst.close();
//						psmt.close();
//
//						/**
//						 *  In Bound Details
//						 */
//
//						inPendingInvoiceList=new ArrayList<>();
//						sql="select voyage_no as voyageId,ft_mlo_code as mloCode,pol_seq as polSeq,pol_code as pol,"
//								+ " pod_Seq as podSeq,pod_code as pod,fpod_code as fpod,local_ts_ind as service,id as slNo,ft_mlo as payer,(m20+m40+m45) as totEmpty ,(d20+d40+d45+r20+r40+oog20+oog40+ri20+ri40+di20+di40+mi20+mi40+imco_20+imco_40) as totCount,bl,(di20+di40+mi20+mi40+imco_20+imco_40) as totDg,payment"
//								+ " from inbound_tans_local_dtl where   voyage_no ='"+voy+"' AND  ft_Slot_ac ='BA1000' and invoiced=0 and ft_mlo_code is not null ";
//
//						psmt = conn.prepareStatement(sql);
//						rst = psmt.executeQuery();
//						while (rst.next()) {
//							objTotPHCInvoiceBean = new PHCInvoiceBean();
//							objTotPHCInvoiceBean.setVoyageId(rst.getString("voyageId"));
//							objTotPHCInvoiceBean.setMloCode(rst.getString("mloCode"));
//							objTotPHCInvoiceBean.setPol(rst.getString("pol"));
//							objTotPHCInvoiceBean.setPolSeq(rst.getInt("polSeq"));
//							objTotPHCInvoiceBean.setPod(rst.getString("pod"));
//							objTotPHCInvoiceBean.setPodSeq(rst.getInt("podSeq"));
//							objTotPHCInvoiceBean.setFpod(rst.getString("fpod"));
//							objTotPHCInvoiceBean.setService(rst.getString("service"));
//							objTotPHCInvoiceBean.setSlNo(rst.getString("slNo"));
//							objTotPHCInvoiceBean.setTotMty(rst.getInt("totEmpty"));
//							objTotPHCInvoiceBean.setTotCount(rst.getInt("totCount"));
//							objTotPHCInvoiceBean.setDocBl(rst.getInt("bl"));
//							objTotPHCInvoiceBean.setTotDg(rst.getInt("totDg"));
//							objTotPHCInvoiceBean.setPayment(rst.getString("payment"));
//							inPendingInvoiceList.add(objTotPHCInvoiceBean);
//						}
//						rst.close();
//						psmt.close();
//
//
//
//					if(!outPendingInvoiceList.isEmpty()){
//						for(PHCInvoiceBean objInvoiceBeanNew : pendingInvoiceList){
//							String shipment=checkEmptyStringSToHypen(objInvoiceBeanNew.getShipment());
//							if (!shipment.equals("-")) {
//							String cyShipmentarr[]=shipment.split("/");
//							cyShipment =cyShipmentarr[0].substring(0,2);
//							}
//							slNo="";
//							Map<String, String> payerMapOut = new HashMap<>();
//							for(PHCInvoiceBean outBoundObj:outPendingInvoiceList){
//								if((objInvoiceBeanNew.getVoyageId().equalsIgnoreCase(outBoundObj.getVoyageId()))
//										&& (objInvoiceBeanNew.getPol().equalsIgnoreCase(outBoundObj.getPol()))
//										&& (objInvoiceBeanNew.getPod().equalsIgnoreCase(outBoundObj.getPod()))
//										&& (objInvoiceBeanNew.getFpod().equalsIgnoreCase(outBoundObj.getFpod()))
//										&& (objInvoiceBeanNew.getMloCode().equalsIgnoreCase(outBoundObj.getMloCode()))
//										&& (objInvoiceBeanNew.getPolSeq() == outBoundObj.getPolSeq())
//										&& (objInvoiceBeanNew.getPodSeq() == outBoundObj.getPodSeq())
//										){
//									String service =checkEmptyString(outBoundObj.getService());
//									if (service.equals("R")) {
//										service = "L";
//									}
//
//									 /*if ((shipment.equals("CY/CY") || cyShipment.equals("CY") ) && service.equals("T") && outBoundObj.getTotDg() == 0 ) {
//										bl +=bl.equals("") ? objInvoiceBeanNew.getBlNo() : ","+objInvoiceBeanNew.getBlNo();
//										if(convertStringToInt(String.valueOf(outBoundObj.getDocBl())) > 0){
//											slNo += slNo.equals("") ? outBoundObj.getSlNo() : ","+outBoundObj.getSlNo();
//										}
//									}else if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && outBoundObj.getTotMty() > 0 && outBoundObj.getTotCount() == 0) {
//										bl +=bl.equals("") ? objInvoiceBeanNew.getBlNo() : ","+objInvoiceBeanNew.getBlNo();
//										if(convertStringToInt(String.valueOf(outBoundObj.getDocBl())) > 0){
//											slNo += slNo.equals("") ? outBoundObj.getSlNo() : ","+outBoundObj.getSlNo();
//										}
//									}else{
//										slNo += slNo.equals("") ? outBoundObj.getSlNo() : ","+outBoundObj.getSlNo();
//									}*/
//
//									if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && service.equals("T") && outBoundObj.getTotDg() == 0) {
//										bl += bl.equals("") ? objInvoiceBeanNew.getBlNo() : "," + objInvoiceBeanNew.getBlNo();
//										if (convertStringToInt(String.valueOf(outBoundObj.getDocBl())) > 0) {
//											if(!isEmpty(outBoundObj.getPayer())){
//												if (payerMapOut.containsKey(outBoundObj.getPayer())) {
//													String slDtl = payerMapOut.get(outBoundObj.getPayer());
//													String temp1 = slDtl.equals("") ? outBoundObj.getSlNo() : slDtl + "-" + outBoundObj.getSlNo();
//													payerMapOut.remove(outBoundObj.getPayer());
//													payerMapOut.put(outBoundObj.getPayer(), temp1);
//												} else {
//													payerMapOut.put(outBoundObj.getPayer(), outBoundObj.getSlNo());
//												}
//											}else{
//											slNo += slNo.equals("") ? outBoundObj.getSlNo() : "," + outBoundObj.getSlNo();
//											}
//										}
//
//									} else if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && outBoundObj.getTotMty() > 0 && outBoundObj.getTotCount() == 0) {
//										bl += bl.equals("") ? objInvoiceBeanNew.getBlNo() : "," + objInvoiceBeanNew.getBlNo();
//										if (convertStringToInt(String.valueOf(outBoundObj.getDocBl())) > 0) {
//											if(!isEmpty(outBoundObj.getPayer())){
//												if (payerMapOut.containsKey(outBoundObj.getPayer())) {
//													String slDtl = payerMapOut.get(outBoundObj.getPayer());
//													String temp1 = slDtl.equals("") ? outBoundObj.getSlNo() : slDtl + "-" + outBoundObj.getSlNo();
//													payerMapOut.remove(outBoundObj.getPayer());
//													payerMapOut.put(outBoundObj.getPayer(), temp1);
//												} else {
//													payerMapOut.put(outBoundObj.getPayer(), outBoundObj.getSlNo());
//												}
//											}else{
//												slNo += slNo.equals("") ? outBoundObj.getSlNo() : "," + outBoundObj.getSlNo();
//											}
//										}
//									} else {
//										if(!isEmpty(outBoundObj.getPayer())){
//											if (payerMapOut.containsKey(outBoundObj.getPayer())) {
//												String slDtl = payerMapOut.get(outBoundObj.getPayer());
//												String temp1 = slDtl.equals("") ? outBoundObj.getSlNo() : slDtl + "-" + outBoundObj.getSlNo();
//												payerMapOut.remove(outBoundObj.getPayer());
//												payerMapOut.put(outBoundObj.getPayer(), temp1);
//											} else {
//												payerMapOut.put(outBoundObj.getPayer(), outBoundObj.getSlNo());
//											}
//										}else{
//											slNo += slNo.equals("") ? outBoundObj.getSlNo() : "," + outBoundObj.getSlNo();
//										}
//									}
//								}
//							}
//							if(!slNo.equals("")){
//								bl +=bl.equals("") ? objInvoiceBeanNew.getBlNo() : ","+objInvoiceBeanNew.getBlNo();
//								objInvoiceBeanNew.setSlNo(slNo);
//								objInvoiceBeanNew.setAvailable(true);
//								pendingToPhcInvoiceList.add(objInvoiceBeanNew);
//							}
//							if (!payerMapOut.isEmpty()) {
//								Collection<String> payerOutDetails = payerMapOut.values();
//								for (String mapPayerOutBoundDetail : payerOutDetails) {
//									bl += bl.equals("") ? objInvoiceBeanNew.getBlNo() : "," + objInvoiceBeanNew.getBlNo();
//									PHCInvoiceBean objPhcInvoiceBean = new PHCInvoiceBean();
//									objPhcInvoiceBean.setBlNo(objInvoiceBeanNew.getBlNo());
//									objPhcInvoiceBean.setOriginalbl(objInvoiceBeanNew.getOriginalbl());
//									objPhcInvoiceBean.setBookdtlid(objInvoiceBeanNew.getBookdtlid());
//									objPhcInvoiceBean.setLoadingNo(objInvoiceBeanNew.getLoadingNo());
//									objPhcInvoiceBean.setSectorName(objInvoiceBeanNew.getSectorName());
//									objPhcInvoiceBean.setVesselName(objInvoiceBeanNew.getVesselName());
//									objPhcInvoiceBean.setVoyageId(objInvoiceBeanNew.getVoyageId());
//									objPhcInvoiceBean.setPolSeq(objInvoiceBeanNew.getPolSeq());
//									objPhcInvoiceBean.setPol(objInvoiceBeanNew.getPol());
//									objPhcInvoiceBean.setPodSeq(objInvoiceBeanNew.getPodSeq());
//									objPhcInvoiceBean.setPod(objInvoiceBeanNew.getPod());
//									objPhcInvoiceBean.setFpod(objInvoiceBeanNew.getFpod());
//									objPhcInvoiceBean.setPot(objInvoiceBeanNew.getPot());
//									objPhcInvoiceBean.setCustomer(objInvoiceBeanNew.getCustomer());
//									objPhcInvoiceBean.setMloCode(objInvoiceBeanNew.getMloCode());
//									objPhcInvoiceBean.setSailingDate(objInvoiceBeanNew.getSailingDate());
//									objPhcInvoiceBean.setFlag(objInvoiceBeanNew.getFlag());
//									objPhcInvoiceBean.setLeg(objInvoiceBeanNew.getLeg());
//									objPhcInvoiceBean.setShipment(objInvoiceBeanNew.getShipment());
//									objPhcInvoiceBean.setRemarks(objInvoiceBeanNew.getRemarks());
//									objPhcInvoiceBean.setPodEta(objInvoiceBeanNew.getPodEta());
//									objPhcInvoiceBean.setSlNo(mapPayerOutBoundDetail);
//									objPhcInvoiceBean.setAvailable(true);
//									objPhcInvoiceBean.setPayment(getPaymentType(mapPayerOutBoundDetail,"O",conn));
//									pendingToPhcInvoiceList.add(objPhcInvoiceBean);
//								}
//							}
//						}
//					}
//					if(!inPendingInvoiceList.isEmpty()){
//						slNo="";
//						for(PHCInvoiceBean objInvoiceBeanNew : pendingInvoiceList){
//							String shipment=checkEmptyStringSToHypen(objInvoiceBeanNew.getShipment());
//							if (!shipment.equals("-")) {
//								String cyShipmentarr[] = shipment.split("/");
//								if (cyShipmentarr.length > 1) {
//									cyShipment = cyShipmentarr[1];
//								} else {
//									cyShipment = cyShipmentarr[0];
//								}
//							}
//							slNo="";
//							payerMap=new HashMap<>();
//							for(PHCInvoiceBean inBoundObj:inPendingInvoiceList){
//								if((objInvoiceBeanNew.getVoyageId().equalsIgnoreCase(inBoundObj.getVoyageId()))
//										&& (objInvoiceBeanNew.getPol().equalsIgnoreCase(inBoundObj.getPol()))
//										&& (objInvoiceBeanNew.getPod().equalsIgnoreCase(inBoundObj.getPod()))
//										&& (objInvoiceBeanNew.getFpod().equalsIgnoreCase(inBoundObj.getFpod()))
//										&& (objInvoiceBeanNew.getMloCode().equalsIgnoreCase(inBoundObj.getMloCode()))
//										&& (objInvoiceBeanNew.getPolSeq() == inBoundObj.getPolSeq())
//										&& (objInvoiceBeanNew.getPodSeq() == inBoundObj.getPodSeq())
//										){
//									String service =checkEmptyString(inBoundObj.getService());
//									if (service.equals("R")) {
//										service = "L";
//									}
//
//									 if ((shipment.equals("CY/CY") || cyShipment.equals("CY") ) && service.equals("T") &&  inBoundObj.getTotDg() == 0) {
//										bl +=bl.equals("") ? objInvoiceBeanNew.getBlNo() : ","+objInvoiceBeanNew.getBlNo();
//
//										if(convertStringToInt(String.valueOf(inBoundObj.getDocBl())) > 0){
//											if(payerMap.containsKey(inBoundObj.getPayer())){
//												String slDtl=payerMap.get(inBoundObj.getPayer());
//												String temp1 = slDtl.equals("") ? inBoundObj.getSlNo() : slDtl +"-"+inBoundObj.getSlNo();
//												payerMap.remove(inBoundObj.getPayer());
//												payerMap.put(inBoundObj.getPayer(), temp1);
//											}else{
//												payerMap.put(inBoundObj.getPayer(),inBoundObj.getSlNo());
//											}
//										}
//
//									}else if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && inBoundObj.getTotMty() > 0 && inBoundObj.getTotCount() == 0) {
//										bl +=bl.equals("") ? objInvoiceBeanNew.getBlNo() : ","+objInvoiceBeanNew.getBlNo();
//
//										if(convertStringToInt(String.valueOf(inBoundObj.getDocBl())) > 0){
//											if(payerMap.containsKey(inBoundObj.getPayer())){
//												String slDtl=payerMap.get(inBoundObj.getPayer());
//												String temp1 = slDtl.equals("") ? inBoundObj.getSlNo() : slDtl +"-"+inBoundObj.getSlNo();
//												payerMap.remove(inBoundObj.getPayer());
//												payerMap.put(inBoundObj.getPayer(), temp1);
//											}else{
//												payerMap.put(inBoundObj.getPayer(),inBoundObj.getSlNo());
//											}
//										}
//
//									}else {
//										if(payerMap.containsKey(inBoundObj.getPayer())){
//											String slDtl=payerMap.get(inBoundObj.getPayer());
//											String temp1 = slDtl.equals("") ? inBoundObj.getSlNo() : slDtl +"-"+inBoundObj.getSlNo();
//											payerMap.remove(inBoundObj.getPayer());
//											payerMap.put(inBoundObj.getPayer(), temp1);
//										}else{
//											payerMap.put(inBoundObj.getPayer(),inBoundObj.getSlNo());
//										}
//									}
//
//
//								}
//							}
//							if(!payerMap.isEmpty()){
//								Collection<String> payerDetails=payerMap.values();
//								for(String mapPayerDetail:payerDetails){
//									bl +=bl.equals("") ? objInvoiceBeanNew.getBlNo() : ","+objInvoiceBeanNew.getBlNo();
//									PHCInvoiceBean objPhcInvoiceBeanNew =new PHCInvoiceBean();
//									objPhcInvoiceBeanNew.setBlNo(objInvoiceBeanNew.getBlNo());
//									objPhcInvoiceBeanNew.setOriginalbl(objInvoiceBeanNew.getOriginalbl());
//									objPhcInvoiceBeanNew.setBookdtlid(objInvoiceBeanNew.getBookdtlid());
//									objPhcInvoiceBeanNew.setLoadingNo(objInvoiceBeanNew.getLoadingNo());
//									objPhcInvoiceBeanNew.setSectorName(objInvoiceBeanNew.getSectorName());
//									objPhcInvoiceBeanNew.setVesselName(objInvoiceBeanNew.getVesselName());
//									objPhcInvoiceBeanNew.setVoyageId(objInvoiceBeanNew.getVoyageId());
//									objPhcInvoiceBeanNew.setPolSeq(objInvoiceBeanNew.getPolSeq());
//									objPhcInvoiceBeanNew.setPol(objInvoiceBeanNew.getPol());
//									objPhcInvoiceBeanNew.setPodSeq(objInvoiceBeanNew.getPodSeq());
//									objPhcInvoiceBeanNew.setPod(objInvoiceBeanNew.getPod());
//									objPhcInvoiceBeanNew.setFpod(objInvoiceBeanNew.getFpod());
//									objPhcInvoiceBeanNew.setPot(objInvoiceBeanNew.getPot());
//									objPhcInvoiceBeanNew.setCustomer(objInvoiceBeanNew.getCustomer());
//									objPhcInvoiceBeanNew.setMloCode(objInvoiceBeanNew.getMloCode());
//									objPhcInvoiceBeanNew.setSailingDate(objInvoiceBeanNew.getSailingDate());
//									objPhcInvoiceBeanNew.setFlag(objInvoiceBeanNew.getFlag());
//									objPhcInvoiceBeanNew.setLeg(objInvoiceBeanNew.getLeg());
//									objPhcInvoiceBeanNew.setShipment(objInvoiceBeanNew.getShipment());
//									objPhcInvoiceBeanNew.setRemarks(objInvoiceBeanNew.getRemarks());
//									objPhcInvoiceBeanNew.setPodEta(objInvoiceBeanNew.getPodEta());
//									objPhcInvoiceBeanNew.setSlNo(mapPayerDetail);
//									objPhcInvoiceBeanNew.setAvailable(true);
//									objPhcInvoiceBeanNew.setPayment(getPaymentType(mapPayerDetail,"I",conn));
//									pendingToPhcInvoiceList.add(objPhcInvoiceBeanNew);
//								}
//							}
//						}
//					}
//					if (!bl.equals("")) {
//						String[] bllist = bl.split(",");
//						bl = "";
//						for (int i = 0; i < bllist.length; i++) {
//							bl += "'" + bllist[i] + "',";
//						}
//						StringBuilder str = new StringBuilder(bl);
//						bl = str.replace(bl.lastIndexOf(","), bl.lastIndexOf(",") + 1, "").toString();
//					}
//						sql="  select bookdtlid,loadingNo,blNo,originalbl,vesselName,voyageId,sectorName,pol,port_Sequence::int as polSeq,pod,"
//								+ " pod_seq::int as podSeq,fpod,pot,customer,mloCode,sailingDate,leg,flag,shipment,blremarks as remarks, podeta "
//								+ " from view_phc_pending_list_test where to_date(sailingDate,'dd/mm/yyyy')>to_date('01/08/2016', 'dd/mm/yyyy') and blno is not null and  blno not in ( SELECT phc_invoice_bl_dtl.bl_no FROM phc_invoice_bl_dtl union select bl_no from exclusion_bl) and voyageid='"+voy+"'";
//						if(!bl.equals("")){
//							sql += 	"and blno not in ("+bl+") ORDER BY port_Sequence::int";
//						}else{
//							sql += " ORDER BY port_Sequence::int";
//						}
//
//						psmt = conn.prepareStatement(sql);
//						rst = psmt.executeQuery();
//						while (rst.next()) {
//							objTotPHCInvoiceBean = new PHCInvoiceBean();
//							objTotPHCInvoiceBean.setBookdtlid(rst.getString("bookdtlid"));
//							objTotPHCInvoiceBean.setLoadingNo(rst.getString("loadingNo"));
//							objTotPHCInvoiceBean.setBlNo(rst.getString("blNo"));
//							objTotPHCInvoiceBean.setOriginalbl(rst.getString("originalbl"));
//							objTotPHCInvoiceBean.setVesselName(rst.getString("vesselName"));
//							objTotPHCInvoiceBean.setVoyageId(rst.getString("voyageId"));
//							objTotPHCInvoiceBean.setSectorName(rst.getString("sectorName"));
//							objTotPHCInvoiceBean.setPol(rst.getString("pol"));
//							objTotPHCInvoiceBean.setPolSeq(rst.getInt("polSeq"));
//							objTotPHCInvoiceBean.setPod(rst.getString("pod"));
//							objTotPHCInvoiceBean.setPodSeq(rst.getInt("podSeq"));
//							objTotPHCInvoiceBean.setFpod(rst.getString("fpod"));
//							objTotPHCInvoiceBean.setPot(rst.getString("pot"));
//							objTotPHCInvoiceBean.setCustomer(rst.getString("customer"));
//							objTotPHCInvoiceBean.setMloCode(rst.getString("mloCode"));
//							objTotPHCInvoiceBean.setSailingDate(rst.getString("sailingDate"));
//							objTotPHCInvoiceBean.setLeg(rst.getString("leg"));
//							objTotPHCInvoiceBean.setFlag(rst.getString("flag"));
//							objTotPHCInvoiceBean.setShipment(rst.getString("shipment"));
//							objTotPHCInvoiceBean.setRemarks(rst.getString("remarks"));
//							objTotPHCInvoiceBean.setPodEta(rst.getString("podeta"));
//							objTotPHCInvoiceBean.setAvailable(false);
//							pendingToPhcInvoiceList.add(objTotPHCInvoiceBean);
//						}
//						rst.close();
//						psmt.close();
//		}
//				Collections.sort(pendingToPhcInvoiceList , new PHCInvoiceBean());
//
//			String filename = createExceltomail(pendingToPhcInvoiceList, date,conn, path);
//
//			File fc = new File(path);
//			if (fc.exists()) {
//			} else {
//				fc.mkdirs();
//			}
//
//			 System.out.println(path);
//
//			Email email = new Email();
//
//			String from = "appsupport@marsaocean.com";
//
//
////           String[] to = {"iffah@feedertech.sg","support@feedertech.sg"};
//           String[] to = {"support@feedertech.sg"};
//
//
////	        String[] to = {"md.abbasworld@gmail.com"};
//			email.setFromEmailAddress(from);
//			email.setToEmailAddress(to);
//
//			StringBuffer st = new StringBuffer();
//
//			st.append("Save the attachment in local folder (eg. Desktop) and open with Microsoft excel.");
//			st.append("\n\n\n Thanks,\n Team - Feedertech");
//
//			email.setBodyText(st.toString());
//			email.setSubject("Pending PHC to be Invoiced - Feedertech ");
//
//			sendMailNewId(email, path + filename);
//
//		} catch (Exception e) {
//			e.printStackTrace();
//
//			throw e;
//
//		}
//	}
//
//	public static String createExceltomail(List<PHCInvoiceBean> pendingToPhcInvoiceList, String date,Connection connect, String path)
//			throws Exception {
//
//
//
//		XSSFWorkbook wb = new XSSFWorkbook();
//		XSSFSheet sheet1 = wb.createSheet("Pending PHC");
//		sheet1.setZoom(4, 5);
//		XSSFRow header = sheet1.createRow((short) 0);
//		XSSFCellStyle style = wb.createCellStyle();
//		XSSFFont font = wb.createFont();
//
//		font.setFontHeight((short) 200);
//		font.setFontName("Arial");
//		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
//		style.setFont(font);
//		style.setAlignment(XSSFCellStyle.ALIGN_CENTER);
//		XSSFCell cell = header.createCell((short) 0);
//		cell.setCellStyle(style);
//		cell.setCellValue("Pending PHC");
//
//		sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 30));
//
//		sheet1.setFitToPage(true);
//		sheet1.setMargin((short) 0, 0.20);
//		sheet1.setMargin((short) 1, 0.20);
//		sheet1.setMargin((short) 2, 0.20);
//		sheet1.setMargin((short) 3, 0.20);
//		XSSFPrintSetup ps = sheet1.getPrintSetup();
//
//		// sheet1.setAutobreaks(true);
//
//		ps.setFitHeight((short) 1);
//		ps.setFitWidth((short) 1);
//		ps.setFooterMargin(0);
//		ps.setLandscape(true);
//		ps.setLeftToRight(true);
//		ps.setScale((short) 75);
//		ps.setPaperSize((short) 9);
//		ps.setHeaderMargin(0);
//		getheadings(sheet1, wb);
//		XSSFRow hssfRow = null;
//
//		int p1 = 2;
//
//		//CellStyle dateCellStyle = wb.createCellStyle();
//
//		XSSFCellStyle dateCellStyle = wb.createCellStyle();
//
//		XSSFDataFormat dataFormat = wb.createDataFormat();
//		short format = dataFormat.getFormat("dd/MM/yyyy");
//		dateCellStyle.setDataFormat(format);
//
//		SimpleDateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy");
//		String sqldelete = "delete from pending_phc_daily ";
//		PreparedStatement psmt3  =null;
//		psmt3=connect.prepareStatement(sqldelete);
//		psmt3.execute();
//
//			for(PHCInvoiceBean objPhcInvoiceBean : pendingToPhcInvoiceList){
//			    
//			    psmt3  =null;
//			    
//			    String sqlinsert = "insert into pending_phc_daily (sector,vessel,voyage,pol,pod,fpod,customer,sailing_date,leg,booking_id,loading_id,bl,shipment,status,reason_for_pending,bill_type,available,pod_eta) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
//			    psmt3=connect.prepareStatement(sqlinsert);
//							String status="";
//							hssfRow = sheet1.createRow((short) p1);
//
//							cell = hssfRow.createCell((short) 0);
//							cell.setCellValue(objPhcInvoiceBean.getSectorName());
//							psmt3.setString(1,objPhcInvoiceBean.getSectorName());
//
//							cell = hssfRow.createCell((short) 1);
//							cell.setCellValue(objPhcInvoiceBean.getVesselName());
//							psmt3.setString(2,objPhcInvoiceBean.getVesselName());
//
//							cell = hssfRow.createCell((short) 2);
//							cell.setCellValue(objPhcInvoiceBean.getVoyageId());
//							psmt3.setString(3,objPhcInvoiceBean.getVoyageId());
//
//							cell = hssfRow.createCell((short) 3);
//							cell.setCellValue(objPhcInvoiceBean.getPol());
//							psmt3.setString(4,objPhcInvoiceBean.getPol());
//
//							cell = hssfRow.createCell((short) 4);
//							cell.setCellValue(objPhcInvoiceBean.getPod());
//							psmt3.setString(5,objPhcInvoiceBean.getPod());
//
//							cell = hssfRow.createCell((short) 5);
//							cell.setCellValue(objPhcInvoiceBean.getFpod());
//							psmt3.setString(6,objPhcInvoiceBean.getFpod());
//
//
//							cell = hssfRow.createCell((short) 6);
//							cell.setCellValue(objPhcInvoiceBean.getCustomer());
//							psmt3.setString(7,objPhcInvoiceBean.getCustomer());
//
//							cell = hssfRow.createCell((short) 7);
//							Date today = dt1.parse(objPhcInvoiceBean.getSailingDate());
//							cell.setCellValue(today);
//							cell.setCellStyle(dateCellStyle);
//							psmt3.setString(8,objPhcInvoiceBean.getSailingDate());
//
//                            cell = hssfRow.createCell((short) 8);
//							cell.setCellValue(objPhcInvoiceBean.getPodEta());
//							psmt3.setString(18,objPhcInvoiceBean.getPodEta());
//							
//							cell = hssfRow.createCell((short) 9);
//							cell.setCellValue(objPhcInvoiceBean.getLeg());
//							psmt3.setString(9,objPhcInvoiceBean.getLeg());
//
//							cell = hssfRow.createCell((short) 10);
//							cell.setCellValue(objPhcInvoiceBean.getBookdtlid());
//							psmt3.setString(10,objPhcInvoiceBean.getBookdtlid());
//
//							cell = hssfRow.createCell((short) 11);
//							cell.setCellValue(objPhcInvoiceBean.getLoadingNo());
//							psmt3.setString(11,objPhcInvoiceBean.getLoadingNo());
//
//							cell = hssfRow.createCell((short) 12);
//							cell.setCellValue(objPhcInvoiceBean.getBlNo());
//							psmt3.setString(12,objPhcInvoiceBean.getBlNo());
//
//							cell = hssfRow.createCell((short) 13);
//							cell.setCellValue(checkEmptyStringSToHypen(objPhcInvoiceBean.getShipment()));
//							psmt3.setString(13,objPhcInvoiceBean.getShipment());
//
//							cell = hssfRow.createCell((short) 14);
//							status= objPhcInvoiceBean.isAvailable() ? "Ready For Invoice" : "-";
//							cell.setCellValue(status);
//							psmt3.setString(14,status);
//
//							cell = hssfRow.createCell((short) 15);
//							String msg =objPhcInvoiceBean.getPol().equals("PSA") ? "Out Bound" : "In Bound";
//							status= !objPhcInvoiceBean.isAvailable() ? " "+msg+" details not Uploaded/Exported for this BL !" : "-";
//							cell.setCellValue(status);
//							psmt3.setString(15,status);
//							
//							cell = hssfRow.createCell((short) 16);
//							cell.setCellValue(objPhcInvoiceBean.getPayment());
//							psmt3.setString(16,objPhcInvoiceBean.getPayment());
//							psmt3.setBoolean(17,objPhcInvoiceBean.isAvailable());
//							psmt3.execute();
//
//			p1++;
//
//		}
//
//
//
//		File fc = new File(path);
//		if (fc.exists()) {
//
//		} else {
//			fc.mkdirs();
//		}
//		FileOutputStream fileOut = new FileOutputStream(path+ "Pending PHC To Be Invoiced-" + date + ".xlsx");
//		wb.write(fileOut);
//		fileOut.close();
//		return "Pending PHC To Be Invoiced-" + date + ".xlsx";
//
//
//	}
//
//	/**
//	 * @param sheet1
//	 * @param wb
//	 */
//	private static void getheadings(XSSFSheet sheet1, XSSFWorkbook wb) {
//
//					XSSFRow row1 = sheet1.createRow((short) 1);
//					XSSFCellStyle style = wb.createCellStyle();
//					setHeading(wb, style);
//
//					XSSFCell cell = row1.createCell((short) 0);
//					cell.setCellStyle(style);
//					cell.setCellValue("SECTOR");
//
//					cell = row1.createCell((short) 1);
//					cell.setCellStyle(style);
//					cell.setCellValue("VESSEL");
//
//					cell = row1.createCell((short) 2);
//					cell.setCellStyle(style);
//					cell.setCellValue("VOYAGE");
//
//					cell = row1.createCell((short) 3);
//					cell.setCellStyle(style);
//					cell.setCellValue("POL");
//
//					cell = row1.createCell((short) 4);
//					cell.setCellStyle(style);
//					cell.setCellValue("POD");
//
//					cell = row1.createCell((short) 5);
//					cell.setCellStyle(style);
//					cell.setCellValue("FPOD");
//
//
//					cell = row1.createCell((short) 6);
//					cell.setCellStyle(style);
//					cell.setCellValue("CUSTOMER");
//
//					cell = row1.createCell((short) 7);
//					cell.setCellStyle(style);
//					cell.setCellValue("SAILING_DATE");
//					
//					cell = row1.createCell((short) 8);
//					cell.setCellStyle(style);
//					cell.setCellValue("ETA (POD)");
//
//					cell = row1.createCell((short) 9);
//					cell.setCellStyle(style);
//					cell.setCellValue("LEG");
//
//					cell = row1.createCell((short) 10);
//					cell.setCellStyle(style);
//					cell.setCellValue("BOOKING_ID");
//
//					cell = row1.createCell((short) 11);
//					cell.setCellStyle(style);
//					cell.setCellValue("LOADING_ID");
//
//					cell = row1.createCell((short) 12);
//					cell.setCellStyle(style);
//					cell.setCellValue("BL");
//
//                    cell = row1.createCell((short) 13);
//					cell.setCellStyle(style);
//    				cell.setCellValue("SHIPMENT");
//
//					cell = row1.createCell((short) 14);
//					cell.setCellStyle(style);
//					cell.setCellValue("STATUS");
//
//					cell = row1.createCell((short) 15);
//					cell.setCellStyle(style);
//    				cell.setCellValue("REASON FOR PENDING");
//    				
//    				cell = row1.createCell((short) 16);
//					cell.setCellStyle(style);
//    				cell.setCellValue("Bill Type");
//
//	}
//
//	private static void setHeading(XSSFWorkbook wb, XSSFCellStyle cellStyle) {
//		XSSFFont font = wb.createFont();
//		font.setColor(HSSFColor.BLACK.index);
//		font.setFontName("Arial");
//		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
//		font.setFontHeightInPoints((short) 9);
//		cellStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
//		cellStyle.setFont(font);
//		cellStyle.setWrapText(true);
//
//	}
//
//
//
//	public static String checkEmptyStringSToHypen(String s1) {
//			if (s1 == null || s1.equalsIgnoreCase("null") || s1.equals("") ) {
//				return "-";
//			} else {
//				return s1;
//			}
//		}
//
//		public static String checkEmptyString(String s1) {
//			if (s1 == null || s1.equalsIgnoreCase("null")) {
//				return "";
//			} else {
//				return s1;
//			}
//	}
//		public static int convertStringToInt(String s) {
//
//			if (s == null || "null".equalsIgnoreCase(s)) {
//
//				return 0;
//
//			} else if (s.trim().length() <= 0) {
//
//				return 0;
//
//			} else {
//
//				return Integer.parseInt(s);
//
//			}
//
//	}
//	public static boolean isEmpty(String s1) {
//		if (s1 == null || s1.equalsIgnoreCase("null") || s1.equals("")) {
//			return true;
//		} else {
//			return false;
//		}
//	}
//
//    
//    public static String getPaymentType(String slNo,String type,Connection conn3){
//		String paymentType = "manual";
//
//            try{
//			PreparedStatement psmt3  =null;
//			ResultSet rst3 =null;
//			String sql3 = "";
//			slNo = slNo.replace("-", ",");
////			slNo = "8976,8977";
//			if(slNo!=null && !slNo.isEmpty()){
//			if(type.equalsIgnoreCase("I")){
//				System.out.println("select string_agg(case when payment='Y' then 'Manual Inv.' else 'System Inv.' end,',') from inbound_tans_local_dtl where id in (" + slNo + ")");
//				sql3="select string_agg(case when payment='Y' then 'Paid/Manual Inv.' else 'Not Paid/System Inv.' end,',') as type from inbound_tans_local_dtl where id in (" + slNo + ")";
//
//						psmt3 = conn3.prepareStatement(sql3);
//						rst3 = psmt3.executeQuery();
//						while (rst3.next()) {
//						   paymentType= rst3.getString("type");
//						}
//			
//				//paymentType = jdbcTemplate.queryForObject("select string_agg(case when payment='Y' then 'Manual Inv.' else 'System Inv.' end,',') from inbound_tans_local_dtl where id in (" + slNo + ")",String.class);
//			}else if(type.equalsIgnoreCase("O")){
//				sql3="select string_agg(case when payment='Y' then 'Paid/Manual Inv.' else 'Not Paid/System Inv.' end,',') as type from outbound_tans_local_dtl where id in (" + slNo + ")";
//
//						psmt3 = conn3.prepareStatement(sql3);
//						rst3 = psmt3.executeQuery();
//						while (rst3.next()) {
//						   paymentType= rst3.getString("type");
//						}
//				//paymentType = jdbcTemplate.queryForObject("select string_agg(case when payment='Y' then 'Manual Inv.' else 'System Inv.' end,',') from outbound_tans_local_dtl where id in (" + slNo + ")",String.class);
//			}
//			}else{
//				paymentType = "Pending";
//			}
//			    psmt3.close();
//			    rst3.close();
//		
//		}catch(Exception e){
//			e.printStackTrace();
//		}
//		return paymentType;
//	}
//
//}
