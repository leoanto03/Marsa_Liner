
package com.feedertech.operations.loading.loadingsummary;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import org.apache.commons.lang3.EnumUtils;
import org.apache.http.HttpResponse;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.dao.CommonUtilityDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.flsSlotVariance.FlsSlotVarianceDAO;
import com.feedertech.salesmktg.bkgrequest.BookingConstants;
import com.feedertech.salesmktg.bkgrequest.BookingRequest;
import com.feedertech.salesmktg.bkgrequest.BookingRequestDAO;
import com.feedertech.salesmktg.transhipmentbooking.TranshipmentBookingDAO;

@Service
public class LoadingSummaryServiceImpl implements LoadingSummaryService {

	final static String transhipmntSendmailDetails="marsafeeders@gmail.com";

	final static String correctionAdviceMailDetails="appsupport@marsaocean.com,jishnu@marsaocean.com,anoop@marsaocean.com";
	
	final static String correctionAdviceMailDetails1="appsupport@marsaocean.com";
	
	final static String correctionAdviceMailDetails11="appsupport@marsaocean.com";
	
	final static String correctionApproveMailDetails=" appsupport@marsaocean.com";
	
	final static String bunkerMailDetails="appsupport@marsaocean.com";
	
	final static String commonMail="marsafeeders@gmail.com";
	
	final static String pricingSendMailDetailsDubai="marsafeeders@gmail.com";
	final static String pricingSendMailDetailsDubaibasedonservice="marsafeeders@gmail.com";
	
	final static String pricingSendMailDetailsSingapore="marsafeeders@gmail.com";
	
	final static String pricingSendMailDetailsSingaporebasedonservice="marsafeeders@gmail.com"; 
	
	final static String ccMailAddrs="sgopes@gmail.com,appsupport@marsaocean.com,support@paragondynamics.in";
	
	//final static String ccindianPortsMailAddrs="shailaja@simatech.in,shilpa@simatech.in";
	final static String ccindianPortsMailAddrs="appsupport@marsaocean.com";
	
	final static String ccindianPortsMailAddrs1="appsupport@marsaocean.com";
	
	final static String caagentMailAddressCCGService="appsupport@marsaocean.com";
 	
	final static String opsMailId="appsupport@marsaocean.com,marsafeeders@gmail.com,Kausalya@marsagrp.com";

	final static String pricingMailId="appsupport@marsaocean.com,marsafeeders@gmail.com,Kausalya@marsagrp.com";

	final static String csrMailId="appsupport@marsaocean.com,marsafeeders@gmail.com,Kausalya@marsagrp.com";

	final static String tradeMailId="appsupport@marsaocean.com,marsafeeders@gmail.com,Kausalya@marsagrp.com";

	final static String tenderMailId="appsupport@marsaocean.com,marsafeeders@gmail.com,Kausalya@marsagrp.com";

	final static String redSeaMailId="appsupport@marsaocean.com,marsafeeders@gmail.com,Kausalya@marsagrp.com";

	final static String venkatId="appsupport@marsaocean.com";

	final static String vinishAndRk ="appsupport@marsaocean.com";

	final static String pricingCOMailId="appsupport@marsaocean.com,marsafeeders@gmail.com,Kausalya@marsagrp.com";

	final static String SingaporeTeamCOMailId="appsupport@marsaocean.com,marsafeeders@gmail.com,Kausalya@marsagrp.com";

	// Finance dept (DP011) mail recipients for the dept-wise correction-request
	// notification. Required because the new approval flow makes Finance the
	// always-L1 approver for invoiced corrections.
	final static String financeMailId="Kausalya@marsagrp.com,marsafeeders@gmail.com";
	
			
	@Autowired
	private LoadingSummaryDAO objLoadingSummaryDAO;
	
	@Autowired
	private FlsSlotVarianceDAO objflsLoadingSummaryDAO;
	
	@Autowired
	private BookingRequestDAO objbookingRequestDAO;
	
	@Autowired
	private TranshipmentBookingDAO transhipmentDAO;
	
	@Autowired
	private CommonUtilityDAO commonUtilityDAO;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Override
	public List getMyVesslList(String formCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return objLoadingSummaryDAO.getMyVesslList(formCode, userDetails.getUserId());
	}

	@Override
	public List getVoyageList() {
		return objLoadingSummaryDAO.getVoyageList();
	}

	@Override
	public List getVesselList(String voyageCode) {
		return objLoadingSummaryDAO.getVesselList(voyageCode);
	}

	@Override
	public List getVoyageList(String vesselCode) {
		return objLoadingSummaryDAO.getVoyageList(vesselCode);
	}

	@Override
	public LoadingSummaryResultBean getVoyagePortList(String vesselCode, boolean isAgent, String portList) {
		return objLoadingSummaryDAO.getVoyagePortList(vesselCode, isAgent, portList);

	}

	@Override
	public List getslotList() {
		return objLoadingSummaryDAO.getSlotDropDownList();
	}
	
	@Override
	public List getSubslotList() {
		return objLoadingSummaryDAO.getSubSlotDropDownList();
	}


