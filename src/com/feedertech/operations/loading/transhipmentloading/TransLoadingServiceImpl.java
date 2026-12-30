package com.feedertech.operations.loading.transhipmentloading;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TransLoadingServiceImpl implements TransLoadingService {

	@Autowired
	TransLoadingDAO transLoadingDao;

	@Override
	public TransLoadingResultBean popUpData() {
		// TODO Auto-generated method stub
		return transLoadingDao.getpopUpData();
	}

	@Override
	public TransLoadingResultBean getvessel(String pol, String pod) {
		// TODO Auto-generated method stub
		return transLoadingDao.getvessel(pol, pod);
	}

	@Override
	public TransLoadingResultBean getvoyage(String vesselId, String pol, String pod) {
		// TODO Auto-generated method stub
		return transLoadingDao.getvoyage(vesselId, pol, pod);
	}

	@Override
	@Transactional
	public TransLoadingResultBean assignVoyage(TransLoadingResultBean objWholeData, List list) throws Exception {
		// Get the two list
		List<TransLoadingBean> changedList = new ArrayList<TransLoadingBean>();
		List<TransLoadingBean> list2 = list;
		List<TransLoadingBean> list1 = objWholeData.getTranshipmentLoading();

		for (TransLoadingBean x : list1) {
			for (TransLoadingBean y : list2) {
				// business logic here
				if (x.getTransDetailId().equals(y.getTransDetailId())) {
					TransLoadingBean changedBean = this.changedObject(x, y);
					if (changedList != null) {
						changedList.add(changedBean);
					}
				}
			}
		}

		return transLoadingDao.assignVoyage(objWholeData, changedList);
	}

	// passing both results

	public TransLoadingBean changedObject(TransLoadingBean base, TransLoadingBean result) throws Exception {

		TransLoadingBean tobeInserted = new TransLoadingBean();
		boolean isChanged = false;

		Method[] methods = base.getClass().getMethods();
		for (Method method : methods) {
			if (method.getName().startsWith("get")) {
				Method compareMethod = result.getClass().getMethod(method.getName());

				// if the method return type is INT , need to compare the
				// values.

				if ((method.getName().substring(3)).equals("Class")) {
					continue;

				}

				Object baseResult = method.invoke(base);
				Object compareResult = compareMethod.invoke(result);
				String s = method.getName().substring(3);

				Field field = base.getClass().getDeclaredField((Character.toLowerCase(s.charAt(0)) + s.substring(1)));
				/*
				 * if (field.getName().equals("class"))
				 * 
				 * { continue;
				 * 
				 * }
				 */
				field.setAccessible(true);

				/*
				 * System.out.println(Character.toLowerCase(s.charAt(0)) +
				 * s.substring(1)); Field field =
				 * base.getClass().getDeclaredField("m20");
				 */
				Object fieldType = field.getType();

				if (!new EqualsBuilder().append(baseResult, compareResult).isEquals()) {
					if (fieldType.equals(Integer.TYPE)) {
						field.set(tobeInserted, (int) compareResult - (int) baseResult);
						isChanged = true;
						System.out.println("changed");
					} else {
						field.set(tobeInserted, baseResult);
					}
				} else {
					if (fieldType.equals(Integer.TYPE)) {
						field.set(tobeInserted, 0);
					} else {
						field.set(tobeInserted, baseResult);
					}

				}

			}

		}
		if (!isChanged)
			tobeInserted = null;
		return tobeInserted;
	}

	@Override
	public TransLoadingResultBean getPolSeq(String voyageId, String pol) {
		// TODO Auto-generated method stub
		return transLoadingDao.getPolSeq(voyageId, pol);
	}

	@Override
	public TransLoadingResultBean getPodSeq(String voyageId, String pod) {
		// TODO Auto-generated method stub
		return transLoadingDao.getPodSeq(voyageId, pod);
	}

	@Override
	public List<TransLoadingBean> getPopUpValues() {
		return transLoadingDao.getPopUpValues();
	}

	@Override
	public TransLoadingResultBean getSplitingData(String pol, String pod, String fpod, String exvoyage) {
		return transLoadingDao.getSplitingData(pol, pod, fpod, exvoyage);
	}

	@Override
	public TransLoadingResultBean insertBookingEntry(TransLoadingResultBean objWholeData) throws Exception {
		return transLoadingDao.insertBookingEntry(objWholeData);
	}

	@Override
	public List<TransLoadingBean> getSlotMsgData(String loading) {
		return transLoadingDao.getSlotMsgData(loading);
	}

	@Override
	public boolean insertSlotMsg(List<TransLoadingBean> list) {
		return transLoadingDao.insertSlotMsg(list);
	}

	@Override
	public TransLoadingResultBean getExVoyage() {
		return transLoadingDao.getExVoyage();
	}

	@Override
	public String insertRequestAllocation(TransLoadingResultBean objWholeData) {
		return transLoadingDao.insertRequestAllocation(objWholeData);
	}

	@Override
	public List<TransLoadingBean> getRequestSlotMsgData(String bookingdtlId) {
		return transLoadingDao.getRequestSlotMsgData(bookingdtlId);

	}

	@Override
	public boolean insertReqSlotMsg(List<TransLoadingBean> list) {
		return transLoadingDao.insertReqSlotMsg(list);
	}

	@Override
	public String insertRequest(TransLoadingResultBean objWholeData) {
		return transLoadingDao.insertRequest(objWholeData);
	}

	@Override
	public TransLoadingResultBean getRequestData(String pol, String pod, String exvoyage) {
		return transLoadingDao.getRequestData(pol, pod, exvoyage);
	}

	@Override
	public String reAssignRequest(TransLoadingResultBean objWholeData) {
		return transLoadingDao.reAssignRequest(objWholeData);
	}

	@Override
	public TransLoadingResultBean getDataExists(String pol, String pod) {
		return transLoadingDao.getDataExists(pol, pod);
	}

	@Override
	public TransLoadingResultBean getSameIsoCodePort(String Port) {
		return transLoadingDao.getSameIsoCodePort(Port);
	}

	@Override
	public String updateTrashipmentBooking(TransLoadingResultBean objWholeData) {
		return transLoadingDao.updateTrashipmentBooking(objWholeData);
	}

	@Override
	public TransLoadingResultBean getEtaEtdSeq(String voyageId, String pol, String polSequence) {
		// TODO Auto-generated method stub
		return transLoadingDao.getEtaEtdSeq(voyageId, pol ,polSequence );
	}

	@Override
	public TransLoadingResultBean getminvessel(TransLoadingResultBean objWholeData) {
		// TODO Auto-generated method stub
		return transLoadingDao.getminvessel(objWholeData);
	}

	@Override
	public List<TransLoadingBean> getHoldContainerData(String bookingdtlId) {
		// TODO Auto-generated method stub
		return transLoadingDao.getHoldContainerData(bookingdtlId);
	}

	@Override
	public boolean holdContainer(List<TransLoadingBean> list) {
		// TODO Auto-generated method stub
		return transLoadingDao.holdContainer(list);
	}
}