package com.feedertech.finance.asset.assetcategory;

import java.sql.Timestamp;
import java.sql.Types;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.ErrorMessage;
import com.feedertech.finance.asset.depreciationappreciation.DepreciationAppreciationQueryUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class AssetCategoryDaoImpl implements AssetCategoryDao {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<AssetCategoryBean> getAssetCategoryList() {
		List<AssetCategoryBean> lAssetCategoryList = new ArrayList<AssetCategoryBean>();
		try {
			lAssetCategoryList = jdbcTemplate.query(AssetCategoryQueryUtil.GET_ASSET_CATEGORY_LIST,
					new BeanPropertyRowMapper<AssetCategoryBean>(AssetCategoryBean.class));

		} catch (DataAccessException e) {
		}
		return lAssetCategoryList;
	}

	public String generateAssetCategoryNo() {

		String sCategoryCode = "";

		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(AssetCategoryQueryUtil.GET_ASSET_CATEGORY_NO);
			for (Map row : rows) {
				sCategoryCode = (String) row.get("CATEGORY_CODE");
			}

		} catch (DataAccessException sqle) {
		}
		return sCategoryCode;
	}
	
	@Override
	public boolean saveAssetCategory(AssetCategoryBean objAssetCategoryBean)throws Exception {
		boolean isSucess = false;
		int i,depreciationValue=0;
		try {
			String sCategoryCode = generateAssetCategoryNo();
			objAssetCategoryBean.setAssetCategoryCode(sCategoryCode);
			Object[] params = new Object[] {sCategoryCode,objAssetCategoryBean.getAssetCategoryName()};
			i = jdbcTemplate.queryForObject(AssetCategoryQueryUtil.SAVE_ASSET_CATEGORY, params,Integer.class);
			if (i > 0){
				isSucess = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForInsert(objAssetCategoryBean, objAssetCategoryBean.getAssetCategoryCode(), userDetails.getUserId());
			auditLogDao.auditLogForInsert(objAssetCategoryBean, userLog, null);
			}			
			if(i != 0){
				depreciationValue = insertAssetDepreciation(objAssetCategoryBean, i);
				if (depreciationValue != 0) {
					isSucess = true;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSucess;
	}
	
	private int insertAssetDepreciation(AssetCategoryBean objAssetCategoryBean, int i) throws CustomException {
		int depreciationValue = 0;
		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		java.sql.Timestamp EndingDate = null;

		try {

			

			if (objAssetCategoryBean.getDepreciationDetailList().size() > 0) {
				List<AssetCatDepreciationApprBean> ldepreciation = objAssetCategoryBean.getDepreciationDetailList();

				for (int index = 0; index < ldepreciation.size(); index++) {

					String endingDate = null;
					if (ldepreciation.get(index).getMethodId() == 158 || ldepreciation.get(index).getMethodId() == 160) {
						endingDate = ldepreciation.get(index).getEndingDate();

						Date date = formatter.parse(endingDate);
						EndingDate = new Timestamp(date.getTime());
					}

					int rowCount = jdbcTemplate.queryForObject(DepreciationAppreciationQueryUtil.getCheckCount, new Object[] { i, ldepreciation.get(index).getValuationType() },Integer.class);

					if (rowCount < 1) {
						int[] types1 = new int[] { Types.INTEGER, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.DOUBLE, Types.INTEGER, Types.INTEGER, Types.DATE };
						Object[] params1 = new Object[] { i, ldepreciation.get(index).getValuationType(), ldepreciation.get(index).getComputationMethodId(), 157, ldepreciation.get(index).getAggressiveFactor(), ldepreciation.get(index).getNoOfDepreciation(), ldepreciation.get(index).getPeriodLength(), EndingDate };

						depreciationValue = jdbcTemplate.update(AssetCategoryQueryUtil.SAVE_DEPRECIATION_APPRECIATION, params1, types1);

						if (depreciationValue != 0) {
							depreciationValue = 1;
						}
					} else {
						throw new CustomException(ErrorMessage.ITEM_ALREADY_EXISTS);
					}

				}
			}

		} catch (Exception e) {
			
			throw new CustomException(ErrorMessage.ERROR_ADD);
		}

		return depreciationValue;

	}

	@Override
	public AssetCategoryBean getAssetCategoryEditList(int assetCategoryId) throws Exception {
		// TODO Auto-generated method stub
		AssetCategoryBean bean = new AssetCategoryBean();
		try{
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(AssetCategoryQueryUtil.sGetAssetCategoryEditList, new Object[] { assetCategoryId });
			
			for (Map row : rows) {

				int assetCategory =(int) row.get("assetCategoryId");
				bean.setAssetCategoryId(assetCategory);
				
				String assetCategoryCode =  String.valueOf(row.get("assetCategoryCode"));
				bean.setAssetCategoryName(assetCategoryCode);
				
				String assetCategoryName =  String.valueOf(row.get("assetCategoryName"));
				bean.setAssetCategoryName(assetCategoryName);			

			}
		
		}catch(Exception e){
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public List<AssetCatDepreciationApprBean> getDepreciationList(int assetCategoryId) throws Exception {
	
		List<AssetCatDepreciationApprBean> depreciationAppreciationList = new ArrayList<AssetCatDepreciationApprBean>();

		try {
			
			if(assetCategoryId == 0){
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(AssetCategoryQueryUtil.sGetAssetCategoryDepreciationList2);
				
				for (Map row : rows) {

					AssetCatDepreciationApprBean objDepreciationApprBean = new AssetCatDepreciationApprBean();

					objDepreciationApprBean.setDepreciationMethodsId((int) row.get("depreciationMethodsId"));
					objDepreciationApprBean.setValuationType((String) row.get("valuationType"));
					objDepreciationApprBean.setItemCategoryId((int) row.get("itemCategoryId"));
					objDepreciationApprBean.setItemCategory((String) row.get("itemCategory"));
					objDepreciationApprBean.setComputationMethodId((int) row.get("computation_method_id"));
					objDepreciationApprBean.setAggressiveFactor((double) row.get("aggressiveFactor"));
					objDepreciationApprBean.setMethodId((int) row.get("methodId"));
					objDepreciationApprBean.setMethod((String) row.get("method"));
					objDepreciationApprBean.setNoOfDepreciation((int) row.get("noOfDepreciation"));
					objDepreciationApprBean.setPeriodLength((int) row.get("periodLength"));
					objDepreciationApprBean.setEndingDate((String) row.get("endingDate"));
					objDepreciationApprBean.setComputationMethod((String) row.get("computationMethod"));
					depreciationAppreciationList.add(objDepreciationApprBean);
				}
				
			}else{
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(AssetCategoryQueryUtil.sGetAssetCategoryDepreciationList, new Object[] { assetCategoryId });
				
				for (Map row : rows) {

					AssetCatDepreciationApprBean objDepreciationApprBean = new AssetCatDepreciationApprBean();

					objDepreciationApprBean.setDepreciationMethodsId((int) row.get("depreciationMethodsId"));
					objDepreciationApprBean.setValuationType((String) row.get("valuationType"));
					objDepreciationApprBean.setItemCategoryId((int) row.get("itemCategoryId"));
					objDepreciationApprBean.setItemCategory((String) row.get("itemCategory"));
					objDepreciationApprBean.setComputationMethodId((int) row.get("computation_method_id"));
					objDepreciationApprBean.setAggressiveFactor((double) row.get("aggressiveFactor"));
					objDepreciationApprBean.setMethodId((int) row.get("methodId"));
					objDepreciationApprBean.setMethod((String) row.get("method"));
					objDepreciationApprBean.setNoOfDepreciation((int) row.get("noOfDepreciation"));
					objDepreciationApprBean.setPeriodLength((int) row.get("periodLength"));
					objDepreciationApprBean.setEndingDate((String) row.get("endingDate"));
					objDepreciationApprBean.setComputationMethod((String) row.get("computationMethod"));
					depreciationAppreciationList.add(objDepreciationApprBean);
				}
			
			}
			
		

			
		} catch (Exception e) {
			e.printStackTrace();
		}

		return depreciationAppreciationList;
	}

	@Override
	public boolean deleteDepreciation(int depreciationMethodsId) throws Exception {
		
		boolean issucces = false;
		int value = 0;
		try {
		
			value = jdbcTemplate.update(AssetCategoryQueryUtil.sDeleteAssetCategoryDepreciation, depreciationMethodsId);

			if (value != 0) {
				issucces = true;
			}
		} catch (Exception e) {
			
			throw new CustomException(ErrorMessage.ERROR_DELETE);
		}
		return issucces;
	}

	@Override
	public boolean updateAssetCategory(AssetCategoryBean objAssetCategoryBean) throws Exception {
	boolean issucces = false;
	int value = 0, depreciationValue = 0, propertyValue = 0;
	try{
		java.sql.Timestamp date = CommonUtil.getCurrentTimeStamp();

		UserDetail user = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int[] types = new int[] { Types.VARCHAR, Types.INTEGER };
		Object[] params = new Object[] {  objAssetCategoryBean.getAssetCategoryName(), objAssetCategoryBean.getAssetCategoryId() };
		
		value = jdbcTemplate.update(AssetCategoryQueryUtil.sUpdateAssetCategory, params, types);
		issucces = true;
		
			depreciationValue = updateAssetDepreciationAppreciation(objAssetCategoryBean);

			if (propertyValue != 0) {
				issucces = true;
			}
		
		
	}catch(Exception e){
		e.printStackTrace();
	}
		return issucces;
	}
	
	private int updateAssetDepreciationAppreciation(AssetCategoryBean objAssetCategoryBean) throws CustomException {

		int depreciationValue = 0;
		int assetDepreciationMethodId = 0, deleteDepreciationValue = 0;

		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		java.sql.Timestamp EndingDate = null;

		try {

				for (AssetCategoryBean assetCategoryDetail : objAssetCategoryBean.getIsDeletedDepreciationIds()) {
					deleteDepreciationValue = jdbcTemplate.update(AssetCategoryQueryUtil.sDeleteAssetDepreciationItems, assetCategoryDetail.getDepreciationMethodsId());
				}

				List<AssetCatDepreciationApprBean> ldepreciation = objAssetCategoryBean.getDepreciationDetailList();

				for (int index = 0; index < ldepreciation.size(); index++) {

					if (ldepreciation.get(index).getDepreciationMethodsId() != 0) {
						assetDepreciationMethodId = Integer.valueOf(ldepreciation.get(index).getDepreciationMethodsId());
					} else {
						assetDepreciationMethodId = 0;
					}

					if (assetDepreciationMethodId != 0) {
						depreciationValue = 1;
					} else {

						String endingDate = null;
						if (ldepreciation.get(index).getMethodId() == 158 || ldepreciation.get(index).getMethodId() == 160) {
							endingDate = ldepreciation.get(index).getEndingDate();

							Date date = formatter.parse(endingDate);
							EndingDate = new Timestamp(date.getTime());
						}

						int[] types1 = new int[] { Types.INTEGER, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.DOUBLE, Types.INTEGER, Types.INTEGER, Types.DATE };
						Object[] params1 = new Object[] { objAssetCategoryBean.getAssetCategoryId(), ldepreciation.get(index).getValuationType(), ldepreciation.get(index).getComputationMethodId(), 157, ldepreciation.get(index).getAggressiveFactor(), ldepreciation.get(index).getNoOfDepreciation(), ldepreciation.get(index).getPeriodLength(), EndingDate };

						depreciationValue = jdbcTemplate.update(AssetCategoryQueryUtil.SAVE_DEPRECIATION_APPRECIATION, params1, types1);

						if (depreciationValue != 0) {
							depreciationValue = 1;
						}

					}
				}
			

		} catch (Exception e) {
			
			throw new CustomException(ErrorMessage.ERROR_ADD);
		}

		return depreciationValue;

	}

	@Override
	public boolean deleteAssetCategory(int assetCategoryId) throws Exception {
		
		boolean issucces = false;
		int value = 0, accountValue = 0, propertyValue = 0, depreciationValue = 0;
		try {
			
		
			depreciationValue = jdbcTemplate.update(AssetCategoryQueryUtil.sDeleteAssetDepreciation, assetCategoryId);
			value = jdbcTemplate.update(AssetCategoryQueryUtil.sDeleteAssetCategory, assetCategoryId);

			if (value != 0) {
				issucces = true;
			}
		} catch (Exception e) {
			
			throw new CustomException(ErrorMessage.ERROR_DELETE);
		}
		return issucces;
	}
	
	
	
	

}
