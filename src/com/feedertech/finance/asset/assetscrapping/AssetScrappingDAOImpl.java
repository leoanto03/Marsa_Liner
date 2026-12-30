package com.feedertech.finance.asset.assetscrapping;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class AssetScrappingDAOImpl implements AssetScrappingDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(AssetScrappingDAOImpl.class);
	@Autowired
	DataSource dataSource;

	private String checkNullValue(String value) {
		String data = "";
		try {
			if (value != null && !value.trim().equals("null")) {
				data = value;
			}
		} catch (Exception e) {
			return data;
		}
		return data;
	}

}
