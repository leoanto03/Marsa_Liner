<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
	 <div class="panel-heading panel-heading-form font-bold">
     <ol class="breadcrumb padding-left-0">
    <li>
     <a> Finance </a>
    </li>
    <li>
     <a>Control Screen</a>
    </li>
     <li>
     <a>Other Port Cost</a>
    </li>
    
   </ol>
  </div>
  	<div class="panel-body">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%-- <%@include file="/views/layout/panel-header.jsp"%> --%>
  <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<security:authorize access="hasRole('F3606_${add}')" var="isAdd" />
<security:authorize access="hasRole('${form_code}_${delete}')" var="isDelete" />
<security:authorize access="hasRole('${form_code}_${upload}')" var="isUpload" />
<security:authorize access="hasRole('${form_code}_${search}')" var="isSearch" />
 <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">
 <div class="row  m-n">
  <div class="col-md-6 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">
   <state-breadcrumbs ng-hide="hideBreadcrumb"></state-breadcrumbs>
   <!-- <p>
   <button type="button" class="btn btn-success" data-ng-hide="started" data-ng-click="start()">Start Demo</button>
   <button type="button" class="btn btn-danger" data-ng-show="started" data-ng-click="stop()">Stop Demo</button>
  </p> -->
  </div>
  <div class="col-md-6 text-right padding-right-0">
   <div class="row">
    <div class="col-md-6 p-r-3">
     <div class="btn btn-sm btn-info">
      <span ng-click="changeFont(3)" class="inline-block padding-both-side-2">
       <i class="fa fa-font"></i>
      </span>
      <span ng-click="changeFont(1)" class="inline-block padding-both-side-2">
       <i class="fa fa-plus"></i>
      </span>
      <span ng-click="changeFont(2)" class="inline-block padding-both-side-2">
       <i class="fa fa-minus"></i>
      </span>
     </div>
     <button class="btn btn-sm btn-info" ng-click="refresh()">
      <i class="icon-refresh"></i>
     </button>
      <c:if test="${isUpload}">
     <button class="btn btn-sm btn-primary" ng-click="fileUpload()" ng-hide="hideUploadIcon">
      <span class="fa fa-upload"></span>
     </button>
     </c:if>
     <button class="btn btn-sm btn-dark" ng-click="fileDownload()" ng-show="hideDownloadIcon">
      <span class="fa fa-download"></span>
     </button>
     <c:if test="${isAdd}">
     <button class="btn btn-sm btn-success" ng-click="add()" ng-hide="hideAddIcon">
      <span class="fa fa-plus"></span>
     </button>
     </c:if>
      <c:if test="${isDelete}">
     <button class="btn btn-sm btn-danger" ng-click="deleteSelected()" ng-hide="hideEditIcon">
      <span class="fa fa-trash-o"></span>
     </button>
     </c:if>
     
     <button class="btn btn-sm btn-danger" ng-click="downloadSamplePdf()" ng-show ="showPdf">
      <span class="fa fa-file-pdf-o"></span>
     </button>
     
     <button class="btn btn-sm btn-info"   id="exportXl" ng-click="excel()" ng-show = "showExcel">
      <span class="fa fa-file-excel-o"></span>
     </button>
     <c:if test="${isAdd}">
      <button class="btn btn-sm btn-warning" ng-click="bulkmodification()" ng-show="showbulkmodification" data-toggle="tooltip" data-placement="top" title="Bulk Modification">
    <i class="fa fa-pencil-square-o" aria-hidden="true"></i>
     </button>
   </c:if>
    <!--   <button class="btn btn-sm btn-info"   id="exportXl" ng-click="excel1()" ng-show = "showExcel">
      <span class="fa fa-download"></span>
     </button> -->
    </div>
    <div class="col-md-6  p-l-0">
     <c:choose>
      <c:when test="${isSearch}">
       <input type="text" st-search="" class="form-control input-sm p-tb-14 bg-white rounded padder" placeholder="Search">
      </c:when>
      <c:otherwise>
       <input type="text" disabled="disabled" st-search="" class="form-control input-sm p-tb-14 bg-white rounded padder" placeholder="Search">
      </c:otherwise>
     </c:choose>
    </div>
   </div>
  </div>
 </div>
