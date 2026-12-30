package com.feedertech.common.audit;

import java.net.InetAddress;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.feedertech.master.user.UserDetail;

/**
 * 2-Nov-2026 (Audit Log / Error Log): who and where a request came from.
 * <ul>
 * <li>The client IP is read from the request itself. {@code X-Forwarded-For} / {@code X-Real-IP} are believed only when the TCP peer is a loopback /
 * private address (a reverse proxy on the same network) and then only the entry the NEAREST trusted proxy appended ({@code proxyHops} from the right):
 * the leftmost entry is typed by the client and would let anybody write any address into the log.</li>
 * <li>The user comes from the Spring security context ({@link UserDetail}, the session principal).</li>
 * <li>The screen headers {@code X-Screen-Route / -State / -Template / -Title} are sent URI-encoded by auditTracker.js.</li>
 * </ul>
 */
public final class AuditRequestUtil {

	public static final String ROUTE_HEADER = "X-Screen-Route";
	public static final String STATE_HEADER = "X-Screen-State";
	public static final String TEMPLATE_HEADER = "X-Screen-Template";
	public static final String TITLE_HEADER = "X-Screen-Title";

	private static final Pattern IPV4 = Pattern.compile("^(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)(\\.(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)){3}$");
	private static final Pattern IPV6 = Pattern.compile("^[0-9a-fA-F:.]{2,45}(%[A-Za-z0-9._-]{1,15})?$");

	private AuditRequestUtil() {
	}

	/** the address of the machine the user sits at ({@code proxyHops} = reverse proxies that append to X-Forwarded-For; 0 ignores the header) */
	public static String clientIp(HttpServletRequest request, int proxyHops) {
		String remote = normalise(request.getRemoteAddr());
		if (proxyHops <= 0 || !isTrustedProxy(remote)) {
			return remote;
		}
		List<String> chain = forwardedChain(request.getHeader("X-Forwarded-For"));
		if (!chain.isEmpty()) {
			return normalise(chain.get(Math.max(0, chain.size() - proxyHops)));
		}
		String real = request.getHeader("X-Real-IP");
		if (real != null && isIpLiteral(real.trim())) {
			return normalise(real.trim());
		}
		return remote;
	}

	/** the raw X-Forwarded-For header, for proxy debugging (cut to the column width by the event) */
	public static String forwardedFor(HttpServletRequest request) {
		return request.getHeader("X-Forwarded-For");
	}

	/** the valid addresses of an X-Forwarded-For header, in order (garbage entries are skipped) */
	static List<String> forwardedChain(String header) {
		List<String> out = new ArrayList<String>();
		if (header == null) {
			return out;
		}
		for (String part : header.split(",")) {
			String candidate = part.trim();
			if (isIpLiteral(candidate)) {
				out.add(candidate);
			}
		}
		return out;
	}

	static boolean isIpLiteral(String s) {
		if (s == null || s.isEmpty() || s.length() > 50) {
			return false;
		}
		if (s.indexOf(':') < 0) {
			return IPV4.matcher(s).matches();
		}
		if (!IPV6.matcher(s).matches()) {
			return false;
		}
		try {
			InetAddress.getByName(s);   // a literal: no name lookup happens
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	/** loopback, site-local (10/8, 172.16/12, 192.168/16), link-local and the IPv6 unique-local range: where a reverse proxy of ours sits */
	static boolean isTrustedProxy(String ip) {
		if (!isIpLiteral(ip)) {
			return false;
		}
		try {
			InetAddress a = InetAddress.getByName(ip);
			if (a.isLoopbackAddress() || a.isSiteLocalAddress() || a.isLinkLocalAddress()) {
				return true;
			}
			byte[] b = a.getAddress();
			return b.length == 16 && (b[0] & 0xFE) == 0xFC;   // fc00::/7
		} catch (Exception e) {
			return false;
		}
	}

	/** IPv6 loopback becomes 127.0.0.1 (what a developer expects to see), an IPv4-mapped IPv6 address becomes the IPv4 address */
	static String normalise(String ip) {
		if (ip == null) {
			return null;
		}
		String s = ip.trim();
		if ("0:0:0:0:0:0:0:1".equals(s) || "::1".equals(s)) {
			return "127.0.0.1";
		}
		String lower = s.toLowerCase(java.util.Locale.ROOT);
		if (lower.startsWith("::ffff:") && s.indexOf('.') > 0) {
			return s.substring(7);
		}
		return s;
	}

	/** the signed-in user of this thread, or null (anonymous / no security context) */
	public static UserDetail currentUser() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (auth != null && auth.getPrincipal() instanceof UserDetail) {
			return (UserDetail) auth.getPrincipal();
		}
		return null;
	}

	/** the login name of a non-UserDetail principal (not "anonymousUser"), else null */
	public static String otherAuthenticatedName() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (auth == null || auth.getPrincipal() instanceof UserDetail || !auth.isAuthenticated()) {
			return null;
		}
		String name = auth.getName();
		return name == null || "anonymousUser".equals(name) ? null : name;
	}

	/** the request of the calling thread, or null on a worker thread */
	public static HttpServletRequest currentRequest() {
		RequestAttributes attrs = RequestContextHolder.getRequestAttributes();
		return attrs instanceof ServletRequestAttributes ? ((ServletRequestAttributes) attrs).getRequest() : null;
	}

	/** a screen header, decoded; null when absent. The values are cut to {@code max} characters and cleaned of control characters. */
	public static String screenHeader(HttpServletRequest request, String name, int max) {
		String raw = request.getHeader(name);
		return decode(raw, max);
	}

	static String decode(String raw, int max) {
		if (raw == null || raw.isEmpty()) {
			return null;
		}
		String value = raw;
		try {
			value = URLDecoder.decode(raw.replace("+", "%2B"), "UTF-8");
		} catch (Exception e) {
			// not encoded after all: keep the raw text
		}
		return AuditText.clean(value, max);
	}

	/**
	 * Is this a call whose JSON body is worth caching for the audit log?
	 *
	 * The kit asked only for {tenant}/app/... and {tenant}/api/..., because in
	 * its own projects every API call lives under one of those. Here about a
	 * third of the write endpoints do not (purchaseOrder, booking, voyage,
	 * asset, bunkerRate, mis, ...), and AuditLogInterceptor is registered on
	 * /** in mvcconfig.xml for that reason. If this method stayed narrow, those
	 * writes would still be recorded but would lose their record number, which
	 * is read from the body - so it matches the interceptor instead.
	 *
	 * Everything that can never be a write is excluded. The caller
	 * (AuditBodyCachingFilter) then still only wraps small JSON bodies, so a
	 * GET, a form post and a multipart upload pass through untouched whatever
	 * this returns.
	 */
	public static boolean isApiPath(String uri) {
		if (uri == null) {
			return false;
		}
		// contains(), not startsWith(): getRequestURI() carries the context path
		// (/feedertech_v2-1.0/js/...) when the WAR is not deployed at the root.
		return uri.indexOf("/js/") < 0 && uri.indexOf("/css/") < 0 && uri.indexOf("/img/") < 0
				&& uri.indexOf("/fonts/") < 0 && uri.indexOf("/views/") < 0
				&& uri.indexOf("/app/activitylog/") < 0 && uri.indexOf("/app/errorlog/") < 0;
	}
}
