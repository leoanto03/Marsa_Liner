package com.feedertech.commercial.bunkerType;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface BunkerTypeService {

	public List<BunkerTypeBean> getBunkerList() throws CustomException;

	public boolean addBunkerType(BunkerTypeBean objBunkerbean) throws CustomException;

	public boolean updateBunkerType(BunkerTypeBean objBunkerbean) throws CustomException;

	public boolean deleteBunker(String bunker_id) throws CustomException;

	public boolean checkBunker(BunkerTypeBean bunker_type) throws CustomException;

	public boolean checkBunkerup(BunkerTypeBean bunker_type) throws CustomException;

	public boolean deleteBunkerall(String[] bunkerId) throws CustomException;

}
