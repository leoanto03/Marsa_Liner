package com.feedertech.finance.asset.assetvaluation;

import java.sql.Types;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.ErrorMessage;
import com.feedertech.finance.controlscreen.Asset.AssetMasterBean;

@Repository
public class AssetValuationDAOImpl implements IAssetValuationDAO {
	private static final Logger LOGGER = LoggerFactory.getLogger(AssetValuationDAOImpl.class);
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Resource
	private DataSource dataSource;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@SuppressWarnings("deprecation")	 
	@Override
	public AssetValuationResultBean insertAssetValuation(AssetValuation assetValuation) throws CustomException {
		AssetValuationResultBean resultBean = new AssetValuationResultBean();
		try {

			Map<String, Object> quotationMap = new HashMap<String, Object>();
			quotationMap.put("itemId", assetValuation.getItemCategoryId());
			quotationMap.put("depAppre", assetValuation.getDepAppre());
			quotationMap.put("computationMethod", 1);
			quotationMap.put("currPurValue", assetValuation.getCurrPurValue());
			quotationMap.put("startDate", assetValuation.getStartDate());
			quotationMap.put("nextDate", assetValuation.getNextDate());
			quotationMap.put("noa", assetValuation.getNoa());
			quotationMap.put("item", assetValuation.getItemId());

			int assetValId = namedParameterJdbcTemplate.queryForObject(AssetValuationQueryUtil.INSERT_ASSET_VALUATION, quotationMap,Integer.class);

			if (assetValuation.getAssetValuation() != null) {
				for (AssetValuationDetail valuationDetail : assetValuation.getAssetValuation()) {
					Map<String, Object> quotationDtlMap = new HashMap<String, Object>();

					quotationDtlMap.put("assetValId", assetValId);
					quotationDtlMap.put("currValue", valuationDetail.getCurrValue());
					quotationDtlMap.put("aggressiveFactor", valuationDetail.getAggressiveFactor());
					quotationDtlMap.put("amtaggr", valuationDetail.getAmtaggr());
					quotationDtlMap.put("amtdep", valuationDetail.getAmtdep());
					quotationDtlMap.put("afterValuation", valuationDetail.getAfterValuation());

					namedParameterJdbcTemplate.update(AssetValuationQueryUtil.INSERT_ASSET_VALUATION_DETAIL, quotationDtlMap);
				}
			}
			for (int i = 0; i < assetValuation.getAssetTrackDetails().size(); i++) {
				if (assetValuation.getAssetTrackDetails().get(i).isAssetTrackConfirm()) {

					int assetDetailId = Integer.parseInt(assetValuation.getAssetTrackDetails().get(i).getAsstDetailId());
					int[] types = new int[] { Types.INTEGER, Types.INTEGER };
					Object[] params = new Object[] { assetValId, assetDetailId };
					int value = jdbcTemplate.update(AssetValuationQueryUtil.sInsertAssetValuationTrackDetails, params, types);

				}
			}

			resultBean.setSuccess(true);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in insertAssetValuation", e);
		}
		return resultBean;

	}

	@SuppressWarnings("deprecation")	 
	@Override
	public AssetValuationResultBean updateAssetValuation(AssetValuation assetValuation) throws CustomException {
		AssetValuationResultBean resultBean = new AssetValuationResultBean();
		try {

			Map<String, Object> quotationMap = new HashMap<String, Object>();

			quotationMap.put("itemId", assetValuation.getItemCategoryId());
			quotationMap.put("assetValId", assetValuation.getAssetValId());
			quotationMap.put("depAppre", assetValuation.getDepAppre());
			quotationMap.put("computationMethod", 1);
			quotationMap.put("currPurValue", assetValuation.getCurrPurValue());
			quotationMap.put("startDate", assetValuation.getStartDate());
			quotationMap.put("nextDate", assetValuation.getNextDate());
			quotationMap.put("noa", assetValuation.getNoa());
			quotationMap.put("item", assetValuation.getItemId());

			int assetValId = namedParameterJdbcTemplate.queryForObject(AssetValuationQueryUtil.UPDATE_ASSET_VALUATION, quotationMap,Integer.class);

			if (assetValuation.getAssetValuation() != null) {

				jdbcTemplate.update(AssetValuationQueryUtil.DELETE_ASSET_VAL_DETAIL_BY_QUOTID, assetValId);

				for (AssetValuationDetail valuationDetail : assetValuation.getAssetValuation()) {
					Map<String, Object> quotationDtlMap = new HashMap<String, Object>();

					quotationDtlMap.put("assetValId", assetValId);
					quotationDtlMap.put("currValue", valuationDetail.getCurrValue());
					quotationDtlMap.put("aggressiveFactor", valuationDetail.getAggressiveFactor());
					quotationDtlMap.put("amtaggr", valuationDetail.getAmtaggr());
					quotationDtlMap.put("amtdep", valuationDetail.getAmtdep());
					quotationDtlMap.put("afterValuation", valuationDetail.getAfterValuation());

					namedParameterJdbcTemplate.update(AssetValuationQueryUtil.INSERT_ASSET_VALUATION_DETAIL, quotationDtlMap);
				}
			}
			for (int i = 0; i < assetValuation.getAssetTrackDetails().size(); i++) {
				if (assetValuation.getAssetTrackDetails().get(i).isAssetTrackConfirm()) {

					int assetDetailId = Integer.parseInt(assetValuation.getAssetTrackDetails().get(i).getAsstDetailId());
					int[] types = new int[] { Types.INTEGER, Types.INTEGER };
					Object[] params = new Object[] { assetValId, assetDetailId };
					int value = jdbcTemplate.update(AssetValuationQueryUtil.sInsertAssetValuationTrackDetails, params, types);

				}
			}

			resultBean.setSuccess(true);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in insertAssetValuation", e);
		}
		return resultBean;

	}

