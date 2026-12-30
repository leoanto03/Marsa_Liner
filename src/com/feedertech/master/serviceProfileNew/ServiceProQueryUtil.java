package com.feedertech.master.serviceProfileNew;

public class ServiceProQueryUtil {


	
	  public static final String GET_SERVICE_LIST =
		        "SELECT " +
	                "sl_no as slno,"+
		            "service, " +
		            "frequency, " +
		            "gfs_own_or_jv, " +
		            "vessel_operator, " +
		            "no_of_vessels, " +
		            "vessels, " +
		            "nominal_capacity, " +
		            "effective_capacity_teu, " +
		            "port_rotation " +
		        "FROM service_profile order by sl_no desc";
	  
	  public static final String INSERT_SERVICE_PROFILE =
		        "INSERT INTO service_profile " +
		        "(sl_no, service, frequency, gfs_own_or_jv, vessel_operator, no_of_vessels, vessels, nominal_capacity, effective_capacity_teu, port_rotation) " +
		        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
	  


		    public static final String CHECK_SERVICE_EXISTS_COUNT =
		        "SELECT COUNT(*) FROM service_profile WHERE service = ?";

		    public static final String GET_SERVICE_CODE =
		        "SELECT service_code FROM service_profile WHERE service = ?";

		    public static final String UPDATE_SERVICE_PROFILE =
		        "UPDATE service_profile SET " +
		        "frequency = ?, gfs_own_or_jv = ?, vessel_operator = ?, no_of_vessels = ?, vessels = ?, " +
		        "nominal_capacity = ?, effective_capacity_teu = ?, port_rotation = ?, created_by = ? " +
		        "WHERE service_code = ?";

		    public static final String GET_HIGHEST_SERVICE_CODE =
		        "SELECT sl_no FROM service_profile ORDER BY service_code DESC LIMIT 1";

			public static final String GET_SERVICE_PROFILE_BY_SLNO =  "SELECT  service, frequency, gfs_own_or_jv, vessel_operator, " +
			        "no_of_vessels, vessels, nominal_capacity, effective_capacity_teu, port_rotation " +
			        "FROM service_profile WHERE sl_no = ?";

			public static final String UPDATE_SERVICE_PROFILE_BY_SLNO = "UPDATE service_profile SET frequency = ?, gfs_own_or_jv = ?, vessel_operator = ?, " +
			        "no_of_vessels = ?, vessels = ?, nominal_capacity = ?, effective_capacity_teu = ?, " +
			        "port_rotation = ? WHERE sl_no = ?";
			
			public static final String INSERT_FILES = "INSERT INTO service_profile_files (sector_code, file_name, file_path, image_blob,org_file_path) VALUES (?, ?, ?, ?, ?)";

			public static String getFileList =" select file_name as filename,sector_code sectorCode from service_profile_files where sector_code in (select service from  service_profile where sl_no=?) ";

			public static String delete_Files ="delete from  service_profile_files where sector_code=? and file_name=?";

		}
	
	
