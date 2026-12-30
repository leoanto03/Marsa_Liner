package com.feedertech.finance.controlscreen.tariff.agencytariff;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.operation.report.voyageCosting.VoyageCostingDAO;

@Service
public class AgencyTariffServiceImpl implements AgencyTariffService {

	@Autowired
	AgencyTariffDAO objAgencyTariffDAO;
	
	@Autowired
	VoyageCostingDAO VoyageCostingDAO;

	@Override
	public List<AgencyTariffBean> getAgencyTariffList(int limit, int offset) throws CustomException {
		return objAgencyTariffDAO.getAgencyTariffList(limit, offset);
	}

	@Override
	public AgencyTariffResultBean getPol() {
		return objAgencyTariffDAO.getPol();
	}

	@Override
	public AgencyTariffResultBean getService() {
		return objAgencyTariffDAO.getService();
	}

	@Override
	public AgencyTariffResultBean getCurrency() {
		return objAgencyTariffDAO.getCurrency();
	}

	@Override
	public AgencyTariffResultBean getAgentName() {
		return objAgencyTariffDAO.getAgentName();
	}

	@Override
	public boolean deleteAgencyTatiffDetail(int agentCode) {
		return objAgencyTariffDAO.deleteAgencyTatiffDetail(agentCode);
	}

	@Override
	public AgencyTariffResultBean addAgencyTariff(AgencyTariffBean objAgencyTariffBean) {
		return objAgencyTariffDAO.addAgencyTariff(objAgencyTariffBean);
	}

	@Override
	public AgencyTariffBean editAgencyTariff(int agentCode) {
		return objAgencyTariffDAO.editAgencyTariff(agentCode);
	}

	@Override
	public AgencyTariffResultBean updateAgencyTariff(AgencyTariffBean objAgencyTariffBean) throws CustomException {
		return objAgencyTariffDAO.updateAgencyTariff(objAgencyTariffBean);
	}

	@Override
	public AgencyTariffResultBean getvoyage(String serviceId) {
		return objAgencyTariffDAO.getvoyage(serviceId);
	}

	@Override
	public void uploadFile(MultipartFile file) {
		objAgencyTariffDAO.uploadFile(file);

	}

	@Override
	public AgencyTariffResultBean getPrincipal() {
		return objAgencyTariffDAO.getPrincipal();
	}

	@Override
	public AgencyTariffResultBean getMLO() {
		return objAgencyTariffDAO.getMLO();
	}

	@Override
	public AgencyTariffResultBean getSlot() {
		return objAgencyTariffDAO.getSlot();
	}

	@Override
	public AgencyTariffResultBean copyAgent(String agentId, String copyAgentId,int agencyTariffId) throws CustomException {
		return objAgencyTariffDAO.copyAgent(agentId, copyAgentId,agencyTariffId);
	}

	@Override
	public AgencyTariffResultBean getActiveAgentName() {
		return objAgencyTariffDAO.getActiveAgentName();
	}

	@Override
	public AgencyTariffResultBean getCommonFunctionForList() {
		return objAgencyTariffDAO.getCommonFunctionForList();
	}

	@Override
	public List<AgencyCommissionBean> getAgencyCommissionList(AgencyCommissionBean commissionBean) {
		return objAgencyTariffDAO.getAgencyCommissionList(commissionBean);
	}

	@Override
	public List<SelectivityBean> getAgentList() {
		// TODO Auto-generated method stub
		return objAgencyTariffDAO.getAgentList();
	}
	
	@Override
	public boolean CheckAgfDateRange(AgencyTariffBean objAgencyTariffBean) throws CustomException {
		return objAgencyTariffDAO.CheckAgfDateRange(objAgencyTariffBean);
	}
	
	double hFoPreviousVoyQty = 0.0, hFoPreviousVoyRate = 0.0, FoPreviousVoyQty = 0.0, FoPreviousVoyRate = 0.0, FoPreviousVoyQty1 = 0.0,
			FoPreviousVoyRate1 = 0.0, FoPreviousVoyQty2 = 0.0, FoPreviousVoyRate2 = 0.0, FoPreviousVoyQty3 = 0.0, FoPreviousVoyRate3 = 0.0,
			FoPreviousPreVoyQty = 0.0, FoPreviousPreVoyRate = 0.0, FoPreviousPreVoyQty1 = 0.0, FoPreviousPreVoyRate1 = 0.0,
			FoPreviousPreVoyQty2 = 0.0, FoPreviousPreVoyRate2 = 0.0, FoPreviousPreVoyQty3 = 0.0, FoPreviousPreVoyRate3 = 0.0,
			hFoFinalOpeningStockRate = 0.0, hFOpeningStock1Qty = 0.0, hFOpeningStock1Rate = 0.0, hFOpeningStock2Qty = 0.0, hFOpeningStock2Rate = 0.0,
			hFOpeningStock3Qty = 0.0, hFOpeningStock3Rate = 0.0, hFOpeningStock4Qty = 0.0, hFOpeningStock4Rate = 0.0, hFopeningCost1 = 0.0,
			hFopeningCost2 = 0.0, hFopeningCost3 = 0.0, hFopeningCost4 = 0.0, hFoFinalPreOpeningStockRate = 0.0,hFo_Opening_Stock =0;

	String oldFOPreVoySlNo = "", fooldVoyageConsumption = "", oldFOPreviousPreVoySlNo = "", checkFoOpLessThanPreVoyQty = "", checkFoOpInElse = "",
			fooldpreviousVoyageConsumption = "",fooldOldpreviousVoyageConsumption="";
	
	@Override
	public double calcFoOPeningStock(String voyage, String prevoyage, boolean checkOnHire, double hFo_Opening_Stock,String fuelType,String bunkerType) throws Exception {

		hFoPreviousVoyQty = 0.0;
		hFoPreviousVoyRate = 0.0;
		FoPreviousVoyQty = 0.0;
		FoPreviousVoyRate = 0.0;
		FoPreviousVoyQty1 = 0.0;
		FoPreviousVoyRate1 = 0.0;
		FoPreviousVoyQty2 = 0.0;
		FoPreviousVoyRate2 = 0.0;
		FoPreviousVoyQty3 = 0.0;
		FoPreviousVoyRate3 = 0.0;
		FoPreviousPreVoyQty = 0.0;
		FoPreviousPreVoyRate = 0.0;
		FoPreviousPreVoyQty1 = 0.0;
		FoPreviousPreVoyRate1 = 0.0;
		FoPreviousPreVoyQty2 = 0.0;
		FoPreviousPreVoyRate2 = 0.0;
		FoPreviousPreVoyQty3 = 0.0;
		FoPreviousPreVoyRate3 = 0.0;
		hFoFinalOpeningStockRate = 0.0;
		hFOpeningStock1Qty = 0.0;
		hFOpeningStock1Rate = 0.0;
		hFOpeningStock2Qty = 0.0;
		hFOpeningStock2Rate = 0.0;
		hFOpeningStock3Qty = 0.0;
		hFOpeningStock3Rate = 0.0;
		hFOpeningStock4Qty = 0.0;
		hFOpeningStock4Rate = 0.0;
		hFopeningCost1 = 0.0;
		hFopeningCost2 = 0.0;
		hFopeningCost3 = 0.0;
		hFopeningCost4 = 0.0;

		oldFOPreVoySlNo = "";
		fooldVoyageConsumption = "";
		oldFOPreviousPreVoySlNo = "";
		checkFoOpLessThanPreVoyQty = "";
		checkFoOpInElse = "";
		fooldpreviousVoyageConsumption = "";
		fooldOldpreviousVoyageConsumption = "";
		 
		try {

			if ("".equalsIgnoreCase(checkNullString(prevoyage)) || checkOnHire == true) {

				//List<Map<String, Object>> foPreviousVoyVal = VoyageCostingDAO.getonHireFoValuesvoyNull(voyage);
				List<Map<String, Object>> foPreviousVoyVal = VoyageCostingDAO.getOnHireFoValues(voyage,bunkerType);
				for (Map<String, Object> values : foPreviousVoyVal) {
					FoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_FO_QTY"))));
					FoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_FO"))));

					hFoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_FO_QTY"))));
					hFoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_FO"))));

					oldFOPreVoySlNo = fuelType.concat("-1");
				}
 
			} else {

				List<Map<String, Object>> foPreviousVoyVal = VoyageCostingDAO.getPreviousVoyFoValues(voyage,fuelType,bunkerType);

				for (Map<String, Object> values : foPreviousVoyVal) {

					if (fuelType.concat("-1").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						FoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						FoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

						hFoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						hFoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

					} else if (fuelType.concat("-2").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						FoPreviousVoyQty1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						FoPreviousVoyRate1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

						hFoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						hFoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

					} else if (fuelType.concat("-3").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						FoPreviousVoyQty2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						FoPreviousVoyRate2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

						hFoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						hFoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

					} else if (fuelType.concat("-4").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						FoPreviousVoyQty3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						FoPreviousVoyRate3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

						hFoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						hFoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));
					}

					oldFOPreVoySlNo = checkNullString(String.valueOf(values.get("BUNKER_TYPE")));
					fooldVoyageConsumption = checkNullString(String.valueOf(values.get("voyage_id")));
				}

				// List<Map<String, Object>> foPrePreVal =
				// VoyageCostingDAO.getPreviousPreFoValues(voyage);
			 
				List<Map<String, Object>> foPrePreVal = VoyageCostingDAO.getPreviousVoyFoValues(fooldVoyageConsumption,fuelType,bunkerType);

				for (Map<String, Object> values : foPrePreVal) {

					if (fuelType.concat("-1").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						FoPreviousPreVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						FoPreviousPreVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

					} else if (fuelType.concat("-2").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						FoPreviousPreVoyQty1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						FoPreviousPreVoyRate1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

					} else if (fuelType.concat("-3").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						FoPreviousPreVoyQty2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						FoPreviousPreVoyRate2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

					} else if (fuelType.concat("-4").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						FoPreviousPreVoyQty3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
						FoPreviousPreVoyRate3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

					}

					oldFOPreviousPreVoySlNo = checkNullString(String.valueOf(values.get("BUNKER_TYPE")));
					fooldpreviousVoyageConsumption = checkNullString(String.valueOf(values.get("voyage_id")));
				}
				}
		 