	private LoadingSummaryResult getPassedParametersDtls(LoadingSummaryDTOBean viewloadingSummaryData) {
		LoadingSummaryResult objPassedParmeters = new LoadingSummaryResult();
		try {
			objPassedParmeters.setVessel(CommonExcelUtils.checkEmptyString(viewloadingSummaryData.getVessel()));
			objPassedParmeters.setVoyage(CommonExcelUtils.checkEmptyString(viewloadingSummaryData.getVoyage()));

			objPassedParmeters.setSlot(CommonExcelUtils.checkEmptyString(viewloadingSummaryData.getSlot()));
			objPassedParmeters.setStack(CommonExcelUtils.checkEmptyString(viewloadingSummaryData.getStack()));
			String pol = CommonExcelUtils.checkEmptyString(viewloadingSummaryData.getPol());
			objPassedParmeters.setMloName(CommonExcelUtils.checkEmptyString(viewloadingSummaryData.getMloName()));


			if (!pol.equals("")) {
				String pollist[] = getStringSplit1(pol);
				objPassedParmeters.setPolSeq(pollist[0]);
				objPassedParmeters.setPol(pollist[1]);
			} else {
				objPassedParmeters.setPolSeq("0");
				objPassedParmeters.setPol("");
			}
			String pod = CommonExcelUtils.checkEmptyString(viewloadingSummaryData.getPod());
			if (!pod.equals("")) {
				String podlist[] = getStringSplit1(pod);
				objPassedParmeters.setPodSeq(podlist[0]);
				objPassedParmeters.setPod(podlist[1]);
			} else {
				objPassedParmeters.setPodSeq("0");
				objPassedParmeters.setPod("");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objPassedParmeters;
	}
	
	
	private LoadingSummaryResult getPassedParametersDtls1(LoadingSummaryDTOBean viewloadingSummaryData) {
		LoadingSummaryResult objPassedParmeters = new LoadingSummaryResult();
		try {
			String invoice = CommonExcelUtils.checkEmptyString(viewloadingSummaryData.getInvoice());
			if (!invoice.equals("")) {
				
				objPassedParmeters = objLoadingSummaryDAO.getPortSeq(invoice);
				
			} else {
				
				objPassedParmeters.setPol("");
			}
			objPassedParmeters.setVessel(CommonExcelUtils.checkEmptyString(viewloadingSummaryData.getVessel()));
			objPassedParmeters.setVessel(CommonExcelUtils.checkEmptyString(viewloadingSummaryData.getVessel()));
			objPassedParmeters.setVoyage(CommonExcelUtils.checkEmptyString(viewloadingSummaryData.getVoyage()));
			objPassedParmeters.setInvoice(CommonExcelUtils.checkEmptyString(viewloadingSummaryData.getInvoice()));
			objPassedParmeters.setSlot(CommonExcelUtils.checkEmptyString(viewloadingSummaryData.getSlot()));
			objPassedParmeters.setStack(CommonExcelUtils.checkEmptyString(viewloadingSummaryData.getStack()));
			String pol = CommonExcelUtils.checkEmptyString(viewloadingSummaryData.getPol());

			
			if (!pol.equals("")) {
				
				objPassedParmeters.setPol(viewloadingSummaryData.getPol());
			} else {
				
				objPassedParmeters.setPol("");
			}
			String pod = CommonExcelUtils.checkEmptyString(viewloadingSummaryData.getPod());
			if (!pod.equals("")) {
				
				objPassedParmeters.setPod(viewloadingSummaryData.getPod());
			} else {
				objPassedParmeters.setPod("");
			}
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objPassedParmeters;
	}

	/**
	 * View Add
	 */
	@Override
	public LoadingSummaryResultBean getViewAddLoadingSummaryDetails(LoadingSummaryDTOBean viewloadingSummaryData) {
		LoadingSummaryResultBean objResultBean = new LoadingSummaryResultBean();
		LoadingSummaryResult objPassedParmeters = new LoadingSummaryResult();
		List<LoadingSummaryBean> alLoadingSummaryBean = new ArrayList<>();
		String voyageparty = "", sailingDate = "";
		int countDays = 0;
		boolean voyageClose = false, polPodright = true, checkETD = false, approvedaftr48hrs = false, hubright = true, compareDate = false;
		try {
			objPassedParmeters = getPassedParametersDtls(viewloadingSummaryData);
			voyageClose = checkExistVoyage(objPassedParmeters.getVoyage());
			voyageparty = objLoadingSummaryDAO.getVoaygeParty(objPassedParmeters.getVoyage());
			if (voyageparty.equalsIgnoreCase("S") || voyageparty.equalsIgnoreCase("O") || voyageparty.equalsIgnoreCase("C") ||
					voyageparty.equalsIgnoreCase("R") || voyageparty.equalsIgnoreCase("J")) {
				checkETD = objLoadingSummaryDAO.checkETD(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(), Integer.parseInt(objPassedParmeters.getPolSeq()),0);
				if (checkETD) {
					if ((!voyageClose) && (polPodright) && (hubright)) {
						approvedaftr48hrs = objLoadingSummaryDAO.checkApprvedaft48hrs(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
								objPassedParmeters.getPolSeq());
						if (!approvedaftr48hrs) {
							alLoadingSummaryBean = objLoadingSummaryDAO.getViewAddLoadingSummary(objPassedParmeters.getVessel(),
									objPassedParmeters.getVoyage(), objPassedParmeters.getPol(), objPassedParmeters.getPolSeq(),
									objPassedParmeters.getPod(), objPassedParmeters.getSlot(), objPassedParmeters.getStack(),objPassedParmeters.getMloName());
							objResultBean.setAddLoadingSummary(alLoadingSummaryBean);
							sailingDate = objLoadingSummaryDAO.getSailingDate(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
									objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getPodSeq());
							if (!sailingDate.equals("")) {
								countDays = objLoadingSummaryDAO.getCountDays(sailingDate);
								compareDate = objLoadingSummaryDAO.CompareSailingDateWithLoading(sailingDate, objPassedParmeters.getVoyage(),
										objPassedParmeters.getPol(), objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(),
										objPassedParmeters.getSlot());
							}
							if (compareDate) {
								objResultBean.setExistSailingDate(true);
							} else {
								objResultBean.setExistSailingDate(false);
							}
							objResultBean.setSailingDate(sailingDate);
							objResultBean.setCountDays(countDays);
						}
					}
				}
			} else if ((!voyageClose) && (polPodright) && (hubright)) {
				approvedaftr48hrs = objLoadingSummaryDAO.checkApprvedaft48hrs(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
						objPassedParmeters.getPolSeq());
				if (!approvedaftr48hrs) {
					alLoadingSummaryBean = objLoadingSummaryDAO.getViewAddLoadingSummary(objPassedParmeters.getVessel(),
							objPassedParmeters.getVoyage(), objPassedParmeters.getPol(), objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(),
							objPassedParmeters.getSlot(), objPassedParmeters.getStack(),objPassedParmeters.getMloName());
					objResultBean.setAddLoadingSummary(alLoadingSummaryBean);
					sailingDate = objLoadingSummaryDAO.getSailingDate(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
							objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getPodSeq());
					if (!sailingDate.equals("")) {
						countDays = objLoadingSummaryDAO.getCountDays(sailingDate);
						compareDate = objLoadingSummaryDAO.CompareSailingDateWithLoading(sailingDate, objPassedParmeters.getVoyage(),
								objPassedParmeters.getPol(), objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(),
								objPassedParmeters.getSlot());
					}
					if (compareDate) {
						objResultBean.setExistSailingDate(true);
					} else {
						objResultBean.setExistSailingDate(false);
					}
					objResultBean.setSailingDate(sailingDate);
					objResultBean.setCountDays(countDays);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();

		}

		if (!checkETD && (voyageparty.equalsIgnoreCase("S") || voyageparty.equalsIgnoreCase("O") || voyageparty.equalsIgnoreCase("C") ||
				voyageparty.equalsIgnoreCase("R") || voyageparty.equalsIgnoreCase("J"))) {
			objResultBean.setErrors("ETDdateexpired");
			objResultBean.setSuccess(false);
		} else if (voyageClose) {
			objResultBean.setErrors("voyageclose");
			objResultBean.setSuccess(false);
		} else if (!polPodright) {
			objResultBean.setErrors("portrights");
			objResultBean.setSuccess(false);
		} else if (!hubright) {
			objResultBean.setErrors("portrights");
			objResultBean.setSuccess(false);
		} else if (approvedaftr48hrs) {
			objResultBean.setErrors("aprvedaft48hrs");
			objResultBean.setSuccess(false);
		} else {
			objResultBean.setSuccess(true);
		}

		return objResultBean;
	}

	/**
	 * View Modify
	 */
	@Override
	public LoadingSummaryResultBean getViewModifyLoadingSummaryDetails(LoadingSummaryDTOBean viewloadingSummaryData) {
		LoadingSummaryResultBean objResultBean = new LoadingSummaryResultBean();
		List<LoadingSummaryBean> alLoadingSummaryBean = new ArrayList<>();
		LoadingSummaryResult objPassedParmeters = new LoadingSummaryResult();

		String voyageparty = "", sailingDate = "", methodName = "";
		int countDays = 0;
		boolean voyageClose = false, polPodright = true, checkETD = false, approvedaftr48hrs = false, hubright = true, compareDate = false;
		try {
			objPassedParmeters = getPassedParametersDtls(viewloadingSummaryData);

			if (viewloadingSummaryData.getMethodName().equalsIgnoreCase("modify")) {
				methodName = viewloadingSummaryData.getMethodName();
				voyageClose = checkExistVoyage(objPassedParmeters.getVoyage());
				voyageparty = objLoadingSummaryDAO.getVoaygeParty(objPassedParmeters.getVoyage());
				if (voyageparty.equalsIgnoreCase("S") || voyageparty.equalsIgnoreCase("O") || voyageparty.equalsIgnoreCase("C") ||
			voyageparty.equalsIgnoreCase("R") || voyageparty.equalsIgnoreCase("J")) {
					checkETD = objLoadingSummaryDAO.checkETD(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
							Integer.parseInt(objPassedParmeters.getPolSeq()),0);
					if (checkETD) {
						if ((!voyageClose) && (polPodright) && (hubright)) {
							approvedaftr48hrs = objLoadingSummaryDAO.checkApprvedaft48hrs(objPassedParmeters.getVoyage(),
									objPassedParmeters.getPol(), objPassedParmeters.getPolSeq());
							if (!approvedaftr48hrs) {
								alLoadingSummaryBean = objLoadingSummaryDAO.getViewModifyLoadingSummary(objPassedParmeters.getVoyage(),
										objPassedParmeters.getPol(), objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(),
										objPassedParmeters.getSlot(), methodName, objPassedParmeters.getStack(),objPassedParmeters.getMloName());
								sailingDate = objLoadingSummaryDAO.getShowSailingDate(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
										objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(),0);
								if (!sailingDate.equals("")) {
									countDays = objLoadingSummaryDAO.getCountDays(sailingDate);
									compareDate = objLoadingSummaryDAO.CompareSailingDateWithLoading(alLoadingSummaryBean.size(),
											objPassedParmeters.getVoyage(), objPassedParmeters.getPol(), objPassedParmeters.getPolSeq(),
											objPassedParmeters.getPod(), objPassedParmeters.getSlot());
								}
								if (compareDate) {
									objResultBean.setExistSailingDate(true);
								} else {
									objResultBean.setExistSailingDate(false);
								}

								objResultBean.setAddLoadingSummary(alLoadingSummaryBean);
								objResultBean.setSailingDate(sailingDate);
								objResultBean.setCountDays(countDays);
							}
						}
					}
				} else if ((!voyageClose) && (polPodright) && (hubright)) {
					approvedaftr48hrs = objLoadingSummaryDAO.checkApprvedaft48hrs(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
							objPassedParmeters.getPolSeq());
					if (!approvedaftr48hrs) {
						alLoadingSummaryBean = objLoadingSummaryDAO.getViewModifyLoadingSummary(objPassedParmeters.getVoyage(),
								objPassedParmeters.getPol(), objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(),
								objPassedParmeters.getSlot(), methodName, objPassedParmeters.getStack(),objPassedParmeters.getMloName());
						sailingDate = objLoadingSummaryDAO.getShowSailingDate(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
								objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(),0);
						if (!sailingDate.equals("")) {
							countDays = objLoadingSummaryDAO.getCountDays(sailingDate);
							compareDate = objLoadingSummaryDAO.CompareSailingDateWithLoading(alLoadingSummaryBean.size(),
									objPassedParmeters.getVoyage(), objPassedParmeters.getPol(), objPassedParmeters.getPolSeq(),
									objPassedParmeters.getPod(), objPassedParmeters.getSlot());
						}
						if (compareDate) {
							objResultBean.setExistSailingDate(true);
						} else {
							objResultBean.setExistSailingDate(false);
						}

						objResultBean.setAddLoadingSummary(alLoadingSummaryBean);
						objResultBean.setSailingDate(sailingDate);
						objResultBean.setCountDays(countDays);
					}
				}
			} else if (viewloadingSummaryData.getMethodName().equalsIgnoreCase("adminModify")) {
				methodName = viewloadingSummaryData.getMethodName();
				voyageClose = checkExistVoyage(objPassedParmeters.getVoyage());
				if (!voyageClose) {
					alLoadingSummaryBean = objLoadingSummaryDAO.getViewModifyLoadingSummary(objPassedParmeters.getVoyage(),
							objPassedParmeters.getPol(), objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(),
							methodName, objPassedParmeters.getStack(),objPassedParmeters.getMloName());
					sailingDate = objLoadingSummaryDAO.getShowSailingDate(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
							objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(),0);
					if (!sailingDate.equals("")) {
						countDays = objLoadingSummaryDAO.getCountDays(sailingDate);
					}

					objResultBean.setAddLoadingSummary(alLoadingSummaryBean);
					objResultBean.setSailingDate(sailingDate);
					objResultBean.setCountDays(countDays);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();

		}

		if (!checkETD && (voyageparty.equalsIgnoreCase("S") || voyageparty.equalsIgnoreCase("O") || voyageparty.equalsIgnoreCase("C") ||
				voyageparty.equalsIgnoreCase("R") || voyageparty.equalsIgnoreCase("J"))) {
			objResultBean.setErrors("ETDdateexpired");
			objResultBean.setSuccess(false);
		} else if (voyageClose) {
			objResultBean.setErrors("voyageclose");
			objResultBean.setSuccess(false);
		} else if (!polPodright) {
			objResultBean.setErrors("portrights");
			objResultBean.setSuccess(false);
		} else if (!hubright) {
			objResultBean.setErrors("portrights");
			objResultBean.setSuccess(false);
		} else if (approvedaftr48hrs) {
			objResultBean.setErrors("aprvedaft48hrs");
			objResultBean.setSuccess(false);
		} else {
			objResultBean.setSuccess(true);
		}
		return objResultBean;
	}

	/**
	 * View Delete
	 */
	@Override
	public LoadingSummaryResultBean getViewDeleteLoadingSummaryDetails(LoadingSummaryDTOBean viewloadingSummaryData) {
		LoadingSummaryResultBean objResultBean = new LoadingSummaryResultBean();
		LoadingSummaryResult objPassedParmeters = new LoadingSummaryResult();
		String sailingDate = "";
		int countDays = 0;
		List<LoadingSummaryBean> alLoadingSummaryBean = new ArrayList<>();
		boolean voyageClose = false,approvedaftr48hrs = false;
		try {
			objPassedParmeters = getPassedParametersDtls(viewloadingSummaryData);
			String methodName = viewloadingSummaryData.getMethodName().equals("D") ? "modify" : "adminDelete";
			voyageClose = checkExistVoyage(objPassedParmeters.getVoyage());
			if (!voyageClose) {
				if(viewloadingSummaryData.getMethodName().equals("D")){
					approvedaftr48hrs = objLoadingSummaryDAO.checkApprvedaft48hrs(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
							objPassedParmeters.getPolSeq());	
				}				
				if (!approvedaftr48hrs) {
					alLoadingSummaryBean = objLoadingSummaryDAO.getViewModifyLoadingSummary(objPassedParmeters.getVoyage(),
							objPassedParmeters.getPol(), objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(),
							methodName, objPassedParmeters.getStack(),objPassedParmeters.getMloName());
					sailingDate = objLoadingSummaryDAO.getShowSailingDate(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
							objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(),0);
					if (!sailingDate.equals("")) {
						countDays = objLoadingSummaryDAO.getCountDays(sailingDate);
					}
					objResultBean.setVesselName(objLoadingSummaryDAO.getVesselName(objPassedParmeters.getVoyage()));
					objResultBean.setAddLoadingSummary(alLoadingSummaryBean);
					objResultBean.setSailingDate(sailingDate);
					objResultBean.setCountDays(countDays);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();

		}

		if (voyageClose) {
			objResultBean.setErrors("voyageclose");
			objResultBean.setSuccess(false);
		} else if (approvedaftr48hrs) {
			objResultBean.setErrors("aprvedaft48hrs");
			objResultBean.setSuccess(false);
		} else {
			objResultBean.setSuccess(true);
		}

		return objResultBean;
	}

	/**
	 * View Approve
	 */
	@Override
	public LoadingSummaryResultBean getViewApproveLoadingSummaryDetails(LoadingSummaryDTOBean viewloadingSummaryData) {
		LoadingSummaryResultBean objResultBean = new LoadingSummaryResultBean();
		LoadingSummaryResult objPassedParmeters = new LoadingSummaryResult();
		String voyageparty = "", sailingDate = "", voyageThirdParty = "";
		int countDays = 0;
		List<LoadingSummaryBean> alLoadingSummaryBean = new ArrayList<>();
		boolean voyageClose = false, checkdeparturehdr = false, polPodright = true, hubright = true, checkApproveDate = false, checkSailingDate = false, checkingLoadingId = false, checkETD = false;
		boolean arrivalrpt = true;
		boolean departurerpt = true;
		boolean charterHire = true;
		Boolean voyageAlert = true;
		String checkUnlockFlag = "N";
		String activityCode = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			objPassedParmeters = getPassedParametersDtls(viewloadingSummaryData);
			activityCode = objLoadingSummaryDAO.getactivityCode(objPassedParmeters.getVoyage());
			checkingLoadingId = objLoadingSummaryDAO.checkLoadingId(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
					objPassedParmeters.getPolSeq());
			checkApproveDate = objLoadingSummaryDAO.checkApproveDate(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
					objPassedParmeters.getPolSeq());
			voyageAlert = objLoadingSummaryDAO.checkVoyageStartDate(objPassedParmeters.getVoyage());
			if (!checkingLoadingId) {
				checkSailingDate = objLoadingSummaryDAO.checkSailingDate(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
						objPassedParmeters.getPolSeq());
			} else {
				checkSailingDate = false;
			}

			if (!userDetails.getUserId().equals("E402") && !userDetails.getUserId().equals("E1134") && !userDetails.getUserId().equals("E180") && !userDetails.getUserId().equals("E250")) {
				checkUnlockFlag = objLoadingSummaryDAO.checkUnlockTime(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
						objPassedParmeters.getPolSeq());
			}
			if ((activityCode.equalsIgnoreCase("A0001")) || (activityCode.equalsIgnoreCase("A0002"))) {
				arrivalrpt = objLoadingSummaryDAO.checkarrivalrpt(objPassedParmeters.getVoyage(), objPassedParmeters.getPolSeq());
				departurerpt = objLoadingSummaryDAO.checkDeparturerpt(objPassedParmeters.getVoyage(), objPassedParmeters.getPolSeq());
			}

			voyageparty = objLoadingSummaryDAO.getVoaygeParty(objPassedParmeters.getVoyage());
			voyageThirdParty = objLoadingSummaryDAO.getVoyageType(objPassedParmeters.getVoyage());
			if ((voyageparty.equalsIgnoreCase("S") || voyageparty.equalsIgnoreCase("O") || voyageparty.equalsIgnoreCase("C") ||
			voyageparty.equalsIgnoreCase("R") || voyageparty.equalsIgnoreCase("J")) && !voyageThirdParty.equalsIgnoreCase("T")) {
				
				
				
				
				
				// NEW IMPLEMENT BY VICKY
				
				
				if(voyageparty.equalsIgnoreCase("O")){
					
					//checkETD = objLoadingSummaryDAO.checkETDforo(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(), Integer.parseInt(objPassedParmeters.getPolSeq()),1);
					checkETD = objLoadingSummaryDAO.checkETD(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(), Integer.parseInt(objPassedParmeters.getPolSeq()),1);

				}else{
					charterHire = objLoadingSummaryDAO.checkCharterHired(objPassedParmeters.getVessel(), objPassedParmeters.getVoyage(),
							objPassedParmeters.getPol(), objPassedParmeters.getPolSeq());
					checkdeparturehdr = objLoadingSummaryDAO.checkdepartuerhdr(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(), Integer.parseInt(objPassedParmeters.getPolSeq()));
					checkETD = objLoadingSummaryDAO.checkETD(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(), Integer.parseInt(objPassedParmeters.getPolSeq()),1);
				}
				
				
				
				
				
				
				
				
				if (checkETD) {
					if ((!voyageClose) && (polPodright) && (hubright) && (departurerpt) && (arrivalrpt) && (charterHire)) {
						alLoadingSummaryBean = objLoadingSummaryDAO.getViewApproveLoadingSummary(objPassedParmeters.getVoyage(),
								objPassedParmeters.getPol(), objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(),
								objPassedParmeters.getSlot(), objPassedParmeters.getStack(),objPassedParmeters.getMloName());
						sailingDate = objLoadingSummaryDAO.getShowSailingDate(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
								objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(),0);
						if (!sailingDate.equals("")) {
							countDays = objLoadingSummaryDAO.getCountDays(sailingDate);
						}

						objResultBean.setAddLoadingSummary(alLoadingSummaryBean);
						objResultBean.setSailingDate(sailingDate);
						objResultBean.setCountDays(countDays);
					}else{
						sailingDate = objLoadingSummaryDAO.getShowSailingDate(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
								objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(),0);
						objResultBean.setSailingDate(sailingDate);

					}
				}

			} else if ((!voyageClose) && (polPodright) && (hubright)) {
				alLoadingSummaryBean = objLoadingSummaryDAO.getViewApproveLoadingSummary(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
						objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(), objPassedParmeters.getStack(),objPassedParmeters.getMloName());
				sailingDate = objLoadingSummaryDAO.getShowSailingDate(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
						objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(),0);
				if (!sailingDate.equals("")) {
					countDays = objLoadingSummaryDAO.getCountDays(sailingDate);
				}

				objResultBean.setAddLoadingSummary(alLoadingSummaryBean);
				objResultBean.setSailingDate(sailingDate);
				objResultBean.setCountDays(countDays);
			}
			
			objResultBean.setSlotList(objLoadingSummaryDAO.getSlotList(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
					objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(), "",
					objPassedParmeters.getStack()));
			objResultBean.setSlotWiseDetails(objLoadingSummaryDAO.setSlotWiseNtApprovedDtl(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
					objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(),objPassedParmeters.getPodSeq(),objPassedParmeters.getSlot(),objPassedParmeters.getStack()));
			
			objResultBean.setSubTotalslotWiseDetails(objLoadingSummaryDAO.setSlotWiseNtApprovedDtlFinal(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
					objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(),objPassedParmeters.getPodSeq(),objPassedParmeters.getSlot(),objPassedParmeters.getStack()));

		} catch (Exception e) {
			e.printStackTrace();

		}
		if (checkingLoadingId) {
			objResultBean.setErrors("checkLoadingno");
			objResultBean.setSuccess(false);
		} else if ((!arrivalrpt && activityCode.equalsIgnoreCase("A0001"))
				|| (!arrivalrpt && activityCode.equalsIgnoreCase("A0002"))) {
			objResultBean.setErrors("data.arrivalrpt");
			objResultBean.setSuccess(false);
		}else if(checkdeparturehdr){
			objResultBean.setErrors("checkdeparturehdr");
			objResultBean.setSuccess(false);
		}
			else if ((!departurerpt && activityCode.equalsIgnoreCase("A0001"))
		
				|| (!departurerpt && activityCode.equalsIgnoreCase("A0002"))) {
			objResultBean.setErrors("data.departurerpt");
			objResultBean.setSuccess(false);
		} else if (!checkETD && (voyageparty.equalsIgnoreCase("S") || voyageparty.equalsIgnoreCase("O") || voyageparty.equalsIgnoreCase("C") ||
			voyageparty.equalsIgnoreCase("R") || voyageparty.equalsIgnoreCase("J")) && !voyageThirdParty.equalsIgnoreCase("T")) {
			objResultBean.setErrors("ETDdateexpired");
			objResultBean.setSuccess(false);
		} else if (voyageClose) {
			objResultBean.setErrors("voyageclose");
			objResultBean.setSuccess(false);
		} else if (!polPodright) {
			objResultBean.setErrors("portrights");
			objResultBean.setSuccess(false);
		} else if (!hubright) {
			objResultBean.setErrors("portrights");
			objResultBean.setSuccess(false);
		} else if (!charterHire) {
			objResultBean.setErrors("charterHire");
			objResultBean.setSuccess(false);
		} else if (checkUnlockFlag.equals("Y")) {
			objResultBean.setErrors("data.UnlockedDateAlert");
			objResultBean.setSuccess(false);
		} else if (checkApproveDate && objResultBean.getAddLoadingSummary().size() == 0) {
			objResultBean.setErrors("RecordsEmpty");
			objResultBean.setSuccess(false);
		} else if (checkApproveDate) {
			objResultBean.setErrors("CheckApprove");
			objResultBean.setSuccess(false);
		}  else if (checkSailingDate) {
			objResultBean.setErrors("SalingDateExpired");
			objResultBean.setSuccess(false);
		} else {
			objResultBean.setSuccess(true);
			objResultBean.setVoyageAlert(voyageAlert);
		}

		return objResultBean;
	}

	/**
	 * View Admin
	 */
	@Override
	public LoadingSummaryResultBean getViewAdminLoadingSummaryDetails(LoadingSummaryDTOBean viewloadingSummaryData) {
		LoadingSummaryResultBean objResultBean = new LoadingSummaryResultBean();
		List<LoadingSummaryBean> alLoadingSummaryBean = new ArrayList<>();
		LoadingSummaryResult objPassedParmeters = new LoadingSummaryResult();
		String sailingDate = "";
		int countDays = 0;
		boolean voyageClose = false, compareDate = false;
		try {
			objPassedParmeters = getPassedParametersDtls(viewloadingSummaryData);
			voyageClose = checkExistVoyage(objPassedParmeters.getVoyage());

			if (!voyageClose) {
				alLoadingSummaryBean = objLoadingSummaryDAO.getViewAddLoadingSummary(objPassedParmeters.getVessel(), objPassedParmeters.getVoyage(),
						objPassedParmeters.getPol(), objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(),
						objPassedParmeters.getStack(),objPassedParmeters.getMloName());
				objResultBean.setAddLoadingSummary(alLoadingSummaryBean);
				sailingDate = objLoadingSummaryDAO.getSailingDate(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
						objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getPodSeq());
				if (!sailingDate.equals("")) {
					countDays = objLoadingSummaryDAO.getCountDays(sailingDate);
					compareDate = objLoadingSummaryDAO.CompareSailingDateWithLoading(sailingDate, objPassedParmeters.getVoyage(),
							objPassedParmeters.getPol(), objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot());
				}
				if (compareDate) {
					objResultBean.setExistSailingDate(true);
				} else {
					objResultBean.setExistSailingDate(false);
				}
				objResultBean.setSailingDate(sailingDate);
				objResultBean.setCountDays(countDays);
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		if (voyageClose) {
			objResultBean.setErrors("voyageclose");
			objResultBean.setSuccess(false);
		} else {
			objResultBean.setSuccess(true);
		}

		return objResultBean;
	}

	
	@Override
	public LoadingSummaryResultBean getViewAdminApproveLoadingSummaryDetails(LoadingSummaryDTOBean viewobjloadingSummaryData) {
		LoadingSummaryResultBean objApprovResultBean = new LoadingSummaryResultBean();
		List<LoadingSummaryBean> alLoadingSummaryBean = new ArrayList<>();
		LoadingSummaryResult objPassedParmeters = new LoadingSummaryResult();
		Boolean voyageAlert = true;
		boolean charterHire = true;
		boolean arrivalrpt = true;
		boolean departurerpt = true;
		String sailingDate = "";
		String voyageparty = "";
		String voyageThirdParty = "";
		String activityCode = "";

		voyageAlert = objLoadingSummaryDAO.checkVoyageStartDate(viewobjloadingSummaryData.getVoyage());
		try {
			objPassedParmeters = getPassedParametersDtls(viewobjloadingSummaryData);
			activityCode = objLoadingSummaryDAO.getactivityCode(viewobjloadingSummaryData.getVoyage());
			voyageparty = objLoadingSummaryDAO.getVoaygeParty(objPassedParmeters.getVoyage());
			voyageThirdParty = objLoadingSummaryDAO.getVoyageType(objPassedParmeters.getVoyage());
			sailingDate = objLoadingSummaryDAO.getShowSailingDate(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(), objPassedParmeters.getPolSeq(),
					objPassedParmeters.getPod(), objPassedParmeters.getSlot(), 0);

			if (voyageparty.matches("S|C|R|J") && !voyageThirdParty.equalsIgnoreCase("T")) {
				charterHire = objLoadingSummaryDAO.checkCharterHired(objPassedParmeters.getVessel(), objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
						objPassedParmeters.getPolSeq());
			}
			if ((activityCode.equalsIgnoreCase("A0001")) || (activityCode.equalsIgnoreCase("A0002"))) {
				arrivalrpt = objLoadingSummaryDAO.checkarrivalrpt(objPassedParmeters.getVoyage(), objPassedParmeters.getPolSeq());
				departurerpt = objLoadingSummaryDAO.checkDeparturerpt(objPassedParmeters.getVoyage(), objPassedParmeters.getPolSeq());
			}
			if (arrivalrpt) {
				alLoadingSummaryBean = objLoadingSummaryDAO.getViewAdminApproveLoadingSummary(objPassedParmeters);
				charterHire = true;
				if (charterHire && departurerpt && arrivalrpt && alLoadingSummaryBean != null && !alLoadingSummaryBean.isEmpty()) {
					objApprovResultBean.setAddLoadingSummary(alLoadingSummaryBean);
					objApprovResultBean.setVoyageAlert(voyageAlert);
				}

				else if (alLoadingSummaryBean == null || alLoadingSummaryBean.isEmpty()) {
					objApprovResultBean.setAddLoadingSummary(alLoadingSummaryBean);
					objApprovResultBean.setSuccess(false);
				} else if ((voyageparty.matches("S|C|R|J") && !voyageThirdParty.equalsIgnoreCase("T")) && !charterHire) {
					objApprovResultBean.setSailingDate(sailingDate);
					objApprovResultBean.setErrors("charterHire");
					objApprovResultBean.setSuccess(false);
				}
			} else {
				objApprovResultBean.setSailingDate(sailingDate);
				objApprovResultBean.setAddLoadingSummary(alLoadingSummaryBean);
				objApprovResultBean.setErrors("charterHire");
				if (arrivalrpt) {
					objApprovResultBean.setErrors("data.arrivalrpt");
					objApprovResultBean.setSuccess(false);

				} else {
					objApprovResultBean.setErrors("data.arrivalrpt");
					objApprovResultBean.setSuccess(false);
				}

			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		return objApprovResultBean;
	}

	/**
	 * View Unlock
	 */

	@Override
	public LoadingSummaryResultBean getViewUnlockLoadingSummaryDetails(LoadingSummaryDTOBean viewloadingSummaryData) {
		LoadingSummaryResultBean objResultBean = new LoadingSummaryResultBean();
		LoadingSummaryResult objPassedParmeters = new LoadingSummaryResult();
		List<LoadingSummaryBean> alLoadingSummaryBean = new ArrayList<>();
		String voyageparty = "", sailingDate = "";
		int countDays = 0;
		boolean voyageClose = false, polPodright = true, hubright = true, approvedaftr48hrs = false, checkETD = false;
		try {
			objPassedParmeters = getPassedParametersDtls(viewloadingSummaryData);
			voyageClose = checkExistVoyage(objPassedParmeters.getVoyage());
			voyageparty = objLoadingSummaryDAO.getVoaygeParty(objPassedParmeters.getVoyage());
			String methodName = "unlock";
			if (voyageparty.equalsIgnoreCase("S") || voyageparty.equalsIgnoreCase("O") || voyageparty.equalsIgnoreCase("C") ||
			voyageparty.equalsIgnoreCase("R") || voyageparty.equalsIgnoreCase("J")) {

				checkETD = objLoadingSummaryDAO.checkETD(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(), Integer.parseInt(objPassedParmeters.getPolSeq()),0);

				if (checkETD) {
					if ((!voyageClose) && (polPodright) && (hubright)) {
						approvedaftr48hrs = objLoadingSummaryDAO.checkApprvedaft48hrs(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
								objPassedParmeters.getPolSeq());
						if (!approvedaftr48hrs) {
							alLoadingSummaryBean = objLoadingSummaryDAO.getViewUnlockLoadingSummary(objPassedParmeters.getVoyage(),
									objPassedParmeters.getPol(), objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(),
									objPassedParmeters.getSlot(), methodName, objPassedParmeters.getStack(),objPassedParmeters.getMloName());
							sailingDate = objLoadingSummaryDAO.getShowSailingDate(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
									objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(),0);
							if (!sailingDate.equals("")) {
								countDays = objLoadingSummaryDAO.getCountDays(sailingDate);
							}

							objResultBean.setAddLoadingSummary(alLoadingSummaryBean);
							objResultBean.setSailingDate(sailingDate);
							objResultBean.setCountDays(countDays);
						}
					}
				}
			} else {
				if ((!voyageClose) && (polPodright) && (hubright)) {
					approvedaftr48hrs = objLoadingSummaryDAO.checkApprvedaft48hrs(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
							objPassedParmeters.getPolSeq());
					if (!approvedaftr48hrs) {
						alLoadingSummaryBean = objLoadingSummaryDAO.getViewUnlockLoadingSummary(objPassedParmeters.getVoyage(),
								objPassedParmeters.getPol(), objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(),
								objPassedParmeters.getSlot(), methodName, objPassedParmeters.getStack(),objPassedParmeters.getMloName());
						sailingDate = objLoadingSummaryDAO.getShowSailingDate(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
								objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(),0);
						if (!sailingDate.equals("")) {
							countDays = objLoadingSummaryDAO.getCountDays(sailingDate);
						}

						objResultBean.setAddLoadingSummary(alLoadingSummaryBean);
						objResultBean.setSailingDate(sailingDate);
						objResultBean.setCountDays(countDays);
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();

		}

		if (!checkETD && (voyageparty.equalsIgnoreCase("S") || voyageparty.equalsIgnoreCase("O") || voyageparty.equalsIgnoreCase("C") ||
				voyageparty.equalsIgnoreCase("R") || voyageparty.equalsIgnoreCase("J"))) {
			objResultBean.setErrors("ETDdateexpired");
			objResultBean.setSuccess(false);
		} else if (voyageClose) {
			objResultBean.setErrors("voyageclose");
			objResultBean.setSuccess(false);
		} else if (!polPodright) {
			objResultBean.setErrors("portrights");
			objResultBean.setSuccess(false);
		} else if (!hubright) {
			objResultBean.setErrors("portrights");
			objResultBean.setSuccess(false);
		} else if (approvedaftr48hrs) {
			objResultBean.setErrors("aprvedaft48hrs");
			objResultBean.setSuccess(false);
		} else {
			objResultBean.setSuccess(true);
		}
		return objResultBean;
	}

	@Override
	public LoadingSummaryResultBean getViewRemoveUnlockLoadingSummaryDetails(LoadingSummaryDTOBean viewloadingSummaryData) {
		LoadingSummaryResultBean objResultBean = new LoadingSummaryResultBean();
		LoadingSummaryResult objPassedParmeters = new LoadingSummaryResult();
		List<LoadingSummaryBean> alLoadingSummaryBean = new ArrayList<>();
		String sailingDate = "";
		int countDays = 0;
		boolean voyageClose = false;
		try {
			objPassedParmeters = getPassedParametersDtls(viewloadingSummaryData);

			String methodName = "adminunlock";
			voyageClose = checkExistVoyage(objPassedParmeters.getVoyage());

			if (!voyageClose) {
				alLoadingSummaryBean = objLoadingSummaryDAO.getViewUnlockLoadingSummary(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
						objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(), methodName,
						objPassedParmeters.getStack(),objPassedParmeters.getMloName());
				sailingDate = objLoadingSummaryDAO.getShowSailingDate(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
						objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(),0);
				if (!sailingDate.equals("")) {
					countDays = objLoadingSummaryDAO.getCountDays(sailingDate);
				}

				objResultBean.setAddLoadingSummary(alLoadingSummaryBean);
				objResultBean.setSailingDate(sailingDate);
				objResultBean.setCountDays(countDays);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		if (voyageClose) {
			objResultBean.setErrors("voyageclose");
			objResultBean.setSuccess(false);
		} else {
			objResultBean.setSuccess(true);
		}
		return objResultBean;
	}

	private List<LoadingSummaryBean> whenFilteringLoadingSummaryList(List<LoadingSummaryBean> listfullyobjectLoadingSummaryval,UserDetail userDetails){
		List<LoadingSummaryBean> alResult=new ArrayList<>();
		for(LoadingSummaryBean objLoadingBean :listfullyobjectLoadingSummaryval){
			if(objLoadingBean.getDefaultcheckBoxId()){
				if( (objLoadingBean.getBillingTerms()!=null && !objLoadingBean.getBillingTerms().equalsIgnoreCase("Not to be Invoiced")) || (userDetails.getUserId().matches("M026|M022|M001") && objLoadingBean.getBillingTerms()!=null && objLoadingBean.getBillingTerms().equalsIgnoreCase("Not to be Invoiced")) ){
					alResult.add(objLoadingBean);					
				}else{
					objLoadingBean.setDefaultcheckBoxId(false);
				}
			}
		}
		return alResult;
	}
	
	private List<LoadingSummaryBean> whenFilteringLoadingSummaryListCA(List<LoadingSummaryCorrectionBean> listfullyobjectLoadingSummaryval){
		List<LoadingSummaryBean> alResult=new ArrayList<>();
		for(LoadingSummaryCorrectionBean objLoadingBean :listfullyobjectLoadingSummaryval){
			if(objLoadingBean.getReference().equalsIgnoreCase("C")){
				LoadingSummaryBean bn = new LoadingSummaryBean();
				bn.setVoyage(objLoadingBean.getVoyage());
				bn.setPol(objLoadingBean.getPol() );
				bn.setPod(objLoadingBean.getPod() );
				alResult.add(bn);	
			}
		}
		return alResult;
	}
	private List<LoadingSummaryBean> whenFilteringLoadingSummaryList(List<LoadingSummaryBean> listfullyobjectLoadingSummaryval,String voyage){
		List<LoadingSummaryBean> alResult=new ArrayList<>();
		for(LoadingSummaryBean objLoadingBean :listfullyobjectLoadingSummaryval){
			if(objLoadingBean.getDefaultcheckBoxId() && voyage.equals(objLoadingBean.getVoyage())){
				alResult.add(objLoadingBean);	
			}
		}
		return alResult;
	}
	
	@Override
	public LoadingSummaryResult addLoadingSummary(LoadingSummaryDTOBean objLoadingSummaryDTOBean) {
		LoadingSummaryResult objAddResult = new LoadingSummaryResult();
		String blgenerated = "", exVoyage = "";
		String errors = "", error = "";
		Boolean shiftBookingDone = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			shiftBookingDone = objLoadingSummaryDAO.checkShiftBooking(objLoadingSummaryDTOBean);
			if(shiftBookingDone){
			objLoadingSummaryDAO.sailingDateExist(objLoadingSummaryDTOBean);
			List<LoadingSummaryBean> alFilteredResult=whenFilteringLoadingSummaryList(objLoadingSummaryDTOBean.getListLoadingSummary(),userDetails);
			String activityTypeCount = objbookingRequestDAO.getVoyageActivityOwn(objLoadingSummaryDTOBean.getVoyage());

			errors = checkValdaitionofLoadings(alFilteredResult,userDetails, activityTypeCount, objLoadingSummaryDTOBean.getVoyage());
			
			if(errors==null || errors.isEmpty()){
			if (objLoadingSummaryDTOBean.getMethodName().equalsIgnoreCase("Add")) {
				errors = "";
				error = "";
				if(alFilteredResult.size() > 0){
					for(LoadingSummaryBean objLoadingSummaryBean : alFilteredResult){
					blgenerated = "";
					exVoyage = "";
					if (objLoadingSummaryBean.getBookingStatus().equalsIgnoreCase("P")) {
						if (objLoadingSummaryBean.getDefaultcheckBoxId()) {
							objLoadingSummaryBean.setSailingDate(objLoadingSummaryDTOBean.getSailingDate());

							if (objLoadingSummaryBean.getFlag().equals("0")) {
								blgenerated = "B";
							} else if (objLoadingSummaryBean.getFlag().equals("1")) {
								blgenerated = "B";
								exVoyage = objLoadingSummaryBean.getVoyage();
							} else {
								int flag = Integer.parseInt(objLoadingSummaryBean.getFlag());
								if (flag >= 2) {
									blgenerated = "C";
									exVoyage = objLoadingSummaryBean.getExvoyage();
								}
							}

							objAddResult = objLoadingSummaryDAO.insertLoadingSummary(objLoadingSummaryDTOBean, objLoadingSummaryBean, blgenerated,
									exVoyage, userDetails.getUserId());

							if (!CommonExcelUtils.checkEmptyString(objAddResult.getError()).equals("")) {
								//- included by Moorthy on 17-02-2025
								if(objAddResult.getError().contains("NIL")) {
									error += error.equals("") ? (objLoadingSummaryBean.getMloName() + "-" + objAddResult.getError()) : "</br>"
											+ (objAddResult.getError());
								}else {
								error += error.equals("") ? (objLoadingSummaryBean.getMloName() + "-" + objAddResult.getError()) : "</br>"
										+ (objLoadingSummaryBean.getMloName() + "-" + objAddResult.getError());
								}
								objAddResult.setError("");
							}
						}
					} else {
						errors += errors.equals("") ? (objLoadingSummaryBean.getMloName()) : "," + objLoadingSummaryBean.getMloName();

					}
				}
			}
				if (!error.equals("")) {
					objAddResult.setErrors(error);
					objAddResult.setSuccess(false);
				} else if (!errors.equals("")) {
					objAddResult.setCode("T");
					objAddResult.setErrors(errors);
					objAddResult.setSuccess(false);
				} else {
					objAddResult.setCode("");
					objAddResult.setErrors("");
					objAddResult.setSuccess(true);
				}
			} else if (objLoadingSummaryDTOBean.getMethodName().equalsIgnoreCase("AdminAdd")) {
				error = "";
				Iterator<LoadingSummaryBean> aliterator = objLoadingSummaryDTOBean.getListLoadingSummary().iterator();
				while (aliterator.hasNext()) {
					blgenerated = "";
					exVoyage = "";
					LoadingSummaryBean objLoadingSummaryBean = aliterator.next();
					if (objLoadingSummaryBean.getDefaultcheckBoxId()) {
						objLoadingSummaryBean.setSailingDate(objLoadingSummaryDTOBean.getSailingDate());
						if (objLoadingSummaryBean.getFlag().equals("0")) {
							blgenerated = "B";
						} else if (objLoadingSummaryBean.getFlag().equals("1")) {
							blgenerated = "B";
							exVoyage = objLoadingSummaryBean.getVoyage();
						} else {
							int flag = Integer.parseInt(objLoadingSummaryBean.getFlag());
							if (flag >= 2) {
								blgenerated = "C";
								exVoyage = objLoadingSummaryBean.getExvoyage();
							}
						}

						objAddResult = objLoadingSummaryDAO.insertLoadingSummary(objLoadingSummaryDTOBean, objLoadingSummaryBean, blgenerated,
								exVoyage, userDetails.getUserId());

						if (!CommonExcelUtils.checkEmptyString(objAddResult.getError()).equals("")) {
							//- included by Moorthy on 17-02-2025
							if(objAddResult.getError().contains("NIL")) {
								error += error.equals("") ? (objLoadingSummaryBean.getMloName() + "-" + objAddResult.getError()) : "</br>"
										+ (objAddResult.getError());
							}else {
							error += error.equals("") ? (objLoadingSummaryBean.getMloName() + "-" + objAddResult.getError()) : "</br>"
									+ (objLoadingSummaryBean.getMloName() + "-" + objAddResult.getError());
							}
							objAddResult.setError("");
						}
					}
				}

				if (!error.equals("")) {
					objAddResult.setErrors(error);
					objAddResult.setSuccess(false);
				} else {
					objAddResult.setCode("");
					objAddResult.setErrors("");
					objAddResult.setSuccess(true);
				}
			}
			alFilteredResult = objLoadingSummaryDTOBean.getListLoadingSummary().stream().filter(fList -> fList.getBillingTerms().equals("Not to be Invoiced")).collect(Collectors.toList());
			if(alFilteredResult!=null && alFilteredResult.size()>0 && !userDetails.getUserId().matches("E046|E367|E0001")) {
				objAddResult.getErrors().set(0, objAddResult.getErrors().get(0)+"Not To be Invoiced not allowed!");
			}
			}else{
				objAddResult.setErrors(errors);
			}
			}else{
				objAddResult.setSuccess(false);
				objAddResult.setErrors("Port sequence mismatches with voyage! ");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objAddResult;
	}

	@Override
	public LoadingSummaryResult modifyLoadingSummary(LoadingSummaryDTOBean objLoadingSummaryDTOBean) {
		LoadingSummaryResult objModifyResult = new LoadingSummaryResult();
		Boolean shiftBookingDone = false;
		String errors = "", error = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			Iterator<LoadingSummaryBean> aliterator = objLoadingSummaryDTOBean.getListLoadingSummary().iterator();
			shiftBookingDone = objLoadingSummaryDAO.checkShiftBooking(objLoadingSummaryDTOBean);
			if(shiftBookingDone){
				List<LoadingSummaryBean> alFilteredResult=whenFilteringLoadingSummaryList(objLoadingSummaryDTOBean.getListLoadingSummary(),userDetails);
				String activityTypeCount = objbookingRequestDAO.getVoyageActivityOwn(objLoadingSummaryDTOBean.getVoyage());

				errors = checkValdaitionofLoadings(alFilteredResult,userDetails, activityTypeCount, objLoadingSummaryDTOBean.getVoyage());
				if(errors==null || errors.isEmpty()){
				
			while (aliterator.hasNext()) {
				LoadingSummaryBean objmodifyLoadingSummaryBean = aliterator.next();
				if (objmodifyLoadingSummaryBean.getDefaultcheckBoxId()) {
					objmodifyLoadingSummaryBean.setSailingDate(objLoadingSummaryDTOBean.getSailingDate());
					objModifyResult = objLoadingSummaryDAO.modifyLoadingSummary(objLoadingSummaryDTOBean, objmodifyLoadingSummaryBean,
							userDetails.getUserId());

					if (!CommonExcelUtils.checkEmptyString(objModifyResult.getError()).equals("")) {
						error += error.equals("") ? (objmodifyLoadingSummaryBean.getLoadingId() + "-" + objModifyResult.getError()) : "</br>"
								+ (objmodifyLoadingSummaryBean.getLoadingId() + "-" + objModifyResult.getError());
						objModifyResult.setError("");
					}
				}
			}
			objLoadingSummaryDAO.sailingDateExist(objLoadingSummaryDTOBean);

			// Mail After Modify Loading Summary Details
			if (error.equals("")) {
				objModifyResult.setSuccess(true);
				commonMail(objLoadingSummaryDTOBean, userDetails, "Modified", "Modified");
			} else {
				objModifyResult.setSuccess(false);
				objModifyResult.setErrors(error);
			}
			}else{
				objModifyResult.setErrors(errors);
			}
			}else{
				objModifyResult.setSuccess(false);
				objModifyResult.setErrors("Port sequences mismatch with the voyage!");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objModifyResult;
	}

	@Transactional(rollbackFor=Exception.class)
	@Override
	public LoadingSummaryResult approveLoadingSummary(LoadingSummaryDTOBean objLoadingSummaryDTOBean) {
		LoadingSummaryResult objapprvSummaryResult = new LoadingSummaryResult();
		List<LoadingSummaryBean> mailFrstTranshLeg = new ArrayList<>();
		String error = "", errors = "";
		Boolean shiftBookingDone = false;
		Set<String> voyageset=new HashSet<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			System.out.println("Loading Approve-Opening time ==============>"+CommonExcelUtils.getCurrentTimeStamp());
			shiftBookingDone = objLoadingSummaryDAO.checkShiftBooking(objLoadingSummaryDTOBean);
			if (shiftBookingDone) {
				List<LoadingSummaryBean> alFilteredResult = whenFilteringLoadingSummaryList(objLoadingSummaryDTOBean.getListLoadingSummary(), userDetails);
				String activityTypeCount = objbookingRequestDAO.getVoyageActivityOwn(objLoadingSummaryDTOBean.getVoyage());

				errors = checkValdaitionofLoadings(alFilteredResult, userDetails, activityTypeCount, objLoadingSummaryDTOBean.getVoyage());
				if (errors == null || errors.isEmpty()) {
					Map purchasequoteMP = purchaseQuoteConfirmationMail1New(objLoadingSummaryDTOBean, 0, userDetails);
					// error = purchaseQuoteConfirmationMail1(objLoadingSummaryDTOBean,0);
					error = purchasequoteMP.get("error").toString();
					if(error.isEmpty()) {
						/// check t/s thc availability only when no error///
						error = checkTsTHCRateAvailablity(alFilteredResult, objLoadingSummaryDTOBean.getVoyage());
					}
					
					if (error.equals("")) {
						Iterator<LoadingSummaryBean> aliterator = objLoadingSummaryDTOBean.getListLoadingSummary().iterator();
						while (aliterator.hasNext()) {
							LoadingSummaryBean objapproveLoadingSummaryBean = aliterator.next();
							if (objapproveLoadingSummaryBean.getDefaultcheckBoxId()) {

								objapproveLoadingSummaryBean.setSailingDate(objLoadingSummaryDTOBean.getSailingDate());
								objapproveLoadingSummaryBean.setVoyage(objLoadingSummaryDTOBean.getVoyage());
								objapproveLoadingSummaryBean.setVessel(objLoadingSummaryDTOBean.getVessel());

								if (!objLoadingSummaryDTOBean.getPol().equals("")) {
									String pollist[] = getStringSplit1(objLoadingSummaryDTOBean.getPol());
									objapproveLoadingSummaryBean.setPol(pollist[1]);
									objapproveLoadingSummaryBean.setPortSequence(pollist[0]);
								}
								objapprvSummaryResult = objLoadingSummaryDAO.approveLoadingSummary(objLoadingSummaryDTOBean, objapproveLoadingSummaryBean, userDetails.getUserId(),
										purchasequoteMP);

								if (!CommonExcelUtils.checkEmptyString(objapprvSummaryResult.getError()).equals("")) {
									error += error.equals("") ? (objapproveLoadingSummaryBean.getLoadingId() + "-" + objapprvSummaryResult.getError())
											: "</br>" + (objapproveLoadingSummaryBean.getLoadingId() + "-" + objapprvSummaryResult.getError());
									objapprvSummaryResult.setError("");
								}

								if (objapproveLoadingSummaryBean.getFlag().equals("1")) {
									mailFrstTranshLeg.add(objapproveLoadingSummaryBean);
								}
							}
							voyageset.add(objLoadingSummaryDTOBean.getVoyage());
						}

						if (error.equals("")) {
							
							// -- Added After approval
							if(objLoadingSummaryDTOBean.getExceededLoadingIds() != null && (!objLoadingSummaryDTOBean.getExceededLoadingIds().isEmpty()) && (!objLoadingSummaryDTOBean.getExceededLoadingIds().startsWith(","))) {
								objLoadingSummaryDAO.addTdrDelayedApprovalDetails(objLoadingSummaryDTOBean, userDetails.getUserId());
							}
							
							objapprvSummaryResult.setSuccess(true);
							objLoadingSummaryDAO.agencyTariffUpdate(userDetails.getUserId(), objLoadingSummaryDTOBean);
							boolean isBunkerConfirm = objLoadingSummaryDAO.bunkerConfirmation(objLoadingSummaryDTOBean.getVoyage(), objLoadingSummaryDTOBean.getPol(), "B", "");
							boolean isCharterConfirm = objLoadingSummaryDAO.bunkerConfirmation(objLoadingSummaryDTOBean.getVoyage(), "", "C",
									objLoadingSummaryDTOBean.getSailingDate());
							if (isBunkerConfirm || isCharterConfirm) {
								bunkerConfirmationMail(userDetails, objLoadingSummaryDTOBean.getVoyage(), isBunkerConfirm, isCharterConfirm, objLoadingSummaryDTOBean.getPol());
							}
							// purchaseQuoteConfirmationMail(userDetails,objLoadingSummaryDTOBean,voyageset);
							sendMailThread(userDetails, objLoadingSummaryDTOBean, mailFrstTranshLeg, 0);

							final String voyage = objLoadingSummaryDTOBean.getVoyage();

							// new code added for MARSALINER to Coastal sync

							new Thread(new Runnable() {
								@Override
								public void run() {/*

									try {

										System.out.println("MARSALINER to Coastal sync Voyage Wise");

										String url = "https://coastal.simamarine.in/CoastalLiner/app/scheduler/syncFeederToCoastalVoyage?voyage=" + voyage;
										// String url =
										// "http://localhost:8089/app/scheduler/syncFeederToCoastalVoyage?voyage="+voyage;
										System.out.println("URL" + url);

										ObjectMapper mapper = new ObjectMapper();

										// rbean.setSlotMsgId(String.valueOf(drow.get("slot_msg_id")));

										// convert user object to json string
										// and return it
										String userJson = null;
										userJson = mapper.writeValueAsString("test");

										String dataHistory = postRequest(url, userJson);

										System.out.println("MARSALINER to Coastal sync Voyage Wise end");

									} catch (Exception e) {

										e.printStackTrace();
									}

								*/}
							}).start();

							// End new code added for MARSALINER to Coastal sync

						} else {
							objapprvSummaryResult.setSuccess(false);
							objapprvSummaryResult.setErrors(error);
						}
					} else {
						objapprvSummaryResult.setSuccess(false);
						objapprvSummaryResult.setErrors(error);
					}
				} else {
					objapprvSummaryResult.setErrors(errors);
				}
			}else{
			objapprvSummaryResult.setSuccess(false);
			objapprvSummaryResult.setErrors("Port sequence mismatches! ");
		}
			if(objapprvSummaryResult.isSuccess()){
				List<String> alCount=objflsLoadingSummaryDAO.getVarianceDetails(objLoadingSummaryDTOBean.getVoyage() ,objLoadingSummaryDTOBean.getPol(),0);
				if(alCount.size() > 0){
					objapprvSummaryResult.setCode("1");
				}else{
					objapprvSummaryResult.setCode("0");
				}
			}
			System.out.println("Loading Approve -Closing time ==============>"+CommonExcelUtils.getCurrentTimeStamp());

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		return objapprvSummaryResult;
	}

	
	private void sendMailThread(final UserDetail userDetails, final LoadingSummaryDTOBean objLoadingSummaryDTOBean,final List<LoadingSummaryBean> mailFrstTranshLeg,final int id) {
		System.out.println("Thread");
		new Thread(new Runnable() {
			 @Override
			public void run() {
           	try {
           		approveTranshipmentMail(objLoadingSummaryDTOBean, mailFrstTranshLeg, userDetails);
           		approveMail(objLoadingSummaryDTOBean, userDetails);
           		commonMail(objLoadingSummaryDTOBean, userDetails, "Approved", "Approved");
           		if(id == 0){
           			List<String> alCount=objflsLoadingSummaryDAO.getVarianceDetails(objLoadingSummaryDTOBean.getVoyage() ,objLoadingSummaryDTOBean.getPol(),1);
               		if(alCount.size() > 0){
               			varianceMail(alCount, userDetails, objLoadingSummaryDTOBean.getVoyage());
               		}
           		}
           		}catch(Exception e){
					e.printStackTrace();
				}
        		
            }
       }).start();
	}

	@Override
	public LoadingSummaryResult insAdminapproveLoadingSummary(LoadingSummaryDTOBean objLoadingSummaryDTOBean) {

		LoadingSummaryResult objapprvSummaryResult = new LoadingSummaryResult();
		List<LoadingSummaryBean> mailFrstTranshLeg = new ArrayList<>();
		String error = "",errors = "";
		Set<String> voyageset=new HashSet<>();
		Set<String> voyageset1=new HashSet<>();
		Boolean shiftBookingDone = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			shiftBookingDone = objLoadingSummaryDAO.checkShiftBooking(objLoadingSummaryDTOBean);
			if (shiftBookingDone) {
				List<LoadingSummaryBean> alFilteredResult = whenFilteringLoadingSummaryList(objLoadingSummaryDTOBean.getListLoadingSummary(), userDetails);
				String activityTypeCount = objbookingRequestDAO.getVoyageActivityOwn(objLoadingSummaryDTOBean.getVoyage());

				errors = checkValdaitionofLoadings(alFilteredResult, userDetails, activityTypeCount, objLoadingSummaryDTOBean.getVoyage());
				if (errors == null || errors.isEmpty()) {
					Map purchasequoteMP = new HashMap<>();
					// error =
					// purchaseQuoteConfirmationMail1(objLoadingSummaryDTOBean,1);
					purchasequoteMP = purchaseQuoteConfirmationMail1New(objLoadingSummaryDTOBean, 1, userDetails);
					error = purchasequoteMP.get("error").toString();

					if (error.isEmpty()) {
						/// check t/s thc availability only when no error///
						error = checkTsTHCRateAvailablity(alFilteredResult, objLoadingSummaryDTOBean.getVoyage());
					}
					if (error.equals("")) {
						Iterator<LoadingSummaryBean> aliterator = objLoadingSummaryDTOBean.getListLoadingSummary().iterator();
						while (aliterator.hasNext()) {
							LoadingSummaryBean objapproveLoadingSummaryBean = aliterator.next();
							if (objapproveLoadingSummaryBean.getDefaultcheckBoxId()) {

								if (!objapproveLoadingSummaryBean.getPol().equals("")) {
									objLoadingSummaryDTOBean.setPol(objapproveLoadingSummaryBean.getPol());
									String pollist[] = getStringSplit1(objapproveLoadingSummaryBean.getPol());
									objapproveLoadingSummaryBean.setPol(pollist[1]);
									objapproveLoadingSummaryBean.setPortSequence(pollist[0]);
								}
								if (!objapproveLoadingSummaryBean.getPod().equals("")) {
									String podlist[] = getStringSplit1(objapproveLoadingSummaryBean.getPod());
									objapproveLoadingSummaryBean.setPod(podlist[1]);
									objapproveLoadingSummaryBean.setPodSequence(podlist[0]);
								}
								objapprvSummaryResult = objLoadingSummaryDAO.approveLoadingSummary(objLoadingSummaryDTOBean, objapproveLoadingSummaryBean, userDetails.getUserId(),
										purchasequoteMP);

								if (!CommonExcelUtils.checkEmptyString(objapprvSummaryResult.getError()).equals("")) {
									error += error.equals("") ? (objapproveLoadingSummaryBean.getLoadingId() + "-" + objapprvSummaryResult.getError())
											: "</br>" + (objapproveLoadingSummaryBean.getLoadingId() + "-" + objapprvSummaryResult.getError());
									objapprvSummaryResult.setError("");
								}

								if (objapproveLoadingSummaryBean.getFlag().equals("1")) {
									mailFrstTranshLeg.add(objapproveLoadingSummaryBean);
								}
								objLoadingSummaryDTOBean.setVoyage(objapproveLoadingSummaryBean.getVoyage());
								voyageset.add(
										objapproveLoadingSummaryBean.getVoyage() + "~" + objLoadingSummaryDTOBean.getPol() + "~" + objapproveLoadingSummaryBean.getSailingDate());
								voyageset1.add(objapproveLoadingSummaryBean.getVoyage());

								objLoadingSummaryDAO.agencyTariffUpdate(userDetails.getUserId(), objLoadingSummaryDTOBean);
							}
						}

						if (error.equals("")) {
							
							// -- Added After approval
							if((!objLoadingSummaryDTOBean.getExceededLoadingIds().isEmpty()) && (!objLoadingSummaryDTOBean.getExceededLoadingIds().startsWith(","))) {
								objLoadingSummaryDAO.addTdrDelayedApprovalDetails(objLoadingSummaryDTOBean, userDetails.getUserId());
							}
							
							objapprvSummaryResult.setSuccess(true);
							objLoadingSummaryDAO.agencyTariffUpdate(userDetails.getUserId(), objLoadingSummaryDTOBean);
							for (String object : voyageset) {
								String split[] = object.split("~");
								boolean isBunkerConfirm = objLoadingSummaryDAO.bunkerConfirmation(split[0], split[1], "B", "");
								boolean isCharterConfirm = objLoadingSummaryDAO.bunkerConfirmation(split[0], "", "C", split[2]);
								if (isBunkerConfirm || isCharterConfirm) {
									bunkerConfirmationMail(userDetails, split[0], isBunkerConfirm, isCharterConfirm, split[1]);
								}
							}
							// purchaseQuoteConfirmationMail(userDetails,objLoadingSummaryDTOBean,voyageset1);
							sendMailThread(userDetails, objLoadingSummaryDTOBean, mailFrstTranshLeg, 1);

							final String voyage = objLoadingSummaryDTOBean.getVoyage();

							// new code added for MARSALINER to Coastal sync

							new Thread(new Runnable() {
								@Override
								public void run() {/*

									try {

										System.out.println("MARSALINER to Coastal sync Voyage Wise");

										String url = "https://coastal.simamarine.in/CoastalLiner/app/scheduler/syncFeederToCoastalVoyage?voyage=" + voyage;
										// String url =
										// "http://localhost:8089/app/scheduler/syncFeederToCoastalVoyage?voyage="+voyage;
										System.out.println("URL" + url);

										ObjectMapper mapper = new ObjectMapper();

										// rbean.setSlotMsgId(String.valueOf(drow.get("slot_msg_id")));

										// convert user object to json string
										// and return it
										String userJson = null;
										userJson = mapper.writeValueAsString("test");

										String dataHistory = postRequest(url, userJson);

										System.out.println("MARSALINER to Coastal sync Voyage Wise end");

									} catch (Exception e) {

										e.printStackTrace();
									}

								*/}
							}).start();

							// End new code added for MARSALINER to Coastal sync

						} else {
							objapprvSummaryResult.setSuccess(false);
							objapprvSummaryResult.setErrors(error);
						}
					} else {
						objapprvSummaryResult.setSuccess(false);
						objapprvSummaryResult.setErrors(error);
					}
				} else {
					objapprvSummaryResult.setErrors(errors);
				}
			}else{
				objapprvSummaryResult.setSuccess(false);
				objapprvSummaryResult.setErrors("Port sequence mismatches!");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objapprvSummaryResult;
	}
	
	public String postRequest(String url, String data) {
		String output = null;
		StringBuffer stringBuffer = new StringBuffer();
		try {
			// Base64 b = new Base64();
			// String encoding = b.encodeToString(new
			// String("admin:admin").getBytes());
			DefaultHttpClient httpClient = new DefaultHttpClient();
			httpClient.getCredentialsProvider().setCredentials(new AuthScope(AuthScope.ANY_HOST, AuthScope.ANY_PORT),
					new UsernamePasswordCredentials("admin", "admin"));

			HttpPost postRequest = new HttpPost(url);

			StringEntity input = new StringEntity(data);
			input.setContentType("application/json");
			postRequest.setEntity(input);
			postRequest.addHeader("Authorization", "Basic Z3NhcmFsYXlhOlBhc3N3b3JkNA==");
			postRequest.addHeader("Content-Type", "application/json");
			HttpResponse response = httpClient.execute(postRequest);
			if (response.getStatusLine().getStatusCode() != 200) {
				throw new RuntimeException("Failed : HTTP error code : " + response.getStatusLine().getStatusCode());
			}
			BufferedReader br = new BufferedReader(new InputStreamReader((response.getEntity().getContent())));
			System.out.println("Output from Server .... \n");
			while ((output = br.readLine()) != null) {
				System.out.println(output);
				stringBuffer.append(output).append("\n");
			}
			httpClient.getConnectionManager().shutdown();

		} catch (MalformedURLException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return stringBuffer.toString();
	}

//	private String purchaseQuoteConfirmationMail1( LoadingSummaryDTOBean objLoadingSummaryDTOBean,int id){
//		List<LoadingSummaryBean> filteredVoyage=whenFilteringLoadingSummaryList(objLoadingSummaryDTOBean.getListLoadingSummary());
//		String error="";
//		Set<String> voyageset=new HashSet<>();
//		Set<String> errorSet=new HashSet<>();
//		for(LoadingSummaryBean pickVoyage :filteredVoyage){
//			voyageset.add(pickVoyage.getVoyage()+"~"+pickVoyage.getPol()+"~"+((id == 0) ? pickVoyage.getPodSequence()+"-"+pickVoyage.getPod() : pickVoyage.getPod()));
//		}
//		if (voyageset.size() > 0 ) {
//			for (String voyagePortDtls : voyageset) {
//				String splitVoyagePortDtls[] = voyagePortDtls.split("~");
//				boolean isVoyage = objLoadingSummaryDAO.purcahseQuoteConfirmation(splitVoyagePortDtls[0]);
//				if (isVoyage) {
//					boolean isPQavailble = objLoadingSummaryDAO.checkPurchaseQuotaionExistOrNot(splitVoyagePortDtls[0], splitVoyagePortDtls[1], splitVoyagePortDtls[2]);
//					if (!isPQavailble) {
//						errorSet.add("Purchase Quote is not available for POL : " + splitVoyagePortDtls[1].substring(splitVoyagePortDtls[1].indexOf("-") + 1)
//								+ " , POD :" + splitVoyagePortDtls[2].substring(splitVoyagePortDtls[2].indexOf("-") + 1) + "<br>");
//					}
//				}
//			}
//		}
//		for(String s : errorSet){
//			error +=s;	
//		}
//	return error;
//	}
	
	public Map purchaseQuoteConfirmationMail1New( LoadingSummaryDTOBean objLoadingSummaryDTOBean,int id,UserDetail userDetails){
		List<LoadingSummaryBean> filteredVoyage= new ArrayList<>();
		if(objLoadingSummaryDTOBean.getListLoadingSummary()!=null && objLoadingSummaryDTOBean.getListLoadingSummary().size()>0){
			filteredVoyage = whenFilteringLoadingSummaryList(objLoadingSummaryDTOBean.getListLoadingSummary(),userDetails);
		}else if(objLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean()!=null && objLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean().size()>0){
			filteredVoyage = whenFilteringLoadingSummaryListCA(objLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean());
		}
		String error="";
		boolean isVoyage = false;
		Map<String,String> ldgmp = new HashMap<>();
		Map pqMap = new HashMap<>();
		Set<String> voyageset=new HashSet<>();
		Set<String> errorSet=new HashSet<>();
		for(LoadingSummaryBean pickVoyage :filteredVoyage){
			voyageset.add(pickVoyage.getVoyage()+"~"+pickVoyage.getPol()+"~"+((id == 0) ? pickVoyage.getPodSequence()+"-"+pickVoyage.getPod() : pickVoyage.getPod()));
		}
		String nwld = "";
		for(LoadingSummaryBean pickVoyage :filteredVoyage){
			if(pickVoyage.getLoadingId()!=null){
				nwld = nwld.isEmpty() ? pickVoyage.getLoadingId() : nwld+","+pickVoyage.getLoadingId() ;
			}
		}
		Boolean frstlgchkflg = objLoadingSummaryDAO.checkFirtLgAppr(nwld);
		 if(frstlgchkflg){
			if (voyageset.size() > 0 ) {
				for (String voyagePortDtls : voyageset) {
					String splitVoyagePortDtls[] = voyagePortDtls.split("~");
					//Commented on 10-05-2024 and made the PQ update over schedular (Loadings Approved without Purchase Quote) - Sathiya Moorthy S
					//Un Commented on 18-03-2025, Since Sujatha advised to have a check for PQ while approving the loadings //// Mail Sub - Loadings Approved Without Purchase Quote@15/03/2025 09:19:20 - Sathiya Moorthy S
					isVoyage = objLoadingSummaryDAO.purcahseQuoteConfirmation(splitVoyagePortDtls[0]);
					if (isVoyage) {
						Map pqNo = objLoadingSummaryDAO.checkPurchaseQuotaionExistOrNotNew(splitVoyagePortDtls[0], splitVoyagePortDtls[1], splitVoyagePortDtls[2]);
						if (pqNo==null || pqNo.isEmpty() ) {
							errorSet.add("Purchase Quote is not available for POL : " + splitVoyagePortDtls[1].substring(splitVoyagePortDtls[1].indexOf("-") + 1)
									+ " , POD :" + splitVoyagePortDtls[2].substring(splitVoyagePortDtls[2].indexOf("-") + 1) + "<br>");
						}else{
							pqMap.put(voyagePortDtls, pqNo);
							ldgmp.putAll(pqNo);
						}
					}
				}
				
				if(isVoyage){
					if(objLoadingSummaryDTOBean.getListLoadingSummary()!=null && objLoadingSummaryDTOBean.getListLoadingSummary().size()>0){
						for(LoadingSummaryBean obj :objLoadingSummaryDTOBean.getListLoadingSummary()){
							if(obj.getDefaultcheckBoxId()){
								boolean chk =false;
								for ( Entry<String, String> ent : ldgmp.entrySet()) {
									if(ent.getKey().equals(obj.getLoadingId())){
										chk =true;
										break;
									} 
						        }
								if(chk==false){
									if( (obj.getM20()+obj.getM40()+obj.getM45()+obj.getD20()+obj.getD40()+obj.getD45()+obj.getOOG20()+obj.getOOG40()+obj.getR20()+obj.getR40()+obj.getFlexi20()+obj.getFlexi40())>0){
										errorSet.add("Purchase Quote is not available for Loading : " + obj.getLoadingId()+ "<br>");
										break;	
									}else {
										errorSet.clear();
									}
								}
							}
						}
					}else if(objLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean()!=null && objLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean().size()>0){
						for(LoadingSummaryCorrectionBean obj :objLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean()){
							if(obj.getReference().equalsIgnoreCase("C")){
								boolean chk =false;
								if(obj.getLoadingId()!=null && !obj.getLoadingId().isEmpty()){
									for ( Entry<String, String> ent : ldgmp.entrySet()) {
										if(ent.getKey().equals(obj.getLoadingId())){
											chk =true;
											break;
										}else if(ent.getKey()==null || ent.getKey().isEmpty()){
											chk =true;
											break;
										} 
							        }
								}else if(obj.getLoadingId()==null || obj.getLoadingId().isEmpty()){
									 chk =true;
								}
								
								if(chk==false){
									if( (Integer.parseInt(obj.getM20())+Integer.parseInt(obj.getM40())+Integer.parseInt(obj.getM45())+Integer.parseInt(obj.getD20())+Integer.parseInt(obj.getD40())+Integer.parseInt(obj.getD45())+Integer.parseInt(obj.getOOG20())+Integer.parseInt(obj.getOOG40())+Integer.parseInt(obj.getR20())+Integer.parseInt(obj.getR40())+Integer.parseInt(obj.getFlexi20())+Integer.parseInt(obj.getFlexi40()))>0){
										errorSet.add("Purchase Quote is not available for Loading : " + obj.getLoadingId()+ "<br>");
										break;	
									}else {
										errorSet.clear();
									}
								}
							}
						}
					}
				}
			}
		}else{
			errorSet.add("Selected T/S loadings first leg is not approved still! for the loadings<br>"+objLoadingSummaryDAO.getFirtLgAppr(nwld));
		} 
		
		for(String s : errorSet){
			error +=s;	
		}
		pqMap.put("error", error);
	return pqMap;
	}
	
	public static int parseTeus(String teusStr) {
	    if (teusStr == null || teusStr.trim().isEmpty()) {
	        return 0;
	    }
	    try {
	        return Integer.parseInt(teusStr.trim());
	    } catch (NumberFormatException e) {
	        return 0;
	    }
	}
	
//	private String purchaseQuoteConfirmationMail( LoadingSummaryDTOBean objLoadingSummaryDTOBean){
//		List<LoadingSummaryBean> filteredVoyage=whenFilteringLoadingSummaryList(objLoadingSummaryDTOBean.getListLoadingSummary());
//		String error="";
//		Set<String> voyageset=new HashSet<>();
//		Set<String> errorSet=new HashSet<>();
//		for(LoadingSummaryBean pickVoyage :filteredVoyage){
//			voyageset.add(pickVoyage.getVoyage());
//		}
//		if (voyageset.size() > 0 ) {
//			for (String voyage : voyageset) {
//				boolean isVoyage = objLoadingSummaryDAO.purcahseQuoteConfirmation(voyage);
//				if (isVoyage) {
//					List<LoadingSummaryBean> alFilteredResult = whenFilteringLoadingSummaryList(objLoadingSummaryDTOBean.getListLoadingSummary(), voyage);
//					for (LoadingSummaryBean objLoadingSummaryBean : alFilteredResult) {
//						boolean isPQavailble = objLoadingSummaryDAO.checkPurchaseQuotaionExist(objLoadingSummaryBean.getLoadingId(),
//								CommonExcelUtils.isEmpty(objLoadingSummaryBean.getShipment()) ? 1 : 0);
//						if (!isPQavailble) {
//							errorSet.add("Purchase Quote is not available for POL : " + objLoadingSummaryBean.getPol().substring(objLoadingSummaryBean.getPol().indexOf("-")+1) + " , POD :"+objLoadingSummaryBean.getPod().substring(objLoadingSummaryBean.getPod().indexOf("-")+1)+ "<br>");
//						}
//					}
//				}
//			}
//		}
//		for(String s : errorSet){
//			error +=s;	
//		}
//	return error;
//	}
	
	
	
	private void purchaseQuoteConfirmationMail(UserDetail userDetails, LoadingSummaryDTOBean objLoadingSummaryDTOBean,Set<String> svoyage) {
		boolean isVoyage=false;
		try{
			for(String voyage : svoyage) {
				isVoyage=objLoadingSummaryDAO.purcahseQuoteConfirmation(voyage);
			if(isVoyage){
				final Email emailq = new Email();
				String from = userDetails.getEmail();
				String emailids1=bunkerMailDetails;
				if (from == null || "".equals(from)) {
					from = "appsupport@marsaocean.com";
				}
				
				List<LoadingSummaryBean> alFilteredResult=whenFilteringLoadingSummaryList(objLoadingSummaryDTOBean.getListLoadingSummary(),voyage);
				if (emailids1 != null) {
					String[] to = getStringSplit(emailids1);
					emailq.setFromEmailAddress(from);
					emailq.setToEmailAddress(to);
					String cc[]=getStringSplit(ccMailAddrs);
					emailq.setCcEmailAddress(cc);
					StringBuffer sbq = new StringBuffer();
					sbq.append("<html><body>");
					sbq.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
							+ "The following loadings are  without  Purchase Quotations .</b></FONT></td></tr></TABLE><br> ");
					sbq.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' ><TR style='background-color: yellow;'><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VESSEL</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POD</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>SAILING DT.</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>MLO</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Shipment Terms</b></font></TD></tr>");

					
					boolean qflag=false;
					for(LoadingSummaryBean objLoadingSummaryBean :alFilteredResult){
							
							String vessel=objLoadingSummaryDAO.getVesselName(objLoadingSummaryBean.getVoyage());
							boolean isPQavailble = objLoadingSummaryDAO.checkPurchaseQuotaionExist(objLoadingSummaryBean.getLoadingId(), CommonExcelUtils.isEmpty(objLoadingSummaryBean.getShipment()) ? 1 : 0 );
							if(!isPQavailble){
								qflag=true;
								sbq.append("<tr>");
								sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + vessel
										+ "</font></TD>");
								sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objLoadingSummaryBean.getVoyage()
										+ "</font></TD>");
								sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objLoadingSummaryBean.getPol()
										+ "</font></TD>");
								sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objLoadingSummaryBean.getPod()
										+ "</font></TD>");
								sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objLoadingSummaryBean.getSailingDate()
										+ "</font></TD>");
								sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objLoadingSummaryBean.getMloName()
										+ "</font></TD>");
								sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + CommonExcelUtils.checkEmptyStringSToHypen(objLoadingSummaryBean.getShipment())
										+ "</font></TD>");
								sbq.append("</tr>");	
							}
							
					}

					sbq.append("</table>");
					sbq.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'>");
					sbq.append(" <br><br> "
							+ "<tr><td align='left'><FONT face=Verdana size=2>Thanks,</font> </td> </tr>"
							+ "<tr><td align='left'><FONT face=Verdana size=2>Team - Marsa Ocean</font> </td></tr></TABLE><br> ");

					sbq.append("</body></html>");
					emailq.setBodyHtml(sbq.toString());
					emailq.setSubject("FLS alert for Purchase Quote -" + voyage);

					try {
						if (qflag) {
							new Thread(new Runnable() {
								@Override
								public void run() {

									try {
										MailUtility.sendMail(emailq, "");
									} catch (Exception e) {

										e.printStackTrace();
									}

								}
							}).start();
						}
					} catch (Exception e) {
						e.printStackTrace();
					}

				}
			}
		}
		}catch (Exception e) {
			e.printStackTrace();
		}finally{
			System.out.println("isCharterHired ----------------"+isVoyage);
		}
	}
	
	private void bunkerConfirmationMail(UserDetail userDetails,String voyage,boolean bunker,boolean charter, String pol) {
		// TODO Auto-generated method stub
		final Email email = new Email();
		String emailids1=bunkerMailDetails;
		String from = userDetails.getEmail();
		if (from == null || "".equals(from)) {
			from = "appsupport@marsaocean.com";
		}
		if (emailids1 != null) {
			String[] to = getStringSplit(emailids1);
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			String ccMailAddrsNew = ccMailAddrs +"," + from;
			String cc[]=getStringSplit(ccMailAddrsNew);
			email.setCcEmailAddress(cc);
			StringBuffer sbq = new StringBuffer();
			
			sbq.append("<html><body >");
			sbq.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='left'><FONT face=Verdana size=2>Dear All,</font> </td> </tr><br>");
			if(bunker){
		    	sbq.append( " <tr><td align='left'><FONT face=Verdana size=2 color='Blue'> <b> Bunker Quantity is less than limit 5MT for the Voyage "+voyage+" / " + pol +"</b></FONT></td></tr>");	
			}

			if(charter){
		    	sbq.append( " <tr><td align='left'><FONT face=Verdana size=2 color='Blue'> <b> Charter Hire Amount  is Zero for the Voyage "+voyage+" / " + pol +" </b></FONT></td></tr>");	
			}
			
			sbq.append(" <br><br> "
					+ "<tr><td align='left'><FONT face=Verdana size=2>Thanks,</font> </td> </tr>"
					+ "<tr><td align='left'><FONT face=Verdana size=2>Team - Marsa Ocean</font> </td></tr></TABLE><br> ");
			
			sbq.append("</body></html>");
			email.setBodyHtml(sbq.toString());
			email.setSubject("Bunker/Charter Quantity : " + voyage + " / " + pol);
			
			try {
				
					new Thread(new Runnable() {
						@Override
						public void run() {

							try {
								MailUtility.sendMail(email, "");
							} catch (Exception e) {

								e.printStackTrace();
							}

						}
					}).start();

				
			} catch (Exception e) {
			}
		}
	}
	
	private void approveTranshipmentMail(LoadingSummaryDTOBean objLoadingSummaryDTOBean, List<LoadingSummaryBean> mailFrstTranshLeg,
			UserDetail userDetails) {

		final Email email = new Email();
		if (mailFrstTranshLeg.size() > 0) {
			objLoadingSummaryDTOBean.setVesselName(objLoadingSummaryDAO.getVesselName(objLoadingSummaryDTOBean.getVoyage()));
			Iterator<LoadingSummaryBean> itq = mailFrstTranshLeg.iterator();
			String emailids1=transhipmntSendmailDetails;
			String from = userDetails.getEmail();
			if (from == null || "".equals(from)) {
				from = "appsupport@marsaocean.com";
			}
			if (emailids1 != null) {
				String[] to = getStringSplit(emailids1);
				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);
				StringBuffer sbq = new StringBuffer();
				sbq.append("<html><body >");
				sbq.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='Blue'><b>" + "These are transhipment loadings approved by "
						+ userDetails.getUserId() + ".</b></FONT></td></tr></TABLE><br> ");

				sbq.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0'	cellspacing='0' width='100%'>	"
						+ "<TR style='background-color: green;'>	"
						+ "	<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>Vessel</b></font></TD> "
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>VOYAGE</b></font></TD> "
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana	size=2><b>POL</b></font></TD> "
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana	size=2><b>POD</b></font></TD> "
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana 	size=2><b>FPOD</b></font></TD> "
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana	size=2><b>SAILING DT.</b></font></TD>"
						+ "	<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>Customer</b></font></TD>"
						+ "	<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>Stack</b></font></TD>"
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>SLot</b></font></TD>"
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana	size=2><b>Sub Slot</b></font></TD>"
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana	size=2><b>M20</b></font></TD>"
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana	size=2><b>M40</b></font></TD>"
						+ "	<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>M45</b></font></TD>"
						+ "	<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>D20</b></font></TD>"
						+ "	<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>D40</b></font></TD>"
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>D45</b></font></TD>"
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana	size=2><b>R20</b></font></TD> "
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana	size=2><b>R40</b></font></TD> "
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>OOG20</b></font></TD> "
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>OOG40</b></font></TD> "
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>RI20</b></font></TD> "
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>RI40</b></font></TD> "
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>FLEXI-20</b></font></TD> "
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>FLEXI-40</b></font></TD> "
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>IMCO-20</b></font></TD> "
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>IMCO-40</b></font></TD> "
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>OOG SLOT LOSS</b></font></TD> "
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>TOT-20'S</b></font></TD> "
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>TOT-40'S</b></font></TD> "
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>TOT</b></font></TD> "
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>WEIGHT</b></font></TD> "
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>MH40</b></font></TD>"
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>DH40</b></font></TD>"
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>RH40</b></font></TD>"
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>DI20</b></font></TD>"
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>DI40</b></font></TD>"
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>DI45</b></font></TD>"
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>MI20</b></font></TD>"
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>MI40</b></font></TD>"
						
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>ODO20</b></font></TD>"
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>ODO40</b></font></TD>"
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>OOGI20</b></font></TD>"
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>OOGI40</b></font></TD>"
						
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>SPECIAL</b></font></TD>"
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>REMARKS</b></font></TD>"
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>EXVOYAGE</b></font></TD>"
						+ "<TD align='center' width='5%' height='22'><FONT face=Verdana size=2><b>SHIPMENT</b></font></TD></tr>");
				boolean qflag = false;

				while (itq.hasNext()) {
					LoadingSummaryBean lsq = itq.next();
					if (lsq.getDefaultcheckBoxId()) {
						qflag = true;
						sbq.append("<tr>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
								+ objLoadingSummaryDTOBean.getVesselName() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objLoadingSummaryDTOBean.getVoyage()
								+ "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getPol() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getPod() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getFpod() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getSailingDate() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getMloName() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getStack() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getSlotName() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getSubSlot() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getM20() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getM40() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getM45() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getD20() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getD40() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getD45() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getR20() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getR40() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getOOG20() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getOOG40() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getrI20() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getrI40() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getFlexi20() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getFlexi40() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getIm20() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getIm40() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getOogslotLoss() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getTotal20() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getTotal40() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getTotalTues() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getWeight() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getmH40() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getDH40() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getrH40() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getdI20() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getdI40() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getdI45() + "</font></TD>");
						
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getmI20() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getmI40() + "</font></TD>");
						
						
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getOdo20() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getOdo40() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getOogi20() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getOogi40() + "</font></TD>");
						
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getSpecial() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getREMARKS() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getExvoyage() + "</font></TD>");
						sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getShipment() + "</font></TD>");

						sbq.append("</tr>");
					}

				}
				sbq.append("</table></body></html>");
				email.setBodyHtml(sbq.toString());
				email.setSubject("FLS First Leg Transhipment Approved Loadings (NEW) for : " + objLoadingSummaryDTOBean.getVoyage());
				try {
					if (qflag) {

						new Thread(new Runnable() {
							@Override
							public void run() {

								try {
									MailUtility.sendMail(email, "");
								} catch (Exception e) {

									e.printStackTrace();
								}

							}
						}).start();

					}
				} catch (Exception e) {
				}

			}
		}

	}

	private void approveMail(LoadingSummaryDTOBean objLoadingSummaryDTOBean, UserDetail userDetails) {
		try {

			Iterator<LoadingSummaryBean> itq = objLoadingSummaryDTOBean.getListLoadingSummary().iterator();
			String from = userDetails.getEmail();

			final Email emailq = new Email();
			String emailids1="";
			
			String voyCompanyCode = objLoadingSummaryDAO.getVoyaageCompanyCode(objLoadingSummaryDTOBean.getVoyage());
			CommonUtilityBean bean  =  commonUtilityDAO.getVesselService(objLoadingSummaryDTOBean.getVoyage());
			String service =  bean.getSectorCode(); 
			
			 if("C0003".equalsIgnoreCase(voyCompanyCode)|| "C0028".equalsIgnoreCase(voyCompanyCode)){
				 if(service.equalsIgnoreCase("IWCS") || service.equalsIgnoreCase("CCG")){
					 emailids1 =pricingSendMailDetailsSingaporebasedonservice;
				 }else{
					 emailids1 =pricingSendMailDetailsSingapore;
				 }
				 
			 }else if("C0001".equalsIgnoreCase(voyCompanyCode)){
				 if(service.equalsIgnoreCase("IWCS") || service.equalsIgnoreCase("CCG")){
					 emailids1 =pricingSendMailDetailsDubaibasedonservice;
				 }else{
					 emailids1 =pricingSendMailDetailsDubai;
				 }
				 
			 }

			if (from == null || "".equals(from)) {
				from = "appsupport@marsaocean.com";
			}
			
			if(objLoadingSummaryDTOBean.getPol().matches("ADANI|IJNPT|INCCU|INPAVS|INPAV")){
				String[] cc = getStringSplit(ccindianPortsMailAddrs);
				emailq.setCcEmailAddress(cc);
			}
			if(objLoadingSummaryDTOBean.getPol().matches("INMAA")){
				String[] cc = getStringSplit(ccindianPortsMailAddrs1);
				emailq.setCcEmailAddress(cc);
			}
			
			//sureshchann add venkat mailId
			if(emailids1 != null){
				if(service.equalsIgnoreCase("CIX") || service.equalsIgnoreCase("CCG SERVICE")){
					 emailids1 =emailids1+","+venkatId;
				 }
			}else{
				if(service.equalsIgnoreCase("CIX") || service.equalsIgnoreCase("CCG SERVICE")){
					 emailids1 = venkatId;
				 }
			}
			System.out.println(emailids1);
			
			

			if (emailids1 != null) {
				emailids1 +=","+userDetails.getEmail();
				String[] to1 = getStringSplit(emailids1);
				// Without Quotation Loading Details
				emailq.setFromEmailAddress(from);
				emailq.setToEmailAddress(to1);
				StringBuffer sbq = new StringBuffer();
				sbq.append("<html><body>");
				sbq.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
						+ "The following loadings are approved without Quotations by " + userDetails.getUserId() + " at "
						+ CommonExcelUtils.getCurrentTimeStamp() + " .</b></FONT></td></tr></TABLE><br> ");
				sbq.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
						+ " <TR style='background-color: yellow;'>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VESSEL</b></font></TD>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></TD>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POD</b></font></TD>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>FPOD</b></font></TD>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>SAILING DT.</b></font></TD>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>MLO</b></font></TD></tr>");

				boolean qflag = false;
				
				while (itq.hasNext()) {

					LoadingSummaryBean objLoadingSummaryBean = itq.next();
					
						int flag = Integer.parseInt(objLoadingSummaryBean.getFlag());
						String billingTerms=CommonExcelUtils.checkEmptyString(objLoadingSummaryBean.getBillingTerms().toUpperCase());
						if((objLoadingSummaryBean.getDefaultcheckBoxId() && flag <= 1 && objLoadingSummaryBean.getSlotId().equals("BA1000"))){
							if (!billingTerms.matches("DF|SWAP|NOT TO BE INVOICED")) {
								
								String vessel=objLoadingSummaryDAO.getVesselName(objLoadingSummaryBean.getVoyage());
								
								boolean qexistflag = objLoadingSummaryDAO.checkQuotaionExist(objLoadingSummaryBean.getLoadingId());
								if(!qexistflag){
									qflag=true;
									sbq.append("<tr>");
									sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + vessel
											+ "</font></TD>");
									sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objLoadingSummaryBean.getVoyage()
											+ "</font></TD>");
									sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objLoadingSummaryBean.getPol()
											+ "</font></TD>");
									sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objLoadingSummaryBean.getPod()
											+ "</font></TD>");
									sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + CommonExcelUtils.checkEmptyString(objLoadingSummaryBean.getFpod())
											+ "</font></TD>");
									sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objLoadingSummaryBean.getSailingDate()
											+ "</font></TD>");
									sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objLoadingSummaryBean.getMloName()
											+ "</font></TD>");
									sbq.append("</tr>");	
								}
							
							}
						}
					}
				

				// Without Quotation Loadings
				sbq.append("</table></body></html>");
				emailq.setBodyHtml(sbq.toString());
				emailq.setSubject("Loading's are Approved without Quotation for Voyage :" + objLoadingSummaryDTOBean.getVoyage());

				try {
					if (qflag) {
						new Thread(new Runnable() {
							@Override
							public void run() {

								try {
									MailUtility.sendMail(emailq, "");
								} catch (Exception e) {

									e.printStackTrace();
								}

							}
						}).start();

					}
					
				} catch (Exception e) {
					e.printStackTrace();
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public LoadingSummaryResult deleteLoadingSummary(LoadingSummaryDTOBean objLoadingSummaryDTOBean) {
		LoadingSummaryResult objDelResult = new LoadingSummaryResult();
		String error = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			Iterator<LoadingSummaryBean> aliterator = objLoadingSummaryDTOBean.getListLoadingSummary().iterator();
			while (aliterator.hasNext()) {
				LoadingSummaryBean objmodifyLoadingSummaryBean = aliterator.next();
				if (objmodifyLoadingSummaryBean.getDefaultcheckBoxId()) {
					objDelResult = objLoadingSummaryDAO.deleteLoadingSummary(objmodifyLoadingSummaryBean.getLoadingId(),objmodifyLoadingSummaryBean.getBookDetailId(), userDetails.getUserId());

					if (!CommonExcelUtils.checkEmptyString(objDelResult.getError()).equals("")) {
						error += error.equals("") ? (objmodifyLoadingSummaryBean.getLoadingId() + "-" + objDelResult.getError()) : "</br>"
								+ (objmodifyLoadingSummaryBean.getLoadingId() + "-" + objDelResult.getError());
						objDelResult.setError("");
					}
					UserLog userLog = userlogDao.userLogForDelete(objmodifyLoadingSummaryBean, objmodifyLoadingSummaryBean.getLoadingId(),
							userDetails.getUserId());
					auditLogDao.auditLogForDelete(objmodifyLoadingSummaryBean, userLog, userDetails.getUserId());
				}
			}

			// Mail After Delete Loading Summary Details

			if (error.equals("")) {
				objDelResult.setSuccess(true);
				commonMail(objLoadingSummaryDTOBean, userDetails, "Deleted", "Deleted");
			} else {
				objDelResult.setSuccess(false);
				objDelResult.setErrors(error);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objDelResult;
	}

	@Override
	public LoadingSummaryResult unlockLoadingSummary(LoadingSummaryDTOBean objLoadingSummaryDTOBean) {
		LoadingSummaryResult objUnlockResult = new LoadingSummaryResult();
		String error = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			Iterator<LoadingSummaryBean> aliterator = objLoadingSummaryDTOBean.getListLoadingSummary().iterator();
			while (aliterator.hasNext()) {
				LoadingSummaryBean objmodifyLoadingSummaryBean = aliterator.next();
				if (objmodifyLoadingSummaryBean.getDefaultcheckBoxId()) {
					objUnlockResult = objLoadingSummaryDAO.unlockLoadingSummary(objmodifyLoadingSummaryBean.getLoadingId(),objmodifyLoadingSummaryBean.getBookDetailId(), userDetails.getUserId());
					if (!CommonExcelUtils.checkEmptyString(objUnlockResult.getError()).equals("")) {
						error += error.equals("") ? (objmodifyLoadingSummaryBean.getLoadingId() + "-" + objUnlockResult.getError()) : "</br>"
								+ (objmodifyLoadingSummaryBean.getLoadingId() + "-" + objUnlockResult.getError());
						objUnlockResult.setError("");
					}
				}
			}

			// Mail After Unlocked Loading Summary Details
			if (error.equals("")) {
				objUnlockResult.setSuccess(true);
				commonMail(objLoadingSummaryDTOBean, userDetails, "Unlocked", "Unlocked");
			} else {
				objUnlockResult.setSuccess(false);
				objUnlockResult.setErrors(error);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objUnlockResult;
	}

	/**
	 * Check Voyage Exists Or Not
	 * 
	 * @param voyage
	 * @return
	 */

	private boolean checkExistVoyage(String voyage) {
		boolean voyageClose = false;
		try {
			voyageClose = objLoadingSummaryDAO.checkexistvoyage(voyage);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return voyageClose;

	}

	/**
	 * Effective approver-dept set for a user, used by every approve filter and
	 * server-side guard in the new flow. Union of:
	 *   (a) departments registered in correction_advise_approver for this user,
	 *   (b) the user's employee_master.dept code (legacy fallback so users
	 *       already sitting in the right dept keep working without an explicit
	 *       mapping row).
	 * Empty set means the user can act on nothing.
	 */
	private Set<String> resolveEffectiveApproverDepts(String empId, String departmentName) {
		Set<String> effective = new HashSet<>();
		try {
			List<String> mapped = objLoadingSummaryDAO.getUserApproverDepts(empId);
			if (mapped != null) {
				for (String d : mapped) {
					if (d != null && !d.trim().isEmpty()) {
						effective.add(d.trim());
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		String masterDept = resolveUserDeptKey(departmentName);
		if (masterDept != null && !masterDept.isEmpty()) {
			effective.add(masterDept);
		}
		return effective;
	}

	/**
	 * Map a user's department label (from UserDetail.getDepartmentName()) to the
	 * department code stored on correction_advise.department. Used by per-row
	 * partial/final-approve guards so the user's dept can be compared against the
	 * row's dept. Falls back to empty for unknown labels (which fail the equality
	 * check and block the action).
	 */
	private String resolveUserDeptKey(String departmentName) {
		String name = CommonExcelUtils.checkEmptyString(departmentName).toLowerCase();
		if (name.equals(BookingConstants.OPERATION_LABEL.toLowerCase())) return BookingConstants.OPERATION_KEY;
		if (name.equals(BookingConstants.FINANCE_LABEL.toLowerCase())) return BookingConstants.FINANCE_KEY;
		if (name.equals(BookingConstants.PRCING_LABEL.toLowerCase())) return BookingConstants.PRCING_KEY;
		if (name.equals(BookingConstants.TRADE_LABEL.toLowerCase())) return BookingConstants.TRADE_KEY;
		// Legacy depts so old in-flight rows can still be acted on by their original approver.
		if (name.equals(BookingConstants.CSR_LABEL.toLowerCase())) return BookingConstants.CSR_KEY;
		if (name.equals(BookingConstants.TENDER_LABEL.toLowerCase())) return BookingConstants.TENDER_KEY;
		if (name.equals(BookingConstants.REDSEA_LABEL.toLowerCase())) return BookingConstants.REDSEA_KEY;
		if (name.equals(BookingConstants.S_M_LABEL.toLowerCase())) return BookingConstants.CSR_KEY;
		if (name.equals(BookingConstants.PRCING_CO_LABEL.toLowerCase())) return BookingConstants.PRCING_CO_KEY;
		if (name.equals(BookingConstants.SINGAPORE_TEAM_LABEL.toLowerCase())) return BookingConstants.SINGAPORE_TEAM;
		return "";
	}



	@Override
	public List getLoadingSummaryDetails(int limitCount, int offset, String formCode, String userId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return objLoadingSummaryDAO.getLoadingSummaryDetails(limitCount, offset, formCode, userId, userDetails.isAgent(),
				userDetails.getUserPortStr());
	}

	@Override
	public LoadingSummaryResultBean getViewAdminUnlockLoadingSummaryDetails(LoadingSummaryDTOBean viewobjloadingSummaryData) {
		LoadingSummaryResultBean objResultBean = new LoadingSummaryResultBean();
		List<LoadingSummaryBean> alLoadingSummaryBean = new ArrayList<>();
		LoadingSummaryResult objPassedParmeters = new LoadingSummaryResult();
		String sailingDate = "";
		int countDays = 0;
		boolean voyageClose = false;
		try {
			objPassedParmeters = getPassedParametersDtls(viewobjloadingSummaryData);

			voyageClose = checkExistVoyage(objPassedParmeters.getVoyage());

			if (!voyageClose) {
				alLoadingSummaryBean = objLoadingSummaryDAO.getViewAdminUnlockLoadingSummary(objPassedParmeters.getVoyage(),
						objPassedParmeters.getPol(), objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(),
						objPassedParmeters.getStack(),objPassedParmeters.getMloName());
				
				objResultBean.setAddLoadingSummary(alLoadingSummaryBean);
				sailingDate = objLoadingSummaryDAO.getShowSailingDate(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
						objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(),0);
				if (!sailingDate.equals("")) {
					countDays = objLoadingSummaryDAO.getCountDays(sailingDate);
				}
				objResultBean.setSailingDate(sailingDate);
				objResultBean.setCountDays(countDays);
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		if (voyageClose) {
			objResultBean.setErrors("voyageclose");
		} else {
			objResultBean.setSuccess(true);
		}

		return objResultBean;
	}

	@Override
	public LoadingSummaryResult draftModifyLoadingSummaryDetails(LoadingSummaryDTOBean objLoadingSummaryDTOBean) {
		LoadingSummaryResult objdraftLoadinResult=new LoadingSummaryResult();
		boolean isresult = false;
		String error="";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			List<LoadingSummaryBean> alFilteredResult=whenFilteringLoadingSummaryList(objLoadingSummaryDTOBean.getListLoadingSummary(),userDetails);
			
			if(alFilteredResult.size() > 0){
				for(LoadingSummaryBean objDraftLoadingSummaryBean : alFilteredResult){
					if(!CommonExcelUtils.checkEmptyString(objDraftLoadingSummaryBean.getSpecial()).equals("")){
						if (!StringUtils.isEmpty(objDraftLoadingSummaryBean.getSpecial())) {
							if (!EnumUtils.isValidEnum(BookingConstants.Special.class,
									BookingConstants.Special.getEnumByString(objDraftLoadingSummaryBean.getSpecial()))) {
								error += "Row : Special doesn't match  for " + objDraftLoadingSummaryBean.getMloName() + "<br>";
							}
						}
					}
					if(!CommonExcelUtils.checkEmptyString(objDraftLoadingSummaryBean.getShipment()).equals("")){
						if (!StringUtils.isEmpty(objDraftLoadingSummaryBean.getShipment())) {
							if (!EnumUtils.isValidEnum(BookingConstants.Shipment.class,
									BookingConstants.Shipment.getEnumByString(objDraftLoadingSummaryBean.getShipment()))) {
								error += "Row : Shipment doesn't match  for " + objDraftLoadingSummaryBean.getMloName() + "<br>";
							}
						}
					}
					
				}	
			}
			if(error.equals("")){
				for(LoadingSummaryBean objmodifyLoadingSummaryBean : alFilteredResult){
					isresult = objLoadingSummaryDAO.updateDraftLoadingList(objLoadingSummaryDTOBean, objmodifyLoadingSummaryBean,
							userDetails.getUserId());
				}
				if (isresult) {
					commonMail(objLoadingSummaryDTOBean, userDetails, "Admin Unlocked", "Admin Unlocked");
				}
				objdraftLoadinResult.setSuccess(true);
			}else{
				objdraftLoadinResult.setSuccess(false);
				objdraftLoadinResult.setErrors(error);
			}
			
			/*Iterator<LoadingSummaryBean> aliterator = objLoadingSummaryDTOBean.getListLoadingSummary().iterator();
			while (aliterator.hasNext()) {
				LoadingSummaryBean objmodifyLoadingSummaryBean = aliterator.next();
				if (objmodifyLoadingSummaryBean.getDefaultcheckBoxId()) {
					isresult = objLoadingSummaryDAO.updateDraftLoadingList(objLoadingSummaryDTOBean, objmodifyLoadingSummaryBean,
							userDetails.getUserId());
				}
			}*/
			// Mail After Unlocked Loading Summary Details
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objdraftLoadinResult;
	}

	@Override
	public LoadingSummaryResultBean getViewAdminUnlockApproveLoadingSummaryDetails(LoadingSummaryDTOBean viewobjloadingSummaryData) {
		LoadingSummaryResultBean objResultBean = new LoadingSummaryResultBean();
		LoadingSummaryResult objPassedParmeters = new LoadingSummaryResult();
		List<LoadingSummaryBean> alLoadingSummaryBean = new ArrayList<>();
		String sailingDate = "";
		int countDays = 0;
		boolean voyageClose = false;
		try {
			objPassedParmeters = getPassedParametersDtls(viewobjloadingSummaryData);
			voyageClose = checkExistVoyage(objPassedParmeters.getVoyage());

				if (!voyageClose) {
					alLoadingSummaryBean = objLoadingSummaryDAO.getViewAdminUnlockApproveLoadingSummary(objPassedParmeters.getVoyage(),
							objPassedParmeters.getPol(), objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(),
							objPassedParmeters.getStack(),objPassedParmeters.getMloName());
					objResultBean.setAddLoadingSummary(alLoadingSummaryBean);
					if(alLoadingSummaryBean.size() > 0){
						sailingDate = objLoadingSummaryDAO.getShowSailingDate(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
								objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(),1);
						if (!sailingDate.equals("")) {
							countDays = objLoadingSummaryDAO.getCountDays(sailingDate);
						}
						objResultBean.setSailingDate(sailingDate);
						objResultBean.setCountDays(countDays);
					}
					objResultBean.setSuccess(true);
				}
				
			
		} catch (Exception e) {
			e.printStackTrace();

		}

		if (voyageClose) {
			objResultBean.setErrors("voyageclose");
			objResultBean.setSuccess(false);
		} 
		return objResultBean;

	}

	@Override
	public LoadingSummaryResultBean getViewAdminUnlockOldDraft(String voyage, String vessel, String pol,String mloName) {
		LoadingSummaryResultBean objResultBean = new LoadingSummaryResultBean();
		List<LoadingSummaryBean> alLoadingSummaryBean = new ArrayList<>();
		String pod = "", slotAc = "", polName = "", podName = ""; 
		String polSequence = "0";
		boolean voyageClose = false;
		try {
			if (!pol.equals("")) {
				String pollist[] = getStringSplit1(pol);
				polSequence = pollist[0];
				polName = pollist[1];
			}

			if (!pod.equals("")) {
				String podlist[] = getStringSplit1(pod);
				podName = podlist[1];
			}

			voyageClose = checkExistVoyage(voyage);
			if (!voyageClose) {
				alLoadingSummaryBean = objLoadingSummaryDAO.getViewAdminUnlockOldDraft(voyage, polName, polSequence, podName, slotAc,mloName);
				objResultBean.setAddLoadingSummary(alLoadingSummaryBean);
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		return objResultBean;
	}

	@Override
	public LoadingSummaryResult adminConfirmModifyLoadingSummary(LoadingSummaryDTOBean objLoadingSummaryDTOBean) {
		LoadingSummaryResult objResult =new LoadingSummaryResult();
		boolean isresult = false;
		String error="";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			List<LoadingSummaryBean> alFilteredResult=whenFilteringLoadingSummaryList(objLoadingSummaryDTOBean.getListLoadingSummary(),userDetails);
			
			if(alFilteredResult.size() > 0){
				for(LoadingSummaryBean objmodifyLoadingSummaryBean : alFilteredResult){
					if(!CommonExcelUtils.checkEmptyString(objmodifyLoadingSummaryBean.getSpecial()).equals("")){
						if (!StringUtils.isEmpty(objmodifyLoadingSummaryBean.getSpecial())) {
							if (!EnumUtils.isValidEnum(BookingConstants.Special.class,
									BookingConstants.Special.getEnumByString(objmodifyLoadingSummaryBean.getSpecial()))) {
								error += "Row : Special doesn't match  for " + objmodifyLoadingSummaryBean.getMloName() + "<br>";
							}
						}
					}
					if(!CommonExcelUtils.checkEmptyString(objmodifyLoadingSummaryBean.getShipment()).equals("")){
						if (!StringUtils.isEmpty(objmodifyLoadingSummaryBean.getShipment())) {
							if (!EnumUtils.isValidEnum(BookingConstants.Shipment.class,
									BookingConstants.Shipment.getEnumByString(objmodifyLoadingSummaryBean.getShipment()))) {
								error += "Row : Shipment doesn't match  for " + objmodifyLoadingSummaryBean.getMloName() + "<br>";
							}
						}
					}
					
				}
				
				if(error.isEmpty()) {
					/// check t/s thc availability only when no error///
					error = checkTsTHCRateAvailablity(alFilteredResult, objLoadingSummaryDTOBean.getVoyage());
				}
			}
			if (error.equals("")) {
				String pollist[] = getStringSplit1(objLoadingSummaryDTOBean.getPol());
				if (alFilteredResult.size() > 0) {
					for (LoadingSummaryBean objmodifyLoadingSummaryBean : alFilteredResult) {
						if (!objLoadingSummaryDTOBean.getPol().equals("")) {
							objmodifyLoadingSummaryBean.setPol(pollist[1]);
							objmodifyLoadingSummaryBean.setPortSequence(pollist[0]);
						}
						objmodifyLoadingSummaryBean.setSailingDate(objLoadingSummaryDTOBean.getSailingDate());
						isresult = objLoadingSummaryDAO.adminConfirmmodifyLoadingSummary(objLoadingSummaryDTOBean, objmodifyLoadingSummaryBean,
								userDetails.getUserId());
					}
				}
				objLoadingSummaryDAO.sailingDateExist(objLoadingSummaryDTOBean);
				if (isresult) {
					commonMail(objLoadingSummaryDTOBean, userDetails, "Admin Unlocked Approved", "Admin Unlocked Approved");
				}
				objResult.setSuccess(isresult);
			}else{
				objResult.setSuccess(false);
				objResult.setErrors(error);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResult;
	}
	
	
	/**
	 * view Correction Advice && Correction Approve Details
	 */
	@Override
	public LoadingSummaryResultBean getViewCorrectionAdviceandApproveDetails(LoadingSummaryDTOBean viewobjloadingSummaryData) {
		LoadingSummaryResultBean objCorrectionAdviceResultBean = new LoadingSummaryResultBean();
		LoadingSummaryResult objPassedParmeters = new LoadingSummaryResult();
		List<LoadingSummaryCorrectionBean> alLoadSumyCoreBean = null;
		boolean voyageclose = false;String dept="";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			objPassedParmeters = getPassedParametersDtls(viewobjloadingSummaryData);
			if (viewobjloadingSummaryData.getMethodName().equalsIgnoreCase("CorrectionAdvice")) {
				alLoadSumyCoreBean = new ArrayList<>();
				voyageclose = checkExistVoyage(objPassedParmeters.getVoyage());
				if (!voyageclose) {
					String service = objbookingRequestDAO.getserviceBasedLocation(viewobjloadingSummaryData.getVoyage());
					alLoadSumyCoreBean = objLoadingSummaryDAO.getViewCorrectionAdviceDetailsNew(objPassedParmeters);
					objCorrectionAdviceResultBean.setAlLoadingSummaryCorrectionBeansBean(alLoadSumyCoreBean);
					String sailingDate = objLoadingSummaryDAO.getShowSailingDate(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
							objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(),0);
					objCorrectionAdviceResultBean.setVesselName(objLoadingSummaryDAO.getVesselName(viewobjloadingSummaryData.getVoyage()));
					objCorrectionAdviceResultBean.setSailingDate(sailingDate);
					objCorrectionAdviceResultBean.setCompanyCode(service);
				}
			} else if (viewobjloadingSummaryData.getMethodName().equalsIgnoreCase("CorrectionApprove")) {
				/*
				 * Effective-depts gating:
				 *   - The list returns rows the user can act on, filtered by the union of
				 *     correction_advise_approver depts + employee_master.dept.
				 *   - Per-row capability (Approve vs Final Approve) is computed on the
				 *     front end from each row's status + correctionInv. Whole-result flags
				 *     are kept for backward compatibility but no longer drive button gating.
				 *   - service='C0003' keeps the legacy "see everything" override (null set).
				 */
				String service = objbookingRequestDAO.getserviceBasedLocation(viewobjloadingSummaryData.getVoyage());
				alLoadSumyCoreBean = new ArrayList<>();
				Set<String> effectiveDepts;
				if (service.equals("C0003")) {
					effectiveDepts = null; // null sentinel -> no department restriction
				} else {
					effectiveDepts = resolveEffectiveApproverDepts(userDetails.getUserId(), userDetails.getDepartmentName());
				}
				// Whole-result flags retained for legacy templates; per-row JS supersedes them.
				objCorrectionAdviceResultBean.setPartialApprove(true);
				objCorrectionAdviceResultBean.setFinalApprpve(true);
				alLoadSumyCoreBean=objLoadingSummaryDAO.getViewCorrectionApproveDetailsLatest(objPassedParmeters, effectiveDepts);
				objCorrectionAdviceResultBean.setAlLoadingSummaryCorrectionBeansBean(alLoadSumyCoreBean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (voyageclose) {
			objCorrectionAdviceResultBean.setErrors("voyageclose");
		} else {
			objCorrectionAdviceResultBean.setSuccess(true);
		}

		return objCorrectionAdviceResultBean;
	}

	@Override
	@Transactional
	public LoadingSummaryResult insertCorrectionAdviceDetails(LoadingSummaryDTOBean objLoadingSummaryDTOBean) {
		LoadingSummaryResult objCorreResultt = new LoadingSummaryResult();
		HashMap<String, String> mailMap = new HashMap<>();
		String error = "";
		Boolean shiftBookingDone = false;
		List<String> crIds = new ArrayList<>();
		try {
//			shiftBookingDone = objLoadingSummaryDAO.checkShiftBooking(objLoadingSummaryDTOBean);
			/////removing port sequence checking 19.6.2019///////
			if(true){
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			error=checkValidation(objLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean(),objLoadingSummaryDTOBean.getVoyage(),0);
			error+=checkDptValidation(objLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean(),objLoadingSummaryDTOBean.getVoyage());
			if(error.equals("")){
			Iterator<LoadingSummaryCorrectionBean> aliterator = objLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean().iterator();
			while (aliterator.hasNext()) {
				LoadingSummaryCorrectionBean objCorrectionApprovBean = aliterator.next();
				if (objCorrectionApprovBean.isDefaultcheckBoxId() && objCorrectionApprovBean.getReference().equals("B")) {
					objCorrectionApprovBean.setVoyage(objLoadingSummaryDTOBean.getVoyage());
					objCorrectionApprovBean.setVessel(objLoadingSummaryDTOBean.getVessel());
					String pollist[] = getStringSplit1(objCorrectionApprovBean.getPol());
					objCorrectionApprovBean.setPortSequence(pollist[0]);
					objCorrectionApprovBean.setPol(pollist[1]);
					
					String podlist[] = getStringSplit1(objCorrectionApprovBean.getPod());
					objCorrectionApprovBean.setPodSequence(podlist[0]);
					objCorrectionApprovBean.setPod(podlist[1]);

					
					objCorrectionApprovBean.setSailingDate(objLoadingSummaryDTOBean.getSailingDate());
					
//					if(!objLoadingSummaryDTOBean.getPol().contains("JEA") && objLoadingSummaryDTOBean.getCompanyCode().equalsIgnoreCase("C0001")){
//						objCorrectionApprovBean.setDepartment("DP002");
//					}
					objCorreResultt = objLoadingSummaryDAO.insertCorrectionAdviceNew(objCorrectionApprovBean,userDetails.getUserId());
					if (!CommonExcelUtils.checkEmptyString(objCorreResultt.getError()).equals("")) {
						error += error.equals("") ? (objCorrectionApprovBean.getLoadingId() + "-" + objCorreResultt.getError()) : "</br>"
								+ (objCorrectionApprovBean.getLoadingId() + "-" + objCorreResultt.getError());
						objCorreResultt.setError("");
					} else if (!CommonExcelUtils.checkEmptyString(objCorreResultt.getCode()).equals("")) {
						mailMap.put(objCorrectionApprovBean.getLoadingId(), objCorreResultt.getCode());
					}
					objCorrectionApprovBean.setPol(pollist[0]+"-"+pollist[1]);
					objCorrectionApprovBean.setPod(podlist[0]+"-"+podlist[1]);
					crIds.add(objCorrectionApprovBean.getLoadingId() + "-" + objCorreResultt.getCode());
					objCorreResultt.setCorrectionIds(crIds);
				}
			}

			// Mail After Modify Loading Summary Details
			if (error.equals("")) {
				objCorreResultt.setSuccess(true);
				reqcorrectionMail(objLoadingSummaryDTOBean, userDetails, mailMap,objLoadingSummaryDTOBean.getVoyage(),objLoadingSummaryDTOBean.getSailingDate());
				deptWiseCorrectionReqMail(mailMap,userDetails,objLoadingSummaryDTOBean.getVoyage());
			} else {
				objCorreResultt.setSuccess(false);
				objCorreResultt.setErrors(error);
			}
			}else{
				objCorreResultt.setSuccess(false);
				objCorreResultt.setErrors(error);
			}
		}else{
			objCorreResultt.setSuccess(false);
			objCorreResultt.setErrors("Port sequences mismatch!");
		}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCorreResultt;
	}
	
	
	private void reqcorrectionMail(LoadingSummaryDTOBean objLoadingSummaryDTOBean, UserDetail userDetails, HashMap<String, String> mailMap, String voyage, String sailngDate) {

		HashMap<String,String> mapMlo=new HashMap<>();
		HashMap<String,String> mapSlot=new HashMap<>();
		HashMap<String,String> mapSubSLot=new HashMap<>();
		HashMap<String,String> mapDept=new HashMap<>();
		mapDept.put("DP002", "OPERATION");
		mapDept.put("DP003", "CUSTOMER SERVICE");
		mapDept.put("DP011", "FINANCE");
		mapDept.put("DP013", "PRICING");
		mapDept.put("DP015", "TRADE");
		mapDept.put("DP022", "TENDER");
		mapDept.put("DP023", "RED SEA");
		mapDept.put("DP024", "PRICING C/O SALES");
		mapDept.put("DP025", "SINGAPORE TEAM");
		for(SelectivityBean itrMapMlo:objLoadingSummaryDAO.getmlo()){
			mapMlo.put(itrMapMlo.getId(),itrMapMlo.getText());
		}
		for(SelectivityBean itrMapSlot:objLoadingSummaryDAO.getSlotList()){
			mapSlot.put(itrMapSlot.getId(),itrMapSlot.getText());
		}
		for(SelectivityBean itrMapSubSlot:objLoadingSummaryDAO.getSubSlotList()){
			mapSubSLot.put(itrMapSubSlot.getId(),itrMapSubSlot.getText());
		}
		
		
		final Email email = new Email();
		String from = "appsupport@marsaocean.com";
		String emailids1 = null;
		String service = objbookingRequestDAO.getserviceBasedLocation(voyage);
		if (service.equals("C0003")) {
			if(!CommonExcelUtils.checkEmptyString(userDetails.getEmail()).equals("")){
				emailids1 = userDetails.getEmail();	
			}else{
				emailids1 = correctionAdviceMailDetails;
			}
		} else {
			if(!CommonExcelUtils.checkEmptyString(userDetails.getEmail()).equals("")){
				emailids1 = correctionAdviceMailDetails +","+ userDetails.getEmail();	
			}else{
				emailids1 = correctionAdviceMailDetails ;
			}
		}
		boolean isCcgService=objLoadingSummaryDAO.getSectorId(voyage);
		if(isCcgService){
		//	emailids1 = emailids1 +","+caagentMailAddressCCGService; 
		}
		
		String[] to = getStringSplit(emailids1);
		email.setFromEmailAddress(from);
		email.setToEmailAddress(to);
		email.setCcEmailAddress(getStringSplit(commonMail));
		StringBuffer sbq = new StringBuffer();
		sbq.append("<html><body >");
		sbq.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
				+ "<tr><td align='center' ><FONT face=Verdana size=2 color='Blue'><b>" + "The Correction Requested by " + userDetails.getUserId() + "-" + userDetails.getUsername()
				+ " for the following Loading's  ,</b></FONT></td></tr></TABLE><br> ");

		sbq.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0'	cellspacing='0' width='100%'>	"
				+ "<TR style='background-color: rgb(66, 165, 245);'>	"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>Correction Request No.</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>LOADING ID</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>BL No</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>INVOICE NO.</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>PHC INVOICE NO.</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>VOYAGE</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>POL</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>POD</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>FPOD</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>SAILING DT.</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Customer</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Stack</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Slot</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Sub Slot</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>M20</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>M40</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>M45</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>D20</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>D40</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>D45</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>R20</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>R40</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>OOG20</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>OOG40</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>RI20</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>RI40</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>FLEXI-20</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>FLEXI-40</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>IMCO-20</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>IMCO-40</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>OOG SL</b></font></TD> "
				/*+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>TOT</b></font></TD> "*/
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>WGT</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>MH40</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>DH40</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>RH40</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>DI20</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>DI40</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>DI45</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>MI20</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>MI40</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>ODO20</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>ODO40</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>OOGI20</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>OOGI40</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>REMARKS</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>SHIPMENT</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Billing Terms</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Reason</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Department</b></font></TD> "
				+ "</tr>");
		
		boolean qflag = false;

		for (int i = 0; i < objLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean().size(); i++) {
			LoadingSummaryCorrectionBean lsq = objLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean().get(i);
			if (lsq.isDefaultcheckBoxId()) {
				qflag = true;
				String val=lsq.getReference().equals("B") ? mailMap.get(lsq.getLoadingId()) : "-";
				String style=lsq.getReference().equals("B") ? "style='background-color: lightgray;'"  : "style='background-color: #ff9999;'";
				sbq.append("<tr "+style+">");   
			    
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + val   + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getLoadingId() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getBlNo() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" +  CommonExcelUtils.checkEmptyStringSToHypen(lsq.getCorrectionInv()) + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" +  CommonExcelUtils.checkEmptyStringSToHypen(lsq.getPhcInvoiceNo()) + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objLoadingSummaryDTOBean.getVoyage()+ "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getPol() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getPod() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getFpod() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + sailngDate + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + mapMlo.get(lsq.getMlo()) + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getStack() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + mapSlot.get(lsq.getSlotId()) + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + mapSubSLot.get(lsq.getSubSlotId())+ "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getM20() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getM40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getM45() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getD20() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getD40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getD45() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getR20() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getR40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getOOG20() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getOOG40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getrI20() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getrI40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getFlexi20() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getFlexi40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getIm20() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getIm40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getOogslotLoss() + "</font></TD>");
				//sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + 0 + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getWeight() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getmH40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getDH40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getrH40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getdI20() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getdI40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getdI45() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getmI20() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getmI40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getOdo20() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getOdo40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getOogi20() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getOogi40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + CommonExcelUtils.checkEmptyStringSToHypen(lsq.getCorrectionremarks()) + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getShipment() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getBillingTerms() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + CommonExcelUtils.checkEmptyStringSToHypen(lsq.getCorrectionReason()) + "</font></TD>");
				String Dept =lsq.getReference().equals("B") ? "-" : CommonExcelUtils.checkEmptyStringSToHypen(mapDept.get(lsq.getDepartment())) ;
				Dept= service.equals("C0003") ? "-" : Dept;
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+Dept+"</font></TD>");
				sbq.append("</tr>");
				for(int subRow=0;subRow<lsq.getSubCorrectionReqList().size();subRow++){
					LoadingSummaryCorrectionBean lsq1=lsq.getSubCorrectionReqList().get(subRow);
					sbq.append("<tr style='background-color: lightgray;'");   
				    
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + val   + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>-</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>-</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2></font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2></font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objLoadingSummaryDTOBean.getVoyage()+ "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getPol() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getPod() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getFpod() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + sailngDate + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + mapMlo.get(lsq1.getMlo()) + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getStack() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + mapSlot.get(lsq1.getSlotId()) + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + mapSubSLot.get(lsq1.getSubSlotId())+ "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getM20() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getM40() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getM45() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getD20() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getD40() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getD45() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getR20() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getR40() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getOOG20() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getOOG40() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getrI20() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getrI40() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getFlexi20() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getFlexi40() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getIm20() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getIm40() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getOogslotLoss() + "</font></TD>");
					//sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + 0 + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getWeight() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getmH40() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getDH40() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getrH40() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getdI20() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getdI40() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getdI45() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getmI20() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getmI40() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getOdo20() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getOdo40() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getOogi20() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getOogi40() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + CommonExcelUtils.checkEmptyStringSToHypen(lsq1.getCorrectionremarks()) + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getShipment() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getBillingTerms() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + CommonExcelUtils.checkEmptyStringSToHypen(lsq1.getCorrectionReason()) + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>-</font></TD>");
					sbq.append("</tr>");
				}
			}

		}
		sbq.append("</table></body></html>");
		email.setBodyHtml(sbq.toString());
		email.setSubject("Correction Requested for the Vessel-" + objLoadingSummaryDTOBean.getVessel() + ", Voyage - " + objLoadingSummaryDTOBean.getVoyage() + ", Pol - "
				+ objLoadingSummaryDTOBean.getPol());
		try {
			if (qflag) {
				System.out.println("CA Request time ==============>"+CommonExcelUtils.getCurrentTimeStamp());
				System.out.println(email.getSubject().toString());
				new Thread(new Runnable() {
					@Override
					public void run() {

						try {
							MailUtility.sendMail(email, "");
						} catch (Exception e) {

							e.printStackTrace();
						}

					}
				}).start();

			}
		} catch (Exception e) {
		}

	}
	private void deptWiseCorrectionReqMail(final HashMap<String, String> mailMap,final UserDetail userDetails,final String voyage) throws InterruptedException {
		String service = objbookingRequestDAO.getserviceBasedLocation(voyage);
		if (!service.equals("C0003")) 
		new Thread(new Runnable() {
			 @Override
			public void run() {
          	try {
          		String correctionId="";
        		Collection<String> itrCidLs=mailMap.values();
        		for(String correctiditr : itrCidLs){
        			correctionId += correctionId.equals("") ? "'"+correctiditr+"'" : "," +"'"+correctiditr+"'";
        		}
        		System.out.println(correctionId);
        			List<LoadingSummaryCorrectionBean> alOpDept = objLoadingSummaryDAO.getDepartwiseCAReqdetails(correctionId, "DP002");
        			System.out.println(alOpDept.size());
        			if(alOpDept.size() > 0){
        			SendmailDepartmentWise(alOpDept,opsMailId,userDetails.getUserId(),userDetails.getUsername(),voyage);
        			}
        			// Finance (DP011) - new branch for the post-invoicing L1 flow.
        			List<LoadingSummaryCorrectionBean> alFinanceDept = objLoadingSummaryDAO.getDepartwiseCAReqdetails(correctionId, "DP011");
        			System.out.println(alFinanceDept.size());
        			if(alFinanceDept.size() > 0){
        				SendmailDepartmentWise(alFinanceDept,financeMailId,userDetails.getUserId(),userDetails.getUsername(),voyage);
        			}
        			List<LoadingSummaryCorrectionBean> alCsrDept = objLoadingSummaryDAO.getDepartwiseCAReqdetails(correctionId, "DP003");
        			System.out.println(alCsrDept.size());
        			if(alCsrDept.size() > 0){
        				SendmailDepartmentWise(alCsrDept,csrMailId,userDetails.getUserId(),userDetails.getUsername(),voyage);
        			}
        			List<LoadingSummaryCorrectionBean> alPrDept  = objLoadingSummaryDAO.getDepartwiseCAReqdetails(correctionId, "DP013");
        			System.out.println(alPrDept.size());
        			if(alPrDept.size() > 0){
        				SendmailDepartmentWise(alPrDept,pricingMailId,userDetails.getUserId(),userDetails.getUsername(),voyage);
        			}
        			List<LoadingSummaryCorrectionBean> alTrDept  = objLoadingSummaryDAO.getDepartwiseCAReqdetails(correctionId, "DP015");
        			System.out.println(alTrDept.size());
        			if(alTrDept.size() > 0){
        				SendmailDepartmentWise(alTrDept,tradeMailId,userDetails.getUserId(),userDetails.getUsername(),voyage);
        			}
        			List<LoadingSummaryCorrectionBean> alTenderDept  = objLoadingSummaryDAO.getDepartwiseCAReqdetails(correctionId, "DP022");
        			System.out.println(alTenderDept.size());
        			if(alTenderDept.size() > 0){
        				SendmailDepartmentWise(alTrDept,tenderMailId,userDetails.getUserId(),userDetails.getUsername(),voyage);
        			}
        			List<LoadingSummaryCorrectionBean> alRedSeaDept  = objLoadingSummaryDAO.getDepartwiseCAReqdetails(correctionId, "DP023");
        			System.out.println(alRedSeaDept.size());
        			if(alRedSeaDept.size() > 0){
        				SendmailDepartmentWise(alTrDept,redSeaMailId,userDetails.getUserId(),userDetails.getUsername(),voyage);
        			}
        			List<LoadingSummaryCorrectionBean> alPrCOSalesDept  = objLoadingSummaryDAO.getDepartwiseCAReqdetails(correctionId, "DP024");
        			System.out.println(alPrCOSalesDept.size());
        			if(alPrCOSalesDept.size() > 0){
        				SendmailDepartmentWise(alPrCOSalesDept,pricingCOMailId,userDetails.getUserId(),userDetails.getUsername(),voyage);
        			}
        			List<LoadingSummaryCorrectionBean> alSingaporeteamDept  = objLoadingSummaryDAO.getDepartwiseCAReqdetails(correctionId, "DP025");
        			System.out.println(alSingaporeteamDept.size());
        			if(alSingaporeteamDept.size() > 0){
        				SendmailDepartmentWise(alSingaporeteamDept,SingaporeTeamCOMailId,userDetails.getUserId(),userDetails.getUsername(),voyage);
        			}
          	}catch(Exception e){
					e.printStackTrace();
				}
       		
           }
      }).start();
		
	}
	
	public void SendmailDepartmentWise(List<LoadingSummaryCorrectionBean> alDeptwise, String toEmail,String userId,String UserName,String voyage){
		HashMap<String,String> mapDept=new HashMap<>();
		mapDept.put("DP002", "OPERATION");
		mapDept.put("DP003", "CUSTOMER SERVICE");
		mapDept.put("DP011", "FINANCE");
		mapDept.put("DP013", "PRICING");
		mapDept.put("DP015", "TRADE");
		mapDept.put("DP022", "TENDER");
		mapDept.put("DP023", "RED SEA");
		mapDept.put("DP024", "PRICING C/O SALES");
		mapDept.put("DP025", "SINGAPORE TEAM");
		final Email email = new Email();
		String from = "appsupport@marsaocean.com";
		String[] to = getStringSplit(toEmail);
		email.setFromEmailAddress(from);
		email.setToEmailAddress(to);
		email.setCcEmailAddress(getStringSplit(commonMail));
		StringBuffer sbq = new StringBuffer();
		sbq.append("<html><body >");
		sbq.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
				+ "<tr><td align='center' ><FONT face=Verdana size=2 color='Blue'><b>" + "The Correction Requested by " + userId + "-" + UserName
				+ " for the following Loading's  ,</b></FONT></td></tr></TABLE><br> ");

		sbq.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0'	cellspacing='0' width='100%'>	"
				+ "<TR style='background-color: rgb(66, 165, 245);'>	"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>Correction Request No.</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>LOADING ID</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>BL No</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>INVOICE NO.</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>PHC INVOICE NO.</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>VOYAGE</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>POL</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>POD</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>FPOD</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>SAILING DT.</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Customer</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Stack</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Slot</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Sub Slot</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>M20</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>M40</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>M45</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>D20</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>D40</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>D45</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>R20</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>R40</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>OOG20</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>OOG40</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>RI20</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>RI40</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>FLEXI-20</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>FLEXI-40</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>IMCO-20</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>IMCO-40</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>OOG SL</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>WGT</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>MH40</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>DH40</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>RH40</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>DI20</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>DI40</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>DI45</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>MI20</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>MI40</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>ODO20</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>ODO40</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>OOGI20</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>OOGI40</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>REMARKS</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>SHIPMENT</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Billing Terms</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Reason</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Department</b></font></TD> "
				+ "</tr>");
		
		boolean qflag = false;

		for (int i = 0; i < alDeptwise.size(); i++) {
			LoadingSummaryCorrectionBean lsq = alDeptwise.get(i);
				qflag = true;
				String style=lsq.getReference().equals("C") ? "style='background-color: lightgray;'"  : "style='background-color: #ff9999;'";
				sbq.append("<tr "+style+">");   
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getCorrectionId()   + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getLoadingId() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getBlNo() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" +  CommonExcelUtils.checkEmptyStringSToHypen(lsq.getCorrectionInv()) + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" +  CommonExcelUtils.checkEmptyStringSToHypen(lsq.getPhcInvoiceNo()) + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getVoyage()+ "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getPol() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getPod() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getFpod() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getSailingDate() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getMloName() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getStack() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getSlotName() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getSubSlot()+ "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getM20() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getM40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getM45() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getD20() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getD40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getD45() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getR20() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getR40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getOOG20() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getOOG40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getrI20() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getrI40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getFlexi20() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getFlexi40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getIm20() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getIm40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getOogslotLoss() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getWeight() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getmH40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getDH40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getrH40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getdI20() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getdI40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getdI45() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getmI20() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getmI40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getOdo20() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getOdo40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getOogi20() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getOogi40() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + CommonExcelUtils.checkEmptyStringSToHypen(lsq.getCorrectionremarks()) + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getShipment() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getBillingTerms() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + CommonExcelUtils.checkEmptyStringSToHypen(lsq.getCorrectionReason()) + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"+CommonExcelUtils.checkEmptyStringSToHypen(mapDept.get(lsq.getDepartment()))+"</font></TD>");
				sbq.append("</tr>");
			}
		sbq.append("</table></body></html>");
		email.setBodyHtml(sbq.toString());
		email.setSubject("Correction Requested for the Voyage - " + voyage);
		try {
			if (qflag) {

				new Thread(new Runnable() {
					@Override
					public void run() {

						try {
							MailUtility.sendMail(email, "");
						} catch (Exception e) {

							e.printStackTrace();
						}

					}
				}).start();

			}
		} catch (Exception e) {
		}

	}
	@Override
	@Transactional
	public synchronized LoadingSummaryResult addCorrectionApproveDetails(LoadingSummaryDTOBean objLoadingSummaryDTOBean) {
		boolean isDone=false;
		LoadingSummaryResult objaddCorreResultt = new LoadingSummaryResult();
		String error = "";
		try {
			Map purchasequoteMP = new HashMap<>();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			purchasequoteMP = purchaseQuoteConfirmationMail1New(objLoadingSummaryDTOBean,1,userDetails);
			error = purchasequoteMP.get("error").toString();
			error +=checkValidation(objLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean(),objLoadingSummaryDTOBean.getVoyage(),1);
			// Resolve effective approver-depts once for per-row Final-Approve guards.
			// Final Approve is allowed when:
			//   - service='C0003' (legacy open service), OR
			//   - row.status='W' & no invoice & row.department ∈ effectiveDepts (single-level pre-invoicing), OR
			//   - row.status='PA' & row.department ∈ effectiveDepts (L2 post-invoicing).
			Set<String> effectiveDepts = resolveEffectiveApproverDepts(userDetails.getUserId(), userDetails.getDepartmentName());
			String service = objbookingRequestDAO.getserviceBasedLocation(objLoadingSummaryDTOBean.getVoyage());
			boolean isLegacyOpenService = "C0003".equals(service);
			if(error.equals("")){
			Iterator<LoadingSummaryCorrectionBean> aliterator = objLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean().iterator();
			boolean caStatus = true;
			while (aliterator.hasNext()) {
				LoadingSummaryCorrectionBean objmodifyLoadingSummaryBean = aliterator.next();
					if (objmodifyLoadingSummaryBean.isDefaultcheckBoxId()) {
						// Per-row Final-Approve guard.
						if (!isLegacyOpenService) {
							String rowDept = CommonExcelUtils.checkEmptyString(objmodifyLoadingSummaryBean.getDepartment());
							String rowStatus = CommonExcelUtils.checkEmptyString(objmodifyLoadingSummaryBean.getStatus());
							boolean rowHasInvoice = !CommonExcelUtils.checkEmptyString(objmodifyLoadingSummaryBean.getCorrectionInv()).equals("");
							boolean allowed = false;
							if ("PA".equals(rowStatus) && !rowDept.equals("") && effectiveDepts.contains(rowDept)) {
								allowed = true; // L2 final approve
							} else if ("W".equals(rowStatus) && !rowHasInvoice && !rowDept.equals("") && effectiveDepts.contains(rowDept)) {
								allowed = true; // single-level final approve (pre-invoicing)
							}
							if (!allowed) {
								error += objmodifyLoadingSummaryBean.getLoadingId() + " - You are not authorised to Final Approve this row. ";
								continue;
							}
						}
						if(objmodifyLoadingSummaryBean.getReference().equals("L")){
							System.out.println("Checking CA Status ServiceImple Start - 2897");
							caStatus = objLoadingSummaryDAO.checkCAStatus(objmodifyLoadingSummaryBean.getCorrectionId());
							System.out.println("Checking CA Status ServiceImple Close - 2899");
						}
						if(!caStatus){
							////caStatus to be false ///
							if(objmodifyLoadingSummaryBean.getReference().equals("L")){
								System.out.println("Update Loading CA ServiceImple Start - 2904");
								isDone=objLoadingSummaryDAO.updateCorrectionApprove(objmodifyLoadingSummaryBean, userDetails.getUserId());
								error+= isDone ? "" : objmodifyLoadingSummaryBean.getLoadingId() +"Exception Error!";
								System.out.println("Update Loading CA ServiceImple Close - 2907");		
							}else{
								System.out.println("Add Loading CA ServiceImple Start - 2909");
								isDone=objLoadingSummaryDAO.addLoadingSummaryByCorrectionApprove(objmodifyLoadingSummaryBean, userDetails.getUserId());
								error+= isDone ? "" : objmodifyLoadingSummaryBean.getLoadingId() +"Exception Error!";
								System.out.println("Add Loading CA ServiceImple Close - 2912");		
							}
							/////resetting CA status for looping
//							caStatus = true;
						}else{
							error+= "Already CA Approved for"+objmodifyLoadingSummaryBean.getCorrectionId()+". Please refresh";
						}
					}	
				}

			if (error.equals("")) {
				objaddCorreResultt.setSuccess(true);
				apprvdcorrectionMail(objLoadingSummaryDTOBean, userDetails);

			} else {
				objaddCorreResultt.setSuccess(false);
				objaddCorreResultt.setErrors(error);
				
			}
		}else{
			objaddCorreResultt.setSuccess(false);
			objaddCorreResultt.setErrors(error);
		}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objaddCorreResultt;
	}

	private void apprvdcorrectionMail(LoadingSummaryDTOBean objLoadingSummaryDTOBean, UserDetail userDetails) {
		HashMap<String,String> mapMlo=new HashMap<>();
		HashMap<String,String> mapSlot=new HashMap<>();
		for(SelectivityBean itrMapMlo:objLoadingSummaryDAO.getmlo()){
			mapMlo.put(itrMapMlo.getId(),itrMapMlo.getText());
		}
		for(SelectivityBean itrMapSlot:objLoadingSummaryDAO.getSlotList()){
			mapSlot.put(itrMapSlot.getId(),itrMapSlot.getText());
		}
		
		final Email email = new Email();
		String emailids1 = null;
		String from = "appsupport@marsaocean.com";
		String service = objbookingRequestDAO.getserviceBasedLocation(objLoadingSummaryDTOBean.getVoyage());
		if (service.equals("C0003")) {
			emailids1 = correctionAdviceMailDetails11;
		} else {
			emailids1 = correctionAdviceMailDetails +","+ vinishAndRk;
		}
		String[] to = getStringSplit(emailids1);
		email.setFromEmailAddress(from);
		email.setToEmailAddress(to);
		email.setCcEmailAddress(getStringSplit(commonMail));
		StringBuffer sbap = new StringBuffer();
		sbap.append("<html><body >");
		sbap.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
				+ "<tr><td align='center' ><FONT face=Verdana size=2 color='Blue'><b>" + "The Correction Approved by " + userDetails.getUserId() + "-" + userDetails.getUsername()
				+ " for the following's  ,</b></FONT></td></tr></TABLE><br> ");

		sbap.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
				+ "<TR style='background-color: green;'>"
				+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Correction Request No.</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Invoice No.</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>BL No.</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VESSEL</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POD</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Customer</b></font>"
				+ "</TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Slot</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Cost</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Cost Type</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Requested By</b></font></TD>"
				+ "</tr>");

		boolean qflag = false;

		for (int i = 0; i < objLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean().size(); i++) {
			LoadingSummaryCorrectionBean lsq1 = objLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean().get(i);
			if (lsq1.isDefaultcheckBoxId() && lsq1.getReference().equals("C")) {
				qflag = true;
				sbap.append("<tr>");
				sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getCorrectionId() + "</font></TD>");
				sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getCorrectionInv() + "</font></TD>");
				sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getBlNo() + "</font></TD>");
				sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getVessel() + "</font></TD>");
				sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getVoyage() + "</font></TD>");
				sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getPol() + "</font></TD>");
				sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getPod() + "</font></TD>");
				sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + mapMlo.get(lsq1.getMlo()) + "</font></TD>");
				sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + mapMlo.get(lsq1.getSlotId())+ "</font></TD>");
				sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getCorrectionCost() + "</font></TD>");
				sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getCostType() + "</font></TD>");
				sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq1.getCorrectionReqId() + "</font></TD>");
				sbap.append("</tr>");
			}

		}
		sbap.append("</table></body></html>");
		email.setBodyHtml(sbap.toString());
		email.setSubject("Correction Approved for the Below Records");
		try {
			if (qflag) {

				new Thread(new Runnable() {
					@Override
					public void run() {

						try {
							MailUtility.sendMail(email, "");
						} catch (Exception e) {

							e.printStackTrace();
						}

					}
				}).start();

			}
		} catch (Exception e) {
		}

		approveOrRejectCorrectionMail(objLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean(), "Approved");

	}

	@Override
	public boolean rejectCorrectionApproveDetails(LoadingSummaryDTOBean viewloadingSummaryData) {
		String corerctiondtlid = "";
		boolean isDelete = false;
		Set<String> correctionIdSet=new HashSet<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			Iterator<LoadingSummaryCorrectionBean> aliterator = viewloadingSummaryData.getListLoadingSummaryCorrectionBean().iterator();
			while (aliterator.hasNext()) {
				LoadingSummaryCorrectionBean objRejectLoadingSummaryBean = aliterator.next();
				if (objRejectLoadingSummaryBean.isDefaultcheckBoxId()) {
					correctionIdSet.add(objRejectLoadingSummaryBean.getCorrectionId());
					corerctiondtlid += corerctiondtlid.equals("") ? objRejectLoadingSummaryBean.getCorrectionReqDtlId() : ","+ objRejectLoadingSummaryBean.getCorrectionReqDtlId();
					
				}
			}
			if (!corerctiondtlid.equals("")) {
				isDelete = objLoadingSummaryDAO.rejectCorrectionApprove(corerctiondtlid,userDetails.getUserId(),correctionIdSet);
				if(isDelete){
					approveOrRejectCorrectionMail(viewloadingSummaryData.getListLoadingSummaryCorrectionBean(),"Rejected");
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isDelete;
	}

	private void approveOrRejectCorrectionMail(List<LoadingSummaryCorrectionBean> objMailReject,String approvOrReject) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String from = userDetails.getEmail();
		if (from == null || "".equals(from)) {
			from = "appsupport@marsaocean.com";
		}
		for (int i = 0; i < objMailReject.size(); i++) {
			if (objMailReject.get(i).isDefaultcheckBoxId() && objMailReject.get(i).getReference().equals("C")) {
			final Email approvedemail = new Email();
				String emailids1 =CommonExcelUtils.returnEmptyNull(objMailReject.get(i).getMailId());
				if (emailids1 != null) {
					if(approvOrReject.equals("Partial Approved")){
						emailids1=opsMailId;
					}
					String[] to = getStringSplit(emailids1);
					approvedemail.setFromEmailAddress(from);
					approvedemail.setToEmailAddress(to);
					approvedemail.setCcEmailAddress(getStringSplit(commonMail));
					StringBuffer sbap = new StringBuffer();
					sbap.append("<html><body >");
					sbap.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='Blue'><b>" + "The Correction "+approvOrReject+" by " + userDetails.getUserId() +"-"+ userDetails.getUsername() +"."
							+ " </b></FONT></td></tr></TABLE><br> ");

					sbap.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' ><TR style='background-color: green;'><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Correction Request No.</b></font></TD> <TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VESSEL</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POD</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Customer</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Slot</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Cost</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Cost Type</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Status</b></font></TD></tr>");
					
					sbap.append("<tr>");
					sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objMailReject.get(i).getCorrectionId() + "</font></TD>");
					sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objMailReject.get(i).getVessel() + "</font></TD>");
					sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objMailReject.get(i).getVoyage() + "</font></TD>");
					sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objMailReject.get(i).getPol() + "</font></TD>");
					sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objMailReject.get(i).getPod() + "</font></TD>");
					sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objMailReject.get(i).getMloName() + "</font></TD>");
					sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objMailReject.get(i).getSlotName() + "</font></TD>");
					sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objMailReject.get(i).getCorrectionCost() + "</font></TD>");
					sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objMailReject.get(i).getCostType() + "</font></TD>");
					sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + approvOrReject + "</font></TD>");
					sbap.append("</tr>");
					sbap.append("</table></body></html>");
					
					
					approvedemail.setBodyHtml(sbap.toString());
					approvedemail.setSubject(objMailReject.get(i).getCorrectionId() +" - Correction "+approvOrReject+"");
					try {
						
							new Thread(new Runnable() {
								@Override
								public void run() {

									try {
										MailUtility.sendMail(approvedemail, "");
									} catch (Exception e) {

										e.printStackTrace();
									}

								}
							}).start();

					} catch (Exception e) {
					}

				}
			}
			}

		}
	
	@Override
	@Transactional
	public LoadingSummaryResult addPartialCorrectionApproveDetails(LoadingSummaryDTOBean objPartialLoadingSummaryDTOBean) {
		boolean isDone=false;
		LoadingSummaryResult objaddCorreResultt = new LoadingSummaryResult();
		String error = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			// Server-side guard: in the new flow, the only valid use of Partial Approve is L1
			// on a post-invoiced row, performed by a Finance approver. Reject anything else.
			// "Finance approver" means FINANCE_KEY is in the user's effective-depts set
			// (union of correction_advise_approver mapping + employee_master.dept).
			Set<String> effectiveDepts = resolveEffectiveApproverDepts(userDetails.getUserId(), userDetails.getDepartmentName());
			boolean isFinanceUser = effectiveDepts.contains(BookingConstants.FINANCE_KEY);
			String service = objbookingRequestDAO.getserviceBasedLocation(objPartialLoadingSummaryDTOBean.getVoyage());
			boolean isLegacyOpenService = "C0003".equals(service);
			error=checkValidation(objPartialLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean(),objPartialLoadingSummaryDTOBean.getVoyage(),1);
			if(error.equals("")){
			Iterator<LoadingSummaryCorrectionBean> aliterator = objPartialLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean().iterator();
			while (aliterator.hasNext()) {
				LoadingSummaryCorrectionBean objmodifyLoadingSummaryBean = aliterator.next();
				if (objmodifyLoadingSummaryBean.isDefaultcheckBoxId()) {
					boolean rowHasInvoice = !CommonExcelUtils.checkEmptyString(objmodifyLoadingSummaryBean.getCorrectionInv()).equals("");
					// Per-row guard: row must be a post-invoiced pending row, and approver must
					// be Finance (or service='C0003' bypass). The L2 dept must come from the row.
					if (!isLegacyOpenService) {
						if (!rowHasInvoice) {
							error += objmodifyLoadingSummaryBean.getLoadingId() + " - Partial Approve is only allowed on rows with an invoice no. ";
							continue;
						}
						if (!isFinanceUser) {
							error += objmodifyLoadingSummaryBean.getLoadingId() + " - Only Finance users can perform Level-1 (Partial) Approve. ";
							continue;
						}
					}
					String l2Dept = CommonExcelUtils.checkEmptyString(objmodifyLoadingSummaryBean.getDepartment());
					if (l2Dept.equals("")) {
						error += objmodifyLoadingSummaryBean.getLoadingId() + " - Please select the Level-2 department before approving. ";
						continue;
					}
					if(objmodifyLoadingSummaryBean.getReference().equals("L")){
						isDone=objLoadingSummaryDAO.updateCorrectionPartialHeaderDetail(objmodifyLoadingSummaryBean.getCorrectionId(), userDetails.getUserId(), l2Dept);
						error+= isDone ? "" : objmodifyLoadingSummaryBean.getLoadingId() +"Exception Error!";
					}else{
						isDone=objLoadingSummaryDAO.updateCorrectionPartialApproveDetail(objmodifyLoadingSummaryBean, userDetails.getUserId());
						error+= isDone ? "" : objmodifyLoadingSummaryBean.getLoadingId() +"Exception Error!";
					}

				}
			}

			if (error.equals("")) {
				objaddCorreResultt.setSuccess(true);
				approveOrRejectCorrectionMail(objPartialLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean(), "Partial Approved");
			} else {
				objaddCorreResultt.setSuccess(false);
				objaddCorreResultt.setErrors(error);
			}
		}else{
			objaddCorreResultt.setSuccess(false);
			objaddCorreResultt.setErrors(error);
		}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objaddCorreResultt;

	}

	@Override
	public LoadingSummaryResultBean getViewLoadingSummaryDetails(LoadingSummaryDTOBean viewobjloadingSummaryData) {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		List<LoadingSummaryBean> alLoadingSummaryBean = new ArrayList<>();
		List<LoadingSummarySlotBean> slotLoadingSummaryBean = new ArrayList<>();
		List<LoadingSummarySlotBean> slotportLoadingSummaryBean = new ArrayList<>();
		List<LoadingSummaryBean> slotList = new ArrayList<>();
		LoadingSummaryResult objPassedParmeters = new LoadingSummaryResult();
		String sailingDate = "", loadingId = "";
		int countDays = 0;
		try {
			objPassedParmeters = getPassedParametersDtls(viewobjloadingSummaryData);
			loadingId = CommonExcelUtils.checkEmptyString(viewobjloadingSummaryData.getLoadingId());

				alLoadingSummaryBean = objLoadingSummaryDAO.getViewLoadingSummary(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
						objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(), loadingId,
						objPassedParmeters.getStack(),objPassedParmeters.getMloName());
				slotList = objLoadingSummaryDAO.getSlotList(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
						objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(), loadingId,
						objPassedParmeters.getStack());
				slotportLoadingSummaryBean = objLoadingSummaryDAO.getViewSlotPortListLoadingSummary(objPassedParmeters.getVoyage(),
						objPassedParmeters.getPol(), objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(),
						loadingId, objPassedParmeters.getStack());
				slotLoadingSummaryBean = objLoadingSummaryDAO.getViewSlotListLoadingSummary(objPassedParmeters.getVoyage(),
						objPassedParmeters.getPol(), objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(),
						loadingId, objPassedParmeters.getStack());
				sailingDate = objLoadingSummaryDAO.getShowSailingDate1(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
						objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(), loadingId);
				
				objLoadingSummaryResultBean.setSlotList(slotList);
				objLoadingSummaryResultBean.setSlotPortLoadingSummary(slotportLoadingSummaryBean);
				objLoadingSummaryResultBean.setSlotLoadingSummary(slotLoadingSummaryBean);
				objLoadingSummaryResultBean.setAddLoadingSummary(alLoadingSummaryBean);
				objLoadingSummaryResultBean.setSailingDate(sailingDate);
				objLoadingSummaryResultBean.setVoyage(alLoadingSummaryBean.get(0).getVoyage());
				objLoadingSummaryResultBean.setVessel(objPassedParmeters.getVessel().equals("") ? objLoadingSummaryDAO.getVessel(alLoadingSummaryBean
						.get(0).getVoyage()) : objPassedParmeters.getVessel());
				objLoadingSummaryResultBean.setVesselName(objLoadingSummaryDAO.getVesselName(alLoadingSummaryBean.get(0).getVoyage()));
				objLoadingSummaryResultBean.setPol(alLoadingSummaryBean.get(0).getPol());

			
			if (objLoadingSummaryResultBean.getAddLoadingSummary().size() > 0) {
				objLoadingSummaryResultBean.setSuccess(true);
			} else {
				objLoadingSummaryResultBean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objLoadingSummaryResultBean;
	}

	@Override
	public LoadingSummaryResultBean getViewUpdateLoadingSummary(String LoadingId, String voyage) {
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		List<LoadingSummaryBean> alLoadingSummaryBean = new ArrayList<>();
		boolean voyageclose = false, loadindiDFlag = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			voyageclose = checkExistVoyage(voyage);
			if (!voyageclose) {
				loadindiDFlag = objLoadingSummaryDAO.getLoadingSummaryStatus(LoadingId);

				if (userDetails.getUserId().equals("M001")) {
					loadindiDFlag = false;
				}
				if (!loadindiDFlag) {
					alLoadingSummaryBean = objLoadingSummaryDAO.getViewUpdateLoadingSummary(LoadingId);
				}
				objLoadingSummaryResultBean.setAddLoadingSummary(alLoadingSummaryBean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (voyageclose) {
			objLoadingSummaryResultBean.setErrors("voyageclose");
		} else if (loadindiDFlag) {
			objLoadingSummaryResultBean.setErrors("notModify");
		} else {
			objLoadingSummaryResultBean.setSuccess(true);
		}

		return objLoadingSummaryResultBean;

	}

	@Override
	public LoadingSummaryResult supdateLoadingSummary(LoadingSummaryDTOBean objUpdateloadingSummaryData) {
		LoadingSummaryResult objModifyResult = new LoadingSummaryResult();
		String error = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			Iterator<LoadingSummaryBean> aliterator = objUpdateloadingSummaryData.getListLoadingSummary().iterator();
			while (aliterator.hasNext()) {
				LoadingSummaryBean objmodifyLoadingSummaryBean = aliterator.next();
				if (objmodifyLoadingSummaryBean.getDefaultcheckBoxId()) {
					objmodifyLoadingSummaryBean.setSailingDate(objUpdateloadingSummaryData.getSailingDate());
					objModifyResult = objLoadingSummaryDAO.updateLoadingSummary(objUpdateloadingSummaryData, objmodifyLoadingSummaryBean,
							userDetails.getUserId());
				}
			}

			objLoadingSummaryDAO.sailingDateExist(objUpdateloadingSummaryData);
			// Mail After Modify Loading Summary Details
			if (error.equals("")) {
				objModifyResult.setSuccess(true);
				commonMail(objUpdateloadingSummaryData, userDetails, "Modified", "Modified");
			} else {
				objModifyResult.setSuccess(false);
				objModifyResult.setErrors(error);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objModifyResult;
	}

	@Override
	public LoadingSummaryResultBean deleteRowLoadingSummary(String loadingId,String bookdtlid) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		LoadingSummaryResultBean objResultBean = new LoadingSummaryResultBean();
		LoadingSummaryResult objResult = new LoadingSummaryResult();
		boolean flag = false;
		boolean isSuccess = false;
		try {
			flag = objLoadingSummaryDAO.getLoadingSummaryStatus(loadingId);
			
			if (!flag) {
				objResult = objLoadingSummaryDAO.deleteLoadingSummary(loadingId, bookdtlid,userDetails.getUserId());
				isSuccess = objResult.isSuccess();
			}

			if (isSuccess) {

				// Mail After Delete Loading Summary Details
				final Email email = new Email();
				String emailids1 = commonMail;
				String from = userDetails.getEmail();
				if (from == null || "".equals(from)) {
					from = "appsupport@marsaocean.com";
				}

				if (emailids1 != null) {
					String[] to = getStringSplit(emailids1);
					email.setFromEmailAddress(from);
					email.setToEmailAddress(to);
					StringBuffer sbq = new StringBuffer();
					sbq.append("<html><body >");
					sbq.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='RED'><b>" + "The following loading - " + loadingId
							+ " is Deleted  by " + userDetails.getUserId() + " at " + CommonExcelUtils.getCurrentTimeStamp()
							+ " .</b></FONT></td></tr></TABLE><br> ");

					email.setBodyHtml(sbq.toString());
					email.setSubject("FLS Delete Loading for : " + loadingId);
					try {

						new Thread(new Runnable() {
							@Override
							public void run() {

								try {
									MailUtility.sendMail(email, "");
								} catch (Exception e) {

									e.printStackTrace();
								}

							}
						}).start();

					} catch (Exception e) {
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		if (flag) {
			objResultBean.setErrors("notDel");
			objResultBean.setSuccess(false);
		} else if (!isSuccess) {
			objResultBean.setSuccess(false);
			objResultBean.setErrors("ErroronDelete");

		} else {
			objResultBean.setSuccess(true);
		}

		return objResultBean;
	}

	@Override
	public LoadingSummaryResult exportLaodingSummary(LoadingSummaryDTOBean obJLoadingSummaryDTOBean, String filepath, String fileNAme) {
		LoadingSummaryResult objResult = new LoadingSummaryResult();
		List<LoadingSummaryBean> loadingSummaryMasterDetails = null;
		List<LoadingSummarySlotIterateBean> slotEachRowPortList = null;
		List<LoadingSummarySlotBean> slotSubTotalDetails = null;
		LoadingSummaryResultBean objLoadingSummaryResultBean = new LoadingSummaryResultBean();
		LoadingSummaryDTOBean objUpdateloadingSummaryData = new LoadingSummaryDTOBean();
		try {
			objUpdateloadingSummaryData.setVoyage(obJLoadingSummaryDTOBean.getVoyage());
			objUpdateloadingSummaryData.setPol(obJLoadingSummaryDTOBean.getPol());
			objUpdateloadingSummaryData.setPod(obJLoadingSummaryDTOBean.getPod());
			objUpdateloadingSummaryData.setLoadingId(obJLoadingSummaryDTOBean.getLoadingId());
			objUpdateloadingSummaryData.setSlot(obJLoadingSummaryDTOBean.getSlot());
			objUpdateloadingSummaryData.setStack(obJLoadingSummaryDTOBean.getStack());
			objLoadingSummaryResultBean = getViewLoadingSummaryDetails(objUpdateloadingSummaryData);
			loadingSummaryMasterDetails = objLoadingSummaryResultBean.getAddLoadingSummary();
			List slotHeaderList = objLoadingSummaryResultBean.getSlotList();
			slotEachRowPortList = obJLoadingSummaryDTOBean.getSlotIterateBeanExport();
			slotSubTotalDetails = obJLoadingSummaryDTOBean.getSlotSubTotalExport();

			if (fileNAme.equalsIgnoreCase("")) {
				fileNAme = UUID.randomUUID() + "_LoadingSummary";
			}
			excelExport(loadingSummaryMasterDetails, slotHeaderList, slotEachRowPortList, slotSubTotalDetails, objLoadingSummaryResultBean, fileNAme,
					filepath);
			objResult.setCode(fileNAme);
			System.out.println("Excel Completed");
			objResult.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResult;
	}

	private void excelExport(List<LoadingSummaryBean> loadingSummaryMasterDetails, List slotHeaderList,
			List<LoadingSummarySlotIterateBean> slotEachRowPortList, List<LoadingSummarySlotBean> slotSubTotalDetails,
			LoadingSummaryResultBean objLoadingSummaryResultBean, String fileNAme, String filepath) {
		try {
			// Create HSSFWork Book
			XSSFWorkbook workbook = new XSSFWorkbook();

			/**
			 * Style For Focus on Header
			 */

			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);

			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			XSSFSheet excelsheet = workbook.createSheet("LoadingSummary");

			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setLoadingSummaryVoyageDetails(excelsheet, workbook, subHeaderStyle, objLoadingSummaryResultBean);
			setExcelSubHeader(excelsheet, subHeaderStyle);

			setExcelRows(excelsheet, loadingSummaryMasterDetails, workbook, slotHeaderList, slotEachRowPortList, slotSubTotalDetails, subHeaderStyle);

			writeExcel(workbook, fileNAme, filepath);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 40));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Loading Summary Report");

	}

	private void setLoadingSummaryVoyageDetails(XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle,
			LoadingSummaryResultBean objLoadingSummaryResultBean) {

		XSSFCellStyle subHeaderStyle1 = workbook.createCellStyle();
		subHeaderStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);

		XSSFCellStyle my_style2 = workbook.createCellStyle();
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font1.setFontHeightInPoints((short) 10);

		my_style2.setFont(font1);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

		int rowCount = 2;

		Row row = excelsheet.createRow(rowCount);
		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 0, 1));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Vessel Name");

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 2, 3));
		cell = row.createCell((short) 2);
		cell.setCellStyle(my_style2);
		cell.setCellValue(objLoadingSummaryResultBean.getVesselName());

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 4, 5));
		cell = row.createCell((short) 4);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Voyage");

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 6, 7));
		cell = row.createCell((short) 6);
		cell.setCellStyle(my_style2);
		cell.setCellValue(objLoadingSummaryResultBean.getVoyage());

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 8, 9));
		cell = row.createCell((short) 8);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Pol");

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 10, 11));
		cell = row.createCell((short) 10);
		cell.setCellStyle(my_style2);
		cell.setCellValue(objLoadingSummaryResultBean.getPol());

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 12, 13));
		cell = row.createCell((short) 12);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Rotation No");

		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 14, 15));
		cell = row.createCell((short) 14);
		cell.setCellStyle(my_style2);
		cell.setCellValue(objLoadingSummaryResultBean.getVessel());

		cell = row.createCell((short) 16);
		cell.setCellStyle(subHeaderStyle1);

		rowCount = rowCount + 1;

		Row row1 = excelsheet.createRow(rowCount);
		excelsheet.addMergedRegion(new CellRangeAddress((short) rowCount, (short) rowCount, 0, 40));
		Cell cell1 = row1.createCell((short) 0);
		cell1.setCellStyle(my_style2);
		cell1.setCellValue("Saiing Date : " + objLoadingSummaryResultBean.getSailingDate());

		cell1 = row1.createCell(41);
		cell1.setCellStyle(subHeaderStyle1);

	}

	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			for (int i = 0; i < 41; i++) {
				excelsheet.autoSizeColumn(i);
			}

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MLO");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("STACK");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SLOT A/C");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SUB SLOT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FPOD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("20'S");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("40'S");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL TEUS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("WEIGHT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MH40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DH40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RH40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MI40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ODO20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ODO40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOGI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOGI40");			

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI-20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI-40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IM51-20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IM51-40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG SL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("REMARKS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("EX VOYAGE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SPECIAL");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BILLING TERMS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL EMPTY");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL REFER");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL OOGSLOT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL EMPTY MOVES");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL LADEN MOVES");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL MOVES");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("INVOICE TO");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows(XSSFSheet excelsheet, List<LoadingSummaryBean> loadingSummaryMasterDetails, XSSFWorkbook workbook, List slotHeaderList,
			List<LoadingSummarySlotIterateBean> slotEachRowPortList, List<LoadingSummarySlotBean> slotSubTotalDetails, XSSFCellStyle subHeaderStyle) {
		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			/**
			 * Sub Total and Grand Total
			 */

			XSSFCellStyle totalStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			int rCount = 5;
			int stm20 = 0, tm20 = 0, stm40 = 0, tm40 = 0, stm45 = 0, tm45 = 0, std20 = 0, std45 = 0, std40 = 0, td20 = 0, td45 = 0, td40 = 0, str20 = 0, str40 = 0, stoog20 = 0, stoog40 = 0, stri20 = 0, stri40 = 0, tr20 = 0, tr40 = 0, toog20 = 0, toog40 = 0, tri20 = 0, tri40 = 0;
			int stTotal20 = 0, tTotal20 = 0, sTotal40 = 0, tTotal40 = 0, stTotal = 0, tTotal = 0, stMH40 = 0, tMH40 = 0, stDH40 = 0, tDH40 = 0, stRH40 = 0, tRH40 = 0, stDI20 = 0, tDI20 = 0, stDI40 = 0, tDI40 = 0,
					stDI45 = 0, tDI45 = 0,
					stMI20 = 0, tMI20 = 0, stMI40 = 0, tMI40 = 0,stODO20 = 0, tODO20 = 0, stODO40 = 0, tODO40 = 0,
					stOOGI20 = 0, tOOGI20 = 0, stOOGI40 = 0, tOOGI40 = 0,
					stFLEXI = 0, stFLEXI40 = 0, tFLEXI = 0, tFLEXI40 = 0, stIm40 = 0, tIm40 = 0, stoogslotLoss = 0, toogslotLoss = 0, stIm51 = 0, tIm51 = 0;
			double stTotalempty = 0, tTotalempty = 0, stTotalRefer = 0, tTotalRefer = 0, stTotOogslot = 0, tTotOOgslot = 0, stTEM = 0, tTEM = 0, stTLM = 0, tTLM = 0, stTotMoves = 0, tTotMoves = 0;
			double stweight = 0.0, tWeight = 0.0;
			int globalGrandTotal = 0;

			int count = 0;
			for (int i = 0; i < loadingSummaryMasterDetails.size(); i++) {
				/* oldPod = objBean.getPod(); */

				if (i == 0) {
					Row row = excelsheet.createRow((short) rCount);
					count = 0;
					Cell cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getMloName());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getStack() );
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getSlotName());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getSubSlot());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getPod());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getFpod());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getM20());
					stm20 += loadingSummaryMasterDetails.get(i).getM20();
					tm20 += stm20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getM40());
					stm40 += loadingSummaryMasterDetails.get(i).getM40();
					tm40 += stm40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getM45());
					stm45 += loadingSummaryMasterDetails.get(i).getM45();
					tm45 += stm45;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getD20());
					std20 += loadingSummaryMasterDetails.get(i).getD20();
					td20 += std20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getD40());
					std40 += loadingSummaryMasterDetails.get(i).getD40();
					td40 += std40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getD45());
					std45 += loadingSummaryMasterDetails.get(i).getD45();
					td45 += std45;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getR20());
					str20 += loadingSummaryMasterDetails.get(i).getR20();
					tr20 += str20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getR40());
					str40 += loadingSummaryMasterDetails.get(i).getR40();
					tr40 += str40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOOG20());
					stoog20 += loadingSummaryMasterDetails.get(i).getOOG20();
					toog20 += stoog20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOOG40());
					stoog40 += loadingSummaryMasterDetails.get(i).getOOG40();
					toog40 += stoog40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getrI20());
					stri20 += loadingSummaryMasterDetails.get(i).getrI20();
					tri20 += stri20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getrI40());
					stri40 += loadingSummaryMasterDetails.get(i).getrI40();
					tri40 += stri40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotal20());
					stTotal20 += loadingSummaryMasterDetails.get(i).getTotal20();
					tTotal20 += stTotal20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotal40());
					sTotal40 += loadingSummaryMasterDetails.get(i).getTotal40();
					tTotal40 += sTotal40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotalTues());
					stTotal += loadingSummaryMasterDetails.get(i).getTotalTues();
					tTotal += stTotal;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getWeight());
					stweight += loadingSummaryMasterDetails.get(i).getWeight();
					tWeight += stweight;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getmH40());
					stMH40 += loadingSummaryMasterDetails.get(i).getmH40();
					tMH40 += stMH40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getDH40());
					stDH40 += loadingSummaryMasterDetails.get(i).getDH40();
					tDH40 += stDH40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getrH40());
					stRH40 += loadingSummaryMasterDetails.get(i).getrH40();
					tRH40 += stRH40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getdI20());
					stDI20 += loadingSummaryMasterDetails.get(i).getdI20();
					tDI20 += stDI20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getdI40());
					stDI40 += loadingSummaryMasterDetails.get(i).getdI40();
					tDI40 += stDI40;
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getdI45());
					stDI45 += loadingSummaryMasterDetails.get(i).getdI45();
					tDI45 += stDI45;					

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getmI20());
					stMI20 += loadingSummaryMasterDetails.get(i).getmI20();
					tMI20 += stMI20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getmI40());
					stMI40 += loadingSummaryMasterDetails.get(i).getmI40();
					tMI40 += stMI40;
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOdo20());
					stODO20 += loadingSummaryMasterDetails.get(i).getOdo20();
					tODO20 += stODO20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOdo40());
					stODO40 += loadingSummaryMasterDetails.get(i).getOdo40();
					tODO40 += stODO40;
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOogi20());
					stOOGI20 += loadingSummaryMasterDetails.get(i).getOogi20();
					tOOGI20 += stOOGI20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOogi40());
					stOOGI40 += loadingSummaryMasterDetails.get(i).getOogi40();
					tOOGI40 += stOOGI40;
										

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi20());
					stFLEXI += loadingSummaryMasterDetails.get(i).getFlexi20();
					tFLEXI += stFLEXI;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi40());
					stFLEXI40 += loadingSummaryMasterDetails.get(i).getFlexi40();
					tFLEXI40 += stFLEXI40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getIm20());
					stIm51 += loadingSummaryMasterDetails.get(i).getIm20();
					tIm51 += stIm51;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getIm40());
					stIm40 += loadingSummaryMasterDetails.get(i).getIm40();
					tIm40 += stIm40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOogslotLoss());
					stoogslotLoss += loadingSummaryMasterDetails.get(i).getOogslotLoss();
					toogslotLoss += stoogslotLoss;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getREMARKS());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getExvoyage());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getSpecial());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getBillingTerms());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotalEmpty());
					stTotalempty += loadingSummaryMasterDetails.get(i).getTotalEmpty();
					tTotalempty += stTotalempty;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotalRefer());
					stTotalRefer += loadingSummaryMasterDetails.get(i).getTotalRefer();
					tTotalRefer += stTotalRefer;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotaloogSlot());
					stTotOogslot += loadingSummaryMasterDetails.get(i).getTotaloogSlot();
					tTotOOgslot += stTotOogslot;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotalEmptyMoves());
					stTEM += loadingSummaryMasterDetails.get(i).getTotalEmptyMoves();
					tTEM += stTEM;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotalLadenMoves());
					stTLM += loadingSummaryMasterDetails.get(i).getTotalLadenMoves();
					tTLM += stTLM;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotalMoves());
					stTotMoves += loadingSummaryMasterDetails.get(i).getTotalMoves();
					tTotMoves += stTotMoves;
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getInvoiceTo());
					
					rCount = rCount + 1;
				} else {

					if (loadingSummaryMasterDetails.get(i).getPod().equals(loadingSummaryMasterDetails.get(i - 1).getPod())) {

						Row row1 = excelsheet.createRow((short) rCount);
						count = 0;
						Cell cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getMloName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getStack() );
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getSlotName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getSubSlot());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getPod());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getFpod());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getM20());
						stm20 += loadingSummaryMasterDetails.get(i).getM20();
						tm20 += loadingSummaryMasterDetails.get(i).getM20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getM40());
						stm40 += loadingSummaryMasterDetails.get(i).getM40();
						tm40 += loadingSummaryMasterDetails.get(i).getM40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getM45());
						stm45 += loadingSummaryMasterDetails.get(i).getM45();
						tm45 += loadingSummaryMasterDetails.get(i).getM45();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getD20());
						std20 += loadingSummaryMasterDetails.get(i).getD20();
						td20 += loadingSummaryMasterDetails.get(i).getD20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getD40());
						std40 += loadingSummaryMasterDetails.get(i).getD40();
						td40 += loadingSummaryMasterDetails.get(i).getD40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getD45());
						std45 += loadingSummaryMasterDetails.get(i).getD45();
						td45 += loadingSummaryMasterDetails.get(i).getD45();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getR20());
						str20 += loadingSummaryMasterDetails.get(i).getR20();
						tr20 += loadingSummaryMasterDetails.get(i).getR20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getR40());
						str40 += loadingSummaryMasterDetails.get(i).getR40();
						tr40 += loadingSummaryMasterDetails.get(i).getR40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOOG20());
						stoog20 += loadingSummaryMasterDetails.get(i).getOOG20();
						toog20 += loadingSummaryMasterDetails.get(i).getOOG20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOOG40());
						stoog40 += loadingSummaryMasterDetails.get(i).getOOG40();
						toog40 += loadingSummaryMasterDetails.get(i).getOOG40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getrI20());
						stri20 += loadingSummaryMasterDetails.get(i).getrI20();
						tri20 += loadingSummaryMasterDetails.get(i).getrI20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getrI40());
						stri40 += loadingSummaryMasterDetails.get(i).getrI40();
						tri40 += loadingSummaryMasterDetails.get(i).getrI40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotal20());
						stTotal20 += loadingSummaryMasterDetails.get(i).getTotal20();
						tTotal20 += loadingSummaryMasterDetails.get(i).getTotal20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotal40());
						sTotal40 += loadingSummaryMasterDetails.get(i).getTotal40();
						tTotal40 += loadingSummaryMasterDetails.get(i).getTotal40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotalTues());
						stTotal += loadingSummaryMasterDetails.get(i).getTotalTues();
						tTotal += loadingSummaryMasterDetails.get(i).getTotalTues();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getWeight());
						stweight += loadingSummaryMasterDetails.get(i).getWeight();
						tWeight += loadingSummaryMasterDetails.get(i).getWeight();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getmH40());
						stMH40 += loadingSummaryMasterDetails.get(i).getmH40();
						tMH40 += loadingSummaryMasterDetails.get(i).getmH40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getDH40());
						stDH40 += loadingSummaryMasterDetails.get(i).getDH40();
						tDH40 += loadingSummaryMasterDetails.get(i).getDH40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getrH40());
						stRH40 += loadingSummaryMasterDetails.get(i).getrH40();
						tRH40 += loadingSummaryMasterDetails.get(i).getrH40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getdI20());
						stDI20 += loadingSummaryMasterDetails.get(i).getdI20();
						tDI20 += loadingSummaryMasterDetails.get(i).getdI20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getdI40());
						stDI40 += loadingSummaryMasterDetails.get(i).getdI40();
						tDI40 += loadingSummaryMasterDetails.get(i).getdI40();
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getdI45());
						stDI45 += loadingSummaryMasterDetails.get(i).getdI45();
						tDI45 += loadingSummaryMasterDetails.get(i).getdI45();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getmI20());
						stMI20 += loadingSummaryMasterDetails.get(i).getmI20();
						tMI20 += loadingSummaryMasterDetails.get(i).getmI20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getmI40());
						stMI40 += loadingSummaryMasterDetails.get(i).getmI40();
						tMI40 += loadingSummaryMasterDetails.get(i).getmI40();
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOdo20());
						stODO20 += loadingSummaryMasterDetails.get(i).getOdo20();
						tODO20 += loadingSummaryMasterDetails.get(i).getOdo20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOdo40());
						stODO40 += loadingSummaryMasterDetails.get(i).getOdo40();
						tODO40 += loadingSummaryMasterDetails.get(i).getOdo40();
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOogi20());
						stOOGI20 += loadingSummaryMasterDetails.get(i).getOogi20();
						tOOGI20 += loadingSummaryMasterDetails.get(i).getOogi20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOogi40());
						stOOGI40 += loadingSummaryMasterDetails.get(i).getOogi40();
						tOOGI40 += loadingSummaryMasterDetails.get(i).getOogi40();
						
						

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi20());
						stFLEXI += loadingSummaryMasterDetails.get(i).getFlexi20();
						tFLEXI += loadingSummaryMasterDetails.get(i).getFlexi20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi40());
						stFLEXI40 += loadingSummaryMasterDetails.get(i).getFlexi40();
						tFLEXI40 += loadingSummaryMasterDetails.get(i).getFlexi40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getIm20());
						stIm51 += loadingSummaryMasterDetails.get(i).getIm20();
						tIm51 += loadingSummaryMasterDetails.get(i).getIm20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getIm40());
						stIm40 += loadingSummaryMasterDetails.get(i).getIm40();
						tIm40 += loadingSummaryMasterDetails.get(i).getIm40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOogslotLoss());
						stoogslotLoss += loadingSummaryMasterDetails.get(i).getOogslotLoss();
						toogslotLoss += loadingSummaryMasterDetails.get(i).getOogslotLoss();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getREMARKS());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getExvoyage());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getSpecial());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getBillingTerms());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotalEmpty());
						stTotalempty += loadingSummaryMasterDetails.get(i).getTotalEmpty();
						tTotalempty += loadingSummaryMasterDetails.get(i).getTotalEmpty();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotalRefer());
						stTotalRefer += loadingSummaryMasterDetails.get(i).getTotalRefer();
						tTotalRefer += loadingSummaryMasterDetails.get(i).getTotalRefer();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotaloogSlot());
						stTotOogslot += loadingSummaryMasterDetails.get(i).getTotaloogSlot();
						tTotOOgslot += loadingSummaryMasterDetails.get(i).getTotaloogSlot();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotalEmptyMoves());
						stTEM += loadingSummaryMasterDetails.get(i).getTotalEmptyMoves();
						tTEM += loadingSummaryMasterDetails.get(i).getTotalEmptyMoves();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotalLadenMoves());
						stTLM += loadingSummaryMasterDetails.get(i).getTotalLadenMoves();
						tTLM += loadingSummaryMasterDetails.get(i).getTotalLadenMoves();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotalMoves());
						stTotMoves += loadingSummaryMasterDetails.get(i).getTotalMoves();
						tTotMoves += loadingSummaryMasterDetails.get(i).getTotalMoves();
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getInvoiceTo());

						rCount = rCount + 1;
					} else {

						Row row2 = excelsheet.createRow((short) rCount);
						count = 0;
						Cell cell2 = row2.createCell(count++);
						excelsheet.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 5));
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue("Sub Total For " + loadingSummaryMasterDetails.get(i - 1).getPod());

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle);
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stm20);
						stm20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stm40);
						stm40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue(stm45);
						stm45 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std20);
						std20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std40);
						std40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std45);
						std45 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(str20);
						str20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(str40);
						str40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoog20);
						stoog20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoog40);
						stoog40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stri20);
						stri20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stri40);
						stri40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotal20);
						stTotal20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(sTotal40);
						sTotal40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotal);
						stTotal = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stweight);
						stweight = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMH40);
						stMH40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDH40);
						stDH40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stRH40);
						stRH40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDI20);
						stDI20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDI40);
						stDI40 = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDI45);
						stDI45 = 0;
						

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMI20);
						stMI20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMI40);
						stMI40 = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stODO20);
						stODO20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stODO40);
						stODO40 = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stOOGI20);
						stOOGI20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stOOGI40);
						stOOGI40 = 0;
						
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stFLEXI);
						stFLEXI = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stFLEXI40);
						stFLEXI40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stIm51);
						stIm51 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stIm40);
						stIm40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoogslotLoss);
						stoogslotLoss = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotalempty);
						stTotalempty = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotalRefer);
						stTotalRefer = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotOogslot);
						stTotOogslot = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTEM);
						stTEM = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTLM);
						stTLM = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotMoves);
						stTotMoves = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						
						rCount = rCount + 1;
						Row row3 = excelsheet.createRow((short) rCount);
						count = 0;

						Cell cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getMloName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getStack());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getSlotName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getSubSlot());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getPod());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getFpod());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getM20());
						stm20 += loadingSummaryMasterDetails.get(i).getM20();
						tm20 += stm20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getM40());
						stm40 += loadingSummaryMasterDetails.get(i).getM40();
						tm40 += stm40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getM45());
						stm45 += loadingSummaryMasterDetails.get(i).getM45();
						tm45 += stm45;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getD20());
						std20 += loadingSummaryMasterDetails.get(i).getD20();
						td20 += std20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getD40());
						std40 += loadingSummaryMasterDetails.get(i).getD40();
						td40 += std40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getD45());
						std45 += loadingSummaryMasterDetails.get(i).getD45();
						td45 += std45;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getR20());
						str20 += loadingSummaryMasterDetails.get(i).getR20();
						tr20 += str20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getR40());
						str40 += loadingSummaryMasterDetails.get(i).getR40();
						tr40 += str40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOOG20());
						stoog20 += loadingSummaryMasterDetails.get(i).getOOG20();
						toog20 += stoog20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOOG40());
						stoog40 += loadingSummaryMasterDetails.get(i).getOOG40();
						toog40 += stoog40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getrI20());
						stri20 += loadingSummaryMasterDetails.get(i).getrI20();
						tri20 += stri20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getrI40());
						stri40 += loadingSummaryMasterDetails.get(i).getrI40();
						tri40 += stri40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotal20());
						stTotal20 += loadingSummaryMasterDetails.get(i).getTotal20();
						tTotal20 += stTotal20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotal40());
						sTotal40 += loadingSummaryMasterDetails.get(i).getTotal40();
						tTotal40 += sTotal40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotalTues());
						stTotal += loadingSummaryMasterDetails.get(i).getTotalTues();
						tTotal += stTotal;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getWeight());
						stweight += loadingSummaryMasterDetails.get(i).getWeight();
						tWeight += stweight;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getmH40());
						stMH40 += loadingSummaryMasterDetails.get(i).getmH40();
						tMH40 += stMH40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getDH40());
						stDH40 += loadingSummaryMasterDetails.get(i).getDH40();
						tDH40 += stDH40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getrH40());
						stRH40 += loadingSummaryMasterDetails.get(i).getrH40();
						tRH40 += stRH40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getdI20());
						stDI20 += loadingSummaryMasterDetails.get(i).getdI20();
						tDI20 += stDI20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getdI40());
						stDI40 += loadingSummaryMasterDetails.get(i).getdI40();
						tDI40 += stDI40;
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getdI45());
						stDI45 += loadingSummaryMasterDetails.get(i).getdI45();
						tDI45 += stDI45;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getmI20());
						stMI20 += loadingSummaryMasterDetails.get(i).getmI20();
						tMI20 += stMI20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getmI40());
						stMI40 += loadingSummaryMasterDetails.get(i).getmI40();
						tMI40 += stMI40;
						
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOdo20());
						stODO20 += loadingSummaryMasterDetails.get(i).getOdo20();
						tODO20 += stODO20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOdo40());
						stODO40 += loadingSummaryMasterDetails.get(i).getOdo40();
						tODO40 += stODO40;
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOogi20());
						stOOGI20 += loadingSummaryMasterDetails.get(i).getOogi20();
						tOOGI20 += stOOGI20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOogi40());
						stOOGI40 += loadingSummaryMasterDetails.get(i).getOogi40();
						tOOGI40 += stOOGI40;						
						

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi20());
						stFLEXI += loadingSummaryMasterDetails.get(i).getFlexi20();
						tFLEXI += stFLEXI;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi40());
						stFLEXI40 += loadingSummaryMasterDetails.get(i).getFlexi40();
						tFLEXI40 += stFLEXI40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getIm20());
						stIm51 += loadingSummaryMasterDetails.get(i).getIm20();
						tIm51 += stIm51;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getIm40());
						stIm40 += loadingSummaryMasterDetails.get(i).getIm40();
						tIm40 += stIm40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOogslotLoss());
						stoogslotLoss += loadingSummaryMasterDetails.get(i).getOogslotLoss();
						toogslotLoss += stoogslotLoss;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getREMARKS());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getExvoyage());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getSpecial());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getBillingTerms());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotalEmpty());
						stTotalempty += loadingSummaryMasterDetails.get(i).getTotalEmpty();
						tTotalempty += stTotalempty;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotalRefer());
						stTotalRefer += loadingSummaryMasterDetails.get(i).getTotalRefer();
						tTotalRefer += stTotalRefer;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotaloogSlot());
						stTotOogslot += loadingSummaryMasterDetails.get(i).getTotaloogSlot();
						tTotOOgslot += stTotOogslot;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotalEmptyMoves());
						stTEM += loadingSummaryMasterDetails.get(i).getTotalEmptyMoves();
						tTEM += stTEM;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotalLadenMoves());
						stTLM += loadingSummaryMasterDetails.get(i).getTotalLadenMoves();
						tTLM += stTLM;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotalMoves());
						stTotMoves += loadingSummaryMasterDetails.get(i).getTotalMoves();
						tTotMoves += stTotMoves;
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getInvoiceTo());
						
						rCount = rCount + 1;
					}

				}

				if (i == loadingSummaryMasterDetails.size() - 1) {

					Row row4 = excelsheet.createRow((short) rCount);
					count = 0;
					Cell cell4 = row4.createCell(count++);
					excelsheet.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 5));
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue("Sub Total For " + loadingSummaryMasterDetails.get(i).getPod());

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle);
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stm20);
					stm20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stm40);
					stm40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue(stm45);
					stm45 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std20);
					std20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std40);
					std40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std45);
					std45 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(str20);
					str20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(str40);
					str40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoog20);
					stoog20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoog40);
					stoog40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stri20);
					stri20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stri40);
					stri40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotal20);
					stTotal20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(sTotal40);
					sTotal40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotal);
					stTotal = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stweight);
					stweight = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMH40);
					stMH40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDH40);
					stDH40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stRH40);
					stRH40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDI20);
					stDI20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDI40);
					stDI40 = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDI45);
					stDI45 = 0;
					

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMI20);
					stMI20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMI40);
					stMI40 = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stODO20);
					stODO20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stODO40);
					stODO40 = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stOOGI20);
					stOOGI20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stOOGI40);
					stOOGI40 = 0;					

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stFLEXI);
					stFLEXI = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stFLEXI40);
					stFLEXI40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stIm51);
					stIm51 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stIm40);
					stIm40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoogslotLoss);
					stoogslotLoss = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotalempty);
					stTotalempty = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotalRefer);
					stTotalRefer = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotOogslot);
					stTotOogslot = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTEM);
					stTEM = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTLM);
					stTLM = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotMoves);
					stTotMoves = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					
					rCount = rCount + 1;

					Row row5 = excelsheet.createRow((short) rCount);
					count = 0;
					Cell cell5 = row5.createCell(count++);
					excelsheet.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 5));
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue("Grand  Total ");

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tm20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tm40);

					cell5 = row5.createCell(count++);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue(tm45);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td45);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tr20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tr40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toog20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toog40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tri20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tri40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tWeight);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tRH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDI20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDI40);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDI45);
					

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMI20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMI40);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tODO20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tODO40);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tOOGI20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tOOGI40);
					

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tFLEXI);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tFLEXI40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tIm51);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tIm40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toogslotLoss);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotalempty);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotalRefer);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotOOgslot);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTEM);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTLM);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotMoves);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					
					globalGrandTotal = rCount + 2;
				}

			}
			slotCalculationMethod(excelsheet, slotHeaderList, slotEachRowPortList, slotSubTotalDetails, workbook, globalGrandTotal, subHeaderStyle);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void slotCalculationMethod(XSSFSheet excelsheet, List<LoadingSummaryBean> slotHeaderList,
			List<LoadingSummarySlotIterateBean> slotEachRowPortList, List<LoadingSummarySlotBean> slotSubTotalDetails, XSSFWorkbook workbook,
			int globalGrandTotal, XSSFCellStyle subHeaderStyle) {
		int finaltotal20 = 0, finaltotal40 = 0, finaltotaltues = 0;
		double finalweight = 0.0;

		XSSFCellStyle subHeaderStyle1 = workbook.createCellStyle();
		subHeaderStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);

		/**
		 * Content
		 */
		XSSFCellStyle my_style2 = workbook.createCellStyle();
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font1.setFontHeightInPoints((short) 10);

		my_style2.setFont(font1);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

		/**
		 * Number Aligned
		 */
		XSSFCellStyle my_style3 = workbook.createCellStyle();
		Font font2 = workbook.createFont();
		font2.setFontHeight((short) 200);
		font2.setFontName("Arial");
		font2.setColor(HSSFColor.BLACK.index);
		font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font2.setFontHeightInPoints((short) 10);

		my_style3.setFont(font2);
		my_style3.setWrapText(true);
		my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

		/**
		 * Sub Total and Grand Total
		 */

		XSSFCellStyle totalStyle = workbook.createCellStyle();
		Font font3 = workbook.createFont();
		font3.setFontHeight((short) 200);
		font3.setFontName("Arial");
		font3.setColor(HSSFColor.BLACK.index);
		font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font3.setFontHeightInPoints((short) 10);

		totalStyle.setFont(font3);
		totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
		totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
		totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

		XSSFCellStyle totalStyle1 = workbook.createCellStyle();
		Font font4 = workbook.createFont();
		font4.setFontHeight((short) 200);
		font4.setFontName("Arial");
		font4.setColor(HSSFColor.BLACK.index);
		font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font4.setFontHeightInPoints((short) 10);

		totalStyle1.setFont(font4);
		totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

		int slotPosition = 1;
		int frstRowOfSlot = globalGrandTotal;
		Row row = excelsheet.createRow((short) globalGrandTotal);
		Row row1 = excelsheet.createRow((short) globalGrandTotal + 1);

		Cell cell = row.createCell(0);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("POL ");

		cell = row.createCell(1);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("POD ");

		for (int slotHeadeIndex = 0; slotHeadeIndex < slotHeaderList.size(); slotHeadeIndex++) {

			cell = row.createCell(++slotPosition);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(slotHeaderList.get(slotHeadeIndex).getSlotName());
			CellRangeAddress range = new CellRangeAddress((short) frstRowOfSlot, (short) frstRowOfSlot, slotPosition, (short) slotPosition + 3);
			excelsheet.addMergedRegion(range);

			Cell cell1 = row1.createCell(slotPosition);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("20'S ");

			cell1 = row1.createCell(slotPosition + 1);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("40'S ");

			cell1 = row1.createCell(slotPosition + 2);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Total teus ");

			cell1 = row1.createCell(slotPosition + 3);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Weight");
			slotPosition += 3;
		}

		cell = row.createCell(++slotPosition);

		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("Total");
		excelsheet.addMergedRegion(new CellRangeAddress((short) frstRowOfSlot, (short) frstRowOfSlot, slotPosition, (short) slotPosition + 3));

		Cell cell1 = row1.createCell(slotPosition);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("20'S ");

		cell1 = row1.createCell(slotPosition + 1);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("40'S ");

		cell1 = row1.createCell(slotPosition + 2);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Total teus ");

		cell1 = row1.createCell(slotPosition + 3);
		cell1.setCellStyle(subHeaderStyle);
		cell1.setCellValue("Weight");

		int finalPos = slotPosition + 4;
		Cell cell5 = row.createCell(finalPos);
		cell5.setCellStyle(subHeaderStyle1);

		globalGrandTotal = globalGrandTotal + 2;
		for (int slotRow = 0; slotRow < slotEachRowPortList.size(); slotRow++) {

			Row row2 = excelsheet.createRow((short) globalGrandTotal);
			int slotTotIndex = 2;
			Cell cell2 = row2.createCell(0);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue(slotEachRowPortList.get(slotRow).getPol());

			cell2 = row2.createCell(1);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue(slotEachRowPortList.get(slotRow).getPod());
			int length = slotEachRowPortList.get(slotRow).getSlotList().size();
			for (int slotRowWthTotal = 0; slotRowWthTotal < length; slotRowWthTotal++) {
				cell2 = row2.createCell(slotTotIndex);
				cell2.setCellStyle(my_style3);
				cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell2.setCellValue(slotEachRowPortList.get(slotRow).getSlotList().get(slotRowWthTotal).getTotal20());

				cell2 = row2.createCell(slotTotIndex + 1);
				cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell2.setCellStyle(my_style3);
				cell2.setCellValue(slotEachRowPortList.get(slotRow).getSlotList().get(slotRowWthTotal).getTota40());

				cell2 = row2.createCell(slotTotIndex + 2);
				cell2.setCellStyle(my_style3);
				cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell2.setCellValue(slotEachRowPortList.get(slotRow).getSlotList().get(slotRowWthTotal).getTotaltues());

				cell2 = row2.createCell(slotTotIndex + 3);
				cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell2.setCellStyle(my_style3);
				cell2.setCellValue(slotEachRowPortList.get(slotRow).getSlotList().get(slotRowWthTotal).getTotalweight());
				slotTotIndex = slotTotIndex + 4;
			}

			cell2 = row2.createCell(slotTotIndex);
			cell2.setCellStyle(my_style3);
			cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell2.setCellValue(slotEachRowPortList.get(slotRow).getFinaltotal20());
			finaltotal20 += slotEachRowPortList.get(slotRow).getFinaltotal20();

			cell2 = row2.createCell(slotTotIndex + 1);
			cell2.setCellStyle(my_style3);
			cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell2.setCellValue(slotEachRowPortList.get(slotRow).getFinaltotal40());
			finaltotal40 += slotEachRowPortList.get(slotRow).getFinaltotal40();

			cell2 = row2.createCell(slotTotIndex + 2);
			cell2.setCellStyle(my_style3);
			cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell2.setCellValue(slotEachRowPortList.get(slotRow).getFinaltotaltues());
			finaltotaltues += slotEachRowPortList.get(slotRow).getFinaltotaltues();

			cell2 = row2.createCell(slotTotIndex + 3);
			cell2.setCellStyle(my_style3);
			cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell2.setCellValue(slotEachRowPortList.get(slotRow).getFinaltotalweight());
			finalweight += slotEachRowPortList.get(slotRow).getFinaltotalweight();
			globalGrandTotal++;
		}

		int subTotalCellIndex = 2;
		Row row3 = excelsheet.createRow((short) globalGrandTotal);
		Cell cell3 = row3.createCell(0);
		cell3.setCellStyle(totalStyle);
		cell3.setCellValue("Sub Total For " + slotEachRowPortList.get(0).getPol());
		excelsheet.addMergedRegion(new CellRangeAddress((short) globalGrandTotal, (short) globalGrandTotal, 0, (short) 1));

		for (int slotSubtotalindx = 0; slotSubtotalindx < slotSubTotalDetails.size(); slotSubtotalindx++) {
			cell3 = row3.createCell(subTotalCellIndex);
			cell3.setCellStyle(totalStyle1);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(slotSubTotalDetails.get(slotSubtotalindx).getTotal20());

			cell3 = row3.createCell(subTotalCellIndex + 1);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellStyle(totalStyle1);
			cell3.setCellValue(slotSubTotalDetails.get(slotSubtotalindx).getTota40());

			cell3 = row3.createCell(subTotalCellIndex + 2);
			cell3.setCellStyle(totalStyle1);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellValue(slotSubTotalDetails.get(slotSubtotalindx).getTotaltues());

			cell3 = row3.createCell(subTotalCellIndex + 3);
			cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell3.setCellStyle(totalStyle1);
			cell3.setCellValue(slotSubTotalDetails.get(slotSubtotalindx).getTotalweight());
			subTotalCellIndex = subTotalCellIndex + 4;
		}

		cell3 = row3.createCell(subTotalCellIndex);
		cell3.setCellStyle(totalStyle1);
		cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
		cell3.setCellValue(finaltotal20);

		cell3 = row3.createCell(subTotalCellIndex + 1);
		cell3.setCellStyle(totalStyle1);
		cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
		cell3.setCellValue(finaltotal40);

		cell3 = row3.createCell(subTotalCellIndex + 2);
		cell3.setCellStyle(totalStyle1);
		cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
		cell3.setCellValue(finaltotaltues);

		cell3 = row3.createCell(subTotalCellIndex + 3);
		cell3.setCellStyle(totalStyle1);
		cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
		cell3.setCellValue(finalweight);

		int grandTotalCellIndex = 2;
		int grandTotalRow = globalGrandTotal + 1;
		Row row4 = excelsheet.createRow((short) grandTotalRow);
		Cell cell4 = row4.createCell(0);
		cell4.setCellStyle(totalStyle);
		cell4.setCellValue("Grand Total");
		excelsheet.addMergedRegion(new CellRangeAddress((short) grandTotalRow, (short) grandTotalRow, 0, (short) 1));

		for (int slotGrandtotalindx = 0; slotGrandtotalindx < slotSubTotalDetails.size(); slotGrandtotalindx++) {
			cell4 = row4.createCell(grandTotalCellIndex);
			cell4.setCellStyle(totalStyle1);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(slotSubTotalDetails.get(slotGrandtotalindx).getTotal20());

			cell4 = row4.createCell(grandTotalCellIndex + 1);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellStyle(totalStyle1);
			cell4.setCellValue(slotSubTotalDetails.get(slotGrandtotalindx).getTota40());

			cell4 = row4.createCell(grandTotalCellIndex + 2);
			cell4.setCellStyle(totalStyle1);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellValue(slotSubTotalDetails.get(slotGrandtotalindx).getTotaltues());

			cell4 = row4.createCell(grandTotalCellIndex + 3);
			cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell4.setCellStyle(totalStyle1);
			cell4.setCellValue(slotSubTotalDetails.get(slotGrandtotalindx).getTotalweight());
			grandTotalCellIndex = grandTotalCellIndex + 4;
		}

		cell4 = row4.createCell(grandTotalCellIndex);
		cell4.setCellStyle(totalStyle1);
		cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
		cell4.setCellValue(finaltotal20);

		cell4 = row4.createCell(grandTotalCellIndex + 1);
		cell4.setCellStyle(totalStyle1);
		cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
		cell4.setCellValue(finaltotal40);

		cell4 = row4.createCell(grandTotalCellIndex + 2);
		cell4.setCellStyle(totalStyle1);
		cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
		cell4.setCellValue(finaltotaltues);

		cell4 = row4.createCell(grandTotalCellIndex + 3);
		cell4.setCellStyle(totalStyle1);
		cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
		cell4.setCellValue(finalweight);

	}

	private void writeExcel(XSSFWorkbook workbook, String fileName, String filepath) {
		String filename = filepath + "/" + fileName + ".xlsx";
		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(filename);
			workbook.write(fileOut);

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
	}

	private void writeExcel1(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		fileName = filePath + "/" + filePathName + ".xlsx";
		System.out.println("file name");
		System.out.println(fileName);
		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(fileName);
			System.out.println(fileName);
			workbook.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}

	}
	public String[] getStringSplit(String text) {
		String[] str = text.split(",");
		return str;
	}

	public String[] getStringSplit1(String text) {
		String[] str = text.split("-");
		return str;
	}

	private void commonMail(LoadingSummaryDTOBean objLoadingSummaryDTOBean, UserDetail userDetails, String message, String Subject) {

		final Email email = new Email();
		Iterator<LoadingSummaryBean> itq = objLoadingSummaryDTOBean.getListLoadingSummary().iterator();
		String emailids1 = "";

		// Kausalya (M022) added to the recipient list per business request -
		// auto-CC on every FLS Admin Unlocked / Admin Unlocked Approved /
		// Approved Loadings notification (all three subjects produced by
		// this commonMail method).
		emailids1 = commonMail + ",appsupport@marsaocean.com,kausalya@marsagrp.com";
		
		String from = userDetails.getEmail();
		if (from == null || "".equals(from)) {
			from = "appsupport@marsaocean.com";
		}
		if (emailids1 != null) {
			String[] to = getStringSplit(emailids1);
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			StringBuffer sbq = new StringBuffer();
			sbq.append("<html><body >");
			sbq.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='Blue'><b>" + "The following loadings are " + message + " by "
					+ userDetails.getUserId() + " at " + CommonExcelUtils.getCurrentTimeStamp() + " .</b></FONT></td></tr></TABLE><br> ");

			sbq.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' ><TR style='background-color: red;'><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>LOADING ID</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POD</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>SAILING DT.</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Customer</b></font></TD></tr>");
			boolean qflag = false;

			while (itq.hasNext()) {
				LoadingSummaryBean lsq = itq.next();
				if (lsq.getDefaultcheckBoxId()) {
					qflag = true;
					sbq.append("<tr>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getLoadingId() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objLoadingSummaryDTOBean.getVoyage()
							+ "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objLoadingSummaryDTOBean.getPol()
							+ "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getPod() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getSailingDate() + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getMloName() + "</font></TD>");
					sbq.append("</tr>");
				}

			}
			sbq.append("</table></body></html>");
			email.setBodyHtml(sbq.toString());
			email.setSubject("FLS " + Subject + " Loadings (MARSALINER) for : " + objLoadingSummaryDTOBean.getVoyage());
			try {
				if (qflag) {

					new Thread(new Runnable() {
						@Override
						public void run() {

							try {
								MailUtility.sendMail(email, "");
							} catch (Exception e) {

								e.printStackTrace();
							}

						}
					}).start();

				}
			} catch (Exception e) {
			}

		}

	}
	
	private void varianceMail(List<String> varianceList, UserDetail userDetails, String voyage) {

		final Email email = new Email();
		String from = "appsupport@marsaocean.com";
		String emailids1 = CommonExcelUtils.checkEmptyString(userDetails.getEmail());
		if (!emailids1.equals("")) {
			String[] to = getStringSplit(emailids1);
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			String cc[]=getStringSplit(commonMail);
			email.setBccEmailAddress(cc);
			StringBuffer sbq = new StringBuffer();
			sbq.append("<html><body >");
			sbq.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='Blue'><b>" + "The following loadings are Slot Variance. Please Upload Slot Message to avoid Variance.</b></FONT></td></tr></TABLE><br> ");

			sbq.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' ><TR style='background-color: red;'><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>LOADING ID</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POD</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Customer</b></font></TD></tr>");
			boolean qflag = false;

			for(String result:varianceList){
				qflag =true;
				String arraySl[]=result.split("~");
				
					sbq.append("<tr>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + arraySl[0]+ "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + arraySl[1]
							+ "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + arraySl[2]
							+ "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + arraySl[3] + "</font></TD>");
					sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + arraySl[4] + "</font></TD>");
					sbq.append("</tr>");
				}
			sbq.append("</TABLE> <br><br> "
					+"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='left'><FONT face=Verdana size=2>Thanks,</font> </td> </tr>"
					+ "<tr><td align='left'><FONT face=Verdana size=2>Team - Marsa Ocean</font> </td></tr></TABLE><br> ");
			sbq.append("</body></html>");
			email.setBodyHtml(sbq.toString());
			email.setSubject("FLS Slot Variance For Approved Loadings (MARSALINER) for : " + voyage);
			try {
				if (qflag) {

					new Thread(new Runnable() {
						@Override
						public void run() {

							try {
								MailUtility.sendMail(email, "");
							} catch (Exception e) {

								e.printStackTrace();
							}

						}
					}).start();

				}
			} catch (Exception e) {
			}

		}

	}

	@Override
	public List<LoadingSummaryCorrectionBean> requestForCorrection( LoadingSummaryCorrectionBean obj) throws SQLException {
		return objLoadingSummaryDAO.requestForCorrection(obj);
	}
	
	@Override
	public List<LoadingSummaryCorrectionBean> getPendingList(int limit, int offset, String formCode, String userId) {
		return objLoadingSummaryDAO.getPendingList(limit, offset, formCode, userId);
	}

	@Override
	public void excellexport(LoadingSummaryResultBean objWholeData, String filepath, LoadingSummaryCorrectionBean objValues) {
		try {

			XSSFWorkbook workbook = new XSSFWorkbook();

			/**
			 * Style For Focus on Header
			 */
			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);
			

			mainHeaderStyle.setFont(font);

			/**
			 * Style For Focus on SubHeader
			 */
			XSSFColor objColr=new XSSFColor(new java.awt.Color(66, 165, 245));
			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillForegroundColor(objColr);
			subHeaderStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);

			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			XSSFSheet excelsheet = workbook.createSheet("Correction Advice Report");
			setExcelMainHeader1(excelsheet, mainHeaderStyle);
			String fileName = "";
			if(objWholeData.getMessage().equalsIgnoreCase("ExcelDetail") ){
				setExcelSubHeaders(excelsheet, subHeaderStyle);
				objWholeData.setLforexcel(objLoadingSummaryDAO.requestForCorrection(objValues));
				setExcelRows(excelsheet, workbook, objWholeData, subHeaderStyle);
//				for (int i = 0; i < 53; i++) {
//					excelsheet.autoSizeColumn(i);
//			}
				fileName = "CorrectionAdviceDetail";
			}else{
				List<LoadingSummaryCorrectionBean> alLoadCorrectionBeans= objLoadingSummaryDAO.getRequestForCorrectDetls(objValues);
				setExcelCorrectionRows(excelsheet, workbook, alLoadCorrectionBeans, subHeaderStyle);
				for (int i = 0; i < 57; i++) {
					excelsheet.autoSizeColumn(i);
			}
				fileName = "CorrectionAdvice";
			}
			

