package com.feedertech.finance.phcinvoice;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.finance.invoice.phcinvoicenew.PHCFilterBean;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewBean;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewDetailBean;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewQueryUtil;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewResultBean;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceOutandInBound;
import com.feedertech.finance.transaction.pendingBL.PendingBLBeanDTO;
@Repository
public class PHCInvoiceDaoNewImpl implements PHCInvoiceDAONew {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	DecimalFormat df = new DecimalFormat("#.##");
	@Override
	public List<PHCInvoiceBeanNew> viewPendingPhcToInvoiceList(PHCFilterBean objPHCInvoiceBean,String mode) {
		List<PHCInvoiceBeanNew> pendingToPhcInvoiceList = new ArrayList<>();
		List<PHCInvoiceBeanNew> pendingInvoiceList = null;
		
		String sql = "";
		try{

			sql = PHCInvoiceQueryUtilNew.SELECT_PENDING_PHC_INVOICE(objPHCInvoiceBean,mode);
			pendingInvoiceList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(PHCInvoiceBeanNew.class));

//			pendingToPhcInvoiceList = getPendingBill(objPHCInvoiceBean,pendingInvoiceList);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return pendingInvoiceList;
	}

	@Override
	public PHCInvoiceNewResultBean viewPhcDetail(String blNo, Integer flag, String bookdtlid, String slNo,String payer,String Quotshipment,String mode) {
		PHCInvoiceNewResultBean objPhcInvoiceNewResultBean = new PHCInvoiceNewResultBean();
		PHCInvoiceNewBean objPHCInvoiceBean = new PHCInvoiceNewBean();
		List<PHCInvoiceNewDetailBean> lphcInvoiceNewdtls = new ArrayList<>();
		List<PHCInvoiceNewDetailBean> lphcDoorOpenDtls = new ArrayList<>();
		List<PHCInvoiceOutandInBound> lobjPhcInAndOutboundDtl = null;
		String port = "", service = "", conType = "", sql = null, shipment = "", error = "", cyShipment = "";
		try {

			slNo = slNo.replace("-", ",");
			if (flag > 1) {
				sql = PHCInvoiceQueryUtilNew.GET_2LEG_PHC_DTL(bookdtlid);
			} else {
				sql = PHCInvoiceQueryUtilNew.SELECT_PENDING_PHC_INVOICE(blNo);
			}
			objPHCInvoiceBean = jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));
			shipment = CommonExcelUtils.checkEmptyString(Quotshipment).replaceAll("3", "/");
			if (flag > 1) {
				objPHCInvoiceBean.setFlag(String.valueOf(flag));
				objPHCInvoiceBean.setBlNo(blNo);
			}

			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.getExrate, objPHCInvoiceBean.getSailingdt());
			for (Map<String, Object> row2 : rows2) {
				objPHCInvoiceBean.setExchangeRate(Double.parseDouble(row2.get("round").toString()));
			}

			List<PHCInvoiceNewDetailBean> phcContainerRatedtls = jdbcTemplate.query(PHCInvoiceNewQueryUtil.GET_CONTAINER_RATE_DETAILS,
					new BeanPropertyRowMapper<>(PHCInvoiceNewDetailBean.class));
			if (("PSA".equals(objPHCInvoiceBean.getPol().trim())) || ("PSA".equals(objPHCInvoiceBean.getPod().trim()))) {
				port = "PSA";
			}

	/////////new change to check valid detail for the loading////////
