package com.feedertech.master.legal;


import java.io.BufferedOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.user.UserDetail;

import java.io.FileInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

@Repository
@Transactional
public class LegalDaoImpl implements LegalDao {

	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	public LegalResultBean getBlDetails(LegalBean bean) {
		LegalResultBean rBean = new LegalResultBean();
		List<SelectivityBean> vesselList  = new ArrayList<>();
		List<SelectivityBean> customerList  = new ArrayList<>();

		try {
			bean = jdbcTemplate.queryForObject(LegalQueryUtil.GET_HDR_DTL, new Object[] { bean.getBlNo() }, new BeanPropertyRowMapper<LegalBean>(LegalBean.class));
			
			vesselList = jdbcTemplate.query(LegalQueryUtil.GET_VESSEL_LIST, new Object[] { bean.getBlNo() }, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

			customerList = jdbcTemplate.query(LegalQueryUtil.GET_CUSTOMER_LIST, new Object[] { bean.getBlNo() }, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

			rBean.setLegalData(bean);
			
			rBean.setVesselList(vesselList);
			rBean.setCustomerList(customerList);
			rBean.setSuccess(true);
		} catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
	
	public List<SelectivityBean> getVoyageDropDown(String blNo, String vessel) {
		List<SelectivityBean> voyageList  = new ArrayList<>();
		
		try {
			
			voyageList = jdbcTemplate.query(LegalQueryUtil.GET_VOYAGE_LIST, new Object[] { blNo, vessel}, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		return voyageList;
	}
	
	public List<SelectivityBean> claimTypeDropDown() {
		List<SelectivityBean> claimTypeList  = new ArrayList<>();
		
		try {
			
			claimTypeList = jdbcTemplate.query(LegalQueryUtil.GET_CLAIM_TYPE_LIST, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		return claimTypeList;
	}
	
	public List<SelectivityBean> getTerminalList() {
		List<SelectivityBean> terminalList  = new ArrayList<>();
		try {
			terminalList = jdbcTemplate.query(LegalQueryUtil.GET_TERMINAL_LIST, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
		} catch(Exception e) {
			e.printStackTrace();
		}
		return terminalList;
	}
	
	public LegalResultBean saveTariff(LegalTariffBean bean) {
		LegalResultBean rBean = new LegalResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			Boolean checkOverlappingTariff = jdbcTemplate.queryForObject(LegalQueryUtil.CHECK_OVERLAP_TARIFF, new Object[] { bean.getAgent(), bean.getTerminal(), bean.getValidFrom(), bean.getValidTill(), "" },  Boolean.class);
			
			if(checkOverlappingTariff) {
				String overlappingTariff = jdbcTemplate.queryForObject(LegalQueryUtil.GET_OVERLAP_TARIFF, new Object[] { bean.getAgent(), bean.getTerminal(), bean.getValidFrom(), bean.getValidTill(), "" },  String.class);
				rBean.setMessage(overlappingTariff + ", Tariff already exists for this Valid From & Valid Till. Kindly choose a different date");
				rBean.setSuccess(false);
				return rBean;
			}
			String LEGAL_TARIFF_CODE = ""; 

			LEGAL_TARIFF_CODE = jdbcTemplate.queryForObject(LegalQueryUtil.GENERATE_LEGAL_TARIFF_CODE, String.class);

			
			String hdrId = jdbcTemplate.queryForObject(LegalQueryUtil.SAVE_HDR_TARIFF,
					new Object[] {LEGAL_TARIFF_CODE, bean.getAgent(), bean.getTerminal(), bean.getValidFrom(), bean.getValidTill(), userDetails.getUserId() },
					String.class);			
			
			for(LegalTariffBean dtl: bean.getDetailList()) {
				
				jdbcTemplate.queryForObject(LegalQueryUtil.SAVE_DTL_TARIFF,
						new Object[] { hdrId, dtl.getContainerType(), dtl.getClaimType(), dtl.getCurrency(), dtl.getFreeDays(), dtl.getRate() }, Integer.class);	
			}
			
			rBean.setSuccess(true);
		} catch(DuplicateKeyException e) {
			rBean.setSuccess(false);
			if (e.getMessage() != null && e.getMessage().contains("duplicate key")) {
				rBean.setMessage("Duplicate Container and Claim Type entry found !");
		    }
		} catch(Exception e) {
			rBean.setSuccess(false);
			rBean.setMessage("Fail to Save Tariff !");
			e.printStackTrace();
		}
		return rBean;
	}
	
	public LegalResultBean saveDocumentType(LegalTariffBean bean) {
		LegalResultBean rBean = new LegalResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
					
			jdbcTemplate.update(LegalQueryUtil.SAVE_HDR_DOCUMENT_TYPE, new Object[] {bean.getDocumentType(), bean.getClaimType(), bean.getIsMandatory(), userDetails.getUserId()});

			
			rBean.setSuccess(true);
		
		} catch(Exception e) {
			rBean.setSuccess(false);
			rBean.setMessage("Fail to Save Tariff !");
			e.printStackTrace();
		}
		return rBean;
	}
	
	
	
	public LegalResultBean updateTariff(LegalTariffBean bean) {
		LegalResultBean rBean = new LegalResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			Boolean checkOverlappingTariff = jdbcTemplate.queryForObject(LegalQueryUtil.CHECK_OVERLAP_TARIFF, new Object[] { bean.getAgent(), bean.getTerminal(), bean.getValidFrom(), bean.getValidTill(), bean.getLctcCode() },  Boolean.class);
			
			if(checkOverlappingTariff) {
				String overlappingTariff = jdbcTemplate.queryForObject(LegalQueryUtil.GET_OVERLAP_TARIFF, new Object[] { bean.getAgent(), bean.getTerminal(), bean.getValidFrom(), bean.getValidTill(), bean.getLctcCode() },  String.class);
				rBean.setMessage(overlappingTariff + ", Tariff already exists for this Valid From & Valid Till. Kindly choose a different date");
				rBean.setSuccess(false);
				return rBean;
			}
			
			String deletedIds = "";
			if(bean.getDeletedList() != null && !bean.getDeletedList().isEmpty()) {
				for(Integer deletedId: bean.getDeletedList()) {
					deletedIds += deletedId + ",";
				}
			}

			if(deletedIds.length() != 0) {
				deletedIds = deletedIds.substring(0, deletedIds.length() - 1);
				jdbcTemplate.update(LegalQueryUtil.DELETE_TARIFF_DTL, deletedIds);
			}
			
			jdbcTemplate.update(LegalQueryUtil.UPDATE_TARIFF_HDR, new Object[] { bean.getAgent(), bean.getTerminal(), bean.getValidFrom(), bean.getValidTill(), userDetails.getUserId(), bean.getLctcCode() });
			
			for(LegalTariffBean dtl: bean.getDetailList()) {
				if(dtl.getId() == 0) {
					jdbcTemplate.queryForObject(LegalQueryUtil.SAVE_DTL_TARIFF,
							new Object[] { bean.getLctcCode(), dtl.getContainerType(), dtl.getClaimType(), dtl.getCurrency(), dtl.getFreeDays(), dtl.getRate() }, Integer.class);
				} else {
					jdbcTemplate.update(LegalQueryUtil.UPDATE_TARIFF_DTL, new Object[] { dtl.getContainerType(), dtl.getClaimType(), dtl.getCurrency(), dtl.getFreeDays(), dtl.getRate(), dtl.getId() });
				}
			}
			
			rBean.setSuccess(true);
		} catch(DuplicateKeyException e) {
			rBean.setSuccess(false);
			if (e.getMessage() != null && e.getMessage().contains("duplicate key")) {
				rBean.setMessage("Duplicate Container and Claim Type entry found !");
		    }
		} catch(Exception e) {
			rBean.setSuccess(false);
			rBean.setMessage("Fail to Save Tariff !");
			e.printStackTrace();
		}
		return rBean;
	}
	
	
	public LegalResultBean updateDocumentType(LegalTariffBean bean) {
		LegalResultBean rBean = new LegalResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			jdbcTemplate.update(LegalQueryUtil.UPDATE_DOCUMENT_TYEPE_HDR, new Object[] {bean.getClaimType(), bean.getDocumentType(), bean.getIsMandatory(), userDetails.getUserId(), Integer.parseInt(bean.getLctcCode())});
			rBean.setSuccess(true);

		} catch(Exception e) {
			rBean.setSuccess(false);
			rBean.setMessage("Fail to Update Document Type !");
			e.printStackTrace();
		}
		return rBean;
	}

	public LegalResultBean getDetails(LegalBean bean) {
		LegalResultBean rBean = new LegalResultBean();
		List<LegalContainerBean> containerList  = new ArrayList<>();
		
		try {
			
			containerList = jdbcTemplate.query(LegalQueryUtil.GET_CONTAINER_DETAILS, new Object[] { bean.getBlNo(), bean.getVoyage(), "" }, new BeanPropertyRowMapper<LegalContainerBean>(LegalContainerBean.class));
			
			rBean.setContainerList(containerList);
			rBean.setSuccess(true);
		} catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}

	
	public LegalResultBean save(LegalBean bean, List<MultipartFile> fileList) {
		LegalResultBean rBean = new LegalResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			String LEGAL_TARIFF_CODE = ""; 

			LEGAL_TARIFF_CODE = jdbcTemplate.queryForObject(LegalQueryUtil.GENERATE_LEGAL_CODE, String.class);

			
			String hdrId = jdbcTemplate.queryForObject(LegalQueryUtil.SAVE_HDR,
					new Object[] {LEGAL_TARIFF_CODE, bean.getBlNo(), bean.getPolicyDeductable(), bean.getClaimType(), bean.getClaimableContainers(), bean.getIncidentDate(), bean.getVoyage(), bean.getPol(), bean.getPod(), bean.getShipperId(), bean.getConsigneeId(), bean.getNotifyParty(), bean.getPolAgent(), bean.getPodAgent(), bean.getRemarks(), userDetails.getUserId(), bean.getDamageDescription(), bean.getCurrency(), bean.getPolicyDeductableAmount(), bean.getPolicyDeductableAmountBcAmount(), bean.getBookingParty(), bean.getClaimingcode(),bean.getExchangeRate(), bean.getClaimedAmount(), bean.getClaimedAmountUsd(), bean.getExpectedPayOut(), bean.getPayout(), bean.getPayoutDocPath(), bean.getInsurancePolicyNo(), bean.getApproverId(), bean.getApprovalStatus() },
					String.class);
			
			hdrId = jdbcTemplate.queryForObject(LegalQueryUtil.SAVE_DTL,
					new Object[] {LEGAL_TARIFF_CODE, bean.getProximateCause(), bean.getPartyLiable(), bean.getDescriptionOfClaim(), bean.getBriefSummaryOfClaim(), bean.getStorageStartDate(), bean.getFreeDays(), bean.getLegalStage(), bean.getTotalContainers(), bean.getDateAccured(), bean.getSurvey(), bean.getSurveyType()  },
					String.class);

			// Tracking tab (2026-07-27): first entry in the stage-history log.
			if (bean.getLegalStage() != null) {
				jdbcTemplate.update(LegalQueryUtil.SAVE_STAGE_LOG,
					new Object[] { LEGAL_TARIFF_CODE, bean.getLegalStage(), userDetails.getUserId(), null });
			}

			for(LegalContainerBean dtl: bean.getContainerList()) {
				
				jdbcTemplate.queryForObject(LegalQueryUtil.SAVE_CONTAINER_DTL,
						new Object[] {LEGAL_TARIFF_CODE, dtl.getContainerNo(), dtl.getContainerId(), dtl.getContainerType(), dtl.getCargoDescription(), dtl.getSlotOperator(), dtl.getStcDate(), dtl.getRvcDate(), dtl.getClaimType(), dtl.getStorageStartDate(), dtl.getDailyCost(), dtl.getReturnDate() , dtl.getValidTill(), dtl.getTotalDays(), dtl.getFreeDays(), dtl.getCurrency(), dtl.getExchangeRate(), dtl.getAccruedCost(), dtl.getAccruedCostbc() , dtl.getCurrentStatus()}, Integer.class);	
			}
			
			
			String filepath = null;
			if (fileList != null && !fileList.isEmpty()) {
				for (MultipartFile file : fileList) {
					filepath = ConfigurationProps.exportFilesPath+"/" + LEGAL_TARIFF_CODE;
					File checkfile = new File(filepath);
					if (!checkfile.exists()) {
						checkfile.mkdirs();
					}
					File serverFile = new File(checkfile.getAbsolutePath() + File.separator + file.getOriginalFilename());
					BufferedOutputStream stream = null;
					try {
						stream = new BufferedOutputStream(new FileOutputStream(serverFile));
						stream.write(file.getBytes());
 
					} catch (FileNotFoundException e) {
						e.printStackTrace();
					} catch (IOException e) {
						e.printStackTrace();
					} finally {
						if (stream != null) {
							try {
								stream.close();
							} catch (IOException e) {
								e.printStackTrace();
							}
						}
					}
						
				}
			}
			
			if(bean.getDocumentList() != null) {
				for(LegalDocumentBean documentDtl: bean.getDocumentList()) {
					if(documentDtl.getIsNew()) {
						jdbcTemplate.queryForObject(LegalQueryUtil.SAVE_DOCUMENT_DTL, new Object[] { LEGAL_TARIFF_CODE, documentDtl.getDocumentType(), documentDtl.getUploadFileName(), "/" + LEGAL_TARIFF_CODE, documentDtl.getCategory(), userDetails.getUserId(), documentDtl.getNotes() }, Integer.class);
					}
				}
			}
			
			rBean.setSuccess(true);
		} catch(DuplicateKeyException e) {
			rBean.setSuccess(false);
			
			e.printStackTrace();
		} catch(Exception e) {
			rBean.setSuccess(false);
			rBean.setMessage("Fail to Save Tariff !");
			e.printStackTrace();
		}
		return rBean;
	}
	
	public LegalResultBean update(LegalBean bean, List<MultipartFile> fileList) {
		LegalResultBean rBean = new LegalResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			int old_FlowOrder = 0;
			int new_FlowOrder = 0;

			old_FlowOrder = jdbcTemplate.queryForObject(
			        LegalQueryUtil.GET_old_FlowOrder,new Object[]{bean.getClaimCode()},Integer.class );

			new_FlowOrder = jdbcTemplate.queryForObject(
			        LegalQueryUtil.GET_new_FlowOrder,new Object[]{bean.getLegalStage()},Integer.class );

			if(old_FlowOrder <= new_FlowOrder) {
			// Tracking tab (2026-07-27): capture the stage before we overwrite it, so we only
			// log an entry when the stage actually changes (not on every unrelated field edit).
			String oldStageCode = null;
			try {
				oldStageCode = jdbcTemplate.queryForObject(
					" select legal_stage from legal_claims_dtl where claims_code = ? ",
					new Object[] { bean.getClaimCode() }, String.class);
			} catch (Exception ignored) { /* first save on this claim, or column empty */ }

			jdbcTemplate.update(LegalQueryUtil.UPDATE_HDR, new Object[] { bean.getPolicyDeductableAmountBcAmount(), userDetails.getUserId(), bean.getClaimedAmount(), bean.getClaimedAmountUsd(), bean.getExpectedPayOut(), bean.getPayout(), bean.getPayoutDocPath(), bean.getInsurancePolicyNo(), bean.getApproverId(), bean.getApprovalStatus(), bean.getClaimCode() });
			jdbcTemplate.update(LegalQueryUtil.UPDATE_DTL, new Object[] { bean.getLegalStage(), bean.getClaimCode() });

			if (bean.getLegalStage() != null && !bean.getLegalStage().equals(oldStageCode)) {
				jdbcTemplate.update(LegalQueryUtil.SAVE_STAGE_LOG,
					new Object[] { bean.getClaimCode(), bean.getLegalStage(), userDetails.getUserId(), null });
			}

			if(bean.getFollowUpList() != null) {
				for(LegalFollowUpBean followUpDtl: bean.getFollowUpList()) {
					if(followUpDtl.getId() == 0) {
						jdbcTemplate.queryForObject(LegalQueryUtil.SAVE_FOLLOW_UP_DTL, new Object[] { bean.getClaimCode(), followUpDtl.getFollowUpDate(), followUpDtl.getRemarks(), followUpDtl.getNextAction(), followUpDtl.getFollowedBy(), followUpDtl.getExposureAmount() }, Integer.class);
					} else {
						jdbcTemplate.update(LegalQueryUtil.UPDATE_FOLLOW_UP_DTL, new Object[] {followUpDtl.getFollowUpDate(), followUpDtl.getRemarks(), followUpDtl.getNextAction(), followUpDtl.getFollowedBy(), followUpDtl.getExposureAmount(), followUpDtl.getId()});
	
					}
				}
			}
			
			if(bean.getContainerList() !=null) {
				for(LegalContainerBean bl:bean.getContainerList()) {
					jdbcTemplate.update(LegalQueryUtil.UPDATE_CONTAINER_DTL, new Object[] {bl.getAccruedCost(),bl.getAccruedCostbc(),bl.getCurrentStatus(),bean.getClaimCode(),bl.getContainerNo() });
					
				}
			}
		
			String filepath = null;
			if (fileList != null && !fileList.isEmpty()) {
				for (MultipartFile file : fileList) {
					filepath = ConfigurationProps.exportFilesPath+"/" + bean.getClaimCode();
					File checkfile = new File(filepath);
					if (!checkfile.exists()) {
						checkfile.mkdirs();
					}
					File serverFile = new File(checkfile.getAbsolutePath() + File.separator + file.getOriginalFilename());
					BufferedOutputStream stream = null;
					try {
						stream = new BufferedOutputStream(new FileOutputStream(serverFile));
						stream.write(file.getBytes());
 
					} catch (FileNotFoundException e) {
						e.printStackTrace();
					} catch (IOException e) {
						e.printStackTrace();
					} finally {
						if (stream != null) {
							try {
								stream.close();
							} catch (IOException e) {
								e.printStackTrace();
							}
						}
					}
						
				}
			}
			
			
			for(LegalDocumentBean documentDtl: bean.getDocumentList()) {
				if(documentDtl.getIsNew()) {
					jdbcTemplate.queryForObject(LegalQueryUtil.SAVE_DOCUMENT_DTL, new Object[] { bean.getClaimCode(), documentDtl.getDocumentType(), documentDtl.getUploadFileName(), "/" + bean.getClaimCode(), documentDtl.getCategory(), userDetails.getUserId(), documentDtl.getNotes() }, Integer.class);
				}
			}
			
			rBean.setSuccess(true);
			}else {
				rBean.setSuccess(false);
				rBean.setMessage("Selected Stage comes prior to the current stage, Not Allowed.");
			}
		} catch(DuplicateKeyException e) {
			rBean.setSuccess(false);
			e.printStackTrace();
		} catch(Exception e) {
			rBean.setSuccess(false);
			rBean.setMessage("Fail to Update !");
			e.printStackTrace();
		}
		return rBean;
	}
	
	public LegalResultBean deleteDocumentType(String legalClaimId) {
		LegalResultBean rBean = new LegalResultBean();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			jdbcTemplate.update(LegalQueryUtil.DELETE_DOCUMENT_TYPE, new Object[] {Integer.parseInt(legalClaimId)});
			rBean.setSuccess(true);
		} catch(Exception e) {
			rBean.setSuccess(false);
			e.printStackTrace();
		}
		return rBean;
	}
	
	public LegalResultBean edit(String legalClaimId) {
		LegalResultBean rBean = new LegalResultBean();
		LegalBean bean = new LegalBean();
		List<LegalContainerBean> containerList  = new ArrayList<>();
		List<LegalDocumentBean> documentList  = new ArrayList<>();
		List<LegalFollowUpBean> followUpList  = new ArrayList<>();


		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			bean = jdbcTemplate.queryForObject(LegalQueryUtil.EDIT_HDR, new Object[] { legalClaimId }, new BeanPropertyRowMapper<LegalBean>(LegalBean.class));
			
			containerList = jdbcTemplate.query(LegalQueryUtil.EDIT_CONTAINER_DTL, new Object[] { legalClaimId }, new BeanPropertyRowMapper<LegalContainerBean>(LegalContainerBean.class));
			
			documentList = jdbcTemplate.query(LegalQueryUtil.EDIT_DOCUMENT, new Object[] { legalClaimId }, new BeanPropertyRowMapper<LegalDocumentBean>(LegalDocumentBean.class));

			followUpList = jdbcTemplate.query(LegalQueryUtil.EDIT_FOLLOW_UP, new Object[] { legalClaimId }, new BeanPropertyRowMapper<LegalFollowUpBean>(LegalFollowUpBean.class));

			// Tracking tab (2026-07-27): stage-history timeline.
			List<LegalStageLogBean> stageLogList = jdbcTemplate.query(LegalQueryUtil.GET_STAGE_LOG, new Object[] { legalClaimId }, new BeanPropertyRowMapper<LegalStageLogBean>(LegalStageLogBean.class));

			bean.setContainerList(containerList);
			bean.setDocumentList(documentList);
			bean.setFollowUpList(followUpList);
			bean.setStageLogList(stageLogList);

			rBean.setLegalData(bean);
			rBean.setSuccess(true);
		} catch(Exception e) {
			rBean.setSuccess(false);
			e.printStackTrace();
		}
		return rBean;
	}
	
