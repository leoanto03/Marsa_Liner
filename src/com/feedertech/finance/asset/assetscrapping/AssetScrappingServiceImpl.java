package com.feedertech.finance.asset.assetscrapping;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Service
public class AssetScrappingServiceImpl implements AssetScrappingService {

	@Autowired
	AssetScrappingDAO objAssetScrappingDAO;

}
