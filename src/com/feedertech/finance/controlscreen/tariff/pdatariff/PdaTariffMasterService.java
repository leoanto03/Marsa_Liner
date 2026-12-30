package com.feedertech.finance.controlscreen.tariff.pdatariff;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface PdaTariffMasterService {

	List<PdaTariffMasterBean> getList(int limit, int offset);

	PdaTariffMasterBean getById(int pdaTariffId);

	List<SelectivityBean> getVessel();

	List<SelectivityBean> getPort(String vesselCode);

	List<SelectivityBean> getCurrency();

	boolean delete(int pdaTariffId);

	List<PdaTariffCostDetailBean> getCostType();

	void saveCostType(PdaTariffCostDetailBean costType) throws CustomException;

	int save(PdaTariffMasterBean bean) throws CustomException;

	void saveFile(int pdaTariffId, String fileType, MultipartFile file) throws Exception;
}