//				if(mode.equals("A")){
//					String tableName = "PSA".equals(objPHCInvoiceBean.getPol().trim()) ? "outbound_tans_local_dtl" : "inbound_tans_local_dtl";
//					////get proper detail id that suit the loading record////
//					String qry = "with l as (select m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40,imco_20,imco_40,mi20,mi40,di20,di40,mh40,dh40,rh40,total_weight From loading_summary "
//							+ " where loading_id  in(select loading_no from bill_of_lading_hdr  where bl_no  ='"+blNo+"')), "
//							+ "d as(select * from "+tableName+" where id in ("+slNo+")) select id as sl_no from l join d on l.m20= d.m20 and "
//							+ "l.m40=d.m40 and l.m45=d.m45  and l.d20=d.d20  and l.d40=d.d40  and l.d45=d.d45   and l.oog20=d.oog20  and l.oog40=d.oog40 "
//							+ "  and l.imco_20=d.imco_20 and l.imco_40=d.imco_40 and l.mi20=d.mi20 and l.mi40=d.mi40 and l.di20=d.di20 and l.di40=d.di40 "
//							+ "and l.mh40=d.mh40 and l.dh40=d.dh40 and l.rh40=d.rh40 and ( -1<(l.total_weight -d.weight) ) and ( (l.total_weight -d.weight)<1 )";
//					List<Map<String, Object>> rows = jdbcTemplate.queryForList(qry);
//					if(rows==null || rows.size()!=1){////eliminating multiple records(rarely possible)
//						qry = "	with l as (select  m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40,imco_20,imco_40,mi20,mi40,di20,di40,mh40,dh40,rh40,total_weight From loading_summary  where loading_id  in(select loading_no from bill_of_lading_hdr  where bl_no  ='"+blNo+"')),"
//								+ "	d as(select   string_agg(id::text,',')id,sum(m20)m20,sum(m40)m40,sum(m45)m45,sum(d20)d20,sum(d40)d40,sum(d45)d45,sum(r20)r20,sum(r40)r40,sum(oog20)oog20,sum(oog40)oog40,sum(ri20)ri20,sum(ri40)ri40,sum(imco_20)imco_20,sum(imco_40)imco_40,sum(mi20)mi20,sum(mi40)mi40,"
//								+ "sum(di20)di20,sum(di40)di40,sum(mh40)mh40,sum(dh40)dh40,sum(rh40)rh40,sum(weight)weight from "+tableName+" where id in ("+slNo+")) "
//								+ "select id as sl_no from l join d on l.m20= d.m20 and l.m40=d.m40 and l.m45=d.m45  and l.d20=d.d20  and l.d40=d.d40  and l.d45=d.d45 and l.r20=d.r20 and l.r40=d.r40 and l.oog20=d.oog20  and l.oog40=d.oog40 and l.ri20=d.ri20 and l.ri40=d.ri40 and l.imco_20=d.imco_20 "
//								+ "and l.imco_40=d.imco_40 and l.mi20=d.mi20 and l.mi40=d.mi40 and l.di20=d.di20 and l.di40=d.di40 and l.mh40=d.mh40 and l.dh40=d.dh40 and l.rh40=d.rh40 and l.total_weight =d.weight";
//						rows = jdbcTemplate.queryForList(qry);
//						if(rows!=null && rows.size()!=0){
//							for (Map<String, Object> row : rows) {
//								slNo = row.get("sl_no").toString();
//							}
//						}else{
//							slNo = "0";
//						}
//					}else if(rows.size()==1){
//						for (Map<String, Object> row : rows) {
//							slNo =   row.get("sl_no").toString();
//						}
//					}else{
//						slNo = "0";
//					}
//				}
				String slNoAppend = "and id in (" + slNo + ")";
				///////////////////////////////end///////////////////
			if ("PSA".equals(objPHCInvoiceBean.getPol().trim())) {
				lobjPhcInAndOutboundDtl = jdbcTemplate.query(PHCInvoiceQueryUtilNew.S_GET_OUT_BOUND_PHC_DTLS + slNoAppend, new Object[] { objPHCInvoiceBean.getVoyage(),
						objPHCInvoiceBean.getPol(), Integer.parseInt(objPHCInvoiceBean.getPolSeq()), objPHCInvoiceBean.getPod(), Integer.parseInt(objPHCInvoiceBean.getPodSeq()),
						objPHCInvoiceBean.getFpod(), objPHCInvoiceBean.getMlo() }, new BeanPropertyRowMapper<>(PHCInvoiceOutandInBound.class));
				if (!shipment.equals("-")) {
					String cyShipmentarr[] = shipment.split("/");
					cyShipment = cyShipmentarr[0].substring(0, 2).toUpperCase();
				}
			} else if ("PSA".equals(objPHCInvoiceBean.getPod().trim())) {
				lobjPhcInAndOutboundDtl = jdbcTemplate.query(PHCInvoiceQueryUtilNew.S_GET_IN_BOUND_PHC_DTLS + slNoAppend, new Object[] { objPHCInvoiceBean.getVoyage(),
						objPHCInvoiceBean.getPol(), Integer.parseInt(objPHCInvoiceBean.getPolSeq()), objPHCInvoiceBean.getPod(), Integer.parseInt(objPHCInvoiceBean.getPodSeq()),
						objPHCInvoiceBean.getFpod(), objPHCInvoiceBean.getMlo() }, new BeanPropertyRowMapper<>(PHCInvoiceOutandInBound.class));
				if (!shipment.equals("-")) {
					String cyShipmentarr[] = shipment.split("/");
					if (cyShipmentarr.length > 1) {
						cyShipment = cyShipmentarr[1].toUpperCase();
					} else {
						cyShipment = cyShipmentarr[0].toUpperCase();
					}
				}
			}

			/**
			 * BL FEE/ Doc Fee & DOOR OPEN FEE
			 */
			int i = 1, blCounts = 0;
			double feeRate = 0.0;
			int doCount=0;
			SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			Date currDate = new Date();
			Date parDate = df.parse("15/03/2018");
			objPHCInvoiceBean.setDtlSlNo(slNo);
			for (PHCInvoiceOutandInBound objPhcInvoiceOutandInBound : lobjPhcInAndOutboundDtl) {
				blCounts += CommonExcelUtils.convertStringToInt(objPhcInvoiceOutandInBound.getBlCount());
				feeRate += CommonExcelUtils.convertStringToDouble(String.valueOf(objPhcInvoiceOutandInBound.getDoFee()));
				if( ("PSA".equals(objPHCInvoiceBean.getPol().trim()) || "PSA".equals(objPHCInvoiceBean.getPod().trim()) ) && i == 1) {
					List<Map<String, Object>> payerDetails = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.sGet_payer, new Object[] { payer });
					if (payerDetails.size() > 0) {
						for (Map<String, Object> iteratePayerDetails : payerDetails) {
							objPHCInvoiceBean.setAccountName(CommonExcelUtils.checkEmptyString(String.valueOf(iteratePayerDetails.get("payerId"))));
							objPHCInvoiceBean.setAcctName(CommonExcelUtils.checkEmptyString(String.valueOf(iteratePayerDetails.get("payerName"))));
						}
						i++;
					}
				}
				
				if(objPhcInvoiceOutandInBound.getDo20()!=null && objPhcInvoiceOutandInBound.getDo20()>0){
					PHCInvoiceNewDetailBean doorOpenBean = new PHCInvoiceNewDetailBean();
					doorOpenBean.setCrdtlAccountHead("THC AT SINGAPORE");
					doorOpenBean.setService(objPhcInvoiceOutandInBound.getService().equals("L") ? "LOCAL" : "TRANSHIPMENT");
					doorOpenBean.setConType("DO20");
					doorOpenBean.setNoOfCon(objPhcInvoiceOutandInBound.getDo20()+"");
					String contRate = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.GET_INDV_CONTAINER_RATE_DETAILS,String.class,port,objPhcInvoiceOutandInBound.getService(),"DO20" );
					double tcamount = objPhcInvoiceOutandInBound.getDo20() * Double.parseDouble(contRate);
					double bcamount = tcamount / objPHCInvoiceBean.getExchangeRate();
					doorOpenBean.setConRate(Double.parseDouble(contRate));
					doorOpenBean.setTcamount(tcamount);
					doorOpenBean.setBcamount(Double.valueOf(df.format(bcamount)));
					doorOpenBean.setSlNo(i);
					doorOpenBean.setSelect(true);
					lphcDoorOpenDtls.add(doorOpenBean);
				}
				if(objPhcInvoiceOutandInBound.getDo40()!=null && objPhcInvoiceOutandInBound.getDo40()>0){
					PHCInvoiceNewDetailBean doorOpenBean = new PHCInvoiceNewDetailBean();
					doorOpenBean.setCrdtlAccountHead("THC AT SINGAPORE");
					doorOpenBean.setService(objPhcInvoiceOutandInBound.getService().equals("L") ? "LOCAL" : "TRANSHIPMENT");
					doorOpenBean.setConType("DO40");
					doorOpenBean.setNoOfCon(objPhcInvoiceOutandInBound.getDo40()+"");
					String contRate = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.GET_INDV_CONTAINER_RATE_DETAILS,String.class,port,objPhcInvoiceOutandInBound.getService(),"DO40" );
					double tcamount = objPhcInvoiceOutandInBound.getDo40() * Double.parseDouble(contRate);
					double bcamount = tcamount / objPHCInvoiceBean.getExchangeRate();
					doorOpenBean.setConRate(Double.parseDouble(contRate));
					doorOpenBean.setTcamount(tcamount);
					doorOpenBean.setBcamount(Double.valueOf(df.format(bcamount)));
					doorOpenBean.setSlNo(i);
					doorOpenBean.setSelect(true);
					lphcDoorOpenDtls.add(doorOpenBean);
				}
				
				currDate = df.parse(objPhcInvoiceOutandInBound.getCreatedDate());
			}
			i = 1;
			if (blCounts >= 1) {
				objPHCInvoiceBean.setFeeType("DOCUMENTATION FEE / BL FEE");
				objPHCInvoiceBean.setNoOfBill(String.valueOf(blCounts));
				if (feeRate > 0) {
					objPHCInvoiceBean.setFeeRate(feeRate);
				} else {
					if(currDate.compareTo(parDate)>=0){
						objPHCInvoiceBean.setFeeRate(140);
					}else{
						objPHCInvoiceBean.setFeeRate(130);
					}
//					objPHCInvoiceBean.setFeeRate(130);
				}
			} else {
				objPHCInvoiceBean.setFeeType("DOCUMENTATION FEE / BL FEE");
				objPHCInvoiceBean.setNoOfBill("0");
				objPHCInvoiceBean.setFeeRate(0);
			}

			if (lobjPhcInAndOutboundDtl.size() > 0) {
				for (PHCInvoiceOutandInBound objPhcInvoiceOutandInBound : lobjPhcInAndOutboundDtl) {
					service = objPhcInvoiceOutandInBound.getService();
					if (service.equals("R")) {
						service = "L";
					}

					if (objPhcInvoiceOutandInBound.getM20() > 0) {
						int tempm20 = objPhcInvoiceOutandInBound.getM20() - objPhcInvoiceOutandInBound.getMi20();
						if (tempm20 > 0) {
							conType = cyShipment.contains("CY") ? "CYMT20" : "MT20";
							if ((cyShipment.equals("CY") && (service.equals("T") || service.equals("L"))) || (shipment.equals("CY/CY"))) {
								lphcInvoiceNewdtls.add(getListPhcInvoiceNewDtlZero(service, conType, tempm20, objPhcInvoiceOutandInBound.getSlNo()));
							} else {
								PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, tempm20, phcContainerRatedtls,
										objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo(), objPHCInvoiceBean.getMlo(), objPHCInvoiceBean.getSectorId());
								if (objNewDetailBean != null) {
									lphcInvoiceNewdtls.add(objNewDetailBean);
								} else {
									objNewDetailBean = getListPhcInvoiceNewDtlZero(service, conType, tempm20, objPhcInvoiceOutandInBound.getSlNo());
									lphcInvoiceNewdtls.add(objNewDetailBean);
								}
							}
						}
					}
					if (objPhcInvoiceOutandInBound.getMi20() > 0) {
						conType = cyShipment.contains("CY") ? "CYMI20" : "MI20";
						PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getMi20(), phcContainerRatedtls,
								objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo(), objPHCInvoiceBean.getMlo(), objPHCInvoiceBean.getSectorId());
						if (objNewDetailBean != null) {
							lphcInvoiceNewdtls.add(objNewDetailBean);
						} else {
							objNewDetailBean = getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getMi20(), objPhcInvoiceOutandInBound.getSlNo());
							lphcInvoiceNewdtls.add(objNewDetailBean);
						}
					}
					if (objPhcInvoiceOutandInBound.getM40() > 0) {
						int tempm40 = objPhcInvoiceOutandInBound.getM40() - objPhcInvoiceOutandInBound.getMi40();
						if (tempm40 > 0) {
							conType = cyShipment.contains("CY") ? "CYMT40" : "MT40";
							if ((cyShipment.equals("CY") && (service.equals("T") || service.equals("L"))) || (shipment.equals("CY/CY"))) {
								lphcInvoiceNewdtls.add(getListPhcInvoiceNewDtlZero(service, conType, tempm40, objPhcInvoiceOutandInBound.getSlNo()));
							} else {
								PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, tempm40, phcContainerRatedtls,
										objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo(), objPHCInvoiceBean.getMlo(), objPHCInvoiceBean.getSectorId());
								if (objNewDetailBean != null) {
									lphcInvoiceNewdtls.add(objNewDetailBean);
								} else {
									objNewDetailBean = getListPhcInvoiceNewDtlZero(service, conType, tempm40, objPhcInvoiceOutandInBound.getSlNo());
									lphcInvoiceNewdtls.add(objNewDetailBean);
								}
							}
						}
					}
					if (objPhcInvoiceOutandInBound.getMi40() > 0) {
						conType = cyShipment.contains("CY") ? "CYMI40" : "MI40";
						PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getMi40(), phcContainerRatedtls,
								objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo(), objPHCInvoiceBean.getMlo(), objPHCInvoiceBean.getSectorId());
						if (objNewDetailBean != null) {
							lphcInvoiceNewdtls.add(objNewDetailBean);
						} else {
							objNewDetailBean = getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getMi40(), objPhcInvoiceOutandInBound.getSlNo());
							lphcInvoiceNewdtls.add(objNewDetailBean);
						}
					}
					if (objPhcInvoiceOutandInBound.getM45() > 0) {
						conType = cyShipment.contains("CY") ? "CYMT45" : "MT45";
						if ((cyShipment.equals("CY") && (service.equals("T") || service.equals("L"))) || (shipment.equals("CY/CY"))) {
							lphcInvoiceNewdtls.add(getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getM45(), objPhcInvoiceOutandInBound.getSlNo()));
						} else {
							PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getM45(), phcContainerRatedtls,
									objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo(), objPHCInvoiceBean.getMlo(), objPHCInvoiceBean.getSectorId());
							if (objNewDetailBean != null) {
								lphcInvoiceNewdtls.add(objNewDetailBean);
							} else {
								objNewDetailBean = getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getM45(), objPhcInvoiceOutandInBound.getSlNo());
								lphcInvoiceNewdtls.add(objNewDetailBean);
							}
						}
					}

					if (objPhcInvoiceOutandInBound.getD20() > 0) {
						int tempd20 = objPhcInvoiceOutandInBound.getD20() - objPhcInvoiceOutandInBound.getDi20();
						if (tempd20 > 0) {
							conType = cyShipment.contains("CY") ? "CYD20" : "D20";
							if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && service.equals("T")) {
								lphcInvoiceNewdtls.add(getListPhcInvoiceNewDtlZero(service, conType, tempd20, objPhcInvoiceOutandInBound.getSlNo()));
							} else {
								PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, tempd20, phcContainerRatedtls,
										objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo(), objPHCInvoiceBean.getMlo(), objPHCInvoiceBean.getSectorId());
								if (objNewDetailBean != null) {
									lphcInvoiceNewdtls.add(objNewDetailBean);
								} else {
									objNewDetailBean = getListPhcInvoiceNewDtlZero(service, conType, tempd20, objPhcInvoiceOutandInBound.getSlNo());
									lphcInvoiceNewdtls.add(objNewDetailBean);
								}
							}
						}
					}
					if (objPhcInvoiceOutandInBound.getDi20() > 0 || objPhcInvoiceOutandInBound.getImco20() > 0) {
						conType = cyShipment.contains("CY") ? "CYDG20" : "DG20";
						int totcount = objPhcInvoiceOutandInBound.getDi20() + objPhcInvoiceOutandInBound.getImco20();
						PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, totcount, phcContainerRatedtls,
								objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo(), objPHCInvoiceBean.getMlo(), objPHCInvoiceBean.getSectorId());
						if (objNewDetailBean != null) {
							lphcInvoiceNewdtls.add(objNewDetailBean);
						} else {
							objNewDetailBean = getListPhcInvoiceNewDtlZero(service, conType, totcount, objPhcInvoiceOutandInBound.getSlNo());
							lphcInvoiceNewdtls.add(objNewDetailBean);
						}
					}

					if (objPhcInvoiceOutandInBound.getD40() > 0) {
						int tempd40 = objPhcInvoiceOutandInBound.getD40() - objPhcInvoiceOutandInBound.getDi40();
						if (tempd40 > 0) {
							conType = cyShipment.contains("CY") ? "CYD40" : "D40";
							if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && service.equals("T")) {
								lphcInvoiceNewdtls.add(getListPhcInvoiceNewDtlZero(service, conType, tempd40, objPhcInvoiceOutandInBound.getSlNo()));
							} else {
								PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, tempd40, phcContainerRatedtls,
										objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo(), objPHCInvoiceBean.getMlo(), objPHCInvoiceBean.getSectorId());
								if (objNewDetailBean != null) {
									lphcInvoiceNewdtls.add(objNewDetailBean);
								} else {
									objNewDetailBean = getListPhcInvoiceNewDtlZero(service, conType, tempd40, objPhcInvoiceOutandInBound.getSlNo());
									lphcInvoiceNewdtls.add(objNewDetailBean);
								}
							}
						}
					}
					if (objPhcInvoiceOutandInBound.getDi40() > 0 || objPhcInvoiceOutandInBound.getImco40() > 0) {
						conType = cyShipment.contains("CY") ? "CYDG40" : "DG40";
						int totcount = objPhcInvoiceOutandInBound.getDi40() + objPhcInvoiceOutandInBound.getImco40();
						PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, totcount, phcContainerRatedtls,
								objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo(), objPHCInvoiceBean.getMlo(), objPHCInvoiceBean.getSectorId());
						if (objNewDetailBean != null) {
							lphcInvoiceNewdtls.add(objNewDetailBean);
						} else {
							objNewDetailBean = getListPhcInvoiceNewDtlZero(service, conType, totcount, objPhcInvoiceOutandInBound.getSlNo());
							lphcInvoiceNewdtls.add(objNewDetailBean);
						}
					}
					if (objPhcInvoiceOutandInBound.getD45() > 0) {
						// int tempd45 = objPhcInvoiceOutandInBound.getD45() -
						// objPhcInvoiceOutandInBound.getDi40();
						int tempd45 = objPhcInvoiceOutandInBound.getD45();
						if (tempd45 > 0) {
							conType = cyShipment.contains("CY") ? "CYD45" : "D45";
							if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && service.equals("T")) {
								lphcInvoiceNewdtls.add(getListPhcInvoiceNewDtlZero(service, conType, tempd45, objPhcInvoiceOutandInBound.getSlNo()));
							} else {
								PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, tempd45, phcContainerRatedtls,
										objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo(), objPHCInvoiceBean.getMlo(), objPHCInvoiceBean.getSectorId());
								if (objNewDetailBean != null) {
									lphcInvoiceNewdtls.add(objNewDetailBean);
								} else {
									objNewDetailBean = getListPhcInvoiceNewDtlZero(service, conType, tempd45, objPhcInvoiceOutandInBound.getSlNo());
									lphcInvoiceNewdtls.add(objNewDetailBean);
									error += "Row " + (i++) + " - Container Rate Is Not Defined </br>";
								}
							}
						}
						/*
						 * if (objPhcInvoiceOutandInBound.getDi40() > 0) {
						 * conType = cyShipment.contains("CY") ? "CYDG45" :
						 * "DG45"; PHCInvoiceNewDetailBean objNewDetailBean =
						 * getListPhcInvoiceNewDtl(port, service, conType,
						 * objPhcInvoiceOutandInBound.getDi40(),
						 * phcContainerRatedtls,
						 * objPHCInvoiceBean.getExchangeRate(),
						 * objPhcInvoiceOutandInBound
						 * .getSlNo(),objPHCInvoiceBean
						 * .getMlo(),objPHCInvoiceBean.getSectorId()); if
						 * (objNewDetailBean != null) {
						 * lphcInvoiceNewdtls.add(objNewDetailBean); } else {
						 * objNewDetailBean =
						 * getListPhcInvoiceNewDtlZero(service, conType,
						 * objPhcInvoiceOutandInBound.getDi40(),
						 * objPhcInvoiceOutandInBound.getSlNo());
						 * lphcInvoiceNewdtls.add(objNewDetailBean); error +=
						 * "Row " + (i++) +
						 * " - Container Rate Is Not Defined </br>"; } }
						 */
					}

					if (objPhcInvoiceOutandInBound.getR20() > 0) {
						conType = cyShipment.contains("CY") ? "CYR20" : "R20";
						if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && service.equals("T")) {
							lphcInvoiceNewdtls.add(getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getR20(), objPhcInvoiceOutandInBound.getSlNo()));
						} else {
							PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getR20(), phcContainerRatedtls,
									objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo(), objPHCInvoiceBean.getMlo(), objPHCInvoiceBean.getSectorId());
							if (objNewDetailBean != null) {
								lphcInvoiceNewdtls.add(objNewDetailBean);
							} else {
								objNewDetailBean = getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getR20(), objPhcInvoiceOutandInBound.getSlNo());
								lphcInvoiceNewdtls.add(objNewDetailBean);
							}
						}
					}

					if (objPhcInvoiceOutandInBound.getR40() > 0) {
						conType = cyShipment.contains("CY") ? "CYR40" : "R40";
						if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && service.equals("T")) {
							lphcInvoiceNewdtls.add(getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getR40(), objPhcInvoiceOutandInBound.getSlNo()));
						} else {
							PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getR40(), phcContainerRatedtls,
									objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo(), objPHCInvoiceBean.getMlo(), objPHCInvoiceBean.getSectorId());
							if (objNewDetailBean != null) {
								lphcInvoiceNewdtls.add(objNewDetailBean);
							} else {
								objNewDetailBean = getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getR40(), objPhcInvoiceOutandInBound.getSlNo());
								lphcInvoiceNewdtls.add(objNewDetailBean);
								error += "Row " + (i++) + " - Container Rate Is Not Defined </br>";
							}
						}
					}

					if (objPhcInvoiceOutandInBound.getOog20() > 0) {
						conType = cyShipment.contains("CY") ? "CYOOG20" : "OOG20";
						if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && service.equals("T")) {
							lphcInvoiceNewdtls.add(getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getOog20(), objPhcInvoiceOutandInBound.getSlNo()));
						} else {
							PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getOog20(), phcContainerRatedtls,
									objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo(), objPHCInvoiceBean.getMlo(), objPHCInvoiceBean.getSectorId());
							if (objNewDetailBean != null) {
								lphcInvoiceNewdtls.add(objNewDetailBean);
							} else {
								objNewDetailBean = getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getOog20(), objPhcInvoiceOutandInBound.getSlNo());
								lphcInvoiceNewdtls.add(objNewDetailBean);
							}
						}
					}

					if (objPhcInvoiceOutandInBound.getOog40() > 0) {
						conType = cyShipment.contains("CY") ? "CYOOG40" : "OOG40";
						if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && service.equals("T")) {
							lphcInvoiceNewdtls.add(getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getOog40(), objPhcInvoiceOutandInBound.getSlNo()));
						} else {
							PHCInvoiceNewDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getOog40(), phcContainerRatedtls,
									objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo(), objPHCInvoiceBean.getMlo(), objPHCInvoiceBean.getSectorId());
							if (objNewDetailBean != null) {
								lphcInvoiceNewdtls.add(objNewDetailBean);
							} else {
								objNewDetailBean = getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getOog40(), objPhcInvoiceOutandInBound.getSlNo());
								lphcInvoiceNewdtls.add(objNewDetailBean);
							}
						}
					}
					
					
					if(objPhcInvoiceOutandInBound.getLulQty()!=null && objPhcInvoiceOutandInBound.getLulQty()>0){
						PHCInvoiceNewDetailBean objNewDetailBean = new PHCInvoiceNewDetailBean();
						objNewDetailBean.setCrdtlAccountHead("LASHING AND UNLASHING");
						objNewDetailBean.setService(objPhcInvoiceOutandInBound.getService().equals("L") ? "LOCAL" : "TRANSHIPMENT");
						if(objPHCInvoiceBean.getTotal20()>0 && objPHCInvoiceBean.getTotal40()==0) {
							objNewDetailBean.setConType("D20");	
						}else if(objPHCInvoiceBean.getTotal20()==0 && objPHCInvoiceBean.getTotal40()>0) {
							objNewDetailBean.setConType("D40");
						}else {
							objNewDetailBean.setConType("D20");
						}
						objNewDetailBean.setNoOfCon(objPhcInvoiceOutandInBound.getLulQty()+"");
						double tcamount = objPhcInvoiceOutandInBound.getLulAmount()* ((double) objPhcInvoiceOutandInBound.getLulQty());
						double bcamount = tcamount / objPHCInvoiceBean.getExchangeRate();
						objNewDetailBean.setConRate( objPhcInvoiceOutandInBound.getLulAmount());
						objNewDetailBean.setTcamount(tcamount);
						objNewDetailBean.setBcamount(Double.valueOf(this.df.format(bcamount)));
						objNewDetailBean.setSlNo(i);
						objNewDetailBean.setSelect(true);
						lphcInvoiceNewdtls.add(objNewDetailBean);
					}
					
					
				}
				if(objPHCInvoiceBean.getPod().equals("PSA")){
					List <String> exclusionBlList = combinedInboundInvoicing(objPHCInvoiceBean.getBlNo(),lobjPhcInAndOutboundDtl,"in");
					if(exclusionBlList!=null && exclusionBlList.size()>0){
						System.out.println("Exclusion condition");
						objPhcInvoiceNewResultBean.setMessage("Following BL will be moved to exclusion list after PHC generation"+"<br>");
						for(String bl:exclusionBlList){
							objPhcInvoiceNewResultBean.setMessage(objPhcInvoiceNewResultBean.getMessage()+bl+"<br>");
						}
					}
				}
			}
			objPHCInvoiceBean.setCredittables((ArrayList<PHCInvoiceNewDetailBean>) lphcInvoiceNewdtls);
			objPHCInvoiceBean.setDoorOpenTable((ArrayList<PHCInvoiceNewDetailBean>)lphcDoorOpenDtls);
		} catch (EmptyResultDataAccessException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		objPhcInvoiceNewResultBean.setPhcInvoice(objPHCInvoiceBean);
		objPhcInvoiceNewResultBean.setErrors(error);

		return objPhcInvoiceNewResultBean;
	}

	private PHCInvoiceNewDetailBean getListPhcInvoiceNewDtl(String port, String service, String conType, int noOfContainers, List<PHCInvoiceNewDetailBean> phcContainerRatedtls,
			double exRate, int slNo, String mlo, String sector) {
		PHCInvoiceNewDetailBean objPhcInvoiceNewDetailBean = null;
		for (PHCInvoiceNewDetailBean listdtls : phcContainerRatedtls) {
			if (port.equals(listdtls.getPortCode()) && service.equals(listdtls.getService()) && listdtls.getConType().equals(conType)) {
				objPhcInvoiceNewDetailBean = new PHCInvoiceNewDetailBean();
				objPhcInvoiceNewDetailBean.setCrdtlAccountHead("THC AT SINGAPORE");
				objPhcInvoiceNewDetailBean.setService(service.equals("L") ? "LOCAL" : "TRANSHIPMENT");
				objPhcInvoiceNewDetailBean.setConType(conType);
				objPhcInvoiceNewDetailBean.setConRate(listdtls.getConRate());
				if (mlo.equals("C00416")
						&& (CommonExcelUtils.checkEmptyString(sector).equalsIgnoreCase("IFX01") || CommonExcelUtils.checkEmptyString(sector).equalsIgnoreCase("AGI"))) {
					objPhcInvoiceNewDetailBean.setConRate(listdtls.getConRate() + 3);
				}
				objPhcInvoiceNewDetailBean.setNoOfCon(String.valueOf(noOfContainers));
				double tcamount = noOfContainers * objPhcInvoiceNewDetailBean.getConRate();
				double bcamount = tcamount / exRate;
				objPhcInvoiceNewDetailBean.setTcamount(tcamount);
				objPhcInvoiceNewDetailBean.setBcamount(Double.valueOf(df.format(bcamount)));
				objPhcInvoiceNewDetailBean.setSlNo(slNo);
				objPhcInvoiceNewDetailBean.setSelect(true);

				
			}
		}
		return objPhcInvoiceNewDetailBean;
	}
	
	private PHCInvoiceNewDetailBean getListPhcInvoiceNewDtlZero(String service, String conType, int noOfContainers, int slNo) {
		PHCInvoiceNewDetailBean objPhcInvoiceNewDtlWthZero = new PHCInvoiceNewDetailBean();
				objPhcInvoiceNewDtlWthZero.setCrdtlAccountHead("THC AT SINGAPORE");
				objPhcInvoiceNewDtlWthZero.setService(service.equals("L") ? "LOCAL" : "TRANSHIPMENT" );
				objPhcInvoiceNewDtlWthZero.setConType(conType);
				objPhcInvoiceNewDtlWthZero.setConRate(0);
				objPhcInvoiceNewDtlWthZero.setNoOfCon(String.valueOf(noOfContainers));
				objPhcInvoiceNewDtlWthZero.setTcamount(0);
				objPhcInvoiceNewDtlWthZero.setBcamount(0);
				objPhcInvoiceNewDtlWthZero.setSelect(true);
				objPhcInvoiceNewDtlWthZero.setSlNo(slNo);

				
		return objPhcInvoiceNewDtlWthZero;
	}

	@Override
	@SuppressWarnings("deprecation")
	public boolean checkBlExistWthSamePayer(String blNo, String payer,String voyageId) {
		String pyrCode="";
		int count =0;
		List<Map<String, Object>> custRows = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.getPyrAcct,
				new Object[] { payer });
		for (Map<String, Object> row2 : custRows) {
			pyrCode = CommonExcelUtils.checkEmptyString(String.valueOf(row2.get("ACCT_HEAD_CODE")));
		}
		System.out.println(pyrCode);
		if(!pyrCode.equals("")){
			count = jdbcTemplate.queryForInt(PHCInvoiceQueryUtilNew.CHECK_EXIST_PAYER, new Object[] { blNo,pyrCode });
		}else{
			count =1;
		}
		System.out.println("PHC BL count CHECK-BL-"+blNo+"payerCode-"+pyrCode+"Count="+count);
		if(count>0){
			count = jdbcTemplate.queryForInt(PHCInvoiceQueryUtilNew.CHECK_EXIST_PAYER_TS, new Object[] { blNo,pyrCode,voyageId });
			System.out.println("PHC BL FOR TS count CHECK-BL-"+blNo+"payerCode-"+pyrCode+"Count="+count);
		}
		return count > 0 ? true : false;
	}
	
	public List <String> combinedInboundInvoicing(String blNo,List<PHCInvoiceOutandInBound> inboundDtl,String inOut) {
		BasicResultBean resultBean = new BasicResultBean();
		resultBean.setSuccess(false);
		PHCInvoiceNewBean objPHCInvoiceBean = new PHCInvoiceNewBean();
		PHCInvoiceNewBean inOutBoundDetails = new PHCInvoiceNewBean();
		Boolean loadBoundDetailsMatch=false;
		List <String> exclusionBLList = new ArrayList<>();
		try{
			objPHCInvoiceBean = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.SELECT_PENDING_PHC_INVOICE(null, blNo), new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));
			String slNo="";
			for (PHCInvoiceOutandInBound objPHCInvoiceDetailBean : inboundDtl) {
				if(slNo==""){
					slNo=objPHCInvoiceDetailBean.getSlNo()+"";
					}else{
						if(!slNo.contains(objPHCInvoiceDetailBean.getSlNo()+"")){
							slNo=slNo+","+objPHCInvoiceDetailBean.getSlNo()+"";
						}
					}
			}
			String[] slList = slNo.split(",");
			Integer D20=0,D40=0,D45=0,Dh40=0,Di20=0,Di40=0,Flexi20=0,Flexi40=0,Im20=0,Im40=0,M20=0,M40=0,M45=0,Mi20=0,Mi40=0,Mh40=0,Oog20=0,Oog40=0,R20=0,R40=0,Ri20=0,Ri40=0,Rh40=0;
			for(String sNo:slList){
				inOutBoundDetails = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.GET_INBOUND_DETAILS, new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class),Integer.parseInt(sNo));

				D20=D20+inOutBoundDetails.getD20();
				D40=D40+inOutBoundDetails.getD40();
				D45=D45+inOutBoundDetails.getD45();
				Dh40=Dh40+inOutBoundDetails.getDh40();
				Di20=Di20+inOutBoundDetails.getDi20();
				Di40=Di40+inOutBoundDetails.getDi40();
				Flexi20=Flexi20+inOutBoundDetails.getFlexi20();
				Flexi40=Flexi40+inOutBoundDetails.getFlexi40();
				Im20=Im20+inOutBoundDetails.getIm20();
				Im40=Im40+inOutBoundDetails.getIm40();
				M20=M20+inOutBoundDetails.getM20();
				M40=M40+inOutBoundDetails.getM40();
				M45=M45+inOutBoundDetails.getM45();
				Mi20=Mi20+inOutBoundDetails.getMi20();
				Mi40=Mi40+inOutBoundDetails.getMi40();
				Mh40=Mh40+inOutBoundDetails.getMh40();
				Oog20=Oog20+inOutBoundDetails.getOog20();
				Oog40=Oog40+inOutBoundDetails.getOog40();
				R20=R20+inOutBoundDetails.getR20();
				R40=R40+inOutBoundDetails.getR40();
				Ri20=Ri20+inOutBoundDetails.getRi20();
				Ri40=Ri40+inOutBoundDetails.getRi40();
				Rh40=Rh40+inOutBoundDetails.getRh40();
			}
			//			if(inOut=="Inbound"){
