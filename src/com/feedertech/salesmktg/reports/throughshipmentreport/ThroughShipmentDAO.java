package com.feedertech.salesmktg.reports.throughshipmentreport;

import java.util.List;

import com.feedertech.salesmktg.reports.loadingavgreport.AverageRevBean;

public interface ThroughShipmentDAO {

	public List<ThroughShipmentBean> getDetailsExcel(ThroughShipmentBean throughShipmentBean);

}