			boolean flagFo = false;
			// for Final OPSTock rate
			if (hFo_Opening_Stock < hFoPreviousVoyQty) {

				hFoFinalOpeningStockRate = hFoPreviousVoyRate;
				
				if(hFo_Opening_Stock <=hFoPreviousVoyQty ){
					hFOpeningStock1Qty = hFo_Opening_Stock;
				}else{
					hFOpeningStock1Qty =  FoPreviousVoyQty;
				}
				
				hFOpeningStock1Rate = hFoPreviousVoyRate;
				checkFoOpLessThanPreVoyQty = "YES";

				if (fuelType.concat("-4").equalsIgnoreCase(oldFOPreVoySlNo)) {
					hFoFinalPreOpeningStockRate = FoPreviousVoyRate2;
				}
				if (fuelType.concat("-3").equalsIgnoreCase(oldFOPreVoySlNo)) {
					hFoFinalPreOpeningStockRate = FoPreviousVoyRate1;
				}
				if (fuelType.concat("-2").equalsIgnoreCase(oldFOPreVoySlNo)) {
					hFoFinalPreOpeningStockRate = FoPreviousVoyRate;
				}

				if ("".equalsIgnoreCase(checkNullString(prevoyage)) || checkOnHire == true) {
					hFo_Opening_Stock = FoPreviousVoyQty;
					hFoFinalOpeningStockRate = hFoPreviousVoyRate;
					hFOpeningStock1Qty = FoPreviousVoyQty;
					hFOpeningStock1Rate = hFoPreviousVoyRate;

					hFopeningCost1 = hFOpeningStock1Qty * hFOpeningStock1Rate;
					hFopeningCost2 = hFOpeningStock2Qty * hFOpeningStock2Rate;
					hFopeningCost3 = hFOpeningStock3Qty * hFOpeningStock3Rate;
					hFopeningCost4 = hFOpeningStock4Qty * hFOpeningStock4Rate;

					hFoFinalOpeningStockRate = (hFopeningCost1 + hFopeningCost2 + hFopeningCost3 + hFopeningCost4) / hFo_Opening_Stock;
					if (Double.isNaN(hFoFinalOpeningStockRate)) {
						hFoFinalOpeningStockRate = 0.0;
					}

					System.out.println("hFopeningCost1 : " + hFOpeningStock1Qty + "/ hFOpeningStock1Rate " + hFOpeningStock1Rate);
					System.out.println("hFopeningCost2 : " + hFOpeningStock2Qty + "/ hFOpeningStock2Rate " + hFOpeningStock2Rate);
					System.out.println("hFopeningCost3 : " + hFOpeningStock3Qty + "/ hFOpeningStock3Rate " + hFOpeningStock3Rate);
					System.out.println("hFopeningCost4 : " + hFOpeningStock4Qty + "/ hFOpeningStock4Rate " + hFOpeningStock4Rate);
					checkFoOpInElse = "YES";
				}
			} 
				else if ("".equalsIgnoreCase(checkNullString(oldFOPreVoySlNo))){
				
				List<Map<String, Object>> foPreviousVoyVal = VoyageCostingDAO.getOnHireFoValuesLatest(voyage);
				//List<Map<String, Object>> foPreviousVoyVal = VoyageCostingDAO.getOnHireFoValues(voyage);
				for (Map<String, Object> values : foPreviousVoyVal) {
					FoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_FO_QTY"))));
					FoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_FO"))));

					hFoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_FO_QTY"))));
					hFoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_FO"))));
					
					if(hFo_Opening_Stock <= hFoPreviousVoyQty ){
						FoPreviousVoyQty = hFo_Opening_Stock ;
					}

					oldFOPreVoySlNo = fuelType.concat("-1");
				}
				
				hFo_Opening_Stock = FoPreviousVoyQty;
				hFoFinalOpeningStockRate = hFoPreviousVoyRate;
				hFOpeningStock1Qty = FoPreviousVoyQty;
				hFOpeningStock1Rate = hFoPreviousVoyRate;

				hFopeningCost1 = hFOpeningStock1Qty * hFOpeningStock1Rate;
				hFopeningCost2 = hFOpeningStock2Qty * hFOpeningStock2Rate;
				hFopeningCost3 = hFOpeningStock3Qty * hFOpeningStock3Rate;
				hFopeningCost4 = hFOpeningStock4Qty * hFOpeningStock4Rate;

				hFoFinalOpeningStockRate = (hFopeningCost1 + hFopeningCost2 + hFopeningCost3 + hFopeningCost4) / hFo_Opening_Stock;
				if (Double.isNaN(hFoFinalOpeningStockRate)) {
					hFoFinalOpeningStockRate = 0.0;
				}

				System.out.println("hFopeningCost1 : " + hFOpeningStock1Qty + "/ hFOpeningStock1Rate " + hFOpeningStock1Rate);
				System.out.println("hFopeningCost2 : " + hFOpeningStock2Qty + "/ hFOpeningStock2Rate " + hFOpeningStock2Rate);
				System.out.println("hFopeningCost3 : " + hFOpeningStock3Qty + "/ hFOpeningStock3Rate " + hFOpeningStock3Rate);
				System.out.println("hFopeningCost4 : " + hFOpeningStock4Qty + "/ hFOpeningStock4Rate " + hFOpeningStock4Rate);
				checkFoOpInElse = "YES";
				
			}
			else {

				if ("".equalsIgnoreCase(checkNullString(prevoyage)) || checkOnHire == true) {
					hFo_Opening_Stock = FoPreviousVoyQty;
					hFoFinalOpeningStockRate = hFoPreviousVoyRate;
					hFOpeningStock1Qty = FoPreviousVoyQty;
					hFOpeningStock1Rate = hFoPreviousVoyRate;

					hFopeningCost1 = hFOpeningStock1Qty * hFOpeningStock1Rate;
					hFopeningCost2 = hFOpeningStock2Qty * hFOpeningStock2Rate;
					hFopeningCost3 = hFOpeningStock3Qty * hFOpeningStock3Rate;
					hFopeningCost4 = hFOpeningStock4Qty * hFOpeningStock4Rate;

					hFoFinalOpeningStockRate = (hFopeningCost1 + hFopeningCost2 + hFopeningCost3 + hFopeningCost4) / hFo_Opening_Stock;
					if (Double.isNaN(hFoFinalOpeningStockRate)) {
						hFoFinalOpeningStockRate = 0.0;
					}

					System.out.println("hFopeningCost1 : " + hFOpeningStock1Qty + "/ hFOpeningStock1Rate " + hFOpeningStock1Rate);
					System.out.println("hFopeningCost2 : " + hFOpeningStock2Qty + "/ hFOpeningStock2Rate " + hFOpeningStock2Rate);
					System.out.println("hFopeningCost3 : " + hFOpeningStock3Qty + "/ hFOpeningStock3Rate " + hFOpeningStock3Rate);
					System.out.println("hFopeningCost4 : " + hFOpeningStock4Qty + "/ hFOpeningStock4Rate " + hFOpeningStock4Rate);
					checkFoOpInElse = "YES";
				} else {

					if (fuelType.concat("-4").equalsIgnoreCase(oldFOPreVoySlNo)) {

						hFOpeningStock1Qty = FoPreviousVoyQty3;
						hFOpeningStock1Rate = FoPreviousVoyRate3;

						if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty3 + FoPreviousVoyQty2))
								&& (hFo_Opening_Stock - (FoPreviousVoyQty3 + FoPreviousVoyQty2)) > 0) {
							hFOpeningStock2Qty = FoPreviousVoyQty2;
							hFOpeningStock2Rate = FoPreviousVoyRate2;
						} else {
							hFOpeningStock2Qty = hFo_Opening_Stock - FoPreviousVoyQty3;
							hFOpeningStock2Rate = FoPreviousVoyRate2;

							flagFo = true;
						}

