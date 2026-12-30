package com.feedertech.operations.voyage.planVoyage;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;

@Service
public class PlanVoyageServiceImpl implements PlanVoyageService {

	@Autowired
	PlanVoyageDAO planVoyageDAO;

	@Override
	public List<VoyageBean> getVoyageList(VoyageBean voyageBean) throws Exception {
		return planVoyageDAO.getVoyageList(voyageBean);
	}

	@Override
	public List<VoyageBean> getPlanVoyageList(VoyageBean voyage) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return planVoyageDAO.getPlanVoyageList(voyage, userDetails.getUserId());
	}

	@Override
	public List<VoyageBean> getVesselList(String formCode) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return planVoyageDAO.getVesselList(formCode, userDetails.getUserId());
	}

	
	@Override
	public List<VoyageBean> getCompanyList(String formCode) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return planVoyageDAO.getCompanyList(formCode, userDetails.getUserId());
	}
	@Override
	public List<VoyageBean> getActivityTypes() throws Exception {
		return planVoyageDAO.getActivityTypes();
	}

	@Override
	public List<VoyageBean> getServiceList(VoyageBean voyageBean, String companyCode) throws Exception {
		return planVoyageDAO.getServiceList(voyageBean, companyCode);
	}

	@Override
	public List<VoyagePortBean> getPortList(VoyageBean voyageBean) throws Exception {
		return planVoyageDAO.getPortList(voyageBean);
	}

	@Override
	public List<VoyagePortBean> getVoyageDtlList(VoyageBean voyageBean) throws Exception {
		return planVoyageDAO.getVoyageDtlList(voyageBean);
	}

	@Override
	public String getDistance(String fromPort, String toPort,String sector) throws Exception {
		return planVoyageDAO.getDistance(fromPort, toPort,sector);
	}

	@Override
	public PlanVoyageResultBean savePlanVoyage(PlanVoyageResultBean planVoyageResultBean) {
		return planVoyageDAO.savePlanVoyage(planVoyageResultBean);
	}

	@Override
	public Boolean checkPrevVoyageDate(PlanVoyageResultBean planVoyageResultBean) {
		return planVoyageDAO.checkPrevVoyageDate(planVoyageResultBean);
	} 
	
	@Override
	public Boolean checkPrevVoyageDateUpdate(PlanVoyageResultBean planVoyageResultBean) {
		return planVoyageDAO.checkPrevVoyageDateUpdate(planVoyageResultBean);
	}

	@Override
	public List<VoyageBean> getEditVoyageHeader(VoyageBean voyageBean) throws Exception {
		return planVoyageDAO.getEditVoyageHeader(voyageBean);
	}

	@Override
	public List<VoyagePortBean> getEditVoyageDtlList(VoyageBean voyageBean) throws Exception {
		return planVoyageDAO.getEditVoyageDtlList(voyageBean);
	}

	@Override
	public PlanVoyageResultBean updatePlanVoyage(PlanVoyageResultBean planVoyageResultBean) {
		return planVoyageDAO.updatePlanVoyage(planVoyageResultBean);
	}
	
	@Override
	public PlanVoyageResultBean updatePlanVoyagecoastal(PlanVoyageResultBean planVoyageResultBean) {
		return planVoyageDAO.updatePlanVoyagecoastal(planVoyageResultBean);
	}

	@Override
	public PlanVoyageResultBean deletePlanVoyage(String voyageId) {
		return planVoyageDAO.deletePlanVoyage(voyageId);
	}

	@Override
	public PlanVoyageResultBean checkClosedVoyage(VoyageBean voyageBean) throws Exception {
		return planVoyageDAO.checkClosedVoyage(voyageBean);
	}

	@Override
	public boolean checkVoyageClosed(String voyageId) throws Exception {
		return planVoyageDAO.checkVoyageClosed(voyageId);
	}

	@Override
	public List<VoyageBean> getTerminalList() throws Exception {
		return planVoyageDAO.getTerminalList();
	}

	@Override
	public List<VoyageBean> getMloList() throws Exception {
		return planVoyageDAO.getMloList();
	}

	@Override
	public boolean checkCharterHireDate(String schhStartDate, String schEndDate, String vesselCode) {
		return planVoyageDAO.checkCharterHireDate(schhStartDate, schEndDate, vesselCode);
	}

	@Override
	public boolean checkInsuranceDate(String schhStartDate, String schEndDate, String vesselCode) {
		return planVoyageDAO.checkInsuranceDate(schhStartDate, schEndDate, vesselCode);
	}

	@Override
	public boolean checkInsurancePIDate(String schhStartDate, String schEndDate, String vesselCode) {
		return planVoyageDAO.checkInsurancePIDate(schhStartDate, schEndDate, vesselCode);
	}

	@Override
	public boolean sendMail(PlanVoyageResultBean planVoyageResultBean) {
		boolean result = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			Email email = new Email();
			String[] tempToEmailId = new String[] { "appsupport@marsaocean.com", "appsupport@marsaocean.com" };
 			StringBuffer sb = new StringBuffer();
			String path = "";
			String toCCMailIds = "gopi@paragondynamics.in,marsafeeders@gmail.com";
 			String[] ccEmailAddress = toCCMailIds.split(",");
			sb.append("<html><body>");
			sb.append("<div>Dear Commercial team,</div><br>");
			sb.append("<div style=\"width:100%;color:red;\">" + planVoyageResultBean.getMessage() + "</div></body></html>");
			email.setBodyHtml(sb.toString());
			email.setFromEmailAddress("appsupport@marsaocean.com");
			email.setToEmailAddress(tempToEmailId);
			email.setCcEmailAddress(ccEmailAddress);
			email.setSubject("Plan Voyage [VSL- " + planVoyageResultBean.getPlanVoyageHeader().getVesselName() + " and Voyage- "
					+ planVoyageResultBean.getPlanVoyageHeader().getVoyageId() + "]");
			System.out.println("Mail Plan Voyage [VSL- " + planVoyageResultBean.getPlanVoyageHeader().getVesselName() + " and Voyage- "
					+ planVoyageResultBean.getPlanVoyageHeader().getVoyageId() + "]-"+userDetails.getUserId());
			MailUtility.sendMail(email, "");
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public boolean sendMailforInsurance(PlanVoyageResultBean planVoyageResultBean) {
		boolean result = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			Email email = new Email();
			String[] tempToEmailId = new String[] { "appsupport@marsaocean.com"};
			StringBuffer sb = new StringBuffer();
			String toCCMailIds = "support@paragondynamics.in";
			String[] ccEmailAddress = toCCMailIds.split(",");
			sb.append("<html><body>");
			sb.append("<div>Dear Commercial team,</div><br>");

			sb.append("<div style=\"width:100%;color:red;font-weight: bold;\"> Insurance not available for this vessel! </div><br><div>Voyage Start Date : "+planVoyageResultBean.getPlanVoyageHeader().getSchStartDate()+"</div><br><div>Voyage End Date : "+planVoyageResultBean.getPlanVoyageHeader().getSchEndDate()+"</div></body></html>");
			email.setBodyHtml(sb.toString());
			email.setFromEmailAddress("appsupport@marsaocean.com");
			email.setToEmailAddress(tempToEmailId);
			email.setCcEmailAddress(ccEmailAddress);
			email.setSubject("Insurance not available for the Voyage - "+ planVoyageResultBean.getPlanVoyageHeader().getVoyageId());
			MailUtility.sendMail(email, "");
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	@Override
	public boolean sendMailForSeqChanges(PlanVoyageResultBean planVoyageResultBean) {
		boolean result = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<VoyageBean> portlist = new ArrayList<>();
		try {

			Email email = new Email();
			String[] tempToEmailId = new String[] {userDetails.getEmail()};
			//String[] tempToEmailId = new String[] { "sundar90mdu@gmail.com", "sundar90mdu@gmail.com" };
			StringBuffer sb = new StringBuffer();
			String path = "";
//			String[] ccEmailAddress = new String[]{"support@paragondynamics.in"};
			
			String[] ccEmailAddress = new String[]{"support@paragondynamics.in","appsupport@marsaocean.com", "leo@paragondynamics.in"};
			
			sb.append("<html><body>");
			sb.append("<div>Dear All,</div><br>");
			sb.append("<div style=\"width:100%;color:red;\">" + planVoyageResultBean.getPortAlertMessage() + "</div>");

			portlist = planVoyageDAO.getDeletePortLsit(planVoyageResultBean);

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

			    for (VoyageBean obj : portlist) {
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
			email.setFromEmailAddress("appsupport@marsaocean.com");
			email.setToEmailAddress(tempToEmailId);
			email.setCcEmailAddress(ccEmailAddress);
			email.setSubject("Plan Voyage [VSL- " + planVoyageResultBean.getPlanVoyageHeader().getVesselName() + " and Voyage- "
					+ planVoyageResultBean.getPlanVoyageHeader().getVoyageId() + "]");
			System.out.println("sendMailForSeqChanges Plan Voyage [VSL- " + planVoyageResultBean.getPlanVoyageHeader().getVesselName() + " and Voyage- "
					+ planVoyageResultBean.getPlanVoyageHeader().getVoyageId() + "]-"+userDetails.getUserId());
			MailUtility.sendMail(email, "");
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	
	@Override
	public List<SelectivityBean> getCustomerList() {
		// TODO Auto-generated method stub
		return planVoyageDAO.getCustomerList();
	}

	@Override
	public List<SelectivityBean> getPolList() {
		// TODO Auto-generated method stub
		return planVoyageDAO.getPolList();
	}

	@Override
	public boolean saveVoyagePriority(PlanVoyageResultBean planVoyageResultBean,String userId) {
		// TODO Auto-generated method stub
		return planVoyageDAO.saveVoyagePriority(planVoyageResultBean,userId);
	}

	@Override
	public List<PriorityAllocation> editVoyagePriority(String voyageId) {
		// TODO Auto-generated method stub
		return planVoyageDAO.editVoyagePriority(voyageId);
	}

	@Override
	public List<SelectivityBean> getJvPartnerList() {
		// TODO Auto-generated method stub
		return planVoyageDAO.getJvPartnerList();
	}

	@Override
	public List<PriorityAllocation> getVesselAllocationList(VoyageBean voyageBean) {
		// TODO Auto-generated method stub
		return planVoyageDAO.getVesselAllocationList(voyageBean);
	}

	@Override
	public List<PriorityAllocation> editVesselAllocation(String voyageId) {
		// TODO Auto-generated method stub
		return planVoyageDAO.editVesselAllocation(voyageId);
	}

	@Override
	public List<PriorityAllocation> getPriorityAllocationList(VoyageBean voyageBean) {
		// TODO Auto-generated method stub
		return planVoyageDAO.getPriorityAllocationList(voyageBean);
	}

	@Override
	public boolean checkServiceExist(VoyageBean voyageBean, String companyCode) {
		// TODO Auto-generated method stub
		return planVoyageDAO.checkServiceExist(voyageBean, companyCode);
	}

	@Override
	public String getLocationOfService(String serviceId) {
		// TODO Auto-generated method stub
		return planVoyageDAO.getLocationOfService(serviceId);
	}

	@Override
	public List<SelectivityBean> getVesselListForAccounts(String formCode, VoyageBean voyageBean) {
		// TODO Auto-generated method stub
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return planVoyageDAO.getVesselListForAccounts(formCode, voyageBean,userDetails.getUserId());
	}

	@Override
	public List<SelectivityBean> getActivityTypesForAccounts(VoyageBean voyageBean) {
		// TODO Auto-generated method stub
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return planVoyageDAO.getActivityTypesForAccounts(voyageBean,userDetails.getUserId());
	}

	@Override
	public boolean saveVoyageCreationHeader(PlanVoyageResultBean planVoyageResultBean) {
		// TODO Auto-generated method stub
		return planVoyageDAO.saveVoyageCreationHeader(planVoyageResultBean);
	}

	@Override
	public boolean checkVoyageExist(VoyageBean planVoyageHeader) {
		// TODO Auto-generated method stub
		return planVoyageDAO.checkVoyageExist(planVoyageHeader);
	}

	@Override
	public boolean checkVesselExist(VoyageBean planVoyageHeader) {
		// TODO Auto-generated method stub
		return planVoyageDAO.checkVesselExist(planVoyageHeader);
	}

	@Override
	public List<SelectivityBean> getAllServiceList() {
		// TODO Auto-generated method stub
		return planVoyageDAO.getAllServiceList();
	}

	@Override
	public PlanVoyageResultBean checkVesselVoyage(VoyageBean voyageBean) {
		// TODO Auto-generated method stub
		return planVoyageDAO.checkVesselVoyage(voyageBean);
	}

	@Override
	public List<VoyageBean> getVesselListWithOutThirdParty(String formCode) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return planVoyageDAO.getVesselListWithOutThirdParty(formCode,userDetails.getUserId());
	}

	@Override
	public List<SelectivityBean> getsectorList() throws CustomException {
		// TODO Auto-generated method stub
		return planVoyageDAO.getsectorList();
	}
	
	
	@Override
	public List<PreVoyageEstimationBean> getPreVoyageEstiDetails(String vesselCode,String voyageNo) throws CustomException {
		// TODO Auto-generated method stub
		return planVoyageDAO.getPreVoyageEstiDetails(vesselCode, voyageNo);
	}

	@Override
	public VoyageBean checkprojectDeclaration(String vesselCode, String sectorId) throws Exception {
		// TODO Auto-generated method stub
		return planVoyageDAO.checkprojectDeclaration(vesselCode, sectorId);
	}


	@Override
	public PlanVoyageDTOBean checkSamePortPair(List<VoyagePortBean> list) {
		// TODO Auto-generated method stub
		PlanVoyageDTOBean beanValue = new PlanVoyageDTOBean();
		boolean condition = false;
		String errorMsg = "";
		try {
			int i = 0;
			for (VoyagePortBean voyagePortBean : list) {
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
	public PlanVoyageDTOBean prePODandCurrPOLmatch(List<VoyagePortBean> list) {
		// TODO Auto-generated method stub
		PlanVoyageDTOBean beanValue = new PlanVoyageDTOBean();
		boolean condition = false;
		String errorMsg = "";
		try {
			for (int i=0;i < list.size();i++) {
				if (i > 0) {
					VoyagePortBean voyagePortBeanPrevious = list.get(i-1);
					VoyagePortBean voyagePortBeanCurrent = list.get(i);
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
	public boolean getVoyPortRotCheck(String voyage) {
		return planVoyageDAO.getVoyPortRotCheck(voyage);
	}

	@Override
	public PlanVoyageResultBean checkglvoyage(String voyageId) {
		// TODO Auto-generated method stub
		return planVoyageDAO.checkglvoyage(voyageId);
	}
	
	@Override
	public PlanVoyageResultBean getPreviousVoyage(VoyageBean voyageBean) throws Exception {
		return planVoyageDAO.getPreviousVoyage(voyageBean);
	}
	
}
