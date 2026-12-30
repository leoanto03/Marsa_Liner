package com.feedertech.finance.invoice.deadfreight;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface DeadFreightService {

	List<DeadFreightBean> getCustomerList() throws CustomException;

	List<DeadFreightBean> getVesselList() throws CustomException;

	List<DeadFreightBean> getVoyageList(String vesselName) throws CustomException;

	List<DeadFreightBean> getSlotList() throws CustomException;

}