//			}else if(inOut=="Outbound"){
//				inOutBoundDetails = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.GET_OUTBOUND_DETAILS, new BeanPropertyRowMapper<PHCInvoiceNewBean>(PHCInvoiceNewBean.class),slNo);
//			}
			if(objPHCInvoiceBean.getD20()>=D20 && objPHCInvoiceBean.getD40()>=D40 && 
					objPHCInvoiceBean.getD45()>=D45 && objPHCInvoiceBean.getDh40()>=Dh40 &&
					 objPHCInvoiceBean.getDi20()>=Di20 && objPHCInvoiceBean.getDi40()>=Di40 && 
					  objPHCInvoiceBean.getFlexi20()>=Flexi20 && objPHCInvoiceBean.getFlexi40()>=Flexi40 &&
					  objPHCInvoiceBean.getIm20()>=Im20 && objPHCInvoiceBean.getIm40()>=Im40 && 
					  objPHCInvoiceBean.getM20()>=M20 && objPHCInvoiceBean.getM40()>=M40 && objPHCInvoiceBean.getM45()>=M45 &&
					  objPHCInvoiceBean.getMi20()>=Mi20 && objPHCInvoiceBean.getMi40()>=Mi40 && objPHCInvoiceBean.getMh40()>=Mh40 &&
					  objPHCInvoiceBean.getOog20()>=Oog20 && objPHCInvoiceBean.getOog40()>=Oog40 &&
					  objPHCInvoiceBean.getR20()>=R20 && objPHCInvoiceBean.getR40()>=R40 &&
					  objPHCInvoiceBean.getRi20()>=Ri20 && objPHCInvoiceBean.getRi40()>=Ri40 && objPHCInvoiceBean.getRh40()>=Rh40 ){
				/////BL count matches with inbound details
				loadBoundDetailsMatch=true;
			}
			if(!loadBoundDetailsMatch){
				///////if BL details doesnt match exactly with bound details//////// 
				List<Map<String, Object>> excBlList = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.EXCLUSION_BL_LIST, blNo,blNo );
				for (Map<String, Object> row2 : excBlList) {
					exclusionBLList.add(CommonExcelUtils.checkEmptyString(String.valueOf(row2.get("blNo"))));
				}
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		resultBean.setSuccess(true);
		return exclusionBLList;
	}

	public String getPaymentType(String slNo,String type){
		String paymentType = "manual";
		try{
			slNo = slNo.replace("-", ",");
//			slNo = "8976,8977";
			if(slNo!=null && !slNo.isEmpty()){
			if(type.equalsIgnoreCase("I")){
//				System.out.println("select string_agg(case when manualinvoice='Y' then 'Manual Inv.' else 'System Inv.' end,',') from inbound_tans_local_dtl where id in (" + slNo + ")");
//				paymentType = jdbcTemplate.queryForObject("select string_agg(case when manualinvoice='Y' then 'Manual Inv.' else 'System Inv.' end,',') from inbound_tans_local_dtl where id in (" + slNo + ")",String.class);
				paymentType = jdbcTemplate.queryForObject("select string_agg(case when payment='Y' then 'Paid/Manual Inv.' else 'Not Paid/System Inv.' end,',') from inbound_tans_local_dtl where id in (" + slNo + ")",String.class);
			}else if(type.equalsIgnoreCase("O")){
				paymentType = jdbcTemplate.queryForObject("select string_agg(case when payment='Y' then 'Paid/Manual Inv.' else 'Not Paid/System Inv.' end,',') from outbound_tans_local_dtl where id in (" + slNo + ")",String.class);
			}
			}else{
				paymentType = "Pending";
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return paymentType;
	}
	
	@Override
	public List<PHCInvoiceBeanNew> getPendingBill(PHCFilterBean objPHCInvoiceBean,List<PHCInvoiceBeanNew> pendingInvoiceList){
		List<PHCInvoiceBeanNew> pendingToPhcInvoiceList = new ArrayList<>();
		String shipment = "",cyShipment = "",slNo="",service = "",bl="",sql = "";
		Map<String, String> payerMap = null;
		Map<String, String> payerMapOut=null;
		PHCInvoiceBeanNew objPhcInvoiceBeanNew = null;
		List<PHCInvoiceBeanNew> lsOutBoundDetails = null;
		List<PHCInvoiceBeanNew> lsInBoundDetails = null;
		
		/**
		 * Out Bound Details
		 */
		sql = PHCInvoiceQueryUtilNew.GET_OUT_BOUND_DETAILS(objPHCInvoiceBean);
		lsOutBoundDetails = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(PHCInvoiceBeanNew.class));

		/**
		 * In Bound Details
		 */

		sql = PHCInvoiceQueryUtilNew.GET_IN_BOUND_DETAILS(objPHCInvoiceBean);
		lsInBoundDetails = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(PHCInvoiceBeanNew.class));

		
		if (!lsOutBoundDetails.isEmpty()) {
			for (PHCInvoiceBeanNew objInvoiceBeanNew : pendingInvoiceList) {
				for(PHCInvoiceNewBean quotList : objInvoiceBeanNew.getQuoteList()){
					Boolean DISChargeIncluded = false;
					if(quotList.getDisChargeIncluded()!=null && quotList.getDisChargeIncluded().equalsIgnoreCase("Y")){
						DISChargeIncluded = true;
						System.out.println("PHC NOT INVOICED BECAUSE OF QUOTATION-"+quotList.getQuotationNo()+" for BL NO. "+ objInvoiceBeanNew.getBlNo());
					}
					if(objInvoiceBeanNew.getBillingTerms()!=null && objInvoiceBeanNew.getBillingTerms().equalsIgnoreCase("DF")){
						shipment = "-";
					}else{
						shipment = CommonExcelUtils.checkEmptyStringSToHypen(objInvoiceBeanNew.getShipment());		
					}
				if (!shipment.equals("-")) {
					String cyShipmentarr[] = shipment.split("/");
					cyShipment = cyShipmentarr[0].substring(0, 2);
				}else{
					cyShipment = "";
				}
				slNo = "";
				payerMapOut = new HashMap<>();
				for (PHCInvoiceBeanNew outBoundObj : lsOutBoundDetails) {
					if ((objInvoiceBeanNew.getVoyageId().equalsIgnoreCase(outBoundObj.getVoyageId())) && (objInvoiceBeanNew.getPol().equalsIgnoreCase(outBoundObj.getPol()))
							&& (objInvoiceBeanNew.getPod().equalsIgnoreCase(outBoundObj.getPod())) && (objInvoiceBeanNew.getFpod().equalsIgnoreCase(outBoundObj.getFpod()))
							&& (objInvoiceBeanNew.getMloCode().equalsIgnoreCase(outBoundObj.getMloCode())) && (objInvoiceBeanNew.getPolSeq() == outBoundObj.getPolSeq())
							&& (objInvoiceBeanNew.getPodSeq() == outBoundObj.getPodSeq())) {
						service = CommonExcelUtils.checkEmptyString(outBoundObj.getService());
						if (service.equals("R")) {
							service = "L";
						}
						
						if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && service.equals("T") && outBoundObj.getTotDg() == 0) {
							bl += bl.equals("") ? objInvoiceBeanNew.getBlNo() : "," + objInvoiceBeanNew.getBlNo();
							if (CommonExcelUtils.convertStringToInt(String.valueOf(outBoundObj.getDocBl())) > 0 && DISChargeIncluded==false) {
//								if(!CommonExcelUtils.isEmpty(outBoundObj.getPayer())){
									if (payerMapOut.containsKey(outBoundObj.getPayer())) {
										String slDtl = payerMapOut.get(outBoundObj.getPayer());
										String temp1 = slDtl.equals("") ? outBoundObj.getSlNo() : slDtl + "-" + outBoundObj.getSlNo();
										payerMapOut.remove(outBoundObj.getPayer());
										payerMapOut.put(outBoundObj.getPayer(), temp1);
									} else {
										payerMapOut.put(outBoundObj.getPayer(), outBoundObj.getSlNo());
									}
//								}else{
								slNo += slNo.equals("") ? outBoundObj.getSlNo() : "," + outBoundObj.getSlNo();
//								}
							}

						} else if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && outBoundObj.getTotEmpty() > 0 && outBoundObj.getTotCount() == 0) {
							bl += bl.equals("") ? objInvoiceBeanNew.getBlNo() : "," + objInvoiceBeanNew.getBlNo();
							if (CommonExcelUtils.convertStringToInt(String.valueOf(outBoundObj.getDocBl())) > 0 && DISChargeIncluded==false) {
//								if(!CommonExcelUtils.isEmpty(outBoundObj.getPayer())){
									if (payerMapOut.containsKey(outBoundObj.getPayer())) {
										String slDtl = payerMapOut.get(outBoundObj.getPayer());
										String temp1 = slDtl.equals("") ? outBoundObj.getSlNo() : slDtl + "-" + outBoundObj.getSlNo();
										payerMapOut.remove(outBoundObj.getPayer());
										payerMapOut.put(outBoundObj.getPayer(), temp1);
									} else {
										payerMapOut.put(outBoundObj.getPayer(), outBoundObj.getSlNo());
									}
//								}else{
									slNo += slNo.equals("") ? outBoundObj.getSlNo() : "," + outBoundObj.getSlNo();	
//								}
							}
						} else {
							if(DISChargeIncluded==false){
//							if(!CommonExcelUtils.isEmpty(outBoundObj.getPayer())){
								if (payerMapOut.containsKey(outBoundObj.getPayer())) {
									String slDtl = payerMapOut.get(outBoundObj.getPayer());
									String temp1 = slDtl.equals("") ? outBoundObj.getSlNo() : slDtl + "-" + outBoundObj.getSlNo();
									payerMapOut.remove(outBoundObj.getPayer());
									payerMapOut.put(outBoundObj.getPayer(), temp1);
								} else {
									payerMapOut.put(outBoundObj.getPayer(), outBoundObj.getSlNo());
								}
//							}else{
								slNo += slNo.equals("") ? outBoundObj.getSlNo() : "," + outBoundObj.getSlNo();
//							}
						}
						}
					}
				}
//				if (!slNo.equals("")) {
//					bl += bl.equals("") ? objInvoiceBeanNew.getBlNo() : "," + objInvoiceBeanNew.getBlNo();
//					objInvoiceBeanNew.setSlNo(slNo);
//					objInvoiceBeanNew.setAvailable(true);
//					pendingToPhcInvoiceList.add(objInvoiceBeanNew);
//				}
				if (!payerMapOut.isEmpty()) {
//					Collection<String> payerOutDetails = payerMapOut.values();
					for (Entry<String, String> entry : payerMapOut.entrySet()) {
						bl += bl.equals("") ? objInvoiceBeanNew.getBlNo() : "," + objInvoiceBeanNew.getBlNo();
						PHCInvoiceBeanNew objPhcInvoiceBean = new PHCInvoiceBeanNew();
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
						objPhcInvoiceBean.setShipment(objInvoiceBeanNew.getBillingTerms()!=null && objInvoiceBeanNew.getBillingTerms().equalsIgnoreCase("DF")? "FIFO":CommonUtil.returnForNull(quotList.getShipment(),CommonUtil.returnForNull(objInvoiceBeanNew.getShipment(),"FIFO")));
//						objPhcInvoiceBean.setPayer(quotList.getId());
//						objPhcInvoiceBean.setPayerName (quotList.getText());
						objPhcInvoiceBean.setPayer(entry.getKey().trim());
						objPhcInvoiceBean.setPayerName (getPayerName(entry.getKey().trim()));
						objPhcInvoiceBean.setQuotationNo(quotList.getQuotationNo());
						objPhcInvoiceBean.setRemarks(objInvoiceBeanNew.getRemarks());
						objPhcInvoiceBean.setSlNo(entry.getValue().trim());
						if(entry!=null && entry.getKey()!=null && !entry.getKey().trim().isEmpty()){
							objPhcInvoiceBean.setAvailable(true);	
						}else{
							objPhcInvoiceBean.setAvailable(false);							
						}
						objPhcInvoiceBean.setPayment(getPaymentType(entry.getValue().trim(),"O"));
						pendingToPhcInvoiceList.add(objPhcInvoiceBean);
					}
				}
				}
			}
		}
		if (!lsInBoundDetails.isEmpty()) {
			for (PHCInvoiceBeanNew objInvoiceBeanNew : pendingInvoiceList) {
				for(PHCInvoiceNewBean quotList : objInvoiceBeanNew.getQuoteList()){
					Boolean DISChargeIncluded = false;
					if(quotList.getDisChargeIncluded()!=null && quotList.getDisChargeIncluded().equalsIgnoreCase("Y")){
						DISChargeIncluded = true;
						System.out.println("Inbound PHC NOT INVOICED BECAUSE OF QUOTATION-"+quotList.getQuotationNo()+" for BL NO. "+ objInvoiceBeanNew.getBlNo());
					}
					if( (objInvoiceBeanNew.getBillingTerms()!=null && objInvoiceBeanNew.getBillingTerms().equalsIgnoreCase("DF")) || (objInvoiceBeanNew.getSectorName()!=null && objInvoiceBeanNew.getSectorName().matches("ADHOCDXB")) ){
						shipment = "-";
					}else{
						shipment = CommonExcelUtils.checkEmptyStringSToHypen(objInvoiceBeanNew.getShipment());		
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
				for (PHCInvoiceBeanNew inBoundObj : lsInBoundDetails) {
//					if(inBoundObj.getPayer().equalsIgnoreCase(quotList.getId())){
					if ((objInvoiceBeanNew.getVoyageId().equalsIgnoreCase(inBoundObj.getVoyageId())) && (objInvoiceBeanNew.getPol().equalsIgnoreCase(inBoundObj.getPol()))
							&& (objInvoiceBeanNew.getPod().equalsIgnoreCase(inBoundObj.getPod())) && (objInvoiceBeanNew.getFpod().equalsIgnoreCase(inBoundObj.getFpod()))
							&& (objInvoiceBeanNew.getMloCode().equalsIgnoreCase(inBoundObj.getMloCode())) && (objInvoiceBeanNew.getPolSeq() == inBoundObj.getPolSeq())
							&& (objInvoiceBeanNew.getPodSeq() == inBoundObj.getPodSeq())) {
						service = CommonExcelUtils.checkEmptyString(inBoundObj.getService());
						if (service.equals("R")) {
							service = "L";
						}
						
						if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && service.equals("T") && inBoundObj.getTotDg() == 0) {
							bl += bl.equals("") ? objInvoiceBeanNew.getBlNo() : "," + objInvoiceBeanNew.getBlNo();
							if (CommonExcelUtils.convertStringToInt(String.valueOf(inBoundObj.getDocBl())) > 0 && DISChargeIncluded==false) {
								quotList.setId(inBoundObj.getPayer());
								if (payerMap.containsKey(inBoundObj.getPayer())) {
									String slDtl = payerMap.get(inBoundObj.getPayer());
									String temp1 = slDtl.equals("") ? inBoundObj.getSlNo() : slDtl + "-" + inBoundObj.getSlNo();
									payerMap.remove(inBoundObj.getPayer());
									payerMap.put(inBoundObj.getPayer(), temp1);
								} else {
									payerMap.put(inBoundObj.getPayer(), inBoundObj.getSlNo());
								}
								slNo += slNo.equals("") ? inBoundObj.getSlNo() : "," + inBoundObj.getSlNo();
							}
						} else if ((shipment.equals("CY/CY") || cyShipment.equals("CY")) && inBoundObj.getTotEmpty() > 0 && inBoundObj.getTotCount() == 0) {
							bl += bl.equals("") ? objInvoiceBeanNew.getBlNo() : "," + objInvoiceBeanNew.getBlNo();
							if (CommonExcelUtils.convertStringToInt(String.valueOf(inBoundObj.getDocBl())) > 0 && DISChargeIncluded==false) {
								quotList.setId(inBoundObj.getPayer());
								if (payerMap.containsKey(inBoundObj.getPayer())) {
									String slDtl = payerMap.get(inBoundObj.getPayer());
									String temp1 = slDtl.equals("") ? inBoundObj.getSlNo() : slDtl + "-" + inBoundObj.getSlNo();
									payerMap.remove(inBoundObj.getPayer());
									payerMap.put(inBoundObj.getPayer(), temp1);
								} else {
									payerMap.put(inBoundObj.getPayer(), inBoundObj.getSlNo());
								}
								slNo += slNo.equals("") ? inBoundObj.getSlNo() : "," + inBoundObj.getSlNo();
							}
						} else {
							if(DISChargeIncluded==false){
							quotList.setId(inBoundObj.getPayer());
							if (payerMap.containsKey(inBoundObj.getPayer())) {
								String slDtl = payerMap.get(inBoundObj.getPayer());
								String temp1 = slDtl.equals("") ? inBoundObj.getSlNo() : slDtl + "-" + inBoundObj.getSlNo();
								payerMap.remove(inBoundObj.getPayer());
								payerMap.put(inBoundObj.getPayer(), temp1);
							} else {
								payerMap.put(inBoundObj.getPayer(), inBoundObj.getSlNo());
							}
							slNo += slNo.equals("") ? inBoundObj.getSlNo() : "," + inBoundObj.getSlNo();
						}
						}

					}
//				}
				}
				if (!payerMap.isEmpty()) {
//					Collection<String> payerDetails = payerMap.values();
					for (Entry<String, String> entry : payerMap.entrySet()) {
						bl += bl.equals("") ? objInvoiceBeanNew.getBlNo() : "," + objInvoiceBeanNew.getBlNo();
						objPhcInvoiceBeanNew = new PHCInvoiceBeanNew();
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
						objPhcInvoiceBeanNew.setShipment(objInvoiceBeanNew.getBillingTerms()!=null && objInvoiceBeanNew.getBillingTerms().equalsIgnoreCase("DF")? "FIFO":CommonUtil.returnForNull(quotList.getShipment(),CommonUtil.returnForNull(objInvoiceBeanNew.getShipment(),"FIFO")));
//						objPhcInvoiceBeanNew.setPayer(quotList.getId());
						objPhcInvoiceBeanNew.setPayer(entry.getKey().trim());
						objPhcInvoiceBeanNew.setPayerName (getPayerName(entry.getKey().trim()));
						objPhcInvoiceBeanNew.setQuotationNo(quotList.getQuotationNo());
						objPhcInvoiceBeanNew.setRemarks(objInvoiceBeanNew.getRemarks());
						objPhcInvoiceBeanNew.setSlNo(entry.getValue().trim());
						if(entry!=null && entry.getKey()!=null && !entry.getKey().trim().isEmpty()){
							objPhcInvoiceBeanNew.setAvailable(true);	
						}else{
							objPhcInvoiceBeanNew.setAvailable(false);							
						}
						objPhcInvoiceBeanNew.setPayment(getPaymentType(entry.getValue().trim(),"I"));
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
		sql = PHCInvoiceQueryUtilNew.GET_PENDING_PHC_INVOICE(objPHCInvoiceBean, bl);
		pendingInvoiceList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(PHCInvoiceBeanNew.class));
		pendingToPhcInvoiceList.addAll(pendingInvoiceList);
		return pendingToPhcInvoiceList;
	}
	
	@Override
	public List<PHCInvoiceBeanNew>  getLoadingDetailsByBL(String blNo){
		List<PHCInvoiceBeanNew> loadDetails = new ArrayList<>();
		try{
			loadDetails = jdbcTemplate.query(PHCInvoiceQueryUtilNew.GET_LOADING_DET_BY_BL, new BeanPropertyRowMapper<>(PHCInvoiceBeanNew.class),blNo);
		}catch(Exception e){
			e.printStackTrace();
		}
		return loadDetails;
	}
	
	@Override
	public void getDeletePendingBill (List<PHCInvoiceBeanNew> delList){
		try{
			for(PHCInvoiceBeanNew obj:delList){
				jdbcTemplate.update(PHCInvoiceQueryUtilNew.DELETE_PENDING_LIST, new Object[] {obj.getBlNo() });
			}
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	@Override
	public List<PHCInvoiceBeanNew> viewTempPendingPhcToInvoiceList(PendingBLBeanDTO objPendingBLBeanDTO) {
		List<PHCInvoiceBeanNew> pendingInvoiceList = null;
		String whereCond = "";
		try{
			if(objPendingBLBeanDTO.getFromDate()!=null && !objPendingBLBeanDTO.getFromDate().isEmpty()){
				whereCond = " where to_date(sailing_date,'dd/mm/yyyy') >= to_date ('"+objPendingBLBeanDTO.getFromDate()+"','dd/mm/yyyy')";
			}
			if(objPendingBLBeanDTO.getToDate()!=null && !objPendingBLBeanDTO.getToDate().isEmpty()){
				String tmp = " to_date(sailing_date,'dd/mm/yyyy') <= to_date ('"+objPendingBLBeanDTO.getToDate()+"','dd/mm/yyyy')";
				whereCond = whereCond!=""? whereCond+" and "+tmp : " where "+tmp;
			}
			pendingInvoiceList = jdbcTemplate.query(PHCInvoiceQueryUtilNew.Temp_PHC_Pending_List+whereCond, new BeanPropertyRowMapper<>(PHCInvoiceBeanNew.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return pendingInvoiceList;
	}
	
	public String getPayerName(String payerId) {
		String sector = "";
		try {
			if(payerId!=null && !CommonExcelUtils.isEmpty(payerId)){
				Map bookingReq = jdbcTemplate.queryForMap(PHCInvoiceQueryUtilNew.GET_PayerName_BY_Payer_ID, new Object[] { payerId });
				sector = (String) bookingReq.get("payer_name");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sector;
	}
}
