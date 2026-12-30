package com.feedertech.master.deploymentAlert;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.master.user.UserDetail;

/**
 * Deployment Alert.
 *
 * activeAlert is the lightweight, unguarded poll every page runs to decide
 * whether to show the banner. current / save / disable serve the admin screen;
 * the two writes are guarded server-side so only a user who actually holds the
 * screen's Add/Modify right can change what everyone sees.
 */
@Controller
@RequestMapping(value = "app/deploymentAlert")
public class DeploymentAlertController {

	@Autowired
	private DeploymentAlertService deploymentAlertService;

	/** Poller: returns the notice to show right now, or an empty payload. Never errors the page. */
	@RequestMapping(value = "/activeAlert", method = RequestMethod.GET)
	public @ResponseBody DeploymentAlertResultBean getActiveAlert() {
		DeploymentAlertResultBean rb = new DeploymentAlertResultBean();
		try {
			rb.setAlert(deploymentAlertService.getActiveAlert());
			rb.setSuccess(true);
		} catch (Exception e) {
			rb.setAlert(null);
			rb.setSuccess(false);
		}
		return rb;
	}

	/** Admin screen load: the latest enabled notice plus recent history. */
	@RequestMapping(value = "/current", method = RequestMethod.GET)
	public @ResponseBody DeploymentAlertResultBean getCurrent() {
		DeploymentAlertResultBean rb = new DeploymentAlertResultBean();
		try {
			rb.setAlert(deploymentAlertService.getCurrent());
			rb.setAlertList(deploymentAlertService.getHistory());
			rb.setSuccess(true);
		} catch (Exception e) {
			rb.setSuccess(false);
			rb.setMessage(DeploymentAlertMsgUtil.ERROR_LIST);
		}
		return rb;
	}

	/** Save the entered notice and enable it immediately. */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public @ResponseBody DeploymentAlertResultBean save(@RequestBody DeploymentAlertBean bean) {
		DeploymentAlertResultBean rb = new DeploymentAlertResultBean();
		if (!hasWriteRight()) {
			rb.setSuccess(false);
			rb.setMessage(DeploymentAlertMsgUtil.NOT_AUTHORISED);
			return rb;
		}
		String invalid = validate(bean);
		if (invalid != null) {
			rb.setSuccess(false);
			rb.setMessage(invalid);
			return rb;
		}
		try {
			int id = deploymentAlertService.saveAndEnable(bean, currentUserId());
			rb.setSuccess(id > 0);
			rb.setMessage(id > 0 ? DeploymentAlertMsgUtil.SAVED : DeploymentAlertMsgUtil.ERROR_SAVE);
		} catch (Exception e) {
			rb.setSuccess(false);
			rb.setMessage(DeploymentAlertMsgUtil.ERROR_SAVE);
		}
		return rb;
	}

	/** Turn a notice off (also how "auto-expire" is short-circuited manually). */
	@RequestMapping(value = "/disable", method = RequestMethod.GET)
	public @ResponseBody DeploymentAlertResultBean disable(@RequestParam("noticeId") int noticeId) {
		DeploymentAlertResultBean rb = new DeploymentAlertResultBean();
		if (!hasWriteRight()) {
			rb.setSuccess(false);
			rb.setMessage(DeploymentAlertMsgUtil.NOT_AUTHORISED);
			return rb;
		}
		try {
			boolean done = deploymentAlertService.disable(noticeId, currentUserId());
			rb.setSuccess(done);
			rb.setMessage(done ? DeploymentAlertMsgUtil.DISABLED : DeploymentAlertMsgUtil.ERROR_DISABLE);
		} catch (Exception e) {
			rb.setSuccess(false);
			rb.setMessage(DeploymentAlertMsgUtil.ERROR_DISABLE);
		}
		return rb;
	}

	// ------------------------------------------------------------------ helpers

	private String currentUserId() {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return userDetails.getUserId();
	}

	/** Basic server-side validation -- the screen validates too, but never trust the client. */
	private String validate(DeploymentAlertBean bean) {
		if (bean == null || isBlank(bean.getMessage())) {
			return "Message is required";
		}
		if (isBlank(bean.getStartTime()) || isBlank(bean.getEndTime())) {
			return "Start and end time are required";
		}
		// Both strings are "yyyy-MM-ddTHH:mm"; lexical order matches chronological order.
		if (bean.getEndTime().compareTo(bean.getStartTime()) < 0) {
			return "End time cannot be before start time";
		}
		String sev = bean.getSeverity();
		if (!DeploymentAlertConstants.SEV_INFO.equals(sev) && !DeploymentAlertConstants.SEV_WARNING.equals(sev)
				&& !DeploymentAlertConstants.SEV_CRITICAL.equals(sev)) {
			return "Invalid severity";
		}
		return null;
	}

	/**
	 * True when the signed-in user holds Add or Modify on this form. Matches the
	 * "<formCode>_<letter>" authority the menu already uses, tolerating an
	 * optional ROLE_ prefix so it is correct whichever way Spring Security is set.
	 */
	private boolean hasWriteRight() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (auth == null || auth.getAuthorities() == null) {
			return false;
		}
		String add = DeploymentAlertConstants.FORM_CODE + "_A";
		String modify = DeploymentAlertConstants.FORM_CODE + "_M";
		for (GrantedAuthority ga : auth.getAuthorities()) {
			String a = ga.getAuthority();
			if (a == null) {
				continue;
			}
			if (a.startsWith("ROLE_")) {
				a = a.substring(5);
			}
			if (a.equals(add) || a.equals(modify)) {
				return true;
			}
		}
		return false;
	}

	private boolean isBlank(String s) {
		return s == null || s.trim().isEmpty();
	}
}