//			String fileName = objWholeData != null ? "CorrectionAdviceDetail" : "CorrectionAdvice";
			

			writeExcel1(workbook, filepath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}

		
	}

	private void setExcelCorrectionRows(XSSFSheet excelsheet, XSSFWorkbook workbook, List<LoadingSummaryCorrectionBean> alLoadCorrectionBeans, XSSFCellStyle subHeaderStyle) {

		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font1.setFontHeightInPoints((short) 10);

		XSSFColor objColr = new XSSFColor(new java.awt.Color(182, 198, 202));
		XSSFCellStyle sub_my_style2 = workbook.createCellStyle();
		sub_my_style2.setFont(font1);
		sub_my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		sub_my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		sub_my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		sub_my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		sub_my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		sub_my_style2.setFillForegroundColor(objColr);
		sub_my_style2.setFillPattern(CellStyle.SOLID_FOREGROUND);

		/**
		 * Number Aligned
		 */
		Font font2 = workbook.createFont();
		font2.setFontHeight((short) 200);
		font2.setFontName("Arial");
		font2.setColor(HSSFColor.BLACK.index);
		font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font2.setFontHeightInPoints((short) 10);

		XSSFCellStyle sub_my_style3 = workbook.createCellStyle();
		sub_my_style3.setFont(font2);
		sub_my_style3.setWrapText(true);
		sub_my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		sub_my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		sub_my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
		sub_my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
		sub_my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		sub_my_style3.setFillForegroundColor(objColr);
		sub_my_style3.setFillPattern(CellStyle.SOLID_FOREGROUND);

		int tempfirstSubRow = 5;
		for (int rlist = 0; rlist < alLoadCorrectionBeans.size(); rlist++) {
			LoadingSummaryCorrectionBean objSubCorrect = alLoadCorrectionBeans.get(rlist);

			if (rlist == 0) {
				Row subHederrow = excelsheet.createRow(tempfirstSubRow++);
				subHederrow.setHeight((short) 350);
				int count1 = 0;

				Cell subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Correction Id");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Loading Id");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Invoice No");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Ref Loading");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Vessel ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Voyage");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Mlo");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Pol");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Pod");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Fpod");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Slot");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Sub Slot");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Stack");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Sailing Date");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("M20");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("M40");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("M45 ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("D20 ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("D40 ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("D45 ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("R20 ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("R40 ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("OOG20 ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("OOG40 ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("RI20 ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("RI40 ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("FLEXI-20 ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("FLEXI-40 ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("IMCO-20 ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("IMCO-40 ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("OOG SL");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("TOTAL ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("MH40 ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("DH40 ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("RH40 ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("DI20 ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("DI40 ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("DI45 ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("MI20 ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("MI40 ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("ODO20 ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("ODO40 ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("OOGI20 ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("OOGI40 ");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Wo No");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Special");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Shipment");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Billing Terms");
				
				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Requested By");
				
				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Requested Date");
				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Status");
				
				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Approved/Rejected By");
				
				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Approved/Rejected Date");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Cost");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Cost Type");

				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Department");
				
				subRowCell = subHederrow.createCell(count1++);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("CA Department");
				
				subRowCell = subHederrow.createCell(count1);
				subRowCell.setCellStyle(subHeaderStyle);
				subRowCell.setCellValue("Reason");
			}

			Row rowsg = excelsheet.createRow(tempfirstSubRow++);
			rowsg.setHeight((short) 350);
			int subcount = 0;

			Cell subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getCorrectionId());

			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getLoadingId());

			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getCorrectionInv());

			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getRefLoadingId());

			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getVessel());

			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getVoyage());

			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getMlo());

			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getPol());

			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getPod());

			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getFpod());

			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getSlotName());

			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getSubSlot());

			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getStack());

			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getSailingDate());

			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getM20());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getM40());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getM45());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getD20());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getD40());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getD45());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getR20());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getR40());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getOOG20());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getOOG40());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getrI20());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getrI40());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getFlexi20());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getFlexi20());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getIm20());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getIm40());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getOogslotLoss());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getTotalTeus());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getmH40());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getDH40());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getrH40());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getdI20());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getdI40());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getdI45());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getmI20());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getmI40());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getOdo20());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getOdo40());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getOogi20());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style3);
			subcell.setCellValue(objSubCorrect.getOogi40());

			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getWoNumber());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getSpecial());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getShipment());
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getBillingTerms());
			
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getCreatedBy());
			
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getCreatedDate());
			
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getStatus());
			
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getOperatedBy());
			
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getOperatedDt());

			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getCorrectionCost());

			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getCostType());

			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getDepartment());
			
			subcell = rowsg.createCell(subcount++);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getReqdepartment());
			
			subcell = rowsg.createCell(subcount);
			subcell.setCellStyle(sub_my_style2);
			subcell.setCellValue(objSubCorrect.getCorrectionReason());

		}
	}
	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, LoadingSummaryResultBean objWholeData, XSSFCellStyle subHeaderStyle) {
		List<LoadingSummaryCorrectionBean> lcontainerBean = objWholeData.getLforexcel();

		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			XSSFColor objColr=new XSSFColor(new java.awt.Color(182, 198, 202));
			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style2.setFillForegroundColor(objColr);
			my_style2.setFillPattern(CellStyle.SOLID_FOREGROUND);
			
			XSSFCellStyle sub_my_style2 = workbook.createCellStyle();
			sub_my_style2.setFont(font1);
			sub_my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			sub_my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			sub_my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			sub_my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			sub_my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			

			XSSFCellStyle merge_style = workbook.createCellStyle();
			Font fontmerge = workbook.createFont();
			fontmerge.setFontHeight((short) 200);
			fontmerge.setFontName("Arial");
			fontmerge.setColor(HSSFColor.BLACK.index);
			fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontmerge.setFontHeightInPoints((short) 10);
			my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
			merge_style.setFont(fontmerge);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style3.setFillForegroundColor(objColr);
			my_style3.setFillPattern(CellStyle.SOLID_FOREGROUND);
			
			XSSFCellStyle sub_my_style3 = workbook.createCellStyle();
			sub_my_style3.setFont(font2);
			sub_my_style3.setWrapText(true);
			sub_my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			sub_my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			sub_my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			sub_my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			sub_my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			
			/**
			 * Sub Total and Grand Total
			 */

			XSSFCellStyle totalStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			int rCount = 5;
			int firstSubRow=0,lastRow=0,tempfirstSubRow=0;

			for (int i = 0; i < lcontainerBean.size(); i++) {
				Row row = excelsheet.createRow(rCount++);
				int count = 0;
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getCorrectionId());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getLoadingId());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getCorrectionInv());

				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getVessel());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getVoyage());

				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getMlo());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getPol());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getPod());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getFpod());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getSlotName());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getSubSlot());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getStack());
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getSailingDate());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getM20());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getM40());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getM45());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getD20());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getD40());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getD45());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getR20());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getR40());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getOOG20());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getOOG40());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getrI20());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getrI40());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getFlexi20());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getFlexi20());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getIm20());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getIm40());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getOogslotLoss());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getTotalTeus());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getmH40());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getDH40());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getrH40());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getdI20());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getdI40());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getdI45());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getmI20());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getmI40());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getOdo20());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getOdo40());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getOogi20());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(lcontainerBean.get(i).getOogi40());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getWoNumber());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getSpecial());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getShipment());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getBillingTerms());
				
				my_style2.setWrapText(true);
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getCreatedBy());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getCreatedDate());
								
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getStatus());
				

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getOperatedBy());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getOperatedDt());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getDepartment());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getReqdepartment());
				
				my_style2.setWrapText(false);
				
				firstSubRow =rCount;
				if(lcontainerBean.get(i).getSubCorrectionReqList().size() > 0){
					int subfirstRow=0;
					tempfirstSubRow =firstSubRow;
					for(int subRlist=0;subRlist<lcontainerBean.get(i).getSubCorrectionReqList().size();subRlist++ ){
						LoadingSummaryCorrectionBean objSubCorrect=lcontainerBean.get(i).getSubCorrectionReqList().get(subRlist);
						subfirstRow =tempfirstSubRow;
if(subRlist == 0){
							
							Row subHederrow = excelsheet.createRow(tempfirstSubRow++);
							excelsheet.addMergedRegion(new CellRangeAddress(subfirstRow, subfirstRow , 0, 2));
							subHederrow.setHeight((short) 350);
							int count1 =3;
							
							Cell subRowCell = subHederrow.createCell(0);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("Ref Loading");
							
							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("Vessel ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("Voyage");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("Mlo");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("Pol");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("Pod");
							
							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("Fpod");
							
							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("Slot");
							
							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("Sub Slot");
							
							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("Stack");
						
							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("Sailing Date");
							
							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("M20");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("M40");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("M45 ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("D20 ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("D40 ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("D45 ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("R20 ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("R40 ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("OOG20 ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("OOG40 ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("RI20 ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("RI40 ");
							
							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("FLEXI-20 ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("FLEXI-40 ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("IMCO-20 ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("IMCO-40 ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("OOG SL");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("TOTAL ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("MH40 ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("DH40 ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("RH40 ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("DI20 ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("DI40 ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("DI45 ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("MI20 ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("MI40 ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("ODO20 ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("ODO40 ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("OOGI20 ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("OOGI40 ");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("Wo No");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("Special");
							
							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("Shipment");
							
							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("Billing Terms");

							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("Cost");
							
							subRowCell = subHederrow.createCell(count1++);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("Cost Type");
							
							excelsheet.addMergedRegion(new CellRangeAddress(subfirstRow, subfirstRow ,count1,count1 + 3 ));
							subRowCell = subHederrow.createCell(count1);
							subRowCell.setCellStyle(subHeaderStyle);
							subRowCell.setCellValue("Reason");
							
							
							subfirstRow =subfirstRow+1;
						}
						
						Row rowsg = excelsheet.createRow(tempfirstSubRow++);
						excelsheet.addMergedRegion(new CellRangeAddress(subfirstRow, subfirstRow , 0, 2));
						rowsg.setHeight((short) 350);
						int subcount =0;
						
						Cell subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style2);
						subcell.setCellValue(objSubCorrect.getRefLoadingId());
						
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style2);
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style2);
						
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style2);
						subcell.setCellValue(objSubCorrect.getVessel());

						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style2);
						subcell.setCellValue(objSubCorrect.getVoyage());

						
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style2);
						subcell.setCellValue(objSubCorrect.getMlo());
						
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style2);
						subcell.setCellValue(objSubCorrect.getPol());

						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style2);
						subcell.setCellValue(objSubCorrect.getPod());
						
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style2);
						subcell.setCellValue(objSubCorrect.getFpod());
						
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style2);
						subcell.setCellValue(objSubCorrect.getSlotName());
						
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style2);
						subcell.setCellValue(objSubCorrect.getSubSlot());
						
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style2);
						subcell.setCellValue(objSubCorrect.getStack());
						
						
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style2);
						subcell.setCellValue(objSubCorrect.getSailingDate());
						
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style2);
						subcell.setCellValue(objSubCorrect.getM20());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getM40());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getM45());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getD20());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getD40());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getD45());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getR20());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getR40());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getOOG20());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getOOG40());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getrI20());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getrI40());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getFlexi20());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getFlexi20());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getIm20());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getIm40());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getOogslotLoss());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getTotalTeus());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getmH40());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getDH40());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getrH40());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getdI20());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getdI40());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getdI45());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getmI20());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getmI40());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getOdo20());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getOdo40());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getOogi20());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style3);
						subcell.setCellValue(objSubCorrect.getOogi40());
						
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style2);
						subcell.setCellValue(objSubCorrect.getWoNumber());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style2);
						subcell.setCellValue(objSubCorrect.getSpecial());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style2);
						subcell.setCellValue(objSubCorrect.getShipment());
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style2);
						subcell.setCellValue(objSubCorrect.getBillingTerms());
						
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style2);
						subcell.setCellValue(objSubCorrect.getCorrectionCost());
						
						subcell = rowsg.createCell(subcount++);
						subcell.setCellStyle(sub_my_style2);
						subcell.setCellValue(objSubCorrect.getCostType());
										
						excelsheet.addMergedRegion(new CellRangeAddress(subfirstRow, subfirstRow ,subcount,subcount + 3 ));
						subcell = rowsg.createCell(subcount);
						subcell.setCellStyle(sub_my_style2);
						subcell.setCellValue(objSubCorrect.getCorrectionReason());
						
					}
					rCount =subfirstRow + 1;
					lastRow = rCount;
					excelsheet.groupRow(firstSubRow, lastRow);
					excelsheet.setRowGroupCollapsed(firstSubRow, true);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeader1(XSSFSheet excelsheet, XSSFCellStyle mainHeaderStyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 22));
		Cell cell = row.createCell(0);
		cell.setCellStyle(mainHeaderStyle);
		cell.setCellValue("Correction Advice Report");
		
	}

	private void setExcelSubHeaders(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
			int count = 0;
			Row row = excelsheet.createRow(4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Correction Id");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Loading Id");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice No");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Mlo");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pol");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pod");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Fpod");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Slot");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sub Slot");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Stack");
		
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sailing Date");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M45 ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D20 ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D40 ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D45 ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20 ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R40 ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG20 ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG40 ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI20 ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI40 ");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI-20 ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI-40 ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO-20 ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO-40 ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG SL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MH40 ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DH40 ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RH40 ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI20 ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI40 ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI45 ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MI20 ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MI40 ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ODO20 ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ODO40 ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOGI20 ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOGI40 ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Wo No");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Special");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Shipment");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Billing Terms");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Requested By");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Requested Date");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Status");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Approved/Rejected By");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Approved/Rejected Date");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Department");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CA Department");
			
	}

	private String checkValidation(List<LoadingSummaryCorrectionBean> listLoadingSummaryCorrectionBean,String voyage,int typeId) {
		String error="";
		String service = objbookingRequestDAO.getserviceBasedLocation(voyage);
		for(int i=0;i<listLoadingSummaryCorrectionBean.size();i++){
			if(i>0 && listLoadingSummaryCorrectionBean.get(i).isDefaultcheckBoxId() && !listLoadingSummaryCorrectionBean.get(i).getReference().equals("L") && !listLoadingSummaryCorrectionBean.get(i).getReference().equals("A")){
			int parentRowIndex=listLoadingSummaryCorrectionBean.get(i).getIndex();
			error +=checkValdaition(listLoadingSummaryCorrectionBean.get(i),service,typeId,Integer.toString(parentRowIndex), voyage);
			if(listLoadingSummaryCorrectionBean.get(i).getSubCorrectionReqList().size() > 0 && !listLoadingSummaryCorrectionBean.get(i).getSubCorrectionReqList().isEmpty()){
				for(int subIndex=0;subIndex<listLoadingSummaryCorrectionBean.get(i).getSubCorrectionReqList().size();subIndex++){
					int index =subIndex + 1;
					String subRowIndex= parentRowIndex + "-"+ index;
				error +=checkValdaition(listLoadingSummaryCorrectionBean.get(i).getSubCorrectionReqList().get(subIndex),service,0,subRowIndex, voyage);
				}
			}
		}
		}
			
		return error;
	}
	
	public String checkValdaition(LoadingSummaryCorrectionBean objvalidateCorrectionBean,String service,int type,String index, String voyageNo){
		String error="";
		String pol[] = null;
		String pod[] = null;
		boolean isStackLsit = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		//UserDetail usrdtl = userDetails;
		if(CommonExcelUtils.isEmpty(objvalidateCorrectionBean.getMlo().trim())){
			error +="Row " +index +" - Customer is Mandatory ! </br>";
		}
		if(CommonExcelUtils.isEmpty(objvalidateCorrectionBean.getPol().trim())){
			error +="Row " +index +" - POL is Mandatory ! </br>";
		}
		if(CommonExcelUtils.isEmpty(objvalidateCorrectionBean.getPod().trim())){
			error +="Row " +index +" - POD is Mandatory ! </br>";
		}
		if(CommonExcelUtils.isEmpty(objvalidateCorrectionBean.getFpod().trim())){
			error +="Row " +index +" - FPOD is Mandatory !</br>";
		}
		if(objvalidateCorrectionBean.getPol()!=null && !objvalidateCorrectionBean.getPol().isEmpty()){
			pol = objvalidateCorrectionBean.getPol().trim().split("-");
		}
		if(objvalidateCorrectionBean.getPod()!=null && !objvalidateCorrectionBean.getPod().isEmpty()){
			pod = objvalidateCorrectionBean.getPod().trim().split("-");
		}
		if(pol!=null && pod!=null && pol.length==2 && pod.length==2){
			if(Integer.parseInt(pol[0])>=Integer.parseInt(pod[0])){
				error +="Row " +index +" - POD SEQ should be greater than POL SEQ !</br>";	
			}
			if(Integer.parseInt(pol[0])==Integer.parseInt(pod[0]) && CommonExcelUtils.checkEmptyString(pol[1].trim()).equalsIgnoreCase(CommonExcelUtils.checkEmptyString(pod[1].trim()))){
				if(objvalidateCorrectionBean.getSpecial()!=null && objvalidateCorrectionBean.getSpecial().equals("ROB") && Integer.parseInt(pol[0])!=Integer.parseInt(pod[0])){
					//allowing same pol and POd with different sequence if special is null///
				}else if (Integer.parseInt(pol[0])==Integer.parseInt(pod[0])) {
					//allowing same pol and POd with different sequence if special is null///
				}else{
					error +="Row " +index +" - POL and POD Should not be same !</br>";
				}
			}
		}
		if(CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getPol().trim()).equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getPod().trim()))){
			if(objvalidateCorrectionBean.getSpecial()!=null && objvalidateCorrectionBean.getSpecial().equals("ROB") && Integer.parseInt(pol[0])!=Integer.parseInt(pod[0])){
				//allowing same pol and POd with different sequence if special is null///
			}else{
				error +="Row " +index +" - POL and POD Should not be same !</br>";				
			}
		}
		if(CommonExcelUtils.isEmpty(objvalidateCorrectionBean.getSlotId().trim())){
			error +="Row " +index +" - Slot is Mandatory !</br>";
		}
		if(CommonExcelUtils.isEmpty(objvalidateCorrectionBean.getSubSlotId().trim())){
			error +="Row " +index +" - Sub Slot is Mandatory !</br>";
		}
		
		if(CommonExcelUtils.convertStringToDouble(String.valueOf(objvalidateCorrectionBean.getCorrectionCost())) == 0 &&  type == 1 && !objvalidateCorrectionBean.getReference().equals("L") ){
			if(!CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getCostType()).equalsIgnoreCase("FOC")){
				error +="Row " +index+" - Correction Cost is Mandatory !</br>";	
			}
		}
		
		String mlo = CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getMlo().trim());
		if(mlo.equals("C00234")){
			mlo="HAP";
		}
		String slotName=CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSlotId()).trim().equals("BA1000") ? "MARSALINER" : "";
		String subSlotName=CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSubSlotId()).trim().equals("BA1000") ? "MARSALINER" : "";
		if ((objvalidateCorrectionBean.getWoNumber() == null || objvalidateCorrectionBean.getWoNumber().isEmpty())
				&& (BookingConstants.Duplicatevalidation.HAP.displayName().equals(mlo) || BookingConstants.Duplicatevalidation.HAPAGDXB.displayName().equals(mlo))
				&& BookingConstants.Duplicatevalidation.SSF_SLOT.displayName().equals(slotName.trim().toLowerCase())
				&& BookingConstants.Duplicatevalidation.SSF_SLOT.displayName().equals(subSlotName.trim().toLowerCase())) {
			error += "Row :" + index +" -Please enter  WO value <br>";
		}
		if( (objvalidateCorrectionBean.getWoNumber() == null || objvalidateCorrectionBean.getWoNumber().isEmpty()) && 
				service.equals("C0003") && (mlo.equalsIgnoreCase("C00148") || mlo.equalsIgnoreCase("C00133") || mlo.equalsIgnoreCase("C00042") || mlo.equalsIgnoreCase("C00044")) ){ //|| mlo.equalsIgnoreCase("C01280")
			error += "Row :" + index +" -Please enter  WO value <br>";
		}
		
		if (objvalidateCorrectionBean.getWoNumber() != null && !objvalidateCorrectionBean.getWoNumber().isEmpty() 
				&& !objvalidateCorrectionBean.getWoNumber().equalsIgnoreCase("TBA") && !objvalidateCorrectionBean.getWoNumber().equalsIgnoreCase("0") && !objvalidateCorrectionBean.getWoNumber().equalsIgnoreCase("1")
				&& (BookingConstants.Duplicatevalidation.HAP.displayName().equals(mlo) || BookingConstants.Duplicatevalidation.HAPAGDXB.displayName().equals(mlo))
				&& BookingConstants.Duplicatevalidation.SSF_SLOT.displayName().equals(slotName.trim().toLowerCase())
				&& BookingConstants.Duplicatevalidation.SSF_SLOT.displayName().equals(subSlotName.trim().toLowerCase())) {
			boolean validation = objLoadingSummaryDAO.checkWoNumberExist(objvalidateCorrectionBean.getWoNumber(), voyageNo);
			if(validation) {
				String voyageNoInn = objLoadingSummaryDAO.getWoNumberExistVoy(objvalidateCorrectionBean.getWoNumber(), voyageNo);
				 error += "Row :" +index+" - WO number already updated for the voyage ("+voyageNoInn+"), please verify. <br>";
			}
		}
		
