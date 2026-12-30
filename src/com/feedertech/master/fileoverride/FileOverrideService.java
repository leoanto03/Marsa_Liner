package com.feedertech.master.fileoverride;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.multipart.MultipartFile;

public interface FileOverrideService {

	/**
	 * Pushes each uploaded JS/JSP file over the copy already deployed under the webapps base. For every file the
	 * current copy is found by name, backed up, and replaced. Files that cannot be matched to exactly one existing
	 * file are rejected - nothing new is ever created from this screen.
	 */
	FileOverrideResultBean overrideFiles(MultipartFile[] files, HttpServletRequest request);

	FileOverrideResultBean getFileOverrideLogList();

	String getBasePath();

}
