package com.feedertech.finance.controlscreen.tariffTicketRequest;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("app/tariffticketmailapproval")
public class TariffTicketMailApprovalController {
	
	@Autowired
	private TariffTicketService tariffTicketService;
	
	@RequestMapping("/approveRequest")
	public ModelAndView approveRequestFromMail( @RequestParam String tariffTicketId) {
		System.out.println("ADDED LOG TARIFF TICKET: TARIFF TICKET MAIL APPROVAL REQUEST RECEIVED");
		TariffRequestBean tariffRequestBean = new TariffRequestBean();
		tariffRequestBean.setApproverRemarks("Approved from Mail");
		tariffRequestBean.setTariffTicketNo(tariffTicketId);
		try {
			
			new Thread(() -> {
				System.out.println("ADDED LOG TARIFF TICKET : INSIDE TARIFF TICKET MAIL APPROVAL REQUEST RECEIVED");
				
				boolean isApproved = tariffTicketService.approveRequest(tariffRequestBean.getTariffTicketNo(), tariffRequestBean.getApproverRemarks());
				System.out.println("ADDED LOG TARIFF TICKET : APPROVED SUCCESSFULLY");
				if(isApproved) {
					// SEND APPROVE MAIL ALERT
					tariffTicketService.sendApproveAlert(tariffRequestBean.getTariffTicketNo());
				}
				
			}).start();
			
		} catch (Exception e) {
			System.out.println("ADDED LOG TARIFF TICKET : ERROR WHILE SUBMITTING REQUEST");
			e.printStackTrace();
		}
		
		return new ModelAndView("/finance/controlscreen/tariffticket/tariffUpdateMailApproval");
	}

}
