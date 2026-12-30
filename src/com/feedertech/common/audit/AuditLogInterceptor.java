package com.feedertech.common.audit;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import com.fasterxml.jackson.databind.JsonNode;
import com.feedertech.master.user.UserDetail;

/**
 * 2-Nov-2026 (Audit Log): records every ADD / UPDATE / DELETE / REVERSAL / APPROVE / REJECT / CANCEL call of the application's API after the controller
 * has finished - user, IP, screen, record number, endpoint, SUCCESS / FAILED, duration - and turns a 4xx / 5xx answer that no exception explains into an
 * Error Log row. It never delays the response and never throws: the work on the request thread is a few string operations, the rows are queued to
 * {@link AuditEventWriter}.
 * <p>
 * Which call is a write is decided by the NAME of the last path segment (the application's endpoints are named save / add / update / delete /
 * reverse / approve ...; hundreds of lookups are named get / list / view / check and are never logged). {@code edit} is a read in this application (it
 * loads the record for the edit screen), so it only counts when the body looks like a saved form. SUCCESS / FAILED: HTTP status below 400 and no
 * exception AND no {@code success=false} answer (see {@link AuditResponseAdvice}) - the application reports most failures as HTTP 200 / 202 with a
 * {@code success:false} bean.
 * <p>
 * Registered for {tenant}/app/** and {tenant}/api/** by {@link AuditWebMvcConfigurer}; the audit screens' own endpoints are excluded there.
 */
@Component
public class AuditLogInterceptor extends HandlerInterceptorAdapter {

	static final String ATTR_START = AuditLogInterceptor.class.getName() + ".start";
	/** set (a short "Class: message") by {@link GlobalErrorLoggingHandler} when an exception reached the MVC layer */
	static final String ATTR_ERROR_CAPTURED = AuditLogInterceptor.class.getName() + ".errorCaptured";
	/** set (the bean's message) by {@link AuditResponseAdvice} when a controller answered {@code success:false} */
	static final String ATTR_BUSINESS_FAILURE = AuditLogInterceptor.class.getName() + ".businessFailure";

	/** business-number names tried first, in this order, as request parameters and as top-level JSON properties (case-insensitive) */
	static final String[] KEY_FIELDS = { "invoiceNo", "voucherNo", "cbVoucherNo", "journalNo", "journalVoucherNo", "jvNo", "blNo", "bookingNo", "jobNo",
			"jobOrderNo", "quotationNo", "quotationNumber", "estimateNo", "lpoNo", "poNo", "creditNoteNo", "debitNoteNo", "receiptNo", "paymentNo",
			"documentNo", "docNo", "refNo", "referenceNo", "requestNo", "transactionNo", "tariffNo", "supportId", "empId", "servicePartnerId", "code", "id" };

	/** a field whose name ends in No / Number / Code / Id as a word (customerCode, voucher_no, blNo) - not valid, paid, grid, void; case matters, the word boundary is the capital letter or the underscore */
	private static final Pattern GENERIC_KEY_NAME = Pattern.compile(".*[a-z0-9_](?:No|NO|Number|Code|Id|ID|Num)$|.*_(?:no|number|code|id|num)$");

	/** an id written into the path ({@code /delete/INV123}): a few letters, a digit, then letters / digits / - / _ */
	private static final Pattern ID_SEGMENT = Pattern.compile("[A-Za-z]{0,12}\\d[A-Za-z0-9_\\-]{0,30}");

	/**
	 * the lookup / report / file endpoints: a name that starts like this (at a word boundary when the name is camel case: {@code isDuplicate} yes,
	 * {@code issueCreditNote} no) is never a write, whatever else it contains. {@code generate*} is decided by {@link #classifySegment}.
	 */
	private static final java.util.Set<String> STRICT_READ_PREFIXES = new java.util.HashSet<String>(java.util.Arrays.asList("is", "has"));

	private static final String[] READ_PREFIXES = { "get", "list", "view", "check", "is", "has", "show", "load", "fetch", "find", "search", "count", "print",
			"export", "download", "validate", "verify", "select", "preview", "filter", "dropdown", "excel", "report" };