//		if(mlo.equalsIgnoreCase("C00207") && objvalidateCorrectionBean.getWoNumber() != null && !objvalidateCorrectionBean.getWoNumber().isEmpty() && objvalidateCorrectionBean.getWoNumber().length()>21 ){
//			error += "Row :" + index +" -WO should not exceed 21 chars <br>";
//		}
		
		if (CommonExcelUtils.convertStringToDouble(String.valueOf(objvalidateCorrectionBean.getWeight())) == 0.0) {
//			error += "Row :" +index+" - Please enter Weight value <br>";
		}
		
		String polsplit[]=CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getPol()).split("-");
		String podsplit[]=CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getPod()).split("-");
		String fpodsplit[]=CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getFpod()).split("-");
		/*if (CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getStack()).equals("")
				&& (((polsplit[1].toUpperCase().contains("JEA") ) && (slotName.equals("MARSALINER") || slotName.equals("BA1000")) ) 
						|| ((!podsplit[0].toUpperCase().toString().equalsIgnoreCase(fpodsplit[0].toUpperCase().toString()) ) 
								&& (podsplit[0].toUpperCase().contains("JEA") ) && (slotName.equals("MARSALINER")  || slotName.equals("BA1000")) ))) {
			error += "Row :" + index + " Stack Should be manadatory <br>";
		}*/ 
		
		List<BookingRequest> stackLsit = objbookingRequestDAO.getstackAll();

		String stackCode = objvalidateCorrectionBean.getStack() != null ? objvalidateCorrectionBean.getStack().trim() : objvalidateCorrectionBean.getStack();
		if (!StringUtils.isEmpty(stackCode) && stackCode.endsWith(",")) {
			stackCode = stackCode.substring(0, stackCode.length() - 1);
			objvalidateCorrectionBean.setStack(stackCode);
		}
		if (!StringUtils.isEmpty(stackCode)) {
			String[] availStack = objvalidateCorrectionBean.getStack().split(",");
			for (String stack : availStack) {
				for (int stackid = 0; stackid < stackLsit.size(); stackid++) {
					if (stack.toUpperCase().equalsIgnoreCase(stackLsit.get(stackid).getStackCode())) {
						isStackLsit = true;
						break;
					} else {
						isStackLsit = false;
					}
				}
				if (!isStackLsit) {
					
					// Included for checking whether the stack is present in the booking, Since it has been deactivated in the system after the booking was created.
					
					boolean checkStack = objbookingRequestDAO.getstack_count(stack,objvalidateCorrectionBean.getBookdtlId());
					
					if(checkStack) {
						isStackLsit = true;
					}
					
					break;
				}
			}
			if (!isStackLsit) {
				error += "Row :" + index + " Stack is not matching in system. Please verify! <br>";
			}
		}
		
		if (CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getStack()).equals("") && ((polsplit[1].toUpperCase().contains("JEA") ) && (slotName.equals("MARSALINER") || slotName.equals("BA1000")) ) ) {
			error += "Row :" + index + " Stack Should be manadatory <br>";
		} 
		
		if(error.equals("")){
			if(!service.equals("C0003")){
				if(podsplit[1].equalsIgnoreCase(StringUtils.trimAllWhitespace(objvalidateCorrectionBean.getFpod()))){
					if(CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getStack()).equalsIgnoreCase("VERESK") && CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getShipment()).equalsIgnoreCase("FIFO")){
						error += "Row :" + index +" - Direct Booking is Not allowed <br>";
					}
				}
			}
		}

		if(service.equals("C0003") && CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSlotId().trim()).equals("BA1000") && CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getShipment().trim()).equals("")){
			if(!objvalidateCorrectionBean.getBillingTerms().equalsIgnoreCase("SWAP") && (slotName == "MARSALINER")){
			error += "Row :" + index +" - Shipment is Mandatory for Cust. and Slot: MARSALINER <br>";	
			}
		}
		
		if(CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getCorrectionReason()).trim().equals("") && type == 0 && !CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getReference()).equals("A")){
			error += "Row :" + index +" - Reason is Mandatory <br>";
		}
		
		int m20 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getM20());
		int m40 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getM40());
		int m45 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getM45());
		int d20 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getD20());
		int d40 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getD40());
		int d45 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getD45());
		int r20 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getR20());
		int r40 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getR40());
		int oog20 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getOOG20());
		int oog40 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getOOG40());
		int mh40 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getmH40());
		int dh40 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getDH40());
		int rh40 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getrH40());
		int di20 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getdI20());
		int di40 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getdI40());
		int ri20 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getrI20());
		int ri40 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getrI40());
		int di45 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getdI45());
		int mi20 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getmI20());
		int mi40 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getmI40());
		int odo20 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getOdo20());
		int odo40 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getOdo40());
		int oogi20 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getOogi20());
		int oogi40 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getOogi40());
		int oogsl = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getOogslotLoss());
		int flexi20 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getFlexi20());
		int flexi40 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getFlexi40());
		int im20 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getIm20());
		int im40 = CommonExcelUtils.convertStringToInt(objvalidateCorrectionBean.getIm40());
		int totTues = ((m20 + d20 + r20 + oog20 + oogsl + ri20 + flexi20 + im20) + ((m40 + m45 + d40 + d45 + r40 + oog40 + ri40 + flexi40 + im40) * 2));
			int tmi40 = m40+m45;
            if (mh40 > tmi40) {
                error += "Row :" + index +" - MH40 value should be less than or equal to the sum of M40 and M45! <br>";
            }
            int tDi40 = d40 + d45;
            if (dh40 > tDi40) {
            	error += "Row :" + index +" - DH40 value should be less than or equal to the sum of D40 and D45!  <br>";
            }
            if (rh40 > r40) {
            	error += "Row :" + index +" - RH40 value should be less than or equal to R4O! <br>";
            }
            if (di20 > d20) {
            	error +=  "Row :" + index +" - DI20 value should be less than or equal to D20! <br>";
            }
            if (di40 > d40) {
            	error +=  "Row :" + index +" - DI40 value should be less than or equal to the sum of D40 and D45! <br>";
            }
            if (di45 > d45) {
            	error +=  "Row :" + index +" - DI45 value should be less than or equal to the D45! <br>";
            }
            if (mi20 > m20) {
            	error +=   "Row :" + index +" - MI20 value should be less than or equal to M20! <br>";
            }
            if (mi40 > m40) {
            	error +=   "Row :" + index +" - MI40 value should be less than or equal to M40! <br>";
            }
            if (odo20 > d20) {
            	error +=   "Row :" + index +" - ODO20 value should be less than or equal to D20! <br>";
            }
            if (odo40 > d40) {
            	error +=  "Row :" + index +" - ODO40 value should be less than or equal to D40! <br>";
            }
            if (oogi20 > oog20) {
            	error +=  "Row :" + index +" - OOGI20 value should be less than or equal to OOG20! <br>";
            }
            if (oogi40 > oog40) {
            	error +=  "Row :" + index +" - OOGI40 value should be less than or equal to OOG40! <br>";
            }
            if (( oog20 == 0) && (oog40 == 0)) {
	            if (oogsl != 0 && !objvalidateCorrectionBean.getSpecial().equals("OVERWEIGHT UNITS") && !objvalidateCorrectionBean.getSpecial().equals("DAMAGED UNIT") && !objvalidateCorrectionBean.getSpecial().equals("REEFER+OOG")) {
	            	//if(!CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSpecial()).equalsIgnoreCase(BookingConstants.Special.HALF_HEIGHT.displayName())){
	            		error +=  "Row :" + index +" - Please enter values for OOG20 and OOG40 <br>";
	            	//}
	            }
            }	
            if (totTues == 0) {
//	            	error +=  "Row :" + index +" - Please enter Container values <br>";
	        }	
            
            if(service.equalsIgnoreCase("C0003") && CommonExcelUtils.convertStringToDouble(String.valueOf(objvalidateCorrectionBean.getWeight()))>0 && totTues>0 && objvalidateCorrectionBean.getWeight()/totTues>40){
            	error +=  "Row :" + index +" - Please enter the Weight in Metric Tons! <br>";
    		}
            
            if( (CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSlotId()).trim().equals("BA1000") ) && (flexi20>0 || flexi40>0) && !objvalidateCorrectionBean.getSpecial().matches("FLEXI GENERAL|FLEXI BASE OIL|FLEXI FURNACE OIL|FLEXI AROMATIC WHITE SPIRIT|FLEXI LINEAR ALKYL BENZENE|FLEXI BITUMEN|MESSAID CARGO")){
            	error +=  "Row :" + index +" - Please enter special as FLEXI Type ! <br>";
    		}
            
            if( (CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSlotId()).trim().equals("BA1000") ) && (flexi20>0 || flexi40>0) && !objvalidateCorrectionBean.getSpecial().matches("FLEXI GENERAL|FLEXI BASE OIL|FLEXI FURNACE OIL|FLEXI AROMATIC WHITE SPIRIT|FLEXI LINEAR ALKYL BENZENE|FLEXI BITUMEN|MESSAID CARGO")){
				if(!podsplit[1].equalsIgnoreCase(StringUtils.trimAllWhitespace(objvalidateCorrectionBean.getFpod()))){
					if(CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getStack()).equalsIgnoreCase("VERESK") && CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getShipment()).equalsIgnoreCase("FIFO")){
						error += "Row :" + index +" - Direct Booking is Not allowed <br>";
					}
				}
            }
            
			if(!podsplit[1].equalsIgnoreCase(StringUtils.trimAllWhitespace(objvalidateCorrectionBean.getFpod())) && (r20 > 0 || r40 > 0)){
				if (mi20 > 0 || mi40 > 0 || di20 > 0 || di40 > 0 || di45 > 0 || ri20 > 0 || ri40 > 0 || im20 > 0 || im40 > 0) {
					if (!CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSpecial()).matches("T/S REEFER AND IMCO")) {
						error += "Row :" + index +" - Special should be 'T/S REEFER AND IMCO' for T/S loading with REEFER & IMCO container <br>";
					}
				} else {
					if (!CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSpecial()).matches("T/S REEFER")) {
						error += "Row :" + index +" - Special should be 'T/S REEFER' for reefer container T/S loading <br>";
					}
				}
			}
			
			if (CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSpecial()).matches("BUNDLE")) {
				int ladenCount = d20 + (d40 * 2) + (d45 * 2);
				if (ladenCount == 0) {
					error += "Row :" + index + " For Special Bundle laden container should be entered. <br>";
				} else if (ladenCount != totTues) {
					error += "Row :" + index + " For Special Bundle only laden container should be entered. <br>";
				}
			}

			if(!podsplit[1].equalsIgnoreCase(StringUtils.trimAllWhitespace(objvalidateCorrectionBean.getFpod())) && (mi20 > 0 || mi40 > 0
					|| di20 > 0 || di40 > 0 || di45 > 0
					|| ri20 > 0 || ri40 > 0
					|| im20 > 0 || im40 > 0)){
				if (r20 > 0 || r40 > 0) {
					if (!CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSpecial()).matches("T/S REEFER AND IMCO")) {
						error += "Row :" + index +" - Special should be 'T/S REEFER AND IMCO' for T/S loading with REEFER & IMCO container <br>";
					}
				} else {
					if (!CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSpecial()).matches("T/S HAZ")) {
						error += "Row :" + index +" - Special should be 'T/S HAZ' for IMCO container T/S loading <br>";
					}
				}
			}
            
            if(objvalidateCorrectionBean.getSpecial().equalsIgnoreCase("JV TBL") && ( (!CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSubSlot()).trim().toUpperCase().matches("TWF|XPF|UFZ|C01224|C01225|C02182") && !CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSubSlotId() ).trim().toUpperCase().matches("TWF|XPF|UFZ|C01224|C01225|C02182")   ) 
					&& (!CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSlotName() ).trim().toUpperCase().matches("TWF|XPF|UFZ|C01224|C01225|C02182") &&  !CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSlotId() ).trim().toUpperCase().matches("C01224|C01225|C02182")) ) ){
				error += "Row :" + index + " JV TBL Special not applicable  for this loading <br>";
			}
            if (objvalidateCorrectionBean.getCorrectionId() != null && !objvalidateCorrectionBean.getCorrectionId().isEmpty()) {
    		Integer correctionStatus = objbookingRequestDAO.getCorrectionApprvStatus(objvalidateCorrectionBean.getCorrectionId());
            
            if(correctionStatus == 0 ){
				error += "Row :" + index + " Correction Already Approved! <br>";
			}
            }
            if( !userDetails.getUserId().matches("E046|E367|M001")  && objvalidateCorrectionBean.getBillingTerms().equalsIgnoreCase("Not to be Invoiced") ){
 				error += "Row :" + index + " Billing Terms 'Not To Be Invoiced' is not Allowed to enter <br>";
            }
            return error;
	}
	
	private String checkDptValidation(List<LoadingSummaryCorrectionBean> listLoadingSummaryCorrectionBean,String voyage) {
		String error="";
		String service = objbookingRequestDAO.getserviceBasedLocation(voyage);
		if(!service.equals("C0003"))
		for(int i=0;i<listLoadingSummaryCorrectionBean.size();i++){
			int parentRowIndex=listLoadingSummaryCorrectionBean.get(i).getIndex();
			if(CommonExcelUtils.checkEmptyString(listLoadingSummaryCorrectionBean.get(i).getDepartment()).equals("") && listLoadingSummaryCorrectionBean.get(i).getReference().equals("A")){
				error +=  "Row :" + parentRowIndex ++ +" - Please Select Department <br>";
			}
		}
		return error;
	}
	
	public String checkValdaitionofLoadings(List<LoadingSummaryBean> loadList,UserDetail usrdtl, String ownActivityType, String voyageNo){
		String error="";
		String pol[] = null;
		String pod[] = null;
		int index =1;
		boolean isStackLsit = false;

		List<BookingRequest> stackLsit = objbookingRequestDAO.getstackAll();
		
		for (LoadingSummaryBean objvalidateCorrectionBean : loadList) {
			if (ownActivityType.matches("A0001|A0003") && (objvalidateCorrectionBean.getVoyage() != null && !objvalidateCorrectionBean.getVoyage().isEmpty())) {
				ownActivityType = objbookingRequestDAO.getVoyageActivityOwn(objvalidateCorrectionBean.getVoyage());
			}
			if (CommonExcelUtils.isEmpty(objvalidateCorrectionBean.getMlo().trim())) {
				error += "Row " + index + " - Customer is Mandatory ! </br>";
			}
			if (CommonExcelUtils.isEmpty(objvalidateCorrectionBean.getPol().trim())) {
				error += "Row " + index + " - POL is Mandatory ! </br>";
			}
			if (CommonExcelUtils.isEmpty(objvalidateCorrectionBean.getPod().trim())) {
				error += "Row " + index + " - POD is Mandatory ! </br>";
			}
			if (CommonExcelUtils.isEmpty(objvalidateCorrectionBean.getFpod().trim())) {
				error += "Row " + index + " - FPOD is Mandatory !</br>";
			}
			if (objvalidateCorrectionBean.getPol() != null && !objvalidateCorrectionBean.getPol().isEmpty()) {
				pol = objvalidateCorrectionBean.getPol().trim().split("-");
			}
			if (objvalidateCorrectionBean.getPod() != null && !objvalidateCorrectionBean.getPod().isEmpty()) {
				pod = objvalidateCorrectionBean.getPod().trim().split("-");
			}
			if (pol != null && pod != null && pol.length == 2 && pod.length == 2) {
				if (Integer.parseInt(pol[0]) >= Integer.parseInt(pod[0])) {
					error += "Row " + index + " - POD SEQ should be greater than POL SEQ !</br>";
				}
				if (Integer.parseInt(pol[0])==Integer.parseInt(pod[0]) && CommonExcelUtils.checkEmptyString(pol[1].trim()).equalsIgnoreCase(CommonExcelUtils.checkEmptyString(pod[1].trim()))) {
					if(objvalidateCorrectionBean.getSpecial()!=null && objvalidateCorrectionBean.getSpecial().equals("ROB") && Integer.parseInt(pol[0])!=Integer.parseInt(pod[0])){
						//allowing same pol and POd with different sequence if special is null///
					}else if (Integer.parseInt(pol[0])==Integer.parseInt(pod[0])) {
						//allowing same pol and POd with different sequence if special is null///
					}else{
						error +="Row " +index +" - POL and POD Should not be same !</br>";
					}
				}
			}
			if (CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getPol().trim()).equalsIgnoreCase(
					CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getPod().trim()))) {
				if(objvalidateCorrectionBean.getSpecial()!=null && objvalidateCorrectionBean.getSpecial().equals("ROB") && Integer.parseInt(pol[0])!=Integer.parseInt(pod[0])){
					//allowing same pol and POd with different sequence if special is null///
				}else{
					error +="Row " +index +" - POL and POD Should not be same !</br>";				
				}
			}
			if (CommonExcelUtils.isEmpty(objvalidateCorrectionBean.getSlotId().trim())) {
				error += "Row " + index + " - Slot is Mandatory !</br>";
			}

			if (!CommonExcelUtils.isEmpty(objvalidateCorrectionBean.getSlotId().trim())) {
				if (ownActivityType.matches("A0001") && (!objvalidateCorrectionBean.getSlotId().trim().equalsIgnoreCase("BA1000"))) {
					error += "Row :" + index + " This Slot is not allowed for the voyage activity type OWN OPERATING SHIPS <br>";					
				}
				if (ownActivityType.matches("A0003") && (!objvalidateCorrectionBean.getSlotId().trim().equalsIgnoreCase("BA1000"))) {
					error += "Row :" + index + " This Slot is not allowed for the voyage activity type SLOT PURCHASE OPERATIONS <br>";					
				}
			}
			
			if (CommonExcelUtils.isEmpty(objvalidateCorrectionBean.getSubSlotId().trim())) {
				error += "Row " + index + " - Sub Slot is Mandatory !</br>";
			}

			String mlo = CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getMlo().trim());
			if (mlo.equals("C00234")) {
				mlo = "HAP";
			}
			String slotName = CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSlotId()).trim().equals("BA1000") ? "MARSALINER" : "";
			String subSlotName = CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSubSlotId()).trim().equals("BA1000") ? "MARSALINER" : "";
			if ((objvalidateCorrectionBean.getWoNumber() == null || objvalidateCorrectionBean.getWoNumber().isEmpty())
					&& (BookingConstants.Duplicatevalidation.HAP.displayName().equals(mlo) || BookingConstants.Duplicatevalidation.HAPAGDXB.displayName().equals(mlo))
					&& BookingConstants.Duplicatevalidation.SSF_SLOT.displayName().equals(slotName.trim().toLowerCase())
					&& BookingConstants.Duplicatevalidation.SSF_SLOT.displayName().equals(subSlotName.trim().toLowerCase())) {
				error += "Row :" + index + " -Please enter  WO value <br>";
			}

			if (CommonExcelUtils.convertStringToDouble(String.valueOf(objvalidateCorrectionBean.getWeight())) == 0.0) {
				 error += "Row :" +index+" - Please enter Weight value <br>";
			}
			
			if (objvalidateCorrectionBean.getWoNumber() != null && !objvalidateCorrectionBean.getWoNumber().isEmpty() 
					&& !objvalidateCorrectionBean.getWoNumber().equalsIgnoreCase("TBA") && !objvalidateCorrectionBean.getWoNumber().equalsIgnoreCase("0") && !objvalidateCorrectionBean.getWoNumber().equalsIgnoreCase("1")
					&& (BookingConstants.Duplicatevalidation.HAP.displayName().equals(mlo) || BookingConstants.Duplicatevalidation.HAPAGDXB.displayName().equals(mlo))
					&& BookingConstants.Duplicatevalidation.SSF_SLOT.displayName().equals(slotName.trim().toLowerCase())
					&& BookingConstants.Duplicatevalidation.SSF_SLOT.displayName().equals(subSlotName.trim().toLowerCase())) {
				boolean validation = objLoadingSummaryDAO.checkWoNumberExist(objvalidateCorrectionBean.getWoNumber(), voyageNo);
				if(validation) {
					String voyageNoInn = objLoadingSummaryDAO.getWoNumberExistVoy(objvalidateCorrectionBean.getWoNumber(), voyageNo);
					 error += "Row :" +index+" - WO number already updated for the voyage ("+voyageNoInn+"), please verify. <br>";
				}
			}

