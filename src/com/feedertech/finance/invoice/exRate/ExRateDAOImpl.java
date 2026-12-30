package com.feedertech.finance.invoice.exRate;

import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class ExRateDAOImpl implements ExRateDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Value("${report.export.files.absolutePath}")
	private String exratePath;

	@Override
	public List<SelectivityBean> getVoyageListNew() {
		List<SelectivityBean> SelectivityBean = new ArrayList<>();
		try {
			SelectivityBean = jdbcTemplate.query(ExRateQueryUtil.GET_VOYAGE_LIST_NEW, new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (Exception e) {
			e.printStackTrace();

		}
		return SelectivityBean;
	}
	
	
	@Override
	public List<SelectivityBean> getPayerList() {
		List<SelectivityBean> SelectivityBean = new ArrayList<>();
		try {
			SelectivityBean = jdbcTemplate.query(ExRateQueryUtil.GET_PAYER_LIST_NEW, new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (Exception e) {
			e.printStackTrace();

		}
		return SelectivityBean;
	}

	@Override
	public List<ExRateListBean> getQuotation() {
		List<ExRateListBean> lQuotationBean = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ExRateQueryUtil.GET_QUOTATION);
			for (Map row : rows) {
				ExRateListBean bean = new ExRateListBean();
				bean.setId((String) row.get("quotationNo"));
				bean.setText((String) row.get("quotationNo"));
				bean.setQuotation((String) row.get("quotationNo"));
				lQuotationBean.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lQuotationBean;
	}

	@Transactional
	@Override
	public ExRateResultBean add(ExRateListBean excbean) {
		ExRateResultBean bean = new ExRateResultBean();
		bean.setSuccess(false);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			jdbcTemplate.queryForObject(ExRateQueryUtil.getDgIdAutoIncrement, String.class);
			excbean.setDfID(jdbcTemplate.queryForObject(ExRateQueryUtil.getDgIdAutoIncrement, String.class));
			int iTemp = jdbcTemplate.update(ExRateQueryUtil.INSERT_HDR, excbean.getDfID(), excbean.getQuotation(), excbean.getDescription(), excbean.getVoyage(), excbean.getpayercode(),
					excbean.getCurrency(), excbean.getcustomercode(), excbean.getExamount(), excbean.getTotalTCAmount(), excbean.getTotalBCAmount(), "Waiting",userDetails.getUserId());
			if (iTemp > 0) {
				bean.setSuccess(savedetail(excbean, excbean.getDfID()));
				bean.setDfId(excbean.getDfID());
			}
		} catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
		}

		return bean;
	}

	public boolean savedetail(ExRateListBean excbean, String Id) {
		try {
			List<ExRateListDtlBean> alDetailList = excbean.getExcDetail();
			for (ExRateListDtlBean objLpoDetailBean : alDetailList) {
				jdbcTemplate.update(ExRateQueryUtil.INSERT_DTL, Id, objLpoDetailBean.getAcchead(), objLpoDetailBean.getShortDetail(), objLpoDetailBean.getTcAmount(),
						objLpoDetailBean.getBcAmount());
			}
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}

	@Override
	public List<ExRateListBean> getlist(int limit, int offset) {
		List<ExRateListBean> list = new ArrayList<>();
		try {
			list = jdbcTemplate.query(ExRateQueryUtil.List, new BeanPropertyRowMapper<>(ExRateListBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public ExRateListBean getEdit(String dfID) throws CustomException {
		ExRateListBean objExListBean = new ExRateListBean();
		try {
			objExListBean = getExHeaderDetail(dfID);
			ArrayList<ExRateListDtlBean> lDetailList = new ArrayList<>();
			lDetailList = (ArrayList<ExRateListDtlBean>) getExDetailList(dfID);
			objExListBean.setExcDetail(lDetailList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objExListBean;
	}

	private List<ExRateListDtlBean> getExDetailList(String dfID) throws CustomException {
		List<ExRateListDtlBean> dtlDataList = new ArrayList<>();
		try {
			dtlDataList = jdbcTemplate.query(ExRateQueryUtil.GET_EX_DTL, new Object[] { dfID }, new BeanPropertyRowMapper<>(ExRateListDtlBean.class));
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException("Error in Get Account Head Master");
		}
		return dtlDataList;
	}

	private ExRateListBean getExHeaderDetail(String dfID) throws CustomException {
		ExRateListBean objExRateListBean = new ExRateListBean();
		List<ExRateListBean> fileList = new ArrayList<>();
		try {
			objExRateListBean = jdbcTemplate.queryForObject(ExRateQueryUtil.GET_EX_HDR, new Object[] { dfID }, new BeanPropertyRowMapper<>(ExRateListBean.class));
			fileList = jdbcTemplate.query(ExRateQueryUtil.getFileList, new Object[] { dfID },new BeanPropertyRowMapper<>(ExRateListBean.class));
			objExRateListBean.setFileList(fileList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objExRateListBean;
	}

	@Override
	public boolean delete(String dfID) {
		boolean isdeleted = false;
		try {
			jdbcTemplate.update(ExRateQueryUtil.delete_DTL, dfID);
		    jdbcTemplate.update(ExRateQueryUtil.delete_file, dfID);
		    deleteSavedFile(dfID);
			jdbcTemplate.update(ExRateQueryUtil.delete_HDR, dfID);
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isdeleted;
	}

	@Transactional
	@Override
	public ExRateResultBean update(ExRateListBean excbean) {
		ExRateResultBean bean = new ExRateResultBean();
		bean.setSuccess(false);
		try {
			jdbcTemplate.update(ExRateQueryUtil.UPDATE_HDR, excbean.getQuotation(), excbean.getDescription(), excbean.getVoyage(), excbean.getpayercode(), excbean.getCurrency(),
					excbean.getcustomercode(), excbean.getExamount(), excbean.getTotalTCAmount(), excbean.getTotalBCAmount(), excbean.getDfID());
			jdbcTemplate.update(ExRateQueryUtil.delete_DTL, excbean.getDfID());
			bean.setSuccess(savedetail(excbean, excbean.getDfID()));
			bean.setDfId(excbean.getDfID());
		} catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
		}
		return bean;
	}

	@Override
	public List<ExRateListBean> getDeadCode(String quotation) throws CustomException {
		ArrayList<ExRateListBean> supplierCurList = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ExRateQueryUtil.sGetSupplierCurrRate, new Object[] { quotation });
			for (Map row : rows) {
				ExRateListBean objListBean = new ExRateListBean();
				objListBean.setCurrency((String) row.get("currency"));
				objListBean.setVoyage((String) row.get("voyage"));
				objListBean.setpayercode((String) row.get("payercode"));
				objListBean.setExamount(((BigDecimal) row.get("examount")).doubleValue());
				objListBean.setcustomercode((String) row.get("customercode"));

				supplierCurList.add(objListBean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return supplierCurList;
	}

	@Override
	public ExRateResultBean approve(ExRateListBean excbean) {
		ExRateResultBean bean = new ExRateResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		bean.setSuccess(false);
		try {
			jdbcTemplate.update(ExRateQueryUtil.APPROVE_HDR, excbean.getRemarks(), "Approved", userId, excbean.getDfID());
			bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
		}

		return bean;
	}

	@Override
	public ExRateResultBean reject(ExRateListBean excbean) {
		ExRateResultBean bean = new ExRateResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		bean.setSuccess(false);
		try {
			jdbcTemplate.update(ExRateQueryUtil.REJECT_HDR, excbean.getRemarks(), "Rejected", userDetails.getUserId(), excbean.getDfID());
			bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
		}
		return bean;
	}
	
	@Override
	public void insertFiles(String code, String filename, String path) {
		try {
			jdbcTemplate.update(ExRateQueryUtil.INSERT_FILES, new Object[] { code, filename, path });
		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}

	}
	
	@Override
	public boolean deletefile(ExRateListBean objcustomer) {
		// TODO Auto-generated method stub
		boolean isdeleted = false;

		try {
			deleteSavedFiles(objcustomer.getDfID(),objcustomer.getFilename());
			jdbcTemplate.update(ExRateQueryUtil.delete_Files, objcustomer.getDfID(),objcustomer.getFilename());
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isdeleted;
	}
	
	//Delete an particular file in the folder
	public void deleteSavedFiles(String dfID,String filename) {
		try {
			
			String filepath = exratePath+"Exrate/" +dfID;
			String path = filepath+"/"+filename;
			File folder = new File(filepath);
			if (folder.listFiles() != null) {
				for (File fileEntry : folder.listFiles()) {
					if (fileEntry.getPath().equalsIgnoreCase(path)) {
						fileEntry.delete();
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	//Delete folder
	public void deleteSavedFile(String dfID) {
		try {
			String filepath = exratePath+"Exrate/" +dfID;
			File folder = new File(filepath);
			if (folder.listFiles() != null) {
				for (File fileEntry : folder.listFiles()) {
					if (fileEntry.isDirectory()) {

					} else {
						fileEntry.delete();
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public ExRateListBean getViewDetails(String dfID) {
		// TODO Auto-generated method stub
		ExRateListBean objExListBean = new ExRateListBean();
		try {
			objExListBean = getExHeaderDetail(dfID);
			ArrayList<ExRateListDtlBean> lDetailList = new ArrayList<>();
			lDetailList = (ArrayList<ExRateListDtlBean>) getExDetailList(dfID);
			objExListBean.setExcDetail(lDetailList);

		} catch (Exception e) {
			e.printStackTrace();
			// LOGGER.error("Error in Get lSubAccountList List", e);
		}

		return objExListBean;
	}


}
