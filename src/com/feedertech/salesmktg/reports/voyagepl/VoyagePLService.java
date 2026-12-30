package com.feedertech.salesmktg.reports.voyagepl;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface VoyagePLService {

	public VoyagePLResultBean getvessel();

	public VoyagePLResultBean getvoyage(String vesselId);

	public List<VoyagePL> excelExport(String path, String imgPath, String voyage) throws CustomException;
}
