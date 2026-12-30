package com.feedertech.mobileApp;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.imageio.ImageIO;

import org.apache.commons.lang3.StringUtils;
import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceBean;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceDao;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceResultBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.transaction.paymentInformation.PaymentInformationBean;
import com.feedertech.finance.transaction.paymentInformation.PaymentInformationDao;
import com.feedertech.master.employee.empmaster.EmpmasterBean;
import com.feedertech.master.employee.empmaster.EmpmasterDAO;
import com.feedertech.master.user.UserDetail;
import com.feedertech.master.user.UserMasterDAO;
import com.feedertech.mobileApp.MobileAppBean.scheduleServiceComparable;
import com.feedertech.operations.voyage.scheduleVoyage.ScheduleVoyageDAO;
import com.feedertech.operations.voyage.scheduleVoyage.VoyageScheduleDtlBean;
import com.sun.messaging.jmq.util.BASE64Decoder;

import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

@Service
public class MobileAppServiceImpl implements MobileAppService{

	@Autowired
	MobileAppDAO mobileAppDAO; 
	
	@Autowired
	UserMasterDAO userMasterServiceDAO;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	private ScheduleVoyageDAO scheduleVoyageDAO;
	
	@Autowired
	EmpmasterDAO objEmpmasterDAO;
	
	@Autowired
	PaymentInformationDao objPaymentInformationDAO;
	
	@Autowired
	DisbursementInvoiceDao objDisbursementInvoiceDao;
	
	@Value("${profileimg.upload.absolutePath}")
	private String profileImgAbsPath;
	
	@Override
	public MobileAppResultBean getCustomerList() {
		// TODO Auto-generated method stub
		return mobileAppDAO.getCustomerList();
	}

	@Override
	public MobileAppResultBean getCustomerDetails(String customerCode) {
		// TODO Auto-generated method stub
		return mobileAppDAO.getCustomerDetails(customerCode);
	}
	@Override
	public boolean signUp(EmpmasterBean objEmpmasterBean) {
		// TODO Auto-generated method stub
		return mobileAppDAO.signUp(objEmpmasterBean);
	}

	
	@Override
	public MobileAppResultBean registerEmployee(MobLoginBean userLogin) throws Exception {
		// TODO Auto-generated method stub
		MobileAppResultBean resultBean =new MobileAppResultBean();
		
		String username=userLogin.getUserId();
		String userId=username.toUpperCase();
		UserDetail user = userMasterServiceDAO.loadUserByUsername(userId);
		user.setProfileImg(File.separator+"profileimg"+File.separator+user.getProfileImg());
		EmpmasterBean extradet = mobileAppDAO.getExtraDetEmp(user.getUserId());
		if (StringUtils.isBlank(user.getUserId())) {
			resultBean.setMessage("Username not found.");
			resultBean.setSuccess(false);
		}else if (!(user.getPassword()).equals(CommonUtil.encrypt(userLogin.getPassword()))) {
			resultBean.setMessage("Wrong password.");
			resultBean.setSuccess(false);
		}else{
			resultBean.setUserDetail(user);
			resultBean.setUserCreatedBy(extradet.getCreatedBy());
			resultBean.setSuccess(true);
			resultBean.setMessage("Registered Successfully");
		}
		return resultBean;
	}

	@Override
	public MobileAppResultBean getPortToPortChart(String pol, String pod, String customerCode) {
		// TODO Auto-generated method stub
		return mobileAppDAO.getPortToPortChart(pol, pod, customerCode);
	}

	@Override
	public MobileAppResultBean getPortList() {
		// TODO Auto-generated method stub
		return mobileAppDAO.getPortList();
	}

	@Override
	public boolean checkRegisteredEmp(String empId) {
		// TODO Auto-generated method stub
		return mobileAppDAO.checkRegisteredEmp(empId);
	}

	@Override
	public boolean logout(String employeeId) {
		// TODO Auto-generated method stub
		return mobileAppDAO.logout(employeeId);
	}

	@Override
	public List<CommentsBean> getCommentList(String customerCode) {
		// TODO Auto-generated method stub
		return mobileAppDAO.getCommentList(customerCode);
	}

	@Override
	public MobileAppResultBean saveComment(String customerCode, String deviceId, String comment,String followUpDate,String assignedTo,String personmet) {
		// TODO Auto-generated method stub
		return mobileAppDAO.saveComment(customerCode, deviceId, comment,followUpDate,assignedTo,personmet);
	}

	@Override
	public MobileAppResultBean getPortIsoList() {
		// TODO Auto-generated method stub
		return mobileAppDAO.getPortIsoList();
	}

