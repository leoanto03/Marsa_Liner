package com.feedertech.finance.transaction.cashbankpayment.petrasync;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.UUID;
import java.util.regex.Pattern;

/**
 * Uploads one attachment to Petra's Cash/Bank Payment file endpoint:
 *
 * <pre>
 * POST {baseUrl}/api/v1/finance/cashbankPayment/saveFile
 *   multipart/form-data
 *     files = the file
 *     data  = {"cbVoucherNo":"MN-BP2600001"}      (a plain text field, as Postman/cURL send it)
 * </pre>
 *
 * Plain Java (HttpURLConnection) on purpose: the project carries no HTTP-client library, and the
 * file is streamed, never loaded whole into memory. One file per request, so each file gets its
 * own success/failure.
 *
 * <p>A call counts as successful only for a 2xx response whose body does not say
 * {@code "success": false}. Redirects are NOT followed (they would drop the upload silently).
 * The bearer token, when configured, goes in the Authorization header and is never logged.
 */
public class PetraFileClient {

	static final String SAVE_FILE_PATH = "/api/v1/finance/cashbankPayment/saveFile";
	private static final Charset UTF8 = Charset.forName("UTF-8");
	private static final Pattern SAFE_VOUCHER_NO = Pattern.compile("[A-Za-z0-9_-]{1,30}");
	private static final Pattern BODY_SAYS_FAILED = Pattern.compile("\"success\"\\s*:\\s*false", Pattern.CASE_INSENSITIVE);
	private static final int MAX_BODY_CHARS = 500;

	private final String baseUrl;
	private final String token;
	private final int connectTimeoutMs;
	private final int readTimeoutMs;

	public PetraFileClient(String baseUrl, String token, int connectTimeoutMs, int readTimeoutMs) {
		String b = baseUrl == null ? "" : baseUrl.trim();
		while (b.endsWith("/")) {
			b = b.substring(0, b.length() - 1);
		}
		this.baseUrl = b;
		this.token = token == null ? "" : token.trim();
		this.connectTimeoutMs = connectTimeoutMs;
		this.readTimeoutMs = readTimeoutMs;
	}

	/** Outcome of one upload. {@code message} is what the screen shows. */
	public static class Result {
		public final boolean success;
		public final int httpStatus;
		public final String message;

		Result(boolean success, int httpStatus, String message) {
			this.success = success;
			this.httpStatus = httpStatus;
			this.message = message;
		}

		static Result ok(int status) {
			return new Result(true, status, "Sent");
		}

		static Result fail(int status, String message) {
			return new Result(false, status, message);
		}
	}

