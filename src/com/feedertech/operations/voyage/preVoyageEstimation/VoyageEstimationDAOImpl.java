package com.feedertech.operations.voyage.preVoyageEstimation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.btlreports.BtLReportsBean;


@Repository
public class VoyageEstimationDAOImpl implements VoyageEstimationDAO {

	@Autowired
    JdbcTemplate jdbcTemplate;

    @Autowired
    NamedParameterJdbcTemplate namedParameterJdbcTemplate;
    
    @Override
    public Boolean isExist(String vesselCode, String voyageNo) {

        String sql = "SELECT COUNT(1) FROM voyage_estimation_hdr " +
                     "WHERE vessel_code = ? AND voyage_no = ?";

        Integer count = jdbcTemplate.queryForObject(
                sql,
                new Object[]{ vesselCode, voyageNo },
                Integer.class
        );

        return count != null && count > 0;
    }
    
    @Override
    public VoyageEstimationResultBean getList(VoyageEstimationResultBean bean) {
        VoyageEstimationResultBean resultBean = new VoyageEstimationResultBean();
        List<VoyageEstimationHeaderBean> list = new ArrayList<>();
        try {
            String query = VoyageEstimationQueryUtil.GET_LIST;
            
           list = jdbcTemplate.query(query, 
                    new BeanPropertyRowMapper<>(VoyageEstimationHeaderBean.class));
            
            resultBean.setList(list);
            resultBean.setSuccess(true);
        } catch (Exception e) {
            e.printStackTrace();
            resultBean.setSuccess(false);
            resultBean.setMessage("Error fetching list: " + e.getMessage());
        }
        return resultBean;
    }

