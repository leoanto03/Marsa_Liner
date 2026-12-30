package com.feedertech.operations.voyage.thirdPartyVoyage;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.voyage.planVoyage.PriorityAllocation;
import com.feedertech.operations.voyage.planVoyage.VoyageBean;

@Service
public class ThirdPartyVoyageServiceImpl implements ThirtyPartyVoyageService {

	@Autowired
	ThirdPartyVoyageDAO thirdPartyVoyageDAO;

	@Override
	public List<ThirdPartyVoyageBean> getVoyageList(ThirdPartyVoyageBean thirdPartyVoyageBean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return thirdPartyVoyageDAO.getVoyageList(thirdPartyVoyageBean, userDetails.getUserId());
	}

	@Override
	public List<ThirdPartyVoyageBean> getThirdPartyVoyageList(ThirdPartyVoyageBean thirdPartyVoyageBean, String formCode) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return thirdPartyVoyageDAO.getThirdPartyVoyageList(thirdPartyVoyageBean, formCode, userDetails.getUserId());
	}

	@Override
	public List<ThirdPartyVoyageBean> getVesselList(String formCode) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return thirdPartyVoyageDAO.getVesselList(formCode, userDetails.getUserId());
	}

	@Override
	public List<ThirdPartyVoyageBean> getActivityTypes() throws Exception {
		return thirdPartyVoyageDAO.getActivityTypes();
	}

	@Override
	public List<ThirdPartyVoyageBean> getServiceList(ThirdPartyVoyageBean ThirdPartyVoyageBean, String companyCode) throws Exception {
		return thirdPartyVoyageDAO.getServiceList(ThirdPartyVoyageBean, companyCode);
	}

	@Override
	public List<ThirdPartyVoyagePortBean> getPortList(ThirdPartyVoyageBean ThirdPartyVoyageBean) throws Exception {
		return thirdPartyVoyageDAO.getPortList(ThirdPartyVoyageBean);
	}

	@Override
	public List<ThirdPartyVoyagePortBean> getVoyageDtlList(ThirdPartyVoyageBean ThirdPartyVoyageBean, List<ThirdPartyVoyagePortBean> portList)
			throws Exception {
		return thirdPartyVoyageDAO.getVoyageDtlList(ThirdPartyVoyageBean, portList);
	}

	@Override
	public String getDistance(String fromPort, String toPort) throws Exception {
		return thirdPartyVoyageDAO.getDistance(fromPort, toPort);
	}

	@Override
	public String saveThirdPartyVoyage(ThirdPartyVoyageResultBean ThirdPartyVoyageResultBean) {
		return thirdPartyVoyageDAO.saveThirdPartyVoyage(ThirdPartyVoyageResultBean);
	}

	@Override
	public List<ThirdPartyVoyageBean> getEditVoyageHeader(ThirdPartyVoyageBean ThirdPartyVoyageBean) throws Exception {
		return thirdPartyVoyageDAO.getEditVoyageHeader(ThirdPartyVoyageBean);
	}

	@Override
	public List<ThirdPartyVoyagePortBean> getEditVoyageDtlList(ThirdPartyVoyageBean ThirdPartyVoyageBean) throws Exception {
		return thirdPartyVoyageDAO.getEditVoyageDtlList(ThirdPartyVoyageBean);
	}

	@Override
	public ThirdPartyVoyageResultBean updateThirdPartyVoyage(ThirdPartyVoyageResultBean ThirdPartyVoyageResultBean) {
		return thirdPartyVoyageDAO.updateThirdPartyVoyage(ThirdPartyVoyageResultBean);
	}

	@Override
	public boolean deleteThirdPartyVoyage(String voyageId) {
		return thirdPartyVoyageDAO.deleteThirdPartyVoyage(voyageId);
	}

	@Override
	public List<ThirdPartyVoyageBean> getMloList(String voyageID) throws Exception {
		if(CommonExcelUtils.checkEmptyString(voyageID).equals("")){
			return thirdPartyVoyageDAO.getMloList();
		}else{
			return thirdPartyVoyageDAO.getMloList(voyageID);	
		}
	}

	@Override
	public boolean checkServiceExist(ThirdPartyVoyageBean partyVoyageBean, String companyCode) {
		// TODO Auto-generated method stub
		return thirdPartyVoyageDAO.checkServiceExist(partyVoyageBean, companyCode);
	}

	@Override
	public String getLocationOfService(String serviceId) {
		// TODO Auto-generated method stub
		return thirdPartyVoyageDAO.getLocationOfService(serviceId);
	}

	@Override
	public boolean sendMail(ThirdPartyVoyageResultBean resultBean) {
		boolean result = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		List<ThirdPartyVoyageBean> portlist = new ArrayList<>();
		try {

			Email email = new Email();
			String[] tempToEmailId = new String[] {userDetails.getEmail()};
			//String[] tempToEmailId = new String[] { "sundar90mdu@gmail.com","sundarrajan@paragondynamics.in" };
			StringBuffer sb = new StringBuffer();
			String path = "";
			String[] ccEmailAddress = new String[]{"support@paragondynamics.in", "appsupport@marsaocean.com" };
			
			//String[] ccEmailAddress = new String[]{"sundar90mdu@gmail.com"};
			
			sb.append("<html><body>");
			sb.append("<div>Dear All,</div><br>");
			sb.append("<div style=\"width:100%;color:red;\">" + resultBean.getMessage() + "</div>");

			portlist = thirdPartyVoyageDAO.getDeletePortLsit(resultBean);

			if (portlist != null && !portlist.isEmpty()) {
			    sb.append("<br>");

			    sb.append("<table align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'>"
			            + "<tr><td align='center'><font face='Verdana' size='2' color='blue'><b>"
			            + "The following Ports-related Booking has a sequence mismatch:</b></font></td></tr></table><br>");

			    sb.append("<table align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='50%'>"
			            + "<tr style='background-color: Green;'>"
			            + "<td align='center' width='5%' height='22'><font face='Verdana' size='2' color='white'><b>POL</b></font></td>"
			            + "<td align='center' width='5%' height='22'><font face='Verdana' size='2' color='white'><b>POL SEQ</b></font></td>"
			            + "<td align='center' width='5%' height='22'><font face='Verdana' size='2' color='white'><b>POD</b></font></td>"
			            + "<td align='center' width='5%' height='22'><font face='Verdana' size='2' color='white'><b>POD SEQ</b></font></td>"
			            + "<td align='center' width='5%' height='22'><font face='Verdana' size='2' color='white'><b>Loading Apprd Status</b></font></td>"
			            + "</tr>");

			    for (ThirdPartyVoyageBean obj : portlist) {
			        sb.append("<tr>"
			                + "<td align='center' width='5%' height='22'>" + obj.getPol() + "</td>"
			                + "<td align='center' width='5%' height='22'>" + obj.getPolseq() + "</td>"
			                + "<td align='center' width='5%' height='22'>" + obj.getPod() + "</td>"
			                + "<td align='center' width='5%' height='22'>" + obj.getPodseq() + "</td>"
							+ "<td align='center' width='5%' height='22'>" + obj.getText() + "</td>"
			                + "</tr>");
			    }
			    sb.append("</table>");
			    sb.append("<br>");
			}

			sb.append("</body></html>");

			email.setBodyHtml(sb.toString());
			
			System.out.print(email.getBodyHtml());
			
			email.setFromEmailAddress("appsupport@marsaocean.com");
			email.setToEmailAddress(tempToEmailId);
			email.setCcEmailAddress(ccEmailAddress);
			email.setSubject("Third Party [VSL- " + resultBean.getThirtyPartyVoyageHeader().getVesselName() + " and Voyage- "
					+ resultBean.getThirtyPartyVoyageHeader().getVoyageId() + "]");
			MailUtility.sendMail(email, "");
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public ThirdPartyVoyageResultBean checkPurchaseQuotValid(ThirdPartyVoyageResultBean thirdPartyVoyageResultBean) {
		// TODO Auto-generated method stub
		return thirdPartyVoyageDAO.checkPurchaseQuotValid(thirdPartyVoyageResultBean);
	}

	@Override
	public boolean checkValidationDate(String voyageId) {
		// TODO Auto-generated method stub
		return thirdPartyVoyageDAO.checkValidationDate(voyageId);
	}

	@Override
	public boolean sendMailForPurchaseQuote(ThirdPartyVoyageResultBean resultBean) {
		boolean result = false;
		try {

			Email email = new Email();
			String[] tempToEmailId = new String[] { "marsafeeders@gmail.com" };
			StringBuffer sb = new StringBuffer();
			String path = "";
			//String[] ccEmailAddress = new String[]{"sundar90mdu@gmail.com"};
			sb.append("<html><body>");
			sb.append("<div>Dear All,</div><br>");
			sb.append("<div style=\"width:100%;color:blue;\">" + resultBean.getPurchaseQuotMailMsg() + "</div></body></html>");
			email.setBodyHtml(sb.toString());
			email.setFromEmailAddress("appsupport@marsaocean.com");
			email.setToEmailAddress(tempToEmailId);
			//email.setCcEmailAddress(ccEmailAddress);
			email.setSubject("Purchase Quote [VSL- " + resultBean.getThirtyPartyVoyageHeader().getVesselName() + " and Voyage- "
					+ resultBean.getThirtyPartyVoyageHeader().getVoyageId() + "]");
			MailUtility.sendMail(email, "");
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public String getCompanyOfService(ThirdPartyVoyageBean thirtyPartyVoyageHeader) {
		// TODO Auto-generated method stub
		return thirdPartyVoyageDAO.getCompanyOfService(thirtyPartyVoyageHeader);
	}

	@Override
	public List<ThirdPartyVoyageBean> getVesselListWithOutOwnParty(String formCode) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return thirdPartyVoyageDAO.getVesselListWithOutOwnParty(formCode, userDetails.getUserId());
	}
	
	@Override
	public List<ThirdPartyVoyageBean> getVesselListWithOutOwnParty1(String formCode) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return thirdPartyVoyageDAO.getVesselListWithOutOwnParty(formCode, userDetails.getUserId());
	}

	@Override
	public ThirdPartyVoyageBean checkPortAvailInSectorMaster(String sectorCode, List<ThirdPartyVoyagePortBean> list) {
		// TODO Auto-generated method stub
		ThirdPartyVoyageBean beanValue = new ThirdPartyVoyageBean();
		boolean condition = false;
		String errorMsg = "";
		try {
			int i = 1;
			for (ThirdPartyVoyagePortBean voyagePortBean : list) {
				if (voyagePortBean.getFromPort() != null && !voyagePortBean.getFromPort().isEmpty()) {
					if (!thirdPartyVoyageDAO.checkPortAvailInSectorMaster(sectorCode, voyagePortBean.getFromPort().trim().toString())) {
						condition = true;
						errorMsg = "Row "+ i+ " : From Port is not availalble in the Sector Master.";
						break;
					}
				}

				if (voyagePortBean.getToPort() != null && !voyagePortBean.getToPort().isEmpty()) {
					if (!thirdPartyVoyageDAO.checkPortAvailInSectorMaster(sectorCode, voyagePortBean.getToPort().trim().toString())) {
						condition = true;
						errorMsg = "Row "+ i+ " : To Port is not availalble in the Sector Master.";
						break;
					}
				}
				i++;
			}
			beanValue.setPortCheckInServiceMaster(condition);
			beanValue.setMessge(errorMsg);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanValue;
	
	}

	@Override
	public ThirdPartyVoyageBean checkSamePortPair(List<ThirdPartyVoyagePortBean> list) {
		// TODO Auto-generated method stub
		ThirdPartyVoyageBean beanValue = new ThirdPartyVoyageBean();
		boolean condition = false;
		String errorMsg = "";
		try {
			int i = 0;
			for (ThirdPartyVoyagePortBean voyagePortBean : list) {
				if ((voyagePortBean.getFromPort() != null && !voyagePortBean.getFromPort().isEmpty()) && (voyagePortBean.getToPort() != null && !voyagePortBean.getToPort().isEmpty())) {
					if (voyagePortBean.getFromPort().trim().toString().equalsIgnoreCase(voyagePortBean.getToPort().trim())) {
						condition = true;
						errorMsg = "Row "+ i+1;
						break;
					}
				}
				i++;
			}
			beanValue.setSamePolPodCheck(condition);
			beanValue.setMessge(errorMsg);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanValue;
	
	}

	@Override
	public ThirdPartyVoyageBean prePODandCurrPOLmatch(List<ThirdPartyVoyagePortBean> list) {
		// TODO Auto-generated method stub
		ThirdPartyVoyageBean beanValue = new ThirdPartyVoyageBean();
		boolean condition = false;
		String errorMsg = "";
		try {
			for (int i=0;i < list.size();i++) {
				if (i > 0) {
					ThirdPartyVoyagePortBean voyagePortBeanPrevious = list.get(i-1);
					ThirdPartyVoyagePortBean voyagePortBeanCurrent = list.get(i);
				if ((voyagePortBeanCurrent.getFromPort() != null && !voyagePortBeanCurrent.getFromPort().isEmpty()) && (voyagePortBeanPrevious.getToPort() != null && !voyagePortBeanPrevious.getToPort().isEmpty())) {
					if (!voyagePortBeanCurrent.getFromPort().trim().toString().equalsIgnoreCase(voyagePortBeanPrevious.getToPort().trim().toString())) {
						condition = true;
						errorMsg = "Row "+ (i + 1);
						break;
					}
				}
				}
			}
			beanValue.setPrePODandCrrPOLCheck(condition);
			beanValue.setMessge(errorMsg);
		} catch (Exception e) {
			e.printStackTrace();
			condition = false;
		}
		return beanValue;
	
	}

	@Override
	public boolean saveVoyagePriority(ThirdPartyVoyageResultBean thirdPartyVoyageResultBean, String userId) {
		// TODO Auto-generated method stub
		return thirdPartyVoyageDAO.saveVoyagePriority(thirdPartyVoyageResultBean, userId);
	}

	@Override
	public List<PriorityAllocation> editVoyagePriority(String voyageId) {
		// TODO Auto-generated method stub
		return thirdPartyVoyageDAO.editVoyagePriority(voyageId);
	}

	@Override
	public List<PriorityAllocation> editVesselAllocation(String voyageId) {
		// TODO Auto-generated method stub
		return  thirdPartyVoyageDAO.editVesselAllocation(voyageId);
	}

	@Override
	public List<PriorityAllocation> getVesselAllocationList(VoyageBean voyageBean) {
		// TODO Auto-generated method stub
		return  thirdPartyVoyageDAO.getVesselAllocationList(voyageBean);
	}

	@Override
	public List<PriorityAllocation> getPriorityAllocationList(VoyageBean voyageBean) {
		// TODO Auto-generated method stub
		return  thirdPartyVoyageDAO.getPriorityAllocationList(voyageBean);
	}


	@Override
	public boolean getVoyPortRotCheck(String voyage) {
		return thirdPartyVoyageDAO.getVoyPortRotCheck(voyage);
	}

	@Override
	public boolean checkVoyageClosed(String voyageId) throws Exception {
		return thirdPartyVoyageDAO.checkVoyageClosed(voyageId);
	}

	@Override
	public boolean checkglvoyage(String voyageId) {
		// TODO Auto-generated method stub
		return thirdPartyVoyageDAO.checkglvoyage(voyageId);
	}

	@Override
	public void exportExcel(ThirdPartyVoyageBean bean, String filePath) throws Exception {
		thirdPartyVoyageDAO.exportExcel(bean, filePath);
	}
	
}
