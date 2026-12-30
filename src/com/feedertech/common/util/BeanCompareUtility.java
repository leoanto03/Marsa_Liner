package com.feedertech.common.util;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

import org.apache.commons.beanutils.BeanMap;
import org.apache.commons.beanutils.PropertyUtilsBean;

public class BeanCompareUtility {
	/**
	 * 
	 * @param oldObject
	 * @param newObject
	 * @param notToCompare
	 *            should contain the list with the name of the field e.g. pol,
	 *            pod..
	 * @return This will not compare the
	 * @throws IllegalAccessException
	 * @throws InvocationTargetException
	 * @throws NoSuchMethodException
	 */
	public static boolean isChanged(Object oldObject, Object newObject, ArrayList<String> notToCompare) throws IllegalAccessException,
			InvocationTargetException, NoSuchMethodException {
		BeanMap map = new BeanMap(oldObject);

		PropertyUtilsBean propUtils = new PropertyUtilsBean();

		for (Object propNameObject : map.keySet()) {
			if (isCollection(propNameObject)) {
				continue;
			}
			String propertyName = (String) propNameObject;
			if (notToCompare.contains(propertyName)) {
				continue;
			}
			Object property1 = propUtils.getProperty(oldObject, propertyName);
			Object property2 = propUtils.getProperty(newObject, propertyName);
			if (!checkNullObject(property1).equals(checkNullObject(property2))) {
				return true;
			}
		}
		return false;

	}

	/**
	 * 
	 * @param oldObject
	 * @param newObject
	 * @return true if changes found
	 * @throws IllegalAccessException
	 * @throws InvocationTargetException
	 * @throws NoSuchMethodException
	 */
	public static boolean isChanged(Object oldObject, Object newObject) throws IllegalAccessException, InvocationTargetException,
			NoSuchMethodException {
		BeanMap map = new BeanMap(oldObject);

		PropertyUtilsBean propUtils = new PropertyUtilsBean();

		for (Object propNameObject : map.keySet()) {
			//if (isCollection(propNameObject)) {
			//	continue;
			//}
			String propertyName = (String) propNameObject;
			Object property1 = propUtils.getProperty(oldObject, propertyName);
			Object property2 = propUtils.getProperty(newObject, propertyName);
//			System.out.println(propertyName+""+ checkNullObject(property1) +""+checkNullObject(property2)+ "---"+checkNullObject(property1).equals(checkNullObject(property2)));
			if (!checkNullObject(property1).equals(checkNullObject(property2))) {
				return true;
			}
		}
		return false;

	}

	private static Object checkNullObject(Object value) {

		Object t = "";
		try {
			if (value == null || value =="null") {
				value = "";
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}

	public static boolean isClassCollection(Class c) {
		return Collection.class.isAssignableFrom(c) || Map.class.isAssignableFrom(c);
	}

	public static boolean isCollection(Object ob) {
		return ob != null && isClassCollection(ob.getClass());
	}
	public static String checkNullData(String value) {
		try {
			value = value == null || value.isEmpty() || value.trim() == "null" ? "" : value.trim();
		} catch (Exception e) {
			return "";
		}
		return value;
	}
}