						if (!flagFo) {
							if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty3 + FoPreviousVoyQty2 + FoPreviousVoyQty1))
									&& (hFo_Opening_Stock - (FoPreviousVoyQty3 + FoPreviousVoyQty2 + FoPreviousVoyQty1)) > 0) {
								hFOpeningStock3Qty = FoPreviousVoyQty1;
								hFOpeningStock3Rate = FoPreviousVoyRate1;
							} else {
								hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty3 + FoPreviousVoyQty2));
								hFOpeningStock3Rate = FoPreviousVoyRate1;

								flagFo = true;
							}
						}

						if (!flagFo) {
							if (hFo_Opening_Stock > (hFo_Opening_Stock
									- (FoPreviousVoyQty3 + FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty))
									&& (hFo_Opening_Stock - (FoPreviousVoyQty3 + FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty)) > 0) {
								hFOpeningStock4Qty = FoPreviousVoyQty;
								hFOpeningStock4Rate = FoPreviousVoyRate;
							} else {
								hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty3 + FoPreviousVoyQty2 + FoPreviousVoyQty1));
								hFOpeningStock4Rate = FoPreviousVoyRate;

								flagFo = true;
							}
						}

					}
					if (fuelType.concat("-3").equalsIgnoreCase(oldFOPreVoySlNo)) {

						hFOpeningStock1Qty = FoPreviousVoyQty2;
						hFOpeningStock1Rate = FoPreviousVoyRate2;

						if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1))
								&& (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1)) > 0) {
							hFOpeningStock2Qty = FoPreviousVoyQty1;
							hFOpeningStock2Rate = FoPreviousVoyRate1;
						} else {
							hFOpeningStock2Qty = hFo_Opening_Stock - FoPreviousVoyQty2;
							hFOpeningStock2Rate = FoPreviousVoyRate1;

							flagFo = true;
						}

						if (!flagFo) {
							if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty))
									&& (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty)) > 0) {
								hFOpeningStock3Qty = FoPreviousVoyQty;
								hFOpeningStock3Rate = FoPreviousVoyRate;
							} else {
								hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1));
								hFOpeningStock3Rate = FoPreviousVoyRate;

								flagFo = true;
							}
						}

						if (fuelType.concat("-4").equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {
							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty3))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty3)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty3;
									hFOpeningStock4Rate = FoPreviousPreVoyRate3;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty));
									hFOpeningStock4Rate = FoPreviousPreVoyRate3;

									flagFo = true;
								}
							}
						} else if (fuelType.concat("-3").equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {
							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty2))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty2)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty2;
									hFOpeningStock4Rate = FoPreviousPreVoyRate2;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty));
									hFOpeningStock4Rate = FoPreviousPreVoyRate2;

									flagFo = true;
								}
							}

						} else if (fuelType.concat("-2").equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {
							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty1))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty1)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty1;
									hFOpeningStock4Rate = FoPreviousPreVoyRate1;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty));
									hFOpeningStock4Rate = FoPreviousPreVoyRate1;

									flagFo = true;
								}
							}

						} else if (fuelType.concat("-1").equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {
							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty;
									hFOpeningStock4Rate = FoPreviousPreVoyRate;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty2 + FoPreviousVoyQty1 + FoPreviousVoyQty));
									hFOpeningStock4Rate = FoPreviousPreVoyRate;

									flagFo = true;
								}
							}
						}

					} else if (fuelType.concat("-2").equalsIgnoreCase(oldFOPreVoySlNo)) {

						hFOpeningStock1Qty = FoPreviousVoyQty1;
						hFOpeningStock1Rate = FoPreviousVoyRate1;

						if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousVoyQty1))
								&& (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousVoyQty1)) > 0) {
							hFOpeningStock2Qty = FoPreviousVoyQty;
							hFOpeningStock2Rate = FoPreviousVoyRate;
						} else {
							hFOpeningStock2Qty = hFo_Opening_Stock - FoPreviousVoyQty1;
							hFOpeningStock2Rate = FoPreviousVoyRate;
							
						
							flagFo = true;

						}

						if (fuelType.concat("-4").equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty3))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty3)) > 0) {
									hFOpeningStock3Qty = FoPreviousPreVoyQty3;
									hFOpeningStock3Rate = FoPreviousPreVoyRate3;
								} else {
									hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty));
									hFOpeningStock3Rate = FoPreviousPreVoyRate3;

									flagFo = true;
								}
							}

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty3 + FoPreviousPreVoyQty2))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty3 + FoPreviousPreVoyQty2)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty2;
									hFOpeningStock4Rate = FoPreviousPreVoyRate2;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty3));
									hFOpeningStock4Rate = FoPreviousPreVoyRate2;

									flagFo = true;
								}
							}

						} else if (fuelType.concat("-3").equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty2))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty2)) > 0) {
									hFOpeningStock3Qty = FoPreviousPreVoyQty2;
									hFOpeningStock3Rate = FoPreviousPreVoyRate2;
								} else {
									hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty));
									hFOpeningStock3Rate = FoPreviousPreVoyRate2;

									flagFo = true;
								}
							}

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty1;
									hFOpeningStock4Rate = FoPreviousPreVoyRate1;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty2));
									hFOpeningStock4Rate = FoPreviousPreVoyRate1;

									flagFo = true;
								}
							}
						} else if (fuelType.concat("-2").equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty1))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty1)) > 0) {
									hFOpeningStock3Qty = FoPreviousPreVoyQty1;
									hFOpeningStock3Rate = FoPreviousPreVoyRate1;
								} else {
									hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty));
									hFOpeningStock3Rate = FoPreviousPreVoyRate1;

									flagFo = true;
								}
							}

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty1 + FoPreviousPreVoyQty))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty1 + FoPreviousPreVoyQty)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty;
									hFOpeningStock4Rate = FoPreviousPreVoyRate;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty1));
									hFOpeningStock4Rate = FoPreviousPreVoyRate;

									flagFo = true;
								}
							}
						} else if (fuelType.concat("-1").equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty)) > 0) {
									hFOpeningStock3Qty = FoPreviousPreVoyQty;
									hFOpeningStock3Rate = FoPreviousPreVoyRate;
								} else {
									hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty));
									hFOpeningStock3Rate = FoPreviousPreVoyRate;

									flagFo = true;
								}
							}

						}

					} else if (fuelType.concat("-1").equalsIgnoreCase(oldFOPreVoySlNo)) {

						hFOpeningStock1Qty = FoPreviousVoyQty;
						hFOpeningStock1Rate = FoPreviousVoyRate;

						if (fuelType.concat("-4").equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {
							if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty3))
									&& (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty3)) > 0) {

								hFOpeningStock2Qty = FoPreviousPreVoyQty3;
								hFOpeningStock2Rate = FoPreviousPreVoyRate3;
							} else {
								hFOpeningStock2Qty = (hFo_Opening_Stock - FoPreviousVoyQty);
								hFOpeningStock2Rate = FoPreviousPreVoyRate3;

								flagFo = true;
							}

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty3 + FoPreviousPreVoyQty2))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty3 + FoPreviousPreVoyQty2)) > 0) {
									hFOpeningStock3Qty = FoPreviousPreVoyQty2;
									hFOpeningStock3Rate = FoPreviousPreVoyRate2;
								} else {
									hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty1 + FoPreviousVoyQty + FoPreviousPreVoyQty3));
									hFOpeningStock3Rate = FoPreviousPreVoyRate2;

									flagFo = true;
								}
							}

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty + FoPreviousPreVoyQty3 + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty + FoPreviousPreVoyQty3 + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty1;
									hFOpeningStock4Rate = FoPreviousPreVoyRate1;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty3 + FoPreviousPreVoyQty2));
									hFOpeningStock4Rate = FoPreviousPreVoyRate1;

									flagFo = true;
								}
							}

						} else if (fuelType.concat("-3").equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {
							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty2))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty2)) > 0) {
									hFOpeningStock2Qty = FoPreviousPreVoyQty2;
									hFOpeningStock2Rate = FoPreviousPreVoyRate2;
								} else {
									hFOpeningStock2Qty = (hFo_Opening_Stock - (FoPreviousVoyQty));
									hFOpeningStock2Rate = FoPreviousPreVoyRate2;

									flagFo = true;

								}
							}

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1)) > 0) {
									hFOpeningStock3Qty = FoPreviousPreVoyQty1;
									hFOpeningStock3Rate = FoPreviousPreVoyRate1;
								} else {
									hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty2));
									hFOpeningStock3Rate = FoPreviousPreVoyRate1;

									flagFo = true;

								}
							}
							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock
										- (FoPreviousVoyQty + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1 + FoPreviousPreVoyQty))
										&& (hFo_Opening_Stock
												- (FoPreviousVoyQty + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1 + FoPreviousPreVoyQty)) > 0) {
									hFOpeningStock4Qty = FoPreviousPreVoyQty;
									hFOpeningStock4Rate = FoPreviousPreVoyRate;
								} else {
									hFOpeningStock4Qty = (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty2 + FoPreviousPreVoyQty1));
									hFOpeningStock4Rate = FoPreviousPreVoyRate;

									flagFo = true;

								}
							}

						} else if (fuelType.concat("-2").equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty1))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty1)) > 0) {
									hFOpeningStock2Qty = FoPreviousPreVoyQty1;
									hFOpeningStock2Rate = FoPreviousPreVoyRate1;
								} else {
									hFOpeningStock2Qty = (hFo_Opening_Stock - (FoPreviousVoyQty));
									hFOpeningStock2Rate = FoPreviousPreVoyRate1;

									flagFo = true;
								}
							}
							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty1 + FoPreviousPreVoyQty))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty1 + FoPreviousPreVoyQty)) > 0) {
									hFOpeningStock3Qty = FoPreviousPreVoyQty;
									hFOpeningStock3Rate = FoPreviousPreVoyRate;
								} else {
									hFOpeningStock3Qty = (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty1));
									hFOpeningStock3Rate = FoPreviousPreVoyRate;

									flagFo = true;
								}
							}

						} else if (fuelType.concat("-1").equalsIgnoreCase(oldFOPreviousPreVoySlNo)) {

							if (!flagFo) {
								if (hFo_Opening_Stock > (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty))
										&& (hFo_Opening_Stock - (FoPreviousVoyQty + FoPreviousPreVoyQty)) > 0) {
									hFOpeningStock2Qty = FoPreviousPreVoyQty;
									hFOpeningStock2Rate = FoPreviousPreVoyRate;
								} else {
									hFOpeningStock2Qty = (hFo_Opening_Stock - (FoPreviousVoyQty));
									hFOpeningStock2Rate = FoPreviousPreVoyRate;
 

									flagFo = true;
								}
							}
						}

					}
					
					String completionDate="";
					List<Map<String, Object>> lvoyageCosting = VoyageCostingDAO.getStatementOfFactsValues(voyage);
					
					for (Map<String, Object> values : lvoyageCosting) {
				        completionDate = String.valueOf(values.get("completion_date"));
					}

					
					
					if(hFo_Opening_Stock > hFOpeningStock1Qty+hFOpeningStock2Qty+hFOpeningStock3Qty+hFOpeningStock4Qty){
						List<Map<String, Object>> foPrePreVal = null;
						if(!"".equalsIgnoreCase(fooldpreviousVoyageConsumption)){
							foPrePreVal = VoyageCostingDAO.getPreviousVoyFoValues(fooldpreviousVoyageConsumption,fuelType,bunkerType);
						}else{
							  foPrePreVal =  VoyageCostingDAO.getonHireFoValuesvoyNullWithRowNum(voyage,completionDate);
						}

					for (Map<String, Object> values : foPrePreVal) {

						if (fuelType.concat("-1").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

							FoPreviousPreVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
							FoPreviousPreVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

						} else if (fuelType.concat("-2").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

							FoPreviousPreVoyQty1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
							FoPreviousPreVoyRate1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

						} else if (fuelType.concat("-3").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

							FoPreviousPreVoyQty2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
							FoPreviousPreVoyRate2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

						} else if (fuelType.concat("-4").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

							FoPreviousPreVoyQty3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_QTY"))));
							FoPreviousPreVoyRate3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));

						}

						//oldFOPreviousPreVoySlNo = checkNullString(String.valueOf(values.get("BUNKER_TYPE")));
						FoPreviousPreVoyRate =Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FO_RATE"))));
						fooldOldpreviousVoyageConsumption = checkNullString(String.valueOf(values.get("voyage_id")));
					}
						
					}
					
					if(hFOpeningStock1Qty == 0){
						hFOpeningStock1Qty=hFo_Opening_Stock  -( hFOpeningStock1Qty + hFOpeningStock2Qty + hFOpeningStock3Qty+hFOpeningStock4Qty);
						hFOpeningStock1Rate=FoPreviousPreVoyRate;
					}else if (hFOpeningStock2Qty == 0){
						hFOpeningStock2Qty=hFo_Opening_Stock  -( hFOpeningStock1Qty + hFOpeningStock2Qty + hFOpeningStock3Qty+hFOpeningStock4Qty);
						hFOpeningStock2Rate=FoPreviousPreVoyRate;
					}else if(hFOpeningStock3Qty == 0){

						hFOpeningStock3Qty=hFo_Opening_Stock  -( hFOpeningStock1Qty + hFOpeningStock2Qty + hFOpeningStock3Qty+hFOpeningStock4Qty);
						hFOpeningStock3Rate=FoPreviousPreVoyRate;
					}else if(hFOpeningStock4Qty == 0){

						hFOpeningStock4Qty=hFo_Opening_Stock  -( hFOpeningStock1Qty + hFOpeningStock2Qty + hFOpeningStock3Qty+hFOpeningStock4Qty);
						hFOpeningStock4Rate=FoPreviousPreVoyRate;
					}
					
					hFopeningCost1 = hFOpeningStock1Qty * hFOpeningStock1Rate;
					hFopeningCost2 = hFOpeningStock2Qty * hFOpeningStock2Rate;
					hFopeningCost3 = hFOpeningStock3Qty * hFOpeningStock3Rate;
					hFopeningCost4 = hFOpeningStock4Qty * hFOpeningStock4Rate;
					

					hFoFinalOpeningStockRate = (hFopeningCost1 + hFopeningCost2 + hFopeningCost3 + hFopeningCost4) / hFo_Opening_Stock;
					if (Double.isNaN(hFoFinalOpeningStockRate)) {
						hFoFinalOpeningStockRate = 0.0;
					}

					System.out.println("hFopeningCost1 : " + hFOpeningStock1Qty + "/ hFOpeningStock1Rate " + hFOpeningStock1Rate);
					System.out.println("hFopeningCost2 : " + hFOpeningStock2Qty + "/ hFOpeningStock2Rate " + hFOpeningStock2Rate);
					System.out.println("hFopeningCost3 : " + hFOpeningStock3Qty + "/ hFOpeningStock3Rate " + hFOpeningStock3Rate);
					System.out.println("hFopeningCost4 : " + hFOpeningStock4Qty + "/ hFOpeningStock4Rate " + hFOpeningStock4Rate);
					checkFoOpInElse = "YES";

				}

			}

			

			System.out.println("hFopeningCost1 : " + hFOpeningStock1Qty + "/ hFOpeningStock1Rate " + hFOpeningStock1Rate);
			System.out.println("hFopeningCost2 : " + hFOpeningStock2Qty + "/ hFOpeningStock2Rate " + hFOpeningStock2Rate);
			System.out.println("hFopeningCost3 : " + hFOpeningStock3Qty + "/ hFOpeningStock3Rate " + hFOpeningStock3Rate);
			System.out.println("hFopeningCost4 : " + hFOpeningStock4Qty + "/ hFOpeningStock4Rate " + hFOpeningStock4Rate);
			
			hFopeningCost1 = hFOpeningStock1Qty * hFOpeningStock1Rate;
			hFopeningCost2 = hFOpeningStock2Qty * hFOpeningStock2Rate;
			hFopeningCost3 = hFOpeningStock3Qty * hFOpeningStock3Rate;
			hFopeningCost4 = hFOpeningStock4Qty * hFOpeningStock4Rate;
			

			hFoFinalOpeningStockRate = (hFopeningCost1 + hFopeningCost2 + hFopeningCost3 + hFopeningCost4) / hFo_Opening_Stock;
			if (Double.isNaN(hFoFinalOpeningStockRate)) {
				hFoFinalOpeningStockRate = 0.0;
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return hFoFinalOpeningStockRate;
	}
	
	double hGoPreviousVoyQty = 0.0, hGoPreviousVoyRate = 0.0, GoPreviousVoyQty = 0.0, GoPreviousVoyRate = 0.0, GoPreviousVoyQty1 = 0.0,
			GoPreviousVoyRate1 = 0.0, GoPreviousVoyQty2 = 0.0, GoPreviousVoyRate2 = 0.0, GoPreviousVoyQty3 = 0.0, GoPreviousVoyRate3 = 0.0,
			GoPreviousPreVoyQty = 0.0, GoPreviousPreVoyRate = 0.0, GoPreviousPreVoyQty1 = 0.0, GoPreviousPreVoyRate1 = 0.0,
			GoPreviousPreVoyQty2 = 0.0, GoPreviousPreVoyRate2 = 0.0, GoPreviousPreVoyQty3 = 0.0, GoPreviousPreVoyRate3 = 0.0,
			hGoFinalOpeningStockRate = 0.0, hGOpeningStock1Qty = 0.0, hGOpeningStock1Rate = 0.0, hGOpeningStock2Qty = 0.0, hGOpeningStock2Rate = 0.0,
			hGOpeningStock3Qty = 0.0, hGOpeningStock3Rate = 0.0, hGOpeningStock4Qty = 0.0, hGOpeningStock4Rate = 0.0, hGopeningCost1 = 0.0,
			hGopeningCost2 = 0.0, hGopeningCost3 = 0.0, hGopeningCost4 = 0.0,hGo_Opening_Stock =0;

	String oldGOPreVoySlNo = "", gooldVoyageConsumption = "", oldGOPreviousPreVoySlNo = "", checkGoOpLessThanPreVoyQty = "", checkGoOpInElse = "",
			gooldpreviousVoyageConsumption = "",gooldOldpreviousVoyageConsumption="";
	
	@Override
	public double calcGoOPeningStock(String voyage, String prevoyage, boolean checkOnHire, double hGo_Opening_Stock,String fuelType,String bunkerType,String completionDate) throws Exception {

		hGoPreviousVoyQty = 0.0;
		hGoPreviousVoyRate = 0.0;
		GoPreviousVoyQty = 0.0;
		GoPreviousVoyRate = 0.0;
		GoPreviousVoyQty1 = 0.0;
		GoPreviousVoyRate1 = 0.0;
		GoPreviousVoyQty2 = 0.0;
		GoPreviousVoyRate2 = 0.0;
		GoPreviousVoyQty3 = 0.0;
		GoPreviousVoyRate3 = 0.0;
		GoPreviousPreVoyQty = 0.0;
		GoPreviousPreVoyRate = 0.0;
		GoPreviousPreVoyQty1 = 0.0;
		GoPreviousPreVoyRate1 = 0.0;
		GoPreviousPreVoyQty2 = 0.0;
		GoPreviousPreVoyRate2 = 0.0;
		GoPreviousPreVoyQty3 = 0.0;
		GoPreviousPreVoyRate3 = 0.0;
		hGoFinalOpeningStockRate = 0.0;
		hGOpeningStock1Qty = 0.0;
		hGOpeningStock1Rate = 0.0;
		hGOpeningStock2Qty = 0.0;
		hGOpeningStock2Rate = 0.0;
		hGOpeningStock3Qty = 0.0;
		hGOpeningStock3Rate = 0.0;
		hGOpeningStock4Qty = 0.0;
		hGOpeningStock4Rate = 0.0;
		hGopeningCost1 = 0.0;
		hGopeningCost2 = 0.0;
		hGopeningCost3 = 0.0;
		hGopeningCost4 = 0.0;

		oldGOPreVoySlNo = "";
		gooldVoyageConsumption = "";
		oldGOPreviousPreVoySlNo = "";
		checkGoOpLessThanPreVoyQty = "";
		checkGoOpInElse = "";
		gooldpreviousVoyageConsumption = "";

		try {

			if ("".equalsIgnoreCase(checkNullString(prevoyage)) || checkOnHire == true) {

				//List<Map<String, Object>> foPreviousVoyVal = VoyageCostingDAO.getonHireGoValuesvoyNull(voyage);
				List<Map<String, Object>> foPreviousVoyVal = VoyageCostingDAO.getOnHireGoValues(voyage,bunkerType);

				for (Map<String, Object> values : foPreviousVoyVal) {
					GoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_DO_QTY"))));
					GoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_DO"))));

					hGoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_DO_QTY"))));
					hGoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_DO"))));

					oldGOPreVoySlNo = fuelType.concat("-1");
				}

			}  else {

				List<Map<String, Object>> goPreviousVoyVal = VoyageCostingDAO.getPreviousVoyGoValues(voyage,fuelType,bunkerType);

				for (Map<String, Object> values : goPreviousVoyVal) {

					if (fuelType.concat("-1").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

						hGoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						hGoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					} else if (fuelType.concat("-2").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousVoyQty1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousVoyRate1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

						hGoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						hGoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					} else if (fuelType.concat("-3").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousVoyQty2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousVoyRate2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

						hGoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						hGoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					} else if (fuelType.concat("-4").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousVoyQty3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousVoyRate3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

						hGoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						hGoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));
					}

					oldGOPreVoySlNo = checkNullString(String.valueOf(values.get("BUNKER_TYPE")));
					gooldVoyageConsumption = checkNullString(String.valueOf(values.get("voyage_id")));
				}

				// List<Map<String, Object>> foPrePreVal =
				// VoyageCostingDAO.getPreviousPreFoValues(voyage);
				List<Map<String, Object>> goPrePreVal = VoyageCostingDAO.getPreviousVoyGoValues(gooldVoyageConsumption,fuelType,bunkerType);

				for (Map<String, Object> values : goPrePreVal) {

					if (fuelType.concat("-1").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousPreVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousPreVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					} else if (fuelType.concat("-2").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousPreVoyQty1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousPreVoyRate1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					} else if (fuelType.concat("-3").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousPreVoyQty2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousPreVoyRate2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					} else if (fuelType.concat("-4").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousPreVoyQty3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousPreVoyRate3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					}

					oldGOPreviousPreVoySlNo = checkNullString(String.valueOf(values.get("BUNKER_TYPE")));
					gooldpreviousVoyageConsumption = checkNullString(String.valueOf(values.get("voyage_id")));
				}
			}
			boolean flagGo = false;
			// for Final OPSTock rate
			/*
			 * if (hGo_Opening_Stock < hGoPreviousVoyQty) {
			 * 
			 * hGoFinalOpeningStockRate = hGoPreviousVoyRate;
			 * checkGoOpLessThanPreVoyQty = "YES"; }
			 */
			if (hGo_Opening_Stock < hGoPreviousVoyQty) {

				hGoFinalOpeningStockRate = hGoPreviousVoyRate;
				
				if(hGo_Opening_Stock <=hGoPreviousVoyQty ){
					hGOpeningStock1Qty = hGo_Opening_Stock;
				}else{
					hGOpeningStock1Qty =  GoPreviousVoyQty;
				}
				
				hGOpeningStock1Rate = hGoPreviousVoyRate;
				checkGoOpLessThanPreVoyQty = "YES";

				if (fuelType.concat("-4").equalsIgnoreCase(oldFOPreVoySlNo)) {
					hGoFinalOpeningStockRate = GoPreviousVoyRate2;
				}
				if (fuelType.concat("-3").equalsIgnoreCase(oldFOPreVoySlNo)) {
					hGoFinalOpeningStockRate = GoPreviousVoyRate1;
				}
				if (fuelType.concat("-2").equalsIgnoreCase(oldFOPreVoySlNo)) {
					hGoFinalOpeningStockRate = GoPreviousVoyRate;
				}

				if ("".equalsIgnoreCase(checkNullString(prevoyage)) || checkOnHire == true) {
					hGo_Opening_Stock = GoPreviousVoyQty;
					hGoFinalOpeningStockRate = hGoPreviousVoyRate;
					hGOpeningStock1Qty = GoPreviousVoyQty;
					hGOpeningStock1Rate = hGoPreviousVoyRate;

					hGopeningCost1 = hGOpeningStock1Qty * hGOpeningStock1Rate;
					hGopeningCost2 = hGOpeningStock2Qty * hGOpeningStock2Rate;
					hGopeningCost3 = hGOpeningStock3Qty * hGOpeningStock3Rate;
					hGopeningCost4 = hGOpeningStock4Qty * hGOpeningStock4Rate;

					hGoFinalOpeningStockRate = (hGopeningCost1 + hGopeningCost2 + hGopeningCost3 + hGopeningCost4) / hGo_Opening_Stock;
					if (Double.isNaN(hGoFinalOpeningStockRate)) {
						hGoFinalOpeningStockRate = 0.0;
					}

					System.out.println("hGopeningCost1 : " + hGOpeningStock1Qty + "/ hGOpeningStock1Rate " + hGOpeningStock1Rate);
					System.out.println("hGopeningCost2 : " + hGOpeningStock2Qty + "/ hGOpeningStock2Rate " + hGOpeningStock2Rate);
					System.out.println("hGopeningCost3 : " + hGOpeningStock3Qty + "/ hGOpeningStock3Rate " + hGOpeningStock3Rate);
					System.out.println("hGopeningCost4 : " + hGOpeningStock4Qty + "/ hGOpeningStock4Rate " + hGOpeningStock4Rate);
					checkGoOpInElse = "YES";
				}
			}else if ("".equalsIgnoreCase(checkNullString(oldGOPreVoySlNo))){
				
				 List<Map<String, Object>> goPreviousVoyVal = VoyageCostingDAO.getOnHireGoValuesLatest(voyage);
				//List<Map<String, Object>> goPreviousVoyVal = VoyageCostingDAO.getOnHireGoValues(voyage);
				for (Map<String, Object> values : goPreviousVoyVal) {
						
					GoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_DO_QTY"))));
					GoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_DO"))));

					hGoPreviousVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("ONHIRE_DO_QTY"))));
					hGoPreviousVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("FROM_DO"))));

					oldGOPreVoySlNo = fuelType.concat("-1");
				}
				
				
				hGo_Opening_Stock = GoPreviousVoyQty;
				hGoFinalOpeningStockRate = hGoPreviousVoyRate;
				hGOpeningStock1Qty = GoPreviousVoyQty;
				hGOpeningStock1Rate = hGoPreviousVoyRate;

				hGopeningCost1 = hGOpeningStock1Qty * hGOpeningStock1Rate;
				hGopeningCost2 = hGOpeningStock2Qty * hGOpeningStock2Rate;
				hGopeningCost3 = hGOpeningStock3Qty * hGOpeningStock3Rate;
				hGopeningCost4 = hGOpeningStock4Qty * hGOpeningStock4Rate;

				hGoFinalOpeningStockRate = (hGopeningCost1 + hGopeningCost2 + hGopeningCost3 + hGopeningCost4) / hGo_Opening_Stock;
				if (Double.isNaN(hGoFinalOpeningStockRate)) {
					hGoFinalOpeningStockRate = 0.0;
				}

				System.out.println("hGopeningCost1 : " + hGOpeningStock1Qty + "/ hGOpeningStock1Rate " + hGOpeningStock1Rate);
				System.out.println("hGopeningCost2 : " + hGOpeningStock2Qty + "/ hGOpeningStock2Rate " + hGOpeningStock2Rate);
				System.out.println("hGopeningCost3 : " + hGOpeningStock3Qty + "/ hGOpeningStock3Rate " + hGOpeningStock3Rate);
				System.out.println("hGopeningCost4 : " + hGOpeningStock4Qty + "/ hGOpeningStock4Rate " + hGOpeningStock4Rate);
				checkGoOpInElse = "YES";
				
			}

			else {

				if ("".equalsIgnoreCase(checkNullString(prevoyage)) || checkOnHire == true) {
					hGo_Opening_Stock = GoPreviousVoyQty;
					hGoFinalOpeningStockRate = hGoPreviousVoyRate;
					hGOpeningStock1Qty = GoPreviousVoyQty;
					hGOpeningStock1Rate = hGoPreviousVoyRate;

					hGopeningCost1 = hGOpeningStock1Qty * hGOpeningStock1Rate;
					hGopeningCost2 = hGOpeningStock2Qty * hGOpeningStock2Rate;
					hGopeningCost3 = hGOpeningStock3Qty * hGOpeningStock3Rate;
					hGopeningCost4 = hGOpeningStock4Qty * hGOpeningStock4Rate;

					hGoFinalOpeningStockRate = (hGopeningCost1 + hGopeningCost2 + hGopeningCost3 + hGopeningCost4) / hGo_Opening_Stock;
					if (Double.isNaN(hGoFinalOpeningStockRate)) {
						hGoFinalOpeningStockRate = 0.0;
					}

					System.out.println("hGopeningCost1 : " + hGOpeningStock1Qty + "/ hGOpeningStock1Rate " + hGOpeningStock1Rate);
					System.out.println("hGopeningCost2 : " + hGOpeningStock2Qty + "/ hGOpeningStock2Rate " + hGOpeningStock2Rate);
					System.out.println("hGopeningCost3 : " + hGOpeningStock3Qty + "/ hGOpeningStock3Rate " + hGOpeningStock3Rate);
					System.out.println("hGopeningCost4 : " + hGOpeningStock4Qty + "/ hGOpeningStock4Rate " + hGOpeningStock4Rate);
					checkGoOpInElse = "YES";
				} else {

					if (fuelType.concat("-4").equalsIgnoreCase(oldGOPreVoySlNo)) {

						hGOpeningStock1Qty = GoPreviousVoyQty3;
						hGOpeningStock1Rate = GoPreviousVoyRate3;

						if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty3 + GoPreviousVoyQty2))
								&& (hGo_Opening_Stock - (GoPreviousVoyQty3 + GoPreviousVoyQty2)) > 0) {
							hGOpeningStock2Qty = GoPreviousVoyQty2;
							hGOpeningStock2Rate = GoPreviousVoyRate2;
						} else {
							hGOpeningStock2Qty = hGo_Opening_Stock - GoPreviousVoyQty3;
							hGOpeningStock2Rate = GoPreviousVoyRate2;

							flagGo = true;
						}

					

					if (!flagGo) {
						if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty3 + GoPreviousVoyQty2 + GoPreviousVoyQty1))
								&& (hGo_Opening_Stock - (GoPreviousVoyQty3 + GoPreviousVoyQty2 + GoPreviousVoyQty1)) > 0) {
							hGOpeningStock3Qty = GoPreviousVoyQty1;
							hGOpeningStock3Rate = GoPreviousVoyRate1;
						} else {
							hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty3 + GoPreviousVoyQty2));
							hGOpeningStock3Rate = GoPreviousVoyRate1;

							flagGo = true;
						}
					}

					if (!flagGo) {
						if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty3 + GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty))
								&& (hGo_Opening_Stock - (GoPreviousVoyQty3 + GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty)) > 0) {
							hGOpeningStock4Qty = GoPreviousVoyQty;
							hGOpeningStock4Rate = GoPreviousVoyRate;
						} else {
							hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty3 + GoPreviousVoyQty2 + GoPreviousVoyQty1));
							hGOpeningStock4Rate = GoPreviousVoyRate;

							flagGo = true;
						}
					}

				}
					else if (fuelType.concat("-3").equalsIgnoreCase(oldGOPreVoySlNo)) {

					hGOpeningStock1Qty = GoPreviousVoyQty2;
					hGOpeningStock1Rate = GoPreviousVoyRate2;

					if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1))
							&& (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1)) > 0) {
						hGOpeningStock2Qty = GoPreviousVoyQty1;
						hGOpeningStock2Rate = GoPreviousVoyRate1;
					} else {
						hGOpeningStock2Qty = hGo_Opening_Stock - GoPreviousVoyQty2;
						hGOpeningStock2Rate = GoPreviousVoyRate1;

						flagGo = true;
					}

					if (!flagGo) {
						if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty))
								&& (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty)) > 0) {
							hGOpeningStock3Qty = GoPreviousVoyQty;
							hGOpeningStock3Rate = GoPreviousVoyRate;
						} else {
							hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1));
							hGOpeningStock3Rate = GoPreviousVoyRate;

							flagGo = true;
						}
					}

					if (fuelType.concat("-4").equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {
						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty3))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty3)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty3;
								hGOpeningStock4Rate = GoPreviousPreVoyRate3;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty));
								hGOpeningStock4Rate = GoPreviousPreVoyRate3;

								flagGo = true;
							}
						}
					} else if (fuelType.concat("-3").equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {
						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty2))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty2)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty2;
								hGOpeningStock4Rate = GoPreviousPreVoyRate2;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty));
								hGOpeningStock4Rate = GoPreviousPreVoyRate2;

								flagGo = true;
							}
						}

					} else if (fuelType.concat("-2").equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {
						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty1))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty1)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty1;
								hGOpeningStock4Rate = GoPreviousPreVoyRate1;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty));
								hGOpeningStock4Rate = GoPreviousPreVoyRate1;

								flagGo = true;
							}
						}

					} else if (fuelType.concat("-1").equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {
						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty;
								hGOpeningStock4Rate = GoPreviousPreVoyRate;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty2 + GoPreviousVoyQty1 + GoPreviousVoyQty));
								hGOpeningStock4Rate = GoPreviousPreVoyRate;

								flagGo = true;
							}
						}
					}

				} else if (fuelType.concat("-2").equalsIgnoreCase(oldGOPreVoySlNo)) {

					hGOpeningStock1Qty = GoPreviousVoyQty1;
					hGOpeningStock1Rate = GoPreviousVoyRate1;

					if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousVoyQty1))
							&& (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousVoyQty1)) > 0) {
						hGOpeningStock2Qty = GoPreviousVoyQty;
						hGOpeningStock2Rate = GoPreviousVoyRate;
					} else {
						hGOpeningStock2Qty = hGo_Opening_Stock - GoPreviousVoyQty1;
						hGOpeningStock2Rate = GoPreviousVoyRate;

						flagGo = true;

					}

					if (fuelType.concat("-4").equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty3))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty3)) > 0) {
								hGOpeningStock3Qty = GoPreviousPreVoyQty3;
								hGOpeningStock3Rate = GoPreviousPreVoyRate3;
							} else {
								hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty));
								hGOpeningStock3Rate = GoPreviousPreVoyRate3;

								flagGo = true;
							}
						}

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty3 + GoPreviousPreVoyQty2))
									&& (hGo_Opening_Stock
											- (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty3 + GoPreviousPreVoyQty2)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty2;
								hGOpeningStock4Rate = GoPreviousPreVoyRate2;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty3));
								hGOpeningStock4Rate = GoPreviousPreVoyRate2;

								flagGo = true;
							}
						}

					} else if (fuelType.concat("-3").equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty2))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty2)) > 0) {
								hGOpeningStock3Qty = GoPreviousPreVoyQty2;
								hGOpeningStock3Rate = GoPreviousPreVoyRate2;
							} else {
								hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty));
								hGOpeningStock3Rate = GoPreviousPreVoyRate2;

								flagGo = true;
							}
						}

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1))
									&& (hGo_Opening_Stock
											- (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty1;
								hGOpeningStock4Rate = GoPreviousPreVoyRate1;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty2));
								hGOpeningStock4Rate = GoPreviousPreVoyRate1;

								flagGo = true;
							}
						}
					} else if (fuelType.concat("-2").equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty1))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty1)) > 0) {
								hGOpeningStock3Qty = GoPreviousPreVoyQty1;
								hGOpeningStock3Rate = GoPreviousPreVoyRate1;
							} else {
								hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty));
								hGOpeningStock3Rate = GoPreviousPreVoyRate1;

								flagGo = true;
							}
						}

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty1 + GoPreviousPreVoyQty))
									&& (hGo_Opening_Stock
											- (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty1 + GoPreviousPreVoyQty)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty;
								hGOpeningStock4Rate = GoPreviousPreVoyRate;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty1));
								hGOpeningStock4Rate = GoPreviousPreVoyRate;

								flagGo = true;
							}
						}
					} else if (fuelType.concat("-1").equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty)) > 0) {
								hGOpeningStock3Qty = GoPreviousPreVoyQty;
								hGOpeningStock3Rate = GoPreviousPreVoyRate;
							} else {
								hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty));
								hGOpeningStock3Rate = GoPreviousPreVoyRate;

								flagGo = true;
							}
						}

					}

				} else if (fuelType.concat("-1").equalsIgnoreCase(oldGOPreVoySlNo)) {

					hGOpeningStock1Qty = GoPreviousVoyQty;
					hGOpeningStock1Rate = GoPreviousVoyRate;

					if (fuelType.concat("-4").equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {
						if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty3))
								&& (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty3)) > 0) {

							hGOpeningStock2Qty = GoPreviousPreVoyQty3;
							hGOpeningStock2Rate = GoPreviousPreVoyRate3;
						} else {
							hGOpeningStock2Qty = (hGo_Opening_Stock - GoPreviousVoyQty);
							hGOpeningStock2Rate = GoPreviousPreVoyRate3;

							flagGo = true;
						}

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty3 + GoPreviousPreVoyQty2))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty3 + GoPreviousPreVoyQty2)) > 0) {
								hGOpeningStock3Qty = GoPreviousPreVoyQty2;
								hGOpeningStock3Rate = GoPreviousPreVoyRate2;
							} else {
								hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty1 + GoPreviousVoyQty + GoPreviousPreVoyQty3));
								hGOpeningStock3Rate = GoPreviousPreVoyRate2;

								flagGo = true;
							}
						}

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty + GoPreviousPreVoyQty3 + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1))
									&& (hGo_Opening_Stock
											- (GoPreviousVoyQty + GoPreviousPreVoyQty3 + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty1;
								hGOpeningStock4Rate = GoPreviousPreVoyRate1;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty3 + GoPreviousPreVoyQty2));
								hGOpeningStock4Rate = GoPreviousPreVoyRate1;

								flagGo = true;
							}
						}

					} else if (fuelType.concat("-3").equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {
						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty2))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty2)) > 0) {
								hGOpeningStock2Qty = GoPreviousPreVoyQty2;
								hGOpeningStock2Rate = GoPreviousPreVoyRate2;
							} else {
								hGOpeningStock2Qty = (hGo_Opening_Stock - (GoPreviousVoyQty));
								hGOpeningStock2Rate = GoPreviousPreVoyRate2;

								flagGo = true;

							}
						}

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1)) > 0) {
								hGOpeningStock3Qty = GoPreviousPreVoyQty1;
								hGOpeningStock3Rate = GoPreviousPreVoyRate1;
							} else {
								hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty2));
								hGOpeningStock3Rate = GoPreviousPreVoyRate1;

								flagGo = true;

							}
						}
						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock
									- (GoPreviousVoyQty + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1 + GoPreviousPreVoyQty))
									&& (hGo_Opening_Stock
											- (GoPreviousVoyQty + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1 + GoPreviousPreVoyQty)) > 0) {
								hGOpeningStock4Qty = GoPreviousPreVoyQty;
								hGOpeningStock4Rate = GoPreviousPreVoyRate;
							} else {
								hGOpeningStock4Qty = (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty2 + GoPreviousPreVoyQty1));
								hGOpeningStock4Rate = GoPreviousPreVoyRate;

								flagGo = true;

							}
						}

					} else if (fuelType.concat("-2").equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty1))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty1)) > 0) {
								hGOpeningStock2Qty = GoPreviousPreVoyQty1;
								hGOpeningStock2Rate = GoPreviousPreVoyRate1;
							} else {
								hGOpeningStock2Qty = (hGo_Opening_Stock - (GoPreviousVoyQty));
								hGOpeningStock2Rate = GoPreviousPreVoyRate1;

								flagGo = true;
							}
						}
						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty1 + GoPreviousPreVoyQty))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty1 + GoPreviousPreVoyQty)) > 0) {
								hGOpeningStock3Qty = GoPreviousPreVoyQty;
								hGOpeningStock3Rate = GoPreviousPreVoyRate;
							} else {
								hGOpeningStock3Qty = (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty));
								hGOpeningStock3Rate = GoPreviousPreVoyRate;

								flagGo = true;
							}
						}

					} else if (fuelType.concat("-1").equalsIgnoreCase(oldGOPreviousPreVoySlNo)) {

						if (!flagGo) {
							if (hGo_Opening_Stock > (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty))
									&& (hGo_Opening_Stock - (GoPreviousVoyQty + GoPreviousPreVoyQty)) > 0) {
								hGOpeningStock2Qty = GoPreviousPreVoyQty;
								hGOpeningStock2Rate = GoPreviousPreVoyRate;
							} else {
								hGOpeningStock2Qty = (hGo_Opening_Stock - (GoPreviousVoyQty));
								hGOpeningStock2Rate = GoPreviousPreVoyRate;

								flagGo = true;
							}
						}
					}

				}
				
				}
				
	//new code for get previous consumption for GO
				
				if(hGo_Opening_Stock > hGOpeningStock1Qty+hGOpeningStock2Qty+hGOpeningStock3Qty+hGOpeningStock4Qty){
					List<Map<String, Object>> goPrePreVal = null;
					if(!"".equalsIgnoreCase(gooldpreviousVoyageConsumption)){
						goPrePreVal = VoyageCostingDAO.getPreviousVoyGoValues(gooldpreviousVoyageConsumption,fuelType,bunkerType);
					}else{
						  goPrePreVal =  VoyageCostingDAO.getonHireGoValuesvoyNullWithRowNum(voyage,completionDate,fuelType,bunkerType);
					}

				for (Map<String, Object> values : goPrePreVal) {

					if (fuelType.concat("-1").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousPreVoyQty = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousPreVoyRate = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					} else if (fuelType.concat("-2").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousPreVoyQty1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousPreVoyRate1 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					} else if (fuelType.concat("-3").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousPreVoyQty2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousPreVoyRate2 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					} else if (fuelType.concat("-4").equalsIgnoreCase(String.valueOf(values.get("BUNKER_TYPE")))) {

						GoPreviousPreVoyQty3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_QTY"))));
						GoPreviousPreVoyRate3 = Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));

					}

					//oldGOPreviousPreVoySlNo = checkNullString(String.valueOf(values.get("BUNKER_TYPE")));
					GoPreviousPreVoyRate =Double.parseDouble(checkNullBoolean(String.valueOf(values.get("DO_RATE"))));
					gooldOldpreviousVoyageConsumption = checkNullString(String.valueOf(values.get("voyage_id")));
				}
					
				}
				
				if(hGOpeningStock1Qty == 0){
					hGOpeningStock1Qty=hGo_Opening_Stock  -( hGOpeningStock1Qty + hGOpeningStock2Qty + hGOpeningStock3Qty+hGOpeningStock4Qty);
					if(hGOpeningStock1Qty > 0)
						hGOpeningStock1Rate=GoPreviousPreVoyRate;
					else
						hGOpeningStock1Rate =0;
						
				}else if (hGOpeningStock2Qty == 0){
					hGOpeningStock2Qty=hGo_Opening_Stock  -( hGOpeningStock1Qty + hGOpeningStock2Qty + hGOpeningStock3Qty+hGOpeningStock4Qty);
					if(hGOpeningStock2Qty > 0)
						hGOpeningStock2Rate=GoPreviousPreVoyRate;
					else
						hGOpeningStock2Rate =0;
						
				}else if(hGOpeningStock3Qty == 0){

					hGOpeningStock3Qty=hGo_Opening_Stock  -( hGOpeningStock1Qty + hGOpeningStock2Qty + hGOpeningStock3Qty+hGOpeningStock4Qty);
					if(hGOpeningStock3Qty > 0)
						hGOpeningStock3Rate=GoPreviousPreVoyRate;
					else
						hGOpeningStock3Rate =0;
				}else if(hGOpeningStock4Qty == 0){

					hGOpeningStock4Qty=hGo_Opening_Stock  -( hGOpeningStock1Qty + hGOpeningStock2Qty + hGOpeningStock3Qty+hGOpeningStock4Qty);
					if(hGOpeningStock4Qty > 0)
						hGOpeningStock4Rate=GoPreviousPreVoyRate;
					else
						hGOpeningStock4Rate=0;
				}
				
				//end new code for get previous consumption
		 
				hGopeningCost1 = hGOpeningStock1Qty * hGOpeningStock1Rate;
				hGopeningCost2 = hGOpeningStock2Qty * hGOpeningStock2Rate;
				hGopeningCost3 = hGOpeningStock3Qty * hGOpeningStock3Rate;
				hGopeningCost4 = hGOpeningStock4Qty * hGOpeningStock4Rate;

				hGoFinalOpeningStockRate = (hGopeningCost1 + hGopeningCost2 + hGopeningCost3 + hGopeningCost4) / hGo_Opening_Stock;

				if (Double.isNaN(hGoFinalOpeningStockRate)) {
					hGoFinalOpeningStockRate = 0.0;
				}

				System.out.println("hGopeningCost1 : " + hGOpeningStock1Qty + "/ hGOpeningStock1Rate " + hGOpeningStock1Rate);
				System.out.println("hGopeningCost2 : " + hGOpeningStock2Qty + "/ hGOpeningStock2Rate " + hGOpeningStock2Rate);
				System.out.println("hGopeningCost3 : " + hGOpeningStock3Qty + "/ hGOpeningStock3Rate " + hGOpeningStock3Rate);
				System.out.println("hGopeningCost4 : " + hGOpeningStock4Qty + "/ hGOpeningStock4Rate " + hGOpeningStock4Rate);
				checkGoOpInElse = "YES";

			}
			
			
			System.out.println("hGopeningCost1 : " + hGOpeningStock1Qty + "/ hGOpeningStock1Rate " + hGOpeningStock1Rate);
			System.out.println("hGopeningCost2 : " + hGOpeningStock2Qty + "/ hGOpeningStock2Rate " + hGOpeningStock2Rate);
			System.out.println("hGopeningCost3 : " + hGOpeningStock3Qty + "/ hGOpeningStock3Rate " + hGOpeningStock3Rate);
			System.out.println("hGopeningCost4 : " + hGOpeningStock4Qty + "/ hGOpeningStock4Rate " + hGOpeningStock4Rate);
			

			hGopeningCost1 = hGOpeningStock1Qty * hGOpeningStock1Rate;
			hGopeningCost2 = hGOpeningStock2Qty * hGOpeningStock2Rate;
			hGopeningCost3 = hGOpeningStock3Qty * hGOpeningStock3Rate;
			hGopeningCost4 = hGOpeningStock4Qty * hGOpeningStock4Rate;

			hGoFinalOpeningStockRate = (hGopeningCost1 + hGopeningCost2 + hGopeningCost3 + hGopeningCost4) / hGo_Opening_Stock;
			if (Double.isNaN(hGoFinalOpeningStockRate)) {
				hGoFinalOpeningStockRate = 0.0;
			}
			
			if(prevoyage.equalsIgnoreCase("PRFCT-0016") && bunkerType.equalsIgnoreCase("BT002")){
				
				hGoFinalOpeningStockRate=510.5867099;
				
			}
			
		} catch (Exception e)

		{
			e.printStackTrace();
		}
		
		return hGoFinalOpeningStockRate;
	}
	
	public String checkNullBoolean(String value) {
		try {
			value = value == null || value.equals("null")  || value.isEmpty() ? "0" : value;
		} catch (Exception e) {

			return value;
		}

		return value;
	}

	public String checkNullString(String value) {
		try {
			value = value == null || value.equals("null") ? "" : value;
		} catch (Exception e) {

			return value;
		}

		return value;
	}
	
	@Override
	public List getCompanyList(String agentCode) {
		return objAgencyTariffDAO.getCompanyList(agentCode);
	}
	
	@Override
	public List getPortList(String agentCode) {
		return objAgencyTariffDAO.getPortList(agentCode);
	}
	
	@Override
	public List getSectorList(String companyCode) {
		return objAgencyTariffDAO.getSectorList(companyCode);
	}

//	@Override
//	public void insertFiles(String agencyTariffId, String filename, String path) {
//		objAgencyTariffDAO.insertFiles(agencyTariffId,filename,path);
//		
//	}
//
//	@Override
//	public boolean deleteFile(AgencyTariffBean objAgencyTariffBean) {
//		return objAgencyTariffDAO.deleteFile(objAgencyTariffBean);
//	}
	
	@Override
	public List<AgencyTariffBean> getAgencyRefreshData() {
		return objAgencyTariffDAO.getAgencyRefreshData();
	}
	
	@Override
	public List<AgencyTariffBean> getAgencyTPRefreshData() {
		return objAgencyTariffDAO.getAgencyTPRefreshData();
	}
}