</div>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
      	<th rowspan=2 class="width_1">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </th>
       <th rowspan=2 class="sorting width_10" st-sort="rateControlCode">Cost Id</th>
       <th rowspan=2 class="sorting width_10" st-sort="pol">Port</th>
       <th rowspan=2 class="sorting width_10" st-sort="pod">Cur.</th>
       <th rowspan=2 class="sorting width_10" st-sort="pod">Stack</th>
       <th rowspan=2 class="sorting width_10" st-sort="fromdate">From Date</th>
       <th rowspan=2 class="sorting width_10" st-sort="todate">To Date</th>
       <th rowspan=2 class="sorting width_10" st-sort="rateType">RATE TYPE</th>
       <th rowspan=2 class="sorting width_10" st-sort="rateType">LOAD TYPE</th>
       
       
       <th colspan=3 class="width_10 text-center" st-sort="">MT</th>
       <th colspan=3 class="width_10 text-center" st-sort="">LDN</th>
       
       <th colspan=2 class="width_10 text-center" st-sort="">RF</th>
       <th colspan=2 class="width_10 text-center" st-sort="">OOG</th>
       
       <th colspan=2 class="width_10 text-center" st-sort="">IMCO</th>
       <th colspan=2 class="width_10 text-center" st-sort="">FLEXI</th>
       <th colspan=2 class="width_10 text-center" st-sort="">DI</th>
       
       <th rowspan=2 class="width_5 text-center">Action</th>
      </tr>
      <tr>
       <th class="sorting width_5" st-sort="">M20</th>
       <th class="sorting width_5" st-sort="">M40</th>
        <th class="sorting width_5" st-sort="">M45</th>
       
       <th class="sorting width_5" st-sort="">D20</th>
       <th class="sorting width_5" st-sort="">D40</th>
       <th class="sorting width_5" st-sort="">D45</th>
       
       <th class="sorting width_5" st-sort="">R20</th>
       <th class="sorting width_5" st-sort="">R40</th>
       
       <th class="sorting width_5" st-sort="">20</th>
       <th class="sorting width_5" st-sort="">40</th>       
       
       <th class="sorting width_6" st-sort="">20</th>
       <th class="sorting width_6" st-sort="">40</th>
       
       <th class="sorting width_6" st-sort="">20</th>
       <th class="sorting width_6" st-sort="">40</th>
       
       <th class="sorting width_6" st-sort="">20</th>
       <th class="sorting width_6" st-sort="">40</th>       
       
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="lRateControlBean in displayedCollection">
       <td class="">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </td>
       <td><a ng-click="view(lRateControlBean.rateControlCode)"><span tooltip="{{lRateControlBean.rateControlCode}}" class="tool-tip-span font-blue">{{lRateControlBean.rateControlCode}}</span></a></td>
       <td>{{lRateControlBean.pol}}</td>
       <td>{{lRateControlBean.currency}}</td>
       <td>{{lRateControlBean.stack}}</td>
       <td>{{lRateControlBean.fromdate}}</td>
       <td>{{lRateControlBean.todate}}</td>
        <td>{{lRateControlBean.rateType}}</td>
         <td>{{lRateControlBean.loadType}}</td>
       <td ng-repeat="lRateControlBean in lRateControlBean.lratecontrol track by $index">{{lRateControlBean}}</td>
       <td class="width_05 td-actions text-center">
			   <security:authorize access="hasRole('${form_code}_${modify}')"> 
				<span>
					<i class="fa  fa-pencil text-success text" data-ng-click="editRow(lRateControlBean.rateControlCode,$index)"></i>
				</span>
			 </security:authorize> 
			  <security:authorize access="hasRole('${form_code}_${delete}')"> 
				<span>
					<i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(lRateControlBean.rateControlCode,$index)"></i>
				</span>
			 </security:authorize> 
		</td>
      </tr>
      <tr>
      </tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer panel-footer-list">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
 </div>
</div>