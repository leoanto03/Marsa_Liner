package com.feedertech.common.audit;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpSession;

import com.feedertech.master.user.FormMasterBean;
import com.feedertech.master.user.UserDetail;

/**
 * 2-Nov-2026 (Audit Log / Error Log): names the screen a request or a browser event belongs to - without a database query. The signed-in user's
 * session already holds the menu ({@link UserDetail#getlFormMasterBean()}: form code, name, ui-router state = {@code form_url}) and the two
 * template maps ({@code form_list_page_url} / {@code form_add_page_url} -> form code), so an index built once per session answers:
 * <ol>
 * <li>the ui-router state name ({@code X-Screen-State}) = a menu entry -> its form name;</li>
 * <li>the state's template path ({@code X-Screen-Template}) = the list page or the add / edit page of a menu entry -> its form name
 * ("(Add / Edit)" appended for the add page);</li>
 * <li>the state's title ("DA Invoice Add"), when it says more than one word;</li>
 * <li>a readable version of the state name.</li>
 * </ol>
 */
public final class AuditScreenResolver {

	static final String SESSION_KEY = "AUDIT_SCREEN_INDEX";

	/** the answer: {@code code} is empty when the screen is not a menu entry */
	public static final class Screen {
		public final String code;
		public final String name;

		Screen(String code, String name) {
			this.code = code == null ? "" : code;
			this.name = name;
		}
	}

	/** state -> {code, name}, form code -> name, template path -> form code (list / add); Serializable because the session may be replicated */
	static final class Index implements Serializable {
		private static final long serialVersionUID = 1L;
		final Map<String, String[]> byState = new HashMap<String, String[]>();
		final Map<String, String> nameByCode = new HashMap<String, String>();
		final Map<String, String> listTemplate = new HashMap<String, String>();
		final Map<String, String> addTemplate = new HashMap<String, String>();
	}

	private AuditScreenResolver() {
	}

	public static Screen resolve(UserDetail user, HttpSession session, String state, String template, String title, String route) {
		try {
			return resolveUnsafe(user, session, state, template, title, route);
		} catch (RuntimeException e) {
			// the screen is only a label and its three inputs are request headers (a client can send anything): whatever is in them, the event is still recorded
			return new Screen("", AuditText.clean(state, 120));
		}
	}

	private static Screen resolveUnsafe(UserDetail user, HttpSession session, String state, String template, String title, String route) {
		Index idx = user == null ? null : indexFor(user, session);
		if (idx != null) {
			if (state != null) {
				String[] hit = idx.byState.get(state);
				if (hit != null) {
					return new Screen(hit[0], hit[1]);
				}
			}
			String key = templateKey(template);
			if (key != null) {
				String code = idx.listTemplate.get(key);
				boolean add = false;
				if (code == null) {
					code = idx.addTemplate.get(key);
					add = code != null;
				}
				String name = code == null ? null : idx.nameByCode.get(code);
				if (name != null) {
					return new Screen(code, add ? name + " (Add / Edit)" : name);
				}
			}
		}
		return new Screen("", fallbackName(state, title, route));
	}

	/** the title when it is more than one word, else the readable state name (with the one-word title in brackets), else the route */
	static String fallbackName(String state, String title, String route) {
		String t = AuditText.clean(title, 120);
		boolean multi = t != null && t.indexOf(' ') > 0;
		if (multi) {
			return t;
		}
		String h = humanize(state);
		if (h != null) {
			return t == null ? h : h + " (" + t + ")";
		}
		if (t != null) {
			return t;
		}
		return humanizeRoute(route);
	}

	/** {@code app.finance.invoice.daInvoiceList} -> "Da Invoice List" (the last state segment, camel case split) */
	static String humanize(String state) {
		String s = AuditText.clean(state, 200);
		if (s == null) {
			return null;
		}
		String last = s.substring(s.lastIndexOf('.') + 1);
		StringBuilder b = new StringBuilder();
		for (int i = 0; i < last.length(); i++) {
			char c = last.charAt(i);
			if (i > 0 && Character.isUpperCase(c) && (Character.isLowerCase(last.charAt(i - 1)) || Character.isDigit(last.charAt(i - 1)))) {
				b.append(' ');
			}
			b.append(c == '-' || c == '_' ? ' ' : c);
		}
		String out = b.toString().trim();
		return out.isEmpty() ? null : Character.toUpperCase(out.charAt(0)) + out.substring(1);
	}

