package com.feedertech.salesmktg.generalRateIncrease;

import java.util.ArrayList;
import java.util.List;

public interface GRIDAO {
	public List<GRIBean> getSurcharges();

	public ArrayList getquotationsRecords(GRIBean bean);

	public void increaseQuotSurcharges(GRIBean lbean);
}