	@Override
	public List<CompleteListBean> getCustomerListForAll() {
		// TODO Auto-generated method stub
		return mobileAppDAO.getCustomerListForAll();
	}

	@Override
	public MobileAppResultBean getPortToPortISOChart(String pol, String pod, String customerCode) {
		// TODO Auto-generated method stub
		return mobileAppDAO.getPortToPortISOChart(pol, pod, customerCode);
	}

	@Override
	public List<SelectivityBean> getEmpList() {
		// TODO Auto-generated method stub
		return mobileAppDAO.getEmpList();
	}

	@Override
	public List<NotificationBean> getNotificationDtl(String empId) {
		// TODO Auto-generated method stub
		return mobileAppDAO.getNotificationDtl(empId);
	}

	@Override
	public MobileAppResultBean updateNotification(String empId,String mloCommId) {
		// TODO Auto-generated method stub
		return mobileAppDAO.updateNotification(empId,mloCommId);
	}

	@Override
	public List<CommonUtilityBean> getSubAccountCodeListTradeDebtorsCR(String userId) {
		
		return mobileAppDAO.getSubAccountCodeListTradeDebtorsCR(userId);
	}

	@Override
	public MobileAppResultBean getScheduleVoyageList() throws Exception {
		// TODO Auto-generated method stub
		MobileAppResultBean objAppResultBean=new MobileAppResultBean();
		objAppResultBean.setScheduleVoyageList(scheduleVoyageDAO.getScheduleVoyageList(null, null, null));
		if(	objAppResultBean.getScheduleVoyageList().size() > 0	){
			objAppResultBean.setSuccess(true);
		}else{
			objAppResultBean.setSuccess(false);
		}
		return objAppResultBean ;
	}

