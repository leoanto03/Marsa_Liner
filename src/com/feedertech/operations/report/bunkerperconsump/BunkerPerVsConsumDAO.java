package com.feedertech.operations.report.bunkerperconsump;

import java.util.List;

public interface BunkerPerVsConsumDAO {

	public BunkerPerVsConsumResultBean getvessel();

	public List<BunkerPerVsConsumBean> getBunkerConsumption(String month, String year, String vessel, String voyage,String fuelType);
}
