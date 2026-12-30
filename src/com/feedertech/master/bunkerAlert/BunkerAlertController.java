package com.feedertech.master.bunkerAlert;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/bunkerPortAlert")
public class BunkerAlertController {
	
	@Autowired
	private BunkerAlertService bunkerAlertService;
	
	@RequestMapping("/isBunkerAlertAcknowledged")
	public BunkerAlertBean isBunkerAcknowledged(@RequestBody BunkerAlertBean bunkerAlertBean) {
		BunkerAlertBean bean = new BunkerAlertBean();
		try {
			boolean isAcknowledged = bunkerAlertService.checkIsBunkerAcknowledged(bunkerAlertBean.getVoyageId(), bunkerAlertBean.getSectorId(), bunkerAlertBean.getPort(), bunkerAlertBean.getPortSequence());
			bean.setIsBunkerAcknowledged(isAcknowledged);
		} catch(Exception e) {
			System.out.println("Error while getting bunker acknowledge status");
		}
		return bean;	
	}
	
	
	@RequestMapping("/bunkerAcknowledge/{voyageId}/{sectorId}/{port}/{portSequence}")
	public ModelAndView isBunkerAcknowledged(HttpServletRequest request, HttpServletResponse response, @PathVariable String voyageId, @PathVariable String sectorId,
			@PathVariable String port, @PathVariable Integer portSequence) throws Exception {
		// -- String redirect = "https://80.227.247.14:8041/MARSALINER/loginagain";
		System.out.println("ADDED LOG : control comes here!");
		ModelAndView mv = new ModelAndView("/master/bunkerAlert/bunkerAcknowledgeView");
		try {
			boolean isAcknowledged = bunkerAlertService.checkIsBunkerAcknowledged(voyageId, sectorId, port, portSequence);
			System.out.println("ADDED LOG : IS BUNKER ACKNOWLEDGED : -> " +  isAcknowledged);
			if (isAcknowledged) {
				mv.addObject("msg", "Bunker Alert Already Acknowledged!");
			} else {
				bunkerAlertService.addBunkerPortAcknowledge(voyageId, sectorId, port, portSequence);
				mv.addObject("msg", "Bunker Alert Acknowledged Successfully");
			}
			
			String arrivalDate = bunkerAlertService.getArrivalDateForPort(voyageId, portSequence);
			String acknowledgeOn = bunkerAlertService.getAcknowledgeDate(voyageId, sectorId, port, portSequence);
			
			mv.addObject("sectorId", sectorId);
			mv.addObject("voyageId", voyageId);
			mv.addObject("port", port);
			mv.addObject("arrivalDate", arrivalDate);
			mv.addObject("acknowledgeDate", acknowledgeOn);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		return mv;
	}
	
	
}