//			if(mlo.equals("C00207") && objvalidateCorrectionBean.getWoNumber() != null && !objvalidateCorrectionBean.getWoNumber().isEmpty() && objvalidateCorrectionBean.getWoNumber().length()>21 ){
//				error += "Row :" + index +" -WO should not exceed 21 chars <br>";
//			}
			String polsplit[] = CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getPol()).split("-");
			String podsplit[] = CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getPod()).split("-");
			String fpodsplit[] = CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getFpod()).split("-");
			/*if (CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getStack()).equals("")
					&& (((polsplit[1].toUpperCase().contains("JEA") ) && (slotName.equals("MARSALINER") || slotName.equals("BA1000")) ) 
							|| ((!podsplit[0].toUpperCase().toString().equalsIgnoreCase(fpodsplit[0].toUpperCase().toString()) ) 
									&& (podsplit[0].toUpperCase().contains("JEA") ) && (slotName.equals("MARSALINER")  || slotName.equals("BA1000")) ))) {
				error += "Row :" + index + " Stack Should be manadatory <br>";
			}*/
			if (CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getStack()).equals("") && ((polsplit[1].toUpperCase().contains("JEA") ) && (slotName.equals("MARSALINER") || slotName.equals("BA1000")) )) {
				error += "Row :" + index + " Stack Should be manadatory <br>";
			} else if (!StringUtils.isEmpty(objvalidateCorrectionBean.getStack())) {
				String[] availStack = objvalidateCorrectionBean.getStack().split(",");
				for (String stack : availStack) {
					for (int stackid = 0; stackid < stackLsit.size(); stackid++) {
						if (stack.toUpperCase().trim().equalsIgnoreCase(stackLsit.get(stackid).getStackCode())) {
							isStackLsit = true;
							break;
						} else {
							isStackLsit = false;
						}
					}
					if (!isStackLsit) {
						
						// Included for checking whether the stack is present in the booking, Since it has been deactivated in the system after the booking was created.
						
						boolean checkStack = objbookingRequestDAO.getstack_count(stack,objvalidateCorrectionBean.getBookDetailId());
						
						if(checkStack) {
							isStackLsit = true;
						}else {
						error += "Row :" + index + " Stack Not Available in System!<br>";
						}
						break;
					}
				}

			}

			int m20 = objvalidateCorrectionBean.getM20();
			int m40 = objvalidateCorrectionBean.getM40();
			int m45 = objvalidateCorrectionBean.getM45();
			int d20 = objvalidateCorrectionBean.getD20();
			int d40 = objvalidateCorrectionBean.getD40();
			int d45 = objvalidateCorrectionBean.getD45();
			int r20 = objvalidateCorrectionBean.getR20();
			int r40 = objvalidateCorrectionBean.getR40();
			int oog20 = objvalidateCorrectionBean.getOOG20();
			int oog40 = objvalidateCorrectionBean.getOOG40();
			int mh40 = objvalidateCorrectionBean.getmH40();
			int dh40 = objvalidateCorrectionBean.getDH40();
			int rh40 = objvalidateCorrectionBean.getrH40();
			int di20 = objvalidateCorrectionBean.getdI20();
			int di40 = objvalidateCorrectionBean.getdI40();
			int ri20 = objvalidateCorrectionBean.getrI20();
			int ri40 = objvalidateCorrectionBean.getrI40();
			int di45 = objvalidateCorrectionBean.getdI45();
			int mi20 = objvalidateCorrectionBean.getmI20();
			int mi40 = objvalidateCorrectionBean.getmI40();
			int odo20 = objvalidateCorrectionBean.getOdo20();
			int odo40 = objvalidateCorrectionBean.getOdo40();
			int oogi20 = objvalidateCorrectionBean.getOogi20();
			int oogi40 = objvalidateCorrectionBean.getOogi40();
			int oogsl = objvalidateCorrectionBean.getOogslotLoss();
			int flexi20 = objvalidateCorrectionBean.getFlexi20();
			int flexi40 = objvalidateCorrectionBean.getFlexi40();
			int im20 = objvalidateCorrectionBean.getIm20();
			int im40 = objvalidateCorrectionBean.getIm40();
			int totTues = ((m20 + d20 + r20 + oog20 + oogsl + ri20 + flexi20 + im20) + ((m40 + m45 + d40 + d45 + r40 + oog40 + ri40 + flexi40 + im40) * 2));
			int tmi40 = m40 + m45;
			if (mh40 > tmi40) {
				error += "Row :" + index + " - MH40 value should be less than or equal to the sum of M40 and M45! <br>";
			}
			int tDi40 = d40 + d45;
			if (dh40 > tDi40) {
				error += "Row :" + index + " - DH40 value should be less than or equal to the sum of D40 and D45!  <br>";
			}
			if (rh40 > r40) {
				error += "Row :" + index + " - RH40 value should be less than or equal to R4O! <br>";
			}
			if (di20 > d20) {
				error += "Row :" + index + " - DI20 value should be less than or equal to D20! <br>";
			}
			if (di40 > d40) {
				error += "Row :" + index + " - DI40 value should be less than or equal to the sum of D40 and D45! <br>";
			}
			if (di45 > d45) {
				error += "Row :" + index + " - DI45 value should be less than or equal to the D45! <br>";
			}
			if (mi20 > m20) {
				error += "Row :" + index + " - MI20 value should be less than or equal to M20! <br>";
			}
			if (mi40 > m40) {
				error += "Row :" + index + " - MI40 value should be less than or equal to M40! <br>";
			}
			if (odo20 > d20) {
				error += "Row :" + index + " - ODO20 value should be less than or equal to D20! <br>";
			}
			if (odo40 > d40) {
				error += "Row :" + index + " - ODO40 value should be less than or equal to D40! <br>";
			}
			if (oogi20 > oog20) {
				error += "Row :" + index + " - OOGI20 value should be less than or equal to OOG20! <br>";
			}
			if (oogi40 > oog40) {
				error += "Row :" + index + " - OOGI40 value should be less than or equal to OOG40! <br>";
			}
			if ((oog20 == 0) && (oog40 == 0)) {
				if (oogsl != 0 && !objvalidateCorrectionBean.getSpecial().equals("OVERWEIGHT UNITS") && !objvalidateCorrectionBean.getSpecial().equals("DAMAGED UNIT") && !objvalidateCorrectionBean.getSpecial().equals("REEFER+OOG")) {
					// if(!CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSpecial()).equalsIgnoreCase(BookingConstants.Special.HALF_HEIGHT.displayName())){
					error += "Row :" + index + " - Please enter values for OOG20 and OOG40 <br>";
					// }
				}
			}
			if(oogsl==0){
				if ((oog20 > 0) || (oog40 > 0) && !CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSpecial()).matches("DAMAGED UNIT")) {
					error += "Row :" + index + " - Please enter slot loss value<br>";
				}
			}
			if (totTues == 0) {
				// error += "Row :" + index
				// +" - Please enter Container values <br>";
			}

			if( (CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSlotId()).trim().equals("BA1000")) && (flexi20>0 || flexi40>0) && !objvalidateCorrectionBean.getSpecial().matches("FLEXI GENERAL|FLEXI BASE OIL|FLEXI FURNACE OIL|FLEXI AROMATIC WHITE SPIRIT|FLEXI LINEAR ALKYL BENZENE|FLEXI BITUMEN|MESSAID CARGO") ){
				error += "Row :" + index + " - Please enter special as FLEXI Type <br>";
			}

			String podTemp= "";
			if (podsplit.length > 1) {
				podTemp = podsplit[1];
			} else {
				podTemp = podsplit[0];
			}
			if(!podTemp.equalsIgnoreCase(StringUtils.trimAllWhitespace(objvalidateCorrectionBean.getFpod())) && (r20 > 0 || r40 > 0)){
				if (mi20 > 0 || mi40 > 0 || di20 > 0 || di40 > 0 || di45 > 0 || ri20 > 0 || ri40 > 0 || im20 > 0 || im40 > 0) {
					if (!CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSpecial()).matches("T/S REEFER AND IMCO")) {
						error += "Row :" + index +" - Special should be 'T/S REEFER AND IMCO' for T/S loading with REEFER & IMCO container <br>";
					}					
				} else {
					if (!CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSpecial()).matches("T/S REEFER")) {
						error += "Row :" + index +" - Special should be 'T/S REEFER' for reefer container T/S loading <br>";
					}
				}
			}
			
			if (CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSpecial()).matches("BUNDLE")) {
				int ladenCount = d20 + (d40 * 2) + (d45 * 2);
				if (ladenCount == 0) {
					error += "Row :" + index + " For Special Bundle laden container should be entered. <br>";
				} else if (ladenCount != totTues) {
					error += "Row :" + index + " For Special Bundle only laden container should be entered. <br>";
				}
			}

			if(!StringUtils.trimAllWhitespace(podTemp).equalsIgnoreCase(StringUtils.trimAllWhitespace(objvalidateCorrectionBean.getFpod())) && (mi20 > 0 || mi40 > 0
					|| di20 > 0 || di40 > 0 || di45 > 0
					|| ri20 > 0 || ri40 > 0
					|| im20 > 0 || im40 > 0)){
				if (r20 > 0 || r40 > 0) {
					if (!CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSpecial()).matches("T/S REEFER AND IMCO")) {
						error += "Row :" + index +" - Special should be 'T/S REEFER AND IMCO' for T/S loading with REEFER & IMCO container <br>";
					}					
				} else {
					if (!CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSpecial()).matches("T/S HAZ")) {
						error += "Row :" + index +" - Special should be 'T/S HAZ' for IMCO container T/S loading <br>";
					}	
				}
			}
			
			if(CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSpecial()).matches("T/S ON CUSTOMER ACCOUNT") ){
				if(mlo.equalsIgnoreCase("C00039") && objvalidateCorrectionBean.getPol().matches("ADANI|IMICT") && objvalidateCorrectionBean.getPod().matches("JEA") && objvalidateCorrectionBean.getFpod().matches("SASCT|NCT|SARGT|SAJED") ){
				}else if(mlo.equalsIgnoreCase("C00592")){
				}else{
					error += "Row :" + index + " Special not allowed for this booking!<br>";
				}
			}
			if(objvalidateCorrectionBean.getSpecial().equalsIgnoreCase("JV TBL") && ( (!CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSubSlot()).trim().toUpperCase().matches("TWF|XPF|UFZ|C01224|C01225|C02182") && !CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSubSlotId() ).trim().toUpperCase().matches("TWF|XPF|UFZ|C01224|C01225|C02182")   ) 
					&& (!CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSlotName() ).trim().toUpperCase().matches("TWF|XPF|UFZ|C01224|C01225|C02182") &&  !CommonExcelUtils.checkEmptyString(objvalidateCorrectionBean.getSlotId() ).trim().toUpperCase().matches("C01224|C01225|C02182")) ) ){
				error += "Row :" + index + " JV TBL Special not applicable  for this loading <br>";
			}
			
			////For prior loading customer proforma invoice should be created and allocated for receipts to allow for loading add///
			Boolean isProformallocated = objLoadingSummaryDAO.isProformaAllocated(objvalidateCorrectionBean.getBookDetailId() );
			if(isProformallocated==false) {
				error += "Row :" + index + " Prior Loading Customer is not allocated for this loading <br>";
			}
