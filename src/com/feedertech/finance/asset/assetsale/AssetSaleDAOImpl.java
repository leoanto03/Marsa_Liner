package com.feedertech.finance.asset.assetsale;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.sector.VesselSectorDAOImpl;
import com.feedertech.master.user.UserDetail;

@Repository
public class AssetSaleDAOImpl implements AssetSaleDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselSectorDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<SelectivityBean> getCompanyList() {
		List<SelectivityBean> iCompanyList = new ArrayList<SelectivityBean>();
		try {
			iCompanyList = jdbcTemplate.query(AssetSaleQueryUtil.GET_COMPANY_LIST,new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getItemCategory", e);
		}
		return iCompanyList;
	}
	
	@Override
	public List<AssetSaleBean> getAssetSaleList() {
		List<AssetSaleBean> lAssetSaleList = new ArrayList<AssetSaleBean>();
		try {
			lAssetSaleList = jdbcTemplate.query(AssetSaleQueryUtil.GET_ASSET_SALE_LIST,new BeanPropertyRowMapper<AssetSaleBean>(AssetSaleBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getItemCategory", e);
		}
		return lAssetSaleList;
	}

	@Override
	public List<SelectivityBean> getAssetList() {
		List<SelectivityBean> iAssetList = new ArrayList<SelectivityBean>();
		try {
			iAssetList = jdbcTemplate.query(AssetSaleQueryUtil.GET_ASSET_LIST,new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getItemCategory", e);
		}
		return iAssetList;
	}

	@Override
	public double getAssetCurrentValue( String sAssetCode) {

		double dCurrentAssetValue=0.0;
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(AssetSaleQueryUtil.GET_ASSET_CURRENT_VALUE, new Object[] { sAssetCode,sAssetCode });
		for (Map<String, Object> row : rows) {
			dCurrentAssetValue=((BigDecimal) row.get("current_asset_value")).doubleValue();
		}
		return dCurrentAssetValue;
	}

	@Override
	@Transactional
	public boolean saveAssetSale(AssetSaleBean objAssetSaleBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess=false;
			Integer iTemp = jdbcTemplate.queryForInt(AssetSaleQueryUtil.SAVE_ASSET_SALE,
					new Object[] {objAssetSaleBean.getSaleDate(),
							objAssetSaleBean.getCompanyCode(),
							objAssetSaleBean.getAssetCode(),
							objAssetSaleBean.getCustomerCode(),
							objAssetSaleBean.getContactPerson(),
							objAssetSaleBean.getCurrentValue(),
							objAssetSaleBean.getSaleValue()});

			if (iTemp > 0) {
				UserLog userLog = userlogDao.userLogForInsert(objAssetSaleBean, iTemp.toString(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(objAssetSaleBean, userLog, null);
				iTemp = createJVforAssetSale(objAssetSaleBean);
				jdbcTemplate.update(AssetSaleQueryUtil.UPDATE_ASSET_MASTER,new Object[] {objAssetSaleBean.getAssetCode()});
				isSuccess =true;
			}
		return isSuccess;
		
	}

	private int createJVforAssetSale(AssetSaleBean objAssetSaleBean) throws CustomException {
		int iSuccess=0;
		String journalNumber = generateJournalNumber(objAssetSaleBean.getCompanyCode());
		String sRefNo = getRefernceNo(objAssetSaleBean.getCompanyCode(), journalNumber);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		String asset_acct_code="";
		String acc_depr_code="";
		// To get the account code for the asset
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(AssetSaleQueryUtil.GET_ASSET_ACCOUNT_CODE, new Object[] {objAssetSaleBean.getAssetCode()});
		for (Map<String, Object> row : rows) {
			asset_acct_code=((String) row.get("account_code"));
			acc_depr_code=((String) row.get("acc_depreciation_code"));
		}
		double dAssetInitialValue=0.0;
		List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(AssetSaleQueryUtil.GET_ASSET_INITIAL_COST, new Object[] {objAssetSaleBean.getAssetCode()});
		for (Map<String, Object> row : rows1) {
			if(row.get("total_bc_amount") !=null)
				dAssetInitialValue=((BigDecimal) row.get("total_bc_amount")).doubleValue();
			else
				dAssetInitialValue=0.0;
		}
		
		double dAccDepValue=dAssetInitialValue - objAssetSaleBean.getCurrentValue();
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
		String sCurrentdate = sdf.format(new Date());
		jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER, new Object[] { journalNumber, sCurrentdate,
				"ASSET SALE "+objAssetSaleBean.getAssetCode(), userDetails.getUserId(),objAssetSaleBean.getCompanyCode(), sRefNo });
		int iJvDtlCount=1;
	
		if(objAssetSaleBean.getSaleValue()<objAssetSaleBean.getCurrentValue()){
			double dLoss=objAssetSaleBean.getCurrentValue() -objAssetSaleBean.getSaleValue();
			
			iSuccess =jdbcTemplate.update(
					JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
					new Object[] { journalNumber, AccountsConstants.TRADE_DEBTORS_AH, "USD", 1.0,
							objAssetSaleBean.getSaleValue(), 0, "ASSET SALE "+objAssetSaleBean.getAssetCode(), null, null, null, null,
							AccountsConstants.TRADE_DEBTORS_SG, objAssetSaleBean.getSaleValue(), 0, iJvDtlCount, objAssetSaleBean.getCustomerCode(), null, null, null, null,
							null, null, null, objAssetSaleBean.getCompanyCode(), null, null, null, null, sRefNo,objAssetSaleBean.getAssetCode() });
			iJvDtlCount++;
			
			iSuccess =jdbcTemplate.update(
					JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
					new Object[] { journalNumber, acc_depr_code, "USD", 1.0,
							dAccDepValue,0,"ASSET SALE "+objAssetSaleBean.getAssetCode(), null, null, null, null,
							acc_depr_code.substring(0,4), dAccDepValue,0,  iJvDtlCount, null, null, null, null, null,
							null, null, null, objAssetSaleBean.getCompanyCode(), null, null, null, null,sRefNo,objAssetSaleBean.getAssetCode() });
			
			iJvDtlCount++;
			
			
			iSuccess =jdbcTemplate.update(
					JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
					new Object[] { journalNumber, AccountsConstants.LOSS_OF_SALE, "USD", 1.0,
							dLoss,0,"ASSET SALE "+objAssetSaleBean.getAssetCode(), null, null, null, null,
							AccountsConstants.LOSS_OF_SALE.substring(0,4), dLoss,0,  iJvDtlCount, null, null, null, null, null,
							null, null, null, objAssetSaleBean.getCompanyCode(), null, null, null, null,sRefNo,objAssetSaleBean.getAssetCode() });
			
			iJvDtlCount++;
			
			iSuccess =jdbcTemplate.update(
					JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
					new Object[] { journalNumber, asset_acct_code, "USD", 1.0,
							0,dAssetInitialValue,"ASSET SALE"+objAssetSaleBean.getAssetCode(), null, null, null, null,
							asset_acct_code.substring(0,4), 0,dAssetInitialValue,  iJvDtlCount, null, null, null, null, null,
							null, null, null, objAssetSaleBean.getCompanyCode(), null, null, null, null,sRefNo,objAssetSaleBean.getAssetCode() });
			
		}else{
			double dGain=objAssetSaleBean.getSaleValue() -objAssetSaleBean.getCurrentValue();
			iSuccess =jdbcTemplate.update(
					JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
					new Object[] { journalNumber, AccountsConstants.TRADE_DEBTORS_AH, "USD", 1.0,
							objAssetSaleBean.getSaleValue(), 0, "ASSET SALE "+objAssetSaleBean.getAssetCode(), null, null, null, null,
							AccountsConstants.TRADE_DEBTORS_SG, objAssetSaleBean.getSaleValue(), 0, iJvDtlCount, objAssetSaleBean.getCustomerCode(), null, null, null, null,
							null, null, null, objAssetSaleBean.getCompanyCode(), null, null, null, null, sRefNo,objAssetSaleBean.getAssetCode() });
			iJvDtlCount++;
			
			iSuccess =jdbcTemplate.update(
					JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
					new Object[] { journalNumber, acc_depr_code, "USD", 1.0,
							dAccDepValue,0,"ASSET SALE "+objAssetSaleBean.getAssetCode(), null, null, null, null,
							acc_depr_code.substring(0,4), dAccDepValue,0,  iJvDtlCount, null, null, null, null, null,
							null, null, null, objAssetSaleBean.getCompanyCode(), null, null, null, null,sRefNo,objAssetSaleBean.getAssetCode() });
			
			iJvDtlCount++;
			
			iSuccess =jdbcTemplate.update(
					JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
					new Object[] { journalNumber, AccountsConstants.PROFIT_OF_SALE, "USD", 1.0,
							0,dGain,"ASSET SALE "+objAssetSaleBean.getAssetCode(), null, null, null, null,
							AccountsConstants.PROFIT_OF_SALE.substring(0,4), 0 ,dGain,  iJvDtlCount, null, null, null, null, null,
							null, null, null, objAssetSaleBean.getCompanyCode(), null, null, null, null,sRefNo,objAssetSaleBean.getAssetCode() });
			
			iJvDtlCount++;
			
			iSuccess =jdbcTemplate.update(
					JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
					new Object[] { journalNumber, asset_acct_code, "USD", 1.0,
							0,dAssetInitialValue,"ASSET SALE "+objAssetSaleBean.getAssetCode(), null, null, null, null,
							asset_acct_code.substring(0,4), 0,dAssetInitialValue,  iJvDtlCount, null, null, null, null, null,
							null, null, null, objAssetSaleBean.getCompanyCode(), null, null, null, null,sRefNo,objAssetSaleBean.getAssetCode() });
			
		}
		
		iSuccess =jdbcTemplate.update(AssetSaleQueryUtil.UPDATE_JV_NO_ASSET_SALE,new Object[]{
				journalNumber,objAssetSaleBean.getAssetCode()
		});
		return iSuccess;
	}

	public String getRefernceNo(String sCompanyCode, String journalNumber) throws CustomException {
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
	
	public String generateJournalNumber(String sCompanyCode) {

		String sLocnName="";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID,
				new Object[] {sCompanyCode});
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("LOCATION");
		}
		sLocnName = sLocnName.substring(0, 2);
		
		String journalNo = "";
		String sJVYearWithLike = "", sJVYear = "",sJVLocn="",sJVstartingNo="";
		try {
			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sCurrentYear = sCurrentYear.substring(2);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				sJVYearWithLike = sLocnName+"MJV" + sCurrentYear + "%";
				sJVLocn = sLocnName+"MJV";
				sJVYear = sLocnName+"MJV" + sCurrentYear;				
				sJVstartingNo = sLocnName+"MJV" + sCurrentYear+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_SIN,
						new Object[] {sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				sJVYearWithLike = "MJV" + sCurrentYear + "%";
				sJVYear = "MJV" + sCurrentYear;
				sJVLocn = "MJV";
				sJVstartingNo = "MJV" + sCurrentYear+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO,
						new Object[] {sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}

	@Override
	public boolean saveAssetScrap(AssetSaleBean objAssetSaleBean) {
		boolean isSuccess=false;
		try{
			int iTemp = jdbcTemplate.update(AssetSaleQueryUtil.SAVE_ASSET_SCRAP,
					new Object[] {objAssetSaleBean.getScrapDate(),
							objAssetSaleBean.getCompanyCode(),
							objAssetSaleBean.getAssetCode(),
							objAssetSaleBean.getCurrentValue()});
			
			if (iTemp > 0) {
				iTemp = createJVforAssetScrap(objAssetSaleBean);
				jdbcTemplate.update(AssetSaleQueryUtil.UPDATE_ASSET_MASTER,new Object[] {objAssetSaleBean.getAssetCode()});
				isSuccess =true;
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return isSuccess;
		
	}
	
	private int createJVforAssetScrap(AssetSaleBean objAssetSaleBean) throws CustomException {
		int iSuccess=0;
		String journalNumber = generateJournalNumber(objAssetSaleBean.getCompanyCode());
		String sRefNo = getRefernceNo(objAssetSaleBean.getCompanyCode(), journalNumber);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		String asset_account_code="";
		String acc_depr_code="";
		// To get the account code for the asset
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(AssetSaleQueryUtil.GET_ASSET_ACCOUNT_CODE, new Object[] {objAssetSaleBean.getAssetCode()});
		for (Map<String, Object> row : rows) {
			asset_account_code=((String) row.get("account_code"));
			acc_depr_code=((String) row.get("acc_depreciation_code"));
		}
		
		// to get asset initial cost
		double sInitialAssetValue=0.0;
		List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(AssetSaleQueryUtil.GET_ASSET_INITIAL_COST, new Object[] {objAssetSaleBean.getAssetCode()});
		for (Map<String, Object> row : rows1) {
			sInitialAssetValue=((BigDecimal) row.get("total_bc_amount")).doubleValue();
		}
		
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
		String sCurrentdate = sdf.format(new Date());
		jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER, new Object[] { journalNumber, sCurrentdate,
				"ASSET SCRAP"+objAssetSaleBean.getAssetCode(), userDetails.getUserId(),objAssetSaleBean.getCompanyCode(), sRefNo });
		int iJvDtlCount=1;
	
		if(objAssetSaleBean.getCurrentValue() == 0){
			iSuccess =jdbcTemplate.update(
					JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
					new Object[] { journalNumber, acc_depr_code, "USD", 1.0,
							sInitialAssetValue, 0, "ASSET SCRAP "+objAssetSaleBean.getAssetCode(), null, null, null, null,
							acc_depr_code.substring(0, 4), sInitialAssetValue, 0, iJvDtlCount, null, null, null, null, null,
							null, null, null, objAssetSaleBean.getCompanyCode(), null, null, null, null, sRefNo,objAssetSaleBean.getAssetCode() });
			iJvDtlCount++;
			
			iSuccess =jdbcTemplate.update(
					JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
					new Object[] { journalNumber, asset_account_code, "USD", 1.0,
							0,sInitialAssetValue,"ASSET SCRAP "+objAssetSaleBean.getAssetCode(), null, null, null, null,
							asset_account_code.substring(0, 4),0, sInitialAssetValue,  iJvDtlCount, null, null, null, null, null,
							null, null, null, objAssetSaleBean.getCompanyCode(), null, null, null, null, sRefNo,objAssetSaleBean.getAssetCode() });
			iJvDtlCount++;
			
		}else{
			iSuccess =jdbcTemplate.update(
					JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
					new Object[] { journalNumber, acc_depr_code, "USD", 1.0,
							(sInitialAssetValue - objAssetSaleBean.getCurrentValue()), 0, "ASSET SCRAP "+objAssetSaleBean.getAssetCode(), null, null, null, null,
							acc_depr_code.substring(0, 4), (sInitialAssetValue -objAssetSaleBean.getCurrentValue()), 0, iJvDtlCount, null, null, null, null, null,
							null, null, null, objAssetSaleBean.getCompanyCode(), null, null, null, null, sRefNo,objAssetSaleBean.getAssetCode() });
			iJvDtlCount++;
			
			iSuccess =jdbcTemplate.update(
					JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
					new Object[] { journalNumber, AccountsConstants.LOSS_OF_SALE, "USD", 1.0,
							objAssetSaleBean.getCurrentValue(), 0, "ASSET SCRAP "+objAssetSaleBean.getAssetCode(), null, null, null, null,
							AccountsConstants.LOSS_OF_SALE.substring(0, 4), objAssetSaleBean.getCurrentValue(), 0, iJvDtlCount, null, null, null, null, null,
							null, null, null, objAssetSaleBean.getCompanyCode(), null, null, null, null, sRefNo,objAssetSaleBean.getAssetCode() });
			iJvDtlCount++;
			
			iSuccess =jdbcTemplate.update(
					JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
					new Object[] { journalNumber, asset_account_code, "USD", 1.0,
							0,sInitialAssetValue,"ASSET SCRAP "+objAssetSaleBean.getAssetCode(), null, null, null, null,
							asset_account_code.substring(0, 4),0, sInitialAssetValue,  iJvDtlCount, null, null, null, null, null,
							null, null, null, objAssetSaleBean.getCompanyCode(), null, null, null, null, sRefNo,objAssetSaleBean.getAssetCode() });
			iJvDtlCount++;
			
		}
		
		iSuccess =jdbcTemplate.update(AssetSaleQueryUtil.UPDATE_JV_NO_ASSET_SCRAP,new Object[]{
				journalNumber,objAssetSaleBean.getAssetCode()
		});
		return iSuccess;
	}

	@Override
	public List<AssetSaleBean> getAssetScrapList() {
		List<AssetSaleBean> lAssetScrapList = new ArrayList<AssetSaleBean>();
		try {
			lAssetScrapList = jdbcTemplate.query(AssetSaleQueryUtil.GET_ASSET_SCRAP_LIST,new BeanPropertyRowMapper<AssetSaleBean>(AssetSaleBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getItemCategory", e);
		}
		return lAssetScrapList;
	}
	
}
