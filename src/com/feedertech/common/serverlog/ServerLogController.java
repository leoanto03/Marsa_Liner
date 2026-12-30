package com.feedertech.common.serverlog;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

/**
 * Console log history: list the log files on the server, read any of them with
 * reconstructed timestamps, and download one.
 *
 * Read-only. Every call is audited.
 */
@Controller
@RequestMapping(value = "app/serverLog")
public class ServerLogController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ServerLogController.class);

	/** Copy buffer for the download stream. */
	private static final int BUFFER = 64 * 1024;

	@Autowired
	private ServerLogService serverLogService;

	@RequestMapping(value = "/list", method = RequestMethod.POST)
	public @ResponseBody ServerLogResultBean list(@RequestBody ServerLogRequestBean bean,
			HttpServletRequest request) throws CustomException {
		try {
			return serverLogService.listLogs(bean, currentUserId(), request.getRemoteAddr());
		} catch (Exception e) {
			LOGGER.error("Error listing server logs", e);
			throw new CustomException();
		}
	}

	@RequestMapping(value = "/read", method = RequestMethod.POST)
	public @ResponseBody ServerLogResultBean read(@RequestBody ServerLogRequestBean bean,
			HttpServletRequest request) throws CustomException {
		try {
			return serverLogService.read(bean, currentUserId(), request.getRemoteAddr());
		} catch (Exception e) {
			LOGGER.error("Error reading server log", e);
			throw new CustomException();
		}
	}

	/**
	 * Streams a log file to the browser.
	 *
	 * The bytes are copied straight from disk to the response, so heap use is
	 * one buffer regardless of file size. setContentLengthLong is used rather
	 * than setContentLength because a console log can exceed the 2 GB an int
	 * can express, and the int form would silently send a wrong header.
	 */
	@RequestMapping(value = "/download", method = RequestMethod.GET)
	public void download(@RequestParam("path") String path,
			HttpServletRequest request, HttpServletResponse response) throws IOException {

		File file = serverLogService.resolveForDownload(path, currentUserId(), request.getRemoteAddr());

		if (file == null) {
			response.sendError(HttpServletResponse.SC_NOT_FOUND,
					"Log file not found or not readable on the server.");
			return;
		}

		response.reset();
		response.setContentType("application/octet-stream");
		response.setContentLengthLong(file.length());
		response.setHeader("Content-Disposition",
				"attachment; filename=\"" + safeFilename(file.getName()) + "\"");
		// A log grows while it is being read; make sure nothing caches it.
		response.setHeader("Cache-Control", "no-store");

		FileInputStream in = null;
		try {
			in = new FileInputStream(file);
			OutputStream out = response.getOutputStream();
			byte[] buffer = new byte[BUFFER];
			int read;
			while ((read = in.read(buffer)) != -1) {
				out.write(buffer, 0, read);
			}
			out.flush();
		} catch (IOException e) {
			// A user cancelling a large download lands here; it is not a fault.
			LOGGER.warn("Log download of {} ended early: {}", file.getName(), e.getMessage());
		} finally {
			if (in != null) {
				try {
					in.close();
				} catch (IOException e) {
					LOGGER.debug("Failed closing download stream", e);
				}
			}
		}
	}

	/** Strips anything that could break out of the Content-Disposition header. */
	private String safeFilename(String name) {
		return name.replaceAll("[\\r\\n\"\\\\]", "_");
	}

	private String currentUserId() {
		try {
			Authentication auth = SecurityContextHolder.getContext().getAuthentication();
			if (auth != null && auth.getPrincipal() instanceof UserDetail) {
				return ((UserDetail) auth.getPrincipal()).getUserId();
			}
		} catch (Exception e) {
			LOGGER.warn("Could not resolve the acting user for the audit trail", e);
		}
		return "UNKNOWN";
	}

}