	/**
	 * @param petraVoucherNo the voucher in Petra to attach to, e.g. MN-BP2600001
	 * @param file           the file on this server's disk
	 * @param displayName    the name Petra will show for it (usually quotation_files.file_name)
	 */
	public Result upload(String petraVoucherNo, File file, String displayName) {
		if (baseUrl.isEmpty()) {
			return Result.fail(0, "Petra API address is not configured (petra.api.baseUrl)");
		}
		if (petraVoucherNo == null || !SAFE_VOUCHER_NO.matcher(petraVoucherNo).matches()) {
			return Result.fail(0, "Invalid Petra voucher number: " + petraVoucherNo);
		}
		if (file == null || !file.isFile()) {
			return Result.fail(0, "File not found on the Marsa server: " + (file == null ? "(none)" : file.getPath()));
		}

		HttpURLConnection conn = null;
		try {
			String boundary = "----MarsaPetra" + UUID.randomUUID().toString().replace("-", "");
			String fileName = headerSafe(displayName == null || displayName.trim().isEmpty() ? file.getName() : displayName);
			String contentType = URLConnection.guessContentTypeFromName(fileName);
			if (contentType == null) {
				contentType = "application/octet-stream";
			}

			byte[] filePartHead = ("--" + boundary + "\r\n"
					+ "Content-Disposition: form-data; name=\"files\"; filename=\"" + fileName + "\"\r\n"
					+ "Content-Type: " + contentType + "\r\n\r\n").getBytes(UTF8);
			byte[] dataPart = ("\r\n--" + boundary + "\r\n"
					+ "Content-Disposition: form-data; name=\"data\"\r\n\r\n"
					+ "{\"cbVoucherNo\":\"" + petraVoucherNo + "\"}"
					+ "\r\n--" + boundary + "--\r\n").getBytes(UTF8);

			long total = filePartHead.length + file.length() + dataPart.length;

			conn = (HttpURLConnection) new URL(baseUrl + SAVE_FILE_PATH).openConnection();
			conn.setRequestMethod("POST");
			conn.setDoOutput(true);
			conn.setInstanceFollowRedirects(false);
			conn.setConnectTimeout(connectTimeoutMs);
			conn.setReadTimeout(readTimeoutMs);
			conn.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + boundary);
			conn.setRequestProperty("Accept", "application/json, */*");
			if (!token.isEmpty()) {
				conn.setRequestProperty("Authorization", "Bearer " + token);
			}
			// total size is known, so stream with a fixed length (no chunking, no buffering in memory)
			if (total <= Integer.MAX_VALUE) {
				conn.setFixedLengthStreamingMode((int) total);
			} else {
				conn.setFixedLengthStreamingMode(total);
			}

			try (OutputStream out = conn.getOutputStream(); InputStream in = new FileInputStream(file)) {
				out.write(filePartHead);
				byte[] buf = new byte[16 * 1024];
				int n;
				while ((n = in.read(buf)) > 0) {
					out.write(buf, 0, n);
				}
				out.write(dataPart);
				out.flush();
			}

			int status = conn.getResponseCode();
			String body = readBody(status >= 400 ? conn.getErrorStream() : conn.getInputStream());

			if (status >= 200 && status < 300) {
				if (BODY_SAYS_FAILED.matcher(body).find()) {
					return Result.fail(status, "Petra rejected the file: " + trim(body));
				}
				return Result.ok(status);
			}
			if (status == 401 || status == 403) {
				return Result.fail(status, "Petra refused the request (HTTP " + status + "): check petra.api.token");
			}
			if (status >= 300 && status < 400) {
				return Result.fail(status, "Petra redirected the request (HTTP " + status + "), not followed: check petra.api.baseUrl");
			}
			return Result.fail(status, "Petra returned HTTP " + status + (body.isEmpty() ? "" : ": " + trim(body)));

		} catch (java.net.SocketTimeoutException e) {
			return Result.fail(0, "Timed out talking to Petra");
		} catch (IOException e) {
			return Result.fail(0, "Could not reach Petra: " + e.getClass().getSimpleName()
					+ (e.getMessage() == null ? "" : " - " + trim(e.getMessage())));
		} finally {
			if (conn != null) {
				conn.disconnect();
			}
		}
	}

	/** Quotes, backslashes and line breaks would break the multipart header; control chars are dropped. */
	static String headerSafe(String name) {
		StringBuilder sb = new StringBuilder(name.length());
		for (int i = 0; i < name.length(); i++) {
			char c = name.charAt(i);
			if (c == '"' || c == '\\') {
				sb.append('_');
			} else if (c >= 0x20 && c != 0x7f) {
				sb.append(c);
			}
		}
		String s = sb.toString().trim();
		return s.isEmpty() ? "file" : s;
	}

	private static String readBody(InputStream in) {
		if (in == null) {
			return "";
		}
		try (InputStream is = in) {
			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			byte[] buf = new byte[4096];
			int n;
			while ((n = is.read(buf)) > 0 && bos.size() < 8192) {
				bos.write(buf, 0, n);
			}
			return new String(bos.toByteArray(), UTF8);
		} catch (IOException e) {
			return "";
		}
	}

	private static String trim(String s) {
		String t = s == null ? "" : s.replaceAll("\\s+", " ").trim();
		return t.length() > MAX_BODY_CHARS ? t.substring(0, MAX_BODY_CHARS) + "..." : t;
	}
}