	@Override
	public MobileAppResultBean getScheduleVoyageList(String vesselCode, String serviceCode) {
		// TODO Auto-generated method stub
		MobileAppResultBean objMobileAppResultBean = new MobileAppResultBean();
		List<VoyageScheduleDtlBean> portList = new ArrayList<>();
		List<VoyageScheduleDtlBean> voyageScheduleDtlList = new ArrayList<>();
		List<VoyageScheduleDtlBean> actualVoyageScheduleDtlList = new ArrayList<>();
		List<MobileAppBean> lsMobileAppdtls=new ArrayList<>();
		List<MobileAppBean> lsGlobalMobileAppdtls=new ArrayList<>();
		List<MobileAppBean> lpushMobileAppdtls=null;

		MobileAppBean objSerAppBean=null;
		MobileAppBean itrObjSerAppBean=null;
		String lastActualVoyageId = "";
		String lastActualEts = "";
		String actulaVoyageIds="";
		Set<String> voyageSet=new HashSet<>();
		try{
			/**
			 *  Port List
			 */
			portList = scheduleVoyageDAO.getPortList(serviceCode);
			actualVoyageScheduleDtlList = scheduleVoyageDAO.getActualVoyageDtlList(vesselCode, serviceCode,"V");
			if (actualVoyageScheduleDtlList.size() > 0) {
				lastActualVoyageId = actualVoyageScheduleDtlList.get(actualVoyageScheduleDtlList.size() - 1).getVoyageId();
				lastActualEts = actualVoyageScheduleDtlList.get(actualVoyageScheduleDtlList.size() - 1).getEts();
			}
			for(VoyageScheduleDtlBean objOfActualVoyage : actualVoyageScheduleDtlList){
					actulaVoyageIds+="'"+objOfActualVoyage.getVesselCode().trim().concat(objOfActualVoyage.getVoyageId().trim())+"',";
			}
			if(!actulaVoyageIds.isEmpty())
				actulaVoyageIds=actulaVoyageIds.substring(0,actulaVoyageIds.lastIndexOf(","));
			
			voyageScheduleDtlList = scheduleVoyageDAO.getVoyageScheduleDtlList(vesselCode, serviceCode, portList, "14",
					actualVoyageScheduleDtlList.size(), lastActualVoyageId, lastActualEts,"V",actulaVoyageIds);
			SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
			SimpleDateFormat sformat = new SimpleDateFormat("E dd/MM/yyyy HH:mm");
			Date date =null;
			Calendar calendar =null;
			for(VoyageScheduleDtlBean itrActualVoyageScheduleDtlList : actualVoyageScheduleDtlList){
				objSerAppBean =new MobileAppBean();
				
				String etaStr = itrActualVoyageScheduleDtlList.getEta();
				int bertHrs=  CommonExcelUtils.convertStringToInt(itrActualVoyageScheduleDtlList.getBerthingHour());
				int bertMin = CommonExcelUtils.convertStringToInt(itrActualVoyageScheduleDtlList.getBerthingMin());
				
				// ETB calculation
				date = dateFormat.parse(etaStr);
				calendar = Calendar.getInstance();
				calendar.setTime(date);
				calendar.add(Calendar.HOUR, bertHrs);
				calendar.add(Calendar.MINUTE, bertMin);
				String etbStrg = dateFormat.format(calendar.getTime());				
				Date eta = dateFormat.parse(itrActualVoyageScheduleDtlList.getEta());
				Date etb = dateFormat.parse(etbStrg);
				Date ets = dateFormat.parse(itrActualVoyageScheduleDtlList.getEts());
				
				objSerAppBean.setVoyageId(itrActualVoyageScheduleDtlList.getVesselCode().concat(itrActualVoyageScheduleDtlList.getVoyageId()));
				objSerAppBean.setPort(itrActualVoyageScheduleDtlList.getStartPort());	
				objSerAppBean.setEta(sformat.format(eta));
				objSerAppBean.setEtb(sformat.format(etb));
				objSerAppBean.setEts(sformat.format(ets));
				voyageSet.add(objSerAppBean.getVoyageId());
				lsMobileAppdtls.add(objSerAppBean);
			}
			int indexSeq=1;
			for(VoyageScheduleDtlBean itrVoyageScheduleDtlList : voyageScheduleDtlList){
				objSerAppBean =new MobileAppBean();
				
				String etaStr = itrVoyageScheduleDtlList.getEta();
				int bertHrs=  CommonExcelUtils.convertStringToInt(itrVoyageScheduleDtlList.getBerthingHour());
				int bertMin = CommonExcelUtils.convertStringToInt(itrVoyageScheduleDtlList.getBerthingMin());
				int portHrs =CommonExcelUtils.convertStringToInt(itrVoyageScheduleDtlList.getPortHour());
				int portMin = CommonExcelUtils.convertStringToInt(itrVoyageScheduleDtlList.getPortMin());
		
				// ETB calculation
				date = dateFormat.parse(etaStr);
				calendar = Calendar.getInstance();
				calendar.setTime(date);
				calendar.add(Calendar.HOUR, bertHrs);
				calendar.add(Calendar.MINUTE, bertMin);
				String etBerth = dateFormat.format(calendar.getTime());				

				
				// ETs calculation
				date = dateFormat.parse(etBerth);
				calendar = Calendar.getInstance();
				calendar.setTime(date);
				calendar.add(Calendar.HOUR, portHrs);
				calendar.add(Calendar.MINUTE, portMin);
				String etSailing = dateFormat.format(calendar.getTime());
				
				Date eta = dateFormat.parse(etaStr);
				Date etb = dateFormat.parse(etBerth);
				Date ets = dateFormat.parse(etSailing);
				
				objSerAppBean.setVoyageId(itrVoyageScheduleDtlList.getVesselCode().concat(itrVoyageScheduleDtlList.getVoyageId()));
				objSerAppBean.setEta(sformat.format(eta));
				objSerAppBean.setEtb(sformat.format(etb));
				objSerAppBean.setEts(sformat.format(ets));
				objSerAppBean.setPort(itrVoyageScheduleDtlList.getStartPort());
				
				voyageSet.add(objSerAppBean.getVoyageId());
				lsMobileAppdtls.add(objSerAppBean);
			}
			
			for(String voyage:voyageSet){
				itrObjSerAppBean=new MobileAppBean();
				lpushMobileAppdtls=new ArrayList<>();
				for(MobileAppBean objBean:lsMobileAppdtls){
					if(voyage.equalsIgnoreCase(objBean.getVoyageId())){
						objSerAppBean =new MobileAppBean();
						objSerAppBean.setVoyageId(objBean.getVoyageId());
						objSerAppBean.setPort(objBean.getPort());
						objSerAppBean.setEta(objBean.getEta());
						objSerAppBean.setEtb(objBean.getEtb());
						objSerAppBean.setEts(objBean.getEts());
						lpushMobileAppdtls.add(objSerAppBean);
					}
				}
				itrObjSerAppBean.setVoyageId(voyage);
				itrObjSerAppBean.setLsscheduleDetails(lpushMobileAppdtls);
				lsGlobalMobileAppdtls.add(itrObjSerAppBean);
			}
			
			Collections.sort(lsGlobalMobileAppdtls,new scheduleServiceComparable());
			
			objMobileAppResultBean.setScheduleDetails(lsGlobalMobileAppdtls);
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		
		return objMobileAppResultBean;
	}

	@Override
	public CustomMasterBean getCustomCommDetail(String mloCode, String validfrom, String validtill) {
		// TODO Auto-generated method stub
		return mobileAppDAO.getCustomCommDetail(mloCode, validfrom, validtill);
	}
	
	@Override
	public void excelexport(String mloCode, String validfrom, String validtill, String filepath, String fileNme) {
		
		
		String Formcode = "F3523";
		String Exporttype=".xlsx";
		String ExportName="KYC_DETAILES";

		try {
			CustomMasterBean bean = mobileAppDAO.getCustomCommDetail(mloCode, validfrom, validtill);
			List<MobileCustCommDetail> list= bean.getMobileCustCommDetail();
			if (list == null || list.size() == 0) {		 
				MobileCustCommDetail lbean = new MobileCustCommDetail();
				list.add(lbean);
			}
			if (list.size() > 0) {
				String fName = "/" + fileNme + ".xlsx";
				String fileName = filepath + fName;
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
		 
			
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Cust Code","Cust Name","Meeting/Call Date", "Referral Source", "Next FollowUp Date", "Communication",
							"Direction", "Subject", "Message", "Assigned To", "Person Met"
							 );
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers, list, "customId,custname,meetCallDate,referral,nextFollowUpDate,customCommunicate,customBound,"
					+ "subject,message,assignedName,personmet", os);
				} catch (Exception e) {
				}
				
				ExportLogBean exportLogBean = new ExportLogBean();
				exportLogBean.setFormcode(Formcode);
				exportLogBean.setExporttype(Exporttype);
				exportLogBean.setExportName(ExportName);
				exportdao.InsertExportLog(exportLogBean);
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}

	}
	
	@Override
	public List<PaymentInformationBean> getPaymentInformationList(int limit, int offset) throws Exception {

		return mobileAppDAO.getPaymentInformationList();
	}
	
	@Override
	public boolean approvePaymentOrder(List<String> alApprovedList, List<String> alPendingList, String userId) {
		UserDetail user = null;
		try {
			user = userMasterServiceDAO.loadUserByUsername(userId.toUpperCase());
		} catch (CustomException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return mobileAppDAO.approvePaymentOrder(alApprovedList, alPendingList, user.getUserId());
	}

	@Override
	public List<DisbursementInvoiceBean> getDisbursemenrInvoiceList() {
		// TODO Auto-generated method stub
		return mobileAppDAO.getDisbursemenrInvoiceList();
	}
	
	@Override
	public DisbursementInvoiceResultBean approveNew(DisbursementInvoiceBean objDisbursementInvoiceBean) throws Exception {
		UserDetail user = null;
		try {
			user = userMasterServiceDAO.loadUserByUsername(objDisbursementInvoiceBean.getUserId().toUpperCase());
			objDisbursementInvoiceBean.setUserId(user.getUserId());
		} catch (CustomException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return objDisbursementInvoiceDao.approveNew(objDisbursementInvoiceBean);
	}

	@Override
	public List<PurchaseInvoiceListBean> getPurchaseInvHdrDraftList(String formCode, String userId) throws CustomException {
		// TODO Auto-generated method stub
		return mobileAppDAO.getPurchaseInvHdrDraftList(formCode, userId);
	}
	
	
	@Override
	public MobileAppResultBean appleRegister(EmpmasterBean objEmp) {
		// TODO Auto-generated method stub
		if (objEmp.getProfileImg() != null) {

			try {
				if (!"".equals(objEmp.getProfileImg()) && objEmp.getProfileImg() != null) {
					String file1[] = objEmp.getProfileImg().split(",");
					BufferedImage image = null;
					byte[] imageByte;
					BASE64Decoder decoder = new BASE64Decoder();
					imageByte = decoder.decodeBuffer(file1[1]);
					ByteArrayInputStream bis = new ByteArrayInputStream(imageByte);
					image = ImageIO.read(bis);
					bis.close();
					Timestamp timestamp = new Timestamp(System.currentTimeMillis());
					String currentTimeStamp = objEmp.getEmpName() + "_" + timestamp.getTime();
					String filePath =profileImgAbsPath + currentTimeStamp + ".jpeg";
					// write the image to a file
					File outputfile = new File(filePath);
					ImageIO.write(image, "jpeg", outputfile);
					objEmp.setProfileImg(currentTimeStamp + ".jpeg");	
				} else {
					String imgServerUrl = "currentTimeStamp.jpeg";
					objEmp.setProfileImg(imgServerUrl);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return mobileAppDAO.appleRegister(objEmp);
	}
}
