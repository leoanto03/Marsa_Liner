package com.feedertech.operations.report.bunkerperconsump;

/*import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTable;
 import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTableColumn;
 import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTableColumns;
 import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTableStyleInfo;*/
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BunkerPerVsConsumServiceImpl implements BunkerPerVsConsumService {

	//private final static Logger LOGGER = LoggerFactory.getLogger(BunkerPerVsConsumServiceImpl.class);

	@Autowired
	BunkerPerVsConsumDAO objBunkerPerVsConsumBeanDAO;

	@Override
	public BunkerPerVsConsumResultBean getvessel() {

		return objBunkerPerVsConsumBeanDAO.getvessel();
	}

	@Override
	public List<BunkerPerVsConsumBean> getBunkerConsumption(String month, String year, String vessel, String voyage,String fuelType) {

		return objBunkerPerVsConsumBeanDAO.getBunkerConsumption(month, year, vessel, voyage,  fuelType);
	}

}