package com.feedertech.report.finance.recievableondate;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.model.Mlo;
import com.feedertech.common.util.CustomException;
import com.feedertech.operations.loading.mloslotmapping.LoadingResultBean;
import com.feedertech.operations.loading.mloslotmapping.MloSlotMappingService;

@RestController
@RequestMapping("report/recievableondate")
public class RecievableOnDateController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(RecievableOnDateController.class);

	@Autowired
	private MloSlotMappingService mloSlotMappingService;

	@Autowired
	private RecievableOnDateService receivableOnDataService;

	@RequestMapping(value = "/getMloList")
	public LoadingResultBean getMloList() throws Exception {
		try {
			List<Mlo> mloList = mloSlotMappingService.getMloShortNameList();
			List<Mlo> slotList = receivableOnDataService.getSlotList();
			LoadingResultBean loadingResultBean = new LoadingResultBean();
			loadingResultBean.setMloList(mloList);
			loadingResultBean.setSlotList(slotList);
			return loadingResultBean;
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

	}

	@RequestMapping(value = "/getViewReport")
	public List<String> getReceivableReport(@RequestParam("slotId") String slotId, @RequestParam("mlo") String mlo, @RequestParam("year") String year) throws Exception {
		List<String> reportList = new ArrayList<String>();
		try {
			reportList = receivableOnDataService.getReceivableReport(slotId, mlo, year);
		} catch (Exception e) {

		}
		return reportList;
	}
}
