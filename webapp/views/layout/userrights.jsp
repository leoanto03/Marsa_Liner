<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<c:set scope="session" var="add">
 <spring:eval expression="@propertyConfigurer.getProperty('user.rights.form.add')" />
</c:set>
<c:set scope="session" var="approve">
 <spring:eval expression="@propertyConfigurer.getProperty('user.rights.form.approve')" />
</c:set>
<c:set scope="session" var="advice">
 <spring:eval expression="@propertyConfigurer.getProperty('user.rights.form.advice')" />
</c:set>
<c:set scope="session" var="admin_unlock">
 <spring:eval expression="@propertyConfigurer.getProperty('user.rights.form.admin_unlock')" />
</c:set>
<c:set scope="session" var="admin_add_update">
 <spring:eval expression="@propertyConfigurer.getProperty('user.rights.form.admin_add_update')" />
</c:set>
<c:set scope="session" var="add_update">
 <spring:eval expression="@propertyConfigurer.getProperty('user.rights.form.add_update')" />
</c:set>
<c:set scope="session" var="correction_approve">
 <spring:eval expression="@propertyConfigurer.getProperty('user.rights.form.correction_approve')" />
</c:set>
<c:set scope="session" var="delete">
 <spring:eval expression="@propertyConfigurer.getProperty('user.rights.form.delete')" />
</c:set>
<c:set scope="session" var="df_app">
 <spring:eval expression="@propertyConfigurer.getProperty('user.rights.form.df_app')" />
</c:set>
<c:set scope="session" var="invoice_alloc">
 <spring:eval expression="@propertyConfigurer.getProperty('user.rights.form.invoice_alloc')" />
</c:set>
<c:set scope="session" var="loc_flag">
 <spring:eval expression="@propertyConfigurer.getProperty('user.rights.form.loc_flag')" />
</c:set>
<c:set scope="session" var="modify">
 <spring:eval expression="@propertyConfigurer.getProperty('user.rights.form.modify')" />
</c:set>
<c:set scope="session" var="search">
 <spring:eval expression="@propertyConfigurer.getProperty('user.rights.form.search')" />
</c:set>
<c:set scope="session" var="unlock">
 <spring:eval expression="@propertyConfigurer.getProperty('user.rights.form.unlock')" />
</c:set>
<c:set scope="session" var="view">
 <spring:eval expression="@propertyConfigurer.getProperty('user.rights.form.view')" />
</c:set>
<c:set scope="session" var="upload">
 <spring:eval expression="@propertyConfigurer.getProperty('user.rights.form.upload')" />
</c:set>
<c:set scope="session" var="export">
 <spring:eval expression="@propertyConfigurer.getProperty('user.rights.form.export')" />
</c:set>
<c:set scope="session" var="print">
 <spring:eval expression="@propertyConfigurer.getProperty('user.rights.form.print')" />
</c:set>
<c:set scope="session" var="send_mail">
 <spring:eval expression="@propertyConfigurer.getProperty('user.rights.form.send_mail')" />
</c:set>
<c:set scope="session" var="delete_all">
 <spring:eval expression="@propertyConfigurer.getProperty('user.rights.form.delete_all')" />
</c:set>
<c:set scope="session" var="admin_delete">
 <spring:eval expression="@propertyConfigurer.getProperty('user.rights.form.admin_delete')" />
</c:set>