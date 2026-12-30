package com.feedertech.operations.opsreports.GFSVesselCargoIncidentSummary;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.serviceProfileNew.ServiceProBean;
import com.feedertech.master.serviceProfileNew.ServiceProQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.documentation.BillOfLaddingBean;
import com.feedertech.operations.documentation.BillOfLaddingQueryUtill;
import com.feedertech.operations.loading.slotMessage.MessageSlotQueryUtil;
import com.feedertech.salesmktg.quotation.QuotationFileBean;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;

@Repository
public class GFSVesselCargoIncidentSummaryDAOImpl implements GFSVesselCargoIncidentSummaryDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<String> getCustomerList() {
		// TODO Auto-generated method stub
		List<String> custList = new ArrayList<>();
		try {
			custList = jdbcTemplate.queryForList(GFSVesselCargoIncidentSummaryQueryUtil.GET_CUSTOMER_LIST,
					String.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return custList;
	}

	@Override
	public List<GFSVesselCargoIncidentSummaryBean> getList(int limit, int offset) {
		// TODO Auto-generated method stub
		List<GFSVesselCargoIncidentSummaryBean> summaryList = new ArrayList<>();
		try {
			String sql = GFSVesselCargoIncidentSummaryQueryUtil.GET_LIST;
			summaryList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(GFSVesselCargoIncidentSummaryBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return summaryList;
	}

	@Override
	public GFSVesselCargoIncidentSummaryResultBean save(GFSVesselCargoIncidentSummaryBean bean) {
		// TODO Auto-generated method stub
		boolean isSaved = false;
		GFSVesselCargoIncidentSummaryResultBean rBean = new GFSVesselCargoIncidentSummaryResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String sql = GFSVesselCargoIncidentSummaryQueryUtil.SAVE;

			java.sql.Date sqlDate = null;
			if (bean.getIncidentDate() != null && !bean.getIncidentDate().isEmpty()) {
				try {
					// 👇 This parses dd/MM/yyyy (what frontend sends)
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					java.util.Date parsedDate = sdf.parse(bean.getIncidentDate());
					sqlDate = new java.sql.Date(parsedDate.getTime());
				} catch (Exception e) {
					System.err.println("Invalid date format: " + bean.getIncidentDate());
					throw new RuntimeException("Incident Date must be in dd/MM/yyyy format.");
				}
			}

			int rows = jdbcTemplate.queryForObject(sql,new Object[] {bean.getSector(), sqlDate, bean.getVesselId(), bean.getVoyageNo(),
					bean.getPol(), bean.getCustomer(), bean.getClaimAmount(), bean.getCommodity(), bean.getRemark(),
					userDetails.getUserId(),"Add", bean.getClaimee(), bean.getIsAmountRec(), bean.getAmountRec()},Integer.class);

			rBean.setSlno(rows);
			
			if (rows > 0) {
				rBean.setSuccess(true);
			} else {
				rBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}

	@Override
	public GFSVesselCargoIncidentSummaryBean getBySlNo(int slno) {
		// TODO Auto-generated method stub
		GFSVesselCargoIncidentSummaryBean bean = new GFSVesselCargoIncidentSummaryBean();
		List<GFSVesselCargoIncidentSummaryBean> fileList = new ArrayList<>();
		try {
			bean = jdbcTemplate.queryForObject(GFSVesselCargoIncidentSummaryQueryUtil.GET_BY_SLNO,
					new Object[] { slno }, new BeanPropertyRowMapper<>(GFSVesselCargoIncidentSummaryBean.class));
			
			//Uploaded File Fetch
			fileList = jdbcTemplate.query(GFSVesselCargoIncidentSummaryQueryUtil.getFileList, new Object[] { slno },
					new BeanPropertyRowMapper<>(GFSVesselCargoIncidentSummaryBean.class));
			bean.setFiles(fileList);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public boolean update(GFSVesselCargoIncidentSummaryBean bean) {
		// TODO Auto-generated method stub
		boolean isUpdate = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			// Convert incidentDate string (e.g. "2024-07-01") to java.sql.Date
			SimpleDateFormat sdf = new SimpleDateFormat("dd/mm/yyyy");
			java.util.Date utilDate = sdf.parse(bean.getIncidentDate());
			java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());

			int rows = jdbcTemplate.update(GFSVesselCargoIncidentSummaryQueryUtil.UPDATE, bean.getSector(), sqlDate,
					bean.getVesselId(), bean.getVoyageNo(), bean.getPol(), bean.getCustomer(), bean.getClaimAmount(),
					bean.getCommodity(), bean.getRemark(), userDetails.getUserId(), bean.getClaimee(), bean.getIsAmountRec(), bean.getAmountRec(), bean.getSlno());

			if (rows > 0) {
				isUpdate = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
			isUpdate = false;
		}
		return isUpdate;
	}

	@Override
	public boolean delete(int slno) {
		// TODO Auto-generated method stub
		boolean isDeleted = false;
		try {
			jdbcTemplate.update(GFSVesselCargoIncidentSummaryQueryUtil.DELETE_files, slno);
			int rows = jdbcTemplate.update(GFSVesselCargoIncidentSummaryQueryUtil.DELETE, slno);
			if (rows > 0) {
				isDeleted = true;
			} else {
				isDeleted = false;
			}
		} catch (Exception e) {
			e.printStackTrace();
			isDeleted = false;
		}
		return isDeleted;
	}

	@Override
	public List<GFSVesselCargoIncidentSummaryBean> getFilterList(GFSVesselCargoIncidentSummaryFilterBean filterBean) {
		List<GFSVesselCargoIncidentSummaryBean> lBillOfLaddingBean = new ArrayList<>();
		try {

			String whereCond = "";

			String query = "select sector, incident_date incDate, to_char(incident_date,'dd/mm/yyyy') as incidentDate, vessel_id as vesselId, voyage_no as voyageNo,"
					+ " pol, customer, claim_amount as claimAmount, claimee, isamountrec as isAmountRec, coalesce(amountrec,0) as amountRec, commodity, remark from gfs_vessel_cargo_incident_summary where 1=1 ";

			if (filterBean.getVesselCode() != null && !filterBean.getVesselCode().equals("")) {
				whereCond += " and vessel_id = '" + filterBean.getVesselCode() + "' ";
			}
			if (filterBean.getVoyageCode() != null && !filterBean.getVoyageCode().equals("")) {
				whereCond += " and voyage_no = '" + filterBean.getVoyageCode() + "' ";
			}
			if (filterBean.getValidFrom() != null && !filterBean.getValidFrom().equals("")) {
				whereCond += " and incident_date::date >= to_date('" + filterBean.getValidFrom() + "','dd/mm/yyyy') ";
			}
			if (filterBean.getValidTo() != null && !filterBean.getValidTo().equals("")) {
				whereCond += " and incident_date::date <= to_date('" + filterBean.getValidTo() + "','dd/mm/yyyy') ";
			}

			query += whereCond + " order by incident_date desc";
			System.out.println(query);
			lBillOfLaddingBean = jdbcTemplate.query(query,new BeanPropertyRowMapper<>(GFSVesselCargoIncidentSummaryBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lBillOfLaddingBean;

	}

	@Override
	public int checkSector(String sector) {
		// TODO Auto-generated method stub
		int isSector = 0;
		try {
			isSector = jdbcTemplate.queryForInt(MessageSlotQueryUtil.CHECK_SECTOR, new Object[] { sector, sector });

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSector;
	}

	@Override
	public int checkVessel(String vesselCode) {
		// TODO Auto-generated method stub
		int isVessel = 0;
		try {
			isVessel = jdbcTemplate.queryForInt(MessageSlotQueryUtil.CHECK_VESSEL, new Object[] { vesselCode, vesselCode });

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isVessel;
	}

	@Override
	public int checkVoyage(String voyageCode) {
		// TODO Auto-generated method stub
		int isVoyage = 0;
		try {
			isVoyage = jdbcTemplate.queryForInt(MessageSlotQueryUtil.CHECK_VOYAGE, new Object[] { voyageCode });

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isVoyage;
	}

	@Override
	public int checkPol(String portCode) {
		// TODO Auto-generated method stub
		int isPort = 0;
		try {
			isPort = jdbcTemplate.queryForInt(MessageSlotQueryUtil.CHECK_PORT, new Object[] { portCode });

		} catch (Exception e) {

		}
		return isPort;
	}

	@Override
	public String uploadFile(ArrayList<GFSVesselCargoIncidentSummaryBean> incidentList) {
		// TODO Auto-generated method stub
		String isSaved = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String sql = GFSVesselCargoIncidentSummaryQueryUtil.SAVE;

			java.sql.Date sqlDate = null;
			
			for(GFSVesselCargoIncidentSummaryBean bean:incidentList) {
				
			if (bean.getIncidentDate() != null && !bean.getIncidentDate().isEmpty()) {
				try {
					// 👇 This parses dd/MM/yyyy (what frontend sends)
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					java.util.Date parsedDate = sdf.parse(bean.getIncidentDate());
					sqlDate = new java.sql.Date(parsedDate.getTime());
				} catch (Exception e) {
					System.err.println("Invalid date format: " + bean.getIncidentDate());
					throw new RuntimeException("Incident Date must be in dd/MM/yyyy format.");
				}
			}

			int rows = jdbcTemplate.update(sql, bean.getSector(), sqlDate, bean.getVesselId(), bean.getVoyageNo(),
					bean.getPol(), bean.getCustomer(), bean.getClaimAmount(), bean.getCommodity(), bean.getRemark(),
					userDetails.getUserId(),"Upload");

			if (rows > 0) {
				isSaved = "uploaded successfully!";
			} else {
				isSaved = "Error in Upload while Saving the data";
			}
			
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			isSaved = "Error in Upload while Saving the data";
		}
		return isSaved;
	}

	@Override
	public String getCustomerName(String mlo) {
		// TODO Auto-generated method stub
		String mloname = "";
		try {
			mloname = jdbcTemplate.queryForObject(GFSVesselCargoIncidentSummaryQueryUtil.get_customer_name, new Object[] { mlo,mlo },String.class);
		} catch(Exception e) {
			e.printStackTrace();
		}
		return mloname;
	}
	
//	private List<GFSVesselCargoIncidentSummaryBean> fetchFileName(int slno) {
//
//		List<GFSVesselCargoIncidentSummaryBean> quotCharges = new ArrayList<>();
//		
//		try {
//			String filepath = ConfigurationProps.cargoIncFilesPath+"cargoInc/"+slno;
//			  File folder = new File(filepath);
//			  if(folder.listFiles()!=null){ 
//			  for (File fileEntry : folder.listFiles()) {
//			        if (fileEntry.isDirectory()) {
//			           
//			        } else {
//			        	GFSVesselCargoIncidentSummaryBean bean=new GFSVesselCargoIncidentSummaryBean();
//						bean.setFilename(fileEntry.getName());
//						bean.setFilepath("/MARSALINER"+filepath);
//						bean.setSlno(slno);
//						quotCharges.add(bean);
//			           
//			        }
//			    }
//		}
//			 
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return quotCharges;
//	}

	@Override
	public void insertFiles(int slno, String filename, String filepath) {
		// TODO Auto-generated method stub
		try {
			jdbcTemplate.update(GFSVesselCargoIncidentSummaryQueryUtil.INSERT_FILES, new Object[] { slno, filename, filepath });
		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
	}

}