	/** {@code /marsaliner/invoice/daInvoice/list} -> "Invoice DaInvoice List" (the tenant segment and ids are left out) */
	static String humanizeRoute(String route) {
		String r = AuditText.clean(route, 300);
		if (r == null) {
			return null;
		}
		String[] parts = r.replaceAll("^[#/]+", "").split("/");
		StringBuilder b = new StringBuilder();
		for (int i = 1; i < parts.length && i < 4; i++) {
			if (parts[i].isEmpty()) {
				continue;   // "/a//b": the route comes from a request header, so it can hold anything
			}
			if (parts[i].matches(".*\\d.*") && !parts[i].matches("[A-Za-z]+\\d?")) {
				break;
			}
			if (b.length() > 0) {
				b.append(' ');
			}
			b.append(Character.toUpperCase(parts[i].charAt(0))).append(parts[i].substring(1));
		}
		return b.length() == 0 ? null : b.toString();
	}

	/** "views/finance/x/Page", "/views/finance/x/Page.jsp?v=1" -> "/views/finance/x/page" */
	static String templateKey(String template) {
		String t = AuditText.clean(template, 500);
		if (t == null) {
			return null;
		}
		int q = t.indexOf('?');
		if (q >= 0) {
			t = t.substring(0, q);
		}
		if (t.endsWith(".jsp")) {
			t = t.substring(0, t.length() - 4);
		}
		if (!t.startsWith("/")) {
			t = "/" + t;
		}
		return t.toLowerCase(java.util.Locale.ROOT);
	}

	/** the index of this user's menu, kept in the session (built from the menu tree on first use) */
	static Index indexFor(UserDetail user, HttpSession session) {
		if (session != null) {
			try {
				Object cached = session.getAttribute(SESSION_KEY);
				if (cached instanceof Index) {
					return (Index) cached;
				}
			} catch (IllegalStateException invalidated) {
				session = null;
			}
		}
		Index idx = new Index();
		addForms(idx, user.getlFormMasterBean(), 0);
		addTemplates(idx.listTemplate, user.getListUrlFormCodeMap());
		addTemplates(idx.addTemplate, user.getAddUrlFormCodeMap());
		if (session != null) {
			try {
				session.setAttribute(SESSION_KEY, idx);
			} catch (IllegalStateException invalidated) {
				// the session ended meanwhile: the index is simply not cached
			}
		}
		return idx;
	}

	private static void addForms(Index idx, List<FormMasterBean> forms, int depth) {
		if (forms == null || depth > 6) {
			return;
		}
		for (FormMasterBean f : forms) {
			if (f == null) {
				continue;
			}
			String code = f.getFormCode();
			String name = AuditText.clean(f.getFormName(), 255);
			if (code != null && name != null) {
				idx.nameByCode.put(code, name);
				String url = f.getFormUrl();
				if (url != null && !url.trim().isEmpty()) {
					idx.byState.put(url.trim(), new String[] { code, name });
				}
			}
			addForms(idx, f.getlFormMasterBean(), depth + 1);
		}
	}

	private static void addTemplates(Map<String, String> target, Map<String, String> source) {
		if (source == null) {
			return;
		}
		for (Map.Entry<String, String> e : source.entrySet()) {
			String key = templateKey(e.getKey());
			if (key != null && e.getValue() != null && !e.getValue().isEmpty()) {
				target.put(key, e.getValue());
			}
		}
	}

	/** the form code of the screen whose list page is {@code jspPath} in the user's list-page map (null when the screen is not in the menu) */
	public static String formCodeOfListPage(UserDetail user, String jspPath) {
		if (user == null) {
			return null;
		}
		Map<String, String> map = user.getListUrlFormCodeMap();
		if (map == null) {
			return null;
		}
		String wanted = templateKey(jspPath);
		for (Map.Entry<String, String> e : map.entrySet()) {
			if (wanted != null && wanted.equals(templateKey(e.getKey())) && e.getValue() != null && !e.getValue().isEmpty()) {
				return e.getValue();
			}
		}
		return null;
	}
}
