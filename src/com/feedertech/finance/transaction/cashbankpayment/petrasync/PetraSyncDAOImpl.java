package com.feedertech.finance.transaction.cashbankpayment.petrasync;

import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CustomException;

@Repository
public class PetraSyncDAOImpl implements PetraSyncDAO {

	@Autowired
	DataSource dataSource;

	@Override
	public List<PetraSyncBean> getSyncList(String paymentType) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if ("B".equals(paymentType) || "C".equals(paymentType)) {
				return jdbcTemplate.query(PetraSyncQueryUtil.GET_SYNC_LIST_BY_TYPE, new Object[] { paymentType },
						new BeanPropertyRowMapper<>(PetraSyncBean.class));
			}
			return jdbcTemplate.query(PetraSyncQueryUtil.GET_SYNC_LIST, new BeanPropertyRowMapper<>(PetraSyncBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
			throw new CustomException();
		}
	}

	@Override
	public PetraSyncBean getSyncRow(String voucherNo) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<PetraSyncBean> rows = jdbcTemplate.query(PetraSyncQueryUtil.GET_SYNC_ROW, new Object[] { voucherNo },
					new BeanPropertyRowMapper<>(PetraSyncBean.class));
			return rows.isEmpty() ? null : rows.get(0);
		} catch (DataAccessException e) {
			e.printStackTrace();
			throw new CustomException();
		}
	}

	@Override
	public PetraSyncBean syncVoucher(String voucherNo, String userId) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			// The function records its own outcome (cbp_petra_sync_status / _log) and returns it.
			jdbcTemplate.queryForList(PetraSyncQueryUtil.SYNC_VOUCHER, voucherNo, userId);
			return getSyncRow(voucherNo);
		} catch (DataAccessException e) {
			e.printStackTrace();
			throw new CustomException();
		}
	}

	@Override
	public String getSyncedPetraVoucherNo(String voucherNo) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<String> rows = jdbcTemplate.queryForList(PetraSyncQueryUtil.GET_SYNCED_PETRA_VOUCHER, String.class, voucherNo);
			return rows.isEmpty() ? null : rows.get(0);
		} catch (DataAccessException e) {
			e.printStackTrace();
			throw new CustomException();
		}
	}

	@Override
	public List<PetraFileBean> getPendingFiles(String voucherNo, String petraVoucherNo) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			return jdbcTemplate.query(PetraSyncQueryUtil.GET_PENDING_FILES, new Object[] { voucherNo, petraVoucherNo },
					new BeanPropertyRowMapper<>(PetraFileBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
			throw new CustomException();
		}
	}

	@Override
	public void recordFileResult(PetraFileBean file, String voucherNo, String petraVoucherNo, String status,
			String message, String userId) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(PetraSyncQueryUtil.RECORD_FILE_RESULT, file.getSeqNo(), voucherNo, petraVoucherNo,
					file.getFileName(), status, message, userId);
		} catch (DataAccessException e) {
			e.printStackTrace();
			throw new CustomException();
		}
	}
}
