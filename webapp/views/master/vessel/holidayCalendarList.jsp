<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>   

<div class="wrapper-md">
 <div class="panel panel-default" st-table="displayCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body padding-0">
   <div class="table-responsive ">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr> 
       <th class="sorting width_10">From Date</th>
       <th class="sorting width_10">To Date</th>
       <th class="sorting width_10">Port</th>
       <th class="sorting width_10">Description</th>
       <th class="sorting width_10">Port Functioning</th>
       <th class="sorting width_10">Office Functioning</th>
       <th class="text-center width_10">Action</th>
      </tr>
     </thead>
     <tbody>
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayCollection" class="bunker_type_cls">
       <!-- <td class="width_1 text-center">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="selectedTypes[]" ng-checked="selection.indexOf(objItem.bunkerId) > -1" value="{{objItem.bunkerId}}"
          ng-click="toggleSelection(objItem.bunkerId)" class="bulk-delete">
         <i></i>
        </label>
       </td> -->
       <td class="sorting">{{objItem.fromDate}}</td>
       <td class="sorting">{{objItem.toDate}}</td>
       <td class="sorting">{{objItem.port}}</td>
       <td class="sorting">{{objItem.description}}</td>
       <td class="sorting">{{objItem.activeFlag}}</td> 
        <td class="sorting">{{objItem.officeFunction}}</td>
       
      <td class="td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editBunker(objItem)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objItem.holidayId,$index)"></i>
         </span>
        </security:authorize> 
          <span>
   		 <i ng-if="objItem.modifiedBy != null" class="fa fa-info-circle text" data-toggle="tooltip" data-placement="top" title="Modified By {{objItem.modifiedBy}} on {{objItem.modifiedDate}}"></i>
		</span> 

       </td>
       <!-- <td class="td-actions text-center width_1">
        <span class="edit-button  padding-right-5" data-ng-click="editBunker(objItem)" tooltip="Edit Row">
         <i class="fa  fa-pencil text-success text"></i>
        </span>
        <span class="delete-button" data-ng-click="deleteRow(objItem.bunkerId,$index)" tooltip="Delete Row">
         <i class="fa fa-trash-o text-danger-dker text"></i>
        </span>
       </td> -->
      </tr>
      <tr x-ng-show="showEmptyLabel">
       <td colspan="6">No Records Found</td>
      </tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
   <security:authorize access="hasRole('${form_code}_${export}')">
   <div class="col-md-12 col-lg-12 col-sm-12"  >
		<div class="col-md-12" style="padding: 0px;text-align: start;margin-bottom: 10px">
				 <div class="col-md-12">  
						<button class="btn btn-sm btn-success" data-ng-click="viewCalendar()"><i class="fa fa-calendar" aria-hidden="true"></i> View Calendar</button>			 
				 </div>  
	   </div>
	</div>
	</security:authorize>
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
   <a href="assets/docs/Holiday_Details.xlsx" class="control-label">Download sample excel file</a>
   <button class="btn btn-info" type="button" ng-click="uploadHolidayDetails()">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>