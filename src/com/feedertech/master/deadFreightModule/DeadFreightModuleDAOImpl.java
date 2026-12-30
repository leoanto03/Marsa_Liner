package com.feedertech.master.deadFreightModule;

import java.util.ArrayList;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserDetail;

import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.springframework.core.io.ClassPathResource;

@Repository 
@Transactional
public class DeadFreightModuleDAOImpl implements DeadFreightModuleDAO{

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public DeadFreightModuleBean save(DeadFreightModuleBean bean) {
		// TODO Auto-generated method stub
		
		DeadFreightModuleBean result = new DeadFreightModuleBean(); 
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			 String code = jdbcTemplate.queryForObject(
					 DeadFreightModuleQueryUtil.create_id,
     		        new Object[]{},
     		        String.class
     		);     		
			 bean.setCode(code);
		
     		jdbcTemplate.update(
     				DeadFreightModuleQueryUtil.insert,
     				bean.getCode(),
     				bean.getFeederOperator(),          
     				bean.getService(),
     				bean.getVessel(),
     				bean.getRemarks(),
     				bean.getValidFrom(),
     				bean.getValidTill(),
		            userDetails.getUserId()    
		        );	
     		 List<String> freightdtlIds = new ArrayList<>();
     		 if (bean.getFreightdtlList() != null) {
			        for (DeadFreightModuleBean dtl : bean.getFreightdtlList()) {
			            
			            String followId = jdbcTemplate.queryForObject(DeadFreightModuleQueryUtil.dtl_id, String.class);
			            
			            jdbcTemplate.update(DeadFreightModuleQueryUtil.insert_dtl, 
			                                followId,code,dtl.getPol(),dtl.getPolterminal(),dtl.getAmountUsd());
			            
			            freightdtlIds.add(followId); 
			        }
			    }
			    
			    bean.setFollowIds(freightdtlIds); 
			    
			    bean.setSuccess(true);
     		   
     		
     		
		}catch(Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public void insertFiles(String freightID, String fileName, String filepath) {
		// TODO Auto-generated method stub
		try {
			jdbcTemplate.update(DeadFreightModuleQueryUtil. Insert_Files, new Object[] { freightID, fileName, filepath });

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		
	}

	@Override
	public DeadFreightModuleBean getEdit(String id) {
		// TODO Auto-generated method stub
		DeadFreightModuleBean edit = new DeadFreightModuleBean();
		try {
			edit = jdbcTemplate.queryForObject(DeadFreightModuleQueryUtil.edit, new BeanPropertyRowMapper<>(DeadFreightModuleBean.class), id);			
			List<DeadFreightModuleBean> fileList =
	                jdbcTemplate.query(DeadFreightModuleQueryUtil.edit_files, new BeanPropertyRowMapper<>(DeadFreightModuleBean.class), id );	
			
	        List<DeadFreightModuleBean> freightdtlList = jdbcTemplate.query(
	                DeadFreightModuleQueryUtil.edit_dtl, 
	                new BeanPropertyRowMapper<>(DeadFreightModuleBean.class), id);

	       
			 edit.setFiles(fileList);
			 edit.setFreightdtlList(freightdtlList);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return edit;
	}

	
	@Override
	public DeadFreightModuleBean update(DeadFreightModuleBean updateBean) {
	    UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	    try {
	        jdbcTemplate.update(DeadFreightModuleQueryUtil.update,
	            updateBean.getFeederOperator(), updateBean.getService(), updateBean.getVessel(),
	            updateBean.getValidFrom(), updateBean.getValidTill(), updateBean.getRemarks(),
	            userDetails.getUserId(), updateBean.getCode());

	        if (updateBean.getDeletedList() != null && !updateBean.getDeletedList().isEmpty()) {
	            for (String deleteId : updateBean.getDeletedList()) {
	                jdbcTemplate.update(DeadFreightModuleQueryUtil.delete_edit_dtl, deleteId);
	            }
	        }

	        List<String> freightdtlIds = new ArrayList<>();
	        if (updateBean.getFreightdtlList() != null) {
	            for (DeadFreightModuleBean dtlRow : updateBean.getFreightdtlList()) {
	                String currentFreightId = dtlRow.getFreightDtlId();
	                
	                	if (currentFreightId == null || currentFreightId.isEmpty() || currentFreightId.equals("0")) {
	                    currentFreightId = jdbcTemplate.queryForObject(DeadFreightModuleQueryUtil.dtl_id, String.class);
	                    jdbcTemplate.update(DeadFreightModuleQueryUtil.insert_dtl,
	                        currentFreightId, updateBean.getCode(), dtlRow.getPol(), dtlRow.getPolterminal(), dtlRow.getAmountUsd());
	                } else {
	            
	                  
	                    jdbcTemplate.update(DeadFreightModuleQueryUtil.update_dtl,
	                        dtlRow.getPol(), dtlRow.getPolterminal(), dtlRow.getAmountUsd(), currentFreightId);
	                }
	                freightdtlIds.add(currentFreightId);
	            }
	        }
	        updateBean.setFollowIds(freightdtlIds);
	        updateBean.setSuccess(true);

	    } catch(Exception e) {
	        e.printStackTrace();
	        updateBean.setSuccess(false);
	        updateBean.setMessage(e.getMessage()); 
	    }
	    return updateBean;
	}
	@Override
	public boolean delete(String id) {
		// TODO Auto-generated method stub
		
		DeadFreightModuleBean bean = new DeadFreightModuleBean();
		boolean isDeleted = false;
		boolean isSuccess = true;
		try {	
			
			int dtl = jdbcTemplate.update(DeadFreightModuleQueryUtil.delete_dtl,id);
			int file = jdbcTemplate.update(DeadFreightModuleQueryUtil.delete_file,id);
			int rowsAffected=jdbcTemplate.update(DeadFreightModuleQueryUtil.delete,id);
			 if(rowsAffected > 0 || file>0  || dtl>0) {
		            isDeleted = true;
		            bean.setSuccess(true);
		        }			
		}catch(Exception e) {
			e.printStackTrace();
			isSuccess = false;
			bean.setSuccess(isSuccess);
		}
		return isDeleted;
	}

	@Override
	public List<DeadFreightModuleBean> getList() {
		// TODO Auto-generated method stub
		List<DeadFreightModuleBean> list = new ArrayList<DeadFreightModuleBean>();		 				 
		try {
			list = jdbcTemplate.query(DeadFreightModuleQueryUtil.list,new BeanPropertyRowMapper<DeadFreightModuleBean>(DeadFreightModuleBean.class));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	
	@Override
    public List<SelectivityBean> getPartyList() {
        return jdbcTemplate.query(DeadFreightModuleQueryUtil.get_party_list, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
    }

    @Override
    public List<SelectivityBean> getServiceList() {
        return jdbcTemplate.query(DeadFreightModuleQueryUtil.get_service_list, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
    }

    @Override
    public List<SelectivityBean> getRotation(String serviceCode) {
        return jdbcTemplate.query(DeadFreightModuleQueryUtil.get_rotation, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class), serviceCode);
    }

    @Override
    public void uploadSigned(String code, String fileName, String filePath) {
        UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String uploadedBy = (userDetails != null) ? userDetails.getUserId() : null;
        jdbcTemplate.update(DeadFreightModuleQueryUtil.upload_signed, code, fileName, filePath, uploadedBy);
    }

    @Override
    public List<DeadFreightSignedBean> getSignedList(String code) {
        return jdbcTemplate.query(DeadFreightModuleQueryUtil.get_signed,
            new BeanPropertyRowMapper<DeadFreightSignedBean>(DeadFreightSignedBean.class), code);
    }

    @Override
    public boolean deleteSigned(String signedId) {
        try {
            jdbcTemplate.update(DeadFreightModuleQueryUtil.delete_signed, Integer.parseInt(signedId));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public String generateDoc(String code, String outPath) throws Exception {
        DeadFreightModuleBean data = jdbcTemplate.queryForObject(
            DeadFreightModuleQueryUtil.get_doc_data,
            new BeanPropertyRowMapper<DeadFreightModuleBean>(DeadFreightModuleBean.class), code);

        ClassPathResource resource = new ClassPathResource("reportHeader/DeadFreight_Slot_Agreement.docx");
        InputStream fis = resource.getInputStream();
        XWPFDocument document = new XWPFDocument(fis);

        Map<String, String> values = new HashMap<>();
        values.put("${CHARTERER}", data.getFeederOperator());
        values.put("${SERVICE}", data.getService());
        values.put("${VESSEL}", data.getVessel());
        values.put("${AGR_DATE}", data.getValidFrom());

        List<String> rotPorts = jdbcTemplate.queryForList(DeadFreightModuleQueryUtil.get_doc_rotation, String.class, code);
        values.put("${ROTATION}", (rotPorts != null && !rotPorts.isEmpty()) ? String.join(" - ", rotPorts) : "");

        replacePlaceholders(document, values);

        String outputFile = outPath + ".docx";
        try (FileOutputStream fos = new FileOutputStream(outputFile)) {
            document.write(fos);
        }
        fis.close();
        return outputFile;
    }

    private void replacePlaceholders(XWPFDocument document, Map<String, String> values) {
        for (XWPFParagraph paragraph : document.getParagraphs()) {
            replaceInParagraph(paragraph, values);
        }
        for (XWPFTable table : document.getTables()) {
            for (XWPFTableRow row : table.getRows()) {
                for (XWPFTableCell cell : row.getTableCells()) {
                    for (XWPFParagraph paragraph : cell.getParagraphs()) {
                        replaceInParagraph(paragraph, values);
                    }
                }
            }
        }
    }

    private void replaceInParagraph(XWPFParagraph paragraph, Map<String, String> values) {
        String text = paragraph.getText();
        if (text == null || text.isEmpty()) return;
        boolean changed = false;
        for (Map.Entry<String, String> e : values.entrySet()) {
            String key = e.getKey();
            String value = e.getValue() == null ? "" : e.getValue();
            if (key != null && text.contains(key)) {
                text = text.replace(key, value);
                changed = true;
            }
        }
        if (!changed) return;
        int numRuns = paragraph.getRuns().size();
        for (int i = numRuns - 1; i >= 0; i--) {
            paragraph.removeRun(i);
        }
        XWPFRun run = paragraph.createRun();
        run.setText(text);
        run.setColor("000000");
    }

    @Override
    public List<SelectivityBean> getVesselList() {
        return jdbcTemplate.query(DeadFreightModuleQueryUtil.get_vessel_list, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
    }

    @Override
	public List<SelectivityBean> getTermlist(String serviceCode) {
		return jdbcTemplate.query(DeadFreightModuleQueryUtil.get_terminal, 
               new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
	}

	@Override
	public List<SelectivityBean> getPortList(String polterminal) {
		return jdbcTemplate.query(DeadFreightModuleQueryUtil.get_port, 
               new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
	}


}
