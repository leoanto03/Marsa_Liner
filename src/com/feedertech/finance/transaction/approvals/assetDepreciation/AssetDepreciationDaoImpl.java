package com.feedertech.finance.transaction.approvals.assetDepreciation;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class AssetDepreciationDaoImpl implements AssetDepreciationDao{

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	DataSource dataSource;
	
	@Override
	public AssetDepreciationResultBean getListValue() {
		// TODO Auto-generated method stub
		AssetDepreciationResultBean objAssetDepreciationResultBean=new AssetDepreciationResultBean();
		List<AssetDepreciationBean> lAssetDepreciation=new ArrayList<AssetDepreciationBean>();
		try{
			lAssetDepreciation=jdbcTemplate.query(AssetDepreciationQueryUtil.GET_ASSET_DEPRECAITION_LIST,new BeanPropertyRowMapper<AssetDepreciationBean>(AssetDepreciationBean.class));
			objAssetDepreciationResultBean.setlAssetDepreciationList(lAssetDepreciation);		
			objAssetDepreciationResultBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
		}
		return objAssetDepreciationResultBean;
	}
	@Override
	public AssetDepreciationResultBean createJvForAssetDepreciation(AssetDepreciationResultBean assetDepreciationResultBean) {
		AssetDepreciationResultBean objAssetDepreciationResultBean = new AssetDepreciationResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try{
			for(AssetDepreciationBean objAssetDepreciationBean : assetDepreciationResultBean.getlAssetDepreciationList()){
				String journalNumber = generateJournalVoucherNumber(objAssetDepreciationBean.getCompanyCode());
				String journalRefNo = getJournalRefernceNo(objAssetDepreciationBean.getCompanyCode(), journalNumber);
				SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
				String sCurrentdate = sdf.format(new Date());
				
				jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
						new Object[] { journalNumber, assetDepreciationResultBean.getApprovalDate(), "Asset Depreciation" +objAssetDepreciationBean.getAssetName(), userId, objAssetDepreciationBean.getCompanyCode(),journalRefNo });
				
				
				// debit entry
				jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, objAssetDepreciationBean.getDepreciationCode(),
						objAssetDepreciationBean.getCurrencyCode(), objAssetDepreciationBean.getExchangeRate(),
								 objAssetDepreciationBean.getBcAmount(),0.0,  "Asset Depreciation" +objAssetDepreciationBean.getAssetName(), null, null, null, null,
								 objAssetDepreciationBean.getDepreciationCode().substring(0, 4),  objAssetDepreciationBean.getTcAmount(),0.0, 1, null,
								null, null, null, null, null, null, null, objAssetDepreciationBean.getCompanyCode(), null, null, null,
								null,journalRefNo,objAssetDepreciationBean.getAssetCode() });

				// Credit entry
				jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, objAssetDepreciationBean.getAccDepreciationCode(), objAssetDepreciationBean.getCurrencyCode(),objAssetDepreciationBean.getExchangeRate(),
								 0.0,objAssetDepreciationBean.getBcAmount(), "Asset Depreciation" +objAssetDepreciationBean.getAssetName(), 
								null, null, null, null, objAssetDepreciationBean.getAccDepreciationCode().substring(0, 4),
								0.0, objAssetDepreciationBean.getTcAmount(),  2, null, null, null, null, null, null, null, null,
								objAssetDepreciationBean.getCompanyCode(), null, null, null, null,journalRefNo,objAssetDepreciationBean.getAssetCode() });
				
				jdbcTemplate.update(AssetDepreciationQueryUtil.UPDATE_STATUS_ASSET_DEP,
						new Object[] {objAssetDepreciationBean.getAssetDepId()});
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		
		
		
		objAssetDepreciationResultBean.setSuccess(true);
		
		return objAssetDepreciationResultBean;
	}

	
	public String getJournalRefernceNo(String sCompanyCode, String journalNumber) throws CustomException {
		String refno = "";

		List<String> lOwnersCompany = new ArrayList<String>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}

		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_FEEDER, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_OWNERS, String.class);
		} else {
			refno = journalNumber;
		}

		return refno;
	}
	
	public String generateJournalVoucherNumber(String sCompanyCode) throws CustomException {

		String sLocnName="";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID,
				new Object[] {sCompanyCode});
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("LOCATION");
		}
		sLocnName = sLocnName.substring(0, 2);
		
		String journalNo = "";
		String sJVYearWithLike = "", sJVLocn="",sJVYear = "",sJVstartingNo="";
		try {
			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sCurrentYear = sCurrentYear.substring(2);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				/*sJVYearWithLike = sLocnName+"JV" + sCurrentYear + "%";
				sJVYear = sLocnName+"JV" + sCurrentYear;*/
				sJVYearWithLike = sLocnName+"MJV" + sCurrentYear + "%";
				sJVLocn = sLocnName+"MJV";
				sJVYear = sLocnName+"MJV" + sCurrentYear;				
				sJVstartingNo = sLocnName+"MJV" + sCurrentYear+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_SIN,
						new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				/*sJVYearWithLike = "JV" + sCurrentYear + "%";
				sJVYear = "JV" + sCurrentYear;*/
				sJVYearWithLike = "MJV" + sCurrentYear + "%";
				sJVLocn = "MJV";
				sJVYear = "MJV" + sCurrentYear;				
				sJVstartingNo = "MJV" + sCurrentYear+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO,
						new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}
	
	@Override
	public void assetDepreciation() {
		List<AssetDepreciationBean> alAssetDepCurrentMonth = new ArrayList<AssetDepreciationBean>();
		try {

			alAssetDepCurrentMonth = jdbcTemplate.query(CashBankPaymentQueryUtil.GET_ASSET_DEPRECIATION_CURRENT_MONTH,
					new BeanPropertyRowMapper<AssetDepreciationBean>(AssetDepreciationBean.class));

			if (alAssetDepCurrentMonth.size() > 0) {
				String sCompanyCode = "";
				for (AssetDepreciationBean objAssetDepreciationBean : alAssetDepCurrentMonth) {
					sCompanyCode = objAssetDepreciationBean.getCompanyCode();
				
				SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
				String sCurrentdate = sdf.format(new Date());


					String sDepreciationCode = "";
					String sAccDepreciationCode ="";
					double dCurrentDepreciationAmount =0.0;
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_DEP_AND_ACC_DEP_CODE,
							new Object[] { objAssetDepreciationBean.getAccountHeadCode() });
					for (Map row : rows) {
						sDepreciationCode = (String) row.get("depreciation_code");
						sAccDepreciationCode = (String) row.get("acc_depreciation_code");
					}

					if (sAccDepreciationCode != "" && sDepreciationCode != "") {
						Date currentDt = sdf.parse(sCurrentdate);
						Date startDt = sdf.parse(objAssetDepreciationBean.getStartDate());
						Date completionDt = sdf.parse(objAssetDepreciationBean.getEndDate());
						if (objAssetDepreciationBean.getBcAmount()>10 && currentDt.after(startDt)) {
							double daysCount=objAssetDepreciationBean.getDaysCount();
							if(daysCount>0){
								double dTcAmountCurrentPeriod = Math.round(objAssetDepreciationBean.getDayAmount() * daysCount);
								double dBcAmountCurrentPeriod = Math.round(objAssetDepreciationBean.getDayAmount()* objAssetDepreciationBean.getExchangeRate() * daysCount);
								jdbcTemplate.update(CashBankPaymentQueryUtil.ADD_ASSET_DEPRACIATION,
										new Object[] { objAssetDepreciationBean.getAssetNo(), objAssetDepreciationBean.getAccountHeadCode(),
												objAssetDepreciationBean.getStartDate(),objAssetDepreciationBean.getEndDate(),sDepreciationCode,
												sAccDepreciationCode,sCompanyCode,objAssetDepreciationBean.getCurrencyCode(),dBcAmountCurrentPeriod,
												dTcAmountCurrentPeriod,objAssetDepreciationBean.getExchangeRate()});

						} 

					}

				}
			}
			} else {
				
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	@Override
	public List<Map<String, Object>> generateExcelExport() {
		// TODO Auto-generated method stub
		List<Map<String, Object>> rows = new ArrayList<Map<String, Object>>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	    rows = jdbcTemplate.queryForList(AssetDepreciationQueryUtil.Excel);
	    return rows;
	}
}
