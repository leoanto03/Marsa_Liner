<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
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
         <security:authorize access="hasRole('${form_code}_${loc_flag}')"> 
									<span> <i class="fa fa-refresh text-success"
										style="color: blue;" title="SyncService" aria-hidden="true"
										data-ng-click="syncService(objServiceMasterItem.sectorCode, $index)"></i>
									</span>
								 </security:authorize>  
								<%-- <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-upload btn-info text" data-ng-click="fileUpload(objServiceMasterItem.sectorCode,$index)"></i>
         </span>
        </security:authorize> --%>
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
<script type="text/ng-template" id="fileModal">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer"> 
   <a href="assets/docs/Port_memo_sample.xlsx" class="control-label">Download sample excel file</a>
   <button class="btn btn-info" type="button" ng-click="uploadVesselCharter()">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>