	/** {@code generateExcel}, {@code generateXml} ... make a file (a read); {@code generate}, {@code generateJv}, {@code generatePayment} make records (a write) */
	private static final String[] FILE_WORDS = { "excel", "xml", "pdf", "csv", "report", "print", "list", "download", "view", "label" };
	/** words that make generateXxx a file even where they are only a camel-case word (generateIGMloadEDI): too short to be searched for as a substring */
	private static final String[] FILE_SHORT_WORDS = { "edi", "igm" };

	/**
	 * write verbs that end a name or are one of its camel-case words: agentSave, expensesAdd, bulkDelete, pswdUpdate, draftModifyLoadingSummary, jvPosting. About 60 of
	 * the application's 3,000 endpoint names are written like this and do not START with a verb.
	 */
	private static final String[][] VERB_ACTIONS = { { "save", "ADD" }, { "add", "ADD" }, { "insert", "ADD" }, { "create", "ADD" }, { "posting", "ADD" }, { "update", "UPDATE" },
			{ "modify", "UPDATE" }, { "submit", "UPDATE" }, { "delete", "DELETE" }, { "remove", "DELETE" } };

	/** verbs that count at the END of a name (accountingYearClose, TransAssign, dischargeSummaryUnlock) and in the middle of one that is not a list: there they are mostly an adjective (tripListByCloseDate) */
	private static final String[][] ENDING_VERB_ACTIONS = { { "close", "UPDATE" }, { "assign", "UPDATE" }, { "unlock", "UPDATE" } };

	/** verbs that start a name (at a word boundary) and change a record: closeVoyage, unlockCopy, allocateInvoice, reAllocateTrip, assignBooking, moveToDraft, mergeContainerType, setOff, unmapPayment, toggleStatus */
	private static final String[] UPDATE_PREFIXES = { "close", "unlock", "allocate", "reallocate", "unallocate", "assign", "reassign", "move", "merge", "set", "submit", "finalize", "finalise", "unmap", "toggle" };

	@Autowired
	private AuditEventWriter writer;

	@Autowired
	private AuditSettings settings;

