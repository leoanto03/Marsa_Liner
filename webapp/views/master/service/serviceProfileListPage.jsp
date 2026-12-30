<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="col-sm-12">
  <a id="NoonExport" style="display:none" href="filePath/{{fileName}}" download="{{fileName}}"></a>
  	<button class="btn btn-primary" type="button" data-ng-click="getExcelExport();" style="float: right;">
		<i class="fa fa-file-excel-o"></i> Excel Export
	</button>
	<div class="excel"></div>
  </div>
  <div class="panel-body float-left padding-0">
  
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
        <th class="width_1">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </th>
       <th class="sorting" st-sort="sectorCode">Service Code</th>
       <th class="sorting" st-sort="sectorName">Service Name</th>
              <th class="sorting" st-sort="companyLocation">Company Location</th>
       <th class="sorting" st-sort="operationSince">Operation Since</th>
       <th class="width_5">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objServiceMasterItem in displayedCollection">
        <td class="">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </td>
       
       <td>
       	   <a ng-click="view(objServiceMasterItem.sectorCode)">
		             <span tooltip="{{objServiceMasterItem.sectorCode}}" class="tool-tip-span font-blue">{{objServiceMasterItem.sectorCode}}</span>
		         </a>
	</td>
      
       <td>{{objServiceMasterItem.sectorName}}</td>
          <td>{{objServiceMasterItem.companyLocation}}</td>
       <td>{{objServiceMasterItem.operationSince}}</td>
        <td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objServiceMasterItem.sectorCode,$index)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objServiceMasterItem.sectorCode,$index)"></i>
         </span>
        </security:authorize>
       </td>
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