//			if( !usrdtl.getUserId().matches("E046|E367|M001")  && objvalidateCorrectionBean.getBillingTerms().equalsIgnoreCase("Not to be Invoiced") ){
//				error += "Row :" + index + " Billing Terms 'Not To Be Invoiced' is not Allowed to enter <br>";
//			}
			index++;
		}
            return error;
	}
	@Override
	public List<SelectivityBean> getMloPayerList(String mlo, String poldtl,String poddtl, String loadingID) {
		// TODO Auto-generated method stub
		return objLoadingSummaryDAO.getMloPayerList(mlo,poldtl,poddtl,loadingID);
	}

	@Override
	public List<LoadingSummaryBean> getAllPol(String formCode) {
		return objLoadingSummaryDAO.getAllPol(formCode);
	}

	@Override
	public List<LoadingSummaryBean> getVoyage(String vesselId, String formCode) {
		return objLoadingSummaryDAO.getVoyage(vesselId,formCode);
	}

	/*@Override
	public String uploadFile(MultipartFile file) {
		String alertMsg = "";
		@SuppressWarnings("unused")
		boolean isDeleted = false;
		final String slotConstants="BA1000";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String fileName = file.getOriginalFilename();
			Sheet sheet = null;
			StringBuffer sb = new StringBuffer();
			if (fileName.endsWith("xlsx")) {
				XSSFWorkbook wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.endsWith("xls")) {
				HSSFWorkbook wb_hssf = new HSSFWorkbook(file.getInputStream());
				sheet = wb_hssf.getSheetAt(0);
			}
			LoadingSummaryBean objLoadingSummaryBean = new LoadingSummaryBean();
			String voyageCode = "";
			String sailingDate = "";
			
			HSSFRow voyagecode = (HSSFRow) sheet.getRow(1);
			Cell voyagecodecel = voyagecode.getCell(2);
			if (voyagecodecel == null) {
				alertMsg = "Voyage is empty. Excel file cannot be uploaded.";
				return alertMsg;
			} else if (voyagecodecel.getCellType() == 1) {
				voyageCode = CommonExcelUtils.checkEmptyString(voyagecodecel.getStringCellValue()).trim();
				objLoadingSummaryBean.setVoyage(voyageCode);
			} else if (voyagecodecel.getCellType() == 0) {
				alertMsg = "Voyage Should be Text. Excel file cannot be uploaded.";
				return alertMsg;
			} else {
				alertMsg = "Voyage  Format is Wrong. Excel file cannot be uploaded.";
				return alertMsg;
			}
			
			if(objLoadingSummaryBean.getVoyage().equals("")){
				alertMsg = "Voyage Should be not empty. Excel file cannot be uploaded.";
				return alertMsg;
			}

			HSSFRow sailingDte = (HSSFRow) sheet.getRow(2);
			Cell sailingdat = sailingDte.getCell(2);
			if (sailingdat == null) {
				alertMsg = "Sector is empty. Excel file cannot be uploaded.";
				return alertMsg;
			} else if (sailingdat.getCellType() == 1) {
				sailingDate = CommonExcelUtils.checkEmptyString(sailingdat.getStringCellValue()).trim();
			} else if (sailingdat.getCellType() == 0) {
				alertMsg = "Sector Should be Text. Excel file cannot be uploaded.";
				return alertMsg;
			} else {
				alertMsg = "Sector  Format is Wrong. Excel file cannot be uploaded.";
				return alertMsg;
			}

			
			String service=objbookingRequestDAO.getserviceBasedLocation(voyageCode);
			HashMap<String, String> mloMap = new HashMap<String, String>();
			HashMap<String, String> stackmap = new HashMap<String, String>();
			HashMap<String, String> slotMap = new HashMap<String, String>();
			HashMap<String, String> subSlotMap = new HashMap<String, String>();
			HashMap<String, String> polMap = new HashMap<String, String>();
			HashMap<String, String> polSeqMap = new HashMap<String, String>();
			HashMap<String, String> polWSeqMap = new HashMap<String, String>();
			HashMap<String, String> podMap = new HashMap<String, String>();
			HashMap<String, String> podWSeqMap = new HashMap<String, String>();
			HashMap<String, String> podSeqMap = new HashMap<String, String>();
			List<HashMap<String, String>> polList = new ArrayList<HashMap<String, String>>();
			List<HashMap<String, String>> podList = new ArrayList<HashMap<String, String>>();
			
			polList = objbookingRequestDAO.getPort("", voyageCode);
			podList = objbookingRequestDAO.getPodPort("", voyageCode);
			
			TranshipmentBookingResultBean resultBean = new TranshipmentBookingResultBean();
			resultBean = transhipmentDAO.getfpod(userDetails.isAgent(), userDetails.getUserPortStr());
			List<TranshipmentBookingHeader> fpodList = resultBean.getFpodList();
			mloMap = objbookingRequestDAO.getCustomer();
			stackmap = objbookingRequestDAO.getStack();
			
			if (polList.size() == 0 || podList.size() == 0) {
				alertMsg = "Pol or Pod is Not available. Excel file cannot be uploaded.";
				return alertMsg;
			}else{
				polMap = polList.get(0);
				polSeqMap = polList.get(1);
				polWSeqMap = polList.get(2);
				
				podMap = podList.get(0);
				podSeqMap = podList.get(1);
				podWSeqMap = podList.get(2);
			}
			
			slotMap = objbookingRequestDAO.getSlot();
			subSlotMap = objbookingRequestDAO.getsubSlot();

			List<LoadingSummaryBean> detailList = new ArrayList<LoadingSummaryBean>();
			for (int rowCount = 5 ; rowCount <= sheet.getLastRowNum(); rowCount++) {
				LoadingSummaryBean bean = new LoadingSummaryBean();
				HSSFRow row = (HSSFRow) sheet.getRow(rowCount);
				int rownnum = rowCount + 1;
				if (row != null && row.getCell(0)!=null  && row.getCell(2)!=null) {
					
					Cell mlocell = row.getCell(0);
					if (mlocell == null) {
						alertMsg = "Row " + rownnum + "-"+" MLO is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (mlocell.getCellType() == 1) {
						String mlo = CommonExcelUtils.checkEmptyString(mlocell.getStringCellValue()).trim();
						if (CommonExcelUtils.isEmpty(mloMap.get(mlo))) {
							sb.append("Row " + rownnum + "-" + mlo + " MLO not in system");
							sb.append("<br>");
						} else {
							bean.setMlo(mloMap.get(mlo));
							bean.setMloName(mlo);
						}
					} else {
						alertMsg = "Row " + rownnum + "-"+"MLO  Cell Format Should be Text. Excel file cannot be uploaded.";
						return alertMsg;
					}

					String polseq = "",pol="";
					Cell polcell = row.getCell(2);
					if (polcell == null) {
						alertMsg = "Row " + rownnum + "-"+"POL is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (polcell.getCellType() == 1) {
						pol = CommonExcelUtils.checkEmptyString(polcell.getStringCellValue()).trim();
						if (CommonExcelUtils.isEmpty(polMap.get(pol))) {
							sb.append("Row " + rownnum + "-" + pol + " POL not in system");
							sb.append("<br>");
						} else {
							bean.setPol(pol);
						}
					}  else {
						alertMsg = "Row " + rownnum + "-"+"POL  Format Should be Text. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell polseqcell = row.getCell(3);
					if (polseqcell == null) {
						alertMsg = "Row " + rownnum + "-"+"POL SEQ is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (polseqcell.getCellType() == 1) {
						polseq = CommonExcelUtils.checkEmptyString(polseqcell.getStringCellValue()).trim();
						if (CommonExcelUtils.isEmpty(polSeqMap.get(polseq))) {
							sb.append("Row " + rownnum + "-" + polseq + " POL SEQ not in system");
							sb.append("<br>");
						}
						bean.setPortSequence(polseq);
					} else if (polseqcell.getCellType() == 0) {
						polseq = String.valueOf(polseqcell.getNumericCellValue());
						if (CommonExcelUtils.isEmpty(polSeqMap.get(polseq))) {
							sb.append("Row " + rownnum + "-" + polseq + " POL SEQ not in system");
							sb.append("<br>");
						}
						bean.setPortSequence(polseq);
					} else {
						alertMsg = "Row " + rownnum + "-"+"POL SEQ  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					if (!pol.isEmpty() && !polseq.isEmpty()) {
						if (!CommonExcelUtils.checkEmptyString(polWSeqMap.get(polseq)).trim().equalsIgnoreCase(pol.trim())) {
							sb.append("Row " + rownnum + "-" + pol + " Port Seq " + polseq + " is Wrong");
							sb.append("<br>");
						}
					}

					String podseq = "",pod="";
					
					Cell podcell = row.getCell(4);
					if (podcell == null) {
						alertMsg = "Row " + rownnum + "-"+"POD is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (podcell.getCellType() == 1) {
						pod = CommonExcelUtils.checkEmptyString(podcell.getStringCellValue()).trim();
						if (CommonExcelUtils.isEmpty(podMap.get(pod))) {
							sb.append("Row " + rownnum + "-" + pod + " POD not in system");
							sb.append("<br>");
						} else {
							bean.setPod(pod);
						}
					}else {
						alertMsg = "Row " + rownnum + "-"+"POD  Format Should  be Text. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell podseqcell = row.getCell(5);
					if (podseqcell == null) {
						alertMsg = "Row " + rownnum + "-"+"POD SEQ is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (podseqcell.getCellType() == 1) {
						podseq = CommonExcelUtils.checkEmptyString(podseqcell.getStringCellValue()).trim();
						if (CommonExcelUtils.isEmpty(podSeqMap.get(podseq))) {
							sb.append("Row " + rownnum + "-" + podseq + " POD SEQ not in system");
							sb.append("<br>");
						} else {
							bean.setPodSequence(podseq);
						}
					} else if (podseqcell.getCellType() == 0) {
						podseq = CommonExcelUtils.checkEmptyString(String.valueOf(podseqcell.getNumericCellValue())).trim();
						if (CommonExcelUtils.isEmpty(podWSeqMap.get(podseq))) {
							sb.append("Row " + rownnum + "-" + podseq + " POD SEQ not in system");
							sb.append("<br>");
						} else {
							bean.setPodSequence(podseq);
						}
					} else {
						alertMsg = "Row " + rownnum + "-"+"POD SEQ  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					if (!pod.isEmpty() && !podseq.isEmpty()) {
						if (!CommonExcelUtils.checkEmptyString(podWSeqMap.get(podseq)).equalsIgnoreCase(pod)) {
							sb.append("Row " + rownnum + "-" + pod + " Port Seq " + podseq + " is Wrong");
							sb.append("<br>");
						}
					}
				
					
					if (!polseq.isEmpty() && !podseq.isEmpty()) {
						if (Integer.parseInt(polseq) > Integer.parseInt(podseq)) {
							sb.append("Row " + rownnum + "-" + pol + " Seq Shouldn't Greater than " + pod + " Seq");
							sb.append("<br>");
						}
					}

					
					boolean isFpod = false;
					Cell fpodcell = row.getCell(6);
					if (fpodcell == null) {
					} else if (fpodcell.getCellType() == 1) {
						String fpod = CommonExcelUtils.checkEmptyString(fpodcell.getStringCellValue()).trim();
						for (TranshipmentBookingHeader header : fpodList) {
							if(CommonExcelUtils.checkEmptyString(fpod).equalsIgnoreCase(header.getId())){
								isFpod = true;
							}
						}
						if (!isFpod) {
							sb.append("Row " + rownnum + "-" + fpod + " FPOD not in system");
							sb.append("<br>");
						} else {
							bean.setFpod(fpod);
						}

					} else if (fpodcell.getCellType() == 0) {
						alertMsg = "Row " + rownnum + "-"+" FPOD Should be Text. Excel file cannot be uploaded.";
						return alertMsg;
					} 
					
					if (CommonExcelUtils.checkEmptyString(bean.getFpod()).equals("")) {
						bean.setFpod(bean.getPod());
					}
					
					Cell slotcell = row.getCell(7);
					if (slotcell == null) {
						alertMsg = "Row " + rownnum + "-"+" SLOT is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (slotcell.getCellType() == 1) {
						String slotname = CommonExcelUtils.checkEmptyString(slotcell.getStringCellValue()).trim();
						if (CommonExcelUtils.checkEmptyString(slotMap.get(slotname)).isEmpty()) {
							sb.append("Row " + rownnum + "-" + slotname + " Slot not in system");
							sb.append("<br>");
						} else {
							bean.setSlotId(slotMap.get(slotname).trim());
							bean.setSlotName(slotname);
						}
					} else {
						alertMsg = "Row " + rownnum + "-"+" SLOT  Format Should be Text. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell stackcell = row.getCell(1);
					if (stackcell == null
							&& ((CommonExcelUtils.checkEmptyString(pol).equalsIgnoreCase("AEJE1") || CommonExcelUtils.checkEmptyString(pol).equalsIgnoreCase("AEJE2") || CommonExcelUtils.checkEmptyString(
									pol).equalsIgnoreCase("AEJE3")) && CommonExcelUtils.checkEmptyString(bean.getSlotId()).equalsIgnoreCase(slotConstants))) {
						alertMsg = "Row " + rownnum + "-"+" STACK is empty. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (stackcell != null && stackcell.getCellType() == 1) {
						String stack = CommonExcelUtils.checkEmptyString(stackcell.getStringCellValue()).trim();

						if (stack.indexOf(",") != -1) {
							String[] stackarr = stack.split(",");
							for (int i = 0; i < stackarr.length; i++) {
								if (CommonExcelUtils.isEmpty(stackmap.get(stackarr[i].trim()))) {
									sb.append("Row " + rownnum + "-" + stackarr[i] + " STACK not in system");
								}
							}
						} else {
							if (CommonExcelUtils.isEmpty(stackmap.get(stack))) {
								sb.append("Row " + rownnum + "-" + stack + " STACK not in system");
							}
						}
						bean.setStack(stack);
					} else if (stackcell != null && stackcell.getCellType() == 0) {
						alertMsg = "Row " + rownnum + "-"+" STACK Format Should be Text. Excel file cannot be uploaded.";
						return alertMsg;
					} 
					
					Cell subslotcell = row.getCell(8);
					if (subslotcell == null) {
					} else if (subslotcell.getCellType() == 1) {
						String subslotname = CommonExcelUtils.checkEmptyString(subslotcell.getStringCellValue()).trim();

						if (CommonExcelUtils.isEmpty(subSlotMap.get(subslotname))) {
							sb.append("Row " + rownnum + "-" + subslotname + " Sub Slot not in system");
							sb.append("<br>");
						}else{
							bean.setSubSlotId(subSlotMap.get(subslotname).trim());
							bean.setSubSlot(subslotname);
						}
						
					} else if (subslotcell.getCellType() == 0) {
						alertMsg = "Row " + rownnum + "-"+" SUB SLOT Should be Text. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					if (CommonExcelUtils.isEmpty(bean.getSubSlotId())) {
						bean.setSubSlotId(bean.getSlotId());
						bean.setSlotName(bean.getSubSlot());
					}

					Cell m20cell = row.getCell(9);
					if (m20cell == null) {
						bean.setM20(0);
					} else if (m20cell.getCellType() == 1) {
						bean.setM20(CommonExcelUtils.convertStringToInt(m20cell.getStringCellValue()));
					} else if (m20cell.getCellType() == 0) {
						bean.setM20((int)m20cell.getNumericCellValue());
					} else if (m20cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setM20(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" M20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell m40cell = row.getCell(10);

					if (m40cell == null) {
						bean.setM40(0);
					} else if (m40cell.getCellType() == 1) {
						bean.setM40(CommonExcelUtils.convertStringToInt(m40cell.getStringCellValue()));
					} else if (m40cell.getCellType() == 0) {
						bean.setM40((int) m40cell.getNumericCellValue());
					} else if (m40cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setM40(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" M40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell m45cell = row.getCell(11);

					if (m45cell == null) {
						bean.setM45(0);
					} else if (m45cell.getCellType() == 1) {
						bean.setM45(CommonExcelUtils.convertStringToInt(m45cell.getStringCellValue()));
					} else if (m45cell.getCellType() == 0) {
						bean.setM45((int) m45cell.getNumericCellValue());
					} else if (m45cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setM45(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" M45  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell d20cell = row.getCell(12);

					if (d20cell == null) {
						bean.setD20(0);
					} else if (d20cell.getCellType() == 1) {
						bean.setD20(CommonExcelUtils.convertStringToInt(d20cell.getStringCellValue()));
					} else if (d20cell.getCellType() == 0) {
						bean.setD20((int) d20cell.getNumericCellValue());
					} else if (d20cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setD20(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" D20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell d40cell = row.getCell(13);

					if (d40cell == null) {
						bean.setD40(0);
					} else if (d40cell.getCellType() == 1) {
						bean.setD40(CommonExcelUtils.convertStringToInt(d40cell.getStringCellValue()));
					} else if (d40cell.getCellType() == 0) {
						bean.setD40((int) d40cell.getNumericCellValue());
					} else if (d40cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setD40(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" D40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell d45cell = row.getCell(14);

					if (d45cell == null) {
						bean.setD45(0);
					} else if (d45cell.getCellType() == 1) {
						bean.setD45(CommonExcelUtils.convertStringToInt(d45cell.getStringCellValue()));
					} else if (d45cell.getCellType() == 0) {
						bean.setD45((int) d45cell.getNumericCellValue());
					} else if (d45cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setD45(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" D45  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell r20cell = row.getCell(15);

					if (r20cell == null) {
						bean.setR20(0);
					} else if (r20cell.getCellType() == 1) {
						bean.setR20(CommonExcelUtils.convertStringToInt(r20cell.getStringCellValue()));
					} else if (r20cell.getCellType() == 0) {
						bean.setR20((int) r20cell.getNumericCellValue());
					} else if (r20cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setR20(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" R20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell r40cell = row.getCell(16);

					if (r40cell == null) {
						bean.setR40(0);
					} else if (r40cell.getCellType() == 1) {
						bean.setR40(CommonExcelUtils.convertStringToInt(r40cell.getStringCellValue()));
					} else if (r40cell.getCellType() == 0) {
						bean.setR40((int) r40cell.getNumericCellValue());
					} else if (r40cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setR40(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" R40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell oog20cell = row.getCell(17);

					if (oog20cell == null) {
						bean.setOOG20(0);
					} else if (oog20cell.getCellType() == 1) {
						bean.setOOG20(CommonExcelUtils.convertStringToInt(oog20cell.getStringCellValue()));
					} else if (oog20cell.getCellType() == 0) {
						bean.setOOG20((int) oog20cell.getNumericCellValue());
					} else if (oog20cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setOOG20(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" OOG20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell oog40cell = row.getCell(18);

					if (oog40cell == null) {
						bean.setOOG40(0);
					} else if (oog40cell.getCellType() == 1) {
						bean.setOOG40(CommonExcelUtils.convertStringToInt(oog40cell.getStringCellValue()));
					} else if (oog40cell.getCellType() == 0) {
						bean.setOOG40((int) oog40cell.getNumericCellValue());
					} else if (oog40cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setOOG40(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" OOG40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell ri20cell = row.getCell(19);

					if (ri20cell == null) {
						bean.setrI20(0);
					} else if (ri20cell.getCellType() == 1) {
						bean.setrI20(CommonExcelUtils.convertStringToInt(ri20cell.getStringCellValue()));
					} else if (ri20cell.getCellType() == 0) {
						bean.setrI20((int) ri20cell.getNumericCellValue());
					} else if (ri20cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setrI20(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" RI20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell ri40cell = row.getCell(20);

					if (ri40cell == null) {
						bean.setrI40(0);
					} else if (ri40cell.getCellType() == 1) {
						bean.setrI40(CommonExcelUtils.convertStringToInt(ri40cell.getStringCellValue()));
					} else if (ri40cell.getCellType() == 0) {
						bean.setrI40((int) ri40cell.getNumericCellValue());
					} else if (ri40cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setrI40(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" RI40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell mh40cell = row.getCell(21);

					if (mh40cell == null) {
						bean.setmH40(0);
					} else if (mh40cell.getCellType() == 1) {
						bean.setmH40(CommonExcelUtils.convertStringToInt(mh40cell.getStringCellValue()));
					} else if (mh40cell.getCellType() == 0) {
						bean.setmH40((int) mh40cell.getNumericCellValue());
					} else if (mh40cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setmH40(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" MH40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					if (bean.getmH40() > (bean.getM40() + bean.getM45())) {
                        alertMsg = "Row " + rownnum + "-"+" MH40 value should be less than or equal to the sum of M40 and M45!";
                        return alertMsg;
                    }

					Cell dh40cell = row.getCell(22);

					if (dh40cell == null) {
						bean.setDH40(0);
					} else if (dh40cell.getCellType() == 1) {
						bean.setDH40(CommonExcelUtils.convertStringToInt(dh40cell.getStringCellValue()));
					} else if (dh40cell.getCellType() == 0) {
						bean.setDH40((int) dh40cell.getNumericCellValue());
					} else if (dh40cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setDH40(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" DH40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					if (bean.getDH40() > (bean.getD40() + bean.getD45())) {
                        alertMsg = "Row " + rownnum + "-"+" DH40 value should be less than or equal to the sum of D40 and D45!.";
						return alertMsg;
                    }

					Cell rh40cell = row.getCell(23);

					if (rh40cell == null) {
						bean.setrH40(0);
					} else if (rh40cell.getCellType() == 1) {
						bean.setrH40(CommonExcelUtils.convertStringToInt(rh40cell.getStringCellValue()));
					} else if (rh40cell.getCellType() == 0) {
						bean.setrH40((int) rh40cell.getNumericCellValue());
					} else if (rh40cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setrH40(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" RH40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					    
                    if (bean.getrH40() > bean.getR40()) {
                    	alertMsg = "Row " + rownnum + "-"+" RH40 value should be less than or equal to R4O!";
						return alertMsg;
                    }
                    
					Cell di20cell = row.getCell(24);
					if (di20cell == null) {
						bean.setdI20(0);
					} else if (di20cell.getCellType() == 1) {
						bean.setdI20(CommonExcelUtils.convertStringToInt(di20cell.getStringCellValue()));
					} else if (di20cell.getCellType() == 0) {
						bean.setdI20((int) di20cell.getNumericCellValue());
					} else if (di20cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setdI20(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" DI20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					if (bean.getdI20() > bean.getD20()) {
                        alertMsg = "Row " + rownnum + "-"+" DI20 value should be less than or equal to D20!";
						return alertMsg;
                    }

					Cell di40cell = row.getCell(25);

					if (di40cell == null) {
						bean.setdI40(0);
					} else if (di40cell.getCellType() == 1) {
						bean.setdI40(CommonExcelUtils.convertStringToInt(di40cell.getStringCellValue()));
					} else if (di40cell.getCellType() == 0) {
						bean.setdI40((int) di40cell.getNumericCellValue());
					} else if (di40cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setdI40(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" DI40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					if (bean.getdI40() > bean.getD40()) {
                        alertMsg = "Row " + rownnum + "-"+" DI40 value should be less than or equal to the sum of D40 and D45!";
						return alertMsg;
                    }

					Cell mi20cell = row.getCell(26);

					if (mi20cell == null) {
						bean.setmI20(0);
					} else if (mi20cell.getCellType() == 1) {
						bean.setmI20(CommonExcelUtils.convertStringToInt(mi20cell.getStringCellValue()));
					} else if (mi20cell.getCellType() == 0) {
						bean.setmI20((int) mi20cell.getNumericCellValue());
					} else if (mi20cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setmI20(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" MI20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					if (bean.getmI20() > bean.getM20()) {
                        alertMsg = "Row " + rownnum + "-"+" MI20 value should be less than or equal to M20!";
						return alertMsg;
                    }

					Cell mi40cell = row.getCell(27);

					if (mi40cell == null) {
						bean.setmI40(0);
					} else if (mi40cell.getCellType() == 1) {
						bean.setmI40(CommonExcelUtils.convertStringToInt(mi40cell.getStringCellValue()));
					} else if (mi40cell.getCellType() == 0) {
						bean.setmI40((int) mi40cell.getNumericCellValue());
					} else if (mi40cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setmI40(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" MI40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					if (bean.getmI40() > bean.getM40()) {
                        alertMsg = "Row " + rownnum + "-"+" MI40 value should be less than or equal to M40!";
						return alertMsg;
                    }
					
					Cell flexi20 = row.getCell(28);

					if (flexi20 == null) {
						bean.setFlexi20(0);
					} else if (flexi20.getCellType() == 1) {
						bean.setFlexi20(CommonExcelUtils.convertStringToInt(flexi20.getStringCellValue()));
					} else if (flexi20.getCellType() == 0) {
						bean.setFlexi20((int) flexi20.getNumericCellValue());
					} else if (flexi20.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setFlexi20(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" FLEXI_20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell flexi40 = row.getCell(29);

					if (flexi40 == null) {
						bean.setFlexi40(0);
					} else if (flexi40.getCellType() == 1) {
						bean.setFlexi40(CommonExcelUtils.convertStringToInt(flexi40.getStringCellValue()));
					} else if (flexi40.getCellType() == 0) {
						bean.setFlexi40((int) flexi40.getNumericCellValue());
					} else if (flexi40.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setFlexi40(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" FLEXI_40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell im51_20cell = row.getCell(30);
					if (im51_20cell == null) {
						bean.setIm20(0);
					} else if (im51_20cell.getCellType() == 1) {
						bean.setIm20(CommonExcelUtils.convertStringToInt(im51_20cell.getStringCellValue()));
					} else if (im51_20cell.getCellType() == 0) {
						bean.setIm20((int) im51_20cell.getNumericCellValue());
					} else if (im51_20cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setIm20(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" IM51_20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell im51_40cell = row.getCell(31);
					// bean.setIm51(0);
					if (im51_40cell == null) {
						bean.setIm40(0);
					} else if (im51_40cell.getCellType() == 1) {
						bean.setIm40(CommonExcelUtils.convertStringToInt(im51_40cell.getStringCellValue()));
					} else if (im51_40cell.getCellType() == 0) {
						bean.setIm40((int) im51_40cell.getNumericCellValue());
					} else if (im51_40cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setIm40(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" IM51_40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell weightcell = row.getCell(33);
					if (weightcell == null) {
						alertMsg = "Row " + rownnum + "-"+" Enter Weight value. Excel file cannot be uploaded.";
						return alertMsg;
					} else if (weightcell.getCellType() == 1) {
						bean.setWeight(CommonExcelUtils.convertStringToDouble(weightcell.getStringCellValue()));
					} else if (weightcell.getCellType() == 0) {
						bean.setWeight(weightcell.getNumericCellValue());
					} else if (weightcell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setWeight(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" Weight  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					if(bean.getWeight() == 0){
						alertMsg = "Row " + rownnum + "-"+" Weight value Should be greater than 0. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell slotlosscell = row.getCell(34);
					if (slotlosscell == null) {
						bean.setOogslotLoss(0);
					} else if (slotlosscell.getCellType() == 1) {
						bean.setOogslotLoss(CommonExcelUtils.convertStringToInt(slotlosscell.getStringCellValue()));
					} else if (slotlosscell.getCellType() == 0) {
						bean.setOogslotLoss((int) slotlosscell.getNumericCellValue());
					} else if (slotlosscell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setOogslotLoss(0);
					}  else {
						alertMsg = "Row " + rownnum + "-"+" SLOT LOSS  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell remarkscell = row.getCell(35);
					if (remarkscell == null) {
					} else if (remarkscell.getCellType() == 1) {
						bean.setREMARKS(CommonExcelUtils.checkEmptyString(remarkscell.getStringCellValue()));
					} else if (remarkscell.getCellType() == 0) {
						
					} else if (remarkscell.getCellType() == 3) {

					} else {
						alertMsg = "Row " + rownnum + "-"+" Remarks  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell wocell = row.getCell(36);
					if (wocell == null) {
					} else if (wocell.getCellType() == 1) {
						bean.setWoNumber(CommonExcelUtils.checkEmptyString(wocell.getStringCellValue()));
					} else if (wocell.getCellType() == 0) {
						bean.setWoNumber((String.valueOf((wocell.getNumericCellValue()))));
					} else if (wocell.getCellType() == 3) {

					} else {
						alertMsg = "Row " + rownnum + "-"+" Wo  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					if (("HAP".equalsIgnoreCase(bean.getMlo()) || BookingConstants.Duplicatevalidation.HAPAGDXB.displayName().equalsIgnoreCase(bean.getMlo())) && (bean.getWoNumber() == null || bean.getWoNumber().isEmpty())
							&& BookingConstants.Duplicatevalidation.SSF_SLOT.displayName().equals(bean.getSlotName().toLowerCase())
						 && BookingConstants.Duplicatevalidation.SSF_SLOT.displayName().equals(bean.getSubSlot().toLowerCase())
							) {
						alertMsg = "Row " + rownnum + "-"+" Wo is Empty for HAP Customer. Excel file cannot be uploaded.";
					}
					
					Cell invoiceTocell = row.getCell(37);
					if (invoiceTocell == null) {
					} else if (invoiceTocell.getCellType() == 1) {
						bean.setInvoiceTo(CommonExcelUtils.checkEmptyString(invoiceTocell.getStringCellValue()));
					} else if (invoiceTocell.getCellType() == Cell.CELL_TYPE_BLANK) {
						
					} else if (invoiceTocell.getCellType() == 0) {
						alertMsg = "Row " + rownnum + "-"+"INVOICE TO  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "Row " + rownnum + "-"+"INVOICE TO   Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell imchargeCell = row.getCell(38);
					if (imchargeCell == null) {
					} else if (imchargeCell.getCellType() == 1) {
						bean.setImCharge(CommonExcelUtils.checkEmptyString(imchargeCell.getStringCellValue()));
					} else if (imchargeCell.getCellType() == Cell.CELL_TYPE_BLANK) {
						
					}else if (imchargeCell.getCellType() == 0) {
						alertMsg = "Row " + rownnum + "-"+"IM CHARGE Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						alertMsg = "Row " + rownnum + "-"+"IM CHARGE  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell shipmentCell = row.getCell(39);
					if (shipmentCell == null) {
					} else if (shipmentCell.getCellType() == 1) {
						bean.setShipment(CommonExcelUtils.checkEmptyString(shipmentCell.getStringCellValue().trim()));
						if (!StringUtils.isEmpty(bean.getShipment())) {
							if (!EnumUtils.isValidEnum(BookingConstants.Shipment.class,
								BookingConstants.Shipment.getEnumByString(bean.getShipment()))) {
								alertMsg =  "Row " + rownnum + "-"+"Entered SHIPMENT is Wrong. Excel file cannot be uploaded. - "+bean.getShipment();
								return alertMsg;
							}
						}
					} else if (shipmentCell.getCellType() == Cell.CELL_TYPE_BLANK) {
						
					} else {
						alertMsg = "Row " + rownnum + "-"+"SHIPMENT Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					if(CommonExcelUtils.isEmpty(bean.getShipment()) && service.equals("C0003") && bean.getSlotName().equals(slotConstants)){
						alertMsg = "Row " + rownnum + "-"+"SHIPMENT is Mandatory. Excel file cannot be uploaded.";
						return alertMsg;
					}

					Cell specialCell = row.getCell(40);
					if (specialCell == null) {
					} else if (specialCell.getCellType() == 1) {
						bean.setSpecial(CommonExcelUtils.checkEmptyString(specialCell.getStringCellValue()).trim());
						if (bean.getSpecial() != null && !bean.getSpecial().equals("")){
							if (!EnumUtils.isValidEnum(BookingConstants.Special.class,
								BookingConstants.Special.getEnumByString(bean.getSpecial()))) {
							alertMsg =  "Row " + rownnum + "-"+"Entered SPECIAL is Wrong. Excel file cannot be uploaded. - "+bean.getSpecial();
							return alertMsg;
							}
						}
					}else if (specialCell.getCellType() == Cell.CELL_TYPE_BLANK) {
						
					}else {
						alertMsg = "Row " + rownnum + "-"+"SPECIAL Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					
					New Containers added
					
					
					Cell di45cell = row.getCell(41);

					if (di45cell == null) {
						bean.setdI45(0);
					} else if (di45cell.getCellType() == 1) {
						bean.setdI45(CommonExcelUtils.convertStringToInt(di45cell.getStringCellValue()));
					} else if (di45cell.getCellType() == 0) {
						bean.setdI45((int) di45cell.getNumericCellValue());
					} else if (di45cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setdI45(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" DI45  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					 if (bean.getdI45() > bean.getD45()) {
						 alertMsg = "Row " + rownnum + "-"+" DI45 value should be less than or equal to the D45!";
						 return alertMsg;
                     }
					
					
					Cell odo20cell = row.getCell(42);
					if (odo20cell == null) {
						bean.setOdo20(0);
					} else if (odo20cell.getCellType() == 1) {
						bean.setOdo20(CommonExcelUtils.convertStringToInt(odo20cell.getStringCellValue()));
					} else if (odo20cell.getCellType() == 0) {
						bean.setOdo20((int) odo20cell.getNumericCellValue());
					} else if (odo20cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setOdo20(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" ODO20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					if (bean.getOdo20() > bean.getD20()) {
                        alertMsg = "Row " + rownnum + "-"+" ODO20 value should be less than or equal to D20!";
						return alertMsg;
                    }

					Cell odo40cell = row.getCell(43);
					if (odo40cell == null) {
						bean.setOdo40(0);
					} else if (odo40cell.getCellType() == 1) {
						bean.setOdo40(CommonExcelUtils.convertStringToInt(odo40cell.getStringCellValue()));
					} else if (odo40cell.getCellType() == 0) {
						bean.setOdo40((int) odo40cell.getNumericCellValue());
					} else if (odo40cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setOdo40(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" ODO40  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					if (bean.getOdo40() > bean.getD40()) {
                        alertMsg = "Row " + rownnum + "-"+" ODO40 value should be less than or equal to D40!";
						return alertMsg;
                    }
					
					Cell oogi20cell = row.getCell(44);

					if (oogi20cell == null) {
						bean.setOogi20(0);
					} else if (oogi20cell.getCellType() == 1) {
						bean.setOogi20(CommonExcelUtils.convertStringToInt(oogi20cell.getStringCellValue()));
					} else if (oogi20cell.getCellType() == 0) {
						bean.setOogi20((int) oogi20cell.getNumericCellValue());
					} else if (oogi20cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setOogi20(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" OOGI20  Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
                    if (bean.getOogi20() > bean.getOOG20()) {
                    	alertMsg = "Row " + rownnum + "-"+" OOGI20 value should be less than or equal to OOG20!";
						return alertMsg;
                     }

                    Cell oogi40cell = row.getCell(45);
					if (oogi40cell == null) {
						bean.setOogi40(0);
					} else if (oogi40cell.getCellType() == 1) {
						bean.setOogi40(CommonExcelUtils.convertStringToInt(oogi40cell.getStringCellValue()));
					} else if (oogi40cell.getCellType() == 0) {
						bean.setOogi40((int) oogi40cell.getNumericCellValue());
					} else if (oogi40cell.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setOogi40(0);
					} else {
						alertMsg = "Row " + rownnum + "-"+" OOGI40 Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					if (bean.getOogi40() > bean.getOOG40()) {
                    	alertMsg = "Row " + rownnum + "-"+" OOGI40 value should be less than or equal to OOG40!";
						return alertMsg;
                     }
					
					Cell billingTermsCell = row.getCell(46);
					if (billingTermsCell == null) {
					} else if (billingTermsCell.getCellType() == 1) {
						bean.setBillingTerms(CommonExcelUtils.checkEmptyString(billingTermsCell.getStringCellValue()).trim());
						if (bean.getBillingTerms() != null && !bean.getBillingTerms().equals("")){
							if (!EnumUtils.isValidEnum(BookingConstants.BillingTerms.class,
								BookingConstants.BillingTerms.getEnumByString(bean.getBillingTerms()))) {
							alertMsg =  "Row " + rownnum + "-"+"Entered Billing Terms is Wrong. Excel file cannot be uploaded. - "+bean.getBillingTerms();
							return alertMsg;
							}
						}
					}else if (billingTermsCell.getCellType() == Cell.CELL_TYPE_BLANK) {
						
					} else {
						alertMsg = "Row " + rownnum + "-"+"Billing Terms is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
						
					if ((bean.getOOG20() > 0 || bean.getOOG40() > 0) && CommonExcelUtils.convertStringToInt(String.valueOf(bean.getOogslotLoss())) == 0) {
						if(!CommonExcelUtils.checkEmptyString(bean.getSpecial()).equals("Nil Slot Loss")){
						alertMsg = "Row " + rownnum + "-"+" Enter Slot Loss value. Excel file cannot be uploaded.";
						return alertMsg;
						}
					}
					
					if ( CommonExcelUtils.convertStringToInt(String.valueOf(bean.getOogslotLoss())) > 0) {
						if (CommonExcelUtils.checkEmptyString(bean.getSpecial()).equals("Nil Slot Loss")) {
							alertMsg = "Row :" +rownnum + " Slotloss Should be empty for 'NIL SLOT LOSS' for" + bean.getMlo() + "<br>";
							return alertMsg;
						}
					}
					
					if (bean.getOOG20() == 0 && bean.getOOG40() == 0) {
                        if (CommonExcelUtils.convertStringToInt(String.valueOf(bean.getOogslotLoss())) > 0) {
                            alertMsg = "Row " + rownnum + "-"+" Enter values for OOG20 and OOG40. Excel file cannot be uploaded.";
    						return alertMsg;
                        }
                    }
					
					// Calculate Total Tues

					int totTues = (bean.getM40() + bean.getM45() + bean.getD40() + bean.getD45() + bean.getR40() + bean.getOOG40() + bean.getrI40()
							+ bean.getFlexi40() + bean.getIm40())
							* 2
							+ (bean.getM20() + bean.getD20() + bean.getR20() + bean.getOOG20() + bean.getOogslotLoss() + bean.getrI20() + bean.getFlexi20() + bean
									.getIm20());

					if (totTues != 0) {
						bean.setTotalTues(totTues);
					} else {
						alertMsg = "Row " + rownnum + "-"+"Please Fill Container Values. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					if(!service.equals("C0003")){
						if(CommonExcelUtils.checkEmptyString(bean.getPod()).equalsIgnoreCase(CommonExcelUtils.checkEmptyString(bean.getFpod()))){
							if(CommonExcelUtils.checkEmptyString(bean.getStack()).equalsIgnoreCase("VERESK") && CommonExcelUtils.checkEmptyString(bean.getShipment()).equalsIgnoreCase("FIFO")){
								alertMsg = "Row " + rownnum + "-"+" Direct Booking is Not allowed ";
								return alertMsg;
							}
						}
					}

					detailList.add(bean);
				}
			}
			BookingRequestDTO requestDTO = new BookingRequestDTO();
			requestDTO.setBookingRequestHeader(objBookingRequestHeader);
			requestDTO.setBookingRequest(detailList);
			String duplicateError = checkBookingExist(requestDTO, true);
			String customerError = checkDuplicateBooking(requestDTO, true);
			System.out.println("SBBBBBBBBBBBBBB" +sb);
			if (!StringUtils.isEmpty(duplicateError)) {
				sb.append(duplicateError);
			}
			if (!StringUtils.isEmpty(customerError)) {
				sb.append(customerError);
			}
			if (sb.toString().isEmpty()) {

				for (int i = 0; i < detailList.size(); i++) {
					LoadingSummaryBean frstObj = detailList.get(i);
					if (CommonExcelUtils.checkEmptyString(frstObj.getSlotName()).trim().equalsIgnoreCase("SSF")
							&& (CommonExcelUtils.checkEmptyString(frstObj.getPol()).trim().equalsIgnoreCase("AEJE1")
									|| CommonExcelUtils.checkEmptyString(frstObj.getPol()).trim().equalsIgnoreCase("AEJE2") || CommonExcelUtils.checkEmptyString(frstObj.getPol()).trim()
									.equalsIgnoreCase("AEJE3")) && !CommonExcelUtils.checkEmptyString(frstObj.getPod()).trim().equalsIgnoreCase("DOH")
							&& !CommonExcelUtils.checkEmptyString(frstObj.getPod()).trim().equalsIgnoreCase("MGQ")
							&& !CommonExcelUtils.checkEmptyString(frstObj.getPod()).trim().equalsIgnoreCase("BBO")
							&& !CommonExcelUtils.checkEmptyString(frstObj.getStack()).trim().equalsIgnoreCase("VERESK")) {
						for (int j = 0; j < detailList.size(); j++) {

							LoadingSummaryBean secondObj = detailList.get(j);

							if (i != j) {

								if (CommonExcelUtils.checkEmptyString(frstObj.getMlo()).trim().equals(CommonExcelUtils.checkEmptyString(secondObj.getMlo()).trim())
										&& CommonExcelUtils.checkEmptyString(frstObj.getSlotId()).trim().equals(CommonExcelUtils.checkEmptyString(secondObj.getSlotId()).trim())
										&& CommonExcelUtils.checkEmptyString(frstObj.getSubSlotId()).trim().equals(CommonExcelUtils.checkEmptyString(secondObj.getSubSlotId()).trim())
										&& CommonExcelUtils.checkEmptyString(frstObj.getPol()).trim().equals(CommonExcelUtils.checkEmptyString(secondObj.getPol()).trim())
										&& CommonExcelUtils.checkEmptyString(frstObj.getPod()).trim().equals(CommonExcelUtils.checkEmptyString(secondObj.getPod()).trim())
										&& CommonExcelUtils.checkEmptyString(frstObj.getStack()).trim().equals(CommonExcelUtils.checkEmptyString(secondObj.getStack()).trim())
										&& CommonExcelUtils.checkEmptyString(frstObj.getFpod()).trim().equals(CommonExcelUtils.checkEmptyString(secondObj.getFpod()).trim())) {

									alertMsg = "For same POL,POD,Slot,Sub Slot,Stack and Customer. Please enter only one row";
								
									return alertMsg;
									
								}
							}
						}
					}
				}
				//alertMsg = bookingRequestDAO.InsertUploadData(objBookingRequestHeader, isOverWriteable);
			} else {
				alertMsg = sb.toString();
			}
		} catch (Exception e) {
			alertMsg = "Excel Not Uploaded !";
			e.printStackTrace();
		}
		return alertMsg;

	}*/
	
	@Override
	public LoadingSummaryResultBean getViewCorrectionAdviceandApproveDetails1(LoadingSummaryDTOBean viewobjloadingSummaryData) {
		LoadingSummaryResultBean objCorrectionAdviceResultBean = new LoadingSummaryResultBean();
		LoadingSummaryResult objPassedParmeters = new LoadingSummaryResult();
		List<LoadingSummaryCorrectionBean> alLoadSumyCoreBean = null;
		boolean voyageclose = false;String dept="";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			objPassedParmeters = getPassedParametersDtls1(viewobjloadingSummaryData);
			if (viewobjloadingSummaryData.getMethodName().equalsIgnoreCase("CorrectionAdvice")) {
				alLoadSumyCoreBean = new ArrayList<>();
				voyageclose = checkExistVoyage(objPassedParmeters.getVoyage());
				if (!voyageclose) {
					String service = objbookingRequestDAO.getserviceBasedLocation(viewobjloadingSummaryData.getVoyage());
					alLoadSumyCoreBean = objLoadingSummaryDAO.getViewCorrectionAdviceDetailsNewDispute(objPassedParmeters);
					objCorrectionAdviceResultBean.setAlLoadingSummaryCorrectionBeansBean(alLoadSumyCoreBean);
					String sailingDate = objLoadingSummaryDAO.getShowSailingDate(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
							objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getSlot(),0);
					objCorrectionAdviceResultBean.setVesselName(objLoadingSummaryDAO.getVesselName(viewobjloadingSummaryData.getVoyage()));
					objCorrectionAdviceResultBean.setSailingDate(sailingDate);
					objCorrectionAdviceResultBean.setCompanyCode(service);
				}
			} else if (viewobjloadingSummaryData.getMethodName().equalsIgnoreCase("CorrectionApprove")) {
				String service = objbookingRequestDAO.getserviceBasedLocation(viewobjloadingSummaryData.getVoyage());
				alLoadSumyCoreBean = new ArrayList<>();
				if(service.equals("C0003")){
					dept =null;
					objCorrectionAdviceResultBean.setFinalApprpve(true);
					objCorrectionAdviceResultBean.setPartialApprove(false);
				}else if(userDetails.getDepartmentName().toLowerCase().equals(BookingConstants.OPERATION_LABEL.toLowerCase())){
					dept =BookingConstants.OPERATION_KEY;
					objCorrectionAdviceResultBean.setFinalApprpve(true);
					objCorrectionAdviceResultBean.setPartialApprove(true);
				}else if(userDetails.getDepartmentName().toLowerCase().equals(BookingConstants.CSR_LABEL.toLowerCase())){
					dept =BookingConstants.CSR_KEY;
					if(userDetails.getUserId().equals("E046")){
						objCorrectionAdviceResultBean.setFinalApprpve(true);
					}else{
						objCorrectionAdviceResultBean.setFinalApprpve(false);						
					}
					objCorrectionAdviceResultBean.setPartialApprove(true);
				}else if(userDetails.getDepartmentName().toLowerCase().equals(BookingConstants.PRCING_LABEL.toLowerCase())){
					dept =BookingConstants.PRCING_KEY;
					objCorrectionAdviceResultBean.setFinalApprpve(false);
					objCorrectionAdviceResultBean.setPartialApprove(true);
				}else if(userDetails.getDepartmentName().toLowerCase().equals(BookingConstants.TRADE_LABEL.toLowerCase())){
					dept =BookingConstants.TRADE_KEY;
					if(userDetails.getUserId().equals("E403")){
						objCorrectionAdviceResultBean.setFinalApprpve(true);
					}else{
						objCorrectionAdviceResultBean.setFinalApprpve(false);						
					}
					objCorrectionAdviceResultBean.setPartialApprove(true);
				} else if(userDetails.getDepartmentName().toLowerCase().equals(BookingConstants.S_M_LABEL.toLowerCase())){
					dept =BookingConstants.CSR_KEY;
					objCorrectionAdviceResultBean.setPartialApprove(true);
				} else if(userDetails.getDepartmentName().toLowerCase().equals(BookingConstants.PRCING_CO_LABEL.toLowerCase())){
					dept =BookingConstants.PRCING_CO_KEY;
					objCorrectionAdviceResultBean.setPartialApprove(true);
				}
				alLoadSumyCoreBean=objLoadingSummaryDAO.getViewCorrectionApproveDetailsLatest(objPassedParmeters,dept);
				objCorrectionAdviceResultBean.setAlLoadingSummaryCorrectionBeansBean(alLoadSumyCoreBean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (voyageclose) {
			objCorrectionAdviceResultBean.setErrors("voyageclose");
		} else {
			objCorrectionAdviceResultBean.setSuccess(true);
		}

		return objCorrectionAdviceResultBean;
	}
	
	@Override
	public boolean checkIsLoadingApproved(String vessel,String voyage,String pol, String pod, String mlo) {
		// TODO Auto-generated method stub
		return objLoadingSummaryDAO.checkIsLoadingApproved(vessel,voyage,pol, pod, mlo);
	}
	
	//Manual correction approval mail sending method
		@Override
		public boolean sendCorrectionApprovedMailManual(String caNumber) {
			boolean condition = false;
			LoadingSummaryCorrectionBean bean = new LoadingSummaryCorrectionBean();
			try {
			HashMap<String,String> mapMlo=new HashMap<>();
			HashMap<String,String> mapSlot=new HashMap<>();
			for(SelectivityBean itrMapMlo:objLoadingSummaryDAO.getmlo()){
				mapMlo.put(itrMapMlo.getId(),itrMapMlo.getText());
			}
			for(SelectivityBean itrMapSlot:objLoadingSummaryDAO.getSlotList()){
				mapSlot.put(itrMapSlot.getId(),itrMapSlot.getText());
			}
			
			final Email email = new Email();
			
			bean = objLoadingSummaryDAO.getCorrectionDetailsforMailManual(caNumber);
					
			String emailids1 = null;
			 String from = "billingsupport@iwsline.com";
			String service = objbookingRequestDAO.getserviceBasedLocation(bean.getVoyage());
			if (service.equals("C0003")) {
				emailids1 = correctionAdviceMailDetails11;
			} else {
				emailids1 = correctionAdviceMailDetails;
			}
			String[] to = getStringSplit(emailids1);
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			email.setCcEmailAddress(getStringSplit(commonMail));
			StringBuffer sbap = new StringBuffer();
			sbap.append("<html><body >");
			sbap.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='Blue'><b>" + "The Correction Approved by " + bean.getApprovedBy() + "-" + bean.getApprovedByName()
					+ " for the following's  ,</b></FONT></td></tr></TABLE><br> ");

			sbap.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' ><TR style='background-color: green;'><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Correction Request No.</b></font></TD> <TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VESSEL</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POD</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Customer</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Slot</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Cost</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Cost Type</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Requested By</b></font></TD></tr>");

			boolean qflag = false;

					qflag = true;
					sbap.append("<tr>");
					sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getCorrectionId() + "</font></TD>");
					sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getVessel() + "</font></TD>");
					sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getVoyage() + "</font></TD>");
					sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getPol() + "</font></TD>");
					sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getPod() + "</font></TD>");
					sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + mapMlo.get(bean.getMlo()) + "</font></TD>");
					sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + mapMlo.get(bean.getSlotId())+ "</font></TD>");
					sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getCorrectionCost() + "</font></TD>");
					sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getCostType() + "</font></TD>");
					sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getCorrectionReqId() + "</font></TD>");
					sbap.append("</tr>");
					
			sbap.append("</table></body></html>");
			email.setBodyHtml(sbap.toString());
			email.setSubject("Correction Approved for the Below Records(M)");
			try {
				if (qflag) {
					new Thread(new Runnable() {
						@Override
						public void run() {
							try {
								MailUtility.sendMail(email, "");
							} catch (Exception e) {
								e.printStackTrace();
							}
						}
					}).start();
					condition = true;
				}
			} catch (Exception e) {
				condition = false;
			}
			if (condition) {
				try {
					condition = approveCorrectionMailManual(bean, "Approved");
				} catch (Exception e) {
					e.printStackTrace();
					condition = false;
				}
			}
			} catch (Exception e) {
				e.printStackTrace();
				condition = false;
			}
			return condition;
			
			
			
		}

		private boolean approveCorrectionMailManual(LoadingSummaryCorrectionBean bean,String approvOrReject) {
			boolean condition = false;
			try {
			String from = bean.getApprovedByMail();
			if (from == null || "".equals(from)) {
				 from = "billingsupport@iwsline.com";
			}
				final Email approvedemail = new Email();
					String emailids1 =CommonExcelUtils.returnEmptyNull(bean.getCreatedByMail());
					if (emailids1 != null) {
						if(approvOrReject.equals("Partial Approved")){
							emailids1=opsMailId;
						}
						String[] to = getStringSplit(emailids1);
						approvedemail.setFromEmailAddress(from);
						approvedemail.setToEmailAddress(to);
						approvedemail.setCcEmailAddress(getStringSplit(commonMail));
						StringBuffer sbap = new StringBuffer();
						sbap.append("<html><body >");
						sbap.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
								+ "<tr><td align='center' ><FONT face=Verdana size=2 color='Blue'><b>" + "The Correction "+approvOrReject+" by " + bean.getApprovedBy() +"-"+ bean.getApprovedByName() +"."
								+ " </b></FONT></td></tr></TABLE><br> ");

						sbap.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' ><TR style='background-color: green;'><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Correction Request No.</b></font></TD> <TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VESSEL</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POD</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Customer</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Slot</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Cost</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Cost Type</b></font></TD><TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Status</b></font></TD></tr>");
						
						sbap.append("<tr>");
						sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getCorrectionId() + "</font></TD>");
						sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getVessel() + "</font></TD>");
						sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getVoyage() + "</font></TD>");
						sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getPol() + "</font></TD>");
						sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getPod() + "</font></TD>");
						sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getMloName() + "</font></TD>");
						sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getSlotName() + "</font></TD>");
						sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getCorrectionCost() + "</font></TD>");
						sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getCostType() + "</font></TD>");
						sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + approvOrReject + "</font></TD>");
						sbap.append("</tr>");
						sbap.append("</table></body></html>");
						
						
						approvedemail.setBodyHtml(sbap.toString());
						approvedemail.setSubject(bean.getCorrectionId() +" - Correction "+approvOrReject+"(M)");
						try {
							
								new Thread(new Runnable() {
									@Override
									public void run() {

										try {
											MailUtility.sendMail(approvedemail, "");
										} catch (Exception e) {

											e.printStackTrace();
										}

									}
								}).start();

						} catch (Exception e) {
						}
						condition = true;
					}
			} catch (Exception e) {
				e.printStackTrace();
				condition = false;
			}
					return condition;
			}
		
		
		@Override
		public boolean insertFiles(String crId, String filename, String path) {
			// TODO Auto-generated method stub
			return objLoadingSummaryDAO.insertFiles(crId,filename,path);
		}

		@Override
		public String getcorrectionId(String crId) {
			// TODO Auto-generated method stub
			return objLoadingSummaryDAO.getcorrectionId(crId);
		}
	
		public String checkTsTHCRateAvailablity(List<LoadingSummaryBean> loadList , String voyageNo){
			String error="";
			if(voyageNo==null || voyageNo.isEmpty()) {
				voyageNo=loadList.get(0).getVoyage();
			}
			List<Map<String, Object>> tsTHCList = objLoadingSummaryDAO.checkTsTHCRateAvailablity(voyageNo);
			
			for (LoadingSummaryBean objvalidateBean : loadList) {
				List<Map<String, Object>> tlist = tsTHCList.stream().filter(fList -> {
	                 return ((String) fList.get("loading_id")).equalsIgnoreCase(objvalidateBean.getLoadingId());
	                 }).collect(Collectors.toList());
				
//				if(tlist.size()>0 && (boolean) tlist.get(0).get("iststhcavailable")==false) {
//					error= tlist.get(0).get("loading_id")+" T/S THC Cost not available!" ;
//					break;
//				}
			}
			return error;
		}

		@Override
		public LoadingSummaryResultBean getviewaddNILLoadingSummary(LoadingSummaryDTOBean viewloadingSummaryData) {
			LoadingSummaryResultBean objResultBean = new LoadingSummaryResultBean();
			LoadingSummaryResult objPassedParmeters = new LoadingSummaryResult();
			List<LoadingSummaryBean> alLoadingSummaryBean = new ArrayList<>();
			String sailingDate = "";
			String error = "";
			boolean voyageClose = false;
			try {
				objPassedParmeters = getPassedParametersDtls(viewloadingSummaryData);
				voyageClose = checkExistVoyage(objPassedParmeters.getVoyage());
				
						if ((!voyageClose)) {
							
							error = objLoadingSummaryDAO.getOffHireCheck(objPassedParmeters.getVoyage(),objPassedParmeters.getPol(),objPassedParmeters.getPolSeq());
							
							if(error==null || error.isEmpty()){
							
								alLoadingSummaryBean = objLoadingSummaryDAO.getViewAddNILLoadingSummary(objPassedParmeters.getVessel(),
										objPassedParmeters.getVoyage(), objPassedParmeters.getPol(), objPassedParmeters.getPolSeq(),
										objPassedParmeters.getPod(), objPassedParmeters.getSlot(), objPassedParmeters.getStack(),objPassedParmeters.getMloName());
								
								sailingDate = objLoadingSummaryDAO.getSailingDate(objPassedParmeters.getVoyage(), objPassedParmeters.getPol(),
										objPassedParmeters.getPolSeq(), objPassedParmeters.getPod(), objPassedParmeters.getPodSeq());
								
								objResultBean.setAddLoadingSummary(alLoadingSummaryBean);
								objResultBean.setSailingDate(sailingDate);
								
							}else {
								objResultBean.setMessage(error);
								objResultBean.setSuccess(false);
							}
							
							}
							
			} catch (Exception e) {
				e.printStackTrace();

			}

			if (voyageClose) {
				objResultBean.setErrors("voyageclose");
				objResultBean.setSuccess(false);
			}else {
				if(!objResultBean.getMessage().isEmpty()) {
					objResultBean.setSuccess(false);
				}else {
				objResultBean.setSuccess(true);
				}
			}

			return objResultBean;
		}

		@Override
		@Transactional
		public LoadingSummaryResult addNILLoadingSummary(LoadingSummaryDTOBean objLoadingSummaryDTOBean) {
			LoadingSummaryResult objAddResult = new LoadingSummaryResult();
			String blgenerated = "", exVoyage = "";
			String errors = "", error = "";
			Boolean shiftBookingDone = false;
			try {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				
				errors = objLoadingSummaryDAO.checkForNIL_Loadings(objLoadingSummaryDTOBean.getListLoadingSummary(),userDetails, objLoadingSummaryDTOBean.getVoyage());
				
				if(errors==null || errors.isEmpty()) {
					errors = objLoadingSummaryDAO.checkSailing_date(objLoadingSummaryDTOBean);
				}

				if(errors==null || errors.isEmpty()){
				objLoadingSummaryDAO.sailingDateExist(objLoadingSummaryDTOBean);

				for (LoadingSummaryBean objLoadingSummaryBean : objLoadingSummaryDTOBean.getListLoadingSummary()) {
					blgenerated = "B";
					exVoyage = "";
					objLoadingSummaryBean.setSailingDate(objLoadingSummaryDTOBean.getSailingDate());

					objAddResult = objLoadingSummaryDAO.insertNILLoadingSummary(objLoadingSummaryDTOBean, objLoadingSummaryBean, blgenerated, exVoyage, userDetails.getUserId());

				}
				}else {
					objAddResult.setMessage(errors);
					objAddResult.setSuccess(false);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			return objAddResult;
		}	

}