	@Autowired
	private ErrorLogCapture errors;

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
		if (settings.isEnabled()) {
			request.setAttribute(ATTR_START, System.nanoTime());
		}
		return true;
	}

	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
		if (!settings.isEnabled()) {
			return;
		}
		if ("OPTIONS".equals(request.getMethod())) {
			return;   // a CORS preflight (it walks the interceptor chain too) is not the action: recording it would put a WRITE in the trail that never happened
		}
		try {
			int status = response.getStatus();
			boolean explained = request.getAttribute(ATTR_ERROR_CAPTURED) != null;
			if (!explained && ex == null && status >= 400) {
				errors.captureStatus(request, handler, status);
			}
			// the body is parsed only when it is needed: for an edit* / ...Edit call (is it a saved form?) and for the record key of a write - never for a lookup
			String uri = request.getRequestURI();
			String action = classify(uri, request.getMethod(), null);
			if (action == null && isWriteMethod(request.getMethod()) && isEditCall(lastSegment(uri))) {
				action = classify(uri, request.getMethod(), AuditBody.json(request));
			}
			if (action != null) {
				writer.offer(buildWriteEvent(request, response, action, ex));
			}
		} catch (Throwable ignored) {
			// auditing must never affect the request
		}
	}

	AuditEvent buildWriteEvent(HttpServletRequest request, HttpServletResponse response, String action, Exception ex) {
		AuditEvent event = new AuditEvent();
		UserDetail user = AuditRequestUtil.currentUser();
		HttpSession session = request.getSession(false);
		if (user != null) {
			event.setUserId(user.getUserId());
			event.setUserName(user.getUsername());
			event.setTenantId(user.getTenantId());
		} else {
			event.setUserName(AuditRequestUtil.otherAuthenticatedName());
		}
		event.setIpAddress(AuditRequestUtil.clientIp(request, settings.getProxyHops()));
		event.setForwardedFor(AuditRequestUtil.forwardedFor(request));
		event.setUserAgent(request.getHeader("User-Agent"));
		event.setSessionRef(session == null ? null : AuditText.sessionRef(session.getId()));
		event.setEventType(AuditEvent.WRITE);
		event.setAction(action);
		event.setEndpoint(AuditRedactor.safePath(request.getRequestURI()));
		event.setHttpMethod(request.getMethod());

		String route = AuditRequestUtil.screenHeader(request, AuditRequestUtil.ROUTE_HEADER, 500);
		String state = AuditRequestUtil.screenHeader(request, AuditRequestUtil.STATE_HEADER, 200);
		String template = AuditRequestUtil.screenHeader(request, AuditRequestUtil.TEMPLATE_HEADER, 500);
		String title = AuditRequestUtil.screenHeader(request, AuditRequestUtil.TITLE_HEADER, 120);
		event.setScreenRoute(route);
		event.setScreenState(state);
		if (route != null || state != null || template != null || title != null) {
			AuditScreenResolver.Screen screen = AuditScreenResolver.resolve(user, session, state, template, title, route);
			event.setFormCode(screen.code);
			event.setFormName(screen.name);
		}

		Object captured = request.getAttribute(ATTR_ERROR_CAPTURED);
		Object business = request.getAttribute(ATTR_BUSINESS_FAILURE);
		int httpStatus = response.getStatus();
		boolean failed = httpStatus >= 400 || ex != null || captured != null || business != null;
		event.setStatus(failed ? AuditEvent.FAILED : AuditEvent.SUCCESS);
		if (failed) {
			String why = captured != null ? String.valueOf(captured) : business != null ? String.valueOf(business)
					: ex != null ? ex.getClass().getName() + ": " + ex.getMessage() : "HTTP " + httpStatus;
			event.setRemarks(AuditRedactor.scrub(why));   // an exception / a business message can quote the SQL or the form it choked on
		} else if (lastSegment(request.getRequestURI()).toLowerCase(Locale.ROOT).contains("draft")) {
			event.setRemarks("Draft");
		}
		Object start = request.getAttribute(ATTR_START);
		if (start instanceof Long) {
			event.setDurationMs((int) Math.min(Integer.MAX_VALUE, (System.nanoTime() - (Long) start) / 1000000L));
		}
		event.setRecordKey(recordKey(request, isWriteMethod(request.getMethod()) ? AuditBody.json(request) : null));
		return event;
	}

	/** edit*, or a camel-case name that ends in Edit (expensesEdit): the body tells a saved form from the request to load one */
	static boolean isEditCall(String name) {
		return name.toLowerCase(Locale.ROOT).startsWith("edit") || (name.length() > 4 && name.endsWith("Edit"));
	}

	static boolean isWriteMethod(String method) {
		return "POST".equals(method) || "PUT".equals(method) || "PATCH".equals(method) || "DELETE".equals(method);
	}

	/**
	 * Maps the endpoint name to an action; null = not a write (lookups, lists, reports, files, the load of an edit screen).
	 * @param body the JSON body (only needed for {@code edit*}), may be null
	 */
	static String classify(String uri, String httpMethod, JsonNode body) {
		String[] parts = segments(uri);
		int k = lastIndex(parts);
		if (k < 0) {
			return null;
		}
		String action = classifySegment(parts[k], httpMethod, body);
		if (action == null && k > 0 && ID_SEGMENT.matcher(parts[k]).matches()) {
			action = classifySegment(parts[k - 1], httpMethod, body);   // /delete/INV123: the record is the last segment, the action the one before it
		}
		return action;
	}

	private static String classifySegment(String orig, String httpMethod, JsonNode body) {
		String seg = orig.toLowerCase(Locale.ROOT);
		if (seg.isEmpty() || seg.contains("upload")) {
			return null;   // a file upload belongs to a save that is logged by its own call
		}
		boolean camel = !seg.equals(orig);   // an upper-case letter shows where the words start; an all-lower-case legacy name has no visible boundary
		if (seg.startsWith("generate") && (!camel || boundary(orig, 8))) {
			for (String word : FILE_WORDS) {
				if (seg.contains(word)) {
					return null;   // generateExcel, generateXml ...: a file
				}
			}
			for (String word : words(orig)) {
				for (String file : FILE_SHORT_WORDS) {
					if (word.equals(file)) {
						return null;   // generateCOPRARLoadEDI, generateIGMloadEDI
					}
				}
			}
			return "ADD";   // generate (payroll), generateJv, generatePayment ...: records are made
		}
		for (String read : READ_PREFIXES) {
			if (seg.startsWith(read) && (!camel || boundary(orig, read.length()) || (!STRICT_READ_PREFIXES.contains(read) && !derivedWord(orig, read.length())))) {
				return null;
			}
		}
		boolean listing = seg.endsWith("list") || seg.endsWith("details") || seg.endsWith("count");
		if (seg.startsWith("reverse") && (!camel || boundary(orig, 7))) {
			return listing ? null : "REVERSAL";
		}
		if (startsVerb(seg, orig, camel, "delete") || startsVerb(seg, orig, camel, "remove")) {
			return "DELETE";
		}
		if (!listing) {
			if (seg.contains("cancel")) {
				return "CANCEL";
			}
			if (seg.contains("approve")) {
				return "APPROVE";
			}
			if (seg.contains("reject")) {
				return "REJECT";
			}
		}
		if (startsVerb(seg, orig, camel, "update") || startsVerb(seg, orig, camel, "modify") || startsVerb(seg, orig, camel, "change")) {
			return "UPDATE";
		}
		if (seg.startsWith("edit")) {
			return isWriteMethod(httpMethod) && looksLikeSavedForm(body) ? "UPDATE" : null;
		}
		if (startsVerb(seg, orig, camel, "save") || startsVerb(seg, orig, camel, "insert") || startsVerb(seg, orig, camel, "create") || startsVerb(seg, orig, camel, "issue")) {
			return "ADD";
		}
		if (!listing && !seg.startsWith("addr") && startsVerb(seg, orig, camel, "add")) {
			return "ADD";   // addAdvance, addBooking - not address / addressBook
		}
		if (camel && orig.length() > 4 && orig.endsWith("Edit")) {
			return isWriteMethod(httpMethod) && looksLikeSavedForm(body) ? "UPDATE" : null;   // expensesEdit saves a form, withholdEdit / advanceEdit load one
		}
		if (!listing) {
			for (String[] va : VERB_ACTIONS) {
				if (seg.endsWith(va[0])) {
					return va[1];   // agentSave, expensesAdd, bulkDelete, pswdUpdate, jvPosting
				}
			}
			for (String[] va : ENDING_VERB_ACTIONS) {
				if (seg.endsWith(va[0])) {
					return va[1];   // accountingYearClose, jobOrderMonthClose
				}
			}
			if (camel) {
				String[] words = words(orig);
				boolean hasList = false;
				for (String word : words) {
					hasList |= word.equals("list") || word.equals("lists");
				}
				for (String word : words) {
					for (String[] va : VERB_ACTIONS) {
						if (word.equals(va[0])) {
							return va[1];   // draftModifyLoadingSummary, agentSaveDraft
						}
					}
					for (String[] va : ENDING_VERB_ACTIONS) {
						if (!hasList && word.equals(va[0])) {
							return va[1];   // accountingYearCloseSales - but not tripListByCloseDate
						}
					}
				}
			}
			for (String p : UPDATE_PREFIXES) {
				// "set" only where the capital letter shows the word ends (setOff, not settings / setup / settlement); the others are unambiguous
				if (seg.startsWith(p) && (camel ? ("set".equals(p) ? boundary(orig, p.length()) : startsVerb(seg, orig, camel, p)) : !"set".equals(p))) {
					return "UPDATE";
				}
			}
		}
		return null;
	}

	/** the name starts with the verb as a word: update + "Draft" yes, updated + "Records" no; an all-lower-case legacy name has no visible word boundary and is taken as written */
	private static boolean startsVerb(String seg, String orig, boolean camel, String verb) {
		if (!seg.startsWith(verb)) {
			return false;
		}
		if (!camel || boundary(orig, verb.length())) {
			if (!camel && seg.endsWith("list") && seg.startsWith(verb + "d")) {
				return false;   // deletedlist, savedlist: the list of what was deleted / saved
			}
			return !(orig.length() == verb.length() + 1 && "ds".indexOf(seg.charAt(verb.length())) >= 0);   // not "saved" / "saves" as a whole name
		}
		return !derivedWord(orig, verb.length());   // updatebookingRequest yes, updatedBy / savedFilters / createsList no
	}

	/** the lower-case run that follows a prefix of {@code length} characters is an ending of the same word (loading, saved, updates), not the start of another one (getcancelReasons, updatebookingRequest) */
	private static boolean derivedWord(String orig, int length) {
		int end = length;
		while (end < orig.length() && Character.isLowerCase(orig.charAt(end))) {
			end++;
		}
		return DERIVED.contains(orig.substring(length, end).toLowerCase(Locale.ROOT));
	}

	/** what a verb + a lower-case run is when it is a derived word, not a verb + a legacy lower-case word */
	private static final java.util.Set<String> DERIVED = new java.util.HashSet<String>(java.util.Arrays.asList("d", "s", "ed", "es", "ing", "ion", "ions", "or", "er", "ers"));

	/** the camel-case words of a name, lower-cased: draftModifyLoadingSummary -> [draft, modify, loading, summary] */
	private static String[] words(String orig) {
		return orig.replaceAll("([a-z0-9])([A-Z])", "$1 $2").toLowerCase(Locale.ROOT).split(" ");
	}

	/** the word {@code prefix} ends at {@code length}: the name ends there or the next letter is not a lower-case one (isDuplicate, issueNote: "is" ends in isDuplicate only) */
	private static boolean boundary(String orig, int length) {
		return orig.length() <= length || !Character.isLowerCase(orig.charAt(length));
	}

	/** an object with several fields (or a list of such objects) is a saved form; an id, a number or a one-field object is the request to load one */
	static boolean looksLikeSavedForm(JsonNode body) {
		if (body == null) {
			return false;
		}
		if (body.isObject()) {
			return body.size() >= 4;
		}
		if (body.isArray() && body.size() > 0) {
			JsonNode first = body.get(0);
			return first.isObject() && first.size() >= 3;
		}
		return false;
	}

	/** the last path segment that is not a number ({@code /delete/12} is "delete"), without a query string */
	static String lastSegment(String uri) {
		String[] parts = segments(uri);
		int k = lastIndex(parts);
		return k < 0 ? "" : parts[k];
	}

	/** the non-empty path segments, without a query string */
	private static String[] segments(String uri) {
		if (uri == null) {
			return new String[0];
		}
		int q = uri.indexOf('?');
		String path = q >= 0 ? uri.substring(0, q) : uri;
		java.util.List<String> out = new java.util.ArrayList<String>();
		for (String p : path.split("/")) {
			if (!p.isEmpty()) {
				out.add(p);
			}
		}
		return out.toArray(new String[0]);
	}

	/** index of the last segment that is not a plain number, -1 when there is none */
	private static int lastIndex(String[] parts) {
		for (int i = parts.length - 1; i >= 0; i--) {
			if (!parts[i].matches("\\d+")) {
				return i;
			}
		}
		return -1;
	}

	/** the business number the call acted on: a request parameter, else a property of the JSON body, else a numeric last path segment */
	static String recordKey(HttpServletRequest request, JsonNode body) {
		if (AuditRedactor.isSensitive(lastSegment(request.getRequestURI()))) {
			return null;   // changePassword, resetPassword, tokenLogin ...: whatever such a call carries is a secret or sits next to one
		}
		Map<String, String[]> params = request.getParameterMap();
		for (String field : KEY_FIELDS) {
			for (Map.Entry<String, String[]> p : params.entrySet()) {
				if (p.getKey().equalsIgnoreCase(field) && p.getValue().length > 0) {
					String v = plausible(AuditText.clean(p.getValue()[0], 100));
					if (v != null) {
						return v;
					}
				}
			}
		}
		if (body != null) {
			JsonNode target = body.isArray() && body.size() > 0 ? body.get(0) : body;
			if (target.isObject()) {
				Map<String, JsonNode> byName = new HashMap<String, JsonNode>();
				java.util.List<Map.Entry<String, JsonNode>> inOrder = new java.util.ArrayList<Map.Entry<String, JsonNode>>();
				Iterator<Map.Entry<String, JsonNode>> it = target.fields();
				while (it.hasNext()) {
					Map.Entry<String, JsonNode> e = it.next();
					if (e.getValue().isValueNode() && !e.getValue().isNull() && !isSecretName(e.getKey())) {
						byName.put(e.getKey().toLowerCase(Locale.ROOT), e.getValue());
						inOrder.add(e);
					}
				}
				for (String field : KEY_FIELDS) {
					String v = scalarKey(byName.get(field.toLowerCase(Locale.ROOT)));
					if (v != null) {
						return v;
					}
				}
				// then the first *No / *Code / *Id field in the order the client wrote them (the JSON tree keeps the document order)
				for (Map.Entry<String, JsonNode> e : inOrder) {
					if (GENERIC_KEY_NAME.matcher(e.getKey()).matches()) {
						String v = scalarKey(e.getValue());
						if (v != null) {
							return v;
						}
					}
				}
			} else if (target.isValueNode()) {
				String v = scalarKey(target);
				if (v != null) {
					return v;
				}
			}
		}
		if (body == null) {
			// "@RequestBody String invoiceNo": the body is the bare number (valid JSON only when quoted)
			byte[] raw = AuditBody.bytes(request);
			if (raw.length > 0 && raw.length <= 120) {
				String text = AuditText.clean(AuditBody.text(request), 100);
				if (text != null && text.length() <= 60 && text.indexOf('{') < 0 && text.indexOf('[') < 0 && text.indexOf(' ') < 0) {
					return plausible(text);
				}
			}
		}
		String[] parts = request.getRequestURI().split("/");
		String last = parts.length == 0 ? "" : parts[parts.length - 1];
		return last.matches("\\d+") ? last : null;
	}

	/** a name that can never carry a business number: a secret (password, token, sessionId, otpCode ...) or a one-time / postal code (resetCode, verificationCode, pinCode, zipCode) */
	private static boolean isSecretName(String name) {
		if (AuditRedactor.isSensitive(name)) {
			return true;
		}
		for (String word : name.replaceAll("([a-z0-9])([A-Z])", "$1 $2").toLowerCase(Locale.ROOT).split("[^a-z0-9]+")) {
			if (word.equals("reset") || word.startsWith("verif") || word.equals("pin") || word.equals("pincode") || word.equals("zip") || word.equals("zipcode") || word.equals("postal")
					|| word.equals("postcode") || word.equals("session")) {
				return true;
			}
		}
		return false;
	}

	/** a value that can be a business number: a number or a short text without line breaks (an id typed into a body of one value counts too) */
	private static String scalarKey(JsonNode v) {
		if (v == null || v.isNull() || v.isBoolean()) {
			return null;
		}
		String s = AuditText.clean(v.asText(), 100);
		return s == null || s.length() > 60 ? null : plausible(s);
	}

	/** not a placeholder: an id of 0 / -1 (a new record), Y / N, true / false / null say nothing about which record */
	private static String plausible(String s) {
		if (s == null || s.equals("0") || s.equals("-1") || "y".equalsIgnoreCase(s) || "n".equalsIgnoreCase(s) || "true".equalsIgnoreCase(s) || "false".equalsIgnoreCase(s)
				|| "null".equalsIgnoreCase(s)) {
			return null;
		}
		return s;
	}
}