    @Override
    public synchronized Boolean saveVoyEstimation(VoyageEstimationResultBean resultBean) {
    	try {
            UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            String createdBy = userDetails.getUserId();

            String getVoyageEstAutoIncrement = jdbcTemplate.queryForObject(
                VoyageEstimationQueryUtil.GET_AUTO_GENERATE_NUMBER, String.class);

            VoyageEstimationHeaderBean hdr = resultBean.getHeader();
            ObjectMapper mapper = new ObjectMapper();
            
            String matrixJson = mapper.writeValueAsString(resultBean.getMatrixData());

            Object[] hdrParams = new Object[] {
                getVoyageEstAutoIncrement, hdr.getVesselCode(), hdr.getVoyageNo(),
                hdr.getPoc(), hdr.getRvdays(), hdr.getCharter_hire(), hdr.getEff_teu(),
                hdr.getEff_teu_weight(), hdr.getVlsoSea(),  hdr.getVlsoPort(),  hdr.getVlsoPrice(),
                hdr.getMgoSea(),  hdr.getMgoPort(),  hdr.getMgoPrice(),  hdr.getGp1(),
                hdr.getGp2(),  hdr.getGp3(),   hdr.getOtherCharge(),  hdr.getRoundOffCost(),
                hdr.getActRvdays(), hdr.getActVlsoSea(), hdr.getActVlsoPort(), hdr.getActVlsoPrice(),
                hdr.getActMgoSea(), hdr.getActMgoPort(), hdr.getActMgoPrice(),
                hdr.getActOtherCharge(), hdr.getActRoundOffCost(),
                matrixJson,
                hdr.getGp4(), hdr.getGp5(), hdr.getServiceType(),
                hdr.getSalesRemarks(), hdr.getTradeRemarks(), hdr.getOpsRemarks(), hdr.getActPl(),
                hdr.getEwri(), hdr.getActEwri(), hdr.getMisc(), hdr.getActMisc(),
                createdBy
            };
            
            int detailValue = jdbcTemplate.update(VoyageEstimationQueryUtil.INSERT_HDR, hdrParams);

            if (detailValue > 0) {
                // 4. Insert Port Details (Tab 1) linking with the Manual ID
                if (resultBean.getPortDetails() != null) {
                    for (PortDetailBean p : resultBean.getPortDetails()) {
                        Object[] portParams = new Object[] {
                            getVoyageEstAutoIncrement, p.getPortName(), p.getDistance(),
                            p.getEca(), p.getWeather(), p.getSpeed(), p.getPortCharge(), p.getArrival(),p.getDeparture(),p.getSeadays(),p.getPortdays(),
                            p.getActDistance(), p.getActEca(), p.getActWeather(), p.getActSpeed(),
                            p.getActPortCharge(), p.getActArrival(), p.getActDeparture(), p.getActSeadays(), p.getActPortdays(),
                            p.getRemarks()
                        };
                        jdbcTemplate.update(VoyageEstimationQueryUtil.INSERT_DTL, portParams);
                    }
                }

                // 5. Insert Sector Legs (Tab 1) linking with the Manual ID
                if (resultBean.getSectorLegs() != null) {
                    for (VoyageSectorLegBean s : resultBean.getSectorLegs()) {
                        Object[] sectorParams = new Object[] { 
                            getVoyageEstAutoIncrement, s.getDirection(), 
                            s.getPolIndex(), s.getPodIndex() 
                        };
                        jdbcTemplate.update(VoyageEstimationQueryUtil.INSERT_SECTOR, sectorParams);
                    }
                }
            }

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    
    @Override
    public VoyageEstimationResultBean getEditData(String id) {
        VoyageEstimationResultBean result = new VoyageEstimationResultBean();
        try {
            // 1. Fetch Header
            VoyageEstimationHeaderBean header = jdbcTemplate.queryForObject(
                VoyageEstimationQueryUtil.SELECT_HDR_BY_ID, 
                new Object[]{id}, 
                new BeanPropertyRowMapper<>(VoyageEstimationHeaderBean.class));
                
            // 2. Map JSONB Matrix back to MatrixData List
            if (header.getMatrixJson() != null && !header.getMatrixJson().isEmpty()) {
                ObjectMapper mapper = new ObjectMapper();
                List<VoyEstWorksheetBean> matrixData = mapper.readValue(
                        header.getMatrixJson(), 
                        new TypeReference<List<VoyEstWorksheetBean>>() {} 
                    );
                result.setMatrixData(matrixData);
            }

            // 3. Fetch Detail Tables
            result.setPortDetails(jdbcTemplate.query(VoyageEstimationQueryUtil.SELECT_DTL_BY_HDR, 
                new Object[]{id}, new BeanPropertyRowMapper<>(PortDetailBean.class)));
                
            result.setSectorLegs(jdbcTemplate.query(VoyageEstimationQueryUtil.SELECT_SECTOR_BY_HDR, 
                new Object[]{id}, new BeanPropertyRowMapper<>(VoyageSectorLegBean.class)));

            result.setHeader(header);
            result.setSuccess(true);
        } catch (Exception e) {
            e.printStackTrace();
            result.setSuccess(false);
            result.setMessage("Error loading estimation: " + e.getMessage());
        }
        return result;
    }
    
    
    @Override
    public VoyageEstimationResultBean getDeleteData(String id) {
    	VoyageEstimationResultBean resultBean = new VoyageEstimationResultBean();
        try {

            int rowsAffected = jdbcTemplate.update("DELETE FROM voyage_estimation_hdr WHERE voyage_est_id = ?", id);

            if (rowsAffected > 0) {
                resultBean.setSuccess(true);
                resultBean.setMessage("Voyage Estimation deleted successfully.");
            } else {
                resultBean.setSuccess(false);
                resultBean.setMessage("Record not found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            resultBean.setSuccess(false);
            resultBean.setMessage("Error occurred while deleting: " + e.getMessage());
        }
        return resultBean;
    }
    
    
    @Override
    public synchronized Boolean updateVoyEstimation(VoyageEstimationResultBean resultBean) {
        try {

        	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            String modifiedBy = userDetails.getUserId();

            VoyageEstimationHeaderBean hdr = resultBean.getHeader();
            String hdrId = hdr.getVoyageEstId(); 
            
            ObjectMapper mapper = new ObjectMapper();
            String matrixJson = mapper.writeValueAsString(resultBean.getMatrixData());

            // 2. Update Header Record
            Object[] hdrParams = new Object[] {
                hdr.getVesselCode(), hdr.getVoyageNo(), hdr.getPoc(), hdr.getRvdays(),
                hdr.getCharter_hire(), hdr.getEff_teu(), hdr.getEff_teu_weight(),
                hdr.getVlsoSea(), hdr.getVlsoPort(), hdr.getVlsoPrice(),
                hdr.getMgoSea(), hdr.getMgoPort(), hdr.getMgoPrice(),
                hdr.getGp1(), hdr.getGp2(), hdr.getGp3(),
                hdr.getOtherCharge(), hdr.getRoundOffCost(),
                hdr.getActRvdays(), hdr.getActVlsoSea(), hdr.getActVlsoPort(), hdr.getActVlsoPrice(),
                hdr.getActMgoSea(), hdr.getActMgoPort(), hdr.getActMgoPrice(),
                hdr.getActOtherCharge(), hdr.getActRoundOffCost(), matrixJson,
                hdr.getGp4(), hdr.getGp5(), hdr.getServiceType(),
                hdr.getSalesRemarks(), hdr.getTradeRemarks(), hdr.getOpsRemarks(), hdr.getActPl(),
                hdr.getEwri(), hdr.getActEwri(), hdr.getMisc(), hdr.getActMisc(),
                modifiedBy, hdrId
            };
            jdbcTemplate.update(VoyageEstimationQueryUtil.UPDATE_HDR, hdrParams);

            jdbcTemplate.update(VoyageEstimationQueryUtil.DELETE_DTL_BY_HDR, hdrId);
            jdbcTemplate.update(VoyageEstimationQueryUtil.DELETE_SECTOR_BY_HDR, hdrId);

            if (resultBean.getPortDetails() != null) {
                for (PortDetailBean p : resultBean.getPortDetails()) {
                    Object[] portParams = new Object[] {
                        hdrId, p.getPortName(), p.getDistance(), p.getEca(),
                        p.getWeather(), p.getSpeed(), p.getPortCharge(),
                        p.getArrival(), p.getDeparture(),p.getSeadays(),p.getPortdays(),
                        p.getActDistance(), p.getActEca(), p.getActWeather(), p.getActSpeed(),
                        p.getActPortCharge(), p.getActArrival(), p.getActDeparture(), p.getActSeadays(), p.getActPortdays(),
                        p.getRemarks()
                    };
                    jdbcTemplate.update(VoyageEstimationQueryUtil.INSERT_DTL, portParams);
                }
            }

            // 5. Re-Insert Sector Legs (Tab 1 Sync)
            if (resultBean.getSectorLegs() != null) {
                for (VoyageSectorLegBean s : resultBean.getSectorLegs()) {
                    Object[] sectorParams = new Object[] { 
                        hdrId, s.getDirection(), s.getPolIndex(), s.getPodIndex() 
                    };
                    jdbcTemplate.update(VoyageEstimationQueryUtil.INSERT_SECTOR, sectorParams);
                }
            }

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Sailed figures for a voyage - loading + BL-wise invoiced revenue per POL/POD,
     * and the actual berthing / sailing of each port call.
     */
    @Override
    public VoyageEstimationResultBean getActuals(String voyageId) {
        VoyageEstimationResultBean result = new VoyageEstimationResultBean();
        try {
            Map<String, Object> params = new HashMap<String, Object>();
            params.put("voyageId", voyageId);

            result.setActualLoading(namedParameterJdbcTemplate.query(
                    VoyageEstimationQueryUtil.GET_ACTUAL_LOADING, params,
                    new BeanPropertyRowMapper<VoyEstActualBean>(VoyEstActualBean.class)));

            result.setActualPortTimes(namedParameterJdbcTemplate.query(
                    VoyageEstimationQueryUtil.GET_ACTUAL_PORT_TIMES, params,
                    new BeanPropertyRowMapper<VoyEstPortTimeBean>(VoyEstPortTimeBean.class)));

            /*
             * Cost, bunker and R/V days of the sailed voyage. voyage_details is the primary
             * source, voyage_costing_summary / bunker_consumption back it up, and the port
             * reports give R/V days while the voyage is still running. Always one row back.
             */
            result.setActualCosting(namedParameterJdbcTemplate.queryForObject(
                    VoyageEstimationQueryUtil.GET_ACTUAL_COSTING, params,
                    new BeanPropertyRowMapper<VoyEstCostActualBean>(VoyEstCostActualBean.class)));

            // free-text voyage numbers ('tba') match no voyage - the header then stays blank
            List<VoyageEstimationHeaderBean> info = namedParameterJdbcTemplate.query(
                    VoyageEstimationQueryUtil.GET_VOYAGE_INFO, params,
                    new BeanPropertyRowMapper<VoyageEstimationHeaderBean>(VoyageEstimationHeaderBean.class));
            result.setVoyageInfo(info.isEmpty() ? null : info.get(0));

            result.setSuccess(true);
        } catch (DataAccessException e) {
            e.printStackTrace();
            result.setSuccess(false);
            result.setMessage("Error fetching voyage actuals: " + e.getMessage());
        }
        return result;
    }

    /**
     * Copies a forecast into the next version of the same voyage ("MRVI-2603 (n)").
     * Failures are rethrown so the service's transaction rolls the whole copy back.
     */
    @Override
    public synchronized VoyageEstimationHeaderBean duplicateVoyEstimation(String sourceId) {
        try {
            UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

            Integer versionNo = jdbcTemplate.queryForObject(VoyageEstimationQueryUtil.NEXT_VERSION_NO,
                    new Object[] { sourceId }, Integer.class);
            if (versionNo == null) {
                throw new IllegalArgumentException("Forecast " + sourceId + " not found.");
            }

            String newId = jdbcTemplate.queryForObject(VoyageEstimationQueryUtil.GET_AUTO_GENERATE_NUMBER, String.class);

            int copied = jdbcTemplate.update(VoyageEstimationQueryUtil.DUPLICATE_HDR,
                    newId, versionNo, userDetails.getUserId(), sourceId);
            if (copied == 0) {
                throw new IllegalArgumentException("Forecast " + sourceId + " not found.");
            }
            jdbcTemplate.update(VoyageEstimationQueryUtil.DUPLICATE_DTL, newId, sourceId);
            jdbcTemplate.update(VoyageEstimationQueryUtil.DUPLICATE_SECTOR, newId, sourceId);

            VoyageEstimationHeaderBean copy = new VoyageEstimationHeaderBean();
            copy.setVoyageEstId(newId);
            copy.setVersionNo(versionNo);
            return copy;
        } catch (DataAccessException e) {
            e.printStackTrace();
            throw new RuntimeException("Could not duplicate the forecast: " + e.getMostSpecificCause().getMessage(), e);
        }
    }

    /** Makes this version the voyage's only Final. */
    @Override
    public void finalizeVoyEstimation(String id) {
        try {
            UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

            jdbcTemplate.update(VoyageEstimationQueryUtil.CLEAR_FINAL, id);
            int marked = jdbcTemplate.update(VoyageEstimationQueryUtil.SET_FINAL, userDetails.getUserId(), id);
            if (marked == 0) {
                throw new IllegalArgumentException("Forecast " + id + " not found.");
            }
        } catch (DataAccessException e) {
            e.printStackTrace();
            throw new RuntimeException("Could not finalize the forecast: " + e.getMostSpecificCause().getMessage(), e);
        }
    }

    /** Management Review Status / Remarks from the list page, stamped with who saved them. */
    @Override
    public void saveMgmtReview(String id, String status, String remarks) {
        try {
            UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

            int saved = jdbcTemplate.update(VoyageEstimationQueryUtil.SAVE_MGMT_REVIEW,
                    status, remarks, userDetails.getUserId(), id);
            if (saved == 0) {
                throw new IllegalArgumentException("Forecast " + id + " not found.");
            }
        } catch (DataAccessException e) {
            e.printStackTrace();
            throw new RuntimeException("Could not save the review: " + e.getMostSpecificCause().getMessage(), e);
        }
    }

    /** ISO port code for each code used in the estimate rotation. */
    @Override
    public Map<String, String> getPortIsoMap(List<String> portCodes) {
        Map<String, String> isoMap = new HashMap<String, String>();
        if (portCodes == null || portCodes.isEmpty()) {
            return isoMap;
        }
        try {
            Map<String, Object> params = new HashMap<String, Object>();
            params.put("portCodes", portCodes);

            List<Map<String, Object>> rows = namedParameterJdbcTemplate.queryForList(
                    VoyageEstimationQueryUtil.GET_PORT_ISO_MAP, params);

            for (Map<String, Object> row : rows) {
                Object code = row.get("portcode");
                Object iso = row.get("portiso");
                if (code != null) {
                    isoMap.put(String.valueOf(code).trim(),
                            iso == null ? String.valueOf(code).trim() : String.valueOf(iso).trim());
                }
            }
        } catch (DataAccessException e) {
            e.printStackTrace();
        }
        return isoMap;
    }

}