	@Override
	public AssetValuationResultBean getAssetValuationList() throws CustomException {
		AssetValuationResultBean resultBean = new AssetValuationResultBean();
		List<AssetValuation> valuationList = null;
		try {
			valuationList = jdbcTemplate.query(AssetValuationQueryUtil.SELECT_ASSET_VALUATION_LIST, new BeanPropertyRowMapper<AssetValuation>(AssetValuation.class));
			resultBean.setValuationList(valuationList);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAssetValuationList", e);
		}
		return resultBean;
	}

	@Override
	public List<AssetValuationDetail> getListDepreAppreList(int maintenanceId, String deAppre) {
		List<AssetValuationDetail> objAssetValuationDetail = new ArrayList<AssetValuationDetail>();
		AssetValuationDetail objManageAssetBean = null;
		List<Map<String, Object>> rows = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(AssetValuationQueryUtil.SELECT_LOAD_INFO, new Object[] { maintenanceId,deAppre  });
			if (rows.size() > 0) {
				for (Map<String, Object> rowsToIterate : rows) {
					objManageAssetBean = new AssetValuationDetail();
					objManageAssetBean.setAggressiveFactor((Double) rowsToIterate.get("degressive_factor"));
					objManageAssetBean.setComMethod((Integer) rowsToIterate.get("computation_method_id"));
					objManageAssetBean.setNoa((Integer) rowsToIterate.get("no_of_depreciation"));
					objManageAssetBean.setValType((String) rowsToIterate.get("valuation_type"));
					objManageAssetBean.setMethod((int) rowsToIterate.get("method"));
					objManageAssetBean.setEndDate((String) rowsToIterate.get("endDate"));
					objManageAssetBean.setPerLength((int) rowsToIterate.get("period_length"));

					objAssetValuationDetail.add(objManageAssetBean);

				}
			}

		} catch (Exception ae) {
			ae.printStackTrace();
		}
		return objAssetValuationDetail;
	}

	@Override
	public AssetValuationResultBean getCategoryList() throws CustomException {
		AssetValuationResultBean assetValuationResultBean = new AssetValuationResultBean();

		List<AssetValuation> itemList = new ArrayList<AssetValuation>();
		try {

			itemList = jdbcTemplate.query(AssetValuationQueryUtil.SELECT_ITEM_LIST,  new BeanPropertyRowMapper<AssetValuation>(AssetValuation.class));
			assetValuationResultBean.setItemList(itemList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(ErrorMessage.ERROR_LIST);
		}
		return assetValuationResultBean;
	}

	@Override
	public AssetValuationResultBean getDropDownList(int maintenanceId) {
		AssetValuationResultBean assetValuationResultBean = new AssetValuationResultBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<AssetValuation> alItemAssetList = jdbcTemplate.query(AssetValuationQueryUtil.LOAD_ITEM_LIST, new Object[] { maintenanceId }, new BeanPropertyRowMapper<AssetValuation>(AssetValuation.class));
			assetValuationResultBean.setItemList(alItemAssetList);

		} catch (Exception ae) {
			ae.printStackTrace();
		}

		return assetValuationResultBean;
	}

	@Override
	public AssetValuation getAssetValDataOnEdit(Integer assetValId) {
		List<AssetValuationDetail> valuationDetailList = new ArrayList<AssetValuationDetail>();
		List<AssetMasterBean> trackDetail = new ArrayList<AssetMasterBean>();
		AssetValuation objAssetValuation = new AssetValuation();
		List<AssetMasterBean> almanManageAssetBeans = new ArrayList<AssetMasterBean>();

		AssetMasterBean objManageAssetBean = null;
		List<Map<String, Object>> rows = null;
		AssetValuationDetail objDetail = null;

		try {
			objAssetValuation = jdbcTemplate.queryForObject(AssetValuationQueryUtil.GET_ASSET_VALUATION_HDR_LIST_ON_EDIT, new Object[] { assetValId }, new BeanPropertyRowMapper<AssetValuation>(AssetValuation.class));

			List<Map<String, Object>> rowValuation = jdbcTemplate.queryForList(AssetValuationQueryUtil.GET_ASSET_VALUATION_DTL_LIST_ON_EDIT, new Object[] { assetValId });

			for (Map row : rowValuation) {

				objDetail = new AssetValuationDetail();

				objDetail.setCurrValue((int) row.get("currValue"));
				objDetail.setAggressiveFactor((double) row.get("aggressiveFactor"));
				objDetail.setAmtaggr((int) row.get("amtaggr"));
				objDetail.setAmtdep((int) row.get("amtdep"));
				objDetail.setAfterValuation((int) row.get("afterValuation"));

				valuationDetailList.add(objDetail);
			}

			objAssetValuation.setAssetValuation(valuationDetailList);

			/*rows = jdbcTemplate.queryForList(AssetValuationQueryUtil.sGetAssetAVDetailList, new Object[] { objAssetValuation.getItemId() });
			if (rows.size() > 0) {
				for (Map<String, Object> rowsToIterate : rows) {
					//Commend Area
					objManageAssetBean = new ManageAssetBean();
					objManageAssetBean.setAssetTrackConfirm(true);
					objManageAssetBean.setAsstDetailId(CommonUtil.checkEmptyString(String.valueOf(rowsToIterate.get("asset_detail_id"))));
					objManageAssetBean.setAssettrackNo(CommonUtil.checkEmptyString(String.valueOf(rowsToIterate.get("asset_track_no"))));
					objManageAssetBean.setAssettrackName(CommonUtil.checkEmptyString(String.valueOf(rowsToIterate.get("asset_name"))));
					objManageAssetBean.setSerialNo(CommonUtil.checkEmptyString(String.valueOf(rowsToIterate.get("serial_no"))));
					objManageAssetBean.setAsstlocationId(Integer.parseInt(String.valueOf(rowsToIterate.get("asset_location"))));
					objManageAssetBean.setAsstlocation(CommonUtil.checkEmptyString(String.valueOf(rowsToIterate.get("location_name"))));
					objManageAssetBean.setResAsset(CommonUtil.checkEmptyString(String.valueOf(rowsToIterate.get("respUser"))));
					objManageAssetBean.setResAssetId(CommonUtil.checkEmptyString(String.valueOf(rowsToIterate.get("asset_responsible"))));
					objManageAssetBean.setUser(CommonUtil.checkEmptyString(String.valueOf(rowsToIterate.get("user"))));
					objManageAssetBean.setUserId(CommonUtil.checkEmptyString(String.valueOf(rowsToIterate.get("asset_user"))));
					almanManageAssetBeans.add(objManageAssetBean);
				}
			}
			objAssetValuation.setAssetTrackDetails(almanManageAssetBeans);*/

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getValuationList", e);
		}
		return objAssetValuation;
	}

	@Override
	public List<AssetMasterBean> getListAssetTrackList(int itemId) {
		List<AssetMasterBean> almanManageAssetBeans = new ArrayList<AssetMasterBean>();
		AssetMasterBean objManageAssetBean = null;
		List<Map<String, Object>> rows = null;
		try {
			/*JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(AssetValuationQueryUtil.sGetAssetTrackDetails, new Object[] { itemId });
			if (rows.size() > 0) {
				for (Map<String, Object> rowsToIterate : rows) {
					//Commend Area
					objManageAssetBean = new AssetMasterBean();
					objManageAssetBean.setAssetTrackConfirm(false);
					objManageAssetBean.setAsstDetailId(CommonUtil.checkEmptyString(String.valueOf(rowsToIterate.get("asset_detail_id"))));
					objManageAssetBean.setAssettrackNo(CommonUtil.checkEmptyString(String.valueOf(rowsToIterate.get("asset_track_no"))));
					objManageAssetBean.setAssettrackName(CommonUtil.checkEmptyString(String.valueOf(rowsToIterate.get("asset_name"))));
					objManageAssetBean.setSerialNo(CommonUtil.checkEmptyString(String.valueOf(rowsToIterate.get("serial_no"))));
					objManageAssetBean.setAsstlocationId(Integer.parseInt(String.valueOf(rowsToIterate.get("asset_location"))));
					objManageAssetBean.setAsstlocation(CommonUtil.checkEmptyString(String.valueOf(rowsToIterate.get("location_name"))));
					objManageAssetBean.setResAsset(CommonUtil.checkEmptyString(String.valueOf(rowsToIterate.get("respUser"))));
					objManageAssetBean.setResAssetId(CommonUtil.checkEmptyString(String.valueOf(rowsToIterate.get("asset_responsible"))));
					objManageAssetBean.setUser(CommonUtil.checkEmptyString(String.valueOf(rowsToIterate.get("user"))));
					objManageAssetBean.setUserId(CommonUtil.checkEmptyString(String.valueOf(rowsToIterate.get("asset_user"))));
					almanManageAssetBeans.add(objManageAssetBean);
				}
			}*/

		} catch (Exception ae) {
			ae.printStackTrace();
		}
		return almanManageAssetBeans;
	}

	 
	@Override
	public AssetValuationResultBean deleteAssetValuation(Integer assetValId) throws CustomException {
		AssetValuationResultBean resultBean = new AssetValuationResultBean();
		try {
			jdbcTemplate.update(AssetValuationQueryUtil.DELETE_ASSET_VALUATION_DETAIL_TRACK_BY_QUOTID, assetValId);
			jdbcTemplate.update(AssetValuationQueryUtil.DELETE_ASSET_VALUATION_DETAIL_BY_QUOTID, assetValId);
			jdbcTemplate.update(AssetValuationQueryUtil.DELETE_ASSET_QUOTATION_BY_QUOTID, assetValId);
			resultBean.setSuccess(true);
		} catch (DataAccessException e) {
			resultBean.setSuccess(false);
			//LOGGER.error("Error in deleteAssetQuotation", e);
		}
		return resultBean;
	}

	@Override
	public List<AssetValuationDetail> getvaluationList(int assetCategoryId) throws Exception {
		
		List<AssetValuationDetail> listbean = new ArrayList<AssetValuationDetail>();
		
		try{
			if(assetCategoryId == 0){
				listbean = jdbcTemplate.query(AssetValuationQueryUtil.getvaluationList,  new BeanPropertyRowMapper<AssetValuationDetail>(AssetValuationDetail.class));
			}else{
				listbean = jdbcTemplate.query(AssetValuationQueryUtil.getvaluationList1, new Object[] { assetCategoryId }, new BeanPropertyRowMapper<AssetValuationDetail>(AssetValuationDetail.class));
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean;
	}

	@Override
	public AssetValuationResultBean getAssetList() throws CustomException {
		
		AssetValuationResultBean resultBean = new AssetValuationResultBean();
		List<AssetValuation> valuationList = null;
		try {
			valuationList = jdbcTemplate.query(AssetValuationQueryUtil.getassetvaluationList, new BeanPropertyRowMapper<AssetValuation>(AssetValuation.class));
			resultBean.setValuationList(valuationList);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getAssetValuationList", e);
		}
		return resultBean;
		
		
	}

	@Override
	public List<AssetValuation> assetexport() throws CustomException {
		
		AssetValuationResultBean resultBean = new AssetValuationResultBean();
		List<AssetValuation> listbean = new ArrayList<AssetValuation>();
		try{
			listbean = jdbcTemplate.query(AssetValuationQueryUtil.getassetvaluationList, new BeanPropertyRowMapper<AssetValuation>(AssetValuation.class));
			resultBean.setValuationList(listbean);
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean;
	}

	@Override
	public AssetValuationResultBean saveAssetValuation(List<AssetValuation> assetValuation) throws CustomException {
		AssetValuationResultBean resultBean = new AssetValuationResultBean();
		boolean isflag= true;
		int i=0;
		try{
			
			for(AssetValuation bean : assetValuation ){
				if(bean.getSelect() == true){
					i = jdbcTemplate.update(AssetValuationQueryUtil.insertassetvaluation,bean.getAssetValId(),bean.getAssetName(),bean.getValType(),bean.getCurrValue(),bean.getAfterValuation(),bean.getStartDate(),bean.getEndDate(),isflag);	
				}else{
					System.out.println(" ");
				}
				
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return resultBean;
	}
	
	
	
	

}
