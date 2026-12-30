package com.feedertech.salesmktg.pricing.sfsrate;

import java.util.ArrayList;
import java.util.List;

/**
 * Request bean for the CRR floor check. One instance per CRR save; each
 * {@link SfsRateCheckLineBean} is one port-pair line of the request.
 */
public class SfsRateCheckBean {

	private String mloCode;
	private List<SfsRateCheckLineBean> lines = new ArrayList<>();

	public String getMloCode() {
		return mloCode;
	}

	public void setMloCode(String mloCode) {
		this.mloCode = mloCode;
	}

	public List<SfsRateCheckLineBean> getLines() {
		return lines;
	}

	public void setLines(List<SfsRateCheckLineBean> lines) {
		this.lines = lines;
	}
}
