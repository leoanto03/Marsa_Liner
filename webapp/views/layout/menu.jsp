<!-- link and dropdown -->
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<!-- / buttons -->
<security:authorize access="isAuthenticated()">
 <c:set var="formMasterBeans" value="${user.lFormMasterBean}" />
 <ul class="nav navbar-nav navbar-nav-custom">
  <c:forEach items="${formMasterBeans}" var="formMasterBean">
   <c:if test="${formMasterBean.enabled}">
    <li>
     <c:set var="urlValue" value="data-ui-sref=${formMasterBean.formUrl}" />
     <a <c:out value="${fn:length(formMasterBean.lFormMasterBean) gt 0? '':urlValue}"/> data-ng-mouseover="showSubMenu('${formMasterBean.formCode}')">
      <c:out value="${formMasterBean.formName}" />
      <span class="<c:out value="${fn:length(formMasterBean.lFormMasterBean) gt 0? 'caret':''}"/>"></span>
     </a>
     <c:if test="${fn:length(formMasterBean.lFormMasterBean) gt 0}">
      <ul class="dropdown-menu">
       <c:forEach items="${formMasterBean.lFormMasterBean}" var="formMasterBean">
        <c:if test="${formMasterBean.enabled}">
         <li>
          <c:set var="urlValue" value="data-ui-sref=${formMasterBean.formUrl}" />
          <a <c:out value="${fn:length(formMasterBean.lFormMasterBean) gt 0? '':urlValue}"/>>
           <c:out value="${formMasterBean.formName}" />
           <span class="<c:out value="${fn:length(formMasterBean.lFormMasterBean) gt 0? 'caret':''}"/>"></span>
          </a>
          <c:if test="${fn:length(formMasterBean.lFormMasterBean) gt 0}">
           <ul class="dropdown-menu">
            <c:forEach items="${formMasterBean.lFormMasterBean}" var="formMasterBean">
             <c:if test="${formMasterBean.enabled}">
              <li>
               <c:set var="urlValue" value="data-ui-sref=${formMasterBean.formUrl}" />
               <a <c:out value="${fn:length(formMasterBean.lFormMasterBean) gt 0? '':urlValue}"/>>
                <c:out value="${formMasterBean.formName}" />
                <span class="<c:out value="${fn:length(formMasterBean.lFormMasterBean) gt 0? 'caret':''}"/>"></span>
               </a>
               <c:if test="${fn:length(formMasterBean.lFormMasterBean) gt 0}">
                <ul class="dropdown-menu">
                 <c:forEach items="${formMasterBean.lFormMasterBean}" var="formMasterBean">
                  <c:if test="${formMasterBean.enabled}">
                   <li>
                    <c:set var="urlValue" value="data-ui-sref=${formMasterBean.formUrl}" />
                    <a <c:out value="${fn:length(formMasterBean.lFormMasterBean) gt 0? '':urlValue}"/>>
                     <c:out value="${formMasterBean.formName}" />
                     <span class="<c:out value="${fn:length(formMasterBean.lFormMasterBean) gt 0? 'caret':''}"/>"></span>
                    </a>
                    <c:if test="${fn:length(formMasterBean.lFormMasterBean) gt 0}">
                     <ul class="dropdown-menu">
                      <c:forEach items="${formMasterBean.lFormMasterBean}" var="formMasterBean">
                       <c:if test="${formMasterBean.enabled}">
                        <li>
                         <c:set var="urlValue" value="data-ui-sref=${formMasterBean.formUrl}" />
                         <a <c:out value="${fn:length(formMasterBean.lFormMasterBean) gt 0? '':urlValue}"/>>
                          <c:out value="${formMasterBean.formName}" />
                          <span class="<c:out value="${fn:length(formMasterBean.lFormMasterBean) gt 0? 'caret':''}"/>"></span>
                         </a>
                         <c:if test="${fn:length(formMasterBean.lFormMasterBean) gt 0}">
                          <ul class="dropdown-menu">
                           <c:forEach items="${formMasterBean.lFormMasterBean}" var="formMasterBean">
                            <c:if test="${formMasterBean.enabled}">
                             <li>
                              <c:set var="urlValue" value="data-ui-sref=${formMasterBean.formUrl}" />
                              <a <c:out value="${fn:length(formMasterBean.lFormMasterBean) gt 0? '':urlValue}"/>>
                               <c:out value="${formMasterBean.formName}" />
                               <span class="<c:out value="${fn:length(formMasterBean.lFormMasterBean) gt 0? 'caret':''}"/>"></span>
                              </a>
                              <c:if test="${fn:length(formMasterBean.lFormMasterBean) gt 0}">
                               <ul class="dropdown-menu">
                                <c:forEach items="${formMasterBean.lFormMasterBean}" var="formMasterBean">
                                 <c:if test="${formMasterBean.enabled}">
                                  <li>
                                   <c:set var="urlValue" value="data-ui-sref=${formMasterBean.formUrl}" />
                                   <a <c:out value="${fn:length(formMasterBean.lFormMasterBean) gt 0? '':urlValue}"/>>
                                    <c:out value="${formMasterBean.formName}" />
                                    <span class="<c:out value="${fn:length(formMasterBean.lFormMasterBean) gt 0? 'caret':''}"/>"></span>
                                   </a>
                                   <c:if test="${fn:length(formMasterBean.lFormMasterBean) gt 0}">
                                    <ul class="dropdown-menu"></ul>
                                   </c:if>
                                  </li>
                                 </c:if>
                                </c:forEach>
                               </ul>
                              </c:if>
                             </li>
                            </c:if>
                           </c:forEach>
                          </ul>
                         </c:if>
                        </li>
                       </c:if>
                      </c:forEach>
                     </ul>
                    </c:if>
                   </li>
                  </c:if>
                 </c:forEach>
                </ul>
               </c:if>
              </li>
             </c:if>
            </c:forEach>
           </ul>
          </c:if>
         </li>
        </c:if>
       </c:forEach>
      </ul>
     </c:if>
    </li>
   </c:if>
  </c:forEach>
 </ul>
</security:authorize>