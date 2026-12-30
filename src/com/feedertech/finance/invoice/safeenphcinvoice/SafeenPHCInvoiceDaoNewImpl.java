package com.feedertech.finance.invoice.safeenphcinvoice;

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
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.finance.transaction.pendingBL.PendingBLBeanDTO;
@Repository
public class SafeenPHCInvoiceDaoNewImpl implements SafeenPHCInvoiceDAONew {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	DecimalFormat df = new DecimalFormat("#.##");
	@Override
	public List<SafeenPHCInvoiceBean> viewPendingPhcToInvoiceList(SafeenPHCFilterBean objPHCInvoiceBean,String mode) {
		List<SafeenPHCInvoiceBean> pendingToPhcInvoiceList = new ArrayList<>();
		List<SafeenPHCInvoiceBean> pendingInvoiceList = null;
		
		String sql = "";
		try{

			sql = SafeenPHCInvoiceQueryUtil.SELECT_PENDING_PHC_INVOICE(objPHCInvoiceBean,mode);
			pendingInvoiceList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(SafeenPHCInvoiceBean.class));

//			pendingToPhcInvoiceList = getPendingBill(objPHCInvoiceBean,pendingInvoiceList);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return pendingInvoiceList;
	}

	@Override
	public SafeenPHCInvoiceResultBean viewPhcDetail(String blNo, Integer flag, String bookdtlid, String slNo,String payer,String Quotshipment,String mode) {
		SafeenPHCInvoiceResultBean objPhcInvoiceNewResultBean = new SafeenPHCInvoiceResultBean();
		SafeenPHCInvoiceBean objPHCInvoiceBean = new SafeenPHCInvoiceBean();
		List<SafeenPHCInvoiceDetailBean> lphcInvoiceNewdtls = new ArrayList<>();
		List<SafeenPHCInvoiceDetailBean> lphcDoorOpenDtls = new ArrayList<>();
		List<SafeenPHCInvoiceOutandInBound> lobjPhcInAndOutboundDtl = null;
		String port = "", service = "", conType = "", sql = null, shipment = "", error = "", cyShipment = "";
		try {

			slNo = slNo.replace("-", ",");
			if (flag > 1) {
				sql = SafeenPHCInvoiceQueryUtil.GET_2LEG_PHC_DTL(bookdtlid);
			} else {
				sql = SafeenPHCInvoiceQueryUtil.SELECT_PENDING_PHC_INVOICE(blNo);
			}
			objPHCInvoiceBean = jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(SafeenPHCInvoiceBean.class));
			shipment = CommonExcelUtils.checkEmptyString(Quotshipment).replaceAll("3", "/");
			if (flag > 1) {
				objPHCInvoiceBean.setFlag(String.valueOf(flag));
				objPHCInvoiceBean.setBlNo(blNo);
			}

			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.getExrate, objPHCInvoiceBean.getSailingdt());
			for (Map<String, Object> row2 : rows2) {
				objPHCInvoiceBean.setExchangeRate(Double.parseDouble(row2.get("round").toString()));
			}

