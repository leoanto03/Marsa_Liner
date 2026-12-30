package com.feedertech.master.legalStage;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.master.user.UserDetail;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

@Repository
@Transactional
public class LegalStageDAOImpl implements LegalStageDAO {

    private static final Logger LOGGER = Logger.getLogger(LegalStageDAOImpl.class);

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<LegalStageBean> getList() {
        List<LegalStageBean> list = new ArrayList<>();
        try {
            list = jdbcTemplate.query(
                LegalStageQueryUtil.list,
                new BeanPropertyRowMapper<>(LegalStageBean.class)
            );
        } catch (Exception e) {
            LOGGER.error("Error in getList()", e);
        }
        return list;
    }

    @Override
    public LegalStageBean insert(LegalStageBean bean) {
        LegalStageBean result = new LegalStageBean();
       
        //username get from user master 
        UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        try {
            int count = jdbcTemplate.queryForObject(
                LegalStageQueryUtil.CHECK_DUPLICATE_NAME,
                Integer.class,
                bean.getLegalName()
            );

            if (count > 0) {
                result.setIsSuccess(false);
                result.setMessage("Legal Name already exists!");
                return result;
            }

            // Generate legal code
            String legalCode = jdbcTemplate.queryForObject(
                LegalStageQueryUtil.edit_code,
                String.class
            );
            bean.setLegalCode(legalCode);

            int rows = jdbcTemplate.update(
                LegalStageQueryUtil.insert,
                bean.getLegalCode(),
                bean.getLegalName(),
                bean.getStatus(),
                bean.getFlowOrderNo(),
                
                userDetails.getUserId()
            );

            if (rows > 0) {
                result.setIsSuccess(true);
                result.setMessage("Inserted Successfully!");
            } else {
                result.setIsSuccess(false);
                result.setMessage("Insert Failed!");
            }

        } catch (Exception e) {
            LOGGER.error("Error in insert()", e);
            result.setIsSuccess(false);
            result.setMessage("Error during insert");
        }
        return result;
    }

    @Override
    public LegalStageBean getEdit(String id) {
        LegalStageBean bean = null;
        try {
            bean = jdbcTemplate.queryForObject(
                LegalStageQueryUtil.edit,
                new BeanPropertyRowMapper<>(LegalStageBean.class),
                id
            );
        } catch (DataAccessException e) {
            LOGGER.error("Error in getEdit()", e);
        }
        return bean;
    }

    @Override
    public LegalStageBean update(LegalStageBean bean) {
        LegalStageBean result = new LegalStageBean();
        UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        try {
            int count = jdbcTemplate.queryForObject(
                LegalStageQueryUtil.CHECK_DUPLICATE_NAME_EXCLUDE_ID,
                Integer.class,
                bean.getLegalName(),
                bean.getLegalCode()
            );

            if (count > 0) {
                result.setIsSuccess(false);
                result.setMessage("Legal Name already exists!");
                return result;
            }

            int rows = jdbcTemplate.update(
                LegalStageQueryUtil.update,
                bean.getLegalName(),
                bean.getStatus(),
                bean.getFlowOrderNo(),
                userDetails.getUserId(),
                bean.getLegalCode()
            );

            if (rows > 0) {
                result.setIsSuccess(true);
                result.setMessage("Updated Successfully!");
            } else {
                result.setIsSuccess(false);
                result.setMessage("Update Failed!");
            }

        } catch (Exception e) {
            LOGGER.error("Error in update()", e);
            result.setIsSuccess(false);
            result.setMessage("Error during update");
        }
        return result;
    }

    @Override
    public boolean delete(String id) {
        try {
            jdbcTemplate.update(LegalStageQueryUtil.delete, id);
            return true;
        } catch (Exception e) {
            LOGGER.error("Error in delete()", e);
            return false;
        }
    }


}
