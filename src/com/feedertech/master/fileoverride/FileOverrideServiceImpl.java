package com.feedertech.master.fileoverride;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.io.FilenameUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FileOverrideServiceImpl implements FileOverrideService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FileOverrideServiceImpl.class);

	private static final String PART_EXTENSION = ".part";
	private static final String BACKUP_DATE_FORMAT = "yyyyMMdd_HHmmss";

	/** how deep the recursive by-name search is allowed to go, so a symlink loop cannot walk forever */
	private static final int MAX_SEARCH_DEPTH = 40;

	/**
	 * Optional override for the base folder. Left blank by default - the base is normally discovered at runtime from
	 * the servlet container (see resolveBasePath), so it is correct on both the Windows dev box and the Linux server
	 * without any hard-coded path. Set this only to point somewhere other than this application's own deployed folder.
	 */
	@Value("${file.override.basePath:}")
	private String configuredBasePath;

	/**
	 * Optional override for the backup folder. Left blank by default - backups go to a folder derived from the Tomcat
	 * base (see resolveBackupPath), kept off the served tree.
	 */
	@Value("${file.override.backupPath:}")
	private String configuredBackupPath;

	/** only these extensions can be pushed from this screen */
	@Value("${file.override.allowedExtensions:js,jsp,css}")
	private String allowedExtensions;

	/** per-file limit in bytes - JS/JSP/CSS are small; the default stays under the global multipart limit */
	@Value("${file.override.maxSize:12000000}")
	private long maxSize;

	@Autowired
	private FileOverrideDAO fileOverrideDAO;

	/** injected by Spring MVC; used to ask the container where this app is actually deployed */
	@Autowired(required = false)
	private ServletContext servletContext;

	@Override
	public String getBasePath() {
		return resolveBasePath();
	}

	@Override
	public FileOverrideResultBean getFileOverrideLogList() {
		FileOverrideResultBean objResultBean = new FileOverrideResultBean();
		objResultBean.setFileOverrideLogList(fileOverrideDAO.getFileOverrideLogList());
		objResultBean.setBasePath(resolveBasePath());
		objResultBean.setSuccess(true);
		return objResultBean;
	}

	@Override
	public FileOverrideResultBean overrideFiles(MultipartFile[] files, HttpServletRequest request) {
		String basePath = resolveBasePath();
		FileOverrideResultBean objResultBean = new FileOverrideResultBean();
		objResultBean.setBasePath(basePath);
		objResultBean.setSuccess(false);

		if (files == null || files.length == 0) {
			objResultBean.setMessage("No file received. Please choose a .js, .jsp or .css file and try again.");
			return objResultBean;
		}
		if (basePath == null || basePath.trim().isEmpty()) {
			objResultBean.setMessage("Could not determine where this application is deployed. Set "
					+ "file.override.basePath in fileUpload.properties.");
			return objResultBean;
		}

		File baseDirectory;
		try {
			baseDirectory = new File(basePath).getCanonicalFile();
		} catch (IOException e) {
			LOGGER.error("Could not resolve the file override base path {}", basePath, e);
			objResultBean.setMessage("The server base path " + basePath + " could not be resolved.");
			return objResultBean;
		}
		if (!baseDirectory.isDirectory()) {
			objResultBean.setMessage("The server base path " + baseDirectory.getPath()
					+ " does not exist. Set file.override.basePath in fileUpload.properties to override the "
					+ "auto-detected path.");
			return objResultBean;
		}

		String backupBase = resolveBackupPath(baseDirectory);

		List<FileOverrideResultItem> results = new ArrayList<FileOverrideResultItem>();
		int successCount = 0;
		for (MultipartFile file : files) {
			FileOverrideResultItem item = overrideSingleFile(file, baseDirectory, backupBase, request);
			results.add(item);
			if (item.isSuccess()) {
				successCount++;
			}
		}

		objResultBean.setResults(results);
		objResultBean.setSuccess(successCount == results.size());
		objResultBean.setMessage(buildSummaryMessage(successCount, results.size()));
		return objResultBean;
	}

	private FileOverrideResultItem overrideSingleFile(MultipartFile file, File baseDirectory, String backupBase,
			HttpServletRequest request) {
		FileOverrideResultItem item = new FileOverrideResultItem();
		item.setSuccess(false);

		// FilenameUtils.getName strips any folder the browser may have sent, so only a bare file name is ever used
		String fileName = (file == null) ? null : FilenameUtils.getName(file.getOriginalFilename());
		item.setFileName(fileName);

		try {
			if (file == null || file.isEmpty() || fileName == null || fileName.trim().isEmpty()) {
				item.setMessage("No file received.");
				return item;
			}
			fileName = fileName.trim();
			item.setFileName(fileName);

			if (!isAllowedExtension(fileName)) {
				item.setMessage("Only " + allowedExtensions + " files can be pushed from this screen.");
				return item;
			}
			if (file.getSize() > maxSize) {
				item.setMessage(fileName + " is larger than the " + (maxSize / (1024 * 1024)) + " MB limit.");
				return item;
			}

			List<File> matches = findByName(baseDirectory, fileName);
			if (matches.isEmpty()) {
				// reject on purpose - this screen only ever replaces a file that is already deployed
				item.setMessage(fileName + " was not found anywhere under " + baseDirectory.getPath()
						+ ". Only files that already exist can be overridden.");
				return item;
			}
			if (matches.size() > 1) {
				item.setMessage(fileName + " exists in " + matches.size() + " places under "
						+ baseDirectory.getPath() + " - " + describeMatches(matches, baseDirectory)
						+ ". It is not clear which one to replace, so nothing was changed.");
				return item;
			}

			File targetFile = matches.get(0);
			// read the reference size before anything is written, otherwise the row inserted for this override
			// becomes its own "previous" override
			Long previousFileSize = fileOverrideDAO.getLastOverrideSize(targetFile.getPath());
			if (previousFileSize == null && targetFile.exists()) {
				previousFileSize = targetFile.length();
			}

			// keep the copy being replaced before it is touched, so a bad push can be reverted by hand
			File backupFile = backupExistingFile(targetFile, baseDirectory, backupBase);

			long fileSize = writeOver(file, targetFile);

			fileOverrideDAO.logFileOverride(fileName, targetFile.getPath(),
					backupFile == null ? null : backupFile.getPath(), fileSize, previousFileSize,
					request.getRemoteAddr());
			LOGGER.info("File {} ({} bytes) overridden at {} (backup {})", fileName, fileSize,
					targetFile.getPath(), backupFile == null ? "none" : backupFile.getPath());

			item.setSuccess(true);
			item.setTargetPath(targetFile.getPath());
			item.setBackupPath(backupFile == null ? null : backupFile.getPath());
			item.setFileSize(fileSize);
			String message = fileName + " replaced at " + targetFile.getPath();
			if (backupFile != null) {
				message = message + ". Previous version kept as " + backupFile.getPath() + ".";
			}
			item.setMessage(message);

			// a file that shrank a lot is usually a mistake - warn, but the push has already gone through
			if (previousFileSize != null && fileSize < previousFileSize.longValue()) {
				long difference = previousFileSize.longValue() - fileSize;
				item.setWarning(fileName + " is smaller than the version it replaced - "
						+ formatFileSize(previousFileSize.longValue()) + " before, " + formatFileSize(fileSize)
						+ " now (" + formatFileSize(difference) + " less). Please confirm this is the correct file.");
				LOGGER.warn("Overridden file {} shrank from {} to {} bytes", targetFile.getPath(), previousFileSize,
						fileSize);
			}
		} catch (Exception e) {
			LOGGER.error("Error while overriding {}", fileName, e);
			item.setSuccess(false);
			item.setMessage("Could not replace " + fileName + ". Please check the server log for details.");
		}
		return item;
	}

	/**
	 * Copies targetFile into the backup base, keeping the folders it sits in below the webapps base, and stamping the
	 * file name with the date and time so an earlier backup is never overwritten. Returns the backup file, or null
	 * when the target did not exist yet (should not happen, since the caller only reaches here with a real match).
	 */
	private File backupExistingFile(File targetFile, File baseDirectory, String backupBase) throws IOException {
		if (!targetFile.exists()) {
			return null;
		}

		String relativeParent = "";
		File parent = targetFile.getParentFile();
		if (parent != null) {
			String parentPath = parent.getCanonicalPath();
			String basePathCanonical = baseDirectory.getCanonicalPath();
			if (parentPath.length() > basePathCanonical.length() && parentPath.startsWith(basePathCanonical)) {
				relativeParent = parentPath.substring(basePathCanonical.length());
			}
		}

		File backupDirectory = new File(new File(backupBase).getCanonicalFile(), relativeParent);
		if (!backupDirectory.exists() && !backupDirectory.mkdirs()) {
			throw new IOException("Could not create the backup folder " + backupDirectory.getPath());
		}

		String timeStamp = new SimpleDateFormat(BACKUP_DATE_FORMAT).format(new Date());
		String baseName = FilenameUtils.getBaseName(targetFile.getName());
		String extension = FilenameUtils.getExtension(targetFile.getName());
		String backupName = baseName + "_" + timeStamp + (extension.isEmpty() ? "" : "." + extension);

		File backupFile = new File(backupDirectory, backupName);
		for (int sequence = 1; backupFile.exists(); sequence++) {
			backupName = baseName + "_" + timeStamp + "_" + sequence + (extension.isEmpty() ? "" : "." + extension);
			backupFile = new File(backupDirectory, backupName);
		}

		Files.copy(targetFile.toPath(), backupFile.toPath(), StandardCopyOption.COPY_ATTRIBUTES);
		LOGGER.info("Existing {} backed up as {}", targetFile.getPath(), backupFile.getPath());
		return backupFile;
	}

	/**
	 * Writes the uploaded bytes to a .part file next to the target and then moves it over the target, so a half
	 * written upload can never leave a broken file live on the server.
	 */
	private long writeOver(MultipartFile file, File targetFile) throws IOException {
		File partFile = new File(targetFile.getParentFile(), targetFile.getName() + PART_EXTENSION);
		try {
			file.transferTo(partFile);
			long fileSize = partFile.length();
			Files.move(partFile.toPath(), targetFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
			return fileSize;
		} finally {
			if (partFile.exists() && !partFile.delete()) {
				LOGGER.warn("Could not delete the partial upload {}", partFile.getPath());
			}
		}
	}

	/** Recursively collects every file named exactly fileName below root, case sensitive as Linux file names are. */
	private List<File> findByName(File root, String fileName) {
		List<File> matches = new ArrayList<File>();
		collectByName(root, fileName, matches, 0);
		return matches;
	}

	private void collectByName(File directory, String fileName, List<File> matches, int depth) {
		if (depth > MAX_SEARCH_DEPTH) {
			return;
		}
		File[] children = directory.listFiles();
		if (children == null) {
			return;
		}
		for (File child : children) {
			if (child.isDirectory()) {
				collectByName(child, fileName, matches, depth + 1);
			} else if (fileName.equals(child.getName())) {
				matches.add(child);
			}
		}
	}

	private boolean isAllowedExtension(String fileName) {
		String extension = FilenameUtils.getExtension(fileName).toLowerCase();
		Set<String> allowed = new HashSet<String>();
		for (String value : allowedExtensions.split(",")) {
			String trimmed = value.trim().toLowerCase();
			if (!trimmed.isEmpty()) {
				allowed.add(trimmed);
			}
		}
		return allowed.contains(extension);
	}

	private String describeMatches(List<File> matches, File baseDirectory) {
		List<String> relativePaths = new ArrayList<String>();
		String basePathCanonical;
		try {
			basePathCanonical = baseDirectory.getCanonicalPath();
		} catch (IOException e) {
			basePathCanonical = baseDirectory.getPath();
		}
		for (File match : matches) {
			String path = match.getPath();
			if (path.startsWith(basePathCanonical)) {
				path = path.substring(basePathCanonical.length());
			}
			relativePaths.add(path);
		}
		return Arrays.toString(relativePaths.toArray());
	}

	private String buildSummaryMessage(int successCount, int total) {
		if (total == 1) {
			return successCount == 1 ? "File replaced successfully." : "The file could not be replaced.";
		}
		if (successCount == total) {
			return "All " + total + " files replaced successfully.";
		}
		if (successCount == 0) {
			return "None of the " + total + " files could be replaced.";
		}
		return successCount + " of " + total + " files replaced. See the details below.";
	}

	/**
	 * Where to search and replace. Resolution order:
	 *   1. file.override.basePath, if set - an explicit override for unusual layouts.
	 *   2. the folder the servlet container exploded THIS application into (ServletContext.getRealPath("/")). This is
	 *      exactly where the app's own JS/JSP are served from, is correct on Windows and Linux with no hard-coded
	 *      path, and scopes the search to this app so a file name cannot clash with another deployed context.
	 *   3. &lt;catalina.base&gt;/webapps, as a fallback if the app is not exploded (getRealPath returns null).
	 * Returns null only when none of these can be determined.
	 */
	private String resolveBasePath() {
		if (configuredBasePath != null && !configuredBasePath.trim().isEmpty()) {
			return configuredBasePath.trim();
		}
		String realPath = (servletContext == null) ? null : servletContext.getRealPath("/");
		if (realPath != null && !realPath.trim().isEmpty()) {
			return realPath;
		}
		String catalinaBase = System.getProperty("catalina.base");
		if (catalinaBase != null && !catalinaBase.trim().isEmpty()) {
			return new File(catalinaBase, "webapps").getPath();
		}
		return null;
	}

	/**
	 * Where the file being replaced is kept. file.override.backupPath wins if set; otherwise a "fileoverride_backup"
	 * folder under the Tomcat base (or, failing that, a sibling of the base folder) so backups never sit inside the
	 * served tree where Tomcat could try to deploy or clean them.
	 */
	private String resolveBackupPath(File baseDirectory) {
		if (configuredBackupPath != null && !configuredBackupPath.trim().isEmpty()) {
			return configuredBackupPath.trim();
		}
		String catalinaBase = System.getProperty("catalina.base");
		if (catalinaBase != null && !catalinaBase.trim().isEmpty()) {
			return new File(catalinaBase, "fileoverride_backup").getPath();
		}
		File parent = baseDirectory.getParentFile();
		File fallbackParent = (parent != null) ? parent : baseDirectory;
		return new File(fallbackParent, "fileoverride_backup").getPath();
	}

	private String formatFileSize(long bytes) {
		if (bytes < 1024) {
			return bytes + " B";
		}
		if (bytes < 1048576) {
			return String.format("%.1f KB", bytes / 1024d);
		}
		return String.format("%.2f MB", bytes / 1048576d);
	}

}
