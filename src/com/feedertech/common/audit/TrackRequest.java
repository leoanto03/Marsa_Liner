package com.feedertech.common.audit;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * 2-Nov-2026 (Audit Log): body of {@code POST {tenant}/app/activitylog/track} - a batch of browser events (VIEW / CLICK / SELECT) sent by auditTracker.js.
 * Nothing in it identifies the user: the user, IP and browser always come from the request itself.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class TrackRequest {

	private List<Event> events;

	public List<Event> getEvents() {
		return events;
	}

	public void setEvents(List<Event> events) {
		this.events = events;
	}

	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class Event {
		private String type;
		private String route;
		private String state;
		private String template;
		private String title;
		private String recordKey;
		private String label;
		private long ageMs;

		public String getType() {
			return type;
		}

		public void setType(String type) {
			this.type = type;
		}

		public String getRoute() {
			return route;
		}

		public void setRoute(String route) {
			this.route = route;
		}

		public String getState() {
			return state;
		}

		public void setState(String state) {
			this.state = state;
		}

		public String getTemplate() {
			return template;
		}

		public void setTemplate(String template) {
			this.template = template;
		}

		public String getTitle() {
			return title;
		}

		public void setTitle(String title) {
			this.title = title;
		}

		public String getRecordKey() {
			return recordKey;
		}

		public void setRecordKey(String recordKey) {
			this.recordKey = recordKey;
		}

		public String getLabel() {
			return label;
		}

		public void setLabel(String label) {
			this.label = label;
		}

		public long getAgeMs() {
			return ageMs;
		}

		public void setAgeMs(long ageMs) {
			this.ageMs = ageMs;
		}
	}
}
