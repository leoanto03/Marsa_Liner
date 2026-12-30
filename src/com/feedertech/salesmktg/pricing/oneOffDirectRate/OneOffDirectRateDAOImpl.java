package com.feedertech.salesmktg.pricing.oneOffDirectRate;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.master.user.UserDetail;

@Repository
public class OneOffDirectRateDAOImpl implements OneOffDirectRateDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	AuditLogDAO auditlogDao;

	@Value("${report.export.files.absolutePath}")
	private String absPath;
	
	@Override
	public List getCustomerList(String customerName) {
		// TODO Auto-generated method stub
		List<OneOffDirectRateBean> customerBean = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(OneOffDirectRateQueryUtil.get_Customer_Catgo, new Object[] { customerName });
			for (Map row : rows) {
				OneOffDirectRateBean bean = new OneOffDirectRateBean();
				bean.setCustCategory((String) row.get("mlo_category"));
				bean.setId((String) row.get("MLO_CODE"));
				bean.setText((String) row.get("mlo_name"));
				bean.setCustomerName((String) row.get("mlo_name"));
				customerBean.add(bean);
			}
		} catch (DataAccessException e) {
			// LOGGER.error("Error in ", e);

		}
		return customerBean;
	}

	@Override
	public OneOffDirectRateBean add(OneOffDirectRateBean oneOff, String userId) throws Exception {
		// TODO Auto-generated method stub
		OneOffDirectRateBean bean = new OneOffDirectRateBean();
		String oneoffno = "";
		String cntrsize = oneOff.getConSize();
		String ladentype = oneOff.getLadenType();

		try {

			oneoffno = jdbcTemplate.queryForObject(OneOffDirectRateQueryUtil.getIDAutoIncrement, String.class);

			jdbcTemplate.update(OneOffDirectRateQueryUtil.INSERT_HDR, oneoffno, oneOff.getCustomerName(), oneOff.getCustCategory(), oneOff.getVessel(), oneOff.getVoyage(),
					oneOff.getPoliso(), oneOff.getPodiso(), oneOff.getPol(), oneOff.getPod(), oneOff.getSailingDate(), oneOff.getvTues(), oneOff.getType(), oneOff.getConType(),
					cntrsize, ladentype, oneOff.getShipment(), oneOff.getUtilization(), userId);

			List<OneOffDirectRateDtlBean> alDetailList = oneOff.getOneOffDetail();

			for (OneOffDirectRateDtlBean objdf : alDetailList) {
				String query = "select * from sp_add_one_off_rate('" + oneoffno + "', '" + objdf.getRateType() + "', '" + objdf.getSlotRate() + "','" + objdf.getEwri() + "','" + objdf.getBaf() + "','" +   objdf.getTotal() + "','"
						+ cntrsize + "','" + ladentype + "','" + objdf.getConttypevalue() + "')";

				jdbcTemplate.queryForList(query);
			}
			bean.setSuccess(true);
			bean.setOdrId(oneoffno);

		} catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
		}

		return bean;
	}

	@Override
	public List<OneOffDirectRateBean> getCustomerList(int limit, int offset) {
		// TODO Auto-generated method stub
		List<OneOffDirectRateBean> list = new ArrayList<>();
		try {
			list = jdbcTemplate.query(OneOffDirectRateQueryUtil.list, new BeanPropertyRowMapper<>(OneOffDirectRateBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			auditlogDao.auditLogForInsertList("","F3716","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public OneOffDirectRateBean getEdit(String odrId) {
		// TODO Auto-generated method stub
		OneOffDirectRateBean objBean = new OneOffDirectRateBean();
		try {
			objBean = jdbcTemplate.queryForObject(OneOffDirectRateQueryUtil.Edit_HDR, new Object[] { odrId }, new BeanPropertyRowMapper<>(OneOffDirectRateBean.class));
			objBean.setlOneOffBean(jdbcTemplate.query(OneOffDirectRateQueryUtil.EDIT_DTL, new Object[] { odrId },
					new BeanPropertyRowMapper<>(OneOffDirectRateDtlBean.class)));
			objBean.setFiles(fetchFileName(odrId));
			objBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objBean;
	}
	
	@Override
	public OneOffDirectRateBean getViewdraft(String odrId) {
		// TODO Auto-generated method stub
		OneOffDirectRateBean objBean = new OneOffDirectRateBean();
		try {
			objBean = jdbcTemplate.queryForObject(OneOffDirectRateQueryUtil.Edit_viewHDR, new Object[] { odrId }, new BeanPropertyRowMapper<>(OneOffDirectRateBean.class));
			objBean.setlOneOffBean(jdbcTemplate.query(OneOffDirectRateQueryUtil.EDIT_DTL, new Object[] { odrId },
					new BeanPropertyRowMapper<>(OneOffDirectRateDtlBean.class)));
			objBean.setFiles(fetchFileName(odrId));
			objBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objBean;
	}

	@Override
	public OneOffDirectRateBean update(OneOffDirectRateBean oneOff, String userId) throws Exception {
		// TODO Auto-generated method stub
		OneOffDirectRateBean bean = new OneOffDirectRateBean();
		String oneoffno = "";
		String cntrsize = oneOff.getConSize();
		String ladentype = oneOff.getLadenType();

		try {

			oneoffno = oneOff.getOdrId();
			jdbcTemplate.update(OneOffDirectRateQueryUtil.update_HDR, oneOff.getCustomerName(), oneOff.getCustCategory(), oneOff.getVessel(), oneOff.getVoyage(),
					oneOff.getPoliso(), oneOff.getPodiso(), oneOff.getPol(), oneOff.getPod(), oneOff.getSailingDate(), oneOff.getvTues(), oneOff.getType(), oneOff.getConType(),
					cntrsize, ladentype, oneOff.getShipment(), oneOff.getUtilization(), userId, oneoffno);
			
			jdbcTemplate.update(OneOffDirectRateQueryUtil.delete_DTL, oneoffno);

			for (OneOffDirectRateDtlBean objdf : oneOff.getOneOffDetail()) {

				String query = "select * from sp_add_one_off_rate('" + oneoffno + "', '" + objdf.getRateType() + "', '" + objdf.getSlotRate() + "','" + objdf.getEwri() + "','" + objdf.getBaf() + "','" +   objdf.getTotal() + "','"
						+ cntrsize + "','" + ladentype + "','" + objdf.getConttypevalue() + "')";
				jdbcTemplate.queryForList(query);
			}

			bean.setOdrId(oneoffno);
			bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
		}
		return bean;
	}
	
	@Override
	public OneOffDirectRateBean updatedraft(OneOffDirectRateBean oneOff) throws Exception {
		// TODO Auto-generated method stub
		OneOffDirectRateBean bean = new OneOffDirectRateBean();
		String oneoffno = "";
		String cntrsize = oneOff.getConSize();
		String ladentype = oneOff.getLadenType();
		String statusdraft="YES";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();

			oneoffno = oneOff.getOdrId();
			oneOff.setSenddraft(statusdraft);
			//if(oneOff.getStatus()=="S"){
			jdbcTemplate.update(OneOffDirectRateQueryUtil.update_HDRdraft, oneOff.getCustomerName(), oneOff.getCustCategory(), oneOff.getVessel(), oneOff.getVoyage(),
					oneOff.getPoliso(), oneOff.getPodiso(), oneOff.getPol(), oneOff.getPod(), oneOff.getSailingDate(), oneOff.getvTues(), oneOff.getType(), oneOff.getConType(),
					cntrsize, ladentype, oneOff.getShipment(), oneOff.getUtilization(), userId,oneOff.getMailcontent(),oneOff.getStatus(),oneOff.getSenddraft(),oneoffno);
			//}else{
				/*jdbcTemplate.update(OneOffDirectRateQueryUtil.update_HDRdraftM, oneOff.getCustomerName(), oneOff.getCustCategory(), oneOff.getVessel(), oneOff.getVoyage(),
						oneOff.getPoliso(), oneOff.getPodiso(), oneOff.getPol(), oneOff.getPod(), oneOff.getSailingDate(), oneOff.getvTues(), oneOff.getType(), oneOff.getConType(),
						cntrsize, ladentype, oneOff.getShipment(), oneOff.getUtilization(), userId,oneOff.getContent(),oneOff.getStatus(),oneoffno);*/
			//}
			jdbcTemplate.update(OneOffDirectRateQueryUtil.delete_DTL, oneoffno);

			for (OneOffDirectRateDtlBean objdf : oneOff.getOneOffDetail()) {

				String query = "select * from sp_add_one_off_rate('" + oneoffno + "', '" + objdf.getRateType() + "', '" + objdf.getSlotRate() + "','" + objdf.getEwri() + "','" + objdf.getBaf() + "','" +   objdf.getTotal() + "','"
						+ cntrsize + "','" + ladentype + "','" + objdf.getConttypevalue() + "')";
				jdbcTemplate.queryForList(query);
			}

			bean.setOdrId(oneoffno);
			bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
		}
		return bean;
	}
	
	@Override
	public String getcustomername(String customerName){
		String customer="";
		try {
			customer=jdbcTemplate.queryForObject(OneOffDirectRateQueryUtil.getcustomer_name, new Object[] { customerName },String.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return customer;
		
	}
	
	@Override
	public String getemail(String userId){
		String customer="";
		try {
			customer=jdbcTemplate.queryForObject(OneOffDirectRateQueryUtil.getemailid, new Object[] { userId },String.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return customer;
		
	}
	
	@Override
	public OneOffDirectRateBean updateapprove(OneOffDirectRateBean oneOff) throws Exception {
		// TODO Auto-generated method stub
		OneOffDirectRateBean bean = new OneOffDirectRateBean();
		String oneoffno = "";
		String cntrsize = oneOff.getConSize();
		String ladentype = oneOff.getLadenType();
		String statusdraft="A";

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();

			oneoffno = oneOff.getOdrId();
			oneOff.setStatusdraft(statusdraft);
			//if(oneOff.getStatus()=="S"){
			jdbcTemplate.update(OneOffDirectRateQueryUtil.update_HDRapprovedraft, oneOff.getCustomerName(), oneOff.getCustCategory(), oneOff.getVessel(), oneOff.getVoyage(),
					oneOff.getPoliso(), oneOff.getPodiso(), oneOff.getPol(), oneOff.getPod(), oneOff.getSailingDate(), oneOff.getvTues(), oneOff.getType(), oneOff.getConType(),
					cntrsize, ladentype, oneOff.getShipment(), oneOff.getUtilization(), userId,oneOff.getMailcontent(),oneOff.getStatus(),oneOff.getRemarks(),userId,oneOff.getStatusdraft(),oneoffno);
			//}else{
				/*jdbcTemplate.update(OneOffDirectRateQueryUtil.update_HDRapprovedraftM, oneOff.getCustomerName(), oneOff.getCustCategory(), oneOff.getVessel(), oneOff.getVoyage(),
						oneOff.getPoliso(), oneOff.getPodiso(), oneOff.getPol(), oneOff.getPod(), oneOff.getSailingDate(), oneOff.getvTues(), oneOff.getType(), oneOff.getConType(),
						cntrsize, ladentype, oneOff.getShipment(), oneOff.getUtilization(), userId,oneOff.getContent(),oneOff.getStatus(),oneOff.getRemarks(),userId,oneOff.getStatusdraft(),oneoffno);*/
			//}
			jdbcTemplate.update(OneOffDirectRateQueryUtil.delete_DTL, oneoffno);

			for (OneOffDirectRateDtlBean objdf : oneOff.getOneOffDetail()) {

				String query = "select * from sp_add_one_off_rate('" + oneoffno + "', '" + objdf.getRateType() + "', '" + objdf.getSlotRate() + "','" + objdf.getEwri() + "','" + objdf.getBaf() + "','" +   objdf.getTotal() + "','"
						+ cntrsize + "','" + ladentype + "','" + objdf.getConttypevalue() + "')";
				jdbcTemplate.queryForList(query);
			}

			bean.setOdrId(oneoffno);
			bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
		}
		return bean;
	}
	
	@Override
	public OneOffDirectRateBean updatereject(OneOffDirectRateBean oneOff) throws Exception {
		// TODO Auto-generated method stub
		OneOffDirectRateBean bean = new OneOffDirectRateBean();
		String oneoffno = "";
		String cntrsize = oneOff.getConSize();
		String ladentype = oneOff.getLadenType();
		String statusdraft="R";

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();

			oneoffno = oneOff.getOdrId();
			oneOff.setStatusdraft(statusdraft);
		//	if(oneOff.getStatus()=="S"){
			jdbcTemplate.update(OneOffDirectRateQueryUtil.update_HDRrejectdraft, oneOff.getCustomerName(), oneOff.getCustCategory(), oneOff.getVessel(), oneOff.getVoyage(),
					oneOff.getPoliso(), oneOff.getPodiso(), oneOff.getPol(), oneOff.getPod(), oneOff.getSailingDate(), oneOff.getvTues(), oneOff.getType(), oneOff.getConType(),
					cntrsize, ladentype, oneOff.getShipment(), oneOff.getUtilization(), userId,oneOff.getMailcontent(),oneOff.getStatus(),oneOff.getRemarks(),userId,oneOff.getStatusdraft(),oneoffno);
		//	}else{
	/*			jdbcTemplate.update(OneOffDirectRateQueryUtil.update_HDRrejectdraftM, oneOff.getCustomerName(), oneOff.getCustCategory(), oneOff.getVessel(), oneOff.getVoyage(),
						oneOff.getPoliso(), oneOff.getPodiso(), oneOff.getPol(), oneOff.getPod(), oneOff.getSailingDate(), oneOff.getvTues(), oneOff.getType(), oneOff.getConType(),
						cntrsize, ladentype, oneOff.getShipment(), oneOff.getUtilization(), userId,oneOff.getContent(),oneOff.getStatus(),oneOff.getRemarks(),userId,oneOff.getStatusdraft(),oneoffno);*/
		//	}
			jdbcTemplate.update(OneOffDirectRateQueryUtil.delete_DTL, oneoffno);

			for (OneOffDirectRateDtlBean objdf : oneOff.getOneOffDetail()) {

				String query = "select * from sp_add_one_off_rate('" + oneoffno + "', '" + objdf.getRateType() + "', '" + objdf.getSlotRate() + "','" + objdf.getEwri() + "','" + objdf.getBaf() + "','" +   objdf.getTotal() + "','"
						+ cntrsize + "','" + ladentype + "','" + objdf.getConttypevalue() + "')";
				jdbcTemplate.queryForList(query);
			}

			bean.setOdrId(oneoffno);
			bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
		}
		return bean;
	}

	@Override
	public boolean delete(String oneOff) {
		// TODO Auto-generated method stub
		boolean isdeleted = false;

		try {
			deleteSavedFiles(oneOff);
			jdbcTemplate.update(OneOffDirectRateQueryUtil.delete_Files, oneOff);
			jdbcTemplate.update(OneOffDirectRateQueryUtil.delete_DTL, oneOff);
			jdbcTemplate.update(OneOffDirectRateQueryUtil.delete_HDR, oneOff);
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isdeleted;
	}

	@Override
	public List getPortByIso(String portIso) {
		List<OneOffDirectRateBean> portl = new ArrayList<>();
		List<Map<String, Object>> portList = new ArrayList<>();
		try {
			portList = jdbcTemplate.queryForList(OneOffDirectRateQueryUtil.GET_PORT_BY_ISO, new Object[] { portIso });

			for (Map row : portList) {

				OneOffDirectRateBean bean = new OneOffDirectRateBean();
				bean.setId(row.get("id").toString());
				bean.setText(row.get("text").toString());
				portl.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return portl;
	}

	@Override
	public OneOffDirectRateBean getSailingDate(String port, String voyage) {
		// TODO Auto-generated method stub
		OneOffDirectRateBean bean = new OneOffDirectRateBean();
		String sailingDate = "";

		try {
			sailingDate = jdbcTemplate.queryForObject(OneOffDirectRateQueryUtil.get_sailing_date, new Object[] { voyage, port }, String.class);
			bean.setSailingDate(sailingDate);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public void insertFiles(String odrId, String filename, String path) {
		// TODO Auto-generated method stub
		try {
			jdbcTemplate.update(OneOffDirectRateQueryUtil.INSERT_FILES, new Object[] { odrId, filename, path });
		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
	}

	private List<OneOffDirectRateBean> fetchFileName(String odrId) {
		List<OneOffDirectRateBean> quotCharges = new ArrayList<>();
		try {
			String filepath = absPath+"ONEOFFDIRECTRATE/"+ odrId;
			File folder = new File(filepath);
			if (folder.listFiles() != null) {
				for (File fileEntry : folder.listFiles()) {
					if (fileEntry.isDirectory()) {

					} else {
						OneOffDirectRateBean bean = new OneOffDirectRateBean();
						bean.setFilename(fileEntry.getName());
						bean.setOdrId(odrId);
						quotCharges.add(bean);

					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}
	
	public void deleteSavedFiles(String odrId) {
		try {
			String filepath = absPath+"ONEOFFDIRECTRATE/"+ odrId;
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
	public List<OneOffDirectRateBean> getPortISoCodeList() {
		// TODO Auto-generated method stub
		List<OneOffDirectRateBean> portl = new ArrayList<>();
		List<Map<String, Object>> portList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			if(userDetails.getUserPortStr().equals("''")) {
				userDetails.setUserPortStr("");
			}
			if (userDetails.getUserPortStr() != null && !userDetails.getUserPortStr().isEmpty() && userDetails.getUserPortStr() != "" && !userDetails.getUserId().equals("M001")) {
				String query = "select distinct port_iso_code as id,port_iso_code as text from port_master where port_status='Y' and port_code in (" + userDetails.getUserPortStr()
						+ " )  order by 1";
				portList = jdbcTemplate.queryForList(query);
			} else {
				portList = jdbcTemplate.queryForList(OneOffDirectRateQueryUtil.GET_PORT_ISO);
			}
			for (Map row : portList) {

				OneOffDirectRateBean bean = new OneOffDirectRateBean();
				bean.setId(row.get("id").toString());
				bean.setText(row.get("text").toString());
				portl.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return portl;
	}

	@Override
	public String getccmail(String odrid) {
		String  getuserid="";
		
		try {
			getuserid=jdbcTemplate.queryForObject(OneOffDirectRateQueryUtil.getempold, new Object[] {odrid},String.class);

		}catch(Exception e) {
			e.printStackTrace();
			
		}
		return getuserid;
	}

	@Override
	public String getccmodifymail(String odrId) {

		String getusermodifyid = "";
		String empid = "";
		try {
			empid = jdbcTemplate.queryForObject(OneOffDirectRateQueryUtil.getmodifyid, new Object[] { odrId }, String.class);
			if (empid != null && empid != "") {
				getusermodifyid = jdbcTemplate.queryForObject(OneOffDirectRateQueryUtil.getempomodifyld, new Object[] { empid }, String.class);
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return getusermodifyid;
	}

}
