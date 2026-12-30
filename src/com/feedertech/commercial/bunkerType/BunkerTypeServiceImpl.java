package com.feedertech.commercial.bunkerType;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class BunkerTypeServiceImpl implements BunkerTypeService {

	@Autowired
	BunkerTypeDAO bunkerdao;

	@Override
	public List<BunkerTypeBean> getBunkerList() throws CustomException {

		return bunkerdao.getBunkerList();
	}

	@Override
	public boolean addBunkerType(BunkerTypeBean objBunkerbean) throws CustomException {

		return bunkerdao.addBunkerType(objBunkerbean);
	}

	@Override
	public boolean updateBunkerType(BunkerTypeBean objBunkerbean) throws CustomException {

		return bunkerdao.updateBunkerType(objBunkerbean);
	}

	@Override
	public boolean deleteBunker(String bunker_id) throws CustomException {

		return bunkerdao.deleteBunker(bunker_id);
	}

	@Override
	public boolean checkBunker(BunkerTypeBean bunker_type) throws CustomException {
		return bunkerdao.checkBunker(bunker_type);
	}

	@Override
	public boolean checkBunkerup(BunkerTypeBean bunker_type) throws CustomException {

		return bunkerdao.checkBunkerup(bunker_type);
	}

	@Override
	public boolean deleteBunkerall(String[] bunkerId) throws CustomException {
		return bunkerdao.deleteBunkerall(bunkerId);
	}
}