	@Override
	public List<LegalBean> list(LegalBean bean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		List<LegalBean> list = new ArrayList<>();

		try {
			list = jdbcTemplate.query(LegalQueryUtil.GET_LIST, new Object[] {}, new BeanPropertyRowMapper<LegalBean>(LegalBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	@Override
	public List<LegalBean> evidenceReadinessTrackerList(LegalBean bean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		List<LegalBean> list = new ArrayList<>();

		try {
			list = jdbcTemplate.query(LegalQueryUtil.GET_EVIDENCE_READINESS_TRACKER_LIST, new Object[] {bean.getFromDate(), bean.getToDate()}, new BeanPropertyRowMapper<LegalBean>(LegalBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	@Override
	public List<LegalTariffBean> tariffList(LegalTariffBean bean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		List<LegalTariffBean> list = new ArrayList<>();

		try {
			list = jdbcTemplate.query(LegalQueryUtil.GET_TARIFF_LIST, new Object[] {}, new BeanPropertyRowMapper<LegalTariffBean>(LegalTariffBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	@Override
	public List<LegalTariffBean> documentTypeList(LegalTariffBean bean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		List<LegalTariffBean> list = new ArrayList<>();

		try {
			list = jdbcTemplate.query(LegalQueryUtil.GET_DOCUMENT_TYPE_LIST, new Object[] {}, new BeanPropertyRowMapper<LegalTariffBean>(LegalTariffBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	public LegalTariffBean editTariff(String lctcCode) {
		LegalTariffBean rBean = new LegalTariffBean();
		List<LegalTariffBean> details = new ArrayList<>();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			rBean = jdbcTemplate.queryForObject(LegalQueryUtil.EDIT_TARIFF, new Object[] { lctcCode }, new BeanPropertyRowMapper<LegalTariffBean>(LegalTariffBean.class));
			
			details = jdbcTemplate.query(LegalQueryUtil.EDIT_TARIFF_DTL, new Object[] { lctcCode }, new BeanPropertyRowMapper<LegalTariffBean>(LegalTariffBean.class));
			
			rBean.setDetailList(details);
			rBean.setSuccess(true);
		} catch(Exception e) {
			rBean.setSuccess(false);
			e.printStackTrace();
		}
		return rBean;
	}
	
	public LegalTariffBean editdocumentType(String lctcCode) {
		LegalTariffBean rBean = new LegalTariffBean();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			rBean = jdbcTemplate.queryForObject(LegalQueryUtil.EDIT_DOCUMENT_TYPE, new Object[] { Integer.parseInt(lctcCode) }, new BeanPropertyRowMapper<LegalTariffBean>(LegalTariffBean.class));
			
			
			rBean.setSuccess(true);
		} catch(Exception e) {
			rBean.setSuccess(false);
			e.printStackTrace();
		}
		return rBean;
	}
	
	public LegalContainerBean getContainerCost(String containerType, String claimType, String stcDate, String terminal, String agent) {
		LegalContainerBean rBean = new LegalContainerBean();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			System.out.println(containerType + ", " + claimType + ", " + stcDate + ", " + stcDate + ", " + terminal + ", " + agent );
			rBean = jdbcTemplate.queryForObject(LegalQueryUtil.GET_CONTAINER_COST, new Object[] { containerType, claimType, stcDate, stcDate, terminal, agent }, new BeanPropertyRowMapper<LegalContainerBean>(LegalContainerBean.class));
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}

	
    public LegalResultBean zipCovert(String legalClaimId) throws IOException {
    	LegalResultBean rBean = new LegalResultBean();
    	FileOutputStream fos = null;
    	ZipOutputStream zos = null;
    	try {
    		File folder = new File(ConfigurationProps.exportFilesPath + "/" + legalClaimId);         
            File zipFile = new File(ConfigurationProps.exportFilesPath + "/" + legalClaimId + ".zip");
            
	        fos = new FileOutputStream(zipFile);
	        zos = new ZipOutputStream(fos);
	
	        zipDirectory(folder, zipFile.getName(), zos);
	        
	        rBean.setSuccess(true);
    	} catch(Exception e) {
    		e.printStackTrace();
    	} finally {
	        zos.close();
	        fos.close();
    	}
        
        return rBean;
    }

    private void zipDirectory(File folder, String parentFolder, ZipOutputStream zos) throws IOException {
        File[] files = folder.listFiles();

        for (File file : files) {
            if (file.isDirectory()) {
                zipDirectory(file, parentFolder + "/" + file.getName(), zos);
                continue;
            }

            FileInputStream fis = new FileInputStream(file);
            ZipEntry zipEntry = new ZipEntry(parentFolder + "/" + file.getName());
            zos.putNextEntry(zipEntry);

            byte[] buffer = new byte[1024];
            int length;
            while ((length = fis.read(buffer)) >= 0) {
                zos.write(buffer, 0, length);
            }

            zos.closeEntry();
            fis.close();
        }
    }

    /*public static void main(String[] args) {
        File folder = new File("C:/test/myFolder");         // folder to zip
        File zipFile = new File("C:/test/myFolder.zip");    // output zip file

        try {
            zipFolder(folder, zipFile);
            System.out.println("Folder zipped successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }*/
    
    
	@Override
	public List<SelectivityBean> getBlList(String blNo) {

		List<SelectivityBean> blList = new ArrayList<>();
		try {
			//
			String query = LegalQueryUtil.GET_BL_LIST;
			query = query + " where bl_no not in (select claims_blno from legal_claims_hdr) and bl_no like '%" + checkData(blNo).toUpperCase() + "%' limit 50";

			//System.out.println("query" + query);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				SelectivityBean bean = new SelectivityBean();
				bean.setId((String) row.get("blno"));
				bean.setText((String) row.get("blno"));
				bean.setBlno((String) row.get("blno"));
				blList.add(bean);

			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return blList;
	}
	
	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value == "null" || value.trim().isEmpty()
					? ""
					: value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	@Override
	public List<SelectivityBean> getlegalStageList() {
	List<SelectivityBean> legalStageList  = new ArrayList<>();
		
		try {
			
			legalStageList = jdbcTemplate.query(LegalQueryUtil.GET_LEGAL_STAGE,  new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		return legalStageList;
	}

	@Override
	public LegalResultBean getBlDetailsfromcd(String claimingcode) {
		LegalResultBean rBean = new LegalResultBean();
		List<SelectivityBean> vesselList  = new ArrayList<>();
		List<SelectivityBean> customerList  = new ArrayList<>();
		LegalBean bldetail= new LegalBean();
		List<LegalContainerBean> containerList  = new ArrayList<>();
		
		try {
		
			bldetail=jdbcTemplate.queryForObject(LegalQueryUtil.GET_BL_DTL, new Object[] { claimingcode }, new BeanPropertyRowMapper<LegalBean>(LegalBean.class));
			
		
			vesselList = jdbcTemplate.query(LegalQueryUtil.GET_VESSEL_LIST, new Object[] { bldetail.getBlNo() }, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

			customerList = jdbcTemplate.query(LegalQueryUtil.GET_CUSTOMER_LIST, new Object[] { bldetail.getBlNo() }, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
            containerList = jdbcTemplate.query(LegalQueryUtil.GET_CONTAINER_DETAILS_FRM_DTL, new Object[] { claimingcode}, new BeanPropertyRowMapper<LegalContainerBean>(LegalContainerBean.class));
			
			rBean.setContainerList(containerList);
			
			rBean.setLegalData(bldetail);
			
			rBean.setVesselList(vesselList);
			rBean.setCustomerList(customerList);
			rBean.setSuccess(true);
		} catch(Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}
    
	
	//get report
	@Override
	public List<LegalBean> getExcelReportList() {
	    List<LegalBean> list = new ArrayList<>();
	    try {
	        list = jdbcTemplate.query(LegalQueryUtil.GET_EXCEL_REPORT_LIST, 
	               new BeanPropertyRowMapper<LegalBean>(LegalBean.class));
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return list;
	}

	@Override
	public LegalResultBean getBlDetailsByBlNo(String blNo, String containerNo) {
	    LegalResultBean rBean = new LegalResultBean();
	    List<SelectivityBean> vesselList = new ArrayList<>();
	    List<SelectivityBean> customerList = new ArrayList<>();
	    LegalBean bldetail = new LegalBean();
	    List<LegalContainerBean> containerList = new ArrayList<>();

	    try {
	        bldetail = jdbcTemplate.queryForObject(LegalQueryUtil.GET_BL_DTL_BY_BLNO, 
	                   new Object[] { blNo }, new BeanPropertyRowMapper<LegalBean>(LegalBean.class));

	        vesselList = jdbcTemplate.query(LegalQueryUtil.GET_VESSEL_LIST, 
	                     new Object[] { blNo }, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

	        customerList = jdbcTemplate.query(LegalQueryUtil.GET_CUSTOMER_LIST, 
	                       new Object[] { bldetail.getBlNo() }, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

	        String searchContainers = (containerNo != null) ? containerNo : "";

        containerList = jdbcTemplate.query(LegalQueryUtil.GET_CONTAINER_DETAILS_FRM_DTL_BY_BLNO, 
	                        new Object[] { blNo, searchContainers }, 
	                        new BeanPropertyRowMapper<LegalContainerBean>(LegalContainerBean.class));

	        rBean.setContainerList(containerList);
	        rBean.setLegalData(bldetail);
	        rBean.setVesselList(vesselList);
	        rBean.setCustomerList(customerList);
	        rBean.setSuccess(true);
	        
	    } catch (Exception e) {
	        e.printStackTrace();
	        rBean.setSuccess(false);
	        rBean.setMessage("Error: " + e.getMessage());
	    }
	    return rBean;
	}
    
	@Override
	public List<SelectivityBean> getAgentList() {
		List<SelectivityBean> agentList = new ArrayList<>();
		try {
			agentList = jdbcTemplate.query(LegalQueryUtil.GET_AGENT_LIST, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
		} catch(Exception e) {
			e.printStackTrace();
		}
		return agentList;
	}

	@Override
	public List<SelectivityBean> getCurrencyList() {
		List<SelectivityBean> currencyList = new ArrayList<>();
		try {
			currencyList = jdbcTemplate.query(LegalQueryUtil.GET_CURRENCY_LIST, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
		} catch(Exception e) {
			e.printStackTrace();
		}
		return currencyList;
	}

	@Override
	public List<SelectivityBean> getContainerTypeList() {
		List<SelectivityBean> containerTypeList = new ArrayList<>();
		try {
			containerTypeList = jdbcTemplate.query(LegalQueryUtil.GET_CONTAINER_TYPE_LIST, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
		} catch(Exception e) {
			e.printStackTrace();
		}
		return containerTypeList;
	}

	// Item 12: lookup container info (type, owner) by container number for the manual + Add flow
	@Override
	public LegalContainerBean getContainerInfo(String containerNo) {
		LegalContainerBean bean = new LegalContainerBean();
		try {
			bean = jdbcTemplate.queryForObject(
				LegalQueryUtil.GET_CONTAINER_INFO_BY_NO,
				new Object[] { containerNo },
				new BeanPropertyRowMapper<LegalContainerBean>(LegalContainerBean.class)
			);
			bean.setSuccess(true);
		} catch (DataAccessException e) {
			// no match — return an empty bean with success=false so the UI just leaves fields blank
			bean.setSuccess(false);
		} catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
		}
		return bean;
	}

	// Item 10 (Option A): Insurance policy dropdown for Legal Claim form
	@Override
	public List<SelectivityBean> getInsurancePolicyList() {
		List<SelectivityBean> list = new ArrayList<>();
		try {
			list = jdbcTemplate.query(
				LegalQueryUtil.GET_INSURANCE_POLICY_LIST,
				new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class)
			);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	// Item 10 (Option A): given a policy + claim type, return the matching deductible (USD).
	// Returns null when no row matches — caller decides what to show.
	@Override
	public Double getDeductibleByPolicyAndClaimType(String policyNumber, String claimType) {
		try {
			return jdbcTemplate.queryForObject(
				LegalQueryUtil.GET_DEDUCTIBLE_BY_POLICY_AND_CLAIM_TYPE,
				new Object[] { policyNumber, claimType },
				Double.class
			);
		} catch (DataAccessException e) {
			return null;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	// Manager approval routing (2026-05-08)
	@Override
	public List<SelectivityBean> getEmployeeList() {
		List<SelectivityBean> list = new ArrayList<>();
		try {
			list = jdbcTemplate.query(
				LegalQueryUtil.GET_EMPLOYEE_LIST,
				new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class)
			);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	// Approve: set approval_status=APPROVED on the claim AND flip legal_stage to "Closed"
	// in legal_claims_dtl.  We resolve the Closed stage code at runtime (don't hardcode L0003).
	// The UPDATE is gated on approver_id = current user + status PENDING — so a user can't
	// approve someone else's claim or re-approve.
	@Override
	public LegalResultBean approveClaim(String claimCode, String remarks) {
		LegalResultBean result = new LegalResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String currentUser = userDetails.getUserId();

			int rows = jdbcTemplate.update(
				LegalQueryUtil.APPROVE_CLAIM,
				remarks, currentUser, claimCode, currentUser
			);
			if (rows == 0) {
				result.setSuccess(false);
				result.setMessage("Approval failed — claim not found, not pending, or you are not the assigned approver.");
				return result;
			}

			// resolve "Closed" code from legal_stage so we don't hardcode L0003
			String closedCode = null;
			try {
				closedCode = jdbcTemplate.queryForObject(
					LegalQueryUtil.GET_LEGAL_STAGE_CODE_BY_NAME,
					new Object[] { "Closed" },
					String.class
				);
			} catch (Exception ignored) { /* fall through */ }

			if (closedCode != null) {
				jdbcTemplate.update(LegalQueryUtil.APPROVE_CLAIM_STAGE, closedCode, claimCode);
				// Tracking tab (2026-07-27): log the auto-flip to Closed with the approval remarks.
				jdbcTemplate.update(LegalQueryUtil.SAVE_STAGE_LOG,
					new Object[] { claimCode, closedCode, currentUser, remarks });
			}

			result.setSuccess(true);
			result.setMessage("Claim approved and closed.");
		} catch (Exception e) {
			e.printStackTrace();
			result.setSuccess(false);
			result.setMessage("Error during approval.");
		}
		return result;
	}

	// Reject: status REJECTED + remarks; stage stays at Request to Close so the user can revise.
	@Override
	public LegalResultBean rejectClaim(String claimCode, String remarks) {
		LegalResultBean result = new LegalResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String currentUser = userDetails.getUserId();

			int rows = jdbcTemplate.update(
				LegalQueryUtil.REJECT_CLAIM,
				remarks, currentUser, claimCode, currentUser
			);
			if (rows == 0) {
				result.setSuccess(false);
				result.setMessage("Reject failed — claim not found, not pending, or you are not the assigned approver.");
				return result;
			}
			result.setSuccess(true);
			result.setMessage("Claim rejected. The originator can revise and resubmit.");
		} catch (Exception e) {
			e.printStackTrace();
			result.setSuccess(false);
			result.setMessage("Error during rejection.");
		}
		return result;
	}

}