			List<SafeenPHCInvoiceDetailBean> phcContainerRatedtls = jdbcTemplate.query(SafeenPHCInvoiceQueryUtil.GET_CONTAINER_RATE_DETAILS,
					new BeanPropertyRowMapper<>(SafeenPHCInvoiceDetailBean.class));
			if (("PSA".equals(objPHCInvoiceBean.getPol().trim())) || ("PSA".equals(objPHCInvoiceBean.getPod().trim()))) {
				port = "PSA";
			}
				String slNoAppend = "and id in (" + slNo + ")";
				///////////////////////////////end///////////////////
			if ("PSA".equals(objPHCInvoiceBean.getPol().trim())) {
				lobjPhcInAndOutboundDtl = jdbcTemplate.query(SafeenPHCInvoiceQueryUtil.S_GET_OUT_BOUND_PHC_DTLS + slNoAppend, new Object[] { objPHCInvoiceBean.getVoyage(),
						objPHCInvoiceBean.getPol(), Integer.parseInt(objPHCInvoiceBean.getPolSeq()), objPHCInvoiceBean.getPod(), Integer.parseInt(objPHCInvoiceBean.getPodSeq()),
						objPHCInvoiceBean.getFpod(), objPHCInvoiceBean.getMlo() }, new BeanPropertyRowMapper<>(SafeenPHCInvoiceOutandInBound.class));
				if (shipment != null && !shipment.isEmpty() && !shipment.equals("-")) {
					String cyShipmentarr[] = shipment.split("/");
					cyShipment = cyShipmentarr[0].substring(0, 2).toUpperCase();
				}
			} else if ("PSA".equals(objPHCInvoiceBean.getPod().trim())) {
				lobjPhcInAndOutboundDtl = jdbcTemplate.query(SafeenPHCInvoiceQueryUtil.S_GET_IN_BOUND_PHC_DTLS + slNoAppend, new Object[] { objPHCInvoiceBean.getVoyage(),
						objPHCInvoiceBean.getPol(), Integer.parseInt(objPHCInvoiceBean.getPolSeq()), objPHCInvoiceBean.getPod(), Integer.parseInt(objPHCInvoiceBean.getPodSeq()),
						objPHCInvoiceBean.getFpod(), objPHCInvoiceBean.getMlo() }, new BeanPropertyRowMapper<>(SafeenPHCInvoiceOutandInBound.class));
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
			SimpleDateFormat dfDate = new SimpleDateFormat("dd/MM/yyyy");
			Date currDate = new Date();
			Date parDate = dfDate.parse("15/03/2018");
			objPHCInvoiceBean.setDtlSlNo(slNo);
			for (SafeenPHCInvoiceOutandInBound objPhcInvoiceOutandInBound : lobjPhcInAndOutboundDtl) {
				blCounts += CommonExcelUtils.convertStringToInt(objPhcInvoiceOutandInBound.getBlCount());
				feeRate += CommonExcelUtils.convertStringToDouble(String.valueOf(objPhcInvoiceOutandInBound.getDoFee()));
				if( ("PSA".equals(objPHCInvoiceBean.getPol().trim()) || "PSA".equals(objPHCInvoiceBean.getPod().trim()) ) && i == 1) {
					List<Map<String, Object>> payerDetails = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.sGet_payer, new Object[] { payer });
					if (payerDetails.size() > 0) {
						for (Map<String, Object> iteratePayerDetails : payerDetails) {
							objPHCInvoiceBean.setAccountName(CommonExcelUtils.checkEmptyString(String.valueOf(iteratePayerDetails.get("payerId"))));
							objPHCInvoiceBean.setAcctName(CommonExcelUtils.checkEmptyString(String.valueOf(iteratePayerDetails.get("payerName"))));
						}
						i++;
					}
				}
				
				if(objPhcInvoiceOutandInBound.getDo20()!=null && objPhcInvoiceOutandInBound.getDo20()>0){
					SafeenPHCInvoiceDetailBean doorOpenBean = new SafeenPHCInvoiceDetailBean();
					doorOpenBean.setCrdtlAccountHead("RECOVERABLE CHARGES");
					doorOpenBean.setService(objPhcInvoiceOutandInBound.getService().equals("L") ? "LOCAL" : "TRANSHIPMENT");
					doorOpenBean.setConType("DO20");
					doorOpenBean.setNoOfCon(objPhcInvoiceOutandInBound.getDo20()+"");
					String contRate = jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.GET_INDV_CONTAINER_RATE_DETAILS,String.class,port,objPhcInvoiceOutandInBound.getService(),"DO20" );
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
					SafeenPHCInvoiceDetailBean doorOpenBean = new SafeenPHCInvoiceDetailBean();
					doorOpenBean.setCrdtlAccountHead("RECOVERABLE CHARGES");
					doorOpenBean.setService(objPhcInvoiceOutandInBound.getService().equals("L") ? "LOCAL" : "TRANSHIPMENT");
					doorOpenBean.setConType("DO40");
					doorOpenBean.setNoOfCon(objPhcInvoiceOutandInBound.getDo40()+"");
					String contRate = jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.GET_INDV_CONTAINER_RATE_DETAILS,String.class,port,objPhcInvoiceOutandInBound.getService(),"DO40" );
					double tcamount = objPhcInvoiceOutandInBound.getDo40() * Double.parseDouble(contRate);
					double bcamount = tcamount / objPHCInvoiceBean.getExchangeRate();
					doorOpenBean.setConRate(Double.parseDouble(contRate));
					doorOpenBean.setTcamount(tcamount);
					doorOpenBean.setBcamount(Double.valueOf(df.format(bcamount)));
					doorOpenBean.setSlNo(i);
					doorOpenBean.setSelect(true);
					lphcDoorOpenDtls.add(doorOpenBean);
				}
				currDate = dfDate.parse(objPhcInvoiceOutandInBound.getCreatedDate());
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
				for (SafeenPHCInvoiceOutandInBound objPhcInvoiceOutandInBound : lobjPhcInAndOutboundDtl) {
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
								SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, tempm20, phcContainerRatedtls,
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
						SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getMi20(), phcContainerRatedtls,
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
								SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, tempm40, phcContainerRatedtls,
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
						SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getMi40(), phcContainerRatedtls,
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
							SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getM45(), phcContainerRatedtls,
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
								SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, tempd20, phcContainerRatedtls,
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
						SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, totcount, phcContainerRatedtls,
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
								SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, tempd40, phcContainerRatedtls,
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
						SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, totcount, phcContainerRatedtls,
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
								SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, tempd45, phcContainerRatedtls,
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
						 * "DG45"; SafeenPHCInvoiceDetailBean objNewDetailBean =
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
							SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getR20(), phcContainerRatedtls,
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
							SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getR40(), phcContainerRatedtls,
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
							SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getOog20(), phcContainerRatedtls,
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
							SafeenPHCInvoiceDetailBean objNewDetailBean = getListPhcInvoiceNewDtl(port, service, conType, objPhcInvoiceOutandInBound.getOog40(), phcContainerRatedtls,
									objPHCInvoiceBean.getExchangeRate(), objPhcInvoiceOutandInBound.getSlNo(), objPHCInvoiceBean.getMlo(), objPHCInvoiceBean.getSectorId());
							if (objNewDetailBean != null) {
								lphcInvoiceNewdtls.add(objNewDetailBean);
							} else {
								objNewDetailBean = getListPhcInvoiceNewDtlZero(service, conType, objPhcInvoiceOutandInBound.getOog40(), objPhcInvoiceOutandInBound.getSlNo());
								lphcInvoiceNewdtls.add(objNewDetailBean);
							}
						}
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
			objPHCInvoiceBean.setCredittables((ArrayList<SafeenPHCInvoiceDetailBean>) lphcInvoiceNewdtls);
			objPHCInvoiceBean.setDoorOpenTable((ArrayList<SafeenPHCInvoiceDetailBean>)lphcDoorOpenDtls);
		} catch (EmptyResultDataAccessException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		objPhcInvoiceNewResultBean.setPhcInvoice(objPHCInvoiceBean);
		objPhcInvoiceNewResultBean.setErrors(error);

		return objPhcInvoiceNewResultBean;
	}

	private SafeenPHCInvoiceDetailBean getListPhcInvoiceNewDtl(String port, String service, String conType, int noOfContainers, List<SafeenPHCInvoiceDetailBean> phcContainerRatedtls,
			double exRate, int slNo, String mlo, String sector) {
		SafeenPHCInvoiceDetailBean objPhcInvoiceNewDetailBean = null;
		for (SafeenPHCInvoiceDetailBean listdtls : phcContainerRatedtls) {
			if (port.equals(listdtls.getPortCode()) && service.equals(listdtls.getService()) && listdtls.getConType().equals(conType)) {
				objPhcInvoiceNewDetailBean = new SafeenPHCInvoiceDetailBean();
				objPhcInvoiceNewDetailBean.setCrdtlAccountHead("RECOVERABLE CHARGES");
				objPhcInvoiceNewDetailBean.setService(service.equals("L") ? "LOCAL" : "TRANSHIPMENT");
				objPhcInvoiceNewDetailBean.setConType(conType);
				objPhcInvoiceNewDetailBean.setConRate(listdtls.getConRate());
				if (mlo.equals("C00416")
						&& (CommonExcelUtils.checkEmptyString(sector).equalsIgnoreCase("IFX01") || CommonExcelUtils.checkEmptyString(sector).equalsIgnoreCase("AGI"))) {
					objPhcInvoiceNewDetailBean.setConRate(listdtls.getConRate() + 3);
				}
				objPhcInvoiceNewDetailBean.setNoOfCon(String.valueOf(noOfContainers));
				double tcamount = noOfContainers * objPhcInvoiceNewDetailBean.getConRate();
				double bcamount = 0;
				if (exRate != 0) {
					bcamount = tcamount / exRate;	
				}
				objPhcInvoiceNewDetailBean.setTcamount(tcamount);
				objPhcInvoiceNewDetailBean.setBcamount(Double.valueOf(df.format(bcamount)));
				objPhcInvoiceNewDetailBean.setSlNo(slNo);
				objPhcInvoiceNewDetailBean.setSelect(true);

				
			}
		}
		return objPhcInvoiceNewDetailBean;
	}
	
	private SafeenPHCInvoiceDetailBean getListPhcInvoiceNewDtlZero(String service, String conType, int noOfContainers, int slNo) {
		SafeenPHCInvoiceDetailBean objPhcInvoiceNewDtlWthZero = new SafeenPHCInvoiceDetailBean();
				objPhcInvoiceNewDtlWthZero.setCrdtlAccountHead("RECOVERABLE CHARGES");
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
		List<Map<String, Object>> custRows = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.getPyrAcct,
				new Object[] { payer });
		for (Map<String, Object> row2 : custRows) {
			pyrCode = CommonExcelUtils.checkEmptyString(String.valueOf(row2.get("ACCT_HEAD_CODE")));
		}
		System.out.println(pyrCode);
		if(!pyrCode.equals("")){
			count = jdbcTemplate.queryForInt(SafeenPHCInvoiceQueryUtil.CHECK_EXIST_PAYER, new Object[] { blNo,pyrCode });
		}else{
			count =1;
		}
		System.out.println("PHC BL count CHECK-BL-"+blNo+"payerCode-"+pyrCode+"Count="+count);
		if(count>0){
			count = jdbcTemplate.queryForInt(SafeenPHCInvoiceQueryUtil.CHECK_EXIST_PAYER_TS, new Object[] { blNo,pyrCode,voyageId });
			System.out.println("PHC BL FOR TS count CHECK-BL-"+blNo+"payerCode-"+pyrCode+"Count="+count);
		}
		return count > 0 ? true : false;
	}
	
	public List <String> combinedInboundInvoicing(String blNo,List<SafeenPHCInvoiceOutandInBound> inboundDtl,String inOut) {
		BasicResultBean resultBean = new BasicResultBean();
		resultBean.setSuccess(false);
		SafeenPHCInvoiceBean objPHCInvoiceBean = new SafeenPHCInvoiceBean();
		SafeenPHCInvoiceBean inOutBoundDetails = new SafeenPHCInvoiceBean();
		SafeenPHCFilterBean beanValue = new SafeenPHCFilterBean();
		Boolean loadBoundDetailsMatch=false;
		List <String> exclusionBLList = new ArrayList<>();
		try{
			objPHCInvoiceBean = jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.SELECT_PENDING_PHC_INVOICE_NEW(beanValue, blNo), new BeanPropertyRowMapper<>(SafeenPHCInvoiceBean.class));
			String slNo="";
			for (SafeenPHCInvoiceOutandInBound objPHCInvoiceDetailBean : inboundDtl) {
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
				inOutBoundDetails = jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.GET_INBOUND_DETAILS, new BeanPropertyRowMapper<>(SafeenPHCInvoiceBean.class),Integer.parseInt(sNo));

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
//				inOutBoundDetails = jdbcTemplate.queryForObject(SafeenPHCInvoiceQueryUtil.GET_OUTBOUND_DETAILS, new BeanPropertyRowMapper<SafeenPHCInvoiceBean>(SafeenPHCInvoiceBean.class),slNo);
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
				List<Map<String, Object>> excBlList = jdbcTemplate.queryForList(SafeenPHCInvoiceQueryUtil.EXCLUSION_BL_LIST, blNo,blNo );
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
	public List<SafeenPHCInvoiceBean> getPendingBill(SafeenPHCFilterBean objPHCInvoiceBean,List<SafeenPHCInvoiceBean> pendingInvoiceList){
		List<SafeenPHCInvoiceBean> pendingToPhcInvoiceList = new ArrayList<>();
		String shipment = "",cyShipment = "",slNo="",service = "",bl="",sql = "";
		Map<String, String> payerMap = null;
		Map<String, String> payerMapOut=null;
		SafeenPHCInvoiceBean objPhcInvoiceBeanNew = new SafeenPHCInvoiceBean();
		List<SafeenPHCInvoiceBean> lsOutBoundDetails = new ArrayList<>();
		List<SafeenPHCInvoiceBean> lsInBoundDetails = new ArrayList<>();
		
		try {

			/**
			 * Out Bound Details
			 */
			try {
				sql = SafeenPHCInvoiceQueryUtil.GET_OUT_BOUND_DETAILS(objPHCInvoiceBean);
				lsOutBoundDetails = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(SafeenPHCInvoiceBean.class));
			} catch (DataAccessException e) {
				e.printStackTrace();
			}

			/**
			 * In Bound Details
			 */
			try {
				sql = SafeenPHCInvoiceQueryUtil.GET_IN_BOUND_DETAILS(objPHCInvoiceBean);
				lsInBoundDetails = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(SafeenPHCInvoiceBean.class));
			} catch (DataAccessException e) {
				e.printStackTrace();
			}

		
		if (!lsOutBoundDetails.isEmpty()) {
			for (SafeenPHCInvoiceBean objInvoiceBeanNew : pendingInvoiceList) {
				for(SafeenPHCInvoiceBean quotList : objInvoiceBeanNew.getQuoteList()){
					Boolean DISChargeIncluded = false;
					if(quotList.getDisChargeIncluded()!=null && quotList.getDisChargeIncluded().equalsIgnoreCase("Y")){
						DISChargeIncluded = true;
						System.out.println("PHC NOT INVOICED BECAUSE OF QUOTATION-"+quotList.getQuotationNo()+" for BL NO. "+ objInvoiceBeanNew.getBlNo());
					}
					if(objInvoiceBeanNew.getBillingTerms()!=null && objInvoiceBeanNew.getBillingTerms().equalsIgnoreCase("DF")){
						shipment = "-";
					}else{
						shipment = CommonExcelUtils.checkEmptyStringSToHypen(quotList.getShipment());		
					}
				if (!shipment.equals("-")) {
					String cyShipmentarr[] = shipment.split("/");
					cyShipment = cyShipmentarr[0].substring(0, 2);
				}else{
					cyShipment = "";
				}
				slNo = "";
				payerMapOut = new HashMap<>();
				for (SafeenPHCInvoiceBean outBoundObj : lsOutBoundDetails) {
					System.out.println(objInvoiceBeanNew.getVoyageId() +" - "+objInvoiceBeanNew.getPol()+" - "+objInvoiceBeanNew.getPod()+" - "+objInvoiceBeanNew.getFpod()+" - "+objInvoiceBeanNew.getMloCode()+" - "+objInvoiceBeanNew.getPolSeq()+" - "+outBoundObj.getPodSeq());
					System.out.println(outBoundObj.getVoyageId()+" - "+outBoundObj.getPol()+" - "+outBoundObj.getPod()+" - "+outBoundObj.getFpod()+" - "+outBoundObj.getMloCode()+" - "+outBoundObj.getPolSeq()+" - "+objInvoiceBeanNew.getPodSeq());
					if ((objInvoiceBeanNew.getVoyageId().equalsIgnoreCase(outBoundObj.getVoyageId())) && (objInvoiceBeanNew.getPol().equalsIgnoreCase(outBoundObj.getPol()))
							&& (objInvoiceBeanNew.getPod().equalsIgnoreCase(outBoundObj.getPod())) && (objInvoiceBeanNew.getFpod().equalsIgnoreCase(outBoundObj.getFpod()))
							&& (objInvoiceBeanNew.getMloCode().equalsIgnoreCase(outBoundObj.getMloCode())) && (Integer.parseInt(objInvoiceBeanNew.getPolSeq()) == Integer.parseInt(outBoundObj.getPolSeq()))
							&& (Integer.parseInt(objInvoiceBeanNew.getPodSeq()) == Integer.parseInt(outBoundObj.getPodSeq()))) {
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
						SafeenPHCInvoiceBean objPhcInvoiceBean = new SafeenPHCInvoiceBean();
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
						objPhcInvoiceBean.setShipment(objInvoiceBeanNew.getBillingTerms()!=null && objInvoiceBeanNew.getBillingTerms().equalsIgnoreCase("DF")? "FIFO":quotList.getShipment());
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
			for (SafeenPHCInvoiceBean objInvoiceBeanNew : pendingInvoiceList) {
				for(SafeenPHCInvoiceBean quotList : objInvoiceBeanNew.getQuoteList()){
					Boolean DISChargeIncluded = false;
					if(quotList.getDisChargeIncluded()!=null && quotList.getDisChargeIncluded().equalsIgnoreCase("Y")){
						DISChargeIncluded = true;
						System.out.println("Inbound PHC NOT INVOICED BECAUSE OF QUOTATION-"+quotList.getQuotationNo()+" for BL NO. "+ objInvoiceBeanNew.getBlNo());
					}
					if( (objInvoiceBeanNew.getBillingTerms()!=null && objInvoiceBeanNew.getBillingTerms().equalsIgnoreCase("DF")) || (objInvoiceBeanNew.getSectorName()!=null && objInvoiceBeanNew.getSectorName().matches("ADHOCDXB")) ){
						shipment = "-";
					}else{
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
				for (SafeenPHCInvoiceBean inBoundObj : lsInBoundDetails) {
//					if(inBoundObj.getPayer().equalsIgnoreCase(quotList.getId())){
					if ((objInvoiceBeanNew.getVoyageId().equalsIgnoreCase(inBoundObj.getVoyageId())) && (objInvoiceBeanNew.getPol().equalsIgnoreCase(inBoundObj.getPol()))
							&& (objInvoiceBeanNew.getPod().equalsIgnoreCase(inBoundObj.getPod())) && (objInvoiceBeanNew.getFpod().equalsIgnoreCase(inBoundObj.getFpod()))
							&& (objInvoiceBeanNew.getMloCode().equalsIgnoreCase(inBoundObj.getMloCode())) && (Integer.parseInt(objInvoiceBeanNew.getPolSeq()) == Integer.parseInt(inBoundObj.getPolSeq()))
							&& (Integer.parseInt(objInvoiceBeanNew.getPodSeq()) == Integer.parseInt(inBoundObj.getPodSeq()))) {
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
						objPhcInvoiceBeanNew = new SafeenPHCInvoiceBean();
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
						objPhcInvoiceBeanNew.setShipment(objInvoiceBeanNew.getBillingTerms()!=null && objInvoiceBeanNew.getBillingTerms().equalsIgnoreCase("DF")? "FIFO":quotList.getShipment());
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
		sql = SafeenPHCInvoiceQueryUtil.GET_PENDING_PHC_INVOICE(objPHCInvoiceBean, bl);
		pendingInvoiceList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(SafeenPHCInvoiceBean.class));
		pendingToPhcInvoiceList.addAll(pendingInvoiceList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return pendingToPhcInvoiceList;
	}
	
	@Override
	public List<SafeenPHCInvoiceBean>  getLoadingDetailsByBL(String blNo){
		List<SafeenPHCInvoiceBean> loadDetails = new ArrayList<>();
		try{
			loadDetails = jdbcTemplate.query(SafeenPHCInvoiceQueryUtil.GET_LOADING_DET_BY_BL, new BeanPropertyRowMapper<>(SafeenPHCInvoiceBean.class),blNo);
		}catch(Exception e){
			e.printStackTrace();
		}
		return loadDetails;
	}
	
	@Override
	public void getDeletePendingBill (List<SafeenPHCInvoiceBean> delList){
		try{
			for(SafeenPHCInvoiceBean obj:delList){
				jdbcTemplate.update(SafeenPHCInvoiceQueryUtil.DELETE_PENDING_LIST, new Object[] {obj.getBlNo() });
			}
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	@Override
	public List<SafeenPHCInvoiceBean> viewTempPendingPhcToInvoiceList(PendingBLBeanDTO objPendingBLBeanDTO) {
		List<SafeenPHCInvoiceBean> pendingInvoiceList = null;
		String whereCond = "";
		try{
			if(objPendingBLBeanDTO.getFromDate()!=null && !objPendingBLBeanDTO.getFromDate().isEmpty()){
				whereCond = " where to_date(sailing_date,'dd/mm/yyyy') >= to_date ('"+objPendingBLBeanDTO.getFromDate()+"','dd/mm/yyyy')";
			}
			if(objPendingBLBeanDTO.getToDate()!=null && !objPendingBLBeanDTO.getToDate().isEmpty()){
				String tmp = " to_date(sailing_date,'dd/mm/yyyy') <= to_date ('"+objPendingBLBeanDTO.getToDate()+"','dd/mm/yyyy')";
				whereCond = whereCond!=""? whereCond+" and "+tmp : " where "+tmp;
			}
			pendingInvoiceList = jdbcTemplate.query(SafeenPHCInvoiceQueryUtil.Temp_PHC_Pending_List+whereCond, new BeanPropertyRowMapper<>(SafeenPHCInvoiceBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return pendingInvoiceList;
	}
	
	public String getPayerName(String payerId) {
		String sector = "";
		try {
			if(payerId!=null && !CommonExcelUtils.isEmpty(payerId)){
				Map bookingReq = jdbcTemplate.queryForMap(SafeenPHCInvoiceQueryUtil.GET_PayerName_BY_Payer_ID, new Object[] { payerId });
				sector = (String) bookingReq.get("payer_name");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sector;
	}
}
