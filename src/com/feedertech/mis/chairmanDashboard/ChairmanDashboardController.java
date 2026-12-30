package com.feedertech.mis.chairmanDashboard;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * Chairman's Dashboard (MIS > Management). Read-only: one GET loads
 * the whole screen. The map background is plain land on sea drawn in the browser
 * (Natural Earth outlines), so no map tile server is involved.
 */
@Controller
@RequestMapping(value = "app/chairmanDashboard")
public class ChairmanDashboardController {

	private static final Logger LOGGER = Logger.getLogger(ChairmanDashboardController.class);

	@Autowired
	private ChairmanDashboardService chairmanDashboardService;

	/**
	 * @param asOn optional "yyyy-MM-dd HH:mm" to see the dashboard as it stood at another
	 *             time (handy on a database restore); defaults to now.
	 */
	@RequestMapping(value = "/data", method = RequestMethod.GET)
	public @ResponseBody ChairmanDashboardResultBean getData(@RequestParam(value = "asOn", required = false) String asOn) {
		ChairmanDashboardResultBean rb;
		Date when = new Date();
		if (asOn != null && !asOn.trim().isEmpty()) {
			try {
				SimpleDateFormat f = new SimpleDateFormat("yyyy-MM-dd HH:mm");
				f.setLenient(false);
				when = f.parse(asOn.trim());
			} catch (ParseException e) {
				rb = new ChairmanDashboardResultBean();
				rb.setSuccess(false);
				rb.setMessage(ChairmanDashboardMsgUtil.ERROR_AS_ON);
				return rb;
			}
		}
		try {
			rb = chairmanDashboardService.getDashboard(when);
		} catch (Exception e) {
			LOGGER.error("Error loading chairman dashboard", e);
			rb = new ChairmanDashboardResultBean();
			rb.setSuccess(false);
			rb.setMessage(ChairmanDashboardMsgUtil.ERROR_LOAD);
		}
		return rb;
	}
}
