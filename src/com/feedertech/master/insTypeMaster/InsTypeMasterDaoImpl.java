package com.feedertech.master.insTypeMaster;

import java.util.ArrayList;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.master.user.UserDetail;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
@Repository
@Transactional
public class InsTypeMasterDaoImpl implements InsTypeMasterDao{

    private final static Logger LOGGER = Logger.getLogger(InsTypeMasterDaoImpl.class);

    @Autowired
    JdbcTemplate jdbcTemplate;

    
    @Autowired
    UserLogDAO userlogDao;

    @Override
    public List<InsTypeMasterBean> getList() throws Exception {
        List<InsTypeMasterBean> list = new ArrayList<InsTypeMasterBean>();
        try {
            list = jdbcTemplate.query(InsTypeMasterQueryUtil.GET_LIST, 
                     new BeanPropertyRowMapper<InsTypeMasterBean>(InsTypeMasterBean.class));
        } catch(Exception e) {
            e.printStackTrace();
            LOGGER.error("Error in getList", e);
        }
        return list;
    }

    @Override
    public InsTypeMasterBean save(InsTypeMasterBean bean) throws Exception {
        try {
            int maxseq = jdbcTemplate.queryForObject(InsTypeMasterQueryUtil.GET_MAX_SEQ, Integer.class);
            String insTypeCode = "ITM" + String.format("%03d", maxseq + 1);
            
            UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

            jdbcTemplate.update(InsTypeMasterQueryUtil.INSERT, 
                insTypeCode,
                bean.getInsTypeShortName(),
                bean.getInsTypeName(),
                bean.getInsCategory(),
                bean.isActive(),
                bean.getDescription(),
                bean.getOtherCategory(),
                userDetails.getUsername()
            );

            bean.setSuccess(true);
            bean.setInsTypeCode(insTypeCode);
            
        } catch(DuplicateKeyException e) {
            bean.setSuccess(false);     
            e.printStackTrace();
        } catch(Exception e) {
            bean.setSuccess(false);
            e.printStackTrace();
        }
        return bean;
    }

    @Override
    public InsTypeMasterBean update(InsTypeMasterBean bean) throws Exception {
        try {
            UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

            jdbcTemplate.update(InsTypeMasterQueryUtil.UPDATE,
                bean.getInsTypeShortName(),
                bean.getInsTypeName(),
                bean.getInsCategory(),
                bean.isActive(),
                bean.getDescription(),
                bean.getOtherCategory(),
                userDetails.getUsername(),
                bean.getInsTypeCode()
            );

            bean.setSuccess(true);
            
        } catch(DuplicateKeyException e) {
            bean.setSuccess(false);     
            e.printStackTrace();
        } catch(Exception e) {
            bean.setSuccess(false);
            e.printStackTrace();
        }
        return bean;
    }

    @Override
    public boolean delete(String insTypeCode) throws Exception {
        boolean isDeleted = false;
        try {
            jdbcTemplate.update(InsTypeMasterQueryUtil.DELETE, insTypeCode);
            isDeleted = true;
        } catch(Exception e) {
            e.printStackTrace();
            LOGGER.error("Error in delete", e);
        }
        return isDeleted;
    }

    @Override
    public InsTypeMasterBean getEdit(String insTypeCode) throws Exception {
        InsTypeMasterBean bean = null;
        try {
            List<InsTypeMasterBean> list = jdbcTemplate.query(
                InsTypeMasterQueryUtil.GET_EDIT,
                new Object[] { insTypeCode },
                new BeanPropertyRowMapper<InsTypeMasterBean>(InsTypeMasterBean.class)
            );
            
            if (list != null && list.size() > 0) {
                bean = list.get(0);
            }
        } catch (DataAccessException e) {
            e.printStackTrace();
            LOGGER.error("Error in getEdit", e);
        }
        return bean;
    }

    @Override
    public InsTypeMasterBean Status(InsTypeMasterBean bean) throws Exception {
        try {
            UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

            jdbcTemplate.update(InsTypeMasterQueryUtil.TOGGLE_STATUS,
                bean.isActive(),
                userDetails.getUsername(),
                bean.getInsTypeCode()
            );

            bean.setSuccess(true);
            
        } catch(Exception e) {
            bean.setSuccess(false);
            e.printStackTrace();
        }
        return bean;
    }

	

}
