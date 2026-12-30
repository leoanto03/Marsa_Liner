package com.feedertech.master.serviceProfileNew;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.finance.controlscreen.vendormaster.VendorMasterQueryUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class ServiceProDAOImpl implements ServiceProDAO {

	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	@Value("${report.export.files.absolutePath}")
	private String servicefilePath;

	@Override
	public ServiceProfileResultBean insertServiceProfile(ServiceProBean bean) {
		ServiceProfileResultBean resultbean = new ServiceProfileResultBean();
		try {
			// Get max sl_no
			Integer maxSlNo = jdbcTemplate.queryForObject("SELECT COALESCE(MAX(sl_no), 0) FROM service_profile",
					Integer.class);
			int newSlNo = (maxSlNo != null ? maxSlNo : 0) + 1;

			int k = jdbcTemplate.update(ServiceProQueryUtil.INSERT_SERVICE_PROFILE, newSlNo, bean.getService(),
					bean.getFrequency(), bean.getGfsOwnOrJv(), bean.getVesselOperator(), bean.getNoOfVessels(),
					bean.getVessels(), bean.getNominalCapacity(), bean.getEffectiveCapacityTeu(),
					bean.getPortRotation());

			if (k > 0) {
				resultbean.setSuccess(true);
				resultbean.setServiceCode(bean.getService());
			} else {
				resultbean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return resultbean;
	}

	@Override
	public void saveServiceProfiles(List<ServiceProBean> serviceList) {
		// TODO Auto-generated method stub

	}

	@Override
	public String getServiceProfileExists(List<ServiceProBean> serviceList) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String updateServiceProfiles(List<ServiceProBean> serviceList) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String checkAndInsertProfiles(List<ServiceProBean> profileList) {
		try {
			String highestCode = getHighestServiceCode(); // for generating sl_no
			int nextNumber = Integer.parseInt(highestCode) + 1;

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String createdBy = userDetails.getUserId();

			for (ServiceProBean profile : profileList) {
				// Check if service already exists
				String checkSql = "SELECT COUNT(*) FROM service_profile WHERE service = ?";
				Integer count = jdbcTemplate.queryForObject(checkSql, new Object[] { profile.getService() },
						Integer.class);

				if (count != null && count > 0) {
					// 🔁 Update existing record
					String updateSql = "UPDATE service_profile SET frequency = ?, gfs_own_or_jv = ?, vessel_operator = ?, "
							+ "no_of_vessels = ?, vessels = ?, nominal_capacity = ?, effective_capacity_teu = ?, "
							+ "port_rotation = ? WHERE service = ?";

					jdbcTemplate.update(updateSql, profile.getFrequency(), profile.getGfsOwnOrJv(),
							profile.getVesselOperator(), profile.getNoOfVessels(), profile.getVessels(),
							profile.getNominalCapacity(), profile.getEffectiveCapacityTeu(), profile.getPortRotation(),
							profile.getService() // WHERE clause
					);

				} else {
					// ➕ Insert new record
					jdbcTemplate.update(ServiceProQueryUtil.INSERT_SERVICE_PROFILE, nextNumber++, profile.getService(),
							profile.getFrequency(), profile.getGfsOwnOrJv(), profile.getVesselOperator(),
							profile.getNoOfVessels(), profile.getVessels(), profile.getNominalCapacity(),
							profile.getEffectiveCapacityTeu(), profile.getPortRotation());
				}
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		return "Insert/Update complete";
	}

	@Override
	public String updateProfiles(List<ServiceProBean> profileList) {
		String msg = "";

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String createdBy = userDetails.getUserId();

		for (int i = 0; i < profileList.size(); i++) {
			ServiceProBean profile = profileList.get(i);

			Object[] params = new Object[] { profile.getService() };
			int count = jdbcTemplate.queryForObject(ServiceProQueryUtil.CHECK_SERVICE_EXISTS_COUNT, params,
					Integer.class);

			if (count != 0) {
				String serviceCode = jdbcTemplate.queryForObject(ServiceProQueryUtil.GET_SERVICE_CODE, params,
						String.class);
				jdbcTemplate.update(ServiceProQueryUtil.UPDATE_SERVICE_PROFILE, profile.getFrequency(),
						profile.getGfsOwnOrJv(), profile.getVesselOperator(), profile.getNoOfVessels(),
						profile.getVessels(), profile.getNominalCapacity(), profile.getEffectiveCapacityTeu(),
						profile.getPortRotation(), createdBy, serviceCode);
				msg += "Row " + i + " - Overwrite successful.\n";
			} else {
				msg += "Row " + i + " - Service not found. Skipped.\n";
			}
		}

		return msg;
	}

	public String getHighestServiceCode() {
		String sql = "SELECT COALESCE(MAX(sl_no), 0) FROM service_profile";
		Integer highest = jdbcTemplate.queryForObject(sql, Integer.class);
		return String.valueOf(highest);
	}

	@Override
	public List<ServiceProBean> serviceList(int limit, int offset) {
		List<ServiceProBean> serviceList = new ArrayList<>();
		try {

			String sql = ServiceProQueryUtil.GET_SERVICE_LIST + " LIMIT ? OFFSET ?";

			serviceList = jdbcTemplate.query(sql, new Object[] { limit, offset },
					new BeanPropertyRowMapper<>(ServiceProBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();

		}
		return serviceList;
	}

	@Override
	public ServiceProBean getServiceProfileBySlNo(int slno) {
		ServiceProBean bean = new ServiceProBean();
		List<ServiceProBean> fileList = new ArrayList<>();
		try {
			bean = jdbcTemplate.queryForObject(ServiceProQueryUtil.GET_SERVICE_PROFILE_BY_SLNO, new Object[] { slno },
					new BeanPropertyRowMapper<>(ServiceProBean.class));
			fileList = jdbcTemplate.query(ServiceProQueryUtil.getFileList, new Object[] { slno },
					new BeanPropertyRowMapper<>(ServiceProBean.class));
			bean.setFileList(fileList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public ServiceProfileResultBean updateServiceProfile(ServiceProBean bean) {
		ServiceProfileResultBean resultbean = new ServiceProfileResultBean();
		try {
			int k = jdbcTemplate.update(ServiceProQueryUtil.UPDATE_SERVICE_PROFILE_BY_SLNO, bean.getFrequency(),
					bean.getGfsOwnOrJv(), bean.getVesselOperator(), bean.getNoOfVessels(), bean.getVessels(),
					bean.getNominalCapacity(), bean.getEffectiveCapacityTeu(), bean.getPortRotation(), bean.getSlno());

			if (k > 0) {
				resultbean.setSuccess(true);
				resultbean.setServiceCode(bean.getService());
			} else {
				resultbean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultbean;
	}

	@Override
	public ServiceProfileResultBean saveImageBlob(String sectorCode, String originalFilename, String extension,
			byte[] imageBlob, String filepath) {
		ServiceProfileResultBean resultbean = new ServiceProfileResultBean();
		try {
			int k = jdbcTemplate.update(ServiceProQueryUtil.INSERT_FILES,
					new Object[] { sectorCode, originalFilename, extension, imageBlob,filepath });
			if (k > 0) {
				resultbean.setSuccess(true);

			} else {
				resultbean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return resultbean;
	}
	
	public byte[] fetchImageBlob(String sectorCode) {
	    String sql = "SELECT image_blob FROM service_profile_images WHERE sector_code = ?";
	    return jdbcTemplate.queryForObject(sql, new Object[]{sectorCode}, byte[].class);
	}

	@Override
	public boolean deleteFile(ServiceProBean bean) {
		// TODO Auto-generated method stub
		boolean isdeleted = false;

		try {
			deleteSavedFiles(bean.getService(),bean.getFilename());
			jdbcTemplate.update(ServiceProQueryUtil.delete_Files, bean.getService(),bean.getFilename());
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isdeleted;
	}
	
	
	// Delete an particular file in the folder
	public void deleteSavedFiles(String sectorCode, String filename) {
		try {

			String filepath = servicefilePath + "ServiceProfile/" + sectorCode;
			String path = filepath + "/" + filename;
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

}
